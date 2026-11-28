package com.wangzan101.mika.core.learn.replay;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: RouteShare.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\u00020\u0005*\u00020\tH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/learn/replay/RouteFingerprint;", "", "<init>", "()V", "of", "", "r", "Lcom/wangzan101/mika/core/learn/replay/Route;", "encoded", "Lcom/wangzan101/mika/core/learn/replay/Selector;", "LINE", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RouteFingerprint {
    public static final RouteFingerprint INSTANCE = new RouteFingerprint();
    private static final byte[] LINE = {10};

    private RouteFingerprint() {
    }

    public final String of(Route r) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(r, "r");
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        String[] strArr = (String[]) CollectionsKt.sorted(r.getPackages()).toArray(new String[0]);
        of$line(messageDigest, (String[]) Arrays.copyOf(strArr, strArr.length));
        of$line(messageDigest, r.getTemplate(), String.valueOf(r.getSlots()));
        Iterator<T> it = r.getSteps().iterator();
        while (true) {
            String str = "";
            if (it.hasNext()) {
                RouteStep routeStep = (RouteStep) it.next();
                String[] strArr2 = new String[3];
                strArr2[0] = routeStep.getTool();
                strArr2[1] = routeStep.getArgsJson();
                Selector target = routeStep.getTarget();
                String strEncoded = target != null ? INSTANCE.encoded(target) : null;
                if (strEncoded != null) {
                    str = strEncoded;
                }
                strArr2[2] = str;
                of$line(messageDigest, strArr2);
            } else {
                byte[] bArrDigest = messageDigest.digest();
                Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.wangzan101.mika.core.learn.replay.RouteFingerprint$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RouteFingerprint.of$lambda$1(((Byte) obj).byteValue());
                    }
                }, 30, (Object) null);
            }
        }
    }

    private static final void of$line(MessageDigest messageDigest, String... strArr) {
        byte[] bytes = ArraysKt.joinToString$default(strArr, "\u0000", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        messageDigest.update(bytes);
        messageDigest.update(LINE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence of$lambda$1(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final String encoded(Selector selector) {
        String[] strArr = new String[6];
        strArr[0] = selector.getRole();
        strArr[1] = selector.getName();
        String resourceId = selector.getResourceId();
        if (resourceId == null) {
            resourceId = "";
        }
        strArr[2] = resourceId;
        strArr[3] = CollectionsKt.joinToString$default(selector.getBounds(), ",", null, null, 0, null, null, 62, null);
        strArr[4] = String.valueOf(selector.getOrdinal());
        strArr[5] = String.valueOf(selector.getUniqueAtRecord());
        return CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) strArr), "\u0000", null, null, 0, null, null, 62, null);
    }
}
