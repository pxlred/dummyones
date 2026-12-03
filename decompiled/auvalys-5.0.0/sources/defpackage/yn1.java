package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class yn1 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ b86 Y;

    public /* synthetic */ yn1(b86 b86Var, byte b) {
        this.X = b;
        this.Y = b86Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        b86 b86Var = this.Y;
        switch (b) {
            case 0:
                b86Var.i(((Integer) obj).intValue());
                break;
            case 1:
                b86Var.i((int) (((us3) obj).a & 4294967295L));
                break;
            case 2:
                b86Var.i(((Integer) obj).intValue());
                break;
            case 3:
                b86Var.i((int) (((us3) obj).a & 4294967295L));
                break;
            case 4:
                b86Var.i(v62.B(k75.m0(((Float) obj).floatValue() / 5.0f) * 5, 5, 120));
                break;
            default:
                b86Var.i(v62.B(k75.m0(((Float) obj).floatValue()), -12, 12));
                break;
        }
        return dj9Var;
    }
}
