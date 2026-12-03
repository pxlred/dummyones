package kotlinx.coroutines.flow;

import kotlinx.coroutines.flow.internal.SubscriptionCountStateFlow;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public interface SharingStarted {

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class Companion {
        public static final StartedLazily Eagerly = new StartedLazily((byte) 1);
        public static final StartedLazily Lazily = new StartedLazily((byte) 0);
    }

    Flow command(SubscriptionCountStateFlow subscriptionCountStateFlow);
}
