# CSI Church Admin Backend - Quick Start Guide (No Maven Required!)

## 🚀 EASIEST WAY TO START

Since Maven is not installed on your system, here are your options:

### Option 1: Use Spring Boot Initializer (Recommended for Testing)

1. **Download Pre-built Spring Boot CLI** (No Maven needed!)

   ```bash
   # Download Spring Boot CLI
   # Visit: https://repo.spring.io/release/org/springframework/boot/spring-boot-cli/
   ```

### Option 2: Install Maven (One-time setup)

1. **Download Maven**
   - Visit: <https://maven.apache.org/download.cgi>
   - Download: apache-maven-3.9.6-bin.zip

2. **Extract and Add to PATH**

   ```
   Extract to: C:\Program Files\Apache\maven
   Add to PATH: C:\Program Files\Apache\maven\bin
   ```

3. **Verify Installation**

   ```bash
   mvn --version
   ```

4. **Run Backend**

   ```bash
   cd backend-java
   mvn clean install
   mvn spring-boot:run
   ```

### Option 3: Use IntelliJ IDEA / Eclipse (Easiest for Development)

1. **Download IntelliJ IDEA Community** (Free)
   - <https://www.jetbrains.com/idea/download/>

2. **Open Project**
   - File > Open > Select `backend-java` folder
   - IntelliJ will auto-detect Maven and download dependencies

3. **Run Application**
   - Right-click `CsiChurchAdminApplication.java`
   - Click "Run 'CsiChurchAdminApplication'"

### Option 4: Use Gradle Instead (Alternative)

Since you don't have Maven, I can convert the project to Gradle which might be easier:

```bash
# I can create build.gradle file for you
```

---

## 🐳 Option 5: Use Docker (If Docker is installed)

```dockerfile
FROM openjdk:17-jdk-slim
COPY . /app
WORKDIR /app
RUN ./mvnw clean package -DskipTests
CMD ["java", "-jar", "target/church-admin-1.0.0.jar"]
```

---

## 💡 RECOMMENDED STEPS FOR YOU

### Quick Test Without Maven

1. **Install IntelliJ IDEA Community Edition**
   - Free download: <https://www.jetbrains.com/idea/download/>
   - It includes Maven bundled

2. **Or install Maven (5 minutes)**
   - Download ZIP from: <https://maven.apache.org/download.cgi>
   - Extract to C:\maven
   - Add C:\maven\bin to Windows PATH
   - Restart terminal

3. **Then run:**

   ```bash
   cd c:\Users\admin\.gemini\antigravity\scratch\csi-church-admin\backend-java
   mvn clean install
   mvn spring-boot:run
   ```

---

## ⚡ FASTEST ALTERNATIVE - Use Existing Node.js Backend

You already have a Node.js backend in the `backend` folder. Want to use that instead while we work on Android?

```bash
cd c:\Users\admin\.gemini\antigravity\scratch\csi-church-admin\backend
npm install
npm start
```

Then we can integrate the Java backend later when Maven is set up.

---

## 🎯 What Would You Prefer?

1. **Install Maven now** (5 min) - Then run Java backend
2. **Use IntelliJ IDEA** (10 min download) - Easiest option
3. **Skip to Android development** - Use existing Node.js backend for now
4. **Convert to Gradle** - I can recreate build files for Gradle

Let me know your preference and I'll help you proceed!
