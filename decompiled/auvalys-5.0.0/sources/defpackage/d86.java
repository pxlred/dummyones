package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d86 implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ byte a;

    public /* synthetic */ d86(byte b) {
        this.a = b;
    }

    public static z76 a(Parcel parcel, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = z76.class.getClassLoader();
        }
        int i = parcel.readInt();
        tq5 tq5Var = new tq5(i);
        for (int i2 = 0; i2 < i; i2++) {
            String string = parcel.readString();
            if (string != null) {
                Object value = parcel.readValue(classLoader);
                value.getClass();
                tq5Var.m(string, (List) value);
            }
        }
        return new z76(new i65(tq5Var));
    }

    public static e86 b(Parcel parcel, ClassLoader classLoader) {
        n98 n98Var;
        if (classLoader == null) {
            classLoader = d86.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i = parcel.readInt();
        if (i == 0) {
            n98Var = js5.Z;
        } else if (i == 1) {
            n98Var = s57.J0;
        } else {
            if (i != 2) {
                qi0.p(u06.l("Unsupported MutableState policy ", i, " was restored"));
                return null;
            }
            n98Var = s57.i0;
        }
        return new e86(value, n98Var);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                return b(parcel, classLoader);
            default:
                return a(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new e86[i];
            default:
                return new z76[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return b(parcel, null);
            default:
                return a(parcel, null);
        }
    }
}
