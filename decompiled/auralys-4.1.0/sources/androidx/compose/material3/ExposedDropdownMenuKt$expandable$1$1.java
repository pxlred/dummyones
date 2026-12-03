package androidx.compose.material3;

import androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.sqlite.SQLite;
import com.metrolist.music.ui.player.PlayerKt$$ExternalSyntheticLambda49;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class ExposedDropdownMenuKt$expandable$1$1 extends RestrictedSuspendLambda implements Function2 {
    public final /* synthetic */ Object $onExpandedChange;
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object L$0;
    public byte label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ExposedDropdownMenuKt$expandable$1$1(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$onExpandedChange = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.$onExpandedChange;
        switch (b) {
            case 0:
                ExposedDropdownMenuKt$expandable$1$1 exposedDropdownMenuKt$expandable$1$1 = new ExposedDropdownMenuKt$expandable$1$1((PlayerKt$$ExternalSyntheticLambda49) obj2, continuation, (byte) 0);
                exposedDropdownMenuKt$expandable$1$1.L$0 = obj;
                return exposedDropdownMenuKt$expandable$1$1;
            case 1:
                ExposedDropdownMenuKt$expandable$1$1 exposedDropdownMenuKt$expandable$1$12 = new ExposedDropdownMenuKt$expandable$1$1((AndroidEdgeEffectOverscrollEffect) obj2, continuation, (byte) 1);
                exposedDropdownMenuKt$expandable$1$12.L$0 = obj;
                return exposedDropdownMenuKt$expandable$1$12;
            default:
                ExposedDropdownMenuKt$expandable$1$1 exposedDropdownMenuKt$expandable$1$13 = new ExposedDropdownMenuKt$expandable$1$1((Function1) obj2, continuation, (byte) 2);
                exposedDropdownMenuKt$expandable$1$13.L$0 = obj;
                return exposedDropdownMenuKt$expandable$1$13;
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
        return ((ExposedDropdownMenuKt$expandable$1$1) create(pointerEventHandlerCoroutine, continuation)).invokeSuspend(unit);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0057, code lost:
    
        if (r15 == r5) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0094, code lost:
    
        if (r15 == r5) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a9, code lost:
    
        if (r15 != r5) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0147, code lost:
    
        if (r15 == r5) goto L69;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00a9 -> B:35:0x00ad). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2;
        Object obj2;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine3;
        byte b = this.$r8$classId;
        PointerEventPass pointerEventPass = PointerEventPass.Main;
        Unit unit = Unit.INSTANCE;
        Object obj3 = this.$onExpandedChange;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (b) {
            case 0:
                byte b2 = this.label;
                if (b2 != 0) {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            ResultKt.throwOnFailure(obj);
                            if (((PointerInputChange) obj) != null) {
                                ((PlayerKt$$ExternalSyntheticLambda49) obj3).invoke();
                                break;
                            }
                        } else {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            break;
                        }
                    } else {
                        pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                    this.L$0 = pointerEventHandlerCoroutine;
                    this.label = (byte) 1;
                    obj = TapGestureDetectorKt.awaitFirstDown$default(pointerEventHandlerCoroutine, this, 1);
                    if (obj != coroutineSingletons) {
                    }
                    break;
                }
                this.L$0 = null;
                this.label = (byte) 2;
                obj = TapGestureDetectorKt.waitForUpOrCancellation(pointerEventHandlerCoroutine, PointerEventPass.Initial, this);
                break;
            case 1:
                AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect = (AndroidEdgeEffectOverscrollEffect) obj3;
                byte b3 = this.label;
                if (b3 != 0) {
                    if (b3 != 1) {
                        if (b3 == 2) {
                            pointerEventHandlerCoroutine2 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            List list = ((PointerEvent) obj).changes;
                            ArrayList arrayList = new ArrayList(list.size());
                            int size = list.size();
                            int i = 0;
                            for (int i2 = 0; i2 < size; i2++) {
                                Object obj4 = list.get(i2);
                                if (((PointerInputChange) obj4).pressed) {
                                    arrayList.add(obj4);
                                }
                            }
                            int size2 = arrayList.size();
                            while (true) {
                                if (i < size2) {
                                    obj2 = arrayList.get(i);
                                    if (!PointerId.m590equalsimpl0(((PointerInputChange) obj2).id, androidEdgeEffectOverscrollEffect.pointerId)) {
                                        i++;
                                    }
                                } else {
                                    obj2 = null;
                                }
                            }
                            PointerInputChange pointerInputChange = (PointerInputChange) obj2;
                            if (pointerInputChange == null) {
                                pointerInputChange = (PointerInputChange) CollectionsKt.firstOrNull((List) arrayList);
                            }
                            if (pointerInputChange != null) {
                                androidEdgeEffectOverscrollEffect.pointerId = pointerInputChange.id;
                                androidEdgeEffectOverscrollEffect.pointerPosition = pointerInputChange.position;
                            }
                            if (arrayList.isEmpty()) {
                                androidEdgeEffectOverscrollEffect.pointerId = -1L;
                                break;
                            }
                            this.L$0 = pointerEventHandlerCoroutine2;
                            this.label = (byte) 2;
                            obj = pointerEventHandlerCoroutine2.awaitPointerEvent(pointerEventPass, this);
                            break;
                        } else {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            break;
                        }
                    } else {
                        pointerEventHandlerCoroutine2 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    pointerEventHandlerCoroutine2 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                    this.L$0 = pointerEventHandlerCoroutine2;
                    this.label = (byte) 1;
                    obj = TapGestureDetectorKt.awaitFirstDown$default(pointerEventHandlerCoroutine2, this, 2);
                    break;
                }
                PointerInputChange pointerInputChange2 = (PointerInputChange) obj;
                androidEdgeEffectOverscrollEffect.pointerId = pointerInputChange2.id;
                androidEdgeEffectOverscrollEffect.pointerPosition = pointerInputChange2.position;
                this.L$0 = pointerEventHandlerCoroutine2;
                this.label = (byte) 2;
                obj = pointerEventHandlerCoroutine2.awaitPointerEvent(pointerEventPass, this);
            default:
                byte b4 = this.label;
                if (b4 != 0) {
                    if (b4 != 1) {
                        if (b4 == 2) {
                            ResultKt.throwOnFailure(obj);
                            PointerInputChange pointerInputChange3 = (PointerInputChange) obj;
                            if (pointerInputChange3 != null) {
                                pointerInputChange3.consume();
                                break;
                            }
                        } else {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            break;
                        }
                    } else {
                        pointerEventHandlerCoroutine3 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    pointerEventHandlerCoroutine3 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                    this.L$0 = pointerEventHandlerCoroutine3;
                    this.label = (byte) 1;
                    obj = SQLite.awaitFirstRightClickDown(pointerEventHandlerCoroutine3, this);
                    if (obj != coroutineSingletons) {
                    }
                    break;
                }
                PointerInputChange pointerInputChange4 = (PointerInputChange) obj;
                pointerInputChange4.consume();
                ((Function1) obj3).invoke(new Offset(pointerInputChange4.position));
                this.L$0 = null;
                this.label = (byte) 2;
                obj = TapGestureDetectorKt.waitForUpOrCancellation(pointerEventHandlerCoroutine3, pointerEventPass, this);
                break;
        }
        return unit;
    }
}
