# Marketing Message Sender — Java OOP Exercise

## Problem Description
This exercise implements a system to send **marketing messages** to different services.  
The **same message** can be sent to **multiple channels**, and each channel must have a method that receives the message as a parameter.

Available channels:
- **SMS**
- **E-mail**
- **Social Networks**
- **WhatsApp**

---

## Repository Purpose
This repository contains **two versions** of the same solution:

1) **AppMarketingSmallCode** — an intentionally bad implementation
2) **Refactored Version** — clean, object-oriented, and extensible

The goal is to show the **evolution from poor design to a proper OOP solution**, focusing on maintainability and extensibility.

---

## 1) Bad Version — AppMarketingSmallCode

### What this version contains (on purpose)
- One class doing everything
- Strong coupling between logic and concrete implementations
- Channel selection using `String` values (magic strings)
- Large `if/else` or `switch` blocks
- Business logic mixed with console output
- Poor error handling
- Hard to test
- Hard to extend

### Why this is a problem
Adding a new channel (for example, Push Notification) requires:
- Changing conditional logic
- Modifying existing code
- Increasing the risk of bugs and regressions

---

## 2) Final Refactored Version (OOP)

### Main idea
The refactoring replaces conditional logic with **polymorphism**.

Each channel is implemented as a separate class that follows the same interface.  
A dispatcher coordinates the message delivery without knowing the internal details of each channel.

The solution uses:
- Interfaces
- Enums instead of strings
- Clear separation of responsibilities
- Manual dependency injection

---

## Project Structure (Refactored Version)

```text
src/
├─ AppMarketingRefactor.java
├─ controller/
│ └─ AppMarketingController.java
├─ domain/
│ ├─ ChannelType.java
│ ├─ SendResult.java
│ └─ InvalidMessageException.java
├─ service/
│ ├─ MarketingDispatcher.java
│ └─ ChannelSender.java
├─ service/impl/
│ ├─ SmsSender.java
│ ├─ EmailSender.java
│ ├─ SocialSender.java
│ └─ WhatsAppSender.java
└─ infra/
├─ MarketingView.java
├─ ConsoleMarketingView.java
└─ MarketingModule.java
```
---

## Why this structure exists

### `domain`
Contains the **core business model**:
- Channel definitions (`ChannelType`)
- Result objects (`SendResult`)
- Domain exceptions

This layer has no dependency on console or infrastructure.

---

### `service`
Contains the **business logic**:
- `ChannelSender` defines a common contract
- `MarketingDispatcher` coordinates message delivery

This layer removes `if/else` logic and centralizes the workflow.

---

### `service/impl`
Each message channel is implemented independently:
- SMS
- Email
- Social Networks
- WhatsApp

Adding a new channel requires creating a new class only.

---

### `controller`
Coordinates the application flow:
- Reads input from the view
- Calls the dispatcher
- Sends results back to the view

The controller does not know how messages are sent.

---

### `infra`
Handles external concerns:
- Console input/output
- Dependency wiring (manual injection)

This separation allows future changes (e.g. REST API, UI) without touching the business logic.

---

## Benefits of the Refactoring
- Extensible: new channels without changing existing logic
- Low coupling between components
- No magic strings
- Testable business logic
- Clear separation of responsibilities

---

## How to Run
1. Run `AppMarketingRefactor`
2. Enter the message
3. Choose the channel (or "Everything")
4. See the consolidated results

---

## Possible Improvements
- Add unit tests
- Replace console output with logging
- Add new channels to validate the Open/Closed Principle

---