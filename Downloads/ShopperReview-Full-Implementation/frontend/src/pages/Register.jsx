import React, { useState } from "react";
import { useNavigate } from "react-router-dom";

export default function Register() {
  const [name, setName] = useState("");
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState("");
  const navigate = useNavigate();

  const handleRegister = (e) => {
    e.preventDefault();
    if (!email || !password) {
      setError("Email and password are required!");
      return;
    }

    const users = JSON.parse(localStorage.getItem("users")) || [];
    const userExists = users.find((user) => user.email === email);

    if (userExists) {
      setError("User already exists! Please login.");
      return;
    }

    const newUser = { name: name || "", email, password };
    users.push(newUser);
    localStorage.setItem("users", JSON.stringify(users));

    alert("Registration successful! Please login.");
    navigate("/login");
  };

  return (
    <div style={styles.page}>
      <div style={styles.card}>
        <h2 style={styles.title}>ShopperReview App</h2>

        {error && <div style={styles.error}>{error}</div>}

        <form style={styles.form} onSubmit={handleRegister}>
          <input
            type="text"
            placeholder="Name (optional)"
            value={name}
            onChange={(e) => setName(e.target.value)}
            style={styles.input}
          />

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
            Register
          </button>
        </form>

        <p style={{ marginTop: 15 }}>
          Already have an account?{" "}
          <button
            style={styles.linkButton}
            onClick={() => navigate("/login")}
          >
            Login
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
    backgroundColor: "#b3c0ccff",
  },
  card: {
    width: 400,
    padding: 40,
    backgroundColor: "#9f8cb3ff",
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
    border: "1px solid #7d0535ff",
    fontSize: 16,
  },
  buttonBlue: {
    padding: "12px",
    backgroundColor: "#720948ff",
    color: "#b7b3b3ff",
    border: "none",
    borderRadius: 6,
    cursor: "pointer",
    fontSize: 16,
  },
  linkButton: {
    background: "none",
    border: "none",
    color: "#b7085ae6",
    textDecoration: "underline",
    cursor: "pointer",
    fontSize: 14,
  },
};
