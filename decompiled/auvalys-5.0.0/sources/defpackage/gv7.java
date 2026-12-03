package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gv7 {
    public static final gv7 X;
    public static final gv7 Y;
    public static final gv7 Z;
    public static final /* synthetic */ gv7[] h0;

    static {
        gv7 gv7Var = new gv7("Left", 0);
        X = gv7Var;
        gv7 gv7Var2 = new gv7("Middle", 1);
        Y = gv7Var2;
        gv7 gv7Var3 = new gv7("Right", 2);
        Z = gv7Var3;
        h0 = new gv7[]{gv7Var, gv7Var2, gv7Var3};
    }

    public static gv7 valueOf(String str) {
        return (gv7) Enum.valueOf(gv7.class, str);
    }

    public static gv7[] values() {
        return (gv7[]) h0.clone();
    }
}
