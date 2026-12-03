package androidx.compose.ui.focus;

import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import androidx.collection.MutableLongSet;
import androidx.collection.MutableObjectList;
import androidx.compose.material3.TimePickerKt$$ExternalSyntheticLambda36;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyInputModifierNode;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.HitTestResultKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.TailModifierNode;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.unit.LayoutDirection;
import coil3.compose.internal.UtilsKt$$ExternalSyntheticLambda0;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import io.ktor.websocket.RawWebSocketCommonKt$$ExternalSyntheticLambda0;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class FocusOwnerImpl implements FocusOwner {
    public FocusTargetNode activeFocusTargetNode;
    public final FocusInvalidationManager focusInvalidationManager;
    public MutableLongSet keysCurrentlyDown;
    public final AndroidComposeView owner;
    public final AndroidComposeView platformFocusOwner;
    public final FocusTargetNode rootFocusNode = new FocusTargetNode(2, null, 14);
    public final FocusOwnerImpl$modifier$1 modifier = new ModifierNodeElement() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$1
        @Override // androidx.compose.ui.node.ModifierNodeElement
        public final Modifier.Node create() {
            return this.this$0.rootFocusNode;
        }

        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return this.this$0.rootFocusNode.hashCode();
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public final void update(Modifier.Node node) {
        }
    };
    public final MutableObjectList listeners = new MutableObjectList(1);

    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.ui.focus.FocusOwnerImpl$modifier$1] */
    public FocusOwnerImpl(AndroidComposeView androidComposeView, AndroidComposeView androidComposeView2) {
        this.platformFocusOwner = androidComposeView;
        this.owner = androidComposeView2;
        this.focusInvalidationManager = new FocusInvalidationManager(this, androidComposeView2);
    }

    public final boolean clearFocus(boolean z) {
        NodeChain nodeChain;
        if (getActiveFocusTargetNode() != null) {
            FocusTargetNode activeFocusTargetNode = getActiveFocusTargetNode();
            setActiveFocusTargetNode(null);
            if (activeFocusTargetNode != null) {
                FocusStateImpl focusStateImpl = FocusStateImpl.Active;
                FocusStateImpl focusStateImpl2 = FocusStateImpl.Inactive;
                activeFocusTargetNode.dispatchFocusCallbacks$ui(focusStateImpl, focusStateImpl2);
                if (!activeFocusTargetNode.node.isAttached) {
                    InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
                }
                Modifier.Node node = activeFocusTargetNode.node.parent;
                LayoutNode layoutNodeRequireLayoutNode = HitTestResultKt.requireLayoutNode(activeFocusTargetNode);
                while (layoutNodeRequireLayoutNode != null) {
                    if ((((Modifier.Node) layoutNodeRequireLayoutNode.nodes.head).aggregateChildKindSet & 1024) != 0) {
                        while (node != null) {
                            if ((node.kindSet & 1024) != 0) {
                                Modifier.Node nodePop = node;
                                MutableVector mutableVector = null;
                                while (nodePop != null) {
                                    if (nodePop instanceof FocusTargetNode) {
                                        ((FocusTargetNode) nodePop).dispatchFocusCallbacks$ui(FocusStateImpl.ActiveParent, focusStateImpl2);
                                    } else if ((nodePop.kindSet & 1024) != 0 && (nodePop instanceof DelegatingNode)) {
                                        int i = 0;
                                        for (Modifier.Node node2 = ((DelegatingNode) nodePop).delegate; node2 != null; node2 = node2.child) {
                                            if ((node2.kindSet & 1024) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    nodePop = node2;
                                                } else {
                                                    if (mutableVector == null) {
                                                        mutableVector = new MutableVector(new Modifier.Node[16]);
                                                    }
                                                    if (nodePop != null) {
                                                        mutableVector.add(nodePop);
                                                        nodePop = null;
                                                    }
                                                    mutableVector.add(node2);
                                                }
                                            }
                                        }
                                        if (i == 1) {
                                        }
                                    }
                                    nodePop = HitTestResultKt.pop(mutableVector);
                                }
                            }
                            node = node.parent;
                        }
                    }
                    layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui();
                    node = (layoutNodeRequireLayoutNode == null || (nodeChain = layoutNodeRequireLayoutNode.nodes) == null) ? null : (TailModifierNode) nodeChain.tail;
                }
            }
        }
        return true;
    }

    /* renamed from: clearFocus-I7lrPNg, reason: not valid java name */
    public final boolean m409clearFocusI7lrPNg(int i, boolean z, boolean z2) {
        int iOrdinal;
        boolean z3 = true;
        if (z || (iOrdinal = FocusTraversalKt.m425performCustomClearFocusMxy_nc0(this.rootFocusNode, i).ordinal()) == 0) {
            clearFocus(z);
        } else {
            if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
                PathKt$$ExternalSyntheticBUOutline0.m$1();
                return false;
            }
            z3 = false;
        }
        if (z3 && z2) {
            clearOwnerFocus();
        }
        return z3;
    }

    public final void clearOwnerFocus() {
        AndroidComposeView androidComposeView = this.platformFocusOwner;
        if (androidComposeView.isFocused() || androidComposeView.hasFocus()) {
            androidComposeView.clearFocus();
        } else if (androidComposeView.hasFocus()) {
            View viewFindFocus = androidComposeView.findFocus();
            if (viewFindFocus != null) {
                viewFindFocus.clearFocus();
            }
            androidComposeView.clearFocus();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e5 A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x0030, B:17:0x0036, B:18:0x003c, B:20:0x0044, B:22:0x0049, B:24:0x004f, B:28:0x0055, B:126:0x0171, B:128:0x0177, B:129:0x017a, B:131:0x0185, B:134:0x0193, B:138:0x019d, B:141:0x01a3, B:142:0x01a8, B:145:0x01b0, B:147:0x01b6, B:149:0x01ba, B:151:0x01c2, B:153:0x01c8, B:157:0x01d0, B:159:0x01d9, B:160:0x01dd, B:161:0x01e0, B:164:0x01e6, B:165:0x01eb, B:166:0x01ee, B:168:0x01f4, B:170:0x01f8, B:173:0x0201, B:175:0x0209, B:182:0x0220, B:184:0x0225, B:186:0x0229, B:209:0x026b, B:190:0x0235, B:192:0x023b, B:194:0x023f, B:196:0x0247, B:198:0x024d, B:202:0x0255, B:204:0x025e, B:205:0x0262, B:206:0x0265, B:210:0x0270, B:214:0x0280, B:216:0x0285, B:218:0x0289, B:241:0x02cb, B:222:0x0295, B:224:0x029b, B:226:0x029f, B:228:0x02a7, B:230:0x02ad, B:234:0x02b5, B:236:0x02be, B:237:0x02c2, B:238:0x02c5, B:243:0x02d2, B:245:0x02d9, B:32:0x005d, B:34:0x0063, B:35:0x0066, B:37:0x006e, B:40:0x007c, B:44:0x0086, B:75:0x00db, B:77:0x00df, B:47:0x008b, B:49:0x0091, B:51:0x0095, B:53:0x009d, B:55:0x00a3, B:59:0x00ab, B:61:0x00b4, B:62:0x00b8, B:63:0x00bb, B:66:0x00c1, B:67:0x00c6, B:68:0x00c9, B:70:0x00cf, B:72:0x00d3, B:78:0x00e5, B:80:0x00eb, B:81:0x00ee, B:83:0x00f8, B:86:0x0106, B:90:0x0110, B:121:0x0165, B:123:0x0169, B:93:0x0115, B:95:0x011b, B:97:0x011f, B:99:0x0127, B:101:0x012d, B:105:0x0135, B:107:0x013e, B:108:0x0142, B:109:0x0145, B:112:0x014b, B:113:0x0150, B:114:0x0153, B:116:0x0159, B:118:0x015d), top: B:255:0x0007 }] */
    /* JADX WARN: Type inference failed for: r0v20, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r12v24, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v25, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v29, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v30, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v34, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v43, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v44 */
    /* JADX WARN: Type inference failed for: r12v45, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v49 */
    /* JADX WARN: Type inference failed for: r12v64 */
    /* JADX WARN: Type inference failed for: r12v65 */
    /* JADX WARN: Type inference failed for: r12v66 */
    /* JADX WARN: Type inference failed for: r12v67 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* renamed from: dispatchKeyEvent-YhN2O0w, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m410dispatchKeyEventYhN2O0w(KeyEvent keyEvent, Function0 function0) {
        Object obj;
        Modifier.Node node;
        NodeChain nodeChain;
        Object obj2;
        NodeChain nodeChain2;
        int size;
        NodeChain nodeChain3;
        boolean z;
        FocusTargetNode focusTargetNode = this.rootFocusNode;
        Trace.beginSection("FocusOwnerImpl:dispatchKeyEvent");
        try {
            if (this.focusInvalidationManager.isInvalidationScheduled) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
                return false;
            }
            if (!m414validateKeyEventZmokQxo(keyEvent)) {
                return false;
            }
            FocusTargetNode focusTargetNodeFindActiveFocusNode = FocusTraversalKt.findActiveFocusNode(focusTargetNode);
            if (focusTargetNodeFindActiveFocusNode != null) {
                if (!focusTargetNodeFindActiveFocusNode.node.isAttached) {
                    InlineClassHelperKt.throwIllegalStateException("visitLocalDescendants called on an unattached node");
                }
                Modifier.Node node2 = focusTargetNodeFindActiveFocusNode.node;
                if ((node2.aggregateChildKindSet & 9216) != 0) {
                    node = null;
                    for (Modifier.Node node3 = node2.child; node3 != null; node3 = node3.child) {
                        int i = node3.kindSet;
                        if ((i & 9216) != 0) {
                            if ((i & 1024) != 0) {
                                break;
                            }
                            node = node3;
                        }
                    }
                } else {
                    node = null;
                }
                if (node == null) {
                }
            } else if (focusTargetNodeFindActiveFocusNode == null) {
                if (!focusTargetNode.node.isAttached) {
                    InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
                }
                Modifier.Node node4 = focusTargetNode.node.parent;
                LayoutNode layoutNodeRequireLayoutNode = HitTestResultKt.requireLayoutNode(focusTargetNode);
                loop15: while (true) {
                    if (layoutNodeRequireLayoutNode == null) {
                        obj = null;
                        break;
                    }
                    if ((((Modifier.Node) layoutNodeRequireLayoutNode.nodes.head).aggregateChildKindSet & 8192) != 0) {
                        while (node4 != null) {
                            if ((node4.kindSet & 8192) != 0) {
                                Modifier.Node nodePop = node4;
                                MutableVector mutableVector = null;
                                while (nodePop != null) {
                                    if (nodePop instanceof KeyInputModifierNode) {
                                        obj = nodePop;
                                        break loop15;
                                    }
                                    if ((nodePop.kindSet & 8192) != 0 && (nodePop instanceof DelegatingNode)) {
                                        Modifier.Node node5 = ((DelegatingNode) nodePop).delegate;
                                        int i2 = 0;
                                        nodePop = nodePop;
                                        mutableVector = mutableVector;
                                        while (node5 != null) {
                                            if ((node5.kindSet & 8192) != 0) {
                                                i2++;
                                                mutableVector = mutableVector;
                                                if (i2 == 1) {
                                                    nodePop = node5;
                                                } else {
                                                    if (mutableVector == null) {
                                                        mutableVector = new MutableVector(new Modifier.Node[16]);
                                                    }
                                                    if (nodePop != null) {
                                                        mutableVector.add(nodePop);
                                                        nodePop = null;
                                                    }
                                                    mutableVector.add(node5);
                                                }
                                            }
                                            node5 = node5.child;
                                            nodePop = nodePop;
                                            mutableVector = mutableVector;
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    nodePop = HitTestResultKt.pop(mutableVector);
                                }
                            }
                            node4 = node4.parent;
                        }
                    }
                    layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui();
                    node4 = (layoutNodeRequireLayoutNode == null || (nodeChain = layoutNodeRequireLayoutNode.nodes) == null) ? null : (TailModifierNode) nodeChain.tail;
                }
                Object obj3 = (KeyInputModifierNode) obj;
                node = obj3 != null ? ((Modifier.Node) obj3).node : null;
            } else {
                if (!focusTargetNodeFindActiveFocusNode.node.isAttached) {
                    InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
                }
                Modifier.Node node6 = focusTargetNodeFindActiveFocusNode.node;
                LayoutNode layoutNodeRequireLayoutNode2 = HitTestResultKt.requireLayoutNode(focusTargetNodeFindActiveFocusNode);
                loop11: while (true) {
                    if (layoutNodeRequireLayoutNode2 == null) {
                        obj2 = null;
                        break;
                    }
                    if ((((Modifier.Node) layoutNodeRequireLayoutNode2.nodes.head).aggregateChildKindSet & 8192) != 0) {
                        while (node6 != null) {
                            if ((node6.kindSet & 8192) != 0) {
                                MutableVector mutableVector2 = null;
                                Modifier.Node nodePop2 = node6;
                                while (nodePop2 != null) {
                                    if (nodePop2 instanceof KeyInputModifierNode) {
                                        obj2 = nodePop2;
                                        break loop11;
                                    }
                                    if ((nodePop2.kindSet & 8192) != 0 && (nodePop2 instanceof DelegatingNode)) {
                                        Modifier.Node node7 = ((DelegatingNode) nodePop2).delegate;
                                        int i3 = 0;
                                        nodePop2 = nodePop2;
                                        mutableVector2 = mutableVector2;
                                        while (node7 != null) {
                                            if ((node7.kindSet & 8192) != 0) {
                                                i3++;
                                                mutableVector2 = mutableVector2;
                                                if (i3 == 1) {
                                                    nodePop2 = node7;
                                                } else {
                                                    if (mutableVector2 == null) {
                                                        mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                                    }
                                                    if (nodePop2 != null) {
                                                        mutableVector2.add(nodePop2);
                                                        nodePop2 = null;
                                                    }
                                                    mutableVector2.add(node7);
                                                }
                                            }
                                            node7 = node7.child;
                                            nodePop2 = nodePop2;
                                            mutableVector2 = mutableVector2;
                                        }
                                        if (i3 == 1) {
                                        }
                                    }
                                    nodePop2 = HitTestResultKt.pop(mutableVector2);
                                }
                            }
                            node6 = node6.parent;
                        }
                    }
                    layoutNodeRequireLayoutNode2 = layoutNodeRequireLayoutNode2.getParent$ui();
                    node6 = (layoutNodeRequireLayoutNode2 == null || (nodeChain2 = layoutNodeRequireLayoutNode2.nodes) == null) ? null : (TailModifierNode) nodeChain2.tail;
                }
                Object obj4 = (KeyInputModifierNode) obj2;
                if (obj4 != null) {
                    node = ((Modifier.Node) obj4).node;
                }
            }
            if (node != null) {
                if (!node.node.isAttached) {
                    InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
                }
                Modifier.Node node8 = node.node.parent;
                LayoutNode layoutNodeRequireLayoutNode3 = HitTestResultKt.requireLayoutNode(node);
                ArrayList arrayList = null;
                while (layoutNodeRequireLayoutNode3 != null) {
                    if ((((Modifier.Node) layoutNodeRequireLayoutNode3.nodes.head).aggregateChildKindSet & 8192) != 0) {
                        while (node8 != null) {
                            if ((node8.kindSet & 8192) != 0) {
                                Modifier.Node nodePop3 = node8;
                                MutableVector mutableVector3 = null;
                                while (nodePop3 != null) {
                                    if (nodePop3 instanceof KeyInputModifierNode) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(nodePop3);
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z && (nodePop3.kindSet & 8192) != 0 && (nodePop3 instanceof DelegatingNode)) {
                                        int i4 = 0;
                                        for (Modifier.Node node9 = ((DelegatingNode) nodePop3).delegate; node9 != null; node9 = node9.child) {
                                            if ((node9.kindSet & 8192) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    nodePop3 = node9;
                                                } else {
                                                    if (mutableVector3 == null) {
                                                        mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                                    }
                                                    if (nodePop3 != null) {
                                                        mutableVector3.add(nodePop3);
                                                        nodePop3 = null;
                                                    }
                                                    mutableVector3.add(node9);
                                                }
                                            }
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    nodePop3 = HitTestResultKt.pop(mutableVector3);
                                }
                            }
                            node8 = node8.parent;
                        }
                    }
                    layoutNodeRequireLayoutNode3 = layoutNodeRequireLayoutNode3.getParent$ui();
                    node8 = (layoutNodeRequireLayoutNode3 == null || (nodeChain3 = layoutNodeRequireLayoutNode3.nodes) == null) ? null : (TailModifierNode) nodeChain3.tail;
                }
                if (arrayList != null && arrayList.size() - 1 >= 0) {
                    while (true) {
                        int i5 = size - 1;
                        if (((KeyInputModifierNode) arrayList.get(size)).mo28onPreKeyEventZmokQxo(keyEvent)) {
                            return true;
                        }
                        if (i5 < 0) {
                            break;
                        }
                        size = i5;
                    }
                }
                DelegatingNode delegatingNodePop = node.node;
                ?? mutableVector4 = 0;
                while (delegatingNodePop != 0) {
                    if (delegatingNodePop instanceof KeyInputModifierNode) {
                        if (((KeyInputModifierNode) delegatingNodePop).mo28onPreKeyEventZmokQxo(keyEvent)) {
                            return true;
                        }
                    } else if ((delegatingNodePop.kindSet & 8192) != 0 && (delegatingNodePop instanceof DelegatingNode)) {
                        Modifier.Node node10 = delegatingNodePop.delegate;
                        int i6 = 0;
                        mutableVector4 = mutableVector4;
                        delegatingNodePop = delegatingNodePop;
                        while (node10 != null) {
                            if ((node10.kindSet & 8192) != 0) {
                                i6++;
                                mutableVector4 = mutableVector4;
                                if (i6 == 1) {
                                    delegatingNodePop = node10;
                                } else {
                                    if (mutableVector4 == 0) {
                                        mutableVector4 = new MutableVector(new Modifier.Node[16]);
                                    }
                                    if (delegatingNodePop != 0) {
                                        mutableVector4.add(delegatingNodePop);
                                        delegatingNodePop = 0;
                                    }
                                    mutableVector4.add(node10);
                                }
                            }
                            node10 = node10.child;
                            mutableVector4 = mutableVector4;
                            delegatingNodePop = delegatingNodePop;
                        }
                        if (i6 == 1) {
                        }
                    }
                    delegatingNodePop = HitTestResultKt.pop(mutableVector4);
                }
                if (((Boolean) function0.invoke()).booleanValue()) {
                    return true;
                }
                DelegatingNode delegatingNodePop2 = node.node;
                ?? mutableVector5 = 0;
                while (delegatingNodePop2 != 0) {
                    if (delegatingNodePop2 instanceof KeyInputModifierNode) {
                        if (((KeyInputModifierNode) delegatingNodePop2).mo26onKeyEventZmokQxo(keyEvent)) {
                            return true;
                        }
                    } else if ((delegatingNodePop2.kindSet & 8192) != 0 && (delegatingNodePop2 instanceof DelegatingNode)) {
                        Modifier.Node node11 = delegatingNodePop2.delegate;
                        int i7 = 0;
                        delegatingNodePop2 = delegatingNodePop2;
                        mutableVector5 = mutableVector5;
                        while (node11 != null) {
                            if ((node11.kindSet & 8192) != 0) {
                                i7++;
                                mutableVector5 = mutableVector5;
                                if (i7 == 1) {
                                    delegatingNodePop2 = node11;
                                } else {
                                    if (mutableVector5 == 0) {
                                        mutableVector5 = new MutableVector(new Modifier.Node[16]);
                                    }
                                    if (delegatingNodePop2 != 0) {
                                        mutableVector5.add(delegatingNodePop2);
                                        delegatingNodePop2 = 0;
                                    }
                                    mutableVector5.add(node11);
                                }
                            }
                            node11 = node11.child;
                            delegatingNodePop2 = delegatingNodePop2;
                            mutableVector5 = mutableVector5;
                        }
                        if (i7 == 1) {
                        }
                    }
                    delegatingNodePop2 = HitTestResultKt.pop(mutableVector5);
                }
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        if (((KeyInputModifierNode) arrayList.get(i8)).mo26onKeyEventZmokQxo(keyEvent)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:231:0x0120, code lost:
    
        continue;
     */
    /* renamed from: focusSearch-ULY8qGw, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean m411focusSearchULY8qGw(int i, Rect rect, Function1 function1) {
        boolean zBackwardFocusSearch;
        FocusTargetNode focusTargetNode;
        NodeChain nodeChain;
        FocusTargetNode focusTargetNode2 = this.rootFocusNode;
        FocusTargetNode focusTargetNodeFindActiveFocusNode = FocusTraversalKt.findActiveFocusNode(focusTargetNode2);
        int i2 = 4;
        AndroidComposeView androidComposeView = this.owner;
        boolean zBooleanValue = false;
        if (focusTargetNodeFindActiveFocusNode != null) {
            LayoutDirection layoutDirection = androidComposeView.getLayoutDirection();
            FocusPropertiesImpl focusPropertiesImplFetchFocusProperties$ui = focusTargetNodeFindActiveFocusNode.fetchFocusProperties$ui();
            FocusRequester focusRequester = focusPropertiesImplFetchFocusProperties$ui.start;
            FocusRequester focusRequester2 = focusPropertiesImplFetchFocusProperties$ui.end;
            if (i == 1) {
                focusRequester = focusPropertiesImplFetchFocusProperties$ui.next;
            } else if (i == 2) {
                focusRequester = focusPropertiesImplFetchFocusProperties$ui.previous;
            } else if (i == 5) {
                focusRequester = focusPropertiesImplFetchFocusProperties$ui.up;
            } else if (i == 6) {
                focusRequester = focusPropertiesImplFetchFocusProperties$ui.down;
            } else if (i == 3) {
                int iOrdinal = layoutDirection.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        PathKt$$ExternalSyntheticBUOutline0.m$1();
                        return null;
                    }
                    focusRequester = focusRequester2;
                }
                if (focusRequester == FocusRequester.Default) {
                    focusRequester = null;
                }
                if (focusRequester == null) {
                    focusRequester = focusPropertiesImplFetchFocusProperties$ui.left;
                }
            } else if (i == 4) {
                int iOrdinal2 = layoutDirection.ordinal();
                if (iOrdinal2 == 0) {
                    focusRequester = focusRequester2;
                } else if (iOrdinal2 != 1) {
                    PathKt$$ExternalSyntheticBUOutline0.m$1();
                    return null;
                }
                if (focusRequester == FocusRequester.Default) {
                    focusRequester = null;
                }
                if (focusRequester == null) {
                    focusRequester = focusPropertiesImplFetchFocusProperties$ui.right;
                }
            } else {
                if (i != 7 && i != 8) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("invalid FocusDirection");
                    return null;
                }
                CancelIndicatingFocusBoundaryScope cancelIndicatingFocusBoundaryScope = new CancelIndicatingFocusBoundaryScope(i);
                FocusOwnerImpl focusOwnerImpl = (FocusOwnerImpl) ((AndroidComposeView) HitTestResultKt.requireOwner(focusTargetNodeFindActiveFocusNode)).getFocusOwner();
                FocusTargetNode activeFocusTargetNode = focusOwnerImpl.getActiveFocusTargetNode();
                if (i == 7) {
                    focusPropertiesImplFetchFocusProperties$ui.onEnter.invoke(cancelIndicatingFocusBoundaryScope);
                } else {
                    focusPropertiesImplFetchFocusProperties$ui.onExit.invoke(cancelIndicatingFocusBoundaryScope);
                }
                focusRequester = cancelIndicatingFocusBoundaryScope.isCanceled ? FocusRequester.Cancel : activeFocusTargetNode != focusOwnerImpl.getActiveFocusTargetNode() ? FocusRequester.Redirect : FocusRequester.Default;
            }
            FocusRequester focusRequester3 = FocusRequester.Cancel;
            if (!Intrinsics.areEqual(focusRequester, focusRequester3)) {
                if (Intrinsics.areEqual(focusRequester, FocusRequester.Redirect)) {
                    FocusTargetNode focusTargetNodeFindActiveFocusNode2 = FocusTraversalKt.findActiveFocusNode(focusTargetNode2);
                    if (focusTargetNodeFindActiveFocusNode2 != null) {
                        return (Boolean) function1.invoke(focusTargetNodeFindActiveFocusNode2);
                    }
                } else {
                    FocusRequester focusRequester4 = FocusRequester.Default;
                    if (!Intrinsics.areEqual(focusRequester, focusRequester4)) {
                        if (focusRequester == focusRequester4) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                            return null;
                        }
                        if (focusRequester == focusRequester3) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                            return null;
                        }
                        MutableVector mutableVector = focusRequester.focusRequesterNodes;
                        int i3 = mutableVector.size;
                        if (i3 == 0) {
                            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
                        } else {
                            Object[] objArr = mutableVector.content;
                            boolean z = false;
                            for (int i4 = 0; i4 < i3; i4++) {
                                Object obj = (FocusRequesterModifierNode) objArr[i4];
                                if (!((Modifier.Node) obj).node.isAttached) {
                                    InlineClassHelperKt.throwIllegalStateException("visitChildren called on an unattached node");
                                }
                                MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                Modifier.Node node = ((Modifier.Node) obj).node;
                                Modifier.Node node2 = node.child;
                                if (node2 == null) {
                                    HitTestResultKt.addLayoutNodeChildren(mutableVector2, node);
                                } else {
                                    mutableVector2.add(node2);
                                }
                                while (true) {
                                    int i5 = mutableVector2.size;
                                    if (i5 != 0) {
                                        Modifier.Node nodePop = (Modifier.Node) mutableVector2.removeAt(i5 - 1);
                                        if ((nodePop.aggregateChildKindSet & 1024) == 0) {
                                            HitTestResultKt.addLayoutNodeChildren(mutableVector2, nodePop);
                                        } else {
                                            while (true) {
                                                if (nodePop == null) {
                                                    break;
                                                }
                                                if ((nodePop.kindSet & 1024) != 0) {
                                                    MutableVector mutableVector3 = null;
                                                    while (nodePop != null) {
                                                        if (nodePop instanceof FocusTargetNode) {
                                                            if (((Boolean) function1.invoke((FocusTargetNode) nodePop)).booleanValue()) {
                                                                z = true;
                                                                break;
                                                            }
                                                        } else if ((nodePop.kindSet & 1024) != 0 && (nodePop instanceof DelegatingNode)) {
                                                            int i6 = 0;
                                                            for (Modifier.Node node3 = ((DelegatingNode) nodePop).delegate; node3 != null; node3 = node3.child) {
                                                                if ((node3.kindSet & 1024) != 0) {
                                                                    i6++;
                                                                    if (i6 == 1) {
                                                                        nodePop = node3;
                                                                    } else {
                                                                        if (mutableVector3 == null) {
                                                                            mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                                                        }
                                                                        if (nodePop != null) {
                                                                            mutableVector3.add(nodePop);
                                                                            nodePop = null;
                                                                        }
                                                                        mutableVector3.add(node3);
                                                                    }
                                                                }
                                                            }
                                                            if (i6 == 1) {
                                                            }
                                                        }
                                                        nodePop = HitTestResultKt.pop(mutableVector3);
                                                    }
                                                } else {
                                                    nodePop = nodePop.child;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            zBooleanValue = z;
                        }
                        return Boolean.valueOf(zBooleanValue);
                    }
                }
            }
            return null;
        }
        focusTargetNodeFindActiveFocusNode = null;
        LayoutDirection layoutDirection2 = androidComposeView.getLayoutDirection();
        UtilsKt$$ExternalSyntheticLambda0 utilsKt$$ExternalSyntheticLambda0 = new UtilsKt$$ExternalSyntheticLambda0((Object) focusTargetNodeFindActiveFocusNode, (Object) this, (Object) function1, (byte) 22);
        if (i == 1 || i == 2) {
            if (i == 1) {
                zBackwardFocusSearch = FocusTraversalKt.forwardFocusSearch(focusTargetNode2, utilsKt$$ExternalSyntheticLambda0);
            } else {
                if (i != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("This function should only be used for 1-D focus search");
                    return null;
                }
                zBackwardFocusSearch = FocusTraversalKt.backwardFocusSearch(focusTargetNode2, utilsKt$$ExternalSyntheticLambda0);
            }
            return Boolean.valueOf(zBackwardFocusSearch);
        }
        if (i == 3 || i == 4 || i == 5 || i == 6) {
            return FocusTraversalKt.m431twoDimensionalFocusSearchsMXa3k8(i, focusTargetNode2, rect, utilsKt$$ExternalSyntheticLambda0);
        }
        if (i == 7) {
            int iOrdinal3 = layoutDirection2.ordinal();
            if (iOrdinal3 != 0) {
                if (iOrdinal3 != 1) {
                    PathKt$$ExternalSyntheticBUOutline0.m$1();
                    return null;
                }
                i2 = 3;
            }
            FocusTargetNode focusTargetNodeFindActiveFocusNode3 = FocusTraversalKt.findActiveFocusNode(focusTargetNode2);
            if (focusTargetNodeFindActiveFocusNode3 != null) {
                return FocusTraversalKt.m431twoDimensionalFocusSearchsMXa3k8(i2, focusTargetNodeFindActiveFocusNode3, rect, utilsKt$$ExternalSyntheticLambda0);
            }
            return null;
        }
        if (i != 8) {
            throw new IllegalStateException("Focus search invoked with invalid FocusDirection ".concat(FocusDirection.m407toStringimpl(i)).toString());
        }
        FocusTargetNode focusTargetNodeFindActiveFocusNode4 = FocusTraversalKt.findActiveFocusNode(focusTargetNode2);
        if (focusTargetNodeFindActiveFocusNode4 == null) {
            focusTargetNode = null;
        } else {
            if (!focusTargetNodeFindActiveFocusNode4.node.isAttached) {
                InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node node4 = focusTargetNodeFindActiveFocusNode4.node.parent;
            LayoutNode layoutNodeRequireLayoutNode = HitTestResultKt.requireLayoutNode(focusTargetNodeFindActiveFocusNode4);
            loop5: while (layoutNodeRequireLayoutNode != null) {
                if ((((Modifier.Node) layoutNodeRequireLayoutNode.nodes.head).aggregateChildKindSet & 1024) != 0) {
                    while (node4 != null) {
                        if ((node4.kindSet & 1024) != 0) {
                            Modifier.Node nodePop2 = node4;
                            MutableVector mutableVector4 = null;
                            while (nodePop2 != null) {
                                if (nodePop2 instanceof FocusTargetNode) {
                                    FocusTargetNode focusTargetNode3 = (FocusTargetNode) nodePop2;
                                    if (focusTargetNode3.fetchFocusProperties$ui().canFocus) {
                                        focusTargetNode = focusTargetNode3;
                                        break loop5;
                                    }
                                } else if ((nodePop2.kindSet & 1024) != 0 && (nodePop2 instanceof DelegatingNode)) {
                                    int i7 = 0;
                                    for (Modifier.Node node5 = ((DelegatingNode) nodePop2).delegate; node5 != null; node5 = node5.child) {
                                        if ((node5.kindSet & 1024) != 0) {
                                            i7++;
                                            if (i7 == 1) {
                                                nodePop2 = node5;
                                            } else {
                                                if (mutableVector4 == null) {
                                                    mutableVector4 = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (nodePop2 != null) {
                                                    mutableVector4.add(nodePop2);
                                                    nodePop2 = null;
                                                }
                                                mutableVector4.add(node5);
                                            }
                                        }
                                    }
                                    if (i7 != 1) {
                                        nodePop2 = HitTestResultKt.pop(mutableVector4);
                                    }
                                }
                                nodePop2 = HitTestResultKt.pop(mutableVector4);
                            }
                        }
                        node4 = node4.parent;
                    }
                }
                layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui();
                node4 = (layoutNodeRequireLayoutNode == null || (nodeChain = layoutNodeRequireLayoutNode.nodes) == null) ? null : (TailModifierNode) nodeChain.tail;
            }
            focusTargetNode = null;
        }
        if (focusTargetNode != null && focusTargetNode != focusTargetNode2) {
            zBooleanValue = ((Boolean) utilsKt$$ExternalSyntheticLambda0.invoke(focusTargetNode)).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public final FocusTargetNode getActiveFocusTargetNode() {
        FocusTargetNode focusTargetNode = this.activeFocusTargetNode;
        if (focusTargetNode == null || !focusTargetNode.isAttached) {
            return null;
        }
        return focusTargetNode;
    }

    /* renamed from: moveFocus-aToIllA, reason: not valid java name */
    public final boolean m412moveFocusaToIllA(int i, boolean z) {
        FocusTargetNode activeFocusTargetNode = getActiveFocusTargetNode();
        AndroidComposeView androidComposeView = this.platformFocusOwner;
        if (activeFocusTargetNode == null || !activeFocusTargetNode.isInteropViewHost || !androidComposeView.m688moveFocusInChildren3ESFkO8(i)) {
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = Boolean.FALSE;
            FocusTargetNode activeFocusTargetNode2 = getActiveFocusTargetNode();
            Boolean boolM411focusSearchULY8qGw = m411focusSearchULY8qGw(i, androidComposeView.getEmbeddedViewFocusRect(), new RawWebSocketCommonKt$$ExternalSyntheticLambda0((Object) ref$ObjectRef, i, (byte) 2));
            if (!Intrinsics.areEqual(boolM411focusSearchULY8qGw, Boolean.TRUE) || activeFocusTargetNode2 == getActiveFocusTargetNode()) {
                if (boolM411focusSearchULY8qGw != null && ref$ObjectRef.element != null) {
                    if (!boolM411focusSearchULY8qGw.booleanValue() || !((Boolean) ref$ObjectRef.element).booleanValue()) {
                        if ((i == 1 || i == 2) && z && m409clearFocusI7lrPNg(i, false, false)) {
                            Boolean boolM411focusSearchULY8qGw2 = m411focusSearchULY8qGw(i, null, new TimePickerKt$$ExternalSyntheticLambda36((byte) 4, i));
                            if (boolM411focusSearchULY8qGw2 != null ? boolM411focusSearchULY8qGw2.booleanValue() : false) {
                            }
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    /* renamed from: resetFocus-3ESFkO8, reason: not valid java name */
    public final boolean m413resetFocus3ESFkO8(int i) {
        if (!m409clearFocusI7lrPNg(i, false, false)) {
            return false;
        }
        Boolean boolM411focusSearchULY8qGw = m411focusSearchULY8qGw(i, null, new TimePickerKt$$ExternalSyntheticLambda36((byte) 3, i));
        boolean zBooleanValue = boolM411focusSearchULY8qGw != null ? boolM411focusSearchULY8qGw.booleanValue() : false;
        if (!zBooleanValue) {
            clearOwnerFocus();
        }
        return zBooleanValue;
    }

    public final void setActiveFocusTargetNode(FocusTargetNode focusTargetNode) {
        FocusTargetNode focusTargetNode2 = this.activeFocusTargetNode;
        this.activeFocusTargetNode = focusTargetNode;
        MutableObjectList mutableObjectList = this.listeners;
        Object[] objArr = mutableObjectList.content;
        int i = mutableObjectList._size;
        for (int i2 = 0; i2 < i; i2++) {
            ((FocusListener) objArr[i2]).onFocusChanged(focusTargetNode2, focusTargetNode);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0099, code lost:
    
        r33 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00a3, code lost:
    
        if (((r8 & ((~r8) << 6)) & (-9187201950435737472L)) == r33) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a5, code lost:
    
        r0 = r4.findFirstAvailableSlot(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00ab, code lost:
    
        if (r4.growthLimit != 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00bc, code lost:
    
        if (((r4.metadata[r0 >> 3] >> ((r0 & 7) << 3)) & 255) != 254) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00be, code lost:
    
        r37 = true;
        r40 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00c4, code lost:
    
        r0 = r4._capacity;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00c6, code lost:
    
        if (r0 <= 8) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00d7, code lost:
    
        if (java.lang.Long.compareUnsigned(r4._size * 32, r0 * 25) > 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d9, code lost:
    
        r0 = r4.metadata;
        r6 = r4._capacity;
        r12 = r4.elements;
        r13 = (r6 + 7) >> 3;
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e5, code lost:
    
        if (r14 >= r13) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00e7, code lost:
    
        r8 = r0[r14] & (-9187201950435737472L);
        r0[r14] = ((~r8) + (r8 >>> 7)) & (-72340172838076674L);
        r14 = r14 + 1;
        r5 = r5;
        r6 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0102, code lost:
    
        r15 = r5;
        r16 = r6;
        r40 = 128;
        r5 = kotlin.collections.ArraysKt.getLastIndex(r0);
        r6 = r5 - 1;
        r13 = 72057594037927935L;
        r0[r6] = (r0[r6] & 72057594037927935L) | (-72057594037927936L);
        r0[r5] = r0[0];
        r5 = r16;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0123, code lost:
    
        if (r6 == r5) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0125, code lost:
    
        r8 = r6 >> 3;
        r9 = (r6 & 7) << 3;
        r16 = (r0[r8] >> r9) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0133, code lost:
    
        if (r16 != 128) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0135, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x013a, code lost:
    
        if (r16 == 254) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x013d, code lost:
    
        r16 = java.lang.Long.hashCode(r12[r6]) * r28;
        r17 = r13;
        r13 = (r16 ^ (r16 << 16)) >>> 7;
        r14 = r4.findFirstAvailableSlot(r13);
        r13 = r13 & r5;
        r29 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0161, code lost:
    
        if ((((r14 - r13) & r5) / 8) != (((r6 - r13) & r5) / 8)) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0163, code lost:
    
        r37 = r7;
        r0[r8] = ((~(255 << r9)) & r0[r8]) | ((r16 & 127) << r9);
        r0[r0.length - 1] = (r0[0] & r17) | Long.MIN_VALUE;
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0181, code lost:
    
        r13 = r17;
        r15 = r29;
        r7 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0188, code lost:
    
        r37 = r7;
        r7 = r14 >> 3;
        r26 = r0[r7];
        r8 = (r14 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x019a, code lost:
    
        if (((r26 >> r8) & 255) != 128) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x019c, code lost:
    
        r15 = r5;
        r35 = r6;
        r0[r7] = (r26 & (~(255 << r8))) | ((r16 & 127) << r8);
        r0[r8] = (r0[r8] & (~(255 << r9))) | (128 << r9);
        r12[r14] = r12[r35];
        r12[r35] = r33;
        r6 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x01c3, code lost:
    
        r15 = r5;
        r35 = r6;
        r0[r7] = (r26 & (~(255 << r8))) | ((r16 & 127) << r8);
        r5 = r12[r14];
        r12[r14] = r12[r35];
        r12[r35] = r5;
        r6 = r35 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01df, code lost:
    
        r0[r0.length - 1] = (r0[0] & r17) | Long.MIN_VALUE;
        r6 = r6 + 1;
        r5 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01ee, code lost:
    
        r37 = r7;
        r4.growthLimit = androidx.collection.ScatterMapKt.loadedCapacity(r4._capacity) - r4._size;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01fd, code lost:
    
        r37 = true;
        r40 = 128;
        r0 = androidx.collection.ScatterMapKt.nextCapacity(r4._capacity);
        r5 = r4.metadata;
        r6 = r4.elements;
        r7 = r4._capacity;
        r4.initializeStorage(r0);
        r0 = r4.metadata;
        r8 = r4.elements;
        r9 = r4._capacity;
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0218, code lost:
    
        if (r12 >= r7) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0227, code lost:
    
        if (((r5[r12 >> 3] >> ((r12 & 7) << 3)) & 255) >= 128) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0229, code lost:
    
        r13 = r6[r12];
        r15 = java.lang.Long.hashCode(r13) * r28;
        r15 = r15 ^ (r15 << 16);
        r16 = r0;
        r0 = r4.findFirstAvailableSlot(r15 >>> 7);
        r17 = r5;
        r18 = r6;
        r5 = r15 & 127;
        r15 = r0 >> 3;
        r19 = (r0 & 7) << 3;
        r5 = (r16[r15] & (~(255 << r19))) | (r5 << r19);
        r16[r15] = r5;
        r16[(((r0 - 7) & r9) + (r9 & 7)) >> 3] = r5;
        r8[r0] = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0267, code lost:
    
        r16 = r0;
        r17 = r5;
        r18 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x026d, code lost:
    
        r12 = r12 + 1;
        r0 = r16;
        r5 = r17;
        r6 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0276, code lost:
    
        r0 = r4.findFirstAvailableSlot(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x027a, code lost:
    
        r14 = r0;
        r4._size++;
        r0 = r4.growthLimit;
        r3 = r4.metadata;
        r5 = r14 >> 3;
        r6 = r3[r5];
        r8 = (r14 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0293, code lost:
    
        if (((r6 >> r8) & 255) != r40) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0295, code lost:
    
        r21 = r37 ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0297, code lost:
    
        r4.growthLimit = r0 - r21;
        r0 = r4._capacity;
        r6 = (r6 & (~(255 << r8))) | (r10 << r8);
        r3[r5] = r6;
        r3[(((r14 - 7) & r0) + (r0 & 7)) >> 3] = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x033f, code lost:
    
        if (((r6 & ((~r6) << 6)) & (-9187201950435737472L)) == 0) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0341, code lost:
    
        r10 = -1;
     */
    /* renamed from: validateKeyEvent-ZmokQxo, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m414validateKeyEventZmokQxo(KeyEvent keyEvent) {
        int iNumberOfTrailingZeros;
        long j;
        boolean z;
        int iNumberOfTrailingZeros2;
        long jM580getKeyZmokQxo = Key.m580getKeyZmokQxo(keyEvent);
        int iM581getTypeZmokQxo = Key.m581getTypeZmokQxo(keyEvent);
        int i = -862048943;
        long j2 = 0;
        char c = '\b';
        int i2 = 0;
        boolean z2 = true;
        if (iM581getTypeZmokQxo == 2) {
            MutableLongSet mutableLongSet = this.keysCurrentlyDown;
            if (mutableLongSet == null) {
                mutableLongSet = new MutableLongSet(3);
                this.keysCurrentlyDown = mutableLongSet;
            }
            MutableLongSet mutableLongSet2 = mutableLongSet;
            int iHashCode = Long.hashCode(jM580getKeyZmokQxo) * (-862048943);
            int i3 = iHashCode ^ (iHashCode << 16);
            int i4 = i3 >>> 7;
            int i5 = i3 & 127;
            int i6 = mutableLongSet2._capacity;
            int i7 = i4 & i6;
            int i8 = 0;
            loop0: while (true) {
                long[] jArr = mutableLongSet2.metadata;
                int i9 = i7 >> 3;
                int i10 = (i7 & 7) << 3;
                long j3 = (jArr[i9] >>> i10) | ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63));
                int i11 = i;
                long j4 = i5;
                long j5 = j3 ^ (j4 * 72340172838076673L);
                long j6 = (j5 - 72340172838076673L) & (~j5) & (-9187201950435737472L);
                while (true) {
                    if (j6 == j2) {
                        break;
                    }
                    iNumberOfTrailingZeros2 = (i7 + (Long.numberOfTrailingZeros(j6) >> 3)) & i6;
                    long j7 = j2;
                    if (mutableLongSet2.elements[iNumberOfTrailingZeros2] == jM580getKeyZmokQxo) {
                        z = true;
                        break loop0;
                    }
                    j6 &= j6 - 1;
                    j2 = j7;
                }
                i8 += 8;
                i7 = (i7 + i8) & i6;
                i = i11;
                j2 = j;
            }
            mutableLongSet2.elements[iNumberOfTrailingZeros2] = jM580getKeyZmokQxo;
            return z;
        }
        if (iM581getTypeZmokQxo != 1) {
            return true;
        }
        MutableLongSet mutableLongSet3 = this.keysCurrentlyDown;
        if (mutableLongSet3 == null || !mutableLongSet3.contains(jM580getKeyZmokQxo)) {
            return false;
        }
        MutableLongSet mutableLongSet4 = this.keysCurrentlyDown;
        if (mutableLongSet4 != null) {
            int iHashCode2 = Long.hashCode(jM580getKeyZmokQxo) * (-862048943);
            int i12 = iHashCode2 ^ (iHashCode2 << 16);
            int i13 = i12 & 127;
            int i14 = mutableLongSet4._capacity;
            int i15 = i12 >>> 7;
            loop5: while (true) {
                int i16 = i15 & i14;
                long[] jArr2 = mutableLongSet4.metadata;
                int i17 = i16 >> 3;
                int i18 = (i16 & 7) << 3;
                long j8 = ((jArr2[i17 + 1] << (64 - i18)) & ((-i18) >> 63)) | (jArr2[i17] >>> i18);
                long j9 = (i13 * 72340172838076673L) ^ j8;
                long j10 = (~j9) & (j9 - 72340172838076673L) & (-9187201950435737472L);
                while (true) {
                    if (j10 == 0) {
                        break;
                    }
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j10) >> 3) + i16) & i14;
                    if (mutableLongSet4.elements[iNumberOfTrailingZeros] == jM580getKeyZmokQxo) {
                        break loop5;
                    }
                    j10 &= j10 - 1;
                }
                i2 += 8;
                i15 = i16 + i2;
            }
            if (iNumberOfTrailingZeros >= 0) {
                mutableLongSet4._size--;
                long[] jArr3 = mutableLongSet4.metadata;
                int i19 = mutableLongSet4._capacity;
                int i20 = iNumberOfTrailingZeros >> 3;
                int i21 = (iNumberOfTrailingZeros & 7) << 3;
                long j11 = (jArr3[i20] & (~(255 << i21))) | (254 << i21);
                jArr3[i20] = j11;
                jArr3[(((iNumberOfTrailingZeros - 7) & i19) + (i19 & 7)) >> 3] = j11;
                return true;
            }
        }
        return true;
    }
}
