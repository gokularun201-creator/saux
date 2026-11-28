package com.wangzan101.mika.core.safety.gate;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.CdpKeys;
import com.wangzan101.mika.core.screen.uistate.ElementContext;
import com.wangzan101.mika.core.screen.uistate.Hant;
import com.wangzan101.mika.core.screen.uistate.KeyCombo;
import com.wangzan101.mika.core.screen.uistate.KeyModifier;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.core.screen.uistate.PressKeys;
import com.wangzan101.mika.core.screen.uistate.ScreenDiagnosis;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.screen.uistate.WebInfo;
import com.wangzan101.mika.core.tool.ArgsKt;
import com.wangzan101.mika.task.TaskService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: IrreversibleDetector.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\f\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\"\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\t\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010Q\u001a\u00020R2\b\u0010S\u001a\u0004\u0018\u00010T2\u0006\u0010U\u001a\u00020VJ0\u0010W\u001a\u0004\u0018\u00010X2\b\u0010S\u001a\u0004\u0018\u00010T2\u0006\u0010U\u001a\u00020V2\b\u0010Y\u001a\u0004\u0018\u00010Z2\n\b\u0002\u0010[\u001a\u0004\u0018\u00010ZJ\u0012\u0010\\\u001a\u0004\u0018\u00010]2\u0006\u0010U\u001a\u00020VH\u0002J\u0010\u0010^\u001a\u00020R2\u0006\u0010U\u001a\u00020VH\u0002J&\u0010_\u001a\u0004\u0018\u00010X2\u0006\u0010U\u001a\u00020V2\b\u0010Y\u001a\u0004\u0018\u00010Z2\b\u0010`\u001a\u0004\u0018\u00010ZH\u0002J\u001a\u0010a\u001a\u0004\u0018\u00010X2\u0006\u0010\\\u001a\u00020]2\u0006\u0010`\u001a\u00020ZH\u0002J\u001a\u0010b\u001a\u00020R2\b\u0010c\u001a\u0004\u0018\u00010]2\u0006\u0010d\u001a\u00020]H\u0002J\u001e\u0010e\u001a\b\u0012\u0004\u0012\u00020f0\r2\u0006\u0010g\u001a\u00020f2\u0006\u0010`\u001a\u00020ZH\u0002J\u0014\u0010h\u001a\u0004\u0018\u00010X2\b\u0010`\u001a\u0004\u0018\u00010ZH\u0002J&\u0010i\u001a\u0004\u0018\u00010X2\u0006\u0010U\u001a\u00020V2\b\u0010Y\u001a\u0004\u0018\u00010Z2\b\u0010[\u001a\u0004\u0018\u00010ZH\u0002J&\u0010j\u001a\u0004\u0018\u00010X2\u0006\u0010U\u001a\u00020V2\b\u0010Y\u001a\u0004\u0018\u00010Z2\b\u0010[\u001a\u0004\u0018\u00010ZH\u0002J\u0010\u0010k\u001a\u0004\u0018\u00010\u00062\u0006\u0010`\u001a\u00020ZJ\u000e\u0010l\u001a\u00020R2\u0006\u0010`\u001a\u00020ZJ.\u0010m\u001a\u00020R2\b\u0010S\u001a\u0004\u0018\u00010T2\u0006\u0010U\u001a\u00020V2\b\u0010Y\u001a\u0004\u0018\u00010Z2\n\b\u0002\u0010[\u001a\u0004\u0018\u00010ZJ(\u0010n\u001a\u0004\u0018\u00010\u00072\u0006\u0010o\u001a\u00020\u00062\n\b\u0002\u0010p\u001a\u0004\u0018\u00010Z2\n\b\u0002\u0010q\u001a\u0004\u0018\u00010fJ\u0010\u0010r\u001a\u00020R2\u0006\u0010s\u001a\u00020\u0006H\u0002J\u0010\u0010t\u001a\u00020\u00062\u0006\u0010u\u001a\u00020\u0006H\u0002J\u0012\u0010v\u001a\u0004\u0018\u00010\u00072\u0006\u0010u\u001a\u00020\u0006H\u0002J\u001e\u0010w\u001a\b\u0012\u0004\u0012\u00020\u000b0x2\u0006\u0010y\u001a\u00020\u00062\u0006\u0010z\u001a\u00020\u0006H\u0002J \u0010{\u001a\u00020R2\u0006\u0010y\u001a\u00020\u00062\u0006\u0010z\u001a\u00020\u00062\u0006\u0010|\u001a\u00020\u000bH\u0002J\u001c\u0010}\u001a\u0004\u0018\u00010\u00072\u0006\u0010p\u001a\u00020Z2\b\u0010q\u001a\u0004\u0018\u00010fH\u0002J\u0016\u0010~\u001a\u00020R2\f\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020f0\rH\u0002J'\u0010\u0080\u0001\u001a\u00020\u00062\u0007\u0010\u0081\u0001\u001a\u00020f2\r\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020f0\rH\u0000¢\u0006\u0003\b\u0083\u0001J\u0012\u0010\u0084\u0001\u001a\u00020\u000b2\u0007\u0010\u0085\u0001\u001a\u00020fH\u0002J\u001a\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00072\u0007\u0010\u0087\u0001\u001a\u00020\u0006H\u0000¢\u0006\u0003\b\u0088\u0001J\u0018\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0007\u0010\u0087\u0001\u001a\u00020\u0006H\u0002J \u0010\u008a\u0001\u001a\u00020R2\u0007\u0010\u0085\u0001\u001a\u00020f2\u0006\u0010`\u001a\u00020ZH\u0000¢\u0006\u0003\b\u008b\u0001J\u001c\u0010\u008c\u0001\u001a\u0004\u0018\u00010X2\u0007\u0010\u0085\u0001\u001a\u00020f2\u0006\u0010`\u001a\u00020ZH\u0002J'\u0010\u008d\u0001\u001a\u0004\u0018\u00010X2\u0006\u0010U\u001a\u00020V2\b\u0010Y\u001a\u0004\u0018\u00010Z2\b\u0010[\u001a\u0004\u0018\u00010ZH\u0002J8\u0010\u008e\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020f\u0012\u0004\u0012\u00020Z0\u008f\u00010\r2\u0006\u0010U\u001a\u00020V2\b\u0010Y\u001a\u0004\u0018\u00010Z2\b\u0010[\u001a\u0004\u0018\u00010ZH\u0002J\u001c\u0010\u0090\u0001\u001a\u0004\u0018\u00010X2\u0006\u0010`\u001a\u00020Z2\u0007\u0010\u0091\u0001\u001a\u00020\u000bH\u0002J \u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020f0\r2\u0006\u0010`\u001a\u00020Z2\u0007\u0010\u0091\u0001\u001a\u00020\u000bH\u0002J%\u0010\u0093\u0001\u001a\u0004\u0018\u00010f2\u0006\u0010`\u001a\u00020Z2\u0007\u0010\u0094\u0001\u001a\u00020\u000b2\u0007\u0010\u0091\u0001\u001a\u00020\u000bH\u0002J \u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020f0\r2\u0007\u0010\u0085\u0001\u001a\u00020f2\u0006\u0010`\u001a\u00020ZH\u0002J0\u0010\u0096\u0001\u001a\u0004\u0018\u00010X2\u0006\u0010U\u001a\u00020V2\b\u0010Y\u001a\u0004\u0018\u00010Z2\b\u0010`\u001a\u0004\u0018\u00010Z2\u0007\u0010\u0097\u0001\u001a\u00020\u000bH\u0002J\u001c\u0010\u0098\u0001\u001a\u00020R2\u0007\u0010\u0085\u0001\u001a\u00020f2\b\u0010`\u001a\u0004\u0018\u00010ZH\u0002J\u0011\u0010\u0099\u0001\u001a\u00020R2\u0006\u0010o\u001a\u00020\u0006H\u0002J\u001d\u0010\u009a\u0001\u001a\u0004\u0018\u00010X2\u0006\u0010U\u001a\u00020V2\b\u0010`\u001a\u0004\u0018\u00010ZH\u0002J \u0010\u009b\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u008f\u00012\u0006\u0010U\u001a\u00020VH\u0002J\u0019\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u000b2\u0006\u0010U\u001a\u00020VH\u0002¢\u0006\u0003\u0010\u009c\u0001J\u0011\u0010u\u001a\u00020\u00062\u0007\u0010\u0085\u0001\u001a\u00020fH\u0002J!\u0010\u009d\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u008f\u00012\u0007\u0010\u0085\u0001\u001a\u00020fH\u0002J$\u0010\u009e\u0001\u001a\u00020R2\u0007\u0010\u0085\u0001\u001a\u00020f2\u0007\u0010\u0094\u0001\u001a\u00020\u000b2\u0007\u0010\u0091\u0001\u001a\u00020\u000bH\u0002J\u001b\u0010\u009f\u0001\u001a\u00020R2\u0007\u0010 \u0001\u001a\u00020f2\u0007\u0010¡\u0001\u001a\u00020fH\u0002J\u0012\u0010¢\u0001\u001a\u00020\u000b2\u0007\u0010\u0085\u0001\u001a\u00020fH\u0002J\u0012\u0010£\u0001\u001a\u00020\u000b2\u0007\u0010\u0085\u0001\u001a\u00020fH\u0002J\u0013\u0010¤\u0001\u001a\u00030¥\u00012\u0007\u0010\u0085\u0001\u001a\u00020fH\u0002J\u001d\u0010¦\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010§\u0001\u001a\u00020V2\u0007\u0010¨\u0001\u001a\u00020\u0006H\u0002J#\u0010©\u0001\u001a\u0004\u0018\u00010\u000b2\u0007\u0010§\u0001\u001a\u00020V2\u0007\u0010¨\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0003\u0010ª\u0001J\u001b\u0010«\u0001\u001a\u00020R2\u0007\u0010§\u0001\u001a\u00020V2\u0007\u0010¨\u0001\u001a\u00020\u0006H\u0002R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R#\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\r0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\tR\u000e\u0010\u0019\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R#\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\r0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\tR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0011R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0011R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0011R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0011R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0011R\u001d\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\tR\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0011R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0011R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0011R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0011R\u000e\u00104\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00105\u001a\b\u0012\u0004\u0012\u00020\u00060\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00108\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u0011R\u000e\u0010:\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00060\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00060\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00060\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00060@X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010G\u001a\b\u0012\u0004\u0012\u00020\u000b0@X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00060@X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010N\u001a\b\u0012\u0004\u0012\u00020\u000b0@X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00060@X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00060@X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006¬\u0001"}, d2 = {"Lcom/wangzan101/mika/core/safety/gate/IrreversibleDetector;", "", "<init>", "()V", "STRONG", "", "", "Lcom/wangzan101/mika/core/safety/gate/IrrevAction;", "getSTRONG", "()Ljava/util/Map;", "STRONG_MAX_LEN", "", "STATUS_PREFIXES", "", "", "STATUS_SUFFIXES", "getSTATUS_SUFFIXES", "()Ljava/util/List;", "EXACT_PAY", "getEXACT_PAY", "EXACT_PAY_PREFIXES", "RED_PACKET", "getRED_PACKET", "PREFIX_WORDS", "getPREFIX_WORDS", "PREFIX_SLACK", "PUNCT_WORDS", "getPUNCT_WORDS", "BOOKING_WORDS", "getBOOKING_WORDS", "BOOKING_PREFIXES", "SUBMIT_WORDS", "getSUBMIT_WORDS", "CONTACT_WORDS", "getCONTACT_WORDS", "CONTACT_PREFIXES", "APPLY_WORDS", "getAPPLY_WORDS", "CONTACT_ENGLISH", "getCONTACT_ENGLISH", "ENGLISH", "getENGLISH", "GENERIC", "getGENERIC", "AMOUNT", "Lkotlin/text/Regex;", "TOTAL_LABELS", "getTOTAL_LABELS", "PAY_SHEET_WORDS", "getPAY_SHEET_WORDS", "WEAK_PAY_SHEET_WORDS", "getWEAK_PAY_SHEET_WORDS", "PAYMENT_ADS", "ORDER_CONTEXT", "BOTTOM_REGION", "PAY_SHEET_ENGLISH", "EXCLUDED", "getEXCLUDED", "FINANCIAL_JOB", "JOB_ACTION_CUES", "JOB_PAYMENT_DETAILS", "RESOURCE_WORDS", "SEARCH_FIELD", "SEARCH_BUTTONS", "", "KEY_ENTER", "KEY_NUMPAD_ENTER", "KEY_DPAD_CENTER", "KEY_SPACE", "KEY_DEL", "KEY_FORWARD_DEL", "ACTIVATING_KEYS", "SWIPE_DELETE_MIN", "ROW_MIN_WIDTH", "ROW_MAX_HEIGHT", "CAROUSEL_MAX_HEIGHT", "FIELD_CLEAR_WORDS", "FIELD_NEAR", "SELECTION_KEYS", "SELECTION_ROLES", "OPTION_ROLES", "needsCheck", "", "target", "Lcom/wangzan101/mika/core/safety/gate/GateTarget;", "args", "Lkotlinx/serialization/json/JsonObject;", "classify", "Lcom/wangzan101/mika/core/safety/gate/Irreversible;", "snapshot", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "fresh", "combo", "Lcom/wangzan101/mika/core/screen/uistate/KeyCombo;", "atPoint", "comboHit", "s", "declaredHit", "sameCombo", "a", "b", "selectionTargets", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "focused", "dialogHit", "selectHit", "dragHit", "paymentPage", "hasPayableAmount", "unresolved", "matchName", "name", "screen", "hit", "contacts", "raw", "withoutFinancialJobTerms", "label", "strong", "occurrences", "Lkotlin/sequences/Sequence;", "t", "w", "actionAt", "i", "contextAction", "paySheet", "shown", "rowText", RootControl.KEY_START, "elements", "rowText$core", "top", "e", "matchResource", "id", "matchResource$core", "resourceWords", "editsField", "editsField$core", "elementHit", "tapHit", "tapTargets", "Lkotlin/Pair;", "rowHit", "y", "rowElements", MainScreenWatch.KEY_AT, "x", "withChildren", "enterHit", "key", "isSearch", "sendLike", "swipeHit", "horizontal", "(Lkotlinx/serialization/json/JsonObject;)Ljava/lang/Integer;", "center", "contains", "inside", "child", "parent", "height", "width", "area", "", "str", "o", "k", "num", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Integer;", "bool", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IrreversibleDetector {
    private static final int BOTTOM_REGION = 500;
    private static final int CAROUSEL_MAX_HEIGHT = 400;
    private static final int FIELD_NEAR = 80;
    private static final int KEY_DEL = 67;
    private static final int KEY_DPAD_CENTER = 23;
    private static final int KEY_FORWARD_DEL = 112;
    private static final int KEY_NUMPAD_ENTER = 160;
    private static final int PREFIX_SLACK = 4;
    private static final int ROW_MAX_HEIGHT = 150;
    private static final int ROW_MIN_WIDTH = 600;
    private static final int STRONG_MAX_LEN = 12;
    private static final int SWIPE_DELETE_MIN = 400;
    public static final IrreversibleDetector INSTANCE = new IrreversibleDetector();
    private static final Map<String, IrrevAction> STRONG = MapsKt.linkedMapOf(TuplesKt.to("支付", IrrevAction.pay), TuplesKt.to("付款", IrrevAction.pay), TuplesKt.to("转账", IrrevAction.pay), TuplesKt.to("删除", IrrevAction.delete), TuplesKt.to("撤回", IrrevAction.delete), TuplesKt.to("下单", IrrevAction.order), TuplesKt.to("购买", IrrevAction.order), TuplesKt.to("结算", IrrevAction.order), TuplesKt.to("结账", IrrevAction.order), TuplesKt.to("取消订单", IrrevAction.order), TuplesKt.to("确认收货", IrrevAction.order), TuplesKt.to("退款", IrrevAction.order), TuplesKt.to("转发", IrrevAction.send));
    private static final List<Character> STATUS_PREFIXES = CollectionsKt.listOf((Object[]) new Character[]{(char) 24453, (char) 24050});
    private static final List<String> STATUS_SUFFIXES = CollectionsKt.listOf((Object[]) new String[]{"成功", "记录", "售后", "明细", "方式", "列表", "中心", "入口", "码"});
    private static final List<String> EXACT_PAY = CollectionsKt.listOf((Object[]) new String[]{"收银台", "买单", "充值", "储值", "提现", "转出", "打赏", "缴费", "捐赠", "捐款"});
    private static final List<String> EXACT_PAY_PREFIXES = CollectionsKt.listOf((Object[]) new String[]{"", "立即", "确认", "去"});
    private static final List<String> RED_PACKET = CollectionsKt.listOf((Object[]) new String[]{"红包", "发红包", "塞钱进红包"});
    private static final Map<IrrevAction, List<String>> PREFIX_WORDS = MapsKt.linkedMapOf(TuplesKt.to(IrrevAction.send, CollectionsKt.listOf((Object[]) new String[]{"发送", "传送", "发布", "发表"})), TuplesKt.to(IrrevAction.delete, CollectionsKt.listOf((Object[]) new String[]{"清空", "移除", "注销", "退出群聊"})), TuplesKt.to(IrrevAction.order, CollectionsKt.listOf("提交订单")));
    private static final Map<IrrevAction, List<String>> PUNCT_WORDS = MapsKt.linkedMapOf(TuplesKt.to(IrrevAction.send, CollectionsKt.listOf((Object[]) new String[]{"评论", "回复"})));
    private static final List<String> BOOKING_WORDS = CollectionsKt.listOf((Object[]) new String[]{"预约", "报名"});
    private static final List<String> BOOKING_PREFIXES = CollectionsKt.listOf((Object[]) new String[]{"", "立即", "确认"});
    private static final List<String> SUBMIT_WORDS = CollectionsKt.listOf((Object[]) new String[]{"提交", "确认提交", "送出", "submit"});
    private static final List<String> CONTACT_WORDS = CollectionsKt.listOf((Object[]) new String[]{"沟通", "打招呼", "打个招呼", "发起聊天", "发起沟通", "联系ta", "联系他", "联系她", "联系对方", "投递", "投简历", "投递简历", "应聘"});
    private static final List<String> CONTACT_PREFIXES = CollectionsKt.listOf((Object[]) new String[]{"", "立即", "马上", "一键", "去"});
    private static final List<String> APPLY_WORDS = CollectionsKt.listOf((Object[]) new String[]{"立即申请", "一键申请", "申请职位", "申请岗位", "申请该职位"});
    private static final List<String> CONTACT_ENGLISH = CollectionsKt.listOf((Object[]) new String[]{"say hi", "say hello", "send greeting", "apply now", "easy apply", "quick apply", "apply for this job", "apply to this job", "submit application", "contact now", "contact recruiter", "contact employer", "contact seller", "contact host", "contact owner", "contact landlord", "contact agent"});
    private static final Map<String, IrrevAction> ENGLISH = MapsKt.linkedMapOf(TuplesKt.to("send", IrrevAction.send), TuplesKt.to("post", IrrevAction.send), TuplesKt.to(TaskService.KEY_REPLY, IrrevAction.send), TuplesKt.to("pay", IrrevAction.pay), TuplesKt.to("donate", IrrevAction.pay), TuplesKt.to("delete", IrrevAction.delete), TuplesKt.to("remove", IrrevAction.delete), TuplesKt.to("clear all", IrrevAction.delete), TuplesKt.to("place order", IrrevAction.order), TuplesKt.to("buy now", IrrevAction.order), TuplesKt.to("checkout", IrrevAction.order));
    private static final List<String> GENERIC = CollectionsKt.listOf((Object[]) new String[]{"确认", "确定", "ok", "完成", PageDialog.CONFIRM});
    private static final Regex AMOUNT = new Regex("[¥￥$＄]\\s*\\d|\\d+(\\.\\d+)?\\s*元");
    private static final List<String> TOTAL_LABELS = CollectionsKt.listOf((Object[]) new String[]{"合计", "实付", "应付", "总计"});
    private static final List<String> PAY_SHEET_WORDS = CollectionsKt.listOf((Object[]) new String[]{"支付方式", "付款方式", "支付宝", "银行卡", "收银台", "免密"});
    private static final List<String> WEAK_PAY_SHEET_WORDS = CollectionsKt.listOf((Object[]) new String[]{"余额", "密码", "指纹", "零钱"});
    private static final Regex PAYMENT_ADS = new Regex("支持[^\\s，,。]{0,8}?(?:付款|支付)|货到付款|先用后付|花呗|分期|付款方式说明");
    private static final List<String> ORDER_CONTEXT = CollectionsKt.listOf((Object[]) new String[]{"立即购买", "加入购物车", "立即下单"});
    private static final Regex PAY_SHEET_ENGLISH = new Regex("(?<![A-Za-z0-9_])(pay|payment|checkout total)(?![A-Za-z0-9_])", RegexOption.IGNORE_CASE);
    private static final List<String> EXCLUDED = CollectionsKt.listOf((Object[]) new String[]{"支付宝", "支付方式", "支付设置"});
    private static final Regex FINANCIAL_JOB = new Regex("(支付|付款|转账|结算)(?:产品(?:经理|总监)|(?:研发|开发|测试|运维)?工程师|架构师|运营(?:经理|专员)?|专员|会计)(?![\\p{L}\\p{N}])");
    private static final List<String> JOB_ACTION_CUES = CollectionsKt.listOf((Object[]) new String[]{"请", "确认", "确定", "立即", "马上", "现在", "去", "点击", "点此", "滑动", "继续", "完成", "一键", "同意", "提交", "给", "向", "为"});
    private static final List<String> JOB_PAYMENT_DETAILS = CollectionsKt.listOf((Object[]) new String[]{"工资", "薪资", "薪酬", "薪水", "费用", "服务费", "手续费", "劳务费", "报酬", "款项"});
    private static final Map<String, IrrevAction> RESOURCE_WORDS = MapsKt.mapOf(TuplesKt.to("send", IrrevAction.send), TuplesKt.to(TaskService.KEY_REPLY, IrrevAction.send), TuplesKt.to("pay", IrrevAction.pay), TuplesKt.to("delete", IrrevAction.delete), TuplesKt.to("remove", IrrevAction.delete), TuplesKt.to("checkout", IrrevAction.order));
    private static final List<String> SEARCH_FIELD = CollectionsKt.listOf((Object[]) new String[]{"search", "搜索", "搜寻"});
    private static final Set<String> SEARCH_BUTTONS = SetsKt.setOf((Object[]) new String[]{"搜索", "搜寻", "search"});
    private static final int KEY_ENTER = 66;
    private static final int KEY_SPACE = 62;
    private static final Set<Integer> ACTIVATING_KEYS = SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf(KEY_ENTER), 160, 23, Integer.valueOf(KEY_SPACE)});
    private static final Set<String> FIELD_CLEAR_WORDS = SetsKt.setOf((Object[]) new String[]{"清空", "清除", "清空输入", "清除输入", "清空搜索", "清除搜索", "清空内容", "清除内容", "clear", "cleartext", "clearsearch", "clearquery", "×", "✕", "x"});
    private static final Set<Integer> SELECTION_KEYS = SetsKt.setOf((Object[]) new Integer[]{19, 20, 21, 22, 122, 123, 92, 93});
    private static final Set<String> SELECTION_ROLES = SetsKt.setOf((Object[]) new String[]{"combobox", "listbox", "option", "radio", "radiogroup", "menu", "menubar", "menuitem", "menuitemradio", "menuitemcheckbox", "tree", "treeitem"});
    private static final Set<String> OPTION_ROLES = SetsKt.setOf((Object[]) new String[]{"option", "radio", "menuitem", "menuitemradio", "menuitemcheckbox", "treeitem"});

    /* JADX INFO: compiled from: IrreversibleDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GateTarget.values().length];
            try {
                iArr[GateTarget.Tap.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GateTarget.FileControl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GateTarget.Enter.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[GateTarget.Key.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[GateTarget.Swipe.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[GateTarget.Interact.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private IrreversibleDetector() {
    }

    public final Map<String, IrrevAction> getSTRONG() {
        return STRONG;
    }

    public final List<String> getSTATUS_SUFFIXES() {
        return STATUS_SUFFIXES;
    }

    public final List<String> getEXACT_PAY() {
        return EXACT_PAY;
    }

    public final List<String> getRED_PACKET() {
        return RED_PACKET;
    }

    public final Map<IrrevAction, List<String>> getPREFIX_WORDS() {
        return PREFIX_WORDS;
    }

    public final Map<IrrevAction, List<String>> getPUNCT_WORDS() {
        return PUNCT_WORDS;
    }

    public final List<String> getBOOKING_WORDS() {
        return BOOKING_WORDS;
    }

    public final List<String> getSUBMIT_WORDS() {
        return SUBMIT_WORDS;
    }

    public final List<String> getCONTACT_WORDS() {
        return CONTACT_WORDS;
    }

    public final List<String> getAPPLY_WORDS() {
        return APPLY_WORDS;
    }

    public final List<String> getCONTACT_ENGLISH() {
        return CONTACT_ENGLISH;
    }

    public final Map<String, IrrevAction> getENGLISH() {
        return ENGLISH;
    }

    public final List<String> getGENERIC() {
        return GENERIC;
    }

    public final List<String> getTOTAL_LABELS() {
        return TOTAL_LABELS;
    }

    public final List<String> getPAY_SHEET_WORDS() {
        return PAY_SHEET_WORDS;
    }

    public final List<String> getWEAK_PAY_SHEET_WORDS() {
        return WEAK_PAY_SHEET_WORDS;
    }

    public final List<String> getEXCLUDED() {
        return EXCLUDED;
    }

    public final boolean needsCheck(GateTarget target, JsonObject args) {
        Intrinsics.checkNotNullParameter(args, "args");
        switch (target == null ? -1 : WhenMappings.$EnumSwitchMapping$0[target.ordinal()]) {
            case -1:
                return false;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
            case 2:
                return true;
            case 3:
                return bool(args, "pressEnter") || atPoint(args);
            case 4:
                return CollectionsKt.contains(ACTIVATING_KEYS, key(args));
            case 5:
                return horizontal(args) != null;
            case 6:
                String str = str(args, "action");
                if (str == null) {
                    return false;
                }
                switch (str.hashCode()) {
                    case -1332085432:
                        if (str.equals("dialog")) {
                            return Intrinsics.areEqual(str(args, TaskService.EXTRA_ANSWER), "accept");
                        }
                        return false;
                    case -906021636:
                        return str.equals("select");
                    case 106079:
                        return str.equals("key") && combo(args) != null;
                    case 3091764:
                        return str.equals("drag");
                    default:
                        return false;
                }
        }
    }

    public static /* synthetic */ Irreversible classify$default(IrreversibleDetector irreversibleDetector, GateTarget gateTarget, JsonObject jsonObject, ScreenSnapshot screenSnapshot, ScreenSnapshot screenSnapshot2, int i, Object obj) {
        if ((i & 8) != 0) {
            screenSnapshot2 = null;
        }
        return irreversibleDetector.classify(gateTarget, jsonObject, screenSnapshot, screenSnapshot2);
    }

    public final Irreversible classify(GateTarget target, JsonObject args, ScreenSnapshot snapshot, ScreenSnapshot fresh) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (!needsCheck(target, args)) {
            return null;
        }
        switch (target == null ? -1 : WhenMappings.$EnumSwitchMapping$0[target.ordinal()]) {
            case -1:
                return null;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
            case 2:
                return tapHit(args, snapshot, fresh);
            case 3:
                Irreversible irreversibleTapHit = atPoint(args) ? tapHit(args, snapshot, fresh) : null;
                if (irreversibleTapHit != null) {
                    return irreversibleTapHit;
                }
                if (!bool(args, "pressEnter")) {
                    return null;
                }
                if (fresh == null) {
                    fresh = snapshot;
                }
                return enterHit(args, snapshot, fresh, KEY_ENTER);
            case 4:
                if (fresh == null) {
                    fresh = snapshot;
                }
                Integer numKey = key(args);
                Intrinsics.checkNotNull(numKey);
                return enterHit(args, snapshot, fresh, numKey.intValue());
            case 5:
                if (fresh != null) {
                    snapshot = fresh;
                }
                return swipeHit(args, snapshot);
            case 6:
                String str = str(args, "action");
                if (str != null) {
                    int iHashCode = str.hashCode();
                    if (iHashCode != -1332085432) {
                        if (iHashCode != -906021636) {
                            if (iHashCode == 106079 && str.equals("key")) {
                                if (fresh == null) {
                                    fresh = snapshot;
                                }
                                return comboHit(args, snapshot, fresh);
                            }
                        } else if (str.equals("select")) {
                            return selectHit(args, snapshot, fresh);
                        }
                    } else if (str.equals("dialog")) {
                        if (fresh != null) {
                            snapshot = fresh;
                        }
                        return dialogHit(snapshot);
                    }
                }
                return dragHit(args, snapshot, fresh);
        }
    }

    private final KeyCombo combo(JsonObject args) {
        String str = str(args, "key");
        if (str != null) {
            return CdpKeys.INSTANCE.parseCombo(str);
        }
        return null;
    }

    private final boolean atPoint(JsonObject args) {
        if (args.get("x") != null) {
            return true;
        }
        String str = str(args, "ref");
        return str != null && ArgsKt.getLOCATED_REF().matches(str);
    }

    private final Irreversible comboHit(JsonObject args, ScreenSnapshot snapshot, ScreenSnapshot s) {
        Object next;
        KeyCombo keyComboCombo = combo(args);
        Intrinsics.checkNotNull(keyComboCombo);
        int androidKeyCode = keyComboCombo.getKey().getAndroidKeyCode();
        if (androidKeyCode == KEY_SPACE || androidKeyCode == KEY_ENTER) {
            return enterHit(args, snapshot, s, androidKeyCode);
        }
        if (s != null) {
            snapshot = s;
        } else if (snapshot == null) {
            return null;
        }
        Iterator<T> it = snapshot.getElements().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((UiElement) next).getFocused());
        UiElement uiElement = (UiElement) next;
        boolean z = true;
        if (uiElement != null && uiElement.getEditable()) {
            return null;
        }
        if (SELECTION_KEYS.contains(Integer.valueOf(androidKeyCode))) {
            if (uiElement == null) {
                return null;
            }
            if (!SELECTION_ROLES.contains(uiElement.getRole())) {
                uiElement = null;
            }
            if (uiElement != null) {
                return comboHit$selection(snapshot, uiElement);
            }
            return null;
        }
        boolean z2 = androidKeyCode == KEY_DEL || androidKeyCode == KEY_FORWARD_DEL;
        boolean z3 = (keyComboCombo.getKey().getText() == null || Intrinsics.areEqual(keyComboCombo.getKey().getText(), StringUtils.SPACE)) ? false : true;
        if (!z2 && !z3) {
            return null;
        }
        if (!z3) {
            z = false;
            break;
        }
        List<KeyModifier> modifiers = keyComboCombo.getModifiers();
        if (!(modifiers instanceof Collection) || !modifiers.isEmpty()) {
            Iterator<T> it2 = modifiers.iterator();
            while (it2.hasNext()) {
                if (((KeyModifier) it2.next()) != KeyModifier.Shift) {
                    z = false;
                    break;
                }
            }
        }
        if (uiElement != null) {
            Irreversible irreversibleComboHit$selection = (z && SELECTION_ROLES.contains(uiElement.getRole())) ? comboHit$selection(snapshot, uiElement) : elementHit(uiElement, snapshot);
            return irreversibleComboHit$selection == null ? declaredHit(keyComboCombo, snapshot) : irreversibleComboHit$selection;
        }
        if (z2) {
            return new Irreversible(IrrevAction.delete, keyComboCombo.getKey().getKey() + ":焦点不明");
        }
        return declaredHit(keyComboCombo, snapshot);
    }

    private static final Irreversible comboHit$selection(ScreenSnapshot screenSnapshot, UiElement uiElement) throws IOException {
        Iterator<T> it = INSTANCE.selectionTargets(uiElement, screenSnapshot).iterator();
        while (it.hasNext()) {
            Irreversible irreversibleElementHit = INSTANCE.elementHit((UiElement) it.next(), screenSnapshot);
            if (irreversibleElementHit != null) {
                return irreversibleElementHit;
            }
        }
        return null;
    }

    private final Irreversible declaredHit(KeyCombo combo, ScreenSnapshot s) throws IOException {
        List<UiElement> elements = s.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            List<String> keyShortcuts = ((UiElement) obj).getKeyShortcuts();
            if (!(keyShortcuts instanceof Collection) || !keyShortcuts.isEmpty()) {
                Iterator<T> it = keyShortcuts.iterator();
                while (it.hasNext()) {
                    if (INSTANCE.sameCombo(CdpKeys.INSTANCE.parseCombo((String) it.next()), combo)) {
                        arrayList.add(obj);
                        break;
                    }
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Irreversible irreversibleElementHit = INSTANCE.elementHit((UiElement) it2.next(), s);
            if (irreversibleElementHit != null) {
                return irreversibleElementHit;
            }
        }
        return null;
    }

    private final boolean sameCombo(KeyCombo a, KeyCombo b) {
        return a != null && Intrinsics.areEqual(a.getKey().getCode(), b.getKey().getCode()) && Intrinsics.areEqual(CollectionsKt.toSet(a.getModifiers()), CollectionsKt.toSet(b.getModifiers()));
    }

    private final List<UiElement> selectionTargets(UiElement focused, ScreenSnapshot s) {
        ArrayList arrayListEmptyList;
        List<UiElement> elements = s.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            UiElement uiElement = (UiElement) obj;
            if (uiElement != focused && OPTION_ROLES.contains(uiElement.getRole()) && INSTANCE.inside(uiElement, focused)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (!OPTION_ROLES.contains(focused.getRole())) {
            arrayListEmptyList = CollectionsKt.emptyList();
        } else {
            List<UiElement> elements2 = s.getElements();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : elements2) {
                UiElement uiElement2 = (UiElement) obj2;
                if (uiElement2 != focused && Intrinsics.areEqual(uiElement2.getRole(), focused.getRole())) {
                    arrayList3.add(obj2);
                }
            }
            arrayListEmptyList = arrayList3;
        }
        return CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOf(focused), (Iterable) arrayList2), (Iterable) arrayListEmptyList);
    }

    private final Irreversible dialogHit(ScreenSnapshot s) throws IOException {
        WebInfo web;
        PageDialog dialog;
        String message;
        String string;
        if (s != null && (web = s.getWeb()) != null && (dialog = web.getDialog()) != null && (message = dialog.getMessage()) != null && (string = StringsKt.trim((CharSequence) message).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                IrrevAction irrevActionMatchName$default = matchName$default(this, string, s, null, 4, null);
                if (irrevActionMatchName$default == null) {
                    Iterator<T> it = new Regex("[\\s，,。.！!？?：:；;]+").split(string, 0).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            irrevActionMatchName$default = null;
                            break;
                        }
                        IrrevAction irrevActionStrong = INSTANCE.strong((String) it.next());
                        if (irrevActionStrong != null) {
                            irrevActionMatchName$default = irrevActionStrong;
                            break;
                        }
                    }
                    if (irrevActionMatchName$default == null) {
                        return null;
                    }
                }
                return new Irreversible(irrevActionMatchName$default, "dialog:" + StringsKt.take(string, 40));
            }
        }
        return null;
    }

    private final Irreversible selectHit(JsonObject args, ScreenSnapshot snapshot, ScreenSnapshot fresh) throws IOException {
        Irreversible irreversibleTapHit = tapHit(args, snapshot, fresh);
        if (irreversibleTapHit != null) {
            return irreversibleTapHit;
        }
        String str = str(args, "option");
        if (str == null) {
            return null;
        }
        IrrevAction irrevActionMatchName$default = matchName$default(this, str, fresh == null ? snapshot : fresh, null, 4, null);
        if (irrevActionMatchName$default != null) {
            return new Irreversible(irrevActionMatchName$default, "option:" + StringsKt.trim((CharSequence) str).toString());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0040  */
    /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
    private final Irreversible dragHit(JsonObject args, ScreenSnapshot snapshot, ScreenSnapshot fresh) throws IOException {
        Irreversible irreversibleTapHit;
        Iterator it = CollectionsKt.listOf((Object[]) new JsonObject[]{dragHit$end(args, "ref", "x", "y"), dragHit$end(args, "toRef", "toX", "toY")}).iterator();
        while (it.hasNext()) {
            irreversibleTapHit = INSTANCE.tapHit((JsonObject) it.next(), snapshot, fresh);
            if (irreversibleTapHit != null) {
                if (irreversibleTapHit != null) {
                    return Irreversible.copy$default(irreversibleTapHit, null, "drag:" + irreversibleTapHit.getMatched(), 1, null);
                }
                return null;
            }
        }
        irreversibleTapHit = null;
        if (irreversibleTapHit != null) {
            return Irreversible.copy$default(irreversibleTapHit, null, "drag:" + irreversibleTapHit.getMatched(), 1, null);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:? A[LOOP:2: B:23:0x0081->B:53:?, LOOP_END, SYNTHETIC] */
    public final String paymentPage(ScreenSnapshot s) {
        Intrinsics.checkNotNullParameter(s, "s");
        ScreenDiagnosis screenDiagnosis = ScreenDiagnosis.INSTANCE;
        List<UiElement> elements = s.getElements();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements, 10));
        Iterator<T> it = elements.iterator();
        while (it.hasNext()) {
            arrayList.add(((UiElement) it.next()).getName());
        }
        String strPaymentText = screenDiagnosis.paymentText(arrayList);
        if (strPaymentText != null) {
            return strPaymentText;
        }
        List<UiElement> elements2 = s.getElements();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : elements2) {
            UiElement uiElement = (UiElement) obj;
            if (!uiElement.getEditable() && !uiElement.getHint()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        ArrayList<UiElement> arrayList4 = arrayList3;
        if ((arrayList4 instanceof Collection) && arrayList4.isEmpty()) {
            return null;
        }
        for (UiElement uiElement2 : arrayList4) {
            List<String> list = TOTAL_LABELS;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (StringsKt.contains$default((CharSequence) Hant.INSTANCE.fold(uiElement2.getName()), (CharSequence) it2.next(), false, 2, (Object) null)) {
                        }
                    } else if (AMOUNT.containsMatchIn(INSTANCE.rowText$core(uiElement2, arrayList3))) {
                    }
                }
            } else if (AMOUNT.containsMatchIn(INSTANCE.rowText$core(uiElement2, arrayList3))) {
            }
            if (paySheet(arrayList3)) {
                return "payment sheet with an amount";
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d6 A[LOOP:2: B:39:0x00d0->B:41:0x00d6, LOOP_END] */
    public final boolean hasPayableAmount(ScreenSnapshot s) {
        ScreenDiagnosis screenDiagnosis;
        ArrayList arrayList;
        Iterator it;
        Intrinsics.checkNotNullParameter(s, "s");
        List<UiElement> elements = s.getElements();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : elements) {
            UiElement uiElement = (UiElement) obj;
            if (!uiElement.getEditable() && !uiElement.getHint()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        ArrayList<UiElement> arrayList4 = arrayList3;
        boolean z = arrayList4 instanceof Collection;
        if (z && arrayList4.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            if (AMOUNT.containsMatchIn(INSTANCE.rowText$core((UiElement) it2.next(), arrayList3))) {
                if (z && arrayList4.isEmpty()) {
                    screenDiagnosis = ScreenDiagnosis.INSTANCE;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
                    it = arrayList4.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((UiElement) it.next()).getName());
                    }
                    if (screenDiagnosis.paymentText(arrayList) != null) {
                    }
                } else {
                    for (UiElement uiElement2 : arrayList4) {
                        List<String> list = TOTAL_LABELS;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator<T> it3 = list.iterator();
                            while (it3.hasNext()) {
                                if (StringsKt.contains$default((CharSequence) Hant.INSTANCE.fold(uiElement2.getName()), (CharSequence) it3.next(), false, 2, (Object) null)) {
                                }
                            }
                        }
                    }
                    screenDiagnosis = ScreenDiagnosis.INSTANCE;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
                    it = arrayList4.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((UiElement) it.next()).getName());
                    }
                    if (screenDiagnosis.paymentText(arrayList) != null && !paySheet(arrayList3)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ boolean unresolved$default(IrreversibleDetector irreversibleDetector, GateTarget gateTarget, JsonObject jsonObject, ScreenSnapshot screenSnapshot, ScreenSnapshot screenSnapshot2, int i, Object obj) {
        if ((i & 8) != 0) {
            screenSnapshot2 = null;
        }
        return irreversibleDetector.unresolved(gateTarget, jsonObject, screenSnapshot, screenSnapshot2);
    }

    public final boolean unresolved(GateTarget target, JsonObject args, ScreenSnapshot snapshot, ScreenSnapshot fresh) {
        Intrinsics.checkNotNullParameter(args, "args");
        return target == GateTarget.Tap && tapTargets(args, snapshot, fresh).isEmpty();
    }

    public static /* synthetic */ IrrevAction matchName$default(IrreversibleDetector irreversibleDetector, String str, ScreenSnapshot screenSnapshot, UiElement uiElement, int i, Object obj) {
        if ((i & 2) != 0) {
            screenSnapshot = null;
        }
        if ((i & 4) != 0) {
            uiElement = null;
        }
        return irreversibleDetector.matchName(str, screenSnapshot, uiElement);
    }

    public final IrrevAction matchName(String name, ScreenSnapshot screen, UiElement hit) throws IOException {
        String strSubSequence;
        Character orNull;
        Intrinsics.checkNotNullParameter(name, "name");
        String string = StringsKt.trim((CharSequence) Hant.INSTANCE.fold(name)).toString();
        String str = string;
        if (str.length() == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!CharsKt.isWhitespace(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!SUBMIT_WORDS.contains(lowerCase) && !contacts(string)) {
            if (RED_PACKET.contains(lowerCase)) {
                return IrrevAction.pay;
            }
            List<String> list = EXACT_PAY;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (String str2 : list) {
                    List<String> list2 = EXACT_PAY_PREFIXES;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.areEqual(lowerCase, ((String) it.next()) + str2)) {
                                return IrrevAction.pay;
                            }
                        }
                    }
                }
            }
            IrrevAction irrevActionStrong = strong(string);
            if (irrevActionStrong != null) {
                return irrevActionStrong;
            }
            for (Map.Entry<IrrevAction, List<String>> entry : PREFIX_WORDS.entrySet()) {
                IrrevAction key = entry.getKey();
                for (String str3 : entry.getValue()) {
                    if (StringsKt.startsWith$default(lowerCase, str3, false, 2, (Object) null) && lowerCase.length() <= str3.length() + 4) {
                        return key;
                    }
                }
            }
            for (Map.Entry<IrrevAction, List<String>> entry2 : PUNCT_WORDS.entrySet()) {
                IrrevAction key2 = entry2.getKey();
                for (String str4 : entry2.getValue()) {
                    if (StringsKt.startsWith$default(lowerCase, str4, false, 2, (Object) null)) {
                        String strDrop = StringsKt.drop(lowerCase, str4.length());
                        for (int i2 = 0; i2 < strDrop.length(); i2++) {
                            if (!Character.isLetterOrDigit(strDrop.charAt(i2))) {
                            }
                        }
                        return key2;
                    }
                }
            }
            List<String> list3 = BOOKING_WORDS;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                for (String str5 : list3) {
                    List<String> list4 = BOOKING_PREFIXES;
                    if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                        Iterator<T> it2 = list4.iterator();
                        while (it2.hasNext()) {
                            if (Intrinsics.areEqual(lowerCase, ((String) it2.next()) + str5)) {
                                return IrrevAction.order;
                            }
                        }
                    }
                }
            }
            String lowerCase2 = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            for (Map.Entry<String, IrrevAction> entry3 : ENGLISH.entrySet()) {
                String key3 = entry3.getKey();
                IrrevAction value = entry3.getValue();
                if (StringsKt.startsWith$default(lowerCase2, key3, false, 2, (Object) null) && ((orNull = StringsKt.getOrNull(lowerCase2, key3.length())) == null || !Character.isLetter(orNull.charValue()))) {
                    return value;
                }
            }
            if (screen != null) {
                List<String> list5 = GENERIC;
                String str6 = lowerCase;
                int length = str6.length() - 1;
                if (length < 0) {
                    break;
                }
                while (true) {
                    int i3 = length - 1;
                    if (Character.isLetterOrDigit(str6.charAt(length))) {
                        strSubSequence = str6.subSequence(0, length + 1);
                        break;
                    }
                    if (i3 < 0) {
                        break;
                    }
                    length = i3;
                }
                if (list5.contains(strSubSequence.toString())) {
                    return contextAction(screen, hit);
                }
            }
            return null;
        }
        return IrrevAction.submit;
    }

    private final String withoutFinancialJobTerms(final String label) {
        String str = label;
        return AMOUNT.containsMatchIn(str) ? label : FINANCIAL_JOB.replace(str, new Function1() { // from class: com.wangzan101.mika.core.safety.gate.IrreversibleDetector$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IrreversibleDetector.withoutFinancialJobTerms$lambda$48(label, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:? A[LOOP:2: B:33:0x00b5->B:47:?, LOOP_END, SYNTHETIC] */
    public static final CharSequence withoutFinancialJobTerms$lambda$48(String str, MatchResult match) throws IOException {
        String strSubstring;
        List<String> list;
        Iterator<T> it;
        Intrinsics.checkNotNullParameter(match, "match");
        String strSubstring2 = str.substring(0, match.getRange().getFirst());
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String str2 = strSubstring2;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str2.length(); i++) {
            char cCharAt = str2.charAt(i);
            if (!CharsKt.isWhitespace(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        String strSubstring3 = str.substring(match.getRange().getLast() + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        int length = strSubstring3.length();
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                if (Character.isLetterOrDigit(strSubstring3.charAt(i2))) {
                    strSubstring = strSubstring3.substring(i2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    break;
                }
                i2++;
            } else {
                strSubstring = "";
                break;
            }
        }
        List<String> list2 = JOB_ACTION_CUES;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            list = JOB_PAYMENT_DETAILS;
            if (list instanceof Collection) {
                it = list.iterator();
                while (it.hasNext()) {
                    if (StringsKt.startsWith$default(strSubstring, (String) it.next(), false, 2, (Object) null)) {
                    }
                }
            } else {
                it = list.iterator();
                while (it.hasNext()) {
                    if (StringsKt.startsWith$default(strSubstring, (String) it.next(), false, 2, (Object) null)) {
                    }
                }
            }
            return StringsKt.drop(match.getValue(), match.getGroupValues().get(1).length());
        }
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            if (StringsKt.contains$default((CharSequence) string, (CharSequence) it2.next(), false, 2, (Object) null)) {
            }
        }
        list = JOB_PAYMENT_DETAILS;
        if ((list instanceof Collection) || !list.isEmpty()) {
            it = list.iterator();
            while (it.hasNext()) {
                if (StringsKt.startsWith$default(strSubstring, (String) it.next(), false, 2, (Object) null)) {
                }
            }
        }
        return StringsKt.drop(match.getValue(), match.getGroupValues().get(1).length());
        return match.getValue();
    }

    private final IrrevAction strong(String label) throws IOException {
        String strWithoutFinancialJobTerms = withoutFinancialJobTerms(Hant.INSTANCE.fold(label));
        Iterator it = CollectionsKt.plus((Collection) CollectionsKt.listOf(strWithoutFinancialJobTerms), (Iterable) new Regex("\\s+").split(strWithoutFinancialJobTerms, 0)).iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                return null;
            }
            String str = (String) it.next();
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (!CharsKt.isWhitespace(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String strReplace = PAYMENT_ADS.replace(sb.toString(), "");
            Iterator<T> it2 = EXCLUDED.iterator();
            String strReplace$default = strReplace;
            while (it2.hasNext()) {
                strReplace$default = StringsKt.replace$default(strReplace$default, (String) it2.next(), "", false, 4, (Object) null);
            }
            if (strReplace$default.length() != 0 && strReplace$default.length() <= 12) {
                for (Object obj2 : STRONG.entrySet()) {
                    String str2 = (String) ((Map.Entry) obj2).getKey();
                    Iterator<Integer> it3 = INSTANCE.occurrences(strReplace$default, str2).iterator();
                    while (it3.hasNext()) {
                        if (INSTANCE.actionAt(strReplace$default, str2, it3.next().intValue())) {
                            obj = obj2;
                            break;
                        }
                    }
                }
                Map.Entry entry = (Map.Entry) obj;
                if (entry != null) {
                    return (IrrevAction) entry.getValue();
                }
            }
        }
    }

    private final Sequence<Integer> occurrences(final String t, final String w) {
        Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) t, w, 0, false, 6, (Object) null));
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        return SequencesKt.generateSequence(numValueOf, (Function1<? super Integer, ? extends Integer>) new Function1() { // from class: com.wangzan101.mika.core.safety.gate.IrreversibleDetector$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IrreversibleDetector.occurrences$lambda$56(t, w, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer occurrences$lambda$56(String str, String str2, int i) {
        Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) str, str2, i + 1, false, 4, (Object) null));
        if (numValueOf.intValue() >= 0) {
            return numValueOf;
        }
        return null;
    }

    private final boolean actionAt(String t, String w, int i) {
        String strSubstring;
        if (i > 0 && STATUS_PREFIXES.contains(Character.valueOf(t.charAt(i - 1)))) {
            return false;
        }
        String strSubstring2 = t.substring(i + w.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        int length = strSubstring2.length();
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                if (Character.isLetterOrDigit(strSubstring2.charAt(i2))) {
                    strSubstring = strSubstring2.substring(i2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    break;
                }
                i2++;
            } else {
                strSubstring = "";
                break;
            }
        }
        List<String> list = STATUS_SUFFIXES;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (StringsKt.startsWith$default(strSubstring, (String) it.next(), false, 2, (Object) null)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x011f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x0148 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x0134 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0130  */
    /* JADX WARN: Code duplicated, block: B:65:0x013a  */
    private final IrrevAction contextAction(ScreenSnapshot screen, UiElement hit) throws IOException {
        Object next;
        ArrayList arrayList;
        Iterator it;
        UiElement uiElement;
        IrreversibleDetector irreversibleDetector;
        List<UiElement> elements = screen.getElements();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = elements.iterator();
        while (it2.hasNext()) {
            IrrevAction irrevActionStrong = INSTANCE.strong(((UiElement) it2.next()).getName());
            if (irrevActionStrong != null) {
                arrayList2.add(irrevActionStrong);
            }
        }
        ArrayList arrayList3 = arrayList2;
        if (arrayList3.contains(IrrevAction.pay)) {
            return IrrevAction.pay;
        }
        Iterator it3 = arrayList3.iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
        } while (((IrrevAction) next) == IrrevAction.order);
        IrrevAction irrevAction = (IrrevAction) next;
        if (irrevAction != null) {
            return irrevAction;
        }
        List<UiElement> elements2 = screen.getElements();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : elements2) {
            UiElement uiElement2 = (UiElement) obj;
            if (!uiElement2.getEditable() && !uiElement2.getHint()) {
                arrayList4.add(obj);
            }
        }
        ArrayList arrayList5 = arrayList4;
        List<UiElement> elements3 = screen.getElements();
        ArrayList arrayList6 = new ArrayList();
        for (Object obj2 : elements3) {
            if (((UiElement) obj2).getScrollable()) {
                arrayList6.add(obj2);
            }
        }
        ArrayList arrayList7 = arrayList6;
        ArrayList<UiElement> arrayList8 = arrayList5;
        boolean z = false;
        if (!(arrayList8 instanceof Collection) || !arrayList8.isEmpty()) {
            loop4: for (UiElement uiElement3 : arrayList8) {
                List<String> list = TOTAL_LABELS;
                if ((list instanceof Collection) && list.isEmpty()) {
                    if (AMOUNT.containsMatchIn(INSTANCE.rowText$core(uiElement3, arrayList5))) {
                        arrayList = arrayList7;
                        if (arrayList instanceof Collection) {
                            it = arrayList.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    uiElement = (UiElement) it.next();
                                    irreversibleDetector = INSTANCE;
                                    if (irreversibleDetector.inside(uiElement3, uiElement)) {
                                    }
                                }
                            }
                        } else {
                            it = arrayList.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    uiElement = (UiElement) it.next();
                                    irreversibleDetector = INSTANCE;
                                    if (irreversibleDetector.inside(uiElement3, uiElement)) {
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Iterator<T> it4 = list.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            if (StringsKt.contains$default((CharSequence) Hant.INSTANCE.fold(uiElement3.getName()), (CharSequence) it4.next(), false, 2, (Object) null)) {
                            }
                        } else if (AMOUNT.containsMatchIn(INSTANCE.rowText$core(uiElement3, arrayList5))) {
                            arrayList = arrayList7;
                            if ((arrayList instanceof Collection) || !arrayList.isEmpty()) {
                                it = arrayList.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        uiElement = (UiElement) it.next();
                                        irreversibleDetector = INSTANCE;
                                        if (irreversibleDetector.inside(uiElement3, uiElement) || hit == null || irreversibleDetector.inside(hit, uiElement)) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                z = true;
            }
        }
        if (z && paySheet(arrayList5)) {
            return IrrevAction.pay;
        }
        if (arrayList3.contains(IrrevAction.order) || z) {
            return IrrevAction.order;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x020c  */
    /* JADX WARN: Code duplicated, block: B:104:0x021f A[LOOP:4: B:99:0x0206->B:104:0x021f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x0223  */
    /* JADX WARN: Code duplicated, block: B:124:0x025c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x025c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0259 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f6  */
    private final boolean paySheet(List<UiElement> shown) throws IOException {
        String strSubSequence;
        boolean z;
        List<String> listListOf;
        Iterator<Integer> it;
        List<UiElement> list = shown;
        boolean z2 = list instanceof Collection;
        if (!z2 || !list.isEmpty()) {
            for (UiElement uiElement : list) {
                List<String> list2 = ORDER_CONTEXT;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (String str : list2) {
                        String strFold = Hant.INSTANCE.fold(uiElement.getName());
                        StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < strFold.length(); i++) {
                            char cCharAt = strFold.charAt(i);
                            if (!CharsKt.isWhitespace(cCharAt)) {
                                sb.append(cCharAt);
                            }
                        }
                        if (StringsKt.contains$default((CharSequence) sb.toString(), (CharSequence) str, false, 2, (Object) null)) {
                            return false;
                        }
                    }
                }
            }
        }
        char c = 1;
        if (z2 && list.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    UiElement uiElement2 = (UiElement) it2.next();
                    if (uiElement2.getClickable()) {
                        IrreversibleDetector irreversibleDetector = INSTANCE;
                        if (irreversibleDetector.top(uiElement2) >= 500) {
                            String strWithoutFinancialJobTerms = irreversibleDetector.withoutFinancialJobTerms(Hant.INSTANCE.fold(uiElement2.getName()));
                            StringBuilder sb2 = new StringBuilder();
                            for (int i2 = 0; i2 < strWithoutFinancialJobTerms.length(); i2++) {
                                char cCharAt2 = strWithoutFinancialJobTerms.charAt(i2);
                                if (!CharsKt.isWhitespace(cCharAt2)) {
                                    sb2.append(cCharAt2);
                                }
                            }
                            String lowerCase = sb2.toString().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            List<String> list3 = GENERIC;
                            String str2 = lowerCase;
                            int length = str2.length() - 1;
                            if (length < 0) {
                                break;
                            }
                            while (true) {
                                int i3 = length - 1;
                                if (Character.isLetterOrDigit(str2.charAt(length))) {
                                    strSubSequence = str2.subSequence(0, length + 1);
                                    break;
                                }
                                if (i3 < 0) {
                                    break;
                                }
                                length = i3;
                            }
                            if (list3.contains(strSubSequence.toString()) || StringsKt.contains$default((CharSequence) str2, (CharSequence) "支付", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str2, (CharSequence) "付款", false, 2, (Object) null)) {
                                z = true;
                            }
                        } else {
                            continue;
                        }
                    }
                } else {
                    z = false;
                }
            }
        }
        if (z2 && list.isEmpty()) {
            return false;
        }
        for (UiElement uiElement3 : list) {
            String strWithoutFinancialJobTerms2 = INSTANCE.withoutFinancialJobTerms(Hant.INSTANCE.fold(uiElement3.getName()));
            StringBuilder sb3 = new StringBuilder();
            for (int i4 = 0; i4 < strWithoutFinancialJobTerms2.length(); i4++) {
                char cCharAt3 = strWithoutFinancialJobTerms2.charAt(i4);
                if (!CharsKt.isWhitespace(cCharAt3)) {
                    sb3.append(cCharAt3);
                }
            }
            String strReplace = PAYMENT_ADS.replace(sb3.toString(), "");
            List<String> list4 = PAY_SHEET_WORDS;
            if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                Iterator<T> it3 = list4.iterator();
                while (it3.hasNext()) {
                    if (StringsKt.contains$default((CharSequence) strReplace, (CharSequence) it3.next(), false, 2, (Object) null)) {
                    }
                }
                if (!PAY_SHEET_ENGLISH.containsMatchIn(uiElement3.getName())) {
                    String[] strArr = new String[2];
                    strArr[0] = "支付";
                    strArr[c] = "付款";
                    listListOf = CollectionsKt.listOf((Object[]) strArr);
                    if ((listListOf instanceof Collection) || !listListOf.isEmpty()) {
                        for (String str3 : listListOf) {
                            it = INSTANCE.occurrences(strReplace, str3).iterator();
                            while (it.hasNext()) {
                                if (INSTANCE.actionAt(strReplace, str3, it.next().intValue())) {
                                }
                            }
                        }
                        if (!z && INSTANCE.top(uiElement3) >= 500) {
                            List<String> list5 = WEAK_PAY_SHEET_WORDS;
                            if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                                Iterator<T> it4 = list5.iterator();
                                while (it4.hasNext()) {
                                    if (StringsKt.contains$default((CharSequence) strReplace, (CharSequence) it4.next(), false, 2, (Object) null)) {
                                    }
                                }
                            }
                        }
                        c = 1;
                    } else {
                        if (!z) {
                        }
                        c = 1;
                    }
                }
            } else if (!PAY_SHEET_ENGLISH.containsMatchIn(uiElement3.getName())) {
                String[] strArr2 = new String[2];
                strArr2[0] = "支付";
                strArr2[c] = "付款";
                listListOf = CollectionsKt.listOf((Object[]) strArr2);
                if (listListOf instanceof Collection) {
                    while (r12.hasNext()) {
                        it = INSTANCE.occurrences(strReplace, str3).iterator();
                        while (it.hasNext()) {
                            if (INSTANCE.actionAt(strReplace, str3, it.next().intValue())) {
                            }
                        }
                    }
                    if (!z) {
                    }
                    c = 1;
                } else {
                    while (r12.hasNext()) {
                        it = INSTANCE.occurrences(strReplace, str3).iterator();
                        while (it.hasNext()) {
                            if (INSTANCE.actionAt(strReplace, str3, it.next().intValue())) {
                            }
                        }
                    }
                    if (!z) {
                    }
                    c = 1;
                }
            }
            return true;
        }
        return false;
    }

    public final String rowText$core(UiElement start, List<UiElement> elements) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (start.getBounds().size() != 4) {
            return start.getName();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            UiElement uiElement = (UiElement) obj;
            if (uiElement != start && uiElement.getBounds().size() == 4 && uiElement.getBounds().get(0).intValue() >= start.getBounds().get(0).intValue()) {
                int iIntValue = start.getBounds().get(1).intValue();
                int iIntValue2 = start.getBounds().get(3).intValue();
                int iRowText$cy = rowText$cy(uiElement);
                if (iIntValue <= iRowText$cy && iRowText$cy <= iIntValue2) {
                    int iIntValue3 = uiElement.getBounds().get(1).intValue();
                    int iIntValue4 = uiElement.getBounds().get(3).intValue();
                    int iRowText$cy2 = rowText$cy(start);
                    if (iIntValue3 <= iRowText$cy2 && iRowText$cy2 <= iIntValue4) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.core.safety.gate.IrreversibleDetector$rowText$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((UiElement) t).getBounds().get(0), ((UiElement) t2).getBounds().get(0));
            }
        });
        return start.getName() + CollectionsKt.joinToString$default(listSortedWith, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.safety.gate.IrreversibleDetector$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return IrreversibleDetector.rowText$lambda$83((UiElement) obj2);
            }
        }, 30, null);
    }

    private static final int rowText$cy(UiElement uiElement) {
        return (uiElement.getBounds().get(1).intValue() + uiElement.getBounds().get(3).intValue()) / 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence rowText$lambda$83(UiElement it) throws IOException {
        Intrinsics.checkNotNullParameter(it, "it");
        String name = it.getName();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < name.length(); i++) {
            char cCharAt = name.charAt(i);
            if (!CharsKt.isWhitespace(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    private final int top(UiElement e) {
        if (e.getBounds().size() == 4) {
            return e.getBounds().get(1).intValue();
        }
        return 0;
    }

    public final IrrevAction matchResource$core(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = resourceWords(id).iterator();
        while (it.hasNext()) {
            IrrevAction irrevAction = RESOURCE_WORDS.get((String) it.next());
            if (irrevAction != null) {
                return irrevAction;
            }
        }
        return null;
    }

    private final List<String> resourceWords(String id) {
        String lowerCase = new Regex("([a-z0-9])([A-Z])").replace(StringsKt.substringAfterLast$default(id, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null), "$1_$2").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.split$default((CharSequence) lowerCase, new char[]{'_', Soundex.SILENT_MARKER, '.'}, false, 0, 6, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00d1  */
    public final boolean editsField$core(UiElement e, ScreenSnapshot s) throws IOException {
        boolean z;
        String resourceId;
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(s, "s");
        if (e.getEditable() || NumericKeypadEditing.INSTANCE.edits(e, s)) {
            return true;
        }
        if (e.getBounds().size() != 4) {
            return false;
        }
        List<UiElement> elements = s.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            UiElement uiElement = (UiElement) obj;
            if (uiElement.getEditable() && uiElement.getBounds().size() == 4 && uiElement != e) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        String strFold = Hant.INSTANCE.fold(e.getName());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strFold.length(); i++) {
            char cCharAt = strFold.charAt(i);
            if (!CharsKt.isWhitespace(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        boolean z2 = FIELD_CLEAR_WORDS.contains(lowerCase) || ((resourceId = e.getResourceId()) != null && INSTANCE.resourceWords(resourceId).contains("clear"));
        if (lowerCase.length() != 0) {
            z = false;
        } else {
            String resourceId2 = e.getResourceId();
            if ((resourceId2 != null ? matchResource$core(resourceId2) : null) == null) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z2 || z) {
            ArrayList arrayList3 = arrayList2;
            if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    if (INSTANCE.inside(e, (UiElement) it.next())) {
                        return true;
                    }
                }
            }
        }
        if (!z2) {
            return false;
        }
        int iIntValue = (e.getBounds().get(1).intValue() + e.getBounds().get(3).intValue()) / 2;
        ArrayList<UiElement> arrayList4 = arrayList2;
        if (!(arrayList4 instanceof Collection) || !arrayList4.isEmpty()) {
            for (UiElement uiElement2 : arrayList4) {
                int iIntValue2 = uiElement2.getBounds().get(1).intValue();
                if (iIntValue <= uiElement2.getBounds().get(3).intValue() && iIntValue2 <= iIntValue && e.getBounds().get(0).intValue() >= uiElement2.getBounds().get(0).intValue() - 80 && e.getBounds().get(0).intValue() <= uiElement2.getBounds().get(2).intValue() + 80) {
                    return true;
                }
            }
        }
        return false;
    }

    private final Irreversible elementHit(UiElement e, ScreenSnapshot s) throws IOException {
        IrrevAction irrevActionMatchResource$core;
        for (UiElement uiElement : withChildren(e, s)) {
            if (!editsField$core(uiElement, s)) {
                IrrevAction irrevActionMatchName = matchName(uiElement.getName(), s, uiElement);
                if (irrevActionMatchName != null) {
                    return new Irreversible(irrevActionMatchName, StringsKt.trim((CharSequence) uiElement.getName()).toString());
                }
                String resourceId = uiElement.getResourceId();
                if (resourceId != null && (irrevActionMatchResource$core = INSTANCE.matchResource$core(resourceId)) != null) {
                    return new Irreversible(irrevActionMatchResource$core, resourceId);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:63:0x0138  */
    private final Irreversible tapHit(JsonObject args, ScreenSnapshot snapshot, ScreenSnapshot fresh) throws IOException {
        Irreversible irreversible;
        ScreenSnapshot screenSnapshot;
        Irreversible irreversibleRowHit;
        List<Pair<UiElement, ScreenSnapshot>> listTapTargets = tapTargets(args, snapshot, fresh);
        if (!listTapTargets.isEmpty()) {
            List<Pair<UiElement, ScreenSnapshot>> list = listTapTargets;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    if (!INSTANCE.editsField$core((UiElement) pair.component1(), (ScreenSnapshot) pair.component2())) {
                    }
                }
            }
            return null;
        }
        for (Pair<UiElement, ScreenSnapshot> pair2 : listTapTargets) {
            Irreversible irreversibleElementHit = elementHit(pair2.component1(), pair2.component2());
            if (irreversibleElementHit != null) {
                return irreversibleElementHit;
            }
        }
        if (str(args, "ref") == null) {
            List<Pair<UiElement, ScreenSnapshot>> list2 = listTapTargets;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                if (fresh == null) {
                    screenSnapshot = snapshot;
                } else {
                    screenSnapshot = fresh;
                }
                Integer num = num(args, "y");
                if (screenSnapshot != null) {
                    return irreversibleRowHit;
                }
            } else {
                Iterator<T> it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Pair pair3 = (Pair) it2.next();
                        List<UiElement> listWithChildren = INSTANCE.withChildren((UiElement) pair3.component1(), (ScreenSnapshot) pair3.component2());
                        if (!(listWithChildren instanceof Collection) || !listWithChildren.isEmpty()) {
                            Iterator<T> it3 = listWithChildren.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    continue;
                                } else if (!StringsKt.isBlank(((UiElement) it3.next()).getName())) {
                                }
                            }
                        }
                    } else {
                        if (fresh == null) {
                            screenSnapshot = snapshot;
                        } else {
                            screenSnapshot = fresh;
                        }
                        Integer num2 = num(args, "y");
                        if (screenSnapshot != null && num2 != null && (irreversibleRowHit = rowHit(screenSnapshot, num2.intValue())) != null) {
                            return irreversibleRowHit;
                        }
                    }
                }
            }
        }
        for (String str : CollectionsKt.listOf((Object[]) new String[]{"target", "text", "seen"})) {
            IrreversibleDetector irreversibleDetector = INSTANCE;
            String str2 = irreversibleDetector.str(args, str);
            if (str2 == null) {
                irreversible = null;
            } else {
                IrrevAction irrevActionMatchName$default = matchName$default(irreversibleDetector, str2, fresh == null ? snapshot : fresh, null, 4, null);
                if (irrevActionMatchName$default != null) {
                    irreversible = new Irreversible(irrevActionMatchName$default, StringsKt.trim((CharSequence) str2).toString());
                } else {
                    irreversible = null;
                }
            }
            if (irreversible != null) {
                return irreversible;
            }
        }
        return null;
    }

    private final List<Pair<UiElement, ScreenSnapshot>> tapTargets(JsonObject args, ScreenSnapshot snapshot, ScreenSnapshot fresh) {
        Object next;
        IrreversibleDetector irreversibleDetector;
        Pair<Integer, Integer> pairCenter;
        UiElement uiElementAt;
        String str = str(args, "ref");
        Pair pair = null;
        if (str != null) {
            if (snapshot != null) {
                if (!Intrinsics.areEqual(snapshot.getSnapshotId(), INSTANCE.str(args, "snapshotId"))) {
                    snapshot = null;
                }
                if (snapshot != null) {
                    Iterator<T> it = snapshot.getElements().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((UiElement) next).getRef(), str));
                    UiElement uiElement = (UiElement) next;
                    if (uiElement == null) {
                        return CollectionsKt.emptyList();
                    }
                    if (fresh != null && (pairCenter = (irreversibleDetector = INSTANCE).center(uiElement)) != null && (uiElementAt = irreversibleDetector.at(fresh, pairCenter.component1().intValue(), pairCenter.component2().intValue())) != null) {
                        pair = TuplesKt.to(uiElementAt, fresh);
                    }
                    return CollectionsKt.listOfNotNull((Object[]) new Pair[]{TuplesKt.to(uiElement, snapshot), pair});
                }
            }
            return CollectionsKt.emptyList();
        }
        if (fresh != null) {
            snapshot = fresh;
        } else if (snapshot == null) {
            return CollectionsKt.emptyList();
        }
        Integer num = num(args, "x");
        if (num == null) {
            return CollectionsKt.emptyList();
        }
        int iIntValue = num.intValue();
        Integer num2 = num(args, "y");
        if (num2 == null) {
            return CollectionsKt.emptyList();
        }
        UiElement uiElementAt2 = at(snapshot, iIntValue, num2.intValue());
        return CollectionsKt.listOfNotNull(uiElementAt2 != null ? TuplesKt.to(uiElementAt2, snapshot) : null);
    }

    private final Irreversible rowHit(ScreenSnapshot s, int y) throws IOException {
        Irreversible irreversible;
        List<UiElement> listRowElements = rowElements(s, y);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listRowElements) {
            if (!INSTANCE.editsField$core((UiElement) obj, s)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        do {
            irreversible = null;
            if (!it.hasNext()) {
                break;
            }
            UiElement uiElement = (UiElement) it.next();
            IrrevAction irrevActionMatchName = INSTANCE.matchName(uiElement.getName(), s, uiElement);
            if (irrevActionMatchName != null) {
                irreversible = new Irreversible(irrevActionMatchName, StringsKt.trim((CharSequence) uiElement.getName()).toString());
            }
        } while (irreversible == null);
        return irreversible;
    }

    private final List<UiElement> rowElements(ScreenSnapshot s, int y) {
        List<UiElement> elements = s.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            UiElement uiElement = (UiElement) obj;
            if (!StringsKt.isBlank(uiElement.getName()) && !uiElement.getEditable() && uiElement.getBounds().size() == 4) {
                int iIntValue = uiElement.getBounds().get(1).intValue();
                if (y <= uiElement.getBounds().get(3).intValue() && iIntValue <= y && INSTANCE.height(uiElement) <= 150) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    private final UiElement at(ScreenSnapshot s, int x, int y) {
        Object next;
        List<UiElement> elements = s.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            if (INSTANCE.contains((UiElement) obj, x, y)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (((UiElement) obj2).getClickable()) {
                arrayList3.add(obj2);
            }
        }
        Iterator it = arrayList3.iterator();
        Object next2 = null;
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long jArea = area((UiElement) next);
                do {
                    Object next3 = it.next();
                    long jArea2 = area((UiElement) next3);
                    if (jArea > jArea2) {
                        next = next3;
                        jArea = jArea2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        UiElement uiElement = (UiElement) next;
        if (uiElement != null) {
            return uiElement;
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            next2 = it2.next();
            if (it2.hasNext()) {
                long jArea3 = area((UiElement) next2);
                do {
                    Object next4 = it2.next();
                    long jArea4 = area((UiElement) next4);
                    if (jArea3 > jArea4) {
                        next2 = next4;
                        jArea3 = jArea4;
                    }
                } while (it2.hasNext());
            }
        }
        return (UiElement) next2;
    }

    private final List<UiElement> withChildren(UiElement e, ScreenSnapshot s) {
        if (!StringsKt.isBlank(e.getName()) || !e.getClickable()) {
            return CollectionsKt.listOf(e);
        }
        List listListOf = CollectionsKt.listOf(e);
        List<UiElement> elements = s.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            UiElement uiElement = (UiElement) obj;
            if (uiElement != e && !uiElement.getClickable() && !StringsKt.isBlank(uiElement.getName()) && INSTANCE.inside(uiElement, e)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0012  */
    private final Irreversible enterHit(JsonObject args, ScreenSnapshot snapshot, ScreenSnapshot s, int key) {
        List<UiElement> elements;
        Object next;
        UiElement uiElement;
        ArrayList arrayListEmptyList;
        List<UiElement> elements2;
        List<UiElement> elements3;
        Object next2;
        String str = key == KEY_SPACE ? "空格" : "回车";
        String str2 = str(args, "ref");
        if (str2 == null || snapshot == null) {
            uiElement = null;
        } else {
            ScreenSnapshot screenSnapshot = Intrinsics.areEqual(snapshot.getSnapshotId(), INSTANCE.str(args, "snapshotId")) ? snapshot : null;
            if (screenSnapshot == null || (elements = screenSnapshot.getElements()) == null) {
                uiElement = null;
            } else {
                Iterator<T> it = elements.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((UiElement) next).getRef(), str2));
                uiElement = (UiElement) next;
            }
        }
        if (uiElement == null) {
            if (s == null || (elements3 = s.getElements()) == null) {
                uiElement = null;
            } else {
                Iterator<T> it2 = elements3.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!((UiElement) next2).getFocused());
                uiElement = (UiElement) next2;
            }
        }
        if (uiElement != null) {
            if (!uiElement.getEditable()) {
                if (s != null) {
                    snapshot = s;
                }
                if (snapshot != null) {
                    return INSTANCE.elementHit(uiElement, snapshot);
                }
                return null;
            }
            if (key != KEY_SPACE) {
                if (s != null) {
                    snapshot = s;
                }
                if (!isSearch(uiElement, snapshot)) {
                    return new Irreversible(IrrevAction.send, str + ":" + label(uiElement));
                }
            }
            return null;
        }
        if (s == null || (elements2 = s.getElements()) == null) {
            arrayListEmptyList = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : elements2) {
                if (((UiElement) obj).getEditable()) {
                    arrayList.add(obj);
                }
            }
            arrayListEmptyList = arrayList;
        }
        if (arrayListEmptyList == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        if (!arrayListEmptyList.isEmpty()) {
            List list = arrayListEmptyList;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    if (!INSTANCE.isSearch((UiElement) it3.next(), s)) {
                    }
                }
            }
            return null;
        }
        return new Irreversible(IrrevAction.send, str.concat(":焦点不明"));
    }

    private final boolean isSearch(UiElement e, ScreenSnapshot s) throws IOException {
        String resourceId;
        if (s != null) {
            List<UiElement> listRow = ElementContext.INSTANCE.row(e, s);
            if (!(listRow instanceof Collection) || !listRow.isEmpty()) {
                for (UiElement uiElement : listRow) {
                    if (uiElement.getClickable() && !uiElement.getEditable() && INSTANCE.sendLike(uiElement.getName())) {
                        return false;
                    }
                }
            }
        }
        if (!e.getSearchField()) {
            String lowerCase = e.getRole().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "search", false, 2, (Object) null)) {
                Hant hant = Hant.INSTANCE;
                String[] strArr = new String[2];
                String name = e.getName();
                if (!e.getHint()) {
                    name = null;
                }
                strArr[0] = name;
                strArr[1] = e.getPlaceholder();
                String lowerCase2 = hant.fold(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.SPACE, null, null, 0, null, null, KEY_SPACE, null)).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                List<String> list = SEARCH_FIELD;
                if ((list instanceof Collection) && list.isEmpty()) {
                    resourceId = e.getResourceId();
                    if (resourceId != null) {
                    }
                    return s == null ? false : false;
                }
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) it.next(), false, 2, (Object) null)) {
                    }
                }
                resourceId = e.getResourceId();
                if (resourceId != null || !INSTANCE.resourceWords(resourceId).contains("search")) {
                    if (s == null && e.getBounds().size() == 4) {
                        List<UiElement> elements = s.getElements();
                        if ((elements instanceof Collection) && elements.isEmpty()) {
                            return false;
                        }
                        for (UiElement uiElement2 : elements) {
                            if (uiElement2 != e && uiElement2.getClickable() && !uiElement2.getEditable() && uiElement2.getBounds().size() == 4) {
                                Set<String> set = SEARCH_BUTTONS;
                                String strFold = Hant.INSTANCE.fold(uiElement2.getName());
                                StringBuilder sb = new StringBuilder();
                                for (int i = 0; i < strFold.length(); i++) {
                                    char cCharAt = strFold.charAt(i);
                                    if (!CharsKt.isWhitespace(cCharAt)) {
                                        sb.append(cCharAt);
                                    }
                                }
                                String lowerCase3 = sb.toString().toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                                if (set.contains(lowerCase3)) {
                                    int iIntValue = e.getBounds().get(1).intValue();
                                    int iIntValue2 = e.getBounds().get(3).intValue();
                                    int iIntValue3 = (uiElement2.getBounds().get(1).intValue() + uiElement2.getBounds().get(3).intValue()) / 2;
                                    if (iIntValue <= iIntValue3 && iIntValue3 <= iIntValue2) {
                                        return true;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        return false;
                    }
                }
                return true;
            }
        }
        return true;
    }

    private final boolean sendLike(String name) throws IOException {
        String strFold = Hant.INSTANCE.fold(name);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strFold.length(); i++) {
            char cCharAt = strFold.charAt(i);
            if (!CharsKt.isWhitespace(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() == 0) {
            return false;
        }
        Iterable<String> iterable = (Iterable) MapsKt.getValue(PREFIX_WORDS, IrrevAction.send);
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            for (String str : iterable) {
                if (!StringsKt.startsWith$default(lowerCase, str, false, 2, (Object) null) || lowerCase.length() > str.length() + 4) {
                }
            }
            if (Intrinsics.areEqual(lowerCase, "send") && !Intrinsics.areEqual(lowerCase, "post")) {
                return false;
            }
        } else if (Intrinsics.areEqual(lowerCase, "send")) {
        }
        return true;
    }

    private final Irreversible swipeHit(JsonObject args, ScreenSnapshot s) {
        Object next;
        Pair<Integer, Integer> pairHorizontal = horizontal(args);
        if (pairHorizontal == null) {
            return null;
        }
        int iIntValue = pairHorizontal.component1().intValue();
        int iIntValue2 = pairHorizontal.component2().intValue();
        if (s == null) {
            return null;
        }
        List<UiElement> elements = s.getElements();
        if (!(elements instanceof Collection) || !elements.isEmpty()) {
            for (UiElement uiElement : elements) {
                if (uiElement.getScrollable()) {
                    IrreversibleDetector irreversibleDetector = INSTANCE;
                    if (irreversibleDetector.contains(uiElement, iIntValue, iIntValue2) && irreversibleDetector.height(uiElement) < 400) {
                        return null;
                    }
                }
            }
        }
        List<UiElement> elements2 = s.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements2) {
            UiElement uiElement2 = (UiElement) obj;
            IrreversibleDetector irreversibleDetector2 = INSTANCE;
            if (irreversibleDetector2.contains(uiElement2, iIntValue, iIntValue2) && uiElement2.getClickable() && !uiElement2.getScrollable() && irreversibleDetector2.width(uiElement2) >= 600) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long jArea = area((UiElement) next);
                do {
                    Object next2 = it.next();
                    long jArea2 = area((UiElement) next2);
                    if (jArea > jArea2) {
                        next = next2;
                        jArea = jArea2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        UiElement uiElement3 = (UiElement) next;
        if (uiElement3 == null) {
            return null;
        }
        return new Irreversible(IrrevAction.delete, "swipe on " + label(uiElement3));
    }

    private final Pair<Integer, Integer> horizontal(JsonObject args) {
        if (args.containsKey("startX")) {
            Integer num = num(args, "startX");
            if (num == null) {
                return null;
            }
            int iIntValue = num.intValue();
            Integer num2 = num(args, "startY");
            if (num2 == null) {
                return null;
            }
            int iIntValue2 = num2.intValue();
            Integer num3 = num(args, "endX");
            if (num3 == null) {
                return null;
            }
            int iIntValue3 = num3.intValue();
            Integer num4 = num(args, "endY");
            if (num4 == null) {
                return null;
            }
            int iIntValue4 = num4.intValue();
            int iAbs = Math.abs(iIntValue3 - iIntValue);
            if (iAbs < 400 || iAbs <= Math.abs(iIntValue4 - iIntValue2)) {
                return null;
            }
            return TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
        String str = str(args, "direction");
        if (str == null) {
            return null;
        }
        if (!Intrinsics.areEqual(str, "left") && !Intrinsics.areEqual(str, "right")) {
            return null;
        }
        Integer num5 = num(args, "amount");
        int iMin = Math.min(650, (num5 != null ? num5.intValue() : 3) * 100);
        if (iMin < 400) {
            return null;
        }
        Integer num6 = num(args, "x");
        int iIntValue5 = num6 != null ? num6.intValue() : 500;
        Integer num7 = num(args, "y");
        int iIntValue6 = num7 != null ? num7.intValue() : 500;
        if (!Intrinsics.areEqual(str, "left")) {
            iMin = -iMin;
        }
        return TuplesKt.to(Integer.valueOf(Math.max(50, Math.min(949, MathKt.roundToInt(((double) iIntValue5) - (((double) iMin) / 2.0d))))), Integer.valueOf(iIntValue6));
    }

    private final Integer key(JsonObject args) {
        String str = str(args, "key");
        if (str != null) {
            return PressKeys.INSTANCE.resolve(str);
        }
        return null;
    }

    private final String label(UiElement e) {
        String string = StringsKt.trim((CharSequence) e.getName()).toString();
        if (string.length() == 0 && (string = e.getResourceId()) == null) {
            string = e.getRef();
        }
        return string;
    }

    private final Pair<Integer, Integer> center(UiElement e) {
        if (e.getBounds().size() != 4) {
            return null;
        }
        return TuplesKt.to(Integer.valueOf((e.getBounds().get(0).intValue() + e.getBounds().get(2).intValue()) / 2), Integer.valueOf((e.getBounds().get(1).intValue() + e.getBounds().get(3).intValue()) / 2));
    }

    private final boolean contains(UiElement e, int x, int y) {
        if (e.getBounds().size() != 4) {
            return false;
        }
        int iIntValue = e.getBounds().get(0).intValue();
        if (x > e.getBounds().get(2).intValue() || iIntValue > x) {
            return false;
        }
        return y <= e.getBounds().get(3).intValue() && e.getBounds().get(1).intValue() <= y;
    }

    private final boolean inside(UiElement child, UiElement parent) {
        List<Integer> bounds = child.getBounds();
        List<Integer> bounds2 = parent.getBounds();
        return bounds.size() == 4 && bounds2.size() == 4 && bounds.get(0).intValue() >= bounds2.get(0).intValue() && bounds.get(1).intValue() >= bounds2.get(1).intValue() && bounds.get(2).intValue() <= bounds2.get(2).intValue() && bounds.get(3).intValue() <= bounds2.get(3).intValue();
    }

    private final int height(UiElement e) {
        if (e.getBounds().size() != 4) {
            return 0;
        }
        return e.getBounds().get(3).intValue() - e.getBounds().get(1).intValue();
    }

    private final int width(UiElement e) {
        if (e.getBounds().size() != 4) {
            return 0;
        }
        return e.getBounds().get(2).intValue() - e.getBounds().get(0).intValue();
    }

    private final long area(UiElement e) {
        if (e.getBounds().size() != 4) {
            return Long.MAX_VALUE;
        }
        return ((long) (e.getBounds().get(3).intValue() - e.getBounds().get(1).intValue())) * ((long) (e.getBounds().get(2).intValue() - e.getBounds().get(0).intValue()));
    }

    private final String str(JsonObject o, String k) {
        Object obj = o.get((Object) k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        if (!jsonPrimitive.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            return jsonPrimitive.getContent();
        }
        return null;
    }

    private static final Double num$d(JsonElement jsonElement) {
        String contentOrNull;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
            return null;
        }
        return StringsKt.toDoubleOrNull(contentOrNull);
    }

    private final Integer num(JsonObject o, String k) {
        JsonElement jsonElement = (JsonElement) o.get((Object) k);
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = (JsonArray) jsonElement;
            if (jsonArray.size() == 2) {
                Double dNum$d = num$d(jsonArray.get(0));
                Double dNum$d2 = num$d(jsonArray.get(1));
                if (dNum$d != null && dNum$d2 != null) {
                    return Integer.valueOf(MathKt.roundToInt((dNum$d.doubleValue() + dNum$d2.doubleValue()) / ((double) 2)));
                }
            }
        }
        Double dNum$d3 = num$d(jsonElement);
        if (dNum$d3 != null) {
            return Integer.valueOf(MathKt.roundToInt(dNum$d3.doubleValue()));
        }
        return null;
    }

    private final boolean bool(JsonObject o, String k) {
        String contentOrNull;
        String string;
        Object obj = o.get((Object) k);
        String lowerCase = null;
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null && (string = StringsKt.trim((CharSequence) contentOrNull).toString()) != null) {
            lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        return Intrinsics.areEqual(lowerCase, "true");
    }

    private final boolean contacts(String raw) throws IOException {
        String strSubSequence;
        String strSubSequence2;
        String str = raw;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!CharsKt.isWhitespace(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str2 = lowerCase;
        int length = str2.length() - 1;
        if (length < 0) {
            break;
        }
        while (true) {
            int i2 = length - 1;
            if (Character.isLetterOrDigit(str2.charAt(length))) {
                strSubSequence = str2.subSequence(0, length + 1);
                break;
            }
            if (i2 < 0) {
                break;
            }
            length = i2;
        }
        String string = strSubSequence.toString();
        if (!APPLY_WORDS.contains(string)) {
            List<String> list = CONTACT_WORDS;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (String str3 : list) {
                    List<String> list2 = CONTACT_PREFIXES;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.areEqual(string, ((String) it.next()) + str3)) {
                            }
                        }
                    }
                }
            }
            String lowerCase2 = raw.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            String string2 = StringsKt.trim((CharSequence) lowerCase2).toString();
            int length2 = string2.length() - 1;
            if (length2 < 0) {
                break;
            }
            while (true) {
                int i3 = length2 - 1;
                if (Character.isLetterOrDigit(string2.charAt(length2))) {
                    strSubSequence2 = string2.subSequence(0, length2 + 1);
                    break;
                }
                if (i3 < 0) {
                    break;
                }
                length2 = i3;
            }
            return CONTACT_ENGLISH.contains(new Regex("\\s+").replace(strSubSequence2.toString(), StringUtils.SPACE));
        }
        return true;
    }

    private static final JsonObject dragHit$end(JsonObject jsonObject, String str, String str2, String str3) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        IrreversibleDetector irreversibleDetector = INSTANCE;
        String str4 = irreversibleDetector.str(jsonObject, str);
        if (str4 != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "ref", str4);
            String str5 = irreversibleDetector.str(jsonObject, "snapshotId");
            if (str5 != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "snapshotId", str5);
            }
        } else {
            JsonElement jsonElement = (JsonElement) jsonObject.get((Object) str2);
            if (jsonElement != null) {
                jsonObjectBuilder.put("x", jsonElement);
            }
            JsonElement jsonElement2 = (JsonElement) jsonObject.get((Object) str3);
            if (jsonElement2 != null) {
                jsonObjectBuilder.put("y", jsonElement2);
            }
        }
        return jsonObjectBuilder.build();
    }
}
