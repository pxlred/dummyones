package defpackage;

import com.auvalys.music.playback.PlaybackService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lg6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ aj0 k0;
    public final /* synthetic */ PlaybackService l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lg6(aj0 aj0Var, PlaybackService playbackService, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = aj0Var;
        this.l0 = playbackService;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((lg6) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        PlaybackService playbackService = this.l0;
        aj0 aj0Var = this.k0;
        switch (b) {
            case 0:
                return new lg6(aj0Var, playbackService, ek1Var, (byte) 0);
            case 1:
                return new lg6(aj0Var, playbackService, ek1Var, (byte) 1);
            case 2:
                return new lg6(aj0Var, playbackService, ek1Var, (byte) 2);
            case 3:
                return new lg6(aj0Var, playbackService, ek1Var, (byte) 3);
            default:
                return new lg6(aj0Var, playbackService, ek1Var, (byte) 4);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        byte b2 = 2;
        PlaybackService playbackService = this.l0;
        jm1 jm1Var = jm1.X;
        aj0 aj0Var = this.k0;
        dj9 dj9Var = dj9.a;
        byte b3 = 3;
        byte b4 = 1;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    m6 m6Var = new m6((js2[]) i81.s1(r55.Z(aj0Var.q0(xd8.a), aj0Var.q0(xd8.b), aj0Var.q0(xd8.c))).toArray(new js2[0]), (byte) 7);
                    ig6 ig6Var = new ig6(playbackService, (byte) 0);
                    this.j0 = true;
                    Object objA = m6Var.a(new dk0(new yc7(), ig6Var, (byte) 3), this);
                    if (objA != jm1Var) {
                        objA = dj9Var;
                    }
                    if (objA == jm1Var) {
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    js2 js2VarQ0 = aj0Var.q0(xd8.g);
                    ig6 ig6Var2 = new ig6(playbackService, b4);
                    this.j0 = true;
                    if (js2VarQ0.a(ig6Var2, this) == jm1Var) {
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
            case 2:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    js2 js2VarQ02 = aj0Var.q0(dg6.I);
                    ig6 ig6Var3 = new ig6(playbackService, b2);
                    this.j0 = true;
                    Object objA2 = js2VarQ02.a(new dk0(new yc7(), ig6Var3, (byte) 3), this);
                    if (objA2 != jm1Var) {
                        objA2 = dj9Var;
                    }
                    if (objA2 == jm1Var) {
                    }
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
            case 3:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    js2 js2VarQ03 = aj0Var.q0(dg6.J);
                    ig6 ig6Var4 = new ig6(playbackService, b3);
                    this.j0 = true;
                    Object objA3 = js2VarQ03.a(new dk0(new yc7(), ig6Var4, (byte) 3), this);
                    if (objA3 != jm1Var) {
                        objA3 = dj9Var;
                    }
                    if (objA3 == jm1Var) {
                    }
                } else if (!z4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
            default:
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    kt2 kt2VarP = w22.p(aj0Var.q0(dg6.K), aj0Var.q0(dg6.L), aj0Var.q0(dg6.M), new rg4(4, null, (byte) 3));
                    dk0 dk0Var = new dk0(playbackService, aj0Var, (byte) 14);
                    this.j0 = true;
                    Object objA4 = kt2VarP.a(new dk0(new yc7(), dk0Var, (byte) 3), this);
                    if (objA4 != jm1Var) {
                        objA4 = dj9Var;
                    }
                    if (objA4 == jm1Var) {
                    }
                } else if (!z5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
        }
        return dj9Var;
    }
}
