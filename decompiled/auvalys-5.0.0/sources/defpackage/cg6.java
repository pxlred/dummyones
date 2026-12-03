package defpackage;

import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cg6 {
    public static final cg6 d = new cg6(1.0f);
    public static final String e;
    public static final String f;
    public final float a;
    public final float b;
    public final int c;

    static {
        String str = ao9.a;
        e = Integer.toString(0, 36);
        f = Integer.toString(1, 36);
    }

    public cg6(float f2, float f3) {
        w02.A(f2 > 0.0f);
        w02.A(f3 > 0.0f);
        this.a = f2;
        this.b = f3;
        this.c = Math.round(f2 * 1000.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cg6.class == obj.getClass()) {
            cg6 cg6Var = (cg6) obj;
            if (this.a == cg6Var.a && this.b == cg6Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.b) + ((Float.floatToRawIntBits(this.a) + 527) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.a), Float.valueOf(this.b)};
        String str = ao9.a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }

    public cg6(float f2) {
        this(f2, 1.0f);
    }
}
