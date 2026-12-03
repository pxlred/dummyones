package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class he1 implements z13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ he1(byte b) {
        this.X = b;
    }

    @Override // defpackage.z13
    public final Object m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i;
        int i2;
        int i3;
        int i4;
        switch (this.X) {
            case 0:
                h49 h49Var = (h49) obj;
                w39 w39Var = (w39) obj2;
                f13 f13Var = (f13) obj3;
                lf1 lf1Var = (lf1) obj4;
                int iIntValue = ((Integer) obj5).intValue();
                if ((iIntValue & 6) == 0) {
                    i = ((iIntValue & 8) == 0 ? ((b33) lf1Var).g(h49Var) : ((b33) lf1Var).i(h49Var) ? 4 : 2) | iIntValue;
                } else {
                    i = iIntValue;
                }
                if ((iIntValue & 48) == 0) {
                    i |= (iIntValue & 64) == 0 ? ((b33) lf1Var).g(w39Var) : ((b33) lf1Var).i(w39Var) ? 32 : 16;
                }
                if ((iIntValue & 384) == 0) {
                    i |= ((b33) lf1Var).i(f13Var) ? 256 : 128;
                }
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(i & 1, (i & 1171) != 1170)) {
                    ey1.c(h49Var, w39Var, f13Var, b33Var, i & 1022);
                } else {
                    b33Var.V();
                }
                break;
            case 1:
                h49 h49Var2 = (h49) obj;
                w39 w39Var2 = (w39) obj2;
                f13 f13Var2 = (f13) obj3;
                lf1 lf1Var2 = (lf1) obj4;
                int iIntValue2 = ((Integer) obj5).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i2 = ((iIntValue2 & 8) == 0 ? ((b33) lf1Var2).g(h49Var2) : ((b33) lf1Var2).i(h49Var2) ? 4 : 2) | iIntValue2;
                } else {
                    i2 = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i2 |= (iIntValue2 & 64) == 0 ? ((b33) lf1Var2).g(w39Var2) : ((b33) lf1Var2).i(w39Var2) ? 32 : 16;
                }
                if ((iIntValue2 & 384) == 0) {
                    i2 |= ((b33) lf1Var2).i(f13Var2) ? 256 : 128;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(i2 & 1, (i2 & 1171) != 1170)) {
                    ey1.c(h49Var2, w39Var2, f13Var2, b33Var2, i2 & 1022);
                } else {
                    b33Var2.V();
                }
                break;
            case 2:
                th6 th6Var = (th6) obj;
                f13 f13Var3 = (f13) obj2;
                ll5 ll5Var = (ll5) obj3;
                lf1 lf1Var3 = (lf1) obj4;
                int iIntValue3 = ((Integer) obj5).intValue();
                th6Var.getClass();
                f13Var3.getClass();
                ll5Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    i3 = ((iIntValue3 & 8) == 0 ? ((b33) lf1Var3).g(th6Var) : ((b33) lf1Var3).i(th6Var) ? 4 : 2) | iIntValue3;
                } else {
                    i3 = iIntValue3;
                }
                if ((iIntValue3 & 48) == 0) {
                    i3 |= ((b33) lf1Var3).i(f13Var3) ? 32 : 16;
                }
                if ((iIntValue3 & 384) == 0) {
                    i3 |= ((b33) lf1Var3).g(ll5Var) ? 256 : 128;
                }
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(i3 & 1, (i3 & 1171) != 1170)) {
                    o32.m(th6Var, f13Var3, ll5Var, b33Var3, (i3 & 14) | 8 | (i3 & 112) | (i3 & 896));
                } else {
                    b33Var3.V();
                }
                break;
            case 3:
                sp5 sp5Var = (sp5) obj;
                wp7 wp7Var = (wp7) obj2;
                f13 f13Var4 = (f13) obj3;
                lf1 lf1Var4 = (lf1) obj4;
                int iIntValue4 = ((Integer) obj5).intValue();
                sp5Var.getClass();
                wp7Var.getClass();
                f13Var4.getClass();
                if ((iIntValue4 & 6) == 0) {
                    i4 = ((iIntValue4 & 8) == 0 ? ((b33) lf1Var4).g(sp5Var) : ((b33) lf1Var4).i(sp5Var) ? 4 : 2) | iIntValue4;
                } else {
                    i4 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i4 |= (iIntValue4 & 64) == 0 ? ((b33) lf1Var4).g(wp7Var) : ((b33) lf1Var4).i(wp7Var) ? 32 : 16;
                }
                if ((iIntValue4 & 384) == 0) {
                    i4 |= ((b33) lf1Var4).i(f13Var4) ? 256 : 128;
                }
                b33 b33Var4 = (b33) lf1Var4;
                if (b33Var4.S(i4 & 1, (i4 & 1171) != 1170)) {
                    g76 g76Var = u02.G0;
                    bh5 bh5Var = (g76Var != null && g76Var.X == sp5Var) ? (bh5) g76Var.Y : new bh5(null, null, null, false, null, 63);
                    int i5 = i4 << 3;
                    kz7.j(sp5Var, bh5Var, wp7Var, f13Var4, b33Var4, (i4 & 14) | 512 | (i5 & 896) | (i5 & 7168));
                } else {
                    b33Var4.V();
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                long j = ((q79) obj5).a;
                String string = ((CharSequence) obj4).subSequence(q79.f(j), q79.e(j)).toString();
                Intent intentPutExtra = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain").putExtra("android.intent.extra.PROCESS_TEXT_READONLY", zBooleanValue);
                ActivityInfo activityInfo = ((ResolveInfo) obj2).activityInfo;
                Intent className = intentPutExtra.setClassName(activityInfo.packageName, activityInfo.name);
                className.putExtra("android.intent.extra.PROCESS_TEXT", string);
                ((Context) obj).startActivity(className);
                break;
        }
        return dj9.a;
    }
}
