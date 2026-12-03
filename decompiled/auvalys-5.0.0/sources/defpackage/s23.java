package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s23 {
    public static final s23 X;
    public static final s23 Y;
    public static final s23 Z;
    public static final /* synthetic */ s23[] h0;

    static {
        s23 s23Var = new s23("UNKNOWN", 0);
        X = s23Var;
        s23 s23Var2 = new s23("DEFAULT", 1);
        Y = s23Var2;
        s23 s23Var3 = new s23("YUV", 2);
        Z = s23Var3;
        h0 = new s23[]{s23Var, s23Var2, s23Var3};
    }

    public static s23 valueOf(String str) {
        return (s23) Enum.valueOf(s23.class, str);
    }

    public static s23[] values() {
        return (s23[]) h0.clone();
    }
}
