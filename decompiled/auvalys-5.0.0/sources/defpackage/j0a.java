package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class j0a {
    public static final yp5 a;
    public static final h0a[] b;

    static {
        yp5 yp5Var = new yp5(8);
        h0a.a.getClass();
        i0a i0aVar = g0a.g;
        yp5Var.i(1, i0aVar);
        i0a i0aVar2 = g0a.f;
        yp5Var.i(2, i0aVar2);
        i0a i0aVar3 = g0a.b;
        yp5Var.i(4, i0aVar3);
        i0a i0aVar4 = g0a.d;
        yp5Var.i(8, i0aVar4);
        i0a i0aVar5 = g0a.h;
        yp5Var.i(16, i0aVar5);
        i0a i0aVar6 = g0a.e;
        yp5Var.i(32, i0aVar6);
        i0a i0aVar7 = g0a.i;
        yp5Var.i(64, i0aVar7);
        i0a i0aVar8 = g0a.c;
        yp5Var.i(128, i0aVar8);
        a = yp5Var;
        b = new h0a[]{i0aVar, i0aVar2, i0aVar3, i0aVar7, i0aVar5, i0aVar6, i0aVar4, g0a.j, i0aVar8};
    }

    public static final void a(gz4 gz4Var, mq3 mq3Var, long j, int i, int i2) {
        if (or8.d(j, -1L)) {
            return;
        }
        gz4Var.d(mq3Var.b, (int) ((j >>> 48) & 65535));
        gz4Var.d(mq3Var.c, (int) ((j >>> 32) & 65535));
        gz4Var.d(mq3Var.d, i - ((int) ((j >>> 16) & 65535)));
        gz4Var.d(mq3Var.e, i2 - ((int) (j & 65535)));
    }
}
