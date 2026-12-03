package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vr6 {
    public static final ur6 Companion;
    public static final g84 X;
    public static final vr6 Y;
    public static final vr6 Z;
    public static final vr6 h0;
    public static final /* synthetic */ vr6[] i0;

    static {
        vr6 vr6Var = new vr6("SONG", 0);
        Y = vr6Var;
        vr6 vr6Var2 = new vr6("VIDEO", 1);
        Z = vr6Var2;
        vr6 vr6Var3 = new vr6("NONE", 2);
        h0 = vr6Var3;
        i0 = new vr6[]{vr6Var, vr6Var2, vr6Var3};
        Companion = new ur6();
        X = q42.I(fc4.X, new yi6((byte) 18));
    }

    public static vr6 valueOf(String str) {
        return (vr6) Enum.valueOf(vr6.class, str);
    }

    public static vr6[] values() {
        return (vr6[]) i0.clone();
    }
}
