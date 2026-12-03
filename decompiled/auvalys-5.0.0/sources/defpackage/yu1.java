package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Trace;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yu1 implements y61 {
    public final MediaCodec.BufferInfo X;
    public final MediaFormat Y;
    public final jx2 Z;
    public final MediaCodec h0;
    public final Surface i0;
    public final int j0;
    public final boolean k0;
    public final boolean l0;
    public final AtomicBoolean m0;
    public jx2 n0;
    public ByteBuffer o0;
    public int p0;
    public int q0;
    public boolean r0;
    public boolean s0;

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|2|(10:2b|70|18|(0)|(1:33)|34|35|(0)|39|40)|6|7|(0)(0)|16|68|17|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a0, code lost:
    
        r10 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a1, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f A[Catch: Exception -> 0x007c, TryCatch #1 {Exception -> 0x007c, blocks: (B:18:0x0050, B:20:0x005f, B:22:0x0065, B:24:0x006d, B:28:0x0076, B:33:0x0082, B:34:0x0086), top: B:70:0x0050 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yu1(Context context, jx2 jx2Var, MediaFormat mediaFormat, String str, boolean z, Surface surface) throws IOException, gm2 {
        int i;
        Object[] objArr;
        Surface surfaceCreateInputSurface;
        MediaCodec mediaCodecCreateByCodecName;
        this.Z = jx2Var;
        this.Y = mediaFormat;
        this.k0 = z;
        String str2 = jx2Var.o;
        str2.getClass();
        boolean zJ = tj5.j(str2);
        this.l0 = zJ;
        this.X = new MediaCodec.BufferInfo();
        this.p0 = -1;
        this.q0 = -1;
        this.m0 = new AtomicBoolean();
        LinkedHashMap linkedHashMap = et1.a;
        try {
            synchronized (et1.class) {
                synchronized (et1.class) {
                }
                i = Build.VERSION.SDK_INT;
                boolean z2 = false;
                if (i < 31) {
                    objArr = false;
                } else {
                    if ((mediaFormat.containsKey("color-transfer-request") ? mediaFormat.getInteger("color-transfer-request") : 0) == 3) {
                        objArr = true;
                    }
                }
                surfaceCreateInputSurface = null;
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                Trace.beginSection("configureCodec");
                mediaCodecCreateByCodecName.configure(mediaFormat, surface, (MediaCrypto) null, !z ? 1 : 0);
                Trace.endSection();
                if (objArr != false) {
                    MediaFormat inputFormat = mediaCodecCreateByCodecName.getInputFormat();
                    if (i >= 31) {
                        if ((inputFormat.containsKey("color-transfer-request") ? inputFormat.getInteger("color-transfer-request") : 0) == 3) {
                            z2 = true;
                        }
                    }
                    w02.z("Tone-mapping requested but not supported by the decoder.", z2);
                }
                if (zJ && !z) {
                    surfaceCreateInputSurface = mediaCodecCreateByCodecName.createInputSurface();
                }
                Trace.beginSection("startCodec");
                mediaCodecCreateByCodecName.start();
                Trace.endSection();
                this.h0 = mediaCodecCreateByCodecName;
                this.i0 = surfaceCreateInputSurface;
                this.j0 = ao9.F(context) ? 1 : 5;
                return;
            }
            Trace.beginSection("configureCodec");
            mediaCodecCreateByCodecName.configure(mediaFormat, surface, (MediaCrypto) null, !z ? 1 : 0);
            Trace.endSection();
            if (objArr != false) {
            }
            if (zJ) {
                surfaceCreateInputSurface = mediaCodecCreateByCodecName.createInputSurface();
            }
            Trace.beginSection("startCodec");
            mediaCodecCreateByCodecName.start();
            Trace.endSection();
            this.h0 = mediaCodecCreateByCodecName;
            this.i0 = surfaceCreateInputSurface;
            this.j0 = ao9.F(context) ? 1 : 5;
            return;
        } catch (Exception e) {
            e = e;
            r55.K("DefaultCodec", "MediaCodec error", e);
            if (surfaceCreateInputSurface != null) {
                surfaceCreateInputSurface.release();
            }
            if (mediaCodecCreateByCodecName != null) {
                mediaCodecCreateByCodecName.release();
            }
            throw gm2.c(e, ((e instanceof IOException) || (e instanceof MediaCodec.CodecException)) ? z ? 3001 : 4001 : e instanceof IllegalArgumentException ? z ? 3003 : 4003 : 1001, new oh1(mediaFormat.toString(), this.l0, z, str));
        }
        i = Build.VERSION.SDK_INT;
        boolean z22 = false;
        if (i < 31) {
        }
        surfaceCreateInputSurface = null;
        mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static jx2 m(MediaFormat mediaFormat, boolean z, li5 li5Var) {
        byte[] bArr;
        String string;
        jx2 jx2Var;
        int i;
        int i2;
        int integer;
        float f;
        byte[] bArr2;
        ix2 ix2Var = new ix2();
        ix2Var.n = tj5.k(mediaFormat.getString("mime"));
        ix2Var.d = mediaFormat.getString("language");
        ix2Var.i = mediaFormat.containsKey("max-bitrate") ? mediaFormat.getInteger("max-bitrate") : -1;
        ix2Var.h = mediaFormat.containsKey("bitrate") ? mediaFormat.getInteger("bitrate") : -1;
        int i3 = 0;
        if (Objects.equals(mediaFormat.getString("mime"), "video/3gpp") && mediaFormat.containsKey("profile") && mediaFormat.containsKey("level")) {
            int integer2 = mediaFormat.getInteger("profile");
            int integer3 = mediaFormat.getInteger("level");
            byte[] bArr3 = a71.a;
            String str = ao9.a;
            Locale locale = Locale.US;
            string = u06.j(integer2, integer3, "s263.", ".");
            bArr = null;
        } else if (Objects.equals(mediaFormat.getString("mime"), "video/dolby-vision") && mediaFormat.containsKey("profile") && mediaFormat.containsKey("level")) {
            int integer4 = mediaFormat.getInteger("profile");
            byte[] bArr4 = a71.a;
            if (integer4 == 1) {
                jx2Var = 0;
                i = 0;
            } else if (integer4 == 2) {
                jx2Var = 0;
                i = 1;
            } else if (integer4 == 4) {
                jx2Var = 0;
                i = 2;
            } else if (integer4 != 8) {
                jx2Var = 0;
                jx2Var = 0;
                jx2Var = 0;
                jx2Var = 0;
                jx2Var = 0;
                jx2Var = 0;
                jx2Var = 0;
                if (integer4 == 16) {
                    i = 4;
                } else if (integer4 == 32) {
                    i = 5;
                } else if (integer4 == 64) {
                    i = 6;
                } else if (integer4 == 128) {
                    i = 7;
                } else if (integer4 == 256) {
                    i = 8;
                } else if (integer4 == 512) {
                    i = 9;
                } else {
                    if (integer4 != 1024) {
                        qi0.n(u06.k(integer4, "Unknown Dolby Vision profile: "));
                        return null;
                    }
                    i = 10;
                }
            } else {
                jx2Var = 0;
                i = 3;
            }
            int integer5 = mediaFormat.getInteger("level");
            if (integer5 == 1) {
                i2 = 1;
            } else if (integer5 != 2) {
                switch (integer5) {
                    case 4:
                        i2 = 3;
                        break;
                    case 8:
                        i2 = 4;
                        break;
                    case 16:
                        i2 = 5;
                        break;
                    case 32:
                        i2 = 6;
                        break;
                    case 64:
                        i2 = 7;
                        break;
                    case 128:
                        i2 = 8;
                        break;
                    case 256:
                        i2 = 9;
                        break;
                    case 512:
                        i2 = 10;
                        break;
                    case 1024:
                        i2 = 11;
                        break;
                    case 2048:
                        i2 = 12;
                        break;
                    case 4096:
                        i2 = 13;
                        break;
                    default:
                        qi0.n(u06.k(integer5, "Unknown Dolby Vision level: "));
                        return jx2Var;
                }
            } else {
                i2 = 2;
            }
            if (i > 9) {
                Object[] objArr = {Integer.valueOf(i), Integer.valueOf(i2)};
                String str2 = ao9.a;
                string = String.format(Locale.US, "dvh1.%02d.%02d", objArr);
                bArr = jx2Var;
            } else if (i > 8) {
                Object[] objArr2 = {Integer.valueOf(i), Integer.valueOf(i2)};
                String str3 = ao9.a;
                string = String.format(Locale.US, "dvav.%02d.%02d", objArr2);
                bArr = jx2Var;
            } else {
                Object[] objArr3 = {Integer.valueOf(i), Integer.valueOf(i2)};
                String str4 = ao9.a;
                string = String.format(Locale.US, "dvhe.%02d.%02d", objArr3);
                bArr = jx2Var;
            }
        } else {
            bArr = null;
            bArr = null;
            string = mediaFormat.containsKey("codecs-string") ? mediaFormat.getString("codecs-string") : null;
        }
        ix2Var.j = string;
        if (!mediaFormat.containsKey("frame-rate")) {
            f = -1.0f;
        } else if (Build.VERSION.SDK_INT < 29) {
            try {
                f = mediaFormat.getFloat("frame-rate");
            } catch (ClassCastException unused) {
                integer = mediaFormat.getInteger("frame-rate");
            }
        } else if (mediaFormat.getValueTypeForKey("frame-rate") == 3) {
            f = mediaFormat.getFloat("frame-rate");
        } else {
            integer = mediaFormat.getInteger("frame-rate");
            f = integer;
        }
        ix2Var.y = f;
        ix2Var.u = mediaFormat.containsKey("width") ? mediaFormat.getInteger("width") : -1;
        ix2Var.v = mediaFormat.containsKey("height") ? mediaFormat.getInteger("height") : -1;
        ix2Var.A = (mediaFormat.containsKey("sar-width") && mediaFormat.containsKey("sar-height")) ? mediaFormat.getInteger("sar-width") / mediaFormat.getInteger("sar-height") : 1.0f;
        ix2Var.o = mediaFormat.containsKey("max-input-size") ? mediaFormat.getInteger("max-input-size") : -1;
        ix2Var.z = mediaFormat.containsKey("rotation-degrees") ? mediaFormat.getInteger("rotation-degrees") : 0;
        int integer6 = mediaFormat.containsKey("color-standard") ? mediaFormat.getInteger("color-standard") : -1;
        int integer7 = mediaFormat.containsKey("color-range") ? mediaFormat.getInteger("color-range") : -1;
        int integer8 = mediaFormat.containsKey("color-transfer") ? mediaFormat.getInteger("color-transfer") : -1;
        ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
        if (byteBuffer != null) {
            byte[] bArr5 = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr5);
            bArr2 = bArr5;
        } else {
            bArr2 = bArr;
        }
        if (integer6 != 2 && integer6 != 1 && integer6 != 6 && integer6 != -1) {
            integer6 = -1;
        }
        if (integer7 != 2 && integer7 != 1 && integer7 != -1) {
            integer7 = -1;
        }
        if (integer8 != 1 && integer8 != 3 && integer8 != 2 && integer8 != 6 && integer8 != 7 && integer8 != -1) {
            integer8 = -1;
        }
        ix2Var.D = (integer6 == -1 && integer7 == -1 && integer8 == -1 && bArr2 == null) ? bArr : new v81(integer6, integer7, integer8, bArr2, -1, -1);
        ix2Var.G = mediaFormat.containsKey("sample-rate") ? mediaFormat.getInteger("sample-rate") : -1;
        ix2Var.F = mediaFormat.containsKey("channel-count") ? mediaFormat.getInteger("channel-count") : -1;
        ix2Var.H = mediaFormat.containsKey("pcm-encoding") ? mediaFormat.getInteger("pcm-encoding") : -1;
        dt1.J(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i4 = 0;
        while (true) {
            ByteBuffer byteBuffer2 = mediaFormat.getByteBuffer("csd-" + i3);
            if (byteBuffer2 == null) {
                ix2Var.q = fm3.i(i4, objArrCopyOf);
                if (mediaFormat.containsKey("track-id")) {
                    ix2Var.a = Integer.toString(mediaFormat.getInteger("track-id"));
                }
                jx2 jx2Var2 = new jx2(ix2Var);
                ix2 ix2VarA = jx2Var2.a();
                ix2VarA.k = li5Var;
                if (z && jx2Var2.I == -1 && Objects.equals(jx2Var2.o, "audio/raw")) {
                    ix2VarA.H = 2;
                }
                return new jx2(ix2VarA);
            }
            byte[] bArr6 = new byte[byteBuffer2.remaining()];
            byteBuffer2.get(bArr6);
            byteBuffer2.rewind();
            int i5 = i4 + 1;
            int iB = yl3.b(objArrCopyOf.length, i5);
            if (iB > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iB);
            }
            objArrCopyOf[i4] = bArr6;
            i3++;
            i4 = i5;
        }
    }

    @Override // defpackage.y61
    public final void a() {
        this.o0 = null;
        Surface surface = this.i0;
        if (surface != null) {
            surface.release();
        }
        this.h0.release();
    }

    @Override // defpackage.y61
    public final jx2 b() throws gm2 {
        try {
            return m(this.h0.getInputFormat(), this.k0, this.Z.l);
        } catch (RuntimeException e) {
            r55.K("DefaultCodec", "MediaCodec error", e);
            throw this.n(e);
        }
    }

    @Override // defpackage.y61
    public final boolean c() {
        return this.s0 && this.q0 == -1;
    }

    @Override // defpackage.y61
    public final jx2 d() throws gm2 {
        o(false);
        return this.n0;
    }

    @Override // defpackage.y61
    public final ByteBuffer e() {
        if (!o(true)) {
            return null;
        }
        long j = this.X.presentationTimeUs;
        LinkedHashMap linkedHashMap = et1.a;
        synchronized (et1.class) {
            synchronized (et1.class) {
            }
            return this.o0;
        }
        return this.o0;
    }

    @Override // defpackage.y61
    public final void f(long j) throws gm2 {
        p(j, true);
    }

    @Override // defpackage.y61
    public final boolean g(ut1 ut1Var) throws gm2 {
        MediaCodec mediaCodec = this.h0;
        if (this.r0) {
            return false;
        }
        if (this.p0 < 0) {
            try {
                int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
                this.p0 = iDequeueInputBuffer;
                if (iDequeueInputBuffer < 0) {
                    return false;
                }
                try {
                    ut1Var.i0 = mediaCodec.getInputBuffer(iDequeueInputBuffer);
                    ut1Var.d();
                } catch (RuntimeException e) {
                    r55.K("DefaultCodec", "MediaCodec error", e);
                    throw n(e);
                }
            } catch (RuntimeException e2) {
                r55.K("DefaultCodec", "MediaCodec error", e2);
                throw n(e2);
            }
        }
        ut1Var.i0.getClass();
        return true;
    }

    @Override // defpackage.y61
    public final Surface getInputSurface() {
        Surface surface = this.i0;
        surface.getClass();
        return surface;
    }

    @Override // defpackage.y61
    public final String getName() {
        int i = Build.VERSION.SDK_INT;
        MediaCodec mediaCodec = this.h0;
        return i >= 29 ? mediaCodec.getCanonicalName() : mediaCodec.getName();
    }

    @Override // defpackage.y61
    public final MediaCodec.BufferInfo h() {
        if (o(false)) {
            return this.X;
        }
        return null;
    }

    @Override // defpackage.y61
    public final void i() throws InterruptedException, gm2 {
        if (!this.m0.get()) {
            try {
                Thread.sleep(30L);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        LinkedHashMap linkedHashMap = et1.a;
        try {
            synchronized (et1.class) {
                synchronized (et1.class) {
                }
                this.h0.signalEndOfInputStream();
            }
            this.h0.signalEndOfInputStream();
        } catch (RuntimeException e) {
            r55.K("DefaultCodec", "MediaCodec error", e);
            throw n(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.y61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(ut1 ut1Var) throws MediaCodec.CryptoException, gm2 {
        int iPosition;
        int iRemaining;
        boolean z = true;
        w02.K("Input buffer can not be queued after the input stream has ended.", !this.r0);
        ByteBuffer byteBuffer = ut1Var.i0;
        int i = 0;
        if (byteBuffer == null || !byteBuffer.hasRemaining()) {
            iPosition = 0;
            iRemaining = 0;
        } else {
            iPosition = ut1Var.i0.position();
            iRemaining = ut1Var.i0.remaining();
        }
        long j = ut1Var.k0;
        int i2 = 4;
        try {
            if (ut1Var.c(4)) {
                this.r0 = true;
                LinkedHashMap linkedHashMap = et1.a;
                synchronized (et1.class) {
                    synchronized (et1.class) {
                    }
                    if (!this.k0) {
                        ByteBuffer byteBuffer2 = ut1Var.i0;
                        if (byteBuffer2 != null && byteBuffer2.hasRemaining()) {
                            z = false;
                        }
                        w02.L(z);
                        j = 0;
                        iRemaining = 0;
                    }
                    this.h0.queueInputBuffer(this.p0, i, iRemaining, j, i2);
                    LinkedHashMap linkedHashMap2 = et1.a;
                    synchronized (et1.class) {
                        synchronized (et1.class) {
                        }
                        this.p0 = -1;
                        ut1Var.i0 = null;
                        return;
                    }
                    this.p0 = -1;
                    ut1Var.i0 = null;
                    return;
                }
                if (!this.k0) {
                }
                this.h0.queueInputBuffer(this.p0, i, iRemaining, j, i2);
                LinkedHashMap linkedHashMap22 = et1.a;
                synchronized (et1.class) {
                }
            } else {
                i2 = 0;
            }
            this.h0.queueInputBuffer(this.p0, i, iRemaining, j, i2);
            LinkedHashMap linkedHashMap222 = et1.a;
            synchronized (et1.class) {
            }
        } catch (RuntimeException e) {
            r55.K("DefaultCodec", "MediaCodec error", e);
            throw n(e);
        }
        i = iPosition;
    }

    @Override // defpackage.y61
    public final void k() throws gm2 {
        MediaCodec.BufferInfo bufferInfo = this.X;
        bufferInfo.getClass();
        p(bufferInfo.presentationTimeUs, false);
    }

    @Override // defpackage.y61
    public final jx2 l() {
        return this.Z;
    }

    public final gm2 n(RuntimeException runtimeException) {
        boolean z = this.k0;
        return gm2.c(runtimeException, z ? 3002 : 4002, new oh1(this.Y.toString(), this.l0, z, getName()));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean o(boolean z) throws gm2 {
        boolean z2 = this.k0;
        jx2 jx2Var = this.Z;
        MediaCodec mediaCodec = this.h0;
        MediaCodec.BufferInfo bufferInfo = this.X;
        if (this.q0 < 0) {
            if (!this.s0) {
                try {
                    int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
                    this.q0 = iDequeueOutputBuffer;
                    if (iDequeueOutputBuffer >= 0) {
                        int i = bufferInfo.flags;
                        if ((i & 4) != 0) {
                            this.s0 = true;
                            LinkedHashMap linkedHashMap = et1.a;
                            synchronized (et1.class) {
                                synchronized (et1.class) {
                                }
                                if (bufferInfo.size != 0) {
                                    k();
                                    return false;
                                }
                                i = bufferInfo.flags & (-5);
                                bufferInfo.flags = i;
                            }
                            if (bufferInfo.size != 0) {
                            }
                        }
                        if ((i & 2) != 0) {
                            k();
                            return false;
                        }
                        if (z) {
                            try {
                                ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(this.q0);
                                outputBuffer.getClass();
                                this.o0 = outputBuffer;
                                outputBuffer.position(bufferInfo.offset);
                                this.o0.limit(bufferInfo.offset + bufferInfo.size);
                                return true;
                            } catch (RuntimeException e) {
                                r55.K("DefaultCodec", "MediaCodec error", e);
                                throw n(e);
                            }
                        }
                    } else if (iDequeueOutputBuffer == -2) {
                        this.n0 = m(mediaCodec.getOutputFormat(), z2, jx2Var.l);
                        if (z2) {
                            if (Objects.equals(jx2Var.o, "audio/raw")) {
                                ix2 ix2VarA = this.n0.a();
                                ix2VarA.F = jx2Var.G;
                                ix2VarA.H = jx2Var.I;
                                this.n0 = new jx2(ix2VarA);
                            }
                        } else if (this.l0) {
                            this.m0.set(true);
                        } else if (Objects.equals(getName(), "c2.android.aac.encoder")) {
                            ix2 ix2VarA2 = this.n0.a();
                            ix2VarA2.I = 1600;
                            this.n0 = new jx2(ix2VarA2);
                        }
                        long j = bufferInfo.presentationTimeUs;
                        LinkedHashMap linkedHashMap2 = et1.a;
                        synchronized (et1.class) {
                            synchronized (et1.class) {
                            }
                            return false;
                        }
                        return false;
                    }
                } catch (RuntimeException e2) {
                    r55.K("DefaultCodec", "MediaCodec error", e2);
                    throw n(e2);
                }
            }
            return false;
        }
        return true;
    }

    public final void p(long j, boolean z) throws gm2 {
        this.o0 = null;
        MediaCodec mediaCodec = this.h0;
        int i = this.q0;
        try {
            if (z) {
                mediaCodec.releaseOutputBuffer(i, j * 1000);
                LinkedHashMap linkedHashMap = et1.a;
                synchronized (et1.class) {
                    try {
                        synchronized (et1.class) {
                        }
                    } finally {
                    }
                }
            } else {
                mediaCodec.releaseOutputBuffer(i, false);
            }
            this.q0 = -1;
        } catch (RuntimeException e) {
            r55.K("DefaultCodec", "MediaCodec error", e);
            throw n(e);
        }
    }
}
