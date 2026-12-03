package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f47 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ s47 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f47(s47 s47Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = s47Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((f47) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new f47(this.k0, ek1Var, (byte) 0);
            case 1:
                return new f47(this.k0, ek1Var, (byte) 1);
            case 2:
                return new f47(this.k0, ek1Var, (byte) 2);
            default:
                return new f47(this.k0, ek1Var, (byte) 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        boolean z = false;
        Object[] objArr = 0;
        boolean z2 = false;
        dj9 dj9Var = dj9.a;
        s47 s47Var = this.k0;
        jm1 jm1Var = jm1.X;
        byte b2 = 1;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    this.j0 = true;
                    if (s38.z0(1500L, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return (((Number) s47Var.a.e()).floatValue() > 0.001f || s47Var.a.f()) ? dj9Var : dj9Var;
            case 1:
                boolean z4 = this.j0;
                try {
                    if (!z4) {
                        x32.R(obj);
                        this.j0 = true;
                        s47Var.getClass();
                        obj = k02.u(this, new p47(s47Var, ek1Var, b2));
                        if (obj == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z4) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    return dj9Var;
                } finally {
                    s47Var.d(false);
                }
            case 2:
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    this.j0 = true;
                    s47Var.getClass();
                    return k02.u(this, new p47(s47Var, ek1Var, b2)) == jm1Var ? jm1Var : dj9Var;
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
                    s47Var.getClass();
                    return k02.u(this, new p47(s47Var, ek1Var, objArr == true ? 1 : 0)) == jm1Var ? jm1Var : dj9Var;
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
