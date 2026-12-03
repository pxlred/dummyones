package defpackage;

import ai.onnxruntime.OnnxTensor;
import ai.onnxruntime.OnnxTensorLike;
import ai.onnxruntime.OnnxValue;
import ai.onnxruntime.OrtEnvironment;
import ai.onnxruntime.OrtSession;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class jc6 {
    public static volatile OrtSession a;
    public static final Object b = new Object();
    public static final sw8 c = new sw8(new ou5((byte) 11));

    public static RectF a(Bitmap bitmap) {
        bitmap.getClass();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getRowBytes() * height);
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        int iMax = Math.max(1, Math.min(width, height) / 400);
        int i = -1;
        int i2 = width;
        int i3 = height;
        int i4 = -1;
        for (int i5 = 0; i5 < height; i5 += iMax) {
            for (int i6 = 0; i6 < width; i6 += iMax) {
                if ((bArrArray[(bitmap.getRowBytes() * i5) + i6] & 255) > 128) {
                    if (i6 < i2) {
                        i2 = i6;
                    }
                    if (i6 > i) {
                        i = i6;
                    }
                    if (i5 < i3) {
                        i3 = i5;
                    }
                    if (i5 > i4) {
                        i4 = i5;
                    }
                }
            }
        }
        if (i < 0) {
            return null;
        }
        return new RectF(i2, i3, i + 1, i4 + 1);
    }

    public static boolean b(Context context, int i, int i2) {
        context.getClass();
        long j = (i * i2 * 720) + 41943040;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null) {
            return true;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.availMem - 25165824 > j;
    }

    public static float[] c(OrtSession ortSession, Bitmap bitmap, int i, int i2, boolean z, hc6 hc6Var) {
        boolean z2 = true;
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
        bitmapCreateScaledBitmap.getClass();
        int i3 = i * i2;
        int[] iArr = new int[i3];
        bitmapCreateScaledBitmap.getPixels(iArr, 0, i, 0, 0, i, i2);
        if (bitmapCreateScaledBitmap != bitmap) {
            bitmapCreateScaledBitmap.recycle();
        }
        FloatBuffer floatBufferAllocate = FloatBuffer.allocate(i3 * 3);
        float[] fArrArray = floatBufferAllocate.array();
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = i4 * i;
            int i6 = 0;
            while (i6 < i) {
                int i7 = iArr[(z ? (i - 1) - i6 : i6) + i5];
                int i8 = i5 + i6;
                fArrArray[i8] = ((((i7 >> 16) & 255) / 255.0f) - 0.5f) / 0.5f;
                fArrArray[i3 + i8] = ((((i7 >> 8) & 255) / 255.0f) - 0.5f) / 0.5f;
                fArrArray[(i3 * 2) + i8] = (((i7 & 255) / 255.0f) - 0.5f) / 0.5f;
                i6++;
                z2 = z2;
            }
        }
        OrtEnvironment environment = OrtEnvironment.getEnvironment();
        OrtSession.RunOptions runOptions = new OrtSession.RunOptions();
        hc6Var.b = runOptions;
        long[] jArr = new long[4];
        jArr[0] = 1;
        jArr[z2 ? 1 : 0] = 3;
        jArr[2] = i2;
        jArr[3] = i;
        OnnxTensor onnxTensorCreateTensor = OnnxTensor.createTensor(environment, floatBufferAllocate, jArr);
        try {
            if (hc6Var.a) {
                throw new CancellationException();
            }
            Set<String> inputNames = ortSession.getInputNames();
            inputNames.getClass();
            Map<String, ? extends OnnxTensorLike> mapSingletonMap = Collections.singletonMap(i81.I0(inputNames), onnxTensorCreateTensor);
            mapSingletonMap.getClass();
            OrtSession.Result resultRun = ortSession.run(mapSingletonMap, runOptions);
            try {
                if (hc6Var.a) {
                    throw new CancellationException();
                }
                OnnxValue onnxValue = resultRun.get(0);
                OnnxTensor onnxTensor = onnxValue instanceof OnnxTensor ? (OnnxTensor) onnxValue : null;
                if (onnxTensor == null) {
                    r55.D(resultRun, null);
                    r55.D(onnxTensorCreateTensor, null);
                    return null;
                }
                FloatBuffer floatBuffer = onnxTensor.getFloatBuffer();
                float[] fArr = new float[i3];
                floatBuffer.get(fArr, 0, Math.min(i3, floatBuffer.remaining()));
                r55.D(resultRun, null);
                r55.D(onnxTensorCreateTensor, null);
                return fArr;
            } finally {
            }
        } finally {
        }
    }

    public static float d(Bitmap bitmap, Bitmap bitmap2) {
        byte[] bArr;
        bitmap.getClass();
        bitmap2.getClass();
        RectF rectFA = a(bitmap2);
        if (rectFA == null) {
            return 0.0f;
        }
        float fMax = 96.0f / Math.max(bitmap.getWidth(), bitmap.getHeight());
        int iB = u06.b(bitmap.getWidth(), fMax, 2);
        int iB2 = u06.b(bitmap.getHeight(), fMax, 2);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iB, iB2, true);
        bitmapCreateScaledBitmap.getClass();
        Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmap2, iB, iB2, true);
        bitmapCreateScaledBitmap2.getClass();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapCreateScaledBitmap2.getRowBytes() * iB2);
        bitmapCreateScaledBitmap2.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        float fCenterX = rectFA.centerX() * fMax;
        double d = 0.0d;
        double d2 = 0.0d;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < iB2; i3++) {
            int i4 = 0;
            while (i4 < iB) {
                float f = fCenterX;
                int i5 = iB;
                if ((bArrArray[(bitmapCreateScaledBitmap2.getRowBytes() * i3) + i4] & 255) >= 200) {
                    int pixel = bitmapCreateScaledBitmap.getPixel(i4, i3);
                    bArr = bArrArray;
                    double d3 = d;
                    double d4 = ((pixel & 255) * 0.0722d) + (((pixel >> 8) & 255) * 0.7152d) + (((pixel >> 16) & 255) * 0.2126d);
                    if (i4 < f) {
                        d = d3 + d4;
                        i++;
                    } else {
                        d2 += d4;
                        i2++;
                        d = d3;
                    }
                } else {
                    bArr = bArrArray;
                }
                i4++;
                iB = i5;
                fCenterX = f;
                bArrArray = bArr;
            }
        }
        if (bitmapCreateScaledBitmap != bitmap) {
            bitmapCreateScaledBitmap.recycle();
        }
        if (bitmapCreateScaledBitmap2 != bitmap2) {
            bitmapCreateScaledBitmap2.recycle();
        }
        if (i == 0 || i2 == 0) {
            return 0.0f;
        }
        double d5 = d / i;
        double d6 = d2 / i2;
        return (float) ((d5 - d6) / Math.max(1.0d, (d5 + d6) / 2.0d));
    }

    public static File e(Context context) throws IOException {
        InputStream inputStream;
        Throwable th;
        BufferedInputStream bufferedInputStream;
        int i;
        File file = new File(context.getNoBackupFilesDir(), "poster");
        file.mkdirs();
        File file2 = new File(file, "modnet-v1.onnx");
        if (!file2.isFile() || file2.length() <= 1000000) {
            File file3 = new File(file, "modnet-v1.onnx.part");
            InputStream inputStreamOpen = context.getAssets().open("poster/modnet.aumn");
            try {
                inputStreamOpen.getClass();
                if (inputStreamOpen instanceof BufferedInputStream) {
                    try {
                        bufferedInputStream = (BufferedInputStream) inputStreamOpen;
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = inputStreamOpen;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            s38.w0(inputStream, th);
                            throw th3;
                        }
                    }
                } else {
                    bufferedInputStream = new BufferedInputStream(inputStreamOpen, 65536);
                }
                DataInputStream dataInputStream = new DataInputStream(bufferedInputStream);
                int i2 = 4;
                byte[] bArr = new byte[4];
                dataInputStream.readFully(bArr);
                try {
                    if (!new String(bArr, cx0.b).equals("AUMN")) {
                        throw new IllegalArgumentException("not a packed model");
                    }
                    if (h(dataInputStream) != 1) {
                        throw new IllegalArgumentException("unknown model version");
                    }
                    long jH = h(dataInputStream);
                    int iH = (int) h(dataInputStream);
                    ArrayList arrayList = new ArrayList(iH);
                    int i3 = 0;
                    while (i3 < iH) {
                        long jH2 = h(dataInputStream);
                        int iH2 = (int) h(dataInputStream);
                        int i4 = i3;
                        int iH3 = (int) h(dataInputStream);
                        int unsignedByte = dataInputStream.readUnsignedByte();
                        byte[] bArr2 = new byte[2];
                        dataInputStream.readFully(bArr2);
                        int i5 = ByteBuffer.wrap(bArr2).order(ByteOrder.LITTLE_ENDIAN).getShort() & 65535;
                        float[] fArr = new float[i5];
                        int i6 = 0;
                        while (i6 < i5) {
                            int i7 = i6;
                            byte[] bArr3 = new byte[i2];
                            dataInputStream.readFully(bArr3);
                            fArr[i7] = ByteBuffer.wrap(bArr3).order(ByteOrder.LITTLE_ENDIAN).getFloat();
                            i6 = i7 + 1;
                            i2 = 4;
                        }
                        float[] fArr2 = new float[iH3];
                        int i8 = 0;
                        while (i8 < iH3) {
                            float[] fArr3 = fArr2;
                            byte[] bArr4 = new byte[4];
                            dataInputStream.readFully(bArr4);
                            fArr3[i8] = ByteBuffer.wrap(bArr4).order(ByteOrder.LITTLE_ENDIAN).getFloat();
                            i8++;
                            fArr2 = fArr3;
                        }
                        float[] fArr4 = fArr2;
                        byte[] bArr5 = new byte[((iH2 * unsignedByte) + 7) / 8];
                        dataInputStream.readFully(bArr5);
                        arrayList.add(new ic6(jH2, iH2, iH3, unsignedByte, fArr, fArr4, bArr5));
                        i3 = i4 + 1;
                        i2 = 4;
                    }
                    int i9 = 8;
                    long jH3 = h(dataInputStream);
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file3), 65536);
                    try {
                        byte[] bArr6 = new byte[65536];
                        Iterator it = arrayList.iterator();
                        it.getClass();
                        long j = 0;
                        long j2 = 0;
                        while (it.hasNext()) {
                            Object next = it.next();
                            next.getClass();
                            ic6 ic6Var = (ic6) next;
                            int i10 = ic6Var.d;
                            long j3 = jH3;
                            int i11 = ic6Var.c;
                            int i12 = ic6Var.b;
                            long j4 = jH;
                            long j5 = ic6Var.a - j2;
                            while (j5 > 0) {
                                inputStream = inputStreamOpen;
                                int i13 = i11;
                                long j6 = j;
                                try {
                                    int iMin = (int) Math.min(j5, 65536L);
                                    dataInputStream.readFully(bArr6, 0, iMin);
                                    bufferedOutputStream.write(bArr6, 0, iMin);
                                    j5 -= iMin;
                                    inputStreamOpen = inputStream;
                                    j = j6;
                                    i11 = i13;
                                } catch (Throwable th4) {
                                    th = th4;
                                    Throwable th5 = th;
                                    try {
                                        throw th5;
                                    } catch (Throwable th6) {
                                        s38.w0(bufferedOutputStream, th5);
                                        throw th6;
                                    }
                                }
                            }
                            InputStream inputStream2 = inputStreamOpen;
                            int i14 = i11;
                            j += j5;
                            long j7 = j2 + j5;
                            int i15 = i12 / i14;
                            ByteBuffer byteBufferOrder = ByteBuffer.allocate(16384).order(ByteOrder.LITTLE_ENDIAN);
                            int i16 = (1 << i10) - 1;
                            long j8 = 0;
                            int i17 = 0;
                            while (i17 < i12) {
                                int i18 = i17;
                                int i19 = i16;
                                int i20 = (int) (j8 >>> 3);
                                int i21 = (int) (j8 & 7);
                                byte[] bArr7 = ic6Var.g;
                                int i22 = i15;
                                int i23 = (bArr7[i20] & 255) >>> i21;
                                int i24 = (i21 + i10 <= i9 || (i = i20 + 1) >= bArr7.length) ? i23 : i23 | ((bArr7[i] & 255) << (8 - i21));
                                j8 += i10;
                                byteBufferOrder.putFloat(ic6Var.f[Math.min(i18 / i22, i14 - 1)] * ic6Var.e[Math.min(i24 & i19, r6.length - 1)]);
                                if (!byteBufferOrder.hasRemaining()) {
                                    bufferedOutputStream.write(byteBufferOrder.array(), 0, byteBufferOrder.position());
                                    byteBufferOrder.clear();
                                }
                                i17 = i18 + 1;
                                i16 = i19;
                                i15 = i22;
                                i9 = 8;
                            }
                            bufferedOutputStream.write(byteBufferOrder.array(), 0, byteBufferOrder.position());
                            j2 = j7 + (i12 * 4);
                            inputStreamOpen = inputStream2;
                            jH3 = j3;
                            jH = j4;
                            i9 = 8;
                        }
                        inputStream = inputStreamOpen;
                        long j9 = jH;
                        long j10 = jH3 - j;
                        long j11 = j10;
                        while (j11 > 0) {
                            int iMin2 = (int) Math.min(j11, 65536L);
                            dataInputStream.readFully(bArr6, 0, iMin2);
                            bufferedOutputStream.write(bArr6, 0, iMin2);
                            j11 -= iMin2;
                        }
                        if (j2 + j10 != j9) {
                            throw new IllegalArgumentException("model size mismatch");
                        }
                        bufferedOutputStream.close();
                        inputStream.close();
                        if (!file3.renameTo(file2)) {
                            file2.delete();
                            file3.renameTo(file2);
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        inputStream = inputStreamOpen;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    th = th;
                    throw th;
                }
            } catch (Throwable th9) {
                th = th9;
                inputStream = inputStreamOpen;
            }
        }
        return file2;
    }

    public static OrtSession f(int i, Context context) {
        File fileE;
        context.getClass();
        OrtEnvironment environment = OrtEnvironment.getEnvironment();
        synchronized (b) {
            fileE = e(context);
        }
        OrtSession.SessionOptions sessionOptions = new OrtSession.SessionOptions();
        sessionOptions.setIntraOpNumThreads(i);
        sessionOptions.setInterOpNumThreads(1);
        sessionOptions.setOptimizationLevel(OrtSession.SessionOptions.OptLevel.ALL_OPT);
        try {
            sessionOptions.addConfigEntry("session.intra_op.allow_spinning", "0");
        } catch (Throwable unused) {
        }
        OrtSession ortSessionCreateSession = environment.createSession(fileE.getAbsolutePath(), sessionOptions);
        ortSessionCreateSession.getClass();
        return ortSessionCreateSession;
    }

    public static Bitmap g(Bitmap bitmap, Bitmap bitmap2) {
        Bitmap bitmap3;
        int[] iArr;
        int i;
        int i2;
        int i3;
        float[] fArr;
        float[] fArr2;
        int[] iArr2;
        int[] iArr3;
        int i4;
        int[] iArr4;
        int i5;
        int iMin;
        bitmap.getClass();
        bitmap2.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (bitmap2.getWidth() == width && bitmap2.getHeight() == height) {
            bitmap3 = bitmap2;
        } else {
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, width, height, true);
            bitmapCreateScaledBitmap.getClass();
            bitmap3 = bitmapCreateScaledBitmap;
        }
        int rowBytes = bitmap3.getRowBytes();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(rowBytes * height);
        bitmap3.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        int iMax = Math.max(1, width / 4);
        int iMax2 = Math.max(1, height / 4);
        Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmap, iMax, iMax2, true);
        bitmapCreateScaledBitmap2.getClass();
        int i6 = iMax * iMax2;
        int[] iArr5 = new int[i6];
        bitmapCreateScaledBitmap2.getPixels(iArr5, 0, iMax, 0, 0, iMax, iMax2);
        if (bitmapCreateScaledBitmap2 != bitmap) {
            bitmapCreateScaledBitmap2.recycle();
        }
        Bitmap bitmapCreateScaledBitmap3 = Bitmap.createScaledBitmap(bitmap3, iMax, iMax2, true);
        bitmapCreateScaledBitmap3.getClass();
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bitmapCreateScaledBitmap3.getRowBytes() * iMax2);
        bitmapCreateScaledBitmap3.copyPixelsToBuffer(byteBufferAllocate2);
        byte[] bArr = new byte[i6];
        int i7 = 0;
        while (i7 < iMax2) {
            System.arraycopy(byteBufferAllocate2.array(), bitmapCreateScaledBitmap3.getRowBytes() * i7, bArr, i7 * iMax, iMax);
            i7++;
            byteBufferAllocate2 = byteBufferAllocate2;
            jElapsedRealtime = jElapsedRealtime;
        }
        long j = jElapsedRealtime;
        if (bitmapCreateScaledBitmap3 != bitmap3) {
            bitmapCreateScaledBitmap3.recycle();
        }
        int[] iArr6 = new int[i6];
        int[] iArr7 = new int[i6];
        int[] iArr8 = new int[i6];
        int[] iArr9 = new int[i6];
        int[] iArr10 = new int[i6];
        int[] iArr11 = new int[i6];
        int[] iArr12 = new int[i6];
        int i8 = 0;
        while (true) {
            iArr = iArr6;
            if (i8 >= 2) {
                break;
            }
            int i9 = 0;
            while (i9 < i6) {
                int i10 = i8;
                int i11 = i9;
                int i12 = bArr[i9] & 255;
                int i13 = (i10 != 0 ? i12 > 12 : i12 < 243) ? 0 : 1024;
                int i14 = iArr5[i11];
                int i15 = i13;
                iArr7[i11] = ((i14 >> 16) & 255) * i15;
                iArr8[i11] = ((i14 >> 8) & 255) * i15;
                iArr9[i11] = (i14 & 255) * i15;
                iArr10[i11] = i15;
                i9 = i11 + 1;
                i8 = i10;
                rowBytes = rowBytes;
            }
            int i16 = i8;
            int i17 = rowBytes;
            r75.a(iMax, iMax2, 3, iArr7, iArr11);
            r75.a(iMax, iMax2, 3, iArr8, iArr11);
            r75.a(iMax, iMax2, 3, iArr9, iArr11);
            r75.a(iMax, iMax2, 3, iArr10, iArr11);
            int[] iArr13 = i16 == 0 ? iArr12 : iArr;
            int i18 = 0;
            while (i18 < i6) {
                int i19 = iArr10[i18];
                if (i19 <= 0) {
                    iMin = iArr5[i18] & 16777215;
                    iArr4 = iArr7;
                    i5 = i6;
                } else {
                    int i20 = i19 / 2;
                    iArr4 = iArr7;
                    i5 = i6;
                    iMin = Math.min(255, (iArr9[i18] + i20) / i19) | (Math.min(255, (iArr7[i18] + i20) / i19) << 16) | (Math.min(255, (iArr8[i18] + i20) / i19) << 8);
                }
                iArr13[i18] = iMin;
                i18++;
                i6 = i5;
                iArr7 = iArr4;
            }
            i8 = i16 + 1;
            iArr6 = iArr;
            rowBytes = i17;
        }
        int i21 = rowBytes;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        int i22 = width * 64;
        int[] iArr14 = new int[i22];
        int[] iArr15 = new int[i22];
        float[] fArr3 = new float[3];
        float[] fArr4 = new float[3];
        float f = iMax / width;
        float f2 = iMax2 / height;
        int i23 = 0;
        while (i23 < height) {
            int iMin2 = Math.min(64, height - i23);
            int i24 = iMax2;
            int i25 = iMax;
            int[] iArr16 = iArr14;
            int[] iArr17 = iArr12;
            bitmap.getPixels(iArr16, 0, width, 0, i23, width, iMin2);
            int i26 = 0;
            while (i26 < iMin2) {
                int i27 = i23 + i26;
                int i28 = 0;
                while (i28 < width) {
                    int i29 = bArrArray[(i27 * i21) + i28] & 255;
                    int i30 = (i26 * width) + i28;
                    int i31 = iArr16[i30];
                    Bitmap bitmap4 = bitmapCreateBitmap;
                    if (1 > i29 || i29 >= 255) {
                        i = i27;
                        i2 = i28;
                        i3 = i29;
                        fArr = fArr4;
                        fArr2 = fArr3;
                        iArr2 = iArr17;
                        iArr3 = iArr;
                        i4 = i26;
                    } else {
                        float f3 = (i28 + 0.5f) * f;
                        float f4 = (i27 + 0.5f) * f2;
                        d6.Y(iArr17, i25, i24, f3, f4, fArr3);
                        fArr = fArr4;
                        fArr2 = fArr3;
                        iArr2 = iArr17;
                        iArr3 = iArr;
                        d6.Y(iArr3, i25, i24, f3, f4, fArr);
                        float f5 = i29 / 255.0f;
                        i4 = i26;
                        i = i27;
                        float f6 = 1.0f;
                        i2 = i28;
                        float fA = um2.a(f5, 0.25f, 0.5f, 0.0f, 1.0f);
                        int i32 = 0;
                        int iB = 0;
                        while (i32 < 3) {
                            float f7 = f6;
                            float fA2 = v62.A((((i31 >> r39) & 255) - ((f7 - f5) * fArr[i32])) / Math.max(f5, 0.001f), 0.0f, 255.0f);
                            float f8 = fArr2[i32];
                            iB |= v62.B(k75.m0(((fA2 - f8) * fA) + f8), 0, 255) << (16 - (i32 * 8));
                            i32++;
                            i29 = i29;
                            f6 = f7;
                        }
                        i3 = i29;
                        i31 = iB;
                    }
                    iArr15[i30] = (i3 << 24) | (i31 & 16777215);
                    i28 = i2 + 1;
                    i26 = i4;
                    bitmapCreateBitmap = bitmap4;
                    i27 = i;
                    iArr = iArr3;
                    iArr17 = iArr2;
                    fArr3 = fArr2;
                    fArr4 = fArr;
                }
                float[] fArr5 = fArr4;
                i26++;
                iArr = iArr;
                iArr17 = iArr17;
                fArr3 = fArr3;
                fArr4 = fArr5;
            }
            Bitmap bitmap5 = bitmapCreateBitmap;
            bitmap5.setPixels(iArr15, 0, width, 0, i23, width, iMin2);
            i23 += iMin2;
            bitmapCreateBitmap = bitmap5;
            iMax = i25;
            iMax2 = i24;
            iArr14 = iArr16;
            iArr12 = iArr17;
            fArr3 = fArr3;
            fArr4 = fArr4;
        }
        Bitmap bitmap6 = bitmapCreateBitmap;
        if (bitmap3 != bitmap2) {
            bitmap3.recycle();
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j;
        StringBuilder sbU = u06.u("person layer ", width, "x", height, ": ");
        sbU.append(jElapsedRealtime2);
        sbU.append(" ms");
        Log.i("AuvalysCutout", sbU.toString());
        return bitmap6;
    }

    public static long h(DataInputStream dataInputStream) throws IOException {
        dataInputStream.readFully(new byte[4]);
        return ByteBuffer.wrap(r0).order(ByteOrder.LITTLE_ENDIAN).getInt() & 4294967295L;
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static dr1 i(float[] fArr, float[] fArr2, int i, int i2, Bitmap bitmap) {
        int i3;
        int i4;
        boolean z;
        ArrayList arrayList;
        int i5 = i * i2;
        byte[] bArr = new byte[i5];
        int i6 = 0;
        while (true) {
            i3 = 1;
            if (i6 >= i2) {
                break;
            }
            int i7 = i6 * i;
            for (int i8 = 0; i8 < i; i8++) {
                int i9 = i7 + i8;
                float f = fArr[i9];
                float f2 = 1.0f;
                float f3 = f < 0.08f ? 0.0f : f > 0.96f ? 1.0f : (f - 0.08f) / 0.88f;
                float f4 = fArr2[((i7 + i) - 1) - i8];
                if (f4 < 0.08f) {
                    f2 = 0.0f;
                } else if (f4 <= 0.96f) {
                    f2 = (f4 - 0.08f) / 0.88f;
                }
                bArr[i9] = (byte) v62.B(k75.m0(((float) Math.sqrt(f3 * f2)) * 255.0f), 0, 255);
            }
            i6++;
        }
        if (i5 == 0) {
            i4 = -1;
        } else {
            int[] iArr = new int[i5];
            int[] iArr2 = new int[i5];
            ArrayList arrayList2 = new ArrayList();
            int i10 = 0;
            while (i10 < i5) {
                if (iArr[i10] != 0 || (bArr[i10] & 255) <= 127) {
                    arrayList = arrayList2;
                } else {
                    arrayList = arrayList2;
                    arrayList.add(Integer.valueOf(d6.B(bArr, i, i2, i10, arrayList2.size() + 1, iArr, iArr2, true, true)));
                }
                i10++;
                arrayList2 = arrayList;
            }
            ArrayList arrayList3 = arrayList2;
            i4 = -1;
            if (arrayList3.size() > 1) {
                int iIntValue = ((Number) i81.U0(arrayList3)).intValue();
                int size = arrayList3.size() + 1;
                boolean[] zArr = new boolean[size];
                for (int i11 = 0; i11 < size; i11++) {
                    if (i11 > 0) {
                        int i12 = i11 - 1;
                        z = ((float) ((Number) arrayList3.get(i12)).intValue()) < ((float) i5) * 0.004f && ((Number) arrayList3.get(i12)).intValue() < iIntValue / 4;
                    }
                    zArr[i11] = z;
                }
                int i13 = 0;
                while (true) {
                    if (i13 >= size) {
                        break;
                    }
                    if (zArr[i13]) {
                        for (int i14 = 0; i14 < i5; i14++) {
                            if (zArr[iArr[i14]]) {
                                bArr[i14] = 0;
                            }
                        }
                        byte[] bArr2 = new byte[i5];
                        for (int i15 = 0; i15 < i2; i15++) {
                            for (int i16 = 0; i16 < i; i16++) {
                                if (zArr[iArr[(i15 * i) + i16]]) {
                                    int i17 = -2;
                                    while (true) {
                                        if (i17 < 3) {
                                            int i18 = -2;
                                            for (int i19 = 3; i18 < i19; i19 = 3) {
                                                int i20 = i15 + i17;
                                                int i21 = i16 + i18;
                                                if (i20 >= 0 && i20 < i2 && i21 >= 0 && i21 < i) {
                                                    bArr2[(i20 * i) + i21] = 1;
                                                }
                                                i18++;
                                            }
                                            i17++;
                                        }
                                    }
                                }
                            }
                        }
                        for (int i22 = 0; i22 < i5; i22++) {
                            if (bArr2[i22] == 1 && iArr[i22] == 0 && bArr[i22] != 0) {
                                bArr[i22] = 0;
                            }
                        }
                    } else {
                        i13++;
                    }
                }
            }
            Arrays.fill(iArr, 0, i5, 0);
            ArrayList arrayList4 = new ArrayList();
            for (int i23 = 0; i23 < i5; i23++) {
                if (iArr[i23] == 0 && (bArr[i23] & 255) <= 127) {
                    arrayList4.add(Integer.valueOf(d6.B(bArr, i, i2, i23, arrayList4.size() + 1, iArr, iArr2, false, false)));
                }
            }
            int size2 = arrayList4.size() + 1;
            boolean[] zArr2 = new boolean[size2];
            int i24 = 0;
            while (i24 < size2) {
                zArr2[i24] = i24 > 0 && ((float) ((Number) arrayList4.get(i24 + (-1))).intValue()) < ((float) i5) * 0.001f;
                i24++;
            }
            for (int i25 = 0; i25 < i; i25++) {
                zArr2[iArr[i25]] = false;
                zArr2[iArr[((i2 - 1) * i) + i25]] = false;
            }
            for (int i26 = 0; i26 < i2; i26++) {
                int i27 = i26 * i;
                zArr2[iArr[i27]] = false;
                zArr2[iArr[(i27 + i) - 1]] = false;
            }
            for (int i28 = 0; i28 < i5; i28++) {
                if (zArr2[iArr[i28]]) {
                    bArr[i28] = -1;
                }
            }
        }
        int i29 = 0;
        for (int i30 = 0; i30 < i5; i30++) {
            if ((bArr[i30] & 255) > 127) {
                i29++;
            }
        }
        if (i29 < i5 * 0.02f) {
            return new dr1(null, cr1.X);
        }
        Bitmap.Config config = Bitmap.Config.ALPHA_8;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, config);
        bitmapCreateBitmap.getClass();
        bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), config);
        bitmapCreateBitmap2.getClass();
        int i31 = 2;
        new Canvas(bitmapCreateBitmap2).drawBitmap(bitmapCreateBitmap, (Rect) null, new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), new Paint(2));
        bitmapCreateBitmap.recycle();
        int width = bitmapCreateBitmap2.getWidth();
        int height = bitmapCreateBitmap2.getHeight();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapCreateBitmap2.getRowBytes() * height);
        bitmapCreateBitmap2.copyPixelsToBuffer(byteBufferAllocate);
        int rowBytes = bitmapCreateBitmap2.getRowBytes();
        byte[] bArrArray = byteBufferAllocate.array();
        bArrArray.getClass();
        byte[] bArrCopyOf = Arrays.copyOf(bArrArray, bArrArray.length);
        int i32 = height - 1;
        int i33 = 1;
        while (i33 < i32) {
            int i34 = width - 1;
            int i35 = i3;
            while (i35 < i34) {
                int i36 = (i33 * rowBytes) + i35;
                int i37 = bArrArray[i36] & 255;
                if (i37 == 0 || i37 == 255) {
                    int i38 = (bArrArray[i36 - 1] & 255) + (bArrArray[i36 + 1] & 255) + (bArrArray[i36 - rowBytes] & 255) + (bArrArray[i36 + rowBytes] & 255);
                    if ((i37 != 0 || i38 != 0) && (i37 != 255 || i38 != 1020)) {
                        int i39 = 0;
                        int i40 = i4;
                        while (i40 < i31) {
                            int i41 = i4;
                            while (i41 < i31) {
                                i39 += bArrArray[fo0.e(i40, rowBytes, i36, i41)] & 255;
                                i41++;
                                i31 = 2;
                            }
                            i40++;
                            i31 = 2;
                        }
                        bArrCopyOf[i36] = (byte) (i39 / 9);
                    }
                }
                i35++;
                i31 = 2;
            }
            i33++;
            i31 = 2;
            i3 = 1;
        }
        bitmapCreateBitmap2.copyPixelsFromBuffer(ByteBuffer.wrap(bArrCopyOf));
        return new dr1(bitmapCreateBitmap2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0223 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01f4 A[Catch: all -> 0x0221, TryCatch #0 {all -> 0x0221, blocks: (B:79:0x01f0, B:81:0x01f4, B:84:0x0223, B:85:0x0228, B:86:0x0229, B:90:0x0234, B:91:0x023b, B:92:0x023c, B:97:0x0250, B:102:0x0261, B:101:0x025e, B:17:0x005f), top: B:112:0x005f, inners: #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static dr1 j(Context context, Bitmap bitmap, hc6 hc6Var, h13 h13Var) throws Throwable {
        Object tg7Var;
        int i;
        OrtSession ortSession;
        cr1 cr1Var;
        int i2;
        Iterator it;
        int i3;
        Object obj;
        StringBuilder sb;
        Context context2 = context;
        hc6 hc6Var2 = hc6Var;
        h13 h13Var2 = h13Var;
        cr1 cr1Var2 = cr1.Z;
        context2.getClass();
        bitmap.getClass();
        hc6Var2.getClass();
        if (!((Boolean) c.getValue()).booleanValue()) {
            return new dr1(null, cr1.h0);
        }
        try {
            tg7Var = Integer.valueOf(Process.getThreadPriority(Process.myTid()));
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = 0;
        }
        int iIntValue = ((Number) tg7Var).intValue();
        try {
            Process.setThreadPriority(10);
        } catch (Throwable unused) {
        }
        try {
            h13Var2.b(Float.valueOf(0.02f));
            try {
                try {
                    OrtSession ortSessionK = k(context2);
                    h13Var2.b(Float.valueOf(0.12f));
                    Object systemService = context2.getSystemService("activity");
                    ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                    Iterator it2 = ((activityManager != null && (activityManager.isLowRamDevice() || activityManager.getMemoryClass() < 192)) ? r55.Z(320, 256) : r55.Z(384, 320, 256)).iterator();
                    while (it2.hasNext()) {
                        int iIntValue2 = ((Number) it2.next()).intValue();
                        if (hc6Var2.a) {
                            throw new CancellationException();
                        }
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        float fMin = iIntValue2 / Math.min(width, height);
                        int iM0 = k75.m0((width * fMin) / 32.0f) * 32;
                        int iM02 = k75.m0((height * fMin) / 32.0f) * 32;
                        if (Math.max(iM0, iM02) > 1024) {
                            float fMax = 1024.0f / Math.max(iM0, iM02);
                            iM0 = ((int) ((iM0 * fMax) / 32.0f)) * 32;
                            iM02 = ((int) ((iM02 * fMax) / 32.0f)) * 32;
                        }
                        int iMax = Math.max(32, iM0);
                        int iMax2 = Math.max(32, iM02);
                        if (b(context2, iMax, iMax2)) {
                            try {
                                try {
                                    h13Var2.b(Float.valueOf(0.2f));
                                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                                    float[] fArrC = c(ortSessionK, bitmap, iMax, iMax2, false, hc6Var2);
                                    if (fArrC == null) {
                                        hc6Var2 = hc6Var;
                                    } else {
                                        try {
                                            h13Var2.b(Float.valueOf(0.55f));
                                            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                            hc6Var2 = hc6Var;
                                            float[] fArrC2 = c(ortSessionK, bitmap, iMax, iMax2, true, hc6Var2);
                                            if (fArrC2 != null) {
                                                h13Var2.b(Float.valueOf(0.92f));
                                                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                                                dr1 dr1VarI = i(fArrC, fArrC2, iMax, iMax2, bitmap);
                                                int width2 = bitmap.getWidth();
                                                int height2 = bitmap.getHeight();
                                                ortSession = ortSessionK;
                                                long j = jElapsedRealtime2 - jElapsedRealtime;
                                                i2 = iIntValue;
                                                it = it2;
                                                long j2 = jElapsedRealtime3 - jElapsedRealtime2;
                                                try {
                                                    try {
                                                        cr1Var = cr1Var2;
                                                        long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime3;
                                                        try {
                                                            obj = dr1VarI.b;
                                                            if (obj == null) {
                                                                obj = "ok";
                                                            }
                                                            sb = new StringBuilder();
                                                            i3 = iIntValue2;
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            i3 = iIntValue2;
                                                            if (hc6Var2.a) {
                                                                throw new CancellationException();
                                                            }
                                                            Log.w("AuvalysCutout", "cut-out at " + i3 + " failed, trying smaller", th);
                                                            System.gc();
                                                            context2 = context;
                                                            h13Var2 = h13Var;
                                                            iIntValue = i2;
                                                            it2 = it;
                                                            ortSessionK = ortSession;
                                                            cr1Var2 = cr1Var;
                                                        }
                                                        try {
                                                            sb.append("photo cut-out: ");
                                                            sb.append(width2);
                                                            sb.append("x");
                                                            sb.append(height2);
                                                            sb.append(", network ");
                                                            sb.append(iMax);
                                                            sb.append("x");
                                                            sb.append(iMax2);
                                                            sb.append(" twice (photo ");
                                                            sb.append(j);
                                                            sb.append(" ms, mirror ");
                                                            sb.append(j2);
                                                            sb.append(" ms), matte ");
                                                            sb.append(jElapsedRealtime4);
                                                            sb.append(" ms, result ");
                                                            sb.append(obj);
                                                            Log.i("AuvalysCutout", sb.toString());
                                                            try {
                                                                Process.setThreadPriority(i2);
                                                            } catch (Throwable unused2) {
                                                            }
                                                            return dr1VarI;
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            if (hc6Var2.a) {
                                                            }
                                                        }
                                                    } catch (CancellationException e) {
                                                        throw e;
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    cr1Var = cr1Var2;
                                                }
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            hc6Var2 = hc6Var;
                                            ortSession = ortSessionK;
                                            cr1Var = cr1Var2;
                                            i2 = iIntValue;
                                            it = it2;
                                            i3 = iIntValue2;
                                            if (hc6Var2.a) {
                                            }
                                        }
                                    }
                                } catch (CancellationException e2) {
                                    throw e2;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        } else {
                            context2 = context;
                            h13Var2 = h13Var;
                        }
                    }
                    int i4 = iIntValue;
                    dr1 dr1Var = new dr1(null, cr1Var2);
                    try {
                        Process.setThreadPriority(i4);
                    } catch (Throwable unused3) {
                    }
                    return dr1Var;
                } catch (Throwable th7) {
                    th = th7;
                    try {
                        Process.setThreadPriority(i);
                    } catch (Throwable unused4) {
                    }
                    throw th;
                }
            } catch (Throwable th8) {
                Log.w("AuvalysCutout", "model could not be loaded", th8);
                dr1 dr1Var2 = new dr1(null, th8 instanceof OutOfMemoryError ? cr1Var2 : cr1.Y);
                try {
                    Process.setThreadPriority(iIntValue);
                } catch (Throwable unused5) {
                }
                return dr1Var2;
            }
        } catch (Throwable th9) {
            th = th9;
            i = iIntValue;
        }
    }

    public static OrtSession k(Context context) {
        OrtSession ortSessionCreateSession;
        OrtSession ortSession = a;
        if (ortSession != null) {
            return ortSession;
        }
        synchronized (b) {
            ortSessionCreateSession = a;
            if (ortSessionCreateSession == null) {
                OrtEnvironment environment = OrtEnvironment.getEnvironment();
                int iB = v62.B(Runtime.getRuntime().availableProcessors() - 1, 1, 4);
                OrtSession.SessionOptions sessionOptions = new OrtSession.SessionOptions();
                sessionOptions.setIntraOpNumThreads(iB);
                sessionOptions.setInterOpNumThreads(1);
                sessionOptions.setOptimizationLevel(OrtSession.SessionOptions.OptLevel.ALL_OPT);
                ortSessionCreateSession = environment.createSession(e(context).getAbsolutePath(), sessionOptions);
                a = ortSessionCreateSession;
            }
        }
        ortSessionCreateSession.getClass();
        return ortSessionCreateSession;
    }
}
