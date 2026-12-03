package com.materialkolor.dynamiccolor;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import com.materialkolor.scheme.DynamicScheme;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class DynamicColor {
    public final Function1 background;
    public final Function1 chromaMultiplier;
    public final Function1 contrastCurve;
    public final HashMap hctCache;
    public final boolean isBackground;
    public final String name;
    public final Function1 opacity;
    public final Function1 palette;
    public final Function1 secondBackground;
    public final Function1 tone;
    public final Function1 toneDeltaPair;

    public DynamicColor(String str, Function1 function1, Function1 function12, boolean z, Function1 function13, Function1 function14, Function1 function15, Function1 function16, Function1 function17, Function1 function18) {
        str.getClass();
        function1.getClass();
        this.name = str;
        this.palette = function1;
        this.tone = function12;
        this.isBackground = z;
        this.chromaMultiplier = function13;
        this.background = function14;
        this.secondBackground = function15;
        this.contrastCurve = function16;
        this.toneDeltaPair = function17;
        this.opacity = function18;
        this.hctCache = new HashMap();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DynamicColor)) {
            return false;
        }
        DynamicColor dynamicColor = (DynamicColor) obj;
        return Intrinsics.areEqual(this.name, dynamicColor.name) && Intrinsics.areEqual(this.palette, dynamicColor.palette) && this.tone.equals(dynamicColor.tone) && this.isBackground == dynamicColor.isBackground && Intrinsics.areEqual(this.chromaMultiplier, dynamicColor.chromaMultiplier) && Intrinsics.areEqual(this.background, dynamicColor.background) && Intrinsics.areEqual(this.secondBackground, dynamicColor.secondBackground) && Intrinsics.areEqual(this.contrastCurve, dynamicColor.contrastCurve) && Intrinsics.areEqual(this.toneDeltaPair, dynamicColor.toneDeltaPair) && Intrinsics.areEqual(this.opacity, dynamicColor.opacity);
    }

    public final double getTone(DynamicScheme dynamicScheme) {
        dynamicScheme.getClass();
        return (dynamicScheme.specVersion == ColorSpec$SpecVersion.SPEC_2025 ? ColorSpecs.SPEC_2025 : ColorSpecs.SPEC_2021).getTone(this, dynamicScheme);
    }

    public final int hashCode() {
        int iM = IntIntPair$$ExternalSyntheticOutline0.m((this.tone.hashCode() + ((this.palette.hashCode() + (this.name.hashCode() * 31)) * 31)) * 31, this.isBackground, 31);
        Function1 function1 = this.chromaMultiplier;
        int iHashCode = (iM + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1 function12 = this.background;
        int iHashCode2 = (iHashCode + (function12 == null ? 0 : function12.hashCode())) * 31;
        Function1 function13 = this.secondBackground;
        int iHashCode3 = (iHashCode2 + (function13 == null ? 0 : function13.hashCode())) * 31;
        Function1 function14 = this.contrastCurve;
        int iHashCode4 = (iHashCode3 + (function14 == null ? 0 : function14.hashCode())) * 31;
        Function1 function15 = this.toneDeltaPair;
        int iHashCode5 = (iHashCode4 + (function15 == null ? 0 : function15.hashCode())) * 31;
        Function1 function16 = this.opacity;
        return iHashCode5 + (function16 != null ? function16.hashCode() : 0);
    }

    public final DynamicColor$Companion$Builder toBuilder() {
        DynamicColor$Companion$Builder dynamicColor$Companion$Builder = new DynamicColor$Companion$Builder();
        String str = this.name;
        str.getClass();
        dynamicColor$Companion$Builder.name = str;
        Function1 function1 = this.palette;
        function1.getClass();
        dynamicColor$Companion$Builder.palette = function1;
        dynamicColor$Companion$Builder.tone = this.tone;
        dynamicColor$Companion$Builder.isBackground = this.isBackground;
        dynamicColor$Companion$Builder.chromaMultiplier = this.chromaMultiplier;
        dynamicColor$Companion$Builder.background = this.background;
        dynamicColor$Companion$Builder.secondBackground = this.secondBackground;
        dynamicColor$Companion$Builder.contrastCurve = this.contrastCurve;
        dynamicColor$Companion$Builder.toneDeltaPair = this.toneDeltaPair;
        dynamicColor$Companion$Builder.opacity = this.opacity;
        return dynamicColor$Companion$Builder;
    }

    public final String toString() {
        return "DynamicColor(name=" + this.name + ", palette=" + this.palette + ", tone=" + this.tone + ", isBackground=" + this.isBackground + ", chromaMultiplier=" + this.chromaMultiplier + ", background=" + this.background + ", secondBackground=" + this.secondBackground + ", contrastCurve=" + this.contrastCurve + ", toneDeltaPair=" + this.toneDeltaPair + ", opacity=" + this.opacity + ")";
    }
}
