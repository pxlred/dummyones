package defpackage;

import com.auvalys.music.core.db.AuvalysDatabase_Impl;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gu3 {
    public final AuvalysDatabase_Impl a;
    public final ao b;
    public final LinkedHashMap c;
    public final ReentrantLock d;
    public final AtomicInteger e;
    public final do3 f;
    public final do3 g;
    public final Object h;

    public gu3(AuvalysDatabase_Impl auvalysDatabase_Impl, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String... strArr) {
        this.a = auvalysDatabase_Impl;
        ao aoVar = new ao(auvalysDatabase_Impl, linkedHashMap, linkedHashMap2, strArr, auvalysDatabase_Impl.k, new l0(1, this, gu3.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0, (byte) 29));
        this.b = aoVar;
        this.c = new LinkedHashMap();
        this.d = new ReentrantLock();
        this.e = new AtomicInteger(0);
        this.f = new do3(this, (byte) 4);
        this.g = new do3(this, (byte) 5);
        Collections.newSetFromMap(new IdentityHashMap()).getClass();
        this.h = new Object();
        aoVar.k = new il1(this, (byte) 15);
    }
}
