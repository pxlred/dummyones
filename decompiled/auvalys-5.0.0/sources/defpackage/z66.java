package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.view.MotionEvent;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class z66 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ z66(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        Bitmap bitmap;
        qc7 qc7Var;
        float f;
        byte b = 2;
        bc0 bc0VarD = null;
        int i = 0;
        switch (this.X) {
            case 0:
                a76 a76Var = (a76) this.Y;
                ArrayList arrayList = (ArrayList) this.Z;
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                a76Var.c.e0(pm7Var, arrayList);
                return dj9.a;
            case 1:
                b86 b86Var = (b86) this.Y;
                b86 b86Var2 = (b86) this.Z;
                us3 us3Var = (us3) obj;
                b86Var.i((int) (us3Var.a & 4294967295L));
                b86Var2.i((int) (us3Var.a >> 32));
                return dj9.a;
            case 2:
                za6 za6Var = (za6) this.Y;
                ArrayList arrayList2 = (ArrayList) this.Z;
                qq5 qq5Var = (qq5) obj;
                qq5Var.getClass();
                if (za6Var != null) {
                    ArrayList arrayListZ1 = i81.z1(lb6.c, za6Var.c());
                    int size = arrayListZ1.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = arrayListZ1.get(i2);
                        i2++;
                        g76 g76Var = (g76) obj2;
                        du6 du6Var = (du6) g76Var.X;
                        Boolean bool = (Boolean) g76Var.Y;
                        bool.getClass();
                        du6Var.d.l(qq5Var, bool);
                    }
                    lb6.a.d.l(qq5Var, bb6.i0);
                }
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    gu6 gu6Var = (gu6) obj3;
                    gu6Var.getClass();
                    qq5Var.b();
                    qq5Var.a.remove(gu6Var);
                }
                return dj9.a;
            case 3:
                bb6 bb6Var = (bb6) this.Y;
                za6 za6Var2 = (za6) this.Z;
                qq5 qq5Var2 = (qq5) obj;
                if (bb6Var == bb6.i0) {
                    ArrayList arrayListZ12 = i81.z1(lb6.c, za6Var2.c());
                    int size3 = arrayListZ12.size();
                    while (i < size3) {
                        Object obj4 = arrayListZ12.get(i);
                        i++;
                        g76 g76Var2 = (g76) obj4;
                        du6 du6Var2 = (du6) g76Var2.X;
                        Boolean bool2 = (Boolean) g76Var2.Y;
                        bool2.getClass();
                        du6Var2.d.l(qq5Var2, bool2);
                    }
                }
                lb6.a.d.l(qq5Var2, bb6Var);
                return dj9.a;
            case 4:
                bb6 bb6Var2 = (bb6) this.Y;
                vy2 vy2Var = (vy2) this.Z;
                qq5 qq5Var3 = (qq5) obj;
                lb6.d.d.l(qq5Var3, bb6Var2);
                lb6.e.d.l(qq5Var3, Float.valueOf(vy2Var.f));
                lb6.f.d.l(qq5Var3, Float.valueOf(vy2Var.e));
                return dj9.a;
            case 5:
                md6 md6Var = (md6) this.Y;
                nd6 nd6Var = (nd6) this.Z;
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                md6Var.b.U(pm7Var2, nd6Var);
                return dj9.a;
            case 6:
                ej6 ej6Var = (ej6) this.Y;
                pj8 pj8Var = (pj8) this.Z;
                qc7 qc7Var2 = (qc7) obj;
                qc7Var2.getClass();
                um umVar = ej6Var.b;
                if (!umVar.f() && ((Number) umVar.e()).floatValue() == 0.0f && ((Boolean) pj8Var.getValue()).booleanValue()) {
                    ej6Var.j = qc7Var2;
                }
                return dj9.a;
            case 7:
                ej6 ej6Var2 = (ej6) this.Y;
                sr2 sr2Var = (sr2) this.Z;
                n92 n92Var = (n92) obj;
                dj9 dj9Var = dj9.a;
                n92Var.getClass();
                if (ej6Var2.c() && (bitmap = ej6Var2.q) != null && (qc7Var = ej6Var2.j) != null) {
                    float f2 = qc7Var.b;
                    float f3 = qc7Var.d;
                    float f4 = qc7Var.a;
                    float f5 = qc7Var.c;
                    qc7 qc7Var3 = ej6Var2.r;
                    if (qc7Var3 != null) {
                        float fA = v62.A(((Number) ej6Var2.b.e()).floatValue(), 0.0f, 1.0f);
                        float f6 = 1.0f - fA;
                        float f7 = 1.0f - (f6 * f6);
                        float f8 = f5 - f4;
                        float fC = zi6.c(f8, qc7Var3.c - qc7Var3.a, f7);
                        float f9 = fC < 1.0f ? 1.0f : fC;
                        float f10 = f3 - f2;
                        float fC2 = zi6.c(f10, qc7Var3.d - qc7Var3.b, f7);
                        if (fC2 < 1.0f) {
                            fC2 = 1.0f;
                        }
                        float fC3 = zi6.c(Float.intBitsToFloat((int) (qc7Var.c() >> 32)), Float.intBitsToFloat((int) (qc7Var3.c() >> 32)), 1.0f - ((float) Math.pow(f6, 2.200000047683716d))) - Float.intBitsToFloat((int) (sr2Var.a >> 32));
                        float fC4 = zi6.c(Float.intBitsToFloat((int) (qc7Var.c() & 4294967295L)), Float.intBitsToFloat((int) (qc7Var3.c() & 4294967295L)), (float) Math.pow(fA, 1.5d)) - Float.intBitsToFloat((int) (sr2Var.a & 4294967295L));
                        float fS = fA < 0.88f ? 1.0f : 1.0f - k02.S((fA - 0.88f) / 0.12f);
                        if (fS <= 0.0f) {
                            return dj9Var;
                        }
                        float fA2 = v62.A(zi6.c(Math.min(f8, f10) / 2.0f, ej6Var2.n, f7), 0.0f, Math.min(f9, fC2) / 2.0f);
                        float fA3 = 1.0f - v62.A(fA / 0.62f, 0.0f, 1.0f);
                        sr2Var.b(xf.b(n92Var.H0().z()), bitmap, fC3, fC4, f9, fC2, fA2, fA3 > 0.0f ? jn1.b.h() * fA3 : 0.0f, fS, v62.A(1.0f - (fA / 0.3f), 0.0f, 1.0f), ej6Var2.o ? k02.S((fA - 0.45f) / 0.55f) : 0.0f, n92Var.D0(0.8f));
                        return dj9Var;
                    }
                }
                return dj9Var;
            case 8:
                tj6 tj6Var = (tj6) this.Y;
                List list = (List) this.Z;
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                tj6Var.b.e0(pm7Var3, list);
                return dj9.a;
            case 9:
                tj6 tj6Var2 = (tj6) this.Y;
                fk6 fk6Var = (fk6) this.Z;
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                tj6Var2.c.U(pm7Var4, fk6Var);
                return dj9.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                String str = (String) this.Y;
                dm6 dm6Var = (dm6) this.Z;
                Map map = (Map) obj;
                map.getClass();
                if (map.isEmpty()) {
                    Map mapSingletonMap = Collections.singletonMap(str, dm6Var);
                    mapSingletonMap.getClass();
                    return mapSingletonMap;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                linkedHashMap.put(str, dm6Var);
                return linkedHashMap;
            case DictionaryEntry.READING /* 11 */:
                um6 um6Var = (um6) this.Y;
                wm6 wm6Var = (wm6) this.Z;
                pm7 pm7Var5 = (pm7) obj;
                pm7Var5.getClass();
                um6Var.c.U(pm7Var5, wm6Var);
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                vm6 vm6Var = (vm6) this.Y;
                wm6 wm6Var2 = (wm6) this.Z;
                pm7 pm7Var6 = (pm7) obj;
                pm7Var6.getClass();
                vm6Var.b.U(pm7Var6, wm6Var2);
                return dj9.a;
            case 13:
                um6 um6Var2 = (um6) this.Y;
                zc8 zc8Var = (zc8) this.Z;
                pm7 pm7Var7 = (pm7) obj;
                pm7Var7.getClass();
                um6Var2.b.f0(pm7Var7, zc8Var);
                return dj9.a;
            case 14:
                aj0 aj0Var = (aj0) this.Y;
                yn6 yn6Var = (yn6) this.Z;
                MotionEvent motionEvent = (MotionEvent) obj;
                if (motionEvent.getActionMasked() == 0) {
                    aj0Var.Y = ((Boolean) ((fm) yn6Var.e()).b(motionEvent)).booleanValue() ? wn6.Y : wn6.Z;
                } else {
                    ((fm) yn6Var.e()).b(motionEvent);
                }
                return dj9.a;
            case 15:
                Bitmap bitmap2 = (Bitmap) this.Y;
                Matrix matrix = (Matrix) this.Z;
                Canvas canvas = (Canvas) obj;
                canvas.getClass();
                canvas.drawBitmap(bitmap2, matrix, new Paint(3));
                return dj9.a;
            case 16:
                List list2 = (List) this.Y;
                fr6 fr6Var = (fr6) this.Z;
                Canvas canvas2 = (Canvas) obj;
                canvas2.getClass();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    fr6Var.e(canvas2, (dm8) it.next(), 0.0f, 0.0f, 1.0f, 0.0f, null, 1.0f);
                }
                return dj9.a;
            case 17:
                Map map2 = (Map) this.Y;
                it6 it6Var = (it6) this.Z;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                dg2 dg2Var = xr6.o0;
                lb4Var.c0(dg2Var.a(), null, new a9(dg2Var, (byte) 1), new ce1(802480018, true, new lr6(dg2Var, map2, it6Var, (byte) 4)));
                return dj9.a;
            case 18:
                fs6 fs6Var = (fs6) this.Y;
                cs6 cs6Var = (cs6) this.Z;
                nr9 nr9Var = (nr9) obj;
                nr9Var.getClass();
                Bitmap bitmap3 = nr9Var.a;
                int i3 = cs6Var.c;
                int i4 = cs6Var.d;
                float f11 = nr9Var.b / 1000.0f;
                ls9 ls9Var = fs6Var.h;
                if (ls9Var != null) {
                    long jNanoTime = System.nanoTime();
                    bc0VarD = ls9Var.d(f11, fs6Var.m.size(), fs6Var.i, fs6Var.n);
                    synchronized (fs6Var) {
                        fs6Var.s = (System.nanoTime() - jNanoTime) + fs6Var.s;
                        fs6Var.t++;
                    }
                }
                return new tq9(bitmap3, i3, i4, bc0VarD);
            case 19:
                ei4 ei4Var = (ei4) this.Y;
                el2 el2Var = (el2) this.Z;
                ((k42) obj).getClass();
                u uVar = new u(el2Var, b);
                ei4Var.a(uVar);
                return new d0((Object) ei4Var, (Object) uVar, (Object) el2Var, (byte) 5);
            case 20:
                it6 it6Var2 = (it6) this.Y;
                hc6 hc6Var = (hc6) this.Z;
                float fFloatValue = ((Float) obj).floatValue();
                if (it6Var2.b0 == hc6Var && !hc6Var.a) {
                    Float fR = it6Var2.r();
                    it6Var2.a0(Float.valueOf(Math.max(fR != null ? fR.floatValue() : 0.0f, fFloatValue)));
                }
                return dj9.a;
            case 21:
                it6 it6Var3 = (it6) this.Y;
                bt btVar = (bt) this.Z;
                fp6 fp6Var = (fp6) obj;
                fp6Var.getClass();
                it6Var3.getClass();
                return fp6.a(fp6Var, null, null, it6.P(fp6Var, btVar, false), btVar, null, null, 0.0f, null, null, null, null, null, 0, null, null, 32755);
            case 22:
                it6 it6Var4 = (it6) this.Y;
                h13 h13Var = (h13) this.Z;
                fp6 fp6Var2 = (fp6) obj;
                fp6Var2.getClass();
                dd6 dd6Var = (dd6) h13Var.b(fp6Var2.h);
                dd6Var.getClass();
                dd6 dd6VarA = dd6.a(dd6Var, v62.A(dd6Var.a, 0.3f, 3.0f), 0.0f, 0.0f, 0, false, 0.0f, 0.0f, 0.0f, null, false, null, 2046);
                g76 g76VarI = it6Var4.I(fp6.a(fp6Var2, null, null, null, null, null, null, 0.0f, dd6VarA, null, null, null, null, 0, null, null, 32639));
                float fFloatValue2 = ((Number) g76VarI.X).floatValue();
                float fFloatValue3 = ((Number) g76VarI.Y).floatValue();
                return fp6.a(fp6Var2, null, null, null, null, null, null, 0.0f, dd6.a(dd6VarA, 0.0f, v62.A(dd6VarA.b, -fFloatValue2, fFloatValue2), v62.A(dd6VarA.c, -fFloatValue3, fFloatValue3), 0, false, 0.0f, 0.0f, 0.0f, null, false, null, 2041), null, null, null, null, 0, null, null, 32639);
            case 23:
                b80 b80Var = (b80) this.Y;
                we1 we1Var = (we1) this.Z;
                b80Var.a(we1Var);
                return new e0((Object) b80Var, (Object) we1Var, (byte) 13);
            case 24:
                gu6 gu6Var2 = (gu6) this.Y;
                Object obj5 = this.Z;
                qq5 qq5Var4 = (qq5) obj;
                qq5Var4.getClass();
                Object objC = qq5Var4.c(gu6Var2);
                return objC == null ? obj5 : objC;
            case 25:
                gy6 gy6Var = (gy6) this.Y;
                k76 k76Var = (k76) this.Z;
                lb4 lb4Var2 = (lb4) obj;
                lb4Var2.getClass();
                List list3 = gy6Var.h;
                lb4Var2.c0(list3.size(), new yf4(new i07((byte) 1), list3, (byte) 25), new vv4(list3, (byte) 10), new ce1(2039820996, true, new ji2(list3, k76Var, b)));
                return dj9.a;
            case 26:
                um umVar2 = (um) this.Y;
                b86 b86Var3 = (b86) this.Z;
                int iIntValue = ((Integer) obj).intValue();
                if (((Number) umVar2.e()).floatValue() >= 515.0f) {
                    f = 1.0f;
                } else {
                    float fA4 = 1.0f - v62.A(wl1.C(v62.B(iIntValue - b86Var3.h(), 0, 7), 25.0f, ((Number) umVar2.e()).floatValue() - 60.0f, 280.0f), 0.0f, 1.0f);
                    f = 1.0f - ((fA4 * fA4) * fA4);
                }
                return Float.valueOf(f);
            case 27:
                x13 x13Var = (x13) this.Y;
                Context context = (Context) this.Z;
                Integer num = (Integer) obj;
                num.intValue();
                String string = context.getString(R.string.look_queue_removed_n, num);
                string.getClass();
                x13Var.d(string, null, null);
                return dj9.a;
            case 28:
                um umVar3 = (um) this.Y;
                pj8 pj8Var2 = (pj8) this.Z;
                n92 n92Var2 = (n92) obj;
                dj9 dj9Var2 = dj9.a;
                n92Var2.getClass();
                float fFloatValue4 = ((Number) umVar3.e()).floatValue();
                if (Math.abs(fFloatValue4) >= 1.0f) {
                    float fD0 = n92Var2.D0(12.0f);
                    float fD02 = n92Var2.D0(8.0f);
                    float fD03 = n92Var2.D0(4.0f);
                    float fAbs = (Math.abs(fFloatValue4) - fD0) - fD02;
                    if (fAbs < 0.0f) {
                        fAbs = 0.0f;
                    }
                    if (fAbs > 0.0f) {
                        if (fFloatValue4 <= 0.0f) {
                            fD0 = (Float.intBitsToFloat((int) (n92Var2.b() >> 32)) - fD0) - fAbs;
                        }
                        float fD04 = n92Var2.D0(14.0f);
                        n92.M(n92Var2, ((p81) pj8Var2.getValue()).a, (Float.floatToRawIntBits(fD0) << 32) | (Float.floatToRawIntBits(fD03) & 4294967295L), (Float.floatToRawIntBits(fAbs) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var2.b() & 4294967295L)) - (2.0f * fD03)) & 4294967295L), (Float.floatToRawIntBits(fD04) << 32) | (Float.floatToRawIntBits(fD04) & 4294967295L), null, v62.A(fAbs / n92Var2.D0(40.0f), 0.0f, 1.0f), 208);
                    }
                }
                return dj9Var2;
            default:
                ud6 ud6Var = (ud6) this.Y;
                ud6 ud6Var2 = (ud6) this.Z;
                td6 td6Var = (td6) obj;
                td6Var.getClass();
                td6.C(td6Var, ud6Var, 0, 0);
                td6.C(td6Var, ud6Var2, 0, ud6Var.Y);
                return dj9.a;
        }
    }
}
