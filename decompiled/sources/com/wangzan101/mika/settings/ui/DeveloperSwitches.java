package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.core.agent.SpeedFlags;
import com.wangzan101.mika.i18n.UiTextKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/settings/ui/DeveloperSwitches;", "", "<init>", "()V", "speed", "", "Lcom/wangzan101/mika/settings/ui/DevSwitch;", "flags", "Lcom/wangzan101/mika/core/agent/SpeedFlags;", "experimental", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeveloperSwitches {
    public static final int $stable = 0;
    public static final DeveloperSwitches INSTANCE = new DeveloperSwitches();

    private DeveloperSwitches() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeedFlags speed$lambda$0(SpeedFlags speedFlags, boolean z) {
        return speedFlags.copy((380 & 1) != 0 ? speedFlags.inlineScreen : false, (380 & 2) != 0 ? speedFlags.batchSteps : false, (380 & 4) != 0 ? speedFlags.replay : false, (380 & 8) != 0 ? speedFlags.deepLinks : false, (380 & 16) != 0 ? speedFlags.lightSteps : false, (380 & 32) != 0 ? speedFlags.parallelTasks : false, (380 & 64) != 0 ? speedFlags.structuredCompaction : false, (380 & 128) != 0 ? speedFlags.adaptiveVision : z, (380 & 256) != 0 ? speedFlags.tablesAtBirth : false);
    }

    public final List<DevSwitch> speed(final SpeedFlags flags) {
        Intrinsics.checkNotNullParameter(flags, "flags");
        return CollectionsKt.listOf((Object[]) new DevSwitch[]{new DevSwitch("adaptive-vision", UiTextKt.tr(R.string.dev_adaptive, new Object[0]), UiTextKt.tr(R.string.dev_adaptive_sub, new Object[0]), flags.getAdaptiveVision(), new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperSwitches$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeveloperSwitches.speed$lambda$0(flags, ((Boolean) obj).booleanValue());
            }
        }), new DevSwitch("inline-screen", UiTextKt.tr(R.string.dev_inline, new Object[0]), UiTextKt.tr(R.string.dev_inline_sub, new Object[0]), flags.getInlineScreen(), new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperSwitches$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeveloperSwitches.speed$lambda$1(flags, ((Boolean) obj).booleanValue());
            }
        }), new DevSwitch("batch-steps", UiTextKt.tr(R.string.dev_batch, new Object[0]), UiTextKt.tr(R.string.dev_batch_sub, new Object[0]), flags.getBatchSteps(), new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperSwitches$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeveloperSwitches.speed$lambda$2(flags, ((Boolean) obj).booleanValue());
            }
        }), new DevSwitch("deep-links", UiTextKt.tr(R.string.dev_deep_links, new Object[0]), UiTextKt.tr(R.string.dev_deep_links_sub, new Object[0]), flags.getDeepLinks(), new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperSwitches$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeveloperSwitches.speed$lambda$3(flags, ((Boolean) obj).booleanValue());
            }
        }), new DevSwitch("light-steps", UiTextKt.tr(R.string.dev_light, new Object[0]), UiTextKt.tr(R.string.dev_light_sub, new Object[0]), flags.getLightSteps(), new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperSwitches$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeveloperSwitches.speed$lambda$4(flags, ((Boolean) obj).booleanValue());
            }
        })});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeedFlags speed$lambda$1(SpeedFlags speedFlags, boolean z) {
        return speedFlags.copy((380 & 1) != 0 ? speedFlags.inlineScreen : z, (380 & 2) != 0 ? speedFlags.batchSteps : false, (380 & 4) != 0 ? speedFlags.replay : false, (380 & 8) != 0 ? speedFlags.deepLinks : false, (380 & 16) != 0 ? speedFlags.lightSteps : false, (380 & 32) != 0 ? speedFlags.parallelTasks : false, (380 & 64) != 0 ? speedFlags.structuredCompaction : false, (380 & 128) != 0 ? speedFlags.adaptiveVision : false, (380 & 256) != 0 ? speedFlags.tablesAtBirth : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeedFlags speed$lambda$2(SpeedFlags speedFlags, boolean z) {
        return speedFlags.copy((380 & 1) != 0 ? speedFlags.inlineScreen : false, (380 & 2) != 0 ? speedFlags.batchSteps : z, (380 & 4) != 0 ? speedFlags.replay : false, (380 & 8) != 0 ? speedFlags.deepLinks : false, (380 & 16) != 0 ? speedFlags.lightSteps : false, (380 & 32) != 0 ? speedFlags.parallelTasks : false, (380 & 64) != 0 ? speedFlags.structuredCompaction : false, (380 & 128) != 0 ? speedFlags.adaptiveVision : false, (380 & 256) != 0 ? speedFlags.tablesAtBirth : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeedFlags speed$lambda$3(SpeedFlags speedFlags, boolean z) {
        return speedFlags.copy((380 & 1) != 0 ? speedFlags.inlineScreen : false, (380 & 2) != 0 ? speedFlags.batchSteps : false, (380 & 4) != 0 ? speedFlags.replay : false, (380 & 8) != 0 ? speedFlags.deepLinks : z, (380 & 16) != 0 ? speedFlags.lightSteps : false, (380 & 32) != 0 ? speedFlags.parallelTasks : false, (380 & 64) != 0 ? speedFlags.structuredCompaction : false, (380 & 128) != 0 ? speedFlags.adaptiveVision : false, (380 & 256) != 0 ? speedFlags.tablesAtBirth : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeedFlags speed$lambda$4(SpeedFlags speedFlags, boolean z) {
        return speedFlags.copy((380 & 1) != 0 ? speedFlags.inlineScreen : false, (380 & 2) != 0 ? speedFlags.batchSteps : false, (380 & 4) != 0 ? speedFlags.replay : false, (380 & 8) != 0 ? speedFlags.deepLinks : false, (380 & 16) != 0 ? speedFlags.lightSteps : z, (380 & 32) != 0 ? speedFlags.parallelTasks : false, (380 & 64) != 0 ? speedFlags.structuredCompaction : false, (380 & 128) != 0 ? speedFlags.adaptiveVision : false, (380 & 256) != 0 ? speedFlags.tablesAtBirth : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeedFlags experimental$lambda$5(SpeedFlags speedFlags, boolean z) {
        return speedFlags.copy((380 & 1) != 0 ? speedFlags.inlineScreen : false, (380 & 2) != 0 ? speedFlags.batchSteps : false, (380 & 4) != 0 ? speedFlags.replay : z, (380 & 8) != 0 ? speedFlags.deepLinks : false, (380 & 16) != 0 ? speedFlags.lightSteps : false, (380 & 32) != 0 ? speedFlags.parallelTasks : false, (380 & 64) != 0 ? speedFlags.structuredCompaction : false, (380 & 128) != 0 ? speedFlags.adaptiveVision : false, (380 & 256) != 0 ? speedFlags.tablesAtBirth : false);
    }

    public final List<DevSwitch> experimental(final SpeedFlags flags) {
        Intrinsics.checkNotNullParameter(flags, "flags");
        return CollectionsKt.listOf((Object[]) new DevSwitch[]{new DevSwitch("replay", UiTextKt.tr(R.string.dev_replay, new Object[0]), UiTextKt.tr(R.string.dev_replay_sub, new Object[0]), flags.getReplay(), new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperSwitches$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeveloperSwitches.experimental$lambda$5(flags, ((Boolean) obj).booleanValue());
            }
        }), new DevSwitch("parallel-tasks", UiTextKt.tr(R.string.dev_parallel, new Object[0]), UiTextKt.tr(R.string.dev_parallel_sub, new Object[0]), flags.getParallelTasks(), new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperSwitches$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeveloperSwitches.experimental$lambda$6(flags, ((Boolean) obj).booleanValue());
            }
        }), new DevSwitch("structured-compaction", UiTextKt.tr(R.string.dev_compaction, new Object[0]), UiTextKt.tr(R.string.dev_compaction_sub, new Object[0]), flags.getStructuredCompaction(), new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperSwitches$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeveloperSwitches.experimental$lambda$7(flags, ((Boolean) obj).booleanValue());
            }
        }), new DevSwitch("tables-at-birth", UiTextKt.tr(R.string.dev_screen_tables, new Object[0]), UiTextKt.tr(R.string.dev_screen_tables_sub, new Object[0]), flags.getTablesAtBirth(), new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperSwitches$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeveloperSwitches.experimental$lambda$8(flags, ((Boolean) obj).booleanValue());
            }
        })});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeedFlags experimental$lambda$6(SpeedFlags speedFlags, boolean z) {
        return speedFlags.copy((380 & 1) != 0 ? speedFlags.inlineScreen : false, (380 & 2) != 0 ? speedFlags.batchSteps : false, (380 & 4) != 0 ? speedFlags.replay : false, (380 & 8) != 0 ? speedFlags.deepLinks : false, (380 & 16) != 0 ? speedFlags.lightSteps : false, (380 & 32) != 0 ? speedFlags.parallelTasks : z, (380 & 64) != 0 ? speedFlags.structuredCompaction : false, (380 & 128) != 0 ? speedFlags.adaptiveVision : false, (380 & 256) != 0 ? speedFlags.tablesAtBirth : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeedFlags experimental$lambda$7(SpeedFlags speedFlags, boolean z) {
        return speedFlags.copy((380 & 1) != 0 ? speedFlags.inlineScreen : false, (380 & 2) != 0 ? speedFlags.batchSteps : false, (380 & 4) != 0 ? speedFlags.replay : false, (380 & 8) != 0 ? speedFlags.deepLinks : false, (380 & 16) != 0 ? speedFlags.lightSteps : false, (380 & 32) != 0 ? speedFlags.parallelTasks : false, (380 & 64) != 0 ? speedFlags.structuredCompaction : z, (380 & 128) != 0 ? speedFlags.adaptiveVision : false, (380 & 256) != 0 ? speedFlags.tablesAtBirth : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeedFlags experimental$lambda$8(SpeedFlags speedFlags, boolean z) {
        return speedFlags.copy((380 & 1) != 0 ? speedFlags.inlineScreen : false, (380 & 2) != 0 ? speedFlags.batchSteps : false, (380 & 4) != 0 ? speedFlags.replay : false, (380 & 8) != 0 ? speedFlags.deepLinks : false, (380 & 16) != 0 ? speedFlags.lightSteps : false, (380 & 32) != 0 ? speedFlags.parallelTasks : false, (380 & 64) != 0 ? speedFlags.structuredCompaction : false, (380 & 128) != 0 ? speedFlags.adaptiveVision : false, (380 & 256) != 0 ? speedFlags.tablesAtBirth : z);
    }
}
