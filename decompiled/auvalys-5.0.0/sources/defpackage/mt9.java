package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mt9 {
    public static final jm8 X;
    public static final mt9 Y;
    public static final mt9 Z;
    public static final mt9 h0;
    public static final mt9 i0;
    public static final /* synthetic */ mt9[] j0;

    static {
        mt9 mt9Var = new mt9("UNSPECIFIED", 0);
        Y = mt9Var;
        mt9 mt9Var2 = new mt9("OFF", 1);
        Z = mt9Var2;
        mt9 mt9Var3 = new mt9("ON", 2);
        h0 = mt9Var3;
        mt9 mt9Var4 = new mt9("PREVIEW", 3);
        i0 = mt9Var4;
        j0 = new mt9[]{mt9Var, mt9Var2, mt9Var3, mt9Var4};
        X = new jm8((byte) 21);
    }

    public static mt9 valueOf(String str) {
        return (mt9) Enum.valueOf(mt9.class, str);
    }

    public static mt9[] values() {
        return (mt9[]) j0.clone();
    }
}
