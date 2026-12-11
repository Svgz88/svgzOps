# Incident report

## Timeline
Time and event, one line each: the change, when users were affected, when it was noticed and how,
when it was mitigated, when it was fixed.

## Cause
What triggered it, what in the system let it through, and the log line or measurement that showed it.

## What I am doing about it
Each change that stops it from happening again: what, and whether it is done or when it will be.

## AI support
What I asked, what helped, and what it got wrong.

För Godkänt (G)
Rapporten har en tidslinje, en orsak och vad du gör för att det inte ska hända igen. Den visar hur du hittade orsaken i loggarna, och vad AI-stödet hjälpte till med och hade fel om.

# Incident report

## Timeline
* **2026-10-12 10:34 UTC (Change):** Two hardcoded JWT signing secrets were committed to the repository (`Svgz88/svgzOps`) in `application.properties` and `JwtTokenAdapter.java` (commit `7960b2d4`).
* **2026-10-12 10:34 UTC (User impact):** Users were potentially affected immediately upon push, as anyone with access to the repository could read the keys and forge valid JWT authentication tokens (no unauthorized access was confirmed).
* **2026-12-11 20:07 CET (Detected):** The leak was discovered during a security audit of the repository's 64 commits using Gitleaks (`gitleaks detect --source . -v`).
* **2026-12-11 21:15 CET (Mitigated):** The leaked JWT secrets were rotated (replaced with new keys) and removed from the active source code, invalidating any tokens signed with the old secrets.
* **2026-12-11 22:30 CET (Fixed):** The Git commit history was rewritten using `git-filter-repo` to scrub both secrets from all 64 commits, force-pushed to GitHub via SSH, and verified with a clean Gitleaks scan (`leaks found: 0`).

## Cause
* **Trigger:** Hardcoding sensitive JWT secret strings directly in `application.properties` (line 13) and inside a `main()` test method in `JwtTokenAdapter.java` (line 79) during development, then committing and pushing the code.
* **System gap:** There were no automated pre-commit hooks or CI/CD secret-scanning checks configured to block commits containing hardcoded credentials before they entered the Git history.
* **Log lines showing the issue:**
  ```text
  Finding:     app.jwt.secret=GTPo5Tq/AGIu8pqeOgfsh2E6pwvKVj33qqJW7Sp2JVdeUiTfrWZHXGYCO+xyity5
  RuleID:      generic-api-key
  File:        app/src/main/resources/application.properties (Line: 13)
  Commit:      7960b2d471cf75dc2b925e0896b80e7d2a45e489

  Finding:     String secret = "T7LmBhj3txqOs9Iy0zL71AAL/bB0b5G2fSMO/8fXHLQ="
  RuleID:      generic-api-key
  File:        app/src/main/java/com/example/demo/user/infrastructure/out/jwt/JwtTokenAdapter.java (Line: 79)
  Commit:      7960b2d471cf75dc2b925e0896b80e7d2a45e489
  8:07PM WRN leaks found: 2
  ```

## What I am doing about it
* **Secret rotation and environment variables:** Replaced the hardcoded secret in `application.properties` with `${APP_JWT_SECRET}` and moved local secrets to environment variables / `.env` ignored by `.gitignore`. *(Status: Done)*
* **Dynamic key generation in tests:** Updated the standalone test in `JwtTokenAdapter.java` to generate temporary random keys at runtime using `SecureRandom` instead of hardcoded strings. *(Status: Done)*
* **Git history scrubbing:** Used `git-filter-repo` on Arch Linux to permanently erase the leaked keys from all historical commits and force-pushed the clean history to GitHub. *(Status: Done)*
* **Automated pre-commit scanning:** Set up a local Git `pre-commit` hook with Gitleaks so future commits containing secrets are automatically blocked before reaching Git history. *(Status: Planned for this week)*

## AI support
* **What I asked:** I asked how to run a secret scanner on my app (initially mistyping Gitleaks as "wikileaks"), how to remove the hardcoded JWT secrets from Spring Boot and a standalone Java `main` test, and step-by-step instructions to scrub the Git history on Arch Linux and reconnect my remote repository.
* **What helped:** The AI understood my typo and guided me to Gitleaks, gave working Java code using `SecureRandom` to replace the static key in the test method, and provided the exact `pacman` and `git-filter-repo` commands for Arch Linux to clean all 64 commits.
* **What it got wrong:** When explaining how to reconnect the remote repository after running `git-filter-repo`, the AI initially wrote an incomplete placeholder URL (`git remote add origin https://github.com`) and assumed HTTPS instead of my configured SSH URL (`git@github.com:Svgz88/svgzOps.git`), which required a follow-up question before I could push.
