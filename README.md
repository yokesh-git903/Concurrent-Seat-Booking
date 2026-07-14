# 🎬 Concurrent Movie Seat Booking System

A Java Spring Boot web app that demonstrates **thread-safe booking** —
multiple users can try to book the same seat at the exact same time, and
the system guarantees only one of them succeeds (no double-booking).

## 🧱 Tech Stack
- **Backend:** Java 17, Spring Boot 3 (REST API)
- **Concurrency:** `ReentrantLock` (per-seat locking)
- **Frontend:** Plain HTML/CSS/JS (single page, no framework)
- **Deployment:** Render

## 🎯 How it works
1. 12 seats are held in memory, each with its own `ReentrantLock`
2. When a booking request comes in for a seat, the request acquires that
   seat's lock before checking/updating its status
3. If two requests arrive for the **same seat** at the same time, one
   waits for the lock and is correctly told "already booked"
4. Requests for **different seats** don't block each other — only the
   specific seat being contested is locked

## 🧪 Try it yourself
1. Open the live URL in two different browser tabs (or two devices)
2. Enter different names in each tab
3. Click the **same seat number** in both tabs as fast as you can
4. Only one tab will show "successfully booked" — the other will show
   "already booked" — proving there's no race condition

## 🚀 Run locally
```bash
mvn spring-boot:run
```
Visit `http://localhost:8080`

## 🎤 How to explain this in an interview
- **Problem it solves:** Real booking systems (BookMyShow, IRCTC) can
  suffer from race conditions where two users are shown a seat as
  available and both attempts appear to succeed — this project
  demonstrates the fix.
- **Core concept:** Used `ReentrantLock` scoped per seat (rather than
  synchronizing the whole method) so that unrelated seats can be booked
  fully in parallel — better throughput than a single global lock.
- **Why not just `synchronized`:** `ReentrantLock` was chosen to show
  understanding of the `java.util.concurrent.locks` package, which
  offers more control (e.g. tryLock, fairness policies) than the basic
  `synchronized` keyword.
- **Extensions:** Could add persistence (JPA + database), seat
  expiration/timeout, or a waitlist queue per seat.
