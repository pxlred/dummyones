package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r05 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ u45 k0;
    public final /* synthetic */ v05 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r05(v05 v05Var, u45 u45Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 2;
        this.l0 = v05Var;
        this.k0 = u45Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((r05) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new r05(this.k0, this.l0, ek1Var, (byte) 0);
            case 1:
                return new r05(this.k0, this.l0, ek1Var, (byte) 1);
            default:
                return new r05(this.l0, this.k0, ek1Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        v05 v05Var = this.l0;
        u45 u45Var = this.k0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    zc7 zc7Var = new zc7();
                    zc7Var.X = u45Var.c.h();
                    m6 m6VarO = m52.O(new il1(u45Var, (byte) 23));
                    dk0 dk0Var = new dk0(zc7Var, v05Var, (byte) 11);
                    this.j0 = true;
                    if (m6VarO.a(dk0Var, this) == jm1Var) {
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    vc7 vc7Var = new vc7();
                    vc7Var.X = true;
                    zc7 zc7Var2 = new zc7();
                    u45 u45Var2 = this.k0;
                    zc7Var2.X = u45Var2.c.h();
                    v05 v05Var2 = this.l0;
                    m6 m6VarO2 = m52.O(new p05((byte) 1, v05Var2, u45Var2));
                    aw0 aw0Var = new aw0(v05Var2, u45Var2, vc7Var, zc7Var2, (byte) 4);
                    this.j0 = true;
                    if (m6VarO2.a(aw0Var, this) == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
            default:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    if (v05Var.f() && v05Var.h) {
                        this.j0 = true;
                        if (s38.z0(8000L, this) == jm1Var) {
                            break;
                        }
                    }
                    break;
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                if (v05Var.i().isEmpty() && !v05Var.M) {
                    v05Var.k(false);
                    v05Var.a(u45Var.a.h(), true);
                    v05Var.o.a(u45Var.d, v05Var.l());
                    u45Var.a(u45Var.d);
                }
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r05(u45 u45Var, v05 v05Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = u45Var;
        this.l0 = v05Var;
    }
}
