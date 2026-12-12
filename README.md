<h1>
    <img src="src/main/resources/static/wordo-pixl.webp" width="75" style="vertical-align: middle; margin-right: 10px;">
    Where is Wordo?
</h1>

[![Kotlin](https://img.shields.io/badge/Kotlin-2.5.0-blue.svg?logo=kotlin)](https://kotlinlang.org)
[![Ktor](https://img.shields.io/badge/Ktor-server-blue?logo=ktor)](https://ktor.io/)
[![Gradle](https://img.shields.io/badge/Gradle-build-02303A?logo=gradle&logoColor=white)](https://gradle.org/)
[![Java](https://img.shields.io/badge/Java-25-orange)](https://aws.amazon.com/corretto/)
[![License](https://img.shields.io/badge/License-MIT-green)](https://opensource.org/licenses/MIT)

A server-side rendered browser game written entirely in **Kotlin for the JVM**, powered by **Ktor** and **Kotlin HTML /
CSS DSLs**.

### [Play now!](https://where-is-wordo.abacatogames.com/)

---

## 🛠️ Build and test

```bash
./gradlew clean build
```

---

## 🚀 Run

```bash
./gradlew clean run
```

Open:

```
http://localhost:8080
```

---

## 🐳 Docker

Build and run the Docker image (the session keys are required, see [Configuration](#️-configuration)):

```bash
docker build -t where-is-worldo .
docker run -p 8080:8080 \
  -e APP_ENCRYPT_KEY=$(openssl rand -hex 16) \
  -e APP_SIGN_KEY=$(openssl rand -hex 32) \
  where-is-worldo
```

---

## ⚙️ Configuration

Game state is kept in an encrypted and signed session cookie. The keys and port are read from environment variables:

| Variable          | Description                                     | Default                                        |
|-------------------|-------------------------------------------------|------------------------------------------------|
| `APP_ENCRYPT_KEY` | Hex-encoded AES key used to encrypt the session | Required; `./gradlew run` uses a development key |
| `APP_SIGN_KEY`    | Hex-encoded HMAC key used to sign the session   | Required; `./gradlew run` uses a development key |
| `PORT`            | HTTP port                                       | `8080`                                         |

The app refuses to start without the keys. Generate them with `openssl rand -hex 16` (encrypt) and `openssl rand -hex 32` (sign).

Keep the keys stable across restarts, otherwise existing player sessions become unreadable and are reset.
