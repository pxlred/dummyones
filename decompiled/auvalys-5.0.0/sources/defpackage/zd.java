package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zd {
    public static final zd X;
    public static final /* synthetic */ zd[] Y;
    public static final /* synthetic */ dg2 Z;

    static {
        zd zdVar = new zd("ADDED", 0);
        X = zdVar;
        zd[] zdVarArr = {zdVar, new zd("NAME", 1), new zd("UPDATED", 2)};
        Y = zdVarArr;
        Z = new dg2(zdVarArr);
    }

    public static zd valueOf(String str) {
        return (zd) Enum.valueOf(zd.class, str);
    }

    public static zd[] values() {
        return (zd[]) Y.clone();
    }
}
