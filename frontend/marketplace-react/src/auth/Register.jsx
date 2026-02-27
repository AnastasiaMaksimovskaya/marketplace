import {useState} from "react";
import {useNavigate, Link} from "react-router-dom";
import styles from "./styles";
import api from "../api";

function Register() {
    const navigate = useNavigate();

    const [role, setRole] = useState("BUYER");

    const [form, setForm] = useState({
        lastName: "",
        firstName: "",
        middleName: "",
        email: "",
        password: "",
        confirmPassword: "",
        shopName: "",
    });

    const [errors, setErrors] = useState({});
    const [loading, setLoading] = useState(false);

    /* ---------------- validation helpers ---------------- */

    const isEmailValid = (v) =>
        /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(v);

    const isPasswordValid = (v) =>
        /^[A-Za-z0-9]{7,15}$/.test(v);

    /* ---------------- handlers ---------------- */

    const handleChange = (field) => (e) => {
        setForm((prev) => ({
            ...prev,
            [field]: e.target.value,
        }));

        // очищаем ошибку поля при вводе
        setErrors((prev) => ({
            ...prev,
            [field]: undefined,
        }));
    };

    const validate = () => {
        const e = {};

        if (!form.lastName.trim()) e.lastName = "Введите фамилию";
        if (!form.firstName.trim()) e.firstName = "Введите имя";

        if (!isEmailValid(form.email))
            e.email = "Некорректный email";

        if (!isPasswordValid(form.password))
            e.password =
                "Пароль 7–15 символов, только латиница и цифры";

        if (form.password !== form.confirmPassword)
            e.confirmPassword = "Пароли не совпадают";

        if (role === "SELLER" && !form.shopName.trim())
            e.shopName = "Введите название магазина";

        return e;
    };

    const handleRegister = async () => {
        const validationErrors = validate();
        setErrors(validationErrors);

        if (Object.keys(validationErrors).length > 0) return;

        setLoading(true);

        const payload = {
            email: form.email,
            password: form.password,
            firstName: form.firstName,
            lastName: form.lastName,
            middleName: form.middleName,
            role,
            roleDetailsDto: {
                userRole: role,
            },
        };

        if (role === "SELLER") {
            payload.roleDetailsDto.shopName = form.shopName;
        }

        try {
            const response = await api.post(
                `${process.env.REACT_APP_API_URL}/users/register`, payload
            );
            navigate("/registration-success");
        } catch (e) {
            console.error(e);
        } finally {
            setLoading(false);
        }
    };

    /* ---------------- ui helpers ---------------- */

    const inputStyle = (name) => ({
        ...styles.input,
        borderColor: errors[name] ? "#ef4444" : "#d1d5db",
    });

    /* ---------------- render ---------------- */

    return (
        <div style={styles.page}>
            {/* -------- left / form -------- */}
            <div style={styles.formWrapper}>
                <h2 style={styles.title}>Регистрация</h2>

                {/* role switch */}
                <div style={styles.roleSwitchWrapper}>
                    <div style={styles.roleSwitch}>
                        <button
                            style={{
                                ...styles.roleButton,
                                ...(role === "BUYER" ? styles.roleButtonActive : {}),
                            }}
                            onClick={() => setRole("BUYER")}
                        >
                            Покупатель
                        </button>

                        <button
                            style={{
                                ...styles.roleButton,
                                ...(role === "SELLER" ? styles.roleButtonActive : {}),
                            }}
                            onClick={() => setRole("SELLER")}
                        >
                            Продавец
                        </button>
                    </div>
                </div>

                {/* fields */}
                <label style={styles.label}>
                    Фамилия <span style={styles.required}>*</span>
                </label>
                <input
                    style={inputStyle("lastName")}
                    placeholder="Фамилия"
                    value={form.lastName}
                    onChange={handleChange("lastName")}
                />
                {errors.lastName && (
                    <div style={styles.fieldError}>{errors.lastName}</div>
                )}
                <label style={styles.label}>
                    Имя <span style={styles.required}>*</span>
                </label>
                <input
                    style={inputStyle("firstName")}
                    placeholder="Имя"
                    value={form.firstName}
                    onChange={handleChange("firstName")}
                />
                {errors.firstName && (
                    <div style={styles.fieldError}>{errors.firstName}</div>
                )}
                <label style={styles.label}>
                    Отчество
                </label>
                <input
                    style={styles.input}
                    placeholder="Отчество"
                    value={form.middleName}
                    onChange={handleChange("middleName")}
                />

                {role === "SELLER" && (
                    <>
                        <label style={styles.label}>
                            Названия магазина <span style={styles.required}>*</span>
                        </label>
                        <input
                            style={inputStyle("shopName")}
                            placeholder="Название магазина"
                            value={form.shopName}
                            onChange={handleChange("shopName")}
                        />
                        {errors.shopName && (
                            <div style={styles.fieldError}>
                                {errors.shopName}
                            </div>
                        )}
                    </>
                )}

                <label style={styles.label}>
                    Email <span style={styles.required}>*</span>
                </label>
                <input
                    style={inputStyle("email")}
                    placeholder="Email"
                    value={form.email}
                    onChange={handleChange("email")}
                />
                {errors.email && (
                    <div style={styles.fieldError}>{errors.email}</div>
                )}

                <label style={styles.label}>
                    Пароль <span style={styles.required}>*</span>
                </label>
                <input
                    type="password"
                    style={inputStyle("password")}
                    placeholder="Пароль"
                    value={form.password}
                    onChange={handleChange("password")}
                />
                {errors.password && (
                    <div style={styles.fieldError}>{errors.password}</div>
                )}
                <label style={styles.label}>
                    Подтверждение пароля <span style={styles.required}>*</span>
                </label>
                <input
                    type="password"
                    style={inputStyle("confirmPassword")}
                    placeholder="Подтвердите пароль"
                    value={form.confirmPassword}
                    onChange={handleChange("confirmPassword")}
                />
                {errors.confirmPassword && (
                    <div style={styles.fieldError}>
                        {errors.confirmPassword}
                    </div>
                )}

                <button
                    style={styles.submit}
                    onClick={handleRegister}
                    disabled={loading}
                >
                    {loading ? "Регистрация..." : "Зарегистрироваться"}
                </button>

                <div style={styles.loginLink}>
                    Уже есть аккаунт?{" "}
                    <Link to="/login" style={styles.loginAnchor}>
                        Войти
                    </Link>
                </div>
            </div>

            {/* -------- right / promo -------- */}
            <div style={styles.promo}>
                <div style={styles.promoContent}>
                    <h1>MarketPlace</h1>
                    <p>
                        Более <strong>10 000</strong> пользователей уже с нами.
                        <br/>
                        Присоединяйтесь и начните прямо сейчас!
                    </p>
                </div>
            </div>
        </div>
    );
}

export default Register;
