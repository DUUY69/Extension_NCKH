# 📋 Tổng quan Hệ thống Research Paper Management

## 🔌 CHỨC NĂNG CHROME EXTENSION

### 1. **Phân tích Bài báo** (Nút "Phân tích Bài báo")
**Flow:**
- Tự động quét trang web hiện tại để tìm **DOI**
- Kiểm tra paper đã có trong database chưa (`GET /api/papers/exists`)
- Lấy metadata từ OpenAlex (`GET /api/papers?doi=...`)
- Hiển thị thông tin cơ bản

**Thông tin trả ra:**
- ✅ **Tiêu đề** paper
- ✅ **Năm xuất bản** (`publicationYear`)
- ✅ **Số trích dẫn** (`citationCount`)
- ✅ **DOI** (hiển thị đầy đủ)
- ✅ **PDF URL** (có/không có)
- ✅ **Danh sách tác giả** (firstname + lastname)
- ✅ **Lĩnh vực nghiên cứu** (`researchFields` - dạng tags)
- ✅ **Từ khóa** (`keywords` - dạng tags)
- ✅ **Điểm nổi bật** (`highlights` - nếu có)
- ✅ **Tóm tắt nội dung** (`contentPreview` - nếu có)

### 2. **Lưu vào Database** (Nút "Lọc thông tin và Lưu vào Database")
**Flow:**
- Gọi `POST /api/papers/save?doi=...`
- Backend tự động:
  1. Fetch từ OpenAlex
  2. Lưu vào database (paper, authors, affiliations, journal, keywords, research fields...)
  3. Chạy phân tích AI (`MetadataService.filterPaperInfo()`)
  4. Lưu snapshot kết quả phân tích

**Thông tin trả ra sau khi lưu:**
- ✅ **Đánh giá Chất lượng** (`qualityAssessment.overallScore`): 0-100 điểm
- ✅ **Nhãn chất lượng** (`scoreLabel`): "Xuất sắc", "Tốt", "Trung bình", "Yếu", "Thiếu dữ liệu"
- ✅ **Chỉ số Trích dẫn**:
  - Tổng số trích dẫn (`citationCount`)
  - Trích dẫn/năm (`citationsPerYear`)
  - Xu hướng (`citationTrend`): "Đang tăng", "Ổn định", "Quá mới"
  - Có ảnh hưởng cao không (`isHighlyInfuential`)
- ✅ **Nơi xuất bản** (`journalQuality`):
  - Tên venue (`venueName`)
  - Impact Factor (`impactFactor`)
  - Quartile (`quartile`): Q1, Q2, Q3, Q4
  - Uy tín (`reputation`)
- ✅ **Năm xuất bản** (`recencyScore`):
  - Số năm từ khi xuất bản (`yearsSincePublication`)
  - Nhãn độ mới (`freshnessLabel`): "Đang xuất bản", "Mới", "Khá mới", "Cũ"
- ✅ **Điểm nổi bật chính** (`summary.keyHighlights`): danh sách highlights
- ✅ **Khuyến nghị** (`recommendations`): danh sách gợi ý
- ✅ **Cảnh báo** (`warnings`): danh sách cảnh báo
- ✅ **Tóm tắt AI** (`summary.oneLiner`): 1 câu tóm tắt
- ✅ **Loại paper** (`summary.paperType`): "Original Research", "Review Paper", "Case Study", "Meta-analysis"
- ✅ **Mức độ trưởng thành** (`summary.maturityLevel`): "Brand New", "Emerging", "Established", "Classic", "Developing"
- ✅ **Mức độ ảnh hưởng** (`summary.impactLevel`): "High Impact", "Moderate Impact", "Low Impact", "Minimal/No Impact"

### 3. **Tìm kiếm Google Scholar** (Nút tìm kiếm)
**Flow:**
- Nhập từ khóa → gọi `GET /api/search/scholar?query=...`
- Backend gọi SerpAPI để tìm trên Google Scholar

**Thông tin trả ra:**
- ✅ Danh sách papers (title, publication_info, snippet, citation_count, link, pdf_link)

---

## 🗄️ CẤU TRÚC CÁC BẢNG DATABASE

### Bảng chính

#### 1. `paper`
```sql
paper_id (PK, BIGINT, AUTO_INCREMENT)
title (TEXT, NOT NULL)
abstract (TEXT)
publication_date (VARCHAR)
publication_year (INTEGER)
doi (VARCHAR, UNIQUE)
citation_count (BIGINT)
pdf_url (VARCHAR)
status (VARCHAR(20), NOT NULL, DEFAULT 'IMPORTED')
conference_id (FK → conference)
volume_id (FK → volume)
```

**Status values:** `IMPORTED`, `REVIEWING`, `VALIDATED`, `FLAGGED`, `ARCHIVED`

#### 2. `author`
```sql
author_id (PK, BIGINT, AUTO_INCREMENT)
firstname (VARCHAR(100))
lastname (VARCHAR(100))
orc_id (VARCHAR(100), UNIQUE)
affiliation_id (FK → affiliation)
```

#### 3. `affiliation`
```sql
affiliation_id (PK, BIGINT, AUTO_INCREMENT)
name (VARCHAR)
city (VARCHAR)
country (VARCHAR)
```

#### 4. `journal`
```sql
journal_id (PK, BIGINT, AUTO_INCREMENT)
title (TEXT, NOT NULL)
issn (VARCHAR(20), UNIQUE)
impactfactor (DOUBLE)
status (VARCHAR(20), NOT NULL, DEFAULT 'INDEXED')
publisher_id (FK → publisher)
```

**Status values:** `INDEXED`, `DELISTED`, `PREDATORY`, `INACTIVE`

#### 5. `volume`
```sql
volume_id (PK, BIGINT, AUTO_INCREMENT)
volumenumber (VARCHAR)
issuenumber (VARCHAR)
publicationyear (INTEGER)
journal_id (FK → journal)
```

#### 6. `conference`
```sql
conference_id (PK, BIGINT, AUTO_INCREMENT)
name (TEXT)
acronym (VARCHAR(50))
city (VARCHAR(100))
conference_year (INTEGER)  -- Đổi từ 'year' để tránh keyword conflict
```

#### 7. `publisher`
```sql
publisher_id (PK, BIGINT, AUTO_INCREMENT)
name (VARCHAR)
website (VARCHAR)
country (VARCHAR)
```

#### 8. `research_field`
```sql
field_id (PK, BIGINT, AUTO_INCREMENT)
fieldname (VARCHAR, NOT NULL)
description (TEXT)
```

#### 9. `keyword`
```sql
keyword_id (PK, BIGINT, AUTO_INCREMENT)
name (VARCHAR(255), UNIQUE, NOT NULL)
created_at (TIMESTAMP)
```

### Bảng liên kết (N-N)

#### 10. `paper_author`
```sql
paper_id (PK, FK → paper)
author_id (PK, FK → author)
author_order (INTEGER)
```

#### 11. `paper_field`
```sql
paper_id (PK, FK → paper)
field_id (PK, FK → research_field)
```

#### 12. `paper_keyword`
```sql
paper_id (PK, FK → paper)
keyword_id (PK, FK → keyword)
```

#### 13. `conference_publisher`
```sql
conference_id (PK, FK → conference)
publisher_id (PK, FK → publisher)
```

### Bảng logging & audit

#### 14. `crawl_history`
```sql
id (PK, BIGINT, AUTO_INCREMENT)
doi (VARCHAR)
query (TEXT)
source (VARCHAR(40), NOT NULL) -- 'OPENALEX', 'SEMANTIC_SCHOLAR', 'SERPAPI'
is_success (BOOLEAN)
error_message (TEXT)
raw_payload (TEXT/CLOB)
created_at (TIMESTAMP)
```

#### 15. `paper_review_log`
```sql
id (PK, BIGINT, AUTO_INCREMENT)
paper_id (FK → paper, NOT NULL)
reviewer_name (VARCHAR)
note (TEXT)
old_status (VARCHAR(20))
new_status (VARCHAR(20))
created_at (TIMESTAMP)
```

#### 16. `paper_quality_snapshot`
```sql
id (PK, BIGINT, AUTO_INCREMENT)
paper_id (FK → paper, NOT NULL)
ai_version (VARCHAR)
overall_score (INTEGER)
summary (TEXT)
raw_payload (TEXT)
created_at (TIMESTAMP)
```

#### 17. `paper_review_feedback`
```sql
id (PK, BIGINT, AUTO_INCREMENT)
paper_id (FK → paper, NOT NULL)
reviewer_name (VARCHAR)
manual_score (INTEGER)
comment (TEXT)
created_at (TIMESTAMP)
```

---

## 🌐 DANH SÁCH API ENDPOINTS

### **PaperController** (`/api`)

#### 1. `GET /api/papers?doi={doi}`
- **Mô tả:** Lấy thông tin paper từ OpenAlex theo DOI (chưa lưu vào DB)
- **Response:** `PaperResponseDTO` (title, authors, publicationYear, citationCount, keywords, researchFields, journal, conference, volume...)

#### 2. `POST /api/papers/save?doi={doi}`
- **Mô tả:** Lưu paper vào database + chạy phân tích AI
- **Response:** 
```json
{
  "data": FilteredPaperDTO,
  "isNew": boolean,
  "message": string
}
```

#### 3. `GET /api/papers/filtered?doi={doi}`
- **Mô tả:** Lấy kết quả phân tích AI của paper đã lưu
- **Response:** 
```json
{
  "data": FilteredPaperDTO,
  "isNew": false,
  "message": string
}
```

#### 4. `GET /api/papers/exists?doi={doi}`
- **Mô tả:** Kiểm tra paper đã tồn tại trong DB chưa
- **Response:** `{ "exists": boolean, "doi": string }`

#### 5. `GET /api/papers/citations?doi={doi}`
- **Mô tả:** Lấy citations từ Semantic Scholar (hiện tại placeholder)
- **Response:** `{ "citations": [], "doi": string, "message": string }`

#### 6. `GET /api/metadata/table?tableName={name}`
- **Mô tả:** Lấy metadata schema của một table
- **Response:** Schema information

---

### **PaperQueryController** (`/api/papers`)

#### 7. `GET /api/papers/query?...`
- **Mô tả:** Tìm kiếm papers trong DB với bộ lọc đầy đủ
- **Query params:**
  - `q` (string): Tìm trong title
  - `status` (PaperStatus): Lọc theo trạng thái
  - `yearFrom`, `yearTo` (integer): Lọc theo năm
  - `minCitations`, `maxCitations` (long): Lọc theo số trích dẫn
  - `keyword` (string): Lọc theo keyword
  - `author` (string): Lọc theo tên tác giả
  - `field` (string): Lọc theo research field
  - `page` (int, default=0): Số trang
  - `size` (int, default=25): Số item/trang
- **Response:** `Page<PaperListItemDTO>`

#### 8. `GET /api/papers/{paperId}`
- **Mô tả:** Lấy chi tiết paper + phân tích AI + snapshots + feedback
- **Response:** `PaperDetailDTO` (bao gồm `filteredAnalysis`, `snapshots`, `reviewFeedback`)

#### 9. `PATCH /api/papers/{paperId}`
- **Mô tả:** Cập nhật metadata paper (title, abstract, pdfUrl, citationCount, keywords, status...)
- **Body:** `UpdatePaperRequest` (các field optional, có thể kèm `reviewer` + `note` để log)
- **Response:** `PaperDetailDTO` (đã cập nhật)

#### 10. `POST /api/papers/{paperId}/feedback`
- **Mô tả:** Reviewer nhập điểm thủ công và comment
- **Body:** `CreateReviewFeedbackRequest` (`reviewer`, `manualScore`, `comment`)
- **Response:** `PaperReviewFeedback`

#### 11. `GET /api/papers/{paperId}/related?limit={limit}`
- **Mô tả:** Tìm papers tương tự dựa trên keywords overlap
- **Query params:** `limit` (int, default=10)
- **Response:** `List<PaperListItemDTO>`

---

### **AdminPaperController** (`/api/admin/papers`)

#### 12. `GET /api/admin/papers?...`
- **Mô tả:** Danh sách papers cho admin (phân trang)
- **Query params:**
  - `page` (int, default=0)
  - `size` (int, default=25)
  - `status` (PaperStatus, optional)
- **Response:** `Page<AdminPaperDTO>`

#### 13. `PATCH /api/admin/papers/{paperId}/status`
- **Mô tả:** Đổi trạng thái paper (kèm reviewer + note để log)
- **Body:** `UpdatePaperStatusRequest` (`status`, `reviewer`, `note`)
- **Response:** `AdminPaperDTO`

---

### **OpenAlexSearchController** (`/api/search`)

#### 14. `GET /api/search/openalex?...`
- **Mô tả:** Tìm kiếm papers trên OpenAlex (không cần biết DOI trước)
- **Query params:**
  - `query` (string): Từ khóa tìm kiếm
  - `author` (string, optional): Tên tác giả
  - `yearFrom`, `yearTo` (integer, optional): Lọc theo năm
  - `perPage` (int, default=10): Số kết quả
- **Response:** `List<OpenAlexSearchResultDTO>` (title, doi, authors, concepts, citationCount, publicationYear...)
- **Lưu ý:** Tự động log vào `crawl_history`

---

### **SearchController** (`/api/search`)

#### 15. `GET /api/search/scholar?query={query}&source={source}`
- **Mô tả:** Tìm kiếm trên Google Scholar qua SerpAPI
- **Query params:**
  - `query` (string): Từ khóa
  - `source` (string, optional): "science_direct" hoặc "ieee" để filter site
- **Response:** `List<Map<String, String>>` (title, publication_info, snippet, citation_count, link, pdf_link)

---

## 📊 TỔNG KẾT

- **Tổng số bảng:** 17 bảng (9 bảng chính + 4 bảng N-N + 4 bảng logging/audit)
- **Tổng số API endpoints:** 15 endpoints
- **Extension chức năng:** 3 chức năng chính (Phân tích, Lưu DB, Tìm kiếm Scholar)
- **Thông tin extension trả ra:** ~20+ loại metadata (từ cơ bản đến phân tích AI chi tiết)

---

*Cập nhật: 2025-12-01*

