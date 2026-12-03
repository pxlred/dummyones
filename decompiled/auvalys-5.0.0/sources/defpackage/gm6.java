package defpackage;

import android.content.Context;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gm6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ String j0;
    public final /* synthetic */ Context k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gm6(String str, Context context, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 1;
        this.j0 = str;
        this.k0 = context;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                return ((gm6) o(ek1Var, im1Var)).q(dj9Var);
            case 1:
                return ((gm6) o(ek1Var, im1Var)).q(dj9Var);
            case 2:
                return ((gm6) o(ek1Var, im1Var)).q(dj9Var);
            case 3:
                return ((gm6) o(ek1Var, im1Var)).q(dj9Var);
            default:
                ((gm6) o(ek1Var, im1Var)).q(dj9Var);
                return dj9Var;
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new gm6(this.k0, this.j0, ek1Var, (byte) 0);
            case 1:
                return new gm6(this.j0, this.k0, ek1Var);
            case 2:
                return new gm6(this.k0, this.j0, ek1Var, (byte) 2);
            case 3:
                return new gm6(this.k0, this.j0, ek1Var, (byte) 3);
            default:
                return new gm6(this.k0, this.j0, ek1Var, (byte) 4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0147  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object tg7Var;
        am6 am6Var;
        Object tg7Var2;
        byte b = this.i0;
        String str = this.j0;
        Context context = this.k0;
        switch (b) {
            case 0:
                x32.R(obj);
                im6 im6Var = im6.a;
                File file = new File(new File(context.getFilesDir(), "playlist_share"), "shared.json");
                he2 he2Var = he2.X;
                if (str == null || str.length() == 0) {
                    return he2Var;
                }
                try {
                    tg7Var = file.isFile() ? kp2.A0(file, cx0.a) : null;
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (tg7Var instanceof tg7) {
                    tg7Var = null;
                }
                String str2 = (String) tg7Var;
                if (str2 == null) {
                    am6Var = new am6("", he2Var);
                } else {
                    if (rp8.e0(str2) || str2.length() >= 2000000) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        try {
                            tg7Var2 = (am6) xl6.c.b(am6.Companion.serializer(), str2);
                        } catch (Throwable th2) {
                            tg7Var2 = new tg7(th2);
                        }
                        am6 am6Var2 = (am6) (tg7Var2 instanceof tg7 ? null : tg7Var2);
                        if (am6Var2 != null) {
                            Map map = am6Var2.b;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry entry : map.entrySet()) {
                                String str3 = (String) entry.getKey();
                                dm6 dm6Var = (dm6) entry.getValue();
                                xl6 xl6Var = xl6.a;
                                str3.getClass();
                                if (xl6.b.d(str3) && !rp8.e0(dm6Var.a)) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            String str4 = am6Var2.a;
                            str4.getClass();
                            am6Var = new am6(str4, linkedHashMap);
                        }
                    }
                }
                return tt3.o0(am6Var.a, str) ? am6Var.b : he2Var;
            case 1:
                x32.R(obj);
                if (str == null) {
                    return null;
                }
                x33 x33Var = x33.a;
                return x33.k(context, x33.o(1080, str), 1080);
            case 2:
                x32.R(obj);
                g76 g76VarK = or8.k(context, str);
                if (g76VarK != null) {
                    return (String) g76VarK.X;
                }
                return null;
            case 3:
                x32.R(obj);
                return or8.k(context, str);
            default:
                x32.R(obj);
                context.getClass();
                str.getClass();
                if (z09.b.d(str)) {
                    new File(new File(context.getFilesDir(), "temu"), u06.n("t_", str, ".json")).delete();
                    new File(new File(context.getFilesDir(), "temu"), u06.n("t_", str, ".etag")).delete();
                }
                return dj9.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gm6(Context context, String str, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = context;
        this.j0 = str;
    }
}
