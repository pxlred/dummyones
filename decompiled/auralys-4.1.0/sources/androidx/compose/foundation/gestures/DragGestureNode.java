package androidx.compose.foundation.gestures;

import androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect;
import androidx.compose.foundation.GestureNode;
import androidx.compose.foundation.ScrollState$$ExternalSyntheticLambda0;
import androidx.compose.foundation.gestures.DragDetectionState$AwaitDown;
import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.foundation.gestures.IndirectPointerInputDragCycleDetector;
import androidx.compose.foundation.gestures.IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown;
import androidx.compose.foundation.interaction.DragInteraction$Cancel;
import androidx.compose.foundation.interaction.DragInteraction$Start;
import androidx.compose.foundation.interaction.DragInteraction$Stop;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.material3.BottomSheetKt$$ExternalSyntheticLambda13;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.indirect.IndirectPointerEventPrimaryDirectionalMotionAxis;
import androidx.compose.ui.input.indirect.IndirectPointerInputChange;
import androidx.compose.ui.input.indirect.IndirectPointerInputModifierNode;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.layout.RulerKt;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.HitTestResultKt;
import androidx.compose.ui.node.PointerInputModifierNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.datastore.core.SimpleActor$offer$2;
import androidx.navigation.compose.NavHostKt$NavHost$29$1;
import coil3.util.UtilsKt;
import com.metrolist.innertubex.InnerTube$feedback$2;
import dagger.hilt.EntryPoints;
import io.ktor.http.CodecsKt$$ExternalSyntheticLambda0;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.math.MathKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.Channel;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.http1.HeadersReader;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class DragGestureNode extends DelegatingNode implements PointerInputModifierNode, IndirectPointerInputModifierNode, CompositionLocalConsumerModifierNode, DraggableGestureConnection {
    public DragDetectionState$AwaitDown _awaitDownState;
    public DragDetectionState$AwaitGesturePickup _awaitGesturePickupState;
    public DragDetectionState$AwaitTouchSlop _awaitTouchSlopState;
    public DragDetectionState$Dragging _draggingState;
    public Function1 canDrag;
    public BufferedChannel channel;
    public ScrollableKt currentDragState;
    public DragInteraction$Start dragInteraction;
    public boolean enabled;
    public IndirectPointerInputDragCycleDetector indirectPointerInputDragCycleDetector;
    public GestureNode indirectTouchGestureNode;
    public MutableInteractionSourceImpl interactionSource;
    public boolean isListeningForEvents;
    public boolean isListeningForPointerInputEvents;
    public Orientation orientation;
    public GestureNode pointerInputGestureNode;
    public HeadersReader touchSlopDetector;
    public VelocityTracker velocityTracker;
    public long dragAccumulator = 0;
    public long rootOffset = 0;
    public long previousRootPositionOnScreen = 9205357640488583168L;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DragDetectionState$AwaitDown.AwaitTouchSlop.values().length];
            try {
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.compose.foundation.gestures.DragGestureNode$processDragCancel$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DragGestureNode.this.processDragCancel(this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.compose.foundation.gestures.DragGestureNode$processDragStart$1, reason: invalid class name and case insensitive filesystem */
    public final class C00191 extends ContinuationImpl {
        public DragEvent.DragStarted L$0;
        public DragInteraction$Start L$1;
        public int label;
        public /* synthetic */ Object result;

        public C00191(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DragGestureNode.this.processDragStart(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.compose.foundation.gestures.DragGestureNode$processDragStop$1, reason: invalid class name and case insensitive filesystem */
    public final class C00201 extends ContinuationImpl {
        public DragEvent.DragStopped L$0;
        public int label;
        public /* synthetic */ Object result;

        public C00201(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DragGestureNode.this.processDragStop(null, this);
        }
    }

    public DragGestureNode(Function1 function1, boolean z, MutableInteractionSourceImpl mutableInteractionSourceImpl, Orientation orientation) {
        this.orientation = orientation;
        this.canDrag = function1;
        this.enabled = z;
        this.interactionSource = mutableInteractionSourceImpl;
    }

    /* renamed from: moveToAwaitTouchSlopState-aWI9W7U$default, reason: not valid java name */
    public static void m63moveToAwaitTouchSlopStateaWI9W7U$default(DragGestureNode dragGestureNode, PointerInputChange pointerInputChange, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        DragDetectionState$AwaitTouchSlop dragDetectionState$AwaitTouchSlop = dragGestureNode._awaitTouchSlopState;
        if (dragDetectionState$AwaitTouchSlop == null) {
            dragDetectionState$AwaitTouchSlop = new DragDetectionState$AwaitTouchSlop();
            dragDetectionState$AwaitTouchSlop.initialDown = null;
            dragDetectionState$AwaitTouchSlop.pointerId = Long.MAX_VALUE;
            dragDetectionState$AwaitTouchSlop.verifyConsumptionInFinalPass = false;
            dragGestureNode._awaitTouchSlopState = dragDetectionState$AwaitTouchSlop;
        }
        dragDetectionState$AwaitTouchSlop.initialDown = pointerInputChange;
        dragDetectionState$AwaitTouchSlop.pointerId = j;
        HeadersReader headersReader = dragGestureNode.touchSlopDetector;
        Orientation orientation = dragGestureNode.orientation;
        if (headersReader == null) {
            dragGestureNode.touchSlopDetector = new HeadersReader(orientation);
        } else {
            headersReader.source = orientation;
            headersReader.headerLimit = j2;
        }
        dragDetectionState$AwaitTouchSlop.verifyConsumptionInFinalPass = false;
        dragGestureNode.currentDragState = dragDetectionState$AwaitTouchSlop;
    }

    public final void disposeInteractionSource$1() {
        DragInteraction$Start dragInteraction$Start = this.dragInteraction;
        if (dragInteraction$Start != null) {
            MutableInteractionSourceImpl mutableInteractionSourceImpl = this.interactionSource;
            if (mutableInteractionSourceImpl != null) {
                mutableInteractionSourceImpl.tryEmit(new DragInteraction$Cancel(dragInteraction$Start));
            }
            this.dragInteraction = null;
        }
    }

    public abstract Object drag$1(InnerTube$feedback$2 innerTube$feedback$2, NavHostKt$NavHost$29$1 navHostKt$NavHost$29$1);

    @Override // androidx.compose.foundation.GestureConnection
    /* renamed from: getGestureState-7meUWtM */
    public final String mo22getGestureState7meUWtM() {
        if (!this.enabled) {
            return "idle";
        }
        ScrollableKt scrollableKt = this.currentDragState;
        return scrollableKt instanceof DragDetectionState$AwaitDown ? ((DragDetectionState$AwaitDown) scrollableKt).hasSeenInitialEvent ? "waiting" : "idle" : ((scrollableKt instanceof DragDetectionState$AwaitTouchSlop) || (scrollableKt instanceof DragDetectionState$AwaitGesturePickup)) ? "waiting" : scrollableKt instanceof DragDetectionState$Dragging ? "recognized" : "idle";
    }

    @Override // androidx.compose.foundation.gestures.DraggableGestureConnection
    public final Orientation getOrientation() {
        return this.orientation;
    }

    public final void moveToAwaitDownState() {
        this.dragAccumulator = 0L;
        DragDetectionState$AwaitDown dragDetectionState$AwaitDown = this._awaitDownState;
        DragDetectionState$AwaitDown.AwaitTouchSlop awaitTouchSlop = DragDetectionState$AwaitDown.AwaitTouchSlop.NotInitialized;
        if (dragDetectionState$AwaitDown == null) {
            dragDetectionState$AwaitDown = new DragDetectionState$AwaitDown();
            dragDetectionState$AwaitDown.awaitTouchSlop = awaitTouchSlop;
            dragDetectionState$AwaitDown.consumedOnInitial = false;
            dragDetectionState$AwaitDown.hasSeenInitialEvent = false;
            this._awaitDownState = dragDetectionState$AwaitDown;
        }
        dragDetectionState$AwaitDown.awaitTouchSlop = awaitTouchSlop;
        dragDetectionState$AwaitDown.consumedOnInitial = false;
        dragDetectionState$AwaitDown.hasSeenInitialEvent = false;
        this.currentDragState = dragDetectionState$AwaitDown;
    }

    /* renamed from: moveToAwaitGesturePickupState-rnUCldI, reason: not valid java name */
    public final void m64moveToAwaitGesturePickupStaternUCldI(PointerInputChange pointerInputChange, long j, HeadersReader headersReader) {
        DragDetectionState$AwaitGesturePickup dragDetectionState$AwaitGesturePickup = this._awaitGesturePickupState;
        if (dragDetectionState$AwaitGesturePickup == null) {
            dragDetectionState$AwaitGesturePickup = new DragDetectionState$AwaitGesturePickup();
            dragDetectionState$AwaitGesturePickup.initialDown = null;
            dragDetectionState$AwaitGesturePickup.pointerId = Long.MAX_VALUE;
            this._awaitGesturePickupState = dragDetectionState$AwaitGesturePickup;
        }
        dragDetectionState$AwaitGesturePickup.initialDown = pointerInputChange;
        dragDetectionState$AwaitGesturePickup.pointerId = j;
        headersReader.headerLimit = 0L;
        this.currentDragState = dragDetectionState$AwaitGesturePickup;
    }

    @Override // androidx.compose.ui.input.indirect.IndirectPointerInputModifierNode
    public final void onCancelIndirectPointerInput() {
        IndirectPointerInputDragCycleDetector indirectPointerInputDragCycleDetector = this.indirectPointerInputDragCycleDetector;
        if (indirectPointerInputDragCycleDetector != null) {
            indirectPointerInputDragCycleDetector.moveToAwaitDownState$1();
            DragGestureNode dragGestureNode = indirectPointerInputDragCycleDetector.node;
            if (dragGestureNode.isListeningForEvents) {
                dragGestureNode.onDragEvent(DragEvent.DragCancelled.INSTANCE);
            }
            indirectPointerInputDragCycleDetector.velocityTracker = null;
        }
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void onCancelPointerInput() {
        if (this.isListeningForPointerInputEvents) {
            moveToAwaitDownState();
            if (this.isListeningForEvents) {
                requireChannel().mo1712trySendJP2dKIU(DragEvent.DragCancelled.INSTANCE);
            }
            this.velocityTracker = null;
        }
        this.isListeningForPointerInputEvents = false;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        this.isListeningForEvents = false;
        disposeInteractionSource$1();
        this.rootOffset = 0L;
        GestureNode gestureNode = this.indirectTouchGestureNode;
        if (gestureNode != null) {
            undelegate(gestureNode);
        }
        GestureNode gestureNode2 = this.pointerInputGestureNode;
        if (gestureNode2 != null) {
            undelegate(gestureNode2);
        }
        this.indirectTouchGestureNode = null;
        this.pointerInputGestureNode = null;
    }

    public final void onDragEvent(DragEvent dragEvent) {
        if ((dragEvent instanceof DragEvent.DragStarted) && !this.isListeningForEvents) {
            this.isListeningForEvents = true;
            startListeningForEvents();
        }
        requireChannel().mo1712trySendJP2dKIU(dragEvent);
    }

    public void onDragStopped(DragEvent.DragStopped dragStopped) {
        if (this.isAttached) {
            AwaitKt.launch$default(getCoroutineScope(), null, null, new SimpleActor$offer$2(this, dragStopped, null, (byte) 2), 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r18v0, types: [androidx.compose.foundation.gestures.DragGestureNode, androidx.compose.ui.node.DelegatingNode] */
    /* JADX WARN: Type inference failed for: r7v20, types: [java.lang.Object] */
    @Override // androidx.compose.ui.input.indirect.IndirectPointerInputModifierNode
    public final void onIndirectPointerEvent(StatusLine statusLine, PointerEventPass pointerEventPass) {
        Object obj;
        IndirectPointerInputChange indirectPointerInputChange;
        boolean z;
        Object obj2;
        IndirectPointerInputChange indirectPointerInputChange2;
        IndirectPointerInputChange indirectPointerInputChange3;
        int i = statusLine.code;
        ArrayList arrayList = (ArrayList) statusLine.protocol;
        if (this.enabled) {
            IndirectPointerInputDragCycleDetector indirectPointerInputDragCycleDetector = this.indirectPointerInputDragCycleDetector;
            if (indirectPointerInputDragCycleDetector == null) {
                indirectPointerInputDragCycleDetector = new IndirectPointerInputDragCycleDetector(this);
                this.indirectPointerInputDragCycleDetector = indirectPointerInputDragCycleDetector;
            }
            if (this.indirectTouchGestureNode == null) {
                GestureNode gestureNode = new GestureNode(indirectPointerInputDragCycleDetector);
                delegate(gestureNode);
                this.indirectTouchGestureNode = gestureNode;
            }
            IndirectPointerInputDragCycleDetector indirectPointerInputDragCycleDetector2 = this.indirectPointerInputDragCycleDetector;
            if (indirectPointerInputDragCycleDetector2 != null) {
                DragGestureNode dragGestureNode = indirectPointerInputDragCycleDetector2.node;
                ScrollableKt scrollableKt = indirectPointerInputDragCycleDetector2.currentDragState;
                ScrollableKt scrollableKt2 = scrollableKt;
                if (scrollableKt == null) {
                    IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown = indirectPointerInputDragCycleDetector2._awaitDownState;
                    IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown2 = indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown;
                    if (indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown == null) {
                        IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown3 = new IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown();
                        indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown3.awaitTouchSlop = IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown.AwaitTouchSlop.NotInitialized;
                        indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown3.consumedOnInitial = false;
                        indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown3.hasSeenInitialEvent = false;
                        indirectPointerInputDragCycleDetector2._awaitDownState = indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown3;
                        indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown2 = indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown3;
                    }
                    indirectPointerInputDragCycleDetector2.currentDragState = indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown2;
                    scrollableKt2 = indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown2;
                }
                boolean z2 = scrollableKt2 instanceof IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown;
                PointerEventPass pointerEventPass2 = PointerEventPass.Initial;
                PointerEventPass pointerEventPass3 = PointerEventPass.Main;
                if (z2) {
                    IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown4 = (IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown) scrollableKt2;
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        IndirectPointerInputChange indirectPointerInputChange4 = (IndirectPointerInputChange) arrayList.get(i2);
                        if (indirectPointerInputChange4.previousPressed || !indirectPointerInputChange4.pressed) {
                            return;
                        }
                    }
                    IndirectPointerInputChange indirectPointerInputChange5 = (IndirectPointerInputChange) CollectionsKt.first((List) arrayList);
                    int i3 = IndirectPointerInputDragCycleDetector.WhenMappings.$EnumSwitchMapping$0[indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown4.awaitTouchSlop.ordinal()];
                    IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown.AwaitTouchSlop awaitTouchSlop = IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown.AwaitTouchSlop.No;
                    IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown.AwaitTouchSlop awaitTouchSlop2 = IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown.AwaitTouchSlop.Yes;
                    IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown.AwaitTouchSlop awaitTouchSlop3 = i3 == 1 ? !dragGestureNode.startDragImmediately() ? awaitTouchSlop2 : awaitTouchSlop : indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown4.awaitTouchSlop;
                    indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown4.awaitTouchSlop = awaitTouchSlop3;
                    if (pointerEventPass == pointerEventPass2) {
                        if (awaitTouchSlop3 == awaitTouchSlop) {
                            indirectPointerInputChange5.isConsumed = true;
                            indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown4.consumedOnInitial = true;
                        }
                        indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown4.hasSeenInitialEvent = true;
                    }
                    if (pointerEventPass == pointerEventPass3) {
                        if (awaitTouchSlop3 == awaitTouchSlop2) {
                            IndirectPointerInputDragCycleDetector.m69moveToAwaitTouchSlopStateaWI9W7U$default(indirectPointerInputDragCycleDetector2, indirectPointerInputChange5, indirectPointerInputChange5.id, 0L, 12);
                            return;
                        }
                        if (indirectPointerInputDragCycleDetector$DragDetectionState$AwaitDown4.consumedOnInitial) {
                            indirectPointerInputDragCycleDetector2.m72sendDragStart3f7A7Is(indirectPointerInputChange5, indirectPointerInputChange5, new IndirectPointerEventPrimaryDirectionalMotionAxis(i), 0L);
                            indirectPointerInputDragCycleDetector2.m71sendDragEventEu1f8Dk(indirectPointerInputChange5, new IndirectPointerEventPrimaryDirectionalMotionAxis(i), 0L);
                            long j = indirectPointerInputChange5.id;
                            IndirectPointerInputDragCycleDetector$DragDetectionState$Dragging indirectPointerInputDragCycleDetector$DragDetectionState$Dragging = indirectPointerInputDragCycleDetector2._draggingState;
                            if (indirectPointerInputDragCycleDetector$DragDetectionState$Dragging == null) {
                                indirectPointerInputDragCycleDetector$DragDetectionState$Dragging = new IndirectPointerInputDragCycleDetector$DragDetectionState$Dragging();
                                indirectPointerInputDragCycleDetector$DragDetectionState$Dragging.pointerId = Long.MAX_VALUE;
                                indirectPointerInputDragCycleDetector2._draggingState = indirectPointerInputDragCycleDetector$DragDetectionState$Dragging;
                            }
                            indirectPointerInputDragCycleDetector$DragDetectionState$Dragging.pointerId = j;
                            indirectPointerInputDragCycleDetector2.currentDragState = indirectPointerInputDragCycleDetector$DragDetectionState$Dragging;
                            return;
                        }
                        return;
                    }
                    return;
                }
                boolean z3 = scrollableKt2 instanceof IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitTouchSlop;
                PointerEventPass pointerEventPass4 = PointerEventPass.Final;
                if (!z3) {
                    if (scrollableKt2 instanceof IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitGesturePickup) {
                        IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitGesturePickup indirectPointerInputDragCycleDetector$DragDetectionState$AwaitGesturePickup = (IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitGesturePickup) scrollableKt2;
                        if (pointerEventPass != pointerEventPass4) {
                            return;
                        }
                        int size2 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size2) {
                                z = true;
                                break;
                            } else {
                                if (((IndirectPointerInputChange) arrayList.get(i4)).isConsumed) {
                                    z = false;
                                    break;
                                }
                                i4++;
                            }
                        }
                        int size3 = arrayList.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 >= size3) {
                                break;
                            }
                            if (!((IndirectPointerInputChange) arrayList.get(i5)).pressed) {
                                i5++;
                            } else if (!arrayList.isEmpty()) {
                                if (z) {
                                    long jM96primaryAxisPosition_bfSUIo = ScrollableKt.m96primaryAxisPosition_bfSUIo((IndirectPointerInputChange) CollectionsKt.first((List) arrayList), dragGestureNode.orientation, new IndirectPointerEventPrimaryDirectionalMotionAxis(i));
                                    IndirectPointerInputChange indirectPointerInputChange6 = indirectPointerInputDragCycleDetector$DragDetectionState$AwaitGesturePickup.initialDown;
                                    indirectPointerInputChange6.getClass();
                                    long jM438minusMKHz9U = Offset.m438minusMKHz9U(jM96primaryAxisPosition_bfSUIo, ScrollableKt.m96primaryAxisPosition_bfSUIo(indirectPointerInputChange6, dragGestureNode.orientation, new IndirectPointerEventPrimaryDirectionalMotionAxis(i)));
                                    IndirectPointerInputChange indirectPointerInputChange7 = indirectPointerInputDragCycleDetector$DragDetectionState$AwaitGesturePickup.initialDown;
                                    if (indirectPointerInputChange7 != null) {
                                        IndirectPointerInputDragCycleDetector.m69moveToAwaitTouchSlopStateaWI9W7U$default(indirectPointerInputDragCycleDetector2, indirectPointerInputChange7, indirectPointerInputDragCycleDetector$DragDetectionState$AwaitGesturePickup.pointerId, jM438minusMKHz9U, 8);
                                        return;
                                    } else {
                                        _UtilJvmKt$$ExternalSyntheticLambda0.m$1("AwaitGesturePickup.initialDown was not initialized.");
                                        return;
                                    }
                                }
                                return;
                            }
                        }
                        indirectPointerInputDragCycleDetector2.moveToAwaitDownState$1();
                        return;
                    }
                    if (!(scrollableKt2 instanceof IndirectPointerInputDragCycleDetector$DragDetectionState$Dragging)) {
                        PathKt$$ExternalSyntheticBUOutline0.m$1();
                        return;
                    }
                    IndirectPointerInputDragCycleDetector$DragDetectionState$Dragging indirectPointerInputDragCycleDetector$DragDetectionState$Dragging2 = (IndirectPointerInputDragCycleDetector$DragDetectionState$Dragging) scrollableKt2;
                    if (pointerEventPass != pointerEventPass3) {
                        return;
                    }
                    long j2 = indirectPointerInputDragCycleDetector$DragDetectionState$Dragging2.pointerId;
                    int size4 = arrayList.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= size4) {
                            obj = null;
                            break;
                        }
                        obj = arrayList.get(i6);
                        if (PointerId.m590equalsimpl0(((IndirectPointerInputChange) obj).id, j2)) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                    IndirectPointerInputChange indirectPointerInputChange8 = (IndirectPointerInputChange) obj;
                    if (indirectPointerInputChange8 == null) {
                        return;
                    }
                    boolean z4 = indirectPointerInputChange8.pressed;
                    boolean z5 = indirectPointerInputChange8.previousPressed;
                    DragEvent.DragCancelled dragCancelled = DragEvent.DragCancelled.INSTANCE;
                    if (!z5 || z4) {
                        if (indirectPointerInputChange8.isConsumed) {
                            dragGestureNode.onDragEvent(dragCancelled);
                            return;
                        } else {
                            indirectPointerInputDragCycleDetector2.m71sendDragEventEu1f8Dk(indirectPointerInputChange8, new IndirectPointerEventPrimaryDirectionalMotionAxis(i), ScrollableKt.m95positionChangeInternalwfG_k4k(indirectPointerInputChange8, dragGestureNode.orientation, new IndirectPointerEventPrimaryDirectionalMotionAxis(i), false));
                            indirectPointerInputChange8.isConsumed = true;
                            return;
                        }
                    }
                    int size5 = arrayList.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size5) {
                            indirectPointerInputChange = null;
                            break;
                        }
                        ?? r10 = arrayList.get(i7);
                        if (((IndirectPointerInputChange) r10).pressed) {
                            indirectPointerInputChange = r10;
                            break;
                        }
                        i7++;
                    }
                    IndirectPointerInputChange indirectPointerInputChange9 = indirectPointerInputChange;
                    if (indirectPointerInputChange9 != null) {
                        indirectPointerInputDragCycleDetector$DragDetectionState$Dragging2.pointerId = indirectPointerInputChange9.id;
                        return;
                    }
                    if (indirectPointerInputChange8.isConsumed || !z5 || z4) {
                        dragGestureNode.onDragEvent(dragCancelled);
                    } else {
                        indirectPointerInputDragCycleDetector2.requireVelocityTracker$1().m594addPositionUv8p0NA(indirectPointerInputChange8.uptimeMillis, Offset.m439plusMKHz9U(ScrollableKt.m96primaryAxisPosition_bfSUIo(indirectPointerInputChange8, dragGestureNode.orientation, new IndirectPointerEventPrimaryDirectionalMotionAxis(i)), indirectPointerInputDragCycleDetector2.rootOffset));
                        float maximumFlingVelocity = ((ViewConfiguration) HitTestResultKt.currentValueOf(dragGestureNode, CompositionLocalsKt.LocalViewConfiguration)).getMaximumFlingVelocity();
                        long jM596calculateVelocityAH228Gc = indirectPointerInputDragCycleDetector2.requireVelocityTracker$1().m596calculateVelocityAH228Gc(MathKt.Velocity(maximumFlingVelocity, maximumFlingVelocity));
                        indirectPointerInputDragCycleDetector2.requireVelocityTracker$1().resetTracking();
                        dragGestureNode.onDragEvent(new DragEvent.DragStopped(DraggableKt.m68toValidVelocityTH1AsA0(jM596calculateVelocityAH228Gc), true));
                    }
                    indirectPointerInputDragCycleDetector2.moveToAwaitDownState$1();
                    return;
                }
                IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitTouchSlop indirectPointerInputDragCycleDetector$DragDetectionState$AwaitTouchSlop = (IndirectPointerInputDragCycleDetector$DragDetectionState$AwaitTouchSlop) scrollableKt2;
                if (pointerEventPass == pointerEventPass2) {
                    return;
                }
                int size6 = arrayList.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size6) {
                        obj2 = null;
                        break;
                    }
                    obj2 = arrayList.get(i8);
                    if (PointerId.m590equalsimpl0(((IndirectPointerInputChange) obj2).id, indirectPointerInputDragCycleDetector$DragDetectionState$AwaitTouchSlop.pointerId)) {
                        break;
                    } else {
                        i8++;
                    }
                }
                IndirectPointerInputChange indirectPointerInputChange10 = (IndirectPointerInputChange) obj2;
                if (indirectPointerInputChange10 == null) {
                    int size7 = arrayList.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size7) {
                            indirectPointerInputChange3 = 0;
                            break;
                        }
                        indirectPointerInputChange3 = arrayList.get(i9);
                        if (((IndirectPointerInputChange) indirectPointerInputChange3).pressed) {
                            break;
                        } else {
                            i9++;
                        }
                    }
                    indirectPointerInputChange10 = indirectPointerInputChange3;
                    if (indirectPointerInputChange10 == null) {
                        indirectPointerInputDragCycleDetector2.moveToAwaitDownState$1();
                        return;
                    }
                    indirectPointerInputDragCycleDetector$DragDetectionState$AwaitTouchSlop.pointerId = indirectPointerInputChange10.id;
                }
                IndirectPointerInputChange indirectPointerInputChange11 = indirectPointerInputChange10;
                if (pointerEventPass == pointerEventPass3) {
                    if (indirectPointerInputChange11.isConsumed) {
                        IndirectPointerInputChange indirectPointerInputChange12 = indirectPointerInputDragCycleDetector$DragDetectionState$AwaitTouchSlop.initialDown;
                        if (indirectPointerInputChange12 == null) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$1("AwaitTouchSlop.initialDown was not initialized");
                            return;
                        }
                        long j3 = indirectPointerInputDragCycleDetector$DragDetectionState$AwaitTouchSlop.pointerId;
                        HeadersReader headersReader = indirectPointerInputDragCycleDetector2.touchSlopDetector;
                        if (headersReader == null) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$1("AwaitTouchSlop.touchSlopDetector was not initialized");
                            return;
                        }
                        indirectPointerInputDragCycleDetector2.m70moveToAwaitGesturePickupStaternUCldI(indirectPointerInputChange12, j3, headersReader);
                    } else if (!indirectPointerInputChange11.previousPressed || indirectPointerInputChange11.pressed) {
                        float touchSlop = ((ViewConfiguration) HitTestResultKt.currentValueOf(dragGestureNode, CompositionLocalsKt.LocalViewConfiguration)).getTouchSlop();
                        HeadersReader headersReader2 = indirectPointerInputDragCycleDetector2.touchSlopDetector;
                        if (headersReader2 == null) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Touch slop detector not initialized.");
                            return;
                        }
                        long jM1911getPostSlopOffsetqto3Fdw$default = HeadersReader.m1911getPostSlopOffsetqto3Fdw$default(headersReader2, ScrollableKt.m95positionChangeInternalwfG_k4k(indirectPointerInputChange11, dragGestureNode.orientation, new IndirectPointerEventPrimaryDirectionalMotionAxis(i), true), touchSlop);
                        if ((9223372034707292159L & jM1911getPostSlopOffsetqto3Fdw$default) != 9205357640488583168L) {
                            indirectPointerInputChange11.isConsumed = true;
                            IndirectPointerInputChange indirectPointerInputChange13 = indirectPointerInputDragCycleDetector$DragDetectionState$AwaitTouchSlop.initialDown;
                            indirectPointerInputChange13.getClass();
                            indirectPointerInputDragCycleDetector2 = indirectPointerInputDragCycleDetector2;
                            indirectPointerInputDragCycleDetector2.m72sendDragStart3f7A7Is(indirectPointerInputChange13, indirectPointerInputChange11, new IndirectPointerEventPrimaryDirectionalMotionAxis(i), jM1911getPostSlopOffsetqto3Fdw$default);
                            indirectPointerInputDragCycleDetector2.m71sendDragEventEu1f8Dk(indirectPointerInputChange11, new IndirectPointerEventPrimaryDirectionalMotionAxis(i), jM1911getPostSlopOffsetqto3Fdw$default);
                            long j4 = indirectPointerInputChange11.id;
                            IndirectPointerInputDragCycleDetector$DragDetectionState$Dragging indirectPointerInputDragCycleDetector$DragDetectionState$Dragging3 = indirectPointerInputDragCycleDetector2._draggingState;
                            if (indirectPointerInputDragCycleDetector$DragDetectionState$Dragging3 == null) {
                                indirectPointerInputDragCycleDetector$DragDetectionState$Dragging3 = new IndirectPointerInputDragCycleDetector$DragDetectionState$Dragging();
                                indirectPointerInputDragCycleDetector$DragDetectionState$Dragging3.pointerId = Long.MAX_VALUE;
                                indirectPointerInputDragCycleDetector2._draggingState = indirectPointerInputDragCycleDetector$DragDetectionState$Dragging3;
                            }
                            indirectPointerInputDragCycleDetector$DragDetectionState$Dragging3.pointerId = j4;
                            indirectPointerInputDragCycleDetector2.currentDragState = indirectPointerInputDragCycleDetector$DragDetectionState$Dragging3;
                        } else {
                            indirectPointerInputDragCycleDetector2 = indirectPointerInputDragCycleDetector2;
                            indirectPointerInputDragCycleDetector$DragDetectionState$AwaitTouchSlop.verifyConsumptionInFinalPass = true;
                        }
                    } else {
                        int size8 = arrayList.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 >= size8) {
                                indirectPointerInputChange2 = null;
                                break;
                            }
                            ?? r7 = arrayList.get(i10);
                            if (((IndirectPointerInputChange) r7).pressed) {
                                indirectPointerInputChange2 = r7;
                                break;
                            }
                            i10++;
                        }
                        IndirectPointerInputChange indirectPointerInputChange14 = indirectPointerInputChange2;
                        if (indirectPointerInputChange14 == null) {
                            indirectPointerInputDragCycleDetector2.moveToAwaitDownState$1();
                        } else {
                            indirectPointerInputDragCycleDetector$DragDetectionState$AwaitTouchSlop.pointerId = indirectPointerInputChange14.id;
                        }
                    }
                }
                if (pointerEventPass == pointerEventPass4 && indirectPointerInputDragCycleDetector$DragDetectionState$AwaitTouchSlop.verifyConsumptionInFinalPass) {
                    if (!indirectPointerInputChange11.isConsumed) {
                        indirectPointerInputDragCycleDetector$DragDetectionState$AwaitTouchSlop.verifyConsumptionInFinalPass = false;
                        return;
                    }
                    IndirectPointerInputChange indirectPointerInputChange15 = indirectPointerInputDragCycleDetector$DragDetectionState$AwaitTouchSlop.initialDown;
                    if (indirectPointerInputChange15 == null) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$1("AwaitTouchSlop.initialDown was not initialized");
                        return;
                    }
                    long j5 = indirectPointerInputDragCycleDetector$DragDetectionState$AwaitTouchSlop.pointerId;
                    HeadersReader headersReader3 = indirectPointerInputDragCycleDetector2.touchSlopDetector;
                    if (headersReader3 != null) {
                        indirectPointerInputDragCycleDetector2.m70moveToAwaitGesturePickupStaternUCldI(indirectPointerInputChange15, j5, headersReader3);
                    } else {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$1("AwaitTouchSlop.touchSlopDetector was not initialized");
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:244:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r18v0, types: [androidx.compose.foundation.GestureConnection, androidx.compose.foundation.gestures.DragGestureNode, androidx.compose.ui.node.CompositionLocalConsumerModifierNode, androidx.compose.ui.node.DelegatableNode, androidx.compose.ui.node.DelegatingNode] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.Object] */
    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: onPointerEvent-H0pRuoY */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo27onPointerEventH0pRuoY(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        Object obj;
        PointerInputChange pointerInputChange;
        PointerEventPass pointerEventPass2;
        Object obj2;
        String str;
        PointerEventPass pointerEventPass3;
        boolean z;
        DragDetectionState$Dragging dragDetectionState$Dragging;
        PointerInputChange pointerInputChange2;
        PointerInputChange pointerInputChange3;
        PointerInputChange pointerInputChange4;
        boolean z2 = true;
        this.isListeningForPointerInputEvents = true;
        if (!this.enabled) {
            return;
        }
        if (this.pointerInputGestureNode == null) {
            GestureNode gestureNode = new GestureNode(this);
            delegate(gestureNode);
            this.pointerInputGestureNode = gestureNode;
        }
        ScrollableKt scrollableKt = this.currentDragState;
        int i = 0;
        ScrollableKt scrollableKt2 = scrollableKt;
        if (scrollableKt == null) {
            DragDetectionState$AwaitDown dragDetectionState$AwaitDown = this._awaitDownState;
            DragDetectionState$AwaitDown dragDetectionState$AwaitDown2 = dragDetectionState$AwaitDown;
            if (dragDetectionState$AwaitDown == null) {
                DragDetectionState$AwaitDown dragDetectionState$AwaitDown3 = new DragDetectionState$AwaitDown();
                dragDetectionState$AwaitDown3.awaitTouchSlop = DragDetectionState$AwaitDown.AwaitTouchSlop.NotInitialized;
                dragDetectionState$AwaitDown3.consumedOnInitial = false;
                dragDetectionState$AwaitDown3.hasSeenInitialEvent = false;
                this._awaitDownState = dragDetectionState$AwaitDown3;
                dragDetectionState$AwaitDown2 = dragDetectionState$AwaitDown3;
            }
            this.currentDragState = dragDetectionState$AwaitDown2;
            scrollableKt2 = dragDetectionState$AwaitDown2;
        }
        boolean z3 = scrollableKt2 instanceof DragDetectionState$AwaitDown;
        PointerEventPass pointerEventPass4 = PointerEventPass.Initial;
        PointerEventPass pointerEventPass5 = PointerEventPass.Main;
        if (z3) {
            DragDetectionState$AwaitDown dragDetectionState$AwaitDown4 = (DragDetectionState$AwaitDown) scrollableKt2;
            if (pointerEvent.changes.isEmpty()) {
                return;
            }
            List list = pointerEvent.changes;
            int size = list.size();
            while (true) {
                if (i >= size) {
                    pointerInputChange4 = null;
                    break;
                }
                ?? r14 = list.get(i);
                if (PointerIconKt.changedToDownIgnoreConsumed((PointerInputChange) r14)) {
                    pointerInputChange4 = r14;
                    break;
                }
                i++;
            }
            PointerInputChange pointerInputChange5 = pointerInputChange4;
            if (pointerInputChange5 == null) {
                return;
            }
            int i2 = WhenMappings.$EnumSwitchMapping$0[dragDetectionState$AwaitDown4.awaitTouchSlop.ordinal()];
            DragDetectionState$AwaitDown.AwaitTouchSlop awaitTouchSlop = DragDetectionState$AwaitDown.AwaitTouchSlop.No;
            DragDetectionState$AwaitDown.AwaitTouchSlop awaitTouchSlop2 = DragDetectionState$AwaitDown.AwaitTouchSlop.Yes;
            DragDetectionState$AwaitDown.AwaitTouchSlop awaitTouchSlop3 = i2 == 1 ? !startDragImmediately() ? awaitTouchSlop2 : awaitTouchSlop : dragDetectionState$AwaitDown4.awaitTouchSlop;
            dragDetectionState$AwaitDown4.awaitTouchSlop = awaitTouchSlop3;
            if (pointerEventPass == pointerEventPass4) {
                if (awaitTouchSlop3 == awaitTouchSlop) {
                    pointerInputChange5.consume();
                    dragDetectionState$AwaitDown4.consumedOnInitial = true;
                }
                dragDetectionState$AwaitDown4.hasSeenInitialEvent = true;
            }
            if (pointerEventPass == pointerEventPass5) {
                if (awaitTouchSlop3 == awaitTouchSlop2) {
                    m63moveToAwaitTouchSlopStateaWI9W7U$default(this, pointerInputChange5, pointerInputChange5.id, 0L, 12);
                    return;
                }
                if (dragDetectionState$AwaitDown4.consumedOnInitial) {
                    m67sendDragStart0AR0LA0(pointerInputChange5, pointerInputChange5, 0L);
                    m66sendDragEventUv8p0NA(0L, pointerInputChange5);
                    long j2 = pointerInputChange5.id;
                    DragDetectionState$Dragging dragDetectionState$Dragging2 = this._draggingState;
                    if (dragDetectionState$Dragging2 == null) {
                        dragDetectionState$Dragging2 = new DragDetectionState$Dragging();
                        dragDetectionState$Dragging2.pointerId = Long.MAX_VALUE;
                        this._draggingState = dragDetectionState$Dragging2;
                    }
                    dragDetectionState$Dragging2.pointerId = j2;
                    this.currentDragState = dragDetectionState$Dragging2;
                    return;
                }
                return;
            }
            return;
        }
        boolean z4 = scrollableKt2 instanceof DragDetectionState$AwaitTouchSlop;
        PointerEventPass pointerEventPass6 = PointerEventPass.Final;
        if (!z4) {
            if (scrollableKt2 instanceof DragDetectionState$AwaitGesturePickup) {
                DragDetectionState$AwaitGesturePickup dragDetectionState$AwaitGesturePickup = (DragDetectionState$AwaitGesturePickup) scrollableKt2;
                if (pointerEventPass != pointerEventPass6) {
                    return;
                }
                List list2 = pointerEvent.changes;
                int size2 = list2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size2) {
                        break;
                    }
                    if (((PointerInputChange) list2.get(i3)).isConsumed()) {
                        z2 = false;
                        break;
                    }
                    i3++;
                }
                int size3 = list2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        break;
                    }
                    if (!((PointerInputChange) list2.get(i4)).pressed) {
                        i4++;
                    } else if (!list2.isEmpty()) {
                        if (z2) {
                            long j3 = ((PointerInputChange) CollectionsKt.first(list2)).position;
                            PointerInputChange pointerInputChange6 = dragDetectionState$AwaitGesturePickup.initialDown;
                            pointerInputChange6.getClass();
                            long jM438minusMKHz9U = Offset.m438minusMKHz9U(j3, pointerInputChange6.position);
                            PointerInputChange pointerInputChange7 = dragDetectionState$AwaitGesturePickup.initialDown;
                            if (pointerInputChange7 != null) {
                                m63moveToAwaitTouchSlopStateaWI9W7U$default(this, pointerInputChange7, dragDetectionState$AwaitGesturePickup.pointerId, jM438minusMKHz9U, 8);
                                return;
                            } else {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$1("AwaitGesturePickup.initialDown was not initialized.");
                                return;
                            }
                        }
                        return;
                    }
                }
                moveToAwaitDownState();
                return;
            }
            if (!(scrollableKt2 instanceof DragDetectionState$Dragging)) {
                PathKt$$ExternalSyntheticBUOutline0.m$1();
                return;
            }
            DragDetectionState$Dragging dragDetectionState$Dragging3 = (DragDetectionState$Dragging) scrollableKt2;
            if (pointerEventPass != pointerEventPass5) {
                return;
            }
            long j4 = dragDetectionState$Dragging3.pointerId;
            List list3 = pointerEvent.changes;
            int size4 = list3.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size4) {
                    obj = null;
                    break;
                }
                obj = list3.get(i5);
                if (PointerId.m590equalsimpl0(((PointerInputChange) obj).id, j4)) {
                    break;
                } else {
                    i5++;
                }
            }
            PointerInputChange pointerInputChange8 = (PointerInputChange) obj;
            if (pointerInputChange8 == null) {
                return;
            }
            boolean zChangedToUpIgnoreConsumed = PointerIconKt.changedToUpIgnoreConsumed(pointerInputChange8);
            DragEvent.DragCancelled dragCancelled = DragEvent.DragCancelled.INSTANCE;
            if (!zChangedToUpIgnoreConsumed) {
                if (pointerInputChange8.isConsumed()) {
                    requireChannel().mo1712trySendJP2dKIU(dragCancelled);
                    return;
                } else {
                    m66sendDragEventUv8p0NA(PointerIconKt.positionChangeInternal(pointerInputChange8, false), pointerInputChange8);
                    pointerInputChange8.consume();
                    return;
                }
            }
            List list4 = pointerEvent.changes;
            int size5 = list4.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size5) {
                    pointerInputChange = null;
                    break;
                }
                ?? r6 = list4.get(i6);
                if (((PointerInputChange) r6).pressed) {
                    pointerInputChange = r6;
                    break;
                }
                i6++;
            }
            PointerInputChange pointerInputChange9 = pointerInputChange;
            if (pointerInputChange9 != null) {
                dragDetectionState$Dragging3.pointerId = pointerInputChange9.id;
                return;
            }
            if (pointerInputChange8.isConsumed() || !PointerIconKt.changedToUpIgnoreConsumed(pointerInputChange8)) {
                requireChannel().mo1712trySendJP2dKIU(dragCancelled);
            } else {
                float maximumFlingVelocity = ((ViewConfiguration) HitTestResultKt.currentValueOf(this, CompositionLocalsKt.LocalViewConfiguration)).getMaximumFlingVelocity();
                UtilsKt.m891addPointerInputChange0AR0LA0(requireVelocityTracker(), pointerInputChange8, 0L);
                long jM596calculateVelocityAH228Gc = requireVelocityTracker().m596calculateVelocityAH228Gc(MathKt.Velocity(maximumFlingVelocity, maximumFlingVelocity));
                requireVelocityTracker().resetTracking();
                requireChannel().mo1712trySendJP2dKIU(new DragEvent.DragStopped(DraggableKt.m68toValidVelocityTH1AsA0(jM596calculateVelocityAH228Gc), false));
                this.isListeningForPointerInputEvents = false;
            }
            moveToAwaitDownState();
            return;
        }
        DragDetectionState$AwaitTouchSlop dragDetectionState$AwaitTouchSlop = (DragDetectionState$AwaitTouchSlop) scrollableKt2;
        if (pointerEventPass == pointerEventPass4) {
            return;
        }
        List list5 = pointerEvent.changes;
        int size6 = list5.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size6) {
                pointerEventPass2 = pointerEventPass6;
                obj2 = null;
                break;
            }
            obj2 = list5.get(i7);
            pointerEventPass2 = pointerEventPass6;
            if (PointerId.m590equalsimpl0(((PointerInputChange) obj2).id, dragDetectionState$AwaitTouchSlop.pointerId)) {
                break;
            }
            i7++;
            pointerEventPass6 = pointerEventPass2;
        }
        PointerInputChange pointerInputChange10 = (PointerInputChange) obj2;
        if (pointerInputChange10 == null) {
            int size7 = list5.size();
            int i8 = 0;
            while (true) {
                if (i8 >= size7) {
                    pointerInputChange3 = 0;
                    break;
                }
                pointerInputChange3 = list5.get(i8);
                if (((PointerInputChange) pointerInputChange3).pressed) {
                    break;
                } else {
                    i8++;
                }
            }
            pointerInputChange10 = pointerInputChange3;
            if (pointerInputChange10 == null) {
                moveToAwaitDownState();
                return;
            }
            dragDetectionState$AwaitTouchSlop.pointerId = pointerInputChange10.id;
        }
        if (pointerEventPass != pointerEventPass5) {
            str = "AwaitTouchSlop.touchSlopDetector was not initialized";
        } else if (pointerInputChange10.isConsumed()) {
            str = "AwaitTouchSlop.touchSlopDetector was not initialized";
            PointerInputChange pointerInputChange11 = dragDetectionState$AwaitTouchSlop.initialDown;
            if (pointerInputChange11 == null) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$1("AwaitTouchSlop.initialDown was not initialized");
                return;
            }
            long j5 = dragDetectionState$AwaitTouchSlop.pointerId;
            HeadersReader headersReader = this.touchSlopDetector;
            if (headersReader == null) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$1(str);
                return;
            }
            m64moveToAwaitGesturePickupStaternUCldI(pointerInputChange11, j5, headersReader);
        } else {
            if (PointerIconKt.changedToUpIgnoreConsumed(pointerInputChange10)) {
                int size8 = list5.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size8) {
                        pointerInputChange2 = null;
                        break;
                    }
                    ?? r9 = list5.get(i9);
                    if (((PointerInputChange) r9).pressed) {
                        pointerInputChange2 = r9;
                        break;
                    }
                    i9++;
                }
                PointerInputChange pointerInputChange12 = pointerInputChange2;
                if (pointerInputChange12 == null) {
                    moveToAwaitDownState();
                } else {
                    dragDetectionState$AwaitTouchSlop.pointerId = pointerInputChange12.id;
                }
                pointerEventPass3 = pointerEventPass2;
                str = "AwaitTouchSlop.touchSlopDetector was not initialized";
                if (pointerEventPass == pointerEventPass3 && dragDetectionState$AwaitTouchSlop.verifyConsumptionInFinalPass) {
                    if (!pointerInputChange10.isConsumed()) {
                        dragDetectionState$AwaitTouchSlop.verifyConsumptionInFinalPass = false;
                        return;
                    }
                    PointerInputChange pointerInputChange13 = dragDetectionState$AwaitTouchSlop.initialDown;
                    if (pointerInputChange13 == null) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$1("AwaitTouchSlop.initialDown was not initialized");
                        return;
                    }
                    long j6 = dragDetectionState$AwaitTouchSlop.pointerId;
                    HeadersReader headersReader2 = this.touchSlopDetector;
                    if (headersReader2 != null) {
                        m64moveToAwaitGesturePickupStaternUCldI(pointerInputChange13, j6, headersReader2);
                        return;
                    } else {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$1(str);
                        return;
                    }
                }
                return;
            }
            float fM94pointerSlopE8SPZFQ = ScrollableKt.m94pointerSlopE8SPZFQ((ViewConfiguration) HitTestResultKt.currentValueOf(this, CompositionLocalsKt.LocalViewConfiguration), pointerInputChange10.type);
            HeadersReader headersReader3 = this.touchSlopDetector;
            if (headersReader3 == null) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Touch slop detector not initialized.");
                return;
            }
            long jM1911getPostSlopOffsetqto3Fdw$default = HeadersReader.m1911getPostSlopOffsetqto3Fdw$default(headersReader3, PointerIconKt.positionChangeInternal(pointerInputChange10, true), fM94pointerSlopE8SPZFQ);
            if ((9223372034707292159L & jM1911getPostSlopOffsetqto3Fdw$default) != 9205357640488583168L) {
                str = "AwaitTouchSlop.touchSlopDetector was not initialized";
                this.dragAccumulator = Offset.m439plusMKHz9U(this.dragAccumulator, PointerIconKt.positionChangeInternal(pointerInputChange10, false));
                float fAtan2 = ((float) Math.atan2(Math.abs(Float.intBitsToFloat((int) (this.dragAccumulator & 4294967295L))), Math.abs(Float.intBitsToFloat((int) (r5 >> 32))))) * 57.29578f;
                Orientation orientation = this.orientation;
                if (orientation == null) {
                    z = true;
                    Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                    BottomSheetKt$$ExternalSyntheticLambda13 bottomSheetKt$$ExternalSyntheticLambda13 = new BottomSheetKt$$ExternalSyntheticLambda13(fAtan2, ref$BooleanRef);
                    DraggableKt$NoOpOnDragStarted$1 draggableKt$NoOpOnDragStarted$1 = DraggableKt.NoOpOnDragStarted;
                    HitTestResultKt.traverseAncestors(this, GestureNode.TraverseKey, new CodecsKt$$ExternalSyntheticLambda0(new ScrollState$$ExternalSyntheticLambda0((byte) 11, bottomSheetKt$$ExternalSyntheticLambda13), (byte) 6));
                    if (z && ref$BooleanRef.element) {
                        dragDetectionState$AwaitTouchSlop.verifyConsumptionInFinalPass = true;
                    } else {
                        pointerInputChange10.consume();
                        PointerInputChange pointerInputChange14 = dragDetectionState$AwaitTouchSlop.initialDown;
                        pointerInputChange14.getClass();
                        m67sendDragStart0AR0LA0(pointerInputChange14, pointerInputChange10, jM1911getPostSlopOffsetqto3Fdw$default);
                        m66sendDragEventUv8p0NA(jM1911getPostSlopOffsetqto3Fdw$default, pointerInputChange10);
                        long j7 = pointerInputChange10.id;
                        dragDetectionState$Dragging = this._draggingState;
                        if (dragDetectionState$Dragging == null) {
                            dragDetectionState$Dragging = new DragDetectionState$Dragging();
                            dragDetectionState$Dragging.pointerId = Long.MAX_VALUE;
                            this._draggingState = dragDetectionState$Dragging;
                        }
                        dragDetectionState$Dragging.pointerId = j7;
                        this.currentDragState = dragDetectionState$Dragging;
                    }
                } else {
                    DraggableKt$NoOpOnDragStarted$1 draggableKt$NoOpOnDragStarted$12 = DraggableKt.NoOpOnDragStarted;
                    if (orientation != Orientation.Horizontal ? fAtan2 <= 30.0f || fAtan2 > 90.0f : fAtan2 > 30.0f) {
                        z = false;
                    }
                    Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
                    BottomSheetKt$$ExternalSyntheticLambda13 bottomSheetKt$$ExternalSyntheticLambda132 = new BottomSheetKt$$ExternalSyntheticLambda13(fAtan2, ref$BooleanRef2);
                    DraggableKt$NoOpOnDragStarted$1 draggableKt$NoOpOnDragStarted$13 = DraggableKt.NoOpOnDragStarted;
                    HitTestResultKt.traverseAncestors(this, GestureNode.TraverseKey, new CodecsKt$$ExternalSyntheticLambda0(new ScrollState$$ExternalSyntheticLambda0((byte) 11, bottomSheetKt$$ExternalSyntheticLambda132), (byte) 6));
                    if (z) {
                        pointerInputChange10.consume();
                        PointerInputChange pointerInputChange142 = dragDetectionState$AwaitTouchSlop.initialDown;
                        pointerInputChange142.getClass();
                        m67sendDragStart0AR0LA0(pointerInputChange142, pointerInputChange10, jM1911getPostSlopOffsetqto3Fdw$default);
                        m66sendDragEventUv8p0NA(jM1911getPostSlopOffsetqto3Fdw$default, pointerInputChange10);
                        long j72 = pointerInputChange10.id;
                        dragDetectionState$Dragging = this._draggingState;
                        if (dragDetectionState$Dragging == null) {
                        }
                        dragDetectionState$Dragging.pointerId = j72;
                        this.currentDragState = dragDetectionState$Dragging;
                    }
                }
                if (pointerEventPass == pointerEventPass3) {
                    return;
                } else {
                    return;
                }
            }
            str = "AwaitTouchSlop.touchSlopDetector was not initialized";
            dragDetectionState$AwaitTouchSlop.verifyConsumptionInFinalPass = true;
            this.dragAccumulator = Offset.m439plusMKHz9U(this.dragAccumulator, PointerIconKt.positionChangeInternal(pointerInputChange10, true));
        }
        pointerEventPass3 = pointerEventPass2;
        if (pointerEventPass == pointerEventPass3) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object processDragCancel(ContinuationImpl continuationImpl) throws Throwable {
        AnonymousClass1 anonymousClass1;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuationImpl);
            }
        }
        Object obj = anonymousClass1.result;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            DragInteraction$Start dragInteraction$Start = this.dragInteraction;
            if (dragInteraction$Start != null) {
                MutableInteractionSourceImpl mutableInteractionSourceImpl = this.interactionSource;
                if (mutableInteractionSourceImpl != null) {
                    DragInteraction$Cancel dragInteraction$Cancel = new DragInteraction$Cancel(dragInteraction$Start);
                    anonymousClass1.label = 1;
                    Object objEmit = mutableInteractionSourceImpl.emit(dragInteraction$Cancel, anonymousClass1);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (objEmit == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            onDragStopped(new DragEvent.DragStopped(0L, false));
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        this.dragInteraction = null;
        onDragStopped(new DragEvent.DragStopped(0L, false));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object processDragStart(DragEvent.DragStarted dragStarted, ContinuationImpl continuationImpl) {
        C00191 c00191;
        MutableInteractionSourceImpl mutableInteractionSourceImpl;
        DragInteraction$Start dragInteraction$Start;
        DragEvent.DragStarted dragStarted2;
        DragInteraction$Start dragInteraction$Start2;
        if (continuationImpl instanceof C00191) {
            c00191 = (C00191) continuationImpl;
            int i = c00191.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00191.label = i - Integer.MIN_VALUE;
            } else {
                c00191 = new C00191(continuationImpl);
            }
        }
        Object obj = c00191.result;
        int i2 = c00191.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            DragInteraction$Start dragInteraction$Start3 = this.dragInteraction;
            if (dragInteraction$Start3 != null && (mutableInteractionSourceImpl = this.interactionSource) != null) {
                DragInteraction$Cancel dragInteraction$Cancel = new DragInteraction$Cancel(dragInteraction$Start3);
                c00191.L$0 = dragStarted;
                c00191.label = 1;
                if (mutableInteractionSourceImpl.emit(dragInteraction$Cancel, c00191) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            this.dragInteraction = dragInteraction$Start;
            mo65onDragStartedk4lQ0M(dragStarted.startPoint);
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dragInteraction$Start2 = c00191.L$1;
            dragStarted2 = c00191.L$0;
            ResultKt.throwOnFailure(obj);
            dragInteraction$Start = dragInteraction$Start2;
            dragStarted = dragStarted2;
            this.dragInteraction = dragInteraction$Start;
            mo65onDragStartedk4lQ0M(dragStarted.startPoint);
            return Unit.INSTANCE;
        }
        dragStarted = c00191.L$0;
        ResultKt.throwOnFailure(obj);
        dragInteraction$Start = new DragInteraction$Start();
        MutableInteractionSourceImpl mutableInteractionSourceImpl2 = this.interactionSource;
        if (mutableInteractionSourceImpl2 != null) {
            c00191.L$0 = dragStarted;
            c00191.L$1 = dragInteraction$Start;
            c00191.label = 2;
            if (mutableInteractionSourceImpl2.emit(dragInteraction$Start, c00191) != coroutineSingletons) {
                dragStarted2 = dragStarted;
                dragInteraction$Start2 = dragInteraction$Start;
                dragInteraction$Start = dragInteraction$Start2;
                dragStarted = dragStarted2;
            }
            return coroutineSingletons;
        }
        this.dragInteraction = dragInteraction$Start;
        mo65onDragStartedk4lQ0M(dragStarted.startPoint);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object processDragStop(DragEvent.DragStopped dragStopped, ContinuationImpl continuationImpl) throws Throwable {
        C00201 c00201;
        if (continuationImpl instanceof C00201) {
            c00201 = (C00201) continuationImpl;
            int i = c00201.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00201.label = i - Integer.MIN_VALUE;
            } else {
                c00201 = new C00201(continuationImpl);
            }
        }
        Object obj = c00201.result;
        int i2 = c00201.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            DragInteraction$Start dragInteraction$Start = this.dragInteraction;
            if (dragInteraction$Start != null) {
                MutableInteractionSourceImpl mutableInteractionSourceImpl = this.interactionSource;
                if (mutableInteractionSourceImpl != null) {
                    DragInteraction$Stop dragInteraction$Stop = new DragInteraction$Stop(dragInteraction$Start);
                    c00201.L$0 = dragStopped;
                    c00201.label = 1;
                    Object objEmit = mutableInteractionSourceImpl.emit(dragInteraction$Stop, c00201);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (objEmit == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            onDragStopped(dragStopped);
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        dragStopped = c00201.L$0;
        ResultKt.throwOnFailure(obj);
        this.dragInteraction = null;
        onDragStopped(dragStopped);
        return Unit.INSTANCE;
    }

    public final Channel requireChannel() {
        BufferedChannel bufferedChannel = this.channel;
        if (bufferedChannel != null) {
            return bufferedChannel;
        }
        _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Events channel not initialized.");
        return null;
    }

    public final VelocityTracker requireVelocityTracker() {
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            return velocityTracker;
        }
        _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Velocity Tracker not initialized.");
        return null;
    }

    /* renamed from: sendDragEvent-Uv8p0NA, reason: not valid java name */
    public final void m66sendDragEventUv8p0NA(long j, PointerInputChange pointerInputChange) {
        this.dragAccumulator = Offset.m439plusMKHz9U(this.dragAccumulator, j);
        long jMo607localToScreenMKHz9U = RulerKt.findRootCoordinates(HitTestResultKt.requireLayoutCoordinates(this)).mo607localToScreenMKHz9U(0L);
        if (!Offset.m434equalsimpl0(this.previousRootPositionOnScreen, 9205357640488583168L) && !Offset.m434equalsimpl0(jMo607localToScreenMKHz9U, this.previousRootPositionOnScreen)) {
            this.rootOffset = Offset.m439plusMKHz9U(this.rootOffset, Offset.m438minusMKHz9U(jMo607localToScreenMKHz9U, this.previousRootPositionOnScreen));
        }
        this.previousRootPositionOnScreen = jMo607localToScreenMKHz9U;
        UtilsKt.m891addPointerInputChange0AR0LA0(requireVelocityTracker(), pointerInputChange, this.rootOffset);
        requireChannel().mo1712trySendJP2dKIU(new DragEvent.DragDelta(j, false));
    }

    /* renamed from: sendDragStart-0AR0LA0, reason: not valid java name */
    public final void m67sendDragStart0AR0LA0(PointerInputChange pointerInputChange, PointerInputChange pointerInputChange2, long j) {
        if (this.velocityTracker == null) {
            this.velocityTracker = new VelocityTracker();
        }
        UtilsKt.m891addPointerInputChange0AR0LA0(requireVelocityTracker(), pointerInputChange, 0L);
        long jM438minusMKHz9U = Offset.m438minusMKHz9U(pointerInputChange2.position, j);
        this.rootOffset = 0L;
        if (((Boolean) this.canDrag.invoke(new PointerType(pointerInputChange.type))).booleanValue()) {
            if (!this.isListeningForEvents) {
                if (this.channel == null) {
                    this.channel = EntryPoints.Channel$default(Integer.MAX_VALUE, 6, null);
                }
                startListeningForEvents();
            }
            this.previousRootPositionOnScreen = RulerKt.findRootCoordinates(HitTestResultKt.requireLayoutCoordinates(this)).mo607localToScreenMKHz9U(0L);
            requireChannel().mo1712trySendJP2dKIU(new DragEvent.DragStarted(jM438minusMKHz9U));
        }
    }

    public boolean startDragImmediately() {
        ScrollingLogic scrollingLogic = ((ScrollableNode) this).scrollLogic;
        if (scrollingLogic.scrollableState.isScrollInProgress()) {
            return true;
        }
        AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect = scrollingLogic.overscrollEffect;
        return androidEdgeEffectOverscrollEffect != null ? androidEdgeEffectOverscrollEffect.isInProgress() : false;
    }

    public final void startListeningForEvents() {
        this.isListeningForEvents = true;
        Continuation continuation = null;
        if (this.channel == null) {
            this.channel = EntryPoints.Channel$default(Integer.MAX_VALUE, 6, null);
        }
        AwaitKt.launch$default(getCoroutineScope(), null, null, new NavHostKt$NavHost$29$1(this, continuation, (byte) 2), 3);
    }

    public final void update(Function1 function1, boolean z, MutableInteractionSourceImpl mutableInteractionSourceImpl, Orientation orientation, boolean z2) {
        this.canDrag = function1;
        boolean z3 = true;
        if (this.enabled != z) {
            this.enabled = z;
            if (!z) {
                GestureNode gestureNode = this.indirectTouchGestureNode;
                if (gestureNode != null) {
                    undelegate(gestureNode);
                }
                GestureNode gestureNode2 = this.pointerInputGestureNode;
                if (gestureNode2 != null) {
                    undelegate(gestureNode2);
                }
                this.indirectTouchGestureNode = null;
                this.pointerInputGestureNode = null;
                disposeInteractionSource$1();
                this.indirectPointerInputDragCycleDetector = null;
            }
            z2 = true;
        }
        if (!Intrinsics.areEqual(this.interactionSource, mutableInteractionSourceImpl)) {
            disposeInteractionSource$1();
            this.interactionSource = mutableInteractionSourceImpl;
        }
        if (this.orientation != orientation) {
            this.orientation = orientation;
        } else {
            z3 = z2;
        }
        if (z3) {
            boolean z4 = this.isListeningForPointerInputEvents;
            DragEvent.DragCancelled dragCancelled = DragEvent.DragCancelled.INSTANCE;
            if (z4) {
                moveToAwaitDownState();
                if (this.isListeningForEvents) {
                    requireChannel().mo1712trySendJP2dKIU(dragCancelled);
                }
                this.velocityTracker = null;
            }
            IndirectPointerInputDragCycleDetector indirectPointerInputDragCycleDetector = this.indirectPointerInputDragCycleDetector;
            if (indirectPointerInputDragCycleDetector != null) {
                indirectPointerInputDragCycleDetector.moveToAwaitDownState$1();
                DragGestureNode dragGestureNode = indirectPointerInputDragCycleDetector.node;
                if (dragGestureNode.isListeningForEvents) {
                    dragGestureNode.onDragEvent(dragCancelled);
                }
                indirectPointerInputDragCycleDetector.velocityTracker = null;
            }
        }
    }

    /* renamed from: onDragStarted-k-4lQ0M, reason: not valid java name */
    public void mo65onDragStartedk4lQ0M(long j) {
    }
}
