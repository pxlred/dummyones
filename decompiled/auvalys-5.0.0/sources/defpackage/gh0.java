package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gh0 {
    public static final gh0 X;
    public static final gh0 Y;
    public static final /* synthetic */ gh0[] Z;
    public static final /* synthetic */ dg2 h0;

    static {
        gh0 gh0Var = new gh0("FILLED", 0);
        X = gh0Var;
        gh0 gh0Var2 = new gh0("OUTLINE", 1);
        Y = gh0Var2;
        gh0[] gh0VarArr = {gh0Var, gh0Var2};
        Z = gh0VarArr;
        h0 = new dg2(gh0VarArr);
    }

    public static gh0 valueOf(String str) {
        return (gh0) Enum.valueOf(gh0.class, str);
    }

    public static gh0[] values() {
        return (gh0[]) Z.clone();
    }
}
