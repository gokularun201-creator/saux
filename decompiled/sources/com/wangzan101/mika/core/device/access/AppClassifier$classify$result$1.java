package com.wangzan101.mika.core.device.access;

import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.ModelReply;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.prompt.Prompts;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: AppClassifier.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "", "Lcom/wangzan101/mika/core/device/access/AppClassification;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.device.access.AppClassifier$classify$result$1", f = "AppClassifier.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
final class AppClassifier$classify$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends AppClassification>>, Object> {
    final /* synthetic */ List<Pair<String, String>> $apps;
    final /* synthetic */ ChatModel $candidate;
    final /* synthetic */ JsonObject $input;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppClassifier$classify$result$1(ChatModel chatModel, JsonObject jsonObject, List<Pair<String, String>> list, Continuation<? super AppClassifier$classify$result$1> continuation) {
        super(2, continuation);
        this.$candidate = chatModel;
        this.$input = jsonObject;
        this.$apps = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppClassifier$classify$result$1(this.$candidate, this.$input, this.$apps, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, ? extends AppClassification>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Map<String, AppClassification>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Map<String, AppClassification>> continuation) {
        return ((AppClassifier$classify$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$candidate.complete(Prompts.INSTANCE.role("app_classifier"), CollectionsKt.listOf(new Message(Role.User, CollectionsKt.listOf(new Part.Text(this.$input.toString())), Author.User, false, 8, null)), CollectionsKt.emptyList(), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        AppClassifier.Companion companion = AppClassifier.INSTANCE;
        List<Part> parts = ((ModelReply) obj).getParts();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : parts) {
            if (obj2 instanceof Part.Text) {
                arrayList.add(obj2);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.device.access.AppClassifier$classify$result$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return AppClassifier$classify$result$1.invokeSuspend$lambda$0((Part.Text) obj3);
            }
        }, 30, null);
        List<Pair<String, String>> list = this.$apps;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add((String) ((Pair) it.next()).getFirst());
        }
        return companion.parse(strJoinToString$default, CollectionsKt.toSet(arrayList2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$0(Part.Text text) {
        return text.getText();
    }
}
