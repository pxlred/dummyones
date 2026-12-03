package defpackage;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vz0 {
    public static final vz0 a = new vz0();
    public static final ck1 b;
    public static final vn c;
    public static volatile long d;
    public static yi8 e;
    public static String f;
    public static boolean g;

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new qz0((byte) 0));
        tr8 tr8VarA = ur8.a();
        executorServiceNewSingleThreadExecutor.getClass();
        b = r55.h(bi1.I(tr8VarA, new nj2(executorServiceNewSingleThreadExecutor)));
        c = new vn(16, 0.75f, true, (byte) 2);
    }

    public static final py0 a(ty0 ty0Var, long j) {
        Object next;
        Iterator it = ty0Var.g.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            z01 z01Var = (z01) next;
            if (j >= z01Var.a && j < z01Var.b) {
                break;
            }
        }
        z01 z01Var2 = (z01) next;
        if (z01Var2 != null) {
            return z01Var2.c;
        }
        return null;
    }

    public static boolean b(bq bqVar) {
        aj0 aj0Var = bqVar.e;
        if (!((Boolean) aj0Var.T0(dg6.e)).booleanValue()) {
            return false;
        }
        if (!((Boolean) aj0Var.T0(dg6.f)).booleanValue()) {
            return true;
        }
        fv5 fv5Var = fv5.a;
        return fv5.b();
    }

    public static void d(Context context, String str, z11 z11Var) {
        context.getClass();
        str.getClass();
        e(context, str).c.n(null, z11Var);
        rr5.Y(b, null, null, new as(context.getApplicationContext(), str, z11Var, null, (byte) 8), 3);
    }

    public static rb8 e(Context context, String str) {
        rb8 rb8Var;
        context.getClass();
        str.getClass();
        vn vnVar = c;
        synchronized (vnVar) {
            try {
                Object rb8Var2 = vnVar.get(str);
                if (rb8Var2 == null) {
                    rb8Var2 = new rb8(str);
                    vnVar.put(str, rb8Var2);
                }
                rb8Var = (rb8) rb8Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!rb8Var.e) {
            rb8Var.e = true;
            rr5.Y(b, null, null, new as(context.getApplicationContext(), str, rb8Var, null, (byte) 9), 3);
        }
        return rb8Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:68|(1:261)|69|70|259|71|72|(1:74)(1:76)|75|265|77|78|86|(2:88|(1:91))|92|(1:94)|95|(1:100)(1:99)) */
    /* JADX WARN: Can't wrap try/catch for region: R(18:68|261|69|70|259|71|72|(1:74)(1:76)|75|265|77|78|86|(2:88|(1:91))|92|(1:94)|95|(1:100)(1:99)) */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x020e, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x020f, code lost:
    
        r2 = r16;
        r3 = r18;
        r11 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0216, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0217, code lost:
    
        r35 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x021e, code lost:
    
        r12 = new defpackage.tg7(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:100:0x0275, B:97:0x023f], limit reached: 292 */
    /* JADX WARN: Path cross not found for [B:101:0x027a, B:66:0x01ca], limit reached: 292 */
    /* JADX WARN: Path cross not found for [B:39:0x0141, B:45:0x0160], limit reached: 292 */
    /* JADX WARN: Path cross not found for [B:97:0x023f, B:100:0x0275], limit reached: 292 */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02af A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x023f  */
    /* JADX WARN: Type inference failed for: r0v93, types: [f13] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x02b0 -> B:106:0x02b8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Context context, bq bqVar, rb8 rb8Var, long j, gs0 gs0Var, boolean z, fk1 fk1Var) {
        tz0 tz0Var;
        Context context2;
        ad7 ad7Var;
        yc7 yc7Var;
        long j2;
        dj9 dj9Var;
        long j3;
        Context context3;
        zl1 zl1Var;
        gs0 gs0Var2;
        boolean z2;
        zc7 zc7Var;
        tz0 tz0Var2;
        bq bqVar2;
        rb8 rb8Var2;
        String str;
        d11 d11Var;
        long j4;
        ad7 ad7Var2;
        g76 g76Var;
        jz0 jz0Var;
        long jLongValue;
        Throwable th;
        jz0 jz0Var2;
        kz0 kz0Var;
        Object tg7Var;
        ty0 ty0VarA;
        String str2;
        long j5;
        rb8 rb8Var3;
        ad7 ad7Var3;
        long j6;
        Object tg7Var2;
        String strA;
        boolean z3;
        Context context4;
        ad7 ad7Var4;
        bz0 bz0Var = bz0.X;
        bz0 bz0Var2 = bz0.Y;
        d11 d11Var2 = d11.a;
        dj9 dj9Var2 = dj9.a;
        if (fk1Var instanceof tz0) {
            tz0Var = (tz0) fk1Var;
            int i = tz0Var.u0;
            if ((i & Integer.MIN_VALUE) != 0) {
                tz0Var.u0 = i - Integer.MIN_VALUE;
            } else {
                tz0Var = new tz0(this, fk1Var);
            }
        }
        Object obj = tz0Var.s0;
        jm1 jm1Var = jm1.X;
        int i2 = tz0Var.u0;
        if (i2 != 0) {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j7 = tz0Var.q0;
            boolean z4 = tz0Var.r0;
            long j8 = tz0Var.p0;
            yc7 yc7Var2 = tz0Var.o0;
            zl1 zl1Var2 = tz0Var.n0;
            ad7 ad7Var5 = tz0Var.m0;
            zc7 zc7Var2 = tz0Var.l0;
            ?? r0 = tz0Var.k0;
            rb8 rb8Var4 = tz0Var.j0;
            bq bqVar3 = tz0Var.i0;
            Context context5 = tz0Var.h0;
            x32.R(obj);
            bz0 bz0Var3 = bz0Var;
            bz0 bz0Var4 = bz0Var2;
            d11Var = d11Var2;
            dj9Var = dj9Var2;
            jm1 jm1Var2 = jm1Var;
            j2 = j8;
            zl1Var = zl1Var2;
            z2 = z4;
            context3 = context5;
            tz0Var2 = tz0Var;
            yc7Var = yc7Var2;
            gs0Var2 = r0;
            rb8Var2 = rb8Var4;
            bq bqVar4 = bqVar3;
            ad7Var = ad7Var5;
            zc7Var = zc7Var2;
            j3 = j7;
            zl1 zl1Var3 = tz0Var2.Y;
            zl1Var3.getClass();
            if (y12.k0(zl1Var3)) {
                jm1Var = jm1Var2;
                d11Var2 = d11Var;
                bz0Var = bz0Var3;
                bz0Var2 = bz0Var4;
                bqVar2 = bqVar4;
                int i3 = mz0.a;
                str = rb8Var2.a;
                bqVar2.getClass();
                str.getClass();
                d11Var = d11Var2;
                jm1 jm1Var3 = jm1Var;
                if (zp8.N(str, "local:", false)) {
                    l62 l62Var = l62.a;
                    o52 o52VarD = l62.d(str);
                    if (o52VarD != null) {
                        String str3 = o52VarD.a;
                        j4 = j3;
                        File file = new File(str3);
                        if (file.exists()) {
                            long length = file.length();
                            long j9 = o52VarD.b;
                            if (length == j9 && j9 > 0) {
                                g76Var = new g76(new hz0(str3), null);
                            }
                        }
                    } else {
                        j4 = j3;
                    }
                    qb8 qb8Var = qb8.a;
                    if (qb8.e()) {
                        Long lB = qb8.b(str);
                        if (lB != null) {
                            ad7Var2 = ad7Var;
                            g76Var = new g76(new gz0(str, lB.longValue()), null);
                        } else {
                            ad7Var2 = ad7Var;
                            g76Var = new g76(null, bz0Var);
                        }
                        jz0Var = (jz0) g76Var.X;
                        bz0 bz0Var5 = (bz0) g76Var.Y;
                        if (jz0Var != null) {
                            ad7 ad7Var6 = ad7Var2;
                            long j10 = j4;
                            long j11 = j2;
                            byte b2 = 20;
                            rb8Var2.d.n(null, new f11(0.0f));
                            long jNanoTime = System.nanoTime();
                            long j12 = (jNanoTime - j10) / 1000000;
                            kz0 kz0Var2 = new kz0();
                            if (gs0Var2 != null) {
                                try {
                                    jLongValue = ((Number) gs0Var2.a()).longValue();
                                } catch (Throwable th2) {
                                    th = th2;
                                    jz0Var2 = jz0Var;
                                    kz0Var = kz0Var2;
                                    tg7Var = new tg7(th);
                                    long jNanoTime2 = (System.nanoTime() - jNanoTime) / 1000000;
                                    ty0VarA = (ty0) (tg7Var instanceof tg7 ? null : tg7Var);
                                    if (ty0VarA == null) {
                                    }
                                }
                            } else {
                                jLongValue = -1;
                            }
                            rb8 rb8Var5 = rb8Var2;
                            zc7 zc7Var3 = zc7Var;
                            try {
                                h60 h60Var = new h60(rb8Var5, ad7Var6, zc7Var3, j10);
                                rb8Var2 = rb8Var5;
                                ad7Var6 = ad7Var6;
                                zc7Var = zc7Var3;
                                tg7Var = mz0.a(context3, jz0Var, j11, jLongValue, h60Var, new t0(rb8Var2, b2), new rz0(zl1Var, (byte) 1), kz0Var2);
                                jz0Var2 = jz0Var;
                                kz0Var = kz0Var2;
                            } catch (Throwable th3) {
                                th = th3;
                                rb8Var2 = rb8Var5;
                                ad7Var6 = ad7Var6;
                                zc7Var = zc7Var3;
                                jz0Var2 = jz0Var;
                                kz0Var = kz0Var2;
                                tg7Var = new tg7(th);
                                long jNanoTime22 = (System.nanoTime() - jNanoTime) / 1000000;
                                ty0VarA = (ty0) (tg7Var instanceof tg7 ? null : tg7Var);
                                if (ty0VarA == null) {
                                }
                            }
                            long jNanoTime222 = (System.nanoTime() - jNanoTime) / 1000000;
                            ty0VarA = (ty0) (tg7Var instanceof tg7 ? null : tg7Var);
                            if (ty0VarA == null) {
                                Throwable thA = ug7.a(tg7Var);
                                if (thA instanceof CancellationException) {
                                    rb8Var2.d.n(null, b11.a);
                                    return dj9Var;
                                }
                                wl1.A("analysing ", rb8Var2.a, " failed", "AuvalysChord", thA);
                                rb8Var2.d.n(null, a11.a);
                                return dj9Var;
                            }
                            String str4 = rb8Var2.a;
                            ad7 ad7Var7 = ad7Var6;
                            long j13 = ty0VarA.b / 1000;
                            int size = ty0VarA.g.size();
                            y44 y44Var = ty0VarA.c;
                            String strB = y44Var != null ? np5.b(y44Var) : null;
                            kz0 kz0Var3 = kz0Var;
                            int i4 = ty0VarA.e;
                            zc7 zc7Var4 = zc7Var;
                            String str5 = String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{new Double(ty0VarA.f)}, 1));
                            if (jz0Var2 instanceof iz0) {
                                str2 = "phone file";
                            } else if (jz0Var2 instanceof hz0) {
                                str2 = "download";
                            } else {
                                if (!(jz0Var2 instanceof gz0)) {
                                    k91.d();
                                    return null;
                                }
                                str2 = "player cache";
                            }
                            StringBuilder sbQ = wl1.q("chords of ", str4, ": ", j13);
                            u06.B(sbQ, " s analysed in ", jNanoTime222, " ms (");
                            sbQ.append(size);
                            sbQ.append(" chords, key ");
                            sbQ.append(strB);
                            sbQ.append(", tuning ");
                            sbQ.append(i4);
                            sbQ.append(" cents, ");
                            sbQ.append(str5);
                            sbQ.append(" BPM, from ");
                            sbQ.append(str2);
                            sbQ.append(")");
                            Log.i("AuvalysChord", sbQ.toString());
                            String str6 = rb8Var2.a;
                            long j14 = zc7Var4.X;
                            String str7 = j14 >= 0 ? j14 + " ms" : "the whole song";
                            StringBuilder sbQ2 = wl1.q("chords of ", str6, ": waited for the audio ", j12);
                            sbQ2.append(" ms, first chords on screen after ");
                            sbQ2.append(str7);
                            sbQ2.append("; ");
                            sbQ2.append(kz0Var3);
                            Log.i("AuvalysChord", sbQ2.toString());
                            ArrayList arrayListC0 = i81.C0(ty0VarA.g, 80);
                            int size2 = arrayListC0.size();
                            int i5 = 0;
                            int i6 = 0;
                            while (i6 < size2) {
                                Object obj2 = arrayListC0.get(i6);
                                i6++;
                                int i7 = i5 + 1;
                                if (i5 < 0) {
                                    r55.l0();
                                    throw null;
                                }
                                Log.i("AuvalysChord", "chords of " + rb8Var2.a + " [" + i7 + "]: " + i81.Q0((List) obj2, " ", null, null, new t0(ty0VarA, (byte) 21), 30));
                                i5 = i7;
                            }
                            long j15 = d;
                            ty0 ty0Var = (ty0) ad7Var7.X;
                            if (ty0Var != null) {
                                String str8 = rb8Var2.a;
                                z01 z01Var = (z01) i81.L0(ty0Var.g);
                                long j16 = z01Var != null ? z01Var.a : 0L;
                                z01 z01Var2 = (z01) i81.S0(ty0Var.g);
                                long j17 = z01Var2 != null ? z01Var2.b : 0L;
                                int i8 = 0;
                                int i9 = 0;
                                for (long j18 = j16; j18 < j17; j18 += 100) {
                                    i8++;
                                    if (tt3.o0(a(ty0Var, j18), a(ty0VarA, j18))) {
                                        i9++;
                                    }
                                }
                                j6 = 100;
                                y44 y44Var2 = ty0Var.c;
                                String strB2 = y44Var2 != null ? np5.b(y44Var2) : null;
                                y44 y44Var3 = ty0VarA.c;
                                String strK = um2.k("key ", strB2, " -> ", y44Var3 != null ? np5.b(y44Var3) : null);
                                int i10 = i8 > 0 ? (i9 * 100) / i8 : 0;
                                long j19 = (j17 - j16) / 1000;
                                double d2 = (j15 / 100) / 10.0d;
                                ad7Var3 = ad7Var7;
                                py0 py0VarA = a(ty0Var, j15);
                                String strA2 = "-";
                                if (py0VarA != null) {
                                    char[] cArr = np5.a;
                                    strA = np5.a(py0VarA, ty0Var.b(j15));
                                } else {
                                    strA = "-";
                                }
                                py0 py0VarA2 = a(ty0VarA, j15);
                                if (py0VarA2 != null) {
                                    char[] cArr2 = np5.a;
                                    rb8Var3 = rb8Var2;
                                    strA2 = np5.a(py0VarA2, ty0VarA.b(j15));
                                } else {
                                    rb8Var3 = rb8Var2;
                                }
                                String str9 = strA2;
                                j5 = j15;
                                StringBuilder sb = new StringBuilder("the whole song agrees with the quick look on ");
                                sb.append(i10);
                                sb.append("% of its ");
                                sb.append(j19);
                                sb.append(" s (");
                                sb.append(strK);
                                sb.append("); at the playing position ");
                                sb.append(d2);
                                sb.append(" s: ");
                                sb.append(strA);
                                tt3.q0(Log.i("AuvalysChord", "chords of " + str8 + ": " + u06.s(sb, " -> ", str9)));
                            } else {
                                j5 = j15;
                                rb8Var3 = rb8Var2;
                                ad7Var3 = ad7Var7;
                                j6 = 100;
                            }
                            p34 p34Var = p11.a;
                            rb8 rb8Var6 = rb8Var3;
                            String str10 = rb8Var6.a;
                            context3.getClass();
                            str10.getClass();
                            try {
                                File fileA = p11.a(context3);
                                t.A(new File(fileA, p11.c(str10).concat(".a.json")), ty0VarA.c());
                                p11.d(fileA);
                                tg7Var2 = dj9Var;
                            } catch (Throwable th4) {
                                tg7Var2 = new tg7(th4);
                            }
                            Throwable thA2 = ug7.a(tg7Var2);
                            if (thA2 != null) {
                                wl1.A("saving the chords of ", str10, " failed", "AuvalysChord", thA2);
                            }
                            ty0 ty0Var2 = (ty0) ad7Var3.X;
                            sj8 sj8Var = rb8Var6.b;
                            if (ty0Var2 == null || sj8Var.getValue() != ty0Var2) {
                                ty0VarA = ty0VarA;
                            } else {
                                List list = ty0VarA.g;
                                List list2 = ty0Var2.g;
                                ArrayList arrayList = new ArrayList();
                                for (Object obj3 : list2) {
                                    z01 z01Var3 = (z01) obj3;
                                    if (z01Var3.b > j5 - j6 && z01Var3.a < j5 + 700) {
                                        arrayList.add(obj3);
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    long j20 = ((z01) i81.J0(arrayList)).a;
                                    long j21 = ((z01) i81.R0(arrayList)).b;
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Object obj4 : list) {
                                        if (((z01) obj4).a < j20) {
                                            arrayList2.add(obj4);
                                        }
                                    }
                                    ArrayList arrayList3 = new ArrayList(j81.r0(arrayList2, 10));
                                    int size3 = arrayList2.size();
                                    int i11 = 0;
                                    while (i11 < size3) {
                                        Object obj5 = arrayList2.get(i11);
                                        i11++;
                                        z01 z01VarA = (z01) obj5;
                                        int i12 = size3;
                                        if (z01VarA.b > j20) {
                                            z01VarA = z01.a(z01VarA, 0L, j20, 5);
                                        }
                                        arrayList3.add(z01VarA);
                                        size3 = i12;
                                    }
                                    ArrayList arrayList4 = new ArrayList();
                                    for (Object obj6 : list) {
                                        if (((z01) obj6).b > j21) {
                                            arrayList4.add(obj6);
                                        }
                                    }
                                    ArrayList arrayList5 = new ArrayList(j81.r0(arrayList4, 10));
                                    int size4 = arrayList4.size();
                                    int i13 = 0;
                                    while (i13 < size4) {
                                        Object obj7 = arrayList4.get(i13);
                                        i13++;
                                        z01 z01VarA2 = (z01) obj7;
                                        if (z01VarA2.a < j21) {
                                            z01VarA2 = z01.a(z01VarA2, j21, 0L, 6);
                                        }
                                        arrayList5.add(z01VarA2);
                                    }
                                    ty0VarA = ty0.a(ty0VarA, 0, 0L, null, i81.b1(i81.b1(arrayList3, arrayList), arrayList5), 63);
                                }
                            }
                            sj8Var.n(null, ty0VarA);
                            rb8Var6.d.n(null, d11Var);
                            return dj9Var;
                        }
                        if (z2) {
                            rb8Var2.d.n(null, bz0Var5 == bz0Var2 ? c11.a : new e11(b(bqVar2)));
                            if (bz0Var5 == bz0Var && gs0Var2 != null && rb8Var2.b.getValue() == null) {
                                int i14 = yc7Var.X;
                                yc7Var.X = i14 + 1;
                                if (i14 % 4 == 0) {
                                    kz0 kz0Var4 = new kz0();
                                    try {
                                    } catch (Throwable th5) {
                                        th = th5;
                                        bz0Var3 = bz0Var;
                                    }
                                    bz0Var3 = bz0Var;
                                    bz0Var4 = bz0Var2;
                                    context4 = context3;
                                    long j22 = j2;
                                    kz0 kz0Var5 = kz0Var4;
                                    Object tg7Var3 = mz0.i(context3, rb8Var2.a, j2, ((Number) gs0Var2.a()).longValue(), new rz0(zl1Var, (byte) 0), kz0Var4, yc7Var.X % 20 == 1);
                                    Throwable thA3 = ug7.a(tg7Var3);
                                    z3 = z2;
                                    if (thA3 != null) {
                                        if (!(thA3 instanceof CancellationException)) {
                                            Log.w("AuvalysChord", "quick look while loading failed", thA3);
                                        }
                                    }
                                    if (tg7Var3 instanceof tg7) {
                                        tg7Var3 = null;
                                    }
                                    ty0 ty0Var3 = (ty0) tg7Var3;
                                    if (ty0Var3 == null && rb8Var2.b.getValue() == null) {
                                        rb8Var2.b.n(null, ty0Var3);
                                        ad7Var4 = ad7Var2;
                                        ad7Var4.X = ty0Var3;
                                        j2 = j22;
                                        long jNanoTime3 = (System.nanoTime() - j4) / 1000000;
                                        zc7Var.X = jNanoTime3;
                                        StringBuilder sbQ3 = wl1.q("chords of ", rb8Var2.a, ": quick look while the song loads on screen after ", jNanoTime3);
                                        sbQ3.append(" ms; ");
                                        sbQ3.append(kz0Var5);
                                        Log.i("AuvalysChord", sbQ3.toString());
                                    } else {
                                        ad7Var4 = ad7Var2;
                                        j2 = j22;
                                    }
                                }
                                tz0Var2.h0 = context4;
                                tz0Var2.i0 = bqVar2;
                                tz0Var2.j0 = rb8Var2;
                                tz0Var2.k0 = gs0Var2;
                                tz0Var2.l0 = zc7Var;
                                tz0Var2.m0 = ad7Var4;
                                tz0Var2.n0 = zl1Var;
                                tz0Var2.o0 = yc7Var;
                                long j23 = j2;
                                tz0Var2.p0 = j23;
                                boolean z5 = z3;
                                tz0Var2.r0 = z5;
                                j3 = j4;
                                tz0Var2.q0 = j3;
                                tz0Var2.u0 = 1;
                                bq bqVar5 = bqVar2;
                                jm1Var2 = jm1Var3;
                                if (s38.z0(250L, tz0Var2) != jm1Var2) {
                                    return jm1Var2;
                                }
                                bqVar4 = bqVar5;
                                context3 = context4;
                                j2 = j23;
                                ad7Var = ad7Var4;
                                z2 = z5;
                                zl1 zl1Var32 = tz0Var2.Y;
                                zl1Var32.getClass();
                                if (y12.k0(zl1Var32)) {
                                }
                            }
                            bz0Var3 = bz0Var;
                            bz0Var4 = bz0Var2;
                            z3 = z2;
                            context4 = context3;
                            ad7Var4 = ad7Var2;
                            tz0Var2.h0 = context4;
                            tz0Var2.i0 = bqVar2;
                            tz0Var2.j0 = rb8Var2;
                            tz0Var2.k0 = gs0Var2;
                            tz0Var2.l0 = zc7Var;
                            tz0Var2.m0 = ad7Var4;
                            tz0Var2.n0 = zl1Var;
                            tz0Var2.o0 = yc7Var;
                            long j232 = j2;
                            tz0Var2.p0 = j232;
                            boolean z52 = z3;
                            tz0Var2.r0 = z52;
                            j3 = j4;
                            tz0Var2.q0 = j3;
                            tz0Var2.u0 = 1;
                            bq bqVar52 = bqVar2;
                            jm1Var2 = jm1Var3;
                            if (s38.z0(250L, tz0Var2) != jm1Var2) {
                            }
                        }
                    } else {
                        g76Var = new g76(null, bz0Var2);
                    }
                } else {
                    b72 b72Var = b72.a;
                    String strE = b72.e(bqVar2, str);
                    Uri uriFromFile = zp8.N(strE, "/", false) ? Uri.fromFile(new File(strE)) : Uri.parse(strE);
                    uriFromFile.getClass();
                    g76Var = new g76(new iz0(uriFromFile), null);
                    j4 = j3;
                }
                ad7Var2 = ad7Var;
                jz0Var = (jz0) g76Var.X;
                bz0 bz0Var52 = (bz0) g76Var.Y;
                if (jz0Var != null) {
                }
            }
            return dj9Var;
        }
        x32.R(obj);
        long jNanoTime4 = System.nanoTime();
        if (rb8Var.b.getValue() == null) {
            p34 p34Var2 = p11.a;
            context2 = context;
            ty0 ty0VarB = p11.b(context2, rb8Var.a);
            if (ty0VarB != null) {
                rb8Var.b.n(null, ty0VarB);
            }
        } else {
            context2 = context;
        }
        ty0 ty0Var4 = (ty0) rb8Var.b.getValue();
        if (ty0Var4 != null && ty0Var4.a == 3) {
            rb8Var.d.n(null, d11Var2);
            return dj9Var2;
        }
        zc7 zc7Var5 = new zc7();
        zc7Var5.X = -1L;
        ad7Var = new ad7();
        zl1 zl1Var4 = tz0Var.Y;
        zl1Var4.getClass();
        yc7Var = new yc7();
        j2 = j;
        dj9Var = dj9Var2;
        j3 = jNanoTime4;
        context3 = context2;
        zl1Var = zl1Var4;
        gs0Var2 = gs0Var;
        z2 = z;
        zc7Var = zc7Var5;
        tz0Var2 = tz0Var;
        bqVar2 = bqVar;
        rb8Var2 = rb8Var;
        int i32 = mz0.a;
        str = rb8Var2.a;
        bqVar2.getClass();
        str.getClass();
        d11Var = d11Var2;
        jm1 jm1Var32 = jm1Var;
        if (zp8.N(str, "local:", false)) {
        }
        ad7Var2 = ad7Var;
        jz0Var = (jz0) g76Var.X;
        bz0 bz0Var522 = (bz0) g76Var.Y;
        if (jz0Var != null) {
        }
    }
}
