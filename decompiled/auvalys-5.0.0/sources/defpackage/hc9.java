package defpackage;

import ai.onnxruntime.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hc9 {
    public static final hc9 Z;
    public static final /* synthetic */ hc9[] h0;
    public static final /* synthetic */ dg2 i0;
    public final int X;
    public final long Y;

    static {
        hc9 hc9Var = new hc9(0, R.string.playlists_top_all, 0L, "ALL");
        Z = hc9Var;
        hc9[] hc9VarArr = {hc9Var, new hc9(1, R.string.playlists_top_day, 86400000L, "DAY"), new hc9(2, R.string.playlists_top_week, 604800000L, "WEEK"), new hc9(3, R.string.playlists_top_month, 2592000000L, "MONTH"), new hc9(4, R.string.playlists_top_year, 31536000000L, "YEAR")};
        h0 = hc9VarArr;
        i0 = new dg2(hc9VarArr);
    }

    public hc9(int i, int i2, long j, String str) {
        this.X = i2;
        this.Y = j;
    }

    public static hc9 valueOf(String str) {
        return (hc9) Enum.valueOf(hc9.class, str);
    }

    public static hc9[] values() {
        return (hc9[]) h0.clone();
    }
}
