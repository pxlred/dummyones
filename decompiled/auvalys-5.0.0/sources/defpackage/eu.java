package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class eu {
    public static final eu X;
    public static final /* synthetic */ eu[] Y;
    public static final /* synthetic */ dg2 Z;

    static {
        eu euVar = new eu("LIKED", 0);
        X = euVar;
        eu[] euVarArr = {euVar, new eu("LIBRARY", 1)};
        Y = euVarArr;
        Z = new dg2(euVarArr);
    }

    public static eu valueOf(String str) {
        return (eu) Enum.valueOf(eu.class, str);
    }

    public static eu[] values() {
        return (eu[]) Y.clone();
    }
}
