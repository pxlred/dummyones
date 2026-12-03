package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w8 implements f13 {
    public final /* synthetic */ byte X;
    public final Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ w8(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    @Override // defpackage.f13
    public final Object a() throws IOException {
        Object nk7Var;
        Object ik7Var;
        byte b = this.X;
        byte b2 = 0;
        ek1 ek1Var = null;
        dj9 dj9Var = dj9.a;
        Object obj = this.Z;
        Object obj2 = this.Y;
        switch (b) {
            case 0:
                ((zq5) obj).setValue((u5) obj2);
                return dj9Var;
            case 1:
                ((wp7) obj2).c.b.b((bc) obj);
                return dj9Var;
            case 2:
                l0 l0Var = ((wp7) obj2).e;
                Map mapSingletonMap = Collections.singletonMap("id", String.valueOf(((vo1) obj).a));
                mapSingletonMap.getClass();
                l0Var.b(new kk7("crash.detail", mapSingletonMap));
                return dj9Var;
            case 3:
                String str = ((s20) obj).a;
                r98 r98Var = ((a30) obj2).j;
                if (r98Var.contains(str)) {
                    r98Var.remove(str);
                } else {
                    r98Var.add(str);
                }
                return dj9Var;
            case 4:
                fg3 fg3Var = (fg3) obj;
                ig3 ig3Var = (ig3) obj2;
                try {
                } catch (IOException e) {
                    fg3Var.d(2, 2, e);
                } catch (Throwable th) {
                    fg3Var.d(3, 3, null);
                    zn9.d(ig3Var);
                    throw th;
                }
                if (!ig3Var.d(true, this)) {
                    throw new IOException("Required SETTINGS preface not received");
                }
                while (ig3Var.d(false, this)) {
                }
                fg3Var.d(1, 9, null);
                zn9.d(ig3Var);
                return dj9Var;
            case 5:
                l0 l0Var2 = ((wp7) obj2).e;
                String str2 = ((wm6) obj).a;
                str2.getClass();
                if (eo2.d("podcast") != null) {
                    Map mapSingletonMap2 = Collections.singletonMap("id", str2);
                    mapSingletonMap2.getClass();
                    nk7Var = new kk7("podcast", mapSingletonMap2);
                } else {
                    nk7Var = new nk7(rp8.m0(str2, "MPSP"));
                }
                l0Var2.b(nk7Var);
                return dj9Var;
            case 6:
                ((zq5) obj).setValue((wm6) obj2);
                return dj9Var;
            case 7:
                ((wp7) obj2).e.b(new jk7(((bu) obj).a));
                return dj9Var;
            case 8:
                ((h13) obj2).b((fk6) obj);
                return dj9Var;
            case 9:
                l0 l0Var3 = ((wp7) obj2).e;
                String str3 = ((od) obj).a;
                if (str3 == null || !zp8.N(str3, "local:", false)) {
                    ik7Var = new ik7(str3);
                } else {
                    Map mapSingletonMap3 = Collections.singletonMap("id", str3);
                    mapSingletonMap3.getClass();
                    ik7Var = new kk7("local_album", mapSingletonMap3);
                }
                l0Var3.b(ik7Var);
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((zq5) obj).setValue(((o64) obj2).a);
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                ((h13) obj2).b(((tr6) obj).a);
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                it6 it6Var = (it6) obj2;
                xr6 xr6Var = (xr6) obj;
                it6Var.getClass();
                xr6Var.getClass();
                it6Var.i.setValue(xr6Var);
                return dj9Var;
            case 13:
                rb2 rb2Var = o47.a;
                ((zq5) obj).setValue((s27) obj2);
                return dj9Var;
            case 14:
                ((zq5) obj).setValue((za7) obj2);
                return dj9Var;
            case 15:
                tr7 tr7Var = (tr7) obj2;
                String str4 = (String) obj;
                str4.getClass();
                im1 im1Var = tr7Var.a;
                px1 px1Var = w32.a;
                rr5.Y(im1Var, mw1.Z, null, new rr7(tr7Var, str4, ek1Var, b2), 2);
                tr7Var.k(new mr8(i81.Z0(tr7Var.d().a, str4), tr7Var.d().b, tr7Var.d().c, tr7Var.d().d, tr7Var.d().e));
                return dj9Var;
            case 16:
                ((h13) obj2).b((rk4) obj);
                return dj9Var;
            case 17:
                ((zq5) obj).setValue(null);
                ((a86) obj2).i(0.0f);
                return dj9Var;
            case 18:
                l0 l0Var4 = ((wp7) obj2).e;
                kh8 kh8Var = (kh8) obj;
                a65 a65Var = new a65();
                a65Var.put("uri", kh8Var.a);
                a65Var.put("name", kh8Var.b);
                String str5 = kh8Var.c;
                if (str5 != null) {
                }
                String str6 = kh8Var.d;
                if (str6 != null) {
                    a65Var.put("cover", str6);
                }
                l0Var4.b(new kk7("spotify_playlist", a65Var.b()));
                return dj9Var;
            case 19:
                ((h13) obj2).b((xb8) obj);
                return dj9Var;
            case 20:
                String str7 = ((e67) obj2).b;
                if (str7 != null) {
                    ((wp7) obj).e.b(new jk7(str7));
                }
                return dj9Var;
            case 21:
                ((wp7) obj2).e.b(new ik7(((d67) obj).a));
                return dj9Var;
            case 22:
                fk6 fk6Var = (fk6) obj2;
                String str8 = fk6Var.e;
                wp7 wp7Var = (wp7) obj;
                if (str8 != null) {
                    wp7Var.e.b(new nk7(str8));
                } else {
                    Map mapSingletonMap4 = Collections.singletonMap("id", fk6Var.a);
                    mapSingletonMap4.getClass();
                    hl8.o(wp7Var, "playlist", mapSingletonMap4);
                }
                return dj9Var;
            default:
                String str9 = ((s09) obj).a;
                str9.getClass();
                Map mapSingletonMap5 = Collections.singletonMap("id", str9);
                mapSingletonMap5.getClass();
                ((l0) obj2).b(new kk7("temu.page", mapSingletonMap5));
                return dj9Var;
        }
    }

    public /* synthetic */ w8(Object obj, Object obj2, boolean z, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = obj2;
    }
}
