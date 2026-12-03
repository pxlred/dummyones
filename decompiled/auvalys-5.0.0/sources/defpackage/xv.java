package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class xv {
    public static final Map a = q65.i0(new g76("artist.items", j.g), new g76("artist.songs", j.h), new g76("artist.albums", j.i));
    public static final du6 b;
    public static final du6 c;

    static {
        wv[] wvVarArrValues = wv.values();
        wvVarArrValues.getClass();
        gu6 gu6Var = new gu6("pages_artist_songs_sort");
        wv wvVar = wv.X;
        b = new du6("pages_artist_songs_sort", wvVar, new ox3((Object) gu6Var, (Object) wvVar, (Object) wvVarArrValues, (byte) 21), new bu6(gu6Var, (byte) 0));
        gu6 gu6Var2 = new gu6("pages_artist_songs_descending");
        Boolean bool = Boolean.TRUE;
        c = new du6("pages_artist_songs_descending", bool, new z66(gu6Var2, bool, (byte) 24), new bu6(gu6Var2, (byte) 2));
    }
}
