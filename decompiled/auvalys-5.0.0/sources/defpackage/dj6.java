package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dj6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ ej6 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dj6(ej6 ej6Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = ej6Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((dj6) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        ej6 ej6Var = this.k0;
        switch (b) {
            case 0:
                return new dj6(ej6Var, ek1Var, (byte) 0);
            case 1:
                return new dj6(ej6Var, ek1Var, (byte) 1);
            case 2:
                return new dj6(ej6Var, ek1Var, (byte) 2);
            default:
                return new dj6(ej6Var, ek1Var, (byte) 3);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        ej6 ej6Var = this.k0;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    this.j0 = true;
                    if (s38.z0(300L, this) == jm1Var) {
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                e86 e86Var = ej6Var.d;
                Boolean bool = Boolean.FALSE;
                e86Var.setValue(bool);
                ej6Var.c.setValue(bool);
                break;
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    this.j0 = true;
                    if (s38.z0(60L, this) == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                yi8 yi8Var = ej6Var.w;
                if (yi8Var != null) {
                    yi8Var.j(null);
                }
                z43.a.setValue(Boolean.TRUE);
                break;
            case 2:
                um umVar = ej6Var.b;
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    this.j0 = true;
                    if (s38.z0(1500L, this) == jm1Var) {
                        break;
                    }
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                if (((Number) umVar.e()).floatValue() <= 0.001f && !umVar.f()) {
                    ej6Var.c.setValue(Boolean.FALSE);
                    yi8 yi8Var2 = ej6Var.x;
                    if (yi8Var2 != null) {
                        yi8Var2.j(null);
                    }
                    ej6Var.h();
                    break;
                }
                break;
            default:
                um umVar2 = ej6Var.b;
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    this.j0 = true;
                    if (s38.z0(200L, this) == jm1Var) {
                        break;
                    }
                } else if (!z4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                if (((Number) umVar2.e()).floatValue() <= 0.001f && !umVar2.f()) {
                    z43.a.setValue(Boolean.FALSE);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
