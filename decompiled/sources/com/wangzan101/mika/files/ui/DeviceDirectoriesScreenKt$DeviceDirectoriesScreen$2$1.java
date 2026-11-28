package com.wangzan101.mika.files.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.HelperHub;
import com.wangzan101.mika.settings.DeviceDirectory;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: DeviceDirectoriesScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$2$1", f = "DeviceDirectoriesScreen.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
final class DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<List<DeviceDirectory>> $directories$delegate;
    final /* synthetic */ HelperHub $hub;
    final /* synthetic */ MutableState<Map<String, String>> $statuses$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$2$1(State<? extends List<DeviceDirectory>> state, HelperHub helperHub, MutableState<Map<String, String>> mutableState, Continuation<? super DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$2$1> continuation) {
        super(2, continuation);
        this.$directories$delegate = state;
        this.$hub = helperHub;
        this.$statuses$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$2$1(this.$directories$delegate, this.$hub, this.$statuses$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceDirectoriesScreen.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$2$1$1", f = "DeviceDirectoriesScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends String>>, Object> {
        final /* synthetic */ State<List<DeviceDirectory>> $directories$delegate;
        final /* synthetic */ HelperHub $hub;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(State<? extends List<DeviceDirectory>> state, HelperHub helperHub, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$directories$delegate = state;
            this.$hub = helperHub;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$directories$delegate, this.$hub, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, ? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Map<String, String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Map<String, String>> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String string;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List<DeviceDirectory> listDeviceDirectoriesScreen$lambda$11 = DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$11(this.$directories$delegate);
                HelperHub helperHub = this.$hub;
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listDeviceDirectoriesScreen$lambda$11, 10)), 16));
                for (DeviceDirectory deviceDirectory : listDeviceDirectoriesScreen$lambda$11) {
                    String path = deviceDirectory.getPath();
                    try {
                        string = helperHub.listFiles(deviceDirectory.getPath(), null, 1).getString(NotificationCompat.CATEGORY_STATUS);
                        if (string == null) {
                            string = "";
                        }
                    } catch (Exception unused) {
                        string = "helper_unavailable";
                    }
                    Pair pair = TuplesKt.to(path, string);
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                return linkedHashMap;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<Map<String, String>> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableState<Map<String, String>> mutableState2 = this.$statuses$delegate;
            this.L$0 = mutableState2;
            this.label = 1;
            Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$directories$delegate, this.$hub, null), this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objWithContext;
            mutableState = mutableState2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState = (MutableState) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        mutableState.setValue((Map) obj);
        return Unit.INSTANCE;
    }
}
