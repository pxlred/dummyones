package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x43 {
    public static final x43 X;
    public static final x43 Y;
    public static final x43 Z;
    public static final x43 h0;
    public static final /* synthetic */ x43[] i0;

    static {
        x43 x43Var = new x43("LENS", 0);
        X = x43Var;
        x43 x43Var2 = new x43("BLUR", 1);
        Y = x43Var2;
        x43 x43Var3 = new x43("FROST", 2);
        Z = x43Var3;
        x43 x43Var4 = new x43("FLAT", 3);
        h0 = x43Var4;
        i0 = new x43[]{x43Var, x43Var2, x43Var3, x43Var4};
    }

    public static x43 valueOf(String str) {
        return (x43) Enum.valueOf(x43.class, str);
    }

    public static x43[] values() {
        return (x43[]) i0.clone();
    }
}
