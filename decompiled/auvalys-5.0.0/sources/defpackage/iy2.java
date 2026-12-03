package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class iy2 {
    public final fp6 a;
    public final pp2 b;
    public final int c;
    public final int d;
    public id2 e;
    public final AtomicLong f;
    public final AtomicInteger g;
    public volatile String h;

    public iy2(fp6 fp6Var, float f) {
        this.a = fp6Var;
        hf2 hf2Var = fp6Var.h.k;
        hf2Var.getClass();
        int iOrdinal = hf2Var.ordinal();
        pp2 pp2Var = null;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                pp2Var = new pp2(3.5f, 1.0f, 0.12f, 0.15f);
            } else {
                if (iOrdinal != 2) {
                    k91.d();
                    throw null;
                }
                pp2Var = new pp2(5.0f, 1.6f, 0.06f, 0.25f);
            }
        }
        this.b = pp2Var;
        cs6 cs6Var = fp6Var.n;
        this.c = cs6Var != null ? cs6Var.c : 0;
        this.d = cs6Var != null ? cs6Var.d : 0;
        Collections.synchronizedList(new ArrayList());
        this.f = new AtomicLong();
        this.g = new AtomicInteger();
        this.h = "";
    }
}
