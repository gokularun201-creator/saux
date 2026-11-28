package com.wangzan101.mika.files.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.core.cap.devicefiles.DeviceFilePage;
import com.wangzan101.mika.core.cap.devicefiles.DeviceFilesPort;
import com.wangzan101.mika.core.cap.web.ReadScriptKt;
import com.wangzan101.mika.core.workspace.DeviceFileEntry;
import com.wangzan101.mika.core.workspace.DeviceFileSearchQuery;
import com.wangzan101.mika.core.workspace.DeviceFileSearchResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DeviceFileBrowser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.files.ui.DeviceFileBrowserKt$DeviceFileBrowserScreen$3$1", f = "DeviceFileBrowser.kt", i = {2}, l = {265, 282, 285}, m = "invokeSuspend", n = {"page"}, s = {"L$0"})
final class DeviceFileBrowserKt$DeviceFileBrowserScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $activeQuery$delegate;
    final /* synthetic */ MutableState<Boolean> $append$delegate;
    final /* synthetic */ MutableState<String> $cursor$delegate;
    final /* synthetic */ MutableState<List<DeviceFileEntry>> $entries$delegate;
    final /* synthetic */ MutableState<Boolean> $error$delegate;
    final /* synthetic */ DeviceFilesPort $files;
    final /* synthetic */ Function2<Set<String>, Continuation<? super Map<String, String>>, Object> $loadRootDescriptions;
    final /* synthetic */ MutableState<Boolean> $loading$delegate;
    final /* synthetic */ String $path;
    final /* synthetic */ MutableState<Map<String, String>> $rootDescriptions$delegate;
    final /* synthetic */ MutableState<Boolean> $truncated$delegate;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    DeviceFileBrowserKt$DeviceFileBrowserScreen$3$1(String str, DeviceFilesPort deviceFilesPort, Function2<? super Set<String>, ? super Continuation<? super Map<String, String>>, ? extends Object> function2, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<List<DeviceFileEntry>> mutableState4, MutableState<String> mutableState5, MutableState<Boolean> mutableState6, MutableState<Boolean> mutableState7, MutableState<Map<String, String>> mutableState8, Continuation<? super DeviceFileBrowserKt$DeviceFileBrowserScreen$3$1> continuation) {
        super(2, continuation);
        this.$path = str;
        this.$files = deviceFilesPort;
        this.$loadRootDescriptions = function2;
        this.$loading$delegate = mutableState;
        this.$error$delegate = mutableState2;
        this.$activeQuery$delegate = mutableState3;
        this.$entries$delegate = mutableState4;
        this.$cursor$delegate = mutableState5;
        this.$truncated$delegate = mutableState6;
        this.$append$delegate = mutableState7;
        this.$rootDescriptions$delegate = mutableState8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeviceFileBrowserKt$DeviceFileBrowserScreen$3$1(this.$path, this.$files, this.$loadRootDescriptions, this.$loading$delegate, this.$error$delegate, this.$activeQuery$delegate, this.$entries$delegate, this.$cursor$delegate, this.$truncated$delegate, this.$append$delegate, this.$rootDescriptions$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DeviceFileBrowserKt$DeviceFileBrowserScreen$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b6 A[Catch: CancellationException -> 0x0039, Exception -> 0x0133, TryCatch #2 {CancellationException -> 0x0039, Exception -> 0x0133, blocks: (B:8:0x001d, B:42:0x00fb, B:43:0x0100, B:45:0x010a, B:47:0x0121, B:46:0x011d, B:12:0x002c, B:32:0x00b0, B:34:0x00b6, B:35:0x00cd, B:37:0x00d3, B:38:0x00e1, B:13:0x0033, B:25:0x0075, B:18:0x0049, B:20:0x0051, B:22:0x0055, B:26:0x0090, B:28:0x009c, B:29:0x00a2), top: B:53:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d3 A[Catch: CancellationException -> 0x0039, Exception -> 0x0133, LOOP:0: B:35:0x00cd->B:37:0x00d3, LOOP_END, TryCatch #2 {CancellationException -> 0x0039, Exception -> 0x0133, blocks: (B:8:0x001d, B:42:0x00fb, B:43:0x0100, B:45:0x010a, B:47:0x0121, B:46:0x011d, B:12:0x002c, B:32:0x00b0, B:34:0x00b6, B:35:0x00cd, B:37:0x00d3, B:38:0x00e1, B:13:0x0033, B:25:0x0075, B:18:0x0049, B:20:0x0051, B:22:0x0055, B:26:0x0090, B:28:0x009c, B:29:0x00a2), top: B:53:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:45:0x010a A[Catch: CancellationException -> 0x0039, Exception -> 0x0133, TryCatch #2 {CancellationException -> 0x0039, Exception -> 0x0133, blocks: (B:8:0x001d, B:42:0x00fb, B:43:0x0100, B:45:0x010a, B:47:0x0121, B:46:0x011d, B:12:0x002c, B:32:0x00b0, B:34:0x00b6, B:35:0x00cd, B:37:0x00d3, B:38:0x00e1, B:13:0x0033, B:25:0x0075, B:18:0x0049, B:20:0x0051, B:22:0x0055, B:26:0x0090, B:28:0x009c, B:29:0x00a2), top: B:53:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:46:0x011d A[Catch: CancellationException -> 0x0039, Exception -> 0x0133, TryCatch #2 {CancellationException -> 0x0039, Exception -> 0x0133, blocks: (B:8:0x001d, B:42:0x00fb, B:43:0x0100, B:45:0x010a, B:47:0x0121, B:46:0x011d, B:12:0x002c, B:32:0x00b0, B:34:0x00b6, B:35:0x00cd, B:37:0x00d3, B:38:0x00e1, B:13:0x0033, B:25:0x0075, B:18:0x0049, B:20:0x0051, B:22:0x0055, B:26:0x0090, B:28:0x009c, B:29:0x00a2), top: B:53:0x000d }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object list;
        Object objSearch;
        DeviceFilePage deviceFilePage;
        ArrayList arrayList;
        Iterator<T> it;
        MutableState<Map<String, String>> mutableState;
        Object objInvoke;
        MutableState<Map<String, String>> mutableState2;
        List<DeviceFileEntry> entries;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$34(this.$loading$delegate, true);
                DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$40(this.$error$delegate, false);
                String strDeviceFileBrowserScreen$lambda$57 = DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$57(this.$activeQuery$delegate);
                if (strDeviceFileBrowserScreen$lambda$57 != null && this.$path != null) {
                    this.label = 1;
                    objSearch = this.$files.search(new DeviceFileSearchQuery(this.$path, strDeviceFileBrowserScreen$lambda$57, null, null, null, 5, ReadScriptKt.READ_SLEEP_MAX_MS, ReadScriptKt.READ_SLEEP_MAX_MS, true), this);
                    if (objSearch == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    DeviceFileSearchResult deviceFileSearchResult = (DeviceFileSearchResult) objSearch;
                    this.$entries$delegate.setValue(deviceFileSearchResult.getEntries());
                    this.$cursor$delegate.setValue(null);
                    DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$61(this.$truncated$delegate, deviceFileSearchResult.getTruncated());
                } else {
                    DeviceFilesPort deviceFilesPort = this.$files;
                    String str = this.$path;
                    String strDeviceFileBrowserScreen$lambda$30 = DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$45(this.$append$delegate) ? DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$30(this.$cursor$delegate) : null;
                    this.label = 2;
                    list = deviceFilesPort.list(str, strDeviceFileBrowserScreen$lambda$30, 128, this);
                    if (list == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    deviceFilePage = (DeviceFilePage) list;
                    if (this.$path == null) {
                        List<DeviceFileEntry> entries2 = deviceFilePage.getEntries();
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries2, 10));
                        it = entries2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((DeviceFileEntry) it.next()).getPath());
                        }
                        Set<String> set = CollectionsKt.toSet(arrayList);
                        mutableState = this.$rootDescriptions$delegate;
                        Function2<Set<String>, Continuation<? super Map<String, String>>, Object> function2 = this.$loadRootDescriptions;
                        this.L$0 = deviceFilePage;
                        this.L$1 = mutableState;
                        this.label = 3;
                        objInvoke = function2.invoke(set, this);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutableState2 = mutableState;
                        mutableState2.setValue((Map) objInvoke);
                    }
                    MutableState<List<DeviceFileEntry>> mutableState3 = this.$entries$delegate;
                    if (DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$45(this.$append$delegate)) {
                        entries = CollectionsKt.plus((Collection) DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$27(this.$entries$delegate), (Iterable) deviceFilePage.getEntries());
                    } else {
                        entries = deviceFilePage.getEntries();
                    }
                    mutableState3.setValue(entries);
                    this.$cursor$delegate.setValue(deviceFilePage.getNextCursor());
                    DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$61(this.$truncated$delegate, false);
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objSearch = obj;
                DeviceFileSearchResult deviceFileSearchResult2 = (DeviceFileSearchResult) objSearch;
                this.$entries$delegate.setValue(deviceFileSearchResult2.getEntries());
                this.$cursor$delegate.setValue(null);
                DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$61(this.$truncated$delegate, deviceFileSearchResult2.getTruncated());
            } else {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    list = obj;
                    deviceFilePage = (DeviceFilePage) list;
                    if (this.$path == null) {
                        List<DeviceFileEntry> entries3 = deviceFilePage.getEntries();
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries3, 10));
                        it = entries3.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((DeviceFileEntry) it.next()).getPath());
                        }
                        Set<String> set2 = CollectionsKt.toSet(arrayList);
                        mutableState = this.$rootDescriptions$delegate;
                        Function2<Set<String>, Continuation<? super Map<String, String>>, Object> function3 = this.$loadRootDescriptions;
                        this.L$0 = deviceFilePage;
                        this.L$1 = mutableState;
                        this.label = 3;
                        objInvoke = function3.invoke(set2, this);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutableState2 = mutableState;
                    }
                    MutableState<List<DeviceFileEntry>> mutableState4 = this.$entries$delegate;
                    if (DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$45(this.$append$delegate)) {
                        entries = CollectionsKt.plus((Collection) DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$27(this.$entries$delegate), (Iterable) deviceFilePage.getEntries());
                    } else {
                        entries = deviceFilePage.getEntries();
                    }
                    mutableState4.setValue(entries);
                    this.$cursor$delegate.setValue(deviceFilePage.getNextCursor());
                    DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$61(this.$truncated$delegate, false);
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutableState2 = (MutableState) this.L$1;
                    deviceFilePage = (DeviceFilePage) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objInvoke = obj;
                }
                mutableState2.setValue((Map) objInvoke);
                MutableState<List<DeviceFileEntry>> mutableState5 = this.$entries$delegate;
                if (DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$45(this.$append$delegate)) {
                    entries = CollectionsKt.plus((Collection) DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$27(this.$entries$delegate), (Iterable) deviceFilePage.getEntries());
                } else {
                    entries = deviceFilePage.getEntries();
                }
                mutableState5.setValue(entries);
                this.$cursor$delegate.setValue(deviceFilePage.getNextCursor());
                DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$61(this.$truncated$delegate, false);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$40(this.$error$delegate, true);
        }
        DeviceFileBrowserKt.DeviceFileBrowserScreen$lambda$34(this.$loading$delegate, false);
        return Unit.INSTANCE;
    }
}
