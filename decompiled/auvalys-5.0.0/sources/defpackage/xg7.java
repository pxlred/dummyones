package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xg7 {
    public static final xg7 Y;
    public static final xg7 Z;
    public static final xg7 h0;
    public static final xg7 i0;
    public static final /* synthetic */ xg7[] j0;
    public static final /* synthetic */ dg2 k0;
    public final mr7 X;

    static {
        xg7 xg7Var = new xg7("ALL", 0, null);
        Y = xg7Var;
        xg7 xg7Var2 = new xg7("SONGS", 1, mr7.SONGS);
        Z = xg7Var2;
        xg7 xg7Var3 = new xg7("VIDEOS", 2, mr7.VIDEOS);
        h0 = xg7Var3;
        xg7 xg7Var4 = new xg7("ALBUMS", 3, mr7.ALBUMS);
        xg7 xg7Var5 = new xg7("ARTISTS", 4, mr7.ARTISTS);
        xg7 xg7Var6 = new xg7("COMMUNITY", 5, mr7.COMMUNITY_PLAYLISTS);
        xg7 xg7Var7 = new xg7("FEATURED", 6, mr7.FEATURED_PLAYLISTS);
        xg7 xg7Var8 = new xg7("PODCASTS", 7, mr7.PODCASTS);
        xg7 xg7Var9 = new xg7("EPISODES", 8, null);
        i0 = xg7Var9;
        xg7[] xg7VarArr = {xg7Var, xg7Var2, xg7Var3, xg7Var4, xg7Var5, xg7Var6, xg7Var7, xg7Var8, xg7Var9, new xg7("PROFILES", 9, mr7.PROFILES)};
        j0 = xg7VarArr;
        k0 = new dg2(xg7VarArr);
    }

    public xg7(String str, int i, mr7 mr7Var) {
        this.X = mr7Var;
    }

    public static xg7 valueOf(String str) {
        return (xg7) Enum.valueOf(xg7.class, str);
    }

    public static xg7[] values() {
        return (xg7[]) j0.clone();
    }
}
