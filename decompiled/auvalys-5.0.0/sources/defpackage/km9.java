package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class km9 {
    public static final km9 X;
    public static final km9 Y;
    public static final km9 Z;
    public static final km9 h0;
    public static final km9 i0;
    public static final km9 j0;
    public static final /* synthetic */ km9[] k0;

    static {
        km9 km9Var = new km9("IMAGE_CAPTURE", 0);
        X = km9Var;
        km9 km9Var2 = new km9("PREVIEW", 1);
        Y = km9Var2;
        km9 km9Var3 = new km9("IMAGE_ANALYSIS", 2);
        Z = km9Var3;
        km9 km9Var4 = new km9("VIDEO_CAPTURE", 3);
        h0 = km9Var4;
        km9 km9Var5 = new km9("STREAM_SHARING", 4);
        i0 = km9Var5;
        km9 km9Var6 = new km9("METERING_REPEATING", 5);
        j0 = km9Var6;
        k0 = new km9[]{km9Var, km9Var2, km9Var3, km9Var4, km9Var5, km9Var6};
    }

    public static km9 valueOf(String str) {
        return (km9) Enum.valueOf(km9.class, str);
    }

    public static km9[] values() {
        return (km9[]) k0.clone();
    }
}
