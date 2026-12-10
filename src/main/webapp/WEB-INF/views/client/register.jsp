<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Đăng ký tài khoản - Phone Store</title>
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
                radial-gradient(circle at 10% 15%, rgba(37, 99, 235, 0.12), transparent 36%),
                radial-gradient(circle at 90% 85%, rgba(56, 189, 248, 0.14), transparent 38%),
                linear-gradient(135deg, #f8fafc 0%, var(--surface-bg) 100%);
            font-family: system-ui, -apple-system, "Segoe UI", Roboto, "Helvetica Neue", Arial, sans-serif;
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 1.75rem 1rem;
            color: var(--brand-dark);
        }

        .auth-wrapper {
            width: 100%;
            max-width: 1060px;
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
            width: 210px;
            height: 210px;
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
            font-size: 1.6rem;
            line-height: 1.32;
            margin-top: 2rem;
            margin-bottom: 0.75rem;
            position: relative;
            z-index: 1;
        }

        .brand-subtitle {
            color: rgba(226, 232, 240, 0.85);
            font-size: 0.94rem;
            line-height: 1.6;
            margin-bottom: 2rem;
            position: relative;
            z-index: 1;
        }

        .benefit-list {
            list-style: none;
            padding: 0;
            margin: 0;
            display: grid;
            gap: 0.9rem;
            position: relative;
            z-index: 1;
        }

        .benefit-item {
            display: flex;
            align-items: center;
            gap: 0.75rem;
            font-size: 0.9rem;
            color: #e2e8f0;
        }

        .benefit-icon {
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
            padding: 2.4rem 2.5rem;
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
            font-size: 1.55rem;
            letter-spacing: -0.02em;
            color: var(--brand-dark);
        }

        .auth-subtitle {
            color: var(--text-muted);
            font-size: 0.9rem;
        }

        .form-label {
            font-weight: 600;
            font-size: 0.85rem;
            color: #334155;
            margin-bottom: 0.35rem;
        }

        .required-mark {
            color: #dc2626;
            margin-left: 0.15rem;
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
            padding-top: 0.58rem;
            padding-bottom: 0.58rem;
            font-size: 0.93rem;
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

        .field-hint {
            font-size: 0.78rem;
            color: var(--text-muted);
            margin-top: 0.3rem;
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
            background-color: #fef2f2;
            border: 1px solid #fecaca;
            color: #991b1b;
        }

        .auth-divider {
            display: flex;
            align-items: center;
            gap: 0.75rem;
            color: #94a3b8;
            font-size: 0.82rem;
            margin: 1.35rem 0 1.1rem;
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
                padding: 1.9rem 1.65rem;
            }
            .brand-headline {
                margin-top: 1.15rem;
                font-size: 1.35rem;
            }
            .benefit-list,
            .brand-footer {
                display: none;
            }
            .form-panel {
                padding: 1.9rem 1.45rem;
            }
        }
    </style>
</head>
<body>
<div class="auth-wrapper">
    <div class="auth-card">
        <div class="row g-0">
            <!-- Cot gioi thieu thuong hieu -->
            <div class="col-lg-4 brand-panel">
                <div>
                    <a href="${pageContext.request.contextPath}/home" class="brand-logo">
                        <span class="brand-logo-icon">
                            <i class="bi bi-phone-fill"></i>
                        </span>
                        <span>Phone Store</span>
                    </a>

                    <h1 class="brand-headline">Tạo tài khoản khách hàng mới</h1>
                    <p class="brand-subtitle mb-lg-4 mb-0">
                        Trở thành thành viên của Phone Store để đặt mua điện thoại nhanh hơn và quản lý lịch sử đơn hàng thuận tiện.
                    </p>

                    <ul class="benefit-list">
                        <li class="benefit-item">
                            <span class="benefit-icon"><i class="bi bi-bag-check-fill"></i></span>
                            <span>Lưu sẵn thông tin giao hàng cho các lần đặt tiếp theo</span>
                        </li>
                        <li class="benefit-item">
                            <span class="benefit-icon"><i class="bi bi-receipt-cutoff"></i></span>
                            <span>Theo dõi chi tiết trạng thái giao hàng &amp; thanh toán QR</span>
                        </li>
                        <li class="benefit-item">
                            <span class="benefit-icon"><i class="bi bi-headset"></i></span>
                            <span>Hỗ trợ bảo hành và chăm sóc khách hàng tận tâm</span>
                        </li>
                    </ul>
                </div>

                <div class="brand-footer">
                    <i class="bi bi-lock-fill me-1"></i>
                    Cam kết bảo mật thông tin cá nhân của khách hàng.
                </div>
            </div>

            <!-- Cot bieu mau dang ky -->
            <div class="col-lg-8 form-panel">
                <div class="d-flex justify-content-between align-items-center mb-3">
                    <span class="badge rounded-pill text-bg-light border text-secondary px-3 py-2 fw-medium">
                        <i class="bi bi-person-plus-fill me-1 text-primary"></i>Đăng ký mới
                    </span>
                    <a href="${pageContext.request.contextPath}/home" class="back-home-link">
                        <i class="bi bi-arrow-left"></i>
                        <span>Về trang chủ</span>
                    </a>
                </div>

                <div class="mb-3">
                    <h2 class="auth-title mb-1">Đăng ký tài khoản</h2>
                    <p class="auth-subtitle mb-0">Điền đầy đủ thông tin bên dưới để bắt đầu mua sắm tại Phone Store.</p>
                </div>

                <!-- Thong bao loi dang ky tu Request -->
                <c:if test="${not empty error}">
                    <div class="alert alert-danger alert-custom alert-dismissible fade show d-flex align-items-start gap-2" role="alert">
                        <i class="bi bi-exclamation-triangle-fill mt-1 flex-shrink-0"></i>
                        <div><c:out value="${error}"/></div>
                        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Đóng"></button>
                    </div>
                </c:if>

                <form action="${pageContext.request.contextPath}/register" method="post" id="registerForm">
                    <div class="row g-3">
                        <div class="col-md-6">
                            <label for="username" class="form-label">
                                Tên đăng nhập<span class="required-mark">*</span>
                            </label>
                            <div class="input-group input-group-custom">
                                <span class="input-group-text"><i class="bi bi-person"></i></span>
                                <input type="text"
                                       class="form-control"
                                       id="username"
                                       name="username"
                                       value="<c:out value='${userInput.username}'/>"
                                       placeholder="vd: nguyenvana_99"
                                       pattern="[a-zA-Z0-9_]{4,20}"
                                       title="4–20 ký tự, chỉ gồm chữ cái không dấu, số và dấu gạch dưới (_)"
                                       autocomplete="username"
                                       required>
                            </div>
                            <div class="field-hint">4–20 ký tự (chữ không dấu, số, dấu gạch dưới).</div>
                        </div>

                        <div class="col-md-6">
                            <label for="fullName" class="form-label">
                                Họ và tên<span class="required-mark">*</span>
                            </label>
                            <div class="input-group input-group-custom">
                                <span class="input-group-text"><i class="bi bi-person-vcard"></i></span>
                                <input type="text"
                                       class="form-control"
                                       id="fullName"
                                       name="fullName"
                                       value="<c:out value='${userInput.full_name}'/>"
                                       placeholder="Nguyễn Văn A"
                                       autocomplete="name"
                                       required>
                            </div>
                        </div>

                        <div class="col-md-6">
                            <label for="email" class="form-label">
                                Email<span class="required-mark">*</span>
                            </label>
                            <div class="input-group input-group-custom">
                                <span class="input-group-text"><i class="bi bi-envelope"></i></span>
                                <input type="email"
                                       class="form-control"
                                       id="email"
                                       name="email"
                                       value="<c:out value='${userInput.email}'/>"
                                       placeholder="example@email.com"
                                       autocomplete="email"
                                       required>
                            </div>
                        </div>

                        <div class="col-md-6">
                            <label for="phone" class="form-label">
                                Số điện thoại<span class="required-mark">*</span>
                            </label>
                            <div class="input-group input-group-custom">
                                <span class="input-group-text"><i class="bi bi-telephone"></i></span>
                                <input type="tel"
                                       class="form-control"
                                       id="phone"
                                       name="phone"
                                       value="<c:out value='${userInput.phone}'/>"
                                       placeholder="0912345678"
                                       pattern="0[0-9]{9,10}"
                                       title="Số điện thoại gồm 10–11 chữ số và bắt đầu bằng số 0"
                                       autocomplete="tel"
                                       required>
                            </div>
                            <div class="field-hint">Gồm 10–11 chữ số, bắt đầu bằng số 0.</div>
                        </div>

                        <div class="col-12">
                            <label for="address" class="form-label">Địa chỉ giao hàng</label>
                            <div class="input-group input-group-custom">
                                <span class="input-group-text"><i class="bi bi-geo-alt"></i></span>
                                <input type="text"
                                       class="form-control"
                                       id="address"
                                       name="address"
                                       value="<c:out value='${userInput.address}'/>"
                                       placeholder="Số nhà, đường, phường/xã, quận/huyện, tỉnh/thành phố"
                                       autocomplete="street-address">
                            </div>
                        </div>

                        <div class="col-md-6">
                            <label for="password" class="form-label">
                                Mật khẩu<span class="required-mark">*</span>
                            </label>
                            <div class="input-group input-group-custom">
                                <span class="input-group-text"><i class="bi bi-lock"></i></span>
                                <input type="password"
                                       class="form-control"
                                       id="password"
                                       name="password"
                                       placeholder="Tối thiểu 6 ký tự"
                                       minlength="6"
                                       autocomplete="new-password"
                                       required>
                                <button type="button"
                                        class="btn btn-toggle-password"
                                        data-target="password"
                                        aria-label="Hiện hoặc ẩn mật khẩu">
                                    <i class="bi bi-eye"></i>
                                </button>
                            </div>
                            <div class="field-hint">Mật khẩu phải có ít nhất 6 ký tự.</div>
                        </div>

                        <div class="col-md-6">
                            <label for="confirmPassword" class="form-label">
                                Xác nhận mật khẩu<span class="required-mark">*</span>
                            </label>
                            <div class="input-group input-group-custom">
                                <span class="input-group-text"><i class="bi bi-shield-check"></i></span>
                                <input type="password"
                                       class="form-control"
                                       id="confirmPassword"
                                       name="confirmPassword"
                                       placeholder="Nhập lại mật khẩu"
                                       minlength="6"
                                       autocomplete="new-password"
                                       required>
                                <button type="button"
                                        class="btn btn-toggle-password"
                                        data-target="confirmPassword"
                                        aria-label="Hiện hoặc ẩn mật khẩu xác nhận">
                                    <i class="bi bi-eye"></i>
                                </button>
                            </div>
                            <div id="passwordMatchHint" class="field-hint"></div>
                        </div>
                    </div>

                    <button type="submit" class="btn btn-primary btn-auth-submit w-100 mt-4">
                        <i class="bi bi-person-check-fill me-2"></i>Đăng ký tài khoản
                    </button>
                </form>

                <div class="auth-divider">hoặc</div>

                <div class="text-center">
                    <p class="mb-0 text-secondary" style="font-size: 0.93rem;">
                        Đã có tài khoản Phone Store?
                        <a href="${pageContext.request.contextPath}/login"
                           class="fw-semibold text-decoration-none text-primary ms-1">
                            Đăng nhập ngay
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
        document.querySelectorAll(".btn-toggle-password").forEach(function (button) {
            button.addEventListener("click", function () {
                const targetId = button.getAttribute("data-target");
                const input = document.getElementById(targetId);
                if (!input) {
                    return;
                }
                const isPassword = input.type === "password";
                input.type = isPassword ? "text" : "password";
                const icon = button.querySelector("i");
                if (icon) {
                    icon.className = isPassword ? "bi bi-eye-slash" : "bi bi-eye";
                }
            });
        });

        const passwordInput = document.getElementById("password");
        const confirmInput = document.getElementById("confirmPassword");
        const matchHint = document.getElementById("passwordMatchHint");

        function validatePasswordMatch() {
            if (!confirmInput.value) {
                confirmInput.setCustomValidity("");
                matchHint.textContent = "";
                matchHint.className = "field-hint";
                return;
            }
            if (passwordInput.value !== confirmInput.value) {
                confirmInput.setCustomValidity("Mật khẩu xác nhận không khớp!");
                matchHint.textContent = "Mật khẩu xác nhận chưa khớp.";
                matchHint.className = "field-hint text-danger";
            } else {
                confirmInput.setCustomValidity("");
                matchHint.textContent = "Mật khẩu xác nhận khớp.";
                matchHint.className = "field-hint text-success";
            }
        }

        if (passwordInput && confirmInput) {
            passwordInput.addEventListener("input", validatePasswordMatch);
            confirmInput.addEventListener("input", validatePasswordMatch);
        }
    })();
</script>
</body>
</html>
