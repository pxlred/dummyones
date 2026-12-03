package defpackage;

import android.app.ActivityManager;
import android.app.Application;
import android.graphics.Bitmap;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class iq6 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ it6 Y;

    public /* synthetic */ iq6(it6 it6Var, byte b) {
        this.X = b;
        this.Y = it6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        byte b2 = 8;
        byte b3 = 10;
        byte b4 = 5;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        byte b5 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        dj9 dj9Var = dj9.a;
        it6 it6Var = this.Y;
        switch (b) {
            case 0:
                it6Var.e(fm8.Y);
                return dj9Var;
            case 1:
                it6Var.e(fm8.Z);
                return dj9Var;
            case 2:
                Bitmap bitmap = it6Var.L;
                if (bitmap != null) {
                    it6Var.n0(new yo1((Object) bitmap, (Object) it6Var, (boolean) (objArr4 == true ? 1 : 0), b2), false);
                }
                return dj9Var;
            case 3:
                Bitmap bitmap2 = it6Var.L;
                if (bitmap2 != null) {
                    it6Var.n0(new yo1(bitmap2, it6Var, z, b2), false);
                }
                return dj9Var;
            case 4:
                it6Var.n0(new up6(b3), false);
                return dj9Var;
            case 5:
                it6Var.n0(new up6((byte) 9), false);
                return dj9Var;
            case 6:
                it6Var.n();
                return dj9Var;
            case 7:
                it6Var.i(new up6(b4));
                return dj9Var;
            case 8:
                List listM1 = i81.m1((List) it6Var.e.getValue(), 5);
                ArrayList arrayList = new ArrayList(j81.r0(listM1, 10));
                Iterator it = listM1.iterator();
                while (it.hasNext()) {
                    arrayList.add(((tr6) it.next()).a);
                }
                it6Var.f.setValue(i81.x1(arrayList));
                return dj9Var;
            case 9:
                List list = (List) it6Var.e.getValue();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (it6Var.z().contains(((tr6) obj).a)) {
                        arrayList2.add(obj);
                    }
                }
                List listM12 = i81.m1(arrayList2, 5);
                if (!listM12.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList(j81.r0(listM12, 10));
                    Iterator it2 = listM12.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((tr6) it2.next()).a);
                    }
                    it6Var.G = arrayList3;
                    it6Var.c0(new fp6(listM12, i52.h(bt.Y, listM12.size(), or6.i0), 32761));
                    it6Var.d.setValue(wr6.h0);
                    rr5.Y(eh9.l0(it6Var), null, null, new vs6(it6Var, listM12, objArr == true ? 1 : 0, objArr5 == true ? 1 : 0), 3);
                    it6Var.H();
                    it6Var.R();
                }
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                it6Var.getClass();
                it6Var.i(new uq6(it6Var, (byte) 14));
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                it6Var.A.setValue(Boolean.FALSE);
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                it6 it6Var2 = this.Y;
                if (!(it6Var2.t() instanceof ip6)) {
                    tm5 tm5Var = it6Var2.s().o.a;
                    it6Var2.d0(new ip6(tm5Var, 0.0f));
                    it6Var2.Y();
                    if (tm5Var == tm5.h0) {
                        it6Var2.D = rr5.Y(eh9.l0(it6Var2), null, null, new o50((Object) it6Var2, (Object) tm5Var, (ek1) (objArr2 == true ? 1 : 0), (byte) 13), 3);
                    } else {
                        fp6 fp6VarS = it6Var2.s();
                        String strM = u06.m("Auvalys-Poster-", new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(new Date()));
                        it6Var2.D = rr5.Y(eh9.l0(it6Var2), null, null, new z52(it6Var2, fp6VarS, new File(it6Var2.k0(), strM.concat(".mp4")), tm5Var, strM, (ek1) null), 3);
                    }
                }
                return dj9Var;
            case 13:
                it6Var.S();
                return dj9Var;
            case 14:
                it6Var.n();
                it6Var.S();
                return dj9Var;
            case 15:
                x33 x33Var = x33.a;
                Application application = it6Var.b;
                return new qu0(x33.h(x33Var, application, "plus_jakarta_sans", 700), x33.h(x33Var, application, "plus_jakarta_sans", 500), x33.h(x33Var, application, "plus_jakarta_sans", 600), x33.h(x33Var, application, "plus_jakarta_sans", 800));
            case 16:
                mr6 mr6Var = it6Var.c;
                if (mr6Var != null) {
                    return mr6Var.a;
                }
                return null;
            case 17:
                return Boolean.valueOf(it6Var.r() != null);
            case 18:
                rr5.Y(eh9.l0(it6Var), null, null, new qs6(it6Var, objArr3 == true ? 1 : 0, b5), 3);
                return dj9Var;
            default:
                Object systemService = it6Var.b.getSystemService("activity");
                ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                if (activityManager == null || !activityManager.isLowRamDevice()) {
                    if ((activityManager != null ? activityManager.getMemoryClass() : 256) >= 192 && Runtime.getRuntime().availableProcessors() >= 6) {
                        e86 e86Var = hb6.a;
                        if (hb6.a().g) {
                            z = false;
                        }
                    }
                }
                return Boolean.valueOf(z);
        }
    }
}
