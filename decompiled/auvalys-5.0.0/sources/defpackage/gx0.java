package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gx0 {
    public static final gx0 X;
    public static final gx0 Y;
    public static final gx0 Z;
    public static final gx0 h0;
    public static final /* synthetic */ gx0[] i0;

    static {
        gx0 gx0Var = new gx0("TODAY", 0);
        X = gx0Var;
        gx0 gx0Var2 = new gx0("YESTERDAY", 1);
        Y = gx0Var2;
        gx0 gx0Var3 = new gx0("WEEKDAY", 2);
        Z = gx0Var3;
        gx0 gx0Var4 = new gx0("DATE", 3);
        h0 = gx0Var4;
        i0 = new gx0[]{gx0Var, gx0Var2, gx0Var3, gx0Var4};
    }

    public static gx0 valueOf(String str) {
        return (gx0) Enum.valueOf(gx0.class, str);
    }

    public static gx0[] values() {
        return (gx0[]) i0.clone();
    }
}
