package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ie0 implements py5, uo9 {
    public long X;
    public long Y;
    public Object Z;
    public Object h0;

    public ie0(long j, int i) {
        w02.L(((ae) this.Z) == null);
        this.X = j;
        this.Y = j + i;
    }

    @Override // defpackage.uo9
    public wo A(long j, wo woVar, wo woVar2, wo woVar3) {
        return ((wo9) this.Z).A(h(j), woVar, woVar2, i(j, woVar, woVar3, woVar2));
    }

    @Override // defpackage.py5
    public long a(en2 en2Var) {
        long j = this.Y;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.Y = -1L;
        return j2;
    }

    @Override // defpackage.uo9
    public boolean b() {
        return true;
    }

    @Override // defpackage.uo9
    public long c(wo woVar, wo woVar2, wo woVar3) {
        return Long.MAX_VALUE;
    }

    public void d(Object obj, Object obj2, v77 v77Var) {
        v77 v77Var2 = (v77) obj2;
        ((jd1) ((yp) this.h0).Y).y((lg5) obj, v77Var2.a, v77Var2.b, v77Var2.c);
    }

    @Override // defpackage.py5
    public ht7 e() {
        byte b = 1;
        w02.L(this.X != -1);
        return new h70(b, this.X, (vq2) this.Z);
    }

    @Override // defpackage.py5
    public void f(long j) {
        long[] jArr = (long[]) ((xd5) this.h0).Y;
        this.Y = jArr[ao9.d(jArr, j, true)];
    }

    public long g() {
        long j = this.Y;
        if (j != -1) {
            return j;
        }
        long j2 = 0;
        for (Map.Entry entry : ((LinkedHashMap) this.Z).entrySet()) {
            j2 += j(entry.getKey(), entry.getValue());
        }
        this.Y = j2;
        return j2;
    }

    public long h(long j) {
        long j2 = this.Y;
        if (j + j2 <= 0) {
            return 0L;
        }
        long j3 = j + j2;
        long j4 = this.X;
        long j5 = j3 / j4;
        return (((ve7) this.h0) == ve7.X || j5 % 2 == 0) ? j3 - (j5 * j4) : ((j5 + 1) * j4) - j3;
    }

    public wo i(long j, wo woVar, wo woVar2, wo woVar3) {
        long j2 = this.Y;
        long j3 = j + j2;
        long j4 = this.X;
        return j3 > j4 ? ((wo9) this.Z).k(j4 - j2, woVar, woVar3, woVar2) : woVar2;
    }

    public long j(Object obj, Object obj2) throws Exception {
        try {
            long j = ((v77) obj2).c;
            if (j >= 0) {
                return j;
            }
            throw new IllegalStateException(("sizeOf(" + obj + ", " + obj2 + ") returned a negative value: " + j).toString());
        } catch (Exception e) {
            this.Y = -1L;
            throw e;
        }
    }

    @Override // defpackage.uo9
    public wo k(long j, wo woVar, wo woVar2, wo woVar3) {
        return ((wo9) this.Z).k(h(j), woVar, woVar2, i(j, woVar, woVar3, woVar2));
    }

    public void l(long j) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.Z;
        while (g() > j) {
            if (linkedHashMap.isEmpty()) {
                if (g() == 0) {
                    return;
                }
                qi0.p("sizeOf() is returning inconsistent values");
                return;
            } else {
                Map.Entry entry = (Map.Entry) i81.I0(linkedHashMap.entrySet());
                Object key = entry.getKey();
                Object value = entry.getValue();
                linkedHashMap.remove(key);
                this.Y = g() - j(key, value);
                d(key, value, null);
            }
        }
    }

    public ie0(String str, byte[] bArr, long j, long j2) {
        this.Z = str;
        this.h0 = bArr;
        this.X = j;
        this.Y = j2;
    }
}
