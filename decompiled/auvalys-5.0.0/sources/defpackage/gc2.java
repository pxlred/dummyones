package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gc2 {
    public static final gc2 X;
    public static final gc2 Y;
    public static final gc2 Z;
    public static final /* synthetic */ gc2[] h0;

    static {
        gc2 gc2Var = new gc2("C", 0);
        X = gc2Var;
        gc2 gc2Var2 = new gc2("G", 1);
        Y = gc2Var2;
        gc2 gc2Var3 = new gc2("OTHER", 2);
        Z = gc2Var3;
        h0 = new gc2[]{gc2Var, gc2Var2, gc2Var3};
    }

    public static gc2 valueOf(String str) {
        return (gc2) Enum.valueOf(gc2.class, str);
    }

    public static gc2[] values() {
        return (gc2[]) h0.clone();
    }
}
