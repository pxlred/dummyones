package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yo6 {
    public static final yo6 X;
    public static final yo6 Y;
    public static final /* synthetic */ yo6[] Z;
    public static final /* synthetic */ dg2 h0;

    static {
        yo6 yo6Var = new yo6("FLOATING", 0);
        X = yo6Var;
        yo6 yo6Var2 = new yo6("ATTACHED", 1);
        Y = yo6Var2;
        yo6[] yo6VarArr = {yo6Var, yo6Var2};
        Z = yo6VarArr;
        h0 = new dg2(yo6VarArr);
    }

    public static yo6 valueOf(String str) {
        return (yo6) Enum.valueOf(yo6.class, str);
    }

    public static yo6[] values() {
        return (yo6[]) Z.clone();
    }
}
