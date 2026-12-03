package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bt {
    public static final ws Companion;
    public static final g84 X;
    public static final bt Y;
    public static final bt Z;
    public static final bt h0;
    public static final bt i0;
    public static final bt j0;
    public static final bt k0;
    public static final /* synthetic */ bt[] l0;
    public static final /* synthetic */ dg2 m0;

    static {
        bt btVar = new bt("ORBIT", 0);
        Y = btVar;
        bt btVar2 = new bt("STACK", 1);
        Z = btVar2;
        bt btVar3 = new bt("ROW", 2);
        h0 = btVar3;
        bt btVar4 = new bt("COLUMN", 3);
        i0 = btVar4;
        bt btVar5 = new bt("COLLAGE", 4);
        j0 = btVar5;
        bt btVar6 = new bt("ONE_LARGE", 5);
        k0 = btVar6;
        bt[] btVarArr = {btVar, btVar2, btVar3, btVar4, btVar5, btVar6};
        l0 = btVarArr;
        m0 = new dg2(btVarArr);
        Companion = new ws();
        X = q42.I(fc4.X, new w6((byte) 19));
    }

    public static bt valueOf(String str) {
        return (bt) Enum.valueOf(bt.class, str);
    }

    public static bt[] values() {
        return (bt[]) l0.clone();
    }
}
