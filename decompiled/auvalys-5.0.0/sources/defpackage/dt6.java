package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class dt6 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ z66 Y;

    public /* synthetic */ dt6(z66 z66Var, byte b) {
        this.X = b;
        this.Y = z66Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        z66 z66Var = this.Y;
        float fFloatValue = ((Float) obj).floatValue();
        switch (b) {
            case 0:
                z66Var.b(Float.valueOf((fFloatValue * 0.9f) + 0.1f));
                break;
            default:
                z66Var.b(Float.valueOf(fFloatValue * 0.1f));
                break;
        }
        return dj9Var;
    }
}
