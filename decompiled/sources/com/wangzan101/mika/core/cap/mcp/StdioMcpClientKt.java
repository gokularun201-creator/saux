package com.wangzan101.mika.core.cap.mcp;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StdioMcpClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0004"}, d2 = {"parseStdioCommand", "", "", "line", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StdioMcpClientKt {
    public static final List<String> parseStdioCommand(String line) throws McpClientException {
        Intrinsics.checkNotNullParameter(line, "line");
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        int length = line.length();
        Character chValueOf = null;
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = line.charAt(i);
            if (z) {
                sb.append(cCharAt);
                booleanRef.element = true;
                z = false;
            } else if (cCharAt == '\\' && (chValueOf == null || chValueOf.charValue() != '\'')) {
                booleanRef.element = true;
                z = true;
            } else if (chValueOf != null) {
                if (cCharAt == chValueOf.charValue()) {
                    chValueOf = null;
                } else {
                    sb.append(cCharAt);
                }
                booleanRef.element = true;
            } else if (cCharAt == '\'' || cCharAt == '\"') {
                chValueOf = Character.valueOf(cCharAt);
                booleanRef.element = true;
            } else if (CharsKt.isWhitespace(cCharAt)) {
                parseStdioCommand$flush(booleanRef, sb, arrayList);
            } else {
                sb.append(cCharAt);
                booleanRef.element = true;
            }
        }
        if (z) {
            sb.append('\\');
        }
        if (chValueOf != null) {
            throw new McpClientException("unclosed quote in stdio command", null, 2, null);
        }
        parseStdioCommand$flush(booleanRef, sb, arrayList);
        return arrayList;
    }

    private static final void parseStdioCommand$flush(Ref.BooleanRef booleanRef, StringBuilder sb, List<String> list) {
        if (booleanRef.element || sb.length() > 0) {
            list.add(sb.toString());
            StringsKt.clear(sb);
            booleanRef.element = false;
        }
    }
}
