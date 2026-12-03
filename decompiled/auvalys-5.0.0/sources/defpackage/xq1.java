package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xq1 extends zq1 {
    public static final xq1 Z = new xq1("", 0);
    public static final xq1 h0 = new xq1("", 1);
    public final /* synthetic */ byte Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xq1(Comparable comparable, byte b) {
        super(comparable);
        this.Y = b;
    }

    @Override // defpackage.zq1
    /* renamed from: a */
    public int compareTo(zq1 zq1Var) {
        switch (this.Y) {
            case 0:
                return zq1Var == this ? 0 : 1;
            case 1:
                return zq1Var == this ? 0 : -1;
            default:
                return super.compareTo(zq1Var);
        }
    }

    @Override // defpackage.zq1
    public final void b(StringBuilder sb) {
        switch (this.Y) {
            case 0:
                throw new AssertionError();
            case 1:
                sb.append("(-∞");
                return;
            default:
                sb.append('[');
                sb.append(this.X);
                return;
        }
    }

    @Override // defpackage.zq1
    public final void c(StringBuilder sb) {
        switch (this.Y) {
            case 0:
                sb.append("+∞)");
                return;
            case 1:
                throw new AssertionError();
            default:
                sb.append(this.X);
                sb.append(')');
                return;
        }
    }

    @Override // defpackage.zq1, java.lang.Comparable
    public int compareTo(Object obj) {
        switch (this.Y) {
            case 0:
                return ((zq1) obj) == this ? 0 : 1;
            case 1:
                return ((zq1) obj) == this ? 0 : -1;
            default:
                return super.compareTo(obj);
        }
    }

    @Override // defpackage.zq1
    public Comparable d() {
        switch (this.Y) {
            case 0:
                throw new IllegalStateException("range unbounded on this side");
            case 1:
                throw new IllegalStateException("range unbounded on this side");
            default:
                return super.d();
        }
    }

    @Override // defpackage.zq1
    public final boolean e(Comparable comparable) {
        switch (this.Y) {
            case 0:
                break;
            case 1:
                break;
            default:
                int i = z57.Z;
                if (this.X.compareTo(comparable) <= 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // defpackage.zq1
    public final int hashCode() {
        switch (this.Y) {
            case 0:
                return System.identityHashCode(this);
            case 1:
                return System.identityHashCode(this);
            default:
                return this.X.hashCode();
        }
    }

    public final String toString() {
        switch (this.Y) {
            case 0:
                return "+∞";
            case 1:
                return "-∞";
            default:
                return "\\" + this.X + "/";
        }
    }
}
