package defpackage;

import ai.onnxruntime.R;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.text.NumberFormat;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class kl6 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ kl6(wp7 wp7Var, x46 x46Var, int i) {
        this.X = (byte) 29;
        this.Y = wp7Var;
        this.Z = x46Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0144  */
    @Override // defpackage.v13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj, Object obj2) throws Resources.NotFoundException {
        byte b = this.X;
        zh0 zh0Var = kf1.a;
        il5 il5Var = il5.b;
        byte b2 = 2;
        int i = 0;
        byte b3 = 1;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ((j) obj3).a((wp7) obj4, (lf1) obj, o42.t0(9));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((j) obj3).a((wp7) obj4, (lf1) obj, o42.t0(9));
                break;
            case 2:
                ((Integer) obj2).getClass();
                ((gn6) obj3).a((wp7) obj4, (lf1) obj, o42.t0(9));
                break;
            case 3:
                ((Integer) obj2).getClass();
                ((gn6) obj3).a((wp7) obj4, (lf1) obj, o42.t0(9));
                break;
            case 4:
                ((Integer) obj2).getClass();
                yq6.t((it6) obj3, (cs6) obj4, (lf1) obj, o42.t0(9));
                break;
            case 5:
                it6 it6Var = (it6) obj3;
                u55 u55Var = (u55) obj4;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    String strI = un9.i(R.string.poster_sticker_bird, b33Var);
                    boolean zI = b33Var.i(it6Var);
                    Object objP = b33Var.P();
                    if (zI || objP == zh0Var) {
                        objP = new iq6(it6Var, 0 == true ? (byte) 1 : (byte) 0);
                        b33Var.k0(objP);
                    }
                    f72.n(strI, null, false, false, null, (f13) objP, b33Var, 0, 30);
                    String strI2 = un9.i(R.string.poster_sticker_sparkle, b33Var);
                    hl3 hl3Var = vp6.a;
                    hl3 hl3VarF = wl1.f(null, "sparkles");
                    boolean zI2 = b33Var.i(it6Var);
                    Object objP2 = b33Var.P();
                    if (zI2 || objP2 == zh0Var) {
                        objP2 = new iq6(it6Var, b3);
                        b33Var.k0(objP2);
                    }
                    f72.n(strI2, hl3VarF, false, false, null, (f13) objP2, b33Var, 0, 28);
                    String strI3 = un9.i(R.string.poster_sticker_add, b33Var);
                    hl3 hl3VarF2 = wl1.f(null, "add");
                    boolean zI3 = b33Var.i(u55Var);
                    Object objP3 = b33Var.P();
                    if (zI3 || objP3 == zh0Var) {
                        objP3 = new p71(u55Var, b2);
                        b33Var.k0(objP3);
                    }
                    f72.n(strI3, hl3VarF2, false, false, null, (f13) objP3, b33Var, 0, 28);
                    break;
                } else {
                    b33Var.V();
                    break;
                }
            case 6:
                break;
            case 7:
                fr6 fr6Var = (fr6) obj3;
                Bitmap bitmap = (Bitmap) obj4;
                float fFloatValue = ((Float) obj).floatValue();
                float fFloatValue2 = ((Float) obj2).floatValue();
                float f = fFloatValue * fr6Var.k;
                float f2 = fFloatValue2 * fr6Var.l;
                int iMax = Math.max(2, bitmap.getWidth() / 60);
                float fBlue = 0.0f;
                for (int i2 = -1; i2 < 2; i2++) {
                    for (int i3 = -1; i3 < 2; i3++) {
                        int iM0 = k75.m0((i3 * iMax) + f);
                        int iM02 = k75.m0((i2 * iMax) + f2);
                        if (iM0 >= 0 && iM0 < bitmap.getWidth() && iM02 >= 0 && iM02 < bitmap.getHeight()) {
                            int pixel = bitmap.getPixel(iM0, iM02);
                            i++;
                            fBlue = (((Color.blue(pixel) * 0.0722f) + ((Color.green(pixel) * 0.7152f) + (Color.red(pixel) * 0.2126f))) / 255.0f) + fBlue;
                        }
                    }
                }
                break;
            case 8:
                ((Integer) obj2).getClass();
                v62.j((it6) obj3, (tm5) obj4, (lf1) obj, o42.t0(9));
                break;
            case 9:
                ((Integer) obj2).getClass();
                v62.k((it6) obj3, (ip6) obj4, (lf1) obj, o42.t0(9));
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((Integer) obj2).getClass();
                v62.u((it6) obj3, (gp6) obj4, (lf1) obj, o42.t0(73));
                break;
            case DictionaryEntry.READING /* 11 */:
                ((Integer) obj2).getClass();
                q42.i((gy6) obj3, (NumberFormat) obj4, (lf1) obj, o42.t0(1));
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((Integer) obj2).getClass();
                k07.m((gy6) obj3, (ly6) obj4, (lf1) obj, o42.t0(1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                k07.i((String) obj3, (hl3) obj4, (lf1) obj, o42.t0(1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                o47.k((p27) obj3, (f13) obj4, (lf1) obj, o42.t0(391));
                break;
            case 15:
                ((Integer) obj2).getClass();
                eh9.o((List) obj3, (ll5) obj4, (lf1) obj, o42.t0(1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                ((gn6) obj3).a((wp7) obj4, (lf1) obj, o42.t0(9));
                break;
            case 17:
                ((Integer) obj2).getClass();
                ((gn6) obj3).a((wp7) obj4, (lf1) obj, o42.t0(9));
                break;
            case 18:
                xc7 xc7Var = (xc7) obj3;
                float fFloatValue3 = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                float f3 = xc7Var.X;
                xc7Var.X = ((kq7) obj4).a(fFloatValue3 - f3) + f3;
                break;
            case 19:
                ((Integer) obj2).getClass();
                ps7.a((yt) obj3, (ny3) obj4, (lf1) obj, o42.t0(1));
                break;
            case 20:
                j32 j32Var = (j32) obj3;
                ny3 ny3Var = (ny3) obj4;
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z46 z46VarI = rr5.i(20.0f, 2);
                    ys ysVar = new ys(16.0f, true, new qi0((byte) 6));
                    boolean zI4 = b33Var2.i(j32Var) | b33Var2.i(ny3Var);
                    Object objP4 = b33Var2.P();
                    if (zI4 || objP4 == zh0Var) {
                        objP4 = new y97(j32Var, ny3Var, (byte) 12);
                        b33Var2.k0(objP4);
                    }
                    e32.c(null, null, z46VarI, ysVar, null, null, false, null, (h13) objP4, b33Var2, 24960, 491);
                    break;
                } else {
                    b33Var2.V();
                    break;
                }
            case 21:
                xz7 xz7Var = (xz7) obj3;
                wp7 wp7Var = (wp7) obj4;
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    if (xz7Var != null) {
                        b33Var3.b0(1090981391);
                        xz7Var.g.d(new yz7(wp7Var), b33Var3, 8);
                        b33Var3.q(false);
                        break;
                    } else {
                        b33Var3.b0(-539259693);
                        z69.b(un9.i(R.string.look_page_missing, b33Var3), rr5.f0(il5Var, 20.0f), ((k76) b33Var3.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var3.k(i89.b)).d, b33Var3, 48, 0, 131064);
                        b33Var3.q(false);
                        break;
                    }
                } else {
                    b33Var3.V();
                    break;
                }
            case 22:
                ((Integer) obj2).getClass();
                s38.m0((a28) obj3, (ll5) obj4, (lf1) obj, o42.t0(1));
                break;
            case 23:
                s28 s28Var = (s28) obj3;
                List list = (List) obj4;
                lf1 lf1Var4 = (lf1) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                b33 b33Var4 = (b33) lf1Var4;
                if (!b33Var4.S(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    b33Var4.V();
                    break;
                } else {
                    ce1 ce1VarY = rw.Y(1736184687, new ds7(list, s28Var, (byte) 4), b33Var4);
                    String str = s28Var.b;
                    r28 r28Var = s28Var.c;
                    if (r28Var != null) {
                        String str2 = r28Var.b;
                        if (rp8.e0(str2)) {
                            str2 = null;
                        }
                        if (str2 == null) {
                            b33Var4.b0(-669380542);
                        } else {
                            b33Var4.b0(-669380541);
                            strJ = un9.j(R.string.share_pl_from, new Object[]{str2}, b33Var4);
                        }
                        b33Var4.q(false);
                        kz7.n(ce1VarY, str, strJ, 0.0f, null, b33Var4, 6, 24);
                        break;
                    }
                }
            case 24:
                ((Integer) obj2).getClass();
                l6a.g((r28) obj3, (f13) obj4, (lf1) obj, o42.t0(1));
                break;
            case 25:
                ((Integer) obj2).getClass();
                ((gn6) obj3).a((wp7) obj4, (lf1) obj, o42.t0(9));
                break;
            case 26:
                ((Integer) obj2).getClass();
                ((gn6) obj3).a((wp7) obj4, (lf1) obj, o42.t0(9));
                break;
            case 27:
                ((Integer) obj2).getClass();
                ((rf8) obj3).a((ce1) obj4, (lf1) obj, o42.t0(55));
                break;
            case 28:
                zq5 zq5Var = (zq5) obj3;
                pj8 pj8Var = (pj8) obj4;
                lf1 lf1Var5 = (lf1) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                b33 b33Var5 = (b33) lf1Var5;
                if (b33Var5.S(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    if (((Boolean) zq5Var.getValue()).booleanValue()) {
                        b33Var5.b0(-780540949);
                        th8 th8Var = (th8) pj8Var.getValue();
                        String str3 = th8Var != null ? th8Var.c : null;
                        th8 th8Var2 = (th8) pj8Var.getValue();
                        dt1.f(str3, th8Var2 != null ? th8Var2.a : null, l80.n, b33Var5, 384);
                        b33Var5.q(false);
                        break;
                    } else {
                        b33Var5.b0(-780321996);
                        fi3.a(ah1.a, null, l68.m(il5Var, 44.0f), k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u), b33Var5, 3504, 0);
                        b33Var5.q(false);
                        break;
                    }
                } else {
                    b33Var5.V();
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                tt3.Y((wp7) obj4, (x46) obj3, (lf1) obj, o42.t0(9));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ kl6(br6 br6Var, ne7 ne7Var, Matrix matrix) {
        this.X = (byte) 6;
        this.Z = ne7Var;
        this.Y = matrix;
    }

    public /* synthetic */ kl6(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = obj2;
    }

    public /* synthetic */ kl6(Object obj, Object obj2, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = obj2;
    }
}
