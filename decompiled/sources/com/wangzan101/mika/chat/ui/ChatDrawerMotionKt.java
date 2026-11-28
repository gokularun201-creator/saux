package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.DrawerValue;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: ChatDrawerMotion.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010\u0007\u001ai\u0010\b\u001a\u00020\t2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0002\b\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0002\b\fH\u0001¢\u0006\u0002\u0010\u0015\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"CHAT_DRAWER_OPEN_FRACTION", "", "MIN_FLING_FRACTION", "rememberChatDrawerState", "Lcom/wangzan101/mika/chat/ui/ChatDrawerState;", "initial", "Landroidx/compose/material3/DrawerValue;", "(Landroidx/compose/material3/DrawerValue;Landroidx/compose/runtime/Composer;II)Lcom/wangzan101/mika/chat/ui/ChatDrawerState;", "ChatNavigationDrawer", "", "drawerContent", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "modifier", "Landroidx/compose/ui/Modifier;", "drawerState", "gesturesEnabled", "", "contentOffset", "onDismiss", "content", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lcom/wangzan101/mika/chat/ui/ChatDrawerState;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatDrawerMotionKt {
    public static final float CHAT_DRAWER_OPEN_FRACTION = 0.4f;
    private static final float MIN_FLING_FRACTION = 0.15f;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatNavigationDrawer$lambda$20(Function2 function2, Modifier modifier, ChatDrawerState chatDrawerState, boolean z, Function0 function0, Function0 function1, Function2 function3, int i, int i2, Composer composer, int i3) {
        ChatNavigationDrawer(function2, modifier, chatDrawerState, z, function0, function1, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final ChatDrawerState rememberChatDrawerState(DrawerValue drawerValue, Composer composer, int i, int i2) {
        composer.startReplaceGroup(-262275359);
        if ((i2 & 1) != 0) {
            drawerValue = DrawerValue.Closed;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-262275359, i, -1, "com.wangzan101.mika.chat.ui.rememberChatDrawerState (ChatDrawerMotion.kt:123)");
        }
        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localDensity);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final Density density = (Density) objConsume;
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new ChatDrawerState(drawerValue, density);
            composer.updateRememberedValue(objRememberedValue);
        }
        final ChatDrawerState chatDrawerState = (ChatDrawerState) objRememberedValue;
        composer.endReplaceGroup();
        composer.startReplaceGroup(-1633490746);
        boolean zChanged = composer.changed(density);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatDrawerMotionKt.rememberChatDrawerState$lambda$2$lambda$1(chatDrawerState, density);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        EffectsKt.SideEffect((Function0) objRememberedValue2, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return chatDrawerState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberChatDrawerState$lambda$2$lambda$1(ChatDrawerState chatDrawerState, Density density) {
        chatDrawerState.setDensity(density);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:105:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:106:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:109:0x0209  */
    /* JADX WARN: Code duplicated, block: B:111:0x0217  */
    /* JADX WARN: Code duplicated, block: B:114:0x0248  */
    /* JADX WARN: Code duplicated, block: B:115:0x024a  */
    /* JADX WARN: Code duplicated, block: B:118:0x0251  */
    /* JADX WARN: Code duplicated, block: B:120:0x0259  */
    /* JADX WARN: Code duplicated, block: B:123:0x0274  */
    /* JADX WARN: Code duplicated, block: B:124:0x0276  */
    /* JADX WARN: Code duplicated, block: B:127:0x027d  */
    /* JADX WARN: Code duplicated, block: B:129:0x0285  */
    /* JADX WARN: Code duplicated, block: B:132:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:133:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:136:0x02af  */
    /* JADX WARN: Code duplicated, block: B:137:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:140:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:142:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:145:0x030f  */
    /* JADX WARN: Code duplicated, block: B:148:0x031b  */
    /* JADX WARN: Code duplicated, block: B:149:0x031f  */
    /* JADX WARN: Code duplicated, block: B:152:0x0344  */
    /* JADX WARN: Code duplicated, block: B:154:0x0352  */
    /* JADX WARN: Code duplicated, block: B:157:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:159:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:160:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:163:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:167:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:170:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:173:0x0418  */
    /* JADX WARN: Code duplicated, block: B:174:0x041a  */
    /* JADX WARN: Code duplicated, block: B:177:0x0421  */
    /* JADX WARN: Code duplicated, block: B:179:0x0429  */
    /* JADX WARN: Code duplicated, block: B:182:0x0453  */
    /* JADX WARN: Code duplicated, block: B:184:0x045b  */
    /* JADX WARN: Code duplicated, block: B:186:0x0473  */
    /* JADX WARN: Code duplicated, block: B:189:0x048d  */
    /* JADX WARN: Code duplicated, block: B:193:0x0498  */
    /* JADX WARN: Code duplicated, block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    /* JADX WARN: Code duplicated, block: B:27:0x0068  */
    /* JADX WARN: Code duplicated, block: B:29:0x006c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072  */
    /* JADX WARN: Code duplicated, block: B:32:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x007c  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0083  */
    /* JADX WARN: Code duplicated, block: B:41:0x008b  */
    /* JADX WARN: Code duplicated, block: B:42:0x008e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0098  */
    /* JADX WARN: Code duplicated, block: B:48:0x009b  */
    /* JADX WARN: Code duplicated, block: B:50:0x009f  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:89:0x012b  */
    /* JADX WARN: Code duplicated, block: B:90:0x012e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0150  */
    /* JADX WARN: Code duplicated, block: B:94:0x0152  */
    /* JADX WARN: Code duplicated, block: B:97:0x0159  */
    /* JADX WARN: Code duplicated, block: B:99:0x0161  */
    public static final void ChatNavigationDrawer(final Function2<? super Composer, ? super Integer, Unit> drawerContent, Modifier modifier, final ChatDrawerState drawerState, final boolean z, final Function0<Float> contentOffset, final Function0<Unit> onDismiss, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Modifier.Companion companion;
        final String strStringResource;
        final String strStringResource2;
        Object objConsume;
        boolean z2;
        int i9;
        boolean z3;
        ChatDrawerMotionKt$ChatNavigationDrawer$1$1 chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        boolean z4;
        Object objRememberedValue;
        boolean z5;
        Object objRememberedValue2;
        boolean z6;
        int i10;
        boolean z7;
        boolean z8;
        Object objRememberedValue3;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Composer composerM3335constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        boolean z9;
        Object objRememberedValue4;
        Object objRememberedValue5;
        boolean z10;
        Object objRememberedValue6;
        boolean zChanged;
        Object objRememberedValue7;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(drawerContent, "drawerContent");
        Intrinsics.checkNotNullParameter(drawerState, "drawerState");
        Intrinsics.checkNotNullParameter(contentOffset, "contentOffset");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1375707876);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(drawerContent) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i11 = i2 & 2;
        if (i11 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i2 & 4) != 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                if (composerStartRestartGroup.changed(drawerState)) {
                    i4 = 256;
                } else {
                    i4 = 128;
                }
                i3 |= i4;
            }
            if ((i2 & 8) != 0) {
                if ((i & 3072) == 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i2 & 16) != 0) {
                    i3 |= CpioConstants.C_ISBLK;
                } else if ((i & CpioConstants.C_ISBLK) == 0) {
                    if (composerStartRestartGroup.changedInstance(contentOffset)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i3 |= i6;
                }
                if ((i2 & 32) != 0) {
                    i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changedInstance(onDismiss)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((i2 & 64) != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(content)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i3 |= i8;
                }
                if ((599187 & i3) == 599186 || !composerStartRestartGroup.getSkipping()) {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1375707876, i3, -1, "com.wangzan101.mika.chat.ui.ChatNavigationDrawer (ChatDrawerMotion.kt:140)");
                    }
                    strStringResource = StringResources_androidKt.stringResource(R.string.chat_menu, composerStartRestartGroup, 0);
                    strStringResource2 = StringResources_androidKt.stringResource(R.string.collapse, composerStartRestartGroup, 0);
                    ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    objConsume = composerStartRestartGroup.consume(localLayoutDirection);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (objConsume == LayoutDirection.Rtl) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                    DraggableState touch = drawerState.getTouch();
                    Orientation orientation = Orientation.Horizontal;
                    boolean zIsAnimationRunning = drawerState.getDrag().isAnimationRunning();
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    i9 = i3 & 896;
                    if (i9 == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z3 || chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue = new ChatDrawerMotionKt$ChatNavigationDrawer$1$1(drawerState, null);
                        composerStartRestartGroup.updateRememberedValue(chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifier3 = companion;
                    Modifier modifierDraggable = DraggableKt.draggable(modifierFillMaxSize$default, touch, orientation, (188 & 4) != 0 ? true : z, (188 & 8) != 0 ? null : null, (188 & 16) != 0 ? false : zIsAnimationRunning, (188 & 32) != 0 ? DraggableKt.NoOpOnDragStarted : null, (188 & 64) != 0 ? DraggableKt.NoOpOnDragStopped : (Function3) chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue, (188 & 128) != 0 ? false : z2);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierDraggable);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    if (i9 == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z4 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$5$lambda$4(drawerState, (IntSize) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierOnSizeChanged = OnRemeasuredModifierKt.onSizeChanged(companion2, (Function1) objRememberedValue);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    if (i9 == 256) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (z5 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$7$lambda$6(drawerState, (Density) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierOffset = OffsetKt.offset(modifierOnSizeChanged, (Function1) objRememberedValue2);
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    boolean zChanged2 = composerStartRestartGroup.changed(strStringResource);
                    if (i9 == 256) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean z11 = zChanged2 | z6;
                    i10 = 458752 & i3;
                    if (i10 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z11 | z7;
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (z8 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$10$lambda$9(strStringResource, drawerState, onDismiss, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierOffset, false, (Function1) objRememberedValue3, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics$default);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    drawerContent.invoke(composerStartRestartGroup, Integer.valueOf(i3 & 14));
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    content.invoke(composerStartRestartGroup, Integer.valueOf((i3 >> 18) & 14));
                    composerStartRestartGroup.startReplaceGroup(116058892);
                    if (drawerState.isOpen()) {
                        Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        if ((i3 & 57344) == 16384) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (z9 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$13$lambda$12(contentOffset, (Density) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        Modifier modifierOffset2 = OffsetKt.offset(modifierFillMaxSize$default2, (Function1) objRememberedValue4);
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue5;
                        composerStartRestartGroup.endReplaceGroup();
                        Role roleM5590boximpl = Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c());
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        if (i10 == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (z10 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$16$lambda$15(onDismiss);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        Modifier modifierM268clickableO2vRcR0 = ClickableKt.m268clickableO2vRcR0(modifierOffset2, mutableInteractionSource, null, z, strStringResource2, roleM5590boximpl, (Function0) objRememberedValue6);
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        zChanged = composerStartRestartGroup.changed(strStringResource2);
                        objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                        if (zChanged || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$18$lambda$17(strStringResource2, (SemanticsPropertyReceiver) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        BoxKt.Box(SemanticsModifierKt.semantics$default(modifierM268clickableO2vRcR0, false, (Function1) objRememberedValue7, 1, null), composerStartRestartGroup, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier3;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier4 = modifier2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$20(drawerContent, modifier4, drawerState, z, contentOffset, onDismiss, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            if ((i2 & 16) != 0) {
                i3 |= CpioConstants.C_ISBLK;
            } else if ((i & CpioConstants.C_ISBLK) == 0) {
                if (composerStartRestartGroup.changedInstance(contentOffset)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i3 |= i6;
            }
            if ((i2 & 32) != 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changedInstance(onDismiss)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            if ((i2 & 64) != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(content)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i3 |= i8;
            }
            if ((599187 & i3) == 599186) {
                if (i11 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1375707876, i3, -1, "com.wangzan101.mika.chat.ui.ChatNavigationDrawer (ChatDrawerMotion.kt:140)");
                }
                strStringResource = StringResources_androidKt.stringResource(R.string.chat_menu, composerStartRestartGroup, 0);
                strStringResource2 = StringResources_androidKt.stringResource(R.string.collapse, composerStartRestartGroup, 0);
                ProvidableCompositionLocal<LayoutDirection> localLayoutDirection2 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                objConsume = composerStartRestartGroup.consume(localLayoutDirection2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (objConsume == LayoutDirection.Rtl) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Modifier modifierFillMaxSize$default3 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                DraggableState touch2 = drawerState.getTouch();
                Orientation orientation2 = Orientation.Horizontal;
                boolean zIsAnimationRunning2 = drawerState.getDrag().isAnimationRunning();
                composerStartRestartGroup.startReplaceGroup(5004770);
                i9 = i3 & 896;
                if (i9 == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (z3) {
                    chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue = new ChatDrawerMotionKt$ChatNavigationDrawer$1$1(drawerState, null);
                    composerStartRestartGroup.updateRememberedValue(chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue);
                } else {
                    chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue = new ChatDrawerMotionKt$ChatNavigationDrawer$1$1(drawerState, null);
                    composerStartRestartGroup.updateRememberedValue(chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifier5 = companion;
                Modifier modifierDraggable2 = DraggableKt.draggable(modifierFillMaxSize$default3, touch2, orientation2, (188 & 4) != 0 ? true : z, (188 & 8) != 0 ? null : null, (188 & 16) != 0 ? false : zIsAnimationRunning2, (188 & 32) != 0 ? DraggableKt.NoOpOnDragStarted : null, (188 & 64) != 0 ? DraggableKt.NoOpOnDragStopped : (Function3) chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue, (188 & 128) != 0 ? false : z2);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierDraggable2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                Modifier.Companion companion3 = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(5004770);
                if (i9 == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z4) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$5$lambda$4(drawerState, (IntSize) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$5$lambda$4(drawerState, (IntSize) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierOnSizeChanged2 = OnRemeasuredModifierKt.onSizeChanged(companion3, (Function1) objRememberedValue);
                composerStartRestartGroup.startReplaceGroup(5004770);
                if (i9 == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (z5) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$7$lambda$6(drawerState, (Density) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$7$lambda$6(drawerState, (Density) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierOffset3 = OffsetKt.offset(modifierOnSizeChanged2, (Function1) objRememberedValue2);
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                boolean zChanged3 = composerStartRestartGroup.changed(strStringResource);
                if (i9 == 256) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z12 = zChanged3 | z6;
                i10 = 458752 & i3;
                if (i10 == 131072) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z12 | z7;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z8) {
                    objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$10$lambda$9(strStringResource, drawerState, onDismiss, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$10$lambda$9(strStringResource, drawerState, onDismiss, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierSemantics$default2 = SemanticsModifierKt.semantics$default(modifierOffset3, false, (Function1) objRememberedValue3, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics$default2);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                drawerContent.invoke(composerStartRestartGroup, Integer.valueOf(i3 & 14));
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                content.invoke(composerStartRestartGroup, Integer.valueOf((i3 >> 18) & 14));
                composerStartRestartGroup.startReplaceGroup(116058892);
                if (drawerState.isOpen()) {
                    Modifier modifierFillMaxSize$default4 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    if ((i3 & 57344) == 16384) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (z9) {
                        objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$13$lambda$12(contentOffset, (Density) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$13$lambda$12(contentOffset, (Density) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierOffset4 = OffsetKt.offset(modifierFillMaxSize$default4, (Function1) objRememberedValue4);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue5;
                    composerStartRestartGroup.endReplaceGroup();
                    Role roleM5590boximpl2 = Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c());
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    if (i10 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (z10) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$16$lambda$15(onDismiss);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    } else {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$16$lambda$15(onDismiss);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierM268clickableO2vRcR1 = ClickableKt.m268clickableO2vRcR0(modifierOffset4, mutableInteractionSource2, null, z, strStringResource2, roleM5590boximpl2, (Function0) objRememberedValue6);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(strStringResource2);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$18$lambda$17(strStringResource2, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    } else {
                        objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$18$lambda$17(strStringResource2, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    BoxKt.Box(SemanticsModifierKt.semantics$default(modifierM268clickableO2vRcR1, false, (Function1) objRememberedValue7, 1, null), composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier5;
            } else {
                if (i11 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1375707876, i3, -1, "com.wangzan101.mika.chat.ui.ChatNavigationDrawer (ChatDrawerMotion.kt:140)");
                }
                strStringResource = StringResources_androidKt.stringResource(R.string.chat_menu, composerStartRestartGroup, 0);
                strStringResource2 = StringResources_androidKt.stringResource(R.string.collapse, composerStartRestartGroup, 0);
                ProvidableCompositionLocal<LayoutDirection> localLayoutDirection3 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                objConsume = composerStartRestartGroup.consume(localLayoutDirection3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (objConsume == LayoutDirection.Rtl) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Modifier modifierFillMaxSize$default5 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                DraggableState touch3 = drawerState.getTouch();
                Orientation orientation3 = Orientation.Horizontal;
                boolean zIsAnimationRunning3 = drawerState.getDrag().isAnimationRunning();
                composerStartRestartGroup.startReplaceGroup(5004770);
                i9 = i3 & 896;
                if (i9 == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (z3) {
                    chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue = new ChatDrawerMotionKt$ChatNavigationDrawer$1$1(drawerState, null);
                    composerStartRestartGroup.updateRememberedValue(chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue);
                } else {
                    chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue = new ChatDrawerMotionKt$ChatNavigationDrawer$1$1(drawerState, null);
                    composerStartRestartGroup.updateRememberedValue(chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifier6 = companion;
                Modifier modifierDraggable3 = DraggableKt.draggable(modifierFillMaxSize$default5, touch3, orientation3, (188 & 4) != 0 ? true : z, (188 & 8) != 0 ? null : null, (188 & 16) != 0 ? false : zIsAnimationRunning3, (188 & 32) != 0 ? DraggableKt.NoOpOnDragStarted : null, (188 & 64) != 0 ? DraggableKt.NoOpOnDragStopped : (Function3) chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue, (188 & 128) != 0 ? false : z2);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierDraggable3);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                Modifier.Companion companion4 = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(5004770);
                if (i9 == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z4) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$5$lambda$4(drawerState, (IntSize) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$5$lambda$4(drawerState, (IntSize) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierOnSizeChanged3 = OnRemeasuredModifierKt.onSizeChanged(companion4, (Function1) objRememberedValue);
                composerStartRestartGroup.startReplaceGroup(5004770);
                if (i9 == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (z5) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$7$lambda$6(drawerState, (Density) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$7$lambda$6(drawerState, (Density) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierOffset5 = OffsetKt.offset(modifierOnSizeChanged3, (Function1) objRememberedValue2);
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                boolean zChanged4 = composerStartRestartGroup.changed(strStringResource);
                if (i9 == 256) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z13 = zChanged4 | z6;
                i10 = 458752 & i3;
                if (i10 == 131072) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z13 | z7;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z8) {
                    objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$10$lambda$9(strStringResource, drawerState, onDismiss, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$10$lambda$9(strStringResource, drawerState, onDismiss, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierSemantics$default3 = SemanticsModifierKt.semantics$default(modifierOffset5, false, (Function1) objRememberedValue3, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics$default3);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                drawerContent.invoke(composerStartRestartGroup, Integer.valueOf(i3 & 14));
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                content.invoke(composerStartRestartGroup, Integer.valueOf((i3 >> 18) & 14));
                composerStartRestartGroup.startReplaceGroup(116058892);
                if (drawerState.isOpen()) {
                    Modifier modifierFillMaxSize$default6 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    if ((i3 & 57344) == 16384) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (z9) {
                        objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$13$lambda$12(contentOffset, (Density) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$13$lambda$12(contentOffset, (Density) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierOffset6 = OffsetKt.offset(modifierFillMaxSize$default6, (Function1) objRememberedValue4);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    MutableInteractionSource mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue5;
                    composerStartRestartGroup.endReplaceGroup();
                    Role roleM5590boximpl3 = Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c());
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    if (i10 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (z10) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$16$lambda$15(onDismiss);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    } else {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$16$lambda$15(onDismiss);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierM268clickableO2vRcR2 = ClickableKt.m268clickableO2vRcR0(modifierOffset6, mutableInteractionSource3, null, z, strStringResource2, roleM5590boximpl3, (Function0) objRememberedValue6);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(strStringResource2);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$18$lambda$17(strStringResource2, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    } else {
                        objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$18$lambda$17(strStringResource2, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    BoxKt.Box(SemanticsModifierKt.semantics$default(modifierM268clickableO2vRcR2, false, (Function1) objRememberedValue7, 1, null), composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier6;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Modifier modifier7 = modifier2;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$20(drawerContent, modifier7, drawerState, z, contentOffset, onDismiss, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            if (composerStartRestartGroup.changed(drawerState)) {
                i4 = 256;
            } else {
                i4 = 128;
            }
            i3 |= i4;
        }
        if ((i2 & 8) != 0) {
            if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i2 & 16) != 0) {
                i3 |= CpioConstants.C_ISBLK;
            } else if ((i & CpioConstants.C_ISBLK) == 0) {
                if (composerStartRestartGroup.changedInstance(contentOffset)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i3 |= i6;
            }
            if ((i2 & 32) != 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changedInstance(onDismiss)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            if ((i2 & 64) != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(content)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i3 |= i8;
            }
            if ((599187 & i3) == 599186) {
                if (i11 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1375707876, i3, -1, "com.wangzan101.mika.chat.ui.ChatNavigationDrawer (ChatDrawerMotion.kt:140)");
                }
                strStringResource = StringResources_androidKt.stringResource(R.string.chat_menu, composerStartRestartGroup, 0);
                strStringResource2 = StringResources_androidKt.stringResource(R.string.collapse, composerStartRestartGroup, 0);
                ProvidableCompositionLocal<LayoutDirection> localLayoutDirection4 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                objConsume = composerStartRestartGroup.consume(localLayoutDirection4);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (objConsume == LayoutDirection.Rtl) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Modifier modifierFillMaxSize$default7 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                DraggableState touch4 = drawerState.getTouch();
                Orientation orientation4 = Orientation.Horizontal;
                boolean zIsAnimationRunning4 = drawerState.getDrag().isAnimationRunning();
                composerStartRestartGroup.startReplaceGroup(5004770);
                i9 = i3 & 896;
                if (i9 == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (z3) {
                    chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue = new ChatDrawerMotionKt$ChatNavigationDrawer$1$1(drawerState, null);
                    composerStartRestartGroup.updateRememberedValue(chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue);
                } else {
                    chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue = new ChatDrawerMotionKt$ChatNavigationDrawer$1$1(drawerState, null);
                    composerStartRestartGroup.updateRememberedValue(chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifier8 = companion;
                Modifier modifierDraggable4 = DraggableKt.draggable(modifierFillMaxSize$default7, touch4, orientation4, (188 & 4) != 0 ? true : z, (188 & 8) != 0 ? null : null, (188 & 16) != 0 ? false : zIsAnimationRunning4, (188 & 32) != 0 ? DraggableKt.NoOpOnDragStarted : null, (188 & 64) != 0 ? DraggableKt.NoOpOnDragStopped : (Function3) chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue, (188 & 128) != 0 ? false : z2);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierDraggable4);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                Modifier.Companion companion5 = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(5004770);
                if (i9 == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z4) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$5$lambda$4(drawerState, (IntSize) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$5$lambda$4(drawerState, (IntSize) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierOnSizeChanged4 = OnRemeasuredModifierKt.onSizeChanged(companion5, (Function1) objRememberedValue);
                composerStartRestartGroup.startReplaceGroup(5004770);
                if (i9 == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (z5) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$7$lambda$6(drawerState, (Density) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$7$lambda$6(drawerState, (Density) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierOffset7 = OffsetKt.offset(modifierOnSizeChanged4, (Function1) objRememberedValue2);
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                boolean zChanged5 = composerStartRestartGroup.changed(strStringResource);
                if (i9 == 256) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z14 = zChanged5 | z6;
                i10 = 458752 & i3;
                if (i10 == 131072) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z14 | z7;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z8) {
                    objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$10$lambda$9(strStringResource, drawerState, onDismiss, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$10$lambda$9(strStringResource, drawerState, onDismiss, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierSemantics$default4 = SemanticsModifierKt.semantics$default(modifierOffset7, false, (Function1) objRememberedValue3, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy8 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics$default4);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                drawerContent.invoke(composerStartRestartGroup, Integer.valueOf(i3 & 14));
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                content.invoke(composerStartRestartGroup, Integer.valueOf((i3 >> 18) & 14));
                composerStartRestartGroup.startReplaceGroup(116058892);
                if (drawerState.isOpen()) {
                    Modifier modifierFillMaxSize$default8 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    if ((i3 & 57344) == 16384) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (z9) {
                        objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$13$lambda$12(contentOffset, (Density) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$13$lambda$12(contentOffset, (Density) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierOffset8 = OffsetKt.offset(modifierFillMaxSize$default8, (Function1) objRememberedValue4);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    MutableInteractionSource mutableInteractionSource4 = (MutableInteractionSource) objRememberedValue5;
                    composerStartRestartGroup.endReplaceGroup();
                    Role roleM5590boximpl4 = Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c());
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    if (i10 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (z10) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$16$lambda$15(onDismiss);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    } else {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$16$lambda$15(onDismiss);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierM268clickableO2vRcR3 = ClickableKt.m268clickableO2vRcR0(modifierOffset8, mutableInteractionSource4, null, z, strStringResource2, roleM5590boximpl4, (Function0) objRememberedValue6);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(strStringResource2);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$18$lambda$17(strStringResource2, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    } else {
                        objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$18$lambda$17(strStringResource2, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    BoxKt.Box(SemanticsModifierKt.semantics$default(modifierM268clickableO2vRcR3, false, (Function1) objRememberedValue7, 1, null), composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier8;
            } else {
                if (i11 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1375707876, i3, -1, "com.wangzan101.mika.chat.ui.ChatNavigationDrawer (ChatDrawerMotion.kt:140)");
                }
                strStringResource = StringResources_androidKt.stringResource(R.string.chat_menu, composerStartRestartGroup, 0);
                strStringResource2 = StringResources_androidKt.stringResource(R.string.collapse, composerStartRestartGroup, 0);
                ProvidableCompositionLocal<LayoutDirection> localLayoutDirection5 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                objConsume = composerStartRestartGroup.consume(localLayoutDirection5);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (objConsume == LayoutDirection.Rtl) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Modifier modifierFillMaxSize$default9 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                DraggableState touch5 = drawerState.getTouch();
                Orientation orientation5 = Orientation.Horizontal;
                boolean zIsAnimationRunning5 = drawerState.getDrag().isAnimationRunning();
                composerStartRestartGroup.startReplaceGroup(5004770);
                i9 = i3 & 896;
                if (i9 == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (z3) {
                    chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue = new ChatDrawerMotionKt$ChatNavigationDrawer$1$1(drawerState, null);
                    composerStartRestartGroup.updateRememberedValue(chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue);
                } else {
                    chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue = new ChatDrawerMotionKt$ChatNavigationDrawer$1$1(drawerState, null);
                    composerStartRestartGroup.updateRememberedValue(chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifier9 = companion;
                Modifier modifierDraggable5 = DraggableKt.draggable(modifierFillMaxSize$default9, touch5, orientation5, (188 & 4) != 0 ? true : z, (188 & 8) != 0 ? null : null, (188 & 16) != 0 ? false : zIsAnimationRunning5, (188 & 32) != 0 ? DraggableKt.NoOpOnDragStarted : null, (188 & 64) != 0 ? DraggableKt.NoOpOnDragStopped : (Function3) chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue, (188 & 128) != 0 ? false : z2);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy9 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierDraggable5);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                Modifier.Companion companion6 = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(5004770);
                if (i9 == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z4) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$5$lambda$4(drawerState, (IntSize) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$5$lambda$4(drawerState, (IntSize) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierOnSizeChanged5 = OnRemeasuredModifierKt.onSizeChanged(companion6, (Function1) objRememberedValue);
                composerStartRestartGroup.startReplaceGroup(5004770);
                if (i9 == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (z5) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$7$lambda$6(drawerState, (Density) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$7$lambda$6(drawerState, (Density) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierOffset9 = OffsetKt.offset(modifierOnSizeChanged5, (Function1) objRememberedValue2);
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                boolean zChanged6 = composerStartRestartGroup.changed(strStringResource);
                if (i9 == 256) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z15 = zChanged6 | z6;
                i10 = 458752 & i3;
                if (i10 == 131072) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z15 | z7;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z8) {
                    objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$10$lambda$9(strStringResource, drawerState, onDismiss, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$10$lambda$9(strStringResource, drawerState, onDismiss, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierSemantics$default5 = SemanticsModifierKt.semantics$default(modifierOffset9, false, (Function1) objRememberedValue3, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy10 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics$default5);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
                drawerContent.invoke(composerStartRestartGroup, Integer.valueOf(i3 & 14));
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                content.invoke(composerStartRestartGroup, Integer.valueOf((i3 >> 18) & 14));
                composerStartRestartGroup.startReplaceGroup(116058892);
                if (drawerState.isOpen()) {
                    Modifier modifierFillMaxSize$default10 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    if ((i3 & 57344) == 16384) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (z9) {
                        objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$13$lambda$12(contentOffset, (Density) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$13$lambda$12(contentOffset, (Density) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierOffset10 = OffsetKt.offset(modifierFillMaxSize$default10, (Function1) objRememberedValue4);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    MutableInteractionSource mutableInteractionSource5 = (MutableInteractionSource) objRememberedValue5;
                    composerStartRestartGroup.endReplaceGroup();
                    Role roleM5590boximpl5 = Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c());
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    if (i10 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (z10) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$16$lambda$15(onDismiss);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    } else {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$16$lambda$15(onDismiss);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierM268clickableO2vRcR4 = ClickableKt.m268clickableO2vRcR0(modifierOffset10, mutableInteractionSource5, null, z, strStringResource2, roleM5590boximpl5, (Function0) objRememberedValue6);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(strStringResource2);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$18$lambda$17(strStringResource2, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    } else {
                        objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$18$lambda$17(strStringResource2, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    BoxKt.Box(SemanticsModifierKt.semantics$default(modifierM268clickableO2vRcR4, false, (Function1) objRememberedValue7, 1, null), composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier9;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Modifier modifier10 = modifier2;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$20(drawerContent, modifier10, drawerState, z, contentOffset, onDismiss, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        if ((i2 & 16) != 0) {
            i3 |= CpioConstants.C_ISBLK;
        } else if ((i & CpioConstants.C_ISBLK) == 0) {
            if (composerStartRestartGroup.changedInstance(contentOffset)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i3 |= i6;
        }
        if ((i2 & 32) != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            if (composerStartRestartGroup.changedInstance(onDismiss)) {
                i7 = 131072;
            } else {
                i7 = 65536;
            }
            i3 |= i7;
        }
        if ((i2 & 64) != 0) {
            i3 |= 1572864;
        } else if ((i & 1572864) == 0) {
            if (composerStartRestartGroup.changedInstance(content)) {
                i8 = 1048576;
            } else {
                i8 = 524288;
            }
            i3 |= i8;
        }
        if ((599187 & i3) == 599186) {
            if (i11 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1375707876, i3, -1, "com.wangzan101.mika.chat.ui.ChatNavigationDrawer (ChatDrawerMotion.kt:140)");
            }
            strStringResource = StringResources_androidKt.stringResource(R.string.chat_menu, composerStartRestartGroup, 0);
            strStringResource2 = StringResources_androidKt.stringResource(R.string.collapse, composerStartRestartGroup, 0);
            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection6 = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            objConsume = composerStartRestartGroup.consume(localLayoutDirection6);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (objConsume == LayoutDirection.Rtl) {
                z2 = true;
            } else {
                z2 = false;
            }
            Modifier modifierFillMaxSize$default11 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
            DraggableState touch6 = drawerState.getTouch();
            Orientation orientation6 = Orientation.Horizontal;
            boolean zIsAnimationRunning6 = drawerState.getDrag().isAnimationRunning();
            composerStartRestartGroup.startReplaceGroup(5004770);
            i9 = i3 & 896;
            if (i9 == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (z3) {
                chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue = new ChatDrawerMotionKt$ChatNavigationDrawer$1$1(drawerState, null);
                composerStartRestartGroup.updateRememberedValue(chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue);
            } else {
                chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue = new ChatDrawerMotionKt$ChatNavigationDrawer$1$1(drawerState, null);
                composerStartRestartGroup.updateRememberedValue(chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifier11 = companion;
            Modifier modifierDraggable6 = DraggableKt.draggable(modifierFillMaxSize$default11, touch6, orientation6, (188 & 4) != 0 ? true : z, (188 & 8) != 0 ? null : null, (188 & 16) != 0 ? false : zIsAnimationRunning6, (188 & 32) != 0 ? DraggableKt.NoOpOnDragStarted : null, (188 & 64) != 0 ? DraggableKt.NoOpOnDragStopped : (Function3) chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue, (188 & 128) != 0 ? false : z2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierDraggable6);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.INSTANCE;
            Modifier.Companion companion7 = Modifier.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(5004770);
            if (i9 == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z4) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$5$lambda$4(drawerState, (IntSize) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$5$lambda$4(drawerState, (IntSize) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierOnSizeChanged6 = OnRemeasuredModifierKt.onSizeChanged(companion7, (Function1) objRememberedValue);
            composerStartRestartGroup.startReplaceGroup(5004770);
            if (i9 == 256) {
                z5 = true;
            } else {
                z5 = false;
            }
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z5) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$7$lambda$6(drawerState, (Density) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$7$lambda$6(drawerState, (Density) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierOffset11 = OffsetKt.offset(modifierOnSizeChanged6, (Function1) objRememberedValue2);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChanged7 = composerStartRestartGroup.changed(strStringResource);
            if (i9 == 256) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean z16 = zChanged7 | z6;
            i10 = 458752 & i3;
            if (i10 == 131072) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = z16 | z7;
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z8) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$10$lambda$9(strStringResource, drawerState, onDismiss, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$10$lambda$9(strStringResource, drawerState, onDismiss, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierSemantics$default6 = SemanticsModifierKt.semantics$default(modifierOffset11, false, (Function1) objRememberedValue3, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy12 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics$default6);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting()) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            } else {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.INSTANCE;
            drawerContent.invoke(composerStartRestartGroup, Integer.valueOf(i3 & 14));
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            content.invoke(composerStartRestartGroup, Integer.valueOf((i3 >> 18) & 14));
            composerStartRestartGroup.startReplaceGroup(116058892);
            if (drawerState.isOpen()) {
                Modifier modifierFillMaxSize$default12 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                composerStartRestartGroup.startReplaceGroup(5004770);
                if ((i3 & 57344) == 16384) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (z9) {
                    objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$13$lambda$12(contentOffset, (Density) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$13$lambda$12(contentOffset, (Density) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierOffset12 = OffsetKt.offset(modifierFillMaxSize$default12, (Function1) objRememberedValue4);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                MutableInteractionSource mutableInteractionSource6 = (MutableInteractionSource) objRememberedValue5;
                composerStartRestartGroup.endReplaceGroup();
                Role roleM5590boximpl6 = Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c());
                composerStartRestartGroup.startReplaceGroup(5004770);
                if (i10 == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (z10) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$16$lambda$15(onDismiss);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                } else {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$16$lambda$15(onDismiss);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM268clickableO2vRcR5 = ClickableKt.m268clickableO2vRcR0(modifierOffset12, mutableInteractionSource6, null, z, strStringResource2, roleM5590boximpl6, (Function0) objRememberedValue6);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(strStringResource2);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$18$lambda$17(strStringResource2, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$18$lambda$17(strStringResource2, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                composerStartRestartGroup.endReplaceGroup();
                BoxKt.Box(SemanticsModifierKt.semantics$default(modifierM268clickableO2vRcR5, false, (Function1) objRememberedValue7, 1, null), composerStartRestartGroup, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier11;
        } else {
            if (i11 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1375707876, i3, -1, "com.wangzan101.mika.chat.ui.ChatNavigationDrawer (ChatDrawerMotion.kt:140)");
            }
            strStringResource = StringResources_androidKt.stringResource(R.string.chat_menu, composerStartRestartGroup, 0);
            strStringResource2 = StringResources_androidKt.stringResource(R.string.collapse, composerStartRestartGroup, 0);
            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection7 = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            objConsume = composerStartRestartGroup.consume(localLayoutDirection7);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (objConsume == LayoutDirection.Rtl) {
                z2 = true;
            } else {
                z2 = false;
            }
            Modifier modifierFillMaxSize$default13 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
            DraggableState touch7 = drawerState.getTouch();
            Orientation orientation7 = Orientation.Horizontal;
            boolean zIsAnimationRunning7 = drawerState.getDrag().isAnimationRunning();
            composerStartRestartGroup.startReplaceGroup(5004770);
            i9 = i3 & 896;
            if (i9 == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (z3) {
                chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue = new ChatDrawerMotionKt$ChatNavigationDrawer$1$1(drawerState, null);
                composerStartRestartGroup.updateRememberedValue(chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue);
            } else {
                chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue = new ChatDrawerMotionKt$ChatNavigationDrawer$1$1(drawerState, null);
                composerStartRestartGroup.updateRememberedValue(chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifier12 = companion;
            Modifier modifierDraggable7 = DraggableKt.draggable(modifierFillMaxSize$default13, touch7, orientation7, (188 & 4) != 0 ? true : z, (188 & 8) != 0 ? null : null, (188 & 16) != 0 ? false : zIsAnimationRunning7, (188 & 32) != 0 ? DraggableKt.NoOpOnDragStarted : null, (188 & 64) != 0 ? DraggableKt.NoOpOnDragStopped : (Function3) chatDrawerMotionKt$ChatNavigationDrawer$1$1RememberedValue, (188 & 128) != 0 ? false : z2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy13 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierDraggable7);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.INSTANCE;
            Modifier.Companion companion8 = Modifier.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(5004770);
            if (i9 == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z4) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$5$lambda$4(drawerState, (IntSize) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$5$lambda$4(drawerState, (IntSize) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierOnSizeChanged7 = OnRemeasuredModifierKt.onSizeChanged(companion8, (Function1) objRememberedValue);
            composerStartRestartGroup.startReplaceGroup(5004770);
            if (i9 == 256) {
                z5 = true;
            } else {
                z5 = false;
            }
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z5) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$7$lambda$6(drawerState, (Density) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$7$lambda$6(drawerState, (Density) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierOffset13 = OffsetKt.offset(modifierOnSizeChanged7, (Function1) objRememberedValue2);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChanged8 = composerStartRestartGroup.changed(strStringResource);
            if (i9 == 256) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean z17 = zChanged8 | z6;
            i10 = 458752 & i3;
            if (i10 == 131072) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = z17 | z7;
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z8) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$10$lambda$9(strStringResource, drawerState, onDismiss, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$10$lambda$9(strStringResource, drawerState, onDismiss, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierSemantics$default7 = SemanticsModifierKt.semantics$default(modifierOffset13, false, (Function1) objRememberedValue3, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy14 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics$default7);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting()) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            } else {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.INSTANCE;
            drawerContent.invoke(composerStartRestartGroup, Integer.valueOf(i3 & 14));
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            content.invoke(composerStartRestartGroup, Integer.valueOf((i3 >> 18) & 14));
            composerStartRestartGroup.startReplaceGroup(116058892);
            if (drawerState.isOpen()) {
                Modifier modifierFillMaxSize$default14 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                composerStartRestartGroup.startReplaceGroup(5004770);
                if ((i3 & 57344) == 16384) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (z9) {
                    objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$13$lambda$12(contentOffset, (Density) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$13$lambda$12(contentOffset, (Density) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierOffset14 = OffsetKt.offset(modifierFillMaxSize$default14, (Function1) objRememberedValue4);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                MutableInteractionSource mutableInteractionSource7 = (MutableInteractionSource) objRememberedValue5;
                composerStartRestartGroup.endReplaceGroup();
                Role roleM5590boximpl7 = Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c());
                composerStartRestartGroup.startReplaceGroup(5004770);
                if (i10 == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (z10) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$16$lambda$15(onDismiss);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                } else {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$16$lambda$15(onDismiss);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM268clickableO2vRcR6 = ClickableKt.m268clickableO2vRcR0(modifierOffset14, mutableInteractionSource7, null, z, strStringResource2, roleM5590boximpl7, (Function0) objRememberedValue6);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(strStringResource2);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$18$lambda$17(strStringResource2, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$18$lambda$17(strStringResource2, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                composerStartRestartGroup.endReplaceGroup();
                BoxKt.Box(SemanticsModifierKt.semantics$default(modifierM268clickableO2vRcR6, false, (Function1) objRememberedValue7, 1, null), composerStartRestartGroup, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier12;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier13 = modifier2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatDrawerMotionKt.ChatNavigationDrawer$lambda$20(drawerContent, modifier13, drawerState, z, contentOffset, onDismiss, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatNavigationDrawer$lambda$19$lambda$5$lambda$4(ChatDrawerState chatDrawerState, IntSize intSize) {
        chatDrawerState.resize(IntSize.m6472getWidthimpl(intSize.getPackedValue()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntOffset ChatNavigationDrawer$lambda$19$lambda$7$lambda$6(ChatDrawerState chatDrawerState, Density offset) {
        int iRoundToInt;
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        float currentOffset = chatDrawerState.getCurrentOffset();
        if (Math.abs(currentOffset) <= Float.MAX_VALUE) {
            iRoundToInt = MathKt.roundToInt(currentOffset);
        } else {
            iRoundToInt = chatDrawerState.isOpen() ? 0 : -chatDrawerState.getWidthPx();
        }
        return IntOffset.m6421boximpl(IntOffsetKt.IntOffset(iRoundToInt, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatNavigationDrawer$lambda$19$lambda$10$lambda$9(String str, ChatDrawerState chatDrawerState, final Function0 function0, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setPaneTitle(semantics, str);
        if (chatDrawerState.isOpen()) {
            SemanticsPropertiesKt.dismiss$default(semantics, null, new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerMotionKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(ChatDrawerMotionKt.ChatNavigationDrawer$lambda$19$lambda$10$lambda$9$lambda$8(function0));
                }
            }, 1, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatNavigationDrawer$lambda$19$lambda$10$lambda$9$lambda$8(Function0 function0) {
        function0.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntOffset ChatNavigationDrawer$lambda$19$lambda$13$lambda$12(Function0 function0, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return IntOffset.m6421boximpl(IntOffsetKt.IntOffset(MathKt.roundToInt(((Number) function0.invoke()).floatValue()), 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatNavigationDrawer$lambda$19$lambda$16$lambda$15(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatNavigationDrawer$lambda$19$lambda$18$lambda$17(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        return Unit.INSTANCE;
    }
}
