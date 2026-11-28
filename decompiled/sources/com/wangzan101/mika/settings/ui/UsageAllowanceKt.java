package com.wangzan101.mika.settings.ui;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.model.usage.AllowanceMoney;
import com.wangzan101.mika.core.model.usage.AllowanceSource;
import com.wangzan101.mika.core.model.usage.ProviderAllowance;
import com.wangzan101.mika.core.model.usage.ProviderAllowanceClient;
import com.wangzan101.mika.core.model.usage.ResetPeriod;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.AllowanceRoute;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.text.NumberFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: UsageAllowance.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a7\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\u000eH\u0001¢\u0006\u0002\u0010\u0010\u001aQ\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\u000eH\u0003¢\u0006\u0002\u0010\u001b\u001a\u0010\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002\u001a\u0010\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020!H\u0002\"\u001b\u0010\u0000\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003¨\u0006\"²\u0006\u0016\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00160$X\u008a\u0084\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u008e\u0002²\u0006\f\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u008a\u008e\u0002²\u0006\f\u0010%\u001a\u0004\u0018\u00010&X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u001aX\u008a\u008e\u0002"}, d2 = {"allowanceClient", "Lcom/wangzan101/mika/core/model/usage/ProviderAllowanceClient;", "getAllowanceClient", "()Lcom/wangzan101/mika/core/model/usage/ProviderAllowanceClient;", "allowanceClient$delegate", "Lkotlin/Lazy;", "UsageAllowanceCard", "", "providers", "", "Lcom/wangzan101/mika/settings/Provider;", "store", "Lcom/wangzan101/mika/settings/ProviderStore;", "onOpenUrl", "Lkotlin/Function1;", "", "(Ljava/util/List;Lcom/wangzan101/mika/settings/ProviderStore;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "AllowanceRow", "provider", "route", "Lcom/wangzan101/mika/settings/AllowanceRoute;", "revision", "", "refresh", "", "first", "", "(Lcom/wangzan101/mika/settings/Provider;Lcom/wangzan101/mika/settings/AllowanceRoute;Lcom/wangzan101/mika/settings/ProviderStore;JIZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "allowanceText", "value", "Lcom/wangzan101/mika/core/model/usage/ProviderAllowance;", "formatAmount", "money", "Lcom/wangzan101/mika/core/model/usage/AllowanceMoney;", "app_release", "revisions", "", "updated", "Ljava/time/Instant;", "loading"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UsageAllowanceKt {
    private static final Lazy allowanceClient$delegate = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.settings.ui.UsageAllowanceKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UsageAllowanceKt.allowanceClient_delegate$lambda$0();
        }
    });

    /* JADX INFO: compiled from: UsageAllowance.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResetPeriod.values().length];
            try {
                iArr[ResetPeriod.Daily.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ResetPeriod.Weekly.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ResetPeriod.Monthly.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AllowanceRow$lambda$25(Provider provider, AllowanceRoute allowanceRoute, ProviderStore providerStore, long j, int i, boolean z, Function1 function1, int i2, Composer composer, int i3) {
        AllowanceRow(provider, allowanceRoute, providerStore, j, i, z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UsageAllowanceCard$lambda$1(List list, ProviderStore providerStore, Function1 function1, int i, Composer composer, int i2) {
        UsageAllowanceCard(list, providerStore, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UsageAllowanceCard$lambda$8(List list, ProviderStore providerStore, Function1 function1, int i, Composer composer, int i2) {
        UsageAllowanceCard(list, providerStore, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderAllowanceClient allowanceClient_delegate$lambda$0() {
        return new ProviderAllowanceClient(ProviderStore.INSTANCE.getModelHttp());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderAllowanceClient getAllowanceClient() {
        return (ProviderAllowanceClient) allowanceClient$delegate.getValue();
    }

    public static final void UsageAllowanceCard(final List<Provider> providers, final ProviderStore store, final Function1<? super String, Unit> onOpenUrl, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(onOpenUrl, "onOpenUrl");
        Composer composerStartRestartGroup = composer.startRestartGroup(728649261);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(providers) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(store) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onOpenUrl) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(728649261, i2, -1, "com.wangzan101.mika.settings.ui.UsageAllowanceCard (UsageAllowance.kt:50)");
            }
            if (providers.isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.UsageAllowanceKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return UsageAllowanceKt.UsageAllowanceCard$lambda$1(providers, store, onOpenUrl, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(providers);
            ArrayList arrayListRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || arrayListRememberedValue == Composer.INSTANCE.getEmpty()) {
                List<Provider> list = providers;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (Provider provider : list) {
                    arrayList.add(TuplesKt.to(provider, AllowanceRoute.INSTANCE.forProvider(provider)));
                }
                arrayListRememberedValue = arrayList;
                composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
            }
            List list2 = (List) arrayListRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            State stateCollectAsState = SnapshotStateKt.collectAsState(store.getProviderKeyRevisions$app_release(), null, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-688656128, true, new AnonymousClass2(list2, (MutableIntState) objRememberedValue, store, onOpenUrl, stateCollectAsState), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.UsageAllowanceKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UsageAllowanceKt.UsageAllowanceCard$lambda$8(providers, store, onOpenUrl, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.UsageAllowanceKt$UsageAllowanceCard$2, reason: invalid class name */
    /* JADX INFO: compiled from: UsageAllowance.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Function1<String, Unit> $onOpenUrl;
        final /* synthetic */ MutableIntState $refresh$delegate;
        final /* synthetic */ State<Map<String, Long>> $revisions$delegate;
        final /* synthetic */ List<Pair<Provider, AllowanceRoute>> $routes;
        final /* synthetic */ ProviderStore $store;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(List<Pair<Provider, AllowanceRoute>> list, MutableIntState mutableIntState, ProviderStore providerStore, Function1<? super String, Unit> function1, State<? extends Map<String, Long>> state) {
            this.$routes = list;
            this.$refresh$delegate = mutableIntState;
            this.$store = providerStore;
            this.$onOpenUrl = function1;
            this.$revisions$delegate = state;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1(MutableIntState mutableIntState) {
            UsageAllowanceKt.UsageAllowanceCard$lambda$7(mutableIntState, UsageAllowanceKt.UsageAllowanceCard$lambda$6(mutableIntState) + 1);
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-688656128, i, -1, "com.wangzan101.mika.settings.ui.UsageAllowanceCard.<anonymous> (UsageAllowance.kt:56)");
            }
            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(4), Dp.m6302constructorimpl(8), 0.0f, 8, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            List<Pair<Provider, AllowanceRoute>> list = this.$routes;
            final MutableIntState mutableIntState = this.$refresh$delegate;
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM687paddingqDBjuR0$default);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.usage_allowance_title, new Object[0]), PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(12), 1, null), MikaTheme.INSTANCE.getColors(composer, 6).getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer, 0, 1572864, 65528);
            composer.startReplaceGroup(1389731221);
            List<Pair<Provider, AllowanceRoute>> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (((AllowanceRoute) ((Pair) it.next()).component2()).getSource() != null) {
                        composer.startReplaceGroup(5004770);
                        Object objRememberedValue = composer.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.UsageAllowanceKt$UsageAllowanceCard$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UsageAllowanceKt.AnonymousClass2.invoke$lambda$3$lambda$2$lambda$1(mutableIntState);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$UsageAllowanceKt.INSTANCE.getLambda$2037206212$app_release(), composer, 805306374, 510);
                        break;
                    }
                }
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            List<Pair<Provider, AllowanceRoute>> list3 = this.$routes;
            ProviderStore providerStore = this.$store;
            Function1<String, Unit> function1 = this.$onOpenUrl;
            State<Map<String, Long>> state = this.$revisions$delegate;
            MutableIntState mutableIntState2 = this.$refresh$delegate;
            int i2 = 0;
            for (Object obj : list3) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Pair pair = (Pair) obj;
                Provider provider = (Provider) pair.component1();
                AllowanceRoute allowanceRoute = (AllowanceRoute) pair.component2();
                composer.startMovableGroup(-89519370, provider.getId());
                Long l = (Long) UsageAllowanceKt.UsageAllowanceCard$lambda$4(state).get(provider.getId());
                UsageAllowanceKt.AllowanceRow(provider, allowanceRoute, providerStore, l != null ? l.longValue() : 0L, UsageAllowanceKt.UsageAllowanceCard$lambda$6(mutableIntState2), i2 == 0, function1, composer, 0);
                composer.endMovableGroup();
                i2 = i3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int UsageAllowanceCard$lambda$6(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:154:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:155:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:160:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:163:0x0324  */
    /* JADX WARN: Code duplicated, block: B:164:0x0327  */
    /* JADX WARN: Code duplicated, block: B:166:0x0335  */
    /* JADX WARN: Code duplicated, block: B:171:0x0349  */
    /* JADX WARN: Code duplicated, block: B:175:0x0397  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r26v2, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r26v3 */
    public static final void AllowanceRow(final Provider provider, final AllowanceRoute allowanceRoute, final ProviderStore providerStore, final long j, final int i, final boolean z, final Function1<? super String, Unit> function1, Composer composer, final int i2) {
        int i3;
        int i4;
        Object objMutableStateOf$default;
        MutableState mutableState;
        AllowanceSource allowanceSource;
        MutableState mutableState2;
        int i5;
        String str;
        AllowanceSource allowanceSource2;
        int i6;
        String strTr;
        String str2;
        String strTr2;
        Instant instantAllowanceRow$lambda$13;
        String strTr3;
        final String dashboard;
        boolean zChanged;
        Object objRememberedValue;
        ?? r26;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1099070311);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(provider) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(allowanceRoute) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(providerStore) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(j) ? 2048 : 1024;
        }
        if ((i2 & CpioConstants.C_ISBLK) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 1048576 : 524288;
        }
        int i7 = i3;
        if ((599187 & i7) != 599186 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1099070311, i7, -1, "com.wangzan101.mika.settings.ui.AllowanceRow (UsageAllowance.kt:75)");
            }
            AllowanceSource source = allowanceRoute.getSource();
            String baseUrl = provider.getBaseUrl();
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            int i8 = i7 & 7168;
            int i9 = i7 & 57344;
            boolean zChanged2 = composerStartRestartGroup.changed(baseUrl) | composerStartRestartGroup.changed(source == null ? -1 : source.ordinal()) | (i8 == 2048) | (i9 == 16384);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            String baseUrl2 = provider.getBaseUrl();
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChanged3 = composerStartRestartGroup.changed(baseUrl2) | composerStartRestartGroup.changed(source == null ? -1 : source.ordinal()) | (i8 == 2048);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                objRememberedValue3 = mutableStateMutableStateOf$default;
            }
            MutableState mutableState4 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            String baseUrl3 = provider.getBaseUrl();
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChanged4 = composerStartRestartGroup.changed(baseUrl3) | composerStartRestartGroup.changed(source == null ? -1 : source.ordinal()) | (i8 == 2048) | (i9 == 16384);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                i4 = 2;
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(source != null), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
            } else {
                objMutableStateOf$default = objRememberedValue4;
                i4 = 2;
            }
            MutableState mutableState5 = (MutableState) objMutableStateOf$default;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-355367544);
            if (source != null) {
                Object[] objArr = {provider.getBaseUrl(), source, Long.valueOf(j), Integer.valueOf(i)};
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(providerStore) | composerStartRestartGroup.changedInstance(provider) | (i8 == 2048) | composerStartRestartGroup.changed(source.ordinal()) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changed(mutableState5);
                UsageAllowanceKt$AllowanceRow$1$1 usageAllowanceKt$AllowanceRow$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || usageAllowanceKt$AllowanceRow$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState5;
                    str = null;
                    mutableState2 = mutableState4;
                    allowanceSource = source;
                    i5 = 2;
                    usageAllowanceKt$AllowanceRow$1$1RememberedValue = new UsageAllowanceKt$AllowanceRow$1$1(source, providerStore, provider, j, mutableState3, mutableState2, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(usageAllowanceKt$AllowanceRow$1$1RememberedValue);
                } else {
                    mutableState = mutableState5;
                    allowanceSource = source;
                    mutableState2 = mutableState4;
                    i5 = 2;
                    str = null;
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(objArr, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) usageAllowanceKt$AllowanceRow$1$1RememberedValue, composerStartRestartGroup, 0);
            } else {
                mutableState = mutableState5;
                allowanceSource = source;
                mutableState2 = mutableState4;
                i5 = i4;
                i7 = i7;
                str = null;
            }
            composerStartRestartGroup.endReplaceGroup();
            if (allowanceRoute.getDashboard() != null) {
                allowanceSource2 = allowanceSource;
                i6 = 0;
                strTr = UiTextKt.tr(allowanceSource2 == AllowanceSource.OpenRouter ? R.string.usage_allowance_view_balance : R.string.chatgpt_manage_usage, new Object[0]);
            } else {
                allowanceSource2 = allowanceSource;
                i6 = 0;
                strTr = str;
            }
            ProviderAllowance providerAllowanceAllowanceRow$lambda$10 = AllowanceRow$lambda$10(mutableState3);
            if (AllowanceRow$lambda$16(mutableState)) {
                strTr2 = UiTextKt.tr(R.string.usage_allowance_loading, new Object[i6]);
            } else if (providerAllowanceAllowanceRow$lambda$10 != null) {
                strTr2 = allowanceText(providerAllowanceAllowanceRow$lambda$10);
            } else if (allowanceSource2 != null) {
                strTr2 = UiTextKt.tr(R.string.usage_allowance_unavailable, new Object[i6]);
            } else if (allowanceRoute.getSelfHosted()) {
                strTr2 = UiTextKt.tr(R.string.usage_allowance_self_hosted, new Object[i6]);
            } else {
                if (strTr == null) {
                    strTr2 = UiTextKt.tr(R.string.usage_allowance_unsupported, new Object[i6]);
                } else {
                    str2 = strTr;
                }
                instantAllowanceRow$lambda$13 = AllowanceRow$lambda$13(mutableState2);
                if (instantAllowanceRow$lambda$13 != null) {
                    strTr3 = UiTextKt.tr(R.string.usage_allowance_updated, DateTimeFormatter.ofLocalizedDateTime(FormatStyle.SHORT).withLocale(UiTextKt.uiLocale()).withZone(ZoneId.systemDefault()).format(instantAllowanceRow$lambda$13));
                } else {
                    strTr3 = str;
                }
                String[] strArr = new String[i5];
                strArr[0] = strTr3;
                if (strTr != null || allowanceSource2 == null) {
                    strTr = str;
                }
                strArr[1] = strTr;
                String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.LF, null, null, 0, null, null, 62, null);
                String name = provider.getName();
                dashboard = allowanceRoute.getDashboard();
                composerStartRestartGroup.startReplaceGroup(-355305752);
                if (dashboard == null) {
                    r26 = str;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChanged = composerStartRestartGroup.changed(dashboard) | ((i7 & 3670016) == 1048576);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.UsageAllowanceKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return UsageAllowanceKt.AllowanceRow$lambda$24$lambda$23$lambda$22(function1, dashboard);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    r26 = (Function0) objRememberedValue;
                }
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                RowsKt.m9161ListRowkE2Emc(null, name, str2, z, 0L, null, null, strJoinToString$default, 0L, r26, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1697590682, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.UsageAllowanceKt.AllowanceRow.3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                        invoke(rowScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer3, int i10) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i10 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1697590682, i10, -1, "com.wangzan101.mika.settings.ui.AllowanceRow.<anonymous> (UsageAllowance.kt:121)");
                        }
                        if (allowanceRoute.getDashboard() != null) {
                            RowsKt.RowChevron(composer3, 0);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composer2, ((i7 >> 6) & 7168) | 6, 3072, 7536);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            str2 = strTr2;
            instantAllowanceRow$lambda$13 = AllowanceRow$lambda$13(mutableState2);
            if (instantAllowanceRow$lambda$13 != null) {
                strTr3 = UiTextKt.tr(R.string.usage_allowance_updated, DateTimeFormatter.ofLocalizedDateTime(FormatStyle.SHORT).withLocale(UiTextKt.uiLocale()).withZone(ZoneId.systemDefault()).format(instantAllowanceRow$lambda$13));
            } else {
                strTr3 = str;
            }
            String[] strArr2 = new String[i5];
            strArr2[0] = strTr3;
            if (strTr != null) {
                strTr = str;
            } else {
                strTr = str;
            }
            strArr2[1] = strTr;
            String strJoinToString$default2 = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr2), StringUtils.LF, null, null, 0, null, null, 62, null);
            String name2 = provider.getName();
            dashboard = allowanceRoute.getDashboard();
            composerStartRestartGroup.startReplaceGroup(-355305752);
            if (dashboard == null) {
                r26 = str;
            } else {
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged = composerStartRestartGroup.changed(dashboard) | ((i7 & 3670016) == 1048576);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.UsageAllowanceKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UsageAllowanceKt.AllowanceRow$lambda$24$lambda$23$lambda$22(function1, dashboard);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.UsageAllowanceKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UsageAllowanceKt.AllowanceRow$lambda$24$lambda$23$lambda$22(function1, dashboard);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                r26 = (Function0) objRememberedValue;
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            RowsKt.m9161ListRowkE2Emc(null, name2, str2, z, 0L, null, null, strJoinToString$default2, 0L, r26, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1697590682, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.UsageAllowanceKt.AllowanceRow.3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                    invoke(rowScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope ListRow, Composer composer3, int i10) {
                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                    if ((i10 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1697590682, i10, -1, "com.wangzan101.mika.settings.ui.AllowanceRow.<anonymous> (UsageAllowance.kt:121)");
                    }
                    if (allowanceRoute.getDashboard() != null) {
                        RowsKt.RowChevron(composer3, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composer2, ((i7 >> 6) & 7168) | 6, 3072, 7536);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.UsageAllowanceKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UsageAllowanceKt.AllowanceRow$lambda$25(provider, allowanceRoute, providerStore, j, i, z, function1, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ProviderAllowance AllowanceRow$lambda$10(MutableState<ProviderAllowance> mutableState) {
        return mutableState.getValue();
    }

    private static final Instant AllowanceRow$lambda$13(MutableState<Instant> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean AllowanceRow$lambda$16(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AllowanceRow$lambda$17(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AllowanceRow$lambda$24$lambda$23$lambda$22(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.UsageAllowanceKt$allowanceText$1, reason: invalid class name */
    /* JADX INFO: compiled from: UsageAllowance.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<AllowanceMoney, String> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, UsageAllowanceKt.class, "formatAmount", "formatAmount(Lcom/wangzan101/mika/core/model/usage/AllowanceMoney;)Ljava/lang/String;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(AllowanceMoney p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return UsageAllowanceKt.formatAmount(p0);
        }
    }

    private static final String allowanceText(ProviderAllowance providerAllowance) {
        String strTr;
        if (providerAllowance instanceof ProviderAllowance.Balance) {
            return UiTextKt.tr(R.string.usage_allowance_balance, CollectionsKt.joinToString$default(((ProviderAllowance.Balance) providerAllowance).getAmounts(), " · ", null, null, 0, null, AnonymousClass1.INSTANCE, 30, null));
        }
        if (!(providerAllowance instanceof ProviderAllowance.KeyLimit)) {
            throw new NoWhenBranchMatchedException();
        }
        ProviderAllowance.KeyLimit keyLimit = (ProviderAllowance.KeyLimit) providerAllowance;
        AllowanceMoney remaining = keyLimit.getRemaining();
        if (remaining == null) {
            return UiTextKt.tr(R.string.usage_allowance_no_key_limit, new Object[0]);
        }
        ResetPeriod reset = keyLimit.getReset();
        int i = reset == null ? -1 : WhenMappings.$EnumSwitchMapping$0[reset.ordinal()];
        if (i == -1) {
            strTr = null;
        } else if (i == 1) {
            strTr = UiTextKt.tr(R.string.usage_allowance_reset_daily, new Object[0]);
        } else if (i == 2) {
            strTr = UiTextKt.tr(R.string.usage_allowance_reset_weekly, new Object[0]);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            strTr = UiTextKt.tr(R.string.usage_allowance_reset_monthly, new Object[0]);
        }
        return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{UiTextKt.tr(R.string.usage_allowance_key_limit, formatAmount(remaining)), strTr}), " · ", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String formatAmount(AllowanceMoney allowanceMoney) {
        NumberFormat numberInstance = NumberFormat.getNumberInstance(UiTextKt.uiLocale());
        numberInstance.setMaximumFractionDigits(RangesKt.coerceIn(allowanceMoney.getAmount().stripTrailingZeros().scale(), 2, 12));
        numberInstance.setMinimumFractionDigits(2);
        return numberInstance.format(allowanceMoney.getAmount()) + StringUtils.SPACE + allowanceMoney.getCurrency();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, Long> UsageAllowanceCard$lambda$4(State<? extends Map<String, Long>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UsageAllowanceCard$lambda$7(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
    }
}
