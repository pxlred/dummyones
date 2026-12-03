package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.time.DayOfWeek;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class y97 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ y97(aj0 aj0Var, du6 du6Var, zq5 zq5Var, a86 a86Var) {
        this.X = (byte) 7;
        this.Y = zq5Var;
        this.Z = a86Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        nu7 nu7Var;
        byte b = 14;
        byte b2 = 3;
        byte b3 = 4;
        byte b4 = 25;
        byte b5 = 7;
        ek1 ek1Var = null;
        boolean z = true;
        switch (this.X) {
            case 0:
                c87 c87Var = (c87) this.Y;
                ld2 ld2Var = (ld2) this.Z;
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                HashMap map = j87.a;
                j87.a(n92Var, c87Var, ld2Var, 0L, f68.b(n92Var.b()), 0.0f, 0.0f, 112);
                return dj9.a;
            case 1:
                zc7 zc7Var = (zc7) this.Y;
                a86 a86Var = (a86) this.Z;
                long jLongValue = ((Long) obj).longValue();
                if (zc7Var.X >= 0) {
                    float fH = (((jLongValue - zc7Var.X) / 1000000.0f) / 5500.0f) + a86Var.h();
                    a86Var.i(fH <= 1.0f ? fH : 1.0f);
                }
                zc7Var.X = jLongValue;
                return dj9.a;
            case 2:
                ya7 ya7Var = (ya7) this.Y;
                za7 za7Var = (za7) this.Z;
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                return Long.valueOf(ya7Var.b.g0(pm7Var, za7Var));
            case 3:
                ei4 ei4Var = (ei4) this.Y;
                xa7 xa7Var = (xa7) this.Z;
                ((k42) obj).getClass();
                u uVar = new u(xa7Var, b2);
                ei4Var.a(uVar);
                return new e0(ei4Var, uVar, b);
            case 4:
                fg1 fg1Var = (fg1) this.Y;
                uq5 uq5Var = (uq5) this.Z;
                fg1Var.z(obj);
                if (uq5Var != null) {
                    uq5Var.a(obj);
                }
                return dj9.a;
            case 5:
                fc7 fc7Var = (fc7) this.Y;
                Throwable th = (Throwable) this.Z;
                Throwable th2 = (Throwable) obj;
                synchronized (fc7Var.c) {
                    if (th == null) {
                        th = null;
                    } else if (th2 != null) {
                        try {
                            if (th2 instanceof CancellationException) {
                                th2 = null;
                            }
                            if (th2 != null) {
                                x32.e(th, th2);
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    fc7Var.e = th;
                    sj8 sj8Var = fc7Var.u;
                    cc7 cc7Var = cc7.X;
                    sj8Var.getClass();
                    sj8Var.n(null, cc7Var);
                }
                return dj9.a;
            case 6:
                aj0 aj0Var = (aj0) this.Y;
                du6 du6Var = (du6) this.Z;
                Float f = (Float) obj;
                f.floatValue();
                aj0Var.c1(du6Var, f);
                return dj9.a;
            case 7:
                zq5 zq5Var = (zq5) this.Y;
                a86 a86Var2 = (a86) this.Z;
                float fFloatValue = ((Float) obj).floatValue();
                zq5Var.setValue(Boolean.TRUE);
                a86Var2.i(fFloatValue);
                return dj9.a;
            case 8:
                iq2 iq2Var = (iq2) this.Y;
                Object obj2 = this.Z;
                ((k42) obj).getClass();
                return new e0((Object) iq2Var, obj2, (byte) 15);
            case 9:
                ud6 ud6Var = (ud6) this.Y;
                km7 km7Var = (km7) this.Z;
                td6 td6Var = (td6) obj;
                td6Var.getClass();
                td6.G(td6Var, ud6Var, 0, 0, new cm7(km7Var, (byte) 2), 4);
                return dj9.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                cr7 cr7Var = (cr7) this.Y;
                er7 er7Var = (er7) this.Z;
                v72 v72Var = (v72) obj;
                float f2 = v72Var.b ? -1.0f : 1.0f;
                long j = v72Var.a;
                cr7Var.a(1, dy5.g(er7Var.d == q26.Y ? dy5.a(j, 0.0f, 1) : dy5.a(j, 0.0f, 2), f2));
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                lr7 lr7Var = (lr7) this.Y;
                wr7 wr7Var = (wr7) this.Z;
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                lr7Var.b.U(pm7Var2, wr7Var);
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                j32 j32Var = (j32) this.Y;
                ny3 ny3Var = (ny3) this.Z;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                List list = j32Var.c;
                lb4Var.c0(list.size(), new ls7(new vo7(b4), list, b5), new vv4(list, (byte) 17), new ce1(802480018, true, new xc(list, ny3Var, b3)));
                return dj9.a;
            case 13:
                bq bqVar = (bq) this.Y;
                tr7 tr7Var = (tr7) this.Z;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                bqVar.e.c1(vr7.a, zBooleanValue ? qs7.Y : qs7.X);
                if (zBooleanValue) {
                    tr7Var.i();
                } else {
                    tr7Var.g();
                }
                return dj9.a;
            case 14:
                bi4 bi4Var = (bi4) this.Y;
                xu2 xu2Var = (xu2) this.Z;
                ((k42) obj).getClass();
                u uVar2 = new u((Object) xu2Var, (byte) 5);
                bi4Var.g().a(uVar2);
                return new e0((Object) bi4Var, (Object) uVar2, (byte) 16);
            case 15:
                rr5.Y((im1) this.Y, null, lm1.h0, new ub7((e31) this.Z, (cp) obj, ek1Var, b5), 1);
                return dj9.a;
            case 16:
                pv7 pv7Var = (pv7) this.Y;
                h13 h13Var = (h13) this.Z;
                nu7 nu7Var2 = (nu7) obj;
                pv7Var.o(nu7Var2);
                h13Var.b(nu7Var2);
                return dj9.a;
            case 17:
                pv7 pv7Var2 = (pv7) this.Y;
                Context context = (Context) this.Z;
                t39 t39Var = (t39) obj;
                t39Var.a();
                lq5 lq5Var = t39Var.a;
                d49 d49Var = d49.Autofill;
                boolean zK = pv7Var2.k();
                ru7 ru7Var = new ru7(pv7Var2, b5);
                Resources resources = context.getResources();
                rv7 rv7Var = new rv7(ru7Var, null, (byte) 0);
                if (zK) {
                    lq5Var.a(new c49(sg0.t, resources.getString(R.string.copy), R.attr.actionModeCopyDrawable, rv7Var));
                }
                d49 d49Var2 = d49.Autofill;
                hw7 hw7Var = pv7Var2.X;
                ArrayList arrayListE = hw7Var.e(pv7Var2.m());
                if (!arrayListE.isEmpty()) {
                    int size = arrayListE.size();
                    for (int i = 0; i < size; i++) {
                        zo5 zo5Var = (zo5) arrayListE.get(i);
                        cp cpVarE = zo5Var.e();
                        if (cpVarE.Y.length() != 0 && ((nu7Var = (nu7) hw7Var.a().e(zo5Var.a)) == null || Math.abs(nu7Var.a.b - nu7Var.b.b) != cpVarE.Y.length())) {
                            z = false;
                        }
                    }
                }
                ru7 ru7Var2 = new ru7(pv7Var2, (byte) 8);
                ru7 ru7Var3 = new ru7(pv7Var2, (byte) 9);
                Resources resources2 = context.getResources();
                rv7 rv7Var2 = new rv7(ru7Var3, ru7Var2, (byte) 0);
                if (!z) {
                    lq5Var.a(new c49(sg0.v, resources2.getString(R.string.selectAll), R.attr.actionModeSelectAllDrawable, rv7Var2));
                }
                t39Var.a();
                return dj9.a;
            case 18:
                ((h13) this.Y).b(((dg2) this.Z).get(((Integer) obj).intValue()));
                return dj9.a;
            case 19:
                ((h13) this.Y).b(((List) this.Z).get(((Integer) obj).intValue()));
                return dj9.a;
            case 20:
                ((a28) this.Y).r.i(((Number) ((List) this.Z).get(((Integer) obj).intValue())).longValue());
                return dj9.a;
            case 21:
                ys9 ys9Var = (ys9) this.Y;
                a86 a86Var3 = (a86) this.Z;
                n92 n92Var2 = (n92) obj;
                n92Var2.getClass();
                if (ys9Var != null) {
                    ys9Var.b(xf.b(n92Var2.H0().z()), a86Var3.h());
                }
                return dj9.a;
            case 22:
                aj0 aj0Var2 = (aj0) this.Y;
                qk7 qk7Var = (qk7) this.Z;
                im1 im1Var = (im1) obj;
                im1Var.getClass();
                return new vu4(im1Var, new ll(aj0Var2, qk7Var, ek1Var, b));
            case 23:
                td6.G((td6) obj, (ud6) this.Y, 0, 0, ((f58) this.Z).G0, 4);
                return dj9.a;
            case 24:
                Locale locale = (Locale) this.Y;
                u68 u68Var = (u68) this.Z;
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                locale.getClass();
                String displayName = DayOfWeek.of(iIntValue).getDisplayName(TextStyle.SHORT, locale);
                displayName.getClass();
                h78 h78Var = (h78) u68Var.f.get(num);
                if (h78Var == null) {
                    h78Var = new h78();
                }
                return u06.n(displayName, " ", h78Var.a());
            case 25:
                vb8 vb8Var = (vb8) this.Y;
                xb8 xb8Var = (xb8) this.Z;
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                vb8Var.b.U(pm7Var3, xb8Var);
                return dj9.a;
            case 26:
                vb8 vb8Var2 = (vb8) this.Y;
                ArrayList arrayList = (ArrayList) this.Z;
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                vb8Var2.b.T(pm7Var4, arrayList);
                return dj9.a;
            case 27:
                f13 f13Var = (f13) this.Y;
                q50 q50Var = (q50) this.Z;
                n92 n92Var3 = (n92) obj;
                rf8 rf8Var = rf8.a;
                n92Var3.getClass();
                float fFloatValue2 = ((Number) f13Var.a()).floatValue();
                float[] fArr = new float[3];
                for (int i2 = 0; i2 < 3; i2++) {
                    fArr[i2] = rf8.e.e(v62.A((fFloatValue2 - ((i2 * 70.0f) + 140.0f)) / 520.0f, 0.0f, 1.0f));
                }
                mj7.w0(n92Var3, q50Var, Float.intBitsToFloat((int) (n92Var3.b() & 4294967295L)) / 373.0f, 0L, rf8.d.e(um2.a(fFloatValue2, 0.0f, 520.0f, 0.0f, 1.0f)), fArr, 36);
                return dj9.a;
            case 28:
                List list2 = (List) this.Y;
                oj8 oj8Var = (oj8) this.Z;
                Throwable th4 = (Throwable) obj;
                if (th4 != null) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        ((ed1) it.next()).q0(th4);
                    }
                } else {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        ((ed1) it2.next()).X(dj9.a);
                    }
                }
                synchronized (oj8Var.h0) {
                    oj8Var.j0.removeAll(list2);
                }
                return dj9.a;
            default:
                pj8 pj8Var = (pj8) this.Y;
                h13 h13Var2 = (h13) this.Z;
                lb4 lb4Var2 = (lb4) obj;
                lb4Var2.getClass();
                List list3 = (List) pj8Var.getValue();
                lb4Var2.c0(list3.size(), new ls7(new hg8((byte) 6), list3, (byte) 19), new vv4(list3, (byte) 25), new ce1(802480018, true, new ji2(list3, h13Var2, b3)));
                return dj9.a;
        }
    }

    public /* synthetic */ y97(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }
}
