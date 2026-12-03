package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ay2 {
    public final vc9 a;
    public wc9 d;
    public ox1 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final jx2 j;
    public boolean m;
    public final rc9 b = new rc9();
    public final i86 c = new i86();
    public final i86 k = new i86(1);
    public final i86 l = new i86();

    public ay2(vc9 vc9Var, wc9 wc9Var, ox1 ox1Var, jx2 jx2Var) {
        this.a = vc9Var;
        this.d = wc9Var;
        this.e = ox1Var;
        this.j = jx2Var;
        this.d = wc9Var;
        this.e = ox1Var;
        vc9Var.g(jx2Var);
        e();
    }

    public final int a() {
        int i = !this.m ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? 1073741824 | i : i;
    }

    public final qc9 b() {
        if (!this.m) {
            return null;
        }
        rc9 rc9Var = this.b;
        ox1 ox1Var = rc9Var.a;
        String str = ao9.a;
        int i = ox1Var.a;
        qc9 qc9Var = rc9Var.m;
        if (qc9Var == null) {
            qc9Var = this.d.a.l[i];
        }
        if (qc9Var == null || !qc9Var.a) {
            return null;
        }
        return qc9Var;
    }

    public final boolean c() {
        this.f++;
        if (!this.m) {
            return false;
        }
        int i = this.g + 1;
        this.g = i;
        int[] iArr = this.b.g;
        int i2 = this.h;
        if (i != iArr[i2]) {
            return true;
        }
        this.h = i2 + 1;
        this.g = 0;
        return false;
    }

    public final int d(int i, int i2) {
        i86 i86Var;
        qc9 qc9VarB = b();
        if (qc9VarB == null) {
            return 0;
        }
        int length = qc9VarB.d;
        rc9 rc9Var = this.b;
        if (length != 0) {
            i86Var = rc9Var.n;
        } else {
            byte[] bArr = qc9VarB.e;
            String str = ao9.a;
            int length2 = bArr.length;
            i86 i86Var2 = this.l;
            i86Var2.L(length2, bArr);
            length = bArr.length;
            i86Var = i86Var2;
        }
        boolean z = rc9Var.k && rc9Var.l[this.f];
        boolean z2 = z || i2 != 0;
        i86 i86Var3 = this.k;
        i86Var3.a[0] = (byte) ((z2 ? 128 : 0) | length);
        i86Var3.N(0);
        vc9 vc9Var = this.a;
        vc9Var.b(i86Var3, 1, 1);
        vc9Var.b(i86Var, length, 1);
        if (!z2) {
            return length + 1;
        }
        i86 i86Var4 = this.c;
        if (!z) {
            i86Var4.K(8);
            byte[] bArr2 = i86Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & 255);
            bArr2[4] = (byte) ((i >> 24) & 255);
            bArr2[5] = (byte) ((i >> 16) & 255);
            bArr2[6] = (byte) ((i >> 8) & 255);
            bArr2[7] = (byte) (i & 255);
            vc9Var.b(i86Var4, 8, 1);
            return length + 9;
        }
        i86 i86Var5 = rc9Var.n;
        int iH = i86Var5.H();
        i86Var5.O(-2);
        int i3 = (iH * 6) + 2;
        if (i2 != 0) {
            i86Var4.K(i3);
            byte[] bArr3 = i86Var4.a;
            i86Var5.k(bArr3, 0, i3);
            int i4 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i4 >> 8) & 255);
            bArr3[3] = (byte) (i4 & 255);
        } else {
            i86Var4 = i86Var5;
        }
        vc9Var.b(i86Var4, i3, 1);
        return length + 1 + i3;
    }

    public final void e() {
        rc9 rc9Var = this.b;
        rc9Var.d = 0;
        rc9Var.p = 0L;
        rc9Var.q = false;
        rc9Var.k = false;
        rc9Var.o = false;
        rc9Var.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.m = false;
    }
}
