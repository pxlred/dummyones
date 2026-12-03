package defpackage;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oy {
    public static final AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(oy.class, "a");
    public volatile long a;

    public final String toString() {
        return String.valueOf(this.a);
    }
}
