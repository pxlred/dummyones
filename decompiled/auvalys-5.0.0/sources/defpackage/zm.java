package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.view.TextureView;
import android.view.View;
import java.io.File;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zm extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public boolean j0;
    public final /* synthetic */ boolean k0;
    public final /* synthetic */ boolean l0;
    public /* synthetic */ Object m0;
    public final /* synthetic */ Serializable n0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm(boolean z, b31 b31Var, boolean z2, File file, TextureView textureView, boolean z3, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = z;
        this.m0 = b31Var;
        this.k0 = z2;
        this.n0 = file;
        this.o0 = textureView;
        this.l0 = z3;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((zm) o(ek1Var, im1Var)).q(dj9Var);
                return dj9Var;
            default:
                return ((zm) o(ek1Var, im1Var)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.o0;
        Object obj3 = this.n0;
        switch (b) {
            case 0:
                boolean z = this.l0;
                return new zm(this.j0, (b31) this.m0, this.k0, (File) obj3, (TextureView) obj2, z, ek1Var);
            default:
                zm zmVar = new zm(this.k0, (boolean[]) obj3, this.l0, (List) obj2, ek1Var);
                zmVar.m0 = obj;
                return zmVar;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        bc5 bc5Var;
        byte b = this.i0;
        Object obj2 = this.o0;
        boolean z = this.l0;
        Object obj3 = this.n0;
        boolean z2 = this.k0;
        boolean z3 = true;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                final b31 b31Var = (b31) this.m0;
                x32.R(obj);
                if (this.j0) {
                    y21 y21Var = b31Var.m;
                    y21 y21Var2 = b31Var.l;
                    Handler handler = b31Var.b;
                    el2 el2Var = b31Var.c;
                    if (el2Var != null) {
                        el2Var.V(false);
                        handler.removeCallbacks(y21Var2);
                        handler.removeCallbacks(y21Var);
                        handler.postDelayed(y21Var2, 8000L);
                        handler.postDelayed(y21Var, 90000L);
                    }
                } else if (z2) {
                    File file = (File) obj3;
                    TextureView textureView = (TextureView) obj2;
                    b31Var.getClass();
                    Handler handler2 = b31Var.b;
                    handler2.removeCallbacks(b31Var.l);
                    handler2.removeCallbacks(b31Var.m);
                    el2 el2Var2 = b31Var.c;
                    if (el2Var2 == null) {
                        HashMap map = new HashMap();
                        map.put(wh6.c.a, 144179200);
                        vw1.k(250, 0, "bufferForPlaybackMs", "0");
                        vw1.k(500, 0, "bufferForPlaybackAfterRebufferMs", "0");
                        vw1.k(1000, 250, "minBufferMs", "bufferForPlaybackMs");
                        vw1.k(1000, 500, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                        vw1.k(4000, 1000, "maxBufferMs", "minBufferMs");
                        vw1 vw1Var = new vw1(new h21((byte) 2), 1000, 1000, 4000, 4000, 250, 250, 500, 500, -1, false, map);
                        ik2 ik2Var = new ik2(b31Var.a.getApplicationContext());
                        ik2Var.b(vw1Var);
                        el2 el2VarA = ik2Var.a();
                        el2VarA.f(0.0f);
                        el2VarA.n0(1);
                        oy1 oy1Var = (oy1) el2VarA.C0();
                        oy1Var.getClass();
                        ny1 ny1Var = new ny1(oy1Var);
                        ny1Var.f(1);
                        el2VarA.N(new oy1(ny1Var));
                        el2VarA.B1();
                        el2VarA.X = true;
                        el2VarA.o1(2, 4, 1);
                        el2VarA.m.a(b31Var.n);
                        b31Var.c = el2VarA;
                        el2Var2 = el2VarA;
                    }
                    if (!tt3.o0(b31Var.d, file)) {
                        b31Var.d = file;
                        b31Var.k = false;
                        b31Var.e = 0L;
                        b31Var.h = it9.d;
                        Uri uriFromFile = Uri.fromFile(file);
                        fc5 fc5Var = fc5.g;
                        ub5 ub5Var = new ub5();
                        xb5 xb5Var = new xb5();
                        List list = Collections.EMPTY_LIST;
                        xt2 xt2Var = fm3.Y;
                        jd7 jd7Var = jd7.i0;
                        zb5 zb5Var = new zb5();
                        cc5 cc5Var = cc5.d;
                        if (((Uri) xb5Var.e) != null && ((UUID) xb5Var.d) == null) {
                            z3 = false;
                        }
                        w02.L(z3);
                        if (uriFromFile != null) {
                            bc5Var = new bc5(uriFromFile, null, ((UUID) xb5Var.d) != null ? new yb5(xb5Var) : null, null, list, null, jd7Var, -9223372036854775807L);
                        } else {
                            bc5Var = null;
                        }
                        el2Var2.q0(new fc5("", new wb5(ub5Var), bc5Var, new ac5(zb5Var), wc5.L, cc5Var));
                        el2Var2.c();
                    } else if (el2Var2.i() == 1) {
                        el2Var2.c();
                        el2Var2.m1(b31Var.e);
                    }
                    TextureView textureView2 = b31Var.f;
                    if (textureView2 != textureView) {
                        if (textureView2 != null) {
                            el2Var2.B1();
                            if (textureView2 == el2Var2.W) {
                                el2Var2.B1();
                                el2Var2.k1();
                                el2Var2.u1(null);
                                el2Var2.h1(0, 0);
                            }
                        }
                        b31Var.f = textureView;
                        el2Var2.v1(textureView);
                        if (b31Var.g.put(textureView, Boolean.TRUE) == null) {
                            textureView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: z21
                                @Override // android.view.View.OnLayoutChangeListener
                                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                    view.getClass();
                                    b31Var.a((TextureView) view);
                                }
                            });
                        }
                    }
                    b31Var.a(textureView);
                    el2 el2Var3 = b31Var.c;
                    if (el2Var3 != null) {
                        el2Var3.V(z);
                    }
                } else {
                    el2 el2Var4 = b31Var.c;
                    if (el2Var4 != null) {
                        el2Var4.V(false);
                    }
                }
                return dj9Var;
            default:
                im1 im1Var = (im1) this.m0;
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    boolean[] zArr = (boolean[]) obj3;
                    if (z2) {
                        zArr[0] = true;
                        return dj9Var;
                    }
                    boolean z5 = zArr[0];
                    zArr[0] = false;
                    if (!z) {
                        return dj9Var;
                    }
                    if (!z5) {
                        this.m0 = im1Var;
                        this.j0 = true;
                        Object objZ0 = s38.z0(300L, this);
                        jm1 jm1Var = jm1.X;
                        if (objZ0 == jm1Var) {
                            return jm1Var;
                        }
                    }
                } else {
                    if (!z4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                Iterator it = ((List) obj2).iterator();
                while (it.hasNext()) {
                    rr5.Y(im1Var, null, null, new ms0((um) it.next(), ek1Var, (byte) 3), 3);
                }
                return dj9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public zm(boolean z, boolean[] zArr, boolean z2, List list, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = z;
        this.n0 = zArr;
        this.l0 = z2;
        this.o0 = list;
    }
}
