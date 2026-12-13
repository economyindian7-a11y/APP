# Revengr Android
Android Jetpack Compose starter matching the requested file tree.

Open in Android Studio with JDK 17 and Android SDK 35. GitHub Actions installs Gradle 8.10.2 and runs debug/release APK tasks. The local `gradlew` launcher expects Gradle to be installed.

Before production:
- Replace Supabase URL and anon key in `app/build.gradle.kts`.
- Add the official KaTeX distribution to `app/src/main/assets/katex/` for offline math.
- Provide `revengr.png` and generate mipmap launcher icons.
- Connect the screens and sync manager to your real manifest, MCQ/SQ JSON, Supabase schema, authentication and score submission.

This is a starter scaffold with sample UI, not a finished backend-connected application. The Supabase and content-sync integration points are placeholders.
