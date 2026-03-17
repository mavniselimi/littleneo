import { Link, useNavigate } from "react-router-dom";
import { useAuth } from "../context/AuthContext";
import "./Navbar.css";

export default function Navbar() {
  const { user, logout } = useAuth();
  const navigate = useNavigate();

  async function handleLogout() {
    await logout();
    navigate("/login");
  }

  return (
    <nav className="navbar">

      <div className="navbar-left">
        <h2 className="logo">LittleNeo</h2>
      </div>

      {user && (
        <div className="navbar-center">
          <Link to="/test">Test</Link>
          <Link to="/results">Results</Link>
        </div>
      )}

      <div className="navbar-right">

        {!user && (
          <>
            <Link to="/login">Login</Link>
            <Link to="/register">Register</Link>
          </>
        )}

        {user && (
          <>
            <span className="welcome">Hoş geldin, {user.username}</span>
            <button className="logout-btn" onClick={handleLogout}>
              Logout
            </button>
          </>
        )}

      </div>

    </nav>
  );
}