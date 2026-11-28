package com.wangzan101.mika.settings.ui.models;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.ValueTone;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaTheme;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelsAccounts.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\u0010\b\u001a/\u0010\t\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"ChatGptConnection", "", "ui", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;", "state", "Lcom/wangzan101/mika/settings/ui/models/ListState;", "actions", "Lcom/wangzan101/mika/settings/ui/models/ProviderDetailActions;", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;Lcom/wangzan101/mika/settings/ui/models/ListState;Lcom/wangzan101/mika/settings/ui/models/ProviderDetailActions;Landroidx/compose/runtime/Composer;I)V", "AccountConnection", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/settings/Provider;", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;Lcom/wangzan101/mika/settings/Provider;Lcom/wangzan101/mika/settings/ui/models/ListState;Lcom/wangzan101/mika/settings/ui/models/ProviderDetailActions;Landroidx/compose/runtime/Composer;I)V", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ModelsAccountsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountConnection$lambda$4(ModelSetupUi modelSetupUi, Provider provider, ListState listState, ProviderDetailActions providerDetailActions, int i, Composer composer, int i2) {
        AccountConnection(modelSetupUi, provider, listState, providerDetailActions, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatGptConnection$lambda$1(ModelSetupUi modelSetupUi, ListState listState, ProviderDetailActions providerDetailActions, int i, Composer composer, int i2) {
        ChatGptConnection(modelSetupUi, listState, providerDetailActions, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ChatGptConnection(final ModelSetupUi ui, final ListState listState, final ProviderDetailActions actions, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Composer composerStartRestartGroup = composer.startRestartGroup(-49271267);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(ui) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(listState) : composerStartRestartGroup.changedInstance(listState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(actions) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-49271267, i2, -1, "com.wangzan101.mika.settings.ui.models.ChatGptConnection (ModelsAccounts.kt:23)");
            }
            final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            final ChatGptAccount chatGptAccount = ui.getChatGptAccount();
            boolean z = false;
            if (chatGptAccount != null && chatGptAccount.getSignedIn()) {
                z = true;
            }
            final boolean z2 = z;
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1867407184, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAccountsKt.ChatGptConnection.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope GroupCard, Composer composer2, int i3) {
                    final String email;
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1867407184, i3, -1, "com.wangzan101.mika.settings.ui.models.ChatGptConnection.<anonymous> (ModelsAccounts.kt:28)");
                    }
                    String status = ModelsCopy.INSTANCE.getSTATUS();
                    final boolean z3 = z2;
                    final ListState listState2 = listState;
                    RowsKt.m9161ListRowkE2Emc(null, status, null, true, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(215730129, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAccountsKt.ChatGptConnection.1.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                            invoke(rowScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope ListRow, Composer composer3, int i4) {
                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                            if ((i4 & 17) == 16 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(215730129, i4, -1, "com.wangzan101.mika.settings.ui.models.ChatGptConnection.<anonymous>.<anonymous> (ModelsAccounts.kt:29)");
                            }
                            if (!z3) {
                                composer3.startReplaceGroup(1158225416);
                                RowsKt.RowValue(ModelsCopy.INSTANCE.getCHATGPT_SIGNED_OUT(), ValueTone.Warn, composer3, 48, 0);
                                composer3.endReplaceGroup();
                            } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                composer3.startReplaceGroup(1158228653);
                                RowsKt.RowValue(ModelsCopy.INSTANCE.getLISTING(), null, composer3, 0, 2);
                                composer3.endReplaceGroup();
                            } else if (listState2 instanceof ListState.Failed) {
                                composer3.startReplaceGroup(1158231040);
                                RowsKt.RowValue(ModelsCopy.INSTANCE.getLIST_FAILED(), ValueTone.Bad, composer3, 48, 0);
                                composer3.endReplaceGroup();
                            } else {
                                composer3.startReplaceGroup(1158233349);
                                RowsKt.RowValue(ModelsCopy.INSTANCE.getCHATGPT_SIGNED_IN(), ValueTone.Ok, composer3, 48, 0);
                                composer3.endReplaceGroup();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 3078, 3072, 8180);
                    ChatGptAccount chatGptAccount2 = chatGptAccount;
                    if (chatGptAccount2 == null || (email = chatGptAccount2.getEmail()) == null || email.length() <= 0) {
                        email = null;
                    }
                    composer2.startReplaceGroup(718041470);
                    if (email != null) {
                        RowsKt.m9161ListRowkE2Emc(null, ModelsCopy.INSTANCE.getCHATGPT_ACCOUNT(), null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(591634157, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAccountsKt$ChatGptConnection$1$3$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                                invoke(rowScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer3, int i4) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i4 & 17) == 16 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(591634157, i4, -1, "com.wangzan101.mika.settings.ui.models.ChatGptConnection.<anonymous>.<anonymous>.<anonymous> (ModelsAccounts.kt:36)");
                                }
                                RowsKt.RowValue(email, null, composer3, 0, 2);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 6, 3072, 8188);
                        Unit unit = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    RowsKt.m9161ListRowkE2Emc(null, ModelsCopy.INSTANCE.getCHATGPT_MANAGE_USAGE(), null, false, colors.getAccent(), null, null, null, 0L, actions.getManageUsage(), null, 0, null, ComposableSingletons$ModelsAccountsKt.INSTANCE.m8713getLambda$245409030$app_release(), composer2, 6, 3072, 7660);
                    if (z2) {
                        composer2.startReplaceGroup(784675361);
                        RowsKt.m9161ListRowkE2Emc(null, ModelsCopy.INSTANCE.getCHATGPT_SIGN_OUT(), null, false, colors.getBad(), null, null, null, 0L, actions.getSignOut(), null, 0, null, null, composer2, 6, 0, 15852);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(784797253);
                        RowsKt.m9161ListRowkE2Emc(null, Intrinsics.areEqual(ui.getChatGptSignIn(), ListState.Running.INSTANCE) ? ModelsCopy.INSTANCE.getCHATGPT_WAITING() : ModelsCopy.INSTANCE.getCHATGPT_CONTINUE(), null, false, colors.getAccent(), null, null, null, 0L, actions.getSignIn(), null, 0, null, null, composer2, 6, 0, 15852);
                        composer2.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            RowsKt.m9157FooterNoteFNF3uiM(z ? ModelsCopy.INSTANCE.getCHATGPT_PLAN_NOTE() : ModelsCopy.INSTANCE.getCHATGPT_SIGNED_OUT_NOTE(), null, 0L, composerStartRestartGroup, 0, 6);
            composerStartRestartGroup.startReplaceGroup(-105001953);
            if (ui.getChatGptRevokeUnconfirmed()) {
                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getCHATGPT_REVOKE_UNCONFIRMED(), null, colors.getWarn(), composerStartRestartGroup, 0, 2);
            }
            composerStartRestartGroup.endReplaceGroup();
            ListState chatGptSignIn = ui.getChatGptSignIn();
            ListState.Failed failed = chatGptSignIn instanceof ListState.Failed ? (ListState.Failed) chatGptSignIn : null;
            if (failed != null) {
                RowsKt.m9157FooterNoteFNF3uiM(failed.getMessage(), null, colors.getBad(), composerStartRestartGroup, 0, 2);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAccountsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ModelsAccountsKt.ChatGptConnection$lambda$1(ui, listState, actions, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void AccountConnection(final ModelSetupUi ui, final Provider p, final ListState listState, final ProviderDetailActions actions, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Composer composerStartRestartGroup = composer.startRestartGroup(444300544);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(ui) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(p) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? composerStartRestartGroup.changed(listState) : composerStartRestartGroup.changedInstance(listState) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(actions) ? 2048 : 1024;
        }
        if ((i2 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(444300544, i2, -1, "com.wangzan101.mika.settings.ui.models.AccountConnection (ModelsAccounts.kt:57)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            SignInKind signInKind = p.getKind() == ProviderConfig.Kind.Xai ? SignInKind.Xai : SignInKind.OpenRouter;
            final SubscriptionAccount xaiAccount = signInKind == SignInKind.Xai ? ui.getXaiAccount() : ui.getOpenRouterAccount();
            final boolean z = xaiAccount != null && xaiAccount.getSignedIn();
            Triple<String, Boolean, String> tripleSignInState = AccountSignInKt.signInState(ui, signInKind);
            boolean zBooleanValue = tripleSignInState.component2().booleanValue();
            String strComponent3 = tripleSignInState.component3();
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(109461453, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAccountsKt.AccountConnection.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope GroupCard, Composer composer2, int i3) {
                    final String label;
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(109461453, i3, -1, "com.wangzan101.mika.settings.ui.models.AccountConnection.<anonymous> (ModelsAccounts.kt:64)");
                    }
                    SubscriptionAccount subscriptionAccount = xaiAccount;
                    if (subscriptionAccount == null || (label = subscriptionAccount.getLabel()) == null || label.length() <= 0) {
                        label = null;
                    }
                    composer2.startReplaceGroup(2113243049);
                    if (label != null) {
                        RowsKt.m9161ListRowkE2Emc(null, ModelsCopy.INSTANCE.getCHATGPT_ACCOUNT(), null, true, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-623774160, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAccountsKt$AccountConnection$1$2$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                                invoke(rowScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer3, int i4) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i4 & 17) == 16 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-623774160, i4, -1, "com.wangzan101.mika.settings.ui.models.AccountConnection.<anonymous>.<anonymous>.<anonymous> (ModelsAccounts.kt:64)");
                                }
                                RowsKt.RowValue(label, null, composer3, 0, 2);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 3078, 3072, 8180);
                        Unit unit = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    String status = ModelsCopy.INSTANCE.getSTATUS();
                    SubscriptionAccount subscriptionAccount2 = xaiAccount;
                    String label2 = subscriptionAccount2 != null ? subscriptionAccount2.getLabel() : null;
                    boolean z2 = label2 == null || label2.length() == 0;
                    final boolean z3 = z;
                    final ListState listState2 = listState;
                    RowsKt.m9161ListRowkE2Emc(null, status, null, z2, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1196395980, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAccountsKt.AccountConnection.1.3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                            invoke(rowScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope ListRow, Composer composer3, int i4) {
                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                            if ((i4 & 17) == 16 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1196395980, i4, -1, "com.wangzan101.mika.settings.ui.models.AccountConnection.<anonymous>.<anonymous> (ModelsAccounts.kt:66)");
                            }
                            if (!z3) {
                                composer3.startReplaceGroup(-1314696893);
                                RowsKt.RowValue(ModelsCopy.INSTANCE.getCHATGPT_SIGNED_OUT(), ValueTone.Warn, composer3, 48, 0);
                                composer3.endReplaceGroup();
                            } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                composer3.startReplaceGroup(-1314693656);
                                RowsKt.RowValue(ModelsCopy.INSTANCE.getLISTING(), null, composer3, 0, 2);
                                composer3.endReplaceGroup();
                            } else if (listState2 instanceof ListState.Failed) {
                                composer3.startReplaceGroup(-1314691269);
                                RowsKt.RowValue(ModelsCopy.INSTANCE.getLIST_FAILED(), ValueTone.Bad, composer3, 48, 0);
                                composer3.endReplaceGroup();
                            } else {
                                composer3.startReplaceGroup(-1314688960);
                                RowsKt.RowValue(ModelsCopy.INSTANCE.getCHATGPT_SIGNED_IN(), ValueTone.Ok, composer3, 48, 0);
                                composer3.endReplaceGroup();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 6, 3072, 8180);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            boolean z2 = z;
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1143359562, true, new AnonymousClass2(ui, p, z, actions, signInKind, colors, zBooleanValue), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.accountNote(signInKind, z2), null, 0L, composerStartRestartGroup, 0, 6);
            ListState listState2 = ui.getManualPick().get(p.getId());
            ListState.Failed failed = listState2 instanceof ListState.Failed ? (ListState.Failed) listState2 : null;
            composerStartRestartGroup.startReplaceGroup(1771132754);
            if (failed != null) {
                RowsKt.m9157FooterNoteFNF3uiM(failed.getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "set-main-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                Unit unit = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1771135585);
            if (z2 && signInKind == SignInKind.Xai) {
                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getXAI_403_NOTE(), TestTagKt.testTag(Modifier.INSTANCE, "account-403-note"), colors.getWarn(), composerStartRestartGroup, 48, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (strComponent3 != null) {
                RowsKt.m9157FooterNoteFNF3uiM(strComponent3, null, colors.getBad(), composerStartRestartGroup, 0, 2);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAccountsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ModelsAccountsKt.AccountConnection$lambda$4(ui, p, listState, actions, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelsAccountsKt$AccountConnection$2, reason: invalid class name */
    /* JADX INFO: compiled from: ModelsAccounts.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ ProviderDetailActions $actions;
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ SignInKind $kind;
        final /* synthetic */ Provider $p;
        final /* synthetic */ boolean $signedIn;
        final /* synthetic */ ModelSetupUi $ui;
        final /* synthetic */ boolean $waiting;

        AnonymousClass2(ModelSetupUi modelSetupUi, Provider provider, boolean z, ProviderDetailActions providerDetailActions, SignInKind signInKind, MikaColors mikaColors, boolean z2) {
            this.$ui = modelSetupUi;
            this.$p = provider;
            this.$signedIn = z;
            this.$actions = providerDetailActions;
            this.$kind = signInKind;
            this.$c = mikaColors;
            this.$waiting = z2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ListState listState, ProviderDetailActions providerDetailActions) {
            if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                providerDetailActions.getUseAsMain().invoke();
            }
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1143359562, i, -1, "com.wangzan101.mika.settings.ui.models.AccountConnection.<anonymous> (ModelsAccounts.kt:76)");
            }
            ProviderConfig providerConfigConfigFor = this.$ui.configFor(ModelRole.Main);
            boolean zAreEqual = Intrinsics.areEqual(providerConfigConfigFor != null ? providerConfigConfigFor.getProviderId() : null, this.$p.getId());
            composer.startReplaceGroup(743092530);
            if (this.$signedIn && !zAreEqual && !this.$ui.options(this.$p).isEmpty()) {
                final ListState listState = this.$ui.getManualPick().get(this.$p.getId());
                String set_main = ModelsCopy.INSTANCE.getSET_MAIN();
                String testing = Intrinsics.areEqual(listState, ListState.Running.INSTANCE) ? ModelSetupCopy.INSTANCE.getTESTING() : ModelsCopy.INSTANCE.getSET_MAIN_NOTE();
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance = composer.changedInstance(listState) | composer.changed(this.$actions);
                final ProviderDetailActions providerDetailActions = this.$actions;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAccountsKt$AccountConnection$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelsAccountsKt.AnonymousClass2.invoke$lambda$1$lambda$0(listState, providerDetailActions);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(null, set_main, testing, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$ModelsAccountsKt.INSTANCE.m8715getLambda$547176112$app_release(), composer, 3078, 3072, 7664);
            }
            composer.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(null, ModelsCopy.INSTANCE.accountManage(this.$kind), null, !this.$signedIn || zAreEqual || this.$ui.options(this.$p).isEmpty(), this.$c.getAccent(), null, null, null, 0L, this.$actions.getManageUsage(), null, 0, null, ComposableSingletons$ModelsAccountsKt.INSTANCE.m8714getLambda$276332043$app_release(), composer, 6, 3072, 7652);
            if (this.$signedIn) {
                composer.startReplaceGroup(1561671482);
                RowsKt.m9161ListRowkE2Emc(null, ModelsCopy.INSTANCE.getCHATGPT_SIGN_OUT(), null, false, this.$c.getBad(), null, null, null, 0L, this.$actions.getSignOut(), null, 0, ModelsCopy.INSTANCE.getSIGN_OUT_NOTE(), null, composer, 6, 0, 11756);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1561822731);
                RowsKt.m9161ListRowkE2Emc(null, this.$waiting ? ModelsCopy.INSTANCE.getSIGN_IN_RUNNING() : ModelsCopy.INSTANCE.signInStart(this.$kind), null, false, this.$c.getAccent(), null, null, null, 0L, this.$actions.getSignIn(), null, 0, null, null, composer, 6, 0, 15852);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }
}
