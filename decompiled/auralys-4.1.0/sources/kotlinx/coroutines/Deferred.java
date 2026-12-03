package kotlinx.coroutines;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public interface Deferred extends Job {
    Object await(ContinuationImpl continuationImpl);

    Object getCompleted();
}
