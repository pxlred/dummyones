package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oa1 implements ks2 {
    public final /* synthetic */ hg0 X;
    public final /* synthetic */ int Y;

    public oa1(hg0 hg0Var, int i) {
        this.X = hg0Var;
        this.Y = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        if (defpackage.ur8.i(r0) == r4) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.ks2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Object obj, ek1 ek1Var) {
        na1 na1Var;
        if (ek1Var instanceof na1) {
            na1Var = (na1) ek1Var;
            int i = na1Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                na1Var.j0 = i - Integer.MIN_VALUE;
            } else {
                na1Var = new na1(this, ek1Var);
            }
        }
        Object obj2 = na1Var.h0;
        int i2 = na1Var.j0;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj2);
            xo3 xo3Var = new xo3(this.Y, obj);
            na1Var.j0 = 1;
            if (this.X.a(na1Var, xo3Var) != jm1Var) {
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(obj2);
                return dj9.a;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj2);
        na1Var.j0 = 2;
    }
}
