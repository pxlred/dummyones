package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ly5 implements dn2 {
    public fn2 a;
    public yn8 b;
    public boolean c;

    @Override // defpackage.dn2
    public final boolean b(en2 en2Var) {
        try {
            return g(en2Var);
        } catch (m86 unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0176 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0177  */
    @Override // defpackage.dn2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(en2 en2Var, nk nkVar) throws m86 {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            if (!g(en2Var)) {
                throw m86.a(null, "Failed to determine bitstream type");
            }
            en2Var.v();
        }
        byte b2 = 1;
        if (!this.c) {
            vc9 vc9VarE = this.a.E(0, 1);
            this.a.r();
            yn8 yn8Var = this.b;
            yn8Var.c = this.a;
            yn8Var.b = vc9VarE;
            yn8Var.d(true);
            this.c = true;
        }
        yn8 yn8Var2 = this.b;
        ny5 ny5Var = yn8Var2.a;
        i86 i86Var = (i86) ny5Var.e;
        yn8Var2.b.getClass();
        String str = ao9.a;
        byte b3 = yn8Var2.h;
        if (b3 != 0) {
            if (b3 == 1) {
                en2Var.w((int) yn8Var2.f);
                yn8Var2.h = (byte) 2;
                return 0;
            }
            if (b3 != 2) {
                if (b3 == 3) {
                    return -1;
                }
                w57.m();
                return 0;
            }
            long jA = yn8Var2.d.a(en2Var);
            if (jA >= 0) {
                nkVar.a = jA;
                return 1;
            }
            if (jA < -1) {
                yn8Var2.a(-(jA + 2));
            }
            if (!yn8Var2.l) {
                ht7 ht7VarE = yn8Var2.d.e();
                ht7VarE.getClass();
                yn8Var2.c.H(ht7VarE);
                yn8Var2.b.d(ht7VarE.g());
                yn8Var2.l = true;
            }
            if (yn8Var2.k <= 0 && !ny5Var.b(en2Var)) {
                yn8Var2.h = (byte) 3;
                return -1;
            }
            yn8Var2.k = 0L;
            long jB = yn8Var2.b(i86Var);
            if (jB >= 0) {
                long j = yn8Var2.g;
                if (j + jB >= yn8Var2.e) {
                    yn8Var2.b.e(i86Var.c, i86Var);
                    yn8Var2.b.a((j * 1000000) / yn8Var2.i, 1, i86Var.c, 0, null);
                    yn8Var2.e = -1L;
                }
            }
            yn8Var2.g += jB;
            return 0;
        }
        while (ny5Var.b(en2Var)) {
            long position = en2Var.getPosition();
            long j2 = yn8Var2.f;
            yn8Var2.k = position - j2;
            if (yn8Var2.c(i86Var, j2, yn8Var2.j)) {
                yn8Var2.f = en2Var.getPosition();
            } else {
                jx2 jx2Var = (jx2) yn8Var2.j.X;
                yn8Var2.i = jx2Var.H;
                if (!yn8Var2.m) {
                    yn8Var2.b.g(jx2Var);
                    yn8Var2.m = true;
                }
                ie0 ie0Var = (ie0) yn8Var2.j.Y;
                if (ie0Var != null) {
                    yn8Var2.d = ie0Var;
                } else {
                    if (en2Var.f() != -1) {
                        oy5 oy5Var = (oy5) ny5Var.d;
                        boolean z = (oy5Var.a & 4) != 0;
                        long j3 = yn8Var2.f;
                        long jF = en2Var.f();
                        long j4 = oy5Var.d + oy5Var.e;
                        long j5 = oy5Var.b;
                        b = 2;
                        yn8Var2.d = new gx1(yn8Var2, j3, jF, j4, j5, z);
                        yn8Var2.h = b;
                        bArr = i86Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        i86Var.L(i86Var.c, Arrays.copyOf(bArr, Math.max(65025, i86Var.c)));
                        return 0;
                    }
                    yn8Var2.d = new jm8(b2);
                }
                b = 2;
                yn8Var2.h = b;
                bArr = i86Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
        yn8Var2.h = (byte) 3;
        return -1;
    }

    @Override // defpackage.dn2
    public final void d(long j, long j2) {
        yn8 yn8Var = this.b;
        if (yn8Var != null) {
            ny5 ny5Var = yn8Var.a;
            oy5 oy5Var = (oy5) ny5Var.d;
            oy5Var.a = (short) 0;
            oy5Var.b = 0L;
            oy5Var.c = (short) 0;
            oy5Var.d = 0;
            oy5Var.e = 0;
            ((i86) ny5Var.e).K(0);
            ny5Var.b = -1;
            ny5Var.a = false;
            if (j == 0) {
                yn8Var.d(!yn8Var.l);
                return;
            }
            if (yn8Var.h != 0) {
                long j3 = (yn8Var.i * j2) / 1000000;
                yn8Var.e = j3;
                py5 py5Var = yn8Var.d;
                String str = ao9.a;
                py5Var.f(j3);
                yn8Var.h = (byte) 2;
            }
        }
    }

    @Override // defpackage.dn2
    public final void f(fn2 fn2Var) {
        this.a = fn2Var;
    }

    public final boolean g(en2 en2Var) {
        boolean zR;
        oy5 oy5Var = new oy5();
        if (oy5Var.a(en2Var, true) && (oy5Var.a & 2) == 2) {
            int iMin = Math.min(oy5Var.e, 8);
            i86 i86Var = new i86(iMin);
            en2Var.z(i86Var.a, 0, iMin);
            i86Var.N(0);
            if (i86Var.a() >= 5 && i86Var.A() == 127 && i86Var.C() == 1179402563) {
                this.b = new uq2();
                return true;
            }
            i86Var.N(0);
            try {
                zR = ut8.r(1, i86Var, true);
            } catch (m86 unused) {
                zR = false;
            }
            if (zR) {
                this.b = new hw9();
            } else {
                i86Var.N(0);
                if (n26.e(i86Var, n26.o)) {
                    this.b = new n26();
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.dn2
    public final void a() {
    }
}
