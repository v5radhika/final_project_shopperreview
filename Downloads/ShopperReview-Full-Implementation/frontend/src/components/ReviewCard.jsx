// src/components/ReviewCard.jsx
import React from 'react';

export default function ReviewCard({ review }) {
  return (
    <div className="border p-4 mb-4 rounded shadow">
      <h3 className="font-bold">{review?.title}</h3>

      <p className="text-gray-700">
        {review?.review}
      </p>

      <p className="text-sm text-gray-500">
        {review?.store_location} –
        {review?.date}/{review?.month}/{review?.year}
      </p>

      <p className="text-yellow-500">
        Rating: {review?.["review-label"]}/5
      </p>
    </div>
  );
}
