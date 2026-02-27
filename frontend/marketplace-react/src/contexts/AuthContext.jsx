import React, { createContext, useContext, useState, useEffect } from "react";

const AuthContext = createContext(null);

export const useAuth = () => useContext(AuthContext);

export const AuthProvider = ({ children }) => {
    const [accessToken, setAccessToken] = useState(null);
    const [user, setUser] = useState(null);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        const refresh = async () => {
            try {
                const res = await fetch("/auth/refresh", {
                    method: "POST",
                    credentials: "include",
                });

                if (!res.ok) {
                    setAccessToken(null);
                    setUser(null);
                    return;
                }

                const data = await res.json();
                setAccessToken(data.accessToken);
                setUser(data.user);
            } catch (err) {
                console.error("Ошибка при refresh:", err);
                setAccessToken(null);
                setUser(null);
            } finally {
                setLoading(false);
            }
        };

        refresh();
    }, []);

    const login = (token, userData) => {
        setAccessToken(token);
        setUser(userData);
    };

    const logout = async () => {
        // Можно вызвать backend logout для удаления cookie
        await fetch("/auth/logout", {
            method: "POST",
            credentials: "include",
        });

        setAccessToken(null);
        setUser(null);
    };

    return (
        <AuthContext.Provider
            value={{ accessToken, user, login, logout, loading }}
        >
            {children}
        </AuthContext.Provider>
    );
};