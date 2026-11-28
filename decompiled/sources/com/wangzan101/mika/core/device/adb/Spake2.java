package com.wangzan101.mika.core.device.adb;

import androidx.autofill.HintConstants;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: Spake2.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0002\u0018\u0019B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0013J\u001d\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0015J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/Spake2;", "", InterfacesKt.DESCRIBED_ROLE, "Lcom/wangzan101/mika/core/device/adb/Spake2$Role;", "myName", "", "theirName", "<init>", "(Lcom/wangzan101/mika/core/device/adb/Spake2$Role;[B[B)V", "privateKey", "Ljava/math/BigInteger;", "passwordScalar", "passwordHash", "myMsg", "done", "", "generateMessage", HintConstants.AUTOFILL_HINT_PASSWORD, "random", "Ljava/security/SecureRandom;", "seed", "generateMessage$core", "processMessage", "theirMsg", "Role", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Spake2 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final EdPoint M;
    private static final EdPoint N;
    public static final String SEED_M = "edwards25519 point generation seed (M)";
    public static final String SEED_N = "edwards25519 point generation seed (N)";
    private boolean done;
    private byte[] myMsg;
    private final byte[] myName;
    private byte[] passwordHash;
    private BigInteger passwordScalar;
    private BigInteger privateKey;
    private final Role role;
    private final byte[] theirName;

    /* JADX INFO: compiled from: Spake2.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/Spake2$Role;", "", "<init>", "(Ljava/lang/String;I)V", "ALICE", "BOB", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Role {
        ALICE,
        BOB;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Role> getEntries() {
            return $ENTRIES;
        }
    }

    public Spake2(Role role, byte[] myName, byte[] theirName) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(myName, "myName");
        Intrinsics.checkNotNullParameter(theirName, "theirName");
        this.role = role;
        this.myName = myName;
        this.theirName = theirName;
    }

    public static /* synthetic */ byte[] generateMessage$default(Spake2 spake2, byte[] bArr, SecureRandom secureRandom, int i, Object obj) {
        if ((i & 2) != 0) {
            secureRandom = new SecureRandom();
        }
        return spake2.generateMessage(bArr, secureRandom);
    }

    public final byte[] generateMessage(byte[] password, SecureRandom random) {
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(random, "random");
        byte[] bArr = new byte[64];
        random.nextBytes(bArr);
        Unit unit = Unit.INSTANCE;
        return generateMessage$core(password, bArr);
    }

    public final byte[] generateMessage$core(byte[] password, byte[] seed) {
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(seed, "seed");
        if (this.myMsg != null) {
            throw new IllegalStateException("message already generated".toString());
        }
        if (seed.length != 64) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        BigInteger bigIntegerShiftLeft = EdPoint.INSTANCE.fromLe(seed).mod(EdPoint.INSTANCE.getL()).shiftLeft(3);
        byte[] bArrDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_512).digest(password);
        EdPoint.Companion companion = EdPoint.INSTANCE;
        Intrinsics.checkNotNull(bArrDigest);
        BigInteger bigIntegerMod = companion.fromLe(bArrDigest).mod(EdPoint.INSTANCE.getL());
        if (bigIntegerMod.testBit(0)) {
            Intrinsics.checkNotNull(bigIntegerMod);
            bigIntegerMod = bigIntegerMod.add(EdPoint.INSTANCE.getL());
            Intrinsics.checkNotNullExpressionValue(bigIntegerMod, "add(...)");
        }
        if (bigIntegerMod.testBit(1)) {
            Intrinsics.checkNotNull(bigIntegerMod);
            BigInteger bigIntegerShiftLeft2 = EdPoint.INSTANCE.getL().shiftLeft(1);
            Intrinsics.checkNotNullExpressionValue(bigIntegerShiftLeft2, "shiftLeft(...)");
            bigIntegerMod = bigIntegerMod.add(bigIntegerShiftLeft2);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMod, "add(...)");
        }
        if (bigIntegerMod.testBit(2)) {
            Intrinsics.checkNotNull(bigIntegerMod);
            BigInteger bigIntegerShiftLeft3 = EdPoint.INSTANCE.getL().shiftLeft(2);
            Intrinsics.checkNotNullExpressionValue(bigIntegerShiftLeft3, "shiftLeft(...)");
            bigIntegerMod = bigIntegerMod.add(bigIntegerShiftLeft3);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMod, "add(...)");
        }
        EdPoint edPoint = this.role == Role.ALICE ? M : N;
        Intrinsics.checkNotNull(bigIntegerMod);
        EdPoint edPointTimes = edPoint.times(bigIntegerMod);
        EdPoint base = EdPoint.INSTANCE.getBASE();
        Intrinsics.checkNotNull(bigIntegerShiftLeft);
        byte[] bArrEncode = base.times(bigIntegerShiftLeft).plus(edPointTimes).encode();
        this.privateKey = bigIntegerShiftLeft;
        this.passwordScalar = bigIntegerMod;
        this.passwordHash = bArrDigest;
        this.myMsg = bArrEncode;
        byte[] bArrCopyOf = Arrays.copyOf(bArrEncode, bArrEncode.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public final byte[] processMessage(byte[] theirMsg) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(theirMsg, "theirMsg");
        byte[] bArr = this.myMsg;
        if (bArr == null) {
            throw new IllegalStateException("generateMessage first".toString());
        }
        if (this.done) {
            throw new IllegalStateException("already processed".toString());
        }
        if (theirMsg.length != 32) {
            throw new IllegalArgumentException("peer message must be 32 bytes".toString());
        }
        EdPoint edPointDecode = EdPoint.INSTANCE.decode(theirMsg);
        if (edPointDecode == null) {
            throw new IllegalArgumentException("peer point not on curve".toString());
        }
        EdPoint edPoint = this.role == Role.ALICE ? N : M;
        BigInteger bigInteger = this.passwordScalar;
        Intrinsics.checkNotNull(bigInteger);
        EdPoint edPointMinus = edPointDecode.minus(edPoint.times(bigInteger));
        BigInteger bigInteger2 = this.privateKey;
        Intrinsics.checkNotNull(bigInteger2);
        byte[] bArrEncode = edPointMinus.times(bigInteger2).encode();
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_512);
        if (this.role == Role.ALICE) {
            processMessage$put(messageDigest, this.myName);
            processMessage$put(messageDigest, this.theirName);
            processMessage$put(messageDigest, bArr);
            processMessage$put(messageDigest, theirMsg);
        } else {
            processMessage$put(messageDigest, this.theirName);
            processMessage$put(messageDigest, this.myName);
            processMessage$put(messageDigest, theirMsg);
            processMessage$put(messageDigest, bArr);
        }
        processMessage$put(messageDigest, bArrEncode);
        byte[] bArr2 = this.passwordHash;
        Intrinsics.checkNotNull(bArr2);
        processMessage$put(messageDigest, bArr2);
        this.done = true;
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return bArrDigest;
    }

    private static final void processMessage$put(MessageDigest messageDigest, byte[] bArr) {
        byte[] bArr2 = new byte[8];
        long length = bArr.length;
        for (int i = 0; i < 8; i++) {
            bArr2[i] = (byte) (255 & length);
            length >>>= 8;
        }
        messageDigest.update(bArr2);
        messageDigest.update(bArr);
    }

    /* JADX INFO: compiled from: Spake2.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/Spake2$Companion;", "", "<init>", "()V", "SEED_M", "", "SEED_N", "M", "Lcom/wangzan101/mika/core/device/adb/EdPoint;", "getM$core", "()Lcom/wangzan101/mika/core/device/adb/EdPoint;", "N", "getN$core", "derivePoint", "seed", "derivePoint$core", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final EdPoint getM$core() {
            return Spake2.M;
        }

        public final EdPoint getN$core() {
            return Spake2.N;
        }

        public final EdPoint derivePoint$core(String seed) throws NoSuchAlgorithmException {
            Intrinsics.checkNotNullParameter(seed, "seed");
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
            byte[] bytes = seed.getBytes(Charsets.US_ASCII);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            while (true) {
                EdPoint.Companion companion = EdPoint.INSTANCE;
                Intrinsics.checkNotNull(bArrDigest);
                EdPoint edPointDecode = companion.decode(bArrDigest);
                if (edPointDecode != null) {
                    return edPointDecode;
                }
                bArrDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256).digest(bArrDigest);
            }
        }
    }

    static {
        EdPoint edPointDecode = EdPoint.INSTANCE.decode(EdPoint.INSTANCE.hex("5ada7e4bf6ddd9adb6626d32131c6b5c51a1e347a3478f53cfcf441b88eed12e"));
        if (edPointDecode == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        M = edPointDecode;
        EdPoint edPointDecode2 = EdPoint.INSTANCE.decode(EdPoint.INSTANCE.hex("10e3df0ae37d8e7a99b5fe74b44672103dbddcbd06af680d71329a11693bc778"));
        if (edPointDecode2 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        N = edPointDecode2;
    }
}
