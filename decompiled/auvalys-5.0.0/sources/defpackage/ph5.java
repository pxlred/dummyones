package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ph5 {
    public static final ph5 X;
    public static final ph5 Y;
    public static final /* synthetic */ ph5[] Z;

    static {
        ph5 ph5Var = new ph5("INLINE", 0);
        X = ph5Var;
        ph5 ph5Var2 = new ph5("LIFTED", 1);
        Y = ph5Var2;
        Z = new ph5[]{ph5Var, ph5Var2};
    }

    public static ph5 valueOf(String str) {
        return (ph5) Enum.valueOf(ph5.class, str);
    }

    public static ph5[] values() {
        return (ph5[]) Z.clone();
    }
}
