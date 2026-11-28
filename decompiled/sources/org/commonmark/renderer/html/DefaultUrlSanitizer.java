package org.commonmark.renderer.html;

import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import org.commonmark.internal.DocumentParser$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultUrlSanitizer implements UrlSanitizer {
    private Set<String> protocols;

    private boolean isHtmlSpace(int i) {
        return i == 9 || i == 10 || i == 12 || i == 13 || i == 32;
    }

    public DefaultUrlSanitizer() {
        this(DocumentParser$$ExternalSyntheticBackport0.m(new Object[]{ProxyConfig.MATCH_HTTP, ProxyConfig.MATCH_HTTPS, "mailto", McpCategory.DATA}));
    }

    public DefaultUrlSanitizer(Collection<String> collection) {
        this.protocols = new HashSet(collection);
    }

    @Override // org.commonmark.renderer.html.UrlSanitizer
    public String sanitizeLinkUrl(String str) {
        String strStripHtmlSpaces = stripHtmlSpaces(str);
        int length = strStripHtmlSpaces.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = strStripHtmlSpaces.charAt(i);
            if (cCharAt == '#' || cCharAt == '/') {
                break;
            }
            if (cCharAt == ':') {
                if (!this.protocols.contains(strStripHtmlSpaces.substring(0, i).toLowerCase())) {
                    return "";
                }
            } else {
                if (cCharAt == '?') {
                    break;
                }
            }
        }
        return strStripHtmlSpaces;
    }

    @Override // org.commonmark.renderer.html.UrlSanitizer
    public String sanitizeImageUrl(String str) {
        return sanitizeLinkUrl(str);
    }

    private String stripHtmlSpaces(String str) {
        int length = str.length();
        while (length > 0 && isHtmlSpace(str.charAt(length - 1))) {
            length--;
        }
        int i = 0;
        while (i < length && isHtmlSpace(str.charAt(i))) {
            i++;
        }
        return (i == 0 && length == str.length()) ? str : str.substring(i, length);
    }
}
