package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fc4 {
    public static final fc4 X;
    public static final fc4 Y;
    public static final /* synthetic */ fc4[] Z;

    /* JADX INFO: Fake field, exist only in values array */
    fc4 EF0;

    static {
        fc4 fc4Var = new fc4("SYNCHRONIZED", 0);
        fc4 fc4Var2 = new fc4("PUBLICATION", 1);
        X = fc4Var2;
        fc4 fc4Var3 = new fc4("NONE", 2);
        Y = fc4Var3;
        Z = new fc4[]{fc4Var, fc4Var2, fc4Var3};
    }

    public static fc4 valueOf(String str) {
        return (fc4) Enum.valueOf(fc4.class, str);
    }

    public static fc4[] values() {
        return (fc4[]) Z.clone();
    }
}
