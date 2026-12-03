package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o79 {
    public static final o79 X;
    public static final o79 Y;
    public static final /* synthetic */ o79[] Z;
    public static final /* synthetic */ dg2 h0;

    static {
        o79 o79Var = new o79("LEFT", 0);
        X = o79Var;
        o79 o79Var2 = new o79("CENTER", 1);
        Y = o79Var2;
        o79[] o79VarArr = {o79Var, o79Var2, new o79("RIGHT", 2)};
        Z = o79VarArr;
        h0 = new dg2(o79VarArr);
    }

    public static o79 valueOf(String str) {
        return (o79) Enum.valueOf(o79.class, str);
    }

    public static o79[] values() {
        return (o79[]) Z.clone();
    }
}
