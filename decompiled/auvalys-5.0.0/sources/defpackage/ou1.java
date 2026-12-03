package defpackage;

import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ou1 {
    public int b;
    public long h;
    public long j;
    public final SparseArray a = new SparseArray();
    public zz c = zz.e;
    public int d = -1;
    public mu1[] e = new mu1[0];
    public long f = -9223372036854775807L;
    public long g = -1;
    public long i = Long.MAX_VALUE;

    public final int a(zz zzVar, long j) throws b00 {
        c();
        c();
        zz zzVar2 = this.c;
        if (zzVar.a != zzVar2.a || !bi1.l(zzVar) || !bi1.l(zzVar2)) {
            throw new b00("Can not add source. MixerFormat=" + this.c, zzVar);
        }
        long jN = ao9.n(zzVar.a, j - this.f);
        int i = this.b;
        this.b = i + 1;
        this.a.append(i, new nu1(this, zzVar, ew0.a(zzVar.b, this.c.b), jN));
        LinkedHashMap linkedHashMap = et1.a;
        synchronized (et1.class) {
        }
        return i;
    }

    public final mu1 b(long j) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(this.d * this.c.d).order(ByteOrder.nativeOrder());
        byteBufferOrder.mark();
        mu1 mu1Var = new mu1();
        mu1Var.c = byteBufferOrder;
        mu1Var.a = j;
        mu1Var.b = this.d + j;
        return mu1Var;
    }

    public final void c() {
        w02.K("Audio mixer is not configured.", !this.c.equals(zz.e));
    }

    public final void d(zz zzVar) throws b00 {
        w02.K("Audio mixer already configured.", this.c.equals(zz.e));
        if (!bi1.l(zzVar)) {
            throw new b00("Can not mix to this AudioFormat.", zzVar);
        }
        this.c = zzVar;
        this.d = (500 * zzVar.a) / 1000;
        this.f = 0L;
        LinkedHashMap linkedHashMap = et1.a;
        synchronized (et1.class) {
        }
        this.e = new mu1[]{b(0L), b(this.d)};
        this.g = Math.min(this.i, this.h + this.d);
    }

    public final boolean e() {
        c();
        long j = this.h;
        if (j < this.i) {
            return j >= this.j && this.a.size() == 0;
        }
        return true;
    }

    public final void f(int i, ByteBuffer byteBuffer) {
        ou1 ou1Var = this;
        ou1Var.c();
        if (byteBuffer.hasRemaining()) {
            String str = ao9.a;
            SparseArray sparseArray = ou1Var.a;
            w02.K("Source not found.", sparseArray.indexOfKey(i) >= 0);
            nu1 nu1Var = (nu1) sparseArray.get(i);
            long j = nu1Var.a;
            ew0 ew0Var = nu1Var.c;
            if (j >= ou1Var.g) {
                return;
            }
            long jMin = Math.min(nu1Var.a + (byteBuffer.remaining() / nu1Var.b.d), ou1Var.g);
            if (ew0Var.d) {
                nu1Var.a(jMin, byteBuffer);
                return;
            }
            long j2 = nu1Var.a;
            long j3 = ou1Var.h;
            if (j2 < j3) {
                nu1Var.a(Math.min(jMin, j3), byteBuffer);
                if (nu1Var.a == jMin) {
                    return;
                }
            }
            mu1[] mu1VarArr = ou1Var.e;
            int length = mu1VarArr.length;
            int i2 = 0;
            while (i2 < length) {
                mu1 mu1Var = mu1VarArr[i2];
                long j4 = nu1Var.a;
                long j5 = mu1Var.b;
                ByteBuffer byteBuffer2 = (ByteBuffer) mu1Var.c;
                if (j4 < j5) {
                    byteBuffer2.position(byteBuffer2.position() + (((int) (j4 - mu1Var.a)) * ou1Var.c.d));
                    long jMin2 = Math.min(jMin, mu1Var.b);
                    zz zzVar = ou1Var.c;
                    w02.A(jMin2 >= nu1Var.a);
                    int i3 = (int) (jMin2 - nu1Var.a);
                    zz zzVar2 = nu1Var.b;
                    nu1Var.d.getClass();
                    bi1.D(byteBuffer, zzVar2, byteBuffer2, zzVar, ew0Var, i3, true);
                    nu1Var.a = jMin2;
                    byteBuffer2.reset();
                    if (nu1Var.a == jMin) {
                        return;
                    }
                }
                i2++;
                ou1Var = this;
            }
        }
    }
}
