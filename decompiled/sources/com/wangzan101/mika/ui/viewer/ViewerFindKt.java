package com.wangzan101.mika.ui.viewer;

import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.ui.MdBlock;
import com.wangzan101.mika.ui.TextFindKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: ViewerFind.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\r\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\u0000\u001a\u001e\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\u0000\u001a\u001a\u0010\n\u001a\u00020\u000b*\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0000¨\u0006\u000f"}, d2 = {"findInChunks", "Lcom/wangzan101/mika/ui/viewer/TextFinds;", "chunks", "", "", SearchIntents.EXTRA_QUERY, "findInBlocks", "Lcom/wangzan101/mika/ui/viewer/BlockFinds;", "blocks", "Lcom/wangzan101/mika/ui/MdBlock;", "textPieces", "", "out", "", "", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ViewerFindKt {
    public static final TextFinds findInChunks(List<String> chunks, String query) {
        Intrinsics.checkNotNullParameter(chunks, "chunks");
        Intrinsics.checkNotNullParameter(query, "query");
        if (query.length() == 0) {
            return new TextFinds(CollectionsKt.emptyList(), false);
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : chunks) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Iterator<T> it = TextFindKt.findRanges((String) obj, query, 1001 - arrayList.size()).iterator();
            while (it.hasNext()) {
                arrayList.add(new TextHit(i, (IntRange) it.next()));
            }
            if (arrayList.size() > 1000) {
                return new TextFinds(CollectionsKt.take(arrayList, 1000), true);
            }
            i = i2;
        }
        return new TextFinds(arrayList, false);
    }

    public static final BlockFinds findInBlocks(List<? extends MdBlock> blocks, String query) {
        Intrinsics.checkNotNullParameter(blocks, "blocks");
        Intrinsics.checkNotNullParameter(query, "query");
        if (query.length() == 0) {
            return new BlockFinds(CollectionsKt.emptyList(), false);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        for (Object obj : blocks) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList2.clear();
            textPieces((MdBlock) obj, arrayList2);
            Iterator it = arrayList2.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                CharSequence charSequence = (CharSequence) next;
                int i3 = 0;
                for (Object obj2 : TextFindKt.findRanges(charSequence, query, 1001 - arrayList.size())) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    arrayList.add(new BlockHit(i, charSequence, i3));
                    i3 = i4;
                }
                if (arrayList.size() > 1000) {
                    return new BlockFinds(CollectionsKt.take(arrayList, 1000), true);
                }
            }
            i = i2;
        }
        return new BlockFinds(arrayList, false);
    }

    public static final void textPieces(MdBlock mdBlock, List<CharSequence> out) {
        Intrinsics.checkNotNullParameter(mdBlock, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        if (mdBlock instanceof MdBlock.Para) {
            out.add(((MdBlock.Para) mdBlock).getText());
            return;
        }
        if (mdBlock instanceof MdBlock.Heading) {
            out.add(((MdBlock.Heading) mdBlock).getText());
            return;
        }
        if (mdBlock instanceof MdBlock.Code) {
            out.add(((MdBlock.Code) mdBlock).getCode());
            return;
        }
        if (!(mdBlock instanceof MdBlock.Quote)) {
            if (!(mdBlock instanceof MdBlock.ListBlock)) {
                if (mdBlock instanceof MdBlock.Table) {
                    List<CharSequence> list = out;
                    MdBlock.Table table = (MdBlock.Table) mdBlock;
                    CollectionsKt.addAll(list, table.getHeader());
                    Iterator<T> it = table.getRows().iterator();
                    while (it.hasNext()) {
                        CollectionsKt.addAll(list, (List) it.next());
                    }
                    return;
                }
                if (!Intrinsics.areEqual(mdBlock, MdBlock.Rule.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
            Iterator<T> it2 = ((MdBlock.ListBlock) mdBlock).getItems().iterator();
            while (it2.hasNext()) {
                Iterator it3 = ((List) it2.next()).iterator();
                while (it3.hasNext()) {
                    textPieces((MdBlock) it3.next(), out);
                }
            }
            return;
        }
        Iterator<T> it4 = ((MdBlock.Quote) mdBlock).getBlocks().iterator();
        while (it4.hasNext()) {
            textPieces((MdBlock) it4.next(), out);
        }
    }
}
