package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gj8 {
    public static final gj8 X;
    public static final /* synthetic */ gj8[] Y;
    public static final /* synthetic */ dg2 Z;

    static {
        gj8 gj8Var = new gj8("HOME", 0);
        X = gj8Var;
        gj8[] gj8VarArr = {gj8Var, new gj8("SEARCH", 1), new gj8("LIBRARY", 2)};
        Y = gj8VarArr;
        Z = new dg2(gj8VarArr);
    }

    public static gj8 valueOf(String str) {
        return (gj8) Enum.valueOf(gj8.class, str);
    }

    public static gj8[] values() {
        return (gj8[]) Y.clone();
    }
}
