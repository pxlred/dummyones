package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cc9 {
    public static final cc9 X;
    public static final cc9 Y;
    public static final cc9 Z;
    public static final /* synthetic */ cc9[] h0;

    static {
        cc9 cc9Var = new cc9("MOVE", 0);
        X = cc9Var;
        cc9 cc9Var2 = new cc9("ERASE", 1);
        Y = cc9Var2;
        cc9 cc9Var3 = new cc9("RESTORE", 2);
        Z = cc9Var3;
        h0 = new cc9[]{cc9Var, cc9Var2, cc9Var3};
    }

    public static cc9 valueOf(String str) {
        return (cc9) Enum.valueOf(cc9.class, str);
    }

    public static cc9[] values() {
        return (cc9[]) h0.clone();
    }
}
