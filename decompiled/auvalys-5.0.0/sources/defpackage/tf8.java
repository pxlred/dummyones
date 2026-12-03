package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tf8 extends n72 {
    public final i86 g = new i86();
    public final bv0 h = new bv0();
    public ta9 i;

    /* JADX WARN: Removed duplicated region for block: B:14:0x001a  */
    @Override // defpackage.n72
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final li5 w(oi5 oi5Var, ByteBuffer byteBuffer) {
        sf8 uf8Var;
        long j;
        long j2;
        i86 i86Var = this.g;
        bv0 bv0Var = this.h;
        ta9 ta9Var = this.i;
        if (ta9Var != null) {
            long j3 = oi5Var.n0;
            synchronized (ta9Var) {
                j2 = ta9Var.b;
            }
            if (j3 != j2) {
                ta9 ta9Var2 = new ta9(oi5Var.k0);
                this.i = ta9Var2;
                ta9Var2.a(oi5Var.k0 - oi5Var.n0);
            }
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        i86Var.L(iLimit, bArrArray);
        bv0Var.k(iLimit, bArrArray);
        bv0Var.o(39);
        long jG = (bv0Var.g(1) << 32) | bv0Var.g(32);
        bv0Var.o(20);
        int iG = bv0Var.g(12);
        int iG2 = bv0Var.g(8);
        i86Var.O(14);
        if (iG2 == 0) {
            uf8Var = new uf8();
        } else if (iG2 == 255) {
            long jC = i86Var.C();
            int i = iG - 4;
            i86Var.k(new byte[i], 0, i);
            uf8Var = new xv6((byte) 0, jC, jG);
        } else if (iG2 == 4) {
            int iA = i86Var.A();
            ArrayList arrayList = new ArrayList(iA);
            for (int i2 = 0; i2 < iA; i2++) {
                i86Var.C();
                boolean z = (i86Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int iA2 = i86Var.A();
                    boolean z2 = (iA2 & 64) != 0;
                    boolean z3 = (iA2 & 32) != 0;
                    if (z2) {
                        i86Var.C();
                    }
                    if (!z2) {
                        int iA3 = i86Var.A();
                        ArrayList arrayList3 = new ArrayList(iA3);
                        for (int i3 = 0; i3 < iA3; i3++) {
                            i86Var.A();
                            i86Var.C();
                            arrayList3.add(new ww6((byte) 25));
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        i86Var.A();
                        i86Var.C();
                    }
                    i86Var.H();
                    i86Var.A();
                    i86Var.A();
                }
                ww6 ww6Var = new ww6((byte) 26);
                Collections.unmodifiableList(arrayList2);
                arrayList.add(ww6Var);
            }
            uf8Var = new uf8();
            Collections.unmodifiableList(arrayList);
        } else if (iG2 == 5) {
            ta9 ta9Var3 = this.i;
            i86Var.C();
            boolean z4 = (i86Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int iA4 = i86Var.A();
                boolean z5 = (iA4 & 64) != 0;
                boolean z6 = (iA4 & 32) != 0;
                boolean z7 = (iA4 & 16) != 0;
                long jD = (!z5 || z7) ? -9223372036854775807L : xv6.d(jG, i86Var);
                if (!z5) {
                    int iA5 = i86Var.A();
                    ArrayList arrayList4 = new ArrayList(iA5);
                    for (int i4 = 0; i4 < iA5; i4++) {
                        i86Var.A();
                        ta9Var3.b(!z7 ? xv6.d(jG, i86Var) : -9223372036854775807L);
                        arrayList4.add(new ww6((byte) 24));
                    }
                    list = arrayList4;
                }
                if (z6) {
                    i86Var.A();
                    i86Var.C();
                }
                i86Var.H();
                i86Var.A();
                i86Var.A();
                j = jD;
            }
            uf8Var = new xv6(j, ta9Var3.b(j), list);
        } else if (iG2 != 6) {
            uf8Var = null;
        } else {
            ta9 ta9Var4 = this.i;
            long jD2 = xv6.d(jG, i86Var);
            uf8Var = new xv6((byte) 2, jD2, ta9Var4.b(jD2));
        }
        return uf8Var == null ? new li5(new ji5[0]) : new li5(uf8Var);
    }
}
