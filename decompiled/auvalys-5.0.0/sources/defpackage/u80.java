package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u80 {
    public static final u80 X;
    public static final u80 Y;
    public static final u80 Z;
    public static final /* synthetic */ u80[] h0;

    static {
        u80 u80Var = new u80("AUVALYS", 0);
        X = u80Var;
        u80 u80Var2 = new u80("OLD_AURALYS", 1);
        Y = u80Var2;
        u80 u80Var3 = new u80("UNKNOWN", 2);
        Z = u80Var3;
        h0 = new u80[]{u80Var, u80Var2, u80Var3};
    }

    public static u80 valueOf(String str) {
        return (u80) Enum.valueOf(u80.class, str);
    }

    public static u80[] values() {
        return (u80[]) h0.clone();
    }
}
