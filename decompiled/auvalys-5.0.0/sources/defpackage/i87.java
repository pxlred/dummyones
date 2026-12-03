package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i87 {
    public static final i87 X;
    public static final i87 Y;
    public static final /* synthetic */ i87[] Z;

    static {
        i87 i87Var = new i87("INK", 0);
        X = i87Var;
        i87 i87Var2 = new i87("ACCENT", 1);
        i87 i87Var3 = new i87("LIGHT", 2);
        Y = i87Var3;
        Z = new i87[]{i87Var, i87Var2, i87Var3};
    }

    public static i87 valueOf(String str) {
        return (i87) Enum.valueOf(i87.class, str);
    }

    public static i87[] values() {
        return (i87[]) Z.clone();
    }
}
