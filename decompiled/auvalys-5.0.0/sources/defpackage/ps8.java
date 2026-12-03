package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ps8 {
    public static final ps8 X;
    public static final ps8 Y;
    public static final /* synthetic */ ps8[] Z;

    static {
        ps8 ps8Var = new ps8("FEATURE_COMBINATION_TABLE", 0);
        X = ps8Var;
        ps8 ps8Var2 = new ps8("CAPTURE_SESSION_TABLES", 1);
        Y = ps8Var2;
        Z = new ps8[]{ps8Var, ps8Var2};
    }

    public static ps8 valueOf(String str) {
        return (ps8) Enum.valueOf(ps8.class, str);
    }

    public static ps8[] values() {
        return (ps8[]) Z.clone();
    }
}
