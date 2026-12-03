package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hp9 {
    public static final hp9 X;
    public static final hp9 Y;
    public static final /* synthetic */ hp9[] Z;

    static {
        hp9 hp9Var = new hp9("Lsq2", 0);
        X = hp9Var;
        hp9 hp9Var2 = new hp9("Impulse", 1);
        Y = hp9Var2;
        Z = new hp9[]{hp9Var, hp9Var2};
    }

    public static hp9 valueOf(String str) {
        return (hp9) Enum.valueOf(hp9.class, str);
    }

    public static hp9[] values() {
        return (hp9[]) Z.clone();
    }
}
