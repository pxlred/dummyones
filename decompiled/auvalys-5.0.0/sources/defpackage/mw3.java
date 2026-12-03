package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mw3 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ boolean k0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mw3(Object obj, boolean z, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.k0 = z;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((mw3) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        boolean z = this.k0;
        Object obj2 = this.l0;
        switch (b) {
            case 0:
                return new mw3((fc5) obj2, z, ek1Var, (byte) 0);
            default:
                return new mw3((b69) obj2, z, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        e31 e31Var;
        byte b = this.i0;
        boolean z = this.k0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.l0;
        cp cpVarF = null;
        switch (b) {
            case 0:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    bq bqVar = sw3.b;
                    if (bqVar == null) {
                        tt3.N0("graph");
                        throw null;
                    }
                    uv0 uv0VarN = k35.i.w(bqVar).n((fc5) obj2, z);
                    a7 a7Var = a7.j0;
                    this.j0 = true;
                    if (uv0VarN.a(a7Var, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9Var;
            default:
                b69 b69Var = (b69) obj2;
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    if (!q79.c(b69Var.l().b)) {
                        cpVarF = jp8.f(b69Var.l());
                        if (z) {
                            int iE = q79.e(b69Var.l().b);
                            b69Var.c.b(b69.b(b69Var.l().a, or8.a(iE, iE)));
                            b69Var.r(o83.X);
                        }
                    }
                    if (cpVarF != null && (e31Var = b69Var.g) != null) {
                        x21 x21VarI0 = y06.i0(cpVarF);
                        this.j0 = true;
                        ((bg) e31Var).a(x21VarI0);
                        if (dj9Var == jm1Var) {
                            return jm1Var;
                        }
                    }
                } else {
                    if (!z3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9Var;
        }
    }
}
