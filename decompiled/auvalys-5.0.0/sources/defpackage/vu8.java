package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vu8 {
    public static final vu8 X;
    public static final vu8 Y;
    public static final vu8 Z;
    public static final vu8 h0;
    public static final vu8 i0;
    public static final vu8 j0;
    public static final vu8 k0;
    public static final vu8 l0;
    public static final vu8 m0;
    public static final /* synthetic */ vu8[] n0;

    static {
        vu8 vu8Var = new vu8("LIKED_SONGS", 0);
        X = vu8Var;
        vu8 vu8Var2 = new vu8("LIBRARY_SONGS", 1);
        Y = vu8Var2;
        vu8 vu8Var3 = new vu8("UPLOADED_SONGS", 2);
        Z = vu8Var3;
        vu8 vu8Var4 = new vu8("SAVED_ALBUMS", 3);
        h0 = vu8Var4;
        vu8 vu8Var5 = new vu8("UPLOADED_ALBUMS", 4);
        i0 = vu8Var5;
        vu8 vu8Var6 = new vu8("ARTISTS", 5);
        j0 = vu8Var6;
        vu8 vu8Var7 = new vu8("PODCASTS", 6);
        k0 = vu8Var7;
        vu8 vu8Var8 = new vu8("EPISODES_FOR_LATER", 7);
        l0 = vu8Var8;
        vu8 vu8Var9 = new vu8("PLAYLISTS", 8);
        m0 = vu8Var9;
        n0 = new vu8[]{vu8Var, vu8Var2, vu8Var3, vu8Var4, vu8Var5, vu8Var6, vu8Var7, vu8Var8, vu8Var9};
    }

    public static vu8 valueOf(String str) {
        return (vu8) Enum.valueOf(vu8.class, str);
    }

    public static vu8[] values() {
        return (vu8[]) n0.clone();
    }
}
