package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i33 implements fi5 {
    public static final i33 b = new i33(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ i33(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.fi5
    public final o67 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!l33.class.isAssignableFrom(cls)) {
                    qi0.n("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (o67) l33.d(cls.asSubclass(l33.class)).c(3);
                } catch (Exception e) {
                    df5.p("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // defpackage.fi5
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return l33.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
