package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a85 extends ud6 implements x75, vd, bn5 {
    public boolean A0;
    public boolean B0;
    public boolean F0;
    public final z75 H0;
    public final z75 I0;
    public float J0;
    public boolean K0;
    public h13 L0;
    public v63 M0;
    public float O0;
    public final z75 P0;
    public boolean Q0;
    public final t74 j0;
    public boolean k0;
    public boolean n0;
    public boolean o0;
    public boolean q0;
    public h13 s0;
    public v63 t0;
    public float u0;
    public Object w0;
    public boolean x0;
    public boolean y0;
    public boolean z0;
    public int l0 = Integer.MAX_VALUE;
    public int m0 = Integer.MAX_VALUE;
    public n74 p0 = n74.Z;
    public long r0 = 0;
    public boolean v0 = true;
    public final q74 C0 = new q74(this, (byte) 0);
    public final dr5 D0 = new dr5(new a85[16]);
    public boolean E0 = true;
    public long G0 = ri1.b(0, 0, 0, 0, 15);
    public long N0 = 0;

    /* JADX WARN: Type inference failed for: r2v3, types: [z75] */
    /* JADX WARN: Type inference failed for: r2v4, types: [z75] */
    /* JADX WARN: Type inference failed for: r7v4, types: [z75] */
    public a85(t74 t74Var) {
        this.j0 = t74Var;
        final byte b = 1;
        final byte b2 = 0;
        this.H0 = new f13(this) { // from class: z75
            public final /* synthetic */ a85 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b3 = b2;
                dj9 dj9Var = dj9.a;
                a85 a85Var = this.Y;
                switch (b3) {
                    case 0:
                        a85Var.j0.a().S(a85Var.G0);
                        break;
                    case 1:
                        t74 t74Var2 = a85Var.j0;
                        t74Var2.i = 0;
                        p74 p74Var = t74Var2.a;
                        dr5 dr5VarZ = p74Var.z();
                        Object[] objArr = dr5VarZ.X;
                        int i = dr5VarZ.Z;
                        for (int i2 = 0; i2 < i; i2++) {
                            a85 a85Var2 = ((p74) objArr[i2]).K0.p;
                            a85Var2.l0 = a85Var2.m0;
                            a85Var2.m0 = Integer.MAX_VALUE;
                            a85Var2.y0 = false;
                            if (a85Var2.p0 == n74.Y) {
                                a85Var2.p0 = n74.Z;
                            }
                        }
                        dr5 dr5VarZ2 = p74Var.z();
                        Object[] objArr2 = dr5VarZ2.X;
                        int i3 = dr5VarZ2.Z;
                        for (int i4 = 0; i4 < i3; i4++) {
                            ((p74) objArr2[i4]).K0.p.C0.d = false;
                        }
                        if (a85Var.u().s0) {
                            jq5 jq5Var = (jq5) p74Var.n();
                            int i5 = ((dr5) jq5Var.Y).Z;
                            for (int i6 = 0; i6 < i5; i6++) {
                                ((yv5) ((p74) jq5Var.get(i6)).J0.e).s0 = true;
                            }
                        }
                        a85Var.u().g1().c();
                        if (a85Var.u().s0) {
                            jq5 jq5Var2 = (jq5) p74Var.n();
                            int i7 = ((dr5) jq5Var2.Y).Z;
                            for (int i8 = 0; i8 < i7; i8++) {
                                ((yv5) ((p74) jq5Var2.get(i8)).J0.e).s0 = false;
                            }
                        }
                        dr5 dr5VarZ3 = p74Var.z();
                        Object[] objArr3 = dr5VarZ3.X;
                        int i9 = dr5VarZ3.Z;
                        for (int i10 = 0; i10 < i9; i10++) {
                            p74 p74Var2 = (p74) objArr3[i10];
                            t74 t74Var3 = p74Var2.K0;
                            if (t74Var3.p.l0 != p74Var2.v()) {
                                p74Var.P();
                                p74Var.C();
                                if (p74Var2.v() == Integer.MAX_VALUE) {
                                    if (t74Var3.c || y12.m0(p74Var2)) {
                                        oz4 oz4Var = t74Var3.q;
                                        oz4Var.getClass();
                                        oz4Var.U0(false);
                                    }
                                    t74Var3.p.V0();
                                }
                            }
                        }
                        dr5 dr5VarZ4 = p74Var.z();
                        Object[] objArr4 = dr5VarZ4.X;
                        int i11 = dr5VarZ4.Z;
                        for (int i12 = 0; i12 < i11; i12++) {
                            q74 q74Var = ((p74) objArr4[i12]).K0.p.C0;
                            q74Var.e = q74Var.d;
                        }
                        break;
                    default:
                        t74 t74Var4 = a85Var.j0;
                        yv5 yv5Var = t74Var4.a().A0;
                        td6 placementScope = yv5Var != null ? yv5Var.t0 : ((rg) s74.a(t74Var4.a)).getPlacementScope();
                        h13 h13Var = a85Var.L0;
                        v63 v63Var = a85Var.M0;
                        if (v63Var != null) {
                            yv5 yv5VarA = t74Var4.a();
                            long j = a85Var.N0;
                            float f = a85Var.O0;
                            placementScope.u(yv5VarA);
                            yv5VarA.J0(ms3.d(j, yv5VarA.i0), f, v63Var);
                            break;
                        } else if (h13Var == null) {
                            yv5 yv5VarA2 = t74Var4.a();
                            long j2 = a85Var.N0;
                            float f2 = a85Var.O0;
                            placementScope.u(yv5VarA2);
                            yv5VarA2.G0(ms3.d(j2, yv5VarA2.i0), f2, null);
                            break;
                        } else {
                            yv5 yv5VarA3 = t74Var4.a();
                            long j3 = a85Var.N0;
                            float f3 = a85Var.O0;
                            placementScope.u(yv5VarA3);
                            yv5VarA3.G0(ms3.d(j3, yv5VarA3.i0), f3, h13Var);
                            break;
                        }
                }
                return dj9Var;
            }
        };
        this.I0 = new f13(this) { // from class: z75
            public final /* synthetic */ a85 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b3 = b;
                dj9 dj9Var = dj9.a;
                a85 a85Var = this.Y;
                switch (b3) {
                    case 0:
                        a85Var.j0.a().S(a85Var.G0);
                        break;
                    case 1:
                        t74 t74Var2 = a85Var.j0;
                        t74Var2.i = 0;
                        p74 p74Var = t74Var2.a;
                        dr5 dr5VarZ = p74Var.z();
                        Object[] objArr = dr5VarZ.X;
                        int i = dr5VarZ.Z;
                        for (int i2 = 0; i2 < i; i2++) {
                            a85 a85Var2 = ((p74) objArr[i2]).K0.p;
                            a85Var2.l0 = a85Var2.m0;
                            a85Var2.m0 = Integer.MAX_VALUE;
                            a85Var2.y0 = false;
                            if (a85Var2.p0 == n74.Y) {
                                a85Var2.p0 = n74.Z;
                            }
                        }
                        dr5 dr5VarZ2 = p74Var.z();
                        Object[] objArr2 = dr5VarZ2.X;
                        int i3 = dr5VarZ2.Z;
                        for (int i4 = 0; i4 < i3; i4++) {
                            ((p74) objArr2[i4]).K0.p.C0.d = false;
                        }
                        if (a85Var.u().s0) {
                            jq5 jq5Var = (jq5) p74Var.n();
                            int i5 = ((dr5) jq5Var.Y).Z;
                            for (int i6 = 0; i6 < i5; i6++) {
                                ((yv5) ((p74) jq5Var.get(i6)).J0.e).s0 = true;
                            }
                        }
                        a85Var.u().g1().c();
                        if (a85Var.u().s0) {
                            jq5 jq5Var2 = (jq5) p74Var.n();
                            int i7 = ((dr5) jq5Var2.Y).Z;
                            for (int i8 = 0; i8 < i7; i8++) {
                                ((yv5) ((p74) jq5Var2.get(i8)).J0.e).s0 = false;
                            }
                        }
                        dr5 dr5VarZ3 = p74Var.z();
                        Object[] objArr3 = dr5VarZ3.X;
                        int i9 = dr5VarZ3.Z;
                        for (int i10 = 0; i10 < i9; i10++) {
                            p74 p74Var2 = (p74) objArr3[i10];
                            t74 t74Var3 = p74Var2.K0;
                            if (t74Var3.p.l0 != p74Var2.v()) {
                                p74Var.P();
                                p74Var.C();
                                if (p74Var2.v() == Integer.MAX_VALUE) {
                                    if (t74Var3.c || y12.m0(p74Var2)) {
                                        oz4 oz4Var = t74Var3.q;
                                        oz4Var.getClass();
                                        oz4Var.U0(false);
                                    }
                                    t74Var3.p.V0();
                                }
                            }
                        }
                        dr5 dr5VarZ4 = p74Var.z();
                        Object[] objArr4 = dr5VarZ4.X;
                        int i11 = dr5VarZ4.Z;
                        for (int i12 = 0; i12 < i11; i12++) {
                            q74 q74Var = ((p74) objArr4[i12]).K0.p.C0;
                            q74Var.e = q74Var.d;
                        }
                        break;
                    default:
                        t74 t74Var4 = a85Var.j0;
                        yv5 yv5Var = t74Var4.a().A0;
                        td6 placementScope = yv5Var != null ? yv5Var.t0 : ((rg) s74.a(t74Var4.a)).getPlacementScope();
                        h13 h13Var = a85Var.L0;
                        v63 v63Var = a85Var.M0;
                        if (v63Var != null) {
                            yv5 yv5VarA = t74Var4.a();
                            long j = a85Var.N0;
                            float f = a85Var.O0;
                            placementScope.u(yv5VarA);
                            yv5VarA.J0(ms3.d(j, yv5VarA.i0), f, v63Var);
                            break;
                        } else if (h13Var == null) {
                            yv5 yv5VarA2 = t74Var4.a();
                            long j2 = a85Var.N0;
                            float f2 = a85Var.O0;
                            placementScope.u(yv5VarA2);
                            yv5VarA2.G0(ms3.d(j2, yv5VarA2.i0), f2, null);
                            break;
                        } else {
                            yv5 yv5VarA3 = t74Var4.a();
                            long j3 = a85Var.N0;
                            float f3 = a85Var.O0;
                            placementScope.u(yv5VarA3);
                            yv5VarA3.G0(ms3.d(j3, yv5VarA3.i0), f3, h13Var);
                            break;
                        }
                }
                return dj9Var;
            }
        };
        final byte b3 = 2;
        this.P0 = new f13(this) { // from class: z75
            public final /* synthetic */ a85 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b32 = b3;
                dj9 dj9Var = dj9.a;
                a85 a85Var = this.Y;
                switch (b32) {
                    case 0:
                        a85Var.j0.a().S(a85Var.G0);
                        break;
                    case 1:
                        t74 t74Var2 = a85Var.j0;
                        t74Var2.i = 0;
                        p74 p74Var = t74Var2.a;
                        dr5 dr5VarZ = p74Var.z();
                        Object[] objArr = dr5VarZ.X;
                        int i = dr5VarZ.Z;
                        for (int i2 = 0; i2 < i; i2++) {
                            a85 a85Var2 = ((p74) objArr[i2]).K0.p;
                            a85Var2.l0 = a85Var2.m0;
                            a85Var2.m0 = Integer.MAX_VALUE;
                            a85Var2.y0 = false;
                            if (a85Var2.p0 == n74.Y) {
                                a85Var2.p0 = n74.Z;
                            }
                        }
                        dr5 dr5VarZ2 = p74Var.z();
                        Object[] objArr2 = dr5VarZ2.X;
                        int i3 = dr5VarZ2.Z;
                        for (int i4 = 0; i4 < i3; i4++) {
                            ((p74) objArr2[i4]).K0.p.C0.d = false;
                        }
                        if (a85Var.u().s0) {
                            jq5 jq5Var = (jq5) p74Var.n();
                            int i5 = ((dr5) jq5Var.Y).Z;
                            for (int i6 = 0; i6 < i5; i6++) {
                                ((yv5) ((p74) jq5Var.get(i6)).J0.e).s0 = true;
                            }
                        }
                        a85Var.u().g1().c();
                        if (a85Var.u().s0) {
                            jq5 jq5Var2 = (jq5) p74Var.n();
                            int i7 = ((dr5) jq5Var2.Y).Z;
                            for (int i8 = 0; i8 < i7; i8++) {
                                ((yv5) ((p74) jq5Var2.get(i8)).J0.e).s0 = false;
                            }
                        }
                        dr5 dr5VarZ3 = p74Var.z();
                        Object[] objArr3 = dr5VarZ3.X;
                        int i9 = dr5VarZ3.Z;
                        for (int i10 = 0; i10 < i9; i10++) {
                            p74 p74Var2 = (p74) objArr3[i10];
                            t74 t74Var3 = p74Var2.K0;
                            if (t74Var3.p.l0 != p74Var2.v()) {
                                p74Var.P();
                                p74Var.C();
                                if (p74Var2.v() == Integer.MAX_VALUE) {
                                    if (t74Var3.c || y12.m0(p74Var2)) {
                                        oz4 oz4Var = t74Var3.q;
                                        oz4Var.getClass();
                                        oz4Var.U0(false);
                                    }
                                    t74Var3.p.V0();
                                }
                            }
                        }
                        dr5 dr5VarZ4 = p74Var.z();
                        Object[] objArr4 = dr5VarZ4.X;
                        int i11 = dr5VarZ4.Z;
                        for (int i12 = 0; i12 < i11; i12++) {
                            q74 q74Var = ((p74) objArr4[i12]).K0.p.C0;
                            q74Var.e = q74Var.d;
                        }
                        break;
                    default:
                        t74 t74Var4 = a85Var.j0;
                        yv5 yv5Var = t74Var4.a().A0;
                        td6 placementScope = yv5Var != null ? yv5Var.t0 : ((rg) s74.a(t74Var4.a)).getPlacementScope();
                        h13 h13Var = a85Var.L0;
                        v63 v63Var = a85Var.M0;
                        if (v63Var != null) {
                            yv5 yv5VarA = t74Var4.a();
                            long j = a85Var.N0;
                            float f = a85Var.O0;
                            placementScope.u(yv5VarA);
                            yv5VarA.J0(ms3.d(j, yv5VarA.i0), f, v63Var);
                            break;
                        } else if (h13Var == null) {
                            yv5 yv5VarA2 = t74Var4.a();
                            long j2 = a85Var.N0;
                            float f2 = a85Var.O0;
                            placementScope.u(yv5VarA2);
                            yv5VarA2.G0(ms3.d(j2, yv5VarA2.i0), f2, null);
                            break;
                        } else {
                            yv5 yv5VarA3 = t74Var4.a();
                            long j3 = a85Var.N0;
                            float f3 = a85Var.O0;
                            placementScope.u(yv5VarA3);
                            yv5VarA3.G0(ms3.d(j3, yv5VarA3.i0), f3, h13Var);
                            break;
                        }
                }
                return dj9Var;
            }
        };
    }

    @Override // defpackage.ud6
    public final int A0() {
        return this.j0.a().A0();
    }

    @Override // defpackage.x75
    public final int E(int i) {
        t74 t74Var = this.j0;
        if (!y12.m0(t74Var.a)) {
            Y0();
            return t74Var.a().E(i);
        }
        oz4 oz4Var = t74Var.q;
        oz4Var.getClass();
        return oz4Var.E(i);
    }

    @Override // defpackage.vd
    public final int G() {
        return this.m0;
    }

    @Override // defpackage.ud6
    public final void G0(long j, float f, h13 h13Var) throws Throwable {
        e1(j, f, h13Var, null);
    }

    @Override // defpackage.ud6
    public final void J0(long j, float f, v63 v63Var) throws Throwable {
        e1(j, f, null, v63Var);
    }

    @Override // defpackage.x75
    public final int P(int i) {
        t74 t74Var = this.j0;
        if (!y12.m0(t74Var.a)) {
            Y0();
            return t74Var.a().P(i);
        }
        oz4 oz4Var = t74Var.q;
        oz4Var.getClass();
        return oz4Var.P(i);
    }

    public final List Q0() {
        t74 t74Var = this.j0;
        t74Var.a.g0();
        boolean z = this.E0;
        dr5 dr5Var = this.D0;
        if (!z) {
            return dr5Var.f();
        }
        p74 p74Var = t74Var.a;
        dr5 dr5VarZ = p74Var.z();
        Object[] objArr = dr5VarZ.X;
        int i = dr5VarZ.Z;
        for (int i2 = 0; i2 < i; i2++) {
            p74 p74Var2 = (p74) objArr[i2];
            if (dr5Var.Z <= i2) {
                dr5Var.b(p74Var2.K0.p);
            } else {
                a85 a85Var = p74Var2.K0.p;
                Object[] objArr2 = dr5Var.X;
                Object obj = objArr2[i2];
                objArr2[i2] = a85Var;
            }
        }
        dr5Var.l(((dr5) ((jq5) p74Var.n()).Y).Z, dr5Var.Z);
        this.E0 = false;
        return dr5Var.f();
    }

    @Override // defpackage.x75
    public final ud6 S(long j) throws Throwable {
        n74 n74Var;
        t74 t74Var = this.j0;
        p74 p74Var = t74Var.a;
        p74 p74Var2 = t74Var.a;
        n74 n74Var2 = p74Var.G0;
        n74 n74Var3 = n74.Z;
        if (n74Var2 == n74Var3) {
            p74Var.e();
        }
        if (y12.m0(p74Var2)) {
            oz4 oz4Var = t74Var.q;
            oz4Var.getClass();
            oz4Var.n0 = n74Var3;
            oz4Var.S(j);
        }
        p74 p74VarU = p74Var2.u();
        if (p74VarU != null) {
            t74 t74Var2 = p74VarU.K0;
            if (this.p0 != n74Var3 && !p74Var2.I0) {
                gq3.b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int iOrdinal = t74Var2.d.ordinal();
            if (iOrdinal == 0) {
                n74Var = n74.X;
            } else {
                if (iOrdinal != 2) {
                    df5.r("Measurable could be only measured from the parent's measure or layout block. Parents state is ", t74Var2.d);
                    return null;
                }
                n74Var = n74.Y;
            }
            this.p0 = n74Var;
        } else {
            this.p0 = n74Var3;
        }
        f1(j);
        return this;
    }

    public final void U0() {
        boolean z = this.x0;
        this.x0 = true;
        t74 t74Var = this.j0;
        p74 p74Var = t74Var.a;
        go0 go0Var = p74Var.J0;
        if (!z) {
            ((lq3) go0Var.d).M1();
            ((rg) s74.a(p74Var)).getRectManager().g(t74Var.a);
            if (p74Var.q()) {
                p74.W(p74Var, true, 6);
            } else if (p74Var.K0.e) {
                p74.U(p74Var, true, 6);
            }
        }
        yv5 yv5Var = ((lq3) go0Var.d).z0;
        for (yv5 yv5Var2 = (yv5) go0Var.e; !tt3.o0(yv5Var2, yv5Var) && yv5Var2 != null; yv5Var2 = yv5Var2.z0) {
            if (yv5Var2.W0) {
                yv5Var2.I1();
            }
        }
        dr5 dr5VarZ = p74Var.z();
        Object[] objArr = dr5VarZ.X;
        int i = dr5VarZ.Z;
        for (int i2 = 0; i2 < i; i2++) {
            p74 p74Var2 = (p74) objArr[i2];
            if (p74Var2.v() != Integer.MAX_VALUE) {
                p74Var2.K0.p.U0();
                p74.X(p74Var2);
            }
        }
    }

    public final void V0() {
        if (this.x0) {
            this.x0 = false;
            t74 t74Var = this.j0;
            p74 p74Var = t74Var.a;
            p74 p74Var2 = t74Var.a;
            ((rg) s74.a(p74Var)).getRectManager().h(p74Var2);
            go0 go0Var = p74Var2.J0;
            yv5 yv5Var = ((lq3) go0Var.d).z0;
            for (yv5 yv5Var2 = (yv5) go0Var.e; !tt3.o0(yv5Var2, yv5Var) && yv5Var2 != null; yv5Var2 = yv5Var2.z0) {
                yv5Var2.O1();
                yv5Var2.T1();
            }
            dr5 dr5VarZ = p74Var2.z();
            Object[] objArr = dr5VarZ.X;
            int i = dr5VarZ.Z;
            for (int i2 = 0; i2 < i; i2++) {
                ((p74) objArr[i2]).K0.p.V0();
            }
        }
    }

    @Override // defpackage.vd
    public final void X(t0 t0Var) {
        dr5 dr5VarZ = this.j0.a.z();
        Object[] objArr = dr5VarZ.X;
        int i = dr5VarZ.Z;
        for (int i2 = 0; i2 < i; i2++) {
            t0Var.b(((p74) objArr[i2]).K0.p);
        }
    }

    public final void Y0() {
        t74 t74Var = this.j0;
        p74.W(t74Var.a, false, 7);
        p74 p74Var = t74Var.a;
        p74 p74VarU = p74Var.u();
        if (p74VarU == null || p74Var.G0 != n74.Z) {
            return;
        }
        int iOrdinal = p74VarU.K0.d.ordinal();
        p74Var.G0 = iOrdinal != 0 ? iOrdinal != 2 ? p74VarU.G0 : n74.Y : n74.X;
    }

    @Override // defpackage.ud6, defpackage.x75
    public final Object Z() {
        return this.w0;
    }

    public final void Z0() {
        this.K0 = true;
        t74 t74Var = this.j0;
        p74 p74VarU = t74Var.a.u();
        float f = u().K0;
        p74 p74Var = t74Var.a;
        go0 go0Var = p74Var.J0;
        yv5 yv5Var = (yv5) go0Var.e;
        lq3 lq3Var = (lq3) go0Var.d;
        while (yv5Var != lq3Var) {
            yv5Var.getClass();
            j74 j74Var = (j74) yv5Var;
            f += j74Var.K0;
            yv5Var = j74Var.z0;
        }
        if (f != this.J0) {
            this.J0 = f;
            if (p74VarU != null) {
                p74VarU.P();
            }
            if (p74VarU != null) {
                p74VarU.C();
            }
        }
        if (!u().s0) {
            boolean z = this.x0;
            if (!z || this.C0.d()) {
                U0();
            }
            if (z) {
                ((lq3) p74Var.J0.d).M1();
            } else {
                if (p74VarU != null) {
                    p74VarU.C();
                }
                if (this.k0 && p74VarU != null) {
                    p74VarU.V(false);
                }
            }
        }
        if (p74VarU != null) {
            t74 t74Var2 = p74VarU.K0;
            if (!this.k0 && t74Var2.d == l74.Z) {
                if (this.m0 != Integer.MAX_VALUE) {
                    gq3.b("Place was called on a node which was placed already");
                }
                int i = t74Var2.i;
                this.m0 = i;
                t74Var2.i = i + 1;
            }
        } else {
            this.m0 = 0;
        }
        f0();
    }

    public final void a1(long j, float f, h13 h13Var, v63 v63Var) {
        t74 t74Var = this.j0;
        p74 p74Var = t74Var.a;
        p74 p74Var2 = t74Var.a;
        if (p74Var.U0) {
            gq3.a("place is called on a deactivated node");
        }
        t74Var.d = l74.Z;
        this.r0 = j;
        this.u0 = f;
        this.s0 = h13Var;
        this.t0 = v63Var;
        this.K0 = false;
        p46 p46VarA = s74.a(p74Var2);
        if (this.A0 || !this.x0) {
            this.C0.g = false;
            t74Var.f(false);
            this.L0 = h13Var;
            this.N0 = j;
            this.O0 = f;
            this.M0 = v63Var;
            s46 snapshotObserver = ((rg) p46VarA).getSnapshotObserver();
            snapshotObserver.a.c(p74Var2, snapshotObserver.f, this.P0);
        } else {
            yv5 yv5VarA = t74Var.a();
            yv5VarA.R1(ms3.d(j, yv5VarA.i0), f, h13Var, v63Var);
            Z0();
        }
        t74Var.d = l74.i0;
        if (t74Var.a().s0 && (t74Var.k || t74Var.j)) {
            requestLayout();
        }
        this.o0 = true;
    }

    @Override // defpackage.vd
    public final q74 d() {
        return this.C0;
    }

    @Override // defpackage.bn5
    public final void e0(boolean z) {
        t74 t74Var = this.j0;
        if (z != t74Var.a().p0) {
            t74Var.a().p0 = z;
            this.Q0 = true;
        }
    }

    public final void e1(long j, float f, h13 h13Var, v63 v63Var) throws Throwable {
        t74 t74Var = this.j0;
        p74 p74Var = t74Var.a;
        p74 p74Var2 = t74Var.a;
        try {
            this.y0 = true;
            if (!ms3.b(j, this.r0) || h13Var != this.s0 || this.Q0) {
                if (t74Var.k || t74Var.j || this.Q0) {
                    this.A0 = true;
                    this.Q0 = false;
                }
            }
            oz4 oz4Var = t74Var.q;
            if (oz4Var != null) {
                t74 t74Var2 = oz4Var.j0;
                if (oz4Var.v0 == nz4.Z && !y12.m0(t74Var2.a)) {
                    t74Var2.c = true;
                }
            }
            oz4 oz4Var2 = t74Var.q;
            if (oz4Var2 != null && oz4Var2.Q0()) {
                yv5 yv5Var = t74Var.a().A0;
                td6 placementScope = yv5Var != null ? yv5Var.t0 : ((rg) s74.a(p74Var2)).getPlacementScope();
                oz4 oz4Var3 = t74Var.q;
                oz4Var3.getClass();
                p74 p74VarU = p74Var2.u();
                if (p74VarU != null) {
                    p74VarU.K0.h = 0;
                }
                oz4Var3.m0 = Integer.MAX_VALUE;
                placementScope.x(oz4Var3, (int) (j >> 32), (int) (4294967295L & j), 0.0f);
            }
            oz4 oz4Var4 = t74Var.q;
            if (oz4Var4 != null && !oz4Var4.p0) {
                gq3.b("Error: Placement happened before lookahead.");
            }
            a1(j, f, h13Var, v63Var);
        } catch (Throwable th) {
            p74Var.Z(th);
            throw null;
        }
    }

    @Override // defpackage.vd
    public final void f0() {
        boolean zF1;
        this.F0 = true;
        q74 q74Var = this.C0;
        q74Var.h();
        boolean z = this.A0;
        t74 t74Var = this.j0;
        if (z) {
            dr5 dr5VarZ = t74Var.a.z();
            Object[] objArr = dr5VarZ.X;
            int i = dr5VarZ.Z;
            for (int i2 = 0; i2 < i; i2++) {
                p74 p74Var = (p74) objArr[i2];
                boolean zQ = p74Var.q();
                t74 t74Var2 = p74Var.K0;
                if (zQ && p74Var.r() == n74.X) {
                    a85 a85Var = t74Var2.p;
                    qi1 qi1Var = a85Var.n0 ? new qi1(a85Var.h0) : null;
                    if (qi1Var != null) {
                        if (p74Var.G0 == n74.Z) {
                            p74Var.e();
                        }
                        zF1 = t74Var2.p.f1(qi1Var.a);
                    } else {
                        zF1 = false;
                    }
                    if (zF1) {
                        p74.W(t74Var.a, false, 7);
                    }
                }
            }
        }
        if (this.B0 || (!this.q0 && !u().s0 && this.A0)) {
            this.A0 = false;
            l74 l74Var = t74Var.d;
            t74Var.d = l74.Z;
            t74Var.g(false);
            p74 p74Var2 = t74Var.a;
            s46 snapshotObserver = ((rg) s74.a(p74Var2)).getSnapshotObserver();
            snapshotObserver.a.c(p74Var2, snapshotObserver.e, this.I0);
            t74Var.d = l74Var;
            this.B0 = false;
        }
        if (q74Var.d) {
            q74Var.e = true;
        }
        if (q74Var.b && q74Var.e()) {
            q74Var.g();
        }
        this.F0 = false;
    }

    public final boolean f1(long j) throws Throwable {
        t74 t74Var = this.j0;
        p74 p74Var = t74Var.a;
        p74 p74Var2 = t74Var.a;
        try {
            if (p74Var.U0) {
                gq3.a("measure is called on a deactivated node");
            }
            p46 p46VarA = s74.a(p74Var2);
            p74 p74VarU = p74Var2.u();
            boolean z = true;
            p74Var2.I0 = p74Var2.I0 || (p74VarU != null && p74VarU.I0);
            if (!p74Var2.q() && qi1.b(this.h0, j)) {
                ((rg) p46VarA).g(p74Var2, false);
                p74Var2.Y();
                return false;
            }
            this.C0.f = false;
            dr5 dr5VarZ = p74Var2.z();
            Object[] objArr = dr5VarZ.X;
            int i = dr5VarZ.Z;
            for (int i2 = 0; i2 < i; i2++) {
                ((p74) objArr[i2]).K0.p.C0.c = false;
            }
            this.n0 = true;
            long j2 = t74Var.a().Z;
            O0(j);
            l74 l74Var = t74Var.d;
            l74 l74Var2 = l74.i0;
            if (l74Var != l74Var2) {
                gq3.b("layout state is not idle before measure starts");
            }
            this.G0 = j;
            l74 l74Var3 = l74.X;
            t74Var.d = l74Var3;
            this.z0 = false;
            s46 snapshotObserver = ((rg) s74.a(p74Var2)).getSnapshotObserver();
            snapshotObserver.a.c(p74Var2, snapshotObserver.c, this.H0);
            if (t74Var.d == l74Var3) {
                this.A0 = true;
                this.B0 = true;
                t74Var.d = l74Var2;
            }
            if (us3.a(t74Var.a().Z, j2) && t74Var.a().X == this.X && t74Var.a().Y == this.Y) {
                z = false;
            }
            K0((t74Var.a().Y & 4294967295L) | (t74Var.a().X << 32));
            return z;
        } catch (Throwable th) {
            p74Var.Z(th);
            throw null;
        }
    }

    public final void g1() {
        t74 t74Var = this.j0;
        p74 p74Var = t74Var.a;
        p74 p74Var2 = t74Var.a;
        if (!p74Var.I() || t74Var.l <= 0) {
            return;
        }
        t74 t74Var2 = p74Var2.K0;
        if ((t74Var2.j || t74Var2.k) && !t74Var2.p.A0) {
            p74Var2.V(false);
        }
        dr5 dr5VarZ = p74Var2.z();
        Object[] objArr = dr5VarZ.X;
        int i = dr5VarZ.Z;
        for (int i2 = 0; i2 < i; i2++) {
            ((p74) objArr[i2]).K0.p.g1();
        }
    }

    @Override // defpackage.x75
    public final int j(int i) {
        t74 t74Var = this.j0;
        if (!y12.m0(t74Var.a)) {
            Y0();
            return t74Var.a().j(i);
        }
        oz4 oz4Var = t74Var.q;
        oz4Var.getClass();
        return oz4Var.j(i);
    }

    @Override // defpackage.vd
    public final void r0() {
        p74.W(this.j0.a, false, 7);
    }

    @Override // defpackage.vd
    public final void requestLayout() {
        this.j0.a.V(false);
    }

    @Override // defpackage.x75
    public final int s0(int i) {
        t74 t74Var = this.j0;
        if (!y12.m0(t74Var.a)) {
            Y0();
            return t74Var.a().s0(i);
        }
        oz4 oz4Var = t74Var.q;
        oz4Var.getClass();
        return oz4Var.s0(i);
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
        l74 l74Var2 = l74.X;
        q74 q74Var = this.C0;
        if (l74Var == l74Var2) {
            q74Var.c = true;
        } else {
            p74 p74VarU2 = t74Var.a.u();
            if ((p74VarU2 != null ? p74VarU2.K0.d : null) == l74.Z) {
                q74Var.d = true;
            }
        }
        this.q0 = true;
        int iU0 = t74Var.a().u0(rdVar);
        this.q0 = false;
        return iU0;
    }

    @Override // defpackage.ud6
    public final int x0() {
        return this.j0.a().x0();
    }

    @Override // defpackage.vd
    public final vd y() {
        t74 t74Var;
        p74 p74VarU = this.j0.a.u();
        if (p74VarU == null || (t74Var = p74VarU.K0) == null) {
            return null;
        }
        return t74Var.p;
    }
}
