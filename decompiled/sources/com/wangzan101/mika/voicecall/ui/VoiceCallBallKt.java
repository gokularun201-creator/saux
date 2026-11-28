package com.wangzan101.mika.voicecall.ui;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.ui.theme.MikaTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: VoiceCallBall.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\u001aQ\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u008e\u0002"}, d2 = {"NearColor", "Landroidx/compose/ui/graphics/Color;", "J", "FarColor", "CAMERA", "", "DEFAULT_DOT_RADIUS", "VOICE_WAVE_LEVEL", "VoiceCallBall", "", "shape", "Lcom/wangzan101/mika/voicecall/ui/VoiceCallShape;", "level", "modifier", "Landroidx/compose/ui/Modifier;", "dotCount", "", "dotRadius", "near", "far", "VoiceCallBall-WMdw5o4", "(Lcom/wangzan101/mika/voicecall/ui/VoiceCallShape;FLandroidx/compose/ui/Modifier;IFJJLandroidx/compose/runtime/Composer;II)V", "app_release", "timeNanos", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VoiceCallBallKt {
    private static final float CAMERA = 3.4f;
    private static final float DEFAULT_DOT_RADIUS = 0.023f;
    public static final float VOICE_WAVE_LEVEL = 0.04f;
    private static final long NearColor = ColorKt.Color(4287560447L);
    private static final long FarColor = ColorKt.Color(4279384690L);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCallBall_WMdw5o4$lambda$7(VoiceCallShape voiceCallShape, float f, Modifier modifier, int i, float f2, long j, long j2, int i2, int i3, Composer composer, int i4) {
        m9433VoiceCallBallWMdw5o4(voiceCallShape, f, modifier, i, f2, j, j2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0142  */
    /* JADX WARN: Code duplicated, block: B:101:0x0144  */
    /* JADX WARN: Code duplicated, block: B:104:0x014b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0153  */
    /* JADX WARN: Code duplicated, block: B:109:0x0172  */
    /* JADX WARN: Code duplicated, block: B:112:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:117:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:118:0x01de  */
    /* JADX WARN: Code duplicated, block: B:121:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:122:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:125:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:126:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:129:0x0202  */
    /* JADX WARN: Code duplicated, block: B:130:0x0204  */
    /* JADX WARN: Code duplicated, block: B:133:0x020d  */
    /* JADX WARN: Code duplicated, block: B:136:0x0215  */
    /* JADX WARN: Code duplicated, block: B:140:0x0225  */
    /* JADX WARN: Code duplicated, block: B:143:0x0255  */
    /* JADX WARN: Code duplicated, block: B:147:0x0266  */
    /* JADX WARN: Code duplicated, block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0087  */
    /* JADX WARN: Code duplicated, block: B:48:0x008a  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0096  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:84:0x0103  */
    /* JADX WARN: Code duplicated, block: B:86:0x0107  */
    /* JADX WARN: Code duplicated, block: B:88:0x010c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0112  */
    /* JADX WARN: Code duplicated, block: B:91:0x0117  */
    /* JADX WARN: Code duplicated, block: B:93:0x011b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0120  */
    /* JADX WARN: Code duplicated, block: B:97:0x0128  */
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
    /* JADX INFO: renamed from: VoiceCallBall-WMdw5o4, reason: not valid java name */
    public static final void m9433VoiceCallBallWMdw5o4(final VoiceCallShape shape, final float f, Modifier modifier, int i, float f2, long j, long j2, Composer composer, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        float f3;
        int i9;
        int i10;
        long j3;
        int i11;
        int i12;
        long j4;
        int i13;
        Modifier modifier2;
        long j5;
        long j6;
        final boolean reduceMotion;
        boolean z;
        Object objRememberedValue;
        final DotBall dotBall;
        Object objRememberedValue2;
        final MutableLongState mutableLongState;
        LifecycleOwner lifecycleOwner;
        boolean zChanged;
        VoiceCallBallKt$VoiceCallBall$1$1 voiceCallBallKt$VoiceCallBall$1$1RememberedValue;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Object objRememberedValue3;
        final Modifier modifier3;
        final float f4;
        final int i14;
        final long j7;
        final long j8;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(shape, "shape");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1123321052);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(shape.ordinal()) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(f) ? 32 : 16;
        }
        int i15 = i3 & 4;
        if (i15 == 0) {
            if ((i2 & 384) == 0) {
                i4 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    i6 = i;
                    if (composerStartRestartGroup.changed(i6)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i4 |= i7;
                }
                i8 = i3 & 16;
                if (i8 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        f3 = f2;
                        if (composerStartRestartGroup.changed(f3)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i4 |= i9;
                    }
                    i10 = i3 & 32;
                    if (i10 != 0) {
                        i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        j3 = j;
                    } else {
                        j3 = j;
                        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            if (composerStartRestartGroup.changed(j3)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i4 |= i11;
                        }
                    }
                    i12 = i3 & 64;
                    if (i12 != 0) {
                        i4 |= 1572864;
                        j4 = j2;
                    } else {
                        j4 = j2;
                        if ((i2 & 1572864) == 0) {
                            if (composerStartRestartGroup.changed(j4)) {
                                i13 = 1048576;
                            } else {
                                i13 = 524288;
                            }
                            i4 |= i13;
                        }
                    }
                    if ((i4 & 599187) == 599186 || !composerStartRestartGroup.getSkipping()) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i5 != 0) {
                            i6 = 340;
                        }
                        if (i8 != 0) {
                            f3 = 0.023f;
                        }
                        if (i10 != 0) {
                            j5 = NearColor;
                        } else {
                            j5 = j3;
                        }
                        if (i12 != 0) {
                            j6 = FarColor;
                        } else {
                            j6 = j4;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1123321052, i4, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallBall (VoiceCallBall.kt:54)");
                        }
                        reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        if ((i4 & 7168) == 2048) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new DotBall(i6);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        dotBall = (DotBall) objRememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = SnapshotLongStateKt.mutableLongStateOf(0L);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        mutableLongState = (MutableLongState) objRememberedValue2;
                        composerStartRestartGroup.endReplaceGroup();
                        ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume = composerStartRestartGroup.consume(localLifecycleOwner);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        lifecycleOwner = (LifecycleOwner) objConsume;
                        Boolean boolValueOf = Boolean.valueOf(reduceMotion);
                        composerStartRestartGroup.startReplaceGroup(-1746271574);
                        zChanged = composerStartRestartGroup.changed(reduceMotion) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                        voiceCallBallKt$VoiceCallBall$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (zChanged || voiceCallBallKt$VoiceCallBall$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                            composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        EffectsKt.LaunchedEffect(lifecycleOwner, boolValueOf, (Function2) voiceCallBallKt$VoiceCallBall$1$1RememberedValue, composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceGroup(-1224400529);
                        boolean zChangedInstance = composerStartRestartGroup.changedInstance(dotBall);
                        if ((i4 & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z7 = zChangedInstance | z2;
                        if ((i4 & 112) == 32) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        boolean zChanged2 = z7 | z3 | composerStartRestartGroup.changed(reduceMotion);
                        if ((57344 & i4) == 16384) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        boolean z8 = zChanged2 | z4;
                        if ((458752 & i4) == 131072) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        z6 = z8 | z5 | ((3670016 & i4) == 1048576);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (z6 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            final float f5 = f3;
                            final long j9 = j5;
                            final long j10 = j6;
                            Function1 function1 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f5, j9, j10, mutableLongState, (DrawScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(function1);
                            objRememberedValue3 = function1;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        int i16 = (i4 >> 6) & 14;
                        Modifier modifier4 = modifier2;
                        CanvasKt.Canvas(modifier4, (Function1) objRememberedValue3, composerStartRestartGroup, i16);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier4;
                        f4 = f3;
                        i14 = i6;
                        j7 = j5;
                        j8 = j6;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier3 = modifier;
                        j7 = j3;
                        long j11 = j4;
                        i14 = i6;
                        j8 = j11;
                        f4 = f3;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$7(shape, f, modifier3, i14, f4, j7, j8, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                f3 = f2;
                i10 = i3 & 32;
                if (i10 != 0) {
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    j3 = j;
                } else {
                    j3 = j;
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changed(j3)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i4 |= i11;
                    }
                }
                i12 = i3 & 64;
                if (i12 != 0) {
                    i4 |= 1572864;
                    j4 = j2;
                } else {
                    j4 = j2;
                    if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(j4)) {
                            i13 = 1048576;
                        } else {
                            i13 = 524288;
                        }
                        i4 |= i13;
                    }
                }
                if ((i4 & 599187) == 599186) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i5 != 0) {
                        i6 = 340;
                    }
                    if (i8 != 0) {
                        f3 = 0.023f;
                    }
                    if (i10 != 0) {
                        j5 = NearColor;
                    } else {
                        j5 = j3;
                    }
                    if (i12 != 0) {
                        j6 = FarColor;
                    } else {
                        j6 = j4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1123321052, i4, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallBall (VoiceCallBall.kt:54)");
                    }
                    reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    if ((i4 & 7168) == 2048) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = new DotBall(i6);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new DotBall(i6);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    dotBall = (DotBall) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotLongStateKt.mutableLongStateOf(0L);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableLongState = (MutableLongState) objRememberedValue2;
                    composerStartRestartGroup.endReplaceGroup();
                    ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner2 = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(localLifecycleOwner2);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    lifecycleOwner = (LifecycleOwner) objConsume2;
                    Boolean boolValueOf2 = Boolean.valueOf(reduceMotion);
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    zChanged = composerStartRestartGroup.changed(reduceMotion) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                    voiceCallBallKt$VoiceCallBall$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                        composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                    } else {
                        voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                        composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(lifecycleOwner, boolValueOf2, (Function2) voiceCallBallKt$VoiceCallBall$1$1RememberedValue, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(dotBall);
                    if ((i4 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z9 = zChangedInstance2 | z2;
                    if ((i4 & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean zChanged3 = z9 | z3 | composerStartRestartGroup.changed(reduceMotion);
                    if ((57344 & i4) == 16384) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z10 = zChanged3 | z4;
                    if ((458752 & i4) == 131072) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z10 | z5 | ((3670016 & i4) == 1048576);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (z6) {
                        final float f6 = f3;
                        final long j12 = j5;
                        final long j13 = j6;
                        Function1 function2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f6, j12, j13, mutableLongState, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function2);
                        objRememberedValue3 = function2;
                    } else {
                        final float f7 = f3;
                        final long j14 = j5;
                        final long j15 = j6;
                        Function1 function3 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f7, j14, j15, mutableLongState, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function3);
                        objRememberedValue3 = function3;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    int i17 = (i4 >> 6) & 14;
                    Modifier modifier5 = modifier2;
                    CanvasKt.Canvas(modifier5, (Function1) objRememberedValue3, composerStartRestartGroup, i17);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier5;
                    f4 = f3;
                    i14 = i6;
                    j7 = j5;
                    j8 = j6;
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i5 != 0) {
                        i6 = 340;
                    }
                    if (i8 != 0) {
                        f3 = 0.023f;
                    }
                    if (i10 != 0) {
                        j5 = NearColor;
                    } else {
                        j5 = j3;
                    }
                    if (i12 != 0) {
                        j6 = FarColor;
                    } else {
                        j6 = j4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1123321052, i4, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallBall (VoiceCallBall.kt:54)");
                    }
                    reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    if ((i4 & 7168) == 2048) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = new DotBall(i6);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new DotBall(i6);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    dotBall = (DotBall) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotLongStateKt.mutableLongStateOf(0L);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableLongState = (MutableLongState) objRememberedValue2;
                    composerStartRestartGroup.endReplaceGroup();
                    ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner3 = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume3 = composerStartRestartGroup.consume(localLifecycleOwner3);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    lifecycleOwner = (LifecycleOwner) objConsume3;
                    Boolean boolValueOf3 = Boolean.valueOf(reduceMotion);
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    zChanged = composerStartRestartGroup.changed(reduceMotion) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                    voiceCallBallKt$VoiceCallBall$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                        composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                    } else {
                        voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                        composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(lifecycleOwner, boolValueOf3, (Function2) voiceCallBallKt$VoiceCallBall$1$1RememberedValue, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(dotBall);
                    if ((i4 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z11 = zChangedInstance3 | z2;
                    if ((i4 & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean zChanged4 = z11 | z3 | composerStartRestartGroup.changed(reduceMotion);
                    if ((57344 & i4) == 16384) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z12 = zChanged4 | z4;
                    if ((458752 & i4) == 131072) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z12 | z5 | ((3670016 & i4) == 1048576);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (z6) {
                        final float f8 = f3;
                        final long j16 = j5;
                        final long j17 = j6;
                        Function1 function4 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f8, j16, j17, mutableLongState, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function4);
                        objRememberedValue3 = function4;
                    } else {
                        final float f9 = f3;
                        final long j18 = j5;
                        final long j19 = j6;
                        Function1 function5 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f9, j18, j19, mutableLongState, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function5);
                        objRememberedValue3 = function5;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    int i18 = (i4 >> 6) & 14;
                    Modifier modifier6 = modifier2;
                    CanvasKt.Canvas(modifier6, (Function1) objRememberedValue3, composerStartRestartGroup, i18);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier6;
                    f4 = f3;
                    i14 = i6;
                    j7 = j5;
                    j8 = j6;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$7(shape, f, modifier3, i14, f4, j7, j8, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 3072;
            i6 = i;
            i8 = i3 & 16;
            if (i8 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    f3 = f2;
                    if (composerStartRestartGroup.changed(f3)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i4 |= i9;
                }
                i10 = i3 & 32;
                if (i10 != 0) {
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    j3 = j;
                } else {
                    j3 = j;
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changed(j3)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i4 |= i11;
                    }
                }
                i12 = i3 & 64;
                if (i12 != 0) {
                    i4 |= 1572864;
                    j4 = j2;
                } else {
                    j4 = j2;
                    if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(j4)) {
                            i13 = 1048576;
                        } else {
                            i13 = 524288;
                        }
                        i4 |= i13;
                    }
                }
                if ((i4 & 599187) == 599186) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i5 != 0) {
                        i6 = 340;
                    }
                    if (i8 != 0) {
                        f3 = 0.023f;
                    }
                    if (i10 != 0) {
                        j5 = NearColor;
                    } else {
                        j5 = j3;
                    }
                    if (i12 != 0) {
                        j6 = FarColor;
                    } else {
                        j6 = j4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1123321052, i4, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallBall (VoiceCallBall.kt:54)");
                    }
                    reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    if ((i4 & 7168) == 2048) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = new DotBall(i6);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new DotBall(i6);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    dotBall = (DotBall) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotLongStateKt.mutableLongStateOf(0L);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableLongState = (MutableLongState) objRememberedValue2;
                    composerStartRestartGroup.endReplaceGroup();
                    ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner4 = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume4 = composerStartRestartGroup.consume(localLifecycleOwner4);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    lifecycleOwner = (LifecycleOwner) objConsume4;
                    Boolean boolValueOf4 = Boolean.valueOf(reduceMotion);
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    zChanged = composerStartRestartGroup.changed(reduceMotion) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                    voiceCallBallKt$VoiceCallBall$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                        composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                    } else {
                        voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                        composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(lifecycleOwner, boolValueOf4, (Function2) voiceCallBallKt$VoiceCallBall$1$1RememberedValue, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(dotBall);
                    if ((i4 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z13 = zChangedInstance4 | z2;
                    if ((i4 & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean zChanged5 = z13 | z3 | composerStartRestartGroup.changed(reduceMotion);
                    if ((57344 & i4) == 16384) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z14 = zChanged5 | z4;
                    if ((458752 & i4) == 131072) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z14 | z5 | ((3670016 & i4) == 1048576);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (z6) {
                        final float f10 = f3;
                        final long j110 = j5;
                        final long j111 = j6;
                        Function1 function6 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f10, j110, j111, mutableLongState, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function6);
                        objRememberedValue3 = function6;
                    } else {
                        final float f11 = f3;
                        final long j112 = j5;
                        final long j113 = j6;
                        Function1 function7 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f11, j112, j113, mutableLongState, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function7);
                        objRememberedValue3 = function7;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    int i19 = (i4 >> 6) & 14;
                    Modifier modifier7 = modifier2;
                    CanvasKt.Canvas(modifier7, (Function1) objRememberedValue3, composerStartRestartGroup, i19);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier7;
                    f4 = f3;
                    i14 = i6;
                    j7 = j5;
                    j8 = j6;
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i5 != 0) {
                        i6 = 340;
                    }
                    if (i8 != 0) {
                        f3 = 0.023f;
                    }
                    if (i10 != 0) {
                        j5 = NearColor;
                    } else {
                        j5 = j3;
                    }
                    if (i12 != 0) {
                        j6 = FarColor;
                    } else {
                        j6 = j4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1123321052, i4, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallBall (VoiceCallBall.kt:54)");
                    }
                    reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    if ((i4 & 7168) == 2048) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = new DotBall(i6);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new DotBall(i6);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    dotBall = (DotBall) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotLongStateKt.mutableLongStateOf(0L);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableLongState = (MutableLongState) objRememberedValue2;
                    composerStartRestartGroup.endReplaceGroup();
                    ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner5 = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume5 = composerStartRestartGroup.consume(localLifecycleOwner5);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    lifecycleOwner = (LifecycleOwner) objConsume5;
                    Boolean boolValueOf5 = Boolean.valueOf(reduceMotion);
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    zChanged = composerStartRestartGroup.changed(reduceMotion) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                    voiceCallBallKt$VoiceCallBall$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                        composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                    } else {
                        voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                        composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(lifecycleOwner, boolValueOf5, (Function2) voiceCallBallKt$VoiceCallBall$1$1RememberedValue, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(dotBall);
                    if ((i4 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z15 = zChangedInstance5 | z2;
                    if ((i4 & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean zChanged6 = z15 | z3 | composerStartRestartGroup.changed(reduceMotion);
                    if ((57344 & i4) == 16384) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z16 = zChanged6 | z4;
                    if ((458752 & i4) == 131072) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z16 | z5 | ((3670016 & i4) == 1048576);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (z6) {
                        final float f12 = f3;
                        final long j114 = j5;
                        final long j115 = j6;
                        Function1 function8 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f12, j114, j115, mutableLongState, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function8);
                        objRememberedValue3 = function8;
                    } else {
                        final float f13 = f3;
                        final long j116 = j5;
                        final long j117 = j6;
                        Function1 function9 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f13, j116, j117, mutableLongState, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function9);
                        objRememberedValue3 = function9;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    int i110 = (i4 >> 6) & 14;
                    Modifier modifier8 = modifier2;
                    CanvasKt.Canvas(modifier8, (Function1) objRememberedValue3, composerStartRestartGroup, i110);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier8;
                    f4 = f3;
                    i14 = i6;
                    j7 = j5;
                    j8 = j6;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$7(shape, f, modifier3, i14, f4, j7, j8, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            f3 = f2;
            i10 = i3 & 32;
            if (i10 != 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                j3 = j;
            } else {
                j3 = j;
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(j3)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
            }
            i12 = i3 & 64;
            if (i12 != 0) {
                i4 |= 1572864;
                j4 = j2;
            } else {
                j4 = j2;
                if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(j4)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
            }
            if ((i4 & 599187) == 599186) {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i5 != 0) {
                    i6 = 340;
                }
                if (i8 != 0) {
                    f3 = 0.023f;
                }
                if (i10 != 0) {
                    j5 = NearColor;
                } else {
                    j5 = j3;
                }
                if (i12 != 0) {
                    j6 = FarColor;
                } else {
                    j6 = j4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1123321052, i4, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallBall (VoiceCallBall.kt:54)");
                }
                reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceGroup(5004770);
                if ((i4 & 7168) == 2048) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = new DotBall(i6);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new DotBall(i6);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                dotBall = (DotBall) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotLongStateKt.mutableLongStateOf(0L);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableLongState = (MutableLongState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner6 = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume6 = composerStartRestartGroup.consume(localLifecycleOwner6);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lifecycleOwner = (LifecycleOwner) objConsume6;
                Boolean boolValueOf6 = Boolean.valueOf(reduceMotion);
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChanged = composerStartRestartGroup.changed(reduceMotion) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                voiceCallBallKt$VoiceCallBall$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                } else {
                    voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(lifecycleOwner, boolValueOf6, (Function2) voiceCallBallKt$VoiceCallBall$1$1RememberedValue, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                boolean zChangedInstance6 = composerStartRestartGroup.changedInstance(dotBall);
                if ((i4 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z17 = zChangedInstance6 | z2;
                if ((i4 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean zChanged7 = z17 | z3 | composerStartRestartGroup.changed(reduceMotion);
                if ((57344 & i4) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z18 = zChanged7 | z4;
                if ((458752 & i4) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z18 | z5 | ((3670016 & i4) == 1048576);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z6) {
                    final float f14 = f3;
                    final long j118 = j5;
                    final long j119 = j6;
                    Function1 function10 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f14, j118, j119, mutableLongState, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function10);
                    objRememberedValue3 = function10;
                } else {
                    final float f15 = f3;
                    final long j1110 = j5;
                    final long j1111 = j6;
                    Function1 function11 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f15, j1110, j1111, mutableLongState, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function11);
                    objRememberedValue3 = function11;
                }
                composerStartRestartGroup.endReplaceGroup();
                int i111 = (i4 >> 6) & 14;
                Modifier modifier9 = modifier2;
                CanvasKt.Canvas(modifier9, (Function1) objRememberedValue3, composerStartRestartGroup, i111);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier9;
                f4 = f3;
                i14 = i6;
                j7 = j5;
                j8 = j6;
            } else {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i5 != 0) {
                    i6 = 340;
                }
                if (i8 != 0) {
                    f3 = 0.023f;
                }
                if (i10 != 0) {
                    j5 = NearColor;
                } else {
                    j5 = j3;
                }
                if (i12 != 0) {
                    j6 = FarColor;
                } else {
                    j6 = j4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1123321052, i4, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallBall (VoiceCallBall.kt:54)");
                }
                reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceGroup(5004770);
                if ((i4 & 7168) == 2048) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = new DotBall(i6);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new DotBall(i6);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                dotBall = (DotBall) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotLongStateKt.mutableLongStateOf(0L);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableLongState = (MutableLongState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner7 = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume7 = composerStartRestartGroup.consume(localLifecycleOwner7);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lifecycleOwner = (LifecycleOwner) objConsume7;
                Boolean boolValueOf7 = Boolean.valueOf(reduceMotion);
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChanged = composerStartRestartGroup.changed(reduceMotion) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                voiceCallBallKt$VoiceCallBall$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                } else {
                    voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(lifecycleOwner, boolValueOf7, (Function2) voiceCallBallKt$VoiceCallBall$1$1RememberedValue, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                boolean zChangedInstance7 = composerStartRestartGroup.changedInstance(dotBall);
                if ((i4 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z19 = zChangedInstance7 | z2;
                if ((i4 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean zChanged8 = z19 | z3 | composerStartRestartGroup.changed(reduceMotion);
                if ((57344 & i4) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z110 = zChanged8 | z4;
                if ((458752 & i4) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z110 | z5 | ((3670016 & i4) == 1048576);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z6) {
                    final float f16 = f3;
                    final long j1112 = j5;
                    final long j1113 = j6;
                    Function1 function12 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f16, j1112, j1113, mutableLongState, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function12);
                    objRememberedValue3 = function12;
                } else {
                    final float f17 = f3;
                    final long j1114 = j5;
                    final long j1115 = j6;
                    Function1 function13 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f17, j1114, j1115, mutableLongState, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function13);
                    objRememberedValue3 = function13;
                }
                composerStartRestartGroup.endReplaceGroup();
                int i112 = (i4 >> 6) & 14;
                Modifier modifier10 = modifier2;
                CanvasKt.Canvas(modifier10, (Function1) objRememberedValue3, composerStartRestartGroup, i112);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier10;
                f4 = f3;
                i14 = i6;
                j7 = j5;
                j8 = j6;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$7(shape, f, modifier3, i14, f4, j7, j8, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                i6 = i;
                if (composerStartRestartGroup.changed(i6)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i4 |= i7;
            }
            i8 = i3 & 16;
            if (i8 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    f3 = f2;
                    if (composerStartRestartGroup.changed(f3)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i4 |= i9;
                }
                i10 = i3 & 32;
                if (i10 != 0) {
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    j3 = j;
                } else {
                    j3 = j;
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changed(j3)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i4 |= i11;
                    }
                }
                i12 = i3 & 64;
                if (i12 != 0) {
                    i4 |= 1572864;
                    j4 = j2;
                } else {
                    j4 = j2;
                    if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(j4)) {
                            i13 = 1048576;
                        } else {
                            i13 = 524288;
                        }
                        i4 |= i13;
                    }
                }
                if ((i4 & 599187) == 599186) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i5 != 0) {
                        i6 = 340;
                    }
                    if (i8 != 0) {
                        f3 = 0.023f;
                    }
                    if (i10 != 0) {
                        j5 = NearColor;
                    } else {
                        j5 = j3;
                    }
                    if (i12 != 0) {
                        j6 = FarColor;
                    } else {
                        j6 = j4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1123321052, i4, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallBall (VoiceCallBall.kt:54)");
                    }
                    reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    if ((i4 & 7168) == 2048) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = new DotBall(i6);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new DotBall(i6);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    dotBall = (DotBall) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotLongStateKt.mutableLongStateOf(0L);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableLongState = (MutableLongState) objRememberedValue2;
                    composerStartRestartGroup.endReplaceGroup();
                    ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner8 = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume8 = composerStartRestartGroup.consume(localLifecycleOwner8);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    lifecycleOwner = (LifecycleOwner) objConsume8;
                    Boolean boolValueOf8 = Boolean.valueOf(reduceMotion);
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    zChanged = composerStartRestartGroup.changed(reduceMotion) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                    voiceCallBallKt$VoiceCallBall$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                        composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                    } else {
                        voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                        composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(lifecycleOwner, boolValueOf8, (Function2) voiceCallBallKt$VoiceCallBall$1$1RememberedValue, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    boolean zChangedInstance8 = composerStartRestartGroup.changedInstance(dotBall);
                    if ((i4 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z111 = zChangedInstance8 | z2;
                    if ((i4 & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean zChanged9 = z111 | z3 | composerStartRestartGroup.changed(reduceMotion);
                    if ((57344 & i4) == 16384) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z112 = zChanged9 | z4;
                    if ((458752 & i4) == 131072) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z112 | z5 | ((3670016 & i4) == 1048576);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (z6) {
                        final float f18 = f3;
                        final long j1116 = j5;
                        final long j1117 = j6;
                        Function1 function14 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f18, j1116, j1117, mutableLongState, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function14);
                        objRememberedValue3 = function14;
                    } else {
                        final float f19 = f3;
                        final long j1118 = j5;
                        final long j1119 = j6;
                        Function1 function15 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f19, j1118, j1119, mutableLongState, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function15);
                        objRememberedValue3 = function15;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    int i113 = (i4 >> 6) & 14;
                    Modifier modifier11 = modifier2;
                    CanvasKt.Canvas(modifier11, (Function1) objRememberedValue3, composerStartRestartGroup, i113);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier11;
                    f4 = f3;
                    i14 = i6;
                    j7 = j5;
                    j8 = j6;
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i5 != 0) {
                        i6 = 340;
                    }
                    if (i8 != 0) {
                        f3 = 0.023f;
                    }
                    if (i10 != 0) {
                        j5 = NearColor;
                    } else {
                        j5 = j3;
                    }
                    if (i12 != 0) {
                        j6 = FarColor;
                    } else {
                        j6 = j4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1123321052, i4, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallBall (VoiceCallBall.kt:54)");
                    }
                    reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    if ((i4 & 7168) == 2048) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = new DotBall(i6);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new DotBall(i6);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    dotBall = (DotBall) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotLongStateKt.mutableLongStateOf(0L);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableLongState = (MutableLongState) objRememberedValue2;
                    composerStartRestartGroup.endReplaceGroup();
                    ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner9 = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume9 = composerStartRestartGroup.consume(localLifecycleOwner9);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    lifecycleOwner = (LifecycleOwner) objConsume9;
                    Boolean boolValueOf9 = Boolean.valueOf(reduceMotion);
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    zChanged = composerStartRestartGroup.changed(reduceMotion) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                    voiceCallBallKt$VoiceCallBall$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                        composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                    } else {
                        voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                        composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(lifecycleOwner, boolValueOf9, (Function2) voiceCallBallKt$VoiceCallBall$1$1RememberedValue, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    boolean zChangedInstance9 = composerStartRestartGroup.changedInstance(dotBall);
                    if ((i4 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z113 = zChangedInstance9 | z2;
                    if ((i4 & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean zChanged10 = z113 | z3 | composerStartRestartGroup.changed(reduceMotion);
                    if ((57344 & i4) == 16384) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z114 = zChanged10 | z4;
                    if ((458752 & i4) == 131072) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z114 | z5 | ((3670016 & i4) == 1048576);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (z6) {
                        final float f110 = f3;
                        final long j11110 = j5;
                        final long j11111 = j6;
                        Function1 function16 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f110, j11110, j11111, mutableLongState, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function16);
                        objRememberedValue3 = function16;
                    } else {
                        final float f111 = f3;
                        final long j11112 = j5;
                        final long j11113 = j6;
                        Function1 function17 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f111, j11112, j11113, mutableLongState, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function17);
                        objRememberedValue3 = function17;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    int i114 = (i4 >> 6) & 14;
                    Modifier modifier12 = modifier2;
                    CanvasKt.Canvas(modifier12, (Function1) objRememberedValue3, composerStartRestartGroup, i114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier12;
                    f4 = f3;
                    i14 = i6;
                    j7 = j5;
                    j8 = j6;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$7(shape, f, modifier3, i14, f4, j7, j8, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            f3 = f2;
            i10 = i3 & 32;
            if (i10 != 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                j3 = j;
            } else {
                j3 = j;
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(j3)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
            }
            i12 = i3 & 64;
            if (i12 != 0) {
                i4 |= 1572864;
                j4 = j2;
            } else {
                j4 = j2;
                if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(j4)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
            }
            if ((i4 & 599187) == 599186) {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i5 != 0) {
                    i6 = 340;
                }
                if (i8 != 0) {
                    f3 = 0.023f;
                }
                if (i10 != 0) {
                    j5 = NearColor;
                } else {
                    j5 = j3;
                }
                if (i12 != 0) {
                    j6 = FarColor;
                } else {
                    j6 = j4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1123321052, i4, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallBall (VoiceCallBall.kt:54)");
                }
                reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceGroup(5004770);
                if ((i4 & 7168) == 2048) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = new DotBall(i6);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new DotBall(i6);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                dotBall = (DotBall) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotLongStateKt.mutableLongStateOf(0L);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableLongState = (MutableLongState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner10 = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume10 = composerStartRestartGroup.consume(localLifecycleOwner10);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lifecycleOwner = (LifecycleOwner) objConsume10;
                Boolean boolValueOf10 = Boolean.valueOf(reduceMotion);
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChanged = composerStartRestartGroup.changed(reduceMotion) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                voiceCallBallKt$VoiceCallBall$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                } else {
                    voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(lifecycleOwner, boolValueOf10, (Function2) voiceCallBallKt$VoiceCallBall$1$1RememberedValue, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                boolean zChangedInstance10 = composerStartRestartGroup.changedInstance(dotBall);
                if ((i4 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z115 = zChangedInstance10 | z2;
                if ((i4 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean zChanged11 = z115 | z3 | composerStartRestartGroup.changed(reduceMotion);
                if ((57344 & i4) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z116 = zChanged11 | z4;
                if ((458752 & i4) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z116 | z5 | ((3670016 & i4) == 1048576);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z6) {
                    final float f112 = f3;
                    final long j11114 = j5;
                    final long j11115 = j6;
                    Function1 function18 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f112, j11114, j11115, mutableLongState, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function18);
                    objRememberedValue3 = function18;
                } else {
                    final float f113 = f3;
                    final long j11116 = j5;
                    final long j11117 = j6;
                    Function1 function19 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f113, j11116, j11117, mutableLongState, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function19);
                    objRememberedValue3 = function19;
                }
                composerStartRestartGroup.endReplaceGroup();
                int i115 = (i4 >> 6) & 14;
                Modifier modifier13 = modifier2;
                CanvasKt.Canvas(modifier13, (Function1) objRememberedValue3, composerStartRestartGroup, i115);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier13;
                f4 = f3;
                i14 = i6;
                j7 = j5;
                j8 = j6;
            } else {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i5 != 0) {
                    i6 = 340;
                }
                if (i8 != 0) {
                    f3 = 0.023f;
                }
                if (i10 != 0) {
                    j5 = NearColor;
                } else {
                    j5 = j3;
                }
                if (i12 != 0) {
                    j6 = FarColor;
                } else {
                    j6 = j4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1123321052, i4, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallBall (VoiceCallBall.kt:54)");
                }
                reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceGroup(5004770);
                if ((i4 & 7168) == 2048) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = new DotBall(i6);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new DotBall(i6);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                dotBall = (DotBall) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotLongStateKt.mutableLongStateOf(0L);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableLongState = (MutableLongState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner11 = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume11 = composerStartRestartGroup.consume(localLifecycleOwner11);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lifecycleOwner = (LifecycleOwner) objConsume11;
                Boolean boolValueOf11 = Boolean.valueOf(reduceMotion);
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChanged = composerStartRestartGroup.changed(reduceMotion) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                voiceCallBallKt$VoiceCallBall$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                } else {
                    voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(lifecycleOwner, boolValueOf11, (Function2) voiceCallBallKt$VoiceCallBall$1$1RememberedValue, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                boolean zChangedInstance11 = composerStartRestartGroup.changedInstance(dotBall);
                if ((i4 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z117 = zChangedInstance11 | z2;
                if ((i4 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean zChanged12 = z117 | z3 | composerStartRestartGroup.changed(reduceMotion);
                if ((57344 & i4) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z118 = zChanged12 | z4;
                if ((458752 & i4) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z118 | z5 | ((3670016 & i4) == 1048576);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z6) {
                    final float f114 = f3;
                    final long j11118 = j5;
                    final long j11119 = j6;
                    Function1 function110 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f114, j11118, j11119, mutableLongState, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function110);
                    objRememberedValue3 = function110;
                } else {
                    final float f115 = f3;
                    final long j111110 = j5;
                    final long j111111 = j6;
                    Function1 function111 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f115, j111110, j111111, mutableLongState, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function111);
                    objRememberedValue3 = function111;
                }
                composerStartRestartGroup.endReplaceGroup();
                int i116 = (i4 >> 6) & 14;
                Modifier modifier14 = modifier2;
                CanvasKt.Canvas(modifier14, (Function1) objRememberedValue3, composerStartRestartGroup, i116);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier14;
                f4 = f3;
                i14 = i6;
                j7 = j5;
                j8 = j6;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$7(shape, f, modifier3, i14, f4, j7, j8, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        i6 = i;
        i8 = i3 & 16;
        if (i8 != 0) {
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                f3 = f2;
                if (composerStartRestartGroup.changed(f3)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i4 |= i9;
            }
            i10 = i3 & 32;
            if (i10 != 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                j3 = j;
            } else {
                j3 = j;
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(j3)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
            }
            i12 = i3 & 64;
            if (i12 != 0) {
                i4 |= 1572864;
                j4 = j2;
            } else {
                j4 = j2;
                if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(j4)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
            }
            if ((i4 & 599187) == 599186) {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i5 != 0) {
                    i6 = 340;
                }
                if (i8 != 0) {
                    f3 = 0.023f;
                }
                if (i10 != 0) {
                    j5 = NearColor;
                } else {
                    j5 = j3;
                }
                if (i12 != 0) {
                    j6 = FarColor;
                } else {
                    j6 = j4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1123321052, i4, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallBall (VoiceCallBall.kt:54)");
                }
                reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceGroup(5004770);
                if ((i4 & 7168) == 2048) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = new DotBall(i6);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new DotBall(i6);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                dotBall = (DotBall) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotLongStateKt.mutableLongStateOf(0L);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableLongState = (MutableLongState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner12 = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume12 = composerStartRestartGroup.consume(localLifecycleOwner12);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lifecycleOwner = (LifecycleOwner) objConsume12;
                Boolean boolValueOf12 = Boolean.valueOf(reduceMotion);
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChanged = composerStartRestartGroup.changed(reduceMotion) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                voiceCallBallKt$VoiceCallBall$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                } else {
                    voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(lifecycleOwner, boolValueOf12, (Function2) voiceCallBallKt$VoiceCallBall$1$1RememberedValue, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                boolean zChangedInstance12 = composerStartRestartGroup.changedInstance(dotBall);
                if ((i4 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z119 = zChangedInstance12 | z2;
                if ((i4 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean zChanged13 = z119 | z3 | composerStartRestartGroup.changed(reduceMotion);
                if ((57344 & i4) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z1110 = zChanged13 | z4;
                if ((458752 & i4) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z1110 | z5 | ((3670016 & i4) == 1048576);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z6) {
                    final float f116 = f3;
                    final long j111112 = j5;
                    final long j111113 = j6;
                    Function1 function112 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f116, j111112, j111113, mutableLongState, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function112);
                    objRememberedValue3 = function112;
                } else {
                    final float f117 = f3;
                    final long j111114 = j5;
                    final long j111115 = j6;
                    Function1 function113 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f117, j111114, j111115, mutableLongState, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function113);
                    objRememberedValue3 = function113;
                }
                composerStartRestartGroup.endReplaceGroup();
                int i117 = (i4 >> 6) & 14;
                Modifier modifier15 = modifier2;
                CanvasKt.Canvas(modifier15, (Function1) objRememberedValue3, composerStartRestartGroup, i117);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier15;
                f4 = f3;
                i14 = i6;
                j7 = j5;
                j8 = j6;
            } else {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i5 != 0) {
                    i6 = 340;
                }
                if (i8 != 0) {
                    f3 = 0.023f;
                }
                if (i10 != 0) {
                    j5 = NearColor;
                } else {
                    j5 = j3;
                }
                if (i12 != 0) {
                    j6 = FarColor;
                } else {
                    j6 = j4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1123321052, i4, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallBall (VoiceCallBall.kt:54)");
                }
                reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceGroup(5004770);
                if ((i4 & 7168) == 2048) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = new DotBall(i6);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new DotBall(i6);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                dotBall = (DotBall) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotLongStateKt.mutableLongStateOf(0L);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableLongState = (MutableLongState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner13 = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume13 = composerStartRestartGroup.consume(localLifecycleOwner13);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lifecycleOwner = (LifecycleOwner) objConsume13;
                Boolean boolValueOf13 = Boolean.valueOf(reduceMotion);
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChanged = composerStartRestartGroup.changed(reduceMotion) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                voiceCallBallKt$VoiceCallBall$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                } else {
                    voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(lifecycleOwner, boolValueOf13, (Function2) voiceCallBallKt$VoiceCallBall$1$1RememberedValue, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                boolean zChangedInstance13 = composerStartRestartGroup.changedInstance(dotBall);
                if ((i4 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z1111 = zChangedInstance13 | z2;
                if ((i4 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean zChanged14 = z1111 | z3 | composerStartRestartGroup.changed(reduceMotion);
                if ((57344 & i4) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z1112 = zChanged14 | z4;
                if ((458752 & i4) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z1112 | z5 | ((3670016 & i4) == 1048576);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z6) {
                    final float f118 = f3;
                    final long j111116 = j5;
                    final long j111117 = j6;
                    Function1 function114 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f118, j111116, j111117, mutableLongState, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function114);
                    objRememberedValue3 = function114;
                } else {
                    final float f119 = f3;
                    final long j111118 = j5;
                    final long j111119 = j6;
                    Function1 function115 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f119, j111118, j111119, mutableLongState, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function115);
                    objRememberedValue3 = function115;
                }
                composerStartRestartGroup.endReplaceGroup();
                int i118 = (i4 >> 6) & 14;
                Modifier modifier16 = modifier2;
                CanvasKt.Canvas(modifier16, (Function1) objRememberedValue3, composerStartRestartGroup, i118);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier16;
                f4 = f3;
                i14 = i6;
                j7 = j5;
                j8 = j6;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$7(shape, f, modifier3, i14, f4, j7, j8, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        f3 = f2;
        i10 = i3 & 32;
        if (i10 != 0) {
            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            j3 = j;
        } else {
            j3 = j;
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(j3)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i4 |= i11;
            }
        }
        i12 = i3 & 64;
        if (i12 != 0) {
            i4 |= 1572864;
            j4 = j2;
        } else {
            j4 = j2;
            if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changed(j4)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i4 |= i13;
            }
        }
        if ((i4 & 599187) == 599186) {
            if (i15 != 0) {
                modifier2 = Modifier.INSTANCE;
            } else {
                modifier2 = modifier;
            }
            if (i5 != 0) {
                i6 = 340;
            }
            if (i8 != 0) {
                f3 = 0.023f;
            }
            if (i10 != 0) {
                j5 = NearColor;
            } else {
                j5 = j3;
            }
            if (i12 != 0) {
                j6 = FarColor;
            } else {
                j6 = j4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1123321052, i4, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallBall (VoiceCallBall.kt:54)");
            }
            reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(5004770);
            if ((i4 & 7168) == 2048) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z) {
                objRememberedValue = new DotBall(i6);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new DotBall(i6);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            dotBall = (DotBall) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotLongStateKt.mutableLongStateOf(0L);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableLongState = (MutableLongState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner14 = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume14 = composerStartRestartGroup.consume(localLifecycleOwner14);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            lifecycleOwner = (LifecycleOwner) objConsume14;
            Boolean boolValueOf14 = Boolean.valueOf(reduceMotion);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            zChanged = composerStartRestartGroup.changed(reduceMotion) | composerStartRestartGroup.changedInstance(lifecycleOwner);
            voiceCallBallKt$VoiceCallBall$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
            } else {
                voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(lifecycleOwner, boolValueOf14, (Function2) voiceCallBallKt$VoiceCallBall$1$1RememberedValue, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance14 = composerStartRestartGroup.changedInstance(dotBall);
            if ((i4 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z1113 = zChangedInstance14 | z2;
            if ((i4 & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean zChanged15 = z1113 | z3 | composerStartRestartGroup.changed(reduceMotion);
            if ((57344 & i4) == 16384) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z1114 = zChanged15 | z4;
            if ((458752 & i4) == 131072) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = z1114 | z5 | ((3670016 & i4) == 1048576);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z6) {
                final float f1110 = f3;
                final long j1111110 = j5;
                final long j1111111 = j6;
                Function1 function116 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f1110, j1111110, j1111111, mutableLongState, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function116);
                objRememberedValue3 = function116;
            } else {
                final float f1111 = f3;
                final long j1111112 = j5;
                final long j1111113 = j6;
                Function1 function117 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f1111, j1111112, j1111113, mutableLongState, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function117);
                objRememberedValue3 = function117;
            }
            composerStartRestartGroup.endReplaceGroup();
            int i119 = (i4 >> 6) & 14;
            Modifier modifier17 = modifier2;
            CanvasKt.Canvas(modifier17, (Function1) objRememberedValue3, composerStartRestartGroup, i119);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier17;
            f4 = f3;
            i14 = i6;
            j7 = j5;
            j8 = j6;
        } else {
            if (i15 != 0) {
                modifier2 = Modifier.INSTANCE;
            } else {
                modifier2 = modifier;
            }
            if (i5 != 0) {
                i6 = 340;
            }
            if (i8 != 0) {
                f3 = 0.023f;
            }
            if (i10 != 0) {
                j5 = NearColor;
            } else {
                j5 = j3;
            }
            if (i12 != 0) {
                j6 = FarColor;
            } else {
                j6 = j4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1123321052, i4, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallBall (VoiceCallBall.kt:54)");
            }
            reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(5004770);
            if ((i4 & 7168) == 2048) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z) {
                objRememberedValue = new DotBall(i6);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new DotBall(i6);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            dotBall = (DotBall) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotLongStateKt.mutableLongStateOf(0L);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableLongState = (MutableLongState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner15 = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume15 = composerStartRestartGroup.consume(localLifecycleOwner15);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            lifecycleOwner = (LifecycleOwner) objConsume15;
            Boolean boolValueOf15 = Boolean.valueOf(reduceMotion);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            zChanged = composerStartRestartGroup.changed(reduceMotion) | composerStartRestartGroup.changedInstance(lifecycleOwner);
            voiceCallBallKt$VoiceCallBall$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
            } else {
                voiceCallBallKt$VoiceCallBall$1$1RememberedValue = new VoiceCallBallKt$VoiceCallBall$1$1(reduceMotion, lifecycleOwner, mutableLongState, null);
                composerStartRestartGroup.updateRememberedValue(voiceCallBallKt$VoiceCallBall$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(lifecycleOwner, boolValueOf15, (Function2) voiceCallBallKt$VoiceCallBall$1$1RememberedValue, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance15 = composerStartRestartGroup.changedInstance(dotBall);
            if ((i4 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z1115 = zChangedInstance15 | z2;
            if ((i4 & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean zChanged16 = z1115 | z3 | composerStartRestartGroup.changed(reduceMotion);
            if ((57344 & i4) == 16384) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z1116 = zChanged16 | z4;
            if ((458752 & i4) == 131072) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = z1116 | z5 | ((3670016 & i4) == 1048576);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z6) {
                final float f1112 = f3;
                final long j1111114 = j5;
                final long j1111115 = j6;
                Function1 function118 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f1112, j1111114, j1111115, mutableLongState, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function118);
                objRememberedValue3 = function118;
            } else {
                final float f1113 = f3;
                final long j1111116 = j5;
                final long j1111117 = j6;
                Function1 function119 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$6$lambda$5(dotBall, shape, f, reduceMotion, f1113, j1111116, j1111117, mutableLongState, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function119);
                objRememberedValue3 = function119;
            }
            composerStartRestartGroup.endReplaceGroup();
            int i1110 = (i4 >> 6) & 14;
            Modifier modifier18 = modifier2;
            CanvasKt.Canvas(modifier18, (Function1) objRememberedValue3, composerStartRestartGroup, i1110);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier18;
            f4 = f3;
            i14 = i6;
            j7 = j5;
            j8 = j6;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBallKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCallBallKt.VoiceCallBall_WMdw5o4$lambda$7(shape, f, modifier3, i14, f4, j7, j8, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long VoiceCallBall_WMdw5o4$lambda$2(MutableLongState mutableLongState) {
        return mutableLongState.getLongValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCallBall_WMdw5o4$lambda$6$lambda$5(DotBall dotBall, VoiceCallShape voiceCallShape, float f, boolean z, float f2, long j, long j2, MutableLongState mutableLongState, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        dotBall.m9431draw56GKwuk(Canvas, voiceCallShape, f, z ? 0.0f : VoiceCallBall_WMdw5o4$lambda$2(mutableLongState) / 1.0E9f, z, f2, j, j2);
        return Unit.INSTANCE;
    }
}
