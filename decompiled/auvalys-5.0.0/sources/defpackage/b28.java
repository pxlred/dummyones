package defpackage;

import ai.onnxruntime.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b28 {
    public static final b28 Z;
    public static final /* synthetic */ b28[] h0;
    public static final /* synthetic */ dg2 i0;
    public final int X;
    public final short Y;

    static {
        b28 b28Var = new b28(0, R.string.lyrics_share_regular, 400, "REGULAR");
        b28 b28Var2 = new b28(1, R.string.lyrics_share_medium, 500, "MEDIUM");
        b28 b28Var3 = new b28(2, R.string.lyrics_share_bold, 700, "BOLD");
        Z = b28Var3;
        b28[] b28VarArr = {b28Var, b28Var2, b28Var3, new b28(3, R.string.lyrics_share_black, 900, "BLACK")};
        h0 = b28VarArr;
        i0 = new dg2(b28VarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b28(int i, int i2, int i3, String str) {
        this.X = i2;
        this.Y = i3;
    }

    public static b28 valueOf(String str) {
        return (b28) Enum.valueOf(b28.class, str);
    }

    public static b28[] values() {
        return (b28[]) h0.clone();
    }
}
