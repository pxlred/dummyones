package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ob6 {
    public static final ob6 X;
    public static final /* synthetic */ ob6[] Y;
    public static final /* synthetic */ dg2 Z;

    static {
        ob6 ob6Var = new ob6("CONTINUOUS", 0);
        X = ob6Var;
        ob6[] ob6VarArr = {ob6Var, new ob6("WEEKS", 1), new ob6("MONTHS", 2), new ob6("YEARS", 3)};
        Y = ob6VarArr;
        Z = new dg2(ob6VarArr);
    }

    public static ob6 valueOf(String str) {
        return (ob6) Enum.valueOf(ob6.class, str);
    }

    public static ob6[] values() {
        return (ob6[]) Y.clone();
    }
}
