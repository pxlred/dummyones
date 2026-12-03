package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l36 {
    public static final l36 X;
    public static final l36 Y;
    public static final /* synthetic */ l36[] Z;
    public static final /* synthetic */ dg2 h0;

    static {
        l36 l36Var = new l36("PCM16", 0);
        X = l36Var;
        l36 l36Var2 = new l36("FLOAT", 1);
        Y = l36Var2;
        l36[] l36VarArr = {l36Var, l36Var2};
        Z = l36VarArr;
        h0 = new dg2(l36VarArr);
    }

    public static l36 valueOf(String str) {
        return (l36) Enum.valueOf(l36.class, str);
    }

    public static l36[] values() {
        return (l36[]) Z.clone();
    }
}
