package com.wangzan101.mika.cap.sandbox;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: GrantedFolderFiles.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a2\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005H\u0000¨\u0006\u0006"}, d2 = {"grantedFolderLocation", "", "authority", "documentId", "volumeRoot", "Lkotlin/Function1;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GrantedFolderFilesKt {
    public static final String grantedFolderLocation(String str, String documentId, Function1<? super String, String> volumeRoot) {
        String strRemovePrefix;
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        Intrinsics.checkNotNullParameter(volumeRoot, "volumeRoot");
        if (Intrinsics.areEqual(str, "com.android.externalstorage.documents")) {
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) documentId, AbstractJsonLexerKt.COLON, 0, false, 6, (Object) null);
            if (iIndexOf$default < 1) {
                return null;
            }
            String strSubstring = documentId.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            strRemovePrefix = volumeRoot.invoke(strSubstring);
            if (strRemovePrefix == null) {
                return null;
            }
            String strSubstring2 = documentId.substring(iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            if (strSubstring2.length() != 0) {
                strRemovePrefix = strRemovePrefix + "/" + strSubstring2;
            }
        } else {
            if (!Intrinsics.areEqual(str, "com.android.providers.downloads.documents") || !StringsKt.startsWith$default(documentId, "raw:/", false, 2, (Object) null)) {
                return null;
            }
            strRemovePrefix = StringsKt.removePrefix(documentId, (CharSequence) "raw:");
        }
        String str2 = strRemovePrefix;
        if (!StringsKt.startsWith$default((CharSequence) str2, IOUtils.DIR_SEPARATOR_UNIX, false, 2, (Object) null)) {
            return null;
        }
        for (int i = 0; i < str2.length(); i++) {
            char cCharAt = str2.charAt(i);
            if (Character.isISOControl(cCharAt) || cCharAt == '\\') {
                return null;
            }
        }
        List<String> listSplit$default = StringsKt.split$default((CharSequence) StringsKt.drop(strRemovePrefix, 1), new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null);
        if (!(listSplit$default instanceof Collection) || !listSplit$default.isEmpty()) {
            for (String str3 : listSplit$default) {
                if (str3.length() == 0 || Intrinsics.areEqual(str3, ".") || Intrinsics.areEqual(str3, "..")) {
                    return null;
                }
            }
        }
        return strRemovePrefix;
    }
}
