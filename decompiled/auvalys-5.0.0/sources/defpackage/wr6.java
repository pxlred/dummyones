package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wr6 {
    public static final wr6 X;
    public static final wr6 Y;
    public static final wr6 Z;
    public static final wr6 h0;
    public static final /* synthetic */ wr6[] i0;

    static {
        wr6 wr6Var = new wr6("LOADING", 0);
        X = wr6Var;
        wr6 wr6Var2 = new wr6("EMPTY", 1);
        Y = wr6Var2;
        wr6 wr6Var3 = new wr6("PICKER", 2);
        Z = wr6Var3;
        wr6 wr6Var4 = new wr6("EDITOR", 3);
        h0 = wr6Var4;
        i0 = new wr6[]{wr6Var, wr6Var2, wr6Var3, wr6Var4};
    }

    public static wr6 valueOf(String str) {
        return (wr6) Enum.valueOf(wr6.class, str);
    }

    public static wr6[] values() {
        return (wr6[]) i0.clone();
    }
}
