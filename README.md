# oauth2-oidc-demo

[![CI](https://github.com/arpann2/oauth2-oidc-demo/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/arpann2/oauth2-oidc-demo/actions/workflows/ci.yml)
[![Status: in progress](https://img.shields.io/badge/status-in%20progress-yellow?style=flat-square)](https://github.com/arpann2/k8s-ephemeral-test-envs/blob/main/docs/ROADMAP.md)

[![Java 21](https://img.shields.io/badge/Java-21-437291?style=flat-square&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot 4](https://img.shields.io/badge/Spring_Boot-4-6DB33F?style=flat-square&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Keycloak](https://img.shields.io/badge/Keycloak-008AAA?style=flat-square&logo=keycloak&logoColor=white)](https://www.keycloak.org/)
[![OAuth2/OIDC](https://img.shields.io/badge/OAuth2%2FOIDC-4B5563?style=flat-square)](https://openid.net/developers/how-connect-works/)
[![Platform: k8s-ephemeral-test-envs](https://img.shields.io/badge/platform-k8s--ephemeral--test--envs-326CE5?style=flat-square&logo=kubernetes&logoColor=white)](https://github.com/arpann2/k8s-ephemeral-test-envs)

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

- `OAUTH2_ISSUER_URI` — Keycloak realm issuer URL (OIDC endpoints are discovered from it)
- `OAUTH2_CLIENT_ID`, `OAUTH2_CLIENT_SECRET` — Keycloak client credentials

Behind an ingress or reverse proxy the app honors `X-Forwarded-*` headers, so the OAuth redirect URI is built from the external URL.

## Build the container image

Images are built with Spring Boot's Cloud Native Buildpacks support:

```bash
./mvnw spring-boot:build-image \
  -Dspring-boot.build-image.imageName=ghcr.io/arpann2/oauth2-oidc-demo:local
```

The build needs a Docker-compatible daemon at `/var/run/docker.sock`.

CI publishes images to `ghcr.io/arpann2/oauth2-oidc-demo`:

- pull requests: `pr-<number>-<sha>`
- pushes to `main`: `<sha>`

The GHCR package must be public so the cluster can pull images without credentials.

Run the container with the same OAuth2 environment variables:

```bash
docker run --rm -p 8080:8080 \
  -e OAUTH2_ISSUER_URI -e OAUTH2_CLIENT_ID -e OAUTH2_CLIENT_SECRET \
  ghcr.io/arpann2/oauth2-oidc-demo:local
```

## Related

- Platform repository: <https://github.com/arpann2/k8s-ephemeral-test-envs>
