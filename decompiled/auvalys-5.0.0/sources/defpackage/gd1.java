package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gd1 implements ek1 {
    public static final gd1 Y = new gd1(0);
    public static final gd1 Z = new gd1(1);
    public final /* synthetic */ byte X;

    public /* synthetic */ gd1(byte b) {
        this.X = b;
    }

    public String toString() {
        switch (this.X) {
            case 0:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.ek1
    public final void u(Object obj) {
        switch (this.X) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return;
        }
    }

    @Override // defpackage.ek1
    public final zl1 z() {
        switch (this.X) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return de2.X;
        }
    }

    private final void a(Object obj) {
    }
}
