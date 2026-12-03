package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ky6 {
    public static final ky6 X;
    public static final ky6 Y;
    public static final ky6 Z;
    public static final /* synthetic */ ky6[] h0;

    static {
        ky6 ky6Var = new ky6("MONTH", 0);
        X = ky6Var;
        ky6 ky6Var2 = new ky6("TOTAL", 1);
        Y = ky6Var2;
        ky6 ky6Var3 = new ky6("PLAYS", 2);
        Z = ky6Var3;
        h0 = new ky6[]{ky6Var, ky6Var2, ky6Var3};
    }

    public static ky6 valueOf(String str) {
        return (ky6) Enum.valueOf(ky6.class, str);
    }

    public static ky6[] values() {
        return (ky6[]) h0.clone();
    }
}
