package com.wangzan101.mika.core.agent;

import androidx.core.view.MotionEventCompat;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.user.UserScreen;
import com.wangzan101.mika.core.screen.user.UserScreenMessage;
import com.wangzan101.mika.core.screen.user.UserScreenPrompt;
import com.wangzan101.mika.core.screen.user.UserScreenSource;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.voicecall.VoiceCallTone;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* JADX INFO: compiled from: UserScreenTurns.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001'BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0019J\"\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0086@¢\u0006\u0002\u0010\u001eJ\u0016\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0019J\u0018\u0010 \u001a\u0004\u0018\u00010\u000e2\u0006\u0010!\u001a\u00020\u0014H\u0082@¢\u0006\u0002\u0010\u0019J&\u0010\"\u001a\u0004\u0018\u0001H#\"\u0004\b\u0000\u0010#2\u000e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H#0%H\u0082\b¢\u0006\u0002\u0010&R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010\u0012\u001a\"\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0013j\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e`\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/wangzan101/mika/core/agent/UserScreenTurns;", "", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/core/screen/user/UserScreenSource;", "zone", "Ljava/time/ZoneId;", "seesImages", "", "canAskVision", "image", "Lkotlin/Function1;", "", "Lcom/wangzan101/mika/core/model/Part$Image;", "seen", "Lcom/wangzan101/mika/core/screen/user/UserScreen;", "", "<init>", "(Lcom/wangzan101/mika/core/screen/user/UserScreenSource;Ljava/time/ZoneId;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "cache", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "render", "Lcom/wangzan101/mika/core/agent/UserScreenTurns$Rendered;", "raw", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collapse", "", "Lcom/wangzan101/mika/core/agent/Turn;", "turns", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "asText", "load", "id", "read", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Rendered", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserScreenTurns {
    private final HashMap<String, UserScreen> cache;
    private final boolean canAskVision;
    private final Function1<byte[], Part.Image> image;
    private final Function1<UserScreen, Unit> seen;
    private final boolean seesImages;
    private final UserScreenSource source;
    private final ZoneId zone;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.UserScreenTurns$asText$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserScreenTurns.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.UserScreenTurns", f = "UserScreenTurns.kt", i = {0}, l = {LockFreeTaskQueueCore.CLOSED_SHIFT}, m = "asText", n = {"raw"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserScreenTurns.this.asText(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.UserScreenTurns$collapse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserScreenTurns.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.UserScreenTurns", f = "UserScreenTurns.kt", i = {0}, l = {54}, m = "collapse", n = {"turns"}, s = {"L$0"})
    static final class C12551 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12551(Continuation<? super C12551> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserScreenTurns.this.collapse(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.UserScreenTurns$load$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserScreenTurns.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.UserScreenTurns", f = "UserScreenTurns.kt", i = {0, 0}, l = {VoiceCallTone.TONE_MS}, m = "load", n = {"id", "$this$getOrPut$iv"}, s = {"L$0", "L$1"})
    static final class C12561 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12561(Continuation<? super C12561> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserScreenTurns.this.load(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.UserScreenTurns$render$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserScreenTurns.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.UserScreenTurns", f = "UserScreenTurns.kt", i = {0, 0, 1, 1, 1, 1}, l = {MotionEventCompat.AXIS_GENERIC_7, MotionEventCompat.AXIS_GENERIC_12}, m = "render", n = {PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "destination$iv$iv", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "screens", "said", "destination$iv$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3"})
    static final class C12571 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C12571(Continuation<? super C12571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserScreenTurns.this.render(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UserScreenTurns(UserScreenSource userScreenSource, ZoneId zone, boolean z, boolean z2, Function1<? super byte[], Part.Image> image, Function1<? super UserScreen, Unit> seen) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(seen, "seen");
        this.source = userScreenSource;
        this.zone = zone;
        this.seesImages = z;
        this.canAskVision = z2;
        this.image = image;
        this.seen = seen;
        this.cache = new HashMap<>();
    }

    public /* synthetic */ UserScreenTurns(UserScreenSource userScreenSource, ZoneId zoneId, boolean z, boolean z2, Function1 function1, Function1 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(userScreenSource, zoneId, z, z2, function1, (i & 32) != 0 ? new Function1() { // from class: com.wangzan101.mika.core.agent.UserScreenTurns$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserScreenTurns._init_$lambda$0((UserScreen) obj);
            }
        } : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(UserScreen it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: UserScreenTurns.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b0\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR#\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/agent/UserScreenTurns$Rendered;", "", "said", "", "images", "", "Lcom/wangzan101/mika/core/model/Part;", "details", "Lkotlin/Pair;", "words", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getSaid", "()Ljava/lang/String;", "getImages", "()Ljava/util/List;", "getDetails", "getWords", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Rendered {
        private final List<Pair<String, String>> details;
        private final List<Part> images;
        private final String said;
        private final String words;

        /* JADX WARN: Multi-variable type inference failed */
        public Rendered(String said, List<? extends Part> images, List<Pair<String, String>> details, String words) {
            Intrinsics.checkNotNullParameter(said, "said");
            Intrinsics.checkNotNullParameter(images, "images");
            Intrinsics.checkNotNullParameter(details, "details");
            Intrinsics.checkNotNullParameter(words, "words");
            this.said = said;
            this.images = images;
            this.details = details;
            this.words = words;
        }

        public final List<Pair<String, String>> getDetails() {
            return this.details;
        }

        public final List<Part> getImages() {
            return this.images;
        }

        public final String getSaid() {
            return this.said;
        }

        public final String getWords() {
            return this.words;
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x016b  */
    /* JADX WARN: Code duplicated, block: B:56:0x017f  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ac A[PHI: r4 r5 r10 r11 r12
  0x01ac: PHI (r4v13 java.util.Iterator) = (r4v25 java.util.Iterator), (r4v25 java.util.Iterator), (r4v28 java.util.Iterator) binds: [B:55:0x017d, B:57:0x0183, B:67:0x01a1] A[DONT_GENERATE, DONT_INLINE]
  0x01ac: PHI (r5v7 java.util.Collection) = (r5v9 java.util.Collection), (r5v9 java.util.Collection), (r5v12 java.util.Collection) binds: [B:55:0x017d, B:57:0x0183, B:67:0x01a1] A[DONT_GENERATE, DONT_INLINE]
  0x01ac: PHI (r10v11 java.lang.String) = (r10v17 java.lang.String), (r10v17 java.lang.String), (r10v19 java.lang.String) binds: [B:55:0x017d, B:57:0x0183, B:67:0x01a1] A[DONT_GENERATE, DONT_INLINE]
  0x01ac: PHI (r11v15 java.util.List) = (r11v17 java.util.List), (r11v17 java.util.List), (r11v19 java.util.List) binds: [B:55:0x017d, B:57:0x0183, B:67:0x01a1] A[DONT_GENERATE, DONT_INLINE]
  0x01ac: PHI (r12v10 com.wangzan101.mika.core.screen.user.UserScreenMessage$Parsed) = 
  (r12v11 com.wangzan101.mika.core.screen.user.UserScreenMessage$Parsed)
  (r12v11 com.wangzan101.mika.core.screen.user.UserScreenMessage$Parsed)
  (r12v13 com.wangzan101.mika.core.screen.user.UserScreenMessage$Parsed)
 binds: [B:55:0x017d, B:57:0x0183, B:67:0x01a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00b6 -> B:30:0x00b7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x019a -> B:64:0x019d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x01ac -> B:71:0x01af). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object render(java.lang.String r26, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.agent.UserScreenTurns.Rendered> r27) {
        /*
            Method dump skipped, instruction units count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.agent.UserScreenTurns.render(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object collapse(List<Turn> list, Continuation<? super List<Turn>> continuation) {
        C12551 c12551;
        Iterator it;
        List<Turn> list2;
        if (continuation instanceof C12551) {
            c12551 = (C12551) continuation;
            if ((c12551.label & Integer.MIN_VALUE) != 0) {
                c12551.label -= Integer.MIN_VALUE;
            } else {
                c12551 = new C12551(continuation);
            }
        } else {
            c12551 = new C12551(continuation);
        }
        Object obj = c12551.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12551.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<Turn> list3 = list;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                for (Turn turn : list3) {
                    if (!UserScreenMessage.INSTANCE.has(turn.getUserText())) {
                        List<String> steers = turn.getSteers();
                        UserScreenMessage userScreenMessage = UserScreenMessage.INSTANCE;
                        if (!(steers instanceof Collection) || !steers.isEmpty()) {
                            Iterator<T> it2 = steers.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    continue;
                                } else if (userScreenMessage.has((String) it2.next())) {
                                }
                            }
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Turn turn2 : list3) {
                        CollectionsKt.addAll(arrayList, CollectionsKt.plus((Collection) CollectionsKt.listOf(turn2.getUserText()), (Iterable) turn2.getSteers()));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        CollectionsKt.addAll(arrayList2, UserScreenMessage.INSTANCE.parse((String) it3.next()).getScreens());
                    }
                    it = CollectionsKt.distinct(arrayList2).iterator();
                    list2 = list;
                }
            }
            return list;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        it = (Iterator) c12551.L$1;
        List<Turn> list4 = (List) c12551.L$0;
        ResultKt.throwOnFailure(obj);
        list2 = list4;
        while (it.hasNext()) {
            String str = (String) it.next();
            c12551.L$0 = list2;
            c12551.L$1 = it;
            c12551.label = 1;
            if (load(str, c12551) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List<Turn> list5 = list2;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
        for (Turn turn3 : list5) {
            String strCollapse$one = collapse$one(this, turn3.getUserText());
            List<String> steers2 = turn3.getSteers();
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(steers2, 10));
            Iterator<T> it4 = steers2.iterator();
            while (it4.hasNext()) {
                arrayList4.add(collapse$one(this, (String) it4.next()));
            }
            arrayList3.add(turn3.copy((16777213 & 1) != 0 ? turn3.userText : strCollapse$one, (16777213 & 2) != 0 ? turn3.outcome : null, (16777213 & 4) != 0 ? turn3.status : null, (16777213 & 8) != 0 ? turn3.note : null, (16777213 & 16) != 0 ? turn3.runId : null, (16777213 & 32) != 0 ? turn3.memoryNotes : null, (16777213 & 64) != 0 ? turn3.usedMemory : null, (16777213 & 128) != 0 ? turn3.skillNotes : null, (16777213 & 256) != 0 ? turn3.unconfirmed : null, (16777213 & 512) != 0 ? turn3.result : null, (16777213 & 1024) != 0 ? turn3.steers : arrayList4, (16777213 & 2048) != 0 ? turn3.interruptedReplies : null, (16777213 & 4096) != 0 ? turn3.finishedReplies : null, (16777213 & 8192) != 0 ? turn3.groups : null, (16777213 & 16384) != 0 ? turn3.keptPage : null, (16777213 & 32768) != 0 ? turn3.keptPageClosed : null, (16777213 & 65536) != 0 ? turn3.audios : null, (16777213 & 131072) != 0 ? turn3.photos : null, (16777213 & 262144) != 0 ? turn3.atMs : null, (16777213 & 524288) != 0 ? turn3.verified : null, (16777213 & 1048576) != 0 ? turn3.remoteTaskId : null, (16777213 & 2097152) != 0 ? turn3.outcomeSystemType : null, (16777213 & 4194304) != 0 ? turn3.deskTasks : null, (16777213 & 8388608) != 0 ? turn3.callId : null));
        }
        return arrayList3;
    }

    private static final String collapse$one(final UserScreenTurns userScreenTurns, String str) {
        return UserScreenPrompt.INSTANCE.collapse(str, new Function1() { // from class: com.wangzan101.mika.core.agent.UserScreenTurns$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserScreenTurns.collapse$one$lambda$12(this.f$0, (String) obj);
            }
        }, userScreenTurns.zone);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserScreen collapse$one$lambda$12(UserScreenTurns userScreenTurns, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return userScreenTurns.cache.get(it);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object asText(String str, Continuation<? super String> continuation) {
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
        Object objRender = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objRender);
            anonymousClass1.L$0 = str;
            anonymousClass1.label = 1;
            objRender = render(str, anonymousClass1);
            if (objRender == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objRender);
        }
        Rendered rendered = (Rendered) objRender;
        if (rendered == null) {
            return str;
        }
        List listListOf = CollectionsKt.listOf(rendered.getSaid());
        List<Pair<String, String>> details = rendered.getDetails();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(details, 10));
        Iterator<T> it = details.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Pair) it.next()).getSecond());
        }
        return CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList), "\n\n", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object load(String str, Continuation<? super UserScreen> continuation) {
        C12561 c12561;
        HashMap<String, UserScreen> map;
        Map map2;
        if (continuation instanceof C12561) {
            c12561 = (C12561) continuation;
            if ((c12561.label & Integer.MIN_VALUE) != 0) {
                c12561.label -= Integer.MIN_VALUE;
            } else {
                c12561 = new C12561(continuation);
            }
        } else {
            c12561 = new C12561(continuation);
        }
        Object obj = c12561.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12561.label;
        UserScreen userScreen = null;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                map = this.cache;
                Object obj2 = map.get(str);
                if (obj2 != null) {
                    return obj2;
                }
                try {
                    UserScreenSource userScreenSource = this.source;
                    if (userScreenSource != null) {
                        c12561.L$0 = str;
                        c12561.L$1 = map;
                        c12561.label = 1;
                        Object objScreen = userScreenSource.screen(str, c12561);
                        if (objScreen == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj = objScreen;
                        map2 = map;
                    }
                } catch (Exception unused) {
                    map2 = map;
                }
                map.put(str, userScreen);
                return userScreen;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            map2 = (Map) c12561.L$1;
            str = (String) c12561.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception unused2) {
            }
            userScreen = (UserScreen) obj;
            map = map2;
            map.put(str, userScreen);
            return userScreen;
        } catch (CancellationException e) {
            throw e;
        }
    }

    private final <T> T read(Function0<? extends T> block) {
        try {
            return block.invoke();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }
}
