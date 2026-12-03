package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import androidx.collection.ArraySetKt;
import androidx.collection.LongSparseArray;
import androidx.collection.MutableObjectList;
import androidx.collection.internal.ContainerHelpersKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.HitTestResultKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.PointerInputModifierNode;
import androidx.media3.common.util.LongArray;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class Node extends NodeParent {
    public NodeCoordinator coordinates;
    public boolean hasExited;
    public boolean isIn;
    public final Modifier.Node modifierNode;
    public PointerEvent pointerEvent;
    public final LongArray pointerIds;
    public final LongSparseArray relevantChanges;
    public boolean wasIn;

    public Node(Modifier.Node node) {
        this.modifierNode = node;
        LongArray longArray = new LongArray();
        longArray.values = new long[2];
        this.pointerIds = longArray;
        this.relevantChanges = new LongSparseArray(2);
        this.isIn = true;
        this.hasExited = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0336  */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v50, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    @Override // androidx.compose.ui.input.pointer.NodeParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean buildCache(LongSparseArray longSparseArray, LayoutCoordinates layoutCoordinates, InternalPointerEvent internalPointerEvent, boolean z) {
        LongArray longArray;
        LongSparseArray longSparseArray2;
        Object obj;
        boolean z2;
        boolean z3;
        PointerEvent pointerEvent;
        int i;
        boolean z4;
        int i2;
        boolean z5;
        int i3;
        int i4;
        PointerInputChange pointerInputChange;
        LayoutCoordinates layoutCoordinates2 = layoutCoordinates;
        boolean zBuildCache = super.buildCache(longSparseArray, layoutCoordinates, internalPointerEvent, z);
        DelegatingNode delegatingNodePop = this.modifierNode;
        boolean z6 = true;
        if (delegatingNodePop.isAttached) {
            ?? mutableVector = 0;
            while (delegatingNodePop != 0) {
                if (delegatingNodePop instanceof PointerInputModifierNode) {
                    this.coordinates = HitTestResultKt.m646requireCoordinator64DMado((PointerInputModifierNode) delegatingNodePop, 16);
                } else if ((delegatingNodePop.kindSet & 16) != 0 && (delegatingNodePop instanceof DelegatingNode)) {
                    Modifier.Node node = delegatingNodePop.delegate;
                    int i5 = 0;
                    delegatingNodePop = delegatingNodePop;
                    mutableVector = mutableVector;
                    while (node != null) {
                        if ((node.kindSet & 16) != 0) {
                            i5++;
                            mutableVector = mutableVector;
                            if (i5 == 1) {
                                delegatingNodePop = node;
                            } else {
                                if (mutableVector == 0) {
                                    mutableVector = new MutableVector(new Modifier.Node[16]);
                                }
                                if (delegatingNodePop != 0) {
                                    mutableVector.add(delegatingNodePop);
                                    delegatingNodePop = 0;
                                }
                                mutableVector.add(node);
                            }
                        }
                        node = node.child;
                        delegatingNodePop = delegatingNodePop;
                        mutableVector = mutableVector;
                    }
                    if (i5 == 1) {
                    }
                }
                delegatingNodePop = HitTestResultKt.pop(mutableVector);
            }
            if (this.coordinates != null) {
                int size = longSparseArray.size();
                int i6 = 0;
                while (true) {
                    longArray = this.pointerIds;
                    longSparseArray2 = this.relevantChanges;
                    if (i6 >= size) {
                        break;
                    }
                    long jKeyAt = longSparseArray.keyAt(i6);
                    PointerInputChange pointerInputChange2 = (PointerInputChange) longSparseArray.valueAt(i6);
                    if (longArray.contains(jKeyAt)) {
                        boolean z7 = z6;
                        long j = pointerInputChange2.previousPosition;
                        long j2 = pointerInputChange2.position;
                        if ((((j & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0 && (((j2 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                            z5 = z7;
                            z4 = zBuildCache;
                            ArrayList arrayList = new ArrayList(pointerInputChange2.getHistorical().size());
                            List historical = pointerInputChange2.getHistorical();
                            i2 = size;
                            int size2 = historical.size();
                            i3 = i6;
                            int i7 = 0;
                            while (i7 < size2) {
                                List list = historical;
                                HistoricalChange historicalChange = (HistoricalChange) historical.get(i7);
                                LongSparseArray longSparseArray3 = longSparseArray2;
                                long j3 = jKeyAt;
                                long j4 = historicalChange.position;
                                if ((((j4 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                                    pointerInputChange = pointerInputChange2;
                                    long j5 = historicalChange.uptimeMillis;
                                    i4 = size2;
                                    NodeCoordinator nodeCoordinator = this.coordinates;
                                    nodeCoordinator.getClass();
                                    arrayList.add(new HistoricalChange(j5, nodeCoordinator.mo605localPositionOfS_NoaFU(layoutCoordinates2, j4), historicalChange.scaleFactor, historicalChange.panOffset, historicalChange.originalEventPosition));
                                } else {
                                    i4 = size2;
                                    pointerInputChange = pointerInputChange2;
                                }
                                i7++;
                                size2 = i4;
                                historical = list;
                                longSparseArray2 = longSparseArray3;
                                jKeyAt = j3;
                                pointerInputChange2 = pointerInputChange;
                            }
                            LongSparseArray longSparseArray4 = longSparseArray2;
                            long j6 = jKeyAt;
                            NodeCoordinator nodeCoordinator2 = this.coordinates;
                            nodeCoordinator2.getClass();
                            long jMo605localPositionOfS_NoaFU = nodeCoordinator2.mo605localPositionOfS_NoaFU(layoutCoordinates2, j);
                            NodeCoordinator nodeCoordinator3 = this.coordinates;
                            nodeCoordinator3.getClass();
                            PointerInputChange pointerInputChange3 = new PointerInputChange(pointerInputChange2.id, pointerInputChange2.uptimeMillis, nodeCoordinator3.mo605localPositionOfS_NoaFU(layoutCoordinates2, j2), pointerInputChange2.pressed, pointerInputChange2.pressure, pointerInputChange2.previousUptimeMillis, jMo605localPositionOfS_NoaFU, pointerInputChange2.previousPressed, pointerInputChange2.type, arrayList, pointerInputChange2.scrollDelta, pointerInputChange2.scaleFactor, pointerInputChange2.panOffset, pointerInputChange2.originalEventPosition);
                            PointerInputChange pointerInputChange4 = pointerInputChange2.consumedDelegate;
                            if (pointerInputChange4 == null) {
                                pointerInputChange4 = pointerInputChange2;
                            }
                            pointerInputChange3.consumedDelegate = pointerInputChange4;
                            PointerInputChange pointerInputChange5 = pointerInputChange2.consumedDelegate;
                            if (pointerInputChange5 != null) {
                                pointerInputChange2 = pointerInputChange5;
                            }
                            pointerInputChange3.consumedDelegate = pointerInputChange2;
                            longSparseArray4.put(j6, pointerInputChange3);
                        } else {
                            z4 = zBuildCache;
                            i2 = size;
                            i3 = i6;
                            z5 = z7;
                        }
                    } else {
                        z4 = zBuildCache;
                        i2 = size;
                        z5 = z6;
                        i3 = i6;
                    }
                    i6 = i3 + 1;
                    layoutCoordinates2 = layoutCoordinates;
                    z6 = z5;
                    size = i2;
                    zBuildCache = z4;
                }
                boolean z8 = zBuildCache;
                boolean z9 = z6;
                if (longSparseArray2.size() == 0) {
                    longArray.size = 0;
                    this.children.clear();
                    return z9;
                }
                int i8 = longArray.size;
                while (true) {
                    i8--;
                    if (-1 >= i8) {
                        break;
                    }
                    long j7 = longArray.values[i8];
                    if (longSparseArray.garbage) {
                        int i9 = longSparseArray.size;
                        long[] jArr = longSparseArray.keys;
                        Object[] objArr = longSparseArray.values;
                        int i10 = 0;
                        for (int i11 = 0; i11 < i9; i11++) {
                            Object obj2 = objArr[i11];
                            if (obj2 != ArraySetKt.DELETED) {
                                if (i11 != i10) {
                                    jArr[i10] = jArr[i11];
                                    objArr[i10] = obj2;
                                    objArr[i11] = null;
                                }
                                i10++;
                            }
                        }
                        longSparseArray.garbage = false;
                        longSparseArray.size = i10;
                    }
                    if (ContainerHelpersKt.binarySearch(longSparseArray.keys, longSparseArray.size, j7) < 0 && i8 < (i = longArray.size)) {
                        int i12 = i - 1;
                        int i13 = i8;
                        while (i13 < i12) {
                            long[] jArr2 = longArray.values;
                            int i14 = i13 + 1;
                            jArr2[i13] = jArr2[i14];
                            i13 = i14;
                        }
                        longArray.size--;
                    }
                }
                ArrayList arrayList2 = new ArrayList(longSparseArray2.size());
                int size3 = longSparseArray2.size();
                for (int i15 = 0; i15 < size3; i15++) {
                    arrayList2.add(longSparseArray2.valueAt(i15));
                }
                PointerEvent pointerEvent2 = new PointerEvent(arrayList2, internalPointerEvent);
                int size4 = arrayList2.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size4) {
                        obj = null;
                        break;
                    }
                    obj = arrayList2.get(i16);
                    if (internalPointerEvent.m586activeHoverEvent0FcD4WY(((PointerInputChange) obj).id)) {
                        break;
                    }
                    i16++;
                }
                PointerInputChange pointerInputChange6 = (PointerInputChange) obj;
                if (pointerInputChange6 != null) {
                    boolean z10 = pointerInputChange6.pressed;
                    if (z) {
                        z2 = false;
                        if (!this.isIn && (z10 || pointerInputChange6.previousPressed || internalPointerEvent.getActiveGesture() == PointerClassification.Pan)) {
                            NodeCoordinator nodeCoordinator4 = this.coordinates;
                            nodeCoordinator4.getClass();
                            long j8 = nodeCoordinator4.measuredSize;
                            long j9 = pointerInputChange6.position;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (j9 >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j9 & 4294967295L));
                            this.isIn = !((fIntBitsToFloat > ((float) ((int) (j8 >> 32))) ? z9 : false) | (fIntBitsToFloat < CropImageView.DEFAULT_ASPECT_RATIO ? z9 : false) | (fIntBitsToFloat2 < CropImageView.DEFAULT_ASPECT_RATIO ? z9 : false) | (fIntBitsToFloat2 > ((float) ((int) (j8 & 4294967295L))) ? z9 : false));
                        }
                    } else {
                        z2 = false;
                        this.isIn = false;
                    }
                    int i17 = pointerEvent2.type;
                    boolean z11 = (i17 == 10 || i17 == 11 || i17 == 12) ? z9 : z2;
                    boolean z12 = this.isIn;
                    boolean z13 = this.wasIn;
                    if (z12 != z13 && (i17 == 3 || i17 == 4 || i17 == 5 || z11)) {
                        pointerEvent2.type = z12 ? 4 : 5;
                    } else if (i17 == 4 && z13 && !this.hasExited) {
                        pointerEvent2.type = 3;
                    } else if (i17 == 5 && z12 && z10) {
                        pointerEvent2.type = 3;
                    }
                } else {
                    z2 = false;
                }
                if (z8 || pointerEvent2.type != 3 || (pointerEvent = this.pointerEvent) == null) {
                    z3 = z9;
                    break;
                }
                ?? r1 = pointerEvent.changes;
                int size5 = r1.size();
                ?? r4 = pointerEvent2.changes;
                if (size5 == r4.size()) {
                    int size6 = r4.size();
                    for (?? r5 = z2; r5 < size6; r5++) {
                        if (!Offset.m434equalsimpl0(((PointerInputChange) r1.get(r5)).position, ((PointerInputChange) r4.get(r5)).position)) {
                            z3 = z9;
                            break;
                        }
                    }
                    z3 = z2;
                }
                this.pointerEvent = pointerEvent2;
                return z3;
            }
        }
        return true;
    }

    @Override // androidx.compose.ui.input.pointer.NodeParent
    public final void cleanUpHits(InternalPointerEvent internalPointerEvent) {
        MotionEvent motionEvent;
        super.cleanUpHits(internalPointerEvent);
        PointerEvent pointerEvent = this.pointerEvent;
        if (pointerEvent == null) {
            return;
        }
        this.wasIn = this.isIn;
        List list = pointerEvent.changes;
        int size = list.size();
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= size) {
                break;
            }
            PointerInputChange pointerInputChange = (PointerInputChange) list.get(i);
            boolean z2 = pointerInputChange.pressed;
            long j = pointerInputChange.id;
            boolean z3 = ((z2 || internalPointerEvent.m586activeHoverEvent0FcD4WY(j)) && (z2 || this.isIn)) ? false : true;
            boolean z4 = internalPointerEvent.getActiveGesture() == PointerClassification.Pan;
            PointerClassification activeGesture = internalPointerEvent.getActiveGesture();
            PointerClassification pointerClassification = PointerClassification.None;
            if (activeGesture == pointerClassification || ((motionEvent = (MotionEvent) internalPointerEvent.pointerInputEvent.mMetadataRepo) != null && internalPointerEvent.getActiveGesture() != pointerClassification && motionEvent.getActionMasked() == 1)) {
                z = false;
            }
            if (z3 && (z4 || !z)) {
                this.pointerIds.remove(j);
            }
            i++;
        }
        this.isIn = false;
        this.hasExited = pointerEvent.type == 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r8v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void dispatchCancel() {
        MutableVector mutableVector = this.children;
        Object[] objArr = mutableVector.content;
        int i = mutableVector.size;
        for (int i2 = 0; i2 < i; i2++) {
            ((Node) objArr[i2]).dispatchCancel();
        }
        DelegatingNode delegatingNodePop = this.modifierNode;
        ?? mutableVector2 = 0;
        while (delegatingNodePop != 0) {
            if (delegatingNodePop instanceof PointerInputModifierNode) {
                ((PointerInputModifierNode) delegatingNodePop).onCancelPointerInput();
            } else if ((delegatingNodePop.kindSet & 16) != 0 && (delegatingNodePop instanceof DelegatingNode)) {
                Modifier.Node node = delegatingNodePop.delegate;
                int i3 = 0;
                mutableVector2 = mutableVector2;
                delegatingNodePop = delegatingNodePop;
                while (node != null) {
                    if ((node.kindSet & 16) != 0) {
                        i3++;
                        mutableVector2 = mutableVector2;
                        if (i3 == 1) {
                            delegatingNodePop = node;
                        } else {
                            if (mutableVector2 == 0) {
                                mutableVector2 = new MutableVector(new Modifier.Node[16]);
                            }
                            if (delegatingNodePop != 0) {
                                mutableVector2.add(delegatingNodePop);
                                delegatingNodePop = 0;
                            }
                            mutableVector2.add(node);
                        }
                    }
                    node = node.child;
                    mutableVector2 = mutableVector2;
                    delegatingNodePop = delegatingNodePop;
                }
                if (i3 == 1) {
                }
            }
            delegatingNodePop = HitTestResultKt.pop(mutableVector2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean dispatchFinalEventPass(InternalPointerEvent internalPointerEvent) {
        LayoutNode layoutNode;
        LongSparseArray longSparseArray = this.relevantChanges;
        boolean z = false;
        z = false;
        z = false;
        if (longSparseArray.size() != 0) {
            Modifier.Node node = this.modifierNode;
            if (node.isAttached) {
                NodeCoordinator nodeCoordinator = node.coordinator;
                if ((nodeCoordinator == null || (layoutNode = nodeCoordinator.layoutNode) == null) ? false : layoutNode.isPlaced()) {
                    PointerEvent pointerEvent = this.pointerEvent;
                    pointerEvent.getClass();
                    NodeCoordinator nodeCoordinator2 = this.coordinates;
                    nodeCoordinator2.getClass();
                    long j = nodeCoordinator2.measuredSize;
                    DelegatingNode delegatingNodePop = node;
                    ?? mutableVector = 0;
                    while (delegatingNodePop != 0) {
                        if (delegatingNodePop instanceof PointerInputModifierNode) {
                            ((PointerInputModifierNode) delegatingNodePop).mo27onPointerEventH0pRuoY(pointerEvent, PointerEventPass.Final, j);
                        } else if ((delegatingNodePop.kindSet & 16) != 0 && (delegatingNodePop instanceof DelegatingNode)) {
                            Modifier.Node node2 = delegatingNodePop.delegate;
                            int i = 0;
                            delegatingNodePop = delegatingNodePop;
                            mutableVector = mutableVector;
                            while (node2 != null) {
                                if ((node2.kindSet & 16) != 0) {
                                    i++;
                                    mutableVector = mutableVector;
                                    if (i == 1) {
                                        delegatingNodePop = node2;
                                    } else {
                                        if (mutableVector == 0) {
                                            mutableVector = new MutableVector(new Modifier.Node[16]);
                                        }
                                        if (delegatingNodePop != 0) {
                                            mutableVector.add(delegatingNodePop);
                                            delegatingNodePop = 0;
                                        }
                                        mutableVector.add(node2);
                                    }
                                }
                                node2 = node2.child;
                                delegatingNodePop = delegatingNodePop;
                                mutableVector = mutableVector;
                            }
                            if (i == 1) {
                            }
                        }
                        delegatingNodePop = HitTestResultKt.pop(mutableVector);
                    }
                    if (node.isAttached) {
                        MutableVector mutableVector2 = this.children;
                        Object[] objArr = mutableVector2.content;
                        int i2 = mutableVector2.size;
                        for (int i3 = 0; i3 < i2; i3++) {
                            ((Node) objArr[i3]).dispatchFinalEventPass(internalPointerEvent);
                        }
                    }
                    z = true;
                }
            }
        }
        cleanUpHits(internalPointerEvent);
        longSparseArray.clear();
        this.coordinates = null;
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v10, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final boolean dispatchMainEventPass(InternalPointerEvent internalPointerEvent, boolean z) {
        LayoutNode layoutNode;
        if (this.relevantChanges.size() == 0) {
            return false;
        }
        DelegatingNode delegatingNodePop = this.modifierNode;
        if (delegatingNodePop.isAttached) {
            NodeCoordinator nodeCoordinator = delegatingNodePop.coordinator;
            if ((nodeCoordinator == null || (layoutNode = nodeCoordinator.layoutNode) == null) ? false : layoutNode.isPlaced()) {
                PointerEvent pointerEvent = this.pointerEvent;
                pointerEvent.getClass();
                NodeCoordinator nodeCoordinator2 = this.coordinates;
                nodeCoordinator2.getClass();
                long j = nodeCoordinator2.measuredSize;
                DelegatingNode delegatingNodePop2 = delegatingNodePop;
                ?? mutableVector = 0;
                while (delegatingNodePop2 != 0) {
                    if (delegatingNodePop2 instanceof PointerInputModifierNode) {
                        ((PointerInputModifierNode) delegatingNodePop2).mo27onPointerEventH0pRuoY(pointerEvent, PointerEventPass.Initial, j);
                    } else if ((delegatingNodePop2.kindSet & 16) != 0 && (delegatingNodePop2 instanceof DelegatingNode)) {
                        Modifier.Node node = delegatingNodePop2.delegate;
                        int i = 0;
                        delegatingNodePop2 = delegatingNodePop2;
                        mutableVector = mutableVector;
                        while (node != null) {
                            if ((node.kindSet & 16) != 0) {
                                i++;
                                mutableVector = mutableVector;
                                if (i == 1) {
                                    delegatingNodePop2 = node;
                                } else {
                                    if (mutableVector == 0) {
                                        mutableVector = new MutableVector(new Modifier.Node[16]);
                                    }
                                    if (delegatingNodePop2 != 0) {
                                        mutableVector.add(delegatingNodePop2);
                                        delegatingNodePop2 = 0;
                                    }
                                    mutableVector.add(node);
                                }
                            }
                            node = node.child;
                            delegatingNodePop2 = delegatingNodePop2;
                            mutableVector = mutableVector;
                        }
                        if (i == 1) {
                        }
                    }
                    delegatingNodePop2 = HitTestResultKt.pop(mutableVector);
                }
                if (delegatingNodePop.isAttached) {
                    MutableVector mutableVector2 = this.children;
                    Object[] objArr = mutableVector2.content;
                    int i2 = mutableVector2.size;
                    for (int i3 = 0; i3 < i2; i3++) {
                        Node node2 = (Node) objArr[i3];
                        this.coordinates.getClass();
                        node2.dispatchMainEventPass(internalPointerEvent, z);
                    }
                }
                if (delegatingNodePop.isAttached) {
                    ?? mutableVector3 = 0;
                    while (delegatingNodePop != 0) {
                        if (delegatingNodePop instanceof PointerInputModifierNode) {
                            ((PointerInputModifierNode) delegatingNodePop).mo27onPointerEventH0pRuoY(pointerEvent, PointerEventPass.Main, j);
                        } else if ((delegatingNodePop.kindSet & 16) != 0 && (delegatingNodePop instanceof DelegatingNode)) {
                            Modifier.Node node3 = delegatingNodePop.delegate;
                            int i4 = 0;
                            delegatingNodePop = delegatingNodePop;
                            mutableVector3 = mutableVector3;
                            while (node3 != null) {
                                if ((node3.kindSet & 16) != 0) {
                                    i4++;
                                    mutableVector3 = mutableVector3;
                                    if (i4 == 1) {
                                        delegatingNodePop = node3;
                                    } else {
                                        if (mutableVector3 == 0) {
                                            mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                        }
                                        if (delegatingNodePop != 0) {
                                            mutableVector3.add(delegatingNodePop);
                                            delegatingNodePop = 0;
                                        }
                                        mutableVector3.add(node3);
                                    }
                                }
                                node3 = node3.child;
                                delegatingNodePop = delegatingNodePop;
                                mutableVector3 = mutableVector3;
                            }
                            if (i4 == 1) {
                            }
                        }
                        delegatingNodePop = HitTestResultKt.pop(mutableVector3);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void removeInvalidPointerIdsAndChanges(long j, MutableObjectList mutableObjectList) {
        LongArray longArray = this.pointerIds;
        if (longArray.contains(j) && !mutableObjectList.contains(this)) {
            longArray.remove(j);
            this.relevantChanges.remove(j);
        }
        MutableVector mutableVector = this.children;
        Object[] objArr = mutableVector.content;
        int i = mutableVector.size;
        for (int i2 = 0; i2 < i; i2++) {
            ((Node) objArr[i2]).removeInvalidPointerIdsAndChanges(j, mutableObjectList);
        }
    }

    public final String toString() {
        return "Node(modifierNode=" + this.modifierNode + ", children=" + this.children + ", pointerIds=" + this.pointerIds + ")";
    }
}
