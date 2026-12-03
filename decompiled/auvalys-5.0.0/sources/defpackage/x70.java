package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x70 implements n57 {
    public static final x70 X = new x70();
    public static final double Y = (o42.r0(0.018d, 0.45d) * 1.099d) - 0.099d;

    @Override // defpackage.n57
    public final float c(float f) {
        double d = f;
        return (d < Y ? Float.valueOf(f / 4.5f) : Double.valueOf(o42.r0((d + 0.099d) / 1.099d, 2.2222222222222223d))).floatValue();
    }

    @Override // defpackage.n57
    public final float d(float f) {
        double d = f;
        return (float) (d < 0.018d ? d * 4.5d : (o42.r0(d, 0.45d) * 1.099d) - 0.099d);
    }
}
