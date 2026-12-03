package defpackage;

import android.app.Activity;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.util.Size;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.AuvalysApp;
import com.auvalys.music.core.db.AuvalysDatabase;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k0 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public Object k0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(Activity activity, boolean z, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 9;
        this.l0 = activity;
        this.j0 = z;
    }

    private final Object s(Object obj) {
        vc7 vc7Var;
        we1 we1Var = (we1) this.l0;
        boolean z = this.j0;
        ek1 ek1Var = null;
        boolean z2 = true;
        if (!z) {
            x32.R(obj);
            if (we1Var.f()) {
                vc7 vc7Var2 = new vc7();
                v13 v13Var = we1Var.d;
                hg0 hg0Var = we1Var.e;
                hg0Var.getClass();
                ss2 ss2Var = new ss2(new sv0(hg0Var, z2), new ve1(vc7Var2, ek1Var, (byte) 0), (byte) 0);
                this.k0 = vc7Var2;
                this.j0 = true;
                Object objL = v13Var.l(ss2Var, this);
                jm1 jm1Var = jm1.X;
                if (objL == jm1Var) {
                    return jm1Var;
                }
                vc7Var = vc7Var2;
            }
            return dj9.a;
        }
        if (!z) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        vc7Var = (vc7) this.k0;
        x32.R(obj);
        if (!vc7Var.X) {
            qi0.p("You must collect the progress flow");
            return null;
        }
        return dj9.a;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((k0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((k0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((k0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                ((k0) o((ek1) obj2, (zq3) obj)).q(dj9Var);
                return jm1.X;
            case 4:
                return ((k0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 5:
                return ((k0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 6:
                return ((k0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 7:
                return ((k0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 8:
                return ((k0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 9:
                ((k0) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                return ((k0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.READING /* 11 */:
                return ((k0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return ((k0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 13:
                return ((k0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 14:
                return ((k0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 15:
                return ((k0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 16:
                return ((k0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 17:
                return ((k0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 18:
                return ((k0) o((ek1) obj2, (gw6) obj)).q(dj9Var);
            case 19:
                return ((k0) o((ek1) obj2, (gw6) obj)).q(dj9Var);
            case 20:
                return ((k0) o((ek1) obj2, (gw6) obj)).q(dj9Var);
            case 21:
                return ((k0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 22:
                return ((k0) o((ek1) obj2, (g76) obj)).q(dj9Var);
            case 23:
                return ((k0) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            case 24:
                return ((k0) o((ek1) obj2, (gw6) obj)).q(dj9Var);
            case 25:
                return ((k0) o((ek1) obj2, (ks2) obj)).q(dj9Var);
            case 26:
                return ((k0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 27:
                return ((k0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 28:
                return ((k0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((k0) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.l0;
        switch (b) {
            case 0:
                return new k0((aq5) this.k0, (ff3) obj2, ek1Var, (byte) 0);
            case 1:
                return new k0((aq5) this.k0, (gf3) obj2, ek1Var, (byte) 1);
            case 2:
                k0 k0Var = new k0(obj2, ek1Var, (byte) 2);
                k0Var.k0 = obj;
                return k0Var;
            case 3:
                k0 k0Var2 = new k0(obj2, ek1Var, (byte) 3);
                k0Var2.k0 = obj;
                return k0Var2;
            case 4:
                k0 k0Var3 = new k0(obj2, ek1Var, (byte) 4);
                k0Var3.k0 = obj;
                return k0Var3;
            case 5:
                return new k0((ao) this.k0, (kj6) obj2, ek1Var, (byte) 5);
            case 6:
                return new k0((fo) this.k0, (fk7) obj2, ek1Var, (byte) 6);
            case 7:
                return new k0((pt5) this.k0, (um) obj2, ek1Var, (byte) 7);
            case 8:
                return new k0((zt5) this.k0, (ej6) obj2, ek1Var, (byte) 8);
            case 9:
                k0 k0Var4 = new k0((Activity) obj2, this.j0, ek1Var);
                k0Var4.k0 = obj;
                return k0Var4;
            case DictionaryEntry.BASE_FORM /* 10 */:
                k0 k0Var5 = new k0(obj2, ek1Var, (byte) 10);
                k0Var5.k0 = obj;
                return k0Var5;
            case DictionaryEntry.READING /* 11 */:
                return new k0((aj0) this.k0, (AuvalysApp) obj2, ek1Var, (byte) 11);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                k0 k0Var6 = new k0(obj2, ek1Var, (byte) 12);
                k0Var6.k0 = obj;
                return k0Var6;
            case 13:
                return new k0((uv) this.k0, (String) obj2, ek1Var, (byte) 13);
            case 14:
                return new k0((uv) this.k0, (kj4) obj2, ek1Var, (byte) 14);
            case 15:
                return new k0((i50) this.k0, (bq) obj2, ek1Var, (byte) 15);
            case 16:
                return new k0((xe0) this.k0, (qc7) obj2, ek1Var, (byte) 16);
            case 17:
                return new k0((ef0) this.k0, (eb) obj2, ek1Var, (byte) 17);
            case 18:
                k0 k0Var7 = new k0(obj2, ek1Var, (byte) 18);
                k0Var7.k0 = obj;
                return k0Var7;
            case 19:
                k0 k0Var8 = new k0(obj2, ek1Var, (byte) 19);
                k0Var8.k0 = obj;
                return k0Var8;
            case 20:
                k0 k0Var9 = new k0(obj2, ek1Var, (byte) 20);
                k0Var9.k0 = obj;
                return k0Var9;
            case 21:
                return new k0(obj2, ek1Var, (byte) 21);
            case 22:
                k0 k0Var10 = new k0(obj2, ek1Var, (byte) 22);
                k0Var10.k0 = obj;
                return k0Var10;
            case 23:
                k0 k0Var11 = new k0(obj2, ek1Var, (byte) 23);
                k0Var11.k0 = obj;
                return k0Var11;
            case 24:
                k0 k0Var12 = new k0(obj2, ek1Var, (byte) 24);
                k0Var12.k0 = obj;
                return k0Var12;
            case 25:
                k0 k0Var13 = new k0(obj2, ek1Var, (byte) 25);
                k0Var13.k0 = obj;
                return k0Var13;
            case 26:
                k0 k0Var14 = new k0(obj2, ek1Var, (byte) 26);
                k0Var14.k0 = obj;
                return k0Var14;
            case 27:
                return new k0((xe) this.k0, (qo) obj2, ek1Var, (byte) 27);
            case 28:
                return new k0(obj2, ek1Var, (byte) 28);
            default:
                return new k0((af1) this.k0, (Runnable) obj2, ek1Var, (byte) 29);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:197:0x0467, code lost:
    
        defpackage.df5.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x0732, code lost:
    
        if (r1 == r0) goto L335;
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x0748, code lost:
    
        if ((r0 instanceof defpackage.tg7) != false) goto L331;
     */
    /* JADX WARN: Code restructure failed: missing block: B:644:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x09f9  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x0a2a  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0a47  */
    /* JADX WARN: Type inference failed for: r7v109, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v141 */
    /* JADX WARN: Type inference failed for: r7v142 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x029e -> B:125:0x02a3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:493:0x0a19 -> B:495:0x0a1d). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object tg7Var;
        im1 im1Var;
        Window window;
        Display.Mode[] supportedModes;
        Object next;
        Display.Mode mode;
        Object next2;
        Object objA;
        Object objX0;
        ArrayList arrayList;
        zf0 zf0Var;
        Object objB;
        int size;
        rn8 rn8Var;
        byte b = 3;
        byte b2 = 2;
        boolean z = true;
        boolean z2 = true;
        ek1 ek1Var = null;
        ?? r7 = 0;
        switch (this.i0) {
            case 0:
                jm1 jm1Var = jm1.X;
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    aq5 aq5Var = (aq5) this.k0;
                    ff3 ff3Var = (ff3) this.l0;
                    this.j0 = true;
                    if (aq5Var.a(ff3Var, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 1:
                jm1 jm1Var2 = jm1.X;
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    aq5 aq5Var2 = (aq5) this.k0;
                    gf3 gf3Var = (gf3) this.l0;
                    this.j0 = true;
                    if (aq5Var2.a(gf3Var, this) == jm1Var2) {
                        return jm1Var2;
                    }
                } else {
                    if (!z4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 2:
                jm1 jm1Var3 = jm1.X;
                boolean z5 = this.j0;
                try {
                    if (!z5) {
                        x32.R(obj);
                        md mdVar = (md) this.l0;
                        AuvalysDatabase auvalysDatabaseA = mdVar.b.a();
                        kd kdVar = new kd(auvalysDatabaseA, mdVar, null, (byte) 0);
                        this.k0 = null;
                        this.j0 = true;
                        if (mj7.T0(auvalysDatabaseA, kdVar, this) == jm1Var3) {
                            return jm1Var3;
                        }
                    } else {
                        if (!z5) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    tg7Var = dj9.a;
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                return new ug7(tg7Var);
            case 3:
                jm1 jm1Var4 = jm1.X;
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    zq3 zq3Var = (zq3) this.k0;
                    zj zjVar = (zj) this.l0;
                    this.k0 = zq3Var;
                    this.j0 = true;
                    dt0 dt0Var = new dt0(1, a52.N(this));
                    dt0Var.q();
                    q69 q69Var = zjVar.Y;
                    af6 af6Var = q69Var.a;
                    af6Var.a();
                    q69Var.b.set(new t69(q69Var, af6Var));
                    dt0Var.s(new z8(zq3Var, zjVar, b));
                    if (dt0Var.o() == jm1Var4) {
                        return jm1Var4;
                    }
                } else {
                    if (!z6) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                ju1.j();
                return null;
            case 4:
                zl1 zl1Var = this.Y;
                jm1 jm1Var5 = jm1.X;
                boolean z7 = this.j0;
                if (!z7) {
                    x32.R(obj);
                    im1Var = (im1) this.k0;
                    if (r55.X(im1Var)) {
                    }
                } else {
                    if (!z7) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    im1Var = (im1) this.k0;
                    x32.R(obj);
                    so6 so6Var = (so6) this.l0;
                    int[] iArr = so6Var.J0;
                    if (so6Var.isAttachedToWindow()) {
                        int i = iArr[0];
                        int i2 = iArr[1];
                        so6Var.t0.getLocationOnScreen(iArr);
                        if (i != iArr[0] || i2 != iArr[1]) {
                            so6Var.p();
                        }
                    }
                    if (r55.X(im1Var)) {
                        gk gkVar = new gk((byte) 1);
                        this.k0 = im1Var;
                        this.j0 = true;
                        zl1Var.getClass();
                        if (zl1Var.k0(u02.r0) != null) {
                            df5.b();
                            return null;
                        }
                        zl1Var.getClass();
                        if (a52.H(zl1Var).o0(this, gkVar) == jm1Var5) {
                            return jm1Var5;
                        }
                        so6 so6Var2 = (so6) this.l0;
                        int[] iArr2 = so6Var2.J0;
                        if (so6Var2.isAttachedToWindow()) {
                        }
                        if (r55.X(im1Var)) {
                            return dj9.a;
                        }
                    }
                }
                break;
            case 5:
                jm1 jm1Var6 = jm1.X;
                boolean z8 = this.j0;
                if (z8) {
                    if (z8) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                ao aoVar = (ao) this.k0;
                kj6 kj6Var = (kj6) this.l0;
                this.j0 = true;
                Object objJ = aoVar.j(kj6Var, this);
                return objJ == jm1Var6 ? jm1Var6 : objJ;
            case 6:
                jm1 jm1Var7 = jm1.X;
                boolean z9 = this.j0;
                if (!z9) {
                    x32.R(obj);
                    fo foVar = (fo) this.k0;
                    fk7 fk7Var = (fk7) this.l0;
                    this.j0 = true;
                    if (foVar.a(fk7Var, this) == jm1Var7) {
                        return jm1Var7;
                    }
                } else {
                    if (!z9) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 7:
                jm1 jm1Var8 = jm1.X;
                boolean z10 = this.j0;
                if (!z10) {
                    x32.R(obj);
                    m6 m6VarO = m52.O(new rq((pt5) this.k0, (byte) 2));
                    ir irVar = new ir((um) this.l0, null);
                    this.j0 = true;
                    if (k02.p(m6VarO, irVar, this) == jm1Var8) {
                        return jm1Var8;
                    }
                } else {
                    if (!z10) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 8:
                jm1 jm1Var9 = jm1.X;
                boolean z11 = this.j0;
                if (!z11) {
                    x32.R(obj);
                    m6 m6VarO2 = m52.O(new yq((zt5) this.k0, (byte) 8));
                    bj bjVar = new bj((ej6) this.l0, b2);
                    this.j0 = true;
                    if (m6VarO2.a(bjVar, this) == jm1Var9) {
                        return jm1Var9;
                    }
                } else {
                    if (!z11) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 9:
                dj9 dj9Var = dj9.a;
                x32.R(obj);
                Activity activity = (Activity) this.l0;
                if (activity != null && (window = activity.getWindow()) != null) {
                    boolean z12 = this.j0;
                    try {
                        Display display = Build.VERSION.SDK_INT >= 30 ? activity.getDisplay() : activity.getWindowManager().getDefaultDisplay();
                        if (display != null && (supportedModes = display.getSupportedModes()) != null) {
                            Display.Mode mode2 = display.getMode();
                            if (z12) {
                                ArrayList arrayList2 = new ArrayList();
                                for (Display.Mode mode3 : supportedModes) {
                                    if (mode3.getPhysicalWidth() == mode2.getPhysicalWidth() && mode3.getPhysicalHeight() == mode2.getPhysicalHeight()) {
                                        arrayList2.add(mode3);
                                    }
                                }
                                Iterator it = arrayList2.iterator();
                                if (it.hasNext()) {
                                    next2 = it.next();
                                    if (it.hasNext()) {
                                        float refreshRate = ((Display.Mode) next2).getRefreshRate();
                                        do {
                                            Object next3 = it.next();
                                            float refreshRate2 = ((Display.Mode) next3).getRefreshRate();
                                            if (Float.compare(refreshRate, refreshRate2) < 0) {
                                                next2 = next3;
                                                refreshRate = refreshRate2;
                                            }
                                        } while (it.hasNext());
                                    }
                                } else {
                                    next2 = null;
                                }
                                mode = (Display.Mode) next2;
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                for (Display.Mode mode4 : supportedModes) {
                                    if (mode4.getPhysicalWidth() == mode2.getPhysicalWidth() && mode4.getPhysicalHeight() == mode2.getPhysicalHeight()) {
                                        arrayList3.add(mode4);
                                    }
                                }
                                Iterator it2 = arrayList3.iterator();
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    if (it2.hasNext()) {
                                        float fAbs = Math.abs(((Display.Mode) next).getRefreshRate() - 60.0f);
                                        do {
                                            Object next4 = it2.next();
                                            float fAbs2 = Math.abs(((Display.Mode) next4).getRefreshRate() - 60.0f);
                                            if (Float.compare(fAbs, fAbs2) > 0) {
                                                next = next4;
                                                fAbs = fAbs2;
                                            }
                                        } while (it2.hasNext());
                                    }
                                } else {
                                    next = null;
                                }
                                mode = (Display.Mode) next;
                            }
                            WindowManager.LayoutParams attributes = window.getAttributes();
                            attributes.preferredDisplayModeId = mode != null ? mode.getModeId() : 0;
                            window.setAttributes(attributes);
                        }
                    } catch (Throwable unused) {
                    }
                }
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                jm1 jm1Var10 = jm1.X;
                boolean z13 = this.j0;
                try {
                    if (!z13) {
                        x32.R(obj);
                        aj0 aj0Var = (aj0) this.l0;
                        gk gkVar2 = new gk((byte) 14);
                        this.k0 = null;
                        this.j0 = true;
                        if (aj0Var.B1(gkVar2, this) == jm1Var10) {
                            return jm1Var10;
                        }
                    } else {
                        if (!z13) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                } catch (Throwable unused2) {
                }
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                dj9 dj9Var2 = dj9.a;
                aj0 aj0Var2 = (aj0) this.k0;
                jm1 jm1Var11 = jm1.X;
                boolean z14 = this.j0;
                if (!z14) {
                    x32.R(obj);
                    js2 js2VarQ0 = aj0Var2.q0(cz4.j);
                    js2 js2VarQ02 = aj0Var2.q0(cz4.i);
                    byte b3 = 0;
                    pr prVar = new pr(b, null, b3);
                    qr qrVar = new qr((AuvalysApp) this.l0, b3);
                    this.j0 = true;
                    Object objS = y76.s(this, new dk0(new yc7(), qrVar, b), i40.i0, new ct2((w13) prVar, (ek1) null, (byte) 4), new js2[]{js2VarQ0, js2VarQ02});
                    if (objS != jm1Var11) {
                        objS = dj9Var2;
                    }
                    if (objS != jm1Var11) {
                        objS = dj9Var2;
                    }
                    if (objS == jm1Var11) {
                        return jm1Var11;
                    }
                } else {
                    if (!z14) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9Var2;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                Object tg7Var2 = jm1.X;
                boolean z15 = this.j0;
                try {
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                if (!z15) {
                    x32.R(obj);
                    uv uvVar = (uv) this.l0;
                    a76 a76VarE = uvVar.b.a().E();
                    String str = uvVar.c;
                    this.k0 = null;
                    this.j0 = true;
                    objA = a76VarE.a(str, this);
                    break;
                } else {
                    if (!z15) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objA = obj;
                }
                du duVar = (du) objA;
                tg7Var2 = duVar != null ? duVar.d : null;
                break;
            case 13:
                jm1 jm1Var12 = jm1.X;
                boolean z16 = this.j0;
                if (!z16) {
                    x32.R(obj);
                    aj0 aj0Var3 = ((uv) this.k0).b.f;
                    String strM0 = rp8.m0((String) this.l0, "VL");
                    this.j0 = true;
                    objX0 = aj0Var3.X0(strM0, 3, this);
                    if (objX0 == jm1Var12) {
                        return jm1Var12;
                    }
                } else {
                    if (!z16) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objX0 = obj;
                }
                return ((g76) objX0).Y;
            case 14:
                jm1 jm1Var13 = jm1.X;
                boolean z17 = this.j0;
                if (z17) {
                    if (z17) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                aj0 aj0Var4 = ((uv) this.k0).b.f;
                kj4 kj4Var = (kj4) this.l0;
                String str2 = kj4Var.d;
                String str3 = kj4Var.c;
                String str4 = kj4Var.b;
                this.j0 = true;
                Object objE1 = aj0.e1(aj0Var4, str2, str3, str4, this, 8);
                return objE1 == jm1Var13 ? jm1Var13 : objE1;
            case 15:
                jm1 jm1Var14 = jm1.X;
                boolean z18 = this.j0;
                if (!z18) {
                    x32.R(obj);
                    this.j0 = true;
                    if (s38.z0(400L, this) == jm1Var14) {
                        return jm1Var14;
                    }
                } else {
                    if (!z18) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                k50 k50Var = (k50) p50.c.getValue();
                if ((k50Var instanceof i50) && ((i50) k50Var).a == ((i50) this.k0).a) {
                    p50 p50Var = p50.a;
                    p50.b((bq) this.l0, null);
                }
                return dj9.a;
            case 16:
                jm1 jm1Var15 = jm1.X;
                boolean z19 = this.j0;
                if (!z19) {
                    x32.R(obj);
                    xe0 xe0Var = (xe0) this.k0;
                    x6 x6Var = new x6((qc7) this.l0, (byte) 15);
                    this.j0 = true;
                    if (s55.s(xe0Var, x6Var, this) == jm1Var15) {
                        return jm1Var15;
                    }
                } else {
                    if (!z19) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 17:
                jm1 jm1Var16 = jm1.X;
                boolean z20 = this.j0;
                if (!z20) {
                    x32.R(obj);
                    ef0 ef0Var = (ef0) this.k0;
                    eb ebVar = (eb) this.l0;
                    this.j0 = true;
                    if (s55.s(ef0Var, ebVar, this) == jm1Var16) {
                        return jm1Var16;
                    }
                } else {
                    if (!z20) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 18:
                aj0 aj0Var5 = (aj0) this.l0;
                x89 x89Var = (x89) aj0Var5.Y;
                gw6 gw6Var = (gw6) this.k0;
                jm1 jm1Var17 = jm1.X;
                boolean z21 = this.j0;
                if (!z21) {
                    x32.R(obj);
                    ck0 ck0Var = new ck0(gw6Var);
                    CameraManager cameraManager = (CameraManager) ((a07) aj0Var5.X).get();
                    if (Build.VERSION.SDK_INT >= 28) {
                        cameraManager.getClass();
                        Executor executor = (Executor) x89Var.g.getValue();
                        executor.getClass();
                        cameraManager.registerAvailabilityCallback(executor, ck0Var);
                    } else {
                        cameraManager.registerAvailabilityCallback(ck0Var, x89Var.a());
                    }
                    r4 r4Var = new r4(cameraManager, ck0Var, (byte) 17);
                    this.k0 = null;
                    this.j0 = true;
                    if (x32.f(gw6Var, r4Var, this) == jm1Var17) {
                        return jm1Var17;
                    }
                } else {
                    if (!z21) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 19:
                wk0 wk0Var = (wk0) this.l0;
                x89 x89Var2 = wk0Var.X;
                gw6 gw6Var2 = (gw6) this.k0;
                jm1 jm1Var18 = jm1.X;
                boolean z22 = this.j0;
                if (!z22) {
                    x32.R(obj);
                    vk0 vk0Var = new vk0(gw6Var2, wk0Var);
                    int i3 = Build.VERSION.SDK_INT;
                    CameraManager cameraManager2 = wk0Var.Z;
                    if (i3 >= 28) {
                        cameraManager2.getClass();
                        Executor executor2 = (Executor) x89Var2.g.getValue();
                        executor2.getClass();
                        cameraManager2.registerAvailabilityCallback(executor2, vk0Var);
                    } else {
                        cameraManager2.registerAvailabilityCallback(vk0Var, x89Var2.a());
                    }
                    r4 r4Var2 = new r4(wk0Var, vk0Var, (byte) 18);
                    this.k0 = null;
                    this.j0 = true;
                    if (x32.f(gw6Var2, r4Var2, this) == jm1Var18) {
                        return jm1Var18;
                    }
                } else {
                    if (!z22) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 20:
                gw6 gw6Var3 = (gw6) this.k0;
                jm1 jm1Var19 = jm1.X;
                boolean z23 = this.j0;
                if (!z23) {
                    x32.R(obj);
                    vk0 vk0Var2 = new vk0((kl0) this.l0, gw6Var3);
                    CameraManager cameraManager3 = (CameraManager) ((kl0) this.l0).a.get();
                    cameraManager3.registerAvailabilityCallback(vk0Var2, ((kl0) this.l0).c.a());
                    kl0 kl0Var = (kl0) this.l0;
                    synchronized (kl0Var.g) {
                        arrayList = kl0Var.h;
                    }
                    kl0 kl0Var2 = (kl0) this.l0;
                    if (arrayList != null) {
                        kl0.f(gw6Var3, arrayList);
                    } else {
                        ArrayList arrayListE = kl0Var2.e();
                        if (arrayListE != null) {
                            kl0.f(gw6Var3, arrayListE);
                        }
                    }
                    r4 r4Var3 = new r4(cameraManager3, vk0Var2, (byte) 19);
                    this.k0 = null;
                    this.j0 = true;
                    if (x32.f(gw6Var3, r4Var3, this) == jm1Var19) {
                        return jm1Var19;
                    }
                } else {
                    if (!z23) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 21:
                jm1 jm1Var20 = jm1.X;
                boolean z24 = this.j0;
                if (z24) {
                    if (!z24) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zf0Var = (zf0) this.k0;
                    x32.R(obj);
                    objB = obj;
                    if (((Boolean) objB).booleanValue()) {
                        return dj9.a;
                    }
                    zf0Var.c();
                    Iterator it3 = ((bq0) this.l0).c.iterator();
                    it3.getClass();
                    while (it3.hasNext()) {
                        ky2 ky2Var = (ky2) it3.next();
                        ArrayList arrayListD = ky2Var.Y.d();
                        Object it4 = ((b65) ky2Var.j0.entrySet()).iterator();
                        if (((z55) it4).hasNext()) {
                            Map.Entry entry = (Map.Entry) ((x55) it4).next();
                            tn8 tn8Var = (tn8) entry.getKey();
                            int i4 = tn8Var.a;
                            ok3 ok3Var = (ok3) entry.getValue();
                            if (!arrayListD.isEmpty()) {
                                int size2 = arrayListD.size();
                                int i5 = 0;
                                int i6 = 0;
                                while (i5 < size2) {
                                    Object obj2 = arrayListD.get(i5);
                                    i5++;
                                    if (((ef7) obj2).a.contains(tn8Var) && (i6 = i6 + 1) < 0) {
                                        r55.k0();
                                        throw r7;
                                    }
                                }
                            }
                            ok3Var.getClass();
                            throw r7;
                        }
                    }
                    Iterator it5 = ((bq0) this.l0).c.iterator();
                    long j = 0;
                    while (true) {
                        if (it5.hasNext()) {
                            ky2 ky2Var2 = (ky2) it5.next();
                            ArrayList arrayListD2 = ky2Var2.Y.d();
                            int size3 = arrayListD2.size();
                            int i7 = 0;
                            long jB = 0;
                            while (i7 < size3) {
                                Object obj3 = arrayListD2.get(i7);
                                i7++;
                                for (tn8 tn8Var2 : ((ef7) obj3).a) {
                                    ir0 ir0VarD = ky2Var2.X.d(tn8Var2.a);
                                    if (ir0VarD == null) {
                                        rn8Var = null;
                                    } else {
                                        ArrayList arrayList4 = ir0VarD.b;
                                        if (!arrayList4.isEmpty()) {
                                            rn8Var = (rn8) i81.J0(arrayList4);
                                        }
                                    }
                                    if (rn8Var != null) {
                                        Size size4 = rn8Var.b;
                                        jB += w22.k(rn8Var.c, size4.getWidth(), size4.getHeight());
                                    }
                                }
                            }
                            if (ky2Var2.l0.a > 0) {
                                long j2 = ky2Var2.l0.a * 3;
                                if (ky2Var2.l0.a > 0) {
                                    ky2Var2.Z.getClass();
                                    jB = jB + j2 + (ky2Var2.l0.a * v62.B((int) (4611686018427387903L / r7), 2, ky2Var2.o0));
                                } else {
                                    qi0.p("Check failed.");
                                }
                            }
                            j += jB;
                        } else {
                            if (j > 0 && Long.MAX_VALUE - ((Number) ((bq0) this.l0).a.a.getValue()).longValue() < j) {
                                bq0 bq0Var = (bq0) this.l0;
                                if (Long.MAX_VALUE - ((Number) bq0Var.a.a.getValue()).longValue() < j && (size = bq0Var.c.size()) != 0) {
                                    ky2 ky2Var3 = (ky2) bq0Var.f.a;
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < size) {
                                            my myVar = bq0Var.e;
                                            myVar.getClass();
                                            ky2 ky2Var4 = (ky2) eh9.k0(bq0Var.c, my.b.getAndIncrement(myVar), size);
                                            if (ky2Var4 != null && ky2Var4 != ky2Var3) {
                                                my myVar2 = ky2Var4.m0;
                                                CopyOnWriteArrayList copyOnWriteArrayList = ky2Var4.k0;
                                                int size5 = copyOnWriteArrayList.size();
                                                if (size5 != 0) {
                                                    for (int i9 = 0; i9 < size5; i9++) {
                                                        if (eh9.k0(copyOnWriteArrayList, my.b.getAndIncrement(myVar2), size5) != null) {
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            }
                                            i8++;
                                        } else if (ky2Var3 != null && bq0Var.c.contains(ky2Var3)) {
                                            my myVar3 = ky2Var3.m0;
                                            CopyOnWriteArrayList copyOnWriteArrayList2 = ky2Var3.k0;
                                            int size6 = copyOnWriteArrayList2.size();
                                            if (size6 != 0) {
                                                for (int i10 = 0; i10 < size6; i10++) {
                                                    if (eh9.k0(copyOnWriteArrayList2, my.b.getAndIncrement(myVar3), size6) != null) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            z = true;
                            ek1Var = null;
                        }
                    }
                    return null;
                }
                x32.R(obj);
                hg0 hg0Var = ((bq0) this.l0).d;
                hg0Var.getClass();
                zf0Var = new zf0(hg0Var);
                this.k0 = zf0Var;
                this.j0 = z;
                objB = zf0Var.b(this);
                r7 = ek1Var;
                if (objB == jm1Var20) {
                    return jm1Var20;
                }
                if (((Boolean) objB).booleanValue()) {
                }
                break;
            case 22:
                fw6 fw6Var = (fw6) this.l0;
                g76 g76Var = (g76) this.k0;
                jm1 jm1Var21 = jm1.X;
                boolean z25 = this.j0;
                try {
                    if (!z25) {
                        x32.R(obj);
                        nt8 nt8Var = (nt8) g76Var.X;
                        sm3 sm3Var = (sm3) g76Var.Y;
                        ot8 ot8Var = (ot8) fw6Var.X.getValue();
                        if (ot8Var != null) {
                            lv9 lv9Var = ot8Var.a;
                            if (lv9Var.a != nt8Var.b.getWidth() || lv9Var.b != nt8Var.b.getHeight() || lv9Var.c != sm3Var) {
                                fw6Var.setValue(new ot8(new lv9(nt8Var.b.getWidth(), nt8Var.b.getHeight(), sm3Var, "CXSurfaceRequest-".concat(String.format("%x", Arrays.copyOf(new Object[]{Integer.valueOf(nt8Var.hashCode())}, 1))))));
                            }
                            ot8 ot8Var2 = (ot8) fw6Var.X.getValue();
                            hg0 hg0Var2 = ot8Var2 != null ? ot8Var2.b : null;
                            if (hg0Var2 == null) {
                                throw new IllegalStateException("Surface request channel should not be null");
                            }
                            this.k0 = null;
                            this.j0 = true;
                            if (hg0Var2.a(this, nt8Var) == jm1Var21) {
                                return jm1Var21;
                            }
                        }
                    } else {
                        if (!z25) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                } catch (a41 unused3) {
                }
                return dj9.a;
            case 23:
                fw6 fw6Var2 = (fw6) this.k0;
                jm1 jm1Var22 = jm1.X;
                boolean z26 = this.j0;
                if (!z26) {
                    x32.R(obj);
                    m6 m6VarO3 = m52.O(new za0((zq5) this.l0, z2 ? 1 : 0));
                    k0 k0Var = new k0((Object) fw6Var2, ek1Var, (byte) 22);
                    this.k0 = null;
                    this.j0 = true;
                    if (k02.p(m6VarO3, k0Var, this) == jm1Var22) {
                        return jm1Var22;
                    }
                } else {
                    if (!z26) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 24:
                gw6 gw6Var4 = (gw6) this.k0;
                jm1 jm1Var23 = jm1.X;
                boolean z27 = this.j0;
                if (!z27) {
                    x32.R(obj);
                    tv0 tv0Var = (tv0) this.l0;
                    this.k0 = null;
                    this.j0 = true;
                    if (tv0Var.e(gw6Var4, this) == jm1Var23) {
                        return jm1Var23;
                    }
                } else {
                    if (!z27) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 25:
                ks2 ks2Var = (ks2) this.k0;
                jm1 jm1Var24 = jm1.X;
                boolean z28 = this.j0;
                if (!z28) {
                    x32.R(obj);
                    wv0 wv0Var = (wv0) this.l0;
                    this.k0 = null;
                    this.j0 = true;
                    if (wv0Var.k(ks2Var, this) == jm1Var24) {
                        return jm1Var24;
                    }
                } else {
                    if (!z28) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 26:
                im1 im1Var2 = (im1) this.k0;
                jm1 jm1Var25 = jm1.X;
                boolean z29 = this.j0;
                if (z29 && !z29) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                while (r55.X(im1Var2)) {
                    vz0 vz0Var = vz0.a;
                    vz0.d = ((th6) this.l0).m();
                    this.k0 = im1Var2;
                    this.j0 = true;
                    if (s38.z0(500L, this) == jm1Var25) {
                        return jm1Var25;
                    }
                }
                return dj9.a;
            case 27:
                dj9 dj9Var3 = dj9.a;
                jm1 jm1Var26 = jm1.X;
                boolean z30 = this.j0;
                if (!z30) {
                    x32.R(obj);
                    xe xeVar = (xe) this.k0;
                    qo qoVar = (qo) this.l0;
                    this.j0 = true;
                    ca9 ca9Var = xeVar.X;
                    if ((ca9Var.j() != 0 || xe.p(((Number) xeVar.o0.f.getValue()).floatValue()) != xe.p(xeVar.m0)) && (ca9Var.j() != 1 || xe.p(((Number) xeVar.o0.f.getValue()).floatValue()) != xe.p(xeVar.n0))) {
                        ek1 ek1Var2 = null;
                        Object objG = r55.G(new pv((Object) fr5.Z, (Object) xeVar.p0, (Object) new ve(xeVar, ca9Var.j() == 0 ? xeVar.n(xeVar.m0) : xeVar.n(xeVar.n0), qoVar, ek1Var2, (byte) 0), ek1Var2, (byte) 5), this);
                        if (objG != jm1Var26) {
                            objG = dj9Var3;
                        }
                        if (objG == jm1Var26) {
                            return jm1Var26;
                        }
                    }
                } else {
                    if (!z30) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9Var3;
            case 28:
                return s(obj);
            default:
                dj9 dj9Var4 = dj9.a;
                af1 af1Var = (af1) this.k0;
                jm1 jm1Var27 = jm1.X;
                boolean z31 = this.j0;
                if (!z31) {
                    x32.R(obj);
                    xe3 xe3Var = af1Var.f;
                    this.j0 = true;
                    Object objB2 = xe3Var.b(0.0f - xe3Var.b, this);
                    if (objB2 != jm1Var27) {
                        objB2 = dj9Var4;
                    }
                    if (objB2 == jm1Var27) {
                        return jm1Var27;
                    }
                } else {
                    if (!z31) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                af1Var.c.a.setValue(Boolean.FALSE);
                ((Runnable) this.l0).run();
                return dj9Var4;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k0(Object obj, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k0(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.l0 = obj2;
    }
}
