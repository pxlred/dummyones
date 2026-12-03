package kotlinx.coroutines.internal;

import _COROUTINE.ArtificialStackFramesUnsafe;
import com.metrolist.music.utils.DataStoreKt$dataStore$2$2;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.AwaitKt;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes2.dex */
public abstract class LockFreeLinkedListNode {
    public static final /* synthetic */ long _next$volatile$FU$offset;
    public static final /* synthetic */ long _prev$volatile$FU$offset;
    public static final /* synthetic */ long _removedRef$volatile$FU$offset;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = ArtificialStackFramesUnsafe.unsafe;
        _next$volatile$FU$offset = unsafe.objectFieldOffset(LockFreeLinkedListNode.class.getDeclaredField("_next$volatile"));
        _prev$volatile$FU$offset = unsafe.objectFieldOffset(LockFreeLinkedListNode.class.getDeclaredField("_prev$volatile"));
        _removedRef$volatile$FU$offset = unsafe.objectFieldOffset(LockFreeLinkedListNode.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean addLast(LockFreeLinkedListNode lockFreeLinkedListNode, int i) {
        LockFreeLinkedListNode lockFreeLinkedListNode2;
        LockFreeLinkedListNode lockFreeLinkedListNode3;
        while (true) {
            LockFreeLinkedListNode prevNode = this.getPrevNode();
            if (prevNode instanceof ListClosed) {
                return (((ListClosed) prevNode).forbiddenElementsBitmask & i) == 0 && prevNode.addLast(lockFreeLinkedListNode, i);
            }
            Unsafe unsafe = ArtificialStackFramesUnsafe.unsafe;
            unsafe.putObjectVolatile(lockFreeLinkedListNode, _prev$volatile$FU$offset, prevNode);
            long j = _next$volatile$FU$offset;
            unsafe.putObjectVolatile(lockFreeLinkedListNode, j, this);
            while (true) {
                Unsafe unsafe2 = ArtificialStackFramesUnsafe.unsafe;
                lockFreeLinkedListNode2 = this;
                lockFreeLinkedListNode3 = lockFreeLinkedListNode;
                if (unsafe2.compareAndSwapObject(prevNode, _next$volatile$FU$offset, lockFreeLinkedListNode2, lockFreeLinkedListNode3)) {
                    lockFreeLinkedListNode3.finishAdd(lockFreeLinkedListNode2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(prevNode, j) != lockFreeLinkedListNode2) {
                    break;
                }
                this = lockFreeLinkedListNode2;
                lockFreeLinkedListNode = lockFreeLinkedListNode3;
            }
            this = lockFreeLinkedListNode2;
            lockFreeLinkedListNode = lockFreeLinkedListNode3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LockFreeLinkedListNode correctPrev() {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = ArtificialStackFramesUnsafe.unsafe;
            long j = _prev$volatile$FU$offset;
            LockFreeLinkedListNode lockFreeLinkedListNode2 = (LockFreeLinkedListNode) unsafe2.getObjectVolatile(this, j);
            LockFreeLinkedListNode lockFreeLinkedListNode3 = null;
            LockFreeLinkedListNode lockFreeLinkedListNode4 = lockFreeLinkedListNode2;
            while (lockFreeLinkedListNode4 != null) {
                Unsafe unsafe3 = ArtificialStackFramesUnsafe.unsafe;
                long j2 = _next$volatile$FU$offset;
                Object objectVolatile = unsafe3.getObjectVolatile(lockFreeLinkedListNode4, j2);
                if (objectVolatile != this) {
                    LockFreeLinkedListNode lockFreeLinkedListNode5 = lockFreeLinkedListNode2;
                    lockFreeLinkedListNode = this;
                    if (lockFreeLinkedListNode.isRemoved()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof Removed)) {
                        objectVolatile.getClass();
                        lockFreeLinkedListNode3 = lockFreeLinkedListNode4;
                        lockFreeLinkedListNode4 = (LockFreeLinkedListNode) objectVolatile;
                    } else if (lockFreeLinkedListNode3 != null) {
                        LockFreeLinkedListNode lockFreeLinkedListNode6 = ((Removed) objectVolatile).ref;
                        do {
                            LockFreeLinkedListNode lockFreeLinkedListNode7 = lockFreeLinkedListNode4;
                            unsafe = ArtificialStackFramesUnsafe.unsafe;
                            boolean zCompareAndSwapObject = unsafe.compareAndSwapObject(lockFreeLinkedListNode3, _next$volatile$FU$offset, lockFreeLinkedListNode7, lockFreeLinkedListNode6);
                            lockFreeLinkedListNode4 = lockFreeLinkedListNode7;
                            if (zCompareAndSwapObject) {
                                this = lockFreeLinkedListNode;
                                lockFreeLinkedListNode4 = lockFreeLinkedListNode3;
                                lockFreeLinkedListNode2 = lockFreeLinkedListNode5;
                                lockFreeLinkedListNode3 = null;
                            }
                        } while (unsafe.getObjectVolatile(lockFreeLinkedListNode3, j2) == lockFreeLinkedListNode4);
                    } else {
                        if (lockFreeLinkedListNode4 == null) {
                            PathKt$$ExternalSyntheticBUOutline0.m();
                            return null;
                        }
                        lockFreeLinkedListNode4 = (LockFreeLinkedListNode) unsafe3.getObjectVolatile(lockFreeLinkedListNode4, j);
                    }
                    this = lockFreeLinkedListNode;
                    lockFreeLinkedListNode2 = lockFreeLinkedListNode5;
                } else {
                    if (lockFreeLinkedListNode2 == lockFreeLinkedListNode4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = ArtificialStackFramesUnsafe.unsafe;
                        LockFreeLinkedListNode lockFreeLinkedListNode8 = this;
                        boolean zCompareAndSwapObject2 = unsafe4.compareAndSwapObject(lockFreeLinkedListNode8, _prev$volatile$FU$offset, lockFreeLinkedListNode2, lockFreeLinkedListNode4);
                        LockFreeLinkedListNode lockFreeLinkedListNode9 = lockFreeLinkedListNode2;
                        lockFreeLinkedListNode = lockFreeLinkedListNode8;
                        if (zCompareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(lockFreeLinkedListNode, j) != lockFreeLinkedListNode9) {
                            break;
                        }
                        this = lockFreeLinkedListNode;
                        lockFreeLinkedListNode2 = lockFreeLinkedListNode9;
                    }
                }
                this = lockFreeLinkedListNode;
            }
            PathKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
    }

    public final void finishAdd(LockFreeLinkedListNode lockFreeLinkedListNode) {
        LockFreeLinkedListNode lockFreeLinkedListNode2;
        while (true) {
            Unsafe unsafe = ArtificialStackFramesUnsafe.unsafe;
            long j = _prev$volatile$FU$offset;
            LockFreeLinkedListNode lockFreeLinkedListNode3 = (LockFreeLinkedListNode) unsafe.getObjectVolatile(lockFreeLinkedListNode, j);
            if (this.getNext() != lockFreeLinkedListNode) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = ArtificialStackFramesUnsafe.unsafe;
                lockFreeLinkedListNode2 = this;
                LockFreeLinkedListNode lockFreeLinkedListNode4 = lockFreeLinkedListNode;
                if (unsafe2.compareAndSwapObject(lockFreeLinkedListNode4, _prev$volatile$FU$offset, lockFreeLinkedListNode3, lockFreeLinkedListNode2)) {
                    if (lockFreeLinkedListNode2.isRemoved()) {
                        lockFreeLinkedListNode4.correctPrev();
                        return;
                    }
                    return;
                } else {
                    lockFreeLinkedListNode = lockFreeLinkedListNode4;
                    if (unsafe2.getObjectVolatile(lockFreeLinkedListNode4, j) != lockFreeLinkedListNode3) {
                        break;
                    } else {
                        this = lockFreeLinkedListNode2;
                    }
                }
            }
            this = lockFreeLinkedListNode2;
        }
    }

    public final Object getNext() {
        return ArtificialStackFramesUnsafe.unsafe.getObjectVolatile(this, _next$volatile$FU$offset);
    }

    public final LockFreeLinkedListNode getNextNode() {
        Object next = getNext();
        Removed removed = next instanceof Removed ? (Removed) next : null;
        if (removed != null) {
            return removed.ref;
        }
        next.getClass();
        return (LockFreeLinkedListNode) next;
    }

    public final LockFreeLinkedListNode getPrevNode() {
        LockFreeLinkedListNode lockFreeLinkedListNodeCorrectPrev = correctPrev();
        if (lockFreeLinkedListNodeCorrectPrev != null) {
            return lockFreeLinkedListNodeCorrectPrev;
        }
        Unsafe unsafe = ArtificialStackFramesUnsafe.unsafe;
        long j = _prev$volatile$FU$offset;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) objectVolatile;
            if (!lockFreeLinkedListNode.isRemoved()) {
                return lockFreeLinkedListNode;
            }
            objectVolatile = ArtificialStackFramesUnsafe.unsafe.getObjectVolatile(lockFreeLinkedListNode, j);
        }
    }

    public boolean isRemoved() {
        return getNext() instanceof Removed;
    }

    public String toString() {
        return new DataStoreKt$dataStore$2$2(this, AwaitKt.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1, (byte) 6) + '@' + AwaitKt.getHexAddress(this);
    }
}
