package com.metrolist.music.constants;

import kotlin.enums.EnumEntriesList;
import okio.Path;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class DensityScale {
    public static final /* synthetic */ EnumEntriesList $ENTRIES;
    public static final /* synthetic */ DensityScale[] $VALUES;
    public static final Path.Companion Companion;
    public static final DensityScale NATIVE;
    public final String label;
    public final float value;

    static {
        DensityScale densityScale = new DensityScale("LARGE", 0, 1.25f, "Large (125%)");
        DensityScale densityScale2 = new DensityScale("SLIGHTLY_LARGE", 1, 1.15f, "Slightly Large (115%)");
        DensityScale densityScale3 = new DensityScale("NATIVE", 2, 1.0f, "Native (100%)");
        NATIVE = densityScale3;
        DensityScale[] densityScaleArr = {densityScale, densityScale2, densityScale3, new DensityScale("SLIGHTLY_COMPACT", 3, 0.85f, "Slightly Compact (85%)"), new DensityScale("COMPACT", 4, 0.75f, "Compact (75%)"), new DensityScale("VERY_COMPACT", 5, 0.65f, "Very Compact (65%)"), new DensityScale("ULTRA_COMPACT", 6, 0.55f, "Ultra Compact (55%)")};
        $VALUES = densityScaleArr;
        $ENTRIES = new EnumEntriesList(densityScaleArr);
        Companion = new Path.Companion((byte) 5);
    }

    public DensityScale(String str, int i, float f, String str2) {
        this.value = f;
        this.label = str2;
    }

    public static DensityScale valueOf(String str) {
        return (DensityScale) Enum.valueOf(DensityScale.class, str);
    }

    public static DensityScale[] values() {
        return (DensityScale[]) $VALUES.clone();
    }
}
