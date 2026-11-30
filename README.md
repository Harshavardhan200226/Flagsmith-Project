# Haven Goods – E-commerce Store with Flagsmith A/B Testing

Live demo: **https://YOUR-SERVICE.onrender.com** *(replace with your Render URL)*
Source code: **https://github.com/Harshavardhan200226/Flagsmith-Project**

Haven Goods is a small online store for **clothes, footwear and everyday essentials**.
It has a **Java (Spring Boot) backend**, a **JavaScript frontend**, and uses
**Flagsmith Experimentation** to A/B test the text of the add-to-cart button
("Add to cart" vs "Add to bag") and measure which version leads to more cart additions.

This README covers the whole path: running it locally, setting up Flagsmith, running it in Docker,
and deploying it live on Render.

---

## Table of contents

1. [Features](#features)
2. [How it works](#how-it-works)
3. [Tech stack](#tech-stack)
4. [Project structure](#project-structure)
5. [Run locally](#run-locally)
6. [Configuration](#configuration)
7. [Flagsmith setup (flag, metric, experiment)](#flagsmith-setup)
8. [Running the experiment and reading results](#running-the-experiment-and-reading-results)
9. [Run with Docker](#run-with-docker)
10. [Deploy on Render](#deploy-on-render)
11. [Update the live site](#update-the-live-site)
12. [REST API](#rest-api)
13. [Troubleshooting](#troubleshooting)
14. [Security notes](#security-notes)
15. [Limitations and next steps](#limitations-and-next-steps)

---

## Features

**Shop**
- Browse products by category (All, Clothes, Footwear, Essentials) and search by name
- Choose a size, add items to a cart (kept in the browser)
- Register, log in and log out (passwords hashed with BCrypt)
- Place an order with a delivery address and see order history
- Prices and stock are checked on the **server** when an order is placed, so the browser cannot change prices

**Flagsmith experiment**
- The add-to-cart button text comes from a multivariate flag
- Each logged-in shopper is identified by email and always sees the same variation
- The page records an **exposure** when the button is shown
- The page sends a **`cart_button`** event when an item is added, and a **`purchase`** event when an order is placed

---

## How it works

```
Browser (index.html + Flagsmith JS SDK)
   │  1. identify(email)                      ──► Flagsmith  (which variation?)
   │  2. getExperimentFlag('cart_item_button') ──► records an exposure
   │  3. trackEvent('cart_button' / 'purchase') ─► Flagsmith warehouse
   │
   └── /api/*  (JSON over HTTP) ──► Spring Boot ──► JPA ──► H2 database
```

- The **experiment logic runs in the browser**. The Java server does not talk to Flagsmith.
- The Java server handles products, accounts and orders.
- The experiment page in the Flagsmith dashboard reads the exposures and events and shows the results.

---

## Tech stack

| Part | Technology |
|---|---|
| Backend | Java 17, Spring Boot 4.x, Spring Web MVC, Spring Data JPA (Hibernate) |
| Database | H2 file database (`./data`), tables created automatically by JPA |
| Passwords | `spring-security-crypto` (BCrypt only, no login page) |
| Frontend | HTML, CSS and plain JavaScript in one page (`static/index.html`) |
| Experiments | Flagsmith JavaScript SDK `@flagsmith/flagsmith` 12.5.0 (jsDelivr CDN) |
| Build | Maven |
| Packaging and hosting | Docker, Render (free web service) |

---

## Project structure

```
.
├── Dockerfile                  Builds and runs the app in a container
├── .dockerignore               Files Docker should not copy
├── render.yaml                 Render service definition (optional blueprint)
├── pom.xml                     Maven dependencies
├── README.md
└── src/main
    ├── java/com/normal/
    │   ├── FlagsmithProjectApplication.java   App start + sample products
    │   ├── controller/ShopController.java     REST API (auth, products, orders)
    │   ├── entity/                            Product, User, ShopOrder, OrderItem
    │   ├── repository/                        ProductRepository, UserRepository, OrderRepository
    │   └── exception/ApiException.java        Errors returned as {"error": "..."}
    └── resources/
        ├── application.properties
        └── static/index.html                  Storefront + Flagsmith code
```

---

## Run locally

**Requirements**
- JDK 17 or newer (`java -version`)
- Maven 3.8+ (`mvn -v`), or the Maven built into Eclipse / STS
- A browser (Chrome, Edge or Firefox)

**From the terminal**
```bash
mvn clean spring-boot:run
```

**From Eclipse / STS**
1. Import the project as an existing Maven project.
2. Right-click the project → **Maven → Update Project** (tick *Force Update*).
3. Run `FlagsmithProjectApplication` as a Java Application or Spring Boot App.

Open **http://localhost:8030** (or the port in `application.properties`).

On the first start the app creates the tables and adds 12 sample products.
Login sessions are held in memory, so after a restart you need to log in again.

To reset the data, stop the app and delete the `data/` folder.

---

## Configuration

`src/main/resources/application.properties`:

```properties
# Uses the PORT given by the host (Render sets it); falls back to 8030 locally
server.port=${PORT:8030}

spring.datasource.url=jdbc:h2:file:./data/shopdb
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
```

| Variable | Where | Meaning |
|---|---|---|
| `PORT` | Environment | Port the server listens on. Set to `8080` on Render and in Docker |
| `FLAGSMITH_ENV_KEY` | constant in `index.html` | Flagsmith **client-side** environment key |
| `EXPERIMENT_FLAG_NAME` | constant in `index.html` | Name of the multivariate flag (`cart_item_button`) |

---

## Flagsmith setup

Do this in the Flagsmith dashboard, in the **Development** environment.

1. **Client-side key.** Copy it from *SDK Keys / Environment Settings* and put it in `index.html`:
   ```js
   const FLAGSMITH_ENV_KEY = 'YOUR_CLIENT_SIDE_ENVIRONMENT_KEY';
   ```
2. **Warehouse.** *Environment Settings → Warehouses → Flagsmith managed → Enable*.
3. **Multivariate flag** `cart_item_button`:
   - value `control`, plus one variation (for example `Variant_1`) with a label, 50 / 50 split
   - switch the flag **on**
   - the flag name must match `EXPERIMENT_FLAG_NAME` in `index.html`

   *Tip:* the experiment screen only lists multivariate flags. If its dropdown says "No options",
   create the flag with the **Create A/B/n Test** option in the Create Feature window.
4. **Metric** "Cart Complete": type *Occurrence*, *Higher is better*, event name `cart_button`.
   Event names are **case-sensitive** and must match what the page sends.
   You can add a second metric for `purchase`.
5. **Experiment:** *Experiments → Create Experiment*. Choose the flag, a 100% rollout split 50 / 50,
   the metric, then **Start** it.

### Flagsmith calls used in `index.html`

| Purpose | Code |
|---|---|
| Start the SDK with events enabled | `flagsmith.init({ environmentID, enableEvents: true, ... })` |
| Identify the shopper at login | `flagsmith.identify(email)` |
| Pick the button text and record the exposure | `flagsmith.getExperimentFlag('cart_item_button')` |
| Record conversions | `flagsmith.trackEvent('cart_button', { value: 1 })` and `trackEvent('purchase', { value })` |
| Send waiting events | `flagsmith.flushEvents()` |

Only the **client-side** key belongs in the page. Never put a server-side key (`ser.…`) in the page or in Git.

---

## Running the experiment and reading results

1. Register an account and log in. Events and exposures only count for identified users.
2. Look at the product cards: the button says **Add to cart** (control) or **Add to bag** (variation).
3. Click the button a few times and place an order.
4. Open the browser console (**Ctrl+Shift+J**, Firefox **Ctrl+Shift+K**) to see `[Flagsmith] event sent: ...`.
5. In the dashboard, open the experiment and click **Refresh results** (allowed once every 5 minutes).

Each user stays in one group, so use several accounts to see both versions.
Flagsmith shows "Collecting data" until a variation has **50 identities** and **5 conversions**.

### Optional: simulated traffic for demos

Paste this in the browser console on the shop page to create fake identities.
This data is **simulated** and must be described as simulated when you present it.
The conversion rates below are chosen by the script, so any difference between groups is built in
and is not evidence about real shoppers. Use it only with a Development environment.

```js
(async () => {
  const FLAG = 'cart_item_button';
  const USERS = 300;
  const RATE = { control: 0.30, variant: 0.40 };   // planted effect, simulated data only
  const seen = { control: 0, variant: 0 }, conv = { control: 0, variant: 0 };
  for (let i = 1; i <= USERS; i++) {
    await flagsmith.identify(`sim-user-${i}@example.com`);
    const flag = flagsmith.getExperimentFlag(FLAG);
    const g = flag && (flag.value === 'Variant_1' || flag.value === 'treatment') ? 'variant' : 'control';
    seen[g]++;
    if (Math.random() < RATE[g]) { flagsmith.trackEvent('cart_button', { value: 1 }); conv[g]++; }
    await flagsmith.flushEvents?.();
    await new Promise(r => setTimeout(r, 200));
  }
  console.log('Exposed:', seen, 'Converted:', conv);
})();
```
Reload the page afterwards.

### Experiment summary (fill in from your dashboard)

| Item | Value |
|---|---|
| Hypothesis | "Add to bag" increases the share of shoppers who add an item to the cart |
| Flag | `cart_item_button` (multivariate) |
| Variants | Control = "Add to cart", Variant_1 = "Add to bag" |
| Split | 50 / 50 across identified users |
| Primary metric | Cart Complete (event `cart_button`, occurrence, higher is better) |
| Result | *Add your numbers and state whether the data is real or simulated* |

---

## Run with Docker

**Requirements:** Docker Desktop (or any Docker engine).

The `Dockerfile` uses two stages: Maven builds the JAR, then a small Java runtime runs it.

```dockerfile
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -q -B dependency:go-offline
COPY src ./src
RUN mvn -q -B -DskipTests package

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["sh", "-c", "java -XX:MaxRAMPercentage=65 -jar app.jar"]
```

**Build and run**
```bash
docker build -t haven-goods .
docker run --rm -p 8080:8080 -e PORT=8080 haven-goods
```
Open **http://localhost:8080**.

The container's database lives inside the container and is lost when it stops. To keep it, mount a folder:
```bash
docker run --rm -p 8080:8080 -e PORT=8080 -v "%cd%/data:/app/data" haven-goods
```
(On Linux/macOS use `$(pwd)/data` instead of `%cd%/data`.)

**Optional: publish the image to Docker Hub** (only needed if a host asks for an image URL)
```bash
docker build -t YOUR_DOCKERHUB_USERNAME/haven-goods:latest .
docker login
docker push YOUR_DOCKERHUB_USERNAME/haven-goods:latest
```
The image URL is then `docker.io/YOUR_DOCKERHUB_USERNAME/haven-goods:latest`.
Render does not need this: it builds the image from the `Dockerfile` in your repository.

---

## Deploy on Render

### 1. Prepare the repository
The repository root must contain `Dockerfile`, `pom.xml`, `src/`, `render.yaml` and `README.md`.
Make sure `.gitignore` contains:
```
target/
data/
```
and that `application.properties` has `server.port=${PORT:8030}`.

`.dockerignore`:
```
target/
data/
.git/
.classpath
.project
.settings/
.factorypath
.mvn/
mvnw
mvnw.cmd
HELP.md
```

`render.yaml` (optional blueprint):
```yaml
services:
  - type: web
    name: haven-goods
    runtime: docker
    plan: free
    envVars:
      - key: PORT
        value: 8080
```

### 2. Push to GitHub
```bash
git add .
git commit -m "Haven Goods Spring Boot shop with Flagsmith experiment"
git push origin main
```
Never commit the `data/` folder: it holds user accounts and password hashes.

### 3. Create the web service
1. Sign in at **dashboard.render.com** (GitHub login is easiest).
2. **New + → Web Service**, choose the repository `Flagsmith-Project`.
3. Leave **Root Directory** empty (the project is at the top of the repo).
4. Runtime **Docker**; Render finds the `Dockerfile` by itself. You do **not** need a Docker image URL.
5. Instance type **Free**.
6. Under **Environment Variables** add `PORT` = `8080`.
7. Click **Create Web Service**.

### 4. Watch the deploy
Open **Logs**. Lines such as `#18 DONE 14.7s` are normal Docker build steps.
The first build downloads dependencies and takes several minutes.
When the log shows the app started and the status at the top says **Live**,
click the `https://….onrender.com` link at the top of the page.

### 5. Test the live site
1. Products load (12 sample items)
2. Register and log in
3. Add to cart, place an order, open **My orders**
4. Check the browser console for `[Flagsmith] event sent` and the Flagsmith dashboard for new events

### Free-tier behaviour
- The service **sleeps after 15 minutes without traffic**; the first request afterwards is slow.
  Open the site a few minutes before a demo.
- The free tier has **no persistent disk**, so the H2 database **resets** on every restart or redeploy
  (accounts and orders disappear; the 12 sample products are added again). Register a demo account right before presenting.
- Login sessions are in memory and are also lost on restart.
- For data that survives restarts, use a managed database (for example Postgres) and add its driver and connection settings.

---

## Update the live site

Render redeploys automatically when you push to the connected branch:
```bash
git add .
git commit -m "Describe your change"
git push origin main
```
You can also use **Manual Deploy → Deploy latest commit** on the service page.
Live logs: **Logs** tab. Deploy history: **Events** tab. Port and variables: **Environment** tab.

---

## REST API

| Method | Path | Login needed | Description |
|---|---|---|---|
| POST | `/api/auth/register` | No | Create an account, returns `{ token, name }` |
| POST | `/api/auth/login` | No | Log in, returns `{ token, name }` |
| GET | `/api/products?category=&q=` | No | List and search products |
| GET | `/api/products/{id}` | No | One product |
| POST | `/api/orders` | Yes | Place an order (`items`, `address`) |
| GET | `/api/orders` | Yes | The logged-in user's orders |

Send the token as `Authorization: Bearer <token>`. Errors are returned as `{ "error": "message" }`.

---

## Troubleshooting

| Problem | What to check |
|---|---|
| `Table "products" not found` | Use the JPA version with `ddl-auto=update`; delete the old `data/` folder |
| Browser asks for a username and password | Remove `spring-boot-starter-security` and OAuth2 dependencies from `pom.xml` |
| 404 on the home page | `index.html` must be in `src/main/resources/static/` |
| "Ambiguous mapping" at startup | Two controllers use the same URL; delete the old one |
| 401 on `/api/orders` | The server was restarted; log out and log in again |
| Render: "No open ports detected" | Set `PORT=8080` in Environment and use `server.port=${PORT:8030}` |
| Render log: `Detected a new open port HTTP:8030` | Normal; the app listens on 8030. Use `${PORT:8080}` to make it explicit |
| Render: out of memory (status 137) | Add `JAVA_TOOL_OPTIONS` = `-Xmx300m -XX:+UseSerialGC` |
| Render: "failed to read dockerfile" | `Dockerfile` must be at the repo root and named exactly `Dockerfile` |
| Metric warning "event hasn't been received" | Log in, click the button, wait a minute; names must match exactly |
| Experiment results show dashes | Click *Refresh results* (5-minute limit); events from before the experiment started do not count; a variation needs 50 identities |
| No exposures | User must be identified, the variation needs a label, the experiment must be started |
| F12 opens the calculator | Use **Ctrl+Shift+J**, or **Fn+F12** |

---

## Security notes

- Keep server-side Flagsmith keys out of the browser and out of Git. If a key appears in a screenshot or commit, delete and recreate it under *SDK Keys*.
- Do not publish the `data/` folder. If it was committed, rewrite the history and change any password you reused.
- Do not enable the H2 console (`spring.h2.console.enabled`) on a public service.
- This is a demo project. Before real use, add HTTPS-only settings, persistent sessions or JWT, input validation, rate limiting and a real payment provider.
  Checkout currently records the order but does not take payment.

---

## Limitations and next steps

- Free-tier hosting: cold starts and a database that resets
- Sessions kept in memory
- No payment provider and no admin page for managing products
- The experiment measures cart additions; a longer test with real traffic and a purchase metric would give a stronger result

---

## License

Add a license of your choice (for example MIT) before publishing.
