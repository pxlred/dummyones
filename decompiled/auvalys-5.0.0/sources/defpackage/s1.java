package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class s1 {
    public final /* synthetic */ byte X;
    public int Y;
    public final Object Z;
    public final Object h0;
    public Object i0;
    public Object j0;

    public s1(c34 c34Var) {
        this.X = (byte) 0;
        this.Z = c34Var;
        this.h0 = new jn2(c34Var);
        this.j0 = new StringBuilder();
    }

    public static /* synthetic */ void r(s1 s1Var, String str, int i, String str2, int i2) {
        if ((i2 & 2) != 0) {
            i = s1Var.Y;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        s1Var.q(str, i, str2);
        throw null;
    }

    public static boolean u(char c) {
        return (c == ',' || c == ':' || c == ']' || c == '}') ? false : true;
    }

    public String A(int i, int i2) {
        return t().subSequence(i, i2).toString();
    }

    public boolean B() {
        int iZ = z();
        CharSequence charSequenceT = t();
        if (iZ >= charSequenceT.length() || iZ == -1 || charSequenceT.charAt(iZ) != ',') {
            return false;
        }
        this.Y++;
        return true;
    }

    public boolean C(boolean z) {
        int iY = y(z());
        int length = t().length() - iY;
        if (length >= 4 && iY != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != t().charAt(iY + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || eh9.W(t().charAt(iY + 4)) != 0) {
                    if (z) {
                        this.Y = iY + 4;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public void D(char c) {
        int i = this.Y;
        if (i > 0 && c == '\"') {
            try {
                this.Y = i - 1;
                String strM = m();
                this.Y = i;
                if (tt3.o0(strM, "null")) {
                    q("Expected string literal but 'null' literal was found", this.Y - 1, "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.Y = i;
                throw th;
            }
        }
        String strI0 = eh9.I0(eh9.W(c));
        int i2 = this.Y;
        int i3 = i2 > 0 ? i2 - 1 : i2;
        r(this, u06.o("Expected ", strI0, ", but had '", (i2 == t().length() || i3 < 0) ? "EOF" : String.valueOf(t().charAt(i3)), "' instead"), i3, null, 4);
        throw null;
    }

    public void a() {
        this.i0 = (Map.Entry) this.j0;
        Iterator it = (Iterator) this.h0;
        this.j0 = it.hasNext() ? (Map.Entry) it.next() : null;
    }

    public int b(CharSequence charSequence, int i) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            ((StringBuilder) this.j0).append((char) (s(charSequence, i + 3) + (s(charSequence, i) << 12) + (s(charSequence, i + 1) << 8) + (s(charSequence, i + 2) << 4)));
            return i2;
        }
        this.Y = i;
        o();
        if (this.Y + 4 < charSequence.length()) {
            return b(charSequence, this.Y);
        }
        r(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    public void c(int i, int i2) {
        ((StringBuilder) this.j0).append(t(), i, i2);
    }

    public abstract boolean d();

    public void e(int i, String str) {
        if (t().length() - i < str.length()) {
            r(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (t().charAt(i + i2) | ' ')) {
                r(this, "Expected valid boolean literal prefix, but had '" + m() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.Y = str.length() + i;
    }

    public abstract String f();

    public abstract byte g();

    public byte h(byte b) {
        byte bG = g();
        if (bG == b) {
            return bG;
        }
        String strI0 = eh9.I0(b);
        int i = this.Y;
        int i2 = i > 0 ? i - 1 : i;
        r(this, u06.o("Expected ", strI0, ", but had '", (i == t().length() || i2 < 0) ? "EOF" : String.valueOf(t().charAt(i2)), "' instead"), i2, null, 4);
        throw null;
    }

    public boolean hasNext() {
        return ((Map.Entry) this.j0) != null;
    }

    public abstract void i(char c);

    /* JADX WARN: Code restructure failed: missing block: B:100:0x019a, code lost:
    
        r(r22, "Can't convert " + r1 + " to Long", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01b3, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01b4, code lost:
    
        r(r22, "Numeric value overflow", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01ba, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01bb, code lost:
    
        defpackage.k91.d();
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
    
        r(r22, "Numeric value overflow", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01cf, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01d0, code lost:
    
        r(r22, "Expected numeric literal", r11, null, 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01d6, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x011c, code lost:
    
        r(r22, "Unexpected symbol '" + r7 + "' in numeric literal", r11, null, 4);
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
    
        if (t().charAt(r11) != '\"') goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0158, code lost:
    
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x015b, code lost:
    
        r(r22, "Expected closing quotation mark", r11, null, 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0162, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0163, code lost:
    
        r(r22, "EOF", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0169, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x016a, code lost:
    
        r22.Y = r11;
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
    public long j() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int iY = y(z());
        if (iY < t().length() && iY != -1) {
            if (t().charAt(iY) == '\"') {
                iY++;
                if (iY == t().length()) {
                    r(this, "EOF", 0, null, 6);
                    throw null;
                }
                z = true;
            } else {
                z = false;
            }
            int i = iY;
            boolean z5 = false;
            boolean z6 = false;
            boolean z7 = false;
            long j = 0;
            long j2 = 0;
            while (true) {
                if (i == t().length()) {
                    z2 = z;
                    z3 = z6;
                    z4 = z7;
                    break;
                }
                char cCharAt = t().charAt(i);
                z2 = z;
                if ((cCharAt != 'e' && cCharAt != 'E') || z6) {
                    z3 = z6;
                    if (cCharAt == '-' && z3) {
                        if (i == iY) {
                            r(this, "Unexpected symbol '-' in numeric literal", i, null, 4);
                            throw null;
                        }
                        i++;
                        z = z2;
                        z6 = z3;
                        z5 = false;
                    } else if (cCharAt != '+' || !z3) {
                        z4 = z7;
                        if (cCharAt != '-') {
                            if (eh9.W(cCharAt) != 0) {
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
                                    r(this, "Numeric value overflow", 0, null, 6);
                                    throw null;
                                }
                            }
                            i = i2;
                            z = z2;
                            z6 = z3;
                            z7 = z4;
                        } else {
                            if (i != iY) {
                                r(this, "Unexpected symbol '-' in numeric literal", i, null, 4);
                                throw null;
                            }
                            i++;
                            z = z2;
                            z6 = z3;
                            z7 = true;
                        }
                    } else {
                        if (i == iY) {
                            r(this, "Unexpected symbol '+' in numeric literal", i, null, 4);
                            throw null;
                        }
                        i++;
                        z = z2;
                        z6 = z3;
                        z5 = true;
                    }
                } else {
                    if (i == iY) {
                        r(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", i, null, 4);
                        throw null;
                    }
                    i++;
                    z = z2;
                    z5 = true;
                    z6 = true;
                }
            }
        } else {
            r(this, "EOF", 0, null, 6);
            throw null;
        }
    }

    public String k() {
        String str = (String) this.i0;
        if (str == null) {
            return f();
        }
        str.getClass();
        this.i0 = null;
        return str;
    }

    public String l(CharSequence charSequence, int i, int i2) {
        String string;
        StringBuilder sb = (StringBuilder) this.j0;
        charSequence.getClass();
        char cCharAt = charSequence.charAt(i2);
        boolean z = false;
        while (cCharAt != '\"') {
            if (cCharAt == '\\') {
                c(i, i2);
                int iY = y(i2 + 1);
                if (iY == -1) {
                    r(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                    throw null;
                }
                int iB = iY + 1;
                char cCharAt2 = t().charAt(iY);
                if (cCharAt2 == 'u') {
                    iB = b(t(), iB);
                } else {
                    char c = cCharAt2 < 'u' ? pw0.a[cCharAt2] : (char) 0;
                    if (c == 0) {
                        r(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, null, 6);
                        throw null;
                    }
                    sb.append(c);
                }
                i = y(iB);
                if (i == -1) {
                    r(this, "Unexpected EOF", i, null, 4);
                    throw null;
                }
            } else {
                i2++;
                if (i2 >= charSequence.length()) {
                    c(i, i2);
                    i = y(i2);
                    if (i == -1) {
                        r(this, "Unexpected EOF", i, null, 4);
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
            c(i, i2);
            string = sb.toString();
            sb.setLength(0);
        } else {
            string = A(i, i2);
        }
        this.Y = i2 + 1;
        return string;
    }

    public String m() {
        String strA;
        StringBuilder sb = (StringBuilder) this.j0;
        String str = (String) this.i0;
        if (str != null) {
            str.getClass();
            this.i0 = null;
            return str;
        }
        int iZ = z();
        if (iZ >= t().length() || iZ == -1) {
            r(this, "EOF", iZ, null, 4);
            throw null;
        }
        byte bW = eh9.W(t().charAt(iZ));
        if (bW == 1) {
            return k();
        }
        if (bW != 0) {
            r(this, "Expected beginning of the string, but got " + t().charAt(iZ), 0, null, 6);
            throw null;
        }
        boolean z = false;
        while (eh9.W(t().charAt(iZ)) == 0) {
            iZ++;
            if (iZ >= t().length()) {
                c(this.Y, iZ);
                int iY = y(iZ);
                if (iY == -1) {
                    this.Y = iZ;
                    c(0, 0);
                    String string = sb.toString();
                    sb.setLength(0);
                    return string;
                }
                iZ = iY;
                z = true;
            }
        }
        int i = this.Y;
        if (z) {
            c(i, iZ);
            String string2 = sb.toString();
            sb.setLength(0);
            strA = string2;
        } else {
            strA = A(i, iZ);
        }
        this.Y = iZ;
        return strA;
    }

    public String n() {
        String strM = m();
        if (!tt3.o0(strM, "null") || t().charAt(this.Y - 1) == '\"') {
            return strM;
        }
        r(this, "Unexpected 'null' value instead of string literal", 0, null, 6);
        throw null;
    }

    public void p() {
        if (g() == 10) {
            return;
        }
        r(this, "Expected EOF after parsing, but had " + t().charAt(this.Y - 1) + " instead", 0, null, 6);
        throw null;
    }

    public void q(String str, int i, String str2) {
        String strA = ((jn2) this.h0).a();
        CharSequence charSequenceT = t();
        charSequenceT.getClass();
        throw new f34(e32.m(i, str, strA, str2, ((c34) this.Z).j ? e32.C(charSequenceT, i).toString() : null));
    }

    public void remove() {
        t98 t98Var = (t98) this.Z;
        if (t98Var.d().d != this.Y) {
            qi0.i();
            return;
        }
        Map.Entry entry = (Map.Entry) this.i0;
        if (entry == null) {
            w57.m();
            return;
        }
        t98Var.remove(entry.getKey());
        this.i0 = null;
        this.Y = t98Var.d().d;
    }

    public int s(CharSequence charSequence, int i) {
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
        r(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    public abstract CharSequence t();

    public String toString() {
        switch (this.X) {
            case 0:
                return "JsonReader(source='" + ((Object) t()) + "', currentPosition=" + this.Y + ')';
            default:
                return super.toString();
        }
    }

    public String v(String str, boolean z) {
        str.getClass();
        return null;
    }

    public byte w() {
        CharSequence charSequenceT = t();
        int i = this.Y;
        while (true) {
            int iY = y(i);
            if (iY == -1) {
                this.Y = iY;
                return (byte) 10;
            }
            char cCharAt = charSequenceT.charAt(iY);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.Y = iY;
                return eh9.W(cCharAt);
            }
            i = iY + 1;
        }
    }

    public String x(boolean z) {
        String strK;
        byte bW = w();
        if (z) {
            if (bW != 1 && bW != 0) {
                return null;
            }
            strK = m();
        } else {
            if (bW != 1) {
                return null;
            }
            strK = k();
        }
        this.i0 = strK;
        return strK;
    }

    public abstract int y(int i);

    public abstract int z();

    public s1(t98 t98Var, Iterator it) {
        this.X = (byte) 1;
        this.Z = t98Var;
        this.h0 = it;
        this.Y = t98Var.d().d;
        a();
    }

    public void o() {
    }
}
