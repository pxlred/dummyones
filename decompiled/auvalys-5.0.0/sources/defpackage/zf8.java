package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zf8 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ ig8 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zf8(ig8 ig8Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = ig8Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((zf8) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        ig8 ig8Var = this.k0;
        switch (b) {
            case 0:
                return new zf8(ig8Var, ek1Var, (byte) 0);
            case 1:
                return new zf8(ig8Var, ek1Var, (byte) 1);
            default:
                return new zf8(ig8Var, ek1Var, (byte) 2);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        ig8 ig8Var = this.k0;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    this.j0 = true;
                    return ig8Var.e(this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.j0;
                if (z2) {
                    if (z2) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                ew5 ew5Var = ew5.Y;
                zf8 zf8Var = new zf8(ig8Var, ek1Var, (byte) 0);
                this.j0 = true;
                return rr5.x0(ew5Var, zf8Var, this) == jm1Var ? jm1Var : dj9Var;
            default:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    ai8 ai8Var = ig8Var.a;
                    this.j0 = true;
                    obj = ai8Var.a(this);
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                if (((String) obj) == null) {
                    return dj9Var;
                }
                ig8Var.h();
                return dj9Var;
        }
    }
}
