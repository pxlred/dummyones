package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rr7 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ tr7 l0;
    public final /* synthetic */ String m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rr7(tr7 tr7Var, String str, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = tr7Var;
        this.m0 = str;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((rr7) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        String str = this.m0;
        tr7 tr7Var = this.l0;
        switch (b) {
            case 0:
                rr7 rr7Var = new rr7(tr7Var, str, ek1Var, (byte) 0);
                rr7Var.k0 = obj;
                return rr7Var;
            default:
                rr7 rr7Var2 = new rr7(tr7Var, str, ek1Var, (byte) 1);
                rr7Var2.k0 = obj;
                return rr7Var2;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        String str = this.m0;
        tr7 tr7Var = this.l0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                boolean z = this.j0;
                try {
                    if (!z) {
                        x32.R(obj);
                        lr7 lr7VarZ = tr7Var.b.a().z();
                        this.k0 = null;
                        this.j0 = true;
                        Object objV = sd0.V(this, new sj6(str, (byte) 23), lr7VarZ.a, false, true);
                        if (objV != jm1Var) {
                            objV = dj9Var;
                        }
                        if (objV == jm1Var) {
                        }
                    } else if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        x32.R(obj);
                    }
                } catch (Throwable unused) {
                }
                break;
            default:
                boolean z2 = this.j0;
                try {
                    if (!z2) {
                        x32.R(obj);
                        lr7 lr7VarZ2 = tr7Var.b.a().z();
                        wr7 wr7Var = new wr7(str, System.currentTimeMillis());
                        this.k0 = null;
                        this.j0 = true;
                        Object objV2 = sd0.V(this, new y97(lr7VarZ2, wr7Var, (byte) 11), lr7VarZ2.a, false, true);
                        if (objV2 != jm1Var) {
                            objV2 = dj9Var;
                        }
                        if (objV2 == jm1Var) {
                        }
                    } else if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        x32.R(obj);
                    }
                } catch (Throwable unused2) {
                }
                break;
        }
        return dj9Var;
    }
}
