package defpackage;

import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lz {
    public final ArrayList a = new ArrayList();
    public final ou1 b;
    public final yz c;
    public zz d;
    public boolean e;
    public boolean f;
    public ByteBuffer g;
    public int h;

    public lz(zh0 zh0Var, jd7 jd7Var) {
        zh0Var.getClass();
        this.b = new ou1();
        this.d = zz.e;
        this.g = c00.a;
        this.c = new yz(jd7Var);
    }

    public final ByteBuffer a() throws gm2 {
        boolean z;
        ByteBuffer byteBuffer;
        ArrayList arrayList = this.a;
        ou1 ou1Var = this.b;
        long j = -9223372036854775807L;
        if (this.f) {
            z = true;
        } else {
            if (!this.e) {
                try {
                    ou1Var.d(this.d);
                    this.e = true;
                } catch (b00 e) {
                    throw gm2.b(e, "Error while configuring mixer");
                }
            }
            this.f = true;
            for (int i = 0; i < arrayList.size(); i++) {
                kz kzVar = (kz) arrayList.get(i);
                if (kzVar.b == -1) {
                    nz nzVar = kzVar.a;
                    try {
                        nzVar.i();
                        long j2 = nzVar.e.get();
                        if (j2 == -9223372036854775807L) {
                            this.f = false;
                        } else if (j2 != Long.MIN_VALUE) {
                            kzVar.b = ou1Var.a(nzVar.a, j2);
                        }
                    } catch (b00 e2) {
                        throw gm2.b(e2, "Unhandled format while adding source " + kzVar.b);
                    }
                }
            }
            z = this.f;
        }
        if (!z) {
            return c00.a;
        }
        if (!this.b.e()) {
            ArrayList arrayList2 = this.a;
            int i2 = 0;
            while (i2 < arrayList2.size()) {
                kz kzVar2 = (kz) arrayList2.get(i2);
                int i3 = kzVar2.b;
                ou1 ou1Var2 = this.b;
                ou1Var2.c();
                SparseArray sparseArray = ou1Var2.a;
                if (sparseArray.indexOfKey(i3) >= 0) {
                    nz nzVar2 = kzVar2.a;
                    if ((!nzVar2.l() && nzVar2.d.isEmpty()) ? nzVar2.l != j ? nzVar2.m : nzVar2.k : false) {
                        ou1Var2.c();
                        long j3 = ou1Var2.j;
                        SparseArray sparseArray2 = ou1Var2.a;
                        String str = ao9.a;
                        w02.K("Source not found.", sparseArray2.indexOfKey(i3) >= 0);
                        ou1Var2.j = Math.max(j3, ((nu1) sparseArray2.get(i3)).a);
                        sparseArray.delete(i3);
                        kzVar2.b = -1;
                        this.h++;
                    } else {
                        try {
                            ou1Var2.f(i3, nzVar2.i());
                        } catch (b00 e3) {
                            throw gm2.b(e3, "AudioGraphInput (sourceId=" + i3 + ") reconfiguration");
                        }
                    }
                }
                i2++;
                j = -9223372036854775807L;
            }
        }
        if (!this.g.hasRemaining()) {
            ou1 ou1Var3 = this.b;
            ou1Var3.c();
            if (ou1Var3.e()) {
                byteBuffer = c00.a;
            } else {
                long jMin = ou1Var3.i;
                if (ou1Var3.a.size() == 0) {
                    jMin = Math.min(jMin, ou1Var3.j);
                }
                for (int i4 = 0; i4 < ou1Var3.a.size(); i4++) {
                    jMin = Math.min(jMin, ((nu1) ou1Var3.a.valueAt(i4)).a);
                }
                if (jMin <= ou1Var3.h) {
                    byteBuffer = c00.a;
                } else {
                    mu1 mu1Var = ou1Var3.e[0];
                    long jMin2 = Math.min(jMin, mu1Var.b);
                    ByteBuffer byteBufferDuplicate = ((ByteBuffer) mu1Var.c).duplicate();
                    byteBufferDuplicate.position(((int) (ou1Var3.h - mu1Var.a)) * ou1Var3.c.d).limit(((int) (jMin2 - mu1Var.a)) * ou1Var3.c.d);
                    ByteBuffer byteBufferOrder = byteBufferDuplicate.slice().order(ByteOrder.nativeOrder());
                    if (jMin2 == mu1Var.b) {
                        mu1[] mu1VarArr = ou1Var3.e;
                        mu1 mu1Var2 = mu1VarArr[1];
                        mu1VarArr[0] = mu1Var2;
                        mu1VarArr[1] = ou1Var3.b(mu1Var2.b);
                    }
                    ou1Var3.h = jMin2;
                    ou1Var3.g = Math.min(ou1Var3.i, jMin2 + ou1Var3.d);
                    byteBufferOrder.remaining();
                    LinkedHashMap linkedHashMap = et1.a;
                    synchronized (et1.class) {
                    }
                    byteBuffer = byteBufferOrder;
                }
            }
            this.g = byteBuffer;
        }
        if (!this.c.f()) {
            return this.g;
        }
        boolean zB = b();
        yz yzVar = this.c;
        if (zB) {
            yzVar.h();
        } else {
            yzVar.i(this.g);
        }
        return this.c.d();
    }

    public final boolean b() {
        return !this.g.hasRemaining() && this.h >= this.a.size() && this.b.e();
    }

    public final nz c(vc2 vc2Var, jx2 jx2Var) throws gm2 {
        w02.A(jx2Var.I != -1);
        try {
            nz nzVar = new nz(this.d, vc2Var, jx2Var);
            if (Objects.equals(this.d, zz.e)) {
                zz zzVar = nzVar.a;
                this.d = zzVar;
                this.c.a(zzVar);
                this.c.b(new a00(0L));
            }
            this.a.add(new kz(nzVar));
            LinkedHashMap linkedHashMap = et1.a;
            synchronized (et1.class) {
            }
            return nzVar;
        } catch (b00 e) {
            throw gm2.b(e, "Error while registering input " + this.a.size());
        }
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                arrayList.clear();
                ou1 ou1Var = this.b;
                ou1Var.a.clear();
                ou1Var.b = 0;
                zz zzVar = zz.e;
                ou1Var.c = zzVar;
                ou1Var.d = -1;
                ou1Var.e = new mu1[0];
                ou1Var.f = -9223372036854775807L;
                ou1Var.g = -1L;
                ou1Var.h = 0L;
                ou1Var.i = Long.MAX_VALUE;
                ou1Var.j = 0L;
                this.c.j();
                this.h = 0;
                this.g = c00.a;
                this.d = zzVar;
                return;
            }
            nz nzVar = ((kz) arrayList.get(i)).a;
            nzVar.h.j();
            nzVar.i.j();
            nzVar.g = zz.e;
            i++;
        }
    }
}
