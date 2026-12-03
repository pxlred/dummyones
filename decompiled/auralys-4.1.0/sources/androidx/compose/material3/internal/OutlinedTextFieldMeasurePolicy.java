package androidx.compose.material3.internal;

import androidx.compose.foundation.ScrollState$$ExternalSyntheticLambda3;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.TextFieldLabelPosition$Cutout;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.geometry.Size;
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
public final class OutlinedTextFieldMeasurePolicy implements MeasurePolicy {
    public final TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0 affixAlpha;
    public final float horizontalIconPadding;
    public final TextFieldLabelPosition$Cutout labelPosition;
    public final TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0 labelProgress;
    public final Function1 onLabelMeasured;
    public final PaddingValues paddingValues;
    public final TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0 placeholderAlpha;
    public final boolean singleLine;

    public OutlinedTextFieldMeasurePolicy(Function1 function1, boolean z, TextFieldLabelPosition$Cutout textFieldLabelPosition$Cutout, TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0 textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0, TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0 textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$02, TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0 textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$03, PaddingValues paddingValues, float f) {
        this.onLabelMeasured = function1;
        this.singleLine = z;
        this.labelPosition = textFieldLabelPosition$Cutout;
        this.labelProgress = textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0;
        this.placeholderAlpha = textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$02;
        this.affixAlpha = textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$03;
        this.paddingValues = paddingValues;
        this.horizontalIconPadding = f;
    }

    public static final int place$calculateVerticalPosition(int i, OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy, int i2, int i3, Placeable placeable, Placeable placeable2) {
        if (outlinedTextFieldMeasurePolicy.singleLine) {
            i3 = Math.round(((i2 - placeable2.height) / 2.0f) * 1.0f);
        }
        return Math.max(i + i3, (placeable != null ? placeable.height : 0) / 2);
    }

    /* renamed from: calculateHeight-mKXJcVc, reason: not valid java name */
    public final int m375calculateHeightmKXJcVc(Density density, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, float f) {
        int iMaxOf = RegexKt.maxOf(i5, i7, i3, i4, LifecyclesKt.lerp(f, i6, 0));
        PaddingValues paddingValues = this.paddingValues;
        float fMo81toPx0680j_4 = density.mo81toPx0680j_4(paddingValues.mo125calculateTopPaddingD9Ej5fM());
        return ConstraintsKt.m791constrainHeightK40F9xA(Math.max(i, Math.max(i2, MathKt.roundToInt(LifecyclesKt.lerp(fMo81toPx0680j_4, Math.max(fMo81toPx0680j_4, i6 / 2.0f), f) + iMaxOf + density.mo81toPx0680j_4(paddingValues.mo122calculateBottomPaddingD9Ej5fM())))) + i8, j);
    }

    /* renamed from: calculateWidth-IzADHW4, reason: not valid java name */
    public final int m376calculateWidthIzADHW4(Density density, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, float f) {
        int i8 = i3 + i4;
        int iMax = Math.max(i5 + i8, Math.max(i7 + i8, LifecyclesKt.lerp(f, i6, 0))) + i + i2;
        PaddingValues paddingValues = this.paddingValues;
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        return ConstraintsKt.m792constrainWidthK40F9xA(Math.max(iMax, MathKt.roundToInt((i6 + density.mo81toPx0680j_4(paddingValues.mo124calculateRightPaddingu2uoSUM(layoutDirection) + paddingValues.mo123calculateLeftPaddingu2uoSUM(layoutDirection) + CropImageView.DEFAULT_ASPECT_RATIO)) * f)), j);
    }

    public final int intrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i, Function2 function2) {
        Object obj;
        int iSubtractConstraintSafely;
        int iIntValue;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int iIntValue3;
        Object obj5;
        int iIntValue4;
        Object obj6;
        Object obj7;
        OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy = this;
        float fInvoke = outlinedTextFieldMeasurePolicy.labelProgress.invoke();
        int size = list.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i2);
            if (Intrinsics.areEqual(Icons$Filled.getLayoutId((Measurable) obj), "Leading")) {
                break;
            }
            i2++;
        }
        Measurable measurable = (Measurable) obj;
        if (measurable != null) {
            iSubtractConstraintSafely = Icons$Filled.subtractConstraintSafely(i, measurable.maxIntrinsicWidth(Integer.MAX_VALUE));
            iIntValue = ((Number) function2.invoke(measurable, Integer.valueOf(i))).intValue();
        } else {
            iSubtractConstraintSafely = i;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i3);
            if (Intrinsics.areEqual(Icons$Filled.getLayoutId((Measurable) obj2), "Trailing")) {
                break;
            }
            i3++;
        }
        Measurable measurable2 = (Measurable) obj2;
        if (measurable2 != null) {
            iSubtractConstraintSafely = Icons$Filled.subtractConstraintSafely(iSubtractConstraintSafely, measurable2.maxIntrinsicWidth(Integer.MAX_VALUE));
            iIntValue2 = ((Number) function2.invoke(measurable2, Integer.valueOf(i))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i4);
            if (Intrinsics.areEqual(Icons$Filled.getLayoutId((Measurable) obj3), "Label")) {
                break;
            }
            i4++;
        }
        Object obj8 = (Measurable) obj3;
        int iIntValue5 = obj8 != null ? ((Number) function2.invoke(obj8, Integer.valueOf(LifecyclesKt.lerp(fInvoke, iSubtractConstraintSafely, i)))).intValue() : 0;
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
        if (measurable3 != null) {
            iIntValue3 = ((Number) function2.invoke(measurable3, Integer.valueOf(iSubtractConstraintSafely))).intValue();
            iSubtractConstraintSafely = Icons$Filled.subtractConstraintSafely(iSubtractConstraintSafely, measurable3.maxIntrinsicWidth(Integer.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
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
        if (measurable4 != null) {
            iIntValue4 = ((Number) function2.invoke(measurable4, Integer.valueOf(iSubtractConstraintSafely))).intValue();
            iSubtractConstraintSafely = Icons$Filled.subtractConstraintSafely(iSubtractConstraintSafely, measurable4.maxIntrinsicWidth(Integer.MAX_VALUE));
        } else {
            iIntValue4 = 0;
        }
        int size6 = list.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj9 = list.get(i7);
            if (Intrinsics.areEqual(Icons$Filled.getLayoutId((Measurable) obj9), "TextField")) {
                int iIntValue6 = ((Number) function2.invoke(obj9, Integer.valueOf(iSubtractConstraintSafely))).intValue();
                int size7 = list.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i8);
                    if (Intrinsics.areEqual(Icons$Filled.getLayoutId((Measurable) obj6), "Hint")) {
                        break;
                    }
                    i8++;
                }
                Object obj10 = (Measurable) obj6;
                int iIntValue7 = obj10 != null ? ((Number) function2.invoke(obj10, Integer.valueOf(iSubtractConstraintSafely))).intValue() : 0;
                int size8 = list.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i9);
                    if (Intrinsics.areEqual(Icons$Filled.getLayoutId((Measurable) obj7), "Supporting")) {
                        break;
                    }
                    i9++;
                }
                Object obj11 = (Measurable) obj7;
                return outlinedTextFieldMeasurePolicy.m375calculateHeightmKXJcVc(intrinsicMeasureScope, iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue6, iIntValue5, iIntValue7, obj11 != null ? ((Number) function2.invoke(obj11, Integer.valueOf(i))).intValue() : 0, ConstraintsKt.Constraints$default(0, 0, 0, 0, 15), fInvoke);
            }
            i7++;
            iIntValue4 = iIntValue4;
            outlinedTextFieldMeasurePolicy = this;
            iIntValue3 = iIntValue3;
        }
        throw Fragment$5$$ExternalSyntheticOutline0.m$1("Collection contains no element matching the predicate.");
    }

    public final int intrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i, Function2 function2) {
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
                    if (Intrinsics.areEqual(Icons$Filled.getLayoutId((Measurable) obj4), "Leading")) {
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
                    if (Intrinsics.areEqual(Icons$Filled.getLayoutId((Measurable) obj5), "Prefix")) {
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
                    if (Intrinsics.areEqual(Icons$Filled.getLayoutId((Measurable) obj6), "Suffix")) {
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
                return m376calculateWidthIzADHW4(intrinsicMeasureScope, iIntValue4, iIntValue3, iIntValue5, iIntValue6, iIntValue, iIntValue2, measurable6 != null ? ((Number) function2.invoke(measurable6, Integer.valueOf(i))).intValue() : 0, ConstraintsKt.Constraints$default(0, 0, 0, 0, 15), this.labelProgress.invoke());
            }
        }
        throw Fragment$5$$ExternalSyntheticOutline0.m$1("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return intrinsicHeight(intrinsicMeasureScope, list, i, new ScrollState$$ExternalSyntheticLambda3((byte) 28));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return intrinsicWidth(intrinsicMeasureScope, list, i, new ScrollState$$ExternalSyntheticLambda3((byte) 26));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo13measure3p2s80s(final MeasureScope measureScope, List list, long j) {
        Object obj;
        Object obj2;
        Placeable placeable;
        int i;
        Placeable placeableMo598measureBRTryo0;
        Object obj3;
        Placeable placeable2;
        int i2;
        Placeable placeableMo598measureBRTryo02;
        Object obj4;
        Placeable placeable3;
        int i3;
        Placeable placeableMo598measureBRTryo03;
        Object obj5;
        long jFloatToRawIntBits;
        Object obj6;
        Object obj7;
        Placeable placeable4;
        int i4;
        Ref$ObjectRef ref$ObjectRef;
        int i5;
        Ref$ObjectRef ref$ObjectRef2;
        Placeable placeable5;
        int i6;
        long j2;
        int i7;
        Placeable placeable6;
        Placeable placeable7;
        int i8;
        Placeable placeable8;
        Measurable measurable;
        OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy;
        MeasureScope measureScope2;
        Placeable placeable9;
        int i9;
        Placeable placeable10;
        Placeable placeable11;
        int i10;
        int i11;
        int i12;
        Ref$ObjectRef ref$ObjectRef3;
        int i13;
        OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy2;
        Placeable placeable12;
        Placeable placeable13;
        int i14;
        Placeable placeable14;
        int i15;
        MeasureScope measureScope3;
        float f;
        List list2 = list;
        float fInvoke = this.labelProgress.invoke();
        PaddingValues paddingValues = this.paddingValues;
        int iMo75roundToPx0680j_4 = measureScope.mo75roundToPx0680j_4(paddingValues.mo122calculateBottomPaddingD9Ej5fM());
        long jM777copyZbe2FdA$default = Constraints.m777copyZbe2FdA$default(0, 0, 0, 0, 10, j);
        int size = list2.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size) {
                obj = null;
                break;
            }
            obj = list2.get(i16);
            if (Intrinsics.areEqual(RulerKt.getLayoutId((Measurable) obj), "Leading")) {
                break;
            }
            i16++;
        }
        Measurable measurable2 = (Measurable) obj;
        Placeable placeableMo598measureBRTryo04 = measurable2 != null ? measurable2.mo598measureBRTryo0(jM777copyZbe2FdA$default) : null;
        int i17 = placeableMo598measureBRTryo04 != null ? placeableMo598measureBRTryo04.width : 0;
        int iMax = Math.max(0, placeableMo598measureBRTryo04 != null ? placeableMo598measureBRTryo04.height : 0);
        int size2 = list2.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list2.get(i18);
            if (Intrinsics.areEqual(RulerKt.getLayoutId((Measurable) obj2), "Trailing")) {
                break;
            }
            i18++;
        }
        Measurable measurable3 = (Measurable) obj2;
        if (measurable3 != null) {
            placeable = placeableMo598measureBRTryo04;
            i = i17;
            placeableMo598measureBRTryo0 = measurable3.mo598measureBRTryo0(ConstraintsKt.m794offsetNN6EwU$default(-i17, 0, 2, jM777copyZbe2FdA$default));
        } else {
            placeable = placeableMo598measureBRTryo04;
            i = i17;
            placeableMo598measureBRTryo0 = null;
        }
        int i19 = i + (placeableMo598measureBRTryo0 != null ? placeableMo598measureBRTryo0.width : 0);
        int iMax2 = Math.max(iMax, placeableMo598measureBRTryo0 != null ? placeableMo598measureBRTryo0.height : 0);
        int size3 = list2.size();
        int i20 = 0;
        while (true) {
            if (i20 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list2.get(i20);
            int i21 = size3;
            if (Intrinsics.areEqual(RulerKt.getLayoutId((Measurable) obj3), "Prefix")) {
                break;
            }
            i20++;
            size3 = i21;
        }
        Measurable measurable4 = (Measurable) obj3;
        if (measurable4 != null) {
            placeable2 = placeableMo598measureBRTryo0;
            i2 = i19;
            placeableMo598measureBRTryo02 = measurable4.mo598measureBRTryo0(ConstraintsKt.m794offsetNN6EwU$default(-i19, 0, 2, jM777copyZbe2FdA$default));
        } else {
            placeable2 = placeableMo598measureBRTryo0;
            i2 = i19;
            placeableMo598measureBRTryo02 = null;
        }
        int i22 = i2 + (placeableMo598measureBRTryo02 != null ? placeableMo598measureBRTryo02.width : 0);
        int iMax3 = Math.max(iMax2, placeableMo598measureBRTryo02 != null ? placeableMo598measureBRTryo02.height : 0);
        int size4 = list2.size();
        int i23 = 0;
        while (true) {
            if (i23 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list2.get(i23);
            int i24 = size4;
            if (Intrinsics.areEqual(RulerKt.getLayoutId((Measurable) obj4), "Suffix")) {
                break;
            }
            i23++;
            size4 = i24;
        }
        Measurable measurable5 = (Measurable) obj4;
        if (measurable5 != null) {
            placeable3 = placeableMo598measureBRTryo02;
            i3 = i22;
            placeableMo598measureBRTryo03 = measurable5.mo598measureBRTryo0(ConstraintsKt.m794offsetNN6EwU$default(-i22, 0, 2, jM777copyZbe2FdA$default));
        } else {
            placeable3 = placeableMo598measureBRTryo02;
            i3 = i22;
            placeableMo598measureBRTryo03 = null;
        }
        int i25 = i3 + (placeableMo598measureBRTryo03 != null ? placeableMo598measureBRTryo03.width : 0);
        int iMax4 = Math.max(iMax3, placeableMo598measureBRTryo03 != null ? placeableMo598measureBRTryo03.height : 0);
        int size5 = list2.size();
        int i26 = 0;
        while (true) {
            if (i26 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list2.get(i26);
            int i27 = size5;
            if (Intrinsics.areEqual(RulerKt.getLayoutId((Measurable) obj5), "Label")) {
                break;
            }
            i26++;
            size5 = i27;
        }
        Measurable measurable6 = (Measurable) obj5;
        Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
        int iMo75roundToPx0680j_42 = measureScope.mo75roundToPx0680j_4(paddingValues.mo124calculateRightPaddingu2uoSUM(measureScope.getLayoutDirection())) + measureScope.mo75roundToPx0680j_4(paddingValues.mo123calculateLeftPaddingu2uoSUM(measureScope.getLayoutDirection()));
        int i28 = -LifecyclesKt.lerp(fInvoke, i25 + iMo75roundToPx0680j_42, iMo75roundToPx0680j_42);
        int i29 = -iMo75roundToPx0680j_4;
        Placeable placeableMo598measureBRTryo05 = measurable6 != null ? measurable6.mo598measureBRTryo0(ConstraintsKt.m793offsetNN6EwU(i28, i29, jM777copyZbe2FdA$default)) : null;
        ref$ObjectRef4.element = placeableMo598measureBRTryo05;
        if (placeableMo598measureBRTryo05 != null) {
            jFloatToRawIntBits = (Float.floatToRawIntBits(placeableMo598measureBRTryo05.height) & 4294967295L) | (Float.floatToRawIntBits(placeableMo598measureBRTryo05.width) << 32);
        } else {
            jFloatToRawIntBits = 0;
        }
        this.onLabelMeasured.invoke(new Size(jFloatToRawIntBits));
        int size6 = list2.size();
        int i30 = 0;
        while (true) {
            if (i30 >= size6) {
                obj6 = null;
                break;
            }
            obj6 = list2.get(i30);
            if (Intrinsics.areEqual(RulerKt.getLayoutId((Measurable) obj6), "Supporting")) {
                break;
            }
            i30++;
        }
        Measurable measurable7 = (Measurable) obj6;
        int iMinIntrinsicHeight = measurable7 != null ? measurable7.minIntrinsicHeight(Constraints.m786getMinWidthimpl(j)) : 0;
        Placeable placeable15 = (Placeable) ref$ObjectRef4.element;
        int iMax5 = Math.max((placeable15 != null ? placeable15.height : 0) / 2, measureScope.mo75roundToPx0680j_4(paddingValues.mo125calculateTopPaddingD9Ej5fM()));
        long j3 = j;
        long jM793offsetNN6EwU = ConstraintsKt.m793offsetNN6EwU(-i25, (i29 - iMax5) - iMinIntrinsicHeight, j3);
        Measurable measurable8 = measurable7;
        long jM777copyZbe2FdA$default2 = Constraints.m777copyZbe2FdA$default(0, 0, 0, 0, 11, jM793offsetNN6EwU);
        int size7 = list2.size();
        int i31 = 0;
        while (i31 < size7) {
            Measurable measurable9 = measurable8;
            Measurable measurable10 = (Measurable) list2.get(i31);
            int i32 = iMax5;
            int i33 = size7;
            if (Intrinsics.areEqual(RulerKt.getLayoutId(measurable10), "TextField")) {
                Placeable placeableMo598measureBRTryo06 = measurable10.mo598measureBRTryo0(jM777copyZbe2FdA$default2);
                long jM777copyZbe2FdA$default3 = Constraints.m777copyZbe2FdA$default(0, 0, 0, 0, 14, jM777copyZbe2FdA$default2);
                int size8 = list2.size();
                int i34 = 0;
                while (true) {
                    if (i34 >= size8) {
                        obj7 = null;
                        break;
                    }
                    Object obj8 = list2.get(i34);
                    int i35 = size8;
                    if (Intrinsics.areEqual(RulerKt.getLayoutId((Measurable) obj8), "Hint")) {
                        obj7 = obj8;
                        break;
                    }
                    i34++;
                    size8 = i35;
                }
                Measurable measurable11 = (Measurable) obj7;
                Placeable placeableMo598measureBRTryo07 = measurable11 != null ? measurable11.mo598measureBRTryo0(jM777copyZbe2FdA$default3) : null;
                int iMax6 = Math.max(iMax4, Math.max(placeableMo598measureBRTryo06.height, placeableMo598measureBRTryo07 != null ? placeableMo598measureBRTryo07.height : 0) + i32 + iMo75roundToPx0680j_4);
                int i36 = placeable != null ? placeable.width : 0;
                Placeable placeable16 = placeable2;
                int i37 = placeable2 != null ? placeable16.width : 0;
                Placeable placeable17 = placeable3;
                int i38 = placeable3 != null ? placeable17.width : 0;
                if (placeableMo598measureBRTryo03 != null) {
                    i4 = placeableMo598measureBRTryo03.width;
                    placeable4 = placeable16;
                } else {
                    placeable4 = placeable16;
                    i4 = 0;
                }
                int i39 = placeableMo598measureBRTryo06.width;
                Placeable placeable18 = placeable4;
                Placeable placeable19 = (Placeable) ref$ObjectRef4.element;
                if (placeable19 != null) {
                    i5 = placeable19.width;
                    ref$ObjectRef = ref$ObjectRef4;
                } else {
                    ref$ObjectRef = ref$ObjectRef4;
                    i5 = 0;
                }
                if (placeableMo598measureBRTryo07 != null) {
                    placeable5 = placeableMo598measureBRTryo06;
                    i6 = i36;
                    ref$ObjectRef2 = ref$ObjectRef;
                    j2 = j3;
                    i7 = placeableMo598measureBRTryo07.width;
                    placeable6 = placeableMo598measureBRTryo07;
                    placeable7 = placeableMo598measureBRTryo03;
                    i8 = i38;
                    placeable8 = placeable17;
                    measurable = measurable9;
                    outlinedTextFieldMeasurePolicy = this;
                    placeable9 = placeable;
                    i9 = iMax6;
                    placeable10 = placeable18;
                    measureScope2 = measureScope;
                } else {
                    ref$ObjectRef2 = ref$ObjectRef;
                    placeable5 = placeableMo598measureBRTryo06;
                    i6 = i36;
                    j2 = j3;
                    i7 = 0;
                    placeable6 = placeableMo598measureBRTryo07;
                    placeable7 = placeableMo598measureBRTryo03;
                    i8 = i38;
                    placeable8 = placeable17;
                    measurable = measurable9;
                    outlinedTextFieldMeasurePolicy = this;
                    measureScope2 = measureScope;
                    placeable9 = placeable;
                    i9 = iMax6;
                    placeable10 = placeable18;
                }
                final int iM376calculateWidthIzADHW4 = outlinedTextFieldMeasurePolicy.m376calculateWidthIzADHW4(measureScope2, i6, i37, i8, i4, i39, i5, i7, j2, fInvoke);
                final Placeable placeableMo598measureBRTryo08 = measurable != null ? measurable.mo598measureBRTryo0(Constraints.m777copyZbe2FdA$default(0, iM376calculateWidthIzADHW4, 0, 0, 9, ConstraintsKt.m794offsetNN6EwU$default(0, -i9, 1, jM777copyZbe2FdA$default))) : null;
                int i40 = placeableMo598measureBRTryo08 != null ? placeableMo598measureBRTryo08.height : 0;
                Placeable placeable20 = placeable9;
                int i41 = placeable9 != null ? placeable20.height : 0;
                final Placeable placeable21 = placeable10;
                int i42 = placeable10 != null ? placeable21.height : 0;
                Placeable placeable22 = placeable8;
                int i43 = placeable22 != null ? placeable22.height : 0;
                Placeable placeable23 = placeable7;
                int i44 = placeable23 != null ? placeable23.height : 0;
                Placeable placeable24 = placeable5;
                int i45 = placeable24.height;
                Ref$ObjectRef ref$ObjectRef5 = ref$ObjectRef2;
                Placeable placeable25 = (Placeable) ref$ObjectRef5.element;
                int i46 = placeable25 != null ? placeable25.height : 0;
                int i47 = i40;
                final Placeable placeable26 = placeable6;
                if (placeable26 != null) {
                    placeable11 = placeable23;
                    i10 = i44;
                    i11 = i45;
                    i12 = placeable26.height;
                } else {
                    placeable11 = placeable23;
                    i10 = i44;
                    i11 = i45;
                    i12 = 0;
                }
                if (placeableMo598measureBRTryo08 != null) {
                    ref$ObjectRef3 = ref$ObjectRef5;
                    i13 = placeableMo598measureBRTryo08.height;
                    placeable12 = placeable22;
                    placeable13 = placeable24;
                    i14 = i46;
                    placeable14 = placeable20;
                    i15 = 0;
                    measureScope3 = measureScope;
                    f = fInvoke;
                    outlinedTextFieldMeasurePolicy2 = this;
                } else {
                    ref$ObjectRef3 = ref$ObjectRef5;
                    i13 = 0;
                    outlinedTextFieldMeasurePolicy2 = this;
                    placeable12 = placeable22;
                    placeable13 = placeable24;
                    i14 = i46;
                    placeable14 = placeable20;
                    i15 = 0;
                    measureScope3 = measureScope;
                    f = fInvoke;
                }
                final int iM375calculateHeightmKXJcVc = outlinedTextFieldMeasurePolicy2.m375calculateHeightmKXJcVc(measureScope3, i41, i42, i43, i10, i11, i14, i12, i13, j, f);
                final float f2 = f;
                int i48 = iM375calculateHeightmKXJcVc - i47;
                int size9 = list.size();
                int i49 = i15;
                while (i49 < size9) {
                    Measurable measurable12 = (Measurable) list.get(i49);
                    if (Intrinsics.areEqual(RulerKt.getLayoutId(measurable12), "Container")) {
                        final Placeable placeableMo598measureBRTryo09 = measurable12.mo598measureBRTryo0(ConstraintsKt.Constraints(iM376calculateWidthIzADHW4 != Integer.MAX_VALUE ? iM376calculateWidthIzADHW4 : i15, iM376calculateWidthIzADHW4, i48 != Integer.MAX_VALUE ? i48 : i15, i48));
                        final Placeable placeable27 = placeable14;
                        final Placeable placeable28 = placeable12;
                        final Placeable placeable29 = placeable11;
                        final Ref$ObjectRef ref$ObjectRef6 = ref$ObjectRef3;
                        final Placeable placeable30 = placeable13;
                        return measureScope.layout(iM376calculateWidthIzADHW4, iM375calculateHeightmKXJcVc, EmptyMap.INSTANCE, new Function1() { // from class: androidx.compose.material3.internal.OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj9) {
                                float f3;
                                OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy3;
                                int i50;
                                int i51;
                                int i52;
                                int i53;
                                OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy4;
                                int i54;
                                int i55;
                                int i56;
                                Placeable placeable31;
                                int i57;
                                float f4;
                                float f5;
                                float f6;
                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj9;
                                Placeable placeable32 = (Placeable) ref$ObjectRef6.element;
                                OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy5 = this.f$0;
                                TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0 textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0 = outlinedTextFieldMeasurePolicy5.placeholderAlpha;
                                TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0 textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$02 = outlinedTextFieldMeasurePolicy5.affixAlpha;
                                float density = placementScope.getDensity();
                                LayoutDirection layoutDirection = measureScope.getLayoutDirection();
                                float density2 = placementScope.getDensity() * outlinedTextFieldMeasurePolicy5.horizontalIconPadding;
                                TextFieldLabelPosition$Cutout textFieldLabelPosition$Cutout = outlinedTextFieldMeasurePolicy5.labelPosition;
                                PaddingValues paddingValues2 = outlinedTextFieldMeasurePolicy5.paddingValues;
                                placementScope.place(placeableMo598measureBRTryo09, 0, 0, CropImageView.DEFAULT_ASPECT_RATIO);
                                Placeable placeable33 = placeableMo598measureBRTryo08;
                                int i58 = iM375calculateHeightmKXJcVc - (placeable33 != null ? placeable33.height : 0);
                                int iRoundToInt = MathKt.roundToInt(paddingValues2.mo125calculateTopPaddingD9Ej5fM() * density);
                                Placeable placeable34 = placeable27;
                                if (placeable34 != null) {
                                    f3 = density;
                                    Placeable.PlacementScope.placeRelative$default(placementScope, placeable34, 0, Math.round(((i58 - placeable34.height) / 2.0f) * 1.0f));
                                } else {
                                    f3 = density;
                                }
                                int i59 = iM376calculateWidthIzADHW4;
                                Placeable placeable35 = placeable21;
                                if (placeable32 != null) {
                                    int iRound = outlinedTextFieldMeasurePolicy5.singleLine ? Math.round(((i58 - placeable32.height) / 2.0f) * 1.0f) : iRoundToInt;
                                    outlinedTextFieldMeasurePolicy3 = outlinedTextFieldMeasurePolicy5;
                                    int i60 = -(placeable32.height / 2);
                                    float f7 = f2;
                                    int iLerp = LifecyclesKt.lerp(f7, iRound, i60);
                                    float fCalculateStartPadding = OffsetKt.calculateStartPadding(paddingValues2, layoutDirection) * f3;
                                    float fCalculateEndPadding = OffsetKt.calculateEndPadding(paddingValues2, layoutDirection) * f3;
                                    if (placeable34 == null) {
                                        f4 = fCalculateStartPadding;
                                    } else {
                                        f4 = fCalculateStartPadding;
                                        float f8 = placeable34.width;
                                        float f9 = f4 - density2;
                                        if (f9 < CropImageView.DEFAULT_ASPECT_RATIO) {
                                            f9 = 0.0f;
                                        }
                                        fCalculateStartPadding = f8 + f9;
                                    }
                                    if (placeable35 == null) {
                                        f5 = fCalculateStartPadding;
                                        f6 = fCalculateEndPadding;
                                    } else {
                                        f5 = fCalculateStartPadding;
                                        float f10 = placeable35.width;
                                        float f11 = fCalculateEndPadding - density2;
                                        if (f11 < CropImageView.DEFAULT_ASPECT_RATIO) {
                                            f11 = 0.0f;
                                        }
                                        f6 = f10 + f11;
                                    }
                                    LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
                                    float f12 = layoutDirection == layoutDirection2 ? f4 : fCalculateEndPadding;
                                    float f13 = layoutDirection == layoutDirection2 ? f5 : f6;
                                    Alignment.Horizontal expandedAlignment = Icons$Filled.getExpandedAlignment(textFieldLabelPosition$Cutout);
                                    float f14 = f6;
                                    float fAlign = ((BiasAlignment.Horizontal) expandedAlignment).align(placeable32.width, i59 - MathKt.roundToInt(f5 + f14), layoutDirection) + f13;
                                    Alignment.Horizontal minimizedAlignment = Icons$Filled.getMinimizedAlignment(textFieldLabelPosition$Cutout);
                                    int i61 = placeable32.width;
                                    int iRoundToInt2 = i59 - MathKt.roundToInt(f4 + fCalculateEndPadding);
                                    i50 = i58;
                                    placementScope.place(placeable32, MathKt.roundToInt(LifecyclesKt.lerp(fAlign, ((BiasAlignment.Horizontal) minimizedAlignment).align(i61, iRoundToInt2, layoutDirection) + f12, f7)), iLerp, CropImageView.DEFAULT_ASPECT_RATIO);
                                } else {
                                    outlinedTextFieldMeasurePolicy3 = outlinedTextFieldMeasurePolicy5;
                                    i50 = i58;
                                }
                                Placeable placeable36 = placeable28;
                                if (placeable36 != null) {
                                    if (placeable34 != null) {
                                        placeable31 = placeable36;
                                        i57 = placeable34.width;
                                    } else {
                                        placeable31 = placeable36;
                                        i57 = 0;
                                    }
                                    int i62 = i50;
                                    OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy6 = outlinedTextFieldMeasurePolicy3;
                                    int iPlace$calculateVerticalPosition = OutlinedTextFieldMeasurePolicy.place$calculateVerticalPosition(0, outlinedTextFieldMeasurePolicy6, i62, iRoundToInt, placeable32, placeable31);
                                    i52 = 0;
                                    outlinedTextFieldMeasurePolicy3 = outlinedTextFieldMeasurePolicy6;
                                    i50 = i62;
                                    int i63 = i57;
                                    placeable36 = placeable31;
                                    i51 = iRoundToInt;
                                    Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope, placeable36, i63, iPlace$calculateVerticalPosition, new TextFieldMeasurePolicy$$ExternalSyntheticLambda5(textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$02, (byte) 1), 4);
                                } else {
                                    i51 = iRoundToInt;
                                    i52 = 0;
                                }
                                int i64 = (placeable36 != null ? placeable36.width : 0) + (placeable34 != null ? placeable34.width : 0);
                                int i65 = i51;
                                Placeable placeable37 = placeable30;
                                int i66 = i52;
                                int i67 = i50;
                                OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy7 = outlinedTextFieldMeasurePolicy3;
                                Placeable.PlacementScope.placeRelative$default(placementScope, placeable37, i64, OutlinedTextFieldMeasurePolicy.place$calculateVerticalPosition(i66, outlinedTextFieldMeasurePolicy7, i67, i65, placeable32, placeable37));
                                Placeable placeable38 = placeable26;
                                if (placeable38 != null) {
                                    int iPlace$calculateVerticalPosition2 = OutlinedTextFieldMeasurePolicy.place$calculateVerticalPosition(i66, outlinedTextFieldMeasurePolicy7, i67, i65, placeable32, placeable38);
                                    i53 = i66;
                                    outlinedTextFieldMeasurePolicy4 = outlinedTextFieldMeasurePolicy7;
                                    i54 = i67;
                                    i55 = i65;
                                    Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope, placeable38, i64, iPlace$calculateVerticalPosition2, new TextFieldMeasurePolicy$$ExternalSyntheticLambda5(textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0, (byte) 2), 4);
                                } else {
                                    i53 = i66;
                                    outlinedTextFieldMeasurePolicy4 = outlinedTextFieldMeasurePolicy7;
                                    i54 = i67;
                                    i55 = i65;
                                }
                                Placeable placeable39 = placeable29;
                                if (placeable39 != null) {
                                    int i68 = i54;
                                    i56 = i68;
                                    Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope, placeable39, (i59 - (placeable35 != null ? placeable35.width : 0)) - placeable39.width, OutlinedTextFieldMeasurePolicy.place$calculateVerticalPosition(i53, outlinedTextFieldMeasurePolicy4, i68, i55, placeable32, placeable39), new TextFieldMeasurePolicy$$ExternalSyntheticLambda5(textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$02, (byte) 3), 4);
                                    placementScope = placementScope;
                                } else {
                                    i56 = i54;
                                }
                                if (placeable35 != null) {
                                    Placeable.PlacementScope.placeRelative$default(placementScope, placeable35, i59 - placeable35.width, Math.round(((i56 - placeable35.height) / 2.0f) * 1.0f));
                                }
                                if (placeable33 != null) {
                                    Placeable.PlacementScope.placeRelative$default(placementScope, placeable33, 0, i56);
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                    i49++;
                    iM375calculateHeightmKXJcVc = iM375calculateHeightmKXJcVc;
                }
                throw Fragment$5$$ExternalSyntheticOutline0.m$1("Collection contains no element matching the predicate.");
            }
            i31++;
            j3 = j;
            measurable8 = measurable9;
            size7 = i33;
            placeable3 = placeable3;
            list2 = list2;
            iMax5 = i32;
        }
        throw Fragment$5$$ExternalSyntheticOutline0.m$1("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return intrinsicHeight(intrinsicMeasureScope, list, i, new ScrollState$$ExternalSyntheticLambda3((byte) 27));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return intrinsicWidth(intrinsicMeasureScope, list, i, new ScrollState$$ExternalSyntheticLambda3((byte) 25));
    }
}
