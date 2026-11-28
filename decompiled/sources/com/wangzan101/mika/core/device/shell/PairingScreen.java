package com.wangzan101.mika.core.device.shell;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PairingScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u0006\u0010\u000f\u001a\u00020\fH\u0002J.\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/device/shell/PairingScreen;", "", "<init>", "()V", "CODE", "Lkotlin/text/Regex;", "IPV4_PORT", "IPV6_PORT", "read", "Lcom/wangzan101/mika/core/device/shell/PairingScreenReading;", "texts", "", "", "ports", "", "text", "attempt", "Lcom/wangzan101/mika/core/device/shell/PairingAttempt;", "reading", "portFound", "", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/core/device/shell/BuiltinShellStatus;", "tried", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PairingScreen {
    public static final PairingScreen INSTANCE = new PairingScreen();
    private static final Regex CODE = new Regex("\\d{6}");
    private static final Regex IPV4_PORT = new Regex("(?<![\\w.:])(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3}):(\\d{1,5})(?![\\w.:])");
    private static final Regex IPV6_PORT = new Regex("\\[[0-9A-Fa-f]*:[0-9A-Fa-f:.]*(?:%[\\w.]+)?]:(\\d{1,5})(?![\\w.:])");

    private PairingScreen() {
    }

    public final PairingScreenReading read(List<String> texts) throws IOException {
        Intrinsics.checkNotNullParameter(texts, "texts");
        List<String> list = texts;
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (!CharsKt.isWhitespace(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String string = sb.toString();
            if (!CODE.matches(string)) {
                string = null;
            }
            if (string != null) {
                arrayList.add(string);
            }
        }
        Set set = CollectionsKt.toSet(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList2, ports((String) it.next()));
        }
        return new PairingScreenReading((String) CollectionsKt.singleOrNull(set), (Integer) CollectionsKt.singleOrNull(CollectionsKt.toSet(arrayList2)));
    }

    private final List<Integer> ports(String text) {
        String str = text;
        return SequencesKt.toList(SequencesKt.mapNotNull(SequencesKt.plus(SequencesKt.map(SequencesKt.filter(Regex.findAll$default(IPV4_PORT, str, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.device.shell.PairingScreen$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PairingScreen.ports$lambda$4((MatchResult) obj));
            }
        }), new Function1() { // from class: com.wangzan101.mika.core.device.shell.PairingScreen$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PairingScreen.ports$lambda$5((MatchResult) obj);
            }
        }), SequencesKt.map(Regex.findAll$default(IPV6_PORT, str, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.device.shell.PairingScreen$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PairingScreen.ports$lambda$6((MatchResult) obj);
            }
        })), new Function1() { // from class: com.wangzan101.mika.core.device.shell.PairingScreen$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PairingScreen.ports$lambda$8((String) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ports$lambda$4(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        Iterable intRange = new IntRange(1, 4);
        if ((intRange instanceof Collection) && ((Collection) intRange).isEmpty()) {
            return true;
        }
        Iterator it = intRange.iterator();
        while (it.hasNext()) {
            if (Integer.parseInt(m.getGroupValues().get(((IntIterator) it).nextInt())) > 255) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ports$lambda$5(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupValues().get(5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ports$lambda$6(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupValues().get(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer ports$lambda$8(String p) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(p, "p");
        Integer intOrNull = StringsKt.toIntOrNull(p);
        if (intOrNull == null || 1 > (iIntValue = intOrNull.intValue()) || iIntValue >= 65536) {
            return null;
        }
        return intOrNull;
    }

    public final PairingAttempt attempt(PairingScreenReading reading, boolean portFound, BuiltinShellStatus status, Set<String> tried) {
        Intrinsics.checkNotNullParameter(reading, "reading");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(tried, "tried");
        String code = reading.getCode();
        if (code == null || tried.contains(code)) {
            return null;
        }
        if (reading.getPort() == null && !portFound) {
            return null;
        }
        if (!Intrinsics.areEqual(status, BuiltinShellStatus.NotPaired.INSTANCE) && !Intrinsics.areEqual(status, BuiltinShellStatus.WirelessDebuggingOff.INSTANCE)) {
            if (!(status instanceof BuiltinShellStatus.Failed)) {
                if (Intrinsics.areEqual(status, BuiltinShellStatus.Connecting.INSTANCE) || Intrinsics.areEqual(status, BuiltinShellStatus.Running.INSTANCE)) {
                    return null;
                }
                throw new NoWhenBranchMatchedException();
            }
            BuiltinShellStatus.Failed failed = (BuiltinShellStatus.Failed) status;
            if (!failed.getReason().getDuringPairing() && failed.getFix() != BuiltinShellFix.RePair) {
                return null;
            }
        }
        return new PairingAttempt(code, reading.getPort());
    }
}
