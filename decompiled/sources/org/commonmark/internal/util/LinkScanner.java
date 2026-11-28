package org.commonmark.internal.util;

import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.settings.SkinSpec;
import kotlin.text.Typography;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.commonmark.parser.beta.Scanner;

/* JADX INFO: loaded from: classes5.dex */
public class LinkScanner {
    private static boolean isEscapable(char c) {
        switch (c) {
            case '!':
            case '\"':
            case '#':
            case '$':
            case '%':
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
            case '\'':
            case '(':
            case ')':
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
            case ',':
            case '-':
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return true;
            default:
                switch (c) {
                    case ':':
                    case ';':
                    case '<':
                    case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    case '>':
                    case '?':
                    case '@':
                        return true;
                    default:
                        switch (c) {
                            case '[':
                            case SkinSpec.MAX_SCRIM /* 92 */:
                            case ']':
                            case '^':
                            case '_':
                            case TarConstants.SPARSELEN_GNU /* 96 */:
                                return true;
                            default:
                                switch (c) {
                                    case '{':
                                    case '|':
                                    case '}':
                                    case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                                        return true;
                                    default:
                                        return false;
                                }
                        }
                }
        }
    }

    public static boolean scanLinkLabelContent(Scanner scanner) {
        while (scanner.hasNext()) {
            switch (scanner.peek()) {
                case '[':
                    return false;
                case SkinSpec.MAX_SCRIM /* 92 */:
                    scanner.next();
                    if (isEscapable(scanner.peek())) {
                        scanner.next();
                    }
                    break;
                case ']':
                    return true;
                default:
                    scanner.next();
                    break;
            }
        }
        return true;
    }

    public static boolean scanLinkDestination(Scanner scanner) {
        char cPeek;
        if (!scanner.hasNext()) {
            return false;
        }
        if (scanner.next(Typography.less)) {
            while (scanner.hasNext() && (cPeek = scanner.peek()) != '\n' && cPeek != '<') {
                if (cPeek == '>') {
                    scanner.next();
                    return true;
                }
                if (cPeek == '\\') {
                    scanner.next();
                    if (isEscapable(scanner.peek())) {
                        scanner.next();
                    }
                } else {
                    scanner.next();
                }
            }
            return false;
        }
        return scanLinkDestinationWithBalancedParens(scanner);
    }

    public static boolean scanLinkTitle(Scanner scanner) {
        if (!scanner.hasNext()) {
            return false;
        }
        char cPeek = scanner.peek();
        char c = '\"';
        if (cPeek != '\"') {
            c = '\'';
            if (cPeek != '\'') {
                if (cPeek != '(') {
                    return false;
                }
                c = ')';
            }
        }
        scanner.next();
        if (!scanLinkTitleContent(scanner, c) || !scanner.hasNext()) {
            return false;
        }
        scanner.next();
        return true;
    }

    public static boolean scanLinkTitleContent(Scanner scanner, char c) {
        while (scanner.hasNext()) {
            char cPeek = scanner.peek();
            if (cPeek == '\\') {
                scanner.next();
                if (isEscapable(scanner.peek())) {
                    scanner.next();
                }
            } else {
                if (cPeek == c) {
                    return true;
                }
                if (c == ')' && cPeek == '(') {
                    return false;
                }
                scanner.next();
            }
        }
        return true;
    }

    private static boolean scanLinkDestinationWithBalancedParens(Scanner scanner) {
        int i = 0;
        boolean z = true;
        while (scanner.hasNext()) {
            char cPeek = scanner.peek();
            if (cPeek == ' ') {
                return !z;
            }
            if (cPeek == '\\') {
                scanner.next();
                if (isEscapable(scanner.peek())) {
                    scanner.next();
                }
            } else if (cPeek == '(') {
                i++;
                if (i > 32) {
                    return false;
                }
                scanner.next();
            } else if (cPeek != ')') {
                if (Character.isISOControl(cPeek)) {
                    return !z;
                }
                scanner.next();
            } else {
                if (i == 0) {
                    return true;
                }
                i--;
                scanner.next();
            }
            z = false;
        }
        return true;
    }
}
