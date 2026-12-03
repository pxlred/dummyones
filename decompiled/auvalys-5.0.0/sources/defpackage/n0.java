package defpackage;

import com.auvalys.music.playback.PlaybackService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n0 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public long k0;
    public Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(c86 c86Var, th6 th6Var, long j, pj8 pj8Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 3;
        this.l0 = c86Var;
        this.m0 = th6Var;
        this.k0 = j;
        this.n0 = pj8Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((n0) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.n0;
        Object obj3 = this.m0;
        switch (b) {
            case 0:
                return new n0(obj3, this.k0, (aq5) obj2, ek1Var, (byte) 0);
            case 1:
                return new n0((ca4) obj3, (hq2) obj2, this.k0, ek1Var);
            case 2:
                n0 n0Var = new n0((PlaybackService) obj3, (fc5) obj2, ek1Var);
                n0Var.l0 = obj;
                return n0Var;
            case 3:
                return new n0((c86) this.l0, (th6) obj3, this.k0, (pj8) obj2, ek1Var);
            case 4:
                return new n0((a49) this.l0, this.k0, (e49) obj3, (z39) obj2, ek1Var);
            default:
                return new n0(obj3, this.k0, (aq5) obj2, ek1Var, (byte) 5);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x0227, code lost:
    
        if (defpackage.um.b(r0, r1, r2, null, r10, r13, 4) != r9) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x028d, code lost:
    
        if (r0.a(r1, r13) != r6) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
    
        if (r0.a(r8, r13) == r7) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ad, code lost:
    
        if (r1.a(r2, r13) == r0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0116, code lost:
    
        if (defpackage.y12.V(r1, r9, r13) == r8) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01a5, code lost:
    
        if (r2.f(r1, r0, r13) == r6) goto L91;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0122  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x00fd -> B:65:0x011a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0116 -> B:65:0x011a). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        hv6 hv6Var;
        hq2 hq2Var;
        long jCurrentTimeMillis;
        Object objX0;
        zq5 zq5Var;
        gv6 gv6Var;
        gv6 gv6Var2;
        int i = 2;
        ek1 ek1Var = null;
        switch (this.i0) {
            case 0:
                aq5 aq5Var = (aq5) this.n0;
                jm1 jm1Var = jm1.X;
                byte b = this.j0;
                if (b == 0) {
                    x32.R(obj);
                    t14 t14Var = (t14) this.m0;
                    this.j0 = (byte) 1;
                    if (t14Var.x0(this) != jm1Var) {
                    }
                    break;
                } else if (b == 1) {
                    x32.R(obj);
                } else if (b == 2) {
                    hv6Var = (hv6) this.l0;
                    x32.R(obj);
                    this.l0 = null;
                    this.j0 = (byte) 3;
                    break;
                } else if (b != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                gv6 gv6Var3 = new gv6(this.k0);
                hv6 hv6Var2 = new hv6(gv6Var3);
                this.l0 = hv6Var2;
                this.j0 = (byte) 2;
                if (aq5Var.a(gv6Var3, this) != jm1Var) {
                    hv6Var = hv6Var2;
                    this.l0 = null;
                    this.j0 = (byte) 3;
                }
            case 1:
                long j = this.k0;
                ca4 ca4Var = (ca4) this.m0;
                um umVar = ca4Var.p;
                jm1 jm1Var2 = jm1.X;
                byte b2 = this.j0;
                if (b2 == 0) {
                    x32.R(obj);
                    boolean zF = umVar.f();
                    hq2 hq2Var2 = (hq2) this.n0;
                    if (zF) {
                        hq2Var2 = hq2Var2 instanceof li8 ? (li8) hq2Var2 : da4.a;
                    }
                    hq2Var = hq2Var2;
                    if (umVar.f()) {
                        hq2 hq2Var3 = hq2Var;
                        long jC = ms3.c(((ms3) umVar.e()).a, j);
                        ms3 ms3Var = new ms3(jC);
                        s60 s60Var = new s60((byte) 4, jC, ca4Var);
                        this.l0 = null;
                        this.j0 = (byte) 2;
                        break;
                    } else {
                        ms3 ms3Var2 = new ms3(j);
                        this.l0 = hq2Var;
                        this.j0 = (byte) 1;
                        if (umVar.g(this, ms3Var2) == jm1Var2) {
                        }
                    }
                    break;
                } else if (b2 == 1) {
                    hq2Var = (hq2) this.l0;
                    x32.R(obj);
                } else if (b2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    ca4Var.h.setValue(Boolean.FALSE);
                    ca4Var.g = false;
                    break;
                }
                ca4Var.c.a();
                hq2 hq2Var32 = hq2Var;
                long jC2 = ms3.c(((ms3) umVar.e()).a, j);
                ms3 ms3Var3 = new ms3(jC2);
                s60 s60Var2 = new s60((byte) 4, jC2, ca4Var);
                this.l0 = null;
                this.j0 = (byte) 2;
            case 2:
                im1 im1Var = (im1) this.l0;
                jm1 jm1Var3 = jm1.X;
                byte b3 = this.j0;
                if (b3 == 0) {
                    x32.R(obj);
                    jCurrentTimeMillis = System.currentTimeMillis();
                    px1 px1Var = w32.a;
                    mw1 mw1Var = mw1.Z;
                    sg6 sg6Var = new sg6((PlaybackService) this.m0, (fc5) this.n0, jCurrentTimeMillis, null);
                    this.l0 = im1Var;
                    this.k0 = jCurrentTimeMillis;
                    this.j0 = (byte) 1;
                    objX0 = rr5.x0(mw1Var, sg6Var, this);
                    if (objX0 != jm1Var3) {
                    }
                    break;
                } else if (b3 == 1) {
                    long j2 = this.k0;
                    x32.R(obj);
                    jCurrentTimeMillis = j2;
                    objX0 = obj;
                } else if (b3 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                boolean zBooleanValue = ((Boolean) objX0).booleanValue();
                PlaybackService playbackService = (PlaybackService) this.m0;
                playbackService.K0 = zBooleanValue;
                PlaybackService.y(playbackService, 1);
                if (!n72.H((fc5) this.n0)) {
                    fc5 fc5Var = (fc5) this.n0;
                    v2a v2aVar = sd0.s;
                    if (v2aVar == null || !v2aVar.d()) {
                        v2aVar = null;
                    }
                    if (v2aVar != null) {
                        String str = fc5Var.a;
                        str.getClass();
                        this.l0 = null;
                        this.k0 = jCurrentTimeMillis;
                        this.j0 = (byte) 2;
                        break;
                    }
                }
                break;
            case 3:
                pj8 pj8Var = (pj8) this.n0;
                c86 c86Var = (c86) this.l0;
                th6 th6Var = (th6) this.m0;
                jm1 jm1Var4 = jm1.X;
                byte b4 = this.j0;
                if (b4 != 0) {
                    if (b4 == 1) {
                        x32.R(obj);
                        if (pj8Var != null && ((Boolean) pj8Var.getValue()).booleanValue()) {
                            m6 m6VarO = m52.O(new hq(pj8Var, (byte) 5));
                            b7 b7Var = new b7(i, ek1Var, (byte) 24);
                            this.j0 = (byte) 2;
                            break;
                        }
                    } else if (b4 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        x32.R(obj);
                    }
                    c86Var.i(th6Var.m());
                    if (th6Var.e()) {
                        long j3 = this.k0;
                        this.j0 = (byte) 1;
                        if (s38.z0(j3, this) != jm1Var4) {
                            if (pj8Var != null && ((Boolean) pj8Var.getValue()).booleanValue()) {
                            }
                            c86Var.i(th6Var.m());
                            if (th6Var.e()) {
                                break;
                            }
                        }
                        break;
                    }
                } else {
                    x32.R(obj);
                    c86Var.i(th6Var.m());
                    if (th6Var.e()) {
                    }
                }
                break;
            case 4:
                jm1 jm1Var5 = jm1.X;
                byte b5 = this.j0;
                if (b5 == 0) {
                    x32.R(obj);
                    v13 v13Var = ((a49) this.l0).u0;
                    if (v13Var != null) {
                        dy5 dy5Var = new dy5(this.k0);
                        this.j0 = (byte) 1;
                        if (v13Var.l(dy5Var, this) != jm1Var5) {
                        }
                        break;
                    }
                } else if (b5 == 1) {
                    x32.R(obj);
                } else if (b5 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                e49 e49Var = (e49) this.m0;
                z39 z39Var = (z39) this.n0;
                this.j0 = (byte) 2;
                break;
            default:
                aq5 aq5Var2 = (aq5) this.n0;
                zq5 zq5Var2 = (zq5) this.m0;
                jm1 jm1Var6 = jm1.X;
                byte b6 = this.j0;
                if (b6 == 0) {
                    x32.R(obj);
                    gv6 gv6Var4 = (gv6) zq5Var2.getValue();
                    if (gv6Var4 != null) {
                        fv6 fv6Var = new fv6(gv6Var4);
                        if (aq5Var2 != null) {
                            this.l0 = zq5Var2;
                            this.j0 = (byte) 1;
                            break;
                        }
                        zq5Var = zq5Var2;
                    } else {
                        gv6Var = new gv6(this.k0);
                        if (aq5Var2 != null) {
                            this.l0 = gv6Var;
                            this.j0 = (byte) 2;
                            if (aq5Var2.a(gv6Var, this) != jm1Var6) {
                                gv6Var2 = gv6Var;
                                gv6Var = gv6Var2;
                            }
                        }
                        zq5Var2.setValue(gv6Var);
                    }
                    break;
                } else if (b6 == 1) {
                    zq5Var = (zq5) this.l0;
                    x32.R(obj);
                } else if (b6 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    gv6Var2 = (gv6) this.l0;
                    x32.R(obj);
                    gv6Var = gv6Var2;
                    zq5Var2.setValue(gv6Var);
                    break;
                }
                zq5Var.setValue(null);
                gv6Var = new gv6(this.k0);
                if (aq5Var2 != null) {
                }
                zq5Var2.setValue(gv6Var);
        }
        return dj9.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(ca4 ca4Var, hq2 hq2Var, long j, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 1;
        this.m0 = ca4Var;
        this.n0 = hq2Var;
        this.k0 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(a49 a49Var, long j, e49 e49Var, z39 z39Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 4;
        this.l0 = a49Var;
        this.k0 = j;
        this.m0 = e49Var;
        this.n0 = z39Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(PlaybackService playbackService, fc5 fc5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 2;
        this.m0 = playbackService;
        this.n0 = fc5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n0(Object obj, long j, aq5 aq5Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.m0 = obj;
        this.k0 = j;
        this.n0 = aq5Var;
    }
}
