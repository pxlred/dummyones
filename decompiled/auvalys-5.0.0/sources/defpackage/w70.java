package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w70 implements n57 {
    public static final w70 X = new w70();
    public static final double Y = (Math.pow(0.0181d, 0.45d) * 1.0993d) - 0.09929999999999994d;

    @Override // defpackage.n57
    public final float c(float f) {
        double d = f;
        return (d < Y ? Float.valueOf(f / 4.5f) : Double.valueOf(o42.r0((d + 0.09929999999999994d) / 1.0993d, 2.2222222222222223d))).floatValue();
    }

    @Override // defpackage.n57
    public final float d(float f) {
        double d = f;
        return (float) (d < 0.0181d ? d * 4.5d : (o42.r0(d, 0.45d) * 1.0993d) - 0.09929999999999994d);
    }
}
