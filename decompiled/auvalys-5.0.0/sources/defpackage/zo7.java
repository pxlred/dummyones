package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zo7 {
    public static final zo7 X;
    public static final zo7 Y;
    public static final /* synthetic */ zo7[] Z;

    static {
        zo7 zo7Var = new zo7("FILL", 0);
        X = zo7Var;
        zo7 zo7Var2 = new zo7("FIT", 1);
        Y = zo7Var2;
        Z = new zo7[]{zo7Var, zo7Var2};
    }

    public static zo7 valueOf(String str) {
        return (zo7) Enum.valueOf(zo7.class, str);
    }

    public static zo7[] values() {
        return (zo7[]) Z.clone();
    }
}
