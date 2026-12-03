package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bs extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 1;
    public final /* synthetic */ int j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs(String str, Map map, sy5 sy5Var, long j, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = str;
        this.l0 = map;
        this.m0 = sy5Var;
        this.j0 = (int) j;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws js {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                return ((bs) o(ek1Var, im1Var)).q(dj9Var);
            default:
                ((bs) o(ek1Var, im1Var)).q(dj9Var);
                return dj9Var;
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.m0;
        Object obj3 = this.l0;
        Object obj4 = this.k0;
        switch (b) {
            case 0:
                return new bs((String) obj4, (Map) obj3, (sy5) obj2, this.j0, ek1Var);
            default:
                return new bs((de3) obj4, (ny0) obj3, this.j0, (bq) obj2, ek1Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws js {
        String strN;
        byte b = this.i0;
        int i = this.j0;
        Object obj2 = this.m0;
        Object obj3 = this.k0;
        int i2 = 0;
        Object obj4 = this.l0;
        switch (b) {
            case 0:
                x32.R(obj);
                r81 r81Var = new r81((byte) 14);
                r81Var.P((String) obj3);
                gd7 gd7Var = is.h;
                r81Var.z("User-Agent", mf0.a("ua.chrome142"));
                for (Map.Entry entry : ((Map) obj4).entrySet()) {
                    r81Var.z((String) entry.getKey(), (String) entry.getValue());
                }
                try {
                    kg7 kg7VarE = new e77((sy5) obj2, r81Var.m(), false).e();
                    long j = i;
                    try {
                        if (!kg7VarE.j()) {
                            int i3 = kg7VarE.h0;
                            throw new js(i3, "HTTP " + i3);
                        }
                        t77 t77Var = kg7VarE.k0;
                        if (t77Var == null) {
                            strN = "";
                        } else {
                            if (t77Var.l() > j) {
                                throw new js(0, "too large");
                            }
                            lg0 lg0VarS0 = t77Var.s0();
                            if (lg0VarS0.Z(j + 1)) {
                                throw new js(0, "too large");
                            }
                            strN = lg0VarS0.c().N();
                        }
                        kg7VarE.close();
                        return strN;
                    } finally {
                    }
                } catch (js e) {
                    throw e;
                } catch (IOException e2) {
                    throw new js(0, "network: ".concat(e2.getClass().getSimpleName()));
                }
            default:
                ny0 ny0Var = (ny0) obj4;
                x32.R(obj);
                be3.h.setValue(Boolean.FALSE);
                de3 de3Var = (de3) obj3;
                if (de3Var == null) {
                    be3.q = true;
                } else {
                    ArrayList arrayListK = de3Var.a;
                    if (ny0Var != null) {
                        e86 e86Var = be3.g;
                        oy0 oy0Var = (oy0) e86Var.getValue();
                        if (tt3.o0(be3.c(), ny0Var) && oy0Var != null) {
                            bq bqVar = (bq) obj2;
                            if (oy0Var.f != null) {
                                bd3 bd3Var = bd3.a;
                                arrayListK = bd3.k(bqVar, arrayListK);
                            }
                            List list = oy0Var.d;
                            e86Var.setValue(oy0.a(oy0Var, null, i81.b1(list, be3.b(list.size(), arrayListK)), de3Var.c, null, 39));
                        }
                    } else if (i == be3.m && be3.c() == null) {
                        int size = be3.d().h.size();
                        ArrayList arrayList = new ArrayList(j81.r0(arrayListK, 10));
                        int size2 = arrayListK.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj5 = arrayListK.get(i4);
                            i4++;
                            int i5 = i2 + 1;
                            if (i2 < 0) {
                                r55.l0();
                                throw null;
                            }
                            int i6 = i2 + size;
                            arrayList.add(new l5a(u06.k(i6, "yt:"), (m38) obj5, i6, true));
                            i2 = i5;
                        }
                        be3.i(cd3.a(be3.d(), null, null, null, null, null, null, null, i81.b1(be3.d().h, arrayList), null, de3Var.c, 383));
                    }
                }
                return dj9.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs(de3 de3Var, ny0 ny0Var, int i, bq bqVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = de3Var;
        this.l0 = ny0Var;
        this.j0 = i;
        this.m0 = bqVar;
    }
}
