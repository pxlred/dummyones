package defpackage;

import android.os.Bundle;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class l0 extends h23 implements h13 {
    public final /* synthetic */ byte l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l0(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.l0 = b;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        Object[] objArr;
        Object[] objArr2;
        int i;
        byte b = this.l0;
        byte b2 = 3;
        ek1 ek1Var = null;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.Y;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                s0 s0Var = (s0) obj2;
                eq5 eq5Var = s0Var.I0;
                if (zBooleanValue) {
                    s0Var.C1();
                } else {
                    if (s0Var.u0 != null) {
                        Object[] objArr3 = eq5Var.c;
                        long[] jArr = eq5Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            byte b3 = 0;
                            int i2 = 0;
                            while (true) {
                                long j = jArr[i2];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i3 = 8;
                                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                                    int i5 = 0;
                                    while (i5 < i4) {
                                        if ((j & 255) < 128) {
                                            i = i3;
                                            objArr2 = objArr3;
                                            rr5.Y(s0Var.f1(), null, null, new q0(s0Var, (gv6) objArr3[(i2 << 3) + i5], ek1Var, b3), 3);
                                        } else {
                                            objArr2 = objArr3;
                                            i = i3;
                                        }
                                        j >>= i;
                                        i5++;
                                        i3 = i;
                                        objArr3 = objArr2;
                                    }
                                    objArr = objArr3;
                                    if (i4 == i3) {
                                    }
                                } else {
                                    objArr = objArr3;
                                }
                                if (i2 != length) {
                                    i2++;
                                    objArr3 = objArr;
                                }
                            }
                        }
                        gv6 gv6Var = s0Var.K0;
                        if (gv6Var != null) {
                            rr5.Y(s0Var.f1(), null, null, new q0(s0Var, gv6Var, ek1Var, (byte) 1), 3);
                        }
                    }
                    eq5Var.a();
                    s0Var.K0 = null;
                    s0Var.D1();
                }
                return dj9Var;
            case 1:
                tk7 tk7Var = (tk7) obj;
                tk7Var.getClass();
                ((zt5) obj2).d(tk7Var);
                return dj9Var;
            case 2:
                tk7 tk7Var2 = (tk7) obj;
                tk7Var2.getClass();
                ((zt5) obj2).d(tk7Var2);
                return dj9Var;
            case 3:
                tk7 tk7Var3 = (tk7) obj;
                tk7Var3.getClass();
                ((zt5) obj2).d(tk7Var3);
                return dj9Var;
            case 4:
                oc9 oc9Var = (oc9) obj;
                oc9Var.getClass();
                ((th6) obj2).l(oc9Var);
                return dj9Var;
            case 5:
                tk7 tk7Var4 = (tk7) obj;
                tk7Var4.getClass();
                ((zt5) obj2).d(tk7Var4);
                return dj9Var;
            case 6:
                oc9 oc9Var2 = (oc9) obj;
                oc9Var2.getClass();
                th6 th6Var = (th6) obj2;
                th6Var.getClass();
                List listY = r55.Y(n72.b0(oc9Var2));
                if (!listY.isEmpty()) {
                    Bundle bundleT = th6.t(listY);
                    bundleT.putBoolean("next", true);
                    th6.r(th6Var, "auvalys.ENQUEUE", bundleT, null, 4);
                }
                return dj9Var;
            case 7:
                oc9 oc9Var3 = (oc9) obj;
                oc9Var3.getClass();
                th6 th6Var2 = (th6) obj2;
                th6Var2.getClass();
                th6Var2.a(r55.Y(n72.b0(oc9Var3)));
                return dj9Var;
            case 8:
                tk7 tk7Var5 = (tk7) obj;
                tk7Var5.getClass();
                ((zt5) obj2).d(tk7Var5);
                return dj9Var;
            case 9:
                String str = (String) obj;
                str.getClass();
                return ((hr7) obj2).c(str);
            case DictionaryEntry.BASE_FORM /* 10 */:
                zb2 zb2Var = (zb2) obj;
                zb2Var.getClass();
                return ((t91) obj2).l(zb2Var);
            case DictionaryEntry.READING /* 11 */:
                zb2 zb2Var2 = (zb2) obj;
                zb2Var2.getClass();
                return ((t91) obj2).l(zb2Var2);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                zb2 zb2Var3 = (zb2) obj;
                zb2Var3.getClass();
                return ((t91) obj2).l(zb2Var3);
            case 13:
                zb2 zb2Var4 = (zb2) obj;
                zb2Var4.getClass();
                return ((t91) obj2).l(zb2Var4);
            case 14:
                zb2 zb2Var5 = (zb2) obj;
                zb2Var5.getClass();
                return ((t91) obj2).l(zb2Var5);
            case 15:
                zb2 zb2Var6 = (zb2) obj;
                zb2Var6.getClass();
                return ((t91) obj2).l(zb2Var6);
            case 16:
                zb2 zb2Var7 = (zb2) obj;
                zb2Var7.getClass();
                return ((t91) obj2).l(zb2Var7);
            case 17:
                zb2 zb2Var8 = (zb2) obj;
                zb2Var8.getClass();
                return ((t91) obj2).l(zb2Var8);
            case 18:
                zb2 zb2Var9 = (zb2) obj;
                zb2Var9.getClass();
                return ((t91) obj2).l(zb2Var9);
            case 19:
                zb2 zb2Var10 = (zb2) obj;
                zb2Var10.getClass();
                return ((t91) obj2).l(zb2Var10);
            case 20:
                zb2 zb2Var11 = (zb2) obj;
                zb2Var11.getClass();
                return ((t91) obj2).l(zb2Var11);
            case 21:
                zb2 zb2Var12 = (zb2) obj;
                zb2Var12.getClass();
                return ((t91) obj2).l(zb2Var12);
            case 22:
                zb2 zb2Var13 = (zb2) obj;
                zb2Var13.getClass();
                return ((t91) obj2).l(zb2Var13);
            case 23:
                zb2 zb2Var14 = (zb2) obj;
                zb2Var14.getClass();
                return ((t91) obj2).l(zb2Var14);
            case 24:
                zb2 zb2Var15 = (zb2) obj;
                zb2Var15.getClass();
                return ((t91) obj2).l(zb2Var15);
            case 25:
                zb2 zb2Var16 = (zb2) obj;
                zb2Var16.getClass();
                return ((t91) obj2).l(zb2Var16);
            case 26:
                zb2 zb2Var17 = (zb2) obj;
                zb2Var17.getClass();
                return ((t91) obj2).l(zb2Var17);
            case 27:
                zb2 zb2Var18 = (zb2) obj;
                zb2Var18.getClass();
                return ((t91) obj2).l(zb2Var18);
            case 28:
                List<x53> list = (List) obj;
                list.getClass();
                e63 e63Var = (e63) obj2;
                e63Var.getClass();
                for (x53 x53Var : list) {
                    if (x53Var instanceof r53) {
                        e63Var.d(null);
                    } else if (x53Var instanceof v53) {
                        rr5.Y(e63Var.j0, null, lm1.h0, new lv((v53) x53Var, ek1Var, b2), 1);
                    }
                }
                return dj9Var;
            default:
                ((Set) obj).getClass();
                gu3 gu3Var = (gu3) obj2;
                ReentrantLock reentrantLock = gu3Var.d;
                reentrantLock.lock();
                try {
                    List listS1 = i81.s1(gu3Var.c.values());
                    reentrantLock.unlock();
                    Iterator it = listS1.iterator();
                    if (!it.hasNext()) {
                        return dj9Var;
                    }
                    ((ux5) it.next()).getClass();
                    throw null;
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
        }
    }
}
