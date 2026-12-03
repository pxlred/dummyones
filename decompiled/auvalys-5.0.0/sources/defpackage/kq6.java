package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class kq6 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ kq6(String str, String str2, f13 f13Var, f13 f13Var2, int i) {
        this.X = (byte) 10;
        this.Z = str;
        this.Y = str2;
        this.h0 = f13Var;
        this.i0 = f13Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v15, types: [v13] */
    /* JADX WARN: Type inference failed for: r1v31, types: [b33, lf1] */
    /* JADX WARN: Type inference failed for: r3v12, types: [h23] */
    /* JADX WARN: Type inference failed for: r3v17, types: [h23] */
    /* JADX WARN: Type inference failed for: r3v8, types: [h23] */
    /* JADX WARN: Type inference failed for: r4v5, types: [h23] */
    /* JADX WARN: Type inference failed for: r4v58, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v59, types: [i56, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v60 */
    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        boolean z;
        Iterator it;
        String str;
        zq5 zq5Var;
        String str2;
        cp cpVar;
        zq5 zq5Var2;
        byte b;
        byte b2 = this.X;
        il5 il5Var = il5.b;
        byte b3 = 21;
        byte b4 = 9;
        byte b5 = 7;
        zh0 zh0Var = kf1.a;
        final byte b6 = 2;
        int i = 0;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.Y;
        Object obj4 = this.i0;
        Object obj5 = this.h0;
        Object obj6 = this.Z;
        switch (b2) {
            case 0:
                cs6 cs6Var = (cs6) obj6;
                f13 f13Var = (f13) obj5;
                f13 f13Var2 = (f13) obj4;
                it6 it6Var = (it6) obj3;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    if (cs6Var != null) {
                        b33Var.b0(222300683);
                        f72.n(un9.i(R.string.poster_video_replace, b33Var), null, false, false, null, f13Var, b33Var, 0, 30);
                        String strI = un9.i(R.string.poster_photo_choose, b33Var);
                        hl3 hl3Var = vp6.a;
                        f72.n(strI, wl1.f(null, "image"), false, false, null, f13Var2, b33Var, 0, 28);
                        String strI2 = un9.i(R.string.poster_video_remove, b33Var);
                        boolean zI = b33Var.i(it6Var);
                        Object objP = b33Var.P();
                        if (zI || objP == zh0Var) {
                            objP = new de(0, it6Var, it6.class, "removePhoto", "removePhoto()V", 0, (byte) 20);
                            b33Var.k0(objP);
                        }
                        f72.n(strI2, null, false, false, null, (f13) ((h23) objP), b33Var, 0, 30);
                        b33Var.q(false);
                    } else if (it6Var.u()) {
                        b33Var.b0(222607614);
                        f72.n(un9.i(R.string.poster_photo_replace, b33Var), null, false, false, null, f13Var2, b33Var, 0, 30);
                        f72.n(un9.i(R.string.poster_video_choose, b33Var), null, false, false, null, f13Var, b33Var, 0, 30);
                        String strI3 = un9.i(R.string.poster_photo_remove, b33Var);
                        boolean zI2 = b33Var.i(it6Var);
                        Object objP2 = b33Var.P();
                        if (zI2 || objP2 == zh0Var) {
                            objP2 = new de(0, it6Var, it6.class, "removePhoto", "removePhoto()V", 0, (byte) 21);
                            b33Var.k0(objP2);
                        }
                        f72.n(strI3, null, false, false, null, (f13) ((h23) objP2), b33Var, 0, 30);
                        b33Var.q(false);
                    } else {
                        b33Var.b0(222877159);
                        String strI4 = un9.i(R.string.poster_photo_choose, b33Var);
                        hl3 hl3Var2 = vp6.a;
                        f72.n(strI4, wl1.f(null, "image"), false, false, null, f13Var2, b33Var, 0, 28);
                        f72.n(un9.i(R.string.poster_video_choose, b33Var), null, false, false, null, f13Var, b33Var, 0, 30);
                        b33Var.q(false);
                    }
                    if (it6Var.u() && it6Var.r() == null) {
                        b33Var.b0(223221879);
                        if (((Boolean) it6Var.n.getValue()).booleanValue()) {
                            b33Var.b0(1392678574);
                            String strI5 = un9.i(R.string.poster_photo_cutout_remove, b33Var);
                            boolean zI3 = b33Var.i(it6Var);
                            Object objP3 = b33Var.P();
                            if (zI3 || objP3 == zh0Var) {
                                objP3 = new de(0, it6Var, it6.class, "removeCutout", "removeCutout()V", 0, (byte) 23);
                                b33Var.k0(objP3);
                            }
                            f72.n(strI5, null, false, false, null, (f13) ((h23) objP3), b33Var, 0, 30);
                            z = false;
                            b33Var.q(false);
                        } else {
                            b33Var.b0(1392674936);
                            String strI6 = un9.i(R.string.poster_photo_cutout, b33Var);
                            hl3 hl3Var3 = vp6.a;
                            e86 e86Var = di3.a;
                            hl3 hl3VarF = wl1.f(null, "user");
                            boolean zI4 = b33Var.i(it6Var);
                            Object objP4 = b33Var.P();
                            if (zI4 || objP4 == zh0Var) {
                                objP4 = new de(0, it6Var, it6.class, "runCutout", "runCutout()V", 0, (byte) 22);
                                b33Var.k0(objP4);
                            }
                            f72.n(strI6, hl3VarF, false, false, null, (f13) ((h23) objP4), b33Var, 0, 28);
                            z = false;
                            b33Var.q(false);
                        }
                        b33Var.q(z);
                    } else {
                        b33Var.b0(223455402);
                        b33Var.q(false);
                    }
                } else {
                    b33Var.V();
                }
                return dj9Var;
            case 1:
                final it6 it6Var2 = (it6) obj3;
                final dm8 dm8Var = (dm8) obj6;
                Context context = (Context) obj5;
                h13 h13Var = (h13) obj4;
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    String strI7 = un9.i(R.string.poster_mirror, b33Var2);
                    hl3 hl3Var4 = vp6.c;
                    boolean zI5 = b33Var2.i(it6Var2) | b33Var2.i(dm8Var);
                    Object objP5 = b33Var2.P();
                    if (zI5 || objP5 == zh0Var) {
                        final byte b7 = 0;
                        objP5 = new f13() { // from class: jq6
                            @Override // defpackage.f13
                            public final Object a() {
                                Object next;
                                byte b8 = b7;
                                dj9 dj9Var2 = dj9.a;
                                dm8 dm8Var2 = dm8Var;
                                it6 it6Var3 = it6Var2;
                                switch (b8) {
                                    case 0:
                                        it6Var3.o0(dm8Var2.a, false, new up6((byte) 8));
                                        break;
                                    case 1:
                                        String str3 = dm8Var2.a;
                                        it6Var3.getClass();
                                        str3.getClass();
                                        Iterator it2 = it6Var3.s().j.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                next = it2.next();
                                                if (tt3.o0(((dm8) next).a, str3)) {
                                                }
                                            } else {
                                                next = null;
                                            }
                                        }
                                        dm8 dm8Var3 = (dm8) next;
                                        if (dm8Var3 != null) {
                                            if (it6Var3.s().j.size() < 30) {
                                                String string = UUID.randomUUID().toString();
                                                string.getClass();
                                                dm8 dm8VarA = dm8.a(dm8Var3, rp8.A0(10, string), Math.min(it6Var3.s().a.X, dm8Var3.d + 56.0f), Math.min(it6Var3.s().a.Y, dm8Var3.e + 56.0f), 0.0f, 0.0f, false, 230);
                                                fp6 fp6VarS = it6Var3.s();
                                                fp6VarS.getClass();
                                                fp6 fp6VarA = fp6.a(fp6VarS, null, null, null, null, null, null, 0.0f, null, null, i81.a1(dm8VarA, fp6VarS.j), null, null, 0, null, null, 32255);
                                                if (!tt3.o0(fp6VarA, fp6VarS)) {
                                                    fp6 fp6Var = it6Var3.I;
                                                    if (fp6Var != null) {
                                                        fp6VarS = fp6Var;
                                                    }
                                                    it6Var3.M(fp6VarS);
                                                    it6Var3.I = null;
                                                    it6Var3.c0(fp6VarA);
                                                    it6Var3.f();
                                                }
                                                it6Var3.i0(new iu7(dm8VarA.a));
                                                break;
                                            } else {
                                                it6Var3.E.i(Integer.valueOf(R.string.poster_msg_sticker_limit));
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        String str4 = dm8Var2.a;
                                        it6Var3.getClass();
                                        str4.getClass();
                                        it6Var3.i(new sj6(str4, (byte) 14));
                                        it6Var3.i0(hu7.a);
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var2.k0(objP5);
                    }
                    f72.n(strI7, hl3Var4, false, false, null, (f13) objP5, b33Var2, 0, 28);
                    String strI8 = un9.i(R.string.poster_duplicate, b33Var2);
                    hl3 hl3VarF2 = wl1.f(null, "copy");
                    boolean zI6 = b33Var2.i(it6Var2) | b33Var2.i(dm8Var);
                    Object objP6 = b33Var2.P();
                    if (zI6 || objP6 == zh0Var) {
                        final byte b8 = 1;
                        objP6 = new f13() { // from class: jq6
                            @Override // defpackage.f13
                            public final Object a() {
                                Object next;
                                byte b82 = b8;
                                dj9 dj9Var2 = dj9.a;
                                dm8 dm8Var2 = dm8Var;
                                it6 it6Var3 = it6Var2;
                                switch (b82) {
                                    case 0:
                                        it6Var3.o0(dm8Var2.a, false, new up6((byte) 8));
                                        break;
                                    case 1:
                                        String str3 = dm8Var2.a;
                                        it6Var3.getClass();
                                        str3.getClass();
                                        Iterator it2 = it6Var3.s().j.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                next = it2.next();
                                                if (tt3.o0(((dm8) next).a, str3)) {
                                                }
                                            } else {
                                                next = null;
                                            }
                                        }
                                        dm8 dm8Var3 = (dm8) next;
                                        if (dm8Var3 != null) {
                                            if (it6Var3.s().j.size() < 30) {
                                                String string = UUID.randomUUID().toString();
                                                string.getClass();
                                                dm8 dm8VarA = dm8.a(dm8Var3, rp8.A0(10, string), Math.min(it6Var3.s().a.X, dm8Var3.d + 56.0f), Math.min(it6Var3.s().a.Y, dm8Var3.e + 56.0f), 0.0f, 0.0f, false, 230);
                                                fp6 fp6VarS = it6Var3.s();
                                                fp6VarS.getClass();
                                                fp6 fp6VarA = fp6.a(fp6VarS, null, null, null, null, null, null, 0.0f, null, null, i81.a1(dm8VarA, fp6VarS.j), null, null, 0, null, null, 32255);
                                                if (!tt3.o0(fp6VarA, fp6VarS)) {
                                                    fp6 fp6Var = it6Var3.I;
                                                    if (fp6Var != null) {
                                                        fp6VarS = fp6Var;
                                                    }
                                                    it6Var3.M(fp6VarS);
                                                    it6Var3.I = null;
                                                    it6Var3.c0(fp6VarA);
                                                    it6Var3.f();
                                                }
                                                it6Var3.i0(new iu7(dm8VarA.a));
                                                break;
                                            } else {
                                                it6Var3.E.i(Integer.valueOf(R.string.poster_msg_sticker_limit));
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        String str4 = dm8Var2.a;
                                        it6Var3.getClass();
                                        str4.getClass();
                                        it6Var3.i(new sj6(str4, (byte) 14));
                                        it6Var3.i0(hu7.a);
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var2.k0(objP6);
                    }
                    f72.n(strI8, hl3VarF2, false, false, null, (f13) objP6, b33Var2, 0, 28);
                    String strI9 = un9.i(R.string.poster_delete, b33Var2);
                    hl3 hl3VarF3 = wl1.f(null, "trash");
                    boolean zI7 = b33Var2.i(it6Var2) | b33Var2.i(dm8Var);
                    Object objP7 = b33Var2.P();
                    if (zI7 || objP7 == zh0Var) {
                        objP7 = new f13() { // from class: jq6
                            @Override // defpackage.f13
                            public final Object a() {
                                Object next;
                                byte b82 = b6;
                                dj9 dj9Var2 = dj9.a;
                                dm8 dm8Var2 = dm8Var;
                                it6 it6Var3 = it6Var2;
                                switch (b82) {
                                    case 0:
                                        it6Var3.o0(dm8Var2.a, false, new up6((byte) 8));
                                        break;
                                    case 1:
                                        String str3 = dm8Var2.a;
                                        it6Var3.getClass();
                                        str3.getClass();
                                        Iterator it2 = it6Var3.s().j.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                next = it2.next();
                                                if (tt3.o0(((dm8) next).a, str3)) {
                                                }
                                            } else {
                                                next = null;
                                            }
                                        }
                                        dm8 dm8Var3 = (dm8) next;
                                        if (dm8Var3 != null) {
                                            if (it6Var3.s().j.size() < 30) {
                                                String string = UUID.randomUUID().toString();
                                                string.getClass();
                                                dm8 dm8VarA = dm8.a(dm8Var3, rp8.A0(10, string), Math.min(it6Var3.s().a.X, dm8Var3.d + 56.0f), Math.min(it6Var3.s().a.Y, dm8Var3.e + 56.0f), 0.0f, 0.0f, false, 230);
                                                fp6 fp6VarS = it6Var3.s();
                                                fp6VarS.getClass();
                                                fp6 fp6VarA = fp6.a(fp6VarS, null, null, null, null, null, null, 0.0f, null, null, i81.a1(dm8VarA, fp6VarS.j), null, null, 0, null, null, 32255);
                                                if (!tt3.o0(fp6VarA, fp6VarS)) {
                                                    fp6 fp6Var = it6Var3.I;
                                                    if (fp6Var != null) {
                                                        fp6VarS = fp6Var;
                                                    }
                                                    it6Var3.M(fp6VarS);
                                                    it6Var3.I = null;
                                                    it6Var3.c0(fp6VarA);
                                                    it6Var3.f();
                                                }
                                                it6Var3.i0(new iu7(dm8VarA.a));
                                                break;
                                            } else {
                                                it6Var3.E.i(Integer.valueOf(R.string.poster_msg_sticker_limit));
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        String str4 = dm8Var2.a;
                                        it6Var3.getClass();
                                        str4.getClass();
                                        it6Var3.i(new sj6(str4, (byte) 14));
                                        it6Var3.i0(hu7.a);
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var2.k0(objP7);
                    }
                    f72.n(strI9, hl3VarF3, false, false, null, (f13) objP7, b33Var2, 0, 28);
                    String str3 = dm8Var.c;
                    if (dm8Var.b != fm8.h0 || str3 == null) {
                        b33Var2.b0(1408644913);
                        b33Var2.q(false);
                    } else {
                        b33Var2.b0(1408403702);
                        String strI10 = un9.i(R.string.poster_edit, b33Var2);
                        hl3 hl3Var5 = vp6.d;
                        boolean zI8 = b33Var2.i(it6Var2) | b33Var2.i(context) | b33Var2.g(str3) | b33Var2.g(h13Var);
                        Object objP8 = b33Var2.P();
                        if (zI8 || objP8 == zh0Var) {
                            ii6 ii6Var = new ii6((Object) it6Var2, context, (Object) str3, (Object) h13Var, (byte) 2);
                            b33Var2.k0(ii6Var);
                            objP8 = ii6Var;
                        }
                        f72.n(strI10, hl3Var5, false, false, null, (f13) objP8, b33Var2, 0, 28);
                        b33Var2.q(false);
                    }
                } else {
                    b33Var2.V();
                }
                return dj9Var;
            case 2:
                final it6 it6Var3 = (it6) obj3;
                final w69 w69Var = (w69) obj6;
                zq5 zq5Var3 = (zq5) obj5;
                zq5 zq5Var4 = (zq5) obj4;
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    String strI11 = un9.i(R.string.poster_text_add, b33Var3);
                    hl3 hl3Var6 = vp6.a;
                    hl3 hl3VarF4 = wl1.f(null, "add");
                    boolean z2 = it6Var3.s().k.size() < 6;
                    Object objP9 = b33Var3.P();
                    if (objP9 == zh0Var) {
                        objP9 = new q71(zq5Var3, zq5Var4, (byte) 18);
                        b33Var3.k0(objP9);
                    }
                    f72.n(strI11, hl3VarF4, false, z2, null, (f13) objP9, b33Var3, 196608, 20);
                    if (w69Var != null) {
                        b33Var3.b0(-217466095);
                        String strI12 = un9.i(R.string.poster_text_edit, b33Var3);
                        hl3 hl3Var7 = vp6.d;
                        boolean zI9 = b33Var3.i(w69Var);
                        Object objP10 = b33Var3.P();
                        if (zI9 || objP10 == zh0Var) {
                            objP10 = new i56(w69Var, zq5Var3, zq5Var4, b5);
                            b33Var3.k0(objP10);
                        }
                        f72.n(strI12, hl3Var7, false, false, null, (f13) objP10, b33Var3, 0, 28);
                        String strI13 = un9.i(R.string.poster_duplicate, b33Var3);
                        hl3 hl3VarF5 = wl1.f(null, "copy");
                        boolean zI10 = b33Var3.i(it6Var3) | b33Var3.i(w69Var);
                        Object objP11 = b33Var3.P();
                        if (zI10 || objP11 == zh0Var) {
                            final byte b9 = 0;
                            objP11 = new f13() { // from class: pq6
                                @Override // defpackage.f13
                                public final Object a() {
                                    Object next;
                                    byte b10 = b9;
                                    dj9 dj9Var2 = dj9.a;
                                    w69 w69Var2 = w69Var;
                                    it6 it6Var4 = it6Var3;
                                    switch (b10) {
                                        case 0:
                                            String str4 = w69Var2.a;
                                            it6Var4.getClass();
                                            str4.getClass();
                                            Iterator it2 = it6Var4.s().k.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    next = it2.next();
                                                    if (tt3.o0(((w69) next).a, str4)) {
                                                    }
                                                } else {
                                                    next = null;
                                                }
                                            }
                                            w69 w69Var3 = (w69) next;
                                            if (w69Var3 != null) {
                                                if (it6Var4.s().k.size() < 6) {
                                                    String string = UUID.randomUUID().toString();
                                                    string.getClass();
                                                    w69 w69VarA = w69.a(w69Var3, rp8.A0(10, string), null, null, 0, Math.min(it6Var4.s().a.X, w69Var3.e + 56.0f), Math.min(it6Var4.s().a.Y, w69Var3.f + 56.0f), 0.0f, 0.0f, 206);
                                                    fp6 fp6VarS = it6Var4.s();
                                                    fp6VarS.getClass();
                                                    fp6 fp6VarA = fp6.a(fp6VarS, null, null, null, null, null, null, 0.0f, null, null, null, i81.a1(w69VarA, fp6VarS.k), null, 0, null, null, 31743);
                                                    if (!tt3.o0(fp6VarA, fp6VarS)) {
                                                        fp6 fp6Var = it6Var4.I;
                                                        if (fp6Var != null) {
                                                            fp6VarS = fp6Var;
                                                        }
                                                        it6Var4.M(fp6VarS);
                                                        it6Var4.I = null;
                                                        it6Var4.c0(fp6VarA);
                                                        it6Var4.f();
                                                    }
                                                    it6Var4.i0(new ju7(w69VarA.a));
                                                    break;
                                                } else {
                                                    it6Var4.E.i(Integer.valueOf(R.string.poster_msg_text_limit));
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            String str5 = w69Var2.a;
                                            it6Var4.getClass();
                                            str5.getClass();
                                            it6Var4.i(new sj6(str5, (byte) 15));
                                            it6Var4.i0(hu7.a);
                                            break;
                                    }
                                    return dj9Var2;
                                }
                            };
                            b33Var3.k0(objP11);
                        }
                        f72.n(strI13, hl3VarF5, false, false, null, (f13) objP11, b33Var3, 0, 28);
                        String strI14 = un9.i(R.string.poster_delete, b33Var3);
                        hl3 hl3VarF6 = wl1.f(null, "trash");
                        boolean zI11 = b33Var3.i(it6Var3) | b33Var3.i(w69Var);
                        Object objP12 = b33Var3.P();
                        if (zI11 || objP12 == zh0Var) {
                            final byte b10 = 1;
                            objP12 = new f13() { // from class: pq6
                                @Override // defpackage.f13
                                public final Object a() {
                                    Object next;
                                    byte b102 = b10;
                                    dj9 dj9Var2 = dj9.a;
                                    w69 w69Var2 = w69Var;
                                    it6 it6Var4 = it6Var3;
                                    switch (b102) {
                                        case 0:
                                            String str4 = w69Var2.a;
                                            it6Var4.getClass();
                                            str4.getClass();
                                            Iterator it2 = it6Var4.s().k.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    next = it2.next();
                                                    if (tt3.o0(((w69) next).a, str4)) {
                                                    }
                                                } else {
                                                    next = null;
                                                }
                                            }
                                            w69 w69Var3 = (w69) next;
                                            if (w69Var3 != null) {
                                                if (it6Var4.s().k.size() < 6) {
                                                    String string = UUID.randomUUID().toString();
                                                    string.getClass();
                                                    w69 w69VarA = w69.a(w69Var3, rp8.A0(10, string), null, null, 0, Math.min(it6Var4.s().a.X, w69Var3.e + 56.0f), Math.min(it6Var4.s().a.Y, w69Var3.f + 56.0f), 0.0f, 0.0f, 206);
                                                    fp6 fp6VarS = it6Var4.s();
                                                    fp6VarS.getClass();
                                                    fp6 fp6VarA = fp6.a(fp6VarS, null, null, null, null, null, null, 0.0f, null, null, null, i81.a1(w69VarA, fp6VarS.k), null, 0, null, null, 31743);
                                                    if (!tt3.o0(fp6VarA, fp6VarS)) {
                                                        fp6 fp6Var = it6Var4.I;
                                                        if (fp6Var != null) {
                                                            fp6VarS = fp6Var;
                                                        }
                                                        it6Var4.M(fp6VarS);
                                                        it6Var4.I = null;
                                                        it6Var4.c0(fp6VarA);
                                                        it6Var4.f();
                                                    }
                                                    it6Var4.i0(new ju7(w69VarA.a));
                                                    break;
                                                } else {
                                                    it6Var4.E.i(Integer.valueOf(R.string.poster_msg_text_limit));
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            String str5 = w69Var2.a;
                                            it6Var4.getClass();
                                            str5.getClass();
                                            it6Var4.i(new sj6(str5, (byte) 15));
                                            it6Var4.i0(hu7.a);
                                            break;
                                    }
                                    return dj9Var2;
                                }
                            };
                            b33Var3.k0(objP12);
                        }
                        f72.n(strI14, hl3VarF6, false, false, null, (f13) objP12, b33Var3, 0, 28);
                        b33Var3.q(false);
                    } else {
                        b33Var3.b0(-217089383);
                        b33Var3.q(false);
                    }
                } else {
                    b33Var3.V();
                }
                return dj9Var;
            case 3:
                ((Integer) obj2).getClass();
                tt3.U((it6) obj3, (Set) obj6, (h13) obj5, (ll5) obj4, (lf1) obj, o42.t0(9));
                return dj9Var;
            case 4:
                fs6 fs6Var = (fs6) obj6;
                tm5 tm5Var = (tm5) obj5;
                it6 it6Var4 = (it6) obj3;
                String str4 = (String) obj4;
                File file = (File) obj;
                long jLongValue = ((Long) obj2).longValue();
                g76 g76Var = fs6Var.j;
                Object obj7 = g76Var.X;
                Object obj8 = g76Var.Y;
                long j = fs6Var.i;
                StringBuilder sb = new StringBuilder("poster video ");
                sb.append(obj7);
                sb.append("x");
                sb.append(obj8);
                sb.append(" ");
                sb.append(j);
                Log.i("AuvalysPoster", u06.r(sb, " ms made in ", jLongValue, " ms"));
                if (tm5Var == tm5.Y) {
                    it6Var4.o(new gp6(tm5Var, file, "video/mp4", bs9.VIDEO));
                } else {
                    rr5.Y(eh9.l0(it6Var4), null, null, new ji6((Object) it6Var4, (Object) file, (Object) str4, (ek1) null, (byte) 4), 3);
                }
                return dj9Var;
            case 5:
                ((Integer) obj2).getClass();
                k07.g((h07) obj6, (f13) obj5, (f13) obj4, (f13) obj3, (lf1) obj, o42.t0(49));
                return dj9Var;
            case 6:
                ((Integer) obj2).getClass();
                k07.d((py6) obj6, (String) obj4, (f13) obj5, (List) obj3, (lf1) obj, o42.t0(1));
                return dj9Var;
            case 7:
                gy6 gy6Var = (gy6) obj6;
                Context context2 = (Context) obj5;
                im1 im1Var = (im1) obj4;
                List list = (List) obj3;
                lf1 lf1Var4 = (lf1) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                b33 b33Var4 = (b33) lf1Var4;
                if (b33Var4.S(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    int i2 = 0;
                    for (Object obj9 : gy6Var.g) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            r55.l0();
                            throw null;
                        }
                        sx6 sx6Var = (sx6) obj9;
                        boolean zI12 = b33Var4.i(context2) | b33Var4.i(im1Var) | b33Var4.i(list) | b33Var4.e(i2);
                        Object objP13 = b33Var4.P();
                        if (zI12 || objP13 == zh0Var) {
                            objP13 = new j07(context2, im1Var, list, i2);
                            b33Var4.k0(objP13);
                        }
                        k07.k(i3, sx6Var, (f13) objP13, b33Var4, 0);
                        i2 = i3;
                    }
                } else {
                    b33Var4.V();
                }
                return dj9Var;
            case 8:
                ((Integer) obj2).getClass();
                o47.q((fc5) obj6, (f13) obj5, (f13) obj4, (f13) obj3, (lf1) obj, o42.t0(1));
                return dj9Var;
            case 9:
                ((Integer) obj2).getClass();
                ah.p((bq) obj6, (f13) obj5, (v13) obj4, (x46) obj3, (lf1) obj, o42.t0(9));
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((Integer) obj2).getClass();
                ah.d((String) obj6, (String) obj3, (f13) obj5, (f13) obj4, (lf1) obj, o42.t0(3073));
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                ((Integer) obj2).getClass();
                ah.s((za7) obj6, (f13) obj5, (f13) obj4, (f13) obj3, (lf1) obj, o42.t0(1));
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((Integer) obj2).getClass();
                ah.j((String) obj6, (String) obj4, (String) obj3, (f13) obj5, (lf1) obj, o42.t0(1));
                return dj9Var;
            case 13:
                tb9 tb9Var = (tb9) obj6;
                aj0 aj0Var = (aj0) obj5;
                Set set = (Set) obj4;
                ux0 ux0Var = (ux0) obj3;
                lf1 lf1Var5 = (lf1) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                b33 b33Var5 = (b33) lf1Var5;
                if (b33Var5.S(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    boolean zI13 = b33Var5.i(aj0Var) | b33Var5.e(tb9Var.ordinal()) | b33Var5.i(set);
                    Object objP14 = b33Var5.P();
                    if (zI13 || objP14 == zh0Var) {
                        objP14 = new i56((Object) aj0Var, (Object) tb9Var, (Object) set, (byte) 16);
                        b33Var5.k0(objP14);
                    }
                    rw.p(0, ux0Var, b33Var5, (f13) objP14, null, tb9Var, false);
                } else {
                    b33Var5.V();
                }
                return dj9Var;
            case 14:
                ((Integer) obj2).getClass();
                ps7.d((j32) obj6, (wp7) obj5, (ny3) obj4, (h13) obj3, (lf1) obj, o42.t0(65));
                return dj9Var;
            case 15:
                List list2 = (List) obj6;
                xu2 xu2Var = (xu2) obj5;
                wp7 wp7Var = (wp7) obj4;
                zq5 zq5Var5 = (zq5) obj3;
                lf1 lf1Var6 = (lf1) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                ?? r1 = (b33) lf1Var6;
                if (r1.S(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        uz7 uz7Var = (uz7) it2.next();
                        String str5 = uz7Var.b;
                        String str6 = uz7Var.c;
                        String str7 = (String) zq5Var5.getValue();
                        gd7 gd7Var = vz7.b;
                        String strR = d6.R(str7);
                        char[] cArr = new char[1];
                        cArr[i] = ' ';
                        List listR0 = rp8.r0(strR, cArr);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj10 : listR0) {
                            if (!rp8.e0((String) obj10)) {
                                arrayList.add(obj10);
                            }
                        }
                        gd7 gd7Var2 = vz7.b;
                        String strR2 = d6.R(str5);
                        if (strR2.length() != str5.length()) {
                            cpVar = new cp(str5);
                            it = it2;
                            str = str5;
                            zq5Var = zq5Var5;
                            str2 = str6;
                        } else {
                            StringBuilder sb2 = new StringBuilder(16);
                            new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            new ArrayList();
                            sb2.append(str5);
                            int size = arrayList.size();
                            int i4 = i;
                            while (i4 < size) {
                                Object obj11 = arrayList.get(i4);
                                i4++;
                                String str8 = (String) obj11;
                                Iterator it3 = it2;
                                String str9 = str5;
                                int length = 0;
                                while (true) {
                                    zq5Var2 = zq5Var5;
                                    int iC0 = rp8.c0(strR2, str8, length, false, 4);
                                    if (iC0 >= 0) {
                                        arrayList2.add(new zo(new ke8(0L, 0L, ax2.l0, (ww2) null, (xw2) null, (aw2) null, (String) null, 0L, (la0) null, (m69) null, (vw4) null, 0L, (l49) null, (g08) null, 65531), iC0, str8.length() + iC0, 8));
                                        length = iC0 + str8.length();
                                        strR2 = strR2;
                                        zq5Var5 = zq5Var2;
                                        str6 = str6;
                                    }
                                }
                                it2 = it3;
                                zq5Var5 = zq5Var2;
                                str5 = str9;
                            }
                            it = it2;
                            str = str5;
                            zq5Var = zq5Var5;
                            str2 = str6;
                            String string = sb2.toString();
                            ArrayList arrayList3 = new ArrayList(arrayList2.size());
                            int size2 = arrayList2.size();
                            for (int i5 = 0; i5 < size2; i5++) {
                                arrayList3.add(((zo) arrayList2.get(i5)).a(sb2.length()));
                            }
                            cpVar = new cp(string, arrayList3);
                        }
                        cp cpVar2 = cpVar;
                        boolean zI14 = r1.i(xu2Var) | r1.i(wp7Var) | r1.i(uz7Var);
                        f13 f13VarP = r1.P();
                        if (zI14 || f13VarP == zh0Var) {
                            b = 21;
                            f13VarP = new i56(xu2Var, wp7Var, uz7Var, b);
                            r1.k0(f13VarP);
                        } else {
                            b = 21;
                        }
                        am7.i(str, str2, null, false, f13VarP, null, null, cpVar2, 2, 1, 0L, false, null, r1, 0, 54, 61932);
                        zq5Var5 = zq5Var;
                        i = 0;
                        it2 = it;
                    }
                } else {
                    r1.V();
                }
                return dj9Var;
            case 16:
                ((Integer) obj2).getClass();
                l6a.c((wp7) obj6, (m28) obj5, (s28) obj4, (ArrayList) obj3, (lf1) obj, o42.t0(521));
                return dj9Var;
            case 17:
                h13 h13Var2 = (h13) obj6;
                aj0 aj0Var2 = (aj0) obj5;
                zq5 zq5Var6 = (zq5) obj4;
                zq5 zq5Var7 = (zq5) obj3;
                lf1 lf1Var7 = (lf1) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                b33 b33Var6 = (b33) lf1Var7;
                if (b33Var6.S(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    String strI15 = un9.i(R.string.downloads_downloaded_songs, b33Var6);
                    e86 e86Var2 = di3.a;
                    am7.e(strI15, null, wl1.f(null, "drive"), (String) h13Var2.b(Long.valueOf(((q68) zq5Var6.getValue()).a)), false, b33Var6, 0, 18);
                    am7.m(aj0Var2, dg6.u, R.string.playback_auto_download_like, null, wl1.f(null, "download"), false, false, null, false, null, b33Var6, 0, 8168);
                    hl3 hl3VarG = wl1.g("clear_all", "clear_all");
                    Object objP15 = b33Var6.P();
                    if (objP15 == zh0Var) {
                        objP15 = new y68(zq5Var7, (byte) 28);
                        b33Var6.k0(objP15);
                    }
                    am7.a(R.string.downloads_clear_all, null, hl3VarG, false, null, null, (f13) objP15, b33Var6, 100663296, 250);
                } else {
                    b33Var6.V();
                }
                return dj9Var;
            case 18:
                ((Integer) obj2).getClass();
                l80.h((bq) obj6, (p09) obj4, (String) obj3, (f13) obj5, (lf1) obj, o42.t0(3081));
                return dj9Var;
            case 19:
                zq5 zq5Var8 = (zq5) obj6;
                tm8 tm8Var = (tm8) obj5;
                x46 x46Var = (x46) obj4;
                ?? r10 = (v13) obj3;
                lf1 lf1Var8 = (lf1) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                b33 b33Var7 = (b33) lf1Var8;
                if (b33Var7.S(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    ll5 ll5VarM = y06.M(rr5.Z(il5Var, "Container"), new ac4(new a59(zq5Var8, zq5.class, "value", "getValue()Ljava/lang/Object;", 0), x46Var, (byte) 22));
                    b85 b85VarC = de0.c(t.j0, true);
                    int iHashCode = Long.hashCode(b33Var7.U);
                    sb6 sb6VarM = b33Var7.m();
                    ll5 ll5VarB = bi1.B(b33Var7, ll5VarM);
                    ff1.l.getClass();
                    b33Var7.e0();
                    if (b33Var7.T) {
                        b33Var7.l(p74.W0);
                    } else {
                        b33Var7.n0();
                    }
                    nl8.B(b33Var7, t.O0, b85VarC);
                    nl8.B(b33Var7, t.N0, sb6VarM);
                    nl8.B(b33Var7, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var7);
                    nl8.B(b33Var7, t.M0, ll5VarB);
                    r10.l(b33Var7, 0);
                    b33Var7.q(true);
                } else {
                    b33Var7.V();
                }
                return dj9Var;
            case 20:
                g79 g79Var = (g79) obj6;
                bp bpVar = (bp) obj5;
                aq5 aq5Var = (aq5) obj4;
                fl9 fl9Var = (fl9) obj3;
                lf1 lf1Var9 = (lf1) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                b33 b33Var8 = (b33) lf1Var9;
                if (b33Var8.S(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    ll5 ll5VarC = yd5.C(il5Var, new rm8((Object) g79Var, (Object) bpVar, (byte) 14));
                    Object objP16 = b33Var8.P();
                    if (objP16 == zh0Var) {
                        objP16 = new e59(b4);
                        b33Var8.k0(objP16);
                    }
                    ll5 ll5VarX = l6a.x(nw7.b(ll5VarC, false, (h13) objP16).c(new r79(new nv5(g79Var, bpVar, (byte) 6))), aq5Var);
                    on6.a.getClass();
                    ll5 ll5VarL = w22.L(ll5VarX, st3.p);
                    boolean zI15 = b33Var8.i(g79Var) | b33Var8.g(bpVar) | b33Var8.i(fl9Var);
                    Object objP17 = b33Var8.P();
                    if (zI15 || objP17 == zh0Var) {
                        objP17 = new w78(g79Var, bpVar, fl9Var, (byte) 17);
                        b33Var8.k0(objP17);
                    }
                    de0.a(eh9.a0(ll5VarL, aq5Var, null, false, null, null, null, (f13) objP17, 508), b33Var8, 0);
                } else {
                    b33Var8.V();
                }
                return dj9Var;
            case 21:
                ((Integer) obj2).getClass();
                sp8.f((String) obj6, (f13) obj5, (f13) obj4, (q64) obj3, (lf1) obj, o42.t0(7));
                return dj9Var;
            default:
                ye9 ye9Var = (ye9) obj6;
                zq5 zq5Var9 = (zq5) obj5;
                pj8 pj8Var = (pj8) obj4;
                String str10 = (String) obj3;
                lf1 lf1Var10 = (lf1) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                b33 b33Var9 = (b33) lf1Var10;
                if (b33Var9.S(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    String strI16 = un9.i(R.string.lyrics_tr_provider, b33Var9);
                    String strI17 = yd5.I(ye9Var, b33Var9);
                    e86 e86Var3 = di3.a;
                    hl3 hl3VarG2 = wl1.g("explore", "explore");
                    Object objP18 = b33Var9.P();
                    if (objP18 == zh0Var) {
                        objP18 = new xm8(zq5Var9, (byte) 20);
                        b33Var9.k0(objP18);
                    }
                    am7.i(strI16, strI17, hl3VarG2, false, (f13) objP18, null, rw.Y(592877318, new oh(zq5Var9, b5), b33Var9), null, 0, 0, 0L, false, null, b33Var9, 12607488, 0, 65384);
                    if (ye9Var == ye9.n0) {
                        b33Var9.b0(-358100181);
                        String strI18 = un9.i(R.string.lyrics_tr_base_url, b33Var9);
                        String str11 = (String) pj8Var.getValue();
                        String str12 = rp8.e0(str11) ? str10 : str11;
                        hl3 hl3VarF7 = wl1.f(null, "link");
                        Object objP19 = b33Var9.P();
                        if (objP19 == zh0Var) {
                            objP19 = new xm8(zq5Var9, b3);
                            b33Var9.k0(objP19);
                        }
                        am7.i(strI18, str12, hl3VarF7, false, (f13) objP19, null, null, null, 0, 0, 0L, false, null, b33Var9, 24576, 0, 65512);
                    } else {
                        b33Var9.b0(1783919287);
                    }
                    b33Var9.q(false);
                } else {
                    b33Var9.V();
                }
                return dj9Var;
        }
    }

    public /* synthetic */ kq6(fs6 fs6Var, tm5 tm5Var, it6 it6Var, String str) {
        this.X = (byte) 4;
        this.Z = fs6Var;
        this.h0 = tm5Var;
        this.Y = it6Var;
        this.i0 = str;
    }

    public /* synthetic */ kq6(it6 it6Var, Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Y = it6Var;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = obj3;
    }

    public /* synthetic */ kq6(it6 it6Var, Set set, h13 h13Var, ll5 ll5Var, int i) {
        this.X = (byte) 3;
        this.Y = it6Var;
        this.Z = set;
        this.h0 = h13Var;
        this.i0 = ll5Var;
    }

    public /* synthetic */ kq6(py6 py6Var, String str, f13 f13Var, List list, int i) {
        this.X = (byte) 6;
        this.Z = py6Var;
        this.i0 = str;
        this.h0 = f13Var;
        this.Y = list;
    }

    public /* synthetic */ kq6(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = obj3;
        this.Y = obj4;
    }

    public /* synthetic */ kq6(Object obj, Object obj2, String str, f13 f13Var, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.i0 = obj2;
        this.Y = str;
        this.h0 = f13Var;
    }

    public /* synthetic */ kq6(byte b, int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = obj3;
        this.Y = obj4;
    }
}
