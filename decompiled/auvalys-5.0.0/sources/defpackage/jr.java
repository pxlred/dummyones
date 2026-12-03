package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jr extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ th6 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jr(th6 th6Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = th6Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Throwable {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((jr) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return ((jr) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new jr(this.k0, ek1Var, (byte) 0);
            case 1:
                return new jr(this.k0, ek1Var, (byte) 1);
            case 2:
                return new jr(this.k0, ek1Var, (byte) 2);
            default:
                return new jr(this.k0, ek1Var, (byte) 3);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws Throwable {
        byte b = this.i0;
        int i = 2;
        th6 th6Var = this.k0;
        jm1 jm1Var = jm1.X;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (z) {
                    if (z) {
                        throw wl1.d(obj);
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                th6Var.getClass();
                w67 w67Var = yf6.f;
                a7 a7Var = a7.Z;
                this.j0 = true;
                w67Var.X.a(a7Var, this);
                return jm1Var;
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
                m6 m6VarO = m52.O(new gr(th6Var, (byte) 14));
                i9 i9Var = new i9(i, ek1Var, (byte) 7);
                this.j0 = true;
                Object objV = y12.V(m6VarO, i9Var, this);
                return objV == jm1Var ? jm1Var : objV;
            case 2:
                boolean z3 = this.j0;
                if (z3) {
                    if (z3) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                p41 p41Var = new p41(m52.O(new gr(th6Var, (byte) 15)), (byte) 2);
                this.j0 = true;
                Object objU = y12.U(p41Var, this);
                return objU == jm1Var ? jm1Var : objU;
            default:
                boolean z4 = this.j0;
                if (z4) {
                    if (z4) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                p41 p41Var2 = new p41(m52.O(new gr(th6Var, (byte) 18)), (byte) 2);
                this.j0 = true;
                Object objU2 = y12.U(p41Var2, this);
                return objU2 == jm1Var ? jm1Var : objU2;
        }
    }
}
