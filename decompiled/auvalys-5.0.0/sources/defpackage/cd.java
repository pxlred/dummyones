package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cd {
    public static final cd X;
    public static final /* synthetic */ cd[] Y;
    public static final /* synthetic */ dg2 Z;

    static {
        cd cdVar = new cd("ADDED", 0);
        X = cdVar;
        cd[] cdVarArr = {cdVar, new cd("NAME", 1), new cd("ARTIST", 2), new cd("YEAR", 3), new cd("COUNT", 4), new cd("LENGTH", 5), new cd("PLAY_TIME", 6)};
        Y = cdVarArr;
        Z = new dg2(cdVarArr);
    }

    public static cd valueOf(String str) {
        return (cd) Enum.valueOf(cd.class, str);
    }

    public static cd[] values() {
        return (cd[]) Y.clone();
    }
}
