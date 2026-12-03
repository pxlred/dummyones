package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ve7 {
    public static final ve7 X;
    public static final ve7 Y;
    public static final /* synthetic */ ve7[] Z;

    static {
        ve7 ve7Var = new ve7("Restart", 0);
        X = ve7Var;
        ve7 ve7Var2 = new ve7("Reverse", 1);
        Y = ve7Var2;
        Z = new ve7[]{ve7Var, ve7Var2};
    }

    public static ve7 valueOf(String str) {
        return (ve7) Enum.valueOf(ve7.class, str);
    }

    public static ve7[] values() {
        return (ve7[]) Z.clone();
    }
}
