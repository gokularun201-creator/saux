package com.wangzan101.mika.voice.vendors;

import com.wangzan101.mika.voice.model.ListedModel;
import com.wangzan101.mika.voice.model.VoiceCapability;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: VendorModelLists.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/voice/model/ListedModel;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.vendors.VendorModelLists$miniMax$1$listed$1", f = "VendorModelLists.kt", i = {}, l = {239}, m = "invokeSuspend", n = {}, s = {})
final class VendorModelLists$miniMax$1$listed$1 extends SuspendLambda implements Function1<Continuation<? super List<? extends ListedModel>>, Object> {
    final /* synthetic */ Pair<String, String> $auth;
    final /* synthetic */ String $host;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VendorModelLists$miniMax$1$listed$1(String str, Pair<String, String> pair, Continuation<? super VendorModelLists$miniMax$1$listed$1> continuation) {
        super(1, continuation);
        this.$host = str;
        this.$auth = pair;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new VendorModelLists$miniMax$1$listed$1(this.$host, this.$auth, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends ListedModel>> continuation) {
        return invoke2((Continuation<? super List<ListedModel>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<ListedModel>> continuation) {
        return ((VendorModelLists$miniMax$1$listed$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorModelLists$miniMax$1$listed$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: VendorModelLists.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, Set<? extends VoiceCapability>> {
        AnonymousClass1(Object obj) {
            super(1, obj, VendorModelLists.class, "miniMaxCaps", "miniMaxCaps(Ljava/lang/String;)Ljava/util/Set;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Set<VoiceCapability> invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((VendorModelLists) this.receiver).miniMaxCaps(p0);
        }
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
            String str = this.$host + "/v1/models";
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
        return vendorModelLists.openAiShaped((JsonElement) obj, new AnonymousClass1(VendorModelLists.INSTANCE));
    }
}
