package defpackage;

import android.app.RemoteAction;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.inputmethod.BaseInputConnection;
import androidx.camera.camera2.compat.quirk.UltraWideFlashCaptureUnderexposureQuirk;
import androidx.camera.camera2.compat.quirk.UnsupportedFormatsQuirk;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qg8 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ qg8(jd1 jd1Var, yp0 yp0Var) {
        this.X = (byte) 12;
        this.Y = yp0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01eb  */
    @Override // defpackage.f13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        String strB;
        byte b = this.X;
        int i = 0;
        byte b2 = 1;
        ek1 ek1Var = null;
        Object obj = this.Y;
        switch (b) {
            case 0:
                ig8 ig8Var = (ig8) obj;
                rr5.Y(ig8Var.b, null, null, new zf8(ig8Var, ek1Var, b2), 3);
                return dj9.a;
            case 1:
                qh8 qh8Var = (qh8) obj;
                ps3 ps3VarQ = r55.Q(qh8Var.b());
                ArrayList arrayList = new ArrayList();
                Iterator it = ps3VarQ.iterator();
                while (true) {
                    os3 os3Var = (os3) it;
                    if (!os3Var.Z) {
                        jh8 jh8Var = jh8.a;
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj2 = arrayList.get(i2);
                            i2++;
                            di8 di8Var = (di8) i81.M0(((Number) obj2).intValue(), qh8Var.o);
                            if (di8Var != null) {
                                jh8 jh8Var2 = jh8.a;
                                strB = jh8.b(di8Var);
                            } else {
                                strB = null;
                            }
                            if (strB != null) {
                                arrayList2.add(strB);
                            }
                        }
                        synchronized (jh8Var) {
                            HashMap map = jh8.c;
                            int size2 = arrayList2.size();
                            int i3 = 0;
                            while (i3 < size2) {
                                Object obj3 = arrayList2.get(i3);
                                i3++;
                                map.remove((String) obj3);
                            }
                        }
                        synchronized (qh8Var) {
                            int size3 = arrayList.size();
                            int i4 = 0;
                            while (i4 < size3) {
                                Object obj4 = arrayList.get(i4);
                                i4++;
                                int iIntValue = ((Number) obj4).intValue();
                                ql7[] ql7VarArr = qh8Var.p;
                                if (iIntValue < ql7VarArr.length) {
                                    ql7VarArr[iIntValue] = ol7.a;
                                }
                            }
                        }
                        qh8Var.q = true;
                        int size4 = arrayList.size();
                        while (i < size4) {
                            Object obj5 = arrayList.get(i);
                            i++;
                            qh8Var.r.b(Integer.valueOf(((Number) obj5).intValue()));
                        }
                        return dj9.a;
                    }
                    Object next = os3Var.next();
                    if (qh8Var.b().get(((Number) next).intValue()) instanceof pl7) {
                        arrayList.add(next);
                    }
                }
            case 2:
                ln8 ln8Var = (ln8) obj;
                if (((UnsupportedFormatsQuirk) w12.a().b(UnsupportedFormatsQuirk.class)) == null) {
                    return le2.X;
                }
                lp0 lp0Var = ln8Var.a;
                ArrayList arrayList3 = new ArrayList();
                if ("OPPO".equalsIgnoreCase(Build.MANUFACTURER) && ("CPH1931".equalsIgnoreCase(Build.MODEL) || "OP4B79L1".equalsIgnoreCase(Build.DEVICE))) {
                    if (lp0Var == null) {
                        arrayList3.add(32);
                    } else {
                        CameraCharacteristics.Key key = CameraCharacteristics.LENS_FACING;
                        key.getClass();
                        Integer num = (Integer) ((uk0) lp0Var).h(key);
                        if (num != null && num.intValue() == 1) {
                        }
                    }
                }
                return i81.x1(arrayList3);
            case 3:
                ry5 ry5VarA = ((ap8) obj).b.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                ry5VarA.c(3L, timeUnit);
                ry5VarA.d(3L, timeUnit);
                ry5VarA.a(4L, timeUnit);
                return new sy5(ry5VarA);
            case 4:
                c84 c84VarA = ((uq8) obj).a();
                p74 p74Var = c84VarA.X;
                if (c84VarA.r0 != ((dr5) ((jq5) p74Var.o()).Y).Z) {
                    tq5 tq5Var = c84VarA.j0;
                    Object[] objArr = tq5Var.c;
                    long[] jArr = tq5Var.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i5 = 0;
                        while (true) {
                            long j = jArr[i5];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i6 = 8 - ((~(i5 - length)) >>> 31);
                                for (int i7 = 0; i7 < i6; i7++) {
                                    if ((255 & j) < 128) {
                                        ((v74) objArr[(i5 << 3) + i7]).d = true;
                                    }
                                    j >>= 8;
                                }
                                if (i6 == 8) {
                                    if (i5 != length) {
                                        i5++;
                                    }
                                }
                            }
                        }
                    }
                    if (p74Var.l0 != null) {
                        if (!p74Var.K0.e) {
                            p74.U(p74Var, false, 7);
                        }
                    } else if (!p74Var.q()) {
                        p74.W(p74Var, false, 7);
                    }
                }
                return dj9.a;
            case 5:
                um2.t("temu", (l0) obj);
                return dj9.a;
            case 6:
                q39 q39Var = (q39) obj;
                q39Var.I0 = null;
                y32.L(q39Var);
                d6.O(q39Var);
                y12.i0(q39Var);
                return Boolean.TRUE;
            case 7:
                yr8.i(((RemoteAction) obj).getActionIntent());
                return dj9.a;
            case 8:
                k49 k49Var = (k49) obj;
                return k49Var.r0 ? ut8.i(k49Var) : v39.b;
            case 9:
                return new BaseInputConnection(((s69) obj).a, false);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new ms3(((qs3) obj).a());
            case DictionaryEntry.READING /* 11 */:
                y79 y79Var = (y79) obj;
                y79Var.C0 = null;
                y32.L(y79Var);
                d6.O(y79Var);
                y12.i0(y79Var);
                return Boolean.TRUE;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                HandlerThread handlerThread = new HandlerThread("CXCP-Camera-H", -3);
                handlerThread.setUncaughtExceptionHandler(new n89());
                handlerThread.start();
                ((yp0) obj).a(wp0.Z, new o89(handlerThread, (byte) 0));
                return new Handler(handlerThread.getLooper());
            case 13:
                return (Executor) ((w78) obj).a();
            case 14:
                e86 e86Var = jb9.a;
                jb9.c.post(new kg((byte) 13));
                f13 f13Var = ((ib9) obj).d;
                if (f13Var != null) {
                    f13Var.a();
                }
                return dj9.a;
            case 15:
                ((sb9) obj).R0.b(Boolean.valueOf(!r0.Q0));
                return dj9.a;
            case 16:
                return Boolean.valueOf(((lq0) ((tc7) obj).Y).a().a(UltraWideFlashCaptureUnderexposureQuirk.class));
            case 17:
                dj9 dj9Var = dj9.a;
                ((so9) obj).m0.setValue(dj9Var);
                return dj9Var;
            case 18:
                ((kv9) obj).c().c();
                return dj9.a;
            default:
                lp0 lp0Var2 = ((j6a) obj).a;
                CameraCharacteristics.Key key2 = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                key2.getClass();
                Object objH = ((uk0) lp0Var2).h(key2);
                if (objH != null) {
                    return (StreamConfigurationMap) objH;
                }
                qi0.p("Required value was null.");
                return null;
        }
    }

    public /* synthetic */ qg8(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }
}
