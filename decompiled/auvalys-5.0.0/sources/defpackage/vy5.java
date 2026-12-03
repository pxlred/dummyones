package defpackage;

import ai.onnxruntime.R;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Trace;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.feature.recognition.RecognitionService;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class vy5 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ vy5(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006f  */
    @Override // defpackage.f13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() throws IOException {
        int iH0;
        g76 g76Var;
        g76 g76Var2;
        boolean z;
        boolean z2;
        Object[] objArr;
        byte b = 3;
        boolean z3 = true;
        Object[] objArr2 = 0;
        switch (this.X) {
            case 0:
                return new ij0((sy5) ((x6) this.Y).a());
            case 1:
                return new qz5((sz5) this.Y);
            case 2:
                m06 m06Var = (m06) this.Y;
                pk6 pk6Var = (pk6) m06Var.d.getValue();
                if (pk6Var != null) {
                    rr5.Y(m06Var.a, null, null, new yb((Object) m06Var, (Object) m06Var.b.a, (Object) pk6Var, (ek1) null, (byte) 27, false), 3);
                }
                return dj9.a;
            case 3:
                pk6 pk6Var2 = (pk6) this.Y;
                ce1 ce1Var = b14.a;
                b14.c(pk6Var2.a);
                return dj9.a;
            case 4:
                j06 j06Var = (j06) this.Y;
                j06Var.f.setValue(Boolean.TRUE);
                j06Var.e.setValue(null);
                rr5.Y(j06Var.a, null, null, new re((Object) j06Var, (ek1) (objArr2 == true ? 1 : 0), (byte) 11), 3);
                return dj9.a;
            case 5:
                t86 t86Var = (t86) this.Y;
                return t86Var.X.s(t86Var.Y);
            case 6:
                sp0 sp0Var = ((ed6) this.Y).X;
                sk0 sk0Var = new sk0();
                String str = sp0Var.a.Y;
                return sk0Var;
            case 7:
                fk6 fk6Var = (fk6) this.Y;
                nl6 nl6Var = nl6.a;
                String str2 = fk6Var.a;
                str2.getClass();
                nl6.a();
                nl6.c.setValue(str2);
                return dj9.a;
            case 8:
                fn6 fn6Var = (fn6) this.Y;
                zm6 zm6Var = (zm6) fn6Var.d.getValue();
                if (zm6Var != null) {
                    rr5.Y(fn6Var.a, null, null, new s6((Object) fn6Var, !((Boolean) fn6Var.i.X.getValue()).booleanValue(), (Object) zm6Var.a, (ek1) null, (byte) 14), 3);
                }
                return dj9.a;
            case 9:
                return Boolean.valueOf(so6.m((so6) this.Y));
            case DictionaryEntry.BASE_FORM /* 10 */:
                y01 y01Var = (y01) this.Y;
                x33 x33Var = x33.a;
                Bitmap bitmap = (Bitmap) y01Var.c;
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, 64, Math.max(8, (bitmap.getHeight() * 64) / Math.max(1, ((Bitmap) y01Var.c).getWidth())), true);
                bitmapCreateScaledBitmap.getClass();
                return x33.b(bitmapCreateScaledBitmap, 3.0f, false);
            case DictionaryEntry.READING /* 11 */:
                File file = (File) ((l) this.Y).a();
                String name = file.getName();
                name.getClass();
                if (!rp8.v0('.', name, "").equals("preferences_pb")) {
                    k91.e("File extension for file: ", file, " does not match required extension for Preferences file: preferences_pb");
                    return null;
                }
                File absoluteFile = file.getAbsoluteFile();
                absoluteFile.getClass();
                return absoluteFile;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return Float.valueOf(((es2) this.Y).a() < 1.0f ? 0.3f : 1.0f);
            case 13:
                f67 f67Var = (f67) this.Y;
                ce1 ce1Var2 = b14.a;
                b14.c(f67Var.f);
                return dj9.a;
            case 14:
                ((xa7) this.Y).b(nb7.a);
                return dj9.a;
            case 15:
                RecognitionService recognitionService = (RecognitionService) this.Y;
                String string = recognitionService.getString(R.string.recognition_notif_identifying);
                string.getClass();
                try {
                    new xw5(recognitionService).a(7101, recognitionService.b(string));
                } catch (Throwable unused) {
                }
                return dj9.a;
            case 16:
                sc7 sc7Var = (sc7) this.Y;
                sc7Var.i = null;
                Trace.beginSection("OnPositionedDispatch");
                try {
                    sc7Var.a();
                    Trace.endSection();
                    return dj9.a;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            case 17:
                dg7 dg7Var = (dg7) this.Y;
                ClassLoader classLoader = dg7Var.Z;
                ap2 ap2Var = dg7Var.h0;
                Enumeration<URL> resources = classLoader.getResources("");
                resources.getClass();
                ArrayList list = Collections.list(resources);
                list.getClass();
                ArrayList arrayList = new ArrayList();
                int size = list.size();
                int i = 0;
                while (i < size) {
                    Object obj = list.get(i);
                    i++;
                    URL url = (URL) obj;
                    url.getClass();
                    if (tt3.o0(url.getProtocol(), "file")) {
                        String str3 = v86.Y;
                        g76Var2 = new g76(ap2Var, r24.y(new File(url.toURI())));
                    } else {
                        g76Var2 = null;
                    }
                    if (g76Var2 != null) {
                        arrayList.add(g76Var2);
                    }
                }
                Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
                resources2.getClass();
                ArrayList list2 = Collections.list(resources2);
                list2.getClass();
                ArrayList arrayList2 = new ArrayList();
                int size2 = list2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = list2.get(i2);
                    i2++;
                    URL url2 = (URL) obj2;
                    url2.getClass();
                    String string2 = url2.toString();
                    string2.getClass();
                    if (zp8.N(string2, "jar:file:", false) && (iH0 = rp8.h0(string2, "!", 6)) != -1) {
                        String str4 = v86.Y;
                        g76Var = new g76(kl8.s(r24.y(new File(URI.create(string2.substring(4, iH0)))), ap2Var, new mc7(b)), dg7.j0);
                    } else {
                        g76Var = null;
                    }
                    if (g76Var != null) {
                        arrayList2.add(g76Var);
                    }
                }
                return i81.b1(arrayList, arrayList2);
            case 18:
                return Boolean.valueOf(((ck7) this.Y).b.getPackageManager().hasSystemFeature("android.hardware.sensor.accelerometer"));
            case 19:
                mn7 mn7Var = (mn7) this.Y;
                to7 to7Var = mn7Var.X;
                Object obj3 = mn7Var.h0;
                if (obj3 != null) {
                    return to7Var.q(mn7Var, obj3);
                }
                qi0.n("Value should be initialized");
                return null;
            case 20:
                ka4 ka4Var = ((tn7) this.Y).Z;
                if (ka4Var == null) {
                    return null;
                }
                Bundle bundleR0 = s38.r0((g76[]) Arrays.copyOf(new g76[0], 0));
                ka4Var.c0(bundleR0);
                if (bundleR0.isEmpty()) {
                    return null;
                }
                return bundleR0;
            case 21:
                qo7 qo7Var = (qo7) this.Y;
                qo7Var.g().a(new pc7(qo7Var, (byte) 0));
                return dj9.a;
            case 22:
                oq7 oq7Var = (oq7) this.Y;
                j46 j46Var = (j46) dt1.M(oq7Var, k46.a);
                oq7Var.F0 = j46Var;
                oq7Var.G0 = j46Var != null ? j46Var.a() : null;
                return dj9.a;
            case 23:
                b14.c((yt) this.Y);
                return dj9.a;
            case 24:
                return this.Y;
            case 25:
                vx7 vx7Var = (vx7) this.Y;
                return Integer.valueOf(d6.N(vx7Var, vx7Var.k));
            case 26:
                return Boolean.valueOf(!((Boolean) ((iq2) this.Y).b.getValue()).booleanValue());
            case 27:
                c08 c08Var = (c08) this.Y;
                e86 e86Var = c08Var.Z;
                if (((f68) e86Var.getValue()).a == 9205357640488583168L || f68.c(((f68) e86Var.getValue()).a)) {
                    return null;
                }
                return c08Var.X.b(((f68) e86Var.getValue()).a);
            case 28:
                dt0 dt0Var = ((f88) this.Y).b;
                if (dt0Var.p() instanceof mw5) {
                    dt0Var.u(n88.X);
                }
                return Boolean.TRUE;
            default:
                v98 v98Var = (v98) this.Y;
                while (true) {
                    synchronized (v98Var.g) {
                        try {
                            if (v98Var.c) {
                                z = z3;
                            } else {
                                v98Var.c = z3;
                                try {
                                    dr5 dr5Var = v98Var.f;
                                    Object[] objArr3 = dr5Var.X;
                                    int i3 = dr5Var.Z;
                                    int i4 = 0;
                                    while (i4 < i3) {
                                        u98 u98Var = (u98) objArr3[i4];
                                        uq5 uq5Var = u98Var.h;
                                        h13 h13Var = u98Var.a;
                                        Object[] objArr4 = uq5Var.b;
                                        long[] jArr = uq5Var.a;
                                        int length = jArr.length - 2;
                                        if (length >= 0) {
                                            int i5 = 0;
                                            while (true) {
                                                long j = jArr[i5];
                                                z2 = z3;
                                                objArr = objArr3;
                                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                                                    for (int i7 = 0; i7 < i6; i7++) {
                                                        if ((j & 255) < 128) {
                                                            h13Var.b(objArr4[(i5 << 3) + i7]);
                                                        }
                                                        j >>= 8;
                                                    }
                                                    if (i6 == 8) {
                                                        if (i5 != length) {
                                                            i5++;
                                                            objArr3 = objArr;
                                                            z3 = z2;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            z2 = z3;
                                            objArr = objArr3;
                                        }
                                        uq5Var.b();
                                        i4++;
                                        objArr3 = objArr;
                                        z3 = z2;
                                    }
                                    z = z3;
                                    v98Var.c = false;
                                } catch (Throwable th2) {
                                    v98Var.c = false;
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    if (!v98Var.b()) {
                        return dj9.a;
                    }
                    z3 = z;
                }
        }
    }
}
