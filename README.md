# SmartScan AI - Trợ Lý Ghi Chú & Tóm Tắt Tài Liệu Thông Minh

---

## 📌 1. Tên Đề Tài & Mô Tả Dự Án
- **Tên đề tài:** SmartScan AI – Trợ Lý Quản Lý, Tóm Tắt & Trích Xuất Tài Liệu Thông Minh Tích Hợp AI.
- **Mô tả ngắn (Bài toán giải quyết & Người dùng mục tiêu):**
  SmartScan AI là ứng dụng di động được thiết kế nhằm giải quyết bài toán số hóa tài liệu thủ công tốn nhiều thời gian của học sinh, sinh viên và người làm việc văn phòng. Ứng dụng tích hợp công nghệ trí tuệ nhân tạo (Mobile AI) cho phép người dùng quét hình ảnh tài liệu, sách vở hoặc bảng biểu qua camera thời gian thực để trích xuất văn bản tự động (OCR). Sau đó, hệ thống sử dụng mô hình ngôn ngữ lớn (Gemini API) để tóm tắt nội dung chính, trích xuất từ khóa, dịch thuật đa ngôn ngữ và hỗ trợ hỏi đáp trực tiếp dựa trên nội dung tài liệu. Ứng dụng cũng hỗ trợ lưu trữ ghi chú cục bộ an toàn khi ngoại tuyến (Offline Access).
- **Đối tượng người dùng mục tiêu:** Học sinh, sinh viên, nghiên cứu sinh, giảng viên và cán bộ nhân viên văn phòng.

---

## 👥 2. Danh Sách Thành Viên & Phân Công Vai Trò (Vertical Slicing)
- **Tên nhóm:** Nhóm 01 - Mobile AI
- **Danh sách thành viên:**

| STT | Họ và Tên | MSSV | Vai trò chính | Phân công nhiệm vụ theo Vertical Slicing |
|:---:|:---|:---:|:---|:---|
| 1 | **Lê Nguyễn Đăng Khoa** | **2500112301** | **Tech Lead & AI Integrator** | • **Khởi tạo & Quản lý Project**: Thiết lập kiến trúc Android (`libs.versions.toml`, Gradle, ViewBinding, BuildConfig), quản lý Git Repository & Git Flow.<br>• **AI & Networking Module**: Tích hợp Google Gemini API (Text & Multimodal), xây dựng lớp Repository kết nối Retrofit/OkHttp và quản lý bảo mật API Key qua `local.properties`.<br>• **Room Database Module**: Thiết kế Database Schema, Entity, DAO cho Ghi chú (Notes) và Lịch sử Quét (Scan History).<br>• **UI & Kiểm thử**: Thiết kế giao diện Activity/Fragment chuẩn Material Design 3, triển khai ViewBinding và viết Unit Tests / UI Tests. |

---

## 🤖 3. Hướng AI Dự Kiến Tích Hợp
Ứng dụng kết hợp cả công nghệ On-device AI và Cloud-based Generative AI:
1. **CameraX + Google ML Kit (Text Recognition - OCR)**:
   - Quét và nhận diện văn bản (chữ in và chữ viết tay) từ camera thiết bị theo thời gian thực hoặc từ thư viện ảnh.
   - Xử lý trực tiếp trên thiết bị (On-device) đảm bảo tốc độ phản hồi siêu nhanh và bảo mật thông tin.
2. **Google Gemini API (Text & Multimodal)**:
   - **Gemini Text**: Tóm tắt văn bản dài thành các ý chính, rút gọn tài liệu bài giảng, tạo câu hỏi ôn tập (quiz).
   - **Gemini Multimodal**: Phân tích trực tiếp hình ảnh tài liệu/sách vở/bảng biểu để giải đáp thắc mắc, phân tích dữ liệu dạng biểu đồ hoặc dịch thuật đa ngôn ngữ.

---

## 🛠️ 4. Khung Dự Án & Công Nghệ Sử Dụng (Tech Stack)
- **Ngôn ngữ lập trình:** Kotlin (Android Native)
- **Kiến trúc giao diện:** Empty Views Activity, ViewBinding, Material Design 3
- **Quản lý phụ thuộc:** Gradle Version Catalog (`gradle/libs.versions.toml`)
- **Cấu hình môi trường:** BuildConfig & `local.properties` (Bảo mật API Key)
- **Thư viện chính (Dự kiến):**
  - AndroidX Core KTX, AppCompat, ConstraintLayout, Activity KTX
  - CameraX & ML Kit Text Recognition
  - Google GenAI SDK (Gemini API)
  - Room Database & Kotlin Coroutines / Flow

---

## 🔐 5. Hướng Dẫn Cài Đặt & Bảo Mật API Key
1. **Clone repository về máy:**
   ```bash
   git clone https://github.com/ledangk620-blip/do-an-android.git
   ```
2. **Cấu hình Gemini API Key:**
   - Mở tệp `local.properties` tại thư mục gốc của project (tệp này đã được chặn commit bởi `.gitignore`).
   - Thêm dòng cấu hình API Key của bạn:
     ```properties
     GEMINI_API_KEY=your_actual_gemini_api_key_here
     ```
3. **Mở dự án trong Android Studio:**
   - Chọn **File -> Open...** và trỏ tới thư mục dự án.
   - Chờ Gradle Sync hoàn tất và nhấn **Run** để khởi chạy ứng dụng.
