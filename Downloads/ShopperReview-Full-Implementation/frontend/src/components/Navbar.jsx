import React from "react";
import { Link } from "react-router-dom";

export default function Navbar({ setIsLoggedIn }) {
  const handleLogout = () => {
    localStorage.removeItem("loggedInUser");
    setIsLoggedIn(false);
  };

  return (
    <nav style={styles.navbar}>
      <div style={styles.links}>
        <Link to="/" style={styles.link}>
          Reviews
        </Link>
        <Link to="/bookmarks" style={styles.link}>
          Bookmarks
        </Link>
      </div>
      <button onClick={handleLogout} style={styles.logoutButton}>
        Logout
      </button>
    </nav>
  );
}

const styles = {
  navbar: {
    display: "flex",
    justifyContent: "space-between",
    alignItems: "center",
    padding: "12px 24px",
    backgroundColor: "#c5afd7",
    boxShadow: "0 4px 8px rgba(0,0,0,0.1)",
    borderRadius: 8,
    marginBottom: 20,
  },
  links: {
    display: "flex",
    gap: "20px",
  },
  link: {
    textDecoration: "none",
    fontWeight: "bold",
    fontSize: 16,
    color: "#fff",
  },
  logoutButton: {
    padding: "8px 16px",
    backgroundColor: "#d64329ff",
    color: "#fff",
    border: "none",
    borderRadius: 6,
    cursor: "pointer",
    fontWeight: "bold",
  },
};
