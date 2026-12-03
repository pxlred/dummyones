package androidx.compose.material3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Stack;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathParserKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class IconKt {
    public static final Modifier DefaultIconSizeModifier = SizeKt.m151size3ABfNKs(Modifier.Companion.$$INSTANCE, 24.0f);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x015b  */
    /* renamed from: Icon-ww6aTOc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m290Iconww6aTOc(Painter painter, String str, Modifier modifier, long j, Composer composer, int i, int i2) {
        int i3;
        Modifier modifier2;
        long j2;
        Modifier modifier3;
        long j3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        long j4;
        boolean z;
        Object objRememberedValue;
        Modifier modifier4;
        boolean z2;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-2142239481);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? gapComposer.changed(painter) : gapComposer.changedInstance(painter) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gapComposer.changed(str) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= gapComposer.changed(modifier2) ? 256 : 128;
            }
            if ((i & 3072) != 0) {
                j2 = j;
                i3 |= ((i2 & 8) == 0 && gapComposer.changed(j2)) ? 2048 : 1024;
            } else {
                j2 = j;
            }
            if (gapComposer.shouldExecute(i3 & 1, (i3 & 1171) == 1170)) {
                gapComposer.skipToGroupEnd();
                modifier3 = modifier2;
                j3 = j2;
            } else {
                gapComposer.startDefaults();
                int i5 = i & 1;
                Modifier modifier5 = Modifier.Companion.$$INSTANCE;
                if (i5 == 0 || gapComposer.getDefaultsInvalid()) {
                    if (i4 != 0) {
                        modifier2 = modifier5;
                    }
                    if ((i2 & 8) != 0) {
                        j2 = ((Color) gapComposer.consume(ContentColorKt.LocalContentColor)).value;
                        i3 &= -7169;
                    }
                    j4 = j2;
                    Modifier modifier6 = modifier2;
                    gapComposer.endDefaults();
                    z = (((i3 & 7168) ^ 3072) <= 2048 && gapComposer.changed(j4)) || (i3 & 3072) == 2048;
                    objRememberedValue = gapComposer.rememberedValue();
                    NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                    if (z || objRememberedValue == neverEqualPolicy) {
                        objRememberedValue = !ULong.m1869equalsimpl0(j4, ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, ColorSpaces.Unspecified)) ? null : new BlendModeColorFilter(j4, 5);
                        gapComposer.updateRememberedValue(objRememberedValue);
                    }
                    BlendModeColorFilter blendModeColorFilter = (BlendModeColorFilter) objRememberedValue;
                    if (str == null) {
                        gapComposer.startReplaceGroup(-537002883);
                        boolean z3 = (i3 & 112) == 32;
                        Object objRememberedValue2 = gapComposer.rememberedValue();
                        if (z3 || objRememberedValue2 == neverEqualPolicy) {
                            z2 = false;
                            objRememberedValue2 = new IconKt$$ExternalSyntheticLambda1(str, 0 == true ? 1 : 0);
                            gapComposer.updateRememberedValue(objRememberedValue2);
                        } else {
                            z2 = false;
                        }
                        Modifier modifierSemantics = SemanticsModifierKt.semantics(modifier5, z2, (Function1) objRememberedValue2);
                        gapComposer.end(z2);
                        modifier4 = modifierSemantics;
                    } else {
                        gapComposer.startReplaceGroup(-536844101);
                        gapComposer.end(false);
                        modifier4 = modifier5;
                    }
                    if (Size.m447equalsimpl0(painter.mo573getIntrinsicSizeNHjbRc(), 9205357640488583168L)) {
                        long jMo573getIntrinsicSizeNHjbRc = painter.mo573getIntrinsicSizeNHjbRc();
                        if (Float.isInfinite(Float.intBitsToFloat((int) (jMo573getIntrinsicSizeNHjbRc >> 32))) && Float.isInfinite(Float.intBitsToFloat((int) (jMo573getIntrinsicSizeNHjbRc & 4294967295L)))) {
                            modifier5 = DefaultIconSizeModifier;
                        }
                        BoxKt.Box(ClipKt.paint$default(modifier6.then(modifier5), painter, ContentScale.Companion.Fit, CropImageView.DEFAULT_ASPECT_RATIO, blendModeColorFilter, 22).then(modifier4), gapComposer, 0);
                        modifier3 = modifier6;
                        j3 = j4;
                    }
                } else {
                    gapComposer.skipToGroupEnd();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    j4 = j2;
                    Modifier modifier62 = modifier2;
                    gapComposer.endDefaults();
                    if (((i3 & 7168) ^ 3072) <= 2048) {
                        objRememberedValue = gapComposer.rememberedValue();
                        NeverEqualPolicy neverEqualPolicy2 = Composer.Companion.Empty;
                        if (z) {
                            objRememberedValue = !ULong.m1869equalsimpl0(j4, ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, ColorSpaces.Unspecified)) ? null : new BlendModeColorFilter(j4, 5);
                            gapComposer.updateRememberedValue(objRememberedValue);
                            BlendModeColorFilter blendModeColorFilter2 = (BlendModeColorFilter) objRememberedValue;
                            if (str == null) {
                            }
                            if (Size.m447equalsimpl0(painter.mo573getIntrinsicSizeNHjbRc(), 9205357640488583168L)) {
                            }
                        }
                    } else {
                        objRememberedValue = gapComposer.rememberedValue();
                        NeverEqualPolicy neverEqualPolicy22 = Composer.Companion.Empty;
                        if (z) {
                        }
                    }
                }
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new IconKt$$ExternalSyntheticLambda2(painter, str, modifier3, j3, i, i2);
                return;
            }
            return;
        }
        i3 |= 384;
        modifier2 = modifier;
        if ((i & 3072) != 0) {
        }
        if (gapComposer.shouldExecute(i3 & 1, (i3 & 1171) == 1170)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* renamed from: Icon-ww6aTOc, reason: not valid java name */
    public static final void m291Iconww6aTOc(final ImageVector imageVector, String str, Modifier modifier, long j, Composer composer, final int i, final int i2) {
        int i3;
        String str2;
        final long j2;
        final Modifier modifier2;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-126890956);
        int i4 = (gapComposer.changed(imageVector) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i4 |= gapComposer.changed(str) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
        } else {
            i3 = i4 | (gapComposer.changed(modifier) ? 256 : 128);
        }
        int i6 = i3 | 1024;
        if (gapComposer.shouldExecute(i6 & 1, (i6 & 1171) != 1170)) {
            gapComposer.startDefaults();
            if ((i & 1) != 0 && !gapComposer.getDefaultsInvalid()) {
                gapComposer.skipToGroupEnd();
            } else {
                if (i5 != 0) {
                    modifier = Modifier.Companion.$$INSTANCE;
                }
                j = ((Color) gapComposer.consume(ContentColorKt.LocalContentColor)).value;
            }
            int i7 = i6 & (-7169);
            Modifier modifier3 = modifier;
            long j3 = j;
            gapComposer.endDefaults();
            str2 = str;
            m290Iconww6aTOc(PathParserKt.rememberVectorPainter(imageVector, gapComposer), str2, modifier3, j3, gapComposer, (i7 & 112) | 8 | (i7 & 896), 0);
            modifier2 = modifier3;
            j2 = j3;
        } else {
            str2 = str;
            gapComposer.skipToGroupEnd();
            j2 = j;
            modifier2 = modifier;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            final String str3 = str2;
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.IconKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    IconKt.m291Iconww6aTOc(imageVector, str3, modifier2, j2, (Composer) obj, Stack.updateChangedFlags(i | 1), i2);
                    return Unit.INSTANCE;
                }
            };
        }
    }
}
