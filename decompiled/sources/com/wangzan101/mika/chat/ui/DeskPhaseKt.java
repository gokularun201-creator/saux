package com.wangzan101.mika.chat.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.frontdesk.DeskTaskPhase;
import com.wangzan101.mika.core.frontdesk.DeskTaskView;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaTheme;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeskPhase.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0004\"\u0018\u0010\u0005\u001a\u00020\u0006*\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"deskPhaseStyle", "Lcom/wangzan101/mika/chat/ui/DeskPhaseStyle;", "view", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskView;", "(Lcom/wangzan101/mika/core/frontdesk/DeskTaskView;Landroidx/compose/runtime/Composer;I)Lcom/wangzan101/mika/chat/ui/DeskPhaseStyle;", "inProgress", "", "getInProgress", "(Lcom/wangzan101/mika/core/frontdesk/DeskTaskView;)Z", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DeskPhaseKt {

    /* JADX INFO: compiled from: DeskPhase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeskTaskPhase.values().length];
            try {
                iArr[DeskTaskPhase.Running.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeskTaskPhase.Queued.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeskTaskPhase.NeedsYou.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DeskTaskPhase.Done.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DeskTaskPhase.Failed.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DeskTaskPhase.Cancelled.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final DeskPhaseStyle deskPhaseStyle(DeskTaskView view, Composer composer, int i) {
        DeskPhaseStyle deskPhaseStyle;
        String strStringResource;
        Intrinsics.checkNotNullParameter(view, "view");
        composer.startReplaceGroup(467448242);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(467448242, i, -1, "com.wangzan101.mika.chat.ui.deskPhaseStyle (DeskPhase.kt:14)");
        }
        MikaColors colors = MikaTheme.INSTANCE.getColors(composer, 6);
        switch (WhenMappings.$EnumSwitchMapping$0[view.getState().ordinal()]) {
            case 1:
                composer.startReplaceGroup(-1753799953);
                deskPhaseStyle = new DeskPhaseStyle(StringResources_androidKt.stringResource(R.string.desk_phase_running, composer, 0), colors.getAccent(), colors.getAccentSoft(), colors.getAccent(), null);
                composer.endReplaceGroup();
                break;
            case 2:
                composer.startReplaceGroup(-1753795821);
                Integer position = view.getPosition();
                composer.startReplaceGroup(-1753794581);
                if (position == null) {
                    strStringResource = null;
                } else {
                    strStringResource = StringResources_androidKt.stringResource(R.string.desk_phase_queued_at, new Object[]{Integer.valueOf(position.intValue())}, composer, 0);
                }
                composer.endReplaceGroup();
                if (strStringResource == null) {
                    strStringResource = StringResources_androidKt.stringResource(R.string.desk_phase_queued, composer, 0);
                }
                deskPhaseStyle = new DeskPhaseStyle(strStringResource, colors.getInk2(), colors.getFill(), colors.getInk3(), null);
                composer.endReplaceGroup();
                break;
            case 3:
                composer.startReplaceGroup(-1753788629);
                deskPhaseStyle = new DeskPhaseStyle(StringResources_androidKt.stringResource(R.string.desk_phase_needs_you, composer, 0), colors.getWarn(), colors.getWarnSoft(), colors.getWarn(), null);
                composer.endReplaceGroup();
                break;
            case 4:
                composer.startReplaceGroup(-1753784800);
                deskPhaseStyle = new DeskPhaseStyle(StringResources_androidKt.stringResource(R.string.desk_phase_done, composer, 0), colors.getOk(), colors.getOkSoft(), colors.getOk(), null);
                composer.endReplaceGroup();
                break;
            case 5:
                composer.startReplaceGroup(-1753781243);
                deskPhaseStyle = new DeskPhaseStyle(StringResources_androidKt.stringResource(R.string.desk_phase_failed, composer, 0), colors.getBad(), colors.getBadSoft(), colors.getBad(), null);
                composer.endReplaceGroup();
                break;
            case 6:
                composer.startReplaceGroup(-1753777433);
                deskPhaseStyle = new DeskPhaseStyle(StringResources_androidKt.stringResource(R.string.desk_phase_cancelled, composer, 0), colors.getInk3(), colors.getFill(), colors.getInk3(), null);
                composer.endReplaceGroup();
                break;
            default:
                composer.startReplaceGroup(-1753800894);
                composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return deskPhaseStyle;
    }

    public static final boolean getInProgress(DeskTaskView deskTaskView) {
        Intrinsics.checkNotNullParameter(deskTaskView, "<this>");
        return deskTaskView.getState() == DeskTaskPhase.Running || deskTaskView.getState() == DeskTaskPhase.Queued || deskTaskView.getState() == DeskTaskPhase.NeedsYou;
    }
}
