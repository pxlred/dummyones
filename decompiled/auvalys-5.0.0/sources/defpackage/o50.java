package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.app.Notification;
import android.graphics.Bitmap;
import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.core.db.AuvalysDatabase;
import com.auvalys.music.feature.recognition.RecognitionService;
import com.auvalys.music.playback.PlaybackService;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o50 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public Object k0;
    public Object l0;
    public Object m0;
    public Object n0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o50(a86 a86Var, um umVar, b86 b86Var, zq5 zq5Var, zq5 zq5Var2, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 6;
        this.k0 = a86Var;
        this.l0 = umVar;
        this.m0 = b86Var;
        this.n0 = zq5Var;
        this.o0 = zq5Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object A(Object obj) {
        Bitmap bitmap;
        dl3 dl3Var;
        File file;
        File file2;
        Bitmap bitmap2;
        dl3 dl3Var2;
        it6 it6Var = (it6) this.n0;
        byte b = this.j0;
        jp6 gp6Var = null;
        Object[] objArr = 0;
        byte b2 = 1;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            this.j0 = (byte) 1;
            it6Var.getClass();
            obj = rr5.x0(w32.a, new xs6(it6Var, objArr == true ? 1 : 0, b2), this);
            if (obj != jm1Var) {
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            file2 = (File) this.m0;
            dl3Var2 = (dl3) this.l0;
            bitmap2 = (Bitmap) this.k0;
            x32.R(obj);
            if (!((Boolean) obj).booleanValue()) {
                file = file2;
                dl3Var = dl3Var2;
                bitmap = bitmap2;
                b2 = 0;
                file2 = file;
                bitmap2 = bitmap;
                dl3Var2 = dl3Var;
            }
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            if (b2 != 0) {
                gp6Var = new gp6((tm5) this.o0, file2, dl3Var2.X, dl3Var2 == dl3.PNG ? bs9.PNG : bs9.JPEG);
            }
            it6Var.o(gp6Var);
            return dj9.a;
        }
        x32.R(obj);
        bitmap = (Bitmap) obj;
        dl3Var = it6Var.s().l == im2.Y ? dl3.PNG : dl3.JPEG;
        file = new File(it6Var.k0(), u06.n(u06.m("Auvalys-Poster-", new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(new Date())), ".", dl3Var.Y));
        if (bitmap != null) {
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            l5 l5Var = new l5(file, this.n0, (Object) bitmap, (Object) dl3Var, (ek1) null, (byte) 7);
            this.k0 = bitmap;
            this.l0 = dl3Var;
            this.m0 = file;
            this.j0 = (byte) 2;
            obj = rr5.x0(mw1Var, l5Var, this);
            if (obj != jm1Var) {
                file2 = file;
                bitmap2 = bitmap;
                dl3Var2 = dl3Var;
                if (!((Boolean) obj).booleanValue()) {
                }
                if (bitmap2 != null) {
                }
                if (b2 != 0) {
                }
                it6Var.o(gp6Var);
                return dj9.a;
            }
            return jm1Var;
        }
        b2 = 0;
        file2 = file;
        bitmap2 = bitmap;
        dl3Var2 = dl3Var;
        if (bitmap2 != null) {
        }
        if (b2 != 0) {
        }
        it6Var.o(gp6Var);
        return dj9.a;
    }

    private final Object B(Object obj) {
        Notification notificationC;
        Integer num;
        za7 za7Var;
        String str;
        String str2;
        RecognitionService recognitionService;
        RecognitionService recognitionService2 = (RecognitionService) this.o0;
        byte b = this.j0;
        byte b2 = 2;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        try {
        } catch (cb7 e) {
            int iOrdinal = e.X.ordinal();
            if (iOrdinal == 0) {
                num = new Integer(R.string.recognition_error_permission);
            } else if (iOrdinal == 1) {
                num = new Integer(R.string.recognition_error_microphone);
            } else if (iOrdinal == 2) {
                num = new Integer(R.string.recognition_error_network);
            } else if (iOrdinal == 3) {
                num = new Integer(R.string.recognition_error_busy);
            } else if (iOrdinal == 4) {
                num = new Integer(R.string.recognition_error_unavailable);
            } else {
                if (iOrdinal != 5) {
                    k91.d();
                    return null;
                }
                num = null;
            }
            String string = recognitionService2.getString(R.string.recognition_notif_failed);
            string.getClass();
            notificationC = recognitionService2.c(string, num != null ? recognitionService2.getString(num.intValue()) : null, null, null);
        } catch (pa9 unused) {
            String string2 = recognitionService2.getString(R.string.recognition_notif_failed);
            string2.getClass();
            notificationC = recognitionService2.c(string2, null, null, null);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused2) {
            String string3 = recognitionService2.getString(R.string.recognition_notif_failed);
            string3.getClass();
            notificationC = recognitionService2.c(string3, null, null, null);
        }
        if (b == 0) {
            x32.R(obj);
            c07 c07Var = new c07(recognitionService2, ek1Var, b2);
            this.j0 = (byte) 1;
            obj = c0a.w(120000L, c07Var, this);
            if (obj == jm1Var) {
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = (String) this.n0;
            str = (String) this.m0;
            recognitionService = (RecognitionService) this.l0;
            za7Var = (za7) this.k0;
            x32.R(obj);
            int i = RecognitionService.Z;
            notificationC = recognitionService.c(str, str2, (Bitmap) obj, za7Var);
            int i2 = RecognitionService.Z;
            try {
                recognitionService2.stopForeground(1);
            } catch (Throwable unused3) {
            }
            try {
                new xw5(recognitionService2).a(7102, notificationC);
            } catch (SecurityException unused4) {
            }
            recognitionService2.stopSelf();
            return dj9.a;
        }
        x32.R(obj);
        za7 za7Var2 = (za7) obj;
        if (za7Var2 == null) {
            String string4 = recognitionService2.getString(R.string.recognition_notif_no_match);
            string4.getClass();
            notificationC = recognitionService2.c(string4, recognitionService2.getString(R.string.recognition_no_match_hint), null, null);
            int i22 = RecognitionService.Z;
            recognitionService2.stopForeground(1);
            new xw5(recognitionService2).a(7102, notificationC);
            recognitionService2.stopSelf();
            return dj9.a;
        }
        String str3 = za7Var2.c;
        String str4 = za7Var2.d;
        this.k0 = za7Var2;
        this.l0 = recognitionService2;
        this.m0 = str3;
        this.n0 = str4;
        this.j0 = (byte) 2;
        int i3 = RecognitionService.Z;
        Object objA = recognitionService2.a(za7Var2, this);
        if (objA != jm1Var) {
            obj = objA;
            za7Var = za7Var2;
            str = str3;
            str2 = str4;
            recognitionService = recognitionService2;
            int i4 = RecognitionService.Z;
            notificationC = recognitionService.c(str, str2, (Bitmap) obj, za7Var);
            int i222 = RecognitionService.Z;
            recognitionService2.stopForeground(1);
            new xw5(recognitionService2).a(7102, notificationC);
            recognitionService2.stopSelf();
            return dj9.a;
        }
        return jm1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0092 A[Catch: Exception -> 0x0024, z08 -> 0x0027, CancellationException -> 0x00c1, LOOP:0: B:30:0x008c->B:32:0x0092, LOOP_END, TryCatch #1 {CancellationException -> 0x00c1, blocks: (B:7:0x0020, B:29:0x0074, B:30:0x008c, B:32:0x0092, B:33:0x00a0, B:15:0x003a, B:25:0x005d, B:21:0x0048), top: B:45:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object E(Object obj) {
        m28 m28Var;
        m28 m28Var2;
        s28 s28Var;
        m28 m28Var3;
        Object h28Var;
        Iterator it;
        m28 m28Var4 = (m28) this.o0;
        byte b = this.j0;
        jm1 jm1Var = jm1.X;
        try {
            if (b == 0) {
                x32.R(obj);
                try {
                    js5 js5Var = js5.E0;
                    bq bqVar = m28Var4.b;
                    String str = m28Var4.c;
                    this.k0 = m28Var4;
                    this.l0 = m28Var4;
                    this.j0 = (byte) 1;
                    obj = js5Var.C(bqVar, str, this);
                    if (obj != jm1Var) {
                        m28Var = m28Var4;
                        m28Var2 = m28Var;
                    }
                    return jm1Var;
                } catch (z08 e) {
                    e = e;
                    h28Var = new h28(e.X);
                    m28Var = m28Var4;
                    m28Var.d.setValue(h28Var);
                    return dj9.a;
                } catch (Exception unused) {
                    h28Var = new h28(m18.h0);
                    m28Var = m28Var4;
                    m28Var.d.setValue(h28Var);
                    return dj9.a;
                }
            }
            if (b != 1) {
                if (b != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                m28Var4 = (m28) this.n0;
                m28Var = (m28) this.m0;
                m28Var3 = (m28) this.l0;
                s28Var = (s28) this.k0;
                try {
                    x32.R(obj);
                    m28Var4.e.setValue((String) obj);
                    List list = s28Var.d;
                    ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                    it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(l6a.G((u28) it.next()));
                    }
                    h28Var = new j28(s28Var, arrayList);
                } catch (z08 e2) {
                    e = e2;
                    m28Var4 = m28Var3;
                    h28Var = new h28(e.X);
                    m28Var = m28Var4;
                    m28Var.d.setValue(h28Var);
                    return dj9.a;
                } catch (Exception unused2) {
                    m28Var4 = m28Var3;
                    h28Var = new h28(m18.h0);
                    m28Var = m28Var4;
                    m28Var.d.setValue(h28Var);
                    return dj9.a;
                }
                m28Var.d.setValue(h28Var);
                return dj9.a;
            }
            m28Var = (m28) this.l0;
            m28Var2 = (m28) this.k0;
            try {
                x32.R(obj);
            } catch (z08 e3) {
                e = e3;
                m28Var4 = m28Var2;
                h28Var = new h28(e.X);
                m28Var = m28Var4;
                m28Var.d.setValue(h28Var);
                return dj9.a;
            } catch (Exception unused3) {
                m28Var4 = m28Var2;
                h28Var = new h28(m18.h0);
                m28Var = m28Var4;
                m28Var.d.setValue(h28Var);
                return dj9.a;
            }
            s28 s28Var2 = (s28) obj;
            this.k0 = s28Var2;
            this.l0 = m28Var2;
            this.m0 = m28Var;
            this.n0 = m28Var4;
            this.j0 = (byte) 2;
            Object objA = m28Var4.a(this);
            if (objA != jm1Var) {
                obj = objA;
                s28Var = s28Var2;
                m28Var3 = m28Var2;
                m28Var4.e.setValue((String) obj);
                List list2 = s28Var.d;
                ArrayList arrayList2 = new ArrayList(j81.r0(list2, 10));
                it = list2.iterator();
                while (it.hasNext()) {
                }
                h28Var = new j28(s28Var, arrayList2);
                m28Var.d.setValue(h28Var);
                return dj9.a;
            }
            return jm1Var;
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:22:0x0072, B:27:0x008d], limit reached: 41 */
    /* JADX WARN: Path cross not found for [B:27:0x008d, B:22:0x0072], limit reached: 41 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0083 A[Catch: all -> 0x0026, PHI: r1 r4 r7 r8
      0x0083: PHI (r1v4 java.lang.Object) = (r1v3 java.lang.Object), (r1v8 java.lang.Object) binds: [B:23:0x0080, B:15:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x0083: PHI (r4v7 ??) = (r4v12 ??), (r4v13 ??) binds: [B:23:0x0080, B:15:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x0083: PHI (r7v4 ??) = (r7v9 ??), (r7v10 ??) binds: [B:23:0x0080, B:15:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x0083: PHI (r8v3 ks2) = (r8v2 ks2), (r8v7 ks2) binds: [B:23:0x0080, B:15:0x003d] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0026, blocks: (B:15:0x003d, B:25:0x0083, B:22:0x0072, B:27:0x008d, B:8:0x0022), top: B:44:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #1 {all -> 0x0026, blocks: (B:15:0x003d, B:25:0x0083, B:22:0x0072, B:27:0x008d, B:8:0x0022), top: B:44:0x000c }] */
    /* JADX WARN: Type inference failed for: r11v2, types: [df1] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2, types: [rv0] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object, rv0] */
    /* JADX WARN: Type inference failed for: r4v9, types: [rv0] */
    /* JADX WARN: Type inference failed for: r7v1, types: [tc7] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, tc7] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object, tc7] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x008b -> B:22:0x0072). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x009e -> B:22:0x0072). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object F(Object obj) throws Throwable {
        ?? tc7Var;
        ks2 ks2Var;
        Object objG;
        hg0 hg0Var;
        tc7 tc7Var2;
        Object objG2;
        f13 f13Var = (f13) this.o0;
        byte b = this.j0;
        ?? r4 = 1;
        jm1 jm1Var = jm1.X;
        try {
            if (b == 0) {
                x32.R(obj);
                ks2Var = (ks2) this.n0;
                tc7Var = new tc7((byte) 4, false);
                tc7Var.Y = new v58();
                hg0 hg0VarC = rr5.c(1, null, null, 6);
                try {
                    objG = tc7Var.G(hg0VarC, f13Var);
                    this.n0 = ks2Var;
                    this.l0 = tc7Var;
                    this.m0 = hg0VarC;
                    this.k0 = objG;
                    this.j0 = (byte) 1;
                    if (ks2Var.h(objG, this) != jm1Var) {
                        hg0Var = hg0VarC;
                        tc7Var2 = tc7Var;
                    }
                    return jm1Var;
                } catch (Throwable th) {
                    th = th;
                    r4 = hg0VarC;
                    ?? r11 = (df1) tc7Var.Y;
                    if (r11 != 0) {
                        r11.r(r4);
                    }
                    df1 df1Var = (df1) tc7Var.Y;
                    if (df1Var == null) {
                        qt6.b("Called dispose on a manager that has been disposed of");
                    }
                    df1Var.e();
                    tc7Var.Y = null;
                    throw th;
                }
            }
            if (b != 1) {
                if (b == 2) {
                    objG = this.k0;
                    rv0 rv0Var = (rv0) this.m0;
                    tc7 tc7Var3 = (tc7) this.l0;
                    ks2Var = (ks2) this.n0;
                    x32.R(obj);
                    r4 = rv0Var;
                    tc7Var = tc7Var3;
                    objG2 = tc7Var.G(r4, f13Var);
                    hg0Var = r4;
                    tc7Var2 = tc7Var;
                    if (!tt3.o0(objG2, objG)) {
                        this.n0 = ks2Var;
                        this.l0 = tc7Var;
                        this.m0 = r4;
                        this.k0 = objG2;
                        this.j0 = (byte) 3;
                        if (ks2Var.h(objG2, this) != jm1Var) {
                            objG = objG2;
                            hg0Var = r4;
                            tc7Var2 = tc7Var;
                        }
                        return jm1Var;
                    }
                } else if (b != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            objG = this.k0;
            ?? r42 = (rv0) this.m0;
            tc7 tc7Var4 = (tc7) this.l0;
            ks2Var = (ks2) this.n0;
            x32.R(obj);
            hg0Var = r42;
            tc7Var2 = tc7Var4;
            this.n0 = ks2Var;
            this.l0 = tc7Var2;
            this.m0 = hg0Var;
            this.k0 = objG;
            this.j0 = (byte) 2;
            Object objN = hg0Var.n(this);
            r4 = hg0Var;
            tc7Var = tc7Var2;
            if (objN == jm1Var) {
                objG2 = tc7Var.G(r4, f13Var);
                hg0Var = r4;
                tc7Var2 = tc7Var;
                if (!tt3.o0(objG2, objG)) {
                }
                this.n0 = ks2Var;
                this.l0 = tc7Var2;
                this.m0 = hg0Var;
                this.k0 = objG;
                this.j0 = (byte) 2;
                Object objN2 = hg0Var.n(this);
                r4 = hg0Var;
                tc7Var = tc7Var2;
                if (objN2 == jm1Var) {
                }
            }
            return jm1Var;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:0|2|(1:(1:(3:6|75|76)(2:7|8))(1:9))(9:10|77|11|(1:13)(3:16|(1:18)(1:19)|(1:21)(4:22|(5:25|(1:27)(1:28)|(1:89)(3:86|32|90)|87|23)|84|35))|36|(1:39)|40|(1:43)|73)|44|82|45|(1:47)|50|(2:53|51)|83|54|78|55|56|(1:58)|59|68|(1:70)|71|(3:74|75|76)|73|(2:(0)|(1:81))) */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x010d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x019f, code lost:
    
        r0 = new defpackage.tg7(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [tg7] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object H(Object obj) {
        ?? tg7Var;
        HashMap map;
        ka4 ka4Var;
        Map map2;
        String strJ;
        wh5 wh5Var;
        File file;
        wh5 wh5Var2;
        String string;
        File file2;
        FileOutputStream fileOutputStream;
        jv8 jv8Var = (jv8) this.o0;
        qc6 qc6Var = (qc6) this.n0;
        bq bqVar = qc6Var.a;
        byte b = this.j0;
        jm1 jm1Var = jm1.X;
        try {
            if (b == 0) {
                x32.R(obj);
                bqVar.getClass();
                File file3 = new File(new File(bqVar.a.getFilesDir(), "sync"), "playlist-map.json");
                ka4 ka4Var2 = new ka4(file3);
                try {
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (file3.exists()) {
                    h34 h34VarD = ((p34) ka4Var2.Z).d(kp2.A0(file3, cx0.a));
                    x34 x34Var = h34VarD instanceof x34 ? (x34) h34VarD : null;
                    if (x34Var == null) {
                        map = new HashMap();
                    } else {
                        tg7Var = new HashMap();
                        for (Map.Entry entry : x34Var.X.entrySet()) {
                            String str = (String) entry.getKey();
                            h34 h34Var = (h34) entry.getValue();
                            c44 c44Var = h34Var instanceof c44 ? (c44) h34Var : null;
                            if (c44Var != null && (strJ = kl8.j(c44Var)) != null) {
                                tg7Var.put(str, strJ);
                            }
                        }
                        map = tg7Var;
                    }
                } else {
                    map = new HashMap();
                }
                if (ug7.a(map) != null) {
                    map = new HashMap();
                }
                HashMap map3 = map;
                String string2 = bqVar.a.getString(R.string.sync_default_playlist);
                string2.getClass();
                AuvalysDatabase auvalysDatabaseA = bqVar.a();
                ip2 ip2Var = new ip2((byte) 1, null, qc6Var, jv8Var, map3, string2);
                this.k0 = ka4Var2;
                this.l0 = map3;
                this.j0 = (byte) 1;
                Object objT0 = mj7.T0(auvalysDatabaseA, ip2Var, this);
                if (objT0 != jm1Var) {
                    ka4Var = ka4Var2;
                    obj = objT0;
                    map2 = map3;
                }
                return jm1Var;
            }
            if (b != 1) {
                if (b != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wh5Var2 = (wh5) this.m0;
                x32.R(obj);
                Log.i("AuvalysSync", "merged: " + wh5Var2);
                return wh5Var2;
            }
            map2 = (Map) this.l0;
            ka4Var = (ka4) this.k0;
            x32.R(obj);
            byte[] bytes = string.getBytes(cx0.a);
            bytes.getClass();
            fileOutputStream.write(bytes);
            fileOutputStream.getFD().sync();
            fileOutputStream.close();
            if (!file2.renameTo(file)) {
                file.delete();
                file2.renameTo(file);
            }
            Object tg7Var2 = dj9.a;
            Throwable thA = ug7.a(tg7Var2);
            if (thA != null) {
                Log.w("AuvalysSync", "mapping not saved: ".concat(thA.getClass().getSimpleName()));
            }
            Map map4 = jv8Var.g;
            this.k0 = null;
            this.l0 = null;
            this.m0 = wh5Var;
            this.j0 = (byte) 2;
            if (qc6Var.a(map4, this) != jm1Var) {
                wh5Var2 = wh5Var;
                Log.i("AuvalysSync", "merged: " + wh5Var2);
                return wh5Var2;
            }
            return jm1Var;
        } finally {
        }
        wh5Var = (wh5) obj;
        file = (File) ka4Var.Y;
        map2.getClass();
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            String str3 = (String) entry2.getValue();
            str2.getClass();
            c44 c44VarB = i34.b(str3);
            c44VarB.getClass();
        }
        string = new x34(linkedHashMap).toString();
        file2 = new File(file.getParentFile(), file.getName() + ".tmp");
        fileOutputStream = new FileOutputStream(file2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final List I(ArrayList arrayList, List list, List list2) {
        String[] strArr = new String[arrayList.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            strArr[((Number) it.next()).intValue()] = i81.M0(i, list2);
            i++;
        }
        return rt.g1(strArr);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:6|(3:98|7|71)|76|(1:78)|92|79|80|(1:85)|86|87) */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object s(Object obj) {
        Throwable th;
        File file;
        uk5 uk5Var;
        Object tg7Var;
        Throwable thA;
        ScheduledFuture scheduledFuture;
        Object tg7Var2;
        im1 im1Var = (im1) this.k0;
        jm1 jm1Var = jm1.X;
        byte b = this.j0;
        if (b == 0) {
            x32.R(obj);
            File file2 = (File) this.o0;
            try {
                if (file2.exists()) {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2), cx0.a), 8192);
                    try {
                        gx7 gx7VarB0 = nx7.b0(new tt(bufferedReader, (byte) 2));
                        synchronized (uk5.b) {
                            uk5.c.e(gx7VarB0);
                        }
                        bufferedReader.close();
                    } finally {
                    }
                }
                tg7Var2 = dj9.a;
            } catch (Throwable th2) {
                tg7Var2 = new tg7(th2);
            }
            Throwable thA2 = ug7.a(tg7Var2);
            if (thA2 != null) {
                Log.w("MixBook", "graph file unreadable", thA2);
            }
            id3 id3VarD = ((bq) this.l0).a().D();
            long jCurrentTimeMillis = System.currentTimeMillis() - 1209600000;
            this.k0 = im1Var;
            this.m0 = null;
            this.j0 = (byte) 1;
            obj = sd0.V(this, new y5(jCurrentTimeMillis, (byte) 10), id3VarD.a, true, false);
            if (obj == jm1Var) {
                return jm1Var;
            }
        } else {
            if (b != 1) {
                if (b != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                file = (File) this.m0;
                try {
                    x32.R(obj);
                    tg7Var = dj9.a;
                } catch (Throwable th3) {
                    th = th3;
                    tg7Var = new tg7(th);
                    thA = ug7.a(tg7Var);
                    if (thA != null) {
                    }
                    kp2.B0(file, "1", cx0.a);
                    uk5 uk5Var2 = uk5.a;
                    scheduledFuture = uk5.f;
                    if (scheduledFuture != null) {
                    }
                    uk5 uk5Var3 = uk5.a;
                    uk5.h++;
                    return dj9.a;
                }
                thA = ug7.a(tg7Var);
                if (thA != null) {
                    Log.w("MixBook", "related import failed", thA);
                }
                kp2.B0(file, "1", cx0.a);
                uk5 uk5Var22 = uk5.a;
                scheduledFuture = uk5.f;
                if (scheduledFuture != null || scheduledFuture.isDone()) {
                    uk5.f = uk5.g.schedule(new kg((byte) 11), 10L, TimeUnit.SECONDS);
                }
                uk5 uk5Var32 = uk5.a;
                uk5.h++;
                return dj9.a;
            }
            x32.R(obj);
        }
        List<ih6> list = (List) obj;
        synchronized (uk5.b) {
            try {
                for (ih6 ih6Var : list) {
                    HashMap map = uk5.d;
                    String str = ih6Var.a;
                    Long l = (Long) map.get(str);
                    map.put(str, new Long(Math.max(l != null ? l.longValue() : 0L, ih6Var.b)));
                }
            } finally {
            }
        }
        File file3 = new File(((PlaybackService) this.n0).getFilesDir(), "mix_graph.imported");
        if (!file3.exists()) {
            bq bqVar = (bq) this.l0;
            try {
                uk5Var = uk5.a;
                this.k0 = im1Var;
                this.m0 = file3;
                this.j0 = (byte) 2;
            } catch (Throwable th4) {
                th = th4;
                file = file3;
                tg7Var = new tg7(th);
                thA = ug7.a(tg7Var);
                if (thA != null) {
                }
                kp2.B0(file, "1", cx0.a);
                uk5 uk5Var222 = uk5.a;
                scheduledFuture = uk5.f;
                if (scheduledFuture != null) {
                }
                uk5 uk5Var322 = uk5.a;
                uk5.h++;
                return dj9.a;
            }
            if (uk5Var.a(bqVar, this) != jm1Var) {
                file = file3;
                tg7Var = dj9.a;
                thA = ug7.a(tg7Var);
                if (thA != null) {
                }
                kp2.B0(file, "1", cx0.a);
                uk5 uk5Var2222 = uk5.a;
                scheduledFuture = uk5.f;
                if (scheduledFuture != null) {
                    uk5.f = uk5.g.schedule(new kg((byte) 11), 10L, TimeUnit.SECONDS);
                }
            }
            return jm1Var;
        }
        uk5 uk5Var3222 = uk5.a;
        uk5.h++;
        return dj9.a;
    }

    private final Object t(Object obj) throws Throwable {
        or5 or5Var;
        im1 im1Var = (im1) this.k0;
        byte b = this.j0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            r55.O(im1Var);
            or5 or5Var2 = (or5) ((n85) this.n0).Y;
            w13 w13Var = (v13) this.o0;
            this.k0 = null;
            this.l0 = or5Var2;
            this.m0 = (vt8) w13Var;
            this.j0 = (byte) 1;
            rr5.d0(or5Var2, this);
            return jm1Var;
        }
        if (b != 1) {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            or5Var = (or5) this.l0;
            try {
                x32.R(obj);
                or5Var.j(null);
                return dj9.a;
            } catch (Throwable th) {
                th = th;
                or5Var.j(null);
                throw th;
            }
        }
        v13 v13Var = (v13) ((vt8) this.m0);
        or5 or5Var3 = (or5) this.l0;
        x32.R(obj);
        try {
            this.k0 = null;
            this.l0 = or5Var3;
            this.m0 = null;
            this.j0 = (byte) 2;
            if (r55.G(v13Var, this) == jm1Var) {
                return jm1Var;
            }
            or5Var = or5Var3;
            or5Var.j(null);
            return dj9.a;
        } catch (Throwable th2) {
            th = th2;
            or5Var = or5Var3;
            or5Var.j(null);
            throw th;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(1:(1:(1:(2:7|8)(2:9|10))(12:11|55|12|25|31|(1:33)|34|(1:36)(1:39)|40|41|(1:44)|(1:46)(1:47)))(1:16))(3:17|(0)|46)|57|20|53|21|(10:24|25|31|(0)|34|(0)(0)|40|41|(0)|(0))|46) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0076, code lost:
    
        r5 = r11;
        r11 = r3;
        r3 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007a, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008c A[Catch: all -> 0x0091, TryCatch #0 {all -> 0x0091, blocks: (B:31:0x0082, B:34:0x0088, B:36:0x008c, B:40:0x0096, B:30:0x007c), top: B:51:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00dc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00dd A[RETURN] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v13, types: [mr5] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [mr5] */
    /* JADX WARN: Type inference failed for: r8v7, types: [mr5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object v(Object obj) throws Throwable {
        or5 or5Var;
        f6 f6Var;
        ?? r5;
        gf6 gf6Var;
        Object tg7Var;
        Object objA;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) this.n0;
        jm1 jm1Var = jm1.X;
        byte b = this.j0;
        try {
            if (b == 0) {
                x32.R(obj);
                or5Var = gf6.b;
                f6Var = (f6) this.o0;
                this.n0 = im1Var;
                this.m0 = or5Var;
                this.k0 = f6Var;
                this.j0 = (byte) 1;
                if (or5Var.d(this) != jm1Var) {
                }
            }
            if (b != 1) {
                if (b != 2) {
                    if (b == 3) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gf6Var = (gf6) this.k0;
                r5 = (mr5) this.m0;
                try {
                    x32.R(obj);
                    r5 = r5;
                    tg7Var = (Long) obj;
                    r5 = r5;
                } catch (Throwable th) {
                    Throwable th2 = th;
                    try {
                        tg7Var = new tg7(th2);
                        r5 = r5;
                        if (tg7Var instanceof tg7) {
                        }
                        Long l = (Long) tg7Var;
                        if (l == null) {
                        }
                        gf6Var.getClass();
                        gf6.c = jLongValue;
                        r5.j(null);
                        lt2 lt2VarR = t32.r(((f6) this.o0).a, new String[]{"play_event"}, new i3((byte) 18));
                        io ioVar = new io((bq) this.l0, im1Var, (f6) this.o0, (byte) 5);
                        this.n0 = null;
                        this.m0 = null;
                        this.k0 = null;
                        this.j0 = (byte) 3;
                        objA = lt2VarR.a(new l6(ioVar, (byte) 8), this);
                        if (objA != jm1Var) {
                        }
                        if (objA != jm1Var) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        or5Var = r5;
                        or5Var.j(null);
                        throw th;
                    }
                }
                if (tg7Var instanceof tg7) {
                    tg7Var = null;
                }
                Long l2 = (Long) tg7Var;
                long jLongValue = l2 == null ? l2.longValue() : 0L;
                gf6Var.getClass();
                gf6.c = jLongValue;
                r5.j(null);
                lt2 lt2VarR2 = t32.r(((f6) this.o0).a, new String[]{"play_event"}, new i3((byte) 18));
                io ioVar2 = new io((bq) this.l0, im1Var, (f6) this.o0, (byte) 5);
                this.n0 = null;
                this.m0 = null;
                this.k0 = null;
                this.j0 = (byte) 3;
                objA = lt2VarR2.a(new l6(ioVar2, (byte) 8), this);
                if (objA != jm1Var) {
                    objA = dj9Var;
                }
                return objA != jm1Var ? jm1Var : dj9Var;
            }
            f6Var = (f6) this.k0;
            ?? r8 = (mr5) this.m0;
            x32.R(obj);
            or5Var = r8;
            gf6 gf6Var2 = gf6.a;
            this.n0 = im1Var;
            this.m0 = or5Var;
            this.k0 = gf6Var2;
            this.j0 = (byte) 2;
            Object objV = sd0.V(this, new i3((byte) 19), f6Var.a, true, false);
            if (objV != jm1Var) {
                r5 = or5Var;
                obj = objV;
                gf6Var = gf6Var2;
                tg7Var = (Long) obj;
                r5 = r5;
                if (tg7Var instanceof tg7) {
                }
                Long l22 = (Long) tg7Var;
                if (l22 == null) {
                }
                gf6Var.getClass();
                gf6.c = jLongValue;
                r5.j(null);
                lt2 lt2VarR22 = t32.r(((f6) this.o0).a, new String[]{"play_event"}, new i3((byte) 18));
                io ioVar22 = new io((bq) this.l0, im1Var, (f6) this.o0, (byte) 5);
                this.n0 = null;
                this.m0 = null;
                this.k0 = null;
                this.j0 = (byte) 3;
                objA = lt2VarR22.a(new l6(ioVar22, (byte) 8), this);
                if (objA != jm1Var) {
                }
                if (objA != jm1Var) {
                }
            }
        } catch (Throwable th4) {
            th = th4;
            or5Var.j(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c3 A[Catch: all -> 0x00ec, TryCatch #0 {all -> 0x00ec, blocks: (B:8:0x0024, B:13:0x0037, B:37:0x00bf, B:39:0x00c3, B:40:0x00c8, B:16:0x0047, B:34:0x00a6, B:19:0x0057, B:21:0x006d, B:23:0x0073, B:27:0x007b), top: B:45:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ec A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object w(Object obj) {
        fn6 fn6Var;
        String str;
        fv fvVar;
        Object objA;
        du duVar;
        byte b = this.j0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            fn6 fn6Var2 = (fn6) this.n0;
            String str2 = (String) this.o0;
            a76 a76VarE = fn6Var2.b.a().E();
            zm6 zm6Var = (zm6) fn6Var2.d.getValue();
            String str3 = (zm6Var == null || (fvVar = zm6Var.a.c) == null) ? null : fvVar.a;
            if (str3 == null) {
                str3 = "";
            }
            bu buVar = new bu(str2, str3, null, false, null, 0L, false, 124);
            this.k0 = null;
            this.l0 = fn6Var2;
            this.m0 = str2;
            this.j0 = (byte) 1;
            Object objV = sd0.V(this, new ac4(a76VarE, buVar, (byte) 29), a76VarE.a, false, true);
            if (objV != jm1Var) {
                objV = dj9Var;
            }
            if (objV != jm1Var) {
                fn6Var = fn6Var2;
                str = str2;
            }
        } else {
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                str = (String) this.m0;
                fn6 fn6Var3 = (fn6) this.l0;
                x32.R(obj);
                fn6Var = fn6Var3;
                objA = obj;
                duVar = (du) objA;
                if (duVar == null) {
                    duVar = new du(str);
                }
                a76 a76VarE2 = fn6Var.b.a().E();
                du duVarA = du.a(duVar, null, null, 0L, 27);
                this.k0 = null;
                this.l0 = null;
                this.m0 = null;
                this.j0 = (byte) 3;
                return a76VarE2.b(duVarA, this) != jm1Var ? jm1Var : dj9Var;
            }
            str = (String) this.m0;
            fn6Var = (fn6) this.l0;
            x32.R(obj);
        }
        a76 a76VarE3 = fn6Var.b.a().E();
        this.k0 = null;
        this.l0 = fn6Var;
        this.m0 = str;
        this.j0 = (byte) 2;
        objA = a76VarE3.a(str, this);
        if (objA != jm1Var) {
            duVar = (du) objA;
            if (duVar == null) {
            }
            a76 a76VarE22 = fn6Var.b.a().E();
            du duVarA2 = du.a(duVar, null, null, 0L, 27);
            this.k0 = null;
            this.l0 = null;
            this.m0 = null;
            this.j0 = (byte) 3;
            if (a76VarE22.b(duVarA2, this) != jm1Var) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0083, code lost:
    
        if (r11 == r6) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object y(Object obj) {
        nj6 nj6Var;
        um6 um6Var;
        byte b = this.j0;
        Object tg7Var = dj9.a;
        jm1 jm1Var = jm1.X;
        try {
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (b == 0) {
            x32.R(obj);
            fn6 fn6Var = (fn6) this.n0;
            bq bqVar = fn6Var.b;
            zm6 zm6Var = (zm6) this.o0;
            um6 um6VarF = bqVar.a().F();
            nj6Var = zm6Var.a;
            um6 um6VarF2 = bqVar.a().F();
            String str = fn6Var.c;
            this.k0 = null;
            this.l0 = nj6Var;
            this.m0 = um6VarF;
            this.j0 = (byte) 1;
            obj = sd0.V(this, new sj6(str, (byte) 6), um6VarF2.a, true, false);
            if (obj == jm1Var) {
                return jm1Var;
            }
            um6Var = um6VarF;
        } else {
            if (b != 1) {
                if (b == 2) {
                    x32.R(obj);
                    return new ug7(tg7Var);
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            um6Var = (um6) this.m0;
            nj6Var = (nj6) this.l0;
            x32.R(obj);
        }
        wm6 wm6VarJ = xk1.j(nj6Var, (wm6) obj);
        this.k0 = null;
        this.l0 = null;
        this.m0 = null;
        this.j0 = (byte) 2;
        Object objV = sd0.V(this, new z66(um6Var, wm6VarJ, (byte) 11), um6Var.a, false, true);
        if (objV != jm1Var) {
            objV = tg7Var;
        }
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Throwable {
        byte b = this.i0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((o50) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                ((o50) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return jm1Var;
            case 2:
                return ((o50) o((ek1) obj2, obj)).q(dj9Var);
            case 3:
                return ((o50) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((o50) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 5:
                return ((o50) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 6:
                return ((o50) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 7:
                return ((o50) o((ek1) obj2, (gw6) obj)).q(dj9Var);
            case 8:
                return ((o50) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 9:
                return ((o50) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return ((o50) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.READING /* 11 */:
                return ((o50) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return ((o50) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 13:
                return ((o50) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 14:
                return ((o50) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 15:
                return ((o50) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 16:
                ((o50) o((ek1) obj2, (ks2) obj)).q(dj9Var);
                return jm1Var;
            case 17:
                return ((o50) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((o50) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.o0;
        switch (b) {
            case 0:
                o50 o50Var = new o50((bq) this.l0, (wa6) this.m0, (Activity) this.n0, (l50) obj2, ek1Var);
                o50Var.k0 = obj;
                return o50Var;
            case 1:
                o50 o50Var2 = new o50(obj2, ek1Var, (byte) 1);
                o50Var2.k0 = obj;
                return o50Var2;
            case 2:
                o50 o50Var3 = new o50(this.n0, obj2, ek1Var, (byte) 2);
                o50Var3.m0 = obj;
                return o50Var3;
            case 3:
                o50 o50Var4 = new o50((bq) this.l0, obj2, ek1Var, (byte) 3);
                o50Var4.k0 = obj;
                return o50Var4;
            case 4:
                o50 o50Var5 = new o50((bq) this.l0, obj2, ek1Var, (byte) 4);
                o50Var5.k0 = obj;
                return o50Var5;
            case 5:
                return new o50((bq) this.l0, (nd6) this.k0, (oc9) this.m0, (zq5) this.n0, (pj8) obj2, ek1Var, (byte) 5);
            case 6:
                return new o50((a86) this.k0, (um) this.l0, (b86) this.m0, (zq5) this.n0, (zq5) obj2, ek1Var);
            case 7:
                o50 o50Var6 = new o50((ArrayList) this.m0, (ze9) this.n0, (lu1) obj2, ek1Var);
                o50Var6.k0 = obj;
                return o50Var6;
            case 8:
                o50 o50Var7 = new o50((PlaybackService) this.n0, (File) obj2, (bq) this.l0, ek1Var);
                o50Var7.k0 = obj;
                return o50Var7;
            case 9:
                o50 o50Var8 = new o50(this.n0, obj2, ek1Var, (byte) 9);
                o50Var8.k0 = obj;
                return o50Var8;
            case DictionaryEntry.BASE_FORM /* 10 */:
                o50 o50Var9 = new o50((f6) obj2, (bq) this.l0, ek1Var);
                o50Var9.n0 = obj;
                return o50Var9;
            case DictionaryEntry.READING /* 11 */:
                o50 o50Var10 = new o50(this.n0, obj2, ek1Var, (byte) 11);
                o50Var10.k0 = obj;
                return o50Var10;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                o50 o50Var11 = new o50(this.n0, obj2, ek1Var, (byte) 12);
                o50Var11.k0 = obj;
                return o50Var11;
            case 13:
                return new o50(this.n0, obj2, ek1Var, (byte) 13);
            case 14:
                return new o50(obj2, ek1Var, (byte) 14);
            case 15:
                return new o50(obj2, ek1Var, (byte) 15);
            case 16:
                o50 o50Var12 = new o50(obj2, ek1Var, (byte) 16);
                o50Var12.n0 = obj;
                return o50Var12;
            case 17:
                return new o50(this.n0, obj2, ek1Var, (byte) 17);
            default:
                return new o50((bq) this.l0, (String) this.k0, (f13) this.m0, (zq5) this.n0, (zq5) obj2, ek1Var, (byte) 18);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // defpackage.t90
    public final java.lang.Object q(java.lang.Object r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o50.q(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o50(bq bqVar, wa6 wa6Var, Activity activity, l50 l50Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 0;
        this.l0 = bqVar;
        this.m0 = wa6Var;
        this.n0 = activity;
        this.o0 = l50Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o50(bq bqVar, Object obj, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = bqVar;
        this.o0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o50(bq bqVar, Object obj, Object obj2, zq5 zq5Var, pj8 pj8Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = bqVar;
        this.k0 = obj;
        this.m0 = obj2;
        this.n0 = zq5Var;
        this.o0 = pj8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o50(f6 f6Var, bq bqVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 10;
        this.o0 = f6Var;
        this.l0 = bqVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o50(PlaybackService playbackService, File file, bq bqVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 8;
        this.n0 = playbackService;
        this.o0 = file;
        this.l0 = bqVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o50(Object obj, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.o0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o50(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.n0 = obj;
        this.o0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o50(ArrayList arrayList, ze9 ze9Var, lu1 lu1Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 7;
        this.m0 = arrayList;
        this.n0 = ze9Var;
        this.o0 = lu1Var;
    }
}
