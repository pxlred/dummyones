package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class km6 {
    public static final km6 X;
    public static final km6 Y;
    public static final km6 Z;
    public static final /* synthetic */ km6[] h0;
    public static final /* synthetic */ dg2 i0;

    static {
        km6 km6Var = new km6("ADDED", 0);
        X = km6Var;
        km6 km6Var2 = new km6("NAME", 1);
        Y = km6Var2;
        km6 km6Var3 = new km6("COUNT", 2);
        km6 km6Var4 = new km6("UPDATED", 3);
        Z = km6Var4;
        km6[] km6VarArr = {km6Var, km6Var2, km6Var3, km6Var4};
        h0 = km6VarArr;
        i0 = new dg2(km6VarArr);
    }

    public static km6 valueOf(String str) {
        return (km6) Enum.valueOf(km6.class, str);
    }

    public static km6[] values() {
        return (km6[]) h0.clone();
    }
}
