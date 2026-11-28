package com.wangzan101.mika.settings.ui;

import android.app.TimePickerDialog;
import android.content.Context;
import android.text.format.DateFormat;
import android.widget.TimePicker;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.core.app.NotificationCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.settings.ChannelRow;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.settings.NotificationOverview;
import com.wangzan101.mika.settings.PrerequisitesKt;
import com.wangzan101.mika.settings.ScheduledQuietHours;
import com.wangzan101.mika.settings.SystemStatus;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TileTone;
import com.wangzan101.mika.ui.components.ValueTone;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaIcons;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: NotificationsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a7\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007¢\u0006\u0002\u0010\t\u001a1\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0010\u001aK\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00062\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0003¢\u0006\u0002\u0010\u001a¨\u0006\u001b²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u008e\u0002"}, d2 = {"NotificationsScreen", "", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/settings/SystemStatus;", "onFix", "Lkotlin/Function1;", "Lcom/wangzan101/mika/settings/ui/Fix;", "onBack", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/settings/SystemStatus;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "QuietHoursTimeRow", "label", "", "time", "Ljava/time/LocalTime;", "onChange", "(ILjava/time/LocalTime;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ChannelRowItem", TerminalActivity.EXTRA_TITLE, "", "whenText", "row", "Lcom/wangzan101/mika/settings/ChannelRow;", "fix", "first", "", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/settings/ChannelRow;Lcom/wangzan101/mika/settings/ui/Fix;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/Composer;II)V", "app_release", "quietHours", "Lcom/wangzan101/mika/settings/ScheduledQuietHours;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class NotificationsScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChannelRowItem$lambda$12(String str, String str2, ChannelRow channelRow, Fix fix, Function1 function1, boolean z, int i, int i2, Composer composer, int i3) {
        ChannelRowItem(str, str2, channelRow, fix, function1, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotificationsScreen$lambda$4(SystemStatus systemStatus, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        NotificationsScreen(systemStatus, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuietHoursTimeRow$lambda$9(int i, LocalTime localTime, Function1 function1, int i2, Composer composer, int i3) {
        QuietHoursTimeRow(i, localTime, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final void NotificationsScreen(final SystemStatus status, final Function1<? super Fix, Unit> onFix, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(onFix, "onFix");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(1504946204);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(status) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onFix) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1504946204, i2, -1, "com.wangzan101.mika.settings.ui.NotificationsScreen (NotificationsScreen.kt:39)");
            }
            final NotificationOverview notificationOverview = PrerequisitesKt.notificationOverview(status);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(context);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = FeatureFlags.INSTANCE.get(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final FeatureFlags featureFlags = (FeatureFlags) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(featureFlags);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(featureFlags.scheduledQuietHours(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            PageKt.PageScaffold(StatusCopy.INSTANCE.getNOTIFICATIONS(), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1030002531, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.NotificationsScreenKt.NotificationsScreen.1

                /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.NotificationsScreenKt$NotificationsScreen$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: NotificationsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C02371 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ NotificationOverview $o;
                    final /* synthetic */ Function1<Fix, Unit> $onFix;

                    /* JADX WARN: Multi-variable type inference failed */
                    C02371(NotificationOverview notificationOverview, Function1<? super Fix, Unit> function1) {
                        this.$o = notificationOverview;
                        this.$onFix = function1;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Function0 function0;
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2037547190, i, -1, "com.wangzan101.mika.settings.ui.NotificationsScreen.<anonymous>.<anonymous> (NotificationsScreen.kt:50)");
                        }
                        ImageVector bell = MikaIcons.INSTANCE.getBell();
                        String strStringResource = StringResources_androidKt.stringResource(R.string.settings_notif_master, composer, 0);
                        TileTone tileTone = this.$o.getAppAllowed() ? TileTone.Neutral : TileTone.Bad;
                        composer.startReplaceGroup(-422230283);
                        if (this.$o.getAppAllowed()) {
                            function0 = null;
                        } else {
                            composer.startReplaceGroup(5004770);
                            boolean zChanged = composer.changed(this.$onFix);
                            final Function1<Fix, Unit> function1 = this.$onFix;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.NotificationsScreenKt$NotificationsScreen$1$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return NotificationsScreenKt.AnonymousClass1.C02371.invoke$lambda$1$lambda$0(function1);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            function0 = (Function0) objRememberedValue;
                        }
                        composer.endReplaceGroup();
                        final NotificationOverview notificationOverview = this.$o;
                        RowsKt.m9161ListRowkE2Emc(bell, strStringResource, null, true, 0L, tileTone, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-55618025, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.NotificationsScreenKt.NotificationsScreen.1.1.2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                invoke(rowScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                String heads_up_action;
                                ValueTone valueTone;
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-55618025, i2, -1, "com.wangzan101.mika.settings.ui.NotificationsScreen.<anonymous>.<anonymous>.<anonymous> (NotificationsScreen.kt:55)");
                                }
                                if (notificationOverview.getAppAllowed()) {
                                    composer2.startReplaceGroup(-1909313256);
                                    heads_up_action = StringResources_androidKt.stringResource(R.string.settings_allowed, composer2, 0);
                                    valueTone = ValueTone.Ok;
                                } else {
                                    composer2.startReplaceGroup(-1909310997);
                                    heads_up_action = StatusCopy.INSTANCE.getHEADS_UP_ACTION();
                                    valueTone = ValueTone.Link;
                                }
                                RowsKt.RowValue(heads_up_action, valueTone, composer2, 48, 0);
                                composer2.endReplaceGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 3078, 3072, 7636);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(Function1 function1) {
                        function1.invoke(Fix.AllowNotifications);
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.NotificationsScreenKt$NotificationsScreen$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: NotificationsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ NotificationOverview $o;
                    final /* synthetic */ Function1<Fix, Unit> $onFix;
                    final /* synthetic */ SystemStatus $status;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass2(NotificationOverview notificationOverview, Function1<? super Fix, Unit> function1, SystemStatus systemStatus) {
                        this.$o = notificationOverview;
                        this.$onFix = function1;
                        this.$status = systemStatus;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1493305747, i, -1, "com.wangzan101.mika.settings.ui.NotificationsScreen.<anonymous>.<anonymous> (NotificationsScreen.kt:60)");
                        }
                        NotificationsScreenKt.ChannelRowItem(StatusCopy.INSTANCE.getATTENTION_CHANNEL(), StatusCopy.INSTANCE.getNOTIF_ATTENTION_WHEN(), this.$o.getAttention(), Fix.OpenAttentionChannel, this.$onFix, true, composer, 199680, 0);
                        NotificationsScreenKt.ChannelRowItem(StatusCopy.INSTANCE.getRESULT_CHANNEL(), StatusCopy.INSTANCE.getNOTIF_RESULT_WHEN(), this.$o.getResult(), Fix.OpenResultChannel, this.$onFix, false, composer, 3072, 32);
                        NotificationsScreenKt.ChannelRowItem(StatusCopy.INSTANCE.getPROGRESS_CHANNEL(), StatusCopy.INSTANCE.getNOTIF_PROGRESS_WHEN(), this.$o.getProgress(), Fix.OpenProgressChannel, this.$onFix, false, composer, 3072, 32);
                        if (this.$status.getSdkInt() >= 36) {
                            ImageVector bell = MikaIcons.INSTANCE.getBell();
                            String strStringResource = StringResources_androidKt.stringResource(R.string.settings_live_task_updates, composer, 0);
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.settings_live_task_updates_detail, composer, 0);
                            composer.startReplaceGroup(5004770);
                            boolean zChanged = composer.changed(this.$onFix);
                            final Function1<Fix, Unit> function1 = this.$onFix;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.NotificationsScreenKt$NotificationsScreen$1$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return NotificationsScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$1$lambda$0(function1);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(bell, strStringResource, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, strStringResource2, ComposableSingletons$NotificationsScreenKt.INSTANCE.m8471getLambda$1471625965$app_release(), composer, 6, 3072, 3580);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(Function1 function1) {
                        function1.invoke(Fix.OpenLiveTaskSettings);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.NotificationsScreenKt$NotificationsScreen$1$3, reason: invalid class name */
                /* JADX INFO: compiled from: NotificationsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ FeatureFlags $flags;
                    final /* synthetic */ MutableState<ScheduledQuietHours> $quietHours$delegate;

                    AnonymousClass3(FeatureFlags featureFlags, MutableState<ScheduledQuietHours> mutableState) {
                        this.$flags = featureFlags;
                        this.$quietHours$delegate = mutableState;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.NotificationsScreenKt$NotificationsScreen$1$3$2, reason: invalid class name */
                    /* JADX INFO: compiled from: NotificationsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass2 implements Function3<RowScope, Composer, Integer, Unit> {
                        final /* synthetic */ FeatureFlags $flags;
                        final /* synthetic */ MutableState<ScheduledQuietHours> $quietHours$delegate;

                        AnonymousClass2(FeatureFlags featureFlags, MutableState<ScheduledQuietHours> mutableState) {
                            this.$flags = featureFlags;
                            this.$quietHours$delegate = mutableState;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                            invoke(rowScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, FeatureFlags featureFlags, boolean z) {
                            NotificationsScreenKt.NotificationsScreen$updateQuietHours(featureFlags, mutableState, ScheduledQuietHours.copy$default(NotificationsScreenKt.NotificationsScreen$lambda$2(mutableState), z, null, null, 6, null));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope ListRow, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-836898673, i, -1, "com.wangzan101.mika.settings.ui.NotificationsScreen.<anonymous>.<anonymous>.<anonymous> (NotificationsScreen.kt:77)");
                            }
                            boolean enabled = NotificationsScreenKt.NotificationsScreen$lambda$2(this.$quietHours$delegate).getEnabled();
                            composer.startReplaceGroup(-1633490746);
                            boolean zChangedInstance = composer.changedInstance(this.$flags) | composer.changed(this.$quietHours$delegate);
                            final MutableState<ScheduledQuietHours> mutableState = this.$quietHours$delegate;
                            final FeatureFlags featureFlags = this.$flags;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.NotificationsScreenKt$NotificationsScreen$1$3$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return NotificationsScreenKt.AnonymousClass1.AnonymousClass3.AnonymousClass2.invoke$lambda$1$lambda$0(mutableState, featureFlags, ((Boolean) obj).booleanValue());
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            ControlsKt.MikaSwitch(enabled, (Function1) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "scheduled-quiet-switch"), false, composer, 384, 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, FeatureFlags featureFlags) {
                        NotificationsScreenKt.NotificationsScreen$updateQuietHours(featureFlags, mutableState, ScheduledQuietHours.copy$default(NotificationsScreenKt.NotificationsScreen$lambda$2(mutableState), !NotificationsScreenKt.NotificationsScreen$lambda$2(mutableState).getEnabled(), null, null, 6, null));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(MutableState mutableState, FeatureFlags featureFlags, LocalTime it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        NotificationsScreenKt.NotificationsScreen$updateQuietHours(featureFlags, mutableState, ScheduledQuietHours.copy$default(NotificationsScreenKt.NotificationsScreen$lambda$2(mutableState), false, it, null, 5, null));
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(650178414, i, -1, "com.wangzan101.mika.settings.ui.NotificationsScreen.<anonymous>.<anonymous> (NotificationsScreen.kt:72)");
                        }
                        ImageVector mute = MikaIcons.INSTANCE.getMute();
                        String strStringResource = StringResources_androidKt.stringResource(R.string.settings_scheduled_quiet, composer, 0);
                        composer.startReplaceGroup(-1633490746);
                        boolean zChangedInstance = composer.changedInstance(this.$flags) | composer.changed(this.$quietHours$delegate);
                        final MutableState<ScheduledQuietHours> mutableState = this.$quietHours$delegate;
                        final FeatureFlags featureFlags = this.$flags;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.NotificationsScreenKt$NotificationsScreen$1$3$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NotificationsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$1$lambda$0(mutableState, featureFlags);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(mute, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-836898673, true, new AnonymousClass2(this.$flags, this.$quietHours$delegate), composer, 54), composer, 3078, 3072, 7668);
                        if (NotificationsScreenKt.NotificationsScreen$lambda$2(this.$quietHours$delegate).getEnabled()) {
                            int i2 = R.string.settings_scheduled_quiet_start;
                            LocalTime start = NotificationsScreenKt.NotificationsScreen$lambda$2(this.$quietHours$delegate).getStart();
                            composer.startReplaceGroup(-1633490746);
                            boolean zChangedInstance2 = composer.changedInstance(this.$flags) | composer.changed(this.$quietHours$delegate);
                            final MutableState<ScheduledQuietHours> mutableState2 = this.$quietHours$delegate;
                            final FeatureFlags featureFlags2 = this.$flags;
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.NotificationsScreenKt$NotificationsScreen$1$3$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return NotificationsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$3$lambda$2(mutableState2, featureFlags2, (LocalTime) obj);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            composer.endReplaceGroup();
                            NotificationsScreenKt.QuietHoursTimeRow(i2, start, (Function1) objRememberedValue2, composer, 0);
                            int i3 = R.string.settings_scheduled_quiet_end;
                            LocalTime end = NotificationsScreenKt.NotificationsScreen$lambda$2(this.$quietHours$delegate).getEnd();
                            composer.startReplaceGroup(-1633490746);
                            boolean zChangedInstance3 = composer.changedInstance(this.$flags) | composer.changed(this.$quietHours$delegate);
                            final MutableState<ScheduledQuietHours> mutableState3 = this.$quietHours$delegate;
                            final FeatureFlags featureFlags3 = this.$flags;
                            Object objRememberedValue3 = composer.rememberedValue();
                            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.settings.ui.NotificationsScreenKt$NotificationsScreen$1$3$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return NotificationsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$5$lambda$4(mutableState3, featureFlags3, (LocalTime) obj);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue3);
                            }
                            composer.endReplaceGroup();
                            NotificationsScreenKt.QuietHoursTimeRow(i3, end, (Function1) objRememberedValue3, composer, 0);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState, FeatureFlags featureFlags, LocalTime it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        NotificationsScreenKt.NotificationsScreen$updateQuietHours(featureFlags, mutableState, ScheduledQuietHours.copy$default(NotificationsScreenKt.NotificationsScreen$lambda$2(mutableState), false, null, it, 3, null));
                        return Unit.INSTANCE;
                    }
                }

                public final void invoke(ColumnScope PageScaffold, Composer composer2, int i3) {
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1030002531, i3, -1, "com.wangzan101.mika.settings.ui.NotificationsScreen.<anonymous> (NotificationsScreen.kt:49)");
                    }
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(2037547190, true, new C02371(notificationOverview, onFix), composer2, 54), composer2, 48, 1);
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.settings_task_notifs, composer2, 0), null, composer2, 0, 2);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1493305747, true, new AnonymousClass2(notificationOverview, onFix, status), composer2, 54), composer2, 48, 1);
                    RowsKt.m9157FooterNoteFNF3uiM(StatusCopy.INSTANCE.getNOTIF_FOOTER(), null, 0L, composer2, 0, 6);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(650178414, true, new AnonymousClass3(featureFlags, mutableState), composer2, 54), composer2, 48, 1);
                    if (NotificationsScreenKt.NotificationsScreen$lambda$2(mutableState).getEnabled() && Intrinsics.areEqual(NotificationsScreenKt.NotificationsScreen$lambda$2(mutableState).getStart(), NotificationsScreenKt.NotificationsScreen$lambda$2(mutableState).getEnd())) {
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.settings_scheduled_quiet_equal, composer2, 0), null, 0L, composer2, 0, 6);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.NotificationsScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NotificationsScreenKt.NotificationsScreen$lambda$4(status, onFix, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScheduledQuietHours NotificationsScreen$lambda$2(MutableState<ScheduledQuietHours> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NotificationsScreen$updateQuietHours(FeatureFlags featureFlags, MutableState<ScheduledQuietHours> mutableState, ScheduledQuietHours scheduledQuietHours) {
        featureFlags.setScheduledQuietHours(scheduledQuietHours);
        mutableState.setValue(scheduledQuietHours);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void QuietHoursTimeRow(final int i, final LocalTime localTime, final Function1<? super LocalTime, Unit> function1, Composer composer, final int i2) {
        int i3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1269296020);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(localTime) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1269296020, i3, -1, "com.wangzan101.mika.settings.ui.QuietHoursTimeRow (NotificationsScreen.kt:96)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            final String strStringResource = StringResources_androidKt.stringResource(i, composerStartRestartGroup, i3 & 14);
            final boolean zIs24HourFormat = DateFormat.is24HourFormat(context);
            final Locale locale = context.getResources().getConfiguration().getLocales().get(0);
            final String bestDateTimePattern = DateFormat.getBestDateTimePattern(locale, zIs24HourFormat ? "Hm" : "hm");
            ImageVector clock = MikaIcons.INSTANCE.getClock();
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context) | ((i3 & 896) == 256) | composerStartRestartGroup.changedInstance(localTime) | composerStartRestartGroup.changed(zIs24HourFormat) | composerStartRestartGroup.changed(strStringResource);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.wangzan101.mika.settings.ui.NotificationsScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NotificationsScreenKt.QuietHoursTimeRow$lambda$8$lambda$7(context, localTime, zIs24HourFormat, function1, strStringResource);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function0);
                objRememberedValue = function0;
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            RowsKt.m9161ListRowkE2Emc(clock, strStringResource, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1246218123, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.NotificationsScreenKt.QuietHoursTimeRow.2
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
                        ComposerKt.traceEventStart(-1246218123, i4, -1, "com.wangzan101.mika.settings.ui.QuietHoursTimeRow.<anonymous> (NotificationsScreen.kt:109)");
                    }
                    String str = DateTimeFormatter.ofPattern(bestDateTimePattern, locale).format(localTime);
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    RowsKt.RowValue(str, null, composer3, 0, 2);
                    RowsKt.RowChevron(composer3, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composer2, 6, 3072, 7676);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.NotificationsScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NotificationsScreenKt.QuietHoursTimeRow$lambda$9(i, localTime, function1, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuietHoursTimeRow$lambda$8$lambda$7(Context context, LocalTime localTime, boolean z, final Function1 function1, String str) {
        TimePickerDialog timePickerDialog = new TimePickerDialog(context, new TimePickerDialog.OnTimeSetListener() { // from class: com.wangzan101.mika.settings.ui.NotificationsScreenKt$$ExternalSyntheticLambda3
            @Override // android.app.TimePickerDialog.OnTimeSetListener
            public final void onTimeSet(TimePicker timePicker, int i, int i2) {
                NotificationsScreenKt.QuietHoursTimeRow$lambda$8$lambda$7$lambda$5(function1, timePicker, i, i2);
            }
        }, localTime.getHour(), localTime.getMinute(), z);
        timePickerDialog.setTitle(str);
        timePickerDialog.show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void QuietHoursTimeRow$lambda$8$lambda$7$lambda$5(Function1 function1, TimePicker timePicker, int i, int i2) {
        LocalTime localTimeOf = LocalTime.of(i, i2);
        Intrinsics.checkNotNullExpressionValue(localTimeOf, "of(...)");
        function1.invoke(localTimeOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:83:0x0110  */
    /* JADX WARN: Code duplicated, block: B:84:0x0112  */
    /* JADX WARN: Code duplicated, block: B:87:0x0117  */
    /* JADX WARN: Code duplicated, block: B:90:0x0120  */
    /* JADX WARN: Code duplicated, block: B:92:0x0128  */
    /* JADX WARN: Code duplicated, block: B:95:0x017d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0188  */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x00ca, please report this as an issue */
    public static final void ChannelRowItem(final String str, final String str2, final ChannelRow channelRow, final Fix fix, final Function1<? super Fix, Unit> function1, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        boolean z2;
        boolean z3;
        TileTone tileTone;
        boolean z4;
        boolean z5;
        Object objRememberedValue;
        final boolean z6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1373142751);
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
            i3 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(channelRow) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(fix.ordinal()) ? 2048 : 1024;
        }
        if ((i2 & 16) != 0) {
            i3 |= CpioConstants.C_ISBLK;
        } else if ((i & CpioConstants.C_ISBLK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 16384 : 8192;
        }
        int i4 = i2 & 32;
        if (i4 == 0) {
            if ((196608 & i) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 131072 : 65536;
            }
            if ((74899 & i3) == 74898 || !composerStartRestartGroup.getSkipping()) {
                if (i4 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1373142751, i3, -1, "com.wangzan101.mika.settings.ui.ChannelRowItem (NotificationsScreen.kt:115)");
                }
                Pair<String, ValueTone> pairChannelLevelValue = StatusCopy.INSTANCE.channelLevelValue(channelRow);
                final String strComponent1 = pairChannelLevelValue.component1();
                final ValueTone valueToneComponent2 = pairChannelLevelValue.component2();
                ImageVector bell = MikaIcons.INSTANCE.getBell();
                if (channelRow.getWarn()) {
                    tileTone = TileTone.Warn;
                } else {
                    tileTone = TileTone.Neutral;
                }
                TileTone tileTone2 = tileTone;
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if ((57344 & i3) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | ((i3 & 7168) == 2048);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z5 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.NotificationsScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NotificationsScreenKt.ChannelRowItem$lambda$11$lambda$10(function1, fix);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1891987136, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.NotificationsScreenKt.ChannelRowItem.2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer2, int i5) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i5 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1891987136, i5, -1, "com.wangzan101.mika.settings.ui.ChannelRowItem.<anonymous> (NotificationsScreen.kt:122)");
                        }
                        RowsKt.RowValue(strComponent1, valueToneComponent2, composer2, 0, 0);
                        RowsKt.RowChevron(composer2, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                int i5 = i3 << 3;
                RowsKt.m9161ListRowkE2Emc(bell, str, str2, z3, 0L, tileTone2, null, null, 0L, (Function0) objRememberedValue, null, 0, null, composableLambdaRememberComposableLambda, composerStartRestartGroup, (i5 & 896) | (i5 & 112) | 6 | ((i3 >> 6) & 7168), 3072, 7632);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z6 = z3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                z6 = z2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.NotificationsScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NotificationsScreenKt.ChannelRowItem$lambda$12(str, str2, channelRow, fix, function1, z6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        z2 = z;
        if ((74899 & i3) == 74898) {
            if (i4 != 0) {
                z3 = false;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1373142751, i3, -1, "com.wangzan101.mika.settings.ui.ChannelRowItem (NotificationsScreen.kt:115)");
            }
            Pair<String, ValueTone> pairChannelLevelValue2 = StatusCopy.INSTANCE.channelLevelValue(channelRow);
            final String strComponent2 = pairChannelLevelValue2.component1();
            final ValueTone valueToneComponent3 = pairChannelLevelValue2.component2();
            ImageVector bell2 = MikaIcons.INSTANCE.getBell();
            if (channelRow.getWarn()) {
                tileTone = TileTone.Warn;
            } else {
                tileTone = TileTone.Neutral;
            }
            TileTone tileTone3 = tileTone;
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            if ((57344 & i3) == 16384) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z4 | ((i3 & 7168) == 2048);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z5) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.NotificationsScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NotificationsScreenKt.ChannelRowItem$lambda$11$lambda$10(function1, fix);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.NotificationsScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NotificationsScreenKt.ChannelRowItem$lambda$11$lambda$10(function1, fix);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1891987136, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.NotificationsScreenKt.ChannelRowItem.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                    invoke(rowScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope ListRow, Composer composer2, int i6) {
                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                    if ((i6 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1891987136, i6, -1, "com.wangzan101.mika.settings.ui.ChannelRowItem.<anonymous> (NotificationsScreen.kt:122)");
                    }
                    RowsKt.RowValue(strComponent2, valueToneComponent3, composer2, 0, 0);
                    RowsKt.RowChevron(composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54);
            int i6 = i3 << 3;
            RowsKt.m9161ListRowkE2Emc(bell2, str, str2, z3, 0L, tileTone3, null, null, 0L, (Function0) objRememberedValue, null, 0, null, composableLambdaRememberComposableLambda2, composerStartRestartGroup, (i6 & 896) | (i6 & 112) | 6 | ((i3 >> 6) & 7168), 3072, 7632);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z6 = z3;
        } else {
            if (i4 != 0) {
                z3 = false;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1373142751, i3, -1, "com.wangzan101.mika.settings.ui.ChannelRowItem (NotificationsScreen.kt:115)");
            }
            Pair<String, ValueTone> pairChannelLevelValue3 = StatusCopy.INSTANCE.channelLevelValue(channelRow);
            final String strComponent3 = pairChannelLevelValue3.component1();
            final ValueTone valueToneComponent4 = pairChannelLevelValue3.component2();
            ImageVector bell3 = MikaIcons.INSTANCE.getBell();
            if (channelRow.getWarn()) {
                tileTone = TileTone.Warn;
            } else {
                tileTone = TileTone.Neutral;
            }
            TileTone tileTone4 = tileTone;
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            if ((57344 & i3) == 16384) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z4 | ((i3 & 7168) == 2048);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z5) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.NotificationsScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NotificationsScreenKt.ChannelRowItem$lambda$11$lambda$10(function1, fix);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.NotificationsScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NotificationsScreenKt.ChannelRowItem$lambda$11$lambda$10(function1, fix);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-1891987136, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.NotificationsScreenKt.ChannelRowItem.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                    invoke(rowScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope ListRow, Composer composer2, int i7) {
                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                    if ((i7 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1891987136, i7, -1, "com.wangzan101.mika.settings.ui.ChannelRowItem.<anonymous> (NotificationsScreen.kt:122)");
                    }
                    RowsKt.RowValue(strComponent3, valueToneComponent4, composer2, 0, 0);
                    RowsKt.RowChevron(composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54);
            int i7 = i3 << 3;
            RowsKt.m9161ListRowkE2Emc(bell3, str, str2, z3, 0L, tileTone4, null, null, 0L, (Function0) objRememberedValue, null, 0, null, composableLambdaRememberComposableLambda3, composerStartRestartGroup, (i7 & 896) | (i7 & 112) | 6 | ((i3 >> 6) & 7168), 3072, 7632);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z6 = z3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.NotificationsScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NotificationsScreenKt.ChannelRowItem$lambda$12(str, str2, channelRow, fix, function1, z6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChannelRowItem$lambda$11$lambda$10(Function1 function1, Fix fix) {
        function1.invoke(fix);
        return Unit.INSTANCE;
    }
}
