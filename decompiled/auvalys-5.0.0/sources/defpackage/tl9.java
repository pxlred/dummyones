package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tl9 {
    public static final tl9 X;
    public static final tl9 Y;
    public static final tl9 Z;
    public static final /* synthetic */ tl9[] h0;
    public static final /* synthetic */ dg2 i0;

    static {
        tl9 tl9Var = new tl9("SESSION_CONFIG", 0);
        X = tl9Var;
        tl9 tl9Var2 = new tl9("DEFAULT", 1);
        Y = tl9Var2;
        tl9 tl9Var3 = new tl9("CAMERA2_CAMERA_CONTROL", 2);
        Z = tl9Var3;
        tl9[] tl9VarArr = {tl9Var, tl9Var2, tl9Var3};
        h0 = tl9VarArr;
        i0 = new dg2(tl9VarArr);
    }

    public static tl9 valueOf(String str) {
        return (tl9) Enum.valueOf(tl9.class, str);
    }

    public static tl9[] values() {
        return (tl9[]) h0.clone();
    }
}
