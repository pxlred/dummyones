package androidx.compose.material3.internal;

import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.foundation.ScrollState$$ExternalSyntheticLambda3;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.ScrimKt;
import androidx.compose.runtime.Updater$$ExternalSyntheticLambda0;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.RulerKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import coil3.util.LifecyclesKt;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;
import kotlin.text.RegexKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class TextFieldMeasurePolicy implements MeasurePolicy {
    public final TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0 affixAlpha;
    public final ScrimKt labelPosition;
    public final TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0 labelProgress;
    public final float minimizedLabelHalfHeight;
    public final PaddingValues paddingValues;
    public final TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0 placeholderAlpha;
    public final boolean singleLine;

    public TextFieldMeasurePolicy(boolean z, ScrimKt scrimKt, TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0 textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0, TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0 textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$02, TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0 textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$03, PaddingValues paddingValues, float f) {
        this.singleLine = z;
        this.labelPosition = scrimKt;
        this.labelProgress = textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0;
        this.placeholderAlpha = textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$02;
        this.affixAlpha = textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$03;
        this.paddingValues = paddingValues;
        this.minimizedLabelHalfHeight = f;
    }

    public static int intrinsicWidth(List list, int i, Function2 function2) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj7 = list.get(i2);
            if (Intrinsics.areEqual(Icons$Filled.getLayoutId((Measurable) obj7), "TextField")) {
                int iIntValue = ((Number) function2.invoke(obj7, Integer.valueOf(i))).intValue();
                int size2 = list.size();
                int i3 = 0;
                while (true) {
                    obj = null;
                    if (i3 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i3);
                    if (Intrinsics.areEqual(Icons$Filled.getLayoutId((Measurable) obj2), "Label")) {
                        break;
                    }
                    i3++;
                }
                Measurable measurable = (Measurable) obj2;
                int iIntValue2 = measurable != null ? ((Number) function2.invoke(measurable, Integer.valueOf(i))).intValue() : 0;
                int size3 = list.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i4);
                    if (Intrinsics.areEqual(Icons$Filled.getLayoutId((Measurable) obj3), "Trailing")) {
                        break;
                    }
                    i4++;
                }
                Measurable measurable2 = (Measurable) obj3;
                int iIntValue3 = measurable2 != null ? ((Number) function2.invoke(measurable2, Integer.valueOf(i))).intValue() : 0;
                int size4 = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i5);
                    if (Intrinsics.areEqual(Icons$Filled.getLayoutId((Measurable) obj4), "Prefix")) {
                        break;
                    }
                    i5++;
                }
                Measurable measurable3 = (Measurable) obj4;
                int iIntValue4 = measurable3 != null ? ((Number) function2.invoke(measurable3, Integer.valueOf(i))).intValue() : 0;
                int size5 = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i6);
                    if (Intrinsics.areEqual(Icons$Filled.getLayoutId((Measurable) obj5), "Suffix")) {
                        break;
                    }
                    i6++;
                }
                Measurable measurable4 = (Measurable) obj5;
                int iIntValue5 = measurable4 != null ? ((Number) function2.invoke(measurable4, Integer.valueOf(i))).intValue() : 0;
                int size6 = list.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i7);
                    if (Intrinsics.areEqual(Icons$Filled.getLayoutId((Measurable) obj6), "Leading")) {
                        break;
                    }
                    i7++;
                }
                Measurable measurable5 = (Measurable) obj6;
                int iIntValue6 = measurable5 != null ? ((Number) function2.invoke(measurable5, Integer.valueOf(i))).intValue() : 0;
                int size7 = list.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size7) {
                        break;
                    }
                    Object obj8 = list.get(i8);
                    if (Intrinsics.areEqual(Icons$Filled.getLayoutId((Measurable) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                    i8++;
                }
                Measurable measurable6 = (Measurable) obj;
                int i9 = iIntValue4 + iIntValue5;
                return ConstraintsKt.m792constrainWidthK40F9xA(Math.max(iIntValue + i9, Math.max((measurable6 != null ? ((Number) function2.invoke(measurable6, Integer.valueOf(i))).intValue() : 0) + i9, iIntValue2)) + iIntValue6 + iIntValue3, ConstraintsKt.Constraints$default(0, 0, 0, 0, 15));
            }
        }
        throw Fragment$5$$ExternalSyntheticOutline0.m$1("Collection contains no element matching the predicate.");
    }

    public static final int placeWithoutLabel$calculateVerticalPosition(TextFieldMeasurePolicy textFieldMeasurePolicy, int i, int i2, Placeable placeable) {
        return textFieldMeasurePolicy.singleLine ? Math.round(((i - placeable.height) / 2.0f) * 1.0f) : i2;
    }

    /* renamed from: calculateHeight-mKXJcVc$1, reason: not valid java name */
    public final int m377calculateHeightmKXJcVc$1(Density density, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, float f) {
        PaddingValues paddingValues = this.paddingValues;
        return ConstraintsKt.m791constrainHeightK40F9xA(Math.max(i3, Math.max(i4, density.mo75roundToPx0680j_4(paddingValues.mo122calculateBottomPaddingD9Ej5fM() + paddingValues.mo125calculateTopPaddingD9Ej5fM() + CropImageView.DEFAULT_ASPECT_RATIO) + (i2 > 0 ? Math.max(density.mo75roundToPx0680j_4((this.minimizedLabelHalfHeight * 2.0f) + CropImageView.DEFAULT_ASPECT_RATIO), LifecyclesKt.lerp(new CubicBezierEasing(0.3f, CropImageView.DEFAULT_ASPECT_RATIO, 0.8f, 0.15f).transform(f), 0, i2)) : 0) + RegexKt.maxOf(i, i7, i5, i6, LifecyclesKt.lerp(f, i2, 0)))) + i8, j);
    }

    public final int intrinsicHeight$1(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i, Function2 function2) {
        Object obj;
        int i2;
        int iIntValue;
        int iSubtractConstraintSafely;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int i3;
        Object obj5;
        int i4;
        Object obj6;
        Object obj7;
        int size = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i5);
            if (Intrinsics.areEqual(Icons$Filled.getLayoutId((Measurable) obj), "Leading")) {
                break;
            }
            i5++;
        }
        Measurable measurable = (Measurable) obj;
        if (measurable != null) {
            i2 = i;
            iSubtractConstraintSafely = Icons$Filled.subtractConstraintSafely(i2, measurable.maxIntrinsicWidth(Integer.MAX_VALUE));
            iIntValue = ((Number) function2.invoke(measurable, Integer.valueOf(i2))).intValue();
        } else {
            i2 = i;
            iIntValue = 0;
            iSubtractConstraintSafely = i2;
        }
        int size2 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i6);
            if (Intrinsics.areEqual(Icons$Filled.getLayoutId((Measurable) obj2), "Trailing")) {
                break;
            }
            i6++;
        }
        Measurable measurable2 = (Measurable) obj2;
        if (measurable2 != null) {
            iSubtractConstraintSafely = Icons$Filled.subtractConstraintSafely(iSubtractConstraintSafely, measurable2.maxIntrinsicWidth(Integer.MAX_VALUE));
            iIntValue2 = ((Number) function2.invoke(measurable2, Integer.valueOf(i2))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i7);
            if (Intrinsics.areEqual(Icons$Filled.getLayoutId((Measurable) obj3), "Label")) {
                break;
            }
            i7++;
        }
        Object obj8 = (Measurable) obj3;
        int iIntValue3 = obj8 != null ? ((Number) function2.invoke(obj8, Integer.valueOf(iSubtractConstraintSafely))).intValue() : 0;
        int size4 = list.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i8);
            if (Intrinsics.areEqual(Icons$Filled.getLayoutId((Measurable) obj4), "Prefix")) {
                break;
            }
            i8++;
        }
        Measurable measurable3 = (Measurable) obj4;
        if (measurable3 != null) {
            int iIntValue4 = ((Number) function2.invoke(measurable3, Integer.valueOf(iSubtractConstraintSafely))).intValue();
            iSubtractConstraintSafely = Icons$Filled.subtractConstraintSafely(iSubtractConstraintSafely, measurable3.maxIntrinsicWidth(Integer.MAX_VALUE));
            i3 = iIntValue4;
        } else {
            i3 = 0;
        }
        int size5 = list.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i9);
            if (Intrinsics.areEqual(Icons$Filled.getLayoutId((Measurable) obj5), "Suffix")) {
                break;
            }
            i9++;
        }
        Measurable measurable4 = (Measurable) obj5;
        if (measurable4 != null) {
            int iIntValue5 = ((Number) function2.invoke(measurable4, Integer.valueOf(iSubtractConstraintSafely))).intValue();
            iSubtractConstraintSafely = Icons$Filled.subtractConstraintSafely(iSubtractConstraintSafely, measurable4.maxIntrinsicWidth(Integer.MAX_VALUE));
            i4 = iIntValue5;
        } else {
            i4 = 0;
        }
        int size6 = list.size();
        for (int i10 = 0; i10 < size6; i10++) {
            Object obj9 = list.get(i10);
            if (Intrinsics.areEqual(Icons$Filled.getLayoutId((Measurable) obj9), "TextField")) {
                int iIntValue6 = ((Number) function2.invoke(obj9, Integer.valueOf(iSubtractConstraintSafely))).intValue();
                int size7 = list.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i11);
                    if (Intrinsics.areEqual(Icons$Filled.getLayoutId((Measurable) obj6), "Hint")) {
                        break;
                    }
                    i11++;
                }
                Object obj10 = (Measurable) obj6;
                int iIntValue7 = obj10 != null ? ((Number) function2.invoke(obj10, Integer.valueOf(iSubtractConstraintSafely))).intValue() : 0;
                int size8 = list.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i12);
                    if (Intrinsics.areEqual(Icons$Filled.getLayoutId((Measurable) obj7), "Supporting")) {
                        break;
                    }
                    i12++;
                }
                Object obj11 = (Measurable) obj7;
                return m377calculateHeightmKXJcVc$1(intrinsicMeasureScope, iIntValue6, iIntValue3, iIntValue, iIntValue2, i3, i4, iIntValue7, obj11 != null ? ((Number) function2.invoke(obj11, Integer.valueOf(i2))).intValue() : 0, ConstraintsKt.Constraints$default(0, 0, 0, 0, 15), this.labelProgress.invoke());
            }
        }
        throw Fragment$5$$ExternalSyntheticOutline0.m$1("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return intrinsicHeight$1(intrinsicMeasureScope, list, i, new ScrollState$$ExternalSyntheticLambda3((byte) 29));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return intrinsicWidth(list, i, new Updater$$ExternalSyntheticLambda0((byte) 3));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo13measure3p2s80s(final MeasureScope measureScope, List list, long j) {
        Object obj;
        Object obj2;
        Object obj3;
        Placeable placeable;
        int i;
        Placeable placeableMo598measureBRTryo0;
        Object obj4;
        Placeable placeable2;
        Object obj5;
        int i2;
        Object obj6;
        Object obj7;
        Placeable placeable3;
        int i3;
        Ref$ObjectRef ref$ObjectRef;
        int i4;
        int i5;
        Placeable placeable4;
        int i6;
        Ref$ObjectRef ref$ObjectRef2;
        int i7;
        Placeable placeable5;
        float f;
        Ref$ObjectRef ref$ObjectRef3;
        Placeable placeable6;
        int i8;
        int i9;
        float fInvoke = this.labelProgress.invoke();
        PaddingValues paddingValues = this.paddingValues;
        final int iMo75roundToPx0680j_4 = measureScope.mo75roundToPx0680j_4(paddingValues.mo125calculateTopPaddingD9Ej5fM());
        int iMo75roundToPx0680j_42 = measureScope.mo75roundToPx0680j_4(paddingValues.mo122calculateBottomPaddingD9Ej5fM());
        long jM777copyZbe2FdA$default = Constraints.m777copyZbe2FdA$default(0, 0, 0, 0, 10, j);
        int size = list.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i10);
            if (Intrinsics.areEqual(RulerKt.getLayoutId((Measurable) obj), "Leading")) {
                break;
            }
            i10++;
        }
        Measurable measurable = (Measurable) obj;
        Placeable placeableMo598measureBRTryo02 = measurable != null ? measurable.mo598measureBRTryo0(jM777copyZbe2FdA$default) : null;
        int i11 = placeableMo598measureBRTryo02 != null ? placeableMo598measureBRTryo02.width : 0;
        int iMax = Math.max(0, placeableMo598measureBRTryo02 != null ? placeableMo598measureBRTryo02.height : 0);
        int size2 = list.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i12);
            if (Intrinsics.areEqual(RulerKt.getLayoutId((Measurable) obj2), "Trailing")) {
                break;
            }
            i12++;
        }
        Measurable measurable2 = (Measurable) obj2;
        Placeable placeableMo598measureBRTryo03 = measurable2 != null ? measurable2.mo598measureBRTryo0(ConstraintsKt.m794offsetNN6EwU$default(-i11, 0, 2, jM777copyZbe2FdA$default)) : null;
        int i13 = i11 + (placeableMo598measureBRTryo03 != null ? placeableMo598measureBRTryo03.width : 0);
        int iMax2 = Math.max(iMax, placeableMo598measureBRTryo03 != null ? placeableMo598measureBRTryo03.height : 0);
        int size3 = list.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i14);
            if (Intrinsics.areEqual(RulerKt.getLayoutId((Measurable) obj3), "Prefix")) {
                break;
            }
            i14++;
        }
        Measurable measurable3 = (Measurable) obj3;
        if (measurable3 != null) {
            placeable = placeableMo598measureBRTryo02;
            i = i13;
            placeableMo598measureBRTryo0 = measurable3.mo598measureBRTryo0(ConstraintsKt.m794offsetNN6EwU$default(-i13, 0, 2, jM777copyZbe2FdA$default));
        } else {
            placeable = placeableMo598measureBRTryo02;
            i = i13;
            placeableMo598measureBRTryo0 = null;
        }
        int i15 = i + (placeableMo598measureBRTryo0 != null ? placeableMo598measureBRTryo0.width : 0);
        int iMax3 = Math.max(iMax2, placeableMo598measureBRTryo0 != null ? placeableMo598measureBRTryo0.height : 0);
        int size4 = list.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i16);
            if (Intrinsics.areEqual(RulerKt.getLayoutId((Measurable) obj4), "Suffix")) {
                break;
            }
            i16++;
        }
        Measurable measurable4 = (Measurable) obj4;
        Placeable placeableMo598measureBRTryo04 = measurable4 != null ? measurable4.mo598measureBRTryo0(ConstraintsKt.m794offsetNN6EwU$default(-i15, 0, 2, jM777copyZbe2FdA$default)) : null;
        int i17 = i15 + (placeableMo598measureBRTryo04 != null ? placeableMo598measureBRTryo04.width : 0);
        int iMax4 = Math.max(iMax3, placeableMo598measureBRTryo04 != null ? placeableMo598measureBRTryo04.height : 0);
        int size5 = list.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size5) {
                placeable2 = placeableMo598measureBRTryo04;
                obj5 = null;
                break;
            }
            obj5 = list.get(i18);
            placeable2 = placeableMo598measureBRTryo04;
            if (Intrinsics.areEqual(RulerKt.getLayoutId((Measurable) obj5), "Label")) {
                break;
            }
            i18++;
            placeableMo598measureBRTryo04 = placeable2;
        }
        Measurable measurable5 = (Measurable) obj5;
        Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
        int i19 = -i17;
        ref$ObjectRef4.element = measurable5 != null ? measurable5.mo598measureBRTryo0(ConstraintsKt.m793offsetNN6EwU(i19, -iMo75roundToPx0680j_42, jM777copyZbe2FdA$default)) : null;
        int size6 = list.size();
        int i20 = 0;
        while (true) {
            if (i20 >= size6) {
                i2 = iMo75roundToPx0680j_42;
                obj6 = null;
                break;
            }
            obj6 = list.get(i20);
            i2 = iMo75roundToPx0680j_42;
            if (Intrinsics.areEqual(RulerKt.getLayoutId((Measurable) obj6), "Supporting")) {
                break;
            }
            i20++;
            iMo75roundToPx0680j_42 = i2;
        }
        Measurable measurable6 = (Measurable) obj6;
        int iMinIntrinsicHeight = measurable6 != null ? measurable6.minIntrinsicHeight(Constraints.m786getMinWidthimpl(j)) : 0;
        Placeable placeable7 = (Placeable) ref$ObjectRef4.element;
        int i21 = (placeable7 != null ? placeable7.height : 0) + iMo75roundToPx0680j_4;
        final Placeable placeable8 = placeable;
        Placeable placeable9 = placeable2;
        float f2 = fInvoke;
        Placeable placeable10 = placeable9;
        Measurable measurable7 = measurable6;
        long jM793offsetNN6EwU = ConstraintsKt.m793offsetNN6EwU(i19, ((-i21) - i2) - iMinIntrinsicHeight, Constraints.m777copyZbe2FdA$default(0, 0, 0, 0, 11, j));
        int size7 = list.size();
        int i22 = 0;
        while (i22 < size7) {
            Measurable measurable8 = (Measurable) list.get(i22);
            if (Intrinsics.areEqual(RulerKt.getLayoutId(measurable8), "TextField")) {
                Placeable placeableMo598measureBRTryo05 = measurable8.mo598measureBRTryo0(jM793offsetNN6EwU);
                long jM777copyZbe2FdA$default2 = Constraints.m777copyZbe2FdA$default(0, 0, 0, 0, 14, jM793offsetNN6EwU);
                int size8 = list.size();
                int i23 = 0;
                while (true) {
                    if (i23 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i23);
                    if (Intrinsics.areEqual(RulerKt.getLayoutId((Measurable) obj7), "Hint")) {
                        break;
                    }
                    i23++;
                }
                Measurable measurable9 = (Measurable) obj7;
                Placeable placeableMo598measureBRTryo06 = measurable9 != null ? measurable9.mo598measureBRTryo0(jM777copyZbe2FdA$default2) : null;
                int iMax5 = Math.max(iMax4, Math.max(placeableMo598measureBRTryo05.height, placeableMo598measureBRTryo06 != null ? placeableMo598measureBRTryo06.height : 0) + i21 + i2);
                int i24 = placeable8 != null ? placeable8.width : 0;
                int i25 = placeableMo598measureBRTryo03 != null ? placeableMo598measureBRTryo03.width : 0;
                int i26 = placeableMo598measureBRTryo0 != null ? placeableMo598measureBRTryo0.width : 0;
                int i27 = placeable10 != null ? placeable10.width : 0;
                int i28 = placeableMo598measureBRTryo05.width;
                Placeable placeable11 = (Placeable) ref$ObjectRef4.element;
                int i29 = i26 + i27;
                final int iM792constrainWidthK40F9xA = ConstraintsKt.m792constrainWidthK40F9xA(Math.max(i28 + i29, Math.max((placeableMo598measureBRTryo06 != null ? placeableMo598measureBRTryo06.width : 0) + i29, placeable11 != null ? placeable11.width : 0)) + i24 + i25, j);
                final Placeable placeableMo598measureBRTryo07 = measurable7 != null ? measurable7.mo598measureBRTryo0(Constraints.m777copyZbe2FdA$default(0, iM792constrainWidthK40F9xA, 0, 0, 9, ConstraintsKt.m794offsetNN6EwU$default(0, -iMax5, 1, jM777copyZbe2FdA$default))) : null;
                int i30 = placeableMo598measureBRTryo07 != null ? placeableMo598measureBRTryo07.height : 0;
                int i31 = placeableMo598measureBRTryo05.height;
                Placeable placeable12 = (Placeable) ref$ObjectRef4.element;
                if (placeable12 != null) {
                    int i32 = placeable12.height;
                    placeable3 = placeableMo598measureBRTryo05;
                    i3 = i32;
                } else {
                    placeable3 = placeableMo598measureBRTryo05;
                    i3 = 0;
                }
                if (placeable8 != null) {
                    ref$ObjectRef = ref$ObjectRef4;
                    i4 = i31;
                    i5 = placeable8.height;
                } else {
                    ref$ObjectRef = ref$ObjectRef4;
                    i4 = i31;
                    i5 = 0;
                }
                int i33 = placeableMo598measureBRTryo03 != null ? placeableMo598measureBRTryo03.height : 0;
                int i34 = placeableMo598measureBRTryo0 != null ? placeableMo598measureBRTryo0.height : 0;
                final Placeable placeable13 = placeableMo598measureBRTryo0;
                if (placeable10 != null) {
                    Placeable placeable14 = placeable3;
                    i6 = placeable10.height;
                    placeable4 = placeable14;
                } else {
                    placeable4 = placeable3;
                    i6 = 0;
                }
                final Placeable placeable15 = placeable4;
                if (placeableMo598measureBRTryo06 != null) {
                    Ref$ObjectRef ref$ObjectRef5 = ref$ObjectRef;
                    i7 = placeableMo598measureBRTryo06.height;
                    ref$ObjectRef2 = ref$ObjectRef5;
                } else {
                    ref$ObjectRef2 = ref$ObjectRef;
                    i7 = 0;
                }
                if (placeableMo598measureBRTryo07 != null) {
                    ref$ObjectRef3 = ref$ObjectRef2;
                    float f3 = f2;
                    placeable5 = placeable10;
                    f = f3;
                    placeable6 = placeableMo598measureBRTryo06;
                    i8 = i33;
                    i9 = placeableMo598measureBRTryo07.height;
                } else {
                    float f4 = f2;
                    placeable5 = placeable10;
                    f = f4;
                    ref$ObjectRef3 = ref$ObjectRef2;
                    placeable6 = placeableMo598measureBRTryo06;
                    i8 = i33;
                    i9 = 0;
                }
                final int iM377calculateHeightmKXJcVc$1 = m377calculateHeightmKXJcVc$1(measureScope, i4, i3, i5, i8, i34, i6, i7, i9, j, f);
                final int i35 = iM377calculateHeightmKXJcVc$1 - i30;
                int size9 = list.size();
                int i36 = 0;
                while (i36 < size9) {
                    Measurable measurable10 = (Measurable) list.get(i36);
                    if (Intrinsics.areEqual(RulerKt.getLayoutId(measurable10), "Container")) {
                        final Placeable placeableMo598measureBRTryo08 = measurable10.mo598measureBRTryo0(ConstraintsKt.Constraints(iM792constrainWidthK40F9xA != Integer.MAX_VALUE ? iM792constrainWidthK40F9xA : 0, iM792constrainWidthK40F9xA, i35 != Integer.MAX_VALUE ? i35 : 0, i35));
                        final Placeable placeable16 = placeableMo598measureBRTryo03;
                        final Placeable placeable17 = placeable6;
                        final Ref$ObjectRef ref$ObjectRef6 = ref$ObjectRef3;
                        final float f5 = f;
                        final Placeable placeable18 = placeable5;
                        return measureScope.layout(iM792constrainWidthK40F9xA, iM377calculateHeightmKXJcVc$1, EmptyMap.INSTANCE, new Function1() { // from class: androidx.compose.material3.internal.TextFieldMeasurePolicy$$ExternalSyntheticLambda1
                            /* JADX WARN: Removed duplicated region for block: B:20:0x009a  */
                            /* JADX WARN: Removed duplicated region for block: B:25:0x00aa  */
                            /* JADX WARN: Removed duplicated region for block: B:26:0x00ad  */
                            /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
                            /* JADX WARN: Removed duplicated region for block: B:30:0x00b7  */
                            /* JADX WARN: Removed duplicated region for block: B:33:0x00cc  */
                            /* JADX WARN: Removed duplicated region for block: B:34:0x00cf  */
                            /* JADX WARN: Removed duplicated region for block: B:37:0x00d6  */
                            /* JADX WARN: Removed duplicated region for block: B:38:0x00d9  */
                            /* JADX WARN: Removed duplicated region for block: B:41:0x00f2  */
                            /* JADX WARN: Removed duplicated region for block: B:45:0x0108  */
                            /* JADX WARN: Removed duplicated region for block: B:47:0x010e  */
                            /* JADX WARN: Removed duplicated region for block: B:48:0x0111  */
                            /* JADX WARN: Removed duplicated region for block: B:50:0x0114  */
                            /* JADX WARN: Removed duplicated region for block: B:51:0x0117  */
                            /* JADX WARN: Removed duplicated region for block: B:54:0x011f  */
                            /* JADX WARN: Removed duplicated region for block: B:56:0x012e  */
                            /* JADX WARN: Removed duplicated region for block: B:61:0x0147  */
                            /* JADX WARN: Removed duplicated region for block: B:63:0x015d  */
                            @Override // kotlin.jvm.functions.Function1
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final Object invoke(Object obj8) {
                                byte b;
                                Placeable placeable19;
                                int i37;
                                int i38;
                                int iMo75roundToPx0680j_43;
                                int i39;
                                int i40;
                                Placeable placeable20;
                                int i41;
                                TextFieldMeasurePolicy textFieldMeasurePolicy = this;
                                TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0 textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0 = textFieldMeasurePolicy.affixAlpha;
                                TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0 textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$02 = textFieldMeasurePolicy.placeholderAlpha;
                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj8;
                                Ref$ObjectRef ref$ObjectRef7 = ref$ObjectRef6;
                                Object obj9 = ref$ObjectRef7.element;
                                int i42 = iM792constrainWidthK40F9xA;
                                int i43 = iM377calculateHeightmKXJcVc$1;
                                Placeable placeable21 = placeable15;
                                Placeable placeable22 = placeable17;
                                Placeable placeable23 = placeable8;
                                Placeable placeable24 = placeable16;
                                Placeable placeable25 = placeable13;
                                Placeable placeable26 = placeable18;
                                Placeable placeable27 = placeableMo598measureBRTryo08;
                                Placeable placeable28 = placeableMo598measureBRTryo07;
                                if (obj9 != null) {
                                    boolean z = textFieldMeasurePolicy.singleLine;
                                    int i44 = iMo75roundToPx0680j_4;
                                    if (z) {
                                        i38 = i43;
                                        iMo75roundToPx0680j_43 = Math.round(((i35 - ((Placeable) obj9).height) / 2.0f) * 1.0f);
                                    } else {
                                        i38 = i43;
                                        iMo75roundToPx0680j_43 = placementScope.mo75roundToPx0680j_4(textFieldMeasurePolicy.minimizedLabelHalfHeight) + i44;
                                    }
                                    Placeable placeable29 = (Placeable) ref$ObjectRef7.element;
                                    int i45 = placeable29.height + i44;
                                    LayoutDirection layoutDirection = measureScope.getLayoutDirection();
                                    ScrimKt scrimKt = textFieldMeasurePolicy.labelPosition;
                                    placementScope.place(placeable27, 0, 0, CropImageView.DEFAULT_ASPECT_RATIO);
                                    int i46 = i38 - (placeable28 != null ? placeable28.height : 0);
                                    if (placeable23 != null) {
                                        i39 = i45;
                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable23, 0, Math.round(((i46 - placeable23.height) / 2.0f) * 1.0f));
                                    } else {
                                        i39 = i45;
                                    }
                                    float f6 = f5;
                                    int iLerp = LifecyclesKt.lerp(f6, iMo75roundToPx0680j_43, i44);
                                    if (layoutDirection == LayoutDirection.Ltr) {
                                        i40 = placeable23 != null ? placeable23.width : 0;
                                        int i47 = i40;
                                        placementScope.place(placeable29, LifecyclesKt.lerp(f6, ((BiasAlignment.Horizontal) Icons$Filled.getExpandedAlignment(scrimKt)).align(placeable29.width, (i42 - (placeable23 == null ? placeable23.width : 0)) - (placeable24 == null ? placeable24.width : 0), layoutDirection) + i47, ((BiasAlignment.Horizontal) Icons$Filled.getMinimizedAlignment(scrimKt)).align(placeable29.width, (i42 - (placeable23 == null ? placeable23.width : 0)) - (placeable24 == null ? placeable24.width : 0), layoutDirection) + i47), iLerp, CropImageView.DEFAULT_ASPECT_RATIO);
                                        if (placeable25 == null) {
                                            placeable20 = placeable25;
                                            i41 = i39;
                                            Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope, placeable20, placeable23 != null ? placeable23.width : 0, i41, new TextFieldMeasurePolicy$$ExternalSyntheticLambda5(textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0, (byte) 7), 4);
                                        } else {
                                            placeable20 = placeable25;
                                            i41 = i39;
                                        }
                                        int i48 = (placeable23 == null ? placeable23.width : 0) + (placeable20 == null ? placeable20.width : 0);
                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable21, i48, i41);
                                        if (placeable22 != null) {
                                            Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope, placeable22, i48, i41, new TextFieldMeasurePolicy$$ExternalSyntheticLambda5(textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$02, (byte) 8), 4);
                                        }
                                        if (placeable26 != null) {
                                            Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope, placeable26, (i42 - (placeable24 != null ? placeable24.width : 0)) - placeable26.width, i41, new TextFieldMeasurePolicy$$ExternalSyntheticLambda5(textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0, (byte) 4), 4);
                                        }
                                        if (placeable24 != null) {
                                            Placeable.PlacementScope.placeRelative$default(placementScope, placeable24, i42 - placeable24.width, Math.round(((i46 - placeable24.height) / 2.0f) * 1.0f));
                                        }
                                        if (placeable28 != null) {
                                            Placeable.PlacementScope.placeRelative$default(placementScope, placeable28, 0, i46);
                                        }
                                    } else {
                                        if (placeable24 != null) {
                                            i40 = placeable24.width;
                                        }
                                        int i472 = i40;
                                        placementScope.place(placeable29, LifecyclesKt.lerp(f6, ((BiasAlignment.Horizontal) Icons$Filled.getExpandedAlignment(scrimKt)).align(placeable29.width, (i42 - (placeable23 == null ? placeable23.width : 0)) - (placeable24 == null ? placeable24.width : 0), layoutDirection) + i472, ((BiasAlignment.Horizontal) Icons$Filled.getMinimizedAlignment(scrimKt)).align(placeable29.width, (i42 - (placeable23 == null ? placeable23.width : 0)) - (placeable24 == null ? placeable24.width : 0), layoutDirection) + i472), iLerp, CropImageView.DEFAULT_ASPECT_RATIO);
                                        if (placeable25 == null) {
                                        }
                                        int i482 = (placeable23 == null ? placeable23.width : 0) + (placeable20 == null ? placeable20.width : 0);
                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable21, i482, i41);
                                        if (placeable22 != null) {
                                        }
                                        if (placeable26 != null) {
                                        }
                                        if (placeable24 != null) {
                                        }
                                        if (placeable28 != null) {
                                        }
                                    }
                                } else {
                                    float density = placementScope.getDensity();
                                    Placeable.PlacementScope.m619place70tqf50$default(placementScope, placeable27, 0L);
                                    int i49 = i43 - (placeable28 != null ? placeable28.height : 0);
                                    int iRoundToInt = MathKt.roundToInt(textFieldMeasurePolicy.paddingValues.mo125calculateTopPaddingD9Ej5fM() * density);
                                    if (placeable23 != null) {
                                        b = 0;
                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable23, 0, Math.round(((i49 - placeable23.height) / 2.0f) * 1.0f));
                                    } else {
                                        b = 0;
                                    }
                                    if (placeable25 != null) {
                                        placeable19 = placeable28;
                                        i37 = iRoundToInt;
                                        placementScope = placementScope;
                                        Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope, placeable25, placeable23 != null ? placeable23.width : b, TextFieldMeasurePolicy.placeWithoutLabel$calculateVerticalPosition(textFieldMeasurePolicy, i49, iRoundToInt, placeable25), new TextFieldMeasurePolicy$$ExternalSyntheticLambda5(textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0, b), 4);
                                    } else {
                                        placeable19 = placeable28;
                                        i37 = iRoundToInt;
                                    }
                                    int i50 = (placeable23 != null ? placeable23.width : 0) + (placeable25 != null ? placeable25.width : 0);
                                    Placeable.PlacementScope.placeRelative$default(placementScope, placeable21, i50, TextFieldMeasurePolicy.placeWithoutLabel$calculateVerticalPosition(textFieldMeasurePolicy, i49, i37, placeable21));
                                    if (placeable22 != null) {
                                        Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope, placeable22, i50, TextFieldMeasurePolicy.placeWithoutLabel$calculateVerticalPosition(textFieldMeasurePolicy, i49, i37, placeable22), new TextFieldMeasurePolicy$$ExternalSyntheticLambda5(textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$02, (byte) 5), 4);
                                    }
                                    if (placeable26 != null) {
                                        Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope, placeable26, (i42 - (placeable24 != null ? placeable24.width : 0)) - placeable26.width, TextFieldMeasurePolicy.placeWithoutLabel$calculateVerticalPosition(textFieldMeasurePolicy, i49, i37, placeable26), new TextFieldMeasurePolicy$$ExternalSyntheticLambda5(textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0, (byte) 6), 4);
                                    }
                                    if (placeable24 != null) {
                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable24, i42 - placeable24.width, Math.round(((i49 - placeable24.height) / 2.0f) * 1.0f));
                                    }
                                    if (placeable19 != null) {
                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable19, 0, i49);
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                    i36++;
                    ref$ObjectRef3 = ref$ObjectRef3;
                }
                throw Fragment$5$$ExternalSyntheticOutline0.m$1("Collection contains no element matching the predicate.");
            }
            i22++;
            f2 = f2;
            placeable10 = placeable10;
            placeableMo598measureBRTryo0 = placeableMo598measureBRTryo0;
            measurable7 = measurable7;
        }
        throw Fragment$5$$ExternalSyntheticOutline0.m$1("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return intrinsicHeight$1(intrinsicMeasureScope, list, i, new Updater$$ExternalSyntheticLambda0((byte) 1));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return intrinsicWidth(list, i, new Updater$$ExternalSyntheticLambda0((byte) 2));
    }
}
