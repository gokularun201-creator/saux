package com.wangzan101.mika.sync;

/**
 * Supabase project configuration for Saux Cloud Sync (#13).
 * Populate SUPABASE_URL and SUPABASE_ANON_KEY from BuildConfig / environment;
 * never embed service_role keys in client builds.
 */
public final class SupabaseConfig {
    public static final String DEFAULT_SUPABASE_URL = "https://mjdyngtysumhzwhiwdln.supabase.co";
    public static final String DEFAULT_SUPABASE_ANON_KEY = "sb_publishable_350NZBLAFaNBrQCzLVnLtg_PFS6Knhi";

    private final String url;
    private final String anonKey;

    public static SupabaseConfig forSaux() {
        return new SupabaseConfig(DEFAULT_SUPABASE_URL, DEFAULT_SUPABASE_ANON_KEY);
    }

    public SupabaseConfig(String url, String anonKey) {
        if (url == null || url.isBlank() || !url.startsWith("https://")) {
            throw new IllegalArgumentException("SUPABASE_URL must be a valid https:// URL");
        }
        if (anonKey == null || anonKey.isBlank()) {
            throw new IllegalArgumentException("SUPABASE_ANON_KEY must not be blank");
        }
        this.url = url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
        this.anonKey = anonKey.trim();
    }

    public String getUrl() {
        return url;
    }

    public String getAnonKey() {
        return anonKey;
    }

    public String restTableUrl(String table) {
        return url + "/rest/v1/" + table;
    }

    public String authIdTokenUrl() {
        return url + "/auth/v1/token?grant_type=id_token";
    }

    public String authRefreshUrl() {
        return url + "/auth/v1/token?grant_type=refresh_token";
    }
}
