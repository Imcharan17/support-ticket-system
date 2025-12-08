# Support UI (frontend)

Quick start:

1. Ensure backend runs at: http://localhost:8080
2. Install:
   ```
   npm install
   ```
3. Run dev:
   ```
   npm run dev
   ```
4. Open: http://localhost:5173

Notes:
- Axios instance in `src/api.js` uses `http://localhost:8080/api` by default. Change VITE_API_URL in env if needed.
- Login stores JWT in localStorage under `token`.
