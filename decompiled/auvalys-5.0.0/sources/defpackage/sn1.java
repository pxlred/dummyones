package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sn1 extends sg7 implements v13 {
    public Iterator Z;
    public byte h0;
    public /* synthetic */ Object i0;
    public final /* synthetic */ List j0;
    public final /* synthetic */ long k0;
    public final /* synthetic */ TimeZone l0;
    public final /* synthetic */ boolean m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sn1(List list, long j, TimeZone timeZone, boolean z, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = list;
        this.k0 = j;
        this.l0 = timeZone;
        this.m0 = z;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((sn1) o((ek1) obj2, (kx7) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        sn1 sn1Var = new sn1(this.j0, this.k0, this.l0, this.m0, ek1Var);
        sn1Var.i0 = obj;
        return sn1Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Iterator it;
        kx7 kx7Var = (kx7) this.i0;
        byte b = this.h0;
        TimeZone timeZone = this.l0;
        List list = this.j0;
        byte b2 = 1;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            StringBuilder sb = new StringBuilder("Auvalys crash reports\nExported: ");
            sb.append(tn1.f(this.k0, timeZone));
            sb.append("\nReports: ");
            sb.append(list.size());
            sb.append('\n');
            if (this.m0) {
                sb.append("Partial: the list was not read to its end\n");
            }
            String string = sb.toString();
            this.i0 = kx7Var;
            this.h0 = (byte) 1;
            kx7Var.b(this, string);
            return jm1Var;
        }
        if (b == 1) {
            x32.R(obj);
            p34 p34Var = tn1.a;
            list.getClass();
            it = i81.k1(list, new iu(new vv2((byte) 26), b2)).iterator();
        } else {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.Z;
            x32.R(obj);
        }
        if (!it.hasNext()) {
            return dj9.a;
        }
        vo1 vo1Var = (vo1) it.next();
        StringBuilder sb2 = new StringBuilder("\n========================================================================\n");
        sb2.append(tn1.b(vo1Var));
        sb2.append("\nDevice: ");
        sb2.append(vo1Var.f);
        sb2.append(", SDK ");
        sb2.append(vo1Var.e);
        sb2.append("\nPackage: ");
        sb2.append(vo1Var.d);
        sb2.append("\nThread: ");
        sb2.append(vo1Var.g);
        sb2.append("\nFirst: ");
        sb2.append(tn1.f(vo1Var.j, timeZone));
        sb2.append("\nLast: ");
        sb2.append(tn1.f(vo1Var.k, timeZone));
        sb2.append("\nCount: ");
        sb2.append(vo1Var.i);
        sb2.append("\nDevices: ");
        String strQ0 = i81.Q0(vo1Var.l, "; ", null, null, new nj1((byte) 11), 30);
        if (strQ0.length() == 0) {
            strQ0 = "-";
        }
        sb2.append(strQ0);
        sb2.append("\n\n");
        sb2.append(rp8.F0(vo1Var.h).toString());
        sb2.append('\n');
        String string2 = sb2.toString();
        this.i0 = kx7Var;
        this.Z = it;
        this.h0 = (byte) 2;
        kx7Var.b(this, string2);
        return jm1Var;
    }
}
