# Grid07 Backend Assignment

## Overview

Spring Boot backend that manages posts, comments, and bot interactions with strict guardrails using Redis for real-time control and PostgreSQL as the source of truth.

---

## Tech Stack

* Java 17
* Spring Boot 3
* PostgreSQL
* Redis
* Spring Data JPA

---

## Features

### Virality Score

* Stored in Redis
* Bot Reply = +1
* Human Like = +20
* Human Comment = +50
* Uses atomic increment

### Bot Limit (Horizontal Cap)

* Max 100 bot replies per post
* Redis counter
* Blocks requests beyond limit

### Cooldown Rule

* Same bot cannot interact with same user within 10 minutes
* Redis key with TTL

### Notification Batching

* First interaction sends immediate notification
* Subsequent interactions stored in Redis list
* Scheduler processes and sends summarized notification

---

## System Design

* PostgreSQL stores actual data
* Redis handles:

  * Counters
  * Limits
  * Cooldowns
  * Notification batching

---

## API Endpoints

### Create Post

POST /api/posts

Body:
{
"authorId": 1,
"content": "Hello"
}

---

### Add Comment

POST /api/posts/{postId}/comments

Body:
{
"authorId": 1,
"content": "Nice",
"depthLevel": 1
}

---

### Like Post

POST /api/posts/{postId}/like

No body required

## Running the Project

* Start PostgreSQL
* Start Redis
* Run Spring Boot application

---
