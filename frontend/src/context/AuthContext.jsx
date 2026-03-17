import { createContext, useContext, useEffect, useState } from "react";
import { logoutUser } from "../api/api.js";

const AuthContext = createContext();

export function AuthProvider({ children }) {
  const [user, setUser] = useState(null);

  useEffect(() => {
    const userId = localStorage.getItem("userId");
    const username = localStorage.getItem("username");
    const email = localStorage.getItem("email");

    if (userId && username && email) {
      setUser({
        userId: Number(userId),
        username,
        email,
      });
    }
  }, []);

  function login(userData) {
    localStorage.setItem("userId", String(userData.userId));
    localStorage.setItem("username", userData.username);
    localStorage.setItem("email", userData.email);

    localStorage.removeItem("profileResultId");

    setUser({
      userId: userData.userId,
      username: userData.username,
      email: userData.email,
    });
  }

  async function logout() {
    try {
      await logoutUser();
    } catch (e) {
      console.error("Logout request failed:", e);
    }

    localStorage.removeItem("profileResultId");
    localStorage.removeItem("userId");
    localStorage.removeItem("username");
    localStorage.removeItem("email");

    setUser(null);
  }

  return (
    <AuthContext.Provider value={{ user, login, logout }}>
      {children}
    </AuthContext.Provider>
  );
}

export function useAuth() {
  return useContext(AuthContext);
}