package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hk6 {
    public static final hk6 Z;
    public static final /* synthetic */ hk6[] h0;
    public static final /* synthetic */ dg2 i0;
    public final String X;
    public final String Y;

    static {
        hk6 hk6Var = new hk6(0, "CSV", "csv", "text/csv");
        Z = hk6Var;
        hk6[] hk6VarArr = {hk6Var, new hk6(1, "M3U", "m3u", "audio/x-mpegurl")};
        h0 = hk6VarArr;
        i0 = new dg2(hk6VarArr);
    }

    public hk6(int i, String str, String str2, String str3) {
        this.X = str2;
        this.Y = str3;
    }

    public static hk6 valueOf(String str) {
        return (hk6) Enum.valueOf(hk6.class, str);
    }

    public static hk6[] values() {
        return (hk6[]) h0.clone();
    }
}
