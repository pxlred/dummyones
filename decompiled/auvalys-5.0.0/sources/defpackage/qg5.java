package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qg5 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ h13 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qg5(h13 h13Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = h13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((qg5) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        h13 h13Var = this.k0;
        switch (b) {
            case 0:
                return new qg5(h13Var, ek1Var, (byte) 0);
            case 1:
                return new qg5(h13Var, ek1Var, (byte) 1);
            case 2:
                return new qg5(h13Var, ek1Var, (byte) 2);
            case 3:
                return new qg5(h13Var, ek1Var, (byte) 3);
            case 4:
                return new qg5(h13Var, ek1Var, (byte) 4);
            case 5:
                return new qg5(h13Var, ek1Var, (byte) 5);
            case 6:
                return new qg5(h13Var, ek1Var, (byte) 6);
            default:
                return new qg5(h13Var, ek1Var, (byte) 7);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        h13 h13Var = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    this.j0 = true;
                    Object objB = h13Var.b(this);
                    return objB == jm1Var ? jm1Var : objB;
                }
                if (z) {
                    x32.R(obj);
                    return obj;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    this.j0 = true;
                    Object objB2 = h13Var.b(this);
                    return objB2 == jm1Var ? jm1Var : objB2;
                }
                if (z2) {
                    x32.R(obj);
                    return obj;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    this.j0 = true;
                    Object objB3 = h13Var.b(this);
                    return objB3 == jm1Var ? jm1Var : objB3;
                }
                if (z3) {
                    x32.R(obj);
                    return obj;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    this.j0 = true;
                    Object objB4 = h13Var.b(this);
                    return objB4 == jm1Var ? jm1Var : objB4;
                }
                if (z4) {
                    x32.R(obj);
                    return obj;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    this.j0 = true;
                    Object objB5 = h13Var.b(this);
                    return objB5 == jm1Var ? jm1Var : objB5;
                }
                if (z5) {
                    x32.R(obj);
                    return obj;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    this.j0 = true;
                    Object objB6 = h13Var.b(this);
                    return objB6 == jm1Var ? jm1Var : objB6;
                }
                if (z6) {
                    x32.R(obj);
                    return obj;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                boolean z7 = this.j0;
                if (!z7) {
                    x32.R(obj);
                    this.j0 = true;
                    if (h13Var.b(this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z7) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            default:
                boolean z8 = this.j0;
                if (!z8) {
                    x32.R(obj);
                    this.j0 = true;
                    Object objB7 = h13Var.b(this);
                    return objB7 == jm1Var ? jm1Var : objB7;
                }
                if (z8) {
                    x32.R(obj);
                    return obj;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
