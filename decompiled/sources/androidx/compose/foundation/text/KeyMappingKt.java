package androidx.compose.foundation.text;

import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: KeyMapping.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u001a\u001c\u0010\u0004\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\t"}, d2 = {"defaultKeyMapping", "Landroidx/compose/foundation/text/KeyMapping;", "getDefaultKeyMapping", "()Landroidx/compose/foundation/text/KeyMapping;", "commonKeyMapping", "shortcutModifier", "Lkotlin/Function1;", "Landroidx/compose/ui/input/key/KeyEvent;", "", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class KeyMappingKt {
    private static final KeyMapping defaultKeyMapping;

    public static final KeyMapping commonKeyMapping(final Function1<? super KeyEvent, Boolean> function1) {
        return new KeyMapping() { // from class: androidx.compose.foundation.text.KeyMappingKt.commonKeyMapping.1
            @Override // androidx.compose.foundation.text.KeyMapping
            /* JADX INFO: renamed from: map-ZmokQxo */
            public KeyCommand mo999mapZmokQxo(android.view.KeyEvent event) {
                if (function1.invoke(KeyEvent.m4890boximpl(event)).booleanValue() && KeyEvent_androidKt.m4913isShiftPressedZmokQxo(event)) {
                    if (Key.m4599equalsimpl0(KeyEvent_androidKt.m4907getKeyZmokQxo(event), MappedKeys.INSTANCE.m1053getZEK5gGoQ())) {
                        return KeyCommand.REDO;
                    }
                    return null;
                }
                if (function1.invoke(KeyEvent.m4890boximpl(event)).booleanValue()) {
                    long jM4907getKeyZmokQxo = KeyEvent_androidKt.m4907getKeyZmokQxo(event);
                    if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo, MappedKeys.INSTANCE.m1033getCEK5gGoQ()) ? true : Key.m4599equalsimpl0(jM4907getKeyZmokQxo, MappedKeys.INSTANCE.m1043getInsertEK5gGoQ())) {
                        return KeyCommand.COPY;
                    }
                    if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo, MappedKeys.INSTANCE.m1050getVEK5gGoQ())) {
                        return KeyCommand.PASTE;
                    }
                    if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo, MappedKeys.INSTANCE.m1051getXEK5gGoQ())) {
                        return KeyCommand.CUT;
                    }
                    if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo, MappedKeys.INSTANCE.m1030getAEK5gGoQ())) {
                        return KeyCommand.SELECT_ALL;
                    }
                    if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo, MappedKeys.INSTANCE.m1052getYEK5gGoQ())) {
                        return KeyCommand.REDO;
                    }
                    if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo, MappedKeys.INSTANCE.m1053getZEK5gGoQ())) {
                        return KeyCommand.UNDO;
                    }
                    return null;
                }
                if (KeyEvent_androidKt.m4911isCtrlPressedZmokQxo(event)) {
                    return null;
                }
                if (KeyEvent_androidKt.m4913isShiftPressedZmokQxo(event)) {
                    long jM4907getKeyZmokQxo2 = KeyEvent_androidKt.m4907getKeyZmokQxo(event);
                    if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo2, MappedKeys.INSTANCE.m1038getDirectionLeftEK5gGoQ())) {
                        return KeyCommand.SELECT_LEFT_CHAR;
                    }
                    if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo2, MappedKeys.INSTANCE.m1039getDirectionRightEK5gGoQ())) {
                        return KeyCommand.SELECT_RIGHT_CHAR;
                    }
                    if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo2, MappedKeys.INSTANCE.m1040getDirectionUpEK5gGoQ())) {
                        return KeyCommand.SELECT_UP;
                    }
                    if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo2, MappedKeys.INSTANCE.m1037getDirectionDownEK5gGoQ())) {
                        return KeyCommand.SELECT_DOWN;
                    }
                    if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo2, MappedKeys.INSTANCE.m1047getPageUpEK5gGoQ())) {
                        return KeyCommand.SELECT_PAGE_UP;
                    }
                    if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo2, MappedKeys.INSTANCE.m1046getPageDownEK5gGoQ())) {
                        return KeyCommand.SELECT_PAGE_DOWN;
                    }
                    if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo2, MappedKeys.INSTANCE.m1045getMoveHomeEK5gGoQ())) {
                        return KeyCommand.SELECT_LINE_START;
                    }
                    if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo2, MappedKeys.INSTANCE.m1044getMoveEndEK5gGoQ())) {
                        return KeyCommand.SELECT_LINE_END;
                    }
                    if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo2, MappedKeys.INSTANCE.m1043getInsertEK5gGoQ())) {
                        return KeyCommand.PASTE;
                    }
                    return null;
                }
                long jM4907getKeyZmokQxo3 = KeyEvent_androidKt.m4907getKeyZmokQxo(event);
                if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo3, MappedKeys.INSTANCE.m1038getDirectionLeftEK5gGoQ())) {
                    return KeyCommand.LEFT_CHAR;
                }
                if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo3, MappedKeys.INSTANCE.m1039getDirectionRightEK5gGoQ())) {
                    return KeyCommand.RIGHT_CHAR;
                }
                if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo3, MappedKeys.INSTANCE.m1040getDirectionUpEK5gGoQ())) {
                    return KeyCommand.UP;
                }
                if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo3, MappedKeys.INSTANCE.m1037getDirectionDownEK5gGoQ())) {
                    return KeyCommand.DOWN;
                }
                if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo3, MappedKeys.INSTANCE.m1047getPageUpEK5gGoQ())) {
                    return KeyCommand.PAGE_UP;
                }
                if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo3, MappedKeys.INSTANCE.m1046getPageDownEK5gGoQ())) {
                    return KeyCommand.PAGE_DOWN;
                }
                if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo3, MappedKeys.INSTANCE.m1045getMoveHomeEK5gGoQ())) {
                    return KeyCommand.LINE_START;
                }
                if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo3, MappedKeys.INSTANCE.m1044getMoveEndEK5gGoQ())) {
                    return KeyCommand.LINE_END;
                }
                if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo3, MappedKeys.INSTANCE.m1041getEnterEK5gGoQ())) {
                    return KeyCommand.NEW_LINE;
                }
                if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo3, MappedKeys.INSTANCE.m1032getBackspaceEK5gGoQ())) {
                    return KeyCommand.DELETE_PREV_CHAR;
                }
                if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo3, MappedKeys.INSTANCE.m1036getDeleteEK5gGoQ())) {
                    return KeyCommand.DELETE_NEXT_CHAR;
                }
                if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo3, MappedKeys.INSTANCE.m1048getPasteEK5gGoQ())) {
                    return KeyCommand.PASTE;
                }
                if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo3, MappedKeys.INSTANCE.m1035getCutEK5gGoQ())) {
                    return KeyCommand.CUT;
                }
                if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo3, MappedKeys.INSTANCE.m1034getCopyEK5gGoQ())) {
                    return KeyCommand.COPY;
                }
                if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo3, MappedKeys.INSTANCE.m1049getTabEK5gGoQ())) {
                    return KeyCommand.TAB;
                }
                return null;
            }
        };
    }

    public static final KeyMapping getDefaultKeyMapping() {
        return defaultKeyMapping;
    }

    static {
        final KeyMapping keyMappingCommonKeyMapping = commonKeyMapping(new PropertyReference1Impl() { // from class: androidx.compose.foundation.text.KeyMappingKt$defaultKeyMapping$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(KeyEvent_androidKt.m4911isCtrlPressedZmokQxo(((KeyEvent) obj).m4896unboximpl()));
            }
        });
        defaultKeyMapping = new KeyMapping() { // from class: androidx.compose.foundation.text.KeyMappingKt$defaultKeyMapping$2$1
            @Override // androidx.compose.foundation.text.KeyMapping
            /* JADX INFO: renamed from: map-ZmokQxo */
            public KeyCommand mo999mapZmokQxo(android.view.KeyEvent event) {
                KeyCommand keyCommand = null;
                if (KeyEvent_androidKt.m4913isShiftPressedZmokQxo(event) && KeyEvent_androidKt.m4911isCtrlPressedZmokQxo(event)) {
                    long jM4907getKeyZmokQxo = KeyEvent_androidKt.m4907getKeyZmokQxo(event);
                    if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo, MappedKeys.INSTANCE.m1038getDirectionLeftEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_LEFT_WORD;
                    } else if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo, MappedKeys.INSTANCE.m1039getDirectionRightEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_RIGHT_WORD;
                    } else if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo, MappedKeys.INSTANCE.m1040getDirectionUpEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_PREV_PARAGRAPH;
                    } else if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo, MappedKeys.INSTANCE.m1037getDirectionDownEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_NEXT_PARAGRAPH;
                    }
                } else if (KeyEvent_androidKt.m4911isCtrlPressedZmokQxo(event)) {
                    long jM4907getKeyZmokQxo2 = KeyEvent_androidKt.m4907getKeyZmokQxo(event);
                    if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo2, MappedKeys.INSTANCE.m1038getDirectionLeftEK5gGoQ())) {
                        keyCommand = KeyCommand.LEFT_WORD;
                    } else if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo2, MappedKeys.INSTANCE.m1039getDirectionRightEK5gGoQ())) {
                        keyCommand = KeyCommand.RIGHT_WORD;
                    } else if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo2, MappedKeys.INSTANCE.m1040getDirectionUpEK5gGoQ())) {
                        keyCommand = KeyCommand.PREV_PARAGRAPH;
                    } else if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo2, MappedKeys.INSTANCE.m1037getDirectionDownEK5gGoQ())) {
                        keyCommand = KeyCommand.NEXT_PARAGRAPH;
                    } else if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo2, MappedKeys.INSTANCE.m1042getHEK5gGoQ())) {
                        keyCommand = KeyCommand.DELETE_PREV_CHAR;
                    } else if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo2, MappedKeys.INSTANCE.m1036getDeleteEK5gGoQ())) {
                        keyCommand = KeyCommand.DELETE_NEXT_WORD;
                    } else if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo2, MappedKeys.INSTANCE.m1032getBackspaceEK5gGoQ())) {
                        keyCommand = KeyCommand.DELETE_PREV_WORD;
                    } else if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo2, MappedKeys.INSTANCE.m1031getBackslashEK5gGoQ())) {
                        keyCommand = KeyCommand.DESELECT;
                    }
                } else if (KeyEvent_androidKt.m4913isShiftPressedZmokQxo(event)) {
                    long jM4907getKeyZmokQxo3 = KeyEvent_androidKt.m4907getKeyZmokQxo(event);
                    if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo3, MappedKeys.INSTANCE.m1045getMoveHomeEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_LINE_LEFT;
                    } else if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo3, MappedKeys.INSTANCE.m1044getMoveEndEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_LINE_RIGHT;
                    }
                } else if (KeyEvent_androidKt.m4910isAltPressedZmokQxo(event)) {
                    long jM4907getKeyZmokQxo4 = KeyEvent_androidKt.m4907getKeyZmokQxo(event);
                    if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo4, MappedKeys.INSTANCE.m1032getBackspaceEK5gGoQ())) {
                        keyCommand = KeyCommand.DELETE_FROM_LINE_START;
                    } else if (Key.m4599equalsimpl0(jM4907getKeyZmokQxo4, MappedKeys.INSTANCE.m1036getDeleteEK5gGoQ())) {
                        keyCommand = KeyCommand.DELETE_TO_LINE_END;
                    }
                }
                return keyCommand == null ? keyMappingCommonKeyMapping.mo999mapZmokQxo(event) : keyCommand;
            }
        };
    }
}
