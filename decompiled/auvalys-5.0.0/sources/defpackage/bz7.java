package defpackage;

import android.content.ComponentName;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bz7 implements yy7 {
    public static final String d;
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final ComponentName b;
    public final String c;

    static {
        String str = ao9.a;
        d = Integer.toString(0, 36);
        e = Integer.toString(1, 36);
        f = Integer.toString(2, 36);
        g = Integer.toString(3, 36);
        h = Integer.toString(4, 36);
        i = Integer.toString(5, 36);
    }

    public bz7(ComponentName componentName, int i2) {
        String packageName = componentName.getPackageName();
        Bundle bundle = Bundle.EMPTY;
        w02.A((Build.MANUFACTURER.equals("samsung") && Build.VERSION.SDK_INT == 36) || !TextUtils.isEmpty(packageName));
        this.a = i2;
        this.b = componentName;
        this.c = packageName;
    }

    @Override // defpackage.yy7
    public final int a() {
        return this.a;
    }

    @Override // defpackage.yy7
    public final ComponentName b() {
        return this.b;
    }

    @Override // defpackage.yy7
    public final Object c() {
        return null;
    }

    @Override // defpackage.yy7
    public final String d() {
        return this.b.getClassName();
    }

    @Override // defpackage.yy7
    public final boolean e() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bz7) {
            return this.b.equals(((bz7) obj).b);
        }
        return false;
    }

    @Override // defpackage.yy7
    public final int f() {
        return 0;
    }

    @Override // defpackage.yy7
    public final String g() {
        return this.c;
    }

    @Override // defpackage.yy7
    public final Bundle getExtras() {
        return new Bundle(Bundle.EMPTY);
    }

    @Override // defpackage.yy7
    public final int getType() {
        return 2;
    }

    @Override // defpackage.yy7
    public final Bundle h() {
        Bundle bundle = new Bundle();
        bundle.putBundle(d, null);
        bundle.putInt(e, this.a);
        bundle.putInt(f, 101);
        bundle.putParcelable(g, this.b);
        bundle.putString(h, this.c);
        bundle.putBundle(i, Bundle.EMPTY);
        return bundle;
    }

    public final int hashCode() {
        return Objects.hash(101, this.b, null);
    }

    @Override // defpackage.yy7
    public final MediaSession.Token i() {
        return null;
    }

    public final String toString() {
        return u06.p(new StringBuilder("SessionToken {legacy, uid="), this.a, "}");
    }
}
