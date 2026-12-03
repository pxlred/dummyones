package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oi2 {
    public static final oi2 X;
    public static final oi2 Y;
    public static final oi2 Z;
    public static final oi2 h0;
    public static final oi2 i0;
    public static final oi2 j0;
    public static final oi2 k0;
    public static final oi2 l0;
    public static final oi2 m0;
    public static final oi2 n0;
    public static final oi2 o0;
    public static final /* synthetic */ oi2[] p0;

    static {
        oi2 oi2Var = new oi2("NO_NETWORK", 0);
        X = oi2Var;
        oi2 oi2Var2 = new oi2("CONNECTION", 1);
        Y = oi2Var2;
        oi2 oi2Var3 = new oi2("SLOW_NETWORK", 2);
        Z = oi2Var3;
        oi2 oi2Var4 = new oi2("STREAM_REFUSED", 3);
        h0 = oi2Var4;
        oi2 oi2Var5 = new oi2("CACHE_MISMATCH", 4);
        i0 = oi2Var5;
        oi2 oi2Var6 = new oi2("UNAVAILABLE", 5);
        j0 = oi2Var6;
        oi2 oi2Var7 = new oi2("AGE_RESTRICTED", 6);
        k0 = oi2Var7;
        oi2 oi2Var8 = new oi2("DECODER", 7);
        l0 = oi2Var8;
        oi2 oi2Var9 = new oi2("AUDIO_OUTPUT", 8);
        m0 = oi2Var9;
        oi2 oi2Var10 = new oi2("PHONE_FILE", 9);
        n0 = oi2Var10;
        oi2 oi2Var11 = new oi2("UNKNOWN", 10);
        o0 = oi2Var11;
        p0 = new oi2[]{oi2Var, oi2Var2, oi2Var3, oi2Var4, oi2Var5, oi2Var6, oi2Var7, oi2Var8, oi2Var9, oi2Var10, oi2Var11};
    }

    public static oi2 valueOf(String str) {
        return (oi2) Enum.valueOf(oi2.class, str);
    }

    public static oi2[] values() {
        return (oi2[]) p0.clone();
    }
}
