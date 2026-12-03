package defpackage;

import ai.onnxruntime.R;
import android.app.RemoteAction;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.textclassifier.TextClassification;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.Deflater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gk5 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ gk5(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:155:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0776  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e5 A[LOOP:1: B:15:0x00b9->B:27:0x00e5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x026c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0269 A[LOOP:4: B:76:0x0233->B:89:0x0269, LOOP_END] */
    /* JADX WARN: Type inference failed for: r6v31, types: [java.lang.Object[], java.util.Set[]] */
    /* JADX WARN: Type inference failed for: r6v32, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v35, types: [java.util.Collection] */
    @Override // defpackage.v13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj, Object obj2) {
        int iM0;
        long jG0;
        long jFloatToRawIntBits;
        long jFloatToRawIntBits2;
        ArrayList arrayListB1;
        zk9 zk9Var;
        long j;
        long j2;
        zk9 zk9VarA;
        ct0 ct0VarY = null;
        ex7Var = null;
        ex7Var = null;
        ex7Var = null;
        ex7 ex7Var = null;
        t14 t14Var = null;
        switch (this.X) {
            case 0:
                rn6 rn6Var = (rn6) obj;
                dy5 dy5Var = (dy5) obj2;
                ((yc7) this.Y).X = Math.abs(Float.intBitsToFloat((int) (dy5Var.a >> 32))) > Math.abs(Float.intBitsToFloat((int) (dy5Var.a & 4294967295L))) ? 1 : 2;
                rn6Var.a();
                return dj9.a;
            case 1:
                nu7 nu7Var = (nu7) this.Y;
                zt7 zt7Var = (zt7) obj;
                ((Boolean) obj2).getClass();
                return nu7Var.c ? zt7Var.c(zt7Var.f.a.a.Y.length(), 0) : zt7Var.c(0, zt7Var.f.a.a.Y.length());
            case 2:
                xo5 xo5Var = (xo5) this.Y;
                Set set = (Set) obj;
                ad7 ad7Var = new ad7();
                synchronized (xo5Var.a) {
                    tq5 tq5Var = xo5Var.b;
                    ox3 ox3Var = new ox3((Object) set, (Object) xo5Var, (Object) ad7Var, (byte) 14);
                    eh9.U(1, ox3Var);
                    Object[] objArr = tq5Var.b;
                    long[] jArr = tq5Var.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i = 0;
                        while (true) {
                            long j3 = jArr[i];
                            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i2 = 8 - ((~(i - length)) >>> 31);
                                for (int i3 = 0; i3 < i2; i3++) {
                                    if ((j3 & 255) < 128) {
                                        ox3Var.b(objArr[(i << 3) + i3]);
                                    }
                                    j3 >>= 8;
                                }
                                if (i2 == 8) {
                                    if (i != length) {
                                        i++;
                                    }
                                }
                            }
                        }
                    }
                    List list = (List) ad7Var.X;
                    if (list != null) {
                        int size = list.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            ((ex7) list.get(i4)).b(dj9.a);
                        }
                    }
                }
                return dj9.a;
            case 3:
                r98 r98Var = (r98) this.Y;
                ((Integer) obj).intValue();
                int iIntValue = ((Integer) obj2).intValue();
                String str = ((oc9) r98Var.get(iIntValue)).i;
                if (str == null) {
                    str = ((oc9) r98Var.get(iIntValue)).a;
                }
                return str + ":" + iIntValue;
            case 4:
                ((Integer) obj2).getClass();
                gb6.b((za6) this.Y, (lf1) obj, o42.t0(1));
                return dj9.a;
            case 5:
                ((Integer) obj2).getClass();
                ((so6) this.Y).a(o42.t0(1), (lf1) obj);
                return dj9.a;
            case 6:
                fs6 fs6Var = (fs6) this.Y;
                Bitmap bitmap = (Bitmap) obj;
                long jLongValue = ((Long) obj2).longValue();
                bitmap.getClass();
                float f = jLongValue / 1000.0f;
                List list2 = cp6.a;
                bp6 bp6VarC = cp6.c(f, fs6Var.m.size(), fs6Var.i, fs6Var.n);
                if (bp6VarC != null && (iM0 = k75.m0(bp6VarC.a * 255.0f)) > 0) {
                    Canvas canvas = new Canvas(bitmap);
                    Bitmap bitmap2 = (Bitmap) fs6Var.m.get(bp6VarC.b);
                    RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
                    Paint paint = new Paint(2);
                    paint.setAlpha(iM0);
                    canvas.drawBitmap(bitmap2, (Rect) null, rectF, paint);
                }
                return bitmap;
            case 7:
                ((Integer) obj2).getClass();
                a52.k((Float) this.Y, (lf1) obj, o42.t0(1));
                return dj9.a;
            case 8:
                ((Integer) obj2).getClass();
                k07.b((vw6) this.Y, (lf1) obj, o42.t0(1));
                return dj9.a;
            case 9:
                ((Integer) obj2).getClass();
                y12.f((yp3) this.Y, (lf1) obj, o42.t0(1));
                return dj9.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                fc7 fc7Var = (fc7) this.Y;
                Set set2 = (Set) obj;
                synchronized (fc7Var.c) {
                    try {
                        if (((cc7) fc7Var.u.getValue()).compareTo(cc7.i0) >= 0) {
                            uq5 uq5Var = fc7Var.h;
                            if (set2 instanceof mp7) {
                                uq5 uq5Var2 = ((mp7) set2).X;
                                Object[] objArr2 = uq5Var2.b;
                                long[] jArr2 = uq5Var2.a;
                                int length2 = jArr2.length - 2;
                                if (length2 >= 0) {
                                    int i5 = 0;
                                    while (true) {
                                        long j4 = jArr2[i5];
                                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i6 = 8 - ((~(i5 - length2)) >>> 31);
                                            for (int i7 = 0; i7 < i6; i7++) {
                                                if ((j4 & 255) < 128) {
                                                    Object obj3 = objArr2[(i5 << 3) + i7];
                                                    if (!(obj3 instanceof zj8) || ((zj8) obj3).f(1)) {
                                                        uq5Var.a(obj3);
                                                    }
                                                }
                                                j4 >>= 8;
                                            }
                                            if (i6 == 8) {
                                                if (i5 != length2) {
                                                    i5++;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                for (Object obj4 : set2) {
                                    if (!(obj4 instanceof zj8) || ((zj8) obj4).f(1)) {
                                        uq5Var.a(obj4);
                                    }
                                }
                            }
                            ct0VarY = fc7Var.y();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (ct0VarY != null) {
                    ((dt0) ct0VarY).u(dj9.a);
                }
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                tm7 tm7Var = (tm7) this.Y;
                int iIntValue2 = ((Integer) obj).intValue();
                xl1 xl1Var = (xl1) obj2;
                yl1 key = xl1Var.getKey();
                xl1 xl1VarK0 = tm7Var.i0.k0(key);
                if (key != u02.t0) {
                    iIntValue2 = xl1Var != xl1VarK0 ? Integer.MIN_VALUE : iIntValue2 + 1;
                } else {
                    t14 t14Var2 = (t14) xl1VarK0;
                    t14 parent = (t14) xl1Var;
                    while (parent != null) {
                        if (parent != t14Var2 && (parent instanceof rp7)) {
                            fy0 fy0Var = (fy0) vt.a.getObjectVolatile((rp7) parent, g24.X);
                            parent = fy0Var != null ? fy0Var.getParent() : null;
                        } else {
                            t14Var = parent;
                            if (t14Var == t14Var2) {
                                throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + t14Var + ", expected child of " + t14Var2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                            }
                            if (t14Var2 != null) {
                            }
                        }
                    }
                    if (t14Var == t14Var2) {
                    }
                }
                return Integer.valueOf(iIntValue2);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                vc7 vc7Var = (vc7) this.Y;
                rn6 rn6Var2 = (rn6) obj;
                dy5 dy5Var2 = (dy5) obj2;
                if (Math.abs(Float.intBitsToFloat((int) (dy5Var2.a & 4294967295L))) > Math.abs(Float.intBitsToFloat((int) (dy5Var2.a >> 32)))) {
                    vc7Var.X = true;
                } else {
                    rn6Var2.a();
                }
                return dj9.a;
            case 13:
                zc7 zc7Var = (zc7) this.Y;
                ((rn6) obj).a();
                zc7Var.X = ((dy5) obj2).a;
                return dj9.a;
            case 14:
                pv7 pv7Var = (pv7) this.Y;
                t39 t39Var = (t39) obj;
                Context context = (Context) obj2;
                g76 g76VarE = pv7Var.e();
                ve6.a(t39Var, context, false, g76VarE != null ? (cp) g76VarE.X : null, g76VarE != null ? (q79) g76VarE.Y : null, pv7Var.y0, new y97(pv7Var, context, (byte) 17));
                return dj9.a;
            case 15:
                ArrayList arrayList = (ArrayList) this.Y;
                lf1 lf1Var = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    z69.b(un9.j(R.string.menus_delete_uploads_confirm, new Object[]{Integer.valueOf(arrayList.size())}, b33Var), null, ((k76) b33Var.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).d, b33Var, 0, 0, 131066);
                } else {
                    b33Var.V();
                }
                return dj9.a;
            case 16:
                x64 x64Var = (x64) this.Y;
                x64 x64VarC = ((zo5) obj).c();
                x64 x64VarC2 = ((zo5) obj2).c();
                long jG02 = 0;
                if (x64VarC != null) {
                    jG0 = x64Var.g0(x64VarC, 0L);
                    jFloatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (jG0 & 4294967295L)) + ((int) (x64VarC.D() & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (jG0 >> 32)) + ((int) (x64VarC.D() >> 32))) << 32);
                } else {
                    jG0 = 0;
                    jFloatToRawIntBits = 0;
                }
                if (x64VarC2 != null) {
                    jG02 = x64Var.g0(x64VarC2, 0L);
                    jFloatToRawIntBits2 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (jG02 & 4294967295L)) + ((int) (x64VarC2.D() & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (jG02 >> 32)) + ((int) (x64VarC2.D() >> 32))) << 32);
                } else {
                    jFloatToRawIntBits2 = 0;
                }
                int i8 = (int) (jFloatToRawIntBits & 4294967295L);
                int i9 = (int) (jG0 & 4294967295L);
                float fIntBitsToFloat = Float.intBitsToFloat(i8) - Float.intBitsToFloat(i9);
                int i10 = (int) (jFloatToRawIntBits >> 32);
                int i11 = (int) (jG0 >> 32);
                float fIntBitsToFloat2 = Float.intBitsToFloat(i10) - Float.intBitsToFloat(i11);
                int i12 = (int) (jFloatToRawIntBits2 & 4294967295L);
                int i13 = (int) (jG02 & 4294967295L);
                float fIntBitsToFloat3 = Float.intBitsToFloat(i12) - Float.intBitsToFloat(i13);
                int i14 = (int) (jFloatToRawIntBits2 >> 32);
                int i15 = (int) (jG02 >> 32);
                float fIntBitsToFloat4 = Float.intBitsToFloat(i14) - Float.intBitsToFloat(i15);
                float fMax = Math.max(0.0f, Math.min(Float.intBitsToFloat(i8), Float.intBitsToFloat(i12)) - Math.max(Float.intBitsToFloat(i9), Float.intBitsToFloat(i13)));
                float fMax2 = Math.max(0.0f, Math.min(Float.intBitsToFloat(i10), Float.intBitsToFloat(i14)) - Math.max(Float.intBitsToFloat(i11), Float.intBitsToFloat(i15)));
                return Integer.valueOf(((fMax >= fIntBitsToFloat * 0.5f || fMax >= fIntBitsToFloat3 * 0.5f) && (fMax2 < fIntBitsToFloat2 * 0.5f && fMax2 < fIntBitsToFloat4 * 0.5f)) ? Float.valueOf(Float.intBitsToFloat(i11)).compareTo(Float.valueOf(Float.intBitsToFloat(i15))) : Float.valueOf(Float.intBitsToFloat(i9)).compareTo(Float.valueOf(Float.intBitsToFloat(i13))));
            case 17:
                ((Integer) obj2).getClass();
                ((i38) this.Y).a(o42.t0(7), (lf1) obj);
                return dj9.a;
            case 18:
                v58 v58Var = (v58) this.Y;
                Set set3 = (Set) obj;
                synchronized (v58Var.a) {
                    try {
                        uq5 uq5Var3 = v58Var.d;
                        if (uq5Var3 != null) {
                            Object[] objArr3 = uq5Var3.b;
                            long[] jArr3 = uq5Var3.a;
                            int length3 = jArr3.length - 2;
                            if (length3 >= 0) {
                                int i16 = 0;
                                while (true) {
                                    long j5 = jArr3[i16];
                                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i17 = 8 - ((~(i16 - length3)) >>> 31);
                                        int i18 = 0;
                                        while (true) {
                                            if (i18 < i17) {
                                                if ((j5 & 255) >= 128 || !set3.contains(objArr3[(i16 << 3) + i18])) {
                                                    j5 >>= 8;
                                                    i18++;
                                                } else {
                                                    ex7Var = v58Var.f;
                                                }
                                            } else if (i17 == 8) {
                                            }
                                        }
                                        if (i16 == length3) {
                                            i16++;
                                        }
                                    } else if (i16 == length3) {
                                    }
                                }
                            }
                        } else if (i81.D0(set3, v58Var.b)) {
                            ex7Var = v58Var.f;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (ex7Var != null) {
                    ex7Var.b(dj9.a);
                }
                return dj9.a;
            case 19:
                v98 v98Var = (v98) this.Y;
                Set set4 = (Set) obj;
                AtomicReference atomicReference = v98Var.b;
                while (true) {
                    Object obj5 = atomicReference.get();
                    if (obj5 == null) {
                        arrayListB1 = set4;
                    } else if (obj5 instanceof Set) {
                        arrayListB1 = r55.Z(new Set[]{obj5, set4});
                    } else {
                        if (!(obj5 instanceof List)) {
                            pf1.b("Unexpected notification");
                            ju1.j();
                            return null;
                        }
                        arrayListB1 = i81.b1((Collection) obj5, r55.Y(set4));
                    }
                    while (!atomicReference.compareAndSet(obj5, arrayListB1)) {
                        if (atomicReference.get() != obj5) {
                            break;
                        }
                    }
                    if (v98Var.b()) {
                        v98Var.a.b(new vy5(v98Var, (byte) 29));
                    }
                    return dj9.a;
                    break;
                }
            case 20:
                ((Integer) obj2).getClass();
                gf8.I((hl3) this.Y, (lf1) obj, o42.t0(1));
                return dj9.a;
            case 21:
                char[] cArr = (char[]) this.Y;
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                charSequence.getClass();
                int iD0 = rp8.d0(charSequence, cArr, iIntValue4, false);
                if (iD0 < 0) {
                    return null;
                }
                return new g76(Integer.valueOf(iD0), 1);
            case 22:
                ((Integer) obj2).getClass();
                oz.I((o09) this.Y, (lf1) obj, o42.t0(9));
                return dj9.a;
            case 23:
                TextClassification textClassification = (TextClassification) this.Y;
                ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) ((lf1) obj);
                b33Var2.b0(950061013);
                String strValueOf = String.valueOf(textClassification.getLabel());
                b33Var2.q(false);
                return strValueOf;
            case 24:
                RemoteAction remoteAction = (RemoteAction) this.Y;
                ((Integer) obj2).intValue();
                b33 b33Var3 = (b33) ((lf1) obj);
                b33Var3.b0(-1376593684);
                String string = remoteAction.getTitle().toString();
                b33Var3.q(false);
                return string;
            case 25:
                ((Integer) obj2).getClass();
                ((g79) this.Y).a(o42.t0(1), (lf1) obj);
                return dj9.a;
            case 26:
                mk9 mk9Var = (mk9) this.Y;
                long jLongValue2 = ((Long) obj).longValue();
                long jLongValue3 = ((Long) obj2).longValue();
                sj8 sj8Var = ek9.b;
                while (true) {
                    Object value = sj8Var.getValue();
                    zk9 zk9Var2 = (zk9) value;
                    if (zk9Var2 instanceof sk9) {
                        zk9Var = zk9Var2;
                        sk9 sk9Var = (sk9) zk9Var;
                        if (sk9Var.a == mk9Var) {
                            zk9VarA = sk9.a(sk9Var, jLongValue2, jLongValue3, false, 19);
                            j = jLongValue3;
                            j2 = jLongValue2;
                        }
                        if (!sj8Var.l(value, zk9VarA)) {
                            return dj9.a;
                        }
                        jLongValue2 = j2;
                        jLongValue3 = j;
                    } else {
                        zk9Var = zk9Var2;
                    }
                    j = jLongValue3;
                    j2 = jLongValue2;
                    zk9VarA = zk9Var;
                    if (!sj8Var.l(value, zk9VarA)) {
                    }
                }
            case 27:
                ((Integer) obj2).getClass();
                ((wz0) this.Y).f(o42.t0(49), (lf1) obj);
                return dj9.a;
            case 28:
                dq9 dq9Var = (dq9) this.Y;
                int iIntValue5 = ((Integer) obj).intValue();
                byte[] bArr = (byte[]) obj2;
                bArr.getClass();
                py2 py2Var = dq9Var.t;
                Object obj6 = dq9Var.u.get(iIntValue5);
                obj6.getClass();
                long jLongValue4 = ((Number) obj6).longValue();
                byte[] bArr2 = r75.a;
                Deflater deflater = dq9Var.w;
                ByteArrayOutputStream byteArrayOutputStream = dq9Var.x;
                deflater.reset();
                deflater.setInput(bArr);
                deflater.finish();
                byteArrayOutputStream.reset();
                byte[] bArr3 = new byte[16384];
                while (!deflater.finished()) {
                    byteArrayOutputStream.write(bArr3, 0, deflater.deflate(bArr3));
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArray.getClass();
                py2.d(py2Var, jLongValue4, byteArray);
                return dj9.a;
            default:
                return new ms3(((lb0) this.Y).a(0, (int) (((us3) obj).a >> 32), (y64) obj2) << 32);
        }
    }

    public /* synthetic */ gk5(Object obj, int i, byte b) {
        this.X = b;
        this.Y = obj;
    }
}
