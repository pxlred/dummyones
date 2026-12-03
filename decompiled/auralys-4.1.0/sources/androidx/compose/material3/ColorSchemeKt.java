package androidx.compose.material3;

import androidx.compose.foundation.ScrollKt$$ExternalSyntheticLambda0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.websocket.ControlFramesKt;
import io.ktor.websocket.WebSocketDeflateExtensionKt;
import kotlin.ULong;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class ColorSchemeKt {
    public static final StaticProvidableCompositionLocal LocalTonalElevationEnabled = new StaticProvidableCompositionLocal(new ScrollKt$$ExternalSyntheticLambda0(7), (byte) 0);

    /* renamed from: contentColorFor-4WTKRHQ, reason: not valid java name */
    public static final long m281contentColorFor4WTKRHQ(ColorScheme colorScheme, long j) {
        long j2 = colorScheme.primary;
        long j3 = colorScheme.onTertiaryFixed;
        long j4 = colorScheme.onSecondaryFixed;
        long j5 = colorScheme.onPrimaryFixed;
        long j6 = colorScheme.onSurface;
        if (ULong.m1869equalsimpl0(j, j2)) {
            return colorScheme.onPrimary;
        }
        if (ULong.m1869equalsimpl0(j, colorScheme.secondary)) {
            return colorScheme.onSecondary;
        }
        if (ULong.m1869equalsimpl0(j, colorScheme.tertiary)) {
            return colorScheme.onTertiary;
        }
        if (ULong.m1869equalsimpl0(j, colorScheme.background)) {
            return colorScheme.onBackground;
        }
        if (ULong.m1869equalsimpl0(j, colorScheme.error)) {
            return colorScheme.onError;
        }
        if (ULong.m1869equalsimpl0(j, colorScheme.primaryContainer)) {
            return colorScheme.onPrimaryContainer;
        }
        if (ULong.m1869equalsimpl0(j, colorScheme.secondaryContainer)) {
            return colorScheme.onSecondaryContainer;
        }
        if (ULong.m1869equalsimpl0(j, colorScheme.tertiaryContainer)) {
            return colorScheme.onTertiaryContainer;
        }
        if (ULong.m1869equalsimpl0(j, colorScheme.errorContainer)) {
            return colorScheme.onErrorContainer;
        }
        if (ULong.m1869equalsimpl0(j, colorScheme.inverseSurface)) {
            return colorScheme.inverseOnSurface;
        }
        if (!ULong.m1869equalsimpl0(j, colorScheme.surface)) {
            if (ULong.m1869equalsimpl0(j, colorScheme.surfaceVariant)) {
                return colorScheme.onSurfaceVariant;
            }
            if (!ULong.m1869equalsimpl0(j, colorScheme.surfaceBright) && !ULong.m1869equalsimpl0(j, colorScheme.surfaceContainer) && !ULong.m1869equalsimpl0(j, colorScheme.surfaceContainerHigh) && !ULong.m1869equalsimpl0(j, colorScheme.surfaceContainerHighest) && !ULong.m1869equalsimpl0(j, colorScheme.surfaceContainerLow) && !ULong.m1869equalsimpl0(j, colorScheme.surfaceContainerLowest) && !ULong.m1869equalsimpl0(j, colorScheme.surfaceDim)) {
                return (ULong.m1869equalsimpl0(j, colorScheme.primaryFixed) || ULong.m1869equalsimpl0(j, colorScheme.primaryFixedDim)) ? j5 : (ULong.m1869equalsimpl0(j, colorScheme.secondaryFixed) || ULong.m1869equalsimpl0(j, colorScheme.secondaryFixedDim)) ? j4 : (ULong.m1869equalsimpl0(j, colorScheme.tertiaryFixed) || ULong.m1869equalsimpl0(j, colorScheme.tertiaryFixedDim)) ? j3 : ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, ColorSpaces.Unspecified);
            }
        }
        return j6;
    }

    /* renamed from: contentColorFor-ek8zF_U, reason: not valid java name */
    public static final long m282contentColorForek8zF_U(long j, Composer composer) {
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startReplaceGroup(89374138);
        long jM281contentColorFor4WTKRHQ = m281contentColorFor4WTKRHQ(((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme, j);
        if (jM281contentColorFor4WTKRHQ == 16) {
            jM281contentColorFor4WTKRHQ = ((Color) gapComposer.consume(ContentColorKt.LocalContentColor)).value;
        }
        gapComposer.end(false);
        return jM281contentColorFor4WTKRHQ;
    }

    /* renamed from: darkColorScheme-_VG5OTI$default, reason: not valid java name */
    public static ColorScheme m283darkColorScheme_VG5OTI$default(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, int i, int i2) {
        return new ColorScheme(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, ColorKt.Color$default(242, 184, 181), ColorKt.Color$default(96, 20, 16), ColorKt.Color$default(140, 29, 24), ColorKt.Color$default(249, 222, 220), j23, j24, (i & WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE) != 0 ? ColorKt.Color$default(0, 0, 0) : j25, j26, j32, j27, j28, j29, j30, j31, (i2 & 16) != 0 ? ColorKt.Color$default(234, 221, 255) : j33, (i2 & 32) != 0 ? ColorKt.Color$default(208, 188, 255) : j34, (i2 & 64) != 0 ? ColorKt.Color$default(33, 0, 93) : j35, (i2 & 128) != 0 ? ColorKt.Color$default(79, 55, 139) : j36, (i2 & 256) != 0 ? ColorKt.Color$default(232, 222, 248) : j37, (i2 & 512) != 0 ? ColorKt.Color$default(204, 194, 220) : j38, (i2 & 1024) != 0 ? ColorKt.Color$default(29, 25, 43) : j39, (i2 & 2048) != 0 ? ColorKt.Color$default(74, 68, 88) : j40, (i2 & 4096) != 0 ? ColorKt.Color$default(255, 216, 228) : j41, (i2 & 8192) != 0 ? ColorKt.Color$default(239, 184, 200) : j42, (i2 & 16384) != 0 ? ColorKt.Color$default(49, 17, 29) : j43, (i2 & 32768) != 0 ? ColorKt.Color$default(99, 59, 72) : j44);
    }

    /* renamed from: fromToken-_Htp75A, reason: not valid java name */
    public static final long m284fromToken_Htp75A(ColorScheme colorScheme, int i) {
        return i == 0 ? colorScheme.background : i == 1 ? colorScheme.error : i == 2 ? colorScheme.errorContainer : i == 3 ? colorScheme.inverseOnSurface : i == 4 ? colorScheme.inversePrimary : i == 5 ? colorScheme.inverseSurface : i == 6 ? colorScheme.onBackground : i == 7 ? colorScheme.onError : i == 8 ? colorScheme.onErrorContainer : i == 9 ? colorScheme.onPrimary : i == 10 ? colorScheme.onPrimaryContainer : i == 13 ? colorScheme.onSecondary : i == 14 ? colorScheme.onSecondaryContainer : i == 17 ? colorScheme.onSurface : i == 18 ? colorScheme.onSurfaceVariant : i == 42 ? colorScheme.surfaceTint : i == 19 ? colorScheme.onTertiary : i == 20 ? colorScheme.onTertiaryContainer : i == 23 ? colorScheme.outline : i == 24 ? colorScheme.outlineVariant : i == 25 ? colorScheme.primary : i == 26 ? colorScheme.primaryContainer : i == 29 ? colorScheme.scrim : i == 30 ? colorScheme.secondary : i == 31 ? colorScheme.secondaryContainer : i == 34 ? colorScheme.surface : i == 43 ? colorScheme.surfaceVariant : i == 35 ? colorScheme.surfaceBright : i == 36 ? colorScheme.surfaceContainer : i == 37 ? colorScheme.surfaceContainerHigh : i == 38 ? colorScheme.surfaceContainerHighest : i == 39 ? colorScheme.surfaceContainerLow : i == 40 ? colorScheme.surfaceContainerLowest : i == 41 ? colorScheme.surfaceDim : i == 44 ? colorScheme.tertiary : i == 45 ? colorScheme.tertiaryContainer : i == 27 ? colorScheme.primaryFixed : i == 28 ? colorScheme.primaryFixedDim : i == 11 ? colorScheme.onPrimaryFixed : i == 12 ? colorScheme.onPrimaryFixedVariant : i == 32 ? colorScheme.secondaryFixed : i == 33 ? colorScheme.secondaryFixedDim : i == 15 ? colorScheme.onSecondaryFixed : i == 16 ? colorScheme.onSecondaryFixedVariant : i == 46 ? colorScheme.tertiaryFixed : i == 47 ? colorScheme.tertiaryFixedDim : i == 21 ? colorScheme.onTertiaryFixed : i == 22 ? colorScheme.onTertiaryFixedVariant : ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, ColorSpaces.Unspecified);
    }

    public static final long getValue(int i, Composer composer) {
        return m284fromToken_Htp75A(((MaterialTheme$Values) ((GapComposer) composer).consume(MaterialThemeKt._localMaterialTheme)).colorScheme, i);
    }

    /* renamed from: lightColorScheme-_VG5OTI$default, reason: not valid java name */
    public static ColorScheme m285lightColorScheme_VG5OTI$default(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, int i, int i2) {
        int i3;
        long jColor$default;
        long j46;
        long j47;
        long j48;
        long j49;
        long j50;
        long j51;
        long j52;
        long j53;
        long j54;
        long j55;
        long j56;
        long j57;
        long j58;
        long j59;
        long j60;
        long j61;
        long j62;
        long jColor$default2;
        long jColor$default3 = ColorKt.Color$default(232, 222, 248);
        long jColor$default4 = ColorKt.Color$default(33, 0, 93);
        long jColor$default5 = ColorKt.Color$default(49, 17, 29);
        long jColor$default6 = ColorKt.Color$default(29, 25, 43);
        long jColor$default7 = ColorKt.Color$default(255, 216, 228);
        long jColor$default8 = ColorKt.Color$default(208, 188, 255);
        long jColor$default9 = ColorKt.Color$default(234, 221, 255);
        long jColor$default10 = ColorKt.Color$default(254, 247, 255);
        long jColor$default11 = ColorKt.Color$default(255, 255, 255);
        long jColor$default12 = ColorKt.Color$default(29, 27, 32);
        long jColor$default13 = (i & 1) != 0 ? ColorKt.Color$default(103, 80, 164) : j;
        long j63 = (i & 2) != 0 ? jColor$default11 : j2;
        long j64 = (i & 4) != 0 ? jColor$default9 : j3;
        long j65 = (i & 8) != 0 ? jColor$default4 : j4;
        long j66 = (i & 16) != 0 ? jColor$default8 : j5;
        long jColor$default14 = (i & 32) != 0 ? ColorKt.Color$default(98, 91, 113) : j6;
        long j67 = (i & 64) != 0 ? jColor$default11 : j7;
        long j68 = (i & 128) != 0 ? jColor$default3 : j8;
        long j69 = (i & 256) != 0 ? jColor$default6 : j9;
        long jColor$default15 = (i & 512) != 0 ? ColorKt.Color$default(ControlFramesKt.MAX_CONTROL_FRAME_PAYLOAD_SIZE, 82, 96) : j10;
        long j70 = (i & 1024) != 0 ? jColor$default11 : j11;
        long j71 = (i & 2048) != 0 ? jColor$default7 : j12;
        long j72 = (i & 4096) != 0 ? jColor$default5 : j13;
        long j73 = (i & 8192) != 0 ? jColor$default10 : j14;
        long j74 = (i & 16384) != 0 ? jColor$default12 : j15;
        long j75 = (i & 32768) != 0 ? jColor$default10 : j16;
        if ((65536 & i) == 0) {
            jColor$default12 = j17;
        }
        if ((131072 & i) != 0) {
            i3 = 32768;
            jColor$default = ColorKt.Color$default(231, 224, 236);
        } else {
            i3 = 32768;
            jColor$default = j18;
        }
        long jColor$default16 = (262144 & i) != 0 ? ColorKt.Color$default(73, 69, 79) : j19;
        long j76 = (524288 & i) != 0 ? jColor$default13 : j20;
        long jColor$default17 = (1048576 & i) != 0 ? ColorKt.Color$default(50, 47, 53) : j21;
        long jColor$default18 = (2097152 & i) != 0 ? ColorKt.Color$default(245, 239, 247) : j22;
        long jColor$default19 = ColorKt.Color$default(179, 38, 30);
        long jColor$default20 = ColorKt.Color$default(249, 222, 220);
        long jColor$default21 = (33554432 & i) != 0 ? ColorKt.Color$default(65, 14, 11) : j23;
        long jColor$default22 = (67108864 & i) != 0 ? ColorKt.Color$default(121, 116, 126) : j24;
        long jColor$default23 = (134217728 & i) != 0 ? ColorKt.Color$default(202, 196, 208) : j25;
        long jColor$default24 = (268435456 & i) != 0 ? ColorKt.Color$default(0, 0, 0) : j26;
        long j77 = (536870912 & i) != 0 ? jColor$default10 : j27;
        long jColor$default25 = (1073741824 & i) != 0 ? ColorKt.Color$default(243, 237, 247) : j28;
        long jColor$default26 = (i & Integer.MIN_VALUE) != 0 ? ColorKt.Color$default(236, 230, 240) : j29;
        long jColor$default27 = (i2 & 1) != 0 ? ColorKt.Color$default(230, 224, 233) : j30;
        long jColor$default28 = (i2 & 2) != 0 ? ColorKt.Color$default(247, 242, 250) : j31;
        long j78 = (i2 & 4) != 0 ? jColor$default11 : j32;
        long jColor$default29 = (i2 & 8) != 0 ? ColorKt.Color$default(222, 216, 225) : j33;
        long j79 = (i2 & 16) != 0 ? jColor$default9 : j34;
        long j80 = (i2 & 32) != 0 ? jColor$default8 : j35;
        long j81 = (i2 & 64) != 0 ? jColor$default4 : j36;
        long jColor$default30 = (i2 & 128) != 0 ? ColorKt.Color$default(79, 55, 139) : j37;
        long j82 = (i2 & 256) != 0 ? jColor$default3 : j38;
        long jColor$default31 = (i2 & 512) != 0 ? ColorKt.Color$default(204, 194, 220) : j39;
        long j83 = (i2 & 1024) != 0 ? jColor$default6 : j40;
        long jColor$default32 = (i2 & 2048) != 0 ? ColorKt.Color$default(74, 68, 88) : j41;
        long j84 = (i2 & 4096) != 0 ? jColor$default7 : j42;
        long jColor$default33 = (i2 & 8192) != 0 ? ColorKt.Color$default(239, 184, 200) : j43;
        long j85 = (i2 & 16384) != 0 ? jColor$default5 : j44;
        if ((i2 & i3) != 0) {
            j46 = jColor$default12;
            j47 = jColor$default13;
            j48 = j63;
            j49 = j64;
            j50 = j65;
            j51 = j66;
            j52 = jColor$default14;
            j53 = j67;
            j54 = j68;
            j55 = j69;
            j56 = jColor$default15;
            j57 = j70;
            j58 = j71;
            j59 = j72;
            j60 = j73;
            j61 = j74;
            j62 = j75;
            jColor$default2 = ColorKt.Color$default(99, 59, 72);
        } else {
            j46 = jColor$default12;
            j47 = jColor$default13;
            j48 = j63;
            j49 = j64;
            j50 = j65;
            j51 = j66;
            j52 = jColor$default14;
            j53 = j67;
            j54 = j68;
            j55 = j69;
            j56 = jColor$default15;
            j57 = j70;
            j58 = j71;
            j59 = j72;
            j60 = j73;
            j61 = j74;
            j62 = j75;
            jColor$default2 = j45;
        }
        return new ColorScheme(j47, j48, j49, j50, j51, j52, j53, j54, j55, j56, j57, j58, j59, j60, j61, j62, j46, jColor$default, jColor$default16, j76, jColor$default17, jColor$default18, jColor$default19, jColor$default11, jColor$default20, jColor$default21, jColor$default22, jColor$default23, jColor$default24, j77, jColor$default29, jColor$default25, jColor$default26, jColor$default27, jColor$default28, j78, j79, j80, j81, jColor$default30, j82, jColor$default31, j83, jColor$default32, j84, jColor$default33, j85, jColor$default2);
    }
}
