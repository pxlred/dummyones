package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qu implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ uv Y;

    public /* synthetic */ qu(uv uvVar, byte b) {
        this.X = b;
        this.Y = uvVar;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        uv uvVar = this.Y;
        switch (b) {
            case 0:
                uvVar.h.setValue(Boolean.valueOf(!((Boolean) r2.getValue()).booleanValue()));
                break;
            default:
                uvVar.e();
                break;
        }
        return dj9Var;
    }
}
