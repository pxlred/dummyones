package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class mv7 {
    public static final to a = new to(Float.NaN, Float.NaN);
    public static final bh9 b = new bh9(new fs7((byte) 8), new fs7((byte) 9));
    public static final long c;
    public static final li8 d;

    static {
        long jFloatToRawIntBits = (Float.floatToRawIntBits(0.01f) << 32) | (Float.floatToRawIntBits(0.01f) & 4294967295L);
        c = jFloatToRawIntBits;
        d = new li8(new dy5(jFloatToRawIntBits));
    }
}
