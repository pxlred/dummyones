package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rn1 extends sg7 implements v13 {
    public List Z;
    public Iterator h0;
    public int i0;
    public byte j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ List l0;
    public final /* synthetic */ long m0;
    public final /* synthetic */ boolean n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rn1(List list, long j, boolean z, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = list;
        this.m0 = j;
        this.n0 = z;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((rn1) o((ek1) obj2, (kx7) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        rn1 rn1Var = new rn1(this.l0, this.m0, this.n0, ek1Var);
        rn1Var.k0 = obj;
        return rn1Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        List listK1;
        Iterator it;
        int i;
        kx7 kx7Var = (kx7) this.k0;
        byte b = this.j0;
        List list = this.l0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            StringBuilder sb = new StringBuilder("{\n  \"exportedAt\": ");
            long j = this.m0;
            if (j < 0) {
                j = 0;
            }
            sb.append(j);
            sb.append(",\n  \"app\": \"Auvalys\",\n  \"count\": ");
            sb.append(list.size());
            sb.append(",\n");
            if (this.n0) {
                sb.append("  \"partial\": true,\n");
            }
            sb.append(list.isEmpty() ? "  \"reports\": []\n" : "  \"reports\": [\n");
            String string = sb.toString();
            this.k0 = kx7Var;
            this.j0 = (byte) 1;
            kx7Var.b(this, string);
            return jm1Var;
        }
        if (b == 1) {
            x32.R(obj);
            p34 p34Var = tn1.a;
            list.getClass();
            listK1 = i81.k1(list, new iu(new vv2((byte) 26), (byte) 1));
            it = listK1.iterator();
            i = 0;
        } else {
            if (b != 2) {
                if (b == 3) {
                    x32.R(obj);
                    return dj9.a;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.i0;
            it = this.h0;
            listK1 = this.Z;
            x32.R(obj);
        }
        if (!it.hasNext()) {
            String str = list.isEmpty() ? "}\n" : "  ]\n}\n";
            this.k0 = null;
            this.Z = null;
            this.h0 = null;
            this.j0 = (byte) 3;
            kx7Var.b(this, str);
            return jm1Var;
        }
        Object next = it.next();
        int i2 = i + 1;
        if (i < 0) {
            r55.l0();
            throw null;
        }
        vo1 vo1Var = (vo1) next;
        StringBuilder sb2 = new StringBuilder("    {\n      \"id\": ");
        long j2 = vo1Var.a;
        ArrayList arrayList = vo1Var.l;
        sb2.append(j2);
        sb2.append(",\n      \"code\": ");
        sb2.append(vo1Var.b);
        sb2.append(",\n      \"name\": ");
        sb2.append(y06.b0(vo1Var.c));
        sb2.append(",\n      \"pkg\": ");
        sb2.append(y06.b0(vo1Var.d));
        sb2.append(",\n      \"sdk\": ");
        sb2.append(vo1Var.e);
        sb2.append(",\n      \"device\": ");
        sb2.append(y06.b0(vo1Var.f));
        sb2.append(",\n      \"thread\": ");
        sb2.append(y06.b0(vo1Var.g));
        sb2.append(",\n      \"count\": ");
        sb2.append(vo1Var.i);
        sb2.append(",\n      \"firstAt\": ");
        sb2.append(vo1Var.j);
        sb2.append(",\n      \"lastAt\": ");
        sb2.append(vo1Var.k);
        sb2.append(",\n");
        if (arrayList.isEmpty()) {
            sb2.append("      \"devices\": [],\n");
        } else {
            sb2.append("      \"devices\": [\n");
            sb2.append(i81.Q0(arrayList, ",\n", null, null, new nj1((byte) 10), 30));
            sb2.append("\n      ],\n");
        }
        sb2.append("      \"trace\": ");
        sb2.append(y06.b0(vo1Var.h));
        sb2.append('\n');
        sb2.append(i == r55.R(listK1) ? "    }\n" : "    },\n");
        String string2 = sb2.toString();
        this.k0 = kx7Var;
        this.Z = listK1;
        this.h0 = it;
        this.i0 = i2;
        this.j0 = (byte) 2;
        kx7Var.b(this, string2);
        return jm1Var;
    }
}
