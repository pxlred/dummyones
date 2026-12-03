package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ub implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ h13 Y;
    public final /* synthetic */ zq5 Z;

    public /* synthetic */ ub(zq5 zq5Var, h13 h13Var) {
        this.X = (byte) 7;
        this.Z = zq5Var;
        this.Y = h13Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Z;
        h13 h13Var = this.Y;
        switch (b) {
            case 0:
                h13Var.b(qp5.a((qp5) zq5Var.getValue(), 0, 0, false, null, null, false, 127));
                break;
            case 1:
                h13Var.b(new za0(zq5Var, (byte) 22));
                break;
            case 2:
                h13Var.b((String) zq5Var.getValue());
                break;
            case 3:
                h13Var.b(new ch5(new tm(zq5Var, null, (byte) 3)));
                break;
            case 4:
                if (!rp8.e0((String) zq5Var.getValue())) {
                    h13Var.b((String) zq5Var.getValue());
                    break;
                }
                break;
            case 5:
                zq5Var.setValue(Boolean.FALSE);
                h13Var.b("played");
                break;
            case 6:
                zq5Var.setValue(Boolean.FALSE);
                h13Var.b("clear");
                break;
            case 7:
                Float f = (Float) zq5Var.getValue();
                if (f != null) {
                    h13Var.b(Long.valueOf((long) f.floatValue()));
                }
                zq5Var.setValue(null);
                break;
            case 8:
                h13Var.b((t5) zq5Var.getValue());
                break;
            default:
                h13Var.b((ky9) zq5Var.getValue());
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ ub(h13 h13Var, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = h13Var;
        this.Z = zq5Var;
    }
}
