package com.wangzan101.mika.settings.ui.models;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.core.model.GroupMember;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelGroupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ModelGroupScreenKt$ModelGroupEditorScreen$3$4$1$1 implements Function3<RowScope, Composer, Integer, Unit> {
    final /* synthetic */ int $i;
    final /* synthetic */ GroupMember $m;
    final /* synthetic */ MutableState<List<GroupMember>> $members$delegate;
    final /* synthetic */ Provider $p;

    ModelGroupScreenKt$ModelGroupEditorScreen$3$4$1$1(Provider provider, GroupMember groupMember, MutableState<List<GroupMember>> mutableState, int i) {
        this.$p = provider;
        this.$m = groupMember;
        this.$members$delegate = mutableState;
        this.$i = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
        invoke(rowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(MutableState mutableState, int i, GroupMember groupMember, boolean z) {
        List mutableList = CollectionsKt.toMutableList((Collection) ModelGroupScreenKt.ModelGroupEditorScreen$lambda$25(mutableState));
        mutableList.set(i, GroupMember.copy$default(groupMember, null, 0, 0, z, null, null, 55, null));
        ModelGroupScreenKt.ModelGroupEditorScreen$lambda$26(mutableState, mutableList);
        return Unit.INSTANCE;
    }

    public final void invoke(RowScope ListRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(134226994, i, -1, "com.wangzan101.mika.settings.ui.models.ModelGroupEditorScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupScreen.kt:182)");
        }
        Provider provider = this.$p;
        String name = provider != null ? provider.getName() : null;
        if (name == null) {
            name = "";
        }
        RowsKt.RowValue(name, null, composer, 0, 2);
        boolean enabled = this.$m.getEnabled();
        composer.startReplaceGroup(-1746271574);
        boolean zChanged = composer.changed(this.$members$delegate) | composer.changed(this.$i) | composer.changedInstance(this.$m);
        final MutableState<List<GroupMember>> mutableState = this.$members$delegate;
        final int i2 = this.$i;
        final GroupMember groupMember = this.$m;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupEditorScreen$3$4$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ModelGroupScreenKt$ModelGroupEditorScreen$3$4$1$1.invoke$lambda$2$lambda$1(mutableState, i2, groupMember, ((Boolean) obj).booleanValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ControlsKt.MikaSwitch(enabled, (Function1) objRememberedValue, null, false, composer, 0, 12);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
