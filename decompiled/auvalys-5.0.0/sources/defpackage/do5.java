package defpackage;

import android.util.Pair;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.MissingResourceException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class do5 {
    public final so2 a;
    public final aj0 b;
    public final cj4 f;
    public long h;
    public long i;
    public long k;
    public long l;
    public long m;
    public final int g = 400000;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final AtomicBoolean e = new AtomicBoolean(false);
    public boolean j = true;
    public z57 n = z57.a(0L, 0L);
    public long o = 0;

    public do5(so2 so2Var, aj0 aj0Var) {
        this.a = so2Var;
        this.b = aj0Var;
        cj4 cj4Var = new cj4();
        cj4Var.X = ByteBuffer.allocateDirect(0);
        this.f = cj4Var;
    }

    public final void a() throws MissingResourceException, NumberFormatException, IOException {
        if (this.j) {
            d();
            return;
        }
        ByteBuffer byteBufferL = re0.l(this.c, this.b);
        int iRemaining = byteBufferL.remaining();
        long j = iRemaining + 8;
        if (this.l - this.m < j) {
            e(((Long) this.n.Y.d()).longValue() + j, byteBufferL);
            w02.L(this.l - this.m >= j);
        }
        long j2 = this.m;
        so2 so2Var = this.a;
        so2Var.d(j2);
        so2Var.write(byteBufferL);
        long j3 = iRemaining + j2;
        long jLongValue = ((Long) this.n.Y.d()).longValue() - j3;
        w02.L(jLongValue < 2147483647L);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.putInt((int) jLongValue);
        String str = ao9.a;
        byteBufferAllocate.put("free".getBytes(StandardCharsets.UTF_8));
        byteBufferAllocate.flip();
        so2Var.write(byteBufferAllocate);
        this.l = j2;
        f(j2 - this.k);
        this.n = z57.a(Long.valueOf(j2), Long.valueOf(j2 + byteBufferL.limit()));
        so2Var.Y.truncate(j3);
    }

    public final void b() throws MissingResourceException, IOException, NumberFormatException {
        ArrayList arrayList;
        long j;
        int i;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.c;
            if (i2 >= arrayList2.size()) {
                break;
            }
            g((nc9) arrayList2.get(i2));
            i2++;
        }
        int i3 = 0;
        while (true) {
            arrayList = this.d;
            if (i3 >= arrayList.size()) {
                break;
            }
            g((nc9) arrayList.get(i3));
            i3++;
        }
        if (this.e.get()) {
            a();
            if (arrayList.isEmpty()) {
                return;
            }
            byte[] bArr = new byte[8];
            for (int i4 = 7; i4 >= 0; i4--) {
                bArr[i4] = 0;
            }
            w75 w75Var = new w75("auxiliary.tracks.offset", bArr, 0, 78);
            aj0 aj0Var = this.b;
            aj0Var.R(w75Var);
            ByteBuffer byteBufferG = re0.g();
            aj0 aj0Var2 = new aj0((byte) 10);
            aj0Var2.R((co5) aj0Var.h0);
            aj0Var2.R(new w75("auxiliary.tracks.interleaved", new byte[]{1}, 0, 75));
            int size = arrayList.size();
            byte[] bArr2 = new byte[size + 2];
            bArr2[0] = 1;
            bArr2[1] = (byte) size;
            for (int i5 = 0; i5 < size; i5++) {
                nc9 nc9Var = (nc9) arrayList.get(i5);
                int i6 = nc9Var.a.g;
                if (i6 == 1) {
                    i = 0;
                } else if (i6 == 2) {
                    i = 1;
                } else if (i6 == 3) {
                    i = 2;
                } else {
                    if (i6 != 4) {
                        throw new IllegalArgumentException("Unsupported auxiliary track type " + nc9Var.a.g);
                    }
                    i = 3;
                }
                bArr2[i5 + 2] = (byte) i;
            }
            aj0Var2.R(new w75("auxiliary.tracks.map", bArr2, 0, 0));
            ByteBuffer byteBufferL = re0.l(arrayList, aj0Var2);
            long jRemaining = byteBufferL.remaining() + byteBufferG.remaining();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            byteBufferAllocate.putInt(1);
            String str = ao9.a;
            byteBufferAllocate.put("axte".getBytes(StandardCharsets.UTF_8));
            byteBufferAllocate.putLong(jRemaining + 16);
            byteBufferAllocate.flip();
            ByteBuffer byteBufferL2 = dt1.L(byteBufferAllocate, byteBufferG, byteBufferL);
            long jRemaining2 = byteBufferL2.remaining();
            byte[] bArr3 = new byte[8];
            int i7 = 7;
            while (true) {
                j = 255;
                if (i7 < 0) {
                    break;
                }
                bArr3[i7] = (byte) (255 & jRemaining2);
                jRemaining2 >>= 8;
                i7--;
            }
            aj0Var.R(new w75("auxiliary.tracks.length", bArr3, 0, 78));
            a();
            ((HashSet) aj0Var.Z).remove(w75Var);
            so2 so2Var = this.a;
            FileChannel fileChannel = so2Var.Y;
            long size2 = fileChannel.size();
            byte[] bArr4 = new byte[8];
            int i8 = 7;
            while (i8 >= 0) {
                bArr4[i8] = (byte) (size2 & r17);
                size2 >>= 8;
                i8--;
                j = j;
            }
            aj0Var.R(new w75("auxiliary.tracks.offset", bArr4, 0, 78));
            long size3 = fileChannel.size();
            a();
            w02.L(size3 == fileChannel.size());
            so2Var.d(fileChannel.size());
            so2Var.write(byteBufferL2);
        }
    }

    public final void c(long j) throws IOException {
        if (this.j) {
            return;
        }
        long j2 = this.m;
        if (j2 + j >= this.l) {
            e(Math.max(this.l + Math.min(1000000000L, Math.max(500000L, (long) (j2 * 0.2f))) + j, ((Long) this.n.Y.d()).longValue()), re0.l(this.c, this.b));
        }
    }

    public final void d() throws MissingResourceException, NumberFormatException, IOException {
        ByteBuffer byteBufferL = re0.l(this.c, this.b);
        int iRemaining = byteBufferL.remaining();
        long jRemaining = byteBufferL.remaining() + 8;
        long j = this.i;
        long j2 = this.h;
        long j3 = j - j2;
        so2 so2Var = this.a;
        if (jRemaining <= j3) {
            so2Var.d(j2);
            so2Var.write(byteBufferL);
            so2Var.write(dt1.v0("free", ByteBuffer.allocate((int) ((this.i - so2Var.Y.position()) - 8))));
        } else {
            this.j = false;
            long j4 = this.m;
            this.l = j4;
            so2Var.d(j4);
            so2Var.write(byteBufferL);
            this.n = z57.a(Long.valueOf(this.l), Long.valueOf(this.l + iRemaining));
            ByteBuffer byteBufferV0 = dt1.v0("free", ByteBuffer.allocate((int) ((this.i - this.h) - 8)));
            so2Var.d(this.h);
            so2Var.write(byteBufferV0);
        }
        f(this.m - this.k);
    }

    public final void e(long j, ByteBuffer byteBuffer) throws IOException {
        w02.L(j >= ((Long) this.n.Y.d()).longValue());
        w02.L(j >= this.l);
        so2 so2Var = this.a;
        so2Var.d(j);
        so2Var.write(dt1.v0("free", byteBuffer.duplicate()));
        long j2 = 8 + j;
        this.l = j2;
        f(j2 - this.k);
        this.n = z57.a(Long.valueOf(j), Long.valueOf(j + byteBuffer.remaining()));
    }

    public final void f(long j) throws IOException {
        long j2 = this.k + 8;
        so2 so2Var = this.a;
        so2Var.d(j2);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.putLong(j);
        byteBufferAllocate.flip();
        so2Var.write(byteBufferAllocate);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(nc9 nc9Var) throws IOException, NumberFormatException {
        so2 so2Var = this.a;
        FileChannel fileChannel = so2Var.Y;
        ArrayDeque arrayDeque = nc9Var.f;
        int size = arrayDeque.size();
        ArrayDeque arrayDeque2 = nc9Var.e;
        w02.L(size == arrayDeque2.size());
        if (arrayDeque2.isEmpty()) {
            return;
        }
        long jLimit = 0;
        if (!this.e.getAndSet(true)) {
            so2Var.d(0L);
            so2Var.write(re0.g());
            int i = this.g;
            if (i > 0) {
                this.h = fileChannel.position();
                so2Var.write(dt1.v0("free", ByteBuffer.allocate(i)));
                this.i = fileChannel.position();
            }
            this.k = fileChannel.position();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            byteBufferAllocate.putInt(1);
            String str = ao9.a;
            byteBufferAllocate.put("mdat".getBytes(StandardCharsets.UTF_8));
            byteBufferAllocate.putLong(16L);
            byteBufferAllocate.flip();
            so2Var.write(byteBufferAllocate);
            long j = this.k + 16;
            this.m = j;
            if (this.j) {
                j = Long.MAX_VALUE;
            }
            this.l = j;
        }
        while (arrayDeque.iterator().hasNext()) {
            jLimit += ((ByteBuffer) r3.next()).limit();
        }
        c(jLimit);
        nc9Var.c.add(Long.valueOf(this.m));
        nc9Var.d.add(Integer.valueOf(arrayDeque2.size()));
        do {
            vf0 vf0Var = (vf0) arrayDeque2.removeFirst();
            ByteBuffer byteBuffer = (ByteBuffer) arrayDeque.removeFirst();
            jx2 jx2Var = nc9Var.a;
            String str2 = jx2Var.o;
            str2.getClass();
            boolean zEquals = str2.equals("video/dolby-vision");
            cj4 cj4Var = this.f;
            if (zEquals) {
                Pair pairH = re0.h(jx2Var);
                pairH.getClass();
                if (((Integer) pairH.first).intValue() != 10) {
                    t tVar = t.y0;
                    if (byteBuffer.hasRemaining()) {
                        jd7 jd7VarL = sd0.L(byteBuffer);
                        int iRemaining = 0;
                        for (int i2 = 0; i2 < jd7VarL.h0; i2++) {
                            iRemaining += ((ByteBuffer) jd7VarL.get(i2)).remaining() + 4;
                        }
                        w02.A(iRemaining >= 0);
                        if (((ByteBuffer) cj4Var.X).remaining() < iRemaining) {
                            cj4Var.X = ByteBuffer.allocateDirect(Math.max(iRemaining, ((ByteBuffer) cj4Var.X).capacity() * 2));
                        }
                        ByteBuffer byteBufferSlice = ((ByteBuffer) cj4Var.X).slice();
                        ByteBuffer byteBuffer2 = (ByteBuffer) cj4Var.X;
                        byteBuffer2.position(byteBuffer2.position() + iRemaining);
                        byteBufferSlice.limit(iRemaining);
                        for (int i3 = 0; i3 < jd7VarL.h0; i3++) {
                            ByteBuffer byteBuffer3 = (ByteBuffer) jd7VarL.get(i3);
                            byteBufferSlice.putInt(byteBuffer3.remaining());
                            byteBufferSlice.put(byteBuffer3);
                        }
                        byteBufferSlice.rewind();
                        byteBuffer.position(byteBuffer.limit());
                        byteBuffer = byteBufferSlice;
                    }
                    vf0Var = new vf0(vf0Var.a, byteBuffer.remaining(), vf0Var.c);
                }
            } else if (str2.equals("video/avc") || str2.equals("video/hevc")) {
            }
            c(byteBuffer.remaining());
            so2Var.d(this.m);
            this.m += fileChannel.write(byteBuffer);
            ((ByteBuffer) cj4Var.X).clear();
            nc9Var.b.add(vf0Var);
        } while (!arrayDeque2.isEmpty());
        w02.L(this.m <= this.l);
    }

    public final void h(nc9 nc9Var, ByteBuffer byteBuffer, vf0 vf0Var) throws MissingResourceException, IOException, NumberFormatException {
        xx5 xx5Var;
        jx2 jx2Var = nc9Var.a;
        if (Objects.equals(jx2Var.o, "video/av01") && jx2Var.r.isEmpty() && nc9Var.h == null) {
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayListY = n72.Y(byteBufferDuplicate);
            int size = arrayListY.size();
            int i = 0;
            ByteBuffer byteBufferJ0 = null;
            ByteBuffer byteBufferAllocate = null;
            while (i < size) {
                Object obj = arrayListY.get(i);
                i++;
                wx5 wx5Var = (wx5) obj;
                int i2 = wx5Var.a;
                if (i2 == 5) {
                    arrayList.add(eh9.j0(wx5Var));
                } else if (i2 == 1 && byteBufferJ0 == null) {
                    byteBufferJ0 = eh9.j0(wx5Var);
                    byteBufferAllocate = ByteBuffer.allocate(4);
                    byteBufferAllocate.put((byte) -127);
                    try {
                        xx5Var = new xx5(wx5Var);
                    } catch (vx5 unused) {
                        xx5Var = null;
                    }
                    w02.F("No sequence header available.", xx5Var);
                    byteBufferAllocate.put((byte) ((xx5Var.g << 5) | xx5Var.h));
                    byteBufferAllocate.put((byte) ((xx5Var.i > 0 ? 128 : 0) | (xx5Var.l ? 64 : 0) | (xx5Var.m ? 32 : 0) | (xx5Var.n ? 16 : 0) | (xx5Var.o ? 8 : 0) | (xx5Var.p ? 4 : 0) | xx5Var.q));
                    boolean z = xx5Var.j;
                    byteBufferAllocate.put((byte) ((z ? xx5Var.k & 15 : 0) | (z ? 16 : 0)));
                    byteBufferAllocate.flip();
                }
            }
            w02.F("No sequence header available.", byteBufferJ0);
            ByteBuffer byteBufferL = dt1.L(byteBufferJ0, dt1.L((ByteBuffer[]) arrayList.toArray(new ByteBuffer[0])));
            w02.F("csdHeader is null.", byteBufferAllocate);
            nc9Var.h = dt1.L(byteBufferAllocate, byteBufferL).array();
        }
        w02.z("Samples can not be written after writing a sample with MediaCodec.BUFFER_FLAG_END_OF_STREAM flag", nc9Var.i == -9223372036854775807L);
        int i3 = vf0Var.b;
        long j = vf0Var.a;
        int i4 = vf0Var.c;
        if (i3 != 0 && byteBuffer.remaining() != 0) {
            if ((i4 & 1) > 0) {
                nc9Var.g = true;
            }
            if (nc9Var.g || !tj5.j(jx2Var.o)) {
                nc9Var.e.addLast(new vf0(j, byteBuffer.remaining(), i4));
                nc9Var.f.addLast(byteBuffer);
            }
        } else if ((i4 & 4) != 0) {
            nc9Var.i = j;
        }
        g(nc9Var);
        if (this.c.contains(nc9Var) && this.j && j - this.o >= 1000000) {
            d();
            this.o = j;
        }
    }
}
