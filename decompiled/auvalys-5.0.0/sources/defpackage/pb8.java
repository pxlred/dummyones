package defpackage;

import android.util.Log;
import java.util.TreeSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pb8 {
    public volatile long a = 1073741824;
    public final TreeSet b = new TreeSet(new dd1(new hs7(24), 6));
    public long c;

    public final void a(b58 b58Var, long j) {
        long j2 = this.a;
        if (j2 == Long.MAX_VALUE) {
            return;
        }
        while (this.c + j > j2 && !this.b.isEmpty()) {
            c58 c58Var = (c58) this.b.first();
            try {
                synchronized (b58Var) {
                    b58Var.m(c58Var);
                }
            } catch (Exception e) {
                Log.w("AuvalysCache", "evicting failed", e);
            }
            if (!this.b.isEmpty() && this.b.first() == c58Var) {
                this.b.remove(c58Var);
                this.c -= c58Var.Z;
            }
        }
    }

    public final void b(b58 b58Var, c58 c58Var) {
        this.b.add(c58Var);
        this.c += c58Var.Z;
        a(b58Var, 0L);
    }

    public final void c(b58 b58Var, c58 c58Var) {
        c58Var.getClass();
        if (this.b.remove(c58Var)) {
            this.c -= c58Var.Z;
        }
    }
}
