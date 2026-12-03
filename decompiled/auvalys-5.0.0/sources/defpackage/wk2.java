package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class wk2 implements r13 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ wk2(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0186  */
    @Override // defpackage.r13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        ga gaVar;
        ea[] eaVarArr;
        int i;
        fc5[] fc5VarArr;
        fc5[] fc5VarArr2;
        fc5[] fc5VarArr3;
        int i2;
        fc5 fc5Var;
        fa[] faVarArr;
        byte b = this.a;
        int i3 = this.b;
        switch (b) {
            case 0:
                return Integer.valueOf(i3);
            case 1:
                Bundle bundle = (Bundle) obj;
                Bundle bundle2 = bundle.getBundle(ka9.r);
                fc5 fc5VarB = bundle2 != null ? fc5.b(i3, bundle2) : fc5.g;
                long j = bundle.getLong(ka9.s, -9223372036854775807L);
                long j2 = bundle.getLong(ka9.t, -9223372036854775807L);
                long j3 = bundle.getLong(ka9.u, -9223372036854775807L);
                boolean z = bundle.getBoolean(ka9.v, false);
                boolean z2 = bundle.getBoolean(ka9.w, false);
                Bundle bundle3 = bundle.getBundle(ka9.x);
                ac5 ac5VarB = bundle3 != null ? ac5.b(bundle3) : null;
                boolean z3 = bundle.getBoolean(ka9.y, false);
                long j4 = bundle.getLong(ka9.z, 0L);
                long j5 = bundle.getLong(ka9.A, -9223372036854775807L);
                int i4 = bundle.getInt(ka9.B, 0);
                int i5 = bundle.getInt(ka9.C, 0);
                long j6 = bundle.getLong(ka9.D, 0L);
                ka9 ka9Var = new ka9();
                ka9Var.b(ka9.p, fc5VarB, j, j2, j3, z, z2, ac5VarB, j4, j5, i4, i5, j6);
                ka9Var.i = z3;
                return ka9Var;
            default:
                Bundle bundle4 = (Bundle) obj;
                int i6 = bundle4.getInt(ia9.h, 0);
                long j7 = bundle4.getLong(ia9.i, -9223372036854775807L);
                long j8 = bundle4.getLong(ia9.j, 0L);
                boolean z4 = bundle4.getBoolean(ia9.k, false);
                Bundle bundle5 = bundle4.getBundle(ia9.l);
                if (bundle5 != null) {
                    ArrayList parcelableArrayList = bundle5.getParcelableArrayList(ga.h);
                    if (parcelableArrayList == null) {
                        eaVarArr = new ea[0];
                    } else {
                        ea[] eaVarArr2 = new ea[parcelableArrayList.size()];
                        for (int i7 = 0; i7 < parcelableArrayList.size(); i7++) {
                            Bundle bundle6 = (Bundle) parcelableArrayList.get(i7);
                            long j9 = bundle6.getLong(ea.m);
                            int i8 = bundle6.getInt(ea.n);
                            int i9 = bundle6.getInt(ea.t);
                            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(ea.o);
                            ArrayList parcelableArrayList3 = bundle6.getParcelableArrayList(ea.u);
                            int[] intArray = bundle6.getIntArray(ea.p);
                            long[] longArray = bundle6.getLongArray(ea.q);
                            long j10 = bundle6.getLong(ea.r);
                            boolean z5 = bundle6.getBoolean(ea.s);
                            ArrayList<String> stringArrayList = bundle6.getStringArrayList(ea.v);
                            ArrayList parcelableArrayList4 = bundle6.getParcelableArrayList(ea.x);
                            boolean z6 = bundle6.getBoolean(ea.w);
                            if (intArray == null) {
                                intArray = new int[0];
                            }
                            int[] iArr = intArray;
                            if (parcelableArrayList3 != null) {
                                fc5VarArr2 = new fc5[parcelableArrayList3.size()];
                                for (int i10 = 0; i10 < parcelableArrayList3.size(); i10++) {
                                    Bundle bundle7 = (Bundle) parcelableArrayList3.get(i10);
                                    fc5VarArr2[i10] = bundle7 == null ? null : fc5.b(i3, bundle7);
                                }
                            } else if (parcelableArrayList2 != null) {
                                fc5VarArr2 = new fc5[parcelableArrayList2.size()];
                                int i11 = 0;
                                while (i11 < parcelableArrayList2.size()) {
                                    Uri uri = (Uri) parcelableArrayList2.get(i11);
                                    if (uri == null) {
                                        fc5VarArr3 = fc5VarArr2;
                                        i2 = i11;
                                        fc5Var = null;
                                    } else {
                                        fc5 fc5Var2 = fc5.g;
                                        ub5 ub5Var = new ub5();
                                        xb5 xb5Var = new xb5();
                                        List list = Collections.EMPTY_LIST;
                                        xt2 xt2Var = fm3.Y;
                                        jd7 jd7Var = jd7.i0;
                                        fc5VarArr3 = fc5VarArr2;
                                        zb5 zb5Var = new zb5();
                                        cc5 cc5Var = cc5.d;
                                        i2 = i11;
                                        w02.L(((Uri) xb5Var.e) == null || ((UUID) xb5Var.d) != null);
                                        fc5Var = new fc5("", new wb5(ub5Var), new bc5(uri, null, ((UUID) xb5Var.d) != null ? new yb5(xb5Var) : null, null, list, null, jd7Var, -9223372036854775807L), new ac5(zb5Var), wc5.L, cc5Var);
                                    }
                                    fc5VarArr3[i2] = fc5Var;
                                    i11 = i2 + 1;
                                    fc5VarArr2 = fc5VarArr3;
                                }
                            } else {
                                i = 0;
                                fc5VarArr = new fc5[0];
                                long[] jArr = longArray != null ? new long[i] : longArray;
                                String[] strArr = stringArrayList != null ? new String[i] : (String[]) stringArrayList.toArray(new String[i]);
                                if (parcelableArrayList4 != null) {
                                    faVarArr = new fa[i];
                                } else {
                                    faVarArr = new fa[parcelableArrayList4.size()];
                                    for (int i12 = 0; i12 < parcelableArrayList4.size(); i12++) {
                                        Bundle bundle8 = (Bundle) parcelableArrayList4.get(i12);
                                        faVarArr[i12] = bundle8 == null ? null : new fa(bundle8.getLong(fa.d), bundle8.getLong(fa.e), bundle8.getString(fa.f));
                                    }
                                }
                                eaVarArr2[i7] = new ea(j9, i8, i9, iArr, fc5VarArr, jArr, j10, z5, strArr, faVarArr, z6);
                            }
                            fc5VarArr = fc5VarArr2;
                            i = 0;
                            if (longArray != null) {
                            }
                            String[] strArr2 = stringArrayList != null ? new String[i] : (String[]) stringArrayList.toArray(new String[i]);
                            if (parcelableArrayList4 != null) {
                            }
                            eaVarArr2[i7] = new ea(j9, i8, i9, iArr, fc5VarArr, jArr, j10, z5, strArr2, faVarArr, z6);
                        }
                        eaVarArr = eaVarArr2;
                    }
                    gaVar = new ga(eaVarArr, bundle5.getLong(ga.i, 0L), bundle5.getLong(ga.j, -9223372036854775807L), bundle5.getInt(ga.k, 0));
                } else {
                    gaVar = ga.f;
                }
                ga gaVar2 = gaVar;
                ia9 ia9Var = new ia9();
                ia9Var.i(null, null, i6, j7, j8, gaVar2, z4);
                return ia9Var;
        }
    }
}
