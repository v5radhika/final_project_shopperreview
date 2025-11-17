import React, { useState } from "react";
import { useNavigate } from "react-router-dom";

export default function Login({ setIsLoggedIn }) {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState("");
  const navigate = useNavigate();

  const handleLogin = (e) => {
    e.preventDefault();

    const users = JSON.parse(localStorage.getItem("users")) || [];
    const findUser = users.find(
      (user) => user.email === email && user.password === password
    );

    if (!findUser) {
      setError("Invalid email or password!");
      return;
    }

    localStorage.setItem("loggedInUser", JSON.stringify(findUser));
    setIsLoggedIn(true);

    alert("Login successful!");
    navigate("/");
  };

  return (
    <div style={styles.page}>
      <div style={styles.card}>
        <h2 style={styles.title}>ShopperReview App</h2>

        {error && <div style={styles.error}>{error}</div>}

        <form style={styles.form} onSubmit={handleLogin}>
          <input
            type="email"
            placeholder="Email"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            style={styles.input}
          />

          <input
            type="password"
            placeholder="Password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            style={styles.input}
          />

          <button type="submit" style={styles.buttonBlue}>
            Login
          </button>
        </form>

        <p style={{ marginTop: 15 }}>
          New user?{" "}
          <button
            style={styles.linkButton}
            onClick={() => navigate("/register")}
          >
            Register
          </button>
        </p>
      </div>
    </div>
  );
}

const styles = {
  page: {
    display: "flex",
    alignItems: "center",
    justifyContent: "center",
    height: "100vh",
    backgroundColor: "#888e94ff",
  },
  card: {
    width: 400,
    padding: 40,
    backgroundColor: "#aca8aeff",
    borderRadius: 12,
    boxShadow: "0 4px 12px rgba(0,0,0,0.15)",
    textAlign: "center",
  },
  title: { fontSize: 24, marginBottom: 25, fontWeight: "bold" },
  error: { color: "red", marginBottom: 15 },
  form: { display: "flex", flexDirection: "column", gap: 15 },
  inputGroup: { display: "flex" },
  input: {
    flex: 1,
    padding: "10px",
    borderRadius: 6,
    border: "1px solid #888",
    fontSize: 16,
  },
  buttonBlue: {
    padding: "12px",
    backgroundColor: "#5491d5ff",
    color: "#fff",
    border: "none",
    borderRadius: 6,
    cursor: "pointer",
    fontSize: 16,
  },
  linkButton: {
    background: "none",
    border: "none",
    color: "#830858ff",
    textDecoration: "underline",
    cursor: "pointer",
    fontSize: 14,
  },
};
