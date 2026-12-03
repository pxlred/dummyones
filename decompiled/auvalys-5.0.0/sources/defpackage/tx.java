package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tx {
    public static final tx a = new tx();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(p77 p77Var, yk3 yk3Var, fk1 fk1Var) {
        sx sxVar;
        if (fk1Var instanceof sx) {
            sxVar = (sx) fk1Var;
            int i = sxVar.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                sxVar.k0 = i - Integer.MIN_VALUE;
            } else {
                sxVar = new sx(this, fk1Var);
            }
        }
        Object objB = sxVar.i0;
        int i2 = sxVar.k0;
        if (i2 == 0) {
            x32.R(objB);
            sxVar.h0 = yk3Var;
            sxVar.k0 = 1;
            objB = p77Var.b(yk3Var, sxVar);
            Object obj = jm1.X;
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yk3Var = sxVar.h0;
            x32.R(objB);
        }
        cl3 cl3Var = (cl3) objB;
        if (cl3Var instanceof lr8) {
            lr8 lr8Var = (lr8) cl3Var;
            return new ox(t32.l(lr8Var.a, yk3Var.a), lr8Var);
        }
        if (!(cl3Var instanceof pi2)) {
            k91.d();
            return null;
        }
        pi2 pi2Var = (pi2) cl3Var;
        ti3 ti3Var = pi2Var.a;
        return new mx(ti3Var != null ? t32.l(ti3Var, yk3Var.a) : null, pi2Var);
    }
}
