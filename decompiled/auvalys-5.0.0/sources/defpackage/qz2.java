package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qz2 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ qz2(Object obj, float f, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = f;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        float f = this.Y;
        Object obj = this.Z;
        switch (b) {
            case 0:
                ((u15) obj).o.i(f);
                return dj9.a;
            case 1:
                return Float.valueOf(((k94) obj).g() > 0 ? 1.0f : sp8.q(r2.h(), f));
            default:
                return Float.valueOf(sp8.s(sp8.v(((vz5) obj).a), f));
        }
    }
}
