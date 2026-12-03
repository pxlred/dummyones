package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class iy9 {
    public static final iy9 X;
    public static final iy9 Y;
    public static final iy9 Z;
    public static final iy9 h0;
    public static final iy9 i0;
    public static final /* synthetic */ iy9[] j0;

    static {
        iy9 iy9Var = new iy9("GLASS", 0);
        X = iy9Var;
        iy9 iy9Var2 = new iy9("CLEAR_GLASS", 1);
        Y = iy9Var2;
        iy9 iy9Var3 = new iy9("DARK", 2);
        Z = iy9Var3;
        iy9 iy9Var4 = new iy9("LIGHT", 3);
        h0 = iy9Var4;
        iy9 iy9Var5 = new iy9("COVER_COLOR", 4);
        i0 = iy9Var5;
        j0 = new iy9[]{iy9Var, iy9Var2, iy9Var3, iy9Var4, iy9Var5};
    }

    public static iy9 valueOf(String str) {
        return (iy9) Enum.valueOf(iy9.class, str);
    }

    public static iy9[] values() {
        return (iy9[]) j0.clone();
    }
}
