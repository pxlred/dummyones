package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u37 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ s47 k0;
    public final /* synthetic */ float l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u37(s47 s47Var, float f, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = s47Var;
        this.l0 = f;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((u37) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new u37(this.k0, this.l0, ek1Var, (byte) 0);
            case 1:
                return new u37(this.k0, this.l0, ek1Var, (byte) 1);
            case 2:
                return new u37(this.k0, this.l0, ek1Var, (byte) 2);
            case 3:
                return new u37(this.k0, this.l0, ek1Var, (byte) 3);
            case 4:
                return new u37(this.k0, this.l0, ek1Var, (byte) 4);
            default:
                return new u37(this.k0, this.l0, ek1Var, (byte) 5);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        float f = this.l0;
        s47 s47Var = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    this.j0 = true;
                    return s47Var.c(f, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    this.j0 = true;
                    return s47Var.a(-f, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z2) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.j0;
                try {
                    if (!z3) {
                        x32.R(obj);
                        float f2 = -f;
                        this.j0 = true;
                        if (s47Var.c(f2, this) == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z3) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    return dj9Var;
                } finally {
                    s47Var.d(false);
                }
            case 3:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    this.j0 = true;
                    return s47Var.a(-f, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z4) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    this.j0 = true;
                    return s47Var.c(-f, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z5) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    this.j0 = true;
                    return s47Var.a(-f, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z6) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
