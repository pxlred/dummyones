package defpackage;

import ai.onnxruntime.R;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.TextPaint;
import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.io.FileOutputStream;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v97 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public final /* synthetic */ float j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v97(Context context, ta7 ta7Var, Bitmap[] bitmapArr, float f, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = context;
        this.l0 = ta7Var;
        this.m0 = bitmapArr;
        this.j0 = f;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((v97) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.m0;
        Object obj3 = this.l0;
        switch (b) {
            case 0:
                return new v97((Context) this.k0, (ta7) obj3, (Bitmap[]) obj2, this.j0, ek1Var);
            default:
                v97 v97Var = new v97((ct9) obj3, (Application) obj2, this.j0, ek1Var);
                v97Var.k0 = obj;
                return v97Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x06c1  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0757  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x085e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0881  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0957  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0a5b A[PHI: r5 r31
      0x0a5b: PHI (r5v46 i69) = (r5v45 i69), (r5v50 i69) binds: [B:157:0x0a2e, B:162:0x0a46] A[DONT_GENERATE, DONT_INLINE]
      0x0a5b: PHI (r31v16 dp5) = (r31v15 dp5), (r31v20 dp5) binds: [B:157:0x0a2e, B:162:0x0a46] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0afc  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x04d0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0262 A[LOOP:0: B:69:0x025c->B:71:0x0262, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02a7 A[LOOP:1: B:73:0x02a1->B:75:0x02a7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0446 A[LOOP:2: B:88:0x043d->B:90:0x0446, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x04bb  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Resources.NotFoundException {
        int i;
        Iterator it;
        ArrayList arrayList;
        Iterator it2;
        String str;
        String str2;
        dp5 dp5Var;
        kp6 kp6Var;
        float f;
        kp6 kp6Var2;
        float f2;
        Iterator it3;
        float fC;
        float f3;
        float fA;
        kp6 kp6Var3;
        kp6 kp6Var4;
        fe7 fe7Var;
        dp5 dp5Var2;
        float f4;
        ArrayList arrayList2;
        g76 g76Var;
        int i2;
        int i3;
        float f5;
        kp6 kp6Var5;
        dp5 dp5Var3;
        int i4;
        ArrayList arrayList3;
        int i5;
        int size;
        int i6;
        float f6;
        float f7;
        int i7;
        kp6 kp6Var6;
        dp5 dp5Var4;
        kp6 kp6Var7;
        dp5 dp5Var5;
        kp6 kp6Var8;
        tg7 tg7Var;
        byte b = this.i0;
        float f8 = this.j0;
        Object obj2 = this.m0;
        Object obj3 = this.l0;
        switch (b) {
            case 0:
                j69 j69Var = j69.a;
                x32.R(obj);
                Context context = (Context) this.k0;
                z44 z44Var = new z44(context);
                w97 w97Var = w97.a;
                ta7 ta7Var = (ta7) obj3;
                ta7Var.getClass();
                Resources resources = context.getResources();
                Locale locale = Locale.getDefault();
                j67 j67Var = ta7Var.a;
                int i8 = j67Var.e;
                List list = j67Var.a;
                String quantityString = resources.getQuantityString(R.plurals.you_n_songs, i8, Integer.valueOf(i8));
                int i9 = j67Var.f;
                String strQ0 = i81.Q0(r55.Z(quantityString, resources.getQuantityString(R.plurals.you_n_artists, i9, Integer.valueOf(i9))), "  ·  ", null, null, null, 62);
                t33 t33Var = (t33) i81.L0(ta7Var.f.a);
                c87 c87Var = ta7Var.g.a;
                String string = context.getString(R.string.app_name);
                string.getClass();
                String string2 = context.getString(R.string.you_recap_kicker);
                string2.getClass();
                locale.getClass();
                String upperCase = string2.toUpperCase(locale);
                upperCase.getClass();
                String str3 = ta7Var.c;
                t87 t87Var = ta7Var.d;
                String str4 = t87Var.a;
                String strA = t87Var.a();
                boolean z = t87Var.b != null;
                String str5 = NumberFormat.getIntegerInstance().format(j67Var.d / 60000);
                str5.getClass();
                String string3 = context.getString(R.string.you_story_minutes);
                string3.getClass();
                String upperCase2 = string3.toUpperCase(locale);
                upperCase2.getClass();
                String string4 = context.getString(R.string.recap6_genre_kicker);
                string4.getClass();
                String upperCase3 = string4.toUpperCase(locale);
                upperCase3.getClass();
                String strW = t33Var != null ? t32.w(context, t33Var.a) : null;
                String string5 = t33Var != null ? context.getString(R.string.recap6_genre_share, Integer.valueOf(t33Var.b)) : null;
                if (string5 == null) {
                    string5 = "";
                }
                String string6 = context.getString(R.string.recap6_character_kicker);
                string6.getClass();
                String upperCase4 = string6.toUpperCase(locale);
                upperCase4.getClass();
                c87Var.getClass();
                switch (c87Var.ordinal()) {
                    case 0:
                        i = R.string.recap6_name_GARUDA;
                        String string7 = context.getString(i);
                        string7.getClass();
                        String str6 = String.format(Locale.ROOT, "%02d / %02d", Arrays.copyOf(new Object[]{Integer.valueOf(c87Var.ordinal() + 1), Integer.valueOf(c87.r0.a())}, 2));
                        String string8 = context.getString(list.size() < 5 ? R.string.you_story_top5_songs : R.string.you_top_songs);
                        string8.getClass();
                        String upperCase5 = string8.toUpperCase(locale);
                        upperCase5.getClass();
                        List listM1 = i81.m1(list, 5);
                        ArrayList arrayList4 = new ArrayList(j81.r0(listM1, 10));
                        it = listM1.iterator();
                        while (it.hasNext()) {
                            xb8 xb8Var = ((f67) it.next()).a;
                            arrayList4.add(new g76(xb8Var.b, xb8Var.c));
                        }
                        String string9 = context.getString(R.string.you_top_artists);
                        string9.getClass();
                        String upperCase6 = string9.toUpperCase(locale);
                        upperCase6.getClass();
                        List listM12 = i81.m1(j67Var.b, 5);
                        arrayList = new ArrayList(j81.r0(listM12, 10));
                        it2 = listM12.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(((e67) it2.next()).c);
                        }
                        str = strW;
                        fe7 fe7Var2 = new fe7(string, upperCase, str3, str4, strA, z, str5, upperCase2, strQ0, upperCase3, str, string5, upperCase4, c87Var, string7, str6, upperCase5, arrayList4, upperCase6, arrayList);
                        str2 = (String) fe7Var2.b;
                        String str7 = (String) fe7Var2.a;
                        o97 o97Var = ta7Var.e;
                        dp5Var = (dp5) z44Var.h0;
                        ArrayList arrayList5 = new ArrayList(120);
                        int iB = o97Var.b(0);
                        int iC = o97.c(iB);
                        arrayList5.add(new xp6(0.0f, 0.0f, 1080.0f, 780.0f, iB));
                        arrayList5.add(new bq6(88.7882f, 92.0f, 46.0f, iC));
                        j69 j69Var2 = j69.a;
                        kp6 kp6Var9 = kp6.j0;
                        String strB = j69.b(string, kp6Var9, 38.0f, 0.0f, 300.0f, dp5Var);
                        arrayList5.add(new aq6(strB, 129.5764f, 105.68f, kp6Var9, 38.0f, iC, 0.0f, 448));
                        float fA2 = (1016.0f - (dp5Var.a(strB, kp6Var9, 38.0f, 0.0f) + 129.5764f)) - 40.0f;
                        String upperCase7 = (upperCase + " · " + str3).toUpperCase(Locale.ROOT);
                        upperCase7.getClass();
                        kp6Var = kp6.k0;
                        arrayList5.add(new aq6(j69.b(upperCase7, kp6Var, 24.0f, 0.14f, fA2, dp5Var), 1016.0f, 100.64f, kp6Var, 24.0f, iC, 0.14f, 256));
                        arrayList5.add(new yp6(800.0f, 400.0f, 280.0f, o97Var.b(1)));
                        arrayList5.add(new yp6(800.0f, 400.0f, 156.0f, -1));
                        kp6 kp6Var10 = kp6.l0;
                        if (str4 != null) {
                            arrayList5.add(new bq6(800.0f, 400.0f, 140.4f, -15856112));
                            kp6Var2 = kp6Var10;
                        } else {
                            if (strA != null) {
                                kp6Var2 = kp6Var10;
                                f = 156.0f;
                                arrayList5.add(new aq6(strA, 800.0f, 453.04f, kp6Var10, 156.0f, -15856112, 0.0f, 192));
                            } else {
                                f = 156.0f;
                                kp6Var2 = kp6Var10;
                            }
                            if (z) {
                                arrayList5.add(new cq6(11, 644.0f, 244.0f, 956.0f, 556.0f, f, 0, 0));
                            }
                        }
                        kp6 kp6Var11 = kp6Var2;
                        i69 i69VarD = j69.d(j69Var2, str4 != null ? upperCase : str4, kp6Var11, 104.0f, 54.0f, 420.0f, 3, dp5Var);
                        kp6 kp6Var12 = kp6Var11;
                        float f9 = i69VarD.a;
                        f2 = 0.74f;
                        it3 = i69VarD.b.iterator();
                        float f10 = (f9 * 0.74f) + 250.0f;
                        while (it3.hasNext()) {
                            kp6 kp6Var13 = kp6Var12;
                            arrayList5.add(new aq6((String) it3.next(), 64.0f, f10, kp6Var13, i69VarD.a, iC, 0.0f, 448));
                            f10 = (0.94f * f9) + f10;
                            kp6Var12 = kp6Var13;
                        }
                        kp6 kp6Var14 = kp6Var12;
                        j69 j69Var3 = j69.a;
                        String str8 = (String) fe7Var2.c;
                        kp6 kp6Var15 = kp6.i0;
                        kp6 kp6Var16 = kp6Var15;
                        arrayList5.add(new aq6(j69.b(str8, kp6Var15, 28.0f, 0.0f, 420.0f, dp5Var), 64.0f, (f10 - (f9 * 0.94f)) + 56.0f, kp6Var15, 28.0f, iC, 0.0f, 448));
                        fC = j69.c(str7, kp6Var14, 280.0f, 100.0f, 540.0f, dp5Var);
                        while (true) {
                            if (fC <= 100.0f) {
                                f3 = f2;
                                if (dp5Var.a(str7, kp6Var14, fC, 0.0f) > x32.g(fC)) {
                                    fC -= 4.0f;
                                    f2 = f3;
                                }
                            } else {
                                f3 = f2;
                            }
                        }
                        j69 j69Var4 = j69.a;
                        float f11 = fC;
                        String strB2 = j69.b(str7, kp6Var14, f11, 0.0f, x32.g(fC), dp5Var);
                        arrayList5.add(new aq6(strB2, 64.0f, 736.0f, kp6Var14, f11, iC, 0.0f, 448));
                        fA = dp5Var.a(strB2, kp6Var14, f11, 0.0f) + 64.0f + 24.0f;
                        if (dp5Var.a(str2, kp6Var, 34.0f, 0.1f) + fA > 1016.0f) {
                            arrayList5.add(new aq6(str2, fA, 726.0f, kp6Var, 34.0f, iC, 0.1f, 384));
                            kp6Var3 = kp6Var;
                        } else {
                            aq6 aq6Var = new aq6(str2, 64.0f, (736.0f - (0.76f * f11)) - 18.0f, kp6Var, 34.0f, iC, 0.1f, 384);
                            kp6Var3 = kp6Var;
                            arrayList5.add(aq6Var);
                        }
                        int iB2 = o97Var.b(2);
                        int iB3 = o97Var.b(1);
                        if (str == null) {
                            arrayList5.add(new xp6(0.0f, 780.0f, 540.0f, 1100.0f, iB2));
                            int iC2 = o97.c(iB2);
                            kp6 kp6Var17 = kp6Var3;
                            arrayList5.add(new aq6(j69.b((String) fe7Var2.d, kp6Var3, 24.0f, 0.14f, 436.0f, dp5Var), 64.0f, 844.0f, kp6Var17, 24.0f, iC2, 0.14f, 384));
                            i69 i69VarD2 = j69.d(j69Var4, str, kp6Var14, 128.0f, 40.0f, 436.0f, 2, dp5Var);
                            if (i69VarD2.b.size() <= 1 || i69VarD2.a * 1.7f <= 156.0f) {
                                dp5Var5 = dp5Var;
                                kp6Var8 = kp6Var14;
                            } else {
                                i69VarD2 = j69.d(j69Var4, str, kp6Var14, 91.7647f, 40.0f, 436.0f, 2, dp5Var);
                                kp6Var8 = kp6Var14;
                                dp5Var5 = dp5Var;
                            }
                            List list2 = i69VarD2.b;
                            float f12 = i69VarD2.a;
                            float f13 = f12 * f3;
                            float size2 = (156.0f - ((((list2.size() - 1) * f12) * 0.96f) + f13)) / 2.0f;
                            f4 = 0.0f;
                            if (size2 < 0.0f) {
                                size2 = 0.0f;
                            }
                            float f14 = 868.0f + size2 + f13;
                            Iterator it4 = list2.iterator();
                            float f15 = f14;
                            while (it4.hasNext()) {
                                arrayList5.add(new aq6((String) it4.next(), 64.0f, f15, kp6Var8, i69VarD2.a, iC2, 0.0f, 448));
                                f15 = (f12 * 0.96f) + f15;
                            }
                            kp6Var4 = kp6Var8;
                            j69 j69Var5 = j69.a;
                            String upperCase8 = ((String) fe7Var2.e).toUpperCase(Locale.ROOT);
                            upperCase8.getClass();
                            dp5Var2 = dp5Var5;
                            kp6Var3 = kp6Var17;
                            arrayList5.add(new aq6(j69.b(upperCase8, kp6Var3, 22.0f, 0.1f, 436.0f, dp5Var2), 64.0f, 1060.0f, kp6Var17, 22.0f, iC2, 0.1f, 384));
                            arrayList5.add(new xp6(540.0f, 780.0f, 1080.0f, 1100.0f, -15856112));
                            fe7Var = fe7Var2;
                            arrayList2 = arrayList5;
                            x32.h(arrayList2, fe7Var, dp5Var2, 580.0f, iB3, o97.c(iB3), false);
                        } else {
                            kp6Var4 = kp6Var14;
                            fe7Var = fe7Var2;
                            dp5Var2 = dp5Var;
                            f4 = 0.0f;
                            arrayList5.add(new xp6(0.0f, 780.0f, 1080.0f, 1100.0f, -15856112));
                            arrayList2 = arrayList5;
                            x32.h(arrayList2, fe7Var, dp5Var2, 64.0f, iB3, o97.c(iB3), true);
                        }
                        ArrayList arrayList6 = arrayList2;
                        fe7 fe7Var3 = fe7Var;
                        int iK0 = mj7.K0(0.45f, -15856112, -1);
                        int iK02 = mj7.K0(0.1f, -1, -15856112);
                        int iA = o97Var.a(-1, 0);
                        arrayList6.add(new xp6(0.0f, 1100.0f, 1080.0f, 1920.0f, -1));
                        dp5 dp5Var6 = dp5Var2;
                        kp6 kp6Var18 = kp6Var3;
                        arrayList6.add(new aq6(j69.b((String) fe7Var3.j, kp6Var3, 24.0f, 0.14f, 952.0f, dp5Var2), 64.0f, 1156.0f, kp6Var18, 24.0f, -15856112, 0.14f, 384));
                        g76Var = (g76) i81.L0(arrayList4);
                        kp6 kp6Var19 = kp6.h0;
                        if (g76Var == null) {
                            String str9 = (String) g76Var.X;
                            String str10 = (String) g76Var.Y;
                            i4 = iK0;
                            arrayList6.add(new cq6(0, 64.0f, 1180.0f, 264.0f, 1380.0f, 0.0f, iK02, i4));
                            kp6 kp6Var20 = kp6Var4;
                            arrayList6.add(new aq6("1", 304.0f, 1212.56f, kp6Var20, 44.0f, iA, 0.0f, 448));
                            i2 = iK02;
                            i3 = 0;
                            f5 = 2.0f;
                            dp5Var3 = dp5Var6;
                            arrayList3 = arrayList4;
                            i5 = 2;
                            i69 i69VarD3 = j69.d(j69Var, str9, kp6Var20, 72.0f, 40.0f, 712.0f, 2, dp5Var3);
                            List list3 = i69VarD3.b;
                            float f16 = i69VarD3.a;
                            float f17 = f16 * f3;
                            float size3 = (140.0f - (((((list3.size() - 1) * f16) * 0.95f) + f17) + (str10.length() > 0 ? 48.0f : f4))) / 2.0f;
                            if (size3 < f4) {
                                size3 = f4;
                            }
                            Iterator it5 = list3.iterator();
                            float f18 = size3 + 1240.0f + f17;
                            while (it5.hasNext()) {
                                arrayList6.add(new aq6((String) it5.next(), 304.0f, f18, kp6Var20, i69VarD3.a, -15856112, 0.0f, 448));
                                f18 = (f16 * 0.95f) + f18;
                            }
                            float f19 = f18;
                            kp6Var4 = kp6Var20;
                            if (str10.length() > 0) {
                                j69 j69Var6 = j69.a;
                                aq6 aq6Var2 = new aq6(j69.b(str10, kp6Var19, 28.0f, 0.0f, 712.0f, dp5Var3), 304.0f, (f19 - (f16 * 0.95f)) + 46.0f, kp6Var19, 28.0f, i4, 0.0f, 448);
                                kp6Var5 = kp6Var19;
                                i4 = i4;
                                arrayList6.add(aq6Var2);
                            } else {
                                kp6Var5 = kp6Var19;
                            }
                        } else {
                            i2 = iK02;
                            i3 = 0;
                            f5 = 2.0f;
                            kp6Var5 = kp6Var19;
                            dp5Var3 = dp5Var6;
                            i4 = iK0;
                            arrayList3 = arrayList4;
                            i5 = 2;
                        }
                        int i10 = i3;
                        for (g76 g76Var2 : i81.m1(i81.F0(arrayList3, 1), 4)) {
                            int i11 = i10 + 1;
                            float f20 = (i10 * 62.0f) + 1404.0f;
                            int i12 = i10 + 2;
                            kp6 kp6Var21 = kp6Var4;
                            int i13 = iA;
                            arrayList6.add(new aq6(String.valueOf(i12), 64.0f, f20 + 36.0f, kp6Var21, 34.0f, i13, 0.0f, 448));
                            int i14 = i4;
                            arrayList6.add(new cq6(i12, 112.0f, f20, 162.0f, f20 + 50.0f, 4.0f, i2, i4));
                            j69 j69Var7 = j69.a;
                            Object obj4 = g76Var2.X;
                            Object obj5 = g76Var2.Y;
                            kp6 kp6Var22 = kp6Var16;
                            dp5 dp5Var7 = dp5Var3;
                            float fC2 = j69.c((String) obj4, kp6Var22, 26.0f, 20.0f, 834.0f, dp5Var7);
                            kp6Var16 = kp6Var22;
                            arrayList6.add(new aq6(j69.b((String) g76Var2.X, kp6Var22, fC2, 0.0f, 834.0f, dp5Var7), 182.0f, f20 + 22.0f, kp6Var22, fC2, -15856112, 0.0f, 448));
                            if (((CharSequence) obj5).length() > 0) {
                                kp6Var7 = kp6Var5;
                                dp5Var3 = dp5Var7;
                                arrayList6.add(new aq6(j69.b((String) obj5, kp6Var7, 21.0f, 0.0f, 834.0f, dp5Var7), 182.0f, f20 + 47.0f, kp6Var7, 21.0f, i14, 0.0f, 448));
                            } else {
                                kp6Var7 = kp6Var5;
                                dp5Var3 = dp5Var7;
                            }
                            kp6Var5 = kp6Var7;
                            iA = i13;
                            i4 = i14;
                            kp6Var4 = kp6Var21;
                            i10 = i11;
                        }
                        int i15 = i4;
                        if (!arrayList.isEmpty()) {
                            float fB = (4 - v62.B(arrayList3.size() - 1, i3, 4)) * 62.0f;
                            float f21 = 1660.0f - fB;
                            float f22 = 1016.0f;
                            arrayList6.add(new xp6(64.0f, f21, 1016.0f, f21 + f5, mj7.K0(0.12f, -1, -15856112)));
                            j69 j69Var8 = j69.a;
                            dp5 dp5Var8 = dp5Var3;
                            arrayList6.add(new aq6(j69.b((String) fe7Var3.k, kp6Var18, 24.0f, 0.14f, 952.0f, dp5Var8), 64.0f, 1704.0f - fB, kp6Var18, 24.0f, -15856112, 0.14f, 384));
                            int i16 = i3;
                            for (String str11 : i81.m1(arrayList, 5)) {
                                int i17 = i16 + 1;
                                float f23 = (i16 * 214.0f) + 112.0f;
                                float f24 = 1724.0f - fB;
                                int i18 = i15;
                                i15 = i18;
                                arrayList6.add(new cq6(i16 + 6, f23 - 48.0f, f24, f23 + 48.0f, f24 + 96.0f, 48.0f, i2, i18));
                                float fMin = Math.min(200.0f, Math.min(((f23 + 107.0f) - 7.0f) - 64.0f, f22 - ((f23 - 107.0f) + 7.0f)));
                                j69 j69Var9 = j69.a;
                                kp6 kp6Var23 = kp6Var16;
                                dp5 dp5Var9 = dp5Var8;
                                i69 i69VarD4 = j69.d(j69Var9, str11, kp6Var23, 22.0f, 17.0f, fMin, 1, dp5Var9);
                                dp5 dp5Var10 = dp5Var9;
                                if (i69VarD4.c) {
                                    i69VarD4 = null;
                                }
                                if (i69VarD4 == null) {
                                    i69VarD4 = j69.d(j69Var9, str11, kp6Var23, 20.0f, 15.0f, fMin, 2, dp5Var10);
                                    dp5Var10 = dp5Var10;
                                    if (i69VarD4.c) {
                                        i69VarD4 = null;
                                    }
                                    if (i69VarD4 == null) {
                                        i69VarD4 = j69.d(j69Var9, str11, kp6Var23, 17.0f, 14.0f, fMin, 3, dp5Var10);
                                        kp6Var6 = kp6Var23;
                                        dp5Var4 = dp5Var10;
                                    } else {
                                        kp6Var6 = kp6Var23;
                                        dp5Var4 = dp5Var10;
                                    }
                                }
                                float f25 = i69VarD4.a;
                                List<String> list4 = i69VarD4.b;
                                float f26 = f22;
                                int i19 = i5;
                                float f27 = (1854.0f - fB) - (list4.size() > i19 ? 10.0f : f4);
                                float f28 = f27;
                                for (String str12 : list4) {
                                    float fA3 = dp5Var4.a(str12, kp6Var6, f25, f4);
                                    kp6 kp6Var24 = kp6Var6;
                                    arrayList6.add(new aq6(str12, v62.A(f23 - (fA3 / f5), 64.0f, f26 - fA3), f28, kp6Var24, i69VarD4.a, -15856112, 0.0f, 448));
                                    f28 = (1.14f * f25) + f28;
                                    kp6Var6 = kp6Var24;
                                    i19 = 2;
                                    f4 = 0.0f;
                                }
                                i16 = i17;
                                i5 = i19;
                                kp6Var16 = kp6Var6;
                                f22 = f26;
                                dp5Var8 = dp5Var4;
                            }
                        }
                        w97 w97Var2 = w97.a;
                        Bitmap[] bitmapArr = (Bitmap[]) obj2;
                        float f29 = 1080.0f;
                        float f30 = 1920.0f;
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(k75.m0(1080.0f * f8), k75.m0(1920.0f * f8), Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap.getClass();
                        Canvas canvas = new Canvas(bitmapCreateBitmap);
                        canvas.scale(f8, f8);
                        Paint paint = new Paint(7);
                        size = arrayList6.size();
                        i6 = 0;
                        while (i6 < size) {
                            Object obj6 = arrayList6.get(i6);
                            i6++;
                            dq6 dq6Var = (dq6) obj6;
                            if (dq6Var instanceof xp6) {
                                xp6 xp6Var = (xp6) dq6Var;
                                paint.setColor(xp6Var.e);
                                canvas.drawRect(xp6Var.a, xp6Var.b, xp6Var.c, xp6Var.d, paint);
                            } else if (dq6Var instanceof yp6) {
                                yp6 yp6Var = (yp6) dq6Var;
                                paint.setColor(yp6Var.d);
                                canvas.drawCircle(yp6Var.a, yp6Var.b, yp6Var.c, paint);
                            } else {
                                if (dq6Var instanceof cq6) {
                                    cq6 cq6Var = (cq6) dq6Var;
                                    int i20 = cq6Var.h;
                                    int i21 = cq6Var.a;
                                    bitmapArr.getClass();
                                    Bitmap bitmap = (i21 < 0 || i21 >= bitmapArr.length) ? null : bitmapArr[i21];
                                    float f31 = cq6Var.b;
                                    float f32 = cq6Var.f;
                                    f6 = f29;
                                    f7 = f30;
                                    i7 = size;
                                    RectF rectF = new RectF(f31, cq6Var.c, cq6Var.d, cq6Var.e);
                                    if (bitmap == null || bitmap.isRecycled() || bitmap.getWidth() == 0 || bitmap.getHeight() == 0) {
                                        int i22 = cq6Var.g;
                                        if (i22 != 0) {
                                            paint.setColor(i22);
                                            canvas.drawRoundRect(rectF, f32, f32, paint);
                                            if (i20 != 0) {
                                                w97.b(canvas, rectF.centerX(), rectF.centerY(), rectF.height() * (rectF.height() < 120.0f ? 0.42f : 0.28f), i20);
                                            }
                                        }
                                    } else {
                                        paint.setColor(-16777216);
                                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                                        float fMax = Math.max(rectF.width() / bitmap.getWidth(), rectF.height() / bitmap.getHeight());
                                        Matrix matrix = new Matrix();
                                        matrix.setScale(fMax, fMax);
                                        matrix.postTranslate(((rectF.width() - (bitmap.getWidth() * fMax)) / f5) + rectF.left, ((rectF.height() - (bitmap.getHeight() * fMax)) / f5) + rectF.top);
                                        bitmapShader.setLocalMatrix(matrix);
                                        paint.setShader(bitmapShader);
                                        canvas.drawRoundRect(rectF, f32, f32, paint);
                                        paint.setShader(null);
                                    }
                                } else {
                                    f6 = f29;
                                    i7 = size;
                                    f7 = f30;
                                    if (dq6Var instanceof aq6) {
                                        aq6 aq6Var3 = (aq6) dq6Var;
                                        String str13 = aq6Var3.a;
                                        if (str13.length() != 0) {
                                            TextPaint textPaintM = z44Var.M(aq6Var3.d, aq6Var3.e, aq6Var3.g);
                                            textPaintM.setColor(aq6Var3.f);
                                            float fMeasureText = textPaintM.measureText(str13);
                                            float f33 = aq6Var3.b;
                                            if (aq6Var3.i) {
                                                fMeasureText /= f5;
                                            } else {
                                                if (aq6Var3.h) {
                                                }
                                                canvas.drawText(str13, f33, aq6Var3.c, textPaintM);
                                            }
                                            f33 -= fMeasureText;
                                            canvas.drawText(str13, f33, aq6Var3.c, textPaintM);
                                        }
                                    } else if (dq6Var instanceof bq6) {
                                        bq6 bq6Var = (bq6) dq6Var;
                                        w97.b(canvas, bq6Var.a, bq6Var.b, bq6Var.c, bq6Var.d);
                                    } else {
                                        if (!(dq6Var instanceof zp6)) {
                                            k91.d();
                                            return null;
                                        }
                                        zp6 zp6Var = (zp6) dq6Var;
                                        lt0 lt0Var = new lt0();
                                        v02 v02VarG = w02.g();
                                        wf wfVarA = xf.a(canvas);
                                        kt0 kt0Var = lt0Var.X;
                                        r02 r02Var = kt0Var.a;
                                        y64 y64Var = kt0Var.b;
                                        it0 it0Var = kt0Var.c;
                                        Bitmap[] bitmapArr2 = bitmapArr;
                                        long j = kt0Var.d;
                                        kt0Var.a = v02VarG;
                                        kt0Var.b = y64.X;
                                        kt0Var.c = wfVarA;
                                        kt0Var.d = (Float.floatToRawIntBits(f6) << 32) | (Float.floatToRawIntBits(f7) & 4294967295L);
                                        wfVarA.i();
                                        HashMap map = j87.a;
                                        long j2 = zp6Var.e << 32;
                                        j87.a(lt0Var, zp6Var.a, new ld2(0L, j2, j2, zp6Var.f << 32), (Float.floatToRawIntBits(zp6Var.b) << 32) | (Float.floatToRawIntBits(zp6Var.c) & 4294967295L), zp6Var.d, 0.0f, 0.0f, 112);
                                        wfVarA.q();
                                        kt0Var.a = r02Var;
                                        kt0Var.b = y64Var;
                                        kt0Var.c = it0Var;
                                        kt0Var.d = j;
                                        f29 = f6;
                                        f30 = f7;
                                        size = i7;
                                        bitmapArr = bitmapArr2;
                                        bitmapCreateBitmap = bitmapCreateBitmap;
                                        canvas = canvas;
                                    }
                                }
                                f29 = f6;
                                f30 = f7;
                                size = i7;
                            }
                        }
                        return bitmapCreateBitmap;
                    case 1:
                        i = R.string.recap6_name_DRAGON;
                        String string72 = context.getString(i);
                        string72.getClass();
                        String str62 = String.format(Locale.ROOT, "%02d / %02d", Arrays.copyOf(new Object[]{Integer.valueOf(c87Var.ordinal() + 1), Integer.valueOf(c87.r0.a())}, 2));
                        String string82 = context.getString(list.size() < 5 ? R.string.you_story_top5_songs : R.string.you_top_songs);
                        string82.getClass();
                        String upperCase52 = string82.toUpperCase(locale);
                        upperCase52.getClass();
                        List listM13 = i81.m1(list, 5);
                        ArrayList arrayList42 = new ArrayList(j81.r0(listM13, 10));
                        it = listM13.iterator();
                        while (it.hasNext()) {
                        }
                        String string92 = context.getString(R.string.you_top_artists);
                        string92.getClass();
                        String upperCase62 = string92.toUpperCase(locale);
                        upperCase62.getClass();
                        List listM122 = i81.m1(j67Var.b, 5);
                        arrayList = new ArrayList(j81.r0(listM122, 10));
                        it2 = listM122.iterator();
                        while (it2.hasNext()) {
                        }
                        str = strW;
                        fe7 fe7Var22 = new fe7(string, upperCase, str3, str4, strA, z, str5, upperCase2, strQ0, upperCase3, str, string5, upperCase4, c87Var, string72, str62, upperCase52, arrayList42, upperCase62, arrayList);
                        str2 = (String) fe7Var22.b;
                        String str72 = (String) fe7Var22.a;
                        o97 o97Var2 = ta7Var.e;
                        dp5Var = (dp5) z44Var.h0;
                        ArrayList arrayList52 = new ArrayList(120);
                        int iB4 = o97Var2.b(0);
                        int iC3 = o97.c(iB4);
                        arrayList52.add(new xp6(0.0f, 0.0f, 1080.0f, 780.0f, iB4));
                        arrayList52.add(new bq6(88.7882f, 92.0f, 46.0f, iC3));
                        j69 j69Var22 = j69.a;
                        kp6 kp6Var92 = kp6.j0;
                        String strB3 = j69.b(string, kp6Var92, 38.0f, 0.0f, 300.0f, dp5Var);
                        arrayList52.add(new aq6(strB3, 129.5764f, 105.68f, kp6Var92, 38.0f, iC3, 0.0f, 448));
                        float fA22 = (1016.0f - (dp5Var.a(strB3, kp6Var92, 38.0f, 0.0f) + 129.5764f)) - 40.0f;
                        String upperCase72 = (upperCase + " · " + str3).toUpperCase(Locale.ROOT);
                        upperCase72.getClass();
                        kp6Var = kp6.k0;
                        arrayList52.add(new aq6(j69.b(upperCase72, kp6Var, 24.0f, 0.14f, fA22, dp5Var), 1016.0f, 100.64f, kp6Var, 24.0f, iC3, 0.14f, 256));
                        arrayList52.add(new yp6(800.0f, 400.0f, 280.0f, o97Var2.b(1)));
                        arrayList52.add(new yp6(800.0f, 400.0f, 156.0f, -1));
                        kp6 kp6Var102 = kp6.l0;
                        if (str4 != null) {
                        }
                        kp6 kp6Var112 = kp6Var2;
                        i69 i69VarD5 = j69.d(j69Var22, str4 != null ? upperCase : str4, kp6Var112, 104.0f, 54.0f, 420.0f, 3, dp5Var);
                        kp6 kp6Var122 = kp6Var112;
                        float f92 = i69VarD5.a;
                        f2 = 0.74f;
                        it3 = i69VarD5.b.iterator();
                        float f102 = (f92 * 0.74f) + 250.0f;
                        while (it3.hasNext()) {
                        }
                        kp6 kp6Var142 = kp6Var122;
                        j69 j69Var32 = j69.a;
                        String str82 = (String) fe7Var22.c;
                        kp6 kp6Var152 = kp6.i0;
                        kp6 kp6Var162 = kp6Var152;
                        arrayList52.add(new aq6(j69.b(str82, kp6Var152, 28.0f, 0.0f, 420.0f, dp5Var), 64.0f, (f102 - (f92 * 0.94f)) + 56.0f, kp6Var152, 28.0f, iC3, 0.0f, 448));
                        fC = j69.c(str72, kp6Var142, 280.0f, 100.0f, 540.0f, dp5Var);
                        while (true) {
                            if (fC <= 100.0f) {
                            }
                            fC -= 4.0f;
                            f2 = f3;
                        }
                        j69 j69Var42 = j69.a;
                        float f112 = fC;
                        String strB22 = j69.b(str72, kp6Var142, f112, 0.0f, x32.g(fC), dp5Var);
                        arrayList52.add(new aq6(strB22, 64.0f, 736.0f, kp6Var142, f112, iC3, 0.0f, 448));
                        fA = dp5Var.a(strB22, kp6Var142, f112, 0.0f) + 64.0f + 24.0f;
                        if (dp5Var.a(str2, kp6Var, 34.0f, 0.1f) + fA > 1016.0f) {
                        }
                        int iB22 = o97Var2.b(2);
                        int iB32 = o97Var2.b(1);
                        if (str == null) {
                        }
                        ArrayList arrayList62 = arrayList2;
                        fe7 fe7Var32 = fe7Var;
                        int iK03 = mj7.K0(0.45f, -15856112, -1);
                        int iK022 = mj7.K0(0.1f, -1, -15856112);
                        int iA2 = o97Var2.a(-1, 0);
                        arrayList62.add(new xp6(0.0f, 1100.0f, 1080.0f, 1920.0f, -1));
                        dp5 dp5Var62 = dp5Var2;
                        kp6 kp6Var182 = kp6Var3;
                        arrayList62.add(new aq6(j69.b((String) fe7Var32.j, kp6Var3, 24.0f, 0.14f, 952.0f, dp5Var2), 64.0f, 1156.0f, kp6Var182, 24.0f, -15856112, 0.14f, 384));
                        g76Var = (g76) i81.L0(arrayList42);
                        kp6 kp6Var192 = kp6.h0;
                        if (g76Var == null) {
                        }
                        int i102 = i3;
                        while (r6.hasNext()) {
                        }
                        int i152 = i4;
                        if (!arrayList.isEmpty()) {
                        }
                        w97 w97Var22 = w97.a;
                        Bitmap[] bitmapArr3 = (Bitmap[]) obj2;
                        float f292 = 1080.0f;
                        float f302 = 1920.0f;
                        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(k75.m0(1080.0f * f8), k75.m0(1920.0f * f8), Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap2.getClass();
                        Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                        canvas2.scale(f8, f8);
                        Paint paint2 = new Paint(7);
                        size = arrayList62.size();
                        i6 = 0;
                        while (i6 < size) {
                        }
                        return bitmapCreateBitmap2;
                    case 2:
                        i = R.string.recap6_name_OWL;
                        String string722 = context.getString(i);
                        string722.getClass();
                        String str622 = String.format(Locale.ROOT, "%02d / %02d", Arrays.copyOf(new Object[]{Integer.valueOf(c87Var.ordinal() + 1), Integer.valueOf(c87.r0.a())}, 2));
                        String string822 = context.getString(list.size() < 5 ? R.string.you_story_top5_songs : R.string.you_top_songs);
                        string822.getClass();
                        String upperCase522 = string822.toUpperCase(locale);
                        upperCase522.getClass();
                        List listM132 = i81.m1(list, 5);
                        ArrayList arrayList422 = new ArrayList(j81.r0(listM132, 10));
                        it = listM132.iterator();
                        while (it.hasNext()) {
                        }
                        String string922 = context.getString(R.string.you_top_artists);
                        string922.getClass();
                        String upperCase622 = string922.toUpperCase(locale);
                        upperCase622.getClass();
                        List listM1222 = i81.m1(j67Var.b, 5);
                        arrayList = new ArrayList(j81.r0(listM1222, 10));
                        it2 = listM1222.iterator();
                        while (it2.hasNext()) {
                        }
                        str = strW;
                        fe7 fe7Var222 = new fe7(string, upperCase, str3, str4, strA, z, str5, upperCase2, strQ0, upperCase3, str, string5, upperCase4, c87Var, string722, str622, upperCase522, arrayList422, upperCase622, arrayList);
                        str2 = (String) fe7Var222.b;
                        String str722 = (String) fe7Var222.a;
                        o97 o97Var22 = ta7Var.e;
                        dp5Var = (dp5) z44Var.h0;
                        ArrayList arrayList522 = new ArrayList(120);
                        int iB42 = o97Var22.b(0);
                        int iC32 = o97.c(iB42);
                        arrayList522.add(new xp6(0.0f, 0.0f, 1080.0f, 780.0f, iB42));
                        arrayList522.add(new bq6(88.7882f, 92.0f, 46.0f, iC32));
                        j69 j69Var222 = j69.a;
                        kp6 kp6Var922 = kp6.j0;
                        String strB32 = j69.b(string, kp6Var922, 38.0f, 0.0f, 300.0f, dp5Var);
                        arrayList522.add(new aq6(strB32, 129.5764f, 105.68f, kp6Var922, 38.0f, iC32, 0.0f, 448));
                        float fA222 = (1016.0f - (dp5Var.a(strB32, kp6Var922, 38.0f, 0.0f) + 129.5764f)) - 40.0f;
                        String upperCase722 = (upperCase + " · " + str3).toUpperCase(Locale.ROOT);
                        upperCase722.getClass();
                        kp6Var = kp6.k0;
                        arrayList522.add(new aq6(j69.b(upperCase722, kp6Var, 24.0f, 0.14f, fA222, dp5Var), 1016.0f, 100.64f, kp6Var, 24.0f, iC32, 0.14f, 256));
                        arrayList522.add(new yp6(800.0f, 400.0f, 280.0f, o97Var22.b(1)));
                        arrayList522.add(new yp6(800.0f, 400.0f, 156.0f, -1));
                        kp6 kp6Var1022 = kp6.l0;
                        if (str4 != null) {
                        }
                        kp6 kp6Var1122 = kp6Var2;
                        i69 i69VarD52 = j69.d(j69Var222, str4 != null ? upperCase : str4, kp6Var1122, 104.0f, 54.0f, 420.0f, 3, dp5Var);
                        kp6 kp6Var1222 = kp6Var1122;
                        float f922 = i69VarD52.a;
                        f2 = 0.74f;
                        it3 = i69VarD52.b.iterator();
                        float f1022 = (f922 * 0.74f) + 250.0f;
                        while (it3.hasNext()) {
                        }
                        kp6 kp6Var1422 = kp6Var1222;
                        j69 j69Var322 = j69.a;
                        String str822 = (String) fe7Var222.c;
                        kp6 kp6Var1522 = kp6.i0;
                        kp6 kp6Var1622 = kp6Var1522;
                        arrayList522.add(new aq6(j69.b(str822, kp6Var1522, 28.0f, 0.0f, 420.0f, dp5Var), 64.0f, (f1022 - (f922 * 0.94f)) + 56.0f, kp6Var1522, 28.0f, iC32, 0.0f, 448));
                        fC = j69.c(str722, kp6Var1422, 280.0f, 100.0f, 540.0f, dp5Var);
                        while (true) {
                            if (fC <= 100.0f) {
                            }
                            fC -= 4.0f;
                            f2 = f3;
                        }
                        j69 j69Var422 = j69.a;
                        float f1122 = fC;
                        String strB222 = j69.b(str722, kp6Var1422, f1122, 0.0f, x32.g(fC), dp5Var);
                        arrayList522.add(new aq6(strB222, 64.0f, 736.0f, kp6Var1422, f1122, iC32, 0.0f, 448));
                        fA = dp5Var.a(strB222, kp6Var1422, f1122, 0.0f) + 64.0f + 24.0f;
                        if (dp5Var.a(str2, kp6Var, 34.0f, 0.1f) + fA > 1016.0f) {
                        }
                        int iB222 = o97Var22.b(2);
                        int iB322 = o97Var22.b(1);
                        if (str == null) {
                        }
                        ArrayList arrayList622 = arrayList2;
                        fe7 fe7Var322 = fe7Var;
                        int iK032 = mj7.K0(0.45f, -15856112, -1);
                        int iK0222 = mj7.K0(0.1f, -1, -15856112);
                        int iA22 = o97Var22.a(-1, 0);
                        arrayList622.add(new xp6(0.0f, 1100.0f, 1080.0f, 1920.0f, -1));
                        dp5 dp5Var622 = dp5Var2;
                        kp6 kp6Var1822 = kp6Var3;
                        arrayList622.add(new aq6(j69.b((String) fe7Var322.j, kp6Var3, 24.0f, 0.14f, 952.0f, dp5Var2), 64.0f, 1156.0f, kp6Var1822, 24.0f, -15856112, 0.14f, 384));
                        g76Var = (g76) i81.L0(arrayList422);
                        kp6 kp6Var1922 = kp6.h0;
                        if (g76Var == null) {
                        }
                        int i1022 = i3;
                        while (r6.hasNext()) {
                        }
                        int i1522 = i4;
                        if (!arrayList.isEmpty()) {
                        }
                        w97 w97Var222 = w97.a;
                        Bitmap[] bitmapArr32 = (Bitmap[]) obj2;
                        float f2922 = 1080.0f;
                        float f3022 = 1920.0f;
                        Bitmap bitmapCreateBitmap22 = Bitmap.createBitmap(k75.m0(1080.0f * f8), k75.m0(1920.0f * f8), Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap22.getClass();
                        Canvas canvas22 = new Canvas(bitmapCreateBitmap22);
                        canvas22.scale(f8, f8);
                        Paint paint22 = new Paint(7);
                        size = arrayList622.size();
                        i6 = 0;
                        while (i6 < size) {
                        }
                        return bitmapCreateBitmap22;
                    case 3:
                        i = R.string.recap6_name_ROOSTER;
                        String string7222 = context.getString(i);
                        string7222.getClass();
                        String str6222 = String.format(Locale.ROOT, "%02d / %02d", Arrays.copyOf(new Object[]{Integer.valueOf(c87Var.ordinal() + 1), Integer.valueOf(c87.r0.a())}, 2));
                        String string8222 = context.getString(list.size() < 5 ? R.string.you_story_top5_songs : R.string.you_top_songs);
                        string8222.getClass();
                        String upperCase5222 = string8222.toUpperCase(locale);
                        upperCase5222.getClass();
                        List listM1322 = i81.m1(list, 5);
                        ArrayList arrayList4222 = new ArrayList(j81.r0(listM1322, 10));
                        it = listM1322.iterator();
                        while (it.hasNext()) {
                        }
                        String string9222 = context.getString(R.string.you_top_artists);
                        string9222.getClass();
                        String upperCase6222 = string9222.toUpperCase(locale);
                        upperCase6222.getClass();
                        List listM12222 = i81.m1(j67Var.b, 5);
                        arrayList = new ArrayList(j81.r0(listM12222, 10));
                        it2 = listM12222.iterator();
                        while (it2.hasNext()) {
                        }
                        str = strW;
                        fe7 fe7Var2222 = new fe7(string, upperCase, str3, str4, strA, z, str5, upperCase2, strQ0, upperCase3, str, string5, upperCase4, c87Var, string7222, str6222, upperCase5222, arrayList4222, upperCase6222, arrayList);
                        str2 = (String) fe7Var2222.b;
                        String str7222 = (String) fe7Var2222.a;
                        o97 o97Var222 = ta7Var.e;
                        dp5Var = (dp5) z44Var.h0;
                        ArrayList arrayList5222 = new ArrayList(120);
                        int iB422 = o97Var222.b(0);
                        int iC322 = o97.c(iB422);
                        arrayList5222.add(new xp6(0.0f, 0.0f, 1080.0f, 780.0f, iB422));
                        arrayList5222.add(new bq6(88.7882f, 92.0f, 46.0f, iC322));
                        j69 j69Var2222 = j69.a;
                        kp6 kp6Var9222 = kp6.j0;
                        String strB322 = j69.b(string, kp6Var9222, 38.0f, 0.0f, 300.0f, dp5Var);
                        arrayList5222.add(new aq6(strB322, 129.5764f, 105.68f, kp6Var9222, 38.0f, iC322, 0.0f, 448));
                        float fA2222 = (1016.0f - (dp5Var.a(strB322, kp6Var9222, 38.0f, 0.0f) + 129.5764f)) - 40.0f;
                        String upperCase7222 = (upperCase + " · " + str3).toUpperCase(Locale.ROOT);
                        upperCase7222.getClass();
                        kp6Var = kp6.k0;
                        arrayList5222.add(new aq6(j69.b(upperCase7222, kp6Var, 24.0f, 0.14f, fA2222, dp5Var), 1016.0f, 100.64f, kp6Var, 24.0f, iC322, 0.14f, 256));
                        arrayList5222.add(new yp6(800.0f, 400.0f, 280.0f, o97Var222.b(1)));
                        arrayList5222.add(new yp6(800.0f, 400.0f, 156.0f, -1));
                        kp6 kp6Var10222 = kp6.l0;
                        if (str4 != null) {
                        }
                        kp6 kp6Var11222 = kp6Var2;
                        i69 i69VarD522 = j69.d(j69Var2222, str4 != null ? upperCase : str4, kp6Var11222, 104.0f, 54.0f, 420.0f, 3, dp5Var);
                        kp6 kp6Var12222 = kp6Var11222;
                        float f9222 = i69VarD522.a;
                        f2 = 0.74f;
                        it3 = i69VarD522.b.iterator();
                        float f10222 = (f9222 * 0.74f) + 250.0f;
                        while (it3.hasNext()) {
                        }
                        kp6 kp6Var14222 = kp6Var12222;
                        j69 j69Var3222 = j69.a;
                        String str8222 = (String) fe7Var2222.c;
                        kp6 kp6Var15222 = kp6.i0;
                        kp6 kp6Var16222 = kp6Var15222;
                        arrayList5222.add(new aq6(j69.b(str8222, kp6Var15222, 28.0f, 0.0f, 420.0f, dp5Var), 64.0f, (f10222 - (f9222 * 0.94f)) + 56.0f, kp6Var15222, 28.0f, iC322, 0.0f, 448));
                        fC = j69.c(str7222, kp6Var14222, 280.0f, 100.0f, 540.0f, dp5Var);
                        while (true) {
                            if (fC <= 100.0f) {
                            }
                            fC -= 4.0f;
                            f2 = f3;
                        }
                        j69 j69Var4222 = j69.a;
                        float f11222 = fC;
                        String strB2222 = j69.b(str7222, kp6Var14222, f11222, 0.0f, x32.g(fC), dp5Var);
                        arrayList5222.add(new aq6(strB2222, 64.0f, 736.0f, kp6Var14222, f11222, iC322, 0.0f, 448));
                        fA = dp5Var.a(strB2222, kp6Var14222, f11222, 0.0f) + 64.0f + 24.0f;
                        if (dp5Var.a(str2, kp6Var, 34.0f, 0.1f) + fA > 1016.0f) {
                        }
                        int iB2222 = o97Var222.b(2);
                        int iB3222 = o97Var222.b(1);
                        if (str == null) {
                        }
                        ArrayList arrayList6222 = arrayList2;
                        fe7 fe7Var3222 = fe7Var;
                        int iK0322 = mj7.K0(0.45f, -15856112, -1);
                        int iK02222 = mj7.K0(0.1f, -1, -15856112);
                        int iA222 = o97Var222.a(-1, 0);
                        arrayList6222.add(new xp6(0.0f, 1100.0f, 1080.0f, 1920.0f, -1));
                        dp5 dp5Var6222 = dp5Var2;
                        kp6 kp6Var18222 = kp6Var3;
                        arrayList6222.add(new aq6(j69.b((String) fe7Var3222.j, kp6Var3, 24.0f, 0.14f, 952.0f, dp5Var2), 64.0f, 1156.0f, kp6Var18222, 24.0f, -15856112, 0.14f, 384));
                        g76Var = (g76) i81.L0(arrayList4222);
                        kp6 kp6Var19222 = kp6.h0;
                        if (g76Var == null) {
                        }
                        int i10222 = i3;
                        while (r6.hasNext()) {
                        }
                        int i15222 = i4;
                        if (!arrayList.isEmpty()) {
                        }
                        w97 w97Var2222 = w97.a;
                        Bitmap[] bitmapArr322 = (Bitmap[]) obj2;
                        float f29222 = 1080.0f;
                        float f30222 = 1920.0f;
                        Bitmap bitmapCreateBitmap222 = Bitmap.createBitmap(k75.m0(1080.0f * f8), k75.m0(1920.0f * f8), Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap222.getClass();
                        Canvas canvas222 = new Canvas(bitmapCreateBitmap222);
                        canvas222.scale(f8, f8);
                        Paint paint222 = new Paint(7);
                        size = arrayList6222.size();
                        i6 = 0;
                        while (i6 < size) {
                        }
                        return bitmapCreateBitmap222;
                    case 4:
                        i = R.string.recap6_name_BEE;
                        String string72222 = context.getString(i);
                        string72222.getClass();
                        String str62222 = String.format(Locale.ROOT, "%02d / %02d", Arrays.copyOf(new Object[]{Integer.valueOf(c87Var.ordinal() + 1), Integer.valueOf(c87.r0.a())}, 2));
                        String string82222 = context.getString(list.size() < 5 ? R.string.you_story_top5_songs : R.string.you_top_songs);
                        string82222.getClass();
                        String upperCase52222 = string82222.toUpperCase(locale);
                        upperCase52222.getClass();
                        List listM13222 = i81.m1(list, 5);
                        ArrayList arrayList42222 = new ArrayList(j81.r0(listM13222, 10));
                        it = listM13222.iterator();
                        while (it.hasNext()) {
                        }
                        String string92222 = context.getString(R.string.you_top_artists);
                        string92222.getClass();
                        String upperCase62222 = string92222.toUpperCase(locale);
                        upperCase62222.getClass();
                        List listM122222 = i81.m1(j67Var.b, 5);
                        arrayList = new ArrayList(j81.r0(listM122222, 10));
                        it2 = listM122222.iterator();
                        while (it2.hasNext()) {
                        }
                        str = strW;
                        fe7 fe7Var22222 = new fe7(string, upperCase, str3, str4, strA, z, str5, upperCase2, strQ0, upperCase3, str, string5, upperCase4, c87Var, string72222, str62222, upperCase52222, arrayList42222, upperCase62222, arrayList);
                        str2 = (String) fe7Var22222.b;
                        String str72222 = (String) fe7Var22222.a;
                        o97 o97Var2222 = ta7Var.e;
                        dp5Var = (dp5) z44Var.h0;
                        ArrayList arrayList52222 = new ArrayList(120);
                        int iB4222 = o97Var2222.b(0);
                        int iC3222 = o97.c(iB4222);
                        arrayList52222.add(new xp6(0.0f, 0.0f, 1080.0f, 780.0f, iB4222));
                        arrayList52222.add(new bq6(88.7882f, 92.0f, 46.0f, iC3222));
                        j69 j69Var22222 = j69.a;
                        kp6 kp6Var92222 = kp6.j0;
                        String strB3222 = j69.b(string, kp6Var92222, 38.0f, 0.0f, 300.0f, dp5Var);
                        arrayList52222.add(new aq6(strB3222, 129.5764f, 105.68f, kp6Var92222, 38.0f, iC3222, 0.0f, 448));
                        float fA22222 = (1016.0f - (dp5Var.a(strB3222, kp6Var92222, 38.0f, 0.0f) + 129.5764f)) - 40.0f;
                        String upperCase72222 = (upperCase + " · " + str3).toUpperCase(Locale.ROOT);
                        upperCase72222.getClass();
                        kp6Var = kp6.k0;
                        arrayList52222.add(new aq6(j69.b(upperCase72222, kp6Var, 24.0f, 0.14f, fA22222, dp5Var), 1016.0f, 100.64f, kp6Var, 24.0f, iC3222, 0.14f, 256));
                        arrayList52222.add(new yp6(800.0f, 400.0f, 280.0f, o97Var2222.b(1)));
                        arrayList52222.add(new yp6(800.0f, 400.0f, 156.0f, -1));
                        kp6 kp6Var102222 = kp6.l0;
                        if (str4 != null) {
                        }
                        kp6 kp6Var112222 = kp6Var2;
                        i69 i69VarD5222 = j69.d(j69Var22222, str4 != null ? upperCase : str4, kp6Var112222, 104.0f, 54.0f, 420.0f, 3, dp5Var);
                        kp6 kp6Var122222 = kp6Var112222;
                        float f92222 = i69VarD5222.a;
                        f2 = 0.74f;
                        it3 = i69VarD5222.b.iterator();
                        float f102222 = (f92222 * 0.74f) + 250.0f;
                        while (it3.hasNext()) {
                        }
                        kp6 kp6Var142222 = kp6Var122222;
                        j69 j69Var32222 = j69.a;
                        String str82222 = (String) fe7Var22222.c;
                        kp6 kp6Var152222 = kp6.i0;
                        kp6 kp6Var162222 = kp6Var152222;
                        arrayList52222.add(new aq6(j69.b(str82222, kp6Var152222, 28.0f, 0.0f, 420.0f, dp5Var), 64.0f, (f102222 - (f92222 * 0.94f)) + 56.0f, kp6Var152222, 28.0f, iC3222, 0.0f, 448));
                        fC = j69.c(str72222, kp6Var142222, 280.0f, 100.0f, 540.0f, dp5Var);
                        while (true) {
                            if (fC <= 100.0f) {
                            }
                            fC -= 4.0f;
                            f2 = f3;
                        }
                        j69 j69Var42222 = j69.a;
                        float f112222 = fC;
                        String strB22222 = j69.b(str72222, kp6Var142222, f112222, 0.0f, x32.g(fC), dp5Var);
                        arrayList52222.add(new aq6(strB22222, 64.0f, 736.0f, kp6Var142222, f112222, iC3222, 0.0f, 448));
                        fA = dp5Var.a(strB22222, kp6Var142222, f112222, 0.0f) + 64.0f + 24.0f;
                        if (dp5Var.a(str2, kp6Var, 34.0f, 0.1f) + fA > 1016.0f) {
                        }
                        int iB22222 = o97Var2222.b(2);
                        int iB32222 = o97Var2222.b(1);
                        if (str == null) {
                        }
                        ArrayList arrayList62222 = arrayList2;
                        fe7 fe7Var32222 = fe7Var;
                        int iK03222 = mj7.K0(0.45f, -15856112, -1);
                        int iK022222 = mj7.K0(0.1f, -1, -15856112);
                        int iA2222 = o97Var2222.a(-1, 0);
                        arrayList62222.add(new xp6(0.0f, 1100.0f, 1080.0f, 1920.0f, -1));
                        dp5 dp5Var62222 = dp5Var2;
                        kp6 kp6Var182222 = kp6Var3;
                        arrayList62222.add(new aq6(j69.b((String) fe7Var32222.j, kp6Var3, 24.0f, 0.14f, 952.0f, dp5Var2), 64.0f, 1156.0f, kp6Var182222, 24.0f, -15856112, 0.14f, 384));
                        g76Var = (g76) i81.L0(arrayList42222);
                        kp6 kp6Var192222 = kp6.h0;
                        if (g76Var == null) {
                        }
                        int i102222 = i3;
                        while (r6.hasNext()) {
                        }
                        int i152222 = i4;
                        if (!arrayList.isEmpty()) {
                        }
                        w97 w97Var22222 = w97.a;
                        Bitmap[] bitmapArr3222 = (Bitmap[]) obj2;
                        float f292222 = 1080.0f;
                        float f302222 = 1920.0f;
                        Bitmap bitmapCreateBitmap2222 = Bitmap.createBitmap(k75.m0(1080.0f * f8), k75.m0(1920.0f * f8), Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap2222.getClass();
                        Canvas canvas2222 = new Canvas(bitmapCreateBitmap2222);
                        canvas2222.scale(f8, f8);
                        Paint paint2222 = new Paint(7);
                        size = arrayList62222.size();
                        i6 = 0;
                        while (i6 < size) {
                        }
                        return bitmapCreateBitmap2222;
                    case 5:
                        i = R.string.recap6_name_ELEPHANT;
                        String string722222 = context.getString(i);
                        string722222.getClass();
                        String str622222 = String.format(Locale.ROOT, "%02d / %02d", Arrays.copyOf(new Object[]{Integer.valueOf(c87Var.ordinal() + 1), Integer.valueOf(c87.r0.a())}, 2));
                        String string822222 = context.getString(list.size() < 5 ? R.string.you_story_top5_songs : R.string.you_top_songs);
                        string822222.getClass();
                        String upperCase522222 = string822222.toUpperCase(locale);
                        upperCase522222.getClass();
                        List listM132222 = i81.m1(list, 5);
                        ArrayList arrayList422222 = new ArrayList(j81.r0(listM132222, 10));
                        it = listM132222.iterator();
                        while (it.hasNext()) {
                        }
                        String string922222 = context.getString(R.string.you_top_artists);
                        string922222.getClass();
                        String upperCase622222 = string922222.toUpperCase(locale);
                        upperCase622222.getClass();
                        List listM1222222 = i81.m1(j67Var.b, 5);
                        arrayList = new ArrayList(j81.r0(listM1222222, 10));
                        it2 = listM1222222.iterator();
                        while (it2.hasNext()) {
                        }
                        str = strW;
                        fe7 fe7Var222222 = new fe7(string, upperCase, str3, str4, strA, z, str5, upperCase2, strQ0, upperCase3, str, string5, upperCase4, c87Var, string722222, str622222, upperCase522222, arrayList422222, upperCase622222, arrayList);
                        str2 = (String) fe7Var222222.b;
                        String str722222 = (String) fe7Var222222.a;
                        o97 o97Var22222 = ta7Var.e;
                        dp5Var = (dp5) z44Var.h0;
                        ArrayList arrayList522222 = new ArrayList(120);
                        int iB42222 = o97Var22222.b(0);
                        int iC32222 = o97.c(iB42222);
                        arrayList522222.add(new xp6(0.0f, 0.0f, 1080.0f, 780.0f, iB42222));
                        arrayList522222.add(new bq6(88.7882f, 92.0f, 46.0f, iC32222));
                        j69 j69Var222222 = j69.a;
                        kp6 kp6Var922222 = kp6.j0;
                        String strB32222 = j69.b(string, kp6Var922222, 38.0f, 0.0f, 300.0f, dp5Var);
                        arrayList522222.add(new aq6(strB32222, 129.5764f, 105.68f, kp6Var922222, 38.0f, iC32222, 0.0f, 448));
                        float fA222222 = (1016.0f - (dp5Var.a(strB32222, kp6Var922222, 38.0f, 0.0f) + 129.5764f)) - 40.0f;
                        String upperCase722222 = (upperCase + " · " + str3).toUpperCase(Locale.ROOT);
                        upperCase722222.getClass();
                        kp6Var = kp6.k0;
                        arrayList522222.add(new aq6(j69.b(upperCase722222, kp6Var, 24.0f, 0.14f, fA222222, dp5Var), 1016.0f, 100.64f, kp6Var, 24.0f, iC32222, 0.14f, 256));
                        arrayList522222.add(new yp6(800.0f, 400.0f, 280.0f, o97Var22222.b(1)));
                        arrayList522222.add(new yp6(800.0f, 400.0f, 156.0f, -1));
                        kp6 kp6Var1022222 = kp6.l0;
                        if (str4 != null) {
                        }
                        kp6 kp6Var1122222 = kp6Var2;
                        i69 i69VarD52222 = j69.d(j69Var222222, str4 != null ? upperCase : str4, kp6Var1122222, 104.0f, 54.0f, 420.0f, 3, dp5Var);
                        kp6 kp6Var1222222 = kp6Var1122222;
                        float f922222 = i69VarD52222.a;
                        f2 = 0.74f;
                        it3 = i69VarD52222.b.iterator();
                        float f1022222 = (f922222 * 0.74f) + 250.0f;
                        while (it3.hasNext()) {
                        }
                        kp6 kp6Var1422222 = kp6Var1222222;
                        j69 j69Var322222 = j69.a;
                        String str822222 = (String) fe7Var222222.c;
                        kp6 kp6Var1522222 = kp6.i0;
                        kp6 kp6Var1622222 = kp6Var1522222;
                        arrayList522222.add(new aq6(j69.b(str822222, kp6Var1522222, 28.0f, 0.0f, 420.0f, dp5Var), 64.0f, (f1022222 - (f922222 * 0.94f)) + 56.0f, kp6Var1522222, 28.0f, iC32222, 0.0f, 448));
                        fC = j69.c(str722222, kp6Var1422222, 280.0f, 100.0f, 540.0f, dp5Var);
                        while (true) {
                            if (fC <= 100.0f) {
                            }
                            fC -= 4.0f;
                            f2 = f3;
                        }
                        j69 j69Var422222 = j69.a;
                        float f1122222 = fC;
                        String strB222222 = j69.b(str722222, kp6Var1422222, f1122222, 0.0f, x32.g(fC), dp5Var);
                        arrayList522222.add(new aq6(strB222222, 64.0f, 736.0f, kp6Var1422222, f1122222, iC32222, 0.0f, 448));
                        fA = dp5Var.a(strB222222, kp6Var1422222, f1122222, 0.0f) + 64.0f + 24.0f;
                        if (dp5Var.a(str2, kp6Var, 34.0f, 0.1f) + fA > 1016.0f) {
                        }
                        int iB222222 = o97Var22222.b(2);
                        int iB322222 = o97Var22222.b(1);
                        if (str == null) {
                        }
                        ArrayList arrayList622222 = arrayList2;
                        fe7 fe7Var322222 = fe7Var;
                        int iK032222 = mj7.K0(0.45f, -15856112, -1);
                        int iK0222222 = mj7.K0(0.1f, -1, -15856112);
                        int iA22222 = o97Var22222.a(-1, 0);
                        arrayList622222.add(new xp6(0.0f, 1100.0f, 1080.0f, 1920.0f, -1));
                        dp5 dp5Var622222 = dp5Var2;
                        kp6 kp6Var1822222 = kp6Var3;
                        arrayList622222.add(new aq6(j69.b((String) fe7Var322222.j, kp6Var3, 24.0f, 0.14f, 952.0f, dp5Var2), 64.0f, 1156.0f, kp6Var1822222, 24.0f, -15856112, 0.14f, 384));
                        g76Var = (g76) i81.L0(arrayList422222);
                        kp6 kp6Var1922222 = kp6.h0;
                        if (g76Var == null) {
                        }
                        int i1022222 = i3;
                        while (r6.hasNext()) {
                        }
                        int i1522222 = i4;
                        if (!arrayList.isEmpty()) {
                        }
                        w97 w97Var222222 = w97.a;
                        Bitmap[] bitmapArr32222 = (Bitmap[]) obj2;
                        float f2922222 = 1080.0f;
                        float f3022222 = 1920.0f;
                        Bitmap bitmapCreateBitmap22222 = Bitmap.createBitmap(k75.m0(1080.0f * f8), k75.m0(1920.0f * f8), Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap22222.getClass();
                        Canvas canvas22222 = new Canvas(bitmapCreateBitmap22222);
                        canvas22222.scale(f8, f8);
                        Paint paint22222 = new Paint(7);
                        size = arrayList622222.size();
                        i6 = 0;
                        while (i6 < size) {
                        }
                        return bitmapCreateBitmap22222;
                    case 6:
                        i = R.string.recap6_name_LION;
                        String string7222222 = context.getString(i);
                        string7222222.getClass();
                        String str6222222 = String.format(Locale.ROOT, "%02d / %02d", Arrays.copyOf(new Object[]{Integer.valueOf(c87Var.ordinal() + 1), Integer.valueOf(c87.r0.a())}, 2));
                        String string8222222 = context.getString(list.size() < 5 ? R.string.you_story_top5_songs : R.string.you_top_songs);
                        string8222222.getClass();
                        String upperCase5222222 = string8222222.toUpperCase(locale);
                        upperCase5222222.getClass();
                        List listM1322222 = i81.m1(list, 5);
                        ArrayList arrayList4222222 = new ArrayList(j81.r0(listM1322222, 10));
                        it = listM1322222.iterator();
                        while (it.hasNext()) {
                        }
                        String string9222222 = context.getString(R.string.you_top_artists);
                        string9222222.getClass();
                        String upperCase6222222 = string9222222.toUpperCase(locale);
                        upperCase6222222.getClass();
                        List listM12222222 = i81.m1(j67Var.b, 5);
                        arrayList = new ArrayList(j81.r0(listM12222222, 10));
                        it2 = listM12222222.iterator();
                        while (it2.hasNext()) {
                        }
                        str = strW;
                        fe7 fe7Var2222222 = new fe7(string, upperCase, str3, str4, strA, z, str5, upperCase2, strQ0, upperCase3, str, string5, upperCase4, c87Var, string7222222, str6222222, upperCase5222222, arrayList4222222, upperCase6222222, arrayList);
                        str2 = (String) fe7Var2222222.b;
                        String str7222222 = (String) fe7Var2222222.a;
                        o97 o97Var222222 = ta7Var.e;
                        dp5Var = (dp5) z44Var.h0;
                        ArrayList arrayList5222222 = new ArrayList(120);
                        int iB422222 = o97Var222222.b(0);
                        int iC322222 = o97.c(iB422222);
                        arrayList5222222.add(new xp6(0.0f, 0.0f, 1080.0f, 780.0f, iB422222));
                        arrayList5222222.add(new bq6(88.7882f, 92.0f, 46.0f, iC322222));
                        j69 j69Var2222222 = j69.a;
                        kp6 kp6Var9222222 = kp6.j0;
                        String strB322222 = j69.b(string, kp6Var9222222, 38.0f, 0.0f, 300.0f, dp5Var);
                        arrayList5222222.add(new aq6(strB322222, 129.5764f, 105.68f, kp6Var9222222, 38.0f, iC322222, 0.0f, 448));
                        float fA2222222 = (1016.0f - (dp5Var.a(strB322222, kp6Var9222222, 38.0f, 0.0f) + 129.5764f)) - 40.0f;
                        String upperCase7222222 = (upperCase + " · " + str3).toUpperCase(Locale.ROOT);
                        upperCase7222222.getClass();
                        kp6Var = kp6.k0;
                        arrayList5222222.add(new aq6(j69.b(upperCase7222222, kp6Var, 24.0f, 0.14f, fA2222222, dp5Var), 1016.0f, 100.64f, kp6Var, 24.0f, iC322222, 0.14f, 256));
                        arrayList5222222.add(new yp6(800.0f, 400.0f, 280.0f, o97Var222222.b(1)));
                        arrayList5222222.add(new yp6(800.0f, 400.0f, 156.0f, -1));
                        kp6 kp6Var10222222 = kp6.l0;
                        if (str4 != null) {
                        }
                        kp6 kp6Var11222222 = kp6Var2;
                        i69 i69VarD522222 = j69.d(j69Var2222222, str4 != null ? upperCase : str4, kp6Var11222222, 104.0f, 54.0f, 420.0f, 3, dp5Var);
                        kp6 kp6Var12222222 = kp6Var11222222;
                        float f9222222 = i69VarD522222.a;
                        f2 = 0.74f;
                        it3 = i69VarD522222.b.iterator();
                        float f10222222 = (f9222222 * 0.74f) + 250.0f;
                        while (it3.hasNext()) {
                        }
                        kp6 kp6Var14222222 = kp6Var12222222;
                        j69 j69Var3222222 = j69.a;
                        String str8222222 = (String) fe7Var2222222.c;
                        kp6 kp6Var15222222 = kp6.i0;
                        kp6 kp6Var16222222 = kp6Var15222222;
                        arrayList5222222.add(new aq6(j69.b(str8222222, kp6Var15222222, 28.0f, 0.0f, 420.0f, dp5Var), 64.0f, (f10222222 - (f9222222 * 0.94f)) + 56.0f, kp6Var15222222, 28.0f, iC322222, 0.0f, 448));
                        fC = j69.c(str7222222, kp6Var14222222, 280.0f, 100.0f, 540.0f, dp5Var);
                        while (true) {
                            if (fC <= 100.0f) {
                            }
                            fC -= 4.0f;
                            f2 = f3;
                        }
                        j69 j69Var4222222 = j69.a;
                        float f11222222 = fC;
                        String strB2222222 = j69.b(str7222222, kp6Var14222222, f11222222, 0.0f, x32.g(fC), dp5Var);
                        arrayList5222222.add(new aq6(strB2222222, 64.0f, 736.0f, kp6Var14222222, f11222222, iC322222, 0.0f, 448));
                        fA = dp5Var.a(strB2222222, kp6Var14222222, f11222222, 0.0f) + 64.0f + 24.0f;
                        if (dp5Var.a(str2, kp6Var, 34.0f, 0.1f) + fA > 1016.0f) {
                        }
                        int iB2222222 = o97Var222222.b(2);
                        int iB3222222 = o97Var222222.b(1);
                        if (str == null) {
                        }
                        ArrayList arrayList6222222 = arrayList2;
                        fe7 fe7Var3222222 = fe7Var;
                        int iK0322222 = mj7.K0(0.45f, -15856112, -1);
                        int iK02222222 = mj7.K0(0.1f, -1, -15856112);
                        int iA222222 = o97Var222222.a(-1, 0);
                        arrayList6222222.add(new xp6(0.0f, 1100.0f, 1080.0f, 1920.0f, -1));
                        dp5 dp5Var6222222 = dp5Var2;
                        kp6 kp6Var18222222 = kp6Var3;
                        arrayList6222222.add(new aq6(j69.b((String) fe7Var3222222.j, kp6Var3, 24.0f, 0.14f, 952.0f, dp5Var2), 64.0f, 1156.0f, kp6Var18222222, 24.0f, -15856112, 0.14f, 384));
                        g76Var = (g76) i81.L0(arrayList4222222);
                        kp6 kp6Var19222222 = kp6.h0;
                        if (g76Var == null) {
                        }
                        int i10222222 = i3;
                        while (r6.hasNext()) {
                        }
                        int i15222222 = i4;
                        if (!arrayList.isEmpty()) {
                        }
                        w97 w97Var2222222 = w97.a;
                        Bitmap[] bitmapArr322222 = (Bitmap[]) obj2;
                        float f29222222 = 1080.0f;
                        float f30222222 = 1920.0f;
                        Bitmap bitmapCreateBitmap222222 = Bitmap.createBitmap(k75.m0(1080.0f * f8), k75.m0(1920.0f * f8), Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap222222.getClass();
                        Canvas canvas222222 = new Canvas(bitmapCreateBitmap222222);
                        canvas222222.scale(f8, f8);
                        Paint paint222222 = new Paint(7);
                        size = arrayList6222222.size();
                        i6 = 0;
                        while (i6 < size) {
                        }
                        return bitmapCreateBitmap222222;
                    case 7:
                        i = R.string.recap6_name_DEER;
                        String string72222222 = context.getString(i);
                        string72222222.getClass();
                        String str62222222 = String.format(Locale.ROOT, "%02d / %02d", Arrays.copyOf(new Object[]{Integer.valueOf(c87Var.ordinal() + 1), Integer.valueOf(c87.r0.a())}, 2));
                        String string82222222 = context.getString(list.size() < 5 ? R.string.you_story_top5_songs : R.string.you_top_songs);
                        string82222222.getClass();
                        String upperCase52222222 = string82222222.toUpperCase(locale);
                        upperCase52222222.getClass();
                        List listM13222222 = i81.m1(list, 5);
                        ArrayList arrayList42222222 = new ArrayList(j81.r0(listM13222222, 10));
                        it = listM13222222.iterator();
                        while (it.hasNext()) {
                        }
                        String string92222222 = context.getString(R.string.you_top_artists);
                        string92222222.getClass();
                        String upperCase62222222 = string92222222.toUpperCase(locale);
                        upperCase62222222.getClass();
                        List listM122222222 = i81.m1(j67Var.b, 5);
                        arrayList = new ArrayList(j81.r0(listM122222222, 10));
                        it2 = listM122222222.iterator();
                        while (it2.hasNext()) {
                        }
                        str = strW;
                        fe7 fe7Var22222222 = new fe7(string, upperCase, str3, str4, strA, z, str5, upperCase2, strQ0, upperCase3, str, string5, upperCase4, c87Var, string72222222, str62222222, upperCase52222222, arrayList42222222, upperCase62222222, arrayList);
                        str2 = (String) fe7Var22222222.b;
                        String str72222222 = (String) fe7Var22222222.a;
                        o97 o97Var2222222 = ta7Var.e;
                        dp5Var = (dp5) z44Var.h0;
                        ArrayList arrayList52222222 = new ArrayList(120);
                        int iB4222222 = o97Var2222222.b(0);
                        int iC3222222 = o97.c(iB4222222);
                        arrayList52222222.add(new xp6(0.0f, 0.0f, 1080.0f, 780.0f, iB4222222));
                        arrayList52222222.add(new bq6(88.7882f, 92.0f, 46.0f, iC3222222));
                        j69 j69Var22222222 = j69.a;
                        kp6 kp6Var92222222 = kp6.j0;
                        String strB3222222 = j69.b(string, kp6Var92222222, 38.0f, 0.0f, 300.0f, dp5Var);
                        arrayList52222222.add(new aq6(strB3222222, 129.5764f, 105.68f, kp6Var92222222, 38.0f, iC3222222, 0.0f, 448));
                        float fA22222222 = (1016.0f - (dp5Var.a(strB3222222, kp6Var92222222, 38.0f, 0.0f) + 129.5764f)) - 40.0f;
                        String upperCase72222222 = (upperCase + " · " + str3).toUpperCase(Locale.ROOT);
                        upperCase72222222.getClass();
                        kp6Var = kp6.k0;
                        arrayList52222222.add(new aq6(j69.b(upperCase72222222, kp6Var, 24.0f, 0.14f, fA22222222, dp5Var), 1016.0f, 100.64f, kp6Var, 24.0f, iC3222222, 0.14f, 256));
                        arrayList52222222.add(new yp6(800.0f, 400.0f, 280.0f, o97Var2222222.b(1)));
                        arrayList52222222.add(new yp6(800.0f, 400.0f, 156.0f, -1));
                        kp6 kp6Var102222222 = kp6.l0;
                        if (str4 != null) {
                        }
                        kp6 kp6Var112222222 = kp6Var2;
                        i69 i69VarD5222222 = j69.d(j69Var22222222, str4 != null ? upperCase : str4, kp6Var112222222, 104.0f, 54.0f, 420.0f, 3, dp5Var);
                        kp6 kp6Var122222222 = kp6Var112222222;
                        float f92222222 = i69VarD5222222.a;
                        f2 = 0.74f;
                        it3 = i69VarD5222222.b.iterator();
                        float f102222222 = (f92222222 * 0.74f) + 250.0f;
                        while (it3.hasNext()) {
                        }
                        kp6 kp6Var142222222 = kp6Var122222222;
                        j69 j69Var32222222 = j69.a;
                        String str82222222 = (String) fe7Var22222222.c;
                        kp6 kp6Var152222222 = kp6.i0;
                        kp6 kp6Var162222222 = kp6Var152222222;
                        arrayList52222222.add(new aq6(j69.b(str82222222, kp6Var152222222, 28.0f, 0.0f, 420.0f, dp5Var), 64.0f, (f102222222 - (f92222222 * 0.94f)) + 56.0f, kp6Var152222222, 28.0f, iC3222222, 0.0f, 448));
                        fC = j69.c(str72222222, kp6Var142222222, 280.0f, 100.0f, 540.0f, dp5Var);
                        while (true) {
                            if (fC <= 100.0f) {
                            }
                            fC -= 4.0f;
                            f2 = f3;
                        }
                        j69 j69Var42222222 = j69.a;
                        float f112222222 = fC;
                        String strB22222222 = j69.b(str72222222, kp6Var142222222, f112222222, 0.0f, x32.g(fC), dp5Var);
                        arrayList52222222.add(new aq6(strB22222222, 64.0f, 736.0f, kp6Var142222222, f112222222, iC3222222, 0.0f, 448));
                        fA = dp5Var.a(strB22222222, kp6Var142222222, f112222222, 0.0f) + 64.0f + 24.0f;
                        if (dp5Var.a(str2, kp6Var, 34.0f, 0.1f) + fA > 1016.0f) {
                        }
                        int iB22222222 = o97Var2222222.b(2);
                        int iB32222222 = o97Var2222222.b(1);
                        if (str == null) {
                        }
                        ArrayList arrayList62222222 = arrayList2;
                        fe7 fe7Var32222222 = fe7Var;
                        int iK03222222 = mj7.K0(0.45f, -15856112, -1);
                        int iK022222222 = mj7.K0(0.1f, -1, -15856112);
                        int iA2222222 = o97Var2222222.a(-1, 0);
                        arrayList62222222.add(new xp6(0.0f, 1100.0f, 1080.0f, 1920.0f, -1));
                        dp5 dp5Var62222222 = dp5Var2;
                        kp6 kp6Var182222222 = kp6Var3;
                        arrayList62222222.add(new aq6(j69.b((String) fe7Var32222222.j, kp6Var3, 24.0f, 0.14f, 952.0f, dp5Var2), 64.0f, 1156.0f, kp6Var182222222, 24.0f, -15856112, 0.14f, 384));
                        g76Var = (g76) i81.L0(arrayList42222222);
                        kp6 kp6Var192222222 = kp6.h0;
                        if (g76Var == null) {
                        }
                        int i102222222 = i3;
                        while (r6.hasNext()) {
                        }
                        int i152222222 = i4;
                        if (!arrayList.isEmpty()) {
                        }
                        w97 w97Var22222222 = w97.a;
                        Bitmap[] bitmapArr3222222 = (Bitmap[]) obj2;
                        float f292222222 = 1080.0f;
                        float f302222222 = 1920.0f;
                        Bitmap bitmapCreateBitmap2222222 = Bitmap.createBitmap(k75.m0(1080.0f * f8), k75.m0(1920.0f * f8), Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap2222222.getClass();
                        Canvas canvas2222222 = new Canvas(bitmapCreateBitmap2222222);
                        canvas2222222.scale(f8, f8);
                        Paint paint2222222 = new Paint(7);
                        size = arrayList62222222.size();
                        i6 = 0;
                        while (i6 < size) {
                        }
                        return bitmapCreateBitmap2222222;
                    case 8:
                        i = R.string.recap6_name_DOLPHIN;
                        String string722222222 = context.getString(i);
                        string722222222.getClass();
                        String str622222222 = String.format(Locale.ROOT, "%02d / %02d", Arrays.copyOf(new Object[]{Integer.valueOf(c87Var.ordinal() + 1), Integer.valueOf(c87.r0.a())}, 2));
                        String string822222222 = context.getString(list.size() < 5 ? R.string.you_story_top5_songs : R.string.you_top_songs);
                        string822222222.getClass();
                        String upperCase522222222 = string822222222.toUpperCase(locale);
                        upperCase522222222.getClass();
                        List listM132222222 = i81.m1(list, 5);
                        ArrayList arrayList422222222 = new ArrayList(j81.r0(listM132222222, 10));
                        it = listM132222222.iterator();
                        while (it.hasNext()) {
                        }
                        String string922222222 = context.getString(R.string.you_top_artists);
                        string922222222.getClass();
                        String upperCase622222222 = string922222222.toUpperCase(locale);
                        upperCase622222222.getClass();
                        List listM1222222222 = i81.m1(j67Var.b, 5);
                        arrayList = new ArrayList(j81.r0(listM1222222222, 10));
                        it2 = listM1222222222.iterator();
                        while (it2.hasNext()) {
                        }
                        str = strW;
                        fe7 fe7Var222222222 = new fe7(string, upperCase, str3, str4, strA, z, str5, upperCase2, strQ0, upperCase3, str, string5, upperCase4, c87Var, string722222222, str622222222, upperCase522222222, arrayList422222222, upperCase622222222, arrayList);
                        str2 = (String) fe7Var222222222.b;
                        String str722222222 = (String) fe7Var222222222.a;
                        o97 o97Var22222222 = ta7Var.e;
                        dp5Var = (dp5) z44Var.h0;
                        ArrayList arrayList522222222 = new ArrayList(120);
                        int iB42222222 = o97Var22222222.b(0);
                        int iC32222222 = o97.c(iB42222222);
                        arrayList522222222.add(new xp6(0.0f, 0.0f, 1080.0f, 780.0f, iB42222222));
                        arrayList522222222.add(new bq6(88.7882f, 92.0f, 46.0f, iC32222222));
                        j69 j69Var222222222 = j69.a;
                        kp6 kp6Var922222222 = kp6.j0;
                        String strB32222222 = j69.b(string, kp6Var922222222, 38.0f, 0.0f, 300.0f, dp5Var);
                        arrayList522222222.add(new aq6(strB32222222, 129.5764f, 105.68f, kp6Var922222222, 38.0f, iC32222222, 0.0f, 448));
                        float fA222222222 = (1016.0f - (dp5Var.a(strB32222222, kp6Var922222222, 38.0f, 0.0f) + 129.5764f)) - 40.0f;
                        String upperCase722222222 = (upperCase + " · " + str3).toUpperCase(Locale.ROOT);
                        upperCase722222222.getClass();
                        kp6Var = kp6.k0;
                        arrayList522222222.add(new aq6(j69.b(upperCase722222222, kp6Var, 24.0f, 0.14f, fA222222222, dp5Var), 1016.0f, 100.64f, kp6Var, 24.0f, iC32222222, 0.14f, 256));
                        arrayList522222222.add(new yp6(800.0f, 400.0f, 280.0f, o97Var22222222.b(1)));
                        arrayList522222222.add(new yp6(800.0f, 400.0f, 156.0f, -1));
                        kp6 kp6Var1022222222 = kp6.l0;
                        if (str4 != null) {
                        }
                        kp6 kp6Var1122222222 = kp6Var2;
                        i69 i69VarD52222222 = j69.d(j69Var222222222, str4 != null ? upperCase : str4, kp6Var1122222222, 104.0f, 54.0f, 420.0f, 3, dp5Var);
                        kp6 kp6Var1222222222 = kp6Var1122222222;
                        float f922222222 = i69VarD52222222.a;
                        f2 = 0.74f;
                        it3 = i69VarD52222222.b.iterator();
                        float f1022222222 = (f922222222 * 0.74f) + 250.0f;
                        while (it3.hasNext()) {
                        }
                        kp6 kp6Var1422222222 = kp6Var1222222222;
                        j69 j69Var322222222 = j69.a;
                        String str822222222 = (String) fe7Var222222222.c;
                        kp6 kp6Var1522222222 = kp6.i0;
                        kp6 kp6Var1622222222 = kp6Var1522222222;
                        arrayList522222222.add(new aq6(j69.b(str822222222, kp6Var1522222222, 28.0f, 0.0f, 420.0f, dp5Var), 64.0f, (f1022222222 - (f922222222 * 0.94f)) + 56.0f, kp6Var1522222222, 28.0f, iC32222222, 0.0f, 448));
                        fC = j69.c(str722222222, kp6Var1422222222, 280.0f, 100.0f, 540.0f, dp5Var);
                        while (true) {
                            if (fC <= 100.0f) {
                            }
                            fC -= 4.0f;
                            f2 = f3;
                        }
                        j69 j69Var422222222 = j69.a;
                        float f1122222222 = fC;
                        String strB222222222 = j69.b(str722222222, kp6Var1422222222, f1122222222, 0.0f, x32.g(fC), dp5Var);
                        arrayList522222222.add(new aq6(strB222222222, 64.0f, 736.0f, kp6Var1422222222, f1122222222, iC32222222, 0.0f, 448));
                        fA = dp5Var.a(strB222222222, kp6Var1422222222, f1122222222, 0.0f) + 64.0f + 24.0f;
                        if (dp5Var.a(str2, kp6Var, 34.0f, 0.1f) + fA > 1016.0f) {
                        }
                        int iB222222222 = o97Var22222222.b(2);
                        int iB322222222 = o97Var22222222.b(1);
                        if (str == null) {
                        }
                        ArrayList arrayList622222222 = arrayList2;
                        fe7 fe7Var322222222 = fe7Var;
                        int iK032222222 = mj7.K0(0.45f, -15856112, -1);
                        int iK0222222222 = mj7.K0(0.1f, -1, -15856112);
                        int iA22222222 = o97Var22222222.a(-1, 0);
                        arrayList622222222.add(new xp6(0.0f, 1100.0f, 1080.0f, 1920.0f, -1));
                        dp5 dp5Var622222222 = dp5Var2;
                        kp6 kp6Var1822222222 = kp6Var3;
                        arrayList622222222.add(new aq6(j69.b((String) fe7Var322222222.j, kp6Var3, 24.0f, 0.14f, 952.0f, dp5Var2), 64.0f, 1156.0f, kp6Var1822222222, 24.0f, -15856112, 0.14f, 384));
                        g76Var = (g76) i81.L0(arrayList422222222);
                        kp6 kp6Var1922222222 = kp6.h0;
                        if (g76Var == null) {
                        }
                        int i1022222222 = i3;
                        while (r6.hasNext()) {
                        }
                        int i1522222222 = i4;
                        if (!arrayList.isEmpty()) {
                        }
                        w97 w97Var222222222 = w97.a;
                        Bitmap[] bitmapArr32222222 = (Bitmap[]) obj2;
                        float f2922222222 = 1080.0f;
                        float f3022222222 = 1920.0f;
                        Bitmap bitmapCreateBitmap22222222 = Bitmap.createBitmap(k75.m0(1080.0f * f8), k75.m0(1920.0f * f8), Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap22222222.getClass();
                        Canvas canvas22222222 = new Canvas(bitmapCreateBitmap22222222);
                        canvas22222222.scale(f8, f8);
                        Paint paint22222222 = new Paint(7);
                        size = arrayList622222222.size();
                        i6 = 0;
                        while (i6 < size) {
                        }
                        return bitmapCreateBitmap22222222;
                    case 9:
                        i = R.string.recap6_name_BUTTERFLY;
                        String string7222222222 = context.getString(i);
                        string7222222222.getClass();
                        String str6222222222 = String.format(Locale.ROOT, "%02d / %02d", Arrays.copyOf(new Object[]{Integer.valueOf(c87Var.ordinal() + 1), Integer.valueOf(c87.r0.a())}, 2));
                        String string8222222222 = context.getString(list.size() < 5 ? R.string.you_story_top5_songs : R.string.you_top_songs);
                        string8222222222.getClass();
                        String upperCase5222222222 = string8222222222.toUpperCase(locale);
                        upperCase5222222222.getClass();
                        List listM1322222222 = i81.m1(list, 5);
                        ArrayList arrayList4222222222 = new ArrayList(j81.r0(listM1322222222, 10));
                        it = listM1322222222.iterator();
                        while (it.hasNext()) {
                        }
                        String string9222222222 = context.getString(R.string.you_top_artists);
                        string9222222222.getClass();
                        String upperCase6222222222 = string9222222222.toUpperCase(locale);
                        upperCase6222222222.getClass();
                        List listM12222222222 = i81.m1(j67Var.b, 5);
                        arrayList = new ArrayList(j81.r0(listM12222222222, 10));
                        it2 = listM12222222222.iterator();
                        while (it2.hasNext()) {
                        }
                        str = strW;
                        fe7 fe7Var2222222222 = new fe7(string, upperCase, str3, str4, strA, z, str5, upperCase2, strQ0, upperCase3, str, string5, upperCase4, c87Var, string7222222222, str6222222222, upperCase5222222222, arrayList4222222222, upperCase6222222222, arrayList);
                        str2 = (String) fe7Var2222222222.b;
                        String str7222222222 = (String) fe7Var2222222222.a;
                        o97 o97Var222222222 = ta7Var.e;
                        dp5Var = (dp5) z44Var.h0;
                        ArrayList arrayList5222222222 = new ArrayList(120);
                        int iB422222222 = o97Var222222222.b(0);
                        int iC322222222 = o97.c(iB422222222);
                        arrayList5222222222.add(new xp6(0.0f, 0.0f, 1080.0f, 780.0f, iB422222222));
                        arrayList5222222222.add(new bq6(88.7882f, 92.0f, 46.0f, iC322222222));
                        j69 j69Var2222222222 = j69.a;
                        kp6 kp6Var9222222222 = kp6.j0;
                        String strB322222222 = j69.b(string, kp6Var9222222222, 38.0f, 0.0f, 300.0f, dp5Var);
                        arrayList5222222222.add(new aq6(strB322222222, 129.5764f, 105.68f, kp6Var9222222222, 38.0f, iC322222222, 0.0f, 448));
                        float fA2222222222 = (1016.0f - (dp5Var.a(strB322222222, kp6Var9222222222, 38.0f, 0.0f) + 129.5764f)) - 40.0f;
                        String upperCase7222222222 = (upperCase + " · " + str3).toUpperCase(Locale.ROOT);
                        upperCase7222222222.getClass();
                        kp6Var = kp6.k0;
                        arrayList5222222222.add(new aq6(j69.b(upperCase7222222222, kp6Var, 24.0f, 0.14f, fA2222222222, dp5Var), 1016.0f, 100.64f, kp6Var, 24.0f, iC322222222, 0.14f, 256));
                        arrayList5222222222.add(new yp6(800.0f, 400.0f, 280.0f, o97Var222222222.b(1)));
                        arrayList5222222222.add(new yp6(800.0f, 400.0f, 156.0f, -1));
                        kp6 kp6Var10222222222 = kp6.l0;
                        if (str4 != null) {
                        }
                        kp6 kp6Var11222222222 = kp6Var2;
                        i69 i69VarD522222222 = j69.d(j69Var2222222222, str4 != null ? upperCase : str4, kp6Var11222222222, 104.0f, 54.0f, 420.0f, 3, dp5Var);
                        kp6 kp6Var12222222222 = kp6Var11222222222;
                        float f9222222222 = i69VarD522222222.a;
                        f2 = 0.74f;
                        it3 = i69VarD522222222.b.iterator();
                        float f10222222222 = (f9222222222 * 0.74f) + 250.0f;
                        while (it3.hasNext()) {
                        }
                        kp6 kp6Var14222222222 = kp6Var12222222222;
                        j69 j69Var3222222222 = j69.a;
                        String str8222222222 = (String) fe7Var2222222222.c;
                        kp6 kp6Var15222222222 = kp6.i0;
                        kp6 kp6Var16222222222 = kp6Var15222222222;
                        arrayList5222222222.add(new aq6(j69.b(str8222222222, kp6Var15222222222, 28.0f, 0.0f, 420.0f, dp5Var), 64.0f, (f10222222222 - (f9222222222 * 0.94f)) + 56.0f, kp6Var15222222222, 28.0f, iC322222222, 0.0f, 448));
                        fC = j69.c(str7222222222, kp6Var14222222222, 280.0f, 100.0f, 540.0f, dp5Var);
                        while (true) {
                            if (fC <= 100.0f) {
                            }
                            fC -= 4.0f;
                            f2 = f3;
                        }
                        j69 j69Var4222222222 = j69.a;
                        float f11222222222 = fC;
                        String strB2222222222 = j69.b(str7222222222, kp6Var14222222222, f11222222222, 0.0f, x32.g(fC), dp5Var);
                        arrayList5222222222.add(new aq6(strB2222222222, 64.0f, 736.0f, kp6Var14222222222, f11222222222, iC322222222, 0.0f, 448));
                        fA = dp5Var.a(strB2222222222, kp6Var14222222222, f11222222222, 0.0f) + 64.0f + 24.0f;
                        if (dp5Var.a(str2, kp6Var, 34.0f, 0.1f) + fA > 1016.0f) {
                        }
                        int iB2222222222 = o97Var222222222.b(2);
                        int iB3222222222 = o97Var222222222.b(1);
                        if (str == null) {
                        }
                        ArrayList arrayList6222222222 = arrayList2;
                        fe7 fe7Var3222222222 = fe7Var;
                        int iK0322222222 = mj7.K0(0.45f, -15856112, -1);
                        int iK02222222222 = mj7.K0(0.1f, -1, -15856112);
                        int iA222222222 = o97Var222222222.a(-1, 0);
                        arrayList6222222222.add(new xp6(0.0f, 1100.0f, 1080.0f, 1920.0f, -1));
                        dp5 dp5Var6222222222 = dp5Var2;
                        kp6 kp6Var18222222222 = kp6Var3;
                        arrayList6222222222.add(new aq6(j69.b((String) fe7Var3222222222.j, kp6Var3, 24.0f, 0.14f, 952.0f, dp5Var2), 64.0f, 1156.0f, kp6Var18222222222, 24.0f, -15856112, 0.14f, 384));
                        g76Var = (g76) i81.L0(arrayList4222222222);
                        kp6 kp6Var19222222222 = kp6.h0;
                        if (g76Var == null) {
                        }
                        int i10222222222 = i3;
                        while (r6.hasNext()) {
                        }
                        int i15222222222 = i4;
                        if (!arrayList.isEmpty()) {
                        }
                        w97 w97Var2222222222 = w97.a;
                        Bitmap[] bitmapArr322222222 = (Bitmap[]) obj2;
                        float f29222222222 = 1080.0f;
                        float f30222222222 = 1920.0f;
                        Bitmap bitmapCreateBitmap222222222 = Bitmap.createBitmap(k75.m0(1080.0f * f8), k75.m0(1920.0f * f8), Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap222222222.getClass();
                        Canvas canvas222222222 = new Canvas(bitmapCreateBitmap222222222);
                        canvas222222222.scale(f8, f8);
                        Paint paint222222222 = new Paint(7);
                        size = arrayList6222222222.size();
                        i6 = 0;
                        while (i6 < size) {
                        }
                        return bitmapCreateBitmap222222222;
                    case DictionaryEntry.BASE_FORM /* 10 */:
                        i = R.string.recap6_name_TURTLE;
                        String string72222222222 = context.getString(i);
                        string72222222222.getClass();
                        String str62222222222 = String.format(Locale.ROOT, "%02d / %02d", Arrays.copyOf(new Object[]{Integer.valueOf(c87Var.ordinal() + 1), Integer.valueOf(c87.r0.a())}, 2));
                        String string82222222222 = context.getString(list.size() < 5 ? R.string.you_story_top5_songs : R.string.you_top_songs);
                        string82222222222.getClass();
                        String upperCase52222222222 = string82222222222.toUpperCase(locale);
                        upperCase52222222222.getClass();
                        List listM13222222222 = i81.m1(list, 5);
                        ArrayList arrayList42222222222 = new ArrayList(j81.r0(listM13222222222, 10));
                        it = listM13222222222.iterator();
                        while (it.hasNext()) {
                        }
                        String string92222222222 = context.getString(R.string.you_top_artists);
                        string92222222222.getClass();
                        String upperCase62222222222 = string92222222222.toUpperCase(locale);
                        upperCase62222222222.getClass();
                        List listM122222222222 = i81.m1(j67Var.b, 5);
                        arrayList = new ArrayList(j81.r0(listM122222222222, 10));
                        it2 = listM122222222222.iterator();
                        while (it2.hasNext()) {
                        }
                        str = strW;
                        fe7 fe7Var22222222222 = new fe7(string, upperCase, str3, str4, strA, z, str5, upperCase2, strQ0, upperCase3, str, string5, upperCase4, c87Var, string72222222222, str62222222222, upperCase52222222222, arrayList42222222222, upperCase62222222222, arrayList);
                        str2 = (String) fe7Var22222222222.b;
                        String str72222222222 = (String) fe7Var22222222222.a;
                        o97 o97Var2222222222 = ta7Var.e;
                        dp5Var = (dp5) z44Var.h0;
                        ArrayList arrayList52222222222 = new ArrayList(120);
                        int iB4222222222 = o97Var2222222222.b(0);
                        int iC3222222222 = o97.c(iB4222222222);
                        arrayList52222222222.add(new xp6(0.0f, 0.0f, 1080.0f, 780.0f, iB4222222222));
                        arrayList52222222222.add(new bq6(88.7882f, 92.0f, 46.0f, iC3222222222));
                        j69 j69Var22222222222 = j69.a;
                        kp6 kp6Var92222222222 = kp6.j0;
                        String strB3222222222 = j69.b(string, kp6Var92222222222, 38.0f, 0.0f, 300.0f, dp5Var);
                        arrayList52222222222.add(new aq6(strB3222222222, 129.5764f, 105.68f, kp6Var92222222222, 38.0f, iC3222222222, 0.0f, 448));
                        float fA22222222222 = (1016.0f - (dp5Var.a(strB3222222222, kp6Var92222222222, 38.0f, 0.0f) + 129.5764f)) - 40.0f;
                        String upperCase72222222222 = (upperCase + " · " + str3).toUpperCase(Locale.ROOT);
                        upperCase72222222222.getClass();
                        kp6Var = kp6.k0;
                        arrayList52222222222.add(new aq6(j69.b(upperCase72222222222, kp6Var, 24.0f, 0.14f, fA22222222222, dp5Var), 1016.0f, 100.64f, kp6Var, 24.0f, iC3222222222, 0.14f, 256));
                        arrayList52222222222.add(new yp6(800.0f, 400.0f, 280.0f, o97Var2222222222.b(1)));
                        arrayList52222222222.add(new yp6(800.0f, 400.0f, 156.0f, -1));
                        kp6 kp6Var102222222222 = kp6.l0;
                        if (str4 != null) {
                        }
                        kp6 kp6Var112222222222 = kp6Var2;
                        i69 i69VarD5222222222 = j69.d(j69Var22222222222, str4 != null ? upperCase : str4, kp6Var112222222222, 104.0f, 54.0f, 420.0f, 3, dp5Var);
                        kp6 kp6Var122222222222 = kp6Var112222222222;
                        float f92222222222 = i69VarD5222222222.a;
                        f2 = 0.74f;
                        it3 = i69VarD5222222222.b.iterator();
                        float f102222222222 = (f92222222222 * 0.74f) + 250.0f;
                        while (it3.hasNext()) {
                        }
                        kp6 kp6Var142222222222 = kp6Var122222222222;
                        j69 j69Var32222222222 = j69.a;
                        String str82222222222 = (String) fe7Var22222222222.c;
                        kp6 kp6Var152222222222 = kp6.i0;
                        kp6 kp6Var162222222222 = kp6Var152222222222;
                        arrayList52222222222.add(new aq6(j69.b(str82222222222, kp6Var152222222222, 28.0f, 0.0f, 420.0f, dp5Var), 64.0f, (f102222222222 - (f92222222222 * 0.94f)) + 56.0f, kp6Var152222222222, 28.0f, iC3222222222, 0.0f, 448));
                        fC = j69.c(str72222222222, kp6Var142222222222, 280.0f, 100.0f, 540.0f, dp5Var);
                        while (true) {
                            if (fC <= 100.0f) {
                            }
                            fC -= 4.0f;
                            f2 = f3;
                        }
                        j69 j69Var42222222222 = j69.a;
                        float f112222222222 = fC;
                        String strB22222222222 = j69.b(str72222222222, kp6Var142222222222, f112222222222, 0.0f, x32.g(fC), dp5Var);
                        arrayList52222222222.add(new aq6(strB22222222222, 64.0f, 736.0f, kp6Var142222222222, f112222222222, iC3222222222, 0.0f, 448));
                        fA = dp5Var.a(strB22222222222, kp6Var142222222222, f112222222222, 0.0f) + 64.0f + 24.0f;
                        if (dp5Var.a(str2, kp6Var, 34.0f, 0.1f) + fA > 1016.0f) {
                        }
                        int iB22222222222 = o97Var2222222222.b(2);
                        int iB32222222222 = o97Var2222222222.b(1);
                        if (str == null) {
                        }
                        ArrayList arrayList62222222222 = arrayList2;
                        fe7 fe7Var32222222222 = fe7Var;
                        int iK03222222222 = mj7.K0(0.45f, -15856112, -1);
                        int iK022222222222 = mj7.K0(0.1f, -1, -15856112);
                        int iA2222222222 = o97Var2222222222.a(-1, 0);
                        arrayList62222222222.add(new xp6(0.0f, 1100.0f, 1080.0f, 1920.0f, -1));
                        dp5 dp5Var62222222222 = dp5Var2;
                        kp6 kp6Var182222222222 = kp6Var3;
                        arrayList62222222222.add(new aq6(j69.b((String) fe7Var32222222222.j, kp6Var3, 24.0f, 0.14f, 952.0f, dp5Var2), 64.0f, 1156.0f, kp6Var182222222222, 24.0f, -15856112, 0.14f, 384));
                        g76Var = (g76) i81.L0(arrayList42222222222);
                        kp6 kp6Var192222222222 = kp6.h0;
                        if (g76Var == null) {
                        }
                        int i102222222222 = i3;
                        while (r6.hasNext()) {
                        }
                        int i152222222222 = i4;
                        if (!arrayList.isEmpty()) {
                        }
                        w97 w97Var22222222222 = w97.a;
                        Bitmap[] bitmapArr3222222222 = (Bitmap[]) obj2;
                        float f292222222222 = 1080.0f;
                        float f302222222222 = 1920.0f;
                        Bitmap bitmapCreateBitmap2222222222 = Bitmap.createBitmap(k75.m0(1080.0f * f8), k75.m0(1920.0f * f8), Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap2222222222.getClass();
                        Canvas canvas2222222222 = new Canvas(bitmapCreateBitmap2222222222);
                        canvas2222222222.scale(f8, f8);
                        Paint paint2222222222 = new Paint(7);
                        size = arrayList62222222222.size();
                        i6 = 0;
                        while (i6 < size) {
                        }
                        return bitmapCreateBitmap2222222222;
                    case DictionaryEntry.READING /* 11 */:
                        i = R.string.recap6_name_CAT;
                        String string722222222222 = context.getString(i);
                        string722222222222.getClass();
                        String str622222222222 = String.format(Locale.ROOT, "%02d / %02d", Arrays.copyOf(new Object[]{Integer.valueOf(c87Var.ordinal() + 1), Integer.valueOf(c87.r0.a())}, 2));
                        String string822222222222 = context.getString(list.size() < 5 ? R.string.you_story_top5_songs : R.string.you_top_songs);
                        string822222222222.getClass();
                        String upperCase522222222222 = string822222222222.toUpperCase(locale);
                        upperCase522222222222.getClass();
                        List listM132222222222 = i81.m1(list, 5);
                        ArrayList arrayList422222222222 = new ArrayList(j81.r0(listM132222222222, 10));
                        it = listM132222222222.iterator();
                        while (it.hasNext()) {
                        }
                        String string922222222222 = context.getString(R.string.you_top_artists);
                        string922222222222.getClass();
                        String upperCase622222222222 = string922222222222.toUpperCase(locale);
                        upperCase622222222222.getClass();
                        List listM1222222222222 = i81.m1(j67Var.b, 5);
                        arrayList = new ArrayList(j81.r0(listM1222222222222, 10));
                        it2 = listM1222222222222.iterator();
                        while (it2.hasNext()) {
                        }
                        str = strW;
                        fe7 fe7Var222222222222 = new fe7(string, upperCase, str3, str4, strA, z, str5, upperCase2, strQ0, upperCase3, str, string5, upperCase4, c87Var, string722222222222, str622222222222, upperCase522222222222, arrayList422222222222, upperCase622222222222, arrayList);
                        str2 = (String) fe7Var222222222222.b;
                        String str722222222222 = (String) fe7Var222222222222.a;
                        o97 o97Var22222222222 = ta7Var.e;
                        dp5Var = (dp5) z44Var.h0;
                        ArrayList arrayList522222222222 = new ArrayList(120);
                        int iB42222222222 = o97Var22222222222.b(0);
                        int iC32222222222 = o97.c(iB42222222222);
                        arrayList522222222222.add(new xp6(0.0f, 0.0f, 1080.0f, 780.0f, iB42222222222));
                        arrayList522222222222.add(new bq6(88.7882f, 92.0f, 46.0f, iC32222222222));
                        j69 j69Var222222222222 = j69.a;
                        kp6 kp6Var922222222222 = kp6.j0;
                        String strB32222222222 = j69.b(string, kp6Var922222222222, 38.0f, 0.0f, 300.0f, dp5Var);
                        arrayList522222222222.add(new aq6(strB32222222222, 129.5764f, 105.68f, kp6Var922222222222, 38.0f, iC32222222222, 0.0f, 448));
                        float fA222222222222 = (1016.0f - (dp5Var.a(strB32222222222, kp6Var922222222222, 38.0f, 0.0f) + 129.5764f)) - 40.0f;
                        String upperCase722222222222 = (upperCase + " · " + str3).toUpperCase(Locale.ROOT);
                        upperCase722222222222.getClass();
                        kp6Var = kp6.k0;
                        arrayList522222222222.add(new aq6(j69.b(upperCase722222222222, kp6Var, 24.0f, 0.14f, fA222222222222, dp5Var), 1016.0f, 100.64f, kp6Var, 24.0f, iC32222222222, 0.14f, 256));
                        arrayList522222222222.add(new yp6(800.0f, 400.0f, 280.0f, o97Var22222222222.b(1)));
                        arrayList522222222222.add(new yp6(800.0f, 400.0f, 156.0f, -1));
                        kp6 kp6Var1022222222222 = kp6.l0;
                        if (str4 != null) {
                        }
                        kp6 kp6Var1122222222222 = kp6Var2;
                        i69 i69VarD52222222222 = j69.d(j69Var222222222222, str4 != null ? upperCase : str4, kp6Var1122222222222, 104.0f, 54.0f, 420.0f, 3, dp5Var);
                        kp6 kp6Var1222222222222 = kp6Var1122222222222;
                        float f922222222222 = i69VarD52222222222.a;
                        f2 = 0.74f;
                        it3 = i69VarD52222222222.b.iterator();
                        float f1022222222222 = (f922222222222 * 0.74f) + 250.0f;
                        while (it3.hasNext()) {
                        }
                        kp6 kp6Var1422222222222 = kp6Var1222222222222;
                        j69 j69Var322222222222 = j69.a;
                        String str822222222222 = (String) fe7Var222222222222.c;
                        kp6 kp6Var1522222222222 = kp6.i0;
                        kp6 kp6Var1622222222222 = kp6Var1522222222222;
                        arrayList522222222222.add(new aq6(j69.b(str822222222222, kp6Var1522222222222, 28.0f, 0.0f, 420.0f, dp5Var), 64.0f, (f1022222222222 - (f922222222222 * 0.94f)) + 56.0f, kp6Var1522222222222, 28.0f, iC32222222222, 0.0f, 448));
                        fC = j69.c(str722222222222, kp6Var1422222222222, 280.0f, 100.0f, 540.0f, dp5Var);
                        while (true) {
                            if (fC <= 100.0f) {
                            }
                            fC -= 4.0f;
                            f2 = f3;
                        }
                        j69 j69Var422222222222 = j69.a;
                        float f1122222222222 = fC;
                        String strB222222222222 = j69.b(str722222222222, kp6Var1422222222222, f1122222222222, 0.0f, x32.g(fC), dp5Var);
                        arrayList522222222222.add(new aq6(strB222222222222, 64.0f, 736.0f, kp6Var1422222222222, f1122222222222, iC32222222222, 0.0f, 448));
                        fA = dp5Var.a(strB222222222222, kp6Var1422222222222, f1122222222222, 0.0f) + 64.0f + 24.0f;
                        if (dp5Var.a(str2, kp6Var, 34.0f, 0.1f) + fA > 1016.0f) {
                        }
                        int iB222222222222 = o97Var22222222222.b(2);
                        int iB322222222222 = o97Var22222222222.b(1);
                        if (str == null) {
                        }
                        ArrayList arrayList622222222222 = arrayList2;
                        fe7 fe7Var322222222222 = fe7Var;
                        int iK032222222222 = mj7.K0(0.45f, -15856112, -1);
                        int iK0222222222222 = mj7.K0(0.1f, -1, -15856112);
                        int iA22222222222 = o97Var22222222222.a(-1, 0);
                        arrayList622222222222.add(new xp6(0.0f, 1100.0f, 1080.0f, 1920.0f, -1));
                        dp5 dp5Var622222222222 = dp5Var2;
                        kp6 kp6Var1822222222222 = kp6Var3;
                        arrayList622222222222.add(new aq6(j69.b((String) fe7Var322222222222.j, kp6Var3, 24.0f, 0.14f, 952.0f, dp5Var2), 64.0f, 1156.0f, kp6Var1822222222222, 24.0f, -15856112, 0.14f, 384));
                        g76Var = (g76) i81.L0(arrayList422222222222);
                        kp6 kp6Var1922222222222 = kp6.h0;
                        if (g76Var == null) {
                        }
                        int i1022222222222 = i3;
                        while (r6.hasNext()) {
                        }
                        int i1522222222222 = i4;
                        if (!arrayList.isEmpty()) {
                        }
                        w97 w97Var222222222222 = w97.a;
                        Bitmap[] bitmapArr32222222222 = (Bitmap[]) obj2;
                        float f2922222222222 = 1080.0f;
                        float f3022222222222 = 1920.0f;
                        Bitmap bitmapCreateBitmap22222222222 = Bitmap.createBitmap(k75.m0(1080.0f * f8), k75.m0(1920.0f * f8), Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap22222222222.getClass();
                        Canvas canvas22222222222 = new Canvas(bitmapCreateBitmap22222222222);
                        canvas22222222222.scale(f8, f8);
                        Paint paint22222222222 = new Paint(7);
                        size = arrayList622222222222.size();
                        i6 = 0;
                        while (i6 < size) {
                        }
                        return bitmapCreateBitmap22222222222;
                    default:
                        k91.d();
                        return null;
                }
            default:
                x32.R(obj);
                ct9 ct9Var = (ct9) obj3;
                Application application = (Application) obj2;
                try {
                    n18 n18Var = ct9Var.b.b;
                    n18Var.getClass();
                    g76 g76VarA = n18Var.a(1080);
                    int iIntValue = ((Number) g76VarA.X).intValue();
                    int iIntValue2 = ((Number) g76VarA.Y).intValue();
                    Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(iIntValue, iIntValue2, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap3.getClass();
                    ys9 ys9Var = new ys9(application, ct9Var, iIntValue, iIntValue2);
                    ys9Var.b(new Canvas(bitmapCreateBitmap3), f8);
                    Bitmap bitmap2 = ys9Var.s;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                    }
                    ys9Var.s = null;
                    Object obj7 = ys9Var.r;
                    ws9 ws9Var = obj7 instanceof ws9 ? (ws9) obj7 : null;
                    if (ws9Var != null) {
                        ws9Var.b.i();
                    }
                    File file = new File(d6.a0(application), "auvalys_card_" + System.currentTimeMillis() + ".png");
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        bitmapCreateBitmap3.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.close();
                        bitmapCreateBitmap3.recycle();
                        tg7Var = file;
                    } finally {
                    }
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                Throwable thA = ug7.a(tg7Var);
                if (thA != null) {
                    Log.w("AuvalysVideo", "picture failed", thA);
                }
                if (tg7Var instanceof tg7) {
                    return null;
                }
                return tg7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v97(ct9 ct9Var, Application application, float f, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = ct9Var;
        this.m0 = application;
        this.j0 = f;
    }
}
