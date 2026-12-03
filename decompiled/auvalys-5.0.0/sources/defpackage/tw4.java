package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tw4 {
    public static final tw4 X;
    public static final /* synthetic */ tw4[] Y;
    public static final /* synthetic */ dg2 Z;

    static {
        tw4 tw4Var = new tw4("NAME", 0);
        X = tw4Var;
        tw4[] tw4VarArr = {tw4Var, new tw4("ARTIST", 1), new tw4("ADDED", 2)};
        Y = tw4VarArr;
        Z = new dg2(tw4VarArr);
    }

    public static tw4 valueOf(String str) {
        return (tw4) Enum.valueOf(tw4.class, str);
    }

    public static tw4[] values() {
        return (tw4[]) Y.clone();
    }
}
