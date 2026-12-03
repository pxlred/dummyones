package defpackage;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.provider.Settings;
import androidx.camera.camera2.compat.quirk.CloseCameraDeviceOnCameraGraphCloseQuirk;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class n85 implements nx5, s67, b07 {
    public static final n85 Z;
    public static final i33 h0;
    public static volatile n85 j0;
    public final /* synthetic */ byte X;
    public Object Y;
    public static final Object i0 = new Object();
    public static final ah7[] k0 = new ah7[0];

    static {
        byte b = 1;
        Z = new n85(new float[]{0.8951f, -0.7502f, 0.0389f, 0.2664f, 1.7135f, -0.0685f, -0.1614f, 0.0367f, 1.0296f}, b);
        h0 = new i33(b);
    }

    public n85(byte b) {
        this.X = b;
        switch (b) {
            case 3:
                break;
            case 4:
                this.Y = new or1((byte) 2);
                break;
            case 5:
                this.Y = new q4(this);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                this.Y = new AtomicInteger(0);
                break;
            case DictionaryEntry.READING /* 11 */:
                this.Y = new AtomicReference(null);
                break;
            case 17:
                this.Y = new ArrayDeque();
                break;
            case 18:
                this.Y = he2.X;
                break;
            case 23:
                h57 h57Var = w12.a;
                this.Y = (CloseCameraDeviceOnCameraGraphCloseQuirk) w12.a().b(CloseCameraDeviceOnCameraGraphCloseQuirk.class);
                break;
            case 27:
                TimeUnit.MINUTES.getClass();
                this.Y = new id2(yy8.h);
                break;
            case 28:
                this.Y = new or5();
                break;
            default:
                Object obj = h0;
                uz6 uz6Var = uz6.c;
                try {
                    obj = (fi5) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                }
                fi5[] fi5VarArr = {i33.b, obj};
                w55 w55Var = new w55();
                w55Var.a = fi5VarArr;
                Charset charset = dt3.a;
                this.Y = w55Var;
                break;
        }
    }

    public static n85 D(Context context) {
        n85 n85Var;
        synchronized (i0) {
            try {
                if (j0 == null) {
                    Context applicationContext = context.getApplicationContext();
                    n85 n85Var2 = new n85((byte) 3);
                    ka4 ka4Var = new ka4((byte) 6);
                    ka4Var.Y = applicationContext;
                    ka4Var.Z = applicationContext.getContentResolver();
                    n85Var2.Y = ka4Var;
                    j0 = n85Var2;
                }
                n85Var = j0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return n85Var;
    }

    public static void y(n85 n85Var, float f, float f2, int i) {
        eq eqVar = (eq) n85Var.Y;
        if ((i & 4) != 0) {
            f = Float.intBitsToFloat((int) (eqVar.F() >> 32));
        }
        float f3 = f;
        if ((i & 8) != 0) {
            f2 = Float.intBitsToFloat((int) (eqVar.F() & 4294967295L));
        }
        n85Var.x(0.0f, 0.0f, f3, f2, 1);
    }

    public void A() {
        ((ag1) this.Y).getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:192:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0696  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x037a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ka4 B(xd5 xd5Var, Map map) throws mx2, nw5 {
        cq2 cq2Var;
        cq2 cq2Var2;
        cq2 cq2Var3;
        float f;
        float f2;
        wd wdVarG;
        float f3;
        float f4;
        float f5;
        ah7[] ah7VarArr;
        wt1 wt1VarD;
        ah7[] ah7VarArr2;
        boolean z;
        double d;
        double dAbs;
        int i;
        int i2;
        int iAbs;
        int i3;
        int i4;
        int i5;
        int[] iArr;
        int[] iArr2;
        float f6;
        or1 or1Var = (or1) this.Y;
        int i6 = 3;
        int i7 = 1;
        int i8 = 0;
        if (map.containsKey(mt1.X)) {
            ac0 ac0VarM = xd5Var.m();
            int[] iArr3 = ac0VarM.h0;
            int i9 = 0;
            while (true) {
                i4 = ac0VarM.X;
                i5 = ac0VarM.Z;
                if (i9 >= iArr3.length || iArr3[i9] != 0) {
                    break;
                }
                i9++;
            }
            if (i9 == iArr3.length) {
                iArr = null;
            } else {
                int i10 = i9 / i5;
                int i11 = (i9 % i5) * 32;
                int i12 = 0;
                while ((iArr3[i9] << (31 - i12)) == 0) {
                    i12++;
                }
                iArr = new int[]{i11 + i12, i10};
            }
            int length = iArr3.length - 1;
            while (length >= 0 && iArr3[length] == 0) {
                length--;
            }
            if (length < 0) {
                iArr2 = null;
            } else {
                int i13 = length / i5;
                int i14 = (length % i5) * 32;
                int i15 = iArr3[length];
                int i16 = 31;
                while ((i15 >>> i16) == 0) {
                    i16--;
                }
                iArr2 = new int[]{i14 + i16, i13};
            }
            if (iArr == null || iArr2 == null) {
                throw nw5.a();
            }
            int i17 = ac0VarM.Y;
            int i18 = iArr[0];
            int i19 = iArr[1];
            boolean z2 = true;
            int i20 = 0;
            while (i18 < i4 && i19 < i17) {
                f6 = 2.0f;
                if (z2 != ac0VarM.b(i18, i19)) {
                    int i21 = i20 + 1;
                    if (i21 == 5) {
                        break;
                    }
                    z2 = !z2;
                    i20 = i21;
                }
                i18++;
                i19++;
            }
            f6 = 2.0f;
            if (i18 == i4 || i19 == i17) {
                throw nw5.a();
            }
            int i22 = iArr[0];
            float f7 = (i18 - i22) / 7.0f;
            int i23 = iArr[1];
            int i24 = iArr2[1];
            int i25 = iArr2[0];
            if (i22 >= i25 || i23 >= i24) {
                throw nw5.a();
            }
            int i26 = i24 - i23;
            if (i26 != i25 - i22 && (i25 = i22 + i26) >= i4) {
                throw nw5.a();
            }
            int iRound = Math.round(((i25 - i22) + 1) / f7);
            int iRound2 = Math.round((i26 + 1) / f7);
            if (iRound <= 0 || iRound2 <= 0) {
                throw nw5.a();
            }
            if (iRound2 != iRound) {
                throw nw5.a();
            }
            int i27 = (int) (f7 / f6);
            int i28 = i23 + i27;
            int i29 = i22 + i27;
            int i30 = (((int) ((iRound - 1) * f7)) + i29) - i25;
            if (i30 > 0) {
                if (i30 > i27) {
                    throw nw5.a();
                }
                i29 -= i30;
            }
            int i31 = (((int) ((iRound2 - 1) * f7)) + i28) - i24;
            if (i31 > 0) {
                if (i31 > i27) {
                    throw nw5.a();
                }
                i28 -= i31;
            }
            ac0 ac0Var = new ac0(iRound, iRound2);
            for (int i32 = 0; i32 < iRound2; i32++) {
                int i33 = ((int) (i32 * f7)) + i28;
                for (int i34 = 0; i34 < iRound; i34++) {
                    if (ac0VarM.b(((int) (i34 * f7)) + i29, i33)) {
                        ac0Var.c(i34, i32);
                    }
                }
            }
            wt1VarD = or1Var.d(ac0Var, map);
            ah7VarArr2 = k0;
        } else {
            ac0 ac0VarM2 = xd5Var.m();
            int i35 = ac0VarM2.Y;
            or1 or1Var2 = new or1((Object) ac0VarM2, (byte) 8);
            if (map.get(mt1.i0) != null) {
                df5.b();
                return null;
            }
            eq2 eq2Var = new eq2(ac0VarM2, (byte) 0);
            ArrayList arrayList = (ArrayList) eq2Var.Z;
            boolean zContainsKey = map.containsKey(mt1.Z);
            int i36 = ac0VarM2.X;
            int i37 = (i35 * 3) / 388;
            if (i37 < 3 || zContainsKey) {
                i37 = 3;
            }
            int[] iArr4 = new int[5];
            int i38 = i37 - 1;
            boolean zA = false;
            while (true) {
                int i39 = 4;
                if (i38 >= i35 || zA) {
                    break;
                }
                Arrays.fill(iArr4, i8);
                int i40 = i6;
                int i41 = i8;
                while (i41 < i36) {
                    if (ac0VarM2.b(i41, i38)) {
                        if ((i8 & 1) == i7) {
                            i8++;
                        }
                        iArr4[i8] = iArr4[i8] + i7;
                        i = i39;
                    } else if ((i8 & 1) != 0) {
                        i = i39;
                        iArr4[i8] = iArr4[i8] + 1;
                    } else if (i8 == i39) {
                        if (!eq2.x(iArr4)) {
                            int i42 = i7;
                            i = i39;
                            iArr4[0] = iArr4[2];
                            iArr4[i42] = iArr4[i40];
                            iArr4[2] = iArr4[i];
                            iArr4[i40] = i42;
                            iArr4[i] = 0;
                        } else if (eq2Var.z(i38, i41, iArr4)) {
                            if (eq2Var.X) {
                                zA = eq2Var.A();
                                i = i39;
                                i2 = 2;
                            } else {
                                if (arrayList.size() > i7) {
                                    int size = arrayList.size();
                                    cq2 cq2Var4 = null;
                                    int i43 = 0;
                                    while (true) {
                                        if (i43 >= size) {
                                            i = i39;
                                            i2 = 2;
                                            iAbs = 0;
                                            break;
                                        }
                                        Object obj = arrayList.get(i43);
                                        i43++;
                                        i = i39;
                                        cq2 cq2Var5 = (cq2) obj;
                                        int i44 = size;
                                        if (cq2Var5.d >= 2) {
                                            if (cq2Var4 != null) {
                                                eq2Var.X = true;
                                                i2 = 2;
                                                iAbs = ((int) (Math.abs(cq2Var4.a - cq2Var5.a) - Math.abs(cq2Var4.b - cq2Var5.b))) / 2;
                                                break;
                                            }
                                            cq2Var4 = cq2Var5;
                                        }
                                        i39 = i;
                                        size = i44;
                                    }
                                } else {
                                    i = i39;
                                    iAbs = 0;
                                    i2 = 2;
                                }
                                if (iAbs > iArr4[i2]) {
                                    i38 += (iAbs - r7) - 2;
                                    i41 = i36 - 1;
                                }
                            }
                            Arrays.fill(iArr4, 0);
                            i8 = 0;
                            i37 = i2;
                        } else {
                            i = i39;
                            iArr4[0] = iArr4[2];
                            iArr4[1] = iArr4[i40];
                            iArr4[2] = iArr4[i];
                            iArr4[i40] = 1;
                            iArr4[i] = 0;
                        }
                        i8 = i40;
                    } else {
                        i = i39;
                        int i45 = i8 + 1;
                        iArr4[i45] = iArr4[i45] + 1;
                        i8 = i45;
                    }
                    i41++;
                    i39 = i;
                    i7 = 1;
                }
                if (eq2.x(iArr4) && eq2Var.z(i38, i36, iArr4)) {
                    int i46 = iArr4[0];
                    if (eq2Var.X) {
                        i37 = i46;
                        zA = eq2Var.A();
                    } else {
                        i37 = i46;
                    }
                }
                i38 += i37;
                i6 = i40;
                i7 = 1;
                i8 = 0;
            }
            if (arrayList.size() < i6) {
                throw nw5.a();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((cq2) it.next()).d < 2) {
                    it.remove();
                }
            }
            Collections.sort(arrayList, eq2.i0);
            cq2[] cq2VarArr = new cq2[3];
            int i47 = 0;
            double d2 = Double.MAX_VALUE;
            for (int i48 = 2; i47 < arrayList.size() - i48; i48 = 2) {
                cq2 cq2Var6 = (cq2) arrayList.get(i47);
                float f8 = cq2Var6.c;
                i47++;
                int i49 = i47;
                while (i49 < arrayList.size() - 1) {
                    cq2 cq2Var7 = (cq2) arrayList.get(i49);
                    double dG = eq2.G(cq2Var6, cq2Var7);
                    i49++;
                    cq2[] cq2VarArr2 = cq2VarArr;
                    int i50 = i49;
                    while (i50 < arrayList.size()) {
                        cq2 cq2Var8 = (cq2) arrayList.get(i50);
                        int i51 = i47;
                        if (cq2Var8.c <= 1.4f * f8) {
                            double dG2 = eq2.G(cq2Var7, cq2Var8);
                            double dG3 = eq2.G(cq2Var6, cq2Var8);
                            if (dG < dG2) {
                                if (dG2 <= dG3) {
                                    dG3 = dG2;
                                    dG2 = dG3;
                                } else if (dG >= dG3) {
                                    d = dG3;
                                    dG3 = dG;
                                    dAbs = Math.abs(dG2 - (d * 2.0d)) + Math.abs(dG2 - (dG3 * 2.0d));
                                    if (dAbs >= d2) {
                                        cq2VarArr2[0] = cq2Var6;
                                        cq2VarArr2[1] = cq2Var7;
                                        cq2VarArr2[2] = cq2Var8;
                                        d2 = dAbs;
                                    }
                                }
                                d = dG;
                                dAbs = Math.abs(dG2 - (d * 2.0d)) + Math.abs(dG2 - (dG3 * 2.0d));
                                if (dAbs >= d2) {
                                }
                            } else {
                                if (dG2 >= dG3) {
                                    d = dG3;
                                    dG3 = dG2;
                                } else if (dG < dG3) {
                                    d = dG2;
                                    dG2 = dG3;
                                    dG3 = dG;
                                    dAbs = Math.abs(dG2 - (d * 2.0d)) + Math.abs(dG2 - (dG3 * 2.0d));
                                    if (dAbs >= d2) {
                                    }
                                } else {
                                    d = dG2;
                                }
                                dG2 = dG;
                                dAbs = Math.abs(dG2 - (d * 2.0d)) + Math.abs(dG2 - (dG3 * 2.0d));
                                if (dAbs >= d2) {
                                }
                            }
                        }
                        i50++;
                        i47 = i51;
                    }
                    cq2VarArr = cq2VarArr2;
                }
            }
            cq2[] cq2VarArr3 = cq2VarArr;
            if (d2 == Double.MAX_VALUE) {
                throw nw5.a();
            }
            float fA = ah7.a(cq2VarArr3[0], cq2VarArr3[1]);
            float fA2 = ah7.a(cq2VarArr3[1], cq2VarArr3[2]);
            float fA3 = ah7.a(cq2VarArr3[0], cq2VarArr3[2]);
            if (fA2 >= fA && fA2 >= fA3) {
                cq2Var = cq2VarArr3[0];
                cq2Var2 = cq2VarArr3[1];
                cq2Var3 = cq2VarArr3[2];
            } else if (fA3 < fA2 || fA3 < fA) {
                cq2Var = cq2VarArr3[2];
                cq2Var2 = cq2VarArr3[0];
                cq2Var3 = cq2VarArr3[1];
            } else {
                cq2Var = cq2VarArr3[1];
                cq2Var2 = cq2VarArr3[0];
                cq2Var3 = cq2VarArr3[2];
            }
            float f9 = cq2Var.a;
            float f10 = cq2Var.b;
            if (((cq2Var2.b - f10) * (cq2Var3.a - f9)) - ((cq2Var2.a - f9) * (cq2Var3.b - f10)) < 0.0f) {
                cq2 cq2Var9 = cq2Var3;
                cq2Var3 = cq2Var2;
                cq2Var2 = cq2Var9;
            }
            cq2VarArr3[0] = cq2Var2;
            cq2VarArr3[1] = cq2Var;
            cq2VarArr3[2] = cq2Var3;
            float fC = or1Var2.c(cq2Var, cq2Var3);
            float f11 = cq2Var.a;
            float f12 = cq2Var3.b;
            float f13 = cq2Var3.a;
            float fC2 = or1Var2.c(cq2Var, cq2Var2);
            float f14 = cq2Var2.b;
            float f15 = cq2Var2.a;
            float f16 = (fC2 + fC) / 2.0f;
            if (f16 < 1.0f) {
                throw nw5.a();
            }
            float fA4 = ah7.a(cq2Var, cq2Var3) / f16;
            int i52 = (int) (fA4 + (fA4 < 0.0f ? -0.5f : 0.5f));
            float fA5 = ah7.a(cq2Var, cq2Var2) / f16;
            int i53 = (((int) (fA5 + (fA5 >= 0.0f ? 0.5f : -0.5f))) + i52) / 2;
            int i54 = i53 + 7;
            int i55 = i54 & 3;
            if (i55 == 0) {
                i54 = i53 + 8;
            } else if (i55 == 2) {
                i54 = i53 + 6;
            } else if (i55 == 3) {
                throw nw5.a();
            }
            int i56 = i54;
            int[] iArr5 = np9.e;
            if (i56 % 4 != 1) {
                throw mx2.a();
            }
            try {
                np9 np9VarC = np9.c((i56 - 17) / 4);
                int i57 = (np9VarC.a * 4) + 10;
                if (np9VarC.b.length > 0) {
                    float f17 = (f13 - f11) + f15;
                    f2 = f13;
                    float f18 = (f12 - f10) + f14;
                    float f19 = 1.0f - (3.0f / i57);
                    int iB = (int) wl1.b(f17, f11, f19, f11);
                    int iB2 = (int) wl1.b(f18, f10, f19, f10);
                    f = f10;
                    for (int i58 = 4; i58 <= 16; i58 <<= 1) {
                        try {
                            wdVarG = or1Var2.g(f16, i58, iB, iB2);
                            break;
                        } catch (nw5 unused) {
                        }
                    }
                } else {
                    f = f10;
                    f2 = f13;
                }
                wdVarG = null;
                float f20 = i56 - 3.5f;
                if (wdVarG != null) {
                    f3 = wdVarG.a;
                    f4 = wdVarG.b;
                    f5 = f20 - 3.0f;
                } else {
                    f3 = (f2 - f11) + f15;
                    f4 = (f12 - f) + f14;
                    f5 = f20;
                }
                float f21 = f4;
                float f22 = cq2Var.a;
                float f23 = cq2Var.b;
                float f24 = cq2Var3.a;
                float f25 = cq2Var3.b;
                float f26 = cq2Var2.a;
                float f27 = f3;
                float f28 = cq2Var2.b;
                mc6 mc6VarA = mc6.a(3.5f, 3.5f, f20, 3.5f, f5, f5, 3.5f, f20);
                cq2 cq2Var10 = cq2Var;
                float f29 = mc6VarA.e;
                float f30 = mc6VarA.i;
                float f31 = f29 * f30;
                float f32 = mc6VarA.f;
                float f33 = mc6VarA.h;
                float f34 = f31 - (f32 * f33);
                float f35 = mc6VarA.g;
                float f36 = f32 * f35;
                float f37 = mc6VarA.d;
                float f38 = f36 - (f37 * f30);
                float f39 = (f37 * f33) - (f29 * f35);
                float f40 = mc6VarA.c;
                float f41 = f40 * f33;
                float f42 = mc6VarA.b;
                float f43 = f41 - (f42 * f30);
                float f44 = mc6VarA.a;
                float f45 = (f30 * f44) - (f40 * f35);
                float f46 = (f35 * f42) - (f33 * f44);
                float f47 = (f42 * f32) - (f40 * f29);
                float f48 = (f40 * f37) - (f32 * f44);
                float f49 = (f44 * f29) - (f42 * f37);
                mc6 mc6VarA2 = mc6.a(f22, f23, f24, f25, f27, f21, f26, f28);
                float f50 = mc6VarA2.a;
                float f51 = mc6VarA2.d;
                float f52 = mc6VarA2.g;
                float f53 = (f52 * f47) + (f51 * f43) + (f50 * f34);
                float f54 = (f52 * f48) + (f51 * f45) + (f50 * f38);
                float f55 = (f52 * f49) + (f51 * f46) + (f50 * f39);
                float f56 = mc6VarA2.b;
                float f57 = mc6VarA2.e;
                float f58 = mc6VarA2.h;
                float f59 = (f58 * f47) + (f57 * f43) + (f56 * f34);
                float f60 = (f58 * f48) + (f57 * f45) + (f56 * f38);
                float f61 = (f58 * f49) + (f57 * f46) + (f56 * f39);
                float f62 = mc6VarA2.c;
                float f63 = mc6VarA2.f;
                float f64 = mc6VarA2.i;
                float f65 = (f47 * f64) + (f43 * f63) + (f34 * f62);
                float f66 = (f48 * f64) + (f45 * f63) + (f38 * f62);
                float f67 = (f64 * f49) + (f63 * f46) + (f62 * f39);
                if (i56 <= 0 || i56 <= 0) {
                    throw nw5.a();
                }
                ac0 ac0Var2 = new ac0(i56, i56);
                int i59 = i56 * 2;
                float[] fArr = new float[i59];
                int i60 = 0;
                while (i60 < i56) {
                    cq2 cq2Var11 = cq2Var2;
                    float f68 = i60 + 0.5f;
                    int i61 = 0;
                    while (i61 < i59) {
                        int i62 = i61;
                        fArr[i62] = (i62 / 2) + 0.5f;
                        fArr[i62 + 1] = f68;
                        i61 = i62 + 2;
                    }
                    int i63 = i59 - 1;
                    cq2 cq2Var12 = cq2Var3;
                    for (int i64 = 0; i64 < i63; i64 += 2) {
                        float f69 = fArr[i64];
                        int i65 = i64 + 1;
                        float f70 = fArr[i65];
                        float f71 = (f66 * f70) + (f65 * f69) + f67;
                        fArr[i64] = (((f54 * f70) + (f53 * f69)) + f55) / f71;
                        fArr[i65] = (((f70 * f60) + (f69 * f59)) + f61) / f71;
                    }
                    int i66 = i56;
                    int i67 = 0;
                    boolean z3 = true;
                    while (i67 < i63 && z3) {
                        int i68 = (int) fArr[i67];
                        int i69 = i67 + 1;
                        int i70 = i63;
                        int i71 = (int) fArr[i69];
                        int i72 = i67;
                        if (i68 < -1 || i68 > i36 || i71 < -1 || i71 > i35) {
                            throw nw5.a();
                        }
                        if (i68 == -1) {
                            fArr[i72] = 0.0f;
                        } else if (i68 == i36) {
                            fArr[i72] = i36 - 1;
                        } else {
                            z = false;
                            if (i71 != -1) {
                                fArr[i69] = 0.0f;
                            } else if (i71 == i35) {
                                fArr[i69] = i35 - 1;
                            } else {
                                z3 = z;
                                i67 = i72 + 2;
                                i63 = i70;
                            }
                            z3 = true;
                            i67 = i72 + 2;
                            i63 = i70;
                        }
                        z = true;
                        if (i71 != -1) {
                        }
                        z3 = true;
                        i67 = i72 + 2;
                        i63 = i70;
                    }
                    int i73 = i59 - 2;
                    boolean z4 = true;
                    while (i73 >= 0 && z4) {
                        int i74 = (int) fArr[i73];
                        int i75 = i73 + 1;
                        int i76 = i73;
                        int i77 = (int) fArr[i75];
                        if (i74 < -1 || i74 > i36 || i77 < -1 || i77 > i35) {
                            throw nw5.a();
                        }
                        if (i74 == -1) {
                            fArr[i76] = 0.0f;
                        } else if (i74 == i36) {
                            fArr[i76] = i36 - 1;
                        } else {
                            z4 = false;
                            if (i77 != -1) {
                                fArr[i75] = 0.0f;
                            } else if (i77 == i35) {
                                fArr[i75] = i35 - 1;
                            } else {
                                i73 = i76 - 2;
                            }
                            z4 = true;
                            i73 = i76 - 2;
                        }
                        z4 = true;
                        if (i77 != -1) {
                        }
                        z4 = true;
                        i73 = i76 - 2;
                    }
                    for (int i78 = 0; i78 < i59; i78 += 2) {
                        try {
                            if (ac0VarM2.b((int) fArr[i78], (int) fArr[i78 + 1])) {
                                ac0Var2.c(i78 / 2, i60);
                            }
                        } catch (ArrayIndexOutOfBoundsException unused2) {
                            throw nw5.a();
                        }
                    }
                    i60++;
                    cq2Var2 = cq2Var11;
                    cq2Var3 = cq2Var12;
                    i56 = i66;
                }
                cq2 cq2Var13 = cq2Var2;
                cq2 cq2Var14 = cq2Var3;
                if (wdVarG == null) {
                    i6 = 3;
                    ah7VarArr = new ah7[]{cq2Var13, cq2Var10, cq2Var14};
                } else {
                    i6 = 3;
                    ah7VarArr = new ah7[]{cq2Var13, cq2Var10, cq2Var14, wdVarG};
                }
                wt1VarD = or1Var.d(ac0Var2, map);
                ah7VarArr2 = ah7VarArr;
            } catch (IllegalArgumentException unused3) {
                throw mx2.a();
            }
        }
        int i79 = wt1VarD.a;
        ww6 ww6Var = (ww6) wt1VarD.h;
        if (ww6Var != null) {
            ww6Var.getClass();
            if (ah7VarArr2.length >= i6) {
                ah7 ah7Var = ah7VarArr2[0];
                ah7VarArr2[0] = ah7VarArr2[2];
                ah7VarArr2[2] = ah7Var;
            }
        }
        ka4 ka4Var = new ka4((String) wt1VarD.d);
        List list = (List) wt1VarD.f;
        if (list != null) {
            ka4Var.d0(zg7.X, list);
        }
        String str = (String) wt1VarD.e;
        if (str != null) {
            ka4Var.d0(zg7.Y, str);
        }
        if (i79 >= 0 && (i3 = wt1VarD.b) >= 0) {
            ka4Var.d0(zg7.h0, Integer.valueOf(i3));
            ka4Var.d0(zg7.i0, Integer.valueOf(i79));
        }
        ka4Var.d0(zg7.Z, (Integer) wt1VarD.g);
        ka4Var.d0(zg7.j0, "]Q" + wt1VarD.c);
        return ka4Var;
    }

    public p4 C(int i) {
        return null;
    }

    public void E(float f, float f2, float f3, float f4) {
        eq eqVar = (eq) this.Y;
        it0 it0VarZ = eqVar.z();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (eqVar.F() >> 32)) - (f3 + f);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (eqVar.F() & 4294967295L)) - (f4 + f2);
        long jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        if (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) < 0.0f || Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) < 0.0f) {
            fq3.a("Width and height must be greater than or equal to zero");
        }
        eqVar.R(jFloatToRawIntBits);
        it0VarZ.p(f, f2);
    }

    public boolean F(te5 te5Var) {
        ka4 ka4Var = (ka4) this.Y;
        ve5 ve5Var = te5Var.a;
        Context context = (Context) ka4Var.Y;
        int i = ve5Var.c;
        String str = ve5Var.a;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                if (Build.VERSION.SDK_INT < 28) {
                    i = applicationInfo.uid;
                }
                if (i == 1000 || i == Process.myUid() || context.checkPermission("android.permission.MEDIA_CONTENT_CONTROL", ve5Var.b, ve5Var.c) == 0 || ka4Var.Z(ve5Var, "android.permission.STATUS_BAR_SERVICE") || ka4Var.Z(ve5Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                    return true;
                }
                String string = Settings.Secure.getString((ContentResolver) ka4Var.Z, "enabled_notification_listeners");
                if (string != null) {
                    for (String str2 : string.split(":")) {
                        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str2);
                        if (componentNameUnflattenFromString != null && componentNameUnflattenFromString.getPackageName().equals(str)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            r55.J("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    public boolean G(int i, int i2, Bundle bundle) {
        return false;
    }

    public void H(long j, float f) {
        it0 it0VarZ = ((eq) this.Y).z();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        it0VarZ.p(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        it0VarZ.d(f);
        it0VarZ.p(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
    }

    public void I(float f, float f2, long j) {
        it0 it0VarZ = ((eq) this.Y).z();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        it0VarZ.p(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        it0VarZ.c(f, f2);
        it0VarZ.p(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
    }

    public void J(float f, float f2) {
        ((eq) this.Y).z().p(f, f2);
    }

    public void K(int i, Object obj, op7 op7Var) {
        f71 f71Var = (f71) this.Y;
        f71Var.B(i, 3);
        op7Var.f((q2) obj, f71Var.a);
        f71Var.B(i, 4);
    }

    @Override // defpackage.a07
    public Object get() {
        return new cn2((String) ((es0) ((ir1) this.Y).a.f).X.a(es0.r0, null));
    }

    @Override // defpackage.s67
    public wg1 j() {
        return (wg1) this.Y;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:14|(8:(16:16|(2:17|(1:19)(0))|21|(1:23)(1:24)|25|(2:28|26)|117|31|(2:35|36)|115|38|39|(2:42|40)|118|43|(1:133)(2:46|(1:134)(17:49|10d|58|(1:60)|107|61|(2:64|62)|119|67|(1:69)|70|(3:72|(2:75|73)|120)|76|(2:79|77)|121|80|135)))(1:20)|115|38|39|(1:40)|118|43|(0)(0))|109|21|(0)(0)|25|(1:26)|117|31|(3:33|35|36)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008c, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b7, code lost:
    
        defpackage.o32.f0("CameraPresencePrvdr", "Failed to interrogate camera factory. Falling back to full update.", r11);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005d A[Catch: Exception -> 0x008c, TryCatch #1 {Exception -> 0x008c, blocks: (B:21:0x004d, B:23:0x005d, B:25:0x0068, B:26:0x0075, B:28:0x007b, B:31:0x008e, B:33:0x00a5, B:35:0x00af, B:24:0x0060), top: B:109:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0060 A[Catch: Exception -> 0x008c, TryCatch #1 {Exception -> 0x008c, blocks: (B:21:0x004d, B:23:0x005d, B:25:0x0068, B:26:0x0075, B:28:0x007b, B:31:0x008e, B:33:0x00a5, B:35:0x00af, B:24:0x0060), top: B:109:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007b A[Catch: Exception -> 0x008c, LOOP:1: B:26:0x0075->B:28:0x007b, LOOP_END, TryCatch #1 {Exception -> 0x008c, blocks: (B:21:0x004d, B:23:0x005d, B:25:0x0068, B:26:0x0075, B:28:0x007b, B:31:0x008e, B:33:0x00a5, B:35:0x00af, B:24:0x0060), top: B:109:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00da A[LOOP:2: B:40:0x00d4->B:42:0x00da, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f9  */
    @Override // defpackage.nx5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m(Object obj) {
        hq0 hq0Var;
        go0 go0Var;
        mq0 mq0Var;
        as0 as0Var;
        ge2 ge2Var;
        ArrayList arrayList;
        int i;
        Set setO0;
        List list = (List) obj;
        if (!((hq0) this.Y).l.get() || (go0Var = (hq0Var = (hq0) this.Y).f) == null || (mq0Var = hq0Var.g) == null || (as0Var = hq0Var.i) == null) {
            return;
        }
        try {
            if (list != null) {
                ArrayList arrayList2 = new ArrayList(j81.r0(list, 10));
                Iterator it = list.iterator();
                while (true) {
                    ge2Var = arrayList2;
                    if (it.hasNext()) {
                        arrayList2.add(((xo0) it.next()).a());
                    }
                }
                List list2 = ((hq0) this.Y).k;
                Iterable<String> iterableS1 = !((AtomicBoolean) go0Var.k).get() ? ge2.X : i81.s1(go0Var.a(ge2Var));
                ArrayList arrayList3 = new ArrayList(j81.r0(iterableS1, 10));
                for (String str : iterableS1) {
                    str.getClass();
                    arrayList3.add(y06.F(str));
                }
                setO0 = kz7.o0(i81.x1(list2), i81.x1(arrayList3));
                if (!setO0.isEmpty() && as0Var.g(mq0Var.c(), setO0)) {
                    o32.e0("CameraPresencePrvdr", "Camera removal update invalid. Aborting.");
                }
                go0Var.h(ge2Var);
                Set<String> setD = go0Var.d();
                arrayList = new ArrayList(j81.r0(setD, 10));
                for (String str2 : setD) {
                    str2.getClass();
                    arrayList.add(y06.F(str2));
                }
                if (arrayList.equals(((hq0) this.Y).k)) {
                    hq0 hq0Var2 = (hq0) this.Y;
                    List listS1 = i81.s1(hq0Var2.k);
                    if (arrayList.equals(listS1)) {
                        return;
                    }
                    synchronized (hq0Var2.d) {
                        i = 0;
                        if (hq0Var2.e != null) {
                            o32.z("CameraPresencePrvdr", "Camera list updated. Cancelling any pending retries.");
                            ScheduledFuture scheduledFuture = hq0Var2.e;
                            scheduledFuture.getClass();
                            scheduledFuture.cancel(false);
                            hq0Var2.e = null;
                        }
                    }
                    Set setX1 = i81.x1(listS1);
                    Set setX12 = i81.x1(arrayList);
                    Set setO02 = kz7.o0(setX12, setX1);
                    Set setO03 = kz7.o0(setX1, setX12);
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList(j81.r0(arrayList, 10));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        arrayList5.add(((xo0) obj2).a());
                    }
                    try {
                        Iterator it2 = setO03.iterator();
                        while (it2.hasNext()) {
                            hq0Var2.c(((xo0) it2.next()).a());
                        }
                        mq0 mq0Var2 = hq0Var2.g;
                        if (mq0Var2 != null) {
                            o32.z("CameraPresencePrvdr", "Updating CameraRepository...");
                            mq0Var2.a(arrayList5);
                            arrayList4.add(mq0Var2);
                            o32.z("CameraPresencePrvdr", "CameraRepository updated successfully.");
                        }
                        if (!hq0Var2.m.isEmpty()) {
                            o32.z("CameraPresencePrvdr", "Updating " + hq0Var2.m.size() + " dependent listeners...");
                            Iterator it3 = hq0Var2.m.iterator();
                            while (it3.hasNext()) {
                                et3 et3Var = (et3) it3.next();
                                et3Var.a(arrayList5);
                                arrayList4.add(et3Var);
                            }
                        }
                        hq0Var2.k = arrayList;
                        Iterator it4 = setO02.iterator();
                        while (it4.hasNext()) {
                            hq0Var2.a(((xo0) it4.next()).a());
                        }
                        hq0Var2.b(setO02, setO03);
                        return;
                    } catch (Exception e) {
                        o32.E("CameraPresencePrvdr", "A core module failed to update. Rolling back changes.", e);
                        ArrayList arrayList6 = new ArrayList(j81.r0(listS1, 10));
                        Iterator it5 = listS1.iterator();
                        while (it5.hasNext()) {
                            arrayList6.add(((xo0) it5.next()).a());
                        }
                        Iterator it6 = new yh7(arrayList4).iterator();
                        while (true) {
                            xh7 xh7Var = (xh7) it6;
                            if (!((ListIterator) xh7Var.Y).hasPrevious()) {
                                break;
                            }
                            et3 et3Var2 = (et3) ((ListIterator) xh7Var.Y).previous();
                            try {
                                et3Var2.a(arrayList6);
                            } catch (Exception e2) {
                                o32.E("CameraPresencePrvdr", "Failed to rollback listener: " + et3Var2, e2);
                            }
                        }
                        Iterator it7 = setO03.iterator();
                        while (it7.hasNext()) {
                            hq0Var2.a(((xo0) it7.next()).a());
                        }
                        Iterator it8 = setO02.iterator();
                        while (it8.hasNext()) {
                            hq0Var2.c(((xo0) it8.next()).a());
                        }
                        return;
                    }
                }
                return;
            }
            ge2Var = ge2.X;
            go0Var.h(ge2Var);
            Set<String> setD2 = go0Var.d();
            arrayList = new ArrayList(j81.r0(setD2, 10));
            while (r11.hasNext()) {
            }
            if (arrayList.equals(((hq0) this.Y).k)) {
            }
        } catch (Exception e3) {
            o32.f0("CameraPresencePrvdr", "CameraFactory failed to update. The camera list may be stale until the next update.", e3);
            return;
        }
        List list22 = ((hq0) this.Y).k;
        if (!((AtomicBoolean) go0Var.k).get()) {
        }
        ArrayList arrayList32 = new ArrayList(j81.r0(iterableS1, 10));
        while (r5.hasNext()) {
        }
        setO0 = kz7.o0(i81.x1(list22), i81.x1(arrayList32));
        if (!setO0.isEmpty()) {
            o32.e0("CameraPresencePrvdr", "Camera removal update invalid. Aborting.");
        }
    }

    @Override // defpackage.nx5
    public void onError(Throwable th) {
        th.getClass();
        hq0 hq0Var = (hq0) this.Y;
        if (hq0Var.l.get()) {
            o32.E("CameraPresencePrvdr", "Error from source camera presence observable. Triggering refresh.", th);
            hb2 hb2Var = hq0Var.h;
            if (hb2Var != null) {
                hb2Var.c();
            }
        }
    }

    public String toString() {
        switch (this.X) {
            case 1:
                return "Bradford";
            default:
                return super.toString();
        }
    }

    public void w(sj sjVar) {
        ((eq) this.Y).z().l(sjVar);
    }

    public void x(float f, float f2, float f3, float f4, int i) {
        ((eq) this.Y).z().o(f, f2, f3, f4, i);
    }

    public p4 z(int i) {
        return null;
    }

    public void v(int i, p4 p4Var, String str, Bundle bundle) {
    }

    public n85(f71 f71Var) {
        this.X = (byte) 25;
        Charset charset = dt3.a;
        this.Y = f71Var;
        f71Var.a = this;
    }

    public n85(boolean z) {
        this.X = (byte) 9;
        this.Y = new AtomicBoolean(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a A[PHI: r10
      0x002a: PHI (r10v1 int) = (r10v0 int), (r10v3 int), (r10v4 int) binds: [B:5:0x001a, B:10:0x0023, B:12:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n85(int[] iArr, float[] fArr, float[][] fArr2) {
        int i;
        this.X = (byte) 8;
        int i2 = 1;
        int length = fArr.length - 1;
        rs[][] rsVarArr = new rs[length][];
        int i3 = 1;
        int i4 = 1;
        int i5 = 0;
        while (i5 < length) {
            int i6 = iArr[i5];
            int i7 = 3;
            if (i6 == 0) {
                i = i7;
            } else if (i6 == i2) {
                i3 = i2;
                i = i3;
            } else {
                if (i6 != 2) {
                    if (i6 != 3) {
                        i7 = 4;
                        if (i6 != 4) {
                            i7 = 5;
                            if (i6 != 5) {
                                i = i4;
                            }
                        }
                    } else {
                        if (i3 == i2) {
                        }
                        i = i3;
                    }
                }
                i3 = 2;
                i = i3;
            }
            float[] fArr3 = fArr2[i5];
            int i8 = i5 + 1;
            float[] fArr4 = fArr2[i8];
            float f = fArr[i5];
            float f2 = fArr[i8];
            int length2 = (fArr3.length % 2) + (fArr3.length / 2);
            rs[] rsVarArr2 = new rs[length2];
            int i9 = 0;
            while (i9 < length2) {
                int i10 = i9 * 2;
                int i11 = i9;
                int i12 = i10 + 1;
                rsVarArr2[i11] = new rs(i, f, f2, fArr3[i10], fArr3[i12], fArr4[i10], fArr4[i12]);
                i9 = i11 + 1;
            }
            rsVarArr[i5] = rsVarArr2;
            i5 = i8;
            i4 = i;
            i2 = 1;
        }
        this.Y = rsVarArr;
    }

    public n85(aj0 aj0Var) {
        this.X = (byte) 6;
        aj0Var.getClass();
        this.Y = aj0Var;
    }

    public /* synthetic */ n85(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    public n85(Context context, ComponentName componentName, z44 z44Var, Bundle bundle) {
        this.X = (byte) 0;
        this.Y = new l85(context, componentName, z44Var, bundle);
    }
}
