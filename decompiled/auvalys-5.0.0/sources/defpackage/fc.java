package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fc {
    public static final fc X;
    public static final /* synthetic */ fc[] Y;
    public static final /* synthetic */ dg2 Z;

    static {
        fc fcVar = new fc("LIKED", 0);
        X = fcVar;
        fc[] fcVarArr = {fcVar, new fc("LIBRARY", 1), new fc("UPLOADED", 2)};
        Y = fcVarArr;
        Z = new dg2(fcVarArr);
    }

    public static fc valueOf(String str) {
        return (fc) Enum.valueOf(fc.class, str);
    }

    public static fc[] values() {
        return (fc[]) Y.clone();
    }
}
