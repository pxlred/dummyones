package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.internal.compat.quirk.ImageCaptureFailedForSpecificCombinationQuirk;
import androidx.camera.core.internal.compat.quirk.PreviewGreenTintQuirk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wr0 implements nm0 {
    public final ka X;
    public final ka Y;
    public final lm9 Z;
    public final xo0 h0;
    public final wn0 k0;
    public final kn0 n0;
    public jl9 s0;
    public eo8 t0;
    public final xd5 u0;
    public final xd5 v0;
    public final ya4 x0;
    public final ArrayList i0 = new ArrayList();
    public final ArrayList j0 = new ArrayList();
    public List l0 = Collections.EMPTY_LIST;
    public Range m0 = z30.h;
    public final Object o0 = new Object();
    public boolean p0 = true;
    public wg1 q0 = null;
    public wg1 r0 = null;
    public final ka4 w0 = new ka4((byte) 20);

    public wr0(ep0 ep0Var, ep0 ep0Var2, ja jaVar, ja jaVar2, xd5 xd5Var, xd5 xd5Var2, wn0 wn0Var, ya4 ya4Var, lm9 lm9Var) {
        this.n0 = jaVar.Z;
        this.X = new ka(ep0Var, jaVar);
        if (ep0Var2 == null || jaVar2 == null) {
            this.Y = null;
        } else {
            this.Y = new ka(ep0Var2, jaVar2);
        }
        this.u0 = xd5Var;
        this.v0 = xd5Var2;
        this.k0 = wn0Var;
        this.Z = lm9Var;
        this.h0 = y06.P(jaVar, jaVar2);
        this.x0 = ya4Var;
    }

    public static void C(HashMap map) {
        HashSet hashSet;
        for (Map.Entry entry : map.entrySet()) {
            jl9 jl9Var = (jl9) entry.getKey();
            Set set = (Set) entry.getValue();
            if (set != null) {
                jl9Var.getClass();
                hashSet = new HashSet(set);
            } else {
                hashSet = null;
            }
            jl9Var.g = hashSet;
        }
    }

    public static ArrayList D(ArrayList arrayList, List list) {
        ArrayList arrayList2 = new ArrayList(list);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((jl9) obj).getClass();
            Iterator it = list.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                df5.b();
                return null;
            }
        }
        return arrayList2;
    }

    public static HashMap h(LinkedHashSet linkedHashSet, ag7 ag7Var) {
        HashMap map = new HashMap();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            jl9 jl9Var = (jl9) it.next();
            map.put(jl9Var, jl9Var.g);
            HashSet hashSet = null;
            LinkedHashSet linkedHashSet2 = ag7Var != null ? ag7Var.b : null;
            if (linkedHashSet2 != null) {
                hashSet = new HashSet(linkedHashSet2);
            }
            jl9Var.g = hashSet;
        }
        return map;
    }

    public static Matrix t(Rect rect, Size size) {
        d6.q("Cannot compute viewport crop rects zero sized sensor rect.", rect.width() > 0 && rect.height() > 0);
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    public static tj3 u() {
        xi3 xi3Var = new xi3((byte) 1);
        i30 i30Var = ty8.K;
        mq5 mq5Var = xi3Var.Y;
        mq5Var.y(i30Var, "ImageCapture-Extra");
        Integer num = (Integer) mq5Var.a(uj3.h0, null);
        if (num != null) {
            mq5Var.y(bk3.q, num);
        } else {
            qj3 qj3Var = tj3.E;
            i30 i30Var2 = uj3.i0;
            if (Objects.equals(mq5Var.a(i30Var2, null), 2)) {
                mq5Var.y(bk3.q, 32);
            } else if (Objects.equals(mq5Var.a(i30Var2, null), 3)) {
                mq5Var.y(bk3.q, 32);
                mq5Var.y(bk3.r, 256);
            } else if (Objects.equals(mq5Var.a(i30Var2, null), 1)) {
                mq5Var.y(bk3.q, 4101);
                mq5Var.y(bk3.s, sb2.c);
            } else {
                mq5Var.y(bk3.q, 256);
            }
        }
        uj3 uj3Var = new uj3(k26.m(mq5Var));
        gk3.t(uj3Var);
        tj3 tj3Var = new tj3(uj3Var);
        Size size = (Size) mq5Var.a(gk3.x, null);
        if (size != null) {
            tj3Var.x = new Rational(size.getWidth(), size.getHeight());
        }
        d6.v("The IO executor can't be null", (Executor) mq5Var.a(mu3.D, nu3.a()));
        i30 i30Var3 = uj3.Z;
        if (mq5Var.X.containsKey(i30Var3)) {
            Integer num2 = (Integer) mq5Var.d(i30Var3);
            if (num2 == null || !(num2.intValue() == 0 || num2.intValue() == 1 || num2.intValue() == 3 || num2.intValue() == 2)) {
                w57.g("The flash mode is not allowed to set: ", num2);
                return null;
            }
            if (num2.intValue() == 3 && mq5Var.a(uj3.m0, null) == null) {
                qi0.n("A ScreenFlash instance is required for FLASH_MODE_SCREEN but was not found. If value from PreviewView.getScreenFlash() is set to ImageCapture.setScreenFlash(), ensure PreviewView.setScreenFlashWindow() is invoked first.");
                return null;
            }
        }
        return tj3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    public static HashMap x(ArrayList arrayList, lm9 lm9Var, lm9 lm9Var2, Range range, wg1 wg1Var) {
        im9 im9VarG;
        HashMap map = new HashMap();
        int size = arrayList.size();
        ?? r4 = 0;
        int i = 0;
        boolean z = true;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            jl9 jl9Var = (jl9) obj;
            if (jl9Var instanceof eo8) {
                eo8 eo8Var = (eo8) jl9Var;
                mv6 mv6Var = new mv6(k26.m(new xi3((byte) 2).Y));
                gk3.t(mv6Var);
                lv6 lv6Var = new lv6(mv6Var);
                lv6Var.v = lv6.C;
                im9 im9VarG2 = lv6Var.g(r4, lm9Var);
                if (im9VarG2 == null) {
                    im9VarG = null;
                } else {
                    mq5 mq5VarW = mq5.w(im9VarG2);
                    mq5VarW.z(ty8.L);
                    im9VarG = ((gm0) eo8Var.l(mq5VarW)).k();
                }
            } else {
                im9VarG = jl9Var.g(r4, lm9Var);
            }
            im9 im9VarG3 = jl9Var.g(true, lm9Var2);
            wg1 wg1Var2 = z ? wg1Var : null;
            mq5 mq5VarW2 = im9VarG3 != null ? mq5.w(im9VarG3) : mq5.v();
            mq5VarW2.y(im9.S, Integer.valueOf((int) r4));
            if (!z30.h.equals(range)) {
                mq5VarW2.x(im9.T, vg1.Y, range);
                mq5VarW2.y(im9.U, Boolean.TRUE);
            }
            if (wg1Var2 != null) {
                for (i30 i30Var : wg1Var2.c()) {
                    mq5VarW2.x(i30Var, wg1Var2.i(i30Var), wg1Var2.d(i30Var));
                }
            }
            im9 im9VarK = jl9Var.l(mq5VarW2).k();
            sr0 sr0Var = new sr0();
            sr0Var.a = im9VarG;
            sr0Var.b = im9VarK;
            map.put(jl9Var, sr0Var);
            r4 = 0;
            z = false;
        }
        return map;
    }

    public final void A() {
        synchronized (this.o0) {
            this.n0.q();
        }
    }

    public final void B(ArrayList arrayList) {
        synchronized (this.o0) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((jl9) obj).g = null;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.i0);
            linkedHashSet.removeAll(arrayList);
            e(s(linkedHashSet, this.Y != null));
        }
    }

    @Override // defpackage.nm0
    public final yo0 b() {
        return this.X.Y;
    }

    public final void c(Collection collection, ag7 ag7Var) {
        o32.z("CameraUseCaseAdapter", "addUseCases: appUseCasesToAdd = " + collection + ", featureGroup = " + ag7Var);
        synchronized (this.o0) {
            try {
                ka kaVar = this.X;
                kn0 kn0Var = this.n0;
                kaVar.i(kn0Var);
                ka kaVar2 = this.Y;
                if (kaVar2 != null) {
                    kaVar2.i(kn0Var);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(this.i0);
                linkedHashSet.addAll(collection);
                HashMap mapH = h(linkedHashSet, ag7Var);
                try {
                    e(s(linkedHashSet, this.Y != null));
                } catch (IllegalArgumentException e) {
                    C(mapH);
                    throw new qr0(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(fj0 fj0Var) {
        int i;
        Map map = fj0Var.i.a;
        ArrayList arrayList = fj0Var.b;
        synchronized (this.o0) {
            try {
                int size = arrayList.size();
                i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    jl9 jl9Var = (jl9) obj;
                    Rect rectO = this.X.Y.X.o();
                    z30 z30Var = (z30) map.get(jl9Var);
                    z30Var.getClass();
                    jl9Var.A(t(rectO, z30Var.a));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        List list = this.l0;
        ArrayList arrayList2 = fj0Var.b;
        LinkedHashSet linkedHashSet = fj0Var.a;
        ArrayList arrayListD = D(arrayList2, list);
        ArrayList arrayList3 = new ArrayList(linkedHashSet);
        arrayList3.removeAll(arrayList2);
        ArrayList arrayListD2 = D(arrayList3, arrayListD);
        if (!arrayListD2.isEmpty()) {
            o32.e0("CameraUseCaseAdapter", "Unused effects: " + arrayListD2);
        }
        ArrayList arrayList4 = fj0Var.e;
        int size2 = arrayList4.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList4.get(i3);
            i3++;
            ((jl9) obj2).D(this.X);
        }
        this.X.m(fj0Var.e);
        if (this.Y != null) {
            ArrayList arrayList5 = fj0Var.e;
            int size3 = arrayList5.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList5.get(i4);
                i4++;
                ka kaVar = this.Y;
                Objects.requireNonNull(kaVar);
                ((jl9) obj3).D(kaVar);
            }
            ka kaVar2 = this.Y;
            Objects.requireNonNull(kaVar2);
            kaVar2.m(fj0Var.e);
        }
        if (fj0Var.e.isEmpty()) {
            ArrayList arrayList6 = fj0Var.d;
            int size4 = arrayList6.size();
            int i5 = 0;
            while (i5 < size4) {
                Object obj4 = arrayList6.get(i5);
                i5++;
                jl9 jl9Var2 = (jl9) obj4;
                Map map2 = fj0Var.i.a;
                if (map2.containsKey(jl9Var2)) {
                    z30 z30Var2 = (z30) map2.get(jl9Var2);
                    Objects.requireNonNull(z30Var2);
                    wg1 wg1Var = z30Var2.f;
                    if (wg1Var != null) {
                        ly7 ly7Var = jl9Var2.s;
                        k26 k26Var = ly7Var.g.b;
                        Objects.requireNonNull(wg1Var);
                        if (wg1Var.c().size() == ly7Var.g.b.c().size()) {
                            for (i30 i30Var : wg1Var.c()) {
                                if (!k26Var.X.containsKey(i30Var) || !Objects.equals(k26Var.d(i30Var), wg1Var.d(i30Var))) {
                                }
                            }
                        }
                        jl9Var2.i = jl9Var2.x(wg1Var);
                        if (this.p0) {
                            this.X.h(jl9Var2);
                            ka kaVar3 = this.Y;
                            if (kaVar3 != null) {
                                kaVar3.h(jl9Var2);
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList7 = fj0Var.c;
        int size5 = arrayList7.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj5 = arrayList7.get(i6);
            i6++;
            jl9 jl9Var3 = (jl9) obj5;
            sr0 sr0Var = (sr0) fj0Var.h.get(jl9Var3);
            Objects.requireNonNull(sr0Var);
            ka kaVar4 = this.Y;
            ka kaVar5 = this.X;
            im9 im9Var = sr0Var.a;
            if (kaVar4 != null) {
                jl9Var3.b(kaVar5, kaVar4, im9Var, sr0Var.b);
                z30 z30Var3 = (z30) fj0Var.i.a.get(jl9Var3);
                z30Var3.getClass();
                go8 go8Var = fj0Var.j;
                go8Var.getClass();
                jl9Var3.F(z30Var3, (z30) go8Var.a.get(jl9Var3));
            } else {
                jl9Var3.b(kaVar5, null, im9Var, sr0Var.b);
                z30 z30Var4 = (z30) fj0Var.i.a.get(jl9Var3);
                z30Var4.getClass();
                jl9Var3.F(z30Var4, null);
            }
        }
        if (this.p0) {
            this.X.n(fj0Var.c);
            ka kaVar6 = this.Y;
            if (kaVar6 != null) {
                kaVar6.n(fj0Var.c);
            }
        }
        ArrayList arrayList8 = fj0Var.c;
        int size6 = arrayList8.size();
        while (i < size6) {
            Object obj6 = arrayList8.get(i);
            i++;
            ((jl9) obj6).q();
        }
        this.i0.clear();
        this.i0.addAll(fj0Var.a);
        this.j0.clear();
        this.j0.addAll(fj0Var.b);
        this.s0 = fj0Var.g;
        this.t0 = fj0Var.f;
    }

    public final void j() {
        synchronized (this.o0) {
            try {
                if (!this.p0) {
                    if (!this.j0.isEmpty()) {
                        this.X.i(this.n0);
                        ka kaVar = this.Y;
                        if (kaVar != null) {
                            kaVar.i(this.n0);
                        }
                    }
                    this.X.n(this.j0);
                    ka kaVar2 = this.Y;
                    if (kaVar2 != null) {
                        kaVar2.n(this.j0);
                    }
                    synchronized (this.o0) {
                        try {
                            wg1 wg1Var = this.q0;
                            if (wg1Var != null) {
                                this.X.Z.c(wg1Var);
                            }
                        } finally {
                        }
                    }
                    ArrayList arrayList = this.j0;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((jl9) obj).q();
                    }
                    this.p0 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x015d, code lost:
    
        if (r3 != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0163, code lost:
    
        return s(r25, true);
     */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fj0 s(LinkedHashSet linkedHashSet, boolean z) {
        eo8 eo8Var;
        boolean z2;
        boolean z3;
        jl9 jl9VarU;
        go8 go8VarE;
        boolean z4;
        boolean z5;
        boolean z6;
        A();
        synchronized (this.o0) {
            try {
                if (!this.l0.isEmpty()) {
                    Iterator it = linkedHashSet.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            jl9 jl9Var = (jl9) it.next();
                            if (jl9Var instanceof tj3) {
                                im9 im9Var = jl9Var.h;
                                i30 i30Var = uj3.i0;
                                if (im9Var.g(i30Var)) {
                                    Integer num = (Integer) im9Var.d(i30Var);
                                    num.getClass();
                                    if (num.intValue() == 1) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else {
                            Iterator it2 = linkedHashSet.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z6 = false;
                                    break;
                                }
                                jl9 jl9Var2 = (jl9) it2.next();
                                if (jl9Var2 instanceof tj3) {
                                    im9 im9Var2 = jl9Var2.h;
                                    i30 i30Var2 = uj3.i0;
                                    if (im9Var2.g(i30Var2)) {
                                        Integer num2 = (Integer) im9Var2.d(i30Var2);
                                        num2.getClass();
                                        if (num2.intValue() == 2) {
                                            z6 = true;
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            if (!z6) {
                            }
                        }
                    }
                    throw new IllegalArgumentException("Ultra HDR image and Raw capture does not support for use with CameraEffect.");
                }
            } finally {
            }
        }
        if (!z) {
            A();
            ka4 ka4Var = this.w0;
            String strI = this.X.Y.X.i();
            if (((ImageCaptureFailedForSpecificCombinationQuirk) ka4Var.Y) != null) {
                HashSet hashSet = ImageCaptureFailedForSpecificCombinationQuirk.a;
                String str = Build.BRAND;
                if ("oneplus".equalsIgnoreCase(str)) {
                }
            } else if (((PreviewGreenTintQuirk) ka4Var.Z) != null) {
                strI.getClass();
                if ("motorola".equalsIgnoreCase(Build.BRAND) && "moto e20".equalsIgnoreCase(Build.MODEL) && strI.equals("0") && linkedHashSet.size() == 2) {
                    if (!linkedHashSet.isEmpty()) {
                        Iterator it3 = linkedHashSet.iterator();
                        while (it3.hasNext()) {
                            if (((jl9) it3.next()) instanceof lv6) {
                                z4 = true;
                                break;
                            }
                        }
                    }
                    z4 = false;
                    if (!linkedHashSet.isEmpty()) {
                        Iterator it4 = linkedHashSet.iterator();
                        while (it4.hasNext()) {
                            jl9 jl9Var3 = (jl9) it4.next();
                            if (jl9Var3.h.g(im9.b0) && jl9Var3.h.o() == km9.h0) {
                                z5 = true;
                                break;
                            }
                        }
                    }
                    z5 = false;
                    if (z4) {
                    }
                }
            }
        }
        synchronized (this.o0) {
            try {
                HashSet hashSetY = y(linkedHashSet, z);
                if (hashSetY.size() < 2) {
                    A();
                } else {
                    eo8 eo8Var2 = this.t0;
                    if (eo8Var2 == null || !eo8Var2.v.X.equals(hashSetY)) {
                        int[] iArr = {1, 2, 4};
                        HashSet hashSet2 = new HashSet();
                        Iterator it5 = hashSetY.iterator();
                        loop8: while (it5.hasNext()) {
                            jl9 jl9Var4 = (jl9) it5.next();
                            for (int i = 0; i < 3; i++) {
                                int i2 = iArr[i];
                                Iterator it6 = jl9Var4.k().iterator();
                                while (true) {
                                    if (!it6.hasNext()) {
                                        z2 = false;
                                        break;
                                    }
                                    int iIntValue = ((Integer) it6.next()).intValue();
                                    if ((i2 & iIntValue) == iIntValue) {
                                        z2 = true;
                                        break;
                                    }
                                }
                                if (z2) {
                                    if (i2 == 1 || !hashSet2.contains(Integer.valueOf(i2))) {
                                        hashSet2.add(Integer.valueOf(i2));
                                    }
                                }
                            }
                        }
                        eo8Var = new eo8(this.X, this.Y, this.u0, this.v0, hashSetY, this.Z);
                    } else {
                        eo8 eo8Var3 = this.t0;
                        eo8Var3.getClass();
                        HashSet hashSet3 = ((jl9) hashSetY.iterator().next()).g;
                        eo8Var3.g = hashSet3 != null ? new HashSet(hashSet3) : null;
                        eo8Var = this.t0;
                        Objects.requireNonNull(eo8Var);
                    }
                }
                eo8Var = null;
                break loop8;
            } finally {
            }
        }
        synchronized (this.o0) {
            try {
                ArrayList arrayList = new ArrayList(linkedHashSet);
                if (eo8Var != null) {
                    arrayList.add(eo8Var);
                    arrayList.removeAll(eo8Var.v.X);
                }
                synchronized (this.o0) {
                    z3 = ((Integer) this.n0.a(kn0.d, 0)).intValue() == 1;
                }
                if (z3) {
                    int size = arrayList.size();
                    boolean z7 = false;
                    boolean z8 = false;
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        jl9 jl9Var5 = (jl9) obj;
                        if ((jl9Var5 instanceof lv6) || (jl9Var5 instanceof eo8)) {
                            z8 = true;
                        } else if (jl9Var5 instanceof tj3) {
                            z7 = true;
                        }
                    }
                    if (!z7 || z8) {
                        int size2 = arrayList.size();
                        boolean z9 = false;
                        boolean z10 = false;
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj2 = arrayList.get(i4);
                            i4++;
                            jl9 jl9Var6 = (jl9) obj2;
                            if ((jl9Var6 instanceof lv6) || (jl9Var6 instanceof eo8)) {
                                z9 = true;
                            } else if (jl9Var6 instanceof tj3) {
                                z10 = true;
                            }
                        }
                        if (!z9 || z10) {
                            jl9VarU = null;
                        } else {
                            jl9 jl9Var7 = this.s0;
                            if (!(jl9Var7 instanceof tj3)) {
                                jl9VarU = u();
                            }
                        }
                    } else {
                        jl9 jl9Var8 = this.s0;
                        if (!(jl9Var8 instanceof lv6)) {
                            xi3 xi3Var = new xi3((byte) 2);
                            xi3Var.Y.y(ty8.K, "Preview-Extra");
                            mv6 mv6Var = new mv6(k26.m(xi3Var.Y));
                            gk3.t(mv6Var);
                            lv6 lv6Var = new lv6(mv6Var);
                            lv6Var.v = lv6.C;
                            lv6Var.H(new qi0((byte) 21));
                            jl9VarU = lv6Var;
                        }
                    }
                }
            } finally {
            }
        }
        ArrayList arrayList2 = new ArrayList(linkedHashSet);
        if (jl9VarU != null) {
            arrayList2.add(jl9VarU);
        }
        if (eo8Var != null) {
            arrayList2.add(eo8Var);
            arrayList2.removeAll(eo8Var.v.X);
        }
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList3.removeAll(this.j0);
        ArrayList arrayList4 = new ArrayList(arrayList2);
        arrayList4.retainAll(this.j0);
        ArrayList arrayList5 = new ArrayList(this.j0);
        arrayList5.removeAll(arrayList2);
        HashMap mapX = x(arrayList3, (lm9) this.n0.a(kn0.c, lm9.a), this.Z, this.m0, this.r0);
        List[] listArr = {arrayList3, arrayList4};
        boolean z11 = false;
        for (int i5 = 0; i5 < 2; i5++) {
            Iterator it7 = listArr[i5].iterator();
            while (true) {
                if (!it7.hasNext()) {
                    break;
                }
                if (((jl9) it7.next()).g != null) {
                    z11 = true;
                    break;
                }
            }
            if (z11) {
                break;
            }
        }
        boolean z12 = z11;
        try {
            go8 go8VarE2 = this.x0.E(w(), this.X.Y, arrayList3, arrayList4, this.n0, this.m0, z12);
            if (this.Y != null) {
                ya4 ya4Var = this.x0;
                int iW = w();
                ka kaVar = this.Y;
                Objects.requireNonNull(kaVar);
                go8VarE = ya4Var.E(iW, kaVar.Y, arrayList3, arrayList4, this.n0, this.m0, z12);
            } else {
                go8VarE = null;
            }
            return new fj0(linkedHashSet, arrayList2, arrayList3, arrayList4, arrayList5, eo8Var, jl9VarU, mapX, go8VarE2, go8VarE);
        } catch (IllegalArgumentException e) {
            if (!z) {
                A();
                if (this.Y == null) {
                    return s(linkedHashSet, true);
                }
            }
            throw e;
        }
    }

    public final void v() {
        synchronized (this.o0) {
            try {
                if (this.p0) {
                    this.X.m(new ArrayList(this.j0));
                    ka kaVar = this.Y;
                    if (kaVar != null) {
                        kaVar.m(new ArrayList(this.j0));
                    }
                    synchronized (this.o0) {
                        ia iaVar = this.X.Z;
                        this.q0 = iaVar.b.f();
                        iaVar.g();
                    }
                    this.p0 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int w() {
        boolean z;
        synchronized (this.o0) {
            try {
                wn0 wn0Var = this.k0;
                synchronized (wn0Var.b) {
                    z = wn0Var.e;
                }
                return z == 2 ? 1 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final HashSet y(LinkedHashSet linkedHashSet, boolean z) {
        int i;
        HashSet hashSet = new HashSet();
        synchronized (this.o0) {
            Iterator it = this.l0.iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    throw null;
                }
                throw new ClassCastException();
            }
            i = z ? 3 : 0;
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            jl9 jl9Var = (jl9) it2.next();
            d6.q("Only support one level of sharing for now.", !(jl9Var instanceof eo8));
            Iterator it3 = jl9Var.k().iterator();
            while (true) {
                if (it3.hasNext()) {
                    int iIntValue = ((Integer) it3.next()).intValue();
                    if ((i & iIntValue) == iIntValue) {
                        hashSet.add(jl9Var);
                        break;
                    }
                }
            }
        }
        return hashSet;
    }

    public final List z() {
        ArrayList arrayList;
        synchronized (this.o0) {
            arrayList = new ArrayList(this.i0);
        }
        return arrayList;
    }
}
