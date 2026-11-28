package com.wangzan101.mika.ui.theme;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.core.app.NotificationCompat;
import androidx.core.text.util.LocalePreferences;
import com.wangzan101.mika.chat.AttachFilesProvider;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import kotlin.Metadata;
import org.apache.commons.compress.harmony.unpack200.AttributeLayout;

/* JADX INFO: compiled from: Icons.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000'\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0007\n\u0003\b©\u0001\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\t\"\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010\fJ)\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\t\"\u00020\u0007H\u0002¢\u0006\u0002\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u0018\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\u001a\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0011\u0010\u001c\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0011R\u0011\u0010\u001e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0011R\u0011\u0010 \u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0011R\u0011\u0010\"\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0011R\u0011\u0010$\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0011R\u0011\u0010&\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0011R\u0011\u0010(\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0011R\u0011\u0010*\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0011R\u0011\u0010,\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0011R\u0011\u0010.\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0011R\u0011\u00100\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0011R\u0011\u00102\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0011R\u0011\u00104\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0011R\u0011\u00106\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0011R\u0011\u00108\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u0011R\u0011\u0010:\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0011R\u0011\u0010<\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u0011R\u0011\u0010>\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u0011R\u0011\u0010@\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u0011R\u0011\u0010B\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u0011R\u0011\u0010D\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u0011R\u0011\u0010F\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u0011R\u0011\u0010H\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\u0011R\u0011\u0010J\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bK\u0010\u0011R\u0011\u0010L\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\u0011R\u0011\u0010N\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\u0011R\u0011\u0010P\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010\u0011R\u0011\u0010R\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bS\u0010\u0011R\u0011\u0010T\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bU\u0010\u0011R\u0011\u0010V\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bW\u0010\u0011R\u0011\u0010X\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bY\u0010\u0011R\u0011\u0010Z\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b[\u0010\u0011R\u0011\u0010\\\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b]\u0010\u0011R\u0011\u0010^\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b_\u0010\u0011R\u0011\u0010`\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\ba\u0010\u0011R\u0011\u0010b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bc\u0010\u0011R\u0011\u0010d\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\be\u0010\u0011R\u0011\u0010f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bg\u0010\u0011R\u0011\u0010h\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bi\u0010\u0011R\u0011\u0010j\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bk\u0010\u0011R\u0011\u0010l\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bm\u0010\u0011R\u0011\u0010n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bo\u0010\u0011R\u0011\u0010p\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bq\u0010\u0011R\u0011\u0010r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bs\u0010\u0011R\u0011\u0010t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bu\u0010\u0011R\u0011\u0010v\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bw\u0010\u0011R\u0011\u0010x\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\by\u0010\u0011R\u0011\u0010z\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b{\u0010\u0011R\u0011\u0010|\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b}\u0010\u0011R\u0011\u0010~\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010\u0011R\u0013\u0010\u0080\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u0081\u0001\u0010\u0011R\u0013\u0010\u0082\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u0083\u0001\u0010\u0011R\u0013\u0010\u0084\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010\u0011R\u0013\u0010\u0086\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u0087\u0001\u0010\u0011R\u0013\u0010\u0088\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u0089\u0001\u0010\u0011R\u0013\u0010\u008a\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u008b\u0001\u0010\u0011R\u0013\u0010\u008c\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u008d\u0001\u0010\u0011R\u0013\u0010\u008e\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u008f\u0001\u0010\u0011R\u0013\u0010\u0090\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u0091\u0001\u0010\u0011R\u0013\u0010\u0092\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u0093\u0001\u0010\u0011R\u0013\u0010\u0094\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u0095\u0001\u0010\u0011R\u0013\u0010\u0096\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u0097\u0001\u0010\u0011R\u0013\u0010\u0098\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u0099\u0001\u0010\u0011R\u0013\u0010\u009a\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u009b\u0001\u0010\u0011R\u0013\u0010\u009c\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u009d\u0001\u0010\u0011R\u0013\u0010\u009e\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u009f\u0001\u0010\u0011R\u0013\u0010 \u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b¡\u0001\u0010\u0011R\u0013\u0010¢\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b£\u0001\u0010\u0011R\u0013\u0010¤\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b¥\u0001\u0010\u0011R\u0013\u0010¦\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b§\u0001\u0010\u0011R\u0013\u0010¨\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b©\u0001\u0010\u0011R\u0013\u0010ª\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b«\u0001\u0010\u0011R\u0013\u0010¬\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u00ad\u0001\u0010\u0011R\u0013\u0010®\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b¯\u0001\u0010\u0011R\u0013\u0010°\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b±\u0001\u0010\u0011R\u0013\u0010²\u0001\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b³\u0001\u0010\u0011¨\u0006´\u0001"}, d2 = {"Lcom/wangzan101/mika/ui/theme/MikaIcons;", "", "<init>", "()V", "stroke", "Landroidx/compose/ui/graphics/vector/ImageVector;", "name", "", "paths", "", "width", "", "(Ljava/lang/String;[Ljava/lang/String;F)Landroidx/compose/ui/graphics/vector/ImageVector;", "filled", "(Ljava/lang/String;[Ljava/lang/String;)Landroidx/compose/ui/graphics/vector/ImageVector;", "Menu", "getMenu", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "New", "getNew", "Edit", "getEdit", "Back", "getBack", "Forward", "getForward", "Chevron", "getChevron", "Plus", "getPlus", "Up", "getUp", "Down", "getDown", "Check", "getCheck", "Close", "getClose", "ListChecks", "getListChecks", "ListPlus", "getListPlus", "Power", "getPower", "Search", "getSearch", "Refresh", "getRefresh", "Trash", "getTrash", "Mic", "getMic", "MicOff", "getMicOff", "HangUp", "getHangUp", "Keyboard", "getKeyboard", "Leaf", "getLeaf", "Apps", "getApps", "Globe", "getGlobe", "Doc", "getDoc", "Folder", "getFolder", "Chart", "getChart", "Clock", "getClock", "Calendar", "getCalendar", "Alarm", "getAlarm", "Message", "getMessage", "Person", "getPerson", "Heart", "getHeart", "Gear", "getGear", "Spark", "getSpark", "PhotoCamera", "getPhotoCamera", "Photo", "getPhoto", "Camera", "getCamera", "Phone", "getPhone", "Handset", "getHandset", "Moon", "getMoon", "Ripple", "getRipple", "Bell", "getBell", "Key", "getKey", "Terminal", "getTerminal", "Route", "getRoute", "Wrench", "getWrench", AttributeLayout.ATTRIBUTE_CODE, "getCode", "Screens", "getScreens", "Info", "getInfo", "Lines", "getLines", "Bug", "getBug", "Chats", "getChats", "XMark", "getXMark", "Book", "getBook", "Paperclip", "getPaperclip", "Eye", "getEye", "EyeOff", "getEyeOff", "Link", "getLink", "Share", "getShare", "Download", "getDownload", "External", "getExternal", "Home", "getHome", "More", "getMore", "Lock", "getLock", "Copy", "getCopy", "Quote", "getQuote", "Steer", "getSteer", "SelectText", "getSelectText", "Pin", "getPin", "Archive", "getArchive", "Star", "getStar", "Bookmark", "getBookmark", "Desktop", "getDesktop", "Shield", "getShield", "Hand", "getHand", "Sun", "getSun", "Mute", "getMute", "Sound", "getSound", "Stop", "getStop", "Play", "getPlay", "Exclaim", "getExclaim", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MikaIcons {
    public static final int $stable = 0;
    private static final ImageVector Alarm;
    private static final ImageVector Apps;
    private static final ImageVector Archive;
    private static final ImageVector Back;
    private static final ImageVector Bell;
    private static final ImageVector Book;
    private static final ImageVector Bookmark;
    private static final ImageVector Bug;
    private static final ImageVector Calendar;
    private static final ImageVector Camera;
    private static final ImageVector Chart;
    private static final ImageVector Chats;
    private static final ImageVector Check;
    private static final ImageVector Chevron;
    private static final ImageVector Clock;
    private static final ImageVector Close;
    private static final ImageVector Code;
    private static final ImageVector Copy;
    private static final ImageVector Desktop;
    private static final ImageVector Doc;
    private static final ImageVector Down;
    private static final ImageVector Download;
    private static final ImageVector Edit;
    private static final ImageVector Exclaim;
    private static final ImageVector External;
    private static final ImageVector Eye;
    private static final ImageVector EyeOff;
    private static final ImageVector Folder;
    private static final ImageVector Forward;
    private static final ImageVector Gear;
    private static final ImageVector Globe;
    private static final ImageVector Hand;
    private static final ImageVector Handset;
    private static final ImageVector HangUp;
    private static final ImageVector Heart;
    private static final ImageVector Home;
    public static final MikaIcons INSTANCE;
    private static final ImageVector Info;
    private static final ImageVector Key;
    private static final ImageVector Keyboard;
    private static final ImageVector Leaf;
    private static final ImageVector Lines;
    private static final ImageVector Link;
    private static final ImageVector ListChecks;
    private static final ImageVector ListPlus;
    private static final ImageVector Lock;
    private static final ImageVector Menu;
    private static final ImageVector Message;
    private static final ImageVector Mic;
    private static final ImageVector MicOff;
    private static final ImageVector Moon;
    private static final ImageVector More;
    private static final ImageVector Mute;
    private static final ImageVector New;
    private static final ImageVector Paperclip;
    private static final ImageVector Person;
    private static final ImageVector Phone;
    private static final ImageVector Photo;
    private static final ImageVector PhotoCamera;
    private static final ImageVector Pin;
    private static final ImageVector Play;
    private static final ImageVector Plus;
    private static final ImageVector Power;
    private static final ImageVector Quote;
    private static final ImageVector Refresh;
    private static final ImageVector Ripple;
    private static final ImageVector Route;
    private static final ImageVector Screens;
    private static final ImageVector Search;
    private static final ImageVector SelectText;
    private static final ImageVector Share;
    private static final ImageVector Shield;
    private static final ImageVector Sound;
    private static final ImageVector Spark;
    private static final ImageVector Star;
    private static final ImageVector Steer;
    private static final ImageVector Stop;
    private static final ImageVector Sun;
    private static final ImageVector Terminal;
    private static final ImageVector Trash;
    private static final ImageVector Up;
    private static final ImageVector Wrench;
    private static final ImageVector XMark;

    private MikaIcons() {
    }

    static /* synthetic */ ImageVector stroke$default(MikaIcons mikaIcons, String str, String[] strArr, float f, int i, Object obj) {
        if ((i & 4) != 0) {
            f = 1.7f;
        }
        return mikaIcons.stroke(str, strArr, f);
    }

    private final ImageVector stroke(String name, String[] paths, float width) {
        ImageVector.Builder builder = new ImageVector.Builder(name, MikaSize.INSTANCE.m9239getIconD9Ej5fM(), MikaSize.INSTANCE.m9239getIconD9Ej5fM(), 24.0f, 24.0f, 0L, 0, false, 224, null);
        int i = 0;
        for (int length = paths.length; i < length; length = length) {
            ImageVector.Builder.m4533addPathoIyEayM$default(builder, VectorKt.addPathNodes(paths[i]), 0, null, null, 0.0f, new SolidColor(Color.INSTANCE.m3868getBlack0d7_KjU(), null), 0.0f, width, StrokeCap.INSTANCE.m4196getRoundKaPHkGw(), StrokeJoin.INSTANCE.m4207getRoundLxFBmk8(), 0.0f, 0.0f, 0.0f, 0.0f, 15454, null);
            i++;
        }
        return builder.build();
    }

    private final ImageVector filled(String name, String... paths) {
        ImageVector.Builder builder = new ImageVector.Builder(name, MikaSize.INSTANCE.m9239getIconD9Ej5fM(), MikaSize.INSTANCE.m9239getIconD9Ej5fM(), 24.0f, 24.0f, 0L, 0, false, 224, null);
        int i = 0;
        for (int length = paths.length; i < length; length = length) {
            ImageVector.Builder.m4533addPathoIyEayM$default(builder, VectorKt.addPathNodes(paths[i]), 0, null, new SolidColor(Color.INSTANCE.m3868getBlack0d7_KjU(), null), 0.0f, null, 0.0f, 0.0f, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, 16374, null);
            i++;
        }
        return builder.build();
    }

    static {
        MikaIcons mikaIcons = new MikaIcons();
        INSTANCE = mikaIcons;
        Menu = stroke$default(mikaIcons, "menu", new String[]{"M4 7 h16 M4 12 h16 M4 17 h10"}, 0.0f, 4, null);
        New = stroke$default(mikaIcons, "new", new String[]{"M12 20 h8", "M16.5 3.5 a2.1 2.1 0 0 1 3 3 L7 19 l-4 1 l1 -4 z"}, 0.0f, 4, null);
        Edit = stroke$default(mikaIcons, "edit", new String[]{"M16.5 3.5 a2.1 2.1 0 0 1 3 3 L7 19 l-4 1 l1 -4 z", "M14.5 5.5 l4 4"}, 0.0f, 4, null);
        Back = stroke$default(mikaIcons, "back", new String[]{"M15 5 l-7 7 l7 7"}, 0.0f, 4, null);
        Forward = stroke$default(mikaIcons, "forward", new String[]{"M9 5 l7 7 l-7 7"}, 0.0f, 4, null);
        Chevron = mikaIcons.stroke("chevron", new String[]{"M9 6 l6 6 l-6 6"}, 2.0f);
        Plus = stroke$default(mikaIcons, "plus", new String[]{"M12 5 v14 M5 12 h14"}, 0.0f, 4, null);
        Up = mikaIcons.stroke("up", new String[]{"M12 19 V5 M6 11 l6 -6 l6 6"}, 2.2f);
        Down = mikaIcons.stroke("down", new String[]{"M12 5 V19 M6 13 l6 6 l6 -6"}, 2.2f);
        Check = mikaIcons.stroke("check", new String[]{"M5 12.5 l4.5 4.5 L19 7.5"}, 2.2f);
        Close = mikaIcons.stroke(AppAfterTask.CLOSE, new String[]{"M6 6 l12 12 M18 6 L6 18"}, 2.0f);
        ListChecks = stroke$default(mikaIcons, "list-checks", new String[]{"M3 17 l2 2 l4 -4", "M3 7 l2 2 l4 -4", "M13 6 h8 M13 12 h8 M13 18 h8"}, 0.0f, 4, null);
        ListPlus = stroke$default(mikaIcons, "list-plus", new String[]{"M11 12 H3 M16 6 H3 M16 18 H3", "M18 9 v6 M21 12 h-6"}, 0.0f, 4, null);
        Power = stroke$default(mikaIcons, "power", new String[]{"M12 3 v8", "M18.36 6.64 a8 8 0 1 1 -12.73 0"}, 0.0f, 4, null);
        Search = stroke$default(mikaIcons, "search", new String[]{"M4 11 a7 7 0 1 0 14 0 a7 7 0 1 0 -14 0", "M20 20 l-4 -4"}, 0.0f, 4, null);
        Refresh = stroke$default(mikaIcons, "refresh", new String[]{"M19.5 12 a7.5 7.5 0 1 1 -2.2 -5.3", "M19.5 4.5 v4 h-4"}, 0.0f, 4, null);
        Trash = stroke$default(mikaIcons, "trash", new String[]{"M4 7 h16 M9 7 V4.5 h6 V7", "M6.5 7 l1 13 h9 l1 -13"}, 0.0f, 4, null);
        Mic = stroke$default(mikaIcons, "mic", new String[]{"M9 6 a3 3 0 0 1 6 0 v5 a3 3 0 0 1 -6 0 z", "M5 11 a7 7 0 0 0 14 0", "M12 18 v3"}, 0.0f, 4, null);
        MicOff = stroke$default(mikaIcons, "mic-off", new String[]{"M9 6 a3 3 0 0 1 6 0 v5 a3 3 0 0 1 -6 0 z", "M5 11 a7 7 0 0 0 14 0", "M12 18 v3", "M4 4 l16 16"}, 0.0f, 4, null);
        HangUp = stroke$default(mikaIcons, "hang-up", new String[]{"M3.5 14.5 c0 -3 3.8 -5.5 8.5 -5.5 s8.5 2.5 8.5 5.5 l-0.3 1.3 a1 1 0 0 1 -1.2 0.7 l-3 -0.8 a1 1 0 0 1 -0.7 -1 v-1.6 c-2.1 -0.7 -4.5 -0.7 -6.6 0 v1.6 a1 1 0 0 1 -0.7 1 l-3 0.8 a1 1 0 0 1 -1.2 -0.7 z"}, 0.0f, 4, null);
        Keyboard = stroke$default(mikaIcons, "keyboard", new String[]{"M5.5 6 h13 a2.5 2.5 0 0 1 2.5 2.5 v7 a2.5 2.5 0 0 1 -2.5 2.5 h-13 a2.5 2.5 0 0 1 -2.5 -2.5 v-7 a2.5 2.5 0 0 1 2.5 -2.5 z", "M7 10 h.01 M10.3 10 h.01 M13.7 10 h.01 M17 10 h.01 M8 14.5 h8"}, 0.0f, 4, null);
        Leaf = stroke$default(mikaIcons, "leaf", new String[]{"M5 19 c0 -8 5 -13 14 -14 c0 9 -5 14 -13 14", "M5 19 l7 -7"}, 0.0f, 4, null);
        Apps = stroke$default(mikaIcons, "apps", new String[]{"M5.8 4 h2.9 a1.8 1.8 0 0 1 1.8 1.8 v2.9 a1.8 1.8 0 0 1 -1.8 1.8 h-2.9 a1.8 1.8 0 0 1 -1.8 -1.8 v-2.9 a1.8 1.8 0 0 1 1.8 -1.8 z", "M15.3 4 h2.9 a1.8 1.8 0 0 1 1.8 1.8 v2.9 a1.8 1.8 0 0 1 -1.8 1.8 h-2.9 a1.8 1.8 0 0 1 -1.8 -1.8 v-2.9 a1.8 1.8 0 0 1 1.8 -1.8 z", "M5.8 13.5 h2.9 a1.8 1.8 0 0 1 1.8 1.8 v2.9 a1.8 1.8 0 0 1 -1.8 1.8 h-2.9 a1.8 1.8 0 0 1 -1.8 -1.8 v-2.9 a1.8 1.8 0 0 1 1.8 -1.8 z", "M15.3 13.5 h2.9 a1.8 1.8 0 0 1 1.8 1.8 v2.9 a1.8 1.8 0 0 1 -1.8 1.8 h-2.9 a1.8 1.8 0 0 1 -1.8 -1.8 v-2.9 a1.8 1.8 0 0 1 1.8 -1.8 z"}, 0.0f, 4, null);
        Globe = stroke$default(mikaIcons, "globe", new String[]{"M3 12 a9 9 0 1 0 18 0 a9 9 0 1 0 -18 0", "M3 12 h18 M12 3 c2.5 2.6 3.8 5.6 3.8 9 s-1.3 6.4 -3.8 9 c-2.5 -2.6 -3.8 -5.6 -3.8 -9 s1.3 -6.4 3.8 -9 z"}, 0.0f, 4, null);
        Doc = stroke$default(mikaIcons, "doc", new String[]{"M14 3 H7 a2 2 0 0 0 -2 2 v14 a2 2 0 0 0 2 2 h10 a2 2 0 0 0 2 -2 V8 z", "M14 3 v5 h5 M9 13 h6 M9 17 h4"}, 0.0f, 4, null);
        Folder = stroke$default(mikaIcons, "folder", new String[]{"M3.5 6.5 a2 2 0 0 1 2 -2 h4 l2 2.5 h7 a2 2 0 0 1 2 2 v8.5 a2 2 0 0 1 -2 2 h-13 a2 2 0 0 1 -2 -2 z"}, 0.0f, 4, null);
        Chart = stroke$default(mikaIcons, "chart", new String[]{"M4 20 h16", "M7 16 v-4 M12 16 V6 M17 16 v-7"}, 0.0f, 4, null);
        Clock = stroke$default(mikaIcons, "clock", new String[]{"M3 12 a9 9 0 1 0 18 0 a9 9 0 1 0 -18 0", "M12 7 v5 l3 2"}, 0.0f, 4, null);
        Calendar = stroke$default(mikaIcons, "calendar", new String[]{"M5 5.5 h14 a2 2 0 0 1 2 2 v12 a2 2 0 0 1 -2 2 H5 a2 2 0 0 1 -2 -2 v-12 a2 2 0 0 1 2 -2 z", "M3 10.5 h18 M8 3.5 v4 M16 3.5 v4"}, 0.0f, 4, null);
        Alarm = stroke$default(mikaIcons, NotificationCompat.CATEGORY_ALARM, new String[]{"M5 13 a7 7 0 1 0 14 0 a7 7 0 1 0 -14 0", "M12 10 v3 l2 1.5 M5 4 L2.5 6.5 M19 4 l2.5 2.5"}, 0.0f, 4, null);
        Message = stroke$default(mikaIcons, "message", new String[]{"M21 12 a8 8 0 0 1 -11.6 7.1 L4 20 l1 -4.6 A8 8 0 1 1 21 12 z"}, 0.0f, 4, null);
        Person = stroke$default(mikaIcons, "person", new String[]{"M8.5 8 a3.5 3.5 0 1 0 7 0 a3.5 3.5 0 1 0 -7 0", "M4.5 20 a7.5 7.5 0 0 1 15 0"}, 0.0f, 4, null);
        Heart = stroke$default(mikaIcons, "heart", new String[]{"M12 20.5 s-8 -4.6 -8 -10.4 A4.6 4.6 0 0 1 12 7 a4.6 4.6 0 0 1 8 3.1 c0 5.8 -8 10.4 -8 10.4 z"}, 0.0f, 4, null);
        Gear = stroke$default(mikaIcons, "gear", new String[]{"M9 12 a3 3 0 1 0 6 0 a3 3 0 1 0 -6 0", "M19.4 15 a1.7 1.7 0 0 0 0.3 1.8 l0.1 0.1 a2 2 0 1 1 -2.8 2.8 l-0.1 -0.1 a1.7 1.7 0 0 0 -1.8 -0.3 a1.7 1.7 0 0 0 -1 1.5 V21 a2 2 0 1 1 -4 0 v-0.1 a1.7 1.7 0 0 0 -1.1 -1.6 a1.7 1.7 0 0 0 -1.8 0.3 l-0.1 0.1 a2 2 0 1 1 -2.8 -2.8 l0.1 -0.1 a1.7 1.7 0 0 0 0.3 -1.8 a1.7 1.7 0 0 0 -1.5 -1 H3 a2 2 0 1 1 0 -4 h0.1 a1.7 1.7 0 0 0 1.6 -1.1 a1.7 1.7 0 0 0 -0.3 -1.8 l-0.1 -0.1 a2 2 0 1 1 2.8 -2.8 l0.1 0.1 a1.7 1.7 0 0 0 1.8 0.3 H9 a1.7 1.7 0 0 0 1 -1.5 V3 a2 2 0 1 1 4 0 v0.1 a1.7 1.7 0 0 0 1 1.5 a1.7 1.7 0 0 0 1.8 -0.3 l0.1 -0.1 a2 2 0 1 1 2.8 2.8 l-0.1 0.1 a1.7 1.7 0 0 0 -0.3 1.8 V9 a1.7 1.7 0 0 0 1.5 1 H21 a2 2 0 1 1 0 4 h-0.1 a1.7 1.7 0 0 0 -1.5 1 z"}, 0.0f, 4, null);
        Spark = stroke$default(mikaIcons, "spark", new String[]{"M12 3 l1.9 5.6 L19.5 10.5 L13.9 12.4 L12 18 l-1.9 -5.6 L4.5 10.5 l5.6 -1.9 z", "M19 17 l0.7 2 l2 0.7 l-2 0.7 L19 22.4 l-0.7 -2 l-2 -0.7 l2 -0.7 z"}, 0.0f, 4, null);
        PhotoCamera = stroke$default(mikaIcons, "photo-camera", new String[]{"M4 8 h3 l2 -2.5 h6 l2 2.5 h3 v11 H4 z", "M8.4 13 a3.6 3.6 0 1 0 7.2 0 a3.6 3.6 0 1 0 -7.2 0"}, 0.0f, 4, null);
        Photo = stroke$default(mikaIcons, "photo", new String[]{"M6 4.5 h12 a2.5 2.5 0 0 1 2.5 2.5 v10 a2.5 2.5 0 0 1 -2.5 2.5 h-12 a2.5 2.5 0 0 1 -2.5 -2.5 v-10 a2.5 2.5 0 0 1 2.5 -2.5 z", "M7.4 10 a1.6 1.6 0 1 0 3.2 0 a1.6 1.6 0 1 0 -3.2 0", "M20.5 16 l-5 -5 l-8 8.5"}, 0.0f, 4, null);
        Camera = stroke$default(mikaIcons, AttachFilesProvider.CAMERA, new String[]{"M6 4 h12 a3 3 0 0 1 3 3 v10 a3 3 0 0 1 -3 3 h-12 a3 3 0 0 1 -3 -3 v-10 a3 3 0 0 1 3 -3 z", "M3 9 h18 M8 4 v5", "M9.4 14.5 a2.6 2.6 0 1 0 5.2 0 a2.6 2.6 0 1 0 -5.2 0"}, 0.0f, 4, null);
        Phone = stroke$default(mikaIcons, "phone", new String[]{"M9 2.5 h6 a2.5 2.5 0 0 1 2.5 2.5 v14 a2.5 2.5 0 0 1 -2.5 2.5 h-6 a2.5 2.5 0 0 1 -2.5 -2.5 v-14 a2.5 2.5 0 0 1 2.5 -2.5 z", "M11 18.5 h2"}, 0.0f, 4, null);
        Handset = stroke$default(mikaIcons, "handset", new String[]{"M6.39 5.17 A9.1 9.1 0 0 1 18.82 17.6 A2.5 2.5 0 0 1 16.32 13.27 A4.1 4.1 0 0 0 10.72 7.67 A2.5 2.5 0 0 1 6.39 5.17 Z"}, 0.0f, 4, null);
        Moon = stroke$default(mikaIcons, "moon", new String[]{"M20 14.5 A8 8 0 0 1 9.5 4 a8 8 0 1 0 10.5 10.5 z"}, 0.0f, 4, null);
        Ripple = stroke$default(mikaIcons, "ripple", new String[]{"M11.4 12 a0.6 0.6 0 1 0 1.2 0 a0.6 0.6 0 1 0 -1.2 0", "M8.6 8.6 a4.8 4.8 0 0 0 0 6.8 M15.4 8.6 a4.8 4.8 0 0 1 0 6.8", "M5.6 5.6 a9 9 0 0 0 0 12.8 M18.4 5.6 a9 9 0 0 1 0 12.8"}, 0.0f, 4, null);
        Bell = stroke$default(mikaIcons, "bell", new String[]{"M18 16 V11 a6 6 0 1 0 -12 0 v5 l-2 2 h16 z M10 20.5 a2 2 0 0 0 4 0"}, 0.0f, 4, null);
        Key = stroke$default(mikaIcons, "key", new String[]{"M4 15 a4 4 0 1 0 8 0 a4 4 0 1 0 -8 0", "M10.8 12.2 L20 3 M17 6 l3 3 M14.5 8.5 l2 2"}, 0.0f, 4, null);
        Terminal = stroke$default(mikaIcons, "terminal", new String[]{"M5.5 4 h13 a2.5 2.5 0 0 1 2.5 2.5 v11 a2.5 2.5 0 0 1 -2.5 2.5 h-13 a2.5 2.5 0 0 1 -2.5 -2.5 v-11 a2.5 2.5 0 0 1 2.5 -2.5 z", "M7 9 l3 3 l-3 3 M13 15 h4"}, 0.0f, 4, null);
        Route = stroke$default(mikaIcons, "route", new String[]{"M3.5 18 a2.5 2.5 0 1 0 5 0 a2.5 2.5 0 1 0 -5 0", "M15.5 6 a2.5 2.5 0 1 0 5 0 a2.5 2.5 0 1 0 -5 0", "M8.5 18 H15 a3 3 0 0 0 0 -6 H9 a3 3 0 0 1 0 -6 h6.5"}, 0.0f, 4, null);
        Wrench = stroke$default(mikaIcons, "wrench", new String[]{"M14.7 6.3 a4 4 0 0 0 -5.4 5.4 L3.5 17.5 l3 3 l5.8 -5.8 a4 4 0 0 0 5.4 -5.4 l-2.6 2.6 l-2.4 -0.6 l-0.6 -2.4 z"}, 0.0f, 4, null);
        Code = stroke$default(mikaIcons, "code", new String[]{"M8 7 l-5 5 l5 5 M16 7 l5 5 l-5 5"}, 0.0f, 4, null);
        Screens = stroke$default(mikaIcons, "screens", new String[]{"M3.5 5.5 h13 a1.5 1.5 0 0 1 1.5 1.5 v7 a1.5 1.5 0 0 1 -1.5 1.5 h-13 a1.5 1.5 0 0 1 -1.5 -1.5 v-7 a1.5 1.5 0 0 1 1.5 -1.5 z", "M7.5 19 h9 M12 15.5 v3", "M19.5 8.5 h1 a1.5 1.5 0 0 1 1.5 1.5 v7 a1.5 1.5 0 0 1 -1.5 1.5 h-1"}, 0.0f, 4, null);
        Info = stroke$default(mikaIcons, "info", new String[]{"M3 12 a9 9 0 1 0 18 0 a9 9 0 1 0 -18 0", "M12 11 v5.5 M12 7.8 v0.2"}, 0.0f, 4, null);
        Lines = mikaIcons.stroke("lines", new String[]{"M9 7 h11 M9 12 h11 M9 17 h11", "M4.5 7 h0.01 M4.5 12 h0.01 M4.5 17 h0.01"}, 2.0f);
        Bug = stroke$default(mikaIcons, "bug", new String[]{"M8 9 h8 v6 a4 4 0 0 1 -8 0 z", "M9 9 a3 3 0 0 1 6 0 M4 13 h4 M16 13 h4 M5 8 l3 2 M19 8 l-3 2 M5 19 l3 -2 M19 19 l-3 -2"}, 0.0f, 4, null);
        Chats = stroke$default(mikaIcons, "chats", new String[]{"M9.5 5 C5.9 5 3 7.4 3 10.4 c0 1.7 0.9 3.2 2.4 4.2 L5 17 l2.6 -1.4 c0.6 0.2 1.2 0.3 1.9 0.3", "M21 14.5 c0 -2.6 -2.5 -4.7 -5.6 -4.7 s-5.6 2.1 -5.6 4.7 s2.5 4.7 5.6 4.7 c0.6 0 1.2 -0.1 1.7 -0.2 L19.5 20 l-0.4 -2 c1.2 -0.9 1.9 -2.1 1.9 -3.5 z"}, 0.0f, 4, null);
        XMark = stroke$default(mikaIcons, "x-mark", new String[]{"M4.5 4.5 l15 15 M19.5 4.5 l-6.2 6.9 M10.7 13.6 L4.5 19.5"}, 0.0f, 4, null);
        Book = stroke$default(mikaIcons, "book", new String[]{"M5 4.5 h6 a2 2 0 0 1 2 2 V20 a1.5 1.5 0 0 0 -1.5 -1.5 H5 z", "M19 4.5 h-6 M19 4.5 v14 h-5.5"}, 0.0f, 4, null);
        Paperclip = stroke$default(mikaIcons, "paperclip", new String[]{"M21 11.5 l-8.5 8.5 a5.4 5.4 0 0 1 -7.6 -7.6 L13.4 4 a3.6 3.6 0 0 1 5.1 5.1 L10 17.6 a1.8 1.8 0 0 1 -2.6 -2.6 L15.3 7"}, 0.0f, 4, null);
        Eye = stroke$default(mikaIcons, "eye", new String[]{"M2 12 s3.6 -7 10 -7 s10 7 10 7 s-3.6 7 -10 7 S2 12 2 12 z", "M9 12 a3 3 0 1 0 6 0 a3 3 0 1 0 -6 0"}, 0.0f, 4, null);
        EyeOff = stroke$default(mikaIcons, "eye-off", new String[]{"M2 12 s3.6 -7 10 -7 s10 7 10 7 s-3.6 7 -10 7 S2 12 2 12 z", "M9 12 a3 3 0 1 0 6 0 a3 3 0 1 0 -6 0", "M4 4 L20 20"}, 0.0f, 4, null);
        Link = stroke$default(mikaIcons, "link", new String[]{"M10 14 a4.5 4.5 0 0 0 6.4 0 l3 -3 a4.5 4.5 0 0 0 -6.4 -6.4 L12 5.6 M14 10 a4.5 4.5 0 0 0 -6.4 0 l-3 3 a4.5 4.5 0 0 0 6.4 6.4 l1 -1"}, 0.0f, 4, null);
        Share = stroke$default(mikaIcons, "share", new String[]{"M12 15 V3.5 M7.5 8 L12 3.5 L16.5 8", "M8 11 H6 v9 h12 v-9 h-2"}, 0.0f, 4, null);
        Download = stroke$default(mikaIcons, "download", new String[]{"M12 4 v11", "M7 10.5 l5 5 l5 -5", "M5 19.5 h14"}, 0.0f, 4, null);
        External = stroke$default(mikaIcons, "external", new String[]{"M14 4 h6 v6 M20 4 l-9 9", "M18 14 v5 a1 1 0 0 1 -1 1 H5 a1 1 0 0 1 -1 -1 V7 a1 1 0 0 1 1 -1 h5"}, 0.0f, 4, null);
        Home = stroke$default(mikaIcons, "home", new String[]{"M4 11 l8 -6.5 l8 6.5 M6.5 9.5 V19 h11 V9.5"}, 0.0f, 4, null);
        More = stroke$default(mikaIcons, "more", new String[]{"M4.7 12 a1.3 1.3 0 1 0 2.6 0 a1.3 1.3 0 1 0 -2.6 0", "M10.7 12 a1.3 1.3 0 1 0 2.6 0 a1.3 1.3 0 1 0 -2.6 0", "M16.7 12 a1.3 1.3 0 1 0 2.6 0 a1.3 1.3 0 1 0 -2.6 0"}, 0.0f, 4, null);
        Lock = mikaIcons.stroke("lock", new String[]{"M7.5 10.5 h9 a2 2 0 0 1 2 2 v5 a2 2 0 0 1 -2 2 h-9 a2 2 0 0 1 -2 -2 v-5 a2 2 0 0 1 2 -2 z", "M8.5 10.5 V8 a3.5 3.5 0 0 1 7 0 v2.5"}, 2.2f);
        Copy = stroke$default(mikaIcons, "copy", new String[]{"M10 8 h7 a2 2 0 0 1 2 2 v7 a2 2 0 0 1 -2 2 h-7 a2 2 0 0 1 -2 -2 v-7 a2 2 0 0 1 2 -2 z", "M5 15 V6 a1 1 0 0 1 1 -1 h9"}, 0.0f, 4, null);
        Quote = stroke$default(mikaIcons, "quote", new String[]{"M9.5 6.5 L4.5 11.5 l5 5", "M4.5 11.5 h9 a5.5 5.5 0 0 1 5.5 5.5 v1"}, 0.0f, 4, null);
        Steer = stroke$default(mikaIcons, "steer", new String[]{"M15 4 l5 5 -5 5", "M20 9 H10 a6 6 0 0 0 -6 6 v5"}, 0.0f, 4, null);
        SelectText = stroke$default(mikaIcons, "select-text", new String[]{"M9 4.5 h6 M9 19.5 h6 M12 4.5 v15"}, 0.0f, 4, null);
        Pin = stroke$default(mikaIcons, "pin", new String[]{"M9 3.5 h6 M10 3.5 v5.5 l-3 3.5 h10 l-3 -3.5 V3.5", "M12 12.5 V20.5"}, 0.0f, 4, null);
        Archive = stroke$default(mikaIcons, "archive", new String[]{"M4 7 h16 v3 h-16 z", "M6 10 v9 a1 1 0 0 0 1 1 h10 a1 1 0 0 0 1 -1 v-9", "M10 14 h4"}, 0.0f, 4, null);
        Star = stroke$default(mikaIcons, "star", new String[]{"M12 4.5 l2.3 4.7 l5.2 0.8 l-3.8 3.6 l0.9 5.1 L12 16.3 l-4.6 2.4 l0.9 -5.1 L4.5 10 l5.2 -0.8 z"}, 0.0f, 4, null);
        Bookmark = stroke$default(mikaIcons, "bookmark", new String[]{"M7 4.5 h10 v15 l-5 -3.5 l-5 3.5 z"}, 0.0f, 4, null);
        Desktop = stroke$default(mikaIcons, "desktop", new String[]{"M5 5 h14 a1.5 1.5 0 0 1 1.5 1.5 v8 a1.5 1.5 0 0 1 -1.5 1.5 H5 a1.5 1.5 0 0 1 -1.5 -1.5 v-8 A1.5 1.5 0 0 1 5 5 z", "M9 20 h6 M12 16 v4"}, 0.0f, 4, null);
        Shield = stroke$default(mikaIcons, "shield", new String[]{"M12 3 l7.5 3 v5.5 c0 4.6 -3.2 8.4 -7.5 9.5 c-4.3 -1.1 -7.5 -4.9 -7.5 -9.5 V6 z"}, 0.0f, 4, null);
        Hand = stroke$default(mikaIcons, "hand", new String[]{"M8.4 12 V5.4 a1.44 1.44 0 0 1 2.88 0 V10.8 m0 -5.4 v-1.2 a1.44 1.44 0 0 1 2.88 0 V10.8 m0 -4.2 a1.44 1.44 0 0 1 2.88 0 V14.4 a6 6 0 0 1 -6 6 h-0.6 a5.4 5.4 0 0 1 -4.32 -2.16 L4.2 15 a1.56 1.56 0 0 1 2.4 -1.92 L8.4 14.4"}, 0.0f, 4, null);
        Sun = stroke$default(mikaIcons, LocalePreferences.FirstDayOfWeek.SUNDAY, new String[]{"M8.4 12 a3.6 3.6 0 1 0 7.2 0 a3.6 3.6 0 1 0 -7.2 0", "M12 3 v1.8 M12 19.2 v1.8 M3 12 H4.8 M19.2 12 h1.8 M5.64 5.64 l1.2 1.2 M17.16 17.16 l1.2 1.2 M5.64 18.36 l1.2 -1.2 M17.16 6.84 l1.2 -1.2"}, 0.0f, 4, null);
        Mute = stroke$default(mikaIcons, "mute", new String[]{"M4.2 9.6 h3.6 l4.8 -3.6 v12 l-4.8 -3.6 h-3.6 z", "M16.8 9.6 l4.8 4.8 M21.6 9.6 l-4.8 4.8"}, 0.0f, 4, null);
        Sound = stroke$default(mikaIcons, "sound", new String[]{"M4.2 9.6 h3.6 l4.8 -3.6 v12 l-4.8 -3.6 h-3.6 z", "M16.2 8.4 a5.1 5.1 0 0 1 0 7.2 M19.2 5.4 a9.2 9.2 0 0 1 0 13.2"}, 0.0f, 4, null);
        Stop = mikaIcons.filled("stop", "M8.28 6 h7.44 a2.28 2.28 0 0 1 2.28 2.28 v7.44 a2.28 2.28 0 0 1 -2.28 2.28 H8.28 A2.28 2.28 0 0 1 6 15.72 V8.28 A2.28 2.28 0 0 1 8.28 6 z");
        Play = mikaIcons.filled("play", "M8 5 v14 l11 -7 z");
        Exclaim = mikaIcons.filled("exclaim", "M12 4.5 a1.5 1.5 0 0 1 1.5 1.5 v7.5 a1.5 1.5 0 0 1 -3 0 V6 A1.5 1.5 0 0 1 12 4.5 z", "M10.2 18.72 a1.8 1.8 0 1 0 3.6 0 a1.8 1.8 0 1 0 -3.6 0");
    }

    public final ImageVector getMenu() {
        return Menu;
    }

    public final ImageVector getNew() {
        return New;
    }

    public final ImageVector getEdit() {
        return Edit;
    }

    public final ImageVector getBack() {
        return Back;
    }

    public final ImageVector getForward() {
        return Forward;
    }

    public final ImageVector getChevron() {
        return Chevron;
    }

    public final ImageVector getPlus() {
        return Plus;
    }

    public final ImageVector getUp() {
        return Up;
    }

    public final ImageVector getDown() {
        return Down;
    }

    public final ImageVector getCheck() {
        return Check;
    }

    public final ImageVector getClose() {
        return Close;
    }

    public final ImageVector getListChecks() {
        return ListChecks;
    }

    public final ImageVector getListPlus() {
        return ListPlus;
    }

    public final ImageVector getPower() {
        return Power;
    }

    public final ImageVector getSearch() {
        return Search;
    }

    public final ImageVector getRefresh() {
        return Refresh;
    }

    public final ImageVector getTrash() {
        return Trash;
    }

    public final ImageVector getMic() {
        return Mic;
    }

    public final ImageVector getMicOff() {
        return MicOff;
    }

    public final ImageVector getHangUp() {
        return HangUp;
    }

    public final ImageVector getKeyboard() {
        return Keyboard;
    }

    public final ImageVector getLeaf() {
        return Leaf;
    }

    public final ImageVector getApps() {
        return Apps;
    }

    public final ImageVector getGlobe() {
        return Globe;
    }

    public final ImageVector getDoc() {
        return Doc;
    }

    public final ImageVector getFolder() {
        return Folder;
    }

    public final ImageVector getChart() {
        return Chart;
    }

    public final ImageVector getClock() {
        return Clock;
    }

    public final ImageVector getCalendar() {
        return Calendar;
    }

    public final ImageVector getAlarm() {
        return Alarm;
    }

    public final ImageVector getMessage() {
        return Message;
    }

    public final ImageVector getPerson() {
        return Person;
    }

    public final ImageVector getHeart() {
        return Heart;
    }

    public final ImageVector getGear() {
        return Gear;
    }

    public final ImageVector getSpark() {
        return Spark;
    }

    public final ImageVector getPhotoCamera() {
        return PhotoCamera;
    }

    public final ImageVector getPhoto() {
        return Photo;
    }

    public final ImageVector getCamera() {
        return Camera;
    }

    public final ImageVector getPhone() {
        return Phone;
    }

    public final ImageVector getHandset() {
        return Handset;
    }

    public final ImageVector getMoon() {
        return Moon;
    }

    public final ImageVector getRipple() {
        return Ripple;
    }

    public final ImageVector getBell() {
        return Bell;
    }

    public final ImageVector getKey() {
        return Key;
    }

    public final ImageVector getTerminal() {
        return Terminal;
    }

    public final ImageVector getRoute() {
        return Route;
    }

    public final ImageVector getWrench() {
        return Wrench;
    }

    public final ImageVector getCode() {
        return Code;
    }

    public final ImageVector getScreens() {
        return Screens;
    }

    public final ImageVector getInfo() {
        return Info;
    }

    public final ImageVector getLines() {
        return Lines;
    }

    public final ImageVector getBug() {
        return Bug;
    }

    public final ImageVector getChats() {
        return Chats;
    }

    public final ImageVector getXMark() {
        return XMark;
    }

    public final ImageVector getBook() {
        return Book;
    }

    public final ImageVector getPaperclip() {
        return Paperclip;
    }

    public final ImageVector getEye() {
        return Eye;
    }

    public final ImageVector getEyeOff() {
        return EyeOff;
    }

    public final ImageVector getLink() {
        return Link;
    }

    public final ImageVector getShare() {
        return Share;
    }

    public final ImageVector getDownload() {
        return Download;
    }

    public final ImageVector getExternal() {
        return External;
    }

    public final ImageVector getHome() {
        return Home;
    }

    public final ImageVector getMore() {
        return More;
    }

    public final ImageVector getLock() {
        return Lock;
    }

    public final ImageVector getCopy() {
        return Copy;
    }

    public final ImageVector getQuote() {
        return Quote;
    }

    public final ImageVector getSteer() {
        return Steer;
    }

    public final ImageVector getSelectText() {
        return SelectText;
    }

    public final ImageVector getPin() {
        return Pin;
    }

    public final ImageVector getArchive() {
        return Archive;
    }

    public final ImageVector getStar() {
        return Star;
    }

    public final ImageVector getBookmark() {
        return Bookmark;
    }

    public final ImageVector getDesktop() {
        return Desktop;
    }

    public final ImageVector getShield() {
        return Shield;
    }

    public final ImageVector getHand() {
        return Hand;
    }

    public final ImageVector getSun() {
        return Sun;
    }

    public final ImageVector getMute() {
        return Mute;
    }

    public final ImageVector getSound() {
        return Sound;
    }

    public final ImageVector getStop() {
        return Stop;
    }

    public final ImageVector getPlay() {
        return Play;
    }

    public final ImageVector getExclaim() {
        return Exclaim;
    }
}
