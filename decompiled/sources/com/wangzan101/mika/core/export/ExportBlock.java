package com.wangzan101.mika.core.export;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExportContracts.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportBlock;", "", "id", "Lcom/wangzan101/mika/core/export/ExportBlockId;", "getId-Eqi0ijg", "()Ljava/lang/String;", "UserMessage", "SteerMessage", "Answer", "Lcom/wangzan101/mika/core/export/ExportBlock$Answer;", "Lcom/wangzan101/mika/core/export/ExportBlock$SteerMessage;", "Lcom/wangzan101/mika/core/export/ExportBlock$UserMessage;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ExportBlock {
    /* JADX INFO: renamed from: getId-Eqi0ijg, reason: not valid java name */
    String mo7615getIdEqi0ijg();

    /* JADX INFO: compiled from: ExportContracts.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010 \u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b!\u0010\u0013J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010\u001eJh\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0004\b)\u0010*J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001e¨\u00062"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportBlock$UserMessage;", "Lcom/wangzan101/mika/core/export/ExportBlock;", "id", "Lcom/wangzan101/mika/core/export/ExportBlockId;", "text", "", "quote", "Lcom/wangzan101/mika/core/export/QuotedText;", "page", "Lcom/wangzan101/mika/core/export/PageRef;", "attachments", "", "Lcom/wangzan101/mika/core/export/ExportAsset;", "screens", "atMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/export/QuotedText;Lcom/wangzan101/mika/core/export/PageRef;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getId-Eqi0ijg", "()Ljava/lang/String;", "Ljava/lang/String;", "getText", "getQuote", "()Lcom/wangzan101/mika/core/export/QuotedText;", "getPage", "()Lcom/wangzan101/mika/core/export/PageRef;", "getAttachments", "()Ljava/util/List;", "getScreens", "getAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component1-Eqi0ijg", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "copy-ju2SxBg", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/export/QuotedText;Lcom/wangzan101/mika/core/export/PageRef;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;)Lcom/wangzan101/mika/core/export/ExportBlock$UserMessage;", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UserMessage implements ExportBlock {
        private final Long atMs;
        private final List<ExportAsset> attachments;
        private final String id;
        private final PageRef page;
        private final QuotedText quote;
        private final List<ExportAsset> screens;
        private final String text;

        public /* synthetic */ UserMessage(String str, String str2, QuotedText quotedText, PageRef pageRef, List list, List list2, Long l, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, quotedText, pageRef, list, list2, l);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: copy-ju2SxBg$default, reason: not valid java name */
        public static /* synthetic */ UserMessage m7622copyju2SxBg$default(UserMessage userMessage, String str, String str2, QuotedText quotedText, PageRef pageRef, List list, List list2, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                str = userMessage.id;
            }
            if ((i & 2) != 0) {
                str2 = userMessage.text;
            }
            String str3 = str2;
            if ((i & 4) != 0) {
                quotedText = userMessage.quote;
            }
            QuotedText quotedText2 = quotedText;
            if ((i & 8) != 0) {
                pageRef = userMessage.page;
            }
            PageRef pageRef2 = pageRef;
            if ((i & 16) != 0) {
                list = userMessage.attachments;
            }
            List list3 = list;
            if ((i & 32) != 0) {
                list2 = userMessage.screens;
            }
            List list4 = list2;
            if ((i & 64) != 0) {
                l = userMessage.atMs;
            }
            return userMessage.m7624copyju2SxBg(str, str3, quotedText2, pageRef2, list3, list4, l);
        }

        /* JADX INFO: renamed from: component1-Eqi0ijg, reason: not valid java name and from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final QuotedText getQuote() {
            return this.quote;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final PageRef getPage() {
            return this.page;
        }

        public final List<ExportAsset> component5() {
            return this.attachments;
        }

        public final List<ExportAsset> component6() {
            return this.screens;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: copy-ju2SxBg, reason: not valid java name */
        public final UserMessage m7624copyju2SxBg(String id, String text, QuotedText quote, PageRef page, List<ExportAsset> attachments, List<ExportAsset> screens, Long atMs) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(attachments, "attachments");
            Intrinsics.checkNotNullParameter(screens, "screens");
            return new UserMessage(id, text, quote, page, attachments, screens, atMs, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserMessage)) {
                return false;
            }
            UserMessage userMessage = (UserMessage) other;
            return ExportBlockId.m7628equalsimpl0(this.id, userMessage.id) && Intrinsics.areEqual(this.text, userMessage.text) && Intrinsics.areEqual(this.quote, userMessage.quote) && Intrinsics.areEqual(this.page, userMessage.page) && Intrinsics.areEqual(this.attachments, userMessage.attachments) && Intrinsics.areEqual(this.screens, userMessage.screens) && Intrinsics.areEqual(this.atMs, userMessage.atMs);
        }

        public int hashCode() {
            int iM7629hashCodeimpl = ((ExportBlockId.m7629hashCodeimpl(this.id) * 31) + this.text.hashCode()) * 31;
            QuotedText quotedText = this.quote;
            int iHashCode = (iM7629hashCodeimpl + (quotedText == null ? 0 : quotedText.hashCode())) * 31;
            PageRef pageRef = this.page;
            int iHashCode2 = (((((iHashCode + (pageRef == null ? 0 : pageRef.hashCode())) * 31) + this.attachments.hashCode()) * 31) + this.screens.hashCode()) * 31;
            Long l = this.atMs;
            return iHashCode2 + (l != null ? l.hashCode() : 0);
        }

        public String toString() {
            return "UserMessage(id=" + ExportBlockId.m7630toStringimpl(this.id) + ", text=" + this.text + ", quote=" + this.quote + ", page=" + this.page + ", attachments=" + this.attachments + ", screens=" + this.screens + ", atMs=" + this.atMs + ")";
        }

        private UserMessage(String id, String text, QuotedText quotedText, PageRef pageRef, List<ExportAsset> attachments, List<ExportAsset> screens, Long l) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(attachments, "attachments");
            Intrinsics.checkNotNullParameter(screens, "screens");
            this.id = id;
            this.text = text;
            this.quote = quotedText;
            this.page = pageRef;
            this.attachments = attachments;
            this.screens = screens;
            this.atMs = l;
        }

        @Override // com.wangzan101.mika.core.export.ExportBlock
        /* JADX INFO: renamed from: getId-Eqi0ijg */
        public String mo7615getIdEqi0ijg() {
            return this.id;
        }

        public final String getText() {
            return this.text;
        }

        public final QuotedText getQuote() {
            return this.quote;
        }

        public final PageRef getPage() {
            return this.page;
        }

        public final List<ExportAsset> getAttachments() {
            return this.attachments;
        }

        public final List<ExportAsset> getScreens() {
            return this.screens;
        }

        public final Long getAtMs() {
            return this.atMs;
        }
    }

    /* JADX INFO: compiled from: ExportContracts.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000eJ\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JL\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportBlock$SteerMessage;", "Lcom/wangzan101/mika/core/export/ExportBlock;", "id", "Lcom/wangzan101/mika/core/export/ExportBlockId;", "text", "", "interruptedText", "finishedText", "assets", "", "Lcom/wangzan101/mika/core/export/ExportAsset;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getId-Eqi0ijg", "()Ljava/lang/String;", "Ljava/lang/String;", "getText", "getInterruptedText", "getFinishedText", "getAssets", "()Ljava/util/List;", "component1", "component1-Eqi0ijg", "component2", "component3", "component4", "component5", "copy", "copy-C0cvm2Q", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/wangzan101/mika/core/export/ExportBlock$SteerMessage;", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SteerMessage implements ExportBlock {
        private final List<ExportAsset> assets;
        private final String finishedText;
        private final String id;
        private final String interruptedText;
        private final String text;

        public /* synthetic */ SteerMessage(String str, String str2, String str3, String str4, List list, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: copy-C0cvm2Q$default, reason: not valid java name */
        public static /* synthetic */ SteerMessage m7619copyC0cvm2Q$default(SteerMessage steerMessage, String str, String str2, String str3, String str4, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = steerMessage.id;
            }
            if ((i & 2) != 0) {
                str2 = steerMessage.text;
            }
            String str5 = str2;
            if ((i & 4) != 0) {
                str3 = steerMessage.interruptedText;
            }
            String str6 = str3;
            if ((i & 8) != 0) {
                str4 = steerMessage.finishedText;
            }
            String str7 = str4;
            if ((i & 16) != 0) {
                list = steerMessage.assets;
            }
            return steerMessage.m7621copyC0cvm2Q(str, str5, str6, str7, list);
        }

        /* JADX INFO: renamed from: component1-Eqi0ijg, reason: not valid java name and from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getInterruptedText() {
            return this.interruptedText;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getFinishedText() {
            return this.finishedText;
        }

        public final List<ExportAsset> component5() {
            return this.assets;
        }

        /* JADX INFO: renamed from: copy-C0cvm2Q, reason: not valid java name */
        public final SteerMessage m7621copyC0cvm2Q(String id, String text, String interruptedText, String finishedText, List<ExportAsset> assets) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(assets, "assets");
            return new SteerMessage(id, text, interruptedText, finishedText, assets, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SteerMessage)) {
                return false;
            }
            SteerMessage steerMessage = (SteerMessage) other;
            return ExportBlockId.m7628equalsimpl0(this.id, steerMessage.id) && Intrinsics.areEqual(this.text, steerMessage.text) && Intrinsics.areEqual(this.interruptedText, steerMessage.interruptedText) && Intrinsics.areEqual(this.finishedText, steerMessage.finishedText) && Intrinsics.areEqual(this.assets, steerMessage.assets);
        }

        public int hashCode() {
            int iM7629hashCodeimpl = ((ExportBlockId.m7629hashCodeimpl(this.id) * 31) + this.text.hashCode()) * 31;
            String str = this.interruptedText;
            int iHashCode = (iM7629hashCodeimpl + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.finishedText;
            return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.assets.hashCode();
        }

        public String toString() {
            return "SteerMessage(id=" + ExportBlockId.m7630toStringimpl(this.id) + ", text=" + this.text + ", interruptedText=" + this.interruptedText + ", finishedText=" + this.finishedText + ", assets=" + this.assets + ")";
        }

        private SteerMessage(String id, String text, String str, String str2, List<ExportAsset> assets) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(assets, "assets");
            this.id = id;
            this.text = text;
            this.interruptedText = str;
            this.finishedText = str2;
            this.assets = assets;
        }

        @Override // com.wangzan101.mika.core.export.ExportBlock
        /* JADX INFO: renamed from: getId-Eqi0ijg */
        public String mo7615getIdEqi0ijg() {
            return this.id;
        }

        public final String getText() {
            return this.text;
        }

        public final String getInterruptedText() {
            return this.interruptedText;
        }

        public final String getFinishedText() {
            return this.finishedText;
        }

        public /* synthetic */ SteerMessage(String str, String str2, String str3, String str4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, (i & 16) != 0 ? CollectionsKt.emptyList() : list, null);
        }

        public final List<ExportAsset> getAssets() {
            return this.assets;
        }
    }

    /* JADX INFO: compiled from: ExportContracts.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u001f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b \u0010\u0013J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000f0\fHÆ\u0003Jf\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\fHÆ\u0001¢\u0006\u0004\b(\u0010)J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001d¨\u00061"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportBlock$Answer;", "Lcom/wangzan101/mika/core/export/ExportBlock;", "id", "Lcom/wangzan101/mika/core/export/ExportBlockId;", "markdown", "", "outcome", "Lcom/wangzan101/mika/core/export/AnswerOutcome;", "atMs", "", ProviderStore.USE_MODEL, "toolSteps", "", "Lcom/wangzan101/mika/core/export/ToolStep;", "files", "Lcom/wangzan101/mika/core/export/ExportAsset;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/export/AnswerOutcome;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getId-Eqi0ijg", "()Ljava/lang/String;", "Ljava/lang/String;", "getMarkdown", "getOutcome", "()Lcom/wangzan101/mika/core/export/AnswerOutcome;", "getAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getModel", "getToolSteps", "()Ljava/util/List;", "getFiles", "component1", "component1-Eqi0ijg", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "copy-ju2SxBg", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/export/AnswerOutcome;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/wangzan101/mika/core/export/ExportBlock$Answer;", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Answer implements ExportBlock {
        private final Long atMs;
        private final List<ExportAsset> files;
        private final String id;
        private final String markdown;
        private final String model;
        private final AnswerOutcome outcome;
        private final List<ToolStep> toolSteps;

        public /* synthetic */ Answer(String str, String str2, AnswerOutcome answerOutcome, Long l, String str3, List list, List list2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, answerOutcome, l, str3, list, list2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: copy-ju2SxBg$default, reason: not valid java name */
        public static /* synthetic */ Answer m7616copyju2SxBg$default(Answer answer, String str, String str2, AnswerOutcome answerOutcome, Long l, String str3, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = answer.id;
            }
            if ((i & 2) != 0) {
                str2 = answer.markdown;
            }
            String str4 = str2;
            if ((i & 4) != 0) {
                answerOutcome = answer.outcome;
            }
            AnswerOutcome answerOutcome2 = answerOutcome;
            if ((i & 8) != 0) {
                l = answer.atMs;
            }
            Long l2 = l;
            if ((i & 16) != 0) {
                str3 = answer.model;
            }
            String str5 = str3;
            if ((i & 32) != 0) {
                list = answer.toolSteps;
            }
            List list3 = list;
            if ((i & 64) != 0) {
                list2 = answer.files;
            }
            return answer.m7618copyju2SxBg(str, str4, answerOutcome2, l2, str5, list3, list2);
        }

        /* JADX INFO: renamed from: component1-Eqi0ijg, reason: not valid java name and from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMarkdown() {
            return this.markdown;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final AnswerOutcome getOutcome() {
            return this.outcome;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getModel() {
            return this.model;
        }

        public final List<ToolStep> component6() {
            return this.toolSteps;
        }

        public final List<ExportAsset> component7() {
            return this.files;
        }

        /* JADX INFO: renamed from: copy-ju2SxBg, reason: not valid java name */
        public final Answer m7618copyju2SxBg(String id, String markdown, AnswerOutcome outcome, Long atMs, String model, List<ToolStep> toolSteps, List<ExportAsset> files) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            Intrinsics.checkNotNullParameter(outcome, "outcome");
            Intrinsics.checkNotNullParameter(toolSteps, "toolSteps");
            Intrinsics.checkNotNullParameter(files, "files");
            return new Answer(id, markdown, outcome, atMs, model, toolSteps, files, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Answer)) {
                return false;
            }
            Answer answer = (Answer) other;
            return ExportBlockId.m7628equalsimpl0(this.id, answer.id) && Intrinsics.areEqual(this.markdown, answer.markdown) && Intrinsics.areEqual(this.outcome, answer.outcome) && Intrinsics.areEqual(this.atMs, answer.atMs) && Intrinsics.areEqual(this.model, answer.model) && Intrinsics.areEqual(this.toolSteps, answer.toolSteps) && Intrinsics.areEqual(this.files, answer.files);
        }

        public int hashCode() {
            int iM7629hashCodeimpl = ((((ExportBlockId.m7629hashCodeimpl(this.id) * 31) + this.markdown.hashCode()) * 31) + this.outcome.hashCode()) * 31;
            Long l = this.atMs;
            int iHashCode = (iM7629hashCodeimpl + (l == null ? 0 : l.hashCode())) * 31;
            String str = this.model;
            return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.toolSteps.hashCode()) * 31) + this.files.hashCode();
        }

        public String toString() {
            return "Answer(id=" + ExportBlockId.m7630toStringimpl(this.id) + ", markdown=" + this.markdown + ", outcome=" + this.outcome + ", atMs=" + this.atMs + ", model=" + this.model + ", toolSteps=" + this.toolSteps + ", files=" + this.files + ")";
        }

        private Answer(String id, String markdown, AnswerOutcome outcome, Long l, String str, List<ToolStep> toolSteps, List<ExportAsset> files) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            Intrinsics.checkNotNullParameter(outcome, "outcome");
            Intrinsics.checkNotNullParameter(toolSteps, "toolSteps");
            Intrinsics.checkNotNullParameter(files, "files");
            this.id = id;
            this.markdown = markdown;
            this.outcome = outcome;
            this.atMs = l;
            this.model = str;
            this.toolSteps = toolSteps;
            this.files = files;
        }

        @Override // com.wangzan101.mika.core.export.ExportBlock
        /* JADX INFO: renamed from: getId-Eqi0ijg */
        public String mo7615getIdEqi0ijg() {
            return this.id;
        }

        public final String getMarkdown() {
            return this.markdown;
        }

        public final AnswerOutcome getOutcome() {
            return this.outcome;
        }

        public final Long getAtMs() {
            return this.atMs;
        }

        public final String getModel() {
            return this.model;
        }

        public final List<ToolStep> getToolSteps() {
            return this.toolSteps;
        }

        public final List<ExportAsset> getFiles() {
            return this.files;
        }
    }
}
