package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tm5 {
    public static final sm5 Companion;
    public static final g84 X;
    public static final tm5 Y;
    public static final tm5 Z;
    public static final tm5 h0;
    public static final /* synthetic */ tm5[] i0;

    static {
        tm5 tm5Var = new tm5("VIDEO", 0);
        Y = tm5Var;
        tm5 tm5Var2 = new tm5("MOTION_PHOTO", 1);
        Z = tm5Var2;
        tm5 tm5Var3 = new tm5("PICTURE", 2);
        h0 = tm5Var3;
        i0 = new tm5[]{tm5Var, tm5Var2, tm5Var3};
        Companion = new sm5();
        X = q42.I(fc4.X, new bv4((byte) 25));
    }

    public static tm5 valueOf(String str) {
        return (tm5) Enum.valueOf(tm5.class, str);
    }

    public static tm5[] values() {
        return (tm5[]) i0.clone();
    }
}
