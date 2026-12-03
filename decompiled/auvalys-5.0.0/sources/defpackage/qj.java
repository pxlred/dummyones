package defpackage;

import android.database.sqlite.SQLiteQuery;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qj implements y13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ qj(wp7 wp7Var, List list) {
        this.X = (byte) 4;
        this.Y = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0060  */
    @Override // defpackage.y13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) throws IOException {
        boolean z;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj5 = this.Y;
        switch (b) {
            case 0:
                rj rjVar = (rj) obj5;
                qh9 qh9VarB = ((bw2) rjVar.i0).b((aw2) obj, (ax2) obj2, ((ww2) obj3).a, ((xw2) obj4).a);
                if (!(qh9VarB instanceof ph9)) {
                    z44 z44Var = new z44(qh9VarB, rjVar.n0);
                    rjVar.n0 = z44Var;
                    Object obj6 = z44Var.h0;
                    obj6.getClass();
                    break;
                } else {
                    Object obj7 = ((ph9) qh9VarB).X;
                    obj7.getClass();
                    break;
                }
            case 1:
                RandomAccessFile randomAccessFile = (RandomAccessFile) obj5;
                long jLongValue = ((Long) obj).longValue();
                byte[] bArr = (byte[]) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                int iIntValue2 = ((Integer) obj4).intValue();
                bArr.getClass();
                randomAccessFile.seek(jLongValue);
                break;
            case 2:
                SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
                sQLiteQuery.getClass();
                ((ds8) obj5).F(new hz2(sQLiteQuery));
                break;
            case 3:
                lv4 lv4Var = (lv4) obj5;
                ((Integer) obj2).getClass();
                lf1 lf1Var = (lf1) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((o94) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue3 & 1, (iIntValue3 & 129) != 128)) {
                    b33Var.V();
                    break;
                } else {
                    mj7.Q(lv4Var.a, b33Var, 0);
                    break;
                }
            case 4:
                List list = (List) obj5;
                int iIntValue4 = ((Integer) obj2).intValue();
                lf1 lf1Var2 = (lf1) obj3;
                int iIntValue5 = ((Integer) obj4).intValue();
                ((o94) obj).getClass();
                if ((iIntValue5 & 48) == 0) {
                    iIntValue5 |= ((b33) lf1Var2).e(iIntValue4) ? 32 : 16;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue5 & 1, (iIntValue5 & 145) != 144)) {
                    b33Var2.V();
                    break;
                } else {
                    list.get(iIntValue4).getClass();
                    df5.b();
                    break;
                }
            case 5:
                ce1 ce1Var = (ce1) obj5;
                s84 s84Var = (s84) obj;
                ((Integer) obj2).getClass();
                lf1 lf1Var3 = (lf1) obj3;
                int iIntValue6 = ((Integer) obj4).intValue();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= ((b33) lf1Var3).g(s84Var) ? 4 : 2;
                }
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue6 & 1, (iIntValue6 & 131) != 130)) {
                    b33Var3.V();
                    break;
                } else {
                    ce1Var.d(s84Var, b33Var3, Integer.valueOf(iIntValue6 & 14));
                    break;
                }
            case 6:
                x13 x13Var = (x13) obj5;
                o94 o94Var = (o94) obj;
                ((Integer) obj2).intValue();
                lf1 lf1Var4 = (lf1) obj3;
                int iIntValue7 = ((Integer) obj4).intValue();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= ((b33) lf1Var4).g(o94Var) ? 4 : 2;
                }
                b33 b33Var4 = (b33) lf1Var4;
                if (!b33Var4.S(iIntValue7 & 1, (iIntValue7 & 131) != 130)) {
                    b33Var4.V();
                    break;
                } else {
                    x13Var.d(o94Var, b33Var4, Integer.valueOf(iIntValue7 & 14));
                    break;
                }
            default:
                pv7 pv7Var = (pv7) obj5;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                x64 x64Var = (x64) obj2;
                dy5 dy5Var = (dy5) obj3;
                ou7 ou7Var = (ou7) obj4;
                long jD = x64Var.D();
                float fIntBitsToFloat = (int) (jD >> 32);
                float fIntBitsToFloat2 = (int) (jD & 4294967295L);
                long j = dy5Var.a;
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
                if (0.0f > fIntBitsToFloat3 || fIntBitsToFloat3 > fIntBitsToFloat) {
                    z = false;
                } else {
                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
                    if (0.0f <= fIntBitsToFloat4 && fIntBitsToFloat4 <= fIntBitsToFloat2) {
                        z = true;
                    }
                }
                long jFloatToRawIntBits = dy5Var.a;
                if (!z) {
                    int i = (int) (jFloatToRawIntBits >> 32);
                    if (Float.intBitsToFloat(i) < 0.0f) {
                        fIntBitsToFloat = 0.0f;
                    } else if (Float.intBitsToFloat(i) <= fIntBitsToFloat) {
                        fIntBitsToFloat = Float.intBitsToFloat(i);
                    }
                    int i2 = (int) (jFloatToRawIntBits & 4294967295L);
                    if (Float.intBitsToFloat(i2) < 0.0f) {
                        fIntBitsToFloat2 = 0.0f;
                    } else if (Float.intBitsToFloat(i2) <= fIntBitsToFloat2) {
                        fIntBitsToFloat2 = Float.intBitsToFloat(i2);
                    }
                    jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
                }
                long jA = pv7Var.a(x64Var, jFloatToRawIntBits);
                if ((9223372034707292159L & jA) != 9205357640488583168L) {
                    pv7Var.n(zBooleanValue);
                    pv7Var.v0 = null;
                    pv7Var.s(jA, 9205357640488583168L, false, ou7Var);
                    kv2.a(pv7Var.l0);
                    pv7Var.p(false);
                    pv7Var.w0 = true;
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ qj(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }
}
