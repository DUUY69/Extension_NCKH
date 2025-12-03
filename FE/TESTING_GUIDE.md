# 🧪 Hướng dẫn Test Frontend

## 🚀 Bước 1: Khởi động Backend

```bash
cd Paper-API
./mvnw spring-boot:run
```

Backend sẽ chạy tại: `http://localhost:8080`

## 🌐 Bước 2: Khởi động Frontend

```bash
cd FE
npx serve admin -p 3000
```

Frontend sẽ chạy tại: `http://localhost:3000`

## 📋 Bước 3: Test từng trang

### 1. **Trang Home** (`home.html`)
- URL: `http://localhost:3000/home.html`
- Kiểm tra: Hiển thị menu, kiểm tra kết nối backend

### 2. **Trang Papers** (`index.html`)
- URL: `http://localhost:3000/index.html`
- Test:
  - ✅ Hiển thị danh sách papers
  - ✅ Filter theo status
  - ✅ Checkbox multi-select
  - ✅ Bulk actions (Archive, Validate, Flag)
  - ✅ Click vào title → chuyển đến detail page
  - ✅ Thay đổi status từ dropdown

### 3. **Trang Tìm kiếm** (`search.html`)
- URL: `http://localhost:3000/search.html`
- Test:
  - ✅ Nhập các filters (q, status, yearFrom/To, citations, keyword, author, field)
  - ✅ Click "Tìm kiếm" → hiển thị kết quả
  - ✅ Click vào row → mở detail panel
  - ✅ Xem related papers

### 4. **Trang Chi tiết** (`detail.html?id=1`)
- URL: `http://localhost:3000/detail.html?id=1` (thay `1` bằng paperId thực tế)
- Test:
  - ✅ Tab Overview: Hiển thị thông tin cơ bản, authors, keywords, abstract
  - ✅ Tab AI Analysis: Hiển thị score gauge, impact metrics, highlights, recommendations
  - ✅ Tab History: Hiển thị snapshots và review feedback
  - ✅ Chuyển đổi giữa các tabs

### 5. **Trang Dashboard** (`dashboard.html`)
- URL: `http://localhost:3000/dashboard.html`
- Test:
  - ✅ Stats cards hiển thị số liệu
  - ✅ Chart "Papers by Status" (doughnut)
  - ✅ Chart "Papers by Year" (bar)
  - ✅ Chart "Citation Distribution" (bar)
  - ✅ Top Authors table
  - ✅ Top Journals table
  - ✅ Trending Keywords table

### 6. **Trang Review** (`review.html?id=1`)
- URL: `http://localhost:3000/review.html?id=1`
- Test:
  - ✅ Hiển thị thông tin paper
  - ✅ So sánh AI score vs Manual score
  - ✅ Nhập reviewer name, manual score, comment
  - ✅ Click "Lưu Feedback" → lưu thành công
  - ✅ Click "Approve" → chuyển status sang VALIDATED
  - ✅ Click "Reject" hoặc "Flag" → chuyển status

## 🔍 Checklist Test

### ✅ Chức năng cơ bản
- [ ] Tất cả các trang load được
- [ ] Navigation links hoạt động
- [ ] API calls thành công (check Network tab trong DevTools)
- [ ] Không có lỗi JavaScript trong Console

### ✅ UI/UX
- [ ] Responsive trên mobile
- [ ] Colors và fonts hiển thị đúng
- [ ] Hover effects hoạt động
- [ ] Loading states hiển thị khi cần

### ✅ Data Display
- [ ] Tables hiển thị đúng dữ liệu
- [ ] Charts render được (cần internet để load Chart.js)
- [ ] Status pills có màu đúng
- [ ] Links (DOI, PDF) hoạt động

### ✅ Forms & Actions
- [ ] Form validation hoạt động
- [ ] Submit forms thành công
- [ ] Bulk actions hoạt động
- [ ] Status updates thành công

## 🐛 Troubleshooting

### Lỗi CORS
Nếu gặp lỗi CORS, thêm vào `Paper-API/src/main/resources/application.properties`:
```properties
spring.web.cors.allowed-origins=http://localhost:3000,http://localhost:8000
```

### Charts không hiển thị
- Kiểm tra internet connection (Chart.js load từ CDN)
- Hoặc tải Chart.js về local

### API trả về 404
- Kiểm tra backend đã chạy chưa
- Kiểm tra URL API trong code có đúng không
- Kiểm tra paperId có tồn tại trong database không

### Dữ liệu không hiển thị
- Mở DevTools (F12) → Console tab để xem lỗi
- Mở Network tab để xem API responses
- Kiểm tra database có dữ liệu chưa

## 📝 Ghi chú

- Tất cả các trang đều dùng `API_BASE = 'http://localhost:8080'`
- Nếu backend chạy ở port khác, sửa trong từng file HTML
- Để test đầy đủ, cần có ít nhất 1 paper trong database (dùng extension hoặc `POST /api/papers/save?doi=...`)

