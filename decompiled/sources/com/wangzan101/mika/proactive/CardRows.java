package com.wangzan101.mika.proactive;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProactiveLearnScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2&\u0010\u000e\u001a\"\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u000b0\u000f¢\u0006\u0002\b\u0014¢\u0006\u0002\u0010\u0015J\u001e\u0010\u0016\u001a\u00020\u000b2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0017¢\u0006\u0002\b\u0014¢\u0006\u0002\u0010\u0018R!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/proactive/CardRows;", "", "<init>", "()V", "entries", "Ljava/util/ArrayList;", "Lcom/wangzan101/mika/proactive/CardRows$Entry;", "Lkotlin/collections/ArrayList;", "getEntries", "()Ljava/util/ArrayList;", "row", "", "key", "", "content", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "first", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function3;)V", AppsAfterTask.KEY_NOTE, "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function2;)V", "Entry", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class CardRows {
    private final ArrayList<Entry> entries = new ArrayList<>();

    /* JADX INFO: compiled from: ProactiveLearnScreen.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012&\u0010\u0006\u001a\"\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0002\b\f¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0011R3\u0010\u0006\u001a\"\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0002\b\f¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/proactive/CardRows$Entry;", "", "key", "", "isRow", "", "content", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "first", "", "Landroidx/compose/runtime/Composable;", "<init>", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function3;)V", "getKey", "()Ljava/lang/String;", "()Z", "getContent", "()Lkotlin/jvm/functions/Function3;", "Lkotlin/jvm/functions/Function3;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Entry {
        public static final int $stable = 0;
        private final Function3<Boolean, Composer, Integer, Unit> content;
        private final boolean isRow;
        private final String key;

        /* JADX WARN: Multi-variable type inference failed */
        public Entry(String str, boolean z, Function3<? super Boolean, ? super Composer, ? super Integer, Unit> content) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.key = str;
            this.isRow = z;
            this.content = content;
        }

        public final Function3<Boolean, Composer, Integer, Unit> getContent() {
            return this.content;
        }

        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: isRow, reason: from getter */
        public final boolean getIsRow() {
            return this.isRow;
        }
    }

    public final ArrayList<Entry> getEntries() {
        return this.entries;
    }

    public static /* synthetic */ void row$default(CardRows cardRows, String str, Function3 function3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        cardRows.row(str, function3);
    }

    public final void row(String key, Function3<? super Boolean, ? super Composer, ? super Integer, Unit> content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.entries.add(new Entry(key, true, content));
    }

    public final void note(final Function2<? super Composer, ? super Integer, Unit> content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.entries.add(new Entry(null, false, ComposableLambdaKt.composableLambdaInstance(-283313765, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.CardRows.note.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
                invoke(bool.booleanValue(), composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z, Composer composer, int i) {
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-283313765, i, -1, "com.wangzan101.mika.proactive.CardRows.note.<anonymous> (ProactiveLearnScreen.kt:399)");
                }
                content.invoke(composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        })));
    }
}
