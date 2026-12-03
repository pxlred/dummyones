package androidx.compose.foundation.gestures;

import androidx.collection.internal.Lock;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.animation.core.DecayAnimationSpecImpl;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BorderKt$$ExternalSyntheticLambda1;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.ScrollKt$$ExternalSyntheticLambda0;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.OffsetKt$$ExternalSyntheticLambda0;
import androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1;
import androidx.compose.material3.AlertDialogKt$$ExternalSyntheticLambda11;
import androidx.compose.material3.AppBarKt$$ExternalSyntheticLambda8;
import androidx.compose.material3.ButtonKt$$ExternalSyntheticLambda1;
import androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda0;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.indirect.IndirectPointerEventPrimaryDirectionalMotionAxis;
import androidx.compose.ui.input.indirect.IndirectPointerInputChange;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.platform.ViewConfiguration;
import coil3.RealImageLoader;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Function;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CancellableContinuationImpl$$ExternalSyntheticLambda0;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okhttp3.internal.http1.HeadersReader;
import okio.Okio__OkioKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class ScrollableKt {
    public static final BorderKt$$ExternalSyntheticLambda1 AlwaysDrag = new BorderKt$$ExternalSyntheticLambda1((byte) 21);
    public static final DecayAnimationSpecImpl NoOpDecayAnimationSpec = new DecayAnimationSpecImpl(new Lock((byte) 3));
    public static final ScrollableKt$NoOpScrollScope$1 NoOpScrollScope = new ScrollableKt$NoOpScrollScope$1();
    public static final OffsetKt$$ExternalSyntheticLambda0 NoOnReport = new OffsetKt$$ExternalSyntheticLambda0(1);

    public static final DefaultDraggableAnchors DraggableAnchors(Function1 function1) {
        DraggableAnchorsConfig draggableAnchorsConfig = new DraggableAnchorsConfig();
        function1.invoke(draggableAnchorsConfig);
        float[] fArr = draggableAnchorsConfig.positions;
        ArrayList arrayList = draggableAnchorsConfig.keys;
        int size = arrayList.size();
        Okio__OkioKt.copyOfRangeToIndexCheck(size, fArr.length);
        float[] fArrCopyOfRange = Arrays.copyOfRange(fArr, 0, size);
        fArrCopyOfRange.getClass();
        return new DefaultDraggableAnchors(arrayList, fArrCopyOfRange);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object animateScrollBy(ScrollableState scrollableState, float f, FiniteAnimationSpec finiteAnimationSpec, ContinuationImpl continuationImpl) {
        ScrollExtensionsKt$animateScrollBy$1 scrollExtensionsKt$animateScrollBy$1;
        Ref$FloatRef ref$FloatRef;
        if (continuationImpl instanceof ScrollExtensionsKt$animateScrollBy$1) {
            scrollExtensionsKt$animateScrollBy$1 = (ScrollExtensionsKt$animateScrollBy$1) continuationImpl;
            int i = scrollExtensionsKt$animateScrollBy$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                scrollExtensionsKt$animateScrollBy$1.label = i - Integer.MIN_VALUE;
            } else {
                scrollExtensionsKt$animateScrollBy$1 = new ScrollExtensionsKt$animateScrollBy$1(continuationImpl);
            }
        }
        Object obj = scrollExtensionsKt$animateScrollBy$1.result;
        int i2 = scrollExtensionsKt$animateScrollBy$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
            Function2 scrollExtensionsKt$animateScrollBy$2 = new ScrollExtensionsKt$animateScrollBy$2(f, finiteAnimationSpec, ref$FloatRef2, null);
            scrollExtensionsKt$animateScrollBy$1.L$0 = ref$FloatRef2;
            scrollExtensionsKt$animateScrollBy$1.label = 1;
            Object objScroll = scrollableState.scroll(MutatePriority.Default, scrollExtensionsKt$animateScrollBy$2, scrollExtensionsKt$animateScrollBy$1);
            Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objScroll == obj2) {
                return obj2;
            }
            ref$FloatRef = ref$FloatRef2;
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$FloatRef = scrollExtensionsKt$animateScrollBy$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return new Float(ref$FloatRef.element);
    }

    public static final Object animateTo(NodeChain nodeChain, float f, AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1, DefaultDraggableAnchors defaultDraggableAnchors, Object obj, AnimationSpec animationSpec, SuspendLambda suspendLambda) {
        Object objAnimate;
        float fPositionOf = defaultDraggableAnchors.positionOf(obj);
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = Float.isNaN(((ParcelableSnapshotMutableFloatState) nodeChain.head).getFloatValue()) ? CropImageView.DEFAULT_ASPECT_RATIO : ((ParcelableSnapshotMutableFloatState) nodeChain.head).getFloatValue();
        if (!Float.isNaN(fPositionOf)) {
            float f2 = ref$FloatRef.element;
            if (f2 != fPositionOf && (objAnimate = ArcSplineKt.animate(f2, fPositionOf, f, animationSpec, new ButtonKt$$ExternalSyntheticLambda1(anchoredDraggableState$anchoredDragScope$1, ref$FloatRef, (byte) 3), suspendLambda)) == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objAnimate;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005a -> B:21:0x005d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitAllPointersUp(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, PointerEventPass pointerEventPass, BaseContinuationImpl baseContinuationImpl) {
        ForEachGestureKt$awaitAllPointersUp$3 forEachGestureKt$awaitAllPointersUp$3;
        CoroutineSingletons coroutineSingletons;
        int size;
        int i;
        if (baseContinuationImpl instanceof ForEachGestureKt$awaitAllPointersUp$3) {
            forEachGestureKt$awaitAllPointersUp$3 = (ForEachGestureKt$awaitAllPointersUp$3) baseContinuationImpl;
            int i2 = forEachGestureKt$awaitAllPointersUp$3.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                forEachGestureKt$awaitAllPointersUp$3.label = i2 - Integer.MIN_VALUE;
            } else {
                forEachGestureKt$awaitAllPointersUp$3 = new ForEachGestureKt$awaitAllPointersUp$3(baseContinuationImpl);
            }
        }
        Object objAwaitPointerEvent = forEachGestureKt$awaitAllPointersUp$3.result;
        int i3 = forEachGestureKt$awaitAllPointersUp$3.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objAwaitPointerEvent);
            List list = SuspendingPointerInputModifierNodeImpl.this.currentEvent.changes;
            int size2 = list.size();
            for (int i4 = 0; i4 < size2; i4++) {
                if (((PointerInputChange) list.get(i4)).pressed) {
                    forEachGestureKt$awaitAllPointersUp$3.L$0 = pointerEventHandlerCoroutine;
                    forEachGestureKt$awaitAllPointersUp$3.L$1 = pointerEventPass;
                    forEachGestureKt$awaitAllPointersUp$3.label = 1;
                    objAwaitPointerEvent = pointerEventHandlerCoroutine.awaitPointerEvent(pointerEventPass, forEachGestureKt$awaitAllPointersUp$3);
                    coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (objAwaitPointerEvent == coroutineSingletons) {
                    }
                    List list2 = ((PointerEvent) objAwaitPointerEvent).changes;
                    size = list2.size();
                    i = 0;
                    while (i < size) {
                    }
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }
        if (i3 != 1) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        PointerEventPass pointerEventPass2 = forEachGestureKt$awaitAllPointersUp$3.L$1;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2 = forEachGestureKt$awaitAllPointersUp$3.L$0;
        ResultKt.throwOnFailure(objAwaitPointerEvent);
        pointerEventPass = pointerEventPass2;
        pointerEventHandlerCoroutine = pointerEventHandlerCoroutine2;
        List list22 = ((PointerEvent) objAwaitPointerEvent).changes;
        size = list22.size();
        i = 0;
        while (i < size) {
            if (((PointerInputChange) list22.get(i)).pressed) {
                forEachGestureKt$awaitAllPointersUp$3.L$0 = pointerEventHandlerCoroutine;
                forEachGestureKt$awaitAllPointersUp$3.L$1 = pointerEventPass;
                forEachGestureKt$awaitAllPointersUp$3.label = 1;
                objAwaitPointerEvent = pointerEventHandlerCoroutine.awaitPointerEvent(pointerEventPass, forEachGestureKt$awaitAllPointersUp$3);
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objAwaitPointerEvent == coroutineSingletons) {
                    return coroutineSingletons;
                }
                List list222 = ((PointerEvent) objAwaitPointerEvent).changes;
                size = list222.size();
                i = 0;
                while (i < size) {
                }
            } else {
                i++;
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object awaitEachGesture(PointerInputScope pointerInputScope, Function2 function2, Continuation continuation) {
        Object objAwaitPointerEventScope = ((SuspendingPointerInputModifierNodeImpl) pointerInputScope).awaitPointerEventScope(new ForEachGestureKt$awaitEachGesture$2(continuation.getContext(), function2, null, (byte) 0), continuation);
        return objAwaitPointerEventScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objAwaitPointerEventScope : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x016c -> B:62:0x0172). Please report as a decompilation issue!!! */
    /* renamed from: awaitHorizontalPointerSlopOrCancellation-gDDlDlE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m85awaitHorizontalPointerSlopOrCancellationgDDlDlE(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, long j, int i, DragGestureDetectorKt$detectVerticalDragGestures$5$$ExternalSyntheticLambda0 dragGestureDetectorKt$detectVerticalDragGestures$5$$ExternalSyntheticLambda0, BaseContinuationImpl baseContinuationImpl) {
        DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1 dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2;
        float fM94pointerSlopE8SPZFQ;
        Ref$LongRef ref$LongRef;
        HeadersReader headersReader;
        Function2 function2;
        Ref$LongRef ref$LongRef2;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine3;
        Ref$LongRef ref$LongRef3;
        int size;
        PointerInputChange pointerInputChange;
        int i2;
        Object obj;
        PointerInputChange pointerInputChange2;
        Object obj2;
        Object objAwaitPointerEvent;
        if (baseContinuationImpl instanceof DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1) {
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1 = (DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1) baseContinuationImpl;
            int i3 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.label = i3 - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1 = new DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1(baseContinuationImpl);
            }
        }
        Object obj3 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.result;
        int i4 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.label;
        int i5 = 1;
        PointerInputChange pointerInputChange3 = null;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj3);
            pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine;
            if (m93isPointerUpDmW0f2w(SuspendingPointerInputModifierNodeImpl.this.currentEvent, j)) {
                return null;
            }
            fM94pointerSlopE8SPZFQ = m94pointerSlopE8SPZFQ(pointerEventHandlerCoroutine2.getViewConfiguration(), i);
            ref$LongRef = new Ref$LongRef();
            ref$LongRef.element = j;
            headersReader = new HeadersReader(0L, Orientation.Horizontal);
            function2 = dragGestureDetectorKt$detectVerticalDragGestures$5$$ExternalSyntheticLambda0;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$0 = function2;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$1 = pointerEventHandlerCoroutine2;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$2 = ref$LongRef;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$3 = headersReader;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$4 = pointerInputChange3;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.F$0 = fM94pointerSlopE8SPZFQ;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.label = i5;
            objAwaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1);
            if (objAwaitPointerEvent != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i4 == 1) {
            float f = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.F$0;
            headersReader = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$3;
            Ref$LongRef ref$LongRef4 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$2;
            pointerEventHandlerCoroutine3 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$1;
            Function2 function22 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$0;
            ResultKt.throwOnFailure(obj3);
            ref$LongRef2 = ref$LongRef4;
            fM94pointerSlopE8SPZFQ = f;
            function2 = function22;
            ref$LongRef3 = ref$LongRef2;
            PointerEvent pointerEvent = (PointerEvent) obj3;
            List list = pointerEvent.changes;
            size = list.size();
            pointerInputChange = pointerInputChange3;
            i2 = 0;
            while (true) {
                if (i2 < size) {
                }
                i2++;
            }
            pointerInputChange2 = (PointerInputChange) obj;
            if (pointerInputChange2 != null) {
                return pointerInputChange;
            }
            if (PointerIconKt.changedToUpIgnoreConsumed(pointerInputChange2)) {
            }
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$0 = function2;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$1 = pointerEventHandlerCoroutine2;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$2 = ref$LongRef;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$3 = headersReader;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$4 = pointerInputChange3;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.F$0 = fM94pointerSlopE8SPZFQ;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.label = i5;
            objAwaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1);
            if (objAwaitPointerEvent != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i4 != 2) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        float f2 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.F$0;
        PointerInputChange pointerInputChange4 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$4;
        HeadersReader headersReader2 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$3;
        Ref$LongRef ref$LongRef5 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$2;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine4 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$1;
        Function2 function23 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$0;
        ResultKt.throwOnFailure(obj3);
        ref$LongRef3 = ref$LongRef5;
        pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine4;
        char c = 2;
        int i6 = 1;
        pointerInputChange = null;
        long j2 = 0;
        float f3 = f2;
        function2 = function23;
        if (!pointerInputChange4.isConsumed()) {
            return pointerInputChange;
        }
        pointerInputChange3 = pointerInputChange;
        i5 = i6;
        headersReader = headersReader2;
        fM94pointerSlopE8SPZFQ = f3;
        pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
        ref$LongRef = ref$LongRef3;
        dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$0 = function2;
        dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$1 = pointerEventHandlerCoroutine2;
        dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$2 = ref$LongRef;
        dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$3 = headersReader;
        dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$4 = pointerInputChange3;
        dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.F$0 = fM94pointerSlopE8SPZFQ;
        dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.label = i5;
        objAwaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1);
        if (objAwaitPointerEvent != coroutineSingletons) {
            ref$LongRef2 = ref$LongRef;
            pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine2;
            obj3 = objAwaitPointerEvent;
            ref$LongRef3 = ref$LongRef2;
            PointerEvent pointerEvent2 = (PointerEvent) obj3;
            List list2 = pointerEvent2.changes;
            size = list2.size();
            pointerInputChange = pointerInputChange3;
            i2 = 0;
            while (true) {
                if (i2 < size) {
                    obj = pointerInputChange;
                    break;
                }
                obj = list2.get(i2);
                if (PointerId.m590equalsimpl0(((PointerInputChange) obj).id, ref$LongRef3.element)) {
                    break;
                }
                i2++;
            }
            pointerInputChange2 = (PointerInputChange) obj;
            if (pointerInputChange2 != null || pointerInputChange2.isConsumed()) {
                return pointerInputChange;
            }
            if (PointerIconKt.changedToUpIgnoreConsumed(pointerInputChange2)) {
                i6 = 1;
                long jM1911getPostSlopOffsetqto3Fdw$default = HeadersReader.m1911getPostSlopOffsetqto3Fdw$default(headersReader, PointerIconKt.positionChangeInternal(pointerInputChange2, true), fM94pointerSlopE8SPZFQ);
                if ((9223372034707292159L & jM1911getPostSlopOffsetqto3Fdw$default) != 9205357640488583168L) {
                    function2.invoke(pointerInputChange2, new Float(Float.intBitsToFloat((int) (jM1911getPostSlopOffsetqto3Fdw$default >> 32))));
                    if (pointerInputChange2.isConsumed()) {
                        return pointerInputChange2;
                    }
                    headersReader.headerLimit = 0L;
                    pointerInputChange3 = pointerInputChange;
                    i5 = 1;
                    pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                    ref$LongRef = ref$LongRef3;
                } else {
                    j2 = 0;
                    dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$0 = function2;
                    dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$1 = pointerEventHandlerCoroutine3;
                    dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$2 = ref$LongRef3;
                    dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$3 = headersReader;
                    dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$4 = pointerInputChange2;
                    dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.F$0 = fM94pointerSlopE8SPZFQ;
                    c = 2;
                    dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.label = 2;
                    if (pointerEventHandlerCoroutine3.awaitPointerEvent(PointerEventPass.Final, dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1) != coroutineSingletons) {
                        float f4 = fM94pointerSlopE8SPZFQ;
                        headersReader2 = headersReader;
                        pointerInputChange4 = pointerInputChange2;
                        f3 = f4;
                        if (!pointerInputChange4.isConsumed()) {
                        }
                    }
                }
            } else {
                List list3 = pointerEvent2.changes;
                int size2 = list3.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size2) {
                        obj2 = pointerInputChange;
                        break;
                    }
                    obj2 = list3.get(i7);
                    if (((PointerInputChange) obj2).pressed) {
                        break;
                    }
                    i7++;
                }
                PointerInputChange pointerInputChange5 = (PointerInputChange) obj2;
                if (pointerInputChange5 == null) {
                    return pointerInputChange;
                }
                ref$LongRef3.element = pointerInputChange5.id;
                pointerInputChange3 = pointerInputChange;
                i5 = 1;
                pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                ref$LongRef = ref$LongRef3;
            }
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$0 = function2;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$1 = pointerEventHandlerCoroutine2;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$2 = ref$LongRef;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$3 = headersReader;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$4 = pointerInputChange3;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.F$0 = fM94pointerSlopE8SPZFQ;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.label = i5;
            objAwaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1);
            if (objAwaitPointerEvent != coroutineSingletons) {
            }
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x016a -> B:62:0x0170). Please report as a decompilation issue!!! */
    /* renamed from: awaitHorizontalTouchSlopOrCancellation-jO51t88, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m86awaitHorizontalTouchSlopOrCancellationjO51t88(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, long j, AlertDialogKt$$ExternalSyntheticLambda11 alertDialogKt$$ExternalSyntheticLambda11, ContinuationImpl continuationImpl) {
        DragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1 dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2;
        float touchSlop;
        Ref$LongRef ref$LongRef;
        HeadersReader headersReader;
        Function2 function2;
        Ref$LongRef ref$LongRef2;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine3;
        Ref$LongRef ref$LongRef3;
        int size;
        PointerInputChange pointerInputChange;
        int i;
        Object obj;
        PointerInputChange pointerInputChange2;
        Object obj2;
        Object objAwaitPointerEvent;
        if (continuationImpl instanceof DragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1) {
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1 = (DragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1) continuationImpl;
            int i2 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.label = i2 - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1 = new DragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1(continuationImpl);
            }
        }
        Object obj3 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.result;
        int i3 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.label;
        int i4 = 1;
        PointerInputChange pointerInputChange3 = null;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj3);
            pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine;
            if (m93isPointerUpDmW0f2w(SuspendingPointerInputModifierNodeImpl.this.currentEvent, j)) {
                return null;
            }
            touchSlop = pointerEventHandlerCoroutine2.getViewConfiguration().getTouchSlop();
            ref$LongRef = new Ref$LongRef();
            ref$LongRef.element = j;
            headersReader = new HeadersReader(0L, Orientation.Horizontal);
            function2 = alertDialogKt$$ExternalSyntheticLambda11;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$0 = function2;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$1 = pointerEventHandlerCoroutine2;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$2 = ref$LongRef;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$3 = headersReader;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$4 = pointerInputChange3;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.F$0 = touchSlop;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.label = i4;
            objAwaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1);
            if (objAwaitPointerEvent != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            float f = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.F$0;
            headersReader = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$3;
            Ref$LongRef ref$LongRef4 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$2;
            pointerEventHandlerCoroutine3 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$1;
            Function2 function22 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$0;
            ResultKt.throwOnFailure(obj3);
            ref$LongRef2 = ref$LongRef4;
            touchSlop = f;
            function2 = function22;
            ref$LongRef3 = ref$LongRef2;
            PointerEvent pointerEvent = (PointerEvent) obj3;
            List list = pointerEvent.changes;
            size = list.size();
            pointerInputChange = pointerInputChange3;
            i = 0;
            while (true) {
                if (i < size) {
                }
                i++;
            }
            pointerInputChange2 = (PointerInputChange) obj;
            if (pointerInputChange2 != null) {
                return pointerInputChange;
            }
            if (PointerIconKt.changedToUpIgnoreConsumed(pointerInputChange2)) {
            }
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$0 = function2;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$1 = pointerEventHandlerCoroutine2;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$2 = ref$LongRef;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$3 = headersReader;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$4 = pointerInputChange3;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.F$0 = touchSlop;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.label = i4;
            objAwaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1);
            if (objAwaitPointerEvent != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 != 2) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        float f2 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.F$0;
        PointerInputChange pointerInputChange4 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$4;
        HeadersReader headersReader2 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$3;
        Ref$LongRef ref$LongRef5 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$2;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine4 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$1;
        Function2 function23 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$0;
        ResultKt.throwOnFailure(obj3);
        ref$LongRef3 = ref$LongRef5;
        pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine4;
        char c = 2;
        int i5 = 1;
        pointerInputChange = null;
        long j2 = 0;
        float f3 = f2;
        function2 = function23;
        if (!pointerInputChange4.isConsumed()) {
            return pointerInputChange;
        }
        pointerInputChange3 = pointerInputChange;
        i4 = i5;
        headersReader = headersReader2;
        touchSlop = f3;
        pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
        ref$LongRef = ref$LongRef3;
        dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$0 = function2;
        dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$1 = pointerEventHandlerCoroutine2;
        dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$2 = ref$LongRef;
        dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$3 = headersReader;
        dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$4 = pointerInputChange3;
        dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.F$0 = touchSlop;
        dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.label = i4;
        objAwaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1);
        if (objAwaitPointerEvent != coroutineSingletons) {
            ref$LongRef2 = ref$LongRef;
            pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine2;
            obj3 = objAwaitPointerEvent;
            ref$LongRef3 = ref$LongRef2;
            PointerEvent pointerEvent2 = (PointerEvent) obj3;
            List list2 = pointerEvent2.changes;
            size = list2.size();
            pointerInputChange = pointerInputChange3;
            i = 0;
            while (true) {
                if (i < size) {
                    obj = pointerInputChange;
                    break;
                }
                obj = list2.get(i);
                if (PointerId.m590equalsimpl0(((PointerInputChange) obj).id, ref$LongRef3.element)) {
                    break;
                }
                i++;
            }
            pointerInputChange2 = (PointerInputChange) obj;
            if (pointerInputChange2 != null || pointerInputChange2.isConsumed()) {
                return pointerInputChange;
            }
            if (PointerIconKt.changedToUpIgnoreConsumed(pointerInputChange2)) {
                i5 = 1;
                long jM1911getPostSlopOffsetqto3Fdw$default = HeadersReader.m1911getPostSlopOffsetqto3Fdw$default(headersReader, PointerIconKt.positionChangeInternal(pointerInputChange2, true), touchSlop);
                if ((9223372034707292159L & jM1911getPostSlopOffsetqto3Fdw$default) != 9205357640488583168L) {
                    function2.invoke(pointerInputChange2, new Float(Float.intBitsToFloat((int) (jM1911getPostSlopOffsetqto3Fdw$default >> 32))));
                    if (pointerInputChange2.isConsumed()) {
                        return pointerInputChange2;
                    }
                    headersReader.headerLimit = 0L;
                    pointerInputChange3 = pointerInputChange;
                    i4 = 1;
                    pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                    ref$LongRef = ref$LongRef3;
                } else {
                    j2 = 0;
                    dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$0 = function2;
                    dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$1 = pointerEventHandlerCoroutine3;
                    dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$2 = ref$LongRef3;
                    dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$3 = headersReader;
                    dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$4 = pointerInputChange2;
                    dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.F$0 = touchSlop;
                    c = 2;
                    dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.label = 2;
                    if (pointerEventHandlerCoroutine3.awaitPointerEvent(PointerEventPass.Final, dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1) != coroutineSingletons) {
                        float f4 = touchSlop;
                        headersReader2 = headersReader;
                        pointerInputChange4 = pointerInputChange2;
                        f3 = f4;
                        if (!pointerInputChange4.isConsumed()) {
                        }
                    }
                }
            } else {
                List list3 = pointerEvent2.changes;
                int size2 = list3.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size2) {
                        obj2 = pointerInputChange;
                        break;
                    }
                    obj2 = list3.get(i6);
                    if (((PointerInputChange) obj2).pressed) {
                        break;
                    }
                    i6++;
                }
                PointerInputChange pointerInputChange5 = (PointerInputChange) obj2;
                if (pointerInputChange5 == null) {
                    return pointerInputChange;
                }
                ref$LongRef3.element = pointerInputChange5.id;
                pointerInputChange3 = pointerInputChange;
                i4 = 1;
                pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                ref$LongRef = ref$LongRef3;
            }
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$0 = function2;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$1 = pointerEventHandlerCoroutine2;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$2 = ref$LongRef;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$3 = headersReader;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$4 = pointerInputChange3;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.F$0 = touchSlop;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.label = i4;
            objAwaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1);
            if (objAwaitPointerEvent != coroutineSingletons) {
            }
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r9v3, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* renamed from: awaitLongPressOrCancellation-rnUCldI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m87awaitLongPressOrCancellationrnUCldI(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, long j, BaseContinuationImpl baseContinuationImpl) {
        DragGestureDetectorKt$awaitLongPressOrCancellation$1 dragGestureDetectorKt$awaitLongPressOrCancellation$1;
        Object obj;
        PointerInputChange pointerInputChange;
        Ref$BooleanRef ref$BooleanRef;
        if (baseContinuationImpl instanceof DragGestureDetectorKt$awaitLongPressOrCancellation$1) {
            dragGestureDetectorKt$awaitLongPressOrCancellation$1 = (DragGestureDetectorKt$awaitLongPressOrCancellation$1) baseContinuationImpl;
            int i = dragGestureDetectorKt$awaitLongPressOrCancellation$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$awaitLongPressOrCancellation$1.label = i - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$awaitLongPressOrCancellation$1 = new DragGestureDetectorKt$awaitLongPressOrCancellation$1(baseContinuationImpl);
            }
        }
        Object obj2 = dragGestureDetectorKt$awaitLongPressOrCancellation$1.result;
        int i2 = dragGestureDetectorKt$awaitLongPressOrCancellation$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj2);
                if (!m93isPointerUpDmW0f2w(SuspendingPointerInputModifierNodeImpl.this.currentEvent, j)) {
                    List list = SuspendingPointerInputModifierNodeImpl.this.currentEvent.changes;
                    int size = list.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                            obj = null;
                            break;
                        }
                        obj = list.get(i3);
                        if (PointerId.m590equalsimpl0(((PointerInputChange) obj).id, j)) {
                            break;
                        }
                        i3++;
                    }
                    pointerInputChange = (PointerInputChange) obj;
                    if (pointerInputChange != null) {
                        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                        ref$ObjectRef2.element = pointerInputChange;
                        long longPressTimeoutMillis = pointerEventHandlerCoroutine.getViewConfiguration().getLongPressTimeoutMillis();
                        Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
                        Function2 dragGestureDetectorKt$awaitLongPressOrCancellation$2 = new DragGestureDetectorKt$awaitLongPressOrCancellation$2(ref$BooleanRef2, ref$ObjectRef2, ref$ObjectRef, null);
                        dragGestureDetectorKt$awaitLongPressOrCancellation$1.L$0 = pointerInputChange;
                        dragGestureDetectorKt$awaitLongPressOrCancellation$1.L$1 = ref$ObjectRef;
                        dragGestureDetectorKt$awaitLongPressOrCancellation$1.L$2 = ref$BooleanRef2;
                        dragGestureDetectorKt$awaitLongPressOrCancellation$1.label = 1;
                        Object objWithTimeout = pointerEventHandlerCoroutine.withTimeout(longPressTimeoutMillis, dragGestureDetectorKt$awaitLongPressOrCancellation$2, dragGestureDetectorKt$awaitLongPressOrCancellation$1);
                        Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (objWithTimeout == obj3) {
                            return obj3;
                        }
                        ref$BooleanRef = ref$BooleanRef2;
                        j = ref$ObjectRef;
                    }
                }
                return null;
            }
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$BooleanRef = dragGestureDetectorKt$awaitLongPressOrCancellation$1.L$2;
            Ref$ObjectRef ref$ObjectRef3 = dragGestureDetectorKt$awaitLongPressOrCancellation$1.L$1;
            pointerInputChange = dragGestureDetectorKt$awaitLongPressOrCancellation$1.L$0;
            ResultKt.throwOnFailure(obj2);
            j = ref$ObjectRef3;
            if (ref$BooleanRef.element) {
                PointerInputChange pointerInputChange2 = (PointerInputChange) j.element;
                return pointerInputChange2 == null ? pointerInputChange : pointerInputChange2;
            }
            return null;
        } catch (PointerEventTimeoutCancellationException unused) {
            PointerInputChange pointerInputChange3 = (PointerInputChange) j.element;
            return pointerInputChange3 == null ? pointerInputChange : pointerInputChange3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x015f -> B:62:0x0165). Please report as a decompilation issue!!! */
    /* renamed from: awaitTouchSlopOrCancellation-jO51t88, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m88awaitTouchSlopOrCancellationjO51t88(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, long j, ComposerKt$$ExternalSyntheticLambda0 composerKt$$ExternalSyntheticLambda0, BaseContinuationImpl baseContinuationImpl) {
        DragGestureDetectorKt$awaitTouchSlopOrCancellation$1 dragGestureDetectorKt$awaitTouchSlopOrCancellation$1;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2;
        float touchSlop;
        Ref$LongRef ref$LongRef;
        HeadersReader headersReader;
        Function2 function2;
        Ref$LongRef ref$LongRef2;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine3;
        Ref$LongRef ref$LongRef3;
        int size;
        PointerInputChange pointerInputChange;
        int i;
        Object obj;
        PointerInputChange pointerInputChange2;
        Object obj2;
        Object objAwaitPointerEvent;
        if (baseContinuationImpl instanceof DragGestureDetectorKt$awaitTouchSlopOrCancellation$1) {
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$1 = (DragGestureDetectorKt$awaitTouchSlopOrCancellation$1) baseContinuationImpl;
            int i2 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.label = i2 - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$1 = new DragGestureDetectorKt$awaitTouchSlopOrCancellation$1(baseContinuationImpl);
            }
        }
        Object obj3 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.result;
        int i3 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.label;
        int i4 = 1;
        PointerInputChange pointerInputChange3 = null;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj3);
            pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine;
            if (m93isPointerUpDmW0f2w(SuspendingPointerInputModifierNodeImpl.this.currentEvent, j)) {
                return null;
            }
            touchSlop = pointerEventHandlerCoroutine2.getViewConfiguration().getTouchSlop();
            ref$LongRef = new Ref$LongRef();
            ref$LongRef.element = j;
            headersReader = new HeadersReader(0L, (Orientation) null);
            function2 = composerKt$$ExternalSyntheticLambda0;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$0 = function2;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$1 = pointerEventHandlerCoroutine2;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$2 = ref$LongRef;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$3 = headersReader;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$4 = pointerInputChange3;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.F$0 = touchSlop;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.label = i4;
            objAwaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$awaitTouchSlopOrCancellation$1);
            if (objAwaitPointerEvent != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            float f = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.F$0;
            headersReader = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$3;
            Ref$LongRef ref$LongRef4 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$2;
            pointerEventHandlerCoroutine3 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$1;
            Function2 function22 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$0;
            ResultKt.throwOnFailure(obj3);
            ref$LongRef2 = ref$LongRef4;
            touchSlop = f;
            function2 = function22;
            ref$LongRef3 = ref$LongRef2;
            PointerEvent pointerEvent = (PointerEvent) obj3;
            List list = pointerEvent.changes;
            size = list.size();
            pointerInputChange = pointerInputChange3;
            i = 0;
            while (true) {
                if (i < size) {
                }
                i++;
            }
            pointerInputChange2 = (PointerInputChange) obj;
            if (pointerInputChange2 != null) {
                return pointerInputChange;
            }
            if (PointerIconKt.changedToUpIgnoreConsumed(pointerInputChange2)) {
            }
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$0 = function2;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$1 = pointerEventHandlerCoroutine2;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$2 = ref$LongRef;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$3 = headersReader;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$4 = pointerInputChange3;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.F$0 = touchSlop;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.label = i4;
            objAwaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$awaitTouchSlopOrCancellation$1);
            if (objAwaitPointerEvent != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 != 2) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        float f2 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.F$0;
        PointerInputChange pointerInputChange4 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$4;
        HeadersReader headersReader2 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$3;
        Ref$LongRef ref$LongRef5 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$2;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine4 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$1;
        Function2 function23 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$0;
        ResultKt.throwOnFailure(obj3);
        ref$LongRef3 = ref$LongRef5;
        pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine4;
        char c = 2;
        int i5 = 1;
        pointerInputChange = null;
        long j2 = 0;
        float f3 = f2;
        function2 = function23;
        if (!pointerInputChange4.isConsumed()) {
            return pointerInputChange;
        }
        pointerInputChange3 = pointerInputChange;
        i4 = i5;
        headersReader = headersReader2;
        touchSlop = f3;
        pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
        ref$LongRef = ref$LongRef3;
        dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$0 = function2;
        dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$1 = pointerEventHandlerCoroutine2;
        dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$2 = ref$LongRef;
        dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$3 = headersReader;
        dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$4 = pointerInputChange3;
        dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.F$0 = touchSlop;
        dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.label = i4;
        objAwaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$awaitTouchSlopOrCancellation$1);
        if (objAwaitPointerEvent != coroutineSingletons) {
            ref$LongRef2 = ref$LongRef;
            pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine2;
            obj3 = objAwaitPointerEvent;
            ref$LongRef3 = ref$LongRef2;
            PointerEvent pointerEvent2 = (PointerEvent) obj3;
            List list2 = pointerEvent2.changes;
            size = list2.size();
            pointerInputChange = pointerInputChange3;
            i = 0;
            while (true) {
                if (i < size) {
                    obj = pointerInputChange;
                    break;
                }
                obj = list2.get(i);
                if (PointerId.m590equalsimpl0(((PointerInputChange) obj).id, ref$LongRef3.element)) {
                    break;
                }
                i++;
            }
            pointerInputChange2 = (PointerInputChange) obj;
            if (pointerInputChange2 != null || pointerInputChange2.isConsumed()) {
                return pointerInputChange;
            }
            if (PointerIconKt.changedToUpIgnoreConsumed(pointerInputChange2)) {
                i5 = 1;
                long jM1911getPostSlopOffsetqto3Fdw$default = HeadersReader.m1911getPostSlopOffsetqto3Fdw$default(headersReader, PointerIconKt.positionChangeInternal(pointerInputChange2, true), touchSlop);
                if ((9223372034707292159L & jM1911getPostSlopOffsetqto3Fdw$default) != 9205357640488583168L) {
                    function2.invoke(pointerInputChange2, new Offset(jM1911getPostSlopOffsetqto3Fdw$default));
                    if (pointerInputChange2.isConsumed()) {
                        return pointerInputChange2;
                    }
                    headersReader.headerLimit = 0L;
                    pointerInputChange3 = pointerInputChange;
                    i4 = 1;
                    pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                    ref$LongRef = ref$LongRef3;
                } else {
                    j2 = 0;
                    dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$0 = function2;
                    dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$1 = pointerEventHandlerCoroutine3;
                    dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$2 = ref$LongRef3;
                    dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$3 = headersReader;
                    dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$4 = pointerInputChange2;
                    dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.F$0 = touchSlop;
                    c = 2;
                    dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.label = 2;
                    if (pointerEventHandlerCoroutine3.awaitPointerEvent(PointerEventPass.Final, dragGestureDetectorKt$awaitTouchSlopOrCancellation$1) != coroutineSingletons) {
                        float f4 = touchSlop;
                        headersReader2 = headersReader;
                        pointerInputChange4 = pointerInputChange2;
                        f3 = f4;
                        if (!pointerInputChange4.isConsumed()) {
                        }
                    }
                }
            } else {
                List list3 = pointerEvent2.changes;
                int size2 = list3.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size2) {
                        obj2 = pointerInputChange;
                        break;
                    }
                    obj2 = list3.get(i6);
                    if (((PointerInputChange) obj2).pressed) {
                        break;
                    }
                    i6++;
                }
                PointerInputChange pointerInputChange5 = (PointerInputChange) obj2;
                if (pointerInputChange5 == null) {
                    return pointerInputChange;
                }
                ref$LongRef3.element = pointerInputChange5.id;
                pointerInputChange3 = pointerInputChange;
                i4 = 1;
                pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                ref$LongRef = ref$LongRef3;
            }
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$0 = function2;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$1 = pointerEventHandlerCoroutine2;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$2 = ref$LongRef;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$3 = headersReader;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$4 = pointerInputChange3;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.F$0 = touchSlop;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.label = i4;
            objAwaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$awaitTouchSlopOrCancellation$1);
            if (objAwaitPointerEvent != coroutineSingletons) {
            }
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x016f -> B:62:0x0175). Please report as a decompilation issue!!! */
    /* renamed from: awaitVerticalPointerSlopOrCancellation-gDDlDlE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m89awaitVerticalPointerSlopOrCancellationgDDlDlE(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, long j, int i, DragGestureDetectorKt$detectVerticalDragGestures$5$$ExternalSyntheticLambda0 dragGestureDetectorKt$detectVerticalDragGestures$5$$ExternalSyntheticLambda0, BaseContinuationImpl baseContinuationImpl) {
        DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1 dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2;
        float fM94pointerSlopE8SPZFQ;
        Ref$LongRef ref$LongRef;
        HeadersReader headersReader;
        Function2 function2;
        Ref$LongRef ref$LongRef2;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine3;
        Ref$LongRef ref$LongRef3;
        int size;
        PointerInputChange pointerInputChange;
        int i2;
        Object obj;
        PointerInputChange pointerInputChange2;
        Object obj2;
        Object objAwaitPointerEvent;
        if (baseContinuationImpl instanceof DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1) {
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1 = (DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1) baseContinuationImpl;
            int i3 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.label = i3 - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1 = new DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1(baseContinuationImpl);
            }
        }
        Object obj3 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.result;
        int i4 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.label;
        int i5 = 1;
        PointerInputChange pointerInputChange3 = null;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj3);
            pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine;
            if (m93isPointerUpDmW0f2w(SuspendingPointerInputModifierNodeImpl.this.currentEvent, j)) {
                return null;
            }
            fM94pointerSlopE8SPZFQ = m94pointerSlopE8SPZFQ(pointerEventHandlerCoroutine2.getViewConfiguration(), i);
            ref$LongRef = new Ref$LongRef();
            ref$LongRef.element = j;
            headersReader = new HeadersReader(0L, Orientation.Vertical);
            function2 = dragGestureDetectorKt$detectVerticalDragGestures$5$$ExternalSyntheticLambda0;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$0 = function2;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$1 = pointerEventHandlerCoroutine2;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$2 = ref$LongRef;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$3 = headersReader;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$4 = pointerInputChange3;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.F$0 = fM94pointerSlopE8SPZFQ;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.label = i5;
            objAwaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1);
            if (objAwaitPointerEvent != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i4 == 1) {
            float f = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.F$0;
            headersReader = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$3;
            Ref$LongRef ref$LongRef4 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$2;
            pointerEventHandlerCoroutine3 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$1;
            Function2 function22 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$0;
            ResultKt.throwOnFailure(obj3);
            ref$LongRef2 = ref$LongRef4;
            fM94pointerSlopE8SPZFQ = f;
            function2 = function22;
            ref$LongRef3 = ref$LongRef2;
            PointerEvent pointerEvent = (PointerEvent) obj3;
            List list = pointerEvent.changes;
            size = list.size();
            pointerInputChange = pointerInputChange3;
            i2 = 0;
            while (true) {
                if (i2 < size) {
                }
                i2++;
            }
            pointerInputChange2 = (PointerInputChange) obj;
            if (pointerInputChange2 != null) {
                return pointerInputChange;
            }
            if (PointerIconKt.changedToUpIgnoreConsumed(pointerInputChange2)) {
            }
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$0 = function2;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$1 = pointerEventHandlerCoroutine2;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$2 = ref$LongRef;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$3 = headersReader;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$4 = pointerInputChange3;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.F$0 = fM94pointerSlopE8SPZFQ;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.label = i5;
            objAwaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1);
            if (objAwaitPointerEvent != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i4 != 2) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        float f2 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.F$0;
        PointerInputChange pointerInputChange4 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$4;
        HeadersReader headersReader2 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$3;
        Ref$LongRef ref$LongRef5 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$2;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine4 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$1;
        Function2 function23 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$0;
        ResultKt.throwOnFailure(obj3);
        ref$LongRef3 = ref$LongRef5;
        pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine4;
        char c = 2;
        int i6 = 1;
        pointerInputChange = null;
        long j2 = 0;
        float f3 = f2;
        function2 = function23;
        if (!pointerInputChange4.isConsumed()) {
            return pointerInputChange;
        }
        pointerInputChange3 = pointerInputChange;
        i5 = i6;
        headersReader = headersReader2;
        fM94pointerSlopE8SPZFQ = f3;
        pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
        ref$LongRef = ref$LongRef3;
        dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$0 = function2;
        dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$1 = pointerEventHandlerCoroutine2;
        dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$2 = ref$LongRef;
        dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$3 = headersReader;
        dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$4 = pointerInputChange3;
        dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.F$0 = fM94pointerSlopE8SPZFQ;
        dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.label = i5;
        objAwaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1);
        if (objAwaitPointerEvent != coroutineSingletons) {
            ref$LongRef2 = ref$LongRef;
            pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine2;
            obj3 = objAwaitPointerEvent;
            ref$LongRef3 = ref$LongRef2;
            PointerEvent pointerEvent2 = (PointerEvent) obj3;
            List list2 = pointerEvent2.changes;
            size = list2.size();
            pointerInputChange = pointerInputChange3;
            i2 = 0;
            while (true) {
                if (i2 < size) {
                    obj = pointerInputChange;
                    break;
                }
                obj = list2.get(i2);
                if (PointerId.m590equalsimpl0(((PointerInputChange) obj).id, ref$LongRef3.element)) {
                    break;
                }
                i2++;
            }
            pointerInputChange2 = (PointerInputChange) obj;
            if (pointerInputChange2 != null || pointerInputChange2.isConsumed()) {
                return pointerInputChange;
            }
            if (PointerIconKt.changedToUpIgnoreConsumed(pointerInputChange2)) {
                i6 = 1;
                long jM1911getPostSlopOffsetqto3Fdw$default = HeadersReader.m1911getPostSlopOffsetqto3Fdw$default(headersReader, PointerIconKt.positionChangeInternal(pointerInputChange2, true), fM94pointerSlopE8SPZFQ);
                if ((9223372034707292159L & jM1911getPostSlopOffsetqto3Fdw$default) != 9205357640488583168L) {
                    function2.invoke(pointerInputChange2, new Float(Float.intBitsToFloat((int) (jM1911getPostSlopOffsetqto3Fdw$default & 4294967295L))));
                    if (pointerInputChange2.isConsumed()) {
                        return pointerInputChange2;
                    }
                    headersReader.headerLimit = 0L;
                    pointerInputChange3 = pointerInputChange;
                    i5 = 1;
                    pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                    ref$LongRef = ref$LongRef3;
                } else {
                    j2 = 0;
                    dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$0 = function2;
                    dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$1 = pointerEventHandlerCoroutine3;
                    dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$2 = ref$LongRef3;
                    dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$3 = headersReader;
                    dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$4 = pointerInputChange2;
                    dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.F$0 = fM94pointerSlopE8SPZFQ;
                    c = 2;
                    dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.label = 2;
                    if (pointerEventHandlerCoroutine3.awaitPointerEvent(PointerEventPass.Final, dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1) != coroutineSingletons) {
                        float f4 = fM94pointerSlopE8SPZFQ;
                        headersReader2 = headersReader;
                        pointerInputChange4 = pointerInputChange2;
                        f3 = f4;
                        if (!pointerInputChange4.isConsumed()) {
                        }
                    }
                }
            } else {
                List list3 = pointerEvent2.changes;
                int size2 = list3.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size2) {
                        obj2 = pointerInputChange;
                        break;
                    }
                    obj2 = list3.get(i7);
                    if (((PointerInputChange) obj2).pressed) {
                        break;
                    }
                    i7++;
                }
                PointerInputChange pointerInputChange5 = (PointerInputChange) obj2;
                if (pointerInputChange5 == null) {
                    return pointerInputChange;
                }
                ref$LongRef3.element = pointerInputChange5.id;
                pointerInputChange3 = pointerInputChange;
                i5 = 1;
                pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                ref$LongRef = ref$LongRef3;
            }
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$0 = function2;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$1 = pointerEventHandlerCoroutine2;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$2 = ref$LongRef;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$3 = headersReader;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$4 = pointerInputChange3;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.F$0 = fM94pointerSlopE8SPZFQ;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.label = i5;
            objAwaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1);
            if (objAwaitPointerEvent != coroutineSingletons) {
            }
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b7, code lost:
    
        if (androidx.compose.ui.geometry.Offset.m434equalsimpl0(androidx.compose.ui.input.pointer.PointerIconKt.positionChangeInternal(r6, true), 0) == false) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x007e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x005a -> B:22:0x005d). Please report as a decompilation issue!!! */
    /* renamed from: defaultAwaitDragOrCancellationImpl-rnUCldI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m90defaultAwaitDragOrCancellationImplrnUCldI(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, long j, ContinuationImpl continuationImpl) {
        DragGestureDetectorKt$defaultAwaitDragOrCancellationImpl$1 dragGestureDetectorKt$defaultAwaitDragOrCancellationImpl$1;
        Ref$LongRef ref$LongRef;
        Object objAwaitPointerEvent;
        CoroutineSingletons coroutineSingletons;
        Object obj;
        Object obj2;
        if (continuationImpl instanceof DragGestureDetectorKt$defaultAwaitDragOrCancellationImpl$1) {
            dragGestureDetectorKt$defaultAwaitDragOrCancellationImpl$1 = (DragGestureDetectorKt$defaultAwaitDragOrCancellationImpl$1) continuationImpl;
            int i = dragGestureDetectorKt$defaultAwaitDragOrCancellationImpl$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$defaultAwaitDragOrCancellationImpl$1.label = i - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$defaultAwaitDragOrCancellationImpl$1 = new DragGestureDetectorKt$defaultAwaitDragOrCancellationImpl$1(continuationImpl);
            }
        }
        Object obj3 = dragGestureDetectorKt$defaultAwaitDragOrCancellationImpl$1.result;
        int i2 = dragGestureDetectorKt$defaultAwaitDragOrCancellationImpl$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj3);
            if (!m93isPointerUpDmW0f2w(SuspendingPointerInputModifierNodeImpl.this.currentEvent, j)) {
                ref$LongRef = new Ref$LongRef();
                ref$LongRef.element = j;
                dragGestureDetectorKt$defaultAwaitDragOrCancellationImpl$1.L$0 = pointerEventHandlerCoroutine;
                dragGestureDetectorKt$defaultAwaitDragOrCancellationImpl$1.L$1 = ref$LongRef;
                dragGestureDetectorKt$defaultAwaitDragOrCancellationImpl$1.label = 1;
                objAwaitPointerEvent = pointerEventHandlerCoroutine.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$defaultAwaitDragOrCancellationImpl$1);
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objAwaitPointerEvent != coroutineSingletons) {
                }
            }
            return null;
        }
        if (i2 != 1) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        Ref$LongRef ref$LongRef2 = dragGestureDetectorKt$defaultAwaitDragOrCancellationImpl$1.L$1;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2 = dragGestureDetectorKt$defaultAwaitDragOrCancellationImpl$1.L$0;
        ResultKt.throwOnFailure(obj3);
        Ref$LongRef ref$LongRef3 = ref$LongRef2;
        pointerEventHandlerCoroutine = pointerEventHandlerCoroutine2;
        PointerEvent pointerEvent = (PointerEvent) obj3;
        List list = pointerEvent.changes;
        int size = list.size();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i4 < size) {
                obj = null;
                break;
            }
            obj = list.get(i4);
            if (PointerId.m590equalsimpl0(((PointerInputChange) obj).id, ref$LongRef3.element)) {
                break;
            }
            i4++;
        }
        PointerInputChange pointerInputChange = (PointerInputChange) obj;
        if (pointerInputChange == null) {
            if (PointerIconKt.changedToUpIgnoreConsumed(pointerInputChange)) {
                List list2 = pointerEvent.changes;
                int size2 = list2.size();
                while (true) {
                    if (i3 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list2.get(i3);
                    if (((PointerInputChange) obj2).pressed) {
                        break;
                    }
                    i3++;
                }
                PointerInputChange pointerInputChange2 = (PointerInputChange) obj2;
                if (pointerInputChange2 != null) {
                    ref$LongRef3.element = pointerInputChange2.id;
                    ref$LongRef = ref$LongRef3;
                    dragGestureDetectorKt$defaultAwaitDragOrCancellationImpl$1.L$0 = pointerEventHandlerCoroutine;
                    dragGestureDetectorKt$defaultAwaitDragOrCancellationImpl$1.L$1 = ref$LongRef;
                    dragGestureDetectorKt$defaultAwaitDragOrCancellationImpl$1.label = 1;
                    objAwaitPointerEvent = pointerEventHandlerCoroutine.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$defaultAwaitDragOrCancellationImpl$1);
                    coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (objAwaitPointerEvent != coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    Ref$LongRef ref$LongRef4 = ref$LongRef;
                    obj3 = objAwaitPointerEvent;
                    ref$LongRef3 = ref$LongRef4;
                }
            }
            PointerEvent pointerEvent2 = (PointerEvent) obj3;
            List list3 = pointerEvent2.changes;
            int size3 = list3.size();
            int i32 = 0;
            int i42 = 0;
            while (true) {
                if (i42 < size3) {
                }
                i42++;
            }
            PointerInputChange pointerInputChange3 = (PointerInputChange) obj;
            if (pointerInputChange3 == null) {
                pointerInputChange3 = null;
            }
        }
        if (pointerInputChange3 == null || pointerInputChange3.isConsumed()) {
            return null;
        }
        return pointerInputChange3;
    }

    public static final Object detectDragGestures(PointerInputScope pointerInputScope, Function1 function1, Function0 function0, Function0 function02, Function2 function2, Continuation continuation) {
        Object objAwaitEachGesture = awaitEachGesture(pointerInputScope, new TapGestureDetectorKt$detectTapAndPress$2$1(new ScrollKt$$ExternalSyntheticLambda0((byte) 7), new CancellableContinuationImpl$$ExternalSyntheticLambda0(function1, (byte) 1), function2, function02, new AppBarKt$$ExternalSyntheticLambda8(function0, (byte) 1), (Continuation) null), continuation);
        Unit unit = Unit.INSTANCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objAwaitEachGesture != coroutineSingletons) {
            objAwaitEachGesture = unit;
        }
        return objAwaitEachGesture == coroutineSingletons ? objAwaitEachGesture : unit;
    }

    public static final Object detectHorizontalDragGestures(PointerInputScope pointerInputScope, Function1 function1, Function0 function0, Function0 function02, Function2 function2, Continuation continuation) {
        Object objAwaitEachGesture = awaitEachGesture(pointerInputScope, new TapGestureDetectorKt$detectTapAndPress$2$1((Object) function1, (Function) function2, (Function) function0, (Object) function02, (Continuation) null, (byte) 2), continuation);
        return objAwaitEachGesture == CoroutineSingletons.COROUTINE_SUSPENDED ? objAwaitEachGesture : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0041 -> B:18:0x0044). Please report as a decompilation issue!!! */
    /* renamed from: drag-jO51t88, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m91dragjO51t88(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, long j, Function1 function1, BaseContinuationImpl baseContinuationImpl) {
        DragGestureDetectorKt$drag$1 dragGestureDetectorKt$drag$1;
        CoroutineSingletons coroutineSingletons;
        PointerInputChange pointerInputChange;
        if (baseContinuationImpl instanceof DragGestureDetectorKt$drag$1) {
            dragGestureDetectorKt$drag$1 = (DragGestureDetectorKt$drag$1) baseContinuationImpl;
            int i = dragGestureDetectorKt$drag$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$drag$1.label = i - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$drag$1 = new DragGestureDetectorKt$drag$1(baseContinuationImpl);
            }
        }
        Object objM90defaultAwaitDragOrCancellationImplrnUCldI = dragGestureDetectorKt$drag$1.result;
        int i2 = dragGestureDetectorKt$drag$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM90defaultAwaitDragOrCancellationImplrnUCldI);
            dragGestureDetectorKt$drag$1.L$0 = pointerEventHandlerCoroutine;
            dragGestureDetectorKt$drag$1.L$1 = function1;
            dragGestureDetectorKt$drag$1.label = 1;
            objM90defaultAwaitDragOrCancellationImplrnUCldI = m90defaultAwaitDragOrCancellationImplrnUCldI(pointerEventHandlerCoroutine, j, dragGestureDetectorKt$drag$1);
            coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objM90defaultAwaitDragOrCancellationImplrnUCldI == coroutineSingletons) {
            }
            pointerInputChange = (PointerInputChange) objM90defaultAwaitDragOrCancellationImplrnUCldI;
            if (pointerInputChange == null) {
            }
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Function1 function12 = dragGestureDetectorKt$drag$1.L$1;
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2 = dragGestureDetectorKt$drag$1.L$0;
            ResultKt.throwOnFailure(objM90defaultAwaitDragOrCancellationImplrnUCldI);
            function1 = function12;
            pointerEventHandlerCoroutine = pointerEventHandlerCoroutine2;
            pointerInputChange = (PointerInputChange) objM90defaultAwaitDragOrCancellationImplrnUCldI;
            if (pointerInputChange == null) {
                if (PointerIconKt.changedToUpIgnoreConsumed(pointerInputChange)) {
                    return Boolean.TRUE;
                }
                function1.invoke(pointerInputChange);
                j = pointerInputChange.id;
                dragGestureDetectorKt$drag$1.L$0 = pointerEventHandlerCoroutine;
                dragGestureDetectorKt$drag$1.L$1 = function1;
                dragGestureDetectorKt$drag$1.label = 1;
                objM90defaultAwaitDragOrCancellationImplrnUCldI = m90defaultAwaitDragOrCancellationImplrnUCldI(pointerEventHandlerCoroutine, j, dragGestureDetectorKt$drag$1);
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objM90defaultAwaitDragOrCancellationImplrnUCldI == coroutineSingletons) {
                    return coroutineSingletons;
                }
                pointerInputChange = (PointerInputChange) objM90defaultAwaitDragOrCancellationImplrnUCldI;
                if (pointerInputChange == null) {
                    return Boolean.FALSE;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ef, code lost:
    
        if (r0 == com.yalantis.ucrop.view.CropImageView.DEFAULT_ASPECT_RATIO) goto L56;
     */
    /* JADX WARN: Path cross not found for [B:35:0x00aa, B:46:0x00cd], limit reached: 70 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0076 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x009d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0077 -> B:23:0x007c). Please report as a decompilation issue!!! */
    /* renamed from: horizontalDrag-jO51t88, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m92horizontalDragjO51t88(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, long j, Function1 function1, BaseContinuationImpl baseContinuationImpl) {
        DragGestureDetectorKt$horizontalDrag$1 dragGestureDetectorKt$horizontalDrag$1;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2;
        long j2;
        Orientation orientation;
        DragGestureDetectorKt$horizontalDrag$1 dragGestureDetectorKt$horizontalDrag$12;
        Function1 function12;
        Ref$LongRef ref$LongRef;
        Orientation orientation2;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine3;
        Object objAwaitPointerEvent;
        CoroutineSingletons coroutineSingletons;
        Object obj;
        float fIntBitsToFloat;
        Object obj2;
        if (baseContinuationImpl instanceof DragGestureDetectorKt$horizontalDrag$1) {
            dragGestureDetectorKt$horizontalDrag$1 = (DragGestureDetectorKt$horizontalDrag$1) baseContinuationImpl;
            int i = dragGestureDetectorKt$horizontalDrag$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$horizontalDrag$1.label = i - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$horizontalDrag$1 = new DragGestureDetectorKt$horizontalDrag$1(baseContinuationImpl);
            }
        }
        Object obj3 = dragGestureDetectorKt$horizontalDrag$1.result;
        int i2 = dragGestureDetectorKt$horizontalDrag$1.label;
        PointerInputChange pointerInputChange = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj3);
            pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine;
            j2 = j;
            if (!m93isPointerUpDmW0f2w(SuspendingPointerInputModifierNodeImpl.this.currentEvent, j2)) {
                orientation = Orientation.Horizontal;
                dragGestureDetectorKt$horizontalDrag$12 = dragGestureDetectorKt$horizontalDrag$1;
                function12 = function1;
                ref$LongRef = new Ref$LongRef();
                ref$LongRef.element = j2;
                pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine2;
                orientation2 = orientation;
                dragGestureDetectorKt$horizontalDrag$12.L$0 = function12;
                dragGestureDetectorKt$horizontalDrag$12.L$1 = pointerEventHandlerCoroutine2;
                dragGestureDetectorKt$horizontalDrag$12.L$2 = orientation2;
                dragGestureDetectorKt$horizontalDrag$12.L$3 = pointerEventHandlerCoroutine3;
                dragGestureDetectorKt$horizontalDrag$12.L$4 = ref$LongRef;
                dragGestureDetectorKt$horizontalDrag$12.label = 1;
                objAwaitPointerEvent = pointerEventHandlerCoroutine3.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$horizontalDrag$12);
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objAwaitPointerEvent == coroutineSingletons) {
                }
            }
            return Boolean.valueOf(pointerInputChange == null);
        }
        if (i2 != 1) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        Ref$LongRef ref$LongRef2 = dragGestureDetectorKt$horizontalDrag$1.L$4;
        pointerEventHandlerCoroutine3 = dragGestureDetectorKt$horizontalDrag$1.L$3;
        orientation2 = dragGestureDetectorKt$horizontalDrag$1.L$2;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine4 = dragGestureDetectorKt$horizontalDrag$1.L$1;
        Function1 function13 = dragGestureDetectorKt$horizontalDrag$1.L$0;
        ResultKt.throwOnFailure(obj3);
        dragGestureDetectorKt$horizontalDrag$12 = dragGestureDetectorKt$horizontalDrag$1;
        function12 = function13;
        ref$LongRef = ref$LongRef2;
        PointerEvent pointerEvent = (PointerEvent) obj3;
        List list = pointerEvent.changes;
        int size = list.size();
        int i3 = 0;
        while (true) {
            if (i3 < size) {
                obj = null;
                break;
            }
            obj = list.get(i3);
            if (PointerId.m590equalsimpl0(((PointerInputChange) obj).id, ref$LongRef.element)) {
                break;
            }
            i3++;
        }
        PointerInputChange pointerInputChange2 = (PointerInputChange) obj;
        if (pointerInputChange2 == null) {
            if (PointerIconKt.changedToUpIgnoreConsumed(pointerInputChange2)) {
                List list2 = pointerEvent.changes;
                int size2 = list2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list2.get(i4);
                    if (((PointerInputChange) obj2).pressed) {
                        break;
                    }
                    i4++;
                }
                PointerInputChange pointerInputChange3 = (PointerInputChange) obj2;
                if (pointerInputChange3 != null) {
                    ref$LongRef.element = pointerInputChange3.id;
                    pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine4;
                    dragGestureDetectorKt$horizontalDrag$12.L$0 = function12;
                    dragGestureDetectorKt$horizontalDrag$12.L$1 = pointerEventHandlerCoroutine2;
                    dragGestureDetectorKt$horizontalDrag$12.L$2 = orientation2;
                    dragGestureDetectorKt$horizontalDrag$12.L$3 = pointerEventHandlerCoroutine3;
                    dragGestureDetectorKt$horizontalDrag$12.L$4 = ref$LongRef;
                    dragGestureDetectorKt$horizontalDrag$12.label = 1;
                    objAwaitPointerEvent = pointerEventHandlerCoroutine3.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$horizontalDrag$12);
                    coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (objAwaitPointerEvent == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    pointerEventHandlerCoroutine4 = pointerEventHandlerCoroutine2;
                    obj3 = objAwaitPointerEvent;
                    PointerEvent pointerEvent2 = (PointerEvent) obj3;
                    List list3 = pointerEvent2.changes;
                    int size3 = list3.size();
                    int i32 = 0;
                    while (true) {
                        if (i32 < size3) {
                        }
                        i32++;
                    }
                    PointerInputChange pointerInputChange22 = (PointerInputChange) obj;
                    if (pointerInputChange22 == null) {
                        pointerInputChange22 = null;
                    }
                }
            } else {
                long jPositionChangeInternal = PointerIconKt.positionChangeInternal(pointerInputChange22, true);
                if (orientation2 != null) {
                    fIntBitsToFloat = Float.intBitsToFloat((int) (orientation2 == Orientation.Vertical ? jPositionChangeInternal & 4294967295L : jPositionChangeInternal >> 32));
                } else {
                    fIntBitsToFloat = Offset.m435getDistanceimpl(jPositionChangeInternal);
                }
            }
        }
        if (pointerInputChange22 == null || pointerInputChange22.isConsumed()) {
            pointerInputChange = null;
        } else if (PointerIconKt.changedToUpIgnoreConsumed(pointerInputChange22)) {
            pointerInputChange = pointerInputChange22;
        } else {
            function12.invoke(pointerInputChange22);
            pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine4;
            orientation = orientation2;
            j2 = pointerInputChange22.id;
            ref$LongRef = new Ref$LongRef();
            ref$LongRef.element = j2;
            pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine2;
            orientation2 = orientation;
            dragGestureDetectorKt$horizontalDrag$12.L$0 = function12;
            dragGestureDetectorKt$horizontalDrag$12.L$1 = pointerEventHandlerCoroutine2;
            dragGestureDetectorKt$horizontalDrag$12.L$2 = orientation2;
            dragGestureDetectorKt$horizontalDrag$12.L$3 = pointerEventHandlerCoroutine3;
            dragGestureDetectorKt$horizontalDrag$12.L$4 = ref$LongRef;
            dragGestureDetectorKt$horizontalDrag$12.label = 1;
            objAwaitPointerEvent = pointerEventHandlerCoroutine3.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$horizontalDrag$12);
            coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objAwaitPointerEvent == coroutineSingletons) {
            }
        }
        return Boolean.valueOf(pointerInputChange == null);
    }

    /* renamed from: isPointerUp-DmW0f2w, reason: not valid java name */
    public static final boolean m93isPointerUpDmW0f2w(PointerEvent pointerEvent, long j) {
        Object obj;
        List list = pointerEvent.changes;
        int size = list.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (PointerId.m590equalsimpl0(((PointerInputChange) obj).id, j)) {
                break;
            }
            i++;
        }
        PointerInputChange pointerInputChange = (PointerInputChange) obj;
        if (pointerInputChange != null && pointerInputChange.pressed) {
            z = true;
        }
        return true ^ z;
    }

    /* renamed from: pointerSlop-E8SPZFQ, reason: not valid java name */
    public static final float m94pointerSlopE8SPZFQ(ViewConfiguration viewConfiguration, int i) {
        return i == 2 ? viewConfiguration.getTouchSlop() * 0.0069444445f : viewConfiguration.getTouchSlop();
    }

    /* renamed from: positionChangeInternal-wfG_k4k, reason: not valid java name */
    public static final long m95positionChangeInternalwfG_k4k(IndirectPointerInputChange indirectPointerInputChange, Orientation orientation, IndirectPointerEventPrimaryDirectionalMotionAxis indirectPointerEventPrimaryDirectionalMotionAxis, boolean z) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits;
        long j;
        long j2 = indirectPointerInputChange.previousPosition;
        if (orientation != null) {
            int i = indirectPointerEventPrimaryDirectionalMotionAxis.value;
            if (i == 1) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
            } else if (i == 2) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j2 & 4294967295L));
            }
            if (orientation == Orientation.Horizontal) {
                long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat);
                jFloatToRawIntBits = Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO);
                j = jFloatToRawIntBits2 << 32;
            } else {
                long jFloatToRawIntBits3 = Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO);
                jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
                j = jFloatToRawIntBits3 << 32;
            }
            j2 = j | (jFloatToRawIntBits & 4294967295L);
        }
        long jM438minusMKHz9U = Offset.m438minusMKHz9U(m96primaryAxisPosition_bfSUIo(indirectPointerInputChange, orientation, indirectPointerEventPrimaryDirectionalMotionAxis), j2);
        if (z || !indirectPointerInputChange.isConsumed) {
            return jM438minusMKHz9U;
        }
        return 0L;
    }

    /* renamed from: primaryAxisPosition-_bfSUIo, reason: not valid java name */
    public static final long m96primaryAxisPosition_bfSUIo(IndirectPointerInputChange indirectPointerInputChange, Orientation orientation, IndirectPointerEventPrimaryDirectionalMotionAxis indirectPointerEventPrimaryDirectionalMotionAxis) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits;
        long j;
        if (orientation == null) {
            return indirectPointerInputChange.position;
        }
        int i = indirectPointerEventPrimaryDirectionalMotionAxis.value;
        if (i == 1) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (indirectPointerInputChange.position >> 32));
        } else {
            if (i != 2) {
                return indirectPointerInputChange.position;
            }
            fIntBitsToFloat = Float.intBitsToFloat((int) (indirectPointerInputChange.position & 4294967295L));
        }
        if (orientation == Orientation.Horizontal) {
            long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat);
            jFloatToRawIntBits = Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO);
            j = jFloatToRawIntBits2 << 32;
        } else {
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO);
            jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
            j = jFloatToRawIntBits3 << 32;
        }
        return j | (4294967295L & jFloatToRawIntBits);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x0453 -> B:92:0x0401). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:118:0x0491 -> B:165:0x0600). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:161:0x05ea -> B:162:0x05f1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:168:0x061a -> B:86:0x03da). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:178:0x0688 -> B:179:0x0691). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x024c -> B:32:0x0250). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x02ef -> B:32:0x0250). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0347 -> B:78:0x03b4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x03a1 -> B:75:0x03a8). Please report as a decompilation issue!!! */
    public static final java.lang.Object processDragGesture(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine r28, androidx.compose.ui.input.pointer.PointerInputChange r29, androidx.compose.foundation.ScrollKt$$ExternalSyntheticLambda0 r30, kotlinx.coroutines.CancellableContinuationImpl$$ExternalSyntheticLambda0 r31, kotlin.jvm.functions.Function2 r32, kotlin.jvm.functions.Function0 r33, androidx.compose.material3.AppBarKt$$ExternalSyntheticLambda8 r34, kotlin.coroutines.jvm.internal.BaseContinuationImpl r35) {
        /*
            Method dump skipped, instructions count: 1896
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ScrollableKt.processDragGesture(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine, androidx.compose.ui.input.pointer.PointerInputChange, androidx.compose.foundation.ScrollKt$$ExternalSyntheticLambda0, kotlinx.coroutines.CancellableContinuationImpl$$ExternalSyntheticLambda0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, androidx.compose.material3.AppBarKt$$ExternalSyntheticLambda8, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object restartable(Function0 function0, Function2 function2, ContinuationImpl continuationImpl) {
        AnchoredDraggableKt$restartable$1 anchoredDraggableKt$restartable$1;
        if (continuationImpl instanceof AnchoredDraggableKt$restartable$1) {
            anchoredDraggableKt$restartable$1 = (AnchoredDraggableKt$restartable$1) continuationImpl;
            int i = anchoredDraggableKt$restartable$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anchoredDraggableKt$restartable$1.label = i - Integer.MIN_VALUE;
            } else {
                anchoredDraggableKt$restartable$1 = new AnchoredDraggableKt$restartable$1(continuationImpl);
            }
        }
        Object obj = anchoredDraggableKt$restartable$1.result;
        int i2 = anchoredDraggableKt$restartable$1.label;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                RealImageLoader.AnonymousClass2 anonymousClass2 = new RealImageLoader.AnonymousClass2(function0, function2, continuation, (byte) 7);
                anchoredDraggableKt$restartable$1.label = 1;
                Object objCoroutineScope = AwaitKt.coroutineScope(anonymousClass2, anchoredDraggableKt$restartable$1);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objCoroutineScope == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (AnchoredDragFinishedSignal unused) {
        }
        return Unit.INSTANCE;
    }

    public static Modifier scrollable$default(TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1 textFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1, Orientation orientation, boolean z, boolean z2, MutableInteractionSourceImpl mutableInteractionSourceImpl) {
        return new ScrollableElement(textFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1, orientation, z, z2, mutableInteractionSourceImpl);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: semanticsScrollBy-d-4ec7I, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m97semanticsScrollByd4ec7I(ScrollingLogic scrollingLogic, long j, ContinuationImpl continuationImpl) {
        ScrollableKt$semanticsScrollBy$1 scrollableKt$semanticsScrollBy$1;
        Ref$FloatRef ref$FloatRef;
        ScrollingLogic scrollingLogic2;
        if (continuationImpl instanceof ScrollableKt$semanticsScrollBy$1) {
            scrollableKt$semanticsScrollBy$1 = (ScrollableKt$semanticsScrollBy$1) continuationImpl;
            int i = scrollableKt$semanticsScrollBy$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                scrollableKt$semanticsScrollBy$1.label = i - Integer.MIN_VALUE;
            } else {
                scrollableKt$semanticsScrollBy$1 = new ScrollableKt$semanticsScrollBy$1(continuationImpl);
            }
        }
        Object obj = scrollableKt$semanticsScrollBy$1.result;
        int i2 = scrollableKt$semanticsScrollBy$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ref$FloatRef = new Ref$FloatRef();
            ScrollableKt$semanticsScrollBy$2 scrollableKt$semanticsScrollBy$2 = new ScrollableKt$semanticsScrollBy$2(scrollingLogic, j, ref$FloatRef, (Continuation) null);
            scrollableKt$semanticsScrollBy$1.L$0 = scrollingLogic;
            scrollableKt$semanticsScrollBy$1.L$1 = ref$FloatRef;
            scrollableKt$semanticsScrollBy$1.label = 1;
            Object objScroll = scrollingLogic.scroll(MutatePriority.Default, scrollableKt$semanticsScrollBy$2, scrollableKt$semanticsScrollBy$1);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objScroll == coroutineSingletons) {
                return coroutineSingletons;
            }
            scrollingLogic2 = scrollingLogic;
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Ref$FloatRef ref$FloatRef2 = scrollableKt$semanticsScrollBy$1.L$1;
            ScrollingLogic scrollingLogic3 = scrollableKt$semanticsScrollBy$1.L$0;
            ResultKt.throwOnFailure(obj);
            ref$FloatRef = ref$FloatRef2;
            scrollingLogic2 = scrollingLogic3;
        }
        return new Offset(scrollingLogic2.m106toOffsettuRUvjQ(ref$FloatRef.element));
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f8, code lost:
    
        if (r0 == com.yalantis.ucrop.view.CropImageView.DEFAULT_ASPECT_RATIO) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0078 -> B:23:0x007d). Please report as a decompilation issue!!! */
    /* renamed from: verticalDrag-jO51t88, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m98verticalDragjO51t88(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, long j, Function1 function1, BaseContinuationImpl baseContinuationImpl) {
        DragGestureDetectorKt$verticalDrag$1 dragGestureDetectorKt$verticalDrag$1;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2;
        long j2;
        DragGestureDetectorKt$verticalDrag$1 dragGestureDetectorKt$verticalDrag$12;
        Orientation orientation;
        Function1 function12;
        int i;
        Ref$LongRef ref$LongRef;
        Orientation orientation2;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine3;
        Object objAwaitPointerEvent;
        CoroutineSingletons coroutineSingletons;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine4;
        Object obj;
        float fIntBitsToFloat;
        Object obj2;
        if (baseContinuationImpl instanceof DragGestureDetectorKt$verticalDrag$1) {
            dragGestureDetectorKt$verticalDrag$1 = (DragGestureDetectorKt$verticalDrag$1) baseContinuationImpl;
            int i2 = dragGestureDetectorKt$verticalDrag$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$verticalDrag$1.label = i2 - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$verticalDrag$1 = new DragGestureDetectorKt$verticalDrag$1(baseContinuationImpl);
            }
        }
        Object obj3 = dragGestureDetectorKt$verticalDrag$1.result;
        int i3 = dragGestureDetectorKt$verticalDrag$1.label;
        Orientation orientation3 = Orientation.Vertical;
        PointerInputChange pointerInputChange = null;
        int i4 = 1;
        if (i3 != 0) {
            if (i3 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Ref$LongRef ref$LongRef2 = dragGestureDetectorKt$verticalDrag$1.L$4;
            pointerEventHandlerCoroutine3 = dragGestureDetectorKt$verticalDrag$1.L$3;
            orientation2 = dragGestureDetectorKt$verticalDrag$1.L$2;
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine5 = dragGestureDetectorKt$verticalDrag$1.L$1;
            Function1 function13 = dragGestureDetectorKt$verticalDrag$1.L$0;
            ResultKt.throwOnFailure(obj3);
            dragGestureDetectorKt$verticalDrag$12 = dragGestureDetectorKt$verticalDrag$1;
            function12 = function13;
            ref$LongRef = ref$LongRef2;
            PointerEvent pointerEvent = (PointerEvent) obj3;
            List list = pointerEvent.changes;
            int size = list.size();
            int i5 = 0;
            while (true) {
                if (i5 < size) {
                    pointerEventHandlerCoroutine4 = pointerEventHandlerCoroutine3;
                    obj = null;
                    break;
                }
                obj = list.get(i5);
                pointerEventHandlerCoroutine4 = pointerEventHandlerCoroutine3;
                if (PointerId.m590equalsimpl0(((PointerInputChange) obj).id, ref$LongRef.element)) {
                    break;
                }
                i5++;
                pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine4;
            }
            PointerInputChange pointerInputChange2 = (PointerInputChange) obj;
            if (pointerInputChange2 == null) {
                if (PointerIconKt.changedToUpIgnoreConsumed(pointerInputChange2)) {
                    List list2 = pointerEvent.changes;
                    int size2 = list2.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= size2) {
                            obj2 = null;
                            break;
                        }
                        obj2 = list2.get(i6);
                        if (((PointerInputChange) obj2).pressed) {
                            break;
                        }
                        i6++;
                    }
                    PointerInputChange pointerInputChange3 = (PointerInputChange) obj2;
                    if (pointerInputChange3 != null) {
                        ref$LongRef.element = pointerInputChange3.id;
                        i = 1;
                    }
                } else {
                    i = 1;
                    long jPositionChangeInternal = PointerIconKt.positionChangeInternal(pointerInputChange2, true);
                    if (orientation2 != null) {
                        fIntBitsToFloat = Float.intBitsToFloat((int) (orientation2 == orientation3 ? jPositionChangeInternal & 4294967295L : jPositionChangeInternal >> 32));
                    } else {
                        fIntBitsToFloat = Offset.m435getDistanceimpl(jPositionChangeInternal);
                    }
                }
                pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine4;
                pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine5;
                i4 = i;
                dragGestureDetectorKt$verticalDrag$12.L$0 = function12;
                dragGestureDetectorKt$verticalDrag$12.L$1 = pointerEventHandlerCoroutine2;
                dragGestureDetectorKt$verticalDrag$12.L$2 = orientation2;
                dragGestureDetectorKt$verticalDrag$12.L$3 = pointerEventHandlerCoroutine3;
                dragGestureDetectorKt$verticalDrag$12.L$4 = ref$LongRef;
                dragGestureDetectorKt$verticalDrag$12.label = i4;
                objAwaitPointerEvent = pointerEventHandlerCoroutine3.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$verticalDrag$12);
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objAwaitPointerEvent == coroutineSingletons) {
                    return coroutineSingletons;
                }
                pointerEventHandlerCoroutine5 = pointerEventHandlerCoroutine2;
                obj3 = objAwaitPointerEvent;
                PointerEvent pointerEvent2 = (PointerEvent) obj3;
                List list3 = pointerEvent2.changes;
                int size3 = list3.size();
                int i52 = 0;
                while (true) {
                    if (i52 < size3) {
                    }
                    i52++;
                    pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine4;
                }
                PointerInputChange pointerInputChange22 = (PointerInputChange) obj;
                if (pointerInputChange22 == null) {
                    pointerInputChange22 = null;
                }
            }
            i = 1;
            if (pointerInputChange22 == null || pointerInputChange22.isConsumed()) {
                pointerInputChange = null;
            } else if (PointerIconKt.changedToUpIgnoreConsumed(pointerInputChange22)) {
                pointerInputChange = pointerInputChange22;
            } else {
                function12.invoke(pointerInputChange22);
                pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine5;
                i4 = i;
                orientation = orientation2;
                j2 = pointerInputChange22.id;
                ref$LongRef = new Ref$LongRef();
                ref$LongRef.element = j2;
                pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine2;
                orientation2 = orientation;
                dragGestureDetectorKt$verticalDrag$12.L$0 = function12;
                dragGestureDetectorKt$verticalDrag$12.L$1 = pointerEventHandlerCoroutine2;
                dragGestureDetectorKt$verticalDrag$12.L$2 = orientation2;
                dragGestureDetectorKt$verticalDrag$12.L$3 = pointerEventHandlerCoroutine3;
                dragGestureDetectorKt$verticalDrag$12.L$4 = ref$LongRef;
                dragGestureDetectorKt$verticalDrag$12.label = i4;
                objAwaitPointerEvent = pointerEventHandlerCoroutine3.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$verticalDrag$12);
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objAwaitPointerEvent == coroutineSingletons) {
                }
            }
            return Boolean.valueOf(pointerInputChange == null ? i : 0);
        }
        ResultKt.throwOnFailure(obj3);
        pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine;
        j2 = j;
        if (m93isPointerUpDmW0f2w(SuspendingPointerInputModifierNodeImpl.this.currentEvent, j2)) {
            i = 1;
            return Boolean.valueOf(pointerInputChange == null ? i : 0);
        }
        dragGestureDetectorKt$verticalDrag$12 = dragGestureDetectorKt$verticalDrag$1;
        orientation = orientation3;
        function12 = function1;
        ref$LongRef = new Ref$LongRef();
        ref$LongRef.element = j2;
        pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine2;
        orientation2 = orientation;
        dragGestureDetectorKt$verticalDrag$12.L$0 = function12;
        dragGestureDetectorKt$verticalDrag$12.L$1 = pointerEventHandlerCoroutine2;
        dragGestureDetectorKt$verticalDrag$12.L$2 = orientation2;
        dragGestureDetectorKt$verticalDrag$12.L$3 = pointerEventHandlerCoroutine3;
        dragGestureDetectorKt$verticalDrag$12.L$4 = ref$LongRef;
        dragGestureDetectorKt$verticalDrag$12.label = i4;
        objAwaitPointerEvent = pointerEventHandlerCoroutine3.awaitPointerEvent(PointerEventPass.Main, dragGestureDetectorKt$verticalDrag$12);
        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objAwaitPointerEvent == coroutineSingletons) {
        }
    }
}
