package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.Toast;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class u01 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;

    public /* synthetic */ u01(bq bqVar, pj8 pj8Var, String str, String str2, pk6 pk6Var, j06 j06Var, Context context) {
        this.X = (byte) 8;
        this.Y = bqVar;
        this.h0 = pj8Var;
        this.i0 = str;
        this.j0 = str2;
        this.k0 = pk6Var;
        this.l0 = j06Var;
        this.Z = context;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        py0 py0Var = null;
        dj9 dj9Var = dj9.a;
        Object obj = this.i0;
        Object obj2 = this.h0;
        Object obj3 = this.l0;
        Object obj4 = this.Z;
        Object obj5 = this.Y;
        Object obj6 = this.k0;
        Object obj7 = this.j0;
        switch (b) {
            case 0:
                c21 c21Var = (c21) obj5;
                Context context = (Context) obj4;
                rb8 rb8Var = (rb8) obj2;
                z01 z01Var = (z01) obj;
                b86 b86Var = (b86) obj3;
                zq5 zq5Var = (zq5) obj6;
                if (!((Boolean) ((zq5) obj7).getValue()).booleanValue()) {
                    int iH = b86Var.h();
                    f17 f17Var = (f17) zq5Var.getValue();
                    f17Var.getClass();
                    if (iH < 0 || iH >= 12) {
                        qi0.m(u06.k(iH, "root "));
                        break;
                    } else {
                        py0Var = new py0(np5.d(iH + (-c21Var.h)), f17Var, -1);
                    }
                }
                py0 py0Var2 = py0Var;
                vz0 vz0Var = vz0.a;
                String str = rb8Var.a;
                long j = z01Var.a;
                long j2 = z01Var.b;
                pz0 pz0Var = new pz0(j, j2, py0Var2);
                context.getClass();
                str.getClass();
                z11 z11Var = (z11) vz0.e(context, str).c.getValue();
                List list = z11Var.d;
                list.getClass();
                vz0.d(context, str, z11.a(z11Var, 0, 0, false, i81.a1(pz0Var, st3.F(j, j2, list)), null, false, 55));
                break;
            case 1:
                bq bqVar = (bq) obj5;
                rr5.Y(bqVar.b, null, null, new f81(bqVar, (String) obj2, (String) obj, (fk6) obj7, (pj8) obj6, (pj8) obj3, (ek1) null), 3);
                ((f13) obj4).a();
                break;
            case 2:
                bq bqVar2 = (bq) obj5;
                rr5.Y(bqVar2.b, null, null, new f81(bqVar2, (String) obj2, (String) obj, obj7, (String) obj6, (pj8) obj3, (ek1) null, (byte) 4), 3);
                ((f13) obj4).a();
                break;
            case 3:
                String str2 = (String) obj5;
                xb8 xb8Var = (xb8) obj4;
                bq bqVar3 = (bq) obj2;
                String str3 = xb8Var.b;
                String str4 = xb8Var.c;
                String str5 = xb8Var.h;
                boolean z = xb8Var.i;
                str2.getClass();
                str3.getClass();
                rr5.Y(bqVar3.b, null, null, new o50(bqVar3, new nd6("song:".concat(str2), "song", str2, str3, str4, str5, z, 0L), (oc9) obj6, (zq5) obj7, (pj8) obj3, null, (byte) 5), 3);
                ((f13) obj).a();
                break;
            case 4:
                bq bqVar4 = (bq) obj5;
                rr5.Y(bqVar4.b, null, null, new f81(bqVar4, (String) obj2, (String) obj, obj7, (String) obj6, (pj8) obj3, (ek1) null, (byte) 3), 3);
                ((f13) obj4).a();
                break;
            case 5:
                String str6 = (String) obj5;
                im1 im1Var = (im1) obj2;
                zq5 zq5Var2 = (zq5) obj7;
                bq bqVar5 = (bq) obj;
                wp7 wp7Var = (wp7) obj3;
                Context context2 = (Context) obj4;
                zq5 zq5Var3 = (zq5) obj6;
                if (!((Boolean) zq5Var2.getValue()).booleanValue()) {
                    zq5Var2.setValue(Boolean.TRUE);
                    rr5.Y(im1Var, null, null, new f81((Object) bqVar5, (Object) str6, (Object) wp7Var, (Object) context2, zq5Var2, zq5Var3, (ek1) null, (byte) 6), 3);
                    break;
                }
                break;
            case 6:
                Bitmap bitmap = (Bitmap) obj5;
                wp7 wp7Var2 = (wp7) obj4;
                h13 h13Var = (h13) obj2;
                f13 f13Var = (f13) obj;
                a86 a86Var = (a86) obj6;
                a86 a86Var2 = (a86) obj3;
                zq5 zq5Var4 = (zq5) obj7;
                if (bitmap != null) {
                    rr5.Y(wp7Var2.a.b, null, null, new f81(h13Var, f13Var, bitmap, a86Var, a86Var2, zq5Var4, (ek1) null), 3);
                    break;
                }
                break;
            case 7:
                Context context3 = (Context) obj4;
                zq5 zq5Var5 = (zq5) obj6;
                b86 b86Var2 = (b86) obj3;
                a86 a86Var3 = (a86) obj;
                ((zq5) obj7).setValue((y08) obj5);
                zq5Var5.setValue(((d18) obj2).a() ? pt9.FOCUS : pt9.LYRICS);
                b86Var2.i(0);
                a86Var3.i(1.0f);
                Toast.makeText(context3, R.string.lyrics_share_reset_done, 0).show();
                break;
            case 8:
                bq bqVar6 = (bq) obj5;
                rr5.Y(bqVar6.b, null, null, new is0(bqVar6, (pj8) obj2, (String) obj, (String) obj7, (pk6) obj6, (j06) obj3, (Context) obj4, null), 3);
                break;
            case 9:
                oh6 oh6Var = (oh6) obj2;
                f13 f13Var2 = (f13) obj;
                Context context4 = (Context) obj4;
                g9 g9Var = (g9) obj7;
                List list2 = (List) obj6;
                fc5 fc5Var = (fc5) obj3;
                ((f13) obj5).a();
                if (oh6Var == null) {
                    o42.p0(context4, g9Var, list2, fc5Var);
                    break;
                } else {
                    f13Var2.a();
                    break;
                }
            default:
                zq5 zq5Var6 = (zq5) obj7;
                zq5 zq5Var7 = (zq5) obj6;
                im1 im1Var2 = (im1) obj5;
                zq5 zq5Var8 = (zq5) obj4;
                b86 b86Var3 = (b86) obj3;
                zq5 zq5Var9 = (zq5) obj2;
                zq5 zq5Var10 = (zq5) obj;
                i1a i1aVar = (i1a) zq5Var6.getValue();
                if (i1aVar != null) {
                    byte[] bArr = i1aVar.e;
                    i1aVar.a(Arrays.copyOf(bArr, bArr.length));
                    int[] iArr = i1aVar.c;
                    int[] iArr2 = i1aVar.d;
                    System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
                    byte[] bArr2 = i1aVar.f;
                    i1aVar.e = Arrays.copyOf(bArr2, bArr2.length);
                    i1aVar.b(((cc9) zq5Var7.getValue()) == cc9.Z, 0, 0, i1aVar.a, i1aVar.b);
                    yd5.l(im1Var2, zq5Var8, b86Var3, zq5Var9, zq5Var6, zq5Var10);
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ u01(bq bqVar, f13 f13Var, String str, String str2, Object obj, Object obj2, pj8 pj8Var, byte b) {
        this.X = b;
        this.Y = bqVar;
        this.Z = f13Var;
        this.h0 = str;
        this.i0 = str2;
        this.j0 = obj;
        this.k0 = obj2;
        this.l0 = pj8Var;
    }

    public /* synthetic */ u01(c21 c21Var, Context context, rb8 rb8Var, z01 z01Var, zq5 zq5Var, b86 b86Var, zq5 zq5Var2) {
        this.X = (byte) 0;
        this.Y = c21Var;
        this.Z = context;
        this.h0 = rb8Var;
        this.i0 = z01Var;
        this.j0 = zq5Var;
        this.l0 = b86Var;
        this.k0 = zq5Var2;
    }

    public /* synthetic */ u01(f13 f13Var, oh6 oh6Var, f13 f13Var2, Context context, g9 g9Var, List list, fc5 fc5Var) {
        this.X = (byte) 9;
        this.Y = f13Var;
        this.h0 = oh6Var;
        this.i0 = f13Var2;
        this.Z = context;
        this.j0 = g9Var;
        this.k0 = list;
        this.l0 = fc5Var;
    }

    public /* synthetic */ u01(zq5 zq5Var, zq5 zq5Var2, im1 im1Var, zq5 zq5Var3, b86 b86Var, zq5 zq5Var4, zq5 zq5Var5) {
        this.X = (byte) 10;
        this.j0 = zq5Var;
        this.k0 = zq5Var2;
        this.Y = im1Var;
        this.Z = zq5Var3;
        this.l0 = b86Var;
        this.h0 = zq5Var4;
        this.i0 = zq5Var5;
    }

    public /* synthetic */ u01(y08 y08Var, d18 d18Var, Context context, zq5 zq5Var, zq5 zq5Var2, b86 b86Var, a86 a86Var) {
        this.X = (byte) 7;
        this.Y = y08Var;
        this.h0 = d18Var;
        this.Z = context;
        this.j0 = zq5Var;
        this.k0 = zq5Var2;
        this.l0 = b86Var;
        this.i0 = a86Var;
    }

    public /* synthetic */ u01(Bitmap bitmap, wp7 wp7Var, h13 h13Var, f13 f13Var, a86 a86Var, a86 a86Var2, zq5 zq5Var) {
        this.X = (byte) 6;
        this.Y = bitmap;
        this.Z = wp7Var;
        this.h0 = h13Var;
        this.i0 = f13Var;
        this.k0 = a86Var;
        this.l0 = a86Var2;
        this.j0 = zq5Var;
    }

    public /* synthetic */ u01(String str, im1 im1Var, zq5 zq5Var, bq bqVar, wp7 wp7Var, Context context, zq5 zq5Var2) {
        this.X = (byte) 5;
        this.Y = str;
        this.h0 = im1Var;
        this.j0 = zq5Var;
        this.i0 = bqVar;
        this.l0 = wp7Var;
        this.Z = context;
        this.k0 = zq5Var2;
    }

    public /* synthetic */ u01(String str, xb8 xb8Var, bq bqVar, f13 f13Var, oc9 oc9Var, zq5 zq5Var, pj8 pj8Var) {
        this.X = (byte) 3;
        this.Y = str;
        this.Z = xb8Var;
        this.h0 = bqVar;
        this.i0 = f13Var;
        this.k0 = oc9Var;
        this.j0 = zq5Var;
        this.l0 = pj8Var;
    }
}
