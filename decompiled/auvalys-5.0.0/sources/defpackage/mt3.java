package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mt3 {
    public static final mt3 X;
    public static final mt3 Y;
    public static final /* synthetic */ mt3[] Z;

    static {
        mt3 mt3Var = new mt3("Min", 0);
        X = mt3Var;
        mt3 mt3Var2 = new mt3("Max", 1);
        Y = mt3Var2;
        Z = new mt3[]{mt3Var, mt3Var2};
    }

    public static mt3 valueOf(String str) {
        return (mt3) Enum.valueOf(mt3.class, str);
    }

    public static mt3[] values() {
        return (mt3[]) Z.clone();
    }
}
