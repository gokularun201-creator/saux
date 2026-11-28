package com.wangzan101.mika.settings.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.mcp.McpRpc;
import com.wangzan101.mika.core.remote.RelayGateway;
import com.wangzan101.mika.core.remote.RelayState;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.mcp.McpRuntime;
import com.wangzan101.mika.mcp.ui.McpScreenKt;
import com.wangzan101.mika.settings.RelayConfig;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.PagePartsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaIcons;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: RelaySection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a1\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0001¢\u0006\u0002\u0010\t\u001aµ\u0001\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0007H\u0001¢\u0006\u0002\u0010\u001a¨\u0006\u001b²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0005X\u008a\u008e\u0002"}, d2 = {"RelaySection", "", "runtime", "Lcom/wangzan101/mika/mcp/McpRuntime;", "mcp", "", "onCopy", "Lkotlin/Function1;", "", "(Lcom/wangzan101/mika/mcp/McpRuntime;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "RelayControls", "config", "Lcom/wangzan101/mika/settings/RelayConfig;", "state", "Lcom/wangzan101/mika/core/remote/RelayState;", "busy", "failed", "onPair", "Lkotlin/Function2;", "onEnabled", "onUnpair", "Lkotlin/Function0;", "onCopyAddress", "onCopyConfig", "onCopyToken", "onDeviceAccess", "(Lcom/wangzan101/mika/settings/RelayConfig;Lcom/wangzan101/mika/core/remote/RelayState;ZZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "app_release", "gateway", "code", PageDialog.CONFIRM}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RelaySectionKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RelayControls$lambda$39(RelayConfig relayConfig, RelayState relayState, boolean z, boolean z2, Function2 function2, Function1 function1, Function0 function0, Function0 function3, Function0 function4, boolean z3, Function0 function5, Function1 function6, int i, int i2, int i3, Composer composer, int i4) {
        RelayControls(relayConfig, relayState, z, z2, function2, function1, function0, function3, function4, z3, function5, function6, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RelaySection$lambda$23(McpRuntime mcpRuntime, boolean z, Function1 function1, int i, Composer composer, int i2) {
        RelaySection(mcpRuntime, z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to calculate best type for var: r12v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v0 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v0 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v12 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v12 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v12 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v12 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v17 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v17 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v17 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v17 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v18 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v18 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v18 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v18 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v19 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v19 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v20 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v20 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v0 androidx.compose.runtime.Composer, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 5 more
     */
    public static final void RelaySection(final McpRuntime runtime, final boolean z, final Function1<? super String, Unit> onCopy, Composer composer, final int i) {
        int i2;
        final MutableState mutableState;
        Composer composer2;
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(onCopy, "onCopy");
        Composer composerStartRestartGroup = composer.startRestartGroup(2036271771);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(runtime) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onCopy) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2036271771, i3, -1, "com.wangzan101.mika.settings.ui.RelaySection (RelaySection.kt:38)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(runtime.getRelaySettings().getConfig(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(runtime.getRelayState(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            RelayConfig relayConfigRelaySection$lambda$0 = RelaySection$lambda$0(stateCollectAsState);
            RelayState relayStateRelaySection$lambda$1 = RelaySection$lambda$1(stateCollectAsState2);
            boolean zRelaySection$lambda$3 = RelaySection$lambda$3(mutableState2);
            boolean zRelaySection$lambda$6 = RelaySection$lambda$6(mutableState3);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(runtime);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function2() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RelaySectionKt.RelaySection$lambda$9$lambda$8(runtime, coroutineScope, mutableState2, mutableState3, (String) obj, (String) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            Function2 function2 = (Function2) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(runtime);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RelaySectionKt.RelaySection$lambda$11$lambda$10(runtime, coroutineScope, mutableState2, mutableState3, ((Boolean) obj).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            Function1 function1 = (Function1) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(runtime);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RelaySectionKt.RelaySection$lambda$13$lambda$12(runtime, coroutineScope, mutableState2, mutableState3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            Function0 function0 = (Function0) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            int i4 = i3 & 896;
            int i5 = i3 & 112;
            boolean zChanged = composerStartRestartGroup.changed(stateCollectAsState) | (i4 == 256) | (i5 == 32);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RelaySectionKt.RelaySection$lambda$16$lambda$15(stateCollectAsState, onCopy, z);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            Function0 function3 = (Function0) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(runtime) | (i5 == 32) | (i4 == 256);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState3;
                Function0 function4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RelaySectionKt.RelaySection$lambda$18$lambda$17(runtime, z, onCopy, coroutineScope, mutableState2, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function4);
                objRememberedValue8 = function4;
            } else {
                mutableState = mutableState3;
            }
            Function0 function5 = (Function0) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(r4);
            boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(runtime) | (i4 == 256);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance5 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                final MutableState mutableState4 = mutableState;
                Function0 function6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RelaySectionKt.RelaySection$lambda$20$lambda$19(runtime, onCopy, coroutineScope, mutableState2, mutableState4);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function6);
                objRememberedValue9 = function6;
            }
            Function0 function7 = (Function0) objRememberedValue9;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance6 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(runtime);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance6 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                final MutableState mutableState5 = mutableState;
                objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RelaySectionKt.RelaySection$lambda$22$lambda$21(runtime, coroutineScope, mutableState2, mutableState5, ((Boolean) obj).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            composerStartRestartGroup.endReplaceGroup();
            Composer composer3 = composerStartRestartGroup;
            RelayControls(relayConfigRelaySection$lambda$0, relayStateRelaySection$lambda$1, zRelaySection$lambda$3, zRelaySection$lambda$6, function2, function1, function0, function3, function5, z, function7, (Function1) objRememberedValue10, composer3, (i3 << 24) & 1879048192, 0, 0);
            composer2 = composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                composer2 = composer3;
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RelaySectionKt.RelaySection$lambda$23(runtime, z, onCopy, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean RelaySection$lambda$3(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RelaySection$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean RelaySection$lambda$6(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RelaySection$lambda$7(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final void RelaySection$change(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        if (RelaySection$lambda$3(mutableState)) {
            return;
        }
        RelaySection$lambda$4(mutableState, true);
        RelaySection$lambda$7(mutableState2, false);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RelaySectionKt$RelaySection$change$1(function1, mutableState2, mutableState, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RelaySection$lambda$9$lambda$8(McpRuntime mcpRuntime, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, String url, String code) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(code, "code");
        RelaySection$change(coroutineScope, mutableState, mutableState2, new RelaySectionKt$RelaySection$1$1$1(mcpRuntime, url, code, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RelaySection$lambda$11$lambda$10(McpRuntime mcpRuntime, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, boolean z) {
        RelaySection$change(coroutineScope, mutableState, mutableState2, new RelaySectionKt$RelaySection$2$1$1(mcpRuntime, z, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RelaySection$lambda$22$lambda$21(McpRuntime mcpRuntime, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, boolean z) {
        RelaySection$change(coroutineScope, mutableState, mutableState2, new RelaySectionKt$RelaySection$7$1$1(mcpRuntime, z, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RelaySection$lambda$13$lambda$12(McpRuntime mcpRuntime, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2) {
        RelaySection$change(coroutineScope, mutableState, mutableState2, new RelaySectionKt$RelaySection$3$1$1(mcpRuntime, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RelaySection$lambda$16$lambda$15(State state, Function1 function1, boolean z) {
        String gateway = RelaySection$lambda$0(state).getGateway();
        if (gateway != null) {
            function1.invoke(RelayGateway.Companion.parse$default(RelayGateway.INSTANCE, gateway, false, 2, null).newBuilder().encodedPath(z ? McpRpc.PATH : "/").build().getUrl());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RelaySection$lambda$18$lambda$17(McpRuntime mcpRuntime, boolean z, Function1 function1, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2) {
        RelaySection$change(coroutineScope, mutableState, mutableState2, new RelaySectionKt$RelaySection$5$1$1(mcpRuntime, z, function1, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RelaySection$lambda$20$lambda$19(McpRuntime mcpRuntime, Function1 function1, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2) {
        RelaySection$change(coroutineScope, mutableState, mutableState2, new RelaySectionKt$RelaySection$6$1$1(mcpRuntime, function1, null));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x013c  */
    /* JADX WARN: Code duplicated, block: B:101:0x013f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0147  */
    /* JADX WARN: Code duplicated, block: B:106:0x014c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0152  */
    /* JADX WARN: Code duplicated, block: B:110:0x0158  */
    /* JADX WARN: Code duplicated, block: B:111:0x015b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0160  */
    /* JADX WARN: Code duplicated, block: B:116:0x0166  */
    /* JADX WARN: Code duplicated, block: B:117:0x0169  */
    /* JADX WARN: Code duplicated, block: B:119:0x016f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0176  */
    /* JADX WARN: Code duplicated, block: B:132:0x019f  */
    /* JADX WARN: Code duplicated, block: B:134:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:138:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:140:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:142:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:144:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:146:0x01de  */
    /* JADX WARN: Code duplicated, block: B:148:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:151:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:154:0x020e  */
    /* JADX WARN: Code duplicated, block: B:157:0x022c  */
    /* JADX WARN: Code duplicated, block: B:160:0x024b  */
    /* JADX WARN: Code duplicated, block: B:161:0x0258  */
    /* JADX WARN: Code duplicated, block: B:164:0x0266  */
    /* JADX WARN: Code duplicated, block: B:165:0x028a  */
    /* JADX WARN: Code duplicated, block: B:167:0x029a  */
    /* JADX WARN: Code duplicated, block: B:169:0x029f  */
    /* JADX WARN: Code duplicated, block: B:171:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:172:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:174:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:175:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:177:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:178:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:180:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:181:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:184:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:185:0x0326  */
    /* JADX WARN: Code duplicated, block: B:188:0x032c  */
    /* JADX WARN: Code duplicated, block: B:189:0x032f  */
    /* JADX WARN: Code duplicated, block: B:193:0x035b  */
    /* JADX WARN: Code duplicated, block: B:196:0x0374  */
    /* JADX WARN: Code duplicated, block: B:198:0x0386  */
    /* JADX WARN: Code duplicated, block: B:199:0x0391  */
    /* JADX WARN: Code duplicated, block: B:203:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:207:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x012b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0130  */
    /* JADX WARN: Code duplicated, block: B:98:0x0136  */
    public static final void RelayControls(final RelayConfig config, final RelayState state, final boolean z, final boolean z2, final Function2<? super String, ? super String, Unit> onPair, final Function1<? super Boolean, Unit> onEnabled, final Function0<Unit> onUnpair, final Function0<Unit> onCopyAddress, final Function0<Unit> onCopyConfig, boolean z3, Function0<Unit> function0, Function1<? super Boolean, Unit> function1, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z4;
        Function0<Unit> function2;
        Function1<? super Boolean, Unit> function3;
        Object objRememberedValue;
        MutableState mutableState;
        Object objRememberedValue2;
        MutableState mutableState2;
        Object objRememberedValue3;
        char c;
        MutableState mutableState3;
        int i13;
        final MutableState mutableState4;
        Composer composer2;
        int i14;
        boolean z5;
        int i15;
        int i16;
        final boolean z6;
        final Function1<? super Boolean, Unit> function4;
        Object objRememberedValue4;
        final MutableState mutableState5;
        Object objRememberedValue5;
        Object objRememberedValue6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onPair, "onPair");
        Intrinsics.checkNotNullParameter(onEnabled, "onEnabled");
        Intrinsics.checkNotNullParameter(onUnpair, "onUnpair");
        Intrinsics.checkNotNullParameter(onCopyAddress, "onCopyAddress");
        Intrinsics.checkNotNullParameter(onCopyConfig, "onCopyConfig");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1962212766);
        if ((i3 & 1) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(config) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(state.ordinal()) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i3 & 8) != 0) {
            i4 |= 3072;
        } else if ((i & 3072) == 0) {
            i4 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
        }
        if ((i3 & 16) != 0) {
            i4 |= CpioConstants.C_ISBLK;
        } else if ((i & CpioConstants.C_ISBLK) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onPair) ? 16384 : 8192;
        }
        if ((i3 & 32) != 0) {
            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onEnabled) ? 131072 : 65536;
        }
        if ((i3 & 64) != 0) {
            i4 |= 1572864;
        } else if ((i & 1572864) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onUnpair) ? 1048576 : 524288;
        }
        if ((i3 & 128) != 0) {
            i4 |= 12582912;
        } else if ((i & 12582912) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onCopyAddress) ? 8388608 : 4194304;
        }
        if ((i3 & 256) == 0) {
            if ((100663296 & i) == 0) {
                i5 = composerStartRestartGroup.changedInstance(onCopyConfig) ? 67108864 : 33554432;
            }
            i6 = i3 & 512;
            if (i6 != 0) {
                i4 |= LZMA2Options.DICT_SIZE_MAX;
            } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                if (composerStartRestartGroup.changed(z3)) {
                    i7 = 536870912;
                } else {
                    i7 = 268435456;
                }
                i4 |= i7;
            }
            i8 = i3 & 1024;
            if (i8 != 0) {
                i9 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i10 = 4;
                } else {
                    i10 = 2;
                }
                i9 = i2 | i10;
            } else {
                i9 = i2;
            }
            i11 = i3 & 2048;
            if (i11 != 0) {
                i9 |= 48;
            } else if ((i2 & 48) == 0) {
                i9 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
            }
            i12 = i9;
            if ((i4 & 306783379) != 306783378 && (i12 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                z6 = z3;
                function2 = function0;
                function4 = function1;
                composer2 = composerStartRestartGroup;
            } else {
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function2 = (Function0) objRememberedValue6;
                } else {
                    function2 = function0;
                }
                if (i11 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RelaySectionKt.RelayControls$lambda$27$lambda$26(((Boolean) obj).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function3 = (Function1) objRememberedValue5;
                } else {
                    function3 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1962212766, i4, i12, "com.wangzan101.mika.settings.ui.RelayControls (RelaySection.kt:75)");
                }
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState2 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    c = 2;
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    c = 2;
                }
                mutableState3 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                if (config.getPaired()) {
                    composerStartRestartGroup.startReplaceGroup(-1773949729);
                    if (!config.getEnabled()) {
                        i13 = R.string.relay_disabled;
                    } else if (state == RelayState.Online) {
                        i13 = R.string.relay_online;
                    } else if (state == RelayState.Unauthorized) {
                        i13 = R.string.relay_unauthorized;
                    } else if (state == RelayState.Incompatible) {
                        i13 = R.string.relay_incompatible;
                    } else if (state == RelayState.Offline) {
                        i13 = R.string.relay_offline;
                    } else {
                        i13 = R.string.relay_connecting;
                    }
                    final int i17 = i13;
                    mutableState4 = mutableState3;
                    final boolean z7 = z4;
                    composer2 = composerStartRestartGroup;
                    i14 = 54;
                    final Function1<? super Boolean, Unit> function5 = function3;
                    z5 = true;
                    final Function0<Unit> function6 = function2;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1470040523, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt.RelayControls.4
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                            invoke(columnScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.RelaySectionKt$RelayControls$4$5, reason: invalid class name */
                        /* JADX INFO: compiled from: RelaySection.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
                            final /* synthetic */ boolean $busy;
                            final /* synthetic */ MutableState<Boolean> $confirm$delegate;

                            AnonymousClass5(boolean z, MutableState<Boolean> mutableState) {
                                this.$busy = z;
                                this.$confirm$delegate = mutableState;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                                RelaySectionKt.RelayControls$lambda$36(mutableState, true);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer, int i) {
                                if ((i & 3) == 2 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(977540435, i, -1, "com.wangzan101.mika.settings.ui.RelayControls.<anonymous>.<anonymous> (RelaySection.kt:118)");
                                }
                                String strStringResource = StringResources_androidKt.stringResource(R.string.relay_unpair, composer, 0);
                                composer.startReplaceGroup(5004770);
                                final MutableState<Boolean> mutableState = this.$confirm$delegate;
                                Object objRememberedValue = composer.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$RelayControls$4$5$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return RelaySectionKt.AnonymousClass4.AnonymousClass5.invoke$lambda$1$lambda$0(mutableState);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                ControlsKt.MikaButton(strStringResource, (Function0) objRememberedValue, null, ButtonKind.Text, ButtonSize.Small, !this.$busy, composer, 27696, 4);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer3, int i18) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i18 & 17) == 16 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1470040523, i18, -1, "com.wangzan101.mika.settings.ui.RelayControls.<anonymous> (RelaySection.kt:103)");
                            }
                            ImageVector link = MikaIcons.INSTANCE.getLink();
                            String strStringResource = StringResources_androidKt.stringResource(R.string.relay_enable, composer3, 0);
                            String strStringResource2 = StringResources_androidKt.stringResource(i17, composer3, 0);
                            final RelayConfig relayConfig = config;
                            final Function1<Boolean, Unit> function7 = onEnabled;
                            final boolean z8 = z;
                            RowsKt.m9161ListRowkE2Emc(link, strStringResource, strStringResource2, true, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1361769718, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt.RelayControls.4.1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                                    invoke(rowScope, composer4, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer4, int i19) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i19 & 17) == 16 && composer4.getSkipping()) {
                                        composer4.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1361769718, i19, -1, "com.wangzan101.mika.settings.ui.RelayControls.<anonymous>.<anonymous> (RelaySection.kt:104)");
                                    }
                                    ControlsKt.MikaSwitch(relayConfig.getEnabled(), function7, TestTagKt.testTag(Modifier.INSTANCE, "relay-enabled"), !z8, composer4, 384, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer3, 54), composer3, 3078, 3072, 8176);
                            String strStringResource3 = StringResources_androidKt.stringResource(R.string.relay_device_access, composer3, 0);
                            String strStringResource4 = StringResources_androidKt.stringResource(R.string.relay_device_access_sub, composer3, 0);
                            final RelayConfig relayConfig2 = config;
                            final Function1<Boolean, Unit> function8 = function5;
                            final boolean z9 = z;
                            RowsKt.m9161ListRowkE2Emc(null, strStringResource3, null, false, 0L, null, null, null, 0L, null, null, 0, strStringResource4, ComposableLambdaKt.rememberComposableLambda(-1527119039, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt.RelayControls.4.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                                    invoke(rowScope, composer4, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer4, int i19) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i19 & 17) == 16 && composer4.getSkipping()) {
                                        composer4.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1527119039, i19, -1, "com.wangzan101.mika.settings.ui.RelayControls.<anonymous>.<anonymous> (RelaySection.kt:107)");
                                    }
                                    ControlsKt.MikaSwitch(relayConfig2.getDeviceAccess(), function8, TestTagKt.testTag(Modifier.INSTANCE, "relay-device-access"), !z9, composer4, 384, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer3, 54), composer3, 6, 3072, 4092);
                            RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.relay_gateway, composer3, 0), config.getGateway(), false, 0L, null, null, null, 0L, null, null, 0, null, null, composer3, 6, 0, 16376);
                            final boolean z10 = z7;
                            final Function0<Unit> function9 = onCopyAddress;
                            final boolean z11 = z;
                            final Function0<Unit> function10 = onCopyConfig;
                            PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(826309020, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt.RelayControls.4.3
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                    invoke(composer4, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer4, int i19) {
                                    if ((i19 & 3) == 2 && composer4.getSkipping()) {
                                        composer4.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(826309020, i19, -1, "com.wangzan101.mika.settings.ui.RelayControls.<anonymous>.<anonymous> (RelaySection.kt:111)");
                                    }
                                    ControlsKt.MikaButton(StringResources_androidKt.stringResource(z10 ? R.string.relay_copy_address : R.string.relay_copy_gateway, composer4, 0), function9, null, null, ButtonSize.Small, !z11, composer4, CpioConstants.C_ISBLK, 12);
                                    ControlsKt.MikaButton(StringResources_androidKt.stringResource(z10 ? R.string.mcp_copy_config : R.string.mcp_copy_command, composer4, 0), function10, null, ButtonKind.Tonal, ButtonSize.Small, !z11, composer4, 27648, 4);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer3, 54), composer3, 48, 1);
                            composer3.startReplaceGroup(-335265661);
                            if (!z7) {
                                final Function0<Unit> function11 = function6;
                                final boolean z12 = z;
                                PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(57564535, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt.RelayControls.4.4
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                        invoke(composer4, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer4, int i19) {
                                        if ((i19 & 3) == 2 && composer4.getSkipping()) {
                                            composer4.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(57564535, i19, -1, "com.wangzan101.mika.settings.ui.RelayControls.<anonymous>.<anonymous> (RelaySection.kt:115)");
                                        }
                                        ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.mcp_copy_token, composer4, 0), function11, null, ButtonKind.Tonal, ButtonSize.Small, !z12, composer4, 27648, 4);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer3, 54), composer3, 48, 1);
                            }
                            composer3.endReplaceGroup();
                            PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(977540435, true, new AnonymousClass5(z, mutableState4), composer3, 54), composer3, 48, 1);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 48, 1);
                    composer2.startReplaceGroup(-195714801);
                    if (z4) {
                        i15 = 0;
                    } else {
                        String gateway = config.getGateway();
                        Intrinsics.checkNotNull(gateway);
                        i15 = 0;
                        McpScreenKt.CommandText("mika connect --url " + StringsKt.removeSuffix(gateway, (CharSequence) "/") + " --token-file /path/to/token", null, composer2, 0, 2);
                    }
                    composer2.endReplaceGroup();
                    if (z4) {
                        i16 = R.string.relay_client_help;
                    } else {
                        i16 = R.string.relay_cli_help;
                    }
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(i16, composer2, i15), null, 0L, composer2, 0, 6);
                    composer2.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1775052275);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1566776844, true, new AnonymousClass3(z, mutableState, mutableState2, onPair), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    composerStartRestartGroup.endReplaceGroup();
                    i14 = 54;
                    mutableState4 = mutableState3;
                    composer2 = composerStartRestartGroup;
                    z5 = true;
                }
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.relay_intro, composer2, 0), null, 0L, composer2, 0, 6);
                composer2.startReplaceGroup(-195706081);
                if (z2) {
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.relay_failed, composer2, 0), null, 0L, composer2, 0, 6);
                }
                composer2.endReplaceGroup();
                if (RelayControls$lambda$35(mutableState4)) {
                    composer2.startReplaceGroup(5004770);
                    objRememberedValue4 = composer2.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        mutableState5 = mutableState4;
                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RelaySectionKt.RelayControls$lambda$38$lambda$37(mutableState5);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue4);
                    } else {
                        mutableState5 = mutableState4;
                    }
                    composer2.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue4, null, ComposableSingletons$RelaySectionKt.INSTANCE.getLambda$1371999654$app_release(), ComposableSingletons$RelaySectionKt.INSTANCE.getLambda$1817536965$app_release(), ComposableLambdaKt.rememberComposableLambda(-2031893020, z5, new AnonymousClass6(onUnpair, mutableState5), composer2, i14), ComposableLambdaKt.rememberComposableLambda(-1586355709, z5, new AnonymousClass7(mutableState5), composer2, i14), null, composer2, 224646, 66);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z6 = z4;
                function4 = function3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Function0<Unit> function7 = function2;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RelaySectionKt.RelayControls$lambda$39(config, state, z, z2, onPair, onEnabled, onUnpair, onCopyAddress, onCopyConfig, z6, function7, function4, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 = 100663296;
        i4 |= i5;
        i6 = i3 & 512;
        if (i6 != 0) {
            i4 |= LZMA2Options.DICT_SIZE_MAX;
        } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
            if (composerStartRestartGroup.changed(z3)) {
                i7 = 536870912;
            } else {
                i7 = 268435456;
            }
            i4 |= i7;
        }
        i8 = i3 & 1024;
        if (i8 != 0) {
            i9 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (composerStartRestartGroup.changedInstance(function0)) {
                i10 = 4;
            } else {
                i10 = 2;
            }
            i9 = i2 | i10;
        } else {
            i9 = i2;
        }
        i11 = i3 & 2048;
        if (i11 != 0) {
            i9 |= 48;
        } else if ((i2 & 48) == 0) {
            i9 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        i12 = i9;
        if ((i4 & 306783379) != 306783378) {
            if (i6 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            if (i8 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                composerStartRestartGroup.endReplaceGroup();
                function2 = (Function0) objRememberedValue6;
            } else {
                function2 = function0;
            }
            if (i11 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RelaySectionKt.RelayControls$lambda$27$lambda$26(((Boolean) obj).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                function3 = (Function1) objRememberedValue5;
            } else {
                function3 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1962212766, i4, i12, "com.wangzan101.mika.settings.ui.RelayControls (RelaySection.kt:75)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                c = 2;
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                c = 2;
            }
            mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            if (config.getPaired()) {
                composerStartRestartGroup.startReplaceGroup(-1775052275);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1566776844, true, new AnonymousClass3(z, mutableState, mutableState2, onPair), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                composerStartRestartGroup.endReplaceGroup();
                i14 = 54;
                mutableState4 = mutableState3;
                composer2 = composerStartRestartGroup;
                z5 = true;
            } else {
                composerStartRestartGroup.startReplaceGroup(-1773949729);
                if (!config.getEnabled()) {
                    i13 = R.string.relay_disabled;
                } else if (state == RelayState.Online) {
                    i13 = R.string.relay_online;
                } else if (state == RelayState.Unauthorized) {
                    i13 = R.string.relay_unauthorized;
                } else if (state == RelayState.Incompatible) {
                    i13 = R.string.relay_incompatible;
                } else if (state == RelayState.Offline) {
                    i13 = R.string.relay_offline;
                } else {
                    i13 = R.string.relay_connecting;
                }
                final int i18 = i13;
                mutableState4 = mutableState3;
                final boolean z8 = z4;
                composer2 = composerStartRestartGroup;
                i14 = 54;
                final Function1<? super Boolean, Unit> function8 = function3;
                z5 = true;
                final Function0<Unit> function9 = function2;
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1470040523, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt.RelayControls.4
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                        invoke(columnScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.RelaySectionKt$RelayControls$4$5, reason: invalid class name */
                    /* JADX INFO: compiled from: RelaySection.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
                        final /* synthetic */ boolean $busy;
                        final /* synthetic */ MutableState<Boolean> $confirm$delegate;

                        AnonymousClass5(boolean z, MutableState<Boolean> mutableState) {
                            this.$busy = z;
                            this.$confirm$delegate = mutableState;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                            RelaySectionKt.RelayControls$lambda$36(mutableState, true);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer, int i) {
                            if ((i & 3) == 2 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(977540435, i, -1, "com.wangzan101.mika.settings.ui.RelayControls.<anonymous>.<anonymous> (RelaySection.kt:118)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.relay_unpair, composer, 0);
                            composer.startReplaceGroup(5004770);
                            final MutableState mutableState = this.$confirm$delegate;
                            Object objRememberedValue = composer.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$RelayControls$4$5$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RelaySectionKt.AnonymousClass4.AnonymousClass5.invoke$lambda$1$lambda$0(mutableState);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            ControlsKt.MikaButton(strStringResource, (Function0) objRememberedValue, null, ButtonKind.Text, ButtonSize.Small, !this.$busy, composer, 27696, 4);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer3, int i19) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i19 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1470040523, i19, -1, "com.wangzan101.mika.settings.ui.RelayControls.<anonymous> (RelaySection.kt:103)");
                        }
                        ImageVector link = MikaIcons.INSTANCE.getLink();
                        String strStringResource = StringResources_androidKt.stringResource(R.string.relay_enable, composer3, 0);
                        String strStringResource2 = StringResources_androidKt.stringResource(i18, composer3, 0);
                        final RelayConfig relayConfig = config;
                        final Function1<? super Boolean, Unit> function10 = onEnabled;
                        final boolean z9 = z;
                        RowsKt.m9161ListRowkE2Emc(link, strStringResource, strStringResource2, true, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1361769718, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt.RelayControls.4.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                                invoke(rowScope, composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer4, int i110) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i110 & 17) == 16 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1361769718, i110, -1, "com.wangzan101.mika.settings.ui.RelayControls.<anonymous>.<anonymous> (RelaySection.kt:104)");
                                }
                                ControlsKt.MikaSwitch(relayConfig.getEnabled(), function10, TestTagKt.testTag(Modifier.INSTANCE, "relay-enabled"), !z9, composer4, 384, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer3, 54), composer3, 3078, 3072, 8176);
                        String strStringResource3 = StringResources_androidKt.stringResource(R.string.relay_device_access, composer3, 0);
                        String strStringResource4 = StringResources_androidKt.stringResource(R.string.relay_device_access_sub, composer3, 0);
                        final RelayConfig relayConfig2 = config;
                        final Function1<? super Boolean, Unit> function11 = function8;
                        final boolean z10 = z;
                        RowsKt.m9161ListRowkE2Emc(null, strStringResource3, null, false, 0L, null, null, null, 0L, null, null, 0, strStringResource4, ComposableLambdaKt.rememberComposableLambda(-1527119039, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt.RelayControls.4.2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                                invoke(rowScope, composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer4, int i110) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i110 & 17) == 16 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1527119039, i110, -1, "com.wangzan101.mika.settings.ui.RelayControls.<anonymous>.<anonymous> (RelaySection.kt:107)");
                                }
                                ControlsKt.MikaSwitch(relayConfig2.getDeviceAccess(), function11, TestTagKt.testTag(Modifier.INSTANCE, "relay-device-access"), !z10, composer4, 384, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer3, 54), composer3, 6, 3072, 4092);
                        RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.relay_gateway, composer3, 0), config.getGateway(), false, 0L, null, null, null, 0L, null, null, 0, null, null, composer3, 6, 0, 16376);
                        final boolean z11 = z8;
                        final Function0<Unit> function12 = onCopyAddress;
                        final boolean z12 = z;
                        final Function0<Unit> function13 = onCopyConfig;
                        PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(826309020, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt.RelayControls.4.3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                invoke(composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer4, int i110) {
                                if ((i110 & 3) == 2 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(826309020, i110, -1, "com.wangzan101.mika.settings.ui.RelayControls.<anonymous>.<anonymous> (RelaySection.kt:111)");
                                }
                                ControlsKt.MikaButton(StringResources_androidKt.stringResource(z11 ? R.string.relay_copy_address : R.string.relay_copy_gateway, composer4, 0), function12, null, null, ButtonSize.Small, !z12, composer4, CpioConstants.C_ISBLK, 12);
                                ControlsKt.MikaButton(StringResources_androidKt.stringResource(z11 ? R.string.mcp_copy_config : R.string.mcp_copy_command, composer4, 0), function13, null, ButtonKind.Tonal, ButtonSize.Small, !z12, composer4, 27648, 4);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer3, 54), composer3, 48, 1);
                        composer3.startReplaceGroup(-335265661);
                        if (!z8) {
                            final Function0<Unit> function14 = function9;
                            final boolean z13 = z;
                            PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(57564535, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt.RelayControls.4.4
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                    invoke(composer4, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer4, int i110) {
                                    if ((i110 & 3) == 2 && composer4.getSkipping()) {
                                        composer4.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(57564535, i110, -1, "com.wangzan101.mika.settings.ui.RelayControls.<anonymous>.<anonymous> (RelaySection.kt:115)");
                                    }
                                    ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.mcp_copy_token, composer4, 0), function14, null, ButtonKind.Tonal, ButtonSize.Small, !z13, composer4, 27648, 4);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer3, 54), composer3, 48, 1);
                        }
                        composer3.endReplaceGroup();
                        PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(977540435, true, new AnonymousClass5(z, mutableState4), composer3, 54), composer3, 48, 1);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), composer2, 48, 1);
                composer2.startReplaceGroup(-195714801);
                if (z4) {
                    String gateway2 = config.getGateway();
                    Intrinsics.checkNotNull(gateway2);
                    i15 = 0;
                    McpScreenKt.CommandText("mika connect --url " + StringsKt.removeSuffix(gateway2, (CharSequence) "/") + " --token-file /path/to/token", null, composer2, 0, 2);
                } else {
                    i15 = 0;
                }
                composer2.endReplaceGroup();
                if (z4) {
                    i16 = R.string.relay_client_help;
                } else {
                    i16 = R.string.relay_cli_help;
                }
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(i16, composer2, i15), null, 0L, composer2, 0, 6);
                composer2.endReplaceGroup();
            }
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.relay_intro, composer2, 0), null, 0L, composer2, 0, 6);
            composer2.startReplaceGroup(-195706081);
            if (z2) {
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.relay_failed, composer2, 0), null, 0L, composer2, 0, 6);
            }
            composer2.endReplaceGroup();
            if (RelayControls$lambda$35(mutableState4)) {
                composer2.startReplaceGroup(5004770);
                objRememberedValue4 = composer2.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    mutableState5 = mutableState4;
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RelaySectionKt.RelayControls$lambda$38$lambda$37(mutableState5);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue4);
                } else {
                    mutableState5 = mutableState4;
                }
                composer2.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue4, null, ComposableSingletons$RelaySectionKt.INSTANCE.getLambda$1371999654$app_release(), ComposableSingletons$RelaySectionKt.INSTANCE.getLambda$1817536965$app_release(), ComposableLambdaKt.rememberComposableLambda(-2031893020, z5, new AnonymousClass6(onUnpair, mutableState5), composer2, i14), ComposableLambdaKt.rememberComposableLambda(-1586355709, z5, new AnonymousClass7(mutableState5), composer2, i14), null, composer2, 224646, 66);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z6 = z4;
            function4 = function3;
        } else {
            if (i6 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            if (i8 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                composerStartRestartGroup.endReplaceGroup();
                function2 = (Function0) objRememberedValue6;
            } else {
                function2 = function0;
            }
            if (i11 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RelaySectionKt.RelayControls$lambda$27$lambda$26(((Boolean) obj).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                function3 = (Function1) objRememberedValue5;
            } else {
                function3 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1962212766, i4, i12, "com.wangzan101.mika.settings.ui.RelayControls (RelaySection.kt:75)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                c = 2;
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                c = 2;
            }
            mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            if (config.getPaired()) {
                composerStartRestartGroup.startReplaceGroup(-1775052275);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1566776844, true, new AnonymousClass3(z, mutableState, mutableState2, onPair), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                composerStartRestartGroup.endReplaceGroup();
                i14 = 54;
                mutableState4 = mutableState3;
                composer2 = composerStartRestartGroup;
                z5 = true;
            } else {
                composerStartRestartGroup.startReplaceGroup(-1773949729);
                if (!config.getEnabled()) {
                    i13 = R.string.relay_disabled;
                } else if (state == RelayState.Online) {
                    i13 = R.string.relay_online;
                } else if (state == RelayState.Unauthorized) {
                    i13 = R.string.relay_unauthorized;
                } else if (state == RelayState.Incompatible) {
                    i13 = R.string.relay_incompatible;
                } else if (state == RelayState.Offline) {
                    i13 = R.string.relay_offline;
                } else {
                    i13 = R.string.relay_connecting;
                }
                final int i19 = i13;
                mutableState4 = mutableState3;
                final boolean z9 = z4;
                composer2 = composerStartRestartGroup;
                i14 = 54;
                final Function1<? super Boolean, Unit> function10 = function3;
                z5 = true;
                final Function0<Unit> function11 = function2;
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1470040523, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt.RelayControls.4
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                        invoke(columnScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.RelaySectionKt$RelayControls$4$5, reason: invalid class name */
                    /* JADX INFO: compiled from: RelaySection.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
                        final /* synthetic */ boolean $busy;
                        final /* synthetic */ MutableState<Boolean> $confirm$delegate;

                        AnonymousClass5(boolean z, MutableState<Boolean> mutableState) {
                            this.$busy = z;
                            this.$confirm$delegate = mutableState;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                            RelaySectionKt.RelayControls$lambda$36(mutableState, true);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer, int i) {
                            if ((i & 3) == 2 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(977540435, i, -1, "com.wangzan101.mika.settings.ui.RelayControls.<anonymous>.<anonymous> (RelaySection.kt:118)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.relay_unpair, composer, 0);
                            composer.startReplaceGroup(5004770);
                            final MutableState mutableState = this.$confirm$delegate;
                            Object objRememberedValue = composer.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$RelayControls$4$5$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RelaySectionKt.AnonymousClass4.AnonymousClass5.invoke$lambda$1$lambda$0(mutableState);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            ControlsKt.MikaButton(strStringResource, (Function0) objRememberedValue, null, ButtonKind.Text, ButtonSize.Small, !this.$busy, composer, 27696, 4);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer3, int i110) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i110 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1470040523, i110, -1, "com.wangzan101.mika.settings.ui.RelayControls.<anonymous> (RelaySection.kt:103)");
                        }
                        ImageVector link = MikaIcons.INSTANCE.getLink();
                        String strStringResource = StringResources_androidKt.stringResource(R.string.relay_enable, composer3, 0);
                        String strStringResource2 = StringResources_androidKt.stringResource(i19, composer3, 0);
                        final RelayConfig relayConfig = config;
                        final Function1<? super Boolean, Unit> function12 = onEnabled;
                        final boolean z10 = z;
                        RowsKt.m9161ListRowkE2Emc(link, strStringResource, strStringResource2, true, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1361769718, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt.RelayControls.4.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                                invoke(rowScope, composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer4, int i111) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i111 & 17) == 16 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1361769718, i111, -1, "com.wangzan101.mika.settings.ui.RelayControls.<anonymous>.<anonymous> (RelaySection.kt:104)");
                                }
                                ControlsKt.MikaSwitch(relayConfig.getEnabled(), function12, TestTagKt.testTag(Modifier.INSTANCE, "relay-enabled"), !z10, composer4, 384, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer3, 54), composer3, 3078, 3072, 8176);
                        String strStringResource3 = StringResources_androidKt.stringResource(R.string.relay_device_access, composer3, 0);
                        String strStringResource4 = StringResources_androidKt.stringResource(R.string.relay_device_access_sub, composer3, 0);
                        final RelayConfig relayConfig2 = config;
                        final Function1<? super Boolean, Unit> function13 = function10;
                        final boolean z11 = z;
                        RowsKt.m9161ListRowkE2Emc(null, strStringResource3, null, false, 0L, null, null, null, 0L, null, null, 0, strStringResource4, ComposableLambdaKt.rememberComposableLambda(-1527119039, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt.RelayControls.4.2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                                invoke(rowScope, composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer4, int i111) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i111 & 17) == 16 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1527119039, i111, -1, "com.wangzan101.mika.settings.ui.RelayControls.<anonymous>.<anonymous> (RelaySection.kt:107)");
                                }
                                ControlsKt.MikaSwitch(relayConfig2.getDeviceAccess(), function13, TestTagKt.testTag(Modifier.INSTANCE, "relay-device-access"), !z11, composer4, 384, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer3, 54), composer3, 6, 3072, 4092);
                        RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.relay_gateway, composer3, 0), config.getGateway(), false, 0L, null, null, null, 0L, null, null, 0, null, null, composer3, 6, 0, 16376);
                        final boolean z12 = z9;
                        final Function0<Unit> function14 = onCopyAddress;
                        final boolean z13 = z;
                        final Function0<Unit> function15 = onCopyConfig;
                        PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(826309020, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt.RelayControls.4.3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                invoke(composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer4, int i111) {
                                if ((i111 & 3) == 2 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(826309020, i111, -1, "com.wangzan101.mika.settings.ui.RelayControls.<anonymous>.<anonymous> (RelaySection.kt:111)");
                                }
                                ControlsKt.MikaButton(StringResources_androidKt.stringResource(z12 ? R.string.relay_copy_address : R.string.relay_copy_gateway, composer4, 0), function14, null, null, ButtonSize.Small, !z13, composer4, CpioConstants.C_ISBLK, 12);
                                ControlsKt.MikaButton(StringResources_androidKt.stringResource(z12 ? R.string.mcp_copy_config : R.string.mcp_copy_command, composer4, 0), function15, null, ButtonKind.Tonal, ButtonSize.Small, !z13, composer4, 27648, 4);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer3, 54), composer3, 48, 1);
                        composer3.startReplaceGroup(-335265661);
                        if (!z9) {
                            final Function0<Unit> function16 = function11;
                            final boolean z14 = z;
                            PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(57564535, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt.RelayControls.4.4
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                    invoke(composer4, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer4, int i111) {
                                    if ((i111 & 3) == 2 && composer4.getSkipping()) {
                                        composer4.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(57564535, i111, -1, "com.wangzan101.mika.settings.ui.RelayControls.<anonymous>.<anonymous> (RelaySection.kt:115)");
                                    }
                                    ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.mcp_copy_token, composer4, 0), function16, null, ButtonKind.Tonal, ButtonSize.Small, !z14, composer4, 27648, 4);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer3, 54), composer3, 48, 1);
                        }
                        composer3.endReplaceGroup();
                        PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(977540435, true, new AnonymousClass5(z, mutableState4), composer3, 54), composer3, 48, 1);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), composer2, 48, 1);
                composer2.startReplaceGroup(-195714801);
                if (z4) {
                    String gateway3 = config.getGateway();
                    Intrinsics.checkNotNull(gateway3);
                    i15 = 0;
                    McpScreenKt.CommandText("mika connect --url " + StringsKt.removeSuffix(gateway3, (CharSequence) "/") + " --token-file /path/to/token", null, composer2, 0, 2);
                } else {
                    i15 = 0;
                }
                composer2.endReplaceGroup();
                if (z4) {
                    i16 = R.string.relay_client_help;
                } else {
                    i16 = R.string.relay_cli_help;
                }
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(i16, composer2, i15), null, 0L, composer2, 0, 6);
                composer2.endReplaceGroup();
            }
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.relay_intro, composer2, 0), null, 0L, composer2, 0, 6);
            composer2.startReplaceGroup(-195706081);
            if (z2) {
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.relay_failed, composer2, 0), null, 0L, composer2, 0, 6);
            }
            composer2.endReplaceGroup();
            if (RelayControls$lambda$35(mutableState4)) {
                composer2.startReplaceGroup(5004770);
                objRememberedValue4 = composer2.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    mutableState5 = mutableState4;
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RelaySectionKt.RelayControls$lambda$38$lambda$37(mutableState5);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue4);
                } else {
                    mutableState5 = mutableState4;
                }
                composer2.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue4, null, ComposableSingletons$RelaySectionKt.INSTANCE.getLambda$1371999654$app_release(), ComposableSingletons$RelaySectionKt.INSTANCE.getLambda$1817536965$app_release(), ComposableLambdaKt.rememberComposableLambda(-2031893020, z5, new AnonymousClass6(onUnpair, mutableState5), composer2, i14), ComposableLambdaKt.rememberComposableLambda(-1586355709, z5, new AnonymousClass7(mutableState5), composer2, i14), null, composer2, 224646, 66);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z6 = z4;
            function4 = function3;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0 function12 = function2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RelaySectionKt.RelayControls$lambda$39(config, state, z, z2, onPair, onEnabled, onUnpair, onCopyAddress, onCopyConfig, z6, function12, function4, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RelayControls$lambda$27$lambda$26(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String RelayControls$lambda$29(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String RelayControls$lambda$32(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean RelayControls$lambda$35(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RelayControls$lambda$36(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.RelaySectionKt$RelayControls$3, reason: invalid class name */
    /* JADX INFO: compiled from: RelaySection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ boolean $busy;
        final /* synthetic */ MutableState<String> $code$delegate;
        final /* synthetic */ MutableState<String> $gateway$delegate;
        final /* synthetic */ Function2<String, String, Unit> $onPair;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(boolean z, MutableState<String> mutableState, MutableState<String> mutableState2, Function2<? super String, ? super String, Unit> function2) {
            this.$busy = z;
            this.$gateway$delegate = mutableState;
            this.$code$delegate = mutableState2;
            this.$onPair = function2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(boolean z, MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (!z) {
                RelaySectionKt.RelayControls$lambda$30(mutableState, StringsKt.take(it, 2048));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(boolean z, MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (!z) {
                RelaySectionKt.RelayControls$lambda$33(mutableState, StringsKt.take(it, 64));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.RelaySectionKt$RelayControls$3$3, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: RelaySection.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C02423 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ boolean $busy;
            final /* synthetic */ MutableState<String> $code$delegate;
            final /* synthetic */ MutableState<String> $gateway$delegate;
            final /* synthetic */ Function2<String, String, Unit> $onPair;
            final /* synthetic */ ColumnScope $this_GroupCard;

            /* JADX WARN: Multi-variable type inference failed */
            C02423(boolean z, ColumnScope columnScope, Function2<? super String, ? super String, Unit> function2, MutableState<String> mutableState, MutableState<String> mutableState2) {
                this.$busy = z;
                this.$this_GroupCard = columnScope;
                this.$onPair = function2;
                this.$code$delegate = mutableState;
                this.$gateway$delegate = mutableState2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                int length;
                Object objM9749constructorimpl;
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1717460603, i, -1, "com.wangzan101.mika.settings.ui.RelayControls.<anonymous>.<anonymous> (RelaySection.kt:87)");
                }
                boolean z = false;
                String strStringResource = StringResources_androidKt.stringResource(this.$busy ? R.string.relay_busy : R.string.relay_pair, composer, 0);
                ButtonSize buttonSize = ButtonSize.Small;
                if (!this.$busy && 8 <= (length = StringsKt.trim((CharSequence) RelaySectionKt.RelayControls$lambda$32(this.$code$delegate)).toString().length()) && length < 65) {
                    MutableState<String> mutableState = this.$gateway$delegate;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(RelayGateway.Companion.parse$default(RelayGateway.INSTANCE, RelaySectionKt.RelayControls$lambda$29(mutableState), false, 2, null));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m9756isSuccessimpl(objM9749constructorimpl)) {
                        z = true;
                    }
                }
                boolean z2 = z;
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "relay-pair");
                composer.startReplaceGroup(-1746271574);
                boolean zChanged = composer.changed(this.$onPair);
                final Function2<String, String, Unit> function2 = this.$onPair;
                final MutableState<String> mutableState2 = this.$gateway$delegate;
                final MutableState<String> mutableState3 = this.$code$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$RelayControls$3$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RelaySectionKt.AnonymousClass3.C02423.invoke$lambda$2$lambda$1(function2, mutableState2, mutableState3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                ControlsKt.MikaButton(strStringResource, (Function0) objRememberedValue, modifierTestTag, null, buttonSize, z2, composer, 24960, 8);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1(Function2 function2, MutableState mutableState, MutableState mutableState2) {
                function2.invoke(StringsKt.trim((CharSequence) RelaySectionKt.RelayControls$lambda$29(mutableState)).toString(), StringsKt.trim((CharSequence) RelaySectionKt.RelayControls$lambda$32(mutableState2)).toString());
                RelaySectionKt.RelayControls$lambda$33(mutableState2, "");
                return Unit.INSTANCE;
            }
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 6) == 0) {
                i2 = i | (composer.changed(GroupCard) ? 4 : 2);
            } else {
                i2 = i;
            }
            if ((i2 & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1566776844, i2, -1, "com.wangzan101.mika.settings.ui.RelayControls.<anonymous> (RelaySection.kt:81)");
            }
            RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getLink(), StringResources_androidKt.stringResource(R.string.relay_pair_title, composer, 0), null, true, 0L, null, null, null, 0L, null, null, 0, StringResources_androidKt.stringResource(R.string.relay_pair_sub, composer, 0), null, composer, 3078, 0, 12276);
            String strStringResource = StringResources_androidKt.stringResource(R.string.relay_gateway, composer, 0);
            String strRelayControls$lambda$29 = RelaySectionKt.RelayControls$lambda$29(this.$gateway$delegate);
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$busy);
            final boolean z = this.$busy;
            final MutableState<String> mutableState = this.$gateway$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$RelayControls$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RelaySectionKt.AnonymousClass3.invoke$lambda$1$lambda$0(z, mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            RowsKt.m9160InputRowzpcZPOU(strStringResource, strRelayControls$lambda$29, (Function1) objRememberedValue, "https://mika.example.com", false, KeyboardType.INSTANCE.m6028getUriPjHm6EE(), false, 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "relay-gateway"), null, null, null, null, composer, 100862976, 0, 7888);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.relay_code, composer, 0);
            String strRelayControls$lambda$32 = RelaySectionKt.RelayControls$lambda$32(this.$code$delegate);
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.relay_code_hint, composer, 0);
            int iM6024getPasswordPjHm6EE = KeyboardType.INSTANCE.m6024getPasswordPjHm6EE();
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "relay-code");
            composer.startReplaceGroup(-1633490746);
            boolean zChanged2 = composer.changed(this.$busy);
            final boolean z2 = this.$busy;
            final MutableState<String> mutableState2 = this.$code$delegate;
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$RelayControls$3$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RelaySectionKt.AnonymousClass3.invoke$lambda$3$lambda$2(z2, mutableState2, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            RowsKt.m9160InputRowzpcZPOU(strStringResource2, strRelayControls$lambda$32, (Function1) objRememberedValue2, strStringResource3, false, iM6024getPasswordPjHm6EE, true, 0.0f, modifierTestTag, null, null, null, null, composer, 102432768, 0, 7824);
            PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(-1717460603, true, new C02423(this.$busy, GroupCard, this.$onPair, this.$code$delegate, this.$gateway$delegate), composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RelayControls$lambda$38$lambda$37(MutableState mutableState) {
        RelayControls$lambda$36(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.RelaySectionKt$RelayControls$6, reason: invalid class name */
    /* JADX INFO: compiled from: RelaySection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirm$delegate;
        final /* synthetic */ Function0<Unit> $onUnpair;

        AnonymousClass6(Function0<Unit> function0, MutableState<Boolean> mutableState) {
            this.$onUnpair = function0;
            this.$confirm$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function0 function0, MutableState mutableState) {
            RelaySectionKt.RelayControls$lambda$36(mutableState, false);
            function0.invoke();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2031893020, i, -1, "com.wangzan101.mika.settings.ui.RelayControls.<anonymous> (RelaySection.kt:128)");
            }
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$onUnpair);
            final Function0<Unit> function0 = this.$onUnpair;
            final MutableState<Boolean> mutableState = this.$confirm$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$RelayControls$6$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RelaySectionKt.AnonymousClass6.invoke$lambda$1$lambda$0(function0, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$RelaySectionKt.INSTANCE.m8492getLambda$1616605689$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.RelaySectionKt$RelayControls$7, reason: invalid class name */
    /* JADX INFO: compiled from: RelaySection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass7 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirm$delegate;

        AnonymousClass7(MutableState<Boolean> mutableState) {
            this.$confirm$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            RelaySectionKt.RelayControls$lambda$36(mutableState, false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1586355709, i, -1, "com.wangzan101.mika.settings.ui.RelayControls.<anonymous> (RelaySection.kt:129)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$confirm$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.RelaySectionKt$RelayControls$7$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RelaySectionKt.AnonymousClass7.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$RelaySectionKt.INSTANCE.m8491getLambda$1171068378$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    private static final RelayConfig RelaySection$lambda$0(State<RelayConfig> state) {
        return state.getValue();
    }

    private static final RelayState RelaySection$lambda$1(State<? extends RelayState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RelayControls$lambda$30(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RelayControls$lambda$33(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}
