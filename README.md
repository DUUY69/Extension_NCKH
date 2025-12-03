# 📚 Paper Management System - Extension NCKH

Hệ thống quản lý và phân tích bài báo khoa học với Chrome Extension và Admin Dashboard.

## 🚀 Tính năng chính

### ✅ Đã có
- **Chrome Extension** - Import bài báo từ web qua DOI
- **Admin Dashboard** - Quản lý, tìm kiếm và review bài báo
- **Tìm kiếm nâng cao** - Filter theo năm, tác giả, keyword, field, citations, status
- **Phân tích chất lượng** - Quality score, recommendations, impact metrics
- **Review System** - Đánh giá và feedback cho bài báo
- **Related Papers** - Tìm bài báo liên quan
- **Statistics Dashboard** - Thống kê và biểu đồ

### 📋 Cấu trúc dự án

```
Extension_NCKH/
├── Paper-API/              # Backend API (Spring Boot)
│   ├── src/main/java/      # Java source code
│   └── src/main/resources/ # Configuration files
├── FE/                     # Frontend Admin Dashboard
│   └── admin/              # Admin pages (HTML/JS)
├── Extension_AI_RESEARCH/  # Chrome Extension
│   ├── manifest.json       # Extension manifest
│   ├── popup.html/js       # Extension UI
│   └── popup.js            # Extension logic
└── FEATURE_ASSESSMENT.md   # Đánh giá tính năng
```

## 🛠️ Công nghệ sử dụng

### Backend
- **Spring Boot** - Java framework
- **JPA/Hibernate** - ORM
- **PostgreSQL** - Database
- **OpenAlex API** - Metadata source

### Frontend
- **Vanilla JavaScript** - No framework
- **HTML/CSS** - Admin dashboard
- **Chrome Extension API** - Browser extension

## 📦 Cài đặt

### Backend (Paper-API)
```bash
cd Paper-API
mvn clean install
mvn spring-boot:run
```

Server sẽ chạy tại: `http://localhost:8080`

### Frontend (Admin Dashboard)
Mở file `FE/admin/index.html` trong browser hoặc dùng local server:
```bash
cd FE/admin
python -m http.server 3000
```

Truy cập: `http://localhost:3000/admin/index.html`

### Chrome Extension
1. Mở Chrome → `chrome://extensions/`
2. Bật "Developer mode"
3. Click "Load unpacked"
4. Chọn thư mục `Extension_AI_RESEARCH`

## 🔌 API Endpoints

### Papers
- `GET /api/papers/query` - Tìm kiếm bài báo
- `GET /api/papers/{id}` - Chi tiết bài báo
- `POST /api/papers/save?doi={doi}` - Lưu bài báo từ DOI
- `PATCH /api/papers/{id}` - Cập nhật bài báo
- `GET /api/papers/{id}/related` - Bài báo liên quan

### Review
- `POST /api/papers/{id}/feedback` - Thêm review feedback
- `PATCH /api/admin/papers/{id}/status` - Cập nhật trạng thái

### Search
- `GET /api/search/openalex` - Tìm kiếm trên OpenAlex

## 📊 Database Schema

### Bảng chính
- `paper` - Thông tin bài báo
- `paper_review_feedback` - Review feedback
- `paper_quality_snapshot` - Snapshot phân tích chất lượng
- `keyword` - Từ khóa
- `author` - Tác giả
- `journal`, `conference` - Nơi xuất bản

## 🎯 Roadmap

Xem file [FEATURE_ASSESSMENT.md](FEATURE_ASSESSMENT.md) để biết chi tiết các tính năng đã có và cần phát triển.

### Priority 1
- [ ] File Import (BibTex, RIS, CSV)
- [ ] Citation Export (APA, IEEE)
- [ ] Custom Tags
- [ ] PDF Text Extraction

### Priority 2
- [ ] PDF Annotation
- [ ] AI Summary (GPT/Claude)
- [ ] Graph Visualization
- [ ] Export Formats

## 📝 License

MIT License

## 👥 Contributors

- DUUY69

## 🔗 Links

- Repository: https://github.com/DUUY69/Extension_NCKH.git
- OpenAlex API: https://openalex.org/

