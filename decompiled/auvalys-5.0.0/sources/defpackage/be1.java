package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class be1 extends ha implements v13 {
    public final /* synthetic */ byte l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ be1(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.l0 = b;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.l0;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.X;
        switch (b) {
            case 0:
                ce1 ce1Var = (ce1) obj3;
                ce1Var.e(((Number) obj2).intValue(), (lf1) obj);
                break;
            case 1:
                vq7 vq7Var = (vq7) obj3;
                rr5.Y(vq7Var.P0.c(), null, null, new h3(vq7Var, ((gp9) obj).a, null, (byte) 2), 3);
                break;
            default:
                vq7 vq7Var2 = (vq7) obj3;
                rr5.Y(vq7Var2.P0.c(), null, null, new h3(vq7Var2, ((gp9) obj).a, null, (byte) 3), 3);
                break;
        }
        return dj9Var;
    }
}
