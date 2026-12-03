package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dz4 {
    public static final dz4 Y;
    public static final dz4 Z;
    public static final dz4 h0;
    public static final /* synthetic */ dz4[] i0;
    public static final /* synthetic */ dg2 j0;
    public final wy4 X;

    static {
        dz4 dz4Var = new dz4("CLEAN", 0, new wy4(o53.Y, 0.15f, 0.3f, 0.0f, 0.45f, 0.0f, 0.5f));
        Y = dz4Var;
        dz4 dz4Var2 = new dz4("CINEMA", 1, new wy4(o53.Z, 0.35f, 0.5f, 0.35f, 0.7f, 0.0f, 0.6f));
        Z = dz4Var2;
        dz4 dz4Var3 = new dz4("OLD_FILM", 2, new wy4(o53.j0, 0.25f, 0.35f, 0.0f, 0.4f, 0.5f, 0.35f));
        h0 = dz4Var3;
        dz4[] dz4VarArr = {dz4Var, dz4Var2, dz4Var3};
        i0 = dz4VarArr;
        j0 = new dg2(dz4VarArr);
    }

    public dz4(String str, int i, wy4 wy4Var) {
        this.X = wy4Var;
    }

    public static dz4 valueOf(String str) {
        return (dz4) Enum.valueOf(dz4.class, str);
    }

    public static dz4[] values() {
        return (dz4[]) i0.clone();
    }
}
