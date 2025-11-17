// src/App.jsx
import React, { useState } from 'react';
import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom';
import Navbar from './components/Navbar';
import Login from './pages/Login';
import Register from './pages/Register';
import Reviews from './pages/Reviews';
import Bookmarks from './pages/Bookmarks';

export default function App() {
  const [isLoggedIn, setIsLoggedIn] = useState(!!localStorage.getItem('token'));

  return (
    <BrowserRouter>
      {isLoggedIn && <Navbar setIsLoggedIn={setIsLoggedIn} />}
      <div className="p-4">
        <Routes>
          {/* Public routes */}
          {!isLoggedIn && (
            <>
              <Route path="/register" element={<Register />} />
              <Route path="/login" element={<Login setIsLoggedIn={setIsLoggedIn} />} />
              <Route path="*" element={<Navigate to="/register" />} />
            </>
          )}

          {/* Protected routes */}
          {isLoggedIn && (
            <>
              <Route path="/" element={<Reviews />} />
              <Route path="/bookmarks" element={<Bookmarks />} />
              <Route path="*" element={<Navigate to="/" />} />
            </>
          )}
        </Routes>
      </div>
    </BrowserRouter>
  );
}
