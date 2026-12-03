package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z35 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public boolean j0;
    public final /* synthetic */ zq5 k0;
    public final /* synthetic */ zq5 l0;
    public final /* synthetic */ zq5 m0;
    public final /* synthetic */ f13 n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ Object p0;
    public final /* synthetic */ Object q0;
    public final /* synthetic */ Object r0;
    public final /* synthetic */ Object s0;
    public final /* synthetic */ Object t0;
    public final /* synthetic */ Object u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z35(boolean z, zq5 zq5Var, im1 im1Var, zq5 zq5Var2, bq bqVar, zq5 zq5Var3, zq5 zq5Var4, f13 f13Var, zq5 zq5Var5, um umVar, zq5 zq5Var6, zq5 zq5Var7, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = z;
        this.k0 = zq5Var;
        this.o0 = im1Var;
        this.l0 = zq5Var2;
        this.p0 = bqVar;
        this.m0 = zq5Var3;
        this.q0 = zq5Var4;
        this.n0 = f13Var;
        this.r0 = zq5Var5;
        this.s0 = umVar;
        this.t0 = zq5Var6;
        this.u0 = zq5Var7;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                return ((z35) o(ek1Var, im1Var)).q(dj9Var);
            default:
                ((z35) o(ek1Var, im1Var)).q(dj9Var);
                return dj9Var;
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.u0;
        Object obj3 = this.t0;
        Object obj4 = this.s0;
        Object obj5 = this.r0;
        Object obj6 = this.q0;
        Object obj7 = this.p0;
        Object obj8 = this.o0;
        switch (b) {
            case 0:
                dv2 dv2Var = (dv2) obj2;
                zq5 zq5Var = this.l0;
                zq5 zq5Var2 = this.m0;
                return new z35((Context) obj8, (o18) obj7, this.n0, (List) obj6, (String) obj5, (String) obj4, (y08) obj3, dv2Var, this.k0, zq5Var, zq5Var2, ek1Var);
            default:
                return new z35(this.j0, this.k0, (im1) obj8, this.l0, (bq) obj7, this.m0, (zq5) obj6, this.n0, (zq5) obj5, (um) obj4, (zq5) obj3, (zq5) obj2, ek1Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object objX0;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.u0;
        Object obj3 = this.t0;
        Object obj4 = this.s0;
        Object obj5 = this.r0;
        Object obj6 = this.q0;
        Object obj7 = this.p0;
        Object obj8 = this.o0;
        switch (b) {
            case 0:
                Context context = (Context) obj8;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    px1 px1Var = w32.a;
                    y35 y35Var = new y35((Context) obj8, (List) obj6, (String) obj5, (String) obj4, (y08) obj3, (dv2) obj2, this.k0, this.l0, null, (byte) 1);
                    this.j0 = true;
                    objX0 = rr5.x0(px1Var, y35Var, this);
                    jm1 jm1Var = jm1.X;
                    if (objX0 == jm1Var) {
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    objX0 = obj;
                }
                Uri uri = (Uri) objX0;
                this.m0.setValue(Boolean.FALSE);
                if (uri != null) {
                    o18 o18Var = (o18) obj7;
                    f13 f13Var = this.n0;
                    if (o18Var != null) {
                        if (!q42.Y(context, o18Var, uri, "image/png")) {
                            Toast.makeText(context, R.string.lyrics_share_no_whatsapp, 0).show();
                        }
                        f13Var.a();
                        break;
                    } else {
                        Intent intentAddFlags = new Intent("android.intent.action.SEND").setType("image/png").putExtra("android.intent.extra.STREAM", uri).addFlags(1);
                        intentAddFlags.getClass();
                        try {
                            context.startActivity(Intent.createChooser(intentAddFlags, null).addFlags(268435457));
                        } catch (Throwable unused) {
                        }
                        f13Var.a();
                        break;
                    }
                } else {
                    Toast.makeText(context, R.string.lyrics_share_failed, 0).show();
                    break;
                }
            default:
                x32.R(obj);
                if (this.j0) {
                    zq5 zq5Var = this.k0;
                    if (!((Boolean) zq5Var.getValue()).booleanValue()) {
                        im1 im1Var = (im1) obj8;
                        bq bqVar = (bq) obj7;
                        zq5 zq5Var2 = (zq5) obj6;
                        zq5 zq5Var3 = (zq5) obj5;
                        um umVar = (um) obj4;
                        zq5 zq5Var4 = (zq5) obj3;
                        zq5 zq5Var5 = (zq5) obj2;
                        zq5 zq5Var6 = this.l0;
                        if (!((Boolean) zq5Var6.getValue()).booleanValue() && !((Boolean) zq5Var.getValue()).booleanValue()) {
                            zq5Var6.setValue(Boolean.TRUE);
                            rr5.Y(im1Var, null, null, new nh5(bqVar, this.m0, zq5Var2, zq5Var, zq5Var6, this.n0, im1Var, zq5Var3, umVar, zq5Var4, zq5Var5, (ek1) null), 3);
                            break;
                        }
                    }
                }
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z35(Context context, o18 o18Var, f13 f13Var, List list, String str, String str2, y08 y08Var, dv2 dv2Var, zq5 zq5Var, zq5 zq5Var2, zq5 zq5Var3, ek1 ek1Var) {
        super(2, ek1Var);
        this.o0 = context;
        this.p0 = o18Var;
        this.n0 = f13Var;
        this.q0 = list;
        this.r0 = str;
        this.s0 = str2;
        this.t0 = y08Var;
        this.u0 = dv2Var;
        this.k0 = zq5Var;
        this.l0 = zq5Var2;
        this.m0 = zq5Var3;
    }
}
