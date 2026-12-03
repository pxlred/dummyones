package defpackage;

import android.view.autofill.AutofillValue;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class sl1 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ tl1 Y;

    public /* synthetic */ sl1(tl1 tl1Var, ww7 ww7Var) {
        this.X = (byte) 3;
        this.Y = tl1Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        boolean z = false;
        tl1 tl1Var = this.Y;
        switch (b) {
            case 0:
                e86 e86Var = tl1Var.w0.t;
                Boolean bool = Boolean.TRUE;
                e86Var.setValue(bool);
                tl1Var.w0.s.setValue(bool);
                rc4 rc4Var = tl1Var.w0;
                AutofillValue autofillValue = ((fi) obj).a;
                CharSequence textValue = autofillValue.isText() ? autofillValue.getTextValue() : null;
                textValue.getClass();
                tl1.u1(rc4Var, (String) textValue, tl1Var.x0, tl1Var.y0);
                return bool;
            case 1:
                List list = (List) obj;
                if (tl1Var.w0.d() != null) {
                    d79 d79VarD = tl1Var.w0.d();
                    d79VarD.getClass();
                    list.add(d79VarD.a);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                tl1.u1(tl1Var.w0, ((cp) obj).Y, tl1Var.x0, tl1Var.y0);
                return Boolean.TRUE;
            default:
                cp cpVar = (cp) obj;
                if (!tl1Var.x0 && tl1Var.y0) {
                    t69 t69Var = tl1Var.w0.e;
                    if (t69Var != null) {
                        List listZ = r55.Z(new gq2(), new kb1(cpVar, 1));
                        rc4 rc4Var2 = tl1Var.w0;
                        xd5 xd5Var = rc4Var2.d;
                        fl1 fl1Var = rc4Var2.v;
                        h69 h69VarA = xd5Var.a(listZ);
                        t69Var.a(null, h69VarA);
                        fl1Var.b(h69VarA);
                    } else {
                        h69 h69Var = tl1Var.v0;
                        String str = h69Var.a.Y;
                        long j = h69Var.b;
                        int i = q79.c;
                        String string = rp8.o0(str, (int) (j >> 32), (int) (j & 4294967295L), cpVar).toString();
                        int length = cpVar.Y.length() + ((int) (tl1Var.v0.b >> 32));
                        tl1Var.w0.v.b(new h69(or8.a(length, length), 4, string));
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ sl1(tl1 tl1Var, byte b) {
        this.X = b;
        this.Y = tl1Var;
    }
}
