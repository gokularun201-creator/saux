package com.wangzan101.mika.settings;

import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/**
 * RFC 6238 TOTP MFA engine and SHA-256 backup code manager for Saux App Settings (#8).
 * Designed to pair with {@link AesGcmKeyCipher} for encrypted at-rest persistence.
 */
public final class MfaTotpEngine {
    public static final int DIGITS = 6;
    public static final long PERIOD_SECONDS = 30L;
    public static final int SKEW_STEPS = 1;
    public static final int BACKUP_CODE_COUNT = 8;

    private static final char[] BASE32_ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567".toCharArray();
    private static final SecureRandom RANDOM = new SecureRandom();

    private MfaTotpEngine() {
    }

    /** Generates a 160-bit (20-byte) Base32-encoded TOTP secret. */
    public static String generateBase32Secret() {
        byte[] bytes = new byte[20];
        RANDOM.nextBytes(bytes);
        return encodeBase32(bytes);
    }

    /** Builds an otpauth:// URI for authenticator apps (Google Authenticator, Authy, 1Password). */
    public static String buildOtpAuthUri(String issuer, String accountEmail, String base32Secret) {
        String safeIssuer = (issuer == null || issuer.isBlank()) ? "Saux" : issuer.trim();
        String safeEmail = (accountEmail == null || accountEmail.isBlank()) ? "user" : accountEmail.trim();
        String label = urlEncode(safeIssuer) + ":" + urlEncode(safeEmail);
        return "otpauth://totp/" + label
                + "?secret=" + urlEncode(normalizeBase32(base32Secret))
                + "&issuer=" + urlEncode(safeIssuer)
                + "&algorithm=SHA1&digits=" + DIGITS
                + "&period=" + PERIOD_SECONDS;
    }

    /** Computes the 6-digit RFC 6238 TOTP code for the given epoch seconds. */
    public static String generateCode(String base32Secret, long epochSeconds) throws GeneralSecurityException {
        byte[] key = decodeBase32(base32Secret);
        long counter = Math.floorDiv(epochSeconds, PERIOD_SECONDS);
        byte[] msg = ByteBuffer.allocate(8).putLong(counter).array();

        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(new SecretKeySpec(key, "HmacSHA1"));
        byte[] hash = mac.doFinal(msg);

        int offset = hash[hash.length - 1] & 0x0F;
        int binary = ((hash[offset] & 0x7F) << 24)
                | ((hash[offset + 1] & 0xFF) << 16)
                | ((hash[offset + 2] & 0xFF) << 8)
                | (hash[offset + 3] & 0xFF);
        int otp = binary % 1_000_000;
        return String.format("%06d", otp);
    }

    /** Verifies a 6-digit TOTP code with +/- 1 step (30s) clock-skew tolerance. */
    public static boolean verifyCode(String base32Secret, String code, long epochSeconds) {
        if (base32Secret == null || code == null) {
            return false;
        }
        String trimmed = code.trim();
        if (trimmed.length() != DIGITS) {
            return false;
        }
        for (int i = 0; i < trimmed.length(); i++) {
            if (!Character.isDigit(trimmed.charAt(i))) {
                return false;
            }
        }
        try {
            for (int delta = -SKEW_STEPS; delta <= SKEW_STEPS; delta++) {
                String expected = generateCode(base32Secret, epochSeconds + (delta * PERIOD_SECONDS));
                if (MessageDigest.isEqual(
                        expected.getBytes(StandardCharsets.UTF_8),
                        trimmed.getBytes(StandardCharsets.UTF_8))) {
                    return true;
                }
            }
            return false;
        } catch (GeneralSecurityException e) {
            return false;
        }
    }

    /** Generates 8 single-use human-readable backup recovery codes (XXXX-XXXX). */
    public static List<String> generateBackupCodes() {
        List<String> codes = new ArrayList<>(BACKUP_CODE_COUNT);
        for (int i = 0; i < BACKUP_CODE_COUNT; i++) {
            StringBuilder sb = new StringBuilder(9);
            for (int j = 0; j < 8; j++) {
                if (j == 4) {
                    sb.append('-');
                }
                sb.append(BASE32_ALPHABET[RANDOM.nextInt(BASE32_ALPHABET.length)]);
            }
            codes.add(sb.toString());
        }
        return codes;
    }

    /** Hashes a backup code with SHA-256 (hex) after normalizing hyphens/case. */
    public static String hashBackupCode(String code) {
        if (code == null) {
            throw new IllegalArgumentException("code must not be null");
        }
        String normalized = code.replace("-", "").replace(" ", "").toUpperCase();
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(normalized.getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder(digest.length * 2);
            for (byte b : digest) {
                hex.append(String.format("%02x", b));
            }
            return hex.toString();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("SHA-256 unavailable", e);
        }
    }

    /** Consumes a matching hashed backup code in-place; returns true if valid and unused. */
    public static boolean consumeBackupCode(List<String> hashedCodes, String candidateCode) {
        if (hashedCodes == null || candidateCode == null || candidateCode.isBlank()) {
            return false;
        }
        String candidateHash = hashBackupCode(candidateCode);
        for (int i = 0; i < hashedCodes.size(); i++) {
            String stored = hashedCodes.get(i);
            if (stored != null && MessageDigest.isEqual(
                    stored.getBytes(StandardCharsets.UTF_8),
                    candidateHash.getBytes(StandardCharsets.UTF_8))) {
                hashedCodes.remove(i);
                return true;
            }
        }
        return false;
    }

    static String encodeBase32(byte[] data) {
        StringBuilder out = new StringBuilder((data.length * 8 + 4) / 5);
        int buffer = 0;
        int bitsLeft = 0;
        for (byte b : data) {
            buffer = (buffer << 8) | (b & 0xFF);
            bitsLeft += 8;
            while (bitsLeft >= 5) {
                out.append(BASE32_ALPHABET[(buffer >> (bitsLeft - 5)) & 0x1F]);
                bitsLeft -= 5;
            }
        }
        if (bitsLeft > 0) {
            out.append(BASE32_ALPHABET[(buffer << (5 - bitsLeft)) & 0x1F]);
        }
        return out.toString();
    }

    static byte[] decodeBase32(String input) {
        String clean = normalizeBase32(input);
        byte[] out = new byte[(clean.length() * 5) / 8];
        int buffer = 0;
        int bitsLeft = 0;
        int idx = 0;
        for (int i = 0; i < clean.length(); i++) {
            char c = clean.charAt(i);
            int val;
            if (c >= 'A' && c <= 'Z') {
                val = c - 'A';
            } else if (c >= '2' && c <= '7') {
                val = 26 + (c - '2');
            } else {
                throw new IllegalArgumentException("Invalid Base32 char: " + c);
            }
            buffer = (buffer << 5) | val;
            bitsLeft += 5;
            if (bitsLeft >= 8) {
                out[idx++] = (byte) ((buffer >> (bitsLeft - 8)) & 0xFF);
                bitsLeft -= 8;
            }
        }
        return out;
    }

    private static String normalizeBase32(String s) {
        return s == null ? "" : s.replace("=", "").replace(" ", "").toUpperCase();
    }

    private static String urlEncode(String s) {
        return URLEncoder.encode(s, StandardCharsets.UTF_8).replace("+", "%20");
    }
}
