package com.wangzan101.mika.core.screen.uistate;

import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.safety.verify.Grounding;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ScreenSession.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0000\u001a\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eH\u0000\u001a\u001e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002\u001a\u0018\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"MAX_ELEMENTS", "", "MAX_CHAIN_DIFFS", "INLINE_SETTLE_MS", "", "OCR_WAIT_MS", "OCR_WAIT_POOR_MS", "RECENT_SNAPSHOTS", "ISSUED_MEMORY", "LIMIT_TEXT_MAX", "BLANK_RETRY_MS", "inputFields", "Lcom/wangzan101/mika/core/screen/uistate/InputFields;", "s", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "screenText", "", "observationText", OptionalModuleUtils.OCR, "", "Lcom/wangzan101/mika/core/screen/uistate/VisibleTextLine;", "toPx", "n", "size", "dialogJson", "Lkotlinx/serialization/json/JsonObject;", "d", "Lcom/wangzan101/mika/core/screen/uistate/PageDialog;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ScreenSessionKt {
    private static final long BLANK_RETRY_MS = 300;
    private static final long INLINE_SETTLE_MS = 1500;
    private static final int ISSUED_MEMORY = 256;
    private static final int LIMIT_TEXT_MAX = 120;
    private static final int MAX_CHAIN_DIFFS = 5;
    public static final int MAX_ELEMENTS = 200;
    private static final long OCR_WAIT_MS = 2000;
    private static final long OCR_WAIT_POOR_MS = 5000;
    private static final int RECENT_SNAPSHOTS = 8;

    public static final InputFields inputFields(ScreenSnapshot s) {
        String strReplace$default;
        Object next;
        String name;
        Intrinsics.checkNotNullParameter(s, "s");
        List<UiElement> elements = s.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            UiElement uiElement = (UiElement) obj;
            if (uiElement.getEditable() && !uiElement.getHint() && !uiElement.getSecret() && !StringsKt.isBlank(uiElement.getName())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(StringsKt.replace$default(((UiElement) it.next()).getName(), '\n', ' ', false, 4, (Object) null));
        }
        ArrayList arrayList4 = arrayList3;
        Iterator it2 = arrayList2.iterator();
        do {
            strReplace$default = null;
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!((UiElement) next).getFocused());
        UiElement uiElement2 = (UiElement) next;
        if (uiElement2 != null && (name = uiElement2.getName()) != null) {
            strReplace$default = StringsKt.replace$default(name, '\n', ' ', false, 4, (Object) null);
        }
        return new InputFields(arrayList4, strReplace$default);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ab  */
    public static final String screenText(ScreenSnapshot s) {
        String str;
        String str2;
        PageDialog dialog;
        String title;
        Intrinsics.checkNotNullParameter(s, "s");
        List<UiElement> elements = s.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            UiElement uiElement = (UiElement) obj;
            if (uiElement.getMeaningful() && !StringsKt.isBlank(uiElement.getName()) && !uiElement.getSecret()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(StringsKt.replace$default(((UiElement) it.next()).getName(), '\n', ' ', false, 4, (Object) null));
        }
        ArrayList arrayList4 = arrayList3;
        WebInfo web = s.getWeb();
        String str3 = null;
        if (web == null || (title = web.getTitle()) == null) {
            str = null;
        } else {
            String str4 = !StringsKt.isBlank(title) ? title : null;
            if (str4 != null) {
                str = "网页标题:" + StringsKt.replace$default(str4, '\n', ' ', false, 4, (Object) null);
            } else {
                str = null;
            }
        }
        WebInfo web2 = s.getWeb();
        if (web2 != null && (dialog = web2.getDialog()) != null) {
            str3 = "网页弹框(" + dialog.getKind() + "):" + StringsKt.replace$default(dialog.getMessage(), '\n', ' ', false, 4, (Object) null);
        }
        if (arrayList4.isEmpty() && str == null && str3 == null) {
            return "";
        }
        WebInfo web3 = s.getWeb();
        if (web3 == null || (str2 = "当前网页:" + web3.getUrl()) == null) {
            String packageName = s.getPackageName();
            if (packageName == null) {
                packageName = "未知";
            }
            str2 = Grounding.APP_HEADER + packageName;
        }
        return StringsKt.take(CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull((Object[]) new String[]{str2, str, str3}), (Iterable) arrayList4), StringUtils.LF, null, null, 0, null, null, 62, null), 6000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String observationText(ScreenSnapshot screenSnapshot, List<VisibleTextLine> list) {
        String strScreenText = screenText(screenSnapshot);
        if (list.isEmpty()) {
            return strScreenText;
        }
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{strScreenText, "屏幕可见文字(OCR):", CollectionsKt.joinToString$default(list, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.ScreenSessionKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScreenSessionKt.observationText$lambda$9((VisibleTextLine) obj);
            }
        }, 30, null)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return StringsKt.take(CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, null, 62, null), 6000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence observationText$lambda$9(VisibleTextLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    public static final int toPx(int i, int i2) {
        return MathKt.roundToInt(((double) (i * (i2 - 1))) / 999.0d);
    }

    public static final JsonObject dialogJson(PageDialog d) {
        Intrinsics.checkNotNullParameter(d, "d");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "kind", d.getKind());
        JsonElementBuildersKt.put(jsonObjectBuilder, "message", StringsKt.take(d.getMessage(), 500));
        String defaultText = d.getDefaultText();
        if (defaultText != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "defaultText", StringsKt.take(defaultText, 500));
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "hint", Feedback.INSTANCE.get("page_dialog"));
        return jsonObjectBuilder.build();
    }
}
