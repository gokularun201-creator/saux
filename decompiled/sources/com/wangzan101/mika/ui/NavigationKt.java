package com.wangzan101.mika.ui;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Modifier;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.ui.theme.MikaTheme;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: Navigation.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a]\u0010\u0005\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00072\u0006\u0010\b\u001a\u0002H\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\r2\"\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u00020\u00060\u000f¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"rememberNavStack", "Lcom/wangzan101/mika/ui/NavStack;", "first", "Lcom/wangzan101/mika/ui/Route;", "(Lcom/wangzan101/mika/ui/Route;Landroidx/compose/runtime/Composer;II)Lcom/wangzan101/mika/ui/NavStack;", "NavSlide", "", ExifInterface.GPS_DIRECTION_TRUE, "targetState", "depth", "Lkotlin/Function1;", "", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Lkotlin/Function2;", "Landroidx/compose/animation/AnimatedContentScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class NavigationKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int NavSlide$lambda$7$lambda$6$lambda$2(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int NavSlide$lambda$7$lambda$6$lambda$5(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavSlide$lambda$8(Object obj, Function1 function1, Modifier modifier, Function4 function4, int i, int i2, Composer composer, int i3) {
        NavSlide(obj, function1, modifier, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final NavStack rememberNavStack(final Route route, Composer composer, int i, int i2) {
        composer.startReplaceGroup(1824597025);
        boolean z = true;
        if ((i2 & 1) != 0) {
            route = Route.Chat;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1824597025, i, -1, "com.wangzan101.mika.ui.rememberNavStack (Navigation.kt:119)");
        }
        Object[] objArr = new Object[0];
        Saver<NavStack, ArrayList<String>> saver = NavStack.INSTANCE.getSaver();
        composer.startReplaceGroup(5004770);
        if ((((i & 14) ^ 6) <= 4 || !composer.changed(route.ordinal())) && (i & 6) != 4) {
            z = false;
        }
        Object objRememberedValue = composer.rememberedValue();
        if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.NavigationKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return NavigationKt.rememberNavStack$lambda$1$lambda$0(route);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        NavStack navStack = (NavStack) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) saver, (String) null, (Function0) objRememberedValue, composer, 0, 4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return navStack;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavStack rememberNavStack$lambda$1$lambda$0(Route route) {
        return new NavStack(CollectionsKt.listOf(route), false, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0081  */
    /* JADX WARN: Code duplicated, block: B:45:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x009c  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:77:0x011d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0127  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    public static final <T> void NavSlide(final T t, final Function1<? super T, Integer> depth, Modifier modifier, final Function4<? super AnimatedContentScope, ? super T, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Modifier modifier3;
        final boolean reduceMotion;
        boolean z;
        boolean z2;
        int i5;
        boolean z3;
        Object objRememberedValue;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(depth, "depth");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1200525614);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? composerStartRestartGroup.changed(t) : composerStartRestartGroup.changedInstance(t) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(depth) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            if ((i2 & 8) != 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changedInstance(content)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i3 |= i4;
            }
            if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1200525614, i3, -1, "com.wangzan101.mika.ui.NavSlide (Navigation.kt:139)");
                }
                reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                boolean zChanged = composerStartRestartGroup.changed(reduceMotion);
                z = false;
                if ((i3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z4 = zChanged | z2;
                i5 = i3 & 14;
                if (i5 != 4 || ((i3 & 8) != 0 && composerStartRestartGroup.changedInstance(t))) {
                    z = true;
                }
                z3 = z4 | z;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z3 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.ui.NavigationKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return NavigationKt.NavSlide$lambda$7$lambda$6(reduceMotion, depth, t, (AnimatedContentTransitionScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                AnimatedContentKt.AnimatedContent(t, modifier3, (Function1) objRememberedValue, null, "nav-slide", null, content, composerStartRestartGroup, (i3 & 8) | CpioConstants.C_ISBLK | i5 | ((i3 >> 3) & 112) | ((i3 << 9) & 3670016), 40);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier4 = modifier3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier4 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.NavigationKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NavigationKt.NavSlide$lambda$8(t, depth, modifier4, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            if (composerStartRestartGroup.changedInstance(content)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i3 |= i4;
        }
        if ((i3 & 1171) == 1170) {
            if (i6 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1200525614, i3, -1, "com.wangzan101.mika.ui.NavSlide (Navigation.kt:139)");
            }
            reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChanged2 = composerStartRestartGroup.changed(reduceMotion);
            z = false;
            if ((i3 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z5 = zChanged2 | z2;
            i5 = i3 & 14;
            if (i5 != 4) {
                z = true;
            } else {
                z = true;
            }
            z3 = z5 | z;
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z3) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.ui.NavigationKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NavigationKt.NavSlide$lambda$7$lambda$6(reduceMotion, depth, t, (AnimatedContentTransitionScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.ui.NavigationKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NavigationKt.NavSlide$lambda$7$lambda$6(reduceMotion, depth, t, (AnimatedContentTransitionScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            AnimatedContentKt.AnimatedContent(t, modifier3, (Function1) objRememberedValue, null, "nav-slide", null, content, composerStartRestartGroup, (i3 & 8) | CpioConstants.C_ISBLK | i5 | ((i3 >> 3) & 112) | ((i3 << 9) & 3670016), 40);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
        } else {
            if (i6 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1200525614, i3, -1, "com.wangzan101.mika.ui.NavSlide (Navigation.kt:139)");
            }
            reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChanged3 = composerStartRestartGroup.changed(reduceMotion);
            z = false;
            if ((i3 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z6 = zChanged3 | z2;
            i5 = i3 & 14;
            if (i5 != 4) {
                z = true;
            } else {
                z = true;
            }
            z3 = z6 | z;
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z3) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.ui.NavigationKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NavigationKt.NavSlide$lambda$7$lambda$6(reduceMotion, depth, t, (AnimatedContentTransitionScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.ui.NavigationKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NavigationKt.NavSlide$lambda$7$lambda$6(reduceMotion, depth, t, (AnimatedContentTransitionScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            AnimatedContentKt.AnimatedContent(t, modifier3, (Function1) objRememberedValue, null, "nav-slide", null, content, composerStartRestartGroup, (i3 & 8) | CpioConstants.C_ISBLK | i5 | ((i3 >> 3) & 112) | ((i3 << 9) & 3670016), 40);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.NavigationKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NavigationKt.NavSlide$lambda$8(t, depth, modifier4, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentTransform NavSlide$lambda$7$lambda$6(boolean z, Function1 function1, Object obj, AnimatedContentTransitionScope AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        if (z) {
            return AnimatedContentKt.togetherWith(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.snap$default(0, 1, null), 0.0f, 2, null), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.snap$default(0, 1, null), 0.0f, 2, null));
        }
        TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(NavAnim.MS, 0, NavAnim.INSTANCE.getEASE(), 2, null);
        if (((Number) function1.invoke(obj)).intValue() >= ((Number) function1.invoke(AnimatedContent.getInitialState())).intValue()) {
            TweenSpec tweenSpec = tweenSpecTween$default;
            return AnimatedContentKt.togetherWith(EnterExitTransitionKt.slideInHorizontally(tweenSpec, new Function1() { // from class: com.wangzan101.mika.ui.NavigationKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Integer.valueOf(NavigationKt.NavSlide$lambda$7$lambda$6$lambda$2(((Integer) obj2).intValue()));
                }
            }), EnterExitTransitionKt.slideOutHorizontally(tweenSpec, new Function1() { // from class: com.wangzan101.mika.ui.NavigationKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Integer.valueOf(NavigationKt.NavSlide$lambda$7$lambda$6$lambda$3(((Integer) obj2).intValue()));
                }
            }));
        }
        TweenSpec tweenSpec2 = tweenSpecTween$default;
        return AnimatedContentKt.togetherWith(EnterExitTransitionKt.slideInHorizontally(tweenSpec2, new Function1() { // from class: com.wangzan101.mika.ui.NavigationKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Integer.valueOf(NavigationKt.NavSlide$lambda$7$lambda$6$lambda$4(((Integer) obj2).intValue()));
            }
        }), EnterExitTransitionKt.slideOutHorizontally(tweenSpec2, new Function1() { // from class: com.wangzan101.mika.ui.NavigationKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Integer.valueOf(NavigationKt.NavSlide$lambda$7$lambda$6$lambda$5(((Integer) obj2).intValue()));
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int NavSlide$lambda$7$lambda$6$lambda$3(int i) {
        return (-i) / 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int NavSlide$lambda$7$lambda$6$lambda$4(int i) {
        return (-i) / 4;
    }
}
