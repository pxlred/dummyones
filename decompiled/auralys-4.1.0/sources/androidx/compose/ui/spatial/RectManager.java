package androidx.compose.ui.spatial;

import androidx.collection.IntObjectMap;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableObjectList;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.node.HitTestResultKt;
import androidx.compose.ui.node.InnerNodeCoordinator;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeKt;
import androidx.compose.ui.node.MeasurePassDelegate;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.OwnedLayer;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.GraphicsLayerOwnerLayer;
import androidx.compose.ui.spatial.ThrottledCallbacks;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.window.PopupLayout$$ExternalSyntheticLambda5;
import androidx.room.RoomDatabase$$ExternalSyntheticLambda0;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function0;
import okhttp3.internal.http.StatusLine;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class RectManager {
    public final MutableRect cachedRect;
    public final MutableObjectList callbacks;
    public final RoomDatabase$$ExternalSyntheticLambda0 dispatchLambda;
    public PopupLayout$$ExternalSyntheticLambda5 dispatchToken;
    public final AndroidComposeView executeDelayed;
    public boolean isDirty;
    public boolean isFragmented;
    public boolean isScreenOrWindowDirty;
    public final IntObjectMap layoutNodes;
    public final StatusLine rects;
    public long scheduledDispatchDeadline;
    public final ThrottledCallbacks throttledCallbacks;

    public RectManager(MutableIntObjectMap mutableIntObjectMap, AndroidComposeView androidComposeView) {
        this.layoutNodes = mutableIntObjectMap;
        this.executeDelayed = androidComposeView;
        StatusLine statusLine = new StatusLine((byte) 6);
        statusLine.protocol = new long[192];
        statusLine.message = new long[192];
        this.rects = statusLine;
        this.throttledCallbacks = new ThrottledCallbacks();
        this.callbacks = new MutableObjectList();
        this.scheduledDispatchDeadline = -1L;
        this.dispatchLambda = new RoomDatabase$$ExternalSyntheticLambda0((byte) 17, this);
        this.cachedRect = new MutableRect();
    }

    public static boolean hasPositionalLayerTransformations(NodeCoordinator nodeCoordinator) {
        OwnedLayer ownedLayer = nodeCoordinator.layer;
        return (ownedLayer == null || ColorKt.m492isIdentity58bKbWc(((GraphicsLayerOwnerLayer) ownedLayer).m705getMatrixsQKQjiQ())) ? false : true;
    }

    /* renamed from: outerToInnerOffset-Bjo55l4, reason: not valid java name */
    public static long m719outerToInnerOffsetBjo55l4(LayoutNode layoutNode) {
        NodeChain nodeChain = layoutNode.nodes;
        NodeCoordinator nodeCoordinator = (NodeCoordinator) nodeChain.outerCoordinator;
        long jM806plusqkQi6aY = 0;
        for (NodeCoordinator nodeCoordinator2 = (InnerNodeCoordinator) nodeChain.innerCoordinator; nodeCoordinator2 != null && nodeCoordinator2 != nodeCoordinator; nodeCoordinator2 = nodeCoordinator2.wrappedBy) {
            if (hasPositionalLayerTransformations(nodeCoordinator2)) {
                return 9223372034707292159L;
            }
            jM806plusqkQi6aY = IntOffset.m806plusqkQi6aY(jM806plusqkQi6aY, nodeCoordinator2.position);
        }
        return jM806plusqkQi6aY;
    }

    public static void resetHasPositionalLayerTransformationsForSubtreeIfNeeded(LayoutNode layoutNode) {
        if (!layoutNode.hasPositionalLayerTransformationsInOffsetFromRoot || hasPositionalLayerTransformations((NodeCoordinator) layoutNode.nodes.outerCoordinator)) {
            return;
        }
        layoutNode.hasPositionalLayerTransformationsInOffsetFromRoot = false;
        if (layoutNode.outerToInnerOffsetDirty) {
            layoutNode.outerToInnerOffset = m719outerToInnerOffsetBjo55l4(layoutNode);
            layoutNode.outerToInnerOffsetDirty = false;
        }
        if (IntOffset.m804equalsimpl0(layoutNode.outerToInnerOffset, 9223372034707292159L)) {
            return;
        }
        MutableVector mutableVector = layoutNode.get_children$ui();
        Object[] objArr = mutableVector.content;
        int i = mutableVector.size;
        for (int i2 = 0; i2 < i; i2++) {
            resetHasPositionalLayerTransformationsForSubtreeIfNeeded((LayoutNode) objArr[i2]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0219  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchCallbacks() {
        boolean z;
        long j;
        StatusLine statusLine;
        int i;
        long j2;
        long j3;
        int i2;
        long j4;
        long[] jArr;
        long j5;
        long j6;
        PopupLayout$$ExternalSyntheticLambda5 popupLayout$$ExternalSyntheticLambda5 = this.dispatchToken;
        if (popupLayout$$ExternalSyntheticLambda5 != null) {
            this.executeDelayed.removeCallbacks(popupLayout$$ExternalSyntheticLambda5);
            this.dispatchToken = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.isDirty;
        boolean z3 = z2 || this.isScreenOrWindowDirty;
        StatusLine statusLine2 = this.rects;
        boolean z4 = true;
        ThrottledCallbacks throttledCallbacks = this.throttledCallbacks;
        if (z2) {
            this.isDirty = false;
            MutableObjectList mutableObjectList = this.callbacks;
            Object[] objArr = mutableObjectList.content;
            int i3 = mutableObjectList._size;
            for (int i4 = 0; i4 < i3; i4++) {
                ((Function0) objArr[i4]).invoke();
            }
            long[] jArr2 = (long[]) statusLine2.protocol;
            int i5 = statusLine2.code;
            int i6 = 0;
            while (i6 < jArr2.length - 2 && i6 < i5) {
                long j7 = jArr2[i6 + 2];
                boolean z5 = z4;
                int i7 = i5;
                if ((((int) (j7 >> 60)) & 1) != 0) {
                    long j8 = jArr2[i6];
                    long j9 = jArr2[i6 + 1];
                    ThrottledCallbacks.Entry entry = (ThrottledCallbacks.Entry) throttledCallbacks.rectChangedMap.get(((int) j7) & 33554431);
                    while (entry != null) {
                        ThrottledCallbacks.Entry entry2 = entry.next;
                        boolean z6 = z3;
                        long j10 = entry.lastInvokeMillis;
                        boolean z7 = (jCurrentTimeMillis - j10 >= 0 || j10 == Long.MIN_VALUE) ? z5 : false;
                        entry.topLeft = j8;
                        entry.bottomRight = j9;
                        if (z7) {
                            entry.lastInvokeMillis = jCurrentTimeMillis;
                            j5 = j8;
                            j6 = j9;
                            entry.m723fire9b9wPM(j5, j6, throttledCallbacks.windowOffset, throttledCallbacks.screenOffset, throttledCallbacks.viewToWindowMatrix);
                        } else {
                            j5 = j8;
                            j6 = j9;
                        }
                        entry = entry2;
                        j8 = j5;
                        j9 = j6;
                        z3 = z6;
                    }
                }
                i6 += 3;
                z4 = z5;
                i5 = i7;
                z3 = z3;
            }
            z = z3;
            j = 0;
            long[] jArr3 = (long[]) statusLine2.protocol;
            int i8 = statusLine2.code;
            for (int i9 = 0; i9 < jArr3.length - 2 && i9 < i8; i9 += 3) {
                int i10 = i9 + 2;
                jArr3[i10] = jArr3[i10] & (-1152921504606846977L);
            }
        } else {
            z = z3;
            j = 0;
        }
        if (this.isScreenOrWindowDirty) {
            this.isScreenOrWindowDirty = false;
            long j11 = throttledCallbacks.windowOffset;
            long j12 = throttledCallbacks.screenOffset;
            float[] fArr = throttledCallbacks.viewToWindowMatrix;
            MutableIntObjectMap mutableIntObjectMap = throttledCallbacks.rectChangedMap;
            j2 = 128;
            Object[] objArr2 = mutableIntObjectMap.values;
            long[] jArr4 = mutableIntObjectMap.metadata;
            int length = jArr4.length - 2;
            if (length >= 0) {
                int i11 = 0;
                int i12 = 8;
                j3 = 255;
                while (true) {
                    long j13 = j11;
                    long j14 = jArr4[i11];
                    int i13 = i12;
                    statusLine = statusLine2;
                    if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i14 = 8 - ((~(i11 - length)) >>> 31);
                        long j15 = j14;
                        int i15 = 0;
                        while (i15 < i14) {
                            if ((j15 & 255) < 128) {
                                ThrottledCallbacks.Entry entry3 = (ThrottledCallbacks.Entry) objArr2[(i11 << 3) + i15];
                                while (entry3 != null) {
                                    throttledCallbacks.m721fireWY9HvpM(entry3, j13, j12, fArr, jCurrentTimeMillis);
                                    entry3 = entry3.next;
                                    i13 = i13;
                                    jArr4 = jArr4;
                                }
                            }
                            long[] jArr5 = jArr4;
                            int i16 = i13;
                            j15 >>= i16;
                            i15++;
                            j13 = j13;
                            i13 = i16;
                            jArr4 = jArr5;
                        }
                        jArr = jArr4;
                        i = i13;
                        j11 = j13;
                        if (i14 != i) {
                            break;
                        }
                    } else {
                        jArr = jArr4;
                        i = i13;
                        j11 = j13;
                    }
                    if (i11 == length) {
                        break;
                    }
                    i11++;
                    i12 = i;
                    statusLine2 = statusLine;
                    jArr4 = jArr;
                }
                if (z) {
                    long j16 = throttledCallbacks.windowOffset;
                    long j17 = throttledCallbacks.screenOffset;
                    float[] fArr2 = throttledCallbacks.viewToWindowMatrix;
                    ThrottledCallbacks.Entry entry4 = throttledCallbacks.globalChangeEntries;
                    if (entry4 != null) {
                        while (entry4 != null) {
                            LayoutNode layoutNodeRequireLayoutNode = HitTestResultKt.requireLayoutNode(entry4.node);
                            entry4.topLeft = ((AndroidComposeView) LayoutNodeKt.requireOwner(layoutNodeRequireLayoutNode)).getRectManager().m720getOffsetFromRectListForBjo55l4(layoutNodeRequireLayoutNode);
                            MeasurePassDelegate measurePassDelegate = layoutNodeRequireLayoutNode.layoutDelegate.measurePassDelegate;
                            entry4.bottomRight = ((measurePassDelegate.width + ((int) (r12 >> 32))) << 32) | ((measurePassDelegate.height + ((int) (r12 & 4294967295L))) & 4294967295L);
                            throttledCallbacks.m721fireWY9HvpM(entry4, j16, j17, fArr2, jCurrentTimeMillis);
                            entry4 = entry4.next;
                        }
                    }
                }
                if (this.isFragmented) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    this.isFragmented = false;
                    StatusLine statusLine3 = statusLine;
                    long[] jArr6 = (long[]) statusLine3.protocol;
                    int i17 = statusLine3.code;
                    long[] jArr7 = (long[]) statusLine3.message;
                    int i18 = 0;
                    for (int i19 = 0; i19 < jArr6.length - 2 && i18 < jArr7.length - 2 && i19 < i17; i19 += 3) {
                        int i20 = i19 + 2;
                        if (jArr6[i20] != RectListKt.TombStone) {
                            jArr7[i18] = jArr6[i19];
                            jArr7[i18 + 1] = jArr6[i19 + 1];
                            jArr7[i18 + 2] = jArr6[i20];
                            i18 += 3;
                        }
                    }
                    statusLine3.code = i18;
                    statusLine3.protocol = jArr7;
                    statusLine3.message = jArr6;
                }
                j4 = throttledCallbacks.minDebounceDeadline;
                if (j4 <= jCurrentTimeMillis) {
                    MutableIntObjectMap mutableIntObjectMap2 = throttledCallbacks.rectChangedMap;
                    Object[] objArr3 = mutableIntObjectMap2.values;
                    long[] jArr8 = mutableIntObjectMap2.metadata;
                    int length2 = jArr8.length - 2;
                    if (length2 >= 0) {
                        int i21 = i2;
                        while (true) {
                            long j18 = jArr8[i21];
                            if ((((~j18) << 7) & j18 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i22 = 8 - ((~(i21 - length2)) >>> 31);
                                long j19 = j18;
                                for (int i23 = i2; i23 < i22; i23++) {
                                    if ((j19 & j3) < j2) {
                                        for (ThrottledCallbacks.Entry entry5 = (ThrottledCallbacks.Entry) objArr3[(i21 << 3) + i23]; entry5 != null; entry5 = entry5.next) {
                                        }
                                    }
                                    j19 >>= i;
                                }
                                if (i22 != i) {
                                    break;
                                } else if (i21 == length2) {
                                    break;
                                } else {
                                    i21++;
                                }
                            }
                        }
                    }
                    ThrottledCallbacks.Entry entry6 = throttledCallbacks.globalChangeEntries;
                    if (entry6 != null) {
                        while (entry6 != null) {
                            entry6 = entry6.next;
                        }
                    }
                    j4 = -1;
                    throttledCallbacks.minDebounceDeadline = -1L;
                }
                if (j4 <= j) {
                    scheduleDebounceCallback();
                    return;
                }
                return;
            }
            statusLine = statusLine2;
            i = 8;
        } else {
            statusLine = statusLine2;
            i = 8;
            j2 = 128;
        }
        j3 = 255;
        if (z) {
        }
        if (this.isFragmented) {
        }
        j4 = throttledCallbacks.minDebounceDeadline;
        if (j4 <= jCurrentTimeMillis) {
        }
        if (j4 <= j) {
        }
    }

    /* renamed from: getOffsetFromRectListFor-Bjo55l4, reason: not valid java name */
    public final long m720getOffsetFromRectListForBjo55l4(LayoutNode layoutNode) {
        if (layoutNode.rectListIndex == -4) {
            return 9223372034707292159L;
        }
        long j = ((long[]) this.rects.protocol)[indexInRectList(layoutNode)];
        return (((int) (j >> 32)) << 32) | (((int) j) & 4294967295L);
    }

    public final int indexInRectList(LayoutNode layoutNode) {
        int i = layoutNode.rectListIndex;
        if (i == -4) {
            i = -4;
        } else {
            int i2 = layoutNode.semanticsId;
            StatusLine statusLine = this.rects;
            long[] jArr = (long[]) statusLine.protocol;
            if (i < 0 || i >= statusLine.code - 2 || (((int) jArr[i + 2]) & 33554431) != (i2 & 33554431)) {
                int i3 = i2 & 33554431;
                int i4 = statusLine.code;
                for (int i5 = 0; i5 < i4 - 2; i5 += 3) {
                    if ((((int) jArr[i5 + 2]) & 33554431) == i3) {
                        i = i5;
                        break;
                    }
                }
                i = -4;
            }
        }
        if (i == -4) {
            InlineClassHelperKt.throwIllegalArgumentException("LayoutNode " + layoutNode.semanticsId + " not found in RectList");
        }
        layoutNode.rectListIndex = i;
        return i;
    }

    public final void insertOrUpdateTransformedNodeSubhierarchy(LayoutNode layoutNode) {
        layoutNode.hasPositionalLayerTransformationsInOffsetFromRoot = true;
        NodeChain nodeChain = layoutNode.nodes;
        NodeCoordinator nodeCoordinator = (NodeCoordinator) nodeChain.outerCoordinator;
        MeasurePassDelegate measurePassDelegate = layoutNode.layoutDelegate.measurePassDelegate;
        int measuredWidth = measurePassDelegate.getMeasuredWidth();
        float measuredHeight = measurePassDelegate.getMeasuredHeight();
        MutableRect mutableRect = this.cachedRect;
        mutableRect.left = CropImageView.DEFAULT_ASPECT_RATIO;
        mutableRect.top = CropImageView.DEFAULT_ASPECT_RATIO;
        mutableRect.right = measuredWidth;
        mutableRect.bottom = measuredHeight;
        while (true) {
            if (nodeCoordinator == null) {
                break;
            }
            LayoutNode layoutNode2 = nodeCoordinator.layoutNode;
            if (nodeCoordinator == ((NodeCoordinator) layoutNode2.nodes.outerCoordinator) && !layoutNode2.hasPositionalLayerTransformationsInOffsetFromRoot) {
                if (!IntOffset.m804equalsimpl0(m720getOffsetFromRectListForBjo55l4(layoutNode2), 9223372034707292159L)) {
                    mutableRect.m432translatek4lQ0M((Float.floatToRawIntBits((int) (r9 >> 32)) << 32) | (Float.floatToRawIntBits((int) (r9 & 4294967295L)) & 4294967295L));
                    break;
                }
            }
            OwnedLayer ownedLayer = nodeCoordinator.layer;
            if (ownedLayer != null) {
                float[] fArrM705getMatrixsQKQjiQ = ((GraphicsLayerOwnerLayer) ownedLayer).m705getMatrixsQKQjiQ();
                if (!ColorKt.m492isIdentity58bKbWc(fArrM705getMatrixsQKQjiQ)) {
                    Matrix.m509mapimpl(fArrM705getMatrixsQKQjiQ, mutableRect);
                }
            }
            long j = nodeCoordinator.position;
            mutableRect.m432translatek4lQ0M((4294967295L & Float.floatToRawIntBits((int) (j & 4294967295L))) | (Float.floatToRawIntBits((int) (j >> 32)) << 32));
            nodeCoordinator = nodeCoordinator.wrappedBy;
        }
        int i = (int) mutableRect.left;
        int i2 = (int) mutableRect.top;
        int i3 = (int) mutableRect.right;
        int i4 = (int) mutableRect.bottom;
        int i5 = layoutNode.semanticsId;
        int i6 = layoutNode.rectListIndex;
        StatusLine statusLine = this.rects;
        if (i6 != -4) {
            int iIndexInRectList = indexInRectList(layoutNode);
            long[] jArr = (long[]) statusLine.protocol;
            jArr[iIndexInRectList] = (i << 32) | (i2 & 4294967295L);
            jArr[iIndexInRectList + 1] = (4294967295L & i4) | (i3 << 32);
            int i7 = iIndexInRectList + 2;
            long j2 = jArr[i7];
            jArr[i7] = j2 | (((j2 >> 63) & 1) << 60);
        } else {
            LayoutNode parent$ui = layoutNode.getParent$ui();
            layoutNode.rectListIndex = statusLine.insert(i5, i, i2, i3, i4, parent$ui != null ? parent$ui.semanticsId : -1, parent$ui != null ? indexInRectList(parent$ui) : -4, nodeChain.m662hasH91voCI$ui(1024), nodeChain.m662hasH91voCI$ui(16), this.throttledCallbacks.rectChangedMap.containsKey(i5));
        }
        layoutNode.rectInParentDirty = false;
        this.isDirty = true;
        MutableVector mutableVector = layoutNode.get_children$ui();
        Object[] objArr = mutableVector.content;
        int i8 = mutableVector.size;
        for (int i9 = 0; i9 < i8; i9++) {
            LayoutNode layoutNode3 = (LayoutNode) objArr[i9];
            if (layoutNode3.isPlaced()) {
                insertOrUpdateTransformedNodeSubhierarchy(layoutNode3);
            }
        }
    }

    public final void recalculateRectIfDirty(LayoutNode layoutNode) {
        long j;
        boolean zIsPlaced = layoutNode.isPlaced();
        NodeChain nodeChain = layoutNode.nodes;
        if (zIsPlaced && layoutNode.rectInParentDirty) {
            LayoutNode parent$ui = layoutNode.getParent$ui();
            if (parent$ui == null || parent$ui.hasPositionalLayerTransformationsInOffsetFromRoot) {
                j = parent$ui == null ? 0L : 9223372034707292159L;
            } else {
                if (parent$ui.outerToInnerOffsetDirty) {
                    parent$ui.outerToInnerOffsetDirty = false;
                    parent$ui.outerToInnerOffset = m719outerToInnerOffsetBjo55l4(parent$ui);
                }
                j = parent$ui.outerToInnerOffset;
            }
            NodeCoordinator nodeCoordinator = (NodeCoordinator) nodeChain.outerCoordinator;
            if (IntOffset.m804equalsimpl0(j, 9223372034707292159L) || hasPositionalLayerTransformations(nodeCoordinator)) {
                insertOrUpdateTransformedNodeSubhierarchy(layoutNode);
            } else if (layoutNode.hasPositionalLayerTransformationsInOffsetFromRoot) {
                insertOrUpdateTransformedNodeSubhierarchy(layoutNode);
                resetHasPositionalLayerTransformationsForSubtreeIfNeeded(layoutNode);
            } else {
                long jM806plusqkQi6aY = IntOffset.m806plusqkQi6aY(j, nodeCoordinator.position);
                MeasurePassDelegate measurePassDelegate = layoutNode.layoutDelegate.measurePassDelegate;
                int measuredWidth = measurePassDelegate.getMeasuredWidth();
                int measuredHeight = measurePassDelegate.getMeasuredHeight();
                int i = layoutNode.rectListIndex;
                StatusLine statusLine = this.rects;
                if (i != -4) {
                    int iIndexInRectList = indexInRectList(layoutNode);
                    if (parent$ui != null) {
                        int iIndexInRectList2 = indexInRectList(parent$ui);
                        long[] jArr = (long[]) statusLine.protocol;
                        long j2 = jArr[iIndexInRectList2];
                        int i2 = ((int) (j2 >> 32)) + ((int) (jM806plusqkQi6aY >> 32));
                        int i3 = ((int) j2) + ((int) (jM806plusqkQi6aY & 4294967295L));
                        long j3 = jArr[iIndexInRectList];
                        int i4 = i2 - ((int) (j3 >> 32));
                        int i5 = i3 - ((int) j3);
                        int i6 = iIndexInRectList + 2;
                        long j4 = jArr[i6];
                        jArr[iIndexInRectList] = (i2 << 32) | (i3 & 4294967295L);
                        jArr[iIndexInRectList + 1] = ((measuredWidth + i2) << 32) | ((measuredHeight + i3) & 4294967295L);
                        jArr[i6] = j4 | (((j4 >> 63) & 1) << 60);
                        if (i4 != 0 || i5 != 0) {
                            statusLine.updateSubhierarchy(iIndexInRectList, i4, i5, j4);
                        }
                    } else {
                        int iIndexInRectList3 = indexInRectList(layoutNode);
                        int i7 = (int) (jM806plusqkQi6aY >> 32);
                        int i8 = (int) (jM806plusqkQi6aY & 4294967295L);
                        long[] jArr2 = (long[]) statusLine.protocol;
                        long j5 = jArr2[iIndexInRectList3];
                        jArr2[iIndexInRectList3] = (i8 & 4294967295L) | (i7 << 32);
                        jArr2[iIndexInRectList3 + 1] = ((measuredHeight + i8) & 4294967295L) | ((measuredWidth + i7) << 32);
                        int i9 = iIndexInRectList3 + 2;
                        long j6 = jArr2[i9];
                        jArr2[i9] = (((j6 >> 63) & 1) << 60) | j6;
                        int i10 = i7 - ((int) (j5 >> 32));
                        int i11 = i8 - ((int) j5);
                        if (i10 != 0 || i11 != 0) {
                            statusLine.updateSubhierarchy(iIndexInRectList3, i10, i11, j6);
                        }
                    }
                } else {
                    int i12 = layoutNode.semanticsId;
                    boolean zM662hasH91voCI$ui = nodeChain.m662hasH91voCI$ui(1024);
                    boolean zM662hasH91voCI$ui2 = nodeChain.m662hasH91voCI$ui(16);
                    boolean zContainsKey = this.throttledCallbacks.rectChangedMap.containsKey(i12);
                    if (parent$ui != null) {
                        int i13 = parent$ui.semanticsId;
                        int iIndexInRectList4 = indexInRectList(parent$ui);
                        int i14 = (int) (jM806plusqkQi6aY >> 32);
                        int i15 = (int) (jM806plusqkQi6aY & 4294967295L);
                        int i16 = i12 & 33554431;
                        long[] jArr3 = (long[]) statusLine.protocol;
                        if ((((int) jArr3[iIndexInRectList4 + 2]) & 33554431) != (33554431 & i13)) {
                            InlineClassHelperKt.throwIllegalArgumentException("Inserted child " + i16 + " without valid parent index or parent " + i13 + " not found");
                        }
                        long j7 = jArr3[iIndexInRectList4];
                        int i17 = ((int) (j7 >> 32)) + i14;
                        int i18 = ((int) j7) + i15;
                        layoutNode.rectListIndex = statusLine.insert(i16, i17, i18, i17 + measuredWidth, i18 + measuredHeight, i13, iIndexInRectList4, zM662hasH91voCI$ui, zM662hasH91voCI$ui2, zContainsKey);
                    } else {
                        int i19 = (int) (jM806plusqkQi6aY >> 32);
                        int i20 = (int) (jM806plusqkQi6aY & 4294967295L);
                        layoutNode.rectListIndex = statusLine.insert(i12, i19, i20, i19 + measuredWidth, i20 + measuredHeight, -1, -4, zM662hasH91voCI$ui, zM662hasH91voCI$ui2, zContainsKey);
                    }
                }
            }
            layoutNode.rectInParentDirty = false;
            this.isDirty = true;
            scheduleDebounceCallback();
        }
    }

    public final void remove(LayoutNode layoutNode) {
        if (layoutNode.rectListIndex != -4) {
            int iIndexInRectList = indexInRectList(layoutNode);
            long[] jArr = (long[]) this.rects.protocol;
            jArr[iIndexInRectList] = -1;
            jArr[iIndexInRectList + 1] = -1;
            jArr[iIndexInRectList + 2] = RectListKt.TombStone;
            layoutNode.rectListIndex = -4;
            layoutNode.rectInParentDirty = true;
            this.isDirty = true;
            this.isFragmented = true;
        }
    }

    public final void scheduleDebounceCallback() {
        PopupLayout$$ExternalSyntheticLambda5 popupLayout$$ExternalSyntheticLambda5 = this.dispatchToken;
        boolean z = popupLayout$$ExternalSyntheticLambda5 != null;
        long j = this.throttledCallbacks.minDebounceDeadline;
        if (j >= 0 || !z) {
            if (this.scheduledDispatchDeadline == j && z) {
                return;
            }
            AndroidComposeView androidComposeView = this.executeDelayed;
            if (popupLayout$$ExternalSyntheticLambda5 != null) {
                androidComposeView.removeCallbacks(popupLayout$$ExternalSyntheticLambda5);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jMax = Math.max(j, 16 + jCurrentTimeMillis);
            this.scheduledDispatchDeadline = jMax;
            PopupLayout$$ExternalSyntheticLambda5 popupLayout$$ExternalSyntheticLambda52 = new PopupLayout$$ExternalSyntheticLambda5(this.dispatchLambda, (byte) 3);
            androidComposeView.postDelayed(popupLayout$$ExternalSyntheticLambda52, jMax - jCurrentTimeMillis);
            this.dispatchToken = popupLayout$$ExternalSyntheticLambda52;
        }
    }
}
