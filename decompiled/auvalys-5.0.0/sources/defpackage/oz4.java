package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oz4 extends ud6 implements x75, vd, bn5 {
    public final mz4 A0;
    public Object C0;
    public final mz4 E0;
    public final mz4 F0;
    public boolean G0;
    public final t74 j0;
    public boolean k0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public qi1 r0;
    public h13 t0;
    public v63 u0;
    public boolean z0;
    public int l0 = Integer.MAX_VALUE;
    public int m0 = Integer.MAX_VALUE;
    public n74 n0 = n74.Z;
    public long s0 = 0;
    public nz4 v0 = nz4.Z;
    public final q74 w0 = new q74(this, (byte) 1);
    public final dr5 x0 = new dr5(new oz4[16]);
    public boolean y0 = true;
    public boolean B0 = true;
    public long D0 = ri1.b(0, 0, 0, 0, 15);

    /* JADX WARN: Type inference failed for: r0v6, types: [mz4] */
    /* JADX WARN: Type inference failed for: r5v4, types: [mz4] */
    /* JADX WARN: Type inference failed for: r5v5, types: [mz4] */
    public oz4(t74 t74Var) {
        this.j0 = t74Var;
        final byte b = 1;
        final byte b2 = 0;
        this.A0 = new f13(this) { // from class: mz4
            public final /* synthetic */ oz4 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                kz4 kz4VarY1;
                byte b3 = b2;
                dj9 dj9Var = dj9.a;
                lq5 lq5Var = null;
                placementScope = null;
                placementScope = null;
                td6 placementScope = null;
                oz4 oz4Var = this.Y;
                switch (b3) {
                    case 0:
                        t74 t74Var2 = oz4Var.j0;
                        t74Var2.h = 0;
                        p74 p74Var = t74Var2.a;
                        dr5 dr5VarZ = p74Var.z();
                        Object[] objArr = dr5VarZ.X;
                        int i = dr5VarZ.Z;
                        for (int i2 = 0; i2 < i; i2++) {
                            oz4 oz4Var2 = ((p74) objArr[i2]).K0.q;
                            oz4Var2.getClass();
                            oz4Var2.l0 = oz4Var2.m0;
                            oz4Var2.m0 = Integer.MAX_VALUE;
                            if (oz4Var2.n0 == n74.Y) {
                                oz4Var2.n0 = n74.Z;
                            }
                        }
                        dr5 dr5VarZ2 = p74Var.z();
                        Object[] objArr2 = dr5VarZ2.X;
                        int i3 = dr5VarZ2.Z;
                        for (int i4 = 0; i4 < i3; i4++) {
                            oz4 oz4Var3 = ((p74) objArr2[i4]).K0.q;
                            oz4Var3.getClass();
                            oz4Var3.w0.d = false;
                        }
                        kq3 kq3Var = oz4Var.u().h1;
                        if (kq3Var == null) {
                            qi0.p("Expected lookahead delegate");
                            break;
                        } else {
                            jq5 jq5Var = (jq5) p74Var.n();
                            int i5 = ((dr5) jq5Var.Y).Z;
                            for (int i6 = 0; i6 < i5; i6++) {
                                p74 p74Var2 = (p74) jq5Var.get(i6);
                                kz4 kz4VarY12 = ((yv5) p74Var2.J0.e).y1();
                                if (kz4VarY12 != null) {
                                    if (kz4VarY12.s0) {
                                        if (lq5Var == null) {
                                            lq5Var = new lq5();
                                        }
                                        lq5Var.a(p74Var2);
                                    }
                                    kz4VarY12.s0 = kq3Var.s0;
                                }
                            }
                            kq3Var.g1().c();
                            jq5 jq5Var2 = (jq5) p74Var.n();
                            int i7 = ((dr5) jq5Var2.Y).Z;
                            int i8 = 0;
                            while (true) {
                                if (i8 >= i7) {
                                    dr5 dr5VarZ3 = p74Var.z();
                                    Object[] objArr3 = dr5VarZ3.X;
                                    int i9 = dr5VarZ3.Z;
                                    for (int i10 = 0; i10 < i9; i10++) {
                                        oz4 oz4Var4 = ((p74) objArr3[i10]).K0.q;
                                        oz4Var4.getClass();
                                        int i11 = oz4Var4.l0;
                                        int i12 = oz4Var4.m0;
                                        if (i11 != i12 && i12 == Integer.MAX_VALUE) {
                                            oz4Var4.U0(true);
                                        }
                                    }
                                    dr5 dr5VarZ4 = p74Var.z();
                                    Object[] objArr4 = dr5VarZ4.X;
                                    int i13 = dr5VarZ4.Z;
                                    for (int i14 = 0; i14 < i13; i14++) {
                                        oz4 oz4Var5 = ((p74) objArr4[i14]).K0.q;
                                        oz4Var5.getClass();
                                        q74 q74Var = oz4Var5.w0;
                                        q74Var.e = q74Var.d;
                                    }
                                    break;
                                } else {
                                    p74 p74Var3 = (p74) jq5Var2.get(i8);
                                    boolean z = lq5Var != null && lq5Var.e(p74Var3);
                                    kz4 kz4VarY13 = ((yv5) p74Var3.J0.e).y1();
                                    if (kz4VarY13 != null) {
                                        kz4VarY13.s0 = z;
                                    }
                                    i8++;
                                }
                            }
                        }
                        break;
                    case 1:
                        kz4 kz4VarY14 = oz4Var.j0.a().y1();
                        kz4VarY14.getClass();
                        kz4VarY14.S(oz4Var.D0);
                        break;
                    default:
                        t74 t74Var3 = oz4Var.j0;
                        if (y12.m0(t74Var3.a) || t74Var3.c) {
                            yv5 yv5Var = t74Var3.a().A0;
                            if (yv5Var != null) {
                                placementScope = yv5Var.t0;
                            }
                        } else {
                            yv5 yv5Var2 = t74Var3.a().A0;
                            if (yv5Var2 != null && (kz4VarY1 = yv5Var2.y1()) != null) {
                                placementScope = kz4VarY1.t0;
                            }
                        }
                        if (placementScope == null) {
                            placementScope = ((rg) s74.a(t74Var3.a)).getPlacementScope();
                        }
                        kz4 kz4VarY15 = t74Var3.a().y1();
                        kz4VarY15.getClass();
                        td6.z(placementScope, kz4VarY15, oz4Var.s0);
                        break;
                }
                return dj9Var;
            }
        };
        this.C0 = t74Var.p.w0;
        this.E0 = new f13(this) { // from class: mz4
            public final /* synthetic */ oz4 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                kz4 kz4VarY1;
                byte b3 = b;
                dj9 dj9Var = dj9.a;
                lq5 lq5Var = null;
                placementScope = null;
                placementScope = null;
                td6 placementScope = null;
                oz4 oz4Var = this.Y;
                switch (b3) {
                    case 0:
                        t74 t74Var2 = oz4Var.j0;
                        t74Var2.h = 0;
                        p74 p74Var = t74Var2.a;
                        dr5 dr5VarZ = p74Var.z();
                        Object[] objArr = dr5VarZ.X;
                        int i = dr5VarZ.Z;
                        for (int i2 = 0; i2 < i; i2++) {
                            oz4 oz4Var2 = ((p74) objArr[i2]).K0.q;
                            oz4Var2.getClass();
                            oz4Var2.l0 = oz4Var2.m0;
                            oz4Var2.m0 = Integer.MAX_VALUE;
                            if (oz4Var2.n0 == n74.Y) {
                                oz4Var2.n0 = n74.Z;
                            }
                        }
                        dr5 dr5VarZ2 = p74Var.z();
                        Object[] objArr2 = dr5VarZ2.X;
                        int i3 = dr5VarZ2.Z;
                        for (int i4 = 0; i4 < i3; i4++) {
                            oz4 oz4Var3 = ((p74) objArr2[i4]).K0.q;
                            oz4Var3.getClass();
                            oz4Var3.w0.d = false;
                        }
                        kq3 kq3Var = oz4Var.u().h1;
                        if (kq3Var == null) {
                            qi0.p("Expected lookahead delegate");
                            break;
                        } else {
                            jq5 jq5Var = (jq5) p74Var.n();
                            int i5 = ((dr5) jq5Var.Y).Z;
                            for (int i6 = 0; i6 < i5; i6++) {
                                p74 p74Var2 = (p74) jq5Var.get(i6);
                                kz4 kz4VarY12 = ((yv5) p74Var2.J0.e).y1();
                                if (kz4VarY12 != null) {
                                    if (kz4VarY12.s0) {
                                        if (lq5Var == null) {
                                            lq5Var = new lq5();
                                        }
                                        lq5Var.a(p74Var2);
                                    }
                                    kz4VarY12.s0 = kq3Var.s0;
                                }
                            }
                            kq3Var.g1().c();
                            jq5 jq5Var2 = (jq5) p74Var.n();
                            int i7 = ((dr5) jq5Var2.Y).Z;
                            int i8 = 0;
                            while (true) {
                                if (i8 >= i7) {
                                    dr5 dr5VarZ3 = p74Var.z();
                                    Object[] objArr3 = dr5VarZ3.X;
                                    int i9 = dr5VarZ3.Z;
                                    for (int i10 = 0; i10 < i9; i10++) {
                                        oz4 oz4Var4 = ((p74) objArr3[i10]).K0.q;
                                        oz4Var4.getClass();
                                        int i11 = oz4Var4.l0;
                                        int i12 = oz4Var4.m0;
                                        if (i11 != i12 && i12 == Integer.MAX_VALUE) {
                                            oz4Var4.U0(true);
                                        }
                                    }
                                    dr5 dr5VarZ4 = p74Var.z();
                                    Object[] objArr4 = dr5VarZ4.X;
                                    int i13 = dr5VarZ4.Z;
                                    for (int i14 = 0; i14 < i13; i14++) {
                                        oz4 oz4Var5 = ((p74) objArr4[i14]).K0.q;
                                        oz4Var5.getClass();
                                        q74 q74Var = oz4Var5.w0;
                                        q74Var.e = q74Var.d;
                                    }
                                    break;
                                } else {
                                    p74 p74Var3 = (p74) jq5Var2.get(i8);
                                    boolean z = lq5Var != null && lq5Var.e(p74Var3);
                                    kz4 kz4VarY13 = ((yv5) p74Var3.J0.e).y1();
                                    if (kz4VarY13 != null) {
                                        kz4VarY13.s0 = z;
                                    }
                                    i8++;
                                }
                            }
                        }
                        break;
                    case 1:
                        kz4 kz4VarY14 = oz4Var.j0.a().y1();
                        kz4VarY14.getClass();
                        kz4VarY14.S(oz4Var.D0);
                        break;
                    default:
                        t74 t74Var3 = oz4Var.j0;
                        if (y12.m0(t74Var3.a) || t74Var3.c) {
                            yv5 yv5Var = t74Var3.a().A0;
                            if (yv5Var != null) {
                                placementScope = yv5Var.t0;
                            }
                        } else {
                            yv5 yv5Var2 = t74Var3.a().A0;
                            if (yv5Var2 != null && (kz4VarY1 = yv5Var2.y1()) != null) {
                                placementScope = kz4VarY1.t0;
                            }
                        }
                        if (placementScope == null) {
                            placementScope = ((rg) s74.a(t74Var3.a)).getPlacementScope();
                        }
                        kz4 kz4VarY15 = t74Var3.a().y1();
                        kz4VarY15.getClass();
                        td6.z(placementScope, kz4VarY15, oz4Var.s0);
                        break;
                }
                return dj9Var;
            }
        };
        final byte b3 = 2;
        this.F0 = new f13(this) { // from class: mz4
            public final /* synthetic */ oz4 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                kz4 kz4VarY1;
                byte b32 = b3;
                dj9 dj9Var = dj9.a;
                lq5 lq5Var = null;
                placementScope = null;
                placementScope = null;
                td6 placementScope = null;
                oz4 oz4Var = this.Y;
                switch (b32) {
                    case 0:
                        t74 t74Var2 = oz4Var.j0;
                        t74Var2.h = 0;
                        p74 p74Var = t74Var2.a;
                        dr5 dr5VarZ = p74Var.z();
                        Object[] objArr = dr5VarZ.X;
                        int i = dr5VarZ.Z;
                        for (int i2 = 0; i2 < i; i2++) {
                            oz4 oz4Var2 = ((p74) objArr[i2]).K0.q;
                            oz4Var2.getClass();
                            oz4Var2.l0 = oz4Var2.m0;
                            oz4Var2.m0 = Integer.MAX_VALUE;
                            if (oz4Var2.n0 == n74.Y) {
                                oz4Var2.n0 = n74.Z;
                            }
                        }
                        dr5 dr5VarZ2 = p74Var.z();
                        Object[] objArr2 = dr5VarZ2.X;
                        int i3 = dr5VarZ2.Z;
                        for (int i4 = 0; i4 < i3; i4++) {
                            oz4 oz4Var3 = ((p74) objArr2[i4]).K0.q;
                            oz4Var3.getClass();
                            oz4Var3.w0.d = false;
                        }
                        kq3 kq3Var = oz4Var.u().h1;
                        if (kq3Var == null) {
                            qi0.p("Expected lookahead delegate");
                            break;
                        } else {
                            jq5 jq5Var = (jq5) p74Var.n();
                            int i5 = ((dr5) jq5Var.Y).Z;
                            for (int i6 = 0; i6 < i5; i6++) {
                                p74 p74Var2 = (p74) jq5Var.get(i6);
                                kz4 kz4VarY12 = ((yv5) p74Var2.J0.e).y1();
                                if (kz4VarY12 != null) {
                                    if (kz4VarY12.s0) {
                                        if (lq5Var == null) {
                                            lq5Var = new lq5();
                                        }
                                        lq5Var.a(p74Var2);
                                    }
                                    kz4VarY12.s0 = kq3Var.s0;
                                }
                            }
                            kq3Var.g1().c();
                            jq5 jq5Var2 = (jq5) p74Var.n();
                            int i7 = ((dr5) jq5Var2.Y).Z;
                            int i8 = 0;
                            while (true) {
                                if (i8 >= i7) {
                                    dr5 dr5VarZ3 = p74Var.z();
                                    Object[] objArr3 = dr5VarZ3.X;
                                    int i9 = dr5VarZ3.Z;
                                    for (int i10 = 0; i10 < i9; i10++) {
                                        oz4 oz4Var4 = ((p74) objArr3[i10]).K0.q;
                                        oz4Var4.getClass();
                                        int i11 = oz4Var4.l0;
                                        int i12 = oz4Var4.m0;
                                        if (i11 != i12 && i12 == Integer.MAX_VALUE) {
                                            oz4Var4.U0(true);
                                        }
                                    }
                                    dr5 dr5VarZ4 = p74Var.z();
                                    Object[] objArr4 = dr5VarZ4.X;
                                    int i13 = dr5VarZ4.Z;
                                    for (int i14 = 0; i14 < i13; i14++) {
                                        oz4 oz4Var5 = ((p74) objArr4[i14]).K0.q;
                                        oz4Var5.getClass();
                                        q74 q74Var = oz4Var5.w0;
                                        q74Var.e = q74Var.d;
                                    }
                                    break;
                                } else {
                                    p74 p74Var3 = (p74) jq5Var2.get(i8);
                                    boolean z = lq5Var != null && lq5Var.e(p74Var3);
                                    kz4 kz4VarY13 = ((yv5) p74Var3.J0.e).y1();
                                    if (kz4VarY13 != null) {
                                        kz4VarY13.s0 = z;
                                    }
                                    i8++;
                                }
                            }
                        }
                        break;
                    case 1:
                        kz4 kz4VarY14 = oz4Var.j0.a().y1();
                        kz4VarY14.getClass();
                        kz4VarY14.S(oz4Var.D0);
                        break;
                    default:
                        t74 t74Var3 = oz4Var.j0;
                        if (y12.m0(t74Var3.a) || t74Var3.c) {
                            yv5 yv5Var = t74Var3.a().A0;
                            if (yv5Var != null) {
                                placementScope = yv5Var.t0;
                            }
                        } else {
                            yv5 yv5Var2 = t74Var3.a().A0;
                            if (yv5Var2 != null && (kz4VarY1 = yv5Var2.y1()) != null) {
                                placementScope = kz4VarY1.t0;
                            }
                        }
                        if (placementScope == null) {
                            placementScope = ((rg) s74.a(t74Var3.a)).getPlacementScope();
                        }
                        kz4 kz4VarY15 = t74Var3.a().y1();
                        kz4VarY15.getClass();
                        td6.z(placementScope, kz4VarY15, oz4Var.s0);
                        break;
                }
                return dj9Var;
            }
        };
    }

    @Override // defpackage.ud6
    public final int A0() {
        kz4 kz4VarY1 = this.j0.a().y1();
        kz4VarY1.getClass();
        return kz4VarY1.A0();
    }

    @Override // defpackage.x75
    public final int E(int i) {
        Z0();
        kz4 kz4VarY1 = this.j0.a().y1();
        kz4VarY1.getClass();
        return kz4VarY1.E(i);
    }

    @Override // defpackage.vd
    public final int G() {
        return this.m0;
    }

    @Override // defpackage.ud6
    public final void G0(long j, float f, h13 h13Var) throws Throwable {
        e1(j, h13Var, null);
    }

    @Override // defpackage.ud6
    public final void J0(long j, float f, v63 v63Var) throws Throwable {
        e1(j, null, v63Var);
    }

    @Override // defpackage.x75
    public final int P(int i) {
        Z0();
        kz4 kz4VarY1 = this.j0.a().y1();
        kz4VarY1.getClass();
        return kz4VarY1.P(i);
    }

    public final boolean Q0() {
        t74 t74Var = this.j0;
        return y12.m0(t74Var.a) || t74Var.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
    @Override // defpackage.x75
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ud6 S(long j) {
        n74 n74Var;
        t74 t74Var = this.j0;
        p74 p74Var = t74Var.a;
        p74 p74Var2 = t74Var.a;
        p74 p74VarU = p74Var.u();
        if ((p74VarU != null ? p74VarU.K0.d : null) == l74.Y) {
            t74Var.b = false;
        } else {
            p74 p74VarU2 = p74Var2.u();
            if ((p74VarU2 != null ? p74VarU2.K0.d : null) == l74.h0) {
            }
        }
        p74 p74VarU3 = p74Var2.u();
        n74 n74Var2 = n74.Z;
        if (p74VarU3 != null) {
            t74 t74Var2 = p74VarU3.K0;
            if (this.n0 != n74Var2 && !p74Var2.I0) {
                gq3.b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int iOrdinal = t74Var2.d.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                n74Var = n74.X;
            } else {
                if (iOrdinal != 2 && iOrdinal != 3) {
                    df5.r("Measurable could be only measured from the parent's measure or layout block. Parents state is ", t74Var2.d);
                    return null;
                }
                n74Var = n74.Y;
            }
            this.n0 = n74Var;
        } else {
            this.n0 = n74Var2;
        }
        if (p74Var2.G0 == n74Var2) {
            p74Var2.e();
        }
        f1(j);
        return this;
    }

    public final void U0(boolean z) {
        if (z && Q0()) {
            return;
        }
        if (z || Q0()) {
            this.v0 = nz4.Z;
            dr5 dr5VarZ = this.j0.a.z();
            Object[] objArr = dr5VarZ.X;
            int i = dr5VarZ.Z;
            for (int i2 = 0; i2 < i; i2++) {
                oz4 oz4Var = ((p74) objArr[i2]).K0.q;
                oz4Var.getClass();
                oz4Var.U0(true);
            }
        }
    }

    public final void V0() {
        nz4 nz4Var = this.v0;
        t74 t74Var = this.j0;
        boolean z = t74Var.c;
        p74 p74Var = t74Var.a;
        nz4 nz4Var2 = nz4.X;
        if (z) {
            this.v0 = nz4.Y;
        } else {
            this.v0 = nz4Var2;
        }
        if (nz4Var != nz4Var2 && t74Var.e) {
            p74.U(p74Var, true, 6);
        }
        dr5 dr5VarZ = p74Var.z();
        Object[] objArr = dr5VarZ.X;
        int i = dr5VarZ.Z;
        for (int i2 = 0; i2 < i; i2++) {
            p74 p74Var2 = (p74) objArr[i2];
            oz4 oz4Var = p74Var2.K0.q;
            if (oz4Var == null) {
                qi0.n("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
                return;
            }
            if (oz4Var.m0 != Integer.MAX_VALUE) {
                oz4Var.V0();
                p74.X(p74Var2);
            }
        }
    }

    @Override // defpackage.vd
    public final void X(t0 t0Var) {
        dr5 dr5VarZ = this.j0.a.z();
        Object[] objArr = dr5VarZ.X;
        int i = dr5VarZ.Z;
        for (int i2 = 0; i2 < i; i2++) {
            oz4 oz4Var = ((p74) objArr[i2]).K0.q;
            oz4Var.getClass();
            t0Var.b(oz4Var);
        }
    }

    public final void Y0() {
        t74 t74Var = this.j0;
        if (t74Var.o > 0) {
            dr5 dr5VarZ = t74Var.a.z();
            Object[] objArr = dr5VarZ.X;
            int i = dr5VarZ.Z;
            for (int i2 = 0; i2 < i; i2++) {
                p74 p74Var = (p74) objArr[i2];
                t74 t74Var2 = p74Var.K0;
                if ((t74Var2.m || t74Var2.n) && !t74Var2.f) {
                    p74Var.T(false);
                }
                oz4 oz4Var = t74Var2.q;
                if (oz4Var != null) {
                    oz4Var.Y0();
                }
            }
        }
    }

    @Override // defpackage.ud6, defpackage.x75
    public final Object Z() {
        return this.C0;
    }

    public final void Z0() {
        t74 t74Var = this.j0;
        p74.U(t74Var.a, false, 7);
        p74 p74Var = t74Var.a;
        p74 p74VarU = p74Var.u();
        if (p74VarU == null || p74Var.G0 != n74.Z) {
            return;
        }
        int iOrdinal = p74VarU.K0.d.ordinal();
        p74Var.G0 = iOrdinal != 0 ? iOrdinal != 2 ? p74VarU.G0 : n74.Y : n74.X;
    }

    public final void a1() {
        l74 l74Var;
        this.G0 = true;
        t74 t74Var = this.j0;
        p74 p74VarU = t74Var.a.u();
        nz4 nz4Var = this.v0;
        if ((nz4Var != nz4.X && !t74Var.c) || (nz4Var != nz4.Y && t74Var.c)) {
            V0();
            if (this.k0 && p74VarU != null) {
                p74VarU.T(false);
            }
        }
        if (p74VarU != null) {
            t74 t74Var2 = p74VarU.K0;
            if (!this.k0 && ((l74Var = t74Var2.d) == l74.Z || l74Var == l74.h0)) {
                if (this.m0 != Integer.MAX_VALUE) {
                    gq3.b("Place was called on a node which was placed already");
                }
                int i = t74Var2.h;
                this.m0 = i;
                t74Var2.h = i + 1;
            }
        } else {
            this.m0 = 0;
        }
        f0();
    }

    @Override // defpackage.vd
    public final q74 d() {
        return this.w0;
    }

    @Override // defpackage.bn5
    public final void e0(boolean z) {
        kz4 kz4VarY1;
        t74 t74Var = this.j0;
        kz4 kz4VarY12 = t74Var.a().y1();
        if (Boolean.valueOf(z).equals(kz4VarY12 != null ? Boolean.valueOf(kz4VarY12.p0) : null) || (kz4VarY1 = t74Var.a().y1()) == null) {
            return;
        }
        kz4VarY1.p0 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006f A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:3:0x0007, B:5:0x000d, B:7:0x0013, B:9:0x0018, B:12:0x001e, B:14:0x0022, B:15:0x0027, B:17:0x0036, B:19:0x003a, B:22:0x0040, B:21:0x003e, B:23:0x0043, B:25:0x004d, B:30:0x0057, B:32:0x0085, B:31:0x006f), top: B:36:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e1(long j, h13 h13Var, v63 v63Var) throws Throwable {
        t74 t74Var = this.j0;
        p74 p74Var = t74Var.a;
        p74 p74Var2 = t74Var.a;
        try {
            p74 p74VarU = p74Var.u();
            l74 l74Var = p74VarU != null ? p74VarU.K0.d : null;
            l74 l74Var2 = l74.h0;
            if (l74Var == l74Var2) {
                t74Var.c = false;
            }
            if (p74Var2.U0) {
                gq3.a("place is called on a deactivated node");
            }
            t74Var.d = l74Var2;
            boolean z = true;
            this.p0 = true;
            this.G0 = false;
            if (!ms3.b(j, this.s0)) {
                if (t74Var.n || t74Var.m) {
                    t74Var.f = true;
                }
                Y0();
            }
            p46 p46VarA = s74.a(p74Var2);
            this.s0 = j;
            if (t74Var.f) {
                t74Var.h(false);
                this.w0.g = false;
                s46 snapshotObserver = ((rg) p46VarA).getSnapshotObserver();
                snapshotObserver.a.c(p74Var2, snapshotObserver.g, this.F0);
            } else {
                if (this.v0 == nz4.Z) {
                    z = false;
                }
                if (z) {
                    kz4 kz4VarY1 = t74Var.a().y1();
                    kz4VarY1.getClass();
                    kz4VarY1.q1(ms3.d(j, kz4VarY1.i0));
                    a1();
                }
            }
            this.t0 = h13Var;
            this.u0 = v63Var;
            t74Var.d = l74.i0;
        } catch (Throwable th) {
            p74Var.Z(th);
            throw null;
        }
    }

    @Override // defpackage.vd
    public final void f0() {
        this.z0 = true;
        q74 q74Var = this.w0;
        q74Var.h();
        t74 t74Var = this.j0;
        boolean z = t74Var.f;
        p74 p74Var = t74Var.a;
        if (z) {
            dr5 dr5VarZ = p74Var.z();
            Object[] objArr = dr5VarZ.X;
            int i = dr5VarZ.Z;
            for (int i2 = 0; i2 < i; i2++) {
                p74 p74Var2 = (p74) objArr[i2];
                t74 t74Var2 = p74Var2.K0;
                if (t74Var2.e && p74Var2.s() == n74.X) {
                    oz4 oz4Var = t74Var2.q;
                    oz4Var.getClass();
                    oz4 oz4Var2 = t74Var2.q;
                    qi1 qi1Var = oz4Var2 != null ? oz4Var2.r0 : null;
                    qi1Var.getClass();
                    if (oz4Var.f1(qi1Var.a)) {
                        p74.U(p74Var, false, 7);
                    }
                }
            }
        }
        kq3 kq3Var = u().h1;
        kq3Var.getClass();
        if (t74Var.g || (!this.o0 && !kq3Var.s0 && t74Var.f)) {
            t74Var.f = false;
            l74 l74Var = t74Var.d;
            t74Var.d = l74.h0;
            t74Var.i(false);
            s46 snapshotObserver = ((rg) s74.a(p74Var)).getSnapshotObserver();
            snapshotObserver.a.c(p74Var, snapshotObserver.h, this.A0);
            t74Var.d = l74Var;
            if (t74Var.m && kq3Var.s0) {
                requestLayout();
            }
            t74Var.g = false;
        }
        if (q74Var.d) {
            q74Var.e = true;
        }
        if (q74Var.b && q74Var.e()) {
            q74Var.g();
        }
        this.z0 = false;
    }

    public final boolean f1(long j) {
        t74 t74Var = this.j0;
        p74 p74Var = t74Var.a;
        p74 p74Var2 = t74Var.a;
        try {
            if (p74Var.U0) {
                gq3.a("measure is called on a deactivated node");
            }
            p74 p74VarU = p74Var2.u();
            p74Var2.I0 = p74Var2.I0 || (p74VarU != null && p74VarU.I0);
            if (!p74Var2.K0.e) {
                qi1 qi1Var = this.r0;
                if (qi1Var == null ? false : qi1.b(qi1Var.a, j)) {
                    p46 p46Var = p74Var2.r0;
                    if (p46Var != null) {
                        ((rg) p46Var).g(p74Var2, true);
                    }
                    p74Var2.Y();
                    return false;
                }
            }
            this.r0 = new qi1(j);
            O0(j);
            this.w0.f = false;
            dr5 dr5VarZ = p74Var2.z();
            Object[] objArr = dr5VarZ.X;
            int i = dr5VarZ.Z;
            for (int i2 = 0; i2 < i; i2++) {
                oz4 oz4Var = ((p74) objArr[i2]).K0.q;
                oz4Var.getClass();
                oz4Var.w0.c = false;
            }
            long j2 = this.q0 ? this.Z : -9223372034707292160L;
            this.q0 = true;
            kz4 kz4VarY1 = t74Var.a().y1();
            if (kz4VarY1 == null) {
                gq3.b("Lookahead result from lookaheadRemeasure cannot be null");
            }
            t74Var.c(j);
            K0((kz4VarY1.X << 32) | (kz4VarY1.Y & 4294967295L));
            return (((int) (j2 >> 32)) == kz4VarY1.X && ((int) (j2 & 4294967295L)) == kz4VarY1.Y) ? false : true;
        } catch (Throwable th) {
            p74Var.Z(th);
            throw null;
        }
    }

    @Override // defpackage.x75
    public final int j(int i) {
        Z0();
        kz4 kz4VarY1 = this.j0.a().y1();
        kz4VarY1.getClass();
        return kz4VarY1.j(i);
    }

    @Override // defpackage.vd
    public final void r0() {
        p74.U(this.j0.a, false, 7);
    }

    @Override // defpackage.vd
    public final void requestLayout() {
        this.j0.a.T(false);
    }

    @Override // defpackage.x75
    public final int s0(int i) {
        Z0();
        kz4 kz4VarY1 = this.j0.a().y1();
        kz4VarY1.getClass();
        return kz4VarY1.s0(i);
    }

    @Override // defpackage.vd
    public final lq3 u() {
        return (lq3) this.j0.a.J0.d;
    }

    @Override // defpackage.ud6
    public final int u0(rd rdVar) {
        t74 t74Var = this.j0;
        p74 p74VarU = t74Var.a.u();
        l74 l74Var = p74VarU != null ? p74VarU.K0.d : null;
        l74 l74Var2 = l74.Y;
        q74 q74Var = this.w0;
        if (l74Var == l74Var2) {
            q74Var.c = true;
        } else {
            p74 p74VarU2 = t74Var.a.u();
            if ((p74VarU2 != null ? p74VarU2.K0.d : null) == l74.h0) {
                q74Var.d = true;
            }
        }
        this.o0 = true;
        kz4 kz4VarY1 = t74Var.a().y1();
        kz4VarY1.getClass();
        int iU0 = kz4VarY1.u0(rdVar);
        this.o0 = false;
        return iU0;
    }

    @Override // defpackage.ud6
    public final int x0() {
        kz4 kz4VarY1 = this.j0.a().y1();
        kz4VarY1.getClass();
        return kz4VarY1.x0();
    }

    @Override // defpackage.vd
    public final vd y() {
        t74 t74Var;
        p74 p74VarU = this.j0.a.u();
        if (p74VarU == null || (t74Var = p74VarU.K0) == null) {
            return null;
        }
        return t74Var.q;
    }
}
