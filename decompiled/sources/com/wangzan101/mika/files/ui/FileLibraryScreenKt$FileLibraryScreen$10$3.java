package com.wangzan101.mika.files.ui;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.ui.ChatViewModel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FileLibraryScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class FileLibraryScreenKt$FileLibraryScreen$10$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<LibraryRow> $choosing$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Integer> $error$delegate;
    final /* synthetic */ LibraryRow $item;
    final /* synthetic */ Function1<String, Boolean> $onAdded;
    final /* synthetic */ Map<String, String> $projectIds;
    final /* synthetic */ Map<String, String> $projectNames;
    final /* synthetic */ MutableState<Boolean> $savedElsewhere$delegate;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ ConversationStore $store;
    final /* synthetic */ Map<String, String> $titles;
    final /* synthetic */ ChatViewModel $vm;
    final /* synthetic */ MutableState<Boolean> $working$delegate;

    /* JADX WARN: Multi-variable type inference failed */
    FileLibraryScreenKt$FileLibraryScreen$10$3(ChatViewModel chatViewModel, CoroutineScope coroutineScope, Context context, Function1<? super String, Boolean> function1, LibraryRow libraryRow, ConversationStore conversationStore, Map<String, String> map, MutableState<LibraryRow> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, MutableState<Integer> mutableState4, Map<String, String> map2, Map<String, String> map3) {
        this.$vm = chatViewModel;
        this.$scope = coroutineScope;
        this.$context = context;
        this.$onAdded = function1;
        this.$item = libraryRow;
        this.$store = conversationStore;
        this.$titles = map;
        this.$choosing$delegate = mutableState;
        this.$working$delegate = mutableState2;
        this.$savedElsewhere$delegate = mutableState3;
        this.$error$delegate = mutableState4;
        this.$projectIds = map2;
        this.$projectNames = map3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$1$lambda$0(LibraryRow libraryRow, ConversationStore conversationStore, MutableState mutableState, CoroutineScope coroutineScope, Context context, ChatViewModel chatViewModel, Function1 function1, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4) {
        mutableState.setValue(null);
        FileLibraryScreenKt.FileLibraryScreen$add(coroutineScope, context, chatViewModel, function1, mutableState2, mutableState3, mutableState4, libraryRow, conversationStore.newConversation());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$5$lambda$4$lambda$3(LibraryRow libraryRow, String str, MutableState mutableState, CoroutineScope coroutineScope, Context context, ChatViewModel chatViewModel, Function1 function1, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4) {
        mutableState.setValue(null);
        FileLibraryScreenKt.FileLibraryScreen$add(coroutineScope, context, chatViewModel, function1, mutableState2, mutableState3, mutableState4, libraryRow, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$7$lambda$6(LibraryRow libraryRow, ChatViewModel chatViewModel, MutableState mutableState, CoroutineScope coroutineScope, Context context, Function1 function1, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4) {
        mutableState.setValue(null);
        FileLibraryScreenKt.FileLibraryScreen$add(coroutineScope, context, chatViewModel, function1, mutableState2, mutableState3, mutableState4, libraryRow, chatViewModel.libraryTargetConversation());
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r33v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public final void invoke(androidx.compose.runtime.Composer r45, int r46) {
        /*
            Method dump skipped, instruction units count: 1104
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$10$3.invoke(androidx.compose.runtime.Composer, int):void");
    }
}
