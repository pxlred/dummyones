package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class px4 implements ServiceConnection {
    public Context X;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [hh3] */
    /* JADX WARN: Type inference failed for: r1v10, types: [fh3] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.os.Binder, android.os.IInterface, vq1] */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        fh3 fh3Var;
        Object tg7Var;
        if (this.X == null) {
            qi0.p("Custom Tabs Service connected before an applicationcontext has been provided.");
            return;
        }
        int i = gh3.g;
        if (iBinder == null) {
            fh3Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(hh3.b);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof hh3)) {
                fh3 fh3Var2 = new fh3();
                fh3Var2.g = iBinder;
                fh3Var = fh3Var2;
            } else {
                fh3Var = (hh3) iInterfaceQueryLocalInterface;
            }
        }
        componentName.getClass();
        try {
            fh3Var.J0();
        } catch (Throwable unused) {
        }
        try {
            ?? vq1Var = new vq1();
            vq1Var.attachInterface(vq1Var, eh3.a);
            new Handler(Looper.getMainLooper());
            tg7Var = !fh3Var.I0(vq1Var) ? null : new wq1(fh3Var, vq1Var, componentName);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        wq1 wq1Var = (wq1) tg7Var;
        if (wq1Var == null) {
            return;
        }
        ArrayList arrayListJ0 = rt.J0(new String[]{hr7.a.f(), "https://accounts.google.com"});
        ArrayList arrayList = new ArrayList(j81.r0(arrayListJ0, 10));
        int size = arrayListJ0.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListJ0.get(i2);
            i2++;
            Bundle bundle = new Bundle();
            bundle.putParcelable("android.support.customtabs.otherurls.URL", Uri.parse((String) obj));
            arrayList.add(bundle);
        }
        try {
            ((fh3) wq1Var.a).H0(wq1Var.b, new Bundle(), arrayList);
        } catch (Throwable unused2) {
        }
        sj8 sj8Var = rx4.b;
        sj8Var.getClass();
        sj8Var.n(null, wq1Var);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        rx4.b.m(null);
        rx4.c = null;
    }
}
