package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class wm3 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Float Y;

    public /* synthetic */ wm3(Float f, byte b) {
        this.X = b;
        this.Y = f;
    }

    @Override // defpackage.f13
    public final Object a() {
        float fA;
        byte b = this.X;
        Float f = this.Y;
        switch (b) {
            case 0:
                fA = v62.A(f.floatValue(), 0.0f, 1.0f);
                break;
            default:
                fA = v62.A(f.floatValue(), 0.0f, 1.0f);
                break;
        }
        return Float.valueOf(fA);
    }
}
