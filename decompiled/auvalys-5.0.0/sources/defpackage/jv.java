package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jv {
    public static final jv X;
    public static final /* synthetic */ jv[] Y;
    public static final /* synthetic */ dg2 Z;

    static {
        jv jvVar = new jv("ADDED", 0);
        X = jvVar;
        jv[] jvVarArr = {jvVar, new jv("NAME", 1), new jv("COUNT", 2), new jv("PLAY_TIME", 3)};
        Y = jvVarArr;
        Z = new dg2(jvVarArr);
    }

    public static jv valueOf(String str) {
        return (jv) Enum.valueOf(jv.class, str);
    }

    public static jv[] values() {
        return (jv[]) Y.clone();
    }
}
