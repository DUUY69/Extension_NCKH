# 📊 Đánh giá Tính năng Hệ thống Paper Management

## ✅ 1. Tính năng Thu thập (Collect / Import)

### 1.1. Trình bắt bài báo từ Web (Web Importer)
**✅ ĐÃ CÓ:**
- ✅ Chrome Extension (`Extension_AI_RESEARCH`) - Tự động lấy DOI từ trang web
- ✅ Import qua DOI từ OpenAlex API
- ✅ Tự động lấy: Title, Authors, DOI, Journal, Năm xuất bản, PDF URL
- ✅ Endpoint: `POST /api/papers/save?doi={doi}`

**❌ THIẾU:**
- ❌ Import trực tiếp từ URL bài báo (không cần DOI)
- ❌ Auto-detect metadata từ HTML page
- ❌ Browser bookmarklet (như Zotero Connector)

### 1.2. Import file theo kiểu
**❌ THIẾU HOÀN TOÀN:**
- ❌ Import PDF file
- ❌ Import BibTex (.bib)
- ❌ Import EndNote XML
- ❌ Import RIS (.ris)
- ❌ Import CSV
- ❌ Batch import nhiều file cùng lúc

### 1.3. Tự đọc metadata từ PDF
**❌ THIẾU:**
- ❌ PDF parser để extract metadata
- ❌ Auto-detect DOI từ PDF
- ❌ Extract text từ PDF
- ❌ OCR cho scanned PDF

---

## ✅ 2. Tính năng Tổ chức & Quản lý (Organize)

### 2.1. Quản lý theo thư mục / tag
**⚠️ MỘT PHẦN:**
- ✅ Keywords (tự động từ OpenAlex)
- ✅ Research Fields (tự động từ OpenAlex)
- ✅ Status management (IMPORTED, REVIEWING, VALIDATED, FLAGGED, ARCHIVED)
- ❌ **THIẾU:** Custom Tags/Labels do user tạo
- ❌ **THIẾU:** Folders/Projects để nhóm bài báo
- ❌ **THIẾU:** Collections/Categories tùy chỉnh
- ❌ **THIẾU:** Notes/Annotations trên bài báo
- ❌ **THIẾU:** PDF highlight & annotation
- ❌ **THIẾU:** PDF viewer tích hợp

### 2.2. Tìm kiếm nâng cao
**✅ ĐÃ CÓ:**
- ✅ Filter theo năm (yearFrom, yearTo)
- ✅ Filter theo tác giả (author)
- ✅ Filter theo DOI
- ✅ Filter theo keyword
- ✅ Filter theo research field
- ✅ Filter theo số citations (minCitations, maxCitations)
- ✅ Filter theo status
- ✅ Full-text search trong title (parameter `q`)
- ✅ Pagination và sorting

**❌ THIẾU:**
- ❌ Full-text search trong PDF content
- ❌ Full-text search trong abstract
- ❌ Advanced boolean operators (AND, OR, NOT)
- ❌ Search history
- ❌ Saved searches

### 2.3. Cloud Sync
**❌ THIẾU HOÀN TOÀN:**
- ❌ Đồng bộ giữa nhiều thiết bị
- ❌ Mobile app
- ❌ Web app accessible từ mọi nơi
- ❌ Offline mode

---

## ⚠️ 3. Tính năng Phân tích (Analysis / AI support)

### 3.1. Graph phân tích (ResearchRabbit / Connected Papers)
**❌ THIẾU:**
- ❌ Citation network graph
- ❌ Paper nào ảnh hưởng đến paper nào
- ❌ Visualization quan hệ trích dẫn
- ❌ Topic discovery graph
- ❌ Related papers visualization (chỉ có API, không có graph)

**✅ CÓ MỘT PHẦN:**
- ✅ Related papers API (`/api/papers/{paperId}/related`) - tìm papers có chung keywords

### 3.2. Tóm tắt bằng AI
**⚠️ CÓ NHƯNG KHÔNG PHẢI AI THẬT:**
- ✅ Summary (heuristic-based, không phải AI)
- ✅ Keywords (từ OpenAlex)
- ✅ Key highlights (heuristic)
- ✅ Recommendations (heuristic)
- ✅ Warnings (heuristic)
- ❌ **THIẾU:** AI-powered summary thật sự (GPT, Claude, etc.)
- ❌ **THIẾU:** Auto-extract: Method, Dataset, Results, Limitations, Research Goals

### 3.3. Trích xuất thông tin từ PDF
**❌ THIẾU:**
- ❌ PDF text extraction
- ❌ Auto-extract Methods section
- ❌ Auto-extract Dataset information
- ❌ Auto-extract Results
- ❌ Auto-extract Limitations
- ❌ Auto-extract Research Objectives

**✅ CÓ:**
- ✅ Quality assessment (heuristic-based)
- ✅ Impact metrics calculation
- ✅ Journal quality assessment

---

## ❌ 4. Tính năng Trích dẫn – Xuất tài liệu tham khảo (Cite / Export)

### 4.1. Tự tạo trích dẫn
**❌ THIẾU HOÀN TOÀN:**
- ❌ APA format
- ❌ IEEE format
- ❌ MLA format
- ❌ Chicago format
- ❌ Vancouver format
- ❌ Harvard format
- ❌ Custom citation format

### 4.2. Plugin cho Word / Google Docs
**❌ THIẾU HOÀN TOÀN:**
- ❌ Word add-in
- ❌ Google Docs add-on
- ❌ Chèn citation vào document
- ❌ Generate bibliography
- ❌ Auto-update citations

### 4.3. Xuất danh sách
**❌ THIẾU HOÀN TOÀN:**
- ❌ Export BibTex
- ❌ Export RIS
- ❌ Export CSL JSON
- ❌ Export PDF/DOCX bibliography
- ❌ Export CSV
- ❌ Export EndNote XML

---

## ❌ 5. Tính năng Cộng tác (Collaboration)

**❌ THIẾU HOÀN TOÀN:**
- ❌ Share thư viện với người khác
- ❌ Gửi bài báo cho thành viên
- ❌ Comment/notes chung
- ❌ Thông báo khi có bài mới (alerts)
- ❌ User accounts và permissions
- ❌ Team/Group management
- ❌ Activity feed

**✅ CÓ MỘT PHẦN:**
- ✅ Review feedback system (nhưng chỉ local, không share)

---

## ⚠️ 6. Tính năng Đánh giá độ tin cậy (Quality / Credibility)

### 6.1. scite.ai style analysis
**❌ THIẾU:**
- ❌ Phân loại citations: Supporting, Contrasting, Mentioning
- ❌ Citation context analysis

### 6.2. Semantic Scholar style
**⚠️ CÓ MỘT PHẦN:**
- ✅ Citation count tracking
- ✅ Impact metrics (citations per year, trend)
- ✅ Highly influential paper detection
- ❌ **THIẾU:** Influential citation analysis
- ❌ **THIẾU:** Topic graph visualization

**✅ CÓ:**
- ✅ Quality score (0-100) - heuristic-based
- ✅ Journal quality assessment (Impact Factor, Quartile)
- ✅ Author credibility assessment
- ✅ Recency score
- ✅ Manual review score system

---

## 📈 Tổng kết

Đã có (khoảng 30–35%)

1. Thu thập:
Chrome Extension để import từ web
Import qua DOI từ OpenAlex
Tự động lấy metadata cơ bản

2. Tìm kiếm:
Filter: năm, tác giả, keyword, field, citations, status
Full-text search trong title
Pagination và sorting

3. Phân tích:
Quality score (heuristic)
Recommendations & warnings
Impact metrics
Related papers discovery

4. Quản lý:
Status workflow (IMPORTED → REVIEWING → VALIDATED/FLAGGED)
Review feedback system
Keywords & Research Fields (tự động)
-------------------------------------------
Thiếu (khoảng 65–70%)

1. Import file:
PDF, BibTex, RIS, EndNote, CSV

2. Tổ chức:
Custom Tags/Labels
Folders/Projects
PDF annotation & highlight
Full-text search trong PDF

3. Trích dẫn:
Citation formats (APA, IEEE, MLA, Chicago, etc.)
Word/Google Docs plugins
Export BibTex, RIS, CSL JSON

4. Cộng tác:
Share libraries
Team features
Alerts/notifications

5. AI thật:
GPT/Claude integration
PDF text extraction
Structured data extraction (Methods, Results, etc.)

6. Visualization:
Citation network graph
Topic discovery graph

---

## 🎯 Ưu tiên phát triển tiếp theo

### Priority 1 (High Impact):
1. **File Import** - BibTex, RIS, CSV (dễ implement, high value)
2. **Citation Export** - APA, IEEE formats (essential feature)
3. **Custom Tags** - User-defined tags (improves organization)
4. **PDF Text Extraction** - Enable full-text search

### Priority 2 (Medium Impact):
5. **PDF Annotation** - Highlight và notes trên PDF
6. **AI Summary** - Tích hợp GPT/Claude API
7. **Graph Visualization** - Citation network visualization
8. **Export Formats** - BibTex, RIS export

### Priority 3 (Nice to Have):
9. **Collaboration** - Share libraries, team features
10. **Word Plugin** - Citation manager plugin
11. **Cloud Sync** - Multi-device sync
12. **Mobile App** - iOS/Android app

