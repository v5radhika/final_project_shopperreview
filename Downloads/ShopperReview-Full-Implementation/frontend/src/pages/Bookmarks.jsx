import React, { useEffect, useState } from "react";
import axios from "axios";

export default function Bookmarks() {
  const [bookmarks, setBookmarks] = useState([]);
  const [search, setSearch] = useState("");

  // Load bookmarks from localStorage
  const loadBookmarks = () => {
    const stored = JSON.parse(localStorage.getItem("bookmarks")) || [];
    setBookmarks(stored);
  };

  useEffect(() => {
    loadBookmarks();
  }, []);

  // Check if review exists using backend (for display validation)
  const checkReviewExists = async (id) => {
    try {
      const res = await axios.get(`http://localhost:8080/api/reviews/${id}`);
      return res.data ? true : false;
    } catch (error) {
      return false;
    }
  };

  // Delete bookmark
  const handleDelete = async (id) => {
    const stored = JSON.parse(localStorage.getItem("bookmarks")) || [];
    const updated = stored.filter((item) => item.id !== id);

    localStorage.setItem("bookmarks", JSON.stringify(updated));
    setBookmarks(updated);

    alert("Bookmark deleted!");
  };

  // Filter bookmarks by search text
  const filteredBookmarks = bookmarks.filter((b) =>
    b.reviewId.toString().includes(search.toLowerCase())
  );

  return (
    <div className="p-4 space-y-4">
      <h1 className="text-2xl font-bold mb-4">Bookmarks</h1>

      {/* Search Bar */}
      <input
        type="text"
        placeholder="Search by Review ID..."
        value={search}
        onChange={(e) => setSearch(e.target.value)}
        className="w-full border p-2 rounded mb-4"
      />

      {/* List Bookmarks */}
      {filteredBookmarks.map((b) => (
        <BookmarkItem key={b.id} bookmark={b} handleDelete={handleDelete} />
      ))}

      {filteredBookmarks.length === 0 && (
        <p className="text-gray-600">No matching bookmarks found.</p>
      )}
    </div>
  );
}

// Component to validate Review ID & show result
function BookmarkItem({ bookmark, handleDelete }) {
  const [valid, setValid] = useState(null);

  useEffect(() => {
    const validate = async () => {
      try {
        const res = await axios.get(
          `http://localhost:8080/api/reviews/${bookmark.reviewId}`
        );
        setValid(true);
      } catch {
        setValid(false);
      }
    };

    validate();
  }, [bookmark.reviewId]);

  return (
    <div className="border p-4 rounded shadow bg-white flex justify-between">
      <div>
        <h3 className="font-bold">Review ID: {bookmark.reviewId}</h3>

        {/* Valid / Not Found Message */}
        {valid === null ? (
          <p className="text-gray-500 text-sm">Checking...</p>
        ) : valid ? (
          <p className="text-green-600 text-sm">✔ Review Found</p>
        ) : (
          <p className="text-red-600 text-sm">❌ Review ID Not Found</p>
        )}

        <p className="text-sm text-blue-700">Note: {bookmark.note || "No note"}</p>
      </div>

      <button
        className="px-3 py-1 bg-red-500 text-white rounded hover:bg-red-600"
        onClick={() => handleDelete(bookmark.id)}
      >
        ❌ Delete
      </button>
    </div>
  );
}
