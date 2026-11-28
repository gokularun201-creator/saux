package com.wangzan101.mika.voice.vendors;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: VendorModelLists.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a \u0012\u0004\u0012\u00020\u0002\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00040\u00030\u0001H\n"}, d2 = {"<anonymous>", "", "", "", "Lkotlin/Pair;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.vendors.VendorModelLists$siliconFlow$3$custom$1", f = "VendorModelLists.kt", i = {}, l = {168}, m = "invokeSuspend", n = {}, s = {})
final class VendorModelLists$siliconFlow$3$custom$1 extends SuspendLambda implements Function1<Continuation<? super Map<String, ? extends List<? extends Pair<? extends String, ? extends String>>>>, Object> {
    final /* synthetic */ Pair<String, String> $auth;
    final /* synthetic */ String $b;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VendorModelLists$siliconFlow$3$custom$1(String str, Pair<String, String> pair, Continuation<? super VendorModelLists$siliconFlow$3$custom$1> continuation) {
        super(1, continuation);
        this.$b = str;
        this.$auth = pair;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new VendorModelLists$siliconFlow$3$custom$1(this.$b, this.$auth, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Map<String, ? extends List<? extends Pair<? extends String, ? extends String>>>> continuation) {
        return invoke2((Continuation<? super Map<String, ? extends List<Pair<String, String>>>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super Map<String, ? extends List<Pair<String, String>>>> continuation) {
        return ((VendorModelLists$siliconFlow$3$custom$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        VendorModelLists vendorModelLists;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            VendorModelLists vendorModelLists2 = VendorModelLists.INSTANCE;
            VendorModelLists vendorModelLists3 = VendorModelLists.INSTANCE;
            String str = this.$b + "/audio/voice/list";
            Pair[] pairArr = {this.$auth};
            this.L$0 = vendorModelLists2;
            this.label = 1;
            Object obj2 = vendorModelLists3.get(str, pairArr, this);
            if (obj2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = obj2;
            vendorModelLists = vendorModelLists2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vendorModelLists = (VendorModelLists) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return vendorModelLists.siliconFlowVoices((JsonElement) obj);
    }
}
