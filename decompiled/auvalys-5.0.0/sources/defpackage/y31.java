package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y31 {
    public static final y31 X;
    public static final y31 Y;
    public static final y31 Z;
    public static final y31 h0;
    public static final y31 i0;
    public static final y31 j0;
    public static final /* synthetic */ y31[] k0;

    static {
        y31 y31Var = new y31("APP_CLOSED", 0);
        X = y31Var;
        y31 y31Var2 = new y31("APP_DISCONNECTED", 1);
        Y = y31Var2;
        y31 y31Var3 = new y31("CAMERA2_CLOSED", 2);
        Z = y31Var3;
        y31 y31Var4 = new y31("CAMERA2_DISCONNECTED", 3);
        h0 = y31Var4;
        y31 y31Var5 = new y31("CAMERA2_ERROR", 4);
        i0 = y31Var5;
        y31 y31Var6 = new y31("CAMERA2_EXCEPTION", 5);
        j0 = y31Var6;
        k0 = new y31[]{y31Var, y31Var2, y31Var3, y31Var4, y31Var5, y31Var6};
    }

    public static y31 valueOf(String str) {
        return (y31) Enum.valueOf(y31.class, str);
    }

    public static y31[] values() {
        return (y31[]) k0.clone();
    }
}
