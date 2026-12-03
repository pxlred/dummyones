package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jd8 {
    public static final jd8 X;
    public static final /* synthetic */ jd8[] Y;
    public static final /* synthetic */ dg2 Z;

    static {
        jd8 jd8Var = new jd8("ADDED", 0);
        X = jd8Var;
        jd8[] jd8VarArr = {jd8Var, new jd8("NAME", 1), new jd8("ARTIST", 2), new jd8("PLAY_TIME", 3)};
        Y = jd8VarArr;
        Z = new dg2(jd8VarArr);
    }

    public static jd8 valueOf(String str) {
        return (jd8) Enum.valueOf(jd8.class, str);
    }

    public static jd8[] values() {
        return (jd8[]) Y.clone();
    }
}
