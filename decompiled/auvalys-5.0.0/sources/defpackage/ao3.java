package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Handler;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ao3 extends vt8 implements v13 {
    public int i0;
    public int j0;
    public List k0;
    public byte l0;
    public final /* synthetic */ sn3 m0;
    public final /* synthetic */ bq n0;
    public final /* synthetic */ Context o0;
    public final /* synthetic */ pm6 p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao3(sn3 sn3Var, bq bqVar, Context context, pm6 pm6Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = sn3Var;
        this.n0 = bqVar;
        this.o0 = context;
        this.p0 = pm6Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((ao3) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new ao3(this.m0, this.n0, this.o0, this.p0, ek1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0148 A[Catch: all -> 0x002b, Exception -> 0x002e, CancellationException -> 0x0031, TryCatch #3 {CancellationException -> 0x0031, Exception -> 0x002e, blocks: (B:9:0x0026, B:94:0x01be, B:20:0x003c, B:81:0x0164, B:23:0x0048, B:76:0x013f, B:78:0x0148, B:82:0x0182, B:84:0x018b, B:85:0x0196, B:87:0x019c, B:89:0x01a7, B:90:0x01ab, B:97:0x01dd, B:98:0x01e2, B:26:0x0052, B:35:0x0076, B:37:0x008f, B:39:0x00a0, B:41:0x00a6, B:54:0x00ca, B:56:0x00d0, B:61:0x00e1, B:64:0x00eb, B:66:0x00f8, B:67:0x00fb, B:69:0x0114, B:71:0x0125, B:72:0x0129, B:44:0x00ae, B:45:0x00b3, B:47:0x00b9, B:49:0x00c1, B:52:0x00c6, B:53:0x00c9, B:29:0x005c, B:32:0x0063), top: B:106:0x0018, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0182 A[Catch: all -> 0x002b, Exception -> 0x002e, CancellationException -> 0x0031, TryCatch #3 {CancellationException -> 0x0031, Exception -> 0x002e, blocks: (B:9:0x0026, B:94:0x01be, B:20:0x003c, B:81:0x0164, B:23:0x0048, B:76:0x013f, B:78:0x0148, B:82:0x0182, B:84:0x018b, B:85:0x0196, B:87:0x019c, B:89:0x01a7, B:90:0x01ab, B:97:0x01dd, B:98:0x01e2, B:26:0x0052, B:35:0x0076, B:37:0x008f, B:39:0x00a0, B:41:0x00a6, B:54:0x00ca, B:56:0x00d0, B:61:0x00e1, B:64:0x00eb, B:66:0x00f8, B:67:0x00fb, B:69:0x0114, B:71:0x0125, B:72:0x0129, B:44:0x00ae, B:45:0x00b3, B:47:0x00b9, B:49:0x00c1, B:52:0x00c6, B:53:0x00c9, B:29:0x005c, B:32:0x0063), top: B:106:0x0018, outer: #2 }] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        int size;
        Object objB;
        int i;
        Object objT0;
        int i2;
        int i3;
        pm6 pm6Var;
        List list;
        int i4;
        Object objA;
        sn3 sn3Var = this.m0;
        List list2 = sn3Var.b;
        byte b = this.l0;
        dj9 dj9Var = dj9.a;
        Context context = this.o0;
        bq bqVar = this.n0;
        un3 un3Var = un3.a;
        jm1 jm1Var = jm1.X;
        try {
            try {
                if (b == 0) {
                    x32.R(obj);
                    size = list2.size();
                    if (size < 1) {
                        size = 1;
                    }
                    nn3 nn3Var = nn3.a;
                    zn3 zn3Var = new zn3(size, (byte) 0);
                    this.i0 = size;
                    this.l0 = (byte) 1;
                    objB = nn3Var.b(bqVar, list2, zn3Var, this);
                    if (objB == jm1Var) {
                    }
                    return jm1Var;
                }
                if (b != 1) {
                    if (b != 2) {
                        if (b == 3) {
                            int i5 = this.j0;
                            x32.R(obj);
                            i3 = i5;
                            objA = obj;
                            int iIntValue = ((Number) objA).intValue();
                            Handler handler = io5.a;
                            io5.a(context, R.string.backup_import_result, new Object[]{new Integer(iIntValue), new Integer(i3)}, true);
                            bo3.b(un3Var);
                            return dj9Var;
                        }
                        if (b != 4) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i4 = this.j0;
                        list = this.k0;
                        x32.R(obj);
                        Handler handler2 = io5.a;
                        io5.a(context, R.string.backup_import_liked_result, new Object[]{new Integer(list.size()), new Integer(i4)}, true);
                        bo3.b(un3Var);
                        return dj9Var;
                    }
                    int i6 = this.j0;
                    i2 = this.i0;
                    x32.R(obj);
                    i3 = i6;
                    objT0 = obj;
                    List list3 = (List) objT0;
                    pm6Var = this.p0;
                    if (!(pm6Var instanceof mm6)) {
                        il6 il6Var = il6.a;
                        bq bqVar2 = this.n0;
                        String str = ((mm6) pm6Var).a;
                        this.k0 = null;
                        this.i0 = i2;
                        this.j0 = i3;
                        this.l0 = (byte) 3;
                        objA = il6Var.a(bqVar2, str, list3, true, this);
                        if (objA == jm1Var) {
                        }
                        int iIntValue2 = ((Number) objA).intValue();
                        Handler handler3 = io5.a;
                        io5.a(context, R.string.backup_import_result, new Object[]{new Integer(iIntValue2), new Integer(i3)}, true);
                        bo3.b(un3Var);
                        return dj9Var;
                    }
                    if (!pm6Var.equals(nm6.a)) {
                        throw new id1();
                    }
                    s57 s57Var = s57.C0;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list3) {
                        if (((xb8) obj2).k == null) {
                            arrayList.add(obj2);
                        }
                    }
                    this.k0 = list3;
                    this.i0 = i2;
                    this.j0 = i3;
                    this.l0 = (byte) 4;
                    if (s57Var.N(bqVar, arrayList, true, this) != jm1Var) {
                        list = list3;
                        i4 = i3;
                        Handler handler22 = io5.a;
                        io5.a(context, R.string.backup_import_liked_result, new Object[]{new Integer(list.size()), new Integer(i4)}, true);
                        bo3.b(un3Var);
                        return dj9Var;
                    }
                    return jm1Var;
                }
                int i7 = this.i0;
                x32.R(obj);
                size = i7;
                objB = obj;
                List list4 = (List) objB;
                ArrayList arrayListH0 = i81.H0(list4);
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                int size2 = arrayListH0.size();
                int i8 = 0;
                while (i8 < size2) {
                    Object obj3 = arrayListH0.get(i8);
                    i8++;
                    if (hashSet.add(((oc9) obj3).a)) {
                        arrayList2.add(obj3);
                    }
                }
                if (list4.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it = list4.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        if (((oc9) it.next()) == null && (i = i + 1) < 0) {
                            r55.k0();
                            throw null;
                        }
                    }
                }
                if (arrayList2.isEmpty()) {
                    Handler handler4 = io5.a;
                    io5.a(context, sn3Var.a == rn3.Y ? R.string.backup_m3u_invalid : R.string.backup_import_none_found, new Object[0], true);
                    bo3.b(un3Var);
                    return dj9Var;
                }
                this.i0 = size;
                this.j0 = i;
                this.l0 = (byte) 2;
                if (arrayList2.isEmpty()) {
                    objT0 = ge2.X;
                } else {
                    vb8 vb8VarA = bqVar.a().A();
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList3 = new ArrayList();
                    int size3 = arrayList2.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj4 = arrayList2.get(i9);
                        i9++;
                        if (hashSet2.add(((oc9) obj4).a)) {
                            arrayList3.add(obj4);
                        }
                    }
                    objT0 = mj7.T0(bqVar.a(), new sv(arrayList3, vb8VarA, null, (byte) 5), this);
                }
                if (objT0 == jm1Var) {
                    return jm1Var;
                }
                i2 = size;
                i3 = i;
                List list32 = (List) objT0;
                pm6Var = this.p0;
                if (!(pm6Var instanceof mm6)) {
                }
                return jm1Var;
            } catch (CancellationException e) {
                Handler handler5 = io5.a;
                io5.a(context, R.string.backup_import_cancelled, new Object[0], false);
                throw e;
            } catch (Exception e2) {
                Log.w("AuvalysImport", "import failed", e2);
                Handler handler6 = io5.a;
                io5.a(context, R.string.backup_import_failed, new Object[0], false);
                bo3.b(un3Var);
                return dj9Var;
            }
        } catch (Throwable th) {
            bo3.b(un3Var);
            throw th;
        }
    }
}
