package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class kc5 implements gx {
    public final /* synthetic */ byte X;
    public final /* synthetic */ oc5 Y;

    public /* synthetic */ kc5(oc5 oc5Var, byte b) {
        this.X = b;
        this.Y = oc5Var;
    }

    @Override // defpackage.gx
    public final tk4 apply(Object obj) {
        Object obj2;
        Object obj3;
        byte b = this.X;
        z22 z22Var = z22.X;
        de4 de4Var = (de4) obj;
        switch (b) {
            case 0:
                w02.F("LibraryResult must not be null", de4Var);
                lz7 lz7Var = new lz7();
                if (de4Var.a != 0 || (obj2 = de4Var.c) == null) {
                    lz7Var.k(null);
                } else {
                    fc5 fc5Var = (fc5) obj2;
                    byte[] bArr = fc5Var.d.k;
                    if (bArr == null) {
                        lz7Var.k(lc4.a(fc5Var, null));
                    } else {
                        tk4 tk4VarH = this.Y.p0.m.H(bArr);
                        lz7Var.a(new lc5(lz7Var, tk4VarH, (byte) 0), z22Var);
                        tk4VarH.a(new g0((Object) tk4VarH, (Object) lz7Var, (Object) fc5Var, (byte) 14), z22Var);
                    }
                }
                return lz7Var;
            default:
                w02.F("LibraryResult must not be null", de4Var);
                lz7 lz7Var2 = new lz7();
                if (de4Var.a != 0 || (obj3 = de4Var.c) == null) {
                    lz7Var2.k(null);
                } else {
                    fm3 fm3Var = (fm3) obj3;
                    if (fm3Var.isEmpty()) {
                        lz7Var2.k(new ArrayList());
                    } else {
                        ArrayList arrayList = new ArrayList();
                        lz7Var2.a(new vp2((Object) lz7Var2, (Object) arrayList, (byte) 13), z22Var);
                        AtomicInteger atomicInteger = new AtomicInteger(0);
                        oc5 oc5Var = this.Y;
                        qm0 qm0Var = new qm0(oc5Var, atomicInteger, fm3Var, arrayList, lz7Var2);
                        for (int i = 0; i < fm3Var.size(); i++) {
                            byte[] bArr2 = ((fc5) fm3Var.get(i)).d.k;
                            if (bArr2 == null) {
                                arrayList.add(null);
                                qm0Var.run();
                            } else {
                                tk4 tk4VarH2 = oc5Var.p0.m.H(bArr2);
                                arrayList.add(tk4VarH2);
                                tk4VarH2.a(qm0Var, z22Var);
                            }
                        }
                    }
                }
                return lz7Var2;
        }
    }
}
