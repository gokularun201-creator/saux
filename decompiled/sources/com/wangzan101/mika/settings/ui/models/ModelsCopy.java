package com.wangzan101.mika.settings.ui.models;

import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.core.os.EnvironmentCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.model.GroupStrategy;
import com.wangzan101.mika.core.model.ListedModel;
import com.wangzan101.mika.core.model.ModelGroup;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.core.model.chatgpt.SignInFailure;
import com.wangzan101.mika.core.model.oauth.AccountSignInException;
import com.wangzan101.mika.core.model.oauth.AccountSignInFailure;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.ModelOption;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.RoleChoice;
import com.wangzan101.mika.settings.RoleChoices;
import com.wangzan101.mika.settings.VoiceChoice;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.voice.SpeechChoice;
import com.wangzan101.mika.voice.SpeechOptions;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ModelsCopy.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000©\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0003\b\u0089\u0001\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002º\u0002B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u008d\u0001\u001a\u00020\u00052\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001J\u0010\u0010\u0090\u0001\u001a\u00020\u00052\u0007\u0010\u0091\u0001\u001a\u00020\u0005J\u0010\u0010\u0092\u0001\u001a\u00020\u00052\u0007\u0010\u0091\u0001\u001a\u00020\u0005J\u0011\u0010\u0093\u0001\u001a\u00020\u00052\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001J\u001a\u0010\u0094\u0001\u001a\u00020\u00052\b\u0010\u0095\u0001\u001a\u00030\u0096\u00012\u0007\u0010\u0097\u0001\u001a\u00020\u0005J\u0011\u0010\u0098\u0001\u001a\u00020\u00052\b\u0010\u0099\u0001\u001a\u00030\u009a\u0001J\u0011\u0010\u009b\u0001\u001a\u00020\u00052\b\u0010\u0099\u0001\u001a\u00030\u009a\u0001J\u001b\u0010\u009c\u0001\u001a\u00020\u00052\b\u0010\u009d\u0001\u001a\u00030\u009e\u00012\b\u0010\u009f\u0001\u001a\u00030 \u0001J\u0017\u0010¡\u0001\u001a\u00020\u00052\u000e\u0010¢\u0001\u001a\t\u0012\u0004\u0012\u00020\u00050£\u0001J\u001e\u0010Ì\u0001\u001a\u00020\u00052\b\u0010Í\u0001\u001a\u00030Î\u00012\u000b\b\u0002\u0010Ï\u0001\u001a\u0004\u0018\u00010\u0005J\u0011\u0010Ú\u0001\u001a\u00020\u00052\b\u0010Û\u0001\u001a\u00030Ü\u0001J\u0011\u0010î\u0001\u001a\u00020\u00052\b\u0010ï\u0001\u001a\u00030\u008f\u0001J\u0011\u0010ð\u0001\u001a\u00020\u00052\b\u0010ñ\u0001\u001a\u00030ò\u0001J\u0011\u0010ó\u0001\u001a\u00020\u00052\b\u0010ñ\u0001\u001a\u00030ò\u0001J\u0011\u0010ô\u0001\u001a\u00020\u00052\b\u0010ñ\u0001\u001a\u00030ò\u0001J\u0013\u0010õ\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010ñ\u0001\u001a\u00030ò\u0001J\u0013\u0010ö\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010ñ\u0001\u001a\u00030ò\u0001J\u0011\u0010÷\u0001\u001a\u00020\u00052\b\u0010ñ\u0001\u001a\u00030ò\u0001J\u0011\u0010ø\u0001\u001a\u00020\u00052\b\u0010ñ\u0001\u001a\u00030ò\u0001J\u0011\u0010ù\u0001\u001a\u00020\u00052\b\u0010ñ\u0001\u001a\u00030ò\u0001J\u001b\u0010ú\u0001\u001a\u00020\u00052\b\u0010ñ\u0001\u001a\u00030ò\u00012\b\u0010û\u0001\u001a\u00030 \u0001J\u0011\u0010ü\u0001\u001a\u00020\u00052\b\u0010ý\u0001\u001a\u00030þ\u0001J\u0011\u0010ÿ\u0001\u001a\u00020\u00052\b\u0010\u0080\u0002\u001a\u00030\u0081\u0002J\u0011\u0010\u0082\u0002\u001a\u00020\u00052\b\u0010\u0080\u0002\u001a\u00030\u0081\u0002J\u0011\u0010\u0083\u0002\u001a\u00020\u00052\b\u0010\u0080\u0002\u001a\u00030\u0081\u0002J\u0011\u0010\u0084\u0002\u001a\u00020\u00052\b\u0010\u0080\u0002\u001a\u00030\u0081\u0002J\u0012\u0010\u008b\u0002\u001a\u00030\u008c\u00022\b\u0010\u008d\u0002\u001a\u00030\u008e\u0002J\u001b\u0010\u0093\u0002\u001a\u00020\u00052\b\u0010\u0080\u0002\u001a\u00030\u0081\u00022\b\u0010\u0094\u0002\u001a\u00030\u008f\u0001J\u0011\u0010\u0093\u0002\u001a\u00020\u00052\b\u0010\u0094\u0002\u001a\u00030\u008f\u0001J&\u0010\u0095\u0002\u001a\u00030\u008c\u00022\b\u0010\u008d\u0002\u001a\u00030\u008e\u00022\b\u0010\u0080\u0002\u001a\u00030\u0081\u00022\b\u0010\u0094\u0002\u001a\u00030\u008f\u0001J\u001c\u0010\u0095\u0002\u001a\u00030\u008c\u00022\b\u0010\u008d\u0002\u001a\u00030\u008e\u00022\b\u0010\u0094\u0002\u001a\u00030\u008f\u0001J%\u0010\u0098\u0002\u001a\u00030\u008c\u00022\u000f\u0010\u0099\u0002\u001a\n\u0012\u0005\u0012\u00030Ü\u00010£\u00012\n\u0010\u009a\u0002\u001a\u0005\u0018\u00010\u009b\u0002J\u0012\u0010 \u0002\u001a\u00030\u008c\u00022\b\u0010\u008d\u0002\u001a\u00030\u008e\u0002J\u0012\u0010¡\u0002\u001a\u00030\u0088\u00022\b\u0010\u0080\u0002\u001a\u00030\u0081\u0002J\u001c\u0010¢\u0002\u001a\u00030\u008c\u00022\b\u0010\u008d\u0002\u001a\u00030\u008e\u00022\b\u0010\u0080\u0002\u001a\u00030\u0081\u0002J\u0011\u0010£\u0002\u001a\u00020\u00052\b\u0010\u009a\u0002\u001a\u00030¤\u0002J\u001b\u0010¥\u0002\u001a\u00020\u00052\b\u0010\u0080\u0002\u001a\u00030\u0081\u00022\b\u0010\u009a\u0002\u001a\u00030¤\u0002J\u0018\u0010¦\u0002\u001a\u00020\u00052\u000f\u0010\u0095\u0001\u001a\n\u0012\u0005\u0012\u00030\u0081\u00020£\u0001J\u0010\u0010§\u0002\u001a\u00020\u00052\u0007\u0010\u0091\u0001\u001a\u00020\u0005J+\u0010¨\u0002\u001a\u00020\u00052\u000f\u0010\u0095\u0001\u001a\n\u0012\u0005\u0012\u00030\u0081\u00020£\u00012\u0011\b\u0002\u0010©\u0002\u001a\n\u0012\u0005\u0012\u00030ª\u00020£\u0001J\u001a\u0010«\u0002\u001a\u00020\u00052\u000f\u0010¬\u0002\u001a\n\u0012\u0005\u0012\u00030ª\u00020£\u0001H\u0002J\u0011\u0010\u00ad\u0002\u001a\u00020\u00052\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001J\u0011\u0010®\u0002\u001a\u00020\u00052\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001J\u0010\u0010¯\u0002\u001a\u00020\u00052\u0007\u0010\u0091\u0001\u001a\u00020\u0005J\u0011\u0010°\u0002\u001a\u00020\u00052\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001J\u0010\u0010±\u0002\u001a\u00020\u00052\u0007\u0010\u0091\u0001\u001a\u00020\u0005J\u0011\u0010²\u0002\u001a\u00020\u00052\b\u0010ñ\u0001\u001a\u00030³\u0002J\u0010\u0010´\u0002\u001a\u00020\u00052\u0007\u0010µ\u0002\u001a\u00020\u0005J\u0013\u0010¶\u0002\u001a\u0004\u0018\u00010\u00052\b\u0010Û\u0001\u001a\u00030Ü\u0001J.\u0010·\u0002\u001a\u00020\u00052\b\u0010Û\u0001\u001a\u00030Ü\u00012\n\u0010¸\u0002\u001a\u0005\u0018\u00010¹\u00022\u000f\u0010\u0095\u0001\u001a\n\u0012\u0005\u0012\u00030\u0081\u00020£\u0001R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0007R\u0011\u0010\u0018\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0007R\u0011\u0010\u001a\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0007R\u0011\u0010\u001c\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0007R\u0011\u0010\u001e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0007R\u0011\u0010 \u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b!\u0010\u0007R\u0011\u0010\"\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b#\u0010\u0007R\u0011\u0010$\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b%\u0010\u0007R\u0011\u0010&\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b'\u0010\u0007R\u0011\u0010(\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b)\u0010\u0007R\u0011\u0010*\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b+\u0010\u0007R\u0011\u0010,\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b-\u0010\u0007R\u0011\u0010.\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b/\u0010\u0007R\u0011\u00100\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b1\u0010\u0007R\u0011\u00102\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b3\u0010\u0007R\u0011\u00104\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b5\u0010\u0007R\u0011\u00106\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b7\u0010\u0007R\u0011\u00108\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b9\u0010\u0007R\u0011\u0010:\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b;\u0010\u0007R\u0011\u0010<\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b=\u0010\u0007R\u0011\u0010>\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b?\u0010\u0007R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010A\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bB\u0010\u0007R\u0011\u0010C\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bD\u0010\u0007R\u0011\u0010E\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bF\u0010\u0007R\u0011\u0010G\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bH\u0010\u0007R\u0011\u0010I\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bJ\u0010\u0007R\u0011\u0010K\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bL\u0010\u0007R\u0011\u0010M\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bN\u0010\u0007R\u0011\u0010O\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bP\u0010\u0007R\u0011\u0010Q\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bR\u0010\u0007R\u0011\u0010S\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bT\u0010\u0007R\u0011\u0010U\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bV\u0010\u0007R\u0011\u0010W\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bX\u0010\u0007R\u0011\u0010Y\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bZ\u0010\u0007R\u0011\u0010[\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\\\u0010\u0007R\u0011\u0010]\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b^\u0010\u0007R\u0011\u0010_\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b`\u0010\u0007R\u0011\u0010a\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bb\u0010\u0007R\u0011\u0010c\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bd\u0010\u0007R\u0011\u0010e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bf\u0010\u0007R\u0011\u0010g\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bh\u0010\u0007R\u0011\u0010i\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bj\u0010\u0007R\u0011\u0010k\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bl\u0010\u0007R\u0011\u0010m\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bn\u0010\u0007R\u0011\u0010o\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bp\u0010\u0007R\u0011\u0010q\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\br\u0010\u0007R\u0011\u0010s\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bt\u0010\u0007R\u0011\u0010u\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bv\u0010\u0007R\u0011\u0010w\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bx\u0010\u0007R\u0011\u0010y\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bz\u0010\u0007R\u0011\u0010{\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b|\u0010\u0007R\u0011\u0010}\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b~\u0010\u0007R\u0012\u0010\u007f\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010\u0007R\u0013\u0010\u0081\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010\u0007R\u0013\u0010\u0083\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010\u0007R\u0013\u0010\u0085\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b\u0086\u0001\u0010\u0007R\u0013\u0010\u0087\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b\u0088\u0001\u0010\u0007R\u0013\u0010\u0089\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b\u008a\u0001\u0010\u0007R\u0013\u0010\u008b\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b\u008c\u0001\u0010\u0007R\u0013\u0010¤\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010\u0007R\u0013\u0010¦\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b§\u0001\u0010\u0007R\u0013\u0010¨\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b©\u0001\u0010\u0007R\u0013\u0010ª\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b«\u0001\u0010\u0007R\u0013\u0010¬\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b\u00ad\u0001\u0010\u0007R\u0013\u0010®\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b¯\u0001\u0010\u0007R\u0013\u0010°\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b±\u0001\u0010\u0007R\u0013\u0010²\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b³\u0001\u0010\u0007R\u0013\u0010´\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bµ\u0001\u0010\u0007R\u0013\u0010¶\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b·\u0001\u0010\u0007R\u0013\u0010¸\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b¹\u0001\u0010\u0007R\u0013\u0010º\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b»\u0001\u0010\u0007R\u0013\u0010¼\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b½\u0001\u0010\u0007R\u0013\u0010¾\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b¿\u0001\u0010\u0007R\u0013\u0010À\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bÁ\u0001\u0010\u0007R\u0013\u0010Â\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bÃ\u0001\u0010\u0007R\u0013\u0010Ä\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bÅ\u0001\u0010\u0007R\u0013\u0010Æ\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bÇ\u0001\u0010\u0007R\u0013\u0010È\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bÉ\u0001\u0010\u0007R\u0013\u0010Ê\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bË\u0001\u0010\u0007R\u0013\u0010Ð\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bÑ\u0001\u0010\u0007R\u0013\u0010Ò\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bÓ\u0001\u0010\u0007R\u0013\u0010Ô\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bÕ\u0001\u0010\u0007R\u0013\u0010Ö\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b×\u0001\u0010\u0007R\u0013\u0010Ø\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bÙ\u0001\u0010\u0007R\u0013\u0010Ý\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bÞ\u0001\u0010\u0007R\u0013\u0010ß\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bà\u0001\u0010\u0007R\u0013\u0010á\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bâ\u0001\u0010\u0007R\u0013\u0010ã\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bä\u0001\u0010\u0007R\u0013\u0010å\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bæ\u0001\u0010\u0007R\u0013\u0010ç\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bè\u0001\u0010\u0007R\u0013\u0010é\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bê\u0001\u0010\u0007R\u0013\u0010ë\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\bì\u0001\u0010\u0007R\u000f\u0010í\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0013\u0010\u0085\u0002\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b\u0086\u0002\u0010\u0007R\u0015\u0010\u0087\u0002\u001a\u00030\u0088\u00028F¢\u0006\b\u001a\u0006\b\u0089\u0002\u0010\u008a\u0002R\u0015\u0010\u008f\u0002\u001a\u00030\u0088\u00028F¢\u0006\b\u001a\u0006\b\u0090\u0002\u0010\u008a\u0002R\u0013\u0010\u0091\u0002\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b\u0092\u0002\u0010\u0007R\u0015\u0010\u0096\u0002\u001a\u00030\u0088\u00028F¢\u0006\b\u001a\u0006\b\u0097\u0002\u0010\u008a\u0002R\u0013\u0010\u009c\u0002\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b\u009d\u0002\u0010\u0007R\u0015\u0010\u009e\u0002\u001a\u00030\u0088\u00028F¢\u0006\b\u001a\u0006\b\u009f\u0002\u0010\u008a\u0002¨\u0006»\u0002"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/ModelsCopy;", "", "<init>", "()V", "TITLE", "", "getTITLE", "()Ljava/lang/String;", "LEAD", "getLEAD", "ROLES", "getROLES", "PROVIDERS", "getPROVIDERS", "ADD_PROVIDER", "getADD_PROVIDER", "KEY_NOTE", "getKEY_NOTE", "UNSET", "getUNSET", "MAIN_ADD_FIRST", "getMAIN_ADD_FIRST", "MAIN_PICK", "getMAIN_PICK", "SAME_AS_MAIN", "getSAME_AS_MAIN", "MAIN_NOT_PICKED", "getMAIN_NOT_PICKED", "OFF", "getOFF", "OFF_NOTE", "getOFF_NOTE", "VISION_SAME_NOTE", "getVISION_SAME_NOTE", "LIGHT_SAME_NOTE", "getLIGHT_SAME_NOTE", "PICK_FROM", "getPICK_FROM", "FILTER_HINT", "getFILTER_HINT", "NO_MATCH", "getNO_MATCH", "MODEL_NAME", "getMODEL_NAME", "USE", "getUSE", "ROLE_EMPTY", "getROLE_EMPTY", "PICKER_NOTE", "getPICKER_NOTE", "LISTING", "getLISTING", "CONNECTION", "getCONNECTION", "STATUS", "getSTATUS", "CONNECTED", "getCONNECTED", "LIST_FAILED", "getLIST_FAILED", "KIND", "getKIND", "BASE_URL", "getBASE_URL", "API_KEY", "KEY_SAVED", "getKEY_SAVED", "KEY_NONE", "getKEY_NONE", "CHANGE", "getCHANGE", "CHANGE_KEY", "getCHANGE_KEY", "NEW_KEY_HINT", "getNEW_KEY_HINT", "SAVE", "getSAVE", "MODELS", "getMODELS", "MODELS_NOTE", "getMODELS_NOTE", "NO_LIST_NOTE", "getNO_LIST_NOTE", "UNTESTED_NOTE", "getUNTESTED_NOTE", "UNVERIFIED", "getUNVERIFIED", "RETEST", "getRETEST", "SEES_IMAGES", "getSEES_IMAGES", "GROUPS", "getGROUPS", "NEW_GROUP", "getNEW_GROUP", "GROUP_NAME", "getGROUP_NAME", "GROUP_NAME_HINT", "getGROUP_NAME_HINT", "GROUP_STRATEGY", "getGROUP_STRATEGY", "GROUP_STICKY", "getGROUP_STICKY", "GROUP_STICKY_NOTE", "getGROUP_STICKY_NOTE", "GROUP_MEMBERS", "getGROUP_MEMBERS", "GROUP_NO_MEMBERS", "getGROUP_NO_MEMBERS", "GROUP_UP", "getGROUP_UP", "GROUP_DOWN", "getGROUP_DOWN", "GROUP_REMOVE", "getGROUP_REMOVE", "GROUP_CONTEXT", "getGROUP_CONTEXT", "GROUP_ADD_MEMBER", "getGROUP_ADD_MEMBER", "GROUP_MAIN_NEEDS_TOOLS", "getGROUP_MAIN_NEEDS_TOOLS", "GROUP_VISION_NEEDS_EYES", "getGROUP_VISION_NEEDS_EYES", "GROUP_PRIVACY", "getGROUP_PRIVACY", "GROUP_SAVE_FAILED", "getGROUP_SAVE_FAILED", "GROUP_DELETE", "getGROUP_DELETE", "GROUP_DELETE_BODY", "getGROUP_DELETE_BODY", "CANCEL", "getCANCEL", "ADD", "getADD", "groupLead", "getGroupLead", "groupEmpty", "getGroupEmpty", "groupFooter", "getGroupFooter", "groupCount", "n", "", "groupDeleteTitle", "name", "editGroup", "groupPriority", "groupRoles", "roles", "Lcom/wangzan101/mika/settings/RoleChoices;", "groupId", "strategyTitle", "s", "Lcom/wangzan101/mika/core/model/GroupStrategy;", "strategyNote", "seesNote", "o", "Lcom/wangzan101/mika/settings/ModelOption;", "usedForVision", "", "unverifiedNote", "models", "", "NOT_LISTED", "getNOT_LISTED", "REFRESH", "getREFRESH", "IN_USE", "getIN_USE", "DELETE", "getDELETE", "DELETE_CONFIRM", "getDELETE_CONFIRM", "CHATGPT_TITLE", "getCHATGPT_TITLE", "CHATGPT_BODY", "getCHATGPT_BODY", "CHATGPT_CONTINUE", "getCHATGPT_CONTINUE", "CHATGPT_WAITING", "getCHATGPT_WAITING", "CHATGPT_WELCOME_TITLE", "getCHATGPT_WELCOME_TITLE", "CHATGPT_WELCOME_BODY", "getCHATGPT_WELCOME_BODY", "CHATGPT_GOT_IT", "getCHATGPT_GOT_IT", "CHATGPT_ACCOUNT", "getCHATGPT_ACCOUNT", "CHATGPT_SIGNED_IN", "getCHATGPT_SIGNED_IN", "CHATGPT_SIGNED_OUT", "getCHATGPT_SIGNED_OUT", "CHATGPT_SIGN_OUT", "getCHATGPT_SIGN_OUT", "CHATGPT_MANAGE_USAGE", "getCHATGPT_MANAGE_USAGE", "CHATGPT_PLAN_NOTE", "getCHATGPT_PLAN_NOTE", "CHATGPT_SIGNED_OUT_NOTE", "getCHATGPT_SIGNED_OUT_NOTE", "CHATGPT_REVOKE_UNCONFIRMED", "getCHATGPT_REVOKE_UNCONFIRMED", "chatGptFailure", HelperHandoff.KEY_REASON, "Lcom/wangzan101/mika/core/model/chatgpt/SignInFailure;", "code", "SIGN_IN_GROUP", "getSIGN_IN_GROUP", "KEY_GROUP", "getKEY_GROUP", "SIGN_IN_RUNNING", "getSIGN_IN_RUNNING", "SIGN_IN_USE_KEY", "getSIGN_IN_USE_KEY", "SIGN_IN_BUSY", "getSIGN_IN_BUSY", "providerName", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/settings/Provider;", "XAI_CODE_TITLE", "getXAI_CODE_TITLE", "XAI_CODE_BODY", "getXAI_CODE_BODY", "XAI_CODE_COPY_REOPEN", "getXAI_CODE_COPY_REOPEN", "XAI_CODE_WAITING", "getXAI_CODE_WAITING", "XAI_403_NOTE", "getXAI_403_NOTE", "SET_MAIN", "getSET_MAIN", "SET_MAIN_NOTE", "getSET_MAIN_NOTE", "SIGN_OUT_NOTE", "getSIGN_OUT_NOTE", "ACCOUNT_MANAGE_URL", "codeValid", "minutes", "signInRowLine", "kind", "Lcom/wangzan101/mika/settings/ui/models/SignInKind;", "signInTitle", "signInBody", "signInRisk", "signInInfo", "signInStart", "signInWaiting", "accountManage", "accountNote", "signedIn", "accountFailure", "e", "Lcom/wangzan101/mika/core/model/oauth/AccountSignInException;", "roleName", InterfacesKt.DESCRIBED_ROLE, "Lcom/wangzan101/mika/core/model/ModelRole;", "roleWhat", "roleLabel", "roleHint", "SPEECH_LABEL", "getSPEECH_LABEL", "SPEECH_ICON", "Landroidx/compose/ui/graphics/vector/ImageVector;", "getSPEECH_ICON", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "speechLine", "Lcom/wangzan101/mika/settings/ui/models/ModelsCopy$RoleLine;", "ui", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;", "FALLBACK_ICON", "getFALLBACK_ICON", "FALLBACK_CLEAR", "getFALLBACK_CLEAR", "fallbackLabel", "slot", "fallbackLine", "VOICE_ICON", "getVOICE_ICON", "voiceLine", "providers", "choice", "Lcom/wangzan101/mika/settings/VoiceChoice;", "IMAGE_LABEL", "getIMAGE_LABEL", "IMAGE_ICON", "getIMAGE_ICON", "imageLine", "roleIcon", "roleLine", "choiceTitle", "Lcom/wangzan101/mika/settings/RoleChoice;", "choiceNote", "roleNames", "deleteTitle", "deleteBody", "voiceModels", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "voiceModelNames", "refs", "more", "viewAll", "allModelsTitle", "allModelsNote", "useAsSubtitle", "kindLabel", "Lcom/wangzan101/mika/settings/ProviderConfig$Kind;", "shortUrl", ImagesContract.URL, "modelCount", "providerLine", "state", "Lcom/wangzan101/mika/settings/ui/models/ListState;", "RoleLine", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelsCopy {
    public static final int $stable = 0;
    public static final String ACCOUNT_MANAGE_URL = "https://accounts.x.ai";
    public static final String API_KEY = "API Key";
    public static final ModelsCopy INSTANCE = new ModelsCopy();

    /* JADX INFO: compiled from: ModelsCopy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;

        static {
            int[] iArr = new int[GroupStrategy.values().length];
            try {
                iArr[GroupStrategy.Failover.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GroupStrategy.Weighted.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GroupStrategy.LeastLatency.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[GroupStrategy.CostFirst.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SignInFailure.values().length];
            try {
                iArr2[SignInFailure.Denied.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[SignInFailure.StateMismatch.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[SignInFailure.ClientMismatch.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[SignInFailure.NoClientId.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[SignInFailure.TimedOut.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[SignInFailure.Exchange.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[SignInFailure.CodeExpired.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[SignInFailure.Region.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[SignInFailure.Blocked.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[SignInFailure.IdToken.ordinal()] = 10;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[SignInFailure.NoPlanScope.ordinal()] = 11;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[SignInFailure.Network.ordinal()] = 12;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[SignInKind.values().length];
            try {
                iArr3[SignInKind.ChatGpt.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[SignInKind.Xai.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[SignInKind.OpenRouter.ordinal()] = 3;
            } catch (NoSuchFieldError unused19) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[AccountSignInFailure.values().length];
            try {
                iArr4[AccountSignInFailure.Denied.ordinal()] = 1;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[AccountSignInFailure.Expired.ordinal()] = 2;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr4[AccountSignInFailure.TimedOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr4[AccountSignInFailure.Rejected.ordinal()] = 4;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr4[AccountSignInFailure.NoSubscription.ordinal()] = 5;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr4[AccountSignInFailure.Network.ordinal()] = 6;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr4[AccountSignInFailure.BadIssuer.ordinal()] = 7;
            } catch (NoSuchFieldError unused26) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[ModelRole.values().length];
            try {
                iArr5[ModelRole.Main.ordinal()] = 1;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr5[ModelRole.Vision.ordinal()] = 2;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr5[ModelRole.Light.ordinal()] = 3;
            } catch (NoSuchFieldError unused29) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[ProviderConfig.Kind.values().length];
            try {
                iArr6[ProviderConfig.Kind.OpenAiCompat.ordinal()] = 1;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr6[ProviderConfig.Kind.Anthropic.ordinal()] = 2;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr6[ProviderConfig.Kind.Gemini.ordinal()] = 3;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr6[ProviderConfig.Kind.OpenAiResponses.ordinal()] = 4;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr6[ProviderConfig.Kind.ChatGpt.ordinal()] = 5;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr6[ProviderConfig.Kind.Xai.ordinal()] = 6;
            } catch (NoSuchFieldError unused35) {
            }
            $EnumSwitchMapping$5 = iArr6;
        }
    }

    private ModelsCopy() {
    }

    public final String getTITLE() {
        return UiTextKt.tr(R.string.settings_model, new Object[0]);
    }

    public final String getLEAD() {
        return UiTextKt.tr(R.string.models_lead, new Object[0]);
    }

    public final String getROLES() {
        return UiTextKt.tr(R.string.models_roles, new Object[0]);
    }

    public final String getPROVIDERS() {
        return UiTextKt.tr(R.string.models_providers, new Object[0]);
    }

    public final String getADD_PROVIDER() {
        return UiTextKt.tr(R.string.models_add_provider, new Object[0]);
    }

    public final String getKEY_NOTE() {
        return UiTextKt.tr(R.string.models_key_note, new Object[0]);
    }

    public final String getUNSET() {
        return UiTextKt.tr(R.string.settings_not_set, new Object[0]);
    }

    public final String getMAIN_ADD_FIRST() {
        return UiTextKt.tr(R.string.models_main_add_first, new Object[0]);
    }

    public final String getMAIN_PICK() {
        return UiTextKt.tr(R.string.models_main_pick, new Object[0]);
    }

    public final String getSAME_AS_MAIN() {
        return UiTextKt.tr(R.string.models_same_as_main, new Object[0]);
    }

    public final String getMAIN_NOT_PICKED() {
        return UiTextKt.tr(R.string.models_main_not_picked, new Object[0]);
    }

    public final String getOFF() {
        return UiTextKt.tr(R.string.models_off, new Object[0]);
    }

    public final String getOFF_NOTE() {
        return UiTextKt.tr(R.string.models_off_note, new Object[0]);
    }

    public final String getVISION_SAME_NOTE() {
        return UiTextKt.tr(R.string.models_vision_same_note, new Object[0]);
    }

    public final String getLIGHT_SAME_NOTE() {
        return UiTextKt.tr(R.string.models_light_same_note, new Object[0]);
    }

    public final String getPICK_FROM() {
        return UiTextKt.tr(R.string.models_pick_from, new Object[0]);
    }

    public final String getFILTER_HINT() {
        return UiTextKt.tr(R.string.models_filter_hint, new Object[0]);
    }

    public final String getNO_MATCH() {
        return UiTextKt.tr(R.string.models_no_match, new Object[0]);
    }

    public final String getMODEL_NAME() {
        return UiTextKt.tr(R.string.models_model_name, new Object[0]);
    }

    public final String getUSE() {
        return UiTextKt.tr(R.string.models_use, new Object[0]);
    }

    public final String getROLE_EMPTY() {
        return UiTextKt.tr(R.string.models_role_empty, new Object[0]);
    }

    public final String getPICKER_NOTE() {
        return UiTextKt.tr(R.string.models_picker_note, new Object[0]);
    }

    public final String getLISTING() {
        return UiTextKt.tr(R.string.models_listing, new Object[0]);
    }

    public final String getCONNECTION() {
        return UiTextKt.tr(R.string.models_connection, new Object[0]);
    }

    public final String getSTATUS() {
        return UiTextKt.tr(R.string.models_status, new Object[0]);
    }

    public final String getCONNECTED() {
        return UiTextKt.tr(R.string.phone_connected, new Object[0]);
    }

    public final String getLIST_FAILED() {
        return UiTextKt.tr(R.string.models_list_failed, new Object[0]);
    }

    public final String getKIND() {
        return UiTextKt.tr(R.string.model_kind, new Object[0]);
    }

    public final String getBASE_URL() {
        return UiTextKt.tr(R.string.models_url, new Object[0]);
    }

    public final String getKEY_SAVED() {
        return UiTextKt.tr(R.string.models_key_saved, new Object[0]);
    }

    public final String getKEY_NONE() {
        return UiTextKt.tr(R.string.models_key_none, new Object[0]);
    }

    public final String getCHANGE() {
        return UiTextKt.tr(R.string.models_change, new Object[0]);
    }

    public final String getCHANGE_KEY() {
        return UiTextKt.tr(R.string.models_change_key, new Object[0]);
    }

    public final String getNEW_KEY_HINT() {
        return UiTextKt.tr(R.string.models_new_key_hint, new Object[0]);
    }

    public final String getSAVE() {
        return UiTextKt.tr(R.string.save, new Object[0]);
    }

    public final String getMODELS() {
        return UiTextKt.tr(R.string.models_models, new Object[0]);
    }

    public final String getMODELS_NOTE() {
        return UiTextKt.tr(R.string.models_models_note, new Object[0]);
    }

    public final String getNO_LIST_NOTE() {
        return UiTextKt.tr(R.string.models_no_list_note, new Object[0]);
    }

    public final String getUNTESTED_NOTE() {
        return UiTextKt.tr(R.string.models_untested_note, new Object[0]);
    }

    public final String getUNVERIFIED() {
        return UiTextKt.tr(R.string.models_unverified, new Object[0]);
    }

    public final String getRETEST() {
        return UiTextKt.tr(R.string.models_retest, new Object[0]);
    }

    public final String getSEES_IMAGES() {
        return UiTextKt.tr(R.string.models_sees_images, new Object[0]);
    }

    public final String getGROUPS() {
        return UiTextKt.tr(R.string.models_groups, new Object[0]);
    }

    public final String getNEW_GROUP() {
        return UiTextKt.tr(R.string.models_group_new, new Object[0]);
    }

    public final String getGROUP_NAME() {
        return UiTextKt.tr(R.string.models_group_name, new Object[0]);
    }

    public final String getGROUP_NAME_HINT() {
        return UiTextKt.tr(R.string.models_group_name_hint, new Object[0]);
    }

    public final String getGROUP_STRATEGY() {
        return UiTextKt.tr(R.string.models_group_strategy, new Object[0]);
    }

    public final String getGROUP_STICKY() {
        return UiTextKt.tr(R.string.models_group_sticky, new Object[0]);
    }

    public final String getGROUP_STICKY_NOTE() {
        return UiTextKt.tr(R.string.models_group_sticky_note, new Object[0]);
    }

    public final String getGROUP_MEMBERS() {
        return UiTextKt.tr(R.string.models_group_members, new Object[0]);
    }

    public final String getGROUP_NO_MEMBERS() {
        return UiTextKt.tr(R.string.models_group_no_members, new Object[0]);
    }

    public final String getGROUP_UP() {
        return UiTextKt.tr(R.string.models_group_up, new Object[0]);
    }

    public final String getGROUP_DOWN() {
        return UiTextKt.tr(R.string.models_group_down, new Object[0]);
    }

    public final String getGROUP_REMOVE() {
        return UiTextKt.tr(R.string.models_group_remove, new Object[0]);
    }

    public final String getGROUP_CONTEXT() {
        return UiTextKt.tr(R.string.models_group_member_context, new Object[0]);
    }

    public final String getGROUP_ADD_MEMBER() {
        return UiTextKt.tr(R.string.models_group_add_member, new Object[0]);
    }

    public final String getGROUP_MAIN_NEEDS_TOOLS() {
        return UiTextKt.tr(R.string.models_group_main_needs_tools, new Object[0]);
    }

    public final String getGROUP_VISION_NEEDS_EYES() {
        return UiTextKt.tr(R.string.models_group_vision_needs_eyes, new Object[0]);
    }

    public final String getGROUP_PRIVACY() {
        return UiTextKt.tr(R.string.models_group_privacy, new Object[0]);
    }

    public final String getGROUP_SAVE_FAILED() {
        return UiTextKt.tr(R.string.models_group_save_failed, new Object[0]);
    }

    public final String getGROUP_DELETE() {
        return UiTextKt.tr(R.string.models_group_delete, new Object[0]);
    }

    public final String getGROUP_DELETE_BODY() {
        return UiTextKt.tr(R.string.models_group_delete_body, new Object[0]);
    }

    public final String getCANCEL() {
        return UiTextKt.tr(R.string.cancel, new Object[0]);
    }

    public final String getADD() {
        return UiTextKt.tr(R.string.models_group_add, new Object[0]);
    }

    public final String getGroupLead() {
        return UiTextKt.tr(R.string.models_group_lead, new Object[0]);
    }

    public final String getGroupEmpty() {
        return UiTextKt.tr(R.string.models_group_empty, new Object[0]);
    }

    public final String getGroupFooter() {
        return UiTextKt.tr(R.string.models_group_footer, new Object[0]);
    }

    public final String groupCount(int n) {
        return UiTextKt.tr(R.string.models_group_member_count, Integer.valueOf(n));
    }

    public final String groupDeleteTitle(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return UiTextKt.tr(R.string.models_group_delete_title, name);
    }

    public final String editGroup(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return UiTextKt.tr(R.string.models_group_edit, name);
    }

    public final String groupPriority(int n) {
        return UiTextKt.tr(R.string.models_group_priority, Integer.valueOf(n));
    }

    public final String groupRoles(RoleChoices roles, String groupId) {
        Intrinsics.checkNotNullParameter(roles, "roles");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        EnumEntries<ModelRole> entries = ModelRole.getEntries();
        ArrayList arrayList = new ArrayList();
        for (ModelRole modelRole : entries) {
            if (Intrinsics.areEqual(roles.resolveGroup(modelRole), groupId)) {
                arrayList.add(modelRole);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(INSTANCE.roleLabel((ModelRole) it.next()));
        }
        ArrayList arrayList4 = arrayList3;
        return arrayList4.isEmpty() ? "" : UiTextKt.tr(R.string.models_group_used_by, CollectionsKt.joinToString$default(arrayList4, UiTextKt.tr(R.string.list_sep, new Object[0]), null, null, 0, null, null, 62, null));
    }

    public final String strategyTitle(GroupStrategy s) {
        int i;
        Intrinsics.checkNotNullParameter(s, "s");
        int i2 = WhenMappings.$EnumSwitchMapping$0[s.ordinal()];
        if (i2 == 1) {
            i = R.string.models_group_strategy_failover;
        } else if (i2 == 2) {
            i = R.string.models_group_strategy_weighted;
        } else if (i2 == 3) {
            i = R.string.models_group_strategy_latency;
        } else {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            i = R.string.models_group_strategy_cost;
        }
        return UiTextKt.tr(i, new Object[0]);
    }

    public final String strategyNote(GroupStrategy s) {
        int i;
        Intrinsics.checkNotNullParameter(s, "s");
        int i2 = WhenMappings.$EnumSwitchMapping$0[s.ordinal()];
        if (i2 == 1) {
            i = R.string.models_group_strategy_failover_note;
        } else if (i2 == 2) {
            i = R.string.models_group_strategy_weighted_note;
        } else if (i2 == 3) {
            i = R.string.models_group_strategy_latency_note;
        } else {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            i = R.string.models_group_strategy_cost_note;
        }
        return UiTextKt.tr(i, new Object[0]);
    }

    public final String seesNote(ModelOption o, boolean usedForVision) {
        int i;
        Intrinsics.checkNotNullParameter(o, "o");
        if (o.getVisionByUser() != null) {
            i = R.string.models_sees_note_user;
        } else if (usedForVision) {
            i = R.string.models_sees_note_vision;
        } else {
            i = o.getVisionKnown() ? R.string.models_sees_note_listed : R.string.models_sees_note_unconfirmed;
        }
        return UiTextKt.tr(i, new Object[0]);
    }

    public final String unverifiedNote(List<String> models) {
        Intrinsics.checkNotNullParameter(models, "models");
        return UiTextKt.tr(R.string.models_unverified_note, CollectionsKt.joinToString$default(models, UiTextKt.tr(R.string.list_sep, new Object[0]), null, null, 0, null, null, 62, null));
    }

    public final String getNOT_LISTED() {
        return UiTextKt.tr(R.string.models_not_listed, new Object[0]);
    }

    public final String getREFRESH() {
        return UiTextKt.tr(R.string.refresh, new Object[0]);
    }

    public final String getIN_USE() {
        return UiTextKt.tr(R.string.models_in_use, new Object[0]);
    }

    public final String getDELETE() {
        return UiTextKt.tr(R.string.models_delete, new Object[0]);
    }

    public final String getDELETE_CONFIRM() {
        return UiTextKt.tr(R.string.confirm_delete, new Object[0]);
    }

    public final String getCHATGPT_TITLE() {
        return UiTextKt.tr(R.string.chatgpt_use_plan_title, new Object[0]);
    }

    public final String getCHATGPT_BODY() {
        return UiTextKt.tr(R.string.chatgpt_use_plan_body, new Object[0]);
    }

    public final String getCHATGPT_CONTINUE() {
        return UiTextKt.tr(R.string.chatgpt_continue, new Object[0]);
    }

    public final String getCHATGPT_WAITING() {
        return UiTextKt.tr(R.string.chatgpt_waiting, new Object[0]);
    }

    public final String getCHATGPT_WELCOME_TITLE() {
        return UiTextKt.tr(R.string.chatgpt_welcome_title, new Object[0]);
    }

    public final String getCHATGPT_WELCOME_BODY() {
        return UiTextKt.tr(R.string.chatgpt_welcome_body, new Object[0]);
    }

    public final String getCHATGPT_GOT_IT() {
        return UiTextKt.tr(R.string.chatgpt_got_it, new Object[0]);
    }

    public final String getCHATGPT_ACCOUNT() {
        return UiTextKt.tr(R.string.chatgpt_account, new Object[0]);
    }

    public final String getCHATGPT_SIGNED_IN() {
        return UiTextKt.tr(R.string.chatgpt_signed_in, new Object[0]);
    }

    public final String getCHATGPT_SIGNED_OUT() {
        return UiTextKt.tr(R.string.chatgpt_signed_out, new Object[0]);
    }

    public final String getCHATGPT_SIGN_OUT() {
        return UiTextKt.tr(R.string.chatgpt_sign_out, new Object[0]);
    }

    public final String getCHATGPT_MANAGE_USAGE() {
        return UiTextKt.tr(R.string.chatgpt_manage_usage, new Object[0]);
    }

    public final String getCHATGPT_PLAN_NOTE() {
        return UiTextKt.tr(R.string.chatgpt_plan_note, new Object[0]);
    }

    public final String getCHATGPT_SIGNED_OUT_NOTE() {
        return UiTextKt.tr(R.string.chatgpt_signed_out_note, new Object[0]);
    }

    public final String getCHATGPT_REVOKE_UNCONFIRMED() {
        return UiTextKt.tr(R.string.chatgpt_revoke_unconfirmed, new Object[0]);
    }

    public static /* synthetic */ String chatGptFailure$default(ModelsCopy modelsCopy, SignInFailure signInFailure, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return modelsCopy.chatGptFailure(signInFailure, str);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    public final String chatGptFailure(SignInFailure reason, String code) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        switch (WhenMappings.$EnumSwitchMapping$1[reason.ordinal()]) {
            case 1:
                return UiTextKt.tr(R.string.chatgpt_fail_denied, new Object[0]);
            case 2:
            case 3:
                return UiTextKt.tr(R.string.chatgpt_fail_mismatch, new Object[0]);
            case 4:
                return UiTextKt.tr(R.string.chatgpt_fail_no_client, new Object[0]);
            case 5:
                return UiTextKt.tr(R.string.chatgpt_fail_timed_out, new Object[0]);
            case 6:
                int i = R.string.chatgpt_fail_exchange;
                if (code == null) {
                    code = EnvironmentCompat.MEDIA_UNKNOWN;
                } else {
                    if (StringsKt.isBlank(code)) {
                        code = null;
                    }
                    if (code == null) {
                        code = EnvironmentCompat.MEDIA_UNKNOWN;
                    }
                }
                return UiTextKt.tr(i, code);
            case 7:
                return UiTextKt.tr(R.string.chatgpt_fail_code_expired, new Object[0]);
            case 8:
                return UiTextKt.tr(R.string.chatgpt_fail_region, new Object[0]);
            case 9:
                return UiTextKt.tr(R.string.chatgpt_fail_blocked, new Object[0]);
            case 10:
                return UiTextKt.tr(R.string.chatgpt_fail_id_token, new Object[0]);
            case 11:
                return UiTextKt.tr(R.string.chatgpt_fail_no_plan, new Object[0]);
            case 12:
                return UiTextKt.tr(R.string.chatgpt_fail_network, new Object[0]);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String getSIGN_IN_GROUP() {
        return UiTextKt.tr(R.string.signin_group, new Object[0]);
    }

    public final String getKEY_GROUP() {
        return UiTextKt.tr(R.string.signin_key_group, new Object[0]);
    }

    public final String getSIGN_IN_RUNNING() {
        return UiTextKt.tr(R.string.signin_running, new Object[0]);
    }

    public final String getSIGN_IN_USE_KEY() {
        return UiTextKt.tr(R.string.signin_use_key, new Object[0]);
    }

    public final String getSIGN_IN_BUSY() {
        return UiTextKt.tr(R.string.signin_busy, new Object[0]);
    }

    public final String providerName(Provider p) {
        Intrinsics.checkNotNullParameter(p, "p");
        if (Intrinsics.areEqual(p.getSignIn(), ProviderStore.OPENROUTER_SIGN_IN)) {
            return UiTextKt.tr(R.string.signin_openrouter_name, p.getName());
        }
        if (Intrinsics.areEqual(p.getName(), "Cloudflare Workers AI") && StringsKt.contains$default((CharSequence) p.getBaseUrl(), (CharSequence) "/accounts/", false, 2, (Object) null)) {
            String string = StringsKt.trim((CharSequence) StringsKt.substringBefore$default(StringsKt.substringAfter$default(p.getBaseUrl(), "/accounts/", (String) null, 2, (Object) null), "/", (String) null, 2, (Object) null)).toString();
            String str = string;
            if (str.length() > 0 && !StringsKt.contains$default((CharSequence) str, (CharSequence) "{", false, 2, (Object) null)) {
                if (string.length() >= 8) {
                    string = StringsKt.take(string, 4) + "…" + StringsKt.takeLast(string, 4);
                }
                return p.getName() + " (" + string + ")";
            }
        }
        return p.getName();
    }

    public final String getXAI_CODE_TITLE() {
        return UiTextKt.tr(R.string.signin_xai_code_title, new Object[0]);
    }

    public final String getXAI_CODE_BODY() {
        return UiTextKt.tr(R.string.signin_xai_code_body, new Object[0]);
    }

    public final String getXAI_CODE_COPY_REOPEN() {
        return UiTextKt.tr(R.string.signin_xai_code_copy_reopen, new Object[0]);
    }

    public final String getXAI_CODE_WAITING() {
        return UiTextKt.tr(R.string.signin_xai_code_waiting, new Object[0]);
    }

    public final String getXAI_403_NOTE() {
        return UiTextKt.tr(R.string.signin_xai_403_note, new Object[0]);
    }

    public final String getSET_MAIN() {
        return UiTextKt.tr(R.string.signin_set_main, new Object[0]);
    }

    public final String getSET_MAIN_NOTE() {
        return UiTextKt.tr(R.string.signin_set_main_note, new Object[0]);
    }

    public final String getSIGN_OUT_NOTE() {
        return UiTextKt.tr(R.string.signin_sign_out_note, new Object[0]);
    }

    public final String codeValid(int minutes) {
        return UiTextKt.tr(R.string.signin_xai_code_valid, Integer.valueOf(minutes));
    }

    public final String signInRowLine(SignInKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        int i = WhenMappings.$EnumSwitchMapping$2[kind.ordinal()];
        if (i == 1) {
            return UiTextKt.tr(R.string.signin_row_chatgpt, new Object[0]);
        }
        if (i == 2) {
            return UiTextKt.tr(R.string.signin_row_xai, new Object[0]);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(R.string.signin_row_openrouter, new Object[0]);
    }

    public final String signInTitle(SignInKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        int i = WhenMappings.$EnumSwitchMapping$2[kind.ordinal()];
        if (i == 1) {
            return getCHATGPT_TITLE();
        }
        if (i == 2) {
            return UiTextKt.tr(R.string.signin_xai_title, new Object[0]);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(R.string.signin_openrouter_title, new Object[0]);
    }

    public final String signInBody(SignInKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        int i = WhenMappings.$EnumSwitchMapping$2[kind.ordinal()];
        if (i == 1) {
            return getCHATGPT_BODY();
        }
        if (i == 2) {
            return UiTextKt.tr(R.string.signin_xai_body, new Object[0]);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(R.string.signin_openrouter_body, new Object[0]);
    }

    public final String signInRisk(SignInKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (kind == SignInKind.Xai) {
            return UiTextKt.tr(R.string.signin_xai_risk, new Object[0]);
        }
        return null;
    }

    public final String signInInfo(SignInKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        int i = WhenMappings.$EnumSwitchMapping$2[kind.ordinal()];
        if (i == 1) {
            return null;
        }
        if (i == 2) {
            return UiTextKt.tr(R.string.signin_stored_note, new Object[0]);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(R.string.signin_openrouter_note, new Object[0]);
    }

    public final String signInStart(SignInKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        int i = WhenMappings.$EnumSwitchMapping$2[kind.ordinal()];
        if (i == 1) {
            return getCHATGPT_CONTINUE();
        }
        if (i == 2) {
            return UiTextKt.tr(R.string.signin_continue, new Object[0]);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(R.string.signin_openrouter_authorize, new Object[0]);
    }

    public final String signInWaiting(SignInKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        int i = WhenMappings.$EnumSwitchMapping$2[kind.ordinal()];
        if (i == 1) {
            return getCHATGPT_WAITING();
        }
        if (i == 2) {
            return UiTextKt.tr(R.string.signin_xai_starting, new Object[0]);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(R.string.signin_openrouter_waiting, new Object[0]);
    }

    public final String accountManage(SignInKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (WhenMappings.$EnumSwitchMapping$2[kind.ordinal()] == 3) {
            return UiTextKt.tr(R.string.signin_openrouter_manage, new Object[0]);
        }
        return UiTextKt.tr(R.string.account_manage_xai, new Object[0]);
    }

    public final String accountNote(SignInKind kind, boolean signedIn) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (WhenMappings.$EnumSwitchMapping$2[kind.ordinal()] == 3) {
            return UiTextKt.tr(signedIn ? R.string.signin_openrouter_signed_in_note : R.string.signin_openrouter_signed_out_note, new Object[0]);
        }
        return UiTextKt.tr(signedIn ? R.string.account_signed_in_note_xai : R.string.account_signed_out_note, new Object[0]);
    }

    public final String accountFailure(AccountSignInException e) {
        Intrinsics.checkNotNullParameter(e, "e");
        switch (WhenMappings.$EnumSwitchMapping$3[e.getReason().ordinal()]) {
            case 1:
                return UiTextKt.tr(R.string.account_fail_denied, new Object[0]);
            case 2:
                return UiTextKt.tr(R.string.account_fail_expired, new Object[0]);
            case 3:
                return UiTextKt.tr(R.string.account_fail_timed_out, new Object[0]);
            case 4:
                int i = R.string.account_fail_rejected;
                String code = e.getCode();
                if (code == null) {
                    code = EnvironmentCompat.MEDIA_UNKNOWN;
                }
                return UiTextKt.tr(i, code);
            case 5:
                return UiTextKt.tr(R.string.account_fail_no_sub, new Object[0]);
            case 6:
                return UiTextKt.tr(R.string.account_fail_network, new Object[0]);
            case 7:
                return UiTextKt.tr(R.string.account_fail_issuer, new Object[0]);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: compiled from: ModelsCopy.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/ModelsCopy$RoleLine;", "", TerminalActivity.EXTRA_TITLE, "", "subtitle", "isModel", "", "unset", "subtitleOk", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZZ)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "()Z", "getUnset", "getSubtitleOk", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RoleLine {
        public static final int $stable = 0;
        private final boolean isModel;
        private final String subtitle;
        private final boolean subtitleOk;
        private final String title;
        private final boolean unset;

        public static /* synthetic */ RoleLine copy$default(RoleLine roleLine, String str, String str2, boolean z, boolean z2, boolean z3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = roleLine.title;
            }
            if ((i & 2) != 0) {
                str2 = roleLine.subtitle;
            }
            String str3 = str2;
            if ((i & 4) != 0) {
                z = roleLine.isModel;
            }
            boolean z4 = z;
            if ((i & 8) != 0) {
                z2 = roleLine.unset;
            }
            boolean z5 = z2;
            if ((i & 16) != 0) {
                z3 = roleLine.subtitleOk;
            }
            return roleLine.copy(str, str3, z4, z5, z3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsModel() {
            return this.isModel;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getUnset() {
            return this.unset;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getSubtitleOk() {
            return this.subtitleOk;
        }

        public final RoleLine copy(String title, String subtitle, boolean isModel, boolean unset, boolean subtitleOk) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            return new RoleLine(title, subtitle, isModel, unset, subtitleOk);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RoleLine)) {
                return false;
            }
            RoleLine roleLine = (RoleLine) other;
            return Intrinsics.areEqual(this.title, roleLine.title) && Intrinsics.areEqual(this.subtitle, roleLine.subtitle) && this.isModel == roleLine.isModel && this.unset == roleLine.unset && this.subtitleOk == roleLine.subtitleOk;
        }

        public int hashCode() {
            return (((((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + Boolean.hashCode(this.isModel)) * 31) + Boolean.hashCode(this.unset)) * 31) + Boolean.hashCode(this.subtitleOk);
        }

        public String toString() {
            return "RoleLine(title=" + this.title + ", subtitle=" + this.subtitle + ", isModel=" + this.isModel + ", unset=" + this.unset + ", subtitleOk=" + this.subtitleOk + ")";
        }

        public RoleLine(String title, String subtitle, boolean z, boolean z2, boolean z3) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            this.title = title;
            this.subtitle = subtitle;
            this.isModel = z;
            this.unset = z2;
            this.subtitleOk = z3;
        }

        public /* synthetic */ RoleLine(String str, String str2, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? false : z3);
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTitle() {
            return this.title;
        }

        public final boolean getUnset() {
            return this.unset;
        }

        public final boolean isModel() {
            return this.isModel;
        }

        public final boolean getSubtitleOk() {
            return this.subtitleOk;
        }
    }

    public final String roleName(ModelRole role) {
        Intrinsics.checkNotNullParameter(role, "role");
        int i = WhenMappings.$EnumSwitchMapping$4[role.ordinal()];
        if (i == 1) {
            return UiTextKt.tr(R.string.role_main, new Object[0]);
        }
        if (i == 2) {
            return UiTextKt.tr(R.string.role_vision, new Object[0]);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(R.string.role_light, new Object[0]);
    }

    public final String roleWhat(ModelRole role) {
        Intrinsics.checkNotNullParameter(role, "role");
        int i = WhenMappings.$EnumSwitchMapping$4[role.ordinal()];
        if (i == 1) {
            return UiTextKt.tr(R.string.role_main_what, new Object[0]);
        }
        if (i == 2) {
            return UiTextKt.tr(R.string.role_vision_what, new Object[0]);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(R.string.role_light_what, new Object[0]);
    }

    public final String roleLabel(ModelRole role) {
        Intrinsics.checkNotNullParameter(role, "role");
        return roleName(role);
    }

    public final String roleHint(ModelRole role) {
        Intrinsics.checkNotNullParameter(role, "role");
        int i = WhenMappings.$EnumSwitchMapping$4[role.ordinal()];
        if (i == 1) {
            return UiTextKt.tr(R.string.role_main_hint, new Object[0]);
        }
        if (i == 2) {
            return UiTextKt.tr(R.string.role_vision_hint, new Object[0]);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(R.string.role_light_hint, new Object[0]);
    }

    public final String getSPEECH_LABEL() {
        return UiTextKt.tr(R.string.role_speech, new Object[0]) + " · " + UiTextKt.tr(R.string.role_speech_what, new Object[0]);
    }

    public final ImageVector getSPEECH_ICON() {
        return MikaIcons.INSTANCE.getMic();
    }

    public final RoleLine speechLine(ModelSetupUi ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        SpeechOptions.Summary summary = SpeechOptions.INSTANCE.summary(ui.getSpeech(), ui.getSystemSpeech(), ui.getProviders());
        boolean zAreEqual = Intrinsics.areEqual(summary.getTitle(), getUNSET());
        String title = summary.getTitle();
        String sub = summary.getSub();
        if (sub == null) {
            sub = "";
        }
        return new RoleLine(title, sub, !zAreEqual && ((ui.getSpeech() instanceof SpeechChoice.Provider) || (ui.getSpeech() instanceof SpeechChoice.Doubao) || (ui.getSpeech() instanceof SpeechChoice.FunAsr) || (ui.getSpeech() instanceof SpeechChoice.Bailian)), zAreEqual, summary.getSubOk());
    }

    public final ImageVector getFALLBACK_ICON() {
        return MikaIcons.INSTANCE.getRefresh();
    }

    public final String getFALLBACK_CLEAR() {
        return UiTextKt.tr(R.string.main_fallback_clear, new Object[0]);
    }

    public final String fallbackLabel(ModelRole role, int slot) {
        Intrinsics.checkNotNullParameter(role, "role");
        return roleName(role) + StringUtils.SPACE + UiTextKt.tr(R.string.main_fallback_name, Integer.valueOf(slot + 1)) + " · " + UiTextKt.tr(R.string.main_fallback_what, new Object[0]);
    }

    public final String fallbackLabel(int slot) {
        return fallbackLabel(ModelRole.Main, slot);
    }

    public final RoleLine fallbackLine(ModelSetupUi ui, ModelRole role, int slot) {
        String name;
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(role, "role");
        String str = (String) CollectionsKt.getOrNull(ui.getRoles().fallbacks(role), slot);
        ProviderConfig providerConfig = null;
        Object obj = null;
        if (str != null) {
            for (Object obj2 : ui.getConfigs()) {
                if (Intrinsics.areEqual(((ProviderConfig) obj2).getId(), str)) {
                    obj = obj2;
                    break;
                }
            }
            providerConfig = (ProviderConfig) obj;
        }
        if (providerConfig != null) {
            String model = providerConfig.getModel();
            Provider providerProviderOf = ui.providerOf(providerConfig);
            if (providerProviderOf == null || (name = providerName(providerProviderOf)) == null) {
                name = providerConfig.getName();
            }
            return new RoleLine(model, name, true, false, false, 24, null);
        }
        return new RoleLine(getUNSET(), UiTextKt.tr(R.string.main_fallback_pick, new Object[0]), false, true, false, 20, null);
    }

    public final RoleLine fallbackLine(ModelSetupUi ui, int slot) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return fallbackLine(ui, ModelRole.Main, slot);
    }

    public final ImageVector getVOICE_ICON() {
        return MikaIcons.INSTANCE.getSound();
    }

    public final RoleLine voiceLine(List<Provider> providers, VoiceChoice choice) {
        Object next;
        Intrinsics.checkNotNullParameter(providers, "providers");
        if (choice != null) {
            Iterator<T> it = providers.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Provider) next).getId(), choice.getProviderId()));
            Provider provider = (Provider) next;
            if (provider != null) {
                return new RoleLine(choice.getModel(), providerName(provider), true, false, false, 24, null);
            }
        }
        return new RoleLine(getUNSET(), UiTextKt.tr(R.string.role_voice_what, new Object[0]), false, true, false, 20, null);
    }

    public final String getIMAGE_LABEL() {
        return UiTextKt.tr(R.string.role_image, new Object[0]) + " · " + UiTextKt.tr(R.string.role_image_what, new Object[0]);
    }

    public final ImageVector getIMAGE_ICON() {
        return MikaIcons.INSTANCE.getPhoto();
    }

    public final RoleLine imageLine(ModelSetupUi ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new RoleLine(UiTextKt.tr(R.string.role_image, new Object[0]), UiTextKt.tr(R.string.role_image_what, new Object[0]), false, true, false, 20, null);
    }

    public final ImageVector roleIcon(ModelRole role) {
        Intrinsics.checkNotNullParameter(role, "role");
        int i = WhenMappings.$EnumSwitchMapping$4[role.ordinal()];
        if (i == 1) {
            return MikaIcons.INSTANCE.getSpark();
        }
        if (i == 2) {
            return MikaIcons.INSTANCE.getEye();
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return MikaIcons.INSTANCE.getLeaf();
    }

    private static final RoleLine roleLine$modelLine(ModelSetupUi modelSetupUi, ProviderConfig providerConfig) {
        String name;
        String model = providerConfig.getModel();
        Provider providerProviderOf = modelSetupUi.providerOf(providerConfig);
        if (providerProviderOf == null || (name = INSTANCE.providerName(providerProviderOf)) == null) {
            name = providerConfig.getName();
        }
        return new RoleLine(model, name, true, false, false, 24, null);
    }

    public final RoleLine roleLine(ModelSetupUi ui, ModelRole role) {
        RoleLine roleLineRoleLine$modelLine;
        String main_not_picked;
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(role, "role");
        ProviderConfig providerConfigConfigFor = ui.configFor(ModelRole.Main);
        RoleChoice roleChoice = ui.getRoles().get(role);
        if (roleChoice == null) {
            return new RoleLine(getUNSET(), ui.getProviders().isEmpty() ? getMAIN_ADD_FIRST() : getMAIN_PICK(), false, true, false, 20, null);
        }
        if (Intrinsics.areEqual(roleChoice, RoleChoice.SameAsMain.INSTANCE)) {
            String same_as_main = getSAME_AS_MAIN();
            if (providerConfigConfigFor == null || (main_not_picked = providerConfigConfigFor.getModel()) == null) {
                main_not_picked = getMAIN_NOT_PICKED();
            }
            return new RoleLine(same_as_main, main_not_picked, false, false, false, 28, null);
        }
        if (Intrinsics.areEqual(roleChoice, RoleChoice.Off.INSTANCE)) {
            return new RoleLine(getOFF(), getOFF_NOTE(), false, false, false, 28, null);
        }
        Object obj = null;
        if (!(roleChoice instanceof RoleChoice.Model)) {
            if (!(roleChoice instanceof RoleChoice.Group)) {
                throw new NoWhenBranchMatchedException();
            }
            for (Object obj2 : ui.getGroups()) {
                if (Intrinsics.areEqual(((ModelGroup) obj2).getId(), ((RoleChoice.Group) roleChoice).getGroupId())) {
                    obj = obj2;
                    break;
                }
            }
            ModelGroup modelGroup = (ModelGroup) obj;
            if (modelGroup != null) {
                return new RoleLine(modelGroup.getName(), INSTANCE.groupCount(modelGroup.getEnabledMembers().size()), false, false, false, 24, null);
            }
            return new RoleLine(getUNSET(), getMAIN_PICK(), false, true, false, 20, null);
        }
        for (Object obj3 : ui.getConfigs()) {
            if (Intrinsics.areEqual(((ProviderConfig) obj3).getId(), ((RoleChoice.Model) roleChoice).getConfigId())) {
                obj = obj3;
                break;
            }
        }
        ProviderConfig providerConfig = (ProviderConfig) obj;
        return (providerConfig == null || (roleLineRoleLine$modelLine = roleLine$modelLine(ui, providerConfig)) == null) ? new RoleLine(getUNSET(), getMAIN_PICK(), false, true, false, 20, null) : roleLineRoleLine$modelLine;
    }

    public final String choiceTitle(RoleChoice choice) {
        Intrinsics.checkNotNullParameter(choice, "choice");
        return Intrinsics.areEqual(choice, RoleChoice.Off.INSTANCE) ? getOFF() : getSAME_AS_MAIN();
    }

    public final String choiceNote(ModelRole role, RoleChoice choice) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(choice, "choice");
        if (Intrinsics.areEqual(choice, RoleChoice.Off.INSTANCE)) {
            return getOFF_NOTE();
        }
        return role == ModelRole.Vision ? getVISION_SAME_NOTE() : getLIGHT_SAME_NOTE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence roleNames$lambda$11(ModelRole it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.roleName(it);
    }

    public final String roleNames(List<? extends ModelRole> roles) {
        Intrinsics.checkNotNullParameter(roles, "roles");
        return CollectionsKt.joinToString$default(roles, UiTextKt.tr(R.string.list_sep, new Object[0]), null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsCopy$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelsCopy.roleNames$lambda$11((ModelRole) obj);
            }
        }, 30, null);
    }

    public final String deleteTitle(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return UiTextKt.tr(R.string.models_delete_title, name);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String deleteBody$default(ModelsCopy modelsCopy, List list, List list2, int i, Object obj) {
        if ((i & 2) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        return modelsCopy.deleteBody(list, list2);
    }

    public final String deleteBody(List<? extends ModelRole> roles, List<VoiceModelRef> voiceModels) {
        String strTr;
        Intrinsics.checkNotNullParameter(roles, "roles");
        Intrinsics.checkNotNullParameter(voiceModels, "voiceModels");
        String strTr2 = UiTextKt.tr(R.string.models_delete_body, new Object[0]);
        if (roles.isEmpty()) {
            strTr = UiTextKt.tr(R.string.models_delete_unused, new Object[0]);
        } else {
            strTr = UiTextKt.tr(R.string.models_delete_used, roleNames(roles)) + (voiceModels.isEmpty() ? "" : UiTextKt.tr(R.string.models_delete_voice, voiceModelNames(voiceModels)));
        }
        return strTr2 + strTr;
    }

    private final String voiceModelNames(List<VoiceModelRef> refs) {
        List<VoiceModelRef> list = refs;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((VoiceModelRef) it.next()).getModelId());
        }
        return CollectionsKt.joinToString$default(CollectionsKt.distinct(arrayList), UiTextKt.tr(R.string.list_sep, new Object[0]), null, null, 0, null, null, 62, null);
    }

    public final String more(int n) {
        return UiTextKt.trPlural(R.plurals.models_more, n, new Object[0]);
    }

    public final String viewAll(int n) {
        return UiTextKt.trPlural(R.plurals.models_view_all, n, new Object[0]);
    }

    public final String allModelsTitle(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return UiTextKt.tr(R.string.models_all_title, name);
    }

    public final String allModelsNote(int n) {
        return UiTextKt.trPlural(R.plurals.models_all_note, n, new Object[0]);
    }

    public final String useAsSubtitle(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return UiTextKt.tr(R.string.models_use_as, name);
    }

    public final String kindLabel(ProviderConfig.Kind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        switch (WhenMappings.$EnumSwitchMapping$5[kind.ordinal()]) {
            case 1:
                return UiTextKt.tr(R.string.models_openai_compat, new Object[0]);
            case 2:
                return "Anthropic";
            case 3:
                return "Gemini";
            case 4:
                return "OpenAI Responses";
            case 5:
                return ProviderStore.CHATGPT_NAME;
            case 6:
                return "xAI Responses";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String shortUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return StringsKt.removePrefix(StringsKt.removePrefix(url, (CharSequence) "https://"), (CharSequence) "http://");
    }

    public final String modelCount(Provider p) {
        int i;
        Intrinsics.checkNotNullParameter(p, "p");
        if (p.getModels() == null) {
            return null;
        }
        if (p.getModels().isEmpty()) {
            return UiTextKt.tr(R.string.models_no_list, new Object[0]);
        }
        int i2 = R.plurals.models_count;
        List<ListedModel> models = p.getModels();
        if ((models instanceof Collection) && models.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = models.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((ListedModel) it.next()).getUsable() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return UiTextKt.trPlural(i2, i, new Object[0]);
    }

    public final String providerLine(Provider p, ListState state, List<? extends ModelRole> roles) {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(roles, "roles");
        if (state instanceof ListState.Failed) {
            return getLIST_FAILED();
        }
        String[] strArr = new String[3];
        strArr[0] = getCONNECTED();
        strArr[1] = modelCount(p);
        if (roles.isEmpty()) {
            roles = null;
        }
        strArr[2] = roles != null ? UiTextKt.tr(R.string.models_used_by, INSTANCE.roleNames(roles)) : null;
        return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), " · ", null, null, 0, null, null, 62, null);
    }
}
