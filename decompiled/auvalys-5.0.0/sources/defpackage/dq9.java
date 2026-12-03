package defpackage;

import ai.onnxruntime.OnnxTensor;
import ai.onnxruntime.OnnxTensorLike;
import ai.onnxruntime.OnnxValue;
import ai.onnxruntime.OrtEnvironment;
import ai.onnxruntime.OrtSession;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.zip.Deflater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dq9 {
    public Bitmap A;
    public Bitmap B;
    public int[] C;
    public int[] D;
    public int E;
    public byte[] F;
    public int G;
    public int H;
    public double I;
    public int J;
    public int K;
    public long L;
    public long M;
    public int N;
    public volatile Throwable O;
    public final Context a;
    public final yp9 b;
    public final int c;
    public final int d;
    public final File e;
    public final hc6 f;
    public final h13 g;
    public final int h;
    public final ExecutorService i;
    public final dm5 j;
    public OrtSession k;
    public String l;
    public int m;
    public int n;
    public int o;
    public FloatBuffer p;
    public float[] q;
    public OrtSession.RunOptions r;
    public final py2 s;
    public final py2 t;
    public final ArrayList u;
    public u75 v;
    public final Deflater w;
    public final ByteArrayOutputStream x;
    public final ByteArrayOutputStream y;
    public final ConcurrentLinkedQueue z;

    public dq9(Context context, yp9 yp9Var, int i, int i2, File file, hc6 hc6Var, h13 h13Var) {
        context.getClass();
        hc6Var.getClass();
        h13Var.getClass();
        this.a = context;
        this.b = yp9Var;
        this.c = i;
        this.d = i2;
        this.e = file;
        this.f = hc6Var;
        this.g = h13Var;
        this.h = v62.B(Runtime.getRuntime().availableProcessors() - 1, 1, 3);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new qz0((byte) 6));
        this.i = executorServiceNewSingleThreadExecutor;
        this.j = m52.I(executorServiceNewSingleThreadExecutor);
        this.l = "";
        this.q = new float[0];
        this.s = new py2(new File(file, "frames.pack"));
        this.t = new py2(new File(file, "masks.pack"));
        this.u = new ArrayList();
        this.w = new Deflater(1);
        this.x = new ByteArrayOutputStream(32768);
        this.y = new ByteArrayOutputStream(65536);
        this.z = new ConcurrentLinkedQueue();
        this.C = new int[0];
        this.D = new int[0];
        this.E = -1;
        this.N = -1;
    }

    public final byte[] a(int[] iArr) {
        OrtSession ortSession = this.k;
        if (ortSession == null) {
            qi0.p("no session");
            return null;
        }
        FloatBuffer floatBuffer = this.p;
        floatBuffer.getClass();
        int i = this.o;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            floatBuffer.put(i2, ((((i3 >> 16) & 255) / 255.0f) - 0.5f) / 0.5f);
            floatBuffer.put(this.o + i2, ((((i3 >> 8) & 255) / 255.0f) - 0.5f) / 0.5f);
            floatBuffer.put((this.o * 2) + i2, (((i3 & 255) / 255.0f) - 0.5f) / 0.5f);
        }
        floatBuffer.rewind();
        if (this.f.a) {
            throw new CancellationException();
        }
        long jNanoTime = System.nanoTime();
        OnnxTensor onnxTensorCreateTensor = OnnxTensor.createTensor(OrtEnvironment.getEnvironment(), floatBuffer, new long[]{1, 3, this.n, this.m});
        try {
            Map<String, ? extends OnnxTensorLike> mapSingletonMap = Collections.singletonMap(this.l, onnxTensorCreateTensor);
            mapSingletonMap.getClass();
            OrtSession.Result resultRun = ortSession.run(mapSingletonMap, this.r);
            try {
                if (this.f.a) {
                    throw new CancellationException();
                }
                OnnxValue onnxValue = resultRun.get(0);
                OnnxTensor onnxTensor = onnxValue instanceof OnnxTensor ? (OnnxTensor) onnxValue : null;
                if (onnxTensor == null) {
                    throw new IllegalStateException("no output");
                }
                FloatBuffer floatBuffer2 = onnxTensor.getFloatBuffer();
                floatBuffer2.get(this.q, 0, Math.min(this.o, floatBuffer2.remaining()));
                r55.D(resultRun, null);
                r55.D(onnxTensorCreateTensor, null);
                this.L = (System.nanoTime() - jNanoTime) + this.L;
                this.J++;
                int i4 = this.o;
                byte[] bArr = new byte[i4];
                double d = this.I;
                byte[] bArr2 = r75.a;
                float[] fArr = this.q;
                int i5 = 0;
                for (int i6 = 0; i6 < i4; i6++) {
                    float f = fArr[i6];
                    int iB = f < 0.08f ? 0 : f > 0.96f ? 255 : v62.B(k75.m0(((f - 0.08f) / 0.88f) * 255.0f), 0, 255);
                    if (iB > 127) {
                        i5++;
                    }
                    bArr[i6] = (byte) iB;
                }
                this.I = (i5 / this.o) + d;
                return bArr;
            } finally {
            }
        } finally {
        }
    }

    public final int[] b(Bitmap bitmap) {
        Bitmap bitmap2 = this.B;
        bitmap2.getClass();
        new Canvas(bitmap2).drawBitmap(bitmap, (Rect) null, new Rect(0, 0, this.m, this.n), new Paint(2));
        int[] iArr = this.C;
        int i = this.m;
        bitmap2.getPixels(iArr, 0, i, 0, 0, i, this.n);
        return this.C;
    }

    public final byte[] c(Bitmap bitmap) {
        Object tg7Var;
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        try {
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, this.m, this.n, true);
            bitmapCreateScaledBitmap.getClass();
            int rowBytes = bitmapCreateScaledBitmap.getRowBytes();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.n * rowBytes);
            bitmapCreateScaledBitmap.copyPixelsToBuffer(byteBufferAllocate);
            if (bitmapCreateScaledBitmap != bitmap) {
                bitmapCreateScaledBitmap.recycle();
            }
            byte[] bArrArray = byteBufferAllocate.array();
            if (rowBytes == this.m) {
                bArrArray.getClass();
                tg7Var = Arrays.copyOf(bArrArray, this.o);
            } else {
                byte[] bArr = new byte[this.o];
                int i = this.n;
                for (int i2 = 0; i2 < i; i2++) {
                    int i3 = this.m;
                    System.arraycopy(bArrArray, i2 * rowBytes, bArr, i2 * i3, i3);
                }
                tg7Var = bArr;
            }
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Throwable thA = ug7.a(tg7Var);
        if (thA != null) {
            Log.w("AuvalysCutout", "video cut-out: the still's cut-out cannot be used", thA);
        }
        return (byte[]) (tg7Var instanceof tg7 ? null : tg7Var);
    }

    public final cr1 d(Throwable th) {
        if (this.f.a || (th instanceof CancellationException)) {
            throw new CancellationException();
        }
        return ((th instanceof OutOfMemoryError) || (this.O instanceof OutOfMemoryError)) ? cr1.Z : cr1.Y;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(Bitmap bitmap, long j) throws IOException {
        byte[] bArrA;
        Bitmap bitmapCreateBitmap = this.A;
        if (bitmapCreateBitmap == null) {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Bitmap bitmap2 = this.A;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            this.A = bitmapCreateBitmap;
            bitmapCreateBitmap.getClass();
        } else {
            if (bitmapCreateBitmap.getWidth() != bitmap.getWidth() || bitmapCreateBitmap.getHeight() != bitmap.getHeight()) {
                bitmapCreateBitmap = null;
            }
            if (bitmapCreateBitmap == null) {
            }
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.setScale(1.0f, -1.0f);
        matrix.postTranslate(0.0f, bitmap.getHeight());
        canvas.drawBitmap(bitmap, matrix, null);
        ByteArrayOutputStream byteArrayOutputStream = this.y;
        byteArrayOutputStream.reset();
        bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 82, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArray.getClass();
        py2.d(this.s, j, byteArray);
        int i = this.G;
        this.G = i + 1;
        this.u.add(Long.valueOf(j));
        if (j >= 0 && this.N < 0) {
            this.N = i;
        }
        int[] iArrB = b(bitmapCreateBitmap);
        u75 u75Var = this.v;
        u75Var.getClass();
        int i2 = this.o;
        byte[] bArr = new byte[i2];
        byte[] bArr2 = r75.a;
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = iArrB[i3];
            bArr[i3] = (byte) (fo0.e(i4 & 255, 29, (((i4 >> 8) & 255) * 150) + (((i4 >> 16) & 255) * 77), 128) >> 8);
        }
        long jNanoTime = System.nanoTime();
        if (u75Var.G) {
            qi0.p("finished");
            return;
        }
        if (i2 != u75Var.e) {
            qi0.n("wrong size");
            return;
        }
        if (i <= u75Var.n) {
            qi0.n("frames must come in order");
            return;
        }
        u75Var.m.addLast(new t75(i, bArr));
        u75Var.n = i;
        this.M = (System.nanoTime() - jNanoTime) + this.M;
        if (i % 2 == 0) {
            byte[] bArrA2 = a(iArrB);
            byte[] bArr3 = this.F;
            if (this.E < 0 || bArr3 == null) {
                bArrA = null;
                long jNanoTime2 = System.nanoTime();
                if (bArrA != null) {
                    this.K++;
                    u75Var.a(this.E, bArrA);
                }
                this.E = -1;
                u75Var.a(i, bArrA2);
                this.M = (System.nanoTime() - jNanoTime2) + this.M;
                this.F = bArr;
            } else {
                byte[] bArr4 = r75.a;
                int i5 = this.m;
                int i6 = this.n;
                int i7 = 0;
                for (int i8 = 0; i8 + 1 < i6; i8 += 2) {
                    int i9 = 0;
                    while (i9 + 1 < i5) {
                        int i10 = (i8 * i5) + i9;
                        int i11 = i10 + 1;
                        int i12 = i10 + i5;
                        int i13 = i12 + 1;
                        byte[] bArr5 = bArr3;
                        if (Math.abs(((((bArr3[i10] & 255) + (bArr3[i11] & 255)) + (bArr3[i12] & 255)) + (bArr5[i13] & 255)) - ((((bArr[i10] & 255) + (bArr[i11] & 255)) + (bArr[i12] & 255)) + (bArr[i13] & 255))) > 96) {
                            i7 += 4;
                        }
                        i9 += 2;
                        bArr3 = bArr5;
                    }
                }
                if (i7 > this.o * 0.03f) {
                    bArrA = a(this.D);
                }
                long jNanoTime22 = System.nanoTime();
                if (bArrA != null) {
                }
                this.E = -1;
                u75Var.a(i, bArrA2);
                this.M = (System.nanoTime() - jNanoTime22) + this.M;
                this.F = bArr;
            }
        } else {
            System.arraycopy(iArrB, 0, this.D, 0, this.o);
            this.E = i;
        }
        int i14 = this.H + 1;
        this.H = i14;
        yp9 yp9Var = this.b;
        float f = i14 / (yp9Var.d + yp9Var.e);
        if (f > 0.99f) {
            f = 0.99f;
        }
        this.g.b(Float.valueOf(f));
    }

    public final void f() {
        Object tg7Var;
        this.f.b = null;
        this.i.shutdown();
        try {
            tg7Var = Boolean.valueOf(this.i.awaitTermination(5L, TimeUnit.SECONDS));
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Object obj = Boolean.FALSE;
        if (tg7Var instanceof tg7) {
            tg7Var = obj;
        }
        boolean zBooleanValue = ((Boolean) tg7Var).booleanValue();
        py2 py2Var = this.s;
        if (!py2Var.j0) {
            py2Var.j0 = true;
            try {
                py2Var.X.close();
            } catch (Throwable unused) {
            }
        }
        py2 py2Var2 = this.t;
        if (!py2Var2.j0) {
            py2Var2.j0 = true;
            try {
                py2Var2.X.close();
            } catch (Throwable unused2) {
            }
        }
        if (!zBooleanValue) {
            Log.w("AuvalysCutout", "video cut-out: worker still busy after stop");
            return;
        }
        try {
            OrtSession ortSession = this.k;
            if (ortSession != null) {
                ortSession.close();
            }
        } catch (Throwable unused3) {
        }
        this.k = null;
        try {
            OrtSession.RunOptions runOptions = this.r;
            if (runOptions != null) {
                runOptions.close();
            }
        } catch (Throwable unused4) {
        }
        this.w.end();
        Bitmap bitmap = this.A;
        if (bitmap != null) {
            bitmap.recycle();
        }
        Bitmap bitmap2 = this.B;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        while (true) {
            Bitmap bitmap3 = (Bitmap) this.z.poll();
            if (bitmap3 == null) {
                return;
            } else {
                bitmap3.recycle();
            }
        }
    }

    public final void g(int i, int i2) {
        this.m = i;
        this.n = i2;
        int i3 = i * i2;
        this.o = i3;
        this.p = ByteBuffer.allocateDirect(i3 * 12).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.q = new float[this.o];
        Bitmap bitmap = this.B;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.B = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        int i4 = this.o;
        this.C = new int[i4];
        this.D = new int[i4];
    }
}
