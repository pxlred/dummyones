package defpackage;

import ai.onnxruntime.OnnxTensor;
import ai.onnxruntime.OnnxTensorLike;
import ai.onnxruntime.OnnxValue;
import ai.onnxruntime.OrtEnvironment;
import ai.onnxruntime.OrtSession;
import android.app.Application;
import android.graphics.Bitmap;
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
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rr8 {
    public static final rr8 a = new rr8();
    public static final sw8 b = new sw8(new zg8((byte) 12));

    public static File a(Application application) throws IOException {
        InputStream inputStream;
        Throwable th;
        BufferedInputStream bufferedInputStream;
        int i;
        File file = new File(application.getNoBackupFilesDir(), "poster");
        file.mkdirs();
        File file2 = new File(file, "realesr-general-x4v3-v1.onnx");
        if (!file2.isFile() || file2.length() <= 1000000) {
            File file3 = new File(file, "realesr-general-x4v3-v1.onnx.part");
            InputStream inputStreamOpen = application.getAssets().open("poster/realesr.aumn");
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
                    if (c(dataInputStream) != 1) {
                        throw new IllegalArgumentException("unknown model version");
                    }
                    long jC = c(dataInputStream);
                    int iC = (int) c(dataInputStream);
                    ArrayList arrayList = new ArrayList(iC);
                    int i3 = 0;
                    while (i3 < iC) {
                        long jC2 = c(dataInputStream);
                        int iC2 = (int) c(dataInputStream);
                        int i4 = i3;
                        int iC3 = (int) c(dataInputStream);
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
                        float[] fArr2 = new float[iC3];
                        int i8 = 0;
                        while (i8 < iC3) {
                            float[] fArr3 = fArr2;
                            byte[] bArr4 = new byte[4];
                            dataInputStream.readFully(bArr4);
                            fArr3[i8] = ByteBuffer.wrap(bArr4).order(ByteOrder.LITTLE_ENDIAN).getFloat();
                            i8++;
                            fArr2 = fArr3;
                        }
                        float[] fArr4 = fArr2;
                        byte[] bArr5 = new byte[((iC2 * unsignedByte) + 7) / 8];
                        dataInputStream.readFully(bArr5);
                        arrayList.add(new qr8(jC2, iC2, iC3, unsignedByte, fArr, fArr4, bArr5));
                        i3 = i4 + 1;
                        i2 = 4;
                    }
                    int i9 = 8;
                    long jC3 = c(dataInputStream);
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
                            qr8 qr8Var = (qr8) next;
                            int i10 = qr8Var.d;
                            long j3 = jC3;
                            int i11 = qr8Var.c;
                            int i12 = qr8Var.b;
                            long j4 = jC;
                            long j5 = qr8Var.a - j2;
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
                                byte[] bArr7 = qr8Var.g;
                                int i22 = i15;
                                int i23 = (bArr7[i20] & 255) >>> i21;
                                int i24 = (i21 + i10 <= i9 || (i = i20 + 1) >= bArr7.length) ? i23 : i23 | ((bArr7[i] & 255) << (8 - i21));
                                j8 += i10;
                                byteBufferOrder.putFloat(qr8Var.f[Math.min(i18 / i22, i14 - 1)] * qr8Var.e[Math.min(i24 & i19, r6.length - 1)]);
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
                            jC3 = j3;
                            jC = j4;
                            i9 = 8;
                        }
                        inputStream = inputStreamOpen;
                        long j9 = jC;
                        long j10 = jC3 - j;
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

    public static long c(DataInputStream dataInputStream) throws IOException {
        dataInputStream.readFully(new byte[4]);
        return ByteBuffer.wrap(r0).order(ByteOrder.LITTLE_ENDIAN).getInt() & 4294967295L;
    }

    public final Bitmap b(Application application, Bitmap bitmap, int i, int i2, pr8 pr8Var, rm8 rm8Var) {
        File fileA;
        int i3;
        Bitmap bitmap2;
        int i4;
        bitmap.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int iB = v62.B(Runtime.getRuntime().availableProcessors() - 1, 1, 4);
        synchronized (this) {
            fileA = a(application);
        }
        OrtEnvironment environment = OrtEnvironment.getEnvironment();
        OrtSession.SessionOptions sessionOptions = new OrtSession.SessionOptions();
        sessionOptions.setIntraOpNumThreads(iB);
        sessionOptions.setInterOpNumThreads(1);
        sessionOptions.setOptimizationLevel(OrtSession.SessionOptions.OptLevel.ALL_OPT);
        try {
            sessionOptions.addConfigEntry("session.intra_op.allow_spinning", "0");
        } catch (Throwable unused) {
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i5 = width * 4;
        int i6 = height * 4;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i5, i6, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        int i7 = (width + 107) / 108;
        int i8 = 108;
        int i9 = (height + 107) / 108;
        int i10 = i7 * i9;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        OrtSession ortSessionCreateSession = environment.createSession(fileA.getAbsolutePath(), sessionOptions);
        try {
            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
            FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(196608).order(ByteOrder.nativeOrder()).asFloatBuffer();
            int[] iArr = new int[width * Math.min(height, 128)];
            float[] fArr = new float[786432];
            int[] iArr2 = new int[186624];
            OrtSession.RunOptions runOptions = new OrtSession.RunOptions();
            pr8Var.b = runOptions;
            long jElapsedRealtime4 = SystemClock.elapsedRealtime();
            int i11 = 0;
            int i12 = 0;
            while (i11 < i9) {
                int i13 = i11 * 108;
                int i14 = i13 - 10;
                int i15 = i12;
                int i16 = 0;
                while (i16 < i7) {
                    int i17 = i9;
                    if (pr8Var.a) {
                        throw new CancellationException();
                    }
                    int i18 = i16 * 108;
                    int i19 = i18 - 10;
                    int i20 = 0;
                    while (true) {
                        i4 = iB;
                        if (i20 >= 128) {
                            break;
                        }
                        int[] iArr3 = iArr;
                        int i21 = i7;
                        bitmap.getPixels(iArr3, 0, width, 0, v62.B(i14 + i20, 0, height - 1), width, 1);
                        int i22 = width;
                        int i23 = 0;
                        for (int i24 = 128; i23 < i24; i24 = 128) {
                            int i25 = i23;
                            int i26 = i5;
                            int i27 = iArr3[v62.B(i19 + i23, 0, i22 - 1)];
                            int i28 = (i20 * 128) + i25;
                            floatBufferAsFloatBuffer.put(i28, ((i27 >> 16) & 255) / 255.0f);
                            floatBufferAsFloatBuffer.put(16384 + i28, ((i27 >> 8) & 255) / 255.0f);
                            floatBufferAsFloatBuffer.put(32768 + i28, (i27 & 255) / 255.0f);
                            i23 = i25 + 1;
                            i20 = i20;
                            i5 = i26;
                        }
                        i20++;
                        width = i22;
                        iArr = iArr3;
                        iB = i4;
                        i7 = i21;
                    }
                    int i29 = i5;
                    int[] iArr4 = iArr;
                    int i30 = i7;
                    int i31 = width;
                    floatBufferAsFloatBuffer.rewind();
                    OnnxTensor onnxTensorCreateTensor = OnnxTensor.createTensor(environment, floatBufferAsFloatBuffer, new long[]{1, 3, 128, 128});
                    try {
                        Map<String, ? extends OnnxTensorLike> mapSingletonMap = Collections.singletonMap("input", onnxTensorCreateTensor);
                        mapSingletonMap.getClass();
                        OrtSession.Result resultRun = ortSessionCreateSession.run(mapSingletonMap, runOptions);
                        try {
                            if (pr8Var.a) {
                                throw new CancellationException();
                            }
                            OnnxValue onnxValue = resultRun.get(0);
                            onnxValue.getClass();
                            FloatBuffer floatBuffer = ((OnnxTensor) onnxValue).getFloatBuffer();
                            OrtSession.RunOptions runOptions2 = runOptions;
                            floatBuffer.get(fArr, 0, Math.min(786432, floatBuffer.remaining()));
                            r55.D(resultRun, null);
                            r55.D(onnxTensorCreateTensor, null);
                            int i32 = i8;
                            int iMin = Math.min(i32, i31 - i18) * 4;
                            int iMin2 = Math.min(i32, height - i13) * 4;
                            int i33 = 0;
                            while (i33 < iMin2) {
                                int i34 = i33 + 40;
                                int i35 = 0;
                                while (i35 < iMin) {
                                    float[] fArr2 = fArr;
                                    int i36 = (i34 * 512) + i35;
                                    int i37 = iMin;
                                    int i38 = i35;
                                    iArr2[(i33 * i37) + i38] = (v62.B((int) ((fArr2[i36 + 40] * 255.0f) + 0.5f), 0, 255) << 16) | (-16777216) | (v62.B((int) ((fArr2[i36 + 262184] * 255.0f) + 0.5f), 0, 255) << 8) | v62.B((int) ((fArr2[i36 + 524328] * 255.0f) + 0.5f), 0, 255);
                                    i35 = i38 + 1;
                                    iMin = i37;
                                    fArr = fArr2;
                                }
                                i33++;
                                iMin = iMin;
                            }
                            float[] fArr3 = fArr;
                            int i39 = iMin;
                            Bitmap bitmap3 = bitmapCreateBitmap;
                            int[] iArr5 = iArr2;
                            bitmap3.setPixels(iArr5, 0, i39, i16 * 432, i11 * 432, i39, iMin2);
                            int i40 = i15 + 1;
                            rm8Var.b(Float.valueOf((i40 * 0.97f) / i10));
                            i16++;
                            bitmapCreateBitmap = bitmap3;
                            i15 = i40;
                            width = i31;
                            iArr = iArr4;
                            iArr2 = iArr5;
                            i9 = i17;
                            iB = i4;
                            i7 = i30;
                            i5 = i29;
                            runOptions = runOptions2;
                            fArr = fArr3;
                            i8 = 108;
                        } finally {
                        }
                    } finally {
                    }
                }
                i11++;
                iArr = iArr;
                i12 = i15;
                iB = iB;
                fArr = fArr;
                i8 = 108;
            }
            int i41 = width;
            Bitmap bitmap4 = bitmapCreateBitmap;
            runOptions.close();
            pr8Var.b = null;
            long jElapsedRealtime5 = SystemClock.elapsedRealtime() - jElapsedRealtime4;
            Log.i("AuvalysPoster", "enhance HD network: " + i41 + "x" + height + " -> " + i5 + "x" + i6 + " in " + i10 + " tiles of 128 px on " + iB + " threads, " + (jElapsedRealtime5 / Math.max(1, i10)) + " ms/tile, " + k75.l0((jElapsedRealtime5 * 1000000.0d) / (i41 * height)) + " ms per megapixel, session " + jElapsedRealtime3 + " ms");
            r55.D(ortSessionCreateSession, null);
            if (pr8Var.a) {
                bitmap4.recycle();
                throw new CancellationException();
            }
            if (bitmap4.getWidth() == i) {
                i3 = i2;
                if (bitmap4.getHeight() == i3) {
                    bitmap2 = bitmap4;
                }
                rm8Var.b(Float.valueOf(1.0f));
                long jElapsedRealtime6 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                StringBuilder sbU = u06.u("enhance HD: ", i41, "x", height, " -> ");
                u06.v(i, i3, "x", " in ", sbU);
                sbU.append(jElapsedRealtime6);
                sbU.append(" ms");
                Log.i("AuvalysPoster", sbU.toString());
                return bitmap2;
            }
            i3 = i2;
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap4, i, i3, true);
            if (bitmapCreateScaledBitmap != bitmap4) {
                bitmap4.recycle();
            }
            bitmapCreateScaledBitmap.getClass();
            bitmap2 = bitmapCreateScaledBitmap;
            rm8Var.b(Float.valueOf(1.0f));
            long jElapsedRealtime62 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            StringBuilder sbU2 = u06.u("enhance HD: ", i41, "x", height, " -> ");
            u06.v(i, i3, "x", " in ", sbU2);
            sbU2.append(jElapsedRealtime62);
            sbU2.append(" ms");
            Log.i("AuvalysPoster", sbU2.toString());
            return bitmap2;
        } finally {
        }
    }
}
