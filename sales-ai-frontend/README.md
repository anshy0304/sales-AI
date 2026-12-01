# Sales AI Forecast Dashboard

React + Vite frontend for the sales forecasting and analytics API. The app is implemented in JavaScript and JSX.

## Run locally

Use Node.js 22 or newer. From this folder, install dependencies and start the development server:

```sh
npm ci
npm run dev
```

Open the local URL printed by Vite (normally http://localhost:5173). To verify a production build, run `npm run build`; to serve that build locally, run `npm run preview`.

## Backend

The dashboard connects to `http://localhost:8000` by default. Start the companion backend to use products, stores, forecasts, KPI summaries, chat, and pipeline actions. To use another backend address, set `VITE_API_BASE_URL` in a `.env` file in this folder, then restart Vite.
