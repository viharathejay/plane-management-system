cd ~/Desktop/plane-management-backend
cat > README.md << 'EOF'
# ✈️ Plane Management System - Backend

Java Spring Boot REST API for managing airplane seat bookings.

## 🚀 Features
- 🎫 Book airplane seats
- ❌ Cancel bookings
- 🔍 Search available seats
- 📊 View all tickets and total sales
- 💾 Persistent ticket storage

## 🛠️ Tech Stack
- Java 17
- Spring Boot 3.1.5
- Maven
- REST API

## 📦 Installation
```bash
# Clone the repository
git clone https://github.com/viharathejay/plane-management-system.git
cd plane-management-system

# Build and run
mvn clean install
mvn spring-boot:run
```

Backend runs at: **http://localhost:8080**

## 📡 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/seating-plan` | Get current seating layout |
| POST | `/api/buy-seat` | Book a seat |
| DELETE | `/api/cancel-seat` | Cancel a booking |
| GET | `/api/first-available` | Find first available seat |
| GET | `/api/tickets` | Get all tickets & total sales |
| GET | `/api/search-ticket` | Search for a ticket |

## 🎯 Seating Layout
- **Row A:** 14 seats
- **Row B:** 12 seats
- **Row C:** 12 seats
- **Row D:** 14 seats

**Total: 52 seats**

## 💰 Pricing
- Seats 1-5: **£200**
- Seats 6-9: **£150**
- Seats 10+: **£180**

## 📁 Project Structure
```
src/main/java/com/planemanagement/
├── PlaneManagementApplication.java
├── controller/
│   └── PlaneController.java
└── model/
    ├── Person.java
    └── Ticket.java
```

## 🔗 Frontend
React frontend: [plane-management-frontend](https://github.com/viharathejay/plane-management-frontend)

## 👨‍💻 Author
**Vihara**

## 📄 License
MIT License
EOF

git add README.md
git commit -m "Add professional README documentation"
git push
