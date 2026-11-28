package com.wangzan101.mika.calls;

import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/*  JADX ERROR: Error in decompile pass: KotlinMetadataDecompile
    jadx.core.utils.exceptions.JadxRuntimeException: CodeVar not initialized for name set in SSAVar: r10v0 ??
    	at jadx.core.dex.instructions.args.SSAVar.setName(SSAVar.java:216)
    	at jadx.core.dex.instructions.args.RegisterArg.setName(RegisterArg.java:111)
    	at jadx.plugins.kotlin.metadata.pass.KotlinMetadataDecompilePass.renameMethodArgs(KotlinMetadataDecompilePass.kt:54)
    	at jadx.plugins.kotlin.metadata.pass.KotlinMetadataDecompilePass.visit(KotlinMetadataDecompilePass.kt:34)
    */
/* JADX INFO: compiled from: CallPlaybackTruncation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001dBV\b\u0000\u0012K\u0010\u0002\u001aG\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0003¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u0018J\u0015\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0002\b\u001cRS\u0010\u0002\u001aG\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/calls/CallPlaybackTruncation;", "", "truncate", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "itemId", "", "contentIndex", "playedMs", "", "<init>", "(Lkotlin/jvm/functions/Function3;)V", "parts", "", "Lcom/wangzan101/mika/calls/CallPlaybackTruncation$Part;", "hasAudio", "getHasAudio$app_release", "()Z", "observe", "", NotificationCompat.CATEGORY_EVENT, "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "observe$app_release", "interrupt", "playedFrames", "", "interrupt$app_release", "Part", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallPlaybackTruncation {
    public static final int $stable = 8;
    private final List<Part> parts;
    private final Function3<String, Integer, Integer, Boolean> truncate;

    /* JADX WARN: Multi-variable type inference failed */
    public CallPlaybackTruncation(Function3<? super String, ? super Integer, ? super Integer, Boolean> truncate) {
        Intrinsics.checkNotNullParameter(truncate, "truncate");
        this.truncate = truncate;
        this.parts = new ArrayList();
    }

    /* JADX INFO: compiled from: CallPlaybackTruncation.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0082\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J1\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/calls/CallPlaybackTruncation$Part;", "", "itemId", "", "index", "", "frames", "", "complete", "", "<init>", "(Ljava/lang/String;IJZ)V", "getItemId", "()Ljava/lang/String;", "getIndex", "()I", "getFrames", "()J", "setFrames", "(J)V", "getComplete", "()Z", "setComplete", "(Z)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Part {
        private boolean complete;
        private long frames;
        private final int index;
        private final String itemId;

        public static /* synthetic */ Part copy$default(Part part, String str, int i, long j, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = part.itemId;
            }
            if ((i2 & 2) != 0) {
                i = part.index;
            }
            int i3 = i;
            if ((i2 & 4) != 0) {
                j = part.frames;
            }
            long j2 = j;
            if ((i2 & 8) != 0) {
                z = part.complete;
            }
            return part.copy(str, i3, j2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getItemId() {
            return this.itemId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getFrames() {
            return this.frames;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getComplete() {
            return this.complete;
        }

        public final Part copy(String itemId, int index, long frames, boolean complete) {
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            return new Part(itemId, index, frames, complete);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Part)) {
                return false;
            }
            Part part = (Part) other;
            return Intrinsics.areEqual(this.itemId, part.itemId) && this.index == part.index && this.frames == part.frames && this.complete == part.complete;
        }

        public int hashCode() {
            return (((((this.itemId.hashCode() * 31) + Integer.hashCode(this.index)) * 31) + Long.hashCode(this.frames)) * 31) + Boolean.hashCode(this.complete);
        }

        public String toString() {
            return "Part(itemId=" + this.itemId + ", index=" + this.index + ", frames=" + this.frames + ", complete=" + this.complete + ")";
        }

        public Part(String itemId, int i, long j, boolean z) {
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            this.itemId = itemId;
            this.index = i;
            this.frames = j;
            this.complete = z;
        }

        public /* synthetic */ Part(String str, int i, long j, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, (i2 & 4) != 0 ? 0L : j, (i2 & 8) != 0 ? false : z);
        }

        public final boolean getComplete() {
            return this.complete;
        }

        public final long getFrames() {
            return this.frames;
        }

        public final int getIndex() {
            return this.index;
        }

        public final String getItemId() {
            return this.itemId;
        }

        public final void setComplete(boolean z) {
            this.complete = z;
        }

        public final void setFrames(long j) {
            this.frames = j;
        }
    }

    public final boolean getHasAudio$app_release() {
        return !this.parts.isEmpty();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v0 ??, still in use, count: 1, list:
          (r8v0 ?? I:java.lang.Object) from 0x0045: INVOKE (r9v4 ?? I:java.util.List), (r8v0 ?? I:java.lang.Object) INTERFACE call: java.util.List.add(java.lang.Object):boolean A[MD:(E):boolean (c)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public final void observe$app_release(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v0 ??, still in use, count: 1, list:
          (r8v0 ?? I:java.lang.Object) from 0x0045: INVOKE (r9v4 ?? I:java.util.List), (r8v0 ?? I:java.lang.Object) INTERFACE call: java.util.List.add(java.lang.Object):boolean A[MD:(E):boolean (c)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r10v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    public final boolean interrupt$app_release(long j) {
        long jCoerceAtLeast = RangesKt.coerceAtLeast(j, 0L);
        List<Part> list = this.parts;
        boolean z = true;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (Part part : list) {
                long jMin = Math.min(jCoerceAtLeast, part.getFrames());
                jCoerceAtLeast -= jMin;
                if (!part.getComplete() || jMin != part.getFrames()) {
                    if (!this.truncate.invoke(part.getItemId(), Integer.valueOf(part.getIndex()), Integer.valueOf((int) (jMin / 24))).booleanValue()) {
                        z = false;
                        break;
                    }
                }
            }
        }
        this.parts.clear();
        return z;
    }
}
