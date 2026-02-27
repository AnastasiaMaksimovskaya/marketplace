import {useState, useEffect} from "react";
import {Link, useNavigate, useSearchParams} from "react-router-dom";
import styles from "./styles";
import api from "../api";

function Login() {
    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [loading, setLoading] = useState(false);
    const navigate = useNavigate();

    const [searchParams] = useSearchParams();
    const [message, setMessage] = useState(null);

    useEffect(() => {
        const verified = searchParams.get("verified");
        if (verified === "true") {
            setMessage("Почта успешно подтверждена!");
        } else if (verified === "false") {
            setMessage("Ссылка для подтверждения недействительна или устарела.");
        }
    }, [searchParams]);

    const handleSubmit = async (e) => {
        e.preventDefault();
        setLoading(true);

        try {
            const payload = {email, password};

            const response = await api.post("/auth/login", payload,   { withCredentials: true });

            const {accessToken} = response.data;

            if (!accessToken) throw new Error("Нет токена");

            localStorage.setItem("accessToken", accessToken);

            navigate("/");

        } catch (error) {
            console.error("Ошибка логина:", error);
            alert("Неверный email или пароль");
        } finally {
            setLoading(false);
        }
    };

    return (
        <div>
            {message && <div style={{ color: "green", marginBottom: "10px" }}>{message}</div>}
            <div style={styles.page}>
                <div style={styles.formWrapper}>
                    <h2 style={styles.title}>Вход</h2>

                    <form onSubmit={handleSubmit}>
                        <input
                            style={styles.input}
                            type="email"
                            placeholder="Email"
                            value={email}
                            onChange={(e) => setEmail(e.target.value)}
                            required
                        />

                        <input
                            style={styles.input}
                            type="password"
                            placeholder="Пароль"
                            value={password}
                            onChange={(e) => setPassword(e.target.value)}
                            required
                        />

                        <button
                            type="submit"
                            style={{...styles.submit, width: "100%"}}
                            disabled={loading}
                        >
                            {loading ? "Входим..." : "Войти"}
                        </button>
                    </form>

                    <div style={styles.loginHint}>
                        Нет аккаунта?{" "}
                        <Link to="/register" style={styles.loginLink}>
                            Зарегистрироваться
                        </Link>
                    </div>
                </div>

                <div style={styles.promo}>
                    <div style={styles.promoContent}>
                        <h1>MarketPlace</h1>
                        <p>С нами уже 120 000+ пользователей</p>
                        <p>Покупайте и продавайте безопасно</p>
                    </div>
                </div>
            </div>
        </div>
    );
}

export default Login;