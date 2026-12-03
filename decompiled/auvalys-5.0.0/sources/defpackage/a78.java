package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a78 {
    public static final z68 Companion;
    public static final g84 X;
    public static final a78 Y;
    public static final a78 Z;
    public static final /* synthetic */ a78[] h0;
    public static final /* synthetic */ dg2 i0;

    static {
        a78 a78Var = new a78("DAILY", 0);
        Y = a78Var;
        a78 a78Var2 = new a78("WEEKDAYS_WEEKENDS", 1);
        Z = a78Var2;
        a78[] a78VarArr = {a78Var, a78Var2, new a78("CUSTOM", 2)};
        h0 = a78VarArr;
        i0 = new dg2(a78VarArr);
        Companion = new z68();
        X = q42.I(fc4.X, new su7((byte) 23));
    }

    public static a78 valueOf(String str) {
        return (a78) Enum.valueOf(a78.class, str);
    }

    public static a78[] values() {
        return (a78[]) h0.clone();
    }
}
