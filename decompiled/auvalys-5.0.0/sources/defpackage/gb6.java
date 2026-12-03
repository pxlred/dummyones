package defpackage;

import ai.onnxruntime.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class gb6 {
    public static final float[] a;

    static {
        float[] fArr = new float[9];
        for (int i = 0; i < 9; i++) {
            fArr[i] = ((i * 0.54f) / 8.0f) + 0.46f;
        }
        a = fArr;
    }

    public static final void a(boolean z, d39 d39Var, za6 za6Var, c39 c39Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var;
        String strH;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1699695055);
        if ((i & 6) == 0) {
            i2 = (b33Var2.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? b33Var2.g(d39Var) : b33Var2.i(d39Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? b33Var2.g(za6Var) : b33Var2.i(za6Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var2.g(c39Var) ? 2048 : 1024;
        }
        if (b33Var2.S(i2 & 1, (i2 & 1171) != 1170)) {
            k76 k76Var = (k76) b33Var2.k(i89.a);
            ka1 ka1VarA = ia1.a(rw.e, t.x0, b33Var2, 48);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            il5 il5Var = il5.b;
            ll5 ll5VarB = bi1.B(b33Var2, il5Var);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z2 = b33Var2.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var2, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var2, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var2, ne1Var3, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var2, ne1Var4, ll5VarB);
            el7 el7VarA = cl7.a(rw.c, t.u0, b33Var2, 48);
            int iHashCode2 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM2 = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, il5Var);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var, el7VarA);
            nl8.B(b33Var2, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
            nl8.B(b33Var2, ne1Var4, ll5VarB2);
            String strValueOf = z ? String.valueOf(Math.round(c39Var.c.h())) : d39Var != null ? String.valueOf(Math.round(d39Var.a.f)) : String.valueOf(za6Var.b());
            rb2 rb2Var = i89.b;
            z69.b(strValueOf, null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89.a(((dh9) b33Var2.k(rb2Var)).m, 0L, hk8.h(40), null, null, null, "tnum", 0L, null, 0, hk8.h(42), null, 0, 16646077), b33Var2, 0, 24576, 114682);
            b33 b33Var3 = b33Var2;
            if (z || d39Var != null) {
                b33Var3.b0(-468569449);
                b33Var3.q(false);
            } else {
                b33Var3.b0(-468718838);
                z69.b("/9", rr5.j0(il5Var, 1.0f, 0.0f, 0.0f, 4.0f, 6), k76Var.g, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var3.k(rb2Var)).b, b33Var3, 0, 24576, 114680);
                b33Var3 = b33Var3;
                b33Var3.q(false);
            }
            b33Var3.q(true);
            if (z || d39Var != null) {
                b33Var3.b0(611108413);
                b33Var3.q(false);
                strH = "fps";
            } else {
                strH = um2.h(b33Var3, -950121044, R.string.perf_effects, b33Var3, false);
            }
            b33 b33Var4 = b33Var3;
            z69.b(strH, null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var3.k(rb2Var)).j, b33Var4, 0, 24576, 114682);
            b33Var = b33Var4;
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new q11(z, d39Var, za6Var, c39Var, i);
        }
    }

    public static final void b(za6 za6Var, lf1 lf1Var, int i) {
        long j;
        float f;
        ne1 ne1Var = t.M0;
        ne1 ne1Var2 = t.P0;
        ne1 ne1Var3 = t.N0;
        ne1 ne1Var4 = t.O0;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1112584989);
        int i2 = i | (b33Var.g(za6Var) ? 4 : 2);
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            List listC = za6Var.c();
            List listG = g();
            il5 il5Var = il5.b;
            ll5 ll5VarF = l68.f(il5Var, 1.0f);
            el7 el7VarA = cl7.a(new ys(10.0f, true, new qi0((byte) 6)), t.s0, b33Var, 6);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var4, el7VarA);
            nl8.B(b33Var, ne1Var3, sb6VarM);
            nl8.B(b33Var, ne1Var2, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, ne1Var, ll5VarB);
            b33Var.b0(1557620314);
            int i3 = 0;
            while (i3 < 9) {
                e84 e84Var = new e84(1.0f, true);
                b85 b85VarC = de0.c(t.n0, false);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, e84Var);
                ff1.l.getClass();
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var4, b85VarC);
                nl8.B(b33Var, ne1Var3, sb6VarM2);
                nl8.B(b33Var, ne1Var2, Integer.valueOf(iHashCode2));
                nl8.y(b33Var);
                nl8.B(b33Var, ne1Var, ll5VarB2);
                hl3 hl3Var = (hl3) listG.get(i3);
                if (((Boolean) listC.get(i3)).booleanValue()) {
                    j = k76Var.e;
                    f = 0.82f;
                } else {
                    j = k76Var.g;
                    f = 0.55f;
                }
                fi3.a(hl3Var, null, l68.m(il5Var, 15.0f), p81.c(j, f), b33Var, 432, 0);
                b33Var.q(true);
                i3++;
                listG = listG;
                k76Var = k76Var;
                il5Var = il5Var;
                listC = listC;
            }
            b33Var.q(false);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gk5(za6Var, i, (byte) 4);
        }
    }

    public static final void c(final za6 za6Var, final boolean z, final c39 c39Var, final long j, final long j2, lf1 lf1Var, final int i) {
        ll5 ll5Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1632212091);
        int i2 = i | (b33Var.g(za6Var) ? 4 : 2) | (b33Var.h(z) ? 32 : 16) | (b33Var.f(j) ? 2048 : 1024) | (b33Var.f(j2) ? 16384 : 8192);
        if (b33Var.S(i2 & 1, (i2 & 9363) != 9362)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            List listC = za6Var.c();
            b33Var.b0(892761893);
            ArrayList arrayList = new ArrayList(9);
            int i3 = 0;
            for (int i4 = 9; i3 < i4; i4 = 9) {
                ArrayList arrayList2 = arrayList;
                arrayList2.add(wm.b(((Boolean) listC.get(i3)).booleanValue() ? 1.0f : 0.0f, new zg9(460, i3 * 32, ec2.a), u06.k(i3, "bar"), b33Var, 0, 20));
                i3++;
                arrayList = arrayList2;
                k76Var = k76Var;
                listC = listC;
            }
            k76 k76Var2 = k76Var;
            final ArrayList arrayList3 = arrayList;
            b33Var.q(false);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = rr5.a(0.0f);
                b33Var.k0(objP);
            }
            final um umVar = (um) objP;
            boolean zI = b33Var.i(umVar);
            Object objP2 = b33Var.P();
            if (zI || objP2 == zh0Var) {
                objP2 = new o60(umVar, null, (byte) 29);
                b33Var.k0(objP2);
            }
            mj7.W(b33Var, (v13) objP2, dj9.a);
            long j3 = k76Var2.e;
            boolean z2 = k76Var2.n;
            final long jC = p81.c(j3, z2 ? 0.07f : 0.06f);
            final long jC2 = p81.c(k76Var2.e, z2 ? 0.22f : 0.18f);
            ll5 ll5VarH = l68.h(l68.f(il5.b, 1.0f), 78.0f);
            boolean zF = ((57344 & i2) == 16384) | ((i2 & 7168) == 2048) | b33Var.f(jC) | b33Var.i(arrayList3) | ((i2 & 112) == 32) | b33Var.i(umVar) | b33Var.f(jC2);
            Object objP3 = b33Var.P();
            if (zF || objP3 == zh0Var) {
                ll5Var = ll5VarH;
                b33Var = b33Var;
                h13 h13Var = new h13() { // from class: eb6
                    @Override // defpackage.h13
                    public final Object b(Object obj) {
                        float fFloatValue;
                        ej4 ej4Var;
                        n92 n92Var = (n92) obj;
                        n92Var.getClass();
                        float fD0 = n92Var.D0(10.0f);
                        char c = ' ';
                        float fC = wl1.C(fD0, 8.0f, Float.intBitsToFloat((int) (n92Var.b() >> 32)), 9.0f);
                        float f = fC < 2.0f ? 2.0f : fC;
                        float f2 = f / 2.0f;
                        long jFloatToRawIntBits = (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L);
                        ej4 ej4VarG = n69.G(new g76[]{new g76(Float.valueOf(0.0f), new p81(j2)), new g76(Float.valueOf(1.0f), new p81(j))}, 0.0f, Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)), 8);
                        int i5 = 0;
                        while (i5 < 9) {
                            float f3 = (f + fD0) * i5;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) * gb6.a[i5];
                            int i6 = i5;
                            float f4 = fD0;
                            char c2 = c;
                            n92.M(n92Var, jC, (Float.floatToRawIntBits(f3) << c) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) - fIntBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(f) << c) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), jFloatToRawIntBits, null, 0.0f, 240);
                            float fFloatValue2 = ((Number) ((pj8) arrayList3.get(i6)).getValue()).floatValue();
                            boolean z3 = z;
                            if (z3) {
                                float fH = c39Var.a.h();
                                fFloatValue = (((((float) Math.cos((fH * 1.3f) + r3)) * 0.25f) + 0.75f) * Math.abs((float) Math.sin((0.9f * r3) + yf9.a(r3, 0.37f, 2.1f, fH))) * 0.78f) + 0.22f;
                            } else {
                                fFloatValue = ((0.84f * fFloatValue2) + 0.16f) * ((Number) umVar.e()).floatValue();
                            }
                            float f5 = fIntBitsToFloat * fFloatValue;
                            if (f5 < f) {
                                f5 = f;
                            }
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) - f5;
                            if (z3 || fFloatValue2 > 0.01f) {
                                long jFloatToRawIntBits2 = (Float.floatToRawIntBits(f3) << c2) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
                                long jFloatToRawIntBits3 = (Float.floatToRawIntBits(f) << c2) | (Float.floatToRawIntBits(f5) & 4294967295L);
                                long j4 = jFloatToRawIntBits;
                                float f6 = z3 ? 1.0f : (fFloatValue2 * 0.65f) + 0.35f;
                                ej4Var = ej4VarG;
                                n92.b0(n92Var, ej4Var, jFloatToRawIntBits2, jFloatToRawIntBits3, j4, f6, null, 224);
                                jFloatToRawIntBits = j4;
                            } else {
                                n92.M(n92Var, jC2, (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(f3) << c2), (Float.floatToRawIntBits(f5) & 4294967295L) | (Float.floatToRawIntBits(f) << c2), jFloatToRawIntBits, null, 0.0f, 240);
                                ej4Var = ej4VarG;
                            }
                            c = c2;
                            ej4VarG = ej4Var;
                            i5 = i6 + 1;
                            fD0 = f4;
                        }
                        return dj9.a;
                    }
                };
                b33Var.k0(h13Var);
                objP3 = h13Var;
            } else {
                ll5Var = ll5VarH;
                b33Var = b33Var;
            }
            l80.a(ll5Var, (h13) objP3, b33Var, 6);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(z, c39Var, j, j2, i) { // from class: fb6
                public final /* synthetic */ boolean Y;
                public final /* synthetic */ c39 Z;
                public final /* synthetic */ long h0;
                public final /* synthetic */ long i0;

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(385);
                    gb6.c(this.X, this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x03fc  */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v93 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(ib6 ib6Var, g39 g39Var, c39 c39Var, h13 h13Var, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i) {
        g76 g76Var;
        g76 g76Var2;
        za6 za6VarR;
        d39 d39Var;
        b33 b33Var;
        vm vmVarA;
        vm vmVarA2;
        boolean zG;
        Object objP;
        vm vmVar;
        vm vmVar2;
        il5 il5Var;
        pe0 pe0Var;
        ne1 ne1Var;
        ne1 ne1Var2;
        ?? r5;
        k76 k76Var;
        float f;
        ne1 ne1Var3;
        ne1 ne1Var4;
        b33 b33Var2;
        d39 d39Var2;
        bb6 bb6Var;
        bb6 bb6Var2;
        String strI;
        Object objP2;
        String strI2;
        d39 d39Var3;
        String strJ;
        String strJ2;
        bb6 bb6Var3 = bb6.X;
        bb6 bb6Var4 = bb6.i0;
        zh0 zh0Var = kf1.a;
        ib6Var.getClass();
        g39Var.getClass();
        c39Var.getClass();
        h13Var.getClass();
        f13Var.getClass();
        f13Var2.getClass();
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(1151482304);
        int i2 = i | (b33Var3.g(ib6Var) ? 4 : 2) | (b33Var3.g(g39Var) ? 32 : 16);
        if (b33Var3.S(i2 & 1, (74899 & i2) != 74898)) {
            k76 k76Var2 = (k76) b33Var3.k(i89.a);
            d39 d39Var4 = g39Var instanceof d39 ? (d39) g39Var : null;
            boolean z = g39Var instanceof f39;
            bb6 bb6Var5 = d39Var4 != null ? d39Var4.b : ib6Var.b;
            if (d39Var4 == null && ib6Var.a == bb6Var4) {
                bb6Var5 = bb6Var4;
            }
            int iOrdinal = bb6Var5.ordinal();
            if (iOrdinal == 0) {
                g76Var = new g76(new p81(-41990409194307584L), new p81(-50526961637785600L));
                g76Var2 = g76Var;
                long j = ((p81) g76Var2.X).a;
                long j2 = ((p81) g76Var2.Y).a;
                if (d39Var4 == null) {
                    bb6 bb6Var6 = d39Var4.b;
                    e86 e86Var = hb6.a;
                    za6VarR = js5.r(bb6Var6, hb6.b, false);
                } else {
                    za6VarR = ib6Var.c;
                }
                za6 za6Var = za6VarR;
                fk7 fk7VarB = hk7.b(26.0f);
                d39Var = d39Var4;
                b33Var = b33Var3;
                vmVarA = w58.a(j, rw.h0(500, 0, null, 6), "c1", b33Var, 432, 8);
                vmVarA2 = w58.a(j2, rw.h0(500, 0, null, 6), "c2", b33Var, 432, 8);
                il5 il5Var2 = il5.b;
                ll5 ll5VarH = bi1.h(rr5.B(l68.f(il5Var2, 1.0f), fk7VarB), k76Var2.b, oz.z);
                zG = b33Var.g(vmVarA2) | b33Var.g(k76Var2) | b33Var.g(vmVarA);
                objP = b33Var.P();
                if (!zG || objP == zh0Var) {
                    objP = new ox3(k76Var2, vmVarA2, vmVarA, (byte) 16);
                    b33Var.k0(objP);
                }
                ll5 ll5VarK = y06.K(ll5VarH, (h13) objP);
                b85 b85VarC = de0.c(t.j0, false);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarK);
                ff1.l.getClass();
                do3 do3Var = p74.W0;
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.n0();
                } else {
                    b33Var.l(do3Var);
                }
                ne1 ne1Var5 = t.O0;
                nl8.B(b33Var, ne1Var5, b85VarC);
                ne1 ne1Var6 = t.N0;
                nl8.B(b33Var, ne1Var6, sb6VarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                ne1 ne1Var7 = t.P0;
                nl8.B(b33Var, ne1Var7, numValueOf);
                nl8.y(b33Var);
                ne1 ne1Var8 = t.M0;
                nl8.B(b33Var, ne1Var8, ll5VarB);
                pe0 pe0Var2 = pe0.a;
                if (z) {
                    vmVar = vmVarA;
                    vmVar2 = vmVarA2;
                    il5Var = il5Var2;
                    pe0Var = pe0Var2;
                    ne1Var = ne1Var8;
                    ne1Var2 = ne1Var7;
                    r5 = 0;
                    k76Var = k76Var2;
                    f = 1.0f;
                    ne1Var3 = ne1Var5;
                    ne1Var4 = ne1Var6;
                    b33Var.b0(-1110947160);
                    b33Var2 = b33Var;
                } else {
                    b33Var.b0(-867122796);
                    k76Var = k76Var2;
                    vmVar = vmVarA;
                    vmVar2 = vmVarA2;
                    pe0Var = pe0Var2;
                    ne1Var2 = ne1Var7;
                    ne1Var = ne1Var8;
                    il5Var = il5Var2;
                    f = 1.0f;
                    ne1Var3 = ne1Var5;
                    ne1Var4 = ne1Var6;
                    f(c39Var, ((p81) vmVarA.getValue()).a, ((p81) vmVarA2.getValue()).a, pe0Var2.b(), b33Var, 6);
                    b33Var2 = b33Var;
                    r5 = 0;
                }
                b33Var2.q(r5);
                ll5 ll5VarI0 = rr5.i0(l68.f(il5Var, f), 20.0f, 18.0f, 20.0f, 16.0f);
                vs vsVar = rw.e;
                lb0 lb0Var = t.v0;
                ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var2, r5);
                il5 il5Var3 = il5Var;
                int iHashCode2 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM2 = b33Var2.m();
                ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarI0);
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.n0();
                } else {
                    b33Var2.l(do3Var);
                }
                nl8.B(b33Var2, ne1Var3, ka1VarA);
                nl8.B(b33Var2, ne1Var4, sb6VarM2);
                ne1 ne1Var9 = ne1Var2;
                fo0.t(iHashCode2, b33Var2, ne1Var9, b33Var2);
                ne1 ne1Var10 = ne1Var;
                nl8.B(b33Var2, ne1Var10, ll5VarB2);
                el7 el7VarA = cl7.a(rw.c, t.s0, b33Var2, 48);
                int iHashCode3 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM3 = b33Var2.m();
                ll5 ll5VarB3 = bi1.B(b33Var2, il5Var3);
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.n0();
                } else {
                    b33Var2.l(do3Var);
                }
                nl8.B(b33Var2, ne1Var3, el7VarA);
                nl8.B(b33Var2, ne1Var4, sb6VarM3);
                fo0.t(iHashCode3, b33Var2, ne1Var9, b33Var2);
                nl8.B(b33Var2, ne1Var10, ll5VarB3);
                if (1.0f <= 0.0d) {
                    eq3.a("invalid weight; must be greater than zero");
                }
                e84 e84Var = new e84(1.0f <= Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var2, 0);
                int iHashCode4 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM4 = b33Var2.m();
                ll5 ll5VarB4 = bi1.B(b33Var2, e84Var);
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.n0();
                } else {
                    b33Var2.l(do3Var);
                }
                nl8.B(b33Var2, ne1Var3, ka1VarA2);
                nl8.B(b33Var2, ne1Var4, sb6VarM4);
                fo0.t(iHashCode4, b33Var2, ne1Var9, b33Var2);
                nl8.B(b33Var2, ne1Var10, ll5VarB4);
                String upperCase = un9.i(!z ? R.string.perf_hero_testing : d39Var != null ? R.string.perf_hero_result : ib6Var.a == bb6Var3 ? R.string.perf_hero_auto : R.string.perf_hero_mode, b33Var2).toUpperCase(Locale.ROOT);
                upperCase.getClass();
                rb2 rb2Var = i89.b;
                b33 b33Var4 = b33Var2;
                ne1 ne1Var11 = ne1Var3;
                ne1 ne1Var12 = ne1Var4;
                k76 k76Var3 = k76Var;
                z69.b(upperCase, null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89.a(((dh9) b33Var2.k(rb2Var)).f, 0L, 0L, null, null, null, null, hk8.g(1.4d), null, 0, 0L, null, 0, 16777087), b33Var4, 0, 24576, 114682);
                b33 b33Var5 = b33Var4;
                d6.j(b33Var5, l68.h(il5Var3, 6.0f));
                if (d39Var == null) {
                    b33Var5.b0(-1213397323);
                    z69.b(un9.i(R.string.perf_test_fits, b33Var5), null, k76Var3.f, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var5.k(rb2Var)).e, b33Var5, 0, 24576, 114682);
                    b33Var5 = b33Var5;
                    b33Var5.q(false);
                } else {
                    b33Var5.b0(-1213280360);
                    b33Var5.q(false);
                }
                if (z) {
                    b33Var5.b0(-1978797511);
                    if (d39Var != null) {
                        d39Var2 = d39Var;
                        bb6Var2 = d39Var2.b;
                        bb6Var = bb6Var4;
                    } else {
                        d39Var2 = d39Var;
                        bb6Var = bb6Var4;
                        bb6Var2 = ib6Var.a == bb6Var ? bb6Var : ib6Var.b;
                    }
                    strI = i(bb6Var2, b33Var5);
                    b33Var5.q(false);
                } else {
                    b33Var5.b0(-1213192012);
                    b33Var5.q(false);
                    strI = "";
                    bb6Var = bb6Var4;
                    d39Var2 = d39Var;
                }
                objP2 = b33Var5.P();
                if (objP2 == zh0Var) {
                    objP2 = new r46((byte) 10);
                    b33Var5.k0(objP2);
                }
                bb6 bb6Var7 = bb6Var;
                b33 b33Var6 = b33Var5;
                y76.b(strI, null, (h13) objP2, null, "level", null, rw.Y(1778314432, new ck5(k76Var3, (byte) 1), b33Var5), b33Var6, 1597824, 42);
                if (!z) {
                    strI2 = um2.h(b33Var6, -1978771631, R.string.perf_test_hint, b33Var6, false);
                } else if (d39Var2 != null) {
                    b33Var6.b0(-1978768961);
                    vy2 vy2Var = d39Var2.a;
                    e86 e86Var2 = hb6.a;
                    r12 r12Var = hb6.b;
                    long j3 = (r12Var.d + 512) / 1024;
                    if (j3 < 1) {
                        j3 = 1;
                    }
                    strI2 = un9.j(R.string.perf_test_stats, new Object[]{Integer.valueOf(Math.round(vy2Var.e * 100.0f)), Long.valueOf(j3), Integer.valueOf(r12Var.c)}, b33Var6);
                    b33Var6.q(false);
                } else if (ib6Var.a == bb6Var3 && ((Boolean) hb6.c.getValue()).booleanValue()) {
                    strI2 = um2.h(b33Var6, -1978765609, R.string.perf_hero_power_save, b33Var6, false);
                } else if (ib6Var.a == bb6Var3) {
                    strI2 = um2.h(b33Var6, -1978762215, R.string.perf_hero_auto_caption, b33Var6, false);
                } else {
                    b33Var6.b0(-1978759530);
                    strI2 = un9.i(h(ib6Var.a), b33Var6);
                    b33Var6.q(false);
                }
                d6.j(b33Var6, l68.h(il5Var3, 2.0f));
                d39Var3 = d39Var2;
                z69.b(strI2, null, k76Var3.f, 0L, null, 0L, null, 0L, 2, false, 2, 0, b89.a(((dh9) b33Var6.k(rb2Var)).e, 0L, 0L, ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var6, 0, 24960, 110586);
                fo0.w(b33Var6, true, il5Var3, 12.0f, b33Var6);
                a(z, d39Var3, za6Var, c39Var, b33Var6, 3072);
                wl1.v(b33Var6, true, il5Var3, 18.0f, b33Var6);
                c(za6Var, z, c39Var, ((p81) vmVar.getValue()).a, ((p81) vmVar2.getValue()).a, b33Var6, 384);
                d6.j(b33Var6, l68.h(il5Var3, 8.0f));
                b(za6Var, b33Var6, 0);
                if (d39Var3 == null) {
                    fo0.C(14.0f, 954053988, b33Var6, b33Var6, il5Var3);
                    el7 el7VarA2 = cl7.a(new ys(8.0f, true, new qi0((byte) 6)), t.t0, b33Var6, 54);
                    int iHashCode5 = Long.hashCode(b33Var6.U);
                    sb6 sb6VarM5 = b33Var6.m();
                    ll5 ll5VarB5 = bi1.B(b33Var6, il5Var3);
                    b33Var6.e0();
                    if (b33Var6.T) {
                        b33Var6.l(do3Var);
                    } else {
                        b33Var6.n0();
                    }
                    nl8.B(b33Var6, ne1Var11, el7VarA2);
                    nl8.B(b33Var6, ne1Var12, sb6VarM5);
                    fo0.t(iHashCode5, b33Var6, ne1Var9, b33Var6);
                    nl8.B(b33Var6, ne1Var10, ll5VarB5);
                    boolean z2 = d39Var3.b == ib6Var.b && ib6Var.a != bb6Var7;
                    if (z2) {
                        strJ2 = um2.h(b33Var6, -370735250, R.string.perf_test_in_use, b33Var6, false);
                    } else {
                        b33Var6.b0(-370733725);
                        strJ2 = un9.j(R.string.perf_test_apply, new Object[]{i(d39Var3.b, b33Var6)}, b33Var6);
                        b33Var6.q(false);
                    }
                    String str = strJ2;
                    boolean z3 = !z2;
                    boolean zI = b33Var6.i(d39Var3);
                    Object objP3 = b33Var6.P();
                    if (zI || objP3 == zh0Var) {
                        objP3 = new ra4(h13Var, d39Var3, (byte) 29);
                        b33Var6.k0(objP3);
                    }
                    n62.h(str, null, null, z3, 44.0f, (f13) objP3, b33Var6, 24576, 6);
                    gf8.m(un9.i(R.string.perf_test_again, b33Var6), f13Var, null, 0L, b33Var6, 48, 12);
                    if (1.0f <= 0.0d) {
                        eq3.a("invalid weight; must be greater than zero");
                    }
                    d6.j(b33Var6, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                    gf8.m(un9.i(R.string.perf_test_close, b33Var6), f13Var2, null, k76Var3.f, b33Var6, 48, 4);
                    b33Var3 = b33Var6;
                    b33Var3.q(true);
                    b33Var3.q(false);
                } else {
                    fo0.C(10.0f, 954926917, b33Var6, b33Var6, il5Var3);
                    if (z) {
                        strJ = um2.h(b33Var6, -1077571568, R.string.perf_test_measuring, b33Var6, false);
                    } else {
                        b33Var6.b0(-1077569938);
                        strJ = un9.j(R.string.perf_on_count, new Object[]{Integer.valueOf(za6Var.b()), 9}, b33Var6);
                        b33Var6.q(false);
                    }
                    z69.b(strJ, null, k76Var3.g, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var6.k(rb2Var)).j, b33Var6, 0, 24576, 114682);
                    b33Var3 = b33Var6;
                    b33Var3.q(false);
                }
                b33Var3.q(true);
                if (z) {
                    b33Var3.b0(-1106621048);
                } else {
                    b33Var3.b0(-866983709);
                    b33 b33Var7 = b33Var3;
                    e(c39Var, ((p81) vmVar.getValue()).a, ((p81) vmVar2.getValue()).a, pe0Var.a(il5Var3, t.q0), b33Var7, 6);
                    b33Var3 = b33Var7;
                }
                b33Var3.q(false);
                b33Var3.q(true);
            } else {
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        if (iOrdinal == 3) {
                            g76Var = new g76(new p81(-82158429405184L), new p81(-196271415492608L));
                        } else {
                            if (iOrdinal != 4) {
                                k91.d();
                                return;
                            }
                            g76Var2 = new g76(new p81(-20392646455328768L), new p81(-41990409194307584L));
                        }
                    }
                    g76Var2 = g76Var;
                } else {
                    g76Var2 = new g76(new p81(-45348665597886464L), new p81(-41990409194307584L));
                }
                long j4 = ((p81) g76Var2.X).a;
                long j22 = ((p81) g76Var2.Y).a;
                if (d39Var4 == null) {
                }
                za6 za6Var2 = za6VarR;
                fk7 fk7VarB2 = hk7.b(26.0f);
                d39Var = d39Var4;
                b33Var = b33Var3;
                vmVarA = w58.a(j4, rw.h0(500, 0, null, 6), "c1", b33Var, 432, 8);
                vmVarA2 = w58.a(j22, rw.h0(500, 0, null, 6), "c2", b33Var, 432, 8);
                il5 il5Var22 = il5.b;
                ll5 ll5VarH2 = bi1.h(rr5.B(l68.f(il5Var22, 1.0f), fk7VarB2), k76Var2.b, oz.z);
                zG = b33Var.g(vmVarA2) | b33Var.g(k76Var2) | b33Var.g(vmVarA);
                objP = b33Var.P();
                if (!zG) {
                    objP = new ox3(k76Var2, vmVarA2, vmVarA, (byte) 16);
                    b33Var.k0(objP);
                    ll5 ll5VarK2 = y06.K(ll5VarH2, (h13) objP);
                    b85 b85VarC2 = de0.c(t.j0, false);
                    int iHashCode6 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM6 = b33Var.m();
                    ll5 ll5VarB6 = bi1.B(b33Var, ll5VarK2);
                    ff1.l.getClass();
                    do3 do3Var2 = p74.W0;
                    b33Var.e0();
                    if (b33Var.T) {
                    }
                    ne1 ne1Var52 = t.O0;
                    nl8.B(b33Var, ne1Var52, b85VarC2);
                    ne1 ne1Var62 = t.N0;
                    nl8.B(b33Var, ne1Var62, sb6VarM6);
                    Integer numValueOf2 = Integer.valueOf(iHashCode6);
                    ne1 ne1Var72 = t.P0;
                    nl8.B(b33Var, ne1Var72, numValueOf2);
                    nl8.y(b33Var);
                    ne1 ne1Var82 = t.M0;
                    nl8.B(b33Var, ne1Var82, ll5VarB6);
                    pe0 pe0Var22 = pe0.a;
                    if (z) {
                    }
                    b33Var2.q(r5);
                    ll5 ll5VarI02 = rr5.i0(l68.f(il5Var, f), 20.0f, 18.0f, 20.0f, 16.0f);
                    vs vsVar2 = rw.e;
                    lb0 lb0Var2 = t.v0;
                    ka1 ka1VarA3 = ia1.a(vsVar2, lb0Var2, b33Var2, r5);
                    il5 il5Var32 = il5Var;
                    int iHashCode22 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM22 = b33Var2.m();
                    ll5 ll5VarB22 = bi1.B(b33Var2, ll5VarI02);
                    b33Var2.e0();
                    if (b33Var2.T) {
                    }
                    nl8.B(b33Var2, ne1Var3, ka1VarA3);
                    nl8.B(b33Var2, ne1Var4, sb6VarM22);
                    ne1 ne1Var92 = ne1Var2;
                    fo0.t(iHashCode22, b33Var2, ne1Var92, b33Var2);
                    ne1 ne1Var102 = ne1Var;
                    nl8.B(b33Var2, ne1Var102, ll5VarB22);
                    el7 el7VarA3 = cl7.a(rw.c, t.s0, b33Var2, 48);
                    int iHashCode32 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM32 = b33Var2.m();
                    ll5 ll5VarB32 = bi1.B(b33Var2, il5Var32);
                    b33Var2.e0();
                    if (b33Var2.T) {
                    }
                    nl8.B(b33Var2, ne1Var3, el7VarA3);
                    nl8.B(b33Var2, ne1Var4, sb6VarM32);
                    fo0.t(iHashCode32, b33Var2, ne1Var92, b33Var2);
                    nl8.B(b33Var2, ne1Var102, ll5VarB32);
                    if (1.0f <= 0.0d) {
                    }
                    e84 e84Var2 = new e84(1.0f <= Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    ka1 ka1VarA22 = ia1.a(vsVar2, lb0Var2, b33Var2, 0);
                    int iHashCode42 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM42 = b33Var2.m();
                    ll5 ll5VarB42 = bi1.B(b33Var2, e84Var2);
                    b33Var2.e0();
                    if (b33Var2.T) {
                    }
                    nl8.B(b33Var2, ne1Var3, ka1VarA22);
                    nl8.B(b33Var2, ne1Var4, sb6VarM42);
                    fo0.t(iHashCode42, b33Var2, ne1Var92, b33Var2);
                    nl8.B(b33Var2, ne1Var102, ll5VarB42);
                    String upperCase2 = un9.i(!z ? R.string.perf_hero_testing : d39Var != null ? R.string.perf_hero_result : ib6Var.a == bb6Var3 ? R.string.perf_hero_auto : R.string.perf_hero_mode, b33Var2).toUpperCase(Locale.ROOT);
                    upperCase2.getClass();
                    rb2 rb2Var2 = i89.b;
                    b33 b33Var42 = b33Var2;
                    ne1 ne1Var112 = ne1Var3;
                    ne1 ne1Var122 = ne1Var4;
                    k76 k76Var32 = k76Var;
                    z69.b(upperCase2, null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89.a(((dh9) b33Var2.k(rb2Var2)).f, 0L, 0L, null, null, null, null, hk8.g(1.4d), null, 0, 0L, null, 0, 16777087), b33Var42, 0, 24576, 114682);
                    b33 b33Var52 = b33Var42;
                    d6.j(b33Var52, l68.h(il5Var32, 6.0f));
                    if (d39Var == null) {
                    }
                    if (z) {
                    }
                    objP2 = b33Var52.P();
                    if (objP2 == zh0Var) {
                    }
                    bb6 bb6Var72 = bb6Var;
                    b33 b33Var62 = b33Var52;
                    y76.b(strI, null, (h13) objP2, null, "level", null, rw.Y(1778314432, new ck5(k76Var32, (byte) 1), b33Var52), b33Var62, 1597824, 42);
                    if (!z) {
                    }
                    d6.j(b33Var62, l68.h(il5Var32, 2.0f));
                    d39Var3 = d39Var2;
                    z69.b(strI2, null, k76Var32.f, 0L, null, 0L, null, 0L, 2, false, 2, 0, b89.a(((dh9) b33Var62.k(rb2Var2)).e, 0L, 0L, ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var62, 0, 24960, 110586);
                    fo0.w(b33Var62, true, il5Var32, 12.0f, b33Var62);
                    a(z, d39Var3, za6Var2, c39Var, b33Var62, 3072);
                    wl1.v(b33Var62, true, il5Var32, 18.0f, b33Var62);
                    c(za6Var2, z, c39Var, ((p81) vmVar.getValue()).a, ((p81) vmVar2.getValue()).a, b33Var62, 384);
                    d6.j(b33Var62, l68.h(il5Var32, 8.0f));
                    b(za6Var2, b33Var62, 0);
                    if (d39Var3 == null) {
                    }
                    b33Var3.q(true);
                    if (z) {
                    }
                    b33Var3.q(false);
                    b33Var3.q(true);
                }
            }
        } else {
            b33Var3.V();
        }
        zb7 zb7VarU = b33Var3.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kx3(ib6Var, g39Var, c39Var, h13Var, f13Var, f13Var2, i, (byte) 7);
        }
    }

    public static final void e(c39 c39Var, long j, long j2, ll5 ll5Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1040629697);
        if ((i & 6) == 0) {
            i2 = (b33Var.g(c39Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.f(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.f(j2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.g(ll5Var) ? 2048 : 1024;
        }
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            ll5 ll5VarH = l68.h(l68.f(ll5Var, 1.0f), 3.0f);
            boolean z = ((i2 & 112) == 32) | ((i2 & 896) == 256) | ((i2 & 14) == 4);
            Object objP = b33Var.P();
            if (z || objP == kf1.a) {
                db6 db6Var = new db6(j, j2, c39Var);
                b33Var.k0(db6Var);
                objP = db6Var;
            }
            l80.a(ll5VarH, (h13) objP, b33Var, 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new cb6(c39Var, j, j2, ll5Var, i, (byte) 1);
        }
    }

    public static final void f(c39 c39Var, long j, long j2, ll5 ll5Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1633051770);
        if ((i & 6) == 0) {
            i2 = (b33Var.g(c39Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.f(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.f(j2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.g(ll5Var) ? 2048 : 1024;
        }
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new r46((byte) 11);
                b33Var.k0(objP);
            }
            ll5 ll5VarC = yd5.C(ll5Var, (h13) objP);
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32) | ((i2 & 896) == 256);
            Object objP2 = b33Var.P();
            if (z || objP2 == zh0Var) {
                db6 db6Var = new db6(c39Var, j, j2);
                b33Var.k0(db6Var);
                objP2 = db6Var;
            }
            l80.a(ll5VarC, (h13) objP2, b33Var, 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new cb6(c39Var, j, j2, ll5Var, i, (byte) 0);
        }
    }

    public static final List g() {
        return r55.Z(l80.K(null, "droplet"), l80.K(null, "layers"), l80.Q(), l80.K(null, "gradient"), l80.K(null, "graphic_eq"), l80.K(null, "speed"), l80.K(null, "image"), l80.K(null, "bolt"), l80.K(null, "video"));
    }

    public static final int h(bb6 bb6Var) {
        int iOrdinal = bb6Var.ordinal();
        if (iOrdinal == 0) {
            return R.string.perf_desc_auto;
        }
        if (iOrdinal == 1) {
            return R.string.perf_desc_saver;
        }
        if (iOrdinal == 2) {
            return R.string.perf_desc_balanced;
        }
        if (iOrdinal == 3) {
            return R.string.perf_desc_max;
        }
        if (iOrdinal == 4) {
            return R.string.perf_desc_custom;
        }
        k91.d();
        return 0;
    }

    public static final String i(bb6 bb6Var, lf1 lf1Var) {
        int i;
        bb6Var.getClass();
        int iOrdinal = bb6Var.ordinal();
        if (iOrdinal == 0) {
            i = R.string.perf_level_auto;
        } else if (iOrdinal == 1) {
            i = R.string.perf_level_saver;
        } else if (iOrdinal == 2) {
            i = R.string.perf_level_balanced;
        } else if (iOrdinal == 3) {
            i = R.string.perf_level_max;
        } else {
            if (iOrdinal != 4) {
                k91.d();
                return null;
            }
            i = R.string.perf_level_custom;
        }
        return un9.i(i, lf1Var);
    }
}
