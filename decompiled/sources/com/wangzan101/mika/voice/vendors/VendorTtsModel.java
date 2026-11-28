package com.wangzan101.mika.voice.vendors;

import com.wangzan101.mika.core.model.TtsCapabilities;
import com.wangzan101.mika.core.model.TtsModel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VendorTts.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0015R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/voice/vendors/VendorTtsModel;", "Lcom/wangzan101/mika/core/model/TtsModel;", "name", "", "capabilities", "Lcom/wangzan101/mika/core/model/TtsCapabilities;", "defaultVoice", "pieceChars", "", "piece", "Lcom/wangzan101/mika/voice/vendors/PieceSynthesizer;", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/model/TtsCapabilities;Ljava/lang/String;ILcom/wangzan101/mika/voice/vendors/PieceSynthesizer;)V", "getName", "()Ljava/lang/String;", "getCapabilities", "()Lcom/wangzan101/mika/core/model/TtsCapabilities;", "synthesize", "Lcom/wangzan101/mika/core/model/TtsResponse;", "request", "Lcom/wangzan101/mika/core/model/TtsRequest;", "(Lcom/wangzan101/mika/core/model/TtsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VendorTtsModel implements TtsModel {
    public static final int $stable = 8;
    private final TtsCapabilities capabilities;
    private final String defaultVoice;
    private final String name;
    private final PieceSynthesizer piece;
    private final int pieceChars;

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorTtsModel$synthesize$1, reason: invalid class name */
    /* JADX INFO: compiled from: VendorTts.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.vendors.VendorTtsModel", f = "VendorTts.kt", i = {0, 0, 0, 0}, l = {53}, m = "synthesize", n = {"voice", "out", "speed", "rate"}, s = {"L$0", "L$1", "F$0", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        float F$0;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VendorTtsModel.this.synthesize(null, this);
        }
    }

    public VendorTtsModel(String name, TtsCapabilities capabilities, String defaultVoice, int i, PieceSynthesizer piece) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(defaultVoice, "defaultVoice");
        Intrinsics.checkNotNullParameter(piece, "piece");
        this.name = name;
        this.capabilities = capabilities;
        this.defaultVoice = defaultVoice;
        this.pieceChars = i;
        this.piece = piece;
    }

    @Override // com.wangzan101.mika.core.model.TtsModel
    public String getName() {
        return this.name;
    }

    @Override // com.wangzan101.mika.core.model.TtsModel
    public TtsCapabilities getCapabilities() {
        return this.capabilities;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0076  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00c0 -> B:34:0x00c3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.wangzan101.mika.core.model.TtsModel
    public java.lang.Object synthesize(com.wangzan101.mika.core.model.TtsRequest r19, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.model.TtsResponse> r20) {
        /*
            Method dump skipped, instruction units count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.vendors.VendorTtsModel.synthesize(com.wangzan101.mika.core.model.TtsRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
