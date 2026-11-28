package com.wangzan101.mika.capsule;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.ui.ScreenMessageKt;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.MarkdownTextKt;
import com.wangzan101.mika.ui.components.GlassBackdrop;
import com.wangzan101.mika.ui.components.ScrollToBottomKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: CapsuleChatCard.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0085\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u001b\u0010\b\u001a\u0017\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t¢\u0006\u0002\b\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0011\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\u00010\u0012¢\u0006\u0002\b\f2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0012H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a)\u0010\u0018\u001a\u00020\u00012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0003¢\u0006\u0002\u0010\u001b\u001a1\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u001a\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0012\u0018\u00010\u001eH\u0001¢\u0006\u0002\u0010\u001f\u001a>\u0010 \u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0015\b\u0002\u0010\"\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0012¢\u0006\u0002\b\fH\u0001¢\u0006\u0002\u0010#\"\u000e\u0010$\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010%\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010&\"\u000e\u0010'\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000¨\u0006(²\u0006\n\u0010)\u001a\u00020*X\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020*X\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020*X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020*X\u008a\u008e\u0002²\u0006\f\u0010.\u001a\u0004\u0018\u00010/X\u008a\u008e\u0002²\u0006\n\u00100\u001a\u00020*X\u008a\u0084\u0002²\u0006\f\u00101\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002"}, d2 = {"ChatCard", "", "card", "Lcom/wangzan101/mika/capsule/CardView$Chat;", "thread", "Lcom/wangzan101/mika/capsule/ChatThread;", "actions", "Lcom/wangzan101/mika/capsule/CardActions;", "elapsed", "Lkotlin/Function1;", "", "", "Landroidx/compose/runtime/Composable;", "height", "Landroidx/compose/ui/unit/Dp;", "handle", "Landroidx/compose/ui/Modifier;", "input", "Lkotlin/Function0;", "queuedCount", "", "onQueued", "ChatCard-gNPyAyM", "(Lcom/wangzan101/mika/capsule/CardView$Chat;Lcom/wangzan101/mika/capsule/ChatThread;Lcom/wangzan101/mika/capsule/CardActions;Lkotlin/jvm/functions/Function3;FLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "TeachShelf", "onTeach", "onVoiceChat", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "FooterLinks", "primary", "Lkotlin/Pair;", "(Lcom/wangzan101/mika/capsule/CardActions;Lkotlin/Pair;Landroidx/compose/runtime/Composer;I)V", "ThreadList", TerminalActivity.EXTRA_CONVERSATION, "footer", "(Lcom/wangzan101/mika/capsule/ChatThread;Ljava/lang/String;Lcom/wangzan101/mika/capsule/CardActions;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "FOOTER_KEY", "ThreadThumbWidth", "F", "END_OFFSET", "app_release", AbstractCircuitBreaker.PROPERTY_NAME, "", "following", "settled", "scrollingToBottom", "scrollToBottomJob", "Lkotlinx/coroutines/Job;", "canScrollForward", "lastAnchor"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CapsuleChatCardKt {
    private static final int END_OFFSET = 1000000;
    private static final String FOOTER_KEY = "thread-footer";
    private static final float ThreadThumbWidth = Dp.m6302constructorimpl(78);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatCard_gNPyAyM$lambda$0(CardView.Chat chat, ChatThread chatThread, CardActions cardActions, Function3 function3, float f, Modifier modifier, Function2 function2, int i, Function0 function0, int i2, int i3, Composer composer, int i4) {
        m7147ChatCardgNPyAyM(chat, chatThread, cardActions, function3, f, modifier, function2, i, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FooterLinks$lambda$19(CardActions cardActions, Pair pair, int i, Composer composer, int i2) {
        FooterLinks(cardActions, pair, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TeachShelf$lambda$15(Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        TeachShelf(function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThreadList$lambda$51(ChatThread chatThread, String str, CardActions cardActions, Function2 function2, int i, int i2, Composer composer, int i3) {
        ThreadList(chatThread, str, cardActions, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0127  */
    /* JADX WARN: Code duplicated, block: B:104:0x0137 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0139  */
    /* JADX WARN: Code duplicated, block: B:106:0x013d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0141  */
    /* JADX WARN: Code duplicated, block: B:109:0x0145  */
    /* JADX WARN: Code duplicated, block: B:112:0x014d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0196  */
    /* JADX WARN: Code duplicated, block: B:119:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0106  */
    /* JADX WARN: Code duplicated, block: B:90:0x0108  */
    /* JADX WARN: Code duplicated, block: B:92:0x010b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0113  */
    /* JADX WARN: Code duplicated, block: B:95:0x0116  */
    /* JADX INFO: renamed from: ChatCard-gNPyAyM, reason: not valid java name */
    public static final void m7147ChatCardgNPyAyM(final CardView.Chat card, final ChatThread chatThread, final CardActions actions, final Function3<? super Long, ? super Composer, ? super Integer, String> elapsed, final float f, final Modifier handle, final Function2<? super Composer, ? super Integer, Unit> input, int i, Function0<Unit> function0, Composer composer, final int i2, final int i3) {
        int i4;
        int i5;
        Function0<Unit> function1;
        int i6;
        int i7;
        Function0<Unit> function2;
        Composer composer2;
        final int i8;
        final Function0<Unit> function3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(elapsed, "elapsed");
        Intrinsics.checkNotNullParameter(handle, "handle");
        Intrinsics.checkNotNullParameter(input, "input");
        Composer composerStartRestartGroup = composer.startRestartGroup(370020551);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(card) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(chatThread) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= (i2 & 512) == 0 ? composerStartRestartGroup.changed(actions) : composerStartRestartGroup.changedInstance(actions) ? 256 : 128;
        }
        if ((i3 & 8) != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(elapsed) ? 2048 : 1024;
        }
        if ((i3 & 16) != 0) {
            i4 |= CpioConstants.C_ISBLK;
        } else if ((i2 & CpioConstants.C_ISBLK) == 0) {
            i4 |= composerStartRestartGroup.changed(f) ? 16384 : 8192;
        }
        if ((i3 & 32) != 0) {
            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i4 |= composerStartRestartGroup.changed(handle) ? 131072 : 65536;
        }
        if ((i3 & 64) != 0) {
            i4 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(input) ? 1048576 : 524288;
        }
        int i9 = i3 & 128;
        if (i9 == 0) {
            if ((12582912 & i2) == 0) {
                i4 |= composerStartRestartGroup.changed(i) ? 8388608 : 4194304;
            }
            i5 = i3 & 256;
            if (i5 != 0) {
                if ((100663296 & i2) == 0) {
                    function1 = function0;
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i6 = 67108864;
                    } else {
                        i6 = 33554432;
                    }
                    i4 |= i6;
                }
                if ((i4 & 38347923) == 38347922 || !composerStartRestartGroup.getSkipping()) {
                    if (i9 != 0) {
                        i7 = 0;
                    } else {
                        i7 = i;
                    }
                    if (i5 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(370020551, i4, -1, "com.wangzan101.mika.capsule.ChatCard (CapsuleChatCard.kt:72)");
                    }
                    composer2 = composerStartRestartGroup;
                    CapsuleCardFramesKt.m7129CardFrameKz89ssw(f, false, ComposableLambdaKt.rememberComposableLambda(955381511, true, new CapsuleChatCardKt$ChatCard$1(card.getRun(), card, actions, handle, chatThread, elapsed, i7, function2, input), composer2, 54), composer2, ((i4 >> 12) & 14) | 384, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i8 = i7;
                    function3 = function2;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    function3 = function1;
                    composer2 = composerStartRestartGroup;
                    i8 = i;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CapsuleChatCardKt.ChatCard_gNPyAyM$lambda$0(card, chatThread, actions, elapsed, f, handle, input, i8, function3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 100663296;
            function1 = function0;
            if ((i4 & 38347923) == 38347922) {
                if (i9 != 0) {
                    i7 = 0;
                } else {
                    i7 = i;
                }
                if (i5 != 0) {
                    function2 = null;
                } else {
                    function2 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(370020551, i4, -1, "com.wangzan101.mika.capsule.ChatCard (CapsuleChatCard.kt:72)");
                }
                composer2 = composerStartRestartGroup;
                CapsuleCardFramesKt.m7129CardFrameKz89ssw(f, false, ComposableLambdaKt.rememberComposableLambda(955381511, true, new CapsuleChatCardKt$ChatCard$1(card.getRun(), card, actions, handle, chatThread, elapsed, i7, function2, input), composer2, 54), composer2, ((i4 >> 12) & 14) | 384, 2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i8 = i7;
                function3 = function2;
            } else {
                if (i9 != 0) {
                    i7 = 0;
                } else {
                    i7 = i;
                }
                if (i5 != 0) {
                    function2 = null;
                } else {
                    function2 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(370020551, i4, -1, "com.wangzan101.mika.capsule.ChatCard (CapsuleChatCard.kt:72)");
                }
                composer2 = composerStartRestartGroup;
                CapsuleCardFramesKt.m7129CardFrameKz89ssw(f, false, ComposableLambdaKt.rememberComposableLambda(955381511, true, new CapsuleChatCardKt$ChatCard$1(card.getRun(), card, actions, handle, chatThread, elapsed, i7, function2, input), composer2, 54), composer2, ((i4 >> 12) & 14) | 384, 2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i8 = i7;
                function3 = function2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CapsuleChatCardKt.ChatCard_gNPyAyM$lambda$0(card, chatThread, actions, elapsed, f, handle, input, i8, function3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 12582912;
        i5 = i3 & 256;
        if (i5 != 0) {
            if ((100663296 & i2) == 0) {
                function1 = function0;
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i6 = 67108864;
                } else {
                    i6 = 33554432;
                }
                i4 |= i6;
            }
            if ((i4 & 38347923) == 38347922) {
                if (i9 != 0) {
                    i7 = 0;
                } else {
                    i7 = i;
                }
                if (i5 != 0) {
                    function2 = null;
                } else {
                    function2 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(370020551, i4, -1, "com.wangzan101.mika.capsule.ChatCard (CapsuleChatCard.kt:72)");
                }
                composer2 = composerStartRestartGroup;
                CapsuleCardFramesKt.m7129CardFrameKz89ssw(f, false, ComposableLambdaKt.rememberComposableLambda(955381511, true, new CapsuleChatCardKt$ChatCard$1(card.getRun(), card, actions, handle, chatThread, elapsed, i7, function2, input), composer2, 54), composer2, ((i4 >> 12) & 14) | 384, 2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i8 = i7;
                function3 = function2;
            } else {
                if (i9 != 0) {
                    i7 = 0;
                } else {
                    i7 = i;
                }
                if (i5 != 0) {
                    function2 = null;
                } else {
                    function2 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(370020551, i4, -1, "com.wangzan101.mika.capsule.ChatCard (CapsuleChatCard.kt:72)");
                }
                composer2 = composerStartRestartGroup;
                CapsuleCardFramesKt.m7129CardFrameKz89ssw(f, false, ComposableLambdaKt.rememberComposableLambda(955381511, true, new CapsuleChatCardKt$ChatCard$1(card.getRun(), card, actions, handle, chatThread, elapsed, i7, function2, input), composer2, 54), composer2, ((i4 >> 12) & 14) | 384, 2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i8 = i7;
                function3 = function2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CapsuleChatCardKt.ChatCard_gNPyAyM$lambda$0(card, chatThread, actions, elapsed, f, handle, input, i8, function3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 100663296;
        function1 = function0;
        if ((i4 & 38347923) == 38347922) {
            if (i9 != 0) {
                i7 = 0;
            } else {
                i7 = i;
            }
            if (i5 != 0) {
                function2 = null;
            } else {
                function2 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(370020551, i4, -1, "com.wangzan101.mika.capsule.ChatCard (CapsuleChatCard.kt:72)");
            }
            composer2 = composerStartRestartGroup;
            CapsuleCardFramesKt.m7129CardFrameKz89ssw(f, false, ComposableLambdaKt.rememberComposableLambda(955381511, true, new CapsuleChatCardKt$ChatCard$1(card.getRun(), card, actions, handle, chatThread, elapsed, i7, function2, input), composer2, 54), composer2, ((i4 >> 12) & 14) | 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            i8 = i7;
            function3 = function2;
        } else {
            if (i9 != 0) {
                i7 = 0;
            } else {
                i7 = i;
            }
            if (i5 != 0) {
                function2 = null;
            } else {
                function2 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(370020551, i4, -1, "com.wangzan101.mika.capsule.ChatCard (CapsuleChatCard.kt:72)");
            }
            composer2 = composerStartRestartGroup;
            CapsuleCardFramesKt.m7129CardFrameKz89ssw(f, false, ComposableLambdaKt.rememberComposableLambda(955381511, true, new CapsuleChatCardKt$ChatCard$1(card.getRun(), card, actions, handle, chatThread, elapsed, i7, function2, input), composer2, 54), composer2, ((i4 >> 12) & 14) | 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            i8 = i7;
            function3 = function2;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleChatCardKt.ChatCard_gNPyAyM$lambda$0(card, chatThread, actions, elapsed, f, handle, input, i8, function3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TeachShelf(final Function0<Unit> function0, final Function0<Unit> function1, Composer composer, final int i) {
        int i2;
        String str;
        String str2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2071918906);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2071918906, i3, -1, "com.wangzan101.mika.capsule.TeachShelf (CapsuleChatCard.kt:98)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            final String strTr = UiTextKt.tr(R.string.teach_menu, new Object[0]);
            final String strTr2 = UiTextKt.tr(R.string.teach_shelf_expand, new Object[0]);
            String strTr3 = UiTextKt.tr(R.string.teach_shelf_collapse, new Object[0]);
            String str3 = TeachShelf$lambda$2(mutableState) ? strTr3 : strTr2;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            String str4 = str3;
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
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(1765417665);
            if (TeachShelf$lambda$2(mutableState)) {
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(20));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                str2 = str4;
                str = strTr3;
                CapsuleCardPartsKt.m7137TextLink3IgeMak(strTr, 0L, function0, composerStartRestartGroup, (i3 << 6) & 896, 2);
                CapsuleCardPartsKt.m7137TextLink3IgeMak(UiTextKt.tr(R.string.voicecall_menu, new Object[0]), 0L, function1, composerStartRestartGroup, (i3 << 3) & 896, 2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            } else {
                str = strTr3;
                str2 = str4;
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierClip = ClipKt.clip(SizeKt.m714height3ABfNKs(SizeKt.m735widthInVpY3zN4$default(TestTagKt.testTag(Modifier.INSTANCE, "capsule-teach-shelf"), Dp.m6302constructorimpl(48), 0.0f, 2, null), Dp.m6302constructorimpl(28)), MikaShapes.INSTANCE.getPill());
            Role roleM5590boximpl = Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c());
            composerStartRestartGroup.startReplaceGroup(5004770);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CapsuleChatCardKt.TeachShelf$lambda$14$lambda$6$lambda$5(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(modifierClip, false, str2, roleM5590boximpl, (Function0) objRememberedValue2, 1, null);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            final String str5 = str2;
            final String str6 = str;
            boolean zChanged = composerStartRestartGroup.changed(strTr) | composerStartRestartGroup.changed(str5) | composerStartRestartGroup.changed(str6) | composerStartRestartGroup.changed(strTr2);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Function1 function2 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleChatCardKt.TeachShelf$lambda$14$lambda$10$lambda$9(strTr, str5, str6, strTr2, mutableState, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function2);
                objRememberedValue3 = function2;
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierM271clickableXHw0xAI$default, false, (Function1) objRememberedValue3, 1, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ImageVector chevron = MikaIcons.INSTANCE.getChevron();
            Modifier modifierM728size3ABfNKs = SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16));
            composerStartRestartGroup.startReplaceGroup(5004770);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleChatCardKt.TeachShelf$lambda$14$lambda$13$lambda$12$lambda$11(mutableState, (GraphicsLayerScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            IconKt.m1832Iconww6aTOc(chevron, (String) null, GraphicsLayerModifierKt.graphicsLayer(modifierM728size3ABfNKs, (Function1) objRememberedValue4), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), composerStartRestartGroup, 438, 0);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleChatCardKt.TeachShelf$lambda$15(function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean TeachShelf$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TeachShelf$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TeachShelf$lambda$14$lambda$6$lambda$5(MutableState mutableState) {
        TeachShelf$lambda$3(mutableState, !TeachShelf$lambda$2(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TeachShelf$lambda$14$lambda$10$lambda$9(String str, String str2, String str3, String str4, final MutableState mutableState, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        SemanticsPropertiesKt.setStateDescription(semantics, str2);
        if (TeachShelf$lambda$2(mutableState)) {
            SemanticsPropertiesKt.collapse(semantics, str3, new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(CapsuleChatCardKt.TeachShelf$lambda$14$lambda$10$lambda$9$lambda$7(mutableState));
                }
            });
        } else {
            SemanticsPropertiesKt.expand(semantics, str4, new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(CapsuleChatCardKt.TeachShelf$lambda$14$lambda$10$lambda$9$lambda$8(mutableState));
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TeachShelf$lambda$14$lambda$10$lambda$9$lambda$7(MutableState mutableState) {
        TeachShelf$lambda$3(mutableState, false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TeachShelf$lambda$14$lambda$10$lambda$9$lambda$8(MutableState mutableState) {
        TeachShelf$lambda$3(mutableState, true);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TeachShelf$lambda$14$lambda$13$lambda$12$lambda$11(MutableState mutableState, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setRotationZ(TeachShelf$lambda$2(mutableState) ? 90.0f : -90.0f);
        return Unit.INSTANCE;
    }

    public static final void FooterLinks(final CardActions actions, final Pair<String, ? extends Function0<Unit>> pair, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composer3;
        Intrinsics.checkNotNullParameter(actions, "actions");
        Composer composerStartRestartGroup = composer.startRestartGroup(801851572);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(actions) : composerStartRestartGroup.changedInstance(actions) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(pair) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(801851572, i3, -1, "com.wangzan101.mika.capsule.FooterLinks (CapsuleChatCard.kt:133)");
            }
            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 13, null);
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(1505696778);
            if (pair == null) {
                composer2 = composerStartRestartGroup;
            } else {
                CapsuleCardPartsKt.m7137TextLink3IgeMak(pair.component1(), 0L, pair.component2(), composerStartRestartGroup, 0, 2);
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g("·", (Modifier) null, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, CapsuleCardContentKt.getSub(), composer2, 6, 1572864, 65530);
            }
            composer2.endReplaceGroup();
            String hide_capsule = CardCopy.INSTANCE.getHIDE_CAPSULE();
            composer3 = composer2;
            long ink3 = MikaTheme.INSTANCE.getColors(composer3, 6).getInk3();
            composer3.startReplaceGroup(5004770);
            boolean z = (i3 & 14) == 4 || ((i3 & 8) != 0 && composer3.changedInstance(actions));
            CapsuleChatCardKt$FooterLinks$1$2$1 capsuleChatCardKt$FooterLinks$1$2$1RememberedValue = composer3.rememberedValue();
            if (z || capsuleChatCardKt$FooterLinks$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                capsuleChatCardKt$FooterLinks$1$2$1RememberedValue = new CapsuleChatCardKt$FooterLinks$1$2$1(actions);
                composer3.updateRememberedValue(capsuleChatCardKt$FooterLinks$1$2$1RememberedValue);
            }
            composer3.endReplaceGroup();
            CapsuleCardPartsKt.m7137TextLink3IgeMak(hide_capsule, ink3, (Function0) ((KFunction) capsuleChatCardKt$FooterLinks$1$2$1RememberedValue), composer3, 0, 0);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer3 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleChatCardKt.FooterLinks$lambda$19(actions, pair, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x026a  */
    /* JADX WARN: Code duplicated, block: B:103:0x028e  */
    /* JADX WARN: Code duplicated, block: B:107:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:110:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:114:0x0304  */
    /* JADX WARN: Code duplicated, block: B:117:0x0324  */
    /* JADX WARN: Code duplicated, block: B:119:0x033d  */
    /* JADX WARN: Code duplicated, block: B:125:0x034a  */
    /* JADX WARN: Code duplicated, block: B:128:0x0352  */
    /* JADX WARN: Code duplicated, block: B:130:0x035a  */
    /* JADX WARN: Code duplicated, block: B:134:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:137:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:138:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:141:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:143:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:146:0x0441  */
    /* JADX WARN: Code duplicated, block: B:147:0x0443  */
    /* JADX WARN: Code duplicated, block: B:150:0x0452  */
    /* JADX WARN: Code duplicated, block: B:151:0x0455  */
    /* JADX WARN: Code duplicated, block: B:154:0x045f  */
    /* JADX WARN: Code duplicated, block: B:158:0x046b  */
    /* JADX WARN: Code duplicated, block: B:161:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:163:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:166:0x0538  */
    /* JADX WARN: Code duplicated, block: B:170:0x0542  */
    /* JADX WARN: Code duplicated, block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x009c  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:63:0x0128  */
    /* JADX WARN: Code duplicated, block: B:66:0x014d  */
    /* JADX WARN: Code duplicated, block: B:67:0x015e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0177  */
    /* JADX WARN: Code duplicated, block: B:71:0x0188  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:79:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:85:0x0217  */
    /* JADX WARN: Code duplicated, block: B:92:0x0232  */
    /* JADX WARN: Code duplicated, block: B:95:0x0244  */
    /* JADX WARN: Code duplicated, block: B:96:0x024d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0260  */
    public static final void ThreadList(final ChatThread thread, final String str, final CardActions actions, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        final Function2<? super Composer, ? super Integer, Unit> function3;
        int i4;
        final MikaColors colors;
        final Density density;
        final boolean reduceMotion;
        Object objRememberedValue;
        final CoroutineScope coroutineScope;
        final LazyListState lazyListStateRememberLazyListState;
        Object objRememberedValue2;
        MutableState mutableState;
        Object objRememberedValue3;
        MutableState mutableState2;
        Object objRememberedValue4;
        int i5;
        SnapshotMutationPolicy snapshotMutationPolicy;
        final MutableState mutableState3;
        Object objRememberedValue5;
        final MutableState mutableState4;
        boolean zChanged;
        CapsuleChatCardKt$ThreadList$1$1 capsuleChatCardKt$ThreadList$1$1RememberedValue;
        Object objRememberedValue6;
        boolean z;
        ThreadItem threadItem;
        int i6;
        String key;
        Object objRememberedValue7;
        boolean z2;
        MutableState mutableState5;
        boolean zChanged2;
        CapsuleChatCardKt$ThreadList$2$1 capsuleChatCardKt$ThreadList$2$1RememberedValue;
        MutableState mutableState6;
        boolean zChanged3;
        MutableState mutableState7;
        CapsuleChatCardKt$ThreadList$3$1 capsuleChatCardKt$ThreadList$3$1;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objRememberedValue8;
        final Function2<? super Composer, ? super Integer, Unit> function4;
        Composer composer2;
        boolean zChangedInstance;
        Object objRememberedValue9;
        boolean z6;
        boolean z7;
        CapsuleChatCardKt$ThreadList$4$1 capsuleChatCardKt$ThreadList$4$1RememberedValue;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(thread, "thread");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Composer composerStartRestartGroup = composer.startRestartGroup(518298044);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(thread) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? composerStartRestartGroup.changed(actions) : composerStartRestartGroup.changedInstance(actions) ? 256 : 128;
        }
        int i7 = i2 & 8;
        if (i7 == 0) {
            if ((i & 3072) == 0) {
                function3 = function2;
                i3 |= composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024;
            }
            i4 = i3;
            if ((i4 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                if (i7 != 0) {
                    function3 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(518298044, i4, -1, "com.wangzan101.mika.capsule.ThreadList (CapsuleChatCard.kt:151)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                GlassBackdrop glassBackdropRememberGlassBackdrop = SurfacesKt.rememberGlassBackdrop(composerStartRestartGroup, 0);
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (Density) objConsume;
                reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                    objRememberedValue = compositionScopedCoroutineScopeCanceller;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(thread.getAnchor(), 0, composerStartRestartGroup, 0, 2);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState2 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    i5 = 2;
                    snapshotMutationPolicy = null;
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    i5 = 2;
                    snapshotMutationPolicy = null;
                }
                mutableState3 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, i5, snapshotMutationPolicy);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState4 = (MutableState) objRememberedValue5;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                zChanged = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
                capsuleChatCardKt$ThreadList$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged || capsuleChatCardKt$ThreadList$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    capsuleChatCardKt$ThreadList$1$1RememberedValue = new CapsuleChatCardKt$ThreadList$1$1(lazyListStateRememberLazyListState, mutableState, mutableState2, mutableState3, null);
                    composerStartRestartGroup.updateRememberedValue(capsuleChatCardKt$ThreadList$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(lazyListStateRememberLazyListState, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) capsuleChatCardKt$ThreadList$1$1RememberedValue, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(lazyListStateRememberLazyListState.getCanScrollForward());
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                State state = (State) objRememberedValue6;
                composerStartRestartGroup.endReplaceGroup();
                if (ThreadList$lambda$24(mutableState2) || thread.getItems().isEmpty() || ThreadList$lambda$21(mutableState) || !ThreadList$lambda$35(state)) {
                    z = false;
                } else {
                    z = true;
                }
                threadItem = (ThreadItem) CollectionsKt.getOrNull(thread.getItems(), thread.getAnchor());
                if (threadItem != null) {
                    key = threadItem.getKey();
                    i6 = 1849434622;
                } else {
                    i6 = 1849434622;
                    key = null;
                }
                composerStartRestartGroup.startReplaceGroup(i6);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    z2 = false;
                    objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(key, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    z2 = false;
                }
                mutableState5 = (MutableState) objRememberedValue7;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                zChanged2 = composerStartRestartGroup.changed(key) | composerStartRestartGroup.changed(lazyListStateRememberLazyListState) | composerStartRestartGroup.changedInstance(thread);
                capsuleChatCardKt$ThreadList$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged2 || capsuleChatCardKt$ThreadList$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    mutableState6 = mutableState;
                    capsuleChatCardKt$ThreadList$2$1RememberedValue = new CapsuleChatCardKt$ThreadList$2$1(key, lazyListStateRememberLazyListState, thread, mutableState5, mutableState4, mutableState6, null);
                    composerStartRestartGroup.updateRememberedValue(capsuleChatCardKt$ThreadList$2$1RememberedValue);
                } else {
                    mutableState6 = mutableState;
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(key, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) capsuleChatCardKt$ThreadList$2$1RememberedValue, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged3 = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
                Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    mutableState7 = mutableState6;
                    capsuleChatCardKt$ThreadList$3$1 = new CapsuleChatCardKt$ThreadList$3$1(lazyListStateRememberLazyListState, mutableState7, z2);
                    composerStartRestartGroup.updateRememberedValue(capsuleChatCardKt$ThreadList$3$1);
                } else {
                    capsuleChatCardKt$ThreadList$3$1 = objRememberedValue10;
                    mutableState7 = mutableState6;
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(lazyListStateRememberLazyListState, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) capsuleChatCardKt$ThreadList$3$1, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(-131718335);
                if (thread.getHasEarlier()) {
                    Integer numValueOf = Integer.valueOf(thread.getItems().size());
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    boolean zChanged4 = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
                    if ((r32 & 896) != 256 || ((i4 & 512) != 0 && composerStartRestartGroup.changedInstance(actions))) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = zChanged4 | z6;
                    capsuleChatCardKt$ThreadList$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z7 || capsuleChatCardKt$ThreadList$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        capsuleChatCardKt$ThreadList$4$1RememberedValue = new CapsuleChatCardKt$ThreadList$4$1(actions, lazyListStateRememberLazyListState, z2);
                        composerStartRestartGroup.updateRememberedValue(capsuleChatCardKt$ThreadList$4$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) capsuleChatCardKt$ThreadList$4$1RememberedValue, composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, z2);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default);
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
                if (!composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                Modifier modifierGlassSource = SurfacesKt.glassSource(SizeKt.fillMaxSize$default(TestTagKt.testTag(Modifier.INSTANCE, "capsule-thread"), 0.0f, 1, null), glassBackdropRememberGlassBackdrop);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(thread);
                if ((r32 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean zChanged5 = zChangedInstance2 | z3 | composerStartRestartGroup.changed(colors);
                if ((r32 & 7168) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = zChanged5 | z4;
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (!z5 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    function4 = function3;
                    objRememberedValue8 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CapsuleChatCardKt.ThreadList$lambda$50$lambda$47$lambda$46(thread, function4, colors, str, (LazyListScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                } else {
                    function4 = function3;
                }
                Function1 function1 = (Function1) objRememberedValue8;
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                LazyDslKt.LazyColumn(modifierGlassSource, lazyListStateRememberLazyListState, null, false, null, null, null, false, function1, composer2, 0, 252);
                composer2.startReplaceGroup(-1224400529);
                zChangedInstance = composer2.changedInstance(coroutineScope) | composer2.changed(lazyListStateRememberLazyListState) | composer2.changed(density) | composer2.changed(reduceMotion);
                objRememberedValue9 = composer2.rememberedValue();
                if (!zChangedInstance || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    final MutableState mutableState8 = mutableState7;
                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CapsuleChatCardKt.ThreadList$lambda$50$lambda$49$lambda$48(coroutineScope, mutableState4, mutableState8, lazyListStateRememberLazyListState, density, reduceMotion, mutableState3);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue9);
                }
                composer2.endReplaceGroup();
                ScrollToBottomKt.m9164ScrollToBottomButton1tP8Re8(z, (Function0) objRememberedValue9, PaddingKt.m687paddingqDBjuR0$default(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), 0.0f, 0.0f, Dp.m6302constructorimpl(4), Dp.m6302constructorimpl(6), 3, null), glassBackdropRememberGlassBackdrop, reduceMotion, CapsuleInputRowKt.getKeySize(), Dp.m6302constructorimpl(18), "capsule-scroll-to-bottom", composer2, 14352384, 0);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function3 = function4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CapsuleChatCardKt.ThreadList$lambda$51(thread, str, actions, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function3 = function2;
        i4 = i3;
        if ((i4 & 1171) == 1170) {
            if (i7 != 0) {
                function3 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(518298044, i4, -1, "com.wangzan101.mika.capsule.ThreadList (CapsuleChatCard.kt:151)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            GlassBackdrop glassBackdropRememberGlassBackdrop2 = SurfacesKt.rememberGlassBackdrop(composerStartRestartGroup, 0);
            ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localDensity2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            density = (Density) objConsume2;
            reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller2);
                objRememberedValue = compositionScopedCoroutineScopeCanceller2;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(thread.getAnchor(), 0, composerStartRestartGroup, 0, 2);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState2 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                i5 = 2;
                snapshotMutationPolicy = null;
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                i5 = 2;
                snapshotMutationPolicy = null;
            }
            mutableState3 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, i5, snapshotMutationPolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            mutableState4 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            zChanged = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
            capsuleChatCardKt$ThreadList$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                capsuleChatCardKt$ThreadList$1$1RememberedValue = new CapsuleChatCardKt$ThreadList$1$1(lazyListStateRememberLazyListState, mutableState, mutableState2, mutableState3, null);
                composerStartRestartGroup.updateRememberedValue(capsuleChatCardKt$ThreadList$1$1RememberedValue);
            } else {
                capsuleChatCardKt$ThreadList$1$1RememberedValue = new CapsuleChatCardKt$ThreadList$1$1(lazyListStateRememberLazyListState, mutableState, mutableState2, mutableState3, null);
                composerStartRestartGroup.updateRememberedValue(capsuleChatCardKt$ThreadList$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(lazyListStateRememberLazyListState, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) capsuleChatCardKt$ThreadList$1$1RememberedValue, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(lazyListStateRememberLazyListState.getCanScrollForward());
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            State state2 = (State) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            if (ThreadList$lambda$24(mutableState2)) {
                z = false;
            } else {
                z = false;
            }
            threadItem = (ThreadItem) CollectionsKt.getOrNull(thread.getItems(), thread.getAnchor());
            if (threadItem != null) {
                key = threadItem.getKey();
                i6 = 1849434622;
            } else {
                i6 = 1849434622;
                key = null;
            }
            composerStartRestartGroup.startReplaceGroup(i6);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                z2 = false;
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(key, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            } else {
                z2 = false;
            }
            mutableState5 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            zChanged2 = composerStartRestartGroup.changed(key) | composerStartRestartGroup.changed(lazyListStateRememberLazyListState) | composerStartRestartGroup.changedInstance(thread);
            capsuleChatCardKt$ThreadList$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged2) {
                mutableState6 = mutableState;
                capsuleChatCardKt$ThreadList$2$1RememberedValue = new CapsuleChatCardKt$ThreadList$2$1(key, lazyListStateRememberLazyListState, thread, mutableState5, mutableState4, mutableState6, null);
                composerStartRestartGroup.updateRememberedValue(capsuleChatCardKt$ThreadList$2$1RememberedValue);
            } else {
                mutableState6 = mutableState;
                capsuleChatCardKt$ThreadList$2$1RememberedValue = new CapsuleChatCardKt$ThreadList$2$1(key, lazyListStateRememberLazyListState, thread, mutableState5, mutableState4, mutableState6, null);
                composerStartRestartGroup.updateRememberedValue(capsuleChatCardKt$ThreadList$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(key, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) capsuleChatCardKt$ThreadList$2$1RememberedValue, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChanged3 = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (zChanged3) {
                mutableState7 = mutableState6;
                capsuleChatCardKt$ThreadList$3$1 = new CapsuleChatCardKt$ThreadList$3$1(lazyListStateRememberLazyListState, mutableState7, z2);
                composerStartRestartGroup.updateRememberedValue(capsuleChatCardKt$ThreadList$3$1);
            } else {
                mutableState7 = mutableState6;
                capsuleChatCardKt$ThreadList$3$1 = new CapsuleChatCardKt$ThreadList$3$1(lazyListStateRememberLazyListState, mutableState7, z2);
                composerStartRestartGroup.updateRememberedValue(capsuleChatCardKt$ThreadList$3$1);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(lazyListStateRememberLazyListState, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) capsuleChatCardKt$ThreadList$3$1, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-131718335);
            if (thread.getHasEarlier()) {
                Integer numValueOf2 = Integer.valueOf(thread.getItems().size());
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                boolean zChanged6 = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
                if ((r32 & 896) != 256) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                z7 = zChanged6 | z6;
                capsuleChatCardKt$ThreadList$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z7) {
                    capsuleChatCardKt$ThreadList$4$1RememberedValue = new CapsuleChatCardKt$ThreadList$4$1(actions, lazyListStateRememberLazyListState, z2);
                    composerStartRestartGroup.updateRememberedValue(capsuleChatCardKt$ThreadList$4$1RememberedValue);
                } else {
                    capsuleChatCardKt$ThreadList$4$1RememberedValue = new CapsuleChatCardKt$ThreadList$4$1(actions, lazyListStateRememberLazyListState, z2);
                    composerStartRestartGroup.updateRememberedValue(capsuleChatCardKt$ThreadList$4$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(numValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) capsuleChatCardKt$ThreadList$4$1RememberedValue, composerStartRestartGroup, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, z2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default2);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            Modifier modifierGlassSource2 = SurfacesKt.glassSource(SizeKt.fillMaxSize$default(TestTagKt.testTag(Modifier.INSTANCE, "capsule-thread"), 0.0f, 1, null), glassBackdropRememberGlassBackdrop2);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(thread);
            if ((r32 & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean zChanged7 = zChangedInstance3 | z3 | composerStartRestartGroup.changed(colors);
            if ((r32 & 7168) == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = zChanged7 | z4;
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (z5) {
                function4 = function3;
                objRememberedValue8 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleChatCardKt.ThreadList$lambda$50$lambda$47$lambda$46(thread, function4, colors, str, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            } else {
                function4 = function3;
                objRememberedValue8 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleChatCardKt.ThreadList$lambda$50$lambda$47$lambda$46(thread, function4, colors, str, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            Function1 function5 = (Function1) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            LazyDslKt.LazyColumn(modifierGlassSource2, lazyListStateRememberLazyListState, null, false, null, null, null, false, function5, composer2, 0, 252);
            composer2.startReplaceGroup(-1224400529);
            zChangedInstance = composer2.changedInstance(coroutineScope) | composer2.changed(lazyListStateRememberLazyListState) | composer2.changed(density) | composer2.changed(reduceMotion);
            objRememberedValue9 = composer2.rememberedValue();
            if (!zChangedInstance) {
                final MutableState mutableState9 = mutableState7;
                objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CapsuleChatCardKt.ThreadList$lambda$50$lambda$49$lambda$48(coroutineScope, mutableState4, mutableState9, lazyListStateRememberLazyListState, density, reduceMotion, mutableState3);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue9);
            } else {
                final MutableState mutableState10 = mutableState7;
                objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CapsuleChatCardKt.ThreadList$lambda$50$lambda$49$lambda$48(coroutineScope, mutableState4, mutableState10, lazyListStateRememberLazyListState, density, reduceMotion, mutableState3);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue9);
            }
            composer2.endReplaceGroup();
            ScrollToBottomKt.m9164ScrollToBottomButton1tP8Re8(z, (Function0) objRememberedValue9, PaddingKt.m687paddingqDBjuR0$default(boxScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), 0.0f, 0.0f, Dp.m6302constructorimpl(4), Dp.m6302constructorimpl(6), 3, null), glassBackdropRememberGlassBackdrop2, reduceMotion, CapsuleInputRowKt.getKeySize(), Dp.m6302constructorimpl(18), "capsule-scroll-to-bottom", composer2, 14352384, 0);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function3 = function4;
        } else {
            if (i7 != 0) {
                function3 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(518298044, i4, -1, "com.wangzan101.mika.capsule.ThreadList (CapsuleChatCard.kt:151)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            GlassBackdrop glassBackdropRememberGlassBackdrop3 = SurfacesKt.rememberGlassBackdrop(composerStartRestartGroup, 0);
            ProvidableCompositionLocal<Density> localDensity3 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localDensity3);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            density = (Density) objConsume3;
            reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller3);
                objRememberedValue = compositionScopedCoroutineScopeCanceller3;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(thread.getAnchor(), 0, composerStartRestartGroup, 0, 2);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState2 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                i5 = 2;
                snapshotMutationPolicy = null;
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                i5 = 2;
                snapshotMutationPolicy = null;
            }
            mutableState3 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, i5, snapshotMutationPolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            mutableState4 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            zChanged = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
            capsuleChatCardKt$ThreadList$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                capsuleChatCardKt$ThreadList$1$1RememberedValue = new CapsuleChatCardKt$ThreadList$1$1(lazyListStateRememberLazyListState, mutableState, mutableState2, mutableState3, null);
                composerStartRestartGroup.updateRememberedValue(capsuleChatCardKt$ThreadList$1$1RememberedValue);
            } else {
                capsuleChatCardKt$ThreadList$1$1RememberedValue = new CapsuleChatCardKt$ThreadList$1$1(lazyListStateRememberLazyListState, mutableState, mutableState2, mutableState3, null);
                composerStartRestartGroup.updateRememberedValue(capsuleChatCardKt$ThreadList$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(lazyListStateRememberLazyListState, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) capsuleChatCardKt$ThreadList$1$1RememberedValue, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(lazyListStateRememberLazyListState.getCanScrollForward());
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            State state3 = (State) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            if (ThreadList$lambda$24(mutableState2)) {
                z = false;
            } else {
                z = false;
            }
            threadItem = (ThreadItem) CollectionsKt.getOrNull(thread.getItems(), thread.getAnchor());
            if (threadItem != null) {
                key = threadItem.getKey();
                i6 = 1849434622;
            } else {
                i6 = 1849434622;
                key = null;
            }
            composerStartRestartGroup.startReplaceGroup(i6);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                z2 = false;
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(key, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            } else {
                z2 = false;
            }
            mutableState5 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            zChanged2 = composerStartRestartGroup.changed(key) | composerStartRestartGroup.changed(lazyListStateRememberLazyListState) | composerStartRestartGroup.changedInstance(thread);
            capsuleChatCardKt$ThreadList$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged2) {
                mutableState6 = mutableState;
                capsuleChatCardKt$ThreadList$2$1RememberedValue = new CapsuleChatCardKt$ThreadList$2$1(key, lazyListStateRememberLazyListState, thread, mutableState5, mutableState4, mutableState6, null);
                composerStartRestartGroup.updateRememberedValue(capsuleChatCardKt$ThreadList$2$1RememberedValue);
            } else {
                mutableState6 = mutableState;
                capsuleChatCardKt$ThreadList$2$1RememberedValue = new CapsuleChatCardKt$ThreadList$2$1(key, lazyListStateRememberLazyListState, thread, mutableState5, mutableState4, mutableState6, null);
                composerStartRestartGroup.updateRememberedValue(capsuleChatCardKt$ThreadList$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(key, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) capsuleChatCardKt$ThreadList$2$1RememberedValue, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChanged3 = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
            Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (zChanged3) {
                mutableState7 = mutableState6;
                capsuleChatCardKt$ThreadList$3$1 = new CapsuleChatCardKt$ThreadList$3$1(lazyListStateRememberLazyListState, mutableState7, z2);
                composerStartRestartGroup.updateRememberedValue(capsuleChatCardKt$ThreadList$3$1);
            } else {
                mutableState7 = mutableState6;
                capsuleChatCardKt$ThreadList$3$1 = new CapsuleChatCardKt$ThreadList$3$1(lazyListStateRememberLazyListState, mutableState7, z2);
                composerStartRestartGroup.updateRememberedValue(capsuleChatCardKt$ThreadList$3$1);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(lazyListStateRememberLazyListState, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) capsuleChatCardKt$ThreadList$3$1, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-131718335);
            if (thread.getHasEarlier()) {
                Integer numValueOf3 = Integer.valueOf(thread.getItems().size());
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                boolean zChanged8 = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
                if ((r32 & 896) != 256) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                z7 = zChanged8 | z6;
                capsuleChatCardKt$ThreadList$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z7) {
                    capsuleChatCardKt$ThreadList$4$1RememberedValue = new CapsuleChatCardKt$ThreadList$4$1(actions, lazyListStateRememberLazyListState, z2);
                    composerStartRestartGroup.updateRememberedValue(capsuleChatCardKt$ThreadList$4$1RememberedValue);
                } else {
                    capsuleChatCardKt$ThreadList$4$1RememberedValue = new CapsuleChatCardKt$ThreadList$4$1(actions, lazyListStateRememberLazyListState, z2);
                    composerStartRestartGroup.updateRememberedValue(capsuleChatCardKt$ThreadList$4$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(numValueOf3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) capsuleChatCardKt$ThreadList$4$1RememberedValue, composerStartRestartGroup, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierFillMaxSize$default3 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, z2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default3);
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
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            Modifier modifierGlassSource3 = SurfacesKt.glassSource(SizeKt.fillMaxSize$default(TestTagKt.testTag(Modifier.INSTANCE, "capsule-thread"), 0.0f, 1, null), glassBackdropRememberGlassBackdrop3);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(thread);
            if ((r32 & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean zChanged9 = zChangedInstance4 | z3 | composerStartRestartGroup.changed(colors);
            if ((r32 & 7168) == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = zChanged9 | z4;
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (z5) {
                function4 = function3;
                objRememberedValue8 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleChatCardKt.ThreadList$lambda$50$lambda$47$lambda$46(thread, function4, colors, str, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            } else {
                function4 = function3;
                objRememberedValue8 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleChatCardKt.ThreadList$lambda$50$lambda$47$lambda$46(thread, function4, colors, str, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            Function1 function6 = (Function1) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            LazyDslKt.LazyColumn(modifierGlassSource3, lazyListStateRememberLazyListState, null, false, null, null, null, false, function6, composer2, 0, 252);
            composer2.startReplaceGroup(-1224400529);
            zChangedInstance = composer2.changedInstance(coroutineScope) | composer2.changed(lazyListStateRememberLazyListState) | composer2.changed(density) | composer2.changed(reduceMotion);
            objRememberedValue9 = composer2.rememberedValue();
            if (!zChangedInstance) {
                final MutableState mutableState11 = mutableState7;
                objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CapsuleChatCardKt.ThreadList$lambda$50$lambda$49$lambda$48(coroutineScope, mutableState4, mutableState11, lazyListStateRememberLazyListState, density, reduceMotion, mutableState3);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue9);
            } else {
                final MutableState mutableState12 = mutableState7;
                objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CapsuleChatCardKt.ThreadList$lambda$50$lambda$49$lambda$48(coroutineScope, mutableState4, mutableState12, lazyListStateRememberLazyListState, density, reduceMotion, mutableState3);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue9);
            }
            composer2.endReplaceGroup();
            ScrollToBottomKt.m9164ScrollToBottomButton1tP8Re8(z, (Function0) objRememberedValue9, PaddingKt.m687paddingqDBjuR0$default(boxScopeInstance3.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), 0.0f, 0.0f, Dp.m6302constructorimpl(4), Dp.m6302constructorimpl(6), 3, null), glassBackdropRememberGlassBackdrop3, reduceMotion, CapsuleInputRowKt.getKeySize(), Dp.m6302constructorimpl(18), "capsule-scroll-to-bottom", composer2, 14352384, 0);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function3 = function4;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleChatCardKt.ThreadList$lambda$51(thread, str, actions, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ThreadList$lambda$21(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ThreadList$lambda$22(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean ThreadList$lambda$24(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ThreadList$lambda$25(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ThreadList$lambda$27(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ThreadList$lambda$28(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Job ThreadList$lambda$30(MutableState<Job> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ThreadList$lambda$37(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThreadList$lambda$50$lambda$47$lambda$46(ChatThread chatThread, final Function2 function2, final MikaColors mikaColors, final String str, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<ThreadItem> items = chatThread.getItems();
        final Function1 function1 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CapsuleChatCardKt.ThreadList$lambda$50$lambda$47$lambda$46$lambda$42((ThreadItem) obj);
            }
        };
        final CapsuleChatCardKt$ThreadList$lambda$50$lambda$47$lambda$46$$inlined$items$default$1 capsuleChatCardKt$ThreadList$lambda$50$lambda$47$lambda$46$$inlined$items$default$1 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$ThreadList$lambda$50$lambda$47$lambda$46$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(ThreadItem threadItem) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((ThreadItem) obj);
            }
        };
        LazyColumn.items(items.size(), new Function1<Integer, Object>() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$ThreadList$lambda$50$lambda$47$lambda$46$$inlined$items$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return function1.invoke(items.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$ThreadList$lambda$50$lambda$47$lambda$46$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return capsuleChatCardKt$ThreadList$lambda$50$lambda$47$lambda$46$$inlined$items$default$1.invoke(items.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$ThreadList$lambda$50$lambda$47$lambda$46$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "C152@7074L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if ((i3 & 147) == 146 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-632812321, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                }
                final ThreadItem threadItem = (ThreadItem) items.get(i);
                composer.startReplaceGroup(878794584);
                if (threadItem instanceof ThreadItem.User) {
                    composer.startReplaceGroup(-1357122361);
                    Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(6), 0.0f, Dp.m6302constructorimpl(8), 5, null);
                    Alignment centerEnd = Alignment.INSTANCE.getCenterEnd();
                    final String str2 = str;
                    final MikaColors mikaColors2 = mikaColors;
                    BoxWithConstraintsKt.BoxWithConstraints(modifierM687paddingqDBjuR0$default, centerEnd, false, ComposableLambdaKt.rememberComposableLambda(1283552663, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$ThreadList$5$1$1$2$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, Integer num) {
                            invoke(boxWithConstraintsScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(BoxWithConstraintsScope BoxWithConstraints, Composer composer2, int i4) {
                            int i5;
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i4 & 6) == 0) {
                                i5 = i4 | (composer2.changed(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i5 = i4;
                            }
                            if ((i5 & 19) == 18 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1283552663, i5, -1, "com.wangzan101.mika.capsule.ThreadList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CapsuleChatCard.kt:202)");
                            }
                            final float fMo592getMaxWidthD9Ej5fM = BoxWithConstraints.mo592getMaxWidthD9Ej5fM();
                            Alignment.Horizontal end = Alignment.INSTANCE.getEnd();
                            String str3 = str2;
                            ThreadItem threadItem2 = threadItem;
                            final MikaColors mikaColors3 = mikaColors2;
                            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Modifier.Companion companion = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), end, composer2, 48);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, companion);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer2);
                            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            ThreadItem.User user = (ThreadItem.User) threadItem2;
                            ScreenMessageKt.m7483UserMessageTN_CM5M(str3, user.getText(), CapsuleChatCardKt.ThreadThumbWidth, null, ComposableLambdaKt.rememberComposableLambda(428969635, true, new Function3<String, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$ThreadList$5$1$1$2$1$1$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(String str4, Composer composer3, Integer num) {
                                    invoke(str4, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(String text, Composer composer3, int i6) {
                                    int i7;
                                    Intrinsics.checkNotNullParameter(text, "text");
                                    if ((i6 & 6) == 0) {
                                        i7 = i6 | (composer3.changed(text) ? 4 : 2);
                                    } else {
                                        i7 = i6;
                                    }
                                    if ((i7 & 19) == 18 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(428969635, i7, -1, "com.wangzan101.mika.capsule.ThreadList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CapsuleChatCard.kt:205)");
                                    }
                                    TextKt.m2375Text4IGK_g(text, PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(SizeKt.m735widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(fMo592getMaxWidthD9Ej5fM * 0.8f), 1, null), mikaColors3.getAccent(), CapsuleCardContentKt.getBubbleShape()), Dp.m6302constructorimpl(11), Dp.m6302constructorimpl(7)), mikaColors3.getOnAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, CapsuleCardContentKt.getBody(), composer3, i7 & 14, 1572864, 65528);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, 24960, 8);
                            String note = user.getNote();
                            composer2.startReplaceGroup(1484110392);
                            if (note != null) {
                                TextKt.m2375Text4IGK_g(note, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), Dp.m6302constructorimpl(4), 0.0f, 9, null), mikaColors3.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, CapsuleCardContentKt.getSub(), composer2, 48, 1572864, 65528);
                            }
                            composer2.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 3126, 4);
                    composer.endReplaceGroup();
                } else if (threadItem instanceof ThreadItem.Note) {
                    composer.startReplaceGroup(879823349);
                    ThreadItem.Note note = (ThreadItem.Note) threadItem;
                    String text = note.getText();
                    Modifier modifierM687paddingqDBjuR0$default2 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(4), 7, null);
                    TextStyle sub = CapsuleCardContentKt.getSub();
                    boolean needsYou = note.getKind().getNeedsYou();
                    MikaColors mikaColors3 = mikaColors;
                    TextKt.m2375Text4IGK_g(text, modifierM687paddingqDBjuR0$default2, needsYou ? mikaColors3.getWarn() : mikaColors3.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, sub, composer, 48, 1575984, 55288);
                    composer.endReplaceGroup();
                } else {
                    if (!(threadItem instanceof ThreadItem.Answer)) {
                        composer.startReplaceGroup(-1357125109);
                        composer.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer.startReplaceGroup(-1357080766);
                    ThreadItem.Answer answer = (ThreadItem.Answer) threadItem;
                    if (!answer.getCut()) {
                        composer.startReplaceGroup(880171696);
                        String text2 = answer.getText();
                        TextStyle body = CapsuleCardContentKt.getBody();
                        MarkdownTextKt.MarkdownText(text2, body.m5813copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m5737getColor0d7_KjU() : mikaColors.getInk(), (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null), PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(8), 7, null), answer.getStreaming(), false, composer, 384, 16);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(-1357074752);
                        Modifier modifierM687paddingqDBjuR0$default3 = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(8), 7, null);
                        ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM687paddingqDBjuR0$default3);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer.startReusableNode();
                        if (composer.getInserting()) {
                            composer.createNode(constructor);
                        } else {
                            composer.useNode();
                        }
                        Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer);
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        String text3 = answer.getText();
                        TextStyle body2 = CapsuleCardContentKt.getBody();
                        MarkdownTextKt.MarkdownText(text3, body2.m5813copyp1EtxEg((16777183 & 1) != 0 ? body2.spanStyle.m5737getColor0d7_KjU() : mikaColors.getInk2(), (16777183 & 2) != 0 ? body2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body2.platformStyle : null, (16777183 & 1048576) != 0 ? body2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body2.paragraphStyle.getTextMotion() : null), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, false, composer, 3456, 16);
                        TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.steer_interrupted_reply, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, CapsuleCardContentKt.getSub(), composer, 48, 1572864, 65528);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        composer.endReplaceGroup();
                    }
                    composer.endReplaceGroup();
                }
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        if (function2 != null) {
            LazyListScope.item$default(LazyColumn, FOOTER_KEY, null, ComposableLambdaKt.composableLambdaInstance(-933173060, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$ThreadList$5$1$1$3$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-933173060, i, -1, "com.wangzan101.mika.capsule.ThreadList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CapsuleChatCard.kt:230)");
                    }
                    function2.invoke(composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object ThreadList$lambda$50$lambda$47$lambda$46$lambda$42(ThreadItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThreadList$lambda$50$lambda$49$lambda$48(CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, LazyListState lazyListState, Density density, boolean z, MutableState mutableState3) {
        Job jobThreadList$lambda$30 = ThreadList$lambda$30(mutableState);
        if (jobThreadList$lambda$30 != null) {
            Job.DefaultImpls.cancel$default(jobThreadList$lambda$30, (CancellationException) null, 1, (Object) null);
        }
        ThreadList$lambda$22(mutableState2, true);
        mutableState.setValue(BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CapsuleChatCardKt$ThreadList$5$2$1$1(lazyListState, density, z, mutableState3, mutableState2, null), 3, null));
        return Unit.INSTANCE;
    }

    private static final boolean ThreadList$lambda$35(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
