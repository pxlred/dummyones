package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class an implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ fj6 Y;

    public /* synthetic */ an(fj6 fj6Var, byte b) {
        this.X = b;
        this.Y = fj6Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        fj6 fj6Var = this.Y;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) fj6Var.b.getValue();
                bool.getClass();
                return bool;
            case 1:
                return Boolean.valueOf(((Number) fj6Var.a.a()).floatValue() < 0.9f);
            case 2:
                if (((Boolean) fj6Var.b.getValue()).booleanValue() && !((Boolean) fj6Var.c.getValue()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                Boolean bool2 = (Boolean) fj6Var.c.getValue();
                bool2.getClass();
                return bool2;
        }
    }
}
