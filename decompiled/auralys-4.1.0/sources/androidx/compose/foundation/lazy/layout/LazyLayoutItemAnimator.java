package androidx.compose.foundation.lazy.layout;

import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterMapKt;
import androidx.collection.ScatterSetKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.AbstractClickableNode$handlePressInteractionRelease$1$1;
import androidx.compose.material3.SliderState$$ExternalSyntheticLambda0;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.HitTestResultKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.media3.extractor.flv.TagPayloadReader;
import coil3.RealImageLoader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.http.StatusLine;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class LazyLayoutItemAnimator {
    public final ArrayList disappearingItems;
    public DisplayingDisappearingItemsNode displayingNode;
    public int firstVisibleIndex;
    public StatusLine keyIndexMap;
    public final MutableScatterMap keyToItemInfoMap;
    public final MutableScatterSet movingAwayKeys;
    public final ArrayList movingAwayToEndBound;
    public final ArrayList movingAwayToStartBound;
    public final ArrayList movingInFromEndBound;
    public final ArrayList movingInFromStartBound;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class ItemInfo {
        public Constraints constraints;
        public int crossAxisOffset;
        public int lane;
        public int layoutMaxOffset;
        public int layoutMinOffset;
        public LazyLayoutItemAnimation[] animations = LazyLayoutKt.EmptyArray;
        public int span = 1;

        public ItemInfo() {
        }

        public static void updateAnimation$default(ItemInfo itemInfo, LazyLayoutMeasuredItem lazyLayoutMeasuredItem, CoroutineScope coroutineScope, GraphicsContext graphicsContext, int i, int i2, boolean z) {
            LazyLayoutItemAnimator.this.getClass();
            long jMo165getOffsetBjo55l4 = lazyLayoutMeasuredItem.mo165getOffsetBjo55l4(0);
            itemInfo.updateAnimation(lazyLayoutMeasuredItem, coroutineScope, graphicsContext, i, i2, (int) (!z ? jMo165getOffsetBjo55l4 & 4294967295L : jMo165getOffsetBjo55l4 >> 32));
        }

        public final void updateAnimation(LazyLayoutMeasuredItem lazyLayoutMeasuredItem, CoroutineScope coroutineScope, GraphicsContext graphicsContext, int i, int i2, int i3) {
            LazyLayoutItemAnimation[] lazyLayoutItemAnimationArr;
            LazyLayoutItemAnimation[] lazyLayoutItemAnimationArr2 = this.animations;
            int length = lazyLayoutItemAnimationArr2.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    this.layoutMinOffset = i;
                    this.layoutMaxOffset = i2;
                    break;
                } else {
                    LazyLayoutItemAnimation lazyLayoutItemAnimation = lazyLayoutItemAnimationArr2[i4];
                    if (lazyLayoutItemAnimation != null && lazyLayoutItemAnimation.isRunningMovingAwayAnimation) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
            int size = lazyLayoutMeasuredItem.getPlaceables().size();
            int length2 = this.animations.length;
            while (true) {
                lazyLayoutItemAnimationArr = this.animations;
                if (size >= length2) {
                    break;
                }
                LazyLayoutItemAnimation lazyLayoutItemAnimation2 = lazyLayoutItemAnimationArr[size];
                if (lazyLayoutItemAnimation2 != null) {
                    lazyLayoutItemAnimation2.release();
                }
                size++;
            }
            if (lazyLayoutItemAnimationArr.length != lazyLayoutMeasuredItem.getPlaceables().size()) {
                this.animations = (LazyLayoutItemAnimation[]) Arrays.copyOf(this.animations, lazyLayoutMeasuredItem.getPlaceables().size());
            }
            this.constraints = new Constraints(lazyLayoutMeasuredItem.mo163getConstraintsmsEJaDk());
            this.crossAxisOffset = i3;
            this.lane = lazyLayoutMeasuredItem.getLane();
            this.span = lazyLayoutMeasuredItem.getSpan();
            int size2 = lazyLayoutMeasuredItem.getPlaceables().size();
            for (int i5 = 0; i5 < size2; i5++) {
                Object parentData = ((Placeable) lazyLayoutMeasuredItem.getPlaceables().get(i5)).getParentData();
                LazyLayoutAnimationSpecsNode lazyLayoutAnimationSpecsNode = parentData instanceof LazyLayoutAnimationSpecsNode ? (LazyLayoutAnimationSpecsNode) parentData : null;
                LazyLayoutItemAnimation[] lazyLayoutItemAnimationArr3 = this.animations;
                if (lazyLayoutAnimationSpecsNode == null) {
                    LazyLayoutItemAnimation lazyLayoutItemAnimation3 = lazyLayoutItemAnimationArr3[i5];
                    if (lazyLayoutItemAnimation3 != null) {
                        lazyLayoutItemAnimation3.release();
                    }
                    this.animations[i5] = null;
                } else {
                    LazyLayoutItemAnimation lazyLayoutItemAnimation4 = lazyLayoutItemAnimationArr3[i5];
                    if (lazyLayoutItemAnimation4 == null) {
                        lazyLayoutItemAnimation4 = new LazyLayoutItemAnimation(coroutineScope, graphicsContext, new SliderState$$ExternalSyntheticLambda0((byte) 9, LazyLayoutItemAnimator.this));
                        this.animations[i5] = lazyLayoutItemAnimation4;
                    }
                    lazyLayoutItemAnimation4.fadeInSpec = lazyLayoutAnimationSpecsNode.fadeInSpec;
                    lazyLayoutItemAnimation4.placementSpec = lazyLayoutAnimationSpecsNode.placementSpec;
                    lazyLayoutItemAnimation4.fadeOutSpec = lazyLayoutAnimationSpecsNode.fadeOutSpec;
                }
            }
        }
    }

    public LazyLayoutItemAnimator() {
        long[] jArr = ScatterMapKt.EmptyGroup;
        this.keyToItemInfoMap = new MutableScatterMap();
        MutableScatterSet mutableScatterSet = ScatterSetKt.EmptyScatterSet;
        this.movingAwayKeys = new MutableScatterSet();
        this.movingInFromStartBound = new ArrayList();
        this.movingInFromEndBound = new ArrayList();
        this.movingAwayToStartBound = new ArrayList();
        this.movingAwayToEndBound = new ArrayList();
        this.disappearingItems = new ArrayList();
    }

    public static void initializeAnimation(LazyLayoutMeasuredItem lazyLayoutMeasuredItem, int i, ItemInfo itemInfo, boolean z) {
        int i2 = 0;
        long jMo165getOffsetBjo55l4 = lazyLayoutMeasuredItem.mo165getOffsetBjo55l4(0);
        long jM803copyiSbpLlY$default = z ? IntOffset.m803copyiSbpLlY$default(0, i, 1, jMo165getOffsetBjo55l4) : IntOffset.m803copyiSbpLlY$default(i, 0, 2, jMo165getOffsetBjo55l4);
        LazyLayoutItemAnimation[] lazyLayoutItemAnimationArr = itemInfo.animations;
        int length = lazyLayoutItemAnimationArr.length;
        int i3 = 0;
        while (i2 < length) {
            LazyLayoutItemAnimation lazyLayoutItemAnimation = lazyLayoutItemAnimationArr[i2];
            int i4 = i3 + 1;
            if (lazyLayoutItemAnimation != null) {
                lazyLayoutItemAnimation.targetOffset = IntOffset.m806plusqkQi6aY(jM803copyiSbpLlY$default, IntOffset.m805minusqkQi6aY(lazyLayoutMeasuredItem.mo165getOffsetBjo55l4(i3), jMo165getOffsetBjo55l4));
            }
            i2++;
            i3 = i4;
        }
    }

    public static int updateAndReturnOffsetFor(int[] iArr, LazyLayoutMeasuredItem lazyLayoutMeasuredItem, boolean z) {
        int lane = lazyLayoutMeasuredItem.getLane();
        int span = lazyLayoutMeasuredItem.getSpan() + lane;
        int iMax = 0;
        while (lane < span) {
            int iMainAxisSizeWithSpacings = LazyLayoutKt.mainAxisSizeWithSpacings(lazyLayoutMeasuredItem, z) + iArr[lane];
            iArr[lane] = iMainAxisSizeWithSpacings;
            iMax = Math.max(iMax, iMainAxisSizeWithSpacings);
            lane++;
        }
        return iMax;
    }

    public final LazyLayoutItemAnimation getAnimation(int i, Object obj) {
        ItemInfo itemInfo = (ItemInfo) this.keyToItemInfoMap.get(obj);
        if (itemInfo != null) {
            return itemInfo.animations[i];
        }
        return null;
    }

    /* renamed from: getMinSizeToFitDisappearingItems-YbymL2g, reason: not valid java name */
    public final long m173getMinSizeToFitDisappearingItemsYbymL2g() {
        ArrayList arrayList = this.disappearingItems;
        int size = arrayList.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            LazyLayoutItemAnimation lazyLayoutItemAnimation = (LazyLayoutItemAnimation) arrayList.get(i);
            GraphicsLayer graphicsLayer = lazyLayoutItemAnimation.layer;
            if (graphicsLayer != null) {
                jMax = (Math.max((int) (jMax & 4294967295L), ((int) (lazyLayoutItemAnimation.targetOffset & 4294967295L)) + ((int) (graphicsLayer.size & 4294967295L))) & 4294967295L) | (Math.max((int) (jMax >> 32), ((int) (lazyLayoutItemAnimation.targetOffset >> 32)) + ((int) (graphicsLayer.size >> 32))) << 32);
            }
        }
        return jMax;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ce  */
    /* JADX WARN: Type inference failed for: r13v22, types: [kotlin.coroutines.CoroutineContext, kotlinx.coroutines.CoroutineStart] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasured(int i, int i2, int i3, ArrayList arrayList, StatusLine statusLine, TagPayloadReader tagPayloadReader, boolean z, boolean z2, int i4, boolean z3, int i5, int i6, CoroutineScope coroutineScope, GraphicsContext graphicsContext, boolean z4) {
        Continuation continuation;
        MutableScatterMap mutableScatterMap;
        long j;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        MutableScatterSet mutableScatterSet;
        ArrayList arrayList5;
        int[] iArr;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        final StatusLine statusLine2;
        int i7;
        int i8;
        boolean z5;
        int[] iArr2;
        int i9;
        long[] jArr;
        StatusLine statusLine3;
        ArrayList arrayList9;
        int i10;
        long[] jArr2;
        MutableScatterSet mutableScatterSet2;
        ArrayList arrayList10;
        int[] iArr3;
        int i11;
        ArrayList arrayList11;
        ArrayList arrayList12;
        StatusLine statusLine4;
        ArrayList arrayList13;
        int i12;
        int i13;
        int i14;
        LazyLayoutMeasuredItem lazyLayoutMeasuredItem;
        LazyLayoutItemAnimation[] lazyLayoutItemAnimationArr;
        int i15;
        int i16;
        int i17;
        Continuation continuation2;
        final byte b;
        int i18;
        int i19;
        MutableScatterMap mutableScatterMap2;
        long j2;
        int i20;
        boolean z6;
        long j3;
        int i21;
        int i22;
        long j4;
        long j5;
        ArrayList arrayList14 = arrayList;
        int i23 = i4;
        final StatusLine statusLine5 = this.keyIndexMap;
        this.keyIndexMap = statusLine;
        int size = arrayList14.size();
        int i24 = 0;
        loop0: while (true) {
            continuation = null;
            mutableScatterMap = this.keyToItemInfoMap;
            if (i24 < size) {
                LazyLayoutMeasuredItem lazyLayoutMeasuredItem2 = (LazyLayoutMeasuredItem) arrayList14.get(i24);
                int size2 = lazyLayoutMeasuredItem2.getPlaceables().size();
                for (int i25 = 0; i25 < size2; i25++) {
                    Object parentData = ((Placeable) lazyLayoutMeasuredItem2.getPlaceables().get(i25)).getParentData();
                    if ((parentData instanceof LazyLayoutAnimationSpecsNode ? (LazyLayoutAnimationSpecsNode) parentData : null) != null) {
                        break loop0;
                    }
                }
                i24++;
            } else if (mutableScatterMap.isEmpty()) {
                releaseAnimations();
                return;
            }
        }
        int i26 = this.firstVisibleIndex;
        LazyLayoutMeasuredItem lazyLayoutMeasuredItem3 = (LazyLayoutMeasuredItem) CollectionsKt.firstOrNull((List) arrayList14);
        this.firstVisibleIndex = lazyLayoutMeasuredItem3 != null ? lazyLayoutMeasuredItem3.getIndex() : 0;
        long j6 = z ? i & 4294967295L : i << 32;
        boolean z7 = z2 || !z3;
        Object[] objArr = mutableScatterMap.keys;
        long[] jArr3 = mutableScatterMap.metadata;
        int length = jArr3.length - 2;
        MutableScatterSet mutableScatterSet3 = this.movingAwayKeys;
        if (length >= 0) {
            int i27 = 0;
            while (true) {
                long j7 = jArr3[i27];
                j = j6;
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i28 = 8 - ((~(i27 - length)) >>> 31);
                    for (int i29 = 0; i29 < i28; i29++) {
                        if ((j7 & 255) < 128) {
                            j5 = j7;
                            mutableScatterSet3.add(objArr[(i27 << 3) + i29]);
                        } else {
                            j5 = j7;
                        }
                        j7 = j5 >> 8;
                    }
                    if (i28 != 8) {
                        break;
                    }
                    if (i27 == length) {
                        break;
                    }
                    i27++;
                    j6 = j;
                }
            }
        } else {
            j = j6;
        }
        int size3 = arrayList14.size();
        int i30 = 0;
        while (true) {
            arrayList2 = this.disappearingItems;
            arrayList3 = this.movingInFromEndBound;
            arrayList4 = this.movingInFromStartBound;
            if (i30 >= size3) {
                break;
            }
            LazyLayoutMeasuredItem lazyLayoutMeasuredItem4 = (LazyLayoutMeasuredItem) arrayList14.get(i30);
            mutableScatterSet3.remove(lazyLayoutMeasuredItem4.getKey());
            int size4 = lazyLayoutMeasuredItem4.getPlaceables().size();
            int i31 = 0;
            while (true) {
                if (i31 >= size4) {
                    i18 = size3;
                    i19 = i30;
                    mutableScatterMap2 = mutableScatterMap;
                    j2 = j;
                    i20 = i26;
                    removeInfoForKey(lazyLayoutMeasuredItem4.getKey());
                    break;
                }
                i18 = size3;
                Object parentData2 = ((Placeable) lazyLayoutMeasuredItem4.getPlaceables().get(i31)).getParentData();
                i19 = i30;
                if ((parentData2 instanceof LazyLayoutAnimationSpecsNode ? (LazyLayoutAnimationSpecsNode) parentData2 : null) != null) {
                    ItemInfo itemInfo = (ItemInfo) mutableScatterMap.get(lazyLayoutMeasuredItem4.getKey());
                    int index = statusLine5 != null ? statusLine5.getIndex(lazyLayoutMeasuredItem4.getKey()) : -1;
                    boolean z8 = index == -1 && statusLine5 != null && z4;
                    if (itemInfo == null) {
                        ItemInfo itemInfo2 = new ItemInfo();
                        z6 = z;
                        mutableScatterMap2 = mutableScatterMap;
                        ArrayList arrayList15 = arrayList3;
                        ArrayList arrayList16 = arrayList4;
                        j3 = j;
                        ItemInfo.updateAnimation$default(itemInfo2, lazyLayoutMeasuredItem4, coroutineScope, graphicsContext, i5, i6, z6);
                        mutableScatterMap2.set(lazyLayoutMeasuredItem4.getKey(), itemInfo2);
                        if (lazyLayoutMeasuredItem4.getIndex() == index || index == -1) {
                            long jMo165getOffsetBjo55l4 = lazyLayoutMeasuredItem4.mo165getOffsetBjo55l4(0);
                            initializeAnimation(lazyLayoutMeasuredItem4, (int) (z6 ? jMo165getOffsetBjo55l4 & 4294967295L : jMo165getOffsetBjo55l4 >> 32), itemInfo2, z6);
                            if (z8) {
                                for (LazyLayoutItemAnimation lazyLayoutItemAnimation : itemInfo2.animations) {
                                    if (lazyLayoutItemAnimation != null) {
                                        lazyLayoutItemAnimation.animateAppearance();
                                    }
                                }
                            }
                        } else if (index < i26) {
                            arrayList16.add(lazyLayoutMeasuredItem4);
                        } else {
                            arrayList15.add(lazyLayoutMeasuredItem4);
                        }
                    } else {
                        z6 = z;
                        mutableScatterMap2 = mutableScatterMap;
                        j3 = j;
                        if (z7) {
                            i20 = i26;
                            ArrayList arrayList17 = arrayList2;
                            ItemInfo.updateAnimation$default(itemInfo, lazyLayoutMeasuredItem4, coroutineScope, graphicsContext, i5, i6, z6);
                            LazyLayoutItemAnimation[] lazyLayoutItemAnimationArr2 = itemInfo.animations;
                            int length2 = lazyLayoutItemAnimationArr2.length;
                            int i32 = 0;
                            while (i32 < length2) {
                                LazyLayoutItemAnimation lazyLayoutItemAnimation2 = lazyLayoutItemAnimationArr2[i32];
                                if (lazyLayoutItemAnimation2 != null) {
                                    long j8 = j3;
                                    i22 = length2;
                                    i21 = i32;
                                    if (IntOffset.m804equalsimpl0(lazyLayoutItemAnimation2.targetOffset, 9223372034707292159L)) {
                                        j4 = j8;
                                    } else {
                                        j4 = j8;
                                        lazyLayoutItemAnimation2.targetOffset = IntOffset.m806plusqkQi6aY(lazyLayoutItemAnimation2.targetOffset, j4);
                                    }
                                } else {
                                    i21 = i32;
                                    i22 = length2;
                                    j4 = j3;
                                }
                                long j9 = j4;
                                length2 = i22;
                                j3 = j9;
                                i32 = i21 + 1;
                            }
                            j2 = j3;
                            if (z8) {
                                for (LazyLayoutItemAnimation lazyLayoutItemAnimation3 : itemInfo.animations) {
                                    if (lazyLayoutItemAnimation3 != null) {
                                        if (lazyLayoutItemAnimation3.isDisappearanceAnimationInProgress()) {
                                            arrayList17.remove(lazyLayoutItemAnimation3);
                                            DisplayingDisappearingItemsNode displayingDisappearingItemsNode = this.displayingNode;
                                            if (displayingDisappearingItemsNode != null) {
                                                HitTestResultKt.invalidateDraw(displayingDisappearingItemsNode);
                                            }
                                        }
                                        lazyLayoutItemAnimation3.animateAppearance();
                                    }
                                }
                            }
                            startPlacementAnimationsIfNeeded(lazyLayoutMeasuredItem4, false);
                        }
                    }
                    j2 = j3;
                    i20 = i26;
                } else {
                    i31++;
                    arrayList3 = arrayList3;
                    arrayList2 = arrayList2;
                    i26 = i26;
                    j = j;
                    mutableScatterMap = mutableScatterMap;
                    arrayList4 = arrayList4;
                    size3 = i18;
                    i30 = i19;
                }
            }
            i30 = i19 + 1;
            arrayList14 = arrayList;
            mutableScatterMap = mutableScatterMap2;
            i26 = i20;
            size3 = i18;
            j = j2;
        }
        ArrayList arrayList18 = arrayList2;
        MutableScatterMap mutableScatterMap3 = mutableScatterMap;
        ArrayList arrayList19 = arrayList4;
        final byte b2 = 2;
        int[] iArr4 = new int[i23];
        if (z7 && statusLine5 != null && z4) {
            if (arrayList19.isEmpty()) {
                b = 0;
            } else {
                if (arrayList19.size() > 1) {
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList19, new Comparator() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$1
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            byte b3 = b2;
                            StatusLine statusLine6 = statusLine5;
                            switch (b3) {
                            }
                            return Integer.valueOf(statusLine6.getIndex(((LazyLayoutMeasuredItem) obj2).getKey())).compareTo(Integer.valueOf(statusLine6.getIndex(((LazyLayoutMeasuredItem) obj).getKey())));
                        }
                    });
                }
                int size5 = arrayList19.size();
                for (int i33 = 0; i33 < size5; i33++) {
                    LazyLayoutMeasuredItem lazyLayoutMeasuredItem5 = (LazyLayoutMeasuredItem) arrayList19.get(i33);
                    int iUpdateAndReturnOffsetFor = i5 - updateAndReturnOffsetFor(iArr4, lazyLayoutMeasuredItem5, z);
                    Object obj = mutableScatterMap3.get(lazyLayoutMeasuredItem5.getKey());
                    obj.getClass();
                    initializeAnimation(lazyLayoutMeasuredItem5, iUpdateAndReturnOffsetFor, (ItemInfo) obj, z);
                    startPlacementAnimationsIfNeeded(lazyLayoutMeasuredItem5, false);
                }
                b = 0;
                Arrays.fill(iArr4, 0, i23, 0);
            }
            if (!arrayList3.isEmpty()) {
                if (arrayList3.size() > 1) {
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList3, new Comparator() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$1
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj22) {
                            byte b3 = b;
                            StatusLine statusLine6 = statusLine5;
                            switch (b3) {
                            }
                            return Integer.valueOf(statusLine6.getIndex(((LazyLayoutMeasuredItem) obj22).getKey())).compareTo(Integer.valueOf(statusLine6.getIndex(((LazyLayoutMeasuredItem) obj2).getKey())));
                        }
                    });
                }
                int size6 = arrayList3.size();
                for (int i34 = 0; i34 < size6; i34++) {
                    LazyLayoutMeasuredItem lazyLayoutMeasuredItem6 = (LazyLayoutMeasuredItem) arrayList3.get(i34);
                    int iUpdateAndReturnOffsetFor2 = (updateAndReturnOffsetFor(iArr4, lazyLayoutMeasuredItem6, z) + i6) - LazyLayoutKt.mainAxisSizeWithSpacings(lazyLayoutMeasuredItem6, z);
                    Object obj2 = mutableScatterMap3.get(lazyLayoutMeasuredItem6.getKey());
                    obj2.getClass();
                    initializeAnimation(lazyLayoutMeasuredItem6, iUpdateAndReturnOffsetFor2, (ItemInfo) obj2, z);
                    startPlacementAnimationsIfNeeded(lazyLayoutMeasuredItem6, false);
                }
                Arrays.fill(iArr4, 0, i23, 0);
            }
        }
        Object[] objArr2 = mutableScatterSet3.elements;
        long[] jArr4 = mutableScatterSet3.metadata;
        int length3 = jArr4.length - 2;
        ArrayList arrayList20 = this.movingAwayToEndBound;
        ArrayList arrayList21 = this.movingAwayToStartBound;
        if (length3 >= 0) {
            arrayList6 = arrayList3;
            int i35 = 0;
            while (true) {
                long j10 = jArr4[i35];
                long[] jArr5 = jArr4;
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i36 = 8 - ((~(i35 - length3)) >>> 31);
                    long j11 = j10;
                    int i37 = 0;
                    while (i37 < i36) {
                        if ((j11 & 255) < 128) {
                            Object obj3 = objArr2[(i35 << 3) + i37];
                            ItemInfo itemInfo3 = (ItemInfo) mutableScatterMap3.get(obj3);
                            if (itemInfo3 == null) {
                                jArr2 = jArr5;
                                mutableScatterSet2 = mutableScatterSet3;
                                arrayList10 = arrayList19;
                                iArr3 = iArr4;
                                i11 = i37;
                                arrayList11 = arrayList20;
                                arrayList12 = arrayList21;
                                statusLine4 = statusLine5;
                                arrayList13 = arrayList18;
                                i12 = i36;
                                i13 = i35;
                            } else {
                                mutableScatterSet2 = mutableScatterSet3;
                                arrayList10 = arrayList19;
                                int index2 = statusLine.getIndex(obj3);
                                i11 = i37;
                                int iMin = Math.min(i23, itemInfo3.span);
                                itemInfo3.span = iMin;
                                int i38 = i36;
                                itemInfo3.lane = Math.min(i23 - iMin, itemInfo3.lane);
                                if (index2 == -1) {
                                    LazyLayoutItemAnimation[] lazyLayoutItemAnimationArr3 = itemInfo3.animations;
                                    int i39 = 0;
                                    boolean z9 = false;
                                    int i40 = 0;
                                    for (int length4 = lazyLayoutItemAnimationArr3.length; i39 < length4; length4 = i16) {
                                        LazyLayoutItemAnimation[] lazyLayoutItemAnimationArr4 = lazyLayoutItemAnimationArr3;
                                        LazyLayoutItemAnimation lazyLayoutItemAnimation4 = lazyLayoutItemAnimationArr4[i39];
                                        int i41 = i40 + 1;
                                        if (lazyLayoutItemAnimation4 != null) {
                                            if (lazyLayoutItemAnimation4.isDisappearanceAnimationInProgress()) {
                                                i15 = i39;
                                                i16 = length4;
                                                i17 = i35;
                                                continuation2 = continuation;
                                            } else {
                                                i15 = i39;
                                                if (((Boolean) lazyLayoutItemAnimation4.isDisappearanceAnimationFinished$delegate.getValue()).booleanValue()) {
                                                    lazyLayoutItemAnimation4.release();
                                                    itemInfo3.animations[i40] = continuation;
                                                    arrayList18.remove(lazyLayoutItemAnimation4);
                                                    DisplayingDisappearingItemsNode displayingDisappearingItemsNode2 = this.displayingNode;
                                                    if (displayingDisappearingItemsNode2 != null) {
                                                        HitTestResultKt.invalidateDraw(displayingDisappearingItemsNode2);
                                                    }
                                                } else {
                                                    GraphicsLayer graphicsLayer = lazyLayoutItemAnimation4.layer;
                                                    if (graphicsLayer != null) {
                                                        FiniteAnimationSpec finiteAnimationSpec = lazyLayoutItemAnimation4.fadeOutSpec;
                                                        if (lazyLayoutItemAnimation4.isDisappearanceAnimationInProgress() || finiteAnimationSpec == null) {
                                                            i16 = length4;
                                                            i17 = i35;
                                                            continuation2 = continuation;
                                                        } else {
                                                            i16 = length4;
                                                            lazyLayoutItemAnimation4.isDisappearanceAnimationInProgress$delegate.setValue(Boolean.TRUE);
                                                            i17 = i35;
                                                            ?? r13 = continuation;
                                                            AwaitKt.launch$default(lazyLayoutItemAnimation4.coroutineScope, r13, r13, new RealImageLoader.AnonymousClass2(lazyLayoutItemAnimation4, finiteAnimationSpec, graphicsLayer, continuation, (byte) 15, false), 3);
                                                            continuation2 = r13;
                                                        }
                                                        if (lazyLayoutItemAnimation4.isDisappearanceAnimationInProgress()) {
                                                            arrayList18.add(lazyLayoutItemAnimation4);
                                                            DisplayingDisappearingItemsNode displayingDisappearingItemsNode3 = this.displayingNode;
                                                            continuation2 = continuation2;
                                                            if (displayingDisappearingItemsNode3 != null) {
                                                                HitTestResultKt.invalidateDraw(displayingDisappearingItemsNode3);
                                                                continuation2 = continuation2;
                                                            }
                                                        } else {
                                                            lazyLayoutItemAnimation4.release();
                                                            itemInfo3.animations[i40] = continuation2;
                                                        }
                                                    }
                                                    i39 = i15 + 1;
                                                    i35 = i17;
                                                    continuation = continuation2;
                                                    lazyLayoutItemAnimationArr3 = lazyLayoutItemAnimationArr4;
                                                    i40 = i41;
                                                }
                                            }
                                            z9 = true;
                                            i39 = i15 + 1;
                                            i35 = i17;
                                            continuation = continuation2;
                                            lazyLayoutItemAnimationArr3 = lazyLayoutItemAnimationArr4;
                                            i40 = i41;
                                        } else {
                                            i15 = i39;
                                        }
                                        i16 = length4;
                                        i17 = i35;
                                        continuation2 = continuation;
                                        i39 = i15 + 1;
                                        i35 = i17;
                                        continuation = continuation2;
                                        lazyLayoutItemAnimationArr3 = lazyLayoutItemAnimationArr4;
                                        i40 = i41;
                                    }
                                    i14 = i35;
                                    if (!z9) {
                                        removeInfoForKey(obj3);
                                    }
                                    jArr2 = jArr5;
                                    iArr3 = iArr4;
                                    arrayList11 = arrayList20;
                                } else {
                                    i14 = i35;
                                    Constraints constraints = itemInfo3.constraints;
                                    constraints.getClass();
                                    ArrayList arrayList22 = arrayList20;
                                    LazyLayoutMeasuredItem lazyLayoutMeasuredItemMo160getAndMeasurehBUhpc = tagPayloadReader.mo160getAndMeasurehBUhpc(index2, itemInfo3.lane, itemInfo3.span, constraints.value);
                                    lazyLayoutMeasuredItemMo160getAndMeasurehBUhpc.makeNonScrollable();
                                    LazyLayoutItemAnimation[] lazyLayoutItemAnimationArr5 = itemInfo3.animations;
                                    int length5 = lazyLayoutItemAnimationArr5.length;
                                    int i42 = 0;
                                    while (true) {
                                        if (i42 < length5) {
                                            lazyLayoutMeasuredItem = lazyLayoutMeasuredItemMo160getAndMeasurehBUhpc;
                                            LazyLayoutItemAnimation lazyLayoutItemAnimation5 = lazyLayoutItemAnimationArr5[i42];
                                            if (lazyLayoutItemAnimation5 != null) {
                                                lazyLayoutItemAnimationArr = lazyLayoutItemAnimationArr5;
                                                if (((Boolean) lazyLayoutItemAnimation5.isPlacementAnimationInProgress$delegate.getValue()).booleanValue()) {
                                                    break;
                                                }
                                            } else {
                                                lazyLayoutItemAnimationArr = lazyLayoutItemAnimationArr5;
                                            }
                                            i42++;
                                            lazyLayoutMeasuredItemMo160getAndMeasurehBUhpc = lazyLayoutMeasuredItem;
                                            lazyLayoutItemAnimationArr5 = lazyLayoutItemAnimationArr;
                                        } else {
                                            lazyLayoutMeasuredItem = lazyLayoutMeasuredItemMo160getAndMeasurehBUhpc;
                                            if (statusLine5 != null && index2 == statusLine5.getIndex(obj3)) {
                                                removeInfoForKey(obj3);
                                                jArr2 = jArr5;
                                                iArr3 = iArr4;
                                                arrayList11 = arrayList22;
                                            }
                                        }
                                    }
                                    jArr2 = jArr5;
                                    iArr3 = iArr4;
                                    arrayList13 = arrayList18;
                                    LazyLayoutMeasuredItem lazyLayoutMeasuredItem7 = lazyLayoutMeasuredItem;
                                    i12 = i38;
                                    arrayList12 = arrayList21;
                                    arrayList11 = arrayList22;
                                    statusLine4 = statusLine5;
                                    i13 = i14;
                                    itemInfo3.updateAnimation(lazyLayoutMeasuredItem7, coroutineScope, graphicsContext, i5, i6, itemInfo3.crossAxisOffset);
                                    if (index2 < this.firstVisibleIndex) {
                                        arrayList12.add(lazyLayoutMeasuredItem7);
                                    } else {
                                        arrayList11.add(lazyLayoutMeasuredItem7);
                                    }
                                }
                                arrayList12 = arrayList21;
                                statusLine4 = statusLine5;
                                arrayList13 = arrayList18;
                                i12 = i38;
                                i13 = i14;
                            }
                        }
                        j11 >>= 8;
                        i23 = i4;
                        arrayList20 = arrayList11;
                        arrayList21 = arrayList12;
                        i37 = i11 + 1;
                        i35 = i13;
                        i36 = i12;
                        jArr5 = jArr2;
                        statusLine5 = statusLine4;
                        arrayList18 = arrayList13;
                        iArr4 = iArr3;
                        mutableScatterSet3 = mutableScatterSet2;
                        arrayList19 = arrayList10;
                        continuation = null;
                    }
                    jArr = jArr5;
                    mutableScatterSet = mutableScatterSet3;
                    arrayList5 = arrayList19;
                    iArr = iArr4;
                    arrayList7 = arrayList20;
                    arrayList8 = arrayList21;
                    statusLine3 = statusLine5;
                    arrayList9 = arrayList18;
                    statusLine2 = statusLine;
                    i10 = i35;
                    if (i36 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr5;
                    mutableScatterSet = mutableScatterSet3;
                    arrayList5 = arrayList19;
                    iArr = iArr4;
                    arrayList7 = arrayList20;
                    arrayList8 = arrayList21;
                    statusLine3 = statusLine5;
                    arrayList9 = arrayList18;
                    statusLine2 = statusLine;
                    i10 = i35;
                }
                if (i10 == length3) {
                    break;
                }
                i35 = i10 + 1;
                i23 = i4;
                arrayList20 = arrayList7;
                arrayList21 = arrayList8;
                jArr4 = jArr;
                statusLine5 = statusLine3;
                arrayList18 = arrayList9;
                iArr4 = iArr;
                mutableScatterSet3 = mutableScatterSet;
                arrayList19 = arrayList5;
                continuation = null;
            }
        } else {
            mutableScatterSet = mutableScatterSet3;
            arrayList5 = arrayList19;
            iArr = iArr4;
            arrayList6 = arrayList3;
            arrayList7 = arrayList20;
            arrayList8 = arrayList21;
            statusLine2 = statusLine;
        }
        if (arrayList8.isEmpty()) {
            i7 = i2;
            i8 = i3;
            z5 = z;
            iArr2 = iArr;
        } else {
            if (arrayList8.size() > 1) {
                final byte b3 = 3;
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList8, new Comparator() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$1
                    @Override // java.util.Comparator
                    public final int compare(Object obj22, Object obj222) {
                        byte b32 = b3;
                        StatusLine statusLine6 = statusLine2;
                        switch (b32) {
                        }
                        return Integer.valueOf(statusLine6.getIndex(((LazyLayoutMeasuredItem) obj222).getKey())).compareTo(Integer.valueOf(statusLine6.getIndex(((LazyLayoutMeasuredItem) obj22).getKey())));
                    }
                });
            }
            int size7 = arrayList8.size();
            int i43 = 0;
            while (i43 < size7) {
                LazyLayoutMeasuredItem lazyLayoutMeasuredItem8 = (LazyLayoutMeasuredItem) arrayList8.get(i43);
                Object obj4 = mutableScatterMap3.get(lazyLayoutMeasuredItem8.getKey());
                obj4.getClass();
                ItemInfo itemInfo4 = (ItemInfo) obj4;
                int[] iArr5 = iArr;
                int iUpdateAndReturnOffsetFor3 = updateAndReturnOffsetFor(iArr5, lazyLayoutMeasuredItem8, z);
                if (z2) {
                    long jMo165getOffsetBjo55l42 = ((LazyLayoutMeasuredItem) CollectionsKt.first((List) arrayList)).mo165getOffsetBjo55l4(0);
                    i9 = (int) (z ? jMo165getOffsetBjo55l42 & 4294967295L : jMo165getOffsetBjo55l42 >> 32);
                } else {
                    i9 = itemInfo4.layoutMinOffset;
                }
                lazyLayoutMeasuredItem8.position(i9 - iUpdateAndReturnOffsetFor3, itemInfo4.crossAxisOffset, i2, i3);
                if (z7) {
                    startPlacementAnimationsIfNeeded(lazyLayoutMeasuredItem8, true);
                }
                i43++;
                iArr = iArr5;
            }
            i7 = i2;
            i8 = i3;
            z5 = z;
            iArr2 = iArr;
            Arrays.fill(iArr2, 0, i4, 0);
        }
        if (!arrayList7.isEmpty()) {
            final byte b4 = 1;
            if (arrayList7.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList7, new Comparator() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$1
                    @Override // java.util.Comparator
                    public final int compare(Object obj22, Object obj222) {
                        byte b32 = b4;
                        StatusLine statusLine6 = statusLine2;
                        switch (b32) {
                        }
                        return Integer.valueOf(statusLine6.getIndex(((LazyLayoutMeasuredItem) obj222).getKey())).compareTo(Integer.valueOf(statusLine6.getIndex(((LazyLayoutMeasuredItem) obj22).getKey())));
                    }
                });
            }
            int size8 = arrayList7.size();
            for (int i44 = 0; i44 < size8; i44++) {
                LazyLayoutMeasuredItem lazyLayoutMeasuredItem9 = (LazyLayoutMeasuredItem) arrayList7.get(i44);
                Object obj5 = mutableScatterMap3.get(lazyLayoutMeasuredItem9.getKey());
                obj5.getClass();
                ItemInfo itemInfo5 = (ItemInfo) obj5;
                lazyLayoutMeasuredItem9.position((itemInfo5.layoutMaxOffset - LazyLayoutKt.mainAxisSizeWithSpacings(lazyLayoutMeasuredItem9, z5)) + updateAndReturnOffsetFor(iArr2, lazyLayoutMeasuredItem9, z5), itemInfo5.crossAxisOffset, i7, i8);
                if (z7) {
                    startPlacementAnimationsIfNeeded(lazyLayoutMeasuredItem9, true);
                }
            }
        }
        Collections.reverse(arrayList8);
        arrayList.addAll(0, arrayList8);
        arrayList.addAll(arrayList7);
        arrayList5.clear();
        arrayList6.clear();
        arrayList8.clear();
        arrayList7.clear();
        mutableScatterSet.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void releaseAnimations() {
        MutableScatterMap mutableScatterMap = this.keyToItemInfoMap;
        if (mutableScatterMap._size != 0) {
            Object[] objArr = mutableScatterMap.values;
            long[] jArr = mutableScatterMap.metadata;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                for (LazyLayoutItemAnimation lazyLayoutItemAnimation : ((ItemInfo) objArr[(i << 3) + i3]).animations) {
                                    if (lazyLayoutItemAnimation != null) {
                                        lazyLayoutItemAnimation.release();
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i == length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            mutableScatterMap.clear();
        }
    }

    public final void removeInfoForKey(Object obj) {
        ItemInfo itemInfo = (ItemInfo) this.keyToItemInfoMap.remove(obj);
        if (itemInfo != null) {
            for (LazyLayoutItemAnimation lazyLayoutItemAnimation : itemInfo.animations) {
                if (lazyLayoutItemAnimation != null) {
                    lazyLayoutItemAnimation.release();
                }
            }
        }
    }

    public final void startPlacementAnimationsIfNeeded(LazyLayoutMeasuredItem lazyLayoutMeasuredItem, boolean z) {
        Object obj = this.keyToItemInfoMap.get(lazyLayoutMeasuredItem.getKey());
        obj.getClass();
        LazyLayoutItemAnimation[] lazyLayoutItemAnimationArr = ((ItemInfo) obj).animations;
        int length = lazyLayoutItemAnimationArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            LazyLayoutItemAnimation lazyLayoutItemAnimation = lazyLayoutItemAnimationArr[i];
            int i3 = i2 + 1;
            if (lazyLayoutItemAnimation != null) {
                long jMo165getOffsetBjo55l4 = lazyLayoutMeasuredItem.mo165getOffsetBjo55l4(i2);
                long j = lazyLayoutItemAnimation.targetOffset;
                if (!IntOffset.m804equalsimpl0(j, 9223372034707292159L) && !IntOffset.m804equalsimpl0(j, jMo165getOffsetBjo55l4)) {
                    long jM805minusqkQi6aY = IntOffset.m805minusqkQi6aY(jMo165getOffsetBjo55l4, j);
                    FiniteAnimationSpec finiteAnimationSpec = lazyLayoutItemAnimation.placementSpec;
                    if (finiteAnimationSpec != null) {
                        long jM805minusqkQi6aY2 = IntOffset.m805minusqkQi6aY(((IntOffset) lazyLayoutItemAnimation.placementDelta$delegate.getValue()).packedValue, jM805minusqkQi6aY);
                        lazyLayoutItemAnimation.m172setPlacementDeltagyyYBs(jM805minusqkQi6aY2);
                        lazyLayoutItemAnimation.isPlacementAnimationInProgress$delegate.setValue(Boolean.TRUE);
                        lazyLayoutItemAnimation.isRunningMovingAwayAnimation = z;
                        AwaitKt.launch$default(lazyLayoutItemAnimation.coroutineScope, null, null, new AbstractClickableNode$handlePressInteractionRelease$1$1(lazyLayoutItemAnimation, finiteAnimationSpec, jM805minusqkQi6aY2, null), 3);
                    }
                }
                lazyLayoutItemAnimation.targetOffset = jMo165getOffsetBjo55l4;
            }
            i++;
            i2 = i3;
        }
    }
}
