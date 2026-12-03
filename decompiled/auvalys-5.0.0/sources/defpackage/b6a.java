package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class b6a implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ a77 Y;
    public final /* synthetic */ ad7 Z;
    public final /* synthetic */ ad7 h0;
    public final /* synthetic */ ad7 i0;

    public /* synthetic */ b6a(a77 a77Var, ad7 ad7Var, ad7 ad7Var2, ad7 ad7Var3) {
        this.Y = a77Var;
        this.Z = ad7Var;
        this.h0 = ad7Var2;
        this.i0 = ad7Var3;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws IOException {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        ad7 ad7Var = this.i0;
        ad7 ad7Var2 = this.h0;
        ad7 ad7Var3 = this.Z;
        a77 a77Var = this.Y;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                long jLongValue = ((Long) obj2).longValue();
                if (iIntValue == 1) {
                    if (ad7Var3.X != null) {
                        ju1.q("bad zip: NTFS extra attribute tag 0x0001 repeated");
                        break;
                    } else if (jLongValue != 24) {
                        ju1.q("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                        break;
                    } else {
                        ad7Var3.X = Long.valueOf(a77Var.p());
                        ad7Var2.X = Long.valueOf(a77Var.p());
                        ad7Var.X = Long.valueOf(a77Var.p());
                        break;
                    }
                }
                break;
            default:
                int iIntValue2 = ((Integer) obj).intValue();
                long jLongValue2 = ((Long) obj2).longValue();
                if (iIntValue2 == 21589) {
                    if (jLongValue2 < 1) {
                        ju1.q("bad zip: extended timestamp extra too short");
                        break;
                    } else {
                        byte b2 = a77Var.readByte();
                        boolean z = (b2 & 1) == 1;
                        boolean z2 = (b2 & 2) == 2;
                        boolean z3 = (b2 & 4) == 4;
                        long j = z ? 5L : 1L;
                        if (z2) {
                            j += 4;
                        }
                        if (z3) {
                            j += 4;
                        }
                        if (jLongValue2 < j) {
                            ju1.q("bad zip: extended timestamp extra too short");
                            break;
                        } else {
                            if (z) {
                                ad7Var3.X = Integer.valueOf(a77Var.l());
                            }
                            if (z2) {
                                ad7Var2.X = Integer.valueOf(a77Var.l());
                            }
                            if (z3) {
                                ad7Var.X = Integer.valueOf(a77Var.l());
                                break;
                            }
                        }
                    }
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ b6a(ad7 ad7Var, a77 a77Var, ad7 ad7Var2, ad7 ad7Var3) {
        this.Z = ad7Var;
        this.Y = a77Var;
        this.h0 = ad7Var2;
        this.i0 = ad7Var3;
    }
}
