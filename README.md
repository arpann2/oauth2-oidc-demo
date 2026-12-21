# oauth2-oidc-demo

Spring Boot workload demonstrating OAuth2/OIDC login via Keycloak. This app is the **workload under test** for the ephemeral test environment platform [`k8s-ephemeral-test-envs`](https://github.com/arpann2/k8s-ephemeral-test-envs): its container image is deployed into a disposable environment per pull request.

## Endpoints

| Path | Description |
|---|---|
| `/login` | Custom login page; redirects to Keycloak |
| `/profile` | Authenticated view of OIDC claims and granted scopes |

## Run locally

Requires a Keycloak realm/client with the redirect URI matching the app.

```bash
cp .env.example .env   # fill in real values; .env is gitignored
./mvnw spring-boot:run
```

## Configuration

All environment-specific values are read from environment variables (see `.env.example`):

- `OAUTH2_ISSUER_URI`, `OAUTH2_CLIENT_ID`, `OAUTH2_CLIENT_SECRET`
- `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`

## Container image

Published by CI to `ghcr.io/arpann2/oauth2-oidc-demo:<tag>` (pipeline added in Phase 1 of the platform roadmap).

## Related

- Platform repository: <https://github.com/arpann2/k8s-ephemeral-test-envs>
