# 🎨 Đánh giá Thiết kế Giao diện Web - Research Paper Management

## 📊 SO SÁNH HIỆN TRẠNG vs ĐỀ XUẤT

### ✅ **HIỆN TẠI ĐÃ CÓ:**

1. **`FE/admin/index.html`** - Trang Admin cơ bản
   - ✅ Tra cứu DOI & lưu vào DB
   - ✅ Danh sách papers với filter theo status
   - ✅ Update status trực tiếp trên bảng
   - ⚠️ Thiếu: pagination, bulk actions, chi tiết paper

2. **`FE/admin/search.html`** - Trang Tìm kiếm nâng cao
   - ✅ 9 filters (q, status, yearFrom/To, citations, keyword, author, field)
   - ✅ Bảng kết quả với pagination
   - ✅ Panel chi tiết paper (slide-in)
   - ✅ Hiển thị related papers
   - ⚠️ Thiếu: export, advanced sorting, saved searches

---

## 🎯 ĐÁNH GIÁ ĐỀ XUẤT (15 MÀN HÌNH)

### ✅ **PHẦN 1: TRANG CHÍNH CHO USER** (3 màn hình)

#### 1.1. Trang Danh sách Paper ⭐⭐⭐⭐⭐
**Đánh giá: RẤT HỢP LÝ**

**Đề xuất:**
- ✅ Thanh tìm kiếm & filter (đã có trong search.html)
- ✅ Bảng với checkbox multi-select
- ✅ Cột: Title, Authors (2+ "..."), Year, Citations, Status, Journal/Conference, Updated at
- ✅ Actions: View, Edit, OpenAlex link, PDF link, Archive

**So với hiện tại:**
- ✅ Đã có filter đầy đủ
- ⚠️ **Thiếu:** Checkbox multi-select, cột Authors, Updated at, actions menu
- ⚠️ **Cần bổ sung:** Bulk actions (archive nhiều papers cùng lúc)

**Khuyến nghị:**
- ✅ **NÊN LÀM** - Đây là trang core, cần cải thiện từ `search.html` hiện tại
- Thêm checkbox column
- Thêm dropdown actions menu cho mỗi row
- Thêm bulk actions toolbar khi chọn nhiều items

---

#### 1.2. Trang Chi tiết Paper ⭐⭐⭐⭐⭐
**Đánh giá: RẤT HỢP LÝ**

**Đề xuất:**
- Tab 1: **Overview** (title, DOI, authors, abstract, keywords, fields, citations, journal, PDF)
- Tab 2: **AI Analysis** (score gauge, highlights, recommendations, warnings, paper type, maturity)
- Tab 3: **History** (snapshots, review logs, feedback)

**So với hiện tại:**
- ⚠️ `search.html` chỉ có panel đơn giản, chưa có tabs
- ⚠️ Chưa hiển thị đầy đủ AI analysis
- ⚠️ Chưa có history tab

**Khuyến nghị:**
- ✅ **NÊN LÀM** - Tạo trang riêng `detail.html` với 3 tabs
- API đã có: `GET /api/papers/{paperId}` trả về `PaperDetailDTO` (có `filteredAnalysis`, `snapshots`, `reviewFeedback`)
- Cần thêm: Circular gauge cho score (dùng Chart.js hoặc D3.js)

---

#### 1.3. Trang Tìm kiếm Scholar/OpenAlex ⭐⭐⭐⭐
**Đánh giá: HỢP LÝ**

**Đề xuất:**
- Form nhập keyword
- Filter theo site (Google Scholar, IEEE, ScienceDirect)
- Danh sách kết quả

**So với hiện tại:**
- ✅ Extension đã có tìm kiếm Scholar
- ⚠️ Chưa có trang web riêng cho tìm kiếm OpenAlex/Scholar

**Khuyến nghị:**
- ✅ **NÊN LÀM** - Tạo `search-external.html`
- API đã có: `GET /api/search/openalex` và `GET /api/search/scholar`
- Có thể tích hợp vào `search.html` hiện tại bằng tab "Tìm kiếm ngoài"

---

### ✅ **PHẦN 2: TRANG QUẢN TRỊ** (10 màn hình)

#### 2.1. Trang Quản Lý Paper (Admin Panel) ⭐⭐⭐⭐⭐
**Đánh giá: RẤT HỢP LÝ**

**Đề xuất:**
- Khác với user: có cột Reviewer, Flags, bulk update, view change log

**So với hiện tại:**
- ✅ `index.html` đã có cơ bản
- ⚠️ Thiếu: Reviewer column, Flags, bulk update, change log viewer

**Khuyến nghị:**
- ✅ **NÊN LÀM** - Nâng cấp `index.html` hiện tại
- Thêm cột reviewer (từ `paper_review_log`)
- Thêm modal xem change log
- Thêm bulk actions toolbar

---

#### 2.2. Trang Review Paper ⭐⭐⭐⭐⭐
**Đánh giá: RẤT HỢP LÝ**

**Đề xuất:**
- Form nhập manual score, comment
- Hiển thị AI score để so sánh
- Nút: Approve, Reject, Flag

**So với hiện tại:**
- ⚠️ Chưa có trang riêng
- ✅ API đã có: `POST /api/papers/{paperId}/feedback`

**Khuyến nghị:**
- ✅ **NÊN LÀM** - Tạo `review.html`
- Có thể tích hợp vào `detail.html` tab "Review" (chỉ hiện cho reviewer role)

---

#### 2.3. Dashboard Tổng Quan ⭐⭐⭐⭐⭐
**Đánh giá: RẤT HỢP LÝ**

**Đề xuất:**
- Charts: Papers by status (pie), Papers by year (bar), Top authors, Top journals, Trending keywords, Citation distribution

**So với hiện tại:**
- ⚠️ Chưa có dashboard

**Khuyến nghị:**
- ✅ **NÊN LÀM** - Tạo `dashboard.html`
- ⚠️ **Cần API mới:** 
  - `GET /api/stats/papers-by-status`
  - `GET /api/stats/papers-by-year`
  - `GET /api/stats/top-authors?limit=10`
  - `GET /api/stats/top-journals?limit=10`
  - `GET /api/stats/trending-keywords?limit=10`
  - `GET /api/stats/citation-distribution`
- Dùng Chart.js hoặc Recharts

---

#### 2.4. Quản lý Keywords ⭐⭐⭐⭐
**Đánh giá: HỢP LÝ**

**Đề xuất:**
- CRUD keywords
- Gộp 2 keywords trùng nhau
- Xem papers liên quan

**So với hiện tại:**
- ⚠️ Chưa có trang quản lý
- ✅ Entity đã có: `Keyword`, `paper_keyword`

**Khuyến nghị:**
- ✅ **NÊN LÀM** - Tạo `keywords.html`
- ⚠️ **Cần API mới:**
  - `GET /api/keywords` (list với pagination)
  - `POST /api/keywords` (create)
  - `PATCH /api/keywords/{id}` (update)
  - `DELETE /api/keywords/{id}`
  - `POST /api/keywords/merge` (gộp 2 keywords)
  - `GET /api/keywords/{id}/papers` (papers liên quan)

---

#### 2.5. Quản lý Research Fields ⭐⭐⭐⭐
**Đánh giá: HỢP LÝ**

**Đề xuất:**
- CRUD fields
- Assign papers
- Merge / rename

**So với hiện tại:**
- ⚠️ Chưa có trang quản lý
- ✅ Entity đã có: `ResearchField`, `paper_field`

**Khuyến nghị:**
- ✅ **NÊN LÀM** - Tạo `fields.html`
- ⚠️ **Cần API mới:** Tương tự keywords

---

#### 2.6. Quản lý Authors ⭐⭐⭐⭐
**Đánh giá: HỢP LÝ**

**Đề xuất:**
- Danh sách author
- Tìm theo name / ORCID
- Affiliation
- List papers

**So với hiện tại:**
- ⚠️ Chưa có trang quản lý
- ✅ Entity đã có: `Author`, `Affiliation`, `paper_author`

**Khuyến nghị:**
- ✅ **NÊN LÀM** - Tạo `authors.html`
- ⚠️ **Cần API mới:**
  - `GET /api/authors?q={name}&orcid={orcid}`
  - `GET /api/authors/{id}/papers`

---

#### 2.7. Quản lý Journal / Conference / Publisher ⭐⭐⭐⭐
**Đề xuất:**
- CRUD
- Impact factor, Quartile
- List papers

**So với hiện tại:**
- ⚠️ Chưa có trang quản lý
- ✅ Entity đã có: `Journal`, `Conference`, `Publisher`, `Volume`

**Khuyến nghị:**
- ✅ **NÊN LÀM** - Tạo `journals.html`, `conferences.html`, `publishers.html`
- ⚠️ **Cần API mới:** CRUD endpoints cho mỗi entity

---

#### 2.8. Trang Crawler Logs ⭐⭐⭐⭐⭐
**Đánh giá: RẤT HỢP LÝ**

**Đề xuất:**
- Danh sách crawl_history
- Filter theo source, success
- Xem raw payload

**So với hiện tại:**
- ⚠️ Chưa có trang
- ✅ Entity đã có: `CrawlHistory`, `CrawlSource`

**Khuyến nghị:**
- ✅ **NÊN LÀM** - Tạo `logs.html`
- ⚠️ **Cần API mới:**
  - `GET /api/logs/crawl?source={source}&success={boolean}&page={page}`

---

#### 2.9. Trang AI Model Version ⭐⭐⭐
**Đánh giá: HỢP LÝ NHƯNG CÓ THỂ TÍCH HỢP**

**Đề xuất:**
- Danh sách version
- So sánh snapshot
- Rollback

**So với hiện tại:**
- ⚠️ Chưa có trang
- ✅ Entity đã có: `PaperQualitySnapshot` với `aiVersion`

**Khuyến nghị:**
- ⚠️ **CÓ THỂ TÍCH HỢP** vào Settings hoặc Dashboard
- Hoặc tạo tab trong `detail.html` để xem history snapshots
- ⚠️ **Cần API mới:**
  - `GET /api/snapshots/versions` (list unique aiVersion)
  - `GET /api/snapshots/compare?paperId={id}&version1={v1}&version2={v2}`

---

#### 2.10. Quản lý User / Role ⭐
**Đánh giá: KHÔNG CẦN (theo yêu cầu)**

**Đề xuất:**
- Admin, Reviewer, Researcher roles

**Khuyến nghị:**
- ❌ **BỎ QUA** - Người dùng đã yêu cầu trừ phần quản lý user

---

### ✅ **PHẦN 3: MÀN HÌNH PHỤ** (3 màn hình)

#### 3.1. Trang Upload PDF thủ công ⭐⭐⭐
**Đánh giá: HỢP LÝ NHƯNG CÓ THỂ TÍCH HỢP**

**Khuyến nghị:**
- ⚠️ **CÓ THỂ TÍCH HỢP** vào `detail.html` - thêm button "Upload PDF" trong tab Overview
- ⚠️ **Cần API mới:**
  - `POST /api/papers/{paperId}/pdf` (upload file)
  - Hoặc `PATCH /api/papers/{paperId}` với `pdfUrl` trong body

---

#### 3.2. Trang Bulk Import ⭐⭐⭐⭐
**Đánh giá: HỢP LÝ**

**Đề xuất:**
- Import CSV danh sách DOI

**Khuyến nghị:**
- ✅ **NÊN LÀM** - Tạo `import.html`
- ⚠️ **Cần API mới:**
  - `POST /api/papers/bulk-import` (nhận CSV file, trả về kết quả import)

---

#### 3.3. Trang Setting ⭐⭐⭐⭐
**Đánh giá: HỢP LÝ**

**Đề xuất:**
- API keys (SerpAPI, OpenAlex)
- AI model version
- Cron settings

**Khuyến nghị:**
- ✅ **NÊN LÀM** - Tạo `settings.html`
- ⚠️ **Cần API mới:**
  - `GET /api/settings`
  - `PATCH /api/settings` (update config)
- ⚠️ **Lưu ý:** API keys nên lưu trong `application.properties` hoặc environment variables, không nên lưu trong DB

---

## 📋 TỔNG KẾT ĐÁNH GIÁ

### ✅ **ĐỀ XUẤT RẤT HỢP LÝ - NÊN LÀM NGAY:**

1. ✅ **Trang Chi tiết Paper** (3 tabs) - Core feature
2. ✅ **Dashboard Tổng Quan** - Quan trọng cho admin
3. ✅ **Trang Review Paper** - Cần cho workflow
4. ✅ **Trang Crawler Logs** - Debugging & monitoring
5. ✅ **Trang Bulk Import** - Tiết kiệm thời gian

### ⚠️ **ĐỀ XUẤT HỢP LÝ - CÓ THỂ LÀM SAU:**

6. ⚠️ **Quản lý Keywords** - Hữu ích nhưng không urgent
7. ⚠️ **Quản lý Research Fields** - Tương tự keywords
8. ⚠️ **Quản lý Authors** - Có thể tích hợp vào search
9. ⚠️ **Quản lý Journal/Conference** - Có thể tích hợp vào detail page
10. ⚠️ **Upload PDF thủ công** - Có thể tích hợp vào detail page
11. ⚠️ **AI Model Version** - Có thể tích hợp vào detail page hoặc settings

### ❌ **KHÔNG CẦN (theo yêu cầu):**

12. ❌ **Quản lý User/Role** - Người dùng đã yêu cầu bỏ qua

---

## 🎯 KHUYẾN NGHỊ THỨ TỰ ƯU TIÊN

### **Phase 1: Core Features (Ưu tiên cao)**
1. **Trang Chi tiết Paper** (`detail.html`) - 3 tabs
2. **Dashboard Tổng Quan** (`dashboard.html`) - Cần API stats mới
3. **Nâng cấp Admin Panel** (`index.html`) - Thêm bulk actions, reviewer column
4. **Trang Review Paper** (`review.html`) - Hoặc tích hợp vào detail.html

### **Phase 2: Management Pages (Ưu tiên trung bình)**
5. **Trang Crawler Logs** (`logs.html`)
6. **Trang Bulk Import** (`import.html`)
7. **Trang Settings** (`settings.html`)

### **Phase 3: Entity Management (Ưu tiên thấp)**
8. **Quản lý Keywords** (`keywords.html`)
9. **Quản lý Research Fields** (`fields.html`)
10. **Quản lý Authors** (`authors.html`)
11. **Quản lý Journals/Conferences** (`journals.html`, `conferences.html`)

---

## 🛠️ CẦN BỔ SUNG API

### **Stats APIs (cho Dashboard):**
- `GET /api/stats/papers-by-status`
- `GET /api/stats/papers-by-year`
- `GET /api/stats/top-authors?limit=10`
- `GET /api/stats/top-journals?limit=10`
- `GET /api/stats/trending-keywords?limit=10`
- `GET /api/stats/citation-distribution`

### **Management APIs:**
- `GET /api/logs/crawl?...` (crawler logs)
- `POST /api/papers/bulk-import` (CSV import)
- `GET /api/keywords`, `POST /api/keywords`, `PATCH /api/keywords/{id}`, `DELETE /api/keywords/{id}`
- `POST /api/keywords/merge` (gộp keywords)
- `GET /api/authors?q={name}`
- CRUD cho ResearchField, Journal, Conference, Publisher

### **Settings API:**
- `GET /api/settings`
- `PATCH /api/settings`

---

## 🎨 LAYOUT ĐỀ XUẤT

### **Sidebar Menu:**
```
📊 Dashboard
📄 Papers
   - Danh sách
   - Tìm kiếm
   - Import
🔍 Search External
👤 Review Queue
📚 Authors
🏷️ Keywords
🔬 Research Fields
📖 Journals & Conferences
📋 Logs
⚙️ Settings
```

### **Theme:**
- ✅ Đề xuất: **Xanh đậm (#1c1f4a)** giống Scopus - Đã dùng trong `index.html` và `search.html`
- Hoặc: Tím đậm giống Semantic Scholar

---

## ✅ KẾT LUẬN

**Đề xuất giao diện RẤT HỢP LÝ và ĐẦY ĐỦ** cho hệ thống Research Paper Management.

**Tổng số màn hình đề xuất:** 15 (trừ user management = 14)

**Khuyến nghị:**
- ✅ Bắt đầu với **Phase 1** (4 màn hình core)
- ⚠️ Cần bổ sung ~15 API endpoints mới
- ✅ Có thể tích hợp một số tính năng vào các trang hiện có thay vì tạo trang riêng
- ✅ Giữ nguyên theme xanh đậm hiện tại (đã đẹp)

---

*Đánh giá ngày: 2025-12-01*

