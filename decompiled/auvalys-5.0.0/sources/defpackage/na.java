package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class na {
    public static final na X;
    public static final /* synthetic */ na[] Y;
    public static final /* synthetic */ dg2 Z;

    static {
        na naVar = new na("BEGINNING", 0);
        X = naVar;
        na[] naVarArr = {naVar, new na("END", 1)};
        Y = naVarArr;
        Z = new dg2(naVarArr);
    }

    public static na valueOf(String str) {
        return (na) Enum.valueOf(na.class, str);
    }

    public static na[] values() {
        return (na[]) Y.clone();
    }
}
