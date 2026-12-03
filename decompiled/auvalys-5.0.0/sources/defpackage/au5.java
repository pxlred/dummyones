package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class au5 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ h13 Z;

    public /* synthetic */ au5(h13 h13Var, boolean z) {
        this.X = (byte) 2;
        this.Y = z;
        this.Z = h13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        h13 h13Var = this.Z;
        boolean z = this.Y;
        dj9 dj9Var = dj9.a;
        lf1 lf1Var = (lf1) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                cu5.a(z ? 1 : 0, h13Var, lf1Var, o42.t0(7));
                break;
            case 1:
                num.getClass();
                cu5.a(z ? 1 : 0, h13Var, lf1Var, o42.t0(7));
                break;
            case 2:
                int iIntValue = num.intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    rw.c(this.Y, this.Z, false, null, b33Var, 0, 12);
                    break;
                }
            default:
                num.getClass();
                ps7.t(z, h13Var, lf1Var, o42.t0(1));
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ au5(int i, h13 h13Var, int i2, byte b) {
        this.X = b;
        this.Y = i;
        this.Z = h13Var;
    }

    public /* synthetic */ au5(boolean z, h13 h13Var, int i) {
        this.X = (byte) 3;
        this.Y = z;
        this.Z = h13Var;
    }
}
