package com.wangzan101.mika.mcp;

import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * OAuth 2.1 PKCE (RFC 7636) and metadata discovery helper for MCP HTTP/SSE servers (#9).
 */
public final class OAuth21Pkce {
    public static final long DEFAULT_REFRESH_LEEWAY_MS = 60_000L;
    private static final SecureRandom RANDOM = new SecureRandom();

    private OAuth21Pkce() {
    }

    /** Generates a 64-byte URL-safe Base64 PKCE code_verifier (86 chars, RFC 7636 compliant). */
    public static String generateCodeVerifier() {
        byte[] bytes = new byte[64];
        RANDOM.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    /** Generates a 24-byte URL-safe Base64 OAuth state parameter. */
    public static String generateState() {
        byte[] bytes = new byte[24];
        RANDOM.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    /** Computes the RFC 7636 S256 code_challenge for a given code_verifier. */
    public static String computeS256Challenge(String codeVerifier) {
        if (codeVerifier == null || codeVerifier.length() < 43) {
            throw new IllegalArgumentException("code_verifier must be at least 43 characters");
        }
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(codeVerifier.getBytes(StandardCharsets.US_ASCII));
            return Base64.getUrlEncoder().withoutPadding().encodeToString(digest);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 unavailable", e);
        }
    }

    /** Builds the OAuth 2.1 authorization URL with PKCE S256 parameters. */
    public static String buildAuthorizationUrl(
            String authorizationEndpoint,
            String clientId,
            String redirectUri,
            String scope,
            String state,
            String codeChallenge) {
        String sep = authorizationEndpoint.contains("?") ? "&" : "?";
        StringBuilder sb = new StringBuilder(authorizationEndpoint)
                .append(sep).append("response_type=code")
                .append("&client_id=").append(enc(clientId))
                .append("&redirect_uri=").append(enc(redirectUri))
                .append("&state=").append(enc(state))
                .append("&code_challenge=").append(enc(codeChallenge))
                .append("&code_challenge_method=S256");
        if (scope != null && !scope.isBlank()) {
            sb.append("&scope=").append(enc(scope.trim()));
        }
        return sb.toString();
    }

    /** Returns the RFC 9728 Protected Resource Metadata discovery URL for an MCP server URL. */
    public static String protectedResourceMetadataUrl(String mcpServerUrl) {
        URI uri = URI.create(mcpServerUrl);
        return uri.getScheme() + "://" + uri.getAuthority() + "/.well-known/oauth-protected-resource";
    }

    /** Returns the RFC 8414 Authorization Server Metadata discovery URL for an issuer URL. */
    public static String authServerMetadataUrl(String issuerUrl) {
        URI uri = URI.create(issuerUrl);
        return uri.getScheme() + "://" + uri.getAuthority() + "/.well-known/oauth-authorization-server";
    }

    /** Returns true if an access token should be proactively refreshed before expiry. */
    public static boolean needsRefresh(long expiresAtEpochMs, long nowEpochMs) {
        return expiresAtEpochMs > 0L && nowEpochMs + DEFAULT_REFRESH_LEEWAY_MS >= expiresAtEpochMs;
    }

    private static String enc(String v) {
        return URLEncoder.encode(v == null ? "" : v, StandardCharsets.UTF_8);
    }
}
