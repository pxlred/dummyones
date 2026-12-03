package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ik2 {
    public static final int G;
    public static final boolean H;
    public int A;
    public final int B;
    public boolean C;
    public boolean D;
    public final String E;
    public final boolean F;
    public final Context a;
    public zw8 b;
    public final vr8 c;
    public vr8 d;
    public vr8 e;
    public vr8 f;
    public final ez g;
    public final xg0 h;
    public Looper i;
    public final int j;
    public ty k;
    public int l;
    public boolean m;
    public boolean n;
    public final boolean o;
    public final boolean p;
    public final it7 q;
    public final fr7 r;
    public short s;
    public short t;
    public final short u;
    public final tw1 v;
    public final short w;
    public final short x;
    public int y;
    public int z;

    static {
        G = ao9.G() ? 30000 : 10000;
        H = true;
    }

    public ik2(Context context, vr8 vr8Var, vr8 vr8Var2) {
        ez ezVar = new ez(context, (byte) 2);
        bs1 bs1Var = new bs1((byte) 3);
        ez ezVar2 = new ez(context, (byte) 3);
        xg0 xg0Var = new xg0((byte) 4);
        context.getClass();
        this.a = context;
        this.c = vr8Var;
        this.d = vr8Var2;
        this.e = ezVar;
        this.f = bs1Var;
        this.g = ezVar2;
        this.h = xg0Var;
        this.i = ao9.t();
        this.k = ty.i;
        this.l = 0;
        this.o = true;
        this.p = true;
        this.q = it7.d;
        this.s = (short) 5000;
        this.t = (short) 15000;
        this.u = (short) 3000;
        this.r = fr7.b;
        this.v = new tw1(ao9.L(20L), ao9.L(500L));
        this.b = zw8.a;
        this.w = (short) 500;
        this.x = (short) 2000;
        this.y = 600000;
        boolean z = H;
        this.z = z ? G : Integer.MAX_VALUE;
        this.A = z ? 60000 : Integer.MAX_VALUE;
        this.B = 600000;
        this.C = true;
        this.E = "";
        this.j = -1000;
        if (Build.VERSION.SDK_INT >= 35) {
        }
        this.F = true;
    }

    public final el2 a() {
        w02.L(!this.D);
        this.D = true;
        return new el2(this);
    }

    public final void b(pu4 pu4Var) {
        w02.L(!this.D);
        this.f = new ax1(pu4Var, (byte) 1);
    }

    public final void c(sf5 sf5Var) {
        w02.L(!this.D);
        this.d = new ax1(sf5Var, (byte) 3);
    }

    public ik2(Context context, se7 se7Var) {
        this(context, new ax1(se7Var, (byte) 4), new ez(context, (byte) 1));
    }

    public ik2(Context context) {
        this(context, new ez(context, (byte) 4), new ez(context, (byte) 5));
    }
}
