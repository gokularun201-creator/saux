package com.wangzan101.mika.files.ui;

import android.content.Context;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.NotificationCompat;
import androidx.core.os.EnvironmentCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.ConversationSummary;
import com.wangzan101.mika.chat.FileLibrarySnapshot;
import com.wangzan101.mika.chat.FileSource;
import com.wangzan101.mika.chat.InputFileSource;
import com.wangzan101.mika.chat.LibraryFile;
import com.wangzan101.mika.chat.Project;
import com.wangzan101.mika.chat.SharedFileSource;
import com.wangzan101.mika.chat.ui.ChatCopy;
import com.wangzan101.mika.chat.ui.ChatTarget;
import com.wangzan101.mika.chat.ui.ChatViewModel;
import com.wangzan101.mika.core.proactive.LearnBuffer;
import com.wangzan101.mika.task.DeviceImportStore;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.components.ActionSheetKt;
import com.wangzan101.mika.ui.components.SheetAction;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaIcons;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: FileLibraryScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001aN\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00042\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004H\u0000\u001a\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0000\u001aT\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00102\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00042\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017H\u0000\u001a\u0091\u0002\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001d\u001a\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u00102\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f0\u00172\u001a\b\u0002\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2T\b\u0002\u0010$\u001aN\b\u0001\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u0013\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00190!\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)\u0012\u0006\u0012\u0004\u0018\u00010+0%2H\b\u0002\u0010,\u001aB\b\u0001\u0012\u0004\u0012\u00020&\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u0013\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00190!\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0)\u0012\u0006\u0012\u0004\u0018\u00010+0-H\u0001¢\u0006\u0002\u0010/¨\u00060²\u0006\n\u00101\u001a\u00020(X\u008a\u008e\u0002²\u0006\u0010\u00102\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u008a\u0084\u0002²\u0006\f\u00103\u001a\u0004\u0018\u000104X\u008a\u0084\u0002²\u0006\n\u00105\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\f\u00106\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002²\u0006\n\u0010\t\u001a\u00020(X\u008a\u008e\u0002²\u0006\f\u00107\u001a\u0004\u0018\u000108X\u008a\u008e\u0002²\u0006\n\u00109\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010:\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010;\u001a\u00020\fX\u008a\u008e\u0002²\u0006\f\u0010<\u001a\u0004\u0018\u00010=X\u008a\u008e\u0002²\u0006\f\u0010>\u001a\u0004\u0018\u00010=X\u008a\u008e\u0002²\u0006\f\u0010?\u001a\u0004\u0018\u00010\fX\u008a\u008e\u0002²\u0006\n\u0010@\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010A\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010B\u001a\u00020\fX\u008a\u008e\u0002²\u0006\u0016\u0010C\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0DX\u008a\u008e\u0002²\u0006\f\u0010E\u001a\u0004\u0018\u00010(X\u008a\u008e\u0002²\u0006\n\u0010F\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010G\u001a\u00020\fX\u008a\u008e\u0002²\u0006\u0010\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00010\u0013X\u008a\u008e\u0002²\u0006\f\u0010I\u001a\u0004\u0018\u00010JX\u008a\u008e\u0002²\u0006\f\u0010K\u001a\u0004\u0018\u00010.X\u008a\u008e\u0002²\u0006\u0010\u0010L\u001a\b\u0012\u0004\u0012\u00020M0\u0013X\u008a\u0084\u0002²\u0006\f\u0010N\u001a\u0004\u0018\u00010\fX\u008a\u0084\u0002"}, d2 = {"libraryConversationDisplay", "", "id", "titles", "", "projectIds", "projectNames", "fileLibraryTarget", "Lcom/wangzan101/mika/chat/ui/ChatTarget;", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/chat/FileSource;", "input", "", "loadLibraryData", "Lcom/wangzan101/mika/files/ui/LibraryLoadResult;", "snapshot", "Lkotlin/Function0;", "Lcom/wangzan101/mika/chat/FileLibrarySnapshot;", "summaries", "", "Lcom/wangzan101/mika/chat/ConversationSummary;", "draftTitles", "fallbackTitle", "Lkotlin/Function1;", "FileLibraryScreen", "", "vm", "Lcom/wangzan101/mika/chat/ui/ChatViewModel;", "initialConversation", "fromDrawer", "onBack", "onAdded", "onOpenSource", "Lkotlin/Function2;", "conversationStore", "Lcom/wangzan101/mika/chat/ConversationStore;", "addBatch", "Lkotlin/Function6;", "Landroid/content/Context;", "Lcom/wangzan101/mika/files/ui/LibraryFileHandle;", "", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/files/ui/LibraryBatchOutcome;", "", "shareBatch", "Lkotlin/Function4;", "Lcom/wangzan101/mika/files/ui/LibraryShareOutcome;", "(Lcom/wangzan101/mika/chat/ui/ChatViewModel;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lcom/wangzan101/mika/chat/ConversationStore;Lkotlin/jvm/functions/Function6;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "app_release", "revision", "drafts", "loaded", "Lcom/wangzan101/mika/files/ui/LibraryLoaded;", SearchIntents.EXTRA_QUERY, TaskService.EXTRA_CONVERSATION, "type", "Lcom/wangzan101/mika/files/ui/LibraryFileType;", "conversationMenu", "sourceMenu", "typeMenu", "choosing", "Lcom/wangzan101/mika/files/ui/LibraryRow;", "actionsFor", "actionsAvailable", "choosingBatch", "working", "shareWorking", NotificationCompat.CATEGORY_PROGRESS, "Lkotlin/Pair;", "error", "savedElsewhere", "selecting", "selectedList", "batchResult", "Lcom/wangzan101/mika/files/ui/LibraryBatchResult;", "shareResult", "projects", "Lcom/wangzan101/mika/chat/Project;", "available"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FileLibraryScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FileLibraryScreen$lambda$13$lambda$12(String str, ChatTarget chatTarget) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(chatTarget, "<unused var>");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileLibraryScreen$lambda$135(ChatViewModel chatViewModel, String str, boolean z, Function0 function0, Function1 function1, Function2 function2, ConversationStore conversationStore, Function6 function6, Function4 function4, int i, int i2, Composer composer, int i3) {
        FileLibraryScreen(chatViewModel, str, z, function0, function1, function2, conversationStore, function6, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ LibraryLoaded access$FileLibraryScreen$lambda$25(State state) {
        return FileLibraryScreen$lambda$25(state);
    }

    public static final /* synthetic */ String access$FileLibraryScreen$lambda$28(MutableState mutableState) {
        return FileLibraryScreen$lambda$28(mutableState);
    }

    public static final /* synthetic */ boolean access$FileLibraryScreen$lambda$64(MutableState mutableState) {
        return FileLibraryScreen$lambda$64(mutableState);
    }

    public static final /* synthetic */ boolean access$FileLibraryScreen$lambda$67(MutableState mutableState) {
        return FileLibraryScreen$lambda$67(mutableState);
    }

    public static final /* synthetic */ Pair access$FileLibraryScreen$lambda$70(MutableState mutableState) {
        return FileLibraryScreen$lambda$70(mutableState);
    }

    public static final /* synthetic */ boolean access$FileLibraryScreen$lambda$80(MutableState mutableState) {
        return FileLibraryScreen$lambda$80(mutableState);
    }

    public static final /* synthetic */ List access$FileLibraryScreen$lambda$84(MutableState mutableState) {
        return FileLibraryScreen$lambda$84(mutableState);
    }

    public static final String libraryConversationDisplay(String id, Map<String, String> titles, Map<String, String> projectIds, Map<String, String> projectNames) {
        String str;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(titles, "titles");
        Intrinsics.checkNotNullParameter(projectIds, "projectIds");
        Intrinsics.checkNotNullParameter(projectNames, "projectNames");
        String str2 = titles.get(id);
        String str3 = null;
        if (str2 == null) {
            return null;
        }
        String str4 = projectIds.get(id);
        if (str4 != null && (str = projectNames.get(str4)) != null && !StringsKt.isBlank(str)) {
            str3 = str;
        }
        return str3 != null ? str3 + LearnBuffer.LINE_BREAK + str2 : str2;
    }

    public static final ChatTarget fileLibraryTarget(FileSource source, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        return z ? new ChatTarget.Message(source.getTurnIndex(), source.getSteerIndex()) : new ChatTarget.Files(source.getTurnIndex());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0076  */
    public static final LibraryLoadResult loadLibraryData(Function0<FileLibrarySnapshot> snapshot, Function0<? extends List<ConversationSummary>> summaries, Map<String, String> draftTitles, final Function1<? super String, String> fallbackTitle) {
        Map mutableMap;
        List<LibraryFile> files;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(summaries, "summaries");
        Intrinsics.checkNotNullParameter(draftTitles, "draftTitles");
        Intrinsics.checkNotNullParameter(fallbackTitle, "fallbackTitle");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        FileLibrarySnapshot fileLibrarySnapshot = (FileLibrarySnapshot) loadLibraryData$attempt(booleanRef, snapshot);
        List<ConversationSummary> listEmptyList = (List) loadLibraryData$attempt(booleanRef, summaries);
        if (listEmptyList != null) {
            List<ConversationSummary> list = listEmptyList;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (ConversationSummary conversationSummary : list) {
                Pair pair = TuplesKt.to(conversationSummary.getId(), ChatCopy.INSTANCE.plainTitle(conversationSummary.getTitle()));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            mutableMap = MapsKt.toMutableMap(linkedHashMap);
            if (mutableMap == null) {
                mutableMap = MapsKt.toMutableMap(draftTitles);
            }
        } else {
            mutableMap = MapsKt.toMutableMap(draftTitles);
        }
        Map map = mutableMap;
        List listEmptyList2 = listEmptyList == null ? CollectionsKt.emptyList() : listEmptyList;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listEmptyList2) {
            if (((ConversationSummary) obj).getArchivedAt() != null) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add(((ConversationSummary) it.next()).getId());
        }
        Set set = CollectionsKt.toSet(arrayList4);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList5 = new ArrayList();
        for (ConversationSummary conversationSummary2 : listEmptyList) {
            String projectId = conversationSummary2.getProjectId();
            Pair pair2 = projectId != null ? TuplesKt.to(conversationSummary2.getId(), projectId) : null;
            if (pair2 != null) {
                arrayList5.add(pair2);
            }
        }
        Map map2 = MapsKt.toMap(arrayList5);
        for (Map.Entry<String, String> entry : draftTitles.entrySet()) {
            map.putIfAbsent(entry.getKey(), entry.getValue());
        }
        if (fileLibrarySnapshot != null && (files = fileLibrarySnapshot.getFiles()) != null) {
            for (LibraryFile libraryFile : files) {
                if (libraryFile instanceof LibraryFile.Input) {
                    List<InputFileSource> sources = ((LibraryFile.Input) libraryFile).getSources();
                    ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(sources, 10));
                    Iterator<T> it2 = sources.iterator();
                    while (it2.hasNext()) {
                        arrayList6.add(((InputFileSource) it2.next()).getSource().getConversationId());
                    }
                    arrayList = arrayList6;
                } else {
                    if (!(libraryFile instanceof LibraryFile.Output)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    List<SharedFileSource> sources2 = ((LibraryFile.Output) libraryFile).getSources();
                    ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(sources2, 10));
                    Iterator<T> it3 = sources2.iterator();
                    while (it3.hasNext()) {
                        arrayList7.add(((SharedFileSource) it3.next()).getSource().getConversationId());
                    }
                    arrayList = arrayList7;
                }
                for (final String str : CollectionsKt.distinct(arrayList)) {
                    if (!map.containsKey(str)) {
                        String str2 = (String) loadLibraryData$attempt(booleanRef, new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FileLibraryScreenKt.loadLibraryData$lambda$11$lambda$10$lambda$9(fallbackTitle, str);
                            }
                        });
                        if (str2 == null) {
                            str2 = str;
                        }
                        map.put(str, str2);
                    }
                }
            }
        }
        return new LibraryLoadResult(fileLibrarySnapshot, map, set, booleanRef.element || (fileLibrarySnapshot != null && fileLibrarySnapshot.getHasReadFailures()), map2);
    }

    private static final <T> T loadLibraryData$attempt(Ref.BooleanRef booleanRef, Function0<? extends T> function0) {
        try {
            return function0.invoke();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            booleanRef.element = true;
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String loadLibraryData$lambda$11$lambda$10$lambda$9(Function1 function1, String str) {
        return (String) function1.invoke(str);
    }

    /* JADX WARN: Code duplicated, block: B:274:0x0744  */
    /* JADX WARN: Code duplicated, block: B:278:0x0754  */
    /* JADX WARN: Code duplicated, block: B:296:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:299:0x07d7 A[LOOP:2: B:297:0x07d1->B:299:0x07d7, LOOP_END] */
    public static final void FileLibraryScreen(final ChatViewModel vm, final String str, final boolean z, final Function0<Unit> onBack, final Function1<? super String, Boolean> onAdded, Function2<? super String, ? super ChatTarget, Boolean> function2, ConversationStore conversationStore, Function6<? super Context, ? super ChatViewModel, ? super String, ? super List<? extends LibraryFileHandle>, ? super Function2<? super Integer, ? super Integer, Unit>, ? super Continuation<? super LibraryBatchOutcome>, ? extends Object> function6, Function4<? super Context, ? super List<? extends LibraryFileHandle>, ? super Function2<? super Integer, ? super Integer, Unit>, ? super Continuation<? super LibraryShareOutcome>, ? extends Object> function4, Composer composer, final int i, final int i2) {
        int i3;
        Function2<? super String, ? super ChatTarget, Boolean> function3;
        ConversationStore conversationStore2;
        Function6<? super Context, ? super ChatViewModel, ? super String, ? super List<? extends LibraryFileHandle>, ? super Function2<? super Integer, ? super Integer, Unit>, ? super Continuation<? super LibraryBatchOutcome>, ? extends Object> function7;
        Function4<? super Context, ? super List<? extends LibraryFileHandle>, ? super Function2<? super Integer, ? super Integer, Unit>, ? super Continuation<? super LibraryShareOutcome>, ? extends Object> function5;
        Function2<? super String, ? super ChatTarget, Boolean> function8;
        Function4<? super Context, ? super List<? extends LibraryFileHandle>, ? super Function2<? super Integer, ? super Integer, Unit>, ? super Continuation<? super LibraryShareOutcome>, ? extends Object> function9;
        int i4;
        Function6<? super Context, ? super ChatViewModel, ? super String, ? super List<? extends LibraryFileHandle>, ? super Function2<? super Integer, ? super Integer, Unit>, ? super Continuation<? super LibraryBatchOutcome>, ? extends Object> function10;
        Function2<? super String, ? super ChatTarget, Boolean> function11;
        int i5;
        SnapshotMutationPolicy snapshotMutationPolicy;
        SnapshotMutationPolicy snapshotMutationPolicy2;
        int i6;
        SnapshotMutationPolicy snapshotMutationPolicy3;
        LinkedHashMap linkedHashMap;
        Object obj;
        FileLibraryScreenKt$FileLibraryScreen$6$1 fileLibraryScreenKt$FileLibraryScreen$6$1;
        final MutableState mutableState;
        String strFileLibraryScreen$displayTitle;
        final Function2<? super String, ? super ChatTarget, Boolean> function12;
        final MutableState mutableState2;
        final MutableState mutableState3;
        final Context context;
        final MutableState mutableState4;
        List list;
        SheetAction sheetAction;
        Composer composer2;
        final Context context2;
        Composer composer3;
        LibraryRow libraryRow;
        List listBuild;
        CoroutineScope coroutineScope;
        Composer composer4;
        int i7;
        Composer composer5;
        final MutableState mutableState5;
        CoroutineScope coroutineScope2;
        boolean z2;
        int i8;
        Composer composer6;
        Composer composer7;
        boolean z3;
        int i9;
        final MutableState mutableState6;
        int i10;
        Composer composer8;
        final MutableState mutableState7;
        int i11;
        Composer composer9;
        final MutableState mutableState8;
        Composer composer10;
        Composer composer11;
        final Function6<? super Context, ? super ChatViewModel, ? super String, ? super List<? extends LibraryFileHandle>, ? super Function2<? super Integer, ? super Integer, Unit>, ? super Continuation<? super LibraryBatchOutcome>, ? extends Object> function13;
        final Function4<? super Context, ? super List<? extends LibraryFileHandle>, ? super Function2<? super Integer, ? super Integer, Unit>, ? super Continuation<? super LibraryShareOutcome>, ? extends Object> function14;
        final Function2<? super String, ? super ChatTarget, Boolean> function15;
        final ConversationStore conversationStore3;
        final MutableState mutableState9;
        final MutableState mutableState10;
        Composer composer12;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onAdded, "onAdded");
        Composer composerStartRestartGroup = composer.startRestartGroup(1690464724);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(vm) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onBack) ? 2048 : 1024;
        }
        if ((i2 & 16) != 0) {
            i3 |= CpioConstants.C_ISBLK;
        } else if ((i & CpioConstants.C_ISBLK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onAdded) ? 16384 : 8192;
        }
        int i12 = i2 & 32;
        if (i12 != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function3 = function2;
        } else {
            function3 = function2;
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
            }
        }
        int i13 = i2 & 64;
        if (i13 != 0) {
            i3 |= 1572864;
            conversationStore2 = conversationStore;
        } else {
            conversationStore2 = conversationStore;
            if ((i & 1572864) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(conversationStore2) ? 1048576 : 524288;
            }
        }
        if ((i & 12582912) == 0) {
            if ((i2 & 128) == 0) {
                function7 = function6;
                int i14 = composerStartRestartGroup.changedInstance(function7) ? 8388608 : 4194304;
                i3 |= i14;
            } else {
                function7 = function6;
            }
            i3 |= i14;
        } else {
            function7 = function6;
        }
        if ((i & 100663296) == 0) {
            if ((i2 & 256) == 0) {
                function5 = function4;
                int i15 = composerStartRestartGroup.changedInstance(function5) ? 67108864 : 33554432;
                i3 |= i15;
            } else {
                function5 = function4;
            }
            i3 |= i15;
        } else {
            function5 = function4;
        }
        if ((i3 & 38347923) == 38347922 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            conversationStore3 = conversationStore2;
            function14 = function5;
            composer12 = composerStartRestartGroup;
            function15 = function3;
            function13 = function7;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if (i12 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function2() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return Boolean.valueOf(FileLibraryScreenKt.FileLibraryScreen$lambda$13$lambda$12((String) obj2, (ChatTarget) obj3));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    function8 = (Function2) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    function8 = function3;
                }
                if (i13 != 0) {
                    conversationStore2 = null;
                }
                if ((i2 & 128) != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    FileLibraryScreenKt$FileLibraryScreen$2$1 fileLibraryScreenKt$FileLibraryScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (fileLibraryScreenKt$FileLibraryScreen$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        fileLibraryScreenKt$FileLibraryScreen$2$1RememberedValue = new FileLibraryScreenKt$FileLibraryScreen$2$1(null);
                        composerStartRestartGroup.updateRememberedValue(fileLibraryScreenKt$FileLibraryScreen$2$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    i3 &= -29360129;
                    function7 = (Function6) fileLibraryScreenKt$FileLibraryScreen$2$1RememberedValue;
                }
                if ((i2 & 256) != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    FileLibraryScreenKt$FileLibraryScreen$3$1 fileLibraryScreenKt$FileLibraryScreen$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (fileLibraryScreenKt$FileLibraryScreen$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        fileLibraryScreenKt$FileLibraryScreen$3$1RememberedValue = new FileLibraryScreenKt$FileLibraryScreen$3$1(null);
                        composerStartRestartGroup.updateRememberedValue(fileLibraryScreenKt$FileLibraryScreen$3$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    i4 = i3 & (-234881025);
                    function9 = (Function4) fileLibraryScreenKt$FileLibraryScreen$3$1RememberedValue;
                } else {
                    function9 = function4;
                    i4 = i3;
                }
                function10 = function7;
                function11 = function8;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 128) != 0) {
                    i3 &= -29360129;
                }
                if ((i2 & 256) != 0) {
                    i3 &= -234881025;
                }
                function9 = function4;
                function10 = function7;
                function11 = function3;
                i4 = i3;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1690464724, i4, -1, "com.wangzan101.mika.files.ui.FileLibraryScreen (FileLibraryScreen.kt:150)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context3 = (Context) objConsume;
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(conversationStore2);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = conversationStore2 == null ? ConversationStore.INSTANCE.shared(context3) : conversationStore2;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ConversationStore conversationStore4 = (ConversationStore) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(context3);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = DeviceImportStore.INSTANCE.get(context3);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            DeviceImportStore deviceImportStore = (DeviceImportStore) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue4 = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CoroutineScope coroutineScope3 = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue4).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final MutableIntState mutableIntState = (MutableIntState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(conversationStore4);
            FileLibraryScreenKt$FileLibraryScreen$4$1 fileLibraryScreenKt$FileLibraryScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || fileLibraryScreenKt$FileLibraryScreen$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                fileLibraryScreenKt$FileLibraryScreen$4$1RememberedValue = new FileLibraryScreenKt$FileLibraryScreen$4$1(conversationStore4, mutableIntState, null);
                composerStartRestartGroup.updateRememberedValue(fileLibraryScreenKt$FileLibraryScreen$4$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(conversationStore4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) fileLibraryScreenKt$FileLibraryScreen$4$1RememberedValue, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(deviceImportStore);
            FileLibraryScreenKt$FileLibraryScreen$5$1 fileLibraryScreenKt$FileLibraryScreen$5$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || fileLibraryScreenKt$FileLibraryScreen$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                fileLibraryScreenKt$FileLibraryScreen$5$1RememberedValue = new FileLibraryScreenKt$FileLibraryScreen$5$1(deviceImportStore, mutableIntState, null);
                composerStartRestartGroup.updateRememberedValue(fileLibraryScreenKt$FileLibraryScreen$5$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(deviceImportStore, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) fileLibraryScreenKt$FileLibraryScreen$5$1RememberedValue, composerStartRestartGroup, 0);
            Function2<? super String, ? super ChatTarget, Boolean> function16 = function11;
            State stateCollectAsState = SnapshotStateKt.collectAsState(vm.getDraftConversations(), null, composerStartRestartGroup, 0, 1);
            Integer numValueOf = Integer.valueOf(FileLibraryScreen$lambda$19(mutableIntState));
            List<ConversationSummary> listFileLibraryScreen$lambda$23 = FileLibraryScreen$lambda$23(stateCollectAsState);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(conversationStore4) | composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(deviceImportStore);
            FileLibraryScreenKt$FileLibraryScreen$loaded$2$1 fileLibraryScreenKt$FileLibraryScreen$loaded$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || fileLibraryScreenKt$FileLibraryScreen$loaded$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                fileLibraryScreenKt$FileLibraryScreen$loaded$2$1RememberedValue = new FileLibraryScreenKt$FileLibraryScreen$loaded$2$1(deviceImportStore, conversationStore4, vm, stateCollectAsState, null);
                composerStartRestartGroup.updateRememberedValue(fileLibraryScreenKt$FileLibraryScreen$loaded$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateProduceState = SnapshotStateKt.produceState(null, numValueOf, listFileLibraryScreen$lambda$23, (Function2) fileLibraryScreenKt$FileLibraryScreen$loaded$2$1RememberedValue, composerStartRestartGroup, 6);
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FileLibraryScreenKt.FileLibraryScreen$lambda$27$lambda$26();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState11 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue6, composerStartRestartGroup, 3072, 6);
            Object[] objArr2 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            int i16 = i4;
            int i17 = i16 & 896;
            int i18 = i16 & 112;
            boolean z4 = (i17 == 256) | (i18 == 32);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (z4 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FileLibraryScreenKt.FileLibraryScreen$lambda$31$lambda$30(z, str);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState12 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue7, composerStartRestartGroup, 0, 6);
            Object[] objArr3 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FileLibraryScreenKt.FileLibraryScreen$lambda$35$lambda$34();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableIntState mutableIntState2 = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) objRememberedValue8, composerStartRestartGroup, 3072, 6);
            Object[] objArr4 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FileLibraryScreenKt.FileLibraryScreen$lambda$39$lambda$38();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState13 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr4, (Saver) null, (String) null, (Function0) objRememberedValue9, composerStartRestartGroup, 3072, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                i5 = 2;
                objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            } else {
                i5 = 2;
            }
            MutableState mutableState14 = (MutableState) objRememberedValue10;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i5, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
            }
            MutableState mutableState15 = (MutableState) objRememberedValue11;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                snapshotMutationPolicy = null;
                objRememberedValue12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i5, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
            } else {
                snapshotMutationPolicy = null;
            }
            MutableState mutableState16 = (MutableState) objRememberedValue12;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, i5, snapshotMutationPolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
            }
            final MutableState mutableState17 = (MutableState) objRememberedValue13;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue14 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue14 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, i5, snapshotMutationPolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
            }
            final MutableState mutableState18 = (MutableState) objRememberedValue14;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue15 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue15 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, i5, snapshotMutationPolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
            }
            MutableState mutableState19 = (MutableState) objRememberedValue15;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue16 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue16 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i5, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
            }
            MutableState mutableState20 = (MutableState) objRememberedValue16;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue17 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue17 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i5, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue17);
            }
            MutableState mutableState21 = (MutableState) objRememberedValue17;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue18 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue18 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i5, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
            }
            MutableState mutableState22 = (MutableState) objRememberedValue18;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue19 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                snapshotMutationPolicy2 = null;
                objRememberedValue19 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(TuplesKt.to(0, 0), null, i5, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue19);
            } else {
                snapshotMutationPolicy2 = null;
            }
            MutableState mutableState23 = (MutableState) objRememberedValue19;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue20 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue20 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy2, snapshotMutationPolicy2, i5, snapshotMutationPolicy2);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue20);
            }
            MutableState mutableState24 = (MutableState) objRememberedValue20;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue21 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue21 == Composer.INSTANCE.getEmpty()) {
                i6 = 0;
                objRememberedValue21 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i5, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue21);
            } else {
                i6 = 0;
            }
            final MutableState mutableState25 = (MutableState) objRememberedValue21;
            composerStartRestartGroup.endReplaceGroup();
            Object[] objArr5 = new Object[i6];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue22 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue22 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue22 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FileLibraryScreenKt.FileLibraryScreen$lambda$79$lambda$78();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue22);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState26 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr5, (Saver) null, (String) null, (Function0) objRememberedValue22, composerStartRestartGroup, 3072, 6);
            Object[] objArr6 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue23 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue23 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue23 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FileLibraryScreenKt.FileLibraryScreen$lambda$83$lambda$82();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue23);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState27 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr6, (Saver) null, (String) null, (Function0) objRememberedValue23, composerStartRestartGroup, 3072, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue24 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue24 == Composer.INSTANCE.getEmpty()) {
                snapshotMutationPolicy3 = null;
                objRememberedValue24 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue24);
            } else {
                snapshotMutationPolicy3 = null;
            }
            MutableState mutableState28 = (MutableState) objRememberedValue24;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue25 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue25 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue25 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy3, snapshotMutationPolicy3, 2, snapshotMutationPolicy3);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue25);
            }
            MutableState mutableState29 = (MutableState) objRememberedValue25;
            composerStartRestartGroup.endReplaceGroup();
            Set set = CollectionsKt.toSet(FileLibraryScreen$lambda$84(mutableState27));
            LibraryLoaded libraryLoadedFileLibraryScreen$lambda$25 = FileLibraryScreen$lambda$25(stateProduceState);
            List<LibraryRow> rows = libraryLoadedFileLibraryScreen$lambda$25 != null ? libraryLoadedFileLibraryScreen$lambda$25.getRows() : null;
            if (rows == null) {
                rows = CollectionsKt.emptyList();
            }
            List<LibraryRow> list2 = rows;
            List<LibraryRow> list3 = list2;
            ArrayList arrayList = new ArrayList();
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                LibraryRow libraryRow2 = (LibraryRow) next;
                Iterator it2 = it;
                if (StringsKt.contains((CharSequence) libraryRow2.getName(), (CharSequence) StringsKt.trim((CharSequence) FileLibraryScreen$lambda$28(mutableState11)).toString(), true) && (FileLibraryScreen$lambda$32(mutableState12) == null || CollectionsKt.contains(libraryRow2.getConversations(), FileLibraryScreen$lambda$32(mutableState12)))) {
                    if (FileLibraryScreen$lambda$36(mutableIntState2) != 0) {
                        if ((FileLibraryScreen$lambda$36(mutableIntState2) == 1) == libraryRow2.getInput()) {
                            if (FileLibraryScreen$lambda$40(mutableState13) != null) {
                                arrayList.add(next);
                            } else {
                                arrayList.add(next);
                            }
                        }
                    } else if (FileLibraryScreen$lambda$40(mutableState13) != null || FileLibraryScreen$lambda$40(mutableState13) == libraryRow2.getType()) {
                        arrayList.add(next);
                    }
                }
                it = it2;
            }
            ArrayList arrayList2 = arrayList;
            LibraryLoaded libraryLoadedFileLibraryScreen$lambda$26 = FileLibraryScreen$lambda$25(stateProduceState);
            Map<String, String> titles = libraryLoadedFileLibraryScreen$lambda$26 != null ? libraryLoadedFileLibraryScreen$lambda$26.getTitles() : null;
            if (titles == null) {
                titles = MapsKt.emptyMap();
            }
            Map<String, String> map = titles;
            LibraryLoaded libraryLoadedFileLibraryScreen$lambda$27 = FileLibraryScreen$lambda$25(stateProduceState);
            Map<String, String> projectIds = libraryLoadedFileLibraryScreen$lambda$27 != null ? libraryLoadedFileLibraryScreen$lambda$27.getProjectIds() : null;
            if (projectIds == null) {
                projectIds = MapsKt.emptyMap();
            }
            Map<String, String> map2 = projectIds;
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(vm.getProjects(), null, composerStartRestartGroup, 0, 1);
            List<Project> listFileLibraryScreen$lambda$93 = FileLibraryScreen$lambda$93(stateCollectAsState2);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged3 = composerStartRestartGroup.changed(listFileLibraryScreen$lambda$93);
            Object objRememberedValue26 = composerStartRestartGroup.rememberedValue();
            if (zChanged3) {
                List<Project> listFileLibraryScreen$lambda$94 = FileLibraryScreen$lambda$93(stateCollectAsState2);
                linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listFileLibraryScreen$lambda$94, 10)), 16));
                for (Project project : listFileLibraryScreen$lambda$94) {
                    Pair pair = TuplesKt.to(project.getId(), project.getName());
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                composerStartRestartGroup.updateRememberedValue(linkedHashMap);
                obj = linkedHashMap;
            } else {
                obj = objRememberedValue26;
                if (objRememberedValue26 == Composer.INSTANCE.getEmpty()) {
                    List<Project> listFileLibraryScreen$lambda$95 = FileLibraryScreen$lambda$93(stateCollectAsState2);
                    linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listFileLibraryScreen$lambda$95, 10)), 16));
                    while (r0.hasNext()) {
                        Pair pair2 = TuplesKt.to(project.getId(), project.getName());
                        linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
                    }
                    composerStartRestartGroup.updateRememberedValue(linkedHashMap);
                    obj = linkedHashMap;
                }
            }
            Map map3 = (Map) obj;
            composerStartRestartGroup.endReplaceGroup();
            LibraryLoaded libraryLoadedFileLibraryScreen$lambda$28 = FileLibraryScreen$lambda$25(stateProduceState);
            Set<String> archived = libraryLoadedFileLibraryScreen$lambda$28 != null ? libraryLoadedFileLibraryScreen$lambda$28.getArchived() : null;
            Set<String> setEmptySet = archived == null ? SetsKt.emptySet() : archived;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((LibraryRow) it3.next()).getKey());
            }
            ArrayList arrayList4 = arrayList3;
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChanged4 = composerStartRestartGroup.changed(mutableState27) | composerStartRestartGroup.changedInstance(arrayList4) | composerStartRestartGroup.changed(mutableState26);
            Object objRememberedValue27 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue27 == Composer.INSTANCE.getEmpty()) {
                fileLibraryScreenKt$FileLibraryScreen$6$1 = new FileLibraryScreenKt$FileLibraryScreen$6$1(arrayList4, mutableState27, mutableState26, null);
                composerStartRestartGroup.updateRememberedValue(fileLibraryScreenKt$FileLibraryScreen$6$1);
            } else {
                fileLibraryScreenKt$FileLibraryScreen$6$1 = objRememberedValue27;
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(arrayList4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) fileLibraryScreenKt$FileLibraryScreen$6$1, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChanged5 = composerStartRestartGroup.changed(mutableState26) | composerStartRestartGroup.changed(mutableState27) | ((i16 & 7168) == 2048);
            Object objRememberedValue28 = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || objRememberedValue28 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState21;
                objRememberedValue28 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FileLibraryScreenKt.FileLibraryScreen$lambda$99$lambda$98(onBack, mutableState26, mutableState, mutableState27);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue28);
            } else {
                mutableState = mutableState21;
            }
            composerStartRestartGroup.endReplaceGroup();
            BackHandlerKt.BackHandler(false, (Function0) objRememberedValue28, composerStartRestartGroup, 0, 1);
            int iFileLibraryScreen$lambda$36 = FileLibraryScreen$lambda$36(mutableIntState2);
            String strStringResource = StringResources_androidKt.stringResource(iFileLibraryScreen$lambda$36 != 1 ? iFileLibraryScreen$lambda$36 != 2 ? R.string.file_library_sources : R.string.file_library_output : R.string.file_library_input, composerStartRestartGroup, 0);
            String strFileLibraryScreen$lambda$32 = FileLibraryScreen$lambda$32(mutableState12);
            composerStartRestartGroup.startReplaceGroup(1039304157);
            if (strFileLibraryScreen$lambda$32 == null) {
                strFileLibraryScreen$displayTitle = null;
            } else {
                strFileLibraryScreen$displayTitle = FileLibraryScreen$displayTitle(map, map2, map3, strFileLibraryScreen$lambda$32);
                composerStartRestartGroup.startReplaceGroup(1039304341);
                if (strFileLibraryScreen$displayTitle == null) {
                    strFileLibraryScreen$displayTitle = StringResources_androidKt.stringResource(R.string.file_library_current, composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1039303776);
            if (strFileLibraryScreen$displayTitle == null) {
                strFileLibraryScreen$displayTitle = StringResources_androidKt.stringResource(R.string.file_library_all, composerStartRestartGroup, 0);
            }
            String str2 = strFileLibraryScreen$displayTitle;
            composerStartRestartGroup.endReplaceGroup();
            LibraryFileType libraryFileTypeFileLibraryScreen$lambda$40 = FileLibraryScreen$lambda$40(mutableState13);
            final MutableState mutableState30 = mutableState24;
            MutableState mutableState31 = mutableState;
            SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(-456859118, true, new AnonymousClass8(arrayList2, mutableState26, mutableState27, onBack, r77, set, map, map2, map3, setEmptySet, coroutineScope3, list2, function9, z, str, function10, vm, onAdded, mutableState31, str2, strStringResource, StringResources_androidKt.stringResource(libraryFileTypeFileLibraryScreen$lambda$40 != null ? libraryFileTypeFileLibraryScreen$lambda$40.getLabel() : R.string.file_library_type_all, composerStartRestartGroup, 0), mutableState11, mutableState12, mutableState14, mutableIntState2, mutableState15, mutableState13, mutableState16, stateProduceState, mutableIntState, mutableState30, mutableState19, mutableState18, mutableState22, mutableState23, mutableState29, mutableState20, mutableState25, mutableState28), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            final LibraryRow libraryRowFileLibraryScreen$lambda$55 = FileLibraryScreen$lambda$55(mutableState18);
            composerStartRestartGroup.startReplaceGroup(1039642865);
            if (libraryRowFileLibraryScreen$lambda$55 == null) {
                context2 = context3;
                coroutineScope = coroutineScope3;
                composer5 = composerStartRestartGroup;
                function12 = function16;
                mutableState4 = mutableState31;
                i7 = 5004770;
            } else {
                FileSource source = libraryRowFileLibraryScreen$lambda$55.getSource();
                boolean z5 = source != null && (Intrinsics.areEqual(source.getConversationId(), vm.getUi().getValue().getConversationId()) || vm.canSwitch());
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.file_library_open_in_chat, composerStartRestartGroup, 0);
                ImageVector message = MikaIcons.INSTANCE.getMessage();
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                boolean zChangedInstance4 = ((i16 & 458752) == 131072) | composerStartRestartGroup.changedInstance(libraryRowFileLibraryScreen$lambda$55);
                Object objRememberedValue29 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance4 || objRememberedValue29 == Composer.INSTANCE.getEmpty()) {
                    function12 = function16;
                    mutableState2 = mutableState30;
                    mutableState3 = mutableState31;
                    objRememberedValue29 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FileLibraryScreenKt.FileLibraryScreen$lambda$118$lambda$105$lambda$104(libraryRowFileLibraryScreen$lambda$55, function12, mutableState3, mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue29);
                } else {
                    function12 = function16;
                    mutableState2 = mutableState30;
                    mutableState3 = mutableState31;
                }
                composerStartRestartGroup.endReplaceGroup();
                SheetAction sheetAction2 = new SheetAction(strStringResource2, message, false, (Function0) objRememberedValue29, 4, null);
                if (Intrinsics.areEqual((Object) FileLibraryScreen$lambda$58(mutableState19), (Object) false)) {
                    composerStartRestartGroup.startReplaceGroup(-1929339487);
                    List listCreateListBuilder = CollectionsKt.createListBuilder();
                    String strStringResource3 = StringResources_androidKt.stringResource(R.string.file_library_retry, composerStartRestartGroup, 0);
                    ImageVector refresh = MikaIcons.INSTANCE.getRefresh();
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    Object objRememberedValue30 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue30 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue30 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FileLibraryScreenKt.FileLibraryScreen$lambda$118$lambda$108$lambda$107$lambda$106(mutableIntState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue30);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    listCreateListBuilder.add(new SheetAction(strStringResource3, refresh, false, (Function0) objRememberedValue30, 4, null));
                    if (z5) {
                        listCreateListBuilder.add(sheetAction2);
                    }
                    listBuild = CollectionsKt.build(listCreateListBuilder);
                    composerStartRestartGroup.endReplaceGroup();
                    context2 = r77;
                    coroutineScope = coroutineScope3;
                    function12 = function12;
                    mutableState30 = mutableState2;
                    mutableState4 = mutableState3;
                    libraryRow = libraryRowFileLibraryScreen$lambda$55;
                    composer4 = composerStartRestartGroup;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1929138793);
                    List listCreateListBuilder2 = CollectionsKt.createListBuilder();
                    String strStringResource4 = StringResources_androidKt.stringResource(R.string.file_library_preview, composerStartRestartGroup, 0);
                    ImageVector eye = MikaIcons.INSTANCE.getEye();
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(coroutineScope3) | composerStartRestartGroup.changedInstance(r77) | composerStartRestartGroup.changedInstance(libraryRowFileLibraryScreen$lambda$55);
                    Object objRememberedValue31 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance5 || objRememberedValue31 == Composer.INSTANCE.getEmpty()) {
                        context = r77;
                        final MutableState mutableState32 = mutableState3;
                        final MutableState mutableState33 = mutableState2;
                        Function0 function0 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FileLibraryScreenKt.FileLibraryScreen$lambda$118$lambda$115$lambda$110$lambda$109(libraryRowFileLibraryScreen$lambda$55, coroutineScope3, mutableState32, context, mutableState33);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function0);
                        objRememberedValue31 = function0;
                    } else {
                        context = r77;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    listCreateListBuilder2.add(new SheetAction(strStringResource4, eye, false, (Function0) objRememberedValue31, 4, null));
                    String strStringResource5 = StringResources_androidKt.stringResource(R.string.file_library_add, composerStartRestartGroup, 0);
                    ImageVector listPlus = MikaIcons.INSTANCE.getListPlus();
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    final Context context4 = context;
                    boolean zChangedInstance6 = (i17 == 256) | (i18 == 32) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context4) | composerStartRestartGroup.changedInstance(vm) | ((i16 & 57344) == 16384) | composerStartRestartGroup.changedInstance(libraryRowFileLibraryScreen$lambda$55);
                    Object objRememberedValue32 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance6 || objRememberedValue32 == Composer.INSTANCE.getEmpty()) {
                        mutableState4 = mutableState3;
                        Composer composer13 = composerStartRestartGroup;
                        list = listCreateListBuilder2;
                        mutableState30 = mutableState2;
                        sheetAction = sheetAction2;
                        Function0 function1 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FileLibraryScreenKt.FileLibraryScreen$lambda$118$lambda$115$lambda$112$lambda$111(libraryRowFileLibraryScreen$lambda$55, z, str, vm, mutableState4, mutableState17, coroutineScope3, context4, onAdded, mutableState25, mutableState30);
                            }
                        };
                        composer13.updateRememberedValue(function1);
                        objRememberedValue32 = function1;
                        composer2 = composer13;
                    } else {
                        sheetAction = sheetAction2;
                        mutableState30 = mutableState2;
                        mutableState4 = mutableState3;
                        composer2 = composerStartRestartGroup;
                        list = listCreateListBuilder2;
                    }
                    composer2.endReplaceGroup();
                    list.add(new SheetAction(strStringResource5, listPlus, false, (Function0) objRememberedValue32, 4, null));
                    String strStringResource6 = StringResources_androidKt.stringResource(R.string.file_library_share, composer2, 0);
                    ImageVector share = MikaIcons.INSTANCE.getShare();
                    composer2.startReplaceGroup(-1224400529);
                    context2 = context4;
                    boolean zChangedInstance7 = composer2.changedInstance(coroutineScope) | composer2.changedInstance(context2) | composer2.changedInstance(libraryRowFileLibraryScreen$lambda$55);
                    Object objRememberedValue33 = composer2.rememberedValue();
                    if (zChangedInstance7 || objRememberedValue33 == Composer.INSTANCE.getEmpty()) {
                        final MutableState mutableState34 = mutableState4;
                        Composer composer14 = composer2;
                        final MutableState mutableState35 = mutableState30;
                        objRememberedValue33 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FileLibraryScreenKt.FileLibraryScreen$lambda$118$lambda$115$lambda$114$lambda$113(libraryRowFileLibraryScreen$lambda$55, coroutineScope3, mutableState34, context2, mutableState35);
                            }
                        };
                        composer14.updateRememberedValue(objRememberedValue33);
                        composer3 = composer14;
                    } else {
                        composer3 = composer2;
                    }
                    composer3.endReplaceGroup();
                    libraryRow = libraryRowFileLibraryScreen$lambda$55;
                    list.add(new SheetAction(strStringResource6, share, false, (Function0) objRememberedValue33, 4, null));
                    if (z5) {
                        list.add(sheetAction);
                    }
                    listBuild = CollectionsKt.build(list);
                    composer3.endReplaceGroup();
                    composer4 = composer3;
                }
                String name = libraryRow.getName();
                i7 = 5004770;
                composer4.startReplaceGroup(5004770);
                Object objRememberedValue34 = composer4.rememberedValue();
                if (objRememberedValue34 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue34 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FileLibraryScreenKt.FileLibraryScreen$lambda$118$lambda$117$lambda$116(mutableState18);
                        }
                    };
                    composer4.updateRememberedValue(objRememberedValue34);
                }
                composer4.endReplaceGroup();
                ActionSheetKt.ActionSheet(name, listBuild, (Function0) objRememberedValue34, composer4, 384);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
                composer5 = composer4;
            }
            composer5.endReplaceGroup();
            LibraryRow libraryRowFileLibraryScreen$lambda$52 = FileLibraryScreen$lambda$52(mutableState17);
            composer5.startReplaceGroup(1039679243);
            if (libraryRowFileLibraryScreen$lambda$52 == null) {
                composer6 = composer5;
                coroutineScope2 = coroutineScope;
                z2 = true;
                i8 = 54;
            } else {
                composer5.startReplaceGroup(i7);
                Object objRememberedValue35 = composer5.rememberedValue();
                if (objRememberedValue35 == Composer.INSTANCE.getEmpty()) {
                    mutableState5 = mutableState17;
                    objRememberedValue35 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FileLibraryScreenKt.FileLibraryScreen$lambda$121$lambda$120$lambda$119(mutableState5);
                        }
                    };
                    composer5.updateRememberedValue(objRememberedValue35);
                } else {
                    mutableState5 = mutableState17;
                }
                composer5.endReplaceGroup();
                coroutineScope2 = coroutineScope;
                Composer composer15 = composer5;
                z2 = true;
                i8 = 54;
                composer6 = composer15;
                AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue35, ComposableLambdaKt.rememberComposableLambda(754240229, true, new FileLibraryScreenKt$FileLibraryScreen$10$2(mutableState5), composer5, 54), null, null, null, ComposableSingletons$FileLibraryScreenKt.INSTANCE.m7980getLambda$617295007$app_release(), ComposableLambdaKt.rememberComposableLambda(-960178816, true, new FileLibraryScreenKt$FileLibraryScreen$10$3(vm, coroutineScope2, context2, onAdded, libraryRowFileLibraryScreen$lambda$52, conversationStore4, map, mutableState5, mutableState4, mutableState25, mutableState30, map2, map3), composer15, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer15, 1769526, 0, 16284);
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
            }
            composer6.endReplaceGroup();
            composer6.startReplaceGroup(1039720429);
            if (FileLibraryScreen$lambda$61(mutableState20)) {
                composer6.startReplaceGroup(5004770);
                Object objRememberedValue36 = composer6.rememberedValue();
                if (objRememberedValue36 == Composer.INSTANCE.getEmpty()) {
                    mutableState10 = mutableState20;
                    objRememberedValue36 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FileLibraryScreenKt.FileLibraryScreen$lambda$123$lambda$122(mutableState10);
                        }
                    };
                    composer6.updateRememberedValue(objRememberedValue36);
                } else {
                    mutableState10 = mutableState20;
                }
                composer6.endReplaceGroup();
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1597396577, z2, new AnonymousClass12(mutableState10), composer6, i8);
                Function2<Composer, Integer, Unit> lambda$269411941$app_release = ComposableSingletons$FileLibraryScreenKt.INSTANCE.getLambda$269411941$app_release();
                AnonymousClass13 anonymousClass13 = new AnonymousClass13(vm, list2, set, coroutineScope2, function10, context2, mutableState26, mutableState27, onAdded, conversationStore4, map, str, mutableState10, mutableState4, mutableState22, mutableState23, mutableState30, mutableState25, mutableState28, map2, map3);
                Composer composer16 = composer6;
                z3 = true;
                i9 = 54;
                AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue36, composableLambdaRememberComposableLambda, null, null, null, lambda$269411941$app_release, ComposableLambdaKt.rememberComposableLambda(2084899430, true, anonymousClass13, composer16, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer16, 1769526, 0, 16284);
                composer7 = composer16;
            } else {
                composer7 = composer6;
                z3 = z2;
                i9 = i8;
            }
            composer7.endReplaceGroup();
            LibraryBatchResult libraryBatchResultFileLibraryScreen$lambda$87 = FileLibraryScreen$lambda$87(mutableState28);
            composer7.startReplaceGroup(1039773129);
            if (libraryBatchResultFileLibraryScreen$lambda$87 == null) {
                composer8 = composer7;
                i10 = 5004770;
            } else {
                final LibraryBatchOutcome outcome = libraryBatchResultFileLibraryScreen$lambda$87.getOutcome();
                composer7.startReplaceGroup(5004770);
                Object objRememberedValue37 = composer7.rememberedValue();
                if (objRememberedValue37 == Composer.INSTANCE.getEmpty()) {
                    mutableState6 = mutableState28;
                    objRememberedValue37 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FileLibraryScreenKt.FileLibraryScreen$lambda$126$lambda$125$lambda$124(mutableState6);
                        }
                    };
                    composer7.updateRememberedValue(objRememberedValue37);
                } else {
                    mutableState6 = mutableState28;
                }
                composer7.endReplaceGroup();
                i10 = 5004770;
                Composer composer17 = composer7;
                AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue37, ComposableLambdaKt.rememberComposableLambda(650640263, z3, new FileLibraryScreenKt$FileLibraryScreen$14$2(mutableState26, mutableState27, outcome, onAdded, libraryBatchResultFileLibraryScreen$lambda$87, mutableState6, mutableState25), composer7, i9), null, ComposableLambdaKt.rememberComposableLambda(-667491899, z3, new FileLibraryScreenKt$FileLibraryScreen$14$3(mutableState27, mutableState26, mutableState6), composer7, i9), null, ComposableSingletons$FileLibraryScreenKt.INSTANCE.m7978getLambda$1985624061$app_release(), ComposableLambdaKt.rememberComposableLambda(1650277154, z3, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$14$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer18, Integer num) {
                        invoke(composer18, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer18, int i19) {
                        if ((i19 & 3) == 2 && composer18.getSkipping()) {
                            composer18.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1650277154, i19, -1, "com.wangzan101.mika.files.ui.FileLibraryScreen.<anonymous>.<anonymous> (FileLibraryScreen.kt:597)");
                        }
                        LibraryBatchOutcome libraryBatchOutcome = outcome;
                        ComposerKt.sourceInformationMarkerStart(composer18, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer18, 0);
                        ComposerKt.sourceInformationMarkerStart(composer18, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer18, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer18.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer18, companion);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer18, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer18.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer18.startReusableNode();
                        if (composer18.getInserting()) {
                            composer18.createNode(constructor);
                        } else {
                            composer18.useNode();
                        }
                        Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer18);
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer18, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.file_library_batch_summary, new Object[]{Integer.valueOf(libraryBatchOutcome.getAdded()), Integer.valueOf(libraryBatchOutcome.getDuplicates()), Integer.valueOf(libraryBatchOutcome.getOverLimit() + libraryBatchOutcome.getFailed().size())}, composer18, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer18, 0, 0, 131070);
                        composer18.startReplaceGroup(-411609974);
                        if (!libraryBatchOutcome.getFailed().isEmpty()) {
                            String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.take(libraryBatchOutcome.getFailed(), 5), StringResources_androidKt.stringResource(R.string.list_sep, composer18, 0), null, null, 0, null, null, 62, null);
                            int i20 = R.string.file_library_batch_failed_names;
                            if (libraryBatchOutcome.getFailed().size() > 5) {
                                strJoinToString$default = strJoinToString$default + "…";
                            }
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(i20, new Object[]{strJoinToString$default}, composer18, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer18, 48, 0, 131068);
                        }
                        composer18.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer18);
                        composer18.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer18);
                        ComposerKt.sourceInformationMarkerEnd(composer18);
                        ComposerKt.sourceInformationMarkerEnd(composer18);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer7, i9), null, 0L, 0L, 0L, 0L, 0.0f, null, composer17, 1772598, 0, 16276);
                Unit unit5 = Unit.INSTANCE;
                Unit unit6 = Unit.INSTANCE;
                composer8 = composer17;
            }
            composer8.endReplaceGroup();
            final LibraryShareOutcome libraryShareOutcomeFileLibraryScreen$lambda$90 = FileLibraryScreen$lambda$90(mutableState29);
            composer8.startReplaceGroup(1039828877);
            if (libraryShareOutcomeFileLibraryScreen$lambda$90 == null) {
                i11 = i10;
                composer9 = composer8;
            } else {
                composer8.startReplaceGroup(i10);
                Object objRememberedValue38 = composer8.rememberedValue();
                if (objRememberedValue38 == Composer.INSTANCE.getEmpty()) {
                    mutableState7 = mutableState29;
                    objRememberedValue38 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FileLibraryScreenKt.FileLibraryScreen$lambda$129$lambda$128$lambda$127(mutableState7);
                        }
                    };
                    composer8.updateRememberedValue(objRememberedValue38);
                } else {
                    mutableState7 = mutableState29;
                }
                composer8.endReplaceGroup();
                ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(662244666, z3, new FileLibraryScreenKt$FileLibraryScreen$15$2(mutableState7), composer8, i9);
                Function2<Composer, Integer, Unit> lambda$542429246$app_release = ComposableSingletons$FileLibraryScreenKt.INSTANCE.getLambda$542429246$app_release();
                ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(1586217215, z3, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$15$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer18, Integer num) {
                        invoke(composer18, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer18, int i19) {
                        if ((i19 & 3) == 2 && composer18.getSkipping()) {
                            composer18.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1586217215, i19, -1, "com.wangzan101.mika.files.ui.FileLibraryScreen.<anonymous>.<anonymous> (FileLibraryScreen.kt:633)");
                        }
                        LibraryShareOutcome libraryShareOutcome = libraryShareOutcomeFileLibraryScreen$lambda$90;
                        ComposerKt.sourceInformationMarkerStart(composer18, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer18, 0);
                        ComposerKt.sourceInformationMarkerStart(composer18, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer18, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer18.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer18, companion);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer18, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer18.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer18.startReusableNode();
                        if (composer18.getInserting()) {
                            composer18.createNode(constructor);
                        } else {
                            composer18.useNode();
                        }
                        Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer18);
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer18, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.file_library_share_summary, new Object[]{Integer.valueOf(libraryShareOutcome.getShared()), Integer.valueOf(libraryShareOutcome.getFailed().size())}, composer18, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer18, 0, 0, 131070);
                        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.take(libraryShareOutcome.getFailed(), 5), StringResources_androidKt.stringResource(R.string.list_sep, composer18, 0), null, null, 0, null, null, 62, null);
                        int i20 = R.string.file_library_share_failed_names;
                        if (libraryShareOutcome.getFailed().size() > 5) {
                            strJoinToString$default = strJoinToString$default + "…";
                        }
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(i20, new Object[]{strJoinToString$default}, composer18, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer18, 48, 0, 131068);
                        ComposerKt.sourceInformationMarkerEnd(composer18);
                        composer18.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer18);
                        ComposerKt.sourceInformationMarkerEnd(composer18);
                        ComposerKt.sourceInformationMarkerEnd(composer18);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer8, i9);
                i11 = i10;
                Composer composer18 = composer8;
                AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue38, composableLambdaRememberComposableLambda2, null, null, null, lambda$542429246$app_release, composableLambdaRememberComposableLambda3, null, 0L, 0L, 0L, 0L, 0.0f, null, composer18, 1769526, 0, 16284);
                Unit unit7 = Unit.INSTANCE;
                Unit unit8 = Unit.INSTANCE;
                composer9 = composer18;
            }
            composer9.endReplaceGroup();
            Integer numFileLibraryScreen$lambda$73 = FileLibraryScreen$lambda$73(mutableState30);
            Composer composer19 = composer9;
            composer19.startReplaceGroup(1039859025);
            if (numFileLibraryScreen$lambda$73 == null) {
                composer10 = composer19;
            } else {
                final int iIntValue = numFileLibraryScreen$lambda$73.intValue();
                composer19.startReplaceGroup(i11);
                Object objRememberedValue39 = composer19.rememberedValue();
                if (objRememberedValue39 == Composer.INSTANCE.getEmpty()) {
                    mutableState8 = mutableState30;
                    objRememberedValue39 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FileLibraryScreenKt.FileLibraryScreen$lambda$132$lambda$131$lambda$130(mutableState8);
                        }
                    };
                    composer19.updateRememberedValue(objRememberedValue39);
                } else {
                    mutableState8 = mutableState30;
                }
                composer19.endReplaceGroup();
                Composer composer20 = composer19;
                AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue39, ComposableLambdaKt.rememberComposableLambda(1607365464, true, new FileLibraryScreenKt$FileLibraryScreen$16$2(mutableState8), composer19, 54), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-947695331, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$16$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer21, Integer num) {
                        invoke(composer21, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer21, int i19) {
                        if ((i19 & 3) == 2 && composer21.getSkipping()) {
                            composer21.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-947695331, i19, -1, "com.wangzan101.mika.files.ui.FileLibraryScreen.<anonymous>.<anonymous> (FileLibraryScreen.kt:650)");
                        }
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(iIntValue, composer21, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer21, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer19, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer20, 1572918, 0, 16316);
                Unit unit9 = Unit.INSTANCE;
                Unit unit10 = Unit.INSTANCE;
                composer10 = composer20;
            }
            composer10.endReplaceGroup();
            if (FileLibraryScreen$lambda$76(mutableState25)) {
                Composer composer21 = composer10;
                composer21.startReplaceGroup(i11);
                Object objRememberedValue40 = composer21.rememberedValue();
                if (objRememberedValue40 == Composer.INSTANCE.getEmpty()) {
                    mutableState9 = mutableState25;
                    objRememberedValue40 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FileLibraryScreenKt.FileLibraryScreen$lambda$134$lambda$133(mutableState9);
                        }
                    };
                    composer21.updateRememberedValue(objRememberedValue40);
                } else {
                    mutableState9 = mutableState25;
                }
                composer21.endReplaceGroup();
                Composer composer22 = composer21;
                AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue40, ComposableLambdaKt.rememberComposableLambda(-71015926, true, new AnonymousClass18(mutableState9), composer21, 54), null, null, null, null, ComposableSingletons$FileLibraryScreenKt.INSTANCE.getLambda$267790543$app_release(), null, 0L, 0L, 0L, 0L, 0.0f, null, composer22, 1572918, 0, 16316);
                composer11 = composer22;
            } else {
                composer11 = composer10;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function13 = function10;
            function14 = function9;
            function15 = function12;
            conversationStore3 = conversationStore2;
            composer12 = composer11;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer12.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return FileLibraryScreenKt.FileLibraryScreen$lambda$135(vm, str, z, onBack, onAdded, function15, conversationStore3, function13, function14, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int FileLibraryScreen$lambda$19(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState FileLibraryScreen$lambda$27$lambda$26() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String FileLibraryScreen$lambda$28(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState FileLibraryScreen$lambda$31$lambda$30(boolean z, String str) {
        if (z) {
            str = null;
        } else if (str == null) {
            str = "";
        }
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String FileLibraryScreen$lambda$32(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableIntState FileLibraryScreen$lambda$35$lambda$34() {
        return SnapshotIntStateKt.mutableIntStateOf(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int FileLibraryScreen$lambda$36(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState FileLibraryScreen$lambda$39$lambda$38() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LibraryFileType FileLibraryScreen$lambda$40(MutableState<LibraryFileType> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FileLibraryScreen$lambda$43(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FileLibraryScreen$lambda$44(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FileLibraryScreen$lambda$46(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FileLibraryScreen$lambda$47(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FileLibraryScreen$lambda$49(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FileLibraryScreen$lambda$50(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final LibraryRow FileLibraryScreen$lambda$52(MutableState<LibraryRow> mutableState) {
        return mutableState.getValue();
    }

    private static final LibraryRow FileLibraryScreen$lambda$55(MutableState<LibraryRow> mutableState) {
        return mutableState.getValue();
    }

    private static final Boolean FileLibraryScreen$lambda$58(MutableState<Boolean> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean FileLibraryScreen$lambda$61(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FileLibraryScreen$lambda$62(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FileLibraryScreen$lambda$64(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FileLibraryScreen$lambda$65(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FileLibraryScreen$lambda$67(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FileLibraryScreen$lambda$68(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair<Integer, Integer> FileLibraryScreen$lambda$70(MutableState<Pair<Integer, Integer>> mutableState) {
        return mutableState.getValue();
    }

    private static final Integer FileLibraryScreen$lambda$73(MutableState<Integer> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean FileLibraryScreen$lambda$76(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FileLibraryScreen$lambda$77(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState FileLibraryScreen$lambda$79$lambda$78() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FileLibraryScreen$lambda$80(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FileLibraryScreen$lambda$81(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState FileLibraryScreen$lambda$83$lambda$82() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<String> FileLibraryScreen$lambda$84(MutableState<List<String>> mutableState) {
        return mutableState.getValue();
    }

    private static final LibraryBatchResult FileLibraryScreen$lambda$87(MutableState<LibraryBatchResult> mutableState) {
        return mutableState.getValue();
    }

    private static final LibraryShareOutcome FileLibraryScreen$lambda$90(MutableState<LibraryShareOutcome> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String FileLibraryScreen$displayTitle(Map<String, String> map, Map<String, String> map2, Map<String, String> map3, String str) {
        return libraryConversationDisplay(str, map, map2, map3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FileLibraryScreen$exitSelection(MutableState<Boolean> mutableState, MutableState<List<String>> mutableState2) {
        FileLibraryScreen$lambda$81(mutableState, false);
        mutableState2.setValue(CollectionsKt.emptyList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileLibraryScreen$lambda$99$lambda$98(Function0 function0, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        if (!FileLibraryScreen$lambda$80(mutableState) || FileLibraryScreen$lambda$64(mutableState2)) {
            function0.invoke();
        } else {
            FileLibraryScreen$exitSelection(mutableState, mutableState3);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FileLibraryScreen$add(CoroutineScope coroutineScope, Context context, ChatViewModel chatViewModel, Function1<? super String, Boolean> function1, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Integer> mutableState3, LibraryRow libraryRow, String str) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FileLibraryScreenKt$FileLibraryScreen$add$1(context, chatViewModel, str, libraryRow, function1, mutableState, mutableState2, mutableState3, null), 3, null);
    }

    private static final void FileLibraryScreen$addOne(boolean z, String str, ChatViewModel chatViewModel, MutableState<Boolean> mutableState, MutableState<LibraryRow> mutableState2, CoroutineScope coroutineScope, Context context, Function1<? super String, Boolean> function1, MutableState<Boolean> mutableState3, MutableState<Integer> mutableState4, LibraryRow libraryRow) {
        if (FileLibraryScreen$lambda$64(mutableState)) {
            return;
        }
        if (z) {
            mutableState2.setValue(libraryRow);
            return;
        }
        if (str != null) {
            FileLibraryScreen$add(coroutineScope, context, chatViewModel, function1, mutableState, mutableState3, mutableState4, libraryRow, str);
        } else if (chatViewModel.getUi().getValue().getConversationId() == null) {
            FileLibraryScreen$add(coroutineScope, context, chatViewModel, function1, mutableState, mutableState3, mutableState4, libraryRow, chatViewModel.libraryTargetConversation());
        } else {
            mutableState4.setValue(Integer.valueOf(R.string.file_library_error));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FileLibraryScreen$preview(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, Context context, MutableState<Integer> mutableState2, LibraryRow libraryRow) {
        if (FileLibraryScreen$lambda$64(mutableState)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FileLibraryScreenKt$FileLibraryScreen$preview$1(context, libraryRow, mutableState, mutableState2, null), 3, null);
    }

    private static final void FileLibraryScreen$openInChat(Function2<? super String, ? super ChatTarget, Boolean> function2, MutableState<Boolean> mutableState, MutableState<Integer> mutableState2, LibraryRow libraryRow) {
        FileSource source;
        if (FileLibraryScreen$lambda$64(mutableState) || (source = libraryRow.getSource()) == null || function2.invoke(source.getConversationId(), fileLibraryTarget(source, libraryRow.getInput())).booleanValue()) {
            return;
        }
        mutableState2.setValue(Integer.valueOf(R.string.file_library_open_failed));
    }

    private static final void FileLibraryScreen$shareOne(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, Context context, MutableState<Integer> mutableState2, LibraryRow libraryRow) {
        if (FileLibraryScreen$lambda$64(mutableState)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FileLibraryScreenKt$FileLibraryScreen$shareOne$1(context, libraryRow, mutableState, mutableState2, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FileLibraryScreen$enterSelection(MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<List<String>> mutableState3, LibraryRow libraryRow) {
        if (FileLibraryScreen$lambda$64(mutableState)) {
            return;
        }
        FileLibraryScreen$lambda$81(mutableState2, true);
        mutableState3.setValue(CollectionsKt.listOf(libraryRow.getKey()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FileLibraryScreen$addSelected(List<LibraryRow> list, CoroutineScope coroutineScope, MutableState<Boolean> mutableState, Set<String> set, Function6<? super Context, ? super ChatViewModel, ? super String, ? super List<? extends LibraryFileHandle>, ? super Function2<? super Integer, ? super Integer, Unit>, ? super Continuation<? super LibraryBatchOutcome>, ? extends Object> function6, Context context, ChatViewModel chatViewModel, Function1<? super String, Boolean> function1, MutableState<Boolean> mutableState2, MutableState<Pair<Integer, Integer>> mutableState3, MutableState<Integer> mutableState4, MutableState<Boolean> mutableState5, MutableState<List<String>> mutableState6, MutableState<Boolean> mutableState7, MutableState<LibraryBatchResult> mutableState8, String str) {
        if (FileLibraryScreen$lambda$64(mutableState)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (set.contains(((LibraryRow) obj).getKey())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FileLibraryScreenKt$FileLibraryScreen$addSelected$1(arrayList2, function6, context, chatViewModel, str, function1, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FileLibraryScreen$shareSelected(List<LibraryRow> list, CoroutineScope coroutineScope, MutableState<Boolean> mutableState, Set<String> set, Function4<? super Context, ? super List<? extends LibraryFileHandle>, ? super Function2<? super Integer, ? super Integer, Unit>, ? super Continuation<? super LibraryShareOutcome>, ? extends Object> function4, Context context, MutableState<Boolean> mutableState2, MutableState<Pair<Integer, Integer>> mutableState3, MutableState<LibraryShareOutcome> mutableState4) {
        if (FileLibraryScreen$lambda$64(mutableState)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (set.contains(((LibraryRow) obj).getKey())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FileLibraryScreenKt$FileLibraryScreen$shareSelected$1(arrayList2, function4, context, mutableState, mutableState2, mutableState3, mutableState4, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FileLibraryScreen$chooseTarget(boolean z, String str, ChatViewModel chatViewModel, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, List<LibraryRow> list, CoroutineScope coroutineScope, Set<String> set, Function6<? super Context, ? super ChatViewModel, ? super String, ? super List<? extends LibraryFileHandle>, ? super Function2<? super Integer, ? super Integer, Unit>, ? super Continuation<? super LibraryBatchOutcome>, ? extends Object> function6, Context context, Function1<? super String, Boolean> function1, MutableState<Boolean> mutableState3, MutableState<Pair<Integer, Integer>> mutableState4, MutableState<Integer> mutableState5, MutableState<Boolean> mutableState6, MutableState<List<String>> mutableState7, MutableState<Boolean> mutableState8, MutableState<LibraryBatchResult> mutableState9) {
        if (FileLibraryScreen$lambda$64(mutableState)) {
            return;
        }
        if (z) {
            FileLibraryScreen$lambda$62(mutableState2, true);
        } else if (str != null) {
            FileLibraryScreen$addSelected(list, coroutineScope, mutableState, set, function6, context, chatViewModel, function1, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9, str);
        } else {
            FileLibraryScreen$addSelected(list, coroutineScope, mutableState, set, function6, context, chatViewModel, function1, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9, chatViewModel.libraryTargetConversation());
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8, reason: invalid class name */
    /* JADX INFO: compiled from: FileLibraryScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass8 implements Function3<BoxScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $actionsAvailable$delegate;
        final /* synthetic */ MutableState<LibraryRow> $actionsFor$delegate;
        final /* synthetic */ Function6<Context, ChatViewModel, String, List<? extends LibraryFileHandle>, Function2<? super Integer, ? super Integer, Unit>, Continuation<? super LibraryBatchOutcome>, Object> $addBatch;
        final /* synthetic */ List<LibraryRow> $allRows;
        final /* synthetic */ Set<String> $archivedIds;
        final /* synthetic */ MutableState<LibraryBatchResult> $batchResult$delegate;
        final /* synthetic */ MutableState<Boolean> $choosingBatch$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<String> $conversation$delegate;
        final /* synthetic */ String $conversationLabel;
        final /* synthetic */ MutableState<Boolean> $conversationMenu$delegate;
        final /* synthetic */ MutableState<Integer> $error$delegate;
        final /* synthetic */ boolean $fromDrawer;
        final /* synthetic */ String $initialConversation;
        final /* synthetic */ State<LibraryLoaded> $loaded$delegate;
        final /* synthetic */ Function1<String, Boolean> $onAdded;
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ MutableState<Pair<Integer, Integer>> $progress$delegate;
        final /* synthetic */ Map<String, String> $projectIds;
        final /* synthetic */ Map<String, String> $projectNames;
        final /* synthetic */ MutableState<String> $query$delegate;
        final /* synthetic */ MutableIntState $revision$delegate;
        final /* synthetic */ List<LibraryRow> $rows;
        final /* synthetic */ MutableState<Boolean> $savedElsewhere$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ Set<String> $selected;
        final /* synthetic */ MutableState<List<String>> $selectedList$delegate;
        final /* synthetic */ MutableState<Boolean> $selecting$delegate;
        final /* synthetic */ Function4<Context, List<? extends LibraryFileHandle>, Function2<? super Integer, ? super Integer, Unit>, Continuation<? super LibraryShareOutcome>, Object> $shareBatch;
        final /* synthetic */ MutableState<LibraryShareOutcome> $shareResult$delegate;
        final /* synthetic */ MutableState<Boolean> $shareWorking$delegate;
        final /* synthetic */ MutableIntState $source$delegate;
        final /* synthetic */ String $sourceLabel;
        final /* synthetic */ MutableState<Boolean> $sourceMenu$delegate;
        final /* synthetic */ Map<String, String> $titles;
        final /* synthetic */ MutableState<LibraryFileType> $type$delegate;
        final /* synthetic */ String $typeLabel;
        final /* synthetic */ MutableState<Boolean> $typeMenu$delegate;
        final /* synthetic */ ChatViewModel $vm;
        final /* synthetic */ MutableState<Boolean> $working$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass8(List<LibraryRow> list, MutableState<Boolean> mutableState, MutableState<List<String>> mutableState2, Function0<Unit> function0, Context context, Set<String> set, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Set<String> set2, CoroutineScope coroutineScope, List<LibraryRow> list2, Function4<? super Context, ? super List<? extends LibraryFileHandle>, ? super Function2<? super Integer, ? super Integer, Unit>, ? super Continuation<? super LibraryShareOutcome>, ? extends Object> function4, boolean z, String str, Function6<? super Context, ? super ChatViewModel, ? super String, ? super List<? extends LibraryFileHandle>, ? super Function2<? super Integer, ? super Integer, Unit>, ? super Continuation<? super LibraryBatchOutcome>, ? extends Object> function6, ChatViewModel chatViewModel, Function1<? super String, Boolean> function1, MutableState<Boolean> mutableState3, String str2, String str3, String str4, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<Boolean> mutableState6, MutableIntState mutableIntState, MutableState<Boolean> mutableState7, MutableState<LibraryFileType> mutableState8, MutableState<Boolean> mutableState9, State<LibraryLoaded> state, MutableIntState mutableIntState2, MutableState<Integer> mutableState10, MutableState<Boolean> mutableState11, MutableState<LibraryRow> mutableState12, MutableState<Boolean> mutableState13, MutableState<Pair<Integer, Integer>> mutableState14, MutableState<LibraryShareOutcome> mutableState15, MutableState<Boolean> mutableState16, MutableState<Boolean> mutableState17, MutableState<LibraryBatchResult> mutableState18) {
            this.$rows = list;
            this.$selecting$delegate = mutableState;
            this.$selectedList$delegate = mutableState2;
            this.$onBack = function0;
            this.$context = context;
            this.$selected = set;
            this.$titles = map;
            this.$projectIds = map2;
            this.$projectNames = map3;
            this.$archivedIds = set2;
            this.$scope = coroutineScope;
            this.$allRows = list2;
            this.$shareBatch = function4;
            this.$fromDrawer = z;
            this.$initialConversation = str;
            this.$addBatch = function6;
            this.$vm = chatViewModel;
            this.$onAdded = function1;
            this.$working$delegate = mutableState3;
            this.$conversationLabel = str2;
            this.$sourceLabel = str3;
            this.$typeLabel = str4;
            this.$query$delegate = mutableState4;
            this.$conversation$delegate = mutableState5;
            this.$conversationMenu$delegate = mutableState6;
            this.$source$delegate = mutableIntState;
            this.$sourceMenu$delegate = mutableState7;
            this.$type$delegate = mutableState8;
            this.$typeMenu$delegate = mutableState9;
            this.$loaded$delegate = state;
            this.$revision$delegate = mutableIntState2;
            this.$error$delegate = mutableState10;
            this.$actionsAvailable$delegate = mutableState11;
            this.$actionsFor$delegate = mutableState12;
            this.$shareWorking$delegate = mutableState13;
            this.$progress$delegate = mutableState14;
            this.$shareResult$delegate = mutableState15;
            this.$choosingBatch$delegate = mutableState16;
            this.$savedElsewhere$delegate = mutableState17;
            this.$batchResult$delegate = mutableState18;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer, Integer num) {
            invoke(boxScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$37$lambda$2$lambda$1(MutableState mutableState, MutableState mutableState2) {
            FileLibraryScreenKt.FileLibraryScreen$exitSelection(mutableState, mutableState2);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$37$lambda$5$lambda$4(List list, MutableState mutableState) {
            LibrarySelection librarySelection = LibrarySelection.INSTANCE;
            Set<String> set = CollectionsKt.toSet(FileLibraryScreenKt.FileLibraryScreen$lambda$84(mutableState));
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((LibraryRow) it.next()).getKey());
            }
            FileLibraryScreenKt.FileLibraryScreen$lambda$85(mutableState, CollectionsKt.toList(librarySelection.toggleAll(set, arrayList)));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$37$lambda$8$lambda$7(MutableState mutableState) {
            FileLibraryScreenKt.FileLibraryScreen$lambda$81(mutableState, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$37$lambda$11$lambda$10$lambda$9(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            FileLibraryScreenKt.FileLibraryScreen$lambda$29(mutableState, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$37$lambda$14$lambda$13$lambda$12(MutableIntState mutableIntState) {
            FileLibraryScreenKt.FileLibraryScreen$lambda$20(mutableIntState, FileLibraryScreenKt.FileLibraryScreen$lambda$19(mutableIntState) + 1);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$37$lambda$17$lambda$16$lambda$15(MutableIntState mutableIntState) {
            FileLibraryScreenKt.FileLibraryScreen$lambda$20(mutableIntState, FileLibraryScreenKt.FileLibraryScreen$lambda$19(mutableIntState) + 1);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invoke$lambda$37$lambda$32$lambda$31$lambda$30$lambda$20(int i, LibraryRow item) {
            Intrinsics.checkNotNullParameter(item, "item");
            return item.getKey();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$37$lambda$34$lambda$33(List list, CoroutineScope coroutineScope, MutableState mutableState, Set set, Function4 function4, Context context, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4) {
            FileLibraryScreenKt.FileLibraryScreen$shareSelected(list, coroutineScope, mutableState, set, function4, context, mutableState2, mutableState3, mutableState4);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$37$lambda$36$lambda$35(boolean z, String str, ChatViewModel chatViewModel, MutableState mutableState, MutableState mutableState2, List list, CoroutineScope coroutineScope, Set set, Function6 function6, Context context, Function1 function1, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8, MutableState mutableState9) {
            FileLibraryScreenKt.FileLibraryScreen$chooseTarget(z, str, chatViewModel, mutableState, mutableState2, list, coroutineScope, set, function6, context, function1, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9);
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v31 ??, still in use, count: 1, list:
              (r11v31 ?? I:java.lang.Object) from 0x0c6c: INVOKE (r97v0 ?? I:androidx.compose.runtime.Composer), (r11v31 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:931)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
            */
        public final void invoke(
        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v31 ??, still in use, count: 1, list:
              (r11v31 ?? I:java.lang.Object) from 0x0c6c: INVOKE (r97v0 ?? I:androidx.compose.runtime.Composer), (r11v31 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:931)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            */
        /*  JADX ERROR: Method generation error
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r96v0 ??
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

        /* JADX INFO: Access modifiers changed from: private */
        public static final Boolean invoke$lambda$37$lambda$32$lambda$31$lambda$30$lambda$29$lambda$22(State<Boolean> state) {
            return state.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$37$lambda$32$lambda$31(Map map, final Context context, final Set set, final Map map2, final Map map3, final Map map4, final CoroutineScope coroutineScope, final MutableState mutableState, final MutableState mutableState2, final MutableIntState mutableIntState, final MutableState mutableState3, final Set set2, final MutableState mutableState4, final MutableState mutableState5, final MutableState mutableState6, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            for (Map.Entry entry : map.entrySet()) {
                Object obj = (LocalDate) entry.getKey();
                final List list = (List) entry.getValue();
                if (obj == null) {
                    obj = EnvironmentCompat.MEDIA_UNKNOWN;
                }
                LazyListScope.item$default(LazyColumn, "day:" + obj, null, ComposableLambdaKt.composableLambdaInstance(1387183480, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$1$9$1$1$1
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
                            ComposerKt.traceEventStart(1387183480, i, -1, "com.wangzan101.mika.files.ui.FileLibraryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FileLibraryScreen.kt:478)");
                        }
                        FileLibraryPartsKt.LibraryDayHeader(FileLibraryPartsKt.dayLabel(((LibraryRow) CollectionsKt.first((List) list)).getAt(), composer, 0), composer, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 2, null);
                final Function2 function2 = new Function2() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FileLibraryScreenKt.AnonymousClass8.invoke$lambda$37$lambda$32$lambda$31$lambda$30$lambda$20(((Integer) obj2).intValue(), (LibraryRow) obj3);
                    }
                };
                LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$invoke$lambda$37$lambda$32$lambda$31$lambda$30$$inlined$itemsIndexed$default$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                        return invoke(num.intValue());
                    }

                    public final Object invoke(int i) {
                        return function2.invoke(Integer.valueOf(i), list.get(i));
                    }
                }, new Function1<Integer, Object>() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$invoke$lambda$37$lambda$32$lambda$31$lambda$30$$inlined$itemsIndexed$default$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                        return invoke(num.intValue());
                    }

                    public final Object invoke(int i) {
                        list.get(i);
                        return null;
                    }
                }, ComposableLambdaKt.composableLambdaInstance(-1091073711, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$invoke$lambda$37$lambda$32$lambda$31$lambda$30$$inlined$itemsIndexed$default$3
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
                        boolean z;
                        int i4;
                        ComposerKt.sourceInformation(composer, "C188@8866L26:LazyDsl.kt#428nma");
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
                            ComposerKt.traceEventStart(-1091073711, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
                        }
                        final LibraryRow libraryRow = (LibraryRow) list.get(i);
                        composer.startReplaceGroup(-1446777440);
                        LibraryFileHandle handle = libraryRow.getHandle();
                        Integer numValueOf = Integer.valueOf(FileLibraryScreenKt.FileLibraryScreen$lambda$19(mutableIntState));
                        composer.startReplaceGroup(-1633490746);
                        boolean zChangedInstance = composer.changedInstance(context) | composer.changedInstance(libraryRow);
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = (Function2) new FileLibraryScreenKt$FileLibraryScreen$8$1$9$1$1$3$available$2$1(context, libraryRow, null);
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        final State stateProduceState = SnapshotStateKt.produceState(null, handle, numValueOf, (Function2) objRememberedValue, composer, 6);
                        Boolean boolInvoke$lambda$37$lambda$32$lambda$31$lambda$30$lambda$29$lambda$22 = FileLibraryScreenKt.AnonymousClass8.invoke$lambda$37$lambda$32$lambda$31$lambda$30$lambda$29$lambda$22(stateProduceState);
                        boolean zContains = set.contains(libraryRow.getKey());
                        boolean zFileLibraryScreen$lambda$80 = FileLibraryScreenKt.FileLibraryScreen$lambda$80(mutableState);
                        boolean zFileLibraryScreen$lambda$64 = FileLibraryScreenKt.FileLibraryScreen$lambda$64(mutableState3);
                        List<String> conversations = libraryRow.getConversations();
                        composer.startReplaceGroup(-1746271574);
                        boolean zChangedInstance2 = composer.changedInstance(map2) | composer.changedInstance(map3) | composer.changedInstance(map4);
                        Object objRememberedValue2 = composer.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            final Map map5 = map2;
                            final Map map6 = map3;
                            final Map map7 = map4;
                            objRememberedValue2 = (Function1) new Function1<String, CharSequence>() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$1$9$1$1$3$1$1
                                @Override // kotlin.jvm.functions.Function1
                                public final CharSequence invoke(String it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    String strFileLibraryScreen$displayTitle = FileLibraryScreenKt.FileLibraryScreen$displayTitle(map5, map6, map7, it);
                                    return strFileLibraryScreen$displayTitle != null ? strFileLibraryScreen$displayTitle : it;
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        composer.endReplaceGroup();
                        String strJoinToString$default = CollectionsKt.joinToString$default(conversations, str, null, null, 0, null, (Function1) objRememberedValue2, 30, null);
                        List<String> conversations2 = libraryRow.getConversations();
                        if (!(conversations2 instanceof Collection) || !conversations2.isEmpty()) {
                            Iterator<T> it = conversations2.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z = false;
                                    break;
                                } else {
                                    if (set2.contains((String) it.next())) {
                                        z = true;
                                        break;
                                    }
                                }
                            }
                        } else {
                            z = false;
                            break;
                        }
                        if (libraryRow.getDeviceImport()) {
                            i4 = R.string.dev_device_files;
                        } else {
                            i4 = libraryRow.getInput() ? R.string.file_library_input : R.string.file_library_output;
                        }
                        String strStringResource = StringResources_androidKt.stringResource(i4, composer, 0);
                        boolean z2 = i > 0;
                        composer.startReplaceGroup(-1224400529);
                        boolean zChangedInstance3 = composer.changedInstance(coroutineScope) | composer.changedInstance(context) | composer.changedInstance(libraryRow);
                        Object objRememberedValue3 = composer.rememberedValue();
                        if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            final CoroutineScope coroutineScope2 = coroutineScope;
                            final MutableState mutableState7 = mutableState3;
                            final Context context2 = context;
                            final MutableState mutableState8 = mutableState4;
                            objRememberedValue3 = (Function0) new Function0<Unit>() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$1$9$1$1$3$3$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    FileLibraryScreenKt.FileLibraryScreen$preview(coroutineScope2, mutableState7, context2, mutableState8, libraryRow);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue3);
                        }
                        Function0 function0 = (Function0) objRememberedValue3;
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(-1224400529);
                        boolean zChanged = composer.changed(mutableState) | composer.changed(mutableState2) | composer.changedInstance(libraryRow);
                        Object objRememberedValue4 = composer.rememberedValue();
                        if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            final MutableState mutableState9 = mutableState3;
                            final MutableState mutableState10 = mutableState;
                            final MutableState mutableState11 = mutableState2;
                            objRememberedValue4 = (Function0) new Function0<Unit>() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$1$9$1$1$3$4$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    FileLibraryScreenKt.FileLibraryScreen$enterSelection(mutableState9, mutableState10, mutableState11, libraryRow);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue4);
                        }
                        Function0 function1 = (Function0) objRememberedValue4;
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(-1633490746);
                        boolean zChanged2 = composer.changed(mutableState2) | composer.changedInstance(libraryRow);
                        Object objRememberedValue5 = composer.rememberedValue();
                        if (zChanged2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            final MutableState mutableState12 = mutableState2;
                            objRememberedValue5 = (Function0) new Function0<Unit>() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$1$9$1$1$3$5$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    FileLibraryScreenKt.FileLibraryScreen$lambda$85(mutableState12, CollectionsKt.toList(LibrarySelection.INSTANCE.toggle(CollectionsKt.toSet(FileLibraryScreenKt.FileLibraryScreen$lambda$84(mutableState12)), libraryRow.getKey())));
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue5);
                        }
                        Function0 function3 = (Function0) objRememberedValue5;
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(-1224400529);
                        boolean zChanged3 = composer.changed(stateProduceState) | composer.changedInstance(libraryRow);
                        Object objRememberedValue6 = composer.rememberedValue();
                        if (zChanged3 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            final MutableState mutableState13 = mutableState5;
                            final MutableState mutableState14 = mutableState6;
                            objRememberedValue6 = (Function0) new Function0<Unit>() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$1$9$1$1$3$6$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    mutableState13.setValue(FileLibraryScreenKt.AnonymousClass8.invoke$lambda$37$lambda$32$lambda$31$lambda$30$lambda$29$lambda$22(stateProduceState));
                                    mutableState14.setValue(libraryRow);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue6);
                        }
                        composer.endReplaceGroup();
                        FileLibraryPartsKt.LibraryFileRow(libraryRow, boolInvoke$lambda$37$lambda$32$lambda$31$lambda$30$lambda$29$lambda$22, zContains, zFileLibraryScreen$lambda$80, zFileLibraryScreen$lambda$64, strJoinToString$default, z, strStringResource, z2, function0, function1, function3, (Function0) objRememberedValue6, composer, 0, 0);
                        composer.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileLibraryScreen$lambda$118$lambda$105$lambda$104(LibraryRow libraryRow, Function2 function2, MutableState mutableState, MutableState mutableState2) {
        FileLibraryScreen$openInChat(function2, mutableState, mutableState2, libraryRow);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileLibraryScreen$lambda$118$lambda$108$lambda$107$lambda$106(MutableIntState mutableIntState) {
        mutableIntState.setIntValue(FileLibraryScreen$lambda$19(mutableIntState) + 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileLibraryScreen$lambda$118$lambda$115$lambda$110$lambda$109(LibraryRow libraryRow, CoroutineScope coroutineScope, MutableState mutableState, Context context, MutableState mutableState2) {
        FileLibraryScreen$preview(coroutineScope, mutableState, context, mutableState2, libraryRow);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileLibraryScreen$lambda$118$lambda$115$lambda$112$lambda$111(LibraryRow libraryRow, boolean z, String str, ChatViewModel chatViewModel, MutableState mutableState, MutableState mutableState2, CoroutineScope coroutineScope, Context context, Function1 function1, MutableState mutableState3, MutableState mutableState4) {
        FileLibraryScreen$addOne(z, str, chatViewModel, mutableState, mutableState2, coroutineScope, context, function1, mutableState3, mutableState4, libraryRow);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileLibraryScreen$lambda$118$lambda$115$lambda$114$lambda$113(LibraryRow libraryRow, CoroutineScope coroutineScope, MutableState mutableState, Context context, MutableState mutableState2) {
        FileLibraryScreen$shareOne(coroutineScope, mutableState, context, mutableState2, libraryRow);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileLibraryScreen$lambda$118$lambda$117$lambda$116(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileLibraryScreen$lambda$121$lambda$120$lambda$119(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$13, reason: invalid class name */
    /* JADX INFO: compiled from: FileLibraryScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass13 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function6<Context, ChatViewModel, String, List<? extends LibraryFileHandle>, Function2<? super Integer, ? super Integer, Unit>, Continuation<? super LibraryBatchOutcome>, Object> $addBatch;
        final /* synthetic */ List<LibraryRow> $allRows;
        final /* synthetic */ MutableState<LibraryBatchResult> $batchResult$delegate;
        final /* synthetic */ MutableState<Boolean> $choosingBatch$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<Integer> $error$delegate;
        final /* synthetic */ String $initialConversation;
        final /* synthetic */ Function1<String, Boolean> $onAdded;
        final /* synthetic */ MutableState<Pair<Integer, Integer>> $progress$delegate;
        final /* synthetic */ Map<String, String> $projectIds;
        final /* synthetic */ Map<String, String> $projectNames;
        final /* synthetic */ MutableState<Boolean> $savedElsewhere$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ Set<String> $selected;
        final /* synthetic */ MutableState<List<String>> $selectedList$delegate;
        final /* synthetic */ MutableState<Boolean> $selecting$delegate;
        final /* synthetic */ MutableState<Boolean> $shareWorking$delegate;
        final /* synthetic */ ConversationStore $store;
        final /* synthetic */ Map<String, String> $titles;
        final /* synthetic */ ChatViewModel $vm;
        final /* synthetic */ MutableState<Boolean> $working$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass13(ChatViewModel chatViewModel, List<LibraryRow> list, Set<String> set, CoroutineScope coroutineScope, Function6<? super Context, ? super ChatViewModel, ? super String, ? super List<? extends LibraryFileHandle>, ? super Function2<? super Integer, ? super Integer, Unit>, ? super Continuation<? super LibraryBatchOutcome>, ? extends Object> function6, Context context, MutableState<Boolean> mutableState, MutableState<List<String>> mutableState2, Function1<? super String, Boolean> function1, ConversationStore conversationStore, Map<String, String> map, String str, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5, MutableState<Pair<Integer, Integer>> mutableState6, MutableState<Integer> mutableState7, MutableState<Boolean> mutableState8, MutableState<LibraryBatchResult> mutableState9, Map<String, String> map2, Map<String, String> map3) {
            this.$vm = chatViewModel;
            this.$allRows = list;
            this.$selected = set;
            this.$scope = coroutineScope;
            this.$addBatch = function6;
            this.$context = context;
            this.$selecting$delegate = mutableState;
            this.$selectedList$delegate = mutableState2;
            this.$onAdded = function1;
            this.$store = conversationStore;
            this.$titles = map;
            this.$initialConversation = str;
            this.$choosingBatch$delegate = mutableState3;
            this.$working$delegate = mutableState4;
            this.$shareWorking$delegate = mutableState5;
            this.$progress$delegate = mutableState6;
            this.$error$delegate = mutableState7;
            this.$savedElsewhere$delegate = mutableState8;
            this.$batchResult$delegate = mutableState9;
            this.$projectIds = map2;
            this.$projectNames = map3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$1$lambda$0(ConversationStore conversationStore, MutableState mutableState, List list, CoroutineScope coroutineScope, MutableState mutableState2, Set set, Function6 function6, Context context, ChatViewModel chatViewModel, Function1 function1, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8, MutableState mutableState9) {
            FileLibraryScreenKt.FileLibraryScreen$lambda$62(mutableState, false);
            FileLibraryScreenKt.FileLibraryScreen$addSelected(list, coroutineScope, mutableState2, set, function6, context, chatViewModel, function1, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9, conversationStore.newConversation());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$5$lambda$4$lambda$3(String str, MutableState mutableState, List list, CoroutineScope coroutineScope, MutableState mutableState2, Set set, Function6 function6, Context context, ChatViewModel chatViewModel, Function1 function1, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8, MutableState mutableState9) {
            FileLibraryScreenKt.FileLibraryScreen$lambda$62(mutableState, false);
            FileLibraryScreenKt.FileLibraryScreen$addSelected(list, coroutineScope, mutableState2, set, function6, context, chatViewModel, function1, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9, str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$7$lambda$6(String str, MutableState mutableState, List list, CoroutineScope coroutineScope, MutableState mutableState2, Set set, Function6 function6, Context context, ChatViewModel chatViewModel, Function1 function1, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8, MutableState mutableState9) {
            FileLibraryScreenKt.FileLibraryScreen$lambda$62(mutableState, false);
            FileLibraryScreenKt.FileLibraryScreen$addSelected(list, coroutineScope, mutableState2, set, function6, context, chatViewModel, function1, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9, str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$9$lambda$8(ChatViewModel chatViewModel, MutableState mutableState, List list, CoroutineScope coroutineScope, MutableState mutableState2, Set set, Function6 function6, Context context, Function1 function1, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8, MutableState mutableState9) {
            FileLibraryScreenKt.FileLibraryScreen$lambda$62(mutableState, false);
            FileLibraryScreenKt.FileLibraryScreen$addSelected(list, coroutineScope, mutableState2, set, function6, context, chatViewModel, function1, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9, chatViewModel.libraryTargetConversation());
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r46v0 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        public final void invoke(androidx.compose.runtime.Composer r78, int r79) {
            /*
                Method dump skipped, instruction units count: 1639
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.files.ui.FileLibraryScreenKt.AnonymousClass13.invoke(androidx.compose.runtime.Composer, int):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileLibraryScreen$lambda$123$lambda$122(MutableState mutableState) {
        FileLibraryScreen$lambda$62(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$12, reason: invalid class name */
    /* JADX INFO: compiled from: FileLibraryScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass12 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $choosingBatch$delegate;

        AnonymousClass12(MutableState<Boolean> mutableState) {
            this.$choosingBatch$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            FileLibraryScreenKt.FileLibraryScreen$lambda$62(mutableState, false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1597396577, i, -1, "com.wangzan101.mika.files.ui.FileLibraryScreen.<anonymous> (FileLibraryScreen.kt:589)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$choosingBatch$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$12$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FileLibraryScreenKt.AnonymousClass12.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$FileLibraryScreenKt.INSTANCE.getLambda$1056603614$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileLibraryScreen$lambda$126$lambda$125$lambda$124(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileLibraryScreen$lambda$129$lambda$128$lambda$127(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileLibraryScreen$lambda$132$lambda$131$lambda$130(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$18, reason: invalid class name */
    /* JADX INFO: compiled from: FileLibraryScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass18 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $savedElsewhere$delegate;

        AnonymousClass18(MutableState<Boolean> mutableState) {
            this.$savedElsewhere$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            FileLibraryScreenKt.FileLibraryScreen$lambda$77(mutableState, false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-71015926, i, -1, "com.wangzan101.mika.files.ui.FileLibraryScreen.<anonymous> (FileLibraryScreen.kt:652)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$savedElsewhere$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$18$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FileLibraryScreenKt.AnonymousClass18.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$FileLibraryScreenKt.INSTANCE.m7982getLambda$82010553$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileLibraryScreen$lambda$134$lambda$133(MutableState mutableState) {
        FileLibraryScreen$lambda$77(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FileLibraryScreen$lambda$20(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<ConversationSummary> FileLibraryScreen$lambda$23(State<? extends List<ConversationSummary>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LibraryLoaded FileLibraryScreen$lambda$25(State<LibraryLoaded> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FileLibraryScreen$lambda$29(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FileLibraryScreen$lambda$85(MutableState<List<String>> mutableState, List<String> list) {
        mutableState.setValue(list);
    }

    private static final List<Project> FileLibraryScreen$lambda$93(State<? extends List<Project>> state) {
        return state.getValue();
    }
}
