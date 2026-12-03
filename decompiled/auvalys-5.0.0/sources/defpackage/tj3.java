package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Log;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.internal.compat.quirk.SimultaneousRawJpegNotSupportedQuirk;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tj3 extends jl9 {
    public static final qj3 E = new qj3();
    public eq A;
    public yx8 B;
    public iy7 C;
    public final ww1 D;
    public final int u;
    public final AtomicReference v;
    public final int w;
    public Rational x;
    public final vp7 y;
    public hy7 z;

    public tj3(uj3 uj3Var) {
        super(uj3Var);
        this.v = new AtomicReference(null);
        this.w = -1;
        this.x = null;
        this.D = new ww1(this);
        uj3 uj3Var2 = (uj3) this.h;
        i30 i30Var = uj3.Y;
        if (uj3Var2.g(i30Var)) {
            this.u = ((Integer) uj3Var2.d(i30Var)).intValue();
        } else {
            this.u = 1;
        }
        ((Integer) uj3Var2.a(uj3.l0, 0)).getClass();
        this.y = new vp7((rj3) uj3Var2.a(uj3.m0, null));
        i30 i30Var2 = uj3.Z;
        if (uj3Var2.g(i30Var2)) {
            this.w = ((Integer) uj3Var2.d(i30Var2)).intValue();
        }
    }

    public static boolean J(int i, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Integer) ((Pair) it.next()).first).equals(Integer.valueOf(i))) {
                return true;
            }
        }
        return false;
    }

    public final void G(boolean z) {
        yx8 yx8Var;
        Log.d("ImageCapture", "clearPipeline");
        kl8.h();
        iy7 iy7Var = this.C;
        if (iy7Var != null) {
            iy7Var.b();
            this.C = null;
        }
        eq eqVar = this.A;
        if (eqVar != null) {
            eqVar.n();
            this.A = null;
        }
        if (!z && (yx8Var = this.B) != null) {
            yx8Var.a();
            this.B = null;
        }
        e().a();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hy7 H(String str, uj3 uj3Var, z30 z30Var) {
        wg1 wg1VarA;
        HashSet hashSet;
        ul3 ul3Var;
        byte b = 0;
        kl8.h();
        Log.d("ImageCapture", "createPipeline(cameraId: " + str + ", streamSpec: " + z30Var + ")");
        Size size = z30Var.a;
        ep0 ep0VarD = d();
        Objects.requireNonNull(ep0VarD);
        boolean zP = ep0VarD.p() ^ true;
        CameraCharacteristics cameraCharacteristics = null;
        if (this.A != null) {
            d6.w(null, zP);
            this.A.n();
        }
        yo0 yo0VarB = d().b();
        if ((yo0VarB instanceof ja) && (wg1VarA = ((lm9) ((ja) yo0VarB).Z.a(kn0.c, lm9.a)).a(km9.X, 1)) != null) {
            i30 i30Var = gk3.A;
            k26 k26Var = (k26) wg1VarA;
            if (k26Var.X.containsKey(i30Var)) {
                hashSet = new HashSet();
                hashSet.add(0);
                Iterator it = ((List) k26Var.d(i30Var)).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((Integer) ((Pair) it.next()).first).intValue() == 4101) {
                        hashSet.add(1);
                        break;
                    }
                }
            } else {
                hashSet = null;
            }
        }
        if (hashSet == null) {
            hashSet = new HashSet();
            hashSet.add(0);
            if (yo0VarB != null ? ((cp0) yo0VarB).M().contains(4101) : false) {
                hashSet.add(1);
            }
            if (yo0VarB != null) {
                cp0 cp0Var = (cp0) yo0VarB;
                boolean zContains = !cp0Var.J().contains(3) ? false : cp0Var.M().contains(32);
                if (zContains) {
                    hashSet.add(2);
                    if (u12.a.b(SimultaneousRawJpegNotSupportedQuirk.class) == null) {
                        hashSet.add(3);
                    }
                }
            }
        }
        im9 im9Var = this.h;
        i30 i30Var2 = uj3.i0;
        Integer num = (Integer) im9Var.a(i30Var2, 0);
        num.getClass();
        boolean zContains2 = hashSet.contains(num);
        StringBuilder sb = new StringBuilder("The specified output format (");
        Integer num2 = (Integer) this.h.a(i30Var2, 0);
        num2.getClass();
        sb.append(num2.intValue());
        sb.append(") is not supported by current configuration. Supported output formats: ");
        sb.append(hashSet);
        d6.q(sb.toString(), zContains2);
        if (((Boolean) this.h.a(uj3.n0, Boolean.FALSE)).booleanValue()) {
            uj3Var.b();
            d().g().q();
        }
        if (d() != null) {
            try {
                Object objC = d().r().C();
                if (objC instanceof CameraCharacteristics) {
                    cameraCharacteristics = (CameraCharacteristics) objC;
                }
            } catch (Exception e) {
                Log.e("ImageCapture", "getCameraCharacteristics failed", e);
            }
        }
        this.A = new eq(uj3Var, size, cameraCharacteristics, zP);
        yx8 yx8Var = this.B;
        if (yx8Var == null) {
            Objects.requireNonNull((gm9) this.h.a(im9.f0, new gm9()));
            yx8 yx8Var2 = new yx8(this.D);
            this.B = yx8Var2;
            yx8Var = yx8Var2;
        }
        eq eqVar = this.A;
        kl8.h();
        yx8Var.Y = eqVar;
        eqVar.getClass();
        kl8.h();
        eq eqVar2 = (eq) eqVar.Z;
        kl8.h();
        d6.w("The ImageReader is not initialized.", ((r77) eqVar2.Y) != null);
        r77 r77Var = (r77) eqVar2.Y;
        synchronized (r77Var.Z) {
            r77Var.j0 = yx8Var;
        }
        eq eqVar3 = this.A;
        hy7 hy7VarD = hy7.d((uj3) eqVar3.Y, z30Var.a);
        h30 h30Var = (h30) eqVar3.h0;
        ul3 ul3Var2 = h30Var.a;
        Objects.requireNonNull(ul3Var2);
        sb2 sb2Var = sb2.d;
        w30 w30VarA = x30.a(ul3Var2);
        w30VarA.f = sb2Var;
        hy7VarD.a.add(w30VarA.b());
        if (h30Var.f.size() > 1 && (ul3Var = h30Var.b) != null) {
            w30 w30VarA2 = x30.a(ul3Var);
            w30VarA2.f = sb2Var;
            hy7VarD.a.add(w30VarA2.b());
        }
        ul3 ul3Var3 = h30Var.c;
        if (ul3Var3 != null) {
            hy7VarD.i = x30.a(ul3Var3).b();
        }
        hy7VarD.h = z30Var.d;
        if (this.u == 2 && !z30Var.g) {
            e().b(hy7VarD);
        }
        wg1 wg1Var = z30Var.f;
        if (wg1Var != null) {
            hy7VarD.b.f(wg1Var);
        }
        iy7 iy7Var = this.C;
        if (iy7Var != null) {
            iy7Var.b();
        }
        iy7 iy7Var2 = new iy7(new pj3(this, b));
        this.C = iy7Var2;
        hy7VarD.f = iy7Var2;
        return hy7VarD;
    }

    public final int I() {
        int iIntValue;
        synchronized (this.v) {
            iIntValue = this.w;
            if (iIntValue == -1) {
                iIntValue = ((Integer) ((uj3) this.h).a(uj3.Z, 2)).intValue();
            }
        }
        return iIntValue;
    }

    @Override // defpackage.jl9
    public final im9 g(boolean z, lm9 lm9Var) {
        E.getClass();
        uj3 uj3Var = qj3.a;
        wg1 wg1VarA = lm9Var.a(uj3Var.o(), this.u);
        if (z) {
            wg1VarA = wg1.l(wg1VarA, uj3Var);
        }
        if (wg1VarA == null) {
            return null;
        }
        return new uj3(k26.m(((xi3) l(wg1VarA)).Y));
    }

    @Override // defpackage.jl9
    public final Set k() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    @Override // defpackage.jl9
    public final hm9 l(wg1 wg1Var) {
        return new xi3(mq5.w(wg1Var), (byte) 1);
    }

    @Override // defpackage.jl9
    public final boolean m() {
        return true;
    }

    @Override // defpackage.jl9
    public final void r() {
        d6.v("Attached camera cannot be null", d());
        if (I() == 3) {
            ep0 ep0VarD = d();
            if ((ep0VarD != null ? ep0VarD.b().t() : -1) == 0) {
                return;
            }
            qi0.n("Not a front camera despite setting FLASH_MODE_SCREEN in ImageCapture");
        }
    }

    @Override // defpackage.jl9
    public final void s() {
        o32.z("ImageCapture", "onCameraControlReady");
        synchronized (this.v) {
            try {
                if (this.v.get() == null) {
                    e().d(I());
                }
            } finally {
            }
        }
        e().e(this.y);
    }

    @Override // defpackage.jl9
    public final im9 t(cp0 cp0Var, hm9 hm9Var) {
        HashSet<o73> hashSet = this.g;
        boolean z = false;
        if (hashSet != null) {
            for (o73 o73Var : hashSet) {
            }
            hm9Var.g().y(uj3.i0, 0);
        }
        if (cp0Var.D().a(SoftwareJpegEncodingPreferredQuirk.class)) {
            Boolean bool = Boolean.FALSE;
            mq5 mq5VarG = hm9Var.g();
            i30 i30Var = uj3.k0;
            Boolean bool2 = Boolean.TRUE;
            if (bool.equals(mq5VarG.a(i30Var, bool2))) {
                o32.e0("ImageCapture", "Device quirk suggests software JPEG encoder, but it has been explicitly disabled.");
            } else {
                o32.O("ImageCapture", "Requesting software JPEG due to device quirk.");
                hm9Var.g().y(i30Var, bool2);
            }
        }
        mq5 mq5VarG2 = hm9Var.g();
        Boolean bool3 = Boolean.TRUE;
        i30 i30Var2 = uj3.k0;
        Boolean bool4 = Boolean.FALSE;
        if (bool3.equals(mq5VarG2.a(i30Var2, bool4))) {
            if (d() != null) {
                d().g().q();
            }
            Integer num = (Integer) mq5VarG2.a(uj3.h0, null);
            if (num == null || num.intValue() == 256) {
                z = true;
            } else {
                o32.e0("ImageCapture", "Software JPEG cannot be used with non-JPEG output buffer format.");
            }
            if (!z) {
                o32.e0("ImageCapture", "Unable to support software JPEG. Disabling.");
                mq5VarG2.y(i30Var2, bool4);
            }
        }
        Integer num2 = (Integer) hm9Var.g().a(uj3.h0, null);
        if (num2 != null) {
            if (d() != null) {
                d().g().q();
            }
            hm9Var.g().y(bk3.q, Integer.valueOf(z ? 35 : num2.intValue()));
        } else {
            mq5 mq5VarG3 = hm9Var.g();
            i30 i30Var3 = uj3.i0;
            if (Objects.equals(mq5VarG3.a(i30Var3, null), 2)) {
                hm9Var.g().y(bk3.q, 32);
            } else if (Objects.equals(hm9Var.g().a(i30Var3, null), 3)) {
                hm9Var.g().y(bk3.q, 32);
                hm9Var.g().y(bk3.r, 256);
            } else if (Objects.equals(hm9Var.g().a(i30Var3, null), 1)) {
                hm9Var.g().y(bk3.q, 4101);
                hm9Var.g().y(bk3.s, sb2.c);
            } else if (z) {
                hm9Var.g().y(bk3.q, 35);
            } else {
                List list = (List) hm9Var.g().a(gk3.A, null);
                if (list == null || J(256, list)) {
                    hm9Var.g().y(bk3.q, 256);
                } else if (J(35, list)) {
                    hm9Var.g().y(bk3.q, 35);
                }
            }
        }
        mq5 mq5VarG4 = hm9Var.g();
        i30 i30Var4 = im9.W;
        if (!bool3.equals(mq5VarG4.a(i30Var4, bool4))) {
            Rect rectO = cp0Var.o();
            if (!cp0Var.G(new z44(cp0Var, new Size(rectO.width(), rectO.height())).B(hm9Var.k()))) {
                hm9Var.g().y(i30Var4, bool3);
            }
        }
        return hm9Var.k();
    }

    public final String toString() {
        return "ImageCapture:".concat(h());
    }

    @Override // defpackage.jl9
    public final void u(int i) {
        Rational rational;
        int iU = ((gk3) this.h).u(0);
        if (!B(i) || this.x == null) {
            return;
        }
        int iAbs = Math.abs(s38.Y0(i) - s38.Y0(iU));
        Rational rational2 = this.x;
        if (iAbs == 90 || iAbs == 270) {
            if (rational2 != null) {
                rational = new Rational(rational2.getDenominator(), rational2.getNumerator());
            }
            this.x = rational2;
        }
        rational = new Rational(rational2.getNumerator(), rational2.getDenominator());
        rational2 = rational;
        this.x = rational2;
    }

    @Override // defpackage.jl9
    public final void w() {
        vp7 vp7Var = this.y;
        vp7Var.b();
        vp7Var.a();
        yx8 yx8Var = this.B;
        if (yx8Var != null) {
            yx8Var.a();
        }
    }

    @Override // defpackage.jl9
    public final z30 x(wg1 wg1Var) {
        this.z.a(wg1Var);
        Object[] objArr = {this.z.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        E(Collections.unmodifiableList(arrayList));
        eb2 eb2VarB = this.i.b();
        eb2VarB.j0 = wg1Var;
        return eb2VarB.a();
    }

    @Override // defpackage.jl9
    public final z30 y(z30 z30Var, z30 z30Var2) {
        o32.z("ImageCapture", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + z30Var + ", secondaryStreamSpec " + z30Var2);
        hy7 hy7VarH = H(f(), (uj3) this.h, z30Var);
        this.z = hy7VarH;
        Object[] objArr = {hy7VarH.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        E(Collections.unmodifiableList(arrayList));
        this.d = 1;
        q();
        return z30Var;
    }

    @Override // defpackage.jl9
    public final void z() {
        vp7 vp7Var = this.y;
        vp7Var.b();
        vp7Var.a();
        yx8 yx8Var = this.B;
        if (yx8Var != null) {
            yx8Var.a();
        }
        G(false);
        e().e(null);
    }
}
