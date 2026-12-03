package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sg2 {
    public static final sg2 X;
    public static final sg2 Y;
    public static final /* synthetic */ sg2[] Z;
    public static final /* synthetic */ dg2 h0;

    static {
        sg2 sg2Var = new sg2("COVER", 0);
        X = sg2Var;
        sg2 sg2Var2 = new sg2("WHITE", 1);
        Y = sg2Var2;
        sg2[] sg2VarArr = {sg2Var, sg2Var2};
        Z = sg2VarArr;
        h0 = new dg2(sg2VarArr);
    }

    public static sg2 valueOf(String str) {
        return (sg2) Enum.valueOf(sg2.class, str);
    }

    public static sg2[] values() {
        return (sg2[]) Z.clone();
    }
}
