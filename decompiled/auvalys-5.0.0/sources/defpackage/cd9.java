package defpackage;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.hardware.camera2.CameraAccessException;
import android.os.Build;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cd9 implements e43, vi3, us7 {
    public final /* synthetic */ byte X;
    public int Y;
    public final Object Z;
    public Object h0;
    public Object i0;
    public Object j0;

    public cd9(byte b) {
        this.X = b;
        switch (b) {
            case 6:
                this.Z = new int[4];
                this.h0 = new int[4];
                this.i0 = (short[][]) Array.newInstance((Class<?>) Short.TYPE, 2, 16);
                this.j0 = new short[20];
                this.Y = 0;
                break;
            default:
                this.Z = new HashSet();
                this.h0 = mq5.v();
                this.Y = -1;
                this.i0 = new ArrayList();
                this.j0 = br5.a();
                break;
        }
    }

    public void A(int i) {
        ((Paint) this.Z).setStrokeJoin(i == 0 ? Paint.Join.MITER : i == 2 ? Paint.Join.BEVEL : i == 1 ? Paint.Join.ROUND : Paint.Join.MITER);
    }

    public void B(float f) {
        ((Paint) this.Z).setStrokeWidth(f);
    }

    public void C(int i) {
        ((Paint) this.Z).setStyle(i == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    public dj9 D() {
        Log.d("CXCP", "Closing " + this);
        boolean zA = ((ky) this.h0).a();
        dj9 dj9Var = dj9.a;
        if (zA) {
            ((bl0) this.Z).c();
        }
        return dj9Var;
    }

    public synchronized void E() {
        try {
            if (((ArrayDeque) this.j0).isEmpty()) {
                ar9 ar9Var = (ar9) this.i0;
                g43 g43Var = (g43) this.h0;
                Objects.requireNonNull(g43Var);
                ar9Var.f(new mv0(g43Var, (byte) 1), true);
            } else {
                ((ArrayDeque) this.j0).add(new ga9(h43.e, Long.MIN_VALUE));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void F() {
        bl0 bl0Var = (bl0) this.Z;
        synchronized (bl0Var.i) {
            Log.d("CXCP", bl0Var + "#stopRepeating");
            bl0Var.a.e0();
        }
    }

    public boolean G(boolean z, List list, Map map, Map map2, Map map3, ArrayList arrayList) throws Throwable {
        Throwable th;
        boolean z2;
        boolean z3;
        map2.getClass();
        map3.getClass();
        if (((ky) this.h0).b()) {
            Log.w("CXCP", "Failed to submit " + list + ": " + this + " is closed.");
            return false;
        }
        try {
            Trace.beginSection("CXCP#buildCaptureSequence");
            zk0 zk0VarB = ((bl0) this.Z).b(z, list, map, map2, map3, (or1) this.j0, arrayList);
            if (zk0VarB == null) {
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((ef7) it.next()).getClass();
                    }
                }
                Log.w("CXCP", "Failed to submit " + list + ": " + this + " failed to build CaptureSequence.");
                return false;
            }
            if (((ky) this.h0).b()) {
                Log.w("CXCP", "Failed to submit " + list + ": " + this + " is closed.");
                return false;
            }
            if (!zk0VarB.b) {
                synchronized (((ArrayList) this.i0)) {
                    ((ArrayList) this.i0).add(zk0VarB);
                }
            }
            try {
                Log.d("CXCP", this + " submitting " + zk0VarB);
                Trace.beginSection("InvokeInternalListeners");
                int size = zk0VarB.d.size();
                for (int i = 0; i < size; i++) {
                    km0 km0Var = (km0) zk0VarB.d.get(i);
                    int size2 = zk0VarB.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((cf7) zk0VarB.e.get(i2)).s(km0Var);
                    }
                }
                Trace.endSection();
                Trace.beginSection("InvokeRequestListeners");
                int size3 = zk0VarB.d.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    km0 km0Var2 = (km0) zk0VarB.d.get(i3);
                    int size4 = km0Var2.g().d.size();
                    for (int i4 = 0; i4 < size4; i4++) {
                        ((cf7) km0Var2.g().d.get(i4)).s(km0Var2);
                    }
                }
            } catch (CameraAccessException unused) {
                if (!zk0VarB.b) {
                    synchronized (((ArrayList) this.i0)) {
                        ((ArrayList) this.i0).remove(zk0VarB);
                        Trace.beginSection("InvokeInternalListeners");
                        int size5 = zk0VarB.d.size();
                        for (int i5 = 0; i5 < size5; i5++) {
                            km0 km0Var3 = (km0) zk0VarB.d.get(i5);
                            int size6 = zk0VarB.e.size();
                            for (int i6 = 0; i6 < size6; i6++) {
                                ((cf7) zk0VarB.e.get(i6)).b0(km0Var3.g());
                            }
                        }
                        Trace.endSection();
                        Trace.beginSection("InvokeRequestListeners");
                        int size7 = zk0VarB.d.size();
                        for (int i7 = 0; i7 < size7; i7++) {
                            km0 km0Var4 = (km0) zk0VarB.d.get(i7);
                            int size8 = km0Var4.g().d.size();
                            for (int i8 = 0; i8 < size8; i8++) {
                                ((cf7) km0Var4.g().d.get(i8)).b0(km0Var4.g());
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                z2 = false;
            }
            synchronized (zk0VarB) {
                if (!((ky) this.h0).b()) {
                    try {
                        Trace.beginSection("CXCP#submit(CaptureSequence)");
                        Integer numD = ((bl0) this.Z).d(zk0VarB);
                        int iIntValue = numD != null ? numD.intValue() : -1;
                        zk0VarB.m = Integer.valueOf(iIntValue);
                        if (iIntValue != -1) {
                            Trace.beginSection("InvokeInternalListeners");
                            int size9 = zk0VarB.d.size();
                            for (int i9 = 0; i9 < size9; i9++) {
                                km0 km0Var5 = (km0) zk0VarB.d.get(i9);
                                int size10 = zk0VarB.e.size();
                                for (int i10 = 0; i10 < size10; i10++) {
                                    ((cf7) zk0VarB.e.get(i10)).K(km0Var5);
                                }
                            }
                            Trace.endSection();
                            Trace.beginSection("InvokeRequestListeners");
                            int size11 = zk0VarB.d.size();
                            for (int i11 = 0; i11 < size11; i11++) {
                                km0 km0Var6 = (km0) zk0VarB.d.get(i11);
                                int size12 = km0Var6.g().d.size();
                                for (int i12 = 0; i12 < size12; i12++) {
                                    ((cf7) km0Var6.g().d.get(i12)).K(km0Var6);
                                }
                            }
                            z3 = true;
                            try {
                                Log.d("CXCP", this + " submitted " + zk0VarB);
                            } catch (CameraAccessException unused2) {
                            } catch (Throwable th3) {
                                z2 = true;
                                th = th3;
                                if (z2 || zk0VarB.b) {
                                    throw th;
                                }
                                synchronized (((ArrayList) this.i0)) {
                                    ((ArrayList) this.i0).remove(zk0VarB);
                                }
                                Trace.beginSection("InvokeInternalListeners");
                                int size13 = zk0VarB.d.size();
                                for (int i13 = 0; i13 < size13; i13++) {
                                    km0 km0Var7 = (km0) zk0VarB.d.get(i13);
                                    int size14 = zk0VarB.e.size();
                                    for (int i14 = 0; i14 < size14; i14++) {
                                        ((cf7) zk0VarB.e.get(i14)).b0(km0Var7.g());
                                    }
                                }
                                Trace.endSection();
                                Trace.beginSection("InvokeRequestListeners");
                                int size15 = zk0VarB.d.size();
                                for (int i15 = 0; i15 < size15; i15++) {
                                    km0 km0Var8 = (km0) zk0VarB.d.get(i15);
                                    int size16 = km0Var8.g().d.size();
                                    for (int i16 = 0; i16 < size16; i16++) {
                                        ((cf7) km0Var8.g().d.get(i16)).b0(km0Var8.g());
                                    }
                                }
                                throw th;
                            }
                        } else {
                            Log.w("CXCP", "Failed to submit " + zk0VarB + ": " + this + " received -1 from submit.");
                            z3 = false;
                        }
                        if (z3 || zk0VarB.b) {
                            return z3;
                        }
                        synchronized (((ArrayList) this.i0)) {
                            ((ArrayList) this.i0).remove(zk0VarB);
                        }
                        Trace.beginSection("InvokeInternalListeners");
                        int size17 = zk0VarB.d.size();
                        for (int i17 = 0; i17 < size17; i17++) {
                            km0 km0Var9 = (km0) zk0VarB.d.get(i17);
                            int size18 = zk0VarB.e.size();
                            for (int i18 = 0; i18 < size18; i18++) {
                                ((cf7) zk0VarB.e.get(i18)).b0(km0Var9.g());
                            }
                        }
                        Trace.endSection();
                        Trace.beginSection("InvokeRequestListeners");
                        int size19 = zk0VarB.d.size();
                        for (int i19 = 0; i19 < size19; i19++) {
                            km0 km0Var10 = (km0) zk0VarB.d.get(i19);
                            int size20 = km0Var10.g().d.size();
                            for (int i20 = 0; i20 < size20; i20++) {
                                ((cf7) km0Var10.g().d.get(i20)).b0(km0Var10.g());
                            }
                        }
                        return z3;
                    } finally {
                    }
                }
                Log.w("CXCP", "Failed to submit " + zk0VarB + ": " + this + " is closed.");
                if (!zk0VarB.b) {
                    synchronized (((ArrayList) this.i0)) {
                        ((ArrayList) this.i0).remove(zk0VarB);
                    }
                    Trace.beginSection("InvokeInternalListeners");
                    int size21 = zk0VarB.d.size();
                    for (int i21 = 0; i21 < size21; i21++) {
                        km0 km0Var11 = (km0) zk0VarB.d.get(i21);
                        int size22 = zk0VarB.e.size();
                        for (int i22 = 0; i22 < size22; i22++) {
                            ((cf7) zk0VarB.e.get(i22)).b0(km0Var11.g());
                        }
                    }
                    Trace.endSection();
                    Trace.beginSection("InvokeRequestListeners");
                    int size23 = zk0VarB.d.size();
                    for (int i23 = 0; i23 < size23; i23++) {
                        km0 km0Var12 = (km0) zk0VarB.d.get(i23);
                        int size24 = km0Var12.g().d.size();
                        for (int i24 = 0; i24 < size24; i24++) {
                            ((cf7) km0Var12.g().d.get(i24)).b0(km0Var12.g());
                        }
                    }
                    return false;
                }
                return false;
            }
        } finally {
            Trace.endSection();
        }
    }

    public void a() {
        List<zk0> listS1;
        synchronized (((ArrayList) this.i0)) {
            listS1 = i81.s1((ArrayList) this.i0);
            ((ArrayList) this.i0).clear();
        }
        for (zk0 zk0Var : listS1) {
            Trace.beginSection("InvokeInternalListeners");
            int size = zk0Var.d.size();
            for (int i = 0; i < size; i++) {
                km0 km0Var = (km0) zk0Var.d.get(i);
                int size2 = zk0Var.e.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((cf7) zk0Var.e.get(i2)).b0(km0Var.g());
                }
            }
            Trace.endSection();
            Trace.beginSection("InvokeRequestListeners");
            int size3 = zk0Var.d.size();
            for (int i3 = 0; i3 < size3; i3++) {
                km0 km0Var2 = (km0) zk0Var.d.get(i3);
                int size4 = km0Var2.g().d.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    ((cf7) km0Var2.g().d.get(i4)).b0(km0Var2.g());
                }
            }
            Trace.endSection();
        }
        bl0 bl0Var = (bl0) this.Z;
        synchronized (bl0Var.i) {
            Log.d("CXCP", bl0Var + "#abortCaptures");
            bl0Var.a.L();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e4  */
    @Override // defpackage.us7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(i86 i86Var) {
        SparseArray sparseArray;
        bv0 bv0Var;
        qg9 nc6Var;
        qg9 nc6Var2;
        int i;
        SparseArray sparseArray2;
        SparseArray sparseArray3 = (SparseArray) this.h0;
        SparseIntArray sparseIntArray = (SparseIntArray) this.i0;
        bv0 bv0Var2 = (bv0) this.Z;
        ng9 ng9Var = (ng9) this.j0;
        SparseArray sparseArray4 = ng9Var.g;
        SparseBooleanArray sparseBooleanArray = ng9Var.h;
        if (i86Var.A() != 2) {
            return;
        }
        int i2 = 0;
        ta9 ta9Var = (ta9) ng9Var.b.get(0);
        if ((i86Var.A() & 128) == 0) {
            return;
        }
        i86Var.O(1);
        int iH = i86Var.H();
        int i3 = 3;
        i86Var.O(3);
        i86Var.k(bv0Var2.b, 0, 2);
        bv0Var2.m(0);
        bv0Var2.o(3);
        int i4 = 13;
        ng9Var.q = bv0Var2.g(13);
        i86Var.k(bv0Var2.b, 0, 2);
        bv0Var2.m(0);
        bv0Var2.o(4);
        i86Var.O(bv0Var2.g(12));
        sparseArray3.clear();
        sparseIntArray.clear();
        int iA = i86Var.a();
        while (iA > 0) {
            i86Var.k(bv0Var2.b, i2, 5);
            bv0Var2.m(i2);
            int iG = bv0Var2.g(8);
            bv0Var2.o(i3);
            int iG2 = bv0Var2.g(i4);
            bv0Var2.o(4);
            int iG3 = bv0Var2.g(12);
            int i5 = i86Var.b;
            int i6 = i5 + iG3;
            String strTrim = null;
            ArrayList arrayList = null;
            int i7 = -1;
            int iA2 = 0;
            while (true) {
                bv0Var = bv0Var2;
                if (i86Var.b < i6) {
                    int iA3 = i86Var.A();
                    int iA4 = i86Var.b + i86Var.A();
                    if (iA4 <= i6) {
                        int i8 = iA;
                        if (iA3 == 5) {
                            long jC = i86Var.C();
                            if (jC == 1094921523) {
                                i7 = 129;
                            } else if (jC == 1161904947) {
                                i7 = 135;
                            } else if (jC == 1094921524) {
                                i7 = 172;
                            } else if (jC == 1212503619) {
                                i7 = 36;
                            }
                            i = iA4;
                            sparseArray2 = sparseArray4;
                        } else if (iA3 == 106) {
                            i = iA4;
                            sparseArray2 = sparseArray4;
                            i7 = 129;
                        } else if (iA3 == 122) {
                            sparseArray2 = sparseArray4;
                            i7 = 135;
                            i = iA4;
                        } else if (iA3 == 127) {
                            int iA5 = i86Var.A();
                            if (iA5 != 21) {
                                if (iA5 == 14) {
                                    i7 = 136;
                                } else if (iA5 == 33) {
                                    i7 = 139;
                                }
                            }
                            i = iA4;
                            sparseArray2 = sparseArray4;
                        } else if (iA3 == 123) {
                            i = iA4;
                            sparseArray2 = sparseArray4;
                            i7 = 138;
                        } else if (iA3 == 10) {
                            strTrim = i86Var.y(3, StandardCharsets.UTF_8).trim();
                            i = iA4;
                            sparseArray2 = sparseArray4;
                            iA2 = i86Var.A();
                        } else {
                            int i9 = 3;
                            if (iA3 == 89) {
                                ArrayList arrayList2 = new ArrayList();
                                while (i86Var.b < iA4) {
                                    String strTrim2 = i86Var.y(i9, StandardCharsets.UTF_8).trim();
                                    i86Var.A();
                                    int i10 = iA4;
                                    byte[] bArr = new byte[4];
                                    i86Var.k(bArr, 0, 4);
                                    arrayList2.add(new og9(strTrim2, bArr));
                                    iA4 = i10;
                                    sparseArray4 = sparseArray4;
                                    i9 = 3;
                                }
                                i = iA4;
                                sparseArray2 = sparseArray4;
                                arrayList = arrayList2;
                                i7 = 89;
                            } else {
                                i = iA4;
                                sparseArray2 = sparseArray4;
                                if (iA3 == 111) {
                                    i7 = 257;
                                }
                            }
                        }
                        i86Var.O(i - i86Var.b);
                        bv0Var2 = bv0Var;
                        iA = i8;
                        sparseArray4 = sparseArray2;
                    }
                }
            }
            SparseArray sparseArray5 = sparseArray4;
            int i11 = iA;
            i86Var.N(i6);
            yy2 yy2Var = new yy2(i7, strTrim, iA2, arrayList, Arrays.copyOfRange(i86Var.a, i5, i6));
            String str = strTrim;
            if (iG == 6 || iG == 5) {
                iG = i7;
            }
            iA = i11 - (iG3 + 5);
            if (!sparseBooleanArray.get(iG2)) {
                gv0 gv0Var = ng9Var.e;
                if (iG == 2) {
                    nc6Var = new nc6(new c83(new ut7(gv0Var.b(yy2Var), (byte) 1), "video/mp2t"));
                    sparseIntArray.put(iG2, iG2);
                    sparseArray3.put(iG2, nc6Var);
                } else {
                    if (iG == 3 || iG == 4) {
                        nc6Var2 = new nc6(new eo5(str, yy2Var.r(), "video/mp2t"));
                    } else {
                        if (iG == 21) {
                            nc6Var = new nc6(new fb2());
                        } else if (iG == 27) {
                            nc6Var = new nc6(new i83(new ut7(gv0Var.b(yy2Var), (byte) 0), false, false));
                        } else if (iG == 36) {
                            nc6Var = new nc6(new k83(new ut7(gv0Var.b(yy2Var), (byte) 0)));
                        } else if (iG == 45) {
                            nc6Var = new nc6(new go5());
                        } else if (iG == 89) {
                            nc6Var = new nc6(new fb2((List) yy2Var.Z));
                        } else if (iG == 172) {
                            nc6Var2 = new nc6(new q3((byte) 1, yy2Var.r(), str, "video/mp2t"));
                        } else if (iG == 257) {
                            nc6Var = new vs7(new z44("application/vnd.dvb.ait", (byte) 9));
                        } else if (iG == 138) {
                            nc6Var2 = new nc6(new ma2(str, yy2Var.r(), 4096));
                        } else if (iG != 139) {
                            switch (iG) {
                                case 15:
                                    nc6Var2 = new nc6(new ua(yy2Var.r(), str, "video/mp2t", false));
                                    break;
                                case 16:
                                    nc6Var = new nc6(new f83(new ut7(gv0Var.b(yy2Var), (byte) 1)));
                                    break;
                                case 17:
                                    nc6Var2 = new nc6(new m64(str, yy2Var.r()));
                                    break;
                                default:
                                    switch (iG) {
                                        case 128:
                                            break;
                                        case 129:
                                            nc6Var2 = new nc6(new q3((byte) 0, yy2Var.r(), str, "video/mp2t"));
                                            break;
                                        case 130:
                                            nc6Var = null;
                                            break;
                                        default:
                                            switch (iG) {
                                                case 134:
                                                    nc6Var = new vs7(new z44("application/x-scte35", (byte) 9));
                                                    break;
                                            }
                                    }
                            }
                        } else {
                            nc6Var2 = new nc6(new ma2(str, yy2Var.r(), 5408));
                        }
                        sparseIntArray.put(iG2, iG2);
                        sparseArray3.put(iG2, nc6Var);
                    }
                    nc6Var = nc6Var2;
                    sparseIntArray.put(iG2, iG2);
                    sparseArray3.put(iG2, nc6Var);
                }
            }
            bv0Var2 = bv0Var;
            sparseArray4 = sparseArray5;
            i2 = 0;
            i3 = 3;
            i4 = 13;
        }
        SparseArray sparseArray6 = sparseArray4;
        int size = sparseIntArray.size();
        int i12 = 0;
        while (i12 < size) {
            int iKeyAt = sparseIntArray.keyAt(i12);
            int iValueAt = sparseIntArray.valueAt(i12);
            sparseBooleanArray.put(iKeyAt, true);
            ng9Var.i.put(iValueAt, true);
            qg9 qg9Var = (qg9) sparseArray3.valueAt(i12);
            if (qg9Var != null) {
                qg9Var.c(ta9Var, ng9Var.l, new pg9(iH, iKeyAt, 8192));
                sparseArray = sparseArray6;
                sparseArray.put(iValueAt, qg9Var);
            } else {
                sparseArray = sparseArray6;
            }
            i12++;
            sparseArray6 = sparseArray;
        }
        sparseArray6.remove(this.Y);
        ng9Var.m = 0;
        ng9Var.l.r();
        ng9Var.n = true;
    }

    public void d(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            e((ym0) it.next());
        }
    }

    public void e(ym0 ym0Var) {
        ArrayList arrayList = (ArrayList) this.i0;
        if (arrayList.contains(ym0Var)) {
            return;
        }
        arrayList.add(ym0Var);
    }

    public void f(wg1 wg1Var) {
        for (i30 i30Var : wg1Var.c()) {
            ((mq5) this.h0).a(i30Var, null);
            ((mq5) this.h0).x(i30Var, wg1Var.i(i30Var), wg1Var.d(i30Var));
        }
    }

    public ut0 g() {
        ArrayList arrayList = new ArrayList((HashSet) this.Z);
        k26 k26VarM = k26.m((mq5) this.h0);
        int i = this.Y;
        ArrayList arrayList2 = new ArrayList((ArrayList) this.i0);
        br5 br5Var = (br5) this.j0;
        rx8 rx8Var = rx8.b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = br5Var.a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
        }
        return new ut0(arrayList, k26VarM, i, arrayList2, new rx8(arrayMap));
    }

    public String h(i05 i05Var) {
        n85 n85Var = (n85) this.h0;
        try {
            aj0 aj0Var = new aj0();
            aj0Var.X = i05Var;
            aj0Var.Y = aj0.j0;
            aj0Var.Z = new int[32];
            return (String) n85Var.B(new xd5((Object) aj0Var, (byte) 7), (Map) this.i0).Y;
        } catch (t67 unused) {
            return null;
        }
    }

    public long i() {
        return Build.VERSION.SDK_INT >= 29 ? q1a.a.a((Paint) this.Z) : r2.getColor() << 32;
    }

    @Override // defpackage.e43
    public synchronized void j() {
        ga9 ga9Var = (ga9) ((ArrayDeque) this.j0).poll();
        byte b = 1;
        if (ga9Var == null) {
            this.Y++;
            return;
        }
        ((ar9) this.i0).f(new lv0(this, ga9Var, (byte) 4), true);
        ga9 ga9Var2 = (ga9) ((ArrayDeque) this.j0).peek();
        if (ga9Var2 != null && ga9Var2.b == Long.MIN_VALUE) {
            ar9 ar9Var = (ar9) this.i0;
            g43 g43Var = (g43) this.h0;
            Objects.requireNonNull(g43Var);
            ar9Var.f(new mv0(g43Var, b), true);
            ((ArrayDeque) this.j0).remove();
        }
    }

    @Override // defpackage.vi3
    public void k(lk3 lk3Var) {
        try {
            mk3[] mk3VarArrK = lk3Var.Y.k();
            mk3VarArrK.getClass();
            mk3 mk3Var = (mk3) rt.K0(mk3VarArrK);
            if (mk3Var == null) {
                lk3Var.close();
                return;
            }
            int i = lk3Var.i0;
            int i2 = lk3Var.j0;
            int iL = mk3Var.l();
            int i3 = iL * i2;
            if (((byte[]) this.j0).length < i3) {
                this.j0 = new byte[i3];
            }
            ByteBuffer byteBufferC = mk3Var.c();
            byteBufferC.getClass();
            byteBufferC.rewind();
            byteBufferC.get((byte[]) this.j0, 0, Math.min(byteBufferC.remaining(), i3));
            be6 be6Var = new be6((byte[]) this.j0, iL, i2, i, i2);
            String strH = h(be6Var);
            if (strH == null) {
                int i4 = this.Y;
                this.Y = i4 + 1;
                strH = i4 % 2 == 1 ? h(new iu3(be6Var)) : null;
            }
            if (strH != null && !rp8.e0(strH)) {
                ((aa) this.Z).b(strH);
            }
            lk3Var.close();
        } catch (Throwable unused) {
            lk3Var.close();
        }
    }

    public int m() {
        Paint.Cap strokeCap = ((Paint) this.Z).getStrokeCap();
        int i = strokeCap == null ? -1 : mj.a[strokeCap.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
    }

    public int n() {
        Paint.Join strokeJoin = ((Paint) this.Z).getStrokeJoin();
        int i = strokeJoin == null ? -1 : mj.b[strokeJoin.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 2;
    }

    public boolean o(cd9 cd9Var, int i) {
        return Objects.equals(((qe7[]) this.Z)[i], ((qe7[]) cd9Var.Z)[i]) && Objects.equals(((rl2[]) this.h0)[i], ((rl2[]) cd9Var.h0)[i]);
    }

    public boolean p(int i) {
        return ((qe7[]) this.Z)[i] != null;
    }

    public synchronized void q(final h43 h43Var, final long j) {
        try {
            if (this.Y > 0) {
                ((ar9) this.i0).f(new zq9() { // from class: fy2
                    @Override // defpackage.zq9
                    public final void run() {
                        cd9 cd9Var = this.a;
                        ((g43) cd9Var.h0).d((z33) cd9Var.Z, h43Var, j);
                    }
                }, true);
                this.Y--;
            } else {
                ((ArrayDeque) this.j0).add(new ga9(h43Var, j));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void r(float f) {
        ((Paint) this.Z).setAlpha((int) Math.rint(f * 255.0f));
    }

    public void s(int i) {
        if (this.Y == i) {
            return;
        }
        this.Y = i;
        Paint paint = (Paint) this.Z;
        if (Build.VERSION.SDK_INT >= 29) {
            q1a.a.b(paint, i);
        } else {
            paint.setXfermode(new PorterDuffXfermode(eh9.H0(i)));
        }
    }

    public void t(long j) {
        Paint paint = (Paint) this.Z;
        if (Build.VERSION.SDK_INT >= 29) {
            q1a.a.c(paint, j);
        } else {
            paint.setColor(k75.v0(j));
        }
    }

    public String toString() {
        switch (this.X) {
            case 4:
                return u06.k(this.Y, "GraphRequestProcessor-");
            default:
                return super.toString();
        }
    }

    public void u(s81 s81Var) {
        this.i0 = s81Var;
        ((Paint) this.Z).setColorFilter(s81Var != null ? s81Var.a : null);
    }

    public void v(int i) {
        ((Paint) this.Z).setFilterBitmap(!(i == 0));
    }

    public void w(tj tjVar) {
        ((Paint) this.Z).setPathEffect(tjVar != null ? tjVar.a : null);
        this.j0 = tjVar;
    }

    public void x(Shader shader) {
        this.h0 = shader;
        ((Paint) this.Z).setShader(shader);
    }

    @Override // defpackage.e43
    public synchronized void y() {
        this.Y = 0;
        ((ArrayDeque) this.j0).clear();
    }

    public void z(int i) {
        ((Paint) this.Z).setStrokeCap(i == 2 ? Paint.Cap.SQUARE : i == 1 ? Paint.Cap.ROUND : i == 0 ? Paint.Cap.BUTT : Paint.Cap.BUTT);
    }

    public cd9(z33 z33Var, g43 g43Var, ar9 ar9Var) {
        this.X = (byte) 3;
        this.Z = z33Var;
        this.h0 = g43Var;
        this.i0 = ar9Var;
        this.j0 = new ArrayDeque();
    }

    public cd9(Paint paint) {
        this.X = (byte) 1;
        this.Z = paint;
        this.Y = 3;
    }

    public cd9(qe7[] qe7VarArr, rl2[] rl2VarArr, id9 id9Var, Object obj) {
        this.X = (byte) 0;
        w02.A(qe7VarArr.length == rl2VarArr.length);
        this.Z = qe7VarArr;
        this.h0 = (rl2[]) rl2VarArr.clone();
        this.i0 = id9Var;
        this.j0 = obj;
        this.Y = qe7VarArr.length;
    }

    @Override // defpackage.us7
    public void c(ta9 ta9Var, fn2 fn2Var, pg9 pg9Var) {
    }

    public cd9(aa aaVar) {
        this.X = (byte) 5;
        this.Z = aaVar;
        this.h0 = new n85((byte) 4);
        this.i0 = q65.i0(new g76(mt1.Y, r55.Y(n90.X)), new g76(mt1.Z, Boolean.TRUE));
        this.j0 = new byte[0];
    }

    public cd9(iw9 iw9Var, ru9 ru9Var, byte[] bArr, no3[] no3VarArr, int i) {
        this.X = (byte) 8;
        this.Z = iw9Var;
        this.h0 = ru9Var;
        this.i0 = bArr;
        this.j0 = no3VarArr;
        this.Y = i;
    }

    public cd9(bl0 bl0Var) {
        this.X = (byte) 4;
        this.Z = bl0Var;
        my myVar = h63.a;
        myVar.getClass();
        this.Y = my.b.incrementAndGet(myVar);
        this.h0 = rw.t(false);
        this.i0 = new ArrayList();
        this.j0 = new or1((Object) this, (byte) 17);
    }

    public cd9(ng9 ng9Var, int i) {
        this.X = (byte) 7;
        this.j0 = ng9Var;
        this.Z = new bv0(5, new byte[5]);
        this.h0 = new SparseArray();
        this.i0 = new SparseIntArray();
        this.Y = i;
    }
}
