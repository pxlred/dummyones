package androidx.compose.foundation.gestures;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.LongPressResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.datastore.core.SimpleActor$offer$2;
import coil3.RealImageLoader$execute$result$1;
import coil3.compose.AsyncImagePainter;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.StandaloneCoroutine;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class TapGestureDetectorKt {
    public static final DraggableKt$NoOpOnDragStarted$1 NoPressGesture = new DraggableKt$NoOpOnDragStarted$1(3, null, 2);

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2, reason: invalid class name */
    public final class AnonymousClass2 extends ContinuationImpl {
        public SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine L$0;
        public PointerEventPass L$1;
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TapGestureDetectorKt.awaitFirstDown(null, false, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$consumeUntilUp$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine L$0;
        public int label;
        public /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TapGestureDetectorKt.consumeUntilUp(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$processTapGesture$1, reason: invalid class name and case insensitive filesystem */
    public final class C00221 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Function1 L$3;
        public Object L$4;
        public Object L$5;
        public Object L$6;
        public Object L$7;
        public Object L$8;
        public int label;
        public /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TapGestureDetectorKt.processTapGesture(null, null, null, null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$processTapGesture$2, reason: invalid class name and case insensitive filesystem */
    public final class C00232 extends SuspendLambda implements Function2 {
        public final /* synthetic */ PointerInputChange $down;
        public final /* synthetic */ Function3 $onPress;
        public final /* synthetic */ PressGestureScopeImpl $pressScope;
        public final /* synthetic */ byte $r8$classId;
        public boolean label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ C00232(Function3 function3, PressGestureScopeImpl pressGestureScopeImpl, PointerInputChange pointerInputChange, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.$onPress = function3;
            this.$pressScope = pressGestureScopeImpl;
            this.$down = pointerInputChange;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    return new C00232(this.$onPress, this.$pressScope, this.$down, continuation, (byte) 0);
                default:
                    return new C00232(this.$onPress, this.$pressScope, this.$down, continuation, (byte) 1);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            CoroutineScope coroutineScope = (CoroutineScope) obj;
            Continuation continuation = (Continuation) obj2;
            switch (b) {
            }
            return ((C00232) create(coroutineScope, continuation)).invokeSuspend(unit);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            PointerInputChange pointerInputChange = this.$down;
            PressGestureScopeImpl pressGestureScopeImpl = this.$pressScope;
            Function3 function3 = this.$onPress;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            switch (b) {
                case 0:
                    boolean z = this.label;
                    if (!z) {
                        ResultKt.throwOnFailure(obj);
                        Offset offset = new Offset(pointerInputChange.position);
                        this.label = true;
                        if (function3.invoke(pressGestureScopeImpl, offset, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                default:
                    boolean z2 = this.label;
                    if (!z2) {
                        ResultKt.throwOnFailure(obj);
                        Offset offset2 = new Offset(pointerInputChange.position);
                        this.label = true;
                        if (function3.invoke(pressGestureScopeImpl, offset2, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
            }
            return coroutineSingletons;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$processTapGesture$3, reason: invalid class name */
    public final class AnonymousClass3 extends SuspendLambda implements Function2 {
        public final /* synthetic */ PressGestureScopeImpl $pressScope;
        public final /* synthetic */ byte $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass3(PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.$pressScope = pressGestureScopeImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            PressGestureScopeImpl pressGestureScopeImpl = this.$pressScope;
            switch (b) {
                case 0:
                    return new AnonymousClass3(pressGestureScopeImpl, continuation, (byte) 0);
                case 1:
                    return new AnonymousClass3(pressGestureScopeImpl, continuation, (byte) 1);
                case 2:
                    return new AnonymousClass3(pressGestureScopeImpl, continuation, (byte) 2);
                case 3:
                    return new AnonymousClass3(pressGestureScopeImpl, continuation, (byte) 3);
                case 4:
                    return new AnonymousClass3(pressGestureScopeImpl, continuation, (byte) 4);
                case 5:
                    return new AnonymousClass3(pressGestureScopeImpl, continuation, (byte) 5);
                case 6:
                    return new AnonymousClass3(pressGestureScopeImpl, continuation, (byte) 6);
                default:
                    return new AnonymousClass3(pressGestureScopeImpl, continuation, (byte) 7);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            CoroutineScope coroutineScope = (CoroutineScope) obj;
            Continuation continuation = (Continuation) obj2;
            switch (b) {
                case 0:
                    ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(unit);
                    break;
                case 1:
                    ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(unit);
                    break;
                case 2:
                    ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(unit);
                    break;
                case 3:
                    ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(unit);
                    break;
                case 4:
                    ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(unit);
                    break;
                case 5:
                    ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(unit);
                    break;
                case 6:
                    ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(unit);
                    break;
                default:
                    ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(unit);
                    break;
            }
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            PressGestureScopeImpl pressGestureScopeImpl = this.$pressScope;
            switch (b) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    pressGestureScopeImpl.release();
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    pressGestureScopeImpl.cancel();
                    break;
                case 2:
                    ResultKt.throwOnFailure(obj);
                    pressGestureScopeImpl.release();
                    break;
                case 3:
                    ResultKt.throwOnFailure(obj);
                    pressGestureScopeImpl.cancel();
                    break;
                case 4:
                    ResultKt.throwOnFailure(obj);
                    pressGestureScopeImpl.release();
                    break;
                case 5:
                    ResultKt.throwOnFailure(obj);
                    pressGestureScopeImpl.release();
                    break;
                case 6:
                    ResultKt.throwOnFailure(obj);
                    pressGestureScopeImpl.cancel();
                    break;
                default:
                    ResultKt.throwOnFailure(obj);
                    pressGestureScopeImpl.release();
                    break;
            }
            return unit;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForLongPress$1, reason: invalid class name and case insensitive filesystem */
    public final class C00241 extends ContinuationImpl {
        public Ref$ObjectRef L$0;
        public int label;
        public /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TapGestureDetectorKt.waitForLongPress(null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForUpOrCancellation$2, reason: invalid class name and case insensitive filesystem */
    public final class C00252 extends ContinuationImpl {
        public SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine L$0;
        public PointerEventPass L$1;
        public int label;
        public /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TapGestureDetectorKt.waitForUpOrCancellation(null, null, this);
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0049 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0047 -> B:18:0x004a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final java.lang.Object awaitFirstDown(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine r5, boolean r6, androidx.compose.ui.input.pointer.PointerEventPass r7, kotlin.coroutines.Continuation r8) {
        /*
            boolean r0 = r8 instanceof androidx.compose.foundation.gestures.TapGestureDetectorKt.AnonymousClass2
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2 r0 = (androidx.compose.foundation.gestures.TapGestureDetectorKt.AnonymousClass2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2 r0 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2f
            boolean r5 = r0.Z$0
            androidx.compose.ui.input.pointer.PointerEventPass r6 = r0.L$1
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine r7 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r8)
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
            goto L4a
        L2f:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0.m$2(r5)
            r5 = 0
            return r5
        L36:
            kotlin.ResultKt.throwOnFailure(r8)
        L39:
            r0.L$0 = r5
            r0.L$1 = r7
            r0.Z$0 = r6
            r0.label = r2
            java.lang.Object r8 = r5.awaitPointerEvent(r7, r0)
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r8 != r1) goto L4a
            return r1
        L4a:
            androidx.compose.ui.input.pointer.PointerEvent r8 = (androidx.compose.ui.input.pointer.PointerEvent) r8
            boolean r1 = isChangedToDown$default(r8, r6)
            if (r1 == 0) goto L39
            java.util.List r5 = r8.changes
            r6 = 0
            java.lang.Object r5 = r5.get(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine, boolean, androidx.compose.ui.input.pointer.PointerEventPass, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object awaitFirstDown$default(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, Continuation continuation, int i) {
        return awaitFirstDown(pointerEventHandlerCoroutine, (i & 1) != 0, (i & 2) != 0 ? PointerEventPass.Main : PointerEventPass.Initial, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004c A[LOOP:0: B:19:0x004a->B:20:0x004c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003d -> B:18:0x0040). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object consumeUntilUp(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, ContinuationImpl continuationImpl) {
        AnonymousClass1 anonymousClass1;
        CoroutineSingletons coroutineSingletons;
        int size;
        int i;
        int i2;
        int size2;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuationImpl);
            }
        }
        Object objAwaitPointerEvent = anonymousClass1.result;
        int i4 = anonymousClass1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objAwaitPointerEvent);
            anonymousClass1.L$0 = pointerEventHandlerCoroutine;
            anonymousClass1.label = 1;
            objAwaitPointerEvent = pointerEventHandlerCoroutine.awaitPointerEvent(PointerEventPass.Main, anonymousClass1);
            coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objAwaitPointerEvent == coroutineSingletons) {
            }
            PointerEvent pointerEvent = (PointerEvent) objAwaitPointerEvent;
            List list = pointerEvent.changes;
            size = list.size();
            i = 0;
            while (i2 < size) {
            }
            List list2 = pointerEvent.changes;
            size2 = list2.size();
            while (i < size2) {
            }
            return Unit.INSTANCE;
        }
        if (i4 != 1) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        pointerEventHandlerCoroutine = anonymousClass1.L$0;
        ResultKt.throwOnFailure(objAwaitPointerEvent);
        PointerEvent pointerEvent2 = (PointerEvent) objAwaitPointerEvent;
        List list3 = pointerEvent2.changes;
        size = list3.size();
        i = 0;
        for (i2 = 0; i2 < size; i2++) {
            ((PointerInputChange) list3.get(i2)).consume();
        }
        List list22 = pointerEvent2.changes;
        size2 = list22.size();
        while (i < size2) {
            if (((PointerInputChange) list22.get(i)).pressed) {
                anonymousClass1.L$0 = pointerEventHandlerCoroutine;
                anonymousClass1.label = 1;
                objAwaitPointerEvent = pointerEventHandlerCoroutine.awaitPointerEvent(PointerEventPass.Main, anonymousClass1);
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objAwaitPointerEvent == coroutineSingletons) {
                    return coroutineSingletons;
                }
                PointerEvent pointerEvent22 = (PointerEvent) objAwaitPointerEvent;
                List list32 = pointerEvent22.changes;
                size = list32.size();
                i = 0;
                while (i2 < size) {
                }
                List list222 = pointerEvent22.changes;
                size2 = list222.size();
                while (i < size2) {
                }
            } else {
                i++;
            }
        }
        return Unit.INSTANCE;
    }

    public static Object detectTapGestures$default(PointerInputScope pointerInputScope, Function1 function1, Function3 function3, Function1 function12, Continuation continuation, int i) {
        Function1 function13 = (i & 1) != 0 ? null : function1;
        if ((i & 4) != 0) {
            function3 = NoPressGesture;
        }
        Object objCoroutineScope = AwaitKt.coroutineScope(new RealImageLoader$execute$result$1(pointerInputScope, function13, function3, (i & 8) != 0 ? null : function12, null, (byte) 2), continuation);
        return objCoroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objCoroutineScope : Unit.INSTANCE;
    }

    public static boolean isChangedToDown$default(PointerEvent pointerEvent, boolean z) {
        List list = pointerEvent.changes;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            PointerInputChange pointerInputChange = (PointerInputChange) list.get(i);
            if (!(z ? PointerIconKt.changedToDown(pointerInputChange) : PointerIconKt.changedToDownIgnoreConsumed(pointerInputChange))) {
                return false;
            }
        }
        return true;
    }

    public static StandaloneCoroutine launchAwaitingReset$default(CoroutineScope coroutineScope, Job job, Function2 function2) {
        return AwaitKt.launch$default(coroutineScope, null, CoroutineStart.UNDISPATCHED, new AsyncImagePainter.AnonymousClass1(job, function2, null, (byte) 2), 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x039b  */
    /* JADX WARN: Type inference failed for: r5v27, types: [java.lang.Object, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [kotlin.coroutines.Continuation, kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object processTapGesture(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, CoroutineScope coroutineScope, PressGestureScopeImpl pressGestureScopeImpl, Function1 function1, Function3 function3, Function1 function12, BaseContinuationImpl baseContinuationImpl) {
        C00221 c00221;
        CoroutineScope coroutineScope2;
        PressGestureScopeImpl pressGestureScopeImpl2;
        Function1 function13;
        ?? r6;
        Function3 function32;
        Function1 function14;
        int i;
        Object objAwaitFirstDown$default;
        Function1 function15;
        LongPressResult.Success success;
        Function3 function33;
        PressGestureScopeImpl pressGestureScopeImpl3;
        PointerInputChange pointerInputChange;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2;
        Job job;
        PressGestureScopeImpl pressGestureScopeImpl4;
        CoroutineScope coroutineScope3;
        Function1 function16;
        Function1 function17;
        Function1 function18;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine3;
        CoroutineScope coroutineScope4;
        Function1 function19;
        PressGestureScopeImpl pressGestureScopeImpl5;
        Function1 function110;
        Function3 function34;
        Function1 function111;
        PointerInputChange pointerInputChange2;
        LongPressResult.Success success2;
        LongPressResult.Success success3;
        PointerEventPass pointerEventPass;
        StandaloneCoroutine standaloneCoroutineLaunchAwaitingReset$default;
        Function1 function112;
        Function1 function113;
        CoroutineScope coroutineScope5;
        Function3 function35;
        Function1 function114;
        PointerInputChange pointerInputChange3;
        Job job2;
        LongPressResult longPressResult;
        Continuation continuation;
        CoroutineScope coroutineScope6;
        PressGestureScopeImpl pressGestureScopeImpl6;
        PointerInputChange pointerInputChange4;
        Continuation continuation2;
        PointerInputChange pointerInputChange5;
        Job job3;
        PointerInputChange pointerInputChange6;
        Function1 function115;
        PointerInputChange pointerInputChange7;
        PressGestureScopeImpl pressGestureScopeImpl7;
        Function1 function116;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine4;
        Job job4;
        PointerInputChange pointerInputChange8;
        Function1 function117;
        CoroutineScope coroutineScope7;
        Function1 function118;
        Continuation continuation3;
        PointerInputChange pointerInputChange9;
        Continuation continuation4;
        ?? r5;
        LongPressResult longPressResult2;
        Job job5;
        CoroutineScope coroutineScope8;
        Continuation continuation5;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine5 = pointerEventHandlerCoroutine;
        if (baseContinuationImpl instanceof C00221) {
            c00221 = (C00221) baseContinuationImpl;
            int i2 = c00221.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00221.label = i2 - Integer.MIN_VALUE;
            } else {
                c00221 = new C00221(baseContinuationImpl);
            }
        }
        Object objWaitForUpOrCancellation = c00221.result;
        int i3 = c00221.label;
        CoroutineStart coroutineStart = CoroutineStart.UNDISPATCHED;
        PointerEventPass pointerEventPass2 = PointerEventPass.Main;
        LongPressResult.Success success4 = LongPressResult.Success.INSTANCE;
        DraggableKt$NoOpOnDragStarted$1 draggableKt$NoOpOnDragStarted$1 = NoPressGesture;
        Unit unit = Unit.INSTANCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (i3) {
            case 0:
                ResultKt.throwOnFailure(objWaitForUpOrCancellation);
                c00221.L$0 = pointerEventHandlerCoroutine5;
                coroutineScope2 = coroutineScope;
                c00221.L$1 = coroutineScope2;
                pressGestureScopeImpl2 = pressGestureScopeImpl;
                c00221.L$2 = pressGestureScopeImpl2;
                function13 = function1;
                c00221.L$3 = function13;
                r6 = 0;
                c00221.L$4 = null;
                function32 = function3;
                c00221.L$5 = function32;
                function14 = function12;
                c00221.L$6 = function14;
                i = 1;
                c00221.label = 1;
                objAwaitFirstDown$default = awaitFirstDown$default(pointerEventHandlerCoroutine5, c00221, 3);
                if (objAwaitFirstDown$default != coroutineSingletons) {
                    function15 = null;
                    PointerInputChange pointerInputChange10 = (PointerInputChange) objAwaitFirstDown$default;
                    pointerInputChange10.consume();
                    success = success4;
                    StandaloneCoroutine standaloneCoroutineLaunch$default = AwaitKt.launch$default(coroutineScope2, r6, coroutineStart, new TapGestureDetectorKt$processTapGesture$resetJob$1(pressGestureScopeImpl2, r6, (byte) 0), i);
                    if (function32 == draggableKt$NoOpOnDragStarted$1) {
                        PressGestureScopeImpl pressGestureScopeImpl8 = pressGestureScopeImpl2;
                        Continuation continuation6 = r6;
                        Function3 function36 = function32;
                        function33 = function36;
                        pressGestureScopeImpl3 = pressGestureScopeImpl8;
                        pointerInputChange = pointerInputChange10;
                        launchAwaitingReset$default(coroutineScope2, standaloneCoroutineLaunch$default, new C00232(function36, pressGestureScopeImpl8, pointerInputChange10, continuation6, (byte) 0));
                    } else {
                        function33 = function32;
                        pressGestureScopeImpl3 = pressGestureScopeImpl2;
                        pointerInputChange = pointerInputChange10;
                    }
                    if (function15 != null) {
                        c00221.L$0 = pointerEventHandlerCoroutine5;
                        c00221.L$1 = coroutineScope2;
                        c00221.L$2 = pressGestureScopeImpl3;
                        c00221.L$3 = function13;
                        c00221.L$4 = function15;
                        c00221.L$5 = function33;
                        c00221.L$6 = function14;
                        c00221.L$7 = standaloneCoroutineLaunch$default;
                        c00221.label = 2;
                        Object objWaitForUpOrCancellation2 = waitForUpOrCancellation(pointerEventHandlerCoroutine5, pointerEventPass2, c00221);
                        if (objWaitForUpOrCancellation2 != coroutineSingletons) {
                            pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine5;
                            job = standaloneCoroutineLaunch$default;
                            Function1 function119 = function15;
                            coroutineScope4 = coroutineScope2;
                            objWaitForUpOrCancellation = objWaitForUpOrCancellation2;
                            function19 = function14;
                            pressGestureScopeImpl5 = pressGestureScopeImpl3;
                            function110 = function13;
                            function34 = function33;
                            function111 = function119;
                            pointerInputChange2 = (PointerInputChange) objWaitForUpOrCancellation;
                            success2 = success;
                            if (pointerInputChange2 == null) {
                                success3 = success2;
                                pointerEventPass = pointerEventPass2;
                                standaloneCoroutineLaunchAwaitingReset$default = launchAwaitingReset$default(coroutineScope4, job, new AnonymousClass3(pressGestureScopeImpl5, null, (byte) 3));
                            } else {
                                success3 = success2;
                                pointerEventPass = pointerEventPass2;
                                pointerInputChange2.consume();
                                standaloneCoroutineLaunchAwaitingReset$default = launchAwaitingReset$default(coroutineScope4, job, new AnonymousClass3(pressGestureScopeImpl5, null, (byte) 4));
                            }
                            if (pointerInputChange2 != null) {
                                if (function110 != null) {
                                    c00221.L$0 = pointerEventHandlerCoroutine3;
                                    c00221.L$1 = coroutineScope4;
                                    c00221.L$2 = pressGestureScopeImpl5;
                                    c00221.L$3 = function110;
                                    c00221.L$4 = function111;
                                    c00221.L$5 = function34;
                                    c00221.L$6 = function19;
                                    c00221.L$7 = pointerInputChange2;
                                    c00221.L$8 = standaloneCoroutineLaunchAwaitingReset$default;
                                    c00221.label = 5;
                                    Function3 function37 = function34;
                                    function112 = function111;
                                    StandaloneCoroutine standaloneCoroutine = standaloneCoroutineLaunchAwaitingReset$default;
                                    Object objWithTimeoutOrNull = pointerEventHandlerCoroutine3.withTimeoutOrNull(pointerEventHandlerCoroutine3.getViewConfiguration().getDoubleTapTimeoutMillis(), new TapGestureDetectorKt$awaitSecondDown$2(pointerInputChange2, null), c00221);
                                    if (objWithTimeoutOrNull != coroutineSingletons) {
                                        function113 = function110;
                                        coroutineScope5 = coroutineScope4;
                                        function35 = function37;
                                        function114 = function19;
                                        pointerInputChange3 = pointerInputChange2;
                                        objWaitForUpOrCancellation = objWithTimeoutOrNull;
                                        job2 = standaloneCoroutine;
                                        pointerInputChange4 = (PointerInputChange) objWaitForUpOrCancellation;
                                        if (pointerInputChange4 == null) {
                                            Continuation continuation7 = null;
                                            StandaloneCoroutine standaloneCoroutineLaunch$default2 = AwaitKt.launch$default(coroutineScope5, null, coroutineStart, new SimpleActor$offer$2(job2, pressGestureScopeImpl5, continuation7, (byte) 4), 1);
                                            if (function35 != draggableKt$NoOpOnDragStarted$1) {
                                                C00232 c00232 = new C00232(function35, pressGestureScopeImpl5, pointerInputChange4, continuation7, (byte) 1);
                                                pointerInputChange5 = pointerInputChange4;
                                                continuation2 = null;
                                                launchAwaitingReset$default(coroutineScope5, standaloneCoroutineLaunch$default2, c00232);
                                            } else {
                                                continuation2 = null;
                                                pointerInputChange5 = pointerInputChange4;
                                            }
                                            if (function112 == null) {
                                                c00221.L$0 = coroutineScope5;
                                                c00221.L$1 = pressGestureScopeImpl5;
                                                c00221.L$2 = function113;
                                                c00221.L$3 = function114;
                                                c00221.L$4 = standaloneCoroutineLaunch$default2;
                                                c00221.L$5 = pointerInputChange3;
                                                c00221.L$6 = continuation2;
                                                c00221.L$7 = continuation2;
                                                c00221.L$8 = continuation2;
                                                c00221.label = 6;
                                                objWaitForUpOrCancellation = waitForUpOrCancellation(pointerEventHandlerCoroutine3, pointerEventPass, c00221);
                                                if (objWaitForUpOrCancellation != coroutineSingletons) {
                                                    PointerInputChange pointerInputChange11 = pointerInputChange3;
                                                    job4 = standaloneCoroutineLaunch$default2;
                                                    pointerInputChange8 = pointerInputChange11;
                                                    function117 = function114;
                                                    coroutineScope7 = coroutineScope5;
                                                    function118 = function113;
                                                    continuation3 = continuation2;
                                                    pointerInputChange9 = (PointerInputChange) objWaitForUpOrCancellation;
                                                    continuation4 = continuation3;
                                                    if (pointerInputChange9 != null) {
                                                        pointerInputChange9.consume();
                                                        launchAwaitingReset$default(coroutineScope7, job4, new AnonymousClass3(pressGestureScopeImpl5, continuation4, (byte) 5));
                                                        function118.invoke(new Offset(pointerInputChange9.position));
                                                        return unit;
                                                    }
                                                    launchAwaitingReset$default(coroutineScope7, job4, new AnonymousClass3(pressGestureScopeImpl5, continuation4, (byte) 6));
                                                    if (function117 != null) {
                                                        function117.invoke(new Offset(pointerInputChange8.position));
                                                        return unit;
                                                    }
                                                }
                                            } else {
                                                c00221.L$0 = pointerEventHandlerCoroutine3;
                                                c00221.L$1 = coroutineScope5;
                                                c00221.L$2 = pressGestureScopeImpl5;
                                                c00221.L$3 = function113;
                                                c00221.L$4 = function112;
                                                c00221.L$5 = function114;
                                                c00221.L$6 = standaloneCoroutineLaunch$default2;
                                                c00221.L$7 = pointerInputChange3;
                                                c00221.L$8 = pointerInputChange5;
                                                c00221.label = 7;
                                                Object objWaitForLongPress = waitForLongPress(pointerEventHandlerCoroutine3, pointerEventPass, c00221);
                                                if (objWaitForLongPress != coroutineSingletons) {
                                                    Function1 function120 = function114;
                                                    job3 = standaloneCoroutineLaunch$default2;
                                                    pointerInputChange6 = pointerInputChange5;
                                                    objWaitForUpOrCancellation = objWaitForLongPress;
                                                    function115 = function113;
                                                    pointerInputChange7 = pointerInputChange3;
                                                    pressGestureScopeImpl7 = pressGestureScopeImpl5;
                                                    function116 = function120;
                                                    pointerEventHandlerCoroutine4 = pointerEventHandlerCoroutine3;
                                                    r5 = continuation2;
                                                    longPressResult2 = (LongPressResult) objWaitForUpOrCancellation;
                                                    if (Intrinsics.areEqual(longPressResult2, success3)) {
                                                        if (longPressResult2 instanceof LongPressResult.Released) {
                                                            pointerInputChange9 = ((LongPressResult.Released) longPressResult2).finalUpChange;
                                                        } else {
                                                            if (!(longPressResult2 instanceof LongPressResult.Canceled)) {
                                                                PathKt$$ExternalSyntheticBUOutline0.m$1();
                                                                return null;
                                                            }
                                                            pointerInputChange9 = r5;
                                                        }
                                                        pointerInputChange8 = pointerInputChange7;
                                                        function117 = function116;
                                                        coroutineScope7 = coroutineScope5;
                                                        pressGestureScopeImpl5 = pressGestureScopeImpl7;
                                                        job4 = job3;
                                                        function118 = function115;
                                                        continuation4 = r5;
                                                        if (pointerInputChange9 != null) {
                                                        }
                                                    } else {
                                                        function112.invoke(new Offset(pointerInputChange6.position));
                                                        c00221.L$0 = coroutineScope5;
                                                        c00221.L$1 = pressGestureScopeImpl7;
                                                        c00221.L$2 = job3;
                                                        c00221.L$3 = r5;
                                                        c00221.L$4 = r5;
                                                        c00221.L$5 = r5;
                                                        c00221.L$6 = r5;
                                                        c00221.L$7 = r5;
                                                        c00221.L$8 = r5;
                                                        c00221.label = 8;
                                                        if (consumeUntilUp(pointerEventHandlerCoroutine4, c00221) != coroutineSingletons) {
                                                            job5 = job3;
                                                            coroutineScope8 = coroutineScope5;
                                                            continuation5 = r5;
                                                            launchAwaitingReset$default(coroutineScope8, job5, new AnonymousClass3(pressGestureScopeImpl7, continuation5, (byte) 7));
                                                            return unit;
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (function114 != null) {
                                            function114.invoke(new Offset(pointerInputChange3.position));
                                            return unit;
                                        }
                                    }
                                } else if (function19 != null) {
                                    function19.invoke(new Offset(pointerInputChange2.position));
                                    return unit;
                                }
                            }
                            return unit;
                        }
                    } else {
                        c00221.L$0 = pointerEventHandlerCoroutine5;
                        c00221.L$1 = coroutineScope2;
                        c00221.L$2 = pressGestureScopeImpl3;
                        c00221.L$3 = function13;
                        c00221.L$4 = function15;
                        c00221.L$5 = function33;
                        c00221.L$6 = function14;
                        c00221.L$7 = pointerInputChange;
                        c00221.L$8 = standaloneCoroutineLaunch$default;
                        c00221.label = 3;
                        Object objWaitForLongPress2 = waitForLongPress(pointerEventHandlerCoroutine5, pointerEventPass2, c00221);
                        if (objWaitForLongPress2 != coroutineSingletons) {
                            pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine5;
                            job = standaloneCoroutineLaunch$default;
                            pressGestureScopeImpl4 = pressGestureScopeImpl3;
                            coroutineScope3 = coroutineScope2;
                            objWaitForUpOrCancellation = objWaitForLongPress2;
                            Function1 function121 = function15;
                            function16 = function13;
                            function17 = function14;
                            function18 = function121;
                            longPressResult = (LongPressResult) objWaitForUpOrCancellation;
                            success2 = success;
                            if (Intrinsics.areEqual(longPressResult, success2)) {
                                if (longPressResult instanceof LongPressResult.Released) {
                                    pointerInputChange2 = ((LongPressResult.Released) longPressResult).finalUpChange;
                                } else {
                                    if (!(longPressResult instanceof LongPressResult.Canceled)) {
                                        PathKt$$ExternalSyntheticBUOutline0.m$1();
                                        return null;
                                    }
                                    pointerInputChange2 = null;
                                }
                                Function1 function122 = function16;
                                coroutineScope4 = coroutineScope3;
                                function110 = function122;
                                function19 = function17;
                                function34 = function33;
                                function111 = function18;
                                pressGestureScopeImpl5 = pressGestureScopeImpl4;
                                pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine2;
                                if (pointerInputChange2 == null) {
                                }
                                if (pointerInputChange2 != null) {
                                }
                                return unit;
                            }
                            function18.invoke(new Offset(pointerInputChange.position));
                            c00221.L$0 = coroutineScope3;
                            c00221.L$1 = pressGestureScopeImpl4;
                            c00221.L$2 = job;
                            continuation = null;
                            c00221.L$3 = null;
                            c00221.L$4 = null;
                            c00221.L$5 = null;
                            c00221.L$6 = null;
                            c00221.L$7 = null;
                            c00221.L$8 = null;
                            c00221.label = 4;
                            if (consumeUntilUp(pointerEventHandlerCoroutine2, c00221) != coroutineSingletons) {
                                coroutineScope6 = coroutineScope3;
                                pressGestureScopeImpl6 = pressGestureScopeImpl4;
                                launchAwaitingReset$default(coroutineScope6, job, new AnonymousClass3(pressGestureScopeImpl6, continuation, (byte) 0));
                                return unit;
                            }
                        }
                    }
                }
                return coroutineSingletons;
            case 1:
                Function1 function123 = (Function1) c00221.L$6;
                Function3 function38 = (Function3) c00221.L$5;
                Function1 function124 = (Function1) c00221.L$4;
                Function1 function125 = c00221.L$3;
                PressGestureScopeImpl pressGestureScopeImpl9 = (PressGestureScopeImpl) c00221.L$2;
                CoroutineScope coroutineScope9 = (CoroutineScope) c00221.L$1;
                SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine6 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) c00221.L$0;
                ResultKt.throwOnFailure(objWaitForUpOrCancellation);
                function32 = function38;
                pressGestureScopeImpl2 = pressGestureScopeImpl9;
                objAwaitFirstDown$default = objWaitForUpOrCancellation;
                function15 = function124;
                function13 = function125;
                coroutineScope2 = coroutineScope9;
                r6 = 0;
                function14 = function123;
                pointerEventHandlerCoroutine5 = pointerEventHandlerCoroutine6;
                i = 1;
                PointerInputChange pointerInputChange102 = (PointerInputChange) objAwaitFirstDown$default;
                pointerInputChange102.consume();
                success = success4;
                StandaloneCoroutine standaloneCoroutineLaunch$default3 = AwaitKt.launch$default(coroutineScope2, r6, coroutineStart, new TapGestureDetectorKt$processTapGesture$resetJob$1(pressGestureScopeImpl2, r6, (byte) 0), i);
                if (function32 == draggableKt$NoOpOnDragStarted$1) {
                }
                if (function15 != null) {
                }
                return coroutineSingletons;
            case 2:
                job = (Job) c00221.L$7;
                function19 = (Function1) c00221.L$6;
                function34 = (Function3) c00221.L$5;
                function111 = (Function1) c00221.L$4;
                function110 = c00221.L$3;
                pressGestureScopeImpl5 = (PressGestureScopeImpl) c00221.L$2;
                CoroutineScope coroutineScope10 = (CoroutineScope) c00221.L$1;
                SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine7 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) c00221.L$0;
                ResultKt.throwOnFailure(objWaitForUpOrCancellation);
                pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine7;
                success = success4;
                coroutineScope4 = coroutineScope10;
                pointerInputChange2 = (PointerInputChange) objWaitForUpOrCancellation;
                success2 = success;
                if (pointerInputChange2 == null) {
                }
                if (pointerInputChange2 != null) {
                }
                return unit;
            case 3:
                job = (Job) c00221.L$8;
                pointerInputChange = (PointerInputChange) c00221.L$7;
                function17 = (Function1) c00221.L$6;
                function33 = (Function3) c00221.L$5;
                function18 = (Function1) c00221.L$4;
                Function1 function126 = c00221.L$3;
                pressGestureScopeImpl4 = (PressGestureScopeImpl) c00221.L$2;
                coroutineScope3 = (CoroutineScope) c00221.L$1;
                SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine8 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) c00221.L$0;
                ResultKt.throwOnFailure(objWaitForUpOrCancellation);
                success = success4;
                pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine8;
                function16 = function126;
                longPressResult = (LongPressResult) objWaitForUpOrCancellation;
                success2 = success;
                if (Intrinsics.areEqual(longPressResult, success2)) {
                }
                break;
            case 4:
                job = (Job) c00221.L$2;
                pressGestureScopeImpl6 = (PressGestureScopeImpl) c00221.L$1;
                coroutineScope6 = (CoroutineScope) c00221.L$0;
                ResultKt.throwOnFailure(objWaitForUpOrCancellation);
                continuation = null;
                launchAwaitingReset$default(coroutineScope6, job, new AnonymousClass3(pressGestureScopeImpl6, continuation, (byte) 0));
                return unit;
            case 5:
                job2 = (Job) c00221.L$8;
                pointerInputChange3 = (PointerInputChange) c00221.L$7;
                function114 = (Function1) c00221.L$6;
                function35 = (Function3) c00221.L$5;
                Function1 function127 = (Function1) c00221.L$4;
                function113 = c00221.L$3;
                pressGestureScopeImpl5 = (PressGestureScopeImpl) c00221.L$2;
                coroutineScope5 = (CoroutineScope) c00221.L$1;
                pointerEventHandlerCoroutine3 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) c00221.L$0;
                ResultKt.throwOnFailure(objWaitForUpOrCancellation);
                pointerEventPass = pointerEventPass2;
                success3 = success4;
                function112 = function127;
                pointerInputChange4 = (PointerInputChange) objWaitForUpOrCancellation;
                if (pointerInputChange4 == null) {
                }
                break;
            case 6:
                pointerInputChange8 = (PointerInputChange) c00221.L$5;
                job4 = (Job) c00221.L$4;
                function117 = c00221.L$3;
                function118 = (Function1) c00221.L$2;
                pressGestureScopeImpl5 = (PressGestureScopeImpl) c00221.L$1;
                coroutineScope7 = (CoroutineScope) c00221.L$0;
                ResultKt.throwOnFailure(objWaitForUpOrCancellation);
                continuation3 = null;
                pointerInputChange9 = (PointerInputChange) objWaitForUpOrCancellation;
                continuation4 = continuation3;
                if (pointerInputChange9 != null) {
                }
                break;
            case 7:
                pointerInputChange6 = (PointerInputChange) c00221.L$8;
                PointerInputChange pointerInputChange12 = (PointerInputChange) c00221.L$7;
                job3 = (Job) c00221.L$6;
                function116 = (Function1) c00221.L$5;
                Function1 function128 = (Function1) c00221.L$4;
                function115 = c00221.L$3;
                PressGestureScopeImpl pressGestureScopeImpl10 = (PressGestureScopeImpl) c00221.L$2;
                CoroutineScope coroutineScope11 = (CoroutineScope) c00221.L$1;
                pointerEventHandlerCoroutine4 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) c00221.L$0;
                ResultKt.throwOnFailure(objWaitForUpOrCancellation);
                function112 = function128;
                coroutineScope5 = coroutineScope11;
                pointerInputChange7 = pointerInputChange12;
                pressGestureScopeImpl7 = pressGestureScopeImpl10;
                success3 = success4;
                r5 = 0;
                longPressResult2 = (LongPressResult) objWaitForUpOrCancellation;
                if (Intrinsics.areEqual(longPressResult2, success3)) {
                }
                break;
            case 8:
                job5 = (Job) c00221.L$2;
                pressGestureScopeImpl7 = (PressGestureScopeImpl) c00221.L$1;
                coroutineScope8 = (CoroutineScope) c00221.L$0;
                ResultKt.throwOnFailure(objWaitForUpOrCancellation);
                continuation5 = null;
                launchAwaitingReset$default(coroutineScope8, job5, new AnonymousClass3(pressGestureScopeImpl7, continuation5, (byte) 7));
                return unit;
            default:
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object waitForLongPress(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, PointerEventPass pointerEventPass, ContinuationImpl continuationImpl) {
        C00241 c00241;
        Ref$ObjectRef ref$ObjectRef;
        if (continuationImpl instanceof C00241) {
            c00241 = (C00241) continuationImpl;
            int i = c00241.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00241.label = i - Integer.MIN_VALUE;
            } else {
                c00241 = new C00241(continuationImpl);
            }
        }
        Object obj = c00241.result;
        int i2 = c00241.label;
        Continuation continuation = null;
        byte b = 1;
        try {
            if (i2 == 0) {
                Ref$ObjectRef ref$ObjectRefM5m = IntIntPair$$ExternalSyntheticOutline0.m5m(obj);
                ref$ObjectRefM5m.element = LongPressResult.Canceled.INSTANCE;
                long longPressTimeoutMillis = pointerEventHandlerCoroutine.getViewConfiguration().getLongPressTimeoutMillis();
                Function2 forEachGestureKt$awaitEachGesture$2 = new ForEachGestureKt$awaitEachGesture$2(pointerEventPass, ref$ObjectRefM5m, continuation, b);
                c00241.L$0 = ref$ObjectRefM5m;
                c00241.label = 1;
                Object objWithTimeout = pointerEventHandlerCoroutine.withTimeout(longPressTimeoutMillis, forEachGestureKt$awaitEachGesture$2, c00241);
                Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objWithTimeout == obj2) {
                    return obj2;
                }
                ref$ObjectRef = ref$ObjectRefM5m;
            } else {
                if (i2 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ref$ObjectRef = c00241.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return ref$ObjectRef.element;
        } catch (PointerEventTimeoutCancellationException unused) {
            return LongPressResult.Success.INSTANCE;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ad, code lost:
    
        if (r0 == r7) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c7, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00ad -> B:13:0x0031). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object waitForUpOrCancellation(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, PointerEventPass pointerEventPass, BaseContinuationImpl baseContinuationImpl) {
        C00252 c00252;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2;
        C00252 c002522;
        PointerEventPass pointerEventPass2;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine3;
        PointerEventPass pointerEventPass3;
        int size;
        int i;
        Object objAwaitPointerEvent;
        if (baseContinuationImpl instanceof C00252) {
            c00252 = (C00252) baseContinuationImpl;
            int i2 = c00252.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00252.label = i2 - Integer.MIN_VALUE;
            } else {
                c00252 = new C00252(baseContinuationImpl);
            }
        }
        Object objAwaitPointerEvent2 = c00252.result;
        int i3 = c00252.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objAwaitPointerEvent2);
            pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine;
            c002522 = c00252;
            pointerEventPass2 = pointerEventPass;
            c002522.L$0 = pointerEventHandlerCoroutine2;
            c002522.L$1 = pointerEventPass2;
            c002522.label = 1;
            objAwaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(pointerEventPass2, c002522);
            if (objAwaitPointerEvent != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            pointerEventPass3 = c00252.L$1;
            pointerEventHandlerCoroutine3 = c00252.L$0;
            ResultKt.throwOnFailure(objAwaitPointerEvent2);
            List list = ((PointerEvent) objAwaitPointerEvent2).changes;
            size = list.size();
            while (i < size) {
            }
            return list.get(0);
        }
        if (i3 != 2) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        pointerEventPass3 = c00252.L$1;
        pointerEventHandlerCoroutine3 = c00252.L$0;
        ResultKt.throwOnFailure(objAwaitPointerEvent2);
        PointerEventPass pointerEventPass4 = pointerEventPass3;
        c002522 = c00252;
        pointerEventPass2 = pointerEventPass4;
        List list2 = ((PointerEvent) objAwaitPointerEvent2).changes;
        int size2 = list2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            if (((PointerInputChange) list2.get(i4)).isConsumed()) {
                break;
            }
        }
        pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
        c002522.L$0 = pointerEventHandlerCoroutine2;
        c002522.L$1 = pointerEventPass2;
        c002522.label = 1;
        objAwaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(pointerEventPass2, c002522);
        if (objAwaitPointerEvent != coroutineSingletons) {
            pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine2;
            objAwaitPointerEvent2 = objAwaitPointerEvent;
            C00252 c002523 = c002522;
            pointerEventPass3 = pointerEventPass2;
            c00252 = c002523;
            List list3 = ((PointerEvent) objAwaitPointerEvent2).changes;
            size = list3.size();
            for (i = 0; i < size; i++) {
                if (!PointerIconKt.changedToUp((PointerInputChange) list3.get(i))) {
                    int size3 = list3.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        PointerInputChange pointerInputChange = (PointerInputChange) list3.get(i5);
                        if (pointerInputChange.isConsumed() || PointerIconKt.m588isOutOfBoundsjwHxaWs(pointerInputChange, SuspendingPointerInputModifierNodeImpl.this.boundsSize, pointerEventHandlerCoroutine3.m593getExtendedTouchPaddingNHjbRc())) {
                            break;
                        }
                    }
                    c00252.L$0 = pointerEventHandlerCoroutine3;
                    c00252.L$1 = pointerEventPass3;
                    c00252.label = 2;
                    objAwaitPointerEvent2 = pointerEventHandlerCoroutine3.awaitPointerEvent(PointerEventPass.Final, c00252);
                }
            }
            return list3.get(0);
        }
        return coroutineSingletons;
    }
}
