# Animal Adoption Management System (AAMS)

A Java EE 7 (MVC) web application for an animal adoption center.

## Tech Stack
- **Language**: Java 8
- **Platform**: Java EE 7 Web (Servlet 3.1, JSP 2.3, JSTL 1.2)
- **Server**: GlassFish 4.1.1
- **Database**: MySQL 5.7 / 8.x
- **Build**: Maven
- **IDE**: NetBeans

## Features

### Public
- Browse available animals (AVAILABLE and PENDING only)
- View animal details
- Make a donation (general or targeted)

### Customer (after registration)
- Apply to adopt an animal
- Submit a rehome request
- Donate and view donation history
- Dashboard showing total animals in center, my applications, my donations

### Admin
- Manage animals (create, edit, archive)
- Review adoption applications (approve / reject)
- Review rehome requests (approve creates a new animal listing)
- Donation report
- Dashboard with statistics: total animals in center, adoptions past week/month, approved/pending applications, total donations

## Project Structure

```text
animaladoptioncenter/
+-- pom.xml
+-- src/
|   +-- main/
|   |   +-- java/
|   |   |   +-- com/
|   |   |   |   +-- aams/
|   |   |   |   |   +-- controller/
|   |   |   |   |   |   +-- admin/
|   |   |   |   |   |   +-- customer/
|   |   |   |   |   |   +-- publicview/
|   |   |   |   |   +-- dao/
|   |   |   |   |   |   +-- util/
|   |   |   |   |   +-- filter/
|   |   |   |   |   +-- model/
|   |   |   |   |   |   +-- enums/
|   |   |   |   |   +-- service/
|   |   |   |   |   +-- util/
|   |   +-- webapp/
|   |       +-- WEB-INF/
|   |       |   +-- glassfish-web.xml
|   |       |   +-- web.xml
|   |       |   +-- views/
|   |       |       +-- admin/
|   |       |       +-- customer/
|   |       |       +-- error/
|   |       |       +-- layout/
|   |       |       +-- public/
|   |       +-- css/
|   |       |   +-- theme.css
|   |       +-- images/
|   |       +-- js/
|   |       +-- uploads/
|   |       +-- index.jsp
+-- .gitignore
```


## Setup Guide

### 1. Prerequisites
- **JDK 8** (exact — GlassFish 4.1.1 does not run on JDK 9+)
- **GlassFish 4.1.1** (or 4.1.2)
- **MySQL 5.7 / 8.x**
- **phpMyAdmin** or **Laragon**

### 2. Point GlassFish to JDK 8
In `glassfish4/glassfish/config/asenv.bat`:
```bat
set AS_JAVA=C:\Program Files\Java\jdk1.8.0_xxx
