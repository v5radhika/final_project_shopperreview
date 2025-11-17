// src/pages/Reviews.jsx
import React, { useEffect, useState } from "react";
import api from "../utils/api";
import { useNavigate } from "react-router-dom";

export default function Reviews() {
  const [reviews, setReviews] = useState([]); // all reviews
  const [filteredReviews, setFilteredReviews] = useState([]); // filtered reviews after search
  const [loading, setLoading] = useState(true);

  const [page, setPage] = useState(0);
  const size = 20; // items per page

  const [searchInput, setSearchInput] = useState("");
  const navigate = useNavigate();

  // Load all reviews from backend
  const loadAllReviews = async () => {
    try {
      setLoading(true);
      const res = await api.get(`/api/reviews?page=0&size=463`); // get all reviews
      const allReviews = res.data.content || [];

      // Add sequential displayId starting at 1
      const formattedReviews = allReviews.map((r, index) => ({
        ...r,
        displayId: index + 1,
      }));

      setReviews(formattedReviews);
      setFilteredReviews(formattedReviews);
    } catch (error) {
      console.error("Failed to load reviews", error);
      setReviews([]);
      setFilteredReviews([]);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    loadAllReviews();
  }, []);

  // Handle search across all reviews
  const handleSearch = () => {
    const filter = searchInput.trim().toLowerCase();
    if (!filter) {
      setFilteredReviews(reviews);
      setPage(0);
      return;
    }

    const filtered = reviews.filter(
      (r) =>
        r.store_location.toLowerCase().includes(filter) ||
        r.displayId.toString() === filter
    );
    setFilteredReviews(filtered);
    setPage(0); // reset page to 0 after search
  };

  // Paginate filtered reviews
  const paginatedReviews = filteredReviews.slice(
    page * size,
    page * size + size
  );

  const addBookmark = (review) => {
    const existing = JSON.parse(localStorage.getItem("bookmarks")) || [];
    if (existing.some((b) => b.reviewId === review.id)) {
      alert("Already Bookmarked!");
      return;
    }

    const newEntry = {
      id: Date.now(),
      reviewId: review.id,
      title: review.title,
      review: review.review,
      store: review.store_location,
      year: review.year,
      note: "Saved from review page",
    };

    existing.push(newEntry);
    localStorage.setItem("bookmarks", JSON.stringify(existing));
    alert("Bookmark added!");
    navigate("/bookmarks");
  };

  if (loading) return <p>Loading reviews...</p>;

  const totalPages = Math.ceil(filteredReviews.length / size);

  return (
    <div className="p-4 space-y-4">
      <h1 className="text-2xl font-bold mb-4">Customer Reviews</h1>

      {/* Search by country or review ID */}
      <div className="flex gap-2 mb-4">
        <input
          type="text"
          placeholder="Search by country or review ID"
          value={searchInput}
          onChange={(e) => setSearchInput(e.target.value)}
          className="border p-2 rounded flex-1"
        />
        <button
          onClick={handleSearch}
          className="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700"
        >
          Search
        </button>
      </div>

      <div className="bg-gray-100 p-3 rounded mb-4 text-sm">
        <p>
          <strong>Total Reviews:</strong> {filteredReviews.length}
        </p>
        <p>
          <strong>Page:</strong> {page + 1} / {totalPages}
        </p>
      </div>

      {paginatedReviews.length === 0 && (
        <p className="text-red-600 font-semibold">
          {searchInput
            ? `No reviews found for "${searchInput}"`
            : "No reviews found."}
        </p>
      )}

      {paginatedReviews.map((r) => (
        <div
          key={r.id}
          className="border p-4 rounded shadow bg-white flex flex-col"
        >
          <h3 className="font-bold text-lg">{r.title}</h3>
          <p className="mt-2">{r.review}</p>
          <p className="mt-2 text-sm text-gray-500">
            Review ID: {r.displayId} | Store: {r.store_location} | Year: {r.year}
          </p>

          <button
            className="mt-3 px-4 py-2 rounded text-white bg-blue-600 hover:bg-blue-700 self-start"
            onClick={() => addBookmark(r)}
          >
            ⭐ Add Bookmark
          </button>
        </div>
      ))}

      {/* Pagination */}
      <div className="flex justify-between mt-6">
        <button
          disabled={page === 0}
          onClick={() => setPage((prev) => prev - 1)}
          className="px-4 py-2 bg-gray-700 text-white rounded disabled:bg-gray-400"
        >
          Previous
        </button>

        <button
          disabled={page + 1 >= totalPages}
          onClick={() => setPage((prev) => prev + 1)}
          className="px-4 py-2 bg-blue-700 text-white rounded disabled:bg-gray-400"
        >
          Next
        </button>
      </div>
    </div>
  );
}
