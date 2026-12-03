package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface r02 {
    default float D0(float f) {
        return a() * f;
    }

    default long H(float f) {
        float[] fArr = uw2.a;
        if (w0() < 1.03f) {
            return hk8.m(4294967296L, f / w0());
        }
        tw2 tw2VarA = uw2.a(w0());
        return hk8.m(4294967296L, tw2VarA != null ? tw2VarA.a(f) : f / w0());
    }

    default long I(long j) {
        if (j != 9205357640488583168L) {
            return f72.a(n0(Float.intBitsToFloat((int) (j >> 32))), n0(Float.intBitsToFloat((int) (j & 4294967295L))));
        }
        return 9205357640488583168L;
    }

    default int M0(float f) {
        float fD0 = D0(f);
        if (Float.isInfinite(fD0)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fD0);
    }

    default float Q(long j) {
        if (!f89.a(e89.b(j), 4294967296L)) {
            iq3.b("Only Sp can convert to Px");
        }
        float[] fArr = uw2.a;
        if (w0() < 1.03f) {
            return w0() * e89.c(j);
        }
        tw2 tw2VarA = uw2.a(w0());
        if (tw2VarA != null) {
            return tw2VarA.b(e89.c(j));
        }
        return w0() * e89.c(j);
    }

    default long S0(long j) {
        if (j == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        float fD0 = D0(h72.b(j));
        float fD02 = D0(h72.a(j));
        return (Float.floatToRawIntBits(fD0) << 32) | (Float.floatToRawIntBits(fD02) & 4294967295L);
    }

    default float W0(long j) {
        if (!f89.a(e89.b(j), 4294967296L)) {
            iq3.b("Only Sp can convert to Px");
        }
        return D0(Q(j));
    }

    float a();

    default long d0(float f) {
        return H(n0(f));
    }

    default float j0(int i) {
        return (i / a()) + 0.0f;
    }

    default float n0(float f) {
        return (f / a()) + 0.0f;
    }

    float w0();
}
