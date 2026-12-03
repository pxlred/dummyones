package defpackage;

import android.media.AudioRouting;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w00 {
    public static final Object p = new Object();
    public static ScheduledExecutorService q;
    public static int r;
    public final AudioTrack a;
    public final xz b;
    public final n85 c;
    public aj0 d;
    public final y00 e;
    public final boolean f;
    public final int g;
    public final eq h;
    public final mu2 i = new mu2(Thread.currentThread());
    public boolean j;
    public long k;
    public long l;
    public long m;
    public int n;
    public int o;

    public w00(AudioTrack audioTrack, xz xzVar, n85 n85Var, zw8 zw8Var) {
        int iR;
        this.a = audioTrack;
        this.b = xzVar;
        this.c = n85Var;
        int i = xzVar.a;
        boolean zE = ao9.E(i);
        this.f = zE;
        if (zE) {
            iR = ao9.r(i) * Integer.bitCount(xzVar.c);
            this.g = iR;
        } else {
            iR = -1;
            this.g = -1;
        }
        this.e = new y00(new n85(this, (byte) 12), zw8Var, audioTrack, xzVar.a, iR, xzVar.f);
        if (n85Var != null) {
            final aj0 aj0Var = new aj0();
            aj0Var.X = audioTrack;
            aj0Var.Y = n85Var;
            Handler handlerM = ao9.m(null);
            aj0Var.Z = handlerM;
            AudioRouting.OnRoutingChangedListener onRoutingChangedListener = new AudioRouting.OnRoutingChangedListener() { // from class: s00
                @Override // android.media.AudioRouting.OnRoutingChangedListener
                public final void onRoutingChanged(AudioRouting audioRouting) {
                    aj0 aj0Var2 = aj0Var;
                    if (((s00) aj0Var2.h0) == null) {
                        return;
                    }
                    l80.L().execute(new fb((Object) aj0Var2, (Object) audioRouting, (byte) 9));
                }
            };
            aj0Var.h0 = onRoutingChangedListener;
            audioTrack.addOnRoutingChangedListener(onRoutingChangedListener, handlerM);
            this.d = aj0Var;
        }
        this.h = c() ? new eq(this) : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a() {
        y00 y00Var;
        zw8 zw8Var;
        AudioTrack audioTrack;
        long j;
        long j2;
        boolean z;
        boolean z2;
        y00 y00Var2;
        long jB;
        int playState;
        byte b;
        boolean z3;
        q00 q00Var;
        boolean timestamp;
        long j3;
        AudioTrack audioTrack2;
        boolean z4;
        AudioTimestamp audioTimestamp;
        float f;
        q00 q00Var2;
        byte b2;
        byte b3;
        long j4;
        Method method;
        long j5;
        Method method2;
        Integer num;
        y00 y00Var3 = this.e;
        zw8 zw8Var2 = y00Var3.b;
        r00 r00Var = y00Var3.h;
        AudioTrack audioTrack3 = y00Var3.d;
        if (audioTrack3.getPlayState() == 3) {
            long[] jArr = y00Var3.c;
            zw8Var2.getClass();
            long jNanoTime = System.nanoTime() / 1000;
            if (jNanoTime - y00Var3.l >= 30000) {
                j = 1000;
                long jQ = ao9.Q(y00Var3.e, y00Var3.a());
                if (jQ != 0) {
                    jArr[y00Var3.s] = ao9.y(jQ, y00Var3.i) - jNanoTime;
                    y00Var3.s = (y00Var3.s + 1) % 10;
                    int i = y00Var3.t;
                    if (i < 10) {
                        y00Var3.t = i + 1;
                    }
                    y00Var3.l = jNanoTime;
                    y00Var3.k = 0L;
                    int i2 = 0;
                    while (true) {
                        int i3 = y00Var3.t;
                        if (i2 >= i3) {
                            break;
                        }
                        int i4 = i2;
                        y00Var3.k = (jArr[i4] / i3) + y00Var3.k;
                        i2 = i4 + 1;
                    }
                } else {
                    y00Var = y00Var3;
                    zw8Var = zw8Var2;
                    audioTrack = audioTrack3;
                }
            } else {
                j = 1000;
            }
            long j6 = y00Var3.n;
            if (y00Var3.g && (method = y00Var3.m) != null && jNanoTime - y00Var3.o >= 500000) {
                try {
                    num = (Integer) method.invoke(audioTrack3, null);
                    String str = ao9.a;
                    j5 = jNanoTime;
                } catch (Exception unused) {
                    j5 = jNanoTime;
                    method2 = null;
                }
                try {
                    long jIntValue = (num.intValue() * j) - y00Var3.f;
                    y00Var3.n = jIntValue;
                    long jMax = Math.max(jIntValue, 0L);
                    y00Var3.n = jMax;
                    if (jMax > 10000000) {
                        r55.p0("AudioTrackAudioOutput", "Ignoring impossibly large audio latency: " + jMax);
                        y00Var3.n = 0L;
                    }
                } catch (Exception unused2) {
                    method2 = null;
                    y00Var3.m = method2;
                    jNanoTime = j5;
                    y00Var3.o = jNanoTime;
                    if (j6 == y00Var3.n) {
                    }
                    float f2 = y00Var3.i;
                    long jB2 = y00Var3.b(jNanoTime);
                    q00Var = r00Var.a;
                    q00 q00Var3 = r00Var.a;
                    j2 = 0;
                    int i5 = r00Var.b;
                    if (z3) {
                        r00Var.g = jNanoTime;
                        AudioTrack audioTrack4 = q00Var.a;
                        AudioTimestamp audioTimestamp2 = q00Var.b;
                        timestamp = audioTrack4.getTimestamp(audioTimestamp2);
                        if (timestamp) {
                        }
                        if (timestamp) {
                        }
                        b3 = r00Var.d;
                        if (b3 != 0) {
                        }
                    }
                    zw8Var.getClass();
                    long jNanoTime2 = System.nanoTime() / j;
                    if (r00Var.d != 2) {
                    }
                    if (z2) {
                    }
                    playState = audioTrack.getPlayState();
                    if (playState != 3) {
                    }
                    return jB;
                }
                jNanoTime = j5;
                y00Var3.o = jNanoTime;
            }
            z3 = j6 == y00Var3.n;
            float f22 = y00Var3.i;
            long jB22 = y00Var3.b(jNanoTime);
            q00Var = r00Var.a;
            q00 q00Var32 = r00Var.a;
            j2 = 0;
            int i52 = r00Var.b;
            if (!z3 || jNanoTime - r00Var.g >= r00Var.f) {
                r00Var.g = jNanoTime;
                AudioTrack audioTrack42 = q00Var.a;
                AudioTimestamp audioTimestamp22 = q00Var.b;
                timestamp = audioTrack42.getTimestamp(audioTimestamp22);
                if (timestamp) {
                    y00Var = y00Var3;
                    zw8Var = zw8Var2;
                    j3 = jB22;
                    audioTrack2 = audioTrack3;
                } else {
                    y00Var = y00Var3;
                    zw8Var = zw8Var2;
                    long j7 = audioTimestamp22.framePosition;
                    j3 = jB22;
                    audioTrack2 = audioTrack3;
                    long j8 = q00Var.d;
                    if (j8 > j7) {
                        if (q00Var.f) {
                            q00Var.g += j8;
                            q00Var.f = false;
                        } else {
                            q00Var.c++;
                        }
                    }
                    q00Var.d = j7;
                    q00Var.e = j7 + q00Var.g + (q00Var.c << 32);
                }
                if (timestamp) {
                    z4 = timestamp;
                    audioTimestamp = audioTimestamp22;
                    f = f22;
                    audioTrack = audioTrack2;
                    q00Var2 = q00Var32;
                    b2 = 4;
                } else {
                    n85 n85Var = r00Var.c;
                    long j9 = audioTimestamp22.nanoTime / j;
                    audioTrack = audioTrack2;
                    q00Var2 = q00Var32;
                    long jW = ao9.w(jNanoTime - (q00Var32.b.nanoTime / j), f22) + ao9.Q(i52, q00Var32.e);
                    if (Math.abs(j9 - jNanoTime) > 5000000) {
                        long j10 = q00Var.e;
                        n85Var.getClass();
                        StringBuilder sb = new StringBuilder("Spurious audio timestamp (system clock mismatch): ");
                        sb.append(j10);
                        sb.append(", ");
                        sb.append(j9);
                        u06.B(sb, ", ", jNanoTime, ", ");
                        sb.append(j3);
                        sb.append(", ");
                        sb.append(((w00) n85Var.Y).b());
                        r55.p0("AudioTrackAudioOutput", sb.toString());
                        b2 = 4;
                        r00Var.a(4);
                        z4 = timestamp;
                        audioTimestamp = audioTimestamp22;
                        f = f22;
                    } else {
                        long j11 = j3;
                        if (Math.abs(jW - j11) > 5000000) {
                            z4 = timestamp;
                            long j12 = q00Var.e;
                            n85Var.getClass();
                            audioTimestamp = audioTimestamp22;
                            f = f22;
                            StringBuilder sb2 = new StringBuilder("Spurious audio timestamp (frame position mismatch): ");
                            sb2.append(j12);
                            sb2.append(", ");
                            sb2.append(j9);
                            u06.B(sb2, ", ", jNanoTime, ", ");
                            sb2.append(j11);
                            sb2.append(", ");
                            sb2.append(((w00) n85Var.Y).b());
                            r55.p0("AudioTrackAudioOutput", sb2.toString());
                            b2 = 4;
                            r00Var.a(4);
                        } else {
                            z4 = timestamp;
                            audioTimestamp = audioTimestamp22;
                            f = f22;
                            b2 = 4;
                            if (r00Var.d == 4) {
                                r00Var.a(0);
                            }
                        }
                    }
                }
                b3 = r00Var.d;
                if (b3 != 0) {
                    long j13 = jNanoTime;
                    AudioTimestamp audioTimestamp3 = audioTimestamp;
                    z = false;
                    if (z4) {
                        long j14 = audioTimestamp3.nanoTime;
                        if (j14 / j >= r00Var.e) {
                            r00Var.h = q00Var.e;
                            r00Var.i = j14 / j;
                            r00Var.a(1);
                        }
                    } else if (j13 - r00Var.e > 500000) {
                        r00Var.a(3);
                    }
                } else if (b3 == 1) {
                    q00 q00Var4 = q00Var2;
                    if (z4) {
                        long j15 = q00Var.e;
                        long j16 = r00Var.h;
                        if (j15 <= j16) {
                            j4 = jNanoTime;
                        } else {
                            float f3 = f;
                            j4 = jNanoTime;
                            if (Math.abs((ao9.w(j4 - (q00Var4.b.nanoTime / j), f3) + ao9.Q(i52, q00Var4.e)) - (ao9.w(jNanoTime - r00Var.i, f3) + ao9.Q(i52, j16))) < j) {
                                r00Var.a(2);
                            }
                        }
                        if (j4 - r00Var.e > 2000000) {
                            r00Var.a(3);
                        } else {
                            r00Var.h = q00Var.e;
                            r00Var.i = audioTimestamp.nanoTime / j;
                        }
                    } else {
                        z = false;
                        r00Var.a(0);
                    }
                } else if (b3 != 2) {
                    if (b3 != 3) {
                        if (b3 != b2) {
                            w57.m();
                            return 0L;
                        }
                    } else if (z4) {
                        z = false;
                        r00Var.a(0);
                    }
                } else if (!z4) {
                    r00Var.a(0);
                }
                zw8Var.getClass();
                long jNanoTime22 = System.nanoTime() / j;
                z2 = r00Var.d != 2 ? true : z;
                if (z2) {
                    y00Var2 = y00Var;
                    jB = y00Var2.b(jNanoTime22);
                } else {
                    y00Var2 = y00Var;
                    float f4 = y00Var2.i;
                    q00 q00Var5 = r00Var.a;
                    jB = ao9.w(jNanoTime22 - (q00Var5.b.nanoTime / j), f4) + ao9.Q(r00Var.b, q00Var5.e);
                }
                playState = audioTrack.getPlayState();
                if (playState != 3) {
                    if (z2 || ((b = r00Var.d) != 0 && b != 1)) {
                        y00Var2.d(jB);
                    }
                    long j17 = y00Var2.z;
                    if (j17 != -9223372036854775807L) {
                        long j18 = jB - y00Var2.y;
                        long jW2 = ao9.w(jNanoTime22 - j17, y00Var2.i);
                        long j19 = y00Var2.y + jW2;
                        long jAbs = Math.abs(j19 - jB);
                        if (j18 != j2 && jAbs < 1000000) {
                            long j20 = (jW2 * 10) / 100;
                            jB = ao9.i(jB, j19 - j20, j19 + j20);
                        }
                    }
                    y00Var2.z = jNanoTime22;
                    y00Var2.y = jB;
                } else if (playState == 1) {
                    y00Var2.d(jB);
                }
                return jB;
            }
            y00Var = y00Var3;
            zw8Var = zw8Var2;
            audioTrack = audioTrack3;
            z = false;
            zw8Var.getClass();
            long jNanoTime222 = System.nanoTime() / j;
            if (r00Var.d != 2) {
            }
            if (z2) {
            }
            playState = audioTrack.getPlayState();
            if (playState != 3) {
            }
            return jB;
        }
        y00Var = y00Var3;
        zw8Var = zw8Var2;
        audioTrack = audioTrack3;
        j = 1000;
        j2 = 0;
        z = false;
        zw8Var.getClass();
        long jNanoTime2222 = System.nanoTime() / j;
        if (r00Var.d != 2) {
        }
        if (z2) {
        }
        playState = audioTrack.getPlayState();
        if (playState != 3) {
        }
        return jB;
    }

    public final long b() {
        if (!this.f) {
            return this.l;
        }
        long j = this.k;
        long j2 = this.g;
        String str = ao9.a;
        return ((j + j2) - 1) / j2;
    }

    public final boolean c() {
        return Build.VERSION.SDK_INT >= 29 && this.a.isOffloadedPlayback();
    }

    public final boolean d(int i, long j, ByteBuffer byteBuffer) throws rz {
        int iWrite;
        boolean z;
        n85 n85Var;
        x00 x00Var;
        ao aoVar;
        xz xzVar = this.b;
        boolean z2 = this.f;
        if (!z2 && this.n == 0) {
            this.n = uu1.L(xzVar.a, byteBuffer);
        }
        mu2 mu2Var = this.i;
        mu2Var.getClass();
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = (Thread) mu2Var.d;
        AudioTrack audioTrack = this.a;
        if (threadCurrentThread == thread) {
            b();
            int underrunCount = audioTrack.getUnderrunCount();
            boolean z3 = underrunCount > this.o;
            this.o = underrunCount;
            if (z3) {
                mu2Var.g(-1, new qi0((byte) 9));
            }
        }
        int iRemaining = byteBuffer.remaining();
        if (xzVar.d) {
            if (j == Long.MIN_VALUE) {
                j = this.m;
            } else {
                this.m = j;
            }
            iWrite = audioTrack.write(byteBuffer, byteBuffer.remaining(), 1, j * 1000);
        } else {
            iWrite = audioTrack.write(byteBuffer, byteBuffer.remaining(), 1);
        }
        if (iWrite >= 0) {
            z = iWrite == iRemaining;
            if (z2) {
                this.k += iWrite;
                return z;
            }
            if (z) {
                this.l = (this.n * i) + this.l;
            }
            return z;
        }
        z = iWrite == -6 || iWrite == -32;
        if (z && (n85Var = this.c) != null && (aoVar = (x00Var = (x00) n85Var.Y).h) != null) {
            xy xyVar = xy.f;
            x00Var.g = xyVar;
            aoVar.g(xyVar);
        }
        throw new rz(iWrite, z);
    }
}
