export const styles = {
    page: {
        display: "flex",
        minHeight: "100vh",
        background: "#f3f4f6",
        overflow: "hidden",
    },

    formWrapper: {
        width: "60%",
        maxWidth: 640,
        padding: "30px 70px",
        background: "#f3f4f6",
        boxShadow: "0 25px 70px rgba(0,0,0,0)",
        position: "relative",
        display: "flex",
        flexDirection: "column",
        justifyContent: "center",
        zIndex: 2,
    },

    promo: {
        width: "40%",
        background: "linear-gradient(135deg, #6366f1 0%, #4338ca 55%, #312e81 0%)",
        color: "#ffffff",
        padding: "60px 60px",
        position: "fixed",
        right: "-40px",
        paddingLeft: "80px",
        top: "-20px",
        height: "100vh",
        clipPath: "polygon(12% 0, 100% 0, 100% 100%, 0 100%)",
        display: "flex",
        flexDirection: "column",
        justifyContent: "center",
        boxShadow: "-40px 0 80px rgba(99,102,241,0.35)",
        zIndex: 1,
    },

    promoContent: {
        padding: "0 60px 60px 120px",
        maxWidth: "480px",
    },

    title: {
        marginBottom: 20,
    },

    input: {
        width: "100%",
        padding: "12px 14px",
        marginBottom: 12,
        borderRadius: 8,
        border: "1px solid #d1d5db",
        fontSize: 14,
        boxSizing: "border-box",
    },

    submit: {
        marginTop: 10,
        padding: 12,
        borderRadius: 8,
        border: "none",
        background: "#4f46e5",
        color: "#fff",
        fontSize: 16,
        cursor: "pointer",
    },

    roleSwitchWrapper: {
        position: "absolute",
        top: "20px",
        right: "20px",
    },

    roleSwitch: {
        display: "flex",
        background: "#f1f5f9",
        borderRadius: "999px",
        padding: "4px",
        gap: "4px",
    },

    roleButton: {
        border: "none",
        background: "transparent",
        padding: "8px 16px",
        borderRadius: "999px",
        cursor: "pointer",
        fontSize: "14px",
        fontWeight: 500,
        color: "#475569",
        transition: "all 0.2s ease",
    },

    roleButtonActive: {
        background: "#4f46e5",
        color: "#ffffff",
        boxShadow: "0 4px 12px rgba(79,70,229,0.35)",
    },

    loginHint: {
        marginTop: 16,
        textAlign: "center",
    },
    fieldError: {
        color: "#ef4444",
        fontSize: "12px",
        marginTop: "-8px",
        marginBottom: "10px",
    },
    loginLink: {
        marginLeft: 6,
        paddingTop: "60px",
        color: "#4f46e5",
        cursor: "pointer",
        fontWeight: 600,
        textAlign: "center",
        textDecoration: "none",
    },
    label: {
        display: "block",
        fontSize: "14px",
        fontWeight: 500,
        color: "#334155",
        marginBottom: "6px",
    },

    required: {
        color: "#ef4444",
        marginLeft: "2px",
    },

};
export default styles;
