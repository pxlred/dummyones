package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ag2 {
    public static final ag2 X;
    public static final /* synthetic */ ag2[] Y;
    public static final /* synthetic */ dg2 Z;

    static {
        ag2 ag2Var = new ag2("CUSTOM", 0);
        X = ag2Var;
        ag2[] ag2VarArr = {ag2Var, new ag2("ADDED", 1), new ag2("NAME", 2), new ag2("ARTIST", 3), new ag2("PLAY_TIME", 4)};
        Y = ag2VarArr;
        Z = new dg2(ag2VarArr);
    }

    public static ag2 valueOf(String str) {
        return (ag2) Enum.valueOf(ag2.class, str);
    }

    public static ag2[] values() {
        return (ag2[]) Y.clone();
    }
}
