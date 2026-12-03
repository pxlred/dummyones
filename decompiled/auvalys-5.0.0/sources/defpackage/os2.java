package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class os2 implements ks2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ gw6 Y;

    public /* synthetic */ os2(gw6 gw6Var, byte b) {
        this.X = b;
        this.Y = gw6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    @Override // defpackage.ks2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Object obj, ek1 ek1Var) {
        ns2 ns2Var;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        gw6 gw6Var = this.Y;
        switch (b) {
            case 0:
                if (ek1Var instanceof ns2) {
                    ns2Var = (ns2) ek1Var;
                    int i = ns2Var.j0;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        ns2Var.j0 = i - Integer.MIN_VALUE;
                    } else {
                        ns2Var = new ns2(this, ek1Var);
                    }
                }
                Object obj2 = ns2Var.h0;
                int i2 = ns2Var.j0;
                if (i2 != 0) {
                    if (i2 == 1) {
                        x32.R(obj2);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj2);
                if (obj == null) {
                    obj = sd0.k;
                }
                ns2Var.j0 = 1;
                return gw6Var.i0.a(ns2Var, obj) == jm1Var ? jm1Var : dj9Var;
            default:
                Object objA = gw6Var.i0.a(ek1Var, (t45) obj);
                return objA == jm1Var ? objA : dj9Var;
        }
    }
}
