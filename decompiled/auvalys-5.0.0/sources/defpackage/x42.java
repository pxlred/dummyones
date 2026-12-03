package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x42 {
    public static final x42 X;
    public static final x42 Y;
    public static final x42 Z;
    public static final x42 h0;
    public static final /* synthetic */ x42[] i0;

    static {
        x42 x42Var = new x42("NONE", 0);
        X = x42Var;
        x42 x42Var2 = new x42("WORKING", 1);
        Y = x42Var2;
        x42 x42Var3 = new x42("FAILED", 2);
        Z = x42Var3;
        x42 x42Var4 = new x42("DONE", 3);
        h0 = x42Var4;
        i0 = new x42[]{x42Var, x42Var2, x42Var3, x42Var4};
    }

    public static x42 valueOf(String str) {
        return (x42) Enum.valueOf(x42.class, str);
    }

    public static x42[] values() {
        return (x42[]) i0.clone();
    }
}
