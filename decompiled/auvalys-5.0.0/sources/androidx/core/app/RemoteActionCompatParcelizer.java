package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.pp9;
import defpackage.qp9;
import defpackage.rp9;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(pp9 pp9Var) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        rp9 rp9VarH = remoteActionCompat.a;
        boolean z = true;
        if (pp9Var.e(1)) {
            rp9VarH = pp9Var.h();
        }
        remoteActionCompat.a = (IconCompat) rp9VarH;
        CharSequence charSequence = remoteActionCompat.b;
        if (pp9Var.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((qp9) pp9Var).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (pp9Var.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((qp9) pp9Var).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) pp9Var.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (pp9Var.e(5)) {
            z2 = ((qp9) pp9Var).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!pp9Var.e(6)) {
            z = z3;
        } else if (((qp9) pp9Var).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, pp9 pp9Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        pp9Var.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        pp9Var.i(1);
        pp9Var.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        pp9Var.i(2);
        Parcel parcel = ((qp9) pp9Var).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        pp9Var.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        pp9Var.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        pp9Var.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        pp9Var.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
