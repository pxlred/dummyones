package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y43 {
    public static final y43 h0;
    public static final y43 i0;
    public static final y43 j0;
    public static final y43 k0;
    public static final /* synthetic */ y43[] l0;
    public static final /* synthetic */ dg2 m0;
    public final float X;
    public final float Y;
    public final float Z;

    static {
        y43 y43Var = new y43("SMOKED", 0, 0.6f, 0.85f, 0.5f);
        h0 = y43Var;
        y43 y43Var2 = new y43("CLEAR", 1, 0.35f, 0.45f, 0.7f);
        i0 = y43Var2;
        y43 y43Var3 = new y43("MILK", 2, 0.8f, 0.7f, 0.4f);
        j0 = y43Var3;
        y43 y43Var4 = new y43("DARK", 3, 0.1f, 0.97f, 0.3f);
        k0 = y43Var4;
        y43[] y43VarArr = {y43Var, y43Var2, y43Var3, y43Var4};
        l0 = y43VarArr;
        m0 = new dg2(y43VarArr);
    }

    public y43(String str, int i, float f, float f2, float f3) {
        this.X = f;
        this.Y = f2;
        this.Z = f3;
    }

    public static y43 valueOf(String str) {
        return (y43) Enum.valueOf(y43.class, str);
    }

    public static y43[] values() {
        return (y43[]) l0.clone();
    }
}
