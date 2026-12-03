package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dp8 extends mj7 implements d34 {
    public final ww6 A;
    public int B;
    public ln0 C;
    public final c34 D;
    public final j34 E;
    public final u24 x;
    public final v1a y;
    public final s1 z;

    public dp8(u24 u24Var, v1a v1aVar, s1 s1Var, tx7 tx7Var, ln0 ln0Var) {
        tx7Var.getClass();
        this.x = u24Var;
        this.y = v1aVar;
        this.z = s1Var;
        this.A = u24Var.b;
        this.B = -1;
        this.C = ln0Var;
        c34 c34Var = u24Var.a;
        this.D = c34Var;
        this.E = c34Var.d ? null : new j34(tx7Var);
    }

    @Override // defpackage.mj7, defpackage.pt1
    public final short B() {
        s1 s1Var = this.z;
        long j = s1Var.j();
        short s = (short) j;
        if (j == s) {
            return s;
        }
        s1.r(s1Var, "Failed to parse short for input '" + j + '\'', 0, null, 6);
        throw null;
    }

    @Override // defpackage.mj7, defpackage.pt1
    public final float C() throws NumberFormatException {
        s1 s1Var = this.z;
        String strM = s1Var.m();
        try {
            float f = Float.parseFloat(strM);
            if (Math.abs(f) <= Float.MAX_VALUE) {
                return f;
            }
            s1.r(s1Var, e32.D(Float.valueOf(f), null), 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            s1.r(s1Var, yf9.f('\'', "Failed to parse type 'float' for input '", strM), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.mj7, defpackage.pt1
    public final double E() throws NumberFormatException {
        s1 s1Var = this.z;
        String strM = s1Var.m();
        try {
            double d = Double.parseDouble(strM);
            if (Math.abs(d) <= Double.MAX_VALUE) {
                return d;
            }
            s1.r(s1Var, e32.D(Double.valueOf(d), null), 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            s1.r(s1Var, yf9.f('\'', "Failed to parse type 'double' for input '", strM), 0, null, 6);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0137  */
    @Override // defpackage.pt1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(w44 w44Var) {
        String message;
        String strA;
        u24 u24Var = this.x;
        s1 s1Var = this.z;
        jn2 jn2Var = (jn2) s1Var.h0;
        w44Var.getClass();
        try {
        } catch (qk5 e) {
            message = e.getMessage();
            message.getClass();
            if (!rp8.R(message, "at path", false)) {
            }
        }
        if (!(w44Var instanceof kr7)) {
            return w44Var.a(this);
        }
        String strU = o32.u(u24Var, ((kr7) w44Var).d());
        String strV = s1Var.v(strU, this.D.c);
        if (strV != null) {
            try {
                w44 w44VarT = t32.t((kr7) w44Var, this, strV);
                ln0 ln0Var = new ln0();
                ln0Var.Y = strU;
                this.C = ln0Var;
                return w44VarT.a(this);
            } catch (yx7 e2) {
                String message2 = e2.getMessage();
                message2.getClass();
                String strN0 = rp8.n0(rp8.w0(message2, '\n'), ".");
                String message3 = e2.getMessage();
                message3.getClass();
                s1.r(s1Var, strN0, 0, rp8.t0('\n', message3, ""), 2);
                throw null;
            }
        }
        String strU2 = o32.u(u24Var, ((kr7) w44Var).d());
        h34 h34VarH = h();
        String strA2 = ((kr7) w44Var).d().a();
        if (!(h34VarH instanceof x34)) {
            throw new f34(e32.m(-1, "Expected " + dd7.a(x34.class).c() + ", but had " + dd7.a(h34VarH.getClass()).c() + " as the serialized body of " + strA2, jn2Var.a(), null, u24Var.a.j ? e32.C(h34VarH.toString(), -1).toString() : null));
        }
        x34 x34Var = (x34) h34VarH;
        h34 h34Var = (h34) x34Var.get(strU2);
        if (h34Var != null) {
            c44 c44VarG = i34.g(h34Var);
            strA = c44VarG instanceof u34 ? null : c44VarG.a();
        }
        try {
            return tm8.e(u24Var, strU2, x34Var, t32.t((kr7) w44Var, this, strA));
        } catch (yx7 e3) {
            String message4 = e3.getMessage();
            message4.getClass();
            throw new f34(e32.m(-1, message4, null, null, u24Var.a.j ? e32.C(x34Var.toString(), -1).toString() : null));
        }
        message = e.getMessage();
        message.getClass();
        if (!rp8.R(message, "at path", false)) {
            throw e;
        }
        throw new qk5(e.getMessage() + " at path: " + jn2Var.a(), e, e.X, e.Y);
    }

    @Override // defpackage.mj7, defpackage.pt1
    public final boolean c() {
        boolean z;
        boolean z2;
        s1 s1Var = this.z;
        int iZ = s1Var.z();
        if (iZ == s1Var.t().length()) {
            s1.r(s1Var, "EOF", 0, null, 6);
            throw null;
        }
        if (s1Var.t().charAt(iZ) == '\"') {
            iZ++;
            z = true;
        } else {
            z = false;
        }
        int iY = s1Var.y(iZ);
        if (iY >= s1Var.t().length() || iY == -1) {
            s1.r(s1Var, "EOF", 0, null, 6);
            throw null;
        }
        int i = iY + 1;
        int iCharAt = s1Var.t().charAt(iY) | ' ';
        if (iCharAt == 102) {
            s1Var.e(i, "alse");
            z2 = false;
        } else {
            if (iCharAt != 116) {
                s1.r(s1Var, "Expected valid boolean literal prefix, but had '" + s1Var.m() + '\'', 0, null, 6);
                throw null;
            }
            s1Var.e(i, "rue");
            z2 = true;
        }
        if (!z) {
            return z2;
        }
        if (s1Var.Y == s1Var.t().length()) {
            s1.r(s1Var, "EOF", 0, null, 6);
            throw null;
        }
        if (s1Var.t().charAt(s1Var.Y) == '\"') {
            s1Var.Y++;
            return z2;
        }
        s1.r(s1Var, "Expected closing quotation mark", 0, null, 6);
        throw null;
    }

    @Override // defpackage.mj7, defpackage.pt1
    public final char d() {
        s1 s1Var = this.z;
        String strM = s1Var.m();
        if (strM.length() == 1) {
            return strM.charAt(0);
        }
        s1.r(s1Var, yf9.f('\'', "Expected single char, but got '", strM), 0, null, 6);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x0122, code lost:
    
        if (r15 == null) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0124, code lost:
    
        r0 = r15.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0128, code lost:
    
        if (r11 >= 64) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x012a, code lost:
    
        r0.a |= 1 << r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0133, code lost:
    
        r1 = (r11 >>> 6) - 1;
        r0 = (long[]) r0.d;
        r0[r1] = r0[r1] | (1 << (r11 & 63));
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.rf1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(tx7 tx7Var) {
        String strN;
        int i;
        byte b;
        byte b2;
        char c;
        String strX;
        s1 s1Var = this.z;
        jn2 jn2Var = (jn2) s1Var.h0;
        tx7Var.getClass();
        v1a v1aVar = this.y;
        int iOrdinal = v1aVar.ordinal();
        char c2 = ':';
        int i2 = 0;
        zB = false;
        boolean zB = false;
        boolean z = true;
        int iR = -1;
        if (iOrdinal == 0) {
            boolean zB2 = s1Var.B();
            while (true) {
                boolean zD = s1Var.d();
                j34 j34Var = this.E;
                if (zD) {
                    c34 c34Var = this.D;
                    boolean z2 = c34Var.c;
                    strN = z2 ? s1Var.n() : s1Var.f();
                    s1Var.i(c2);
                    u24 u24Var = this.x;
                    i = iR;
                    iR = st3.r(tx7Var, u24Var, strN);
                    if (iR == -3) {
                        b = z;
                        zB2 = false;
                    } else {
                        if (!c34Var.f) {
                            break;
                        }
                        boolean zK = tx7Var.k(iR);
                        tx7 tx7VarJ = tx7Var.j(iR);
                        if (zK && !tx7VarJ.c() && s1Var.C(z)) {
                            b = z;
                        } else {
                            b = z;
                            if (!tt3.o0(tx7VarJ.e(), xx7.i) || ((tx7VarJ.c() && s1Var.C(false)) || (strX = s1Var.x(z2)) == null)) {
                                break;
                            }
                            int iR2 = st3.r(tx7VarJ, u24Var, strX);
                            byte b3 = (u24Var.a.d || !tx7VarJ.c()) ? (byte) 0 : b;
                            if (iR2 != -3 || (!zK && b3 == 0)) {
                                break;
                            }
                            s1Var.k();
                        }
                        zB2 = s1Var.B();
                        z = false;
                    }
                    if (z) {
                        if (!st3.v(u24Var, tx7Var)) {
                            ln0 ln0Var = this.C;
                            if (ln0Var == null || !tt3.o0(ln0Var.Y, strN)) {
                                break;
                            }
                            ln0Var.Y = null;
                        }
                        ArrayList arrayList = new ArrayList();
                        byte bW = s1Var.w();
                        if (bW == 8 || bW == 6) {
                            while (true) {
                                byte bW2 = s1Var.w();
                                b2 = b;
                                if (bW2 != b2) {
                                    c = 6;
                                    if (bW2 == 8 || bW2 == 6) {
                                        arrayList.add(Byte.valueOf(bW2));
                                    } else if (bW2 == 9) {
                                        if (((Number) i81.R0(arrayList)).byteValue() != 8) {
                                            s1.r(s1Var, "found ] instead of }", 0, null, 6);
                                            throw null;
                                        }
                                        n81.y0(arrayList);
                                    } else if (bW2 == 7) {
                                        if (((Number) i81.R0(arrayList)).byteValue() != 6) {
                                            s1.r(s1Var, "found } instead of ]", 0, null, 6);
                                            throw null;
                                        }
                                        n81.y0(arrayList);
                                    } else if (bW2 == 10) {
                                        s1.r(s1Var, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6);
                                        throw null;
                                    }
                                    s1Var.g();
                                    if (arrayList.size() == 0) {
                                        break;
                                    }
                                } else if (z2) {
                                    s1Var.m();
                                } else {
                                    s1Var.f();
                                }
                                b = b2;
                            }
                        } else {
                            s1Var.m();
                            b2 = b;
                            c = 6;
                        }
                        zB2 = s1Var.B();
                        z = b2;
                        iR = i;
                        c2 = ':';
                    } else {
                        iR = i;
                        z = b;
                        c2 = ':';
                    }
                } else {
                    int i3 = iR;
                    if (zB2) {
                        e32.y(s1Var, "object");
                        throw null;
                    }
                    if (j34Var != null) {
                        id2 id2Var = j34Var.a;
                        bm0 bm0Var = (bm0) id2Var.c;
                        tx7 tx7Var2 = (tx7) id2Var.b;
                        int iF = tx7Var2.f();
                        while (true) {
                            long j = id2Var.a;
                            if (j != -1) {
                                int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j);
                                id2Var.a |= 1 << iNumberOfTrailingZeros;
                                if (((Boolean) bm0Var.l(tx7Var2, Integer.valueOf(iNumberOfTrailingZeros))).booleanValue()) {
                                    iR = iNumberOfTrailingZeros;
                                    break;
                                }
                            } else if (iF > 64) {
                                long[] jArr = (long[]) id2Var.d;
                                int length = jArr.length;
                                loop3: while (i2 < length) {
                                    int i4 = i2 + 1;
                                    int i5 = i4 * 64;
                                    long j2 = jArr[i2];
                                    while (j2 != -1) {
                                        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j2);
                                        j2 |= 1 << iNumberOfTrailingZeros2;
                                        int i6 = iNumberOfTrailingZeros2 + i5;
                                        if (((Boolean) bm0Var.l(tx7Var2, Integer.valueOf(i6))).booleanValue()) {
                                            jArr[i2] = j2;
                                            iR = i6;
                                            break loop3;
                                        }
                                    }
                                    jArr[i2] = j2;
                                    i2 = i4;
                                }
                            }
                        }
                    } else {
                        iR = i3;
                    }
                }
            }
            int i7 = jn2Var.b;
            int[] iArr = (int[]) jn2Var.e;
            if (iArr[i7] == -2) {
                iArr[i7] = i;
                i7--;
                jn2Var.b = i7;
            }
            if (i7 != i) {
                jn2Var.b = i7 + i;
            }
            s1Var.q(yf9.f('\'', "Encountered an unknown key '", strN), rp8.h0(s1Var.A(0, s1Var.Y), strN, 6), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.");
            throw null;
        }
        if (iOrdinal != 2) {
            boolean zB3 = s1Var.B();
            if (s1Var.d()) {
                int i8 = this.B;
                if (i8 != -1 && !zB3) {
                    s1.r(s1Var, "Expected end of the array or comma", 0, null, 6);
                    throw null;
                }
                iR = i8 + 1;
                this.B = iR;
            } else if (zB3) {
                e32.y(s1Var, "array");
                throw null;
            }
        } else {
            int i9 = this.B;
            Object[] objArr = i9 % 2 != 0;
            if (objArr != true) {
                s1Var.i(':');
            } else if (i9 != -1) {
                zB = s1Var.B();
            }
            if (s1Var.d()) {
                if (objArr != false) {
                    int i10 = this.B;
                    int i11 = s1Var.Y;
                    if (i10 == -1) {
                        if (zB) {
                            s1.r(s1Var, "Unexpected leading comma", i11, null, 4);
                            throw null;
                        }
                    } else if (!zB) {
                        s1.r(s1Var, "Expected comma after the key-value pair", i11, null, 4);
                        throw null;
                    }
                }
                iR = this.B + 1;
                this.B = iR;
            } else if (zB) {
                e32.y(s1Var, "object");
                throw null;
            }
        }
        if (v1aVar != v1a.i0) {
            ((int[]) jn2Var.e)[jn2Var.b] = iR;
        }
        return iR;
    }

    @Override // defpackage.d34
    public final h34 h() {
        return new mo9(this.x.a, this.z).b();
    }

    @Override // defpackage.mj7, defpackage.pt1
    public final int k() {
        s1 s1Var = this.z;
        long j = s1Var.j();
        int i = (int) j;
        if (j == i) {
            return i;
        }
        s1.r(s1Var, "Failed to parse int for input '" + j + '\'', 0, null, 6);
        throw null;
    }

    @Override // defpackage.mj7, defpackage.rf1
    public final void m(tx7 tx7Var) {
        tx7Var.getClass();
        if (tx7Var.f() == 0 && st3.v(this.x, tx7Var)) {
            while (f(tx7Var) != -1) {
            }
        }
        s1 s1Var = this.z;
        if (s1Var.B()) {
            e32.y(s1Var, "");
            throw null;
        }
        s1Var.i(this.y.Y);
        jn2 jn2Var = (jn2) s1Var.h0;
        int i = jn2Var.b;
        int[] iArr = (int[]) jn2Var.e;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            i--;
            jn2Var.b = i;
        }
        if (i != -1) {
            jn2Var.b = i - 1;
        }
    }

    @Override // defpackage.rf1
    public final ww6 n() {
        return this.A;
    }

    @Override // defpackage.mj7, defpackage.pt1
    public final pt1 o(tx7 tx7Var) {
        tx7Var.getClass();
        return fp8.a(tx7Var) ? new e34(this.z, this.x) : this;
    }

    @Override // defpackage.mj7, defpackage.rf1
    public final Object p(tx7 tx7Var, int i, w44 w44Var, Object obj) {
        jn2 jn2Var = (jn2) this.z.h0;
        tx7Var.getClass();
        w44Var.getClass();
        boolean z = this.y == v1a.i0 && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) jn2Var.e;
            int i2 = jn2Var.b;
            if (iArr[i2] == -2) {
                ((Object[]) jn2Var.d)[i2] = u02.w0;
            }
        }
        Object objA = a(w44Var);
        if (z) {
            int[] iArr2 = (int[]) jn2Var.e;
            int i3 = jn2Var.b;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                jn2Var.b = i4;
                if (i4 == ((Object[]) jn2Var.d).length) {
                    jn2Var.c();
                }
            }
            Object[] objArr = (Object[]) jn2Var.d;
            int i5 = jn2Var.b;
            objArr[i5] = ((c34) jn2Var.c).j ? objA : u02.v0;
            ((int[]) jn2Var.e)[i5] = -2;
        }
        return objA;
    }

    @Override // defpackage.mj7, defpackage.pt1
    public final String r() {
        boolean z = this.D.c;
        s1 s1Var = this.z;
        return z ? s1Var.n() : s1Var.k();
    }

    @Override // defpackage.mj7, defpackage.pt1
    public final rf1 s(tx7 tx7Var) {
        tx7Var.getClass();
        u24 u24Var = this.x;
        v1a v1aVarW = sp8.w(u24Var, tx7Var);
        s1 s1Var = this.z;
        jn2 jn2Var = (jn2) s1Var.h0;
        int i = jn2Var.b + 1;
        jn2Var.b = i;
        if (i == ((Object[]) jn2Var.d).length) {
            jn2Var.c();
        }
        ((Object[]) jn2Var.d)[i] = tx7Var;
        s1Var.i(v1aVarW.X);
        if (s1Var.w() != 4) {
            int iOrdinal = v1aVarW.ordinal();
            return (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) ? new dp8(u24Var, v1aVarW, s1Var, tx7Var, this.C) : (this.y == v1aVarW && u24Var.a.d) ? this : new dp8(u24Var, v1aVarW, s1Var, tx7Var, this.C);
        }
        s1.r(s1Var, "Unexpected leading comma", 0, null, 6);
        throw null;
    }

    @Override // defpackage.mj7, defpackage.pt1
    public final int t(tx7 tx7Var) {
        tx7Var.getClass();
        return st3.s(tx7Var, this.x, r(), " at path ".concat(((jn2) this.z.h0).a()));
    }

    @Override // defpackage.mj7, defpackage.pt1
    public final long u() {
        return this.z.j();
    }

    @Override // defpackage.mj7, defpackage.pt1
    public final boolean v() {
        j34 j34Var = this.E;
        return ((j34Var != null ? j34Var.b : false) || this.z.C(true)) ? false : true;
    }

    @Override // defpackage.d34
    public final u24 x() {
        return this.x;
    }

    @Override // defpackage.mj7, defpackage.pt1
    public final byte z() {
        s1 s1Var = this.z;
        long j = s1Var.j();
        byte b = (byte) j;
        if (j == b) {
            return b;
        }
        s1.r(s1Var, "Failed to parse byte for input '" + j + '\'', 0, null, 6);
        throw null;
    }
}
