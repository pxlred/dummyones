package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y64 {
    public static final y64 X;
    public static final y64 Y;
    public static final /* synthetic */ y64[] Z;

    static {
        y64 y64Var = new y64("Ltr", 0);
        X = y64Var;
        y64 y64Var2 = new y64("Rtl", 1);
        Y = y64Var2;
        Z = new y64[]{y64Var, y64Var2};
    }

    public static y64 valueOf(String str) {
        return (y64) Enum.valueOf(y64.class, str);
    }

    public static y64[] values() {
        return (y64[]) Z.clone();
    }
}
