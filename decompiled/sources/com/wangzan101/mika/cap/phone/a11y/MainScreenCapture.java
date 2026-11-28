package com.wangzan101.mika.cap.phone.a11y;

import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.uistate.ScreenPortKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.VisibleTextLine;
import com.wangzan101.mika.core.screen.user.CapturedScreen;
import com.wangzan101.mika.core.screen.user.ScreenLine;
import com.wangzan101.mika.core.screen.user.UserScreen;
import com.wangzan101.mika.core.screen.user.UserScreenText;
import com.wangzan101.mika.media.BitmapImageOps;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: MainScreenCapture.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001(B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rJ$\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000f2\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u0012JL\u0010\u0013\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001aH\u0086@¢\u0006\u0002\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rH\u0002J \u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0007H\u0002J\u001e\u0010\"\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#2\u0006\u0010%\u001a\u00020&H\u0082@¢\u0006\u0002\u0010'R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/MainScreenCapture;", "", "<init>", "()V", "TAG", "", "JPEG_QUALITY", "", "OCR_WAIT_MS", "", "sourcePackages", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;", "shoot", "Lkotlin/Pair;", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility$MainShot;", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenRead;", "(Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "build", "Lcom/wangzan101/mika/cap/phone/a11y/MainScreenCapture$Result;", "shot", "read", "topInset", "bottomInset", "appLabel", "Lkotlin/Function1;", "(Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility$MainShot;Lcom/wangzan101/mika/cap/phone/a11y/ScreenRead;IILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readTree", "snapshotOf", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "r", "width", "height", "recognize", "", "Lcom/wangzan101/mika/core/screen/uistate/VisibleTextLine;", "bmp", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Result", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MainScreenCapture {
    public static final int $stable = 0;
    public static final MainScreenCapture INSTANCE = new MainScreenCapture();
    private static final int JPEG_QUALITY = 88;
    private static final long OCR_WAIT_MS = 4000;
    private static final String TAG = "MikaScreenCapture";

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.MainScreenCapture$recognize$1, reason: invalid class name */
    /* JADX INFO: compiled from: MainScreenCapture.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.MainScreenCapture", f = "MainScreenCapture.kt", i = {}, l = {106}, m = "recognize", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MainScreenCapture.this.recognize(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.MainScreenCapture$shoot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainScreenCapture.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.MainScreenCapture", f = "MainScreenCapture.kt", i = {0}, l = {48}, m = "shoot", n = {NotificationCompat.CATEGORY_SERVICE}, s = {"L$0"})
    static final class C09431 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C09431(Continuation<? super C09431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MainScreenCapture.this.shoot(null, this);
        }
    }

    private MainScreenCapture() {
    }

    /* JADX INFO: compiled from: MainScreenCapture.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/MainScreenCapture$Result;", "", "Captured", "Self", "Unavailable", "Lcom/wangzan101/mika/cap/phone/a11y/MainScreenCapture$Result$Captured;", "Lcom/wangzan101/mika/cap/phone/a11y/MainScreenCapture$Result$Self;", "Lcom/wangzan101/mika/cap/phone/a11y/MainScreenCapture$Result$Unavailable;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Result {

        /* JADX INFO: compiled from: MainScreenCapture.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/MainScreenCapture$Result$Captured;", "Lcom/wangzan101/mika/cap/phone/a11y/MainScreenCapture$Result;", "shot", "Lcom/wangzan101/mika/core/screen/user/CapturedScreen;", "<init>", "(Lcom/wangzan101/mika/core/screen/user/CapturedScreen;)V", "getShot", "()Lcom/wangzan101/mika/core/screen/user/CapturedScreen;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Captured implements Result {
            public static final int $stable = 8;
            private final CapturedScreen shot;

            public Captured(CapturedScreen shot) {
                Intrinsics.checkNotNullParameter(shot, "shot");
                this.shot = shot;
            }

            public final CapturedScreen getShot() {
                return this.shot;
            }
        }

        /* JADX INFO: compiled from: MainScreenCapture.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/MainScreenCapture$Result$Self;", "Lcom/wangzan101/mika/cap/phone/a11y/MainScreenCapture$Result;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Self implements Result {
            public static final int $stable = 0;
            public static final Self INSTANCE = new Self();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Self)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -289292289;
            }

            public String toString() {
                return "Self";
            }

            private Self() {
            }
        }

        /* JADX INFO: compiled from: MainScreenCapture.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/MainScreenCapture$Result$Unavailable;", "Lcom/wangzan101/mika/cap/phone/a11y/MainScreenCapture$Result;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Unavailable implements Result {
            public static final int $stable = 0;
            public static final Unavailable INSTANCE = new Unavailable();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Unavailable)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1139689533;
            }

            public String toString() {
                return "Unavailable";
            }

            private Unavailable() {
            }
        }
    }

    public final Set<String> sourcePackages(ScreenAccessibility service) {
        CharSequence packageName;
        Intrinsics.checkNotNullParameter(service, "service");
        List<AccessibilityWindowInfo> listWindowsOn = service.windowsOn(0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listWindowsOn) {
            if (((AccessibilityWindowInfo) obj).getType() == 1) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return null;
        }
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            AccessibilityNodeInfo root = ((AccessibilityWindowInfo) it.next()).getRoot();
            arrayList4.add((root == null || (packageName = root.getPackageName()) == null) ? null : packageName.toString());
        }
        ArrayList<String> arrayList5 = arrayList4;
        if (!(arrayList5 instanceof Collection) || !arrayList5.isEmpty()) {
            for (String str : arrayList5) {
                if (str == null || StringsKt.isBlank(str)) {
                    return null;
                }
            }
        }
        return CollectionsKt.toSet(CollectionsKt.filterNotNull(arrayList5));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object shoot(ScreenAccessibility screenAccessibility, Continuation<? super Pair<? extends ScreenAccessibility.MainShot, ScreenRead>> continuation) {
        C09431 c09431;
        Object objM9749constructorimpl;
        if (continuation instanceof C09431) {
            c09431 = (C09431) continuation;
            if ((c09431.label & Integer.MIN_VALUE) != 0) {
                c09431.label -= Integer.MIN_VALUE;
            } else {
                c09431 = new C09431(continuation);
            }
        } else {
            c09431 = new C09431(continuation);
        }
        Object objTakeMainScreenshot = c09431.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09431.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objTakeMainScreenshot);
            c09431.L$0 = screenAccessibility;
            c09431.label = 1;
            objTakeMainScreenshot = screenAccessibility.takeMainScreenshot(c09431);
            if (objTakeMainScreenshot == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            screenAccessibility = (ScreenAccessibility) c09431.L$0;
            ResultKt.throwOnFailure(objTakeMainScreenshot);
        }
        ScreenAccessibility.MainShot mainShot = (ScreenAccessibility.MainShot) objTakeMainScreenshot;
        try {
            kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
            MainScreenCapture mainScreenCapture = this;
            objM9749constructorimpl = kotlin.Result.m9749constructorimpl(readTree(screenAccessibility));
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
            objM9749constructorimpl = kotlin.Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (kotlin.Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        return TuplesKt.to(mainShot, (ScreenRead) objM9749constructorimpl);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.MainScreenCapture$build$2, reason: invalid class name */
    /* JADX INFO: compiled from: MainScreenCapture.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/cap/phone/a11y/MainScreenCapture$Result;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.MainScreenCapture$build$2", f = "MainScreenCapture.kt", i = {0, 0, 0, 0, 0, 0}, l = {80}, m = "invokeSuspend", n = {"pkg", "label", "bmp", "jpeg", "snap", MainScreenWatch.KEY_NOW}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result>, Object> {
        final /* synthetic */ Function1<String, String> $appLabel;
        final /* synthetic */ int $bottomInset;
        final /* synthetic */ ScreenRead $read;
        final /* synthetic */ ScreenAccessibility $service;
        final /* synthetic */ ScreenAccessibility.MainShot $shot;
        final /* synthetic */ int $topInset;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(ScreenRead screenRead, ScreenAccessibility screenAccessibility, ScreenAccessibility.MainShot mainShot, Function1<? super String, String> function1, int i, int i2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$read = screenRead;
            this.$service = screenAccessibility;
            this.$shot = mainShot;
            this.$appLabel = function1;
            this.$topInset = i;
            this.$bottomInset = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$read, this.$service, this.$shot, this.$appLabel, this.$topInset, this.$bottomInset, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:65:0x016f A[Catch: all -> 0x002c, TryCatch #0 {all -> 0x002c, blocks: (B:6:0x0023, B:61:0x015f, B:65:0x016f, B:68:0x019c, B:67:0x0190), top: B:77:0x0023 }] */
        /* JADX WARN: Code duplicated, block: B:67:0x0190 A[Catch: all -> 0x002c, TryCatch #0 {all -> 0x002c, blocks: (B:6:0x0023, B:61:0x015f, B:65:0x016f, B:68:0x019c, B:67:0x0190), top: B:77:0x0023 }] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            List<VisibleTextLine> list;
            String strInvoke;
            Bitmap bitmap;
            ScreenSnapshot screenSnapshotSnapshotOf;
            String str;
            String str2;
            long j;
            byte[] bArr;
            Object objRecognize;
            byte[] bArr2;
            long j2;
            String str3;
            Bitmap bitmap2;
            Pair<List<ScreenLine>, Boolean> pairLines;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ScreenRead screenRead = this.$read;
                list = null;
                String topPackage = screenRead != null ? screenRead.getTopPackage() : null;
                if (Intrinsics.areEqual(topPackage, this.$service.getPackageName())) {
                    ScreenAccessibility.MainShot mainShot = this.$shot;
                    ScreenAccessibility.MainShot.Ok ok = mainShot instanceof ScreenAccessibility.MainShot.Ok ? (ScreenAccessibility.MainShot.Ok) mainShot : null;
                    if (ok != null && (bitmap2 = ok.getBitmap()) != null) {
                        bitmap2.recycle();
                    }
                    return Result.Self.INSTANCE;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                strInvoke = topPackage != null ? this.$appLabel.invoke(topPackage) : null;
                ScreenAccessibility.MainShot mainShot2 = this.$shot;
                if (mainShot2 instanceof ScreenAccessibility.MainShot.Failed) {
                    Log.w(MainScreenCapture.TAG, "screenshot failed: " + ((ScreenAccessibility.MainShot.Failed) mainShot2).getCode());
                    return Result.Unavailable.INSTANCE;
                }
                if (Intrinsics.areEqual(mainShot2, ScreenAccessibility.MainShot.Secure.INSTANCE)) {
                    return new Result.Captured(new CapturedScreen(null, new UserScreen("", jCurrentTimeMillis, topPackage, strInvoke, true, null, false, 96, null), null, 4, null));
                }
                if (!(mainShot2 instanceof ScreenAccessibility.MainShot.Ok)) {
                    throw new NoWhenBranchMatchedException();
                }
                Bitmap bitmap3 = ((ScreenAccessibility.MainShot.Ok) this.$shot).getBitmap();
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap3.compress(Bitmap.CompressFormat.JPEG, MainScreenCapture.JPEG_QUALITY, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    ScreenRead screenRead2 = this.$read;
                    if (screenRead2 == null || screenRead2.getAnyAppWindow()) {
                        BitmapImageOps bitmapImageOps = BitmapImageOps.INSTANCE;
                        Intrinsics.checkNotNull(byteArray);
                        if (bitmapImageOps.isMostlyBlack(byteArray)) {
                            Result.Captured captured = new Result.Captured(new CapturedScreen(null, new UserScreen("", jCurrentTimeMillis, topPackage, strInvoke, true, null, false, 96, null), null, 4, null));
                            bitmap3.recycle();
                            return captured;
                        }
                    }
                    ScreenRead screenRead3 = this.$read;
                    screenSnapshotSnapshotOf = screenRead3 != null ? MainScreenCapture.INSTANCE.snapshotOf(screenRead3, bitmap3.getWidth(), bitmap3.getHeight()) : null;
                    if (screenSnapshotSnapshotOf == null || !UserScreenText.INSTANCE.needsOcr(screenSnapshotSnapshotOf)) {
                        str = topPackage;
                        str2 = strInvoke;
                        j = jCurrentTimeMillis;
                        bArr = byteArray;
                        bitmap = bitmap3;
                    } else {
                        this.L$0 = topPackage;
                        this.L$1 = strInvoke;
                        this.L$2 = bitmap3;
                        this.L$3 = byteArray;
                        this.L$4 = screenSnapshotSnapshotOf;
                        this.J$0 = jCurrentTimeMillis;
                        this.label = 1;
                        objRecognize = MainScreenCapture.INSTANCE.recognize(bitmap3, this);
                        if (objRecognize == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        bArr2 = byteArray;
                        bitmap = bitmap3;
                        j2 = jCurrentTimeMillis;
                        str3 = topPackage;
                    }
                    if (screenSnapshotSnapshotOf != null) {
                        pairLines = UserScreenText.INSTANCE.lines(screenSnapshotSnapshotOf, list, ScreenPortKt.normalize(this.$topInset, bitmap.getHeight()), ScreenPortKt.normalize(bitmap.getHeight() - this.$bottomInset, bitmap.getHeight()));
                        if (pairLines == null) {
                            pairLines = TuplesKt.to(CollectionsKt.emptyList(), Boxing.boxBoolean(false));
                        }
                    } else {
                        pairLines = TuplesKt.to(CollectionsKt.emptyList(), Boxing.boxBoolean(false));
                    }
                    Result.Captured captured2 = new Result.Captured(new CapturedScreen(bArr, new UserScreen("", j, str, str2, false, pairLines.component1(), pairLines.component2().booleanValue(), 16, null), null, 4, null));
                    bitmap.recycle();
                    return captured2;
                } catch (Throwable th) {
                    th = th;
                    bitmap = bitmap3;
                    bitmap.recycle();
                    throw th;
                }
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = this.J$0;
            ScreenSnapshot screenSnapshot = (ScreenSnapshot) this.L$4;
            bArr2 = (byte[]) this.L$3;
            bitmap = (Bitmap) this.L$2;
            String str4 = (String) this.L$1;
            str3 = (String) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                strInvoke = str4;
                screenSnapshotSnapshotOf = screenSnapshot;
                objRecognize = obj;
            } catch (Throwable th2) {
                th = th2;
                bitmap.recycle();
                throw th;
            }
            str = str3;
            str2 = strInvoke;
            j = j2;
            bArr = bArr2;
            list = (List) objRecognize;
            if (screenSnapshotSnapshotOf != null) {
                pairLines = UserScreenText.INSTANCE.lines(screenSnapshotSnapshotOf, list, ScreenPortKt.normalize(this.$topInset, bitmap.getHeight()), ScreenPortKt.normalize(bitmap.getHeight() - this.$bottomInset, bitmap.getHeight()));
                if (pairLines == null) {
                    pairLines = TuplesKt.to(CollectionsKt.emptyList(), Boxing.boxBoolean(false));
                }
            } else {
                pairLines = TuplesKt.to(CollectionsKt.emptyList(), Boxing.boxBoolean(false));
            }
            Result.Captured captured3 = new Result.Captured(new CapturedScreen(bArr, new UserScreen("", j, str, str2, false, pairLines.component1(), pairLines.component2().booleanValue(), 16, null), null, 4, null));
            bitmap.recycle();
            return captured3;
        }
    }

    public final Object build(ScreenAccessibility screenAccessibility, ScreenAccessibility.MainShot mainShot, ScreenRead screenRead, int i, int i2, Function1<? super String, String> function1, Continuation<? super Result> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass2(screenRead, screenAccessibility, mainShot, function1, i, i2, null), continuation);
    }

    private final ScreenRead readTree(ScreenAccessibility service) {
        Object objM9749constructorimpl;
        List<AccessibilityWindowInfo> listWindowsOn = service.windowsOn(0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listWindowsOn) {
            if (((AccessibilityWindowInfo) obj).getType() == 1) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        DisplayMetrics displayMetrics = service.getResources().getDisplayMetrics();
        try {
            kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
            MainScreenCapture mainScreenCapture = this;
            objM9749constructorimpl = kotlin.Result.m9749constructorimpl(service.overlays().area());
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
            objM9749constructorimpl = kotlin.Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (kotlin.Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        OverlayArea overlayArea = (OverlayArea) objM9749constructorimpl;
        return ScreenReader.INSTANCE.read(arrayList2, overlayArea != null ? overlayArea.getWidth() : displayMetrics.widthPixels, overlayArea != null ? overlayArea.getHeight() : displayMetrics.heightPixels);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ScreenSnapshot snapshotOf(ScreenRead r, int width, int height) {
        String topPackage = r.getTopPackage();
        List<NodeEntry> entries = r.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        Iterator<T> it = entries.iterator();
        while (it.hasNext()) {
            arrayList.add(((NodeEntry) it.next()).getElement());
        }
        return new ScreenSnapshot("user-screen", topPackage, arrayList, width, height, false, false, r.getAnyAppWindow(), null, null, r.getWindows(), null, null, 7008, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.MainScreenCapture$recognize$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainScreenCapture.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/screen/uistate/VisibleTextLine;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.MainScreenCapture$recognize$2", f = "MainScreenCapture.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
    static final class C09422 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends VisibleTextLine>>, Object> {
        final /* synthetic */ Bitmap $bmp;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09422(Bitmap bitmap, Continuation<? super C09422> continuation) {
            super(2, continuation);
            this.$bmp = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09422(this.$bmp, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends VisibleTextLine>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<VisibleTextLine>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<VisibleTextLine>> continuation) {
            return ((C09422) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PhoneOcr phoneOcr = PhoneOcr.INSTANCE;
                Bitmap bitmapCopy = this.$bmp.copy(Bitmap.Config.ARGB_8888, false);
                Intrinsics.checkNotNullExpressionValue(bitmapCopy, "copy(...)");
                this.label = 1;
                obj = phoneOcr.read(bitmapCopy, this);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object recognize(Bitmap bitmap, Continuation<? super List<VisibleTextLine>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objWithTimeoutOrNull = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
                C09422 c09422 = new C09422(bitmap, null);
                anonymousClass1.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(4000L, c09422, anonymousClass1);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
            }
            return (List) objWithTimeoutOrNull;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Log.w(TAG, "text recognition failed", e2);
            return null;
        }
    }
}
