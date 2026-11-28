package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: Interfaces.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/Described;", "", "Resolved", "Failed", "Lcom/wangzan101/mika/core/screen/uistate/Described$Failed;", "Lcom/wangzan101/mika/core/screen/uistate/Described$Resolved;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface Described {

    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/Described$Resolved;", "Lcom/wangzan101/mika/core/screen/uistate/Described;", "args", "Lkotlinx/serialization/json/JsonObject;", InterfacesKt.DESCRIBED_ELEMENT, "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", AppsAfterTask.KEY_NOTE, "<init>", "(Lkotlinx/serialization/json/JsonObject;Lcom/wangzan101/mika/core/screen/uistate/UiElement;Lkotlinx/serialization/json/JsonObject;)V", "getArgs", "()Lkotlinx/serialization/json/JsonObject;", "getElement", "()Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "getNote", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Resolved implements Described {
        private final JsonObject args;
        private final UiElement element;
        private final JsonObject note;

        public Resolved(JsonObject args, UiElement uiElement, JsonObject jsonObject) {
            Intrinsics.checkNotNullParameter(args, "args");
            this.args = args;
            this.element = uiElement;
            this.note = jsonObject;
        }

        public /* synthetic */ Resolved(JsonObject jsonObject, UiElement uiElement, JsonObject jsonObject2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(jsonObject, uiElement, (i & 4) != 0 ? null : jsonObject2);
        }

        public final JsonObject getArgs() {
            return this.args;
        }

        public final UiElement getElement() {
            return this.element;
        }

        public final JsonObject getNote() {
            return this.note;
        }
    }

    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/Described$Failed;", "Lcom/wangzan101/mika/core/screen/uistate/Described;", "result", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "<init>", "(Lcom/wangzan101/mika/core/tool/ToolExecution;)V", "getResult", "()Lcom/wangzan101/mika/core/tool/ToolExecution;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Failed implements Described {
        private final ToolExecution result;

        public Failed(ToolExecution result) {
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public final ToolExecution getResult() {
            return this.result;
        }
    }
}
