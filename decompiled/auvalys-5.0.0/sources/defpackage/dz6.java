package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class dz6 {
    public static final iq1 a = new iq1(0.3f, 0.0f, 0.8f, 0.15f);
    public static final iq1 b = new iq1(0.2f, 0.0f, 0.0f, 1.0f);

    /* JADX WARN: Removed duplicated region for block: B:104:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(ll5 ll5Var, final long j, float f, int i, float f2, lf1 lf1Var, final int i2, final int i3) {
        int i4;
        float f3;
        int i5;
        int i6;
        int i7;
        int i8;
        b33 b33Var;
        final ll5 ll5Var2;
        final float f4;
        final int i9;
        final float f5;
        zb7 zb7VarU;
        float f6;
        int i10;
        float f7;
        ll5 ll5Var3;
        Object obj;
        final float f8;
        ll5 ll5Var4;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(333154241);
        int i11 = i3 & 1;
        if (i11 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (b33Var2.g(ll5Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i12 = i4 | (b33Var2.f(j) ? 32 : 16);
        int i13 = i3 & 4;
        if (i13 == 0) {
            if ((i2 & 384) == 0) {
                f3 = f;
                i12 |= b33Var2.d(f3) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                i12 |= ((i3 & 8) == 0 && b33Var2.f(0L)) ? 2048 : 1024;
            }
            i5 = i3 & 16;
            if (i5 == 0) {
                i7 = i12 | 24576;
                i6 = i;
            } else {
                i6 = i;
                i7 = i12 | (b33Var2.e(i6) ? 16384 : 8192);
            }
            i8 = i7 | 196608;
            if (b33Var2.S(i8 & 1, (i8 & 74899) == 74898)) {
                b33Var = b33Var2;
                b33Var.V();
                ll5Var2 = ll5Var;
                f4 = f3;
                i9 = i6;
                f5 = f2;
            } else {
                b33Var2.X();
                if ((i2 & 1) == 0 || b33Var2.B()) {
                    ll5 ll5Var5 = i11 != 0 ? il5.b : ll5Var;
                    if (i13 != 0) {
                        f3 = 4.0f;
                    }
                    if ((i3 & 8) != 0) {
                        i8 &= -7169;
                    }
                    if (i5 != 0) {
                        i6 = 1;
                    }
                    f6 = f3;
                    i10 = i6;
                    f7 = 4.0f;
                    ll5Var3 = ll5Var5;
                } else {
                    b33Var2.V();
                    if ((i3 & 8) != 0) {
                        i8 &= -7169;
                    }
                    ll5Var3 = ll5Var;
                    f6 = f3;
                    i10 = i6;
                    f7 = f2;
                }
                b33Var2.r();
                final bq8 bq8Var = new bq8(((r02) b33Var2.k(jg1.i)).D0(f6), 0.0f, i10, 0, null, 26);
                wp3 wp3VarP = k02.P(null, b33Var2, 1);
                int i14 = i8;
                final float f9 = f6;
                final up3 up3VarL = k02.l(wp3VarP, 0.0f, 1080.0f, rw.J(rw.h0(6000, 0, ec2.c, 2), null, 0L, 6), null, b33Var2, 4536, 8);
                vq6 vq6Var = new vq6((byte) 22);
                n54 n54Var = new n54();
                vq6Var.b(n54Var);
                final up3 up3VarL2 = k02.l(wp3VarP, 0.0f, 360.0f, rw.J(new o54(n54Var), null, 0L, 6), null, b33Var2, 4536, 8);
                n54 n54Var2 = new n54();
                n54Var2.a = (short) 6000;
                n54Var2.a(Float.valueOf(0.87f), 3000).b = b;
                n54Var2.a(Float.valueOf(0.1f), 6000);
                final up3 up3VarL3 = k02.l(wp3VarP, 0.1f, 0.87f, rw.J(new o54(n54Var2), null, 0L, 6), null, b33Var2, 4536, 8);
                b33Var = b33Var2;
                boolean z = true;
                ll5 ll5VarM = l68.m(nw7.b(ll5Var3, true, new vq6((byte) 23)), 40.0f);
                boolean zG = b33Var.g(up3VarL3) | ((57344 & i14) == 16384) | ((i14 & 896) == 256) | b33Var.g(up3VarL) | b33Var.g(up3VarL2) | ((((i14 & 7168) ^ 3072) > 2048 && b33Var.f(0L)) || (i14 & 3072) == 2048) | b33Var.i(bq8Var);
                if ((((i14 & 112) ^ 48) <= 32 || !b33Var.f(j)) && (i14 & 48) != 32) {
                    z = false;
                }
                boolean z2 = z | zG;
                Object objP = b33Var.P();
                if (z2 || objP == kf1.a) {
                    f8 = f7;
                    ll5Var4 = ll5VarM;
                    final int i15 = i10;
                    obj = new h13() { // from class: az6
                        @Override // defpackage.h13
                        public final Object b(Object obj2) {
                            bq8 bq8Var2 = bq8Var;
                            long j2 = j;
                            n92 n92Var = (n92) obj2;
                            float fFloatValue = ((Number) up3VarL3.getValue()).floatValue() * 360.0f;
                            boolean z3 = i15;
                            float f10 = f8;
                            if (z3 && Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) <= Float.intBitsToFloat((int) (n92Var.b() >> 32))) {
                                f10 = f10 + f9 + 0.0f;
                            }
                            float fN0 = (f10 / ((float) (n92Var.n0(Float.intBitsToFloat((int) (n92Var.b() >> 32))) * 3.141592653589793d))) * 360.0f;
                            float fFloatValue2 = ((Number) up3VarL2.getValue()).floatValue() + ((Number) up3VarL.getValue()).floatValue();
                            long jP0 = n92Var.P0();
                            eq eqVarH0 = n92Var.H0();
                            long jF = eqVarH0.F();
                            eqVarH0.z().i();
                            try {
                                ((n85) eqVarH0.Y).H(jP0, fFloatValue2);
                                dz6.e(n92Var, Math.min(fFloatValue, fN0) + fFloatValue, (360.0f - fFloatValue) - (Math.min(fFloatValue, fN0) * 2.0f), 0L, bq8Var2);
                                dz6.e(n92Var, 0.0f, fFloatValue, j2, bq8Var2);
                                wl1.t(eqVarH0, jF);
                                return dj9.a;
                            } catch (Throwable th) {
                                wl1.t(eqVarH0, jF);
                                throw th;
                            }
                        }
                    };
                    b33Var.k0(obj);
                } else {
                    ll5Var4 = ll5VarM;
                    obj = objP;
                    f8 = f7;
                }
                l80.a(ll5Var4, (h13) obj, b33Var, 0);
                f5 = f8;
                ll5Var2 = ll5Var3;
                f4 = f9;
                i9 = i10;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new v13() { // from class: bz6
                    @Override // defpackage.v13
                    public final Object l(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        int iT0 = o42.t0(i2 | 1);
                        ll5 ll5Var6 = ll5Var2;
                        long j2 = j;
                        float f10 = f4;
                        boolean z3 = i9;
                        float f11 = f5;
                        dz6.a(ll5Var6, j2, f10, z3 ? 1 : 0, f11, (lf1) obj2, iT0, i3);
                        return dj9.a;
                    }
                };
                return;
            }
            return;
        }
        i12 |= 384;
        f3 = f;
        if ((i2 & 3072) == 0) {
        }
        i5 = i3 & 16;
        if (i5 == 0) {
        }
        i8 = i7 | 196608;
        if (b33Var2.S(i8 & 1, (i8 & 74899) == 74898)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void b(final f13 f13Var, ll5 ll5Var, final long j, final float f, final long j2, int i, float f2, lf1 lf1Var, final int i2) {
        final ll5 ll5Var2;
        final int i3;
        final float f3;
        float f4;
        int i4;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1798883595);
        int i5 = i2 | (b33Var.i(f13Var) ? 4 : 2) | 1769472;
        if (b33Var.S(i5 & 1, (599187 & i5) != 599186)) {
            b33Var.X();
            if ((i2 & 1) == 0 || b33Var.B()) {
                f4 = 4.0f;
                i4 = 1;
            } else {
                b33Var.V();
                i4 = i;
                f4 = f2;
            }
            b33Var.r();
            boolean z = (i5 & 14) == 4;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (z || objP == zh0Var) {
                objP = new u50(f13Var, (byte) 20);
                b33Var.k0(objP);
            }
            final f13 f13Var2 = (f13) objP;
            final int i6 = i4;
            final bq8 bq8Var = new bq8(((r02) b33Var.k(jg1.i)).D0(f), 0.0f, i6, 0, null, 26);
            boolean zG = b33Var.g(f13Var2);
            Object objP2 = b33Var.P();
            if (zG || objP2 == zh0Var) {
                objP2 = new m60(f13Var2, (byte) 18);
                b33Var.k0(objP2);
            }
            ll5Var2 = ll5Var;
            ll5 ll5VarM = l68.m(nw7.b(ll5Var2, true, (h13) objP2), 40.0f);
            boolean zG2 = b33Var.g(f13Var2) | b33Var.i(bq8Var);
            Object objP3 = b33Var.P();
            if (zG2 || objP3 == zh0Var) {
                final float f5 = f4;
                h13 h13Var = new h13() { // from class: yy6
                    @Override // defpackage.h13
                    public final Object b(Object obj) {
                        n92 n92Var = (n92) obj;
                        float fFloatValue = ((Number) f13Var2.a()).floatValue() * 360.0f;
                        boolean z2 = i6;
                        float f6 = f5;
                        if (z2 && Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) <= Float.intBitsToFloat((int) (n92Var.b() >> 32))) {
                            f6 = f6 + f + 0.0f;
                        }
                        float fN0 = (f6 / ((float) (n92Var.n0(Float.intBitsToFloat((int) (n92Var.b() >> 32))) * 3.141592653589793d))) * 360.0f;
                        float fMin = Math.min(fFloatValue, fN0) + 270.0f + fFloatValue;
                        float fMin2 = (360.0f - fFloatValue) - (Math.min(fFloatValue, fN0) * 2.0f);
                        long j3 = j2;
                        bq8 bq8Var2 = bq8Var;
                        dz6.e(n92Var, fMin, fMin2, j3, bq8Var2);
                        dz6.e(n92Var, 270.0f, fFloatValue, j, bq8Var2);
                        return dj9.a;
                    }
                };
                i6 = i6;
                b33Var.k0(h13Var);
                objP3 = h13Var;
            }
            l80.a(ll5VarM, (h13) objP3, b33Var, 0);
            f3 = f4;
            i3 = i6;
        } else {
            ll5Var2 = ll5Var;
            b33Var.V();
            i3 = i;
            f3 = f2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(ll5Var2, j, f, j2, i3, f3, i2) { // from class: zy6
                public final /* synthetic */ ll5 Y;
                public final /* synthetic */ long Z;
                public final /* synthetic */ float h0;
                public final /* synthetic */ long i0;
                public final /* synthetic */ boolean j0;
                public final /* synthetic */ float k0;

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(28081);
                    f13 f13Var3 = this.X;
                    ll5 ll5Var3 = this.Y;
                    long j3 = this.Z;
                    float f6 = this.h0;
                    long j4 = this.i0;
                    boolean z2 = this.j0;
                    float f7 = this.k0;
                    dz6.b(f13Var3, ll5Var3, j3, f6, j4, z2 ? 1 : 0, f7, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static final void c(final f13 f13Var, ll5 ll5Var, final long j, final long j2, int i, float f, h13 h13Var, lf1 lf1Var, final int i2, final int i3) {
        int i4;
        final int i5;
        int i6;
        ll5 ll5Var2;
        final float f2;
        final h13 h13Var2;
        final int i7;
        int i8;
        h13 h13Var3;
        final float f3;
        final h13 h13Var4;
        Object obj;
        final int i9;
        int i10;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-339970038);
        if ((i2 & 6) == 0) {
            i4 = (b33Var.i(f13Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i11 = i4 | (b33Var.f(j) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i11 |= b33Var.f(j2) ? 2048 : 1024;
        }
        int i12 = i3 & 16;
        if (i12 != 0) {
            i6 = i11 | 24576;
            i5 = i;
        } else {
            i5 = i;
            i6 = i11 | (b33Var.e(i5) ? 16384 : 8192);
        }
        int i13 = i6 | 720896;
        if (b33Var.S(i13 & 1, (599187 & i13) != 599186)) {
            b33Var.X();
            int i14 = i2 & 1;
            Object obj2 = kf1.a;
            if (i14 == 0 || b33Var.B()) {
                if (i12 != 0) {
                    i5 = 1;
                }
                boolean z = ((((i13 & 896) ^ 384) > 256 && b33Var.f(j)) || (i13 & 384) == 256) | ((i13 & 57344) == 16384);
                Object objP = b33Var.P();
                if (z || objP == obj2) {
                    objP = new h13() { // from class: cz6
                        @Override // defpackage.h13
                        public final Object b(Object obj3) {
                            n92 n92Var = (n92) obj3;
                            float fMin = Math.min(n92Var.D0(4.0f), Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)));
                            float fD0 = n92Var.D0(6.0f);
                            float fIntBitsToFloat = (Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) - fMin) / 2.0f;
                            float f4 = fIntBitsToFloat > fD0 ? fD0 : fIntBitsToFloat;
                            y64 layoutDirection = n92Var.getLayoutDirection();
                            y64 y64Var = y64.Y;
                            long j3 = j;
                            int i15 = i5;
                            if (layoutDirection == y64Var) {
                                long jP0 = n92Var.P0();
                                eq eqVarH0 = n92Var.H0();
                                long jF = eqVarH0.F();
                                eqVarH0.z().i();
                                try {
                                    ((n85) eqVarH0.Y).I(-1.0f, 1.0f, jP0);
                                    i52.t(n92Var, i15, j3, fMin, f4);
                                } finally {
                                    wl1.t(eqVarH0, jF);
                                }
                            } else {
                                i52.t(n92Var, i15, j3, fMin, f4);
                            }
                            return dj9.a;
                        }
                    };
                    b33Var.k0(objP);
                }
                h13 h13Var5 = (h13) objP;
                i8 = i13 & (-3670017);
                h13Var3 = h13Var5;
                f3 = 4.0f;
            } else {
                b33Var.V();
                f3 = f;
                i8 = i13 & (-3670017);
                h13Var3 = h13Var;
            }
            b33Var.r();
            boolean z2 = (i8 & 14) == 4;
            Object objP2 = b33Var.P();
            if (z2 || objP2 == obj2) {
                objP2 = new u50(f13Var, (byte) 21);
                b33Var.k0(objP2);
            }
            final f13 f13Var2 = (f13) objP2;
            ll5Var2 = ll5Var;
            ll5 ll5VarC = ll5Var2.c(v4.a);
            boolean zG = b33Var.g(f13Var2);
            Object objP3 = b33Var.P();
            if (zG || objP3 == obj2) {
                objP3 = new m60(f13Var2, (byte) 17);
                b33Var.k0(objP3);
            }
            ll5 ll5VarN = l68.n(nw7.b(ll5VarC, true, (h13) objP3), 240.0f, 4.0f);
            boolean zG2 = ((((i8 & 7168) ^ 3072) > 2048 && b33Var.f(j2)) || (i8 & 3072) == 2048) | ((i8 & 57344) == 16384) | b33Var.g(f13Var2) | ((((i8 & 896) ^ 384) > 256 && b33Var.f(j)) || (i8 & 384) == 256) | b33Var.g(h13Var3);
            Object objP4 = b33Var.P();
            if (zG2 || objP4 == obj2) {
                h13Var4 = h13Var3;
                i9 = i5;
                i10 = 0;
                obj = new h13() { // from class: vy6
                    @Override // defpackage.h13
                    public final Object b(Object obj3) {
                        n92 n92Var = (n92) obj3;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L));
                        boolean z3 = i9;
                        float fN0 = f3;
                        if (z3 && Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) <= Float.intBitsToFloat((int) (n92Var.b() >> 32))) {
                            fN0 = 0.0f + n92Var.n0(fIntBitsToFloat) + fN0;
                        }
                        float fN02 = fN0 / n92Var.n0(Float.intBitsToFloat((int) (n92Var.b() >> 32)));
                        float fFloatValue = ((Number) f13Var2.a()).floatValue();
                        float fMin = Math.min(fFloatValue, fN02) + fFloatValue;
                        if (fMin <= 1.0f) {
                            dz6.f(n92Var, fMin, 1.0f, j2, fIntBitsToFloat, z3 ? 1 : 0);
                        }
                        dz6.f(n92Var, 0.0f, fFloatValue, j, fIntBitsToFloat, z3 ? 1 : 0);
                        h13Var4.b(n92Var);
                        return dj9.a;
                    }
                };
                b33Var.k0(obj);
            } else {
                h13Var4 = h13Var3;
                obj = objP4;
                i9 = i5;
                i10 = 0;
            }
            l80.a(ll5VarN, (h13) obj, b33Var, i10);
            i7 = i9;
            f2 = f3;
            h13Var2 = h13Var4;
        } else {
            ll5Var2 = ll5Var;
            b33Var.V();
            f2 = f;
            h13Var2 = h13Var;
            i7 = i5;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final ll5 ll5Var3 = ll5Var2;
            zb7VarU.d = new v13() { // from class: wy6
                @Override // defpackage.v13
                public final Object l(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iT0 = o42.t0(i2 | 1);
                    f13 f13Var3 = f13Var;
                    ll5 ll5Var4 = ll5Var3;
                    long j3 = j;
                    long j4 = j2;
                    boolean z3 = i7;
                    float f4 = f2;
                    h13 h13Var6 = h13Var2;
                    dz6.c(f13Var3, ll5Var4, j3, j4, z3 ? 1 : 0, f4, h13Var6, (lf1) obj3, iT0, i3);
                    return dj9.a;
                }
            };
        }
    }

    public static final void d(ll5 ll5Var, final long j, final long j2, int i, float f, lf1 lf1Var, final int i2) {
        int i3;
        ll5 ll5Var2;
        b33 b33Var;
        final int i4;
        final float f2;
        float f3;
        int i5;
        Object obj;
        final int i6;
        final float f4;
        int i7;
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(567589233);
        if ((i2 & 48) == 0) {
            i3 = (b33Var2.f(j) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var2.f(j2) ? 256 : 128;
        }
        int i8 = i3 | 27648;
        if (b33Var2.S(i8 & 1, (i8 & 9363) != 9362)) {
            b33Var2.X();
            if ((i2 & 1) == 0 || b33Var2.B()) {
                f3 = 4.0f;
                i5 = 1;
            } else {
                b33Var2.V();
                i5 = i;
                f3 = f;
            }
            b33Var2.r();
            wp3 wp3VarP = k02.P(null, b33Var2, 1);
            n54 n54Var = new n54();
            n54Var.a = (short) 1750;
            m54 m54VarA = n54Var.a(fValueOf2, 0);
            iq1 iq1Var = a;
            m54VarA.b = iq1Var;
            n54Var.a(fValueOf, 1000);
            int i9 = i5;
            final up3 up3VarL = k02.l(wp3VarP, 0.0f, 1.0f, rw.J(new o54(n54Var), null, 0L, 6), null, b33Var2, 4536, 8);
            n54 n54Var2 = new n54();
            n54Var2.a = (short) 1750;
            n54Var2.a(fValueOf2, 250).b = iq1Var;
            n54Var2.a(fValueOf, 1250);
            final up3 up3VarL2 = k02.l(wp3VarP, 0.0f, 1.0f, rw.J(new o54(n54Var2), null, 0L, 6), null, b33Var2, 4536, 8);
            n54 n54Var3 = new n54();
            n54Var3.a = (short) 1750;
            n54Var3.a(fValueOf2, 650).b = iq1Var;
            n54Var3.a(fValueOf, 1500);
            final up3 up3VarL3 = k02.l(wp3VarP, 0.0f, 1.0f, rw.J(new o54(n54Var3), null, 0L, 6), null, b33Var2, 4536, 8);
            n54 n54Var4 = new n54();
            n54Var4.a = (short) 1750;
            n54Var4.a(fValueOf2, 900).b = iq1Var;
            n54Var4.a(fValueOf, 1750);
            final up3 up3VarL4 = k02.l(wp3VarP, 0.0f, 1.0f, rw.J(new o54(n54Var4), null, 0L, 6), null, b33Var2, 4536, 8);
            b33Var = b33Var2;
            ll5Var2 = ll5Var;
            boolean z = true;
            ll5 ll5VarN = l68.n(nw7.b(ll5Var2.c(v4.a), true, new vq6((byte) 23)), 240.0f, 4.0f);
            boolean zG = b33Var.g(up3VarL) | ((((i8 & 896) ^ 384) > 256 && b33Var.f(j2)) || (i8 & 384) == 256) | b33Var.g(up3VarL2);
            if ((((i8 & 112) ^ 48) <= 32 || !b33Var.f(j)) && (i8 & 48) != 32) {
                z = false;
            }
            boolean zG2 = zG | z | b33Var.g(up3VarL3) | b33Var.g(up3VarL4);
            Object objP = b33Var.P();
            if (zG2 || objP == kf1.a) {
                i6 = i9;
                f4 = f3;
                i7 = 0;
                obj = new h13() { // from class: uy6
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        long j3;
                        n92 n92Var = (n92) obj2;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L));
                        boolean z2 = i6;
                        float fN0 = f4;
                        if (z2 && Float.intBitsToFloat((int) (4294967295L & n92Var.b())) <= Float.intBitsToFloat((int) (n92Var.b() >> 32))) {
                            fN0 = n92Var.n0(fIntBitsToFloat) + fN0 + 0.0f;
                        }
                        float fN02 = fN0 / n92Var.n0(Float.intBitsToFloat((int) (n92Var.b() >> 32)));
                        pj8 pj8Var = up3VarL;
                        float fFloatValue = ((Number) pj8Var.getValue()).floatValue();
                        float f5 = 1.0f - fN02;
                        long j4 = j2;
                        if (fFloatValue < f5) {
                            dz6.f(n92Var, ((Number) pj8Var.getValue()).floatValue() > 0.0f ? ((Number) pj8Var.getValue()).floatValue() + fN02 : 0.0f, 1.0f, j4, fIntBitsToFloat, z2 ? 1 : 0);
                        }
                        long j5 = j4;
                        float fFloatValue2 = ((Number) pj8Var.getValue()).floatValue();
                        pj8 pj8Var2 = up3VarL2;
                        float fFloatValue3 = fFloatValue2 - ((Number) pj8Var2.getValue()).floatValue();
                        long j6 = j;
                        if (fFloatValue3 > 0.0f) {
                            dz6.f(n92Var, ((Number) pj8Var.getValue()).floatValue(), ((Number) pj8Var2.getValue()).floatValue(), j6, fIntBitsToFloat, z2 ? 1 : 0);
                            j3 = j6;
                        } else {
                            j3 = j6;
                        }
                        float fFloatValue4 = ((Number) pj8Var2.getValue()).floatValue();
                        pj8 pj8Var3 = up3VarL3;
                        if (fFloatValue4 > fN02) {
                            dz6.f(n92Var, ((Number) pj8Var3.getValue()).floatValue() > 0.0f ? ((Number) pj8Var3.getValue()).floatValue() + fN02 : 0.0f, ((Number) pj8Var2.getValue()).floatValue() < 1.0f ? ((Number) pj8Var2.getValue()).floatValue() - fN02 : 1.0f, j5, fIntBitsToFloat, z2 ? 1 : 0);
                            j5 = j5;
                        }
                        float fFloatValue5 = ((Number) pj8Var3.getValue()).floatValue();
                        pj8 pj8Var4 = up3VarL4;
                        if (fFloatValue5 - ((Number) pj8Var4.getValue()).floatValue() > 0.0f) {
                            dz6.f(n92Var, ((Number) pj8Var3.getValue()).floatValue(), ((Number) pj8Var4.getValue()).floatValue(), j3, fIntBitsToFloat, z2 ? 1 : 0);
                            n92Var = n92Var;
                            fIntBitsToFloat = fIntBitsToFloat;
                        }
                        if (((Number) pj8Var4.getValue()).floatValue() > fN02) {
                            dz6.f(n92Var, 0.0f, ((Number) pj8Var4.getValue()).floatValue() < 1.0f ? ((Number) pj8Var4.getValue()).floatValue() - fN02 : 1.0f, j5, fIntBitsToFloat, z2 ? 1 : 0);
                        }
                        return dj9.a;
                    }
                };
                b33Var.k0(obj);
            } else {
                i6 = i9;
                obj = objP;
                f4 = f3;
                i7 = 0;
            }
            l80.a(ll5VarN, (h13) obj, b33Var, i7);
            i4 = i6;
            f2 = f4;
        } else {
            ll5Var2 = ll5Var;
            b33Var = b33Var2;
            b33Var.V();
            i4 = i;
            f2 = f;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final ll5 ll5Var3 = ll5Var2;
            zb7VarU.d = new v13() { // from class: xy6
                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iT0 = o42.t0(i2 | 1);
                    ll5 ll5Var4 = ll5Var3;
                    long j3 = j;
                    long j4 = j2;
                    boolean z2 = i4;
                    float f5 = f2;
                    dz6.d(ll5Var4, j3, j4, z2 ? 1 : 0, f5, (lf1) obj2, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static final void e(n92 n92Var, float f, float f2, long j, bq8 bq8Var) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() >> 32)) - (2.0f * (bq8Var.a / 2.0f));
        n92.Y(n92Var, j, f, f2, (Float.floatToRawIntBits(r0) << 32) | (Float.floatToRawIntBits(r0) & 4294967295L), (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), 0.0f, bq8Var, 832);
    }

    public static final void f(n92 n92Var, float f, float f2, long j, float f3, int i) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L));
        float f4 = fIntBitsToFloat2 / 2.0f;
        boolean z = n92Var.getLayoutDirection() == y64.X;
        float f5 = (z ? f : 1.0f - f2) * fIntBitsToFloat;
        float f6 = (z ? f2 : 1.0f - f) * fIntBitsToFloat;
        if (i == 0 || fIntBitsToFloat2 > fIntBitsToFloat) {
            n92.b1(n92Var, j, (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L), (Float.floatToRawIntBits(f6) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L), f3, 0, null, 496);
            return;
        }
        float f7 = f3 / 2.0f;
        float f8 = fIntBitsToFloat - f7;
        if (f5 < f7) {
            f5 = f7;
        }
        if (f5 > f8) {
            f5 = f8;
        }
        if (f6 < f7) {
            f6 = f7;
        }
        if (f6 <= f8) {
            f8 = f6;
        }
        if (Math.abs(f2 - f) > 0.0f) {
            n92.b1(n92Var, j, (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L), (Float.floatToRawIntBits(f8) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L), f3, i, null, 480);
        }
    }
}
