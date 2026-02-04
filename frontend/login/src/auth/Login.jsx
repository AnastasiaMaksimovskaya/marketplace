import React from "react";
import { Link } from "react-router-dom";
import { styles } from "./styles";

function Login() {
    return (
        <div style={styles.page}>
            {/* Левая часть — форма */}
            <div style={styles.formWrapper}>
                <h2 style={styles.title}>Вход</h2>

                <input
                    style={styles.input}
                    type="email"
                    placeholder="Email"
                />

                <input
                    style={styles.input}
                    type="password"
                    placeholder="Пароль"
                />

                <button style={styles.submit}>
                    Войти
                </button>

                <div style={styles.loginHint}>
                    Нет аккаунта?
                    <Link to="/register" style={styles.loginLink}>
                        Зарегистрироваться
                    </Link>
                </div>
            </div>

            {/* Правая часть — агитация */}
            <div style={styles.promo}>
                <div style={styles.promoContent}>
                <h1>MarketPlace</h1>
                <p>С нами уже 120 000+ пользователей</p>
                <p>Покупайте и продавайте безопасно</p>
                </div>
            </div>
        </div>
    );
}

export default Login;
