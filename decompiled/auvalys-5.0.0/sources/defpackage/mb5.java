package defpackage;

import android.app.PendingIntent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mb5 extends Binder implements jh3 {
    public final WeakReference g;
    public int h;

    public mb5(db5 db5Var) {
        attachInterface(this, "androidx.media3.session.IMediaController");
        this.g = new WeakReference(db5Var);
        this.h = -1;
    }

    public static jh3 H0(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaController");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof jh3)) {
            return (jh3) iInterfaceQueryLocalInterface;
        }
        ih3 ih3Var = new ih3();
        ih3Var.g = iBinder;
        return ih3Var;
    }

    @Override // defpackage.jh3
    public final void B(int i, Bundle bundle) {
        int i2;
        if (bundle == null || (i2 = this.h) == -1) {
            return;
        }
        try {
            I0(new vl1((Object) sy7.b(i2, bundle), (byte) 22));
        } catch (RuntimeException e) {
            r55.q0("MediaControllerStub", "Ignoring malformed Bundle for SessionPositionInfo", e);
        }
    }

    @Override // defpackage.jh3
    public final void C(int i, int i2, Bundle bundle, String str) {
        if (TextUtils.isEmpty(str)) {
            r55.p0("MediaControllerStub", "onChildrenChanged(): Ignoring empty parentId");
            return;
        }
        if (i2 < 0) {
            wl1.z("onChildrenChanged(): Ignoring negative itemCount: ", i2, "MediaControllerStub");
            return;
        }
        if (bundle != null) {
            try {
                hc5.a(bundle);
            } catch (RuntimeException e) {
                r55.q0("MediaControllerStub", "Ignoring malformed Bundle for LibraryParams", e);
                return;
            }
        }
        I0(new w65((byte) 8));
    }

    @Override // defpackage.jh3
    public final void E(int i, Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            r55.p0("MediaControllerStub", "Ignoring custom command with null args.");
            return;
        }
        try {
            I0(new rv1(i, ey7.a(bundle), bundle2));
        } catch (RuntimeException e) {
            r55.q0("MediaControllerStub", "Ignoring malformed Bundle for SessionCommand", e);
        }
    }

    @Override // defpackage.jh3
    public final void F0(int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            J0(i, uy7.a(bundle));
        } catch (RuntimeException e) {
            r55.q0("MediaControllerStub", "Ignoring malformed Bundle for SessionResult", e);
        }
    }

    @Override // defpackage.jh3
    public final void H(int i, Bundle bundle, Bundle bundle2) {
        int i2;
        if (bundle == null || bundle2 == null || (i2 = this.h) == -1) {
            return;
        }
        try {
            try {
                I0(new tc((Object) zh6.r(i2, bundle), (Object) new xh6(bundle2.getBoolean(xh6.d, false), bundle2.getBoolean(xh6.e, false)), (byte) 18));
            } catch (RuntimeException e) {
                r55.q0("MediaControllerStub", "Ignoring malformed Bundle for BundlingExclusions", e);
            }
        } catch (RuntimeException e2) {
            r55.q0("MediaControllerStub", "Ignoring malformed Bundle for PlayerInfo", e2);
        }
    }

    public final void I0(lb5 lb5Var) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            db5 db5Var = (db5) this.g.get();
            if (db5Var == null) {
                return;
            }
            ao9.P(db5Var.a.e, new vp2((Object) db5Var, (Object) lb5Var, (byte) 11));
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    public final void J0(int i, Object obj) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            db5 db5Var = (db5) this.g.get();
            if (db5Var == null) {
                return;
            }
            db5Var.b.f(i, obj);
            db5Var.a.X0(new tl(db5Var, i, (byte) 5));
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // defpackage.jh3
    public final void L(int i, List list) {
        if (list == null || this.h == -1) {
            return;
        }
        try {
            cm3 cm3VarJ = fm3.j();
            for (int i2 = 0; i2 < list.size(); i2++) {
                Bundle bundle = (Bundle) list.get(i2);
                bundle.getClass();
                cm3VarJ.c(ib1.h(this.h, bundle));
            }
            I0(new rv1(i, cm3VarJ.f(), (byte) 2));
        } catch (RuntimeException e) {
            r55.q0("MediaControllerStub", "Ignoring malformed Bundle for CommandButton", e);
        }
    }

    @Override // defpackage.jh3
    public final void O(int i, Bundle bundle) {
        int i2;
        if (bundle == null || (i2 = this.h) == -1) {
            return;
        }
        try {
            J0(i, de4.a(i2, bundle));
        } catch (RuntimeException e) {
            r55.q0("MediaControllerStub", "Ignoring malformed Bundle for LibraryResult", e);
        }
    }

    @Override // defpackage.jh3
    public final void b() {
        I0(new w65((byte) 7));
    }

    @Override // defpackage.jh3
    public final void c(int i) {
        I0(new w65((byte) 6));
    }

    @Override // defpackage.jh3
    public final void d(int i, int i2, int i3) {
        I0(new sk2(i2, i3, (byte) 2));
    }

    @Override // defpackage.jh3
    public final void f(int i, List list) {
        if (list == null || this.h == -1) {
            return;
        }
        try {
            cm3 cm3VarJ = fm3.j();
            for (int i2 = 0; i2 < list.size(); i2++) {
                Bundle bundle = (Bundle) list.get(i2);
                bundle.getClass();
                cm3VarJ.c(ib1.h(this.h, bundle));
            }
            I0(new rv1(i, cm3VarJ.f(), (byte) 3));
        } catch (RuntimeException e) {
            r55.q0("MediaControllerStub", "Ignoring malformed Bundle for CommandButton", e);
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaController");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaController");
            return true;
        }
        if (i == 4001) {
            C(parcel.readInt(), parcel.readInt(), (Bundle) w02.x0(parcel, Bundle.CREATOR), parcel.readString());
            return true;
        }
        if (i != 4002) {
            switch (i) {
                case 3001:
                    q(parcel.readInt(), (Bundle) w02.x0(parcel, Bundle.CREATOR));
                    return true;
                case 3002:
                    F0(parcel.readInt(), (Bundle) w02.x0(parcel, Bundle.CREATOR));
                    return true;
                case 3003:
                    O(parcel.readInt(), (Bundle) w02.x0(parcel, Bundle.CREATOR));
                    return true;
                case 3004:
                    f(parcel.readInt(), parcel.createTypedArrayList(Bundle.CREATOR));
                    return true;
                case 3005:
                    int i3 = parcel.readInt();
                    Parcelable.Creator creator = Bundle.CREATOR;
                    E(i3, (Bundle) w02.x0(parcel, creator), (Bundle) w02.x0(parcel, creator));
                    return true;
                case 3006:
                    parcel.readInt();
                    b();
                    return true;
                case 3007:
                    s0(parcel.readInt(), (Bundle) w02.x0(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                    return true;
                case 3008:
                    B(parcel.readInt(), (Bundle) w02.x0(parcel, Bundle.CREATOR));
                    return true;
                case 3009:
                    y(parcel.readInt(), (Bundle) w02.x0(parcel, Bundle.CREATOR));
                    return true;
                case 3010:
                    parcel.readInt();
                    Parcelable.Creator creator2 = Bundle.CREATOR;
                    Bundle bundle = (Bundle) w02.x0(parcel, creator2);
                    Bundle bundle2 = (Bundle) w02.x0(parcel, creator2);
                    if (bundle != null && bundle2 != null) {
                        try {
                            try {
                                I0(new tc((Object) fy7.a(bundle), (Object) jh6.b(bundle2), (byte) 19));
                                break;
                            } catch (RuntimeException e) {
                                r55.q0("MediaControllerStub", "Ignoring malformed Bundle for Commands", e);
                                break;
                            }
                        } catch (RuntimeException e2) {
                            r55.q0("MediaControllerStub", "Ignoring malformed Bundle for SessionCommands", e2);
                            break;
                        }
                    }
                    break;
                case 3011:
                    c(parcel.readInt());
                    return true;
                case 3012:
                    parcel.readInt();
                    Bundle bundleK = ao9.k((Bundle) w02.x0(parcel, Bundle.CREATOR));
                    if (bundleK == null) {
                        r55.p0("MediaControllerStub", "Ignoring null Bundle for extras");
                        return true;
                    }
                    I0(new vl1((Object) bundleK, (byte) 24));
                    return true;
                case 3013:
                    int i4 = parcel.readInt();
                    Parcelable.Creator creator3 = Bundle.CREATOR;
                    H(i4, (Bundle) w02.x0(parcel, creator3), (Bundle) w02.x0(parcel, creator3));
                    return true;
                case 3014:
                    I0(new vl1(parcel.readInt(), (PendingIntent) w02.x0(parcel, PendingIntent.CREATOR)));
                    return true;
                case 3015:
                    parcel.readInt();
                    try {
                        py7.a((Bundle) w02.x0(parcel, Bundle.CREATOR));
                        I0(new w65((byte) 5));
                        break;
                    } catch (RuntimeException e3) {
                        r55.q0("MediaControllerStub", "Ignoring malformed Bundle for SessionError", e3);
                        break;
                    }
                case 3016:
                    L(parcel.readInt(), parcel.createTypedArrayList(Bundle.CREATOR));
                    return true;
                case 3017:
                    int i5 = parcel.readInt();
                    Parcelable.Creator creator4 = Bundle.CREATOR;
                    Bundle bundle3 = (Bundle) w02.x0(parcel, creator4);
                    Bundle bundle4 = (Bundle) w02.x0(parcel, creator4);
                    Bundle bundle5 = (Bundle) w02.x0(parcel, creator4);
                    if (bundle3 != null && bundle4 != null) {
                        try {
                            I0(new fu1(i5, ey7.a(bundle3), bundle4, bundle5));
                            break;
                        } catch (RuntimeException e4) {
                            r55.q0("MediaControllerStub", "Ignoring malformed Bundle for SessionCommand", e4);
                            break;
                        }
                    } else {
                        r55.p0("MediaControllerStub", "Ignoring custom command progress update with null args.");
                        break;
                    }
                case 3018:
                    d(parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        } else {
            parcel.readInt();
            String string = parcel.readString();
            int i6 = parcel.readInt();
            Bundle bundle6 = (Bundle) w02.x0(parcel, Bundle.CREATOR);
            if (TextUtils.isEmpty(string)) {
                r55.p0("MediaControllerStub", "onSearchResultChanged(): Ignoring empty query");
            } else if (i6 < 0) {
                wl1.z("onSearchResultChanged(): Ignoring negative itemCount: ", i6, "MediaControllerStub");
            } else if (bundle6 == null) {
                I0(new w65((byte) 8));
            } else {
                try {
                    hc5.a(bundle6);
                    I0(new w65((byte) 8));
                } catch (RuntimeException e5) {
                    r55.q0("MediaControllerStub", "Ignoring malformed Bundle for LibraryParams", e5);
                }
            }
        }
        return true;
    }

    @Override // defpackage.jh3
    public final void q(int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            sh1 sh1VarA = sh1.a(bundle);
            this.h = sh1VarA.b;
            I0(new vl1((Object) sh1VarA, (byte) 21));
        } catch (RuntimeException e) {
            r55.q0("MediaControllerStub", "Malformed Bundle for ConnectionResult. Disconnected from the session.", e);
            b();
        }
    }

    @Override // defpackage.jh3
    public final void s0(int i, Bundle bundle, boolean z) {
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean(xh6.d, z);
        bundle2.putBoolean(xh6.e, true);
        H(i, bundle, bundle2);
    }

    @Override // defpackage.jh3
    public final void y(int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            I0(new kb5(jh6.b(bundle)));
        } catch (RuntimeException e) {
            r55.q0("MediaControllerStub", "Ignoring malformed Bundle for Commands", e);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
