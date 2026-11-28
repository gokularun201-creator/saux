package com.wangzan101.mika.files.ui;

import android.content.res.Configuration;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: FileLibraryScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class FileLibraryScreenKt$FileLibraryScreen$8$1$6$2 implements Function3<FlowRowScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $conversation$delegate;
    final /* synthetic */ String $conversationLabel;
    final /* synthetic */ MutableState<Boolean> $conversationMenu$delegate;
    final /* synthetic */ String $initialConversation;
    final /* synthetic */ Map<String, String> $projectIds;
    final /* synthetic */ Map<String, String> $projectNames;
    final /* synthetic */ MutableIntState $source$delegate;
    final /* synthetic */ String $sourceLabel;
    final /* synthetic */ MutableState<Boolean> $sourceMenu$delegate;
    final /* synthetic */ Map<String, String> $titles;
    final /* synthetic */ MutableState<LibraryFileType> $type$delegate;
    final /* synthetic */ String $typeLabel;
    final /* synthetic */ MutableState<Boolean> $typeMenu$delegate;

    FileLibraryScreenKt$FileLibraryScreen$8$1$6$2(String str, String str2, String str3, MutableState<String> mutableState, MutableState<Boolean> mutableState2, Map<String, String> map, String str4, Map<String, String> map2, Map<String, String> map3, MutableIntState mutableIntState, MutableState<Boolean> mutableState3, MutableState<LibraryFileType> mutableState4, MutableState<Boolean> mutableState5) {
        this.$conversationLabel = str;
        this.$sourceLabel = str2;
        this.$typeLabel = str3;
        this.$conversation$delegate = mutableState;
        this.$conversationMenu$delegate = mutableState2;
        this.$titles = map;
        this.$initialConversation = str4;
        this.$projectIds = map2;
        this.$projectNames = map3;
        this.$source$delegate = mutableIntState;
        this.$sourceMenu$delegate = mutableState3;
        this.$type$delegate = mutableState4;
        this.$typeMenu$delegate = mutableState5;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer, Integer num) {
        invoke(flowRowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
        FileLibraryScreenKt.FileLibraryScreen$lambda$44(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(MutableState mutableState) {
        FileLibraryScreenKt.FileLibraryScreen$lambda$44(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$1$6$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: FileLibraryScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $conversation$delegate;
        final /* synthetic */ MutableState<Boolean> $conversationMenu$delegate;
        final /* synthetic */ String $initialConversation;
        final /* synthetic */ Map<String, String> $projectIds;
        final /* synthetic */ Map<String, String> $projectNames;
        final /* synthetic */ Map<String, String> $titles;

        AnonymousClass3(MutableState<String> mutableState, Map<String, String> map, String str, MutableState<Boolean> mutableState2, Map<String, String> map2, Map<String, String> map3) {
            this.$conversation$delegate = mutableState;
            this.$titles = map;
            this.$initialConversation = str;
            this.$conversationMenu$delegate = mutableState2;
            this.$projectIds = map2;
            this.$projectNames = map3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2) {
            mutableState.setValue(null);
            FileLibraryScreenKt.FileLibraryScreen$lambda$44(mutableState2, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(String str, MutableState mutableState, MutableState mutableState2) {
            mutableState.setValue(str);
            FileLibraryScreenKt.FileLibraryScreen$lambda$44(mutableState2, false);
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope LibraryFilterPill, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(LibraryFilterPill, "$this$LibraryFilterPill");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(222077938, i, -1, "com.wangzan101.mika.files.ui.FileLibraryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FileLibraryScreen.kt:399)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.file_library_all, composer, 0);
            boolean z = FileLibraryScreenKt.FileLibraryScreen$lambda$32(this.$conversation$delegate) == null;
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$conversation$delegate);
            final MutableState<String> mutableState = this.$conversation$delegate;
            final MutableState<Boolean> mutableState2 = this.$conversationMenu$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$1$6$2$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FileLibraryScreenKt$FileLibraryScreen$8$1$6$2.AnonymousClass3.invoke$lambda$1$lambda$0(mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            FileLibraryPartsKt.FilterMenuItem(strStringResource, z, (Function0) objRememberedValue, composer, 0);
            composer.startReplaceGroup(-1331456931);
            Map<String, String> map = this.$titles;
            final MutableState<String> mutableState3 = this.$conversation$delegate;
            Map<String, String> map2 = this.$projectIds;
            Map<String, String> map3 = this.$projectNames;
            final MutableState<Boolean> mutableState4 = this.$conversationMenu$delegate;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                final String key = entry.getKey();
                String value = entry.getValue();
                String strFileLibraryScreen$displayTitle = FileLibraryScreenKt.FileLibraryScreen$displayTitle(map, map2, map3, key);
                if (strFileLibraryScreen$displayTitle != null) {
                    value = strFileLibraryScreen$displayTitle;
                }
                boolean zAreEqual = Intrinsics.areEqual(FileLibraryScreenKt.FileLibraryScreen$lambda$32(mutableState3), key);
                composer.startReplaceGroup(-1746271574);
                boolean zChanged2 = composer.changed(mutableState3) | composer.changed(key);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$1$6$2$3$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FileLibraryScreenKt$FileLibraryScreen$8$1$6$2.AnonymousClass3.invoke$lambda$4$lambda$3$lambda$2(key, mutableState3, mutableState4);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                FileLibraryPartsKt.FilterMenuItem(value, zAreEqual, (Function0) objRememberedValue2, composer, 0);
            }
            composer.endReplaceGroup();
            String str = this.$initialConversation;
            if (str != null && !this.$titles.containsKey(str)) {
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.file_library_current, composer, 0);
                boolean zAreEqual2 = Intrinsics.areEqual(FileLibraryScreenKt.FileLibraryScreen$lambda$32(this.$conversation$delegate), this.$initialConversation);
                composer.startReplaceGroup(-1746271574);
                boolean zChanged3 = composer.changed(this.$conversation$delegate) | composer.changed(this.$initialConversation);
                final String str2 = this.$initialConversation;
                final MutableState<String> mutableState5 = this.$conversation$delegate;
                final MutableState<Boolean> mutableState6 = this.$conversationMenu$delegate;
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$1$6$2$3$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FileLibraryScreenKt$FileLibraryScreen$8$1$6$2.AnonymousClass3.invoke$lambda$6$lambda$5(str2, mutableState5, mutableState6);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                composer.endReplaceGroup();
                FileLibraryPartsKt.FilterMenuItem(strStringResource2, zAreEqual2, (Function0) objRememberedValue3, composer, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5(String str, MutableState mutableState, MutableState mutableState2) {
            mutableState.setValue(str);
            FileLibraryScreenKt.FileLibraryScreen$lambda$44(mutableState2, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState) {
        FileLibraryScreenKt.FileLibraryScreen$lambda$47(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(MutableState mutableState) {
        FileLibraryScreenKt.FileLibraryScreen$lambda$47(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$1$6$2$6, reason: invalid class name */
    /* JADX INFO: compiled from: FileLibraryScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableIntState $source$delegate;
        final /* synthetic */ MutableState<Boolean> $sourceMenu$delegate;

        AnonymousClass6(MutableIntState mutableIntState, MutableState<Boolean> mutableState) {
            this.$source$delegate = mutableIntState;
            this.$sourceMenu$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(int i, MutableIntState mutableIntState, MutableState mutableState) {
            mutableIntState.setIntValue(i);
            FileLibraryScreenKt.FileLibraryScreen$lambda$47(mutableState, false);
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope LibraryFilterPill, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(LibraryFilterPill, "$this$LibraryFilterPill");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2119494359, i, -1, "com.wangzan101.mika.files.ui.FileLibraryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FileLibraryScreen.kt:424)");
            }
            List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.string.file_library_sources), Integer.valueOf(R.string.file_library_input), Integer.valueOf(R.string.file_library_output)});
            final MutableIntState mutableIntState = this.$source$delegate;
            final MutableState<Boolean> mutableState = this.$sourceMenu$delegate;
            final int i2 = 0;
            for (Object obj : listListOf) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String strStringResource = StringResources_androidKt.stringResource(((Number) obj).intValue(), composer, 0);
                boolean z = FileLibraryScreenKt.FileLibraryScreen$lambda$36(mutableIntState) == i2;
                composer.startReplaceGroup(-1746271574);
                boolean zChanged = composer.changed(mutableIntState) | composer.changed(i2);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$1$6$2$6$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FileLibraryScreenKt$FileLibraryScreen$8$1$6$2.AnonymousClass6.invoke$lambda$2$lambda$1$lambda$0(i2, mutableIntState, mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                FileLibraryPartsKt.FilterMenuItem(strStringResource, z, (Function0) objRememberedValue, composer, 0);
                i2 = i3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    public final void invoke(FlowRowScope FlowRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1739746823, i, -1, "com.wangzan101.mika.files.ui.FileLibraryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FileLibraryScreen.kt:390)");
        }
        ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localConfiguration);
        ComposerKt.sourceInformationMarkerEnd(composer);
        float fM6316unboximpl = ((Dp) RangesKt.coerceAtLeast(Dp.m6300boximpl(Dp.m6302constructorimpl(Dp.m6302constructorimpl(Dp.m6302constructorimpl(Dp.m6302constructorimpl(((Configuration) objConsume).screenWidthDp) - Dp.m6302constructorimpl(32)) - Dp.m6302constructorimpl(10)) / 2)), Dp.m6300boximpl(Dp.m6302constructorimpl(120)))).m6316unboximpl();
        String str = this.$conversationLabel;
        boolean z = FileLibraryScreenKt.FileLibraryScreen$lambda$32(this.$conversation$delegate) != null;
        boolean zFileLibraryScreen$lambda$43 = FileLibraryScreenKt.FileLibraryScreen$lambda$43(this.$conversationMenu$delegate);
        composer.startReplaceGroup(5004770);
        final MutableState<Boolean> mutableState = this.$conversationMenu$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$1$6$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FileLibraryScreenKt$FileLibraryScreen$8$1$6$2.invoke$lambda$1$lambda$0(mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        Function0 function0 = (Function0) objRememberedValue;
        composer.endReplaceGroup();
        composer.startReplaceGroup(5004770);
        final MutableState<Boolean> mutableState2 = this.$conversationMenu$delegate;
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$1$6$2$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FileLibraryScreenKt$FileLibraryScreen$8$1$6$2.invoke$lambda$3$lambda$2(mutableState2);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        FileLibraryPartsKt.LibraryFilterPill(str, z, zFileLibraryScreen$lambda$43, function0, (Function0) objRememberedValue2, SizeKt.m735widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, fM6316unboximpl, 1, null), ComposableLambdaKt.rememberComposableLambda(222077938, true, new AnonymousClass3(this.$conversation$delegate, this.$titles, this.$initialConversation, this.$conversationMenu$delegate, this.$projectIds, this.$projectNames), composer, 54), composer, 1600512, 0);
        String str2 = this.$sourceLabel;
        boolean z2 = FileLibraryScreenKt.FileLibraryScreen$lambda$36(this.$source$delegate) != 0;
        boolean zFileLibraryScreen$lambda$46 = FileLibraryScreenKt.FileLibraryScreen$lambda$46(this.$sourceMenu$delegate);
        composer.startReplaceGroup(5004770);
        final MutableState<Boolean> mutableState3 = this.$sourceMenu$delegate;
        Object objRememberedValue3 = composer.rememberedValue();
        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$1$6$2$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FileLibraryScreenKt$FileLibraryScreen$8$1$6$2.invoke$lambda$5$lambda$4(mutableState3);
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        Function0 function1 = (Function0) objRememberedValue3;
        composer.endReplaceGroup();
        composer.startReplaceGroup(5004770);
        final MutableState<Boolean> mutableState4 = this.$sourceMenu$delegate;
        Object objRememberedValue4 = composer.rememberedValue();
        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$1$6$2$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FileLibraryScreenKt$FileLibraryScreen$8$1$6$2.invoke$lambda$7$lambda$6(mutableState4);
                }
            };
            composer.updateRememberedValue(objRememberedValue4);
        }
        composer.endReplaceGroup();
        FileLibraryPartsKt.LibraryFilterPill(str2, z2, zFileLibraryScreen$lambda$46, function1, (Function0) objRememberedValue4, SizeKt.m735widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, fM6316unboximpl, 1, null), ComposableLambdaKt.rememberComposableLambda(-2119494359, true, new AnonymousClass6(this.$source$delegate, this.$sourceMenu$delegate), composer, 54), composer, 1600512, 0);
        String str3 = this.$typeLabel;
        boolean z3 = FileLibraryScreenKt.FileLibraryScreen$lambda$40(this.$type$delegate) != null;
        boolean zFileLibraryScreen$lambda$49 = FileLibraryScreenKt.FileLibraryScreen$lambda$49(this.$typeMenu$delegate);
        composer.startReplaceGroup(5004770);
        final MutableState<Boolean> mutableState5 = this.$typeMenu$delegate;
        Object objRememberedValue5 = composer.rememberedValue();
        if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$1$6$2$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FileLibraryScreenKt$FileLibraryScreen$8$1$6$2.invoke$lambda$9$lambda$8(mutableState5);
                }
            };
            composer.updateRememberedValue(objRememberedValue5);
        }
        Function0 function2 = (Function0) objRememberedValue5;
        composer.endReplaceGroup();
        composer.startReplaceGroup(5004770);
        final MutableState<Boolean> mutableState6 = this.$typeMenu$delegate;
        Object objRememberedValue6 = composer.rememberedValue();
        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$1$6$2$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FileLibraryScreenKt$FileLibraryScreen$8$1$6$2.invoke$lambda$11$lambda$10(mutableState6);
                }
            };
            composer.updateRememberedValue(objRememberedValue6);
        }
        composer.endReplaceGroup();
        FileLibraryPartsKt.LibraryFilterPill(str3, z3, zFileLibraryScreen$lambda$49, function2, (Function0) objRememberedValue6, TestTagKt.testTag(SizeKt.m735widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, fM6316unboximpl, 1, null), "file-library-type-filter"), ComposableLambdaKt.rememberComposableLambda(-1855473494, true, new AnonymousClass9(this.$type$delegate, this.$typeMenu$delegate), composer, 54), composer, 1600512, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$8(MutableState mutableState) {
        FileLibraryScreenKt.FileLibraryScreen$lambda$50(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$11$lambda$10(MutableState mutableState) {
        FileLibraryScreenKt.FileLibraryScreen$lambda$50(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$1$6$2$9, reason: invalid class name */
    /* JADX INFO: compiled from: FileLibraryScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass9 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<LibraryFileType> $type$delegate;
        final /* synthetic */ MutableState<Boolean> $typeMenu$delegate;

        AnonymousClass9(MutableState<LibraryFileType> mutableState, MutableState<Boolean> mutableState2) {
            this.$type$delegate = mutableState;
            this.$typeMenu$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2) {
            mutableState.setValue(null);
            FileLibraryScreenKt.FileLibraryScreen$lambda$50(mutableState2, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(LibraryFileType libraryFileType, MutableState mutableState, MutableState mutableState2) {
            mutableState.setValue(libraryFileType);
            FileLibraryScreenKt.FileLibraryScreen$lambda$50(mutableState2, false);
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope LibraryFilterPill, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(LibraryFilterPill, "$this$LibraryFilterPill");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1855473494, i, -1, "com.wangzan101.mika.files.ui.FileLibraryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FileLibraryScreen.kt:439)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.file_library_type_all, composer, 0);
            boolean z = FileLibraryScreenKt.FileLibraryScreen$lambda$40(this.$type$delegate) == null;
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$type$delegate);
            final MutableState<LibraryFileType> mutableState = this.$type$delegate;
            final MutableState<Boolean> mutableState2 = this.$typeMenu$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$1$6$2$9$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FileLibraryScreenKt$FileLibraryScreen$8$1$6$2.AnonymousClass9.invoke$lambda$1$lambda$0(mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            FileLibraryPartsKt.FilterMenuItem(strStringResource, z, (Function0) objRememberedValue, composer, 0);
            EnumEntries<LibraryFileType> entries = LibraryFileType.getEntries();
            final MutableState<LibraryFileType> mutableState3 = this.$type$delegate;
            final MutableState<Boolean> mutableState4 = this.$typeMenu$delegate;
            Iterator<LibraryFileType> it = entries.iterator();
            while (it.hasNext()) {
                final LibraryFileType next = it.next();
                String strStringResource2 = StringResources_androidKt.stringResource(next.getLabel(), composer, 0);
                boolean z2 = FileLibraryScreenKt.FileLibraryScreen$lambda$40(mutableState3) == next;
                composer.startReplaceGroup(-1746271574);
                boolean zChanged2 = composer.changed(mutableState3) | composer.changed(next.ordinal());
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$1$6$2$9$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FileLibraryScreenKt$FileLibraryScreen$8$1$6$2.AnonymousClass9.invoke$lambda$4$lambda$3$lambda$2(next, mutableState3, mutableState4);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                FileLibraryPartsKt.FilterMenuItem(strStringResource2, z2, (Function0) objRememberedValue2, composer, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }
}
