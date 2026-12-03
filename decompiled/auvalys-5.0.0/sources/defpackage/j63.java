package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j63 {
    public final or5 a = new or5();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fk1 fk1Var) {
        i63 i63Var;
        or5 or5Var;
        if (fk1Var instanceof i63) {
            i63Var = (i63) fk1Var;
            int i = i63Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                i63Var.k0 = i - Integer.MIN_VALUE;
            } else {
                i63Var = new i63(this, fk1Var);
            }
        }
        Object obj = i63Var.i0;
        int i2 = i63Var.k0;
        if (i2 == 0) {
            x32.R(obj);
            or5Var = this.a;
            i63Var.h0 = or5Var;
            i63Var.k0 = 1;
            Object objD = or5Var.d(i63Var);
            jm1 jm1Var = jm1.X;
            if (objD == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            or5Var = i63Var.h0;
            x32.R(obj);
        }
        return new pr5(or5Var);
    }
}
