package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tf4 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ h13 l0;
    public final /* synthetic */ zq5 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tf4(h13 h13Var, zq5 zq5Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = h13Var;
        this.m0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((tf4) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        zq5 zq5Var = this.m0;
        h13 h13Var = this.l0;
        switch (b) {
            case 0:
                tf4 tf4Var = new tf4(h13Var, zq5Var, ek1Var, (byte) 0);
                tf4Var.k0 = obj;
                return tf4Var;
            default:
                tf4 tf4Var2 = new tf4(h13Var, zq5Var, ek1Var, (byte) 1);
                tf4Var2.k0 = obj;
                return tf4Var2;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.m0;
        h13 h13Var = this.l0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                try {
                    if (!z) {
                        x32.R(obj);
                        this.k0 = null;
                        this.j0 = true;
                        if (h13Var.b(this) == jm1Var) {
                            break;
                        }
                    } else if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        x32.R(obj);
                    }
                } catch (Throwable unused) {
                }
                zq5Var.setValue(Boolean.FALSE);
                break;
            default:
                boolean z2 = this.j0;
                try {
                    if (!z2) {
                        x32.R(obj);
                        this.k0 = null;
                        this.j0 = true;
                        if (h13Var.b(this) == jm1Var) {
                            break;
                        }
                    } else if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        x32.R(obj);
                    }
                } catch (Throwable unused2) {
                }
                zq5Var.setValue(Boolean.FALSE);
                break;
        }
        return dj9Var;
    }
}
