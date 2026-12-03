package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u10 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ Object j0;
    public final /* synthetic */ Context k0;
    public final /* synthetic */ Uri l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u10(Context context, Uri uri, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = context;
        this.l0 = uri;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws IOException {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((u10) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return ((u10) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Uri uri = this.l0;
        Context context = this.k0;
        switch (b) {
            case 0:
                u10 u10Var = new u10(context, uri, ek1Var, (byte) 0);
                u10Var.j0 = obj;
                return u10Var;
            case 1:
                u10 u10Var2 = new u10(context, uri, ek1Var, (byte) 1);
                u10Var2.j0 = obj;
                return u10Var2;
            default:
                u10 u10Var3 = new u10(context, uri, ek1Var, (byte) 2);
                u10Var3.j0 = obj;
                return u10Var3;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws IOException {
        Exception exc;
        ij ijVar;
        CancellationException cancellationException;
        File file;
        aj0 aj0Var;
        Object tg7Var;
        Object tg7Var2;
        Object tg7Var3;
        byte b = this.i0;
        Uri uri = this.l0;
        Context context = this.k0;
        int i = 0;
        File file2 = null;
        ijVar = null;
        ij ijVar2 = null;
        switch (b) {
            case 0:
                x32.R(obj);
                try {
                    File[] fileArrListFiles = context.getCacheDir().listFiles(new qn((byte) 1));
                    if (fileArrListFiles != null) {
                        for (File file3 : fileArrListFiles) {
                            file3.getClass();
                            kp2.w0(file3);
                        }
                    }
                    file = new File(context.getCacheDir(), "migrate-" + UUID.randomUUID());
                    try {
                        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream != null) {
                            try {
                                aj0 aj0VarC = az5.c(file, inputStreamOpenInputStream);
                                inputStreamOpenInputStream.close();
                                aj0Var = aj0VarC;
                            } finally {
                                try {
                                    throw th;
                                } finally {
                                }
                            }
                        } else {
                            aj0Var = null;
                        }
                        if (aj0Var == null) {
                            v10.b(context, R.string.migrate_not_old, file, null);
                        } else {
                            try {
                                SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(((File) aj0Var.Y).getPath(), null, 16);
                                sQLiteDatabaseOpenDatabase.getClass();
                                tg7Var = new ij(sQLiteDatabaseOpenDatabase);
                            } catch (Throwable th) {
                                tg7Var = new tg7(th);
                            }
                            boolean z = tg7Var instanceof tg7;
                            Object obj2 = tg7Var;
                            if (z) {
                                obj2 = null;
                            }
                            ijVar = (ij) obj2;
                            if (ijVar == null) {
                                v10.b(context, R.string.migrate_unreadable, file, null);
                            } else {
                                try {
                                    xd5 xd5Var = new xd5(ijVar);
                                    if (xd5Var.s()) {
                                        iz5 iz5VarP = xd5Var.P();
                                        if (iz5VarP.b()) {
                                            v10.b(context, R.string.migrate_nothing, file, ijVar);
                                        } else {
                                            File filesDir = context.getFilesDir();
                                            filesDir.getClass();
                                            Set setA = new w98(new File(new File(filesDir, "migrate"), "done.txt")).a((String) aj0Var.Z);
                                            dg2 dg2Var = gj5.n0;
                                            ArrayList arrayList = new ArrayList();
                                            dg2Var.getClass();
                                            u1 u1Var = new u1(dg2Var, (byte) 0);
                                            while (u1Var.hasNext()) {
                                                Object next = u1Var.next();
                                                if (iz5VarP.a((gj5) next) > 0) {
                                                    arrayList.add(next);
                                                }
                                            }
                                            e86 e86Var = v10.a;
                                            v10.b = new eq(aj0Var, ijVar);
                                            Log.i("AuvalysMove", "old backup read: schema " + xd5Var.V() + ", " + iz5VarP);
                                            ArrayList arrayList2 = new ArrayList();
                                            int size = arrayList.size();
                                            int i2 = 0;
                                            while (i2 < size) {
                                                Object obj3 = arrayList.get(i2);
                                                i2++;
                                                if (!setA.contains((gj5) obj3)) {
                                                    arrayList2.add(obj3);
                                                }
                                            }
                                            Set setX1 = i81.x1(arrayList2);
                                            ArrayList arrayList3 = new ArrayList();
                                            int size2 = arrayList.size();
                                            while (i < size2) {
                                                Object obj4 = arrayList.get(i);
                                                i++;
                                                if (setA.contains((gj5) obj4)) {
                                                    arrayList3.add(obj4);
                                                }
                                            }
                                            v10.e(new r10(iz5VarP, setX1, i81.x1(arrayList3)));
                                        }
                                    } else {
                                        v10.b(context, R.string.migrate_not_old, file, ijVar);
                                    }
                                } catch (CancellationException e) {
                                    cancellationException = e;
                                    ijVar2 = ijVar;
                                    if (ijVar2 != null) {
                                        try {
                                            ijVar2.a.close();
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    if (file != null) {
                                        kp2.w0(file);
                                    }
                                    e86 e86Var2 = v10.a;
                                    v10.e(p10.a);
                                    throw cancellationException;
                                } catch (Exception e2) {
                                    e = e2;
                                    file2 = file;
                                    exc = e;
                                    Log.w("AuvalysMove", "reading the old backup failed", exc);
                                    v10.b(context, R.string.migrate_unreadable, file2, ijVar);
                                    return dj9.a;
                                }
                            }
                        }
                    } catch (CancellationException e3) {
                        cancellationException = e3;
                    } catch (Exception e4) {
                        e = e4;
                        ijVar = null;
                    }
                } catch (CancellationException e5) {
                    cancellationException = e5;
                    file = null;
                } catch (Exception e6) {
                    exc = e6;
                    ijVar = null;
                }
                return dj9.a;
            case 1:
                x32.R(obj);
                try {
                    InputStream inputStreamOpenInputStream2 = context.getContentResolver().openInputStream(uri);
                    if (inputStreamOpenInputStream2 != null) {
                        try {
                            tg7Var2 = az5.b(inputStreamOpenInputStream2);
                            inputStreamOpenInputStream2.close();
                        } finally {
                        }
                    } else {
                        tg7Var2 = null;
                    }
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                if (tg7Var2 instanceof tg7) {
                    return null;
                }
                return tg7Var2;
            default:
                x32.R(obj);
                try {
                    Cursor cursorQuery = context.getContentResolver().query(this.l0, new String[]{"_display_name"}, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            Object string = cursorQuery.moveToFirst() ? cursorQuery.getString(0) : null;
                            cursorQuery.close();
                            tg7Var3 = string;
                        } finally {
                        }
                    } else {
                        tg7Var3 = null;
                    }
                } catch (Throwable th3) {
                    tg7Var3 = new tg7(th3);
                }
                boolean z2 = tg7Var3 instanceof tg7;
                Object obj5 = tg7Var3;
                if (z2) {
                    obj5 = null;
                }
                String str = (String) obj5;
                InputStream inputStreamOpenInputStream3 = context.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream3 != null) {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[8192];
                        do {
                            int i3 = inputStreamOpenInputStream3.read(bArr);
                            if (i3 >= 0) {
                                byteArrayOutputStream.write(bArr, 0, i3);
                            } else {
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                inputStreamOpenInputStream3.close();
                                if (byteArray != null) {
                                    return new g76(str, new String(byteArray, cx0.a));
                                }
                            }
                        } while (byteArrayOutputStream.size() <= 262144);
                        throw new IOException("too large");
                    } finally {
                    }
                }
                ju1.q("no stream");
                return null;
        }
    }
}
