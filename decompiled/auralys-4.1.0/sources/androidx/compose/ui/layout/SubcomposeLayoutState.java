package androidx.compose.ui.layout;

import androidx.collection.MutableScatterMap;
import androidx.compose.foundation.text.TextLinkScope$$ExternalSyntheticLambda10;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.layout.LayoutNodeSubcompositionsState;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.Constraints;
import androidx.navigation.NavGraphNavigator$$ExternalSyntheticLambda0;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class SubcomposeLayoutState {
    public LayoutNodeSubcompositionsState _state;
    public final SubcomposeLayoutState$$ExternalSyntheticLambda0 setCompositionContext;
    public final SubcomposeLayoutState$$ExternalSyntheticLambda0 setMeasurePolicy;
    public final SubcomposeLayoutState$$ExternalSyntheticLambda0 setRoot;
    public final SubcomposeSlotReusePolicy slotReusePolicy;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public interface PausedPrecomposition {
        PrecomposedSlotHandle apply();

        void cancel();

        boolean isComplete();

        boolean resume(TextLinkScope$$ExternalSyntheticLambda10 textLinkScope$$ExternalSyntheticLambda10);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.layout.SubcomposeLayoutState$$ExternalSyntheticLambda0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.compose.ui.layout.SubcomposeLayoutState$$ExternalSyntheticLambda0] */
    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.compose.ui.layout.SubcomposeLayoutState$$ExternalSyntheticLambda0] */
    public SubcomposeLayoutState(SubcomposeSlotReusePolicy subcomposeSlotReusePolicy) {
        this.slotReusePolicy = subcomposeSlotReusePolicy;
        final byte b = 0;
        this.setRoot = new Function2(this) { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$$ExternalSyntheticLambda0
            public final /* synthetic */ SubcomposeLayoutState f$0;

            {
                this.f$0 = this;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                byte b2 = b;
                Unit unit = Unit.INSTANCE;
                SubcomposeLayoutState subcomposeLayoutState = this.f$0;
                switch (b2) {
                    case 0:
                        SubcomposeSlotReusePolicy subcomposeSlotReusePolicy2 = subcomposeLayoutState.slotReusePolicy;
                        LayoutNode layoutNode = (LayoutNode) obj;
                        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = layoutNode.subcompositionsState;
                        if (layoutNodeSubcompositionsState == null) {
                            layoutNodeSubcompositionsState = new LayoutNodeSubcompositionsState(layoutNode, subcomposeSlotReusePolicy2);
                            layoutNode.subcompositionsState = layoutNodeSubcompositionsState;
                        }
                        subcomposeLayoutState._state = layoutNodeSubcompositionsState;
                        subcomposeLayoutState.getState().makeSureStateIsConsistent();
                        LayoutNodeSubcompositionsState state = subcomposeLayoutState.getState();
                        if (state.slotReusePolicy != subcomposeSlotReusePolicy2) {
                            state.slotReusePolicy = subcomposeSlotReusePolicy2;
                            state.markActiveNodesAsReused(false);
                            LayoutNode.requestRemeasure$ui$default(state.root, false, 7);
                            break;
                        }
                        break;
                    case 1:
                        subcomposeLayoutState.getState().compositionContext = (CompositionContext) obj2;
                        break;
                    default:
                        final Function2 function2 = (Function2) obj2;
                        final LayoutNodeSubcompositionsState state2 = subcomposeLayoutState.getState();
                        final String str = state2.NoIntrinsicsMessage;
                        ((LayoutNode) obj).setMeasurePolicy(new LayoutNode.NoIntrinsicsMeasurePolicy(str) { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1
                            @Override // androidx.compose.ui.layout.MeasurePolicy
                            /* renamed from: measure-3p2s80s */
                            public final MeasureResult mo13measure3p2s80s(MeasureScope measureScope, List list, long j) {
                                final LayoutNodeSubcompositionsState layoutNodeSubcompositionsState2 = state2;
                                LayoutNodeSubcompositionsState.Scope scope = layoutNodeSubcompositionsState2.scope;
                                scope.layoutDirection = measureScope.getLayoutDirection();
                                scope.density = measureScope.getDensity();
                                scope.fontScale = measureScope.getFontScale();
                                boolean zIsLookingAhead = measureScope.isLookingAhead();
                                Function2 function22 = function2;
                                if (zIsLookingAhead || layoutNodeSubcompositionsState2.root.lookaheadRoot == null) {
                                    layoutNodeSubcompositionsState2.currentIndex = 0;
                                    final MeasureResult measureResult = (MeasureResult) function22.invoke(scope, new Constraints(j));
                                    final int i = layoutNodeSubcompositionsState2.currentIndex;
                                    final byte b3 = 1;
                                    return new MeasureResult() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure-3p2s80s$$inlined$createMeasureResult$1
                                        @Override // androidx.compose.ui.layout.MeasureResult
                                        public final Map getAlignmentLines() {
                                            switch (b3) {
                                            }
                                            return measureResult.getAlignmentLines();
                                        }

                                        @Override // androidx.compose.ui.layout.MeasureResult
                                        public final int getHeight() {
                                            switch (b3) {
                                            }
                                            return measureResult.getHeight();
                                        }

                                        @Override // androidx.compose.ui.layout.MeasureResult
                                        public final Function2 getRulerProvider() {
                                            switch (b3) {
                                            }
                                            return measureResult.getRulerProvider();
                                        }

                                        @Override // androidx.compose.ui.layout.MeasureResult
                                        public final Function1 getRulers() {
                                            switch (b3) {
                                            }
                                            return measureResult.getRulers();
                                        }

                                        @Override // androidx.compose.ui.layout.MeasureResult
                                        public final int getWidth() {
                                            switch (b3) {
                                            }
                                            return measureResult.getWidth();
                                        }

                                        @Override // androidx.compose.ui.layout.MeasureResult
                                        public final Function1 isRulerProvided() {
                                            switch (b3) {
                                            }
                                            return measureResult.isRulerProvided();
                                        }

                                        /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
                                        /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
                                        @Override // androidx.compose.ui.layout.MeasureResult
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                        */
                                        public final void placeChildren() {
                                            int i2;
                                            byte b4 = b3;
                                            MeasureResult measureResult2 = measureResult;
                                            int i3 = i;
                                            LayoutNodeSubcompositionsState layoutNodeSubcompositionsState3 = layoutNodeSubcompositionsState2;
                                            switch (b4) {
                                                case 0:
                                                    layoutNodeSubcompositionsState3.currentApproachIndex = i3;
                                                    measureResult2.placeChildren();
                                                    MutableVector mutableVector = layoutNodeSubcompositionsState3.slotIdsOfCompositionsNeededInApproach;
                                                    MutableScatterMap mutableScatterMap = layoutNodeSubcompositionsState3.approachPrecomposeSlotHandleMap;
                                                    long[] jArr = mutableScatterMap.metadata;
                                                    int length = jArr.length - 2;
                                                    if (length >= 0) {
                                                        int i4 = 0;
                                                        while (true) {
                                                            long j2 = jArr[i4];
                                                            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                int i5 = 8;
                                                                int i6 = 8 - ((~(i4 - length)) >>> 31);
                                                                int i7 = 0;
                                                                while (i7 < i6) {
                                                                    if ((255 & j2) < 128) {
                                                                        int i8 = (i4 << 3) + i7;
                                                                        Object obj3 = mutableScatterMap.keys[i8];
                                                                        SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = (SubcomposeLayoutState.PrecomposedSlotHandle) mutableScatterMap.values[i8];
                                                                        int iIndexOf = mutableVector.indexOf(obj3);
                                                                        if (iIndexOf < 0 || iIndexOf >= layoutNodeSubcompositionsState3.currentApproachIndex) {
                                                                            if (iIndexOf >= 0) {
                                                                                Object obj4 = RulerKt.UnspecifiedSlotId;
                                                                                i2 = i5;
                                                                                Object[] objArr = mutableVector.content;
                                                                                Object obj5 = objArr[iIndexOf];
                                                                                objArr[iIndexOf] = obj4;
                                                                            } else {
                                                                                i2 = i5;
                                                                            }
                                                                            if (layoutNodeSubcompositionsState3.precomposeMap.contains(obj3)) {
                                                                                precomposedSlotHandle.dispose();
                                                                            }
                                                                            mutableScatterMap.removeValueAt(i8);
                                                                        } else {
                                                                            i2 = i5;
                                                                        }
                                                                    }
                                                                    j2 >>= i2;
                                                                    i7++;
                                                                    i5 = i2;
                                                                }
                                                                if (i6 == i5) {
                                                                    if (i4 != length) {
                                                                        i4++;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    layoutNodeSubcompositionsState3.disposeOrReuseStartingFromIndex(layoutNodeSubcompositionsState3.currentIndex);
                                                    break;
                                                default:
                                                    layoutNodeSubcompositionsState3.currentIndex = i3;
                                                    measureResult2.placeChildren();
                                                    if (layoutNodeSubcompositionsState3.root.lookaheadRoot == null) {
                                                        layoutNodeSubcompositionsState3.disposeOrReuseStartingFromIndex(layoutNodeSubcompositionsState3.currentIndex);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                }
                                layoutNodeSubcompositionsState2.currentApproachIndex = 0;
                                final MeasureResult measureResult2 = (MeasureResult) function22.invoke(layoutNodeSubcompositionsState2.approachMeasureScope, new Constraints(j));
                                final int i2 = layoutNodeSubcompositionsState2.currentApproachIndex;
                                final byte b4 = 0;
                                return new MeasureResult() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure-3p2s80s$$inlined$createMeasureResult$1
                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final Map getAlignmentLines() {
                                        switch (b4) {
                                        }
                                        return measureResult2.getAlignmentLines();
                                    }

                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final int getHeight() {
                                        switch (b4) {
                                        }
                                        return measureResult2.getHeight();
                                    }

                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final Function2 getRulerProvider() {
                                        switch (b4) {
                                        }
                                        return measureResult2.getRulerProvider();
                                    }

                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final Function1 getRulers() {
                                        switch (b4) {
                                        }
                                        return measureResult2.getRulers();
                                    }

                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final int getWidth() {
                                        switch (b4) {
                                        }
                                        return measureResult2.getWidth();
                                    }

                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final Function1 isRulerProvided() {
                                        switch (b4) {
                                        }
                                        return measureResult2.isRulerProvided();
                                    }

                                    /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
                                    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public final void placeChildren() {
                                        int i22;
                                        byte b42 = b4;
                                        MeasureResult measureResult22 = measureResult2;
                                        int i3 = i2;
                                        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState3 = layoutNodeSubcompositionsState2;
                                        switch (b42) {
                                            case 0:
                                                layoutNodeSubcompositionsState3.currentApproachIndex = i3;
                                                measureResult22.placeChildren();
                                                MutableVector mutableVector = layoutNodeSubcompositionsState3.slotIdsOfCompositionsNeededInApproach;
                                                MutableScatterMap mutableScatterMap = layoutNodeSubcompositionsState3.approachPrecomposeSlotHandleMap;
                                                long[] jArr = mutableScatterMap.metadata;
                                                int length = jArr.length - 2;
                                                if (length >= 0) {
                                                    int i4 = 0;
                                                    while (true) {
                                                        long j2 = jArr[i4];
                                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i5 = 8;
                                                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                                                            int i7 = 0;
                                                            while (i7 < i6) {
                                                                if ((255 & j2) < 128) {
                                                                    int i8 = (i4 << 3) + i7;
                                                                    Object obj3 = mutableScatterMap.keys[i8];
                                                                    SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = (SubcomposeLayoutState.PrecomposedSlotHandle) mutableScatterMap.values[i8];
                                                                    int iIndexOf = mutableVector.indexOf(obj3);
                                                                    if (iIndexOf < 0 || iIndexOf >= layoutNodeSubcompositionsState3.currentApproachIndex) {
                                                                        if (iIndexOf >= 0) {
                                                                            Object obj4 = RulerKt.UnspecifiedSlotId;
                                                                            i22 = i5;
                                                                            Object[] objArr = mutableVector.content;
                                                                            Object obj5 = objArr[iIndexOf];
                                                                            objArr[iIndexOf] = obj4;
                                                                        } else {
                                                                            i22 = i5;
                                                                        }
                                                                        if (layoutNodeSubcompositionsState3.precomposeMap.contains(obj3)) {
                                                                            precomposedSlotHandle.dispose();
                                                                        }
                                                                        mutableScatterMap.removeValueAt(i8);
                                                                    } else {
                                                                        i22 = i5;
                                                                    }
                                                                }
                                                                j2 >>= i22;
                                                                i7++;
                                                                i5 = i22;
                                                            }
                                                            if (i6 == i5) {
                                                                if (i4 != length) {
                                                                    i4++;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                layoutNodeSubcompositionsState3.disposeOrReuseStartingFromIndex(layoutNodeSubcompositionsState3.currentIndex);
                                                break;
                                            default:
                                                layoutNodeSubcompositionsState3.currentIndex = i3;
                                                measureResult22.placeChildren();
                                                if (layoutNodeSubcompositionsState3.root.lookaheadRoot == null) {
                                                    layoutNodeSubcompositionsState3.disposeOrReuseStartingFromIndex(layoutNodeSubcompositionsState3.currentIndex);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                            }
                        });
                        break;
                }
                return unit;
            }
        };
        final byte b2 = 1;
        this.setCompositionContext = new Function2(this) { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$$ExternalSyntheticLambda0
            public final /* synthetic */ SubcomposeLayoutState f$0;

            {
                this.f$0 = this;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                byte b22 = b2;
                Unit unit = Unit.INSTANCE;
                SubcomposeLayoutState subcomposeLayoutState = this.f$0;
                switch (b22) {
                    case 0:
                        SubcomposeSlotReusePolicy subcomposeSlotReusePolicy2 = subcomposeLayoutState.slotReusePolicy;
                        LayoutNode layoutNode = (LayoutNode) obj;
                        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = layoutNode.subcompositionsState;
                        if (layoutNodeSubcompositionsState == null) {
                            layoutNodeSubcompositionsState = new LayoutNodeSubcompositionsState(layoutNode, subcomposeSlotReusePolicy2);
                            layoutNode.subcompositionsState = layoutNodeSubcompositionsState;
                        }
                        subcomposeLayoutState._state = layoutNodeSubcompositionsState;
                        subcomposeLayoutState.getState().makeSureStateIsConsistent();
                        LayoutNodeSubcompositionsState state = subcomposeLayoutState.getState();
                        if (state.slotReusePolicy != subcomposeSlotReusePolicy2) {
                            state.slotReusePolicy = subcomposeSlotReusePolicy2;
                            state.markActiveNodesAsReused(false);
                            LayoutNode.requestRemeasure$ui$default(state.root, false, 7);
                            break;
                        }
                        break;
                    case 1:
                        subcomposeLayoutState.getState().compositionContext = (CompositionContext) obj2;
                        break;
                    default:
                        final Function2 function2 = (Function2) obj2;
                        final LayoutNodeSubcompositionsState state2 = subcomposeLayoutState.getState();
                        final String str = state2.NoIntrinsicsMessage;
                        ((LayoutNode) obj).setMeasurePolicy(new LayoutNode.NoIntrinsicsMeasurePolicy(str) { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1
                            @Override // androidx.compose.ui.layout.MeasurePolicy
                            /* renamed from: measure-3p2s80s */
                            public final MeasureResult mo13measure3p2s80s(MeasureScope measureScope, List list, long j) {
                                final LayoutNodeSubcompositionsState layoutNodeSubcompositionsState2 = state2;
                                LayoutNodeSubcompositionsState.Scope scope = layoutNodeSubcompositionsState2.scope;
                                scope.layoutDirection = measureScope.getLayoutDirection();
                                scope.density = measureScope.getDensity();
                                scope.fontScale = measureScope.getFontScale();
                                boolean zIsLookingAhead = measureScope.isLookingAhead();
                                Function2 function22 = function2;
                                if (zIsLookingAhead || layoutNodeSubcompositionsState2.root.lookaheadRoot == null) {
                                    layoutNodeSubcompositionsState2.currentIndex = 0;
                                    final MeasureResult measureResult = (MeasureResult) function22.invoke(scope, new Constraints(j));
                                    final int i = layoutNodeSubcompositionsState2.currentIndex;
                                    final byte b3 = 1;
                                    return new MeasureResult() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure-3p2s80s$$inlined$createMeasureResult$1
                                        @Override // androidx.compose.ui.layout.MeasureResult
                                        public final Map getAlignmentLines() {
                                            switch (b3) {
                                            }
                                            return measureResult.getAlignmentLines();
                                        }

                                        @Override // androidx.compose.ui.layout.MeasureResult
                                        public final int getHeight() {
                                            switch (b3) {
                                            }
                                            return measureResult.getHeight();
                                        }

                                        @Override // androidx.compose.ui.layout.MeasureResult
                                        public final Function2 getRulerProvider() {
                                            switch (b3) {
                                            }
                                            return measureResult.getRulerProvider();
                                        }

                                        @Override // androidx.compose.ui.layout.MeasureResult
                                        public final Function1 getRulers() {
                                            switch (b3) {
                                            }
                                            return measureResult.getRulers();
                                        }

                                        @Override // androidx.compose.ui.layout.MeasureResult
                                        public final int getWidth() {
                                            switch (b3) {
                                            }
                                            return measureResult.getWidth();
                                        }

                                        @Override // androidx.compose.ui.layout.MeasureResult
                                        public final Function1 isRulerProvided() {
                                            switch (b3) {
                                            }
                                            return measureResult.isRulerProvided();
                                        }

                                        /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
                                        /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
                                        @Override // androidx.compose.ui.layout.MeasureResult
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                        */
                                        public final void placeChildren() {
                                            int i22;
                                            byte b42 = b3;
                                            MeasureResult measureResult22 = measureResult;
                                            int i3 = i;
                                            LayoutNodeSubcompositionsState layoutNodeSubcompositionsState3 = layoutNodeSubcompositionsState2;
                                            switch (b42) {
                                                case 0:
                                                    layoutNodeSubcompositionsState3.currentApproachIndex = i3;
                                                    measureResult22.placeChildren();
                                                    MutableVector mutableVector = layoutNodeSubcompositionsState3.slotIdsOfCompositionsNeededInApproach;
                                                    MutableScatterMap mutableScatterMap = layoutNodeSubcompositionsState3.approachPrecomposeSlotHandleMap;
                                                    long[] jArr = mutableScatterMap.metadata;
                                                    int length = jArr.length - 2;
                                                    if (length >= 0) {
                                                        int i4 = 0;
                                                        while (true) {
                                                            long j2 = jArr[i4];
                                                            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                int i5 = 8;
                                                                int i6 = 8 - ((~(i4 - length)) >>> 31);
                                                                int i7 = 0;
                                                                while (i7 < i6) {
                                                                    if ((255 & j2) < 128) {
                                                                        int i8 = (i4 << 3) + i7;
                                                                        Object obj3 = mutableScatterMap.keys[i8];
                                                                        SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = (SubcomposeLayoutState.PrecomposedSlotHandle) mutableScatterMap.values[i8];
                                                                        int iIndexOf = mutableVector.indexOf(obj3);
                                                                        if (iIndexOf < 0 || iIndexOf >= layoutNodeSubcompositionsState3.currentApproachIndex) {
                                                                            if (iIndexOf >= 0) {
                                                                                Object obj4 = RulerKt.UnspecifiedSlotId;
                                                                                i22 = i5;
                                                                                Object[] objArr = mutableVector.content;
                                                                                Object obj5 = objArr[iIndexOf];
                                                                                objArr[iIndexOf] = obj4;
                                                                            } else {
                                                                                i22 = i5;
                                                                            }
                                                                            if (layoutNodeSubcompositionsState3.precomposeMap.contains(obj3)) {
                                                                                precomposedSlotHandle.dispose();
                                                                            }
                                                                            mutableScatterMap.removeValueAt(i8);
                                                                        } else {
                                                                            i22 = i5;
                                                                        }
                                                                    }
                                                                    j2 >>= i22;
                                                                    i7++;
                                                                    i5 = i22;
                                                                }
                                                                if (i6 == i5) {
                                                                    if (i4 != length) {
                                                                        i4++;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    layoutNodeSubcompositionsState3.disposeOrReuseStartingFromIndex(layoutNodeSubcompositionsState3.currentIndex);
                                                    break;
                                                default:
                                                    layoutNodeSubcompositionsState3.currentIndex = i3;
                                                    measureResult22.placeChildren();
                                                    if (layoutNodeSubcompositionsState3.root.lookaheadRoot == null) {
                                                        layoutNodeSubcompositionsState3.disposeOrReuseStartingFromIndex(layoutNodeSubcompositionsState3.currentIndex);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                }
                                layoutNodeSubcompositionsState2.currentApproachIndex = 0;
                                final MeasureResult measureResult2 = (MeasureResult) function22.invoke(layoutNodeSubcompositionsState2.approachMeasureScope, new Constraints(j));
                                final int i2 = layoutNodeSubcompositionsState2.currentApproachIndex;
                                final byte b4 = 0;
                                return new MeasureResult() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure-3p2s80s$$inlined$createMeasureResult$1
                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final Map getAlignmentLines() {
                                        switch (b4) {
                                        }
                                        return measureResult2.getAlignmentLines();
                                    }

                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final int getHeight() {
                                        switch (b4) {
                                        }
                                        return measureResult2.getHeight();
                                    }

                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final Function2 getRulerProvider() {
                                        switch (b4) {
                                        }
                                        return measureResult2.getRulerProvider();
                                    }

                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final Function1 getRulers() {
                                        switch (b4) {
                                        }
                                        return measureResult2.getRulers();
                                    }

                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final int getWidth() {
                                        switch (b4) {
                                        }
                                        return measureResult2.getWidth();
                                    }

                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final Function1 isRulerProvided() {
                                        switch (b4) {
                                        }
                                        return measureResult2.isRulerProvided();
                                    }

                                    /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
                                    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public final void placeChildren() {
                                        int i22;
                                        byte b42 = b4;
                                        MeasureResult measureResult22 = measureResult2;
                                        int i3 = i2;
                                        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState3 = layoutNodeSubcompositionsState2;
                                        switch (b42) {
                                            case 0:
                                                layoutNodeSubcompositionsState3.currentApproachIndex = i3;
                                                measureResult22.placeChildren();
                                                MutableVector mutableVector = layoutNodeSubcompositionsState3.slotIdsOfCompositionsNeededInApproach;
                                                MutableScatterMap mutableScatterMap = layoutNodeSubcompositionsState3.approachPrecomposeSlotHandleMap;
                                                long[] jArr = mutableScatterMap.metadata;
                                                int length = jArr.length - 2;
                                                if (length >= 0) {
                                                    int i4 = 0;
                                                    while (true) {
                                                        long j2 = jArr[i4];
                                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i5 = 8;
                                                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                                                            int i7 = 0;
                                                            while (i7 < i6) {
                                                                if ((255 & j2) < 128) {
                                                                    int i8 = (i4 << 3) + i7;
                                                                    Object obj3 = mutableScatterMap.keys[i8];
                                                                    SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = (SubcomposeLayoutState.PrecomposedSlotHandle) mutableScatterMap.values[i8];
                                                                    int iIndexOf = mutableVector.indexOf(obj3);
                                                                    if (iIndexOf < 0 || iIndexOf >= layoutNodeSubcompositionsState3.currentApproachIndex) {
                                                                        if (iIndexOf >= 0) {
                                                                            Object obj4 = RulerKt.UnspecifiedSlotId;
                                                                            i22 = i5;
                                                                            Object[] objArr = mutableVector.content;
                                                                            Object obj5 = objArr[iIndexOf];
                                                                            objArr[iIndexOf] = obj4;
                                                                        } else {
                                                                            i22 = i5;
                                                                        }
                                                                        if (layoutNodeSubcompositionsState3.precomposeMap.contains(obj3)) {
                                                                            precomposedSlotHandle.dispose();
                                                                        }
                                                                        mutableScatterMap.removeValueAt(i8);
                                                                    } else {
                                                                        i22 = i5;
                                                                    }
                                                                }
                                                                j2 >>= i22;
                                                                i7++;
                                                                i5 = i22;
                                                            }
                                                            if (i6 == i5) {
                                                                if (i4 != length) {
                                                                    i4++;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                layoutNodeSubcompositionsState3.disposeOrReuseStartingFromIndex(layoutNodeSubcompositionsState3.currentIndex);
                                                break;
                                            default:
                                                layoutNodeSubcompositionsState3.currentIndex = i3;
                                                measureResult22.placeChildren();
                                                if (layoutNodeSubcompositionsState3.root.lookaheadRoot == null) {
                                                    layoutNodeSubcompositionsState3.disposeOrReuseStartingFromIndex(layoutNodeSubcompositionsState3.currentIndex);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                            }
                        });
                        break;
                }
                return unit;
            }
        };
        final byte b3 = 2;
        this.setMeasurePolicy = new Function2(this) { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$$ExternalSyntheticLambda0
            public final /* synthetic */ SubcomposeLayoutState f$0;

            {
                this.f$0 = this;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                byte b22 = b3;
                Unit unit = Unit.INSTANCE;
                SubcomposeLayoutState subcomposeLayoutState = this.f$0;
                switch (b22) {
                    case 0:
                        SubcomposeSlotReusePolicy subcomposeSlotReusePolicy2 = subcomposeLayoutState.slotReusePolicy;
                        LayoutNode layoutNode = (LayoutNode) obj;
                        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = layoutNode.subcompositionsState;
                        if (layoutNodeSubcompositionsState == null) {
                            layoutNodeSubcompositionsState = new LayoutNodeSubcompositionsState(layoutNode, subcomposeSlotReusePolicy2);
                            layoutNode.subcompositionsState = layoutNodeSubcompositionsState;
                        }
                        subcomposeLayoutState._state = layoutNodeSubcompositionsState;
                        subcomposeLayoutState.getState().makeSureStateIsConsistent();
                        LayoutNodeSubcompositionsState state = subcomposeLayoutState.getState();
                        if (state.slotReusePolicy != subcomposeSlotReusePolicy2) {
                            state.slotReusePolicy = subcomposeSlotReusePolicy2;
                            state.markActiveNodesAsReused(false);
                            LayoutNode.requestRemeasure$ui$default(state.root, false, 7);
                            break;
                        }
                        break;
                    case 1:
                        subcomposeLayoutState.getState().compositionContext = (CompositionContext) obj2;
                        break;
                    default:
                        final Function2 function2 = (Function2) obj2;
                        final LayoutNodeSubcompositionsState state2 = subcomposeLayoutState.getState();
                        final String str = state2.NoIntrinsicsMessage;
                        ((LayoutNode) obj).setMeasurePolicy(new LayoutNode.NoIntrinsicsMeasurePolicy(str) { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1
                            @Override // androidx.compose.ui.layout.MeasurePolicy
                            /* renamed from: measure-3p2s80s */
                            public final MeasureResult mo13measure3p2s80s(MeasureScope measureScope, List list, long j) {
                                final LayoutNodeSubcompositionsState layoutNodeSubcompositionsState2 = state2;
                                LayoutNodeSubcompositionsState.Scope scope = layoutNodeSubcompositionsState2.scope;
                                scope.layoutDirection = measureScope.getLayoutDirection();
                                scope.density = measureScope.getDensity();
                                scope.fontScale = measureScope.getFontScale();
                                boolean zIsLookingAhead = measureScope.isLookingAhead();
                                Function2 function22 = function2;
                                if (zIsLookingAhead || layoutNodeSubcompositionsState2.root.lookaheadRoot == null) {
                                    layoutNodeSubcompositionsState2.currentIndex = 0;
                                    final MeasureResult measureResult = (MeasureResult) function22.invoke(scope, new Constraints(j));
                                    final int i = layoutNodeSubcompositionsState2.currentIndex;
                                    final byte b32 = 1;
                                    return new MeasureResult() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure-3p2s80s$$inlined$createMeasureResult$1
                                        @Override // androidx.compose.ui.layout.MeasureResult
                                        public final Map getAlignmentLines() {
                                            switch (b32) {
                                            }
                                            return measureResult.getAlignmentLines();
                                        }

                                        @Override // androidx.compose.ui.layout.MeasureResult
                                        public final int getHeight() {
                                            switch (b32) {
                                            }
                                            return measureResult.getHeight();
                                        }

                                        @Override // androidx.compose.ui.layout.MeasureResult
                                        public final Function2 getRulerProvider() {
                                            switch (b32) {
                                            }
                                            return measureResult.getRulerProvider();
                                        }

                                        @Override // androidx.compose.ui.layout.MeasureResult
                                        public final Function1 getRulers() {
                                            switch (b32) {
                                            }
                                            return measureResult.getRulers();
                                        }

                                        @Override // androidx.compose.ui.layout.MeasureResult
                                        public final int getWidth() {
                                            switch (b32) {
                                            }
                                            return measureResult.getWidth();
                                        }

                                        @Override // androidx.compose.ui.layout.MeasureResult
                                        public final Function1 isRulerProvided() {
                                            switch (b32) {
                                            }
                                            return measureResult.isRulerProvided();
                                        }

                                        /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
                                        /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
                                        @Override // androidx.compose.ui.layout.MeasureResult
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                        */
                                        public final void placeChildren() {
                                            int i22;
                                            byte b42 = b32;
                                            MeasureResult measureResult22 = measureResult;
                                            int i3 = i;
                                            LayoutNodeSubcompositionsState layoutNodeSubcompositionsState3 = layoutNodeSubcompositionsState2;
                                            switch (b42) {
                                                case 0:
                                                    layoutNodeSubcompositionsState3.currentApproachIndex = i3;
                                                    measureResult22.placeChildren();
                                                    MutableVector mutableVector = layoutNodeSubcompositionsState3.slotIdsOfCompositionsNeededInApproach;
                                                    MutableScatterMap mutableScatterMap = layoutNodeSubcompositionsState3.approachPrecomposeSlotHandleMap;
                                                    long[] jArr = mutableScatterMap.metadata;
                                                    int length = jArr.length - 2;
                                                    if (length >= 0) {
                                                        int i4 = 0;
                                                        while (true) {
                                                            long j2 = jArr[i4];
                                                            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                int i5 = 8;
                                                                int i6 = 8 - ((~(i4 - length)) >>> 31);
                                                                int i7 = 0;
                                                                while (i7 < i6) {
                                                                    if ((255 & j2) < 128) {
                                                                        int i8 = (i4 << 3) + i7;
                                                                        Object obj3 = mutableScatterMap.keys[i8];
                                                                        SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = (SubcomposeLayoutState.PrecomposedSlotHandle) mutableScatterMap.values[i8];
                                                                        int iIndexOf = mutableVector.indexOf(obj3);
                                                                        if (iIndexOf < 0 || iIndexOf >= layoutNodeSubcompositionsState3.currentApproachIndex) {
                                                                            if (iIndexOf >= 0) {
                                                                                Object obj4 = RulerKt.UnspecifiedSlotId;
                                                                                i22 = i5;
                                                                                Object[] objArr = mutableVector.content;
                                                                                Object obj5 = objArr[iIndexOf];
                                                                                objArr[iIndexOf] = obj4;
                                                                            } else {
                                                                                i22 = i5;
                                                                            }
                                                                            if (layoutNodeSubcompositionsState3.precomposeMap.contains(obj3)) {
                                                                                precomposedSlotHandle.dispose();
                                                                            }
                                                                            mutableScatterMap.removeValueAt(i8);
                                                                        } else {
                                                                            i22 = i5;
                                                                        }
                                                                    }
                                                                    j2 >>= i22;
                                                                    i7++;
                                                                    i5 = i22;
                                                                }
                                                                if (i6 == i5) {
                                                                    if (i4 != length) {
                                                                        i4++;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    layoutNodeSubcompositionsState3.disposeOrReuseStartingFromIndex(layoutNodeSubcompositionsState3.currentIndex);
                                                    break;
                                                default:
                                                    layoutNodeSubcompositionsState3.currentIndex = i3;
                                                    measureResult22.placeChildren();
                                                    if (layoutNodeSubcompositionsState3.root.lookaheadRoot == null) {
                                                        layoutNodeSubcompositionsState3.disposeOrReuseStartingFromIndex(layoutNodeSubcompositionsState3.currentIndex);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                }
                                layoutNodeSubcompositionsState2.currentApproachIndex = 0;
                                final MeasureResult measureResult2 = (MeasureResult) function22.invoke(layoutNodeSubcompositionsState2.approachMeasureScope, new Constraints(j));
                                final int i2 = layoutNodeSubcompositionsState2.currentApproachIndex;
                                final byte b4 = 0;
                                return new MeasureResult() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure-3p2s80s$$inlined$createMeasureResult$1
                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final Map getAlignmentLines() {
                                        switch (b4) {
                                        }
                                        return measureResult2.getAlignmentLines();
                                    }

                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final int getHeight() {
                                        switch (b4) {
                                        }
                                        return measureResult2.getHeight();
                                    }

                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final Function2 getRulerProvider() {
                                        switch (b4) {
                                        }
                                        return measureResult2.getRulerProvider();
                                    }

                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final Function1 getRulers() {
                                        switch (b4) {
                                        }
                                        return measureResult2.getRulers();
                                    }

                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final int getWidth() {
                                        switch (b4) {
                                        }
                                        return measureResult2.getWidth();
                                    }

                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final Function1 isRulerProvided() {
                                        switch (b4) {
                                        }
                                        return measureResult2.isRulerProvided();
                                    }

                                    /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
                                    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public final void placeChildren() {
                                        int i22;
                                        byte b42 = b4;
                                        MeasureResult measureResult22 = measureResult2;
                                        int i3 = i2;
                                        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState3 = layoutNodeSubcompositionsState2;
                                        switch (b42) {
                                            case 0:
                                                layoutNodeSubcompositionsState3.currentApproachIndex = i3;
                                                measureResult22.placeChildren();
                                                MutableVector mutableVector = layoutNodeSubcompositionsState3.slotIdsOfCompositionsNeededInApproach;
                                                MutableScatterMap mutableScatterMap = layoutNodeSubcompositionsState3.approachPrecomposeSlotHandleMap;
                                                long[] jArr = mutableScatterMap.metadata;
                                                int length = jArr.length - 2;
                                                if (length >= 0) {
                                                    int i4 = 0;
                                                    while (true) {
                                                        long j2 = jArr[i4];
                                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i5 = 8;
                                                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                                                            int i7 = 0;
                                                            while (i7 < i6) {
                                                                if ((255 & j2) < 128) {
                                                                    int i8 = (i4 << 3) + i7;
                                                                    Object obj3 = mutableScatterMap.keys[i8];
                                                                    SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = (SubcomposeLayoutState.PrecomposedSlotHandle) mutableScatterMap.values[i8];
                                                                    int iIndexOf = mutableVector.indexOf(obj3);
                                                                    if (iIndexOf < 0 || iIndexOf >= layoutNodeSubcompositionsState3.currentApproachIndex) {
                                                                        if (iIndexOf >= 0) {
                                                                            Object obj4 = RulerKt.UnspecifiedSlotId;
                                                                            i22 = i5;
                                                                            Object[] objArr = mutableVector.content;
                                                                            Object obj5 = objArr[iIndexOf];
                                                                            objArr[iIndexOf] = obj4;
                                                                        } else {
                                                                            i22 = i5;
                                                                        }
                                                                        if (layoutNodeSubcompositionsState3.precomposeMap.contains(obj3)) {
                                                                            precomposedSlotHandle.dispose();
                                                                        }
                                                                        mutableScatterMap.removeValueAt(i8);
                                                                    } else {
                                                                        i22 = i5;
                                                                    }
                                                                }
                                                                j2 >>= i22;
                                                                i7++;
                                                                i5 = i22;
                                                            }
                                                            if (i6 == i5) {
                                                                if (i4 != length) {
                                                                    i4++;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                layoutNodeSubcompositionsState3.disposeOrReuseStartingFromIndex(layoutNodeSubcompositionsState3.currentIndex);
                                                break;
                                            default:
                                                layoutNodeSubcompositionsState3.currentIndex = i3;
                                                measureResult22.placeChildren();
                                                if (layoutNodeSubcompositionsState3.root.lookaheadRoot == null) {
                                                    layoutNodeSubcompositionsState3.disposeOrReuseStartingFromIndex(layoutNodeSubcompositionsState3.currentIndex);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                            }
                        });
                        break;
                }
                return unit;
            }
        };
    }

    public final LayoutNodeSubcompositionsState getState() {
        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this._state;
        if (layoutNodeSubcompositionsState != null) {
            return layoutNodeSubcompositionsState;
        }
        _UtilJvmKt$$ExternalSyntheticLambda0.m$1("SubcomposeLayoutState is not attached to SubcomposeLayout");
        return null;
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public interface PrecomposedSlotHandle {
        void dispose();

        default int getPlaceablesCount() {
            return 0;
        }

        /* renamed from: getSize-YEO4UFw */
        default long mo613getSizeYEO4UFw(int i) {
            return 0L;
        }

        default void traverseDescendants(NavGraphNavigator$$ExternalSyntheticLambda0 navGraphNavigator$$ExternalSyntheticLambda0) {
        }

        /* renamed from: premeasure-0kLqBqw */
        default void mo614premeasure0kLqBqw(int i, long j) {
        }
    }
}
