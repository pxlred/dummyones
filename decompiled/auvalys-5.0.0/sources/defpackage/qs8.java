package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qs8 {
    public static final qs8 X;
    public static final qs8 Y;
    public static final qs8 Z;
    public static final qs8 h0;
    public static final qs8 i0;
    public static final /* synthetic */ qs8[] j0;
    public static final /* synthetic */ dg2 k0;

    static {
        qs8 qs8Var = new qs8("PRIV", 0);
        X = qs8Var;
        qs8 qs8Var2 = new qs8("YUV", 1);
        Y = qs8Var2;
        qs8 qs8Var3 = new qs8("JPEG", 2);
        Z = qs8Var3;
        qs8 qs8Var4 = new qs8("JPEG_R", 3);
        h0 = qs8Var4;
        qs8 qs8Var5 = new qs8("RAW", 4);
        i0 = qs8Var5;
        qs8[] qs8VarArr = {qs8Var, qs8Var2, qs8Var3, qs8Var4, qs8Var5};
        j0 = qs8VarArr;
        k0 = new dg2(qs8VarArr);
    }

    public static qs8 valueOf(String str) {
        return (qs8) Enum.valueOf(qs8.class, str);
    }

    public static qs8[] values() {
        return (qs8[]) j0.clone();
    }
}
