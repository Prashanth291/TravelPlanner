# 🗺️ Dynamic Travel Planner

A web-based **Travel Planner** that helps users find the **shortest path** between places using **Dijkstra’s Algorithm**.  
The app provides a simple UI to add places, define connections (with distance & traffic factor), and calculate the minimum travel cost dynamically.

---

## ✨ Features
- Add **custom places** (nodes) with unique IDs.
- Define **connections (edges)** between places with:
  - Distance
  - Traffic factor (multiplier for distance cost).
- Select **start point** and **destination** from dropdowns.
- Runs **Dijkstra’s Algorithm** to compute the shortest path.
- Displays:
  - ✅ Minimum travel cost
  - ✅ Route path (with place names)
- Validation:
  - Prevents duplicate place names.
  - Checks for invalid edge definitions.
  - Inline error messages for better UX.

---

## 🚀 Tech Stack
- **Frontend:** HTML, CSS, Vanilla JavaScript
- **Algorithm:** Dijkstra (implemented in JS)
- **No frameworks required** (runs directly in browser)

---

## 📂 Project Structure
|
|_ travel_planner.html
|_ app.java
