package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class io8 implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ long Y;

    public /* synthetic */ io8(long j) {
        this.Y = j;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        long j = this.Y;
        switch (b) {
            case 0:
                g76 g76Var = (g76) obj2;
                ((String) obj).getClass();
                return new g76(Integer.valueOf((g76Var != null ? ((Number) g76Var.X).intValue() : 0) + 1), Long.valueOf(j));
            default:
                ((Integer) obj2).getClass();
                s55.j(j, (lf1) obj, o42.t0(1));
                return dj9.a;
        }
    }

    public /* synthetic */ io8(long j, int i) {
        this.Y = j;
    }
}
