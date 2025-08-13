🚀 AI Code Review Bot
An AI-powered GitHub pull request review bot built with Java Spring Boot, OpenRouter API, and React.
It automatically reviews pull requests, provides feedback on code quality, detects possible bugs, and suggests improvements — all without human intervention.

📌 Features
✅ GitHub PR Integration – Automatically triggered when a pull request is created/updated.
✅ AI-Powered Review – Uses GPT (via OpenRouter API) to analyze code and provide feedback.
✅ Free AI API Support – No paid OpenAI key required; works with free tiers.
✅ Secure Webhook Verification – Validates GitHub webhook requests using HMAC SHA256.
✅ Customizable Review Rules – Modify prompt templates to suit your codebase needs.
✅ Interactive Frontend UI – React-based interface to display AI’s review results beautifully.
✅ Fun GitHub Icon Animation – Animated UI with playful feedback clouds.

🛠️ Tech Stack :- 
      Backend:
      
        Java 22
        Spring Boot
        Jackson for JSON parsing
        Java HttpClient for API calls
        OpenRouter API (free GPT models)
      
      Frontend:
      
        React + Tailwind CSS
        Framer Motion for animations
        React Icons for GitHub logo
        Axios for backend API calls
      
      Other:
      
        GitHub REST API
        Webhooks
        Maven
      
      ⚙️ How It Works:
        Webhook Setup – Connects your GitHub repo to receive PR events.
        Code Fetching – Retrieves the changed files from the PR.
        AI Review – Sends the code to the OpenRouter API for analysis.
        Feedback Posting – Posts AI-generated review comments back to the PR.
        UI Display – The React frontend shows animated review results.
🚀 Installation & Setup
    Backend:
      # Clone the repo
      git clone https://github.com/KumarSaurabhSingh/AI-code-review-bot.git
      cd AI-code-review-bot/backend
      
      # Configure environment variables
      # application.properties
      openrouter.api.key=YOUR_API_KEY
      github.webhook.secret=YOUR_WEBHOOK_SECRET
      
      # Run backend
      mvn spring-boot:run
  Frontend:
      cd ../github-review-ui
      # Install dependencies
      npm install
      
      # Start frontend
      npm start

🔗 GitHub Webhook Configuration
    Go to your GitHub repository → Settings → Webhooks.
    Add your backend webhook URL (https://your-domain.com/webhook).
    Select events: Pull requests (and optionally Push).
    Add the webhook secret (same as in backend application.properties).

