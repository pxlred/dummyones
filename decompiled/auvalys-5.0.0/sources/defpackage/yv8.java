package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yv8 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ bq k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yv8(bq bqVar, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = bqVar;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        bq bqVar = this.k0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new yv8(bqVar, ek1Var, (byte) 0).q(dj9Var);
            case 1:
                return new yv8(bqVar, ek1Var, (byte) 1).q(dj9Var);
            case 2:
                return new yv8(bqVar, ek1Var, (byte) 2).q(dj9Var);
            case 3:
                return new yv8(bqVar, ek1Var, (byte) 3).q(dj9Var);
            case 4:
                return new yv8(bqVar, ek1Var, (byte) 4).q(dj9Var);
            case 5:
                return new yv8(bqVar, ek1Var, (byte) 5).q(dj9Var);
            case 6:
                return new yv8(bqVar, ek1Var, (byte) 6).q(dj9Var);
            case 7:
                return new yv8(bqVar, ek1Var, (byte) 7).q(dj9Var);
            case 8:
                return new yv8(bqVar, ek1Var, (byte) 8).q(dj9Var);
            case 9:
                return new yv8(bqVar, ek1Var, (byte) 9).q(dj9Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new yv8(bqVar, ek1Var, (byte) 10).q(dj9Var);
            case DictionaryEntry.READING /* 11 */:
                return new yv8(bqVar, ek1Var, (byte) 11).q(dj9Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new yv8(bqVar, ek1Var, (byte) 12).q(dj9Var);
            case 13:
                return new yv8(bqVar, ek1Var, (byte) 13).q(dj9Var);
            case 14:
                return new yv8(bqVar, ek1Var, (byte) 14).q(dj9Var);
            case 15:
                return new yv8(bqVar, ek1Var, (byte) 15).q(dj9Var);
            case 16:
                return new yv8(bqVar, ek1Var, (byte) 16).q(dj9Var);
            default:
                return new yv8(bqVar, ek1Var, (byte) 17).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws v4a {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        rw8 rw8Var = rw8.a;
        bq bqVar = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (z) {
                    if (z) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                aj0 aj0Var = bqVar.f;
                this.j0 = true;
                Object objP0 = aj0Var.P0(be4.SUBSCRIPTIONS, 100, this);
                return objP0 == jm1Var ? jm1Var : objP0;
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    this.j0 = true;
                    Object objA = uv8.a(bqVar, "SE", 100, this);
                    return objA == jm1Var ? jm1Var : objA;
                }
                if (z2) {
                    x32.R(obj);
                    return obj;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    this.j0 = true;
                    return rw8Var.f(bqVar, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z3) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    this.j0 = true;
                    return rw8Var.e(bqVar, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z4) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    this.j0 = true;
                    return rw8Var.m(bqVar, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z5) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    this.j0 = true;
                    return rw8Var.j(bqVar, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z6) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                boolean z7 = this.j0;
                if (!z7) {
                    x32.R(obj);
                    this.j0 = true;
                    return rw8Var.l(bqVar, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z7) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 7:
                boolean z8 = this.j0;
                if (!z8) {
                    x32.R(obj);
                    this.j0 = true;
                    return rw8Var.a(bqVar, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z8) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 8:
                boolean z9 = this.j0;
                if (!z9) {
                    x32.R(obj);
                    this.j0 = true;
                    return rw8Var.i(bqVar, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z9) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                boolean z10 = this.j0;
                if (!z10) {
                    x32.R(obj);
                    this.j0 = true;
                    return rw8Var.c(bqVar, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z10) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case DictionaryEntry.BASE_FORM /* 10 */:
                boolean z11 = this.j0;
                if (!z11) {
                    x32.R(obj);
                    aj0 aj0Var2 = bqVar.f;
                    this.j0 = true;
                    obj = aj0Var2.P0(be4.SONGS, 100, this);
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z11) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                x2a x2aVar = (x2a) obj;
                if (x2aVar.a.isEmpty()) {
                    throw new v4a(0, "library songs answered empty");
                }
                return x2aVar;
            case DictionaryEntry.READING /* 11 */:
                boolean z12 = this.j0;
                if (!z12) {
                    x32.R(obj);
                    this.j0 = true;
                    Object objA2 = uv8.a(bqVar, "LM", 100, this);
                    return objA2 == jm1Var ? jm1Var : objA2;
                }
                if (z12) {
                    x32.R(obj);
                    return obj;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                boolean z13 = this.j0;
                if (!z13) {
                    x32.R(obj);
                    aj0 aj0Var3 = bqVar.f;
                    this.j0 = true;
                    obj = aj0Var3.P0(be4.PLAYLISTS, 100, this);
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z13) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                x2a x2aVar2 = (x2a) obj;
                if (x2aVar2.a.isEmpty()) {
                    throw new v4a(0, "playlists answered empty");
                }
                return x2aVar2;
            case 13:
                boolean z14 = this.j0;
                if (z14) {
                    if (z14) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                aj0 aj0Var4 = bqVar.f;
                this.j0 = true;
                Object objP02 = aj0Var4.P0(be4.PODCAST_CHANNELS, 100, this);
                return objP02 == jm1Var ? jm1Var : objP02;
            case 14:
                boolean z15 = this.j0;
                if (z15) {
                    if (z15) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                aj0 aj0Var5 = bqVar.f;
                this.j0 = true;
                Object objP03 = aj0Var5.P0(be4.PODCASTS, 100, this);
                return objP03 == jm1Var ? jm1Var : objP03;
            case 15:
                boolean z16 = this.j0;
                if (z16) {
                    if (z16) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                aj0 aj0Var6 = bqVar.f;
                this.j0 = true;
                Object objP04 = aj0Var6.P0(be4.ALBUMS, 100, this);
                return objP04 == jm1Var ? jm1Var : objP04;
            case 16:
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
                aj0 aj0Var7 = bqVar.f;
                this.j0 = true;
                Object objP05 = aj0Var7.P0(be4.UPLOADED_ALBUMS, 100, this);
                return objP05 == jm1Var ? jm1Var : objP05;
            default:
                boolean z18 = this.j0;
                if (z18) {
                    if (z18) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                aj0 aj0Var8 = bqVar.f;
                this.j0 = true;
                Object objP06 = aj0Var8.P0(be4.UPLOADED_SONGS, 100, this);
                return objP06 == jm1Var ? jm1Var : objP06;
        }
    }
}
