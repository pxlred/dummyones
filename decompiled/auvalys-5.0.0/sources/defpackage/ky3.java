package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import android.provider.Settings;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ky3 {
    public static final ArrayList a;

    static {
        List listZ = r55.Z(4294967295L, 4279308564L, 4287532691L, 4294919482L, 4294942474L, 4294956554L, 4281389400L, 4280477439L, 4278879487L, 4284374246L, 4290730738L, 4294915935L);
        ArrayList arrayList = new ArrayList(j81.r0(listZ, 10));
        Iterator it = listZ.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf((int) ((Number) it.next()).longValue()));
        }
        a = arrayList;
    }

    public static final void a(final int i, final List list, final Object obj, final Integer num, final hl3 hl3Var, boolean z, final x13 x13Var, x13 x13Var2, final h13 h13Var, lf1 lf1Var, final int i2, final int i3) {
        boolean z2;
        int i4;
        x13 x13Var3;
        int i5;
        final boolean z3;
        final x13 x13Var4;
        boolean z4;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1832545066);
        int i6 = i2 | (b33Var.e(i) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i6 |= b33Var.g(list) ? 32 : 16;
        }
        int i7 = i6 | (b33Var.g(obj) ? 256 : 128) | (b33Var.g(hl3Var) ? 16384 : 8192);
        int i8 = i3 & 32;
        if (i8 != 0) {
            i4 = i7 | 196608;
            z2 = z;
        } else {
            z2 = z;
            i4 = i7 | (b33Var.h(z2) ? 131072 : 65536);
        }
        int i9 = i4 | (b33Var.i(x13Var) ? 1048576 : 524288);
        int i10 = i3 & 128;
        if (i10 != 0) {
            i5 = i9 | 12582912;
            x13Var3 = x13Var2;
        } else {
            x13Var3 = x13Var2;
            i5 = i9 | (b33Var.i(x13Var3) ? 8388608 : 4194304);
        }
        int i11 = i5 | (b33Var.i(h13Var) ? 67108864 : 33554432);
        if (b33Var.S(i11 & 1, (38346899 & i11) != 38346898)) {
            if (i8 != 0) {
                z2 = true;
            }
            x13 x13Var5 = i10 != 0 ? null : x13Var3;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(Boolean.FALSE);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            String strI = un9.i(i, b33Var);
            int i12 = i11 >> 6;
            String str = (String) x13Var.d(obj, b33Var, Integer.valueOf((i12 & 14) | ((i11 >> 15) & 112)));
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new yh2(zq5Var, (byte) 22);
                b33Var.k0(objP2);
            }
            boolean z5 = z2;
            am7.i(strI, str, hl3Var, z5, (f13) objP2, null, null, null, 0, 0, 0L, false, null, b33Var, (i12 & 896) | 24576 | (i12 & 7168), 0, 65504);
            b33Var = b33Var;
            if (((Boolean) zq5Var.getValue()).booleanValue()) {
                b33Var.b0(-139203693);
                String strI2 = un9.i(i, b33Var);
                Object objP3 = b33Var.P();
                if (objP3 == zh0Var) {
                    objP3 = new yh2(zq5Var, (byte) 23);
                    b33Var.k0(objP3);
                }
                x13Var4 = x13Var5;
                s22.c(strI2, list, obj, x13Var, h13Var, (f13) objP3, x13Var4, b33Var, (i11 & 112) | 196608 | (i11 & 896) | ((i11 >> 9) & 7168) | ((i11 >> 12) & 57344) | ((i11 >> 3) & 3670016), 0);
                z4 = false;
            } else {
                x13Var4 = x13Var5;
                z4 = false;
                b33Var.b0(-20227060);
            }
            b33Var.q(z4);
            z3 = z5;
        } else {
            b33Var.V();
            z3 = z2;
            x13Var4 = x13Var3;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: ix3
                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    ky3.a(i, list, obj, num, hl3Var, z3, x13Var, x13Var4, h13Var, (lf1) obj2, o42.t0(i2 | 1), i3);
                    return dj9.a;
                }
            };
        }
    }

    public static final void b(String str, int i, boolean z, f13 f13Var, h13 h13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1147546110);
        int i3 = i2 | (b33Var.g(str) ? 4 : 2) | (b33Var.e(i) ? 32 : 16) | (b33Var.h(z) ? 256 : 128) | (b33Var.i(h13Var) ? 16384 : 8192);
        if (b33Var.S(i3 & 1, (i3 & 9363) != 9362)) {
            int i4 = i == 0 ? -16087809 : i;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            Object obj = objP;
            if (objP == zh0Var) {
                float[] fArr = new float[3];
                Color.colorToHSV(i4, fArr);
                b33Var.k0(fArr);
                obj = fArr;
            }
            final float[] fArr2 = (float[]) obj;
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = wl1.i(fArr2[0], b33Var);
            }
            final a86 a86Var = (a86) objP2;
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                objP3 = wl1.i(fArr2[1], b33Var);
            }
            final a86 a86Var2 = (a86) objP3;
            Object objP4 = b33Var.P();
            if (objP4 == zh0Var) {
                objP4 = wl1.i(fArr2[2], b33Var);
            }
            final a86 a86Var3 = (a86) objP4;
            final int iHSVToColor = Color.HSVToColor(new float[]{a86Var.h(), a86Var2.h(), a86Var3.h()});
            b33Var.b0(1014800388);
            jk4 jk4VarI = r55.I();
            if (z) {
                b33Var.b0(-283024732);
                String strI = un9.i(R.string.island_use_auto, b33Var);
                boolean z2 = (i3 & 57344) == 16384;
                Object objP5 = b33Var.P();
                if (z2 || objP5 == zh0Var) {
                    objP5 = new ep1(h13Var, (byte) 10);
                    b33Var.k0(objP5);
                }
                jk4VarI.add(new d22(strI, false, false, (f13) objP5, 118));
            } else {
                b33Var.b0(-183719661);
            }
            b33Var.q(false);
            String strI2 = un9.i(R.string.island_cancel, b33Var);
            Object objP6 = b33Var.P();
            if (objP6 == zh0Var) {
                objP6 = new do3((byte) 10);
                b33Var.k0(objP6);
            }
            jk4VarI.add(new d22(strI2, false, false, (f13) objP6, 126));
            String strI3 = un9.i(R.string.island_ok, b33Var);
            boolean zE = ((i3 & 57344) == 16384) | b33Var.e(iHSVToColor);
            Object objP7 = b33Var.P();
            if (zE || objP7 == zh0Var) {
                objP7 = new an3(h13Var, iHSVToColor, (byte) 1);
                b33Var.k0(objP7);
            }
            jk4VarI.add(new d22(strI3, false, false, (f13) objP7, 124));
            jk4 jk4VarA = r55.A(jk4VarI);
            b33Var.q(false);
            s22.a(str, null, jk4VarA, f13Var, null, false, rw.Y(1722182537, new x13() { // from class: cx3
                @Override // defpackage.x13
                public final Object d(Object obj2, Object obj3, Object obj4) {
                    lf1 lf1Var2 = (lf1) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((la1) obj2).getClass();
                    byte b = 1;
                    b33 b33Var2 = (b33) lf1Var2;
                    if (b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                        ys ysVar = new ys(10.0f, true, new qi0((byte) 6));
                        ys ysVar2 = new ys(10.0f, true, new qi0((byte) 6));
                        float[] fArr3 = fArr2;
                        a86 a86Var4 = a86Var;
                        a86 a86Var5 = a86Var2;
                        a86 a86Var6 = a86Var3;
                        o32.a(null, ysVar, ysVar2, null, 0, 0, rw.Y(-1571490428, new la4((Object) fArr3, (Object) a86Var4, (Object) a86Var5, (Object) a86Var6, (byte) 13), b33Var2), b33Var2, 1573296, 57);
                        il5 il5Var = il5.b;
                        de0.a(bi1.h(rr5.B(l68.h(wl1.h(il5Var, 12.0f, b33Var2, il5Var, 1.0f), 36.0f), hk7.b(12.0f)), iHSVToColor << 32, oz.z), b33Var2, 0);
                        String strI4 = un9.i(R.string.island_hue, b33Var2);
                        rb2 rb2Var = i89.b;
                        b89 b89Var = ((dh9) b33Var2.k(rb2Var)).e;
                        rb2 rb2Var2 = i89.a;
                        z69.b(strI4, rr5.j0(il5Var, 0.0f, 8.0f, 0.0f, 0.0f, 13), ((k76) b33Var2.k(rb2Var2)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var2, 48, 0, 131064);
                        float fH = a86Var4.h();
                        Object objP8 = b33Var2.P();
                        zh0 zh0Var2 = kf1.a;
                        if (objP8 == zh0Var2) {
                            objP8 = new m22(a86Var4, b);
                            b33Var2.k0(objP8);
                        }
                        rw.b(fH, (h13) objP8, null, new x31(0.0f, 360.0f), 0, false, null, 0L, 0L, 0L, b33Var2, 48, 4084);
                        z69.b(un9.i(R.string.island_saturation, b33Var2), null, ((k76) b33Var2.k(rb2Var2)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var)).e, b33Var2, 0, 0, 131066);
                        float fH2 = a86Var5.h();
                        Object objP9 = b33Var2.P();
                        if (objP9 == zh0Var2) {
                            objP9 = new m22(a86Var5, (byte) 2);
                            b33Var2.k0(objP9);
                        }
                        rw.b(fH2, (h13) objP9, null, null, 0, false, null, 0L, 0L, 0L, b33Var2, 48, 4092);
                        z69.b(un9.i(R.string.island_brightness, b33Var2), null, ((k76) b33Var2.k(rb2Var2)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var)).e, b33Var2, 0, 0, 131066);
                        float fH3 = a86Var6.h();
                        Object objP10 = b33Var2.P();
                        if (objP10 == zh0Var2) {
                            objP10 = new m22(a86Var6, (byte) 3);
                            b33Var2.k0(objP10);
                        }
                        rw.b(fH3, (h13) objP10, null, null, 0, false, null, 0L, 0L, 0L, b33Var2, 48, 4092);
                    } else {
                        b33Var2.V();
                    }
                    return dj9.a;
                }
            }, b33Var), b33Var, (i3 & 14) | 1575984, 48);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new q11(str, i, z, f13Var, h13Var, i2);
        }
    }

    public static final void c(final int i, final int i2, String str, final f13 f13Var, lf1 lf1Var, final int i3, final int i4) {
        String str2;
        int i5;
        b33 b33Var;
        final String str3;
        String strJ;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1719743751);
        int i6 = i3 | (b33Var2.e(i) ? 4 : 2) | (b33Var2.e(i2) ? 32 : 16);
        int i7 = i4 & 8;
        if (i7 != 0) {
            i5 = i6 | 3072;
            str2 = str;
        } else {
            str2 = str;
            i5 = i6 | (b33Var2.g(str2) ? 2048 : 1024);
        }
        if (b33Var2.S(i5 & 1, (i5 & 9235) != 9234)) {
            ce1 ce1VarY = null;
            String str4 = i7 != 0 ? null : str2;
            if (i2 == 0) {
                strJ = um2.h(b33Var2, 888668541, R.string.island_auto, b33Var2, false);
            } else {
                b33Var2.b0(888670108);
                b33Var2.q(false);
                strJ = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(16777215 & i2)}, 1));
            }
            String strI = un9.i(i, b33Var2);
            if (str4 != null) {
                strJ = um2.j(strJ, " · ", str4);
            }
            e86 e86Var = di3.a;
            hl3 hl3VarF = wl1.f(null, "palette");
            if (i2 == 0) {
                b33Var2.b0(1779231492);
            } else {
                b33Var2.b0(888679019);
                ce1VarY = rw.Y(1821198616, new zn3(i2, (byte) 1), b33Var2);
            }
            b33Var2.q(false);
            b33Var = b33Var2;
            am7.i(strI, strJ, hl3VarF, false, f13Var, null, ce1VarY, null, 0, 0, 0L, false, null, b33Var, 24576, 24576, 49000);
            str3 = str4;
        } else {
            b33Var = b33Var2;
            b33Var.V();
            str3 = str2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(i, i2, str3, f13Var, i3, i4) { // from class: dx3
                public final /* synthetic */ int X;
                public final /* synthetic */ int Y;
                public final /* synthetic */ String Z;
                public final /* synthetic */ f13 h0;
                public final /* synthetic */ byte i0;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.i0 = i4;
                }

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(24577);
                    ky3.c(this.X, this.Y, this.Z, this.h0, (lf1) obj, iT0, this.i0);
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r2v48 */
    public static final void d(yz7 yz7Var, lf1 lf1Var, int i) {
        int i2;
        boolean zCanDrawOverlays;
        Object obj;
        ?? r2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1348085878);
        final byte b = 2;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(yz7Var) : b33Var.i(yz7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        final byte b2 = 0;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) b33Var.k(ch.b);
            final aj0 aj0Var = y76.D(context).e;
            boolean zG = b33Var.g((qq5) m52.n((y67) aj0Var.Z, b33Var).getValue());
            Object objP = b33Var.P();
            Object obj2 = kf1.a;
            if (zG || objP == obj2) {
                objP = k02.O(aj0Var);
                b33Var.k0(objP);
            }
            ew3 ew3Var = (ew3) objP;
            Object objP2 = b33Var.P();
            if (objP2 == obj2) {
                objP2 = n62.N(null);
                b33Var.k0(objP2);
            }
            final zq5 zq5Var = (zq5) objP2;
            ew3 ew3Var2 = (ew3) zq5Var.getValue();
            final ew3 ew3Var3 = ew3Var2 == null ? ew3Var : ew3Var2;
            Object objP3 = b33Var.P();
            if (objP3 == obj2) {
                objP3 = mj7.s0(b33Var);
                b33Var.k0(objP3);
            }
            im1 im1Var = (im1) objP3;
            Object objP4 = b33Var.P();
            if (objP4 == obj2) {
                try {
                    zCanDrawOverlays = Settings.canDrawOverlays(context);
                } catch (RuntimeException unused) {
                    zCanDrawOverlays = false;
                }
                objP4 = n62.N(Boolean.valueOf(zCanDrawOverlays));
                b33Var.k0(objP4);
            }
            zq5 zq5Var2 = (zq5) objP4;
            nh4 nh4Var = nh4.ON_RESUME;
            boolean zI = b33Var.i(context);
            Object objP5 = b33Var.P();
            if (zI || objP5 == obj2) {
                objP5 = new bx3(context, zq5Var2, b2);
                b33Var.k0(objP5);
            }
            f72.d(nh4Var, null, (f13) objP5, b33Var, 6);
            Object objP6 = b33Var.P();
            if (objP6 == obj2) {
                objP6 = n62.N(null);
                b33Var.k0(objP6);
            }
            zq5 zq5Var3 = (zq5) objP6;
            Object objP7 = b33Var.P();
            if (objP7 == obj2) {
                objP7 = n62.N(Boolean.FALSE);
                b33Var.k0(objP7);
            }
            zq5 zq5Var4 = (zq5) objP7;
            ll5 ll5VarE0 = rr5.e0(st3.N(l68.c, st3.E(b33Var), false, 14), yz7Var.a.h);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarE0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, ka1VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            am7.j(Integer.valueOf(R.string.island_title), 0.0f, rw.Y(-2101458347, new gh4(ew3Var3, aj0Var, context, zq5Var2, (byte) 14), b33Var), b33Var, 384);
            am7.j(Integer.valueOf(R.string.island_group_presets), 0.0f, rw.Y(-1237352948, new t4((Object) ew3Var3, (Object) im1Var, (Object) aj0Var, (byte) 20), b33Var), b33Var, 384);
            am7.j(Integer.valueOf(R.string.island_group_preview), 0.0f, r55.e, b33Var, 384);
            k(ew3Var3, b33Var, 0);
            am7.j(Integer.valueOf(R.string.island_group_look), 0.0f, rw.Y(-1393333490, new gh4(ew3Var3, aj0Var, zq5Var, zq5Var3, (byte) 15), b33Var), b33Var, 384);
            final byte b3 = 1;
            am7.j(Integer.valueOf(R.string.island_group_pill), 0.0f, rw.Y(-1471323761, new v13() { // from class: hx3
                @Override // defpackage.v13
                public final Object l(Object obj3, Object obj4) {
                    boolean z;
                    byte b4 = b3;
                    byte b5 = 9;
                    dj9 dj9Var = dj9.a;
                    zh0 zh0Var = kf1.a;
                    zq5 zq5Var5 = zq5Var;
                    aj0 aj0Var2 = aj0Var;
                    ew3 ew3Var4 = ew3Var3;
                    byte b6 = 13;
                    switch (b4) {
                        case 0:
                            lf1 lf1Var2 = (lf1) obj3;
                            int iIntValue = ((Integer) obj4).intValue();
                            b33 b33Var2 = (b33) lf1Var2;
                            if (!b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                                b33Var2.V();
                                break;
                            } else {
                                float f = ew3Var4.K;
                                x31 x31Var = new x31(2.0f, 15.0f);
                                String strJ = un9.j(R.string.island_seconds, new Object[]{Integer.valueOf(k75.m0(f))}, b33Var2);
                                hl3 hl3VarK = l80.K(null, "timer");
                                boolean zI2 = b33Var2.i(ew3Var4);
                                Object objP8 = b33Var2.P();
                                byte b7 = 8;
                                if (zI2 || objP8 == zh0Var) {
                                    objP8 = new zx3(ew3Var4, zq5Var5, b7);
                                    b33Var2.k0(objP8);
                                }
                                h13 h13Var = (h13) objP8;
                                boolean zI3 = b33Var2.i(aj0Var2);
                                Object objP9 = b33Var2.P();
                                if (zI3 || objP9 == zh0Var) {
                                    objP9 = new wx3(aj0Var2, zq5Var5, b7);
                                    b33Var2.k0(objP9);
                                }
                                ky3.m(R.string.island_auto_close, f, x31Var, 12, strJ, null, hl3VarK, h13Var, (h13) objP9, b33Var2, 3072);
                                ay8 ay8Var = ew3Var4.L;
                                hl3 hl3VarK2 = l80.K(null, "island");
                                oe1 oe1Var = new oe1(b6);
                                boolean zI4 = b33Var2.i(aj0Var2);
                                Object objP10 = b33Var2.P();
                                if (zI4 || objP10 == zh0Var) {
                                    objP10 = new fw(aj0Var2, (byte) 7);
                                    b33Var2.k0(objP10);
                                }
                                ky3.a(R.string.island_tap, ay8.Z, ay8Var, null, hl3VarK2, false, oe1Var, null, (h13) objP10, b33Var2, 0, 160);
                                gy4 gy4Var = ew3Var4.M;
                                hl3 hl3VarK3 = l80.K(null, "drag");
                                oe1 oe1Var2 = new oe1((byte) 14);
                                boolean zI5 = b33Var2.i(aj0Var2);
                                Object objP11 = b33Var2.P();
                                if (zI5 || objP11 == zh0Var) {
                                    objP11 = new fw(aj0Var2, b7);
                                    b33Var2.k0(objP11);
                                }
                                ky3.a(R.string.island_long_press, gy4.h0, gy4Var, null, hl3VarK3, false, oe1Var2, null, (h13) objP11, b33Var2, 0, 160);
                                boolean z2 = ew3Var4.N;
                                hl3 hl3VarK4 = l80.K(null, "tune");
                                boolean zI6 = b33Var2.i(aj0Var2);
                                Object objP12 = b33Var2.P();
                                if (zI6 || objP12 == zh0Var) {
                                    objP12 = new fw(aj0Var2, (byte) 9);
                                    b33Var2.k0(objP12);
                                }
                                ky3.o(R.string.island_haptics, null, z2, null, false, hl3VarK4, (h13) objP12, b33Var2, 48, 16);
                                break;
                            }
                        case 1:
                            lf1 lf1Var3 = (lf1) obj3;
                            int iIntValue2 = ((Integer) obj4).intValue();
                            b33 b33Var3 = (b33) lf1Var3;
                            if (!b33Var3.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                b33Var3.V();
                                break;
                            } else {
                                float f2 = ew3Var4.r;
                                x31 x31Var2 = new x31(80.0f, 320.0f);
                                String strJ2 = un9.j(R.string.island_dp, new Object[]{Integer.valueOf(k75.m0(f2))}, b33Var3);
                                hl3 hl3VarK5 = l80.K(null, "fullscreen");
                                boolean zI7 = b33Var3.i(ew3Var4);
                                Object objP13 = b33Var3.P();
                                if (zI7 || objP13 == zh0Var) {
                                    objP13 = new zx3(ew3Var4, zq5Var5, b5);
                                    b33Var3.k0(objP13);
                                }
                                h13 h13Var2 = (h13) objP13;
                                boolean zI8 = b33Var3.i(aj0Var2);
                                Object objP14 = b33Var3.P();
                                byte b8 = 10;
                                if (zI8 || objP14 == zh0Var) {
                                    objP14 = new wx3(aj0Var2, zq5Var5, b8);
                                    b33Var3.k0(objP14);
                                }
                                ky3.m(R.string.island_width, f2, x31Var2, 0, strJ2, null, hl3VarK5, h13Var2, (h13) objP14, b33Var3, 3072);
                                float f3 = ew3Var4.s;
                                x31 x31Var3 = new x31(24.0f, 64.0f);
                                String strJ3 = un9.j(R.string.island_dp, new Object[]{Integer.valueOf(k75.m0(f3))}, b33Var3);
                                hl3 hl3VarK6 = l80.K(null, "tune");
                                boolean zI9 = b33Var3.i(ew3Var4);
                                Object objP15 = b33Var3.P();
                                if (zI9 || objP15 == zh0Var) {
                                    objP15 = new zx3(ew3Var4, zq5Var5, b8);
                                    b33Var3.k0(objP15);
                                }
                                h13 h13Var3 = (h13) objP15;
                                boolean zI10 = b33Var3.i(aj0Var2);
                                Object objP16 = b33Var3.P();
                                byte b9 = 11;
                                if (zI10 || objP16 == zh0Var) {
                                    objP16 = new wx3(aj0Var2, zq5Var5, b9);
                                    b33Var3.k0(objP16);
                                }
                                ky3.m(R.string.island_height, f3, x31Var3, 0, strJ3, null, hl3VarK6, h13Var3, (h13) objP16, b33Var3, 3072);
                                yo6 yo6Var = ew3Var4.t;
                                hl3 hl3VarK7 = l80.K(null, "linear_scale");
                                oe1 oe1Var3 = new oe1((byte) 17);
                                boolean zI11 = b33Var3.i(aj0Var2);
                                Object objP17 = b33Var3.P();
                                if (zI11 || objP17 == zh0Var) {
                                    objP17 = new fw(aj0Var2, (byte) 12);
                                    b33Var3.k0(objP17);
                                }
                                ky3.a(R.string.island_mode, yo6.h0, yo6Var, null, hl3VarK7, false, oe1Var3, null, (h13) objP17, b33Var3, 0, 160);
                                ld6 ld6Var = ew3Var4.u;
                                hl3 hl3VarQ = l80.Q();
                                oe1 oe1Var4 = new oe1((byte) 18);
                                boolean zI12 = b33Var3.i(aj0Var2);
                                Object objP18 = b33Var3.P();
                                if (zI12 || objP18 == zh0Var) {
                                    objP18 = new fw(aj0Var2, b6);
                                    b33Var3.k0(objP18);
                                }
                                ky3.a(R.string.island_content, ld6.l0, ld6Var, null, hl3VarQ, false, oe1Var4, null, (h13) objP18, b33Var3, 0, 160);
                                boolean z3 = ew3Var4.v;
                                hl3 hl3VarQ2 = l80.Q();
                                boolean zI13 = b33Var3.i(aj0Var2);
                                Object objP19 = b33Var3.P();
                                if (zI13 || objP19 == zh0Var) {
                                    objP19 = new fw(aj0Var2, (byte) 14);
                                    b33Var3.k0(objP19);
                                }
                                ky3.o(R.string.island_fit_camera, null, z3, null, false, hl3VarQ2, (h13) objP19, b33Var3, 48, 16);
                                float f4 = ew3Var4.w;
                                x31 x31Var4 = new x31(16.0f, 80.0f);
                                String strJ4 = un9.j(R.string.island_dp, new Object[]{Integer.valueOf(k75.m0(f4))}, b33Var3);
                                hl3 hl3VarK8 = l80.K(null, "tune");
                                boolean zI14 = b33Var3.i(ew3Var4);
                                Object objP20 = b33Var3.P();
                                if (zI14 || objP20 == zh0Var) {
                                    objP20 = new zx3(ew3Var4, zq5Var5, b9);
                                    b33Var3.k0(objP20);
                                }
                                h13 h13Var4 = (h13) objP20;
                                boolean zI15 = b33Var3.i(aj0Var2);
                                Object objP21 = b33Var3.P();
                                if (zI15 || objP21 == zh0Var) {
                                    objP21 = new wx3(aj0Var2, zq5Var5, (byte) 9);
                                    b33Var3.k0(objP21);
                                }
                                ky3.m(R.string.island_camera_gap, f4, x31Var4, 0, strJ4, null, hl3VarK8, h13Var4, (h13) objP21, b33Var3, 3072);
                                List listZ = r55.Z(lh2.X, lh2.Z, lh2.Y);
                                lh2 lh2Var = ew3Var4.x;
                                hl3 hl3VarK9 = l80.K(null, "graphic_eq");
                                oe1 oe1Var5 = new oe1((byte) 15);
                                boolean zI16 = b33Var3.i(aj0Var2);
                                Object objP22 = b33Var3.P();
                                if (zI16 || objP22 == zh0Var) {
                                    objP22 = new fw(aj0Var2, (byte) 10);
                                    b33Var3.k0(objP22);
                                }
                                ky3.a(R.string.island_eq_style, listZ, lh2Var, null, hl3VarK9, false, oe1Var5, null, (h13) objP22, b33Var3, 48, 160);
                                sg2 sg2Var = ew3Var4.y;
                                hl3 hl3VarK10 = l80.K(null, "equalizer");
                                oe1 oe1Var6 = new oe1((byte) 16);
                                boolean zI17 = b33Var3.i(aj0Var2);
                                Object objP23 = b33Var3.P();
                                if (zI17 || objP23 == zh0Var) {
                                    objP23 = new fw(aj0Var2, b9);
                                    b33Var3.k0(objP23);
                                }
                                ky3.a(R.string.island_eq_color, sg2.h0, sg2Var, null, hl3VarK10, false, oe1Var6, null, (h13) objP23, b33Var3, 0, 160);
                                break;
                            }
                        default:
                            lf1 lf1Var4 = (lf1) obj3;
                            int iIntValue3 = ((Integer) obj4).intValue();
                            b33 b33Var4 = (b33) lf1Var4;
                            if (!b33Var4.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                b33Var4.V();
                                break;
                            } else {
                                ru0 ru0Var = ew3Var4.z;
                                hl3 hl3VarK11 = l80.K(null, "grid");
                                oe1 oe1Var7 = new oe1((byte) 19);
                                oe1 oe1Var8 = new oe1((byte) 21);
                                boolean zI18 = b33Var4.i(aj0Var2);
                                Object objP24 = b33Var4.P();
                                byte b10 = 20;
                                if (zI18 || objP24 == zh0Var) {
                                    objP24 = new fw(aj0Var2, b10);
                                    b33Var4.k0(objP24);
                                }
                                ky3.a(R.string.island_layout, ru0.h0, ru0Var, null, hl3VarK11, false, oe1Var7, oe1Var8, (h13) objP24, b33Var4, 0, 32);
                                float f5 = ew3Var4.A;
                                x31 x31Var5 = new x31(240.0f, 420.0f);
                                String strJ5 = un9.j(R.string.island_dp, new Object[]{Integer.valueOf(k75.m0(f5))}, b33Var4);
                                hl3 hl3VarK12 = l80.K(null, "fullscreen");
                                boolean zI19 = b33Var4.i(ew3Var4);
                                Object objP25 = b33Var4.P();
                                if (zI19 || objP25 == zh0Var) {
                                    objP25 = new zx3(ew3Var4, zq5Var5, b6);
                                    b33Var4.k0(objP25);
                                }
                                h13 h13Var5 = (h13) objP25;
                                boolean zI20 = b33Var4.i(aj0Var2);
                                Object objP26 = b33Var4.P();
                                if (zI20 || objP26 == zh0Var) {
                                    objP26 = new wx3(aj0Var2, zq5Var5, b6);
                                    b33Var4.k0(objP26);
                                }
                                ky3.m(R.string.island_card_width, f5, x31Var5, 0, strJ5, null, hl3VarK12, h13Var5, (h13) objP26, b33Var4, 3072);
                                Integer num = null;
                                boolean z4 = ew3Var4.B;
                                hl3 hl3VarK13 = l80.K(null, "crop");
                                boolean zI21 = b33Var4.i(aj0Var2) | b33Var4.i(ew3Var4);
                                Object objP27 = b33Var4.P();
                                if (zI21 || objP27 == zh0Var) {
                                    objP27 = new jr2(ew3Var4, aj0Var2, (byte) 24);
                                    b33Var4.k0(objP27);
                                }
                                ky3.o(R.string.island_same_roundness, null, z4, null, false, hl3VarK13, (h13) objP27, b33Var4, 48, 16);
                                if (ew3Var4.B) {
                                    z = false;
                                    b33Var4.b0(-1894629646);
                                } else {
                                    b33Var4.b0(1462896779);
                                    float f6 = ew3Var4.C;
                                    x31 x31Var6 = new x31(0.0f, 100.0f);
                                    String strO = fo0.o(k75.m0(f6), "%");
                                    hl3 hl3VarK14 = l80.K(null, "crop");
                                    boolean zI22 = b33Var4.i(ew3Var4);
                                    Object objP28 = b33Var4.P();
                                    if (zI22 || objP28 == zh0Var) {
                                        objP28 = new zx3(ew3Var4, zq5Var5, (byte) 14);
                                        b33Var4.k0(objP28);
                                    }
                                    h13 h13Var6 = (h13) objP28;
                                    boolean zI23 = b33Var4.i(aj0Var2);
                                    Object objP29 = b33Var4.P();
                                    if (zI23 || objP29 == zh0Var) {
                                        objP29 = new wx3(aj0Var2, zq5Var5, (byte) 14);
                                        b33Var4.k0(objP29);
                                    }
                                    ky3.m(R.string.island_card_roundness, f6, x31Var6, 0, strO, null, hl3VarK14, h13Var6, (h13) objP29, b33Var4, 3072);
                                    num = null;
                                    z = false;
                                }
                                b33Var4.q(z);
                                float f7 = ew3Var4.D;
                                x31 x31Var7 = new x31(70.0f, 140.0f);
                                String strO2 = fo0.o(k75.m0(f7), "%");
                                hl3 hl3VarK15 = l80.K(null, "album");
                                boolean zI24 = b33Var4.i(ew3Var4);
                                Object objP30 = b33Var4.P();
                                if (zI24 || objP30 == zh0Var) {
                                    objP30 = new zx3(ew3Var4, zq5Var5, (byte) 15);
                                    b33Var4.k0(objP30);
                                }
                                h13 h13Var7 = (h13) objP30;
                                boolean zI25 = b33Var4.i(aj0Var2);
                                Object objP31 = b33Var4.P();
                                if (zI25 || objP31 == zh0Var) {
                                    objP31 = new wx3(aj0Var2, zq5Var5, (byte) 15);
                                    b33Var4.k0(objP31);
                                }
                                Integer num2 = num;
                                ky3.m(R.string.island_cover_size, f7, x31Var7, 0, strO2, num2, hl3VarK15, h13Var7, (h13) objP31, b33Var4, 3072);
                                float f8 = ew3Var4.E;
                                x31 x31Var8 = new x31(70.0f, 140.0f);
                                String strO3 = fo0.o(k75.m0(f8), "%");
                                hl3 hl3VarQ3 = l80.Q();
                                boolean zI26 = b33Var4.i(ew3Var4);
                                Object objP32 = b33Var4.P();
                                if (zI26 || objP32 == zh0Var) {
                                    objP32 = new zx3(ew3Var4, zq5Var5, (byte) 12);
                                    b33Var4.k0(objP32);
                                }
                                h13 h13Var8 = (h13) objP32;
                                boolean zI27 = b33Var4.i(aj0Var2);
                                Object objP33 = b33Var4.P();
                                if (zI27 || objP33 == zh0Var) {
                                    objP33 = new wx3(aj0Var2, zq5Var5, (byte) 12);
                                    b33Var4.k0(objP33);
                                }
                                ky3.m(R.string.island_text_size, f8, x31Var8, 0, strO3, num2, hl3VarQ3, h13Var8, (h13) objP33, b33Var4, 3072);
                                boolean z5 = ew3Var4.F;
                                hl3 hl3VarK16 = l80.K(tq1.r, "music");
                                boolean zI28 = b33Var4.i(aj0Var2);
                                Object objP34 = b33Var4.P();
                                if (zI28 || objP34 == zh0Var) {
                                    objP34 = new fw(aj0Var2, (byte) 15);
                                    b33Var4.k0(objP34);
                                }
                                ky3.o(R.string.island_show_artist, null, z5, num2, false, hl3VarK16, (h13) objP34, b33Var4, 48, 16);
                                String strI = un9.i(R.string.island_show_progress_sub, b33Var4);
                                boolean z6 = ew3Var4.G;
                                ru0 ru0Var2 = ru0.X;
                                boolean z7 = z6 && ru0Var == ru0Var2;
                                boolean z8 = ru0Var == ru0Var2;
                                hl3 hl3VarK17 = l80.K(null, "linear_scale");
                                boolean zI29 = b33Var4.i(aj0Var2);
                                Object objP35 = b33Var4.P();
                                if (zI29 || objP35 == zh0Var) {
                                    objP35 = new fw(aj0Var2, (byte) 16);
                                    b33Var4.k0(objP35);
                                }
                                ky3.o(R.string.island_show_progress, strI, z7, num2, z8, hl3VarK17, (h13) objP35, b33Var4, 0, 0);
                                boolean z9 = ew3Var4.H;
                                hl3 hl3VarQ4 = l80.Q();
                                boolean zI30 = b33Var4.i(aj0Var2);
                                Object objP36 = b33Var4.P();
                                if (zI30 || objP36 == zh0Var) {
                                    objP36 = new fw(aj0Var2, (byte) 17);
                                    b33Var4.k0(objP36);
                                }
                                ky3.o(R.string.island_show_lyrics, null, z9, num2, false, hl3VarQ4, (h13) objP36, b33Var4, 48, 16);
                                boolean z10 = ew3Var4.I;
                                hl3 hl3VarU = l80.U();
                                boolean zI31 = b33Var4.i(aj0Var2);
                                Object objP37 = b33Var4.P();
                                if (zI31 || objP37 == zh0Var) {
                                    objP37 = new fw(aj0Var2, (byte) 18);
                                    b33Var4.k0(objP37);
                                }
                                ky3.o(R.string.island_show_buttons, null, z10, num2, false, hl3VarU, (h13) objP37, b33Var4, 48, 16);
                                gh0 gh0Var = ew3Var4.J;
                                hl3 hl3VarK18 = l80.K(null, "skip_next");
                                boolean z11 = ew3Var4.I;
                                oe1 oe1Var9 = new oe1(b10);
                                boolean zI32 = b33Var4.i(aj0Var2);
                                Object objP38 = b33Var4.P();
                                if (zI32 || objP38 == zh0Var) {
                                    objP38 = new fw(aj0Var2, (byte) 19);
                                    b33Var4.k0(objP38);
                                }
                                ky3.a(R.string.island_button_style, gh0.h0, gh0Var, num2, hl3VarK18, z11, oe1Var9, null, (h13) objP38, b33Var4, 0, 128);
                                break;
                            }
                    }
                    return dj9Var;
                }
            }, b33Var), b33Var, 384);
            am7.j(Integer.valueOf(R.string.island_group_card), 0.0f, rw.Y(-1549314032, new v13() { // from class: hx3
                @Override // defpackage.v13
                public final Object l(Object obj3, Object obj4) {
                    boolean z;
                    byte b4 = b;
                    byte b5 = 9;
                    dj9 dj9Var = dj9.a;
                    zh0 zh0Var = kf1.a;
                    zq5 zq5Var5 = zq5Var;
                    aj0 aj0Var2 = aj0Var;
                    ew3 ew3Var4 = ew3Var3;
                    byte b6 = 13;
                    switch (b4) {
                        case 0:
                            lf1 lf1Var2 = (lf1) obj3;
                            int iIntValue = ((Integer) obj4).intValue();
                            b33 b33Var2 = (b33) lf1Var2;
                            if (!b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                                b33Var2.V();
                                break;
                            } else {
                                float f = ew3Var4.K;
                                x31 x31Var = new x31(2.0f, 15.0f);
                                String strJ = un9.j(R.string.island_seconds, new Object[]{Integer.valueOf(k75.m0(f))}, b33Var2);
                                hl3 hl3VarK = l80.K(null, "timer");
                                boolean zI2 = b33Var2.i(ew3Var4);
                                Object objP8 = b33Var2.P();
                                byte b7 = 8;
                                if (zI2 || objP8 == zh0Var) {
                                    objP8 = new zx3(ew3Var4, zq5Var5, b7);
                                    b33Var2.k0(objP8);
                                }
                                h13 h13Var = (h13) objP8;
                                boolean zI3 = b33Var2.i(aj0Var2);
                                Object objP9 = b33Var2.P();
                                if (zI3 || objP9 == zh0Var) {
                                    objP9 = new wx3(aj0Var2, zq5Var5, b7);
                                    b33Var2.k0(objP9);
                                }
                                ky3.m(R.string.island_auto_close, f, x31Var, 12, strJ, null, hl3VarK, h13Var, (h13) objP9, b33Var2, 3072);
                                ay8 ay8Var = ew3Var4.L;
                                hl3 hl3VarK2 = l80.K(null, "island");
                                oe1 oe1Var = new oe1(b6);
                                boolean zI4 = b33Var2.i(aj0Var2);
                                Object objP10 = b33Var2.P();
                                if (zI4 || objP10 == zh0Var) {
                                    objP10 = new fw(aj0Var2, (byte) 7);
                                    b33Var2.k0(objP10);
                                }
                                ky3.a(R.string.island_tap, ay8.Z, ay8Var, null, hl3VarK2, false, oe1Var, null, (h13) objP10, b33Var2, 0, 160);
                                gy4 gy4Var = ew3Var4.M;
                                hl3 hl3VarK3 = l80.K(null, "drag");
                                oe1 oe1Var2 = new oe1((byte) 14);
                                boolean zI5 = b33Var2.i(aj0Var2);
                                Object objP11 = b33Var2.P();
                                if (zI5 || objP11 == zh0Var) {
                                    objP11 = new fw(aj0Var2, b7);
                                    b33Var2.k0(objP11);
                                }
                                ky3.a(R.string.island_long_press, gy4.h0, gy4Var, null, hl3VarK3, false, oe1Var2, null, (h13) objP11, b33Var2, 0, 160);
                                boolean z2 = ew3Var4.N;
                                hl3 hl3VarK4 = l80.K(null, "tune");
                                boolean zI6 = b33Var2.i(aj0Var2);
                                Object objP12 = b33Var2.P();
                                if (zI6 || objP12 == zh0Var) {
                                    objP12 = new fw(aj0Var2, (byte) 9);
                                    b33Var2.k0(objP12);
                                }
                                ky3.o(R.string.island_haptics, null, z2, null, false, hl3VarK4, (h13) objP12, b33Var2, 48, 16);
                                break;
                            }
                        case 1:
                            lf1 lf1Var3 = (lf1) obj3;
                            int iIntValue2 = ((Integer) obj4).intValue();
                            b33 b33Var3 = (b33) lf1Var3;
                            if (!b33Var3.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                b33Var3.V();
                                break;
                            } else {
                                float f2 = ew3Var4.r;
                                x31 x31Var2 = new x31(80.0f, 320.0f);
                                String strJ2 = un9.j(R.string.island_dp, new Object[]{Integer.valueOf(k75.m0(f2))}, b33Var3);
                                hl3 hl3VarK5 = l80.K(null, "fullscreen");
                                boolean zI7 = b33Var3.i(ew3Var4);
                                Object objP13 = b33Var3.P();
                                if (zI7 || objP13 == zh0Var) {
                                    objP13 = new zx3(ew3Var4, zq5Var5, b5);
                                    b33Var3.k0(objP13);
                                }
                                h13 h13Var2 = (h13) objP13;
                                boolean zI8 = b33Var3.i(aj0Var2);
                                Object objP14 = b33Var3.P();
                                byte b8 = 10;
                                if (zI8 || objP14 == zh0Var) {
                                    objP14 = new wx3(aj0Var2, zq5Var5, b8);
                                    b33Var3.k0(objP14);
                                }
                                ky3.m(R.string.island_width, f2, x31Var2, 0, strJ2, null, hl3VarK5, h13Var2, (h13) objP14, b33Var3, 3072);
                                float f3 = ew3Var4.s;
                                x31 x31Var3 = new x31(24.0f, 64.0f);
                                String strJ3 = un9.j(R.string.island_dp, new Object[]{Integer.valueOf(k75.m0(f3))}, b33Var3);
                                hl3 hl3VarK6 = l80.K(null, "tune");
                                boolean zI9 = b33Var3.i(ew3Var4);
                                Object objP15 = b33Var3.P();
                                if (zI9 || objP15 == zh0Var) {
                                    objP15 = new zx3(ew3Var4, zq5Var5, b8);
                                    b33Var3.k0(objP15);
                                }
                                h13 h13Var3 = (h13) objP15;
                                boolean zI10 = b33Var3.i(aj0Var2);
                                Object objP16 = b33Var3.P();
                                byte b9 = 11;
                                if (zI10 || objP16 == zh0Var) {
                                    objP16 = new wx3(aj0Var2, zq5Var5, b9);
                                    b33Var3.k0(objP16);
                                }
                                ky3.m(R.string.island_height, f3, x31Var3, 0, strJ3, null, hl3VarK6, h13Var3, (h13) objP16, b33Var3, 3072);
                                yo6 yo6Var = ew3Var4.t;
                                hl3 hl3VarK7 = l80.K(null, "linear_scale");
                                oe1 oe1Var3 = new oe1((byte) 17);
                                boolean zI11 = b33Var3.i(aj0Var2);
                                Object objP17 = b33Var3.P();
                                if (zI11 || objP17 == zh0Var) {
                                    objP17 = new fw(aj0Var2, (byte) 12);
                                    b33Var3.k0(objP17);
                                }
                                ky3.a(R.string.island_mode, yo6.h0, yo6Var, null, hl3VarK7, false, oe1Var3, null, (h13) objP17, b33Var3, 0, 160);
                                ld6 ld6Var = ew3Var4.u;
                                hl3 hl3VarQ = l80.Q();
                                oe1 oe1Var4 = new oe1((byte) 18);
                                boolean zI12 = b33Var3.i(aj0Var2);
                                Object objP18 = b33Var3.P();
                                if (zI12 || objP18 == zh0Var) {
                                    objP18 = new fw(aj0Var2, b6);
                                    b33Var3.k0(objP18);
                                }
                                ky3.a(R.string.island_content, ld6.l0, ld6Var, null, hl3VarQ, false, oe1Var4, null, (h13) objP18, b33Var3, 0, 160);
                                boolean z3 = ew3Var4.v;
                                hl3 hl3VarQ2 = l80.Q();
                                boolean zI13 = b33Var3.i(aj0Var2);
                                Object objP19 = b33Var3.P();
                                if (zI13 || objP19 == zh0Var) {
                                    objP19 = new fw(aj0Var2, (byte) 14);
                                    b33Var3.k0(objP19);
                                }
                                ky3.o(R.string.island_fit_camera, null, z3, null, false, hl3VarQ2, (h13) objP19, b33Var3, 48, 16);
                                float f4 = ew3Var4.w;
                                x31 x31Var4 = new x31(16.0f, 80.0f);
                                String strJ4 = un9.j(R.string.island_dp, new Object[]{Integer.valueOf(k75.m0(f4))}, b33Var3);
                                hl3 hl3VarK8 = l80.K(null, "tune");
                                boolean zI14 = b33Var3.i(ew3Var4);
                                Object objP20 = b33Var3.P();
                                if (zI14 || objP20 == zh0Var) {
                                    objP20 = new zx3(ew3Var4, zq5Var5, b9);
                                    b33Var3.k0(objP20);
                                }
                                h13 h13Var4 = (h13) objP20;
                                boolean zI15 = b33Var3.i(aj0Var2);
                                Object objP21 = b33Var3.P();
                                if (zI15 || objP21 == zh0Var) {
                                    objP21 = new wx3(aj0Var2, zq5Var5, (byte) 9);
                                    b33Var3.k0(objP21);
                                }
                                ky3.m(R.string.island_camera_gap, f4, x31Var4, 0, strJ4, null, hl3VarK8, h13Var4, (h13) objP21, b33Var3, 3072);
                                List listZ = r55.Z(lh2.X, lh2.Z, lh2.Y);
                                lh2 lh2Var = ew3Var4.x;
                                hl3 hl3VarK9 = l80.K(null, "graphic_eq");
                                oe1 oe1Var5 = new oe1((byte) 15);
                                boolean zI16 = b33Var3.i(aj0Var2);
                                Object objP22 = b33Var3.P();
                                if (zI16 || objP22 == zh0Var) {
                                    objP22 = new fw(aj0Var2, (byte) 10);
                                    b33Var3.k0(objP22);
                                }
                                ky3.a(R.string.island_eq_style, listZ, lh2Var, null, hl3VarK9, false, oe1Var5, null, (h13) objP22, b33Var3, 48, 160);
                                sg2 sg2Var = ew3Var4.y;
                                hl3 hl3VarK10 = l80.K(null, "equalizer");
                                oe1 oe1Var6 = new oe1((byte) 16);
                                boolean zI17 = b33Var3.i(aj0Var2);
                                Object objP23 = b33Var3.P();
                                if (zI17 || objP23 == zh0Var) {
                                    objP23 = new fw(aj0Var2, b9);
                                    b33Var3.k0(objP23);
                                }
                                ky3.a(R.string.island_eq_color, sg2.h0, sg2Var, null, hl3VarK10, false, oe1Var6, null, (h13) objP23, b33Var3, 0, 160);
                                break;
                            }
                        default:
                            lf1 lf1Var4 = (lf1) obj3;
                            int iIntValue3 = ((Integer) obj4).intValue();
                            b33 b33Var4 = (b33) lf1Var4;
                            if (!b33Var4.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                b33Var4.V();
                                break;
                            } else {
                                ru0 ru0Var = ew3Var4.z;
                                hl3 hl3VarK11 = l80.K(null, "grid");
                                oe1 oe1Var7 = new oe1((byte) 19);
                                oe1 oe1Var8 = new oe1((byte) 21);
                                boolean zI18 = b33Var4.i(aj0Var2);
                                Object objP24 = b33Var4.P();
                                byte b10 = 20;
                                if (zI18 || objP24 == zh0Var) {
                                    objP24 = new fw(aj0Var2, b10);
                                    b33Var4.k0(objP24);
                                }
                                ky3.a(R.string.island_layout, ru0.h0, ru0Var, null, hl3VarK11, false, oe1Var7, oe1Var8, (h13) objP24, b33Var4, 0, 32);
                                float f5 = ew3Var4.A;
                                x31 x31Var5 = new x31(240.0f, 420.0f);
                                String strJ5 = un9.j(R.string.island_dp, new Object[]{Integer.valueOf(k75.m0(f5))}, b33Var4);
                                hl3 hl3VarK12 = l80.K(null, "fullscreen");
                                boolean zI19 = b33Var4.i(ew3Var4);
                                Object objP25 = b33Var4.P();
                                if (zI19 || objP25 == zh0Var) {
                                    objP25 = new zx3(ew3Var4, zq5Var5, b6);
                                    b33Var4.k0(objP25);
                                }
                                h13 h13Var5 = (h13) objP25;
                                boolean zI20 = b33Var4.i(aj0Var2);
                                Object objP26 = b33Var4.P();
                                if (zI20 || objP26 == zh0Var) {
                                    objP26 = new wx3(aj0Var2, zq5Var5, b6);
                                    b33Var4.k0(objP26);
                                }
                                ky3.m(R.string.island_card_width, f5, x31Var5, 0, strJ5, null, hl3VarK12, h13Var5, (h13) objP26, b33Var4, 3072);
                                Integer num = null;
                                boolean z4 = ew3Var4.B;
                                hl3 hl3VarK13 = l80.K(null, "crop");
                                boolean zI21 = b33Var4.i(aj0Var2) | b33Var4.i(ew3Var4);
                                Object objP27 = b33Var4.P();
                                if (zI21 || objP27 == zh0Var) {
                                    objP27 = new jr2(ew3Var4, aj0Var2, (byte) 24);
                                    b33Var4.k0(objP27);
                                }
                                ky3.o(R.string.island_same_roundness, null, z4, null, false, hl3VarK13, (h13) objP27, b33Var4, 48, 16);
                                if (ew3Var4.B) {
                                    z = false;
                                    b33Var4.b0(-1894629646);
                                } else {
                                    b33Var4.b0(1462896779);
                                    float f6 = ew3Var4.C;
                                    x31 x31Var6 = new x31(0.0f, 100.0f);
                                    String strO = fo0.o(k75.m0(f6), "%");
                                    hl3 hl3VarK14 = l80.K(null, "crop");
                                    boolean zI22 = b33Var4.i(ew3Var4);
                                    Object objP28 = b33Var4.P();
                                    if (zI22 || objP28 == zh0Var) {
                                        objP28 = new zx3(ew3Var4, zq5Var5, (byte) 14);
                                        b33Var4.k0(objP28);
                                    }
                                    h13 h13Var6 = (h13) objP28;
                                    boolean zI23 = b33Var4.i(aj0Var2);
                                    Object objP29 = b33Var4.P();
                                    if (zI23 || objP29 == zh0Var) {
                                        objP29 = new wx3(aj0Var2, zq5Var5, (byte) 14);
                                        b33Var4.k0(objP29);
                                    }
                                    ky3.m(R.string.island_card_roundness, f6, x31Var6, 0, strO, null, hl3VarK14, h13Var6, (h13) objP29, b33Var4, 3072);
                                    num = null;
                                    z = false;
                                }
                                b33Var4.q(z);
                                float f7 = ew3Var4.D;
                                x31 x31Var7 = new x31(70.0f, 140.0f);
                                String strO2 = fo0.o(k75.m0(f7), "%");
                                hl3 hl3VarK15 = l80.K(null, "album");
                                boolean zI24 = b33Var4.i(ew3Var4);
                                Object objP30 = b33Var4.P();
                                if (zI24 || objP30 == zh0Var) {
                                    objP30 = new zx3(ew3Var4, zq5Var5, (byte) 15);
                                    b33Var4.k0(objP30);
                                }
                                h13 h13Var7 = (h13) objP30;
                                boolean zI25 = b33Var4.i(aj0Var2);
                                Object objP31 = b33Var4.P();
                                if (zI25 || objP31 == zh0Var) {
                                    objP31 = new wx3(aj0Var2, zq5Var5, (byte) 15);
                                    b33Var4.k0(objP31);
                                }
                                Integer num2 = num;
                                ky3.m(R.string.island_cover_size, f7, x31Var7, 0, strO2, num2, hl3VarK15, h13Var7, (h13) objP31, b33Var4, 3072);
                                float f8 = ew3Var4.E;
                                x31 x31Var8 = new x31(70.0f, 140.0f);
                                String strO3 = fo0.o(k75.m0(f8), "%");
                                hl3 hl3VarQ3 = l80.Q();
                                boolean zI26 = b33Var4.i(ew3Var4);
                                Object objP32 = b33Var4.P();
                                if (zI26 || objP32 == zh0Var) {
                                    objP32 = new zx3(ew3Var4, zq5Var5, (byte) 12);
                                    b33Var4.k0(objP32);
                                }
                                h13 h13Var8 = (h13) objP32;
                                boolean zI27 = b33Var4.i(aj0Var2);
                                Object objP33 = b33Var4.P();
                                if (zI27 || objP33 == zh0Var) {
                                    objP33 = new wx3(aj0Var2, zq5Var5, (byte) 12);
                                    b33Var4.k0(objP33);
                                }
                                ky3.m(R.string.island_text_size, f8, x31Var8, 0, strO3, num2, hl3VarQ3, h13Var8, (h13) objP33, b33Var4, 3072);
                                boolean z5 = ew3Var4.F;
                                hl3 hl3VarK16 = l80.K(tq1.r, "music");
                                boolean zI28 = b33Var4.i(aj0Var2);
                                Object objP34 = b33Var4.P();
                                if (zI28 || objP34 == zh0Var) {
                                    objP34 = new fw(aj0Var2, (byte) 15);
                                    b33Var4.k0(objP34);
                                }
                                ky3.o(R.string.island_show_artist, null, z5, num2, false, hl3VarK16, (h13) objP34, b33Var4, 48, 16);
                                String strI = un9.i(R.string.island_show_progress_sub, b33Var4);
                                boolean z6 = ew3Var4.G;
                                ru0 ru0Var2 = ru0.X;
                                boolean z7 = z6 && ru0Var == ru0Var2;
                                boolean z8 = ru0Var == ru0Var2;
                                hl3 hl3VarK17 = l80.K(null, "linear_scale");
                                boolean zI29 = b33Var4.i(aj0Var2);
                                Object objP35 = b33Var4.P();
                                if (zI29 || objP35 == zh0Var) {
                                    objP35 = new fw(aj0Var2, (byte) 16);
                                    b33Var4.k0(objP35);
                                }
                                ky3.o(R.string.island_show_progress, strI, z7, num2, z8, hl3VarK17, (h13) objP35, b33Var4, 0, 0);
                                boolean z9 = ew3Var4.H;
                                hl3 hl3VarQ4 = l80.Q();
                                boolean zI30 = b33Var4.i(aj0Var2);
                                Object objP36 = b33Var4.P();
                                if (zI30 || objP36 == zh0Var) {
                                    objP36 = new fw(aj0Var2, (byte) 17);
                                    b33Var4.k0(objP36);
                                }
                                ky3.o(R.string.island_show_lyrics, null, z9, num2, false, hl3VarQ4, (h13) objP36, b33Var4, 48, 16);
                                boolean z10 = ew3Var4.I;
                                hl3 hl3VarU = l80.U();
                                boolean zI31 = b33Var4.i(aj0Var2);
                                Object objP37 = b33Var4.P();
                                if (zI31 || objP37 == zh0Var) {
                                    objP37 = new fw(aj0Var2, (byte) 18);
                                    b33Var4.k0(objP37);
                                }
                                ky3.o(R.string.island_show_buttons, null, z10, num2, false, hl3VarU, (h13) objP37, b33Var4, 48, 16);
                                gh0 gh0Var = ew3Var4.J;
                                hl3 hl3VarK18 = l80.K(null, "skip_next");
                                boolean z11 = ew3Var4.I;
                                oe1 oe1Var9 = new oe1(b10);
                                boolean zI32 = b33Var4.i(aj0Var2);
                                Object objP38 = b33Var4.P();
                                if (zI32 || objP38 == zh0Var) {
                                    objP38 = new fw(aj0Var2, (byte) 19);
                                    b33Var4.k0(objP38);
                                }
                                ky3.a(R.string.island_button_style, gh0.h0, gh0Var, num2, hl3VarK18, z11, oe1Var9, null, (h13) objP38, b33Var4, 0, 128);
                                break;
                            }
                    }
                    return dj9Var;
                }
            }, b33Var), b33Var, 384);
            am7.j(Integer.valueOf(R.string.island_group_behaviour), 0.0f, rw.Y(-1627304303, new v13() { // from class: hx3
                @Override // defpackage.v13
                public final Object l(Object obj3, Object obj4) {
                    boolean z;
                    byte b4 = b2;
                    byte b5 = 9;
                    dj9 dj9Var = dj9.a;
                    zh0 zh0Var = kf1.a;
                    zq5 zq5Var5 = zq5Var;
                    aj0 aj0Var2 = aj0Var;
                    ew3 ew3Var4 = ew3Var3;
                    byte b6 = 13;
                    switch (b4) {
                        case 0:
                            lf1 lf1Var2 = (lf1) obj3;
                            int iIntValue = ((Integer) obj4).intValue();
                            b33 b33Var2 = (b33) lf1Var2;
                            if (!b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                                b33Var2.V();
                                break;
                            } else {
                                float f = ew3Var4.K;
                                x31 x31Var = new x31(2.0f, 15.0f);
                                String strJ = un9.j(R.string.island_seconds, new Object[]{Integer.valueOf(k75.m0(f))}, b33Var2);
                                hl3 hl3VarK = l80.K(null, "timer");
                                boolean zI2 = b33Var2.i(ew3Var4);
                                Object objP8 = b33Var2.P();
                                byte b7 = 8;
                                if (zI2 || objP8 == zh0Var) {
                                    objP8 = new zx3(ew3Var4, zq5Var5, b7);
                                    b33Var2.k0(objP8);
                                }
                                h13 h13Var = (h13) objP8;
                                boolean zI3 = b33Var2.i(aj0Var2);
                                Object objP9 = b33Var2.P();
                                if (zI3 || objP9 == zh0Var) {
                                    objP9 = new wx3(aj0Var2, zq5Var5, b7);
                                    b33Var2.k0(objP9);
                                }
                                ky3.m(R.string.island_auto_close, f, x31Var, 12, strJ, null, hl3VarK, h13Var, (h13) objP9, b33Var2, 3072);
                                ay8 ay8Var = ew3Var4.L;
                                hl3 hl3VarK2 = l80.K(null, "island");
                                oe1 oe1Var = new oe1(b6);
                                boolean zI4 = b33Var2.i(aj0Var2);
                                Object objP10 = b33Var2.P();
                                if (zI4 || objP10 == zh0Var) {
                                    objP10 = new fw(aj0Var2, (byte) 7);
                                    b33Var2.k0(objP10);
                                }
                                ky3.a(R.string.island_tap, ay8.Z, ay8Var, null, hl3VarK2, false, oe1Var, null, (h13) objP10, b33Var2, 0, 160);
                                gy4 gy4Var = ew3Var4.M;
                                hl3 hl3VarK3 = l80.K(null, "drag");
                                oe1 oe1Var2 = new oe1((byte) 14);
                                boolean zI5 = b33Var2.i(aj0Var2);
                                Object objP11 = b33Var2.P();
                                if (zI5 || objP11 == zh0Var) {
                                    objP11 = new fw(aj0Var2, b7);
                                    b33Var2.k0(objP11);
                                }
                                ky3.a(R.string.island_long_press, gy4.h0, gy4Var, null, hl3VarK3, false, oe1Var2, null, (h13) objP11, b33Var2, 0, 160);
                                boolean z2 = ew3Var4.N;
                                hl3 hl3VarK4 = l80.K(null, "tune");
                                boolean zI6 = b33Var2.i(aj0Var2);
                                Object objP12 = b33Var2.P();
                                if (zI6 || objP12 == zh0Var) {
                                    objP12 = new fw(aj0Var2, (byte) 9);
                                    b33Var2.k0(objP12);
                                }
                                ky3.o(R.string.island_haptics, null, z2, null, false, hl3VarK4, (h13) objP12, b33Var2, 48, 16);
                                break;
                            }
                        case 1:
                            lf1 lf1Var3 = (lf1) obj3;
                            int iIntValue2 = ((Integer) obj4).intValue();
                            b33 b33Var3 = (b33) lf1Var3;
                            if (!b33Var3.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                b33Var3.V();
                                break;
                            } else {
                                float f2 = ew3Var4.r;
                                x31 x31Var2 = new x31(80.0f, 320.0f);
                                String strJ2 = un9.j(R.string.island_dp, new Object[]{Integer.valueOf(k75.m0(f2))}, b33Var3);
                                hl3 hl3VarK5 = l80.K(null, "fullscreen");
                                boolean zI7 = b33Var3.i(ew3Var4);
                                Object objP13 = b33Var3.P();
                                if (zI7 || objP13 == zh0Var) {
                                    objP13 = new zx3(ew3Var4, zq5Var5, b5);
                                    b33Var3.k0(objP13);
                                }
                                h13 h13Var2 = (h13) objP13;
                                boolean zI8 = b33Var3.i(aj0Var2);
                                Object objP14 = b33Var3.P();
                                byte b8 = 10;
                                if (zI8 || objP14 == zh0Var) {
                                    objP14 = new wx3(aj0Var2, zq5Var5, b8);
                                    b33Var3.k0(objP14);
                                }
                                ky3.m(R.string.island_width, f2, x31Var2, 0, strJ2, null, hl3VarK5, h13Var2, (h13) objP14, b33Var3, 3072);
                                float f3 = ew3Var4.s;
                                x31 x31Var3 = new x31(24.0f, 64.0f);
                                String strJ3 = un9.j(R.string.island_dp, new Object[]{Integer.valueOf(k75.m0(f3))}, b33Var3);
                                hl3 hl3VarK6 = l80.K(null, "tune");
                                boolean zI9 = b33Var3.i(ew3Var4);
                                Object objP15 = b33Var3.P();
                                if (zI9 || objP15 == zh0Var) {
                                    objP15 = new zx3(ew3Var4, zq5Var5, b8);
                                    b33Var3.k0(objP15);
                                }
                                h13 h13Var3 = (h13) objP15;
                                boolean zI10 = b33Var3.i(aj0Var2);
                                Object objP16 = b33Var3.P();
                                byte b9 = 11;
                                if (zI10 || objP16 == zh0Var) {
                                    objP16 = new wx3(aj0Var2, zq5Var5, b9);
                                    b33Var3.k0(objP16);
                                }
                                ky3.m(R.string.island_height, f3, x31Var3, 0, strJ3, null, hl3VarK6, h13Var3, (h13) objP16, b33Var3, 3072);
                                yo6 yo6Var = ew3Var4.t;
                                hl3 hl3VarK7 = l80.K(null, "linear_scale");
                                oe1 oe1Var3 = new oe1((byte) 17);
                                boolean zI11 = b33Var3.i(aj0Var2);
                                Object objP17 = b33Var3.P();
                                if (zI11 || objP17 == zh0Var) {
                                    objP17 = new fw(aj0Var2, (byte) 12);
                                    b33Var3.k0(objP17);
                                }
                                ky3.a(R.string.island_mode, yo6.h0, yo6Var, null, hl3VarK7, false, oe1Var3, null, (h13) objP17, b33Var3, 0, 160);
                                ld6 ld6Var = ew3Var4.u;
                                hl3 hl3VarQ = l80.Q();
                                oe1 oe1Var4 = new oe1((byte) 18);
                                boolean zI12 = b33Var3.i(aj0Var2);
                                Object objP18 = b33Var3.P();
                                if (zI12 || objP18 == zh0Var) {
                                    objP18 = new fw(aj0Var2, b6);
                                    b33Var3.k0(objP18);
                                }
                                ky3.a(R.string.island_content, ld6.l0, ld6Var, null, hl3VarQ, false, oe1Var4, null, (h13) objP18, b33Var3, 0, 160);
                                boolean z3 = ew3Var4.v;
                                hl3 hl3VarQ2 = l80.Q();
                                boolean zI13 = b33Var3.i(aj0Var2);
                                Object objP19 = b33Var3.P();
                                if (zI13 || objP19 == zh0Var) {
                                    objP19 = new fw(aj0Var2, (byte) 14);
                                    b33Var3.k0(objP19);
                                }
                                ky3.o(R.string.island_fit_camera, null, z3, null, false, hl3VarQ2, (h13) objP19, b33Var3, 48, 16);
                                float f4 = ew3Var4.w;
                                x31 x31Var4 = new x31(16.0f, 80.0f);
                                String strJ4 = un9.j(R.string.island_dp, new Object[]{Integer.valueOf(k75.m0(f4))}, b33Var3);
                                hl3 hl3VarK8 = l80.K(null, "tune");
                                boolean zI14 = b33Var3.i(ew3Var4);
                                Object objP20 = b33Var3.P();
                                if (zI14 || objP20 == zh0Var) {
                                    objP20 = new zx3(ew3Var4, zq5Var5, b9);
                                    b33Var3.k0(objP20);
                                }
                                h13 h13Var4 = (h13) objP20;
                                boolean zI15 = b33Var3.i(aj0Var2);
                                Object objP21 = b33Var3.P();
                                if (zI15 || objP21 == zh0Var) {
                                    objP21 = new wx3(aj0Var2, zq5Var5, (byte) 9);
                                    b33Var3.k0(objP21);
                                }
                                ky3.m(R.string.island_camera_gap, f4, x31Var4, 0, strJ4, null, hl3VarK8, h13Var4, (h13) objP21, b33Var3, 3072);
                                List listZ = r55.Z(lh2.X, lh2.Z, lh2.Y);
                                lh2 lh2Var = ew3Var4.x;
                                hl3 hl3VarK9 = l80.K(null, "graphic_eq");
                                oe1 oe1Var5 = new oe1((byte) 15);
                                boolean zI16 = b33Var3.i(aj0Var2);
                                Object objP22 = b33Var3.P();
                                if (zI16 || objP22 == zh0Var) {
                                    objP22 = new fw(aj0Var2, (byte) 10);
                                    b33Var3.k0(objP22);
                                }
                                ky3.a(R.string.island_eq_style, listZ, lh2Var, null, hl3VarK9, false, oe1Var5, null, (h13) objP22, b33Var3, 48, 160);
                                sg2 sg2Var = ew3Var4.y;
                                hl3 hl3VarK10 = l80.K(null, "equalizer");
                                oe1 oe1Var6 = new oe1((byte) 16);
                                boolean zI17 = b33Var3.i(aj0Var2);
                                Object objP23 = b33Var3.P();
                                if (zI17 || objP23 == zh0Var) {
                                    objP23 = new fw(aj0Var2, b9);
                                    b33Var3.k0(objP23);
                                }
                                ky3.a(R.string.island_eq_color, sg2.h0, sg2Var, null, hl3VarK10, false, oe1Var6, null, (h13) objP23, b33Var3, 0, 160);
                                break;
                            }
                        default:
                            lf1 lf1Var4 = (lf1) obj3;
                            int iIntValue3 = ((Integer) obj4).intValue();
                            b33 b33Var4 = (b33) lf1Var4;
                            if (!b33Var4.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                b33Var4.V();
                                break;
                            } else {
                                ru0 ru0Var = ew3Var4.z;
                                hl3 hl3VarK11 = l80.K(null, "grid");
                                oe1 oe1Var7 = new oe1((byte) 19);
                                oe1 oe1Var8 = new oe1((byte) 21);
                                boolean zI18 = b33Var4.i(aj0Var2);
                                Object objP24 = b33Var4.P();
                                byte b10 = 20;
                                if (zI18 || objP24 == zh0Var) {
                                    objP24 = new fw(aj0Var2, b10);
                                    b33Var4.k0(objP24);
                                }
                                ky3.a(R.string.island_layout, ru0.h0, ru0Var, null, hl3VarK11, false, oe1Var7, oe1Var8, (h13) objP24, b33Var4, 0, 32);
                                float f5 = ew3Var4.A;
                                x31 x31Var5 = new x31(240.0f, 420.0f);
                                String strJ5 = un9.j(R.string.island_dp, new Object[]{Integer.valueOf(k75.m0(f5))}, b33Var4);
                                hl3 hl3VarK12 = l80.K(null, "fullscreen");
                                boolean zI19 = b33Var4.i(ew3Var4);
                                Object objP25 = b33Var4.P();
                                if (zI19 || objP25 == zh0Var) {
                                    objP25 = new zx3(ew3Var4, zq5Var5, b6);
                                    b33Var4.k0(objP25);
                                }
                                h13 h13Var5 = (h13) objP25;
                                boolean zI20 = b33Var4.i(aj0Var2);
                                Object objP26 = b33Var4.P();
                                if (zI20 || objP26 == zh0Var) {
                                    objP26 = new wx3(aj0Var2, zq5Var5, b6);
                                    b33Var4.k0(objP26);
                                }
                                ky3.m(R.string.island_card_width, f5, x31Var5, 0, strJ5, null, hl3VarK12, h13Var5, (h13) objP26, b33Var4, 3072);
                                Integer num = null;
                                boolean z4 = ew3Var4.B;
                                hl3 hl3VarK13 = l80.K(null, "crop");
                                boolean zI21 = b33Var4.i(aj0Var2) | b33Var4.i(ew3Var4);
                                Object objP27 = b33Var4.P();
                                if (zI21 || objP27 == zh0Var) {
                                    objP27 = new jr2(ew3Var4, aj0Var2, (byte) 24);
                                    b33Var4.k0(objP27);
                                }
                                ky3.o(R.string.island_same_roundness, null, z4, null, false, hl3VarK13, (h13) objP27, b33Var4, 48, 16);
                                if (ew3Var4.B) {
                                    z = false;
                                    b33Var4.b0(-1894629646);
                                } else {
                                    b33Var4.b0(1462896779);
                                    float f6 = ew3Var4.C;
                                    x31 x31Var6 = new x31(0.0f, 100.0f);
                                    String strO = fo0.o(k75.m0(f6), "%");
                                    hl3 hl3VarK14 = l80.K(null, "crop");
                                    boolean zI22 = b33Var4.i(ew3Var4);
                                    Object objP28 = b33Var4.P();
                                    if (zI22 || objP28 == zh0Var) {
                                        objP28 = new zx3(ew3Var4, zq5Var5, (byte) 14);
                                        b33Var4.k0(objP28);
                                    }
                                    h13 h13Var6 = (h13) objP28;
                                    boolean zI23 = b33Var4.i(aj0Var2);
                                    Object objP29 = b33Var4.P();
                                    if (zI23 || objP29 == zh0Var) {
                                        objP29 = new wx3(aj0Var2, zq5Var5, (byte) 14);
                                        b33Var4.k0(objP29);
                                    }
                                    ky3.m(R.string.island_card_roundness, f6, x31Var6, 0, strO, null, hl3VarK14, h13Var6, (h13) objP29, b33Var4, 3072);
                                    num = null;
                                    z = false;
                                }
                                b33Var4.q(z);
                                float f7 = ew3Var4.D;
                                x31 x31Var7 = new x31(70.0f, 140.0f);
                                String strO2 = fo0.o(k75.m0(f7), "%");
                                hl3 hl3VarK15 = l80.K(null, "album");
                                boolean zI24 = b33Var4.i(ew3Var4);
                                Object objP30 = b33Var4.P();
                                if (zI24 || objP30 == zh0Var) {
                                    objP30 = new zx3(ew3Var4, zq5Var5, (byte) 15);
                                    b33Var4.k0(objP30);
                                }
                                h13 h13Var7 = (h13) objP30;
                                boolean zI25 = b33Var4.i(aj0Var2);
                                Object objP31 = b33Var4.P();
                                if (zI25 || objP31 == zh0Var) {
                                    objP31 = new wx3(aj0Var2, zq5Var5, (byte) 15);
                                    b33Var4.k0(objP31);
                                }
                                Integer num2 = num;
                                ky3.m(R.string.island_cover_size, f7, x31Var7, 0, strO2, num2, hl3VarK15, h13Var7, (h13) objP31, b33Var4, 3072);
                                float f8 = ew3Var4.E;
                                x31 x31Var8 = new x31(70.0f, 140.0f);
                                String strO3 = fo0.o(k75.m0(f8), "%");
                                hl3 hl3VarQ3 = l80.Q();
                                boolean zI26 = b33Var4.i(ew3Var4);
                                Object objP32 = b33Var4.P();
                                if (zI26 || objP32 == zh0Var) {
                                    objP32 = new zx3(ew3Var4, zq5Var5, (byte) 12);
                                    b33Var4.k0(objP32);
                                }
                                h13 h13Var8 = (h13) objP32;
                                boolean zI27 = b33Var4.i(aj0Var2);
                                Object objP33 = b33Var4.P();
                                if (zI27 || objP33 == zh0Var) {
                                    objP33 = new wx3(aj0Var2, zq5Var5, (byte) 12);
                                    b33Var4.k0(objP33);
                                }
                                ky3.m(R.string.island_text_size, f8, x31Var8, 0, strO3, num2, hl3VarQ3, h13Var8, (h13) objP33, b33Var4, 3072);
                                boolean z5 = ew3Var4.F;
                                hl3 hl3VarK16 = l80.K(tq1.r, "music");
                                boolean zI28 = b33Var4.i(aj0Var2);
                                Object objP34 = b33Var4.P();
                                if (zI28 || objP34 == zh0Var) {
                                    objP34 = new fw(aj0Var2, (byte) 15);
                                    b33Var4.k0(objP34);
                                }
                                ky3.o(R.string.island_show_artist, null, z5, num2, false, hl3VarK16, (h13) objP34, b33Var4, 48, 16);
                                String strI = un9.i(R.string.island_show_progress_sub, b33Var4);
                                boolean z6 = ew3Var4.G;
                                ru0 ru0Var2 = ru0.X;
                                boolean z7 = z6 && ru0Var == ru0Var2;
                                boolean z8 = ru0Var == ru0Var2;
                                hl3 hl3VarK17 = l80.K(null, "linear_scale");
                                boolean zI29 = b33Var4.i(aj0Var2);
                                Object objP35 = b33Var4.P();
                                if (zI29 || objP35 == zh0Var) {
                                    objP35 = new fw(aj0Var2, (byte) 16);
                                    b33Var4.k0(objP35);
                                }
                                ky3.o(R.string.island_show_progress, strI, z7, num2, z8, hl3VarK17, (h13) objP35, b33Var4, 0, 0);
                                boolean z9 = ew3Var4.H;
                                hl3 hl3VarQ4 = l80.Q();
                                boolean zI30 = b33Var4.i(aj0Var2);
                                Object objP36 = b33Var4.P();
                                if (zI30 || objP36 == zh0Var) {
                                    objP36 = new fw(aj0Var2, (byte) 17);
                                    b33Var4.k0(objP36);
                                }
                                ky3.o(R.string.island_show_lyrics, null, z9, num2, false, hl3VarQ4, (h13) objP36, b33Var4, 48, 16);
                                boolean z10 = ew3Var4.I;
                                hl3 hl3VarU = l80.U();
                                boolean zI31 = b33Var4.i(aj0Var2);
                                Object objP37 = b33Var4.P();
                                if (zI31 || objP37 == zh0Var) {
                                    objP37 = new fw(aj0Var2, (byte) 18);
                                    b33Var4.k0(objP37);
                                }
                                ky3.o(R.string.island_show_buttons, null, z10, num2, false, hl3VarU, (h13) objP37, b33Var4, 48, 16);
                                gh0 gh0Var = ew3Var4.J;
                                hl3 hl3VarK18 = l80.K(null, "skip_next");
                                boolean z11 = ew3Var4.I;
                                oe1 oe1Var9 = new oe1(b10);
                                boolean zI32 = b33Var4.i(aj0Var2);
                                Object objP38 = b33Var4.P();
                                if (zI32 || objP38 == zh0Var) {
                                    objP38 = new fw(aj0Var2, (byte) 19);
                                    b33Var4.k0(objP38);
                                }
                                ky3.a(R.string.island_button_style, gh0.h0, gh0Var, num2, hl3VarK18, z11, oe1Var9, null, (h13) objP38, b33Var4, 0, 128);
                                break;
                            }
                    }
                    return dj9Var;
                }
            }, b33Var), b33Var, 384);
            am7.j(Integer.valueOf(R.string.island_group_position), 0.0f, rw.Y(-1705294574, new kx3((Object) ew3Var3, (Object) aj0Var, (Object) context, (Object) im1Var, (Object) zq5Var4, (Object) zq5Var, (byte) 0), b33Var), b33Var, 384);
            am7.j(Integer.valueOf(R.string.island_group_gestures), 0.0f, r55.f, b33Var, 384);
            am7.j(null, 0.0f, rw.Y(-1861275116, new cy1(im1Var, aj0Var, (byte) 17), b33Var), b33Var, 390);
            am7.j(Integer.valueOf(R.string.settings_sec_widget), 0.0f, r55.g, b33Var, 384);
            d6.j(b33Var, l68.h(il5.b, 12.0f));
            b33Var.q(true);
            g76 g76Var = (g76) zq5Var3.getValue();
            if (g76Var == null) {
                b33Var.b0(1429734651);
                b33Var.q(false);
                r2 = 0;
                obj = obj2;
            } else {
                b33Var.b0(1429734652);
                du6 du6Var = (du6) g76Var.X;
                boolean zBooleanValue = ((Boolean) g76Var.Y).booleanValue();
                String strI = un9.i(tt3.o0(du6Var, vw3.g) ? R.string.island_top_color : tt3.o0(du6Var, vw3.h) ? R.string.island_bottom_color : tt3.o0(du6Var, vw3.i) ? R.string.island_text_color : tt3.o0(du6Var, vw3.j) ? R.string.island_accent_color : R.string.island_border_color, b33Var);
                int iIntValue = ((Number) aj0Var.T0(du6Var)).intValue();
                Object objP8 = b33Var.P();
                obj = obj2;
                if (objP8 == obj) {
                    objP8 = new yh2(zq5Var3, (byte) 24);
                    b33Var.k0(objP8);
                }
                f13 f13Var = (f13) objP8;
                boolean zI2 = b33Var.i(aj0Var) | b33Var.i(du6Var);
                Object objP9 = b33Var.P();
                if (zI2 || objP9 == obj) {
                    objP9 = new ox3((Object) aj0Var, (Object) du6Var, zq5Var3, (byte) 1);
                    b33Var.k0(objP9);
                }
                b(strI, iIntValue, zBooleanValue, f13Var, (h13) objP9, b33Var, 3072);
                r2 = 0;
                b33Var.q(false);
            }
            if (((Boolean) zq5Var4.getValue()).booleanValue()) {
                b33Var.b0(1570148792);
                Object objP10 = b33Var.P();
                if (objP10 == obj) {
                    objP10 = new ay3(zq5Var4, r2);
                    b33Var.k0(objP10);
                }
                f13 f13Var2 = (f13) objP10;
                boolean zI3 = b33Var.i(im1Var) | b33Var.i(aj0Var) | b33Var.i(ew3Var3);
                Object objP11 = b33Var.P();
                if (zI3 || objP11 == obj) {
                    gh4 gh4Var = new gh4(im1Var, aj0Var, ew3Var3, zq5Var4, (byte) 13);
                    b33Var.k0(gh4Var);
                    objP11 = gh4Var;
                }
                f(ew3Var3, f13Var2, (v13) objP11, b33Var, 48);
                b33Var.q(false);
            } else {
                b33Var.b0(1430231768);
                b33Var.q(r2);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w80(yz7Var, i, (byte) 2);
        }
    }

    public static final float e(float f) {
        float f2 = f - 0.5f;
        if (Math.abs(f2) < 0.02f) {
            return 0.0f;
        }
        return f2 * (f < 0.5f ? 120.0f : 1400.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(final ew3 ew3Var, final f13 f13Var, final v13 v13Var, lf1 lf1Var, int i) {
        f13 f13Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(753365981);
        int i2 = i | (b33Var.g(ew3Var) ? 4 : 2) | (b33Var.i(v13Var) ? 256 : 128);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            final float fA = ((r02) b33Var.k(jg1.i)).a();
            boolean zD = b33Var.d(fA);
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (zD || objP == obj) {
                objP = new zw3(fA);
                b33Var.k0(objP);
            }
            final zw3 zw3Var = (zw3) objP;
            Integer numValueOf = Integer.valueOf(sw3.C);
            g76 g76Var = new g76(numValueOf, Integer.valueOf(sw3.D));
            if (numValueOf.intValue() == 0) {
                g76Var = new g76(1080, 2400);
            }
            final int iIntValue = ((Number) g76Var.X).intValue();
            final int iIntValue2 = ((Number) g76Var.Y).intValue();
            int i3 = sw3.E;
            Integer numValueOf2 = Integer.valueOf(i3);
            if (i3 <= 0) {
                numValueOf2 = null;
            }
            final int iIntValue3 = numValueOf2 != null ? numValueOf2.intValue() : (int) (24.0f * fA);
            Object objP2 = b33Var.P();
            Object obj2 = objP2;
            if (objP2 == obj) {
                RectF rectF = sw3.I;
                if (rectF != null) {
                    float f = rectF.top;
                    Object obj3 = rectF;
                    if (f >= iIntValue2 / 4.0f) {
                        obj3 = null;
                    }
                    b33Var.k0(obj3);
                    obj2 = obj3;
                }
            }
            final RectF rectF2 = (RectF) obj2;
            Object objP3 = b33Var.P();
            if (objP3 == obj) {
                objP3 = r();
                b33Var.k0(objP3);
            }
            final Bitmap bitmap = (Bitmap) objP3;
            boolean zG = b33Var.g(bitmap);
            Object objP4 = b33Var.P();
            if (zG || objP4 == obj) {
                objP4 = s55.G(bitmap);
                b33Var.k0(objP4);
            }
            final hn1 hn1Var = (hn1) objP4;
            final boolean z = ((k76) b33Var.k(i89.a)).n;
            Object objP5 = b33Var.P();
            if (objP5 == obj) {
                objP5 = n62.N(null);
                b33Var.k0(objP5);
            }
            final zq5 zq5Var = (zq5) objP5;
            Object objP6 = b33Var.P();
            if (objP6 == obj) {
                objP6 = new tw3();
                b33Var.k0(objP6);
            }
            final tw3 tw3Var = (tw3) objP6;
            final uw3 uw3Var = new uw3(ew3.a(ew3Var, null, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0.0f, 0, false, 0.0f, null, 0.0f, 0.0f, 0.0f, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1, 15871), fA, iIntValue, iIntValue2, iIntValue3, false, null, null);
            h22 h22Var = new h22(true, true, (3 & 4) != 0, true, 4064);
            ce1 ce1VarY = rw.Y(1825502452, new v13() { // from class: by3
                @Override // defpackage.v13
                public final Object l(Object obj4, Object obj5) {
                    lf1 lf1Var2 = (lf1) obj4;
                    int iIntValue4 = ((Integer) obj5).intValue();
                    b33 b33Var2 = (b33) lf1Var2;
                    if (b33Var2.S(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                        mp2 mp2Var = l68.c;
                        rb2 rb2Var = i89.a;
                        ll5 ll5VarF0 = rr5.f0(bi1.h(mp2Var, ((k76) b33Var2.k(rb2Var)).a, oz.z), 16.0f);
                        ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
                        int iHashCode = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM = b33Var2.m();
                        ll5 ll5VarB = bi1.B(b33Var2, ll5VarF0);
                        ff1.l.getClass();
                        b33Var2.e0();
                        boolean z2 = b33Var2.T;
                        do3 do3Var = p74.W0;
                        if (z2) {
                            b33Var2.l(do3Var);
                        } else {
                            b33Var2.n0();
                        }
                        ne1 ne1Var = t.O0;
                        nl8.B(b33Var2, ne1Var, ka1VarA);
                        ne1 ne1Var2 = t.N0;
                        nl8.B(b33Var2, ne1Var2, sb6VarM);
                        Integer numValueOf3 = Integer.valueOf(iHashCode);
                        ne1 ne1Var3 = t.P0;
                        nl8.B(b33Var2, ne1Var3, numValueOf3);
                        nl8.y(b33Var2);
                        ne1 ne1Var4 = t.M0;
                        nl8.B(b33Var2, ne1Var4, ll5VarB);
                        String strI = un9.i(R.string.island_place, b33Var2);
                        rb2 rb2Var2 = i89.b;
                        z69.b(strI, null, ((k76) b33Var2.k(rb2Var)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var2.k(rb2Var2)).b, 0L, hk8.h(20), ax2.l0, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var2, 0, 0, 131066);
                        String strI2 = un9.i(R.string.island_place_hint, b33Var2);
                        b89 b89Var = ((dh9) b33Var2.k(rb2Var2)).e;
                        long j = ((k76) b33Var2.k(rb2Var)).f;
                        il5 il5Var = il5.b;
                        z69.b(strI2, rr5.j0(il5Var, 0.0f, 4.0f, 0.0f, 10.0f, 5), j, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var2, 48, 0, 131064);
                        ll5 ll5VarF = l68.f(new e84(1.0f, true), 1.0f);
                        final int i4 = iIntValue;
                        final int i5 = iIntValue2;
                        ll5 ll5VarC = oz.X(ll5VarF, i4 / i5, true).c(new ue3(t.w0));
                        final float f2 = fA;
                        final int i6 = iIntValue3;
                        final hn1 hn1Var2 = hn1Var;
                        final ew3 ew3Var2 = ew3Var;
                        final tw3 tw3Var2 = tw3Var;
                        final uw3 uw3Var2 = uw3Var;
                        final zw3 zw3Var2 = zw3Var;
                        final zq5 zq5Var2 = zq5Var;
                        final Bitmap bitmap2 = bitmap;
                        final RectF rectF3 = rectF2;
                        final boolean z3 = z;
                        ky3.i(ll5VarC, rw.Y(-313627621, new v13() { // from class: ex3
                            @Override // defpackage.v13
                            public final Object l(Object obj6, Object obj7) {
                                lf1 lf1Var3 = (lf1) obj6;
                                int iIntValue5 = ((Integer) obj7).intValue();
                                byte b = 0;
                                byte b2 = 1;
                                b33 b33Var3 = (b33) lf1Var3;
                                boolean zS = b33Var3.S(iIntValue5 & 1, (iIntValue5 & 3) != 2);
                                dj9 dj9Var = dj9.a;
                                if (!zS) {
                                    b33Var3.V();
                                    return dj9Var;
                                }
                                mp2 mp2Var2 = l68.c;
                                final int i7 = i4;
                                boolean zE = b33Var3.e(i7);
                                final int i8 = i5;
                                boolean zE2 = zE | b33Var3.e(i8);
                                Object objP7 = b33Var3.P();
                                final zq5 zq5Var3 = zq5Var2;
                                zh0 zh0Var = kf1.a;
                                if (zE2 || objP7 == zh0Var) {
                                    objP7 = new fy3(i7, i8, zq5Var3, b);
                                    b33Var3.k0(objP7);
                                }
                                ll5 ll5VarB2 = xt8.b(mp2Var2, dj9Var, (PointerInputEventHandler) objP7);
                                boolean zE3 = b33Var3.e(i7) | b33Var3.e(i8);
                                Object objP8 = b33Var3.P();
                                if (zE3 || objP8 == zh0Var) {
                                    objP8 = new fy3(i7, i8, zq5Var3, b2);
                                    b33Var3.k0(objP8);
                                }
                                ll5 ll5VarB3 = xt8.b(ll5VarB2, dj9Var, (PointerInputEventHandler) objP8);
                                boolean zE4 = b33Var3.e(i7);
                                final RectF rectF4 = rectF3;
                                boolean zI = zE4 | b33Var3.i(rectF4);
                                final float f3 = f2;
                                boolean zD2 = zI | b33Var3.d(f3);
                                final uw3 uw3Var3 = uw3Var2;
                                boolean zI2 = zD2 | b33Var3.i(uw3Var3);
                                final ew3 ew3Var3 = ew3Var2;
                                boolean zI3 = zI2 | b33Var3.i(ew3Var3) | b33Var3.e(i8);
                                final int i9 = i6;
                                boolean zE5 = zI3 | b33Var3.e(i9);
                                final tw3 tw3Var3 = tw3Var2;
                                boolean zI4 = zE5 | b33Var3.i(tw3Var3);
                                final Bitmap bitmap3 = bitmap2;
                                boolean zI5 = zI4 | b33Var3.i(bitmap3);
                                final hn1 hn1Var3 = hn1Var2;
                                boolean zI6 = zI5 | b33Var3.i(hn1Var3);
                                final boolean z4 = z3;
                                boolean zH = zI6 | b33Var3.h(z4);
                                final zw3 zw3Var3 = zw3Var2;
                                boolean zI7 = zH | b33Var3.i(zw3Var3);
                                Object objP9 = b33Var3.P();
                                if (zI7 || objP9 == zh0Var) {
                                    h13 h13Var = new h13() { // from class: sx3
                                        @Override // defpackage.h13
                                        public final Object b(Object obj8) {
                                            Float fValueOf;
                                            ew3 ew3Var4;
                                            int i10;
                                            n92 n92Var = (n92) obj8;
                                            n92Var.getClass();
                                            float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() >> 32));
                                            int i11 = i7;
                                            float f4 = i11;
                                            float f5 = fIntBitsToFloat / f4;
                                            dy5 dy5Var = (dy5) zq5Var3.getValue();
                                            float f6 = f3;
                                            RectF rectF5 = rectF4;
                                            dy5 dy5Var2 = dy5Var != null ? new dy5(ky3.g(rectF5, i11, f6, dy5Var.a)) : null;
                                            if (dy5Var2 != null) {
                                                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (dy5Var2.a & 4294967295L)) - (uw3Var3.d / 2.0f);
                                                if (fIntBitsToFloat2 < 0.0f) {
                                                    fIntBitsToFloat2 = 0.0f;
                                                }
                                                fValueOf = Float.valueOf(fIntBitsToFloat2);
                                            } else {
                                                fValueOf = null;
                                            }
                                            Float fValueOf2 = dy5Var2 != null ? Float.valueOf(Float.intBitsToFloat((int) (dy5Var2.a >> 32))) : null;
                                            ew3 ew3Var5 = ew3Var3;
                                            Float f7 = ew3Var5.b() ? null : fValueOf;
                                            int i12 = i8;
                                            int i13 = i9;
                                            uw3 uw3Var4 = new uw3(ew3Var5, f6, i11, i12, i13, false, fValueOf2, f7);
                                            if (dy5Var2 == null || Float.intBitsToFloat((int) (dy5Var2.a >> 32)) != f4 / 2.0f) {
                                                ew3Var4 = ew3Var5;
                                                i10 = i13;
                                            } else {
                                                i10 = i13;
                                                ew3Var4 = ew3Var5;
                                                n92.b1(n92Var, 7421932181611610112L, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var.b() >> 32)) / 2.0f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var.b() >> 32)) / 2.0f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var.b() & 4294967295L))) & 4294967295L), 1.5f * f6, 0, null, 496);
                                            }
                                            n92.I0(n92Var, 3386706915487645696L, (Float.floatToRawIntBits(i10 * f5) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var.b() >> 32))) << 32) | (Float.floatToRawIntBits(1.0f * f6) & 4294967295L), 0.0f, null, 0, 120);
                                            if (rectF5 != null) {
                                                n92.X0(n92Var, -70644695826432000L, Math.max(f6 * 3.0f, (Math.min(rectF5.width(), rectF5.height()) / 2.0f) * f5), (Float.floatToRawIntBits(rectF5.centerX() * f5) << 32) | (Float.floatToRawIntBits(rectF5.centerY() * f5) & 4294967295L), 0.0f, null, 0, 120);
                                            }
                                            tw3 tw3Var4 = tw3Var3;
                                            tw3Var4.a = 0.0f;
                                            tw3Var4.j = bitmap3;
                                            tw3Var4.d = 0.0f;
                                            tw3Var4.p = n72.W(ew3Var4, hn1Var3, z4, -854793, null);
                                            tw3Var4.g = "";
                                            tw3Var4.e = SystemClock.uptimeMillis();
                                            it0 it0VarZ = n92Var.H0().z();
                                            xf.b(it0VarZ).save();
                                            wf wfVar = (wf) it0VarZ;
                                            wfVar.a.scale(f5, f5);
                                            zw3Var3.a(wfVar.a, uw3Var4, tw3Var4, 0.0f, 0.0f, 1.0f);
                                            wfVar.a.restore();
                                            return dj9.a;
                                        }
                                    };
                                    b33Var3.k0(h13Var);
                                    objP9 = h13Var;
                                }
                                l80.a(ll5VarB3, (h13) objP9, b33Var3, 0);
                                return dj9Var;
                            }
                        }, b33Var2), b33Var2, 48);
                        ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 10.0f, 0.0f, 0.0f, 13);
                        el7 el7VarA = cl7.a(rw.d, t.s0, b33Var2, 6);
                        int iHashCode2 = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM2 = b33Var2.m();
                        ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarJ0);
                        b33Var2.e0();
                        if (b33Var2.T) {
                            b33Var2.l(do3Var);
                        } else {
                            b33Var2.n0();
                        }
                        nl8.B(b33Var2, ne1Var, el7VarA);
                        nl8.B(b33Var2, ne1Var2, sb6VarM2);
                        fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
                        nl8.B(b33Var2, ne1Var4, ll5VarB2);
                        ce1 ce1Var = r55.h;
                        final f13 f13Var3 = f13Var;
                        eh9.K(f13Var3, null, false, null, null, null, ce1Var, b33Var2, 805306368, 510);
                        boolean zI = b33Var2.i(rectF3) | b33Var2.e(i4) | b33Var2.d(f2) | b33Var2.g(f13Var3) | b33Var2.i(uw3Var2) | b33Var2.e(i6);
                        final v13 v13Var2 = v13Var;
                        boolean zG2 = zI | b33Var2.g(v13Var2);
                        Object objP7 = b33Var2.P();
                        if (zG2 || objP7 == kf1.a) {
                            f13 f13Var4 = new f13() { // from class: fx3
                                @Override // defpackage.f13
                                public final Object a() {
                                    uw3 uw3Var3 = uw3Var2;
                                    float f3 = uw3Var3.c;
                                    dy5 dy5Var = (dy5) zq5Var2.getValue();
                                    dj9 dj9Var = dj9.a;
                                    if (dy5Var == null) {
                                        f13Var3.a();
                                        return dj9Var;
                                    }
                                    long j2 = dy5Var.a;
                                    RectF rectF4 = rectF3;
                                    int i7 = i4;
                                    float f4 = f2;
                                    long jG = ky3.g(rectF4, i7, f4, j2);
                                    float f5 = i7 - f3;
                                    if (f5 < 1.0f) {
                                        f5 = 1.0f;
                                    }
                                    float fA2 = v62.A(((Float.intBitsToFloat((int) (jG >> 32)) - (f3 / 2.0f)) / (f5 / 2.0f)) - 1.0f, -1.0f, 1.0f);
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jG & 4294967295L)) - (uw3Var3.d / 2.0f);
                                    if (fIntBitsToFloat < 0.0f) {
                                        fIntBitsToFloat = 0.0f;
                                    }
                                    float fA3 = um2.a(fIntBitsToFloat, i6, f4, -60.0f, 700.0f);
                                    v13Var2.l(Float.valueOf(fA2), Float.valueOf(k75.m0(fA3)));
                                    return dj9Var;
                                }
                            };
                            b33Var2.k0(f13Var4);
                            objP7 = f13Var4;
                        }
                        eh9.K((f13) objP7, null, false, null, null, null, r55.i, b33Var2, 805306368, 510);
                        b33Var2.q(true);
                        b33Var2.q(true);
                    } else {
                        b33Var2.V();
                    }
                    return dj9.a;
                }
            }, b33Var);
            f13Var2 = f13Var;
            bi1.a(f13Var2, h22Var, ce1VarY, b33Var, 438);
        } else {
            f13Var2 = f13Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t4((Object) ew3Var, (Object) f13Var2, (w13) v13Var, i, (byte) 19);
        }
    }

    public static final long g(RectF rectF, int i, float f, long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        if (rectF == null || Math.abs(fIntBitsToFloat - rectF.centerX()) >= i * 0.05f) {
            float f2 = i;
            float f3 = f2 / 2.0f;
            if (Math.abs(fIntBitsToFloat - f3) < f2 * 0.05f) {
                fIntBitsToFloat = f3;
            }
        } else {
            fIntBitsToFloat = rectF.centerX();
            if (Math.abs(fIntBitsToFloat2 - rectF.centerY()) < f * 24.0f) {
                fIntBitsToFloat2 = rectF.centerY();
            }
        }
        return (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
    }

    public static final void h(String str, boolean z, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1850470200);
        int i2 = i | (b33Var2.g(str) ? 4 : 2) | (b33Var2.h(z) ? 32 : 16) | (b33Var2.i(f13Var) ? 256 : 128);
        if (b33Var2.S(i2 & 1, (i2 & 147) != 146)) {
            k76 k76Var = (k76) b33Var2.k(i89.a);
            b89 b89VarA = b89.a(((dh9) b33Var2.k(i89.b)).l, 0L, hk8.h(13), ax2.k0, null, null, null, 0L, null, 0, 0L, null, 0, 16777209);
            long jC = z ? k76Var.e : p81.c(k76Var.e, 0.86f);
            fk7 fk7VarA = hk7.a(50);
            ll5 ll5VarJ = il5.b;
            ll5 ll5VarH = bi1.h(rr5.B(ll5VarJ, fk7VarA), z ? k76Var.k : k76Var.c, oz.z);
            if (z) {
                ll5VarJ = bi1.j(ll5VarJ, 1.0f, p81.c(k76Var.e, 0.1f), hk7.a(50));
            }
            b33Var = b33Var2;
            z69.b(str, rr5.g0(eh9.Z(ll5VarH.c(ll5VarJ), false, null, null, f13Var, 15), 18.0f, 9.0f), jC, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89VarA, b33Var, i2 & 14, 0, 131064);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new y10(str, z, f13Var, i, (byte) 3);
        }
    }

    public static final void i(ll5 ll5Var, ce1 ce1Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1339296355);
        int i2 = (b33Var.g(ll5Var) ? 4 : 2) | i;
        byte b = 0;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            fk7 fk7VarB = hk7.b(24.0f);
            ll5 ll5VarJ = bi1.j(bi1.g(rr5.B(ll5Var, fk7VarB), n69.F(r55.Z(new p81(-56788315285749760L), new p81(-64138705136254976L), new p81(-67531892508852224L)), 0.0f, 0.0f, 14)), 1.0f, p81.c(-4294967296L, 0.32f), fk7VarB);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            um2.p(6, ce1Var, b33Var, true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rx3(ll5Var, ce1Var, i, b);
        }
    }

    public static final void j(int i, int i2, lf1 lf1Var) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(467460833);
        int i3 = (b33Var2.e(i) ? 4 : 2) | i2;
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            b33Var = b33Var2;
            z69.b(un9.i(i, b33Var2), rr5.j0(il5.b, 32.0f, 12.0f, 0.0f, 6.0f, 4), ((k76) b33Var2.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var2.k(i89.b)).d, 0L, hk8.h(15), ax2.k0, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var, 48, 0, 131064);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new zn3(i, i2, (byte) 2);
        }
    }

    public static final void k(final ew3 ew3Var, lf1 lf1Var, int i) {
        ew3 ew3Var2;
        b33 b33Var;
        boolean z;
        int i2;
        int i3;
        byte b;
        int i4;
        Object oc3Var;
        Boolean bool;
        Bitmap bitmap;
        ew3 ew3Var3;
        tw3 tw3Var;
        tw3 tw3Var2;
        final uw3 uw3Var;
        boolean z2;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1025554582);
        int i5 = i | (b33Var2.g(ew3Var) ? 4 : 2);
        if (b33Var2.S(i5 & 1, (i5 & 3) != 2)) {
            final float fA = ((r02) b33Var2.k(jg1.i)).a();
            boolean zD = b33Var2.d(fA);
            Object objP = b33Var2.P();
            Object obj = kf1.a;
            if (zD || objP == obj) {
                objP = new zw3(fA);
                b33Var2.k0(objP);
            }
            final zw3 zw3Var = (zw3) objP;
            boolean zD2 = b33Var2.d(fA);
            Object objP2 = b33Var2.P();
            if (zD2 || objP2 == obj) {
                objP2 = new zw3(fA);
                b33Var2.k0(objP2);
            }
            final zw3 zw3Var2 = (zw3) objP2;
            Object objP3 = b33Var2.P();
            if (objP3 == obj) {
                objP3 = r();
                b33Var2.k0(objP3);
            }
            Bitmap bitmap2 = (Bitmap) objP3;
            boolean zG = b33Var2.g(bitmap2);
            Object objP4 = b33Var2.P();
            if (zG || objP4 == obj) {
                objP4 = s55.G(bitmap2);
                b33Var2.k0(objP4);
            }
            final hn1 hn1Var = (hn1) objP4;
            Integer numValueOf = Integer.valueOf(sw3.C);
            g76 g76Var = new g76(numValueOf, Integer.valueOf(sw3.D));
            if (numValueOf.intValue() == 0) {
                g76Var = new g76(1080, 2400);
            }
            int iIntValue = ((Number) g76Var.X).intValue();
            int iIntValue2 = ((Number) g76Var.Y).intValue();
            int i6 = sw3.E;
            Integer numValueOf2 = Integer.valueOf(i6);
            if (i6 <= 0) {
                numValueOf2 = null;
            }
            int iIntValue3 = numValueOf2 != null ? numValueOf2.intValue() : (int) (24.0f * fA);
            xz6 xz6Var = i89.a;
            boolean z3 = ((k76) b33Var2.k(xz6Var)).n;
            final int iV0 = k75.v0(((k76) b33Var2.k(xz6Var)).h);
            Object objP5 = b33Var2.P();
            if (objP5 == obj) {
                objP5 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP5);
            }
            final zq5 zq5Var = (zq5) objP5;
            Object objP6 = b33Var2.P();
            if (objP6 == obj) {
                objP6 = n62.N(Boolean.TRUE);
                b33Var2.k0(objP6);
            }
            final zq5 zq5Var2 = (zq5) objP6;
            Object objP7 = b33Var2.P();
            if (objP7 == obj) {
                objP7 = new c86(42000L);
                b33Var2.k0(objP7);
            }
            final c86 c86Var = (c86) objP7;
            Object objP8 = b33Var2.P();
            if (objP8 == obj) {
                objP8 = n62.N(null);
                b33Var2.k0(objP8);
            }
            final zq5 zq5Var3 = (zq5) objP8;
            Object objP9 = b33Var2.P();
            if (objP9 == obj) {
                z = true;
                objP9 = new ji8(0.92f, 200.0f, true);
                b33Var2.k0(objP9);
            } else {
                z = true;
            }
            final ji8 ji8Var = (ji8) objP9;
            Object objP10 = b33Var2.P();
            if (objP10 == obj) {
                i2 = i5;
                objP10 = new ji8(0.85f, 150.0f, z);
                b33Var2.k0(objP10);
            } else {
                i2 = i5;
            }
            final ji8 ji8Var2 = (ji8) objP10;
            Object objP11 = b33Var2.P();
            if (objP11 == obj) {
                objP11 = Long.valueOf(SystemClock.uptimeMillis());
                b33Var2.k0(objP11);
            }
            final long jLongValue = ((Number) objP11).longValue();
            Object objP12 = b33Var2.P();
            if (objP12 == obj) {
                i3 = iIntValue;
                b = 1;
                objP12 = new m40(2, null, b);
                b33Var2.k0(objP12);
            } else {
                i3 = iIntValue;
                b = 1;
            }
            final zq5 zq5VarO = i52.O(b33Var2, (v13) objP12, 0L);
            Boolean bool2 = (Boolean) zq5Var.getValue();
            bool2.getClass();
            boolean zI = b33Var2.i(ji8Var);
            Object objP13 = b33Var2.P();
            if (zI || objP13 == obj) {
                objP13 = new c7((Object) ji8Var, (pj8) zq5Var, (ek1) null, (byte) 21);
                b33Var2.k0(objP13);
            }
            mj7.W(b33Var2, (v13) objP13, bool2);
            Boolean bool3 = (Boolean) zq5Var.getValue();
            bool3.getClass();
            Float fValueOf = Float.valueOf(ew3Var.K);
            int i7 = i2 & 14;
            byte b2 = i7 != 4 ? (byte) 0 : b;
            Object objP14 = b33Var2.P();
            if (b2 != 0 || objP14 == obj) {
                i4 = i7;
                objP14 = new kh1(ew3Var, zq5Var, null, (byte) 20);
                b33Var2.k0(objP14);
            } else {
                i4 = i7;
            }
            mj7.X(bool3, fValueOf, (v13) objP14, b33Var2);
            final String strI = un9.i(R.string.island_sample_title, b33Var2);
            final String strI2 = un9.i(R.string.island_sample_artist, b33Var2);
            final String strI3 = un9.i(R.string.island_sample_lyric, b33Var2);
            Object objP15 = b33Var2.P();
            if (objP15 == obj) {
                objP15 = new tw3();
                b33Var2.k0(objP15);
            }
            tw3 tw3Var3 = (tw3) objP15;
            Object objP16 = b33Var2.P();
            if (objP16 == obj) {
                objP16 = new tw3();
                b33Var2.k0(objP16);
            }
            tw3 tw3Var4 = (tw3) objP16;
            final int i8 = iIntValue3;
            final int i9 = i3;
            int i10 = i4;
            uw3 uw3Var2 = new uw3(ew3Var, fA, i9, iIntValue2, i8, false, null, null);
            final uw3 uw3Var3 = new uw3(ew3Var, fA, i9, iIntValue2, i8, false, Float.valueOf(i9 / 2.0f), Float.valueOf(0.0f));
            Boolean boolValueOf = Boolean.valueOf(z3);
            boolean zI2 = (i10 == 4) | b33Var2.i(tw3Var3) | b33Var2.i(tw3Var4) | b33Var2.i(bitmap2) | b33Var2.i(uw3Var2) | b33Var2.h(z3);
            Object objP17 = b33Var2.P();
            if (zI2 || objP17 == obj) {
                bool = boolValueOf;
                bitmap = bitmap2;
                ew3Var3 = ew3Var;
                oc3Var = new oc3(ew3Var3, tw3Var3, tw3Var4, zq5Var3, bitmap, uw3Var2, z3, null);
                tw3Var = tw3Var3;
                tw3Var2 = tw3Var4;
                uw3Var = uw3Var2;
                z2 = z3;
                b33Var2.k0(oc3Var);
            } else {
                ew3Var3 = ew3Var;
                bool = boolValueOf;
                oc3Var = objP17;
                tw3Var = tw3Var3;
                uw3Var = uw3Var2;
                bitmap = bitmap2;
                tw3Var2 = tw3Var4;
                z2 = z3;
            }
            mj7.X(ew3Var3, bool, (v13) oc3Var, b33Var2);
            j(R.string.island_preview_screen, 0, b33Var2);
            il5 il5Var = il5.b;
            final ew3 ew3Var4 = ew3Var3;
            final boolean z4 = z2;
            final tw3 tw3Var5 = tw3Var;
            final Bitmap bitmap3 = bitmap;
            st3.c(l68.f(rr5.g0(il5Var, 16.0f, 8.0f), 1.0f), null, rw.Y(13558484, new x13() { // from class: ux3
                @Override // defpackage.x13
                public final Object d(Object obj2, Object obj3, Object obj4) {
                    qe0 qe0Var = (qe0) obj2;
                    lf1 lf1Var2 = (lf1) obj3;
                    int iIntValue4 = ((Integer) obj4).intValue();
                    qe0Var.getClass();
                    if ((iIntValue4 & 6) == 0) {
                        iIntValue4 |= ((b33) lf1Var2).g(qe0Var) ? 4 : 2;
                    }
                    byte b3 = 0;
                    b33 b33Var3 = (b33) lf1Var2;
                    boolean zS = b33Var3.S(iIntValue4 & 1, (iIntValue4 & 19) != 18);
                    dj9 dj9Var = dj9.a;
                    if (!zS) {
                        b33Var3.V();
                        return dj9Var;
                    }
                    final float fH = qi1.h(qe0Var.b) / i9;
                    final uw3 uw3Var4 = uw3Var;
                    float f = uw3Var4.t.bottom;
                    final float f2 = fA;
                    float fMax = Math.max((44.0f * f2) + f, 132.0f * f2);
                    float fMax2 = Math.max(fMax, (22.0f * f2) + uw3Var4.q.bottom);
                    zq5 zq5Var4 = zq5Var;
                    ll5 ll5VarH = l68.h(l68.f(il5.b, 1.0f), ((((Number) wm.b(((Boolean) zq5Var4.getValue()).booleanValue() ? fMax2 : fMax, rw.f0(0.92f, 200.0f, null, 4), "previewHeight", b33Var3, 3120, 20).getValue()).floatValue() * fH) / f2) + 0.0f);
                    Object objP18 = b33Var3.P();
                    if (objP18 == kf1.a) {
                        objP18 = new hy3(zq5Var4, b3);
                        b33Var3.k0(objP18);
                    }
                    ll5 ll5VarB = xt8.b(ll5VarH, dj9Var, (PointerInputEventHandler) objP18);
                    final int i11 = i8;
                    final int i12 = iV0;
                    final long j = jLongValue;
                    final hn1 hn1Var2 = hn1Var;
                    final ew3 ew3Var5 = ew3Var4;
                    final tw3 tw3Var6 = tw3Var5;
                    final zw3 zw3Var3 = zw3Var;
                    final zq5 zq5Var5 = zq5Var2;
                    final zq5 zq5Var6 = zq5Var3;
                    final c86 c86Var2 = c86Var;
                    final ji8 ji8Var3 = ji8Var2;
                    final ji8 ji8Var4 = ji8Var;
                    final pj8 pj8Var = zq5VarO;
                    final Bitmap bitmap4 = bitmap3;
                    final String str = strI;
                    final String str2 = strI2;
                    final String str3 = strI3;
                    final boolean z5 = z4;
                    ky3.i(ll5VarB, rw.Y(-2046405053, new v13() { // from class: gx3
                        @Override // defpackage.v13
                        public final Object l(Object obj5, Object obj6) {
                            float f3;
                            lf1 lf1Var3 = (lf1) obj5;
                            int iIntValue5 = ((Integer) obj6).intValue();
                            b33 b33Var4 = (b33) lf1Var3;
                            if (b33Var4.S(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                                mp2 mp2Var = l68.c;
                                final pj8 pj8Var2 = pj8Var;
                                boolean zG2 = b33Var4.g(pj8Var2);
                                float f4 = f2;
                                boolean zD3 = zG2 | b33Var4.d(f4);
                                final int i13 = i11;
                                boolean zE = zD3 | b33Var4.e(i13);
                                final float f5 = fH;
                                boolean zD4 = zE | b33Var4.d(f5);
                                final String str4 = str;
                                boolean zG3 = zD4 | b33Var4.g(str4);
                                final String str5 = str2;
                                boolean zG4 = zG3 | b33Var4.g(str5);
                                final Bitmap bitmap5 = bitmap4;
                                boolean zI3 = zG4 | b33Var4.i(bitmap5);
                                final ew3 ew3Var6 = ew3Var5;
                                boolean zI4 = zI3 | b33Var4.i(ew3Var6);
                                final hn1 hn1Var3 = hn1Var2;
                                boolean zI5 = zI4 | b33Var4.i(hn1Var3);
                                final boolean z6 = z5;
                                boolean zH = zI5 | b33Var4.h(z6);
                                final int i14 = i12;
                                boolean zE2 = zH | b33Var4.e(i14);
                                final String str6 = str3;
                                boolean zG5 = zE2 | b33Var4.g(str6);
                                final ji8 ji8Var5 = ji8Var3;
                                boolean zI6 = zG5 | b33Var4.i(ji8Var5);
                                final tw3 tw3Var7 = tw3Var6;
                                boolean zI7 = zI6 | b33Var4.i(tw3Var7);
                                final ji8 ji8Var6 = ji8Var4;
                                boolean zI8 = zI7 | b33Var4.i(ji8Var6);
                                final uw3 uw3Var5 = uw3Var4;
                                boolean zI9 = zI8 | b33Var4.i(uw3Var5);
                                final zw3 zw3Var4 = zw3Var3;
                                boolean zI10 = zI9 | b33Var4.i(zw3Var4);
                                Object objP19 = b33Var4.P();
                                if (zI10) {
                                    f3 = f4;
                                } else {
                                    f3 = f4;
                                    if (objP19 == kf1.a) {
                                    }
                                    l80.a(mp2Var, (h13) objP19, b33Var4, 6);
                                }
                                final long j2 = j;
                                final zq5 zq5Var7 = zq5Var5;
                                final zq5 zq5Var8 = zq5Var6;
                                final c86 c86Var3 = c86Var2;
                                final float f6 = f3;
                                objP19 = new h13() { // from class: px3
                                    @Override // defpackage.h13
                                    public final Object b(Object obj7) {
                                        n92 n92Var = (n92) obj7;
                                        n92Var.getClass();
                                        ((Number) pj8Var2.getValue()).longValue();
                                        float f7 = f6;
                                        float f8 = i13;
                                        float f9 = f5;
                                        n92.I0(n92Var, 3386706915487645696L, (Float.floatToRawIntBits(14.0f * f7) << 32) | (Float.floatToRawIntBits(f8 * f9) & 4294967295L), (Float.floatToRawIntBits(f7 * 1.0f) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var.b() >> 32)) - (28.0f * f7)) << 32), 0.0f, null, 0, 120);
                                        float fD = ji8Var6.d(SystemClock.uptimeMillis());
                                        String str7 = str4;
                                        String str8 = str5;
                                        long j3 = j2;
                                        Bitmap bitmap6 = bitmap5;
                                        ew3 ew3Var7 = ew3Var6;
                                        hn1 hn1Var4 = hn1Var3;
                                        boolean z7 = z6;
                                        int i15 = i14;
                                        String str9 = str6;
                                        ji8 ji8Var7 = ji8Var5;
                                        zq5 zq5Var9 = zq5Var7;
                                        zq5 zq5Var10 = zq5Var8;
                                        c86 c86Var4 = c86Var3;
                                        tw3 tw3Var8 = tw3Var7;
                                        ky3.l(str7, str8, j3, bitmap6, ew3Var7, hn1Var4, z7, i15, str9, ji8Var7, zq5Var9, zq5Var10, c86Var4, tw3Var8, fD);
                                        uw3 uw3Var6 = uw3Var5;
                                        tw3Var8.J = uw3Var6.h.centerX();
                                        Canvas canvasB = xf.b(n92Var.H0().z());
                                        canvasB.save();
                                        canvasB.scale(f9, f9);
                                        zw3Var4.a(canvasB, uw3Var6, tw3Var8, 0.0f, 0.0f, ew3Var7.d / 100.0f);
                                        canvasB.restore();
                                        return dj9.a;
                                    }
                                };
                                b33Var4.k0(objP19);
                                l80.a(mp2Var, (h13) objP19, b33Var4, 6);
                            } else {
                                b33Var4.V();
                            }
                            return dj9.a;
                        }
                    }, b33Var3), b33Var3, 48);
                    return dj9Var;
                }
            }, b33Var2), b33Var2, 3078, 6);
            j(R.string.island_preview_card, 0, b33Var2);
            ll5 ll5VarF = l68.f(rr5.i0(il5Var, 16.0f, 8.0f, 16.0f, 10.0f), 1.0f);
            final tw3 tw3Var6 = tw3Var2;
            x13 x13Var = new x13() { // from class: vx3
                @Override // defpackage.x13
                public final Object d(Object obj2, Object obj3, Object obj4) {
                    zw3 zw3Var3;
                    final ji8 ji8Var3;
                    final c86 c86Var2;
                    final uw3 uw3Var4 = uw3Var3;
                    RectF rectF = uw3Var4.q;
                    qe0 qe0Var = (qe0) obj2;
                    lf1 lf1Var2 = (lf1) obj3;
                    int iIntValue4 = ((Integer) obj4).intValue();
                    qe0Var.getClass();
                    if ((iIntValue4 & 6) == 0) {
                        iIntValue4 |= ((b33) lf1Var2).g(qe0Var) ? 4 : 2;
                    }
                    b33 b33Var3 = (b33) lf1Var2;
                    boolean zS = b33Var3.S(iIntValue4 & 1, (iIntValue4 & 19) != 18);
                    dj9 dj9Var = dj9.a;
                    if (!zS) {
                        b33Var3.V();
                        return dj9Var;
                    }
                    float fH = qi1.h(qe0Var.b);
                    float f = fA;
                    final float fMin = Math.min(1.0f, (fH - (28.0f * f)) / rectF.width());
                    float fHeight = (40.0f * f) + (rectF.height() * fMin);
                    zq5 zq5VarT = n62.T(uw3Var4, b33Var3);
                    zq5 zq5VarT2 = n62.T(Float.valueOf(fMin), b33Var3);
                    ll5 ll5VarH = l68.h(l68.f(il5.b, 1.0f), (fHeight / f) + 0.0f);
                    boolean zG2 = b33Var3.g(zq5VarT) | b33Var3.g(zq5VarT2);
                    zw3 zw3Var4 = zw3Var2;
                    boolean zI3 = zG2 | b33Var3.i(zw3Var4);
                    ji8 ji8Var4 = ji8Var2;
                    boolean zI4 = zI3 | b33Var3.i(ji8Var4);
                    Object objP18 = b33Var3.P();
                    final zq5 zq5Var4 = zq5Var2;
                    c86 c86Var3 = c86Var;
                    if (zI4 || objP18 == kf1.a) {
                        zw3Var3 = zw3Var4;
                        iy3 iy3Var = new iy3(zw3Var3, ji8Var4, zq5VarT, zq5VarT2, zq5Var4, c86Var3, (byte) 0);
                        ji8Var3 = ji8Var4;
                        c86Var2 = c86Var3;
                        b33Var3.k0(iy3Var);
                        objP18 = iy3Var;
                    } else {
                        zw3Var3 = zw3Var4;
                        ji8Var3 = ji8Var4;
                        c86Var2 = c86Var3;
                    }
                    ll5 ll5VarB = xt8.b(ll5VarH, dj9Var, (PointerInputEventHandler) objP18);
                    final int i11 = iV0;
                    final long j = jLongValue;
                    final hn1 hn1Var2 = hn1Var;
                    final ew3 ew3Var5 = ew3Var;
                    final tw3 tw3Var7 = tw3Var6;
                    final zq5 zq5Var5 = zq5Var3;
                    final zw3 zw3Var5 = zw3Var3;
                    final pj8 pj8Var = zq5VarO;
                    final Bitmap bitmap4 = bitmap3;
                    final String str = strI;
                    final String str2 = strI2;
                    final String str3 = strI3;
                    final boolean z5 = z4;
                    ky3.i(ll5VarB, rw.Y(1863027244, new v13() { // from class: nx3
                        @Override // defpackage.v13
                        public final Object l(Object obj5, Object obj6) {
                            lf1 lf1Var3 = (lf1) obj5;
                            int iIntValue5 = ((Integer) obj6).intValue();
                            b33 b33Var4 = (b33) lf1Var3;
                            if (b33Var4.S(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                                mp2 mp2Var = l68.c;
                                final pj8 pj8Var2 = pj8Var;
                                boolean zG3 = b33Var4.g(pj8Var2);
                                final String str4 = str;
                                boolean zG4 = zG3 | b33Var4.g(str4);
                                final String str5 = str2;
                                boolean zG5 = zG4 | b33Var4.g(str5);
                                final Bitmap bitmap5 = bitmap4;
                                boolean zI5 = zG5 | b33Var4.i(bitmap5);
                                final ew3 ew3Var6 = ew3Var5;
                                boolean zI6 = zI5 | b33Var4.i(ew3Var6);
                                final hn1 hn1Var3 = hn1Var2;
                                boolean zI7 = zI6 | b33Var4.i(hn1Var3);
                                final boolean z6 = z5;
                                boolean zH = zI7 | b33Var4.h(z6);
                                final int i12 = i11;
                                boolean zE = zH | b33Var4.e(i12);
                                final String str6 = str3;
                                boolean zG6 = zE | b33Var4.g(str6);
                                final ji8 ji8Var5 = ji8Var3;
                                boolean zI8 = zG6 | b33Var4.i(ji8Var5);
                                final tw3 tw3Var8 = tw3Var7;
                                boolean zI9 = zI8 | b33Var4.i(tw3Var8);
                                final float f2 = fMin;
                                boolean zD3 = zI9 | b33Var4.d(f2);
                                final zw3 zw3Var6 = zw3Var5;
                                boolean zI10 = zD3 | b33Var4.i(zw3Var6);
                                final uw3 uw3Var5 = uw3Var4;
                                boolean zI11 = zI10 | b33Var4.i(uw3Var5);
                                Object objP19 = b33Var4.P();
                                if (zI11 || objP19 == kf1.a) {
                                    final long j2 = j;
                                    final zq5 zq5Var6 = zq5Var4;
                                    final zq5 zq5Var7 = zq5Var5;
                                    final c86 c86Var4 = c86Var2;
                                    h13 h13Var = new h13() { // from class: qx3
                                        @Override // defpackage.h13
                                        public final Object b(Object obj7) {
                                            n92 n92Var = (n92) obj7;
                                            n92Var.getClass();
                                            ((Number) pj8Var2.getValue()).longValue();
                                            String str7 = str4;
                                            String str8 = str5;
                                            long j3 = j2;
                                            Bitmap bitmap6 = bitmap5;
                                            ew3 ew3Var7 = ew3Var6;
                                            hn1 hn1Var4 = hn1Var3;
                                            boolean z7 = z6;
                                            int i13 = i12;
                                            String str9 = str6;
                                            ji8 ji8Var6 = ji8Var5;
                                            zq5 zq5Var8 = zq5Var6;
                                            zq5 zq5Var9 = zq5Var7;
                                            c86 c86Var5 = c86Var4;
                                            tw3 tw3Var9 = tw3Var8;
                                            ky3.l(str7, str8, j3, bitmap6, ew3Var7, hn1Var4, z7, i13, str9, ji8Var6, zq5Var8, zq5Var9, c86Var5, tw3Var9, 1.0f);
                                            tw3Var9.J = Float.NaN;
                                            Canvas canvasB = xf.b(n92Var.H0().z());
                                            canvasB.save();
                                            canvasB.translate(Float.intBitsToFloat((int) (n92Var.b() >> 32)) / 2.0f, Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) / 2.0f);
                                            float f3 = f2;
                                            canvasB.scale(f3, f3);
                                            uw3 uw3Var6 = uw3Var5;
                                            RectF rectF2 = uw3Var6.q;
                                            zw3Var6.a(canvasB, uw3Var6, tw3Var9, rectF2.centerX(), rectF2.centerY(), ew3Var7.d / 100.0f);
                                            canvasB.restore();
                                            return dj9.a;
                                        }
                                    };
                                    b33Var4.k0(h13Var);
                                    objP19 = h13Var;
                                }
                                l80.a(mp2Var, (h13) objP19, b33Var4, 6);
                            } else {
                                b33Var4.V();
                            }
                            return dj9.a;
                        }
                    }, b33Var3), b33Var3, 48);
                    return dj9Var;
                }
            };
            ew3Var2 = ew3Var;
            b33Var = b33Var2;
            st3.c(ll5VarF, null, rw.Y(1508062845, x13Var, b33Var), b33Var, 3072, 6);
        } else {
            ew3Var2 = ew3Var;
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w0(ew3Var2, i, (byte) 17);
        }
    }

    public static final void l(String str, String str2, long j, Bitmap bitmap, ew3 ew3Var, hn1 hn1Var, boolean z, int i, String str3, ji8 ji8Var, zq5 zq5Var, zq5 zq5Var2, c86 c86Var, tw3 tw3Var, float f) {
        tw3Var.a = f;
        tw3Var.e = SystemClock.uptimeMillis();
        tw3Var.c = ((Boolean) zq5Var.getValue()).booleanValue();
        tw3Var.d = ((Boolean) zq5Var.getValue()).booleanValue() ? 1.0f : 0.0f;
        str.getClass();
        tw3Var.g = str;
        str2.getClass();
        tw3Var.h = str2;
        tw3Var.i = u06.n(str, " - ", str2);
        tw3Var.F = j;
        tw3Var.j = bitmap;
        tw3Var.p = n72.W(ew3Var, hn1Var, z, i, (Boolean) zq5Var2.getValue());
        tw3Var.q = c86Var.h();
        tw3Var.r = 200000L;
        tw3Var.w = str3;
        tw3Var.x = str3.length() * 0.45f;
        tw3Var.E = true;
        tw3Var.A[2] = str3;
        tw3Var.D = ji8Var.d(SystemClock.uptimeMillis());
        tw3Var.f = !o42.f ? o42.d : ((((SystemClock.uptimeMillis() - o42.e) / 14000.0f) * 360.0f) + o42.d) % 360.0f;
        tw3Var.v = true;
    }

    public static final void m(final int i, final float f, final x31 x31Var, final int i2, final String str, final Integer num, final hl3 hl3Var, final h13 h13Var, final h13 h13Var2, lf1 lf1Var, final int i3) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1515040216);
        int i4 = i3 | (b33Var2.e(i) ? 4 : 2) | (b33Var2.d(f) ? 32 : 16) | (b33Var2.g(x31Var) ? 256 : 128) | (b33Var2.g(str) ? 16384 : 8192) | (b33Var2.g(hl3Var) ? 1048576 : 524288) | (b33Var2.i(h13Var) ? 8388608 : 4194304) | (b33Var2.i(h13Var2) ? 67108864 : 33554432);
        if (b33Var2.S(i4 & 1, (38282387 & i4) != 38282386)) {
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = wl1.i(f, b33Var2);
            }
            a86 a86Var = (a86) objP;
            Object objP2 = b33Var2.P();
            if (objP2 == zh0Var) {
                objP2 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP2);
            }
            b33Var = b33Var2;
            am7.i(un9.i(i, b33Var2), str, hl3Var, false, null, null, null, null, 0, 0, 0L, false, rw.Y(1232698776, new lx3(f, h13Var, x31Var, i2, h13Var2, (zq5) objP2, a86Var), b33Var2), b33Var, ((i4 >> 9) & 112) | ((i4 >> 12) & 896), 196608, 32760);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(i, f, x31Var, i2, str, num, hl3Var, h13Var, h13Var2, i3) { // from class: mx3
                public final /* synthetic */ int X;
                public final /* synthetic */ float Y;
                public final /* synthetic */ x31 Z;
                public final /* synthetic */ byte h0;
                public final /* synthetic */ String i0;
                public final /* synthetic */ Integer j0;
                public final /* synthetic */ hl3 k0;
                public final /* synthetic */ h13 l0;
                public final /* synthetic */ h13 m0;

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(3073);
                    ky3.m(this.X, this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static final void n(int i, h13 h13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-594677422);
        int i3 = (b33Var.e(i) ? 4 : 2) | i2 | (b33Var.i(h13Var) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            ll5 ll5VarM = l68.m(il5.b, 32.0f);
            fk7 fk7Var = hk7.a;
            ll5 ll5VarJ = bi1.j(bi1.h(rr5.B(ll5VarM, fk7Var), i << 32, oz.z), 1.0f, ((k76) b33Var.k(i89.a)).d, fk7Var);
            boolean z = ((i3 & 112) == 32) | ((i3 & 14) == 4);
            Object objP = b33Var.P();
            if (z || objP == kf1.a) {
                objP = new an3(h13Var, i, (byte) 2);
                b33Var.k0(objP);
            }
            de0.a(eh9.Z(ll5VarJ, false, null, null, (f13) objP, 15), b33Var, 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new tx3(i, i2, h13Var);
        }
    }

    public static final void o(final int i, final String str, final boolean z, final Integer num, boolean z2, final hl3 hl3Var, final h13 h13Var, lf1 lf1Var, final int i2, final int i3) {
        boolean z3;
        int i4;
        final boolean z4;
        boolean z5;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-78268094);
        int i5 = i2 | (b33Var.e(i) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i5 |= b33Var.g(str) ? 32 : 16;
        }
        int i6 = i5 | (b33Var.h(z) ? 256 : 128);
        int i7 = i3 & 16;
        if (i7 != 0) {
            i4 = i6 | 24576;
            z3 = z2;
        } else {
            z3 = z2;
            i4 = i6 | (b33Var.h(z3) ? 16384 : 8192);
        }
        int i8 = i4 | (b33Var.g(hl3Var) ? 131072 : 65536) | (b33Var.i(h13Var) ? 1048576 : 524288);
        boolean z6 = true;
        if (b33Var.S(i8 & 1, (598163 & i8) != 598162)) {
            if (i7 != 0) {
                z5 = true;
            } else {
                z5 = true;
                z6 = z3;
            }
            String strI = un9.i(i, b33Var);
            boolean z7 = ((i8 & 57344) == 16384 ? z5 : false) | ((3670016 & i8) == 1048576 ? z5 : false);
            Object objP = b33Var.P();
            if (z7 || objP == kf1.a) {
                objP = new e60(z6, (Object) h13Var, (byte) 8);
                b33Var.k0(objP);
            }
            int i9 = i8 >> 3;
            am7.n(strI, z, (h13) objP, str, hl3Var, z6, b33Var, (i9 & 57344) | (i9 & 112) | ((i8 << 6) & 7168) | ((i8 << 3) & 458752));
            z4 = z6;
        } else {
            b33Var.V();
            z4 = z3;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: jx3
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ky3.o(i, str, z, num, z4, hl3Var, h13Var, (lf1) obj, o42.t0(i2 | 1), i3);
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x0201, code lost:
    
        if (r7.q1(r8, r1, r0) != r3) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f0 A[PHI: r6 r7
      0x00f0: PHI (r6v6 ew3) = (r6v4 ew3), (r6v7 ew3) binds: [B:35:0x00ec, B:24:0x0090] A[DONT_GENERATE, DONT_INLINE]
      0x00f0: PHI (r7v6 aj0) = (r7v4 aj0), (r7v7 aj0) binds: [B:35:0x00ec, B:24:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0108 A[PHI: r6 r7
      0x0108: PHI (r6v8 ew3) = (r6v6 ew3), (r6v9 ew3) binds: [B:38:0x0104, B:23:0x0087] A[DONT_GENERATE, DONT_INLINE]
      0x0108: PHI (r7v8 aj0) = (r7v6 aj0), (r7v9 aj0) binds: [B:38:0x0104, B:23:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011b A[PHI: r6 r7
      0x011b: PHI (r6v10 ew3) = (r6v8 ew3), (r6v11 ew3) binds: [B:41:0x0117, B:22:0x007e] A[DONT_GENERATE, DONT_INLINE]
      0x011b: PHI (r7v10 aj0) = (r7v8 aj0), (r7v11 aj0) binds: [B:41:0x0117, B:22:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012e A[PHI: r6 r7
      0x012e: PHI (r6v12 ew3) = (r6v10 ew3), (r6v13 ew3) binds: [B:44:0x012a, B:21:0x0075] A[DONT_GENERATE, DONT_INLINE]
      0x012e: PHI (r7v12 aj0) = (r7v10 aj0), (r7v13 aj0) binds: [B:44:0x012a, B:21:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0141 A[PHI: r6 r7
      0x0141: PHI (r6v14 ew3) = (r6v12 ew3), (r6v15 ew3) binds: [B:47:0x013d, B:20:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r7v14 aj0) = (r7v12 aj0), (r7v15 aj0) binds: [B:47:0x013d, B:20:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x015a A[PHI: r6 r7
      0x015a: PHI (r6v16 ew3) = (r6v14 ew3), (r6v17 ew3) binds: [B:50:0x0156, B:19:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x015a: PHI (r7v16 aj0) = (r7v14 aj0), (r7v17 aj0) binds: [B:50:0x0156, B:19:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0173 A[PHI: r6 r7
      0x0173: PHI (r6v18 ew3) = (r6v16 ew3), (r6v19 ew3) binds: [B:53:0x016f, B:18:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x0173: PHI (r7v18 aj0) = (r7v16 aj0), (r7v19 aj0) binds: [B:53:0x016f, B:18:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x018c A[PHI: r6 r7
      0x018c: PHI (r6v20 ew3) = (r6v18 ew3), (r6v21 ew3) binds: [B:56:0x0188, B:17:0x0051] A[DONT_GENERATE, DONT_INLINE]
      0x018c: PHI (r7v20 aj0) = (r7v18 aj0), (r7v21 aj0) binds: [B:56:0x0188, B:17:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a4 A[PHI: r6 r7
      0x01a4: PHI (r6v22 ew3) = (r6v20 ew3), (r6v23 ew3) binds: [B:59:0x01a1, B:16:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x01a4: PHI (r7v22 aj0) = (r7v20 aj0), (r7v23 aj0) binds: [B:59:0x01a1, B:16:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01bc A[PHI: r6 r7
      0x01bc: PHI (r6v24 ew3) = (r6v22 ew3), (r6v25 ew3) binds: [B:62:0x01b9, B:15:0x003f] A[DONT_GENERATE, DONT_INLINE]
      0x01bc: PHI (r7v24 aj0) = (r7v22 aj0), (r7v25 aj0) binds: [B:62:0x01b9, B:15:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01d4 A[PHI: r6 r7
      0x01d4: PHI (r6v26 ew3) = (r6v24 ew3), (r6v27 ew3) binds: [B:65:0x01d1, B:14:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x01d4: PHI (r7v26 aj0) = (r7v24 aj0), (r7v27 aj0) binds: [B:65:0x01d1, B:14:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ec A[PHI: r6 r7
      0x01ec: PHI (r6v28 ew3) = (r6v26 ew3), (r6v32 ew3) binds: [B:68:0x01e9, B:13:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x01ec: PHI (r7v28 aj0) = (r7v26 aj0), (r7v29 aj0) binds: [B:68:0x01e9, B:13:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object p(aj0 aj0Var, ew3 ew3Var, fk1 fk1Var) {
        jy3 jy3Var;
        du6 du6Var;
        Float f;
        aj0 aj0Var2;
        ew3 ew3Var2;
        du6 du6Var2;
        Boolean boolValueOf;
        du6 du6Var3;
        Float f2;
        du6 du6Var4;
        k53 k53Var;
        du6 du6Var5;
        sg2 sg2Var;
        du6 du6Var6;
        lh2 lh2Var;
        du6 du6Var7;
        Integer num;
        du6 du6Var8;
        Integer num2;
        du6 du6Var9;
        Integer num3;
        du6 du6Var10;
        Integer num4;
        du6 du6Var11;
        Float f3;
        du6 du6Var12;
        Integer num5;
        du6 du6Var13;
        Float f4;
        if (fk1Var instanceof jy3) {
            jy3Var = (jy3) fk1Var;
            int i = jy3Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                jy3Var.k0 = i - Integer.MIN_VALUE;
            } else {
                jy3Var = new jy3(fk1Var);
            }
        }
        Object obj = jy3Var.j0;
        int i2 = jy3Var.k0;
        jm1 jm1Var = jm1.X;
        switch (i2) {
            case 0:
                x32.R(obj);
                du6 du6Var14 = vw3.b;
                ly3 ly3Var = ew3Var.b;
                jy3Var.h0 = aj0Var;
                jy3Var.i0 = ew3Var;
                jy3Var.k0 = 1;
                if (aj0Var.q1(du6Var14, ly3Var, jy3Var) != jm1Var) {
                    du6Var = vw3.d;
                    f = new Float(ew3Var.d);
                    jy3Var.h0 = aj0Var;
                    jy3Var.i0 = ew3Var;
                    jy3Var.k0 = 2;
                    if (aj0Var.q1(du6Var, f, jy3Var) != jm1Var) {
                        ew3 ew3Var3 = ew3Var;
                        aj0Var2 = aj0Var;
                        ew3Var2 = ew3Var3;
                        du6Var2 = vw3.m;
                        boolValueOf = Boolean.valueOf(ew3Var2.m);
                        jy3Var.h0 = aj0Var2;
                        jy3Var.i0 = ew3Var2;
                        jy3Var.k0 = 3;
                        if (aj0Var2.q1(du6Var2, boolValueOf, jy3Var) != jm1Var) {
                            du6Var3 = vw3.n;
                            f2 = new Float(ew3Var2.n);
                            jy3Var.h0 = aj0Var2;
                            jy3Var.i0 = ew3Var2;
                            jy3Var.k0 = 4;
                            if (aj0Var2.q1(du6Var3, f2, jy3Var) != jm1Var) {
                                du6Var4 = vw3.o;
                                k53Var = ew3Var2.o;
                                jy3Var.h0 = aj0Var2;
                                jy3Var.i0 = ew3Var2;
                                jy3Var.k0 = 5;
                                if (aj0Var2.q1(du6Var4, k53Var, jy3Var) != jm1Var) {
                                    du6Var5 = vw3.y;
                                    sg2Var = ew3Var2.y;
                                    jy3Var.h0 = aj0Var2;
                                    jy3Var.i0 = ew3Var2;
                                    jy3Var.k0 = 6;
                                    if (aj0Var2.q1(du6Var5, sg2Var, jy3Var) != jm1Var) {
                                        du6Var6 = vw3.x;
                                        lh2Var = ew3Var2.x;
                                        jy3Var.h0 = aj0Var2;
                                        jy3Var.i0 = ew3Var2;
                                        jy3Var.k0 = 7;
                                        if (aj0Var2.q1(du6Var6, lh2Var, jy3Var) != jm1Var) {
                                            du6Var7 = vw3.g;
                                            num = new Integer(ew3Var2.g);
                                            jy3Var.h0 = aj0Var2;
                                            jy3Var.i0 = ew3Var2;
                                            jy3Var.k0 = 8;
                                            if (aj0Var2.q1(du6Var7, num, jy3Var) != jm1Var) {
                                                du6Var8 = vw3.h;
                                                num2 = new Integer(ew3Var2.h);
                                                jy3Var.h0 = aj0Var2;
                                                jy3Var.i0 = ew3Var2;
                                                jy3Var.k0 = 9;
                                                if (aj0Var2.q1(du6Var8, num2, jy3Var) != jm1Var) {
                                                    du6Var9 = vw3.i;
                                                    num3 = new Integer(ew3Var2.i);
                                                    jy3Var.h0 = aj0Var2;
                                                    jy3Var.i0 = ew3Var2;
                                                    jy3Var.k0 = 10;
                                                    if (aj0Var2.q1(du6Var9, num3, jy3Var) != jm1Var) {
                                                        du6Var10 = vw3.j;
                                                        num4 = new Integer(ew3Var2.j);
                                                        jy3Var.h0 = aj0Var2;
                                                        jy3Var.i0 = ew3Var2;
                                                        jy3Var.k0 = 11;
                                                        if (aj0Var2.q1(du6Var10, num4, jy3Var) != jm1Var) {
                                                            du6Var11 = vw3.k;
                                                            f3 = new Float(ew3Var2.k);
                                                            jy3Var.h0 = aj0Var2;
                                                            jy3Var.i0 = ew3Var2;
                                                            jy3Var.k0 = 12;
                                                            if (aj0Var2.q1(du6Var11, f3, jy3Var) != jm1Var) {
                                                                du6Var12 = vw3.l;
                                                                num5 = new Integer(ew3Var2.l);
                                                                jy3Var.h0 = aj0Var2;
                                                                jy3Var.i0 = ew3Var2;
                                                                jy3Var.k0 = 13;
                                                                if (aj0Var2.q1(du6Var12, num5, jy3Var) != jm1Var) {
                                                                    du6Var13 = vw3.e;
                                                                    f4 = new Float(ew3Var2.e);
                                                                    jy3Var.h0 = aj0Var2;
                                                                    jy3Var.i0 = ew3Var2;
                                                                    jy3Var.k0 = 14;
                                                                    if (aj0Var2.q1(du6Var13, f4, jy3Var) != jm1Var) {
                                                                        du6 du6Var15 = vw3.f;
                                                                        Float f5 = new Float(ew3Var2.f);
                                                                        jy3Var.h0 = null;
                                                                        jy3Var.i0 = null;
                                                                        jy3Var.k0 = 15;
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return jm1Var;
            case 1:
                ew3Var = jy3Var.i0;
                aj0Var = jy3Var.h0;
                x32.R(obj);
                du6Var = vw3.d;
                f = new Float(ew3Var.d);
                jy3Var.h0 = aj0Var;
                jy3Var.i0 = ew3Var;
                jy3Var.k0 = 2;
                if (aj0Var.q1(du6Var, f, jy3Var) != jm1Var) {
                }
                return jm1Var;
            case 2:
                ew3Var2 = jy3Var.i0;
                aj0Var2 = jy3Var.h0;
                x32.R(obj);
                du6Var2 = vw3.m;
                boolValueOf = Boolean.valueOf(ew3Var2.m);
                jy3Var.h0 = aj0Var2;
                jy3Var.i0 = ew3Var2;
                jy3Var.k0 = 3;
                if (aj0Var2.q1(du6Var2, boolValueOf, jy3Var) != jm1Var) {
                }
                return jm1Var;
            case 3:
                ew3Var2 = jy3Var.i0;
                aj0Var2 = jy3Var.h0;
                x32.R(obj);
                du6Var3 = vw3.n;
                f2 = new Float(ew3Var2.n);
                jy3Var.h0 = aj0Var2;
                jy3Var.i0 = ew3Var2;
                jy3Var.k0 = 4;
                if (aj0Var2.q1(du6Var3, f2, jy3Var) != jm1Var) {
                }
                return jm1Var;
            case 4:
                ew3Var2 = jy3Var.i0;
                aj0Var2 = jy3Var.h0;
                x32.R(obj);
                du6Var4 = vw3.o;
                k53Var = ew3Var2.o;
                jy3Var.h0 = aj0Var2;
                jy3Var.i0 = ew3Var2;
                jy3Var.k0 = 5;
                if (aj0Var2.q1(du6Var4, k53Var, jy3Var) != jm1Var) {
                }
                return jm1Var;
            case 5:
                ew3Var2 = jy3Var.i0;
                aj0Var2 = jy3Var.h0;
                x32.R(obj);
                du6Var5 = vw3.y;
                sg2Var = ew3Var2.y;
                jy3Var.h0 = aj0Var2;
                jy3Var.i0 = ew3Var2;
                jy3Var.k0 = 6;
                if (aj0Var2.q1(du6Var5, sg2Var, jy3Var) != jm1Var) {
                }
                return jm1Var;
            case 6:
                ew3Var2 = jy3Var.i0;
                aj0Var2 = jy3Var.h0;
                x32.R(obj);
                du6Var6 = vw3.x;
                lh2Var = ew3Var2.x;
                jy3Var.h0 = aj0Var2;
                jy3Var.i0 = ew3Var2;
                jy3Var.k0 = 7;
                if (aj0Var2.q1(du6Var6, lh2Var, jy3Var) != jm1Var) {
                }
                return jm1Var;
            case 7:
                ew3Var2 = jy3Var.i0;
                aj0Var2 = jy3Var.h0;
                x32.R(obj);
                du6Var7 = vw3.g;
                num = new Integer(ew3Var2.g);
                jy3Var.h0 = aj0Var2;
                jy3Var.i0 = ew3Var2;
                jy3Var.k0 = 8;
                if (aj0Var2.q1(du6Var7, num, jy3Var) != jm1Var) {
                }
                return jm1Var;
            case 8:
                ew3Var2 = jy3Var.i0;
                aj0Var2 = jy3Var.h0;
                x32.R(obj);
                du6Var8 = vw3.h;
                num2 = new Integer(ew3Var2.h);
                jy3Var.h0 = aj0Var2;
                jy3Var.i0 = ew3Var2;
                jy3Var.k0 = 9;
                if (aj0Var2.q1(du6Var8, num2, jy3Var) != jm1Var) {
                }
                return jm1Var;
            case 9:
                ew3Var2 = jy3Var.i0;
                aj0Var2 = jy3Var.h0;
                x32.R(obj);
                du6Var9 = vw3.i;
                num3 = new Integer(ew3Var2.i);
                jy3Var.h0 = aj0Var2;
                jy3Var.i0 = ew3Var2;
                jy3Var.k0 = 10;
                if (aj0Var2.q1(du6Var9, num3, jy3Var) != jm1Var) {
                }
                return jm1Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ew3Var2 = jy3Var.i0;
                aj0Var2 = jy3Var.h0;
                x32.R(obj);
                du6Var10 = vw3.j;
                num4 = new Integer(ew3Var2.j);
                jy3Var.h0 = aj0Var2;
                jy3Var.i0 = ew3Var2;
                jy3Var.k0 = 11;
                if (aj0Var2.q1(du6Var10, num4, jy3Var) != jm1Var) {
                }
                return jm1Var;
            case DictionaryEntry.READING /* 11 */:
                ew3Var2 = jy3Var.i0;
                aj0Var2 = jy3Var.h0;
                x32.R(obj);
                du6Var11 = vw3.k;
                f3 = new Float(ew3Var2.k);
                jy3Var.h0 = aj0Var2;
                jy3Var.i0 = ew3Var2;
                jy3Var.k0 = 12;
                if (aj0Var2.q1(du6Var11, f3, jy3Var) != jm1Var) {
                }
                return jm1Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ew3Var2 = jy3Var.i0;
                aj0Var2 = jy3Var.h0;
                x32.R(obj);
                du6Var12 = vw3.l;
                num5 = new Integer(ew3Var2.l);
                jy3Var.h0 = aj0Var2;
                jy3Var.i0 = ew3Var2;
                jy3Var.k0 = 13;
                if (aj0Var2.q1(du6Var12, num5, jy3Var) != jm1Var) {
                }
                return jm1Var;
            case 13:
                ew3Var2 = jy3Var.i0;
                aj0Var2 = jy3Var.h0;
                x32.R(obj);
                du6Var13 = vw3.e;
                f4 = new Float(ew3Var2.e);
                jy3Var.h0 = aj0Var2;
                jy3Var.i0 = ew3Var2;
                jy3Var.k0 = 14;
                if (aj0Var2.q1(du6Var13, f4, jy3Var) != jm1Var) {
                }
                return jm1Var;
            case 14:
                ew3Var2 = jy3Var.i0;
                aj0Var2 = jy3Var.h0;
                x32.R(obj);
                du6 du6Var152 = vw3.f;
                Float f52 = new Float(ew3Var2.f);
                jy3Var.h0 = null;
                jy3Var.i0 = null;
                jy3Var.k0 = 15;
                break;
            case 15:
                x32.R(obj);
                return dj9.a;
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    public static final ew3 q(bv6 bv6Var, ew3 ew3Var) {
        ly3 ly3Var = ly3.X;
        k53 k53Var = k53.X;
        ew3 ew3VarA = ew3.a(ew3Var, ly3Var, 0.0f, 100.0f, 60.0f, 70.0f, -14012350, -16052973, 0, -1.0f, 0, true, 60.0f, k53Var, 0.0f, 0.0f, 0.0f, lh2.X, sg2.X, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -25198587, 16383);
        int iOrdinal = bv6Var.ordinal();
        if (iOrdinal == 0) {
            return ew3VarA;
        }
        k53 k53Var2 = k53.Z;
        sg2 sg2Var = sg2.Y;
        if (iOrdinal == 1) {
            return ew3.a(ew3VarA, ly3.Y, 0.0f, 96.0f, 0.0f, 0.0f, 0, 0, 0, 0.0f, 0, false, 35.0f, k53Var2, 0.0f, 0.0f, 0.0f, null, sg2Var, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -16801803, 16383);
        }
        lh2 lh2Var = lh2.Z;
        if (iOrdinal == 2) {
            return ew3.a(ew3VarA, ly3.Z, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0.0f, 0, false, 100.0f, k53Var, 0.0f, 0.0f, 0.0f, lh2Var, sg2Var, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -25190403, 16383);
        }
        if (iOrdinal == 3) {
            return ew3.a(ew3VarA, null, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0.0f, 0, false, 0.0f, null, 0.0f, 0.0f, 0.0f, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -4097, 16383);
        }
        if (iOrdinal == 4) {
            return ew3.a(ew3VarA, ly3.i0, 0.0f, 0.0f, 70.0f, 85.0f, 0, 0, 0, 0.0f, 0, false, 45.0f, k53Var, 0.0f, 0.0f, 0.0f, null, sg2Var, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -16805939, 16383);
        }
        if (iOrdinal == 5) {
            return ew3.a(ew3VarA, ly3.j0, 0.0f, 0.0f, 0.0f, 40.0f, -16117988, -16447731, -14489857, 1.0f, -14489857, false, 80.0f, k53Var2, 0.0f, 0.0f, 0.0f, lh2Var, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -8416995, 16383);
        }
        k91.d();
        return null;
    }

    public static final Bitmap r() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(128, 128, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 128.0f, 128.0f, new int[]{-41054, -7709441, -13642776}, (float[]) null, tileMode));
        canvas.drawRect(0.0f, 0.0f, 128.0f, 128.0f, paint);
        paint.setShader(new RadialGradient(44.0f, 40.0f, 46.0f, 1728053247, 16777215, tileMode));
        canvas.drawCircle(44.0f, 40.0f, 46.0f, paint);
        return bitmapCreateBitmap;
    }
}
