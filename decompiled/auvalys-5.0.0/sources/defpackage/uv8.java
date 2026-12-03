package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class uv8 {
    public static final Set a = rt.i1(new String[]{"LM", "SE", "RDPN"});

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        if (r12 == r5) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066 A[PHI: r1 r6 r9 r10 r11 r12
      0x0066: PHI (r1v4 java.lang.String) = (r1v2 java.lang.String), (r1v8 java.lang.String) binds: [B:19:0x0056, B:27:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x0066: PHI (r6v2 aj0) = (r6v1 aj0), (r6v3 aj0) binds: [B:19:0x0056, B:27:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x0066: PHI (r9v8 int) = (r9v3 int), (r9v10 int) binds: [B:19:0x0056, B:27:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x0066: PHI (r10v4 byte) = (r10v2 byte), (r10v5 byte) binds: [B:19:0x0056, B:27:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x0066: PHI (r11v4 java.util.ArrayList) = (r11v2 java.util.ArrayList), (r11v5 java.util.ArrayList) binds: [B:19:0x0056, B:27:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x0066: PHI (r12v6 pk6) = (r12v4 pk6), (r12v12 pk6) binds: [B:19:0x0056, B:27:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007d -> B:26:0x0080). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(bq bqVar, String str, int i, fk1 fk1Var) {
        sv8 sv8Var;
        aj0 aj0Var;
        byte b;
        pk6 pk6Var;
        String str2;
        ArrayList arrayList;
        byte b2;
        aj0 aj0Var2;
        int i2;
        Serializable serializableY0;
        if (fk1Var instanceof sv8) {
            sv8Var = (sv8) fk1Var;
            int i3 = sv8Var.n0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sv8Var.n0 = i3 - Integer.MIN_VALUE;
            } else {
                sv8Var = new sv8(fk1Var);
            }
        }
        Object objW0 = sv8Var.m0;
        int i4 = sv8Var.n0;
        boolean z = false;
        jm1 jm1Var = jm1.X;
        if (i4 == 0) {
            x32.R(objW0);
            aj0Var = bqVar.f;
            sv8Var.h0 = aj0Var;
            sv8Var.k0 = i;
            sv8Var.n0 = 1;
            objW0 = aj0Var.W0(str, sv8Var);
            b = i;
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = sv8Var.l0;
                b2 = sv8Var.k0;
                arrayList = sv8Var.j0;
                pk6 pk6Var2 = sv8Var.i0;
                aj0Var2 = sv8Var.h0;
                x32.R(objW0);
                g76 g76Var = (g76) objW0;
                List list = (List) g76Var.X;
                String str3 = (String) g76Var.Y;
                n81.v0(arrayList, list);
                i2++;
                pk6 pk6Var3 = pk6Var2;
                str2 = str3;
                pk6Var = pk6Var3;
                if (!list.isEmpty()) {
                    if (str2 != null && i2 < b2) {
                        sv8Var.h0 = aj0Var2;
                        sv8Var.i0 = pk6Var;
                        sv8Var.j0 = arrayList;
                        sv8Var.k0 = b2;
                        sv8Var.l0 = i2;
                        sv8Var.n0 = 2;
                        serializableY0 = aj0Var2.Y0(str2, sv8Var);
                        if (serializableY0 != jm1Var) {
                            pk6Var2 = pk6Var;
                            objW0 = serializableY0;
                            g76 g76Var2 = (g76) objW0;
                            List list2 = (List) g76Var2.X;
                            String str32 = (String) g76Var2.Y;
                            n81.v0(arrayList, list2);
                            i2++;
                            pk6 pk6Var32 = pk6Var2;
                            str2 = str32;
                            pk6Var = pk6Var32;
                            if (!list2.isEmpty()) {
                            }
                        }
                        return jm1Var;
                    }
                }
                Integer num = pk6Var.g;
                if (str2 == null && (num == null ? !arrayList.isEmpty() : arrayList.size() >= num.intValue())) {
                    z = true;
                }
                return new qk6(pk6Var, arrayList, z);
            }
            byte b3 = sv8Var.k0;
            aj0Var = sv8Var.h0;
            x32.R(objW0);
            b = b3;
        }
        pk6Var = (pk6) objW0;
        ArrayList arrayList2 = new ArrayList(pk6Var.d);
        str2 = pk6Var.e;
        byte b4 = b;
        arrayList = arrayList2;
        b2 = b4;
        aj0Var2 = aj0Var;
        i2 = 0;
        if (str2 != null) {
            sv8Var.h0 = aj0Var2;
            sv8Var.i0 = pk6Var;
            sv8Var.j0 = arrayList;
            sv8Var.k0 = b2;
            sv8Var.l0 = i2;
            sv8Var.n0 = 2;
            serializableY0 = aj0Var2.Y0(str2, sv8Var);
            if (serializableY0 != jm1Var) {
            }
            return jm1Var;
        }
        Integer num2 = pk6Var.g;
        if (str2 == null) {
            z = true;
        }
        return new qk6(pk6Var, arrayList, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x006f -> B:35:0x0070). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(h13 h13Var, fk1 fk1Var) throws Exception {
        tv8 tv8Var;
        h13 h13Var2;
        int i;
        h13 h13Var3;
        if (fk1Var instanceof tv8) {
            tv8Var = (tv8) fk1Var;
            int i2 = tv8Var.k0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tv8Var.k0 = i2 - Integer.MIN_VALUE;
            } else {
                tv8Var = new tv8(fk1Var);
            }
        }
        Object obj = tv8Var.j0;
        int i3 = tv8Var.k0;
        Exception exc = null;
        jm1 jm1Var = jm1.X;
        try {
            if (i3 == 0) {
                x32.R(obj);
                h13Var2 = h13Var;
                i = 0;
                if (i < 3) {
                    if (i > 0) {
                        tv8Var.h0 = h13Var2;
                        tv8Var.i0 = i;
                        tv8Var.k0 = 1;
                        if (s38.z0(i * 1000, tv8Var) != jm1Var) {
                            h13Var3 = h13Var2;
                            h13Var2 = h13Var3;
                            tv8Var.h0 = h13Var2;
                            tv8Var.i0 = i;
                            tv8Var.k0 = 2;
                            Object objB = h13Var2.b(tv8Var);
                            if (objB == jm1Var) {
                            }
                        }
                    } else {
                        tv8Var.h0 = h13Var2;
                        tv8Var.i0 = i;
                        tv8Var.k0 = 2;
                        Object objB2 = h13Var2.b(tv8Var);
                        if (objB2 == jm1Var) {
                        }
                    }
                }
                if (exc != null) {
                    throw exc;
                }
                throw new IllegalStateException("read failed");
            }
            if (i3 == 1) {
                i = tv8Var.i0;
                h13Var3 = tv8Var.h0;
                x32.R(obj);
                h13Var2 = h13Var3;
                try {
                } catch (Exception e) {
                    exc = e;
                    if (exc instanceof v4a) {
                    }
                    i++;
                    if (i < 3) {
                    }
                    if (exc != null) {
                    }
                }
                tv8Var.h0 = h13Var2;
                tv8Var.i0 = i;
                tv8Var.k0 = 2;
                Object objB22 = h13Var2.b(tv8Var);
                return objB22 == jm1Var ? jm1Var : objB22;
            }
            if (i3 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = tv8Var.i0;
            h13 h13Var4 = tv8Var.h0;
            try {
                x32.R(obj);
                return obj;
            } catch (Exception e2) {
                exc = e2;
                h13Var2 = h13Var4;
                if ((exc instanceof v4a) || ((v4a) exc).X != 401) {
                    i++;
                    if (i < 3) {
                    }
                }
                if (exc != null) {
                }
            }
        } catch (CancellationException e3) {
            throw e3;
        }
    }
}
