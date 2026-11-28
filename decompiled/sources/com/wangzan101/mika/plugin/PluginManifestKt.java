package com.wangzan101.mika.plugin;

import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: PluginManifest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0002\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"ALLOWED_PLUGIN_PERMISSIONS", "", "", "validScriptPath", "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PluginManifestKt {
    private static final Set<String> ALLOWED_PLUGIN_PERMISSIONS = SetsKt.setOf((Object[]) new String[]{"run-scripts", "rewrite-prompt"});

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean validScriptPath(String str) {
        if (str == null || !StringsKt.endsWith$default(str, ".sh", false, 2, (Object) null) || StringsKt.startsWith$default(str, "/", false, 2, (Object) null)) {
            return false;
        }
        String str2 = str;
        if (StringsKt.contains$default((CharSequence) str2, '\\', false, 2, (Object) null)) {
            return false;
        }
        List<String> listSplit$default = StringsKt.split$default((CharSequence) str2, new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null);
        if (!(listSplit$default instanceof Collection) || !listSplit$default.isEmpty()) {
            for (String str3 : listSplit$default) {
                if (Intrinsics.areEqual(str3, "..") || str3.length() == 0) {
                    return false;
                }
            }
        }
        return true;
    }
}
