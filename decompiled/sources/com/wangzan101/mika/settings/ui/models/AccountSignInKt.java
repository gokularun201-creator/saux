package com.wangzan101.mika.settings.ui.models;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.GenericFontFamily;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.ui.MainActivityKt;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.ValueTone;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: AccountSignIn.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a*\u0010\u0000\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a=\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u000bH\u0001¢\u0006\u0002\u0010\r\u001a%\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0001¢\u0006\u0002\u0010\u0011\u001a%\u0010\u0012\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0001¢\u0006\u0002\u0010\u0011\u001a7\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010\u0017\u001a+\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00022\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u001dH\u0003¢\u0006\u0002\u0010\u001e\u001a1\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00022\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020%H\u0003¢\u0006\u0004\b&\u0010'\u001a \u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020*2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u0002H\u0002¨\u0006,"}, d2 = {"signInState", "Lkotlin/Triple;", "", "", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;", "kind", "Lcom/wangzan101/mika/settings/ui/models/SignInKind;", "AccountSignInGroup", "", "ui", "onOpen", "Lkotlin/Function1;", "openProvider", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "SignInSheet", "actions", "Lcom/wangzan101/mika/settings/ui/models/SignInSheetActions;", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;Lcom/wangzan101/mika/settings/ui/models/SignInKind;Lcom/wangzan101/mika/settings/ui/models/SignInSheetActions;Landroidx/compose/runtime/Composer;I)V", "SignInSheetBody", "IntroBody", "running", "failure", "busy", "(Lcom/wangzan101/mika/settings/ui/models/SignInKind;ZLjava/lang/String;ZLcom/wangzan101/mika/settings/ui/models/SignInSheetActions;Landroidx/compose/runtime/Composer;I)V", "DeviceCodeBody", "s", "Lcom/wangzan101/mika/settings/ui/models/AccountSignInUi;", "code", "cancel", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/settings/ui/models/AccountSignInUi;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Note", "text", "bg", "Landroidx/compose/ui/graphics/Color;", "fg", "modifier", "Landroidx/compose/ui/Modifier;", "Note-eopBjH0", "(Ljava/lang/String;JJLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "copyAndReopen", "context", "Landroid/content/Context;", ImagesContract.URL, "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AccountSignInKt {

    /* JADX INFO: compiled from: AccountSignIn.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SignInKind.values().length];
            try {
                iArr[SignInKind.ChatGpt.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountSignInGroup$lambda$5(ModelSetupUi modelSetupUi, Function1 function1, Function1 function2, int i, Composer composer, int i2) {
        AccountSignInGroup(modelSetupUi, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeviceCodeBody$lambda$25(AccountSignInUi accountSignInUi, String str, Function0 function0, int i, Composer composer, int i2) {
        DeviceCodeBody(accountSignInUi, str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IntroBody$lambda$22(SignInKind signInKind, boolean z, String str, boolean z2, SignInSheetActions signInSheetActions, int i, Composer composer, int i2) {
        IntroBody(signInKind, z, str, z2, signInSheetActions, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Note_eopBjH0$lambda$26(String str, long j, long j2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m8698NoteeopBjH0(str, j, j2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SignInSheet$lambda$6(ModelSetupUi modelSetupUi, SignInKind signInKind, SignInSheetActions signInSheetActions, int i, Composer composer, int i2) {
        SignInSheet(modelSetupUi, signInKind, signInSheetActions, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SignInSheetBody$lambda$11(ModelSetupUi modelSetupUi, SignInKind signInKind, SignInSheetActions signInSheetActions, int i, Composer composer, int i2) {
        SignInSheetBody(modelSetupUi, signInKind, signInSheetActions, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    public static final Triple<String, Boolean, String> signInState(ModelSetupUi modelSetupUi, SignInKind kind) {
        SubscriptionAccount openRouterAccount;
        Object next;
        boolean zAreEqual;
        SubscriptionAccount xaiAccount;
        Object next2;
        String id;
        Intrinsics.checkNotNullParameter(modelSetupUi, "<this>");
        Intrinsics.checkNotNullParameter(kind, "kind");
        boolean z = false;
        String str = null;
        if (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()] != 1) {
            boolean z2 = kind != SignInKind.Xai ? !((openRouterAccount = modelSetupUi.getOpenRouterAccount()) == null || !openRouterAccount.getSignedIn()) : !((xaiAccount = modelSetupUi.getXaiAccount()) == null || !xaiAccount.getSignedIn());
            Iterator<T> it = modelSetupUi.getProviders().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Provider provider = (Provider) next;
                if (kind == SignInKind.Xai) {
                    zAreEqual = provider.getKind() == ProviderConfig.Kind.Xai;
                } else {
                    zAreEqual = Intrinsics.areEqual(provider.getSignIn(), ProviderStore.OPENROUTER_SIGN_IN);
                }
            } while (!zAreEqual);
            Provider provider2 = (Provider) next;
            String id2 = provider2 != null ? provider2.getId() : null;
            boolean z3 = modelSetupUi.getAccountSignIn().getProvider() == kind.getAccount();
            if (id2 == null || !z2) {
                id2 = null;
            }
            if (z3 && modelSetupUi.getAccountSignIn().getRunning()) {
                z = true;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            String failure = modelSetupUi.getAccountSignIn().getFailure();
            if (failure != null && z3) {
                str = failure;
            }
            return new Triple<>(id2, boolValueOf, str);
        }
        Iterator<T> it2 = modelSetupUi.getProviders().iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (((Provider) next2).getKind() != ProviderConfig.Kind.ChatGpt);
        Provider provider3 = (Provider) next2;
        if (provider3 == null || (id = provider3.getId()) == null) {
            id = null;
        } else {
            ChatGptAccount chatGptAccount = modelSetupUi.getChatGptAccount();
            if (chatGptAccount != null && chatGptAccount.getSignedIn()) {
                z = true;
            }
            if (!z) {
                id = null;
            }
        }
        Boolean boolValueOf2 = Boolean.valueOf(Intrinsics.areEqual(modelSetupUi.getChatGptSignIn(), ListState.Running.INSTANCE));
        ListState chatGptSignIn = modelSetupUi.getChatGptSignIn();
        ListState.Failed failed = chatGptSignIn instanceof ListState.Failed ? (ListState.Failed) chatGptSignIn : null;
        return new Triple<>(id, boolValueOf2, failed != null ? failed.getMessage() : null);
    }

    public static final void AccountSignInGroup(final ModelSetupUi ui, final Function1<? super SignInKind, Unit> onOpen, final Function1<? super String, Unit> openProvider, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(onOpen, "onOpen");
        Intrinsics.checkNotNullParameter(openProvider, "openProvider");
        Composer composerStartRestartGroup = composer.startRestartGroup(1431402587);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(ui) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onOpen) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(openProvider) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1431402587, i2, -1, "com.wangzan101.mika.settings.ui.models.AccountSignInGroup (AccountSignIn.kt:90)");
            }
            RowsKt.GroupLabel(ModelsCopy.INSTANCE.getSIGN_IN_GROUP(), null, composerStartRestartGroup, 0, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1875644562, true, new AnonymousClass1(ui, openProvider, onOpen), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.AccountSignInKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AccountSignInKt.AccountSignInGroup$lambda$5(ui, onOpen, openProvider, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.AccountSignInKt$AccountSignInGroup$1, reason: invalid class name */
    /* JADX INFO: compiled from: AccountSignIn.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Function1<SignInKind, Unit> $onOpen;
        final /* synthetic */ Function1<String, Unit> $openProvider;
        final /* synthetic */ ModelSetupUi $ui;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(ModelSetupUi modelSetupUi, Function1<? super String, Unit> function1, Function1<? super SignInKind, Unit> function2) {
            this.$ui = modelSetupUi;
            this.$openProvider = function1;
            this.$onOpen = function2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1$lambda$0(String str, Function1 function1, Function1 function2, SignInKind signInKind) {
            if (str != null) {
                function1.invoke(str);
            } else {
                function2.invoke(signInKind);
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r23v0 */
        /* JADX WARN: Type inference failed for: r23v1 */
        /* JADX WARN: Type inference failed for: r23v2 */
        /* JADX WARN: Type inference failed for: r26v0 */
        /* JADX WARN: Type inference failed for: r26v1 */
        /* JADX WARN: Type inference failed for: r3v2, types: [boolean] */
        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1875644562, i, -1, "com.wangzan101.mika.settings.ui.models.AccountSignInGroup.<anonymous> (AccountSignIn.kt:93)");
            }
            EnumEntries<SignInKind> entries = SignInKind.getEntries();
            ModelSetupUi modelSetupUi = this.$ui;
            final Function1<String, Unit> function1 = this.$openProvider;
            final Function1<SignInKind, Unit> function2 = this.$onOpen;
            ?? r1 = 0;
            int i2 = 0;
            for (SignInKind signInKind : entries) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final SignInKind signInKind2 = signInKind;
                Triple<String, Boolean, String> tripleSignInState = AccountSignInKt.signInState(modelSetupUi, signInKind2);
                final String strComponent1 = tripleSignInState.component1();
                final boolean zBooleanValue = tripleSignInState.component2().booleanValue();
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "signin-" + signInKind2.getTag());
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), r1);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, r1);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierTestTag);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                String label = signInKind2.getLabel();
                String strSignInRowLine = ModelsCopy.INSTANCE.signInRowLine(signInKind2);
                ?? r23 = i2 == 0 ? 1 : r1;
                composer.startReplaceGroup(-1224400529);
                boolean zChanged = composer.changed(strComponent1) | composer.changed(function1) | composer.changed(function2) | composer.changed(signInKind2.ordinal());
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.AccountSignInKt$AccountSignInGroup$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AccountSignInKt.AnonymousClass1.invoke$lambda$3$lambda$2$lambda$1$lambda$0(strComponent1, function1, function2, signInKind2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(null, label, strSignInRowLine, r23, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-136361720, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.AccountSignInKt$AccountSignInGroup$1$1$1$2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer2, int i4) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i4 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-136361720, i4, -1, "com.wangzan101.mika.settings.ui.models.AccountSignInGroup.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AccountSignIn.kt:100)");
                        }
                        if (zBooleanValue) {
                            composer2.startReplaceGroup(2100375340);
                            RowsKt.RowValue(ModelsCopy.INSTANCE.getSIGN_IN_RUNNING(), null, composer2, 0, 2);
                            composer2.endReplaceGroup();
                        } else if (strComponent1 != null) {
                            composer2.startReplaceGroup(2100378006);
                            Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "signin-" + signInKind2.getTag() + "-signed-in");
                            ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierTestTag2);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor2);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer2);
                            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                            RowsKt.RowValue(ModelsCopy.INSTANCE.getCHATGPT_SIGNED_IN(), ValueTone.Ok, composer2, 48, 0);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(2100382484);
                            RowsKt.RowChevron(composer2, 0);
                            composer2.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 6, 3072, 7664);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                i2 = i3;
                function2 = function2;
                function1 = function1;
                r1 = r1 == true ? 1 : 0;
                modelSetupUi = modelSetupUi;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    public static final void SignInSheet(final ModelSetupUi ui, final SignInKind kind, final SignInSheetActions actions, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Composer composerStartRestartGroup = composer.startRestartGroup(-179744198);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(ui) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(kind.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(actions) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-179744198, i2, -1, "com.wangzan101.mika.settings.ui.models.SignInSheet (AccountSignIn.kt:125)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Function0<Unit> dismiss = actions.getDismiss();
            SheetState sheetStateRememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, composerStartRestartGroup, 6, 2);
            long surface = colors.getSurface();
            composer2 = composerStartRestartGroup;
            ModalBottomSheetKt.m1924ModalBottomSheetdYc4hso(dismiss, null, sheetStateRememberModalBottomSheetState, 0.0f, MikaShapes.INSTANCE.getSheetTop(), surface, 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1131230403, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.AccountSignInKt.SignInSheet.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                    invoke(columnScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope ModalBottomSheet, Composer composer3, int i3) {
                    Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
                    if ((i3 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1131230403, i3, -1, "com.wangzan101.mika.settings.ui.models.SignInSheet.<anonymous> (AccountSignIn.kt:133)");
                    }
                    AccountSignInKt.SignInSheetBody(ui, kind, actions, composer3, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composer2, CpioConstants.C_ISBLK, 384, 4042);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.AccountSignInKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AccountSignInKt.SignInSheet$lambda$6(ui, kind, actions, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void SignInSheetBody(final ModelSetupUi ui, final SignInKind kind, final SignInSheetActions actions, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Composer composerStartRestartGroup = composer.startRestartGroup(1100843064);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(ui) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(kind.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(actions) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1100843064, i2, -1, "com.wangzan101.mika.settings.ui.models.SignInSheetBody (AccountSignIn.kt:139)");
            }
            Triple<String, Boolean, String> tripleSignInState = signInState(ui, kind);
            boolean zBooleanValue = tripleSignInState.component2().booleanValue();
            String strComponent3 = tripleSignInState.component3();
            String userCode = ui.getAccountSignIn().getUserCode();
            if (!zBooleanValue || kind != SignInKind.Xai || StringsKt.isBlank(userCode)) {
                userCode = null;
            }
            float f = 20;
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null)), Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f), 2, null), "signin-sheet-" + kind.getTag());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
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
            if (userCode != null) {
                composerStartRestartGroup.startReplaceGroup(1584709217);
                AccountSignInUi accountSignIn = ui.getAccountSignIn();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                boolean z = ((i2 & 896) == 256) | ((i2 & 112) == 32);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.AccountSignInKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AccountSignInKt.SignInSheetBody$lambda$10$lambda$9$lambda$8(actions, kind);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                DeviceCodeBody(accountSignIn, userCode, (Function0) objRememberedValue, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1584713252);
                IntroBody(kind, zBooleanValue, strComponent3, !zBooleanValue && (Intrinsics.areEqual(ui.getChatGptSignIn(), ListState.Running.INSTANCE) || ui.getAccountSignIn().getRunning()), actions, composerStartRestartGroup, ((i2 >> 3) & 14) | ((i2 << 6) & 57344));
                composerStartRestartGroup.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.AccountSignInKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AccountSignInKt.SignInSheetBody$lambda$11(ui, kind, actions, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SignInSheetBody$lambda$10$lambda$9$lambda$8(SignInSheetActions signInSheetActions, SignInKind signInKind) {
        signInSheetActions.getCancel().invoke(signInKind);
        return Unit.INSTANCE;
    }

    private static final void IntroBody(final SignInKind signInKind, final boolean z, final String str, final boolean z2, final SignInSheetActions signInSheetActions, Composer composer, final int i) {
        int i2;
        int i3;
        int i4;
        char c;
        boolean z3;
        boolean z4;
        Composer composer2;
        Composer composer3;
        boolean z5;
        int i5;
        Composer composerStartRestartGroup = composer.startRestartGroup(364693916);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(signInKind.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changed(signInSheetActions) ? 16384 : 8192;
        }
        int i6 = i2;
        if ((i6 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer3 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(364693916, i6, -1, "com.wangzan101.mika.settings.ui.models.IntroBody (AccountSignIn.kt:152)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            TextKt.m2375Text4IGK_g(ModelsCopy.INSTANCE.signInTitle(signInKind), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6184boximpl(TextAlign.INSTANCE.m6191getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getTitle(), composerStartRestartGroup, 48, 1572864, 65016);
            float f = 10;
            TextKt.m2375Text4IGK_g(ModelsCopy.INSTANCE.signInBody(signInKind), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composerStartRestartGroup, 48, 1572864, 65528);
            String strSignInRisk = ModelsCopy.INSTANCE.signInRisk(signInKind);
            composerStartRestartGroup.startReplaceGroup(-1716450847);
            if (strSignInRisk != null) {
                m8698NoteeopBjH0(strSignInRisk, colors.getWarnSoft(), colors.getWarn(), TestTagKt.testTag(Modifier.INSTANCE, "signin-risk"), composerStartRestartGroup, 3072, 0);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            String strSignInInfo = ModelsCopy.INSTANCE.signInInfo(signInKind);
            composerStartRestartGroup.startReplaceGroup(-1716447588);
            if (strSignInInfo != null) {
                m8698NoteeopBjH0(strSignInInfo, colors.getFill(), colors.getInk2(), null, composerStartRestartGroup, 0, 8);
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
            }
            r13.endReplaceGroup();
            String strSignInStart = ModelsCopy.INSTANCE.signInStart(signInKind);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            int i7 = i6 & 57344;
            int i8 = i6 & 14;
            boolean z6 = (i7 == 16384) | (i8 == 4);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z6 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.AccountSignInKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AccountSignInKt.IntroBody$lambda$15$lambda$14(signInSheetActions, signInKind);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            int i9 = i8;
            ControlsKt.MikaButton(strSignInStart, function0, TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(16), 0.0f, 0.0f, 13, null), "signin-start"), null, null, (z || z2) ? false : true, composerStartRestartGroup, 384, 24);
            composerStartRestartGroup.startReplaceGroup(-1716440157);
            if (z2) {
                TextKt.m2375Text4IGK_g(ModelsCopy.INSTANCE.getSIGN_IN_BUSY(), TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), "signin-busy"), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composerStartRestartGroup, 48, 1572864, 65528);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1716435295);
            if (z) {
                z3 = true;
                float f2 = 12;
                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f2), 0.0f, 0.0f, 13, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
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
                TextKt.m2375Text4IGK_g(ModelsCopy.INSTANCE.signInWaiting(signInKind), RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composerStartRestartGroup, 0, 1572864, 65528);
                String cancel = ModelSetupCopy.INSTANCE.getCANCEL();
                Modifier.Companion companion = Modifier.INSTANCE;
                i4 = -1633490746;
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                i3 = i7;
                c = 16384;
                boolean z7 = (i3 == 16384) | (i9 == 4);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (z7 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.AccountSignInKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AccountSignInKt.IntroBody$lambda$18$lambda$17$lambda$16(signInSheetActions, signInKind);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companion, false, null, null, (Function0) objRememberedValue2, 7, null);
                float fM6302constructorimpl = Dp.m6302constructorimpl(f2);
                float f3 = 4;
                TextKt.m2375Text4IGK_g(cancel, TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(modifierM271clickableXHw0xAI$default, fM6302constructorimpl, Dp.m6302constructorimpl(f3), 0.0f, Dp.m6302constructorimpl(f3), 4, null), "signin-cancel"), colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composerStartRestartGroup, 0, 1572864, 65528);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            } else {
                i9 = i9;
                i3 = i7;
                i4 = -1633490746;
                c = 16384;
                z3 = true;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1716418695);
            int i10 = i4;
            if (str == null) {
                composer2 = composerStartRestartGroup;
                z4 = false;
            } else {
                z4 = false;
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(str, TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), "signin-failed"), colors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 48, 1572864, 65528);
                Unit unit5 = Unit.INSTANCE;
                Unit unit6 = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            if (signInKind.getKeyPreset() == null || z) {
                composer3 = composer2;
            } else {
                String sign_in_use_key = ModelsCopy.INSTANCE.getSIGN_IN_USE_KEY();
                composer3 = composer2;
                composer3.startReplaceGroup(i10);
                if (i3 == 16384) {
                    i5 = 4;
                    z5 = true;
                } else {
                    z5 = z4;
                    i5 = 4;
                }
                if (i9 == i5) {
                    z4 = true;
                }
                boolean z8 = z5 | z4;
                Object objRememberedValue3 = composer3.rememberedValue();
                if (z8 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.AccountSignInKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AccountSignInKt.IntroBody$lambda$21$lambda$20(signInSheetActions, signInKind);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue3);
                }
                composer3.endReplaceGroup();
                ControlsKt.MikaButton(sign_in_use_key, (Function0) objRememberedValue3, TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(i5), 0.0f, 0.0f, 13, null), "signin-use-key"), ButtonKind.Text, ButtonSize.Medium, false, composer3, 28032, 32);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.AccountSignInKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AccountSignInKt.IntroBody$lambda$22(signInKind, z, str, z2, signInSheetActions, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IntroBody$lambda$15$lambda$14(SignInSheetActions signInSheetActions, SignInKind signInKind) {
        signInSheetActions.getStart().invoke(signInKind);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IntroBody$lambda$18$lambda$17$lambda$16(SignInSheetActions signInSheetActions, SignInKind signInKind) {
        signInSheetActions.getCancel().invoke(signInKind);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IntroBody$lambda$21$lambda$20(SignInSheetActions signInSheetActions, SignInKind signInKind) {
        signInSheetActions.getUseApiKey().invoke(signInKind);
        return Unit.INSTANCE;
    }

    private static final void DeviceCodeBody(final AccountSignInUi accountSignInUi, final String str, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        int i3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1950793238);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(accountSignInUi) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        int i4 = i2;
        if ((i4 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1950793238, i4, -1, "com.wangzan101.mika.settings.ui.models.DeviceCodeBody (AccountSignIn.kt:186)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            TextKt.m2375Text4IGK_g(ModelsCopy.INSTANCE.getXAI_CODE_TITLE(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6184boximpl(TextAlign.INSTANCE.m6191getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getTitle(), composerStartRestartGroup, 48, 1572864, 65016);
            TextKt.m2375Text4IGK_g(ModelsCopy.INSTANCE.getXAI_CODE_BODY(), PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(10), 0.0f, 0.0f, 13, null), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6184boximpl(TextAlign.INSTANCE.m6191getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composerStartRestartGroup, 48, 1572864, 65016);
            float f = 16;
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), "signin-code");
            GenericFontFamily monospace = FontFamily.INSTANCE.getMonospace();
            int i5 = i4 >> 3;
            TextKt.m2375Text4IGK_g(str, modifierTestTag, colors.getInk(), 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) monospace, TextUnitKt.getSp(4), (TextDecoration) null, TextAlign.m6184boximpl(TextAlign.INSTANCE.m6191getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getDisplay(), composerStartRestartGroup, (i5 & 14) | 12779568, 1572864, 64792);
            composerStartRestartGroup.startReplaceGroup(-2106536371);
            if (accountSignInUi.getExpiresAtMs() > 0) {
                i3 = 4;
                TextKt.m2375Text4IGK_g(ModelsCopy.INSTANCE.codeValid((int) RangesKt.coerceAtLeast((accountSignInUi.getExpiresAtMs() - System.currentTimeMillis()) / ((long) 60000), 1L)), PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6184boximpl(TextAlign.INSTANCE.m6191getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composerStartRestartGroup, 48, 1572864, 65016);
            } else {
                i3 = 4;
            }
            composerStartRestartGroup.endReplaceGroup();
            String xai_code_copy_reopen = ModelsCopy.INSTANCE.getXAI_CODE_COPY_REOPEN();
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context) | ((i4 & 112) == 32) | ((i4 & 14) == i3);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.AccountSignInKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AccountSignInKt.DeviceCodeBody$lambda$24$lambda$23(context, str, accountSignInUi);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            ControlsKt.MikaButton(xai_code_copy_reopen, (Function0) objRememberedValue, TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), "signin-copy-reopen"), ButtonKind.Tonal, null, false, composerStartRestartGroup, 3456, 48);
            TextKt.m2375Text4IGK_g(ModelsCopy.INSTANCE.getXAI_CODE_WAITING(), PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(14), 0.0f, 0.0f, 13, null), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6184boximpl(TextAlign.INSTANCE.m6191getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composerStartRestartGroup, 48, 1572864, 65016);
            composer2 = composerStartRestartGroup;
            ControlsKt.MikaButton(ModelSetupCopy.INSTANCE.getCANCEL(), function0, TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null), "signin-cancel"), ButtonKind.Text, ButtonSize.Medium, false, composer2, (i5 & 112) | 28032, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.AccountSignInKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AccountSignInKt.DeviceCodeBody$lambda$25(accountSignInUi, str, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeviceCodeBody$lambda$24$lambda$23(Context context, String str, AccountSignInUi accountSignInUi) {
        copyAndReopen(context, str, accountSignInUi.getOpenUrl());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x009a  */
    /* JADX WARN: Code duplicated, block: B:58:0x010b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0114  */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: Note-eopBjH0, reason: not valid java name */
    private static final void m8698NoteeopBjH0(final String str, final long j, final long j2, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier.Companion companion;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1693703829);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(j) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(j2) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                if (i4 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1693703829, i3, -1, "com.wangzan101.mika.settings.ui.models.Note (AccountSignIn.kt:218)");
                }
                float f = 12;
                TextKt.m2375Text4IGK_g(str, PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), j, MikaShapes.INSTANCE.getChip()), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(10)), j2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composerStartRestartGroup, i3 & 910, 1572864, 65528);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                companion = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.AccountSignInKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AccountSignInKt.Note_eopBjH0$lambda$26(str, j, j2, companion, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        modifier2 = modifier;
        if ((i3 & 1171) == 1170) {
            if (i4 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1693703829, i3, -1, "com.wangzan101.mika.settings.ui.models.Note (AccountSignIn.kt:218)");
            }
            float f2 = 12;
            TextKt.m2375Text4IGK_g(str, PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f2), 0.0f, 0.0f, 13, null), j, MikaShapes.INSTANCE.getChip()), Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(10)), j2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composerStartRestartGroup, i3 & 910, 1572864, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            if (i4 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1693703829, i3, -1, "com.wangzan101.mika.settings.ui.models.Note (AccountSignIn.kt:218)");
            }
            float f3 = 12;
            TextKt.m2375Text4IGK_g(str, PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f3), 0.0f, 0.0f, 13, null), j, MikaShapes.INSTANCE.getChip()), Dp.m6302constructorimpl(f3), Dp.m6302constructorimpl(10)), j2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composerStartRestartGroup, i3 & 910, 1572864, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.AccountSignInKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AccountSignInKt.Note_eopBjH0$lambda$26(str, j, j2, companion, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void copyAndReopen(Context context, String str, String str2) {
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService(ClipboardManager.class);
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText("code", str));
        }
        Toast.makeText(context, UiTextKt.tr(R.string.account_signin_copied, new Object[0]), 0).show();
        if (StringsKt.isBlank(str2)) {
            return;
        }
        MainActivityKt.openInSystemBrowser(context, str2);
    }
}
