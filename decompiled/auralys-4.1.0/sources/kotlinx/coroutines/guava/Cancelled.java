package kotlinx.coroutines.guava;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes2.dex */
public final class Cancelled {
    public final CancellationException exception;

    public Cancelled(CancellationException cancellationException) {
        this.exception = cancellationException;
    }
}
