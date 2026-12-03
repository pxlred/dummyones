package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.LruCache;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ym1 {
    public static final ym1 a = new ym1();
    public static final LruCache b = new LruCache(6);
    public static final LruCache c = new LruCache(48);
    public static final LruCache d = new LruCache(4);

    public static void b(int[] iArr, int[] iArr2, int i, int i2, int i3, boolean z) {
        int i4 = z ? i2 : i;
        int i5 = z ? i : i2;
        int i6 = (i3 * 2) + 1;
        for (int i7 = 0; i7 < i4; i7++) {
            int i8 = -i3;
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            if (i8 <= i3) {
                while (true) {
                    int i13 = i8;
                    int iC = c(i5, i7, i, i13, z, iArr);
                    i9 += iC >>> 24;
                    i10 += (iC >> 16) & 255;
                    i11 += (iC >> 8) & 255;
                    i12 += iC & 255;
                    if (i13 == i3) {
                        break;
                    } else {
                        i8 = i13 + 1;
                    }
                }
            }
            for (int i14 = 0; i14 < i5; i14++) {
                iArr2[z ? (i7 * i) + i14 : (i14 * i) + i7] = ((i9 / i6) << 24) | ((i10 / i6) << 16) | ((i11 / i6) << 8) | (i12 / i6);
                int iC2 = c(i5, i7, i, i14 - i3, z, iArr);
                int iC3 = c(i5, i7, i, i14 + i3 + 1, z, iArr);
                i9 += (iC3 >>> 24) - (iC2 >>> 24);
                i10 += ((iC3 >> 16) & 255) - ((iC2 >> 16) & 255);
                i11 += ((iC3 >> 8) & 255) - ((iC2 >> 8) & 255);
                i12 += (iC3 & 255) - (iC2 & 255);
            }
        }
    }

    public static final int c(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        int iB = v62.B(i4, 0, i - 1);
        return z ? iArr[(i2 * i3) + iB] : iArr[(iB * i3) + i2];
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Context context, String str, fk1 fk1Var) {
        sm1 sm1Var;
        String str2;
        lj3 lj3Var;
        if (fk1Var instanceof sm1) {
            sm1Var = (sm1) fk1Var;
            int i = sm1Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                sm1Var.k0 = i - Integer.MIN_VALUE;
            } else {
                sm1Var = new sm1(this, fk1Var);
            }
        }
        Object objE = sm1Var.i0;
        int i2 = sm1Var.k0;
        LruCache lruCache = b;
        byte b2 = 1;
        ek1 ek1Var = null;
        Object obj = jm1.X;
        if (i2 == 0) {
            x32.R(objE);
            lj3 lj3Var2 = (lj3) lruCache.get(str);
            if (lj3Var2 != null) {
                return lj3Var2;
            }
            sm1Var.h0 = str;
            sm1Var.k0 = 1;
            objE = e(context, str, 48, sm1Var);
            if (objE != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = sm1Var.h0;
            x32.R(objE);
            lj3Var = (lj3) objE;
            if (lj3Var != null) {
                lruCache.put(str2, lj3Var);
                return lj3Var;
            }
            return null;
        }
        str = sm1Var.h0;
        x32.R(objE);
        Bitmap bitmap = (Bitmap) objE;
        if (bitmap != null) {
            px1 px1Var = w32.a;
            qe qeVar = new qe(bitmap, ek1Var, b2);
            sm1Var.h0 = str;
            sm1Var.k0 = 2;
            objE = rr5.x0(px1Var, qeVar, sm1Var);
            if (objE != obj) {
                str2 = str;
                lj3Var = (lj3) objE;
                if (lj3Var != null) {
                }
            }
            return obj;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Context context, String str, fk1 fk1Var) {
        tm1 tm1Var;
        String str2;
        rm1 rm1Var;
        if (fk1Var instanceof tm1) {
            tm1Var = (tm1) fk1Var;
            int i = tm1Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                tm1Var.k0 = i - Integer.MIN_VALUE;
            } else {
                tm1Var = new tm1(this, fk1Var);
            }
        }
        Object objA = tm1Var.i0;
        int i2 = tm1Var.k0;
        LruCache lruCache = d;
        ek1 ek1Var = null;
        Object obj = jm1.X;
        if (i2 == 0) {
            x32.R(objA);
            rm1 rm1Var2 = (rm1) lruCache.get(str);
            if (rm1Var2 != null) {
                return rm1Var2;
            }
            tm1Var.h0 = str;
            tm1Var.k0 = 1;
            objA = a(context, str, tm1Var);
            if (objA != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = tm1Var.h0;
            x32.R(objA);
            rm1Var = (rm1) objA;
            if (rm1Var != null) {
                lruCache.put(str2, rm1Var);
                return rm1Var;
            }
            return null;
        }
        str = tm1Var.h0;
        x32.R(objA);
        lj3 lj3Var = (lj3) objA;
        if (lj3Var != null) {
            px1 px1Var = w32.a;
            c7 c7Var = new c7(lj3Var, ek1Var, (byte) 11);
            tm1Var.h0 = str;
            tm1Var.k0 = 2;
            objA = rr5.x0(px1Var, c7Var, tm1Var);
            if (objA != obj) {
                str2 = str;
                rm1Var = (rm1) objA;
                if (rm1Var != null) {
                }
            }
            return obj;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Context context, String str, int i, fk1 fk1Var) {
        um1 um1Var;
        ti3 ti3Var;
        if (fk1Var instanceof um1) {
            um1Var = (um1) fk1Var;
            int i2 = um1Var.j0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                um1Var.j0 = i2 - Integer.MIN_VALUE;
            } else {
                um1Var = new um1(this, fk1Var);
            }
        }
        Object objB = um1Var.h0;
        int i3 = um1Var.j0;
        try {
            if (i3 == 0) {
                x32.R(objB);
                vk3 vk3Var = new vk3(context);
                vk3Var.c = str;
                vk3Var.c(i);
                bl3.a(vk3Var);
                yk3 yk3VarA = vk3Var.a();
                p77 p77VarA = y58.a(context);
                um1Var.j0 = 1;
                objB = p77VarA.b(yk3VarA, um1Var);
                jm1 jm1Var = jm1.X;
                if (objB == jm1Var) {
                    return jm1Var;
                }
            } else {
                if (i3 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(objB);
            }
            lr8 lr8Var = objB instanceof lr8 ? (lr8) objB : null;
            if (lr8Var != null && (ti3Var = lr8Var.a) != null) {
                return q42.b0(ti3Var);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(Context context, String str, int i, fk1 fk1Var) {
        vm1 vm1Var;
        if (fk1Var instanceof vm1) {
            vm1Var = (vm1) fk1Var;
            int i2 = vm1Var.j0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vm1Var.j0 = i2 - Integer.MIN_VALUE;
            } else {
                vm1Var = new vm1(this, fk1Var);
            }
        }
        Object objE = vm1Var.h0;
        int i3 = vm1Var.j0;
        if (i3 == 0) {
            x32.R(objE);
            vm1Var.j0 = 1;
            objE = e(context, str, i, vm1Var);
            Object obj = jm1.X;
            if (objE == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objE);
        }
        Bitmap bitmap = (Bitmap) objE;
        if (bitmap == null || bitmap.getConfig() == Bitmap.Config.HARDWARE) {
            return null;
        }
        bitmap.prepareToDraw();
        return bitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(Context context, String str, float f, fk1 fk1Var) {
        wm1 wm1Var;
        float f2;
        String str2;
        String str3;
        Float f3;
        if (fk1Var instanceof wm1) {
            wm1Var = (wm1) fk1Var;
            int i = wm1Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                wm1Var.m0 = i - Integer.MIN_VALUE;
            } else {
                wm1Var = new wm1(this, fk1Var);
            }
        }
        Object objX0 = wm1Var.k0;
        int i2 = wm1Var.m0;
        LruCache lruCache = c;
        Object obj = jm1.X;
        if (i2 == 0) {
            x32.R(objX0);
            float fRound = Math.round(f * 10.0f) / 10.0f;
            String str4 = str + "#" + fRound;
            Float f4 = (Float) lruCache.get(str4);
            if (f4 != null) {
                return new Float(f4.floatValue());
            }
            wm1Var.h0 = str4;
            wm1Var.i0 = f;
            wm1Var.j0 = fRound;
            wm1Var.m0 = 1;
            Object objE = e(context, str, 64, wm1Var);
            if (objE != obj) {
                objX0 = objE;
                f2 = fRound;
                str2 = str4;
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str3 = wm1Var.h0;
            x32.R(objX0);
            f3 = (Float) objX0;
            if (f3 != null) {
                float fFloatValue = f3.floatValue();
                lruCache.put(str3, new Float(fFloatValue));
                return new Float(fFloatValue);
            }
            return null;
        }
        f2 = wm1Var.j0;
        f = wm1Var.i0;
        str2 = wm1Var.h0;
        x32.R(objX0);
        Bitmap bitmap = (Bitmap) objX0;
        if (bitmap != null) {
            px1 px1Var = w32.a;
            xm1 xm1Var = new xm1(bitmap, f2, null);
            wm1Var.h0 = str2;
            wm1Var.i0 = f;
            wm1Var.j0 = f2;
            wm1Var.m0 = 2;
            objX0 = rr5.x0(px1Var, xm1Var, wm1Var);
            if (objX0 != obj) {
                str3 = str2;
                f3 = (Float) objX0;
                if (f3 != null) {
                }
            }
            return obj;
        }
        return null;
    }
}
