package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pt3 {
    public static final pt3 X;
    public static final pt3 Y;
    public static final /* synthetic */ pt3[] Z;

    static {
        pt3 pt3Var = new pt3("Width", 0);
        X = pt3Var;
        pt3 pt3Var2 = new pt3("Height", 1);
        Y = pt3Var2;
        Z = new pt3[]{pt3Var, pt3Var2};
    }

    public static pt3 valueOf(String str) {
        return (pt3) Enum.valueOf(pt3.class, str);
    }

    public static pt3[] values() {
        return (pt3[]) Z.clone();
    }
}
