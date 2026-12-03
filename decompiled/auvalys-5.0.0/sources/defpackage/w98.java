package defpackage;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w98 {
    public static final ww6 b = new ww6((byte) 22);
    public static volatile w98 c;
    public final File a;

    public /* synthetic */ w98(File file) {
        this.a = file;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Set a(String str) {
        Object tg7Var;
        Object obj = le2.X;
        File file = this.a;
        try {
            if (file.isFile()) {
                ArrayList arrayListZ0 = kp2.z0(file);
                ArrayList arrayList = new ArrayList();
                int size = arrayListZ0.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayListZ0.get(i);
                    i++;
                    List listR0 = rp8.r0(rp8.D0((String) obj2).toString(), new char[]{' '});
                    gj5 gj5Var = null;
                    if (listR0.size() == 2 && tt3.o0(listR0.get(0), str)) {
                        dg2 dg2Var = gj5.n0;
                        dg2Var.getClass();
                        u1 u1Var = new u1(dg2Var, (byte) 0);
                        while (true) {
                            if (!u1Var.hasNext()) {
                                break;
                            }
                            Object next = u1Var.next();
                            if (tt3.o0(((gj5) next).name(), listR0.get(1))) {
                                gj5Var = next;
                                break;
                            }
                        }
                        gj5Var = gj5Var;
                    }
                    if (gj5Var != null) {
                        arrayList.add(gj5Var);
                    }
                }
                tg7Var = i81.x1(arrayList);
            } else {
                tg7Var = obj;
            }
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (!(tg7Var instanceof tg7)) {
            obj = tg7Var;
        }
        return (Set) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized Set b(String str) {
        Object obj;
        Object objQ1;
        obj = null;
        try {
            File file = new File(this.a, str.concat(".ids"));
            if (file.exists()) {
                ArrayList arrayListZ0 = kp2.z0(file);
                ArrayList arrayList = new ArrayList();
                int size = arrayListZ0.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayListZ0.get(i);
                    i++;
                    if (!rp8.e0((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                objQ1 = i81.q1(arrayList);
            } else {
                objQ1 = null;
            }
        } finally {
            if (objQ1 instanceof tg7) {
            }
            return (Set) obj;
        }
        if (objQ1 instanceof tg7) {
            obj = objQ1;
        }
        return (Set) obj;
    }

    public synchronized void c(String str, AbstractCollection abstractCollection) {
        Object tg7Var;
        abstractCollection.getClass();
        try {
            this.a.mkdirs();
            File file = new File(this.a, str.concat(".tmp"));
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bytes = i81.Q0(abstractCollection, "\n", null, null, null, 62).getBytes(cx0.a);
                bytes.getClass();
                fileOutputStream.write(bytes);
                fileOutputStream.flush();
                fileOutputStream.getFD().sync();
                fileOutputStream.close();
                File file2 = new File(this.a, str.concat(".ids"));
                if (!file.renameTo(file2)) {
                    file2.delete();
                    file.renameTo(file2);
                }
                tg7Var = dj9.a;
            } finally {
            }
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Throwable thA = ug7.a(tg7Var);
        if (thA != null) {
            Log.w("Auvalys", "account sync: saving " + str + " failed", thA);
        }
    }
}
