package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d implements n57 {
    public static final d X = new d();
    public static final double Y = ((Math.log(65504.0d) / ni1.a) + 9.72d) / 17.52d;

    @Override // defpackage.n57
    public final float c(float f) {
        double d = f;
        return (float) (d <= -0.3013698630136986d ? (o42.r0(2.0d, (d * 17.52d) - 9.72d) - 1.52587890625E-5d) * 2.0d : d < Y ? Math.pow(2.0d, (d * 17.52d) - 9.72d) : 65504.0d);
    }

    @Override // defpackage.n57
    public final float d(float f) {
        double dLog;
        double d = f;
        if (d < 3.0517578125E-5d) {
            if (f < 0.0f) {
                f = 0.0f;
            }
            dLog = Math.log((f / 2.0d) + 1.52587890625E-5d) / ni1.a;
        } else {
            dLog = (float) (Math.log(d) / ni1.a);
        }
        return (float) ((dLog + 9.72d) / 17.52d);
    }
}
