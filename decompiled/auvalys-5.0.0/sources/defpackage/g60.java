package defpackage;

import android.content.Intent;
import android.content.pm.PackageManager;
import com.auvalys.music.feature.about.CrashActivity;
import java.io.File;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class g60 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ g60(boolean z, String str, boolean z2, CrashActivity crashActivity) {
        this.X = (byte) 1;
        this.Y = z;
        this.Z = str;
        this.h0 = z2;
        this.i0 = crashActivity;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.i0;
        Object obj4 = this.Z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                sg0.n((String) obj4, this.Y, this.h0, (f13) obj3, (lf1) obj, o42.t0(49));
                break;
            case 1:
                String str = (String) obj4;
                final CrashActivity crashActivity = (CrashActivity) obj3;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = CrashActivity.A0;
                final byte b2 = 2;
                final byte b3 = 1;
                final byte b4 = 0;
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    Object[] objArr = new Object[0];
                    boolean z = this.Y;
                    boolean zH = b33Var.h(z);
                    Object objP = b33Var.P();
                    Object obj5 = kf1.a;
                    if (zH || objP == obj5) {
                        objP = new ln1(b4, z);
                        b33Var.k0(objP);
                    }
                    zq5 zq5Var = (zq5) f72.T(objArr, (f13) objP, b33Var, 0);
                    mp1 mp1Var = (mp1) np1.a.getValue();
                    boolean zBooleanValue = ((Boolean) zq5Var.getValue()).booleanValue();
                    boolean zG = b33Var.g(zq5Var) | b33Var.i(crashActivity);
                    Object objP2 = b33Var.P();
                    if (zG || objP2 == obj5) {
                        objP2 = new p70((Object) crashActivity, (Object) zq5Var, (byte) 20);
                        b33Var.k0(objP2);
                    }
                    h13 h13Var = (h13) objP2;
                    boolean zI = b33Var.i(crashActivity);
                    Object objP3 = b33Var.P();
                    if (zI || objP3 == obj5) {
                        objP3 = new f13() { // from class: mn1
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b5 = b4;
                                dj9 dj9Var2 = dj9.a;
                                CrashActivity crashActivity2 = crashActivity;
                                switch (b5) {
                                    case 0:
                                        File file = crashActivity2.z0;
                                        if (file != null) {
                                            crashActivity2.i(file, false);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        int i2 = CrashActivity.A0;
                                        crashActivity2.finishAndRemoveTask();
                                        break;
                                    default:
                                        int i3 = CrashActivity.A0;
                                        try {
                                            PackageManager packageManager = crashActivity2.getPackageManager();
                                            packageManager.getClass();
                                            String packageName = crashActivity2.getPackageName();
                                            packageName.getClass();
                                            Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                                            Intent intentAddFlags = launchIntentForPackage != null ? launchIntentForPackage.addFlags(268468224) : null;
                                            if (intentAddFlags != null) {
                                                crashActivity2.startActivity(intentAddFlags);
                                            }
                                        } catch (Throwable unused) {
                                        }
                                        crashActivity2.finishAndRemoveTask();
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var.k0(objP3);
                    }
                    f13 f13Var = (f13) objP3;
                    boolean zI2 = b33Var.i(crashActivity);
                    Object objP4 = b33Var.P();
                    if (zI2 || objP4 == obj5) {
                        objP4 = new f13() { // from class: mn1
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b5 = b3;
                                dj9 dj9Var2 = dj9.a;
                                CrashActivity crashActivity2 = crashActivity;
                                switch (b5) {
                                    case 0:
                                        File file = crashActivity2.z0;
                                        if (file != null) {
                                            crashActivity2.i(file, false);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        int i2 = CrashActivity.A0;
                                        crashActivity2.finishAndRemoveTask();
                                        break;
                                    default:
                                        int i3 = CrashActivity.A0;
                                        try {
                                            PackageManager packageManager = crashActivity2.getPackageManager();
                                            packageManager.getClass();
                                            String packageName = crashActivity2.getPackageName();
                                            packageName.getClass();
                                            Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                                            Intent intentAddFlags = launchIntentForPackage != null ? launchIntentForPackage.addFlags(268468224) : null;
                                            if (intentAddFlags != null) {
                                                crashActivity2.startActivity(intentAddFlags);
                                            }
                                        } catch (Throwable unused) {
                                        }
                                        crashActivity2.finishAndRemoveTask();
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var.k0(objP4);
                    }
                    f13 f13Var2 = (f13) objP4;
                    boolean zI3 = b33Var.i(crashActivity);
                    Object objP5 = b33Var.P();
                    if (zI3 || objP5 == obj5) {
                        objP5 = new f13() { // from class: mn1
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b5 = b2;
                                dj9 dj9Var2 = dj9.a;
                                CrashActivity crashActivity2 = crashActivity;
                                switch (b5) {
                                    case 0:
                                        File file = crashActivity2.z0;
                                        if (file != null) {
                                            crashActivity2.i(file, false);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        int i2 = CrashActivity.A0;
                                        crashActivity2.finishAndRemoveTask();
                                        break;
                                    default:
                                        int i3 = CrashActivity.A0;
                                        try {
                                            PackageManager packageManager = crashActivity2.getPackageManager();
                                            packageManager.getClass();
                                            String packageName = crashActivity2.getPackageName();
                                            packageName.getClass();
                                            Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                                            Intent intentAddFlags = launchIntentForPackage != null ? launchIntentForPackage.addFlags(268468224) : null;
                                            if (intentAddFlags != null) {
                                                crashActivity2.startActivity(intentAddFlags);
                                            }
                                        } catch (Throwable unused) {
                                        }
                                        crashActivity2.finishAndRemoveTask();
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var.k0(objP5);
                    }
                    f13 f13Var3 = (f13) objP5;
                    boolean zI4 = b33Var.i(crashActivity) | b33Var.g(str);
                    Object objP6 = b33Var.P();
                    if (zI4 || objP6 == obj5) {
                        objP6 = new r4(crashActivity, str, (byte) 27);
                        b33Var.k0(objP6);
                    }
                    sg0.k(str, mp1Var, this.h0, zBooleanValue, h13Var, f13Var, f13Var2, f13Var3, (f13) objP6, b33Var, 0);
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                eh9.j((List) obj4, this.Y, this.h0, (ll5) obj3, (lf1) obj, o42.t0(3073));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ g60(Object obj, boolean z, boolean z2, Object obj2, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = z;
        this.h0 = z2;
        this.i0 = obj2;
    }
}
