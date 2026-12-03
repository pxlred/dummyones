package androidx.room.coroutines;

import _COROUTINE.ArtificialStackFramesUnsafe;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import coil3.RealImageLoader;
import com.metrolist.music.ui.player.ThumbnailKt$$ExternalSyntheticLambda1;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.sync.SemaphoreAndMutexImpl;
import kotlinx.coroutines.sync.SemaphoreImpl;
import kotlinx.coroutines.sync.SemaphoreKt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class Pool {
    public final ArrayDeque availableConnections;
    public final int capacity;
    public final Function0 connectionFactory;
    public final SemaphoreImpl connectionPermits;
    public final ConnectionWithLock[] connections;
    public boolean isClosed;
    public final ReentrantLock lock = new ReentrantLock();
    public int size;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.room.coroutines.Pool$acquire$1, reason: invalid class name */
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
            return Pool.this.acquire(this);
        }
    }

    public Pool(int i, Function0 function0) {
        this.capacity = i;
        this.connectionFactory = function0;
        this.connections = new ConnectionWithLock[i];
        int i2 = SemaphoreKt.MAX_SPIN_CYCLES;
        this.connectionPermits = new SemaphoreImpl(i);
        this.availableConnections = new ArrayDeque(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object acquire(ContinuationImpl continuationImpl) {
        AnonymousClass1 anonymousClass1;
        ArrayDeque arrayDeque = this.availableConnections;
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
        SemaphoreImpl semaphoreImpl = this.connectionPermits;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass1.label = 1;
            Object objAcquire = semaphoreImpl.acquire(anonymousClass1);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objAcquire == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        try {
            ReentrantLock reentrantLock = this.lock;
            reentrantLock.lock();
            try {
                if (this.isClosed) {
                    SQLite.throwSQLiteException(21, "Connection pool is closed");
                    throw null;
                }
                if (arrayDeque.isEmpty() && this.size < this.capacity) {
                    ConnectionWithLock connectionWithLock = new ConnectionWithLock((SQLiteConnection) this.connectionFactory.invoke());
                    ConnectionWithLock[] connectionWithLockArr = this.connections;
                    int i3 = this.size;
                    this.size = i3 + 1;
                    connectionWithLockArr[i3] = connectionWithLock;
                    arrayDeque.addLast(connectionWithLock);
                }
                return (ConnectionWithLock) arrayDeque.removeLast();
            } finally {
                reentrantLock.unlock();
            }
        } catch (Throwable th) {
            semaphoreImpl.release();
            throw th;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:11|(2:49|12)|25|45|30|(1:(1:40)(2:36|(1:38)))(1:32)|39|19|47|20|21|(1:23)(11:24|25|45|30|(0)(0)|39|19|47|20|21|(0)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0066, code lost:
    
        r11 = r11;
        r10 = r10;
        r1 = r0;
        r0 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0057 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006f A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:30:0x006b, B:32:0x006f, B:36:0x0077, B:40:0x007e), top: B:45:0x006b }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r1v10, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0058 -> B:25:0x005a). Please report as a decompilation issue!!! */
    /* renamed from: acquireWithTimeout-KLykuaI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m844acquireWithTimeoutKLykuaI(long j, ThumbnailKt$$ExternalSyntheticLambda1 thumbnailKt$$ExternalSyntheticLambda1, ContinuationImpl continuationImpl) {
        Pool$acquireWithTimeout$1 pool$acquireWithTimeout$1;
        Ref$ObjectRef ref$ObjectRef;
        Pool$acquireWithTimeout$1 pool$acquireWithTimeout$12;
        Throwable th;
        Object objWithTimeout;
        CoroutineSingletons coroutineSingletons;
        ThumbnailKt$$ExternalSyntheticLambda1 thumbnailKt$$ExternalSyntheticLambda12;
        if (continuationImpl instanceof Pool$acquireWithTimeout$1) {
            pool$acquireWithTimeout$1 = (Pool$acquireWithTimeout$1) continuationImpl;
            int i = pool$acquireWithTimeout$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                pool$acquireWithTimeout$1.label = i - Integer.MIN_VALUE;
            } else {
                pool$acquireWithTimeout$1 = new Pool$acquireWithTimeout$1(this, continuationImpl);
            }
        }
        Object obj = pool$acquireWithTimeout$1.result;
        int i2 = pool$acquireWithTimeout$1.label;
        Continuation continuation = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            RealImageLoader.AnonymousClass2 anonymousClass2 = new RealImageLoader.AnonymousClass2(ref$ObjectRef2, this, continuation, (byte) 27);
            pool$acquireWithTimeout$1.L$0 = thumbnailKt$$ExternalSyntheticLambda1;
            pool$acquireWithTimeout$1.L$1 = ref$ObjectRef2;
            pool$acquireWithTimeout$1.J$0 = j;
            pool$acquireWithTimeout$1.label = 1;
            objWithTimeout = AwaitKt.withTimeout(AwaitKt.m1898toDelayMillisLRDsOJo(j), anonymousClass2, pool$acquireWithTimeout$1);
            coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objWithTimeout == coroutineSingletons) {
            }
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = pool$acquireWithTimeout$1.J$0;
            Ref$ObjectRef ref$ObjectRef3 = pool$acquireWithTimeout$1.L$1;
            ?? r1 = pool$acquireWithTimeout$1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                thumbnailKt$$ExternalSyntheticLambda12 = r1;
            } catch (Throwable th2) {
                ref$ObjectRef = ref$ObjectRef3;
                thumbnailKt$$ExternalSyntheticLambda1 = r1;
                pool$acquireWithTimeout$12 = pool$acquireWithTimeout$1;
                th = th2;
            }
            ref$ObjectRef = ref$ObjectRef3;
            thumbnailKt$$ExternalSyntheticLambda1 = thumbnailKt$$ExternalSyntheticLambda12;
            pool$acquireWithTimeout$12 = pool$acquireWithTimeout$1;
            th = null;
            try {
                if (th instanceof TimeoutCancellationException) {
                    thumbnailKt$$ExternalSyntheticLambda1.invoke();
                } else {
                    if (th != null) {
                        throw th;
                    }
                    Object obj2 = ref$ObjectRef.element;
                    if (obj2 != null) {
                        return obj2;
                    }
                }
                pool$acquireWithTimeout$1 = pool$acquireWithTimeout$12;
                Ref$ObjectRef ref$ObjectRef22 = new Ref$ObjectRef();
                RealImageLoader.AnonymousClass2 anonymousClass22 = new RealImageLoader.AnonymousClass2(ref$ObjectRef22, this, continuation, (byte) 27);
                pool$acquireWithTimeout$1.L$0 = thumbnailKt$$ExternalSyntheticLambda1;
                pool$acquireWithTimeout$1.L$1 = ref$ObjectRef22;
                pool$acquireWithTimeout$1.J$0 = j;
                pool$acquireWithTimeout$1.label = 1;
                objWithTimeout = AwaitKt.withTimeout(AwaitKt.m1898toDelayMillisLRDsOJo(j), anonymousClass22, pool$acquireWithTimeout$1);
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objWithTimeout == coroutineSingletons) {
                    return coroutineSingletons;
                }
                thumbnailKt$$ExternalSyntheticLambda12 = thumbnailKt$$ExternalSyntheticLambda1;
                ref$ObjectRef3 = ref$ObjectRef22;
                ref$ObjectRef = ref$ObjectRef3;
                thumbnailKt$$ExternalSyntheticLambda1 = thumbnailKt$$ExternalSyntheticLambda12;
                pool$acquireWithTimeout$12 = pool$acquireWithTimeout$1;
                th = null;
                if (th instanceof TimeoutCancellationException) {
                }
                pool$acquireWithTimeout$1 = pool$acquireWithTimeout$12;
                Ref$ObjectRef ref$ObjectRef222 = new Ref$ObjectRef();
                RealImageLoader.AnonymousClass2 anonymousClass222 = new RealImageLoader.AnonymousClass2(ref$ObjectRef222, this, continuation, (byte) 27);
                pool$acquireWithTimeout$1.L$0 = thumbnailKt$$ExternalSyntheticLambda1;
                pool$acquireWithTimeout$1.L$1 = ref$ObjectRef222;
                pool$acquireWithTimeout$1.J$0 = j;
                pool$acquireWithTimeout$1.label = 1;
                objWithTimeout = AwaitKt.withTimeout(AwaitKt.m1898toDelayMillisLRDsOJo(j), anonymousClass222, pool$acquireWithTimeout$1);
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objWithTimeout == coroutineSingletons) {
                }
            } catch (Throwable th3) {
                ConnectionWithLock connectionWithLock = (ConnectionWithLock) ref$ObjectRef.element;
                if (connectionWithLock != null) {
                    recycle(connectionWithLock);
                }
                throw th3;
            }
        }
    }

    public final void close() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.isClosed = true;
            for (ConnectionWithLock connectionWithLock : this.connections) {
                if (connectionWithLock != null) {
                    connectionWithLock.close();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void dump(StringBuilder sb) {
        ArrayDeque arrayDeque = this.availableConnections;
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            ListBuilder listBuilderCreateListBuilder = CollectionsKt__IterablesKt.createListBuilder();
            int i = arrayDeque.size;
            for (int i2 = 0; i2 < i; i2++) {
                listBuilderCreateListBuilder.add(arrayDeque.get(i2));
            }
            ListBuilder listBuilderBuild = CollectionsKt__IterablesKt.build(listBuilderCreateListBuilder);
            sb.append('\t' + toString() + " (");
            sb.append("capacity=" + this.capacity + ", ");
            sb.append("permits=" + Math.max(ArtificialStackFramesUnsafe.unsafe.getIntVolatile(this.connectionPermits, SemaphoreAndMutexImpl._availablePermits$volatile$FU$offset), 0) + ", ");
            sb.append("queue=(size=" + listBuilderBuild.getSize() + ")[" + CollectionsKt.joinToString$default(listBuilderBuild, null, null, null, null, 63) + ']');
            sb.append(")");
            sb.append('\n');
            ConnectionWithLock[] connectionWithLockArr = this.connections;
            int length = connectionWithLockArr.length;
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                ConnectionWithLock connectionWithLock = connectionWithLockArr[i4];
                i3++;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("\t\t[");
                sb2.append(i3);
                sb2.append("] - ");
                sb2.append(connectionWithLock != null ? connectionWithLock.delegate.toString() : null);
                sb.append(sb2.toString());
                sb.append('\n');
                if (connectionWithLock != null) {
                    connectionWithLock.dump(sb);
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void recycle(ConnectionWithLock connectionWithLock) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.availableConnections.addLast(connectionWithLock);
            reentrantLock.unlock();
            this.connectionPermits.release();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
