package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j73 {
    public static final j73 X;
    public static final j73 Y;
    public static final /* synthetic */ j73[] Z;
    public static final /* synthetic */ dg2 h0;

    static {
        j73 j73Var = new j73("BIG", 0);
        X = j73Var;
        j73 j73Var2 = new j73("SMALL", 1);
        Y = j73Var2;
        j73[] j73VarArr = {j73Var, j73Var2};
        Z = j73VarArr;
        h0 = new dg2(j73VarArr);
    }

    public static j73 valueOf(String str) {
        return (j73) Enum.valueOf(j73.class, str);
    }

    public static j73[] values() {
        return (j73[]) Z.clone();
    }
}
