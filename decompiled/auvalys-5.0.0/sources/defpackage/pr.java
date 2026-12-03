package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pr extends vt8 implements x13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pr(xs1 xs1Var, ek1 ek1Var) {
        super(3, ek1Var);
        this.i0 = (byte) 1;
        this.k0 = xs1Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        byte b2 = 3;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                pr prVar = new pr(b2, (ek1) obj3, (byte) 0);
                prVar.k0 = (String) obj;
                prVar.j0 = zBooleanValue;
                return prVar.q(dj9Var);
            case 1:
                return new pr((xs1) this.k0, (ek1) obj3).q(dj9Var);
            case 2:
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                pr prVar2 = new pr(b2, (ek1) obj3, (byte) 2);
                prVar2.k0 = (yg2) obj;
                prVar2.j0 = zBooleanValue2;
                return prVar2.q(dj9Var);
            case 3:
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                pr prVar3 = new pr(b2, (ek1) obj3, b2);
                prVar3.k0 = (cd) obj;
                prVar3.j0 = zBooleanValue3;
                return prVar3.q(dj9Var);
            case 4:
                boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                pr prVar4 = new pr(b2, (ek1) obj3, (byte) 4);
                prVar4.k0 = (zd) obj;
                prVar4.j0 = zBooleanValue4;
                return prVar4.q(dj9Var);
            case 5:
                boolean zBooleanValue5 = ((Boolean) obj2).booleanValue();
                pr prVar5 = new pr(b2, (ek1) obj3, (byte) 5);
                prVar5.k0 = (jv) obj;
                prVar5.j0 = zBooleanValue5;
                return prVar5.q(dj9Var);
            case 6:
                boolean zBooleanValue6 = ((Boolean) obj2).booleanValue();
                pr prVar6 = new pr(b2, (ek1) obj3, (byte) 6);
                prVar6.k0 = (jd8) obj;
                prVar6.j0 = zBooleanValue6;
                return prVar6.q(dj9Var);
            case 7:
                boolean zBooleanValue7 = ((Boolean) obj2).booleanValue();
                pr prVar7 = new pr(b2, (ek1) obj3, (byte) 7);
                prVar7.k0 = (Long) obj;
                prVar7.j0 = zBooleanValue7;
                return prVar7.q(dj9Var);
            case 8:
                boolean zBooleanValue8 = ((Boolean) obj).booleanValue();
                pr prVar8 = new pr(b2, (ek1) obj3, (byte) 8);
                prVar8.j0 = zBooleanValue8;
                prVar8.k0 = (rz4) obj2;
                return prVar8.q(dj9Var);
            default:
                ((Boolean) obj2).getClass();
                pr prVar9 = new pr(b2, (ek1) obj3, (byte) 9);
                prVar9.k0 = (uo2) obj;
                return prVar9.q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws IOException {
        Object next;
        byte b = this.i0;
        jm1 jm1Var = jm1.X;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                String str = (String) this.k0;
                boolean z = this.j0;
                x32.R(obj);
                return new g76(str, Boolean.valueOf(z));
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    xs1 xs1Var = (xs1) this.k0;
                    this.j0 = true;
                    if (xs1Var.a(this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 2:
                yg2 yg2Var = (yg2) this.k0;
                boolean z3 = this.j0;
                x32.R(obj);
                if (!z3) {
                    return null;
                }
                p34 p34Var = kh2.a;
                yg2Var.getClass();
                og2 og2Var = yg2Var.b;
                if (tt3.o0(og2Var, ng2.INSTANCE)) {
                    List list = yg2Var.a;
                    list.getClass();
                    ArrayList arrayListO0 = s22.o0(list);
                    return new vg2(s22.l(arrayListO0), arrayListO0);
                }
                if (!(og2Var instanceof mg2)) {
                    k91.d();
                    return null;
                }
                Iterator it = yg2Var.d.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (tt3.o0(((gh2) next).a, ((mg2) og2Var).a)) {
                        }
                    } else {
                        next = null;
                    }
                }
                gh2 gh2Var = (gh2) next;
                if (gh2Var != null) {
                    return new vg2(gh2Var.c, gh2Var.d);
                }
                return null;
            case 3:
                cd cdVar = (cd) this.k0;
                boolean z4 = this.j0;
                x32.R(obj);
                return new g76(cdVar, Boolean.valueOf(z4));
            case 4:
                zd zdVar = (zd) this.k0;
                boolean z5 = this.j0;
                x32.R(obj);
                return new g76(zdVar, Boolean.valueOf(z5));
            case 5:
                jv jvVar = (jv) this.k0;
                boolean z6 = this.j0;
                x32.R(obj);
                return new g76(jvVar, Boolean.valueOf(z6));
            case 6:
                jd8 jd8Var = (jd8) this.k0;
                boolean z7 = this.j0;
                x32.R(obj);
                return new g76(jd8Var, Boolean.valueOf(z7));
            case 7:
                Long l = (Long) this.k0;
                boolean z8 = this.j0;
                x32.R(obj);
                if (z8) {
                    return new Long(l != null ? l.longValue() : 0L);
                }
                return null;
            case 8:
                boolean z9 = this.j0;
                rz4 rz4Var = (rz4) this.k0;
                x32.R(obj);
                return new g76(Boolean.valueOf(z9), rz4Var);
            default:
                boolean z10 = this.j0;
                if (!z10) {
                    x32.R(obj);
                    uo2 uo2Var = (uo2) this.k0;
                    this.j0 = true;
                    if (!uo2Var.b.get()) {
                        Object objJ = t32.J(uo2Var.a, new kd(uo2Var, ek1Var, (byte) 2), this);
                        return objJ == jm1Var ? jm1Var : objJ;
                    }
                    qi0.p("This scope has already been closed.");
                } else {
                    if (z10) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pr(int i, ek1 ek1Var, byte b) {
        super(i, ek1Var);
        this.i0 = b;
    }
}
