package defpackage;

import java.util.List;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fe8 {
    public static final ww6 i0;
    public static final List j0;
    public static final fe8 k0;
    public static final fe8 l0;
    public static final fe8 m0;
    public static final fe8 n0;
    public static final fe8 o0;
    public static final fe8 p0;
    public static final fe8 q0;
    public static final fe8 r0;
    public static final fe8 s0;
    public static final fe8 t0;
    public static final fe8 u0;
    public static final fe8 v0;
    public static final /* synthetic */ fe8[] w0;
    public static final /* synthetic */ dg2 x0;
    public final String X;
    public final String Y;
    public final boolean Z;
    public final boolean h0;

    static {
        fe8 fe8Var = new fe8(0, 24, "BETTER_LYRICS", "betterlyrics", "BetterLyrics", false);
        k0 = fe8Var;
        fe8 fe8Var2 = new fe8(1, 24, "BINI_LYRICS", "binilyrics", "BiniLyrics", false);
        l0 = fe8Var2;
        fe8 fe8Var3 = new fe8(2, 24, "LRC_RED", "lrcred", "lrc.red", false);
        m0 = fe8Var3;
        fe8 fe8Var4 = new fe8(3, 24, "LRCLIB", "lrclib", "LrcLib", false);
        n0 = fe8Var4;
        fe8 fe8Var5 = new fe8(4, 24, "SIMPMUSIC", "simpmusic", "SimpMusic", true);
        o0 = fe8Var5;
        fe8 fe8Var6 = new fe8(5, 24, "UNISON", "unison", "Unison", false);
        p0 = fe8Var6;
        fe8 fe8Var7 = new fe8(6, 24, "KUGOU", "kugou", "KuGou", false);
        q0 = fe8Var7;
        fe8 fe8Var8 = new fe8(7, 24, "PAXSENIX", "paxsenix", "Paxsenix", false);
        r0 = fe8Var8;
        fe8 fe8Var9 = new fe8(8, 16, "LYRICS_PLUS", "lyricsplus", "LyricsPlus", false);
        s0 = fe8Var9;
        fe8 fe8Var10 = new fe8(9, 24, "ZEMER", "zemer", "Zemer", true);
        t0 = fe8Var10;
        fe8 fe8Var11 = new fe8(10, 8, "YT_SUBTITLES", "yt_subtitles", "YouTube", true);
        u0 = fe8Var11;
        fe8 fe8Var12 = new fe8(11, 8, "YT_MUSIC", "yt_music", "YouTube Music", true);
        v0 = fe8Var12;
        fe8[] fe8VarArr = {fe8Var, fe8Var2, fe8Var3, fe8Var4, fe8Var5, fe8Var6, fe8Var7, fe8Var8, fe8Var9, fe8Var10, fe8Var11, fe8Var12};
        w0 = fe8VarArr;
        dg2 dg2Var = new dg2(fe8VarArr);
        x0 = dg2Var;
        i0 = new ww6((byte) 23);
        j0 = i81.s1(dg2Var);
    }

    public fe8(int i, int i2, String str, String str2, String str3, boolean z) {
        boolean z2 = (i2 & 16) == 0;
        this.X = str2;
        this.Y = str3;
        this.Z = z;
        this.h0 = z2;
    }

    public static fe8 valueOf(String str) {
        return (fe8) Enum.valueOf(fe8.class, str);
    }

    public static fe8[] values() {
        return (fe8[]) w0.clone();
    }
}
