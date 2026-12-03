package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lt3 {
    public static final lt3 X;
    public static final lt3 Y;
    public static final /* synthetic */ lt3[] Z;

    static {
        lt3 lt3Var = new lt3("Min", 0);
        X = lt3Var;
        lt3 lt3Var2 = new lt3("Max", 1);
        Y = lt3Var2;
        Z = new lt3[]{lt3Var, lt3Var2};
    }

    public static lt3 valueOf(String str) {
        return (lt3) Enum.valueOf(lt3.class, str);
    }

    public static lt3[] values() {
        return (lt3[]) Z.clone();
    }
}
