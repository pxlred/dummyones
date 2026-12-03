package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class iy6 {
    public static final iy6 X;
    public static final iy6 Y;
    public static final iy6 Z;
    public static final iy6 h0;
    public static final /* synthetic */ iy6[] i0;

    static {
        iy6 iy6Var = new iy6("TO_NEXT", 0);
        X = iy6Var;
        iy6 iy6Var2 = new iy6("TOP", 1);
        Y = iy6Var2;
        iy6 iy6Var3 = new iy6("NO_STREAK", 2);
        Z = iy6Var3;
        iy6 iy6Var4 = new iy6("NONE", 3);
        h0 = iy6Var4;
        i0 = new iy6[]{iy6Var, iy6Var2, iy6Var3, iy6Var4};
    }

    public static iy6 valueOf(String str) {
        return (iy6) Enum.valueOf(iy6.class, str);
    }

    public static iy6[] values() {
        return (iy6[]) i0.clone();
    }
}
