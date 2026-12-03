package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qi9 {
    public static final qi9 Y;
    public static final /* synthetic */ qi9[] Z;
    public static final /* synthetic */ dg2 h0;
    public final float X;

    static {
        qi9 qi9Var = new qi9("LARGE", 0, 1.25f);
        qi9 qi9Var2 = new qi9("SLIGHTLY_LARGE", 1, 1.15f);
        qi9 qi9Var3 = new qi9("NATIVE", 2, 1.0f);
        Y = qi9Var3;
        qi9[] qi9VarArr = {qi9Var, qi9Var2, qi9Var3, new qi9("SLIGHTLY_COMPACT", 3, 0.85f), new qi9("COMPACT", 4, 0.75f), new qi9("VERY_COMPACT", 5, 0.65f), new qi9("ULTRA_COMPACT", 6, 0.55f)};
        Z = qi9VarArr;
        h0 = new dg2(qi9VarArr);
    }

    public qi9(String str, int i, float f) {
        this.X = f;
    }

    public static qi9 valueOf(String str) {
        return (qi9) Enum.valueOf(qi9.class, str);
    }

    public static qi9[] values() {
        return (qi9[]) Z.clone();
    }
}
