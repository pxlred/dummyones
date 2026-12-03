package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v96 {
    public static final v96 X;
    public static final v96 Y;
    public static final v96 Z;
    public static final v96 h0;
    public static final v96 i0;
    public static final v96 j0;
    public static final v96 k0;
    public static final /* synthetic */ v96[] l0;

    static {
        v96 v96Var = new v96("Invalid", 0);
        X = v96Var;
        v96 v96Var2 = new v96("Cancelled", 1);
        Y = v96Var2;
        v96 v96Var3 = new v96("InitialPending", 2);
        Z = v96Var3;
        v96 v96Var4 = new v96("RecomposePending", 3);
        h0 = v96Var4;
        v96 v96Var5 = new v96("Recomposing", 4);
        i0 = v96Var5;
        v96 v96Var6 = new v96("ApplyPending", 5);
        j0 = v96Var6;
        v96 v96Var7 = new v96("Applied", 6);
        k0 = v96Var7;
        l0 = new v96[]{v96Var, v96Var2, v96Var3, v96Var4, v96Var5, v96Var6, v96Var7};
    }

    public static v96 valueOf(String str) {
        return (v96) Enum.valueOf(v96.class, str);
    }

    public static v96[] values() {
        return (v96[]) l0.clone();
    }
}
