package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraManager;
import android.opengl.Matrix;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class go0 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [go0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7, types: [ge2] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.util.ArrayList] */
    public go0(sw8 sw8Var, Context context, g30 g30Var, yq3 yq3Var, oq0 oq0Var, ya4 ya4Var, es0 es0Var) {
        ?? arrayList;
        this.a = (byte) 0;
        this.b = sw8Var;
        this.d = oq0Var;
        this.e = ya4Var;
        this.f = es0Var;
        this.g = new wn0((tp0) sw8Var.getValue(), ((tp0) sw8Var.getValue()).b());
        sw8 sw8Var2 = new sw8(new y40((Object) context, (Object) g30Var, (Object) this, (Object) yq3Var, (byte) 2));
        this.c = sw8Var2;
        this.i = le2.X;
        this.j = new Object();
        this.k = new AtomicBoolean(false);
        ArrayList arrayListA = ((ir1) sw8Var2.getValue()).a().a();
        if (arrayListA != null) {
            arrayList = new ArrayList(j81.r0(arrayListA, 10));
            int size = arrayListA.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListA.get(i);
                i++;
                arrayList.add(((vo0) obj).a);
            }
        } else {
            arrayList = ge2.X;
        }
        w67 w67Var = ((tp0) ((sw8) this.b).getValue()).b().d().b.l;
        Executor executor = g30Var.a;
        executor.getClass();
        ck1 ck1VarH = r55.h(q42.v(executor));
        w67Var.getClass();
        hb2 hb2Var = new hb2();
        hb2Var.b = new Object();
        hb2Var.c = new CopyOnWriteArrayList();
        hb2Var.e = null;
        hb2Var.a = false;
        ArrayList arrayList2 = new ArrayList();
        for (String str : arrayList) {
            str.getClass();
            arrayList2.add(y06.F(str));
        }
        hb2Var.d = arrayList2;
        hb2Var.f = w67Var;
        hb2Var.g = ck1VarH;
        hb2Var.h = new AtomicBoolean(false);
        Object systemService = context.getSystemService("camera");
        systemService.getClass();
        hb2Var.j = (CameraManager) systemService;
        this.h = hb2Var;
        h(arrayList);
    }

    public static kl5 b(jl5 jl5Var, kl5 kl5Var) {
        kl5 kl5VarE;
        if (jl5Var instanceof pl5) {
            kl5VarE = ((pl5) jl5Var).e();
            kl5VarE.Z = zv5.f(kl5VarE);
        } else {
            e90 e90Var = new e90();
            e90Var.Z = zv5.d(jl5Var);
            e90Var.s0 = jl5Var;
            new HashSet();
            kl5VarE = e90Var;
        }
        if (kl5VarE.r0) {
            gq3.b("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        kl5VarE.m0 = true;
        kl5 kl5Var2 = kl5Var.j0;
        if (kl5Var2 != null) {
            kl5Var2.i0 = kl5VarE;
            kl5VarE.j0 = kl5Var2;
        }
        kl5Var.j0 = kl5VarE;
        kl5VarE.i0 = kl5Var;
        return kl5VarE;
    }

    public static kl5 c(kl5 kl5Var) {
        boolean z = kl5Var.r0;
        if (z) {
            hq5 hq5Var = zv5.a;
            if (!z) {
                gq3.b("autoInvalidateRemovedNode called on unattached node");
            }
            zv5.a(kl5Var, -1, 2);
            kl5Var.o1();
            kl5Var.i1();
        }
        kl5 kl5Var2 = kl5Var.j0;
        kl5 kl5Var3 = kl5Var.i0;
        if (kl5Var2 != null) {
            kl5Var2.i0 = kl5Var3;
            kl5Var.j0 = null;
        }
        if (kl5Var3 != null) {
            kl5Var3.j0 = kl5Var2;
            kl5Var.i0 = null;
        }
        kl5Var3.getClass();
        return kl5Var3;
    }

    public static void n(jl5 jl5Var, jl5 jl5Var2, kl5 kl5Var) {
        if ((jl5Var instanceof pl5) && (jl5Var2 instanceof pl5)) {
            kl5Var.getClass();
            ((pl5) jl5Var2).g(kl5Var);
            if (kl5Var.r0) {
                zv5.c(kl5Var);
                return;
            } else {
                kl5Var.n0 = true;
                return;
            }
        }
        if (!(kl5Var instanceof e90)) {
            gq3.b("Unknown Modifier.Node type");
            return;
        }
        e90 e90Var = (e90) kl5Var;
        boolean z = e90Var.r0;
        if (z) {
            if (!z) {
                gq3.b("unInitializeModifier called on unattached node");
            }
            if ((e90Var.Z & 8) != 0) {
                ((rg) eh9.B0(e90Var)).y();
            }
        }
        e90Var.s0 = jl5Var2;
        e90Var.Z = zv5.d(jl5Var2);
        if (e90Var.r0) {
            e90Var.r1(false);
        }
        if (kl5Var.r0) {
            zv5.c(kl5Var);
        } else {
            kl5Var.n0 = true;
        }
    }

    public LinkedHashSet a(List list) throws zp3 {
        String strS;
        sw8 sw8Var = (sw8) this.c;
        ir1 ir1Var = (ir1) sw8Var.getValue();
        oq0 oq0Var = (oq0) this.d;
        List<String> listS1 = i81.s1(list);
        ya4 ya4Var = (ya4) this.e;
        ir1Var.getClass();
        try {
            ArrayList arrayList = new ArrayList();
            zn0 zn0VarA = ir1Var.a();
            if (oq0Var != null) {
                try {
                    strS = l6a.s(zn0VarA, oq0Var.b());
                } catch (IllegalStateException e) {
                    if (o32.P(3, "CXCP")) {
                        Log.d("CXCP", "Unable to get Metadata for cameraID 0 and/or 1", e);
                    }
                    strS = null;
                }
                ArrayList arrayList2 = new ArrayList();
                for (String str : listS1) {
                    if (!tt3.o0(str, strS)) {
                        ir1 ir1Var2 = ir1Var.b;
                        vo0.a(str);
                        cp0 cp0VarR = ((ep0) new kr1(ir1Var2, new ln0(str, (byte) 0), ya4Var).D.get()).r();
                        cp0VarR.getClass();
                        arrayList2.add(cp0VarR);
                    }
                }
                for (yo0 yo0Var : oq0Var.a(arrayList2)) {
                    yo0Var.getClass();
                    String strI = ((cp0) yo0Var).i();
                    strI.getClass();
                    arrayList.add(strI);
                }
                listS1 = arrayList;
            }
            zn0 zn0VarA2 = ((ir1) sw8Var.getValue()).a();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : listS1) {
                String str2 = (String) obj;
                if (tt3.o0(str2, "0") || tt3.o0(str2, "1") || s55.D(str2, zn0VarA2)) {
                    arrayList3.add(obj);
                } else if (o32.P(3, "CXCP")) {
                    fo0.A("Camera ", str2, " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.", "CXCP");
                }
            }
            return new LinkedHashSet(arrayList3);
        } catch (IllegalStateException e2) {
            if (o32.P(6, "CXCP")) {
                Log.e("CXCP", "Error while accessing info about cameras.", e2);
            }
            throw new zp3(e2);
        }
    }

    public Set d() {
        synchronized (this.j) {
            if (((AtomicBoolean) this.k).get()) {
                return le2.X;
            }
            return new LinkedHashSet((Set) this.i);
        }
    }

    public ep0 e(String str) throws or0 {
        str.getClass();
        if (((AtomicBoolean) this.k).get()) {
            throw new or0("CameraFactory has been shut down.");
        }
        ir1 ir1Var = ((ir1) ((sw8) this.c).getValue()).b;
        vo0.a(str);
        return (ep0) new kr1(ir1Var, new ln0(str, (byte) 0), (ya4) this.e).D.get();
    }

    public float[] f(d68 d68Var, y36 y36Var) {
        float[] fArr = (float[]) this.c;
        Matrix.setIdentityM(fArr, 0);
        float[] fArr2 = (float[]) this.b;
        Matrix.setIdentityM(fArr2, 0);
        float[] fArr3 = (float[]) this.f;
        Matrix.setIdentityM(fArr3, 0);
        float[] fArr4 = (float[]) this.d;
        Matrix.setIdentityM(fArr4, 0);
        float[] fArr5 = (float[]) this.e;
        Matrix.setIdentityM(fArr5, 0);
        float[] fArr6 = (float[]) this.g;
        Matrix.setIdentityM(fArr6, 0);
        float[] fArr7 = (float[]) this.h;
        Matrix.setIdentityM(fArr7, 0);
        float[] fArr8 = (float[]) this.i;
        Matrix.setIdentityM(fArr8, 0);
        float[] fArr9 = (float[]) this.j;
        Matrix.setIdentityM(fArr9, 0);
        Pair pair = y36.F;
        Matrix.translateM(fArr2, 0, ((Float) pair.first).floatValue(), ((Float) pair.second).floatValue(), 0.0f);
        ((d68) this.k).getClass();
        int i = d68Var.a;
        d68 d68Var2 = (d68) this.k;
        float f = d68Var.b;
        Matrix.scaleM(fArr, 0, i / d68Var2.a, f / d68Var2.b, 1.0f);
        Pair pair2 = y36.H;
        Matrix.scaleM(fArr4, 0, ((Float) pair2.first).floatValue(), ((Float) pair2.second).floatValue(), 1.0f);
        Matrix.invertM(fArr5, 0, fArr4, 0);
        Pair pair3 = y36.G;
        Matrix.translateM(fArr3, 0, ((Float) pair3.first).floatValue() * (-1.0f), ((Float) pair3.second).floatValue() * (-1.0f), 0.0f);
        Matrix.rotateM(fArr6, 0, 0.0f, 0.0f, 0.0f, 1.0f);
        Matrix.scaleM(fArr7, 0, f / i, 1.0f, 1.0f);
        Matrix.invertM(fArr8, 0, fArr7, 0);
        Matrix.multiplyMM(fArr9, 0, fArr9, 0, fArr2, 0);
        Matrix.multiplyMM(fArr9, 0, fArr9, 0, fArr, 0);
        Matrix.multiplyMM(fArr9, 0, fArr9, 0, fArr4, 0);
        Matrix.multiplyMM(fArr9, 0, fArr9, 0, fArr3, 0);
        Matrix.multiplyMM(fArr9, 0, fArr9, 0, fArr5, 0);
        Matrix.multiplyMM(fArr9, 0, fArr9, 0, fArr7, 0);
        Matrix.multiplyMM(fArr9, 0, fArr9, 0, fArr6, 0);
        Matrix.multiplyMM(fArr9, 0, fArr9, 0, fArr8, 0);
        Matrix.multiplyMM(fArr9, 0, fArr9, 0, fArr4, 0);
        return fArr9;
    }

    public boolean g(int i) {
        return (((kl5) this.g).h0 & i) != 0;
    }

    public void h(List list) {
        if (((AtomicBoolean) this.k).get()) {
            return;
        }
        LinkedHashSet linkedHashSetA = a(list);
        synchronized (this.j) {
            try {
                if (((AtomicBoolean) this.k).get()) {
                    return;
                }
                if (tt3.o0((Set) this.i, linkedHashSetA)) {
                    return;
                }
                if (o32.P(3, "CXCP")) {
                    Log.d("CXCP", "Updated available camera list: " + ((Set) this.i) + " -> " + linkedHashSetA);
                }
                this.i = linkedHashSetA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void i(kl5 kl5Var, yv5 yv5Var) {
        for (kl5 kl5Var2 = kl5Var.i0; kl5Var2 != null; kl5Var2 = kl5Var2.i0) {
            if (kl5Var2 == ((uv5) this.c)) {
                p74 p74VarU = ((p74) this.b).u();
                yv5Var.A0 = p74VarU != null ? (lq3) p74VarU.J0.d : null;
                this.e = yv5Var;
                return;
            } else {
                if ((kl5Var2.Z & 2) != 0) {
                    return;
                }
                kl5Var2.q1(yv5Var);
            }
        }
    }

    public void j() {
        for (kl5 kl5Var = (kl5) this.g; kl5Var != null; kl5Var = kl5Var.j0) {
            kl5Var.n1();
            if (kl5Var.m0) {
                hq5 hq5Var = zv5.a;
                if (!kl5Var.r0) {
                    gq3.b("autoInvalidateInsertedNode called on unattached node");
                }
                zv5.a(kl5Var, -1, 1);
            }
            if (kl5Var.n0) {
                zv5.c(kl5Var);
            }
            kl5Var.m0 = false;
            kl5Var.n0 = false;
        }
    }

    public void k() {
        g76 g76Var = (g76) this.j;
        int iIntValue = ((Number) g76Var.X).intValue();
        int iIntValue2 = ((Number) g76Var.Y).intValue();
        Context context = (Context) this.b;
        tc7 tc7Var = new tc7((Object) new ys9(context, (ct9) this.d, iIntValue, iIntValue2), (byte) 29);
        d31 d31Var = (d31) this.f;
        long j = d31Var.b;
        long j2 = d31Var.a;
        as9 as9Var = new as9(context, (bq) this.c, new gs9(iIntValue, iIntValue2, j - j2, tc7Var, new ds9(j2, j, (String) this.e), 30, Math.min(iIntValue, iIntValue2) >= 1080 ? 5000000 : 3000000), (File) this.g, (x18) this.h, (u18) this.i);
        as9Var.a();
        this.k = as9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x026b, code lost:
    
        r13 = r28 + 2;
        r11 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0271, code lost:
    
        r1 = r1 + 1;
        r12 = r20;
        r11 = r21;
        r13 = r26;
        r14 = r29;
        r35 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0151, code lost:
    
        r26 = r13;
        r29 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0157, code lost:
    
        if ((r19 & 1) != 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0159, code lost:
    
        r11 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x015b, code lost:
    
        r11 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x015d, code lost:
    
        r13 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x015e, code lost:
    
        if (r13 > r1) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0160, code lost:
    
        if (r13 == r12) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0162, code lost:
    
        if (r13 == r1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0164, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0172, code lost:
    
        if (r20[(r13 + 1) + r17] >= r20[(r13 - 1) + r17]) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0175, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0177, code lost:
    
        r11 = r20[(r13 - 1) + r17];
        r14 = r11 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0180, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0182, code lost:
    
        r11 = r20[(r13 + 1) + r17];
        r14 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0189, code lost:
    
        r22 = r10 - ((r5 - r14) - r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x018f, code lost:
    
        if (r1 == 0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0191, code lost:
    
        r25 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0194, code lost:
    
        r25 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0196, code lost:
    
        if (r14 != r11) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0198, code lost:
    
        r27 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x019b, code lost:
    
        r27 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x019d, code lost:
    
        r25 = r22 + (r25 & r27);
        r22 = r11;
        r11 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01a7, code lost:
    
        if (r14 <= r7) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01a9, code lost:
    
        if (r11 <= r15) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01ab, code lost:
    
        r27 = r11;
        r28 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01b7, code lost:
    
        if (r6.b(r14 - 1, r27 - 1) == false) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01b9, code lost:
    
        r14 = r14 - 1;
        r11 = r27 - 1;
        r13 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01c0, code lost:
    
        r27 = r11;
        r28 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01c4, code lost:
    
        r20[r17 + r28] = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01c8, code lost:
    
        if (r24 == 0) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01ca, code lost:
    
        r11 = r19 - r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01cc, code lost:
    
        if (r11 < r12) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ce, code lost:
    
        if (r11 > r1) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01d4, code lost:
    
        if (r16[r17 + r11] < r14) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01d6, code lost:
    
        r26[r33] = r14;
        r11 = 1;
        r26[1] = r27;
        r26[r32] = r22;
        r26[3] = r25;
        r26[4] = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0112 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void l(int i, lq5 lq5Var, lq5 lq5Var2, kl5 kl5Var, boolean z) {
        int i2;
        int[] iArr;
        int[] iArr2;
        char c;
        char c2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        ar5 ar5Var = (ar5) this.k;
        if (ar5Var == null) {
            ar5Var = new ar5();
            ar5Var.f = this;
            ar5Var.c = kl5Var;
            ar5Var.a = i;
            ar5Var.d = lq5Var;
            ar5Var.e = lq5Var2;
            ar5Var.b = z;
            this.k = ar5Var;
        } else {
            ar5Var.c = kl5Var;
            ar5Var.a = i;
            ar5Var.d = lq5Var;
            ar5Var.e = lq5Var2;
            ar5Var.b = z;
        }
        go0 go0Var = (go0) ar5Var.f;
        this.k = null;
        int i8 = lq5Var.b - i;
        int i9 = lq5Var2.b - i;
        char c3 = 2;
        int i10 = ((i8 + i9) + 1) / 2;
        hs3 hs3Var = new hs3(i10 * 3, (byte) 1);
        hs3 hs3Var2 = new hs3(i10 * 4, (byte) 1);
        int i11 = 0;
        hs3Var2.e(0, i8, 0, i9);
        int i12 = (i10 * 2) + 1;
        int[] iArr3 = new int[i12];
        int[] iArr4 = new int[i12];
        int[] iArr5 = new int[5];
        while (true) {
            int i13 = hs3Var2.b;
            if (i13 == 0) {
                break;
            }
            char c4 = c3;
            int[] iArr6 = hs3Var2.a;
            int i14 = i11;
            int i15 = i13 - 1;
            hs3Var2.b = i15;
            int i16 = iArr6[i15];
            int i17 = i13 - 2;
            hs3Var2.b = i17;
            int i18 = iArr6[i17];
            int i19 = i13 - 3;
            hs3Var2.b = i19;
            int i20 = iArr6[i19];
            int i21 = i13 - 4;
            hs3Var2.b = i21;
            int i22 = iArr6[i21];
            int i23 = i20 - i22;
            int i24 = i12;
            int i25 = i16 - i18;
            int[] iArr7 = iArr3;
            if (i23 < 1 || i25 < 1) {
                iArr = iArr4;
                iArr2 = iArr5;
            } else {
                int i26 = 1;
                int i27 = ((i23 + i25) + 1) / 2;
                int i28 = i24 / 2;
                int i29 = i28 + 1;
                iArr7[i29] = i22;
                iArr4[i29] = i20;
                int i30 = i14;
                while (i30 < i27) {
                    int i31 = i23 - i25;
                    int i32 = i27;
                    iArr = iArr4;
                    int i33 = -i30;
                    int i34 = (Math.abs(i31) & 1) == i26 ? 1 : i14;
                    int i35 = i33;
                    while (true) {
                        if (i35 > i30) {
                            break;
                        }
                        if (i35 != i33) {
                            if (i35 != i30) {
                                i3 = i35;
                                iArr2 = iArr5;
                                if (iArr7[i35 + 1 + i28] > iArr7[(i3 - 1) + i28]) {
                                }
                                int i36 = ((i5 - i22) + i18) - i3;
                                int i37 = i36 - ((i30 != 0 ? 1 : i14) & (i5 == i4 ? 1 : i14));
                                int i38 = i4;
                                i6 = i36;
                                while (i5 < i20 && i6 < i16 && ar5Var.b(i5, i6)) {
                                    i5++;
                                    i6++;
                                }
                                iArr7[i28 + i3] = i5;
                                if (i34 != 0) {
                                    int i39 = i6;
                                    int i40 = i31 - i3;
                                    i7 = i23;
                                    if (i40 >= i33 + 1 && i40 <= i30 - 1 && iArr[i28 + i40] <= i5) {
                                        iArr2[i14] = i38;
                                        iArr2[1] = i37;
                                        iArr2[c4] = i5;
                                        iArr2[3] = i39;
                                        iArr2[4] = i14;
                                        c = 1;
                                        break;
                                    }
                                } else {
                                    i7 = i23;
                                }
                                i35 = i3 + 2;
                                iArr5 = iArr2;
                                i23 = i7;
                            } else {
                                i3 = i35;
                                iArr2 = iArr5;
                            }
                            i4 = iArr7[(i3 - 1) + i28];
                            i5 = i4 + 1;
                            int i362 = ((i5 - i22) + i18) - i3;
                            int i372 = i362 - ((i30 != 0 ? 1 : i14) & (i5 == i4 ? 1 : i14));
                            int i382 = i4;
                            i6 = i362;
                            while (i5 < i20) {
                                i5++;
                                i6++;
                            }
                            iArr7[i28 + i3] = i5;
                            if (i34 != 0) {
                            }
                            i35 = i3 + 2;
                            iArr5 = iArr2;
                            i23 = i7;
                        } else {
                            i3 = i35;
                            iArr2 = iArr5;
                        }
                        i4 = iArr7[i3 + 1 + i28];
                        i5 = i4;
                        int i3622 = ((i5 - i22) + i18) - i3;
                        int i3722 = i3622 - ((i30 != 0 ? 1 : i14) & (i5 == i4 ? 1 : i14));
                        int i3822 = i4;
                        i6 = i3622;
                        while (i5 < i20) {
                        }
                        iArr7[i28 + i3] = i5;
                        if (i34 != 0) {
                        }
                        i35 = i3 + 2;
                        iArr5 = iArr2;
                        i23 = i7;
                    }
                    if (Math.min(iArr2[c4] - iArr2[i14], iArr2[3] - iArr2[c]) > 0) {
                        int i41 = iArr2[i14];
                        int i42 = iArr2[c];
                        int i43 = iArr2[3] - i42;
                        int iMin = iArr2[c4] - i41;
                        if (i43 != iMin) {
                            iMin = Math.min(iMin, i43);
                            int i44 = iArr2[4];
                            int i45 = i44 != 0 ? 1 : i14;
                            int i46 = iArr2[3];
                            c2 = 1;
                            int i47 = iArr2[1];
                            int i48 = i46 - i47;
                            int i49 = iArr2[c4];
                            int i50 = iArr2[i14];
                            int i51 = i41 + (((i48 > i49 - i50 ? 1 : i14) | i45) ^ 1);
                            i42 += (((i46 - i47 > i49 - i50 ? 1 : i14) ^ 1) | (i44 != 0 ? 1 : i14)) ^ 1;
                            i41 = i51;
                        } else {
                            c2 = 1;
                        }
                        hs3Var.d(i41, i42, iMin);
                    } else {
                        c2 = c;
                    }
                    hs3Var2.e(i22, iArr2[i14], i18, iArr2[c2]);
                    hs3Var2.e(iArr2[c4], i20, iArr2[3], i16);
                }
                iArr = iArr4;
                iArr2 = iArr5;
            }
            c3 = c4;
            i11 = i14;
            i12 = i24;
            iArr3 = iArr7;
            iArr4 = iArr;
            iArr5 = iArr2;
        }
        int i52 = i11;
        int i53 = hs3Var.b;
        if (i53 % 3 != 0) {
            gq3.b("Array size not a multiple of 3");
        }
        if (i53 > 3) {
            i2 = i52;
            hs3Var.f(i2, i53 - 3);
        } else {
            i2 = i52;
        }
        hs3Var.d(i8, i9, i2);
        int i54 = i2;
        int i55 = i54;
        int i56 = i55;
        while (i54 < hs3Var.b) {
            int[] iArr8 = hs3Var.a;
            int i57 = iArr8[i54];
            int i58 = iArr8[i54 + 2];
            int i59 = i57 - i58;
            int i60 = iArr8[i54 + 1] - i58;
            i54 += 3;
            while (i55 < i59) {
                kl5 kl5Var2 = ((kl5) ar5Var.c).j0;
                kl5Var2.getClass();
                if ((kl5Var2.Z & 2) != 0) {
                    yv5 yv5Var = kl5Var2.l0;
                    yv5Var.getClass();
                    yv5 yv5Var2 = yv5Var.A0;
                    yv5 yv5Var3 = yv5Var.z0;
                    yv5Var3.getClass();
                    if (yv5Var2 != null) {
                        yv5Var2.z0 = yv5Var3;
                    }
                    yv5Var3.A0 = yv5Var2;
                    go0Var.i((kl5) ar5Var.c, yv5Var3);
                }
                ar5Var.c = c(kl5Var2);
                i55++;
            }
            while (i56 < i60) {
                kl5 kl5VarB = b((jl5) ((lq5) ar5Var.e).g(ar5Var.a + i56), (kl5) ar5Var.c);
                ar5Var.c = kl5VarB;
                if (ar5Var.b) {
                    kl5 kl5Var3 = kl5VarB.j0;
                    kl5Var3.getClass();
                    yv5 yv5Var4 = kl5Var3.l0;
                    yv5Var4.getClass();
                    h74 h74VarR = eh9.R((kl5) ar5Var.c);
                    if (h74VarR != null) {
                        j74 j74Var = new j74((p74) go0Var.b, h74VarR);
                        ((kl5) ar5Var.c).q1(j74Var);
                        go0Var.i((kl5) ar5Var.c, j74Var);
                        j74Var.A0 = yv5Var4.A0;
                        j74Var.z0 = yv5Var4;
                        yv5Var4.A0 = j74Var;
                    } else {
                        ((kl5) ar5Var.c).q1(yv5Var4);
                    }
                    ((kl5) ar5Var.c).h1();
                    ((kl5) ar5Var.c).n1();
                    kl5 kl5Var4 = (kl5) ar5Var.c;
                    hq5 hq5Var = zv5.a;
                    if (!kl5Var4.r0) {
                        gq3.b("autoInvalidateInsertedNode called on unattached node");
                    }
                    zv5.a(kl5Var4, -1, 1);
                } else {
                    kl5VarB.m0 = true;
                }
                i56++;
            }
            while (true) {
                int i61 = i58 - 1;
                if (i58 > 0) {
                    kl5 kl5Var5 = ((kl5) ar5Var.c).j0;
                    kl5Var5.getClass();
                    ar5Var.c = kl5Var5;
                    jl5 jl5Var = (jl5) ((lq5) ar5Var.d).g(ar5Var.a + i55);
                    jl5 jl5Var2 = (jl5) ((lq5) ar5Var.e).g(ar5Var.a + i56);
                    if (!tt3.o0(jl5Var, jl5Var2)) {
                        n(jl5Var, jl5Var2, (kl5) ar5Var.c);
                    }
                    i55++;
                    i56++;
                    i58 = i61;
                }
            }
        }
        this.k = ar5Var;
        int i62 = i2;
        for (kl5 kl5Var6 = ((wx8) this.f).i0; kl5Var6 != null && kl5Var6 != ((uv5) this.c); kl5Var6 = kl5Var6.i0) {
            i62 |= kl5Var6.Z;
            kl5Var6.h0 = i62;
        }
    }

    public void m() {
        j74 j74Var;
        p74 p74Var = (p74) this.b;
        yv5 yv5Var = (lq3) this.d;
        for (kl5 kl5Var = ((wx8) this.f).i0; kl5Var != null; kl5Var = kl5Var.i0) {
            h74 h74VarR = eh9.R(kl5Var);
            if (h74VarR != null) {
                yv5 yv5Var2 = kl5Var.l0;
                if (yv5Var2 != null) {
                    j74 j74Var2 = (j74) yv5Var2;
                    h74 h74Var = j74Var2.g1;
                    j74Var2.e2(h74VarR);
                    j74Var = j74Var2;
                    if (h74Var != kl5Var) {
                        o46 o46Var = j74Var2.X0;
                        j74Var = j74Var2;
                        if (o46Var != null) {
                            ((y63) o46Var).c();
                            j74Var = j74Var2;
                        }
                    }
                } else {
                    j74 j74Var3 = new j74(p74Var, h74VarR);
                    kl5Var.q1(j74Var3);
                    j74Var = j74Var3;
                }
                yv5Var.A0 = j74Var;
                j74Var.z0 = yv5Var;
                yv5Var = j74Var;
            } else {
                kl5Var.q1(yv5Var);
            }
        }
        p74 p74VarU = p74Var.u();
        yv5Var.A0 = p74VarU != null ? (lq3) p74VarU.J0.d : null;
        this.e = yv5Var;
    }

    public String toString() {
        switch (this.a) {
            case 2:
                StringBuilder sb = new StringBuilder("[");
                kl5 kl5Var = (kl5) this.g;
                wx8 wx8Var = (wx8) this.f;
                if (kl5Var == wx8Var) {
                    sb.append("]");
                } else {
                    while (true) {
                        if (kl5Var != null && kl5Var != wx8Var) {
                            sb.append(String.valueOf(kl5Var));
                            if (kl5Var.j0 == wx8Var) {
                                sb.append("]");
                            } else {
                                sb.append(",");
                                kl5Var = kl5Var.j0;
                            }
                        }
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public go0() {
        this.a = (byte) 3;
        this.c = k75.w();
        this.b = k75.w();
        this.f = k75.w();
        this.g = k75.w();
        this.d = k75.w();
        this.e = k75.w();
        this.h = k75.w();
        this.i = k75.w();
        this.j = k75.w();
    }

    public go0(Context context, bq bqVar, ct9 ct9Var, String str, d31 d31Var, File file, x18 x18Var, u18 u18Var, g76 g76Var) {
        this.a = (byte) 5;
        bqVar.getClass();
        this.b = context;
        this.c = bqVar;
        this.d = ct9Var;
        this.e = str;
        this.f = d31Var;
        this.g = file;
        this.h = x18Var;
        this.i = u18Var;
        this.j = g76Var;
    }

    public go0(p74 p74Var) {
        this.a = (byte) 2;
        this.b = p74Var;
        uv5 uv5Var = new uv5();
        uv5Var.h0 = -1;
        this.c = uv5Var;
        lq3 lq3Var = new lq3(p74Var);
        this.d = lq3Var;
        this.e = lq3Var;
        wx8 wx8Var = lq3Var.g1;
        this.f = wx8Var;
        this.g = wx8Var;
        this.h = new lq5();
    }

    public go0(el2 el2Var, yk2 yk2Var, zw8 zw8Var, int i, int i2, int i3, int i4) {
        this.a = (byte) 4;
        this.b = el2Var;
        this.d = yk2Var;
        this.e = zw8Var;
        this.f = new ia9();
        this.g = zw8Var.a(el2Var.t, new al4(this, (byte) 3));
        this.h = new dq8(this, i);
        this.i = new eq8(this, i2);
        this.j = new fq8(this, i3);
        this.k = new gq8(this, i4);
        rh6 rh6Var = new rh6(this, (byte) 1);
        this.c = rh6Var;
        el2Var.m.a(rh6Var);
    }

    public go0(rr1 rr1Var, w30 w30Var) {
        byte b = 1;
        this.a = (byte) 1;
        this.c = rr1Var;
        this.b = w30Var;
        this.d = d52.a(new jr1(rr1Var, this, b, b));
        this.e = d52.a(new jr1(rr1Var, this, 2, b));
        this.f = new jr1(rr1Var, this, 4, b);
        this.g = new jr1(rr1Var, this, 5, b);
        this.h = new jr1(rr1Var, this, 6, b);
        this.i = new jr1(rr1Var, this, 7, b);
        this.j = d52.a(new jr1(rr1Var, this, 3, b));
        this.k = d52.a(new jr1(rr1Var, this, 0, b));
    }
}
