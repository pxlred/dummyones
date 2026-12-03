package defpackage;

import android.util.SparseArray;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xr5 {
    public static final long t = ao9.L(500);
    public final String a;
    public final sr5 b;
    public final or1 c;
    public final SparseArray d;
    public final jx2 e;
    public boolean f;
    public boolean g;
    public int h;
    public long i;
    public long j;
    public long k;
    public tr5 l;
    public final byte m;
    public boolean n;
    public boolean o;
    public long p;
    public long q;
    public volatile int r;
    public volatile int s;

    /* JADX WARN: Multi-variable type inference failed */
    public xr5(String str, sr5 sr5Var, or1 or1Var, int i, jx2 jx2Var) {
        this.a = str;
        this.b = sr5Var;
        this.c = or1Var;
        boolean z = false;
        w02.A(i == 0 || i == 1);
        this.m = i;
        if ((i == 0 && jx2Var == null) || (i == 1 && jx2Var != null)) {
            z = true;
        }
        w02.z("appendVideoFormat must be present if and only if muxerMode is MUXER_MODE_MUX_PARTIAL.", z);
        this.e = jx2Var;
        this.d = new SparseArray();
        this.h = -2;
        this.p = -9223372036854775807L;
        this.j = Long.MAX_VALUE;
    }

    public static wr5 b(SparseArray sparseArray) {
        if (sparseArray.size() == 0) {
            return null;
        }
        wr5 wr5Var = (wr5) sparseArray.valueAt(0);
        for (int i = 1; i < sparseArray.size(); i++) {
            wr5 wr5Var2 = (wr5) sparseArray.valueAt(i);
            if (wr5Var2.f < wr5Var.f) {
                wr5Var = wr5Var2;
            }
        }
        return wr5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0072 A[EDGE_INSN: B:144:0x0072->B:27:0x0072 BREAK  A[LOOP:0: B:35:0x008b->B:41:0x0097], EDGE_INSN: B:148:0x0072->B:27:0x0072 BREAK  A[LOOP:1: B:43:0x009b->B:48:0x00a7]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(jx2 jx2Var) {
        int i;
        String str = jx2Var.o;
        int iF = tj5.f(str);
        int i2 = 0;
        w02.C(iF == 1 || iF == 2, "Unsupported track format: %s", str);
        if (iF == 2) {
            ix2 ix2VarA = jx2Var.a();
            ix2VarA.z = (jx2Var.A + this.r) % 360;
            jx2Var = new jx2(ix2VarA);
            if (this.m == 1) {
                jx2 jx2Var2 = this.e;
                jx2Var2.getClass();
                boolean zC = jx2Var.c(jx2Var2);
                List list = jx2Var.r;
                List list2 = jx2Var2.r;
                if (!zC) {
                    if (Objects.equals(jx2Var2.o, "video/avc") && Objects.equals(jx2Var.o, "video/avc") && list2.size() == 2 && list.size() == 2 && Arrays.equals((byte[]) list2.get(1), (byte[]) list.get(1))) {
                        byte[] bArr = (byte[]) list2.get(0);
                        byte[] bArr2 = (byte[]) list.get(0);
                        if (7 < bArr.length && bArr.length == bArr2.length) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= bArr.length) {
                                    int i4 = 0;
                                    while (true) {
                                        byte[] bArr3 = oz.u;
                                        if (i4 < 4) {
                                            if (bArr[i4] != bArr3[i4]) {
                                                break;
                                            } else {
                                                i4++;
                                            }
                                        } else if ((bArr[4] & 31) == 7 && bArr[5] != 0) {
                                            if (bArr2[7] < bArr[7]) {
                                                list = list2;
                                            }
                                        }
                                    }
                                } else if (i3 != 7 && bArr[i3] != bArr2[i3]) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                            list = null;
                        }
                    } else {
                        list = null;
                    }
                }
                if (list == null) {
                    throw new vr5("Switching to MUXER_MODE_APPEND will fail.");
                }
                ix2 ix2VarA2 = jx2Var.a();
                ix2VarA2.q = list;
                jx2Var = new jx2(ix2VarA2);
            }
        }
        if (this.m != 2) {
            int i5 = this.s;
            w02.K("The track count should be set before the formats are added.", i5 > 0);
            w02.K("All track formats have already been added.", this.d.size() < i5);
            w02.J(iF, "There is already a track of type %s", !(this.d.indexOfKey(iF) >= 0));
            tr5 tr5VarU = this.l;
            if (tr5VarU == null) {
                tr5VarU = this.b.u(this.a);
                this.l = tr5VarU;
            }
            wr5 wr5Var = new wr5(tr5VarU.r0(jx2Var), jx2Var);
            if (iF == 1 && (i = jx2Var.J) > 0) {
                this.q = ao9.S(i, 1000000L, jx2Var.H, RoundingMode.FLOOR);
            }
            this.d.put(iF, wr5Var);
            ao9.A(iF);
            LinkedHashMap linkedHashMap = et1.a;
            synchronized (et1.class) {
            }
            if (jx2Var.l != null) {
                while (true) {
                    ji5[] ji5VarArr = jx2Var.l.a;
                    if (i2 >= ji5VarArr.length) {
                        break;
                    }
                    this.l.G(ji5VarArr[i2]);
                    i2++;
                }
            }
            if (this.d.size() == i5) {
                this.f = true;
                return;
            }
            return;
        }
        if (iF != 2) {
            if (iF == 1) {
                w02.L(this.d.indexOfKey(1) >= 0);
                jx2 jx2Var3 = ((wr5) this.d.get(1)).a;
                if (!Objects.equals(jx2Var3.o, jx2Var.o)) {
                    throw new vr5("Audio format mismatch - sampleMimeType: " + jx2Var3.o + " != " + jx2Var.o);
                }
                if (jx2Var3.G != jx2Var.G) {
                    throw new vr5("Audio format mismatch - channelCount: " + jx2Var3.G + " != " + jx2Var.G);
                }
                if (jx2Var3.H == jx2Var.H) {
                    if (!jx2Var3.c(jx2Var)) {
                        throw new vr5("Audio format mismatch - initializationData.");
                    }
                    return;
                }
                throw new vr5("Audio format mismatch - sampleRate: " + jx2Var3.H + " != " + jx2Var.H);
            }
            return;
        }
        w02.L(this.d.indexOfKey(2) >= 0);
        jx2 jx2Var4 = ((wr5) this.d.get(2)).a;
        if (!Objects.equals(jx2Var4.o, jx2Var.o)) {
            throw new vr5("Video format mismatch - sampleMimeType: " + jx2Var4.o + " != " + jx2Var.o);
        }
        if (jx2Var4.v != jx2Var.v) {
            throw new vr5("Video format mismatch - width: " + jx2Var4.v + " != " + jx2Var.v);
        }
        if (jx2Var4.w != jx2Var.w) {
            throw new vr5("Video format mismatch - height: " + jx2Var4.w + " != " + jx2Var.w);
        }
        if (jx2Var4.A == jx2Var.A) {
            jx2 jx2Var5 = this.e;
            jx2Var5.getClass();
            if (!jx2Var.c(jx2Var5)) {
                throw new vr5("The initialization data of the newly added track format doesn't match appendVideoFormat.");
            }
            return;
        }
        throw new vr5("Video format mismatch - rotationDegrees: " + jx2Var4.A + " != " + jx2Var.A);
    }

    public final boolean c(String str) {
        return this.b.c(tj5.f(str)).contains(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, ByteBuffer byteBuffer, boolean z, long j) {
        Object[] objArr;
        long j2 = j;
        w02.A(this.d.indexOfKey(i) >= 0);
        wr5 wr5Var = (wr5) this.d.get(i);
        SparseArray sparseArray = this.d;
        if (this.f) {
            if (sparseArray.size() != 1) {
                long j3 = j2 - ((wr5) sparseArray.get(i)).f;
                long j4 = t;
                if (j3 > j4) {
                    wr5 wr5VarB = b(sparseArray);
                    wr5VarB.getClass();
                    if (tj5.f(wr5VarB.a.o) != i) {
                        if (i != this.h) {
                            wr5 wr5VarB2 = b(sparseArray);
                            wr5VarB2.getClass();
                            this.i = wr5VarB2.f;
                        }
                        if (j2 - this.i > j4) {
                            objArr = false;
                        }
                    }
                }
            }
            objArr = true;
        }
        ao9.A(i);
        LinkedHashMap linkedHashMap = et1.a;
        synchronized (et1.class) {
        }
        if (i == 2) {
            if (this.p == -9223372036854775807L) {
                this.p = j2;
            }
        } else if (i == 1) {
            j2 -= this.q;
        }
        if (objArr != true) {
            return false;
        }
        if (wr5Var.e == 0) {
            if (i == 2 && this.d.indexOfKey(1) >= 0 && j2 > 0) {
                w02.L(this.p != -9223372036854775807L);
                r55.p0("MuxerWrapper", "Shifting first video timestamp from " + j2 + " to zero.");
                j2 = 0L;
            }
            wr5Var.c = j2;
        }
        wr5Var.e++;
        wr5Var.d += byteBuffer.remaining();
        wr5Var.f = Math.max(wr5Var.f, j2);
        zd9 zd9Var = (zd9) ((zv1) this.c.Y).j.Y;
        id2 id2Var = zd9Var.z;
        if (id2Var != null) {
            ScheduledFuture scheduledFuture = (ScheduledFuture) id2Var.d;
            scheduledFuture.getClass();
            scheduledFuture.cancel(false);
            id2Var.d = ((ScheduledExecutorService) id2Var.c).schedule(new xx8((dp5) id2Var.b, (byte) 10), id2Var.a, TimeUnit.MILLISECONDS);
        } else {
            w02.L(zd9Var.g == -9223372036854775807L);
        }
        this.l.getClass();
        this.l.R(wr5Var.b, byteBuffer, new vf0(j2, byteBuffer.remaining(), z ? 1 : 0));
        ao9.A(i);
        synchronized (et1.class) {
        }
        this.h = i;
        return true;
    }
}
