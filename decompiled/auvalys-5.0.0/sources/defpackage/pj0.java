package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pj0 extends uv0 {
    public final v13 i0;

    public pj0(v13 v13Var, zl1 zl1Var, int i, xf0 xf0Var) {
        super(v13Var, zl1Var, i, xf0Var);
        this.i0 = v13Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.uv0, defpackage.tv0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(gw6 gw6Var, ek1 ek1Var) {
        oj0 oj0Var;
        if (ek1Var instanceof oj0) {
            oj0Var = (oj0) ek1Var;
            int i = oj0Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                oj0Var.k0 = i - Integer.MIN_VALUE;
            } else {
                oj0Var = new oj0(this, (fk1) ek1Var);
            }
        }
        Object obj = oj0Var.i0;
        int i2 = oj0Var.k0;
        if (i2 == 0) {
            x32.R(obj);
            oj0Var.h0 = gw6Var;
            oj0Var.k0 = 1;
            Object objE = super.e(gw6Var, oj0Var);
            Object obj2 = jm1.X;
            if (objE == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            gw6Var = oj0Var.h0;
            x32.R(obj);
        }
        if (gw6Var.i0.A()) {
            return dj9.a;
        }
        qi0.p("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
        return null;
    }

    @Override // defpackage.uv0, defpackage.tv0
    public final tv0 f(zl1 zl1Var, int i, xf0 xf0Var) {
        return new pj0(this.i0, zl1Var, i, xf0Var);
    }
}
