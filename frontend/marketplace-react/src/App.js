import {Routes, Route, Navigate} from "react-router-dom";

import Register from "./auth/Register";
import Login from "./auth/Login";
import RegistrationSuccess from "./auth/RegistrationSuccess";
import { ToastContainer } from "react-toastify";
import {AuthProvider} from "./contexts/AuthContext";

function App() {
    return (
        <AuthProvider>
            <Routes>
                <Route path="/" element={<Navigate to="/login"/>}/>

                {/* auth */}
                <Route path="/register" element={<Register/>}/>
                <Route path="/registration-success" element={<RegistrationSuccess/>}/>
                <Route path="/login" element={<Login/>}/>
                {/* fallback */}
                <Route path="*" element={<Navigate to="/login"/>}/>
            </Routes>
            <ToastContainer
                position="top-right"
                autoClose={3000}
                hideProgressBar={false}
                closeOnClick
                pauseOnHover
                draggable
                theme="colored"
            />
        </AuthProvider>
    );
}

export default App;
