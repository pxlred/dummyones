package defpackage;

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jq9 implements z53 {
    public final sr9 a;
    public final int b;
    public final long c;
    public final AtomicLong d = new AtomicLong();

    public jq9(sr9 sr9Var, int i, long j) {
        this.a = sr9Var;
        this.b = i;
        this.c = j;
    }

    @Override // defpackage.zz5
    public final void b(vc2 vc2Var, long j, jx2 jx2Var, boolean z) {
        String scheme;
        int i;
        bc5 bc5Var = vc2Var.a.b;
        boolean zEquals = (bc5Var == null || (scheme = bc5Var.a.getScheme()) == null) ? false : scheme.equals("transformer_surface_asset");
        long jB = vc2Var.b(j);
        AtomicLong atomicLong = this.d;
        if (jx2Var != null) {
            if (jx2Var.A % 180 != 0) {
                ix2 ix2VarA = jx2Var.a();
                ix2VarA.u = jx2Var.w;
                ix2VarA.v = jx2Var.v;
                ix2VarA.z = 0;
                jx2Var = new jx2(ix2VarA);
            }
            jx2 jx2Var2 = jx2Var;
            if (zEquals) {
                i = 4;
            } else {
                String str = jx2Var2.o;
                str.getClass();
                if (tj5.h(str)) {
                    i = 2;
                } else if (str.equals("video/raw")) {
                    i = 3;
                } else {
                    if (!tj5.j(str)) {
                        qi0.n("MIME type not supported ".concat(str));
                        return;
                    }
                    i = 1;
                }
            }
            this.a.m(this.b, i, jx2Var2, vc2Var.f.b, atomicLong.get() + this.c);
        }
        atomicLong.addAndGet(jB);
    }

    @Override // defpackage.en7
    public final int c() {
        return this.a.g(this.b);
    }

    @Override // defpackage.en7
    public final int d(Bitmap bitmap, mi1 mi1Var) {
        return this.a.n(this.b, bitmap, mi1Var) ? 1 : 2;
    }

    @Override // defpackage.en7
    public final void e() {
        this.a.q(this.b);
    }

    @Override // defpackage.en7
    public final boolean g(long j) {
        return this.a.f(this.b);
    }

    @Override // defpackage.en7
    public final Surface getInputSurface() {
        return this.a.k(this.b);
    }
}
