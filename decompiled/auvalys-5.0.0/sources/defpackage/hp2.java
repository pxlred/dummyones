package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hp2 {
    public static final hp2 X;
    public static final /* synthetic */ hp2[] Y;

    /* JADX INFO: Fake field, exist only in values array */
    hp2 EF0;

    static {
        hp2 hp2Var = new hp2("TOP_DOWN", 0);
        hp2 hp2Var2 = new hp2("BOTTOM_UP", 1);
        X = hp2Var2;
        Y = new hp2[]{hp2Var, hp2Var2};
    }

    public static hp2 valueOf(String str) {
        return (hp2) Enum.valueOf(hp2.class, str);
    }

    public static hp2[] values() {
        return (hp2[]) Y.clone();
    }
}
