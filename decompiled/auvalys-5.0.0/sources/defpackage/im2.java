package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class im2 {
    public static final hm2 Companion;
    public static final g84 X;
    public static final im2 Y;
    public static final im2 Z;
    public static final /* synthetic */ im2[] h0;

    static {
        im2 im2Var = new im2("PNG", 0);
        Y = im2Var;
        im2 im2Var2 = new im2("JPEG", 1);
        Z = im2Var2;
        h0 = new im2[]{im2Var, im2Var2};
        Companion = new hm2();
        X = q42.I(fc4.X, new dh2((byte) 7));
    }

    public static im2 valueOf(String str) {
        return (im2) Enum.valueOf(im2.class, str);
    }

    public static im2[] values() {
        return (im2[]) h0.clone();
    }
}
