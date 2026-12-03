package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nt6 {
    public static final nt6 X;
    public static final nt6 Y;
    public static final /* synthetic */ nt6[] Z;

    static {
        nt6 nt6Var = new nt6("EXACT", 0);
        X = nt6Var;
        nt6 nt6Var2 = new nt6("INEXACT", 1);
        Y = nt6Var2;
        Z = new nt6[]{nt6Var, nt6Var2};
    }

    public static nt6 valueOf(String str) {
        return (nt6) Enum.valueOf(nt6.class, str);
    }

    public static nt6[] values() {
        return (nt6[]) Z.clone();
    }
}
