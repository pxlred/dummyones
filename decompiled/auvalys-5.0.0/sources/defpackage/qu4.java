package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qu4 {
    public static final AtomicLong f = new AtomicLong();
    public final hs1 a;
    public final Uri b;
    public final Map c;
    public final long d;
    public final long e;

    public qu4(hs1 hs1Var, Uri uri, Map map, long j, long j2) {
        this.a = hs1Var;
        this.b = uri;
        this.c = map;
        this.d = j;
        this.e = j2;
    }

    public qu4(hs1 hs1Var, long j) {
        this(hs1Var, hs1Var.a, Collections.EMPTY_MAP, j, 0L);
    }
}
