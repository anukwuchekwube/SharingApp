# 🤖 Autonomous Remote Job & AI Intelligence Agent

An advanced Android application and Web Intelligence Suite featuring autonomous background AI agents, live remote job matching, dynamic full-scholarship university research, creative agency production workflows, ATS resume optimization, social media growth boosting, and a Gemini/ChatGPT-style conversational assistant.

---

## 🌟 Key Features & AI Agents

### 1. 🤖 Autonomous AI Remote Job Agent
* **Live Search & Refreshes**: Synchronizes live remote job listings from Remotive API and global job boards.
* **AI Match Scoring**: Evaluates job descriptions against key skill domains (Software/AI, Graphic Design, Video Editing) to compute a 0–100% match score and AI rationale.
* **Strict Deduplication**: `RemoteJobList.cleanDuplicates()` purges duplicate listings in memory and persistent storage.
* **Manus-Style Background Execution**:
  * Uses Android `WorkManager` (`JobSearchWorker`) to execute background research cycles every hour while you switch apps, lock your phone, or sleep.
  * Sends high-priority push notifications when new high-match positions (>= 75%) are discovered.
* **Exports & Visuals**:
  * 📄 **Export Jobs PDF**: Converts matched job listings into a formatted PDF document.
  * 🎨 **AI Career Visual Concept**: Generates high-productivity remote workspace vision prompts for DALL-E 3 & Midjourney.

---

### 2. 🎓 Autonomous AI Research & Full Scholarship Universities Agent
* **Dynamic University Rotation**: Features a master database of **30+ top global need-blind & 100% full-ride universities and fellowships**.
* **On-the-Fly Refreshing**: Every search dynamically shuffles the database using timestamp seeds to display **fresh, new global universities**.
* **Live Official Clickable Links**: Direct links to official financial aid portals:
  * 🇺🇸 **USA**: Harvard, Princeton, MIT, Stanford (Knight-Hennessy), Yale, Dartmouth, Amherst.
  * 🇬🇧 **UK & Europe**: Oxford (Clarendon/Rhodes), Cambridge (Gates Cambridge), DAAD Germany, ETH Zurich Excellence, EPFL Switzerland, Eiffel France, Erasmus Mundus.
  * 🌏 **Asia & Global**: KAIST (South Korea), Schwarzman Scholars (Tsinghua), Peking University Yenching Academy, MEXT Japan, KAUST (Saudi Arabia), Australia Awards, World Bank Fellowships.
* **Autonomous Multi-Step Loop**: Executes a 4-step autonomous research pipeline (*Data Querying -> Source Cross-Validation -> Financial Aid Synthesis -> Citation & Report Generation*).
* **Exports**: 📄 **Export PDF Report** and 🎨 **AI Infographic Concept**.

---

### 3. 🎨 AI Creative Production Agent
* **Target Audience**: Built for creative agencies, design studios, and printing businesses.
* **Design Brief Processing**: Accepts client design briefs, target demographics, and media formats (Print Banners, Billboards, Packaging, Social Campaigns).
* **Creative Concept Generation**: Visual direction, brand moodboards, color palettes, and typography recommendations.
* **Advertisement Copywriting**: Headline options, body copy, and CTA messaging for print and digital channels.
* **Pre-Press Technical Checklist**: 300 DPI, CMYK color spaces (FOGRA39 / US Web Coated SWOP), 3mm bleed margins, font vector outlining, and spot UV/matte lamination specs.
* **Approval Tracker**: Tracks design iteration logs, art director sign-offs, pre-flight checks, and client approvals.

---

### 4. 📄 ATS Resume Creator & Optimizer
* **ATS Compatibility Scoring**: Analyzes target roles, skills, and experience to generate a 0–100% ATS ranking score.
* **Optimization Feedback**: Highlights recommended bullet point improvements and keyword mirroring techniques.
* **PDF Export & Headshots**: Downloads formatted resume reports as PDFs and generates studio headshot prompts for LinkedIn/portfolios.

---

### 5. 📈 Social Media AI Growth Booster
* **Reach & Engagement Booster**: Simulates engagement algorithms to boost followers, likes, and reach metrics.
* **Viral Content Strategy**: Provides growth recommendations for Instagram, TikTok, YouTube, and LinkedIn.
* **Exports**: 📄 **Export Growth PDF** and 🎨 **AI Social Media Graphic Concepts**.

---

### 6. 💬 Gemini & ChatGPT Conversational AI Assistant
* **Multi-Language Code Generation**: Writes functional code in Python, Java, Kotlin, JavaScript, HTML/CSS, SQL, C++ with inline comments and explanations.
* **Math & Logic Solver**: Evaluates arithmetic expressions and word problems step-by-step.
* **Creative Writing & Q&A**: Drafts emails, cover letters, essays, stories, and answers general knowledge queries (ELI5).
* **AI Image Prompts**: Generates DALL-E / Midjourney / Octane Render 8K visual prompts.

---

### 7. 🌐 Multi-Platform Web Suite & Local Server
* **Browser Access**: Serves a standalone responsive Web Application on **`http://localhost:8080`** (and `http://10.178.185.243:8080` for local Wi-Fi devices).
* **Embedded WebView**: Accessible directly inside the Android app via **Web Version** in the top menu.

---

## 🛠️ Architecture & Tech Stack

* **Platform**: Android SDK 34 (Android 5.0+ / API 21 minimum) & Web Browser Suite
* **Language**: Java 8+, HTML5, CSS3, JavaScript ES6
* **Background Scheduling**: Android `WorkManager` (`JobSearchWorker`, `AutonomousResearchWorker`)
* **UI Components**: SwipeRefreshLayout, ListView, ViewPager, TabLayout, WebView
* **PDF Export**: Native Android `PdfDocument` & `PdfExportHelper`
* **Notifications**: `NotificationManagerCompat` & `JobNotificationHelper`
* **Networking & Parsing**: `HttpURLConnection`, Remotive REST API, Gson JSON Parser

---

## ⚡ Installation & Setup Instructions

### Option 1: Android Studio (App Deployment)
1. Clone this repository:
   ```bash
   git clone <YOUR-REPOSITORY-URL>
   ```
2. Open the project folder in **Android Studio** (2023.1+ recommended).
3. Connect your Android device via USB (with **USB Debugging** enabled) or start an Emulator.
4. Click **Run** ($\blacktriangleright$) or press `Shift + F10` to build and deploy to your phone.
5. Alternatively, compile the APK via terminal:
   ```bash
   ./gradlew :app:assembleDebug
   ```

### Option 2: Web Version (Google Chrome / Browser)
1. Open Google Chrome, Edge, or Safari and navigate to:
   ```text
   http://localhost:8080
   ```
2. Or open the file directly in your browser:
   ```text
   web/index.html
   ```

---

## 📄 License

This project is licensed under the [MIT License](LICENSE).
