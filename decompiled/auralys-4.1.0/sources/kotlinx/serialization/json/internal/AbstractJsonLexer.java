package kotlinx.serialization.json.internal;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.foundation.MarqueeSpacing$Companion$$ExternalSyntheticLambda0;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonDecodingException;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes2.dex */
public abstract class AbstractJsonLexer {
    public final /* synthetic */ byte $r8$classId;
    public final Object configuration;
    public int currentPosition;
    public Object escapedString;
    public final Object path;
    public Object peekedString;

    public AbstractJsonLexer(JsonConfiguration jsonConfiguration) {
        this.$r8$classId = (byte) 0;
        this.configuration = jsonConfiguration;
        this.path = new JsonPath(jsonConfiguration);
        this.escapedString = new StringBuilder();
    }

    public static /* synthetic */ void fail$default(AbstractJsonLexer abstractJsonLexer, String str, int i, String str2, int i2) {
        if ((i2 & 2) != 0) {
            i = abstractJsonLexer.currentPosition;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        abstractJsonLexer.fail(i, str, str2);
        throw null;
    }

    public static boolean isValidValueStart(char c) {
        return (c == ',' || c == ':' || c == ']' || c == '}') ? false : true;
    }

    public void advance$1() {
        this.peekedString = (Map.Entry) this.escapedString;
        Iterator it = (Iterator) this.path;
        this.escapedString = it.hasNext() ? (Map.Entry) it.next() : null;
    }

    public int appendHex(CharSequence charSequence, int i) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            ((StringBuilder) this.escapedString).append((char) (fromHexChar(charSequence, i + 3) + (fromHexChar(charSequence, i) << 12) + (fromHexChar(charSequence, i + 1) << 8) + (fromHexChar(charSequence, i + 2) << 4)));
            return i2;
        }
        this.currentPosition = i;
        ensureHaveChars();
        if (this.currentPosition + 4 < charSequence.length()) {
            return appendHex(charSequence, this.currentPosition);
        }
        fail$default(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    public void appendRange(int i, int i2) {
        ((StringBuilder) this.escapedString).append(getSource(), i, i2);
    }

    public abstract boolean canConsumeValue();

    public void consumeBooleanLiteral(int i, String str) {
        if (getSource().length() - i < str.length()) {
            fail$default(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (getSource().charAt(i + i2) | ' ')) {
                fail$default(this, "Expected valid boolean literal prefix, but had '" + consumeStringLenient() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.currentPosition = str.length() + i;
    }

    public abstract String consumeKeyString();

    public abstract byte consumeNextToken();

    public byte consumeNextToken(byte b) {
        byte bConsumeNextToken = consumeNextToken();
        if (bConsumeNextToken == b) {
            return bConsumeNextToken;
        }
        String str = WriteModeKt.tokenDescription(b);
        int i = this.currentPosition;
        int i2 = i > 0 ? i - 1 : i;
        fail$default(this, Fragment$5$$ExternalSyntheticOutline0.m("Expected ", str, ", but had '", (i == getSource().length() || i2 < 0) ? "EOF" : String.valueOf(getSource().charAt(i2)), "' instead"), i2, null, 4);
        throw null;
    }

    public abstract void consumeNextToken(char c);

    /* JADX WARN: Code restructure failed: missing block: B:100:0x019a, code lost:
    
        fail$default(r22, "Can't convert " + r1 + " to Long", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01b3, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01b4, code lost:
    
        fail$default(r22, "Numeric value overflow", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01ba, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01bb, code lost:
    
        io.ktor.util.PathKt$$ExternalSyntheticBUOutline0.m$1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01be, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01bf, code lost:
    
        if (r21 == false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01c1, code lost:
    
        return r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01c6, code lost:
    
        if (r14 == Long.MIN_VALUE) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01c9, code lost:
    
        return -r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01ca, code lost:
    
        fail$default(r22, "Numeric value overflow", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01cf, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01d0, code lost:
    
        fail$default(r22, "Expected numeric literal", r11, null, 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01d6, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x011c, code lost:
    
        fail$default(r22, "Unexpected symbol '" + r7 + "' in numeric literal", r11, null, 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0130, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0137, code lost:
    
        if (r11 == r1) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0139, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x013b, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x013c, code lost:
    
        if (r1 == r11) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x013e, code lost:
    
        if (r21 == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0142, code lost:
    
        if (r1 == (r11 - 1)) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0148, code lost:
    
        if (r19 == false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x014a, code lost:
    
        if (r2 == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0156, code lost:
    
        if (getSource().charAt(r11) != '\"') goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0158, code lost:
    
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x015b, code lost:
    
        fail$default(r22, "Expected closing quotation mark", r11, null, 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0162, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0163, code lost:
    
        fail$default(r22, "EOF", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0169, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x016a, code lost:
    
        r22.currentPosition = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x016c, code lost:
    
        if (r20 == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x016e, code lost:
    
        r1 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0171, code lost:
    
        if (r8 != false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0173, code lost:
    
        r5 = java.lang.Math.pow(10.0d, -r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x017b, code lost:
    
        if (r8 != true) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x017d, code lost:
    
        r5 = java.lang.Math.pow(10.0d, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0182, code lost:
    
        r1 = r1 * r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0187, code lost:
    
        if (r1 > 9.223372036854776E18d) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x018d, code lost:
    
        if (r1 < (-9.223372036854776E18d)) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0195, code lost:
    
        if (java.lang.Math.floor(r1) != r1) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0197, code lost:
    
        r14 = (long) r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long consumeNumericLiteral() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int iPrefetchOrEof = prefetchOrEof(skipWhitespaces());
        if (iPrefetchOrEof < getSource().length() && iPrefetchOrEof != -1) {
            if (getSource().charAt(iPrefetchOrEof) == '\"') {
                iPrefetchOrEof++;
                if (iPrefetchOrEof == getSource().length()) {
                    fail$default(this, "EOF", 0, null, 6);
                    throw null;
                }
                z = true;
            } else {
                z = false;
            }
            int i = iPrefetchOrEof;
            boolean z5 = false;
            boolean z6 = false;
            boolean z7 = false;
            long j = 0;
            long j2 = 0;
            while (true) {
                if (i == getSource().length()) {
                    z2 = z;
                    z3 = z6;
                    z4 = z7;
                    break;
                }
                char cCharAt = getSource().charAt(i);
                z2 = z;
                if ((cCharAt != 'e' && cCharAt != 'E') || z6) {
                    z3 = z6;
                    if (cCharAt == '-' && z3) {
                        if (i == iPrefetchOrEof) {
                            fail$default(this, "Unexpected symbol '-' in numeric literal", i, null, 4);
                            throw null;
                        }
                        i++;
                        z = z2;
                        z6 = z3;
                        z5 = false;
                    } else if (cCharAt != '+' || !z3) {
                        z4 = z7;
                        if (cCharAt != '-') {
                            if (WriteModeKt.charToTokenClass(cCharAt) != 0) {
                                break;
                            }
                            int i2 = i + 1;
                            int i3 = cCharAt - '0';
                            if (i3 < 0 || i3 >= 10) {
                                break;
                            }
                            if (z3) {
                                j = (j * 10) + i3;
                            } else {
                                j2 = (j2 * 10) - i3;
                                if (j2 > 0) {
                                    fail$default(this, "Numeric value overflow", 0, null, 6);
                                    throw null;
                                }
                            }
                            i = i2;
                            z = z2;
                            z6 = z3;
                            z7 = z4;
                        } else {
                            if (i != iPrefetchOrEof) {
                                fail$default(this, "Unexpected symbol '-' in numeric literal", i, null, 4);
                                throw null;
                            }
                            i++;
                            z = z2;
                            z6 = z3;
                            z7 = true;
                        }
                    } else {
                        if (i == iPrefetchOrEof) {
                            fail$default(this, "Unexpected symbol '+' in numeric literal", i, null, 4);
                            throw null;
                        }
                        i++;
                        z = z2;
                        z6 = z3;
                        z5 = true;
                    }
                } else {
                    if (i == iPrefetchOrEof) {
                        fail$default(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", i, null, 4);
                        throw null;
                    }
                    i++;
                    z = z2;
                    z5 = true;
                    z6 = true;
                }
            }
        } else {
            fail$default(this, "EOF", 0, null, 6);
            throw null;
        }
    }

    public String consumeString(CharSequence charSequence, int i, int i2) {
        String string;
        StringBuilder sb = (StringBuilder) this.escapedString;
        charSequence.getClass();
        char cCharAt = charSequence.charAt(i2);
        boolean z = false;
        while (cCharAt != '\"') {
            if (cCharAt == '\\') {
                appendRange(i, i2);
                int iPrefetchOrEof = prefetchOrEof(i2 + 1);
                if (iPrefetchOrEof == -1) {
                    fail$default(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                    throw null;
                }
                int iAppendHex = iPrefetchOrEof + 1;
                char cCharAt2 = getSource().charAt(iPrefetchOrEof);
                if (cCharAt2 == 'u') {
                    iAppendHex = appendHex(getSource(), iAppendHex);
                } else {
                    char c = cCharAt2 < 'u' ? CharMappings.ESCAPE_2_CHAR[cCharAt2] : (char) 0;
                    if (c == 0) {
                        fail$default(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, null, 6);
                        throw null;
                    }
                    sb.append(c);
                }
                i = prefetchOrEof(iAppendHex);
                if (i == -1) {
                    fail$default(this, "Unexpected EOF", i, null, 4);
                    throw null;
                }
            } else {
                i2++;
                if (i2 >= charSequence.length()) {
                    appendRange(i, i2);
                    i = prefetchOrEof(i2);
                    if (i == -1) {
                        fail$default(this, "Unexpected EOF", i, null, 4);
                        throw null;
                    }
                } else {
                    continue;
                    cCharAt = charSequence.charAt(i2);
                }
            }
            i2 = i;
            z = true;
            cCharAt = charSequence.charAt(i2);
        }
        if (z) {
            appendRange(i, i2);
            string = sb.toString();
            sb.setLength(0);
        } else {
            string = substring(i, i2);
        }
        this.currentPosition = i2 + 1;
        return string;
    }

    public String consumeStringLenient() {
        String strSubstring;
        StringBuilder sb = (StringBuilder) this.escapedString;
        String str = (String) this.peekedString;
        if (str != null) {
            str.getClass();
            this.peekedString = null;
            return str;
        }
        int iSkipWhitespaces = skipWhitespaces();
        if (iSkipWhitespaces >= getSource().length() || iSkipWhitespaces == -1) {
            fail$default(this, "EOF", iSkipWhitespaces, null, 4);
            throw null;
        }
        byte bCharToTokenClass = WriteModeKt.charToTokenClass(getSource().charAt(iSkipWhitespaces));
        if (bCharToTokenClass == 1) {
            return consumeString();
        }
        if (bCharToTokenClass != 0) {
            fail$default(this, "Expected beginning of the string, but got " + getSource().charAt(iSkipWhitespaces), 0, null, 6);
            throw null;
        }
        boolean z = false;
        while (WriteModeKt.charToTokenClass(getSource().charAt(iSkipWhitespaces)) == 0) {
            iSkipWhitespaces++;
            if (iSkipWhitespaces >= getSource().length()) {
                appendRange(this.currentPosition, iSkipWhitespaces);
                int iPrefetchOrEof = prefetchOrEof(iSkipWhitespaces);
                if (iPrefetchOrEof == -1) {
                    this.currentPosition = iSkipWhitespaces;
                    appendRange(0, 0);
                    String string = sb.toString();
                    sb.setLength(0);
                    return string;
                }
                iSkipWhitespaces = iPrefetchOrEof;
                z = true;
            }
        }
        int i = this.currentPosition;
        if (z) {
            appendRange(i, iSkipWhitespaces);
            String string2 = sb.toString();
            sb.setLength(0);
            strSubstring = string2;
        } else {
            strSubstring = substring(i, iSkipWhitespaces);
        }
        this.currentPosition = iSkipWhitespaces;
        return strSubstring;
    }

    public String consumeStringLenientNotNull() {
        String strConsumeStringLenient = consumeStringLenient();
        if (!Intrinsics.areEqual(strConsumeStringLenient, "null") || getSource().charAt(this.currentPosition - 1) == '\"') {
            return strConsumeStringLenient;
        }
        fail$default(this, "Unexpected 'null' value instead of string literal", 0, null, 6);
        throw null;
    }

    public void expectEof() {
        if (consumeNextToken() == 10) {
            return;
        }
        fail$default(this, "Expected EOF after parsing, but had " + getSource().charAt(this.currentPosition - 1) + " instead", 0, null, 6);
        throw null;
    }

    public void fail(int i, String str, String str2) {
        String path = ((JsonPath) this.path).getPath();
        CharSequence source = getSource();
        source.getClass();
        throw new JsonDecodingException(WriteModeKt.formatDecodingException(i, str, path, str2, ((JsonConfiguration) this.configuration).exceptionsWithDebugInfo ? WriteModeKt.minify(source, i).toString() : null));
    }

    public int fromHexChar(CharSequence charSequence, int i) {
        char cCharAt = charSequence.charAt(i);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        fail$default(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    public abstract CharSequence getSource();

    public boolean hasNext() {
        return ((Map.Entry) this.escapedString) != null;
    }

    public String peekLeadingMatchingValue(String str, boolean z) {
        str.getClass();
        return null;
    }

    public byte peekNextToken() {
        CharSequence source = getSource();
        int i = this.currentPosition;
        while (true) {
            int iPrefetchOrEof = prefetchOrEof(i);
            if (iPrefetchOrEof == -1) {
                this.currentPosition = iPrefetchOrEof;
                return (byte) 10;
            }
            char cCharAt = source.charAt(iPrefetchOrEof);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.currentPosition = iPrefetchOrEof;
                return WriteModeKt.charToTokenClass(cCharAt);
            }
            i = iPrefetchOrEof + 1;
        }
    }

    public String peekString(boolean z) {
        String strConsumeString;
        byte bPeekNextToken = peekNextToken();
        if (z) {
            if (bPeekNextToken != 1 && bPeekNextToken != 0) {
                return null;
            }
            strConsumeString = consumeStringLenient();
        } else {
            if (bPeekNextToken != 1) {
                return null;
            }
            strConsumeString = consumeString();
        }
        this.peekedString = strConsumeString;
        return strConsumeString;
    }

    public abstract int prefetchOrEof(int i);

    public void remove() {
        SnapshotStateMap snapshotStateMap = (SnapshotStateMap) this.configuration;
        if (snapshotStateMap.getReadable$runtime().modification != this.currentPosition) {
            MarqueeSpacing$Companion$$ExternalSyntheticLambda0.m52m();
            return;
        }
        Map.Entry entry = (Map.Entry) this.peekedString;
        if (entry == null) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m();
            return;
        }
        snapshotStateMap.remove(entry.getKey());
        this.peekedString = null;
        this.currentPosition = snapshotStateMap.getReadable$runtime().modification;
    }

    public abstract int skipWhitespaces();

    public String substring(int i, int i2) {
        return getSource().subSequence(i, i2).toString();
    }

    public String toString() {
        switch (this.$r8$classId) {
            case 0:
                StringBuilder sb = new StringBuilder("JsonReader(source='");
                sb.append((Object) getSource());
                sb.append("', currentPosition=");
                return IntIntPair$$ExternalSyntheticOutline0.m(sb, this.currentPosition, ')');
            default:
                return super.toString();
        }
    }

    public boolean tryConsumeComma() {
        int iSkipWhitespaces = skipWhitespaces();
        CharSequence source = getSource();
        if (iSkipWhitespaces >= source.length() || iSkipWhitespaces == -1 || source.charAt(iSkipWhitespaces) != ',') {
            return false;
        }
        this.currentPosition++;
        return true;
    }

    public void unexpectedToken(char c) {
        int i = this.currentPosition;
        if (i > 0 && c == '\"') {
            try {
                this.currentPosition = i - 1;
                String strConsumeStringLenient = consumeStringLenient();
                this.currentPosition = i;
                if (Intrinsics.areEqual(strConsumeStringLenient, "null")) {
                    fail(this.currentPosition - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.currentPosition = i;
                throw th;
            }
        }
        String str = WriteModeKt.tokenDescription(WriteModeKt.charToTokenClass(c));
        int i2 = this.currentPosition;
        int i3 = i2 > 0 ? i2 - 1 : i2;
        fail$default(this, Fragment$5$$ExternalSyntheticOutline0.m("Expected ", str, ", but had '", (i2 == getSource().length() || i3 < 0) ? "EOF" : String.valueOf(getSource().charAt(i3)), "' instead"), i3, null, 4);
        throw null;
    }

    public AbstractJsonLexer(SnapshotStateMap snapshotStateMap, Iterator it) {
        this.$r8$classId = (byte) 1;
        this.configuration = snapshotStateMap;
        this.path = it;
        this.currentPosition = snapshotStateMap.getReadable$runtime().modification;
        advance$1();
    }

    public void ensureHaveChars() {
    }

    public String consumeString() {
        String str = (String) this.peekedString;
        if (str != null) {
            str.getClass();
            this.peekedString = null;
            return str;
        }
        return consumeKeyString();
    }
}
