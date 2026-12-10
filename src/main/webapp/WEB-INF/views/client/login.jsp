<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Đăng nhập - Phone Store</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <style>
        :root {
            --brand-dark: #0f172a;
            --brand-navy: #1e293b;
            --brand-primary: #2563eb;
            --brand-primary-hover: #1d4ed8;
            --brand-accent: #38bdf8;
            --surface-bg: #f1f5f9;
            --text-muted: #64748b;
        }

        body {
            min-height: 100vh;
            background:
                radial-gradient(circle at 12% 18%, rgba(37, 99, 235, 0.12), transparent 36%),
                radial-gradient(circle at 88% 82%, rgba(56, 189, 248, 0.14), transparent 38%),
                linear-gradient(135deg, #f8fafc 0%, var(--surface-bg) 100%);
            font-family: system-ui, -apple-system, "Segoe UI", Roboto, "Helvetica Neue", Arial, sans-serif;
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 1.5rem 1rem;
            color: var(--brand-dark);
        }

        .auth-wrapper {
            width: 100%;
            max-width: 960px;
        }

        .auth-card {
            border: 1px solid rgba(15, 23, 42, 0.08);
            border-radius: 1.25rem;
            overflow: hidden;
            box-shadow: 0 24px 60px -20px rgba(15, 23, 42, 0.22);
            background-color: #ffffff;
        }

        .brand-panel {
            background: linear-gradient(155deg, var(--brand-dark) 0%, var(--brand-navy) 58%, #1e3a8a 100%);
            color: #ffffff;
            padding: 2.75rem 2.25rem;
            position: relative;
            overflow: hidden;
            display: flex;
            flex-direction: column;
            justify-content: space-between;
        }

        .brand-panel::before,
        .brand-panel::after {
            content: "";
            position: absolute;
            border-radius: 50%;
            pointer-events: none;
        }

        .brand-panel::before {
            width: 240px;
            height: 240px;
            top: -80px;
            right: -70px;
            background: radial-gradient(circle, rgba(56, 189, 248, 0.22), transparent 70%);
        }

        .brand-panel::after {
            width: 200px;
            height: 200px;
            bottom: -75px;
            left: -65px;
            background: radial-gradient(circle, rgba(37, 99, 235, 0.28), transparent 70%);
        }

        .brand-logo {
            display: inline-flex;
            align-items: center;
            gap: 0.65rem;
            color: #ffffff;
            text-decoration: none;
            font-weight: 700;
            font-size: 1.35rem;
            letter-spacing: -0.02em;
            position: relative;
            z-index: 1;
        }

        .brand-logo-icon {
            width: 42px;
            height: 42px;
            border-radius: 0.85rem;
            background: linear-gradient(135deg, var(--brand-primary), var(--brand-accent));
            display: inline-flex;
            align-items: center;
            justify-content: center;
            font-size: 1.25rem;
            box-shadow: 0 8px 20px rgba(37, 99, 235, 0.35);
        }

        .brand-headline {
            font-weight: 700;
            font-size: 1.65rem;
            line-height: 1.3;
            margin-top: 2rem;
            margin-bottom: 0.75rem;
            position: relative;
            z-index: 1;
        }

        .brand-subtitle {
            color: rgba(226, 232, 240, 0.85);
            font-size: 0.95rem;
            line-height: 1.6;
            margin-bottom: 2rem;
            position: relative;
            z-index: 1;
        }

        .feature-list {
            list-style: none;
            padding: 0;
            margin: 0;
            display: grid;
            gap: 0.9rem;
            position: relative;
            z-index: 1;
        }

        .feature-item {
            display: flex;
            align-items: center;
            gap: 0.75rem;
            font-size: 0.9rem;
            color: #e2e8f0;
        }

        .feature-icon {
            width: 34px;
            height: 34px;
            border-radius: 0.65rem;
            background: rgba(255, 255, 255, 0.1);
            border: 1px solid rgba(255, 255, 255, 0.14);
            color: var(--brand-accent);
            display: inline-flex;
            align-items: center;
            justify-content: center;
            flex-shrink: 0;
        }

        .brand-footer {
            margin-top: 2rem;
            padding-top: 1.25rem;
            border-top: 1px solid rgba(255, 255, 255, 0.12);
            font-size: 0.82rem;
            color: rgba(203, 213, 225, 0.75);
            position: relative;
            z-index: 1;
        }

        .form-panel {
            padding: 2.75rem 2.5rem;
        }

        .back-home-link {
            display: inline-flex;
            align-items: center;
            gap: 0.4rem;
            color: var(--text-muted);
            text-decoration: none;
            font-size: 0.875rem;
            font-weight: 500;
            transition: color 0.2s ease;
        }

        .back-home-link:hover {
            color: var(--brand-primary);
        }

        .auth-title {
            font-weight: 700;
            font-size: 1.6rem;
            letter-spacing: -0.02em;
            color: var(--brand-dark);
        }

        .auth-subtitle {
            color: var(--text-muted);
            font-size: 0.92rem;
        }

        .form-label {
            font-weight: 600;
            font-size: 0.875rem;
            color: #334155;
            margin-bottom: 0.4rem;
        }

        .input-group-custom .input-group-text {
            background-color: #f8fafc;
            border-color: #cbd5e1;
            color: var(--text-muted);
            border-right: 0;
        }

        .input-group-custom .form-control {
            border-color: #cbd5e1;
            border-left: 0;
            padding-top: 0.65rem;
            padding-bottom: 0.65rem;
            font-size: 0.95rem;
        }

        .input-group-custom .form-control:focus {
            box-shadow: none;
            border-color: var(--brand-primary);
        }

        .input-group-custom:focus-within .input-group-text,
        .input-group-custom:focus-within .btn-toggle-password {
            border-color: var(--brand-primary);
            color: var(--brand-primary);
            background-color: #eff6ff;
        }

        .input-group-custom:focus-within {
            border-radius: 0.5rem;
            box-shadow: 0 0 0 0.2rem rgba(37, 99, 235, 0.16);
        }

        .btn-toggle-password {
            background-color: #f8fafc;
            border: 1px solid #cbd5e1;
            border-left: 0;
            color: var(--text-muted);
            transition: all 0.2s ease;
        }

        .btn-toggle-password:hover {
            color: var(--brand-dark);
            background-color: #f1f5f9;
        }

        .btn-auth-submit {
            background: linear-gradient(135deg, var(--brand-primary) 0%, var(--brand-primary-hover) 100%);
            border: none;
            border-radius: 0.65rem;
            padding: 0.78rem 1.25rem;
            font-weight: 600;
            font-size: 0.98rem;
            letter-spacing: 0.01em;
            box-shadow: 0 10px 22px -10px rgba(37, 99, 235, 0.65);
            transition: transform 0.18s ease, box-shadow 0.18s ease;
        }

        .btn-auth-submit:hover {
            transform: translateY(-1px);
            box-shadow: 0 14px 26px -10px rgba(29, 78, 216, 0.75);
        }

        .alert-custom {
            border-radius: 0.75rem;
            font-size: 0.9rem;
            border: 1px solid transparent;
        }

        .alert-success.alert-custom {
            background-color: #ecfdf5;
            border-color: #a7f3d0;
            color: #065f46;
        }

        .alert-danger.alert-custom {
            background-color: #fef2f2;
            border-color: #fecaca;
            color: #991b1b;
        }

        .auth-divider {
            display: flex;
            align-items: center;
            gap: 0.75rem;
            color: #94a3b8;
            font-size: 0.82rem;
            margin: 1.5rem 0 1.25rem;
        }

        .auth-divider::before,
        .auth-divider::after {
            content: "";
            flex: 1;
            height: 1px;
            background-color: #e2e8f0;
        }

        @media (max-width: 991.98px) {
            .brand-panel {
                padding: 2rem 1.75rem;
            }
            .brand-headline {
                margin-top: 1.25rem;
                font-size: 1.35rem;
            }
            .feature-list,
            .brand-footer {
                display: none;
            }
            .form-panel {
                padding: 2rem 1.5rem;
            }
        }
    </style>
</head>
<body>
<div class="auth-wrapper">
    <div class="auth-card">
        <div class="row g-0">
            <!-- Cot gioi thieu thuong hieu -->
            <div class="col-lg-5 brand-panel">
                <div>
                    <a href="${pageContext.request.contextPath}/home" class="brand-logo">
                        <span class="brand-logo-icon">
                            <i class="bi bi-phone-fill"></i>
                        </span>
                        <span>Phone Store</span>
                    </a>

                    <h1 class="brand-headline">Thế giới smartphone chính hãng trong tầm tay</h1>
                    <p class="brand-subtitle mb-lg-4 mb-0">
                        Đăng nhập để quản lý giỏ hàng, thanh toán nhanh chóng qua QR hoặc COD và theo dõi trạng thái đơn hàng mọi lúc.
                    </p>

                    <ul class="feature-list">
                        <li class="feature-item">
                            <span class="feature-icon"><i class="bi bi-patch-check-fill"></i></span>
                            <span>100% điện thoại chính hãng, bảo hành uy tín</span>
                        </li>
                        <li class="feature-item">
                            <span class="feature-icon"><i class="bi bi-qr-code-scan"></i></span>
                            <span>Hỗ trợ thanh toán mã QR và COD tiện lợi</span>
                        </li>
                        <li class="feature-item">
                            <span class="feature-icon"><i class="bi bi-truck"></i></span>
                            <span>Giao hàng nhanh toàn quốc, tra cứu đơn trực tuyến</span>
                        </li>
                    </ul>
                </div>

                <div class="brand-footer">
                    <i class="bi bi-shield-lock me-1"></i>
                    Thông tin tài khoản được bảo vệ an toàn bằng mã hóa BCrypt.
                </div>
            </div>

            <!-- Cot bieu mau dang nhap -->
            <div class="col-lg-7 form-panel">
                <div class="d-flex justify-content-between align-items-center mb-4">
                    <span class="badge rounded-pill text-bg-light border text-secondary px-3 py-2 fw-medium">
                        <i class="bi bi-person-badge me-1 text-primary"></i>Tài khoản thành viên
                    </span>
                    <a href="${pageContext.request.contextPath}/home" class="back-home-link">
                        <i class="bi bi-arrow-left"></i>
                        <span>Về trang chủ</span>
                    </a>
                </div>

                <div class="mb-4">
                    <h2 class="auth-title mb-1">Chào mừng trở lại</h2>
                    <p class="auth-subtitle mb-0">Vui lòng nhập tên đăng nhập và mật khẩu để tiếp tục mua sắm.</p>
                </div>

                <!-- Thong bao thanh cong tu Session (sau khi dang ky thanh cong) -->
                <c:if test="${not empty sessionScope.successMsg}">
                    <div class="alert alert-success alert-custom alert-dismissible fade show d-flex align-items-start gap-2" role="alert">
                        <i class="bi bi-check-circle-fill mt-1 flex-shrink-0"></i>
                        <div><c:out value="${sessionScope.successMsg}"/></div>
                        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Đóng"></button>
                    </div>
                    <c:remove var="successMsg" scope="session"/>
                </c:if>

                <!-- Thong bao loi dang nhap tu Request -->
                <c:if test="${not empty error}">
                    <div class="alert alert-danger alert-custom alert-dismissible fade show d-flex align-items-start gap-2" role="alert">
                        <i class="bi bi-exclamation-triangle-fill mt-1 flex-shrink-0"></i>
                        <div><c:out value="${error}"/></div>
                        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Đóng"></button>
                    </div>
                </c:if>

                <form action="${pageContext.request.contextPath}/login" method="post" novalidate id="loginForm">
                    <div class="mb-3">
                        <label for="username" class="form-label">Tên đăng nhập</label>
                        <div class="input-group input-group-custom">
                            <span class="input-group-text">
                                <i class="bi bi-person"></i>
                            </span>
                            <input type="text"
                                   class="form-control"
                                   id="username"
                                   name="username"
                                   value="<c:out value='${username}'/>"
                                   placeholder="Nhập tên đăng nhập của bạn"
                                   autocomplete="username"
                                   required
                                   autofocus>
                        </div>
                        <div class="invalid-feedback">Vui lòng nhập tên đăng nhập.</div>
                    </div>

                    <div class="mb-4">
                        <label for="password" class="form-label">Mật khẩu</label>
                        <div class="input-group input-group-custom">
                            <span class="input-group-text">
                                <i class="bi bi-lock"></i>
                            </span>
                            <input type="password"
                                   class="form-control"
                                   id="password"
                                   name="password"
                                   placeholder="Nhập mật khẩu"
                                   autocomplete="current-password"
                                   required>
                            <button type="button"
                                    class="btn btn-toggle-password"
                                    id="togglePassword"
                                    aria-label="Hiện hoặc ẩn mật khẩu">
                                <i class="bi bi-eye"></i>
                            </button>
                        </div>
                        <div class="invalid-feedback">Vui lòng nhập mật khẩu.</div>
                    </div>

                    <button type="submit" class="btn btn-primary btn-auth-submit w-100">
                        <i class="bi bi-box-arrow-in-right me-2"></i>Đăng nhập
                    </button>
                </form>

                <div class="auth-divider">hoặc</div>

                <div class="text-center">
                    <p class="mb-0 text-secondary" style="font-size: 0.93rem;">
                        Bạn chưa có tài khoản Phone Store?
                        <a href="${pageContext.request.contextPath}/register"
                           class="fw-semibold text-decoration-none text-primary ms-1">
                            Đăng ký ngay
                        </a>
                    </p>
                </div>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<script>
    (function () {
        const toggleBtn = document.getElementById("togglePassword");
        const passwordInput = document.getElementById("password");
        if (toggleBtn && passwordInput) {
            toggleBtn.addEventListener("click", function () {
                const isPassword = passwordInput.type === "password";
                passwordInput.type = isPassword ? "text" : "password";
                const icon = toggleBtn.querySelector("i");
                if (icon) {
                    icon.className = isPassword ? "bi bi-eye-slash" : "bi bi-eye";
                }
            });
        }

        const loginForm = document.getElementById("loginForm");
        if (loginForm) {
            loginForm.addEventListener("submit", function (event) {
                const usernameEl = document.getElementById("username");
                const passwordEl = document.getElementById("password");
                let valid = true;

                if (!usernameEl.value.trim()) {
                    usernameEl.classList.add("is-invalid");
                    usernameEl.closest(".mb-3").querySelector(".invalid-feedback").style.display = "block";
                    valid = false;
                } else {
                    usernameEl.classList.remove("is-invalid");
                    usernameEl.closest(".mb-3").querySelector(".invalid-feedback").style.display = "";
                }

                if (!passwordEl.value) {
                    passwordEl.classList.add("is-invalid");
                    passwordEl.closest(".mb-4").querySelector(".invalid-feedback").style.display = "block";
                    valid = false;
                } else {
                    passwordEl.classList.remove("is-invalid");
                    passwordEl.closest(".mb-4").querySelector(".invalid-feedback").style.display = "";
                }

                if (!valid) {
                    event.preventDefault();
                }
            });
        }
    })();
</script>
</body>
</html>
