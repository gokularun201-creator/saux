package com.wangzan101.mika.files.ui;

import com.wangzan101.mika.settings.DeviceDirectory;
import com.wangzan101.mika.settings.DeviceDirectoryStore;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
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

/* JADX INFO: compiled from: DeviceFileBrowser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "", "authorized", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.files.ui.DeviceFileBrowserKt$DeviceFileBrowser$1$1", f = "DeviceFileBrowser.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, s = {})
final class DeviceFileBrowserKt$DeviceFileBrowser$1$1 extends SuspendLambda implements Function2<Set<? extends String>, Continuation<? super Map<String, ? extends String>>, Object> {
    final /* synthetic */ DeviceDirectoryStore $directories;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeviceFileBrowserKt$DeviceFileBrowser$1$1(DeviceDirectoryStore deviceDirectoryStore, Continuation<? super DeviceFileBrowserKt$DeviceFileBrowser$1$1> continuation) {
        super(2, continuation);
        this.$directories = deviceDirectoryStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DeviceFileBrowserKt$DeviceFileBrowser$1$1 deviceFileBrowserKt$DeviceFileBrowser$1$1 = new DeviceFileBrowserKt$DeviceFileBrowser$1$1(this.$directories, continuation);
        deviceFileBrowserKt$DeviceFileBrowser$1$1.L$0 = obj;
        return deviceFileBrowserKt$DeviceFileBrowser$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Set<? extends String> set, Continuation<? super Map<String, ? extends String>> continuation) {
        return invoke2((Set<String>) set, (Continuation<? super Map<String, String>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Set<String> set, Continuation<? super Map<String, String>> continuation) {
        return ((DeviceFileBrowserKt$DeviceFileBrowser$1$1) create(set, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.DeviceFileBrowserKt$DeviceFileBrowser$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceFileBrowser.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.files.ui.DeviceFileBrowserKt$DeviceFileBrowser$1$1$1", f = "DeviceFileBrowser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends String>>, Object> {
        final /* synthetic */ Set<String> $authorized;
        final /* synthetic */ DeviceDirectoryStore $directories;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(DeviceDirectoryStore deviceDirectoryStore, Set<String> set, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$directories = deviceDirectoryStore;
            this.$authorized = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$directories, this.$authorized, continuation);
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
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<DeviceDirectory> listDirectories = this.$directories.directories();
            Set<String> set = this.$authorized;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listDirectories) {
                if (set.contains(((DeviceDirectory) obj2).getPath())) {
                    arrayList.add(obj2);
                }
            }
            ArrayList<DeviceDirectory> arrayList2 = arrayList;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList2, 10)), 16));
            for (DeviceDirectory deviceDirectory : arrayList2) {
                Pair pair = TuplesKt.to(deviceDirectory.getPath(), deviceDirectory.getDescription());
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return linkedHashMap;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Set set = (Set) this.L$0;
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$directories, set, null), this);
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
}
