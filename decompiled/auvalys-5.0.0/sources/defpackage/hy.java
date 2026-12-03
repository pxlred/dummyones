package defpackage;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hy implements d95 {
    public static final ArrayDeque k0 = new ArrayDeque();
    public static final Object l0 = new Object();
    public final MediaCodec X;
    public final HandlerThread Y;
    public fy Z;
    public final AtomicReference h0;
    public final ug1 i0;
    public boolean j0;

    public hy(MediaCodec mediaCodec, HandlerThread handlerThread) {
        ug1 ug1Var = new ug1();
        this.X = mediaCodec;
        this.Y = handlerThread;
        this.i0 = ug1Var;
        this.h0 = new AtomicReference();
    }

    public static gy a() {
        ArrayDeque arrayDeque = k0;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new gy();
                }
                return (gy) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.d95
    public final void f(Bundle bundle) {
        l();
        fy fyVar = this.Z;
        String str = ao9.a;
        fyVar.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // defpackage.d95
    public final void flush() {
        if (this.j0) {
            try {
                fy fyVar = this.Z;
                fyVar.getClass();
                fyVar.removeCallbacksAndMessages(null);
                ug1 ug1Var = this.i0;
                ug1Var.d();
                fy fyVar2 = this.Z;
                fyVar2.getClass();
                fyVar2.obtainMessage(3).sendToTarget();
                ug1Var.a();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    @Override // defpackage.d95
    public final void g(int i, eq1 eq1Var, long j, int i2) {
        l();
        gy gyVarA = a();
        gyVarA.a = i;
        gyVarA.b = 0;
        gyVarA.d = j;
        gyVarA.e = i2;
        MediaCodec.CryptoInfo cryptoInfo = gyVarA.c;
        cryptoInfo.numSubSamples = eq1Var.f;
        int[] iArr = eq1Var.d;
        int[] iArrCopyOf = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArrCopyOf == null || iArrCopyOf.length < iArr.length) {
                iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArrCopyOf, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArrCopyOf;
        int[] iArr2 = eq1Var.e;
        int[] iArrCopyOf2 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr2 != null) {
            if (iArrCopyOf2 == null || iArrCopyOf2.length < iArr2.length) {
                iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
            } else {
                System.arraycopy(iArr2, 0, iArrCopyOf2, 0, iArr2.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArrCopyOf2;
        byte[] bArr = eq1Var.b;
        byte[] bArrCopyOf = cryptoInfo.key;
        if (bArr != null) {
            if (bArrCopyOf == null || bArrCopyOf.length < bArr.length) {
                bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArrCopyOf, 0, bArr.length);
            }
        }
        bArrCopyOf.getClass();
        cryptoInfo.key = bArrCopyOf;
        byte[] bArr2 = eq1Var.a;
        byte[] bArrCopyOf2 = cryptoInfo.iv;
        if (bArr2 != null) {
            if (bArrCopyOf2 == null || bArrCopyOf2.length < bArr2.length) {
                bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
            } else {
                System.arraycopy(bArr2, 0, bArrCopyOf2, 0, bArr2.length);
            }
        }
        bArrCopyOf2.getClass();
        cryptoInfo.iv = bArrCopyOf2;
        cryptoInfo.mode = eq1Var.c;
        cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(eq1Var.g, eq1Var.h));
        fy fyVar = this.Z;
        String str = ao9.a;
        fyVar.obtainMessage(2, gyVarA).sendToTarget();
    }

    @Override // defpackage.d95
    public final void h(int i, int i2, int i3, long j) {
        l();
        gy gyVarA = a();
        gyVarA.a = i;
        gyVarA.b = i2;
        gyVarA.d = j;
        gyVarA.e = i3;
        fy fyVar = this.Z;
        String str = ao9.a;
        fyVar.obtainMessage(1, gyVarA).sendToTarget();
    }

    @Override // defpackage.d95
    public final void l() {
        RuntimeException runtimeException = (RuntimeException) this.h0.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // defpackage.d95
    public final void shutdown() {
        if (this.j0) {
            flush();
            this.Y.quit();
        }
        this.j0 = false;
    }

    @Override // defpackage.d95
    public final void start() {
        if (this.j0) {
            return;
        }
        HandlerThread handlerThread = this.Y;
        handlerThread.start();
        this.Z = new fy(this, handlerThread.getLooper(), (byte) 0);
        this.j0 = true;
    }
}
