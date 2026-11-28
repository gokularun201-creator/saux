package com.wangzan101.mika.core.script;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: JsSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u000b\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/core/script/JsSource;", "", "<init>", "()V", "BEFORE_EXPRESSION", "", "", "EITHER", "usesImport", "", "code", "Slash", "State", "Lexer", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JsSource {
    public static final JsSource INSTANCE = new JsSource();
    private static final Set<String> BEFORE_EXPRESSION = SetsKt.setOf((Object[]) new String[]{"return", "typeof", "instanceof", "in", "new", "delete", "void", "throw", "case", "do", "else"});
    private static final Set<String> EITHER = SetsKt.setOf((Object[]) new String[]{"of", "yield", "await", "let", "async", "get", "set", "static"});

    /* JADX INFO: compiled from: JsSource.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/script/JsSource$Slash;", "", "<init>", "(Ljava/lang/String;I)V", "Regex", "Divide", "Both", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private enum Slash {
        Regex,
        Divide,
        Both;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Slash> getEntries() {
            return $ENTRIES;
        }
    }

    private JsSource() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: JsSource.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\f\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/script/JsSource$State;", "", "pos", "", "slash", "Lcom/wangzan101/mika/core/script/JsSource$Slash;", "stack", "", "", "<init>", "(ILcom/wangzan101/mika/core/script/JsSource$Slash;Ljava/util/List;)V", "getPos", "()I", "getSlash", "()Lcom/wangzan101/mika/core/script/JsSource$Slash;", "getStack", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class State {
        private final int pos;
        private final Slash slash;
        private final List<Character> stack;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ State copy$default(State state, int i, Slash slash, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = state.pos;
            }
            if ((i2 & 2) != 0) {
                slash = state.slash;
            }
            if ((i2 & 4) != 0) {
                list = state.stack;
            }
            return state.copy(i, slash, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPos() {
            return this.pos;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Slash getSlash() {
            return this.slash;
        }

        public final List<Character> component3() {
            return this.stack;
        }

        public final State copy(int pos, Slash slash, List<Character> stack) {
            Intrinsics.checkNotNullParameter(slash, "slash");
            Intrinsics.checkNotNullParameter(stack, "stack");
            return new State(pos, slash, stack);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return this.pos == state.pos && this.slash == state.slash && Intrinsics.areEqual(this.stack, state.stack);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.pos) * 31) + this.slash.hashCode()) * 31) + this.stack.hashCode();
        }

        public String toString() {
            return "State(pos=" + this.pos + ", slash=" + this.slash + ", stack=" + this.stack + ")";
        }

        public State(int i, Slash slash, List<Character> stack) {
            Intrinsics.checkNotNullParameter(slash, "slash");
            Intrinsics.checkNotNullParameter(stack, "stack");
            this.pos = i;
            this.slash = slash;
            this.stack = stack;
        }

        public final int getPos() {
            return this.pos;
        }

        public final Slash getSlash() {
            return this.slash;
        }

        public final List<Character> getStack() {
            return this.stack;
        }
    }

    public final boolean usesImport(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        HashSet hashSet = new HashSet();
        final ArrayDeque arrayDeque = new ArrayDeque();
        ArrayDeque arrayDeque2 = arrayDeque;
        arrayDeque2.add(new State(0, Slash.Regex, CollectionsKt.emptyList()));
        while (!arrayDeque2.isEmpty()) {
            State state = (State) arrayDeque.removeLast();
            if (hashSet.add(state) && new Lexer(code, state, new Function1() { // from class: com.wangzan101.mika.core.script.JsSource$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return JsSource.usesImport$lambda$0(arrayDeque, (JsSource.State) obj);
                }
            }).run()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit usesImport$lambda$0(ArrayDeque arrayDeque, State it) {
        Intrinsics.checkNotNullParameter(it, "it");
        arrayDeque.add(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: JsSource.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0013\u001a\u00020\u0014J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0002\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0011H\u0002J\u0010\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0011H\u0002J\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0011H\u0002J\b\u0010\u001c\u001a\u00020\u0003H\u0002J\u0010\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0011H\u0002J\b\u0010\u001f\u001a\u00020\u0014H\u0002J\b\u0010 \u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/core/script/JsSource$Lexer;", "", "code", "", RootControl.KEY_START, "Lcom/wangzan101/mika/core/script/JsSource$State;", "fork", "Lkotlin/Function1;", "", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/script/JsSource$State;Lkotlin/jvm/functions/Function1;)V", "i", "", "slash", "Lcom/wangzan101/mika/core/script/JsSource$Slash;", "stack", "", "", "n", "run", "", "peek", "k", "(I)Ljava/lang/Character;", "lineEnd", "c", "identStart", "identPart", "word", "string", "q", "template", "regex", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Lexer {
        private final String code;
        private final Function1<State, Unit> fork;
        private int i;
        private final int n;
        private Slash slash;
        private final List<Character> stack;

        /* JADX INFO: compiled from: JsSource.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Slash.values().length];
                try {
                    iArr[Slash.Divide.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Slash.Regex.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Slash.Both.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private final boolean lineEnd(char c) {
            return c == '\n' || c == '\r' || c == 8232 || c == 8233;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Lexer(String code, State start, Function1<? super State, Unit> fork) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(start, "start");
            Intrinsics.checkNotNullParameter(fork, "fork");
            this.code = code;
            this.fork = fork;
            this.i = start.getPos();
            this.slash = start.getSlash();
            this.stack = CollectionsKt.toMutableList((Collection) start.getStack());
            this.n = code.length();
        }

        public final boolean run() {
            Character chPeek;
            Slash slash;
            Character chPeek2;
            Character chPeek3;
            Character chPeek4;
            while (true) {
                int i = this.i;
                if (i >= this.n) {
                    return false;
                }
                char cCharAt = this.code.charAt(i);
                if (CharsKt.isWhitespace(cCharAt)) {
                    this.i++;
                } else if (cCharAt == '/' && (chPeek4 = peek(1)) != null && chPeek4.charValue() == '/') {
                    while (true) {
                        int i2 = this.i;
                        if (i2 >= this.n || lineEnd(this.code.charAt(i2))) {
                            break;
                        }
                        this.i++;
                    }
                } else if (cCharAt == '/' && (chPeek3 = peek(1)) != null && chPeek3.charValue() == '*') {
                    int iIndexOf$default = StringsKt.indexOf$default((CharSequence) this.code, "*/", this.i + 2, false, 4, (Object) null);
                    this.i = iIndexOf$default < 0 ? this.n : iIndexOf$default + 2;
                } else if (cCharAt == '/') {
                    int i3 = WhenMappings.$EnumSwitchMapping$0[this.slash.ordinal()];
                    if (i3 == 1) {
                        this.i++;
                        this.slash = Slash.Regex;
                    } else {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            this.fork.invoke(new State(this.i, Slash.Regex, CollectionsKt.toList(this.stack)));
                            this.fork.invoke(new State(this.i, Slash.Divide, CollectionsKt.toList(this.stack)));
                            return false;
                        }
                        if (!regex()) {
                            return false;
                        }
                    }
                } else if (cCharAt == '\'' || cCharAt == '\"') {
                    if (!string(cCharAt)) {
                        return false;
                    }
                    this.slash = Slash.Divide;
                } else if (cCharAt == '`') {
                    this.i++;
                    if (!template()) {
                        return false;
                    }
                } else if (cCharAt == '{') {
                    this.stack.add(Character.valueOf(AbstractJsonLexerKt.BEGIN_OBJ));
                    this.i++;
                    this.slash = Slash.Regex;
                } else if (cCharAt == '}') {
                    this.i++;
                    Character ch = (Character) CollectionsKt.lastOrNull((List) this.stack);
                    if (ch != null && ch.charValue() == '`') {
                        List<Character> list = this.stack;
                        list.remove(CollectionsKt.getLastIndex(list));
                        if (!template()) {
                            return false;
                        }
                    } else {
                        if (!this.stack.isEmpty()) {
                            List<Character> list2 = this.stack;
                            list2.remove(CollectionsKt.getLastIndex(list2));
                        }
                        this.slash = Slash.Both;
                    }
                } else if (cCharAt == ')') {
                    this.i++;
                    this.slash = Slash.Both;
                } else if (cCharAt == ']') {
                    this.i++;
                    this.slash = Slash.Divide;
                } else if ((cCharAt == '+' || cCharAt == '-') && (chPeek = peek(1)) != null && chPeek.charValue() == cCharAt) {
                    this.i += 2;
                    this.slash = Slash.Both;
                } else if (Character.isDigit(cCharAt) || (cCharAt == '.' && (chPeek2 = peek(1)) != null && Character.isDigit(chPeek2.charValue()))) {
                    while (true) {
                        int i4 = this.i;
                        if (i4 >= this.n || !(Character.isLetterOrDigit(this.code.charAt(i4)) || this.code.charAt(this.i) == '.' || this.code.charAt(this.i) == '_')) {
                            break;
                        }
                        this.i++;
                    }
                    this.slash = Slash.Divide;
                } else if (identStart(cCharAt)) {
                    String strWord = word();
                    if (Intrinsics.areEqual(strWord, "import")) {
                        return true;
                    }
                    if (JsSource.BEFORE_EXPRESSION.contains(strWord)) {
                        slash = Slash.Regex;
                    } else {
                        slash = JsSource.EITHER.contains(strWord) ? Slash.Both : Slash.Divide;
                    }
                    this.slash = slash;
                } else {
                    this.i++;
                    this.slash = Slash.Regex;
                }
            }
        }

        private final Character peek(int k) {
            return StringsKt.getOrNull(this.code, this.i + k);
        }

        private final boolean identStart(char c) {
            return c == '$' || c == '_' || c == '\\' || Character.isLetter(c);
        }

        private final boolean identPart(char c) {
            return identStart(c) || Character.isDigit(c) || c == 8204 || c == 8205;
        }

        private final String word() {
            int iMin;
            StringBuilder sb = new StringBuilder();
            while (true) {
                int i = this.i;
                if (i >= this.n || !identPart(this.code.charAt(i))) {
                    break;
                }
                if (this.code.charAt(this.i) == '\\') {
                    Character chPeek = peek(1);
                    if (chPeek != null && chPeek.charValue() == 'u') {
                        Character chPeek2 = peek(2);
                        boolean z = chPeek2 != null && chPeek2.charValue() == '{';
                        int i2 = this.i + (z ? 3 : 2);
                        if (z) {
                            Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) this.code, AbstractJsonLexerKt.END_OBJ, i2, false, 4, (Object) null));
                            if (numValueOf.intValue() <= 0) {
                                numValueOf = null;
                            }
                            iMin = numValueOf != null ? numValueOf.intValue() : this.n;
                        } else {
                            iMin = Math.min(i2 + 4, this.n);
                        }
                        String strSubstring = this.code.substring(i2, iMin);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        Integer intOrNull = StringsKt.toIntOrNull(strSubstring, 16);
                        if (intOrNull != null) {
                            sb.appendCodePoint(intOrNull.intValue());
                        }
                        if (z) {
                            iMin = Math.min(iMin + 1, this.n);
                        }
                        this.i = iMin;
                    }
                }
                String str = this.code;
                int i3 = this.i;
                this.i = i3 + 1;
                sb.append(str.charAt(i3));
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        private final boolean string(char q) {
            this.i++;
            while (true) {
                int i = this.i;
                if (i >= this.n) {
                    return false;
                }
                char cCharAt = this.code.charAt(i);
                if (cCharAt == '\\') {
                    this.i += 2;
                } else {
                    if (cCharAt == q) {
                        this.i++;
                        return true;
                    }
                    if (lineEnd(cCharAt)) {
                        return false;
                    }
                    this.i++;
                }
            }
        }

        private final boolean template() {
            Character chPeek;
            while (true) {
                int i = this.i;
                if (i >= this.n) {
                    return false;
                }
                char cCharAt = this.code.charAt(i);
                if (cCharAt == '\\') {
                    this.i += 2;
                } else {
                    if (cCharAt == '`') {
                        this.i++;
                        this.slash = Slash.Divide;
                        return true;
                    }
                    if (cCharAt == '$' && (chPeek = peek(1)) != null && chPeek.charValue() == '{') {
                        this.stack.add('`');
                        this.i += 2;
                        this.slash = Slash.Regex;
                        return true;
                    }
                    this.i++;
                }
            }
        }

        private final boolean regex() {
            this.i++;
            while (true) {
                boolean z = false;
                while (true) {
                    int i = this.i;
                    if (i >= this.n) {
                        return false;
                    }
                    char cCharAt = this.code.charAt(i);
                    if (lineEnd(cCharAt)) {
                        return false;
                    }
                    if (cCharAt == '\\') {
                        this.i += 2;
                    } else if (cCharAt == '[') {
                        this.i++;
                        z = true;
                    } else {
                        if (cCharAt == ']') {
                            break;
                        }
                        if (cCharAt == '/' && !z) {
                            this.i++;
                            while (true) {
                                int i2 = this.i;
                                if (i2 >= this.n || !identPart(this.code.charAt(i2))) {
                                    break;
                                }
                                this.i++;
                            }
                            this.slash = Slash.Divide;
                            return true;
                        }
                        this.i++;
                    }
                }
                this.i++;
            }
        }
    }
}
