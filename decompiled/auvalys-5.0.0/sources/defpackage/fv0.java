package defpackage;

import java.util.ArrayDeque;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class fv0 implements br8 {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public dv0 d;
    public long e;
    public long f;
    public long g;

    public fv0() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new dv0(1));
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            vl1 vl1Var = new vl1((Object) this, (byte) 5);
            ev0 ev0Var = new ev0();
            ev0Var.l0 = vl1Var;
            arrayDeque.add(ev0Var);
        }
        this.c = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    @Override // defpackage.qt1
    public final void b(long j) {
        this.g = j;
    }

    @Override // defpackage.br8
    public final void c(long j) {
        this.e = j;
    }

    @Override // defpackage.qt1
    public final Object e() {
        w02.L(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        dv0 dv0Var = (dv0) arrayDeque.pollFirst();
        this.d = dv0Var;
        return dv0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    @Override // defpackage.qt1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(gr8 gr8Var) {
        w02.A(gr8Var == this.d);
        dv0 dv0Var = (dv0) gr8Var;
        if (!dv0Var.c(4)) {
            long j = dv0Var.k0;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 == -9223372036854775807L || j >= j2) {
                    long j3 = this.f;
                    this.f = 1 + j3;
                    dv0Var.o0 = j3;
                    this.c.add(dv0Var);
                } else {
                    dv0Var.d();
                    this.a.add(dv0Var);
                }
            }
        }
        this.d = null;
    }

    @Override // defpackage.qt1
    public void flush() {
        ArrayDeque arrayDeque;
        this.f = 0L;
        this.e = 0L;
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            boolean zIsEmpty = arrayDeque2.isEmpty();
            arrayDeque = this.a;
            if (zIsEmpty) {
                break;
            }
            dv0 dv0Var = (dv0) arrayDeque2.poll();
            String str = ao9.a;
            dv0Var.d();
            arrayDeque.add(dv0Var);
        }
        dv0 dv0Var2 = this.d;
        if (dv0Var2 != null) {
            dv0Var2.d();
            arrayDeque.add(dv0Var2);
            this.d = null;
        }
    }

    public abstract gv0 g();

    public abstract void h(dv0 dv0Var);

    @Override // defpackage.qt1
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public ev0 d() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            dv0 dv0Var = (dv0) arrayDeque2.peek();
            String str = ao9.a;
            if (dv0Var.k0 > this.e) {
                return null;
            }
            dv0 dv0Var2 = (dv0) arrayDeque2.poll();
            boolean zC = dv0Var2.c(4);
            ArrayDeque arrayDeque3 = this.a;
            if (zC) {
                ev0 ev0Var = (ev0) arrayDeque.pollFirst();
                ev0Var.a(4);
                dv0Var2.d();
                arrayDeque3.add(dv0Var2);
                return ev0Var;
            }
            h(dv0Var2);
            if (j()) {
                gv0 gv0VarG = g();
                ev0 ev0Var2 = (ev0) arrayDeque.pollFirst();
                long j = dv0Var2.k0;
                ev0Var2.Z = j;
                ev0Var2.i0 = gv0VarG;
                ev0Var2.j0 = j;
                dv0Var2.d();
                arrayDeque3.add(dv0Var2);
                return ev0Var2;
            }
            dv0Var2.d();
            arrayDeque3.add(dv0Var2);
        }
    }

    public abstract boolean j();

    @Override // defpackage.qt1
    public void a() {
    }
}
