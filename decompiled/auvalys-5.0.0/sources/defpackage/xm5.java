package defpackage;

import android.graphics.Bitmap;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xm5 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ an5 Y;

    public /* synthetic */ xm5(an5 an5Var, byte b) {
        this.X = b;
        this.Y = an5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x027f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0256 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0226 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018a A[Catch: all -> 0x016a, OutOfMemoryError -> 0x026b, TryCatch #15 {OutOfMemoryError -> 0x026b, all -> 0x016a, blocks: (B:64:0x0123, B:66:0x0151, B:68:0x015b, B:70:0x0163, B:79:0x0173, B:80:0x0182, B:82:0x018a, B:84:0x0196, B:86:0x019f, B:88:0x01d2, B:90:0x01d6, B:95:0x01f0, B:96:0x0202, B:98:0x020f, B:99:0x0211, B:108:0x0222, B:110:0x0224, B:111:0x0225, B:49:0x008f), top: B:173:0x0123 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019f A[Catch: all -> 0x016a, OutOfMemoryError -> 0x026b, TryCatch #15 {OutOfMemoryError -> 0x026b, all -> 0x016a, blocks: (B:64:0x0123, B:66:0x0151, B:68:0x015b, B:70:0x0163, B:79:0x0173, B:80:0x0182, B:82:0x018a, B:84:0x0196, B:86:0x019f, B:88:0x01d2, B:90:0x01d6, B:95:0x01f0, B:96:0x0202, B:98:0x020f, B:99:0x0211, B:108:0x0222, B:110:0x0224, B:111:0x0225, B:49:0x008f), top: B:173:0x0123 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01d6 A[Catch: all -> 0x016a, OutOfMemoryError -> 0x026b, TryCatch #15 {OutOfMemoryError -> 0x026b, all -> 0x016a, blocks: (B:64:0x0123, B:66:0x0151, B:68:0x015b, B:70:0x0163, B:79:0x0173, B:80:0x0182, B:82:0x018a, B:84:0x0196, B:86:0x019f, B:88:0x01d2, B:90:0x01d6, B:95:0x01f0, B:96:0x0202, B:98:0x020f, B:99:0x0211, B:108:0x0222, B:110:0x0224, B:111:0x0225, B:49:0x008f), top: B:173:0x0123 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x020f A[Catch: all -> 0x016a, OutOfMemoryError -> 0x026b, TryCatch #15 {OutOfMemoryError -> 0x026b, all -> 0x016a, blocks: (B:64:0x0123, B:66:0x0151, B:68:0x015b, B:70:0x0163, B:79:0x0173, B:80:0x0182, B:82:0x018a, B:84:0x0196, B:86:0x019f, B:88:0x01d2, B:90:0x01d6, B:95:0x01f0, B:96:0x0202, B:98:0x020f, B:99:0x0211, B:108:0x0222, B:110:0x0224, B:111:0x0225, B:49:0x008f), top: B:173:0x0123 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws SecurityException, IllegalArgumentException {
        char c;
        long j;
        fr6 fr6Var;
        fr6 fr6Var2;
        long j2;
        long jUptimeMillis;
        fr6 fr6Var3 = null;
        switch (this.X) {
            case 0:
                an5 an5Var = this.Y;
                Process.setThreadPriority(-2);
                char c2 = 3;
                Bitmap[] bitmapArr = new Bitmap[3];
                boolean z = false;
                fr6 fr6Var4 = null;
                fr6 fr6Var5 = null;
                wp6 wp6Var = null;
                int i = 0;
                long j3 = 0;
                while (!an5Var.f) {
                    zm5 zm5Var = an5Var.e;
                    byte b = 1;
                    if (zm5Var == 0) {
                        if (fr6Var5 != null) {
                            fr6Var5.h();
                        }
                        if (an5Var.g) {
                            an5Var.g = z;
                            an5Var.d.post(new xm5(an5Var, b));
                        }
                        synchronized (an5Var.c) {
                            if (an5Var.e == null && !an5Var.f) {
                                an5Var.c.wait();
                            }
                        }
                        fr6Var4 = fr6Var3;
                        fr6Var5 = fr6Var4;
                    } else {
                        if (fr6Var4 != zm5Var || fr6Var5 == null) {
                            if (fr6Var5 != null) {
                                try {
                                    fr6Var5.h();
                                } catch (OutOfMemoryError unused) {
                                    c = c2;
                                    Log.w("AuvalysPoster", "moving preview out of memory");
                                    if (fr6Var5 != null) {
                                    }
                                    an5Var.a.b();
                                    synchronized (an5Var.c) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    c = c2;
                                    Log.w("AuvalysPoster", "moving preview failed", th);
                                    if (fr6Var5 != null) {
                                    }
                                    synchronized (an5Var.c) {
                                    }
                                }
                            }
                            long jUptimeMillis2 = SystemClock.uptimeMillis();
                            c = c2;
                            try {
                                j = 0;
                                fr6 fr6Var6 = new fr6(an5Var.a, zm5Var.a, zm5Var.b, zm5Var.c, zm5Var.d, false, zm5Var.e, zm5Var.f);
                                try {
                                    long j4 = zm5Var.g;
                                    fp6 fp6Var = zm5Var.a;
                                    List list = fp6Var.c;
                                    or6 or6Var = fp6Var.a;
                                    wp6 wp6Var2 = new wp6(j4, list, or6Var.X, or6Var.Y, 30, fp6Var.h.j || !(zm5Var.b.c != null));
                                    try {
                                        long jUptimeMillis3 = SystemClock.uptimeMillis();
                                        try {
                                            Log.i("AuvalysPoster", "moving preview ready in " + (jUptimeMillis3 - jUptimeMillis2) + " ms (" + zm5Var.c + "x" + zm5Var.d + ", " + zm5Var.f + ")");
                                            j3 = jUptimeMillis3;
                                            fr6Var4 = zm5Var;
                                            fr6Var5 = fr6Var6;
                                            wp6Var = wp6Var2;
                                        } catch (OutOfMemoryError unused2) {
                                            j3 = jUptimeMillis3;
                                            fr6Var5 = fr6Var6;
                                            wp6Var = wp6Var2;
                                            Log.w("AuvalysPoster", "moving preview out of memory");
                                            if (fr6Var5 != null) {
                                            }
                                            an5Var.a.b();
                                            synchronized (an5Var.c) {
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            j3 = jUptimeMillis3;
                                            fr6Var5 = fr6Var6;
                                            wp6Var = wp6Var2;
                                            Log.w("AuvalysPoster", "moving preview failed", th);
                                            if (fr6Var5 != null) {
                                            }
                                            synchronized (an5Var.c) {
                                            }
                                        }
                                    } catch (OutOfMemoryError unused3) {
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                } catch (OutOfMemoryError unused4) {
                                    fr6Var5 = fr6Var6;
                                } catch (Throwable th4) {
                                    th = th4;
                                    fr6Var5 = fr6Var6;
                                }
                            } catch (OutOfMemoryError unused5) {
                                Log.w("AuvalysPoster", "moving preview out of memory");
                                if (fr6Var5 != null) {
                                    fr6Var5.h();
                                }
                                an5Var.a.b();
                                synchronized (an5Var.c) {
                                    if (an5Var.e == zm5Var) {
                                        fr6Var = null;
                                        an5Var.e = null;
                                    } else {
                                        fr6Var = null;
                                    }
                                }
                                fr6Var4 = fr6Var;
                                fr6Var3 = fr6Var4;
                                fr6Var5 = fr6Var3;
                                z = false;
                                c2 = c;
                            } catch (Throwable th5) {
                                th = th5;
                                Log.w("AuvalysPoster", "moving preview failed", th);
                                if (fr6Var5 != null) {
                                    fr6Var5.h();
                                }
                                synchronized (an5Var.c) {
                                    if (an5Var.e == zm5Var) {
                                        an5Var.e = null;
                                    }
                                }
                                fr6Var4 = null;
                                c2 = c;
                                fr6Var3 = null;
                                z = false;
                                fr6Var5 = null;
                            }
                        } else {
                            c = c2;
                            j = 0;
                        }
                        try {
                            long jUptimeMillis4 = SystemClock.uptimeMillis();
                            double d = jUptimeMillis4 - j3;
                            double dZ = v62.z(d / 1000.0d, 0.0d, 1.0d);
                            wp6Var.getClass();
                            wm5 wm5VarB = wp6Var.b(d, (float) ((3.0d - (2.0d * dZ)) * dZ * dZ));
                            Bitmap bitmapCreateBitmap = bitmapArr[i];
                            if (bitmapCreateBitmap != null) {
                                fr6Var2 = fr6Var4;
                                if (bitmapCreateBitmap.getWidth() != zm5Var.c || bitmapCreateBitmap.getHeight() != zm5Var.d || bitmapCreateBitmap.isRecycled()) {
                                    bitmapCreateBitmap = null;
                                }
                                if (bitmapCreateBitmap == null) {
                                }
                                i = (i + 1) % 3;
                                h13 h13Var = zm5Var.h;
                                fr6Var5.a(bitmapCreateBitmap, wm5VarB, h13Var == null ? (tq9) h13Var.b(Double.valueOf(d)) : null);
                                if (fr6Var5.y % 120 != 0) {
                                    j2 = jUptimeMillis4;
                                    Log.i("AuvalysPoster", "moving preview " + zm5Var.c + "x" + zm5Var.d + ": " + fr6Var5.j());
                                } else {
                                    j2 = jUptimeMillis4;
                                }
                                if (an5Var.e == zm5Var) {
                                    ym5 ym5Var = new ym5(new ti(bitmapCreateBitmap), wm5VarB, zm5Var.g, zm5Var.f == np7.h0);
                                    an5Var.g = true;
                                    an5Var.d.post(new g0((Object) an5Var, (Object) zm5Var, (Object) ym5Var, (byte) 25));
                                }
                                jUptimeMillis = 33 - (SystemClock.uptimeMillis() - j2);
                                if (jUptimeMillis <= j) {
                                    synchronized (an5Var.c) {
                                        if (an5Var.e == zm5Var && !an5Var.f) {
                                            an5Var.c.wait(jUptimeMillis);
                                        }
                                    }
                                }
                                c2 = c;
                                fr6Var4 = fr6Var2;
                                fr6Var3 = null;
                                z = false;
                            } else {
                                fr6Var2 = fr6Var4;
                            }
                            bitmapCreateBitmap = Bitmap.createBitmap(zm5Var.c, zm5Var.d, Bitmap.Config.ARGB_8888);
                            bitmapArr[i] = bitmapCreateBitmap;
                            bitmapCreateBitmap.getClass();
                            i = (i + 1) % 3;
                            h13 h13Var2 = zm5Var.h;
                            fr6Var5.a(bitmapCreateBitmap, wm5VarB, h13Var2 == null ? (tq9) h13Var2.b(Double.valueOf(d)) : null);
                            if (fr6Var5.y % 120 != 0) {
                            }
                            if (an5Var.e == zm5Var) {
                            }
                            jUptimeMillis = 33 - (SystemClock.uptimeMillis() - j2);
                            if (jUptimeMillis <= j) {
                            }
                            c2 = c;
                            fr6Var4 = fr6Var2;
                            fr6Var3 = null;
                            z = false;
                        } catch (OutOfMemoryError unused6) {
                            Log.w("AuvalysPoster", "moving preview out of memory");
                            if (fr6Var5 != null) {
                            }
                            an5Var.a.b();
                            synchronized (an5Var.c) {
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            Log.w("AuvalysPoster", "moving preview failed", th);
                            if (fr6Var5 != null) {
                            }
                            synchronized (an5Var.c) {
                            }
                        }
                    }
                }
                if (fr6Var5 != null) {
                    fr6Var5.h();
                }
                an5Var.d.post(new xm5(an5Var, (byte) 2));
                return;
            case 1:
                an5 an5Var2 = this.Y;
                if (an5Var2.e == null) {
                    an5Var2.b.b(null);
                    return;
                }
                return;
            default:
                this.Y.b.b(null);
                return;
        }
    }
}
