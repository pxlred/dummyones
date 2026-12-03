package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m7 {
    public static final m7 X;
    public static final m7 Y;
    public static final m7 Z;
    public static final m7 h0;
    public static final m7 i0;
    public static final m7 j0;
    public static final m7 k0;
    public static final m7 l0;
    public static final m7 m0;
    public static final m7 n0;
    public static final m7 o0;
    public static final m7 p0;
    public static final m7 q0;
    public static final m7 r0;
    public static final /* synthetic */ m7[] s0;

    static {
        m7 m7Var = new m7("OFFLINE", 0);
        X = m7Var;
        m7 m7Var2 = new m7("UNREACHABLE", 1);
        Y = m7Var2;
        m7 m7Var3 = new m7("BAD_REQUEST", 2);
        Z = m7Var3;
        m7 m7Var4 = new m7("UNAUTHORIZED", 3);
        h0 = m7Var4;
        m7 m7Var5 = new m7("NEED_ACCOUNT", 4);
        i0 = m7Var5;
        m7 m7Var6 = new m7("FORBIDDEN", 5);
        j0 = m7Var6;
        m7 m7Var7 = new m7("NOT_FOUND", 6);
        k0 = m7Var7;
        m7 m7Var8 = new m7("TOO_LARGE", 7);
        l0 = m7Var8;
        m7 m7Var9 = new m7("RATE_LIMITED", 8);
        m0 = m7Var9;
        m7 m7Var10 = new m7("STORAGE_FULL", 9);
        n0 = m7Var10;
        m7 m7Var11 = new m7("NOT_CONFIGURED", 10);
        o0 = m7Var11;
        m7 m7Var12 = new m7("SERVER", 11);
        p0 = m7Var12;
        m7 m7Var13 = new m7("BROKEN", 12);
        q0 = m7Var13;
        m7 m7Var14 = new m7("UNKNOWN_COPY", 13);
        r0 = m7Var14;
        s0 = new m7[]{m7Var, m7Var2, m7Var3, m7Var4, m7Var5, m7Var6, m7Var7, m7Var8, m7Var9, m7Var10, m7Var11, m7Var12, m7Var13, m7Var14};
    }

    public static m7 valueOf(String str) {
        return (m7) Enum.valueOf(m7.class, str);
    }

    public static m7[] values() {
        return (m7[]) s0.clone();
    }
}
