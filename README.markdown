# NVA Website Builder 🌟

## Overview 📖
NVA Website Builder is a full-stack web application that leverages the Gemini API to generate modern, responsive HTML UI with inline CSS and JavaScript based on user prompts. The application is built using **Spring Boot** for the backend and **Angular** for the frontend, with a clean and intuitive interface for generating and previewing web content dynamically. It uses **PostgreSQL** for persistent storage of generated code. 🚀

## Features ✨
- 🖌️ **UI Generation**: Generate complete HTML pages with inline CSS and JavaScript based on user prompts.
- 📝 **Prompt Enhancement**: Enhance user prompts for better UI generation results using the Gemini API.
- 🌐 **Live Preview**: Preview generated HTML content in a new browser tab.
- 📱 **Responsive Design**: Frontend UI adapts to various screen sizes (desktop, tablet, mobile).
- 💾 **Database Storage**: Persist generated code in a PostgreSQL database using Spring Data JPA.
- 🔗 **Cross-Origin Support**: Backend allows requests from the Angular frontend (localhost:4200).
  
## Live Preview 🌍
You can try the application live here:

👉 [**NVA Website Builder Live Demo**](https://nvawebb.web.app/)

*(Replace the above link with your actual hosted website URL once deployed.)*
## Tech Stack 🛠️
- **Backend**:
  - Spring Boot 🌱
  - Spring Data JPA (with PostgreSQL database) 🗄️
  - OkHttp for API calls to Gemini 📡
  - JSON processing with `org.json` 📄
- **Frontend**:
  - Angular (standalone components) 🅰️
  - TypeScript 📜
  - CSS with responsive design 🎨
- **External APIs**:
  - Gemini API for content generation and prompt enhancement 🤖
- **Database**:
  - PostgreSQL for storing generated code with prompt, code content, and type (HTML) 🗃️

## Screenshots 📸
Below are screenshots showcasing the frontend and backend of the NVA Website Builder:

- **Frontend Interface**:
  ![Frontend Screenshot](outputs/fot1.png)
  ![Frontend Screenshot](outputs/fot2.png)
  ![Frontend Screenshot](outputs/fot3.png)
  ![Frontend Screenshot](outputs/fot4.png)
  ![Frontend Screenshot](outputs/fot5.png)
  ![Frontend Screenshot](outputs/fot6.png)
  ![Frontend Screenshot](outputs/fot7.png)
  ![Frontend Screenshot](outputs/fot8.png)
  ![Frontend Screenshot](outputs/fot9.png)
  ![Frontend Screenshot](outputs/fot10.png)
  ![Frontend Screenshot](outputs/fot11.png)
  *The Angular-based UI with prompt input, generated code display, and action buttons.*

- **Backend Output**:
  ![Backend Screenshot](outputs/bot1.png)
  ![Backend Screenshot](outputs/bot2.png)
  *The Spring Boot backend or database table showing generated code storage.*

*Note*: To view the outputs, ensure the `screenshots/` directory exists in the project root with `frontend.png` and `backend.png` files. Update the paths if your images are stored elsewhere.

## Project Structure 📁
```
nva-website-builder/
├── gemini/                        # Spring Boot backend
│   ├── src/main/java/com/example/gemini/
│   │   ├── controller/           # REST controllers 🎮
│   │   ├── service/              # Business logic and API calls ⚙️
│   │   ├── repo/                 # JPA repository 📦
│   │   ├── Entity/               # JPA entities 🧩
│   │   └── GeminiApplication.java # Main application 🚀
├── src/                           # Angular frontend
│   ├── app/                      # Angular components and services 🖼️
│   │   ├── app.component.ts      # Main component 🧑‍💻
│   │   ├── app.component.html    # Main template 📄
│   │   ├── app.component.css     # Styles 🎨
│   │   └── api.service.ts        # API service for backend communication 🔌
├── screenshots/                   # Screenshots for README 📸
│   ├── frontend.png               # Frontend UI screenshot
│   ├── backend.png                # Backend or database screenshot
├── pom.xml                       # Maven dependencies (backend) 📚
├── package.json                  # Node dependencies (frontend) 📦
└── README.md                     # This file 📖
```

## Prerequisites ✅
- **Java 17+** (for Spring Boot) ☕
- **Node.js 16+** and **npm** (for Angular) 🌐
- **PostgreSQL 12+** (for database storage) 🗄️
- **Gemini API Keys** (set in `application.properties`) 🔑
- **Maven** (for building the backend) 🛠️
- **Angular CLI** (for frontend development) 🅰️

## Setup Instructions ⚙️

### Backend Setup 🖥️
1. **Clone the Repository**:
   ```bash
   git clone https://github.com/Nikhil-Vyavahare/nva-website-builder.git
   cd nva-website-builder/gemini
   ```

2. **Configure PostgreSQL** 🗄️:
   - Install PostgreSQL and ensure it's running.
   - Create a database named `gemini_db`:
     ```sql
     CREATE DATABASE gemini_db;
     ```
   - Update `src/main/resources/application.properties` with your PostgreSQL configuration:
     ```properties
     gemini.api.key=your_gemini_api_key
     gemini.api.key2=your_gemini_api_key2
     spring.datasource.url=jdbc:postgresql://localhost:5432/gemini_db
     spring.datasource.username=your_postgres_username
     spring.datasource.password=your_postgres_password
     spring.datasource.driver-class-name=org.postgresql.Driver
     spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
     spring.jpa.hibernate.ddl-auto=update
     spring.jpa.show-sql=true
     ```

3. **Build and Run** 🚀:
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```
   - The backend will run on `http://localhost:8080`.

### Frontend Setup 🌐
1. **Navigate to Frontend Directory**:
   ```bash
   cd nva-website-builder/src
   ```

2. **Install Dependencies**:
   ```bash
   npm install
   ```

3. **Run Angular App**:
   ```bash
   ng serve
   ```
   - The frontend will run on `http://localhost:4200`.

### Database 🗃️
- The application uses PostgreSQL to store generated code in the `generated_code` table.
- The schema is automatically created/updated based on the `GeneratedCode` entity (`spring.jpa.hibernate.ddl-auto=update`).
- To verify data, use:
  ```sql
  SELECT * FROM generated_code;
  ```

## Usage 🖱️
1. **Access the Application**:
   - Open `http://localhost:4200` in your browser. 🌐
2. **Enter a Prompt**:
   - In the sidebar textarea, describe the desired UI (e.g., "Create a landing page with a blue navbar and a hero section"). 📝
3. **Generate UI**:
   - Click "Generate UI" to create HTML/CSS/JS based on the prompt. 🖌️
   - The generated code will appear in the main section with a typing effect and be saved to the PostgreSQL database. 💾
4. **Enhance Prompt**:
   - Click "Prompt Enhance" to improve the prompt before generating UI. ✨
5. **Live Preview**:
   - Click "Live Preview" to view the generated HTML in a new tab. 🌍
6. **Clear Input**:
   - Click "Clear" to reset the prompt and generated code. 🗑️

## API Endpoints 🔌
- **POST /api/generate-ui**:
  - Request: `{ "userProblem": "string" }`
  - Response: Generated HTML code or error message 📄
- **POST /api/enhance-prompt**:
  - Request: `{ "prompt": "string" }`
  - Response: Enhanced prompt or error message 📝

## Example Prompt 📋
```text
Create a modern landing page with a dark theme, blue accent colors, a sticky navbar, a hero section with a call-to-action button, and a footer with social links.
```

## Notes 📌
- Ensure PostgreSQL is running and accessible before starting the backend. ✅
- The Gemini API requires valid API keys (`gemini.api.key` and `gemini.api.key2`). 🔑
- The frontend uses Angular's `DomSanitizer` to safely render generated HTML. 🛡️
- The backend persists generated code in the PostgreSQL database for potential future retrieval. 💾
- Add screenshots to the `screenshots/` directory and update the paths in the **Screenshots** section if needed. 📸

## Contributing 🤝
Contributions are welcome! Please:
1. Fork the repository. 🍴
2. Create a feature branch (`git checkout -b feature/YourFeature`). 🌿
3. Commit changes (`git commit -m 'Add YourFeature'`). 💾
4. Push to the branch (`git push origin feature/YourFeature`). 🚀
5. Open a Pull Request. 📬

## 🧑‍💻 Group Members

Developed by 
1) NIKHIL RAJU VYAVAHARE
2) VIVEK KESHAV HAVALE
3) ANIKET MADANLAL SUTAR

---

## Contact 📧
- **Author**: Nikhil Vyavahare
- **Email**: nikhilvyavahare2@gmail.com
- **GitHub**: [Nikhil-Vyavahare](https://github.com/Nikhil-Vyavahare) 🌐
