package defpackage;

import android.net.Uri;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k58 extends la9 {
    public static final Object j = new Object();
    public final long e;
    public final long f;
    public final boolean g;
    public final fc5 h;
    public final ac5 i;

    static {
        tb5 tb5Var = new tb5();
        tb5Var.a = "SinglePeriodTimeline";
        tb5Var.b = Uri.EMPTY;
        tb5Var.a();
    }

    public k58(long j2, boolean z, boolean z2, fc5 fc5Var) {
        ac5 ac5Var = z2 ? fc5Var.c : null;
        this.e = j2;
        this.f = j2;
        this.g = z;
        fc5Var.getClass();
        this.h = fc5Var;
        this.i = ac5Var;
    }

    @Override // defpackage.la9
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // defpackage.la9
    public final ia9 f(int i, ia9 ia9Var, boolean z) {
        w02.D(i, 1);
        Object obj = z ? j : null;
        ia9Var.getClass();
        ia9Var.i(null, obj, 0, this.e, 0L, ga.f, false);
        return ia9Var;
    }

    @Override // defpackage.la9
    public final int h() {
        return 1;
    }

    @Override // defpackage.la9
    public final Object l(int i) {
        w02.D(i, 1);
        return j;
    }

    @Override // defpackage.la9
    public final ka9 m(int i, ka9 ka9Var, long j2) {
        w02.D(i, 1);
        ka9Var.b(ka9.o, this.h, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.g, false, this.i, 0L, this.f, 0, 0, 0L);
        return ka9Var;
    }

    @Override // defpackage.la9
    public final int o() {
        return 1;
    }
}
