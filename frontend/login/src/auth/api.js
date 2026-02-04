import axios from "axios";
import { toast } from "react-toastify";

const api = axios.create({
    baseURL: "http://localhost:8080",
    timeout: 5000,
});

api.interceptors.response.use(
    response => response,
    error => {
        const msg = error.response?.data?.message;
        if (msg) {
            toast.error(msg);
        } else {
            toast.error("Unexpected error");
        }

        return Promise.reject(error);
    }
);

export default api;
