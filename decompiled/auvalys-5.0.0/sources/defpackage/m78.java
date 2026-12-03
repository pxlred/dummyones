package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m78 extends sg7 implements v13 {
    public Object Z;
    public Iterator h0;
    public int i0;
    public int j0;
    public byte k0;
    public /* synthetic */ Object l0;
    public final /* synthetic */ int m0;
    public final /* synthetic */ int n0;
    public final /* synthetic */ Iterator o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m78(int i, int i2, Iterator it, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = i;
        this.n0 = i2;
        this.o0 = it;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((m78) o((ek1) obj2, (kx7) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        m78 m78Var = new m78(this.m0, this.n0, this.o0, ek1Var);
        m78Var.l0 = obj;
        return m78Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0138 A[SYNTHETIC] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        int i;
        int i2;
        int i3;
        Iterator it;
        gi7 gi7Var;
        ArrayList arrayList;
        int i4;
        Iterator it2;
        int i5;
        int i6;
        gi7 gi7Var2;
        boolean z;
        kx7 kx7Var = (kx7) this.l0;
        byte b = this.k0;
        int i7 = this.n0;
        boolean z2 = true;
        int i8 = this.m0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            int i9 = i8 <= 1024 ? i8 : 1024;
            i = i7 - i8;
            Iterator it3 = this.o0;
            if (i >= 0) {
                arrayList = new ArrayList(i9);
                i4 = i9;
                it2 = it3;
                i5 = 0;
                while (it2.hasNext()) {
                }
                if (!arrayList.isEmpty()) {
                }
            } else {
                gi7 gi7Var3 = new gi7(0, new Object[i9]);
                i2 = i9;
                i3 = i;
                it = it3;
                gi7Var = gi7Var3;
                while (true) {
                    int i10 = gi7Var.Y;
                    Object[] objArr = gi7Var.X;
                    if (it.hasNext()) {
                    }
                    z2 = z;
                }
            }
        } else if (b != 1) {
            if (b == 2) {
            } else if (b == 3) {
                i3 = this.j0;
                i2 = this.i0;
                it = this.h0;
                gi7Var = (gi7) this.Z;
                x32.R(obj);
                gi7Var.b(i7);
                while (true) {
                    int i102 = gi7Var.Y;
                    Object[] objArr2 = gi7Var.X;
                    if (it.hasNext()) {
                        i6 = i2;
                        gi7Var2 = gi7Var;
                        break;
                    }
                    Object next = it.next();
                    z = z2;
                    if (gi7Var.a() == i102) {
                        qi0.p("ring buffer is full");
                        return null;
                    }
                    int i11 = gi7Var.Z;
                    int i12 = gi7Var.h0;
                    objArr2[(i11 + i12) % i102] = next;
                    gi7Var.h0 = i12 + 1;
                    if (gi7Var.a() == i102) {
                        if (gi7Var.h0 >= i8) {
                            ArrayList arrayList2 = new ArrayList(gi7Var);
                            this.l0 = kx7Var;
                            this.Z = gi7Var;
                            this.h0 = it;
                            this.i0 = i2;
                            this.j0 = i3;
                            this.k0 = (byte) 3;
                            kx7Var.b(this, arrayList2);
                            return jm1Var;
                        }
                        int i13 = i102 + (i102 >> 1) + 1;
                        if (i13 > i8) {
                            i13 = i8;
                        }
                        gi7Var = new gi7(gi7Var.h0, gi7Var.Z == 0 ? Arrays.copyOf(objArr2, i13) : gi7Var.toArray(new Object[i13]));
                    }
                    z2 = z;
                }
            } else if (b == 4) {
                i3 = this.j0;
                i6 = this.i0;
                gi7Var2 = (gi7) this.Z;
                x32.R(obj);
                gi7Var2.b(i7);
                if (gi7Var2.h0 > i7) {
                    ArrayList arrayList3 = new ArrayList(gi7Var2);
                    this.l0 = kx7Var;
                    this.Z = gi7Var2;
                    this.h0 = null;
                    this.i0 = i6;
                    this.j0 = i3;
                    this.k0 = (byte) 4;
                    kx7Var.b(this, arrayList3);
                    return jm1Var;
                }
                if (!gi7Var2.isEmpty()) {
                    this.l0 = null;
                    this.Z = null;
                    this.h0 = null;
                    this.i0 = i6;
                    this.j0 = i3;
                    this.k0 = (byte) 5;
                    kx7Var.b(this, gi7Var2);
                    return jm1Var;
                }
            } else {
                if (b != 5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            x32.R(obj);
        } else {
            i5 = this.j0;
            i4 = this.i0;
            it2 = this.h0;
            x32.R(obj);
            arrayList = new ArrayList(i8);
            i = i5;
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (i5 > 0) {
                    i5--;
                } else {
                    arrayList.add(next2);
                    if (arrayList.size() == i8) {
                        this.l0 = kx7Var;
                        this.Z = arrayList;
                        this.h0 = it2;
                        this.i0 = i4;
                        this.j0 = i;
                        this.k0 = (byte) 1;
                        kx7Var.b(this, arrayList);
                        return jm1Var;
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                this.l0 = null;
                this.Z = null;
                this.h0 = null;
                this.i0 = i4;
                this.j0 = i;
                this.k0 = (byte) 2;
                kx7Var.b(this, arrayList);
                return jm1Var;
            }
        }
        return dj9.a;
    }
}
