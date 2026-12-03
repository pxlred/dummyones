package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mo1 {
    public static final zh0 X;
    public static final mo1 Y;
    public static final mo1 Z;
    public static final mo1 h0;
    public static final /* synthetic */ mo1[] i0;
    public static final /* synthetic */ dg2 j0;

    static {
        mo1 mo1Var = new mo1("ALWAYS", 0);
        Y = mo1Var;
        mo1 mo1Var2 = new mo1("ASK", 1);
        Z = mo1Var2;
        mo1 mo1Var3 = new mo1("NEVER", 2);
        h0 = mo1Var3;
        mo1[] mo1VarArr = {mo1Var, mo1Var2, mo1Var3};
        i0 = mo1VarArr;
        j0 = new dg2(mo1VarArr);
        X = new zh0((byte) 20);
    }

    public static mo1 valueOf(String str) {
        return (mo1) Enum.valueOf(mo1.class, str);
    }

    public static mo1[] values() {
        return (mo1[]) i0.clone();
    }
}
