package defpackage;

import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nz implements z53 {
    public final zz a;
    public final ConcurrentLinkedQueue b;
    public final ConcurrentLinkedQueue c;
    public final ConcurrentLinkedQueue d;
    public final AtomicLong e;
    public final s48 f;
    public zz g;
    public yz h;
    public yz i;
    public boolean j;
    public boolean k;
    public long l;
    public boolean m;

    public nz(zz zzVar, vc2 vc2Var, jx2 jx2Var) throws b00 {
        zz zzVar2 = new zz(jx2Var);
        w02.z(zzVar2, (zzVar2.c == -1 || zzVar2.a == -1 || zzVar2.b == -1) ? false : true);
        this.b = new ConcurrentLinkedQueue();
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
        for (int i = 0; i < 10; i++) {
            ut1 ut1Var = new ut1(2);
            ut1Var.i0 = byteBufferOrder;
            this.b.add(ut1Var);
        }
        this.c = new ConcurrentLinkedQueue();
        this.d = new ConcurrentLinkedQueue();
        s48 s48Var = new s48();
        zz zzVar3 = zz.e;
        s48Var.d = zzVar3;
        s48Var.e = zzVar3;
        s48Var.b = -9223372036854775807L;
        s48Var.c = -9223372036854775807L;
        ByteBuffer byteBuffer = c00.a;
        s48Var.f = byteBuffer;
        s48Var.g = byteBuffer;
        s48Var.h = byteBuffer;
        this.f = s48Var;
        yz yzVar = new yz(vc2Var.h);
        this.h = yzVar;
        zz zzVarA = yzVar.a(zzVar2);
        yz yzVar2 = this.h;
        a00 a00Var = a00.b;
        yzVar2.b(a00Var);
        yz yzVarH = h(vc2Var, jx2Var.l, zzVarA, zzVar, s48Var);
        this.i = yzVarH;
        this.g = zzVarA;
        yzVarH.b(a00Var);
        zz zzVar4 = this.i.d;
        this.a = zzVar4;
        w02.z(zzVar4, zzVar4.c == 2);
        this.e = new AtomicLong(-9223372036854775807L);
        this.l = -9223372036854775807L;
    }

    public static yz h(vc2 vc2Var, li5 li5Var, zz zzVar, zz zzVar2, s48 s48Var) throws b00 {
        int i;
        cm3 cm3Var = new cm3(4);
        cm3Var.c(s48Var);
        vc2Var.getClass();
        cm3Var.d(vc2Var.f.a);
        int i2 = zzVar2.a;
        int i3 = zzVar2.b;
        if (i2 != -1) {
            rd8 rd8Var = new rd8(false);
            w02.A(i2 == -1 || i2 > 0);
            rd8Var.c = i2;
            cm3Var.c(rd8Var);
        }
        if (i3 == 1 || i3 == 2) {
            dw0 dw0Var = new dw0();
            ew0 ew0VarA = ew0.a(1, i3);
            int i4 = ew0VarA.a;
            SparseArray sparseArray = dw0Var.i;
            sparseArray.put(i4, ew0VarA);
            ew0 ew0VarA2 = ew0.a(2, i3);
            sparseArray.put(ew0VarA2.a, ew0VarA2);
            cm3Var.c(dw0Var);
        }
        yz yzVar = new yz(cm3Var.f());
        zz zzVarA = yzVar.a(zzVar);
        if ((i2 == -1 || i2 == zzVarA.a) && ((i3 == -1 || i3 == zzVarA.b) && ((i = zzVar2.c) == -1 || i == zzVarA.c))) {
            return yzVar;
        }
        throw new b00("Audio can not be modified to match downstream format", zzVar);
    }

    @Override // defpackage.en7
    public final ut1 a() {
        if (this.d.isEmpty()) {
            return (ut1) this.b.peek();
        }
        return null;
    }

    @Override // defpackage.zz5
    public final void b(vc2 vc2Var, long j, jx2 jx2Var, boolean z) {
        if (jx2Var == null) {
            w02.K("Could not generate silent audio because duration is unknown.", j != -9223372036854775807L);
        } else {
            w02.L(tj5.g(jx2Var.o));
            zz zzVar = new zz(jx2Var);
            if (zzVar.c != -1 && zzVar.a != -1 && zzVar.b != -1) {
                z = true;
            }
            w02.K(zzVar, z);
        }
        this.d.add(new mz(vc2Var, j, jx2Var, z));
    }

    @Override // defpackage.en7
    public final boolean f() {
        w02.L(this.d.isEmpty());
        ut1 ut1Var = (ut1) this.b.remove();
        this.c.add(ut1Var);
        this.e.compareAndSet(-9223372036854775807L, ut1Var.k0);
        return true;
    }

    public final ByteBuffer i() throws b00 {
        ByteBuffer byteBufferD;
        zz zzVar;
        li5 li5Var;
        boolean z;
        if (this.j) {
            if (this.h.f()) {
                yz yzVar = this.h;
                while (true) {
                    ByteBuffer byteBufferK = k();
                    if (byteBufferK.hasRemaining()) {
                        yzVar.i(byteBufferK);
                        if (byteBufferK.hasRemaining()) {
                            break;
                        }
                    } else if (m()) {
                        yzVar.h();
                    }
                }
            }
            if (this.i.f()) {
                yz yzVar2 = this.i;
                while (true) {
                    ByteBuffer byteBufferJ = j();
                    if (byteBufferJ.hasRemaining()) {
                        yzVar2.i(byteBufferJ);
                        if (byteBufferJ.hasRemaining()) {
                            break;
                        }
                    } else {
                        if (this.h.f() ? this.h.e() : m()) {
                            yzVar2.h();
                        }
                    }
                }
                byteBufferD = this.i.d();
            } else {
                byteBufferD = j();
            }
        } else {
            byteBufferD = c00.a;
        }
        if (byteBufferD.hasRemaining()) {
            return byteBufferD;
        }
        if (!l()) {
            ConcurrentLinkedQueue concurrentLinkedQueue = this.d;
            if (!concurrentLinkedQueue.isEmpty()) {
                mz mzVar = (mz) concurrentLinkedQueue.poll();
                mzVar.getClass();
                long j = mzVar.b;
                vc2 vc2Var = mzVar.a;
                this.m = mzVar.d;
                jx2 jx2Var = mzVar.c;
                if (jx2Var != null) {
                    this.l = j;
                    zzVar = new zz(jx2Var);
                    li5Var = jx2Var.l;
                    z = false;
                } else {
                    if (vc2Var.f.a.isEmpty()) {
                        this.l = vc2Var.b(j);
                    } else {
                        this.l = j;
                    }
                    zzVar = this.g;
                    this.e.compareAndSet(-9223372036854775807L, 0L);
                    li5Var = null;
                    z = true;
                }
                long j2 = this.l;
                w02.A(j2 >= 0 || j2 == -9223372036854775807L);
                s48 s48Var = this.f;
                s48Var.c = j2;
                if (this.j) {
                    yz yzVar3 = new yz(vc2Var.h);
                    this.h = yzVar3;
                    zz zzVarA = yzVar3.a(zzVar);
                    this.i = h(vc2Var, li5Var, zzVarA, this.a, s48Var);
                    this.g = zzVarA;
                }
                this.h.b(new a00(0L));
                this.i.b(new a00(0L));
                this.k = false;
                this.j = true;
                if (z) {
                    this.h.j();
                    this.i.h();
                }
            }
        }
        return c00.a;
    }

    public final ByteBuffer j() {
        return this.h.f() ? this.h.d() : k();
    }

    public final ByteBuffer k() {
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = this.c;
            ut1 ut1Var = (ut1) concurrentLinkedQueue.peek();
            if (ut1Var == null) {
                return c00.a;
            }
            boolean zC = ut1Var.c(4);
            this.k = zC;
            ConcurrentLinkedQueue concurrentLinkedQueue2 = this.b;
            if (zC) {
                ut1 ut1Var2 = (ut1) concurrentLinkedQueue.remove();
                ut1Var2.d();
                ut1Var2.k0 = 0L;
                concurrentLinkedQueue2.add(ut1Var2);
                return c00.a;
            }
            ByteBuffer byteBuffer = ut1Var.i0;
            byteBuffer.getClass();
            if (byteBuffer.hasRemaining()) {
                return byteBuffer;
            }
            ut1 ut1Var3 = (ut1) concurrentLinkedQueue.remove();
            ut1Var3.d();
            ut1Var3.k0 = 0L;
            concurrentLinkedQueue2.add(ut1Var3);
        }
    }

    public final boolean l() {
        if (!this.j) {
            return false;
        }
        if (!this.c.isEmpty()) {
            return true;
        }
        if (!this.i.f() || this.i.e()) {
            return this.h.f() && !this.h.e();
        }
        return true;
    }

    public final boolean m() {
        return this.k || !this.d.isEmpty();
    }
}
