package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uf9 {
    public static final uf9 e = new uf9(0, 0, new Object[0], null);
    public int a;
    public int b;
    public final r24 c;
    public Object[] d;

    public uf9(int i, int i2, Object[] objArr, r24 r24Var) {
        this.a = i;
        this.b = i2;
        this.c = r24Var;
        this.d = objArr;
    }

    public static uf9 j(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, r24 r24Var) {
        if (i3 > 30) {
            return new uf9(0, 0, new Object[]{obj, obj2, obj3, obj4}, r24Var);
        }
        int iK = jp8.k(i, i3);
        int iK2 = jp8.k(i2, i3);
        if (iK != iK2) {
            return new uf9((1 << iK) | (1 << iK2), 0, iK < iK2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, r24Var);
        }
        return new uf9(0, 1 << iK, new Object[]{j(i, obj, obj2, i2, obj3, obj4, i3 + 5, r24Var)}, r24Var);
    }

    public final Object[] a(int i, int i2, int i3, Object obj, Object obj2, int i4, r24 r24Var) {
        Object obj3 = this.d[i];
        uf9 uf9VarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i), i3, obj, obj2, i4 + 5, r24Var);
        int iT = t(i2);
        int i5 = iT + 1;
        Object[] objArr = this.d;
        Object[] objArr2 = new Object[objArr.length - 1];
        rt.B0(0, i, 6, objArr, objArr2);
        rt.y0(i, i + 2, i5, objArr, objArr2);
        objArr2[iT - 1] = uf9VarJ;
        rt.y0(iT, i5, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public final int b() {
        if (this.b == 0) {
            return this.d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.a);
        int length = this.d.length;
        for (int i = iBitCount * 2; i < length; i++) {
            iBitCount += s(i).b();
        }
        return iBitCount;
    }

    public final boolean c(Object obj) {
        ns3 ns3VarI0 = v62.i0(v62.n0(0, this.d.length), 2);
        int i = ns3VarI0.X;
        int i2 = ns3VarI0.Y;
        int i3 = ns3VarI0.Z;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (!tt3.o0(obj, this.d[i])) {
                if (i != i2) {
                    i += i3;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i, int i2, Object obj) {
        int iK = 1 << jp8.k(i, i2);
        if (h(iK)) {
            return tt3.o0(obj, this.d[f(iK)]);
        }
        if (!i(iK)) {
            return false;
        }
        uf9 uf9VarS = s(t(iK));
        return i2 == 30 ? uf9VarS.c(obj) : uf9VarS.d(i, i2 + 5, obj);
    }

    public final boolean e(uf9 uf9Var) {
        if (this == uf9Var) {
            return true;
        }
        if (this.b == uf9Var.b && this.a == uf9Var.a) {
            int length = this.d.length;
            for (int i = 0; i < length; i++) {
                if (this.d[i] == uf9Var.d[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(int i) {
        return Integer.bitCount(this.a & (i - 1)) * 2;
    }

    public final Object g(int i, int i2, Object obj) {
        int iK = 1 << jp8.k(i, i2);
        if (h(iK)) {
            int iF = f(iK);
            if (tt3.o0(obj, this.d[iF])) {
                return x(iF);
            }
            return null;
        }
        if (!i(iK)) {
            return null;
        }
        uf9 uf9VarS = s(t(iK));
        if (i2 != 30) {
            return uf9VarS.g(i, i2 + 5, obj);
        }
        ns3 ns3VarI0 = v62.i0(v62.n0(0, uf9VarS.d.length), 2);
        int i3 = ns3VarI0.X;
        int i4 = ns3VarI0.Y;
        int i5 = ns3VarI0.Z;
        if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
            return null;
        }
        while (!tt3.o0(obj, uf9VarS.d[i3])) {
            if (i3 == i4) {
                return null;
            }
            i3 += i5;
        }
        return uf9VarS.x(i3);
    }

    public final boolean h(int i) {
        return (this.a & i) != 0;
    }

    public final boolean i(int i) {
        return (this.b & i) != 0;
    }

    public final uf9 k(int i, vb6 vb6Var) {
        vb6Var.c(vb6Var.j0 - 1);
        vb6Var.h0 = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != vb6Var.Y) {
            return new uf9(0, 0, jp8.n(i, objArr), vb6Var.Y);
        }
        this.d = jp8.n(i, objArr);
        return this;
    }

    public final uf9 l(int i, Object obj, Object obj2, int i2, vb6 vb6Var) {
        vb6 vb6Var2;
        uf9 uf9VarL;
        int iK = 1 << jp8.k(i, i2);
        boolean zH = h(iK);
        r24 r24Var = this.c;
        if (zH) {
            int iF = f(iK);
            if (!tt3.o0(obj, this.d[iF])) {
                vb6Var.c(vb6Var.j0 + 1);
                r24 r24Var2 = vb6Var.Y;
                if (r24Var != r24Var2) {
                    return new uf9(this.a ^ iK, this.b | iK, a(iF, iK, i, obj, obj2, i2, r24Var2), r24Var2);
                }
                this.d = a(iF, iK, i, obj, obj2, i2, r24Var2);
                this.a ^= iK;
                this.b |= iK;
                return this;
            }
            vb6Var.h0 = x(iF);
            if (x(iF) == obj2) {
                return this;
            }
            if (r24Var == vb6Var.Y) {
                this.d[iF + 1] = obj2;
                return this;
            }
            vb6Var.i0++;
            Object[] objArr = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            objArrCopyOf[iF + 1] = obj2;
            return new uf9(this.a, this.b, objArrCopyOf, vb6Var.Y);
        }
        if (!i(iK)) {
            vb6Var.c(vb6Var.j0 + 1);
            r24 r24Var3 = vb6Var.Y;
            int iF2 = f(iK);
            Object[] objArr2 = this.d;
            if (r24Var != r24Var3) {
                return new uf9(this.a | iK, this.b, jp8.l(objArr2, iF2, obj, obj2), r24Var3);
            }
            this.d = jp8.l(objArr2, iF2, obj, obj2);
            this.a |= iK;
            return this;
        }
        int iT = t(iK);
        uf9 uf9VarS = s(iT);
        if (i2 == 30) {
            ns3 ns3VarI0 = v62.i0(v62.n0(0, uf9VarS.d.length), 2);
            int i3 = ns3VarI0.X;
            int i4 = ns3VarI0.Y;
            int i5 = ns3VarI0.Z;
            if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
                vb6Var.c(vb6Var.j0 + 1);
                uf9VarL = new uf9(0, 0, jp8.l(uf9VarS.d, 0, obj, obj2), vb6Var.Y);
                vb6Var2 = vb6Var;
            } else {
                while (!tt3.o0(obj, uf9VarS.d[i3])) {
                    if (i3 == i4) {
                        vb6Var.c(vb6Var.j0 + 1);
                        uf9VarL = new uf9(0, 0, jp8.l(uf9VarS.d, 0, obj, obj2), vb6Var.Y);
                        break;
                    }
                    i3 += i5;
                }
                vb6Var.h0 = uf9VarS.x(i3);
                if (uf9VarS.c == vb6Var.Y) {
                    uf9VarS.d[i3 + 1] = obj2;
                    uf9VarL = uf9VarS;
                } else {
                    vb6Var.i0++;
                    Object[] objArr3 = uf9VarS.d;
                    Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length);
                    objArrCopyOf2[i3 + 1] = obj2;
                    uf9VarL = new uf9(0, 0, objArrCopyOf2, vb6Var.Y);
                }
                vb6Var2 = vb6Var;
            }
        } else {
            vb6Var2 = vb6Var;
            uf9VarL = uf9VarS.l(i, obj, obj2, i2 + 5, vb6Var2);
        }
        return uf9VarS == uf9VarL ? this : r(iT, uf9VarL, vb6Var2.Y);
    }

    public final uf9 m(uf9 uf9Var, int i, q02 q02Var, vb6 vb6Var) {
        Object[] objArr;
        uf9 uf9VarJ;
        if (this == uf9Var) {
            q02Var.a += b();
            return this;
        }
        int i2 = 0;
        if (i > 30) {
            r24 r24Var = vb6Var.Y;
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + uf9Var.d.length);
            int length = this.d.length;
            ns3 ns3VarI0 = v62.i0(v62.n0(0, uf9Var.d.length), 2);
            int i3 = ns3VarI0.X;
            int i4 = ns3VarI0.Y;
            int i5 = ns3VarI0.Z;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (c(uf9Var.d[i3])) {
                        q02Var.a++;
                    } else {
                        Object[] objArr3 = uf9Var.d;
                        objArrCopyOf[length] = objArr3[i3];
                        objArrCopyOf[length + 1] = objArr3[i3 + 1];
                        length += 2;
                    }
                    if (i3 == i4) {
                        break;
                    }
                    i3 += i5;
                }
            }
            if (length != this.d.length) {
                if (length != uf9Var.d.length) {
                    return length == objArrCopyOf.length ? new uf9(0, 0, objArrCopyOf, r24Var) : new uf9(0, 0, Arrays.copyOf(objArrCopyOf, length), r24Var);
                }
            }
            return this;
        }
        int i6 = this.b | uf9Var.b;
        int i7 = this.a;
        int i8 = uf9Var.a;
        int i9 = (i7 ^ i8) & (~i6);
        int i10 = i7 & i8;
        int i11 = i9;
        while (i10 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i10);
            if (tt3.o0(this.d[f(iLowestOneBit)], uf9Var.d[uf9Var.f(iLowestOneBit)])) {
                i11 |= iLowestOneBit;
            } else {
                i6 |= iLowestOneBit;
            }
            i10 ^= iLowestOneBit;
        }
        if ((i6 & i11) != 0) {
            qt6.b("Check failed.");
        }
        uf9 uf9Var2 = (tt3.o0(this.c, vb6Var.Y) && this.a == i11 && this.b == i6) ? this : new uf9(i11, i6, new Object[Integer.bitCount(i6) + (Integer.bitCount(i11) * 2)], null);
        int i12 = i6;
        int i13 = 0;
        while (i12 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i12);
            Object[] objArr4 = uf9Var2.d;
            int length2 = (objArr4.length - 1) - i13;
            if (i(iLowestOneBit2)) {
                uf9VarJ = s(t(iLowestOneBit2));
                if (uf9Var.i(iLowestOneBit2)) {
                    uf9VarJ = uf9VarJ.m(uf9Var.s(uf9Var.t(iLowestOneBit2)), i + 5, q02Var, vb6Var);
                    objArr = objArr4;
                } else if (uf9Var.h(iLowestOneBit2)) {
                    int iF = uf9Var.f(iLowestOneBit2);
                    Object obj = uf9Var.d[iF];
                    Object objX = uf9Var.x(iF);
                    int i14 = vb6Var.j0;
                    objArr = objArr4;
                    uf9VarJ = uf9VarJ.l(obj != null ? obj.hashCode() : i2, obj, objX, i + 5, vb6Var);
                    if (vb6Var.j0 == i14) {
                        q02Var.a++;
                    }
                } else {
                    objArr = objArr4;
                }
            } else {
                objArr = objArr4;
                if (uf9Var.i(iLowestOneBit2)) {
                    uf9 uf9VarS = uf9Var.s(uf9Var.t(iLowestOneBit2));
                    if (h(iLowestOneBit2)) {
                        int iF2 = f(iLowestOneBit2);
                        Object obj2 = this.d[iF2];
                        int i15 = i + 5;
                        if (uf9VarS.d(obj2 != null ? obj2.hashCode() : 0, i15, obj2)) {
                            q02Var.a++;
                            uf9VarJ = uf9VarS;
                        } else {
                            uf9VarJ = uf9VarS.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(iF2), i15, vb6Var);
                        }
                    } else {
                        uf9VarJ = uf9VarS;
                    }
                } else {
                    int iF3 = f(iLowestOneBit2);
                    Object obj3 = this.d[iF3];
                    Object objX2 = x(iF3);
                    int iF4 = uf9Var.f(iLowestOneBit2);
                    Object obj4 = uf9Var.d[iF4];
                    uf9VarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, objX2, obj4 != null ? obj4.hashCode() : 0, obj4, uf9Var.x(iF4), i + 5, vb6Var.Y);
                }
            }
            objArr[length2] = uf9VarJ;
            i13++;
            i12 ^= iLowestOneBit2;
            i2 = 0;
        }
        int i16 = 0;
        while (i11 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i11);
            int i17 = i16 * 2;
            if (uf9Var.h(iLowestOneBit3)) {
                int iF5 = uf9Var.f(iLowestOneBit3);
                Object[] objArr5 = uf9Var2.d;
                objArr5[i17] = uf9Var.d[iF5];
                objArr5[i17 + 1] = uf9Var.x(iF5);
                if (h(iLowestOneBit3)) {
                    q02Var.a++;
                }
            } else {
                int iF6 = f(iLowestOneBit3);
                Object[] objArr6 = uf9Var2.d;
                objArr6[i17] = this.d[iF6];
                objArr6[i17 + 1] = x(iF6);
            }
            i16++;
            i11 ^= iLowestOneBit3;
        }
        if (!e(uf9Var2)) {
            return uf9Var.e(uf9Var2) ? uf9Var : uf9Var2;
        }
        return this;
    }

    public final uf9 n(int i, Object obj, int i2, vb6 vb6Var) {
        uf9 uf9VarN;
        int iK = 1 << jp8.k(i, i2);
        if (h(iK)) {
            int iF = f(iK);
            if (tt3.o0(obj, this.d[iF])) {
                return p(iF, iK, vb6Var);
            }
        } else if (i(iK)) {
            int iT = t(iK);
            uf9 uf9VarS = s(iT);
            if (i2 == 30) {
                ns3 ns3VarI0 = v62.i0(v62.n0(0, uf9VarS.d.length), 2);
                int i3 = ns3VarI0.X;
                int i4 = ns3VarI0.Y;
                int i5 = ns3VarI0.Z;
                if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
                    uf9VarN = uf9VarS;
                    break;
                }
                while (!tt3.o0(obj, uf9VarS.d[i3])) {
                    if (i3 == i4) {
                        uf9VarN = uf9VarS;
                        break;
                    }
                    i3 += i5;
                }
                uf9VarN = uf9VarS.k(i3, vb6Var);
            } else {
                uf9VarN = uf9VarS.n(i, obj, i2 + 5, vb6Var);
            }
            return q(uf9VarS, uf9VarN, iT, iK, vb6Var.Y);
        }
        return this;
    }

    public final uf9 o(int i, Object obj, Object obj2, int i2, vb6 vb6Var) {
        vb6 vb6Var2;
        uf9 uf9VarO;
        int iK = 1 << jp8.k(i, i2);
        if (h(iK)) {
            int iF = f(iK);
            return (tt3.o0(obj, this.d[iF]) && tt3.o0(obj2, x(iF))) ? p(iF, iK, vb6Var) : this;
        }
        if (!i(iK)) {
            return this;
        }
        int iT = t(iK);
        uf9 uf9VarS = s(iT);
        if (i2 == 30) {
            ns3 ns3VarI0 = v62.i0(v62.n0(0, uf9VarS.d.length), 2);
            int i3 = ns3VarI0.X;
            int i4 = ns3VarI0.Y;
            int i5 = ns3VarI0.Z;
            if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
                uf9VarO = uf9VarS;
                vb6Var2 = vb6Var;
            } else {
                while (true) {
                    if (!tt3.o0(obj, uf9VarS.d[i3]) || !tt3.o0(obj2, uf9VarS.x(i3))) {
                        if (i3 == i4) {
                            break;
                        }
                        i3 += i5;
                    } else {
                        uf9VarO = uf9VarS.k(i3, vb6Var);
                        break;
                    }
                }
                uf9VarO = uf9VarS;
                vb6Var2 = vb6Var;
            }
        } else {
            vb6Var2 = vb6Var;
            uf9VarO = uf9VarS.o(i, obj, obj2, i2 + 5, vb6Var2);
        }
        return q(uf9VarS, uf9VarO, iT, iK, vb6Var2.Y);
    }

    public final uf9 p(int i, int i2, vb6 vb6Var) {
        vb6Var.c(vb6Var.j0 - 1);
        vb6Var.h0 = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != vb6Var.Y) {
            return new uf9(i2 ^ this.a, this.b, jp8.n(i, objArr), vb6Var.Y);
        }
        this.d = jp8.n(i, objArr);
        this.a ^= i2;
        return this;
    }

    public final uf9 q(uf9 uf9Var, uf9 uf9Var2, int i, int i2, r24 r24Var) {
        r24 r24Var2 = this.c;
        if (uf9Var2 != null) {
            return (r24Var2 == r24Var || uf9Var != uf9Var2) ? r(i, uf9Var2, r24Var) : this;
        }
        Object[] objArr = this.d;
        if (objArr.length == 1) {
            return null;
        }
        if (r24Var2 != r24Var) {
            return new uf9(this.a, this.b ^ i2, jp8.o(i, objArr), r24Var);
        }
        this.d = jp8.o(i, objArr);
        this.b ^= i2;
        return this;
    }

    public final uf9 r(int i, uf9 uf9Var, r24 r24Var) {
        Object[] objArr = this.d;
        if (objArr.length == 1 && uf9Var.d.length == 2 && uf9Var.b == 0) {
            uf9Var.a = this.b;
            return uf9Var;
        }
        if (this.c == r24Var) {
            objArr[i] = uf9Var;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = uf9Var;
        return new uf9(this.a, this.b, objArrCopyOf, r24Var);
    }

    public final uf9 s(int i) {
        Object obj = this.d[i];
        obj.getClass();
        return (uf9) obj;
    }

    public final int t(int i) {
        return (this.d.length - 1) - Integer.bitCount(this.b & (i - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c6, code lost:
    
        if (r13 != null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00cf, code lost:
    
        if (r13 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d2, code lost:
    
        r13.Y = w(r11, r4, (defpackage.uf9) r13.Y);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00dc, code lost:
    
        return r13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final as0 u(int i, int i2, Object obj, Object obj2) {
        as0 as0VarU;
        int iK = 1 << jp8.k(i, i2);
        if (h(iK)) {
            int iF = f(iK);
            if (!tt3.o0(obj, this.d[iF])) {
                return new as0(new uf9(this.a ^ iK, this.b | iK, a(iF, iK, i, obj, obj2, i2, null), null), 1);
            }
            if (x(iF) != obj2) {
                Object[] objArr = this.d;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                objArrCopyOf[iF + 1] = obj2;
                return new as0(new uf9(this.a, this.b, objArrCopyOf, null), 0);
            }
        } else {
            if (!i(iK)) {
                return new as0(new uf9(this.a | iK, this.b, jp8.l(this.d, f(iK), obj, obj2), null), 1);
            }
            int iT = t(iK);
            uf9 uf9VarS = s(iT);
            if (i2 == 30) {
                ns3 ns3VarI0 = v62.i0(v62.n0(0, uf9VarS.d.length), 2);
                int i3 = ns3VarI0.X;
                int i4 = ns3VarI0.Y;
                int i5 = ns3VarI0.Z;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (!tt3.o0(obj, uf9VarS.d[i3])) {
                        if (i3 != i4) {
                            i3 += i5;
                        }
                    }
                    if (obj2 == uf9VarS.x(i3)) {
                        as0VarU = null;
                    } else {
                        Object[] objArr2 = uf9VarS.d;
                        Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                        objArrCopyOf2[i3 + 1] = obj2;
                        as0VarU = new as0(new uf9(0, 0, objArrCopyOf2, null), 0);
                    }
                }
                as0VarU = new as0(new uf9(0, 0, jp8.l(uf9VarS.d, 0, obj, obj2), null), 1);
                break;
            }
            as0VarU = uf9VarS.u(i, i2 + 5, obj, obj2);
        }
        return null;
    }

    public final uf9 v(int i, int i2, Object obj) {
        uf9 uf9VarV;
        int iK = 1 << jp8.k(i, i2);
        if (h(iK)) {
            int iF = f(iK);
            if (!tt3.o0(obj, this.d[iF])) {
                return this;
            }
            Object[] objArr = this.d;
            if (objArr.length != 2) {
                return new uf9(this.a ^ iK, this.b, jp8.n(iF, objArr), null);
            }
        } else {
            if (!i(iK)) {
                return this;
            }
            int iT = t(iK);
            uf9 uf9VarS = s(iT);
            if (i2 == 30) {
                ns3 ns3VarI0 = v62.i0(v62.n0(0, uf9VarS.d.length), 2);
                int i3 = ns3VarI0.X;
                int i4 = ns3VarI0.Y;
                int i5 = ns3VarI0.Z;
                if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
                    uf9VarV = uf9VarS;
                    break;
                }
                while (!tt3.o0(obj, uf9VarS.d[i3])) {
                    if (i3 == i4) {
                        uf9VarV = uf9VarS;
                        break;
                    }
                    i3 += i5;
                }
                Object[] objArr2 = uf9VarS.d;
                uf9VarV = objArr2.length == 2 ? null : new uf9(0, 0, jp8.n(i3, objArr2), null);
            } else {
                uf9VarV = uf9VarS.v(i, i2 + 5, obj);
            }
            if (uf9VarV != null) {
                return uf9VarS != uf9VarV ? w(iT, iK, uf9VarV) : this;
            }
            Object[] objArr3 = this.d;
            if (objArr3.length != 1) {
                return new uf9(this.a, this.b ^ iK, jp8.o(iT, objArr3), null);
            }
        }
        return null;
    }

    public final uf9 w(int i, int i2, uf9 uf9Var) {
        Object[] objArr = uf9Var.d;
        if (objArr.length != 2 || uf9Var.b != 0) {
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            objArrCopyOf[i] = uf9Var;
            return new uf9(this.a, this.b, objArrCopyOf, null);
        }
        if (this.d.length == 1) {
            uf9Var.a = this.b;
            return uf9Var;
        }
        int iF = f(i2);
        Object[] objArr3 = this.d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        rt.y0(i + 2, i + 1, objArr3.length, objArrCopyOf2, objArrCopyOf2);
        rt.y0(iF + 2, iF, i, objArrCopyOf2, objArrCopyOf2);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new uf9(this.a ^ i2, this.b ^ i2, objArrCopyOf2, null);
    }

    public final Object x(int i) {
        return this.d[i + 1];
    }
}
