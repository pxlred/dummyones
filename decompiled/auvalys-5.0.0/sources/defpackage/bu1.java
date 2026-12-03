package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bu1 {
    public static final bu1 X;
    public static final /* synthetic */ bu1[] Y;
    public static final /* synthetic */ dg2 Z;

    static {
        bu1 bu1Var = new bu1("DEFAULT", 0);
        X = bu1Var;
        bu1[] bu1VarArr = {bu1Var, new bu1("MORE", 1), new bu1("LESS", 2)};
        Y = bu1VarArr;
        Z = new dg2(bu1VarArr);
    }

    public static bu1 valueOf(String str) {
        return (bu1) Enum.valueOf(bu1.class, str);
    }

    public static bu1[] values() {
        return (bu1[]) Y.clone();
    }
}
