package com.wangzan101.mika.proactive;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.proactive.ContactPool;
import com.wangzan101.mika.core.proactive.ContactPoolData;
import com.wangzan101.mika.core.proactive.DayDigest;
import com.wangzan101.mika.core.proactive.DigestData;
import com.wangzan101.mika.core.proactive.DigestNote;
import com.wangzan101.mika.core.proactive.DigestPool;
import com.wangzan101.mika.core.proactive.LearnBuffer;
import com.wangzan101.mika.core.proactive.LearnEvent;
import com.wangzan101.mika.core.proactive.LearnOutcome;
import com.wangzan101.mika.core.proactive.NoticeDedup;
import com.wangzan101.mika.core.proactive.NoticeJournal;
import com.wangzan101.mika.core.proactive.NoticeJournalData;
import com.wangzan101.mika.core.proactive.NoticeMessage;
import com.wangzan101.mika.core.proactive.NoticeRecord;
import com.wangzan101.mika.core.proactive.ObservedTopic;
import com.wangzan101.mika.core.proactive.SpanDigest;
import com.wangzan101.mika.core.proactive.SpanKind;
import com.wangzan101.mika.core.proactive.TopicPool;
import com.wangzan101.mika.core.proactive.TriageConsent;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: LearnRunner.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¦\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\"\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0001\u0018\u0000 \u0093\u00022\u00020\u0001:\u0002\u0093\u0002B\u0091\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u000e\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d\u0012\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000e\u0012\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0005\u0012\u0014\b\u0002\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020#0\u000e¢\u0006\u0004\b$\u0010%J/\u0010û\u0001\u001a\u00020#2\u000e\u0010ü\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060¨\u00012\r\u0010ï\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0086@¢\u0006\u0003\u0010ý\u0001J$\u0010þ\u0001\u001a\u00020#2\b\u0010ÿ\u0001\u001a\u00030\u0080\u00022\u0011\b\u0002\u0010\u0081\u0002\u001a\n\u0012\u0005\u0012\u00030\u0082\u00020£\u0001J\"\u0010\u0083\u0002\u001a\u00020#2\u0007\u0010\u0084\u0002\u001a\u00020\f2\u0007\u0010\u0085\u0002\u001a\u00020\f2\u0007\u0010\u0086\u0002\u001a\u00020\nJ'\u0010\u0087\u0002\u001a\u0011\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n\u0018\u00010¬\u00012\u0007\u0010\u0088\u0002\u001a\u00020\fH\u0000¢\u0006\u0003\b\u0089\u0002J\u0019\u0010ÿ\u0001\u001a\u00020#2\b\u0010ÿ\u0001\u001a\u00030\u0080\u0002H\u0000¢\u0006\u0003\b\u008a\u0002J\u0019\u0010\u008b\u0002\u001a\u00020#2\u0007\u0010\u0084\u0002\u001a\u00020\f2\u0007\u0010\u008c\u0002\u001a\u00020bJ\u0016\u0010\u008d\u0002\u001a\u00020#2\r\u0010\u008e\u0002\u001a\b\u0012\u0004\u0012\u00020\f0mJ\u0007\u0010\u008f\u0002\u001a\u00020#J\u0007\u0010\u0090\u0002\u001a\u00020#J\u0007\u0010\u0091\u0002\u001a\u00020#J\u0007\u0010\u0092\u0002\u001a\u00020#R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010)R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010)R\u0014\u0010\u0010\u001a\u00020\u0011X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010)R\u0014\u0010\u0013\u001a\u00020\u0014X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0014\u0010\u0015\u001a\u00020\u0016X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0014\u0010\u0017\u001a\u00020\u0018X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010)R\u0014\u0010\u001a\u001a\u00020\u001bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0014\u0010\u001c\u001a\u00020\u001dX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010.R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010)R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010)R \u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020#0\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010.R\u0014\u0010B\u001a\u00020CX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u001c\u0010F\u001a\u0004\u0018\u00010GX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001c\u0010L\u001a\u0004\u0018\u00010MX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR0\u0010R\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020T0Sj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020T`UX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bV\u0010WR\u001e\u0010X\u001a\u0004\u0018\u00010\nX\u0080\u000e¢\u0006\u0010\n\u0002\u0010]\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u001e\u0010^\u001a\u0004\u0018\u00010\nX\u0080\u000e¢\u0006\u0010\n\u0002\u0010]\u001a\u0004\b_\u0010Z\"\u0004\b`\u0010\\R\u001a\u0010a\u001a\u00020bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u001a\u0010g\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR \u0010l\u001a\b\u0012\u0004\u0012\u00020\f0mX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR \u0010r\u001a\b\u0012\u0004\u0012\u00020\f0mX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u0010o\"\u0004\bt\u0010qR \u0010u\u001a\b\u0012\u0004\u0012\u00020\f0mX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010o\"\u0004\bw\u0010qR \u0010x\u001a\b\u0012\u0004\u0012\u00020\f0mX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010o\"\u0004\bz\u0010qR \u0010{\u001a\b\u0012\u0004\u0012\u00020\f0mX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010o\"\u0004\b}\u0010qR\u001d\u0010~\u001a\u00020\u0006X\u0080\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R\"\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0084\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001d\u0010\u0089\u0001\u001a\u00020bX\u0080\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008a\u0001\u0010d\"\u0005\b\u008b\u0001\u0010fR\"\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008d\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R!\u0010\u0092\u0001\u001a\u0004\u0018\u00010\fX\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R!\u0010\u0097\u0001\u001a\u0004\u0018\u00010\nX\u0080\u000e¢\u0006\u0012\n\u0002\u0010]\u001a\u0005\b\u0098\u0001\u0010Z\"\u0005\b\u0099\u0001\u0010\\R\u001f\u0010\u009a\u0001\u001a\u00020\u0006X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u009b\u0001\u0010\u0080\u0001\"\u0006\b\u009c\u0001\u0010\u0082\u0001R2\u0010\u009d\u0001\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020b0Sj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020b`UX\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u009e\u0001\u0010WR2\u0010\u009f\u0001\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020b0Sj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020b`UX\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b \u0001\u0010WR&\u0010¡\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030¤\u00010£\u00010¢\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b¥\u0001\u0010¦\u0001R#\u0010§\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030¤\u00010£\u00010¨\u0001¢\u0006\n\n\u0000\u001a\u0006\b©\u0001\u0010ª\u0001R/\u0010«\u0001\u001a\u0012\u0012\u0005\u0012\u00030\u00ad\u0001\u0012\u0004\u0012\u00020\n\u0018\u00010¬\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R\u001f\u0010²\u0001\u001a\u00020\u0006X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b³\u0001\u0010\u0080\u0001\"\u0006\b´\u0001\u0010\u0082\u0001R\u001f\u0010µ\u0001\u001a\u00020\u0006X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¶\u0001\u0010\u0080\u0001\"\u0006\b·\u0001\u0010\u0082\u0001RN\u0010¸\u0001\u001a:\u0012\u0012\u0012\u0010\u0012\u0005\u0012\u00030\u00ad\u0001\u0012\u0004\u0012\u00020\n0¬\u0001\u0012\u0004\u0012\u00020b0Sj\u001c\u0012\u0012\u0012\u0010\u0012\u0005\u0012\u00030\u00ad\u0001\u0012\u0004\u0012\u00020\n0¬\u0001\u0012\u0004\u0012\u00020b`UX\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b¹\u0001\u0010WR&\u0010º\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030»\u00010£\u00010¢\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b¼\u0001\u0010¦\u0001R&\u0010½\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030»\u00010£\u00010¢\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b¾\u0001\u0010¦\u0001R#\u0010¿\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030»\u00010£\u00010¨\u0001¢\u0006\n\n\u0000\u001a\u0006\bÀ\u0001\u0010ª\u0001R#\u0010Á\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030»\u00010£\u00010¨\u0001¢\u0006\n\n\u0000\u001a\u0006\bÂ\u0001\u0010ª\u0001R2\u0010Ã\u0001\u001a\u001d\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0005\u0012\u00030\u00ad\u0001\u0012\u0004\u0012\u00020\n0¬\u00010m0¢\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bÄ\u0001\u0010¦\u0001R/\u0010Å\u0001\u001a\u001d\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0005\u0012\u00030\u00ad\u0001\u0012\u0004\u0012\u00020\n0¬\u00010m0¨\u0001¢\u0006\n\n\u0000\u001a\u0006\bÆ\u0001\u0010ª\u0001R$\u0010Ç\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0m0¢\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bÈ\u0001\u0010¦\u0001R!\u0010É\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0m0¨\u0001¢\u0006\n\n\u0000\u001a\u0006\bÊ\u0001\u0010ª\u0001R\u001e\u0010Ë\u0001\u001a\t\u0012\u0004\u0012\u00020b0¢\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bÌ\u0001\u0010¦\u0001R\u001b\u0010Í\u0001\u001a\t\u0012\u0004\u0012\u00020b0¨\u0001¢\u0006\n\n\u0000\u001a\u0006\bÎ\u0001\u0010ª\u0001R&\u0010Ï\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ð\u00010£\u00010¢\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bÑ\u0001\u0010¦\u0001R#\u0010Ò\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ð\u00010£\u00010¨\u0001¢\u0006\n\n\u0000\u001a\u0006\bÓ\u0001\u0010ª\u0001R \u0010Ô\u0001\u001a\u00030Õ\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÖ\u0001\u0010×\u0001\"\u0006\bØ\u0001\u0010Ù\u0001R\u001f\u0010Ú\u0001\u001a\n\u0012\u0005\u0012\u00030Û\u00010¢\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bÜ\u0001\u0010¦\u0001R\u001c\u0010Ý\u0001\u001a\n\u0012\u0005\u0012\u00030Û\u00010¨\u0001¢\u0006\n\n\u0000\u001a\u0006\bÞ\u0001\u0010ª\u0001R&\u0010ß\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030à\u00010£\u00010¢\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bá\u0001\u0010¦\u0001R#\u0010â\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030à\u00010£\u00010¨\u0001¢\u0006\n\n\u0000\u001a\u0006\bã\u0001\u0010ª\u0001R\u001f\u0010ä\u0001\u001a\n\u0012\u0005\u0012\u00030å\u00010¢\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bæ\u0001\u0010¦\u0001R\u001c\u0010ç\u0001\u001a\n\u0012\u0005\u0012\u00030å\u00010¨\u0001¢\u0006\n\n\u0000\u001a\u0006\bè\u0001\u0010ª\u0001R\"\u0010é\u0001\u001a\u0005\u0018\u00010ê\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bë\u0001\u0010ì\u0001\"\u0006\bí\u0001\u0010î\u0001R$\u0010ï\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u000e¢\u0006\u0011\n\u0000\u001a\u0005\bð\u0001\u0010)\"\u0006\bñ\u0001\u0010ò\u0001R\"\u0010ó\u0001\u001a\u0005\u0018\u00010ô\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bõ\u0001\u0010ö\u0001\"\u0006\b÷\u0001\u0010ø\u0001R\u0017\u0010ù\u0001\u001a\u00020\u00068@X\u0080\u0004¢\u0006\b\u001a\u0006\bú\u0001\u0010\u0080\u0001¨\u0006\u0094\u0002"}, d2 = {"Lcom/wangzan101/mika/proactive/LearnRunner;", "", "hooks", "Lcom/wangzan101/mika/proactive/TriageHooks;", "on", "Lkotlin/Function0;", "", "consent", "Lcom/wangzan101/mika/core/proactive/TriageConsent;", "budgetLimit", "", "language", "", "eligible", "Lkotlin/Function1;", "suspended", "slot", "Lcom/wangzan101/mika/proactive/RequestSlot;", "sensitive", "store", "Lcom/wangzan101/mika/proactive/TopicPoolStore;", "contactStore", "Lcom/wangzan101/mika/proactive/ContactPoolStore;", "purges", "Lcom/wangzan101/mika/proactive/LearnPurges;", "digest", "journalStore", "Lcom/wangzan101/mika/proactive/NoticeJournalStore;", "digestStore", "Lcom/wangzan101/mika/proactive/DigestStore;", "appLabel", "clock", "zone", "Ljava/time/ZoneId;", "log", "", "<init>", "(Lcom/wangzan101/mika/proactive/TriageHooks;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/proactive/RequestSlot;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/proactive/TopicPoolStore;Lcom/wangzan101/mika/proactive/ContactPoolStore;Lcom/wangzan101/mika/proactive/LearnPurges;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/proactive/NoticeJournalStore;Lcom/wangzan101/mika/proactive/DigestStore;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "getHooks$app_release", "()Lcom/wangzan101/mika/proactive/TriageHooks;", "getOn$app_release", "()Lkotlin/jvm/functions/Function0;", "getConsent$app_release", "getBudgetLimit$app_release", "getLanguage$app_release", "getEligible$app_release", "()Lkotlin/jvm/functions/Function1;", "getSuspended$app_release", "getSlot$app_release", "()Lcom/wangzan101/mika/proactive/RequestSlot;", "getSensitive$app_release", "getStore$app_release", "()Lcom/wangzan101/mika/proactive/TopicPoolStore;", "getContactStore$app_release", "()Lcom/wangzan101/mika/proactive/ContactPoolStore;", "getPurges$app_release", "()Lcom/wangzan101/mika/proactive/LearnPurges;", "getDigest$app_release", "getJournalStore$app_release", "()Lcom/wangzan101/mika/proactive/NoticeJournalStore;", "getDigestStore$app_release", "()Lcom/wangzan101/mika/proactive/DigestStore;", "getAppLabel$app_release", "getClock$app_release", "getZone$app_release", "getLog$app_release", "buffer", "Lcom/wangzan101/mika/core/proactive/LearnBuffer;", "getBuffer$app_release", "()Lcom/wangzan101/mika/core/proactive/LearnBuffer;", "pool", "Lcom/wangzan101/mika/core/proactive/TopicPool;", "getPool$app_release", "()Lcom/wangzan101/mika/core/proactive/TopicPool;", "setPool$app_release", "(Lcom/wangzan101/mika/core/proactive/TopicPool;)V", "contactPool", "Lcom/wangzan101/mika/core/proactive/ContactPool;", "getContactPool$app_release", "()Lcom/wangzan101/mika/core/proactive/ContactPool;", "setContactPool$app_release", "(Lcom/wangzan101/mika/core/proactive/ContactPool;)V", "feed", "Ljava/util/HashMap;", "Lcom/wangzan101/mika/proactive/LearnFeed;", "Lkotlin/collections/HashMap;", "getFeed$app_release", "()Ljava/util/HashMap;", "lastDistilledAtMs", "getLastDistilledAtMs$app_release", "()Ljava/lang/Long;", "setLastDistilledAtMs$app_release", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "budgetOutDay", "getBudgetOutDay$app_release", "setBudgetOutDay$app_release", "failures", "", "getFailures$app_release", "()I", "setFailures$app_release", "(I)V", "holdUntilMs", "getHoldUntilMs$app_release", "()J", "setHoldUntilMs$app_release", "(J)V", "topicPurgesApplied", "", "getTopicPurgesApplied$app_release", "()Ljava/util/Set;", "setTopicPurgesApplied$app_release", "(Ljava/util/Set;)V", "savedTopics", "getSavedTopics$app_release", "setSavedTopics$app_release", "contactPurgesApplied", "getContactPurgesApplied$app_release", "setContactPurgesApplied$app_release", "digestPurgesApplied", "getDigestPurgesApplied$app_release", "setDigestPurgesApplied$app_release", "journalPurgesApplied", "getJournalPurgesApplied$app_release", "setJournalPurgesApplied$app_release", "digestUnsaved", "getDigestUnsaved$app_release", "()Z", "setDigestUnsaved$app_release", "(Z)V", "journal", "Lcom/wangzan101/mika/core/proactive/NoticeJournal;", "getJournal$app_release", "()Lcom/wangzan101/mika/core/proactive/NoticeJournal;", "setJournal$app_release", "(Lcom/wangzan101/mika/core/proactive/NoticeJournal;)V", "journalUnsaved", "getJournalUnsaved$app_release", "setJournalUnsaved$app_release", "digestPool", "Lcom/wangzan101/mika/core/proactive/DigestPool;", "getDigestPool$app_release", "()Lcom/wangzan101/mika/core/proactive/DigestPool;", "setDigestPool$app_release", "(Lcom/wangzan101/mika/core/proactive/DigestPool;)V", "notesApp", "getNotesApp$app_release", "()Ljava/lang/String;", "setNotesApp$app_release", "(Ljava/lang/String;)V", "dayInFlight", "getDayInFlight$app_release", "setDayInFlight$app_release", "todayWanted", "getTodayWanted$app_release", "setTodayWanted$app_release", "dayTries", "getDayTries$app_release", "partialTries", "getPartialTries$app_release", "daysFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/wangzan101/mika/core/proactive/DayDigest;", "getDaysFlow$app_release", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "digestDays", "Lkotlinx/coroutines/flow/StateFlow;", "getDigestDays", "()Lkotlinx/coroutines/flow/StateFlow;", "spanInFlight", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/proactive/SpanKind;", "getSpanInFlight$app_release", "()Lkotlin/Pair;", "setSpanInFlight$app_release", "(Lkotlin/Pair;)V", "weekWanted", "getWeekWanted$app_release", "setWeekWanted$app_release", "monthWanted", "getMonthWanted$app_release", "setMonthWanted$app_release", "spanTries", "getSpanTries$app_release", "weeksFlow", "Lcom/wangzan101/mika/core/proactive/SpanDigest;", "getWeeksFlow$app_release", "monthsFlow", "getMonthsFlow$app_release", "digestWeeks", "getDigestWeeks", "digestMonths", "getDigestMonths", "removedFlow", "getRemovedFlow$app_release", "digestRemoved", "getDigestRemoved", "removedDaysFlow", "getRemovedDaysFlow$app_release", "digestRemovedDays", "getDigestRemovedDays", "topicsBlockedFlow", "getTopicsBlockedFlow$app_release", "topicsBlocked", "getTopicsBlocked", "notesFlow", "Lcom/wangzan101/mika/core/proactive/DigestNote;", "getNotesFlow$app_release", "digestNotes", "getDigestNotes", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/proactive/LearnStatus;", "getStatus$app_release", "()Lcom/wangzan101/mika/proactive/LearnStatus;", "setStatus$app_release", "(Lcom/wangzan101/mika/proactive/LearnStatus;)V", "mutable", "Lcom/wangzan101/mika/proactive/LearnState;", "getMutable$app_release", "state", "getState", "topicsFlow", "Lcom/wangzan101/mika/core/proactive/ObservedTopic;", "getTopicsFlow$app_release", "topics", "getTopics", "contactsFlow", "Lcom/wangzan101/mika/proactive/ContactsView;", "getContactsFlow$app_release", "contactsView", "getContactsView", "host", "Lkotlinx/coroutines/CoroutineScope;", "getHost$app_release", "()Lkotlinx/coroutines/CoroutineScope;", "setHost$app_release", "(Lkotlinx/coroutines/CoroutineScope;)V", "readLocked", "getReadLocked$app_release", "setReadLocked$app_release", "(Lkotlin/jvm/functions/Function0;)V", "inFlight", "Lkotlinx/coroutines/Job;", "getInFlight$app_release", "()Lkotlinx/coroutines/Job;", "setInFlight$app_release", "(Lkotlinx/coroutines/Job;)V", "requestActive", "getRequestActive$app_release", "watch", "locked", "(Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "capture", "record", "Lcom/wangzan101/mika/core/proactive/NoticeRecord;", "newMessages", "Lcom/wangzan101/mika/core/proactive/NoticeMessage;", "dropLive", "key", "packageName", "sinceMs", "keyIn", "mark", "keyIn$app_release", "record$app_release", "removed", HelperHandoff.KEY_REASON, "forgetApps", "packages", "poke", "budgetChanged", "clear", AbstractCircuitBreaker.PROPERTY_NAME, "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LearnRunner {
    public static final int AUTO_SPANS_MAX = 64;
    public static final int JOURNAL_FLUSH_EVERY = 20;
    public static final String KEY_SINCE = "@";
    public static final long LIVE_WINDOW_MS = 60000;
    public static final String MARK_ALL = ":all";
    public static final String MARK_CONTACT = ":contact:";
    public static final String MARK_DAY = ":day:";
    public static final String MARK_KEY = ":key:";
    public static final String MARK_MERGE = ":merge:";
    public static final String MARK_MONTH = ":month:";
    public static final String MARK_NOTE = ":note:";
    public static final String MARK_TOPIC = ":topic:";
    public static final String MARK_WEEK = ":week:";
    public static final String MERGE_INTO = ">";
    public static final int OBSERVED_PEOPLE = 20;
    public static final int OBSERVED_TOPICS = 40;
    public static final String PURGE_SENSITIVE = ":sensitive";
    private final Function1<String, String> appLabel;
    private final Function0<Long> budgetLimit;
    private Long budgetOutDay;
    private final LearnBuffer buffer;
    private final Function0<Long> clock;
    private final Function0<TriageConsent> consent;
    private ContactPool contactPool;
    private Set<String> contactPurgesApplied;
    private final ContactPoolStore contactStore;
    private final MutableStateFlow<ContactsView> contactsFlow;
    private final StateFlow<ContactsView> contactsView;
    private Long dayInFlight;
    private final HashMap<Long, Integer> dayTries;
    private final MutableStateFlow<List<DayDigest>> daysFlow;
    private final Function0<Boolean> digest;
    private final StateFlow<List<DayDigest>> digestDays;
    private final StateFlow<List<SpanDigest>> digestMonths;
    private final StateFlow<List<DigestNote>> digestNotes;
    private DigestPool digestPool;
    private Set<String> digestPurgesApplied;
    private final StateFlow<Set<Pair<SpanKind, Long>>> digestRemoved;
    private final StateFlow<Set<Long>> digestRemovedDays;
    private final DigestStore digestStore;
    private boolean digestUnsaved;
    private final StateFlow<List<SpanDigest>> digestWeeks;
    private final Function1<String, Boolean> eligible;
    private int failures;
    private final HashMap<String, LearnFeed> feed;
    private long holdUntilMs;
    private final TriageHooks hooks;
    private CoroutineScope host;
    private Job inFlight;
    private NoticeJournal journal;
    private Set<String> journalPurgesApplied;
    private final NoticeJournalStore journalStore;
    private int journalUnsaved;
    private final Function0<String> language;
    private Long lastDistilledAtMs;
    private final Function1<String, Unit> log;
    private boolean monthWanted;
    private final MutableStateFlow<List<SpanDigest>> monthsFlow;
    private final MutableStateFlow<LearnState> mutable;
    private String notesApp;
    private final MutableStateFlow<List<DigestNote>> notesFlow;
    private final Function0<Boolean> on;
    private final HashMap<Long, Integer> partialTries;
    private TopicPool pool;
    private final LearnPurges purges;
    private Function0<Boolean> readLocked;
    private final MutableStateFlow<Set<Long>> removedDaysFlow;
    private final MutableStateFlow<Set<Pair<SpanKind, Long>>> removedFlow;
    private Set<String> savedTopics;
    private final Function0<Boolean> sensitive;
    private final RequestSlot slot;
    private Pair<? extends SpanKind, Long> spanInFlight;
    private final HashMap<Pair<SpanKind, Long>, Integer> spanTries;
    private final StateFlow<LearnState> state;
    private LearnStatus status;
    private final TopicPoolStore store;
    private final Function0<Boolean> suspended;
    private boolean todayWanted;
    private Set<String> topicPurgesApplied;
    private final StateFlow<List<ObservedTopic>> topics;
    private final StateFlow<Integer> topicsBlocked;
    private final MutableStateFlow<Integer> topicsBlockedFlow;
    private final MutableStateFlow<List<ObservedTopic>> topicsFlow;
    private boolean weekWanted;
    private final MutableStateFlow<List<SpanDigest>> weeksFlow;
    private final Function0<ZoneId> zone;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.LearnRunner$watch$1, reason: invalid class name */
    /* JADX INFO: compiled from: LearnRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.LearnRunner", f = "LearnRunner.kt", i = {0}, l = {170}, m = "watch", n = {"mine"}, s = {"L$0"})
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
            return LearnRunner.this.watch(null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$1() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean readLocked$lambda$4() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LearnRunner(TriageHooks hooks, Function0<Boolean> on, Function0<TriageConsent> consent, Function0<Long> budgetLimit, Function0<String> language, Function1<? super String, Boolean> eligible, Function0<Boolean> suspended, RequestSlot slot, Function0<Boolean> sensitive, TopicPoolStore store, ContactPoolStore contactStore, LearnPurges purges, Function0<Boolean> digest, NoticeJournalStore journalStore, DigestStore digestStore, Function1<? super String, String> appLabel, Function0<Long> clock, Function0<? extends ZoneId> zone, Function1<? super String, Unit> log) {
        Intrinsics.checkNotNullParameter(hooks, "hooks");
        Intrinsics.checkNotNullParameter(on, "on");
        Intrinsics.checkNotNullParameter(consent, "consent");
        Intrinsics.checkNotNullParameter(budgetLimit, "budgetLimit");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(eligible, "eligible");
        Intrinsics.checkNotNullParameter(suspended, "suspended");
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(sensitive, "sensitive");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(contactStore, "contactStore");
        Intrinsics.checkNotNullParameter(purges, "purges");
        Intrinsics.checkNotNullParameter(digest, "digest");
        Intrinsics.checkNotNullParameter(journalStore, "journalStore");
        Intrinsics.checkNotNullParameter(digestStore, "digestStore");
        Intrinsics.checkNotNullParameter(appLabel, "appLabel");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(log, "log");
        this.hooks = hooks;
        this.on = on;
        this.consent = consent;
        this.budgetLimit = budgetLimit;
        this.language = language;
        this.eligible = eligible;
        this.suspended = suspended;
        this.slot = slot;
        this.sensitive = sensitive;
        this.store = store;
        this.contactStore = contactStore;
        this.purges = purges;
        this.digest = digest;
        this.journalStore = journalStore;
        this.digestStore = digestStore;
        this.appLabel = appLabel;
        this.clock = clock;
        this.zone = zone;
        this.log = log;
        this.buffer = new LearnBuffer(0, 1, null);
        this.feed = new HashMap<>();
        this.topicPurgesApplied = SetsKt.emptySet();
        this.savedTopics = SetsKt.emptySet();
        this.contactPurgesApplied = SetsKt.emptySet();
        this.digestPurgesApplied = SetsKt.emptySet();
        this.journalPurgesApplied = SetsKt.emptySet();
        this.dayTries = new HashMap<>();
        this.partialTries = new HashMap<>();
        MutableStateFlow<List<DayDigest>> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.daysFlow = MutableStateFlow;
        this.digestDays = FlowKt.asStateFlow(MutableStateFlow);
        this.spanTries = new HashMap<>();
        MutableStateFlow<List<SpanDigest>> MutableStateFlow2 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.weeksFlow = MutableStateFlow2;
        MutableStateFlow<List<SpanDigest>> MutableStateFlow3 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.monthsFlow = MutableStateFlow3;
        this.digestWeeks = FlowKt.asStateFlow(MutableStateFlow2);
        this.digestMonths = FlowKt.asStateFlow(MutableStateFlow3);
        MutableStateFlow<Set<Pair<SpanKind, Long>>> MutableStateFlow4 = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
        this.removedFlow = MutableStateFlow4;
        this.digestRemoved = FlowKt.asStateFlow(MutableStateFlow4);
        MutableStateFlow<Set<Long>> MutableStateFlow5 = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
        this.removedDaysFlow = MutableStateFlow5;
        this.digestRemovedDays = FlowKt.asStateFlow(MutableStateFlow5);
        MutableStateFlow<Integer> MutableStateFlow6 = StateFlowKt.MutableStateFlow(0);
        this.topicsBlockedFlow = MutableStateFlow6;
        this.topicsBlocked = FlowKt.asStateFlow(MutableStateFlow6);
        MutableStateFlow<List<DigestNote>> MutableStateFlow7 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.notesFlow = MutableStateFlow7;
        this.digestNotes = FlowKt.asStateFlow(MutableStateFlow7);
        this.status = LearnStatus.Off;
        MutableStateFlow<LearnState> MutableStateFlow8 = StateFlowKt.MutableStateFlow(new LearnState(null, 0, 0, null, null, 0, null, 127, null));
        this.mutable = MutableStateFlow8;
        this.state = FlowKt.asStateFlow(MutableStateFlow8);
        MutableStateFlow<List<ObservedTopic>> MutableStateFlow9 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.topicsFlow = MutableStateFlow9;
        this.topics = FlowKt.asStateFlow(MutableStateFlow9);
        MutableStateFlow<ContactsView> MutableStateFlow10 = StateFlowKt.MutableStateFlow(new ContactsView(null, 0, 3, null));
        this.contactsFlow = MutableStateFlow10;
        this.contactsView = FlowKt.asStateFlow(MutableStateFlow10);
        this.readLocked = new Function0() { // from class: com.wangzan101.mika.proactive.LearnRunner$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(LearnRunner.readLocked$lambda$4());
            }
        };
    }

    /* JADX INFO: renamed from: getHooks$app_release, reason: from getter */
    public final TriageHooks getHooks() {
        return this.hooks;
    }

    public final Function0<Boolean> getOn$app_release() {
        return this.on;
    }

    public final Function0<TriageConsent> getConsent$app_release() {
        return this.consent;
    }

    public final Function0<Long> getBudgetLimit$app_release() {
        return this.budgetLimit;
    }

    public final Function0<String> getLanguage$app_release() {
        return this.language;
    }

    public final Function1<String, Boolean> getEligible$app_release() {
        return this.eligible;
    }

    public /* synthetic */ LearnRunner(TriageHooks triageHooks, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function1 function4, Function0 function5, RequestSlot requestSlot, Function0 function6, TopicPoolStore topicPoolStore, ContactPoolStore contactPoolStore, LearnPurges learnPurges, Function0 function7, NoticeJournalStore noticeJournalStore, DigestStore digestStore, Function1 function8, Function0 function9, Function0 function10, Function1 function11, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(triageHooks, function0, function1, function2, function3, function4, (i & 64) != 0 ? new Function0() { // from class: com.wangzan101.mika.proactive.LearnRunner$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(LearnRunner._init_$lambda$0());
            }
        } : function5, (i & 128) != 0 ? new RequestSlot() : requestSlot, function6, topicPoolStore, (i & 1024) != 0 ? Companion.NoContacts.INSTANCE : contactPoolStore, (i & 2048) != 0 ? new Companion.MemoryPurges() : learnPurges, (i & 4096) != 0 ? new Function0() { // from class: com.wangzan101.mika.proactive.LearnRunner$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(LearnRunner._init_$lambda$1());
            }
        } : function7, (i & 8192) != 0 ? Companion.NoJournal.INSTANCE : noticeJournalStore, (i & 16384) != 0 ? Companion.NoDigest.INSTANCE : digestStore, (32768 & i) != 0 ? new Function1() { // from class: com.wangzan101.mika.proactive.LearnRunner$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LearnRunner._init_$lambda$2((String) obj);
            }
        } : function8, (65536 & i) != 0 ? AnonymousClass4.INSTANCE : function9, (131072 & i) != 0 ? AnonymousClass5.INSTANCE : function10, (i & 262144) != 0 ? new Function1() { // from class: com.wangzan101.mika.proactive.LearnRunner$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LearnRunner._init_$lambda$3((String) obj);
            }
        } : function11);
    }

    public final Function0<Boolean> getSuspended$app_release() {
        return this.suspended;
    }

    /* JADX INFO: renamed from: getSlot$app_release, reason: from getter */
    public final RequestSlot getSlot() {
        return this.slot;
    }

    public final Function0<Boolean> getSensitive$app_release() {
        return this.sensitive;
    }

    /* JADX INFO: renamed from: getStore$app_release, reason: from getter */
    public final TopicPoolStore getStore() {
        return this.store;
    }

    /* JADX INFO: renamed from: getContactStore$app_release, reason: from getter */
    public final ContactPoolStore getContactStore() {
        return this.contactStore;
    }

    /* JADX INFO: renamed from: getPurges$app_release, reason: from getter */
    public final LearnPurges getPurges() {
        return this.purges;
    }

    public final Function0<Boolean> getDigest$app_release() {
        return this.digest;
    }

    /* JADX INFO: renamed from: getJournalStore$app_release, reason: from getter */
    public final NoticeJournalStore getJournalStore() {
        return this.journalStore;
    }

    /* JADX INFO: renamed from: getDigestStore$app_release, reason: from getter */
    public final DigestStore getDigestStore() {
        return this.digestStore;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.LearnRunner$4, reason: invalid class name */
    /* JADX INFO: compiled from: LearnRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

        AnonymousClass4() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public final Function1<String, String> getAppLabel$app_release() {
        return this.appLabel;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.LearnRunner$5, reason: invalid class name */
    /* JADX INFO: compiled from: LearnRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function0<ZoneId> {
        public static final AnonymousClass5 INSTANCE = new AnonymousClass5();

        AnonymousClass5() {
            super(0, ZoneId.class, "systemDefault", "systemDefault()Ljava/time/ZoneId;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ZoneId invoke() {
            return ZoneId.systemDefault();
        }
    }

    public final Function0<Long> getClock$app_release() {
        return this.clock;
    }

    public final Function0<ZoneId> getZone$app_release() {
        return this.zone;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<String, Unit> getLog$app_release() {
        return this.log;
    }

    /* JADX INFO: renamed from: getBuffer$app_release, reason: from getter */
    public final LearnBuffer getBuffer() {
        return this.buffer;
    }

    /* JADX INFO: renamed from: getPool$app_release, reason: from getter */
    public final TopicPool getPool() {
        return this.pool;
    }

    public final void setPool$app_release(TopicPool topicPool) {
        this.pool = topicPool;
    }

    /* JADX INFO: renamed from: getContactPool$app_release, reason: from getter */
    public final ContactPool getContactPool() {
        return this.contactPool;
    }

    public final void setContactPool$app_release(ContactPool contactPool) {
        this.contactPool = contactPool;
    }

    public final HashMap<String, LearnFeed> getFeed$app_release() {
        return this.feed;
    }

    /* JADX INFO: renamed from: getLastDistilledAtMs$app_release, reason: from getter */
    public final Long getLastDistilledAtMs() {
        return this.lastDistilledAtMs;
    }

    public final void setLastDistilledAtMs$app_release(Long l) {
        this.lastDistilledAtMs = l;
    }

    /* JADX INFO: renamed from: getBudgetOutDay$app_release, reason: from getter */
    public final Long getBudgetOutDay() {
        return this.budgetOutDay;
    }

    public final void setBudgetOutDay$app_release(Long l) {
        this.budgetOutDay = l;
    }

    /* JADX INFO: renamed from: getFailures$app_release, reason: from getter */
    public final int getFailures() {
        return this.failures;
    }

    public final void setFailures$app_release(int i) {
        this.failures = i;
    }

    /* JADX INFO: renamed from: getHoldUntilMs$app_release, reason: from getter */
    public final long getHoldUntilMs() {
        return this.holdUntilMs;
    }

    public final void setHoldUntilMs$app_release(long j) {
        this.holdUntilMs = j;
    }

    public final Set<String> getTopicPurgesApplied$app_release() {
        return this.topicPurgesApplied;
    }

    public final void setTopicPurgesApplied$app_release(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.topicPurgesApplied = set;
    }

    public final Set<String> getSavedTopics$app_release() {
        return this.savedTopics;
    }

    public final void setSavedTopics$app_release(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.savedTopics = set;
    }

    public final Set<String> getContactPurgesApplied$app_release() {
        return this.contactPurgesApplied;
    }

    public final void setContactPurgesApplied$app_release(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.contactPurgesApplied = set;
    }

    public final Set<String> getDigestPurgesApplied$app_release() {
        return this.digestPurgesApplied;
    }

    public final void setDigestPurgesApplied$app_release(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.digestPurgesApplied = set;
    }

    public final Set<String> getJournalPurgesApplied$app_release() {
        return this.journalPurgesApplied;
    }

    public final void setJournalPurgesApplied$app_release(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.journalPurgesApplied = set;
    }

    /* JADX INFO: renamed from: getDigestUnsaved$app_release, reason: from getter */
    public final boolean getDigestUnsaved() {
        return this.digestUnsaved;
    }

    public final void setDigestUnsaved$app_release(boolean z) {
        this.digestUnsaved = z;
    }

    /* JADX INFO: renamed from: getJournal$app_release, reason: from getter */
    public final NoticeJournal getJournal() {
        return this.journal;
    }

    public final void setJournal$app_release(NoticeJournal noticeJournal) {
        this.journal = noticeJournal;
    }

    /* JADX INFO: renamed from: getJournalUnsaved$app_release, reason: from getter */
    public final int getJournalUnsaved() {
        return this.journalUnsaved;
    }

    public final void setJournalUnsaved$app_release(int i) {
        this.journalUnsaved = i;
    }

    /* JADX INFO: renamed from: getDigestPool$app_release, reason: from getter */
    public final DigestPool getDigestPool() {
        return this.digestPool;
    }

    public final void setDigestPool$app_release(DigestPool digestPool) {
        this.digestPool = digestPool;
    }

    /* JADX INFO: renamed from: getNotesApp$app_release, reason: from getter */
    public final String getNotesApp() {
        return this.notesApp;
    }

    public final void setNotesApp$app_release(String str) {
        this.notesApp = str;
    }

    /* JADX INFO: renamed from: getDayInFlight$app_release, reason: from getter */
    public final Long getDayInFlight() {
        return this.dayInFlight;
    }

    public final void setDayInFlight$app_release(Long l) {
        this.dayInFlight = l;
    }

    /* JADX INFO: renamed from: getTodayWanted$app_release, reason: from getter */
    public final boolean getTodayWanted() {
        return this.todayWanted;
    }

    public final void setTodayWanted$app_release(boolean z) {
        this.todayWanted = z;
    }

    public final HashMap<Long, Integer> getDayTries$app_release() {
        return this.dayTries;
    }

    public final HashMap<Long, Integer> getPartialTries$app_release() {
        return this.partialTries;
    }

    public final MutableStateFlow<List<DayDigest>> getDaysFlow$app_release() {
        return this.daysFlow;
    }

    public final StateFlow<List<DayDigest>> getDigestDays() {
        return this.digestDays;
    }

    public final Pair<SpanKind, Long> getSpanInFlight$app_release() {
        return this.spanInFlight;
    }

    public final void setSpanInFlight$app_release(Pair<? extends SpanKind, Long> pair) {
        this.spanInFlight = pair;
    }

    /* JADX INFO: renamed from: getWeekWanted$app_release, reason: from getter */
    public final boolean getWeekWanted() {
        return this.weekWanted;
    }

    public final void setWeekWanted$app_release(boolean z) {
        this.weekWanted = z;
    }

    /* JADX INFO: renamed from: getMonthWanted$app_release, reason: from getter */
    public final boolean getMonthWanted() {
        return this.monthWanted;
    }

    public final void setMonthWanted$app_release(boolean z) {
        this.monthWanted = z;
    }

    public final HashMap<Pair<SpanKind, Long>, Integer> getSpanTries$app_release() {
        return this.spanTries;
    }

    public final MutableStateFlow<List<SpanDigest>> getWeeksFlow$app_release() {
        return this.weeksFlow;
    }

    public final MutableStateFlow<List<SpanDigest>> getMonthsFlow$app_release() {
        return this.monthsFlow;
    }

    public final StateFlow<List<SpanDigest>> getDigestWeeks() {
        return this.digestWeeks;
    }

    public final StateFlow<List<SpanDigest>> getDigestMonths() {
        return this.digestMonths;
    }

    public final MutableStateFlow<Set<Pair<SpanKind, Long>>> getRemovedFlow$app_release() {
        return this.removedFlow;
    }

    public final StateFlow<Set<Pair<SpanKind, Long>>> getDigestRemoved() {
        return this.digestRemoved;
    }

    public final MutableStateFlow<Set<Long>> getRemovedDaysFlow$app_release() {
        return this.removedDaysFlow;
    }

    public final StateFlow<Set<Long>> getDigestRemovedDays() {
        return this.digestRemovedDays;
    }

    public final MutableStateFlow<Integer> getTopicsBlockedFlow$app_release() {
        return this.topicsBlockedFlow;
    }

    public final StateFlow<Integer> getTopicsBlocked() {
        return this.topicsBlocked;
    }

    public final MutableStateFlow<List<DigestNote>> getNotesFlow$app_release() {
        return this.notesFlow;
    }

    public final StateFlow<List<DigestNote>> getDigestNotes() {
        return this.digestNotes;
    }

    /* JADX INFO: renamed from: getStatus$app_release, reason: from getter */
    public final LearnStatus getStatus() {
        return this.status;
    }

    public final void setStatus$app_release(LearnStatus learnStatus) {
        Intrinsics.checkNotNullParameter(learnStatus, "<set-?>");
        this.status = learnStatus;
    }

    public final MutableStateFlow<LearnState> getMutable$app_release() {
        return this.mutable;
    }

    public final StateFlow<LearnState> getState() {
        return this.state;
    }

    public final MutableStateFlow<List<ObservedTopic>> getTopicsFlow$app_release() {
        return this.topicsFlow;
    }

    public final StateFlow<List<ObservedTopic>> getTopics() {
        return this.topics;
    }

    public final MutableStateFlow<ContactsView> getContactsFlow$app_release() {
        return this.contactsFlow;
    }

    public final StateFlow<ContactsView> getContactsView() {
        return this.contactsView;
    }

    /* JADX INFO: renamed from: getHost$app_release, reason: from getter */
    public final CoroutineScope getHost() {
        return this.host;
    }

    public final void setHost$app_release(CoroutineScope coroutineScope) {
        this.host = coroutineScope;
    }

    public final Function0<Boolean> getReadLocked$app_release() {
        return this.readLocked;
    }

    public final void setReadLocked$app_release(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.readLocked = function0;
    }

    /* JADX INFO: renamed from: getInFlight$app_release, reason: from getter */
    public final Job getInFlight() {
        return this.inFlight;
    }

    public final void setInFlight$app_release(Job job) {
        this.inFlight = job;
    }

    public final boolean getRequestActive$app_release() {
        Job job = this.inFlight;
        return job != null && job.isActive();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object watch(StateFlow<Boolean> stateFlow, Function0<Boolean> function0, Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Ref.ObjectRef objectRef;
        LearnStatus learnStatus;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            try {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(objectRef2, this, function0, stateFlow, null);
                anonymousClass1.L$0 = objectRef2;
                anonymousClass1.label = 1;
                if (CoroutineScopeKt.coroutineScope(anonymousClass2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef2;
            } catch (Throwable th) {
                th = th;
                objectRef = objectRef2;
                if (this.host == objectRef.element) {
                    this.host = null;
                    this.inFlight = null;
                    this.notesApp = null;
                    this.dayInFlight = null;
                    this.spanInFlight = null;
                    if (this.on.invoke().booleanValue()) {
                        LearnJournalOpsKt.saveJournal(this);
                    }
                    this.buffer.abort();
                    if (this.on.invoke().booleanValue()) {
                        learnStatus = LearnStatus.Paused;
                    } else {
                        learnStatus = LearnStatus.Off;
                    }
                    LearnPoolOpsKt.publish(this, learnStatus);
                    this.slot.unlisten(this);
                    this.slot.release(this);
                    this.slot.wakeOthers(this);
                }
                throw th;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th2) {
                th = th2;
                if (this.host == objectRef.element) {
                    this.host = null;
                    this.inFlight = null;
                    this.notesApp = null;
                    this.dayInFlight = null;
                    this.spanInFlight = null;
                    if (this.on.invoke().booleanValue() && this.digest.invoke().booleanValue()) {
                        LearnJournalOpsKt.saveJournal(this);
                    }
                    this.buffer.abort();
                    if (this.on.invoke().booleanValue()) {
                        learnStatus = LearnStatus.Paused;
                    } else {
                        learnStatus = LearnStatus.Off;
                    }
                    LearnPoolOpsKt.publish(this, learnStatus);
                    this.slot.unlisten(this);
                    this.slot.release(this);
                    this.slot.wakeOthers(this);
                }
                throw th;
            }
        }
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.LearnRunner$watch$2, reason: invalid class name */
    /* JADX INFO: compiled from: LearnRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.LearnRunner$watch$2", f = "LearnRunner.kt", i = {}, l = {188}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<?>, Object> {
        final /* synthetic */ StateFlow<Boolean> $locked;
        final /* synthetic */ Ref.ObjectRef<CoroutineScope> $mine;
        final /* synthetic */ Function0<Boolean> $readLocked;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ LearnRunner this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Ref.ObjectRef<CoroutineScope> objectRef, LearnRunner learnRunner, Function0<Boolean> function0, StateFlow<Boolean> stateFlow, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$mine = objectRef;
            this.this$0 = learnRunner;
            this.$readLocked = function0;
            this.$locked = stateFlow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$mine, this.this$0, this.$readLocked, this.$locked, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<?> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v2, types: [T, kotlinx.coroutines.CoroutineScope] */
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
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ?? r11 = (CoroutineScope) this.L$0;
                this.$mine.element = r11;
                Job inFlight = this.this$0.getInFlight();
                if (inFlight != null) {
                    Job.DefaultImpls.cancel$default(inFlight, (CancellationException) null, 1, (Object) null);
                }
                this.this$0.setInFlight$app_release(null);
                this.this$0.getSlot().release(this.this$0);
                RequestSlot slot = this.this$0.getSlot();
                final LearnRunner learnRunner = this.this$0;
                slot.listen(learnRunner, new Function0() { // from class: com.wangzan101.mika.proactive.LearnRunner$watch$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LearnRunner.AnonymousClass2.invokeSuspend$lambda$0(learnRunner);
                    }
                });
                this.this$0.setNotesApp$app_release(null);
                this.this$0.setDayInFlight$app_release(null);
                this.this$0.setSpanInFlight$app_release(null);
                this.this$0.getBuffer().abort();
                this.this$0.setHost$app_release(r11);
                this.this$0.setReadLocked$app_release(this.$readLocked);
                BuildersKt__Builders_commonKt.launch$default(r11, null, null, new C02132(this.this$0, null), 3, null);
                BuildersKt__Builders_commonKt.launch$default(r11, null, null, new AnonymousClass3(this.$locked, this.this$0, null), 3, null);
                BuildersKt__Builders_commonKt.launch$default(r11, null, null, new AnonymousClass4(this.$locked, this.this$0, null), 3, null);
                BuildersKt__Builders_commonKt.launch$default(r11, null, null, new AnonymousClass5(this.this$0, null), 3, null);
                this.label = 1;
                if (DelayKt.awaitCancellation(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(LearnRunner learnRunner) {
            LearnDistillKt.evaluate(learnRunner);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.proactive.LearnRunner$watch$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: LearnRunner.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.proactive.LearnRunner$watch$2$2", f = "LearnRunner.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {})
        static final class C02132 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ LearnRunner this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02132(LearnRunner learnRunner, Continuation<? super C02132> continuation) {
                super(2, continuation);
                this.this$0 = learnRunner;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02132(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C02132) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<LearnBuffer.Summary> state = this.this$0.getBuffer().getState();
                    final LearnRunner learnRunner = this.this$0;
                    this.label = 1;
                    if (state.collect(new FlowCollector() { // from class: com.wangzan101.mika.proactive.LearnRunner.watch.2.2.1
                        public final Object emit(LearnBuffer.Summary summary, Continuation<? super Unit> continuation) {
                            LearnDistillKt.evaluate(learnRunner);
                            return Unit.INSTANCE;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((LearnBuffer.Summary) obj2, (Continuation<? super Unit>) continuation);
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.proactive.LearnRunner$watch$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: LearnRunner.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.proactive.LearnRunner$watch$2$3", f = "LearnRunner.kt", i = {}, l = {184}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ StateFlow<Boolean> $locked;
            int label;
            final /* synthetic */ LearnRunner this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(StateFlow<Boolean> stateFlow, LearnRunner learnRunner, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$locked = stateFlow;
                this.this$0 = learnRunner;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$locked, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<Boolean> stateFlow = this.$locked;
                    final LearnRunner learnRunner = this.this$0;
                    this.label = 1;
                    if (stateFlow.collect(new FlowCollector() { // from class: com.wangzan101.mika.proactive.LearnRunner.watch.2.3.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                            LearnDistillKt.evaluate(learnRunner);
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.proactive.LearnRunner$watch$2$4, reason: invalid class name */
        /* JADX INFO: compiled from: LearnRunner.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.proactive.LearnRunner$watch$2$4", f = "LearnRunner.kt", i = {}, l = {186}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ StateFlow<Boolean> $locked;
            int label;
            final /* synthetic */ LearnRunner this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(StateFlow<Boolean> stateFlow, LearnRunner learnRunner, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.$locked = stateFlow;
                this.this$0 = learnRunner;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass4(this.$locked, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<Boolean> stateFlow = this.$locked;
                    final LearnRunner learnRunner = this.this$0;
                    this.label = 1;
                    if (stateFlow.collect(new FlowCollector() { // from class: com.wangzan101.mika.proactive.LearnRunner.watch.2.4.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                            LearnJournalOpsKt.tendJournal(learnRunner);
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.proactive.LearnRunner$watch$2$5, reason: invalid class name */
        /* JADX INFO: compiled from: LearnRunner.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.proactive.LearnRunner$watch$2$5", f = "LearnRunner.kt", i = {}, l = {187}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ LearnRunner this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass5(LearnRunner learnRunner, Continuation<? super AnonymousClass5> continuation) {
                super(2, continuation);
                this.this$0 = learnRunner;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass5(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<Boolean> busy = this.this$0.getHooks().getBusy();
                    final LearnRunner learnRunner = this.this$0;
                    this.label = 1;
                    if (busy.collect(new FlowCollector() { // from class: com.wangzan101.mika.proactive.LearnRunner.watch.2.5.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                            LearnDistillKt.evaluate(learnRunner);
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void capture$default(LearnRunner learnRunner, NoticeRecord noticeRecord, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        learnRunner.capture(noticeRecord, list);
    }

    public final void capture(NoticeRecord record, List<NoticeMessage> newMessages) {
        Intrinsics.checkNotNullParameter(record, "record");
        Intrinsics.checkNotNullParameter(newMessages, "newMessages");
        if (!this.on.invoke().booleanValue() || this.suspended.invoke().booleanValue() || this.consent.invoke() == null || !this.eligible.invoke(record.getPackageName()).booleanValue()) {
            return;
        }
        if (this.digest.invoke().booleanValue()) {
            record$app_release(record);
        }
        if (this.buffer.capture(record, newMessages)) {
            LearnPoolOpsKt.bump(this, record.getPackageName(), new Function1() { // from class: com.wangzan101.mika.proactive.LearnRunner$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LearnRunner.capture$lambda$5((LearnFeed) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LearnFeed capture$lambda$5(LearnFeed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((254 & 1) != 0 ? it.captured : it.getCaptured() + 1, (254 & 2) != 0 ? it.distilled : 0, (254 & 4) != 0 ? it.batches : 0, (254 & 8) != 0 ? it.failed : 0, (254 & 16) != 0 ? it.accepted : 0, (254 & 32) != 0 ? it.dropped : null, (254 & 64) != 0 ? it.contactsAccepted : 0, (254 & 128) != 0 ? it.contactDropped : null);
    }

    public final void dropLive(String key, String packageName, long sinceMs) {
        boolean z;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (Intrinsics.areEqual(this.notesApp, packageName)) {
            z = true;
        } else {
            List<LearnEvent> listSending = this.buffer.sending();
            if (!(listSending instanceof Collection) || !listSending.isEmpty()) {
                Iterator<T> it = listSending.iterator();
                while (true) {
                    if (it.hasNext()) {
                        LearnEvent learnEvent = (LearnEvent) it.next();
                        if (Intrinsics.areEqual(learnEvent.getKey(), key) && learnEvent.getPostedAtMs() >= sinceMs) {
                            z = true;
                        }
                    }
                }
            }
            z = false;
        }
        if (z) {
            LearnPoolOpsKt.stopRequest(this);
        }
        this.buffer.forgetKey(key, sinceMs);
        if (this.on.invoke().booleanValue() && this.digest.invoke().booleanValue()) {
            String strIdOf = NoticeDedup.INSTANCE.idOf(key);
            String str = MARK_KEY + strIdOf + KEY_SINCE + sinceMs;
            NoticeJournal noticeJournalLoadedJournal = LearnJournalOpsKt.loadedJournal(this);
            if (noticeJournalLoadedJournal == null) {
                LearnPurges learnPurges = this.purges;
                learnPurges.setJournalPurges(SetsKt.plus(learnPurges.getJournalPurges(), str));
            } else if (noticeJournalLoadedJournal.removeKey(strIdOf, sinceMs, sinceMs + 60000)) {
                LearnPurges learnPurges2 = this.purges;
                learnPurges2.setJournalPurges(SetsKt.plus(learnPurges2.getJournalPurges(), str));
                this.journalPurgesApplied = SetsKt.plus(this.journalPurgesApplied, str);
                LearnJournalOpsKt.saveJournal(this);
            }
        }
        if (!z || this.host == null) {
            return;
        }
        LearnDistillKt.evaluate(this);
    }

    public final Pair<String, Long> keyIn$app_release(String mark) {
        Intrinsics.checkNotNullParameter(mark, "mark");
        if (!StringsKt.startsWith$default(mark, MARK_KEY, false, 2, (Object) null)) {
            return null;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.removePrefix(mark, (CharSequence) MARK_KEY), new String[]{KEY_SINCE}, false, 0, 6, (Object) null);
        String str = (String) CollectionsKt.getOrNull(listSplit$default, 1);
        Long longOrNull = str != null ? StringsKt.toLongOrNull(str) : null;
        if (listSplit$default.size() != 2 || ((CharSequence) listSplit$default.get(0)).length() <= 0 || longOrNull == null) {
            return null;
        }
        return TuplesKt.to(listSplit$default.get(0), longOrNull);
    }

    public final void record$app_release(NoticeRecord record) {
        int iAdd;
        Intrinsics.checkNotNullParameter(record, "record");
        NoticeJournal noticeJournalLoadedJournal = LearnJournalOpsKt.loadedJournal(this);
        if (noticeJournalLoadedJournal == null || (iAdd = noticeJournalLoadedJournal.add(record)) == 0) {
            return;
        }
        int i = this.journalUnsaved + iAdd;
        this.journalUnsaved = i;
        if (i >= 20) {
            LearnJournalOpsKt.saveJournal(this);
        } else {
            LearnPoolOpsKt.publish(this, this.status);
        }
    }

    public final void removed(String key, int reason) {
        TopicPool topicPoolLoadedPool;
        Intrinsics.checkNotNullParameter(key, "key");
        LearnOutcome learnOutcomeOutcomeOf = INSTANCE.outcomeOf(reason);
        Set<String> setOutcome = this.buffer.outcome(key, learnOutcomeOutcomeOf);
        if (setOutcome.isEmpty() || (topicPoolLoadedPool = LearnPoolOpsKt.loadedPool(this)) == null || !topicPoolLoadedPool.addOutcome(setOutcome, learnOutcomeOutcomeOf, this.sensitive.invoke().booleanValue())) {
            return;
        }
        LearnPoolOpsKt.save(this, topicPoolLoadedPool);
    }

    public final void forgetApps(Set<String> packages) {
        Intrinsics.checkNotNullParameter(packages, "packages");
        if (!packages.isEmpty()) {
            if (this.on.invoke().booleanValue() && this.digest.invoke().booleanValue()) {
                LearnJournalOpsKt.journalRemove(this, packages);
            }
            LearnTopicOpsKt.digestRemove(this, packages, true);
        }
        poke();
    }

    public final void poke() {
        LearnEvent learnEvent = (LearnEvent) CollectionsKt.firstOrNull((List) this.buffer.sending());
        String packageName = learnEvent != null ? learnEvent.getPackageName() : null;
        if (packageName != null && (!this.on.invoke().booleanValue() || !this.eligible.invoke(packageName).booleanValue())) {
            LearnPoolOpsKt.stopRequest(this);
        }
        String str = this.notesApp;
        if (str != null && (!this.on.invoke().booleanValue() || !this.digest.invoke().booleanValue() || !this.eligible.invoke(str).booleanValue())) {
            LearnPoolOpsKt.stopRequest(this);
        }
        if ((this.dayInFlight != null || this.spanInFlight != null) && (!this.on.invoke().booleanValue() || !this.digest.invoke().booleanValue())) {
            LearnPoolOpsKt.stopRequest(this);
        }
        this.buffer.purge(this.eligible);
        if (!this.on.invoke().booleanValue() || !this.digest.invoke().booleanValue()) {
            LearnJournalOpsKt.dropJournal(this);
        }
        if (this.host != null) {
            LearnDistillKt.evaluate(this);
        } else {
            LearnPoolOpsKt.publish(this, this.on.invoke().booleanValue() ? LearnStatus.Paused : LearnStatus.Off);
        }
    }

    public final void budgetChanged() {
        this.budgetOutDay = null;
        poke();
    }

    public final void clear() {
        LearnPoolOpsKt.stopRequest(this);
        this.buffer.clear();
        LearnJournalOpsKt.dropJournal(this);
        this.todayWanted = false;
        this.weekWanted = false;
        this.monthWanted = false;
        this.feed.clear();
        this.lastDistilledAtMs = null;
        this.failures = 0;
        this.holdUntilMs = 0L;
        LearnPoolOpsKt.publish(this, this.on.invoke().booleanValue() ? LearnStatus.Paused : LearnStatus.Off);
    }

    public final void open() {
        Set<String> set;
        List<ObservedTopic> listAll;
        this.holdUntilMs = 0L;
        TopicPool topicPoolLoadedPool = LearnPoolOpsKt.loadedPool(this);
        if (topicPoolLoadedPool != null) {
            Set<String> setMaintain = topicPoolLoadedPool.maintain(this.clock.invoke().longValue());
            if (!setMaintain.isEmpty()) {
                this.buffer.forgetTopics(setMaintain);
                LearnPoolOpsKt.save(this, topicPoolLoadedPool);
            } else {
                this.topicsFlow.setValue(topicPoolLoadedPool.all());
                this.topicsBlockedFlow.setValue(Integer.valueOf(topicPoolLoadedPool.getBlockedCount()));
            }
        }
        ContactPool contactPoolLoadedContacts = LearnPoolOpsKt.loadedContacts(this);
        if (contactPoolLoadedContacts != null) {
            long jLongValue = this.clock.invoke().longValue();
            if (topicPoolLoadedPool == null || (listAll = topicPoolLoadedPool.all()) == null) {
                set = null;
            } else {
                List<ObservedTopic> list = listAll;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ObservedTopic) it.next()).getId());
                }
                set = CollectionsKt.toSet(arrayList);
            }
            if (contactPoolLoadedContacts.maintain(jLongValue, set)) {
                LearnPoolOpsKt.saveContacts(this, contactPoolLoadedContacts);
            }
        }
        LearnDigestOpsKt.freshDigest(this);
        if (this.on.invoke().booleanValue() && this.digest.invoke().booleanValue()) {
            LearnJournalOpsKt.loadedJournal(this);
        }
        if (topicPoolLoadedPool == null) {
            LearnPoolOpsKt.publish(this, LearnStatus.StoreUnavailable);
        } else if (this.host != null) {
            LearnDistillKt.evaluate(this);
        }
    }

    /* JADX INFO: compiled from: LearnRunner.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0004\u001b\u001c\u001d\u001eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/proactive/LearnRunner$Companion;", "", "<init>", "()V", "PURGE_SENSITIVE", "", "MARK_ALL", "MARK_TOPIC", "MARK_CONTACT", "MARK_KEY", "KEY_SINCE", "LIVE_WINDOW_MS", "", "MARK_MERGE", "MERGE_INTO", "MARK_NOTE", "MARK_DAY", "MARK_WEEK", "MARK_MONTH", "AUTO_SPANS_MAX", "", "OBSERVED_TOPICS", "OBSERVED_PEOPLE", "JOURNAL_FLUSH_EVERY", "outcomeOf", "Lcom/wangzan101/mika/core/proactive/LearnOutcome;", HelperHandoff.KEY_REASON, "NoContacts", "NoDigest", "NoJournal", "MemoryPurges", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: compiled from: LearnRunner.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/proactive/LearnRunner$Companion$NoContacts;", "Lcom/wangzan101/mika/proactive/ContactPoolStore;", "<init>", "()V", "load", "Lcom/wangzan101/mika/core/proactive/ContactPoolData;", "save", "", McpCategory.DATA, "dropBroken", "wipe", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class NoContacts implements ContactPoolStore {
            public static final int $stable = 0;
            public static final NoContacts INSTANCE = new NoContacts();

            @Override // com.wangzan101.mika.proactive.ContactPoolStore
            public void dropBroken() {
            }

            @Override // com.wangzan101.mika.proactive.ContactPoolStore
            public void save(ContactPoolData data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // com.wangzan101.mika.proactive.ContactPoolStore
            public void wipe() {
            }

            private NoContacts() {
            }

            @Override // com.wangzan101.mika.proactive.ContactPoolStore
            public ContactPoolData load() {
                return new ContactPoolData(0, (List) null, (List) null, 7, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: LearnRunner.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/proactive/LearnRunner$Companion$NoDigest;", "Lcom/wangzan101/mika/proactive/DigestStore;", "<init>", "()V", "load", "Lcom/wangzan101/mika/core/proactive/DigestData;", "save", "", McpCategory.DATA, "wipe", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class NoDigest implements DigestStore {
            public static final int $stable = 0;
            public static final NoDigest INSTANCE = new NoDigest();

            @Override // com.wangzan101.mika.proactive.DigestStore
            public void save(DigestData data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // com.wangzan101.mika.proactive.DigestStore
            public void wipe() {
            }

            private NoDigest() {
            }

            @Override // com.wangzan101.mika.proactive.DigestStore
            public DigestData load() {
                return new DigestData(0, (List) null, (List) null, (List) null, (List) null, 31, (DefaultConstructorMarker) null);
            }
        }

        /* JADX INFO: compiled from: LearnRunner.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/proactive/LearnRunner$Companion$NoJournal;", "Lcom/wangzan101/mika/proactive/NoticeJournalStore;", "<init>", "()V", "load", "Lcom/wangzan101/mika/core/proactive/NoticeJournalData;", "save", "", McpCategory.DATA, "wipe", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class NoJournal implements NoticeJournalStore {
            public static final int $stable = 0;
            public static final NoJournal INSTANCE = new NoJournal();

            @Override // com.wangzan101.mika.proactive.NoticeJournalStore
            public NoticeJournalData load() {
                return null;
            }

            @Override // com.wangzan101.mika.proactive.NoticeJournalStore
            public void save(NoticeJournalData data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // com.wangzan101.mika.proactive.NoticeJournalStore
            public void wipe() {
            }

            private NoJournal() {
            }
        }

        /* JADX INFO: compiled from: LearnRunner.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/proactive/LearnRunner$Companion$MemoryPurges;", "Lcom/wangzan101/mika/proactive/LearnPurges;", "<init>", "()V", "topicPurges", "", "", "getTopicPurges", "()Ljava/util/Set;", "setTopicPurges", "(Ljava/util/Set;)V", "contactPurges", "getContactPurges", "setContactPurges", "digestPurges", "getDigestPurges", "setDigestPurges", "journalPurges", "getJournalPurges", "setJournalPurges", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class MemoryPurges implements LearnPurges {
            public static final int $stable = 8;
            private Set<String> topicPurges = SetsKt.emptySet();
            private Set<String> contactPurges = SetsKt.emptySet();
            private Set<String> digestPurges = SetsKt.emptySet();
            private Set<String> journalPurges = SetsKt.emptySet();

            @Override // com.wangzan101.mika.proactive.LearnPurges
            public void addToTopicsAndContacts(String str) {
                LearnPurges.DefaultImpls.addToTopicsAndContacts(this, str);
            }

            @Override // com.wangzan101.mika.proactive.LearnPurges
            public Set<String> getTopicPurges() {
                return this.topicPurges;
            }

            @Override // com.wangzan101.mika.proactive.LearnPurges
            public void setTopicPurges(Set<String> set) {
                Intrinsics.checkNotNullParameter(set, "<set-?>");
                this.topicPurges = set;
            }

            @Override // com.wangzan101.mika.proactive.LearnPurges
            public Set<String> getContactPurges() {
                return this.contactPurges;
            }

            @Override // com.wangzan101.mika.proactive.LearnPurges
            public void setContactPurges(Set<String> set) {
                Intrinsics.checkNotNullParameter(set, "<set-?>");
                this.contactPurges = set;
            }

            @Override // com.wangzan101.mika.proactive.LearnPurges
            public Set<String> getDigestPurges() {
                return this.digestPurges;
            }

            @Override // com.wangzan101.mika.proactive.LearnPurges
            public void setDigestPurges(Set<String> set) {
                Intrinsics.checkNotNullParameter(set, "<set-?>");
                this.digestPurges = set;
            }

            @Override // com.wangzan101.mika.proactive.LearnPurges
            public Set<String> getJournalPurges() {
                return this.journalPurges;
            }

            @Override // com.wangzan101.mika.proactive.LearnPurges
            public void setJournalPurges(Set<String> set) {
                Intrinsics.checkNotNullParameter(set, "<set-?>");
                this.journalPurges = set;
            }
        }

        public final LearnOutcome outcomeOf(int reason) {
            if (reason == 1) {
                return LearnOutcome.Opened;
            }
            if (reason == 2) {
                return LearnOutcome.Dismissed;
            }
            return LearnOutcome.None;
        }
    }
}
