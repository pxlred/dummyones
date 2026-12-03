package defpackage;

import android.net.Uri;
import android.view.Choreographer;
import android.webkit.CookieManager;
import android.webkit.WebStorage;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.playback.PlaybackService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vl extends vt8 implements v13 {
    public final /* synthetic */ byte i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vl(int i, ek1 ek1Var, byte b) {
        super(i, ek1Var);
        this.i0 = b;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                break;
            case 1:
                ((vl) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 2:
                ((vl) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 3:
                ((vl) o((ek1) obj2, (dj9) obj)).q(dj9Var);
                break;
            case 4:
                ((vl) o((ek1) obj2, (js2) obj)).q(dj9Var);
                break;
            case 5:
                ((vl) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 6:
                ((vl) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 7:
                ((vl) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 8:
                ((vl) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 9:
                ((vl) o((ek1) obj2, (kq7) obj)).q(dj9Var);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((vl) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case DictionaryEntry.READING /* 11 */:
                ((vl) o((ek1) obj2, (ks2) obj)).q(dj9Var);
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((vl) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 13:
                ((vl) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            default:
                ((vl) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new vl(2, ek1Var, (byte) 0);
            case 1:
                return new vl(2, ek1Var, (byte) 1);
            case 2:
                return new vl(2, ek1Var, (byte) 2);
            case 3:
                return new vl(2, ek1Var, (byte) 3);
            case 4:
                return new vl(2, ek1Var, (byte) 4);
            case 5:
                return new vl(2, ek1Var, (byte) 5);
            case 6:
                return new vl(2, ek1Var, (byte) 6);
            case 7:
                return new vl(2, ek1Var, (byte) 7);
            case 8:
                return new vl(2, ek1Var, (byte) 8);
            case 9:
                return new vl(2, ek1Var, (byte) 9);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new vl(2, ek1Var, (byte) 10);
            case DictionaryEntry.READING /* 11 */:
                return new vl(2, ek1Var, (byte) 11);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new vl(2, ek1Var, (byte) 12);
            case 13:
                return new vl(2, ek1Var, (byte) 13);
            default:
                return new vl(2, ek1Var, (byte) 14);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0198  */
    /* JADX WARN: Type inference failed for: r4v11, types: [ge2] */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.List] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        js4 js4Var;
        String str;
        ArrayList arrayListB1;
        Object tg7Var;
        ?? arrayList;
        switch (this.i0) {
            case 0:
                x32.R(obj);
                return Choreographer.getInstance();
            case 1:
                x32.R(obj);
                rx4 rx4Var = rx4.a;
                rx4.b();
                return dj9.a;
            case 2:
                x32.R(obj);
                rx4 rx4Var2 = rx4.a;
                rx4.b();
                return dj9.a;
            case 3:
                x32.R(obj);
                return Boolean.TRUE;
            case 4:
                x32.R(obj);
                return dj9.a;
            case 5:
                x32.R(obj);
                bq bqVar = lq4.a;
                sj8 sj8Var = yf6.a;
                cj4 cj4Var = yf6.z;
                if (cj4Var != null && (js4Var = (js4) gs4.c.getValue()) != null && (str = js4Var.a) != null) {
                    el2 el2VarZ = cj4Var.z();
                    el2VarZ.B1();
                    if (el2VarZ.I) {
                        List listH = lq4.h(el2VarZ);
                        int iIndexOf = listH.indexOf(Integer.valueOf(el2VarZ.m0()));
                        if (iIndexOf < 0) {
                            arrayListB1 = null;
                            if (arrayListB1 != null) {
                                PlaybackService playbackService = (PlaybackService) cj4Var.X;
                                j27 j27Var = playbackService.B0;
                                if (j27Var == null) {
                                    tt3.N0("queue");
                                    throw null;
                                }
                                j27Var.w();
                                el2 el2Var = (el2) j27Var.d.a();
                                if (el2Var.O0() == arrayListB1.size()) {
                                    el2Var.r1(new t47(i81.r1(arrayListB1), y57.X));
                                }
                                j27Var.r();
                                playbackService.v();
                            }
                        } else {
                            int i = iIndexOf + 1;
                            List listSubList = listH.subList(i, listH.size());
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : listSubList) {
                                fc5 fc5VarM0 = el2VarZ.M0(((Integer) obj2).intValue());
                                fc5VarM0.getClass();
                                if (lq4.f(fc5VarM0, str)) {
                                    arrayList2.add(obj2);
                                }
                            }
                            List listJ1 = i81.j1(arrayList2);
                            if (!listJ1.isEmpty()) {
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj3 : listSubList) {
                                    fc5 fc5VarM02 = el2VarZ.M0(((Integer) obj3).intValue());
                                    fc5VarM02.getClass();
                                    if (!lq4.f(fc5VarM02, str)) {
                                        arrayList3.add(obj3);
                                    }
                                }
                                arrayListB1 = i81.b1(i81.b1(listH.subList(0, i), listJ1), arrayList3);
                                if (arrayListB1.equals(listH)) {
                                }
                                if (arrayListB1 != null) {
                                }
                            }
                        }
                    }
                }
                return dj9.a;
            case 6:
                x32.R(obj);
                bq bqVar2 = lq4.a;
                lq4.k();
                return dj9.a;
            case 7:
                x32.R(obj);
                nl6 nl6Var = nl6.a;
                nl6.a();
                return dj9.a;
            case 8:
                x32.R(obj);
                n69.p(or6.i0);
                return dj9.a;
            case 9:
                x32.R(obj);
                return dj9.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                x32.R(obj);
                hr7.a.f();
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                x32.R(obj);
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                x32.R(obj);
                List list = gi8.a;
                CookieManager cookieManager = CookieManager.getInstance();
                for (String str2 : gi8.a) {
                    try {
                        tg7Var = cookieManager.getCookie(str2);
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                    if (tg7Var instanceof tg7) {
                        tg7Var = null;
                    }
                    String str3 = (String) tg7Var;
                    if (str3 != null) {
                        List listR0 = rp8.r0(str3, new char[]{';'});
                        ArrayList arrayList4 = new ArrayList(j81.r0(listR0, 10));
                        Iterator it = listR0.iterator();
                        while (it.hasNext()) {
                            arrayList4.add(rp8.D0(rp8.w0((String) it.next(), '=')).toString());
                        }
                        arrayList = new ArrayList();
                        int size = arrayList4.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj4 = arrayList4.get(i2);
                            i2++;
                            if (((String) obj4).length() > 0) {
                                arrayList.add(obj4);
                            }
                        }
                    } else {
                        arrayList = 0;
                    }
                    if (arrayList == 0) {
                        arrayList = ge2.X;
                    }
                    for (String str4 : arrayList) {
                        for (String str5 : r55.Z(null, ".spotify.com", Uri.parse(str2).getHost())) {
                            try {
                                cookieManager.setCookie(str2, str4 + "=; Max-Age=0; Expires=Thu, 01 Jan 1970 00:00:00 GMT; Path=/" + (str5 != null ? "; Domain=".concat(str5) : ""));
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
                try {
                    cookieManager.flush();
                } catch (Throwable unused2) {
                }
                List list2 = gi8.a;
                WebStorage webStorage = WebStorage.getInstance();
                Iterator it2 = gi8.a.iterator();
                while (it2.hasNext()) {
                    try {
                        webStorage.deleteOrigin((String) it2.next());
                    } catch (Throwable unused3) {
                    }
                }
                return dj9.a;
            case 13:
                x32.R(obj);
                return dj9.a;
            default:
                x32.R(obj);
                sj8 sj8Var2 = rt0.a;
                Boolean bool = Boolean.FALSE;
                sj8Var2.getClass();
                sj8Var2.n(null, bool);
                ms9.c(false);
                return dj9.a;
        }
    }
}
