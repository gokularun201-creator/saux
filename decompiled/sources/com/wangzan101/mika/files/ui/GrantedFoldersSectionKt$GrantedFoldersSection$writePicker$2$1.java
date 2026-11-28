package com.wangzan101.mika.files.ui;

import android.net.Uri;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.cap.sandbox.GrantedFolderFiles;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: GrantedFoldersSection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class GrantedFoldersSectionKt$GrantedFoldersSection$writePicker$2$1 extends FunctionReferenceImpl implements Function1<Pair<? extends Uri, ? extends Integer>, Unit> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<Boolean> $error$delegate;
    final /* synthetic */ GrantedFolderFiles $folders;
    final /* synthetic */ MutableState<List<GrantedFolderFiles.Grant>> $grants$delegate;
    final /* synthetic */ Mutex $refreshLock;
    final /* synthetic */ CoroutineScope $scope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrantedFoldersSectionKt$GrantedFoldersSection$writePicker$2$1(GrantedFolderFiles grantedFolderFiles, CoroutineScope coroutineScope, Mutex mutex, MutableState<Boolean> mutableState, MutableState<List<GrantedFolderFiles.Grant>> mutableState2, MutableState<Boolean> mutableState3) {
        super(1, Intrinsics.Kotlin.class, UiStates.SELECTED, "GrantedFoldersSection$selected(Lcom/wangzan101/mika/cap/sandbox/GrantedFolderFiles;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/sync/Mutex;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lkotlin/Pair;)V", 0);
        this.$folders = grantedFolderFiles;
        this.$scope = coroutineScope;
        this.$refreshLock = mutex;
        this.$busy$delegate = mutableState;
        this.$grants$delegate = mutableState2;
        this.$error$delegate = mutableState3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends Uri, ? extends Integer> pair) {
        invoke2((Pair<? extends Uri, Integer>) pair);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Pair<? extends Uri, Integer> pair) {
        GrantedFoldersSectionKt.GrantedFoldersSection$selected(this.$folders, this.$scope, this.$refreshLock, this.$busy$delegate, this.$grants$delegate, this.$error$delegate, pair);
    }
}
