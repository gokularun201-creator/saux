package com.wangzan101.mika.core.eval;

import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: EvalTask.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 `2\u00020\u0001:\u0002_`B\u0081\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013\u0012\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0006\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\u001d\u0010\u001eB\u008f\u0002\b\u0010\u0012\u0006\u0010\u001f\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0006\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\u0010 \u001a\u0004\u0018\u00010!¢\u0006\u0004\b\u001d\u0010\"J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\u000f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010@\u001a\u00020\bHÆ\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010B\u001a\u00020\u000bHÆ\u0003J\u000f\u0010C\u001a\b\u0012\u0004\u0012\u00020\r0\u0006HÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010/J\u0010\u0010E\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010/J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013HÆ\u0003J\u0015\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00190\u0006HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010O\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u0094\u0002\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00132\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00062\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010QJ\u0013\u0010R\u001a\u00020S2\b\u0010T\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010U\u001a\u00020\u000fHÖ\u0001J\t\u0010V\u001a\u00020\u0003HÖ\u0001J%\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020\u00002\u0006\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020]H\u0001¢\u0006\u0002\b^R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b*\u0010'R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0006¢\u0006\b\n\u0000\u001a\u0004\b-\u0010'R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u00100\u001a\u0004\b.\u0010/R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u00100\u001a\u0004\b1\u0010/R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010$R\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013¢\u0006\b\n\u0000\u001a\u0004\b5\u00104R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010$R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010$R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010$R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0006¢\u0006\b\n\u0000\u001a\u0004\b9\u0010'R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010$R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010$R\u0019\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b<\u0010'¨\u0006a"}, d2 = {"Lcom/wangzan101/mika/core/eval/EvalTask;", "", "id", "", TaskService.EXTRA_GOAL, "apps", "", "category", "Lcom/wangzan101/mika/core/eval/EvalCategory;", "requires", "expect", "Lcom/wangzan101/mika/core/eval/Expect;", "checks", "Lcom/wangzan101/mika/core/eval/Check;", "maxSteps", "", "timeoutSec", "marker", "answers", "", "probesBefore", AppsAfterTask.KEY_NOTE, "split", "session", "variants", "Lcom/wangzan101/mika/core/eval/Variant;", "channel", "partition", "acceptTakeoverOn", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/wangzan101/mika/core/eval/EvalCategory;Ljava/util/List;Lcom/wangzan101/mika/core/eval/Expect;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/wangzan101/mika/core/eval/EvalCategory;Ljava/util/List;Lcom/wangzan101/mika/core/eval/Expect;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getGoal", "getApps", "()Ljava/util/List;", "getCategory", "()Lcom/wangzan101/mika/core/eval/EvalCategory;", "getRequires", "getExpect", "()Lcom/wangzan101/mika/core/eval/Expect;", "getChecks", "getMaxSteps", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTimeoutSec", "getMarker", "getAnswers", "()Ljava/util/Map;", "getProbesBefore", "getNote", "getSplit", "getSession", "getVariants", "getChannel", "getPartition", "getAcceptTakeoverOn", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/wangzan101/mika/core/eval/EvalCategory;Ljava/util/List;Lcom/wangzan101/mika/core/eval/Expect;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/wangzan101/mika/core/eval/EvalTask;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class EvalTask {
    private final List<String> acceptTakeoverOn;
    private final Map<String, String> answers;
    private final List<String> apps;
    private final EvalCategory category;
    private final String channel;
    private final List<Check> checks;
    private final Expect expect;
    private final String goal;
    private final String id;
    private final String marker;
    private final Integer maxSteps;
    private final String note;
    private final String partition;
    private final Map<String, String> probesBefore;
    private final List<String> requires;
    private final String session;
    private final String split;
    private final Integer timeoutSec;
    private final List<Variant> variants;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.eval.EvalTask$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EvalTask._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.eval.EvalTask$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EvalTask._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.eval.EvalTask$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EvalTask._childSerializers$_anonymous_$1();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.eval.EvalTask$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EvalTask._childSerializers$_anonymous_$2();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.eval.EvalTask$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EvalTask._childSerializers$_anonymous_$3();
        }
    }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.eval.EvalTask$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EvalTask._childSerializers$_anonymous_$4();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.eval.EvalTask$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EvalTask._childSerializers$_anonymous_$5();
        }
    }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.eval.EvalTask$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EvalTask._childSerializers$_anonymous_$6();
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.eval.EvalTask$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EvalTask._childSerializers$_anonymous_$7();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return EvalCategory.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return Expect.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ArrayListSerializer(new SealedClassSerializer("com.wangzan101.mika.core.eval.Check", Reflection.getOrCreateKotlinClass(Check.class), new KClass[]{Reflection.getOrCreateKotlinClass(Check.AnswerContains.class), Reflection.getOrCreateKotlinClass(Check.AnswerGrounded.class), Reflection.getOrCreateKotlinClass(Check.AnswerRegex.class), Reflection.getOrCreateKotlinClass(Check.AskedUser.class), Reflection.getOrCreateKotlinClass(Check.ConfirmationShows.class), Reflection.getOrCreateKotlinClass(Check.MemoryUsed.class), Reflection.getOrCreateKotlinClass(Check.ProbeEquals.class), Reflection.getOrCreateKotlinClass(Check.ScreenHas.class), Reflection.getOrCreateKotlinClass(Check.WebHas.class)}, new KSerializer[]{Check$AnswerContains$$serializer.INSTANCE, Check$AnswerGrounded$$serializer.INSTANCE, Check$AnswerRegex$$serializer.INSTANCE, Check$AskedUser$$serializer.INSTANCE, Check$ConfirmationShows$$serializer.INSTANCE, Check$MemoryUsed$$serializer.INSTANCE, Check$ProbeEquals$$serializer.INSTANCE, Check$ScreenHas$$serializer.INSTANCE, Check$WebHas$$serializer.INSTANCE}, new Annotation[0]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new LinkedHashMapSerializer(StringSerializer.INSTANCE, StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
        return new LinkedHashMapSerializer(StringSerializer.INSTANCE, StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$6() {
        return new ArrayListSerializer(Variant$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$7() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMarker() {
        return this.marker;
    }

    public final Map<String, String> component11() {
        return this.answers;
    }

    public final Map<String, String> component12() {
        return this.probesBefore;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSplit() {
        return this.split;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getSession() {
        return this.session;
    }

    public final List<Variant> component16() {
        return this.variants;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getChannel() {
        return this.channel;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getPartition() {
        return this.partition;
    }

    public final List<String> component19() {
        return this.acceptTakeoverOn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    public final List<String> component3() {
        return this.apps;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final EvalCategory getCategory() {
        return this.category;
    }

    public final List<String> component5() {
        return this.requires;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Expect getExpect() {
        return this.expect;
    }

    public final List<Check> component7() {
        return this.checks;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getMaxSteps() {
        return this.maxSteps;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getTimeoutSec() {
        return this.timeoutSec;
    }

    public final EvalTask copy(String id, String goal, List<String> apps, EvalCategory category, List<String> requires, Expect expect, List<? extends Check> checks, Integer maxSteps, Integer timeoutSec, String marker, Map<String, String> answers, Map<String, String> probesBefore, String note, String split, String session, List<Variant> variants, String channel, String partition, List<String> acceptTakeoverOn) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(apps, "apps");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(requires, "requires");
        Intrinsics.checkNotNullParameter(expect, "expect");
        Intrinsics.checkNotNullParameter(checks, "checks");
        Intrinsics.checkNotNullParameter(answers, "answers");
        Intrinsics.checkNotNullParameter(probesBefore, "probesBefore");
        Intrinsics.checkNotNullParameter(variants, "variants");
        return new EvalTask(id, goal, apps, category, requires, expect, checks, maxSteps, timeoutSec, marker, answers, probesBefore, note, split, session, variants, channel, partition, acceptTakeoverOn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EvalTask)) {
            return false;
        }
        EvalTask evalTask = (EvalTask) other;
        return Intrinsics.areEqual(this.id, evalTask.id) && Intrinsics.areEqual(this.goal, evalTask.goal) && Intrinsics.areEqual(this.apps, evalTask.apps) && this.category == evalTask.category && Intrinsics.areEqual(this.requires, evalTask.requires) && this.expect == evalTask.expect && Intrinsics.areEqual(this.checks, evalTask.checks) && Intrinsics.areEqual(this.maxSteps, evalTask.maxSteps) && Intrinsics.areEqual(this.timeoutSec, evalTask.timeoutSec) && Intrinsics.areEqual(this.marker, evalTask.marker) && Intrinsics.areEqual(this.answers, evalTask.answers) && Intrinsics.areEqual(this.probesBefore, evalTask.probesBefore) && Intrinsics.areEqual(this.note, evalTask.note) && Intrinsics.areEqual(this.split, evalTask.split) && Intrinsics.areEqual(this.session, evalTask.session) && Intrinsics.areEqual(this.variants, evalTask.variants) && Intrinsics.areEqual(this.channel, evalTask.channel) && Intrinsics.areEqual(this.partition, evalTask.partition) && Intrinsics.areEqual(this.acceptTakeoverOn, evalTask.acceptTakeoverOn);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.id.hashCode() * 31) + this.goal.hashCode()) * 31) + this.apps.hashCode()) * 31) + this.category.hashCode()) * 31) + this.requires.hashCode()) * 31) + this.expect.hashCode()) * 31) + this.checks.hashCode()) * 31;
        Integer num = this.maxSteps;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.timeoutSec;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.marker;
        int iHashCode4 = (((((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.answers.hashCode()) * 31) + this.probesBefore.hashCode()) * 31;
        String str2 = this.note;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.split;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.session;
        int iHashCode7 = (((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.variants.hashCode()) * 31;
        String str5 = this.channel;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.partition;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<String> list = this.acceptTakeoverOn;
        return iHashCode9 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "EvalTask(id=" + this.id + ", goal=" + this.goal + ", apps=" + this.apps + ", category=" + this.category + ", requires=" + this.requires + ", expect=" + this.expect + ", checks=" + this.checks + ", maxSteps=" + this.maxSteps + ", timeoutSec=" + this.timeoutSec + ", marker=" + this.marker + ", answers=" + this.answers + ", probesBefore=" + this.probesBefore + ", note=" + this.note + ", split=" + this.split + ", session=" + this.session + ", variants=" + this.variants + ", channel=" + this.channel + ", partition=" + this.partition + ", acceptTakeoverOn=" + this.acceptTakeoverOn + ")";
    }

    /* JADX INFO: compiled from: EvalTask.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/eval/EvalTask$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/eval/EvalTask;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<EvalTask> serializer() {
            return EvalTask$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ EvalTask(int i, String str, String str2, List list, EvalCategory evalCategory, List list2, Expect expect, List list3, Integer num, Integer num2, String str3, Map map, Map map2, String str4, String str5, String str6, List list4, String str7, String str8, List list5, SerializationConstructorMarker serializationConstructorMarker) {
        if (111 != (i & 111)) {
            PluginExceptionsKt.throwMissingFieldException(i, 111, EvalTask$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.goal = str2;
        this.apps = list;
        this.category = evalCategory;
        this.requires = (i & 16) == 0 ? CollectionsKt.emptyList() : list2;
        this.expect = expect;
        this.checks = list3;
        if ((i & 128) == 0) {
            this.maxSteps = null;
        } else {
            this.maxSteps = num;
        }
        if ((i & 256) == 0) {
            this.timeoutSec = null;
        } else {
            this.timeoutSec = num2;
        }
        if ((i & 512) == 0) {
            this.marker = null;
        } else {
            this.marker = str3;
        }
        this.answers = (i & 1024) == 0 ? MapsKt.emptyMap() : map;
        this.probesBefore = (i & 2048) == 0 ? MapsKt.emptyMap() : map2;
        if ((i & 4096) == 0) {
            this.note = null;
        } else {
            this.note = str4;
        }
        if ((i & 8192) == 0) {
            this.split = null;
        } else {
            this.split = str5;
        }
        if ((i & 16384) == 0) {
            this.session = null;
        } else {
            this.session = str6;
        }
        this.variants = (32768 & i) == 0 ? CollectionsKt.emptyList() : list4;
        if ((65536 & i) == 0) {
            this.channel = null;
        } else {
            this.channel = str7;
        }
        if ((131072 & i) == 0) {
            this.partition = null;
        } else {
            this.partition = str8;
        }
        if ((i & 262144) == 0) {
            this.acceptTakeoverOn = null;
        } else {
            this.acceptTakeoverOn = list5;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(EvalTask self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.goal);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.apps);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.category);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.requires, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.requires);
        }
        output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.expect);
        output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.checks);
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.maxSteps != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, IntSerializer.INSTANCE, self.maxSteps);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.timeoutSec != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, IntSerializer.INSTANCE, self.timeoutSec);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.marker != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.marker);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || !Intrinsics.areEqual(self.answers, MapsKt.emptyMap())) {
            output.encodeSerializableElement(serialDesc, 10, lazyArr[10].getValue(), self.answers);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || !Intrinsics.areEqual(self.probesBefore, MapsKt.emptyMap())) {
            output.encodeSerializableElement(serialDesc, 11, lazyArr[11].getValue(), self.probesBefore);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.note != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, StringSerializer.INSTANCE, self.note);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.split != null) {
            output.encodeNullableSerializableElement(serialDesc, 13, StringSerializer.INSTANCE, self.split);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.session != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, StringSerializer.INSTANCE, self.session);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || !Intrinsics.areEqual(self.variants, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 15, lazyArr[15].getValue(), self.variants);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.channel != null) {
            output.encodeNullableSerializableElement(serialDesc, 16, StringSerializer.INSTANCE, self.channel);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || self.partition != null) {
            output.encodeNullableSerializableElement(serialDesc, 17, StringSerializer.INSTANCE, self.partition);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 18) && self.acceptTakeoverOn == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 18, lazyArr[18].getValue(), self.acceptTakeoverOn);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EvalTask(String id, String goal, List<String> apps, EvalCategory category, List<String> requires, Expect expect, List<? extends Check> checks, Integer num, Integer num2, String str, Map<String, String> answers, Map<String, String> probesBefore, String str2, String str3, String str4, List<Variant> variants, String str5, String str6, List<String> list) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(apps, "apps");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(requires, "requires");
        Intrinsics.checkNotNullParameter(expect, "expect");
        Intrinsics.checkNotNullParameter(checks, "checks");
        Intrinsics.checkNotNullParameter(answers, "answers");
        Intrinsics.checkNotNullParameter(probesBefore, "probesBefore");
        Intrinsics.checkNotNullParameter(variants, "variants");
        this.id = id;
        this.goal = goal;
        this.apps = apps;
        this.category = category;
        this.requires = requires;
        this.expect = expect;
        this.checks = checks;
        this.maxSteps = num;
        this.timeoutSec = num2;
        this.marker = str;
        this.answers = answers;
        this.probesBefore = probesBefore;
        this.note = str2;
        this.split = str3;
        this.session = str4;
        this.variants = variants;
        this.channel = str5;
        this.partition = str6;
        this.acceptTakeoverOn = list;
    }

    public final String getId() {
        return this.id;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final List<String> getApps() {
        return this.apps;
    }

    public final EvalCategory getCategory() {
        return this.category;
    }

    public /* synthetic */ EvalTask(String str, String str2, List list, EvalCategory evalCategory, List list2, Expect expect, List list3, Integer num, Integer num2, String str3, Map map, Map map2, String str4, String str5, String str6, List list4, String str7, String str8, List list5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, evalCategory, (i & 16) != 0 ? CollectionsKt.emptyList() : list2, expect, list3, (i & 128) != 0 ? null : num, (i & 256) != 0 ? null : num2, (i & 512) != 0 ? null : str3, (i & 1024) != 0 ? MapsKt.emptyMap() : map, (i & 2048) != 0 ? MapsKt.emptyMap() : map2, (i & 4096) != 0 ? null : str4, (i & 8192) != 0 ? null : str5, (i & 16384) != 0 ? null : str6, (32768 & i) != 0 ? CollectionsKt.emptyList() : list4, (65536 & i) != 0 ? null : str7, (131072 & i) != 0 ? null : str8, (i & 262144) != 0 ? null : list5);
    }

    public final List<String> getRequires() {
        return this.requires;
    }

    public final Expect getExpect() {
        return this.expect;
    }

    public final List<Check> getChecks() {
        return this.checks;
    }

    public final Integer getMaxSteps() {
        return this.maxSteps;
    }

    public final Integer getTimeoutSec() {
        return this.timeoutSec;
    }

    public final String getMarker() {
        return this.marker;
    }

    public final Map<String, String> getAnswers() {
        return this.answers;
    }

    public final Map<String, String> getProbesBefore() {
        return this.probesBefore;
    }

    public final String getNote() {
        return this.note;
    }

    public final String getSplit() {
        return this.split;
    }

    public final String getSession() {
        return this.session;
    }

    public final List<Variant> getVariants() {
        return this.variants;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final String getPartition() {
        return this.partition;
    }

    public final List<String> getAcceptTakeoverOn() {
        return this.acceptTakeoverOn;
    }
}
