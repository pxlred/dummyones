package com.metrolist.music.ui.theme;

import android.graphics.Bitmap;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.Shapes;
import androidx.compose.material3.Typography;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.palette.graphics.Palette;
import com.google.common.math.IntMath;
import com.materialkolor.DynamicColorSchemeKt;
import com.materialkolor.PaletteStyle;
import com.materialkolor.dynamiccolor.ColorSpec$SpecVersion;
import com.yalantis.ucrop.view.CropImageView;
import dagger.hilt.EntryPoints;
import io.ktor.network.sockets.DatagramKt;
import io.ktor.util.StringValuesKt$$ExternalSyntheticLambda1;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import okio.Path;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class ThemeKt {
    public static final Path.Companion ColorSaver;
    public static final Typography EditorialTypography;
    public static final Typography GlassTypography;
    public static final Shapes EditorialShapes = new Shapes(RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(4.0f), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(12.0f), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(16.0f), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(16.0f));
    public static final Shapes GlassShapes = new Shapes(RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(10.0f), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(14.0f), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(20.0f), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(28.0f), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(36.0f));
    public static final ColorScheme PaperLight = ColorSchemeKt.m285lightColorScheme_VG5OTI$default(-29200683781586944L, -4294967296L, -39792871997440L, -56281801202597888L, -81793357185024L, -44369322860085248L, -4294967296L, -6507103086706688L, -64146500501897216L, -71943889073733632L, -4294967296L, -6507103086706688L, -64146500501897216L, -570693779456000L, -64146500501897216L, -570693779456000L, -64146500501897216L, -7068906283859968L, -40978377460416512L, -29200683781586944L, -57930871075766272L, -2831328340869120L, 0, -33369718341500928L, -8201471979945984L, 0, -570693779456000L, -3679064690786304L, -5374533095653376L, -7068906283859968L, -2265066967662592L, -4294967296L, -9612111038644224L, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 331350016, 65520);
    public static final ColorScheme PaperDark = ColorSchemeKt.m283darkColorScheme_VG5OTI$default(-17343425833598976L, -4294967296L, -29200683781586944L, -39792871997440L, -29200683781586944L, -14418188032802816L, -63583567728345088L, -59062294310551552L, -5091988672086016L, -40577639831830528L, -72022267931918336L, -59062294310551552L, -5091988672086016L, -64711658068508672L, -5091988672086016L, -64711658068508672L, -5091988672086016L, -59062294310551552L, -24591024231809024L, -17343425833598976L, -5091988672086016L, -64711658068508672L, -40978377460416512L, -57931983472295936L, 0, -56237614579056640L, -61886974042046464L, -59062294310551552L, -56237614579056640L, -63299867958575104L, -66124551985037312L, -66124551985037312L, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 331350016, 65520);
    public static final ColorScheme GlassLight = ColorSchemeKt.m285lightColorScheme_VG5OTI$default(-7494000671981568L, -4294967296L, -37580963840000L, -54307052549308416L, -81793357185024L, -20138526125326336L, -4294967296L, 4099788859489910784L, -54307052549308416L, -11745627452997632L, -4294967296L, 3735249262519255040L, -51217321796042752L, -2266179364192256L, -64430187386765312L, -2266179364192256L, -64430187386765312L, 7357501998519812096L, -46350690057977856L, -7494000671981568L, -60192609443774464L, -2266179364192256L, 0, -33071703445733376L, 3682564702585487360L, 0, -4294967296L, -7349874596163616768L, -5476377151177490432L, -3674937300229292032L, -9151314447111815168L, 7421932181611610112L, -7071135371886592L, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 331350016, 65520);
    public static final ColorScheme GlassDark = ColorSchemeKt.m283darkColorScheme_VG5OTI$default(-141441862991872L, -55716643635986432L, -42174972528951296L, -37580963840000L, -7494000671981568L, -78769700208640L, -55694661993365504L, 4683602170602323968L, -37580963840000L, -123488899694592L, -51217321796042752L, 4683620123565621248L, -41901700939776L, -68667739559952384L, -2830228829241344L, -68667739559952384L, -2830228829241344L, 3026418945298006016L, -18657964999049216L, -141441862991872L, -2830228829241344L, -64712761875103744L, -31375114054402048L, 3386706915487645696L, 0, 3746994885677285376L, 1729382252615303168L, 2305843004918726656L, 3026418945298006016L, 1152921500311879680L, 648518342046384128L, -68667739559952384L, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 331350016, 65520);

    static {
        Typography typography = new Typography();
        FontWeight fontWeight = FontWeight.Normal;
        TextStyle textStyle = typography.displayLarge;
        TextStyle textStyleSerif = serif(textStyle, fontWeight, -0.7f);
        TextStyle textStyle2 = typography.displayMedium;
        TextStyle textStyleSerif2 = serif(textStyle2, fontWeight, -0.6f);
        TextStyle textStyle3 = typography.displaySmall;
        TextStyle textStyleSerif3 = serif(textStyle3, fontWeight, -0.5f);
        TextStyle textStyle4 = typography.headlineLarge;
        TextStyle textStyleSerif4 = serif(textStyle4, fontWeight, -0.4f);
        FontWeight fontWeight2 = FontWeight.Medium;
        TextStyle textStyle5 = typography.headlineMedium;
        TextStyle textStyleSerif5 = serif(textStyle5, fontWeight2, -0.2f);
        TextStyle textStyle6 = typography.headlineSmall;
        TextStyle textStyleSerif6 = serif(textStyle6, fontWeight2, CropImageView.DEFAULT_ASPECT_RATIO);
        TextStyle textStyle7 = typography.titleLarge;
        TextStyle textStyleSerif7 = serif(textStyle7, fontWeight2, CropImageView.DEFAULT_ASPECT_RATIO);
        FontWeight fontWeight3 = FontWeight.SemiBold;
        TextStyle textStyle8 = typography.titleMedium;
        TextStyle textStyleSans = sans(textStyle8, fontWeight3, 0.1f);
        TextStyle textStyle9 = typography.titleSmall;
        TextStyle textStyleSans2 = sans(textStyle9, fontWeight3, 0.1f);
        TextStyle textStyle10 = typography.bodyLarge;
        TextStyle textStyleSans3 = sans(textStyle10, fontWeight, CropImageView.DEFAULT_ASPECT_RATIO);
        TextStyle textStyle11 = typography.bodyMedium;
        TextStyle textStyleSans4 = sans(textStyle11, fontWeight, CropImageView.DEFAULT_ASPECT_RATIO);
        TextStyle textStyle12 = typography.bodySmall;
        TextStyle textStyleSans5 = sans(textStyle12, fontWeight, CropImageView.DEFAULT_ASPECT_RATIO);
        TextStyle textStyle13 = typography.labelLarge;
        TextStyle textStyleSans6 = sans(textStyle13, fontWeight3, 0.5f);
        TextStyle textStyle14 = typography.labelMedium;
        TextStyle textStyleSans7 = sans(textStyle14, fontWeight2, 0.9f);
        FontWeight fontWeight4 = FontWeight.Bold;
        TextStyle textStyle15 = typography.labelSmall;
        EditorialTypography = typography.copy(textStyleSerif, textStyleSerif2, textStyleSerif3, textStyleSerif4, textStyleSerif5, textStyleSerif6, textStyleSerif7, textStyleSans, textStyleSans2, textStyleSans3, textStyleSans4, textStyleSans5, textStyleSans6, textStyleSans7, sans(textStyle15, fontWeight4, 1.2f));
        GlassTypography = typography.copy(sans(textStyle, fontWeight4, -1.0f), sans(textStyle2, fontWeight4, -0.8f), sans(textStyle3, fontWeight4, -0.6f), sans(textStyle4, fontWeight4, -0.5f), sans(textStyle5, fontWeight4, -0.4f), sans(textStyle6, fontWeight3, -0.3f), sans(textStyle7, fontWeight3, -0.2f), sans(textStyle8, fontWeight3, CropImageView.DEFAULT_ASPECT_RATIO), sans(textStyle9, fontWeight3, CropImageView.DEFAULT_ASPECT_RATIO), sans(textStyle10, fontWeight, CropImageView.DEFAULT_ASPECT_RATIO), sans(textStyle11, fontWeight, CropImageView.DEFAULT_ASPECT_RATIO), sans(textStyle12, fontWeight, CropImageView.DEFAULT_ASPECT_RATIO), sans(textStyle13, fontWeight3, 0.2f), sans(textStyle14, fontWeight2, 0.4f), sans(textStyle15, fontWeight4, 0.8f));
        ColorSaver = new Path.Companion((byte) 6);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01b4  */
    /* renamed from: MetrolistTheme-T042LqI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1515MetrolistThemeT042LqI(boolean z, boolean z2, long j, UiStyle uiStyle, ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i, final int i2) {
        int i3;
        boolean z3;
        int i4;
        long j2;
        int i5;
        final ComposableLambdaImpl composableLambdaImpl2;
        GapComposer gapComposer;
        final UiStyle uiStyle2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        boolean z4;
        UiStyle uiStyle3;
        long j3;
        boolean z5;
        int i6;
        UiStyle uiStyle4;
        int i7;
        ColorScheme colorSchemeM280copy_VG5OTI$default;
        boolean z6;
        boolean zChanged;
        Object objRememberedValue;
        ColorScheme colorSchemeM280copy_VG5OTI$default2;
        final boolean z7 = z;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(224682706);
        if ((i & 6) == 0) {
            i3 = (gapComposer2.changed(z7) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                z3 = z2;
                i3 |= gapComposer2.changed(z3) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    j2 = j;
                    i3 |= gapComposer2.changed(j2) ? 256 : 128;
                }
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    i3 |= gapComposer2.changed(uiStyle == null ? -1 : uiStyle.ordinal()) ? 2048 : 1024;
                }
                if ((i & 24576) == 0) {
                    i3 |= gapComposer2.changedInstance(composableLambdaImpl) ? 16384 : 8192;
                }
                if (gapComposer2.shouldExecute(i3 & 1, (i3 & 9363) != 9362)) {
                    gapComposer2.startDefaults();
                    if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                        if (i8 != 0) {
                            z3 = false;
                        }
                        if (i4 != 0) {
                            j2 = -17343425833598976L;
                        }
                        if (i5 != 0) {
                            z4 = z3;
                            uiStyle3 = UiStyle.EDITORIAL;
                            j3 = j2;
                        }
                        gapComposer2.endDefaults();
                        boolean z8 = uiStyle3 != UiStyle.GLASS;
                        if (ULong.m1869equalsimpl0(j3, -17343425833598976L)) {
                            gapComposer2.startReplaceGroup(1964094932);
                            z5 = z8;
                            i6 = i3;
                            uiStyle4 = uiStyle3;
                            i7 = 32;
                            ColorScheme colorSchemeM928rememberDynamicColorSchemeUQznLDA = DynamicColorSchemeKt.m928rememberDynamicColorSchemeUQznLDA(j3, z, false, null, null, null, null, null, null, PaletteStyle.TonalSpot, 0.0d, ColorSpec$SpecVersion.SPEC_2025, null, null, gapComposer2, ((i3 >> 6) & 14) | 805306368 | ((i3 << 3) & 112), 48, 13820);
                            j2 = j3;
                            z7 = z;
                            gapComposer = gapComposer2;
                            if (z5) {
                                colorSchemeM280copy_VG5OTI$default = z7 ? ColorScheme.m280copy_VG5OTI$default(colorSchemeM928rememberDynamicColorSchemeUQznLDA, 3386706915487645696L, 1729382252615303168L, 2305843004918726656L, 3026418945298006016L, 1152921500311879680L, 648518342046384128L, 2013265919, 65520) : ColorScheme.m280copy_VG5OTI$default(colorSchemeM928rememberDynamicColorSchemeUQznLDA, 3682564702585487360L, -7349874596163616768L, -5476377151177490432L, -3674937300229292032L, -9151314447111815168L, 7421932181611610112L, 2013265919, 65520);
                            } else {
                                colorSchemeM280copy_VG5OTI$default = colorSchemeM928rememberDynamicColorSchemeUQznLDA;
                            }
                            z6 = false;
                            gapComposer.end(false);
                        } else {
                            gapComposer2.startReplaceGroup(1963912962);
                            gapComposer2.end(false);
                            colorSchemeM280copy_VG5OTI$default = (z8 && z) ? GlassDark : z8 ? GlassLight : z ? PaperDark : PaperLight;
                            j2 = j3;
                            gapComposer = gapComposer2;
                            i6 = i3;
                            i7 = 32;
                            uiStyle4 = uiStyle3;
                            z5 = z8;
                            z6 = false;
                            z7 = z;
                        }
                        zChanged = gapComposer.changed(colorSchemeM280copy_VG5OTI$default) | ((i6 & 112) != i7 ? true : z6) | (((((i6 & 14) ^ 6) > 4 || !gapComposer.changed(z7)) && (i6 & 6) != 4) ? z6 : true);
                        objRememberedValue = gapComposer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                            if (z7 || !z4) {
                                colorSchemeM280copy_VG5OTI$default2 = colorSchemeM280copy_VG5OTI$default;
                            } else {
                                colorSchemeM280copy_VG5OTI$default.getClass();
                                colorSchemeM280copy_VG5OTI$default2 = ColorScheme.m280copy_VG5OTI$default(colorSchemeM280copy_VG5OTI$default, 0L, 0L, 0L, 0L, 0L, 0L, -40961, DatagramKt.MAX_DATAGRAM_SIZE);
                            }
                            gapComposer.updateRememberedValue(colorSchemeM280copy_VG5OTI$default2);
                            objRememberedValue = colorSchemeM280copy_VG5OTI$default2;
                        }
                        UiStyle uiStyle5 = uiStyle4;
                        composableLambdaImpl2 = composableLambdaImpl;
                        Stack.CompositionLocalProvider(UiStyleKt.LocalUiStyle.defaultProvidedValue$runtime(uiStyle5), Expect_jvmKt.rememberComposableLambda(1071765010, new StringValuesKt$$ExternalSyntheticLambda1((ColorScheme) objRememberedValue, z5, composableLambdaImpl2), gapComposer), gapComposer, 56);
                        uiStyle2 = uiStyle5;
                        z3 = z4;
                    } else {
                        gapComposer2.skipToGroupEnd();
                    }
                    z4 = z3;
                    j3 = j2;
                    uiStyle3 = uiStyle;
                    gapComposer2.endDefaults();
                    if (uiStyle3 != UiStyle.GLASS) {
                    }
                    if (ULong.m1869equalsimpl0(j3, -17343425833598976L)) {
                    }
                    if (((i6 & 14) ^ 6) > 4) {
                        zChanged = gapComposer.changed(colorSchemeM280copy_VG5OTI$default) | ((i6 & 112) != i7 ? true : z6) | (((((i6 & 14) ^ 6) > 4 || !gapComposer.changed(z7)) && (i6 & 6) != 4) ? z6 : true);
                        objRememberedValue = gapComposer.rememberedValue();
                        if (zChanged) {
                            if (z7) {
                                colorSchemeM280copy_VG5OTI$default2 = colorSchemeM280copy_VG5OTI$default;
                                gapComposer.updateRememberedValue(colorSchemeM280copy_VG5OTI$default2);
                                objRememberedValue = colorSchemeM280copy_VG5OTI$default2;
                                UiStyle uiStyle52 = uiStyle4;
                                composableLambdaImpl2 = composableLambdaImpl;
                                Stack.CompositionLocalProvider(UiStyleKt.LocalUiStyle.defaultProvidedValue$runtime(uiStyle52), Expect_jvmKt.rememberComposableLambda(1071765010, new StringValuesKt$$ExternalSyntheticLambda1((ColorScheme) objRememberedValue, z5, composableLambdaImpl2), gapComposer), gapComposer, 56);
                                uiStyle2 = uiStyle52;
                                z3 = z4;
                            }
                        }
                    } else {
                        zChanged = gapComposer.changed(colorSchemeM280copy_VG5OTI$default) | ((i6 & 112) != i7 ? true : z6) | (((((i6 & 14) ^ 6) > 4 || !gapComposer.changed(z7)) && (i6 & 6) != 4) ? z6 : true);
                        objRememberedValue = gapComposer.rememberedValue();
                        if (zChanged) {
                        }
                    }
                } else {
                    composableLambdaImpl2 = composableLambdaImpl;
                    gapComposer = gapComposer2;
                    gapComposer.skipToGroupEnd();
                    uiStyle2 = uiStyle;
                }
                final long j4 = j2;
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    final boolean z9 = z3;
                    recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.theme.ThemeKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            ThemeKt.m1515MetrolistThemeT042LqI(z7, z9, j4, uiStyle2, composableLambdaImpl2, (Composer) obj, Stack.updateChangedFlags(i | 1), i2);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 384;
            j2 = j;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            if ((i & 24576) == 0) {
            }
            if (gapComposer2.shouldExecute(i3 & 1, (i3 & 9363) != 9362)) {
            }
            final long j42 = j2;
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        z3 = z2;
        i4 = i2 & 4;
        if (i4 != 0) {
        }
        j2 = j;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        if ((i & 24576) == 0) {
        }
        if (gapComposer2.shouldExecute(i3 & 1, (i3 & 9363) != 9362)) {
        }
        final long j422 = j2;
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    public static final long extractThemeColor(Bitmap bitmap) {
        Palette.Builder builder = new Palette.Builder(bitmap);
        builder.mMaxColors = (byte) 8;
        Palette paletteGenerate = builder.generate();
        int iM498toArgb8_81llA = ColorKt.m498toArgb8_81llA(-17343425833598976L);
        List<Palette.Swatch> listUnmodifiableList = Collections.unmodifiableList(paletteGenerate.mSwatches);
        listUnmodifiableList.getClass();
        int iMapCapacity = MapsKt__MapsKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listUnmodifiableList, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (Palette.Swatch swatch : listUnmodifiableList) {
            linkedHashMap.put(Integer.valueOf(swatch.mRgb), Integer.valueOf(swatch.mPopulation));
        }
        return ((Number) CollectionsKt.first((List) EntryPoints.score(linkedHashMap, 1, Integer.valueOf(iM498toArgb8_81llA), true))).intValue() << 32;
    }

    public static final TextStyle sans(TextStyle textStyle, FontWeight fontWeight, float f) {
        return TextStyle.m750copyp1EtxEg$default(textStyle, 0L, 0L, fontWeight, null, FontKt.DmSansFamily, null, IntMath.pack(4294967296L, f), 0L, null, null, 16777051);
    }

    public static final TextStyle serif(TextStyle textStyle, FontWeight fontWeight, float f) {
        return TextStyle.m750copyp1EtxEg$default(textStyle, 0L, 0L, fontWeight, null, FontKt.NewsreaderFamily, null, IntMath.pack(4294967296L, f), 0L, null, null, 16777051);
    }
}
