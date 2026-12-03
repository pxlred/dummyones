package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.handwriting.StylusHandwritingNode;
import androidx.compose.foundation.text.selection.SelectionGestures_androidKt;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.HitTestResultKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.media3.session.MediaSessionImpl$1;
import androidx.sqlite.SQLite;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okhttp3.internal.http.StatusLine;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class LazyLayoutPagerKt$dragDirectionDetector$1$1$1 extends RestrictedSuspendLambda implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ Object $state;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public byte label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyLayoutPagerKt$dragDirectionDetector$1$1$1(StatusLine statusLine, MediaSessionImpl$1 mediaSessionImpl$1, TextDragObserver textDragObserver, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 2;
        this.L$1 = statusLine;
        this.L$2 = mediaSessionImpl$1;
        this.$state = textDragObserver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.$state;
        switch (b) {
            case 0:
                LazyLayoutPagerKt$dragDirectionDetector$1$1$1 lazyLayoutPagerKt$dragDirectionDetector$1$1$1 = new LazyLayoutPagerKt$dragDirectionDetector$1$1$1((PagerState) obj2, continuation, (byte) 0);
                lazyLayoutPagerKt$dragDirectionDetector$1$1$1.L$0 = obj;
                return lazyLayoutPagerKt$dragDirectionDetector$1$1$1;
            case 1:
                LazyLayoutPagerKt$dragDirectionDetector$1$1$1 lazyLayoutPagerKt$dragDirectionDetector$1$1$12 = new LazyLayoutPagerKt$dragDirectionDetector$1$1$1((StylusHandwritingNode) obj2, continuation, (byte) 1);
                lazyLayoutPagerKt$dragDirectionDetector$1$1$12.L$0 = obj;
                return lazyLayoutPagerKt$dragDirectionDetector$1$1$12;
            default:
                LazyLayoutPagerKt$dragDirectionDetector$1$1$1 lazyLayoutPagerKt$dragDirectionDetector$1$1$13 = new LazyLayoutPagerKt$dragDirectionDetector$1$1$1((StatusLine) this.L$1, (MediaSessionImpl$1) this.L$2, (TextDragObserver) obj2, continuation);
                lazyLayoutPagerKt$dragDirectionDetector$1$1$13.L$0 = obj;
                return lazyLayoutPagerKt$dragDirectionDetector$1$1$13;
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
        return ((LazyLayoutPagerKt$dragDirectionDetector$1$1$1) create(pointerEventHandlerCoroutine, continuation)).invokeSuspend(unit);
    }

    /* JADX WARN: Code restructure failed: missing block: B:187:0x031b, code lost:
    
        if (r4 != r8) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x03a6, code lost:
    
        if (r4 == r8) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x03c6, code lost:
    
        if (r3 == r8) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0298, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:?, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:?, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c8, code lost:
    
        if (androidx.sqlite.SQLite.mouseSelection(r2, r3, r1, r7, r21) != r8) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00de, code lost:
    
        if (androidx.sqlite.SQLite.touchSelectionFirstPress(r2, r6, r7, r21) == r8) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ea, code lost:
    
        if (androidx.sqlite.SQLite.touchSelectionSubsequentPress(r2, r6, r7, r1, r21) == r8) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0143, code lost:
    
        if (r3 == r8) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01b0, code lost:
    
        if (r5 == r8) goto L188;
     */
    /* JADX WARN: Path cross not found for [B:78:0x0193, B:73:0x0172], limit reached: 267 */
    /* JADX WARN: Path cross not found for [B:81:0x0198, B:84:0x019e], limit reached: 267 */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:187:0x031b -> B:189:0x031f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:223:0x03c6 -> B:225:0x03ca). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x01b0 -> B:89:0x01b4). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine;
        Object objAwaitFirstDown;
        PointerInputChange pointerInputChange;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2;
        PointerInputChange pointerInputChange2;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine3;
        Object objAwaitFirstDown2;
        PointerInputChange pointerInputChange3;
        boolean z;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine4;
        PointerEventPass pointerEventPass;
        Object objAwaitPointerEvent;
        Object obj2;
        PointerInputChange pointerInputChange4;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine5;
        int i;
        int i2;
        Object objAwaitPointerEvent2;
        Object obj3;
        int i3;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine6;
        Object objAwaitDown;
        Unit unit;
        boolean zIsMouseOrTouchPad;
        int i4;
        int size;
        byte b = this.$r8$classId;
        PointerEventPass pointerEventPass2 = PointerEventPass.Initial;
        Unit unit2 = Unit.INSTANCE;
        Object obj4 = this.$state;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        byte b2 = 2;
        switch (b) {
            case 0:
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = ((PagerState) obj4).upDownDifference$delegate;
                byte b3 = this.label;
                if (b3 != 0) {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        PointerInputChange pointerInputChange5 = (PointerInputChange) this.L$2;
                        pointerInputChange = (PointerInputChange) this.L$1;
                        pointerEventHandlerCoroutine2 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        pointerInputChange2 = pointerInputChange5;
                        Object objAwaitPointerEvent3 = obj;
                        PointerEvent pointerEvent = (PointerEvent) objAwaitPointerEvent3;
                        List list = pointerEvent.changes;
                        int size2 = list.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 >= size2) {
                                pointerInputChange2 = (PointerInputChange) pointerEvent.changes.get(0);
                            } else if (PointerIconKt.changedToUp((PointerInputChange) list.get(i5))) {
                                i5++;
                            }
                        }
                        if (pointerInputChange2 == null) {
                            parcelableSnapshotMutableState.setValue(new Offset(Offset.m438minusMKHz9U(pointerInputChange2.position, pointerInputChange.position)));
                            return unit2;
                        }
                        this.L$0 = pointerEventHandlerCoroutine2;
                        this.L$1 = pointerInputChange;
                        this.L$2 = pointerInputChange2;
                        this.label = (byte) 2;
                        objAwaitPointerEvent3 = pointerEventHandlerCoroutine2.awaitPointerEvent(pointerEventPass2, this);
                        break;
                    } else {
                        pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objAwaitFirstDown = obj;
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                    this.L$0 = pointerEventHandlerCoroutine;
                    this.label = (byte) 1;
                    objAwaitFirstDown = TapGestureDetectorKt.awaitFirstDown(pointerEventHandlerCoroutine, false, pointerEventPass2, this);
                    break;
                }
                pointerInputChange = (PointerInputChange) objAwaitFirstDown;
                parcelableSnapshotMutableState.setValue(new Offset(0L));
                pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine;
                pointerInputChange2 = null;
                if (pointerInputChange2 == null) {
                }
            case 1:
                StylusHandwritingNode stylusHandwritingNode = (StylusHandwritingNode) obj4;
                byte b4 = this.label;
                if (b4 == 0) {
                    ResultKt.throwOnFailure(obj);
                    pointerEventHandlerCoroutine3 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                    this.L$0 = pointerEventHandlerCoroutine3;
                    this.label = (byte) 1;
                    objAwaitFirstDown2 = TapGestureDetectorKt.awaitFirstDown(pointerEventHandlerCoroutine3, true, pointerEventPass2, this);
                    break;
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            if (b4 != 3) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            pointerInputChange4 = (PointerInputChange) this.L$1;
                            pointerEventHandlerCoroutine5 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            objAwaitPointerEvent2 = obj;
                            List list2 = ((PointerEvent) objAwaitPointerEvent2).changes;
                            int size3 = list2.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size3) {
                                    obj3 = list2.get(i6);
                                    PointerInputChange pointerInputChange6 = (PointerInputChange) obj3;
                                    if (pointerInputChange6.isConsumed()) {
                                        i3 = size3;
                                    } else {
                                        i3 = size3;
                                        if (!PointerId.m590equalsimpl0(pointerInputChange6.id, pointerInputChange4.id) || !pointerInputChange6.pressed) {
                                        }
                                    }
                                    i6++;
                                    size3 = i3;
                                } else {
                                    obj3 = null;
                                }
                            }
                            PointerInputChange pointerInputChange7 = (PointerInputChange) obj3;
                            if (pointerInputChange7 != null) {
                                pointerInputChange7.consume();
                                this.L$0 = pointerEventHandlerCoroutine5;
                                this.L$1 = pointerInputChange4;
                                this.L$2 = null;
                                this.label = (byte) 3;
                                objAwaitPointerEvent2 = pointerEventHandlerCoroutine5.awaitPointerEvent(pointerEventPass2, this);
                                break;
                            }
                            return unit2;
                        }
                        pointerEventPass = (PointerEventPass) this.L$2;
                        pointerInputChange3 = (PointerInputChange) this.L$1;
                        pointerEventHandlerCoroutine4 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objAwaitPointerEvent = obj;
                        PointerEvent pointerEvent2 = (PointerEvent) objAwaitPointerEvent;
                        List list3 = pointerEvent2.changes;
                        int size4 = list3.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size4) {
                                obj2 = list3.get(i7);
                                PointerInputChange pointerInputChange8 = (PointerInputChange) obj2;
                                if (pointerInputChange8.isConsumed()) {
                                    i = size4;
                                    i2 = i7;
                                } else {
                                    i = size4;
                                    i2 = i7;
                                    if (!PointerId.m590equalsimpl0(pointerInputChange8.id, pointerInputChange3.id) || !pointerInputChange8.pressed) {
                                    }
                                }
                                i7 = i2 + 1;
                                size4 = i;
                            } else {
                                obj2 = null;
                            }
                        }
                        PointerInputChange pointerInputChange9 = (PointerInputChange) obj2;
                        if (pointerInputChange9 != null && pointerInputChange9.uptimeMillis - pointerInputChange3.uptimeMillis < pointerEventHandlerCoroutine4.getViewConfiguration().getLongPressTimeoutMillis() && pointerEvent2.classification != 2) {
                            if (Offset.m435getDistanceimpl(Offset.m438minusMKHz9U(pointerInputChange9.position, pointerInputChange3.position)) <= pointerEventHandlerCoroutine4.getViewConfiguration().getHandwritingSlop()) {
                                b2 = 2;
                                this.L$0 = pointerEventHandlerCoroutine4;
                                this.L$1 = pointerInputChange3;
                                this.L$2 = pointerEventPass;
                                this.label = b2;
                                objAwaitPointerEvent = pointerEventHandlerCoroutine4.awaitPointerEvent(pointerEventPass, this);
                                break;
                            }
                        } else {
                            pointerInputChange9 = null;
                        }
                        if (pointerInputChange9 != null) {
                            if (!stylusHandwritingNode.focused) {
                                Modifier.Node nodePop = stylusHandwritingNode.node;
                                MutableVector mutableVector = null;
                                while (true) {
                                    if (nodePop == null) {
                                        if (!stylusHandwritingNode.node.isAttached) {
                                            InlineClassHelperKt.throwIllegalStateException("visitChildren called on an unattached node");
                                        }
                                        MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                        Modifier.Node node = stylusHandwritingNode.node;
                                        Modifier.Node node2 = node.child;
                                        if (node2 == null) {
                                            HitTestResultKt.addLayoutNodeChildren(mutableVector2, node);
                                        } else {
                                            mutableVector2.add(node2);
                                        }
                                        while (true) {
                                            int i8 = mutableVector2.size;
                                            if (i8 != 0) {
                                                Modifier.Node nodePop2 = (Modifier.Node) mutableVector2.removeAt(i8 - 1);
                                                if ((nodePop2.aggregateChildKindSet & 1024) == 0) {
                                                    HitTestResultKt.addLayoutNodeChildren(mutableVector2, nodePop2);
                                                } else {
                                                    while (true) {
                                                        if (nodePop2 == null) {
                                                            break;
                                                        }
                                                        if ((nodePop2.kindSet & 1024) != 0) {
                                                            MutableVector mutableVector3 = null;
                                                            while (nodePop2 != null) {
                                                                if (nodePop2 instanceof FocusTargetNode) {
                                                                    ((FocusTargetNode) nodePop2).m418requestFocus3ESFkO8(7);
                                                                } else {
                                                                    if ((nodePop2.kindSet & 1024) != 0 && (nodePop2 instanceof DelegatingNode)) {
                                                                        int i9 = 0;
                                                                        for (Modifier.Node node3 = ((DelegatingNode) nodePop2).delegate; node3 != null; node3 = node3.child) {
                                                                            if ((node3.kindSet & 1024) != 0) {
                                                                                i9++;
                                                                                if (i9 == 1) {
                                                                                    nodePop2 = node3;
                                                                                } else {
                                                                                    if (mutableVector3 == null) {
                                                                                        mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                                                                    }
                                                                                    if (nodePop2 != null) {
                                                                                        mutableVector3.add(nodePop2);
                                                                                        nodePop2 = null;
                                                                                    }
                                                                                    mutableVector3.add(node3);
                                                                                }
                                                                            }
                                                                        }
                                                                        if (i9 == 1) {
                                                                        }
                                                                    }
                                                                    nodePop2 = HitTestResultKt.pop(mutableVector3);
                                                                }
                                                            }
                                                        } else {
                                                            nodePop2 = nodePop2.child;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (nodePop instanceof FocusTargetNode) {
                                        ((FocusTargetNode) nodePop).m418requestFocus3ESFkO8(7);
                                    } else {
                                        if ((nodePop.kindSet & 1024) != 0 && (nodePop instanceof DelegatingNode)) {
                                            int i10 = 0;
                                            for (Modifier.Node node4 = ((DelegatingNode) nodePop).delegate; node4 != null; node4 = node4.child) {
                                                if ((node4.kindSet & 1024) != 0) {
                                                    i10++;
                                                    if (i10 == 1) {
                                                        nodePop = node4;
                                                    } else {
                                                        if (mutableVector == null) {
                                                            mutableVector = new MutableVector(new Modifier.Node[16]);
                                                        }
                                                        if (nodePop != null) {
                                                            mutableVector.add(nodePop);
                                                            nodePop = null;
                                                        }
                                                        mutableVector.add(node4);
                                                    }
                                                }
                                            }
                                            if (i10 == 1) {
                                            }
                                        }
                                        nodePop = HitTestResultKt.pop(mutableVector);
                                    }
                                }
                            }
                            stylusHandwritingNode.onHandwritingSlopExceeded.invoke();
                            pointerInputChange9.consume();
                            pointerInputChange4 = pointerInputChange3;
                            pointerEventHandlerCoroutine5 = pointerEventHandlerCoroutine4;
                            this.L$0 = pointerEventHandlerCoroutine5;
                            this.L$1 = pointerInputChange4;
                            this.L$2 = null;
                            this.label = (byte) 3;
                            objAwaitPointerEvent2 = pointerEventHandlerCoroutine5.awaitPointerEvent(pointerEventPass2, this);
                        }
                        return unit2;
                    }
                    pointerEventHandlerCoroutine3 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objAwaitFirstDown2 = obj;
                }
                pointerInputChange3 = (PointerInputChange) objAwaitFirstDown2;
                int i11 = pointerInputChange3.type;
                long j = pointerInputChange3.position;
                if (i11 == 3 || i11 == 4) {
                    int i12 = (int) (j >> 32);
                    if (Float.intBitsToFloat(i12) >= CropImageView.DEFAULT_ASPECT_RATIO && Float.intBitsToFloat(i12) < ((int) (SuspendingPointerInputModifierNodeImpl.this.boundsSize >> 32))) {
                        int i13 = (int) (j & 4294967295L);
                        if (Float.intBitsToFloat(i13) >= CropImageView.DEFAULT_ASPECT_RATIO && Float.intBitsToFloat(i13) < ((int) (4294967295L & SuspendingPointerInputModifierNodeImpl.this.boundsSize))) {
                            z = true;
                        }
                        PointerEventPass pointerEventPass3 = (!stylusHandwritingNode.focused || z) ? pointerEventPass2 : PointerEventPass.Main;
                        pointerEventHandlerCoroutine4 = pointerEventHandlerCoroutine3;
                        pointerEventPass = pointerEventPass3;
                        this.L$0 = pointerEventHandlerCoroutine4;
                        this.L$1 = pointerInputChange3;
                        this.L$2 = pointerEventPass;
                        this.label = b2;
                        objAwaitPointerEvent = pointerEventHandlerCoroutine4.awaitPointerEvent(pointerEventPass, this);
                    }
                    z = false;
                    PointerEventPass pointerEventPass32 = (!stylusHandwritingNode.focused || z) ? pointerEventPass2 : PointerEventPass.Main;
                    pointerEventHandlerCoroutine4 = pointerEventHandlerCoroutine3;
                    pointerEventPass = pointerEventPass32;
                    this.L$0 = pointerEventHandlerCoroutine4;
                    this.L$1 = pointerInputChange3;
                    this.L$2 = pointerEventPass;
                    this.label = b2;
                    objAwaitPointerEvent = pointerEventHandlerCoroutine4.awaitPointerEvent(pointerEventPass, this);
                }
                return unit2;
            default:
                StatusLine statusLine = (StatusLine) this.L$1;
                byte b5 = this.label;
                if (b5 == 0) {
                    ResultKt.throwOnFailure(obj);
                    pointerEventHandlerCoroutine6 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                    this.L$0 = pointerEventHandlerCoroutine6;
                    this.label = (byte) 1;
                    objAwaitDown = SQLite.awaitDown(pointerEventHandlerCoroutine6, this);
                    if (objAwaitDown != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (b5 != 1) {
                    if (b5 != 2 && b5 != 3 && b5 != 4) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    unit = unit2;
                    return unit;
                }
                pointerEventHandlerCoroutine6 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                ResultKt.throwOnFailure(obj);
                objAwaitDown = obj;
                PointerEvent pointerEvent3 = (PointerEvent) objAwaitDown;
                ViewConfiguration viewConfiguration = (ViewConfiguration) statusLine.protocol;
                PointerInputChange pointerInputChange10 = (PointerInputChange) statusLine.message;
                PointerInputChange pointerInputChange11 = (PointerInputChange) pointerEvent3.changes.get(0);
                unit = unit2;
                if (pointerInputChange10 != null && pointerInputChange11.uptimeMillis - pointerInputChange10.uptimeMillis < viewConfiguration.getDoubleTapTimeoutMillis()) {
                    if (Offset.m435getDistanceimpl(Offset.m438minusMKHz9U(pointerInputChange10.position, pointerInputChange11.position)) < ScrollableKt.m94pointerSlopE8SPZFQ(viewConfiguration, pointerInputChange10.type)) {
                        statusLine.code++;
                    }
                    statusLine.message = pointerInputChange11;
                    zIsMouseOrTouchPad = SelectionGestures_androidKt.isMouseOrTouchPad(pointerEvent3);
                    if (zIsMouseOrTouchPad && (pointerEvent3.buttons & 33) != 0) {
                        List list4 = pointerEvent3.changes;
                        size = list4.size();
                        for (int i14 = 0; i14 < size; i14++) {
                            if (!((PointerInputChange) list4.get(i14)).isConsumed()) {
                            }
                        }
                        MediaSessionImpl$1 mediaSessionImpl$1 = (MediaSessionImpl$1) this.L$2;
                        this.L$0 = null;
                        this.label = (byte) 2;
                        break;
                    }
                    if (!zIsMouseOrTouchPad && (r6 = (TextDragObserver) obj4) != null) {
                        i4 = statusLine.code;
                        if (i4 != 1) {
                            this.L$0 = null;
                            this.label = (byte) 3;
                            break;
                        } else {
                            this.L$0 = null;
                            this.label = (byte) 4;
                            break;
                        }
                    }
                    return unit;
                }
                statusLine.code = 1;
                statusLine.message = pointerInputChange11;
                zIsMouseOrTouchPad = SelectionGestures_androidKt.isMouseOrTouchPad(pointerEvent3);
                if (zIsMouseOrTouchPad) {
                    List list42 = pointerEvent3.changes;
                    size = list42.size();
                    while (i14 < size) {
                    }
                    MediaSessionImpl$1 mediaSessionImpl$12 = (MediaSessionImpl$1) this.L$2;
                    this.L$0 = null;
                    this.label = (byte) 2;
                }
                if (!zIsMouseOrTouchPad) {
                    i4 = statusLine.code;
                    if (i4 != 1) {
                    }
                }
                return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LazyLayoutPagerKt$dragDirectionDetector$1$1$1(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$state = obj;
    }
}
