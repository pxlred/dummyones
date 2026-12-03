package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x01 {
    public final double[] a = {0.0d, 0.0d, -0.03d, -0.035d, -0.03d, -0.12d, -0.11d, -0.08d, -0.11d};

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x01) {
            return Double.compare(0.6d, 0.6d) == 0 && Double.compare(1.5d, 1.5d) == 0 && Double.compare(0.6d, 0.6d) == 0 && Double.compare(-0.03d, -0.03d) == 0 && Double.compare(0.22d, 0.22d) == 0 && Double.compare(14.0d, 14.0d) == 0 && Double.compare(0.82d, 0.82d) == 0 && Double.compare(0.18d, 0.18d) == 0 && Double.compare(24.0d, 24.0d) == 0 && this.a.equals(((x01) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a) + u06.a(24.0d, u06.a(0.18d, u06.a(0.82d, u06.a(14.0d, u06.a(0.22d, u06.a(-0.03d, u06.a(0.6d, u06.a(1.5d, fo0.d(6, Double.hashCode(0.6d) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return u06.n("Params(harmonicDecay=0.6, harmonics=6, rootWeight=1.5, seventhWeight=0.6, seventhBias=-0.03, bassWeight=0.22, beta=14.0, stay=0.82, noChord=0.18, keySwitch=24.0, qualityBias=", Arrays.toString(this.a), ")");
    }
}
