package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y74 implements c85 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c85 b;
    public final /* synthetic */ c84 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ c85 e;

    public /* synthetic */ y74(c85 c85Var, c84 c84Var, int i, c85 c85Var2, byte b) {
        this.a = b;
        this.c = c84Var;
        this.d = i;
        this.e = c85Var2;
        this.b = c85Var;
    }

    @Override // defpackage.c85
    public final int a() {
        switch (this.a) {
        }
        return this.b.a();
    }

    @Override // defpackage.c85
    public final int b() {
        switch (this.a) {
        }
        return this.b.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    @Override // defpackage.c85
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        int i;
        byte b = this.a;
        c85 c85Var = this.e;
        int i2 = this.d;
        c84 c84Var = this.c;
        switch (b) {
            case 0:
                c84Var.i0 = i2;
                c85Var.c();
                dr5 dr5Var = c84Var.q0;
                tq5 tq5Var = c84Var.p0;
                long[] jArr = tq5Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j = jArr[i3];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8;
                            int i5 = 8 - ((~(i3 - length)) >>> 31);
                            int i6 = 0;
                            while (i6 < i5) {
                                if ((255 & j) < 128) {
                                    int i7 = (i3 << 3) + i6;
                                    Object obj = tq5Var.b[i7];
                                    tq8 tq8Var = (tq8) tq5Var.c[i7];
                                    int i8 = dr5Var.i(obj);
                                    if (i8 < 0 || i8 >= c84Var.i0) {
                                        if (i8 >= 0) {
                                            Object obj2 = mj7.m;
                                            i = i4;
                                            Object[] objArr = dr5Var.X;
                                            Object obj3 = objArr[i8];
                                            objArr[i8] = obj2;
                                        } else {
                                            i = i4;
                                        }
                                        if (c84Var.n0.b(obj)) {
                                            tq8Var.a();
                                        }
                                        tq5Var.l(i7);
                                    } else {
                                        i = i4;
                                    }
                                }
                                j >>= i;
                                i6++;
                                i4 = i;
                            }
                            if (i5 == i4) {
                                if (i3 != length) {
                                    i3++;
                                }
                            }
                        }
                    }
                }
                c84Var.f(c84Var.h0);
                break;
            default:
                c84Var.h0 = i2;
                c85Var.c();
                if (c84Var.X.l0 == null) {
                    c84Var.f(c84Var.h0);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.c85
    public final Map d() {
        switch (this.a) {
        }
        return this.b.d();
    }

    @Override // defpackage.c85
    public final h13 e() {
        switch (this.a) {
        }
        return this.b.e();
    }

    @Override // defpackage.c85
    public final v13 f() {
        switch (this.a) {
        }
        return this.b.f();
    }

    @Override // defpackage.c85
    public final h13 g() {
        switch (this.a) {
        }
        return this.b.g();
    }
}
