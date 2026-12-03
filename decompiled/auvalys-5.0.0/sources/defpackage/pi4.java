package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pi4 {
    public static final oi4 Companion;
    public static final g84 Y;
    public static final pi4 Z;
    public static final /* synthetic */ pi4[] h0;
    public static final /* synthetic */ dg2 i0;
    public final Long X;

    static {
        pi4 pi4Var = new pi4("AUTO", 0, null);
        Z = pi4Var;
        pi4[] pi4VarArr = {pi4Var, new pi4("WARM_WHITE", 1, 4294961609L), new pi4("GOLD", 2, 4294953047L), new pi4("ORANGE", 3, 4294939208L), new pi4("PINK", 4, 4294933411L), new pi4("COOL_WHITE", 5, 4292731888L)};
        h0 = pi4VarArr;
        i0 = new dg2(pi4VarArr);
        Companion = new oi4();
        Y = q42.I(fc4.X, new bd4((byte) 11));
    }

    public pi4(String str, int i, Long l) {
        this.X = l;
    }

    public static pi4 valueOf(String str) {
        return (pi4) Enum.valueOf(pi4.class, str);
    }

    public static pi4[] values() {
        return (pi4[]) h0.clone();
    }
}
