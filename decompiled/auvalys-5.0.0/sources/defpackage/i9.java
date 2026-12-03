package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i9 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ Object j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i9(int i, ek1 ek1Var, byte b) {
        super(i, ek1Var);
        this.i0 = b;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((i9) o((ek1) obj2, (qq0) obj)).q(dj9Var);
            case 1:
                return ((i9) o((ek1) obj2, (qq0) obj)).q(dj9Var);
            case 2:
                return ((i9) o((ek1) obj2, (qq0) obj)).q(dj9Var);
            case 3:
                return ((i9) o((ek1) obj2, (g11) obj)).q(dj9Var);
            case 4:
                return ((i9) o((ek1) obj2, (t51) obj)).q(dj9Var);
            case 5:
                return ((i9) o((ek1) obj2, (lj8) obj)).q(dj9Var);
            case 6:
                return ((i9) o((ek1) obj2, (en4) obj)).q(dj9Var);
            case 7:
                return ((i9) o((ek1) obj2, (y95) obj)).q(dj9Var);
            case 8:
                return ((i9) o((ek1) obj2, (cc7) obj)).q(dj9Var);
            case 9:
                return ((i9) o((ek1) obj2, (qq0) obj)).q(dj9Var);
            default:
                return ((i9) o((ek1) obj2, (v28) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                i9 i9Var = new i9(2, ek1Var, (byte) 0);
                i9Var.j0 = obj;
                return i9Var;
            case 1:
                i9 i9Var2 = new i9(2, ek1Var, (byte) 1);
                i9Var2.j0 = obj;
                return i9Var2;
            case 2:
                i9 i9Var3 = new i9(2, ek1Var, (byte) 2);
                i9Var3.j0 = obj;
                return i9Var3;
            case 3:
                i9 i9Var4 = new i9(2, ek1Var, (byte) 3);
                i9Var4.j0 = obj;
                return i9Var4;
            case 4:
                i9 i9Var5 = new i9(2, ek1Var, (byte) 4);
                i9Var5.j0 = obj;
                return i9Var5;
            case 5:
                i9 i9Var6 = new i9(2, ek1Var, (byte) 5);
                i9Var6.j0 = obj;
                return i9Var6;
            case 6:
                i9 i9Var7 = new i9(2, ek1Var, (byte) 6);
                i9Var7.j0 = obj;
                return i9Var7;
            case 7:
                i9 i9Var8 = new i9(2, ek1Var, (byte) 7);
                i9Var8.j0 = obj;
                return i9Var8;
            case 8:
                i9 i9Var9 = new i9(2, ek1Var, (byte) 8);
                i9Var9.j0 = obj;
                return i9Var9;
            case 9:
                i9 i9Var10 = new i9(2, ek1Var, (byte) 9);
                i9Var10.j0 = obj;
                return i9Var10;
            default:
                i9 i9Var11 = new i9(2, ek1Var, (byte) 10);
                i9Var11.j0 = obj;
                return i9Var11;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        switch (this.i0) {
            case 0:
                qq0 qq0Var = (qq0) this.j0;
                x32.R(obj);
                return Boolean.valueOf((qq0Var instanceof uq0) || (qq0Var instanceof tq0));
            case 1:
                qq0 qq0Var2 = (qq0) this.j0;
                x32.R(obj);
                return Boolean.valueOf(qq0Var2 instanceof tq0);
            case 2:
                qq0 qq0Var3 = (qq0) this.j0;
                x32.R(obj);
                return Boolean.valueOf(!(qq0Var3 instanceof br0));
            case 3:
                g11 g11Var = (g11) this.j0;
                x32.R(obj);
                return Boolean.valueOf(tt3.o0(g11Var, d11.a) || tt3.o0(g11Var, a11.a) || tt3.o0(g11Var, c11.a));
            case 4:
                t51 t51Var = (t51) this.j0;
                x32.R(obj);
                return Boolean.valueOf(tt3.o0(t51Var, q51.a));
            case 5:
                x32.R(obj);
                return Boolean.valueOf(!(((lj8) this.j0) instanceof up2));
            case 6:
                en4 en4Var = (en4) this.j0;
                x32.R(obj);
                return Boolean.valueOf(en4Var == en4.Z);
            case 7:
                y95 y95Var = (y95) this.j0;
                x32.R(obj);
                return Boolean.valueOf(y95Var != null);
            case 8:
                x32.R(obj);
                return Boolean.valueOf(((cc7) this.j0) == cc7.X);
            case 9:
                qq0 qq0Var4 = (qq0) this.j0;
                x32.R(obj);
                return Boolean.valueOf(!tt3.o0(qq0Var4, br0.a));
            default:
                v28 v28Var = (v28) this.j0;
                x32.R(obj);
                return Boolean.valueOf(v28Var != v28.X);
        }
    }
}
