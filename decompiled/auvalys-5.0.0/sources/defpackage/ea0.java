package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ea0 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ int k0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea0(xz1 xz1Var, ek1 ek1Var, int i) {
        super(2, ek1Var);
        this.i0 = (byte) 1;
        this.l0 = xz1Var;
        this.k0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((ea0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((ea0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((ea0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((ea0) o((ek1) obj2, (kq7) obj)).q(dj9Var);
            default:
                return ((ea0) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        int i = this.k0;
        Object obj2 = this.l0;
        switch (b) {
            case 0:
                return new ea0((byte) 0, i, ek1Var, (fa0) obj2);
            case 1:
                return new ea0((xz1) obj2, ek1Var, i);
            case 2:
                return new ea0((byte) 2, i, ek1Var, (hb4) obj2);
            case 3:
                return new ea0((byte) 3, i, ek1Var, (v66) obj2);
            default:
                return new ea0((byte) 4, i, ek1Var, (wb4) obj2);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        int i = this.k0;
        Object obj2 = this.l0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                fa0 fa0Var = (fa0) obj2;
                boolean z = this.j0;
                if (z) {
                    if (z) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                float fH = fa0Var.B0.h();
                um umVarA = rr5.a(fH);
                float f = 1.0f + fH;
                Float f2 = new Float(fH);
                Float f3 = new Float(f);
                h13 h13Var = mj7.n.a;
                wo woVar = (wo) h13Var.b(f2);
                if (woVar == null) {
                    woVar = umVarA.i;
                }
                wo woVar2 = (wo) h13Var.b(f3);
                if (woVar2 == null) {
                    woVar2 = umVarA.j;
                }
                int iB = woVar.b();
                for (int i2 = 0; i2 < iB; i2++) {
                    if (woVar.a(i2) > woVar2.a(i2)) {
                        st6.b("Lower bound must be no greater than upper bound on *all* dimensions. The provided lower bound: " + woVar + " is greater than upper bound " + woVar2 + " on index " + i2);
                    }
                }
                umVarA.k = woVar;
                umVarA.l = woVar2;
                if (!umVarA.f()) {
                    Object objC = umVarA.c(umVarA.e());
                    if (!tt3.o0(objC, umVarA.e())) {
                        umVarA.d.Y.setValue(objC);
                    }
                }
                Float f4 = new Float(f);
                tp3 tp3VarJ = rw.J(rw.h0(i, 0, ec2.c, 2), ve7.X, 0L, 4);
                t0 t0Var = new t0(fa0Var, (byte) 11);
                this.j0 = true;
                return um.b(umVarA, f4, tp3VarJ, null, t0Var, this, 4) == jm1Var ? jm1Var : dj9Var;
            case 1:
                boolean z2 = this.j0;
                if (z2) {
                    if (z2) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                pz1 pz1VarD = ((xz1) obj2).j().d(i);
                this.j0 = true;
                Object objG = ((ed1) pz1VarD).g(this);
                return objG == jm1Var ? jm1Var : objG;
            case 2:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    bb4 bb4Var = ((hb4) obj2).t0;
                    this.j0 = true;
                    return bb4Var.c(i, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z3) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                v66 v66Var = (v66) obj2;
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    this.j0 = true;
                    if (v66Var.i(this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                v66Var.u(0.0f, v66Var.j(i), true);
                return dj9Var;
            default:
                boolean z5 = this.j0;
                if (z5) {
                    if (z5) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                wb4 wb4Var = (wb4) obj2;
                int i3 = i - 1;
                int i4 = i3 >= 0 ? i3 : 0;
                this.j0 = true;
                return wb4.l(wb4Var, i4, this) == jm1Var ? jm1Var : dj9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ea0(byte b, int i, ek1 ek1Var, Object obj) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.k0 = i;
    }
}
