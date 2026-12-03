package defpackage;

import android.app.Notification;
import android.os.Parcel;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tw5 {
    public final String a;
    public final short b;
    public final Notification c;

    /* JADX WARN: Multi-variable type inference failed */
    public tw5(String str, int i, Notification notification) {
        this.a = str;
        this.b = i;
        this.c = notification;
    }

    public final void a(xh3 xh3Var) {
        String str = this.a;
        short s = this.b;
        Notification notification = this.c;
        vh3 vh3Var = (vh3) xh3Var;
        vh3Var.getClass();
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(xh3.e);
            parcelObtain.writeString(str);
            parcelObtain.writeInt(s);
            parcelObtain.writeString(null);
            parcelObtain.writeTypedObject(notification, 0);
            vh3Var.g.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotifyTask[packageName:");
        sb.append(this.a);
        sb.append(", id:");
        return u06.p(sb, this.b, ", tag:null]");
    }
}
