package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class op8 {
    /* JADX WARN: Removed duplicated region for block: B:160:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0451  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final boolean z, final h13 h13Var, final ll5 ll5Var, float f, boolean z2, final pb9 pb9Var, final kb9 kb9Var, mb9 mb9Var, final z46 z46Var, final ce1 ce1Var, lf1 lf1Var, final int i, final int i2) {
        int i3;
        int i4;
        b33 b33Var;
        final float f2;
        final boolean z3;
        final mb9 mb9Var2;
        float f3;
        int i5;
        mb9 mb9Var3;
        final boolean z4;
        long j;
        long j2;
        zq5 zq5Var;
        long j3;
        float f4;
        aq5 aq5Var;
        mb9 mb9Var4;
        ro roVar;
        boolean z5;
        vm vmVarA;
        rd0 rd0Var;
        float f5;
        final float f6;
        boolean z6;
        b89 b89Var;
        Object objP;
        final aq5 aq5Var2;
        p08 p08Var = pb9Var.a;
        p08 p08Var2 = pb9Var.c;
        p08 p08Var3 = pb9Var.b;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(465053648);
        if ((i & 6) == 0) {
            i3 = (b33Var2.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var2.i(h13Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var2.g(ll5Var) ? 256 : 128;
        }
        int i6 = i3 | 224256;
        if ((1572864 & i) == 0) {
            i6 |= b33Var2.g(pb9Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i6 |= b33Var2.g(kb9Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i6 |= 33554432;
        }
        int i7 = i6 | 805306368;
        if ((i2 & 6) == 0) {
            i4 = (b33Var2.g(z46Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i8 = i4 | 48;
        if ((i2 & 384) == 0) {
            i8 |= b33Var2.i(ce1Var) ? 256 : 128;
        }
        if (b33Var2.S(i7 & 1, ((i7 & 306783379) == 306783378 && (i8 & 147) == 146) ? false : true)) {
            b33Var2.X();
            if ((i & 1) == 0 || b33Var2.B()) {
                f3 = lb9.a;
                i5 = i7 & (-234881025);
                mb9Var3 = new mb9();
                z4 = true;
            } else {
                b33Var2.V();
                int i9 = i7 & (-234881025);
                z4 = z2;
                mb9Var3 = mb9Var;
                i5 = i9;
                f3 = f;
            }
            b33Var2.r();
            b33Var2.b0(-1150462613);
            Object objP2 = b33Var2.P();
            int i10 = i5;
            zh0 zh0Var = kf1.a;
            if (objP2 == zh0Var) {
                objP2 = fo0.h(b33Var2);
            }
            aq5 aq5Var3 = (aq5) objP2;
            b33Var2.q(false);
            hq2 hq2VarG0 = d6.g0(1, b33Var2);
            zq5 zq5VarO = w22.o(aq5Var3, b33Var2, 0);
            long j4 = (z4 && z) ? kb9Var.e : (!z4 || z) ? kb9Var.c : kb9Var.a;
            if (z4 && z) {
                j = j4;
                j2 = kb9Var.f;
            } else {
                j = j4;
                j2 = (!z4 || z) ? kb9Var.d : kb9Var.b;
            }
            if (mb9Var3 == null) {
                b33Var2.b0(-1150047834);
                b33Var2.q(false);
                f4 = f3;
                aq5Var = aq5Var3;
                mb9Var4 = mb9Var3;
                zq5Var = zq5VarO;
                j3 = j2;
                roVar = null;
            } else {
                b33Var2.b0(239996347);
                int i11 = i10 >> 12;
                Object objP3 = b33Var2.P();
                if (objP3 == zh0Var) {
                    objP3 = new r98();
                    b33Var2.k0(objP3);
                }
                r98 r98Var = (r98) objP3;
                boolean zG = b33Var2.g(aq5Var3);
                zq5Var = zq5VarO;
                Object objP4 = b33Var2.P();
                if (zG || objP4 == zh0Var) {
                    j3 = j2;
                    objP4 = new bh0(aq5Var3, r98Var, null, (byte) 1);
                    b33Var2.k0(objP4);
                } else {
                    j3 = j2;
                }
                mj7.W(b33Var2, (v13) objP4, aq5Var3);
                ws3 ws3Var = (ws3) i81.S0(r98Var);
                float f7 = 0.0f;
                if (z4 && !(ws3Var instanceof gv6) && (ws3Var instanceof ff3)) {
                    f7 = 1.0f;
                }
                Object objP5 = b33Var2.P();
                if (objP5 == zh0Var) {
                    aq5Var = aq5Var3;
                    f4 = f3;
                    objP5 = new um(new d72(f7), mj7.p, (Object) null, 12);
                    b33Var2.k0(objP5);
                } else {
                    f4 = f3;
                    aq5Var = aq5Var3;
                }
                um umVar = (um) objP5;
                d72 d72Var = new d72(f7);
                boolean zI = b33Var2.i(umVar) | b33Var2.d(f7) | (((i11 & 14) ^ 6) > 4 && b33Var2.h(z4)) | b33Var2.g(mb9Var3) | b33Var2.i(ws3Var);
                Object objP6 = b33Var2.P();
                if (zI || objP6 == zh0Var) {
                    mb9 mb9Var5 = mb9Var3;
                    objP6 = new ch0(umVar, f7, z4, mb9Var5, ws3Var, null, (byte) 1);
                    mb9Var4 = mb9Var5;
                    b33Var2.k0(objP6);
                } else {
                    mb9Var4 = mb9Var3;
                }
                mj7.W(b33Var2, (v13) objP6, d72Var);
                roVar = umVar.d;
                b33Var2.q(false);
            }
            float f8 = roVar != null ? ((d72) roVar.Y.getValue()).X : 0.0f;
            boolean zBooleanValue = ((Boolean) zq5Var.getValue()).booleanValue();
            b33Var2.b0(-585100128);
            p08 p08VarM = zBooleanValue ? p08Var3 : z ? p08Var2 : p08Var;
            if ((p08Var instanceof fk7) && (p08Var3 instanceof fk7) && (p08Var2 instanceof fk7)) {
                b33Var2.b0(-1740235478);
                b33Var2.Z(359505585, pb9Var);
                p08VarM.getClass();
                z5 = false;
                p08VarM = ah.M((fk7) p08VarM, hq2VarG0, b33Var2, 0);
            } else if ((p08Var instanceof fk7) && (p08Var3 instanceof fk7) && (p08Var2 instanceof fk7)) {
                b33Var2.b0(-1740097652);
                b33Var2.Z(359510031, pb9Var);
                p08VarM.getClass();
                z5 = false;
                p08VarM = ah.M((fk7) p08VarM, hq2VarG0, b33Var2, 0);
            } else {
                b33Var2.b0(-1740015006);
                b33Var2.q(false);
                b33Var2.q(false);
                final p08 p08Var4 = p08VarM;
                b33Var2.b0(909402813);
                vmVarA = wm.a(0.0f, d6.g0(1, b33Var2), null, b33Var2, 0, 12);
                vm vmVarA2 = w58.a(0L, d6.g0(3, b33Var2), null, b33Var2, 0, 12);
                b33Var = b33Var2;
                if (d72.a(((d72) vmVarA.getValue()).X, 0.0f) > 0) {
                    b33Var.q(false);
                    rd0Var = null;
                } else {
                    boolean zD = b33Var.d(((d72) vmVarA.getValue()).X) | b33Var.f(((p81) vmVarA2.getValue()).a) | b33Var.g(null);
                    Object objP7 = b33Var.P();
                    if (zD || objP7 == zh0Var) {
                        objP7 = new rd0(((d72) vmVarA.getValue()).X, new nb8(((p81) vmVarA2.getValue()).a));
                        b33Var.k0(objP7);
                    }
                    rd0Var = (rd0) objP7;
                    b33Var.q(false);
                }
                float fA = zg0.a();
                f5 = zg0.d;
                float f9 = zg0.e;
                float f10 = zg0.f;
                f6 = f4;
                final float f11 = d72.a(f6, fA) >= 0 ? zg0.g : d72.a(f6, f5) < 0 ? zg0.h : d72.a(f6, f9) < 0 ? zg0.i : d72.a(f6, f10) < 0 ? zg0.j : zg0.k;
                final float f12 = d72.a(f6, zg0.a()) >= 0 ? zg0.m : d72.a(f6, f5) < 0 ? zg0.l : d72.a(f6, f9) < 0 ? zg0.n : d72.a(f6, f10) < 0 ? zg0.o : zg0.p;
                if (d72.a(f6, f5) >= 0) {
                    b33Var.b0(-623485538);
                    b89Var = ((h75) b33Var.k(j75.b)).b.m;
                    z6 = false;
                    b33Var.q(false);
                } else {
                    z6 = false;
                    if (d72.a(f6, f9) < 0) {
                        b33Var.b0(-623483041);
                        b89Var = ((h75) b33Var.k(j75.b)).b.h;
                        b33Var.q(false);
                    } else if (d72.a(f6, f10) < 0) {
                        b33Var.b0(-623480479);
                        b89Var = ((h75) b33Var.k(j75.b)).b.f;
                        b33Var.q(false);
                    } else {
                        b33Var.b0(-623478591);
                        b89Var = ((h75) b33Var.k(j75.b)).b.d;
                        b33Var.q(false);
                    }
                }
                final b89 b89Var2 = b89Var;
                objP = b33Var.P();
                if (objP == zh0Var) {
                    objP = new e59((byte) 22);
                    b33Var.k0(objP);
                }
                final ll5 ll5VarB = nw7.b(ll5Var, z6, (h13) objP);
                final long j5 = j3;
                final ce1 ce1VarY = rw.Y(-1060133766, new v13() { // from class: nb9
                    @Override // defpackage.v13
                    public final Object l(Object obj, Object obj2) {
                        lf1 lf1Var2 = (lf1) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        b33 b33Var3 = (b33) lf1Var2;
                        if (b33Var3.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                            v62.p(j5, b89Var2, rw.Y(2064547490, new cf2(f6, z46Var, f11, f12, ce1Var), b33Var3), b33Var3, 384);
                        } else {
                            b33Var3.V();
                        }
                        return dj9.a;
                    }
                }, b33Var);
                rb2 rb2Var = ht8.a;
                if (aq5Var != null) {
                    b33Var.b0(643383721);
                    Object objP8 = b33Var.P();
                    if (objP8 == zh0Var) {
                        objP8 = fo0.h(b33Var);
                    }
                    aq5Var2 = (aq5) objP8;
                    b33Var.q(false);
                } else {
                    b33Var.b0(-533435666);
                    b33Var.q(false);
                    aq5Var2 = aq5Var;
                }
                rb2 rb2Var2 = ht8.a;
                final float f13 = ((d72) b33Var.k(rb2Var2)).X + 0.0f + 0.0f;
                final float f14 = f8;
                zz6[] zz6VarArr = {yi1.a.a(new p81(j5)), rb2Var2.a(new d72(f13))};
                final rd0 rd0Var2 = rd0Var;
                final long j6 = j;
                st3.e(zz6VarArr, rw.Y(-1839065134, new v13() { // from class: ft8
                    @Override // defpackage.v13
                    public final Object l(Object obj, Object obj2) {
                        lf1 lf1Var2 = (lf1) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        b33 b33Var3 = (b33) lf1Var2;
                        if (b33Var3.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                            we3 we3Var = zs3.a;
                            ll5 ll5VarC = ll5VarB.c(ok5.b);
                            rb2 rb2Var3 = li7.a;
                            ((yi7) b33Var3.k(rb2Var3)).getClass();
                            ll5 ll5VarC2 = ll5VarC.c(il5.b);
                            long jC = ht8.c(j6, f13, b33Var3);
                            float fD0 = ((r02) b33Var3.k(jg1.i)).D0(f14);
                            p08 p08Var5 = p08Var4;
                            ll5 ll5VarB2 = ht8.b(ll5VarC2, p08Var5, jC, rd0Var2, fD0);
                            ((yi7) b33Var3.k(rb2Var3)).getClass();
                            ll5 ll5VarB3 = l80.B(k75.w0(ll5VarB2, z, aq5Var2, li7.a(false, 0.0f, 0L, p08Var5, 215), z4, null, h13Var));
                            b85 b85VarC = de0.c(t.j0, true);
                            int iHashCode = Long.hashCode(b33Var3.U);
                            sb6 sb6VarM = b33Var3.m();
                            ll5 ll5VarB4 = bi1.B(b33Var3, ll5VarB3);
                            ff1.l.getClass();
                            b33Var3.e0();
                            if (b33Var3.T) {
                                b33Var3.l(p74.W0);
                            } else {
                                b33Var3.n0();
                            }
                            nl8.B(b33Var3, t.O0, b85VarC);
                            nl8.B(b33Var3, t.N0, sb6VarM);
                            nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                            nl8.y(b33Var3);
                            nl8.B(b33Var3, t.M0, ll5VarB4);
                            um2.p(0, ce1VarY, b33Var3, true);
                        } else {
                            b33Var3.V();
                        }
                        return dj9.a;
                    }
                }, b33Var), b33Var, 56);
                z3 = z4;
                mb9Var2 = mb9Var4;
                f2 = f6;
            }
            u06.w(b33Var2, z5, z5, z5);
            final p08 p08Var42 = p08VarM;
            b33Var2.b0(909402813);
            vmVarA = wm.a(0.0f, d6.g0(1, b33Var2), null, b33Var2, 0, 12);
            vm vmVarA22 = w58.a(0L, d6.g0(3, b33Var2), null, b33Var2, 0, 12);
            b33Var = b33Var2;
            if (d72.a(((d72) vmVarA.getValue()).X, 0.0f) > 0) {
            }
            float fA2 = zg0.a();
            f5 = zg0.d;
            float f92 = zg0.e;
            float f102 = zg0.f;
            f6 = f4;
            final float f112 = d72.a(f6, fA2) >= 0 ? zg0.g : d72.a(f6, f5) < 0 ? zg0.h : d72.a(f6, f92) < 0 ? zg0.i : d72.a(f6, f102) < 0 ? zg0.j : zg0.k;
            final float f122 = d72.a(f6, zg0.a()) >= 0 ? zg0.m : d72.a(f6, f5) < 0 ? zg0.l : d72.a(f6, f92) < 0 ? zg0.n : d72.a(f6, f102) < 0 ? zg0.o : zg0.p;
            if (d72.a(f6, f5) >= 0) {
            }
            final b89 b89Var22 = b89Var;
            objP = b33Var.P();
            if (objP == zh0Var) {
            }
            final ll5 ll5VarB2 = nw7.b(ll5Var, z6, (h13) objP);
            final long j52 = j3;
            final ce1 ce1VarY2 = rw.Y(-1060133766, new v13() { // from class: nb9
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    lf1 lf1Var2 = (lf1) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    b33 b33Var3 = (b33) lf1Var2;
                    if (b33Var3.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                        v62.p(j52, b89Var22, rw.Y(2064547490, new cf2(f6, z46Var, f112, f122, ce1Var), b33Var3), b33Var3, 384);
                    } else {
                        b33Var3.V();
                    }
                    return dj9.a;
                }
            }, b33Var);
            rb2 rb2Var3 = ht8.a;
            if (aq5Var != null) {
            }
            rb2 rb2Var22 = ht8.a;
            final float f132 = ((d72) b33Var.k(rb2Var22)).X + 0.0f + 0.0f;
            final float f142 = f8;
            zz6[] zz6VarArr2 = {yi1.a.a(new p81(j52)), rb2Var22.a(new d72(f132))};
            final rd0 rd0Var22 = rd0Var;
            final long j62 = j;
            st3.e(zz6VarArr2, rw.Y(-1839065134, new v13() { // from class: ft8
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    lf1 lf1Var2 = (lf1) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    b33 b33Var3 = (b33) lf1Var2;
                    if (b33Var3.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                        we3 we3Var = zs3.a;
                        ll5 ll5VarC = ll5VarB2.c(ok5.b);
                        rb2 rb2Var32 = li7.a;
                        ((yi7) b33Var3.k(rb2Var32)).getClass();
                        ll5 ll5VarC2 = ll5VarC.c(il5.b);
                        long jC = ht8.c(j62, f132, b33Var3);
                        float fD0 = ((r02) b33Var3.k(jg1.i)).D0(f142);
                        p08 p08Var5 = p08Var42;
                        ll5 ll5VarB22 = ht8.b(ll5VarC2, p08Var5, jC, rd0Var22, fD0);
                        ((yi7) b33Var3.k(rb2Var32)).getClass();
                        ll5 ll5VarB3 = l80.B(k75.w0(ll5VarB22, z, aq5Var2, li7.a(false, 0.0f, 0L, p08Var5, 215), z4, null, h13Var));
                        b85 b85VarC = de0.c(t.j0, true);
                        int iHashCode = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM = b33Var3.m();
                        ll5 ll5VarB4 = bi1.B(b33Var3, ll5VarB3);
                        ff1.l.getClass();
                        b33Var3.e0();
                        if (b33Var3.T) {
                            b33Var3.l(p74.W0);
                        } else {
                            b33Var3.n0();
                        }
                        nl8.B(b33Var3, t.O0, b85VarC);
                        nl8.B(b33Var3, t.N0, sb6VarM);
                        nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                        nl8.y(b33Var3);
                        nl8.B(b33Var3, t.M0, ll5VarB4);
                        um2.p(0, ce1VarY2, b33Var3, true);
                    } else {
                        b33Var3.V();
                    }
                    return dj9.a;
                }
            }, b33Var), b33Var, 56);
            z3 = z4;
            mb9Var2 = mb9Var4;
            f2 = f6;
        } else {
            b33Var = b33Var2;
            b33Var.V();
            f2 = f;
            z3 = z2;
            mb9Var2 = mb9Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: ob9
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    op8.a(z, h13Var, ll5Var, f2, z3, pb9Var, kb9Var, mb9Var2, z46Var, ce1Var, (lf1) obj, o42.t0(i | 1), o42.t0(i2));
                    return dj9.a;
                }
            };
        }
    }

    public static final void b(ll5 ll5Var, boolean z, float[] fArr, h13 h13Var, lf1 lf1Var, int i) {
        int i2;
        int i3;
        boolean z2;
        boolean z3;
        boolean z4;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1813075079);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = (b33Var.g(ll5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 48;
        if ((i & 384) == 0) {
            i4 = i2 | 176;
        }
        if ((i & 3072) == 0) {
            i4 |= b33Var.i(fArr != null ? new l75(fArr) : null) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= b33Var.i(h13Var) ? 16384 : 8192;
        }
        if ((i4 & 9363) == 9362 && b33Var.E()) {
            b33Var.V();
            z4 = z;
        } else {
            b33Var.X();
            if ((i & 1) == 0 || b33Var.B()) {
                i3 = i4 & (-897);
                z2 = true;
            } else {
                b33Var.V();
                i3 = i4 & (-897);
                z2 = z;
            }
            b33Var.r();
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                kg1 kg1Var = new kg1(mj7.s0(b33Var));
                b33Var.k0(kg1Var);
                objP = kg1Var;
            }
            im1 im1Var = ((kg1) objP).X;
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new zu9(im1Var);
                b33Var.k0(objP2);
            }
            zu9 zu9Var = (zu9) objP2;
            Object objP3 = b33Var.P();
            byte b2 = 0;
            if (objP3 == zh0Var) {
                objP3 = new xu9(b2);
                b33Var.k0(objP3);
            }
            h13 h13Var2 = (h13) objP3;
            boolean zI = b33Var.i(zu9Var);
            Object objP4 = b33Var.P();
            if (zI || objP4 == zh0Var) {
                objP4 = new mq9(zu9Var, b);
                b33Var.k0(objP4);
            }
            h13 h13Var3 = (h13) objP4;
            boolean zF = b33Var.f(0L) | b33Var.i(zu9Var) | ((57344 & i3) == 16384) | ((i3 & 112) == 32) | b33Var.i(fArr != null ? new l75(fArr) : null);
            Object objP5 = b33Var.P();
            if (zF || objP5 == zh0Var) {
                z3 = z2;
                uk ukVar = new uk((Object) zu9Var, (Object) h13Var, z3, (Object) fArr, (byte) 6);
                b33Var.k0(ukVar);
                objP5 = ukVar;
            } else {
                z3 = z2;
            }
            yd5.b(h13Var2, ll5Var, h13Var3, null, (h13) objP5, b33Var, ((i3 << 3) & 112) | 6, 8);
            z4 = z3;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new q11((Object) ll5Var, z4, (Object) fArr, (Object) h13Var, i, (byte) 10);
        }
    }

    public static final void c(int i, StringBuilder sb) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("?");
            if (i2 < i - 1) {
                sb.append(",");
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        if (r11 >= r2) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        if (r10 <= r7) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        if (r9 >= r6) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        if (r8 <= r5) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
    
        if (r21 != 3) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
    
        if (r21 != 4) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0050, code lost:
    
        if (r21 != 3) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
    
        r1 = r11 - r19.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
    
        if (r21 != 4) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0059, code lost:
    
        r1 = r19.a - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005d, code lost:
    
        if (r21 != 5) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005f, code lost:
    
        r1 = r9 - r19.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r21 != 6) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
    
        r1 = r19.b - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006d, code lost:
    
        if (r1 >= 0.0f) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006f, code lost:
    
        r1 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0071, code lost:
    
        if (r21 != 3) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0073, code lost:
    
        r11 = r11 - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0075, code lost:
    
        if (r21 != 4) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0077, code lost:
    
        r11 = r2 - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007a, code lost:
    
        if (r21 != 5) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007c, code lost:
    
        r11 = r9 - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007f, code lost:
    
        if (r21 != 6) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0081, code lost:
    
        r11 = r6 - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0087, code lost:
    
        if (r11 >= 1.0f) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0089, code lost:
    
        r11 = 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008c, code lost:
    
        if (r1 >= r11) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x008e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x008f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0090, code lost:
    
        defpackage.qi0.p("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0093, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0094, code lost:
    
        defpackage.qi0.p("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0097, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0098, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean d(qc7 qc7Var, qc7 qc7Var2, qc7 qc7Var3, int i) {
        boolean zE = e(i, qc7Var3, qc7Var);
        float f = qc7Var3.b;
        float f2 = qc7Var3.d;
        float f3 = qc7Var3.a;
        float f4 = qc7Var3.c;
        float f5 = qc7Var.d;
        float f6 = qc7Var.b;
        float f7 = qc7Var.c;
        float f8 = qc7Var.a;
        if (!zE && e(i, qc7Var2, qc7Var)) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i != 6) {
                            qi0.p("This function should only be used for 2-D focus search");
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean e(int i, qc7 qc7Var, qc7 qc7Var2) {
        if (i == 3 || i == 4) {
            return qc7Var.d > qc7Var2.b && qc7Var.b < qc7Var2.d;
        }
        if (i == 5 || i == 6) {
            return qc7Var.c > qc7Var2.a && qc7Var.a < qc7Var2.c;
        }
        qi0.p("This function should only be used for 2-D focus search");
        return false;
    }

    public static final void f(sv2 sv2Var, dr5 dr5Var) {
        if (!sv2Var.X.r0) {
            gq3.b("visitChildren called on an unattached node");
        }
        dr5 dr5Var2 = new dr5(new kl5[16]);
        kl5 kl5Var = sv2Var.X;
        kl5 kl5Var2 = kl5Var.j0;
        if (kl5Var2 == null) {
            eh9.N(dr5Var2, kl5Var);
        } else {
            dr5Var2.b(kl5Var2);
        }
        while (true) {
            int i = dr5Var2.Z;
            if (i == 0) {
                return;
            }
            kl5 kl5VarT0 = (kl5) dr5Var2.k(i - 1);
            if ((kl5VarT0.h0 & 1024) == 0) {
                eh9.N(dr5Var2, kl5VarT0);
            } else {
                while (true) {
                    if (kl5VarT0 == null) {
                        break;
                    }
                    if ((kl5VarT0.Z & 1024) != 0) {
                        dr5 dr5Var3 = null;
                        while (kl5VarT0 != null) {
                            if (kl5VarT0 instanceof sv2) {
                                sv2 sv2Var2 = (sv2) kl5VarT0;
                                if (sv2Var2.r0 && !eh9.A0(sv2Var2).U0) {
                                    if (sv2Var2.t1().a) {
                                        dr5Var.b(sv2Var2);
                                    } else {
                                        f(sv2Var2, dr5Var);
                                    }
                                }
                            } else if ((kl5VarT0.Z & 1024) != 0 && (kl5VarT0 instanceof c02)) {
                                int i2 = 0;
                                for (kl5 kl5Var3 = ((c02) kl5VarT0).t0; kl5Var3 != null; kl5Var3 = kl5Var3.j0) {
                                    if ((kl5Var3.Z & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            kl5VarT0 = kl5Var3;
                                        } else {
                                            if (dr5Var3 == null) {
                                                dr5Var3 = new dr5(new kl5[16]);
                                            }
                                            if (kl5VarT0 != null) {
                                                dr5Var3.b(kl5VarT0);
                                                kl5VarT0 = null;
                                            }
                                            dr5Var3.b(kl5Var3);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            kl5VarT0 = eh9.t0(dr5Var3);
                        }
                    } else {
                        kl5VarT0 = kl5VarT0.j0;
                    }
                }
            }
        }
    }

    public static final sv2 g(dr5 dr5Var, qc7 qc7Var, int i) {
        qc7 qc7VarI;
        sv2 sv2Var = null;
        if (i == 3) {
            qc7VarI = qc7Var.i((qc7Var.c - qc7Var.a) + 1.0f, 0.0f);
        } else if (i == 4) {
            qc7VarI = qc7Var.i(-((qc7Var.c - qc7Var.a) + 1.0f), 0.0f);
        } else if (i == 5) {
            qc7VarI = qc7Var.i(0.0f, (qc7Var.d - qc7Var.b) + 1.0f);
        } else {
            if (i != 6) {
                qi0.p("This function should only be used for 2-D focus search");
                return null;
            }
            qc7VarI = qc7Var.i(0.0f, -((qc7Var.d - qc7Var.b) + 1.0f));
        }
        Object[] objArr = dr5Var.X;
        int i2 = dr5Var.Z;
        for (int i3 = 0; i3 < i2; i3++) {
            sv2 sv2Var2 = (sv2) objArr[i3];
            if (a52.P(sv2Var2)) {
                qc7 qc7VarC = a52.C(sv2Var2);
                if (m(qc7VarC, qc7VarI, qc7Var, i)) {
                    sv2Var = sv2Var2;
                    qc7VarI = qc7VarC;
                }
            }
        }
        return sv2Var;
    }

    public static final boolean h(sv2 sv2Var, int i, h13 h13Var) {
        qc7 qc7Var;
        dr5 dr5Var = new dr5(new sv2[16]);
        f(sv2Var, dr5Var);
        int i2 = dr5Var.Z;
        if (i2 <= 1) {
            sv2 sv2Var2 = (sv2) (i2 == 0 ? null : dr5Var.X[0]);
            if (sv2Var2 != null) {
                return ((Boolean) h13Var.b(sv2Var2)).booleanValue();
            }
        } else {
            if (i == 7) {
                i = 4;
            }
            if (i == 4 || i == 6) {
                qc7 qc7VarC = a52.C(sv2Var);
                float f = qc7VarC.a;
                float f2 = qc7VarC.b;
                qc7Var = new qc7(f, f2, f, f2);
            } else {
                if (i != 3 && i != 5) {
                    qi0.p("This function should only be used for 2-D focus search");
                    return false;
                }
                qc7 qc7VarC2 = a52.C(sv2Var);
                float f3 = qc7VarC2.c;
                float f4 = qc7VarC2.d;
                qc7Var = new qc7(f3, f4, f3, f4);
            }
            sv2 sv2VarG = g(dr5Var, qc7Var, i);
            if (sv2VarG != null) {
                return ((Boolean) h13Var.b(sv2VarG)).booleanValue();
            }
        }
        return false;
    }

    public static String i(String str) {
        if (rp8.e0(str) || str.length() > 4096) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = ju3.a;
        hr7 hr7Var = hr7.a;
        n33 n33Var = new n33(gd7.b(ju3.a(hr7Var.g(), hr7Var.c("link.temu"), "auvalys://temu/"), str));
        while (n33Var.hasNext()) {
            String strJ = j(((e75) n33Var.next()).c());
            if (strJ != null) {
                return strJ;
            }
        }
        return null;
    }

    public static String j(String str) {
        List listZ;
        Object next;
        String strC;
        String string = rp8.D0(str).toString();
        if (string != null && string.length() <= 512) {
            ConcurrentHashMap concurrentHashMap = ju3.a;
            hr7 hr7Var = hr7.a;
            String strF = hr7Var.f();
            String strConcat = (strF == null || (strC = hr7Var.c("link.temu")) == null) ? null : strF.concat(strC);
            if (strConcat == null) {
                listZ = r55.Y("auvalys://temu/");
            } else {
                String strU0 = rp8.u0(strConcat, "://", strConcat);
                listZ = r55.Z(strConcat, "http://".concat(strU0), strU0, "auvalys://temu/");
            }
            Iterator it = listZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String str2 = (String) next;
                if (string.regionMatches(true, 0, str2, 0, str2.length())) {
                    break;
                }
            }
            String str3 = (String) next;
            if (str3 != null) {
                String strSubstring = string.substring(str3.length());
                int length = strSubstring.length();
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    }
                    char cCharAt = strSubstring.charAt(i);
                    if (cCharAt == '/' || cCharAt == '?' || cCharAt == '#' || y76.L(cCharAt)) {
                        break;
                    }
                    i++;
                }
                if (i >= 0) {
                    strSubstring = strSubstring.substring(0, i);
                }
                return p(strSubstring);
            }
        }
        return null;
    }

    public static final boolean k(int i, s4 s4Var, sv2 sv2Var, qc7 qc7Var) {
        if (r(i, s4Var, sv2Var, qc7Var)) {
            return true;
        }
        Boolean bool = (Boolean) y76.S(sv2Var, i, new ja1(((zu2) ((rg) eh9.B0(sv2Var)).getFocusOwner()).g(), sv2Var, qc7Var, i, s4Var));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final float l(int i, c79 c79Var) {
        if (i < 0) {
            return 0.0f;
        }
        b79 b79Var = c79Var.a;
        oo5 oo5Var = c79Var.b;
        if (b79Var.a.Y.length() == 0) {
            return 0.0f;
        }
        int iMin = Math.min(oo5Var.d(i), Math.min(oo5Var.b - 1, oo5Var.f - 1));
        if (i > oo5Var.c(iMin, false)) {
            return 0.0f;
        }
        oo5Var.l(iMin);
        ArrayList arrayList = oo5Var.h;
        o76 o76Var = (o76) arrayList.get(s22.B(iMin, arrayList));
        return o76Var.a.d.g(iMin - o76Var.d);
    }

    public static final boolean m(qc7 qc7Var, qc7 qc7Var2, qc7 qc7Var3, int i) {
        if (!n(i, qc7Var, qc7Var3)) {
            return false;
        }
        if (n(i, qc7Var2, qc7Var3) && !d(qc7Var3, qc7Var, qc7Var2, i)) {
            return !d(qc7Var3, qc7Var2, qc7Var, i) && o(i, qc7Var3, qc7Var) < o(i, qc7Var3, qc7Var2);
        }
        return true;
    }

    public static final boolean n(int i, qc7 qc7Var, qc7 qc7Var2) {
        if (i == 3) {
            float f = qc7Var2.c;
            float f2 = qc7Var2.a;
            float f3 = qc7Var.c;
            return (f > f3 || f2 >= f3) && f2 > qc7Var.a;
        }
        if (i == 4) {
            float f4 = qc7Var2.a;
            float f5 = qc7Var2.c;
            float f6 = qc7Var.a;
            return (f4 < f6 || f5 <= f6) && f5 < qc7Var.c;
        }
        if (i == 5) {
            float f7 = qc7Var2.d;
            float f8 = qc7Var2.b;
            float f9 = qc7Var.d;
            return (f7 > f9 || f8 >= f9) && f8 > qc7Var.b;
        }
        if (i != 6) {
            qi0.p("This function should only be used for 2-D focus search");
            return false;
        }
        float f10 = qc7Var2.b;
        float f11 = qc7Var2.d;
        float f12 = qc7Var.b;
        return (f10 < f12 || f11 <= f12) && f11 < qc7Var.d;
    }

    public static final long o(int i, qc7 qc7Var, qc7 qc7Var2) {
        float f;
        float f2;
        float fB;
        float f3;
        float f4;
        if (i == 3) {
            f = qc7Var.a;
            f2 = qc7Var2.c;
        } else if (i == 4) {
            f = qc7Var2.a;
            f2 = qc7Var.c;
        } else if (i == 5) {
            f = qc7Var.b;
            f2 = qc7Var2.d;
        } else {
            if (i != 6) {
                qi0.p("This function should only be used for 2-D focus search");
                return 0L;
            }
            f = qc7Var2.b;
            f2 = qc7Var.d;
        }
        float f5 = f - f2;
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        long j = (long) f5;
        if (i == 3 || i == 4) {
            float f6 = qc7Var.b;
            fB = wl1.B(qc7Var.d, f6, 2.0f, f6);
            f3 = qc7Var2.b;
            f4 = qc7Var2.d;
        } else {
            if (i != 5 && i != 6) {
                qi0.p("This function should only be used for 2-D focus search");
                return 0L;
            }
            float f7 = qc7Var.a;
            fB = wl1.B(qc7Var.c, f7, 2.0f, f7);
            f3 = qc7Var2.a;
            f4 = qc7Var2.c;
        }
        long j2 = (long) (fB - (((f4 - f3) / 2.0f) + f3));
        return (j2 * j2) + (13 * j * j);
    }

    public static String p(String str) {
        if (str == null || str.length() > 64) {
            return null;
        }
        StringBuilder sb = new StringBuilder(8);
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (!y76.L(cCharAt) && cCharAt != '-' && cCharAt != 8208 && cCharAt != 8209 && cCharAt != 8211 && cCharAt != 8212) {
                String strValueOf = String.valueOf(cCharAt);
                Locale locale = Locale.ROOT;
                locale.getClass();
                String upperCase = strValueOf.toUpperCase(locale);
                upperCase.getClass();
                if (upperCase.length() != 1 || !rp8.S("23456789ABCDEFGHJKMNPQRSTUVWXYZ", upperCase.charAt(0))) {
                    return null;
                }
                sb.append(upperCase.charAt(0));
                if (sb.length() > 8) {
                    return null;
                }
            }
        }
        String string = sb.toString();
        if (string.length() == 8) {
            return string;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object q(je8 je8Var, fk1 fk1Var) {
        bo9 bo9Var;
        je8 je8Var2;
        Throwable th;
        tf0 tf0Var;
        if (fk1Var instanceof bo9) {
            bo9Var = (bo9) fk1Var;
            int i = bo9Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                bo9Var.k0 = i - Integer.MIN_VALUE;
            } else {
                bo9Var = new bo9(fk1Var);
            }
        }
        Object obj = bo9Var.j0;
        int i2 = bo9Var.k0;
        if (i2 != 0) {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tf0Var = bo9Var.i0;
            je8Var2 = bo9Var.h0;
            try {
                x32.R(obj);
                r55.D(je8Var2, null);
                return tf0Var;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    r55.D(je8Var2, th);
                    throw th3;
                }
            }
        }
        x32.R(obj);
        try {
            tf0 tf0Var2 = new tf0();
            bo9Var.h0 = je8Var;
            bo9Var.i0 = tf0Var2;
            bo9Var.k0 = 1;
            je8Var.X.J(tf0Var2);
            dj9 dj9Var = dj9.a;
            jm1 jm1Var = jm1.X;
            if (dj9Var == jm1Var) {
                return jm1Var;
            }
            je8Var2 = je8Var;
            tf0Var = tf0Var2;
            r55.D(je8Var2, null);
            return tf0Var;
        } catch (Throwable th4) {
            je8Var2 = je8Var;
            th = th4;
            throw th;
        }
    }

    public static final boolean r(int i, s4 s4Var, sv2 sv2Var, qc7 qc7Var) {
        sv2 sv2VarG;
        dr5 dr5Var = new dr5(new sv2[16]);
        if (!sv2Var.X.r0) {
            gq3.b("visitChildren called on an unattached node");
        }
        dr5 dr5Var2 = new dr5(new kl5[16]);
        kl5 kl5Var = sv2Var.X;
        kl5 kl5Var2 = kl5Var.j0;
        if (kl5Var2 == null) {
            eh9.N(dr5Var2, kl5Var);
        } else {
            dr5Var2.b(kl5Var2);
        }
        while (true) {
            int i2 = dr5Var2.Z;
            if (i2 == 0) {
                break;
            }
            kl5 kl5VarT0 = (kl5) dr5Var2.k(i2 - 1);
            if ((kl5VarT0.h0 & 1024) == 0) {
                eh9.N(dr5Var2, kl5VarT0);
            } else {
                while (true) {
                    if (kl5VarT0 == null) {
                        break;
                    }
                    if ((kl5VarT0.Z & 1024) != 0) {
                        dr5 dr5Var3 = null;
                        while (kl5VarT0 != null) {
                            if (kl5VarT0 instanceof sv2) {
                                sv2 sv2Var2 = (sv2) kl5VarT0;
                                if (sv2Var2.r0) {
                                    dr5Var.b(sv2Var2);
                                }
                            } else if ((kl5VarT0.Z & 1024) != 0 && (kl5VarT0 instanceof c02)) {
                                int i3 = 0;
                                for (kl5 kl5Var3 = ((c02) kl5VarT0).t0; kl5Var3 != null; kl5Var3 = kl5Var3.j0) {
                                    if ((kl5Var3.Z & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            kl5VarT0 = kl5Var3;
                                        } else {
                                            if (dr5Var3 == null) {
                                                dr5Var3 = new dr5(new kl5[16]);
                                            }
                                            if (kl5VarT0 != null) {
                                                dr5Var3.b(kl5VarT0);
                                                kl5VarT0 = null;
                                            }
                                            dr5Var3.b(kl5Var3);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            kl5VarT0 = eh9.t0(dr5Var3);
                        }
                    } else {
                        kl5VarT0 = kl5VarT0.j0;
                    }
                }
            }
        }
        while (dr5Var.Z != 0 && (sv2VarG = g(dr5Var, qc7Var, i)) != null) {
            if (sv2VarG.t1().a) {
                return ((Boolean) s4Var.b(sv2VarG)).booleanValue();
            }
            if (k(i, s4Var, sv2VarG, qc7Var)) {
                return true;
            }
            dr5Var.j(sv2VarG);
        }
        return false;
    }

    public static final ur3 s(lr3 lr3Var) {
        return new ur3(lr3Var.a, lr3Var.b, lr3Var.c, lr3Var.d);
    }

    public static final Boolean t(int i, s4 s4Var, sv2 sv2Var, qc7 qc7Var) {
        int iOrdinal = sv2Var.w1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                sv2 sv2VarE = a52.E(sv2Var);
                if (sv2VarE == null) {
                    qi0.p("ActiveParent must have a focusedChild");
                    return null;
                }
                int iOrdinal2 = sv2VarE.w1().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        Boolean boolT = t(i, s4Var, sv2VarE, qc7Var);
                        if (!tt3.o0(boolT, Boolean.FALSE)) {
                            return boolT;
                        }
                        if (qc7Var == null) {
                            if (sv2VarE.w1() != ov2.Y) {
                                qi0.p("Searching for active node in inactive hierarchy");
                                return null;
                            }
                            sv2 sv2VarA = a52.A(sv2VarE);
                            if (sv2VarA == null) {
                                qi0.p("ActiveParent must have a focusedChild");
                                return null;
                            }
                            qc7Var = a52.C(sv2VarA);
                        }
                        return Boolean.valueOf(k(i, s4Var, sv2Var, qc7Var));
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            k91.d();
                            return null;
                        }
                        qi0.p("ActiveParent must have a focusedChild");
                        return null;
                    }
                }
                if (qc7Var == null) {
                    qc7Var = a52.C(sv2VarE);
                }
                return Boolean.valueOf(k(i, s4Var, sv2Var, qc7Var));
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return sv2Var.t1().a ? (Boolean) s4Var.b(sv2Var) : qc7Var == null ? Boolean.valueOf(h(sv2Var, i, s4Var)) : Boolean.valueOf(r(i, s4Var, sv2Var, qc7Var));
                }
                k91.d();
                return null;
            }
        }
        return Boolean.valueOf(h(sv2Var, i, s4Var));
    }
}
