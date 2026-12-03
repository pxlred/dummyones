package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.metrics.LogSessionId;
import android.os.Looper;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class r81 implements yw, q76, ar8 {
    public static final vv2 j0 = new vv2(25);
    public Object X;
    public Object Y;
    public Object Z;
    public Object h0;
    public Object i0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.util.List] */
    public r81(cp cpVar, r02 r02Var, zv2 zv2Var, b89 b89Var, List list, boolean z) {
        int i;
        String str;
        int i2;
        List list2;
        cp cpVar2 = cpVar;
        b89 b89Var2 = b89Var;
        this.X = cpVar2;
        this.Y = list;
        final byte b = 0;
        f13 f13Var = new f13(this) { // from class: po5
            public final /* synthetic */ r81 Y;

            {
                this.Y = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v11 */
            /* JADX WARN: Type inference failed for: r0v12 */
            /* JADX WARN: Type inference failed for: r0v15 */
            /* JADX WARN: Type inference failed for: r0v18 */
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v3 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v6 */
            /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v9 */
            @Override // defpackage.f13
            public final Object a() {
                byte b2 = b;
                p76 p76Var = null;
                int i3 = 1;
                r81 r81Var = this.Y;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = (ArrayList) r81Var.Z;
                        if (!arrayList.isEmpty()) {
                            ?? r0 = arrayList.get(0);
                            float fB = ((p76) r0).a.b();
                            int size = arrayList.size() - 1;
                            boolean z2 = r0;
                            if (1 <= size) {
                                while (true) {
                                    Object obj = arrayList.get(i3);
                                    float fB2 = ((p76) obj).a.b();
                                    r0 = z2;
                                    if (Float.compare(fB, fB2) < 0) {
                                        r0 = obj;
                                        fB = fB2;
                                    }
                                    if (i3 != size) {
                                        i3++;
                                        z2 = r0;
                                    }
                                }
                            }
                            p76Var = r0;
                        }
                        p76 p76Var2 = p76Var;
                        return Float.valueOf(p76Var2 != null ? p76Var2.a.b() : 0.0f);
                    default:
                        ArrayList arrayList2 = (ArrayList) r81Var.Z;
                        if (!arrayList2.isEmpty()) {
                            ?? r02 = arrayList2.get(0);
                            float fC = ((p76) r02).a.m0.c();
                            int size2 = arrayList2.size() - 1;
                            boolean z3 = r02;
                            if (1 <= size2) {
                                while (true) {
                                    Object obj2 = arrayList2.get(i3);
                                    float fC2 = ((p76) obj2).a.m0.c();
                                    r02 = z3;
                                    if (Float.compare(fC, fC2) < 0) {
                                        r02 = obj2;
                                        fC = fC2;
                                    }
                                    if (i3 != size2) {
                                        i3++;
                                        z3 = r02;
                                    }
                                }
                            }
                            p76Var = r02;
                        }
                        p76 p76Var3 = p76Var;
                        return Float.valueOf(p76Var3 != null ? p76Var3.a.m0.c() : 0.0f);
                }
            }
        };
        fc4 fc4Var = fc4.Y;
        this.h0 = q42.I(fc4Var, f13Var);
        final byte b2 = 1;
        this.i0 = q42.I(fc4Var, new f13(this) { // from class: po5
            public final /* synthetic */ r81 Y;

            {
                this.Y = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v11 */
            /* JADX WARN: Type inference failed for: r0v12 */
            /* JADX WARN: Type inference failed for: r0v15 */
            /* JADX WARN: Type inference failed for: r0v18 */
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v3 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v6 */
            /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v9 */
            @Override // defpackage.f13
            public final Object a() {
                byte b22 = b2;
                p76 p76Var = null;
                int i3 = 1;
                r81 r81Var = this.Y;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) r81Var.Z;
                        if (!arrayList.isEmpty()) {
                            ?? r0 = arrayList.get(0);
                            float fB = ((p76) r0).a.b();
                            int size = arrayList.size() - 1;
                            boolean z2 = r0;
                            if (1 <= size) {
                                while (true) {
                                    Object obj = arrayList.get(i3);
                                    float fB2 = ((p76) obj).a.b();
                                    r0 = z2;
                                    if (Float.compare(fB, fB2) < 0) {
                                        r0 = obj;
                                        fB = fB2;
                                    }
                                    if (i3 != size) {
                                        i3++;
                                        z2 = r0;
                                    }
                                }
                            }
                            p76Var = r0;
                        }
                        p76 p76Var2 = p76Var;
                        return Float.valueOf(p76Var2 != null ? p76Var2.a.b() : 0.0f);
                    default:
                        ArrayList arrayList2 = (ArrayList) r81Var.Z;
                        if (!arrayList2.isEmpty()) {
                            ?? r02 = arrayList2.get(0);
                            float fC = ((p76) r02).a.m0.c();
                            int size2 = arrayList2.size() - 1;
                            boolean z3 = r02;
                            if (1 <= size2) {
                                while (true) {
                                    Object obj2 = arrayList2.get(i3);
                                    float fC2 = ((p76) obj2).a.m0.c();
                                    r02 = z3;
                                    if (Float.compare(fC, fC2) < 0) {
                                        r02 = obj2;
                                        fC = fC2;
                                    }
                                    if (i3 != size2) {
                                        i3++;
                                        z3 = r02;
                                    }
                                }
                            }
                            p76Var = r02;
                        }
                        p76 p76Var3 = p76Var;
                        return Float.valueOf(p76Var3 != null ? p76Var3.a.m0.c() : 0.0f);
                }
            }
        });
        s76 s76Var = b89Var2.b;
        cp cpVar3 = dp.a;
        ArrayList arrayList = cpVar2.h0;
        String str2 = cpVar2.Y;
        ge2 ge2Var = ge2.X;
        List listK1 = arrayList != null ? i81.k1(arrayList, new vv2((byte) 10)) : ge2Var;
        ArrayList arrayList2 = new ArrayList();
        et etVar = new et();
        int size = listK1.size();
        int i3 = 0;
        int i4 = 0;
        while (i3 < size) {
            bp bpVar = (bp) listK1.get(i3);
            bp bpVarA = bp.a(bpVar, s76Var.a((s76) bpVar.a), b, 14);
            Object obj = bpVarA.a;
            int i5 = bpVarA.c;
            int i6 = bpVarA.b;
            while (i4 < i6 && !etVar.isEmpty()) {
                bp bpVar2 = (bp) etVar.last();
                List list3 = listK1;
                int i7 = bpVar2.c;
                ge2 ge2Var2 = ge2Var;
                Object obj2 = bpVar2.a;
                if (i6 < i7) {
                    arrayList2.add(new bp(i4, i6, obj2));
                    i4 = i6;
                    listK1 = list3;
                    ge2Var = ge2Var2;
                } else {
                    int i8 = size;
                    arrayList2.add(new bp(i4, i7, obj2));
                    i4 = bpVar2.c;
                    while (!etVar.isEmpty() && i4 == ((bp) etVar.last()).c) {
                        etVar.removeLast();
                    }
                    listK1 = list3;
                    ge2Var = ge2Var2;
                    size = i8;
                }
            }
            List list4 = listK1;
            ge2 ge2Var3 = ge2Var;
            int i9 = size;
            if (i4 < i6) {
                arrayList2.add(new bp(i4, i6, s76Var));
                i4 = i6;
            }
            bp bpVar3 = (bp) etVar.h();
            if (bpVar3 != null) {
                int i10 = bpVar3.c;
                Object obj3 = bpVar3.a;
                int i11 = bpVar3.b;
                if (i11 == i6 && i10 == i5) {
                    etVar.removeLast();
                    etVar.addLast(new bp(i6, i5, ((s76) obj3).a((s76) obj)));
                } else if (i11 == i10) {
                    arrayList2.add(new bp(i11, i10, obj3));
                    etVar.removeLast();
                    etVar.addLast(new bp(i6, i5, obj));
                } else {
                    if (i10 < i5) {
                        w57.a();
                        throw null;
                    }
                    etVar.addLast(new bp(i6, i5, ((s76) obj3).a((s76) obj)));
                }
            } else {
                etVar.addLast(new bp(i6, i5, obj));
            }
            i3++;
            listK1 = list4;
            ge2Var = ge2Var3;
            size = i9;
            b = 0;
        }
        ge2 ge2Var4 = ge2Var;
        while (i4 <= str2.length() && !etVar.isEmpty()) {
            bp bpVar4 = (bp) etVar.last();
            Object obj4 = bpVar4.a;
            int i12 = bpVar4.c;
            arrayList2.add(new bp(i4, i12, obj4));
            while (!etVar.isEmpty() && i12 == ((bp) etVar.last()).c) {
                etVar.removeLast();
            }
            i4 = i12;
        }
        if (i4 < str2.length()) {
            arrayList2.add(new bp(i4, str2.length(), s76Var));
        }
        if (arrayList2.isEmpty()) {
            i = 0;
            arrayList2.add(new bp(0, 0, s76Var));
        } else {
            i = 0;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int size2 = arrayList2.size();
        int i13 = i;
        while (i13 < size2) {
            bp bpVar5 = (bp) arrayList2.get(i13);
            int i14 = bpVar5.b;
            int i15 = bpVar5.c;
            String strSubstring = i14 != i15 ? str2.substring(i14, i15) : "";
            List listA = dp.a(cpVar2, i14, i15, new gk((byte) 13));
            cp cpVar4 = new cp(strSubstring, listA == null ? ge2Var4 : listA);
            s76 s76Var2 = (s76) bpVar5.a;
            if (s76Var2.b == 0) {
                str = str2;
                i2 = size2;
                s76Var2 = new s76(s76Var2.a, s76Var.b, s76Var2.c, s76Var2.d, s76Var2.e, s76Var2.f, s76Var2.g, s76Var2.h, s76Var2.i);
            } else {
                str = str2;
                i2 = size2;
            }
            b89 b89Var3 = new b89(b89Var2.a, s76Var.a(s76Var2));
            ?? r5 = cpVar4.X;
            ge2 ge2Var5 = r5 == 0 ? ge2Var4 : r5;
            List list5 = (List) this.Y;
            ArrayList arrayList4 = new ArrayList(list5.size());
            int size3 = list5.size();
            int i16 = 0;
            while (i16 < size3) {
                bp bpVar6 = (bp) list5.get(i16);
                int i17 = bpVar6.b;
                s76 s76Var3 = s76Var;
                int i18 = bpVar6.c;
                if (dp.b(i14, i15, i17, i18)) {
                    if (i14 > i17 || i18 > i15) {
                        hq3.a("placeholder can not overlap with paragraph.");
                    }
                    list2 = list5;
                    arrayList4.add(new bp(i17 - i14, i18 - i14, bpVar6.a));
                } else {
                    list2 = list5;
                }
                i16++;
                list5 = list2;
                s76Var = s76Var3;
            }
            arrayList3.add(new p76(new rj(strSubstring, b89Var3, ge2Var5, arrayList4, zv2Var, r02Var, z), i14, i15));
            i13++;
            cpVar2 = cpVar;
            b89Var2 = b89Var;
            str2 = str;
            size2 = i2;
        }
        this.Z = arrayList3;
    }

    public static void D(int[] iArr, int i, int i2, int i3) {
        if (i == -2) {
            while (i2 <= i3) {
                int i4 = iArr[i2];
                iArr[i2] = (i4 & 31) | (((i4 >> 5) & 31) << 10) | (((i4 >> 10) & 31) << 5);
                i2++;
            }
            return;
        }
        if (i != -1) {
            return;
        }
        while (i2 <= i3) {
            int i5 = iArr[i2];
            iArr[i2] = ((i5 >> 10) & 31) | ((i5 & 31) << 10) | (((i5 >> 5) & 31) << 5);
            i2++;
        }
    }

    public static int E(int i, int i2, int i3) {
        return (i3 > i2 ? i << (i3 - i2) : i >> (i2 - i3)) & ((1 << i3) - 1);
    }

    public static Object H(File file, h13 h13Var) {
        Object tg7Var;
        Object tg7Var2;
        try {
            tg7Var = file.isFile() ? kp2.A0(file, cx0.a) : null;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        String str = (String) tg7Var;
        if (str == null) {
            return null;
        }
        try {
            tg7Var2 = h13Var.b(str);
        } catch (Throwable th2) {
            tg7Var2 = new tg7(th2);
        }
        if (ug7.a(tg7Var2) == null) {
            return tg7Var2;
        }
        file.delete();
        return null;
    }

    public static q62 r(File file, File file2, long j, gk5 gk5Var) {
        if (file.length() != j) {
            file.delete();
            return new p62(s62.j0);
        }
        if (file2.exists()) {
            file2.delete();
        }
        if (!file.renameTo(file2)) {
            try {
                kp2.v0(file, file2, 4);
                file.delete();
            } catch (IOException unused) {
                return new p62(s62.h0);
            }
        }
        gk5Var.l(Long.valueOf(j), Long.valueOf(j));
        return new o62(file2);
    }

    public int A(int i, int i2) {
        while (i > i2) {
            char cCharAt = ((Layout) this.X).getText().charAt(i - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760 && ((tt3.s0(cCharAt, 8192) < 0 || tt3.s0(cCharAt, 8202) > 0 || cCharAt == 8199) && cCharAt != 8287 && cCharAt != 12288)) {
                return i;
            }
            i--;
        }
        return i;
    }

    public void B(String str, l80 l80Var) {
        str.getClass();
        if (str.length() <= 0) {
            qi0.n("method.isEmpty() == true");
            return;
        }
        if (l80Var == null) {
            if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT")) {
                qi0.m(u06.n("method ", str, " must have a request body."));
                return;
            }
        } else if (!k02.M(str)) {
            qi0.m(u06.n("method ", str, " must not have a request body."));
            return;
        }
        this.Y = str;
        this.h0 = l80Var;
    }

    @Override // defpackage.yw
    public ax C(vc2 vc2Var, Looper looper, zw zwVar, oj2 oj2Var) {
        sf5 cx1Var;
        sf5 sf5Var = (sf5) this.h0;
        if (sf5Var == null) {
            bw1 bw1Var = new bw1();
            vc2Var.getClass();
            cx1Var = new cx1((Context) this.X, bw1Var);
        } else {
            cx1Var = sf5Var;
        }
        ny1 ny1Var = new ny1();
        ny1Var.G = true;
        ny1Var.N = false;
        hy1 hy1Var = new hy1(new oy1(ny1Var));
        HashMap map = new HashMap();
        map.put(wh6.c.a, 144179200);
        return new mk2((Context) this.X, vc2Var, cx1Var, (ii) this.Y, oj2Var.a, looper, zwVar, (zw8) this.Z, hy1Var, (LogSessionId) this.i0, new vw1(new h21((byte) 2), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, -1, true, map));
    }

    public void F() {
        if (!((iz1) this.i0).x) {
            ((ar9) this.Z).f(new ez1((iz1) this.i0, (byte) 3), true);
        } else {
            ((Executor) this.X).execute(new x0(this.Y, (byte) 23));
            et1.a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x007b, code lost:
    
        if (r3 != r1.Z) goto L26;
     */
    /* JADX WARN: Path cross not found for [B:22:0x0043, B:26:0x004f], limit reached: 41 */
    /* JADX WARN: Path cross not found for [B:26:0x004f, B:22:0x0043], limit reached: 41 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004c A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x0030, B:35:0x0079, B:26:0x004f, B:28:0x0055, B:29:0x0059, B:31:0x005d, B:32:0x0068, B:22:0x0043, B:25:0x004c, B:19:0x003c), top: B:40:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x0030, B:35:0x0079, B:26:0x004f, B:28:0x0055, B:29:0x0059, B:31:0x005d, B:32:0x0068, B:22:0x0043, B:25:0x004c, B:19:0x003c), top: B:40:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0076 -> B:35:0x0079). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void G(fk1 fk1Var) {
        dw6 dw6Var;
        Object objN;
        int i;
        hg0 hg0Var = (hg0) this.h0;
        et etVar = (et) this.i0;
        if (fk1Var instanceof dw6) {
            dw6Var = (dw6) fk1Var;
            int i2 = dw6Var.k0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dw6Var.k0 = i2 - Integer.MIN_VALUE;
            } else {
                dw6Var = new dw6(this, fk1Var);
            }
        }
        Object obj = dw6Var.i0;
        int i3 = dw6Var.k0;
        jm1 jm1Var = jm1.X;
        try {
            if (i3 == 0) {
                x32.R(obj);
                dw6Var.k0 = 1;
                objN = hg0Var.n(dw6Var);
                if (objN == jm1Var) {
                }
            } else if (i3 == 1) {
                x32.R(obj);
                etVar.addLast(obj);
                if (!etVar.isEmpty()) {
                    for (Object objM = hg0Var.m(); !(objM instanceof hw0); objM = hg0Var.m()) {
                        iw0.b(objM);
                        etVar.addLast(objM);
                    }
                    i = etVar.Z;
                    bm0 bm0Var = (bm0) this.Y;
                    dw6Var.h0 = i;
                    dw6Var.k0 = 2;
                    if (bm0Var.l(etVar, dw6Var) == jm1Var) {
                        return;
                    }
                }
                dw6Var.k0 = 1;
                objN = hg0Var.n(dw6Var);
                if (objN == jm1Var) {
                    return;
                }
                etVar.addLast(objN);
                if (!etVar.isEmpty()) {
                }
                dw6Var.k0 = 1;
                objN = hg0Var.n(dw6Var);
                if (objN == jm1Var) {
                }
            } else if (i3 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
            } else {
                i = dw6Var.h0;
                x32.R(obj);
            }
        } catch (Throwable th) {
            K(th);
            throw th;
        }
    }

    public double I(int i, int i2) {
        double d;
        double[] dArr = (double[]) this.h0;
        int[] iArr = (int[]) this.Y;
        int[] iArr2 = (int[]) this.X;
        if (i == i2) {
            return 1.0d;
        }
        int i3 = iArr2[i + 1];
        int i4 = iArr2[i2 + 1];
        int i5 = iArr2[i];
        int i6 = 1;
        boolean z = i5 == i3;
        boolean z2 = iArr2[i2] == i4;
        if (z && z2) {
            return -1.0d;
        }
        int i7 = i3 - 1;
        while (true) {
            if (i5 > i7) {
                d = 0.0d;
                break;
            }
            int i8 = (i5 + i7) >>> i6;
            int i9 = iArr[i8];
            if (i9 >= i2) {
                if (i9 <= i2) {
                    d = dArr[i8];
                    break;
                }
                i7 = i8 - 1;
            } else {
                i5 = i8 + 1;
            }
            i6 = 1;
        }
        double dZ = 0.0d;
        if (z || z2) {
            return d;
        }
        int i10 = iArr2[i];
        int i11 = iArr2[i2];
        double d2 = 0.0d;
        while (i10 < i3 && i11 < i4) {
            int i12 = iArr[i10];
            int i13 = iArr[i11];
            if (i12 < i13) {
                i10++;
            } else {
                if (i12 <= i13) {
                    d2 += dArr[i10] * dArr[i11];
                    i10++;
                }
                i11++;
            }
        }
        if (d2 > 0.0d) {
            double[] dArr2 = (double[]) this.i0;
            dZ = v62.z(d2 / (dArr2[i] * dArr2[i2]), 0.0d, 1.0d);
        }
        return Math.max(d, 0.85d * dZ);
    }

    public pz1 J(String str) {
        pz1 pz1Var;
        str.getClass();
        synchronized (((HashMap) this.i0)) {
            try {
                HashMap map = (HashMap) this.i0;
                Object objV = map.get(str);
                if (objV == null) {
                    objV = rr5.v((im1) this.Y, null, new gb((Object) this, (Object) str, (ek1) null, (byte) 9), 3);
                    map.put(str, objV);
                }
                pz1Var = (pz1) objV;
            } catch (Throwable th) {
                throw th;
            }
        }
        return pz1Var;
    }

    public void K(Throwable th) {
        et etVar = (et) this.i0;
        hg0 hg0Var = (hg0) this.h0;
        if (hg0Var.e(th, false)) {
            for (Object objM = hg0Var.m(); !(objM instanceof hw0); objM = hg0Var.m()) {
                iw0.b(objM);
                etVar.addLast(objM);
            }
            if (etVar.isEmpty()) {
                return;
            }
            ((h13) this.X).b(new ArrayList(etVar));
            etVar.clear();
        }
    }

    public Object L(io7 io7Var) {
        try {
            t.A((File) this.h0, ((p34) this.Y).c(io7.Companion.serializer(), io7Var));
            return dj9.a;
        } catch (Throwable th) {
            return new tg7(th);
        }
    }

    public void M(String str, Object obj) {
        str.getClass();
        ((LinkedHashMap) this.X).put(str, obj);
        sj8 sj8Var = (sj8) ((LinkedHashMap) this.Z).get(str);
        if (sj8Var != null) {
            sj8Var.m(obj);
        }
        sj8 sj8Var2 = (sj8) ((LinkedHashMap) this.h0).get(str);
        if (sj8Var2 != null) {
            sj8Var2.m(obj);
        }
    }

    public boolean N(float[] fArr) {
        i76[] i76VarArr = (i76[]) this.h0;
        if (i76VarArr != null && i76VarArr.length > 0) {
            for (i76 i76Var : i76VarArr) {
                i76Var.getClass();
                float f = fArr[2];
                if (f < 0.95f && f > 0.05f) {
                    float f2 = fArr[0];
                    if (f2 < 10.0f || f2 > 37.0f || fArr[1] > 0.82f) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public boolean O(Object obj) {
        return !(((hg0) this.h0).b(obj) instanceof hw0);
    }

    public void P(String str) {
        str.getClass();
        if (zp8.N(str, "ws:", true)) {
            str = "http:".concat(str.substring(3));
        } else if (zp8.N(str, "wss:", true)) {
            str = "https:".concat(str.substring(4));
        }
        yg3 yg3Var = new yg3();
        yg3Var.f(null, str);
        this.X = yg3Var.c();
    }

    public kk9 Q(t77 t77Var, File file, long j, boolean z, long j2, gk5 gk5Var, z52 z52Var) throws IOException {
        boolean z2;
        long j3;
        f13 f13Var = (f13) this.Z;
        FileOutputStream fileOutputStream = new FileOutputStream(file, z);
        try {
            byte[] bArr = new byte[65536];
            long jLongValue = ((Number) f13Var.a()).longValue();
            InputStream inputStreamD = t77Var.d();
            long j4 = j;
            long j5 = jLongValue;
            long j6 = j4;
            while (true) {
                try {
                    zl1 zl1Var = z52Var.Y;
                    zl1Var.getClass();
                    y12.T(zl1Var);
                    int i = inputStreamD.read(bArr);
                    z2 = false;
                    j3 = j6;
                    if (i < 0) {
                        break;
                    }
                    j6 = j3 + i;
                    if (j6 > j2) {
                        z2 = true;
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i);
                    long jLongValue2 = ((Number) f13Var.a()).longValue();
                    gd7 gd7Var = qk9.a;
                    if (j6 != j4 && (j6 >= j2 || jLongValue2 - j5 >= 250)) {
                        gk5Var.l(new Long(j6), new Long(j2));
                        j4 = j6;
                        j5 = jLongValue2;
                    }
                } finally {
                }
            }
            inputStreamD.close();
            fileOutputStream.flush();
            try {
                fileOutputStream.getFD().sync();
            } catch (Throwable unused) {
            }
            fileOutputStream.close();
            if (!z2) {
                return j3 == j2 ? hk9.a : new ik9(s62.X);
            }
            file.delete();
            return new ik9(s62.j0);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                s38.w0(fileOutputStream, th);
                throw th2;
            }
        }
    }

    @Override // defpackage.q76
    public boolean a() {
        ArrayList arrayList = (ArrayList) this.Z;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((p76) arrayList.get(i)).a.a()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.q76
    public float b() {
        return ((Number) ((g84) this.h0).getValue()).floatValue();
    }

    @Override // defpackage.q76
    public float c() {
        return ((Number) ((g84) this.i0).getValue()).floatValue();
    }

    public void d(cm cmVar, k21 k21Var) {
        ((ArrayList) this.X).add(new g76(cmVar, k21Var));
    }

    public void e(go2 go2Var, k21 k21Var) {
        ((ArrayList) this.h0).add(new r4(go2Var, k21Var, (byte) 25));
    }

    @Override // defpackage.ar8
    public int f(long j) {
        long[] jArr = (long[]) this.Y;
        int iA = ao9.a(jArr, j, false);
        if (iA < jArr.length) {
            return iA;
        }
        return -1;
    }

    public et0 g(u70 u70Var, f13 f13Var) {
        int i;
        int i2;
        int i3;
        yc7 yc7Var = new yc7();
        yc7Var.X = -1;
        synchronized (this.X) {
            Throwable th = (Throwable) this.Y;
            if (th != null) {
                u70Var.b(th);
                return t.F0;
            }
            ny nyVar = (ny) this.Z;
            do {
                i = nyVar.get();
                i2 = i + 1;
            } while (!nyVar.compareAndSet(i, i2));
            boolean z = (134217727 & i2) == 1;
            yc7Var.X = (i2 >>> 27) & 15;
            ((lq5) this.h0).a(u70Var);
            if (z) {
                try {
                    f13Var.a();
                } catch (Throwable th2) {
                    synchronized (this.X) {
                        try {
                            if (((Throwable) this.Y) == null) {
                                this.Y = th2;
                                lq5 lq5Var = (lq5) this.h0;
                                Object[] objArr = lq5Var.a;
                                int i4 = lq5Var.b;
                                for (int i5 = 0; i5 < i4; i5++) {
                                    ((u70) objArr[i5]).b(th2);
                                }
                                ((lq5) this.h0).d();
                                ny nyVar2 = (ny) this.Z;
                                do {
                                    i3 = nyVar2.get();
                                } while (!nyVar2.compareAndSet(i3, ((((i3 >>> 27) & 15) + 1) & 15) << 27));
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }
            return new ka4(new eb((Object) u70Var, (Object) this, (Object) yc7Var, (byte) 6));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bidi h(int i) {
        Bidi bidi;
        Layout layout = (Layout) this.X;
        ArrayList arrayList = (ArrayList) this.Z;
        ArrayList arrayList2 = (ArrayList) this.Y;
        boolean[] zArr = (boolean[]) this.h0;
        if (zArr[i]) {
            return (Bidi) arrayList2.get(i);
        }
        int iIntValue = i == 0 ? 0 : ((Number) arrayList.get(i - 1)).intValue();
        int iIntValue2 = ((Number) arrayList.get(i)).intValue();
        int i2 = iIntValue2 - iIntValue;
        char[] cArr = (char[]) this.i0;
        if (cArr == null || cArr.length < i2) {
            cArr = new char[i2];
        }
        char[] cArr2 = cArr;
        TextUtils.getChars(layout.getText(), iIntValue, iIntValue2, cArr2, 0);
        if (Bidi.requiresBidi(cArr2, 0, i2)) {
            bidi = new Bidi(cArr2, 0, null, 0, i2, layout.getParagraphDirection(layout.getLineForOffset(y(i))) == -1 ? 1 : 0);
            if (bidi.getRunCount() == 1) {
            }
        } else {
            bidi = null;
        }
        arrayList2.set(i, bidi);
        zArr[i] = true;
        if (bidi != null) {
            char[] cArr3 = (char[]) this.i0;
            cArr2 = cArr2 == cArr3 ? null : cArr3;
        }
        this.i0 = cArr2;
        return bidi;
    }

    public pz1 i(String str) {
        pz1 pz1Var;
        str.getClass();
        synchronized (((HashMap) this.h0)) {
            try {
                HashMap map = (HashMap) this.h0;
                Object objV = map.get(str);
                if (objV == null) {
                    objV = rr5.v((im1) this.Y, null, new gb((Object) this, (Object) str, (ek1) null, (byte) 8), 3);
                    map.put(str, objV);
                }
                pz1Var = (pz1) objV;
            } catch (Throwable th) {
                throw th;
            }
        }
        return pz1Var;
    }

    public double j(int i, double[] dArr, hs3 hs3Var) {
        int[] iArr = (int[]) this.Y;
        int i2 = hs3Var.b + 1;
        hs3Var.b = i2;
        int[] iArr2 = hs3Var.a;
        iArr2[i] = i2;
        int[] iArr3 = (int[]) this.X;
        int i3 = iArr3[i + 1];
        double dMax = 0.0d;
        for (int i4 = iArr3[i]; i4 < i3; i4++) {
            int i5 = iArr[i4];
            if (iArr2[i5] != i2) {
                iArr2[i5] = i2;
                if (dArr[i5] > 0.0d) {
                    double dI = I(i, i5);
                    if (dI < 0.0d) {
                        dI = 0.0d;
                    }
                    dMax = Math.max(dMax, dI * dArr[i5]);
                }
            }
            int i6 = iArr3[i5 + 1];
            for (int i7 = iArr3[i5]; i7 < i6; i7++) {
                int i8 = iArr[i7];
                if (iArr2[i8] != i2) {
                    iArr2[i8] = i2;
                    if (dArr[i8] > 0.0d) {
                        double dI2 = I(i, i8);
                        if (dI2 < 0.0d) {
                            dI2 = 0.0d;
                        }
                        dMax = Math.max(dMax, dI2 * dArr[i8]);
                    }
                }
            }
        }
        return dMax;
    }

    @Override // defpackage.ar8
    public long k(int i) {
        return ((long[]) this.Y)[i];
    }

    @Override // defpackage.ar8
    public List l(long j) {
        sg9 sg9Var = (sg9) this.X;
        Map map = (Map) this.Z;
        HashMap map2 = (HashMap) this.h0;
        HashMap map3 = (HashMap) this.i0;
        ArrayList arrayList = new ArrayList();
        sg9Var.g(j, sg9Var.h, arrayList);
        TreeMap treeMap = new TreeMap();
        sg9Var.i(j, false, sg9Var.h, treeMap);
        sg9Var.h(j, map, map2, sg9Var.h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Pair pair = (Pair) obj;
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                vg9 vg9Var = (vg9) map2.get(pair.first);
                vg9Var.getClass();
                arrayList2.add(new kq1(null, null, null, bitmapDecodeByteArray, vg9Var.c, 0, vg9Var.e, vg9Var.b, 0, Integer.MIN_VALUE, -3.4028235E38f, vg9Var.f, vg9Var.g, false, -16777216, vg9Var.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            vg9 vg9Var2 = (vg9) map2.get(entry.getKey());
            vg9Var2.getClass();
            jq1 jq1Var = (jq1) entry.getValue();
            CharSequence charSequence = jq1Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (n02 n02Var : (n02[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), n02.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(n02Var), spannableStringBuilder.getSpanEnd(n02Var), (CharSequence) "");
            }
            for (int i2 = 0; i2 < spannableStringBuilder.length(); i2++) {
                if (spannableStringBuilder.charAt(i2) == ' ') {
                    int i3 = i2 + 1;
                    int i4 = i3;
                    while (i4 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i4) == ' ') {
                        i4++;
                    }
                    int i5 = i4 - i3;
                    if (i5 > 0) {
                        spannableStringBuilder.delete(i2, i5 + i2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i6 = 0; i6 < spannableStringBuilder.length() - 1; i6++) {
                if (spannableStringBuilder.charAt(i6) == '\n') {
                    int i7 = i6 + 1;
                    if (spannableStringBuilder.charAt(i7) == ' ') {
                        spannableStringBuilder.delete(i7, i6 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i8 = 0; i8 < spannableStringBuilder.length() - 1; i8++) {
                if (spannableStringBuilder.charAt(i8) == ' ') {
                    int i9 = i8 + 1;
                    if (spannableStringBuilder.charAt(i9) == '\n') {
                        spannableStringBuilder.delete(i8, i9);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            float f = vg9Var2.c;
            int i10 = vg9Var2.d;
            jq1Var.e = f;
            jq1Var.f = i10;
            jq1Var.g = vg9Var2.e;
            jq1Var.h = vg9Var2.b;
            jq1Var.l = vg9Var2.f;
            float f2 = vg9Var2.i;
            int i11 = vg9Var2.h;
            jq1Var.k = f2;
            jq1Var.j = i11;
            jq1Var.p = vg9Var2.j;
            arrayList2.add(jq1Var.a());
        }
        return arrayList2;
    }

    public df7 m() {
        Map mapUnmodifiableMap;
        zg3 zg3Var = (zg3) this.X;
        if (zg3Var == null) {
            qi0.p("url == null");
            return null;
        }
        String str = (String) this.Y;
        i93 i93VarK = ((tl2) this.Z).k();
        l80 l80Var = (l80) this.h0;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.i0;
        byte[] bArr = zn9.a;
        linkedHashMap.getClass();
        if (linkedHashMap.isEmpty()) {
            mapUnmodifiableMap = he2.X;
        } else {
            mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            mapUnmodifiableMap.getClass();
        }
        return new df7(zg3Var, str, i93VarK, l80Var, mapUnmodifiableMap);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        if (r9 == r6) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r7v0, types: [r81] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [ax7] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v0, types: [h13] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object n(h13 h13Var, fk1 fk1Var) {
        lc3 lc3Var;
        ax7 ax7Var;
        h13 h13Var2;
        bx7 bx7Var;
        if (fk1Var instanceof lc3) {
            lc3Var = (lc3) fk1Var;
            int i = lc3Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                lc3Var.l0 = i - Integer.MIN_VALUE;
            } else {
                lc3Var = new lc3(this, fk1Var);
            }
        }
        Object objB = lc3Var.j0;
        int i2 = lc3Var.l0;
        Object obj = null;
        jm1 jm1Var = jm1.X;
        try {
            try {
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                Log.w("Auvalys", "home: " + e2.getClass().getSimpleName() + ": " + e2.getMessage());
                ax7Var = this;
            }
            if (i2 == 0) {
                x32.R(objB);
                bx7 bx7Var2 = (bx7) this.Z;
                lc3Var.h0 = (vt8) h13Var;
                lc3Var.i0 = bx7Var2;
                lc3Var.l0 = 1;
                Object objA = bx7Var2.a(lc3Var);
                bx7Var = bx7Var2;
                h13Var2 = h13Var;
                if (objA != jm1Var) {
                }
                return jm1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bx7 bx7Var3 = lc3Var.i0;
                x32.R(objB);
                this = bx7Var3;
                obj = objB;
                ax7Var = this;
                return obj;
            }
            bx7 bx7Var4 = lc3Var.i0;
            h13 h13Var3 = (h13) lc3Var.h0;
            x32.R(objB);
            bx7Var = bx7Var4;
            h13Var2 = h13Var3;
            lc3Var.h0 = null;
            lc3Var.i0 = bx7Var;
            lc3Var.l0 = 2;
            objB = h13Var2.b(lc3Var);
            this = bx7Var;
        } finally {
            this.c();
        }
    }

    public bl0 o(hn0 hn0Var, Map map, Map map2) {
        hn0Var.getClass();
        map.getClass();
        map2.getClass();
        x89 x89Var = (x89) this.X;
        jo0 jo0Var = (jo0) this.Y;
        sn8 sn8Var = (sn8) this.Z;
        hp8 hp8Var = (hp8) this.i0;
        jm0 jm0Var = (jm0) this.h0;
        jm0Var.getClass();
        jm0Var.b.getClass();
        kp0 kp0Var = lp0.i;
        lp0 lp0VarA = jm0Var.a.a(jo0Var.a);
        kp0Var.getClass();
        return new bl0(hn0Var, x89Var, map, map2, sn8Var, hp8Var, kp0.c(lp0VarA));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void p(ep0 ep0Var, ep0 ep0Var2, at8 at8Var, at8 at8Var2, Map.Entry entry) {
        at8 at8Var3 = (at8) entry.getValue();
        o32.z("DualSurfaceProcessorNode", "     -> outputEdge = " + at8Var3);
        a40 a40Var = new a40(at8Var.g.a, ((k30) entry.getKey()).a.d, at8Var.c ? ep0Var : null, ((k30) entry.getKey()).a.f, ((k30) entry.getKey()).a.g);
        a40 a40Var2 = new a40(at8Var2.g.a, ((k30) entry.getKey()).b.d, at8Var2.c ? ep0Var2 : null, ((k30) entry.getKey()).b.f, ((k30) entry.getKey()).b.g);
        int i = ((k30) entry.getKey()).a.c;
        at8Var3.getClass();
        kl8.h();
        at8Var3.a();
        d6.w("Consumer can only be linked once.", !at8Var3.j);
        at8Var3.j = true;
        zs8 zs8Var = at8Var3.l;
        nv0 nv0VarN0 = r55.n0(zs8Var.c(), new ys8(at8Var3, zs8Var, i, a40Var, a40Var2), s55.B());
        nv0VarN0.a(new n23(nv0VarN0, new yq3(this, at8Var3, false, (byte) 19), 0 == true ? 1 : 0), s55.B());
    }

    @Override // defpackage.ar8
    public int q() {
        return ((long[]) this.Y).length;
    }

    public void s(h13 h13Var) {
        int i;
        synchronized (this.X) {
            try {
                lq5 lq5Var = (lq5) this.h0;
                this.h0 = (lq5) this.i0;
                this.i0 = lq5Var;
                ny nyVar = (ny) this.Z;
                do {
                    i = nyVar.get();
                } while (!nyVar.compareAndSet(i, ((((i >>> 27) & 15) + 1) & 15) << 27));
                int i2 = lq5Var.b;
                for (int i3 = 0; i3 < i2; i3++) {
                    h13Var.b(lq5Var.g(i3));
                }
                lq5Var.d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void t() {
        B("GET", null);
    }

    public te5 u() {
        q85 q85Var = ((oc5) this.h0).j0;
        if (q85Var != null) {
            return q85Var.d;
        }
        qi0.p("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        return null;
    }

    public float v(int i, boolean z) {
        Layout layout = (Layout) this.X;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i));
        if (i > lineEnd) {
            i = lineEnd;
        }
        return z ? layout.getPrimaryHorizontal(i) : layout.getSecondaryHorizontal(i);
    }

    public float w(int i, boolean z, boolean z2) {
        int i2;
        int i3;
        Layout layout = (Layout) this.X;
        if (!z2) {
            return v(i, z);
        }
        int iA = k02.A(layout, i, z2);
        int lineStart = layout.getLineStart(iA);
        int lineEnd = layout.getLineEnd(iA);
        if (i != lineStart && i != lineEnd) {
            return v(i, z);
        }
        if (i == 0 || i == layout.getText().length()) {
            return v(i, z);
        }
        int iX = x(i, z2);
        boolean z3 = layout.getParagraphDirection(layout.getLineForOffset(y(iX))) == -1;
        int iA2 = A(lineEnd, lineStart);
        int iY = y(iX);
        int i4 = lineStart - iY;
        int i5 = iA2 - iY;
        Bidi bidiH = h(iX);
        Bidi bidiCreateLineBidi = bidiH != null ? bidiH.createLineBidi(i4, i5) : null;
        if (bidiCreateLineBidi == null || bidiCreateLineBidi.getRunCount() == 1) {
            boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart);
            if (z || z3 == zIsRtlCharAt) {
                z3 = !z3;
            }
            return i == lineStart ? z3 : !z3 ? layout.getLineLeft(iA) : layout.getLineRight(iA);
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        a74[] a74VarArr = new a74[runCount];
        for (int i6 = 0; i6 < runCount; i6++) {
            a74VarArr[i6] = new a74(bidiCreateLineBidi.getRunStart(i6) + lineStart, bidiCreateLineBidi.getRunLimit(i6) + lineStart, bidiCreateLineBidi.getRunLevel(i6) % 2 == 1);
        }
        int runCount2 = bidiCreateLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i7 = 0; i7 < runCount2; i7++) {
            bArr[i7] = (byte) bidiCreateLineBidi.getRunLevel(i7);
        }
        Bidi.reorderVisually(bArr, 0, a74VarArr, 0, runCount);
        if (i == lineStart) {
            int i8 = 0;
            while (true) {
                if (i8 >= runCount) {
                    i3 = -1;
                    break;
                }
                if (a74VarArr[i8].a == i) {
                    i3 = i8;
                    break;
                }
                i8++;
            }
            boolean z4 = (z || z3 == a74VarArr[i3].c) ? !z3 : z3;
            return (i3 == 0 && z4) ? layout.getLineLeft(iA) : (i3 != runCount - 1 || z4) ? z4 ? layout.getPrimaryHorizontal(a74VarArr[i3 - 1].a) : layout.getPrimaryHorizontal(a74VarArr[i3 + 1].a) : layout.getLineRight(iA);
        }
        int iA3 = i > iA2 ? A(i, lineStart) : i;
        int i9 = 0;
        while (true) {
            if (i9 >= runCount) {
                i2 = -1;
                break;
            }
            if (a74VarArr[i9].b == iA3) {
                i2 = i9;
                break;
            }
            i9++;
        }
        boolean z5 = (z || z3 == a74VarArr[i2].c) ? z3 : !z3;
        return (i2 == 0 && z5) ? layout.getLineLeft(iA) : (i2 != runCount - 1 || z5) ? z5 ? layout.getPrimaryHorizontal(a74VarArr[i2 - 1].b) : layout.getPrimaryHorizontal(a74VarArr[i2 + 1].b) : layout.getLineRight(iA);
    }

    public int x(int i, boolean z) {
        ArrayList arrayList = (ArrayList) this.Z;
        int iZ = r55.z(arrayList, Integer.valueOf(i));
        int i2 = iZ < 0 ? -(iZ + 1) : iZ + 1;
        if (z && i2 > 0) {
            int i3 = i2 - 1;
            if (i == ((Number) arrayList.get(i3)).intValue()) {
                return i3;
            }
        }
        return i2;
    }

    public int y(int i) {
        if (i == 0) {
            return 0;
        }
        return ((Number) ((ArrayList) this.Z).get(i - 1)).intValue();
    }

    public void z(String str, String str2) {
        str.getClass();
        str2.getClass();
        ((tl2) this.Z).r(str, str2);
    }

    public r81(byte b) {
        switch (b) {
            case DictionaryEntry.READING /* 11 */:
                this.X = new l77();
                double[] dArr = new double[2048];
                int i = 0;
                while (i < 2048) {
                    int i2 = i + 1;
                    dArr[i] = 0.5d - (Math.cos((i2 * 6.283185307179586d) / 2049.0d) * 0.5d);
                    i = i2;
                }
                this.Y = dArr;
                this.Z = new double[2048];
                int i3 = ((l77) this.X).a;
                this.h0 = new double[i3];
                this.i0 = new double[i3];
                break;
            case 14:
                this.i0 = new LinkedHashMap();
                this.Y = "GET";
                this.Z = new tl2((byte) 1);
                break;
            default:
                this.X = new Object();
                this.Z = new ny(0);
                this.h0 = new lq5();
                this.i0 = new lq5();
                break;
        }
    }

    public r81(sg9 sg9Var, HashMap map, HashMap map2, HashMap map3) {
        this.X = sg9Var;
        this.h0 = map2;
        this.i0 = map3;
        this.Z = Collections.unmodifiableMap(map);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        sg9Var.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.Y = jArr;
    }

    public r81(Map map) {
        map.getClass();
        this.X = new LinkedHashMap(map);
        this.Y = new LinkedHashMap();
        this.Z = new LinkedHashMap();
        this.h0 = new LinkedHashMap();
        this.i0 = new nd1(this, (byte) 2);
    }

    public r81(sy5 sy5Var, String str) {
        e59 e59Var = new e59((byte) 27);
        fk9 fk9Var = fk9.l0;
        z28 z28Var = new z28(2, null, (byte) 1);
        this.X = sy5Var;
        this.Y = e59Var;
        this.Z = fk9Var;
        this.h0 = str;
        this.i0 = z28Var;
    }

    public r81(oc5 oc5Var) {
        this.i0 = oc5Var;
        this.h0 = oc5Var;
        this.Z = new ArrayList();
    }

    public r81(xd5 xd5Var, List list) {
        int i;
        this.Z = xd5Var;
        Iterator it = list.iterator();
        int length = 0;
        while (it.hasNext()) {
            lw6 lw6Var = (lw6) it.next();
            xd5 xd5Var2 = (xd5) this.Z;
            String[] strArr = lw6Var.m;
            String[] strArr2 = lw6Var.l;
            String[] strArr3 = lw6Var.i;
            if (lw6Var.v != xd5Var2) {
                int length2 = strArr3.length;
                int[] iArr = new int[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    iArr[i2] = xd5Var2.u(strArr3[i2]);
                }
                lw6Var.w = iArr;
                int length3 = strArr2.length;
                int[] iArr2 = new int[length3];
                for (int i3 = 0; i3 < length3; i3++) {
                    iArr2[i3] = xd5Var2.u(strArr2[i3]);
                }
                lw6Var.x = iArr2;
                int length4 = strArr.length;
                int[] iArr3 = new int[length4];
                for (int i4 = 0; i4 < length4; i4++) {
                    iArr3[i4] = xd5Var2.u(strArr[i4]);
                }
                lw6Var.y = iArr3;
                lw6Var.v = xd5Var2;
            }
            length += strArr2.length;
        }
        long[] jArr = new long[length * 2];
        Iterator it2 = list.iterator();
        int i5 = 0;
        while (it2.hasNext()) {
            lw6 lw6Var2 = (lw6) it2.next();
            int length5 = lw6Var2.x.length;
            for (int i6 = 0; i6 < length5; i6++) {
                int i7 = lw6Var2.x[i6];
                int i8 = lw6Var2.y[i6];
                if (i7 >= 0 && i8 >= 0 && i7 != i8) {
                    long j = 255 - lw6Var2.n[i6];
                    int i9 = i5 + 1;
                    long j2 = i7;
                    long j3 = i8;
                    jArr[i5] = (j2 << 40) | (j3 << 8) | j;
                    i5 += 2;
                    jArr[i9] = (j2 << 8) | (j3 << 40) | j;
                }
            }
        }
        Arrays.sort(jArr, 0, i5);
        int size = ((List) ((xd5) this.Z).Y).size();
        this.X = new int[size + 1];
        int[] iArr4 = new int[i5];
        double[] dArr = new double[i5];
        long j4 = -1;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i5) {
            long j5 = jArr[i10];
            long j6 = j5 >>> 8;
            if (j6 != j4) {
                i = size;
                iArr4[i11] = (int) (j6 & 4294967295L);
                dArr[i11] = (255 - ((int) (255 & j5))) / 100.0d;
                int[] iArr5 = (int[]) this.X;
                int i12 = ((int) (j5 >>> 40)) + 1;
                iArr5[i12] = iArr5[i12] + 1;
                i11++;
                j4 = j6;
            } else {
                i = size;
            }
            i10++;
            size = i;
        }
        int i13 = size;
        int i14 = 0;
        while (i14 < i13) {
            int[] iArr6 = (int[]) this.X;
            int i15 = i14 + 1;
            iArr6[i15] = iArr6[i15] + iArr6[i14];
            i14 = i15;
        }
        this.Y = Arrays.copyOf(iArr4, i11);
        this.h0 = Arrays.copyOf(dArr, i11);
        this.i0 = new double[i13];
        int i16 = 0;
        while (i16 < i13) {
            int[] iArr7 = (int[]) this.X;
            int i17 = i16 + 1;
            int i18 = iArr7[i17];
            double d = 0.0d;
            for (int i19 = iArr7[i16]; i19 < i18; i19++) {
                double d2 = ((double[]) this.h0)[i19];
                d += d2 * d2;
            }
            ((double[]) this.i0)[i16] = Math.sqrt(d);
            i16 = i17;
        }
    }
}
