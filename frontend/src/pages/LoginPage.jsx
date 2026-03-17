import { useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import { loginUser } from "../api/api.js";
import { useAuth } from "../context/AuthContext";
import "./LoginPage.css";

export default function LoginPage() {
  const navigate = useNavigate();
  const { login } = useAuth();

  const [formData, setFormData] = useState({
    email: "",
    password: "",
  });

  const [result, setResult] = useState(null);
  const [loading, setLoading] = useState(false);

  async function handleSubmit(e) {
    e.preventDefault();
    setLoading(true);

    try {
      const data = await loginUser(formData);
      setResult(data);

      if (data.success) {
        login(data);
        navigate("/test");
      }
    } catch (error) {
      setResult({
        success: false,
        message: "Login sırasında hata oluştu.",
      });
      console.error(error);
    } finally {
      setLoading(false);
    }
  }

  return (
    <div className="login-container">
      <div className="login-card">
        <h1 className="login-title">LittleNeo</h1>
        <p className="login-subtitle">
          Personality testine kaldığın yerden devam et.
        </p>

        <form onSubmit={handleSubmit} className="login-form">
          <input
            type="email"
            placeholder="Email"
            value={formData.email}
            onChange={(e) =>
              setFormData({ ...formData, email: e.target.value })
            }
          />

          <input
            type="password"
            placeholder="Password"
            value={formData.password}
            onChange={(e) =>
              setFormData({ ...formData, password: e.target.value })
            }
          />

          <button type="submit" disabled={loading}>
            {loading ? "Logging in..." : "Login"}
          </button>
        </form>

        {result && (
          <p className={result.success ? "success" : "error"}>
            {result.message}
          </p>
        )}

        <p className="register-link">
          Hesabın yok mu? <Link to="/register">Register</Link>
        </p>
      </div>
    </div>
  );
}