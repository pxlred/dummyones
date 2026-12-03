package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class x11 implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ int Y;
    public final /* synthetic */ long Z;

    public /* synthetic */ x11(long j, int i) {
        this.Z = j;
        this.Y = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        long j = this.Z;
        int i = this.Y;
        lf1 lf1Var = (lf1) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.intValue();
                s55.h(j, lf1Var, o42.t0(i | 1));
                break;
            default:
                num.getClass();
                kn8.a(i, j, lf1Var, o42.t0(1));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ x11(long j, int i, int i2) {
        this.Y = i;
        this.Z = j;
    }
}
