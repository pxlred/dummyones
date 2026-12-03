package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class fi3 {
    public static final ll5 a = l68.m(il5.b, 24.0f);

    public static final void a(hl3 hl3Var, String str, ll5 ll5Var, long j, lf1 lf1Var, int i, int i2) {
        int i3;
        String str2;
        long j2;
        ll5 ll5Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-126890956);
        if ((i & 6) == 0) {
            i3 = (b33Var.g(hl3Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var.g(str) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= b33Var.g(ll5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= ((i2 & 8) == 0 && b33Var.f(j)) ? 2048 : 1024;
        }
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            b33Var.X();
            if ((i & 1) == 0 || b33Var.B()) {
                if (i4 != 0) {
                    ll5Var = il5.b;
                }
                if ((i2 & 8) != 0) {
                    j = ((p81) b33Var.k(yi1.a)).a;
                    i3 &= -7169;
                }
                ll5 ll5Var3 = ll5Var;
                long j3 = j;
                b33Var.r();
                str2 = str;
                b(ur8.g(hl3Var, b33Var), str2, ll5Var3, j3, b33Var, (i3 & 112) | 8 | (i3 & 896) | (i3 & 7168));
                ll5Var2 = ll5Var3;
                j2 = j3;
            } else {
                b33Var.V();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
                ll5 ll5Var32 = ll5Var;
                long j32 = j;
                b33Var.r();
                str2 = str;
                b(ur8.g(hl3Var, b33Var), str2, ll5Var32, j32, b33Var, (i3 & 112) | 8 | (i3 & 896) | (i3 & 7168));
                ll5Var2 = ll5Var32;
                j2 = j32;
            }
        } else {
            str2 = str;
            b33Var.V();
            j2 = j;
            ll5Var2 = ll5Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ei3(hl3Var, str2, ll5Var2, j2, i, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(d76 d76Var, String str, ll5 ll5Var, long j, lf1 lf1Var, int i) {
        int i2;
        ll5 ll5Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2142239481);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(d76Var) : b33Var.i(d76Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.g(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.g(ll5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.f(j) ? 2048 : 1024;
        }
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            b33Var.X();
            if ((i & 1) != 0 && !b33Var.B()) {
                b33Var.V();
            }
            b33Var.r();
            boolean z = (((i2 & 7168) ^ 3072) > 2048 && b33Var.f(j)) || (i2 & 3072) == 2048;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (z || objP == zh0Var) {
                objP = di9.a(j, k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u)) ? null : new ad0(j, 5);
                b33Var.k0(objP);
            }
            s81 s81Var = (s81) objP;
            ll5 ll5Var3 = il5.b;
            if (str != null) {
                b33Var.b0(-537002883);
                boolean z2 = (i2 & 112) == 32;
                Object objP2 = b33Var.P();
                if (z2 || objP2 == zh0Var) {
                    objP2 = new k52(str, (byte) 7);
                    b33Var.k0(objP2);
                }
                ll5 ll5VarB = nw7.b(ll5Var3, false, (h13) objP2);
                b33Var.q(false);
                ll5Var2 = ll5VarB;
            } else {
                b33Var.b0(-536844101);
                b33Var.q(false);
                ll5Var2 = ll5Var3;
            }
            if (!f68.a(d76Var.g(), 9205357640488583168L)) {
                long jG = d76Var.g();
                if (Float.isInfinite(Float.intBitsToFloat((int) (jG >> 32))) && Float.isInfinite(Float.intBitsToFloat((int) (jG & 4294967295L)))) {
                    ll5Var3 = a;
                }
                de0.a(y76.P(ll5Var.c(ll5Var3), d76Var, null, kj1.b, 0.0f, s81Var, 22).c(ll5Var2), b33Var, 0);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r11(d76Var, str, ll5Var, j, i);
        }
    }
}
