package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yb9 {
    public static final yb9 X;
    public static final yb9 Y;
    public static final /* synthetic */ yb9[] Z;

    static {
        yb9 yb9Var = new yb9("EXACT", 0);
        X = yb9Var;
        yb9 yb9Var2 = new yb9("NEARER", 1);
        yb9 yb9Var3 = new yb9("FARTHER", 2);
        Y = yb9Var3;
        Z = new yb9[]{yb9Var, yb9Var2, yb9Var3};
    }

    public static yb9 valueOf(String str) {
        return (yb9) Enum.valueOf(yb9.class, str);
    }

    public static yb9[] values() {
        return (yb9[]) Z.clone();
    }
}
