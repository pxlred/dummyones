package kotlinx.coroutines.sync;

import kotlin.coroutines.Continuation;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public interface Mutex {
    Object lock(Continuation continuation);

    boolean tryLock();

    void unlock(Object obj);
}
