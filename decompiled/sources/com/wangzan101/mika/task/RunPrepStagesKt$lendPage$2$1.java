package com.wangzan101.mika.task;

import com.wangzan101.mika.browser.PageLoans;
import com.wangzan101.mika.browser.UserBrowser;
import com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen;
import com.wangzan101.mika.cap.web.WebStack;
import com.wangzan101.mika.cap.web.WebTab;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RunPrepStages.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunPrepStagesKt$lendPage$2$1", f = "RunPrepStages.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RunPrepStagesKt$lendPage$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ RunAssembly $dispatcher$delegate;
    final /* synthetic */ PageLoans.Loan<WebTab> $pageLoan;
    final /* synthetic */ LazyPhoneScreen $phoneScreen;
    final /* synthetic */ WebStack $stack;
    final /* synthetic */ TaskRun $this_lendPage;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunPrepStagesKt$lendPage$2$1(WebStack webStack, PageLoans.Loan<WebTab> loan, LazyPhoneScreen lazyPhoneScreen, TaskRun taskRun, RunAssembly runAssembly, Continuation<? super RunPrepStagesKt$lendPage$2$1> continuation) {
        super(2, continuation);
        this.$stack = webStack;
        this.$pageLoan = loan;
        this.$phoneScreen = lazyPhoneScreen;
        this.$this_lendPage = taskRun;
        this.$dispatcher$delegate = runAssembly;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RunPrepStagesKt$lendPage$2$1(this.$stack, this.$pageLoan, this.$phoneScreen, this.$this_lendPage, this.$dispatcher$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((RunPrepStagesKt$lendPage$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PageLoans<WebTab> loans;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        WebStack webStack = this.$stack;
        final PageLoans.Loan<WebTab> loan = this.$pageLoan;
        webStack.setBorrowedTouches(new Function1() { // from class: com.wangzan101.mika.task.RunPrepStagesKt$lendPage$2$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Integer.valueOf(RunPrepStagesKt$lendPage$2$1.invokeSuspend$lambda$0(loan, (WebTab) obj2));
            }
        });
        UserBrowser userBrowserExisting = UserBrowser.INSTANCE.existing();
        if (userBrowserExisting == null || (loans = userBrowserExisting.getLoans()) == null) {
            return null;
        }
        PageLoans.Loan<WebTab> loan2 = this.$pageLoan;
        final WebStack webStack2 = this.$stack;
        final LazyPhoneScreen lazyPhoneScreen = this.$phoneScreen;
        final TaskRun taskRun = this.$this_lendPage;
        final RunAssembly runAssembly = this.$dispatcher$delegate;
        return Boxing.boxBoolean(loans.bind(loan2, new PageLoans.Borrower<WebTab>() { // from class: com.wangzan101.mika.task.RunPrepStagesKt$lendPage$2$1.2
            @Override // com.wangzan101.mika.browser.PageLoans.Borrower
            public boolean take(WebTab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                return webStack2.borrow(tab);
            }

            @Override // com.wangzan101.mika.browser.PageLoans.Borrower
            public void giveBack(WebTab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                webStack2.giveBack(tab);
            }

            @Override // com.wangzan101.mika.browser.PageLoans.Borrower
            public void swap(WebTab prev, WebTab next) {
                Intrinsics.checkNotNullParameter(prev, "prev");
                Intrinsics.checkNotNullParameter(next, "next");
                webStack2.swapBorrowed(prev, next);
            }

            @Override // com.wangzan101.mika.browser.PageLoans.Borrower
            public boolean adopt(WebTab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                return webStack2.adopt(tab);
            }

            @Override // com.wangzan101.mika.browser.PageLoans.Borrower
            public void touched() {
                if (webStack2.getOnBorrowedTab()) {
                    if (lazyPhoneScreen.getAcquired()) {
                        ToolDispatcher dispatcher = runAssembly.getDispatcher();
                        if (!Intrinsics.areEqual(dispatcher != null ? dispatcher.getSurface() : null, "web")) {
                            return;
                        }
                    }
                    taskRun.getPhoneRuntime().userOnPage();
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int invokeSuspend$lambda$0(PageLoans.Loan loan, WebTab webTab) {
        return loan.getTouches();
    }
}
