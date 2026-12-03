package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.text.format.Formatter;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ym8 {
    public static hl3 a;

    public static final void a(String str, int i, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1272334243);
        int i3 = i2 | (b33Var.g(str) ? 4 : 2) | (b33Var.e(i) ? 32 : 16) | (b33Var.i(f13Var2) ? 2048 : 1024);
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            String strI = un9.i(R.string.downloads_lower_title, b33Var);
            String strJ = un9.j(i, new Object[]{str}, b33Var);
            String strI2 = un9.i(R.string.look_cancel, b33Var);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new zg8((byte) 11);
                b33Var.k0(objP);
            }
            s22.a(strI, strJ, r55.Z(new d22(strI2, false, false, (f13) objP, 126), new d22(un9.i(R.string.downloads_continue, b33Var), true, false, f13Var2, 120)), f13Var, null, false, null, b33Var, 3072, 112);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh(str, i, f13Var, f13Var2, i2, (byte) 25);
        }
    }

    public static final void b(final aj0 aj0Var, final du6 du6Var, final int i, final hl3 hl3Var, final List list, final long j, final boolean z, final h13 h13Var, lf1 lf1Var, final int i2) {
        final boolean z2;
        String shortFileSize;
        Object obj;
        List list2 = list;
        long j2 = j;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1178927082);
        int i3 = i2 | (b33Var.g(aj0Var) ? 4 : 2) | (b33Var.g(du6Var) ? 32 : 16) | (b33Var.e(i) ? 256 : 128) | (b33Var.g(hl3Var) ? 2048 : 1024) | (b33Var.g(list2) ? 16384 : 8192) | (b33Var.f(j2) ? 131072 : 65536);
        if ((i2 & 1572864) == 0) {
            z2 = z;
            i3 |= b33Var.h(z2) ? 1048576 : 524288;
        } else {
            z2 = z;
        }
        final h13 h13Var2 = h13Var;
        int i4 = i3 | (b33Var.i(h13Var2) ? 8388608 : 4194304);
        if (b33Var.S(i4 & 1, (i4 & 4793491) != 4793490)) {
            Context context = (Context) b33Var.k(ch.b);
            int i5 = i4 >> 3;
            final pj8 pj8VarV1 = aj0Var.v1(du6Var, b33Var, (i5 & 14) | ((i4 << 3) & 112));
            int iIndexOf = list2.indexOf(Integer.valueOf(((Number) pj8VarV1.getValue()).intValue()));
            if (iIndexOf < 0) {
                Iterator it = list2.iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    if (it.hasNext()) {
                        int iAbs = Math.abs(((Number) next).intValue() - ((Number) pj8VarV1.getValue()).intValue());
                        while (true) {
                            Object next2 = it.next();
                            int iAbs2 = Math.abs(((Number) next2).intValue() - ((Number) pj8VarV1.getValue()).intValue());
                            if (iAbs > iAbs2) {
                                iAbs = iAbs2;
                                next = next2;
                            }
                            if (!it.hasNext()) {
                                break;
                            }
                            list2 = list;
                            j2 = j;
                            z2 = z;
                            h13Var2 = h13Var;
                        }
                    }
                    obj = next;
                } else {
                    obj = null;
                }
                Integer num = (Integer) obj;
                iIndexOf = list2.indexOf(Integer.valueOf(num != null ? num.intValue() : ((Number) list2.get(0)).intValue()));
            }
            final int iIntValue = ((Number) list2.get(iIndexOf)).intValue();
            final long j3 = iIntValue < 0 ? Long.MAX_VALUE : 1048576 * iIntValue;
            if (iIntValue == 0) {
                shortFileSize = um2.h(b33Var, -922420843, R.string.downloads_size_off, b33Var, false);
            } else if (iIntValue < 0) {
                shortFileSize = um2.h(b33Var, -922418725, R.string.downloads_size_unlimited, b33Var, false);
            } else {
                b33Var.b0(-922416174);
                b33Var.q(false);
                shortFileSize = Formatter.formatShortFileSize(context, j3);
            }
            final String shortFileSize2 = Formatter.formatShortFileSize(context, j2);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = n62.N(Integer.valueOf(iIndexOf));
                b33Var.k0(objP);
            }
            final zq5 zq5Var = (zq5) objP;
            final String str = shortFileSize;
            final int i6 = iIndexOf;
            final long j4 = j2;
            am7.i(un9.i(i, b33Var), str, hl3Var, z, null, null, null, null, 0, 0, 0L, false, rw.Y(-495405014, new x13() { // from class: vm8
                @Override // defpackage.x13
                public final Object d(Object obj2, Object obj3, Object obj4) {
                    lf1 lf1Var2 = (lf1) obj3;
                    int iIntValue2 = ((Integer) obj4).intValue();
                    ((la1) obj2).getClass();
                    b33 b33Var2 = (b33) lf1Var2;
                    if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                        int i7 = i6;
                        float f = i7;
                        List list3 = list;
                        float fA = 0.0f;
                        x31 x31Var = new x31(0.0f, r55.R(list3));
                        int size = list3.size() - 2;
                        int i8 = size >= 0 ? size : 0;
                        boolean zI = b33Var2.i(list3);
                        Object obj5 = pj8VarV1;
                        boolean zG = zI | b33Var2.g(obj5);
                        Object obj6 = h13Var2;
                        boolean zG2 = zG | b33Var2.g(obj6);
                        Object objP2 = b33Var2.P();
                        zq5 zq5Var2 = zq5Var;
                        Object obj7 = kf1.a;
                        if (zG2 || objP2 == obj7) {
                            objP2 = new kb((Object) list3, obj6, (Object) zq5Var2, obj5, (byte) 28);
                            b33Var2.k0(objP2);
                        }
                        h13 h13Var3 = (h13) objP2;
                        boolean zE = b33Var2.e(i7);
                        Object objP3 = b33Var2.P();
                        if (zE || objP3 == obj7) {
                            objP3 = new t62(i7, (Object) zq5Var2, (byte) 6);
                            b33Var2.k0(objP3);
                        }
                        rw.b(f, h13Var3, null, x31Var, i8, z2, (f13) objP3, 0L, 0L, 0L, b33Var2, 0, 3972);
                        long j5 = j3;
                        if (j5 != Long.MAX_VALUE && j5 > 0) {
                            fA = v62.A(j4 / j5, 0.0f, 1.0f);
                        }
                        xz6 xz6Var = i89.a;
                        long j6 = ((k76) b33Var2.k(xz6Var)).h;
                        long j7 = ((k76) b33Var2.k(xz6Var)).c;
                        il5 il5Var = il5.b;
                        ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 6.0f, 0.0f, 0.0f, 13);
                        boolean zD = b33Var2.d(fA);
                        Object objP4 = b33Var2.P();
                        if (zD || objP4 == obj7) {
                            objP4 = new az4(fA);
                            b33Var2.k0(objP4);
                        }
                        dz6.c((f13) objP4, ll5VarJ0, j6, j7, 1, 0.0f, null, b33Var2, 48, 96);
                        int i9 = iIntValue;
                        String strJ = shortFileSize2;
                        if (i9 >= 0) {
                            strJ = um2.j(strJ, " / ", str);
                        }
                        String str2 = strJ;
                        str2.getClass();
                        z69.b(str2, rr5.j0(il5Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), ((k76) b33Var2.k(xz6Var)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, am7.p(b33Var2), b33Var2, 48, 0, 131064);
                    } else {
                        b33Var2.V();
                    }
                    return dj9.a;
                }
            }, b33Var), b33Var, (i5 & 896) | ((i4 >> 9) & 7168), 196608, 32752);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: wm8
                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    ym8.b(aj0Var, du6Var, i, hl3Var, list, j, z, h13Var, (lf1) obj2, o42.t0(i2 | 1));
                    return dj9.a;
                }
            };
        }
    }

    public static final void c(yz7 yz7Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var;
        Object obj;
        h13 h13Var;
        zq5 zq5Var;
        b33 b33Var2;
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(-1532458556);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? b33Var3.g(yz7Var) : b33Var3.i(yz7Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        byte b = 0;
        if (b33Var3.S(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) b33Var3.k(ch.b);
            bq bqVar = yz7Var.a.a;
            aj0 aj0Var = bqVar.e;
            Object objP = b33Var3.P();
            Object obj2 = kf1.a;
            if (objP == obj2) {
                objP = mj7.s0(b33Var3);
                b33Var3.k0(objP);
            }
            im1 im1Var = (im1) objP;
            Object objP2 = b33Var3.P();
            if (objP2 == obj2) {
                objP2 = n62.N(new q68(0L, 0L, 0L));
                b33Var3.k0(objP2);
            }
            zq5 zq5Var2 = (zq5) objP2;
            boolean zI = b33Var3.i(context);
            Object objP3 = b33Var3.P();
            if (zI || objP3 == obj2) {
                objP3 = new dl8(context, zq5Var2, (ek1) null);
                b33Var3.k0(objP3);
            }
            mj7.W(b33Var3, (v13) objP3, dj9.a);
            pj8 pj8VarV1 = aj0Var.v1(r62.b, b33Var3, 0);
            Object objP4 = b33Var3.P();
            if (objP4 == obj2) {
                objP4 = n62.N(null);
                b33Var3.k0(objP4);
            }
            zq5 zq5Var3 = (zq5) objP4;
            Object objP5 = b33Var3.P();
            if (objP5 == obj2) {
                objP5 = n62.N(null);
                b33Var3.k0(objP5);
            }
            zq5 zq5Var4 = (zq5) objP5;
            Object objP6 = b33Var3.P();
            if (objP6 == obj2) {
                objP6 = n62.N(null);
                b33Var3.k0(objP6);
            }
            zq5 zq5Var5 = (zq5) objP6;
            boolean zI2 = b33Var3.i(context);
            Object objP7 = b33Var3.P();
            if (zI2 || objP7 == obj2) {
                objP7 = new o40(context, (byte) 8);
                b33Var3.k0(objP7);
            }
            h13 h13Var2 = (h13) objP7;
            am7.j(Integer.valueOf(R.string.settings_sec_downloads), 0.0f, rw.Y(1759307663, new kq6((Object) h13Var2, (Object) aj0Var, (Object) zq5Var2, (Object) zq5Var3, (byte) 17), b33Var3), b33Var3, 384);
            am7.j(Integer.valueOf(R.string.downloads_section_song_cache), 0.0f, rw.Y(-977582152, new lb(aj0Var, im1Var, context, bqVar, zq5Var2, pj8VarV1, zq5Var4, zq5Var3), b33Var3), b33Var3, 384);
            am7.j(Integer.valueOf(R.string.downloads_section_image_cache), 0.0f, rw.Y(-1910936489, new kx3(aj0Var, context, im1Var, zq5Var2, zq5Var5, zq5Var3), b33Var3), b33Var3, 384);
            Integer num = (Integer) zq5Var3.getValue();
            byte b2 = 7;
            if (num == null) {
                b33Var3.b0(2033317331);
                b33Var3.q(false);
                obj = obj2;
                h13Var = h13Var2;
                zq5Var = zq5Var4;
                b33Var2 = b33Var3;
            } else {
                b33Var3.b0(2033317332);
                int iIntValue = num.intValue();
                String strI = un9.i(iIntValue, b33Var3);
                String strI2 = un9.i(iIntValue == R.string.downloads_clear_all ? R.string.downloads_clear_all_question : iIntValue == R.string.downloads_cache_clear ? R.string.downloads_cache_clear_question : R.string.downloads_image_clear_question, b33Var3);
                boolean zI3 = b33Var3.i(bqVar) | b33Var3.e(iIntValue) | b33Var3.i(context);
                Object objP8 = b33Var3.P();
                if (zI3 || objP8 == obj2) {
                    objP8 = new nc(bqVar, iIntValue, context, b2);
                    b33Var3.k0(objP8);
                }
                f13 f13Var = (f13) objP8;
                Object objP9 = b33Var3.P();
                if (objP9 == obj2) {
                    objP9 = new y68(zq5Var3, (byte) 29);
                    b33Var3.k0(objP9);
                }
                obj = obj2;
                h13Var = h13Var2;
                zq5Var = zq5Var4;
                s22.d(strI, strI2, f13Var, (f13) objP9, null, null, false, b33Var3, 3072, 240);
                b33 b33Var4 = b33Var3;
                b33Var4.q(false);
                b33Var2 = b33Var4;
            }
            Integer num2 = (Integer) zq5Var.getValue();
            if (num2 == null) {
                b33Var2.b0(2034454783);
                b33Var2.q(false);
            } else {
                b33Var2.b0(2034454784);
                int iIntValue2 = num2.intValue();
                Object objB = h13Var.b(Long.valueOf(((q68) zq5Var2.getValue()).b));
                objB.getClass();
                String str = (String) objB;
                Object objP10 = b33Var2.P();
                if (objP10 == obj) {
                    objP10 = new xm8(zq5Var, b);
                    b33Var2.k0(objP10);
                }
                f13 f13Var2 = (f13) objP10;
                boolean zI4 = b33Var2.i(aj0Var) | b33Var2.e(iIntValue2);
                Object objP11 = b33Var2.P();
                if (zI4 || objP11 == obj) {
                    objP11 = new t62((Object) aj0Var, iIntValue2, (byte) 7);
                    b33Var2.k0(objP11);
                }
                a(str, R.string.downloads_lower_song_text, f13Var2, (f13) objP11, b33Var2, 384);
                b33Var2.q(false);
            }
            Integer num3 = (Integer) zq5Var5.getValue();
            if (num3 == null) {
                b33Var2.b0(2034631049);
                b33Var2.q(false);
                b33Var = b33Var2;
            } else {
                b33Var2.b0(2034631050);
                int iIntValue3 = num3.intValue();
                Object objB2 = h13Var.b(Long.valueOf(((q68) zq5Var2.getValue()).c));
                objB2.getClass();
                String str2 = (String) objB2;
                Object objP12 = b33Var2.P();
                if (objP12 == obj) {
                    objP12 = new xm8(zq5Var5, (byte) 1);
                    b33Var2.k0(objP12);
                }
                f13 f13Var3 = (f13) objP12;
                boolean zI5 = b33Var2.i(aj0Var) | b33Var2.e(iIntValue3) | b33Var2.i(context);
                Object objP13 = b33Var2.P();
                if (zI5 || objP13 == obj) {
                    objP13 = new nc((Object) aj0Var, iIntValue3, (Object) context, (byte) 6);
                    b33Var2.k0(objP13);
                }
                a(str2, R.string.downloads_lower_image_text, f13Var3, (f13) objP13, b33Var2, 384);
                b33Var2.q(false);
                b33Var = b33Var2;
            }
        } else {
            b33Var3.V();
            b33Var = b33Var3;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w80(yz7Var, i, (byte) 5);
        }
    }

    public static final void d(String str, int i, f13 f13Var, h13 h13Var, lf1 lf1Var, int i2) {
        str.getClass();
        f13Var.getClass();
        h13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-153855368);
        int i3 = i2 | (b33Var.g(str) ? 4 : 2) | (b33Var.e(i) ? 32 : 16) | (b33Var.i(h13Var) ? 2048 : 1024);
        byte b = 0;
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            int iB = v62.B(i, 0, 1439);
            final int i4 = iB / 60;
            final int i5 = iB % 60;
            xp5 xp5Var = aa9.a;
            Object[] objArr = new Object[0];
            ya4 ya4Var = new ya4(new mh8((byte) 13), new e59((byte) 14));
            boolean zE = b33Var.e(i4) | b33Var.e(i5);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zE || objP == zh0Var) {
                objP = new f13() { // from class: u99
                    @Override // defpackage.f13
                    public final Object a() {
                        return new da9(i4, i5, 0, true);
                    }
                };
                b33Var.k0(objP);
            }
            da9 da9Var = (da9) f72.V(objArr, ya4Var, (f13) objP, b33Var, 0);
            String strI = un9.i(R.string.playback_alarm_cancel, b33Var);
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new f79((byte) 6);
                b33Var.k0(objP2);
            }
            oo6 oo6Var = new oo6(strI, false, true, false, (f13) objP2, 54);
            String strI2 = un9.i(R.string.playback_alarm_ok, b33Var);
            boolean zI = b33Var.i(da9Var) | ((i3 & 7168) == 2048);
            Object objP3 = b33Var.P();
            if (zI || objP3 == zh0Var) {
                objP3 = new w78(h13Var, da9Var, (byte) 22);
                b33Var.k0(objP3);
            }
            n62.j(str, null, r55.Z(oo6Var, new oo6(strI2, true, false, false, (f13) objP3, 28)), f13Var, null, false, false, rw.Y(1844457061, new j99(da9Var, b), b33Var), b33Var, (i3 & 14) | 12586032, 112);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh(str, i, f13Var, h13Var, i2, (byte) 29);
        }
    }

    public static el9 e(String str) {
        String str2 = v86.Y;
        StringBuilder sb = new StringBuilder();
        sb.append("file:");
        if (str != null) {
            sb.append(str);
        }
        return new el9(sb.toString(), str2, "file", null, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final h34 f(h34 h34Var, Object... objArr) {
        objArr.getClass();
        for (Object obj : objArr) {
            if (obj instanceof String) {
                x34 x34Var = h34Var instanceof x34 ? (x34) h34Var : null;
                h34Var = x34Var != null ? (h34) x34Var.get(obj) : null;
            } else if (obj instanceof Integer) {
                w24 w24Var = h34Var instanceof w24 ? (w24) h34Var : null;
                if (w24Var != null) {
                    h34Var = (h34) i81.M0(((Number) obj).intValue(), w24Var);
                }
            }
            if (h34Var == null) {
                return null;
            }
        }
        return h34Var;
    }

    public static final boolean g(String str, String str2) {
        str.getClass();
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i < str.length()) {
                    char cCharAt = str.charAt(i);
                    int i4 = i3 + 1;
                    if (i3 == 0 && cCharAt != '(') {
                        break;
                    }
                    if (cCharAt == '(') {
                        i2++;
                    } else if (cCharAt == ')' && i2 - 1 == 0 && i3 != str.length() - 1) {
                        break;
                    }
                    i++;
                    i3 = i4;
                } else if (i2 == 0) {
                    return tt3.o0(rp8.D0(str.substring(1, str.length() - 1)).toString(), str2);
                }
            }
        }
        return false;
    }

    public static final long h(File file) {
        File[] fileArrListFiles = file.listFiles();
        long length = 0;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                length += file2.isFile() ? file2.length() : h(file2);
            }
        }
        return length;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void i(String str, ArrayList arrayList, h34 h34Var) {
        if (!(h34Var instanceof x34)) {
            if (h34Var instanceof w24) {
                Iterator it = ((Iterable) h34Var).iterator();
                while (it.hasNext()) {
                    i(str, arrayList, (h34) it.next());
                }
                return;
            }
            return;
        }
        for (Map.Entry entry : ((Map) h34Var).entrySet()) {
            String str2 = (String) entry.getKey();
            h34 h34Var2 = (h34) entry.getValue();
            if (tt3.o0(str2, str)) {
                arrayList.add(h34Var2);
            } else {
                i(str, arrayList, h34Var2);
            }
        }
    }

    public static final h34 j(h34 h34Var, String str) {
        if (!(h34Var instanceof x34)) {
            if (!(h34Var instanceof w24)) {
                return null;
            }
            Iterator it = ((w24) h34Var).X.iterator();
            while (it.hasNext()) {
                h34 h34VarJ = j((h34) it.next(), str);
                if (h34VarJ != null) {
                    return h34VarJ;
                }
            }
            return null;
        }
        x34 x34Var = (x34) h34Var;
        h34 h34Var2 = (h34) x34Var.get(str);
        if (h34Var2 != null) {
            return h34Var2;
        }
        Iterator it2 = x34Var.X.values().iterator();
        while (it2.hasNext()) {
            h34 h34VarJ2 = j((h34) it2.next(), str);
            if (h34VarJ2 != null) {
                return h34VarJ2;
            }
        }
        return null;
    }

    public static final Boolean k(h34 h34Var) {
        c44 c44Var = h34Var instanceof c44 ? (c44) h34Var : null;
        if (c44Var != null) {
            return i34.d(c44Var);
        }
        return null;
    }

    public static final String l(Collection collection) {
        return !collection.isEmpty() ? tp8.z(i81.Q0(collection, ",\n", "\n", "\n", null, 56)).concat("},") : " }";
    }

    public static final qc7 m(td6 td6Var, int i, wd9 wd9Var, c79 c79Var, boolean z, int i2) {
        qc7 qc7VarC = c79Var != null ? c79Var.c(wd9Var.b.n(i)) : qc7.e;
        int iM0 = td6Var.M0(2.0f);
        float f = qc7VarC.a;
        return qc7.b(qc7VarC, z ? (i2 - f) - iM0 : f, z ? i2 - f : iM0 + f, 0.0f, 10);
    }

    public static final String n(el9 el9Var) {
        List listO = o(el9Var);
        String str = el9Var.b;
        if (listO.isEmpty()) {
            return null;
        }
        String str2 = el9Var.e;
        str2.getClass();
        if (!zp8.N(str2, str, false)) {
            str = "";
        }
        return i81.Q0(listO, el9Var.b, str, null, null, 60);
    }

    public static final List o(el9 el9Var) {
        String str = el9Var.e;
        if (str == null) {
            return ge2.X;
        }
        ArrayList arrayList = new ArrayList();
        int i = -1;
        while (i < str.length()) {
            int i2 = i + 1;
            int iB0 = rp8.b0(str, '/', i2, 4);
            if (iB0 == -1) {
                iB0 = str.length();
            }
            String strSubstring = str.substring(i2, iB0);
            if (strSubstring.length() > 0) {
                arrayList.add(strSubstring);
            }
            i = iB0;
        }
        return arrayList;
    }

    public static final tu9 p(View view) {
        tu9 tu9Var;
        Object tag = view.getTag(R.id.coil3_request_manager);
        tu9 tu9Var2 = tag instanceof tu9 ? (tu9) tag : null;
        if (tu9Var2 != null) {
            return tu9Var2;
        }
        synchronized (view) {
            try {
                Object tag2 = view.getTag(R.id.coil3_request_manager);
                tu9Var = tag2 instanceof tu9 ? (tu9) tag2 : null;
                if (tu9Var == null) {
                    tu9Var = new tu9();
                    view.addOnAttachStateChangeListener(tu9Var);
                    view.setTag(R.id.coil3_request_manager, tu9Var);
                }
            } finally {
            }
        }
        return tu9Var;
    }

    public static final hl3 q() {
        hl3 hl3Var = a;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.WifiOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(20.06f, 10.14f);
        w86VarD.e(0.56f, 0.46f, 1.38f, 0.42f, 1.89f, -0.09f);
        w86VarD.e(0.59f, -0.59f, 0.55f, -1.57f, -0.1f, -2.1f);
        w86VarD.e(-3.59f, -2.94f, -8.2f, -4.03f, -12.55f, -3.26f);
        w86VarD.i(2.59f, 2.59f);
        w86VarD.e(2.89f, -0.03f, 5.8f, 0.92f, 8.17f, 2.86f);
        w86VarD.c();
        w86VarD.j(17.79f, 11.97f);
        w86VarD.e(-0.78f, -0.57f, -1.63f, -1.0f, -2.52f, -1.3f);
        w86VarD.i(2.95f, 2.95f);
        w86VarD.e(0.24f, -0.58f, 0.1f, -1.27f, -0.43f, -1.65f);
        w86VarD.c();
        w86VarD.j(13.95f, 16.23f);
        w86VarD.e(-1.22f, -0.63f, -2.68f, -0.63f, -3.91f, 0.0f);
        w86VarD.e(-0.59f, 0.31f, -0.7f, 1.12f, -0.23f, 1.59f);
        w86VarD.i(1.47f, 1.47f);
        w86VarD.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        w86VarD.i(1.47f, -1.47f);
        w86VarD.e(0.49f, -0.47f, 0.39f, -1.28f, -0.21f, -1.59f);
        u06.y(w86VarD, 19.68f, 17.9f, 4.12f, 2.34f);
        w86VarD.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        w86VarD.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        w86VarD.h(5.05f, 6.1f);
        w86VarD.e(-1.01f, 0.5f, -1.99f, 1.11f, -2.89f, 1.85f);
        w86VarD.e(-0.65f, 0.53f, -0.69f, 1.51f, -0.1f, 2.1f);
        w86VarD.e(0.51f, 0.51f, 1.32f, 0.56f, 1.87f, 0.1f);
        w86VarD.e(1.0f, -0.82f, 2.1f, -1.46f, 3.25f, -1.93f);
        w86VarD.i(2.23f, 2.23f);
        w86VarD.e(-1.13f, 0.3f, -2.21f, 0.8f, -3.19f, 1.51f);
        w86VarD.e(-0.69f, 0.5f, -0.73f, 1.51f, -0.13f, 2.11f);
        w86VarD.i(0.01f, 0.01f);
        w86VarD.e(0.49f, 0.49f, 1.26f, 0.54f, 1.83f, 0.13f);
        w86VarD.e(1.19f, -0.84f, 2.58f, -1.26f, 3.97f, -1.29f);
        w86VarD.i(6.37f, 6.37f);
        w86VarD.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        w86VarD.e(0.39f, -0.37f, 0.39f, -1.0f, 0.0f, -1.39f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        a = hl3VarD;
        return hl3VarD;
    }

    public static final List r(h34 h34Var) {
        w24 w24Var = h34Var instanceof w24 ? (w24) h34Var : null;
        return w24Var != null ? w24Var : ge2.X;
    }

    public static final String s(Collection collection) {
        return tp8.z(i81.Q0(collection, ",", null, null, null, 62)).concat(tp8.z(" }"));
    }

    public static final String t(Collection collection) {
        return tp8.z(i81.Q0(collection, ",", null, null, null, 62)).concat(tp8.z("},"));
    }

    public static final Long u(h34 h34Var) {
        Long lValueOf;
        c44 c44Var = h34Var instanceof c44 ? (c44) h34Var : null;
        if (c44Var != null) {
            try {
                lValueOf = Long.valueOf(i34.h(c44Var));
            } catch (f34 unused) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                return lValueOf;
            }
            String strA = c44Var instanceof u34 ? null : c44Var.a();
            if (strA != null) {
                return zp8.Q(strA);
            }
        }
        return null;
    }

    public static final String v(String str, byte[] bArr) {
        int length = str.length();
        int iMax = Math.max(0, length - 2);
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= iMax) {
                if (i == i2) {
                    return str;
                }
                if (i >= length) {
                    l6a.o(0, i2, bArr.length);
                    return new String(bArr, 0, i2, cx0.a);
                }
            } else if (str.charAt(i) == '%') {
                int i3 = i + 3;
                try {
                    String strSubstring = str.substring(i + 1, i3);
                    y76.q(16);
                    bArr[i2] = (byte) Integer.parseInt(strSubstring, 16);
                    i2++;
                    i = i3;
                } catch (NumberFormatException unused) {
                }
            }
            bArr[i2] = (byte) str.charAt(i);
            i2++;
            i++;
        }
    }

    public static final ArrayList w(h34 h34Var) {
        List<h34> listR = r(f(h34Var, "runs"));
        ArrayList arrayList = new ArrayList();
        for (h34 h34Var2 : listR) {
            x34 x34Var = h34Var2 instanceof x34 ? (x34) h34Var2 : null;
            if (x34Var != null) {
                arrayList.add(x34Var);
            }
        }
        return arrayList;
    }

    public static final String x(h34 h34Var) {
        c44 c44Var = h34Var instanceof c44 ? (c44) h34Var : null;
        if (c44Var != null) {
            if (!c44Var.b()) {
                c44Var = null;
            }
            if (c44Var != null) {
                cq3 cq3Var = i34.a;
                if (c44Var instanceof u34) {
                    return null;
                }
                return c44Var.a();
            }
        }
        return null;
    }

    public static final String y(h34 h34Var) {
        x34 x34Var = h34Var instanceof x34 ? (x34) h34Var : null;
        if (x34Var != null) {
            String strX = x((h34) x34Var.get("simpleText"));
            if (strX != null) {
                return strX;
            }
            Object obj = x34Var.get("runs");
            w24 w24Var = obj instanceof w24 ? (w24) obj : null;
            if (w24Var == null) {
                return x((h34) x34Var.get("content"));
            }
            String strQ0 = i81.Q0(w24Var, "", null, null, new e59((byte) 25), 30);
            if (strQ0.length() > 0) {
                return strQ0;
            }
        }
        return null;
    }

    public static el9 z(String str) {
        String strSubstring;
        String strSubstring2;
        String str2 = v86.Y;
        String strL = !tt3.o0(str2, "/") ? zp8.L(str, str2, "/") : str;
        int i = 0;
        boolean z = true;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        while (i < strL.length()) {
            char cCharAt = strL.charAt(i);
            if (cCharAt != '#') {
                if (cCharAt != '/') {
                    if (cCharAt != ':') {
                        if (cCharAt == '?' && i4 == -1 && i2 == -1) {
                            i4 = i + 1;
                        }
                    } else if (z && i4 == -1 && i2 == -1) {
                        int i7 = i + 2;
                        if (i7 < str.length() && str.charAt(i + 1) == '/' && str.charAt(i7) == '/' && i3 == -1) {
                            i5 = i + 3;
                            z = false;
                            i6 = i;
                            i = i7;
                        } else if (strL.equals(str)) {
                            i3 = i + 1;
                            i6 = i;
                            i = i3;
                            i5 = i;
                        }
                    }
                } else if (i3 == -1 && i4 == -1 && i2 == -1) {
                    i3 = i5 == -1 ? 0 : i;
                    z = false;
                }
            } else if (i2 == -1) {
                i2 = i + 1;
            }
            i++;
        }
        int iMin = Math.min(i2 == -1 ? Integer.MAX_VALUE : i2 - 1, strL.length());
        int iMin2 = Math.min(i4 == -1 ? Integer.MAX_VALUE : i4 - 1, iMin);
        if (i5 != -1) {
            strSubstring2 = strL.substring(0, i6);
            strSubstring = strL.substring(i5, Math.min(i3 != -1 ? i3 : Integer.MAX_VALUE, iMin2));
        } else {
            strSubstring = null;
            strSubstring2 = null;
        }
        String strSubstring3 = i3 != -1 ? strL.substring(i3, iMin2) : null;
        String strSubstring4 = i4 != -1 ? strL.substring(i4, iMin) : null;
        String strSubstring5 = i2 != -1 ? strL.substring(i2, strL.length()) : null;
        byte[] bArr = new byte[Math.max(0, Math.max(strSubstring2 != null ? strSubstring2.length() : 0, Math.max(strSubstring != null ? strSubstring.length() : 0, Math.max(strSubstring3 != null ? strSubstring3.length() : 0, Math.max(strSubstring4 != null ? strSubstring4.length() : 0, strSubstring5 != null ? strSubstring5.length() : 0)))) - 2)];
        String strV = strSubstring2 != null ? v(strSubstring2, bArr) : null;
        String strV2 = strSubstring != null ? v(strSubstring, bArr) : null;
        String strV3 = strSubstring3 != null ? v(strSubstring3, bArr) : null;
        if (strSubstring4 != null) {
            v(strSubstring4, bArr);
        }
        if (strSubstring5 != null) {
            v(strSubstring5, bArr);
        }
        return new el9(strL, str2, strV, strV2, strV3);
    }
}
