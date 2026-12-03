package androidx.compose.ui.node;

import android.os.Handler;
import androidx.collection.ArrayMap;
import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableObjectList;
import androidx.collection.ObjectIntMapKt;
import androidx.compose.foundation.BorderKt$$ExternalSyntheticLambda1;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.gestures.AnchoredDraggableState$$ExternalSyntheticLambda1;
import androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$3;
import androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDragScope$1;
import androidx.compose.foundation.gestures.DefaultDraggableAnchors;
import androidx.compose.runtime.IntStack;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt__DerivedStateKt;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.internal.AtomicInt;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.GraphicsLayerOwnerLayer;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.ListenerSet$$ExternalSyntheticLambda0;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.StuckPlayerDetector$StuckBufferingDetector;
import androidx.media3.common.util.StuckPlayerDetector$StuckPlayingDetector;
import androidx.media3.common.util.StuckPlayerDetector$StuckPlayingNotEndingDetector;
import androidx.media3.common.util.StuckPlayerDetector$StuckSuppressedDetector;
import androidx.media3.common.util.SystemClock;
import androidx.media3.exoplayer.ExoPlayerImpl;
import androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda52;
import androidx.media3.session.SequencedFutureManager$SequencedFuture;
import com.dokar.quickjs.QuickJs;
import com.metrolist.innertubex.InnerTube$executeMutation$2$1;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.uuid.UuidKt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class NodeChain {
    public final /* synthetic */ byte $r8$classId;
    public Object buffers;
    public Object cachedDiffer;
    public Object current;
    public Object head;
    public final Object innerCoordinator;
    public Object layoutNode;
    public Object outerCoordinator;
    public final Object sentinelHead;
    public Object stack;
    public final Object tail;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class Differ {
        public Object after;
        public int offset;
        public boolean shouldAttachOnInsert;
        public Object this$0;
        public Object node = new Object();
        public Object before = new ArrayMap(0);

        public boolean areItemsTheSame(int i, int i2) {
            Modifier.Element element = (Modifier.Element) ((MutableObjectList) this.before).get(this.offset + i);
            Modifier.Element element2 = (Modifier.Element) ((MutableObjectList) this.after).get(this.offset + i2);
            return Intrinsics.areEqual(element, element2) || element.getClass() == element2.getClass();
        }

        public SequencedFutureManager$SequencedFuture createSequencedFuture(Object obj) {
            SequencedFutureManager$SequencedFuture sequencedFutureManager$SequencedFuture;
            synchronized (this.node) {
                try {
                    int iObtainNextSequenceNumber = obtainNextSequenceNumber();
                    sequencedFutureManager$SequencedFuture = new SequencedFutureManager$SequencedFuture(iObtainNextSequenceNumber, obj);
                    if (this.shouldAttachOnInsert) {
                        sequencedFutureManager$SequencedFuture.setWithTheValueOfResultWhenClosed();
                    } else {
                        ((ArrayMap) this.before).put(Integer.valueOf(iObtainNextSequenceNumber), sequencedFutureManager$SequencedFuture);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return sequencedFutureManager$SequencedFuture;
        }

        public int obtainNextSequenceNumber() {
            int i;
            synchronized (this.node) {
                i = this.offset;
                this.offset = i + 1;
            }
            return i;
        }

        public void release() {
            ArrayList arrayList;
            synchronized (this.node) {
                try {
                    this.shouldAttachOnInsert = true;
                    arrayList = new ArrayList(((ArrayMap) this.before).values());
                    ((ArrayMap) this.before).clear();
                    if (((MediaControllerImplBase$$ExternalSyntheticLambda52) this.after) != null) {
                        Handler handler = (Handler) this.this$0;
                        handler.getClass();
                        handler.post((MediaControllerImplBase$$ExternalSyntheticLambda52) this.after);
                        this.after = null;
                        this.this$0 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((SequencedFutureManager$SequencedFuture) obj).setWithTheValueOfResultWhenClosed();
            }
        }

        public void setFutureResult(int i, Object obj) {
            synchronized (this.node) {
                try {
                    SequencedFutureManager$SequencedFuture sequencedFutureManager$SequencedFuture = (SequencedFutureManager$SequencedFuture) ((ArrayMap) this.before).remove(Integer.valueOf(i));
                    if (sequencedFutureManager$SequencedFuture != null) {
                        if (sequencedFutureManager$SequencedFuture.resultWhenClosed.getClass() == obj.getClass()) {
                            sequencedFutureManager$SequencedFuture.set(obj);
                        } else {
                            Log.w("SequencedFutureManager", "Type mismatch, expected " + sequencedFutureManager$SequencedFuture.resultWhenClosed.getClass() + ", but was " + obj.getClass());
                        }
                    }
                    if (((MediaControllerImplBase$$ExternalSyntheticLambda52) this.after) != null && ((ArrayMap) this.before).isEmpty()) {
                        release();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public NodeChain(Enum r3) {
        this.$r8$classId = (byte) 1;
        this.layoutNode = new BorderKt$$ExternalSyntheticLambda1((byte) 23);
        this.sentinelHead = new MutatorMutex();
        this.innerCoordinator = Stack.mutableStateOf$default(r3);
        this.outerCoordinator = Stack.mutableStateOf$default(r3);
        this.tail = SnapshotStateKt__DerivedStateKt.derivedStateOf(new AnchoredDraggableState$$ExternalSyntheticLambda1(this, (byte) 0));
        this.head = new ParcelableSnapshotMutableFloatState(Float.NaN);
        new AtomicInt(0);
        SnapshotKt.currentSnapshot().getSnapshotId();
        ObjectIntMapKt.EmptyObjectIntMap.getClass();
        this.current = new ParcelableSnapshotMutableFloatState(CropImageView.DEFAULT_ASPECT_RATIO);
        this.buffers = Stack.mutableStateOf$default(null);
        this.stack = Stack.mutableStateOf$default(new DefaultDraggableAnchors(EmptyList.INSTANCE, new float[0]));
        this.cachedDiffer = new AnchoredDraggableState$anchoredDragScope$1(this);
    }

    public static Object anchoredDrag$default(NodeChain nodeChain, Function3 function3, ContinuationImpl continuationImpl) {
        Object objMutate = ((MutatorMutex) nodeChain.sentinelHead).mutate(MutatePriority.Default, new InnerTube$executeMutation$2$1(nodeChain, function3, null, (byte) 1), continuationImpl);
        return objMutate == CoroutineSingletons.COROUTINE_SUSPENDED ? objMutate : Unit.INSTANCE;
    }

    public static Modifier.Node createAndInsertNodeAsChild(Modifier.Element element, Modifier.Node node) {
        Modifier.Node nodeCreate;
        if (element instanceof ModifierNodeElement) {
            nodeCreate = ((ModifierNodeElement) element).create();
            nodeCreate.kindSet = NodeKindKt.calculateNodeKindSetFromIncludingDelegates(nodeCreate);
        } else {
            BackwardsCompatNode backwardsCompatNode = new BackwardsCompatNode();
            backwardsCompatNode.kindSet = NodeKindKt.calculateNodeKindSetFrom(element);
            backwardsCompatNode.element = element;
            new HashSet();
            nodeCreate = backwardsCompatNode;
        }
        if (nodeCreate.isAttached) {
            InlineClassHelperKt.throwIllegalStateException("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        nodeCreate.insertedNodeAwaitingAttachForInvalidation = true;
        Modifier.Node node2 = node.child;
        if (node2 != null) {
            node2.parent = nodeCreate;
            nodeCreate.child = node2;
        }
        node.child = nodeCreate;
        nodeCreate.parent = node;
        return nodeCreate;
    }

    public static Modifier.Node detachAndRemoveNode(Modifier.Node node) {
        boolean z = node.isAttached;
        if (z) {
            MutableObjectIntMap mutableObjectIntMap = NodeKindKt.classToKindSetMap;
            if (!z) {
                InlineClassHelperKt.throwIllegalStateException("autoInvalidateRemovedNode called on unattached node");
            }
            NodeKindKt.autoInvalidateNodeIncludingDelegates(node, -1, 2);
            node.runDetachLifecycle$ui();
            node.markAsDetached$ui();
        }
        Modifier.Node node2 = node.child;
        Modifier.Node node3 = node.parent;
        if (node2 != null) {
            node2.parent = node3;
            node.child = null;
        }
        if (node3 != null) {
            node3.child = node2;
            node.parent = null;
        }
        node3.getClass();
        return node3;
    }

    public static void updateNode(Modifier.Element element, Modifier.Element element2, Modifier.Node node) {
        if ((element instanceof ModifierNodeElement) && (element2 instanceof ModifierNodeElement)) {
            node.getClass();
            ((ModifierNodeElement) element2).update(node);
            if (node.isAttached) {
                NodeKindKt.autoInvalidateUpdatedNode(node);
                return;
            } else {
                node.updatedNodeAwaitingAttachForInvalidation = true;
                return;
            }
        }
        if (!(node instanceof BackwardsCompatNode)) {
            InlineClassHelperKt.throwIllegalStateException("Unknown Modifier.Node type");
            return;
        }
        BackwardsCompatNode backwardsCompatNode = (BackwardsCompatNode) node;
        boolean z = backwardsCompatNode.isAttached;
        if (z) {
            if (!z) {
                InlineClassHelperKt.throwIllegalStateException("unInitializeModifier called on unattached node");
            }
            if ((backwardsCompatNode.kindSet & 8) != 0) {
                ((AndroidComposeView) HitTestResultKt.requireOwner(backwardsCompatNode)).onSemanticsChange();
            }
        }
        backwardsCompatNode.element = element2;
        backwardsCompatNode.kindSet = NodeKindKt.calculateNodeKindSetFrom(element2);
        if (backwardsCompatNode.isAttached) {
            backwardsCompatNode.initializeModifier(false);
        }
        if (node.isAttached) {
            NodeKindKt.autoInvalidateUpdatedNode(node);
        } else {
            node.updatedNodeAwaitingAttachForInvalidation = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object anchoredDrag(Object obj, MutatePriority mutatePriority, Function4 function4, ContinuationImpl continuationImpl) {
        AnchoredDraggableState$anchoredDrag$3 anchoredDraggableState$anchoredDrag$3;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = (ParcelableSnapshotMutableState) this.buffers;
        if (continuationImpl instanceof AnchoredDraggableState$anchoredDrag$3) {
            anchoredDraggableState$anchoredDrag$3 = (AnchoredDraggableState$anchoredDrag$3) continuationImpl;
            int i = anchoredDraggableState$anchoredDrag$3.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anchoredDraggableState$anchoredDrag$3.label = i - Integer.MIN_VALUE;
            } else {
                anchoredDraggableState$anchoredDrag$3 = new AnchoredDraggableState$anchoredDrag$3(this, continuationImpl);
            }
        }
        Object obj2 = anchoredDraggableState$anchoredDrag$3.result;
        int i2 = anchoredDraggableState$anchoredDrag$3.label;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj2);
                if (!getAnchors().hasPositionFor(obj)) {
                    if (((Boolean) ((Function1) this.layoutNode).invoke(obj)).booleanValue()) {
                        ((ParcelableSnapshotMutableState) this.outerCoordinator).setValue(obj);
                        ((ParcelableSnapshotMutableState) this.innerCoordinator).setValue(obj);
                    }
                    return Unit.INSTANCE;
                }
                MutatorMutex mutatorMutex = (MutatorMutex) this.sentinelHead;
                QuickJs.C00594 c00594 = new QuickJs.C00594((Object) this, obj, (Object) function4, continuation, (byte) 1);
                anchoredDraggableState$anchoredDrag$3.label = 1;
                Object objMutate = mutatorMutex.mutate(mutatePriority, c00594, anchoredDraggableState$anchoredDrag$3);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objMutate == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj2);
            }
            parcelableSnapshotMutableState.setValue(null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            parcelableSnapshotMutableState.setValue(null);
            throw th;
        }
    }

    public DefaultDraggableAnchors getAnchors() {
        return (DefaultDraggableAnchors) ((ParcelableSnapshotMutableState) this.stack).getValue();
    }

    /* renamed from: has-H91voCI$ui, reason: not valid java name */
    public boolean m662hasH91voCI$ui(int i) {
        return (((Modifier.Node) this.head).aggregateChildKindSet & i) != 0;
    }

    public float newOffsetForDelta$foundation(float f) {
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = (ParcelableSnapshotMutableFloatState) this.head;
        return UuidKt.coerceIn((Float.isNaN(parcelableSnapshotMutableFloatState.getFloatValue()) ? CropImageView.DEFAULT_ASPECT_RATIO : parcelableSnapshotMutableFloatState.getFloatValue()) + f, getAnchors().minPosition(), getAnchors().maxPosition());
    }

    public void propagateCoordinator(Modifier.Node node, NodeCoordinator nodeCoordinator) {
        for (Modifier.Node node2 = node.parent; node2 != null; node2 = node2.parent) {
            if (node2 == ((NodeChain$sentinelHead$1) this.sentinelHead)) {
                LayoutNode parent$ui = ((LayoutNode) this.layoutNode).getParent$ui();
                nodeCoordinator.wrappedBy = parent$ui != null ? (InnerNodeCoordinator) parent$ui.nodes.innerCoordinator : null;
                this.outerCoordinator = nodeCoordinator;
                return;
            } else {
                if ((node2.kindSet & 2) != 0) {
                    return;
                }
                node2.updateCoordinator$ui(nodeCoordinator);
            }
        }
    }

    public float requireOffset() {
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = (ParcelableSnapshotMutableFloatState) this.head;
        if (Float.isNaN(parcelableSnapshotMutableFloatState.getFloatValue())) {
            androidx.compose.foundation.internal.InlineClassHelperKt.throwIllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return parcelableSnapshotMutableFloatState.getFloatValue();
    }

    public void runAttachLifecycle() {
        for (Modifier.Node node = (Modifier.Node) this.head; node != null; node = node.child) {
            node.runAttachLifecycle$ui();
            if (node.insertedNodeAwaitingAttachForInvalidation) {
                MutableObjectIntMap mutableObjectIntMap = NodeKindKt.classToKindSetMap;
                if (!node.isAttached) {
                    InlineClassHelperKt.throwIllegalStateException("autoInvalidateInsertedNode called on unattached node");
                }
                NodeKindKt.autoInvalidateNodeIncludingDelegates(node, -1, 1);
            }
            if (node.updatedNodeAwaitingAttachForInvalidation) {
                NodeKindKt.autoInvalidateUpdatedNode(node);
            }
            node.insertedNodeAwaitingAttachForInvalidation = false;
            node.updatedNodeAwaitingAttachForInvalidation = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x026b, code lost:
    
        r13 = r28 + 2;
        r11 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0271, code lost:
    
        r1 = r1 + 1;
        r12 = r20;
        r11 = r21;
        r13 = r26;
        r14 = r29;
        r35 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0151, code lost:
    
        r26 = r13;
        r29 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0157, code lost:
    
        if ((r19 & 1) != 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0159, code lost:
    
        r11 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x015b, code lost:
    
        r11 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x015d, code lost:
    
        r13 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x015e, code lost:
    
        if (r13 > r1) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0160, code lost:
    
        if (r13 == r12) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0162, code lost:
    
        if (r13 == r1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0164, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0172, code lost:
    
        if (r20[(r13 + 1) + r17] >= r20[(r13 - 1) + r17]) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0175, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0177, code lost:
    
        r11 = r20[(r13 - 1) + r17];
        r14 = r11 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0180, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0182, code lost:
    
        r11 = r20[(r13 + 1) + r17];
        r14 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0189, code lost:
    
        r22 = r10 - ((r5 - r14) - r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x018f, code lost:
    
        if (r1 == 0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0191, code lost:
    
        r25 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0194, code lost:
    
        r25 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0196, code lost:
    
        if (r14 != r11) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0198, code lost:
    
        r27 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x019b, code lost:
    
        r27 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x019d, code lost:
    
        r25 = r22 + (r25 & r27);
        r22 = r11;
        r11 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01a7, code lost:
    
        if (r14 <= r7) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01a9, code lost:
    
        if (r11 <= r15) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01ab, code lost:
    
        r27 = r11;
        r28 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01b7, code lost:
    
        if (r6.areItemsTheSame(r14 - 1, r27 - 1) == false) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01b9, code lost:
    
        r14 = r14 - 1;
        r11 = r27 - 1;
        r13 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01c0, code lost:
    
        r27 = r11;
        r28 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01c4, code lost:
    
        r20[r17 + r28] = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01c8, code lost:
    
        if (r24 == 0) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01ca, code lost:
    
        r11 = r19 - r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01cc, code lost:
    
        if (r11 < r12) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ce, code lost:
    
        if (r11 > r1) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01d4, code lost:
    
        if (r16[r17 + r11] < r14) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01d6, code lost:
    
        r26[r33] = r14;
        r11 = 1;
        r26[1] = r27;
        r26[r32] = r22;
        r26[3] = r25;
        r26[4] = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0112 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void structuralUpdate(int i, MutableObjectList mutableObjectList, MutableObjectList mutableObjectList2, Modifier.Node node, boolean z) {
        int i2;
        int[] iArr;
        int[] iArr2;
        char c;
        char c2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Differ differ = (Differ) this.cachedDiffer;
        if (differ == null) {
            differ = new Differ();
            differ.this$0 = this;
            differ.node = node;
            differ.offset = i;
            differ.before = mutableObjectList;
            differ.after = mutableObjectList2;
            differ.shouldAttachOnInsert = z;
            this.cachedDiffer = differ;
        } else {
            differ.node = node;
            differ.offset = i;
            differ.before = mutableObjectList;
            differ.after = mutableObjectList2;
            differ.shouldAttachOnInsert = z;
        }
        NodeChain nodeChain = (NodeChain) differ.this$0;
        this.cachedDiffer = null;
        int i8 = mutableObjectList._size - i;
        int i9 = mutableObjectList2._size - i;
        char c3 = 2;
        int i10 = ((i8 + i9) + 1) / 2;
        IntStack intStack = new IntStack(i10 * 3);
        IntStack intStack2 = new IntStack(i10 * 4);
        int i11 = 0;
        intStack2.pushRange(0, i8, 0, i9);
        int i12 = (i10 * 2) + 1;
        int[] iArr3 = new int[i12];
        int[] iArr4 = new int[i12];
        int[] iArr5 = new int[5];
        while (true) {
            int i13 = intStack2.tos;
            if (i13 == 0) {
                break;
            }
            char c4 = c3;
            int[] iArr6 = intStack2.slots;
            int i14 = i11;
            int i15 = i13 - 1;
            intStack2.tos = i15;
            int i16 = iArr6[i15];
            int i17 = i13 - 2;
            intStack2.tos = i17;
            int i18 = iArr6[i17];
            int i19 = i13 - 3;
            intStack2.tos = i19;
            int i20 = iArr6[i19];
            int i21 = i13 - 4;
            intStack2.tos = i21;
            int i22 = iArr6[i21];
            int i23 = i20 - i22;
            int i24 = i12;
            int i25 = i16 - i18;
            int[] iArr7 = iArr3;
            if (i23 < 1 || i25 < 1) {
                iArr = iArr4;
                iArr2 = iArr5;
            } else {
                int i26 = 1;
                int i27 = ((i23 + i25) + 1) / 2;
                int i28 = i24 / 2;
                int i29 = i28 + 1;
                iArr7[i29] = i22;
                iArr4[i29] = i20;
                int i30 = i14;
                while (i30 < i27) {
                    int i31 = i23 - i25;
                    int i32 = i27;
                    iArr = iArr4;
                    int i33 = -i30;
                    int i34 = (Math.abs(i31) & 1) == i26 ? 1 : i14;
                    int i35 = i33;
                    while (true) {
                        if (i35 > i30) {
                            break;
                        }
                        if (i35 != i33) {
                            if (i35 != i30) {
                                i3 = i35;
                                iArr2 = iArr5;
                                if (iArr7[i35 + 1 + i28] > iArr7[(i3 - 1) + i28]) {
                                }
                                int i36 = ((i5 - i22) + i18) - i3;
                                int i37 = i36 - ((i30 != 0 ? 1 : i14) & (i5 == i4 ? 1 : i14));
                                int i38 = i4;
                                i6 = i36;
                                while (i5 < i20 && i6 < i16 && differ.areItemsTheSame(i5, i6)) {
                                    i5++;
                                    i6++;
                                }
                                iArr7[i28 + i3] = i5;
                                if (i34 != 0) {
                                    int i39 = i6;
                                    int i40 = i31 - i3;
                                    i7 = i23;
                                    if (i40 >= i33 + 1 && i40 <= i30 - 1 && iArr[i28 + i40] <= i5) {
                                        iArr2[i14] = i38;
                                        iArr2[1] = i37;
                                        iArr2[c4] = i5;
                                        iArr2[3] = i39;
                                        iArr2[4] = i14;
                                        c = 1;
                                        break;
                                    }
                                } else {
                                    i7 = i23;
                                }
                                i35 = i3 + 2;
                                iArr5 = iArr2;
                                i23 = i7;
                            } else {
                                i3 = i35;
                                iArr2 = iArr5;
                            }
                            i4 = iArr7[(i3 - 1) + i28];
                            i5 = i4 + 1;
                            int i362 = ((i5 - i22) + i18) - i3;
                            int i372 = i362 - ((i30 != 0 ? 1 : i14) & (i5 == i4 ? 1 : i14));
                            int i382 = i4;
                            i6 = i362;
                            while (i5 < i20) {
                                i5++;
                                i6++;
                            }
                            iArr7[i28 + i3] = i5;
                            if (i34 != 0) {
                            }
                            i35 = i3 + 2;
                            iArr5 = iArr2;
                            i23 = i7;
                        } else {
                            i3 = i35;
                            iArr2 = iArr5;
                        }
                        i4 = iArr7[i3 + 1 + i28];
                        i5 = i4;
                        int i3622 = ((i5 - i22) + i18) - i3;
                        int i3722 = i3622 - ((i30 != 0 ? 1 : i14) & (i5 == i4 ? 1 : i14));
                        int i3822 = i4;
                        i6 = i3622;
                        while (i5 < i20) {
                        }
                        iArr7[i28 + i3] = i5;
                        if (i34 != 0) {
                        }
                        i35 = i3 + 2;
                        iArr5 = iArr2;
                        i23 = i7;
                    }
                    if (Math.min(iArr2[c4] - iArr2[i14], iArr2[3] - iArr2[c]) > 0) {
                        int i41 = iArr2[i14];
                        int i42 = iArr2[c];
                        int i43 = iArr2[3] - i42;
                        int iMin = iArr2[c4] - i41;
                        if (i43 != iMin) {
                            iMin = Math.min(iMin, i43);
                            int i44 = iArr2[4];
                            int i45 = i44 != 0 ? 1 : i14;
                            int i46 = iArr2[3];
                            c2 = 1;
                            int i47 = iArr2[1];
                            int i48 = i46 - i47;
                            int i49 = iArr2[c4];
                            int i50 = iArr2[i14];
                            int i51 = i41 + (((i48 > i49 - i50 ? 1 : i14) | i45) ^ 1);
                            i42 += (((i46 - i47 > i49 - i50 ? 1 : i14) ^ 1) | (i44 != 0 ? 1 : i14)) ^ 1;
                            i41 = i51;
                        } else {
                            c2 = 1;
                        }
                        intStack.pushDiagonal(i41, i42, iMin);
                    } else {
                        c2 = c;
                    }
                    intStack2.pushRange(i22, iArr2[i14], i18, iArr2[c2]);
                    intStack2.pushRange(iArr2[c4], i20, iArr2[3], i16);
                }
                iArr = iArr4;
                iArr2 = iArr5;
            }
            c3 = c4;
            i11 = i14;
            i12 = i24;
            iArr3 = iArr7;
            iArr4 = iArr;
            iArr5 = iArr2;
        }
        int i52 = i11;
        int i53 = intStack.tos;
        if (i53 % 3 != 0) {
            InlineClassHelperKt.throwIllegalStateException("Array size not a multiple of 3");
        }
        if (i53 > 3) {
            i2 = i52;
            intStack.quickSort(i2, i53 - 3);
        } else {
            i2 = i52;
        }
        intStack.pushDiagonal(i8, i9, i2);
        int i54 = i2;
        int i55 = i54;
        int i56 = i55;
        while (i54 < intStack.tos) {
            int[] iArr8 = intStack.slots;
            int i57 = iArr8[i54];
            int i58 = iArr8[i54 + 2];
            int i59 = i57 - i58;
            int i60 = iArr8[i54 + 1] - i58;
            i54 += 3;
            while (i55 < i59) {
                Modifier.Node node2 = ((Modifier.Node) differ.node).child;
                node2.getClass();
                if ((node2.kindSet & 2) != 0) {
                    NodeCoordinator nodeCoordinator = node2.coordinator;
                    nodeCoordinator.getClass();
                    NodeCoordinator nodeCoordinator2 = nodeCoordinator.wrappedBy;
                    NodeCoordinator nodeCoordinator3 = nodeCoordinator.wrapped;
                    nodeCoordinator3.getClass();
                    if (nodeCoordinator2 != null) {
                        nodeCoordinator2.wrapped = nodeCoordinator3;
                    }
                    nodeCoordinator3.wrappedBy = nodeCoordinator2;
                    nodeChain.propagateCoordinator((Modifier.Node) differ.node, nodeCoordinator3);
                }
                differ.node = detachAndRemoveNode(node2);
                i55++;
            }
            while (i56 < i60) {
                Modifier.Node nodeCreateAndInsertNodeAsChild = createAndInsertNodeAsChild((Modifier.Element) ((MutableObjectList) differ.after).get(differ.offset + i56), (Modifier.Node) differ.node);
                differ.node = nodeCreateAndInsertNodeAsChild;
                if (differ.shouldAttachOnInsert) {
                    Modifier.Node node3 = nodeCreateAndInsertNodeAsChild.child;
                    node3.getClass();
                    NodeCoordinator nodeCoordinator4 = node3.coordinator;
                    nodeCoordinator4.getClass();
                    LayoutModifierNode layoutModifierNodeAsLayoutModifierNode = HitTestResultKt.asLayoutModifierNode((Modifier.Node) differ.node);
                    if (layoutModifierNodeAsLayoutModifierNode != null) {
                        LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = new LayoutModifierNodeCoordinator((LayoutNode) nodeChain.layoutNode, layoutModifierNodeAsLayoutModifierNode);
                        ((Modifier.Node) differ.node).updateCoordinator$ui(layoutModifierNodeCoordinator);
                        nodeChain.propagateCoordinator((Modifier.Node) differ.node, layoutModifierNodeCoordinator);
                        layoutModifierNodeCoordinator.wrappedBy = nodeCoordinator4.wrappedBy;
                        layoutModifierNodeCoordinator.wrapped = nodeCoordinator4;
                        nodeCoordinator4.wrappedBy = layoutModifierNodeCoordinator;
                    } else {
                        ((Modifier.Node) differ.node).updateCoordinator$ui(nodeCoordinator4);
                    }
                    ((Modifier.Node) differ.node).markAsAttached$ui();
                    ((Modifier.Node) differ.node).runAttachLifecycle$ui();
                    Modifier.Node node4 = (Modifier.Node) differ.node;
                    MutableObjectIntMap mutableObjectIntMap = NodeKindKt.classToKindSetMap;
                    if (!node4.isAttached) {
                        InlineClassHelperKt.throwIllegalStateException("autoInvalidateInsertedNode called on unattached node");
                    }
                    NodeKindKt.autoInvalidateNodeIncludingDelegates(node4, -1, 1);
                } else {
                    nodeCreateAndInsertNodeAsChild.insertedNodeAwaitingAttachForInvalidation = true;
                }
                i56++;
            }
            while (true) {
                int i61 = i58 - 1;
                if (i58 > 0) {
                    Modifier.Node node5 = ((Modifier.Node) differ.node).child;
                    node5.getClass();
                    differ.node = node5;
                    Modifier.Element element = (Modifier.Element) ((MutableObjectList) differ.before).get(differ.offset + i55);
                    Modifier.Element element2 = (Modifier.Element) ((MutableObjectList) differ.after).get(differ.offset + i56);
                    if (!Intrinsics.areEqual(element, element2)) {
                        updateNode(element, element2, (Modifier.Node) differ.node);
                    }
                    i55++;
                    i56++;
                    i58 = i61;
                }
            }
        }
        this.cachedDiffer = differ;
        int i62 = i2;
        for (Modifier.Node node6 = ((TailModifierNode) this.tail).parent; node6 != null && node6 != ((NodeChain$sentinelHead$1) this.sentinelHead); node6 = node6.parent) {
            i62 |= node6.kindSet;
            node6.aggregateChildKindSet = i62;
        }
    }

    public void syncCoordinators() {
        LayoutModifierNodeCoordinator layoutModifierNodeCoordinator;
        LayoutNode layoutNode = (LayoutNode) this.layoutNode;
        NodeCoordinator nodeCoordinator = (InnerNodeCoordinator) this.innerCoordinator;
        for (Modifier.Node node = ((TailModifierNode) this.tail).parent; node != null; node = node.parent) {
            LayoutModifierNode layoutModifierNodeAsLayoutModifierNode = HitTestResultKt.asLayoutModifierNode(node);
            if (layoutModifierNodeAsLayoutModifierNode != null) {
                NodeCoordinator nodeCoordinator2 = node.coordinator;
                if (nodeCoordinator2 != null) {
                    LayoutModifierNodeCoordinator layoutModifierNodeCoordinator2 = (LayoutModifierNodeCoordinator) nodeCoordinator2;
                    LayoutModifierNode layoutModifierNode = layoutModifierNodeCoordinator2.layoutModifierNode;
                    layoutModifierNodeCoordinator2.setLayoutModifierNode$ui(layoutModifierNodeAsLayoutModifierNode);
                    layoutModifierNodeCoordinator = layoutModifierNodeCoordinator2;
                    if (layoutModifierNode != node) {
                        OwnedLayer ownedLayer = layoutModifierNodeCoordinator2.layer;
                        layoutModifierNodeCoordinator = layoutModifierNodeCoordinator2;
                        if (ownedLayer != null) {
                            ((GraphicsLayerOwnerLayer) ownedLayer).invalidate();
                            layoutModifierNodeCoordinator = layoutModifierNodeCoordinator2;
                        }
                    }
                } else {
                    LayoutModifierNodeCoordinator layoutModifierNodeCoordinator3 = new LayoutModifierNodeCoordinator(layoutNode, layoutModifierNodeAsLayoutModifierNode);
                    node.updateCoordinator$ui(layoutModifierNodeCoordinator3);
                    layoutModifierNodeCoordinator = layoutModifierNodeCoordinator3;
                }
                nodeCoordinator.wrappedBy = layoutModifierNodeCoordinator;
                layoutModifierNodeCoordinator.wrapped = nodeCoordinator;
                nodeCoordinator = layoutModifierNodeCoordinator;
            } else {
                node.updateCoordinator$ui(nodeCoordinator);
            }
        }
        LayoutNode parent$ui = layoutNode.getParent$ui();
        nodeCoordinator.wrappedBy = parent$ui != null ? (InnerNodeCoordinator) parent$ui.nodes.innerCoordinator : null;
        this.outerCoordinator = nodeCoordinator;
    }

    public String toString() {
        switch (this.$r8$classId) {
            case 0:
                StringBuilder sb = new StringBuilder("[");
                Modifier.Node node = (Modifier.Node) this.head;
                TailModifierNode tailModifierNode = (TailModifierNode) this.tail;
                if (node == tailModifierNode) {
                    sb.append("]");
                } else {
                    while (true) {
                        if (node != null && node != tailModifierNode) {
                            sb.append(String.valueOf(node));
                            if (node.child == tailModifierNode) {
                                sb.append("]");
                            } else {
                                sb.append(",");
                                node = node.child;
                            }
                        }
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public NodeChain(ExoPlayerImpl exoPlayerImpl, ExoPlayerImpl.ComponentListener componentListener, SystemClock systemClock, int i, int i2) {
        this.$r8$classId = (byte) 2;
        this.layoutNode = exoPlayerImpl;
        this.innerCoordinator = componentListener;
        this.outerCoordinator = systemClock;
        this.tail = new Timeline.Period();
        this.head = systemClock.createHandler(exoPlayerImpl.applicationLooper, new ListenerSet$$ExternalSyntheticLambda0((byte) 1, this));
        this.current = new StuckPlayerDetector$StuckBufferingDetector(this);
        this.buffers = new StuckPlayerDetector$StuckPlayingDetector(this, i);
        this.stack = new StuckPlayerDetector$StuckPlayingNotEndingDetector(this, i2);
        this.cachedDiffer = new StuckPlayerDetector$StuckSuppressedDetector(this);
        Player.Listener listener = new Player.Listener() { // from class: androidx.media3.common.util.StuckPlayerDetector$1
            @Override // androidx.media3.common.Player.Listener
            public final void onEvents(Player player, Player.Events events) {
                NodeChain nodeChain = this.this$0;
                ((StuckPlayerDetector$StuckBufferingDetector) nodeChain.current).update();
                ((StuckPlayerDetector$StuckPlayingDetector) nodeChain.buffers).update();
                ((StuckPlayerDetector$StuckPlayingNotEndingDetector) nodeChain.stack).update();
                ((StuckPlayerDetector$StuckSuppressedDetector) nodeChain.cachedDiffer).update();
            }
        };
        this.sentinelHead = listener;
        exoPlayerImpl.listeners.add(listener);
    }

    public NodeChain(LayoutNode layoutNode) {
        this.$r8$classId = (byte) 0;
        this.layoutNode = layoutNode;
        NodeChain$sentinelHead$1 nodeChain$sentinelHead$1 = new NodeChain$sentinelHead$1();
        nodeChain$sentinelHead$1.aggregateChildKindSet = -1;
        this.sentinelHead = nodeChain$sentinelHead$1;
        InnerNodeCoordinator innerNodeCoordinator = new InnerNodeCoordinator(layoutNode);
        this.innerCoordinator = innerNodeCoordinator;
        this.outerCoordinator = innerNodeCoordinator;
        TailModifierNode tailModifierNode = innerNodeCoordinator.tail;
        this.tail = tailModifierNode;
        this.head = tailModifierNode;
        this.current = new MutableObjectList();
    }
}
