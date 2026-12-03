package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e42 {
    public static final e42 X;
    public static final e42 Y;
    public static final /* synthetic */ e42[] Z;

    static {
        e42 e42Var = new e42("FLAT", 0);
        X = e42Var;
        e42 e42Var2 = new e42("GLASS", 1);
        Y = e42Var2;
        Z = new e42[]{e42Var, e42Var2};
    }

    public static e42 valueOf(String str) {
        return (e42) Enum.valueOf(e42.class, str);
    }

    public static e42[] values() {
        return (e42[]) Z.clone();
    }
}
