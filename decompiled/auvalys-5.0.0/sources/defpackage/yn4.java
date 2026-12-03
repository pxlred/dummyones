package defpackage;

import ai.onnxruntime.R;
import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yn4 implements x13 {
    public final /* synthetic */ pr4 X;
    public final /* synthetic */ im1 Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ zq5 h0;
    public final /* synthetic */ zq5 i0;

    public yn4(pr4 pr4Var, im1 im1Var, Context context, zq5 zq5Var, zq5 zq5Var2) {
        this.X = pr4Var;
        this.Y = im1Var;
        this.Z = context;
        this.h0 = zq5Var;
        this.i0 = zq5Var2;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        zq5 zq5Var;
        zq5 zq5Var2;
        pr4 pr4Var;
        Context context;
        String str;
        pr4 pr4Var2;
        String str2;
        zh0 zh0Var;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Number) obj3).intValue();
        ((la1) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            pr4 pr4Var3 = this.X;
            String str3 = pr4Var3.a.c.a;
            String strI = un9.i(R.string.live_msg_mute, b33Var);
            im1 im1Var = this.Y;
            boolean zI = b33Var.i(im1Var);
            Context context2 = this.Z;
            boolean zI2 = zI | b33Var.i(context2) | b33Var.g(str3) | b33Var.i(pr4Var3);
            Object objP = b33Var.P();
            zq5 zq5Var3 = this.i0;
            zq5 zq5Var4 = this.h0;
            zh0 zh0Var2 = kf1.a;
            if (zI2 || objP == zh0Var2) {
                wn4 wn4Var = new wn4(pr4Var3, zq5Var4, str3, this.Y, this.Z, zq5Var3, (byte) 0);
                zq5Var = zq5Var4;
                zq5Var2 = zq5Var3;
                b33Var.k0(wn4Var);
                objP = wn4Var;
            } else {
                zq5Var = zq5Var4;
                zq5Var2 = zq5Var3;
            }
            qv3.a(strI, (f13) objP, l80.K(null, "volume_off"), null, null, false, false, false, 0L, null, null, null, b33Var, 0, 0, 4088);
            String strI2 = un9.i(R.string.live_msg_ban_hour, b33Var);
            boolean zI3 = b33Var.i(im1Var) | b33Var.i(context2) | b33Var.g(str3) | b33Var.i(pr4Var3);
            Object objP2 = b33Var.P();
            if (zI3 || objP2 == zh0Var2) {
                pr4Var = pr4Var3;
                context = context2;
                wn4 wn4Var2 = new wn4(pr4Var, zq5Var, str3, this.Y, this.Z, zq5Var2, (byte) 1);
                str = str3;
                b33Var.k0(wn4Var2);
                objP2 = wn4Var2;
            } else {
                pr4Var = pr4Var3;
                str = str3;
                context = context2;
            }
            pr4 pr4Var4 = pr4Var;
            qv3.a(strI2, (f13) objP2, l80.P(), null, null, false, true, false, 0L, null, null, null, b33Var, 1572864, 0, 4024);
            String strI3 = un9.i(R.string.live_msg_ban_day, b33Var);
            boolean zI4 = b33Var.i(im1Var) | b33Var.i(context) | b33Var.g(str) | b33Var.i(pr4Var4);
            Object objP3 = b33Var.P();
            if (zI4 || objP3 == zh0Var2) {
                pr4Var2 = pr4Var4;
                str2 = str;
                zh0Var = zh0Var2;
                wn4 wn4Var3 = new wn4(pr4Var2, zq5Var, str2, this.Y, this.Z, zq5Var2, (byte) 2);
                b33Var.k0(wn4Var3);
                objP3 = wn4Var3;
            } else {
                str2 = str;
                pr4Var2 = pr4Var4;
                zh0Var = zh0Var2;
            }
            String str4 = str2;
            pr4 pr4Var5 = pr4Var2;
            qv3.a(strI3, (f13) objP3, l80.P(), null, null, false, true, false, 0L, null, null, null, b33Var, 1572864, 0, 4024);
            String strI4 = un9.i(R.string.live_msg_ban_perm, b33Var);
            boolean zI5 = b33Var.i(im1Var) | b33Var.i(context) | b33Var.g(str4) | b33Var.i(pr4Var5);
            Object objP4 = b33Var.P();
            if (zI5 || objP4 == zh0Var) {
                wn4 wn4Var4 = new wn4(pr4Var5, zq5Var, str4, this.Y, this.Z, zq5Var2, (byte) 3);
                b33Var.k0(wn4Var4);
                objP4 = wn4Var4;
            }
            qv3.a(strI4, (f13) objP4, l80.P(), null, null, false, true, false, 0L, null, null, null, b33Var, 1572864, 0, 4024);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }
}
