package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.playback.PlaybackService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dk0 implements ks2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ dk0(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(int i, ek1 ek1Var) {
        ij8 ij8Var;
        if (ek1Var instanceof ij8) {
            ij8Var = (ij8) ek1Var;
            int i2 = ij8Var.j0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ij8Var.j0 = i2 - Integer.MIN_VALUE;
            } else {
                ij8Var = new ij8(this, ek1Var);
            }
        }
        Object obj = ij8Var.h0;
        int i3 = ij8Var.j0;
        dj9 dj9Var = dj9.a;
        if (i3 != 0) {
            if (i3 == 1) {
                x32.R(obj);
                return dj9Var;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        if (i > 0) {
            vc7 vc7Var = (vc7) this.Y;
            if (!vc7Var.X) {
                vc7Var.X = true;
                ks2 ks2Var = (ks2) this.Z;
                ij8Var.j0 = 1;
                Object objH = ks2Var.h(v28.X, ij8Var);
                jm1 jm1Var = jm1.X;
                if (objH == jm1Var) {
                    return jm1Var;
                }
            }
        }
        return dj9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(boolean z, ek1 ek1Var) {
        xd3 xd3Var;
        vc7 vc7Var = (vc7) this.Y;
        if (ek1Var instanceof xd3) {
            xd3Var = (xd3) ek1Var;
            int i = xd3Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                xd3Var.k0 = i - Integer.MIN_VALUE;
            } else {
                xd3Var = new xd3(this, ek1Var);
            }
        }
        Object obj = xd3Var.i0;
        int i2 = xd3Var.k0;
        ek1 ek1Var2 = null;
        if (i2 == 0) {
            x32.R(obj);
            if (!vc7Var.X && z) {
                px1 px1Var = w32.a;
                q83 q83Var = q55.a;
                wd3 wd3Var = new wd3((bq) this.Z, ek1Var2, (byte) 0);
                xd3Var.h0 = z;
                xd3Var.k0 = 1;
                Object objX0 = rr5.x0(q83Var, wd3Var, xd3Var);
                jm1 jm1Var = jm1.X;
                if (objX0 == jm1Var) {
                    return jm1Var;
                }
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = xd3Var.h0;
            x32.R(obj);
        }
        vc7Var.X = z;
        return dj9.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:221:0x0423, code lost:
    
        if (r0.h(r1, r3) == r4) goto L222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x04de, code lost:
    
        if (r0.h(r1, r3) == r4) goto L265;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0100  */
    @Override // defpackage.ks2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Object obj, ek1 ek1Var) {
        ys2 ys2Var;
        bt2 bt2Var;
        et2 et2Var;
        jt2 jt2Var;
        ks2 ks2Var;
        Object objF;
        a35 a35Var;
        String str;
        wu6 wu6Var;
        Boolean bool;
        Object obj2 = obj;
        byte b = 3;
        byte b2 = 0;
        z = false;
        boolean z = false;
        int i = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        switch (this.X) {
            case 0:
                String str2 = ((vo0) obj2).a;
                dj9 dj9Var = dj9.a;
                if (tt3.o0(str2, (String) this.Y)) {
                    Log.d("CXCP", vo0.b(str2).concat(" has become available! Notifying listeners..."));
                    Iterator it = ((gk0) this.Z).Y.iterator();
                    it.getClass();
                    while (it.hasNext()) {
                        ((ed1) it.next()).X(dj9Var);
                    }
                }
                return dj9Var;
            case 1:
                qq0 qq0Var = (qq0) obj2;
                if (qq0Var instanceof vq0) {
                    nu0 nu0Var = (nu0) ((ad7) this.Y).X;
                    yn0 yn0Var = ((vq0) qq0Var).a;
                    synchronized (nu0Var.k) {
                        ju0 ju0Var = nu0Var.u;
                        if (ju0Var != ju0.h0 && ju0Var != ju0.i0) {
                            nu0Var.q = yn0Var;
                            rr5.Y(nu0Var.i, null, null, new ku0(nu0Var, z2 ? 1 : 0, b2), 3);
                        }
                    }
                } else if (qq0Var instanceof uq0) {
                    ((nu0) ((ad7) this.Y).X).n();
                } else if (qq0Var instanceof tq0) {
                    ((nu0) ((ad7) this.Y).X).n();
                    nk0 nk0Var = (nk0) this.Z;
                    tq0 tq0Var = (tq0) qq0Var;
                    synchronized (nk0Var.r) {
                        try {
                            if (!nk0Var.c()) {
                                ao0 ao0Var = tq0Var.i;
                                if (ao0Var != null) {
                                    nk0Var.v = ao0Var;
                                    int i2 = ao0Var.a;
                                    if (i2 == 6 || i2 == 1 || i2 == 2) {
                                        nk0Var.t = tn0.N;
                                        Log.d("CXCP", nk0Var + " is disconnected");
                                    } else {
                                        nk0Var.t = tn0.O;
                                        Log.d("CXCP", nk0Var + " encountered error: " + ao0.a(i2));
                                    }
                                } else {
                                    nk0Var.t = tn0.Q;
                                }
                                nk0Var.m.l();
                                nk0Var.g();
                            }
                        } finally {
                        }
                    }
                }
                return dj9.a;
            case 2:
                g76 g76Var = (g76) obj2;
                sm3 sm3Var = (sm3) g76Var.X;
                d40 d40Var = (d40) g76Var.Y;
                fw6 fw6Var = (fw6) this.Y;
                nt8 nt8Var = (nt8) this.Z;
                int i3 = d40Var.b;
                boolean z5 = d40Var.f;
                Rect rect = d40Var.a;
                fw6Var.setValue(new vu9(nt8Var, sm3Var, new sd9(i3, z5, rect.left, rect.top, rect.right, rect.bottom, !d40Var.d ? 1 : 0)));
                return dj9.a;
            case 3:
                dj9 dj9Var2 = dj9.a;
                if (ek1Var instanceof ys2) {
                    ys2Var = (ys2) ek1Var;
                    int i4 = ys2Var.j0;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        ys2Var.j0 = i4 - Integer.MIN_VALUE;
                    } else {
                        ys2Var = new ys2(this, ek1Var);
                    }
                }
                Object obj3 = ys2Var.h0;
                jm1 jm1Var = jm1.X;
                int i5 = ys2Var.j0;
                if (i5 == 0) {
                    x32.R(obj3);
                    yc7 yc7Var = (yc7) this.Y;
                    int i6 = yc7Var.X;
                    if (i6 >= 1) {
                        ks2 ks2Var2 = (ks2) this.Z;
                        ys2Var.j0 = 1;
                        if (ks2Var2.h(obj2, ys2Var) == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        yc7Var.X = i6 + 1;
                    }
                } else {
                    if (i5 != 1) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj3);
                }
                return dj9Var2;
            case 4:
                if (ek1Var instanceof bt2) {
                    bt2Var = (bt2) ek1Var;
                    int i7 = bt2Var.i0;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        bt2Var.i0 = i7 - Integer.MIN_VALUE;
                    } else {
                        bt2Var = new bt2(this, ek1Var);
                    }
                }
                Object objL = bt2Var.h0;
                jm1 jm1Var2 = jm1.X;
                int i8 = bt2Var.i0;
                if (i8 == 0) {
                    x32.R(objL);
                    v13 v13Var = (v13) this.Y;
                    bt2Var.k0 = obj2;
                    bt2Var.l0 = 0;
                    bt2Var.i0 = 1;
                    objL = v13Var.l(obj2, bt2Var);
                    if (objL != jm1Var2) {
                    }
                    return jm1Var2;
                }
                if (i8 != 1) {
                    if (i8 == 2) {
                        x32.R(objL);
                        return dj9.a;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i9 = bt2Var.l0;
                obj2 = bt2Var.k0;
                x32.R(objL);
                b2 = i9;
                if (!((Boolean) objL).booleanValue()) {
                    throw new g(this);
                }
                ks2 ks2Var3 = (ks2) this.Z;
                bt2Var.k0 = null;
                bt2Var.l0 = b2;
                bt2Var.i0 = 2;
                break;
            case 5:
                if (ek1Var instanceof et2) {
                    et2Var = (et2) ek1Var;
                    int i10 = et2Var.i0;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        et2Var.i0 = i10 - Integer.MIN_VALUE;
                    } else {
                        et2Var = new et2(this, ek1Var);
                    }
                }
                Object objL2 = et2Var.h0;
                jm1 jm1Var3 = jm1.X;
                int i11 = et2Var.i0;
                if (i11 == 0) {
                    x32.R(objL2);
                    v13 v13Var2 = (v13) this.Y;
                    et2Var.k0 = obj2;
                    et2Var.i0 = 1;
                    objL2 = v13Var2.l(obj2, et2Var);
                    if (objL2 == jm1Var3) {
                        return jm1Var3;
                    }
                } else {
                    if (i11 != 1) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = et2Var.k0;
                    x32.R(objL2);
                }
                if (!((Boolean) objL2).booleanValue()) {
                    return dj9.a;
                }
                ((ad7) this.Z).X = obj2;
                throw new g(this);
            case 6:
                if (ek1Var instanceof jt2) {
                    jt2Var = (jt2) ek1Var;
                    int i12 = jt2Var.i0;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        jt2Var.i0 = i12 - Integer.MIN_VALUE;
                    } else {
                        jt2Var = new jt2(this, ek1Var);
                    }
                }
                Object obj4 = jt2Var.h0;
                jm1 jm1Var4 = jm1.X;
                int i13 = jt2Var.i0;
                if (i13 == 0) {
                    x32.R(obj4);
                    ks2 ks2Var4 = (ks2) this.Y;
                    ys5 ys5Var = (ys5) this.Z;
                    jt2Var.k0 = obj2;
                    jt2Var.l0 = ks2Var4;
                    jt2Var.m0 = 0;
                    jt2Var.i0 = 1;
                    if (ys5Var.l(obj2, jt2Var) != jm1Var4) {
                        ks2Var = ks2Var4;
                    }
                    return jm1Var4;
                }
                if (i13 != 1) {
                    if (i13 == 2) {
                        x32.R(obj4);
                        return dj9.a;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = jt2Var.m0;
                ks2Var = jt2Var.l0;
                obj2 = jt2Var.k0;
                x32.R(obj4);
                jt2Var.k0 = null;
                jt2Var.l0 = null;
                jt2Var.m0 = i;
                jt2Var.i0 = 2;
                break;
            case 7:
                return b(((Boolean) obj2).booleanValue(), ek1Var);
            case 8:
                ws3 ws3Var = (ws3) obj2;
                ArrayList arrayList = (ArrayList) this.Y;
                if (ws3Var instanceof nu2) {
                    arrayList.add(ws3Var);
                } else if (ws3Var instanceof ou2) {
                    arrayList.remove(((ou2) ws3Var).a);
                }
                boolean z6 = !arrayList.isEmpty();
                hp3 hp3Var = (hp3) this.Z;
                if (z6 != hp3Var.z0) {
                    hp3Var.z0 = z6;
                    hp3Var.u1();
                }
                return dj9.a;
            case 9:
                jm1 jm1Var5 = jm1.X;
                fh4 fh4Var = (fh4) this.Y;
                dj9 dj9Var3 = dj9.a;
                zq5 zq5Var = (zq5) this.Z;
                int iOrdinal = ((dd4) zq5Var.getValue()).ordinal();
                if (iOrdinal == 2) {
                    wb4 wb4Var = fh4Var.f;
                    ya4 ya4Var = wb4.y;
                    objF = wb4Var.f(0, ek1Var);
                    if (objF != jm1Var5) {
                        return dj9Var3;
                    }
                } else if (iOrdinal != 5) {
                    k94 k94VarA = fh4Var.a((dd4) zq5Var.getValue());
                    ya4 ya4Var2 = k94.u;
                    objF = k94VarA.c(fr5.X, new kh1((Object) k94VarA, (ek1) (z3 ? 1 : 0), (byte) 21), ek1Var);
                    if (objF != jm1Var5) {
                        objF = dj9Var3;
                    }
                    if (objF != jm1Var5) {
                        return dj9Var3;
                    }
                } else {
                    wb4 wb4Var2 = fh4Var.g;
                    ya4 ya4Var3 = wb4.y;
                    objF = wb4Var2.f(0, ek1Var);
                    if (objF != jm1Var5) {
                        return dj9Var3;
                    }
                }
                return objF;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ws3 ws3Var2 = (ws3) obj2;
                sj4 sj4Var = (sj4) this.Z;
                lq5 lq5Var = (lq5) this.Y;
                if ((ws3Var2 instanceof ff3) || (ws3Var2 instanceof nu2) || (ws3Var2 instanceof gv6)) {
                    lq5Var.a(ws3Var2);
                } else if (ws3Var2 instanceof gf3) {
                    lq5Var.k(((gf3) ws3Var2).a);
                } else if (ws3Var2 instanceof ou2) {
                    lq5Var.k(((ou2) ws3Var2).a);
                } else if (ws3Var2 instanceof hv6) {
                    lq5Var.k(((hv6) ws3Var2).a);
                } else if (ws3Var2 instanceof fv6) {
                    lq5Var.k(((fv6) ws3Var2).a);
                }
                Object[] objArr = lq5Var.a;
                int i14 = lq5Var.b;
                int i15 = 0;
                for (int i16 = 0; i16 < i14; i16++) {
                    ws3 ws3Var3 = (ws3) objArr[i16];
                    if (ws3Var3 instanceof ff3) {
                        sj4Var.getClass();
                        i15 |= 2;
                    } else if (ws3Var3 instanceof nu2) {
                        sj4Var.getClass();
                        i15 |= 1;
                    } else if (ws3Var3 instanceof gv6) {
                        sj4Var.getClass();
                        i15 |= 4;
                    }
                }
                sj4Var.b.i(i15);
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                g76 g76Var2 = (g76) obj2;
                v05 v05Var = (v05) this.Z;
                long jLongValue = ((Number) g76Var2.X).longValue();
                long jLongValue2 = ((Number) g76Var2.Y).longValue();
                zc7 zc7Var = (zc7) this.Y;
                boolean z7 = jLongValue2 != zc7Var.X;
                zc7Var.X = jLongValue2;
                if (!v05Var.f() || z7) {
                    v05Var.a(jLongValue, z7);
                }
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                if (ek1Var instanceof a35) {
                    a35Var = (a35) ek1Var;
                    int i17 = a35Var.i0;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        a35Var.i0 = i17 - Integer.MIN_VALUE;
                    } else {
                        a35Var = new a35(this, ek1Var);
                    }
                }
                Object obj5 = a35Var.h0;
                jm1 jm1Var6 = jm1.X;
                int i18 = a35Var.i0;
                if (i18 == 0) {
                    x32.R(obj5);
                    ks2 ks2Var5 = (ks2) this.Y;
                    c15 c15Var = (c15) obj2;
                    rc8 rc8VarQ = c15Var != null ? ((k35) this.Z).q(c15Var) : null;
                    a35Var.i0 = 1;
                    if (ks2Var5.h(rc8VarQ, a35Var) == jm1Var6) {
                        return jm1Var6;
                    }
                } else {
                    if (i18 != 1) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj5);
                }
                return dj9.a;
            case 13:
                ef9 ef9Var = (ef9) obj2;
                dj9 dj9Var4 = dj9.a;
                String str3 = ((rc8) this.Y).a;
                if (ef9Var instanceof df9) {
                    e86 e86Var = jf9.a;
                    jf9.a(new if9(str3, hf9.X, ((df9) ef9Var).a));
                } else if (ef9Var instanceof bf9) {
                    e86 e86Var2 = jf9.a;
                    jf9.a(new if9(str3, hf9.Y, ((bf9) ef9Var).a));
                } else {
                    if (!(ef9Var instanceof cf9)) {
                        k91.d();
                        return null;
                    }
                    e86 e86Var3 = jf9.a;
                    jf9.a(new if9(str3, hf9.Z, null));
                    int iOrdinal2 = ((cf9) ef9Var).a.ordinal();
                    int i19 = iOrdinal2 != 0 ? (iOrdinal2 == 1 || iOrdinal2 == 2) ? R.string.lyrics_translate_no_lyrics : iOrdinal2 != 3 ? iOrdinal2 != 5 ? R.string.lyrics_translate_failed : R.string.lyrics_translate_unreachable : R.string.lyrics_translate_language_required : R.string.lyrics_translate_key_required;
                    px1 px1Var = w32.a;
                    Object objX0 = rr5.x0(q55.a, new md3(b, i19, z4 ? 1 : 0, (Context) this.Z), ek1Var);
                    if (objX0 == jm1.X) {
                        return objX0;
                    }
                }
                return dj9Var4;
            case 14:
                dj9 dj9Var5 = dj9.a;
                PlaybackService playbackService = (PlaybackService) this.Y;
                ap8 ap8Var = y76.D(playbackService).g;
                Set set = ap8.p;
                ap8Var.h(null);
                el2 el2Var = playbackService.p0;
                if (el2Var == null) {
                    tt3.N0("exo");
                    throw null;
                }
                fc5 fc5VarA = el2Var.a();
                if (fc5VarA != null && (str = fc5VarA.a) != null) {
                    String strC = ((Boolean) ((aj0) this.Z).T0(dg6.K)).booleanValue() ? y76.D(playbackService).g.c().c() : null;
                    el2 el2Var2 = playbackService.p0;
                    if (el2Var2 == null) {
                        tt3.N0("exo");
                        throw null;
                    }
                    fc5 fc5VarA2 = el2Var2.a();
                    fc5VarA2.getClass();
                    if (!n72.H(fc5VarA2)) {
                        qb8 qb8Var = qb8.a;
                        if (qb8.c(str, strC) == null) {
                            el2 el2Var3 = playbackService.p0;
                            if (el2Var3 == null) {
                                tt3.N0("exo");
                                throw null;
                            }
                            if (el2Var3.i() != 1) {
                                xf6 xf6Var = playbackService.C0;
                                if (xf6Var == null) {
                                    tt3.N0("guard");
                                    throw null;
                                }
                                xf6Var.e(str);
                            }
                        }
                    }
                }
                return dj9Var5;
            case 15:
                if (ek1Var instanceof wu6) {
                    wu6Var = (wu6) ek1Var;
                    int i20 = wu6Var.i0;
                    if ((i20 & Integer.MIN_VALUE) != 0) {
                        wu6Var.i0 = i20 - Integer.MIN_VALUE;
                    } else {
                        wu6Var = new wu6(this, ek1Var);
                    }
                }
                Object obj6 = wu6Var.h0;
                jm1 jm1Var7 = jm1.X;
                int i21 = wu6Var.i0;
                if (i21 == 0) {
                    x32.R(obj6);
                    ks2 ks2Var6 = (ks2) this.Y;
                    Object objB = ((du6) this.Z).c.b((qq5) obj2);
                    wu6Var.i0 = 1;
                    if (ks2Var6.h(objB, wu6Var) == jm1Var7) {
                        return jm1Var7;
                    }
                } else {
                    if (i21 != 1) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj6);
                }
                return dj9.a;
            case 16:
                g76 g76Var3 = (g76) obj2;
                zq5 zq5Var2 = (zq5) this.Z;
                Object obj7 = g76Var3.X;
                Object obj8 = g76Var3.Y;
                Number number = (Number) obj7;
                int iIntValue = number.intValue();
                ad7 ad7Var = (ad7) this.Y;
                boolean z8 = iIntValue > ((Number) ((g76) ad7Var.X).X).intValue() || (number.intValue() == ((Number) ((g76) ad7Var.X).X).intValue() && ((Number) obj8).intValue() > ((Number) ((g76) ad7Var.X).Y).intValue());
                if (number.intValue() < ((Number) ((g76) ad7Var.X).X).intValue() || (number.intValue() == ((Number) ((g76) ad7Var.X).X).intValue() && ((Number) obj8).intValue() < ((Number) ((g76) ad7Var.X).Y).intValue())) {
                    z = true;
                }
                if (!z8) {
                    if (z) {
                        bool = Boolean.TRUE;
                    }
                    ad7Var.X = g76Var3;
                    return dj9.a;
                }
                bool = Boolean.FALSE;
                zq5Var2.setValue(bool);
                ad7Var.X = g76Var3;
                return dj9.a;
            case 17:
                return a(((Number) obj2).intValue(), ek1Var);
            default:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                Handler handler = fy9.a;
                zw5 zw5Var = fy9.d;
                if (zw5Var != null && tt3.o0(zw5Var.a, (String) this.Y) && zw5Var.h != zBooleanValue) {
                    fy9.d = zw5.a(zw5Var, zBooleanValue, 127);
                    fy9.c((Context) this.Z, fy9.d);
                    Handler handler2 = vy9.a;
                    vy9.a((Context) this.Z, false);
                }
                return dj9.a;
        }
    }
}
