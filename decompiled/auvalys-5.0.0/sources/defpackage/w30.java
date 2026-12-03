package defpackage;

import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Surface;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.lang.reflect.GenericDeclaration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w30 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public w30(zh6 zh6Var, fy7 fy7Var, jh6 jh6Var, fm3 fm3Var, Bundle bundle, py7 py7Var) {
        this.a = zh6Var;
        this.b = fy7Var;
        this.c = jh6Var;
        this.d = fm3Var;
        this.e = bundle == null ? Bundle.EMPTY : bundle;
        this.f = py7Var;
    }

    public static tf5 d(nh6 nh6Var, fm3 fm3Var, tf5 tf5Var, ia9 ia9Var) {
        la9 la9VarV0 = nh6Var.v0();
        int iZ = nh6Var.z();
        Object objL = la9VarV0.p() ? null : la9VarV0.l(iZ);
        int iB = (nh6Var.m() || la9VarV0.p()) ? -1 : la9VarV0.f(iZ, ia9Var, false).b(ao9.L(nh6Var.K0()) - ia9Var.e);
        for (int i = 0; i < fm3Var.size(); i++) {
            tf5 tf5Var2 = (tf5) fm3Var.get(i);
            if (i(tf5Var2, objL, nh6Var.m(), nh6Var.l0(), nh6Var.L(), iB)) {
                return tf5Var2;
            }
        }
        if (fm3Var.isEmpty() && tf5Var != null && i(tf5Var, objL, nh6Var.m(), nh6Var.l0(), nh6Var.L(), iB)) {
            return tf5Var;
        }
        return null;
    }

    public static boolean i(tf5 tf5Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = tf5Var.a;
        int i4 = tf5Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (z && i4 == i && tf5Var.c == i2) {
            return true;
        }
        return !z && i4 == -1 && tf5Var.e == i3;
    }

    public static av1 m(DataInputStream dataInputStream) {
        int i = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            String utf = dataInputStream.readUTF();
            int i3 = dataInputStream.readInt();
            if (i3 < 0) {
                ju1.q(u06.k(i3, "Invalid value size: "));
                return null;
            }
            int iMin = Math.min(i3, 10485760);
            byte[] bArrCopyOf = ao9.b;
            int i4 = 0;
            while (i4 != i3) {
                int i5 = i4 + iMin;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i5);
                dataInputStream.readFully(bArrCopyOf, i4, iMin);
                iMin = Math.min(i3 - i5, 10485760);
                i4 = i5;
            }
            map.put(utf, bArrCopyOf);
        }
        return new av1(map);
    }

    public static void q(av1 av1Var, DataOutputStream dataOutputStream) {
        Set<Map.Entry> setEntrySet = av1Var.b.entrySet();
        dataOutputStream.writeInt(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            dataOutputStream.writeUTF((String) entry.getKey());
            byte[] bArr = (byte[]) entry.getValue();
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
    }

    public void a(yy2 yy2Var, tf5 tf5Var, la9 la9Var) {
        if (tf5Var == null) {
            return;
        }
        if (la9Var.b(tf5Var.a) != -1) {
            yy2Var.v(tf5Var, la9Var);
            return;
        }
        la9 la9Var2 = (la9) ((od7) this.c).get(tf5Var);
        if (la9Var2 != null) {
            yy2Var.v(tf5Var, la9Var2);
        }
    }

    public x30 b() {
        String strConcat = ((oz1) this.a) == null ? " surface" : "";
        if (((List) this.b) == null) {
            strConcat = strConcat.concat(" sharedSurfaces");
        }
        if (((Integer) this.d) == null) {
            strConcat = strConcat.concat(" mirrorMode");
        }
        if (((Integer) this.e) == null) {
            strConcat = strConcat.concat(" surfaceGroupId");
        }
        if (((sb2) this.f) == null) {
            strConcat = strConcat.concat(" dynamicRange");
        }
        if (strConcat.isEmpty()) {
            return new x30((oz1) this.a, (List) this.b, (String) this.c, ((Integer) this.d).intValue(), ((Integer) this.e).intValue(), (sb2) this.f);
        }
        qi0.p("Missing required properties:".concat(strConcat));
        return null;
    }

    public void c(Throwable th) {
        et etVar = (et) this.f;
        hg0 hg0Var = (hg0) this.e;
        if (hg0Var.e(th, false)) {
            for (Object objM = hg0Var.m(); !(objM instanceof hw0); objM = hg0Var.m()) {
                iw0.b(objM);
                etVar.addLast(objM);
            }
            if (etVar.isEmpty()) {
                return;
            }
            ((h13) this.b).b(new ArrayList(etVar));
            etVar.clear();
        }
    }

    public zi0 e(String str) {
        return (zi0) ((HashMap) this.a).get(str);
    }

    public sf5 f(int i) {
        vr8 ax1Var;
        HashMap map = (HashMap) this.c;
        sf5 sf5Var = (sf5) map.get(Integer.valueOf(i));
        if (sf5Var != null) {
            return sf5Var;
        }
        HashMap map2 = (HashMap) this.b;
        vr8 vr8Var = (vr8) map2.get(Integer.valueOf(i));
        if (vr8Var == null) {
            final yr1 yr1Var = (yr1) this.d;
            yr1Var.getClass();
            final byte b = 0;
            if (i != 0) {
                final byte b2 = 1;
                if (i != 1) {
                    final byte b3 = 2;
                    if (i != 2) {
                        final byte b4 = 3;
                        if (i == 3) {
                            ax1Var = new ax1(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(sf5.class), b);
                        } else if (i == 4) {
                            vr8Var = new vr8() { // from class: zw1
                                @Override // defpackage.vr8
                                public final Object get() {
                                    byte b5 = b4;
                                    yr1 yr1Var2 = yr1Var;
                                    Object obj = this;
                                    switch (b5) {
                                        case 0:
                                            return cx1.f((Class) obj, yr1Var2);
                                        case 1:
                                            return cx1.f((Class) obj, yr1Var2);
                                        case 2:
                                            return cx1.f((Class) obj, yr1Var2);
                                        default:
                                            return new nz6(yr1Var2, (bw1) ((w30) obj).a);
                                    }
                                }
                            };
                        } else {
                            qi0.n(u06.k(i, "Unrecognized contentType: "));
                            vr8Var = null;
                        }
                    } else {
                        final GenericDeclaration genericDeclarationAsSubclass = Class.forName("androidx.media3.exoplayer.hls.HlsMediaSource$Factory").asSubclass(sf5.class);
                        ax1Var = new vr8() { // from class: zw1
                            @Override // defpackage.vr8
                            public final Object get() {
                                byte b5 = b3;
                                yr1 yr1Var2 = yr1Var;
                                Object obj = genericDeclarationAsSubclass;
                                switch (b5) {
                                    case 0:
                                        return cx1.f((Class) obj, yr1Var2);
                                    case 1:
                                        return cx1.f((Class) obj, yr1Var2);
                                    case 2:
                                        return cx1.f((Class) obj, yr1Var2);
                                    default:
                                        return new nz6(yr1Var2, (bw1) ((w30) obj).a);
                                }
                            }
                        };
                    }
                } else {
                    final GenericDeclaration genericDeclarationAsSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(sf5.class);
                    ax1Var = new vr8() { // from class: zw1
                        @Override // defpackage.vr8
                        public final Object get() {
                            byte b5 = b2;
                            yr1 yr1Var2 = yr1Var;
                            Object obj = genericDeclarationAsSubclass2;
                            switch (b5) {
                                case 0:
                                    return cx1.f((Class) obj, yr1Var2);
                                case 1:
                                    return cx1.f((Class) obj, yr1Var2);
                                case 2:
                                    return cx1.f((Class) obj, yr1Var2);
                                default:
                                    return new nz6(yr1Var2, (bw1) ((w30) obj).a);
                            }
                        }
                    };
                }
                vr8Var = ax1Var;
            } else {
                final GenericDeclaration genericDeclarationAsSubclass3 = Class.forName("androidx.media3.exoplayer.dash.DashMediaSource$Factory").asSubclass(sf5.class);
                vr8Var = new vr8() { // from class: zw1
                    @Override // defpackage.vr8
                    public final Object get() {
                        byte b5 = b;
                        yr1 yr1Var2 = yr1Var;
                        Object obj = genericDeclarationAsSubclass3;
                        switch (b5) {
                            case 0:
                                return cx1.f((Class) obj, yr1Var2);
                            case 1:
                                return cx1.f((Class) obj, yr1Var2);
                            case 2:
                                return cx1.f((Class) obj, yr1Var2);
                            default:
                                return new nz6(yr1Var2, (bw1) ((w30) obj).a);
                        }
                    }
                };
            }
            map2.put(Integer.valueOf(i), vr8Var);
        }
        sf5 sf5Var2 = (sf5) vr8Var.get();
        ww1 ww1Var = (ww1) this.f;
        if (ww1Var != null) {
            sf5Var2.e(ww1Var);
        }
        sf5Var2.d((ww1) this.e);
        sf5Var2.a();
        sf5Var2.b();
        map.put(Integer.valueOf(i), sf5Var2);
        return sf5Var2;
    }

    public zi0 g(String str) {
        HashMap map = (HashMap) this.a;
        zi0 zi0Var = (zi0) map.get(str);
        if (zi0Var != null) {
            return zi0Var;
        }
        SparseArray sparseArray = (SparseArray) this.b;
        int size = sparseArray.size();
        int i = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt < 0) {
            while (i < size && i == sparseArray.keyAt(i)) {
                i++;
            }
            iKeyAt = i;
        }
        zi0 zi0Var2 = new zi0(iKeyAt, str, av1.c);
        map.put(str, zi0Var2);
        sparseArray.put(iKeyAt, str);
        ((SparseBooleanArray) this.d).put(iKeyAt, true);
        ((bj0) this.e).q(zi0Var2);
        return zi0Var2;
    }

    public void h(long j) {
        bj0 bj0Var;
        SparseArray sparseArray = (SparseArray) this.b;
        HashMap map = (HashMap) this.a;
        bj0 bj0Var2 = (bj0) this.e;
        bj0Var2.v(j);
        bj0 bj0Var3 = (bj0) this.f;
        if (bj0Var3 != null) {
            bj0Var3.v(j);
        }
        if (bj0Var2.t() || (bj0Var = (bj0) this.f) == null || !bj0Var.t()) {
            bj0Var2.B(map, sparseArray);
        } else {
            ((bj0) this.f).B(map, sparseArray);
            bj0Var2.e(map);
        }
        bj0 bj0Var4 = (bj0) this.f;
        if (bj0Var4 != null) {
            bj0Var4.F();
            this.f = null;
        }
    }

    public w17 j(u17 u17Var, v17 v17Var, int i, int i2, int i3, int i4, int i5, int i6) {
        w30 w30Var = this;
        u17 u17Var2 = u17Var;
        int[] iArr = (int[]) w30Var.b;
        if (iArr == null) {
            tt3.N0("momentsR");
            throw null;
        }
        int iH = e32.h(u17Var2, v17Var, iArr);
        int[] iArr2 = (int[]) w30Var.c;
        if (iArr2 == null) {
            tt3.N0("momentsG");
            throw null;
        }
        int iH2 = e32.h(u17Var2, v17Var, iArr2);
        int[] iArr3 = (int[]) w30Var.d;
        if (iArr3 == null) {
            tt3.N0("momentsB");
            throw null;
        }
        int iH3 = e32.h(u17Var2, v17Var, iArr3);
        int[] iArr4 = (int[]) w30Var.a;
        if (iArr4 == null) {
            tt3.N0("weights");
            throw null;
        }
        int iH4 = e32.h(u17Var2, v17Var, iArr4);
        int i7 = -1;
        double d = 0.0d;
        int i8 = i;
        while (i8 < i2) {
            int i9 = iH;
            int[] iArr5 = (int[]) w30Var.b;
            if (iArr5 == null) {
                tt3.N0("momentsR");
                throw null;
            }
            int iN = e32.N(u17Var2, v17Var, i8, iArr5) + i9;
            int[] iArr6 = (int[]) w30Var.c;
            if (iArr6 == null) {
                tt3.N0("momentsG");
                throw null;
            }
            int iN2 = e32.N(u17Var2, v17Var, i8, iArr6) + iH2;
            int[] iArr7 = (int[]) w30Var.d;
            if (iArr7 == null) {
                tt3.N0("momentsB");
                throw null;
            }
            int iN3 = e32.N(u17Var2, v17Var, i8, iArr7) + iH3;
            int[] iArr8 = (int[]) w30Var.a;
            if (iArr8 == null) {
                tt3.N0("weights");
                throw null;
            }
            int iN4 = e32.N(u17Var2, v17Var, i8, iArr8) + iH4;
            if (iN4 != 0) {
                double d2 = ((iN3 * iN3) + ((iN2 * iN2) + (iN * iN))) / iN4;
                int i10 = i3 - iN;
                int i11 = i4 - iN2;
                int i12 = i5 - iN3;
                int i13 = i6 - iN4;
                if (i13 != 0) {
                    int i14 = i12 * i12;
                    double d3 = ((i14 + ((i11 * i11) + (i10 * i10))) / i13) + d2;
                    if (d3 > d) {
                        d = d3;
                        i7 = i8;
                    }
                }
            }
            i8++;
            w30Var = this;
            u17Var2 = u17Var;
            iH = i9;
        }
        w17 w17Var = new w17();
        w17Var.a = i7;
        w17Var.b = d;
        return w17Var;
    }

    public void k(String str) {
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.d;
        HashMap map = (HashMap) this.a;
        zi0 zi0Var = (zi0) map.get(str);
        if (zi0Var != null && zi0Var.c.isEmpty() && zi0Var.d.isEmpty()) {
            map.remove(str);
            int i = zi0Var.a;
            boolean z = sparseBooleanArray.get(i);
            ((bj0) this.e).i(zi0Var, z);
            SparseArray sparseArray = (SparseArray) this.b;
            if (z) {
                sparseArray.remove(i);
                sparseBooleanArray.delete(i);
            } else {
                sparseArray.put(i, null);
                ((SparseBooleanArray) this.c).put(i, true);
            }
        }
    }

    public synchronized void l(td9 td9Var) {
        try {
            w02.L(((AtomicInteger) this.e).getAndDecrement() > 0);
            n86 n86VarA = ((td9) this.f).a();
            if (!Objects.equals(td9Var.b, ((td9) this.d).b)) {
                n86VarA.r(td9Var.b);
            }
            if (!Objects.equals(td9Var.c, ((td9) this.d).c)) {
                n86VarA.s(td9Var.c);
            }
            int i = td9Var.a;
            td9 td9Var2 = (td9) this.d;
            if (i != td9Var2.a) {
                n86VarA.b = i;
            }
            int i2 = td9Var.d;
            if (i2 != td9Var2.d) {
                n86VarA.c = i2;
            }
            td9 td9VarB = n86VarA.b();
            this.f = td9VarB;
            if (((AtomicInteger) this.e).get() == 0 && !((td9) this.d).equals((td9) this.f)) {
                ((dx8) this.c).f(new fb((Object) this, (Object) td9VarB, (byte) 29));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void n() {
        ((bj0) this.e).u((HashMap) this.a);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.c;
        int size = sparseBooleanArray.size();
        for (int i = 0; i < size; i++) {
            ((SparseArray) this.b).remove(sparseBooleanArray.keyAt(i));
        }
        sparseBooleanArray.clear();
        ((SparseBooleanArray) this.d).clear();
    }

    public void o(la9 la9Var) {
        fm3 fm3Var;
        yy2 yy2Var = new yy2(4);
        if (((fm3) this.b).isEmpty()) {
            a(yy2Var, (tf5) this.e, la9Var);
            if (!Objects.equals((tf5) this.f, (tf5) this.e)) {
                a(yy2Var, (tf5) this.f, la9Var);
            }
            if (!Objects.equals((tf5) this.d, (tf5) this.e) && !Objects.equals((tf5) this.d, (tf5) this.f)) {
                a(yy2Var, (tf5) this.d, la9Var);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((fm3) this.b).size();
                fm3Var = (fm3) this.b;
                if (i >= size) {
                    break;
                }
                a(yy2Var, (tf5) fm3Var.get(i), la9Var);
                i++;
            }
            if (!fm3Var.contains((tf5) this.d)) {
                a(yy2Var, (tf5) this.d, la9Var);
            }
        }
        this.c = yy2Var.f(true);
    }

    public double p(u17 u17Var) {
        int[] iArr = (int[]) this.b;
        if (iArr == null) {
            tt3.N0("momentsR");
            throw null;
        }
        int iO = e32.O(u17Var, iArr);
        int[] iArr2 = (int[]) this.c;
        if (iArr2 == null) {
            tt3.N0("momentsG");
            throw null;
        }
        int iO2 = e32.O(u17Var, iArr2);
        int[] iArr3 = (int[]) this.d;
        if (iArr3 == null) {
            tt3.N0("momentsB");
            throw null;
        }
        int iO3 = e32.O(u17Var, iArr3);
        double[] dArr = (double[]) this.e;
        if (dArr == null) {
            tt3.N0("moments");
            throw null;
        }
        double d = dArr[e32.r(u17Var.b, u17Var.d, u17Var.f)];
        double[] dArr2 = (double[]) this.e;
        if (dArr2 == null) {
            tt3.N0("moments");
            throw null;
        }
        double d2 = d - dArr2[e32.r(u17Var.b, u17Var.d, u17Var.e)];
        double[] dArr3 = (double[]) this.e;
        if (dArr3 == null) {
            tt3.N0("moments");
            throw null;
        }
        double d3 = d2 - dArr3[e32.r(u17Var.b, u17Var.c, u17Var.f)];
        double[] dArr4 = (double[]) this.e;
        if (dArr4 == null) {
            tt3.N0("moments");
            throw null;
        }
        double d4 = d3 + dArr4[e32.r(u17Var.b, u17Var.c, u17Var.e)];
        double[] dArr5 = (double[]) this.e;
        if (dArr5 == null) {
            tt3.N0("moments");
            throw null;
        }
        double d5 = d4 - dArr5[e32.r(u17Var.a, u17Var.d, u17Var.f)];
        double[] dArr6 = (double[]) this.e;
        if (dArr6 == null) {
            tt3.N0("moments");
            throw null;
        }
        double d6 = d5 + dArr6[e32.r(u17Var.a, u17Var.d, u17Var.e)];
        double[] dArr7 = (double[]) this.e;
        if (dArr7 == null) {
            tt3.N0("moments");
            throw null;
        }
        double d7 = d6 + dArr7[e32.r(u17Var.a, u17Var.c, u17Var.f)];
        double[] dArr8 = (double[]) this.e;
        if (dArr8 == null) {
            tt3.N0("moments");
            throw null;
        }
        double d8 = d7 - dArr8[e32.r(u17Var.a, u17Var.c, u17Var.e)];
        int i = (iO3 * iO3) + (iO2 * iO2) + (iO * iO);
        if (((int[]) this.a) != null) {
            return d8 - (i / e32.O(u17Var, r11));
        }
        tt3.N0("weights");
        throw null;
    }

    public w30(f95 f95Var, MediaFormat mediaFormat, jx2 jx2Var, Surface surface, MediaCrypto mediaCrypto, ka4 ka4Var) {
        this.a = f95Var;
        this.b = mediaFormat;
        this.c = jx2Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = ka4Var;
    }
}
