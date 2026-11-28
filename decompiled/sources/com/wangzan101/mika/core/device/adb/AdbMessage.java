package com.wangzan101.mika.core.device.adb;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: AdbMessage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0010\u001a\u00020\u0007J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/AdbMessage;", "", "command", "", "arg0", "arg1", McpCategory.DATA, "", "<init>", "(III[B)V", "getCommand", "()I", "getArg0", "getArg1", "getData", "()[B", "encode", "toString", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdbMessage {
    public static final int AUTH = 1213486401;
    public static final int CLSE = 1163086915;
    public static final int CNXN = 1314410051;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final byte[] EMPTY = new byte[0];
    public static final int HEADER_SIZE = 24;
    public static final int MAX_PAYLOAD = 1048576;
    public static final int OKAY = 1497451343;
    public static final int OPEN = 1313165391;
    public static final int STLS = 1397511251;
    public static final int STLS_VERSION = 16777216;
    public static final int VERSION = 16777217;
    public static final int VERSION_SKIP_CHECKSUM = 16777217;
    public static final int WRTE = 1163154007;
    private final int arg0;
    private final int arg1;
    private final int command;
    private final byte[] data;

    public AdbMessage(int i, int i2, int i3, byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.command = i;
        this.arg0 = i2;
        this.arg1 = i3;
        this.data = data;
    }

    public /* synthetic */ AdbMessage(int i, int i2, int i3, byte[] bArr, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, (i4 & 8) != 0 ? EMPTY : bArr);
    }

    public final int getArg0() {
        return this.arg0;
    }

    public final int getArg1() {
        return this.arg1;
    }

    public final int getCommand() {
        return this.command;
    }

    public final byte[] getData() {
        return this.data;
    }

    public final byte[] encode() {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(this.data.length + 24).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.putInt(this.command).putInt(this.arg0).putInt(this.arg1).putInt(this.data.length).putInt(INSTANCE.checksum(this.data)).putInt(~this.command);
        byteBufferOrder.put(this.data);
        byte[] bArrArray = byteBufferOrder.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        return bArrArray;
    }

    public String toString() {
        return INSTANCE.name(this.command) + "(" + this.arg0 + ", " + this.arg1 + ", " + this.data.length + " bytes)";
    }

    /* JADX INFO: compiled from: AdbMessage.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0012J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0005J$\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/AdbMessage$Companion;", "", "<init>", "()V", "CNXN", "", "AUTH", "OPEN", "OKAY", "CLSE", "WRTE", "STLS", "VERSION", "VERSION_SKIP_CHECKSUM", "STLS_VERSION", "MAX_PAYLOAD", "HEADER_SIZE", "EMPTY", "", "checksum", McpCategory.DATA, "name", "", "cmd", "read", "Lcom/wangzan101/mika/core/device/adb/AdbMessage;", "input", "Ljava/io/DataInputStream;", "maxData", "verifyChecksum", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int checksum(byte[] data) {
            Intrinsics.checkNotNullParameter(data, "data");
            int i = 0;
            for (byte b : data) {
                i += b & UByte.MAX_VALUE;
            }
            return i;
        }

        public final String name(int cmd) {
            byte[] bArr = new byte[4];
            for (int i = 0; i < 4; i++) {
                bArr[i] = (byte) (cmd >>> (i * 8));
            }
            String str = new String(bArr, Charsets.US_ASCII);
            String str2 = str;
            for (int i2 = 0; i2 < str2.length(); i2++) {
                char cCharAt = str2.charAt(i2);
                if ('A' > cCharAt || cCharAt >= '[') {
                    str = null;
                    break;
                }
            }
            if (str != null) {
                return str;
            }
            String str3 = String.format("0x%08x", Arrays.copyOf(new Object[]{Integer.valueOf(cmd)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            return str3;
        }

        public static /* synthetic */ AdbMessage read$default(Companion companion, DataInputStream dataInputStream, int i, boolean z, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 1048576;
            }
            if ((i2 & 4) != 0) {
                z = false;
            }
            return companion.read(dataInputStream, i, z);
        }

        public final AdbMessage read(DataInputStream input, int maxData, boolean verifyChecksum) throws IOException {
            byte[] bArr;
            Intrinsics.checkNotNullParameter(input, "input");
            byte[] bArr2 = new byte[24];
            try {
                input.readFully(bArr2);
                ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr2).order(ByteOrder.LITTLE_ENDIAN);
                int i = byteBufferOrder.getInt();
                int i2 = byteBufferOrder.getInt();
                int i3 = byteBufferOrder.getInt();
                int i4 = byteBufferOrder.getInt();
                int i5 = byteBufferOrder.getInt();
                if (byteBufferOrder.getInt() != (~i)) {
                    throw new IOException("bad adb packet magic for " + name(i));
                }
                if (i4 < 0 || i4 > maxData) {
                    throw new IOException("adb packet too large: " + i4);
                }
                if (i4 == 0) {
                    bArr = AdbMessage.EMPTY;
                } else {
                    byte[] bArr3 = new byte[i4];
                    input.readFully(bArr3);
                    bArr = bArr3;
                }
                if (!verifyChecksum || checksum(bArr) == i5) {
                    return new AdbMessage(i, i2, i3, bArr);
                }
                throw new IOException("bad adb packet checksum");
            } catch (EOFException unused) {
                return null;
            }
        }
    }
}
