package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class h03 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ h03(Object obj, Object obj2, long j, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.Y = j;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        long j = this.Y;
        Object obj = this.h0;
        Object obj2 = this.Z;
        switch (b) {
            case 0:
                pj8 pj8Var = (pj8) obj;
                Float f = (Float) ((f13) obj2).a();
                long jFloatValue = f != null ? (long) (f.floatValue() * j) : ((Number) pj8Var.getValue()).longValue();
                return new g76(tt3.y0(jFloatValue), j > 0 ? "-".concat(tt3.y0(j - jFloatValue)) : null);
            default:
                zq5 zq5Var = (zq5) obj2;
                th6 th6Var = (th6) obj;
                Float f2 = (Float) zq5Var.getValue();
                if (f2 != null) {
                    th6Var.q((long) (f2.floatValue() * j));
                }
                zq5Var.setValue(null);
                return dj9.a;
        }
    }
}
