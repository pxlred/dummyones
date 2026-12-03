package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gh implements qw1, View.OnAttachStateChangeListener {
    public final rg X;
    public final de Y;
    public yq3 Z;
    public final ArrayList h0 = new ArrayList();
    public dh i0 = dh.X;
    public boolean j0 = true;
    public final hg0 k0 = rr5.c(1, null, null, 6);
    public yp5 l0;
    public long m0;
    public final yp5 n0;
    public rw7 o0;
    public boolean p0;
    public final x0 q0;

    public gh(rg rgVar, de deVar) {
        this.X = rgVar;
        this.Y = deVar;
        new Handler(Looper.getMainLooper());
        yp5 yp5Var = ls3.a;
        yp5Var.getClass();
        this.l0 = yp5Var;
        this.n0 = new yp5();
        this.o0 = new rw7(rgVar.getSemanticsOwner().a(), yp5Var);
        this.q0 = new x0((Object) this, (byte) 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        if (defpackage.s38.z0(100, r0) == r4) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0083 -> B:13:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fk1 fk1Var) {
        fh fhVar;
        zf0 zf0Var;
        zf0 zf0Var2;
        Object objB;
        if (fk1Var instanceof fh) {
            fhVar = (fh) fk1Var;
            int i = fhVar.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                fhVar.k0 = i - Integer.MIN_VALUE;
            } else {
                fhVar = new fh(this, fk1Var);
            }
        }
        Object obj = fhVar.i0;
        int i2 = fhVar.k0;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            zf0Var = new zf0(this.k0);
            fhVar.h0 = zf0Var;
            fhVar.k0 = 1;
            objB = zf0Var.b(fhVar);
            if (objB != jm1Var) {
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zf0Var2 = fhVar.h0;
            x32.R(obj);
            zf0Var = zf0Var2;
            fhVar.h0 = zf0Var;
            fhVar.k0 = 1;
            objB = zf0Var.b(fhVar);
            if (objB != jm1Var) {
                zf0Var2 = zf0Var;
                obj = objB;
                if (((Boolean) obj).booleanValue()) {
                    return dj9.a;
                }
                zf0Var2.c();
                if (d()) {
                    e();
                }
                Handler handler = this.X.getHandler();
                if (!this.p0 && handler != null) {
                    this.p0 = true;
                    handler.post(this.q0);
                }
                fhVar.h0 = zf0Var2;
                fhVar.k0 = 2;
            }
            return jm1Var;
        }
        zf0Var2 = fhVar.h0;
        x32.R(obj);
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ks3 ks3Var) {
        int[] iArr;
        int[] iArr2;
        long j;
        char c;
        long j2;
        int i;
        int i2;
        long j3;
        long j4;
        ks3 ks3Var2 = ks3Var;
        int[] iArr3 = ks3Var2.b;
        long[] jArr = ks3Var2.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j5 = jArr[i3];
            char c2 = 7;
            long j6 = -9187201950435737472L;
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8;
                int i5 = 8 - ((~(i3 - length)) >>> 31);
                int i6 = 0;
                while (i6 < i5) {
                    if ((j5 & 255) < 128) {
                        int i7 = iArr3[(i3 << 3) + i6];
                        c = c2;
                        rw7 rw7Var = (rw7) this.n0.b(i7);
                        sa saVar = (sa) ks3Var2.b(i7);
                        qw7 qw7Var = saVar != null ? saVar.a : null;
                        if (qw7Var == null) {
                            throw wl1.e("no value for specified key");
                        }
                        j2 = j6;
                        int i8 = qw7Var.f;
                        tq5 tq5Var = qw7Var.d.X;
                        if (rw7Var == null) {
                            Object[] objArr = tq5Var.b;
                            long[] jArr2 = tq5Var.a;
                            int length2 = jArr2.length - 2;
                            iArr2 = iArr3;
                            if (length2 >= 0) {
                                int i9 = i4;
                                int i10 = 0;
                                while (true) {
                                    long j7 = jArr2[i10];
                                    j = j5;
                                    if ((((~j7) << c) & j7 & j2) != j2) {
                                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                        for (int i12 = 0; i12 < i11; i12++) {
                                            if ((j7 & 255) < 128) {
                                                j4 = j7;
                                                vw7 vw7Var = (vw7) objArr[(i10 << 3) + i12];
                                                vw7 vw7Var2 = tw7.D;
                                                if (tt3.o0(vw7Var, vw7Var2)) {
                                                    Object objG = tq5Var.g(vw7Var2);
                                                    if (objG == null) {
                                                        objG = null;
                                                    }
                                                    List list = (List) objG;
                                                    g(i8, String.valueOf(list != null ? (cp) i81.L0(list) : null));
                                                }
                                            } else {
                                                j4 = j7;
                                            }
                                            j7 = j4 >> i9;
                                        }
                                        if (i11 != i9) {
                                            break;
                                        }
                                        if (i10 == length2) {
                                            break;
                                        }
                                        i10++;
                                        j5 = j;
                                        i9 = 8;
                                    }
                                }
                            } else {
                                j = j5;
                            }
                        } else {
                            iArr2 = iArr3;
                            j = j5;
                            Object[] objArr2 = tq5Var.b;
                            long[] jArr3 = tq5Var.a;
                            int length3 = jArr3.length - 2;
                            if (length3 >= 0) {
                                long[] jArr4 = jArr3;
                                int i13 = 0;
                                while (true) {
                                    long j8 = jArr4[i13];
                                    long[] jArr5 = jArr4;
                                    i = i6;
                                    if ((((~j8) << c) & j8 & j2) != j2) {
                                        int i14 = 8 - ((~(i13 - length3)) >>> 31);
                                        int i15 = 0;
                                        while (i15 < i14) {
                                            if ((j8 & 255) < 128) {
                                                j3 = j8;
                                                vw7 vw7Var3 = (vw7) objArr2[(i13 << 3) + i15];
                                                vw7 vw7Var4 = tw7.D;
                                                if (tt3.o0(vw7Var3, vw7Var4)) {
                                                    Object objG2 = rw7Var.a.X.g(vw7Var4);
                                                    if (objG2 == null) {
                                                        objG2 = null;
                                                    }
                                                    List list2 = (List) objG2;
                                                    cp cpVar = list2 != null ? (cp) i81.L0(list2) : null;
                                                    Object objG3 = tq5Var.g(vw7Var4);
                                                    if (objG3 == null) {
                                                        objG3 = null;
                                                    }
                                                    List list3 = (List) objG3;
                                                    cp cpVar2 = list3 != null ? (cp) i81.L0(list3) : null;
                                                    if (!tt3.o0(cpVar, cpVar2)) {
                                                        g(i8, String.valueOf(cpVar2));
                                                    }
                                                }
                                            } else {
                                                j3 = j8;
                                            }
                                            i15++;
                                            j8 = j3 >> 8;
                                        }
                                        if (i14 != 8) {
                                            break;
                                        }
                                        if (i13 == length3) {
                                            break;
                                        }
                                        i13++;
                                        i6 = i;
                                        jArr4 = jArr5;
                                    }
                                }
                            }
                            i2 = 8;
                        }
                        i = i6;
                        i2 = 8;
                    } else {
                        iArr2 = iArr3;
                        j = j5;
                        c = c2;
                        j2 = j6;
                        i = i6;
                        i2 = i4;
                    }
                    j5 = j >> i2;
                    i6 = i + 1;
                    i4 = i2;
                    c2 = c;
                    j6 = j2;
                    iArr3 = iArr2;
                    ks3Var2 = ks3Var;
                }
                iArr = iArr3;
                if (i5 != i4) {
                    return;
                }
            } else {
                iArr = iArr3;
            }
            if (i3 == length) {
                return;
            }
            i3++;
            ks3Var2 = ks3Var;
            iArr3 = iArr;
        }
    }

    public final ks3 c() {
        if (this.j0) {
            this.j0 = false;
            this.l0 = rr5.K(this.X.getSemanticsOwner(), new a6((byte) 27));
            this.m0 = System.currentTimeMillis();
        }
        return this.l0;
    }

    public final boolean d() {
        return this.Z != null;
    }

    public final void e() {
        yq3 yq3Var = this.Z;
        if (yq3Var == null) {
            return;
        }
        Object obj = yq3Var.Z;
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        ArrayList arrayList = this.h0;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            wi1 wi1Var = (wi1) arrayList.get(i);
            int iOrdinal = wi1Var.c.ordinal();
            if (iOrdinal == 0) {
                ru9 ru9Var = wi1Var.d;
                if (ru9Var != null) {
                    ViewStructure viewStructure = (ViewStructure) ru9Var.a;
                    if (Build.VERSION.SDK_INT >= 29) {
                        fq.i(jt0.j(obj), viewStructure);
                    }
                }
            } else {
                if (iOrdinal != 1) {
                    k91.d();
                    return;
                }
                AutofillId autofillIdY = yq3Var.Y(wi1Var.a);
                if (autofillIdY != null && Build.VERSION.SDK_INT >= 29) {
                    fq.j(jt0.j(obj), autofillIdY);
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            fq.l(jt0.j(obj), ((View) yq3Var.Y).getAutofillId(), new long[]{Long.MIN_VALUE});
        }
        arrayList.clear();
    }

    public final void f(qw7 qw7Var, rw7 rw7Var) {
        i iVar = new i(rw7Var, this, (byte) 7);
        qw7Var.getClass();
        List listI = qw7Var.i((4 & 1) != 0 ? !qw7Var.b : false, (4 & 2) == 0);
        int size = listI.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = listI.get(i2);
            if (c().a(((qw7) obj).f)) {
                iVar.l(Integer.valueOf(i), obj);
                i++;
            }
        }
        List listI2 = qw7Var.i((4 & 1) != 0 ? !qw7Var.b : false, (4 & 2) == 0);
        int size2 = listI2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            qw7 qw7Var2 = (qw7) listI2.get(i3);
            ks3 ks3VarC = c();
            int i4 = qw7Var2.f;
            if (ks3VarC.a(i4)) {
                yp5 yp5Var = this.n0;
                if (yp5Var.a(i4)) {
                    Object objB = yp5Var.b(i4);
                    if (objB == null) {
                        throw wl1.e("node not present in pruned tree before this change");
                    }
                    f(qw7Var2, (rw7) objB);
                } else {
                    continue;
                }
            }
        }
    }

    public final void g(int i, String str) {
        yq3 yq3Var;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29 && (yq3Var = this.Z) != null) {
            AutofillId autofillIdY = yq3Var.Y(i);
            if (autofillIdY == null) {
                throw wl1.e("Invalid content capture ID");
            }
            if (i2 >= 29) {
                fq.k(jt0.j(yq3Var.Z), autofillIdY, str);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, qw7 qw7Var) {
        h13 h13Var;
        int i2;
        qc7 qc7VarA;
        ru9 ru9Var;
        String strG0;
        h13 h13Var2;
        if (d()) {
            tq5 tq5Var = qw7Var.d.X;
            Object objG = tq5Var.g(tw7.F);
            if (objG == null) {
                objG = null;
            }
            Boolean bool = (Boolean) objG;
            if (this.i0 == dh.X && tt3.o0(bool, Boolean.TRUE)) {
                Object objG2 = tq5Var.g(kw7.m);
                if (objG2 == null) {
                    objG2 = null;
                }
                u3 u3Var = (u3) objG2;
                if (u3Var != null && (h13Var2 = (h13) u3Var.b) != null) {
                }
            } else if (this.i0 == dh.Y && tt3.o0(bool, Boolean.FALSE)) {
                Object objG3 = tq5Var.g(kw7.m);
                if (objG3 == null) {
                    objG3 = null;
                }
                u3 u3Var2 = (u3) objG3;
                if (u3Var2 != null && (h13Var = (h13) u3Var2.b) != null) {
                }
            }
            int i3 = qw7Var.f;
            yq3 yq3Var = this.Z;
            if (yq3Var != null && (i2 = Build.VERSION.SDK_INT) >= 29) {
                AutofillId autofillId = this.X.getAutofillId();
                qw7 qw7VarL = qw7Var.l();
                int i4 = qw7Var.f;
                if (qw7VarL == null || (autofillId = yq3Var.Y(qw7VarL.f)) != null) {
                    ru9 ru9Var2 = i2 >= 29 ? new ru9(fq.h(jt0.j(yq3Var.Z), autofillId, i4)) : null;
                    if (ru9Var2 == null) {
                        ru9Var = null;
                    } else {
                        ViewStructure viewStructure = (ViewStructure) ru9Var2.a;
                        lw7 lw7Var = qw7Var.d;
                        vw7 vw7Var = tw7.O;
                        tq5 tq5Var2 = lw7Var.X;
                        if (!tq5Var2.c(vw7Var)) {
                            Bundle extras = viewStructure.getExtras();
                            if (extras != null) {
                                extras.putLong("android.view.contentcapture.EventTimestamp", this.m0);
                                extras.putInt("android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX", i);
                            }
                            Object objG4 = tq5Var2.g(tw7.B);
                            if (objG4 == null) {
                                objG4 = null;
                            }
                            String str = (String) objG4;
                            if (str != null) {
                                viewStructure.setId(i4, null, null, str);
                            }
                            Object objG5 = tq5Var2.g(tw7.n);
                            if (objG5 == null) {
                                objG5 = null;
                            }
                            if (((Boolean) objG5) != null) {
                                viewStructure.setClassName("android.widget.ViewGroup");
                            }
                            Object objG6 = tq5Var2.g(tw7.D);
                            if (objG6 == null) {
                                objG6 = null;
                            }
                            List list = (List) objG6;
                            if (list != null) {
                                viewStructure.setClassName("android.widget.TextView");
                                viewStructure.setText(sk4.a(list, "\n", null, 62));
                            }
                            Object objG7 = tq5Var2.g(tw7.H);
                            if (objG7 == null) {
                                objG7 = null;
                            }
                            cp cpVar = (cp) objG7;
                            if (cpVar != null) {
                                viewStructure.setClassName("android.widget.EditText");
                                viewStructure.setText(cpVar);
                            }
                            Object objG8 = tq5Var2.g(tw7.a);
                            if (objG8 == null) {
                                objG8 = null;
                            }
                            List list2 = (List) objG8;
                            if (list2 != null) {
                                viewStructure.setContentDescription(sk4.a(list2, "\n", null, 62));
                            }
                            Object objG9 = tq5Var2.g(tw7.A);
                            if (objG9 == null) {
                                objG9 = null;
                            }
                            zi7 zi7Var = (zi7) objG9;
                            if (zi7Var != null && (strG0 = a52.g0(zi7Var.a)) != null) {
                                viewStructure.setClassName(strG0);
                            }
                            c79 c79VarJ = a52.J(lw7Var);
                            if (c79VarJ != null) {
                                b79 b79Var = c79VarJ.a;
                                b89 b89Var = b79Var.b;
                                r02 r02Var = b79Var.g;
                                viewStructure.setTextStyle(r02Var.w0() * r02Var.a() * e89.c(b89Var.a.b), 0, 0, 0);
                            }
                            yv5 yv5VarD = qw7Var.d();
                            if (yv5VarD == null) {
                                qc7VarA = qc7.e;
                                float f = qc7VarA.a;
                                float f2 = qc7VarA.b;
                                viewStructure.setDimens((int) f, (int) f2, 0, 0, (int) (qc7VarA.c - f), (int) (qc7VarA.d - f2));
                                ru9Var = ru9Var2;
                            } else {
                                yv5 yv5Var = yv5VarD.A1().r0 ? yv5VarD : null;
                                if (yv5Var != null) {
                                    qc7VarA = qw7Var.a(yv5Var);
                                }
                                float f3 = qc7VarA.a;
                                float f22 = qc7VarA.b;
                                viewStructure.setDimens((int) f3, (int) f22, 0, 0, (int) (qc7VarA.c - f3), (int) (qc7VarA.d - f22));
                                ru9Var = ru9Var2;
                            }
                        }
                    }
                }
            }
            if (ru9Var != null) {
                this.h0.add(new wi1(i3, this.m0, xi1.X, ru9Var));
            }
            List listI = qw7Var.i((4 & 1) != 0 ? !qw7Var.b : false, (4 & 2) == 0);
            int size = listI.size();
            int i5 = 0;
            for (int i6 = 0; i6 < size; i6++) {
                Object obj = listI.get(i6);
                if (c().a(((qw7) obj).f)) {
                    h(i5, (qw7) obj);
                    i5++;
                }
            }
        }
    }

    public final void i(qw7 qw7Var) {
        if (d()) {
            this.h0.add(new wi1(qw7Var.f, this.m0, xi1.Y, null));
            List listI = qw7Var.i((4 & 1) != 0 ? !qw7Var.b : false, (4 & 2) == 0);
            int size = listI.size();
            for (int i = 0; i < size; i++) {
                i((qw7) listI.get(i));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k() {
        yp5 yp5Var = this.n0;
        yp5Var.c();
        ks3 ks3VarC = c();
        int[] iArr = ks3VarC.b;
        Object[] objArr = ks3VarC.c;
        long[] jArr = ks3VarC.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            yp5Var.i(iArr[i4], new rw7(((sa) objArr[i4]).a, c()));
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i == length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        this.o0 = new rw7(this.X.getSemanticsOwner().a(), c());
    }

    @Override // defpackage.qw1
    public final void onStart(bi4 bi4Var) {
        this.Z = (yq3) this.Y.a();
        h(-1, this.X.getSemanticsOwner().a());
        e();
    }

    @Override // defpackage.qw1
    public final void onStop(bi4 bi4Var) {
        i(this.X.getSemanticsOwner().a());
        e();
        this.Z = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Handler handler = this.X.getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.q0);
        }
        this.Z = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
