package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ff8 implements ks2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ zq5 Y;

    public /* synthetic */ ff8(zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = zq5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(int i, ek1 ek1Var) {
        uy9 uy9Var;
        if (ek1Var instanceof uy9) {
            uy9Var = (uy9) ek1Var;
            int i2 = uy9Var.k0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                uy9Var.k0 = i2 - Integer.MIN_VALUE;
            } else {
                uy9Var = new uy9(this, ek1Var);
            }
        }
        Object obj = uy9Var.i0;
        int i3 = uy9Var.k0;
        if (i3 == 0) {
            x32.R(obj);
            uy9Var.h0 = i;
            uy9Var.k0 = 1;
            Object objZ0 = s38.z0(90L, uy9Var);
            jm1 jm1Var = jm1.X;
            if (objZ0 == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = uy9Var.h0;
            x32.R(obj);
        }
        ((h13) this.Y.getValue()).b(new Integer(i));
        return dj9.a;
    }

    @Override // defpackage.ks2
    public final Object h(Object obj, ek1 ek1Var) {
        switch (this.X) {
            case 0:
                if (!((Boolean) obj).booleanValue()) {
                    this.Y.setValue(Boolean.TRUE);
                }
                return dj9.a;
            default:
                return a(((Number) obj).intValue(), ek1Var);
        }
    }
}
