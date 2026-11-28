package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.DeleteBatch;
import com.wangzan101.mika.chat.Project;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.settings.Prerequisites;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatDrawer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aã\u0005\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00010\u000b2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\b\b\u0002\u0010\u001f\u001a\u00020\u00072\u001a\b\u0002\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00010!2\b\b\u0002\u0010#\u001a\u00020\u00072\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0%2\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u0014\b\u0002\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00010\u000b2\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/2\n\b\u0002\u00100\u001a\u0004\u0018\u0001012\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u00020\u001d042\b\b\u0002\u00105\u001a\u00020\u00072\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\b\b\u0002\u00108\u001a\u00020\u00072\u000e\b\u0002\u00109\u001a\b\u0012\u0004\u0012\u00020\t0%2\u0014\b\u0002\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u000b2\u000e\b\u0002\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u0014\b\u0002\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u000b2\u001a\b\u0002\u0010=\u001a\u0014\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00010!2\b\b\u0002\u0010?\u001a\u00020@2\b\b\u0002\u0010A\u001a\u00020B2\b\b\u0002\u0010C\u001a\u00020\u00072\u0010\b\u0002\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0013H\u0007¢\u0006\u0004\bE\u0010F¨\u0006G"}, d2 = {"ChatDrawer", "", "check", "Lcom/wangzan101/mika/settings/Prerequisites$Check;", "sections", "Lcom/wangzan101/mika/chat/ui/DrawerSections;", "canSwitch", "", SearchIntents.EXTRA_QUERY, "", "onQueryChange", "Lkotlin/Function1;", "search", "Lcom/wangzan101/mika/chat/ui/DrawerSearch;", "canSearch", "searchFilter", "Lcom/wangzan101/mika/chat/ui/SearchArchiveFilter;", "onSearchFilterChange", "onNew", "Lkotlin/Function0;", "onPersonal", "onPlans", "onMemory", "onBrowser", "onTeach", "onCalls", "onScreens", "onSettings", "onOpen", "Lcom/wangzan101/mika/chat/ui/DrawerConversation;", "onAbout", "aboutDot", "onActions", "Lkotlin/Function2;", "Landroidx/compose/ui/geometry/Rect;", "selecting", UiStates.SELECTED, "", "onExitSelect", "onToggleSelect", "onSelectAll", "onDeleteSelected", "onUnarchiveSelected", "onArchiveSelected", "deleteBatch", "Lcom/wangzan101/mika/chat/DeleteBatch;", "archiveBatch", "Lcom/wangzan101/mika/chat/ui/ArchiveBatch;", "archiveUndo", "Lcom/wangzan101/mika/chat/ui/ArchiveUndo;", "onUndoArchive", "archived", "", "archivedView", "onOpenArchive", "onExitArchive", "showProjectsSection", "collapsedProjects", "onToggleProject", "onNewProject", "onNewInProject", "onProjectActions", "Lcom/wangzan101/mika/chat/Project;", "modifier", "Landroidx/compose/ui/Modifier;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "permanent", "onShowScreen", "ChatDrawer-pQ1Cjd8", "(Lcom/wangzan101/mika/settings/Prerequisites$Check;Lcom/wangzan101/mika/chat/ui/DrawerSections;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/chat/ui/DrawerSearch;ZLcom/wangzan101/mika/chat/ui/SearchArchiveFilter;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function2;ZLjava/util/Set;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/chat/DeleteBatch;Lcom/wangzan101/mika/chat/ui/ArchiveBatch;Lcom/wangzan101/mika/chat/ui/ArchiveUndo;Lkotlin/jvm/functions/Function0;Ljava/util/List;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLjava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;JZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;IIIIIII)V", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatDrawerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatDrawer_pQ1Cjd8$lambda$79(Prerequisites.Check check, DrawerSections drawerSections, boolean z, String str, Function1 function1, DrawerSearch drawerSearch, boolean z2, SearchArchiveFilter searchArchiveFilter, Function1 function2, Function0 function0, Function0 function3, Function0 function4, Function0 function5, Function0 function6, Function0 function7, Function0 function8, Function0 function9, Function0 function10, Function1 function11, Function0 function12, boolean z3, Function2 function13, boolean z4, Set set, Function0 function14, Function1 function15, Function0 function16, Function0 function17, Function0 function18, Function0 function19, DeleteBatch deleteBatch, ArchiveBatch archiveBatch, ArchiveUndo archiveUndo, Function0 function20, List list, boolean z5, Function0 function21, Function0 function22, boolean z6, Set set2, Function1 function23, Function0 function24, Function1 function25, Function2 function26, Modifier modifier, long j, boolean z7, Function0 function27, int i, int i2, int i3, int i4, int i5, int i6, int i7, Composer composer, int i8) {
        m7268ChatDrawerpQ1Cjd8(check, drawerSections, z, str, function1, drawerSearch, z2, searchArchiveFilter, function2, function0, function3, function4, function5, function6, function7, function8, function9, function10, function11, function12, z3, function13, z4, set, function14, function15, function16, function17, function18, function19, deleteBatch, archiveBatch, archiveUndo, function20, list, z5, function21, function22, z6, set2, function23, function24, function25, function26, modifier, j, z7, function27, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), RecomposeScopeImplKt.updateChangedFlags(i3), RecomposeScopeImplKt.updateChangedFlags(i4), RecomposeScopeImplKt.updateChangedFlags(i5), i6, i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatDrawer_pQ1Cjd8$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatDrawer_pQ1Cjd8$lambda$3$lambda$2(SearchArchiveFilter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatDrawer_pQ1Cjd8$lambda$21$lambda$20(DrawerConversation drawerConversation, Rect rect) {
        Intrinsics.checkNotNullParameter(drawerConversation, "<unused var>");
        Intrinsics.checkNotNullParameter(rect, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatDrawer_pQ1Cjd8$lambda$25$lambda$24(DrawerConversation it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatDrawer_pQ1Cjd8$lambda$41$lambda$40(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatDrawer_pQ1Cjd8$lambda$45$lambda$44(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatDrawer_pQ1Cjd8$lambda$47$lambda$46(Project project, Rect rect) {
        Intrinsics.checkNotNullParameter(project, "<unused var>");
        Intrinsics.checkNotNullParameter(rect, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:225:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:226:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:228:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:230:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:231:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:236:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:237:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:239:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:241:0x02de  */
    /* JADX WARN: Code duplicated, block: B:242:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:246:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:247:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:249:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:251:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:252:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:256:0x0309  */
    /* JADX WARN: Code duplicated, block: B:257:0x030e  */
    /* JADX WARN: Code duplicated, block: B:259:0x0314  */
    /* JADX WARN: Code duplicated, block: B:261:0x031a  */
    /* JADX WARN: Code duplicated, block: B:262:0x031d  */
    /* JADX WARN: Code duplicated, block: B:266:0x0327  */
    /* JADX WARN: Code duplicated, block: B:267:0x032c  */
    /* JADX WARN: Code duplicated, block: B:269:0x0332  */
    /* JADX WARN: Code duplicated, block: B:271:0x0338  */
    /* JADX WARN: Code duplicated, block: B:272:0x033b  */
    /* JADX WARN: Code duplicated, block: B:276:0x0345  */
    /* JADX WARN: Code duplicated, block: B:277:0x034a  */
    /* JADX WARN: Code duplicated, block: B:279:0x0350  */
    /* JADX WARN: Code duplicated, block: B:281:0x0356  */
    /* JADX WARN: Code duplicated, block: B:282:0x0359  */
    /* JADX WARN: Code duplicated, block: B:286:0x0363  */
    /* JADX WARN: Code duplicated, block: B:287:0x0368  */
    /* JADX WARN: Code duplicated, block: B:289:0x036e  */
    /* JADX WARN: Code duplicated, block: B:291:0x0374  */
    /* JADX WARN: Code duplicated, block: B:292:0x0377  */
    /* JADX WARN: Code duplicated, block: B:294:0x037c  */
    /* JADX WARN: Code duplicated, block: B:297:0x0382  */
    /* JADX WARN: Code duplicated, block: B:298:0x0385  */
    /* JADX WARN: Code duplicated, block: B:300:0x038b  */
    /* JADX WARN: Code duplicated, block: B:302:0x0391  */
    /* JADX WARN: Code duplicated, block: B:303:0x0394  */
    /* JADX WARN: Code duplicated, block: B:307:0x039e  */
    /* JADX WARN: Code duplicated, block: B:308:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:310:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:312:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:313:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:318:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:319:0x03be  */
    /* JADX WARN: Code duplicated, block: B:321:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:323:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:324:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:329:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:330:0x03db  */
    /* JADX WARN: Code duplicated, block: B:332:0x03df  */
    /* JADX WARN: Code duplicated, block: B:334:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:335:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:340:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:341:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:343:0x0400  */
    /* JADX WARN: Code duplicated, block: B:345:0x0406  */
    /* JADX WARN: Code duplicated, block: B:346:0x0409  */
    /* JADX WARN: Code duplicated, block: B:350:0x0411  */
    /* JADX WARN: Code duplicated, block: B:351:0x0416  */
    /* JADX WARN: Code duplicated, block: B:353:0x041c  */
    /* JADX WARN: Code duplicated, block: B:355:0x0422  */
    /* JADX WARN: Code duplicated, block: B:356:0x0425  */
    /* JADX WARN: Code duplicated, block: B:360:0x042d  */
    /* JADX WARN: Code duplicated, block: B:361:0x0432  */
    /* JADX WARN: Code duplicated, block: B:363:0x0438  */
    /* JADX WARN: Code duplicated, block: B:365:0x043e  */
    /* JADX WARN: Code duplicated, block: B:366:0x0441  */
    /* JADX WARN: Code duplicated, block: B:370:0x0449  */
    /* JADX WARN: Code duplicated, block: B:371:0x044e  */
    /* JADX WARN: Code duplicated, block: B:373:0x0454  */
    /* JADX WARN: Code duplicated, block: B:375:0x045a  */
    /* JADX WARN: Code duplicated, block: B:376:0x045d  */
    /* JADX WARN: Code duplicated, block: B:380:0x0465  */
    /* JADX WARN: Code duplicated, block: B:381:0x046a  */
    /* JADX WARN: Code duplicated, block: B:383:0x0470  */
    /* JADX WARN: Code duplicated, block: B:385:0x0476  */
    /* JADX WARN: Code duplicated, block: B:386:0x0479  */
    /* JADX WARN: Code duplicated, block: B:390:0x0481  */
    /* JADX WARN: Code duplicated, block: B:391:0x0486  */
    /* JADX WARN: Code duplicated, block: B:393:0x048c  */
    /* JADX WARN: Code duplicated, block: B:395:0x0492  */
    /* JADX WARN: Code duplicated, block: B:396:0x0495  */
    /* JADX WARN: Code duplicated, block: B:398:0x049a  */
    /* JADX WARN: Code duplicated, block: B:401:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:402:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:404:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:406:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:407:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:409:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:412:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:413:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:415:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:417:0x04da  */
    /* JADX WARN: Code duplicated, block: B:418:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:423:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:424:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:426:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:428:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:429:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:434:0x0509  */
    /* JADX WARN: Code duplicated, block: B:435:0x050e  */
    /* JADX WARN: Code duplicated, block: B:437:0x0514  */
    /* JADX WARN: Code duplicated, block: B:440:0x051d  */
    /* JADX WARN: Code duplicated, block: B:445:0x0528  */
    /* JADX WARN: Code duplicated, block: B:447:0x052c  */
    /* JADX WARN: Code duplicated, block: B:449:0x0535  */
    /* JADX WARN: Code duplicated, block: B:450:0x0538  */
    /* JADX WARN: Code duplicated, block: B:453:0x0540  */
    /* JADX WARN: Code duplicated, block: B:456:0x054a  */
    /* JADX WARN: Code duplicated, block: B:457:0x054f  */
    /* JADX WARN: Code duplicated, block: B:459:0x0555  */
    /* JADX WARN: Code duplicated, block: B:461:0x055b  */
    /* JADX WARN: Code duplicated, block: B:462:0x055e  */
    /* JADX WARN: Code duplicated, block: B:466:0x0566  */
    /* JADX WARN: Code duplicated, block: B:467:0x056b  */
    /* JADX WARN: Code duplicated, block: B:469:0x0571  */
    /* JADX WARN: Code duplicated, block: B:471:0x0577  */
    /* JADX WARN: Code duplicated, block: B:472:0x057a  */
    /* JADX WARN: Code duplicated, block: B:476:0x0588  */
    /* JADX WARN: Code duplicated, block: B:488:0x060f  */
    /* JADX WARN: Code duplicated, block: B:490:0x0616  */
    /* JADX WARN: Code duplicated, block: B:497:0x0680 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:498:0x0682  */
    /* JADX WARN: Code duplicated, block: B:499:0x0685  */
    /* JADX WARN: Code duplicated, block: B:502:0x068c  */
    /* JADX WARN: Code duplicated, block: B:504:0x069b  */
    /* JADX WARN: Code duplicated, block: B:506:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:508:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:509:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:511:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:512:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:514:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:515:0x06be  */
    /* JADX WARN: Code duplicated, block: B:517:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:519:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:521:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:524:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:526:0x0701  */
    /* JADX WARN: Code duplicated, block: B:528:0x0710  */
    /* JADX WARN: Code duplicated, block: B:531:0x0718  */
    /* JADX WARN: Code duplicated, block: B:533:0x072c  */
    /* JADX WARN: Code duplicated, block: B:535:0x073b  */
    /* JADX WARN: Code duplicated, block: B:538:0x0743  */
    /* JADX WARN: Code duplicated, block: B:540:0x0757  */
    /* JADX WARN: Code duplicated, block: B:542:0x0766  */
    /* JADX WARN: Code duplicated, block: B:544:0x076c  */
    /* JADX WARN: Code duplicated, block: B:546:0x0780  */
    /* JADX WARN: Code duplicated, block: B:548:0x078f  */
    /* JADX WARN: Code duplicated, block: B:550:0x0795  */
    /* JADX WARN: Code duplicated, block: B:552:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:554:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:556:0x07be  */
    /* JADX WARN: Code duplicated, block: B:558:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:560:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:562:0x07e7  */
    /* JADX WARN: Code duplicated, block: B:564:0x07fb  */
    /* JADX WARN: Code duplicated, block: B:566:0x080a  */
    /* JADX WARN: Code duplicated, block: B:568:0x0810  */
    /* JADX WARN: Code duplicated, block: B:570:0x0824  */
    /* JADX WARN: Code duplicated, block: B:572:0x0833  */
    /* JADX WARN: Code duplicated, block: B:574:0x0839  */
    /* JADX WARN: Code duplicated, block: B:575:0x083b  */
    /* JADX WARN: Code duplicated, block: B:578:0x0841  */
    /* JADX WARN: Code duplicated, block: B:580:0x0855  */
    /* JADX WARN: Code duplicated, block: B:582:0x0863  */
    /* JADX WARN: Code duplicated, block: B:584:0x0869  */
    /* JADX WARN: Code duplicated, block: B:585:0x086b  */
    /* JADX WARN: Code duplicated, block: B:587:0x086f  */
    /* JADX WARN: Code duplicated, block: B:588:0x0874  */
    /* JADX WARN: Code duplicated, block: B:591:0x087a  */
    /* JADX WARN: Code duplicated, block: B:593:0x088e  */
    /* JADX WARN: Code duplicated, block: B:595:0x089c  */
    /* JADX WARN: Code duplicated, block: B:597:0x08a2  */
    /* JADX WARN: Code duplicated, block: B:599:0x08b6  */
    /* JADX WARN: Code duplicated, block: B:601:0x08c5  */
    /* JADX WARN: Code duplicated, block: B:603:0x08cb  */
    /* JADX WARN: Code duplicated, block: B:605:0x08df  */
    /* JADX WARN: Code duplicated, block: B:607:0x08ee  */
    /* JADX WARN: Code duplicated, block: B:609:0x08f4  */
    /* JADX WARN: Code duplicated, block: B:611:0x0908  */
    /* JADX WARN: Code duplicated, block: B:613:0x0917  */
    /* JADX WARN: Code duplicated, block: B:615:0x091d  */
    /* JADX WARN: Code duplicated, block: B:617:0x0931  */
    /* JADX WARN: Code duplicated, block: B:619:0x0940  */
    /* JADX WARN: Code duplicated, block: B:621:0x0946  */
    /* JADX WARN: Code duplicated, block: B:623:0x095a  */
    /* JADX WARN: Code duplicated, block: B:625:0x0969  */
    /* JADX WARN: Code duplicated, block: B:627:0x096f  */
    /* JADX WARN: Code duplicated, block: B:628:0x0971  */
    /* JADX WARN: Code duplicated, block: B:630:0x0975  */
    /* JADX WARN: Code duplicated, block: B:631:0x0978  */
    /* JADX WARN: Code duplicated, block: B:633:0x097c  */
    /* JADX WARN: Code duplicated, block: B:634:0x097f  */
    /* JADX WARN: Code duplicated, block: B:637:0x0985  */
    /* JADX WARN: Code duplicated, block: B:639:0x0999  */
    /* JADX WARN: Code duplicated, block: B:641:0x09a7  */
    /* JADX WARN: Code duplicated, block: B:643:0x09ad  */
    /* JADX WARN: Code duplicated, block: B:644:0x09b2  */
    /* JADX WARN: Code duplicated, block: B:646:0x09b6  */
    /* JADX WARN: Code duplicated, block: B:647:0x09b9  */
    /* JADX WARN: Code duplicated, block: B:650:0x09bf  */
    /* JADX WARN: Code duplicated, block: B:652:0x09d3  */
    /* JADX WARN: Code duplicated, block: B:654:0x09e1  */
    /* JADX WARN: Code duplicated, block: B:656:0x09e7  */
    /* JADX WARN: Code duplicated, block: B:658:0x09fb  */
    /* JADX WARN: Code duplicated, block: B:660:0x0a0a  */
    /* JADX WARN: Code duplicated, block: B:662:0x0a10  */
    /* JADX WARN: Code duplicated, block: B:663:0x0a12  */
    /* JADX WARN: Code duplicated, block: B:665:0x0a16  */
    /* JADX WARN: Code duplicated, block: B:666:0x0a1b  */
    /* JADX WARN: Code duplicated, block: B:668:0x0a1f  */
    /* JADX WARN: Code duplicated, block: B:670:0x0a33  */
    /* JADX WARN: Code duplicated, block: B:672:0x0a42  */
    /* JADX WARN: Code duplicated, block: B:674:0x0a48  */
    /* JADX WARN: Code duplicated, block: B:676:0x0a5c  */
    /* JADX WARN: Code duplicated, block: B:678:0x0a6b  */
    /* JADX WARN: Code duplicated, block: B:680:0x0a71  */
    /* JADX WARN: Code duplicated, block: B:682:0x0a85  */
    /* JADX WARN: Code duplicated, block: B:684:0x0a94  */
    /* JADX WARN: Code duplicated, block: B:686:0x0a9a  */
    /* JADX WARN: Code duplicated, block: B:688:0x0aae  */
    /* JADX WARN: Code duplicated, block: B:690:0x0abd  */
    /* JADX WARN: Code duplicated, block: B:692:0x0ac3  */
    /* JADX WARN: Code duplicated, block: B:693:0x0ac8  */
    /* JADX WARN: Code duplicated, block: B:696:0x0ad0  */
    /* JADX WARN: Code duplicated, block: B:697:0x0ae2  */
    /* JADX WARN: Code duplicated, block: B:699:0x0ae8  */
    /* JADX WARN: Code duplicated, block: B:700:0x0aea  */
    /* JADX WARN: Code duplicated, block: B:703:0x0b16  */
    /* JADX WARN: Code duplicated, block: B:704:0x0b29  */
    /* JADX WARN: Code duplicated, block: B:708:0x0b58  */
    /* JADX WARN: Code duplicated, block: B:709:0x0b63  */
    /* JADX WARN: Code duplicated, block: B:712:0x0b8a  */
    /* JADX WARN: Code duplicated, block: B:713:0x0b8c  */
    /* JADX WARN: Code duplicated, block: B:716:0x0b97  */
    /* JADX WARN: Code duplicated, block: B:718:0x0b9f  */
    /* JADX WARN: Code duplicated, block: B:721:0x0bb2  */
    /* JADX WARN: Code duplicated, block: B:724:0x0bbd  */
    /* JADX WARN: Code duplicated, block: B:727:0x0bc8  */
    /* JADX WARN: Code duplicated, block: B:729:0x0bd8  */
    /* JADX WARN: Code duplicated, block: B:735:0x0beb  */
    /* JADX WARN: Code duplicated, block: B:738:0x0bf3  */
    /* JADX WARN: Code duplicated, block: B:740:0x0bf6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:745:0x0c07  */
    /* JADX WARN: Code duplicated, block: B:748:0x0c1b  */
    /* JADX WARN: Code duplicated, block: B:749:0x0c22  */
    /* JADX WARN: Code duplicated, block: B:752:0x0cad  */
    /* JADX WARN: Code duplicated, block: B:755:0x0cb9  */
    /* JADX WARN: Code duplicated, block: B:756:0x0cbd  */
    /* JADX WARN: Code duplicated, block: B:759:0x0ce2  */
    /* JADX WARN: Code duplicated, block: B:761:0x0cf0  */
    /* JADX WARN: Code duplicated, block: B:764:0x0d90  */
    /* JADX WARN: Code duplicated, block: B:767:0x0d9c  */
    /* JADX WARN: Code duplicated, block: B:768:0x0da0  */
    /* JADX WARN: Code duplicated, block: B:771:0x0dc5  */
    /* JADX WARN: Code duplicated, block: B:773:0x0dd3  */
    /* JADX WARN: Code duplicated, block: B:776:0x0eb6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:779:0x0ecb  */
    /* JADX WARN: Code duplicated, block: B:782:0x0eda  */
    /* JADX WARN: Code duplicated, block: B:785:0x0f16 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:789:0x0f4c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:793:0x0fa2  */
    /* JADX WARN: Code duplicated, block: B:796:0x0fae  */
    /* JADX WARN: Code duplicated, block: B:797:0x0fb2  */
    /* JADX WARN: Code duplicated, block: B:800:0x0fd7  */
    /* JADX WARN: Code duplicated, block: B:802:0x0fe5  */
    /* JADX WARN: Code duplicated, block: B:806:0x104e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:811:0x108f  */
    /* JADX WARN: Code duplicated, block: B:812:0x109b  */
    /* JADX WARN: Code duplicated, block: B:815:0x10aa  */
    /* JADX WARN: Code duplicated, block: B:816:0x10ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:817:0x10af  */
    /* JADX WARN: Code duplicated, block: B:818:0x10b2  */
    /* JADX WARN: Code duplicated, block: B:820:0x10be  */
    /* JADX WARN: Code duplicated, block: B:821:0x10c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:822:0x10c3  */
    /* JADX WARN: Code duplicated, block: B:823:0x10c6  */
    /* JADX WARN: Code duplicated, block: B:825:0x10d2  */
    /* JADX WARN: Code duplicated, block: B:826:0x10d5  */
    /* JADX WARN: Code duplicated, block: B:828:0x10e1  */
    /* JADX WARN: Code duplicated, block: B:829:0x10e4  */
    /* JADX WARN: Code duplicated, block: B:832:0x10f6  */
    /* JADX WARN: Code duplicated, block: B:834:0x10fe  */
    /* JADX WARN: Code duplicated, block: B:837:0x111f  */
    /* JADX WARN: Code duplicated, block: B:838:0x1121  */
    /* JADX WARN: Code duplicated, block: B:841:0x1128  */
    /* JADX WARN: Code duplicated, block: B:845:0x1135  */
    /* JADX WARN: Code duplicated, block: B:848:0x1159  */
    /* JADX WARN: Code duplicated, block: B:851:0x1164  */
    /* JADX WARN: Code duplicated, block: B:855:0x11d7  */
    /* JADX WARN: Code duplicated, block: B:856:0x11d9  */
    /* JADX WARN: Code duplicated, block: B:859:0x11f0  */
    /* JADX WARN: Code duplicated, block: B:860:0x11f2  */
    /* JADX WARN: Code duplicated, block: B:863:0x11fa  */
    /* JADX WARN: Code duplicated, block: B:864:0x11fc  */
    /* JADX WARN: Code duplicated, block: B:867:0x120a  */
    /* JADX WARN: Code duplicated, block: B:868:0x120c  */
    /* JADX WARN: Code duplicated, block: B:871:0x1212  */
    /* JADX WARN: Code duplicated, block: B:872:0x1214  */
    /* JADX WARN: Code duplicated, block: B:875:0x121c  */
    /* JADX WARN: Code duplicated, block: B:876:0x121e  */
    /* JADX WARN: Code duplicated, block: B:879:0x122d  */
    /* JADX WARN: Code duplicated, block: B:880:0x122f  */
    /* JADX WARN: Code duplicated, block: B:883:0x1243  */
    /* JADX WARN: Code duplicated, block: B:884:0x1245  */
    /* JADX WARN: Code duplicated, block: B:887:0x124e  */
    /* JADX WARN: Code duplicated, block: B:888:0x1250  */
    /* JADX WARN: Code duplicated, block: B:891:0x1260  */
    /* JADX WARN: Code duplicated, block: B:892:0x1262  */
    /* JADX WARN: Code duplicated, block: B:895:0x126c  */
    /* JADX WARN: Code duplicated, block: B:896:0x126e  */
    /* JADX WARN: Code duplicated, block: B:899:0x1276  */
    /* JADX WARN: Code duplicated, block: B:900:0x1278  */
    /* JADX WARN: Code duplicated, block: B:903:0x1286  */
    /* JADX WARN: Code duplicated, block: B:904:0x1288  */
    /* JADX WARN: Code duplicated, block: B:907:0x1294  */
    /* JADX WARN: Code duplicated, block: B:908:0x1296  */
    /* JADX WARN: Code duplicated, block: B:911:0x129e  */
    /* JADX WARN: Code duplicated, block: B:912:0x12a0  */
    /* JADX WARN: Code duplicated, block: B:915:0x12aa  */
    /* JADX WARN: Code duplicated, block: B:916:0x12ac  */
    /* JADX WARN: Code duplicated, block: B:919:0x12b4  */
    /* JADX WARN: Code duplicated, block: B:921:0x12bc  */
    /* JADX WARN: Code duplicated, block: B:925:0x1330  */
    /* JADX WARN: Code duplicated, block: B:929:0x1345  */
    /* JADX WARN: Code duplicated, block: B:932:0x1357 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:935:0x136a  */
    /* JADX WARN: Code duplicated, block: B:938:0x1373  */
    /* JADX WARN: Code duplicated, block: B:939:0x13be  */
    /* JADX WARN: Code duplicated, block: B:941:0x1430  */
    /* JADX WARN: Code duplicated, block: B:944:0x143c  */
    /* JADX WARN: Code duplicated, block: B:945:0x1440  */
    /* JADX WARN: Code duplicated, block: B:948:0x1465  */
    /* JADX WARN: Code duplicated, block: B:950:0x1473  */
    /* JADX WARN: Code duplicated, block: B:953:0x14a1  */
    /* JADX WARN: Code duplicated, block: B:954:0x14e3  */
    /* JADX WARN: Code duplicated, block: B:956:0x1570  */
    /* JADX WARN: Code duplicated, block: B:959:0x157c  */
    /* JADX WARN: Code duplicated, block: B:960:0x1580  */
    /* JADX WARN: Code duplicated, block: B:963:0x15a5  */
    /* JADX WARN: Code duplicated, block: B:965:0x15b3  */
    /* JADX WARN: Code duplicated, block: B:968:0x15e4  */
    /* JADX WARN: Code duplicated, block: B:969:0x15e9  */
    /* JADX WARN: Code duplicated, block: B:972:0x1603  */
    /* JADX WARN: Code duplicated, block: B:973:0x1608  */
    /* JADX WARN: Code duplicated, block: B:978:0x167d  */
    /* JADX WARN: Code duplicated, block: B:982:0x16c9  */
    /* JADX WARN: Code duplicated, block: B:986:0x0bdf A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:988:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:696:0x0ad0
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: ChatDrawer-pQ1Cjd8, reason: not valid java name */
    public static final void m7268ChatDrawerpQ1Cjd8(final com.wangzan101.mika.settings.Prerequisites.Check r100, final com.wangzan101.mika.chat.ui.DrawerSections r101, final boolean r102, java.lang.String r103, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r104, com.wangzan101.mika.chat.ui.DrawerSearch r105, boolean r106, com.wangzan101.mika.chat.ui.SearchArchiveFilter r107, kotlin.jvm.functions.Function1<? super com.wangzan101.mika.chat.ui.SearchArchiveFilter, kotlin.Unit> r108, final kotlin.jvm.functions.Function0<kotlin.Unit> r109, kotlin.jvm.functions.Function0<kotlin.Unit> r110, kotlin.jvm.functions.Function0<kotlin.Unit> r111, kotlin.jvm.functions.Function0<kotlin.Unit> r112, kotlin.jvm.functions.Function0<kotlin.Unit> r113, kotlin.jvm.functions.Function0<kotlin.Unit> r114, kotlin.jvm.functions.Function0<kotlin.Unit> r115, kotlin.jvm.functions.Function0<kotlin.Unit> r116, final kotlin.jvm.functions.Function0<kotlin.Unit> r117, final kotlin.jvm.functions.Function1<? super com.wangzan101.mika.chat.ui.DrawerConversation, kotlin.Unit> r118, kotlin.jvm.functions.Function0<kotlin.Unit> r119, boolean r120, kotlin.jvm.functions.Function2<? super com.wangzan101.mika.chat.ui.DrawerConversation, ? super androidx.compose.ui.geometry.Rect, kotlin.Unit> r121, boolean r122, java.util.Set<java.lang.String> r123, kotlin.jvm.functions.Function0<kotlin.Unit> r124, kotlin.jvm.functions.Function1<? super com.wangzan101.mika.chat.ui.DrawerConversation, kotlin.Unit> r125, kotlin.jvm.functions.Function0<kotlin.Unit> r126, kotlin.jvm.functions.Function0<kotlin.Unit> r127, kotlin.jvm.functions.Function0<kotlin.Unit> r128, kotlin.jvm.functions.Function0<kotlin.Unit> r129, com.wangzan101.mika.chat.DeleteBatch r130, com.wangzan101.mika.chat.ui.ArchiveBatch r131, com.wangzan101.mika.chat.ui.ArchiveUndo r132, kotlin.jvm.functions.Function0<kotlin.Unit> r133, java.util.List<com.wangzan101.mika.chat.ui.DrawerConversation> r134, boolean r135, kotlin.jvm.functions.Function0<kotlin.Unit> r136, kotlin.jvm.functions.Function0<kotlin.Unit> r137, boolean r138, java.util.Set<java.lang.String> r139, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r140, kotlin.jvm.functions.Function0<kotlin.Unit> r141, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r142, kotlin.jvm.functions.Function2<? super com.wangzan101.mika.chat.Project, ? super androidx.compose.ui.geometry.Rect, kotlin.Unit> r143, androidx.compose.ui.Modifier r144, long r145, boolean r147, kotlin.jvm.functions.Function0<kotlin.Unit> r148, androidx.compose.runtime.Composer r149, final int r150, final int r151, final int r152, final int r153, final int r154, final int r155, final int r156) {
        /*
            Method dump skipped, instruction units count: 5897
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.chat.ui.ChatDrawerKt.m7268ChatDrawerpQ1Cjd8(com.wangzan101.mika.settings.Prerequisites$Check, com.wangzan101.mika.chat.ui.DrawerSections, boolean, java.lang.String, kotlin.jvm.functions.Function1, com.wangzan101.mika.chat.ui.DrawerSearch, boolean, com.wangzan101.mika.chat.ui.SearchArchiveFilter, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function2, boolean, java.util.Set, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, com.wangzan101.mika.chat.DeleteBatch, com.wangzan101.mika.chat.ui.ArchiveBatch, com.wangzan101.mika.chat.ui.ArchiveUndo, kotlin.jvm.functions.Function0, java.util.List, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, java.util.Set, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, long, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int, int, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71(boolean z, final boolean z2, DrawerSearch drawerSearch, boolean z3, final List list, List list2, DrawerSections drawerSections, boolean z4, final boolean z5, final MikaColors mikaColors, final Function1 function1, final Function2 function2, final List list3, final SearchArchiveFilter searchArchiveFilter, final String str, final Function0 function0, final Set set, final Function1 function3, final Function0 function4, final Function0 function5, Set set2, Function1 function6, Function1 function7, Function2 function8, final Function0 function9, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        if (z) {
            LazyListScope.item$default(LazyColumn, "h-search", null, ComposableSingletons$ChatDrawerKt.INSTANCE.m7394getLambda$1648335286$app_release(), 2, null);
            if (!z2) {
                LazyListScope.item$default(LazyColumn, "search-busy", null, ComposableLambdaKt.composableLambdaInstance(497212623, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer$25$4$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                        invoke(lazyItemScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope item, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(497212623, i, -1, "com.wangzan101.mika.chat.ui.ChatDrawer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatDrawer.kt:182)");
                        }
                        float f = 24;
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.drawer_busy, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(6), 2, null), mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 48, 1572864, 65528);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 2, null);
            }
            if (drawerSearch == null || drawerSearch.getSearching()) {
                LazyListScope.item$default(LazyColumn, "searching", null, ComposableSingletons$ChatDrawerKt.INSTANCE.m7395getLambda$1828776520$app_release(), 2, null);
            }
            final List<DrawerConversation> hits = drawerSearch != null ? drawerSearch.getHits() : null;
            if (hits == null) {
                hits = CollectionsKt.emptyList();
            }
            final Function1 function10 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChatDrawerKt.ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$56((DrawerConversation) obj);
                }
            };
            final ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$1 chatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$1 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$1
                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(DrawerConversation drawerConversation) {
                    return null;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke((DrawerConversation) obj);
                }
            };
            final List<DrawerConversation> list4 = hits;
            LazyColumn.items(hits.size(), new Function1<Integer, Object>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int i) {
                    return function10.invoke(hits.get(i));
                }
            }, new Function1<Integer, Object>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int i) {
                    return chatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$1.invoke(hits.get(i));
                }
            }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                    invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                    int i3;
                    ComposerKt.sourceInformation(composer, "C152@7074L22:LazyDsl.kt#428nma");
                    if ((i2 & 6) == 0) {
                        i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                    } else {
                        i3 = i2;
                    }
                    if ((i2 & 48) == 0) {
                        i3 |= composer.changed(i) ? 32 : 16;
                    }
                    if ((i3 & 147) == 146 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-632812321, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                    }
                    DrawerConversation drawerConversation = (DrawerConversation) list4.get(i);
                    composer.startReplaceGroup(980227991);
                    DrawerRowsKt.ConversationEntry(drawerConversation, function1, function2, list3, false, false, null, searchArchiveFilter != SearchArchiveFilter.Archived, true, composer, 100663296, 112);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            if (drawerSearch != null && !drawerSearch.getSearching() && drawerSearch.getHits().isEmpty()) {
                LazyListScope.item$default(LazyColumn, "search-empty", null, ComposableLambdaKt.composableLambdaInstance(822095703, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer$25$4$1$4
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                        invoke(lazyItemScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope item, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(822095703, i, -1, "com.wangzan101.mika.chat.ui.ChatDrawer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatDrawer.kt:195)");
                        }
                        ChatSearchKt.SearchEmpty(str, composer, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 2, null);
            }
            if (drawerSearch != null && drawerSearch.getTruncated()) {
                LazyListScope.item$default(LazyColumn, "search-more", null, ComposableSingletons$ChatDrawerKt.INSTANCE.m7398getLambda$821999370$app_release(), 2, null);
            }
        } else if (z3) {
            LazyListScope.item$default(LazyColumn, "h-archive", null, ComposableLambdaKt.composableLambdaInstance(-927239167, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer$25$4$1$5
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-927239167, i, -1, "com.wangzan101.mika.chat.ui.ChatDrawer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatDrawer.kt:201)");
                    }
                    DrawerBarsKt.ArchiveHeader(list.size(), function0, composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 2, null);
            if (list.isEmpty()) {
                LazyListScope.item$default(LazyColumn, "archive-empty", null, ComposableSingletons$ChatDrawerKt.INSTANCE.m7397getLambda$640000698$app_release(), 2, null);
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                final ArchiveGroup archiveGroup = (ArchiveGroup) it.next();
                LazyListScope.item$default(LazyColumn, "h-archive-" + archiveGroup.getPeriod().name(), null, ComposableLambdaKt.composableLambdaInstance(1803205767, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer$25$4$1$6$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                        invoke(lazyItemScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope item, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1803205767, i, -1, "com.wangzan101.mika.chat.ui.ChatDrawer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatDrawer.kt:204)");
                        }
                        DrawerBarsKt.SectionLabel(DrawerModelKt.archivePeriodLabel(archiveGroup.getPeriod()), composer, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 2, null);
                final List<DrawerConversation> rows = archiveGroup.getRows();
                final Function1 function11 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatDrawerKt.ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$60$lambda$58((DrawerConversation) obj);
                    }
                };
                final ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$60$$inlined$items$default$1 chatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$60$$inlined$items$default$1 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$60$$inlined$items$default$1
                    @Override // kotlin.jvm.functions.Function1
                    public final Void invoke(DrawerConversation drawerConversation) {
                        return null;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke((DrawerConversation) obj);
                    }
                };
                LazyColumn.items(rows.size(), new Function1<Integer, Object>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$60$$inlined$items$default$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                        return invoke(num.intValue());
                    }

                    public final Object invoke(int i) {
                        return function11.invoke(rows.get(i));
                    }
                }, new Function1<Integer, Object>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$60$$inlined$items$default$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                        return invoke(num.intValue());
                    }

                    public final Object invoke(int i) {
                        return chatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$60$$inlined$items$default$1.invoke(rows.get(i));
                    }
                }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$60$$inlined$items$default$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                        invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                        int i3;
                        ComposerKt.sourceInformation(composer, "C152@7074L22:LazyDsl.kt#428nma");
                        if ((i2 & 6) == 0) {
                            i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                        } else {
                            i3 = i2;
                        }
                        if ((i2 & 48) == 0) {
                            i3 |= composer.changed(i) ? 32 : 16;
                        }
                        if ((i3 & 147) == 146 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-632812321, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                        }
                        DrawerConversation drawerConversation = (DrawerConversation) rows.get(i);
                        composer.startReplaceGroup(1591520979);
                        DrawerRowsKt.ConversationEntry(drawerConversation, function1, function2, null, z5, CollectionsKt.contains(set, drawerConversation.getId()), function3, false, true, composer, 113246208, 8);
                        composer.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }));
            }
        } else {
            if (!drawerSections.getRunning().isEmpty()) {
                LazyListScope.item$default(LazyColumn, "h-running", null, ComposableLambdaKt.composableLambdaInstance(635852838, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer$25$4$1$7
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                        invoke(lazyItemScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope item, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(635852838, i, -1, "com.wangzan101.mika.chat.ui.ChatDrawer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatDrawer.kt:215)");
                        }
                        DrawerBarsKt.RunningLabel(function4, composer, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 2, null);
                final List<DrawerConversation> running = drawerSections.getRunning();
                final Function1 function12 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatDrawerKt.ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$61((DrawerConversation) obj);
                    }
                };
                final ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$5 chatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$5 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$5
                    @Override // kotlin.jvm.functions.Function1
                    public final Void invoke(DrawerConversation drawerConversation) {
                        return null;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke((DrawerConversation) obj);
                    }
                };
                LazyColumn.items(running.size(), new Function1<Integer, Object>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                        return invoke(num.intValue());
                    }

                    public final Object invoke(int i) {
                        return function12.invoke(running.get(i));
                    }
                }, new Function1<Integer, Object>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                        return invoke(num.intValue());
                    }

                    public final Object invoke(int i) {
                        return chatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$5.invoke(running.get(i));
                    }
                }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                        invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                        int i3;
                        ComposerKt.sourceInformation(composer, "C152@7074L22:LazyDsl.kt#428nma");
                        if ((i2 & 6) == 0) {
                            i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                        } else {
                            i3 = i2;
                        }
                        if ((i2 & 48) == 0) {
                            i3 |= composer.changed(i) ? 32 : 16;
                        }
                        if ((i3 & 147) == 146 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-632812321, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                        }
                        DrawerConversation drawerConversation = (DrawerConversation) running.get(i);
                        composer.startReplaceGroup(-1861971027);
                        DrawerRowsKt.ConversationEntry(drawerConversation, function1, function2, null, z5, CollectionsKt.contains(set, drawerConversation.getId()), function3, false, true, composer, 100663296, 136);
                        composer.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }));
            }
            if (z4) {
                LazyListScope.item$default(LazyColumn, "h-projects", null, ComposableLambdaKt.composableLambdaInstance(731756367, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer$25$4$1$10
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                        invoke(lazyItemScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope item, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(731756367, i, -1, "com.wangzan101.mika.chat.ui.ChatDrawer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatDrawer.kt:221)");
                        }
                        DrawerProjectsKt.ProjectsHeader(z2, function5, composer, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 2, null);
                for (final DrawerProjectGroup drawerProjectGroup : drawerSections.getProjects()) {
                    boolean zContains = set2.contains(drawerProjectGroup.getProject().getId());
                    LazyListScope.item$default(LazyColumn, "proj-h-" + drawerProjectGroup.getProject().getId(), null, ComposableLambdaKt.composableLambdaInstance(1430167163, true, new ChatDrawerKt$ChatDrawer$25$4$1$11$1(drawerProjectGroup, zContains, z2, function6, function7, function8)), 2, null);
                    if (!zContains) {
                        if (drawerProjectGroup.getRows().isEmpty()) {
                            LazyListScope.item$default(LazyColumn, "proj-empty-" + drawerProjectGroup.getProject().getId(), null, ComposableLambdaKt.composableLambdaInstance(-1946234383, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer$25$4$1$11$2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                    invoke(lazyItemScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(LazyItemScope item, Composer composer, int i) {
                                    Intrinsics.checkNotNullParameter(item, "$this$item");
                                    if ((i & 17) == 16 && composer.getSkipping()) {
                                        composer.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1946234383, i, -1, "com.wangzan101.mika.chat.ui.ChatDrawer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatDrawer.kt:238)");
                                    }
                                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.drawer_project_empty, composer, 0), PaddingKt.m686paddingqDBjuR0(Modifier.INSTANCE, Dp.m6302constructorimpl(36), Dp.m6302constructorimpl(2), Dp.m6302constructorimpl(20), Dp.m6302constructorimpl(6)), mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 0, 1572864, 65528);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }), 2, null);
                        } else {
                            final List<DrawerConversation> rows2 = drawerProjectGroup.getRows();
                            final Function1 function13 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$$ExternalSyntheticLambda26
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChatDrawerKt.ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$65$lambda$63(drawerProjectGroup, (DrawerConversation) obj);
                                }
                            };
                            final ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$65$$inlined$items$default$1 chatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$65$$inlined$items$default$1 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$65$$inlined$items$default$1
                                @Override // kotlin.jvm.functions.Function1
                                public final Void invoke(DrawerConversation drawerConversation) {
                                    return null;
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return invoke((DrawerConversation) obj);
                                }
                            };
                            LazyColumn.items(rows2.size(), new Function1<Integer, Object>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$65$$inlined$items$default$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                    return invoke(num.intValue());
                                }

                                public final Object invoke(int i) {
                                    return function13.invoke(rows2.get(i));
                                }
                            }, new Function1<Integer, Object>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$65$$inlined$items$default$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                    return invoke(num.intValue());
                                }

                                public final Object invoke(int i) {
                                    return chatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$65$$inlined$items$default$1.invoke(rows2.get(i));
                                }
                            }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$65$$inlined$items$default$4
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(4);
                                }

                                @Override // kotlin.jvm.functions.Function4
                                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                                    invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                                    int i3;
                                    ComposerKt.sourceInformation(composer, "C152@7074L22:LazyDsl.kt#428nma");
                                    if ((i2 & 6) == 0) {
                                        i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                                    } else {
                                        i3 = i2;
                                    }
                                    if ((i2 & 48) == 0) {
                                        i3 |= composer.changed(i) ? 32 : 16;
                                    }
                                    if ((i3 & 147) == 146 && composer.getSkipping()) {
                                        composer.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-632812321, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                                    }
                                    DrawerConversation drawerConversation = (DrawerConversation) rows2.get(i);
                                    composer.startReplaceGroup(-21636210);
                                    DrawerRowsKt.ConversationEntry(drawerConversation, function1, function2, null, z5, CollectionsKt.contains(set, drawerConversation.getId()), function3, false, false, composer, 0, 392);
                                    composer.endReplaceGroup();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }));
                        }
                    }
                }
            }
            Function1 function14 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChatDrawerKt.ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$66(z2, mikaColors, (LazyListScope) obj);
                }
            };
            if (!drawerSections.getPinned().isEmpty()) {
                LazyListScope.item$default(LazyColumn, "h-pinned", null, ComposableSingletons$ChatDrawerKt.INSTANCE.getLambda$1074179246$app_release(), 2, null);
                function14.invoke(LazyColumn);
                final List<DrawerConversation> pinned = drawerSections.getPinned();
                final Function1 function15 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatDrawerKt.ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$67((DrawerConversation) obj);
                    }
                };
                final ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$9 chatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$9 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$9
                    @Override // kotlin.jvm.functions.Function1
                    public final Void invoke(DrawerConversation drawerConversation) {
                        return null;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke((DrawerConversation) obj);
                    }
                };
                LazyColumn.items(pinned.size(), new Function1<Integer, Object>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$10
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                        return invoke(num.intValue());
                    }

                    public final Object invoke(int i) {
                        return function15.invoke(pinned.get(i));
                    }
                }, new Function1<Integer, Object>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$11
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                        return invoke(num.intValue());
                    }

                    public final Object invoke(int i) {
                        return chatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$9.invoke(pinned.get(i));
                    }
                }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$12
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                        invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                        int i3;
                        ComposerKt.sourceInformation(composer, "C152@7074L22:LazyDsl.kt#428nma");
                        if ((i2 & 6) == 0) {
                            i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                        } else {
                            i3 = i2;
                        }
                        if ((i2 & 48) == 0) {
                            i3 |= composer.changed(i) ? 32 : 16;
                        }
                        if ((i3 & 147) == 146 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-632812321, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                        }
                        DrawerConversation drawerConversation = (DrawerConversation) pinned.get(i);
                        composer.startReplaceGroup(604014538);
                        DrawerRowsKt.ConversationEntry(drawerConversation, function1, function2, null, z5, CollectionsKt.contains(set, drawerConversation.getId()), function3, false, false, composer, 0, 392);
                        composer.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }));
            }
            if (!drawerSections.getRecent().isEmpty()) {
                LazyListScope.item$default(LazyColumn, "h-recent", null, ComposableSingletons$ChatDrawerKt.INSTANCE.getLambda$1416602125$app_release(), 2, null);
                if (drawerSections.getPinned().isEmpty()) {
                    function14.invoke(LazyColumn);
                }
                final List<DrawerConversation> recent = drawerSections.getRecent();
                final Function1 function16 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatDrawerKt.ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$69((DrawerConversation) obj);
                    }
                };
                final ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$13 chatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$13 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$13
                    @Override // kotlin.jvm.functions.Function1
                    public final Void invoke(DrawerConversation drawerConversation) {
                        return null;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke((DrawerConversation) obj);
                    }
                };
                LazyColumn.items(recent.size(), new Function1<Integer, Object>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$14
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                        return invoke(num.intValue());
                    }

                    public final Object invoke(int i) {
                        return function16.invoke(recent.get(i));
                    }
                }, new Function1<Integer, Object>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$15
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                        return invoke(num.intValue());
                    }

                    public final Object invoke(int i) {
                        return chatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$13.invoke(recent.get(i));
                    }
                }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$$inlined$items$default$16
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                        invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                        int i3;
                        ComposerKt.sourceInformation(composer, "C152@7074L22:LazyDsl.kt#428nma");
                        if ((i2 & 6) == 0) {
                            i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                        } else {
                            i3 = i2;
                        }
                        if ((i2 & 48) == 0) {
                            i3 |= composer.changed(i) ? 32 : 16;
                        }
                        if ((i3 & 147) == 146 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-632812321, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                        }
                        DrawerConversation drawerConversation = (DrawerConversation) recent.get(i);
                        composer.startReplaceGroup(1176674827);
                        DrawerRowsKt.ConversationEntry(drawerConversation, function1, function2, null, z5, CollectionsKt.contains(set, drawerConversation.getId()), function3, false, false, composer, 0, 392);
                        composer.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }));
            }
        }
        if (!z && !z5 && !z3 && !list.isEmpty()) {
            LazyListScope.item$default(LazyColumn, "archive-entry", null, ComposableLambdaKt.composableLambdaInstance(731512435, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer$25$4$1$16
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(731512435, i, -1, "com.wangzan101.mika.chat.ui.ChatDrawer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatDrawer.kt:288)");
                    }
                    DrawerBarsKt.ArchiveEntry(list.size(), function9, composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 2, null);
        }
        LazyListScope.item$default(LazyColumn, "end", null, ComposableSingletons$ChatDrawerKt.INSTANCE.m7396getLambda$329679483$app_release(), 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$56(DrawerConversation it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "s-" + it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$60$lambda$58(DrawerConversation it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "a-" + it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$61(DrawerConversation it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "r-" + it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$65$lambda$63(DrawerProjectGroup drawerProjectGroup, DrawerConversation it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "proj-" + drawerProjectGroup.getProject().getId() + "-" + it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$66(boolean z, final MikaColors mikaColors, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "<this>");
        if (!z) {
            LazyListScope.item$default(lazyListScope, "busy", null, ComposableLambdaKt.composableLambdaInstance(-667936467, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer$25$4$1$busyNote$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-667936467, i, -1, "com.wangzan101.mika.chat.ui.ChatDrawer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatDrawer.kt:259)");
                    }
                    float f = 24;
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.drawer_busy, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(6), 2, null), mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 48, 1572864, 65528);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$67(DrawerConversation it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "p-" + it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object ChatDrawer_pQ1Cjd8$lambda$78$lambda$72$lambda$71$lambda$69(DrawerConversation it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "c-" + it.getId();
    }
}
