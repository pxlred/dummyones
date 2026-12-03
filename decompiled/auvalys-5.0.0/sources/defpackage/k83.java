package defpackage;

import java.util.Collections;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k83 implements jd2 {
    public final ut7 a;
    public String b;
    public vc9 c;
    public j83 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final as5 g = new as5(32);
    public final as5 h = new as5(33);
    public final as5 i = new as5(34);
    public final as5 j = new as5(39);
    public final as5 k = new as5(40);
    public long m = -9223372036854775807L;
    public final i86 n = new i86();

    public k83(ut7 ut7Var) {
        this.a = ut7Var;
    }

    public final void a(int i, int i2, long j, long j2) {
        o80 o80Var = this.a.d;
        j83 j83Var = this.d;
        boolean z = this.e;
        if (j83Var.j && j83Var.g) {
            j83Var.m = j83Var.c;
            j83Var.j = false;
        } else if (j83Var.h || j83Var.g) {
            if (z && j83Var.i) {
                j83Var.a(i + ((int) (j - j83Var.b)));
            }
            j83Var.k = j83Var.b;
            j83Var.l = j83Var.e;
            j83Var.m = j83Var.c;
            j83Var.i = true;
        }
        if (!this.e) {
            as5 as5Var = this.g;
            as5Var.b(i2);
            as5 as5Var2 = this.h;
            as5Var2.b(i2);
            as5 as5Var3 = this.i;
            as5Var3.b(i2);
            if (as5Var.c && as5Var2.c && as5Var3.c) {
                String str = this.b;
                int i3 = as5Var.e;
                byte[] bArr = new byte[as5Var2.e + i3 + as5Var3.e];
                System.arraycopy(as5Var.d, 0, bArr, 0, i3);
                System.arraycopy(as5Var2.d, 0, bArr, as5Var.e, as5Var2.e);
                System.arraycopy(as5Var3.d, 0, bArr, as5Var.e + as5Var2.e, as5Var3.e);
                String strA = null;
                fs5 fs5VarD0 = oz.D0(as5Var2.d, 3, as5Var2.e, null);
                cs5 cs5Var = fs5VarD0.b;
                if (cs5Var != null) {
                    strA = a71.a(cs5Var.a, cs5Var.c, cs5Var.d, cs5Var.f, cs5Var.b, cs5Var.e);
                }
                ix2 ix2Var = new ix2();
                ix2Var.a = str;
                ix2Var.m = tj5.k("video/mp2t");
                ix2Var.n = tj5.k("video/hevc");
                ix2Var.j = strA;
                ix2Var.u = fs5VarD0.f;
                ix2Var.v = fs5VarD0.g;
                ix2Var.w = fs5VarD0.h;
                ix2Var.x = fs5VarD0.i;
                ix2Var.D = new v81(fs5VarD0.l, fs5VarD0.m, fs5VarD0.n, null, fs5VarD0.d + 8, fs5VarD0.e + 8);
                ix2Var.A = fs5VarD0.j;
                ix2Var.p = fs5VarD0.k;
                ix2Var.E = fs5VarD0.a + 1;
                ix2Var.q = Collections.singletonList(bArr);
                jx2 jx2Var = new jx2(ix2Var);
                this.c.g(jx2Var);
                int i4 = jx2Var.q;
                w02.L(i4 != -1);
                o80Var.f(i4);
                this.e = true;
            }
        }
        as5 as5Var4 = this.j;
        boolean zB = as5Var4.b(i2);
        i86 i86Var = this.n;
        if (zB) {
            i86Var.L(oz.Q0(as5Var4.e, as5Var4.d), as5Var4.d);
            i86Var.O(5);
            o80Var.a(j2, i86Var);
        }
        as5 as5Var5 = this.k;
        if (as5Var5.b(i2)) {
            i86Var.L(oz.Q0(as5Var5.e, as5Var5.d), as5Var5.d);
            i86Var.O(5);
            o80Var.a(j2, i86Var);
        }
    }

    @Override // defpackage.jd2
    public final void b(i86 i86Var) {
        int i;
        this.c.getClass();
        String str = ao9.a;
        while (i86Var.a() > 0) {
            int i2 = i86Var.b;
            int i3 = i86Var.c;
            byte[] bArr = i86Var.a;
            this.l += i86Var.a();
            this.c.e(i86Var.a(), i86Var);
            while (i2 < i3) {
                int iI0 = oz.i0(bArr, i2, i3, this.f);
                if (iI0 == i3) {
                    c(bArr, i2, i3);
                    return;
                }
                int i4 = (bArr[iI0 + 3] & 126) >> 1;
                if (iI0 <= 0 || bArr[iI0 - 1] != 0) {
                    i = 3;
                } else {
                    iI0--;
                    i = 4;
                }
                int i5 = iI0;
                int i6 = i;
                int i7 = i5 - i2;
                if (i7 > 0) {
                    c(bArr, i2, i5);
                }
                int i8 = i3 - i5;
                long j = this.l - i8;
                a(i8, i7 < 0 ? -i7 : 0, j, this.m);
                h(i8, i4, j, this.m);
                i2 = i5 + i6;
            }
        }
    }

    public final void c(byte[] bArr, int i, int i2) {
        j83 j83Var = this.d;
        if (j83Var.f) {
            int i3 = j83Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                j83Var.g = (bArr[i4] & 128) != 0;
                j83Var.f = false;
            } else {
                j83Var.d = (i2 - i) + i3;
            }
        }
        if (!this.e) {
            this.g.a(bArr, i, i2);
            this.h.a(bArr, i, i2);
            this.i.a(bArr, i, i2);
        }
        this.j.a(bArr, i, i2);
        this.k.a(bArr, i, i2);
    }

    @Override // defpackage.jd2
    public final void d() {
        this.l = 0L;
        this.m = -9223372036854775807L;
        oz.c0(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.b(0);
        j83 j83Var = this.d;
        if (j83Var != null) {
            j83Var.f = false;
            j83Var.g = false;
            j83Var.h = false;
            j83Var.i = false;
            j83Var.j = false;
        }
    }

    @Override // defpackage.jd2
    public final void e(boolean z) {
        this.c.getClass();
        String str = ao9.a;
        if (z) {
            this.a.d.b(0);
            a(0, 0, this.l, this.m);
            h(0, 48, this.l, this.m);
        }
    }

    @Override // defpackage.jd2
    public final void f(int i, long j) {
        this.m = j;
    }

    @Override // defpackage.jd2
    public final void g(fn2 fn2Var, pg9 pg9Var) {
        pg9Var.a();
        pg9Var.b();
        this.b = pg9Var.e;
        pg9Var.b();
        vc9 vc9VarE = fn2Var.E(pg9Var.d, 2);
        this.c = vc9VarE;
        this.d = new j83(vc9VarE);
        this.a.b(fn2Var, pg9Var);
    }

    public final void h(int i, int i2, long j, long j2) {
        j83 j83Var = this.d;
        boolean z = this.e;
        j83Var.g = false;
        j83Var.h = false;
        j83Var.e = j2;
        j83Var.d = 0;
        j83Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (j83Var.i && !j83Var.j) {
                if (z) {
                    j83Var.a(i);
                }
                j83Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                j83Var.h = !j83Var.j;
                j83Var.j = true;
            }
        }
        boolean z2 = i2 >= 16 && i2 <= 21;
        j83Var.c = z2;
        j83Var.f = z2 || i2 <= 9;
        if (!this.e) {
            this.g.d(i2);
            this.h.d(i2);
            this.i.d(i2);
        }
        this.j.d(i2);
        this.k.d(i2);
    }
}
