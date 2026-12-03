package defpackage;

import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sh1 {
    public static final String A;
    public static final String B;
    public static final String C;
    public static final String o;
    public static final String p;
    public static final String q;
    public static final String r;
    public static final String s;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final String w;
    public static final String x;
    public static final String y;
    public static final String z;
    public final int a;
    public final int b;
    public final ph3 c;
    public final PendingIntent d;
    public final fy7 e;
    public final jh6 f;
    public final jh6 g;
    public final Bundle h;
    public final Bundle i;
    public final zh6 j;
    public final fm3 k;
    public final fm3 l;
    public final MediaSession.Token m;
    public final fm3 n;

    static {
        String str = ao9.a;
        o = Integer.toString(0, 36);
        p = Integer.toString(1, 36);
        q = Integer.toString(2, 36);
        r = Integer.toString(9, 36);
        s = Integer.toString(14, 36);
        t = Integer.toString(13, 36);
        u = Integer.toString(3, 36);
        v = Integer.toString(4, 36);
        w = Integer.toString(5, 36);
        x = Integer.toString(6, 36);
        y = Integer.toString(11, 36);
        z = Integer.toString(7, 36);
        A = Integer.toString(8, 36);
        B = Integer.toString(10, 36);
        C = Integer.toString(12, 36);
    }

    public sh1(int i, int i2, ph3 ph3Var, PendingIntent pendingIntent, fm3 fm3Var, fm3 fm3Var2, fm3 fm3Var3, fy7 fy7Var, jh6 jh6Var, jh6 jh6Var2, Bundle bundle, Bundle bundle2, zh6 zh6Var, MediaSession.Token token) {
        this.a = i;
        this.b = i2;
        this.c = ph3Var;
        this.d = pendingIntent;
        this.k = fm3Var;
        this.l = fm3Var2;
        this.n = fm3Var3;
        this.e = fy7Var;
        this.f = jh6Var;
        this.g = jh6Var2;
        this.h = bundle;
        this.i = bundle2;
        this.j = zh6Var;
        this.m = token;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [ph3] */
    public static sh1 a(Bundle bundle) {
        jd7 jd7VarF;
        jd7 jd7VarF2;
        jd7 jd7VarF3;
        nh3 nh3Var;
        IBinder binder = bundle.getBinder(B);
        if (binder instanceof rh1) {
            return ((rh1) binder).g;
        }
        int i = bundle.getInt(o, 0);
        int i2 = bundle.getInt(A, 0);
        IBinder binder2 = bundle.getBinder(p);
        binder2.getClass();
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable(q);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(r);
        if (parcelableArrayList != null) {
            cm3 cm3VarJ = fm3.j();
            for (int i3 = 0; i3 < parcelableArrayList.size(); i3++) {
                Bundle bundle2 = (Bundle) parcelableArrayList.get(i3);
                bundle2.getClass();
                cm3VarJ.c(ib1.h(i2, bundle2));
            }
            jd7VarF = cm3VarJ.f();
        } else {
            xt2 xt2Var = fm3.Y;
            jd7VarF = jd7.i0;
        }
        jd7 jd7Var = jd7VarF;
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(s);
        if (parcelableArrayList2 != null) {
            cm3 cm3VarJ2 = fm3.j();
            for (int i4 = 0; i4 < parcelableArrayList2.size(); i4++) {
                Bundle bundle3 = (Bundle) parcelableArrayList2.get(i4);
                bundle3.getClass();
                cm3VarJ2.c(ib1.h(i2, bundle3));
            }
            jd7VarF2 = cm3VarJ2.f();
        } else {
            xt2 xt2Var2 = fm3.Y;
            jd7VarF2 = jd7.i0;
        }
        jd7 jd7Var2 = jd7VarF2;
        ArrayList parcelableArrayList3 = bundle.getParcelableArrayList(t);
        if (parcelableArrayList3 != null) {
            cm3 cm3VarJ3 = fm3.j();
            for (int i5 = 0; i5 < parcelableArrayList3.size(); i5++) {
                Bundle bundle4 = (Bundle) parcelableArrayList3.get(i5);
                bundle4.getClass();
                cm3VarJ3.c(ib1.h(i2, bundle4));
            }
            jd7VarF3 = cm3VarJ3.f();
        } else {
            xt2 xt2Var3 = fm3.Y;
            jd7VarF3 = jd7.i0;
        }
        jd7 jd7Var3 = jd7VarF3;
        Bundle bundle5 = bundle.getBundle(u);
        fy7 fy7VarA = bundle5 == null ? fy7.b : fy7.a(bundle5);
        Bundle bundle6 = bundle.getBundle(w);
        jh6 jh6VarB = bundle6 == null ? jh6.b : jh6.b(bundle6);
        Bundle bundle7 = bundle.getBundle(v);
        jh6 jh6VarB2 = bundle7 == null ? jh6.b : jh6.b(bundle7);
        Bundle bundleK = ao9.k(bundle.getBundle(x));
        Bundle bundleK2 = ao9.k(bundle.getBundle(y));
        Bundle bundle8 = bundle.getBundle(z);
        zh6 zh6VarR = bundle8 == null ? zh6.H : zh6.r(i2, bundle8);
        MediaSession.Token token = (MediaSession.Token) bundle.getParcelable(C);
        Bundle bundle9 = bundleK2;
        int i6 = rf5.n;
        IInterface iInterfaceQueryLocalInterface = binder2.queryLocalInterface("androidx.media3.session.IMediaSession");
        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ph3)) {
            nh3 nh3Var2 = new nh3();
            nh3Var2.g = binder2;
            nh3Var = nh3Var2;
        } else {
            nh3Var = (ph3) iInterfaceQueryLocalInterface;
        }
        if (bundleK == null) {
            bundleK = Bundle.EMPTY;
        }
        Bundle bundle10 = bundleK;
        if (bundle9 == null) {
            bundle9 = Bundle.EMPTY;
        }
        return new sh1(i, i2, nh3Var, pendingIntent, jd7Var, jd7Var2, jd7Var3, fy7VarA, jh6VarB2, jh6VarB, bundle10, bundle9, zh6VarR, token);
    }

    public final Bundle b(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(o, this.a);
        bundle.putBinder(p, this.c.asBinder());
        bundle.putParcelable(q, this.d);
        fm3 fm3Var = this.k;
        boolean zIsEmpty = fm3Var.isEmpty();
        String str = r;
        if (!zIsEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(fm3Var.size());
            int size = fm3Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = fm3Var.get(i2);
                i2++;
                arrayList.add(((ib1) obj).n(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        fm3 fm3Var2 = this.l;
        if (!fm3Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(fm3Var2.size());
                int size2 = fm3Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = fm3Var2.get(i3);
                    i3++;
                    arrayList2.add(((ib1) obj2).n(i));
                }
                bundle.putParcelableArrayList(s, arrayList2);
            } else {
                jd7 jd7VarI = ib1.i(fm3Var2, true, true, 9);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(jd7VarI.h0);
                xt2 xt2VarListIterator = jd7VarI.listIterator(0);
                while (xt2VarListIterator.hasNext()) {
                    arrayList3.add(((ib1) xt2VarListIterator.next()).n(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        fm3 fm3Var3 = this.n;
        if (!fm3Var3.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(fm3Var3.size());
            int size3 = fm3Var3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = fm3Var3.get(i4);
                i4++;
                arrayList4.add(((ib1) obj3).n(i));
            }
            bundle.putParcelableArrayList(t, arrayList4);
        }
        fy7 fy7Var = this.e;
        fy7Var.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        jj9 it = fy7Var.a.iterator();
        while (it.hasNext()) {
            arrayList5.add(((ey7) it.next()).b());
        }
        bundle2.putParcelableArrayList(fy7.c, arrayList5);
        bundle.putBundle(u, bundle2);
        String str2 = v;
        jh6 jh6Var = this.f;
        bundle.putBundle(str2, jh6Var.c());
        String str3 = w;
        jh6 jh6Var2 = this.g;
        bundle.putBundle(str3, jh6Var2.c());
        bundle.putBundle(x, this.h);
        bundle.putBundle(y, this.i);
        bundle.putBundle(z, this.j.q(kg5.d(jh6Var, jh6Var2), false, false).t(i));
        bundle.putInt(A, this.b);
        MediaSession.Token token = this.m;
        if (token != null) {
            bundle.putParcelable(C, token);
        }
        return bundle;
    }
}
