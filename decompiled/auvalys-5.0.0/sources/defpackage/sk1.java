package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class sk1 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ xc7 Y;

    public /* synthetic */ sk1(xc7 xc7Var, byte b) {
        this.X = b;
        this.Y = xc7Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        xc7 xc7Var = this.Y;
        rn6 rn6Var = (rn6) obj;
        float fFloatValue = ((Float) obj2).floatValue();
        switch (b) {
            case 0:
                rn6Var.getClass();
                xc7Var.X += fFloatValue;
                break;
            case 1:
                rn6Var.a();
                xc7Var.X = fFloatValue;
                break;
            default:
                rn6Var.a();
                xc7Var.X = fFloatValue;
                break;
        }
        return dj9Var;
    }
}
