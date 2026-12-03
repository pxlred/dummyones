package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m18 {
    public static final m18 X;
    public static final m18 Y;
    public static final m18 Z;
    public static final m18 h0;
    public static final m18 i0;
    public static final m18 j0;
    public static final m18 k0;
    public static final m18 l0;
    public static final m18 m0;
    public static final m18 n0;
    public static final m18 o0;
    public static final /* synthetic */ m18[] p0;

    static {
        m18 m18Var = new m18("TOO_OLD", 0);
        X = m18Var;
        m18 m18Var2 = new m18("NOT_FOUND", 1);
        Y = m18Var2;
        m18 m18Var3 = new m18("OFFLINE", 2);
        Z = m18Var3;
        m18 m18Var4 = new m18("FAILED", 3);
        h0 = m18Var4;
        m18 m18Var5 = new m18("LIMIT", 4);
        i0 = m18Var5;
        m18 m18Var6 = new m18("RATE", 5);
        j0 = m18Var6;
        m18 m18Var7 = new m18("NEED_ACCOUNT", 6);
        k0 = m18Var7;
        m18 m18Var8 = new m18("IDENTITY", 7);
        l0 = m18Var8;
        m18 m18Var9 = new m18("UNKNOWN_COPY", 8);
        m0 = m18Var9;
        m18 m18Var10 = new m18("EMPTY", 9);
        n0 = m18Var10;
        m18 m18Var11 = new m18("REJECTED", 10);
        o0 = m18Var11;
        p0 = new m18[]{m18Var, m18Var2, m18Var3, m18Var4, m18Var5, m18Var6, m18Var7, m18Var8, m18Var9, m18Var10, m18Var11};
    }

    public static m18 valueOf(String str) {
        return (m18) Enum.valueOf(m18.class, str);
    }

    public static m18[] values() {
        return (m18[]) p0.clone();
    }
}
