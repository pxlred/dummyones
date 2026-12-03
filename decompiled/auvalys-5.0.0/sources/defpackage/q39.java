package defpackage;

import android.os.Trace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q39 extends kl5 implements h74, m92, ow7 {
    public List A0;
    public h13 B0;
    public yu7 C0;
    public c30 D0;
    public h13 E0;
    public Map F0;
    public ro5 G0;
    public o39 H0;
    public p39 I0;
    public cp s0;
    public b89 t0;
    public zv2 u0;
    public h13 v0;
    public int w0;
    public boolean x0;
    public int y0;
    public int z0;

    public q39(cp cpVar, b89 b89Var, zv2 zv2Var, h13 h13Var, int i, boolean z, int i2, int i3, List list, h13 h13Var2, yu7 yu7Var, c30 c30Var, h13 h13Var3) {
        this.s0 = cpVar;
        this.t0 = b89Var;
        this.u0 = zv2Var;
        this.v0 = h13Var;
        this.w0 = i;
        this.x0 = z;
        this.y0 = i2;
        this.z0 = i3;
        this.A0 = list;
        this.B0 = h13Var2;
        this.C0 = yu7Var;
        this.D0 = c30Var;
        this.E0 = h13Var3;
    }

    @Override // defpackage.h74
    public final int G0(iz4 iz4Var, x75 x75Var, int i) {
        return t1(iz4Var).a(i, iz4Var.getLayoutDirection());
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00e2  */
    @Override // defpackage.m92
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K0(r74 r74Var) throws Throwable {
        long j;
        List list;
        nu7 nu7Var;
        eq eqVar;
        long j2;
        c79 c79Var;
        lt0 lt0Var = r74Var.X;
        if (this.r0) {
            yu7 yu7Var = this.C0;
            if (yu7Var == null || (nu7Var = (nu7) yu7Var.b.a().e(yu7Var.a)) == null) {
                j = 4294967295L;
            } else {
                fu7 fu7Var = nu7Var.b;
                fu7 fu7Var2 = nu7Var.a;
                boolean z = nu7Var.c;
                int i = !z ? fu7Var2.b : fu7Var.b;
                int i2 = !z ? fu7Var.b : fu7Var2.b;
                if (i != i2) {
                    zo5 zo5Var = yu7Var.e;
                    int iB = (zo5Var == null || (c79Var = (c79) zo5Var.c.a()) == null) ? 0 : zo5Var.b(c79Var);
                    if (i > iB) {
                        i = iB;
                    }
                    if (i2 > iB) {
                        i2 = iB;
                    }
                    c79 c79Var2 = (c79) yu7Var.d.Z;
                    sj sjVarK = c79Var2 != null ? c79Var2.k(i, i2) : null;
                    if (sjVarK != null) {
                        c79 c79Var3 = (c79) yu7Var.d.Z;
                        if (c79Var3 == null || c79Var3.a.f == 3 || !c79Var3.e()) {
                            j = 4294967295L;
                            n92.d1(r74Var, sjVarK, yu7Var.c, 0.0f, null, 60);
                        } else {
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (lt0Var.b() >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lt0Var.b() & 4294967295L));
                            eq eqVar2 = lt0Var.Y;
                            long jF = eqVar2.F();
                            eqVar2.z().i();
                            try {
                                ((n85) eqVar2.Y).x(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2, 1);
                                eqVar = eqVar2;
                                try {
                                    j = 4294967295L;
                                    j2 = jF;
                                    try {
                                        n92.d1(r74Var, sjVarK, yu7Var.c, 0.0f, null, 60);
                                        wl1.t(eqVar, j2);
                                    } catch (Throwable th) {
                                        th = th;
                                        wl1.t(eqVar, j2);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    j2 = jF;
                                    wl1.t(eqVar, j2);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                eqVar = eqVar2;
                            }
                        }
                    }
                }
            }
            it0 it0VarZ = lt0Var.Y.z();
            ro5 ro5VarT1 = t1(r74Var);
            c79 c79Var4 = ro5VarT1.o;
            if (c79Var4 == null) {
                df5.t("Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: ", ro5VarT1);
                return;
            }
            oo5 oo5Var = c79Var4.b;
            boolean z2 = c79Var4.e() && this.w0 != 3;
            if (z2) {
                long j3 = c79Var4.c;
                qc7 qc7VarK = n62.k(0L, (Float.floatToRawIntBits((int) (j3 >> 32)) << 32) | (Float.floatToRawIntBits((int) (j3 & j)) & j));
                it0VarZ.i();
                it0.r(it0VarZ, qc7VarK);
            }
            try {
                ke8 ke8Var = this.t0.a;
                l49 l49Var = ke8Var.m;
                if (l49Var == null) {
                    l49Var = l49.b;
                }
                l49 l49Var2 = l49Var;
                g08 g08Var = ke8Var.n;
                if (g08Var == null) {
                    g08Var = g08.d;
                }
                g08 g08Var2 = g08Var;
                o92 o92Var = ke8Var.p;
                if (o92Var == null) {
                    o92Var = lp2.a;
                }
                o92 o92Var2 = o92Var;
                nf0 nf0VarB = ke8Var.a.b();
                if (nf0VarB != null) {
                    k75.I(oo5Var, it0VarZ, nf0VarB, this.t0.a.a.u(), g08Var2, l49Var2, o92Var2);
                } else {
                    long jD = k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u);
                    if (jD == 16) {
                        jD = this.t0.b() != 16 ? this.t0.b() : -72057594037927936L;
                    }
                    oo5Var.i(it0VarZ, jD, g08Var2, l49Var2, o92Var2);
                }
                if (z2) {
                    it0VarZ.q();
                }
                p39 p39Var = this.I0;
                if (((p39Var == null || !p39Var.c) ? ur8.f(this.s0) : false) || !((list = this.A0) == null || list.isEmpty())) {
                    r74Var.d();
                }
            } catch (Throwable th4) {
                if (z2) {
                    it0VarZ.q();
                }
                throw th4;
            }
        }
    }

    @Override // defpackage.h74
    public final int O0(iz4 iz4Var, x75 x75Var, int i) {
        return hk8.b(t1(iz4Var).e(iz4Var.getLayoutDirection()).b());
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [o39] */
    @Override // defpackage.ow7
    public final void Z0(ww7 ww7Var) {
        o39 o39Var = this.H0;
        o39 o39Var2 = o39Var;
        if (o39Var == null) {
            final byte b = 0;
            ?? r0 = new h13(this) { // from class: o39
                public final /* synthetic */ q39 Y;

                {
                    this.Y = this;
                }

                @Override // defpackage.h13
                public final Object b(Object obj) {
                    boolean z;
                    byte b2 = b;
                    c79 c79Var = null;
                    q39 q39Var = this.Y;
                    switch (b2) {
                        case 0:
                            List list = (List) obj;
                            c79 c79Var2 = q39Var.s1().o;
                            if (c79Var2 != null) {
                                b79 b79Var = c79Var2.a;
                                c79 c79Var3 = new c79(new b79(b79Var.a, b89.e(q39Var.t0, k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u), 0L, null, 0L, 0, 0L, 16777214), b79Var.c, b79Var.d, b79Var.e, b79Var.f, b79Var.g, b79Var.h, b79Var.i, b79Var.j), c79Var2.b, c79Var2.c);
                                list.add(c79Var3);
                                c79Var = c79Var3;
                            }
                            return Boolean.valueOf(c79Var != null);
                        case 1:
                            cp cpVar = (cp) obj;
                            p39 p39Var = q39Var.I0;
                            ge2 ge2Var = ge2.X;
                            if (p39Var == null) {
                                p39 p39Var2 = new p39(q39Var.s0, cpVar);
                                ro5 ro5Var = new ro5(cpVar, q39Var.t0, q39Var.u0, q39Var.w0, q39Var.x0, q39Var.y0, q39Var.z0, ge2Var, q39Var.D0);
                                ro5Var.d(q39Var.s1().k);
                                p39Var2.d = ro5Var;
                                q39Var.I0 = p39Var2;
                            } else if (!tt3.o0(cpVar, p39Var.b)) {
                                p39Var.b = cpVar;
                                ro5 ro5Var2 = p39Var.d;
                                if (ro5Var2 != null) {
                                    b89 b89Var = q39Var.t0;
                                    zv2 zv2Var = q39Var.u0;
                                    int i = q39Var.w0;
                                    boolean z2 = q39Var.x0;
                                    int i2 = q39Var.y0;
                                    int i3 = q39Var.z0;
                                    c30 c30Var = q39Var.D0;
                                    ro5Var2.a = cpVar;
                                    ro5Var2.f(b89Var);
                                    ro5Var2.b = zv2Var;
                                    ro5Var2.c = i;
                                    ro5Var2.d = z2;
                                    ro5Var2.e = i2;
                                    ro5Var2.f = i3;
                                    ro5Var2.g = ge2Var;
                                    ro5Var2.h = c30Var;
                                    ro5Var2.s = (ro5Var2.s << 2) | 2;
                                    ro5Var2.m = null;
                                    ro5Var2.o = null;
                                    ro5Var2.q = -1;
                                    ro5Var2.p = -1;
                                    ro5Var2.t = false;
                                    ro5Var2.r = null;
                                }
                            }
                            y32.L(q39Var);
                            d6.O(q39Var);
                            y12.i0(q39Var);
                            return Boolean.TRUE;
                        default:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            p39 p39Var3 = q39Var.I0;
                            if (p39Var3 == null) {
                                z = false;
                            } else {
                                h13 h13Var = q39Var.E0;
                                if (h13Var != null) {
                                    h13Var.b(p39Var3);
                                }
                                p39 p39Var4 = q39Var.I0;
                                if (p39Var4 != null) {
                                    p39Var4.c = zBooleanValue;
                                }
                                y32.L(q39Var);
                                d6.O(q39Var);
                                y12.i0(q39Var);
                                z = true;
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            this.H0 = r0;
            o39Var2 = r0;
        }
        cp cpVar = this.s0;
        v44[] v44VarArr = uw7.a;
        ww7Var.a(tw7.D, r55.Y(cpVar));
        p39 p39Var = this.I0;
        if (p39Var != null) {
            cp cpVar2 = p39Var.b;
            vw7 vw7Var = tw7.E;
            v44[] v44VarArr2 = uw7.a;
            v44 v44Var = v44VarArr2[17];
            vw7Var.getClass();
            ww7Var.a(vw7Var, cpVar2);
            boolean z = p39Var.c;
            vw7 vw7Var2 = tw7.F;
            v44 v44Var2 = v44VarArr2[18];
            Boolean boolValueOf = Boolean.valueOf(z);
            vw7Var2.getClass();
            ww7Var.a(vw7Var2, boolValueOf);
        }
        final byte b2 = 1;
        ww7Var.a(kw7.l, new u3(null, new h13(this) { // from class: o39
            public final /* synthetic */ q39 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.h13
            public final Object b(Object obj) {
                boolean z2;
                byte b22 = b2;
                c79 c79Var = null;
                q39 q39Var = this.Y;
                switch (b22) {
                    case 0:
                        List list = (List) obj;
                        c79 c79Var2 = q39Var.s1().o;
                        if (c79Var2 != null) {
                            b79 b79Var = c79Var2.a;
                            c79 c79Var3 = new c79(new b79(b79Var.a, b89.e(q39Var.t0, k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u), 0L, null, 0L, 0, 0L, 16777214), b79Var.c, b79Var.d, b79Var.e, b79Var.f, b79Var.g, b79Var.h, b79Var.i, b79Var.j), c79Var2.b, c79Var2.c);
                            list.add(c79Var3);
                            c79Var = c79Var3;
                        }
                        return Boolean.valueOf(c79Var != null);
                    case 1:
                        cp cpVar3 = (cp) obj;
                        p39 p39Var2 = q39Var.I0;
                        ge2 ge2Var = ge2.X;
                        if (p39Var2 == null) {
                            p39 p39Var22 = new p39(q39Var.s0, cpVar3);
                            ro5 ro5Var = new ro5(cpVar3, q39Var.t0, q39Var.u0, q39Var.w0, q39Var.x0, q39Var.y0, q39Var.z0, ge2Var, q39Var.D0);
                            ro5Var.d(q39Var.s1().k);
                            p39Var22.d = ro5Var;
                            q39Var.I0 = p39Var22;
                        } else if (!tt3.o0(cpVar3, p39Var2.b)) {
                            p39Var2.b = cpVar3;
                            ro5 ro5Var2 = p39Var2.d;
                            if (ro5Var2 != null) {
                                b89 b89Var = q39Var.t0;
                                zv2 zv2Var = q39Var.u0;
                                int i = q39Var.w0;
                                boolean z22 = q39Var.x0;
                                int i2 = q39Var.y0;
                                int i3 = q39Var.z0;
                                c30 c30Var = q39Var.D0;
                                ro5Var2.a = cpVar3;
                                ro5Var2.f(b89Var);
                                ro5Var2.b = zv2Var;
                                ro5Var2.c = i;
                                ro5Var2.d = z22;
                                ro5Var2.e = i2;
                                ro5Var2.f = i3;
                                ro5Var2.g = ge2Var;
                                ro5Var2.h = c30Var;
                                ro5Var2.s = (ro5Var2.s << 2) | 2;
                                ro5Var2.m = null;
                                ro5Var2.o = null;
                                ro5Var2.q = -1;
                                ro5Var2.p = -1;
                                ro5Var2.t = false;
                                ro5Var2.r = null;
                            }
                        }
                        y32.L(q39Var);
                        d6.O(q39Var);
                        y12.i0(q39Var);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        p39 p39Var3 = q39Var.I0;
                        if (p39Var3 == null) {
                            z2 = false;
                        } else {
                            h13 h13Var = q39Var.E0;
                            if (h13Var != null) {
                                h13Var.b(p39Var3);
                            }
                            p39 p39Var4 = q39Var.I0;
                            if (p39Var4 != null) {
                                p39Var4.c = zBooleanValue;
                            }
                            y32.L(q39Var);
                            d6.O(q39Var);
                            y12.i0(q39Var);
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        final byte b3 = 2;
        ww7Var.a(kw7.m, new u3(null, new h13(this) { // from class: o39
            public final /* synthetic */ q39 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.h13
            public final Object b(Object obj) {
                boolean z2;
                byte b22 = b3;
                c79 c79Var = null;
                q39 q39Var = this.Y;
                switch (b22) {
                    case 0:
                        List list = (List) obj;
                        c79 c79Var2 = q39Var.s1().o;
                        if (c79Var2 != null) {
                            b79 b79Var = c79Var2.a;
                            c79 c79Var3 = new c79(new b79(b79Var.a, b89.e(q39Var.t0, k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u), 0L, null, 0L, 0, 0L, 16777214), b79Var.c, b79Var.d, b79Var.e, b79Var.f, b79Var.g, b79Var.h, b79Var.i, b79Var.j), c79Var2.b, c79Var2.c);
                            list.add(c79Var3);
                            c79Var = c79Var3;
                        }
                        return Boolean.valueOf(c79Var != null);
                    case 1:
                        cp cpVar3 = (cp) obj;
                        p39 p39Var2 = q39Var.I0;
                        ge2 ge2Var = ge2.X;
                        if (p39Var2 == null) {
                            p39 p39Var22 = new p39(q39Var.s0, cpVar3);
                            ro5 ro5Var = new ro5(cpVar3, q39Var.t0, q39Var.u0, q39Var.w0, q39Var.x0, q39Var.y0, q39Var.z0, ge2Var, q39Var.D0);
                            ro5Var.d(q39Var.s1().k);
                            p39Var22.d = ro5Var;
                            q39Var.I0 = p39Var22;
                        } else if (!tt3.o0(cpVar3, p39Var2.b)) {
                            p39Var2.b = cpVar3;
                            ro5 ro5Var2 = p39Var2.d;
                            if (ro5Var2 != null) {
                                b89 b89Var = q39Var.t0;
                                zv2 zv2Var = q39Var.u0;
                                int i = q39Var.w0;
                                boolean z22 = q39Var.x0;
                                int i2 = q39Var.y0;
                                int i3 = q39Var.z0;
                                c30 c30Var = q39Var.D0;
                                ro5Var2.a = cpVar3;
                                ro5Var2.f(b89Var);
                                ro5Var2.b = zv2Var;
                                ro5Var2.c = i;
                                ro5Var2.d = z22;
                                ro5Var2.e = i2;
                                ro5Var2.f = i3;
                                ro5Var2.g = ge2Var;
                                ro5Var2.h = c30Var;
                                ro5Var2.s = (ro5Var2.s << 2) | 2;
                                ro5Var2.m = null;
                                ro5Var2.o = null;
                                ro5Var2.q = -1;
                                ro5Var2.p = -1;
                                ro5Var2.t = false;
                                ro5Var2.r = null;
                            }
                        }
                        y32.L(q39Var);
                        d6.O(q39Var);
                        y12.i0(q39Var);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        p39 p39Var3 = q39Var.I0;
                        if (p39Var3 == null) {
                            z2 = false;
                        } else {
                            h13 h13Var = q39Var.E0;
                            if (h13Var != null) {
                                h13Var.b(p39Var3);
                            }
                            p39 p39Var4 = q39Var.I0;
                            if (p39Var4 != null) {
                                p39Var4.c = zBooleanValue;
                            }
                            y32.L(q39Var);
                            d6.O(q39Var);
                            y12.i0(q39Var);
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        ww7Var.a(kw7.n, new u3(null, new qg8(this, (byte) 6)));
        uw7.a(ww7Var, o39Var2);
    }

    @Override // defpackage.kl5
    public final boolean g1() {
        return false;
    }

    @Override // defpackage.h74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        Trace.beginSection("TextAnnotatedStringNode:measure");
        try {
            ro5 ro5VarT1 = t1(e85Var);
            boolean zC = ro5VarT1.c(j, e85Var.getLayoutDirection());
            c79 c79Var = ro5VarT1.o;
            if (c79Var == null) {
                throw new IllegalStateException("Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: " + ro5VarT1);
            }
            long j2 = c79Var.c;
            c79Var.b.a.a();
            if (zC) {
                eh9.x0(this, 2).I1();
                h13 h13Var = this.v0;
                if (h13Var != null) {
                    h13Var.b(c79Var);
                }
                yu7 yu7Var = this.C0;
                if (yu7Var != null) {
                    yu7Var.c(c79Var);
                }
                Map linkedHashMap = this.F0;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap(2);
                }
                linkedHashMap.put(ud.a, Integer.valueOf(Math.round(c79Var.d)));
                linkedHashMap.put(ud.b, Integer.valueOf(Math.round(c79Var.e)));
                this.F0 = linkedHashMap;
            }
            h13 h13Var2 = this.B0;
            if (h13Var2 != null) {
                h13Var2.b(c79Var.f);
            }
            int i = (int) (j2 >> 32);
            int i2 = (int) (j2 & 4294967295L);
            ud6 ud6VarS = x75Var.S(s55.z(i, i, i2, i2));
            Map map = this.F0;
            map.getClass();
            return e85Var.c0(i, i2, map, new z0(ud6VarS, (byte) 23));
        } finally {
            Trace.endSection();
        }
    }

    public final void r1(boolean z, boolean z2, boolean z3, boolean z4) {
        if (z2 || z3 || z4) {
            ro5 ro5VarS1 = s1();
            cp cpVar = this.s0;
            b89 b89Var = this.t0;
            zv2 zv2Var = this.u0;
            int i = this.w0;
            boolean z5 = this.x0;
            int i2 = this.y0;
            int i3 = this.z0;
            List list = this.A0;
            c30 c30Var = this.D0;
            ro5VarS1.a = cpVar;
            ro5VarS1.f(b89Var);
            ro5VarS1.b = zv2Var;
            ro5VarS1.c = i;
            ro5VarS1.d = z5;
            ro5VarS1.e = i2;
            ro5VarS1.f = i3;
            ro5VarS1.g = list;
            ro5VarS1.h = c30Var;
            ro5VarS1.s = (ro5VarS1.s << 2) | 2;
            ro5VarS1.m = null;
            ro5VarS1.o = null;
            ro5VarS1.q = -1;
            ro5VarS1.p = -1;
            ro5VarS1.t = false;
            ro5VarS1.r = null;
        }
        if (this.r0) {
            if (z2 || (z && this.H0 != null)) {
                y32.L(this);
            }
            if (z2 || z3 || z4) {
                d6.O(this);
                y12.i0(this);
            }
            if (z) {
                y12.i0(this);
            }
        }
    }

    public final ro5 s1() {
        ro5 ro5Var = this.G0;
        if (ro5Var == null) {
            ro5 ro5Var2 = new ro5(this.s0, this.t0, this.u0, this.w0, this.x0, this.y0, this.z0, this.A0, this.D0);
            this.G0 = ro5Var2;
            ro5Var = ro5Var2;
        }
        ro5Var.getClass();
        return ro5Var;
    }

    public final ro5 t1(r02 r02Var) {
        ro5 ro5Var;
        p39 p39Var = this.I0;
        if (p39Var != null && p39Var.c && (ro5Var = p39Var.d) != null) {
            ro5Var.d(r02Var);
            return ro5Var;
        }
        ro5 ro5VarS1 = s1();
        ro5VarS1.d(r02Var);
        return ro5VarS1;
    }

    @Override // defpackage.h74
    public final int u(iz4 iz4Var, x75 x75Var, int i) {
        return hk8.b(t1(iz4Var).e(iz4Var.getLayoutDirection()).c());
    }

    public final boolean u1(h13 h13Var, h13 h13Var2, yu7 yu7Var, h13 h13Var3) {
        boolean z;
        if (this.v0 != h13Var) {
            this.v0 = h13Var;
            z = true;
        } else {
            z = false;
        }
        if (this.B0 != h13Var2) {
            this.B0 = h13Var2;
            z = true;
        }
        if (!tt3.o0(this.C0, yu7Var)) {
            this.C0 = yu7Var;
            z = true;
        }
        if (this.E0 == h13Var3) {
            return z;
        }
        this.E0 = h13Var3;
        return true;
    }

    public final boolean v1(b89 b89Var, List list, int i, int i2, boolean z, zv2 zv2Var, int i3, c30 c30Var) {
        boolean z2 = !this.t0.c(b89Var);
        this.t0 = b89Var;
        if (!tt3.o0(this.A0, list)) {
            this.A0 = list;
            z2 = true;
        }
        if (this.z0 != i) {
            this.z0 = i;
            z2 = true;
        }
        if (this.y0 != i2) {
            this.y0 = i2;
            z2 = true;
        }
        if (this.x0 != z) {
            this.x0 = z;
            z2 = true;
        }
        if (!tt3.o0(this.u0, zv2Var)) {
            this.u0 = zv2Var;
            z2 = true;
        }
        if (this.w0 != i3) {
            this.w0 = i3;
            z2 = true;
        }
        if (tt3.o0(this.D0, c30Var)) {
            return z2;
        }
        this.D0 = c30Var;
        return true;
    }

    public final boolean w1(cp cpVar) {
        boolean zO0 = tt3.o0(this.s0.Y, cpVar.Y);
        boolean z = (zO0 && tt3.o0(this.s0.X, cpVar.X)) ? false : true;
        if (z) {
            this.s0 = cpVar;
        }
        if (!zO0) {
            this.I0 = null;
        }
        return z;
    }

    @Override // defpackage.h74
    public final int x0(iz4 iz4Var, x75 x75Var, int i) {
        return t1(iz4Var).a(i, iz4Var.getLayoutDirection());
    }
}
