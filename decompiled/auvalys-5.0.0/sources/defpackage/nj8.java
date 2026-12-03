package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.camera2.CaptureRequest;
import java.io.File;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nj8 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nj8(ek1 ek1Var, oj8 oj8Var, zc7 zc7Var) {
        super(2, ek1Var);
        this.i0 = (byte) 0;
        this.j0 = oj8Var;
        this.k0 = zc7Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((nj8) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 1:
                ((nj8) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 2:
                break;
            case 3:
                ((nj8) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 4:
                ((nj8) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                ((nj8) o(ek1Var, im1Var)).q(dj9Var);
                break;
            default:
                ((nj8) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.k0;
        switch (b) {
            case 0:
                return new nj8(ek1Var, (oj8) this.j0, (zc7) obj2);
            case 1:
                nj8 nj8Var = new nj8(obj2, ek1Var, (byte) 1);
                nj8Var.j0 = obj;
                return nj8Var;
            case 2:
                return new nj8((Bitmap) this.j0, (am8) obj2, ek1Var, (byte) 2);
            case 3:
                return new nj8((i1a) this.j0, (zq5) obj2, ek1Var, (byte) 3);
            case 4:
                nj8 nj8Var2 = new nj8(obj2, ek1Var, (byte) 4);
                nj8Var2.j0 = obj;
                return nj8Var2;
            case 5:
                return new nj8((qz8) this.j0, (Context) obj2, ek1Var, (byte) 5);
            case 6:
                nj8 nj8Var3 = new nj8(obj2, ek1Var, (byte) 6);
                nj8Var3.j0 = obj;
                return nj8Var3;
            case 7:
                return new nj8((Context) this.j0, (ArrayList) obj2, ek1Var, (byte) 7);
            default:
                return new nj8((ny7) this.j0, (nz1) obj2, ek1Var, (byte) 8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0273  */
    /* JADX WARN: Type inference failed for: r3v0, types: [ek1] */
    /* JADX WARN: Type inference failed for: r3v1 */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object[] objArr;
        int i;
        int i2;
        boolean z;
        Integer num;
        int iIntValue;
        List listS1;
        String str;
        Object tg7Var;
        int i3 = 1;
        i3 = 1;
        Integer num2 = 0;
        hm8Var = null;
        hm8 hm8Var = null;
        int i4 = 0;
        switch (this.i0) {
            case 0:
                x32.R(obj);
                oj8 oj8Var = (oj8) this.j0;
                long j = ((zc7) this.k0).X;
                ul9 ul9Var = oj8Var.i0;
                if (ul9Var == null) {
                    oj8Var.c(new m00("Camera is not active."));
                } else {
                    synchronized (oj8Var.h0) {
                        objArr = j == oj8Var.k0;
                    }
                    if (objArr != false) {
                        synchronized (oj8Var.h0) {
                            try {
                                i = oj8Var.l0;
                                i2 = oj8Var.m0;
                                z = oj8Var.n0;
                                Integer num3 = oj8Var.o0;
                                if (num3 != null || (num3 = oj8Var.p0) != null) {
                                    num2 = num3;
                                }
                                num = oj8Var.q0;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        int iD = oj8Var.d(i, z, num2);
                        int i5 = 4;
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else if (i2 != 1) {
                            iIntValue = 3;
                            if (i2 != 3) {
                                iIntValue = 4;
                            }
                        }
                        g76 g76Var = new g76(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(mj7.D0(oj8Var.X.b, iD)));
                        CaptureRequest.Key key = CaptureRequest.CONTROL_AF_MODE;
                        lp0 lp0Var = oj8Var.X.b;
                        lp0Var.getClass();
                        if (mj7.z0(lp0Var).contains(Integer.valueOf(iIntValue))) {
                            i5 = iIntValue;
                        } else if (!mj7.z0(lp0Var).contains(4)) {
                            i5 = mj7.z0(lp0Var).contains(1) ? 1 : 0;
                        }
                        g76 g76Var2 = new g76(key, Integer.valueOf(i5));
                        CaptureRequest.Key key2 = CaptureRequest.CONTROL_AWB_MODE;
                        lp0 lp0Var2 = oj8Var.X.b;
                        lp0Var2.getClass();
                        if (!mj7.A0(lp0Var2).contains(1) && !mj7.A0(lp0Var2).contains(1)) {
                            i3 = 0;
                        }
                        try {
                            pz1 pz1VarG = ul9Var.g(q65.i0(g76Var, g76Var2, new g76(key2, Integer.valueOf(i3))), tl9.Y, sl9.b);
                            synchronized (oj8Var.h0) {
                                listS1 = i81.s1(oj8Var.j0);
                            }
                            ((g24) pz1VarG).n0(new y97(listS1, oj8Var, (byte) 28));
                        } catch (Exception e) {
                            oj8Var.c(e);
                        }
                    }
                }
                return dj9.a;
            case 1:
                im1 im1Var = (im1) this.j0;
                x32.R(obj);
                px1 px1Var = w32.a;
                rr5.Y(im1Var, mw1.Z, null, new w50((bq) this.k0, num2, (byte) 6), 2);
                return dj9.a;
            case 2:
                x32.R(obj);
                Bitmap bitmap = (Bitmap) this.j0;
                int[] iArr = new int[bitmap.getHeight() * bitmap.getWidth()];
                bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                i1a i1aVar = new i1a(width, height, iArr);
                am8 am8Var = (am8) this.k0;
                am8Var.getClass();
                hm8 hm8VarK0 = rr5.k0(new File(am8Var.b, "current.mask"));
                if (hm8VarK0 != null) {
                    if (hm8VarK0.a == width && hm8VarK0.b == height) {
                        hm8Var = hm8VarK0;
                    }
                    if (hm8Var != null) {
                        i1aVar.e = hm8Var.c;
                    }
                }
                i1aVar.b(false, 0, 0, i1aVar.a, i1aVar.b);
                return i1aVar;
            case 3:
                x32.R(obj);
                i1a i1aVar2 = (i1a) this.j0;
                i1aVar2.b(((cc9) ((zq5) this.k0).getValue()) == cc9.Z, 0, 0, i1aVar2.a, i1aVar2.b);
                return dj9.a;
            case 4:
                x32.R(obj);
                try {
                    ((Socket) this.k0).close();
                } catch (Throwable unused) {
                }
                return dj9.a;
            case 5:
                x32.R(obj);
                qz8 qz8Var = (qz8) this.j0;
                if (qz8Var == null || (str = qz8Var.e) == null) {
                    return null;
                }
                Context context = (Context) this.k0;
                x33 x33Var = x33.a;
                return x33.k(context, x33.o(600, str), 600);
            case 6:
                x32.R(obj);
                try {
                    ArrayList arrayListA = ((p09) this.k0).a();
                    ArrayList arrayList = new ArrayList();
                    int size = arrayListA.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj2 = arrayListA.get(i6);
                        i6++;
                        nz8 nz8Var = ((e19) obj2).b;
                        if (nz8Var != null) {
                            arrayList.add(nz8Var);
                        }
                    }
                    if (arrayList.size() < 2) {
                        tg7Var = null;
                    } else {
                        z44 z44Var = new z44((byte) 0);
                        ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
                        int size2 = arrayList.size();
                        while (i4 < size2) {
                            Object obj3 = arrayList.get(i4);
                            i4++;
                            arrayList2.add(new lw6((nz8) obj3, z44Var));
                        }
                        tg7Var = aq8.i(arrayList2);
                    }
                } catch (Throwable th2) {
                    tg7Var = new tg7(th2);
                }
                if (tg7Var instanceof tg7) {
                    return null;
                }
                return tg7Var;
            case 7:
                x32.R(obj);
                Context context2 = (Context) this.j0;
                ArrayList arrayList3 = (ArrayList) this.k0;
                context2.getClass();
                t.A(new File(or8.c(context2), "list.json"), z09.a.c(y09.Companion.serializer(), new y09(arrayList3)));
                HashSet hashSet = new HashSet();
                int size3 = arrayList3.size();
                int i7 = 0;
                while (i7 < size3) {
                    Object obj4 = arrayList3.get(i7);
                    i7++;
                    hashSet.add(((s09) obj4).a);
                }
                File[] fileArrListFiles = or8.c(context2).listFiles();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        String name = file.getName();
                        name.getClass();
                        if (zp8.N(name, "t_", false) && ((zp8.F(name, ".json", false) || zp8.F(name, ".etag", false)) && !hashSet.contains(rp8.y0(rp8.m0(name, "t_"), '.')))) {
                            file.delete();
                        }
                    }
                }
                File fileC = or8.c(context2);
                long jCurrentTimeMillis = System.currentTimeMillis();
                File[] fileArrListFiles2 = fileC.listFiles();
                if (fileArrListFiles2 != null) {
                    for (File file2 : fileArrListFiles2) {
                        String name2 = file2.getName();
                        name2.getClass();
                        if (zp8.F(name2, ".tmp", false) && jCurrentTimeMillis - file2.lastModified() > 60000) {
                            file2.delete();
                        }
                    }
                }
                return dj9.a;
            default:
                x32.R(obj);
                ((ny7) this.j0).b(((nz1) this.k0).X);
                return dj9.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nj8(Object obj, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nj8(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = obj;
        this.k0 = obj2;
    }
}
