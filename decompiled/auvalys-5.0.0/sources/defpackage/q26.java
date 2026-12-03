package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q26 {
    public static final q26 X;
    public static final q26 Y;
    public static final /* synthetic */ q26[] Z;

    static {
        q26 q26Var = new q26("Vertical", 0);
        X = q26Var;
        q26 q26Var2 = new q26("Horizontal", 1);
        Y = q26Var2;
        Z = new q26[]{q26Var, q26Var2};
    }

    public static q26 valueOf(String str) {
        return (q26) Enum.valueOf(q26.class, str);
    }

    public static q26[] values() {
        return (q26[]) Z.clone();
    }
}
