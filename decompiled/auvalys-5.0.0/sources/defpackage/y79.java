package defpackage;

import android.os.Trace;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y79 extends kl5 implements h74, m92, ow7 {
    public r76 A0;
    public w79 B0;
    public x79 C0;
    public String s0;
    public b89 t0;
    public zv2 u0;
    public int v0;
    public boolean w0;
    public int x0;
    public int y0;
    public HashMap z0;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0010  */
    @Override // defpackage.h74
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int G0(iz4 iz4Var, x75 x75Var, int i) {
        r76 r76VarR1;
        x79 x79Var = this.C0;
        if (x79Var == null) {
            r76VarR1 = r1();
        } else {
            if (!x79Var.c) {
                x79Var = null;
            }
            if (x79Var == null || (r76VarR1 = x79Var.d) == null) {
            }
        }
        r76VarR1.d(iz4Var);
        return r76VarR1.a(i, iz4Var.getLayoutDirection());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0016  */
    @Override // defpackage.m92
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K0(r74 r74Var) {
        r76 r76VarR1;
        if (!this.r0) {
            return;
        }
        x79 x79Var = this.C0;
        if (x79Var == null) {
            r76VarR1 = r1();
        } else {
            if (!x79Var.c) {
                x79Var = null;
            }
            if (x79Var == null || (r76VarR1 = x79Var.d) == null) {
            }
        }
        nj njVar = r76VarR1.j;
        if (njVar == null) {
            jq3.b("Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache=" + this.A0 + ", textSubstitution=" + this.C0 + ")");
            ju1.j();
            return;
        }
        it0 it0VarZ = r74Var.X.Y.z();
        boolean z = r76VarR1.k;
        if (z) {
            long j = r76VarR1.l;
            it0VarZ.i();
            it0VarZ.o(0.0f, 0.0f, (int) (j >> 32), (int) (j & 4294967295L), 1);
        }
        try {
            b89 b89Var = this.t0;
            ke8 ke8Var = b89Var.a;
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
                njVar.g(it0VarZ, nf0VarB, b89Var.a.a.u(), g08Var2, l49Var2, o92Var2);
            } else {
                long jD = k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u);
                if (jD == 16) {
                    jD = b89Var.b() != 16 ? b89Var.b() : -72057594037927936L;
                }
                njVar.f(it0VarZ, jD, g08Var2, l49Var2, o92Var2);
            }
            if (z) {
                it0VarZ.q();
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0010  */
    @Override // defpackage.h74
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int O0(iz4 iz4Var, x75 x75Var, int i) {
        r76 r76VarR1;
        x79 x79Var = this.C0;
        if (x79Var == null) {
            r76VarR1 = r1();
        } else {
            if (!x79Var.c) {
                x79Var = null;
            }
            if (x79Var == null || (r76VarR1 = x79Var.d) == null) {
            }
        }
        r76VarR1.d(iz4Var);
        return hk8.b(r76VarR1.e(iz4Var.getLayoutDirection()).b());
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [w79] */
    @Override // defpackage.ow7
    public final void Z0(ww7 ww7Var) {
        w79 w79Var = this.B0;
        w79 w79Var2 = w79Var;
        if (w79Var == null) {
            final byte b = 0;
            ?? r0 = new h13(this) { // from class: w79
                public final /* synthetic */ y79 Y;

                {
                    this.Y = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:23:0x00bf  */
                @Override // defpackage.h13
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object b(Object obj) {
                    r02 r02Var;
                    c79 c79Var;
                    byte b2 = b;
                    y79 y79Var = this.Y;
                    switch (b2) {
                        case 0:
                            List list = (List) obj;
                            r76 r76VarR1 = y79Var.r1();
                            b89 b89VarE = b89.e(y79Var.t0, k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u), 0L, null, 0L, 0, 0L, 16777214);
                            y64 y64Var = r76VarR1.o;
                            c79 c79Var2 = null;
                            if (y64Var != null && (r02Var = r76VarR1.i) != null) {
                                cp cpVar = new cp(r76VarR1.a);
                                if (r76VarR1.j == null || r76VarR1.n == null) {
                                    c79Var = null;
                                } else {
                                    long j = r76VarR1.p & (-8589934589L);
                                    int i = r76VarR1.f;
                                    boolean z = r76VarR1.e;
                                    int i2 = r76VarR1.d;
                                    zv2 zv2Var = r76VarR1.c;
                                    ge2 ge2Var = ge2.X;
                                    c79Var = new c79(new b79(cpVar, b89VarE, ge2Var, i, z, i2, r02Var, y64Var, zv2Var, j), new oo5(new r81(cpVar, r02Var, zv2Var, b89VarE, ge2Var, z), j, r76VarR1.f, r76VarR1.d), r76VarR1.l);
                                }
                            }
                            if (c79Var != null) {
                                list.add(c79Var);
                                c79Var2 = c79Var;
                            }
                            return Boolean.valueOf(c79Var2 != null);
                        case 1:
                            String str = ((cp) obj).Y;
                            x79 x79Var = y79Var.C0;
                            if (x79Var == null) {
                                x79 x79Var2 = new x79(y79Var.s0, str);
                                r76 r76Var = new r76(str, y79Var.t0, y79Var.u0, y79Var.v0, y79Var.w0, y79Var.x0, y79Var.y0);
                                r76Var.d(y79Var.r1().i);
                                x79Var2.d = r76Var;
                                y79Var.C0 = x79Var2;
                            } else if (!tt3.o0(str, x79Var.b)) {
                                x79Var.b = str;
                                r76 r76Var2 = x79Var.d;
                                if (r76Var2 != null) {
                                    b89 b89Var = y79Var.t0;
                                    zv2 zv2Var2 = y79Var.u0;
                                    int i3 = y79Var.v0;
                                    boolean z2 = y79Var.w0;
                                    int i4 = y79Var.x0;
                                    int i5 = y79Var.y0;
                                    r76Var2.a = str;
                                    r76Var2.b = b89Var;
                                    r76Var2.c = zv2Var2;
                                    r76Var2.d = i3;
                                    r76Var2.e = z2;
                                    r76Var2.f = i4;
                                    r76Var2.g = i5;
                                    r76Var2.s = (r76Var2.s << 2) | 2;
                                    r76Var2.c();
                                }
                            }
                            y32.L(y79Var);
                            d6.O(y79Var);
                            y12.i0(y79Var);
                            return Boolean.TRUE;
                        default:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            x79 x79Var3 = y79Var.C0;
                            if (x79Var3 == null) {
                                z = false;
                            } else {
                                x79Var3.c = zBooleanValue;
                                y32.L(y79Var);
                                d6.O(y79Var);
                                y12.i0(y79Var);
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            this.B0 = r0;
            w79Var2 = r0;
        }
        cp cpVar = new cp(this.s0);
        v44[] v44VarArr = uw7.a;
        ww7Var.a(tw7.D, r55.Y(cpVar));
        x79 x79Var = this.C0;
        if (x79Var != null) {
            boolean z = x79Var.c;
            vw7 vw7Var = tw7.F;
            v44[] v44VarArr2 = uw7.a;
            v44 v44Var = v44VarArr2[18];
            Boolean boolValueOf = Boolean.valueOf(z);
            vw7Var.getClass();
            ww7Var.a(vw7Var, boolValueOf);
            cp cpVar2 = new cp(x79Var.b);
            vw7 vw7Var2 = tw7.E;
            v44 v44Var2 = v44VarArr2[17];
            vw7Var2.getClass();
            ww7Var.a(vw7Var2, cpVar2);
        }
        final byte b2 = 1;
        ww7Var.a(kw7.l, new u3(null, new h13(this) { // from class: w79
            public final /* synthetic */ y79 Y;

            {
                this.Y = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x00bf  */
            @Override // defpackage.h13
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object b(Object obj) {
                r02 r02Var;
                c79 c79Var;
                byte b22 = b2;
                y79 y79Var = this.Y;
                switch (b22) {
                    case 0:
                        List list = (List) obj;
                        r76 r76VarR1 = y79Var.r1();
                        b89 b89VarE = b89.e(y79Var.t0, k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u), 0L, null, 0L, 0, 0L, 16777214);
                        y64 y64Var = r76VarR1.o;
                        c79 c79Var2 = null;
                        if (y64Var != null && (r02Var = r76VarR1.i) != null) {
                            cp cpVar3 = new cp(r76VarR1.a);
                            if (r76VarR1.j == null || r76VarR1.n == null) {
                                c79Var = null;
                            } else {
                                long j = r76VarR1.p & (-8589934589L);
                                int i = r76VarR1.f;
                                boolean z2 = r76VarR1.e;
                                int i2 = r76VarR1.d;
                                zv2 zv2Var = r76VarR1.c;
                                ge2 ge2Var = ge2.X;
                                c79Var = new c79(new b79(cpVar3, b89VarE, ge2Var, i, z2, i2, r02Var, y64Var, zv2Var, j), new oo5(new r81(cpVar3, r02Var, zv2Var, b89VarE, ge2Var, z2), j, r76VarR1.f, r76VarR1.d), r76VarR1.l);
                            }
                        }
                        if (c79Var != null) {
                            list.add(c79Var);
                            c79Var2 = c79Var;
                        }
                        return Boolean.valueOf(c79Var2 != null);
                    case 1:
                        String str = ((cp) obj).Y;
                        x79 x79Var2 = y79Var.C0;
                        if (x79Var2 == null) {
                            x79 x79Var22 = new x79(y79Var.s0, str);
                            r76 r76Var = new r76(str, y79Var.t0, y79Var.u0, y79Var.v0, y79Var.w0, y79Var.x0, y79Var.y0);
                            r76Var.d(y79Var.r1().i);
                            x79Var22.d = r76Var;
                            y79Var.C0 = x79Var22;
                        } else if (!tt3.o0(str, x79Var2.b)) {
                            x79Var2.b = str;
                            r76 r76Var2 = x79Var2.d;
                            if (r76Var2 != null) {
                                b89 b89Var = y79Var.t0;
                                zv2 zv2Var2 = y79Var.u0;
                                int i3 = y79Var.v0;
                                boolean z22 = y79Var.w0;
                                int i4 = y79Var.x0;
                                int i5 = y79Var.y0;
                                r76Var2.a = str;
                                r76Var2.b = b89Var;
                                r76Var2.c = zv2Var2;
                                r76Var2.d = i3;
                                r76Var2.e = z22;
                                r76Var2.f = i4;
                                r76Var2.g = i5;
                                r76Var2.s = (r76Var2.s << 2) | 2;
                                r76Var2.c();
                            }
                        }
                        y32.L(y79Var);
                        d6.O(y79Var);
                        y12.i0(y79Var);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        x79 x79Var3 = y79Var.C0;
                        if (x79Var3 == null) {
                            z = false;
                        } else {
                            x79Var3.c = zBooleanValue;
                            y32.L(y79Var);
                            d6.O(y79Var);
                            y12.i0(y79Var);
                        }
                        return Boolean.valueOf(z);
                }
            }
        }));
        final byte b3 = 2;
        ww7Var.a(kw7.m, new u3(null, new h13(this) { // from class: w79
            public final /* synthetic */ y79 Y;

            {
                this.Y = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x00bf  */
            @Override // defpackage.h13
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object b(Object obj) {
                r02 r02Var;
                c79 c79Var;
                byte b22 = b3;
                y79 y79Var = this.Y;
                switch (b22) {
                    case 0:
                        List list = (List) obj;
                        r76 r76VarR1 = y79Var.r1();
                        b89 b89VarE = b89.e(y79Var.t0, k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u), 0L, null, 0L, 0, 0L, 16777214);
                        y64 y64Var = r76VarR1.o;
                        c79 c79Var2 = null;
                        if (y64Var != null && (r02Var = r76VarR1.i) != null) {
                            cp cpVar3 = new cp(r76VarR1.a);
                            if (r76VarR1.j == null || r76VarR1.n == null) {
                                c79Var = null;
                            } else {
                                long j = r76VarR1.p & (-8589934589L);
                                int i = r76VarR1.f;
                                boolean z2 = r76VarR1.e;
                                int i2 = r76VarR1.d;
                                zv2 zv2Var = r76VarR1.c;
                                ge2 ge2Var = ge2.X;
                                c79Var = new c79(new b79(cpVar3, b89VarE, ge2Var, i, z2, i2, r02Var, y64Var, zv2Var, j), new oo5(new r81(cpVar3, r02Var, zv2Var, b89VarE, ge2Var, z2), j, r76VarR1.f, r76VarR1.d), r76VarR1.l);
                            }
                        }
                        if (c79Var != null) {
                            list.add(c79Var);
                            c79Var2 = c79Var;
                        }
                        return Boolean.valueOf(c79Var2 != null);
                    case 1:
                        String str = ((cp) obj).Y;
                        x79 x79Var2 = y79Var.C0;
                        if (x79Var2 == null) {
                            x79 x79Var22 = new x79(y79Var.s0, str);
                            r76 r76Var = new r76(str, y79Var.t0, y79Var.u0, y79Var.v0, y79Var.w0, y79Var.x0, y79Var.y0);
                            r76Var.d(y79Var.r1().i);
                            x79Var22.d = r76Var;
                            y79Var.C0 = x79Var22;
                        } else if (!tt3.o0(str, x79Var2.b)) {
                            x79Var2.b = str;
                            r76 r76Var2 = x79Var2.d;
                            if (r76Var2 != null) {
                                b89 b89Var = y79Var.t0;
                                zv2 zv2Var2 = y79Var.u0;
                                int i3 = y79Var.v0;
                                boolean z22 = y79Var.w0;
                                int i4 = y79Var.x0;
                                int i5 = y79Var.y0;
                                r76Var2.a = str;
                                r76Var2.b = b89Var;
                                r76Var2.c = zv2Var2;
                                r76Var2.d = i3;
                                r76Var2.e = z22;
                                r76Var2.f = i4;
                                r76Var2.g = i5;
                                r76Var2.s = (r76Var2.s << 2) | 2;
                                r76Var2.c();
                            }
                        }
                        y32.L(y79Var);
                        d6.O(y79Var);
                        y12.i0(y79Var);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        x79 x79Var3 = y79Var.C0;
                        if (x79Var3 == null) {
                            z = false;
                        } else {
                            x79Var3.c = zBooleanValue;
                            y32.L(y79Var);
                            d6.O(y79Var);
                            y12.i0(y79Var);
                        }
                        return Boolean.valueOf(z);
                }
            }
        }));
        ww7Var.a(kw7.n, new u3(null, new qg8(this, (byte) 11)));
        uw7.a(ww7Var, w79Var2);
    }

    @Override // defpackage.kl5
    public final boolean g1() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0015 A[Catch: all -> 0x0098, TryCatch #0 {all -> 0x0098, blocks: (B:3:0x0005, B:5:0x0009, B:10:0x0011, B:13:0x0019, B:15:0x0028, B:16:0x002b, B:18:0x0034, B:20:0x0040, B:21:0x0047, B:22:0x0070, B:12:0x0015), top: B:28:0x0005 }] */
    @Override // defpackage.h74
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        r76 r76VarR1;
        Trace.beginSection("TextStringSimpleNode::measure");
        try {
            x79 x79Var = this.C0;
            if (x79Var == null) {
                r76VarR1 = r1();
            } else {
                if (!x79Var.c) {
                    x79Var = null;
                }
                if (x79Var == null || (r76VarR1 = x79Var.d) == null) {
                }
            }
            r76VarR1.d(e85Var);
            boolean zB = r76VarR1.b(j, e85Var.getLayoutDirection());
            q76 q76Var = r76VarR1.n;
            if (q76Var != null) {
                q76Var.a();
            }
            nj njVar = r76VarR1.j;
            njVar.getClass();
            long j2 = r76VarR1.l;
            if (zB) {
                eh9.x0(this, 2).I1();
                HashMap map = this.z0;
                if (map == null) {
                    map = new HashMap(2);
                    this.z0 = map;
                }
                map.put(ud.a, Integer.valueOf(Math.round(njVar.b(0))));
                map.put(ud.b, Integer.valueOf(Math.round(njVar.b(njVar.d.g - 1))));
            }
            int i = (int) (j2 >> 32);
            int i2 = (int) (j2 & 4294967295L);
            ud6 ud6VarS = x75Var.S(s55.z(i, i, i2, i2));
            HashMap map2 = this.z0;
            map2.getClass();
            return e85Var.c0(i, i2, map2, new z0(ud6VarS, (byte) 26));
        } finally {
            Trace.endSection();
        }
    }

    public final r76 r1() {
        b89 b89Var = this.t0;
        r76 r76Var = this.A0;
        if (r76Var == null) {
            r76Var = new r76(this.s0, b89Var, this.u0, this.v0, this.w0, this.x0, this.y0);
            this.A0 = r76Var;
        }
        r76Var.getClass();
        return r76Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0010  */
    @Override // defpackage.h74
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int u(iz4 iz4Var, x75 x75Var, int i) {
        r76 r76VarR1;
        x79 x79Var = this.C0;
        if (x79Var == null) {
            r76VarR1 = r1();
        } else {
            if (!x79Var.c) {
                x79Var = null;
            }
            if (x79Var == null || (r76VarR1 = x79Var.d) == null) {
            }
        }
        r76VarR1.d(iz4Var);
        return hk8.b(r76VarR1.e(iz4Var.getLayoutDirection()).c());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0010  */
    @Override // defpackage.h74
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int x0(iz4 iz4Var, x75 x75Var, int i) {
        r76 r76VarR1;
        x79 x79Var = this.C0;
        if (x79Var == null) {
            r76VarR1 = r1();
        } else {
            if (!x79Var.c) {
                x79Var = null;
            }
            if (x79Var == null || (r76VarR1 = x79Var.d) == null) {
            }
        }
        r76VarR1.d(iz4Var);
        return r76VarR1.a(i, iz4Var.getLayoutDirection());
    }
}
