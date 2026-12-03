package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mo9 {
    public static final long[] d = {128, 64, 32, 16, 8, 4, 2, 1};
    public boolean a;
    public int b;
    public final Object c;

    public mo9(c34 c34Var, s1 s1Var) {
        this.c = s1Var;
        this.a = c34Var.c;
    }

    public static long a(int i, boolean z, byte[] bArr) {
        long j = bArr[0] & 255;
        if (z) {
            j &= ~d[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }

    public h34 b() {
        h34 x34Var;
        Object obj;
        s1 s1Var = (s1) this.c;
        byte bW = s1Var.w();
        if (bW == 1) {
            return f(true);
        }
        if (bW == 0) {
            return f(false);
        }
        if (bW != 6) {
            if (bW == 8) {
                return c();
            }
            s1.r(s1Var, "Cannot read Json element because of unexpected ".concat(eh9.I0(bW)), 0, null, 6);
            throw null;
        }
        int i = this.b + 1;
        this.b = i;
        if (i == 200) {
            j44 j44Var = new j44(this, null);
            cu1 cu1Var = new cu1();
            cu1Var.X = j44Var;
            cu1Var.Y = cu1Var;
            jm1 jm1Var = st3.i;
            cu1Var.Z = jm1Var;
            while (true) {
                obj = cu1Var.Z;
                ek1 ek1Var = cu1Var.Y;
                if (ek1Var == null) {
                    break;
                }
                if (tt3.o0(jm1Var, obj)) {
                    try {
                        j44 j44Var2 = cu1Var.X;
                        eh9.U(3, j44Var2);
                        j44 j44Var3 = new j44(j44Var2.i0, ek1Var);
                        j44Var3.h0 = cu1Var;
                        Object objQ = j44Var3.q(dj9.a);
                        if (objQ != jm1.X) {
                            ek1Var.u(objQ);
                        }
                    } catch (Throwable th) {
                        ek1Var.u(new tg7(th));
                    }
                } else {
                    cu1Var.Z = jm1Var;
                    ek1Var.u(obj);
                }
            }
            x32.R(obj);
            x34Var = (h34) obj;
        } else {
            byte bH = s1Var.h((byte) 6);
            if (s1Var.w() == 4) {
                s1.r(s1Var, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (true) {
                if (!s1Var.d()) {
                    break;
                }
                String strM = this.a ? s1Var.m() : s1Var.k();
                s1Var.h((byte) 5);
                linkedHashMap.put(strM, b());
                bH = s1Var.g();
                if (bH != 4) {
                    if (bH != 7) {
                        s1.r(s1Var, "Expected end of the object or comma", 0, null, 6);
                        throw null;
                    }
                }
            }
            if (bH == 6) {
                s1Var.h((byte) 7);
            } else if (bH == 4) {
                e32.y(s1Var, "object");
                throw null;
            }
            x34Var = new x34(linkedHashMap);
        }
        this.b--;
        return x34Var;
    }

    public w24 c() {
        s1 s1Var = (s1) this.c;
        byte bG = s1Var.g();
        if (s1Var.w() == 4) {
            s1.r(s1Var, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (s1Var.d()) {
            arrayList.add(b());
            bG = s1Var.g();
            if (bG != 4) {
                boolean z = bG == 9;
                int i = s1Var.Y;
                if (!z) {
                    s1.r(s1Var, "Expected end of the array or comma", i, null, 4);
                    throw null;
                }
            }
        }
        if (bG == 8) {
            s1Var.h((byte) 9);
        } else if (bG == 4) {
            e32.y(s1Var, "array");
            throw null;
        }
        return new w24(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object d(cu1 cu1Var, t90 t90Var) {
        k44 k44Var;
        LinkedHashMap linkedHashMap;
        cu1 cu1Var2;
        byte bG;
        mo9 mo9Var;
        s1 s1Var = (s1) this.c;
        if (t90Var instanceof k44) {
            k44Var = (k44) t90Var;
            int i = k44Var.o0;
            if ((i & Integer.MIN_VALUE) != 0) {
                k44Var.o0 = i - Integer.MIN_VALUE;
            } else {
                k44Var = new k44(this, t90Var);
            }
        }
        Object obj = k44Var.m0;
        int i2 = k44Var.o0;
        int i3 = 0;
        if (i2 == 0) {
            x32.R(obj);
            byte bH = s1Var.h((byte) 6);
            if (s1Var.w() == 4) {
                s1.r(s1Var, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            linkedHashMap = new LinkedHashMap();
            cu1Var2 = cu1Var;
            bG = bH;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i4 = k44Var.l0;
            String str = k44Var.k0;
            linkedHashMap = k44Var.j0;
            mo9Var = k44Var.i0;
            cu1Var2 = k44Var.h0;
            x32.R(obj);
            linkedHashMap.put(str, (h34) obj);
            bG = ((s1) mo9Var.c).g();
            if (bG != 4) {
                if (bG != 7) {
                    s1.r((s1) mo9Var.c, "Expected end of the object or comma", 0, null, 6);
                    throw null;
                }
                s1 s1Var2 = (s1) mo9Var.c;
                if (bG != 6) {
                    s1Var2.h((byte) 7);
                } else if (bG == 4) {
                    e32.y(s1Var2, "object");
                    throw null;
                }
                return new x34(linkedHashMap);
            }
            i3 = i4;
            this = mo9Var;
        }
        s1 s1Var3 = (s1) this.c;
        if (!s1Var3.d()) {
            mo9Var = this;
            s1 s1Var22 = (s1) mo9Var.c;
            if (bG != 6) {
            }
            return new x34(linkedHashMap);
        }
        String strM = this.a ? s1Var3.m() : s1Var3.k();
        s1Var3.h((byte) 5);
        k44Var.h0 = cu1Var2;
        k44Var.i0 = this;
        k44Var.j0 = linkedHashMap;
        k44Var.k0 = strM;
        k44Var.l0 = i3;
        k44Var.o0 = 1;
        cu1Var2.getClass();
        cu1Var2.Y = k44Var;
        return jm1.X;
    }

    public long e(en2 en2Var, boolean z, boolean z2, int i) {
        int i2;
        byte[] bArr = (byte[]) this.c;
        if (!this.a) {
            if (!en2Var.i(bArr, 0, 1, z)) {
                return -1L;
            }
            int i3 = bArr[0] & 255;
            int i4 = 0;
            while (true) {
                if (i4 >= 8) {
                    i2 = -1;
                    break;
                }
                if ((d[i4] & i3) != 0) {
                    i2 = i4 + 1;
                    break;
                }
                i4++;
            }
            this.b = i2;
            if (i2 == -1) {
                qi0.p("No valid varint length mask found");
                return 0L;
            }
            this.a = true;
        }
        int i5 = this.b;
        if (i5 > i) {
            this.a = false;
            return -2L;
        }
        if (i5 != 1) {
            en2Var.readFully(bArr, 1, i5 - 1);
        }
        this.a = false;
        return a(this.b, z2, bArr);
    }

    public c44 f(boolean z) {
        s1 s1Var = (s1) this.c;
        String strM = (this.a || !z) ? s1Var.m() : s1Var.k();
        return (z || !tt3.o0(strM, "null")) ? new r34(strM, z) : u34.INSTANCE;
    }

    public mo9() {
        this.c = new byte[8];
    }
}
