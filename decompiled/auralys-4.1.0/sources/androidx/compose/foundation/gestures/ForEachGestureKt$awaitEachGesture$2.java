package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.LongPressResult;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.AwaitKt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class ForEachGestureKt$awaitEachGesture$2 extends RestrictedSuspendLambda implements Function2 {
    public final /* synthetic */ Object $block;
    public Object $currentContext;
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object L$0;
    public byte label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ForEachGestureKt$awaitEachGesture$2(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$currentContext = obj;
        this.$block = obj2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.$block;
        switch (b) {
            case 0:
                ForEachGestureKt$awaitEachGesture$2 forEachGestureKt$awaitEachGesture$2 = new ForEachGestureKt$awaitEachGesture$2((CoroutineContext) this.$currentContext, (Function2) obj2, continuation, (byte) 0);
                forEachGestureKt$awaitEachGesture$2.L$0 = obj;
                return forEachGestureKt$awaitEachGesture$2;
            case 1:
                ForEachGestureKt$awaitEachGesture$2 forEachGestureKt$awaitEachGesture$22 = new ForEachGestureKt$awaitEachGesture$2((PointerEventPass) this.$currentContext, (Ref$ObjectRef) obj2, continuation, (byte) 1);
                forEachGestureKt$awaitEachGesture$22.L$0 = obj;
                return forEachGestureKt$awaitEachGesture$22;
            default:
                ForEachGestureKt$awaitEachGesture$2 forEachGestureKt$awaitEachGesture$23 = new ForEachGestureKt$awaitEachGesture$2((TextDragObserver) obj2, continuation);
                forEachGestureKt$awaitEachGesture$23.L$0 = obj;
                return forEachGestureKt$awaitEachGesture$23;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj;
        Continuation continuation = (Continuation) obj2;
        switch (b) {
        }
        return ((ForEachGestureKt$awaitEachGesture$2) create(pointerEventHandlerCoroutine, continuation)).invokeSuspend(unit);
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:?, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004a, code lost:
    
        if (r2 == r7) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0065, code lost:
    
        if (r5 != r7) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x012a, code lost:
    
        if (r3 == r7) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cf A[PHI: r0 r4 r5
      0x00cf: PHI (r0v20 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine) = 
      (r0v23 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine)
      (r0v26 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine)
     binds: [B:37:0x00cc, B:34:0x00af] A[DONT_GENERATE, DONT_INLINE]
      0x00cf: PHI (r4v6 kotlin.Unit) = (r4v9 kotlin.Unit), (r4v0 kotlin.Unit) binds: [B:37:0x00cc, B:34:0x00af] A[DONT_GENERATE, DONT_INLINE]
      0x00cf: PHI (r5v9 java.lang.Object) = (r5v15 java.lang.Object), (r5v19 java.lang.Object) binds: [B:37:0x00cc, B:34:0x00af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a2 A[PHI: r5
      0x01a2: PHI (r5v3 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine) = 
      (r5v1 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine)
      (r5v2 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine)
      (r5v4 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine)
      (r5v8 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine)
     binds: [B:98:0x01cf, B:93:0x01be, B:86:0x01a1, B:78:0x018b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a8 A[Catch: CancellationException -> 0x018f, TRY_ENTER, TryCatch #0 {CancellationException -> 0x018f, blocks: (B:89:0x01a8, B:92:0x01b6, B:78:0x018b, B:83:0x0196), top: B:103:0x0171 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0065 -> B:18:0x0069). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x012a -> B:59:0x012e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x01be -> B:87:0x01a2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:98:0x01cf -> B:87:0x01a2). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2;
        Object objAwaitPointerEvent;
        int size;
        int i;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine3;
        Object objAwaitFirstDown$default;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine4;
        PointerInputChange pointerInputChange;
        Object objAwaitPointerEvent2;
        byte b = this.$r8$classId;
        PointerEventPass pointerEventPass = PointerEventPass.Final;
        Unit unit = Unit.INSTANCE;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine5 = null;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Object obj2 = this.$block;
        switch (b) {
            case 0:
                CoroutineContext coroutineContext = (CoroutineContext) this.$currentContext;
                byte b2 = this.label;
                try {
                } catch (CancellationException e) {
                    if (!AwaitKt.isActive(coroutineContext)) {
                        throw e;
                    }
                    this.L$0 = pointerEventHandlerCoroutine5;
                    this.label = (byte) 3;
                    if (ScrollableKt.awaitAllPointersUp(pointerEventHandlerCoroutine5, pointerEventPass, this) != coroutineSingletons) {
                    }
                }
                if (b2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                } else {
                    if (b2 == 1) {
                        pointerEventHandlerCoroutine5 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        this.L$0 = pointerEventHandlerCoroutine5;
                        this.label = (byte) 2;
                        if (ScrollableKt.awaitAllPointersUp(pointerEventHandlerCoroutine5, pointerEventPass, this) != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                    if (b2 == 2) {
                        pointerEventHandlerCoroutine5 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        if (AwaitKt.isActive(coroutineContext)) {
                            this.L$0 = pointerEventHandlerCoroutine5;
                            this.label = (byte) 1;
                            if (((Function2) obj2).invoke(pointerEventHandlerCoroutine5, this) != coroutineSingletons) {
                                this.L$0 = pointerEventHandlerCoroutine5;
                                this.label = (byte) 2;
                                if (ScrollableKt.awaitAllPointersUp(pointerEventHandlerCoroutine5, pointerEventPass, this) != coroutineSingletons) {
                                    if (AwaitKt.isActive(coroutineContext)) {
                                        return unit;
                                    }
                                }
                            }
                            return coroutineSingletons;
                        }
                    } else {
                        if (b2 != 3) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                }
                pointerEventHandlerCoroutine5 = pointerEventHandlerCoroutine;
                if (AwaitKt.isActive(coroutineContext)) {
                }
            case 1:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj2;
                byte b3 = this.label;
                LongPressResult.Canceled canceled = LongPressResult.Canceled.INSTANCE;
                if (b3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    pointerEventHandlerCoroutine2 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                    PointerEventPass pointerEventPass2 = (PointerEventPass) this.$currentContext;
                    this.L$0 = pointerEventHandlerCoroutine2;
                    this.label = (byte) 1;
                    objAwaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(pointerEventPass2, this);
                    if (objAwaitPointerEvent != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (b3 == 1) {
                    pointerEventHandlerCoroutine2 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objAwaitPointerEvent = obj;
                    PointerEvent pointerEvent = (PointerEvent) objAwaitPointerEvent;
                    List list = pointerEvent.changes;
                    size = list.size();
                    i = 0;
                    while (true) {
                        if (i >= size) {
                        }
                        i++;
                    }
                    return coroutineSingletons;
                }
                if (b3 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                pointerEventHandlerCoroutine2 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                ResultKt.throwOnFailure(obj);
                Object objAwaitPointerEvent3 = obj;
                Unit unit2 = unit;
                List list2 = ((PointerEvent) objAwaitPointerEvent3).changes;
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    if (((PointerInputChange) list2.get(i2)).isConsumed()) {
                        ref$ObjectRef.element = canceled;
                        return unit2;
                    }
                }
                unit = unit2;
                PointerEventPass pointerEventPass22 = (PointerEventPass) this.$currentContext;
                this.L$0 = pointerEventHandlerCoroutine2;
                this.label = (byte) 1;
                objAwaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(pointerEventPass22, this);
                if (objAwaitPointerEvent != coroutineSingletons) {
                    PointerEvent pointerEvent2 = (PointerEvent) objAwaitPointerEvent;
                    List list3 = pointerEvent2.changes;
                    size = list3.size();
                    i = 0;
                    while (true) {
                        if (i >= size) {
                            unit2 = unit;
                            ref$ObjectRef.element = new LongPressResult.Released((PointerInputChange) list3.get(0));
                        } else if (PointerIconKt.changedToUp((PointerInputChange) list3.get(i))) {
                            i++;
                        } else if (pointerEvent2.classification != 2) {
                            int size3 = list3.size();
                            int i3 = 0;
                            while (i3 < size3) {
                                PointerInputChange pointerInputChange2 = (PointerInputChange) list3.get(i3);
                                if (pointerInputChange2.isConsumed()) {
                                    unit2 = unit;
                                } else {
                                    unit2 = unit;
                                    if (!PointerIconKt.m588isOutOfBoundsjwHxaWs(pointerInputChange2, SuspendingPointerInputModifierNodeImpl.this.boundsSize, pointerEventHandlerCoroutine2.m593getExtendedTouchPaddingNHjbRc())) {
                                        i3++;
                                        unit = unit2;
                                    }
                                }
                                ref$ObjectRef.element = canceled;
                            }
                            unit2 = unit;
                            this.L$0 = pointerEventHandlerCoroutine2;
                            this.label = (byte) 2;
                            objAwaitPointerEvent3 = pointerEventHandlerCoroutine2.awaitPointerEvent(pointerEventPass, this);
                            break;
                        } else {
                            ref$ObjectRef.element = LongPressResult.Success.INSTANCE;
                            unit2 = unit;
                        }
                    }
                }
                return coroutineSingletons;
            default:
                TextDragObserver textDragObserver = (TextDragObserver) obj2;
                byte b4 = this.label;
                if (b4 == 0) {
                    ResultKt.throwOnFailure(obj);
                    pointerEventHandlerCoroutine3 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                    this.L$0 = pointerEventHandlerCoroutine3;
                    this.label = (byte) 1;
                    objAwaitFirstDown$default = TapGestureDetectorKt.awaitFirstDown$default(pointerEventHandlerCoroutine3, this, 2);
                    break;
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        pointerInputChange = (PointerInputChange) this.$currentContext;
                        pointerEventHandlerCoroutine4 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objAwaitPointerEvent2 = obj;
                        List list4 = ((PointerEvent) objAwaitPointerEvent2).changes;
                        int size4 = list4.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            PointerInputChange pointerInputChange3 = (PointerInputChange) list4.get(i4);
                            if (PointerId.m590equalsimpl0(pointerInputChange3.id, pointerInputChange.id) && pointerInputChange3.pressed) {
                                this.L$0 = pointerEventHandlerCoroutine4;
                                this.$currentContext = pointerInputChange;
                                this.label = (byte) 2;
                                objAwaitPointerEvent2 = pointerEventHandlerCoroutine4.awaitPointerEvent(PointerEventPass.Main, this);
                                break;
                            }
                        }
                        textDragObserver.onUp();
                        return unit;
                    }
                    pointerEventHandlerCoroutine3 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objAwaitFirstDown$default = obj;
                }
                PointerInputChange pointerInputChange4 = (PointerInputChange) objAwaitFirstDown$default;
                long j = pointerInputChange4.position;
                textDragObserver.mo200onDownk4lQ0M();
                pointerEventHandlerCoroutine4 = pointerEventHandlerCoroutine3;
                pointerInputChange = pointerInputChange4;
                this.L$0 = pointerEventHandlerCoroutine4;
                this.$currentContext = pointerInputChange;
                this.label = (byte) 2;
                objAwaitPointerEvent2 = pointerEventHandlerCoroutine4.awaitPointerEvent(PointerEventPass.Main, this);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForEachGestureKt$awaitEachGesture$2(TextDragObserver textDragObserver, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 2;
        this.$block = textDragObserver;
    }
}
