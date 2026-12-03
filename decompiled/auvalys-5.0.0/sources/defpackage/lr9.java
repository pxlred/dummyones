package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.Surface;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lr9 {
    public final mq2 a;
    public final Context b;
    public ir9 c;
    public boolean d;
    public Surface e;
    public float f;
    public float g;
    public float h;
    public float i;
    public int j;
    public long k;
    public long l;
    public long m;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;
    public long s;

    public lr9(Context context) {
        this.b = context;
        mq2 mq2Var = new mq2();
        mq2Var.a = new lq2();
        mq2Var.b = new lq2();
        mq2Var.d = -9223372036854775807L;
        this.a = mq2Var;
        this.f = -1.0f;
        this.i = 1.0f;
        this.j = 0;
    }

    public final void a() {
        Surface surface;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.e) == null || this.j == Integer.MIN_VALUE || this.h == 0.0f || !surface.isValid()) {
            return;
        }
        this.h = 0.0f;
        try {
            this.e.setFrameRate(0.0f, 0);
        } catch (IllegalStateException e) {
            r55.N("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
        }
    }

    public final void b() {
        this.m = 0L;
        this.q = -1L;
        this.n = -1L;
        this.k = 0L;
        this.l = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        float f;
        float f2;
        if (Build.VERSION.SDK_INT < 30 || this.e == null) {
            return;
        }
        mq2 mq2Var = this.a;
        if (!mq2Var.a.a()) {
            f = this.f;
        } else if (mq2Var.a.a()) {
            f = (float) (1.0E9d / (mq2Var.a.e != 0 ? r2.f / r4 : 0L));
        } else {
            f = -1.0f;
        }
        float f3 = this.g;
        if (f == f3) {
            return;
        }
        if (f == -1.0f || f3 == -1.0f) {
            if (f == -1.0f && mq2Var.e < 30) {
                return;
            }
        } else if (mq2Var.a.a()) {
            if ((mq2Var.a.a() ? mq2Var.a.f : -9223372036854775807L) >= 5000000000L) {
                f2 = 0.1f;
            }
            if (Math.abs(f - this.g) < f2) {
            }
        } else {
            f2 = 1.0f;
            if (Math.abs(f - this.g) < f2) {
                return;
            }
        }
        this.g = f;
        d(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(boolean z) {
        Surface surface;
        float f;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.e) == null || this.j == Integer.MIN_VALUE || !surface.isValid()) {
            return;
        }
        if (this.d) {
            float f2 = this.g;
            f = f2 != -1.0f ? f2 * this.i : 0.0f;
        }
        if (z || this.h != f) {
            this.h = f;
            try {
                this.e.setFrameRate(f, f == 0.0f ? 0 : 1);
            } catch (IllegalStateException e) {
                r55.N("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
            }
        }
    }
}
