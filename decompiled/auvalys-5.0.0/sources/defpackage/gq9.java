package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import java.nio.ByteBuffer;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gq9 implements sh0 {
    public int a;
    public int b;
    public long c = Long.MIN_VALUE;
    public final /* synthetic */ dq9 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ AtomicBoolean f;
    public final /* synthetic */ Handler g;
    public final /* synthetic */ dt0 h;
    public final /* synthetic */ ad7 i;
    public final /* synthetic */ HandlerThread j;

    public gq9(dq9 dq9Var, boolean z, AtomicBoolean atomicBoolean, Handler handler, dt0 dt0Var, ad7 ad7Var, HandlerThread handlerThread) {
        this.d = dq9Var;
        this.e = z;
        this.f = atomicBoolean;
        this.g = handler;
        this.h = dt0Var;
        this.i = ad7Var;
        this.j = handlerThread;
    }

    @Override // defpackage.sh0
    public final d68 a(int i, int i2) {
        this.a = i;
        this.b = i2;
        dq9 dq9Var = this.d;
        float f = i;
        float f2 = i2;
        float fMin = Math.min(1.0f, Math.min(dq9Var.c / f, dq9Var.d / f2));
        float f3 = fMin > 0.0f ? fMin : 1.0f;
        return new d68(u06.b(f, f3, 2), u06.b(f2, f3, 2));
    }

    @Override // defpackage.sh0
    public final j00 b() {
        return new j00(this.a, this.b, 0);
    }

    @Override // defpackage.sh0
    public final void c(h43 h43Var, Object obj) {
        ((dj9) obj).getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0051  */
    @Override // defpackage.sh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final tk4 d(rh0 rh0Var, long j) {
        rh0Var.getClass();
        dq9 dq9Var = this.d;
        if (dq9Var.f.a || dq9Var.O != null) {
            Throwable th = this.d.O;
            AtomicBoolean atomicBoolean = this.f;
            Handler handler = this.g;
            if (th != null) {
                iq9.b(atomicBoolean, handler, this.h, this.i, this.j, th);
            } else {
                iq9.b(atomicBoolean, handler, this.h, this.i, this.j, new CancellationException());
            }
            return new tl3(dj9.a);
        }
        long j2 = this.c;
        if (j2 == Long.MIN_VALUE) {
            this.c = j;
            j2 = j;
        }
        long j3 = j - j2;
        dq9 dq9Var2 = this.d;
        if (this.e) {
            j3 -= dq9Var2.b.c * 1000;
        }
        long j4 = j3;
        dq9Var2.getClass();
        ByteBuffer byteBuffer = rh0Var.c;
        int i = rh0Var.b;
        int i2 = rh0Var.a;
        Bitmap bitmapCreateBitmap = (Bitmap) dq9Var2.z.poll();
        if (bitmapCreateBitmap == null) {
            bitmapCreateBitmap = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.getClass();
        } else {
            if (bitmapCreateBitmap.getWidth() != i2 || bitmapCreateBitmap.getHeight() != i) {
                bitmapCreateBitmap = null;
            }
            if (bitmapCreateBitmap == null) {
            }
        }
        Bitmap bitmap = bitmapCreateBitmap;
        byteBuffer.rewind();
        bitmap.copyPixelsFromBuffer(byteBuffer);
        tk4 tk4VarD = dq9Var2.j.d(new cq9(dq9Var2, bitmap, j4, (byte) 0));
        tk4VarD.getClass();
        return tk4VarD;
    }
}
