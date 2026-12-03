package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qh6 {
    public static final qh6 X;
    public static final /* synthetic */ qh6[] Y;
    public static final /* synthetic */ dg2 Z;

    static {
        qh6 qh6Var = new qh6("DEFAULT", 0);
        X = qh6Var;
        qh6[] qh6VarArr = {qh6Var, new qh6("PRIMARY", 1), new qh6("TERTIARY", 2)};
        Y = qh6VarArr;
        Z = new dg2(qh6VarArr);
    }

    public static qh6 valueOf(String str) {
        return (qh6) Enum.valueOf(qh6.class, str);
    }

    public static qh6[] values() {
        return (qh6[]) Y.clone();
    }
}
