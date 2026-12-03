package com.metrolist.innertubex.cipher;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.material3.IconKt$$ExternalSyntheticLambda1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class PlayerScriptParser {
    public static final Regex functionPattern = new Regex("(?:var\\s+)?([a-zA-Z_$][a-zA-Z0-9_$]*)\\s*=\\s*function\\s*\\(\\s*a\\s*\\)\\s*\\{");
    public static final Set REGEX_PREFIX_KEYWORDS = ArraysKt.toSet(new String[]{"await", "case", "delete", "do", "else", "in", "instanceof", "new", "of", "return", "throw", "typeof", "void", "yield"});
    public static final Set CONTROL_PARENTHESIS_KEYWORDS = ArraysKt.toSet(new String[]{"catch", "for", "if", "switch", "while", "with"});

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class FunctionMatch {
        public final String name;

        public FunctionMatch(String str) {
            str.getClass();
            this.name = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FunctionMatch) && Intrinsics.areEqual(this.name, ((FunctionMatch) obj).name);
        }

        public final int hashCode() {
            return this.name.hashCode();
        }

        public final String toString() {
            return IntIntPair$$ExternalSyntheticOutline0.m("FunctionMatch(name=", this.name, ")");
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class ParseResult {
        public final LinkedHashMap helperFunctions;
        public final String nFunctionCode;
        public final String nInvoker;
        public final String sigFunctionCode;
        public final String sigInvoker;

        public ParseResult(String str, String str2, String str3, String str4, LinkedHashMap linkedHashMap) {
            this.nFunctionCode = str;
            this.nInvoker = str2;
            this.sigFunctionCode = str3;
            this.sigInvoker = str4;
            this.helperFunctions = linkedHashMap;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ParseResult)) {
                return false;
            }
            ParseResult parseResult = (ParseResult) obj;
            return Intrinsics.areEqual(this.nFunctionCode, parseResult.nFunctionCode) && Intrinsics.areEqual(this.nInvoker, parseResult.nInvoker) && Intrinsics.areEqual(this.sigFunctionCode, parseResult.sigFunctionCode) && Intrinsics.areEqual(this.sigInvoker, parseResult.sigInvoker) && this.helperFunctions.equals(parseResult.helperFunctions);
        }

        public final int hashCode() {
            String str = this.nFunctionCode;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.nInvoker;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.sigFunctionCode;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.sigInvoker;
            return this.helperFunctions.hashCode() + ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31);
        }

        public final String toString() {
            StringBuilder sbM = IntIntPair$$ExternalSyntheticOutline0.m("ParseResult(nFunctionCode=", this.nFunctionCode, ", nInvoker=", this.nInvoker, ", sigFunctionCode=");
            IntIntPair$$ExternalSyntheticOutline0.m6m(sbM, this.sigFunctionCode, ", sigInvoker=", this.sigInvoker, ", helperFunctions=");
            sbM.append(this.helperFunctions);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class ScanState {
        public static final /* synthetic */ ScanState[] $VALUES;
        public static final ScanState BLOCK_COMMENT;
        public static final ScanState CODE;
        public static final ScanState LINE_COMMENT;
        public static final ScanState REGEX;
        public static final ScanState STRING;
        public static final ScanState TEMPLATE;

        static {
            ScanState scanState = new ScanState("CODE", 0);
            CODE = scanState;
            ScanState scanState2 = new ScanState("STRING", 1);
            STRING = scanState2;
            ScanState scanState3 = new ScanState("TEMPLATE", 2);
            TEMPLATE = scanState3;
            ScanState scanState4 = new ScanState("LINE_COMMENT", 3);
            LINE_COMMENT = scanState4;
            ScanState scanState5 = new ScanState("BLOCK_COMMENT", 4);
            BLOCK_COMMENT = scanState5;
            ScanState scanState6 = new ScanState("REGEX", 5);
            REGEX = scanState6;
            $VALUES = new ScanState[]{scanState, scanState2, scanState3, scanState4, scanState5, scanState6};
        }

        public static ScanState valueOf(String str) {
            return (ScanState) Enum.valueOf(ScanState.class, str);
        }

        public static ScanState[] values() {
            return (ScanState[]) $VALUES.clone();
        }
    }

    public static String extractFunctionByName(String str, String str2) {
        int i;
        int iFindFunctionEnd;
        str2.getClass();
        String strQuote = Pattern.quote(str2);
        strQuote.getClass();
        Regex regex = new Regex("(?s)var\\s+" + strQuote + "\\s*=\\s*function\\s*\\([^)]*\\)\\s*\\{");
        String strQuote2 = Pattern.quote(str2);
        strQuote2.getClass();
        Regex regex2 = new Regex("(?s)function\\s+" + strQuote2 + "\\s*\\([^)]*\\)\\s*\\{");
        String strQuote3 = Pattern.quote(str2);
        strQuote3.getClass();
        Iterator it = CollectionsKt__IterablesKt.listOf((Object[]) new Regex[]{regex, regex2, new Regex("(?s)" + strQuote3 + "\\s*=\\s*function\\s*\\([^)]*\\)\\s*\\{")}).iterator();
        while (it.hasNext()) {
            MatcherMatchResult matcherMatchResultFind$default = Regex.find$default((Regex) it.next(), str);
            if (matcherMatchResultFind$default != null && (iFindFunctionEnd = findFunctionEnd((i = matcherMatchResultFind$default.getRange().first), str)) > i) {
                return str.substring(i, iFindFunctionEnd);
            }
        }
        return null;
    }

    public static Pair extractSplitJoinByIndex(int i, String str) {
        List list = SequencesKt.toList(SequencesKt.mapNotNull(Regex.findAll$default(functionPattern, str), new IconKt$$ExternalSyntheticLambda1(str, (byte) 12)));
        if (list.size() <= i) {
            return new Pair(null, null);
        }
        String str2 = ((FunctionMatch) list.get(i)).name;
        String strExtractFunctionByName = extractFunctionByName(str, str2);
        return strExtractFunctionByName == null ? new Pair(null, null) : new Pair(strExtractFunctionByName, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002d A[PHI: r18
      0x002d: PHI (r18v3 int) = (r18v0 int), (r18v0 int), (r18v4 int) binds: [B:140:0x01e0, B:42:0x0088, B:10:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006a A[PHI: r7 r9
      0x006a: PHI (r7v2 com.metrolist.innertubex.cipher.PlayerScriptParser$ScanState) = 
      (r7v1 com.metrolist.innertubex.cipher.PlayerScriptParser$ScanState)
      (r7v3 com.metrolist.innertubex.cipher.PlayerScriptParser$ScanState)
      (r7v1 com.metrolist.innertubex.cipher.PlayerScriptParser$ScanState)
     binds: [B:135:0x01d6, B:134:0x01d2, B:29:0x0068] A[DONT_GENERATE, DONT_INLINE]
      0x006a: PHI (r9v2 char) = (r9v1 char), (r9v3 char), (r9v1 char) binds: [B:135:0x01d6, B:134:0x01d2, B:29:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int findFunctionEnd(int i, String str) {
        int i2;
        ScanState scanState;
        ScanState scanState2;
        char c;
        boolean zContains;
        Character orNull;
        Character orNull2;
        Character orNull3;
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        ScanState scanState3 = ScanState.CODE;
        boolean z = false;
        boolean z2 = false;
        char c2 = 0;
        boolean z3 = false;
        boolean zAreEqual = false;
        int i3 = 0;
        int i4 = i;
        ScanState scanState4 = scanState3;
        while (i4 < length) {
            if (z) {
                i2 = length;
                z = false;
            } else {
                char cCharAt = str.charAt(i4);
                ScanState scanState5 = ScanState.LINE_COMMENT;
                if (scanState4 == scanState5) {
                    if (cCharAt == '\n') {
                        i2 = length;
                        scanState4 = scanState3;
                    }
                    i2 = length;
                } else {
                    ScanState scanState6 = ScanState.BLOCK_COMMENT;
                    if (scanState4 != scanState6) {
                        ScanState scanState7 = ScanState.STRING;
                        i2 = length;
                        if (scanState4 != scanState7 && scanState4 != (scanState = ScanState.TEMPLATE)) {
                            ScanState scanState8 = ScanState.REGEX;
                            if (scanState4 != scanState8) {
                                if (cCharAt == '/') {
                                    Character orNull4 = StringsKt.getOrNull(i4 + 1, str);
                                    if (orNull4 == null) {
                                        scanState2 = scanState6;
                                        c = '/';
                                    } else {
                                        scanState2 = scanState6;
                                        c = '/';
                                        if (orNull4.charValue() == '/') {
                                            scanState4 = scanState5;
                                        }
                                    }
                                } else {
                                    scanState2 = scanState6;
                                    c = '/';
                                }
                                if (cCharAt == c && (orNull2 = StringsKt.getOrNull(i4 + 1, str)) != null && orNull2.charValue() == '*') {
                                    scanState4 = scanState2;
                                } else if (cCharAt == '\"' || cCharAt == '\'') {
                                    c2 = cCharAt;
                                    scanState4 = scanState7;
                                    z2 = false;
                                } else {
                                    if (cCharAt == '`') {
                                        c2 = '`';
                                        scanState4 = scanState;
                                        z2 = false;
                                    } else if (cCharAt == '/') {
                                        if (!zAreEqual) {
                                            int i5 = i4 - 1;
                                            while (i5 >= 0 && CharsKt.isWhitespace(str.charAt(i5))) {
                                                i5--;
                                            }
                                            if (i5 < 0 || StringsKt.contains$default("=([{,:;!&|?", str.charAt(i5)) || (str.charAt(i5) == '>' && (orNull = StringsKt.getOrNull(i5 - 1, str)) != null && orNull.charValue() == '=')) {
                                                zContains = true;
                                            } else if (Character.isLetterOrDigit(str.charAt(i5)) || StringsKt.contains$default("_$", str.charAt(i5))) {
                                                int i6 = i5 + 1;
                                                while (i5 >= 0 && (Character.isLetterOrDigit(str.charAt(i5)) || StringsKt.contains$default("_$", str.charAt(i5)))) {
                                                    i5--;
                                                }
                                                zContains = REGEX_PREFIX_KEYWORDS.contains(str.substring(i5 + 1, i6));
                                            } else {
                                                zContains = false;
                                            }
                                            if (zContains) {
                                            }
                                        }
                                        scanState4 = scanState8;
                                        z2 = false;
                                        z3 = false;
                                    } else if (cCharAt == '(') {
                                        int i7 = i4;
                                        while (i7 > 0 && CharsKt.isWhitespace(str.charAt(i7 - 1))) {
                                            i7--;
                                        }
                                        int i8 = i7;
                                        while (i8 > 0) {
                                            int i9 = i8 - 1;
                                            if (!Character.isLetterOrDigit(str.charAt(i9)) && !StringsKt.contains$default("_$", str.charAt(i9))) {
                                                break;
                                            }
                                            i8--;
                                        }
                                        arrayList.add(Boolean.valueOf(CONTROL_PARENTHESIS_KEYWORDS.contains(str.substring(i8, i7))));
                                    } else if (cCharAt == ')') {
                                        zAreEqual = Intrinsics.areEqual(CollectionsKt__MutableCollectionsKt.removeLastOrNull(arrayList), Boolean.TRUE);
                                    } else if (cCharAt == '{') {
                                        i3++;
                                    } else if (cCharAt == '}') {
                                        i3--;
                                        if (i3 == 0) {
                                            return i4 + 1;
                                        }
                                    } else if (!CharsKt.isWhitespace(cCharAt)) {
                                    }
                                    zAreEqual = false;
                                }
                            } else if (!z2) {
                                if (cCharAt != '\\') {
                                    if (cCharAt == '[') {
                                        z3 = true;
                                    } else if (cCharAt == ']') {
                                        z3 = false;
                                    } else if (cCharAt != '/' || z3) {
                                    }
                                }
                            }
                        } else if (z2) {
                            z2 = false;
                        } else if (cCharAt == '\\') {
                            z2 = true;
                        } else if (cCharAt == c2) {
                            scanState4 = scanState3;
                        }
                    } else if (cCharAt == '*' && (orNull3 = StringsKt.getOrNull(i4 + 1, str)) != null && orNull3.charValue() == '/') {
                        i2 = length;
                        scanState4 = scanState3;
                        z = true;
                    } else {
                        i2 = length;
                    }
                }
            }
            i4++;
            length = i2;
        }
        return -1;
    }
}
