package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class sb1 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ sp5 Y;
    public final /* synthetic */ zq5 Z;

    public /* synthetic */ sb1(sp5 sp5Var, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = sp5Var;
        this.Z = zq5Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Z;
        sp5 sp5Var = this.Y;
        switch (b) {
            case 0:
                if (!b14.a()) {
                    if (sp5Var instanceof oc9) {
                        zq5Var.setValue(Boolean.TRUE);
                        break;
                    }
                } else {
                    b14.b(sp5Var);
                    break;
                }
                break;
            default:
                if (!b14.a()) {
                    if (sp5Var instanceof oc9) {
                        zq5Var.setValue(Boolean.TRUE);
                        break;
                    }
                } else {
                    b14.b(sp5Var);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
