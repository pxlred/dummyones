package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gv0 implements ar8, p73 {
    public final List X;

    public /* synthetic */ gv0(List list) {
        this.X = list;
    }

    @Override // defpackage.p73
    public String a(Object obj) {
        return ((oc9) obj).a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3 */
    public List b(yy2 yy2Var) {
        String str;
        int i;
        List listSingletonList;
        i86 i86Var = new i86((byte[]) yy2Var.h0);
        ArrayList arrayList = this.X;
        while (i86Var.a() > 0) {
            int iA = i86Var.A();
            int iA2 = i86Var.b + i86Var.A();
            if (iA == 134) {
                arrayList = new ArrayList();
                int iA3 = i86Var.A() & 31;
                for (int i2 = 0; i2 < iA3; i2++) {
                    String strY = i86Var.y(3, StandardCharsets.UTF_8);
                    int iA4 = i86Var.A();
                    boolean z = (iA4 & 128) != 0;
                    if (z) {
                        i = iA4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte bA = (byte) i86Var.A();
                    i86Var.O(1);
                    if (z) {
                        boolean z2 = (bA & 64) != 0;
                        byte[] bArr = a71.a;
                        listSingletonList = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        listSingletonList = null;
                    }
                    ix2 ix2Var = new ix2();
                    ix2Var.n = tj5.k(str);
                    ix2Var.d = strY;
                    ix2Var.K = i;
                    ix2Var.q = listSingletonList;
                    arrayList.add(new jx2(ix2Var));
                }
            }
            i86Var.N(iA2);
            arrayList = arrayList;
        }
        return arrayList;
    }

    @Override // defpackage.ar8
    public int f(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // defpackage.p73
    public Iterator g() {
        return this.X.iterator();
    }

    @Override // defpackage.ar8
    public long k(int i) {
        w02.A(i == 0);
        return 0L;
    }

    @Override // defpackage.ar8
    public List l(long j) {
        return j >= 0 ? this.X : Collections.EMPTY_LIST;
    }

    @Override // defpackage.ar8
    public int q() {
        return 1;
    }
}
