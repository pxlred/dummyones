package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.text.format.DateUtils;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ul6 implements x13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ m18 Z;
    public final /* synthetic */ vl6 h0;
    public final /* synthetic */ List i0;
    public final /* synthetic */ bq j0;
    public final /* synthetic */ fk6 k0;
    public final /* synthetic */ dm6 l0;
    public final /* synthetic */ Context m0;

    public /* synthetic */ ul6(dm6 dm6Var, boolean z, m18 m18Var, vl6 vl6Var, List list, bq bqVar, fk6 fk6Var, Context context) {
        this.l0 = dm6Var;
        this.Y = z;
        this.Z = m18Var;
        this.h0 = vl6Var;
        this.i0 = list;
        this.j0 = bqVar;
        this.k0 = fk6Var;
        this.m0 = context;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x015c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x026e  */
    @Override // defpackage.x13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Object obj, Object obj2, Object obj3) {
        int iB;
        int i;
        int i2;
        String strH;
        String str;
        hl3 hl3VarF;
        String strI;
        vl6 vl6Var;
        hl3 hl3Var;
        String str2;
        boolean z;
        bq bqVar;
        fk6 fk6Var;
        boolean zI;
        Object objP;
        dm6 dm6Var;
        hl3 hl3Var2;
        String str3;
        boolean z2;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        byte b2 = 2;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    boolean z3 = this.Y;
                    m18 m18Var = this.Z;
                    vl6 vl6Var2 = this.h0;
                    List list = this.i0;
                    bq bqVar2 = this.j0;
                    fk6 fk6Var2 = this.k0;
                    dm6 dm6Var2 = this.l0;
                    Context context = this.m0;
                    kz7.m(rw.Y(-230875503, new ul6(z3, m18Var, vl6Var2, list, bqVar2, fk6Var2, dm6Var2, context), b33Var), b33Var, 6);
                    if (dm6Var2 != null) {
                        b33Var.b0(1098444174);
                        kz7.m(rw.Y(504576108, new uh2(z3, fk6Var2, b2), b33Var), b33Var, 6);
                        b33Var.q(false);
                    } else {
                        b33Var.b0(1098636374);
                        b33Var.q(false);
                    }
                    kz7.m(rw.Y(-1705611192, new z6((Object) list, (Object) context, (Object) fk6Var2, (byte) 22), b33Var), b33Var, 6);
                    break;
                } else {
                    b33Var.V();
                    break;
                }
            default:
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    boolean z4 = this.Y;
                    vl6 vl6Var3 = this.h0;
                    if (z4) {
                        i = 1466947258;
                        iB = R.string.share_pl_working;
                    } else {
                        m18 m18Var2 = this.Z;
                        iB = R.string.share_pl_none_shareable;
                        if (m18Var2 != null) {
                            b33Var2.b0(1466949825);
                            switch (m18Var2.ordinal()) {
                                case 0:
                                    iB = R.string.share_pl_err_too_old;
                                    strH = un9.i(iB, b33Var2);
                                    b33Var2.q(false);
                                    break;
                                case 1:
                                    iB = R.string.share_pl_gone_line;
                                    strH = un9.i(iB, b33Var2);
                                    b33Var2.q(false);
                                    break;
                                case 2:
                                    iB = R.string.social_err_offline;
                                    strH = un9.i(iB, b33Var2);
                                    b33Var2.q(false);
                                    break;
                                case 3:
                                    iB = R.string.share_pl_err_failed;
                                    strH = un9.i(iB, b33Var2);
                                    b33Var2.q(false);
                                    break;
                                case 4:
                                    iB = R.string.share_pl_err_limit;
                                    strH = un9.i(iB, b33Var2);
                                    b33Var2.q(false);
                                    break;
                                case 5:
                                    iB = R.string.share_pl_err_rate;
                                    strH = un9.i(iB, b33Var2);
                                    b33Var2.q(false);
                                    break;
                                case 6:
                                    p34 p34Var = ua8.a;
                                    iB = ua8.b(gb8.p0);
                                    strH = un9.i(iB, b33Var2);
                                    b33Var2.q(false);
                                    break;
                                case 7:
                                    p34 p34Var2 = ua8.a;
                                    iB = ua8.b(gb8.h0);
                                    strH = un9.i(iB, b33Var2);
                                    b33Var2.q(false);
                                    break;
                                case 8:
                                    p34 p34Var3 = ua8.a;
                                    iB = ua8.b(gb8.t0);
                                    strH = un9.i(iB, b33Var2);
                                    b33Var2.q(false);
                                    break;
                                case 9:
                                    strH = un9.i(iB, b33Var2);
                                    b33Var2.q(false);
                                    break;
                                case DictionaryEntry.BASE_FORM /* 10 */:
                                    iB = R.string.share_pl_err_rejected;
                                    strH = un9.i(iB, b33Var2);
                                    b33Var2.q(false);
                                    break;
                                default:
                                    k91.d();
                                    break;
                            }
                        } else {
                            if (vl6Var3 == null) {
                                b33Var2.b0(-1769112724);
                                b33Var2.q(false);
                            } else {
                                int i3 = vl6Var3.b;
                                if (vl6Var3.a.isEmpty()) {
                                    i = 1466954113;
                                } else if (i3 > 0) {
                                    b33Var2.b0(-1768967178);
                                    Collection<xb8> collection = this.i0;
                                    if (collection == null) {
                                        collection = ge2.X;
                                    }
                                    if (collection.isEmpty()) {
                                        i2 = R.plurals.share_pl_skipped_phone;
                                        strH = un9.h(i2, i3, new Object[]{Integer.valueOf(i3)}, b33Var2);
                                        b33Var2.q(false);
                                    } else {
                                        for (xb8 xb8Var : collection) {
                                            if (xb8Var.r && !zp8.N(xb8Var.a, "local:", false)) {
                                                i2 = R.plurals.share_pl_skipped;
                                                strH = un9.h(i2, i3, new Object[]{Integer.valueOf(i3)}, b33Var2);
                                                b33Var2.q(false);
                                            }
                                        }
                                        i2 = R.plurals.share_pl_skipped_phone;
                                        strH = un9.h(i2, i3, new Object[]{Integer.valueOf(i3)}, b33Var2);
                                        b33Var2.q(false);
                                    }
                                    e86 e86Var = di3.a;
                                    hl3VarF = wl1.f(null, "share");
                                    strI = un9.i(R.string.share_pl_link, b33Var2);
                                    if (vl6Var3 != null || vl6Var3.a.isEmpty()) {
                                        vl6Var = vl6Var3;
                                        hl3Var = hl3VarF;
                                        str2 = strI;
                                        z = false;
                                    } else {
                                        vl6Var = vl6Var3;
                                        hl3Var = hl3VarF;
                                        str2 = strI;
                                        z = true;
                                    }
                                    ce1 ce1Var = !z4 ? tt3.f : null;
                                    bqVar = this.j0;
                                    boolean zI2 = b33Var2.i(bqVar);
                                    fk6Var = this.k0;
                                    zI = zI2 | b33Var2.i(fk6Var);
                                    objP = b33Var2.P();
                                    Object obj4 = kf1.a;
                                    if (!zI || objP == obj4) {
                                        objP = new cz3(bqVar, fk6Var, b2);
                                        b33Var2.k0(objP);
                                    }
                                    f13 f13Var = (f13) objP;
                                    vl6 vl6Var4 = vl6Var;
                                    kz7.p(hl3Var, str2, str, z, 0L, null, ce1Var, false, f13Var, b33Var2, 0, 432);
                                    dm6Var = this.l0;
                                    if (dm6Var == null) {
                                        b33Var2.b0(-1768172183);
                                        hl3 hl3VarA = di3.a("copy", new qy(null, (byte) 0));
                                        String strI2 = un9.i(R.string.share_pl_copy, b33Var2);
                                        boolean z5 = !z4;
                                        boolean zI3 = b33Var2.i(bqVar) | b33Var2.i(dm6Var);
                                        Object objP2 = b33Var2.P();
                                        if (zI3 || objP2 == obj4) {
                                            objP2 = new sf6(bqVar, dm6Var, (byte) 8);
                                            b33Var2.k0(objP2);
                                        }
                                        kz7.p(hl3VarA, strI2, null, z5, 0L, null, null, false, (f13) objP2, b33Var2, 0, 500);
                                        String string = null;
                                        hl3 hl3VarF2 = wl1.f(null, "sync");
                                        String strI3 = un9.i(R.string.share_pl_update, b33Var2);
                                        nl6 nl6Var = nl6.a;
                                        long j = dm6Var.d;
                                        Context context2 = this.m0;
                                        context2.getClass();
                                        if (j > 0) {
                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                            String string2 = jCurrentTimeMillis - j < 60000 ? context2.getString(R.string.share_pl_just_now) : DateUtils.getRelativeTimeSpanString(j, jCurrentTimeMillis, 60000L).toString();
                                            string2.getClass();
                                            string = context2.getString(R.string.share_pl_updated_at, string2);
                                        }
                                        if (z4 || vl6Var4 == null || vl6Var4.a.isEmpty()) {
                                            hl3Var2 = hl3VarF2;
                                            str3 = strI3;
                                            z2 = false;
                                        } else {
                                            hl3Var2 = hl3VarF2;
                                            str3 = strI3;
                                            z2 = true;
                                        }
                                        boolean zI4 = b33Var2.i(bqVar) | b33Var2.i(fk6Var);
                                        Object objP3 = b33Var2.P();
                                        if (zI4 || objP3 == obj4) {
                                            objP3 = new cz3(bqVar, fk6Var, (byte) 3);
                                            b33Var2.k0(objP3);
                                        }
                                        kz7.p(hl3Var2, str3, string, z2, 0L, null, null, false, (f13) objP3, b33Var2, 0, 496);
                                        b33Var2.q(false);
                                        break;
                                    } else {
                                        b33Var2.b0(-1767672463);
                                        b33Var2.q(false);
                                        break;
                                    }
                                } else if (vl6Var3.c > 0) {
                                    i = 1466967289;
                                    iB = R.string.share_pl_capped;
                                } else {
                                    b33Var2.b0(-1768586964);
                                    b33Var2.q(false);
                                }
                            }
                            str = null;
                            e86 e86Var2 = di3.a;
                            hl3VarF = wl1.f(null, "share");
                            strI = un9.i(R.string.share_pl_link, b33Var2);
                            if (vl6Var3 != null) {
                                vl6Var = vl6Var3;
                                hl3Var = hl3VarF;
                                str2 = strI;
                                z = false;
                            }
                            if (!z4) {
                            }
                            bqVar = this.j0;
                            boolean zI22 = b33Var2.i(bqVar);
                            fk6Var = this.k0;
                            zI = zI22 | b33Var2.i(fk6Var);
                            objP = b33Var2.P();
                            Object obj42 = kf1.a;
                            if (!zI) {
                                objP = new cz3(bqVar, fk6Var, b2);
                                b33Var2.k0(objP);
                            }
                            f13 f13Var2 = (f13) objP;
                            vl6 vl6Var42 = vl6Var;
                            kz7.p(hl3Var, str2, str, z, 0L, null, ce1Var, false, f13Var2, b33Var2, 0, 432);
                            dm6Var = this.l0;
                            if (dm6Var == null) {
                            }
                        }
                        str = strH;
                        e86 e86Var22 = di3.a;
                        hl3VarF = wl1.f(null, "share");
                        strI = un9.i(R.string.share_pl_link, b33Var2);
                        if (vl6Var3 != null) {
                        }
                        if (!z4) {
                        }
                        bqVar = this.j0;
                        boolean zI222 = b33Var2.i(bqVar);
                        fk6Var = this.k0;
                        zI = zI222 | b33Var2.i(fk6Var);
                        objP = b33Var2.P();
                        Object obj422 = kf1.a;
                        if (!zI) {
                        }
                        f13 f13Var22 = (f13) objP;
                        vl6 vl6Var422 = vl6Var;
                        kz7.p(hl3Var, str2, str, z, 0L, null, ce1Var, false, f13Var22, b33Var2, 0, 432);
                        dm6Var = this.l0;
                        if (dm6Var == null) {
                        }
                    }
                    strH = um2.h(b33Var2, i, iB, b33Var2, false);
                    str = strH;
                    e86 e86Var222 = di3.a;
                    hl3VarF = wl1.f(null, "share");
                    strI = un9.i(R.string.share_pl_link, b33Var2);
                    if (vl6Var3 != null) {
                    }
                    if (!z4) {
                    }
                    bqVar = this.j0;
                    boolean zI2222 = b33Var2.i(bqVar);
                    fk6Var = this.k0;
                    zI = zI2222 | b33Var2.i(fk6Var);
                    objP = b33Var2.P();
                    Object obj4222 = kf1.a;
                    if (!zI) {
                    }
                    f13 f13Var222 = (f13) objP;
                    vl6 vl6Var4222 = vl6Var;
                    kz7.p(hl3Var, str2, str, z, 0L, null, ce1Var, false, f13Var222, b33Var2, 0, 432);
                    dm6Var = this.l0;
                    if (dm6Var == null) {
                    }
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ ul6(boolean z, m18 m18Var, vl6 vl6Var, List list, bq bqVar, fk6 fk6Var, dm6 dm6Var, Context context) {
        this.Y = z;
        this.Z = m18Var;
        this.h0 = vl6Var;
        this.i0 = list;
        this.j0 = bqVar;
        this.k0 = fk6Var;
        this.l0 = dm6Var;
        this.m0 = context;
    }
}
