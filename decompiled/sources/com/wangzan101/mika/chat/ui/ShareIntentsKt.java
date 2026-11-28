package com.wangzan101.mika.chat.ui;

import android.app.Activity;
import android.app.ComponentCaller;
import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.os.Process;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ShareIntents.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001ad\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0007\u001a\u00020\u00012\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00060\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00060\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00012\b\b\u0002\u0010\u0011\u001a\u00020\u000fH\u0000\u001a\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a*\u0010\u0014\u001a\u00020\u0001*\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00170\u0018H\u0000¨\u0006\u0019"}, d2 = {"isShareIntent", "", "intent", "Landroid/content/Intent;", "parseShareInput", "Lcom/wangzan101/mika/chat/ui/ParsedShare;", "U", "multiple", "type", "", "text", "streamUris", "", "clipUris", "clipItemCount", "", "malformedStream", "maxAttachments", "readShare", "Lcom/wangzan101/mika/chat/ui/ShareContent;", "shareCanRead", "Landroid/app/Activity;", "uri", "Landroid/net/Uri;", "", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ShareIntentsKt {
    public static final boolean isShareIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return Intrinsics.areEqual(intent.getAction(), "android.intent.action.SEND") || Intrinsics.areEqual(intent.getAction(), "android.intent.action.SEND_MULTIPLE");
    }

    public static /* synthetic */ ParsedShare parseShareInput$default(boolean z, String str, String str2, List list, List list2, int i, boolean z2, int i2, int i3, Object obj) {
        return parseShareInput(z, str, str2, list, list2, i, z2, (i3 & 128) != 0 ? 9 : i2);
    }

    public static final <U> ParsedShare<U> parseShareInput(boolean z, String str, String text, List<? extends U> streamUris, List<? extends U> clipUris, int i, boolean z2, int i2) {
        String strSubstringBefore$default;
        String string;
        List<? extends U> list = streamUris;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(streamUris, "streamUris");
        Intrinsics.checkNotNullParameter(clipUris, "clipUris");
        String str2 = null;
        if (str != null && (strSubstringBefore$default = StringsKt.substringBefore$default(str, ';', (String) null, 2, (Object) null)) != null && (string = StringsKt.trim((CharSequence) strSubstringBefore$default).toString()) != null) {
            String lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            str2 = lowerCase;
        }
        if (text.length() > 100000) {
            return ParsedShare.Rejected.INSTANCE;
        }
        if (z2) {
            return ParsedShare.Rejected.INSTANCE;
        }
        if (z) {
            List<? extends U> list2 = list;
            if (!list2.isEmpty() && !clipUris.isEmpty() && !Intrinsics.areEqual(CollectionsKt.toSet(list), CollectionsKt.toSet(clipUris))) {
                return ParsedShare.Rejected.INSTANCE;
            }
            if (list2.isEmpty()) {
                list = clipUris;
            }
            List listDistinct = CollectionsKt.distinct(list);
            if (listDistinct.isEmpty()) {
                return (!Intrinsics.areEqual(str2, "text/plain") || StringsKt.isBlank(text)) ? ParsedShare.Rejected.INSTANCE : new ParsedShare.Text(text);
            }
            List listTake = CollectionsKt.take(listDistinct, i2);
            return new ParsedShare.Files(text, listTake, str2, CollectionsKt.toSet(clipUris), RangesKt.coerceAtLeast(listDistinct.size() - listTake.size(), 0));
        }
        if (i > 1) {
            return ParsedShare.Rejected.INSTANCE;
        }
        Object objSingleOrNull = CollectionsKt.singleOrNull((List<? extends Object>) streamUris);
        Object objSingleOrNull2 = CollectionsKt.singleOrNull((List<? extends Object>) clipUris);
        if (objSingleOrNull != null && objSingleOrNull2 != null && !Intrinsics.areEqual(objSingleOrNull, objSingleOrNull2)) {
            return ParsedShare.Rejected.INSTANCE;
        }
        if (objSingleOrNull == null) {
            objSingleOrNull = objSingleOrNull2;
        }
        if (objSingleOrNull == null) {
            return (!Intrinsics.areEqual(str2, "text/plain") || StringsKt.isBlank(text)) ? ParsedShare.Rejected.INSTANCE : new ParsedShare.Text(text);
        }
        return new ParsedShare.Files(text, CollectionsKt.listOf(objSingleOrNull), str2, SetsKt.setOfNotNull(objSingleOrNull2), 0, 16, null);
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:115:0x01c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x01c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:121:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:124:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:126:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:128:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:129:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:131:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:133:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:135:0x0200  */
    /* JADX WARN: Code duplicated, block: B:136:0x0205  */
    /* JADX WARN: Code duplicated, block: B:144:0x0227  */
    /* JADX WARN: Code duplicated, block: B:154:0x0246  */
    /* JADX WARN: Code duplicated, block: B:157:0x0250  */
    /* JADX WARN: Code duplicated, block: B:168:0x027a  */
    /* JADX WARN: Code duplicated, block: B:171:0x027f  */
    /* JADX WARN: Code duplicated, block: B:173:0x0288  */
    /* JADX WARN: Code duplicated, block: B:178:0x0299  */
    /* JADX WARN: Code duplicated, block: B:181:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:183:0x02ad A[EDGE_INSN: B:183:0x02ad->B:184:0x02ae BREAK  A[LOOP:2: B:179:0x029d->B:220:?]] */
    /* JADX WARN: Code duplicated, block: B:185:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:188:0x02c9 A[LOOP:1: B:186:0x02c3->B:188:0x02c9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:18:0x003b  */
    /* JADX WARN: Code duplicated, block: B:191:0x02de  */
    /* JADX WARN: Code duplicated, block: B:192:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:195:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:196:0x0301  */
    /* JADX WARN: Code duplicated, block: B:198:0x0305  */
    /* JADX WARN: Code duplicated, block: B:199:0x0314  */
    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    /* JADX WARN: Code duplicated, block: B:201:0x0318  */
    /* JADX WARN: Code duplicated, block: B:203:0x0338  */
    /* JADX WARN: Code duplicated, block: B:206:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x00ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x0209 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x025e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0259 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x02ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    /* JADX WARN: Code duplicated, block: B:220:? A[LOOP:2: B:179:0x029d->B:220:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x004a  */
    /* JADX WARN: Code duplicated, block: B:232:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x005b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Code duplicated, block: B:31:0x007f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0084  */
    /* JADX WARN: Code duplicated, block: B:36:0x0087  */
    /* JADX WARN: Code duplicated, block: B:37:0x008c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0095  */
    /* JADX WARN: Code duplicated, block: B:42:0x009a  */
    /* JADX WARN: Code duplicated, block: B:44:0x009d  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a8 A[PHI: r0
  0x00a8: PHI (r0v35 java.lang.String) = (r0v28 java.lang.String), (r0v81 java.lang.String) binds: [B:115:0x01c2, B:46:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:74:0x010b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0123  */
    /* JADX WARN: Code duplicated, block: B:87:0x0136  */
    /* JADX WARN: Code duplicated, block: B:89:0x0139  */
    /* JADX WARN: Code duplicated, block: B:90:0x0151  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v6 */
    public static final ShareContent readShare(Intent intent) {
        boolean z;
        ClipData clipData;
        int itemCount;
        ArrayList arrayList;
        Iterator<Integer> it;
        List listEmptyList;
        Uri uri;
        Object objM9749constructorimpl;
        CharSequence charSequence;
        String string;
        Object objM9749constructorimpl2;
        ArrayList<CharSequence> arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        String strJoinToString$default;
        String string2;
        String strJoinToString$default2;
        String string3;
        Object objM9749constructorimpl3;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        Iterator it2;
        Object obj;
        List listEmptyList2;
        Object objM9749constructorimpl4;
        ArrayList arrayList8;
        ArrayList arrayList9;
        Iterator it3;
        ?? r10;
        boolean z2;
        Parcelable parcelableExtra;
        List listListOf;
        ParsedShare shareInput$default;
        ClipData.Item itemAt;
        CharSequence charSequenceExtra;
        Intrinsics.checkNotNullParameter(intent, "intent");
        String action = intent.getAction();
        ArrayList arrayList10 = null;
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -1173264947) {
                if (iHashCode == -58484670 && action.equals("android.intent.action.SEND_MULTIPLE")) {
                    z = true;
                    clipData = intent.getClipData();
                    if (clipData != null) {
                        itemCount = clipData.getItemCount();
                    } else {
                        itemCount = 0;
                    }
                    if (clipData == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        IntRange intRangeUntil = RangesKt.until(0, itemCount);
                        arrayList = new ArrayList();
                        it = intRangeUntil.iterator();
                        while (it.hasNext()) {
                            uri = clipData.getItemAt(((IntIterator) it).nextInt()).getUri();
                            if (uri != null) {
                                arrayList.add(uri);
                            }
                        }
                        listEmptyList = arrayList;
                    }
                    if (!z) {
                        if (clipData == null) {
                            itemAt = null;
                        } else {
                            if (itemCount != 1) {
                                clipData = null;
                            }
                            if (clipData != null) {
                                itemAt = clipData.getItemAt(0);
                            } else {
                                itemAt = null;
                            }
                        }
                        charSequenceExtra = intent.getCharSequenceExtra("android.intent.extra.TEXT");
                        if (charSequenceExtra == null) {
                            if (itemAt != null) {
                                charSequenceExtra = itemAt.getText();
                            } else {
                                charSequenceExtra = null;
                            }
                        }
                        if (charSequenceExtra != null) {
                            strJoinToString$default = charSequenceExtra.toString();
                        } else {
                            strJoinToString$default = null;
                        }
                        if (strJoinToString$default == null) {
                            string = "";
                        } else {
                            string = strJoinToString$default;
                        }
                    } else {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            objM9749constructorimpl = Result.m9749constructorimpl(intent.getCharSequenceExtra("android.intent.extra.TEXT"));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                            objM9749constructorimpl = null;
                        }
                        charSequence = (CharSequence) objM9749constructorimpl;
                        if (charSequence != null) {
                            string = charSequence.toString();
                        } else {
                            string = null;
                        }
                        if (string == null) {
                            try {
                                Result.Companion companion3 = Result.INSTANCE;
                                objM9749constructorimpl2 = Result.m9749constructorimpl(intent.getCharSequenceArrayListExtra("android.intent.extra.TEXT"));
                            } catch (Throwable th2) {
                                Result.Companion companion4 = Result.INSTANCE;
                                objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
                            }
                            if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                                objM9749constructorimpl2 = null;
                            }
                            arrayList2 = (ArrayList) objM9749constructorimpl2;
                            if (arrayList2 != null) {
                                arrayList3 = new ArrayList();
                                for (CharSequence charSequence2 : arrayList2) {
                                    if (charSequence2 != null || (string2 = charSequence2.toString()) == null || StringsKt.isBlank(string2)) {
                                        string2 = null;
                                    }
                                    if (string2 != null) {
                                        arrayList3.add(string2);
                                    }
                                }
                                arrayList4 = arrayList3;
                                if (arrayList4.isEmpty()) {
                                    arrayList4 = null;
                                }
                                if (arrayList4 != null) {
                                    strJoinToString$default = CollectionsKt.joinToString$default(arrayList4, StringUtils.LF, null, null, 0, null, null, 62, null);
                                } else {
                                    strJoinToString$default = null;
                                }
                            } else {
                                strJoinToString$default = null;
                            }
                        } else {
                            strJoinToString$default = null;
                        }
                        if (string == null || strJoinToString$default != null || clipData == null) {
                            strJoinToString$default2 = null;
                        } else {
                            IntRange intRangeUntil2 = RangesKt.until(0, itemCount);
                            ArrayList arrayList11 = new ArrayList();
                            Iterator<Integer> it4 = intRangeUntil2.iterator();
                            while (it4.hasNext()) {
                                CharSequence text = clipData.getItemAt(((IntIterator) it4).nextInt()).getText();
                                if (text == null || (string3 = text.toString()) == null || StringsKt.isBlank(string3)) {
                                    string3 = null;
                                }
                                if (string3 != null) {
                                    arrayList11.add(string3);
                                }
                            }
                            ArrayList arrayList12 = arrayList11;
                            if (arrayList12.isEmpty()) {
                                arrayList12 = null;
                            }
                            if (arrayList12 != null) {
                                strJoinToString$default2 = CollectionsKt.joinToString$default(arrayList12, StringUtils.LF, null, null, 0, null, null, 62, null);
                            } else {
                                strJoinToString$default2 = null;
                            }
                        }
                        if (string == null) {
                            if (strJoinToString$default == null) {
                                string = strJoinToString$default;
                            } else if (strJoinToString$default2 == null) {
                                string = "";
                            } else {
                                string = strJoinToString$default2;
                            }
                        }
                    }
                    if (!intent.hasExtra("android.intent.extra.STREAM")) {
                        listListOf = CollectionsKt.emptyList();
                    } else {
                        if (!z) {
                            if (Build.VERSION.SDK_INT >= 33) {
                                arrayList10 = (Uri) intent.getParcelableExtra("android.intent.extra.STREAM", Uri.class);
                            } else {
                                parcelableExtra = intent.getParcelableExtra("android.intent.extra.STREAM");
                                if (parcelableExtra instanceof Uri) {
                                    arrayList10 = (Uri) parcelableExtra;
                                }
                            }
                            if (arrayList10 == null) {
                                listEmptyList2 = CollectionsKt.emptyList();
                            } else {
                                listListOf = CollectionsKt.listOf(arrayList10);
                            }
                        } else {
                            if (Build.VERSION.SDK_INT >= 33) {
                                try {
                                    Result.Companion companion5 = Result.INSTANCE;
                                    objM9749constructorimpl4 = Result.m9749constructorimpl(intent.getParcelableArrayListExtra("android.intent.extra.STREAM", Uri.class));
                                } catch (Throwable th3) {
                                    Result.Companion companion6 = Result.INSTANCE;
                                    objM9749constructorimpl4 = Result.m9749constructorimpl(ResultKt.createFailure(th3));
                                }
                                if (Result.m9755isFailureimpl(objM9749constructorimpl4)) {
                                    objM9749constructorimpl4 = null;
                                }
                                arrayList8 = (ArrayList) objM9749constructorimpl4;
                                if (arrayList8 != null && !arrayList8.isEmpty()) {
                                    arrayList9 = arrayList8;
                                    if (!(arrayList9 instanceof Collection) && arrayList9.isEmpty()) {
                                        arrayList10 = arrayList8;
                                        break;
                                    }
                                    it3 = arrayList9.iterator();
                                    do {
                                        if (!it3.hasNext()) {
                                            arrayList10 = arrayList8;
                                            break;
                                        }
                                    } while (((Uri) it3.next()) != null);
                                }
                                arrayList10 = (List) arrayList10;
                            } else {
                                try {
                                    Result.Companion companion7 = Result.INSTANCE;
                                    objM9749constructorimpl3 = Result.m9749constructorimpl(intent.getParcelableArrayListExtra("android.intent.extra.STREAM"));
                                } catch (Throwable th4) {
                                    Result.Companion companion8 = Result.INSTANCE;
                                    objM9749constructorimpl3 = Result.m9749constructorimpl(ResultKt.createFailure(th4));
                                }
                                if (Result.m9755isFailureimpl(objM9749constructorimpl3)) {
                                    objM9749constructorimpl3 = null;
                                }
                                arrayList5 = (ArrayList) objM9749constructorimpl3;
                                if (arrayList5 != null) {
                                    if (!arrayList5.isEmpty()) {
                                        arrayList5 = null;
                                        break;
                                    }
                                    arrayList7 = arrayList5;
                                    if ((arrayList7 instanceof Collection) || !arrayList7.isEmpty()) {
                                        it2 = arrayList7.iterator();
                                        while (it2.hasNext()) {
                                            if (!(((Parcelable) it2.next()) instanceof Uri)) {
                                                arrayList5 = null;
                                                break;
                                            }
                                        }
                                    }
                                    if (arrayList5 != null) {
                                        ArrayList<Parcelable> arrayList13 = arrayList5;
                                        arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList13, 10));
                                        for (Parcelable parcelable : arrayList13) {
                                            Intrinsics.checkNotNull(parcelable, "null cannot be cast to non-null type android.net.Uri");
                                            arrayList6.add((Uri) parcelable);
                                        }
                                        arrayList10 = arrayList6;
                                    }
                                }
                            }
                            if (arrayList10 == null) {
                                listEmptyList2 = CollectionsKt.emptyList();
                            } else {
                                obj = arrayList10;
                                z2 = false;
                                r10 = obj;
                                shareInput$default = parseShareInput$default(z, intent.getType(), string, r10, listEmptyList, itemCount, z2, 0, 128, null);
                                if (Intrinsics.areEqual(shareInput$default, ParsedShare.Rejected.INSTANCE)) {
                                    return ShareContent.Rejected.INSTANCE;
                                }
                                if (shareInput$default instanceof ParsedShare.Text) {
                                    return new ShareContent.Text(((ParsedShare.Text) shareInput$default).getText());
                                }
                                if (shareInput$default instanceof ParsedShare.Files) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                ParsedShare.Files files = (ParsedShare.Files) shareInput$default;
                                return new ShareContent.Files(files.getText(), files.getUris(), files.getType(), files.getClipUris(), files.getOverLimit());
                            }
                        }
                        r10 = listEmptyList2;
                        z2 = true;
                        shareInput$default = parseShareInput$default(z, intent.getType(), string, r10, listEmptyList, itemCount, z2, 0, 128, null);
                        if (Intrinsics.areEqual(shareInput$default, ParsedShare.Rejected.INSTANCE)) {
                            return ShareContent.Rejected.INSTANCE;
                        }
                        if (shareInput$default instanceof ParsedShare.Text) {
                            return new ShareContent.Text(((ParsedShare.Text) shareInput$default).getText());
                        }
                        if (shareInput$default instanceof ParsedShare.Files) {
                            throw new NoWhenBranchMatchedException();
                        }
                        ParsedShare.Files files2 = (ParsedShare.Files) shareInput$default;
                        return new ShareContent.Files(files2.getText(), files2.getUris(), files2.getType(), files2.getClipUris(), files2.getOverLimit());
                    }
                    obj = listListOf;
                    z2 = false;
                    r10 = obj;
                    shareInput$default = parseShareInput$default(z, intent.getType(), string, r10, listEmptyList, itemCount, z2, 0, 128, null);
                    if (Intrinsics.areEqual(shareInput$default, ParsedShare.Rejected.INSTANCE)) {
                        return ShareContent.Rejected.INSTANCE;
                    }
                    if (shareInput$default instanceof ParsedShare.Text) {
                        return new ShareContent.Text(((ParsedShare.Text) shareInput$default).getText());
                    }
                    if (shareInput$default instanceof ParsedShare.Files) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ParsedShare.Files files3 = (ParsedShare.Files) shareInput$default;
                    return new ShareContent.Files(files3.getText(), files3.getUris(), files3.getType(), files3.getClipUris(), files3.getOverLimit());
                }
            } else if (action.equals("android.intent.action.SEND")) {
                z = false;
                clipData = intent.getClipData();
                if (clipData != null) {
                    itemCount = clipData.getItemCount();
                } else {
                    itemCount = 0;
                }
                if (clipData == null) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    IntRange intRangeUntil3 = RangesKt.until(0, itemCount);
                    arrayList = new ArrayList();
                    it = intRangeUntil3.iterator();
                    while (it.hasNext()) {
                        uri = clipData.getItemAt(((IntIterator) it).nextInt()).getUri();
                        if (uri != null) {
                            arrayList.add(uri);
                        }
                    }
                    listEmptyList = arrayList;
                }
                if (!z) {
                    if (clipData == null) {
                        itemAt = null;
                    } else {
                        if (itemCount != 1) {
                            clipData = null;
                        }
                        if (clipData != null) {
                            itemAt = clipData.getItemAt(0);
                        } else {
                            itemAt = null;
                        }
                    }
                    charSequenceExtra = intent.getCharSequenceExtra("android.intent.extra.TEXT");
                    if (charSequenceExtra == null) {
                        if (itemAt != null) {
                            charSequenceExtra = itemAt.getText();
                        } else {
                            charSequenceExtra = null;
                        }
                    }
                    if (charSequenceExtra != null) {
                        strJoinToString$default = charSequenceExtra.toString();
                    } else {
                        strJoinToString$default = null;
                    }
                    if (strJoinToString$default == null) {
                        string = "";
                    } else {
                        string = strJoinToString$default;
                    }
                } else {
                    Result.Companion companion9 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(intent.getCharSequenceExtra("android.intent.extra.TEXT"));
                    if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                        objM9749constructorimpl = null;
                    }
                    charSequence = (CharSequence) objM9749constructorimpl;
                    if (charSequence != null) {
                        string = charSequence.toString();
                    } else {
                        string = null;
                    }
                    if (string == null) {
                        Result.Companion companion10 = Result.INSTANCE;
                        objM9749constructorimpl2 = Result.m9749constructorimpl(intent.getCharSequenceArrayListExtra("android.intent.extra.TEXT"));
                        if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                            objM9749constructorimpl2 = null;
                        }
                        arrayList2 = (ArrayList) objM9749constructorimpl2;
                        if (arrayList2 != null) {
                            arrayList3 = new ArrayList();
                            while (r0.hasNext()) {
                                if (charSequence2 != null) {
                                    string2 = null;
                                } else {
                                    string2 = null;
                                }
                                if (string2 != null) {
                                    arrayList3.add(string2);
                                }
                            }
                            arrayList4 = arrayList3;
                            if (arrayList4.isEmpty()) {
                                arrayList4 = null;
                            }
                            if (arrayList4 != null) {
                                strJoinToString$default = CollectionsKt.joinToString$default(arrayList4, StringUtils.LF, null, null, 0, null, null, 62, null);
                            } else {
                                strJoinToString$default = null;
                            }
                        } else {
                            strJoinToString$default = null;
                        }
                    } else {
                        strJoinToString$default = null;
                    }
                    if (string == null) {
                        strJoinToString$default2 = null;
                    } else {
                        strJoinToString$default2 = null;
                    }
                    if (string == null) {
                        if (strJoinToString$default == null) {
                            string = strJoinToString$default;
                        } else if (strJoinToString$default2 == null) {
                            string = "";
                        } else {
                            string = strJoinToString$default2;
                        }
                    }
                }
                if (!intent.hasExtra("android.intent.extra.STREAM")) {
                    listListOf = CollectionsKt.emptyList();
                } else {
                    if (!z) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            arrayList10 = (Uri) intent.getParcelableExtra("android.intent.extra.STREAM", Uri.class);
                        } else {
                            parcelableExtra = intent.getParcelableExtra("android.intent.extra.STREAM");
                            if (parcelableExtra instanceof Uri) {
                                arrayList10 = (Uri) parcelableExtra;
                            }
                        }
                        if (arrayList10 == null) {
                            listEmptyList2 = CollectionsKt.emptyList();
                        } else {
                            listListOf = CollectionsKt.listOf(arrayList10);
                        }
                    } else {
                        if (Build.VERSION.SDK_INT >= 33) {
                            Result.Companion companion11 = Result.INSTANCE;
                            objM9749constructorimpl4 = Result.m9749constructorimpl(intent.getParcelableArrayListExtra("android.intent.extra.STREAM", Uri.class));
                            if (Result.m9755isFailureimpl(objM9749constructorimpl4)) {
                                objM9749constructorimpl4 = null;
                            }
                            arrayList8 = (ArrayList) objM9749constructorimpl4;
                            if (arrayList8 != null) {
                                arrayList9 = arrayList8;
                                if (!(arrayList9 instanceof Collection)) {
                                    it3 = arrayList9.iterator();
                                    do {
                                        if (!it3.hasNext()) {
                                            arrayList10 = arrayList8;
                                            break;
                                        }
                                    } while (((Uri) it3.next()) != null);
                                } else {
                                    it3 = arrayList9.iterator();
                                    do {
                                        if (!it3.hasNext()) {
                                            arrayList10 = arrayList8;
                                            break;
                                        }
                                    } while (((Uri) it3.next()) != null);
                                }
                            }
                            arrayList10 = (List) arrayList10;
                        } else {
                            Result.Companion companion12 = Result.INSTANCE;
                            objM9749constructorimpl3 = Result.m9749constructorimpl(intent.getParcelableArrayListExtra("android.intent.extra.STREAM"));
                            if (Result.m9755isFailureimpl(objM9749constructorimpl3)) {
                                objM9749constructorimpl3 = null;
                            }
                            arrayList5 = (ArrayList) objM9749constructorimpl3;
                            if (arrayList5 != null) {
                                if (!arrayList5.isEmpty()) {
                                    arrayList5 = null;
                                    break;
                                }
                                arrayList7 = arrayList5;
                                if (arrayList7 instanceof Collection) {
                                    it2 = arrayList7.iterator();
                                    while (it2.hasNext()) {
                                        if (!(((Parcelable) it2.next()) instanceof Uri)) {
                                            arrayList5 = null;
                                            break;
                                        }
                                    }
                                } else {
                                    it2 = arrayList7.iterator();
                                    while (it2.hasNext()) {
                                        if (!(((Parcelable) it2.next()) instanceof Uri)) {
                                            arrayList5 = null;
                                            break;
                                        }
                                    }
                                }
                                if (arrayList5 != null) {
                                    ArrayList<Parcelable> arrayList14 = arrayList5;
                                    arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList14, 10));
                                    while (r0.hasNext()) {
                                        Intrinsics.checkNotNull(parcelable, "null cannot be cast to non-null type android.net.Uri");
                                        arrayList6.add((Uri) parcelable);
                                    }
                                    arrayList10 = arrayList6;
                                }
                            }
                        }
                        if (arrayList10 == null) {
                            listEmptyList2 = CollectionsKt.emptyList();
                        } else {
                            obj = arrayList10;
                            z2 = false;
                            r10 = obj;
                            shareInput$default = parseShareInput$default(z, intent.getType(), string, r10, listEmptyList, itemCount, z2, 0, 128, null);
                            if (Intrinsics.areEqual(shareInput$default, ParsedShare.Rejected.INSTANCE)) {
                                return ShareContent.Rejected.INSTANCE;
                            }
                            if (shareInput$default instanceof ParsedShare.Text) {
                                return new ShareContent.Text(((ParsedShare.Text) shareInput$default).getText());
                            }
                            if (shareInput$default instanceof ParsedShare.Files) {
                                throw new NoWhenBranchMatchedException();
                            }
                            ParsedShare.Files files4 = (ParsedShare.Files) shareInput$default;
                            return new ShareContent.Files(files4.getText(), files4.getUris(), files4.getType(), files4.getClipUris(), files4.getOverLimit());
                        }
                    }
                    r10 = listEmptyList2;
                    z2 = true;
                    shareInput$default = parseShareInput$default(z, intent.getType(), string, r10, listEmptyList, itemCount, z2, 0, 128, null);
                    if (Intrinsics.areEqual(shareInput$default, ParsedShare.Rejected.INSTANCE)) {
                        return ShareContent.Rejected.INSTANCE;
                    }
                    if (shareInput$default instanceof ParsedShare.Text) {
                        return new ShareContent.Text(((ParsedShare.Text) shareInput$default).getText());
                    }
                    if (shareInput$default instanceof ParsedShare.Files) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ParsedShare.Files files5 = (ParsedShare.Files) shareInput$default;
                    return new ShareContent.Files(files5.getText(), files5.getUris(), files5.getType(), files5.getClipUris(), files5.getOverLimit());
                }
                obj = listListOf;
                z2 = false;
                r10 = obj;
                shareInput$default = parseShareInput$default(z, intent.getType(), string, r10, listEmptyList, itemCount, z2, 0, 128, null);
                if (Intrinsics.areEqual(shareInput$default, ParsedShare.Rejected.INSTANCE)) {
                    return ShareContent.Rejected.INSTANCE;
                }
                if (shareInput$default instanceof ParsedShare.Text) {
                    return new ShareContent.Text(((ParsedShare.Text) shareInput$default).getText());
                }
                if (shareInput$default instanceof ParsedShare.Files) {
                    throw new NoWhenBranchMatchedException();
                }
                ParsedShare.Files files6 = (ParsedShare.Files) shareInput$default;
                return new ShareContent.Files(files6.getText(), files6.getUris(), files6.getType(), files6.getClipUris(), files6.getOverLimit());
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    public static final boolean shareCanRead(Activity activity, Intent intent, Uri uri, Set<? extends Uri> clipUris) {
        Object objM9749constructorimpl;
        ComponentCaller caller;
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(clipUris, "clipUris");
        if (!Intrinsics.areEqual(uri.getScheme(), "content")) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            boolean z = true;
            if (Build.VERSION.SDK_INT < 35 || (caller = activity.getCaller()) == null) {
                if ((intent.getFlags() & 1) == 0 || ((!clipUris.contains(uri) && !Intrinsics.areEqual(intent.getData(), uri)) || activity.checkUriPermission(uri, Process.myPid(), Process.myUid(), 1) != 0)) {
                    z = false;
                }
            } else if (caller.checkContentUriPermission(uri, 1) != 0) {
                z = false;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }
}
