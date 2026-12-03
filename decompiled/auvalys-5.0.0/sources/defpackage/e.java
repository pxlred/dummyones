package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e implements n57 {
    public static final e X = new e();
    public static final double Y = ((Math.log(65504.0d) / ni1.a) + 9.72d) / 17.52d;

    @Override // defpackage.n57
    public final float c(float f) {
        double d = f;
        return (float) (d <= 0.155251141552511d ? (d - 0.0729055341958355d) / 10.5402377416545d : d < Y ? Math.pow(2.0d, (d * 17.52d) - 9.72d) : 65504.0d);
    }

    @Override // defpackage.n57
    public final float d(float f) {
        double d = f;
        return (float) (d < 0.0078125d ? (d * 10.5402377416545d) + 0.0729055341958355d : (((float) (Math.log(d) / ni1.a)) + 9.72d) / 17.52d);
    }
}
