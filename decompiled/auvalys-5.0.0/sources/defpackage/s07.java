package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s07 {
    public static final s07 a = new s07();
    public static final fk7 b = hk7.a;
    public static final float c = 80.0f;
    public static final float d = 80.0f;
    public static final float e = 3.0f;

    public final void a(final b17 b17Var, final boolean z, final ll5 ll5Var, long j, long j2, float f, lf1 lf1Var, final int i) {
        final long j3;
        final long j4;
        final float f2;
        int i2;
        float f3;
        final long j5;
        long j6;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1076870256);
        int i3 = i | (b33Var.g(b17Var) ? 4 : 2) | (b33Var.h(z) ? 32 : 16) | (b33Var.g(ll5Var) ? 256 : 128) | 74752;
        if (b33Var.S(i3 & 1, (599187 & i3) != 599186)) {
            b33Var.X();
            if ((i & 1) == 0 || b33Var.B()) {
                rb2 rb2Var = j75.b;
                long j7 = ((h75) b33Var.k(rb2Var)).a.G;
                long j8 = ((h75) b33Var.k(rb2Var)).a.s;
                i2 = i3 & (-523265);
                f3 = d;
                j5 = j8;
                j6 = j7;
            } else {
                b33Var.V();
                i2 = i3 & (-523265);
                j6 = j;
                j5 = j2;
                f3 = f;
            }
            b33Var.r();
            b(b17Var, z, ll5Var, f3, null, j6, 0.0f, rw.Y(298232649, new x13() { // from class: l07
                @Override // defpackage.x13
                public final Object d(Object obj, Object obj2, Object obj3) {
                    lf1 lf1Var2 = (lf1) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    byte b2 = 1;
                    b33 b33Var2 = (b33) lf1Var2;
                    if (b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                        l6a.e(Boolean.valueOf(z), null, d6.g0(3, b33Var2), null, rw.Y(-2064098104, new wu(b2, j5, b17Var), b33Var2), b33Var2, 24576, 10);
                    } else {
                        b33Var2.V();
                    }
                    return dj9.a;
                }
            }, b33Var), b33Var, (i2 & 896) | (i2 & 14) | 12582912 | (i2 & 112) | 100663296);
            f2 = f3;
            j3 = j6;
            j4 = j5;
        } else {
            b33Var.V();
            j3 = j;
            j4 = j2;
            f2 = f;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(b17Var, z, ll5Var, j3, j4, f2, i) { // from class: m07
                public final /* synthetic */ b17 Y;
                public final /* synthetic */ boolean Z;
                public final /* synthetic */ ll5 h0;
                public final /* synthetic */ long i0;
                public final /* synthetic */ long j0;
                public final /* synthetic */ float k0;

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(1572865);
                    this.X.a(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public final void b(final b17 b17Var, final boolean z, final ll5 ll5Var, final float f, p08 p08Var, final long j, float f2, final ce1 ce1Var, lf1 lf1Var, final int i) {
        final b17 b17Var2;
        int i2;
        s07 s07Var;
        final p08 p08Var2;
        final float f3;
        int i3;
        p08 p08Var3;
        Object obj;
        ll5 ll5Var2;
        final p08 p08Var4;
        boolean z2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1341144489);
        if ((i & 6) == 0) {
            b17Var2 = b17Var;
            i2 = (b33Var.g(b17Var2) ? 4 : 2) | i;
        } else {
            b17Var2 = b17Var;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.g(ll5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.d(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= b33Var.f(j) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= b33Var.i(ce1Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            s07Var = this;
            i2 |= b33Var.g(s07Var) ? 67108864 : 33554432;
        } else {
            s07Var = this;
        }
        if (b33Var.S(i2 & 1, (38347923 & i2) != 38347922)) {
            b33Var.X();
            if ((i & 1) == 0 || b33Var.B()) {
                i3 = i2 & (-3727361);
                p08Var3 = b;
                f3 = e;
            } else {
                b33Var.V();
                i3 = i2 & (-3727361);
                p08Var3 = p08Var;
                f3 = f2;
            }
            int i4 = i3;
            b33Var.r();
            ll5 ll5VarM = l68.m(ll5Var, 40.0f);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new n07((byte) 0);
                b33Var.k0(objP);
            }
            ll5 ll5VarM2 = y06.M(ll5VarM, (h13) objP);
            boolean zD = ((i4 & 112) == 32) | ((i4 & 14) == 4) | ((((i4 & 7168) ^ 3072) > 2048 && b33Var.d(f)) || (i4 & 3072) == 2048) | b33Var.d(f3) | b33Var.g(p08Var3);
            Object objP2 = b33Var.P();
            if (zD || objP2 == zh0Var) {
                ll5Var2 = ll5VarM2;
                p08Var4 = p08Var3;
                z2 = true;
                obj = new x13() { // from class: o07
                    @Override // defpackage.x13
                    public final Object d(Object obj2, Object obj3, Object obj4) {
                        final ud6 ud6VarS = ((x75) obj3).S(((qi1) obj4).a);
                        int i5 = ud6VarS.X;
                        int i6 = ud6VarS.Y;
                        final b17 b17Var3 = b17Var2;
                        final boolean z3 = z;
                        final float f4 = f;
                        final float f5 = f3;
                        final p08 p08Var5 = p08Var4;
                        return ((e85) obj2).c0(i5, i6, he2.X, new h13() { // from class: r07
                            @Override // defpackage.h13
                            public final Object b(Object obj5) {
                                td6.G((td6) obj5, ud6VarS, 0, 0, new vs5(b17Var3, z3, f4, f5, p08Var5, (byte) 2), 4);
                                return dj9.a;
                            }
                        });
                    }
                };
                b33Var.k0(obj);
            } else {
                ll5Var2 = ll5VarM2;
                obj = objP2;
                p08Var4 = p08Var3;
                z2 = true;
            }
            ll5 ll5VarH = bi1.h(y76.O(ll5Var2, (x13) obj), j, p08Var4);
            int i5 = ((i4 >> 12) & 7168) | 48;
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            ce1Var.d(pe0.a, b33Var, Integer.valueOf(((i5 >> 6) & 112) | 6));
            b33Var.q(z2);
            p08Var2 = p08Var4;
        } else {
            b33Var.V();
            p08Var2 = p08Var;
            f3 = f2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final s07 s07Var2 = s07Var;
            zb7VarU.d = new v13() { // from class: p07
                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    this.X.b(b17Var, z, ll5Var, f, p08Var2, j, f3, ce1Var, (lf1) obj2, o42.t0(i | 1));
                    return dj9.a;
                }
            };
        }
    }
}
