package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ya {
    public static final n69 Y;
    public static final ya Z;
    public static final ya h0;
    public static final ya i0;
    public static final /* synthetic */ ya[] j0;
    public static final /* synthetic */ dg2 k0;
    public final String X;

    static {
        ya yaVar = new ya("V1", 0, "v1");
        Z = yaVar;
        ya yaVar2 = new ya("V2", 1, "v2");
        h0 = yaVar2;
        ya yaVar3 = new ya("GROUP", 2, "v1000");
        i0 = yaVar3;
        ya[] yaVarArr = {yaVar, yaVar2, yaVar3};
        j0 = yaVarArr;
        k0 = new dg2(yaVarArr);
        Y = new n69((byte) 15);
    }

    public ya(String str, int i, String str2) {
        this.X = str2;
    }

    public static ya valueOf(String str) {
        return (ya) Enum.valueOf(ya.class, str);
    }

    public static ya[] values() {
        return (ya[]) j0.clone();
    }
}
