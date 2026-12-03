package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class nq6 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ it6 Y;
    public final /* synthetic */ zq5 Z;

    public /* synthetic */ nq6(it6 it6Var, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = it6Var;
        this.Z = zq5Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Z;
        it6 it6Var = this.Y;
        switch (b) {
            case 0:
                it6Var.j0(((Number) zq5Var.getValue()).longValue(), true);
                break;
            default:
                Float f = (Float) zq5Var.getValue();
                if (f != null) {
                    it6Var.g0(new mq6(f.floatValue(), (byte) 4));
                }
                zq5Var.setValue(null);
                it6Var.S();
                break;
        }
        return dj9Var;
    }
}
