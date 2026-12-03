package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dq extends n72 {
    public final /* synthetic */ byte g;

    public /* synthetic */ dq(byte b) {
        this.g = b;
    }

    @Override // defpackage.n72
    public final li5 w(oi5 oi5Var, ByteBuffer byteBuffer) {
        switch (this.g) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                bv0 bv0Var = new bv0(byteBuffer.limit(), byteBuffer.array());
                bv0Var.o(12);
                int iD = (bv0Var.d() + bv0Var.g(12)) - 4;
                bv0Var.o(44);
                bv0Var.p(bv0Var.g(12));
                bv0Var.o(16);
                ArrayList arrayList = new ArrayList();
                while (bv0Var.d() < iD) {
                    bv0Var.o(48);
                    int iG = bv0Var.g(8);
                    bv0Var.o(4);
                    int iD2 = bv0Var.d() + bv0Var.g(12);
                    String str = null;
                    String str2 = null;
                    while (bv0Var.d() < iD2) {
                        int iG2 = bv0Var.g(8);
                        int iG3 = bv0Var.g(8);
                        int iD3 = bv0Var.d() + iG3;
                        if (iG2 == 2) {
                            int iG4 = bv0Var.g(16);
                            bv0Var.o(8);
                            if (iG4 == 3) {
                                while (bv0Var.d() < iD3) {
                                    int iG5 = bv0Var.g(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[iG5];
                                    bv0Var.j(iG5, bArr);
                                    String str3 = new String(bArr, charset);
                                    int iG6 = bv0Var.g(8);
                                    for (int i = 0; i < iG6; i++) {
                                        bv0Var.p(bv0Var.g(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (iG2 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[iG3];
                            bv0Var.j(iG3, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        bv0Var.m(iD3 * 8);
                    }
                    bv0Var.m(iD2 * 8);
                    if (str != null && str2 != null) {
                        arrayList.add(new cq(iG, str.concat(str2)));
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new li5(arrayList);
            default:
                i86 i86Var = new i86(byteBuffer.limit(), byteBuffer.array());
                String strV = i86Var.v();
                strV.getClass();
                String strV2 = i86Var.v();
                strV2.getClass();
                return new li5(new ej2(strV, strV2, i86Var.u(), i86Var.u(), Arrays.copyOfRange(i86Var.a, i86Var.b, i86Var.c)));
        }
    }
}
