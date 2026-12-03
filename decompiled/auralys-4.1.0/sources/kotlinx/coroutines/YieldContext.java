package kotlinx.coroutines;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlinx.coroutines.Job;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes2.dex */
public final class YieldContext extends AbstractCoroutineContextElement {
    public static final Job.Key Key = new Job.Key();
    public boolean dispatcherWasUnconfined;
}
