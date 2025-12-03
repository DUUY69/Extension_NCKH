# 🚀 Hướng dẫn chạy Frontend Admin UI

## Cách 1: Dùng `npx serve` (Khuyến nghị)

```bash
# Từ thư mục FE
cd FE
npx serve admin
```

Sau đó mở browser: `http://localhost:3000`

## Cách 2: Dùng Python HTTP Server

```bash
# Từ thư mục FE/admin
cd FE/admin
python -m http.server 8000
```

Sau đó mở browser: `http://localhost:8000`

## Cách 3: Dùng Live Server (VS Code Extension)

1. Cài extension "Live Server" trong VS Code
2. Right-click vào file `index.html`
3. Chọn "Open with Live Server"

## ⚠️ Lưu ý quan trọng

**Backend phải đang chạy trước!**

```bash
# Từ thư mục Paper-API
cd Paper-API
./mvnw spring-boot:run
```

Backend chạy tại: `http://localhost:8080`

## 📋 Danh sách các trang

- **`index.html`** - Admin Panel (danh sách papers, bulk actions)
- **`search.html`** - Tìm kiếm nâng cao với filters
- **`detail.html?id=1`** - Chi tiết paper (3 tabs: Overview, AI Analysis, History)
- **`dashboard.html`** - Dashboard với charts và stats
- **`review.html?id=1`** - Review paper (so sánh AI vs Manual score)

## 🔧 Cấu hình API Base

Tất cả các trang đều dùng:
```javascript
const API_BASE = 'http://localhost:8080';
```

Nếu backend chạy ở port khác, sửa trong từng file HTML.

## 🐛 Troubleshooting

### Lỗi CORS
Nếu gặp lỗi CORS, thêm vào `application.properties`:
```properties
spring.web.cors.allowed-origins=http://localhost:3000,http://localhost:8000
```

### API không hoạt động
- Kiểm tra backend đã chạy chưa: `http://localhost:8080/api/papers/query?page=0&size=10`
- Kiểm tra console browser (F12) để xem lỗi

### Charts không hiển thị
- Kiểm tra internet connection (Chart.js load từ CDN)
- Hoặc tải Chart.js về local và link local

