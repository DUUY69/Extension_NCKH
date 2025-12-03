# 📚 Trợ lý Nghiên cứu Chrome Extension

## Tính năng

✅ **Tự động phát hiện DOI** từ trang web đang đọc  
✅ **Hiển thị thông tin bài báo** (tiêu đề, tác giả, năm, số trích dẫn)  
✅ **References** - Danh sách các bài mà bài này trích dẫn  
✅ **Citations** - Danh sách các bài trích dẫn bài này  
✅ **Lưu vào Database** - Click nút "Lọc thông tin" để lưu vào Supabase  

---

## Cài đặt Extension

### 1. Mở Chrome Extensions
```
chrome://extensions/
```

### 2. Bật "Developer mode" (góc trên bên phải)

### 3. Click "Load unpacked" → Chọn thư mục `Extention AI`

### 4. Extension xuất hiện với icon 📚

---

## Sử dụng

### Bước 1: Mở một trang bài báo
Ví dụ:
- https://www.sciencedirect.com/science/article/pii/S2666603022000173
- https://arxiv.org/abs/2103.00020
- Bất kỳ trang nào có DOI

### Bước 2: Click vào Extension icon

### Bước 3: Click "Phân tích Bài báo"
- Extension sẽ tự động:
  - Tìm DOI trên trang
  - Gọi Semantic Scholar API
  - Hiển thị thông tin bài báo
  - Hiển thị References và Citations

### Bước 4 (Tùy chọn): Click "Lọc thông tin và Lưu vào Database"
- Gọi backend API (localhost:8080)
- Lưu vào Supabase PostgreSQL
- Bao gồm: paper, authors, affiliations, journal, volume, research fields

---

## Backend Setup

### 1. Chạy SQL Migration
Trước tiên, chạy script SQL này trong Supabase:

```sql
ALTER TABLE public.paper 
ADD COLUMN IF NOT EXISTS citation_count BIGINT,
ADD COLUMN IF NOT EXISTS pdf_url TEXT,
ADD COLUMN IF NOT EXISTS keywords TEXT;
```

### 2. Khởi động Backend
```powershell
cd C:\Users\PC\Downloads\backend-research
./mvnw spring-boot:run
```

Backend sẽ chạy tại: **http://localhost:8080**

### 3. API Endpoints

#### GET - Lấy thông tin paper
```
GET /api/papers?doi=10.1016/j.ijin.2022.08.005
```

#### POST - Lưu paper vào database
```
POST /api/papers/save?doi=10.1016/j.ijin.2022.08.005
```

### 4. Trang quản trị Paper (FE riêng)
- Code giao diện nằm tại `FE/admin/index.html` (không còn serve bởi Spring Boot).
- Cách chạy nhanh:
  ```powershell
  cd E:\Extendtion\FE\admin
  npx serve .
  # hoặc dùng bất kỳ static server nào (Live Server VS Code, http-server, ...)
  ```
- Giao diện FE gọi thẳng tới backend `http://localhost:8080`, vì vậy nhớ chạy backend trước khi mở trang.
- Tính năng: tra cứu DOI, lưu vào DB, xem danh sách paper, lọc + đổi trạng thái (`IMPORTED`, `REVIEWING`, `VALIDATED`, `FLAGGED`, `ARCHIVED`), xem nhanh metadata lấy từ OpenAlex/Semantic Scholar.

### 5. API tìm kiếm OpenAlex (mới)
- Không cần biết DOI trước: gọi `GET /api/search/openalex?query=deep+learning&author=Goodfellow&yearFrom=2018&yearTo=2024&perPage=10`.
- Backend sẽ gọi OpenAlex Search API, trả về danh sách papers (title, DOI, tác giả, concepts, citations). FE chỉ việc chọn DOI muốn lưu.
- Toàn bộ lịch sử crawl/search được lưu vào bảng `crawl_history` để kiểm tra lại payload/thời điểm.

### 6. API quản lý paper trong DB
- `GET /api/papers/query?...` → lọc theo `q`, `status`, `yearFrom/yearTo`, `minCitations/maxCitations`, `keyword`, `author`, `field`.
- `GET /api/papers/{paperId}` → trả chi tiết + kết quả phân tích AI hiện tại.
- `PATCH /api/papers/{paperId}` → chỉnh metadata, keywords, status (kèm `reviewer` + `note` để log).
- `POST /api/papers/{paperId}/feedback` → reviewer nhập điểm thủ công (`manualScore`) và `comment`, lưu cùng tên reviewer.
- `GET /api/papers/{paperId}/related?limit=10` → tìm papers tương tự dựa trên keywords overlap (sắp xếp theo citations).

### 7. Trang Search nâng cao (FE riêng)
- Code giao diện nằm tại `FE/admin/search.html`.
- Tính năng:
  - Form tìm kiếm với bộ lọc đầy đủ (từ khóa, năm, citations, keyword, author, field, status).
  - Bảng kết quả với phân trang.
  - Panel chi tiết khi click vào paper (hiển thị metadata, phân tích AI, bài báo tương tự).
  - Gợi ý papers liên quan dựa trên keywords overlap.

---

## Cấu trúc Database

### Bảng chính: `paper`
```
paper_id, title, abstract, publication_date, doi, 
citation_count, pdf_url, keywords, conference_id, volume_id
```

### Bảng liên quan:
- `author` - Tác giả
- `affiliation` - Tổ chức/Đại học
- `journal` - Tạp chí
- `volume` - Tập/Số tạp chí
- `conference` - Hội nghị
- `publisher` - Nhà xuất bản
- `research_field` - Lĩnh vực nghiên cứu
- `paper_author` (N-N) - Liên kết paper-author
- `paper_field` (N-N) - Liên kết paper-field
- `crawl_history` - Log các request tới OpenAlex/Semantic Scholar (doi/query, payload, trạng thái)
- `keyword` & `paper_keyword` - Từ khóa chuẩn hóa cho phép filter/query chính xác
- `paper_review_log` - Lưu vết reviewer, ghi chú và lịch sử đổi trạng thái  
- `paper_quality_snapshot` - Cache score/summary AI mỗi lần phân tích  
- `paper_review_feedback` - Ghi nhận điểm và nhận xét thủ công từ reviewer
```
paper_review_log: id, paper_id, reviewer_name, note, old_status, new_status, created_at
paper_quality_snapshot: id, paper_id, ai_version, overall_score, summary, raw_payload, created_at
paper_review_feedback: id, paper_id, reviewer_name, manual_score, comment, created_at
keyword: keyword_id, name
paper_keyword: paper_id, keyword_id
```

---

## Troubleshooting

### Extension không tìm thấy DOI
- Kiểm tra trang web có DOI không (thường ở header hoặc citation info)
- Thử trang khác (ScienceDirect, IEEE, Springer, arXiv)

### Lỗi khi lưu vào database
- Kiểm tra backend đang chạy: `http://localhost:8080`
- Xem console log trong Extension (F12 → Console)
- Kiểm tra Supabase connection trong `application.properties`

### Paper đã tồn tại
- DOI là unique key, không thể lưu 2 lần
- Xóa paper cũ: `DELETE FROM paper WHERE doi = 'xxx';`

---

## Tech Stack

### Frontend (Extension)
- **Chrome Extension Manifest V3**
- **Semantic Scholar API** - Lấy metadata bài báo
- Vanilla JavaScript (không cần framework)

### Backend
- **Spring Boot 3.5.7**
- **Java 17**
- **PostgreSQL** (Supabase)
- **Hibernate/JPA**

---

## TODO / Tính năng tương lai

- [ ] Hiển thị PDF preview
- [ ] Lọc theo năm/tác giả
- [ ] Xuất citations ra BibTeX
- [ ] Lưu reading list
- [ ] Tìm kiếm semantic trong database
- [ ] Visualization graph citations

---

## License
MIT
