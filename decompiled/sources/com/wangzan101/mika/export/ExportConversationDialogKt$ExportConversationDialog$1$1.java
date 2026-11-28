package com.wangzan101.mika.export;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.agent.AttachmentLines;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.export.ExportBlockId;
import com.wangzan101.mika.core.export.ExportIds;
import com.wangzan101.mika.core.screen.user.UserScreenMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ExportConversationDialog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.export.ExportConversationDialogKt$ExportConversationDialog$1$1", f = "ExportConversationDialog.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
final class ExportConversationDialogKt$ExportConversationDialog$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $conversationId;
    final /* synthetic */ MutableState<ExportPreview> $exportPreview$delegate;
    final /* synthetic */ MutableState<Set<ExportBlockId>> $selected$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ExportConversationDialogKt$ExportConversationDialog$1$1(Context context, String str, MutableState<ExportPreview> mutableState, MutableState<Set<ExportBlockId>> mutableState2, Continuation<? super ExportConversationDialogKt$ExportConversationDialog$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$conversationId = str;
        this.$exportPreview$delegate = mutableState;
        this.$selected$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExportConversationDialogKt$ExportConversationDialog$1$1(this.$context, this.$conversationId, this.$exportPreview$delegate, this.$selected$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ExportConversationDialogKt$ExportConversationDialog$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objWithContext;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new ExportConversationDialogKt$ExportConversationDialog$1$1$records$1(this.$context, this.$conversationId, null), this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objWithContext = obj;
        }
        List list = (List) objWithContext;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        List<Pair> list2 = list;
        for (Pair pair : list2) {
            Turn turn = (Turn) pair.component1();
            if (!((List) pair.component2()).isEmpty() || !AttachmentLines.INSTANCE.parse(turn.getUserText()).getFiles().isEmpty()) {
                booleanRef.element = true;
            }
            if (UserScreenMessage.INSTANCE.has(turn.getUserText())) {
                booleanRef2.element = true;
            }
            for (String str : turn.getSteers()) {
                if (!AttachmentLines.INSTANCE.parse(str).getFiles().isEmpty()) {
                    booleanRef.element = true;
                }
                if (UserScreenMessage.INSTANCE.has(str)) {
                    booleanRef2.element = true;
                }
            }
        }
        Context context = this.$context;
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        Iterator it = list2.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Turn turn2 = (Turn) ((Pair) next).component1();
            String strM7636userSC3HOcA = ExportIds.INSTANCE.m7636userSC3HOcA(i2);
            String string = context.getString(R.string.export_label_user);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            listCreateListBuilder.add(new ExportCandidate(strM7636userSC3HOcA, string, ExportConversationDialogKt.preview(turn2.getUserText()), defaultConstructorMarker));
            int i4 = 0;
            for (Iterator it2 = turn2.getSteers().iterator(); it2.hasNext(); it2 = it2) {
                Object next2 = it2.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Iterator it3 = it;
                String strM7635steera54qQ4c = ExportIds.INSTANCE.m7635steera54qQ4c(i2, i4);
                String string2 = context.getString(R.string.export_label_steer);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                listCreateListBuilder.add(new ExportCandidate(strM7635steera54qQ4c, string2, ExportConversationDialogKt.preview((String) next2), null));
                defaultConstructorMarker = null;
                i4 = i5;
                it = it3;
            }
            DefaultConstructorMarker defaultConstructorMarker2 = defaultConstructorMarker;
            Iterator it4 = it;
            String strM7633answerSC3HOcA = ExportIds.INSTANCE.m7633answerSC3HOcA(i2);
            String string3 = context.getString(R.string.export_label_mika);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            listCreateListBuilder.add(new ExportCandidate(strM7633answerSC3HOcA, string3, ExportConversationDialogKt.preview(turn2.getOutcome()), defaultConstructorMarker2));
            defaultConstructorMarker = defaultConstructorMarker2;
            i2 = i3;
            it = it4;
        }
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        this.$exportPreview$delegate.setValue(new ExportPreview(new ConversationExportSource(this.$context, this.$conversationId, list), listBuild, booleanRef.element, booleanRef2.element));
        MutableState<Set<ExportBlockId>> mutableState = this.$selected$delegate;
        List list3 = listBuild;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator it5 = list3.iterator();
        while (it5.hasNext()) {
            arrayList.add(ExportBlockId.m7625boximpl(((ExportCandidate) it5.next()).m7960getIdEqi0ijg()));
        }
        ExportConversationDialogKt.ExportConversationDialog$lambda$9(mutableState, CollectionsKt.toSet(arrayList));
        return Unit.INSTANCE;
    }
}
