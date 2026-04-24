# 📱 WhatsApp Chatbot Backend (Spring Boot)

A simple backend simulation of a WhatsApp chatbot built using **Java** and **Spring Boot**.
This project demonstrates how a webhook-based API can receive messages and respond with predefined replies.

---

## 🚀 Features

* REST API endpoint `/webhook` to receive messages
* Accepts JSON input simulating WhatsApp messages
* Returns predefined responses:

  * **Hi → Hello**
  * **Bye → Goodbye**
* Logs all incoming messages
* Clean and modular structure (Controller, Service, Model)

---

## 🛠️ Tech Stack

* Java 17
* Spring Boot
* Maven
* REST API

---

## 📁 Project Structure

```
whatsapp-chatbot/
 ├── src/main/java/com/example/chatbot/
 │    ├── controller/
 │    │     └── WebhookController.java
 │    ├── service/
 │    │     └── ChatService.java
 │    ├── model/
 │    │     └── MessageRequest.java
 │    └── ChatbotApplication.java
 ├── src/main/resources/
 │    └── application.properties
 ├── pom.xml
 └── README.md
```

---

## 🧪 API Testing

Use tools like Postman

### Endpoint:

```
POST /webhook
```

### Request Body:

```json
{
  "message": "Hi"
}
```

### Response:

```
Hello
```

---

## 📝 Example Responses

| Input | Output                    |
| ----- | ------------------------- |
| Hi    | Hello                     |
| Bye   | Goodbye                   |
| Other | Sorry, I don't understand |

---

