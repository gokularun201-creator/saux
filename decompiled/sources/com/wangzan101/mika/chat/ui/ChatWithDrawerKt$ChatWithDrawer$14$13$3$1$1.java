package com.wangzan101.mika.chat.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.wangzan101.mika.chat.ConversationSearch;
import com.wangzan101.mika.chat.ConversationSummary;
import com.wangzan101.mika.chat.SearchResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ChatWithDrawer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatWithDrawerKt$ChatWithDrawer$14$13$3$1$1", f = "ChatWithDrawer.kt", i = {0, 1}, l = {373, 374}, m = "invokeSuspend", n = {"q", "q"}, s = {"L$0", "L$0"})
final class ChatWithDrawerKt$ChatWithDrawer$14$13$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<ConversationSummary> $candidates;
    final /* synthetic */ ConversationSearch $engine;
    final /* synthetic */ State<Boolean> $open$delegate;
    final /* synthetic */ MutableState<String> $query$delegate;
    final /* synthetic */ MutableState<SearchOutcome> $searchOutcome$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatWithDrawerKt$ChatWithDrawer$14$13$3$1$1(ConversationSearch conversationSearch, List<ConversationSummary> list, MutableState<String> mutableState, State<Boolean> state, MutableState<SearchOutcome> mutableState2, Continuation<? super ChatWithDrawerKt$ChatWithDrawer$14$13$3$1$1> continuation) {
        super(2, continuation);
        this.$engine = conversationSearch;
        this.$candidates = list;
        this.$query$delegate = mutableState;
        this.$open$delegate = state;
        this.$searchOutcome$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatWithDrawerKt$ChatWithDrawer$14$13$3$1$1(this.$engine, this.$candidates, this.$query$delegate, this.$open$delegate, this.$searchOutcome$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatWithDrawerKt$ChatWithDrawer$14$13$3$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            string = StringsKt.trim((CharSequence) ChatWithDrawerKt.AnonymousClass14.invoke$lambda$17(this.$query$delegate)).toString();
            if (this.$engine != null && ChatWithDrawerKt.AnonymousClass14.invoke$lambda$14(this.$open$delegate) && string.length() != 0) {
                if (this.$candidates.isEmpty()) {
                    this.$searchOutcome$delegate.setValue(new SearchOutcome(string, CollectionsKt.emptyList(), false, false, 8, null));
                    return Unit.INSTANCE;
                }
                this.$searchOutcome$delegate.setValue(new SearchOutcome(string, this.$engine.titleMatches(string, this.$candidates), true, false, 8, null));
                this.L$0 = string;
                this.label = 1;
                if (DelayKt.delay(180L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.$searchOutcome$delegate.setValue(null);
                return Unit.INSTANCE;
            }
        } else {
            if (i == 1) {
                String str2 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                string = str2;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            SearchResult searchResult = (SearchResult) obj;
            this.$searchOutcome$delegate.setValue(new SearchOutcome(str, searchResult.getHits(), false, searchResult.getTruncated()));
            return Unit.INSTANCE;
        }
        this.L$0 = string;
        this.label = 2;
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new ChatWithDrawerKt$ChatWithDrawer$14$13$3$1$1$result$1(this.$engine, string, this.$candidates, null), this);
        if (objWithContext == coroutine_suspended) {
            return coroutine_suspended;
        }
        str = string;
        obj = objWithContext;
        SearchResult searchResult2 = (SearchResult) obj;
        this.$searchOutcome$delegate.setValue(new SearchOutcome(str, searchResult2.getHits(), false, searchResult2.getTruncated()));
        return Unit.INSTANCE;
    }
}
