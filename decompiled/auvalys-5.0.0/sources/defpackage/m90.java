package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m90 {
    public static final m90 X;
    public static final m90 Y;
    public static final m90 Z;
    public static final /* synthetic */ m90[] h0;

    static {
        m90 m90Var = new m90("MONTH", 0);
        X = m90Var;
        m90 m90Var2 = new m90("DAY", 1);
        Y = m90Var2;
        m90 m90Var3 = new m90("YEAR", 2);
        Z = m90Var3;
        h0 = new m90[]{m90Var, m90Var2, m90Var3};
    }

    public static m90 valueOf(String str) {
        return (m90) Enum.valueOf(m90.class, str);
    }

    public static m90[] values() {
        return (m90[]) h0.clone();
    }
}
