package com.wangzan101.mika.mcp;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Local OAuth 2.1 PKCE (RFC 7636) authorization server state for "Connect a Computer" (#9).
 * Handles GET /oauth/authorize and POST /oauth/token exchanges with S256 verification
 * and short-lived authorization codes.
 */
public final class McpLocalOAuthServer {
    public static final long CODE_TTL_MS = 120_000L;
    public static final long TOKEN_TTL_MS = 3_600_000L;
    private static final SecureRandom RANDOM = new SecureRandom();

    public static final class PendingAuth {
        public final String clientId;
        public final String redirectUri;
        public final String codeChallenge;
        public final long expiresAtMs;

        PendingAuth(String clientId, String redirectUri, String codeChallenge, long expiresAtMs) {
            this.clientId = clientId;
            this.redirectUri = redirectUri;
            this.codeChallenge = codeChallenge;
            this.expiresAtMs = expiresAtMs;
        }
    }

    public static final class TokenPair {
        public final String accessToken;
        public final String refreshToken;
        public final long expiresInSeconds;

        TokenPair(String accessToken, String refreshToken, long expiresInSeconds) {
            this.accessToken = accessToken;
            this.refreshToken = refreshToken;
            this.expiresInSeconds = expiresInSeconds;
        }
    }

    private final Map<String, PendingAuth> pendingCodes = new ConcurrentHashMap<>();
    private final Map<String, Long> activeTokens = new ConcurrentHashMap<>();
    private final Map<String, String> refreshTokens = new ConcurrentHashMap<>();

    /** Issues an authorization code after the user approves the desktop client on the phone. */
    public String authorize(String clientId, String redirectUri, String codeChallenge, String challengeMethod, boolean userApproved, long nowMs) {
        if (!userApproved) {
            throw new SecurityException("User denied MCP OAuth authorization");
        }
        if (clientId == null || clientId.isBlank() || redirectUri == null || redirectUri.isBlank()) {
            throw new IllegalArgumentException("client_id and redirect_uri are required");
        }
        if (!"S256".equals(challengeMethod) || codeChallenge == null || codeChallenge.isBlank()) {
            throw new IllegalArgumentException("OAuth 2.1 requires PKCE code_challenge_method=S256");
        }
        String code = randomToken(24);
        pendingCodes.put(code, new PendingAuth(clientId, redirectUri, codeChallenge, nowMs + CODE_TTL_MS));
        return code;
    }

    /** Exchanges authorization code + PKCE code_verifier for an access/refresh token pair. */
    public TokenPair exchangeCode(String code, String clientId, String redirectUri, String codeVerifier, long nowMs) {
        PendingAuth pending = pendingCodes.remove(code);
        if (pending == null || nowMs > pending.expiresAtMs) {
            throw new SecurityException("Invalid or expired authorization code");
        }
        if (!pending.clientId.equals(clientId) || !pending.redirectUri.equals(redirectUri)) {
            throw new SecurityException("OAuth client_id or redirect_uri mismatch");
        }
        String computed = OAuth21Pkce.computeS256Challenge(codeVerifier);
        if (!MessageDigest.isEqual(computed.getBytes(), pending.codeChallenge.getBytes())) {
            throw new SecurityException("PKCE code_verifier verification failed");
        }
        return issueTokens(clientId, nowMs);
    }

    /** Exchanges a valid refresh_token for a new access/refresh token pair. */
    public TokenPair refresh(String refreshToken, String clientId, long nowMs) {
        String owner = refreshTokens.remove(refreshToken);
        if (owner == null || !owner.equals(clientId)) {
            throw new SecurityException("Invalid refresh_token");
        }
        return issueTokens(clientId, nowMs);
    }

    public boolean isValidAccessToken(String token, long nowMs) {
        Long exp = token == null ? null : activeTokens.get(token);
        return exp != null && nowMs < exp;
    }

    private TokenPair issueTokens(String clientId, long nowMs) {
        String access = "saux_mcp_" + randomToken(32);
        String refresh = "saux_ref_" + randomToken(32);
        activeTokens.put(access, nowMs + TOKEN_TTL_MS);
        refreshTokens.put(refresh, clientId);
        return new TokenPair(access, refresh, TOKEN_TTL_MS / 1000L);
    }

    private static String randomToken(int byteLen) {
        byte[] b = new byte[byteLen];
        RANDOM.nextBytes(b);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(b);
    }
}
