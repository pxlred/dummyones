package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xc2 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public int c;
    public int d;
    public int e;
    public Object f;

    public xc2(cp cpVar, long j) {
        String str = cpVar.Y;
        n86 n86Var = new n86((byte) 0);
        n86Var.d = str;
        n86Var.b = -1;
        n86Var.c = -1;
        this.f = n86Var;
        this.b = q79.f(j);
        this.c = q79.e(j);
        this.d = -1;
        this.e = -1;
        int iF = q79.f(j);
        int iE = q79.e(j);
        if (iF < 0 || iF > str.length()) {
            ju1.m(u06.j(iF, str.length(), "start (", ") offset is outside of text region "));
            throw null;
        }
        if (iE < 0 || iE > str.length()) {
            ju1.m(u06.j(iE, str.length(), "end (", ") offset is outside of text region "));
            throw null;
        }
        if (iF <= iE) {
            return;
        }
        qi0.n(u06.j(iF, iE, "Do not set reversed range: ", " > "));
        throw null;
    }

    public void a(long j) {
        int i = this.d;
        long[] jArr = (long[]) this.f;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length < 0) {
                w57.m();
                return;
            }
            long[] jArr2 = new long[length];
            int length2 = jArr.length;
            int i2 = this.b;
            int i3 = length2 - i2;
            System.arraycopy(jArr, i2, jArr2, 0, i3);
            System.arraycopy((long[]) this.f, 0, jArr2, i3, i2);
            this.b = 0;
            int i4 = this.d;
            this.c = i4 - 1;
            this.f = jArr2;
            this.e = length - 1;
            i = i4;
            jArr = jArr2;
        }
        int i5 = (this.c + 1) & this.e;
        this.c = i5;
        jArr[i5] = j;
        this.d = i + 1;
    }

    public void b(int i, int i2) {
        long jA = or8.a(i, i2);
        ((n86) this.f).q(i, i2, "");
        long jW = m52.W(or8.a(this.b, this.c), jA);
        k(q79.f(jW));
        j(q79.e(jW));
        int i3 = this.d;
        if (i3 != -1) {
            long jW2 = m52.W(or8.a(i3, this.e), jA);
            if (q79.c(jW2)) {
                this.d = -1;
                this.e = -1;
            } else {
                this.d = q79.f(jW2);
                this.e = q79.e(jW2);
            }
        }
    }

    public long c() {
        if (this.d != 0) {
            return ((long[]) this.f)[this.b];
        }
        ju1.p();
        return 0L;
    }

    public char d(int i) {
        n86 n86Var = (n86) this.f;
        h21 h21Var = (h21) n86Var.e;
        if (h21Var == null) {
            return ((String) n86Var.d).charAt(i);
        }
        if (i < n86Var.b) {
            return ((String) n86Var.d).charAt(i);
        }
        int iE = h21Var.Y - h21Var.e();
        int i2 = n86Var.b;
        if (i >= iE + i2) {
            return ((String) n86Var.d).charAt(i - ((iE - n86Var.c) + i2));
        }
        int i3 = i - i2;
        int i4 = h21Var.Z;
        char[] cArr = (char[]) h21Var.i0;
        return i3 < i4 ? cArr[i3] : cArr[(i3 - i4) + h21Var.h0];
    }

    public q79 e() {
        int i = this.d;
        if (i != -1) {
            return new q79(or8.a(i, this.e));
        }
        return null;
    }

    public long f() {
        int i = this.d;
        if (i == 0) {
            ju1.p();
            return 0L;
        }
        long[] jArr = (long[]) this.f;
        int i2 = this.b;
        long j = jArr[i2];
        this.b = this.e & (i2 + 1);
        this.d = i - 1;
        return j;
    }

    public void g(int i, int i2, String str) {
        n86 n86Var = (n86) this.f;
        if (i < 0 || i > n86Var.e()) {
            ju1.m(u06.j(i, n86Var.e(), "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > n86Var.e()) {
            ju1.m(u06.j(i2, n86Var.e(), "end (", ") offset is outside of text region "));
            return;
        }
        if (i > i2) {
            qi0.n(u06.j(i, i2, "Do not set reversed range: ", " > "));
            return;
        }
        n86Var.q(i, i2, str);
        k(str.length() + i);
        j(str.length() + i);
        this.d = -1;
        this.e = -1;
    }

    public void h(int i, int i2) {
        n86 n86Var = (n86) this.f;
        if (i < 0 || i > n86Var.e()) {
            ju1.m(u06.j(i, n86Var.e(), "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > n86Var.e()) {
            ju1.m(u06.j(i2, n86Var.e(), "end (", ") offset is outside of text region "));
        } else if (i >= i2) {
            qi0.n(u06.j(i, i2, "Do not set reversed or empty range: ", " > "));
        } else {
            this.d = i;
            this.e = i2;
        }
    }

    public void i(int i, int i2) {
        n86 n86Var = (n86) this.f;
        if (i < 0 || i > n86Var.e()) {
            ju1.m(u06.j(i, n86Var.e(), "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > n86Var.e()) {
            ju1.m(u06.j(i2, n86Var.e(), "end (", ") offset is outside of text region "));
        } else if (i > i2) {
            qi0.n(u06.j(i, i2, "Do not set reversed range: ", " > "));
        } else {
            k(i);
            j(i2);
        }
    }

    public void j(int i) {
        if (!(i >= 0)) {
            hq3.a("Cannot set selectionEnd to a negative value: " + i);
        }
        this.c = i;
    }

    public void k(int i) {
        if (!(i >= 0)) {
            hq3.a("Cannot set selectionStart to a negative value: " + i);
        }
        this.b = i;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return ((n86) this.f).toString();
            default:
                return super.toString();
        }
    }

    public xc2() {
        this(16);
    }

    public xc2(int i) {
        w02.A(i >= 0 && i <= 1073741824);
        i = i == 0 ? 1 : i;
        i = Integer.bitCount(i) != 1 ? Integer.highestOneBit(i - 1) << 1 : i;
        this.b = 0;
        this.c = -1;
        this.d = 0;
        this.f = new long[i];
        this.e = i - 1;
    }
}
