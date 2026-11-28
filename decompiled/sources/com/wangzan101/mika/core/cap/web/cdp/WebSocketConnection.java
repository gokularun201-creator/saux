package com.wangzan101.mika.core.cap.web.cdp;

import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: WebSocket.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0018\u0000 ,2\u00020\u0001:\u0001,B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0017J\b\u0010\u001e\u001a\u0004\u0018\u00010\u0017J\u001a\u0010\u001f\u001a\u00020\u001c2\b\b\u0002\u0010 \u001a\u00020\t2\b\b\u0002\u0010!\u001a\u00020\u0017J\u0006\u0010\"\u001a\u00020\u001cJ\b\u0010#\u001a\u00020\u001cH\u0016J\u0018\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020'H\u0002J\u0018\u0010(\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020'H\u0002J\u0010\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0013\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/cdp/WebSocketConnection;", "Ljava/io/Closeable;", "stream", "Lcom/wangzan101/mika/core/cap/web/cdp/CdpStream;", "input", "Ljava/io/InputStream;", "output", "Ljava/io/OutputStream;", "maxMessageBytes", "", "<init>", "(Lcom/wangzan101/mika/core/cap/web/cdp/CdpStream;Ljava/io/InputStream;Ljava/io/OutputStream;I)V", "Ljava/io/DataInputStream;", "writeLock", "", "closeSent", "", "aborted", "value", "closeCode", "getCloseCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "", "closeReason", "getCloseReason", "()Ljava/lang/String;", "sendText", "", "text", "receive", "sendClose", "code", HelperHandoff.KEY_REASON, "abort", AppAfterTask.CLOSE, "writeFrame", "opcode", "payload", "", "writeFrameLocked", "protocolError", "", "what", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebSocketConnection implements Closeable {
    public static final int CLOSE_NORMAL = 1000;
    public static final int CLOSE_NO_STATUS = 1005;
    public static final int CLOSE_PROTOCOL_ERROR = 1002;
    public static final int CLOSE_TOO_BIG = 1009;
    public static final int DEFAULT_MAX_MESSAGE_BYTES = 67108864;
    private static final String GUID = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";
    private static final int OP_BINARY = 2;
    private static final int OP_CLOSE = 8;
    private static final int OP_CONTINUATION = 0;
    private static final int OP_PING = 9;
    private static final int OP_PONG = 10;
    private static final int OP_TEXT = 1;
    private volatile boolean aborted;
    private volatile Integer closeCode;
    private volatile String closeReason;
    private volatile boolean closeSent;
    private final DataInputStream input;
    private final int maxMessageBytes;
    private final OutputStream output;
    private final CdpStream stream;
    private final Object writeLock;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final SecureRandom random = new SecureRandom();

    public /* synthetic */ WebSocketConnection(CdpStream cdpStream, InputStream inputStream, OutputStream outputStream, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cdpStream, inputStream, outputStream, i);
    }

    private WebSocketConnection(CdpStream cdpStream, InputStream inputStream, OutputStream outputStream, int i) {
        this.stream = cdpStream;
        this.output = outputStream;
        this.maxMessageBytes = i;
        this.input = new DataInputStream(inputStream);
        this.writeLock = new Object();
        this.closeReason = "";
    }

    public final Integer getCloseCode() {
        return this.closeCode;
    }

    public final String getCloseReason() {
        return this.closeReason;
    }

    public final void sendText(String text) throws WebSocketException {
        Intrinsics.checkNotNullParameter(text, "text");
        if (this.closeSent) {
            throw new WebSocketException("websocket closing", null, 2, null);
        }
        byte[] bytes = text.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        writeFrame(1, bytes);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x01ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x0163 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x011f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0002 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0101  */
    /* JADX WARN: Code duplicated, block: B:66:0x012a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x012e  */
    /* JADX WARN: Code duplicated, block: B:71:0x013b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0151  */
    /* JADX WARN: Code duplicated, block: B:96:0x0174 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final String receive() throws IOException {
        long j;
        int iIntValue;
        Object objM9749constructorimpl;
        int i;
        byte[] bArr;
        ByteArrayOutputStream byteArrayOutputStream = null;
        while (true) {
            int i2 = this.input.read();
            if (i2 < 0) {
                throw new WebSocketException("connection dropped", null, 2, null);
            }
            int unsignedByte = this.input.readUnsignedByte();
            boolean z = (i2 & 128) != 0;
            int i3 = i2 & 15;
            if ((i2 & 112) != 0) {
                protocolError("reserved bits set");
                throw new KotlinNothingValueException();
            }
            if ((unsignedByte & 128) != 0) {
                protocolError("server frame is masked");
                throw new KotlinNothingValueException();
            }
            int unsignedShort = unsignedByte & 127;
            if (unsignedShort != 126) {
                if (unsignedShort == 127) {
                    j = this.input.readLong();
                    if (j < 0) {
                        protocolError("bad frame length");
                        throw new KotlinNothingValueException();
                    }
                }
                if (i3 >= 8) {
                    if (z || j > 125) {
                        protocolError("bad control frame");
                        throw new KotlinNothingValueException();
                    }
                    int i4 = (int) j;
                    byte[] bArr2 = new byte[i4];
                    this.input.readFully(bArr2);
                    switch (i3) {
                        case 8:
                            if (i4 >= 2) {
                                this.closeCode = Integer.valueOf(((bArr2[0] & UByte.MAX_VALUE) << 8) | (bArr2[1] & UByte.MAX_VALUE));
                                this.closeReason = new String(ArraysKt.copyOfRange(bArr2, 2, i4), Charsets.UTF_8);
                            } else {
                                this.closeCode = 1005;
                            }
                            if (!this.closeSent) {
                                try {
                                    Result.Companion companion = Result.INSTANCE;
                                    WebSocketConnection webSocketConnection = this;
                                    if (i4 >= 2) {
                                        Integer num = this.closeCode;
                                        Intrinsics.checkNotNull(num);
                                        iIntValue = num.intValue();
                                    } else {
                                        iIntValue = 1000;
                                    }
                                    sendClose$default(this, iIntValue, null, 2, null);
                                    Result.m9749constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th) {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                                }
                                break;
                            }
                            abort();
                            return null;
                        case 9:
                            try {
                                Result.Companion companion3 = Result.INSTANCE;
                                WebSocketConnection webSocketConnection2 = this;
                                writeFrame(10, bArr2);
                                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th2) {
                                Result.Companion companion4 = Result.INSTANCE;
                                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th2));
                            }
                            Result.m9748boximpl(objM9749constructorimpl);
                            break;
                        case 10:
                            break;
                        default:
                            protocolError("unknown opcode " + i3);
                            throw new KotlinNothingValueException();
                    }
                } else {
                    if (i3 != 0) {
                        if (i3 == 1 && i3 != 2) {
                            protocolError("unknown opcode " + i3);
                            throw new KotlinNothingValueException();
                        }
                        if (byteArrayOutputStream != null) {
                            protocolError("new message inside fragmented message");
                            throw new KotlinNothingValueException();
                        }
                    } else if (byteArrayOutputStream == null) {
                        protocolError("unexpected continuation");
                        throw new KotlinNothingValueException();
                    }
                    if ((byteArrayOutputStream != null ? byteArrayOutputStream.size() : 0L) + j <= this.maxMessageBytes) {
                        try {
                            Result.Companion companion5 = Result.INSTANCE;
                            WebSocketConnection webSocketConnection3 = this;
                            sendClose$default(this, 1009, null, 2, null);
                            Result.m9749constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th3) {
                            Result.Companion companion6 = Result.INSTANCE;
                            Result.m9749constructorimpl(ResultKt.createFailure(th3));
                        }
                        abort();
                        throw new WebSocketException("message larger than " + this.maxMessageBytes + " bytes", null, 2, null);
                    }
                    i = (int) j;
                    bArr = new byte[i];
                    this.input.readFully(bArr);
                    if (!z && byteArrayOutputStream == null) {
                        return new String(bArr, Charsets.UTF_8);
                    }
                    if (byteArrayOutputStream == null) {
                        byteArrayOutputStream = new ByteArrayOutputStream(Math.max(i * 2, 1024));
                    }
                    byteArrayOutputStream.write(bArr);
                    if (z) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                        return new String(byteArray, Charsets.UTF_8);
                    }
                }
            } else {
                unsignedShort = this.input.readUnsignedShort();
            }
            j = unsignedShort;
            if (i3 >= 8) {
                if (z) {
                }
                protocolError("bad control frame");
                throw new KotlinNothingValueException();
            }
            if (i3 != 0) {
                if (i3 == 1) {
                }
                if (byteArrayOutputStream != null) {
                    protocolError("new message inside fragmented message");
                    throw new KotlinNothingValueException();
                }
            } else if (byteArrayOutputStream == null) {
                protocolError("unexpected continuation");
                throw new KotlinNothingValueException();
            }
            if ((byteArrayOutputStream != null ? byteArrayOutputStream.size() : 0L) + j <= this.maxMessageBytes) {
                Result.Companion companion7 = Result.INSTANCE;
                WebSocketConnection webSocketConnection4 = this;
                sendClose$default(this, 1009, null, 2, null);
                Result.m9749constructorimpl(Unit.INSTANCE);
                abort();
                throw new WebSocketException("message larger than " + this.maxMessageBytes + " bytes", null, 2, null);
            }
            i = (int) j;
            bArr = new byte[i];
            this.input.readFully(bArr);
            if (!z) {
            }
            if (byteArrayOutputStream == null) {
                byteArrayOutputStream = new ByteArrayOutputStream(Math.max(i * 2, 1024));
            }
            byteArrayOutputStream.write(bArr);
            if (z) {
                byte[] byteArray2 = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray2, "toByteArray(...)");
                return new String(byteArray2, Charsets.UTF_8);
            }
        }
    }

    public static /* synthetic */ void sendClose$default(WebSocketConnection webSocketConnection, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1000;
        }
        if ((i2 & 2) != 0) {
            str = "";
        }
        webSocketConnection.sendClose(i, str);
    }

    public final void sendClose(int code, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        byte[] bytes = reason.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        if (bytes.length > 123) {
            bytes = Arrays.copyOf(bytes, 123);
            Intrinsics.checkNotNullExpressionValue(bytes, "copyOf(...)");
        }
        synchronized (this.writeLock) {
            if (this.closeSent) {
                return;
            }
            this.closeSent = true;
            writeFrameLocked(8, ArraysKt.plus(new byte[]{(byte) (code >> 8), (byte) code}, bytes));
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void abort() {
        this.aborted = true;
        try {
            Result.Companion companion = Result.INSTANCE;
            WebSocketConnection webSocketConnection = this;
            this.stream.close();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.aborted) {
            try {
                Result.Companion companion = Result.INSTANCE;
                WebSocketConnection webSocketConnection = this;
                sendClose$default(this, 0, null, 3, null);
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
        }
        abort();
    }

    private final void writeFrame(int opcode, byte[] payload) {
        synchronized (this.writeLock) {
            writeFrameLocked(opcode, payload);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005f A[LOOP:0: B:16:0x005d->B:17:0x005f, LOOP_END] */
    private final void writeFrameLocked(int opcode, byte[] payload) throws IOException {
        int i;
        int i2;
        byte[] bArr;
        byte[] bArr2;
        int i3;
        int length = payload.length;
        byte[] bArr3 = new byte[14];
        bArr3[0] = (byte) (opcode | 128);
        int i4 = 2;
        if (length <= 125) {
            bArr3[1] = (byte) (length | 128);
        } else {
            if (length <= 65535) {
                bArr3[1] = -2;
                bArr3[2] = (byte) (length >> 8);
                bArr3[3] = (byte) length;
                i2 = 4;
            } else {
                bArr3[1] = -1;
                int i5 = 56;
                int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(56, 0, -8);
                if (progressionLastElement <= 56) {
                    while (true) {
                        i = i4 + 1;
                        bArr3[i4] = (byte) (((long) length) >> i5);
                        if (i5 == progressionLastElement) {
                            break;
                        }
                        i5 -= 8;
                        i4 = i;
                    }
                    i2 = i;
                }
            }
            bArr = new byte[4];
            random.nextBytes(bArr);
            ArraysKt.copyInto$default(bArr, bArr3, i2, 0, 0, 12, (Object) null);
            int i6 = i2 + 4;
            bArr2 = new byte[length];
            for (i3 = 0; i3 < length; i3++) {
                bArr2[i3] = (byte) (payload[i3] ^ bArr[i3 & 3]);
            }
            this.output.write(bArr3, 0, i6);
            this.output.write(bArr2);
            this.output.flush();
        }
        i2 = 2;
        bArr = new byte[4];
        random.nextBytes(bArr);
        ArraysKt.copyInto$default(bArr, bArr3, i2, 0, 0, 12, (Object) null);
        int i7 = i2 + 4;
        bArr2 = new byte[length];
        while (i3 < length) {
            bArr2[i3] = (byte) (payload[i3] ^ bArr[i3 & 3]);
        }
        this.output.write(bArr3, 0, i7);
        this.output.write(bArr2);
        this.output.flush();
    }

    private final Void protocolError(String what) throws WebSocketException {
        try {
            Result.Companion companion = Result.INSTANCE;
            WebSocketConnection webSocketConnection = this;
            sendClose$default(this, 1002, null, 2, null);
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        abort();
        throw new WebSocketException("websocket protocol error: " + what, null, 2, null);
    }

    /* JADX INFO: compiled from: WebSocket.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011J*\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00112\b\b\u0002\u0010\u001b\u001a\u00020\u00112\b\b\u0002\u0010\u001c\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/cdp/WebSocketConnection$Companion;", "", "<init>", "()V", "DEFAULT_MAX_MESSAGE_BYTES", "", "CLOSE_NORMAL", "CLOSE_PROTOCOL_ERROR", "CLOSE_NO_STATUS", "CLOSE_TOO_BIG", "OP_CONTINUATION", "OP_TEXT", "OP_BINARY", "OP_CLOSE", "OP_PING", "OP_PONG", "GUID", "", "random", "Ljava/security/SecureRandom;", "acceptFor", "key", "connect", "Lcom/wangzan101/mika/core/cap/web/cdp/WebSocketConnection;", "stream", "Lcom/wangzan101/mika/core/cap/web/cdp/CdpStream;", "path", "host", "maxMessageBytes", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String acceptFor(String key) throws NoSuchAlgorithmException {
            Intrinsics.checkNotNullParameter(key, "key");
            Base64.Encoder encoder = Base64.getEncoder();
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_1);
            byte[] bytes = (key + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").getBytes(Charsets.US_ASCII);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String strEncodeToString = encoder.encodeToString(messageDigest.digest(bytes));
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
            return strEncodeToString;
        }

        public static /* synthetic */ WebSocketConnection connect$default(Companion companion, CdpStream cdpStream, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                str2 = "localhost";
            }
            if ((i2 & 8) != 0) {
                i = 67108864;
            }
            return companion.connect(cdpStream, str, str2, i);
        }

        public final WebSocketConnection connect(CdpStream stream, String path, String host, int maxMessageBytes) throws WebSocketException {
            String str;
            List listSplit$default;
            Intrinsics.checkNotNullParameter(stream, "stream");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(host, "host");
            try {
                Base64.Encoder encoder = Base64.getEncoder();
                byte[] bArr = new byte[16];
                WebSocketConnection.random.nextBytes(bArr);
                String strEncodeToString = encoder.encodeToString(bArr);
                OutputStream output = stream.getOutput();
                byte[] bytes = ("GET " + path + " HTTP/1.1\r\nHost: " + host + "\r\nUpgrade: websocket\r\nConnection: Upgrade\r\nSec-WebSocket-Key: " + strEncodeToString + "\r\nSec-WebSocket-Version: 13\r\n\r\n").getBytes(Charsets.US_ASCII);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                output.write(bytes);
                stream.getOutput().flush();
                InputStream input = stream.getInput();
                BufferedInputStream bufferedInputStream = input instanceof BufferedInputStream ? (BufferedInputStream) input : new BufferedInputStream(input, 65536);
                String line = Http.INSTANCE.readLine(bufferedInputStream);
                if (line == null) {
                    throw new WebSocketException("no handshake response", null, 2, null);
                }
                if (!Intrinsics.areEqual(CollectionsKt.getOrNull(StringsKt.split$default((CharSequence) line, new char[]{' '}, false, 0, 6, (Object) null), 1), "101")) {
                    throw new WebSocketException("handshake rejected: " + line, null, 2, null);
                }
                Map<String, String> headers = Http.INSTANCE.readHeaders(bufferedInputStream);
                if (StringsKt.equals(headers.get("upgrade"), "websocket", true) && (str = headers.get("connection")) != null && (listSplit$default = StringsKt.split$default((CharSequence) str, new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null)) != null) {
                    List list = listSplit$default;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (StringsKt.equals(StringsKt.trim((CharSequence) it.next()).toString(), "upgrade", true)) {
                                String str2 = headers.get("sec-websocket-accept");
                                Intrinsics.checkNotNull(strEncodeToString);
                                if (!Intrinsics.areEqual(str2, acceptFor(strEncodeToString))) {
                                    throw new WebSocketException("bad Sec-WebSocket-Accept", null, 2, null);
                                }
                                if (headers.get("sec-websocket-extensions") != null) {
                                    throw new WebSocketException("unexpected websocket extension", null, 2, null);
                                }
                                return new WebSocketConnection(stream, bufferedInputStream, stream.getOutput(), maxMessageBytes, null);
                            }
                        }
                    }
                }
                throw new WebSocketException("handshake missing upgrade headers", null, 2, null);
            } catch (IOException e) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    stream.close();
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                WebSocketException webSocketException = e instanceof WebSocketException ? (WebSocketException) e : null;
                if (webSocketException != null) {
                    throw webSocketException;
                }
                throw new WebSocketException("handshake failed: " + e.getMessage(), e);
            }
        }
    }
}
