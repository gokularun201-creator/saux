package com.wangzan101.mika.frontdesk;

import com.wangzan101.mika.core.learn.memory.MemoryIndex;
import com.wangzan101.mika.core.learn.memory.MemoryItem;
import com.wangzan101.mika.pocket.PocketGuardManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.InterruptibleKt;
import kotlinx.coroutines.TimeoutKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: AppDeskMemory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/frontdesk/AppDeskMemory;", "", PocketGuardManager.ENABLED, "Lkotlin/Function0;", "", "items", "", "Lcom/wangzan101/mika/core/learn/memory/MemoryItem;", "timeoutMs", "", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;J)V", "recall", "", "text", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "render", "found", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppDeskMemory {
    public static final int $stable = 0;
    private final Function0<Boolean> enabled;
    private final Function0<List<MemoryItem>> items;
    private final long timeoutMs;

    /* JADX WARN: Multi-variable type inference failed */
    public AppDeskMemory(Function0<Boolean> enabled, Function0<? extends List<MemoryItem>> items, long j) {
        Intrinsics.checkNotNullParameter(enabled, "enabled");
        Intrinsics.checkNotNullParameter(items, "items");
        this.enabled = enabled;
        this.items = items;
        this.timeoutMs = j;
    }

    public /* synthetic */ AppDeskMemory(Function0 function0, Function0 function1, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, function1, (i & 4) != 0 ? 3000L : j);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.frontdesk.AppDeskMemory$recall$2, reason: invalid class name */
    /* JADX INFO: compiled from: AppDeskMemory.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.frontdesk.AppDeskMemory$recall$2", f = "AppDeskMemory.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $text;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$text = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AppDeskMemory.this.new AnonymousClass2(this.$text, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                final AppDeskMemory appDeskMemory = AppDeskMemory.this;
                final String str = this.$text;
                this.label = 1;
                obj = InterruptibleKt.runInterruptible(io2, new Function0() { // from class: com.wangzan101.mika.frontdesk.AppDeskMemory$recall$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AppDeskMemory.AnonymousClass2.invokeSuspend$lambda$1(appDeskMemory, str);
                    }
                }, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String invokeSuspend$lambda$1(AppDeskMemory appDeskMemory, String str) {
            List listSearch$default = MemoryIndex.search$default(new MemoryIndex((List) appDeskMemory.items.invoke()), str, 5, false, 4, null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSearch$default, 10));
            Iterator it = listSearch$default.iterator();
            while (it.hasNext()) {
                arrayList.add((MemoryItem) ((Pair) it.next()).getFirst());
            }
            return appDeskMemory.render(arrayList);
        }
    }

    public final Object recall(String str, Continuation<? super String> continuation) {
        if (this.enabled.invoke().booleanValue()) {
            return TimeoutKt.withTimeoutOrNull(this.timeoutMs, new AnonymousClass2(str, null), continuation);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String render(List<MemoryItem> found) {
        StringBuilder sb = new StringBuilder();
        Iterator<MemoryItem> it = found.iterator();
        while (it.hasNext()) {
            String str = "- " + it.next().getContent();
            StringBuilder sb2 = sb;
            String str2 = sb2.length() == 0 ? str : StringUtils.LF + str;
            if (sb.length() + str2.length() > 1500) {
                if (sb2.length() != 0) {
                    break;
                }
                sb.append(AppDeskTaskPortKt.takeWhole(str, 1500));
                break;
            }
            sb.append(str2);
        }
        String string = sb.toString();
        if (StringsKt.isBlank(string)) {
            string = null;
        }
        return string;
    }
}
