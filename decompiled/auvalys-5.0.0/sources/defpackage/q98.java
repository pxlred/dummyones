package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q98 implements Parcelable.ClassLoaderCreator {
    public static r98 a(Parcel parcel, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = q98.class.getClassLoader();
        }
        int i = parcel.readInt();
        if (i == 0) {
            return new r98();
        }
        ec6 ec6VarF = y78.Y.f();
        for (int i2 = 0; i2 < i; i2++) {
            ec6VarF.add(parcel.readValue(classLoader));
        }
        return new r98(ec6VarF.c());
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return a(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new r98[i];
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return a(parcel, classLoader);
    }
}
