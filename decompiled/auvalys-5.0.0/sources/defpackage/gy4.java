package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gy4 {
    public static final gy4 X;
    public static final gy4 Y;
    public static final /* synthetic */ gy4[] Z;
    public static final /* synthetic */ dg2 h0;

    static {
        gy4 gy4Var = new gy4("DRAG", 0);
        X = gy4Var;
        gy4 gy4Var2 = new gy4("HIDE", 1);
        Y = gy4Var2;
        gy4[] gy4VarArr = {gy4Var, gy4Var2};
        Z = gy4VarArr;
        h0 = new dg2(gy4VarArr);
    }

    public static gy4 valueOf(String str) {
        return (gy4) Enum.valueOf(gy4.class, str);
    }

    public static gy4[] values() {
        return (gy4[]) Z.clone();
    }
}
