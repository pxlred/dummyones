package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class DragGestureDetectorKt$awaitLongPressOrCancellation$2 extends RestrictedSuspendLambda implements Function2 {
    public final /* synthetic */ Ref$ObjectRef $currentDown;
    public final /* synthetic */ Ref$BooleanRef $deepPress;
    public final /* synthetic */ Ref$ObjectRef $longPress;
    public int I$0;
    public /* synthetic */ Object L$0;
    public PointerEvent L$1;
    public byte label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragGestureDetectorKt$awaitLongPressOrCancellation$2(Ref$BooleanRef ref$BooleanRef, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Continuation continuation) {
        super(2, continuation);
        this.$deepPress = ref$BooleanRef;
        this.$currentDown = ref$ObjectRef;
        this.$longPress = ref$ObjectRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DragGestureDetectorKt$awaitLongPressOrCancellation$2 dragGestureDetectorKt$awaitLongPressOrCancellation$2 = new DragGestureDetectorKt$awaitLongPressOrCancellation$2(this.$deepPress, this.$currentDown, this.$longPress, continuation);
        dragGestureDetectorKt$awaitLongPressOrCancellation$2.L$0 = obj;
        return dragGestureDetectorKt$awaitLongPressOrCancellation$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DragGestureDetectorKt$awaitLongPressOrCancellation$2) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        r1 = 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ce A[EDGE_INSN: B:69:0x00ce->B:45:0x00ce BREAK  A[LOOP:0: B:40:0x00bb->B:44:0x00cb], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00af -> B:39:0x00b2). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine;
        byte b;
        Object objAwaitPointerEvent;
        byte b2;
        PointerEvent pointerEvent;
        int size;
        int i;
        int size2;
        int i2;
        byte b3;
        Object objAwaitPointerEvent2;
        Object obj2;
        Object obj3;
        byte b4 = this.label;
        PointerEvent pointerEvent2 = null;
        byte b5 = 2;
        byte b6 = 1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (b4 == 0) {
            ResultKt.throwOnFailure(obj);
            pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
            b = 0;
            if (b != 0) {
            }
        } else {
            if (b4 == 1) {
                ?? r1 = this.I$0;
                pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                ResultKt.throwOnFailure(obj);
                objAwaitPointerEvent = obj;
                b2 = r1;
                pointerEvent = (PointerEvent) objAwaitPointerEvent;
                List list = pointerEvent.changes;
                size = list.size();
                i = 0;
                while (true) {
                    if (i >= size) {
                    }
                    i++;
                }
                List list2 = pointerEvent.changes;
                size2 = list2.size();
                while (i2 < size2) {
                }
                if (pointerEvent.classification != b5) {
                }
                this.L$0 = pointerEventHandlerCoroutine;
                this.L$1 = pointerEvent;
                this.I$0 = b3;
                this.label = b5;
                objAwaitPointerEvent2 = pointerEventHandlerCoroutine.awaitPointerEvent(PointerEventPass.Final, this);
                if (objAwaitPointerEvent2 != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (b4 != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ?? r12 = this.I$0;
            PointerEvent pointerEvent3 = this.L$1;
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
            ResultKt.throwOnFailure(obj);
            ?? r4 = true;
            objAwaitPointerEvent2 = obj;
            byte b7 = r12;
            List list3 = ((PointerEvent) objAwaitPointerEvent2).changes;
            int size3 = list3.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size3) {
                    break;
                }
                if (((PointerInputChange) list3.get(i3)).isConsumed()) {
                    b7 = r4;
                    break;
                }
                i3++;
            }
            Ref$ObjectRef ref$ObjectRef = this.$currentDown;
            boolean zM93isPointerUpDmW0f2w = ScrollableKt.m93isPointerUpDmW0f2w(pointerEvent3, ((PointerInputChange) ref$ObjectRef.element).id);
            List list4 = pointerEvent3.changes;
            Ref$ObjectRef ref$ObjectRef2 = this.$longPress;
            if (!zM93isPointerUpDmW0f2w) {
                int size4 = list4.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size4) {
                        obj3 = pointerEvent2;
                        break;
                    }
                    obj3 = list4.get(i4);
                    if (((PointerInputChange) obj3).pressed) {
                        break;
                    }
                    i4++;
                }
                PointerInputChange pointerInputChange = (PointerInputChange) obj3;
                if (pointerInputChange == null) {
                    byte b8 = r4;
                    b6 = b8;
                    pointerEventHandlerCoroutine = pointerEventHandlerCoroutine2;
                    b = b8;
                    if (b != 0) {
                        return Unit.INSTANCE;
                    }
                    this.L$0 = pointerEventHandlerCoroutine;
                    this.L$1 = pointerEvent2;
                    this.I$0 = b;
                    this.label = b6;
                    objAwaitPointerEvent = pointerEventHandlerCoroutine.awaitPointerEvent(PointerEventPass.Main, this);
                    b2 = b;
                    if (objAwaitPointerEvent != coroutineSingletons) {
                        pointerEvent = (PointerEvent) objAwaitPointerEvent;
                        List list5 = pointerEvent.changes;
                        size = list5.size();
                        i = 0;
                        while (true) {
                            if (i >= size) {
                                b2 = b6;
                                break;
                            }
                            if (!PointerIconKt.changedToUpIgnoreConsumed((PointerInputChange) list5.get(i))) {
                                break;
                            }
                            i++;
                        }
                        List list22 = pointerEvent.changes;
                        size2 = list22.size();
                        for (i2 = 0; i2 < size2; i2++) {
                            PointerInputChange pointerInputChange2 = (PointerInputChange) list22.get(i2);
                            if (pointerInputChange2.isConsumed() || PointerIconKt.m588isOutOfBoundsjwHxaWs(pointerInputChange2, SuspendingPointerInputModifierNodeImpl.this.boundsSize, pointerEventHandlerCoroutine.m593getExtendedTouchPaddingNHjbRc())) {
                                break;
                            }
                        }
                        if (pointerEvent.classification != b5) {
                            r4 = true;
                            this.$deepPress.element = true;
                            b3 = 1;
                        } else {
                            r4 = true;
                            b3 = b2;
                        }
                        this.L$0 = pointerEventHandlerCoroutine;
                        this.L$1 = pointerEvent;
                        this.I$0 = b3;
                        this.label = b5;
                        objAwaitPointerEvent2 = pointerEventHandlerCoroutine.awaitPointerEvent(PointerEventPass.Final, this);
                        if (objAwaitPointerEvent2 != coroutineSingletons) {
                            pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine;
                            pointerEvent3 = pointerEvent;
                            b7 = b3;
                            List list32 = ((PointerEvent) objAwaitPointerEvent2).changes;
                            int size32 = list32.size();
                            int i32 = 0;
                            while (true) {
                                if (i32 >= size32) {
                                }
                                i32++;
                            }
                            Ref$ObjectRef ref$ObjectRef3 = this.$currentDown;
                            boolean zM93isPointerUpDmW0f2w2 = ScrollableKt.m93isPointerUpDmW0f2w(pointerEvent3, ((PointerInputChange) ref$ObjectRef3.element).id);
                            List list42 = pointerEvent3.changes;
                            Ref$ObjectRef ref$ObjectRef22 = this.$longPress;
                            if (!zM93isPointerUpDmW0f2w2) {
                                int size5 = list42.size();
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= size5) {
                                        obj2 = null;
                                        break;
                                    }
                                    obj2 = list42.get(i5);
                                    if (PointerId.m590equalsimpl0(((PointerInputChange) obj2).id, ((PointerInputChange) ref$ObjectRef3.element).id)) {
                                        break;
                                    }
                                    i5++;
                                }
                                ref$ObjectRef22.element = obj2;
                            }
                        }
                    }
                    return coroutineSingletons;
                }
                ref$ObjectRef3.element = pointerInputChange;
                ref$ObjectRef22.element = pointerInputChange;
            }
            pointerEventHandlerCoroutine = pointerEventHandlerCoroutine2;
            pointerEvent2 = null;
            b5 = 2;
            b6 = 1;
            b = b7;
            if (b != 0) {
            }
        }
    }
}
