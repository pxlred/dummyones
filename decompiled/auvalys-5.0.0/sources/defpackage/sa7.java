package defpackage;

import android.content.Context;
import java.text.NumberFormat;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class sa7 {
    public static final iq1 a = new iq1(0.2f, 0.8f, 0.2f, 1.0f);
    public static final iq1 b = new iq1(0.16f, 1.0f, 0.3f, 1.0f);

    public static final void a(final long j, final b89 b89Var, final long j2, ll5 ll5Var, final int i, final int i2, final h13 h13Var, f13 f13Var, lf1 lf1Var, final int i3) {
        b33 b33Var;
        final ll5 ll5Var2;
        final f13 f13Var2;
        um umVar;
        Boolean bool;
        String str;
        b89Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1738463806);
        int i4 = i3 | (b33Var2.f(j) ? 4 : 2) | (b33Var2.g(b89Var) ? 32 : 16) | (b33Var2.f(j2) ? 256 : 128) | 3072 | (b33Var2.e(i) ? 16384 : 8192) | (b33Var2.i(h13Var) ? 1048576 : 524288) | 12582912;
        if (b33Var2.S(i4 & 1, (4793491 & i4) != 4793490)) {
            Object objP = b33Var2.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = new e87((byte) 9);
                b33Var2.k0(objP);
            }
            f13 f13Var3 = (f13) objP;
            boolean zF = f(b33Var2);
            Object objP2 = b33Var2.P();
            if (objP2 == obj) {
                objP2 = rr5.a(zF ? 0.0f : j);
                b33Var2.k0(objP2);
            }
            um umVar2 = (um) objP2;
            Long lValueOf = Long.valueOf(j);
            Boolean boolValueOf = Boolean.valueOf(zF);
            boolean zH = b33Var2.h(zF) | ((i4 & 14) == 4) | b33Var2.i(umVar2) | ((i4 & 57344) == 16384);
            Object objP3 = b33Var2.P();
            if (zH || objP3 == obj) {
                umVar = umVar2;
                bool = boolValueOf;
                Object pa7Var = new pa7(zF, j, umVar, i, i2, f13Var3, null);
                b33Var2.k0(pa7Var);
                objP3 = pa7Var;
            } else {
                bool = boolValueOf;
                umVar = umVar2;
            }
            mj7.X(lValueOf, bool, (v13) objP3, b33Var2);
            Object objP4 = b33Var2.P();
            if (objP4 == obj) {
                objP4 = NumberFormat.getIntegerInstance();
                b33Var2.k0(objP4);
            }
            NumberFormat numberFormat = (NumberFormat) objP4;
            long jFloatValue = (long) ((Number) umVar.e()).floatValue();
            if (h13Var == null || (str = (String) h13Var.b(Long.valueOf(jFloatValue))) == null) {
                str = numberFormat.format(jFloatValue);
            }
            str.getClass();
            b89 b89VarA = b89.a(b89Var, j2, 0L, null, null, null, null, 0L, null, 0, 0L, null, 0, 16777214);
            il5 il5Var = il5.b;
            b33Var = b33Var2;
            k75.b(str, il5Var, b89VarA, 0, false, 1, 0, null, b33Var, 1572912, 952);
            f13Var2 = f13Var3;
            ll5Var2 = il5Var;
        } else {
            b33Var = b33Var2;
            b33Var.V();
            ll5Var2 = ll5Var;
            f13Var2 = f13Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(j, b89Var, j2, ll5Var2, i, i2, h13Var, f13Var2, i3) { // from class: oa7
                public final /* synthetic */ long X;
                public final /* synthetic */ b89 Y;
                public final /* synthetic */ long Z;
                public final /* synthetic */ ll5 h0;
                public final /* synthetic */ short i0;
                public final /* synthetic */ short j0;
                public final /* synthetic */ h13 k0;
                public final /* synthetic */ f13 l0;

                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iT0 = o42.t0(196609);
                    sa7.a(this.X, this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, (lf1) obj2, iT0);
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final String str, final b89 b89Var, final long j, final int i, final int i2, final int i3, ll5 ll5Var, int i4, lf1 lf1Var, final int i5, final int i6) {
        int i7;
        int i8;
        final ll5 ll5Var2;
        final int i9;
        zb7 zb7VarU;
        ll5 ll5Var3;
        final int i10;
        str.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1683043462);
        int i11 = (b33Var.g(str) ? 4 : 2) | i5 | (b33Var.g(b89Var) ? 32 : 16) | (b33Var.f(j) ? 256 : 128);
        if ((i5 & 3072) == 0) {
            i11 |= b33Var.e(i) ? 2048 : 1024;
        }
        int i12 = i11 | 1572864;
        if ((i6 & 128) == 0) {
            i7 = i4;
            int i13 = b33Var.e(i7) ? 8388608 : 4194304;
            i8 = i12 | i13;
            if (b33Var.S(i8 & 1, (4793491 & i8) == 4793490)) {
                b33Var.V();
                ll5Var2 = ll5Var;
                i9 = i7;
            } else {
                b33Var.X();
                if ((i5 & 1) == 0 || b33Var.B()) {
                    int i14 = i6 & 128;
                    ll5Var3 = il5.b;
                    if (i14 != 0) {
                        i10 = 5;
                    }
                    b33Var.r();
                    final l79 l79VarH = qp8.h(0, 0, 1, b33Var);
                    final r02 r02Var = (r02) b33Var.k(jg1.i);
                    st3.c(l68.f(ll5Var3, 1.0f), null, rw.Y(-91864368, new x13() { // from class: ka7
                        @Override // defpackage.x13
                        public final Object d(Object obj, Object obj2, Object obj3) {
                            float fC;
                            float f;
                            qe0 qe0Var = (qe0) obj;
                            lf1 lf1Var2 = (lf1) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            qe0Var.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((b33) lf1Var2).g(qe0Var) ? 4 : 2;
                            }
                            b33 b33Var2 = (b33) lf1Var2;
                            if (b33Var2.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                                float fH = qi1.h(qe0Var.b);
                                String str2 = str;
                                boolean zG = b33Var2.g(str2) | b33Var2.d(fH);
                                b89 b89Var2 = b89Var;
                                boolean zG2 = zG | b33Var2.g(b89Var2);
                                int i15 = i;
                                boolean zE = zG2 | b33Var2.e(i15);
                                byte b2 = i2;
                                boolean zE2 = zE | b33Var2.e(b2);
                                byte b3 = i3;
                                boolean zE3 = zE2 | b33Var2.e(b3) | b33Var2.g(r02Var);
                                Object objP = b33Var2.P();
                                if (zE3 || objP == kf1.a) {
                                    objP = j69.d(j69.a, str2, kp6.l0, i15, b2, fH, b3, new nv5(l79VarH, b89Var2, (byte) 2));
                                    b33Var2.k0(objP);
                                }
                                i69 i69Var = (i69) objP;
                                long j2 = b89Var2.b.c;
                                e89 e89Var = new e89(j2);
                                if ((j2 & 1095216660480L) != 4294967296L) {
                                    e89Var = null;
                                }
                                if (e89Var != null) {
                                    fC = e89.c(e89Var.a) / e89.c(b89Var2.a.b);
                                    f = i69Var.a;
                                } else {
                                    fC = i69Var.a;
                                    f = 1.08f;
                                }
                                long jM = hk8.m(4294967296L, fC * f);
                                String strQ0 = i81.Q0(i69Var.b, "\n", null, null, null, 62);
                                b89 b89VarA = b89.a(b89Var2, 0L, hk8.m(4294967296L, i69Var.a), null, null, null, null, 0L, null, 0, jM, null, 0, 16646141);
                                int size = i69Var.b.size();
                                z69.b(strQ0, l68.f(il5.b, 1.0f), j, 0L, null, 0L, new k39(i10), 0L, 1, false, size < 1 ? 1 : size, 0, b89VarA, b33Var2, 48, 3456, 101368);
                            } else {
                                b33Var2.V();
                            }
                            return dj9.a;
                        }
                    }, b33Var), b33Var, 3072, 6);
                    ll5Var2 = ll5Var3;
                    i9 = i10;
                } else {
                    b33Var.V();
                    ll5Var3 = ll5Var;
                }
                i10 = i7;
                b33Var.r();
                final l79 l79VarH2 = qp8.h(0, 0, 1, b33Var);
                final r02 r02Var2 = (r02) b33Var.k(jg1.i);
                st3.c(l68.f(ll5Var3, 1.0f), null, rw.Y(-91864368, new x13() { // from class: ka7
                    @Override // defpackage.x13
                    public final Object d(Object obj, Object obj2, Object obj3) {
                        float fC;
                        float f;
                        qe0 qe0Var = (qe0) obj;
                        lf1 lf1Var2 = (lf1) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        qe0Var.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= ((b33) lf1Var2).g(qe0Var) ? 4 : 2;
                        }
                        b33 b33Var2 = (b33) lf1Var2;
                        if (b33Var2.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                            float fH = qi1.h(qe0Var.b);
                            String str2 = str;
                            boolean zG = b33Var2.g(str2) | b33Var2.d(fH);
                            b89 b89Var2 = b89Var;
                            boolean zG2 = zG | b33Var2.g(b89Var2);
                            int i15 = i;
                            boolean zE = zG2 | b33Var2.e(i15);
                            byte b2 = i2;
                            boolean zE2 = zE | b33Var2.e(b2);
                            byte b3 = i3;
                            boolean zE3 = zE2 | b33Var2.e(b3) | b33Var2.g(r02Var2);
                            Object objP = b33Var2.P();
                            if (zE3 || objP == kf1.a) {
                                objP = j69.d(j69.a, str2, kp6.l0, i15, b2, fH, b3, new nv5(l79VarH2, b89Var2, (byte) 2));
                                b33Var2.k0(objP);
                            }
                            i69 i69Var = (i69) objP;
                            long j2 = b89Var2.b.c;
                            e89 e89Var = new e89(j2);
                            if ((j2 & 1095216660480L) != 4294967296L) {
                                e89Var = null;
                            }
                            if (e89Var != null) {
                                fC = e89.c(e89Var.a) / e89.c(b89Var2.a.b);
                                f = i69Var.a;
                            } else {
                                fC = i69Var.a;
                                f = 1.08f;
                            }
                            long jM = hk8.m(4294967296L, fC * f);
                            String strQ0 = i81.Q0(i69Var.b, "\n", null, null, null, 62);
                            b89 b89VarA = b89.a(b89Var2, 0L, hk8.m(4294967296L, i69Var.a), null, null, null, null, 0L, null, 0, jM, null, 0, 16646141);
                            int size = i69Var.b.size();
                            z69.b(strQ0, l68.f(il5.b, 1.0f), j, 0L, null, 0L, new k39(i10), 0L, 1, false, size < 1 ? 1 : size, 0, b89VarA, b33Var2, 48, 3456, 101368);
                        } else {
                            b33Var2.V();
                        }
                        return dj9.a;
                    }
                }, b33Var), b33Var, 3072, 6);
                ll5Var2 = ll5Var3;
                i9 = i10;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new v13() { // from class: la7
                    @Override // defpackage.v13
                    public final Object l(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        sa7.b(str, b89Var, j, i, i2, i3, ll5Var2, i9, (lf1) obj, o42.t0(i5 | 1), i6);
                        return dj9.a;
                    }
                };
                return;
            }
            return;
        }
        i7 = i4;
        i8 = i12 | i13;
        if (b33Var.S(i8 & 1, (4793491 & i8) == 4793490)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void c(t87 t87Var, final float f, final j00 j00Var, ll5 ll5Var, lf1 lf1Var, final int i) {
        int i2;
        float f2;
        ll5 ll5Var2;
        zb7 zb7VarU;
        v13 v13Var;
        final t87 t87Var2 = t87Var;
        t87Var2.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1928911064);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(t87Var2) : b33Var.i(t87Var2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.d(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? b33Var.g(j00Var) : b33Var.i(j00Var) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            String strA = t87Var2.a();
            final il5 il5Var = il5.b;
            if (strA == null) {
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    final byte b2 = 0;
                    v13Var = new v13() { // from class: na7
                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            byte b3 = b2;
                            dj9 dj9Var = dj9.a;
                            int i4 = i;
                            switch (b3) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iT0 = o42.t0(i4 | 1);
                                    sa7.c(t87Var2, f, j00Var, il5Var, (lf1) obj, iT0);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iT02 = o42.t0(i4 | 1);
                                    sa7.c(t87Var2, f, j00Var, il5Var, (lf1) obj, iT02);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    zb7VarU.d = v13Var;
                }
                return;
            }
            r02 r02Var = (r02) b33Var.k(jg1.i);
            ll5 ll5VarH = bi1.h(rr5.B(l68.m(il5Var, f), hk7.a), j00Var.Y << 32, oz.z);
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
            sw8 sw8Var = f87.a;
            ll5Var2 = il5Var;
            z69.b(strA, null, j00Var.X << 32, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89.a(f87.c(0.94f, (int) ((0.5f * f) / r02Var.w0())), 0L, 0L, null, null, null, null, 0L, null, 3, 0L, null, 0, 16744447), b33Var, 0, 24576, 114682);
            t87Var2 = t87Var;
            b33Var = b33Var;
            String str = t87Var2.b;
            if (str != null) {
                b33Var.b0(-2042624193);
                Context context = (Context) b33Var.k(ch.b);
                f2 = f;
                int iM0 = r02Var.M0(f2);
                boolean zG = b33Var.g(str) | b33Var.e(iM0);
                Object objP = b33Var.P();
                if (zG || objP == kf1.a) {
                    vk3 vk3Var = new vk3(context);
                    vk3Var.c = str;
                    vk3Var.c(iM0);
                    objP = vk3Var.a();
                    b33Var.k0(objP);
                }
                k02.a((yk3) objP, l68.c, kj1.a, b33Var, 1573296);
                b33Var.q(false);
            } else {
                f2 = f;
                b33Var.b0(-2042254208);
                b33Var.q(false);
            }
            b33Var.q(true);
        } else {
            f2 = f;
            b33Var.V();
            ll5Var2 = ll5Var;
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final byte b3 = 1;
            final float f3 = f2;
            final ll5 ll5Var3 = ll5Var2;
            v13Var = new v13() { // from class: na7
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    byte b32 = b3;
                    dj9 dj9Var = dj9.a;
                    int i4 = i;
                    switch (b32) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT0 = o42.t0(i4 | 1);
                            sa7.c(t87Var2, f3, j00Var, ll5Var3, (lf1) obj, iT0);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT02 = o42.t0(i4 | 1);
                            sa7.c(t87Var2, f3, j00Var, ll5Var3, (lf1) obj, iT02);
                            break;
                    }
                    return dj9Var;
                }
            };
            zb7VarU.d = v13Var;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(List list, b89 b89Var, long j, ll5 ll5Var, lf1 lf1Var, int i, int i2) {
        int i3;
        ll5 ll5Var2;
        int i4;
        zb7 zb7VarU;
        list.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(935217742);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? b33Var.g(list) : b33Var.i(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var.g(b89Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var.f(j) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                ll5Var2 = ll5Var;
                i3 |= b33Var.g(ll5Var2) ? 2048 : 1024;
            }
            i4 = i3 | 24576;
            if (b33Var.S(i4 & 1, (i4 & 9363) == 9362)) {
                b33Var.V();
            } else {
                if (i5 != 0) {
                    ll5Var2 = il5.b;
                }
                o32.a(ll5Var2, rw.c, null, null, 0, 0, rw.Y(1211771977, new ma7(list, j, b89Var), b33Var), b33Var, ((i4 >> 9) & 14) | 1572864, 60);
            }
            ll5 ll5Var3 = ll5Var2;
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new ei3(list, b89Var, j, ll5Var3, i, i2);
                return;
            }
            return;
        }
        i3 |= 3072;
        ll5Var2 = ll5Var;
        i4 = i3 | 24576;
        if (b33Var.S(i4 & 1, (i4 & 9363) == 9362)) {
        }
        ll5 ll5Var32 = ll5Var2;
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final ll5 e(ll5 ll5Var, int i, float f, lf1 lf1Var, int i2, int i3) {
        ll5Var.getClass();
        if ((i3 & 2) != 0) {
            f = 14.0f;
        }
        boolean zF = f(lf1Var);
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (objP == zh0Var) {
            objP = rr5.a(zF ? 0.0f : 1.0f);
            b33Var.k0(objP);
        }
        um umVar = (um) objP;
        boolean zH = b33Var.h(zF) | b33Var.i(umVar) | b33Var.e(520);
        Object objP2 = b33Var.P();
        if (zH || objP2 == zh0Var) {
            objP2 = new qa7(i, umVar, null, zF);
            b33Var.k0(objP2);
        }
        mj7.W(lf1Var, (v13) objP2, dj9.a);
        float fD0 = ((r02) b33Var.k(jg1.i)).D0(f);
        boolean zI = b33Var.i(umVar) | b33Var.d(fD0);
        Object objP3 = b33Var.P();
        if (zI || objP3 == zh0Var) {
            objP3 = new ex4(umVar, fD0, (byte) 3);
            b33Var.k0(objP3);
        }
        return yd5.C(ll5Var, (h13) objP3);
    }

    public static final boolean f(lf1 lf1Var) {
        Boolean bool = (Boolean) ((b33) lf1Var).k(u87.c);
        if (bool != null) {
            return bool.booleanValue();
        }
        e86 e86Var = hb6.a;
        return hb6.a().e;
    }

    public static final ll5 g(int i, int i2, lf1 lf1Var, ll5 ll5Var) {
        ll5Var.getClass();
        boolean zF = f(lf1Var);
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        Object obj = kf1.a;
        if (objP == obj) {
            objP = rr5.a(zF ? 0.0f : 1.0f);
            b33Var.k0(objP);
        }
        um umVar = (um) objP;
        boolean zH = ((((i2 & 112) ^ 48) > 32 && b33Var.e(i)) || (i2 & 48) == 32) | b33Var.h(zF) | b33Var.i(umVar);
        Object objP2 = b33Var.P();
        if (zH || objP2 == obj) {
            objP2 = new s37(zF, i, umVar, null, (byte) 1);
            b33Var.k0(objP2);
        }
        mj7.W(lf1Var, (v13) objP2, dj9.a);
        float fD0 = ((r02) b33Var.k(jg1.i)).D0(28.0f);
        boolean zI = b33Var.i(umVar) | b33Var.d(fD0);
        Object objP3 = b33Var.P();
        if (zI || objP3 == obj) {
            objP3 = new ex4(umVar, fD0, (byte) 4);
            b33Var.k0(objP3);
        }
        return yd5.C(ll5Var, (h13) objP3);
    }

    public static final um h(int i, int i2, int i3, lf1 lf1Var) {
        boolean zF = f(lf1Var);
        b33 b33Var = (b33) lf1Var;
        dj9 dj9Var = dj9.a;
        boolean zG = b33Var.g(dj9Var);
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (zG || objP == zh0Var) {
            objP = rr5.a(zF ? 0.0f : 1.0f);
            b33Var.k0(objP);
        }
        um umVar = (um) objP;
        Boolean boolValueOf = Boolean.valueOf(zF);
        boolean zH = ((((i3 & 14) ^ 6) > 4 && b33Var.e(i)) || (i3 & 6) == 4) | b33Var.h(zF) | b33Var.i(umVar);
        Object objP2 = b33Var.P();
        if (zH || objP2 == zh0Var) {
            objP2 = new ra7(zF, umVar, i, i2, null);
            b33Var.k0(objP2);
        }
        mj7.X(dj9Var, boolValueOf, (v13) objP2, lf1Var);
        return umVar;
    }
}
