import React from "react";

const RegistrationSuccess = () => {
    return (
        <div style={styles.wrapper}>
            <div style={styles.card}>
                <h1 style={styles.title}>🎉 Registration successful</h1>

                <p style={styles.text}>
                    Thank you for registering in <strong>Marketplace</strong>.
                </p>

                <p style={styles.text}>
                    We have sent a confirmation email to your inbox.
                    Please click the link in the email to activate your account.
                </p>

                <p style={styles.hint}>
                    If you don’t see the email, check your spam folder.
                </p>
            </div>
        </div>
    );
};

const styles = {
    wrapper: {
        minHeight: "100vh",
        display: "flex",
        justifyContent: "center",
        alignItems: "center",
        backgroundColor: "#f6f6f6",
        padding: "16px",
    },
    card: {
        maxWidth: "480px",
        backgroundColor: "#ffffff",
        padding: "32px",
        borderRadius: "12px",
        textAlign: "center",
        boxShadow: "0 10px 30px rgba(0,0,0,0.1)",
    },
    title: {
        marginBottom: "16px",
        color: "#111827",
    },
    text: {
        fontSize: "16px",
        color: "#374151",
        marginBottom: "12px",
    },
    hint: {
        fontSize: "14px",
        color: "#6b7280",
        marginTop: "20px",
    },
};

export default RegistrationSuccess;
