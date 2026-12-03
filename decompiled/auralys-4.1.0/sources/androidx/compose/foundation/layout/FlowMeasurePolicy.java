package androidx.compose.foundation.layout;

import androidx.collection.IntIntPair;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableIntSet;
import androidx.compose.foundation.ScrollState$$ExternalSyntheticLambda0;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import coil3.util.FileSystemsKt;
import com.google.protobuf.ArrayDecoders$Registers;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class FlowMeasurePolicy implements MultiContentMeasurePolicy, RowColumnMeasurePolicy {
    public final CrossAxisAlignment$VerticalCrossAxisAlignment crossAxisAlignment;
    public final float crossAxisArrangementSpacing;
    public final Arrangement$Horizontal horizontalArrangement;
    public final float mainAxisSpacing;
    public final FlowLayoutOverflowState overflow;
    public final Arrangement$Vertical verticalArrangement;

    public FlowMeasurePolicy(Arrangement$Horizontal arrangement$Horizontal, Arrangement$Vertical arrangement$Vertical, float f, CrossAxisAlignment$VerticalCrossAxisAlignment crossAxisAlignment$VerticalCrossAxisAlignment, float f2, FlowLayoutOverflowState flowLayoutOverflowState) {
        this.horizontalArrangement = arrangement$Horizontal;
        this.verticalArrangement = arrangement$Vertical;
        this.mainAxisSpacing = f;
        this.crossAxisAlignment = crossAxisAlignment$VerticalCrossAxisAlignment;
        this.crossAxisArrangementSpacing = f2;
        this.overflow = flowLayoutOverflowState;
    }

    public static int intrinsicCrossAxisSize(List list, int i, int i2, int i3, FlowLayoutOverflowState flowLayoutOverflowState) {
        boolean z;
        boolean z2;
        long jM1constructorimpl = IntIntPair.m1constructorimpl(0, 0);
        if (!list.isEmpty()) {
            int i4 = Integer.MAX_VALUE;
            ArrayDecoders$Registers arrayDecoders$Registers = new ArrayDecoders$Registers(flowLayoutOverflowState, ConstraintsKt.Constraints(0, i, 0, Integer.MAX_VALUE), i2, i3);
            Measurable measurable = (Measurable) CollectionsKt.getOrNull(0, list);
            int iMinIntrinsicHeight = measurable != null ? measurable.minIntrinsicHeight(i) : 0;
            int iMinIntrinsicWidth = measurable != null ? measurable.minIntrinsicWidth(iMinIntrinsicHeight) : 0;
            boolean z3 = true;
            if (list.size() > 1) {
                z = true;
            } else {
                z = true;
                z3 = false;
            }
            int i5 = 0;
            if (arrayDecoders$Registers.m913getWrapInfoOpUlnko(z3, 0, IntIntPair.m1constructorimpl(i, Integer.MAX_VALUE), measurable == null ? null : new IntIntPair(IntIntPair.m1constructorimpl(iMinIntrinsicWidth, iMinIntrinsicHeight)), 0, 0, 0, false, false).isLastItemInContainer) {
                flowLayoutOverflowState.getClass();
                jM1constructorimpl = jM1constructorimpl;
            } else {
                int size = list.size();
                int i6 = i;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    if (i9 >= size) {
                        break;
                    }
                    int i12 = i6 - iMinIntrinsicWidth;
                    int i13 = i9 + 1;
                    int iMax = Math.max(i8, iMinIntrinsicHeight);
                    Measurable measurable2 = (Measurable) CollectionsKt.getOrNull(i13, list);
                    iMinIntrinsicHeight = measurable2 != null ? measurable2.minIntrinsicHeight(i) : 0;
                    int iMinIntrinsicWidth2 = measurable2 != null ? measurable2.minIntrinsicWidth(iMinIntrinsicHeight) + i2 : 0;
                    if (i9 + 2 < list.size()) {
                        i9 = i13;
                        z2 = z;
                    } else {
                        i9 = i13;
                        z2 = false;
                    }
                    int i14 = i9 - i11;
                    int i15 = i7;
                    int i16 = iMinIntrinsicWidth2;
                    FlowLayoutBuildingBlocks$WrapInfo flowLayoutBuildingBlocks$WrapInfoM913getWrapInfoOpUlnko = arrayDecoders$Registers.m913getWrapInfoOpUlnko(z2, i14, IntIntPair.m1constructorimpl(i12, i4), measurable2 == null ? null : new IntIntPair(IntIntPair.m1constructorimpl(iMinIntrinsicWidth2, iMinIntrinsicHeight)), i15, i5, iMax, false, false);
                    if (flowLayoutBuildingBlocks$WrapInfoM913getWrapInfoOpUlnko.isLastItemInLine) {
                        int i17 = iMax + i3 + i5;
                        arrayDecoders$Registers.getWrapEllipsisInfo(flowLayoutBuildingBlocks$WrapInfoM913getWrapInfoOpUlnko, measurable2 != null, i15, i17, i12, i14);
                        int i18 = i16 - i2;
                        i7 = i15 + 1;
                        if (flowLayoutBuildingBlocks$WrapInfoM913getWrapInfoOpUlnko.isLastItemInContainer) {
                            i10 = i9;
                            i5 = i17;
                            break;
                        }
                        i6 = i;
                        i11 = i9;
                        iMinIntrinsicWidth = i18;
                        i5 = i17;
                        i8 = 0;
                    } else {
                        iMinIntrinsicWidth = i16;
                        i6 = i12;
                        i7 = i15;
                        i8 = iMax;
                    }
                    i10 = i9;
                    i4 = Integer.MAX_VALUE;
                    z = true;
                }
                jM1constructorimpl = IntIntPair.m1constructorimpl(i5 - i3, i10);
            }
        }
        return (int) (jM1constructorimpl >> 32);
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    /* renamed from: createConstraints-xF2OJ5Q */
    public final long mo119createConstraintsxF2OJ5Q(int i, int i2, int i3, boolean z) {
        RowMeasurePolicy rowMeasurePolicy = RowKt.DefaultRowMeasurePolicy;
        return !z ? ConstraintsKt.Constraints(i, i2, 0, i3) : FileSystemsKt.m880fitPrioritizingWidthZbe2FdA(i, i2, 0, i3);
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    public final int crossAxisSize(Placeable placeable) {
        return placeable.getMeasuredHeight();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlowMeasurePolicy)) {
            return false;
        }
        FlowMeasurePolicy flowMeasurePolicy = (FlowMeasurePolicy) obj;
        return this.horizontalArrangement.equals(flowMeasurePolicy.horizontalArrangement) && this.verticalArrangement.equals(flowMeasurePolicy.verticalArrangement) && Dp.m796equalsimpl0(this.mainAxisSpacing, flowMeasurePolicy.mainAxisSpacing) && this.crossAxisAlignment.equals(flowMeasurePolicy.crossAxisAlignment) && Dp.m796equalsimpl0(this.crossAxisArrangementSpacing, flowMeasurePolicy.crossAxisArrangementSpacing) && Intrinsics.areEqual(this.overflow, flowMeasurePolicy.overflow);
    }

    public final int hashCode() {
        return this.overflow.hashCode() + IntIntPair$$ExternalSyntheticOutline0.m(Integer.MAX_VALUE, IntIntPair$$ExternalSyntheticOutline0.m(Integer.MAX_VALUE, IntIntPair$$ExternalSyntheticOutline0.m(this.crossAxisArrangementSpacing, IntIntPair$$ExternalSyntheticOutline0.m(-1.0f, IntIntPair$$ExternalSyntheticOutline0.m(this.mainAxisSpacing, (this.verticalArrangement.hashCode() + ((this.horizontalArrangement.hashCode() + (Boolean.hashCode(true) * 31)) * 31)) * 31, 31), 31), 31), 31), 31);
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    public final int mainAxisSize(Placeable placeable) {
        return placeable.getMeasuredWidth();
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public final int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        List list2 = (List) CollectionsKt.getOrNull(1, list);
        Measurable measurable = list2 != null ? (Measurable) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.getOrNull(2, list);
        Measurable measurable2 = list3 != null ? (Measurable) CollectionsKt.firstOrNull(list3) : null;
        long jConstraints$default = ConstraintsKt.Constraints$default(0, i, 0, 0, 13);
        FlowLayoutOverflowState flowLayoutOverflowState = this.overflow;
        flowLayoutOverflowState.m120setOverflowMeasurableshBUhpc$foundation_layout(measurable, measurable2, jConstraints$default);
        List list4 = (List) CollectionsKt.firstOrNull(list);
        if (list4 == null) {
            list4 = EmptyList.INSTANCE;
        }
        return intrinsicCrossAxisSize(list4, i, intrinsicMeasureScope.mo75roundToPx0680j_4(this.mainAxisSpacing), intrinsicMeasureScope.mo75roundToPx0680j_4(this.crossAxisArrangementSpacing), flowLayoutOverflowState);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public final int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        List list2 = (List) CollectionsKt.getOrNull(1, list);
        Measurable measurable = list2 != null ? (Measurable) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.getOrNull(2, list);
        this.overflow.m120setOverflowMeasurableshBUhpc$foundation_layout(measurable, list3 != null ? (Measurable) CollectionsKt.firstOrNull(list3) : null, ConstraintsKt.Constraints$default(0, 0, 0, i, 7));
        List list4 = (List) CollectionsKt.firstOrNull(list);
        if (list4 == null) {
            list4 = EmptyList.INSTANCE;
        }
        int iMo75roundToPx0680j_4 = intrinsicMeasureScope.mo75roundToPx0680j_4(this.mainAxisSpacing);
        int size = list4.size();
        int i2 = 0;
        int iMax = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < size) {
            int iMaxIntrinsicWidth = ((Measurable) list4.get(i2)).maxIntrinsicWidth(i) + iMo75roundToPx0680j_4;
            int i5 = i2 + 1;
            if (i5 - i3 == Integer.MAX_VALUE || i5 == list4.size()) {
                iMax = Math.max(iMax, (i4 + iMaxIntrinsicWidth) - iMo75roundToPx0680j_4);
                i3 = i2;
                i4 = 0;
            } else {
                i4 += iMaxIntrinsicWidth;
            }
            i2 = i5;
        }
        return iMax;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    /* renamed from: measure-3p2s80s, reason: not valid java name */
    public final MeasureResult mo121measure3p2s80s(MeasureScope measureScope, List list, long j) {
        Measurable measurable;
        Iterator it;
        MutableVector mutableVector;
        int i;
        Placeable placeable;
        IntIntPair intIntPair;
        FlowLayoutBuildingBlocks$WrapInfo flowLayoutBuildingBlocks$WrapInfo;
        int i2;
        char c;
        Measurable measurable2;
        ArrayList arrayList;
        int i3;
        int i4;
        Placeable placeable2;
        IntIntPair intIntPair2;
        Measurable measurable3;
        int i5;
        IntIntPair intIntPair3;
        FlowLayoutBuildingBlocks$WrapInfo flowLayoutBuildingBlocks$WrapInfo2;
        long jM1constructorimpl;
        long jM1constructorimpl2;
        Placeable placeableMo598measureBRTryo0;
        boolean zIsEmpty = ((ArrayList) list).isEmpty();
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        if (!zIsEmpty) {
            int iM783getMaxHeightimpl = Constraints.m783getMaxHeightimpl(j);
            FlowLayoutOverflowState flowLayoutOverflowState = this.overflow;
            if (iM783getMaxHeightimpl != 0) {
                List list2 = (List) CollectionsKt.first(list);
                if (list2.isEmpty()) {
                    return measureScope.layout(0, 0, emptyMap, new OffsetKt$$ExternalSyntheticLambda0((byte) 5));
                }
                List list3 = (List) CollectionsKt.getOrNull(1, list);
                Measurable measurable4 = list3 != null ? (Measurable) CollectionsKt.firstOrNull(list3) : null;
                List list4 = (List) CollectionsKt.getOrNull(2, list);
                Measurable measurable5 = list4 != null ? (Measurable) CollectionsKt.firstOrNull(list4) : null;
                list2.size();
                flowLayoutOverflowState.getClass();
                LayoutOrientation layoutOrientation = LayoutOrientation.Horizontal;
                long jM130constructorimpl = OffsetKt.m130constructorimpl(j, layoutOrientation);
                long jM142toBoxConstraintsOenEA2s = OffsetKt.m142toBoxConstraintsOenEA2s(ConstraintsKt.Constraints(0, Constraints.m784getMaxWidthimpl(jM130constructorimpl), (10 & 4) != 0 ? Constraints.m785getMinHeightimpl(jM130constructorimpl) : 0, Constraints.m783getMaxHeightimpl(jM130constructorimpl)));
                if (measurable4 != null) {
                    if (OffsetKt.getWeight(OffsetKt.getRowColumnParentData(measurable4)) == CropImageView.DEFAULT_ASPECT_RATIO) {
                        OffsetKt.getRowColumnParentData(measurable4);
                        Placeable placeableMo598measureBRTryo02 = measurable4.mo598measureBRTryo0(jM142toBoxConstraintsOenEA2s);
                        placeableMo598measureBRTryo02.getMeasuredWidth();
                        placeableMo598measureBRTryo02.getMeasuredHeight();
                        placeableMo598measureBRTryo02.getMeasuredWidth();
                        placeableMo598measureBRTryo02.getMeasuredHeight();
                    } else {
                        measurable4.minIntrinsicHeight(measurable4.minIntrinsicWidth(Integer.MAX_VALUE));
                    }
                }
                if (measurable5 != null) {
                    if (OffsetKt.getWeight(OffsetKt.getRowColumnParentData(measurable5)) == CropImageView.DEFAULT_ASPECT_RATIO) {
                        OffsetKt.getRowColumnParentData(measurable5);
                        Placeable placeableMo598measureBRTryo03 = measurable5.mo598measureBRTryo0(jM142toBoxConstraintsOenEA2s);
                        placeableMo598measureBRTryo03.getMeasuredWidth();
                        placeableMo598measureBRTryo03.getMeasuredHeight();
                        placeableMo598measureBRTryo03.getMeasuredWidth();
                        placeableMo598measureBRTryo03.getMeasuredHeight();
                    } else {
                        measurable5.minIntrinsicHeight(measurable5.minIntrinsicWidth(Integer.MAX_VALUE));
                    }
                }
                Iterator it2 = list2.iterator();
                long jM130constructorimpl2 = OffsetKt.m130constructorimpl(j, layoutOrientation);
                MutableVector mutableVector2 = new MutableVector(new MeasureResult[16]);
                int iM784getMaxWidthimpl = Constraints.m784getMaxWidthimpl(jM130constructorimpl2);
                int iM786getMinWidthimpl = Constraints.m786getMinWidthimpl(jM130constructorimpl2);
                int iM783getMaxHeightimpl2 = Constraints.m783getMaxHeightimpl(jM130constructorimpl2);
                MutableIntObjectMap mutableIntObjectMap = IntObjectMapKt.EmptyIntObjectMap;
                MutableIntObjectMap mutableIntObjectMap2 = new MutableIntObjectMap();
                ArrayList arrayList2 = new ArrayList();
                int iCeil = (int) Math.ceil(measureScope.mo81toPx0680j_4(this.mainAxisSpacing));
                int iCeil2 = (int) Math.ceil(measureScope.mo81toPx0680j_4(this.crossAxisArrangementSpacing));
                long jConstraints = ConstraintsKt.Constraints(0, iM784getMaxWidthimpl, 0, iM783getMaxHeightimpl2);
                long jM142toBoxConstraintsOenEA2s2 = OffsetKt.m142toBoxConstraintsOenEA2s(ConstraintsKt.Constraints(0, Constraints.m784getMaxWidthimpl(jConstraints), (10 & 4) != 0 ? Constraints.m785getMinHeightimpl(jConstraints) : 0, Constraints.m783getMaxHeightimpl(jConstraints)));
                if (it2.hasNext()) {
                    try {
                        measurable = (Measurable) it2.next();
                    } catch (IndexOutOfBoundsException unused) {
                    }
                } else {
                    measurable = null;
                }
                if (measurable != null) {
                    if (OffsetKt.getWeight(OffsetKt.getRowColumnParentData(measurable)) == CropImageView.DEFAULT_ASPECT_RATIO) {
                        OffsetKt.getRowColumnParentData(measurable);
                        placeableMo598measureBRTryo0 = measurable.mo598measureBRTryo0(jM142toBoxConstraintsOenEA2s2);
                        it = it2;
                        jM1constructorimpl2 = IntIntPair.m1constructorimpl(placeableMo598measureBRTryo0.getMeasuredWidth(), placeableMo598measureBRTryo0.getMeasuredHeight());
                    } else {
                        it = it2;
                        int iMinIntrinsicWidth = measurable.minIntrinsicWidth(Integer.MAX_VALUE);
                        Measurable measurable6 = measurable;
                        jM1constructorimpl2 = IntIntPair.m1constructorimpl(iMinIntrinsicWidth, measurable6.minIntrinsicHeight(iMinIntrinsicWidth));
                        measurable = measurable6;
                        placeableMo598measureBRTryo0 = null;
                    }
                    mutableVector = mutableVector2;
                    i = iM786getMinWidthimpl;
                    intIntPair = new IntIntPair(jM1constructorimpl2);
                    placeable = placeableMo598measureBRTryo0;
                } else {
                    it = it2;
                    mutableVector = mutableVector2;
                    i = iM786getMinWidthimpl;
                    placeable = null;
                    intIntPair = null;
                }
                Placeable placeable3 = placeable;
                Integer numValueOf = intIntPair != null ? Integer.valueOf((int) (intIntPair.packedValue >> 32)) : null;
                Integer numValueOf2 = intIntPair != null ? Integer.valueOf((int) (intIntPair.packedValue & 4294967295L)) : null;
                int[] iArr = new int[16];
                int[] iArr2 = new int[16];
                MutableVector mutableVector3 = mutableVector;
                MutableIntSet mutableIntSet = new MutableIntSet();
                Integer num = numValueOf2;
                FlowLayoutOverflowState flowLayoutOverflowState2 = this.overflow;
                ArrayDecoders$Registers arrayDecoders$Registers = new ArrayDecoders$Registers(flowLayoutOverflowState2, jM130constructorimpl2, iCeil, iCeil2);
                IntIntPair intIntPair4 = intIntPair;
                FlowLayoutBuildingBlocks$WrapInfo flowLayoutBuildingBlocks$WrapInfoM913getWrapInfoOpUlnko = arrayDecoders$Registers.m913getWrapInfoOpUlnko(it.hasNext(), 0, IntIntPair.m1constructorimpl(iM784getMaxWidthimpl, iM783getMaxHeightimpl2), intIntPair4, 0, 0, 0, false, false);
                if (flowLayoutBuildingBlocks$WrapInfoM913getWrapInfoOpUlnko.isLastItemInContainer) {
                    flowLayoutBuildingBlocks$WrapInfo = flowLayoutBuildingBlocks$WrapInfoM913getWrapInfoOpUlnko;
                    arrayDecoders$Registers.getWrapEllipsisInfo(flowLayoutBuildingBlocks$WrapInfo, intIntPair4 != null, -1, 0, iM784getMaxWidthimpl, 0);
                } else {
                    flowLayoutBuildingBlocks$WrapInfo = flowLayoutBuildingBlocks$WrapInfoM913getWrapInfoOpUlnko;
                }
                Measurable measurable7 = measurable;
                FlowLayoutBuildingBlocks$WrapInfo flowLayoutBuildingBlocks$WrapInfo3 = flowLayoutBuildingBlocks$WrapInfo;
                int[] iArrCopyOf = iArr2;
                int[] iArrCopyOf2 = iArr;
                int i6 = iM783getMaxHeightimpl2;
                int i7 = iM784getMaxWidthimpl;
                Integer numValueOf3 = numValueOf;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                while (!flowLayoutBuildingBlocks$WrapInfo3.isLastItemInContainer && measurable7 != null) {
                    numValueOf3.getClass();
                    int iIntValue = numValueOf3.intValue();
                    num.getClass();
                    int iIntValue2 = num.intValue();
                    long j2 = jConstraints;
                    int i16 = i12 + iIntValue;
                    int iMax = Math.max(i8, iIntValue2);
                    int i17 = i7 - iIntValue;
                    int i18 = i9 + 1;
                    flowLayoutOverflowState2.getClass();
                    ArrayList arrayList3 = arrayList2;
                    arrayList3.add(measurable7);
                    mutableIntObjectMap2.set(i9, placeable3);
                    measurable7.getParentData();
                    int i19 = i18 - i13;
                    if (it.hasNext()) {
                        try {
                            measurable2 = (Measurable) it.next();
                        } catch (IndexOutOfBoundsException unused2) {
                        }
                    } else {
                        measurable2 = null;
                    }
                    if (measurable2 != null) {
                        if (OffsetKt.getWeight(OffsetKt.getRowColumnParentData(measurable2)) == CropImageView.DEFAULT_ASPECT_RATIO) {
                            OffsetKt.getRowColumnParentData(measurable2);
                            Placeable placeableMo598measureBRTryo04 = measurable2.mo598measureBRTryo0(jM142toBoxConstraintsOenEA2s2);
                            i3 = i18;
                            jM1constructorimpl = IntIntPair.m1constructorimpl(placeableMo598measureBRTryo04.getMeasuredWidth(), placeableMo598measureBRTryo04.getMeasuredHeight());
                            placeable2 = placeableMo598measureBRTryo04;
                            i4 = i;
                            arrayList = arrayList3;
                        } else {
                            int iMinIntrinsicWidth2 = measurable2.minIntrinsicWidth(Integer.MAX_VALUE);
                            arrayList = arrayList3;
                            i4 = i;
                            long jM1constructorimpl3 = IntIntPair.m1constructorimpl(iMinIntrinsicWidth2, measurable2.minIntrinsicHeight(iMinIntrinsicWidth2));
                            i3 = i18;
                            placeable2 = null;
                            jM1constructorimpl = jM1constructorimpl3;
                        }
                        intIntPair2 = new IntIntPair(jM1constructorimpl);
                    } else {
                        arrayList = arrayList3;
                        i3 = i18;
                        i4 = i;
                        placeable2 = null;
                        intIntPair2 = null;
                    }
                    numValueOf3 = intIntPair2 != null ? Integer.valueOf(((int) (intIntPair2.packedValue >> 32)) + iCeil) : null;
                    Integer numValueOf4 = intIntPair2 != null ? Integer.valueOf((int) (intIntPair2.packedValue & 4294967295L)) : null;
                    boolean zHasNext = it.hasNext();
                    int i20 = i14;
                    long jM1constructorimpl4 = IntIntPair.m1constructorimpl(i17, i6);
                    if (intIntPair2 == null) {
                        measurable3 = measurable2;
                        i5 = i17;
                        intIntPair3 = null;
                    } else {
                        numValueOf3.getClass();
                        int iIntValue3 = numValueOf3.intValue();
                        numValueOf4.getClass();
                        measurable3 = measurable2;
                        i5 = i17;
                        intIntPair3 = new IntIntPair(IntIntPair.m1constructorimpl(iIntValue3, numValueOf4.intValue()));
                    }
                    FlowLayoutBuildingBlocks$WrapInfo flowLayoutBuildingBlocks$WrapInfoM913getWrapInfoOpUlnko2 = arrayDecoders$Registers.m913getWrapInfoOpUlnko(zHasNext, i19, jM1constructorimpl4, intIntPair3, i20, i15, iMax, false, false);
                    if (flowLayoutBuildingBlocks$WrapInfoM913getWrapInfoOpUlnko2.isLastItemInLine) {
                        int iMin = Math.min(Math.max(i4, i16), iM784getMaxWidthimpl);
                        int i21 = i15 + iMax;
                        flowLayoutBuildingBlocks$WrapInfo2 = flowLayoutBuildingBlocks$WrapInfoM913getWrapInfoOpUlnko2;
                        arrayDecoders$Registers.getWrapEllipsisInfo(flowLayoutBuildingBlocks$WrapInfo2, intIntPair2 != null, i20, i21, i5, i19);
                        int i22 = i10 + 1;
                        if (iArrCopyOf.length < i22) {
                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, Math.max(i22, (iArrCopyOf.length * 3) / 2));
                        }
                        iArrCopyOf[i10] = iMax;
                        i10++;
                        i6 = (i6 - i21) - iCeil2;
                        int i23 = i11 + 1;
                        if (iArrCopyOf2.length < i23) {
                            iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, Math.max(i23, (iArrCopyOf2.length * 3) / 2));
                        }
                        iArrCopyOf2[i11] = i3;
                        i11++;
                        i14 = i20 + 1;
                        i15 = i21 + iCeil2;
                        i13 = i3;
                        numValueOf3 = numValueOf3 != null ? Integer.valueOf(numValueOf3.intValue() - iCeil) : null;
                        i4 = iMin;
                        i5 = iM784getMaxWidthimpl;
                        i8 = 0;
                        i16 = 0;
                    } else {
                        flowLayoutBuildingBlocks$WrapInfo2 = flowLayoutBuildingBlocks$WrapInfoM913getWrapInfoOpUlnko2;
                        i14 = i20;
                        i8 = iMax;
                    }
                    measurable7 = measurable3;
                    i7 = i5;
                    flowLayoutBuildingBlocks$WrapInfo3 = flowLayoutBuildingBlocks$WrapInfo2;
                    i = i4;
                    placeable3 = placeable2;
                    i9 = i3;
                    arrayList2 = arrayList;
                    i12 = i16;
                    num = numValueOf4;
                    jConstraints = j2;
                }
                ArrayList arrayList4 = arrayList2;
                long j3 = jConstraints;
                int i24 = i;
                int size = arrayList4.size();
                Placeable[] placeableArr = new Placeable[size];
                for (int i25 = 0; i25 < size; i25++) {
                    placeableArr[i25] = mutableIntObjectMap2.get(i25);
                }
                int[] iArr3 = new int[i11];
                int[] iArr4 = new int[i11];
                final MeasureScope measureScope2 = measureScope;
                MeasureScope measureScope3 = new MeasureScope() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$breakDownItems$subMeasureScope$1
                    @Override // androidx.compose.ui.unit.Density
                    public final float getDensity() {
                        return measureScope2.getDensity();
                    }

                    @Override // androidx.compose.ui.unit.Density
                    public final float getFontScale() {
                        return measureScope2.getFontScale();
                    }

                    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
                    public final LayoutDirection getLayoutDirection() {
                        return measureScope2.getLayoutDirection();
                    }
                };
                int iMax2 = i24;
                int[] iArr5 = iArrCopyOf2;
                int i26 = 0;
                int i27 = 0;
                int i28 = 0;
                while (i27 < i11) {
                    int i29 = iArr5[i27];
                    if (i27 < 0 || i27 >= i10) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m("Index must be between 0 and size");
                        return null;
                    }
                    int iM783getMaxHeightimpl3 = iArrCopyOf[i27];
                    if (mutableIntSet.contains(i27)) {
                        c = 65535;
                    } else {
                        c = 65535;
                        iM783getMaxHeightimpl3 = Constraints.m783getMaxHeightimpl(j3) == Integer.MAX_VALUE ? Integer.MAX_VALUE : Constraints.m783getMaxHeightimpl(j3) - i28;
                    }
                    int[] iArr6 = iArr5;
                    ArrayList arrayList5 = arrayList4;
                    int i30 = i10;
                    MeasureScope measureScope4 = measureScope3;
                    int i31 = iMax2;
                    MeasureResult measureResultMeasure = OffsetKt.measure(this, i31, Constraints.m785getMinHeightimpl(j3), Constraints.m784getMaxWidthimpl(j3), iM783getMaxHeightimpl3, iCeil, measureScope4, arrayList5, placeableArr, i26, i29, iArr3, i27);
                    int width = measureResultMeasure.getWidth();
                    int height = measureResultMeasure.getHeight();
                    iArr4[i27] = height;
                    i28 += height;
                    iMax2 = Math.max(i31, width);
                    mutableVector3.add(measureResultMeasure);
                    i27++;
                    measureScope3 = measureScope4;
                    i26 = i29;
                    measureScope2 = measureScope;
                    iArr5 = iArr6;
                    i10 = i30;
                    iArrCopyOf = iArrCopyOf;
                    i11 = i11;
                    mutableIntSet = mutableIntSet;
                    arrayList4 = arrayList5;
                }
                MeasureScope measureScope5 = measureScope2;
                int i32 = iMax2;
                if (mutableVector3.size == 0) {
                    i32 = 0;
                    i2 = 0;
                } else {
                    i2 = i28;
                }
                Arrangement$Vertical arrangement$Vertical = this.verticalArrangement;
                int iMo75roundToPx0680j_4 = ((mutableVector3.size - 1) * measureScope5.mo75roundToPx0680j_4(arrangement$Vertical.mo112getSpacingD9Ej5fM())) + i2;
                int iM785getMinHeightimpl = Constraints.m785getMinHeightimpl(jM130constructorimpl2);
                int iM783getMaxHeightimpl4 = Constraints.m783getMaxHeightimpl(jM130constructorimpl2);
                if (iMo75roundToPx0680j_4 < iM785getMinHeightimpl) {
                    iMo75roundToPx0680j_4 = iM785getMinHeightimpl;
                }
                if (iMo75roundToPx0680j_4 <= iM783getMaxHeightimpl4) {
                    iM783getMaxHeightimpl4 = iMo75roundToPx0680j_4;
                }
                arrangement$Vertical.arrange(measureScope5, iM783getMaxHeightimpl4, iArr4, iArr3);
                int iM786getMinWidthimpl2 = Constraints.m786getMinWidthimpl(jM130constructorimpl2);
                int iM784getMaxWidthimpl2 = Constraints.m784getMaxWidthimpl(jM130constructorimpl2);
                if (i32 < iM786getMinWidthimpl2) {
                    i32 = iM786getMinWidthimpl2;
                }
                if (i32 <= iM784getMaxWidthimpl2) {
                    iM784getMaxWidthimpl2 = i32;
                }
                return measureScope5.layout(iM784getMaxWidthimpl2, iM783getMaxHeightimpl4, emptyMap, new ScrollState$$ExternalSyntheticLambda0((byte) 12, mutableVector3));
            }
            flowLayoutOverflowState.getClass();
        }
        return measureScope.layout(0, 0, emptyMap, new OffsetKt$$ExternalSyntheticLambda0((byte) 4));
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public final int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        List list2 = (List) CollectionsKt.getOrNull(1, list);
        Measurable measurable = list2 != null ? (Measurable) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.getOrNull(2, list);
        Measurable measurable2 = list3 != null ? (Measurable) CollectionsKt.firstOrNull(list3) : null;
        long jConstraints$default = ConstraintsKt.Constraints$default(0, i, 0, 0, 13);
        FlowLayoutOverflowState flowLayoutOverflowState = this.overflow;
        flowLayoutOverflowState.m120setOverflowMeasurableshBUhpc$foundation_layout(measurable, measurable2, jConstraints$default);
        List list4 = (List) CollectionsKt.firstOrNull(list);
        if (list4 == null) {
            list4 = EmptyList.INSTANCE;
        }
        return intrinsicCrossAxisSize(list4, i, intrinsicMeasureScope.mo75roundToPx0680j_4(this.mainAxisSpacing), intrinsicMeasureScope.mo75roundToPx0680j_4(this.crossAxisArrangementSpacing), flowLayoutOverflowState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public final int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        int i2;
        int[] iArr;
        FlowLayoutOverflowState flowLayoutOverflowState;
        int[] iArr2;
        IntIntPair intIntPair;
        List list2;
        long jM1constructorimpl;
        int i3;
        int i4;
        int i5;
        int i6 = i;
        int i7 = 1;
        List list3 = (List) CollectionsKt.getOrNull(1, list);
        Measurable measurable = list3 != null ? (Measurable) CollectionsKt.firstOrNull(list3) : null;
        char c = 2;
        List list4 = (List) CollectionsKt.getOrNull(2, list);
        this.overflow.m120setOverflowMeasurableshBUhpc$foundation_layout(measurable, list4 != null ? (Measurable) CollectionsKt.firstOrNull(list4) : null, ConstraintsKt.Constraints$default(0, 0, 0, i6, 7));
        List list5 = (List) CollectionsKt.firstOrNull(list);
        if (list5 == null) {
            list5 = EmptyList.INSTANCE;
        }
        int iMo75roundToPx0680j_4 = intrinsicMeasureScope.mo75roundToPx0680j_4(this.mainAxisSpacing);
        int iMo75roundToPx0680j_42 = intrinsicMeasureScope.mo75roundToPx0680j_4(this.crossAxisArrangementSpacing);
        long jM1constructorimpl2 = IntIntPair.m1constructorimpl(0, 0);
        if (list5.isEmpty()) {
            return 0;
        }
        int size = list5.size();
        int[] iArr3 = new int[size];
        int size2 = list5.size();
        int[] iArr4 = new int[size2];
        int size3 = list5.size();
        int i8 = 0;
        while (i8 < size3) {
            Measurable measurable2 = (Measurable) list5.get(i8);
            char c2 = c;
            int iMinIntrinsicWidth = measurable2.minIntrinsicWidth(i6);
            iArr3[i8] = iMinIntrinsicWidth;
            iArr4[i8] = measurable2.minIntrinsicHeight(iMinIntrinsicWidth);
            i8++;
            c = c2;
        }
        int size4 = list5.size();
        FlowLayoutOverflowState flowLayoutOverflowState2 = this.overflow;
        if (Integer.MAX_VALUE < size4) {
            flowLayoutOverflowState2.getClass();
        }
        if (Integer.MAX_VALUE >= list5.size()) {
            flowLayoutOverflowState2.getClass();
        }
        int iMin = Math.min(Integer.MAX_VALUE, list5.size());
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i9 += iArr3[i10];
        }
        int size5 = ((list5.size() - 1) * iMo75roundToPx0680j_4) + i9;
        if (size2 == 0) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$1();
            return 0;
        }
        int i11 = iArr4[0];
        int i12 = size2 - 1;
        if (1 <= i12) {
            int i13 = 1;
            i2 = 0;
            while (true) {
                int i14 = iArr4[i13];
                if (i11 < i14) {
                    i11 = i14;
                }
                if (i13 == i12) {
                    break;
                }
                i13++;
            }
        } else {
            i2 = 0;
        }
        if (size == 0) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$1();
            return 0;
        }
        int i15 = iArr3[i2];
        int i16 = size - 1;
        if (1 <= i16) {
            int i17 = 1;
            while (true) {
                int i18 = iArr3[i17];
                if (i15 < i18) {
                    i15 = i18;
                }
                if (i17 == i16) {
                    break;
                }
                i17++;
            }
        }
        int i19 = size5;
        while (i15 <= i19 && i11 != i6) {
            int i20 = (i15 + i19) / 2;
            if (list5.isEmpty()) {
                list2 = list5;
                iArr2 = iArr3;
                jM1constructorimpl = jM1constructorimpl2;
                iArr = iArr4;
                flowLayoutOverflowState = flowLayoutOverflowState2;
            } else {
                int i21 = i2;
                iArr = iArr4;
                flowLayoutOverflowState = flowLayoutOverflowState2;
                ArrayDecoders$Registers arrayDecoders$Registers = new ArrayDecoders$Registers(flowLayoutOverflowState, ConstraintsKt.Constraints(i21, i20, i21, Integer.MAX_VALUE), iMo75roundToPx0680j_4, iMo75roundToPx0680j_42);
                Measurable measurable3 = (Measurable) CollectionsKt.getOrNull(i21, list5);
                int i22 = measurable3 != null ? iArr[i21] : i21;
                int i23 = measurable3 != null ? iArr3[i21] : 0;
                boolean z = list5.size() > i7 ? i7 : 0;
                long jM1constructorimpl3 = IntIntPair.m1constructorimpl(i20, Integer.MAX_VALUE);
                if (measurable3 == null) {
                    iArr2 = iArr3;
                    intIntPair = null;
                } else {
                    iArr2 = iArr3;
                    intIntPair = new IntIntPair(IntIntPair.m1constructorimpl(i23, i22));
                }
                int i24 = 0;
                if (arrayDecoders$Registers.m913getWrapInfoOpUlnko(z, 0, jM1constructorimpl3, intIntPair, 0, 0, 0, false, false).isLastItemInContainer) {
                    flowLayoutOverflowState.getClass();
                    list2 = list5;
                    jM1constructorimpl = jM1constructorimpl2;
                } else {
                    int size6 = list5.size();
                    int i25 = i20;
                    int i26 = i23;
                    int i27 = 0;
                    int i28 = 0;
                    int i29 = 0;
                    int i30 = 0;
                    int i31 = i22;
                    int i32 = 0;
                    while (true) {
                        if (i30 >= size6) {
                            list2 = list5;
                            break;
                        }
                        int i33 = i25 - i26;
                        int i34 = size6;
                        int i35 = i30 + 1;
                        int iMax = Math.max(i28, i31);
                        Measurable measurable4 = (Measurable) CollectionsKt.getOrNull(i35, list5);
                        i31 = measurable4 != null ? iArr[i35] : 0;
                        if (measurable4 != null) {
                            i3 = i35;
                            i4 = iArr2[i35] + iMo75roundToPx0680j_4;
                        } else {
                            i3 = i35;
                            i4 = 0;
                        }
                        list2 = list5;
                        int i36 = i3 - i29;
                        int i37 = i27;
                        FlowLayoutBuildingBlocks$WrapInfo flowLayoutBuildingBlocks$WrapInfoM913getWrapInfoOpUlnko = arrayDecoders$Registers.m913getWrapInfoOpUlnko(i30 + 2 < list2.size(), i36, IntIntPair.m1constructorimpl(i33, Integer.MAX_VALUE), measurable4 == null ? null : new IntIntPair(IntIntPair.m1constructorimpl(i4, i31)), i37, i24, iMax, false, false);
                        if (flowLayoutBuildingBlocks$WrapInfoM913getWrapInfoOpUlnko.isLastItemInLine) {
                            int i38 = iMax + iMo75roundToPx0680j_42 + i24;
                            arrayDecoders$Registers.getWrapEllipsisInfo(flowLayoutBuildingBlocks$WrapInfoM913getWrapInfoOpUlnko, measurable4 != null, i37, i38, i33, i36);
                            int i39 = i4 - iMo75roundToPx0680j_4;
                            i27 = i37 + 1;
                            if (flowLayoutBuildingBlocks$WrapInfoM913getWrapInfoOpUlnko.isLastItemInContainer) {
                                i24 = i38;
                                i32 = i3;
                                break;
                            }
                            i26 = i39;
                            i25 = i20;
                            i24 = i38;
                            i5 = i3;
                            i28 = 0;
                        } else {
                            i26 = i4;
                            i25 = i33;
                            i27 = i37;
                            i28 = iMax;
                            i5 = i29;
                        }
                        i29 = i5;
                        size6 = i34;
                        i30 = i3;
                        i32 = i30;
                        list5 = list2;
                    }
                    jM1constructorimpl = IntIntPair.m1constructorimpl(i24 - iMo75roundToPx0680j_42, i32);
                }
            }
            i11 = (int) (jM1constructorimpl >> 32);
            int i40 = (int) (jM1constructorimpl & 4294967295L);
            i6 = i;
            if (i11 > i6 || i40 < iMin) {
                i15 = i20 + 1;
                if (i15 > i19) {
                    return i15;
                }
            } else {
                if (i11 >= i6) {
                    return i20;
                }
                i19 = i20 - 1;
            }
            size5 = i20;
            iArr3 = iArr2;
            flowLayoutOverflowState2 = flowLayoutOverflowState;
            iArr4 = iArr;
            list5 = list2;
            i7 = 1;
            i2 = 0;
        }
        return size5;
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    public final MeasureResult placeHelper(final Placeable[] placeableArr, MeasureScope measureScope, final int[] iArr, int i, final int i2, final int[] iArr2, final int i3, final int i4, final int i5) {
        final LayoutDirection layoutDirection = LayoutDirection.Ltr;
        return measureScope.layout(i, i2, EmptyMap.INSTANCE, new Function1() { // from class: androidx.compose.foundation.layout.FlowLineMeasurePolicy$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                OffsetKt offsetKt;
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                int[] iArr3 = iArr2;
                int i6 = iArr3 != null ? iArr3[i3] : 0;
                int i7 = i4;
                for (int i8 = i7; i8 < i5; i8++) {
                    Placeable placeable = placeableArr[i8];
                    placeable.getClass();
                    Object parentData = placeable.getParentData();
                    RowColumnParentData rowColumnParentData = parentData instanceof RowColumnParentData ? (RowColumnParentData) parentData : null;
                    if (rowColumnParentData == null || (offsetKt = rowColumnParentData.crossAxisAlignment) == null) {
                        offsetKt = this.crossAxisAlignment;
                    }
                    placementScope.place(placeable, iArr[i8 - i7], offsetKt.align$foundation_layout(i2, placeable.getMeasuredHeight(), layoutDirection) + i6, CropImageView.DEFAULT_ASPECT_RATIO);
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    public final void populateMainAxisPositions(int i, int[] iArr, int[] iArr2, MeasureScope measureScope) {
        this.horizontalArrangement.arrange(measureScope, i, iArr, measureScope.getLayoutDirection(), iArr2);
    }

    public final String toString() {
        return "FlowMeasurePolicy(isHorizontal=true, horizontalArrangement=" + this.horizontalArrangement + ", verticalArrangement=" + this.verticalArrangement + ", mainAxisSpacing=" + Dp.m797toStringimpl(this.mainAxisSpacing) + ", crossAxisAlignment=" + this.crossAxisAlignment + ", crossAxisArrangementSpacing=" + Dp.m797toStringimpl(this.crossAxisArrangementSpacing) + ", maxItemsInMainAxis=2147483647, maxLines=2147483647, overflow=" + this.overflow + ")";
    }
}
