package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.util.Log;
import android.view.Surface;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class mz0 {
    public static final int a = v62.B(Runtime.getRuntime().availableProcessors() - 2, 1, 4);
    public static final sw8 b = new sw8(new gs0((byte) 11));
    public static volatile g76 c;

    public static ty0 a(Context context, jz0 jz0Var, long j, long j2, h60 h60Var, t0 t0Var, rz0 rz0Var, kz0 kz0Var) throws Throwable {
        cz0 cz0Var;
        Throwable th;
        long jLongValue;
        long j3;
        f13 r4Var;
        context.getClass();
        cz0 cz0VarE = bi1.E(context, jz0Var);
        try {
            long j4 = cz0VarE.i0;
            Long lValueOf = Long.valueOf(j4);
            if (j4 <= 0) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                try {
                    jLongValue = lValueOf.longValue();
                } catch (Throwable th2) {
                    th = th2;
                    cz0Var = cz0VarE;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        r55.D(cz0Var, th);
                        throw th3;
                    }
                }
            } else {
                jLongValue = 1000 * j;
            }
            if (cz0VarE.d()) {
                try {
                    try {
                        long jNanoTime = System.nanoTime();
                        gx9 gx9VarK = k(context, jz0Var, cz0VarE);
                        kz0Var.c = (System.nanoTime() - jNanoTime) / 1000000;
                        if (gx9VarK != null) {
                            kz0Var.a = "in-process Opus, 12000 Hz mono, own WebM reader";
                            r4Var = new eb((Object) gx9VarK, context, (Object) jz0Var, (byte) 8);
                        } else {
                            kz0Var.a = "in-process Opus, 12000 Hz mono, system extractor";
                            r4Var = new r4(context, jz0Var, (byte) 21);
                        }
                        j3 = jLongValue;
                        try {
                            ty0 ty0VarB = b(r4Var, j3, j2, h60Var, t0Var, rz0Var, kz0Var, false);
                            r55.D(cz0VarE, null);
                            return ty0VarB;
                        } catch (Exception e) {
                            e = e;
                            Log.w("AuvalysChord", "in-process Opus decoding failed, using the platform decoder", e);
                            kz0Var.a = "platform decoder (" + cz0VarE.h0 + ")";
                            kz0Var.b = 1;
                            kz0Var.d = 0L;
                            kz0Var.e = 0L;
                            long j5 = j3;
                            cz0Var = cz0VarE;
                            ty0 ty0VarE = e(cz0Var, j5, j2, h60Var, t0Var, rz0Var, kz0Var);
                            r55.D(cz0Var, null);
                            return ty0VarE;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        j3 = jLongValue;
                    }
                } catch (CancellationException e3) {
                    throw e3;
                }
            } else {
                j3 = jLongValue;
            }
            kz0Var.a = "platform decoder (" + cz0VarE.h0 + ")";
            kz0Var.b = 1;
            kz0Var.d = 0L;
            kz0Var.e = 0L;
            long j52 = j3;
            cz0Var = cz0VarE;
            try {
                ty0 ty0VarE2 = e(cz0Var, j52, j2, h60Var, t0Var, rz0Var, kz0Var);
                r55.D(cz0Var, null);
                return ty0VarE2;
            } catch (Throwable th4) {
                th = th4;
                th = th;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            cz0Var = cz0VarE;
        }
    }

    public static ty0 b(final f13 f13Var, long j, long j2, h13 h13Var, h13 h13Var2, final f13 f13Var2, kz0 kz0Var, boolean z) throws Throwable {
        CountDownLatch countDownLatch;
        long j3;
        AtomicBoolean atomicBoolean;
        kz0 kz0Var2;
        AtomicBoolean atomicBoolean2;
        CountDownLatch countDownLatch2;
        TimeUnit timeUnit;
        ReentrantLock reentrantLock;
        long jNanoTime;
        ty0 ty0VarA;
        CountDownLatch countDownLatch3;
        TimeUnit timeUnit2;
        Object tg7Var;
        long jNanoTime2 = System.nanoTime();
        long jC = v62.C(j, 0L, 1200000000L);
        if (jC <= 0) {
            ju1.q("length unknown");
            return null;
        }
        int i = (int) ((jC + 9999999) / 10000000);
        int i2 = i < 1 ? 1 : i;
        ps3 ps3VarH = h(j, j2);
        if (z && ps3VarH.isEmpty()) {
            ju1.q("no quick look for this song");
            return null;
        }
        List listS1 = i81.s1(ps3VarH);
        if (!z) {
            ps3 ps3VarN0 = v62.n0(0, i2);
            ArrayList arrayList = new ArrayList();
            Iterator it = ps3VarN0.iterator();
            while (true) {
                os3 os3Var = (os3) it;
                if (!os3Var.Z) {
                    break;
                }
                Object next = os3Var.next();
                int iIntValue = ((Number) next).intValue();
                int i3 = ps3VarH.X;
                if (iIntValue > ps3VarH.Y || i3 > iIntValue) {
                    arrayList.add(next);
                }
            }
            listS1 = i81.b1(listS1, arrayList);
        }
        final List list = listS1;
        int size = list.size();
        int i4 = a;
        if (i4 <= size) {
            size = i4;
        }
        kz0Var.b = size;
        final fz0[] fz0VarArr = new fz0[i2];
        ReentrantLock reentrantLock2 = new ReentrantLock();
        final Condition conditionNewCondition = reentrantLock2.newCondition();
        final ad7 ad7Var = new ad7();
        final AtomicInteger atomicInteger = new AtomicInteger();
        final AtomicInteger atomicInteger2 = new AtomicInteger();
        AtomicBoolean atomicBoolean3 = new AtomicBoolean(false);
        final AtomicLong atomicLong = new AtomicLong();
        final AtomicLong atomicLong2 = new AtomicLong();
        final CountDownLatch countDownLatch4 = new CountDownLatch(size);
        int i5 = 0;
        while (i5 < size) {
            Object value = b.getValue();
            value.getClass();
            final ReentrantLock reentrantLock3 = reentrantLock2;
            final int i6 = i2;
            final AtomicBoolean atomicBoolean4 = atomicBoolean3;
            ((ExecutorService) value).execute(new Runnable() { // from class: wy0
                /* JADX WARN: Removed duplicated region for block: B:54:0x00e7 A[Catch: all -> 0x00ea, TryCatch #7 {all -> 0x00ea, blocks: (B:52:0x00e3, B:54:0x00e7, B:57:0x00ec), top: B:73:0x00e3, outer: #5 }] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    CountDownLatch countDownLatch5;
                    Throwable th;
                    List list2;
                    long j4;
                    f13 f13Var3 = f13Var;
                    AtomicBoolean atomicBoolean5 = atomicBoolean4;
                    ReentrantLock reentrantLock4 = reentrantLock3;
                    CountDownLatch countDownLatch6 = countDownLatch4;
                    AtomicInteger atomicInteger3 = atomicInteger2;
                    List list3 = list;
                    AtomicInteger atomicInteger4 = atomicInteger;
                    AtomicLong atomicLong3 = atomicLong;
                    AtomicLong atomicLong4 = atomicLong2;
                    f13 f13Var4 = f13Var2;
                    fz0[] fz0VarArr2 = fz0VarArr;
                    Condition condition = conditionNewCondition;
                    ad7 ad7Var2 = ad7Var;
                    try {
                        try {
                            AutoCloseable autoCloseable = (AutoCloseable) f13Var3.a();
                            try {
                                try {
                                    dz0 dz0Var = new dz0((ez0) autoCloseable);
                                    while (!atomicBoolean5.get()) {
                                        int andIncrement = atomicInteger3.getAndIncrement();
                                        ReentrantLock reentrantLock5 = reentrantLock4;
                                        try {
                                            if (andIncrement >= list3.size()) {
                                                break;
                                            }
                                            int iIntValue2 = ((Number) list3.get(andIncrement)).intValue();
                                            CountDownLatch countDownLatch7 = countDownLatch6;
                                            AtomicInteger atomicInteger5 = atomicInteger3;
                                            long j5 = iIntValue2 * 10000000;
                                            int i7 = i6 - 1;
                                            if (iIntValue2 == i7) {
                                                j4 = 1200000000;
                                                list2 = list3;
                                            } else {
                                                list2 = list3;
                                                j4 = 10000000 * (iIntValue2 + 1);
                                            }
                                            try {
                                                long j6 = j4;
                                                dz0 dz0Var2 = dz0Var;
                                                fz0 fz0VarA = dz0Var2.a(j5, j6, iIntValue2 == i7, new r4(atomicBoolean5, f13Var4, (byte) 20));
                                                atomicInteger4.incrementAndGet();
                                                reentrantLock5.lock();
                                                try {
                                                    fz0VarArr2[iIntValue2] = fz0VarA;
                                                    condition.signalAll();
                                                    reentrantLock5.unlock();
                                                    dz0Var = dz0Var2;
                                                    countDownLatch6 = countDownLatch7;
                                                    reentrantLock4 = reentrantLock5;
                                                    atomicInteger3 = atomicInteger5;
                                                    list3 = list2;
                                                } catch (Throwable th2) {
                                                    reentrantLock5.unlock();
                                                    throw th2;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                th = th;
                                                try {
                                                    throw th;
                                                } catch (Throwable th4) {
                                                    r55.D(autoCloseable, th);
                                                    throw th4;
                                                }
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            th = th;
                                            throw th;
                                        }
                                    }
                                    countDownLatch5 = countDownLatch6;
                                    dz0 dz0Var3 = dz0Var;
                                    atomicLong3.addAndGet(dz0Var3.d);
                                    atomicLong4.addAndGet(dz0Var3.e);
                                    r55.D(autoCloseable, null);
                                } catch (Throwable th6) {
                                    th = th6;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                            }
                        } catch (CancellationException unused) {
                        } catch (Throwable th8) {
                            th = th8;
                            try {
                                atomicBoolean5.set(true);
                                reentrantLock4.lock();
                                try {
                                    if (ad7Var2.X == null) {
                                        ad7Var2.X = th;
                                    }
                                    condition.signalAll();
                                    reentrantLock4.unlock();
                                } finally {
                                    reentrantLock4.unlock();
                                }
                            } finally {
                                countDownLatch5.countDown();
                            }
                        }
                    } catch (CancellationException unused2) {
                        countDownLatch5 = countDownLatch6;
                    } catch (Throwable th9) {
                        th = th9;
                        countDownLatch5 = countDownLatch6;
                        atomicBoolean5.set(true);
                        reentrantLock4.lock();
                        if (ad7Var2.X == null) {
                        }
                        condition.signalAll();
                        reentrantLock4.unlock();
                    }
                }
            });
            i5++;
            reentrantLock2 = reentrantLock3;
            atomicBoolean3 = atomicBoolean4;
        }
        AtomicBoolean atomicBoolean5 = atomicBoolean3;
        ReentrantLock reentrantLock4 = reentrantLock2;
        xc7 xc7Var = new xc7();
        xc7Var.X = -1.0f;
        zc7 zc7Var = new zc7();
        TimeUnit timeUnit3 = TimeUnit.SECONDS;
        if (z) {
            kz0Var2 = kz0Var;
            try {
                ty0VarA = c(ps3VarH, kz0Var2, jNanoTime2, z, reentrantLock4, atomicInteger, i2, xc7Var, h13Var2, zc7Var, fz0VarArr, ad7Var, f13Var2, conditionNewCondition);
                atomicBoolean5.set(true);
                countDownLatch3 = countDownLatch4;
                timeUnit2 = timeUnit3;
                countDownLatch3.await(5L, timeUnit2);
                kz0Var2.d = atomicLong.get() / 1000000;
                kz0Var2.e = atomicLong2.get() / 1000000;
                return ty0VarA;
            } catch (Throwable th) {
                th = th;
                atomicBoolean = atomicBoolean5;
                countDownLatch = countDownLatch4;
                timeUnit3 = timeUnit3;
                j3 = 5;
                atomicBoolean.set(true);
                countDownLatch.await(j3, timeUnit3);
                kz0Var2.d = atomicLong.get() / 1000000;
                kz0Var2.e = atomicLong2.get() / 1000000;
                throw th;
            }
        }
        countDownLatch = countDownLatch4;
        j3 = 5;
        atomicBoolean = atomicBoolean5;
        kz0Var2 = kz0Var;
        try {
            if (ps3VarH.isEmpty()) {
                atomicBoolean2 = atomicBoolean;
                countDownLatch2 = countDownLatch;
                timeUnit = timeUnit3;
                reentrantLock = reentrantLock4;
                jNanoTime = 0;
            } else {
                atomicBoolean2 = atomicBoolean;
                countDownLatch2 = countDownLatch;
                timeUnit = timeUnit3;
                reentrantLock = reentrantLock4;
                try {
                    try {
                        tg7Var = c(ps3VarH, kz0Var2, jNanoTime2, z, reentrantLock, atomicInteger, i2, xc7Var, h13Var2, zc7Var, fz0VarArr, ad7Var, f13Var2, conditionNewCondition);
                    } catch (Throwable th2) {
                        atomicInteger = atomicInteger;
                        tg7Var = new tg7(th2);
                    }
                    if (!(tg7Var instanceof tg7)) {
                        h13Var.b(tg7Var);
                    }
                    Throwable thA = ug7.a(tg7Var);
                    if (thA != null) {
                        if (thA instanceof CancellationException) {
                            throw thA;
                        }
                        if (ad7Var.X == null) {
                            Log.w("AuvalysChord", "quick look failed", thA);
                        }
                    }
                    jNanoTime = 0;
                    zc7Var.X = 0L;
                } catch (Throwable th3) {
                    th = th3;
                    atomicBoolean = atomicBoolean2;
                    countDownLatch = countDownLatch2;
                    timeUnit3 = timeUnit;
                    j3 = 5;
                    atomicBoolean.set(true);
                    countDownLatch.await(j3, timeUnit3);
                    kz0Var2.d = atomicLong.get() / 1000000;
                    kz0Var2.e = atomicLong2.get() / 1000000;
                    throw th;
                }
            }
            uy0 uy0Var = new uy0(12000, jNanoTime);
            int i7 = 0;
            while (i7 < i2) {
                int i8 = i7;
                AtomicInteger atomicInteger3 = atomicInteger;
                fz0 fz0VarD = d(reentrantLock, atomicInteger3, i2, xc7Var, h13Var2, zc7Var, fz0VarArr, ad7Var, f13Var2, conditionNewCondition, i8, false);
                atomicInteger = atomicInteger3;
                long jNanoTime3 = System.nanoTime();
                uy0Var.D(fz0VarD.b, fz0VarD.a);
                jNanoTime = (System.nanoTime() - jNanoTime3) + jNanoTime;
                i7 = i8 + 1;
            }
            vn2 vn2Var = (vn2) uy0Var.Y;
            if (vn2Var.f / vn2Var.a <= 0.0d) {
                atomicBoolean = atomicBoolean2;
                countDownLatch = countDownLatch2;
                timeUnit3 = timeUnit;
                j3 = 5;
                throw new IOException("nothing decoded");
            }
            h13Var2.b(Float.valueOf(1.0f));
            long jNanoTime4 = System.nanoTime();
            ty0VarA = uy0Var.A(false);
            kz0Var2.k = (System.nanoTime() - jNanoTime4) / 1000000;
            kz0Var2.j = jNanoTime / 1000000;
            kz0Var2.i = zc7Var.X / 1000000;
            atomicBoolean2.set(true);
            countDownLatch3 = countDownLatch2;
            timeUnit2 = timeUnit;
            countDownLatch3.await(5L, timeUnit2);
            kz0Var2.d = atomicLong.get() / 1000000;
            kz0Var2.e = atomicLong2.get() / 1000000;
            return ty0VarA;
        } catch (Throwable th4) {
            th = th4;
        }
        atomicBoolean.set(true);
        countDownLatch.await(j3, timeUnit3);
        kz0Var2.d = atomicLong.get() / 1000000;
        kz0Var2.e = atomicLong2.get() / 1000000;
        throw th;
    }

    public static final ty0 c(ps3 ps3Var, kz0 kz0Var, long j, boolean z, ReentrantLock reentrantLock, AtomicInteger atomicInteger, int i, xc7 xc7Var, h13 h13Var, zc7 zc7Var, fz0[] fz0VarArr, ad7 ad7Var, f13 f13Var, Condition condition) {
        ArrayList arrayList = new ArrayList(j81.r0(ps3Var, 10));
        Iterator it = ps3Var.iterator();
        while (true) {
            os3 os3Var = (os3) it;
            if (!os3Var.Z) {
                break;
            }
            arrayList.add(d(reentrantLock, atomicInteger, i, xc7Var, h13Var, zc7Var, fz0VarArr, ad7Var, f13Var, condition, os3Var.nextInt(), !z));
        }
        kz0Var.f = (System.nanoTime() - j) / 1000000;
        long jNanoTime = System.nanoTime();
        uy0 uy0Var = new uy0(12000, (ps3Var.X * 10000000) / 1000);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            fz0 fz0Var = (fz0) obj;
            uy0Var.D(fz0Var.b, fz0Var.a);
        }
        long jNanoTime2 = System.nanoTime();
        ty0 ty0VarA = uy0Var.A(true);
        kz0Var.g = (jNanoTime2 - jNanoTime) / 1000000;
        kz0Var.h = (System.nanoTime() - jNanoTime2) / 1000000;
        return ty0VarA;
    }

    public static final fz0 d(ReentrantLock reentrantLock, AtomicInteger atomicInteger, int i, xc7 xc7Var, h13 h13Var, zc7 zc7Var, fz0[] fz0VarArr, ad7 ad7Var, f13 f13Var, Condition condition, int i2, boolean z) {
        long jNanoTime = System.nanoTime();
        while (true) {
            try {
                reentrantLock.lock();
                try {
                    fz0 fz0Var = fz0VarArr[i2];
                    if (fz0Var != null) {
                        if (!z) {
                            fz0VarArr[i2] = null;
                        }
                        reentrantLock.unlock();
                        zc7Var.X = (System.nanoTime() - jNanoTime) + zc7Var.X;
                        return fz0Var;
                    }
                    Throwable th = (Throwable) ad7Var.X;
                    if (th != null) {
                        throw th;
                    }
                    if (((Boolean) f13Var.a()).booleanValue()) {
                        throw new CancellationException("chord analysis cancelled");
                    }
                    condition.await(50L, TimeUnit.MILLISECONDS);
                    reentrantLock.unlock();
                    float f = atomicInteger.get() / i;
                    if (f - xc7Var.X >= 0.01f) {
                        xc7Var.X = f;
                        h13Var.b(Float.valueOf(v62.A(f, 0.0f, 1.0f)));
                    }
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            } catch (Throwable th3) {
                zc7Var.X = (System.nanoTime() - jNanoTime) + zc7Var.X;
                throw th3;
            }
        }
    }

    public static ty0 e(cz0 cz0Var, long j, long j2, h60 h60Var, t0 t0Var, rz0 rz0Var, kz0 kz0Var) throws Throwable {
        Object tg7Var;
        if (j2 >= 0 && j > 90000000) {
            long j3 = j - 30000000;
            long jC = v62.C((j2 * 1000) - 5000000, 0L, j3 < 0 ? 0L : j3);
            try {
                h60Var.b(f(cz0Var, rz0Var, kz0Var, jC, jC + 30000000, jC / 1000, null, true));
                tg7Var = dj9.a;
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            Throwable thA = ug7.a(tg7Var);
            if (thA != null) {
                if (thA instanceof CancellationException) {
                    throw thA;
                }
                Log.w("AuvalysChord", "quick look failed", thA);
            }
        }
        xc7 xc7Var = new xc7();
        xc7Var.X = -1.0f;
        ty0 ty0VarF = f(cz0Var, rz0Var, kz0Var, 0L, 1200000000L, 0L, new j60(j, (Object) xc7Var, (Object) t0Var, (byte) 1), false);
        t0Var.b(Float.valueOf(1.0f));
        return ty0VarF;
    }

    /* JADX WARN: Finally extract failed */
    public static final ty0 f(cz0 cz0Var, rz0 rz0Var, kz0 kz0Var, long j, long j2, long j3, j60 j60Var, boolean z) throws IOException {
        long j4;
        MediaExtractor mediaExtractor;
        j60 j60Var2 = j60Var;
        long jNanoTime = System.nanoTime();
        MediaExtractor mediaExtractor2 = cz0Var.X;
        MediaFormat mediaFormat = cz0Var.Z;
        boolean z2 = false;
        mediaExtractor2.seekTo(j, 0);
        String string = mediaFormat.getString("mime");
        string.getClass();
        MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(string);
        mediaCodecCreateDecoderByType.getClass();
        uy0 uy0Var = null;
        try {
            mediaCodecCreateDecoderByType.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
            mediaCodecCreateDecoderByType.start();
            char c2 = 2;
            int iG = g(mediaFormat, "channel-count", 2);
            int iG2 = g(mediaFormat, "sample-rate", 44100);
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            long j5 = 0;
            int i = iG;
            boolean z3 = false;
            boolean z4 = false;
            long jNanoTime2 = 0;
            float[] fArr = new float[8192];
            boolean z5 = false;
            while (!z3) {
                if (((Boolean) rz0Var.a()).booleanValue()) {
                    throw new CancellationException("chord analysis cancelled");
                }
                boolean z6 = z5;
                boolean z7 = z2;
                while (!z6) {
                    int iDequeueInputBuffer = mediaCodecCreateDecoderByType.dequeueInputBuffer(j5);
                    if (iDequeueInputBuffer < 0) {
                        break;
                    }
                    ByteBuffer inputBuffer = mediaCodecCreateDecoderByType.getInputBuffer(iDequeueInputBuffer);
                    inputBuffer.getClass();
                    int sampleData = mediaExtractor2.readSampleData(inputBuffer, 0);
                    MediaCodec.BufferInfo bufferInfo2 = bufferInfo;
                    long sampleTime = mediaExtractor2.getSampleTime();
                    if (sampleData < 0 || sampleTime > j2) {
                        mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                        bufferInfo = bufferInfo2;
                        j5 = 0;
                        c2 = 2;
                        z7 = true;
                        z6 = true;
                    } else {
                        mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, sampleTime, 0);
                        mediaExtractor2.advance();
                        if (j60Var2 != null) {
                            j60Var2.b(Long.valueOf(sampleTime));
                        }
                        bufferInfo = bufferInfo2;
                        j5 = 0;
                        c2 = 2;
                        z7 = true;
                    }
                }
                long j6 = j5;
                MediaCodec.BufferInfo bufferInfo3 = bufferInfo;
                int iG3 = i;
                float[] fArr2 = fArr;
                while (true) {
                    int iDequeueOutputBuffer = mediaCodecCreateDecoderByType.dequeueOutputBuffer(bufferInfo3, z7 ? j6 : 2000L);
                    if (iDequeueOutputBuffer == -1) {
                        j60Var2 = j60Var;
                        bufferInfo = bufferInfo3;
                        jNanoTime = jNanoTime;
                        z5 = z6;
                        mediaExtractor2 = mediaExtractor2;
                        z2 = false;
                        i = iG3;
                        fArr = fArr2;
                        j5 = j6;
                        c2 = 2;
                        break;
                    }
                    if (iDequeueOutputBuffer == -2) {
                        MediaFormat outputFormat = mediaCodecCreateDecoderByType.getOutputFormat();
                        outputFormat.getClass();
                        iG3 = g(outputFormat, "channel-count", iG3);
                        iG2 = g(outputFormat, "sample-rate", iG2);
                        z4 = g(outputFormat, "pcm-encoding", 2) == 4;
                    } else if (iDequeueOutputBuffer >= 0) {
                        ByteBuffer outputBuffer = mediaCodecCreateDecoderByType.getOutputBuffer(iDequeueOutputBuffer);
                        if (outputBuffer == null || bufferInfo3.size <= 0) {
                            j4 = jNanoTime;
                            mediaExtractor = mediaExtractor2;
                        } else {
                            outputBuffer.position(bufferInfo3.offset);
                            outputBuffer.limit(bufferInfo3.offset + bufferInfo3.size);
                            outputBuffer.order(ByteOrder.nativeOrder());
                            int i2 = iG3 >= 1 ? iG3 : 1;
                            j4 = jNanoTime;
                            int i3 = (bufferInfo3.size / (z4 ? 4 : 2)) / i2;
                            if (fArr2.length < i3) {
                                fArr2 = new float[i3];
                            }
                            if (z4) {
                                FloatBuffer floatBufferAsFloatBuffer = outputBuffer.asFloatBuffer();
                                int i4 = 0;
                                while (i4 < i3) {
                                    float f = 0.0f;
                                    FloatBuffer floatBuffer = floatBufferAsFloatBuffer;
                                    for (int i5 = 0; i5 < i2; i5++) {
                                        f += floatBuffer.get();
                                    }
                                    fArr2[i4] = f / i2;
                                    i4++;
                                    floatBufferAsFloatBuffer = floatBuffer;
                                }
                            } else {
                                ShortBuffer shortBufferAsShortBuffer = outputBuffer.asShortBuffer();
                                float f2 = 1.0f / (i2 * 32768.0f);
                                int i6 = 0;
                                while (i6 < i3) {
                                    ShortBuffer shortBuffer = shortBufferAsShortBuffer;
                                    MediaExtractor mediaExtractor3 = mediaExtractor2;
                                    int i7 = 0;
                                    for (int i8 = 0; i8 < i2; i8++) {
                                        i7 += shortBuffer.get();
                                    }
                                    fArr2[i6] = i7 * f2;
                                    i6++;
                                    shortBufferAsShortBuffer = shortBuffer;
                                    mediaExtractor2 = mediaExtractor3;
                                }
                            }
                            mediaExtractor = mediaExtractor2;
                            if (uy0Var == null) {
                                uy0Var = new uy0(iG2, j3);
                            }
                            uy0 uy0Var2 = uy0Var;
                            long jNanoTime3 = System.nanoTime();
                            uy0Var.D(i3, fArr2);
                            uy0Var = uy0Var2;
                            jNanoTime2 = (System.nanoTime() - jNanoTime3) + jNanoTime2;
                        }
                        mediaCodecCreateDecoderByType.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        if ((bufferInfo3.flags & 4) != 0) {
                            bufferInfo = bufferInfo3;
                            jNanoTime = j4;
                            z5 = z6;
                            mediaExtractor2 = mediaExtractor;
                            z3 = true;
                            z2 = false;
                            i = iG3;
                            fArr = fArr2;
                            j5 = j6;
                            c2 = 2;
                            j60Var2 = j60Var;
                            break;
                        }
                        jNanoTime = j4;
                        mediaExtractor2 = mediaExtractor;
                        z7 = true;
                    } else {
                        jNanoTime = jNanoTime;
                        mediaExtractor2 = mediaExtractor2;
                    }
                }
            }
            long j7 = jNanoTime;
            try {
                mediaCodecCreateDecoderByType.stop();
            } catch (Throwable unused) {
            }
            try {
                mediaCodecCreateDecoderByType.release();
            } catch (Throwable unused2) {
            }
            if (uy0Var == null) {
                ju1.q("nothing decoded");
                return null;
            }
            long jNanoTime4 = System.nanoTime();
            ty0 ty0VarA = uy0Var.A(z);
            long jNanoTime5 = (System.nanoTime() - jNanoTime4) / 1000000;
            long j8 = ((jNanoTime4 - j7) - jNanoTime2) / 1000000;
            kz0Var.e += j8;
            if (z) {
                kz0Var.f = j8;
                kz0Var.g = jNanoTime2 / 1000000;
                kz0Var.h = jNanoTime5;
            } else {
                kz0Var.i = j8;
                kz0Var.j = jNanoTime2 / 1000000;
                kz0Var.k = jNanoTime5;
            }
            return ty0VarA;
        } catch (Throwable th) {
            try {
                mediaCodecCreateDecoderByType.stop();
            } catch (Throwable unused3) {
            }
            try {
                mediaCodecCreateDecoderByType.release();
                throw th;
            } catch (Throwable unused4) {
                throw th;
            }
        }
    }

    public static int g(MediaFormat mediaFormat, String str, int i) {
        Object tg7Var;
        if (!mediaFormat.containsKey(str)) {
            return i;
        }
        try {
            tg7Var = Integer.valueOf(mediaFormat.getInteger(str));
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Object objValueOf = Integer.valueOf(i);
        if (tg7Var instanceof tg7) {
            tg7Var = objValueOf;
        }
        return ((Number) tg7Var).intValue();
    }

    public static ps3 h(long j, long j2) {
        int iC = (int) ((v62.C(j, 0L, 1200000000L) + 9999999) / 10000000);
        if (j2 < 0 || j <= 90000000 || iC <= 3) {
            return ps3.h0;
        }
        long j3 = (j2 * 1000) - 5000000;
        int i = (int) ((j3 >= 0 ? j3 : 0L) / 10000000);
        int i2 = iC - 3;
        if (i > i2) {
            i = i2;
        }
        return v62.n0(i, i + 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ty0 i(Context context, String str, long j, long j2, rz0 rz0Var, kz0 kz0Var, boolean z) {
        gx9 gx9VarC;
        ty0 ty0Var;
        gx9 gx9Var;
        long j3;
        context.getClass();
        str.getClass();
        qb8 qb8Var = qb8.a;
        if (qb8.e() && j2 >= 0) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            b58 b58VarD = qb8Var.d(applicationContext);
            String strF = qb8.f(str);
            long jA = fj1.a(b58VarD.g(strF));
            long jE = b58VarD.e(0L, jA > 0 ? jA : -1L, strF);
            if (jE < 65536) {
                j(z, str, jA, jE, "too little held");
                return null;
            }
            g76 g76Var = c;
            if (g76Var == null || !tt3.o0(g76Var.X, str) || jE >= ((Number) g76Var.Y).longValue() + 131072) {
                c = new g76(str, Long.valueOf(jE));
                zy0 zy0Var = new zy0(context, str, jE);
                try {
                    dx9 dx9Var = new dx9(new ex9(jE, new vl1(zy0Var, (byte) 7)));
                    try {
                        gx9VarC = dx9Var.b();
                    } catch (fx9 unused) {
                        gx9VarC = null;
                    } catch (EOFException unused2) {
                        gx9VarC = dx9Var.c(jE);
                    }
                    zy0Var.close();
                    if (gx9VarC != null) {
                        byte[] bArr = gx9VarC.a;
                        if (bArr == null || bArr.length < 19) {
                            gx9Var = null;
                            j3 = 0;
                        } else {
                            gx9 gx9Var2 = null;
                            j3 = 0;
                            gx9Var = gx9Var2;
                            if (new String(bArr, 0, 8, cx0.b).equals("OpusHead")) {
                                int i = bArr[9] & 255;
                                int i2 = bArr[18] & 255;
                                gx9Var = gx9Var2;
                                if (1 <= i) {
                                    ty0Var = gx9Var2;
                                    gx9Var = gx9Var2;
                                    gx9Var = gx9Var2;
                                    if (i >= 3 || i2 != 0) {
                                    }
                                    if (gx9VarC != null) {
                                        long j4 = gx9VarC.b;
                                        Long lValueOf = Long.valueOf(j4);
                                        if (j4 <= j3) {
                                            lValueOf = ty0Var;
                                        }
                                        long jLongValue = lValueOf != null ? lValueOf.longValue() : j * 1000;
                                        if (h(jLongValue, j2).isEmpty()) {
                                            j(z, str, jA, jE, "short song");
                                            return ty0Var;
                                        }
                                        long jMin = Math.min((r14.Y + 1) * 10000000, jLongValue) - 1000000;
                                        int length = gx9VarC.c.length - 1;
                                        long[] jArr = gx9VarC.e;
                                        if (jArr[length] < jMin) {
                                            j(z, str, jA, jE, u06.q(um2.m(jArr[r1.length - 1] / 1000, "the part is not there yet (", " of "), jMin, " ms)"));
                                            return ty0Var;
                                        }
                                        kz0Var.a = u06.q(um2.m(jE, "in-process Opus, 12000 Hz mono, own WebM reader, while the song loads (", " of "), jA, " bytes)");
                                        return b(new vy0(context, str, jE, gx9VarC), jLongValue, j2, new qg0((byte) 24), new qg0((byte) 25), rz0Var, kz0Var, true);
                                    }
                                }
                            }
                        }
                        gx9VarC = gx9Var;
                        ty0Var = gx9Var;
                        if (gx9VarC != null) {
                        }
                    } else {
                        ty0Var = 0;
                    }
                    j(z, str, jA, jE, "not Opus in WebM");
                    return ty0Var;
                } finally {
                }
            }
        }
        return null;
    }

    public static final void j(boolean z, String str, long j, long j2, String str2) {
        if (z) {
            StringBuilder sbO = um2.o("no quick look while ", str, " loads yet: ", str2, " (length ");
            sbO.append(j);
            Log.i("AuvalysChord", u06.r(sbO, ", held from the start ", j2, ")"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034 A[Catch: all -> 0x003a, TRY_ENTER, TryCatch #6 {all -> 0x003a, blocks: (B:11:0x002c, B:14:0x0034, B:17:0x003e, B:20:0x0043, B:10:0x0026, B:5:0x000c, B:6:0x001e), top: B:86:0x000c, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static gx9 k(Context context, jz0 jz0Var, cz0 cz0Var) {
        Object objB;
        Throwable thA;
        gx9 gx9Var;
        yy0 yy0VarZ = sg0.Z(context, jz0Var);
        Throwable th = null;
        if (yy0VarZ != null) {
            try {
                try {
                    try {
                        objB = new dx9(new ex9(yy0VarZ.X, new vl1(yy0VarZ, (byte) 6))).b();
                    } catch (fx9 | EOFException unused) {
                        objB = null;
                    }
                } finally {
                    thA = ug7.a(objB);
                    if (thA != null) {
                    }
                    if (objB instanceof tg7) {
                    }
                    gx9Var = (gx9) objB;
                    r55.D(yy0VarZ, null);
                    if (gx9Var != null) {
                    }
                }
                thA = ug7.a(objB);
                if (thA != null) {
                    Log.w("AuvalysChord", "reading the WebM container failed", thA);
                }
                if (objB instanceof tg7) {
                    objB = null;
                }
                gx9Var = (gx9) objB;
                r55.D(yy0VarZ, null);
                if (gx9Var != null) {
                    byte[] bArr = gx9Var.a;
                    if (bArr == null || bArr.length < 19 || !new String(bArr, 0, 8, cx0.b).equals("OpusHead")) {
                        gx9Var = null;
                        if (gx9Var != null) {
                            az0 az0Var = new az0(cz0Var, false);
                            try {
                                yy0 yy0VarZ2 = sg0.Z(context, jz0Var);
                                if (yy0VarZ2 == null) {
                                    r55.D(az0Var, null);
                                    return null;
                                }
                                lz0 lz0Var = new lz0(gx9Var, yy0VarZ2);
                                try {
                                    byte[] bArr2 = new byte[65536];
                                    byte[] bArr3 = new byte[65536];
                                    int iMin = Math.min(48, gx9Var.c.length);
                                    int i = 0;
                                    while (i < iMin) {
                                        int iQ0 = az0Var.q0(bArr2);
                                        int iQ02 = lz0Var.q0(bArr3);
                                        if (iQ0 == iQ02 && az0Var.h0 == lz0Var.h0 && Arrays.equals(Arrays.copyOf(bArr2, Math.max(iQ0, 0)), Arrays.copyOf(bArr3, Math.max(iQ02, 0)))) {
                                            i++;
                                            th = null;
                                        }
                                        Log.w("AuvalysChord", "own WebM reader differs from the system extractor at packet " + i + " (" + lz0Var.h0 + " us, " + iQ02 + " bytes; system " + az0Var.h0 + " us, " + iQ0 + " bytes)");
                                        r55.D(lz0Var, null);
                                        r55.D(az0Var, null);
                                        return null;
                                    }
                                    Throwable th2 = th;
                                    r55.D(lz0Var, th2);
                                    r55.D(az0Var, th2);
                                    return gx9Var;
                                } finally {
                                }
                            } finally {
                            }
                        }
                    } else {
                        int i2 = bArr[9] & 255;
                        int i3 = bArr[18] & 255;
                        if (1 > i2 || i2 >= 3 || i3 != 0) {
                        }
                        if (gx9Var != null) {
                        }
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    r55.D(yy0VarZ, th3);
                }
            }
        }
        return null;
    }
}
