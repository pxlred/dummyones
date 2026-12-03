package dev.chrisbanes.haze;

import android.os.Build;
import android.os.Trace;
import android.view.View;
import android.view.WindowId;
import androidx.collection.LongSetKt;
import androidx.collection.MutableObjectLongMap;
import androidx.collection.ScatterMapKt;
import androidx.collection.internal.ContainerHelpersKt;
import androidx.collection.internal.Lock;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.RectangleShapeKt$RectangleShape$1;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.RulerKt;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.ui.node.HitTestResultKt;
import androidx.compose.ui.node.LayoutAwareModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.navigation.NavHostController;
import androidx.palette.graphics.ColorCutQuantizer;
import coil3.ImageLoader$Builder$$ExternalSyntheticLambda1;
import coil3.size.SizeKt;
import coil3.util.LifecyclesKt;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.google.common.math.IntMath;
import com.metrolist.music.db.DatabaseDao_Impl;
import com.metrolist.music.ui.component.MenuState;
import com.metrolist.music.ui.utils.AppBarKt;
import com.metrolist.shazamkit.Shazam$$ExternalSyntheticLambda0;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.EmptyList;
import kotlin.io.LinesSequence;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.FilteringSequence;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class HazeEffectNode extends Modifier.Node implements CompositionLocalConsumerModifierNode, GlobalPositionAwareModifierNode, LayoutAwareModifierNode, ObserverModifierNode, DrawModifierNode, TraversableNode {
    public final float alpha;
    public final MutableObjectLongMap areaOffsets;
    public final Lazy areaPreDrawListener$delegate;
    public List areas;
    public final long backgroundColor;
    public Function1 block;
    public BlurEffect blurEffect;
    public final float blurRadius;
    public final RectangleShapeKt$RectangleShape$1 blurredEdgeTreatment;
    public HazeStyle compositionLocalStyle;
    public final SynchronizedLazyImpl contentDrawArea$delegate;
    public int dirtyTracker = 0;
    public final HazeTint fallbackTint;
    public final HazeInputScale$None inputScale;
    public long layerOffset;
    public long layerSize;
    public final float noiseFactor;
    public long positionOnScreen;
    public Rect rootBoundsOnScreen;
    public long size;
    public HazeState state;
    public HazeStyle style;
    public final EmptyList tints;
    public WindowId windowId;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: dev.chrisbanes.haze.HazeEffectNode$onObservedReadsChanged$1, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0 {
        public final /* synthetic */ byte $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
            super(i, obj, cls, str, str2, i2);
            this.$r8$classId = b;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            switch (b) {
                case 0:
                    ((HazeEffectNode) this.receiver).updateEffect();
                    break;
                case 1:
                    ((MenuState) this.receiver).setVisible(false);
                    break;
                case 2:
                    AppBarKt.backToMain((NavHostController) this.receiver);
                    break;
                case 3:
                    AppBarKt.backToMain((NavHostController) this.receiver);
                    break;
                case 4:
                    AppBarKt.backToMain((NavHostController) this.receiver);
                    break;
                case 5:
                    AppBarKt.backToMain((NavHostController) this.receiver);
                    break;
                case 6:
                    AppBarKt.backToMain((NavHostController) this.receiver);
                    break;
                case 7:
                    AppBarKt.backToMain((NavHostController) this.receiver);
                    break;
                case 8:
                    AppBarKt.backToMain((NavHostController) this.receiver);
                    break;
                case 9:
                    AppBarKt.backToMain((NavHostController) this.receiver);
                    break;
                case 10:
                    AppBarKt.backToMain((NavHostController) this.receiver);
                    break;
                case 11:
                    AppBarKt.backToMain((NavHostController) this.receiver);
                    break;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    AppBarKt.backToMain((NavHostController) this.receiver);
                    break;
                case 13:
                    AppBarKt.backToMain((NavHostController) this.receiver);
                    break;
                case 14:
                    AppBarKt.backToMain((NavHostController) this.receiver);
                    break;
                case 15:
                    AppBarKt.backToMain((NavHostController) this.receiver);
                    break;
                default:
                    AppBarKt.backToMain((NavHostController) this.receiver);
                    break;
            }
            return unit;
        }
    }

    public HazeEffectNode(HazeState hazeState, HazeStyle hazeStyle, Function1 function1) {
        this.state = hazeState;
        this.block = function1;
        HazeEffectNodeKt.resolveBlurEnabled(this);
        this.inputScale = HazeInputScale$None.INSTANCE;
        this.compositionLocalStyle = HazeStyle.Unspecified;
        this.style = hazeStyle;
        this.positionOnScreen = 9205357640488583168L;
        this.rootBoundsOnScreen = Rect.Zero;
        MutableObjectLongMap mutableObjectLongMap = new MutableObjectLongMap();
        mutableObjectLongMap.metadata = ScatterMapKt.EmptyGroup;
        mutableObjectLongMap.keys = ContainerHelpersKt.EMPTY_OBJECTS;
        mutableObjectLongMap.values = LongSetKt.EmptyLongArray;
        mutableObjectLongMap.initializeStorage(ScatterMapKt.unloadedCapacity(6));
        this.areaOffsets = mutableObjectLongMap;
        this.size = 9205357640488583168L;
        this.layerSize = 9205357640488583168L;
        this.layerOffset = 0L;
        this.blurRadius = Float.NaN;
        this.noiseFactor = -1.0f;
        this.backgroundColor = ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, ColorSpaces.Unspecified);
        EmptyList emptyList = EmptyList.INSTANCE;
        this.tints = emptyList;
        this.fallbackTint = HazeTint.Unspecified;
        this.alpha = 1.0f;
        this.areas = emptyList;
        this.contentDrawArea$delegate = new SynchronizedLazyImpl(new Shazam$$ExternalSyntheticLambda0((byte) 18));
        this.blurEffect = new ScrimBlurEffect(this);
        this.blurredEdgeTreatment = ColorKt.RectangleShape;
        this.areaPreDrawListener$delegate = ResultKt.lazy(LazyThreadSafetyMode.NONE, new ImageLoader$Builder$$ExternalSyntheticLambda1((byte) 21, this));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004b A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:3:0x0003, B:7:0x000a, B:9:0x0017, B:11:0x001d, B:13:0x0021, B:15:0x0029, B:18:0x0034, B:19:0x0038, B:21:0x0042, B:28:0x0062, B:30:0x007b, B:31:0x007e, B:27:0x004b, B:32:0x0084), top: B:37:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007b A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:3:0x0003, B:7:0x000a, B:9:0x0017, B:11:0x001d, B:13:0x0021, B:15:0x0029, B:18:0x0034, B:19:0x0038, B:21:0x0042, B:28:0x0062, B:30:0x007b, B:31:0x007e, B:27:0x004b, B:32:0x0084), top: B:37:0x0003 }] */
    @Override // androidx.compose.ui.node.DrawModifierNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(LayoutNodeDrawScope layoutNodeDrawScope) {
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
        byte b = 0;
        try {
            if (!this.isAttached) {
                this.dirtyTracker = 0;
                return;
            }
            if (canvasDrawScope.mo556getSizeNHjbRc() == 9205357640488583168L || this.layerSize == 9205357640488583168L) {
                CanvasKt.drawContentSafely(layoutNodeDrawScope);
            } else if (this.state != null) {
                if (!this.areas.isEmpty()) {
                    CanvasKt.updateBlurEffectIfNeeded(this, layoutNodeDrawScope);
                    this.blurEffect.drawEffect(layoutNodeDrawScope);
                }
                CanvasKt.drawContentSafely(layoutNodeDrawScope);
            } else {
                GraphicsLayer contentLayer = getContentDrawArea().getContentLayer();
                if (contentLayer == null) {
                    contentLayer = ((AndroidComposeView) HitTestResultKt.requireOwner(this)).getGraphicsContext().createGraphicsLayer();
                    getContentDrawArea().contentLayer$delegate.setValue(contentLayer);
                    layoutNodeDrawScope.m651recordJVtK1S4(SizeKt.m875toIntSizeuvyYCjk(canvasDrawScope.mo556getSizeNHjbRc()), contentLayer, new HazeEffectNode$$ExternalSyntheticLambda2(layoutNodeDrawScope, b));
                    CanvasKt.updateBlurEffectIfNeeded(this, layoutNodeDrawScope);
                    if (this.blurEffect instanceof ScrimBlurEffect) {
                        LifecyclesKt.drawLayer(layoutNodeDrawScope, contentLayer);
                    }
                    this.blurEffect.drawEffect(layoutNodeDrawScope);
                } else {
                    if (contentLayer.isReleased) {
                        contentLayer = null;
                    }
                    if (contentLayer != null) {
                    }
                    layoutNodeDrawScope.m651recordJVtK1S4(SizeKt.m875toIntSizeuvyYCjk(canvasDrawScope.mo556getSizeNHjbRc()), contentLayer, new HazeEffectNode$$ExternalSyntheticLambda2(layoutNodeDrawScope, b));
                    CanvasKt.updateBlurEffectIfNeeded(this, layoutNodeDrawScope);
                    if (this.blurEffect instanceof ScrimBlurEffect) {
                    }
                    this.blurEffect.drawEffect(layoutNodeDrawScope);
                }
            }
            this.dirtyTracker = 0;
        } catch (Throwable th) {
            this.dirtyTracker = 0;
            throw th;
        }
    }

    public final HazeArea getContentDrawArea() {
        return (HazeArea) this.contentDrawArea$delegate.getValue();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public final Object getTraverseKey() {
        return HazeTraversableNodeKeys.Effect;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        onObservedReadsChanged();
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public final void onGloballyPositioned(NodeCoordinator nodeCoordinator) {
        onPositioned(nodeCoordinator);
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void onObservedReadsChanged() {
        HitTestResultKt.observeReads(this, new AnonymousClass1(0, this, HazeEffectNode.class, "updateEffect", "updateEffect()V", 0, (byte) 0));
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public final void onPlaced(LayoutCoordinates layoutCoordinates) {
        layoutCoordinates.getClass();
        Snapshot currentThreadSnapshot = Lock.getCurrentThreadSnapshot();
        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot snapshotMakeCurrentNonObservable = Lock.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            if ((this.positionOnScreen & 9223372034707292159L) == 9205357640488583168L) {
                onPositioned(layoutCoordinates);
            }
        } finally {
            Lock.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
        }
    }

    public final void onPositioned(LayoutCoordinates layoutCoordinates) {
        if (this.isAttached) {
            layoutCoordinates.getClass();
            long jMo607localToScreenMKHz9U = layoutCoordinates.mo607localToScreenMKHz9U(0L);
            if (!Offset.m434equalsimpl0(jMo607localToScreenMKHz9U, this.positionOnScreen)) {
                this.dirtyTracker |= 4;
                this.positionOnScreen = jMo607localToScreenMKHz9U;
            }
            long jM876toSizeozmzZPI = SizeKt.m876toSizeozmzZPI(layoutCoordinates.mo603getSizeYbymL2g());
            if (!Size.m447equalsimpl0(jM876toSizeozmzZPI, this.size)) {
                this.dirtyTracker |= 16;
                this.size = jM876toSizeozmzZPI;
            }
            this.windowId = ((View) HitTestResultKt.currentValueOf(this, AndroidCompositionLocals_androidKt.LocalView)).getWindowId();
            LayoutCoordinates layoutCoordinatesFindRootCoordinates = RulerKt.findRootCoordinates(layoutCoordinates);
            Rect rectM896Recttz77jQw = IntMath.m896Recttz77jQw(layoutCoordinatesFindRootCoordinates.mo607localToScreenMKHz9U(0L), SizeKt.m876toSizeozmzZPI(layoutCoordinatesFindRootCoordinates.mo603getSizeYbymL2g()));
            if (!rectM896Recttz77jQw.equals(this.rootBoundsOnScreen)) {
                this.dirtyTracker |= 4;
                this.rootBoundsOnScreen = rectM896Recttz77jQw;
            }
            updateEffect();
        }
    }

    public final void onStyleChanged(HazeStyle hazeStyle, HazeStyle hazeStyle2) {
        if (!Intrinsics.areEqual(hazeStyle != null ? hazeStyle.tints : null, hazeStyle2.tints)) {
            this.dirtyTracker |= 512;
        }
        if (!Intrinsics.areEqual(hazeStyle != null ? hazeStyle.fallbackTint : null, hazeStyle2.fallbackTint)) {
            this.dirtyTracker |= 512;
        }
        if (!Intrinsics.areEqual(hazeStyle != null ? new Color(hazeStyle.backgroundColor) : null, new Color(hazeStyle2.backgroundColor))) {
            this.dirtyTracker |= 256;
        }
        Float fValueOf = hazeStyle != null ? Float.valueOf(hazeStyle.noiseFactor) : null;
        Float fValueOf2 = Float.valueOf(hazeStyle2.noiseFactor);
        if (fValueOf == null || fValueOf.floatValue() != fValueOf2.floatValue()) {
            this.dirtyTracker |= 64;
        }
        if (Intrinsics.areEqual(hazeStyle != null ? new Dp(hazeStyle.blurRadius) : null, new Dp(hazeStyle2.blurRadius))) {
            return;
        }
        this.dirtyTracker |= 32;
    }

    public final void setAreas$haze_release(List list) {
        Lazy lazy;
        if (list.equals(this.areas)) {
            return;
        }
        this.dirtyTracker |= 8192;
        Iterator it = this.areas.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            lazy = this.areaPreDrawListener$delegate;
            if (!zHasNext) {
                break;
            } else {
                ((HazeArea) it.next()).preDrawListeners.remove((HazeEffectNode$areaPreDrawListener$2$1) lazy.getValue());
            }
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((HazeArea) it2.next()).preDrawListeners.add((HazeEffectNode$areaPreDrawListener$2$1) lazy.getValue());
        }
        this.areas = list;
    }

    public final void setBlurEffect$haze_release(BlurEffect blurEffect) {
        blurEffect.getClass();
        if (blurEffect.equals(this.blurEffect)) {
            return;
        }
        this.blurEffect.cleanup();
        this.blurEffect = blurEffect;
    }

    /* renamed from: setLayerOffset-k-4lQ0M$haze_release, reason: not valid java name */
    public final void m1542setLayerOffsetk4lQ0M$haze_release(long j) {
        if (Offset.m434equalsimpl0(j, this.layerOffset)) {
            return;
        }
        this.dirtyTracker |= 32768;
        this.layerOffset = j;
    }

    /* renamed from: setLayerSize-uvyYCjk$haze_release, reason: not valid java name */
    public final void m1543setLayerSizeuvyYCjk$haze_release(long j) {
        if (Size.m447equalsimpl0(j, this.layerSize)) {
            return;
        }
        this.dirtyTracker |= 16384;
        this.layerSize = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0147, code lost:
    
        if (((((~r8) << 6) & r8) & r16) == 0) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0149, code lost:
    
        r2 = r1.findFirstAvailableSlot(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x014f, code lost:
    
        if (r1.growthLimit != 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0163, code lost:
    
        if (((r1.metadata[r2 >> 3] >> ((r2 & 7) << 3)) & r28) != 254) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0165, code lost:
    
        r33 = r4;
        r34 = r5;
        r35 = r12;
        r18 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x016f, code lost:
    
        r2 = r1._capacity;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0173, code lost:
    
        if (r2 <= 8) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0175, code lost:
    
        r18 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0185, code lost:
    
        if (java.lang.Long.compareUnsigned(r1._size * 32, r2 * 25) > 0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0187, code lost:
    
        r2 = r1.metadata;
        r3 = r1._capacity;
        r7 = r1.keys;
        r8 = r1.values;
        r6 = (r3 + 7) >> 3;
        r9 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0195, code lost:
    
        if (r9 >= r6) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0197, code lost:
    
        r35 = r12;
        r12 = r2[r9] & r16;
        r2[r9] = ((~r12) + (r12 >>> r35)) & (-72340172838076674L);
        r9 = r9 + 1;
        r13 = r13;
        r4 = r4;
        r5 = r5;
        r12 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01ba, code lost:
    
        r33 = r4;
        r34 = r5;
        r35 = r12;
        r21 = r13;
        r4 = kotlin.collections.ArraysKt.getLastIndex(r2);
        r5 = r4 - 1;
        r2[r5] = (r2[r5] & 72057594037927935L) | (-72057594037927936L);
        r2[r4] = r2[r19];
        r4 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01dd, code lost:
    
        if (r4 == r3) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01df, code lost:
    
        r5 = r4 >> 3;
        r9 = (r4 & 7) << 3;
        r12 = (r2[r5] >> r9) & r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01ec, code lost:
    
        if (r12 != 128) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01ee, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01f3, code lost:
    
        if (r12 == 254) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01f6, code lost:
    
        r6 = r7[r4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01f8, code lost:
    
        if (r6 == null) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01fa, code lost:
    
        r6 = r6.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01ff, code lost:
    
        r6 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0201, code lost:
    
        r6 = r6 * r21;
        r6 = ((r6 << 16) ^ r6) >>> 7;
        r13 = r1.findFirstAvailableSlot(r6);
        r6 = r6 & r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x021b, code lost:
    
        if ((((r13 - r6) & r3) / 8) != (((r4 - r6) & r3) / 8)) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x021d, code lost:
    
        r6 = r3;
        r2[r5] = (r2[r5] & (~(r28 << r9))) | ((r12 & 127) << r9);
        r2[r2.length - 1] = (r2[r19] & 72057594037927935L) | Long.MIN_VALUE;
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x023a, code lost:
    
        r3 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x023c, code lost:
    
        r6 = r3;
        r15 = r4;
        r3 = r13 >> 3;
        r41 = r2[r3];
        r4 = (r13 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x024c, code lost:
    
        if (((r41 >> r4) & r28) != 128) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x024e, code lost:
    
        r2[r3] = (r41 & (~(r28 << r4))) | ((r12 & 127) << r4);
        r2[r5] = (r2[r5] & (~(r28 << r9))) | (128 << r9);
        r7[r13] = r7[r15];
        r7[r15] = r23;
        r8[r13] = r8[r15];
        r8[r15] = 0;
        r4 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x027f, code lost:
    
        r2[r3] = (r41 & (~(r28 << r4))) | ((r12 & 127) << r4);
        r3 = r7[r13];
        r7[r13] = r7[r15];
        r7[r15] = r3;
        r3 = r8[r13];
        r8[r13] = r8[r15];
        r8[r15] = r3;
        r4 = r15 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x02a5, code lost:
    
        r2[r2.length - 1] = (r2[r19] & 72057594037927935L) | Long.MIN_VALUE;
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x02b3, code lost:
    
        r1.growthLimit = androidx.collection.ScatterMapKt.loadedCapacity(r1._capacity) - r1._size;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x02c0, code lost:
    
        r33 = r4;
        r34 = r5;
        r35 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x02c9, code lost:
    
        r18 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x02cc, code lost:
    
        r2 = androidx.collection.ScatterMapKt.nextCapacity(r1._capacity);
        r3 = r1.metadata;
        r4 = r1.keys;
        r5 = r1.values;
        r6 = r1._capacity;
        r1.initializeStorage(r2);
        r2 = r1.metadata;
        r7 = r1.keys;
        r8 = r1.values;
        r9 = r1._capacity;
        r12 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x02e7, code lost:
    
        if (r12 >= r6) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x02f7, code lost:
    
        if (((r3[r12 >> 3] >> ((r12 & 7) << 3)) & r28) >= r18) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x02f9, code lost:
    
        r13 = r4[r12];
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x02fb, code lost:
    
        if (r13 == null) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x02fd, code lost:
    
        r15 = r13.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0302, code lost:
    
        r15 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0304, code lost:
    
        r15 = r15 * (-862048943);
        r15 = r15 ^ (r15 << 16);
        r0 = r1.findFirstAvailableSlot(r15 >>> 7);
        r27 = r2;
        r26 = r3;
        r2 = r15 & 127;
        r15 = r0 >> 3;
        r30 = (r0 & 7) << 3;
        r2 = (r27[r15] & (~(r28 << r30))) | (r2 << r30);
        r27[r15] = r2;
        r27[(((r0 - 7) & r9) + (r9 & 7)) >> 3] = r2;
        r7[r0] = r13;
        r8[r0] = r5[r12];
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x033e, code lost:
    
        r27 = r2;
        r26 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0342, code lost:
    
        r12 = r12 + 1;
        r3 = r26;
        r2 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x034b, code lost:
    
        r2 = r1.findFirstAvailableSlot(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x034f, code lost:
    
        r1._size++;
        r0 = r1.growthLimit;
        r3 = r1.metadata;
        r4 = r2 >> 3;
        r5 = r3[r4];
        r7 = (r2 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0367, code lost:
    
        if (((r5 >> r7) & r28) != r18) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x036a, code lost:
    
        r22 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x036c, code lost:
    
        r1.growthLimit = r0 - r22;
        r0 = r1._capacity;
        r5 = (r5 & (~(r28 << r7))) | (r10 << r7);
        r3[r4] = r5;
        r3[(((r2 - 7) & r0) + (r0 & 7)) >> 3] = r5;
        r0 = ~r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateAreaOffsets() {
        long j;
        Object obj;
        long j2;
        long j3;
        Iterator it;
        HazeArea hazeArea;
        char c;
        int i;
        HazeEffectNode hazeEffectNode = this;
        MutableObjectLongMap mutableObjectLongMap = hazeEffectNode.areaOffsets;
        if (mutableObjectLongMap._size == hazeEffectNode.areas.size()) {
            List<HazeArea> list = hazeEffectNode.areas;
            if (list == null || !list.isEmpty()) {
                for (HazeArea hazeArea2 : list) {
                    long jM438minusMKHz9U = Offset.m438minusMKHz9U(hazeEffectNode.positionOnScreen, hazeArea2.m1541getPositionOnScreenF1C5BW0());
                    if (mutableObjectLongMap.findKeyIndex(hazeArea2) >= 0) {
                        int iFindKeyIndex = mutableObjectLongMap.findKeyIndex(hazeArea2);
                        if (iFindKeyIndex < 0) {
                            throw new NoSuchElementException("There is no key " + hazeArea2 + " in the map");
                        }
                        if (mutableObjectLongMap.values[iFindKeyIndex] != jM438minusMKHz9U) {
                        }
                    }
                }
                return;
            }
            return;
        }
        hazeEffectNode.dirtyTracker |= 8;
        int i2 = 0;
        mutableObjectLongMap._size = 0;
        long[] jArr = mutableObjectLongMap.metadata;
        long j4 = 255;
        char c2 = 7;
        if (jArr != ScatterMapKt.EmptyGroup) {
            ArraysKt.fill$default(jArr, -9187201950435737472L);
            long[] jArr2 = mutableObjectLongMap.metadata;
            int i3 = mutableObjectLongMap._capacity;
            int i4 = i3 >> 3;
            long j5 = 255 << ((i3 & 7) << 3);
            j = -9187201950435737472L;
            jArr2[i4] = (jArr2[i4] & (~j5)) | j5;
        } else {
            j = -9187201950435737472L;
        }
        Object obj2 = null;
        ArraysKt.fill(0, mutableObjectLongMap._capacity, null, mutableObjectLongMap.keys);
        mutableObjectLongMap.growthLimit = ScatterMapKt.loadedCapacity(mutableObjectLongMap._capacity) - mutableObjectLongMap._size;
        Iterator it2 = hazeEffectNode.areas.iterator();
        while (it2.hasNext()) {
            HazeArea hazeArea3 = (HazeArea) it2.next();
            long jM438minusMKHz9U2 = Offset.m438minusMKHz9U(hazeEffectNode.positionOnScreen, hazeArea3.m1541getPositionOnScreenF1C5BW0());
            int i5 = -862048943;
            int iHashCode = hazeArea3.hashCode() * (-862048943);
            int i6 = iHashCode ^ (iHashCode << 16);
            int i7 = i6 >>> 7;
            int i8 = i6 & 127;
            int i9 = mutableObjectLongMap._capacity;
            int i10 = i7 & i9;
            int i11 = i2;
            while (true) {
                long[] jArr3 = mutableObjectLongMap.metadata;
                int i12 = i10 >> 3;
                obj = obj2;
                int i13 = (i10 & 7) << 3;
                int i14 = 1;
                j2 = j4;
                long j6 = (jArr3[i12] >>> i13) | ((jArr3[i12 + 1] << (64 - i13)) & ((-i13) >> 63));
                char c3 = c2;
                j3 = jM438minusMKHz9U2;
                long j7 = i8;
                char c4 = c3;
                long j8 = j6 ^ (j7 * 72340172838076673L);
                long j9 = (j8 - 72340172838076673L) & (~j8) & j;
                while (true) {
                    if (j9 == 0) {
                        break;
                    }
                    int iNumberOfTrailingZeros = (i10 + (Long.numberOfTrailingZeros(j9) >> 3)) & i9;
                    if (Intrinsics.areEqual(mutableObjectLongMap.keys[iNumberOfTrailingZeros], hazeArea3)) {
                        it = it2;
                        hazeArea = hazeArea3;
                        c = c4;
                        i = iNumberOfTrailingZeros;
                        break;
                    }
                    j9 &= j9 - 1;
                }
                i11 += 8;
                i10 = (i10 + i11) & i9;
                obj2 = obj;
                jM438minusMKHz9U2 = j3;
                j4 = j2;
                c2 = c4;
            }
            if (i < 0) {
                i = ~i;
            }
            mutableObjectLongMap.keys[i] = hazeArea;
            mutableObjectLongMap.values[i] = j3;
            hazeEffectNode = this;
            i2 = i11;
            obj2 = obj;
            j4 = j2;
            it2 = it;
            c2 = c;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x02f5 A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:3:0x000b, B:5:0x000f, B:7:0x0022, B:8:0x0029, B:10:0x003b, B:11:0x003e, B:15:0x0046, B:16:0x004c, B:19:0x0054, B:22:0x0069, B:24:0x0071, B:27:0x0077, B:31:0x0083, B:33:0x0087, B:36:0x008d, B:37:0x008f, B:38:0x00a9, B:40:0x00af, B:41:0x00b7, B:43:0x00bd, B:45:0x00f8, B:65:0x014c, B:69:0x0163, B:71:0x016e, B:73:0x0176, B:75:0x017c, B:77:0x0188, B:81:0x019a, B:89:0x01cd, B:91:0x01d8, B:92:0x01e5, B:94:0x01eb, B:96:0x0208, B:98:0x0211, B:102:0x0229, B:103:0x0242, B:105:0x026f, B:108:0x0280, B:112:0x028d, B:122:0x02ff, B:127:0x030c, B:88:0x01c9, B:84:0x01c0, B:115:0x02b3, B:117:0x02b9, B:120:0x02be, B:121:0x02f5, B:48:0x0104, B:61:0x012e, B:62:0x0134, B:64:0x013a, B:51:0x0109, B:53:0x010d, B:56:0x0114, B:57:0x0118, B:59:0x011e, B:44:0x00c8), top: B:133:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateEffect() {
        Lazy lazy;
        List listListOf;
        float f;
        long j;
        Trace.beginSection(DatabaseDao_Impl.AnonymousClass17.truncatedTraceSectionLabel("HazeEffectNode-updateEffect"));
        try {
            if (this.isAttached) {
                HazeStyle hazeStyle = (HazeStyle) HitTestResultKt.currentValueOf(this, HazeStyleKt.LocalHazeStyle);
                hazeStyle.getClass();
                if (!Intrinsics.areEqual(this.compositionLocalStyle, hazeStyle)) {
                    onStyleChanged(this.compositionLocalStyle, hazeStyle);
                    this.compositionLocalStyle = hazeStyle;
                }
                this.windowId = ((View) HitTestResultKt.currentValueOf(this, AndroidCompositionLocals_androidKt.LocalView)).getWindowId();
                Function1 function1 = this.block;
                if (function1 != null) {
                    function1.invoke(this);
                }
                boolean z = this.state != null;
                Iterator it = this.areas.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    lazy = this.areaPreDrawListener$delegate;
                    if (!zHasNext) {
                        break;
                    } else {
                        ((HazeArea) it.next()).preDrawListeners.remove((HazeEffectNode$areaPreDrawListener$2$1) lazy.getValue());
                    }
                }
                if (z) {
                    TraversableNode traversableNodeFindNearestAncestor = HitTestResultKt.findNearestAncestor(this);
                    HazeSourceNode hazeSourceNode = traversableNodeFindNearestAncestor instanceof HazeSourceNode ? (HazeSourceNode) traversableNodeFindNearestAncestor : null;
                    if (hazeSourceNode == null || !Intrinsics.areEqual(hazeSourceNode.state, this.state)) {
                        hazeSourceNode = null;
                    }
                    HazeState hazeState = this.state;
                    Object obj = hazeState != null ? hazeState._areas : null;
                    if (obj == null) {
                        obj = EmptyList.INSTANCE;
                    }
                    FilteringSequence filteringSequence = new FilteringSequence(new LinesSequence((byte) 2, obj), true, new HazeEffectNode$$ExternalSyntheticLambda3(this, hazeSourceNode));
                    ArrayList arrayList = new ArrayList();
                    FilteringSequence.AnonymousClass1 anonymousClass1 = new FilteringSequence.AnonymousClass1(filteringSequence);
                    while (anonymousClass1.hasNext()) {
                        arrayList.add(anonymousClass1.next());
                    }
                    int size = arrayList.size();
                    listListOf = arrayList;
                    if (size > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new ColorCutQuantizer.AnonymousClass1((byte) 18));
                        listListOf = arrayList;
                    }
                } else {
                    getContentDrawArea().size$delegate.setValue(new Size(this.size));
                    getContentDrawArea().positionOnScreen$delegate.setValue(new Offset(this.positionOnScreen));
                    getContentDrawArea().windowId = this.windowId;
                    listListOf = CollectionsKt__IterablesKt.listOf(getContentDrawArea());
                }
                setAreas$haze_release(listListOf);
                if (HazeEffectNodeKt.resolveBlurEnabled(this)) {
                    if (Build.VERSION.SDK_INT >= 32) {
                        List list = this.areas;
                        if (list == null || !list.isEmpty()) {
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                if (!Intrinsics.areEqual(((HazeArea) it2.next()).windowId, this.windowId)) {
                                }
                            }
                        }
                    }
                    Iterator it3 = this.areas.iterator();
                    while (it3.hasNext()) {
                        ((HazeArea) it3.next()).preDrawListeners.add((HazeEffectNode$areaPreDrawListener$2$1) lazy.getValue());
                    }
                }
                updateAreaOffsets();
                Density density = (Density) HitTestResultKt.currentValueOf(this, CompositionLocalsKt.LocalDensity);
                float fResolveBlurRadius = HazeEffectNodeKt.resolveBlurRadius(this);
                if (Float.isNaN(fResolveBlurRadius)) {
                    fResolveBlurRadius = CropImageView.DEFAULT_ASPECT_RATIO;
                }
                float fMo81toPx0680j_4 = density.mo81toPx0680j_4(fResolveBlurRadius);
                if (z && !this.areas.isEmpty() && this.size != 9205357640488583168L && (this.positionOnScreen & 9223372034707292159L) != 9205357640488583168L) {
                    Density density2 = HitTestResultKt.requireLayoutNode(this).density;
                    float fResolveBlurRadius2 = HazeEffectNodeKt.resolveBlurRadius(this);
                    if (Float.isNaN(fResolveBlurRadius2)) {
                        fResolveBlurRadius2 = CropImageView.DEFAULT_ASPECT_RATIO;
                    }
                    float fMo81toPx0680j_42 = density2.mo81toPx0680j_4(fResolveBlurRadius2);
                    Rect rectM896Recttz77jQw = IntMath.m896Recttz77jQw(this.positionOnScreen, this.size);
                    Rect rect = new Rect(rectM896Recttz77jQw.left - fMo81toPx0680j_42, rectM896Recttz77jQw.top - fMo81toPx0680j_42, rectM896Recttz77jQw.right + fMo81toPx0680j_42, rectM896Recttz77jQw.bottom + fMo81toPx0680j_42);
                    long j2 = this.backgroundColor;
                    if (j2 == 16) {
                        j2 = this.style.backgroundColor;
                    }
                    if (j2 == 16) {
                        j2 = this.compositionLocalStyle.backgroundColor;
                    }
                    if (Color.m481getAlphaimpl(j2) <= 0.9f) {
                        float fMax = Float.NEGATIVE_INFINITY;
                        float fMin = Float.POSITIVE_INFINITY;
                        float fMin2 = Float.POSITIVE_INFINITY;
                        float fMax2 = Float.NEGATIVE_INFINITY;
                        for (HazeArea hazeArea : this.areas) {
                            Rect rectM896Recttz77jQw2 = (((Size) hazeArea.size$delegate.getValue()).packedValue == 9205357640488583168L || (hazeArea.m1541getPositionOnScreenF1C5BW0() & 9223372034707292159L) == 9205357640488583168L) ? null : IntMath.m896Recttz77jQw(hazeArea.m1541getPositionOnScreenF1C5BW0(), ((Size) hazeArea.size$delegate.getValue()).packedValue);
                            if (rectM896Recttz77jQw2 != null) {
                                fMin = Math.min(fMin, rectM896Recttz77jQw2.left);
                                fMin2 = Math.min(fMin2, rectM896Recttz77jQw2.top);
                                fMax = Math.max(fMax, rectM896Recttz77jQw2.right);
                                fMax2 = Math.max(fMax2, rectM896Recttz77jQw2.bottom);
                            }
                        }
                        f = CropImageView.DEFAULT_ASPECT_RATIO;
                        j = 4294967295L;
                        rect = new Rect(Math.max(rect.left, fMin), Math.max(rect.top, fMin2), Math.min(rect.right, fMax), Math.min(rect.bottom, fMax2));
                    } else {
                        f = CropImageView.DEFAULT_ASPECT_RATIO;
                        j = 4294967295L;
                    }
                    Rect rectIntersect = rect.intersect(this.rootBoundsOnScreen);
                    float f2 = rectIntersect.right - rectIntersect.left;
                    if (f2 < f) {
                        f2 = f;
                    }
                    m1543setLayerSizeuvyYCjk$haze_release((Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(rectIntersect.bottom - rectIntersect.top < f ? f : r3) & j));
                    m1542setLayerOffsetk4lQ0M$haze_release(Offset.m438minusMKHz9U(this.positionOnScreen, rectIntersect.m445getTopLeftF1C5BW0()));
                } else if (!z) {
                    if (this.size == 9205357640488583168L || this.blurredEdgeTreatment != null) {
                        m1543setLayerSizeuvyYCjk$haze_release(this.size);
                        m1542setLayerOffsetk4lQ0M$haze_release(0L);
                    } else {
                        float f3 = 2.0f * fMo81toPx0680j_4;
                        m1543setLayerSizeuvyYCjk$haze_release((Float.floatToRawIntBits(Float.intBitsToFloat((int) (r1 >> 32)) + f3) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.size & 4294967295L)) + f3) & 4294967295L));
                        m1542setLayerOffsetk4lQ0M$haze_release((Float.floatToRawIntBits(fMo81toPx0680j_4) << 32) | (Float.floatToRawIntBits(fMo81toPx0680j_4) & 4294967295L));
                    }
                }
                if ((this.dirtyTracker & 2097151) != 0) {
                    HitTestResultKt.invalidateDraw(this);
                }
            }
        } finally {
            Trace.endSection();
        }
    }
}
