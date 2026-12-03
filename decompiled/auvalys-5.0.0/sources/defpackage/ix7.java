package defpackage;

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ix7 implements en7 {
    public final en7 a;
    public final int b;
    public long c;
    public final /* synthetic */ jx7 d;

    public ix7(jx7 jx7Var, en7 en7Var, int i) {
        this.d = jx7Var;
        this.a = en7Var;
        this.b = i;
    }

    @Override // defpackage.en7
    public final ut1 a() {
        return this.a.a();
    }

    @Override // defpackage.en7
    public final int c() {
        return this.a.c();
    }

    @Override // defpackage.en7
    public final int d(Bitmap bitmap, mi1 mi1Var) {
        return this.a.d(bitmap, mi1Var.a());
    }

    @Override // defpackage.en7
    public final void e() {
        jx7 jx7Var = this.d;
        AtomicInteger atomicInteger = jx7Var.k;
        atomicInteger.decrementAndGet();
        if (jx7Var.k()) {
            this.a.e();
        } else if (atomicInteger.get() == 0) {
            jx7Var.f.f(new zm2(this, (byte) 24));
        }
    }

    @Override // defpackage.en7
    public final boolean f() {
        en7 en7Var = this.a;
        ut1 ut1VarA = en7Var.a();
        ut1VarA.getClass();
        if (ut1VarA.c(4)) {
            jx7 jx7Var = this.d;
            jx7Var.k.decrementAndGet();
            if (!jx7Var.k()) {
                if (this.b == 1 && jx7Var.p) {
                    w02.L(en7Var.f());
                } else {
                    ut1VarA.d();
                    ut1VarA.k0 = 0L;
                }
                if (jx7Var.k.get() == 0) {
                    jx7Var.f.f(new zm2(this, (byte) 24));
                }
                return true;
            }
        }
        w02.L(en7Var.f());
        return true;
    }

    @Override // defpackage.en7
    public final boolean g(long j) {
        return this.a.g(j);
    }

    @Override // defpackage.en7
    public final Surface getInputSurface() {
        return this.a.getInputSurface();
    }
}
