package com.wangzan101.mika.cap.phone.a11y;

import android.R;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.wangzan101.mika.core.cap.phone.GesturePacing;
import com.wangzan101.mika.core.cap.phone.TypingPacing;
import com.wangzan101.mika.core.screen.uistate.AccuracyKt;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.ScreenPortKt;
import com.wangzan101.mika.core.screen.uistate.TextField;
import com.wangzan101.mika.core.screen.uistate.UnseenField;
import com.wangzan101.mika.core.screen.uistate.Verification;
import com.wangzan101.mika.core.screen.uistate.VisibleTextLine;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: TextInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\tH\u0080@¢\u0006\u0004\b\f\u0010\rJ \u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\tH\u0080@¢\u0006\u0004\b\u0011\u0010\u0012J$\u0010\u0013\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0080@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0080@¢\u0006\u0004\b\u0017\u0010\u0018J(\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\tH\u0080@¢\u0006\u0004\b\u001d\u0010\u001eJ2\u0010\u001f\u001a\u0004\u0018\u00010\u00072\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\tH\u0080@¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020(2\u0006\u0010 \u001a\u00020!H\u0000¢\u0006\u0002\b)J\u001d\u0010*\u001a\u00020(2\u0006\u0010+\u001a\u00020!2\u0006\u0010,\u001a\u00020!H\u0000¢\u0006\u0002\b-J\u001d\u0010.\u001a\u00020(2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0000¢\u0006\u0002\b/J\u001d\u00100\u001a\u00020(2\u0006\u00101\u001a\u00020!2\u0006\u00102\u001a\u00020!H\u0000¢\u0006\u0002\b3J \u00104\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0080@¢\u0006\u0004\b5\u00106J\"\u00107\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\t2\b\b\u0002\u00108\u001a\u00020(H\u0080@¢\u0006\u0004\b9\u0010:J\u0019\u0010;\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000b\u001a\u00020\tH\u0000¢\u0006\u0004\b<\u0010=J\u001f\u0010>\u001a\u0004\u0018\u00010?2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0002\b@J\u0013\u0010A\u001a\u0004\u0018\u00010!*\u00020?H\u0000¢\u0006\u0002\bBJ\u001f\u0010A\u001a\u0004\u0018\u00010!2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0002\bBJ\u0015\u0010C\u001a\u00020(2\u0006\u0010D\u001a\u00020?H\u0000¢\u0006\u0002\bEJ1\u0010F\u001a\u0016\u0012\u0004\u0012\u00020H\u0012\n\u0012\b\u0012\u0004\u0012\u00020J0I\u0018\u00010G2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0000¢\u0006\u0002\bKJ\"\u0010L\u001a\u0004\u0018\u00010\u00072\u0006\u0010 \u001a\u00020!2\u0006\u0010\u000b\u001a\u00020\tH\u0080@¢\u0006\u0004\bM\u0010NJ\u001a\u0010O\u001a\u00020\u00072\b\b\u0002\u00108\u001a\u00020(H\u0080@¢\u0006\u0004\bP\u0010QJ\u0015\u0010R\u001a\u00020\u001b2\u0006\u0010S\u001a\u00020\u001bH\u0000¢\u0006\u0002\bTJ\u0006\u0010U\u001a\u00020(J\u0015\u0010V\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010IH\u0000¢\u0006\u0002\bWJ\u000f\u0010X\u001a\u0004\u0018\u00010HH\u0000¢\u0006\u0002\bYR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Z"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/TextInput;", "", "screen", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen;", "<init>", "(Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen;)V", "typeText", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "ref", "", "snapshotId", "text", "typeText$app_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "typeField", "found", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$Field$Found;", "typeField$app_release", "(Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$Field$Found;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearText", "clearText$app_release", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearField", "clearField$app_release", "(Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$Field$Found;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "typeAt", "x", "", "y", "typeAt$app_release", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "typeWithKeys", "anchor", "Landroid/view/accessibility/AccessibilityNodeInfo;", "original", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$FieldShape;", "taskId", "typeWithKeys$app_release", "(Landroid/view/accessibility/AccessibilityNodeInfo;Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$FieldShape;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pointEditorFocusMismatch", "", "pointEditorFocusMismatch$app_release", "samePointFocus", "target", "focus", "samePointFocus$app_release", "pointEditorHasFocus", "pointEditorHasFocus$app_release", "within", "node", "possibleAncestor", "within$app_release", "clearAt", "clearAt$app_release", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "typeUnseen", "atPoint", "typeUnseen$app_release", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pasteUnseen", "pasteUnseen$app_release", "(Ljava/lang/String;)Ljava/lang/Integer;", "pointHit", "Lcom/wangzan101/mika/cap/phone/a11y/NodeEntry;", "pointHit$app_release", "contextPasteAnchor", "contextPasteAnchor$app_release", "contextPasteCandidate", "entry", "contextPasteCandidate$app_release", "contextPasteScope", "Lkotlin/Pair;", "Landroid/graphics/Rect;", "", "Landroid/view/accessibility/AccessibilityWindowInfo;", "contextPasteScope$app_release", "pasteFromContextMenu", "pasteFromContextMenu$app_release", "(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearUnseen", "clearUnseen$app_release", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ctrlKey", "keyCode", "ctrlKey$app_release", "keyboardUp", "imeBox", "imeBox$app_release", "imeBounds", "imeBounds$app_release", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TextInput {
    public static final int $stable = 8;
    private final AndroidScreen screen;

    public TextInput(AndroidScreen screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.screen = screen;
    }

    public final Object typeText$app_release(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TextInput$typeText$2(this, str, str2, str3, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:53:0x0204  */
    /* JADX WARN: Code duplicated, block: B:56:0x0245 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x0246  */
    /* JADX WARN: Code duplicated, block: B:60:0x0286 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0287  */
    /* JADX WARN: Code duplicated, block: B:64:0x029b  */
    /* JADX WARN: Code duplicated, block: B:65:0x029e  */
    /* JADX WARN: Code duplicated, block: B:68:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:69:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:72:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:73:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:76:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:77:0x02be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:81:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:84:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:87:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:92:0x032f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:93:0x0330 A[PHI: r0
  0x0330: PHI (r0v51 java.lang.Object) = (r0v49 java.lang.Object), (r0v1 java.lang.Object) binds: [B:91:0x032d, B:14:0x0035] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, android.view.accessibility.AccessibilityNodeInfo] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.wangzan101.mika.cap.phone.a11y.AndroidScreen$FieldShape] */
    /* JADX WARN: Type inference failed for: r0v42, types: [T, android.view.accessibility.AccessibilityNodeInfo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v43, types: [T, com.wangzan101.mika.cap.phone.a11y.AndroidScreen$FieldShape] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object typeField$app_release(AndroidScreen.Field.Found found, String str, Continuation<? super ActionResult> continuation) {
        TextInput$typeField$1 textInput$typeField$1;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Ref.BooleanRef booleanRef;
        Ref.BooleanRef booleanRef2;
        AndroidScreen.Field.Found found2;
        String str2;
        AccessibilityNodeInfo accessibilityNodeInfoFocusedEditable$app_release;
        Ref.BooleanRef booleanRef3;
        final boolean zInWebView$app_release;
        final Ref.BooleanRef booleanRef4;
        boolean z;
        TextField textField;
        Ref.ObjectRef objectRef3;
        Ref.BooleanRef booleanRef5;
        final Set set;
        Function1<String, TypingPacing> typing$app_release;
        CharSequence packageName;
        String string;
        Object obj;
        final String str3;
        TextField textField2;
        AndroidScreen.Field.Found found3;
        Ref.BooleanRef booleanRef6;
        Ref.BooleanRef booleanRef7;
        final Ref.BooleanRef booleanRef8;
        Object obj2;
        Object objTypeAndVerify;
        Ref.BooleanRef booleanRef9;
        AndroidScreen.Field.Found found4;
        Ref.BooleanRef booleanRef10;
        Ref.ObjectRef objectRef4;
        Ref.BooleanRef booleanRef11;
        Verification verification;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String strJoinToString$default;
        if (continuation instanceof TextInput$typeField$1) {
            textInput$typeField$1 = (TextInput$typeField$1) continuation;
            if ((textInput$typeField$1.label & Integer.MIN_VALUE) != 0) {
                textInput$typeField$1.label -= Integer.MIN_VALUE;
            } else {
                textInput$typeField$1 = new TextInput$typeField$1(this, continuation);
            }
        } else {
            textInput$typeField$1 = new TextInput$typeField$1(this, continuation);
        }
        TextInput$typeField$1 textInput$typeField$2 = textInput$typeField$1;
        Object objOk$app_release$default = textInput$typeField$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = textInput$typeField$2.label;
        char c = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(objOk$app_release$default);
            objectRef = new Ref.ObjectRef();
            objectRef.element = found.getNode();
            objectRef2 = new Ref.ObjectRef();
            objectRef2.element = AndroidScreen.FieldShape.INSTANCE.of((AccessibilityNodeInfo) objectRef.element);
            booleanRef = new Ref.BooleanRef();
            booleanRef2 = new Ref.BooleanRef();
            if (((AccessibilityNodeInfo) objectRef.element).isFocused()) {
                found2 = found;
                str2 = str;
            } else {
                ((AccessibilityNodeInfo) objectRef.element).performAction(1);
                ((AccessibilityNodeInfo) objectRef.element).refresh();
                if (((AccessibilityNodeInfo) objectRef.element).isFocused()) {
                    found2 = found;
                    str2 = str;
                } else {
                    accessibilityNodeInfoFocusedEditable$app_release = this.screen.focusedEditable$app_release();
                    AndroidScreen androidScreen = this.screen;
                    TextInput$typeField$2 textInput$typeField$3 = new TextInput$typeField$2(this, objectRef, null);
                    found2 = found;
                    textInput$typeField$2.L$0 = found2;
                    str2 = str;
                    textInput$typeField$2.L$1 = str2;
                    textInput$typeField$2.L$2 = objectRef;
                    textInput$typeField$2.L$3 = objectRef2;
                    textInput$typeField$2.L$4 = booleanRef;
                    textInput$typeField$2.L$5 = booleanRef2;
                    textInput$typeField$2.L$6 = accessibilityNodeInfoFocusedEditable$app_release;
                    textInput$typeField$2.label = 1;
                    if (androidScreen.withEventClock$app_release(textInput$typeField$3, textInput$typeField$2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                booleanRef.element = !((AccessibilityNodeInfo) objectRef.element).isFocused();
            }
            booleanRef3 = booleanRef2;
            Ref.BooleanRef booleanRef12 = booleanRef;
            final Ref.ObjectRef objectRef5 = objectRef2;
            zInWebView$app_release = this.screen.inWebView$app_release((AccessibilityNodeInfo) objectRef.element);
            booleanRef4 = new Ref.BooleanRef();
            if (zInWebView$app_release || !((AccessibilityNodeInfo) objectRef.element).isPassword()) {
                z = false;
            } else {
                z = true;
            }
            booleanRef4.element = z;
            final Ref.BooleanRef booleanRef13 = new Ref.BooleanRef();
            final String strPlaceholderOf = ScreenReader.INSTANCE.placeholderOf((AccessibilityNodeInfo) objectRef.element);
            final Ref.ObjectRef objectRef6 = objectRef;
            objectRef3 = objectRef;
            final String str9 = str2;
            booleanRef5 = booleanRef12;
            textField = new TextField() { // from class: com.wangzan101.mika.cap.phone.a11y.TextInput$typeField$io$1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v10 */
                /* JADX WARN: Type inference failed for: r0v15 */
                /* JADX WARN: Type inference failed for: r0v9, types: [T, android.view.accessibility.AccessibilityNodeInfo] */
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // com.wangzan101.mika.core.screen.uistate.TextField
                public String read() {
                    if (booleanRef13.element) {
                        return null;
                    }
                    if (objectRef6.element.refresh() && this.screen.visibleInputTarget$app_release(objectRef6.element)) {
                        return ScreenReader.INSTANCE.fieldText(objectRef6.element, strPlaceholderOf, str9);
                    }
                    AccessibilityNodeInfo accessibilityNodeInfoFocusedEditable$app_release2 = this.screen.focusedEditable$app_release();
                    if (accessibilityNodeInfoFocusedEditable$app_release2 != null) {
                        boolean zSameField$app_release = this.screen.sameField$app_release(objectRef5.element, accessibilityNodeInfoFocusedEditable$app_release2);
                        ?? r0 = accessibilityNodeInfoFocusedEditable$app_release2;
                        if (!zSameField$app_release) {
                            r0 = 0;
                        }
                        if (r0 != 0) {
                            objectRef6.element = r0;
                            return ScreenReader.INSTANCE.fieldText(r0, strPlaceholderOf, str9);
                        }
                    }
                    return null;
                }

                @Override // com.wangzan101.mika.core.screen.uistate.TextField
                public boolean write(String text) {
                    Intrinsics.checkNotNullParameter(text, "text");
                    return (!zInWebView$app_release || booleanRef4.element) ? this.screen.setText$app_release(objectRef6.element, text) : TextInput.typeField$writeByInput(this, objectRef6, booleanRef4, booleanRef13, text);
                }

                @Override // com.wangzan101.mika.core.screen.uistate.TextField
                public boolean retry(String text) {
                    Intrinsics.checkNotNullParameter(text, "text");
                    if (!zInWebView$app_release && !booleanRef4.element) {
                        return TextInput.typeField$writeByInput(this, objectRef6, booleanRef4, booleanRef13, text);
                    }
                    return write(text);
                }
            };
            set = CollectionsKt.toSet(this.screen.read$app_release().getTexts());
            typing$app_release = this.screen.getTyping$app_release();
            packageName = ((AccessibilityNodeInfo) objectRef3.element).getPackageName();
            if (packageName != null) {
                string = packageName.toString();
            } else {
                string = null;
            }
            textInput$typeField$2.L$0 = found2;
            textInput$typeField$2.L$1 = str2;
            textInput$typeField$2.L$2 = objectRef3;
            textInput$typeField$2.L$3 = booleanRef5;
            textInput$typeField$2.L$4 = booleanRef3;
            textInput$typeField$2.L$5 = booleanRef4;
            textInput$typeField$2.L$6 = textField;
            textInput$typeField$2.L$7 = set;
            textInput$typeField$2.label = 2;
            obj = coroutine_suspended;
            if (TypingPacing.leadIn$default(typing$app_release.invoke(string).forField(zInWebView$app_release, ((AccessibilityNodeInfo) objectRef3.element).isPassword()), textField, str2, null, textInput$typeField$2, 4, null) == obj) {
                return obj;
            }
            str3 = str2;
            textField2 = textField;
            found3 = found2;
            booleanRef6 = booleanRef3;
            booleanRef7 = booleanRef4;
            booleanRef8 = new Ref.BooleanRef();
            TextInput$typeField$verification$1 textInput$typeField$verification$1 = new TextInput$typeField$verification$1(this, null);
            Function0 function0 = new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.TextInput$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(TextInput.typeField$lambda$4(str3, this, set, booleanRef8));
                }
            };
            boolean zIsPassword = ((AccessibilityNodeInfo) objectRef3.element).isPassword();
            textInput$typeField$2.L$0 = found3;
            textInput$typeField$2.L$1 = objectRef3;
            textInput$typeField$2.L$2 = booleanRef5;
            textInput$typeField$2.L$3 = booleanRef6;
            textInput$typeField$2.L$4 = booleanRef7;
            textInput$typeField$2.L$5 = booleanRef8;
            textInput$typeField$2.L$6 = null;
            textInput$typeField$2.L$7 = null;
            textInput$typeField$2.label = 3;
            obj2 = obj;
            objTypeAndVerify = AccuracyKt.typeAndVerify(textField2, str3, 2, textInput$typeField$verification$1, function0, zIsPassword, textInput$typeField$2);
            if (objTypeAndVerify == obj2) {
                return obj2;
            }
            booleanRef9 = booleanRef6;
            found4 = found3;
            booleanRef10 = booleanRef5;
            objectRef4 = objectRef3;
            booleanRef11 = booleanRef7;
            objOk$app_release$default = objTypeAndVerify;
            verification = (Verification) objOk$app_release$default;
            String[] strArr = new String[5];
            if (found4.getTapped()) {
                str4 = AndroidScreen.HINT_TAPPED_TO_FOCUS;
            } else {
                str4 = null;
            }
            strArr[0] = str4;
            if (booleanRef9.element) {
                str5 = AndroidScreen.HINT_FIELD_REPLACED;
            } else {
                str5 = null;
            }
            strArr[c] = str5;
            if (booleanRef10.element) {
                str6 = AndroidScreen.HINT_FOCUS_UNCONFIRMED;
            } else {
                str6 = null;
            }
            strArr[2] = str6;
            if (booleanRef8.element) {
                str7 = AndroidScreen.HINT_READBACK_FROZEN;
            } else {
                str7 = null;
            }
            strArr[3] = str7;
            if (booleanRef11.element) {
                str8 = AndroidScreen.HINT_PASTE_UNAVAILABLE;
            } else {
                str8 = null;
            }
            strArr[4] = str8;
            strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.SPACE, null, null, 0, null, null, 62, null);
            if (strJoinToString$default.length() == 0) {
                strJoinToString$default = null;
            }
            String str10 = strJoinToString$default;
            if (booleanRef11.element) {
                verification = Verification.UNKNOWN;
            }
            AndroidScreen androidScreen2 = this.screen;
            boolean zIsPassword2 = ((AccessibilityNodeInfo) objectRef4.element).isPassword();
            String relocatedTo = found4.getRelocatedTo();
            textInput$typeField$2.L$0 = null;
            textInput$typeField$2.L$1 = null;
            textInput$typeField$2.L$2 = null;
            textInput$typeField$2.L$3 = null;
            textInput$typeField$2.L$4 = null;
            textInput$typeField$2.L$5 = null;
            textInput$typeField$2.label = 4;
            objOk$app_release$default = AndroidScreen.ok$app_release$default(androidScreen2, null, relocatedTo, verification, str10, zIsPassword2, null, null, textInput$typeField$2, 97, null);
            if (objOk$app_release$default == obj2) {
                return obj2;
            }
            return objOk$app_release$default;
        }
        if (i == 1) {
            accessibilityNodeInfoFocusedEditable$app_release = (AccessibilityNodeInfo) textInput$typeField$2.L$6;
            booleanRef2 = (Ref.BooleanRef) textInput$typeField$2.L$5;
            booleanRef = (Ref.BooleanRef) textInput$typeField$2.L$4;
            objectRef2 = (Ref.ObjectRef) textInput$typeField$2.L$3;
            objectRef = (Ref.ObjectRef) textInput$typeField$2.L$2;
            String str11 = (String) textInput$typeField$2.L$1;
            found2 = (AndroidScreen.Field.Found) textInput$typeField$2.L$0;
            ResultKt.throwOnFailure(objOk$app_release$default);
            str2 = str11;
        } else if (i == 2) {
            set = (Set) textInput$typeField$2.L$7;
            textField2 = (TextInput$typeField$io$1) textInput$typeField$2.L$6;
            Ref.BooleanRef booleanRef14 = (Ref.BooleanRef) textInput$typeField$2.L$5;
            Ref.BooleanRef booleanRef15 = (Ref.BooleanRef) textInput$typeField$2.L$4;
            Ref.BooleanRef booleanRef16 = (Ref.BooleanRef) textInput$typeField$2.L$3;
            Ref.ObjectRef objectRef7 = (Ref.ObjectRef) textInput$typeField$2.L$2;
            String str12 = (String) textInput$typeField$2.L$1;
            AndroidScreen.Field.Found found5 = (AndroidScreen.Field.Found) textInput$typeField$2.L$0;
            ResultKt.throwOnFailure(objOk$app_release$default);
            booleanRef7 = booleanRef14;
            objectRef3 = objectRef7;
            str3 = str12;
            obj = coroutine_suspended;
            booleanRef5 = booleanRef16;
            found3 = found5;
            booleanRef6 = booleanRef15;
            booleanRef8 = new Ref.BooleanRef();
            TextInput$typeField$verification$1 textInput$typeField$verification$2 = new TextInput$typeField$verification$1(this, null);
            Function0 function1 = new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.TextInput$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(TextInput.typeField$lambda$4(str3, this, set, booleanRef8));
                }
            };
            boolean zIsPassword3 = ((AccessibilityNodeInfo) objectRef3.element).isPassword();
            textInput$typeField$2.L$0 = found3;
            textInput$typeField$2.L$1 = objectRef3;
            textInput$typeField$2.L$2 = booleanRef5;
            textInput$typeField$2.L$3 = booleanRef6;
            textInput$typeField$2.L$4 = booleanRef7;
            textInput$typeField$2.L$5 = booleanRef8;
            textInput$typeField$2.L$6 = null;
            textInput$typeField$2.L$7 = null;
            textInput$typeField$2.label = 3;
            obj2 = obj;
            objTypeAndVerify = AccuracyKt.typeAndVerify(textField2, str3, 2, textInput$typeField$verification$2, function1, zIsPassword3, textInput$typeField$2);
            if (objTypeAndVerify == obj2) {
                return obj2;
            }
            booleanRef9 = booleanRef6;
            found4 = found3;
            booleanRef10 = booleanRef5;
            objectRef4 = objectRef3;
            booleanRef11 = booleanRef7;
            objOk$app_release$default = objTypeAndVerify;
            verification = (Verification) objOk$app_release$default;
            String[] strArr2 = new String[5];
            if (found4.getTapped()) {
                str4 = AndroidScreen.HINT_TAPPED_TO_FOCUS;
            } else {
                str4 = null;
            }
            strArr2[0] = str4;
            if (booleanRef9.element) {
                str5 = AndroidScreen.HINT_FIELD_REPLACED;
            } else {
                str5 = null;
            }
            strArr2[c] = str5;
            if (booleanRef10.element) {
                str6 = AndroidScreen.HINT_FOCUS_UNCONFIRMED;
            } else {
                str6 = null;
            }
            strArr2[2] = str6;
            if (booleanRef8.element) {
                str7 = AndroidScreen.HINT_READBACK_FROZEN;
            } else {
                str7 = null;
            }
            strArr2[3] = str7;
            if (booleanRef11.element) {
                str8 = AndroidScreen.HINT_PASTE_UNAVAILABLE;
            } else {
                str8 = null;
            }
            strArr2[4] = str8;
            strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr2), StringUtils.SPACE, null, null, 0, null, null, 62, null);
            if (strJoinToString$default.length() == 0) {
                strJoinToString$default = null;
            }
            String str13 = strJoinToString$default;
            if (booleanRef11.element) {
                verification = Verification.UNKNOWN;
            }
            AndroidScreen androidScreen3 = this.screen;
            boolean zIsPassword4 = ((AccessibilityNodeInfo) objectRef4.element).isPassword();
            String relocatedTo2 = found4.getRelocatedTo();
            textInput$typeField$2.L$0 = null;
            textInput$typeField$2.L$1 = null;
            textInput$typeField$2.L$2 = null;
            textInput$typeField$2.L$3 = null;
            textInput$typeField$2.L$4 = null;
            textInput$typeField$2.L$5 = null;
            textInput$typeField$2.label = 4;
            objOk$app_release$default = AndroidScreen.ok$app_release$default(androidScreen3, null, relocatedTo2, verification, str13, zIsPassword4, null, null, textInput$typeField$2, 97, null);
            if (objOk$app_release$default == obj2) {
                return obj2;
            }
        } else if (i == 3) {
            Ref.BooleanRef booleanRef17 = (Ref.BooleanRef) textInput$typeField$2.L$5;
            booleanRef11 = (Ref.BooleanRef) textInput$typeField$2.L$4;
            booleanRef9 = (Ref.BooleanRef) textInput$typeField$2.L$3;
            booleanRef10 = (Ref.BooleanRef) textInput$typeField$2.L$2;
            objectRef4 = (Ref.ObjectRef) textInput$typeField$2.L$1;
            found4 = (AndroidScreen.Field.Found) textInput$typeField$2.L$0;
            ResultKt.throwOnFailure(objOk$app_release$default);
            booleanRef8 = booleanRef17;
            c = 1;
            obj2 = coroutine_suspended;
            verification = (Verification) objOk$app_release$default;
            String[] strArr3 = new String[5];
            if (found4.getTapped()) {
                str4 = AndroidScreen.HINT_TAPPED_TO_FOCUS;
            } else {
                str4 = null;
            }
            strArr3[0] = str4;
            if (booleanRef9.element) {
                str5 = AndroidScreen.HINT_FIELD_REPLACED;
            } else {
                str5 = null;
            }
            strArr3[c] = str5;
            if (booleanRef10.element) {
                str6 = AndroidScreen.HINT_FOCUS_UNCONFIRMED;
            } else {
                str6 = null;
            }
            strArr3[2] = str6;
            if (booleanRef8.element) {
                str7 = AndroidScreen.HINT_READBACK_FROZEN;
            } else {
                str7 = null;
            }
            strArr3[3] = str7;
            if (booleanRef11.element) {
                str8 = AndroidScreen.HINT_PASTE_UNAVAILABLE;
            } else {
                str8 = null;
            }
            strArr3[4] = str8;
            strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr3), StringUtils.SPACE, null, null, 0, null, null, 62, null);
            if (strJoinToString$default.length() == 0) {
                strJoinToString$default = null;
            }
            String str14 = strJoinToString$default;
            if (booleanRef11.element && verification != Verification.MISMATCH) {
                verification = Verification.UNKNOWN;
            }
            AndroidScreen androidScreen4 = this.screen;
            boolean zIsPassword5 = ((AccessibilityNodeInfo) objectRef4.element).isPassword();
            String relocatedTo3 = found4.getRelocatedTo();
            textInput$typeField$2.L$0 = null;
            textInput$typeField$2.L$1 = null;
            textInput$typeField$2.L$2 = null;
            textInput$typeField$2.L$3 = null;
            textInput$typeField$2.L$4 = null;
            textInput$typeField$2.L$5 = null;
            textInput$typeField$2.label = 4;
            objOk$app_release$default = AndroidScreen.ok$app_release$default(androidScreen4, null, relocatedTo3, verification, str14, zIsPassword5, null, null, textInput$typeField$2, 97, null);
            if (objOk$app_release$default == obj2) {
                return obj2;
            }
        } else {
            if (i != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objOk$app_release$default);
        }
        return objOk$app_release$default;
        ?? FocusedEditable$app_release = this.screen.focusedEditable$app_release();
        if (FocusedEditable$app_release != 0) {
            if (this.screen.sameField$app_release((AndroidScreen.FieldShape) objectRef2.element, FocusedEditable$app_release)) {
                objectRef.element = FocusedEditable$app_release;
            } else if (!Intrinsics.areEqual((Object) FocusedEditable$app_release, accessibilityNodeInfoFocusedEditable$app_release) && Intrinsics.areEqual(FocusedEditable$app_release.getPackageName(), ((AccessibilityNodeInfo) objectRef.element).getPackageName()) && (!((AccessibilityNodeInfo) objectRef.element).refresh() || !this.screen.visibleInputTarget$app_release((AccessibilityNodeInfo) objectRef.element))) {
                objectRef.element = FocusedEditable$app_release;
                objectRef2.element = AndroidScreen.FieldShape.INSTANCE.of(FocusedEditable$app_release);
                booleanRef2.element = true;
            }
        }
        booleanRef.element = !((AccessibilityNodeInfo) objectRef.element).isFocused();
        booleanRef3 = booleanRef2;
        Ref.BooleanRef booleanRef18 = booleanRef;
        final Ref.ObjectRef<AndroidScreen.FieldShape> objectRef8 = objectRef2;
        zInWebView$app_release = this.screen.inWebView$app_release((AccessibilityNodeInfo) objectRef.element);
        booleanRef4 = new Ref.BooleanRef();
        if (zInWebView$app_release) {
            z = false;
        } else {
            z = false;
        }
        booleanRef4.element = z;
        final Ref.BooleanRef booleanRef19 = new Ref.BooleanRef();
        final String strPlaceholderOf2 = ScreenReader.INSTANCE.placeholderOf((AccessibilityNodeInfo) objectRef.element);
        final Ref.ObjectRef<AccessibilityNodeInfo> objectRef9 = objectRef;
        objectRef3 = objectRef;
        final String str15 = str2;
        booleanRef5 = booleanRef18;
        textField = new TextField() { // from class: com.wangzan101.mika.cap.phone.a11y.TextInput$typeField$io$1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v10 */
            /* JADX WARN: Type inference failed for: r0v15 */
            /* JADX WARN: Type inference failed for: r0v9, types: [T, android.view.accessibility.AccessibilityNodeInfo] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.wangzan101.mika.core.screen.uistate.TextField
            public String read() {
                if (booleanRef19.element) {
                    return null;
                }
                if (objectRef9.element.refresh() && this.screen.visibleInputTarget$app_release(objectRef9.element)) {
                    return ScreenReader.INSTANCE.fieldText(objectRef9.element, strPlaceholderOf2, str15);
                }
                AccessibilityNodeInfo accessibilityNodeInfoFocusedEditable$app_release2 = this.screen.focusedEditable$app_release();
                if (accessibilityNodeInfoFocusedEditable$app_release2 != null) {
                    boolean zSameField$app_release = this.screen.sameField$app_release(objectRef8.element, accessibilityNodeInfoFocusedEditable$app_release2);
                    ?? r0 = accessibilityNodeInfoFocusedEditable$app_release2;
                    if (!zSameField$app_release) {
                        r0 = 0;
                    }
                    if (r0 != 0) {
                        objectRef9.element = r0;
                        return ScreenReader.INSTANCE.fieldText(r0, strPlaceholderOf2, str15);
                    }
                }
                return null;
            }

            @Override // com.wangzan101.mika.core.screen.uistate.TextField
            public boolean write(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                return (!zInWebView$app_release || booleanRef4.element) ? this.screen.setText$app_release(objectRef9.element, text) : TextInput.typeField$writeByInput(this, objectRef9, booleanRef4, booleanRef19, text);
            }

            @Override // com.wangzan101.mika.core.screen.uistate.TextField
            public boolean retry(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                if (!zInWebView$app_release && !booleanRef4.element) {
                    return TextInput.typeField$writeByInput(this, objectRef9, booleanRef4, booleanRef19, text);
                }
                return write(text);
            }
        };
        set = CollectionsKt.toSet(this.screen.read$app_release().getTexts());
        typing$app_release = this.screen.getTyping$app_release();
        packageName = ((AccessibilityNodeInfo) objectRef3.element).getPackageName();
        if (packageName != null) {
            string = packageName.toString();
        } else {
            string = null;
        }
        textInput$typeField$2.L$0 = found2;
        textInput$typeField$2.L$1 = str2;
        textInput$typeField$2.L$2 = objectRef3;
        textInput$typeField$2.L$3 = booleanRef5;
        textInput$typeField$2.L$4 = booleanRef3;
        textInput$typeField$2.L$5 = booleanRef4;
        textInput$typeField$2.L$6 = textField;
        textInput$typeField$2.L$7 = set;
        textInput$typeField$2.label = 2;
        obj = coroutine_suspended;
        if (TypingPacing.leadIn$default(typing$app_release.invoke(string).forField(zInWebView$app_release, ((AccessibilityNodeInfo) objectRef3.element).isPassword()), textField, str2, null, textInput$typeField$2, 4, null) == obj) {
            return obj;
        }
        str3 = str2;
        textField2 = textField;
        found3 = found2;
        booleanRef6 = booleanRef3;
        booleanRef7 = booleanRef4;
        booleanRef8 = new Ref.BooleanRef();
        TextInput$typeField$verification$1 textInput$typeField$verification$3 = new TextInput$typeField$verification$1(this, null);
        Function0 function2 = new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.TextInput$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(TextInput.typeField$lambda$4(str3, this, set, booleanRef8));
            }
        };
        boolean zIsPassword6 = ((AccessibilityNodeInfo) objectRef3.element).isPassword();
        textInput$typeField$2.L$0 = found3;
        textInput$typeField$2.L$1 = objectRef3;
        textInput$typeField$2.L$2 = booleanRef5;
        textInput$typeField$2.L$3 = booleanRef6;
        textInput$typeField$2.L$4 = booleanRef7;
        textInput$typeField$2.L$5 = booleanRef8;
        textInput$typeField$2.L$6 = null;
        textInput$typeField$2.L$7 = null;
        textInput$typeField$2.label = 3;
        obj2 = obj;
        objTypeAndVerify = AccuracyKt.typeAndVerify(textField2, str3, 2, textInput$typeField$verification$3, function2, zIsPassword6, textInput$typeField$2);
        if (objTypeAndVerify == obj2) {
            return obj2;
        }
        booleanRef9 = booleanRef6;
        found4 = found3;
        booleanRef10 = booleanRef5;
        objectRef4 = objectRef3;
        booleanRef11 = booleanRef7;
        objOk$app_release$default = objTypeAndVerify;
        verification = (Verification) objOk$app_release$default;
        String[] strArr4 = new String[5];
        if (found4.getTapped()) {
            str4 = AndroidScreen.HINT_TAPPED_TO_FOCUS;
        } else {
            str4 = null;
        }
        strArr4[0] = str4;
        if (booleanRef9.element) {
            str5 = AndroidScreen.HINT_FIELD_REPLACED;
        } else {
            str5 = null;
        }
        strArr4[c] = str5;
        if (booleanRef10.element) {
            str6 = AndroidScreen.HINT_FOCUS_UNCONFIRMED;
        } else {
            str6 = null;
        }
        strArr4[2] = str6;
        if (booleanRef8.element) {
            str7 = AndroidScreen.HINT_READBACK_FROZEN;
        } else {
            str7 = null;
        }
        strArr4[3] = str7;
        if (booleanRef11.element) {
            str8 = AndroidScreen.HINT_PASTE_UNAVAILABLE;
        } else {
            str8 = null;
        }
        strArr4[4] = str8;
        strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr4), StringUtils.SPACE, null, null, 0, null, null, 62, null);
        if (strJoinToString$default.length() == 0) {
            strJoinToString$default = null;
        }
        String str16 = strJoinToString$default;
        if (booleanRef11.element) {
            verification = Verification.UNKNOWN;
        }
        AndroidScreen androidScreen5 = this.screen;
        boolean zIsPassword7 = ((AccessibilityNodeInfo) objectRef4.element).isPassword();
        String relocatedTo4 = found4.getRelocatedTo();
        textInput$typeField$2.L$0 = null;
        textInput$typeField$2.L$1 = null;
        textInput$typeField$2.L$2 = null;
        textInput$typeField$2.L$3 = null;
        textInput$typeField$2.L$4 = null;
        textInput$typeField$2.L$5 = null;
        textInput$typeField$2.label = 4;
        objOk$app_release$default = AndroidScreen.ok$app_release$default(androidScreen5, null, relocatedTo4, verification, str16, zIsPassword7, null, null, textInput$typeField$2, 97, null);
        if (objOk$app_release$default == obj2) {
            return obj2;
        }
        return objOk$app_release$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean typeField$writeByInput(TextInput textInput, Ref.ObjectRef<AccessibilityNodeInfo> objectRef, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, String str) {
        Integer numInputText$app_release = textInput.screen.inputText$app_release(objectRef.element, str);
        if (numInputText$app_release == null) {
            booleanRef.element = true;
            return textInput.screen.setText$app_release(objectRef.element, str);
        }
        if (numInputText$app_release.intValue() == 0) {
            return false;
        }
        if (numInputText$app_release.intValue() == 1) {
            return true;
        }
        booleanRef2.element = true;
        return true;
    }

    public final Object clearText$app_release(String str, String str2, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TextInput$clearText$2(this, str, str2, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object clearField$app_release(AndroidScreen.Field.Found found, Continuation<? super ActionResult> continuation) {
        TextInput$clearField$1 textInput$clearField$1;
        Integer num;
        if (continuation instanceof TextInput$clearField$1) {
            textInput$clearField$1 = (TextInput$clearField$1) continuation;
            if ((textInput$clearField$1.label & Integer.MIN_VALUE) != 0) {
                textInput$clearField$1.label -= Integer.MIN_VALUE;
            } else {
                textInput$clearField$1 = new TextInput$clearField$1(this, continuation);
            }
        } else {
            textInput$clearField$1 = new TextInput$clearField$1(this, continuation);
        }
        TextInput$clearField$1 textInput$clearField$2 = textInput$clearField$1;
        Object obj = textInput$clearField$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = textInput$clearField$2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AccessibilityNodeInfo node = found.getNode();
            Integer numInputText$app_release = this.screen.inWebView$app_release(node) ? this.screen.inputText$app_release(node, "") : Boxing.boxInt(this.screen.setText$app_release(node, "") ? 1 : 0);
            if (numInputText$app_release == null) {
                return new ActionResult.Failed(AndroidScreen.PASTE_UNAVAILABLE, AndroidScreen.HINT_PASTE_BLOCKED);
            }
            if (numInputText$app_release.intValue() == 0) {
                return new ActionResult.Failed("action_failed", null, 2, null);
            }
            AndroidScreen androidScreen = this.screen;
            String relocatedTo = found.getRelocatedTo();
            TextInput$clearField$result$1 textInput$clearField$result$1 = new TextInput$clearField$result$1(null);
            textInput$clearField$2.L$0 = numInputText$app_release;
            textInput$clearField$2.label = 1;
            Object objVerified$app_release$default = AndroidScreen.verified$app_release$default(androidScreen, relocatedTo, null, false, textInput$clearField$result$1, textInput$clearField$2, 6, null);
            if (objVerified$app_release$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            Integer num2 = numInputText$app_release;
            obj = objVerified$app_release$default;
            num = num2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            num = (Integer) textInput$clearField$2.L$0;
            ResultKt.throwOnFailure(obj);
        }
        ActionResult actionResult = (ActionResult) obj;
        if (num == null || num.intValue() != 2 || !(actionResult instanceof ActionResult.Ok)) {
            return actionResult;
        }
        ActionResult.Ok ok = (ActionResult.Ok) actionResult;
        return ok.copy((32237 & 1) != 0 ? ok.changed : null, (32237 & 2) != 0 ? ok.appSwitched : null, (32237 & 4) != 0 ? ok.relocated : false, (32237 & 8) != 0 ? ok.relocatedTo : null, (32237 & 16) != 0 ? ok.switchedByTarget : false, (32237 & 32) != 0 ? ok.verification : Verification.UNKNOWN, (32237 & 64) != 0 ? ok.hint : "The clear action did not confirm delivery. Read the field before trying again.", (32237 & 128) != 0 ? ok.secret : false, (32237 & 256) != 0 ? ok.settled : null, (32237 & 512) != 0 ? ok.coveredBy : null, (32237 & 1024) != 0 ? ok.chooser : null, (32237 & 2048) != 0 ? ok.opened : null, (32237 & 4096) != 0 ? ok.inProfile : null, (32237 & 8192) != 0 ? ok.profileUser : null, (32237 & 16384) != 0 ? ok.requestedUser : null);
    }

    public final Object typeAt$app_release(int i, int i2, String str, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TextInput$typeAt$2(this, i, i2, str, null), continuation);
    }

    public final Object typeWithKeys$app_release(AccessibilityNodeInfo accessibilityNodeInfo, AndroidScreen.FieldShape fieldShape, int i, String str, Continuation<? super ActionResult> continuation) {
        CharSequence packageName;
        String string;
        Object objM9749constructorimpl;
        if (this.screen.blockedFocusedEditor$app_release()) {
            return new ActionResult.Failed(AndroidScreen.EDITOR_NOT_VISIBLE, null, 2, null);
        }
        if (imeBounds$app_release() == null && this.screen.focusedEditable$app_release() == null && pointEditorHasFocus$app_release(accessibilityNodeInfo, fieldShape) && (packageName = accessibilityNodeInfo.getPackageName()) != null && (string = packageName.toString()) != null) {
            JobKt.ensureActive(continuation.getContext());
            int iCtrlKey$app_release = ctrlKey$app_release(29);
            if (iCtrlKey$app_release != 0) {
                if (iCtrlKey$app_release == 2) {
                    return new ActionResult.Failed("key_input_unconfirmed", "Select-all may have reached the field. Check it before entering text again.");
                }
                if (this.screen.blockedFocusedEditor$app_release()) {
                    return new ActionResult.Failed(AndroidScreen.EDITOR_NOT_VISIBLE, null, 2, null);
                }
                try {
                    Result.Companion companion = Result.INSTANCE;
                    TextInput textInput = this;
                    objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxInt(this.screen.getShell().injectAsciiText(this.screen.getDisplayId$app_release(), i, string, str)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                Integer numBoxInt = Boxing.boxInt(2);
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = numBoxInt;
                }
                int iIntValue = ((Number) objM9749constructorimpl).intValue();
                if (iIntValue == 0) {
                    return null;
                }
                if (iIntValue == 1) {
                    Object objOk$app_release$default = AndroidScreen.ok$app_release$default(this.screen, null, null, Verification.UNKNOWN, "Sent keyboard events after select-all. Check the field before retrying or submitting.", false, null, null, continuation, 115, null);
                    return objOk$app_release$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOk$app_release$default : (ActionResult) objOk$app_release$default;
                }
                return new ActionResult.Failed("key_input_unconfirmed", "Some keys may have reached the field. Check it before retrying.");
            }
        }
        return null;
    }

    public final boolean pointEditorFocusMismatch$app_release(AccessibilityNodeInfo anchor) {
        Object next;
        AccessibilityNodeInfo accessibilityNodeInfoFindFocus;
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Iterator<T> it = ScreenReader.INSTANCE.contentWindows(this.screen.windows$app_release()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            AccessibilityWindowInfo accessibilityWindowInfo = (AccessibilityWindowInfo) next;
            if (accessibilityWindowInfo.getType() == 1 && accessibilityWindowInfo.isFocused()) {
                break;
            }
        }
        AccessibilityWindowInfo accessibilityWindowInfo2 = (AccessibilityWindowInfo) next;
        if (accessibilityWindowInfo2 == null) {
            return false;
        }
        if (accessibilityWindowInfo2.getId() != anchor.getWindowId()) {
            return true;
        }
        AccessibilityNodeInfo root = accessibilityWindowInfo2.getRoot();
        if (root == null || (accessibilityNodeInfoFindFocus = root.findFocus(1)) == null) {
            return false;
        }
        return !samePointFocus$app_release(anchor, accessibilityNodeInfoFindFocus);
    }

    public final boolean samePointFocus$app_release(AccessibilityNodeInfo target, AccessibilityNodeInfo focus) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(focus, "focus");
        return target.getWindowId() == focus.getWindowId() && (within$app_release(target, focus) || within$app_release(focus, target));
    }

    public final boolean pointEditorHasFocus$app_release(AccessibilityNodeInfo anchor, AndroidScreen.FieldShape original) {
        Pair<Rect, List<AccessibilityWindowInfo>> pairContextPasteScope$app_release;
        List<AccessibilityWindowInfo> second;
        AccessibilityWindowInfo accessibilityWindowInfo;
        AccessibilityNodeInfo accessibilityNodeInfoFindFocus;
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(original, "original");
        if (anchor.isCheckable() || anchor.isScrollable() || (pairContextPasteScope$app_release = contextPasteScope$app_release(anchor, original)) == null || (second = pairContextPasteScope$app_release.getSecond()) == null || (accessibilityWindowInfo = (AccessibilityWindowInfo) CollectionsKt.singleOrNull((List) second)) == null) {
            return false;
        }
        if (!accessibilityWindowInfo.isFocused()) {
            accessibilityWindowInfo = null;
        }
        if (accessibilityWindowInfo == null) {
            return false;
        }
        if (anchor.isFocused()) {
            return true;
        }
        AccessibilityNodeInfo root = accessibilityWindowInfo.getRoot();
        if (root == null || (accessibilityNodeInfoFindFocus = root.findFocus(1)) == null || accessibilityNodeInfoFindFocus.isPassword()) {
            return false;
        }
        return within$app_release(anchor, accessibilityNodeInfoFindFocus) || within$app_release(accessibilityNodeInfoFindFocus, anchor);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0023 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    public final boolean within$app_release(AccessibilityNodeInfo node, AccessibilityNodeInfo possibleAncestor) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(possibleAncestor, "possibleAncestor");
        for (int i = 0; node != null && i <= 8; i++) {
            if (Intrinsics.areEqual(node, possibleAncestor)) {
                if (node != null) {
                    return true;
                }
                return false;
            }
            node = node.getParent();
        }
        node = null;
        if (node != null) {
            return true;
        }
        return false;
    }

    public final Object clearAt$app_release(int i, int i2, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TextInput$clearAt$2(this, i, i2, null), continuation);
    }

    public static /* synthetic */ Object typeUnseen$app_release$default(TextInput textInput, String str, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return textInput.typeUnseen$app_release(str, z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0120  */
    /* JADX WARN: Code duplicated, block: B:43:0x012a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0134  */
    /* JADX WARN: Code duplicated, block: B:47:0x013a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0144  */
    /* JADX WARN: Code duplicated, block: B:51:0x014a  */
    /* JADX WARN: Code duplicated, block: B:53:0x016d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x016e A[PHI: r0
  0x016e: PHI (r0v27 java.lang.Object) = (r0v24 java.lang.Object), (r0v1 java.lang.Object) binds: [B:52:0x016b, B:19:0x005f] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x016f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0187 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x0188  */
    /* JADX WARN: Code duplicated, block: B:61:0x0193  */
    /* JADX WARN: Code duplicated, block: B:63:0x019b  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:74:0x01da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x01de  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object typeUnseen$app_release(String str, boolean z, Continuation<? super ActionResult> continuation) {
        TextInput$typeUnseen$1 textInput$typeUnseen$1;
        List<Integer> listImeBox$app_release;
        String str2;
        boolean z2;
        int i;
        Ref.ObjectRef objectRef;
        boolean z3;
        List<VisibleTextLine> list;
        List<Integer> list2;
        String str3;
        Boolean bool;
        boolean zBooleanValue;
        Integer num;
        Object visibleText;
        boolean z4;
        boolean z5;
        String str4;
        List<VisibleTextLine> list3;
        List<VisibleTextLine> listOutside;
        boolean z6;
        ActionResult actionResultTyped;
        List<Integer> listImeBox$app_release2;
        if (continuation instanceof TextInput$typeUnseen$1) {
            textInput$typeUnseen$1 = (TextInput$typeUnseen$1) continuation;
            if ((textInput$typeUnseen$1.label & Integer.MIN_VALUE) != 0) {
                textInput$typeUnseen$1.label -= Integer.MIN_VALUE;
            } else {
                textInput$typeUnseen$1 = new TextInput$typeUnseen$1(this, continuation);
            }
        } else {
            textInput$typeUnseen$1 = new TextInput$typeUnseen$1(this, continuation);
        }
        TextInput$typeUnseen$1 textInput$typeUnseen$2 = textInput$typeUnseen$1;
        Object visibleText2 = textInput$typeUnseen$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = textInput$typeUnseen$2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(visibleText2);
            if (this.screen.blockedFocusedEditor$app_release()) {
                return new ActionResult.Failed(AndroidScreen.EDITOR_NOT_VISIBLE, null, 2, null);
            }
            listImeBox$app_release = imeBox$app_release();
            AndroidScreen androidScreen = this.screen;
            textInput$typeUnseen$2.L$0 = str;
            textInput$typeUnseen$2.L$1 = listImeBox$app_release;
            textInput$typeUnseen$2.Z$0 = z;
            textInput$typeUnseen$2.label = 1;
            visibleText2 = androidScreen.readVisibleText(textInput$typeUnseen$2);
            if (visibleText2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str;
            z2 = z;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        ResultKt.throwOnFailure(visibleText2);
                        return visibleText2;
                    }
                    if (i2 == 4) {
                        boolean z7 = textInput$typeUnseen$2.Z$1;
                        boolean z8 = textInput$typeUnseen$2.Z$0;
                        list = (List) textInput$typeUnseen$2.L$2;
                        list2 = (List) textInput$typeUnseen$2.L$1;
                        String str5 = (String) textInput$typeUnseen$2.L$0;
                        ResultKt.throwOnFailure(visibleText2);
                        z4 = z8;
                        str4 = str5;
                        z5 = z7;
                        list3 = (List) visibleText2;
                        if (list3 != null) {
                            UnseenField unseenField = UnseenField.INSTANCE;
                            listImeBox$app_release2 = imeBox$app_release();
                            if (listImeBox$app_release2 == null) {
                                listImeBox$app_release2 = list2;
                            }
                            listOutside = unseenField.outside(list3, listImeBox$app_release2);
                        } else {
                            listOutside = null;
                        }
                        UnseenField unseenField2 = UnseenField.INSTANCE;
                        if (list2 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        actionResultTyped = unseenField2.typed(str4, list, listOutside, z5, z6, z4);
                        if (!(actionResultTyped instanceof ActionResult.Ok)) {
                            return actionResultTyped;
                        }
                        AndroidScreen androidScreen2 = this.screen;
                        ActionResult.Ok ok = (ActionResult.Ok) actionResultTyped;
                        Boolean changed = ok.getChanged();
                        Verification verification = ok.getVerification();
                        String hint = ok.getHint();
                        textInput$typeUnseen$2.L$0 = null;
                        textInput$typeUnseen$2.L$1 = null;
                        textInput$typeUnseen$2.L$2 = null;
                        textInput$typeUnseen$2.label = 5;
                        visibleText2 = AndroidScreen.ok$app_release$default(androidScreen2, changed, null, verification, hint, false, null, null, textInput$typeUnseen$2, 114, null);
                        if (visibleText2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(visibleText2);
                    }
                    return (ActionResult) visibleText2;
                }
                z3 = textInput$typeUnseen$2.Z$0;
                objectRef = (Ref.ObjectRef) textInput$typeUnseen$2.L$3;
                list = (List) textInput$typeUnseen$2.L$2;
                list2 = (List) textInput$typeUnseen$2.L$1;
                str3 = (String) textInput$typeUnseen$2.L$0;
                ResultKt.throwOnFailure(visibleText2);
                i = 2;
                bool = (Boolean) visibleText2;
                if (bool != null) {
                    return new ActionResult.Failed(AndroidScreen.EDITOR_NOT_VISIBLE, null, i, null);
                }
                zBooleanValue = bool.booleanValue();
                num = (Integer) objectRef.element;
                if (num == null) {
                    return new ActionResult.Failed(AndroidScreen.PASTE_UNAVAILABLE, AndroidScreen.HINT_PASTE_BLOCKED);
                }
                if (num.intValue() == 0) {
                    return new ActionResult.Failed(AndroidScreen.INPUT_NOT_SENT, "The input shortcut was not delivered; no text was sent by this attempt.");
                }
                if (num.intValue() == i) {
                    AndroidScreen androidScreen3 = this.screen;
                    Boolean boolBoxBoolean = Boxing.boxBoolean(zBooleanValue);
                    Verification verification2 = Verification.UNKNOWN;
                    textInput$typeUnseen$2.L$0 = null;
                    textInput$typeUnseen$2.L$1 = null;
                    textInput$typeUnseen$2.L$2 = null;
                    textInput$typeUnseen$2.L$3 = null;
                    textInput$typeUnseen$2.label = 3;
                    visibleText2 = AndroidScreen.ok$app_release$default(androidScreen3, boolBoxBoolean, null, verification2, "The paste shortcut may have been partially delivered. Check the field before retrying.", false, null, null, textInput$typeUnseen$2, 114, null);
                    if (visibleText2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return visibleText2;
                }
                AndroidScreen androidScreen4 = this.screen;
                textInput$typeUnseen$2.L$0 = str3;
                textInput$typeUnseen$2.L$1 = list2;
                textInput$typeUnseen$2.L$2 = list;
                textInput$typeUnseen$2.L$3 = null;
                textInput$typeUnseen$2.Z$0 = z3;
                textInput$typeUnseen$2.Z$1 = zBooleanValue;
                textInput$typeUnseen$2.label = 4;
                visibleText = androidScreen4.readVisibleText(textInput$typeUnseen$2);
                if (visibleText == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z4 = z3;
                String str6 = str3;
                z5 = zBooleanValue;
                visibleText2 = visibleText;
                str4 = str6;
                list3 = (List) visibleText2;
                if (list3 != null) {
                    UnseenField unseenField3 = UnseenField.INSTANCE;
                    listImeBox$app_release2 = imeBox$app_release();
                    if (listImeBox$app_release2 == null) {
                        listImeBox$app_release2 = list2;
                    }
                    listOutside = unseenField3.outside(list3, listImeBox$app_release2);
                } else {
                    listOutside = null;
                }
                UnseenField unseenField4 = UnseenField.INSTANCE;
                if (list2 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                actionResultTyped = unseenField4.typed(str4, list, listOutside, z5, z6, z4);
                if (!(actionResultTyped instanceof ActionResult.Ok)) {
                    return actionResultTyped;
                }
                AndroidScreen androidScreen5 = this.screen;
                ActionResult.Ok ok2 = (ActionResult.Ok) actionResultTyped;
                Boolean changed2 = ok2.getChanged();
                Verification verification3 = ok2.getVerification();
                String hint2 = ok2.getHint();
                textInput$typeUnseen$2.L$0 = null;
                textInput$typeUnseen$2.L$1 = null;
                textInput$typeUnseen$2.L$2 = null;
                textInput$typeUnseen$2.label = 5;
                visibleText2 = AndroidScreen.ok$app_release$default(androidScreen5, changed2, null, verification3, hint2, false, null, null, textInput$typeUnseen$2, 114, null);
                if (visibleText2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (ActionResult) visibleText2;
            }
            boolean z9 = textInput$typeUnseen$2.Z$0;
            listImeBox$app_release = (List) textInput$typeUnseen$2.L$1;
            String str7 = (String) textInput$typeUnseen$2.L$0;
            ResultKt.throwOnFailure(visibleText2);
            z2 = z9;
            str2 = str7;
        }
        List<Integer> list4 = listImeBox$app_release;
        List<VisibleTextLine> list5 = (List) visibleText2;
        List<VisibleTextLine> listOutside2 = list5 != null ? UnseenField.INSTANCE.outside(list5, list4) : null;
        long jTreeHash$app_release = this.screen.treeHash$app_release();
        int[] iArrFrameSignature$app_release = this.screen.frameSignature$app_release();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        AndroidScreen androidScreen6 = this.screen;
        List<VisibleTextLine> list6 = listOutside2;
        String str8 = str2;
        boolean z10 = z2;
        i = 2;
        TextInput$typeUnseen$changed$1 textInput$typeUnseen$changed$1 = new TextInput$typeUnseen$changed$1(this, objectRef2, str2, jTreeHash$app_release, iArrFrameSignature$app_release, null);
        textInput$typeUnseen$2.L$0 = str8;
        textInput$typeUnseen$2.L$1 = list4;
        textInput$typeUnseen$2.L$2 = list6;
        textInput$typeUnseen$2.L$3 = objectRef2;
        textInput$typeUnseen$2.Z$0 = z10;
        textInput$typeUnseen$2.label = 2;
        visibleText2 = androidScreen6.withEventClock$app_release(textInput$typeUnseen$changed$1, textInput$typeUnseen$2);
        if (visibleText2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        objectRef = objectRef2;
        z3 = z10;
        list = list6;
        list2 = list4;
        str3 = str8;
        bool = (Boolean) visibleText2;
        if (bool != null) {
            return new ActionResult.Failed(AndroidScreen.EDITOR_NOT_VISIBLE, null, i, null);
        }
        zBooleanValue = bool.booleanValue();
        num = (Integer) objectRef.element;
        if (num == null) {
            return new ActionResult.Failed(AndroidScreen.PASTE_UNAVAILABLE, AndroidScreen.HINT_PASTE_BLOCKED);
        }
        if (num.intValue() == 0) {
            return new ActionResult.Failed(AndroidScreen.INPUT_NOT_SENT, "The input shortcut was not delivered; no text was sent by this attempt.");
        }
        if (num.intValue() == i) {
            AndroidScreen androidScreen7 = this.screen;
            Boolean boolBoxBoolean2 = Boxing.boxBoolean(zBooleanValue);
            Verification verification4 = Verification.UNKNOWN;
            textInput$typeUnseen$2.L$0 = null;
            textInput$typeUnseen$2.L$1 = null;
            textInput$typeUnseen$2.L$2 = null;
            textInput$typeUnseen$2.L$3 = null;
            textInput$typeUnseen$2.label = 3;
            visibleText2 = AndroidScreen.ok$app_release$default(androidScreen7, boolBoxBoolean2, null, verification4, "The paste shortcut may have been partially delivered. Check the field before retrying.", false, null, null, textInput$typeUnseen$2, 114, null);
            if (visibleText2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            return visibleText2;
        }
        AndroidScreen androidScreen8 = this.screen;
        textInput$typeUnseen$2.L$0 = str3;
        textInput$typeUnseen$2.L$1 = list2;
        textInput$typeUnseen$2.L$2 = list;
        textInput$typeUnseen$2.L$3 = null;
        textInput$typeUnseen$2.Z$0 = z3;
        textInput$typeUnseen$2.Z$1 = zBooleanValue;
        textInput$typeUnseen$2.label = 4;
        visibleText = androidScreen8.readVisibleText(textInput$typeUnseen$2);
        if (visibleText == coroutine_suspended) {
            return coroutine_suspended;
        }
        z4 = z3;
        String str9 = str3;
        z5 = zBooleanValue;
        visibleText2 = visibleText;
        str4 = str9;
        list3 = (List) visibleText2;
        if (list3 != null) {
            UnseenField unseenField5 = UnseenField.INSTANCE;
            listImeBox$app_release2 = imeBox$app_release();
            if (listImeBox$app_release2 == null) {
                listImeBox$app_release2 = list2;
            }
            listOutside = unseenField5.outside(list3, listImeBox$app_release2);
        } else {
            listOutside = null;
        }
        UnseenField unseenField6 = UnseenField.INSTANCE;
        if (list2 != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        actionResultTyped = unseenField6.typed(str4, list, listOutside, z5, z6, z4);
        if (!(actionResultTyped instanceof ActionResult.Ok)) {
            return actionResultTyped;
        }
        AndroidScreen androidScreen9 = this.screen;
        ActionResult.Ok ok3 = (ActionResult.Ok) actionResultTyped;
        Boolean changed3 = ok3.getChanged();
        Verification verification5 = ok3.getVerification();
        String hint3 = ok3.getHint();
        textInput$typeUnseen$2.L$0 = null;
        textInput$typeUnseen$2.L$1 = null;
        textInput$typeUnseen$2.L$2 = null;
        textInput$typeUnseen$2.label = 5;
        visibleText2 = AndroidScreen.ok$app_release$default(androidScreen9, changed3, null, verification5, hint3, false, null, null, textInput$typeUnseen$2, 114, null);
        if (visibleText2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        return (ActionResult) visibleText2;
    }

    public final Integer pasteUnseen$app_release(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return this.screen.withClipboardText$app_release(text, new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.TextInput$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(TextInput.pasteUnseen$lambda$20(this.f$0));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:48:0x00a3  */
    public static final int pasteUnseen$lambda$20(TextInput textInput) throws InterruptedException {
        int iCtrlKey$app_release;
        AccessibilityNodeInfo accessibilityNodeInfo;
        Object next;
        List<AccessibilityNodeInfo.AccessibilityAction> actionList;
        AccessibilityNodeInfo root;
        AccessibilityNodeInfo accessibilityNodeInfoFindFocus;
        if (textInput.screen.blockedFocusedEditor$app_release() || (iCtrlKey$app_release = textInput.ctrlKey$app_release(29)) == 0) {
            return 0;
        }
        int iCtrlKey$app_release2 = 2;
        if (iCtrlKey$app_release != 2) {
            if (textInput.screen.blockedFocusedEditor$app_release()) {
                return 0;
            }
            Iterator<T> it = ScreenReader.INSTANCE.contentWindows(textInput.screen.windows$app_release()).iterator();
            do {
                accessibilityNodeInfo = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((AccessibilityWindowInfo) next).isFocused());
            AccessibilityWindowInfo accessibilityWindowInfo = (AccessibilityWindowInfo) next;
            if (accessibilityWindowInfo != null && (root = accessibilityWindowInfo.getRoot()) != null && (accessibilityNodeInfoFindFocus = root.findFocus(1)) != null && accessibilityNodeInfoFindFocus.isVisibleToUser() && accessibilityNodeInfoFindFocus.isEnabled() && !accessibilityNodeInfoFindFocus.isPassword()) {
                accessibilityNodeInfo = accessibilityNodeInfoFindFocus;
            }
            if (accessibilityNodeInfo == null || (actionList = accessibilityNodeInfo.getActionList()) == null) {
                iCtrlKey$app_release2 = textInput.ctrlKey$app_release(50);
            } else {
                List<AccessibilityNodeInfo.AccessibilityAction> list = actionList;
                if ((list instanceof Collection) && list.isEmpty()) {
                    iCtrlKey$app_release2 = textInput.ctrlKey$app_release(50);
                } else {
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((AccessibilityNodeInfo.AccessibilityAction) it2.next()).getId() == 32768) {
                            if (accessibilityNodeInfo.performAction(32768)) {
                                iCtrlKey$app_release2 = 1;
                            }
                        }
                    }
                    iCtrlKey$app_release2 = textInput.ctrlKey$app_release(50);
                }
            }
            Thread.sleep(1500L);
        }
        return iCtrlKey$app_release2;
    }

    public final NodeEntry pointHit$app_release(int x, int y) {
        AccessibilityWindowInfo accessibilityWindowInfo;
        Object next;
        if (this.screen.getHandedOver$app_release().invoke().booleanValue()) {
            return null;
        }
        Rect rectImeBounds$app_release = imeBounds$app_release();
        if ((rectImeBounds$app_release != null && rectImeBounds$app_release.contains(x, y)) || (accessibilityWindowInfo = (AccessibilityWindowInfo) CollectionsKt.firstOrNull((List) ScreenReader.INSTANCE.contentWindows(this.screen.windows$app_release()))) == null) {
            return null;
        }
        if (accessibilityWindowInfo.getType() != 1) {
            accessibilityWindowInfo = null;
        }
        if (accessibilityWindowInfo == null) {
            return null;
        }
        List<NodeEntry> entries = ScreenReader.INSTANCE.read(CollectionsKt.listOf(accessibilityWindowInfo), this.screen.getScreenWidth$app_release(), this.screen.getScreenHeight$app_release()).getEntries();
        ArrayList arrayList = new ArrayList();
        for (NodeEntry nodeEntry : entries) {
            Rect rect = new Rect();
            nodeEntry.getNode().getBoundsInScreen(rect);
            Pair pair = rect.contains(x, y) ? TuplesKt.to(nodeEntry, Long.valueOf(((long) rect.width()) * ((long) rect.height()))) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long jLongValue = ((Number) ((Pair) next).getSecond()).longValue();
                do {
                    Object next2 = it.next();
                    long jLongValue2 = ((Number) ((Pair) next2).getSecond()).longValue();
                    if (jLongValue > jLongValue2) {
                        next = next2;
                        jLongValue = jLongValue2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Pair pair2 = (Pair) next;
        if (pair2 != null) {
            return (NodeEntry) pair2.getFirst();
        }
        return null;
    }

    public final AccessibilityNodeInfo contextPasteAnchor$app_release(NodeEntry nodeEntry) {
        Intrinsics.checkNotNullParameter(nodeEntry, "<this>");
        AccessibilityNodeInfo node = nodeEntry.getNode();
        if (contextPasteCandidate$app_release(nodeEntry)) {
            return node;
        }
        return null;
    }

    public final AccessibilityNodeInfo contextPasteAnchor$app_release(String ref, String snapshotId) {
        Pair<AccessibilityNodeInfo, String> pairResolve$app_release;
        AccessibilityNodeInfo first;
        Object next;
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(snapshotId, "snapshotId");
        if (this.screen.getHandedOver$app_release().invoke().booleanValue() || (pairResolve$app_release = this.screen.resolve$app_release(ref, snapshotId)) == null || (first = pairResolve$app_release.getFirst()) == null) {
            return null;
        }
        Iterator<T> it = this.screen.read$app_release().getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((NodeEntry) next).getNode(), first));
        NodeEntry nodeEntry = (NodeEntry) next;
        if (nodeEntry != null && contextPasteCandidate$app_release(nodeEntry)) {
            return first;
        }
        return null;
    }

    public final boolean contextPasteCandidate$app_release(NodeEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        return ContextPastePolicy.INSTANCE.canProbe(entry.getNode().isEnabled(), entry.getNode().isPassword(), entry.getLocator().getInList(), entry.getElement().getRole());
    }

    public final Pair<Rect, List<AccessibilityWindowInfo>> contextPasteScope$app_release(AccessibilityNodeInfo anchor, AndroidScreen.FieldShape original) {
        CharSequence packageName;
        String string;
        CharSequence packageName2;
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(original, "original");
        if (this.screen.getHasDisplay$app_release() && !this.screen.getHandedOver$app_release().invoke().booleanValue() && anchor.refresh() && this.screen.visibleInputTarget$app_release(anchor) && !this.screen.blockedFocusedEditor$app_release() && !anchor.isPassword() && (anchor.getTextSelectionStart() < 0 || anchor.getTextSelectionEnd() < 0 || anchor.getTextSelectionStart() == anchor.getTextSelectionEnd())) {
            AndroidScreen.FieldShape fieldShapeOf = AndroidScreen.FieldShape.INSTANCE.of(anchor);
            Rect rect = fieldShapeOf.getRect();
            Rect rectImeBounds$app_release = imeBounds$app_release();
            int i = 0;
            boolean z = rect.width() == original.getRect().width() && rect.height() == original.getRect().height();
            if (Intrinsics.areEqual(fieldShapeOf.getCls(), original.getCls()) && Intrinsics.areEqual(fieldShapeOf.getRid(), original.getRid()) && ((Intrinsics.areEqual(rect, original.getRect()) || anchor.isFocused() || (rectImeBounds$app_release != null && z)) && ((rectImeBounds$app_release == null || !rectImeBounds$app_release.contains(rect.centerX(), rect.centerY())) && new Rect(0, 0, this.screen.getScreenWidth$app_release(), this.screen.getScreenHeight$app_release()).contains(rect) && (packageName = anchor.getPackageName()) != null && (string = packageName.toString()) != null))) {
                List<AccessibilityWindowInfo> listContentWindows = ScreenReader.INSTANCE.contentWindows(this.screen.windows$app_release());
                Iterator<AccessibilityWindowInfo> it = listContentWindows.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (it.next().getId() == anchor.getWindowId()) {
                        break;
                    }
                    i++;
                }
                if (i < 0) {
                    return null;
                }
                List listTake = CollectionsKt.take(listContentWindows, i + 1);
                List<AccessibilityWindowInfo> list = listTake;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (AccessibilityWindowInfo accessibilityWindowInfo : list) {
                        if (accessibilityWindowInfo.getType() == 1) {
                            AccessibilityNodeInfo root = accessibilityWindowInfo.getRoot();
                            if (!Intrinsics.areEqual((root == null || (packageName2 = root.getPackageName()) == null) ? null : packageName2.toString(), string)) {
                            }
                        }
                        return null;
                    }
                }
                return TuplesKt.to(rect, listTake);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0125  */
    /* JADX WARN: Code duplicated, block: B:49:0x0130  */
    /* JADX WARN: Code duplicated, block: B:58:0x016f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object pasteFromContextMenu$app_release(AccessibilityNodeInfo accessibilityNodeInfo, String str, Continuation<? super ActionResult> continuation) {
        TextInput$pasteFromContextMenu$1 textInput$pasteFromContextMenu$1;
        final AndroidScreen.FieldShape fieldShape;
        String str2;
        final AccessibilityNodeInfo accessibilityNodeInfo2;
        long j;
        String str3;
        List<VisibleTextLine> list;
        int[] iArr;
        List<VisibleTextLine> list2;
        List<VisibleTextLine> listOutside;
        if (continuation instanceof TextInput$pasteFromContextMenu$1) {
            textInput$pasteFromContextMenu$1 = (TextInput$pasteFromContextMenu$1) continuation;
            if ((textInput$pasteFromContextMenu$1.label & Integer.MIN_VALUE) != 0) {
                textInput$pasteFromContextMenu$1.label -= Integer.MIN_VALUE;
            } else {
                textInput$pasteFromContextMenu$1 = new TextInput$pasteFromContextMenu$1(this, continuation);
            }
        } else {
            textInput$pasteFromContextMenu$1 = new TextInput$pasteFromContextMenu$1(this, continuation);
        }
        TextInput$pasteFromContextMenu$1 textInput$pasteFromContextMenu$2 = textInput$pasteFromContextMenu$1;
        Object objOk$app_release$default = textInput$pasteFromContextMenu$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = textInput$pasteFromContextMenu$2.label;
        boolean z = true;
        if (i == 0) {
            ResultKt.throwOnFailure(objOk$app_release$default);
            if (!accessibilityNodeInfo.refresh()) {
                return null;
            }
            AndroidScreen.FieldShape fieldShapeOf = AndroidScreen.FieldShape.INSTANCE.of(accessibilityNodeInfo);
            if (contextPasteScope$app_release(accessibilityNodeInfo, fieldShapeOf) == null) {
                return null;
            }
            AndroidScreen androidScreen = this.screen;
            textInput$pasteFromContextMenu$2.L$0 = accessibilityNodeInfo;
            textInput$pasteFromContextMenu$2.L$1 = str;
            textInput$pasteFromContextMenu$2.L$2 = fieldShapeOf;
            textInput$pasteFromContextMenu$2.label = 1;
            Object visibleText = androidScreen.readVisibleText(textInput$pasteFromContextMenu$2);
            if (visibleText == coroutine_suspended) {
                return coroutine_suspended;
            }
            fieldShape = fieldShapeOf;
            objOk$app_release$default = visibleText;
            str2 = str;
            accessibilityNodeInfo2 = accessibilityNodeInfo;
        } else {
            if (i != 1) {
                if (i == 2) {
                    j = textInput$pasteFromContextMenu$2.J$0;
                    iArr = (int[]) textInput$pasteFromContextMenu$2.L$2;
                    list = (List) textInput$pasteFromContextMenu$2.L$1;
                    str3 = (String) textInput$pasteFromContextMenu$2.L$0;
                    ResultKt.throwOnFailure(objOk$app_release$default);
                    list2 = (List) objOk$app_release$default;
                    if (list2 != null) {
                        listOutside = UnseenField.INSTANCE.outside(list2, imeBox$app_release());
                    } else {
                        listOutside = null;
                    }
                    if (j == this.screen.treeHash$app_release() && Arrays.equals(iArr, this.screen.frameSignature$app_release())) {
                        z = false;
                    }
                    Verification verificationVerify = UnseenField.INSTANCE.verify(str3, list, listOutside, z);
                    AndroidScreen androidScreen2 = this.screen;
                    Boolean boolBoxBoolean = Boxing.boxBoolean(z);
                    textInput$pasteFromContextMenu$2.L$0 = null;
                    textInput$pasteFromContextMenu$2.L$1 = null;
                    textInput$pasteFromContextMenu$2.L$2 = null;
                    textInput$pasteFromContextMenu$2.label = 3;
                    objOk$app_release$default = AndroidScreen.ok$app_release$default(androidScreen2, boolBoxBoolean, null, verificationVerify, "Used and checked the editor's Paste menu.", false, null, null, textInput$pasteFromContextMenu$2, 114, null);
                    if (objOk$app_release$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(objOk$app_release$default);
                        return (ActionResult) objOk$app_release$default;
                    }
                    ResultKt.throwOnFailure(objOk$app_release$default);
                }
                return (ActionResult) objOk$app_release$default;
            }
            AndroidScreen.FieldShape fieldShape2 = (AndroidScreen.FieldShape) textInput$pasteFromContextMenu$2.L$2;
            String str4 = (String) textInput$pasteFromContextMenu$2.L$1;
            accessibilityNodeInfo2 = (AccessibilityNodeInfo) textInput$pasteFromContextMenu$2.L$0;
            ResultKt.throwOnFailure(objOk$app_release$default);
            fieldShape = fieldShape2;
            str2 = str4;
        }
        List<VisibleTextLine> list3 = (List) objOk$app_release$default;
        List<VisibleTextLine> listOutside2 = list3 != null ? UnseenField.INSTANCE.outside(list3, imeBox$app_release()) : null;
        long jTreeHash$app_release = this.screen.treeHash$app_release();
        int[] iArrFrameSignature$app_release = this.screen.frameSignature$app_release();
        String string = Resources.getSystem().getString(R.string.paste);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        final ContextEditMenu contextEditMenu = new ContextEditMenu(string);
        final CoroutineContext context = textInput$pasteFromContextMenu$2.getContext();
        Integer numWithClipboardText$app_release = this.screen.withClipboardText$app_release(str2, new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.TextInput$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(TextInput.pasteFromContextMenu$lambda$39(context, this, accessibilityNodeInfo2, fieldShape, contextEditMenu));
            }
        });
        if (numWithClipboardText$app_release == null) {
            return new ActionResult.Failed(AndroidScreen.PASTE_UNAVAILABLE, AndroidScreen.HINT_PASTE_BLOCKED);
        }
        if (numWithClipboardText$app_release.intValue() == 0) {
            return null;
        }
        if (numWithClipboardText$app_release.intValue() == 1) {
            AndroidScreen androidScreen3 = this.screen;
            textInput$pasteFromContextMenu$2.L$0 = str2;
            textInput$pasteFromContextMenu$2.L$1 = listOutside2;
            textInput$pasteFromContextMenu$2.L$2 = iArrFrameSignature$app_release;
            textInput$pasteFromContextMenu$2.J$0 = jTreeHash$app_release;
            textInput$pasteFromContextMenu$2.label = 2;
            Object visibleText2 = androidScreen3.readVisibleText(textInput$pasteFromContextMenu$2);
            if (visibleText2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = jTreeHash$app_release;
            str3 = str2;
            list = listOutside2;
            objOk$app_release$default = visibleText2;
            iArr = iArrFrameSignature$app_release;
            list2 = (List) objOk$app_release$default;
            if (list2 != null) {
                listOutside = UnseenField.INSTANCE.outside(list2, imeBox$app_release());
            } else {
                listOutside = null;
            }
            if (j == this.screen.treeHash$app_release()) {
                z = false;
            }
            Verification verificationVerify2 = UnseenField.INSTANCE.verify(str3, list, listOutside, z);
            AndroidScreen androidScreen4 = this.screen;
            Boolean boolBoxBoolean2 = Boxing.boxBoolean(z);
            textInput$pasteFromContextMenu$2.L$0 = null;
            textInput$pasteFromContextMenu$2.L$1 = null;
            textInput$pasteFromContextMenu$2.L$2 = null;
            textInput$pasteFromContextMenu$2.label = 3;
            objOk$app_release$default = AndroidScreen.ok$app_release$default(androidScreen4, boolBoxBoolean2, null, verificationVerify2, "Used and checked the editor's Paste menu.", false, null, null, textInput$pasteFromContextMenu$2, 114, null);
            if (objOk$app_release$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (ActionResult) objOk$app_release$default;
        }
        AndroidScreen androidScreen5 = this.screen;
        Verification verification = Verification.UNKNOWN;
        textInput$pasteFromContextMenu$2.L$0 = null;
        textInput$pasteFromContextMenu$2.L$1 = null;
        textInput$pasteFromContextMenu$2.L$2 = null;
        textInput$pasteFromContextMenu$2.label = 4;
        objOk$app_release$default = AndroidScreen.ok$app_release$default(androidScreen5, null, null, verification, "The Paste menu click did not confirm delivery. Check the field before retrying.", false, null, null, textInput$pasteFromContextMenu$2, 115, null);
        if (objOk$app_release$default == coroutine_suspended) {
            return coroutine_suspended;
        }
        return (ActionResult) objOk$app_release$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pasteFromContextMenu$isPaste(ContextEditMenu contextEditMenu, AccessibilityNodeInfo accessibilityNodeInfo) {
        String string;
        String strOwnLabel = ScreenReader.INSTANCE.ownLabel(accessibilityNodeInfo);
        String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
        CharSequence className = accessibilityNodeInfo.getClassName();
        String strSubstringAfterLast$default = null;
        if (className != null && (string = className.toString()) != null) {
            strSubstringAfterLast$default = StringsKt.substringAfterLast$default(string, '.', (String) null, 2, (Object) null);
        }
        return contextEditMenu.isPaste(viewIdResourceName, strSubstringAfterLast$default, strOwnLabel);
    }

    private static final List<NodeEntry> pasteFromContextMenu$controls(TextInput textInput, List<AccessibilityWindowInfo> list) {
        List<NodeEntry> entries = ScreenReader.INSTANCE.read(list, textInput.screen.getScreenWidth$app_release(), textInput.screen.getScreenHeight$app_release()).getEntries();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            NodeEntry nodeEntry = (NodeEntry) obj;
            if (nodeEntry.getNode().isClickable() && nodeEntry.getNode().isEnabled()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private static final List<AccessibilityNodeInfo> pasteFromContextMenu$near(TextInput textInput, Rect rect, List<NodeEntry> list) {
        int iMin = Math.min(textInput.screen.getScreenWidth$app_release(), textInput.screen.getScreenHeight$app_release()) / 5;
        Rect rect2 = new Rect(rect);
        int i = -iMin;
        rect2.inset(i, i);
        Rect rectImeBounds$app_release = textInput.imeBounds$app_release();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            NodeEntry nodeEntry = (NodeEntry) obj;
            int centerX = nodeEntry.getElement().getCenterX();
            int centerY = nodeEntry.getElement().getCenterY();
            if (rect2.contains(centerX, centerY) && (rectImeBounds$app_release == null || !rectImeBounds$app_release.contains(centerX, centerY))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((NodeEntry) it.next()).getNode());
        }
        return arrayList3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int pasteFromContextMenu$lambda$39(CoroutineContext coroutineContext, TextInput textInput, AccessibilityNodeInfo accessibilityNodeInfo, AndroidScreen.FieldShape fieldShape, ContextEditMenu contextEditMenu) throws InterruptedException {
        AccessibilityWindowInfo accessibilityWindowInfo;
        JobKt.ensureActive(coroutineContext);
        Pair<Rect, List<AccessibilityWindowInfo>> pairContextPasteScope$app_release = textInput.contextPasteScope$app_release(accessibilityNodeInfo, fieldShape);
        if (pairContextPasteScope$app_release == null) {
            return 0;
        }
        Rect rectComponent1 = pairContextPasteScope$app_release.component1();
        List<NodeEntry> listPasteFromContextMenu$controls = pasteFromContextMenu$controls(textInput, pairContextPasteScope$app_release.component2());
        List<AccessibilityNodeInfo> listPasteFromContextMenu$near = pasteFromContextMenu$near(textInput, rectComponent1, listPasteFromContextMenu$controls);
        if (!(listPasteFromContextMenu$near instanceof Collection) || !listPasteFromContextMenu$near.isEmpty()) {
            Iterator<T> it = listPasteFromContextMenu$near.iterator();
            while (it.hasNext()) {
                if (pasteFromContextMenu$isPaste(contextEditMenu, (AccessibilityNodeInfo) it.next())) {
                    return 0;
                }
            }
        }
        List<NodeEntry> list = listPasteFromContextMenu$controls;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((NodeEntry) it2.next()).getNode());
        }
        Set set = CollectionsKt.toSet(arrayList);
        long jMax = Math.max(800L, ((long) ViewConfiguration.getLongPressTimeout()) + 200);
        for (int i = 0; i < 2; i++) {
            JobKt.ensureActive(coroutineContext);
            Pair<Rect, List<AccessibilityWindowInfo>> pairContextPasteScope$app_release2 = textInput.contextPasteScope$app_release(accessibilityNodeInfo, fieldShape);
            if (pairContextPasteScope$app_release2 == null) {
                return 0;
            }
            Rect rectComponent2 = pairContextPasteScope$app_release2.component1();
            List<AccessibilityWindowInfo> listComponent2 = pairContextPasteScope$app_release2.component2();
            if (i > 0) {
                if (accessibilityNodeInfo.isFocused() && (accessibilityWindowInfo = (AccessibilityWindowInfo) CollectionsKt.singleOrNull((List) listComponent2)) != null && accessibilityWindowInfo.isFocused()) {
                    List<NodeEntry> listPasteFromContextMenu$controls2 = pasteFromContextMenu$controls(textInput, listComponent2);
                    if (!(listPasteFromContextMenu$controls2 instanceof Collection) || !listPasteFromContextMenu$controls2.isEmpty()) {
                        Iterator<T> it3 = listPasteFromContextMenu$controls2.iterator();
                        while (it3.hasNext()) {
                            if (!set.contains(((NodeEntry) it3.next()).getNode())) {
                            }
                        }
                    }
                }
                return 0;
            }
            GesturePacing.Point point = new GesturePacing.Point(rectComponent2.centerX(), rectComponent2.centerY(), 0L);
            if (!textInput.screen.injectStroke$app_release(CollectionsKt.listOf((Object[]) new GesturePacing.Point[]{point, GesturePacing.Point.copy$default(point, 0.0d, 0.0d, jMax, 3, null)}))) {
                return 0;
            }
            long jUptimeMillis = SystemClock.uptimeMillis() + 3000;
            AccessibilityNodeInfo accessibilityNodeInfo2 = null;
            boolean z = false;
            while (true) {
                JobKt.ensureActive(coroutineContext);
                Pair<Rect, List<AccessibilityWindowInfo>> pairContextPasteScope$app_release3 = textInput.contextPasteScope$app_release(accessibilityNodeInfo, fieldShape);
                if (pairContextPasteScope$app_release3 == null) {
                    return 0;
                }
                Rect rectComponent3 = pairContextPasteScope$app_release3.component1();
                List<NodeEntry> listPasteFromContextMenu$controls3 = pasteFromContextMenu$controls(textInput, pairContextPasteScope$app_release3.component2());
                if (z) {
                    z = true;
                } else {
                    List<NodeEntry> list2 = listPasteFromContextMenu$controls3;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator<T> it4 = list2.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                if (!set.contains(((NodeEntry) it4.next()).getNode())) {
                                    z = true;
                                }
                            }
                        }
                    }
                    z = false;
                }
                AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) contextEditMenu.freshPaste(set, pasteFromContextMenu$near(textInput, rectComponent3, listPasteFromContextMenu$controls3), new TextInput$pasteFromContextMenu$pasted$1$paste$1(contextEditMenu), SequencesKt.toSet(SequencesKt.generateSequence(accessibilityNodeInfo, (Function1<? super AccessibilityNodeInfo, ? extends AccessibilityNodeInfo>) new Function1() { // from class: com.wangzan101.mika.cap.phone.a11y.TextInput$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TextInput.pasteFromContextMenu$lambda$39$lambda$38((AccessibilityNodeInfo) obj);
                    }
                })));
                if (accessibilityNodeInfo3 != null && Intrinsics.areEqual(accessibilityNodeInfo3, accessibilityNodeInfo2)) {
                    if (!accessibilityNodeInfo3.refresh() || !accessibilityNodeInfo3.isVisibleToUser() || !accessibilityNodeInfo3.isEnabled() || !accessibilityNodeInfo3.isClickable() || !pasteFromContextMenu$isPaste(contextEditMenu, accessibilityNodeInfo3) || textInput.screen.getHandedOver$app_release().invoke().booleanValue()) {
                        return 0;
                    }
                    JobKt.ensureActive(coroutineContext);
                    if (!accessibilityNodeInfo3.performAction(16)) {
                        return 2;
                    }
                    Thread.sleep(1500L);
                    return 1;
                }
                Thread.sleep(100L);
                if (SystemClock.uptimeMillis() >= jUptimeMillis) {
                    break;
                }
                accessibilityNodeInfo2 = accessibilityNodeInfo3;
            }
            if (z) {
                return 0;
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AccessibilityNodeInfo pasteFromContextMenu$lambda$39$lambda$38(AccessibilityNodeInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getParent();
    }

    public static /* synthetic */ Object clearUnseen$app_release$default(TextInput textInput, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return textInput.clearUnseen$app_release(z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00db  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object clearUnseen$app_release(boolean z, Continuation<? super ActionResult> continuation) {
        TextInput$clearUnseen$1 textInput$clearUnseen$1;
        int i;
        UnseenField unseenField;
        boolean z2;
        Object objVerified$app_release$default;
        if (continuation instanceof TextInput$clearUnseen$1) {
            textInput$clearUnseen$1 = (TextInput$clearUnseen$1) continuation;
            if ((textInput$clearUnseen$1.label & Integer.MIN_VALUE) != 0) {
                textInput$clearUnseen$1.label -= Integer.MIN_VALUE;
            } else {
                textInput$clearUnseen$1 = new TextInput$clearUnseen$1(this, continuation);
            }
        } else {
            textInput$clearUnseen$1 = new TextInput$clearUnseen$1(this, continuation);
        }
        TextInput$clearUnseen$1 textInput$clearUnseen$2 = textInput$clearUnseen$1;
        Object objOk$app_release$default = textInput$clearUnseen$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = textInput$clearUnseen$2.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(objOk$app_release$default);
            }
            if (i2 == 2) {
                ResultKt.throwOnFailure(objOk$app_release$default);
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = textInput$clearUnseen$2.I$0;
            boolean z3 = textInput$clearUnseen$2.Z$0;
            UnseenField unseenField2 = (UnseenField) textInput$clearUnseen$2.L$0;
            ResultKt.throwOnFailure(objOk$app_release$default);
            unseenField = unseenField2;
            objVerified$app_release$default = objOk$app_release$default;
            i = i3;
            z2 = z3;
            return unseenField.cleared((ActionResult) objVerified$app_release$default, i != 0, z2);
        }
        ResultKt.throwOnFailure(objOk$app_release$default);
        if (this.screen.blockedFocusedEditor$app_release()) {
            return new ActionResult.Failed(AndroidScreen.EDITOR_NOT_VISIBLE, null, 2, null);
        }
        i = imeBox$app_release() != null ? 1 : 0;
        int iCtrlKey$app_release = ctrlKey$app_release(29);
        if (iCtrlKey$app_release == 0) {
            return new ActionResult.Failed(AndroidScreen.INPUT_NOT_SENT, "The select-all key-down was not delivered; delete was not sent.");
        }
        if (iCtrlKey$app_release == 2) {
            AndroidScreen androidScreen = this.screen;
            Verification verification = Verification.UNKNOWN;
            textInput$clearUnseen$2.label = 1;
            objOk$app_release$default = AndroidScreen.ok$app_release$default(androidScreen, null, null, verification, "Select-all may have been partially delivered; delete was not sent. Check the field before retrying.", false, null, null, textInput$clearUnseen$2, 115, null);
            return objOk$app_release$default == coroutine_suspended ? coroutine_suspended : objOk$app_release$default;
        }
        if (this.screen.blockedFocusedEditor$app_release()) {
            return new ActionResult.Failed(AndroidScreen.EDITOR_NOT_VISIBLE, null, 2, null);
        }
        if (!this.screen.getShell().injectKey(this.screen.getDisplayId$app_release(), 67)) {
            AndroidScreen androidScreen2 = this.screen;
            Verification verification2 = Verification.UNKNOWN;
            textInput$clearUnseen$2.label = 2;
            objOk$app_release$default = AndroidScreen.ok$app_release$default(androidScreen2, null, null, verification2, "Delete did not confirm delivery. Check the field before trying to clear it again.", false, null, null, textInput$clearUnseen$2, 115, null);
            return objOk$app_release$default == coroutine_suspended ? coroutine_suspended : objOk$app_release$default;
        }
        unseenField = UnseenField.INSTANCE;
        AndroidScreen androidScreen3 = this.screen;
        TextInput$clearUnseen$2 textInput$clearUnseen$3 = new TextInput$clearUnseen$2(null);
        textInput$clearUnseen$2.L$0 = unseenField;
        z2 = z;
        textInput$clearUnseen$2.Z$0 = z2;
        textInput$clearUnseen$2.I$0 = i;
        textInput$clearUnseen$2.label = 3;
        objVerified$app_release$default = AndroidScreen.verified$app_release$default(androidScreen3, null, null, false, textInput$clearUnseen$3, textInput$clearUnseen$2, 7, null);
        if (objVerified$app_release$default == coroutine_suspended) {
            return coroutine_suspended;
        }
        return unseenField.cleared((ActionResult) objVerified$app_release$default, i != 0, z2);
    }

    public final int ctrlKey$app_release(int keyCode) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            TextInput textInput = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(this.screen.getShell().injectCtrlKey(this.screen.getDisplayId$app_release(), keyCode)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = 2;
        }
        return ((Number) objM9749constructorimpl).intValue();
    }

    public final boolean keyboardUp() {
        return this.screen.getHasDisplay$app_release() && imeBox$app_release() != null;
    }

    public final List<Integer> imeBox$app_release() {
        Rect rectImeBounds$app_release = imeBounds$app_release();
        if (rectImeBounds$app_release == null) {
            return null;
        }
        return CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(ScreenPortKt.normalize(rectImeBounds$app_release.left, this.screen.getScreenWidth$app_release())), Integer.valueOf(ScreenPortKt.normalize(rectImeBounds$app_release.top, this.screen.getScreenHeight$app_release())), Integer.valueOf(ScreenPortKt.normalize(rectImeBounds$app_release.right, this.screen.getScreenWidth$app_release())), Integer.valueOf(ScreenPortKt.normalize(rectImeBounds$app_release.bottom, this.screen.getScreenHeight$app_release()))});
    }

    public final Rect imeBounds$app_release() {
        Object next;
        Iterator<T> it = this.screen.windows$app_release().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((AccessibilityWindowInfo) next).getType() != 2);
        AccessibilityWindowInfo accessibilityWindowInfo = (AccessibilityWindowInfo) next;
        if (accessibilityWindowInfo == null) {
            return null;
        }
        Rect rect = new Rect();
        accessibilityWindowInfo.getBoundsInScreen(rect);
        if (rect.isEmpty()) {
            return null;
        }
        return rect;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean typeField$lambda$4(String str, TextInput textInput, Set set, Ref.BooleanRef booleanRef) throws IOException {
        String str2 = str;
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        for (int i = 0; i < str2.length(); i++) {
            char cCharAt = str2.charAt(i);
            if (!CharsKt.isWhitespace(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        Set<String> setMinus = SetsKt.minus(CollectionsKt.toSet(textInput.screen.read$app_release().getTexts()), (Iterable) set);
        if (!(setMinus instanceof Collection) || !setMinus.isEmpty()) {
            for (String str3 : setMinus) {
                StringBuilder sb2 = new StringBuilder();
                for (int i2 = 0; i2 < str3.length(); i2++) {
                    char cCharAt2 = str3.charAt(i2);
                    if (!CharsKt.isWhitespace(cCharAt2)) {
                        sb2.append(cCharAt2);
                    }
                }
                if (StringsKt.contains$default((CharSequence) sb2.toString(), (CharSequence) string, false, 2, (Object) null)) {
                    z = true;
                    break;
                }
            }
        }
        booleanRef.element = z;
        return z;
    }
}
