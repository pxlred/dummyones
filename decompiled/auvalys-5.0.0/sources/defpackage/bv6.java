package defpackage;

import ai.onnxruntime.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bv6 {
    public static final /* synthetic */ bv6[] Y;
    public static final /* synthetic */ dg2 Z;
    public final int X;

    static {
        bv6[] bv6VarArr = {new bv6("IPHONE", 0, R.string.island_preset_iphone), new bv6("GLASS", 1, R.string.island_preset_glass), new bv6("COLORFUL", 2, R.string.island_preset_colorful), new bv6("MINIMAL", 3, R.string.island_preset_minimal), new bv6("LIQUID", 4, R.string.island_preset_liquid), new bv6("NEON", 5, R.string.island_preset_neon)};
        Y = bv6VarArr;
        Z = new dg2(bv6VarArr);
    }

    public bv6(String str, int i, int i2) {
        this.X = i2;
    }

    public static bv6 valueOf(String str) {
        return (bv6) Enum.valueOf(bv6.class, str);
    }

    public static bv6[] values() {
        return (bv6[]) Y.clone();
    }
}
