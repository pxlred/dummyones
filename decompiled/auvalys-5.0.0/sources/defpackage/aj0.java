package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class aj0 implements bj0, jr8, sj5, xo9 {
    public static final String[] i0 = {"id", "key", "metadata"};
    public static final byte[] j0 = new byte[0];
    public Object X;
    public Object Y;
    public Object Z;
    public Object h0;

    /* JADX WARN: Multi-variable type inference failed */
    public aj0(Context context, byte b) {
        cj4 cj4Var;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (b) {
            case 18:
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                fu6 fu6Var = zu6.b;
                v44 v44Var = zu6.a[0];
                fu6Var.getClass();
                v44Var.getClass();
                cj4 cj4Var2 = fu6Var.d;
                if (cj4Var2 == null) {
                    synchronized (fu6Var.c) {
                        try {
                            if (fu6Var.d == null) {
                                Context applicationContext2 = applicationContext.getApplicationContext();
                                h13 h13Var = fu6Var.a;
                                applicationContext2.getClass();
                                List list = (List) h13Var.b(applicationContext2);
                                im1 im1Var = fu6Var.b;
                                l lVar = new l(applicationContext2, fu6Var);
                                list.getClass();
                                fu6Var.d = new cj4(new cj4(new xs1(new vo2(new vy5(lVar, (byte) 11)), r55.Y(new kh1((Object) list, (ek1) (objArr2 == true ? 1 : 0), (byte) 7)), new r24((byte) 15), im1Var)));
                            }
                            cj4Var = fu6Var.d;
                            cj4Var.getClass();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    cj4Var2 = cj4Var;
                }
                this.X = cj4Var2;
                tr8 tr8VarA = ur8.a();
                px1 px1Var = w32.a;
                ck1 ck1VarH = r55.h(bi1.I(tr8VarA, mw1.Z));
                this.Y = ck1VarH;
                y67 y67VarP0 = s22.p0(((is1) cj4Var2.X).j(), ck1VarH, w28.a, null);
                this.Z = y67VarP0;
                this.h0 = n62.N(y67VarP0.X.getValue());
                rr5.Y(r55.h(bi1.I(ur8.a(), q55.a.j0)), null, null, new or(this, objArr == true ? 1 : 0, (byte) 2), 3);
                return;
            default:
                this.X = context != null ? context.getApplicationContext() : null;
                this.Z = t.a1;
                if (context == null) {
                    this.h0 = xy.f;
                    return;
                }
                return;
        }
    }

    public static void O(aj0 aj0Var, tt5 tt5Var) {
        aj0Var.getClass();
        tt5Var.getClass();
        if (((LinkedHashSet) aj0Var.Z).add(tt5Var)) {
            wt5 wt5Var = (wt5) aj0Var.Y;
            if (tt5Var.c != null) {
                ju1.o("Handler '", tt5Var, "' is already registered with a dispatcher");
                return;
            }
            wt5Var.e.addFirst(tt5Var);
            tt5Var.c = aj0Var;
            wt5Var.b();
        }
    }

    public static /* synthetic */ Object e1(aj0 aj0Var, String str, String str2, String str3, ek1 ek1Var, int i) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return aj0Var.d1(str, str2, str3, ek1Var);
    }

    @Override // defpackage.uo9
    public wo A(long j, wo woVar, wo woVar2, wo woVar3) {
        wo woVarC = (wo) this.Y;
        if (woVarC == null) {
            woVarC = woVar.c();
            this.Y = woVarC;
        }
        int iB = woVarC.b();
        int i = 0;
        while (true) {
            wo woVar4 = (wo) this.Y;
            if (i >= iB) {
                if (woVar4 != null) {
                    return woVar4;
                }
                tt3.N0("valueVector");
                throw null;
            }
            if (woVar4 == null) {
                tt3.N0("valueVector");
                throw null;
            }
            long j2 = j;
            woVar4.e(((xo) this.X).get(i).e(woVar.a(i), woVar2.a(i), woVar3.a(i), j2), i);
            i++;
            j = j2;
        }
    }

    public boolean A0() {
        ArrayList arrayList = (ArrayList) this.X;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ae9 ae9Var = (ae9) arrayList.get(i2);
                    if (ae9Var.b == ae9Var.a.size()) {
                    }
                }
                return true;
            }
            if (((ae9) arrayList.get(i)).b == -1) {
                break;
            }
            i++;
        }
        return false;
    }

    public void A1() {
        synchronized (this) {
            ((AtomicInteger) this.Y).decrementAndGet();
            if (((AtomicInteger) this.Y).get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
        }
    }

    @Override // defpackage.bj0
    public void B(HashMap map, SparseArray sparseArray) throws e71 {
        zi8 zi8Var = (zi8) this.X;
        w02.L(((SparseArray) this.Y).size() == 0);
        try {
            SQLiteDatabase readableDatabase = zi8Var.getReadableDatabase();
            String str = (String) this.Z;
            str.getClass();
            if (op9.a(readableDatabase, 1, str) != 1) {
                SQLiteDatabase writableDatabase = zi8Var.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    F0(writableDatabase);
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            SQLiteDatabase readableDatabase2 = zi8Var.getReadableDatabase();
            String str2 = (String) this.h0;
            str2.getClass();
            Cursor cursorQuery = readableDatabase2.query(str2, i0, null, null, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    int i = cursorQuery.getInt(0);
                    String string = cursorQuery.getString(1);
                    string.getClass();
                    map.put(string, new zi0(i, string, w30.m(new DataInputStream(new ByteArrayInputStream(cursorQuery.getBlob(2))))));
                    sparseArray.put(i, string);
                } finally {
                }
            }
            cursorQuery.close();
        } catch (SQLiteException e) {
            map.clear();
            sparseArray.clear();
            throw new e71(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object B0(g5a g5aVar, fk1 fk1Var) {
        m3a m3aVar;
        if (fk1Var instanceof m3a) {
            m3aVar = (m3a) fk1Var;
            int i = m3aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                m3aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                m3aVar = new m3a(this, fk1Var);
            }
        }
        m3a m3aVar2 = m3aVar;
        Object objB = m3aVar2.h0;
        int i2 = m3aVar2.j0;
        if (i2 == 0) {
            x32.R(objB);
            wq3 wq3Var = (wq3) this.X;
            v21 v21Var = (v21) this.Z;
            xu9 xu9Var = new xu9((byte) 27);
            m3aVar2.j0 = 1;
            objB = wq3.b(wq3Var, v21Var, "browse", null, false, g5aVar, xu9Var, m3aVar2, 12);
            jm1 jm1Var = jm1.X;
            if (objB == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objB);
        }
        h34 h34Var = (h34) objB;
        h34Var.getClass();
        h34 h34VarA = c76.a(h34Var);
        return new gb3(c76.b(h34VarA), bi1.x(ym8.f(h34VarA, "contents")));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object B1(h13 h13Var, fk1 fk1Var) {
        yu6 yu6Var;
        if (fk1Var instanceof yu6) {
            yu6Var = (yu6) fk1Var;
            int i = yu6Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                yu6Var.j0 = i - Integer.MIN_VALUE;
            } else {
                yu6Var = new yu6(this, fk1Var);
            }
        }
        Object obj = yu6Var.h0;
        int i2 = yu6Var.j0;
        ek1 ek1Var = null;
        byte b = 1;
        if (i2 == 0) {
            x32.R(obj);
            cj4 cj4Var = (cj4) this.X;
            bm0 bm0Var = new bm0(2, h13Var, st3.class, "suspendConversion0", "suspendConversion0(Lkotlin/jvm/functions/Function1;Landroidx/datastore/preferences/core/MutablePreferences;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 5);
            yu6Var.j0 = 1;
            Object objT = cj4Var.t(new eu6(bm0Var, ek1Var, b), yu6Var);
            jm1 jm1Var = jm1.X;
            if (objT == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }

    @Override // defpackage.sj5
    public Object C(ArrayList arrayList, vt8 vt8Var) {
        return ((sj5) this.Y).C(arrayList, vt8Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object C0(String str, g5a g5aVar, fk1 fk1Var) {
        n3a n3aVar;
        if (fk1Var instanceof n3a) {
            n3aVar = (n3a) fk1Var;
            int i = n3aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                n3aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                n3aVar = new n3a(this, fk1Var);
            }
        }
        n3a n3aVar2 = n3aVar;
        Object objB = n3aVar2.h0;
        int i2 = n3aVar2.j0;
        if (i2 == 0) {
            x32.R(objB);
            wq3 wq3Var = (wq3) this.X;
            v21 v21Var = (v21) this.Z;
            Map mapI0 = q65.i0(new g76("continuation", str), new g76("ctoken", str), new g76("type", "next"));
            n3aVar2.j0 = 1;
            objB = wq3.b(wq3Var, v21Var, "browse", mapI0, false, g5aVar, null, n3aVar2, 40);
            jm1 jm1Var = jm1.X;
            if (objB == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objB);
        }
        h34 h34Var = (h34) objB;
        h34Var.getClass();
        h34 h34VarF = ym8.f(h34Var, "continuationContents", "sectionListContinuation");
        return new gb3(c76.b(h34VarF), bi1.x(ym8.f(h34VarF, "contents")));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable C1(String str, int i, fk1 fk1Var) {
        r4a r4aVar;
        Object next;
        sq9 next2;
        if (fk1Var instanceof r4a) {
            r4aVar = (r4a) fk1Var;
            int i2 = r4aVar.k0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                r4aVar.k0 = i2 - Integer.MIN_VALUE;
            } else {
                r4aVar = new r4a(this, fk1Var);
            }
        }
        Object objT = r4aVar.i0;
        int i3 = r4aVar.k0;
        if (i3 == 0) {
            x32.R(objT);
            xi xiVar = (xi) this.h0;
            r4aVar.h0 = i;
            r4aVar.k0 = 1;
            objT = xiVar.t(str, r4aVar);
            jm1 jm1Var = jm1.X;
            if (objT == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = r4aVar.h0;
            x32.R(objT);
        }
        co8 co8Var = (co8) objT;
        co8Var.getClass();
        List list = co8Var.k;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int i4 = ((sq9) obj).d;
            if (1 <= i4 && i4 <= i) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int i5 = ((sq9) next).d;
                do {
                    Object next3 = it.next();
                    int i6 = ((sq9) next3).d;
                    if (i5 < i6) {
                        next = next3;
                        i5 = i6;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        sq9 sq9Var = (sq9) next;
        if (sq9Var == null) {
            Iterator it2 = list.iterator();
            if (it2.hasNext()) {
                next2 = it2.next();
                if (it2.hasNext()) {
                    int i7 = ((sq9) next2).d;
                    do {
                        Object next4 = it2.next();
                        int i8 = ((sq9) next4).d;
                        next2 = next2;
                        if (i7 > i8) {
                            next2 = next4;
                            i7 = i8;
                        }
                    } while (it2.hasNext());
                }
            } else {
                next2 = 0;
            }
            sq9Var = next2;
        }
        if (sq9Var == null) {
            return null;
        }
        return new g76(sq9Var, co8Var.i);
    }

    @Override // defpackage.sj5
    public Object D(h13 h13Var, fk1 fk1Var) {
        return ((sj5) this.Y).D(h13Var, fk1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object D0(kj4 kj4Var, fk1 fk1Var) {
        o3a o3aVar;
        kj4 kj4VarK;
        if (fk1Var instanceof o3a) {
            o3aVar = (o3a) fk1Var;
            int i = o3aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                o3aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                o3aVar = new o3a(this, fk1Var);
            }
        }
        o3a o3aVar2 = o3aVar;
        Object objB = o3aVar2.h0;
        jm1 jm1Var = jm1.X;
        int i2 = o3aVar2.j0;
        if (i2 == 0) {
            x32.R(objB);
            wq3 wq3Var = (wq3) this.X;
            v21 v21Var = (v21) this.Z;
            boolean z = wq3Var.i;
            mq9 mq9Var = new mq9(kj4Var, (byte) 6);
            o3aVar2.j0 = 1;
            objB = wq3.b(wq3Var, v21Var, "browse", null, z, null, mq9Var, o3aVar2, 20);
            if (objB == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objB);
        }
        h34 h34Var = (h34) objB;
        List list = c76.a;
        h34Var.getClass();
        h34 h34VarA = c76.a(h34Var);
        List listR = ym8.r(ym8.f(h34VarA, "header", "chipCloudRenderer", "chips"));
        ArrayList arrayList = new ArrayList();
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            h34 h34VarF = ym8.f((h34) it.next(), "chipCloudChipRenderer");
            String strY = ym8.y(ym8.f(h34VarF, "text"));
            ny0 ny0Var = (strY == null || (kj4VarK = c14.k(ym8.f(h34VarF, "navigationEndpoint"))) == null) ? null : new ny0(strY, kj4VarK);
            if (ny0Var != null) {
                arrayList.add(ny0Var);
            }
        }
        List listR2 = ym8.r(ym8.f(h34VarA, "contents"));
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listR2.iterator();
        while (it2.hasNext()) {
            m38 m38VarF = c76.f((h34) it2.next());
            if (m38VarF != null) {
                arrayList2.add(m38VarF);
            }
        }
        return new de3(c76.b(h34VarA), arrayList2, arrayList);
    }

    @Override // defpackage.jr8
    public void E(byte[] bArr, int i, int i2, ir8 ir8Var, ui1 ui1Var) {
        kq1 kq1Var;
        int i3;
        int i4;
        int iA;
        int i5;
        int i6;
        int iD;
        oc6 oc6Var = (oc6) this.Z;
        int[] iArr = oc6Var.b;
        i86 i86Var = oc6Var.a;
        i86 i86Var2 = (i86) this.Y;
        i86 i86Var3 = (i86) this.X;
        i86Var3.L(i + i2, bArr);
        i86Var3.N(i);
        Inflater inflater = (Inflater) this.h0;
        if (inflater == null) {
            inflater = new Inflater();
            this.h0 = inflater;
        }
        if (ao9.J(i86Var3, i86Var2, inflater)) {
            i86Var3.L(i86Var2.c, i86Var2.a);
        }
        int i7 = 0;
        oc6Var.d = 0;
        oc6Var.e = 0;
        oc6Var.f = 0;
        oc6Var.g = 0;
        oc6Var.h = 0;
        oc6Var.i = 0;
        i86Var.K(0);
        oc6Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (i86Var3.a() >= 3) {
            int i8 = i86Var3.c;
            int iA2 = i86Var3.A();
            int iH = i86Var3.H();
            int i9 = i86Var3.b + iH;
            if (i9 > i8) {
                i86Var3.N(i8);
                i3 = i7;
                kq1Var = null;
            } else {
                char c = 128;
                if (iA2 != 128) {
                    switch (iA2) {
                        case 20:
                            if (iH % 5 == 2) {
                                i86Var3.O(2);
                                Arrays.fill(iArr, i7);
                                int i10 = iH / 5;
                                int i11 = i7;
                                while (i11 < i10) {
                                    int iA3 = i86Var3.A();
                                    char c2 = c;
                                    double dA = i86Var3.A();
                                    double dA2 = i86Var3.A() - 128;
                                    double dA3 = i86Var3.A() - 128;
                                    iArr[iA3] = ao9.h((int) ((dA3 * 1.772d) + dA), 0, 255) | (i86Var3.A() << 24) | (ao9.h((int) ((1.402d * dA2) + dA), 0, 255) << 16) | (ao9.h((int) ((dA - (0.34414d * dA3)) - (dA2 * 0.71414d)), 0, 255) << 8);
                                    i11++;
                                    c = c2;
                                    oc6Var = oc6Var;
                                }
                                oc6Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (iH >= 4) {
                                i86Var3.O(3);
                                int i12 = iH - 4;
                                if (((128 & i86Var3.A()) != 0 ? 1 : i7) == 0) {
                                    i5 = i86Var.b;
                                    i6 = i86Var.c;
                                    if (i5 < i6 && i12 > 0) {
                                        int iMin = Math.min(i12, i6 - i5);
                                        i86Var3.k(i86Var.a, i5, iMin);
                                        i86Var.N(i5 + iMin);
                                        break;
                                    }
                                } else if (i12 >= 7 && (iD = i86Var3.D()) >= 4) {
                                    oc6Var.h = i86Var3.H();
                                    oc6Var.i = i86Var3.H();
                                    i86Var.K(iD - 4);
                                    i12 = iH - 11;
                                    i5 = i86Var.b;
                                    i6 = i86Var.c;
                                    if (i5 < i6) {
                                        int iMin2 = Math.min(i12, i6 - i5);
                                        i86Var3.k(i86Var.a, i5, iMin2);
                                        i86Var.N(i5 + iMin2);
                                    }
                                }
                            }
                            break;
                        case 22:
                            if (iH >= 19) {
                                oc6Var.d = i86Var3.H();
                                oc6Var.e = i86Var3.H();
                                i86Var3.O(11);
                                oc6Var.f = i86Var3.H();
                                oc6Var.g = i86Var3.H();
                                break;
                            }
                            break;
                    }
                    kq1Var = null;
                    i3 = 0;
                } else {
                    if (oc6Var.d == 0 || oc6Var.e == 0 || oc6Var.h == 0 || oc6Var.i == 0 || (i4 = i86Var.c) == 0 || i86Var.b != i4 || !oc6Var.c) {
                        kq1Var = null;
                    } else {
                        i86Var.N(0);
                        int i13 = oc6Var.h * oc6Var.i;
                        int[] iArr2 = new int[i13];
                        int i14 = 0;
                        while (i14 < i13) {
                            int iA4 = i86Var.A();
                            if (iA4 != 0) {
                                iA = i14 + 1;
                                iArr2[i14] = iArr[iA4];
                            } else {
                                int iA5 = i86Var.A();
                                if (iA5 != 0) {
                                    iA = ((iA5 & 64) == 0 ? iA5 & 63 : ((iA5 & 63) << 8) | i86Var.A()) + i14;
                                    Arrays.fill(iArr2, i14, iA, (iA5 & 128) == 0 ? iArr[0] : iArr[i86Var.A()]);
                                }
                            }
                            i14 = iA;
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr2, oc6Var.h, oc6Var.i, Bitmap.Config.ARGB_8888);
                        float f = oc6Var.f;
                        float f2 = oc6Var.d;
                        float f3 = f / f2;
                        float f4 = oc6Var.g;
                        float f5 = oc6Var.e;
                        kq1Var = new kq1(null, null, null, bitmapCreateBitmap, f4 / f5, 0, 0, f3, 0, Integer.MIN_VALUE, -3.4028235E38f, oc6Var.h / f2, oc6Var.i / f5, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                    }
                    i3 = 0;
                    oc6Var.d = 0;
                    oc6Var.e = 0;
                    oc6Var.f = 0;
                    oc6Var.g = 0;
                    oc6Var.h = 0;
                    oc6Var.i = 0;
                    i86Var.K(0);
                    oc6Var.c = false;
                }
                i86Var3.N(i9);
            }
            if (kq1Var != null) {
                arrayList.add(kq1Var);
            }
            i7 = i3;
        }
        ui1Var.accept(new nq1(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object E0(String str, fk1 fk1Var) {
        p3a p3aVar;
        if (fk1Var instanceof p3a) {
            p3aVar = (p3a) fk1Var;
            int i = p3aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                p3aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                p3aVar = new p3a(this, fk1Var);
            }
        }
        p3a p3aVar2 = p3aVar;
        Object objB = p3aVar2.h0;
        jm1 jm1Var = jm1.X;
        int i2 = p3aVar2.j0;
        if (i2 == 0) {
            x32.R(objB);
            wq3 wq3Var = (wq3) this.X;
            v21 v21Var = (v21) this.Z;
            Map mapI0 = q65.i0(new g76("continuation", str), new g76("ctoken", str), new g76("type", "next"));
            boolean z = ((wq3) this.X).i;
            p3aVar2.j0 = 1;
            objB = wq3.b(wq3Var, v21Var, "browse", mapI0, z, null, null, p3aVar2, 48);
            if (objB == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objB);
        }
        h34 h34Var = (h34) objB;
        List list = c76.a;
        h34Var.getClass();
        h34 h34VarF = ym8.f(h34Var, "continuationContents", "sectionListContinuation");
        List listR = ym8.r(ym8.f(h34VarF, "contents"));
        ArrayList arrayList = new ArrayList();
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            m38 m38VarF = c76.f((h34) it.next());
            if (m38VarF != null) {
                arrayList.add(m38VarF);
            }
        }
        return new de3(c76.b(h34VarF), arrayList, ge2.X);
    }

    @Override // defpackage.bj0
    public void F() throws e71 {
        zi8 zi8Var = (zi8) this.X;
        String str = (String) this.Z;
        str.getClass();
        try {
            String strConcat = "ExoPlayerCacheIndex".concat(str);
            SQLiteDatabase writableDatabase = zi8Var.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                int i = op9.a;
                try {
                    String str2 = ao9.a;
                    if (DatabaseUtils.queryNumEntries(writableDatabase, "sqlite_master", "tbl_name = ?", new String[]{"ExoPlayerVersions"}) > 0) {
                        writableDatabase.delete("ExoPlayerVersions", "feature = ? AND instance_uid = ?", new String[]{Integer.toString(1), str});
                    }
                    writableDatabase.execSQL("DROP TABLE IF EXISTS ".concat(strConcat));
                    writableDatabase.setTransactionSuccessful();
                } catch (SQLException e) {
                    throw new e71(e);
                }
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e2) {
            throw new e71(e2);
        }
    }

    public void F0(SQLiteDatabase sQLiteDatabase) throws SQLException {
        String str = (String) this.Z;
        str.getClass();
        op9.b(sQLiteDatabase, 1, str);
        String str2 = (String) this.h0;
        str2.getClass();
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS ".concat(str2));
        sQLiteDatabase.execSQL("CREATE TABLE " + ((String) this.h0) + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
    }

    @Override // defpackage.sj5
    public Object G(ArrayList arrayList, vt8 vt8Var) {
        return ((sj5) this.Y).G(arrayList, vt8Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object G0(ArrayList arrayList, fk1 fk1Var) {
        ej7 ej7Var;
        Iterator it;
        Object obj;
        Object obj2;
        if (fk1Var instanceof ej7) {
            ej7Var = (ej7) fk1Var;
            int i = ej7Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ej7Var.k0 = i - Integer.MIN_VALUE;
            } else {
                ej7Var = new ej7(this, fk1Var);
            }
        }
        Object obj3 = ej7Var.i0;
        int i2 = ej7Var.k0;
        if (i2 == 0) {
            x32.R(obj3);
            it = i81.C0(arrayList, 500).iterator();
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = ej7Var.h0;
            x32.R(obj3);
        }
        do {
            boolean zHasNext = it.hasNext();
            obj = dj9.a;
            if (!zHasNext) {
                return obj;
            }
            List list = (List) it.next();
            g51 g51Var = (g51) this.Z;
            ej7Var.h0 = it;
            ej7Var.k0 = 1;
            Object objV = sd0.V(ej7Var, new f51(g51Var, list, (byte) 0), g51Var.a, false, true);
            obj2 = jm1.X;
            if (objV == obj2) {
                obj = objV;
            }
        } while (obj != obj2);
        return obj2;
    }

    @Override // defpackage.uo9
    public wo H(wo woVar, wo woVar2, wo woVar3) {
        wo woVarC = (wo) this.h0;
        if (woVarC == null) {
            woVarC = woVar3.c();
            this.h0 = woVarC;
        }
        int iB = woVarC.b();
        int i = 0;
        while (true) {
            wo woVar4 = (wo) this.h0;
            if (i >= iB) {
                if (woVar4 != null) {
                    return woVar4;
                }
                tt3.N0("endVelocityVector");
                throw null;
            }
            if (woVar4 == null) {
                tt3.N0("endVelocityVector");
                throw null;
            }
            woVar4.e(((xo) this.X).get(i).d(woVar.a(i), woVar2.a(i), woVar3.a(i)), i);
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object H0(ArrayList arrayList, fk1 fk1Var) {
        fj7 fj7Var;
        Iterator it;
        Object obj;
        Object obj2;
        if (fk1Var instanceof fj7) {
            fj7Var = (fj7) fk1Var;
            int i = fj7Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                fj7Var.k0 = i - Integer.MIN_VALUE;
            } else {
                fj7Var = new fj7(this, fk1Var);
            }
        }
        Object obj3 = fj7Var.i0;
        int i2 = fj7Var.k0;
        byte b = 1;
        if (i2 == 0) {
            x32.R(obj3);
            it = i81.C0(arrayList, 500).iterator();
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = fj7Var.h0;
            x32.R(obj3);
        }
        do {
            boolean zHasNext = it.hasNext();
            obj = dj9.a;
            if (!zHasNext) {
                return obj;
            }
            List list = (List) it.next();
            g51 g51Var = (g51) this.Z;
            fj7Var.h0 = it;
            fj7Var.k0 = 1;
            Object objV = sd0.V(fj7Var, new f51(g51Var, list, b), g51Var.a, false, true);
            obj2 = jm1.X;
            if (objV == obj2) {
                obj = objV;
            }
        } while (obj != obj2);
        return obj2;
    }

    @Override // defpackage.sj5
    public Object I(ArrayList arrayList, vt8 vt8Var) {
        return ((sj5) this.Y).I(arrayList, vt8Var);
    }

    public boolean I0(md5 md5Var) {
        boolean z;
        synchronized (this.X) {
            z = ((ot) this.Z).get(md5Var) != null;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object J(fk1 fk1Var) throws v4a {
        y2a y2aVar;
        String strY;
        if (fk1Var instanceof y2a) {
            y2aVar = (y2a) fk1Var;
            int i = y2aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                y2aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                y2aVar = new y2a(this, fk1Var);
            }
        }
        Object objA0 = y2aVar.h0;
        int i2 = y2aVar.j0;
        if (i2 == 0) {
            x32.R(objA0);
            y2aVar.j0 = 1;
            objA0 = a0("account/account_menu", new xu9((byte) 26), y2aVar);
            Object obj = jm1.X;
            if (objA0 == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objA0);
        }
        h34 h34Var = (h34) objA0;
        h34Var.getClass();
        ArrayList arrayList = new ArrayList();
        ym8.i("activeAccountHeaderRenderer", arrayList, h34Var);
        h34 h34Var2 = (h34) i81.L0(arrayList);
        if (h34Var2 == null || (strY = ym8.y(ym8.f(h34Var2, "accountName"))) == null) {
            return null;
        }
        return new g7(strY, ym8.y(ym8.f(h34Var2, "email")), ym8.y(ym8.f(h34Var2, "channelHandle")), c14.r(ym8.f(h34Var2, "accountPhoto", "thumbnails")));
    }

    public boolean J0(md5 md5Var, int i) {
        fh1 fh1Var;
        synchronized (this.X) {
            fh1Var = (fh1) ((ot) this.Z).get(md5Var);
        }
        tc5 tc5Var = (tc5) ((WeakReference) this.h0).get();
        return fh1Var != null && fh1Var.e.a(i) && tc5Var != null && tc5Var.t.q().a(i);
    }

    @Override // defpackage.sj5
    public Object K(List list, vt8 vt8Var) {
        return ((sj5) this.Y).K(list, vt8Var);
    }

    public boolean K0(md5 md5Var, int i) {
        fh1 fh1Var;
        boolean z;
        synchronized (this.X) {
            fh1Var = (fh1) ((ot) this.Z).get(md5Var);
        }
        if (fh1Var != null) {
            fy7 fy7Var = fh1Var.d;
            fy7Var.getClass();
            w02.z("Use contains(Command) for custom command", i != 0);
            Iterator<E> it = fy7Var.a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (((ey7) it.next()).a == i) {
                    z = true;
                    break;
                }
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.sj5
    public Object L(String str, fk1 fk1Var) {
        return ((sj5) this.Y).L(str, fk1Var);
    }

    public boolean L0(md5 md5Var, ey7 ey7Var) {
        fh1 fh1Var;
        synchronized (this.X) {
            fh1Var = (fh1) ((ot) this.Z).get(md5Var);
        }
        if (fh1Var == null) {
            return false;
        }
        qm3 qm3Var = fh1Var.d.a;
        ey7Var.getClass();
        return qm3Var.contains(ey7Var) || ib1.m(ey7Var.b);
    }

    public void M(Object obj, md5 md5Var, fy7 fy7Var, jh6 jh6Var) {
        synchronized (this.X) {
            try {
                md5 md5VarV0 = v0(obj);
                if (md5VarV0 == null) {
                    ((ot) this.Y).put(obj, md5Var);
                    ((ot) this.Z).put(md5Var, new fh1(obj, new ar5(), fy7Var, jh6Var));
                } else {
                    fh1 fh1Var = (fh1) ((ot) this.Z).get(md5VarV0);
                    fh1Var.getClass();
                    fh1Var.d = fy7Var;
                    fh1Var.e = jh6Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object M0(String str, String str2, fk1 fk1Var) {
        q3a q3aVar;
        if (fk1Var instanceof q3a) {
            q3aVar = (q3a) fk1Var;
            int i = q3aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                q3aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                q3aVar = new q3a(this, fk1Var);
            }
        }
        Object objY = q3aVar.h0;
        int i2 = q3aVar.j0;
        if (i2 == 0) {
            x32.R(objY);
            q3aVar.j0 = 1;
            objY = Y(str, str2, q3aVar);
            Object obj = jm1.X;
            if (objY == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objY);
        }
        return n72.N((h34) objY);
    }

    @Override // defpackage.sj5
    public Object N(fk6 fk6Var, ArrayList arrayList, ek1 ek1Var) {
        return ((sj5) this.Y).N(fk6Var, arrayList, ek1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object N0(String str, fk1 fk1Var) {
        r3a r3aVar;
        Iterable iterableY;
        if (fk1Var instanceof r3a) {
            r3aVar = (r3a) fk1Var;
            int i = r3aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                r3aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                r3aVar = new r3a(this, fk1Var);
            }
        }
        r3a r3aVar2 = r3aVar;
        Object objB = r3aVar2.h0;
        int i2 = r3aVar2.j0;
        if (i2 == 0) {
            x32.R(objB);
            wq3 wq3Var = (wq3) this.X;
            v21 v21Var = (v21) this.Z;
            Map mapI0 = q65.i0(new g76("continuation", str), new g76("ctoken", str), new g76("type", "next"));
            r3aVar2.j0 = 1;
            objB = wq3.b(wq3Var, v21Var, "browse", mapI0, true, null, null, r3aVar2, 48);
            jm1 jm1Var = jm1.X;
            if (objB == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objB);
        }
        h34 h34Var = (h34) objB;
        h34Var.getClass();
        h34 h34VarF = ym8.f(h34Var, "continuationContents");
        h34 h34VarF2 = ym8.f(h34VarF, "gridContinuation");
        if (h34VarF2 == null && (h34VarF2 = ym8.f(h34VarF, "musicShelfContinuation")) == null && (h34VarF2 = ym8.f(h34VarF, "musicPlaylistShelfContinuation")) == null) {
            h34VarF2 = ym8.f(h34VarF, "sectionListContinuation");
        }
        if (h34VarF2 == null) {
            List listR = ym8.r(ym8.f(h34Var, "onResponseReceivedActions", 0, "appendContinuationItemsAction", "continuationItems"));
            ArrayList arrayList = new ArrayList();
            Iterator it = listR.iterator();
            while (it.hasNext()) {
                sp5 sp5VarA = c14.a((h34) it.next());
                if (sp5VarA != null) {
                    arrayList.add(sp5VarA);
                }
            }
            h34 h34Var2 = (h34) i81.S0(listR);
            return new d14(null, ym8.x(h34Var2 != null ? ym8.f(h34Var2, "continuationItemRenderer", "continuationEndpoint", "continuationCommand", "token") : null), arrayList);
        }
        List<h34> listR2 = ym8.r(ym8.f(h34VarF2, "items"));
        if (listR2.isEmpty()) {
            listR2 = ym8.r(ym8.f(h34VarF2, "contents"));
        }
        ArrayList arrayList2 = new ArrayList();
        for (h34 h34Var3 : listR2) {
            sp5 sp5VarA2 = c14.a(h34Var3);
            if (sp5VarA2 != null) {
                iterableY = r55.Y(sp5VarA2);
            } else {
                m38 m38VarF = c76.f(h34Var3);
                iterableY = m38VarF != null ? m38VarF.b : ge2.X;
            }
            n81.v0(arrayList2, iterableY);
        }
        return new d14(null, c76.b(h34VarF2), arrayList2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object O0(be4 be4Var, fk1 fk1Var) throws v4a {
        s3a s3aVar;
        if (fk1Var instanceof s3a) {
            s3aVar = (s3a) fk1Var;
            int i = s3aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                s3aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                s3aVar = new s3a(this, fk1Var);
            }
        }
        Object objA0 = s3aVar.h0;
        int i2 = s3aVar.j0;
        if (i2 == 0) {
            x32.R(objA0);
            h13 mq9Var = new mq9(be4Var, (byte) 5);
            s3aVar.j0 = 1;
            objA0 = a0("browse", mq9Var, s3aVar);
            Object obj = jm1.X;
            if (objA0 == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objA0);
        }
        return n72.N((h34) objA0);
    }

    public void P(vt5 vt5Var) {
        if (((LinkedHashSet) this.h0).add(vt5Var)) {
            ((wt5) this.Y).a(this, vt5Var, -1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        if (r11 == r5) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0074, code lost:
    
        if (r11 != r5) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0076, code lost:
    
        return r5;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0074 -> B:27:0x0077). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object P0(be4 be4Var, int i, fk1 fk1Var) throws v4a {
        t3a t3aVar;
        byte b;
        ArrayList arrayList;
        byte b2;
        String str;
        int i2;
        int i3;
        if (fk1Var instanceof t3a) {
            t3aVar = (t3a) fk1Var;
            int i4 = t3aVar.o0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                t3aVar.o0 = i4 - Integer.MIN_VALUE;
            } else {
                t3aVar = new t3a(this, fk1Var);
            }
        }
        Object objO0 = t3aVar.m0;
        int i5 = t3aVar.o0;
        Object obj = jm1.X;
        if (i5 == 0) {
            x32.R(objO0);
            t3aVar.j0 = i;
            t3aVar.o0 = 1;
            objO0 = O0(be4Var, t3aVar);
            b = i;
        } else {
            if (i5 != 1) {
                if (i5 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i3 = t3aVar.l0;
                i2 = t3aVar.k0;
                b2 = t3aVar.j0;
                str = t3aVar.i0;
                arrayList = t3aVar.h0;
                try {
                    x32.R(objO0);
                    d14 d14Var = (d14) objO0;
                    n81.v0(arrayList, d14Var.b);
                    str = d14Var.c;
                    i2++;
                    if (str != null && i2 < b2) {
                        t3aVar.h0 = arrayList;
                        t3aVar.i0 = str;
                        t3aVar.j0 = b2;
                        t3aVar.k0 = i2;
                        t3aVar.l0 = i3;
                        t3aVar.o0 = 2;
                        objO0 = N0(str, t3aVar);
                    }
                } catch (v4a unused) {
                    i3 = 0;
                }
                if (str != null) {
                    i3 = 0;
                }
                return new x2a(arrayList, i3 != 0);
            }
            byte b3 = t3aVar.j0;
            x32.R(objO0);
            b = b3;
        }
        d14 d14Var2 = (d14) objO0;
        arrayList = new ArrayList(d14Var2.b);
        b2 = b;
        str = d14Var2.c;
        i2 = 0;
        i3 = 1;
        if (str != null) {
            t3aVar.h0 = arrayList;
            t3aVar.i0 = str;
            t3aVar.j0 = b2;
            t3aVar.k0 = i2;
            t3aVar.l0 = i3;
            t3aVar.o0 = 2;
            objO0 = N0(str, t3aVar);
        }
        if (str != null) {
        }
        return new x2a(arrayList, i3 != 0);
    }

    public void Q(lz5 lz5Var, int i) {
        if (i != 1 && i != 0) {
            qi0.m(u06.k(i, "Unsupported priority value: "));
        } else if (((LinkedHashSet) this.h0).add(lz5Var)) {
            ((wt5) this.Y).a(this, lz5Var, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object Q0(String str, fk1 fk1Var) {
        u3a u3aVar;
        String strY;
        if (fk1Var instanceof u3a) {
            u3aVar = (u3a) fk1Var;
            int i = u3aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                u3aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                u3aVar = new u3a(this, fk1Var);
            }
        }
        Object objY = u3aVar.h0;
        int i2 = u3aVar.j0;
        if (i2 == 0) {
            x32.R(objY);
            u3aVar.j0 = 1;
            objY = Y(str, null, u3aVar);
            Object obj = jm1.X;
            if (objY == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objY);
        }
        h34 h34Var = (h34) objY;
        List list = c76.a;
        h34Var.getClass();
        ArrayList arrayList = new ArrayList();
        ym8.i("musicDescriptionShelfRenderer", arrayList, h34Var);
        h34 h34Var2 = (h34) i81.L0(arrayList);
        if (h34Var2 == null || (strY = ym8.y(ym8.f(h34Var2, "description"))) == null) {
            return null;
        }
        return new l05(strY, ym8.y(ym8.f(h34Var2, "footer")));
    }

    public void R(ji5 ji5Var) {
        if (ji5Var instanceof bo5) {
            this.X = (bo5) ji5Var;
            return;
        }
        if (ji5Var instanceof zn5) {
            this.Y = (zn5) ji5Var;
            return;
        }
        if (ji5Var instanceof co5) {
            this.h0 = (co5) ji5Var;
        } else if (ji5Var instanceof w75) {
            ((HashSet) this.Z).add((w75) ji5Var);
        } else {
            qi0.n("Unsupported metadata");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable R0(fk1 fk1Var) {
        v3a v3aVar;
        String strY;
        kj4 kj4VarK;
        zl5 zl5Var;
        if (fk1Var instanceof v3a) {
            v3aVar = (v3a) fk1Var;
            int i = v3aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                v3aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                v3aVar = new v3a(this, fk1Var);
            }
        }
        Object objY = v3aVar.h0;
        int i2 = v3aVar.j0;
        if (i2 == 0) {
            x32.R(objY);
            v3aVar.j0 = 1;
            objY = Y("FEmusic_moods_and_genres", null, v3aVar);
            jm1 jm1Var = jm1.X;
            if (objY == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objY);
        }
        h34 h34Var = (h34) objY;
        h34Var.getClass();
        List<h34> listR = ym8.r(ym8.f(c76.a(h34Var), "contents"));
        ArrayList arrayList = new ArrayList();
        for (h34 h34Var2 : listR) {
            h34 h34VarF = ym8.f(h34Var2, "gridRenderer");
            if (h34VarF != null || (h34VarF = ym8.f(h34Var2, "musicCarouselShelfRenderer")) != null) {
                String strY2 = ym8.y(ym8.f(h34VarF, "header", "gridHeaderRenderer", "title"));
                if (strY2 == null && (strY2 = ym8.y(ym8.f(h34VarF, "header", "musicCarouselShelfBasicHeaderRenderer", "title"))) == null) {
                    strY2 = "";
                }
                List listR2 = ym8.r(ym8.f(h34VarF, "items"));
                if (listR2.isEmpty()) {
                    listR2 = ym8.r(ym8.f(h34VarF, "contents"));
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = listR2.iterator();
                while (it.hasNext()) {
                    h34 h34VarF2 = ym8.f((h34) it.next(), "musicNavigationButtonRenderer");
                    ul5 ul5Var = (h34VarF2 == null || (strY = ym8.y(ym8.f(h34VarF2, "buttonText"))) == null || (kj4VarK = c14.k(ym8.f(h34VarF2, "clickCommand"))) == null) ? null : new ul5(strY, kj4VarK, ym8.u(ym8.f(h34VarF2, "solid", "leftStripeColor")));
                    if (ul5Var != null) {
                        arrayList2.add(ul5Var);
                    }
                }
                zl5Var = arrayList2.isEmpty() ? null : new zl5(strY2, arrayList2);
            }
            if (zl5Var != null) {
                arrayList.add(zl5Var);
            }
        }
        return arrayList;
    }

    public void S(SQLiteDatabase sQLiteDatabase, zi0 zi0Var) throws SQLException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        w30.q(zi0Var.e, new DataOutputStream(byteArrayOutputStream));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(zi0Var.a));
        contentValues.put("key", zi0Var.b);
        contentValues.put("metadata", byteArray);
        String str = (String) this.h0;
        str.getClass();
        sQLiteDatabase.replaceOrThrow(str, null, contentValues);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable S0(fk1 fk1Var) {
        w3a w3aVar;
        if (fk1Var instanceof w3a) {
            w3aVar = (w3a) fk1Var;
            int i = w3aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                w3aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                w3aVar = new w3a(this, fk1Var);
            }
        }
        Object objY = w3aVar.h0;
        int i2 = w3aVar.j0;
        if (i2 == 0) {
            x32.R(objY);
            w3aVar.j0 = 1;
            objY = Y("FEmusic_new_releases_albums", null, w3aVar);
            jm1 jm1Var = jm1.X;
            if (objY == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objY);
        }
        h34 h34Var = (h34) objY;
        h34Var.getClass();
        ArrayList arrayListE = c76.e(h34Var);
        ArrayList arrayList = new ArrayList();
        int size = arrayListE.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListE.get(i4);
            i4++;
            n81.v0(arrayList, ((m38) obj).b);
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList.get(i5);
            i5++;
            if (obj2 instanceof bc) {
                arrayList2.add(obj2);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size3 = arrayList2.size();
        while (i3 < size3) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            if (hashSet.add(((bc) obj3).a)) {
                arrayList3.add(obj3);
            }
        }
        return arrayList3;
    }

    public void T(md5 md5Var, int i, eh1 eh1Var) {
        synchronized (this.X) {
            try {
                fh1 fh1Var = (fh1) ((ot) this.Z).get(md5Var);
                if (fh1Var != null) {
                    jh6 jh6Var = fh1Var.g;
                    jh6Var.getClass();
                    SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                    wq2 wq2Var = jh6Var.a;
                    for (int i2 = 0; i2 < wq2Var.a.size(); i2++) {
                        int iB = wq2Var.b(i2);
                        w02.L(!false);
                        sparseBooleanArray.append(iB, true);
                    }
                    w02.L(!false);
                    sparseBooleanArray.append(i, true);
                    w02.L(!false);
                    fh1Var.g = new jh6(new wq2(sparseBooleanArray));
                    fh1Var.c.add(eh1Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Object T0(du6 du6Var) {
        du6Var.getClass();
        qq5 qq5Var = (qq5) ((y67) this.Z).X.getValue();
        if (qq5Var == null) {
            qq5Var = (qq5) y06.f0(de2.X, new or(this, null, (byte) 3));
        }
        return du6Var.c.b(qq5Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0146 A[PHI: r14
      0x0146: PHI (r14v3 java.lang.String) = (r14v2 java.lang.String), (r14v6 java.lang.String) binds: [B:39:0x0128, B:43:0x0144] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r16v1, types: [ge2] */
    /* JADX WARN: Type inference failed for: r27v0, types: [aj0] */
    /* JADX WARN: Type inference failed for: r3v27, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object U(String str, fk1 fk1Var) {
        z2a z2aVar;
        String str2;
        String strU0;
        String str3;
        boolean z;
        h34 h34VarF;
        int i;
        Object obj;
        ArrayList arrayList;
        List list;
        if (fk1Var instanceof z2a) {
            z2aVar = (z2a) fk1Var;
            int i2 = z2aVar.k0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                z2aVar.k0 = i2 - Integer.MIN_VALUE;
            } else {
                z2aVar = new z2a(this, fk1Var);
            }
        }
        Object objY = z2aVar.i0;
        int i3 = z2aVar.k0;
        if (i3 == 0) {
            x32.R(objY);
            z2aVar.h0 = str;
            z2aVar.k0 = 1;
            objY = Y(str, null, z2aVar);
            jm1 jm1Var = jm1.X;
            if (objY == jm1Var) {
                return jm1Var;
            }
            str2 = str;
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str4 = z2aVar.h0;
            x32.R(objY);
            str2 = str4;
        }
        h34 h34Var = (h34) objY;
        List list2 = c76.a;
        h34Var.getClass();
        str2.getClass();
        h34 h34VarF2 = ym8.f(h34Var, "contents", "twoColumnBrowseResultsRenderer", "tabs", 0, "tabRenderer", "content", "sectionListRenderer", "contents", 0, "musicResponsiveHeaderRenderer");
        String strY = ym8.y(ym8.f(h34VarF2, "title"));
        if (strY == null && (strY = ym8.x(ym8.f(h34Var, "microformat", "microformatDataRenderer", "title"))) == null) {
            strY = "";
        }
        ArrayList arrayListY = (ArrayList) c14.o(ym8.w(ym8.f(h34VarF2, "straplineTextOne"))).a;
        boolean zIsEmpty = arrayListY.isEmpty();
        ?? r16 = ge2.X;
        if (zIsEmpty) {
            String strY2 = ym8.y(ym8.f(h34VarF2, "straplineTextOne"));
            arrayListY = strY2 != null ? r55.Y(new fv(strY2, null)) : r16;
        }
        w30 w30VarO = c14.o(ym8.w(ym8.f(h34VarF2, "subtitle")));
        Iterator it = ym8.r(ym8.f(h34VarF2, "buttons")).iterator();
        while (true) {
            if (!it.hasNext()) {
                strU0 = null;
                break;
            }
            h34 h34Var2 = (h34) it.next();
            strU0 = ym8.x(ym8.f(h34Var2, "musicPlayButtonRenderer", "playNavigationEndpoint", "watchPlaylistEndpoint", "playlistId"));
            if (strU0 == null) {
                strU0 = ym8.x(ym8.f(h34Var2, "musicPlayButtonRenderer", "playNavigationEndpoint", "watchEndpoint", "playlistId"));
            }
            if (strU0 != null) {
                break;
            }
        }
        if (strU0 != null) {
            str3 = strU0;
        } else {
            String strX = ym8.x(ym8.f(h34Var, "microformat", "microformatDataRenderer", "urlCanonical"));
            if (strX != null) {
                strU0 = rp8.u0(strX, "list=", "");
                if (strU0.length() > 0) {
                }
            }
            str3 = null;
        }
        Integer num = (Integer) w30VarO.e;
        ArrayList arrayListS = c14.s(h34VarF2);
        List listR = ym8.r(ym8.f(h34VarF2, "subtitleBadge"));
        if (listR.isEmpty()) {
            z = false;
        } else {
            Iterator it2 = listR.iterator();
            while (it2.hasNext()) {
                if (tt3.o0(ym8.x(ym8.j((h34) it2.next(), "iconType")), "MUSIC_EXPLICIT_BADGE")) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        String str5 = strY;
        ArrayList arrayList2 = arrayListY;
        bc bcVar = new bc(str2, str5, arrayList2, num, arrayListS, z, (String) i81.L0((ArrayList) w30VarO.c), str3);
        List listR2 = ym8.r(ym8.f(h34Var, "contents", "twoColumnBrowseResultsRenderer", "secondaryContents", "sectionListRenderer", "contents"));
        Iterator it3 = listR2.iterator();
        while (true) {
            if (!it3.hasNext()) {
                h34VarF = null;
                break;
            }
            h34VarF = ym8.f((h34) it3.next(), "musicShelfRenderer");
            if (h34VarF != null) {
                break;
            }
        }
        ad adVar = new ad(str5, str2);
        List listR3 = ym8.r(ym8.f(h34VarF, "contents"));
        ArrayList arrayList3 = new ArrayList();
        Iterator it4 = listR3.iterator();
        while (it4.hasNext()) {
            h34 h34VarF3 = ym8.f((h34) it4.next(), "musicResponsiveListItemRenderer");
            sp5 sp5VarP = h34VarF3 != null ? c14.p(h34VarF3) : null;
            oc9 oc9Var = sp5VarP instanceof oc9 ? (oc9) sp5VarP : null;
            if (oc9Var != null) {
                arrayList3.add(oc9Var);
            }
        }
        ArrayList arrayList4 = new ArrayList(j81.r0(arrayList3, 10));
        int size = arrayList3.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayList3.get(i4);
            i4++;
            oc9 oc9Var2 = (oc9) obj2;
            ?? r12 = oc9Var2.c;
            ArrayList arrayList5 = r12.isEmpty() ? arrayList2 : r12;
            ad adVar2 = oc9Var2.d;
            ad adVar3 = adVar2 == null ? adVar : adVar2;
            List list3 = oc9Var2.f;
            if (list3.isEmpty()) {
                list3 = bcVar.e;
            }
            arrayList4.add(oc9.b(oc9Var2, arrayList5, adVar3, null, list3, null, null, null, null, 131027));
        }
        List listF0 = i81.F0(listR2, 1);
        ArrayList arrayList6 = new ArrayList();
        Iterator it5 = listF0.iterator();
        while (it5.hasNext()) {
            m38 m38VarF = c76.f((h34) it5.next());
            if (m38VarF != null) {
                arrayList6.add(m38VarF);
            }
        }
        int size2 = arrayList6.size();
        int i5 = 0;
        loop5: while (true) {
            if (i5 >= size2) {
                i = 0;
                obj = null;
                break;
            }
            obj = arrayList6.get(i5);
            i5++;
            m38 m38Var = (m38) obj;
            List<String> list4 = c76.a;
            if (list4 == null || !list4.isEmpty()) {
                for (String str6 : list4) {
                    String str7 = m38Var.a;
                    if (str7 != null) {
                        String lowerCase = str7.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        i = 0;
                        if (rp8.R(lowerCase, str6, false)) {
                            break loop5;
                        }
                    }
                }
            }
        }
        m38 m38Var2 = (m38) obj;
        if (m38Var2 == null || (list = m38Var2.b) == null) {
            arrayList = null;
        } else {
            ArrayList arrayList7 = new ArrayList();
            for (Object obj3 : list) {
                if (obj3 instanceof bc) {
                    arrayList7.add(obj3);
                }
            }
            arrayList = new ArrayList();
            int size3 = arrayList7.size();
            while (i < size3) {
                Object obj4 = arrayList7.get(i);
                i++;
                if (!tt3.o0(((bc) obj4).a, str2)) {
                    arrayList.add(obj4);
                }
            }
        }
        return new gc(bcVar, str3, arrayList4, ym8.y(ym8.f(h34VarF2, "description", "musicDescriptionShelfRenderer", "description")), ym8.y(ym8.f(h34VarF2, "secondSubtitle")), arrayList6, arrayList == null ? r16 : arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0089 -> B:24:0x008c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object U0(ArrayList arrayList, fk1 fk1Var) {
        gj7 gj7Var;
        Iterator it;
        Collection collection;
        if (fk1Var instanceof gj7) {
            gj7Var = (gj7) fk1Var;
            int i = gj7Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                gj7Var.l0 = i - Integer.MIN_VALUE;
            } else {
                gj7Var = new gj7(this, fk1Var);
            }
        }
        Object objV = gj7Var.j0;
        int i2 = gj7Var.l0;
        if (i2 == 0) {
            x32.R(objV);
            if (arrayList.isEmpty()) {
                return ge2.X;
            }
            ArrayList arrayListC0 = i81.C0(arrayList, 500);
            ArrayList arrayList2 = new ArrayList();
            it = arrayListC0.iterator();
            collection = arrayList2;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = gj7Var.i0;
            collection = gj7Var.h0;
            x32.R(objV);
            n81.v0(collection, (Iterable) objV);
            if (it.hasNext()) {
                List list = (List) it.next();
                g51 g51Var = (g51) this.Z;
                gj7Var.h0 = collection;
                gj7Var.i0 = it;
                gj7Var.l0 = 1;
                g51Var.getClass();
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT * FROM lyrics_pick WHERE songId IN (");
                String strQ = fo0.q(list, sb, ")");
                objV = sd0.V(gj7Var, new z5(strQ, list, (byte) 4), g51Var.a, true, false);
                jm1 jm1Var = jm1.X;
                if (objV == jm1Var) {
                    return jm1Var;
                }
                n81.v0(collection, (Iterable) objV);
                if (it.hasNext()) {
                    return (List) collection;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object V(String str, fk1 fk1Var) {
        a3a a3aVar;
        Object next;
        String str2;
        if (fk1Var instanceof a3a) {
            a3aVar = (a3a) fk1Var;
            int i = a3aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                a3aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                a3aVar = new a3a(this, fk1Var);
            }
        }
        Object objY = a3aVar.h0;
        int i2 = a3aVar.j0;
        if (i2 == 0) {
            x32.R(objY);
            String strConcat = "VL".concat(rp8.m0(str, "VL"));
            a3aVar.j0 = 1;
            objY = Y(strConcat, null, a3aVar);
            Object obj = jm1.X;
            if (objY == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objY);
        }
        h34 h34Var = (h34) objY;
        h34Var.getClass();
        ArrayList arrayList = c76.c(h34Var, "").d;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                ad adVar = ((oc9) obj2).d;
                if (adVar == null || (str2 = adVar.b) == null || !zp8.N(str2, "MPREb_", false)) {
                    str2 = null;
                }
                if (str2 != null) {
                    arrayList2.add(str2);
                }
            }
            if (arrayList2.size() >= arrayList.size() * 0.8d) {
                Iterator it = m52.q(new tl2(arrayList2)).entrySet().iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        int iIntValue = ((Number) ((Map.Entry) next).getValue()).intValue();
                        do {
                            Object next2 = it.next();
                            int iIntValue2 = ((Number) ((Map.Entry) next2).getValue()).intValue();
                            if (iIntValue < iIntValue2) {
                                next = next2;
                                iIntValue = iIntValue2;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                Map.Entry entry = (Map.Entry) next;
                if (entry != null) {
                    Object key = entry.getKey();
                    return (String) (((double) ((Number) entry.getValue()).intValue()) >= ((double) arrayList.size()) * 0.8d ? key : null);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable V0(fk1 fk1Var) {
        hj7 hj7Var;
        if (fk1Var instanceof hj7) {
            hj7Var = (hj7) fk1Var;
            int i = hj7Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                hj7Var.j0 = i - Integer.MIN_VALUE;
            } else {
                hj7Var = new hj7(this, fk1Var);
            }
        }
        Object objV = hj7Var.h0;
        int i2 = hj7Var.j0;
        if (i2 == 0) {
            x32.R(objV);
            g51 g51Var = (g51) this.Z;
            hj7Var.j0 = 1;
            objV = sd0.V(hj7Var, new h11((byte) 8), g51Var.a, true, false);
            jm1 jm1Var = jm1.X;
            if (objV == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objV);
        }
        return i81.q1((Iterable) objV);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object W(String str, fk1 fk1Var) {
        b3a b3aVar;
        String str2;
        String str3;
        boolean z;
        String str4;
        Iterator it;
        int i;
        sp5 sp5VarB;
        if (fk1Var instanceof b3a) {
            b3aVar = (b3a) fk1Var;
            int i2 = b3aVar.k0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                b3aVar.k0 = i2 - Integer.MIN_VALUE;
            } else {
                b3aVar = new b3a(this, fk1Var);
            }
        }
        Object objY = b3aVar.i0;
        int i3 = b3aVar.k0;
        String str5 = null;
        if (i3 == 0) {
            x32.R(objY);
            b3aVar.h0 = str;
            b3aVar.k0 = 1;
            objY = Y(str, null, b3aVar);
            Object obj = jm1.X;
            if (objY == obj) {
                return obj;
            }
            str2 = str;
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str6 = b3aVar.h0;
            x32.R(objY);
            str2 = str6;
        }
        h34 h34Var = (h34) objY;
        List list = c76.a;
        h34Var.getClass();
        str2.getClass();
        h34 h34VarF = ym8.f(h34Var, "header", "musicImmersiveHeaderRenderer");
        if (h34VarF == null && (h34VarF = ym8.f(h34Var, "header", "musicVisualHeaderRenderer")) == null) {
            h34VarF = ym8.f(h34Var, "header", "musicHeaderRenderer");
        }
        String strY = ym8.y(ym8.f(h34VarF, "title"));
        if (strY == null && (strY = ym8.x(ym8.f(h34Var, "microformat", "microformatDataRenderer", "title"))) == null) {
            strY = "";
        }
        String str7 = strY;
        h34 h34VarF2 = ym8.f(h34VarF, "subscriptionButton", "subscribeButtonRenderer");
        String strY2 = ym8.y(ym8.f(h34VarF2, "longSubscriberCountText"));
        if (strY2 == null) {
            strY2 = ym8.y(ym8.f(h34VarF2, "subscriberCountText"));
        }
        String str8 = strY2;
        ArrayList arrayListS = c14.s(h34VarF);
        if (arrayListS.isEmpty()) {
            arrayListS = c14.s(ym8.f(h34VarF, "foregroundThumbnail"));
        }
        ArrayList arrayList = arrayListS;
        List listR = ym8.r(ym8.f(c76.a(h34Var), "contents"));
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listR.iterator();
        while (it2.hasNext()) {
            m38 m38VarF = c76.f((h34) it2.next());
            if (m38VarF != null) {
                arrayList2.add(m38VarF);
            }
        }
        int i4 = 10;
        ArrayList arrayList3 = new ArrayList(j81.r0(arrayList2, 10));
        int size = arrayList2.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj2 = arrayList2.get(i5);
            i5++;
            m38 m38Var = (m38) obj2;
            List list2 = m38Var.b;
            List list3 = listR;
            ArrayList arrayList4 = new ArrayList(j81.r0(list2, i4));
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                sp5 sp5Var = (sp5) it3.next();
                if (sp5Var instanceof oc9) {
                    oc9 oc9Var = (oc9) sp5Var;
                    sp5VarB = oc9Var.c.isEmpty() ? oc9.b(oc9Var, r55.Y(new fv(str7, str2)), null, null, null, null, null, null, null, 131067) : oc9Var;
                } else {
                    boolean z2 = sp5Var instanceof bc;
                    sp5VarB = sp5Var;
                    if (z2) {
                        bc bcVar = (bc) sp5Var;
                        boolean zIsEmpty = bcVar.c.isEmpty();
                        sp5VarB = bcVar;
                        if (zIsEmpty) {
                            it = it3;
                            i = size;
                            sp5VarB = bc.b(bcVar, null, r55.Y(new fv(str7, str2)), null, 251);
                        }
                    }
                    arrayList4.add(sp5VarB);
                    it3 = it;
                    size = i;
                }
                it = it3;
                i = size;
                arrayList4.add(sp5VarB);
                it3 = it;
                size = i;
            }
            arrayList3.add(m38.a(m38Var, arrayList4));
            listR = list3;
            str5 = null;
            size = size;
            i4 = 10;
        }
        List list4 = listR;
        String str9 = str5;
        String strY3 = ym8.y(ym8.f(h34VarF, "description"));
        if (strY3 == null) {
            Iterator it4 = list4.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    str3 = str9;
                    break;
                }
                String strY4 = ym8.y(ym8.f((h34) it4.next(), "musicDescriptionShelfRenderer", "description"));
                if (strY4 != null) {
                    str3 = strY4;
                    break;
                }
            }
        } else {
            str3 = strY3;
        }
        yt ytVar = new yt(str2, str7, (List) arrayList, str8, false, 16);
        kj4 kj4VarK = c14.k(ym8.f(h34VarF, "playButton", "buttonRenderer", "navigationEndpoint"));
        kj4 kj4VarK2 = c14.k(ym8.f(h34VarF, "startRadioButton", "buttonRenderer", "navigationEndpoint"));
        String strX = ym8.x(ym8.f(h34VarF2, "channelId"));
        if (strX == null) {
            z = false;
            str4 = zp8.N(str2, "UC", false) ? str2 : str9;
        } else {
            z = false;
            str4 = strX;
        }
        Boolean boolK = ym8.k(ym8.f(h34VarF2, "subscribed"));
        boolean zBooleanValue = boolK != null ? boolK.booleanValue() : z;
        String strY5 = ym8.y(ym8.f(h34VarF2, "shortSubscriberCountText"));
        if (strY5 == null) {
            strY5 = ym8.y(ym8.f(h34VarF2, "subscriberCountText"));
        }
        return new lu(ytVar, str3, arrayList3, kj4VarK, kj4VarK2, str4, zBooleanValue, strY5, ym8.y(ym8.f(h34VarF, "monthlyListenerCount")));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object W0(String str, fk1 fk1Var) {
        x3a x3aVar;
        String str2;
        if (fk1Var instanceof x3a) {
            x3aVar = (x3a) fk1Var;
            int i = x3aVar.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                x3aVar.k0 = i - Integer.MIN_VALUE;
            } else {
                x3aVar = new x3a(this, fk1Var);
            }
        }
        x3a x3aVar2 = x3aVar;
        Object objB = x3aVar2.i0;
        int i2 = x3aVar2.k0;
        if (i2 == 0) {
            x32.R(objB);
            String strM0 = rp8.m0(str, "VL");
            wq3 wq3Var = (wq3) this.X;
            v21 v21Var = (v21) this.Z;
            ub8 ub8Var = new ub8(strM0, (byte) 23);
            x3aVar2.h0 = strM0;
            x3aVar2.k0 = 1;
            objB = wq3.b(wq3Var, v21Var, "browse", null, true, null, ub8Var, x3aVar2, 20);
            jm1 jm1Var = jm1.X;
            if (objB == jm1Var) {
                return jm1Var;
            }
            str2 = strM0;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = x3aVar2.h0;
            x32.R(objB);
        }
        return c76.c((h34) objB, str2);
    }

    public boolean X() {
        synchronized (this) {
            if (((AtomicBoolean) this.Z).get()) {
                return false;
            }
            ((AtomicInteger) this.Y).incrementAndGet();
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
    
        if (r12 == r4) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0072 -> B:26:0x0075). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable X0(String str, int i, fk1 fk1Var) {
        y3a y3aVar;
        byte b;
        String str2;
        ArrayList arrayList;
        int i2;
        pk6 pk6Var;
        byte b2;
        Object objY0;
        if (fk1Var instanceof y3a) {
            y3aVar = (y3a) fk1Var;
            int i3 = y3aVar.n0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                y3aVar.n0 = i3 - Integer.MIN_VALUE;
            } else {
                y3aVar = new y3a(this, fk1Var);
            }
        }
        Object objW0 = y3aVar.l0;
        int i4 = y3aVar.n0;
        jm1 jm1Var = jm1.X;
        if (i4 == 0) {
            x32.R(objW0);
            y3aVar.j0 = i;
            y3aVar.n0 = 1;
            objW0 = W0(str, y3aVar);
            b = i;
        } else if (i4 == 1) {
            byte b3 = y3aVar.j0;
            x32.R(objW0);
            b = b3;
        } else {
            if (i4 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = y3aVar.k0;
            byte b4 = y3aVar.j0;
            ArrayList arrayList2 = y3aVar.i0;
            pk6Var = y3aVar.h0;
            x32.R(objW0);
            byte b5 = b4;
            g76 g76Var = (g76) objW0;
            List list = (List) g76Var.X;
            String str3 = (String) g76Var.Y;
            if (list.isEmpty()) {
                n81.v0(arrayList2, list);
                i2++;
                ArrayList arrayList3 = arrayList2;
                str2 = str3;
                arrayList = arrayList3;
                b2 = b5;
                if (str2 != null && i2 < b2) {
                    y3aVar.h0 = pk6Var;
                    y3aVar.i0 = arrayList;
                    y3aVar.j0 = b2;
                    y3aVar.k0 = i2;
                    y3aVar.n0 = 2;
                    objY0 = Y0(str2, y3aVar);
                    if (objY0 != jm1Var) {
                        arrayList2 = arrayList;
                        objW0 = objY0;
                        b5 = b2;
                        g76 g76Var2 = (g76) objW0;
                        List list2 = (List) g76Var2.X;
                        String str32 = (String) g76Var2.Y;
                        if (list2.isEmpty()) {
                            arrayList = arrayList2;
                        }
                    }
                    return jm1Var;
                }
                return new g76(pk6Var, arrayList);
            }
        }
        pk6 pk6Var2 = (pk6) objW0;
        ArrayList arrayList4 = new ArrayList(pk6Var2.d);
        str2 = pk6Var2.e;
        arrayList = arrayList4;
        i2 = 0;
        pk6Var = pk6Var2;
        b2 = b;
        if (str2 != null) {
            y3aVar.h0 = pk6Var;
            y3aVar.i0 = arrayList;
            y3aVar.j0 = b2;
            y3aVar.k0 = i2;
            y3aVar.n0 = 2;
            objY0 = Y0(str2, y3aVar);
            if (objY0 != jm1Var) {
            }
            return jm1Var;
        }
        return new g76(pk6Var, arrayList);
    }

    public Object Y(String str, String str2, fk1 fk1Var) {
        wq3 wq3Var = (wq3) this.X;
        return wq3.b(wq3Var, (v21) this.Z, "browse", null, wq3Var.i, null, new gd3(str, str2, (byte) 7), fk1Var, 20);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable Y0(String str, fk1 fk1Var) {
        z3a z3aVar;
        if (fk1Var instanceof z3a) {
            z3aVar = (z3a) fk1Var;
            int i = z3aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                z3aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                z3aVar = new z3a(this, fk1Var);
            }
        }
        z3a z3aVar2 = z3aVar;
        Object objB = z3aVar2.h0;
        int i2 = z3aVar2.j0;
        if (i2 == 0) {
            x32.R(objB);
            wq3 wq3Var = (wq3) this.X;
            v21 v21Var = (v21) this.Z;
            ub8 ub8Var = new ub8(str, (byte) 22);
            z3aVar2.j0 = 1;
            objB = wq3.b(wq3Var, v21Var, "browse", null, true, null, ub8Var, z3aVar2, 20);
            jm1 jm1Var = jm1.X;
            if (objB == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objB);
        }
        h34 h34Var = (h34) objB;
        List list = c76.a;
        h34Var.getClass();
        List listR = ym8.r(ym8.f(h34Var, "onResponseReceivedActions", 0, "appendContinuationItemsAction", "continuationItems"));
        if (listR.isEmpty()) {
            listR = ym8.r(ym8.f(h34Var, "continuationContents", "musicPlaylistShelfContinuation", "contents"));
        }
        if (listR.isEmpty()) {
            listR = ym8.r(ym8.f(h34Var, "continuationContents", "musicShelfContinuation", "contents"));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            sp5 sp5VarA = c14.a((h34) it.next());
            oc9 oc9Var = sp5VarA instanceof oc9 ? (oc9) sp5VarA : null;
            if (oc9Var != null) {
                arrayList.add(oc9Var);
            }
        }
        h34 h34Var2 = (h34) i81.S0(listR);
        String strX = ym8.x(h34Var2 != null ? ym8.f(h34Var2, "continuationItemRenderer", "continuationEndpoint", "continuationCommand", "token") : null);
        if (strX == null && (strX = c76.b(ym8.f(h34Var, "continuationContents", "musicPlaylistShelfContinuation"))) == null) {
            strX = c76.b(ym8.f(h34Var, "continuationContents", "musicShelfContinuation"));
        }
        return new g76(arrayList, strX);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object Z(String str, String str2, fk1 fk1Var) {
        c3a c3aVar;
        if (fk1Var instanceof c3a) {
            c3aVar = (c3a) fk1Var;
            int i = c3aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                c3aVar = new c3a(this, fk1Var);
            }
        }
        Object objY = c3aVar.h0;
        int i2 = c3aVar.j0;
        if (i2 == 0) {
            x32.R(objY);
            c3aVar.j0 = 1;
            objY = Y(str, str2, c3aVar);
            Object obj = jm1.X;
            if (objY == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objY);
        }
        return n72.M((h34) objY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r25v0, types: [aj0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object Z0(String str, fk1 fk1Var) {
        a4a a4aVar;
        String str2;
        fv fvVar;
        h34 h34VarF;
        Boolean bool;
        String strX;
        String strConcat = str;
        if (fk1Var instanceof a4a) {
            a4aVar = (a4a) fk1Var;
            int i = a4aVar.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                a4aVar.k0 = i - Integer.MIN_VALUE;
            } else {
                a4aVar = new a4a(this, fk1Var);
            }
        }
        Object objY = a4aVar.i0;
        int i2 = a4aVar.k0;
        if (i2 == 0) {
            x32.R(objY);
            if (!zp8.N(strConcat, "MPSP", false)) {
                strConcat = "MPSP".concat(rp8.m0(strConcat, "VL"));
            }
            a4aVar.h0 = strConcat;
            a4aVar.k0 = 1;
            objY = Y(strConcat, null, a4aVar);
            jm1 jm1Var = jm1.X;
            if (objY == jm1Var) {
                return jm1Var;
            }
            str2 = strConcat;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str3 = a4aVar.h0;
            x32.R(objY);
            str2 = str3;
        }
        h34 h34Var = (h34) objY;
        h34Var.getClass();
        str2.getClass();
        h34 h34VarF2 = ym8.f(h34Var, "contents", "twoColumnBrowseResultsRenderer", "tabs", 0, "tabRenderer", "content", "sectionListRenderer", "contents", 0, "musicResponsiveHeaderRenderer");
        String strY = ym8.y(ym8.f(h34VarF2, "title"));
        if (strY == null && (strY = ym8.x(ym8.f(h34Var, "microformat", "microformatDataRenderer", "title"))) == null) {
            strY = "";
        }
        String str4 = strY;
        fv fvVar2 = (fv) i81.L0((ArrayList) c14.o(ym8.w(ym8.f(h34VarF2, "straplineTextOne"))).a);
        if (fvVar2 != null) {
            fvVar = fvVar2;
        } else {
            String strY2 = ym8.y(ym8.f(h34VarF2, "straplineTextOne"));
            if (strY2 != null) {
                fvVar2 = new fv(strY2, null);
                fvVar = fvVar2;
            } else {
                fvVar = null;
            }
        }
        ArrayList arrayListS = c14.s(h34VarF2);
        if (arrayListS.isEmpty()) {
            arrayListS = c14.r(ym8.f(h34Var, "microformat", "microformatDataRenderer", "thumbnail", "thumbnails"));
        }
        ArrayList arrayList = arrayListS;
        Iterator it = ym8.r(ym8.f(ym8.f(h34Var, "contents", "twoColumnBrowseResultsRenderer", "secondaryContents", "sectionListRenderer"), "contents")).iterator();
        while (true) {
            if (!it.hasNext()) {
                h34VarF = null;
                break;
            }
            h34VarF = ym8.f((h34) it.next(), "musicShelfRenderer");
            if (h34VarF != null) {
                break;
            }
        }
        ad adVar = new ad(str4, str2);
        List listR = ym8.r(ym8.f(h34VarF, "contents"));
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listR.iterator();
        while (it2.hasNext()) {
            sp5 sp5VarA = c14.a((h34) it2.next());
            oc9 oc9Var = sp5VarA instanceof oc9 ? (oc9) sp5VarA : null;
            if (oc9Var != null) {
                arrayList2.add(oc9Var);
            }
        }
        ArrayList arrayList3 = new ArrayList(j81.r0(arrayList2, 10));
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            oc9 oc9Var2 = (oc9) obj;
            ad adVar2 = oc9Var2.d;
            ad adVar3 = adVar2 == null ? adVar : adVar2;
            List listA0 = oc9Var2.c;
            if (listA0.isEmpty()) {
                listA0 = r55.a0(fvVar);
            }
            List list = listA0;
            ?? r14 = oc9Var2.f;
            arrayList3.add(oc9.b(oc9Var2, list, adVar3, null, r14.isEmpty() ? arrayList : r14, null, null, null, null, 130003));
        }
        Iterator it3 = ym8.r(ym8.f(h34VarF2, "buttons")).iterator();
        while (true) {
            if (!it3.hasNext()) {
                bool = null;
                break;
            }
            h34 h34VarF3 = ym8.f((h34) it3.next(), "toggleButtonRenderer");
            Boolean boolValueOf = (h34VarF3 == null || (strX = ym8.x(ym8.f(h34VarF3, "defaultIcon", "iconType"))) == null || !zp8.N(strX, "BOOKMARK", false)) ? null : Boolean.valueOf(String.valueOf(ym8.f(h34VarF3, "isToggled")).equals("true"));
            if (boolValueOf != null) {
                bool = boolValueOf;
                break;
            }
        }
        String strY3 = ym8.y(ym8.f(h34VarF2, "subtitle"));
        if (strY3 == null) {
            strY3 = ym8.y(ym8.f(h34VarF2, "secondSubtitle"));
        }
        String str5 = strY3;
        Integer numB = c14.b(ym8.y(ym8.f(h34VarF2, "secondSubtitle")));
        if (numB == null) {
            numB = c14.b(str5);
        }
        return new zm6(new nj6(str2, str4, fvVar, arrayList, str5, true, numB), ym8.y(ym8.f(h34VarF2, "description", "musicDescriptionShelfRenderer", "description")), arrayList3, c76.b(h34VarF), bool);
    }

    @Override // defpackage.sj5
    public Object a(LinkedHashMap linkedHashMap, fk1 fk1Var) {
        return ((sj5) this.Y).a(linkedHashMap, fk1Var);
    }

    public Object a0(String str, h13 h13Var, fk1 fk1Var) throws v4a {
        wq3 wq3Var = (wq3) this.X;
        if (wq3Var.c()) {
            return wq3.b(wq3Var, (v21) this.Z, str, null, true, null, h13Var, fk1Var, 20);
        }
        throw new v4a(401, str.concat(" needs a signed-in account"));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable a1(String str, fk1 fk1Var) {
        b4a b4aVar;
        if (fk1Var instanceof b4a) {
            b4aVar = (b4a) fk1Var;
            int i = b4aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                b4aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                b4aVar = new b4a(this, fk1Var);
            }
        }
        b4a b4aVar2 = b4aVar;
        Object objB = b4aVar2.h0;
        int i2 = b4aVar2.j0;
        if (i2 == 0) {
            x32.R(objB);
            wq3 wq3Var = (wq3) this.X;
            v21 v21Var = (v21) this.Z;
            Map mapI0 = q65.i0(new g76("continuation", str), new g76("ctoken", str), new g76("type", "next"));
            b4aVar2.j0 = 1;
            objB = wq3.b(wq3Var, v21Var, "browse", mapI0, true, null, null, b4aVar2, 48);
            jm1 jm1Var = jm1.X;
            if (objB == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objB);
        }
        h34 h34Var = (h34) objB;
        h34Var.getClass();
        h34 h34VarF = ym8.f(h34Var, "continuationContents", "musicShelfContinuation");
        List listR = ym8.r(ym8.f(h34VarF, "contents"));
        ArrayList arrayList = new ArrayList();
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            sp5 sp5VarA = c14.a((h34) it.next());
            oc9 oc9Var = sp5VarA instanceof oc9 ? (oc9) sp5VarA : null;
            if (oc9Var != null) {
                arrayList.add(oc9Var);
            }
        }
        ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            arrayList2.add(oc9.b((oc9) obj, null, null, null, null, null, null, null, null, 130047));
        }
        return new g76(arrayList2, c76.b(h34VarF));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable b0(fk1 fk1Var) throws v4a {
        d3a d3aVar;
        String str;
        String strX;
        String strX2;
        t5 t5Var;
        h34 h34VarJ;
        if (fk1Var instanceof d3a) {
            d3aVar = (d3a) fk1Var;
            int i = d3aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                d3aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                d3aVar = new d3a(this, fk1Var);
            }
        }
        Object objA0 = d3aVar.h0;
        int i2 = d3aVar.j0;
        if (i2 == 0) {
            x32.R(objA0);
            d3aVar.j0 = 1;
            objA0 = a0("account/accounts_list", new xu9((byte) 26), d3aVar);
            jm1 jm1Var = jm1.X;
            if (objA0 == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objA0);
        }
        h34 h34Var = (h34) objA0;
        h34Var.getClass();
        ArrayList arrayList = new ArrayList();
        ym8.i("accountItem", arrayList, h34Var);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            h34 h34Var2 = (h34) obj;
            String strY = ym8.y(ym8.f(h34Var2, "accountName"));
            if (strY == null) {
                t5Var = null;
            } else {
                List listR = ym8.r(ym8.f(h34Var2, "serviceEndpoint", "selectActiveIdentityEndpoint", "supportedTokens"));
                Iterator it = listR.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str = null;
                        break;
                    }
                    String strX3 = ym8.x(ym8.f((h34) it.next(), "pageIdToken", "pageId"));
                    if (strX3 != null) {
                        str = strX3;
                        break;
                    }
                }
                Iterator it2 = listR.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        strX = null;
                        break;
                    }
                    strX = ym8.x(ym8.f((h34) it2.next(), "datasyncIdToken", "datasyncIdToken"));
                    if (strX != null) {
                        break;
                    }
                }
                if (strX == null && (strX = ym8.x((h34VarJ = ym8.j(h34Var2, "datasyncIdToken")))) == null) {
                    strX = ym8.x(ym8.f(h34VarJ, "datasyncIdToken"));
                }
                String str2 = strX;
                Iterator it3 = listR.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        strX2 = null;
                        break;
                    }
                    strX2 = ym8.x(ym8.f((h34) it3.next(), "accountSigninToken", "signinUrl"));
                    if (strX2 != null) {
                        break;
                    }
                }
                if (strX2 == null) {
                    strX2 = ym8.x(ym8.j(h34Var2, "signinUrl"));
                }
                String str3 = strX2;
                String strY2 = ym8.y(ym8.f(h34Var2, "channelHandle"));
                String strY3 = ym8.y(ym8.f(h34Var2, "accountByline"));
                ArrayList arrayListR = c14.r(ym8.f(h34Var2, "accountPhoto", "thumbnails"));
                Boolean boolK = ym8.k(ym8.f(h34Var2, "isSelected"));
                boolean zBooleanValue = boolK != null ? boolK.booleanValue() : false;
                Boolean boolK2 = ym8.k(ym8.f(h34Var2, "hasChannel"));
                t5Var = new t5(strY, strY2, strY3, arrayListR, zBooleanValue, boolK2 != null ? boolK2.booleanValue() : true, str, str2, str3);
            }
            if (t5Var != null) {
                arrayList2.add(t5Var);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            t5 t5Var2 = (t5) obj2;
            String str4 = t5Var2.g;
            if (str4 == null && (str4 = t5Var2.h) == null) {
                str4 = t5Var2.a;
            }
            if (hashSet.add(str4)) {
                arrayList3.add(obj2);
            }
        }
        return arrayList3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b1() {
        int size;
        int i;
        ThreadPoolExecutor threadPoolExecutor;
        byte[] bArr = zn9.a;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = ((ArrayDeque) this.Y).iterator();
                it.getClass();
                while (it.hasNext()) {
                    b77 b77Var = (b77) it.next();
                    if (((ArrayDeque) this.Z).size() >= 64) {
                        break;
                    }
                    if (b77Var.Y.get() < 5) {
                        it.remove();
                        b77Var.Y.incrementAndGet();
                        arrayList.add(b77Var);
                        ((ArrayDeque) this.Z).add(b77Var);
                    }
                }
                synchronized (this) {
                    ((ArrayDeque) this.Z).size();
                    ((ArrayDeque) this.h0).size();
                }
                size = arrayList.size();
                for (i = 0; i < size; i++) {
                    b77 b77Var2 = (b77) arrayList.get(i);
                    synchronized (this) {
                        threadPoolExecutor = (ThreadPoolExecutor) this.X;
                        if (threadPoolExecutor == null) {
                            ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new xn9(zn9.g + " Dispatcher", false));
                            this.X = threadPoolExecutor2;
                            threadPoolExecutor = threadPoolExecutor2;
                        }
                    }
                    b77Var2.getClass();
                    e77 e77Var = b77Var2.Z;
                    aj0 aj0Var = e77Var.X.X;
                    byte[] bArr2 = zn9.a;
                    try {
                        try {
                            threadPoolExecutor.execute(b77Var2);
                        } catch (Throwable th) {
                            e77Var.X.X.p0(b77Var2);
                            throw th;
                        }
                    } catch (RejectedExecutionException e) {
                        InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                        interruptedIOException.initCause(e);
                        e77Var.i(interruptedIOException);
                        b77Var2.X.y(e77Var, interruptedIOException);
                        e77Var.X.X.p0(b77Var2);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        size = arrayList.size();
        while (i < size) {
        }
    }

    @Override // defpackage.uo9
    public long c(wo woVar, wo woVar2, wo woVar3) {
        int iB = woVar.b();
        long jMax = 0;
        for (int i = 0; i < iB; i++) {
            jMax = Math.max(jMax, ((xo) this.X).get(i).b(woVar.a(i), woVar2.a(i), woVar3.a(i)));
        }
        return jMax;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object c0(fk1 fk1Var) {
        e3a e3aVar;
        if (fk1Var instanceof e3a) {
            e3aVar = (e3a) fk1Var;
            int i = e3aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                e3aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                e3aVar = new e3a(this, fk1Var);
            }
        }
        e3a e3aVar2 = e3aVar;
        Object objB = e3aVar2.h0;
        jm1 jm1Var = jm1.X;
        int i2 = e3aVar2.j0;
        if (i2 == 0) {
            x32.R(objB);
            wq3 wq3Var = (wq3) this.X;
            v21 v21Var = (v21) this.Z;
            boolean z = wq3Var.i;
            xu9 xu9Var = new xu9((byte) 24);
            e3aVar2.j0 = 1;
            objB = wq3.b(wq3Var, v21Var, "browse", null, z, null, xu9Var, e3aVar2, 20);
            if (objB == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objB);
        }
        return n72.M((h34) objB);
    }

    public void c1(du6 du6Var, Object obj) {
        du6Var.getClass();
        rr5.Y((ck1) this.Y, null, null, new ys5(this, du6Var, obj, null, (byte) 13), 3);
    }

    @Override // defpackage.sj5
    public Object d(fk1 fk1Var) {
        return ((sj5) this.Y).d(fk1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tx0 d0(String str) {
        lg0 lg0VarS0;
        mk9 mk9VarB;
        tx0 ox0Var;
        String str2 = (String) this.Z;
        String str3 = (String) this.h0;
        hr7 hr7Var = hr7.a;
        if (hr7Var.c("server.update.latest") == null) {
            return sx0.a;
        }
        String strC = hr7Var.c("server.update.latest");
        String strJ = null;
        if (strC != null && ok9.b.d(str3)) {
            strJ = um2.j(rp8.G0(str2, '/'), strC, str3);
        }
        px0 px0Var = px0.a;
        if (strJ != null) {
            r81 r81Var = new r81((byte) 14);
            r81Var.P(strJ);
            r81Var.t();
            r81Var.z("Accept", "application/json");
            r81Var.z("User-Agent", (String) this.Y);
            if (str != null && !rp8.e0(str)) {
                r81Var.z("If-None-Match", str);
            }
            try {
                kg7 kg7VarE = new e77((sy5) this.X, r81Var.m(), false).e();
                try {
                    int i = kg7VarE.h0;
                    if (i != 200) {
                        ox0Var = i != 204 ? i != 304 ? px0Var : rx0.a : qx0.a;
                    } else {
                        t77 t77Var = kg7VarE.k0;
                        if (t77Var != null && (lg0VarS0 = t77Var.s0()) != null) {
                            lg0VarS0.Z(65537L);
                            if (lg0VarS0.c().Y <= 65536 && (mk9VarB = ok9.b(lg0VarS0.c().N(), str2, str3)) != null) {
                                ox0Var = new ox0(mk9VarB, kg7.d(kg7VarE, "ETag"));
                            }
                        }
                    }
                    kg7VarE.close();
                    return ox0Var;
                } finally {
                }
            } catch (IOException | RuntimeException unused) {
            }
        }
        return px0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object d1(String str, String str2, String str3, ek1 ek1Var) {
        c4a c4aVar;
        String str4;
        String str5;
        Iterator it;
        oc9 oc9VarN;
        oc9 oc9VarN2;
        ea9 ea9Var;
        if (ek1Var instanceof c4a) {
            c4aVar = (c4a) ek1Var;
            int i = c4aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                c4aVar = new c4a(this, ek1Var);
            }
        }
        c4a c4aVar2 = c4aVar;
        Object objB = c4aVar2.h0;
        int i2 = c4aVar2.j0;
        if (i2 == 0) {
            x32.R(objB);
            wq3 wq3Var = (wq3) this.X;
            v21 v21Var = (v21) this.Z;
            jl4 jl4Var = new jl4(str, str2, str3, (byte) 2);
            c4aVar2.j0 = 1;
            objB = wq3.b(wq3Var, v21Var, "next", null, false, null, jl4Var, c4aVar2, 28);
            jm1 jm1Var = jm1.X;
            if (objB == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objB);
        }
        h34 h34Var = (h34) objB;
        List list = c76.a;
        h34Var.getClass();
        List listR = ym8.r(ym8.f(h34Var, "contents", "singleColumnMusicWatchNextResultsRenderer", "tabbedRenderer", "watchNextTabbedResultsRenderer", "tabs"));
        h34 h34VarF = ym8.f((h34) i81.L0(listR), "tabRenderer", "content", "musicQueueRenderer", "content", "playlistPanelRenderer");
        List listR2 = ym8.r(ym8.f(h34VarF, "contents"));
        ArrayList arrayList = new ArrayList();
        Iterator it2 = listR2.iterator();
        while (it2.hasNext()) {
            sp5 sp5VarA = c14.a((h34) it2.next());
            oc9 oc9Var = sp5VarA instanceof oc9 ? (oc9) sp5VarA : null;
            if (oc9Var != null) {
                arrayList.add(oc9Var);
            }
        }
        Iterator it3 = listR2.iterator();
        int i3 = 0;
        while (true) {
            if (!it3.hasNext()) {
                i3 = -1;
                break;
            }
            h34 h34Var2 = (h34) it3.next();
            h34 h34VarF2 = ym8.f(h34Var2, "playlistPanelVideoRenderer");
            if (h34VarF2 == null) {
                h34VarF2 = ym8.f(h34Var2, "playlistPanelVideoWrapperRenderer", "primaryRenderer", "playlistPanelVideoRenderer");
            }
            h34 h34VarF3 = ym8.f(h34VarF2, "selected");
            if (tt3.o0(h34VarF3 != null ? h34VarF3.toString() : null, "true")) {
                break;
            }
            i3++;
        }
        Iterator it4 = r55.Q(listR).iterator();
        while (true) {
            os3 os3Var = (os3) it4;
            if (!os3Var.Z) {
                str4 = null;
                break;
            }
            String strD = c76.d(os3Var.nextInt(), listR);
            if (strD == null || !zp8.N(strD, "MPLY", false)) {
                strD = null;
            }
            if (strD != null) {
                str4 = strD;
                break;
            }
        }
        Iterator it5 = r55.Q(listR).iterator();
        while (true) {
            os3 os3Var2 = (os3) it5;
            if (!os3Var2.Z) {
                str5 = null;
                break;
            }
            String strD2 = c76.d(os3Var2.nextInt(), listR);
            if (strD2 == null || !zp8.N(strD2, "MPTR", false)) {
                strD2 = null;
            }
            if (strD2 != null) {
                str5 = strD2;
                break;
            }
        }
        int i4 = i3 >= 0 ? i3 : 0;
        String strX = ym8.x(ym8.f(h34VarF, "playlistId"));
        String strB = c76.b(h34VarF);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it6 = listR2.iterator();
        while (it6.hasNext()) {
            h34 h34VarF4 = ym8.f((h34) it6.next(), "playlistPanelVideoWrapperRenderer");
            if (h34VarF4 != null) {
                h34 h34VarF5 = ym8.f(h34VarF4, "primaryRenderer", "playlistPanelVideoRenderer");
                if (h34VarF5 == null || (oc9VarN = c14.n(h34VarF5)) == null) {
                    it = it6;
                    it6 = it;
                } else {
                    String str6 = oc9VarN.a;
                    for (h34 h34Var3 : ym8.r(ym8.f(h34VarF4, "counterpart"))) {
                        h34 h34VarF6 = ym8.f(h34Var3, "counterpartRenderer", "playlistPanelVideoRenderer");
                        if (h34VarF6 == null || (oc9VarN2 = c14.n(h34VarF6)) == null) {
                            it = it6;
                        } else {
                            it = it6;
                            if (!tt3.o0(oc9VarN2.a, str6)) {
                                List listR3 = ym8.r(ym8.f(h34Var3, "segmentMap", "segment"));
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it7 = listR3.iterator();
                                while (it7.hasNext()) {
                                    h34 h34Var4 = (h34) it7.next();
                                    Iterator it8 = it7;
                                    Long lU = ym8.u(ym8.f(h34Var4, "primaryVideoStartTimeMilliseconds"));
                                    if (lU != null) {
                                        long jLongValue = lU.longValue();
                                        Long lU2 = ym8.u(ym8.f(h34Var4, "counterpartVideoStartTimeMilliseconds"));
                                        if (lU2 != null) {
                                            long jLongValue2 = lU2.longValue();
                                            Long lU3 = ym8.u(ym8.f(h34Var4, "durationMilliseconds"));
                                            if (lU3 != null) {
                                                long jLongValue3 = lU3.longValue();
                                                ea9 ea9Var2 = new ea9(jLongValue, jLongValue2, jLongValue3);
                                                if (jLongValue3 <= 0) {
                                                    ea9Var2 = null;
                                                }
                                                ea9Var = ea9Var2;
                                            } else {
                                                ea9Var = null;
                                            }
                                        }
                                    }
                                    if (ea9Var != null) {
                                        arrayList2.add(ea9Var);
                                    }
                                    it7 = it8;
                                }
                                linkedHashMap.put(str6, new om1(oc9VarN2, i81.k1(arrayList2, new sg5((byte) 4))));
                                it6 = it;
                            }
                        }
                        it6 = it;
                    }
                }
            }
        }
        return new x17(arrayList, i4, strX, strB, str4, str5, linkedHashMap);
    }

    @Override // defpackage.bj0
    public void e(HashMap map) throws e71 {
        try {
            SQLiteDatabase writableDatabase = ((zi8) this.X).getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                F0(writableDatabase);
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    S(writableDatabase, (zi0) it.next());
                }
                writableDatabase.setTransactionSuccessful();
                ((SparseArray) this.Y).clear();
                writableDatabase.endTransaction();
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        } catch (SQLException e) {
            throw new e71(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object e0(String str, fk1 fk1Var) {
        f3a f3aVar;
        String str2;
        if (fk1Var instanceof f3a) {
            f3aVar = (f3a) fk1Var;
            int i = f3aVar.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                f3aVar.k0 = i - Integer.MIN_VALUE;
            } else {
                f3aVar = new f3a(this, fk1Var);
            }
        }
        f3a f3aVar2 = f3aVar;
        Object objE1 = f3aVar2.i0;
        int i2 = f3aVar2.k0;
        if (i2 == 0) {
            x32.R(objE1);
            f3aVar2.h0 = str;
            f3aVar2.k0 = 1;
            objE1 = e1(this, str, null, null, f3aVar2, 14);
            jm1 jm1Var = jm1.X;
            if (objE1 == jm1Var) {
                return jm1Var;
            }
            str2 = str;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = f3aVar2.h0;
            x32.R(objE1);
        }
        om1 om1Var = (om1) ((x17) objE1).g.get(str2);
        if (om1Var != null) {
            ea9 ea9Var = (ea9) i81.L0(om1Var.b);
            if (Math.abs(ea9Var != null ? ea9Var.b - ea9Var.a : 0L) <= 180000) {
                return om1Var;
            }
        }
        return null;
    }

    @Override // defpackage.sj5
    public Object f(ArrayList arrayList, vt8 vt8Var) {
        return ((sj5) this.Y).f(arrayList, vt8Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object f0(String str, String str2, ArrayList arrayList, fk1 fk1Var) throws v4a {
        g3a g3aVar;
        if (fk1Var instanceof g3a) {
            g3aVar = (g3a) fk1Var;
            int i = g3aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                g3aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                g3aVar = new g3a(this, fk1Var);
            }
        }
        Object objA0 = g3aVar.h0;
        int i2 = g3aVar.j0;
        byte b = 1;
        if (i2 == 0) {
            x32.R(objA0);
            h13 qj6Var = new qj6(str, str2, arrayList, b);
            g3aVar.j0 = 1;
            objA0 = a0("playlist/create", qj6Var, g3aVar);
            Object obj = jm1.X;
            if (objA0 == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objA0);
        }
        return ym8.x(ym8.f((x34) objA0, "playlistId"));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable f1(String str, String str2, fk1 fk1Var) {
        d4a d4aVar;
        if (fk1Var instanceof d4a) {
            d4aVar = (d4a) fk1Var;
            int i = d4aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                d4aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                d4aVar = new d4a(this, fk1Var);
            }
        }
        d4a d4aVar2 = d4aVar;
        Object objB = d4aVar2.h0;
        int i2 = d4aVar2.j0;
        if (i2 == 0) {
            x32.R(objB);
            wq3 wq3Var = (wq3) this.X;
            v21 v21Var = (v21) this.Z;
            gd3 gd3Var = new gd3(str, str2, (byte) 6);
            d4aVar2.j0 = 1;
            objB = wq3.b(wq3Var, v21Var, "next", null, false, null, gd3Var, d4aVar2, 28);
            jm1 jm1Var = jm1.X;
            if (objB == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objB);
        }
        h34 h34Var = (h34) objB;
        List list = c76.a;
        h34Var.getClass();
        h34 h34VarF = ym8.f(h34Var, "continuationContents", "playlistPanelContinuation");
        List listR = ym8.r(ym8.f(h34VarF, "contents"));
        ArrayList arrayList = new ArrayList();
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            sp5 sp5VarA = c14.a((h34) it.next());
            oc9 oc9Var = sp5VarA instanceof oc9 ? (oc9) sp5VarA : null;
            if (oc9Var != null) {
                arrayList.add(oc9Var);
            }
        }
        return new g76(arrayList, c76.b(h34VarF));
    }

    @Override // defpackage.sj5
    public Object g(ArrayList arrayList, vt8 vt8Var) {
        return ((sj5) this.Y).g(arrayList, vt8Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object g0(String str, fk1 fk1Var) throws v4a {
        h3a h3aVar;
        if (fk1Var instanceof h3a) {
            h3aVar = (h3a) fk1Var;
            int i = h3aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                h3aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                h3aVar = new h3a(this, fk1Var);
            }
        }
        Object obj = h3aVar.h0;
        int i2 = h3aVar.j0;
        if (i2 == 0) {
            x32.R(obj);
            h13 ub8Var = new ub8(str, (byte) 26);
            h3aVar.j0 = 1;
            Object objA0 = a0("playlist/delete", ub8Var, h3aVar);
            Object obj2 = jm1.X;
            if (objA0 == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object g1(String str, Boolean bool, fk1 fk1Var) throws v4a {
        e4a e4aVar;
        String str2;
        if (fk1Var instanceof e4a) {
            e4aVar = (e4a) fk1Var;
            int i = e4aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                e4aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                e4aVar = new e4a(this, fk1Var);
            }
        }
        Object obj = e4aVar.h0;
        int i2 = e4aVar.j0;
        if (i2 == 0) {
            x32.R(obj);
            if (tt3.o0(bool, Boolean.TRUE)) {
                str2 = "like/like";
            } else if (tt3.o0(bool, Boolean.FALSE)) {
                str2 = "like/removelike";
            } else {
                if (bool != null) {
                    k91.d();
                    return null;
                }
                str2 = "like/dislike";
            }
            h13 w2aVar = new w2a(str, (byte) 0);
            e4aVar.j0 = 1;
            Object objA0 = a0(str2, w2aVar, e4aVar);
            Object obj2 = jm1.X;
            if (objA0 == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return Boolean.TRUE;
    }

    @Override // defpackage.sj5
    public Object h(List list, vt8 vt8Var) {
        return ((sj5) this.Y).h(list, vt8Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object h0(String str, fk1 fk1Var) throws v4a {
        i3a i3aVar;
        if (fk1Var instanceof i3a) {
            i3aVar = (i3a) fk1Var;
            int i = i3aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                i3aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                i3aVar = new i3a(this, fk1Var);
            }
        }
        Object obj = i3aVar.h0;
        int i2 = i3aVar.j0;
        if (i2 == 0) {
            x32.R(obj);
            h13 ub8Var = new ub8(str, (byte) 27);
            i3aVar.j0 = 1;
            Object objA0 = a0("music/delete_privately_owned_entity", ub8Var, i3aVar);
            Object obj2 = jm1.X;
            if (objA0 == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object h1(String str, boolean z, fk1 fk1Var) throws v4a {
        f4a f4aVar;
        if (fk1Var instanceof f4a) {
            f4aVar = (f4a) fk1Var;
            int i = f4aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                f4aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                f4aVar = new f4a(this, fk1Var);
            }
        }
        Object obj = f4aVar.h0;
        int i2 = f4aVar.j0;
        if (i2 == 0) {
            x32.R(obj);
            String strM0 = rp8.m0(rp8.m0(str, "VL"), "MPSP");
            String str2 = z ? "like/like" : "like/removelike";
            h13 ub8Var = new ub8(strM0, (byte) 28);
            f4aVar.j0 = 1;
            Object objA0 = a0(str2, ub8Var, f4aVar);
            Object obj2 = jm1.X;
            if (objA0 == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return Boolean.TRUE;
    }

    @Override // defpackage.bj0
    public void i(zi0 zi0Var, boolean z) {
        SparseArray sparseArray = (SparseArray) this.Y;
        int i = zi0Var.a;
        if (z) {
            sparseArray.delete(i);
        } else {
            sparseArray.put(i, null);
        }
    }

    public void i0(vt5 vt5Var, rt5 rt5Var) {
        wt5 wt5Var = (wt5) this.Y;
        if (wt5Var.g != 0) {
            return;
        }
        tt5 tt5VarC = wt5Var.c(-1);
        wt5Var.f = tt5VarC;
        wt5Var.g = -1;
        wt5Var.h = vt5Var;
        if (rt5Var != null) {
            if (tt5VarC != null) {
                tt5VarC.d(rt5Var);
            }
            wt5Var.a.n(null, new yt5(rt5Var));
        }
    }

    public void i1(int i, fn7 fn7Var) {
        SparseArray sparseArray = (SparseArray) this.Y;
        String str = ao9.a;
        w02.K("Exactly one SampleExporter can be added for each track type.", !(sparseArray.indexOfKey(i) >= 0));
        sparseArray.put(i, fn7Var);
    }

    @Override // defpackage.sj5
    public Object j(fk1 fk1Var) {
        return ((sj5) this.Y).j(fk1Var);
    }

    public void j0(jn6 jn6Var, boolean z) {
        yn6 yn6Var = (yn6) this.h0;
        List list = jn6Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((rn6) list.get(i)).c()) {
                w1(jn6Var);
                return;
            }
        }
        yv5 yv5Var = (yv5) this.X;
        if (yv5Var == null) {
            qi0.p("layoutCoordinates not set");
            return;
        }
        e32.L(jn6Var, yv5Var.m0(0L), new z66(this, yn6Var, (byte) 14), false);
        if (((wn6) this.Y) == wn6.Y) {
            if (z) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((rn6) list.get(i2)).a();
                }
            }
            xi xiVar = jn6Var.b;
            if (xiVar != null) {
                xiVar.Y = !yn6Var.d;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object j1(String str, fk1 fk1Var) {
        g4a g4aVar;
        aj0 aj0Var;
        if (fk1Var instanceof g4a) {
            g4aVar = (g4a) fk1Var;
            int i = g4aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                g4aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                g4aVar = new g4a(this, fk1Var);
            }
        }
        g4a g4aVar2 = g4aVar;
        Object objE1 = g4aVar2.h0;
        int i2 = g4aVar2.j0;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objE1);
            g4aVar2.j0 = 1;
            aj0Var = this;
            objE1 = e1(aj0Var, str, null, null, g4aVar2, 14);
            if (objE1 != jm1Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(objE1);
                return objE1;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(objE1);
        aj0Var = this;
        String str2 = ((x17) objE1).f;
        if (str2 == null) {
            return ge2.X;
        }
        g4aVar2.j0 = 2;
        Serializable serializableS1 = aj0Var.s1(str2, null, g4aVar2);
        return serializableS1 == jm1Var ? jm1Var : serializableS1;
    }

    @Override // defpackage.uo9
    public wo k(long j, wo woVar, wo woVar2, wo woVar3) {
        wo woVarC = (wo) this.Z;
        if (woVarC == null) {
            woVarC = woVar3.c();
            this.Z = woVarC;
        }
        int iB = woVarC.b();
        int i = 0;
        while (true) {
            wo woVar4 = (wo) this.Z;
            if (i >= iB) {
                if (woVar4 != null) {
                    return woVar4;
                }
                tt3.N0("velocityVector");
                throw null;
            }
            if (woVar4 == null) {
                tt3.N0("velocityVector");
                throw null;
            }
            long j2 = j;
            woVar4.e(((xo) this.X).get(i).c(woVar.a(i), woVar2.a(i), woVar3.a(i), j2), i);
            i++;
            j = j2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
    
        if (r8 == r2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0065, code lost:
    
        if (r8 == r2) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object k0(fk1 fk1Var) {
        ks1 ks1Var;
        sr1 sr1Var;
        xs1 xs1Var = (xs1) this.h0;
        if (fk1Var instanceof ks1) {
            ks1Var = (ks1) fk1Var;
            int i = ks1Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ks1Var.j0 = i - Integer.MIN_VALUE;
            } else {
                ks1Var = new ks1(this, fk1Var);
            }
        }
        Object objG = ks1Var.h0;
        int i2 = ks1Var.j0;
        ek1 ek1Var = null;
        byte b = 1;
        if (i2 == 0) {
            x32.R(objG);
            List list = (List) this.Z;
            jm1 jm1Var = jm1.X;
            if (list == null || list.isEmpty()) {
                ks1Var.j0 = 1;
                objG = xs1Var.g(false, ks1Var);
            } else {
                n58 n58VarB = xs1Var.b();
                j61 j61Var = new j61(xs1Var, this, ek1Var, b);
                ks1Var.j0 = 2;
                objG = n58VarB.b(j61Var, ks1Var);
            }
            return jm1Var;
        }
        if (i2 == 1) {
            x32.R(objG);
            sr1Var = (sr1) objG;
        } else {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objG);
            sr1Var = (sr1) objG;
        }
        xs1Var.k0.c(sr1Var);
        return dj9.a;
    }

    public void k1(md5 md5Var) {
        synchronized (this.X) {
            try {
                fh1 fh1Var = (fh1) ((ot) this.Z).remove(md5Var);
                if (fh1Var == null) {
                    return;
                }
                ((ot) this.Y).remove(fh1Var.a);
                fh1Var.b.e();
                tc5 tc5Var = (tc5) ((WeakReference) this.h0).get();
                if (tc5Var == null || tc5Var.j()) {
                    return;
                }
                ao9.P(tc5Var.l, new ch1(tc5Var, md5Var, (byte) 0));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.sj5
    public Object l(List list, ek1 ek1Var) {
        return ((sj5) this.Y).l(list, ek1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object l0(String str, List list, fk1 fk1Var) throws v4a {
        j3a j3aVar;
        String strX;
        String strX2;
        if (fk1Var instanceof j3a) {
            j3aVar = (j3a) fk1Var;
            int i = j3aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                j3aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                j3aVar = new j3a(this, fk1Var);
            }
        }
        Object objA0 = j3aVar.h0;
        int i2 = j3aVar.j0;
        if (i2 == 0) {
            x32.R(objA0);
            if (list.isEmpty()) {
                return new tc2(ge2.X, true);
            }
            h13 z5Var = new z5(str, list, (byte) 21);
            j3aVar.j0 = 1;
            objA0 = a0("browse/edit_playlist", z5Var, j3aVar);
            Object obj = jm1.X;
            if (objA0 == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objA0);
        }
        x34 x34Var = (x34) objA0;
        x34Var.getClass();
        String strX3 = ym8.x(ym8.f(x34Var, "status"));
        boolean zEquals = strX3 != null ? strX3.equals("STATUS_SUCCEEDED") : true;
        List listR = ym8.r(ym8.f(x34Var, "playlistEditResults"));
        ArrayList arrayList = new ArrayList();
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            h34 h34VarF = ym8.f((h34) it.next(), "playlistEditVideoAddedResultData");
            g76 g76Var = (h34VarF == null || (strX = ym8.x(ym8.f(h34VarF, "videoId"))) == null || (strX2 = ym8.x(ym8.f(h34VarF, "setVideoId"))) == null) ? null : new g76(strX, strX2);
            if (g76Var != null) {
                arrayList.add(g76Var);
            }
        }
        return new tc2(arrayList, zEquals);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object l1(String str, fk1 fk1Var) {
        h4a h4aVar;
        wq3 wq3Var = (wq3) this.X;
        if (fk1Var instanceof h4a) {
            h4aVar = (h4a) fk1Var;
            int i = h4aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                h4aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                h4aVar = new h4a(this, fk1Var);
            }
        }
        h4a h4aVar2 = h4aVar;
        Object objB = h4aVar2.h0;
        int i2 = h4aVar2.j0;
        byte b = 1;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objB);
            if (!wq3Var.c()) {
                return Boolean.FALSE;
            }
            v21 v21Var = (v21) this.Z;
            w2a w2aVar = new w2a(str, b);
            h4aVar2.j0 = 1;
            objB = wq3.b(wq3Var, v21Var, "player", null, false, null, w2aVar, h4aVar2, 28);
            if (objB != jm1Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(objB);
                return objB;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(objB);
        x34 x34Var = (x34) objB;
        x34Var.getClass();
        String strX = ym8.x(ym8.f(x34Var, "playbackTracking", "videostatsPlaybackUrl", "baseUrl"));
        if (strX == null) {
            return Boolean.FALSE;
        }
        ps3 ps3Var = new ps3(1, 16, 1);
        ArrayList arrayList = new ArrayList(j81.r0(ps3Var, 10));
        Iterator it = ps3Var.iterator();
        while (true) {
            os3 os3Var = (os3) it;
            if (!os3Var.Z) {
                break;
            }
            os3Var.nextInt();
            x57 x57Var = y57.X;
            arrayList.add(new Character("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-_".charAt(y57.Y.e(64))));
        }
        String strK = um2.k(strX, rp8.S(strX, '?') ? "&" : "?", "ver=2&c=WEB_REMIX&cpn=", i81.Q0(arrayList, "", null, null, null, 62));
        h4aVar2.j0 = 2;
        ig5 ig5Var = wq3.j;
        v21 v21Var2 = w21.a;
        String strA = v21Var2.a();
        String strB = v21Var2.b();
        px1 px1Var = w32.a;
        Object objX0 = rr5.x0(mw1.Z, new l5(strK, strB, wq3Var, strA, (ek1) null), h4aVar2);
        return objX0 == jm1Var ? jm1Var : objX0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m0(List list, fk1 fk1Var) throws v4a {
        k3a k3aVar;
        if (fk1Var instanceof k3a) {
            k3aVar = (k3a) fk1Var;
            int i = k3aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                k3aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                k3aVar = new k3a(this, fk1Var);
            }
        }
        Object objA0 = k3aVar.h0;
        int i2 = k3aVar.j0;
        boolean z = true;
        if (i2 == 0) {
            x32.R(objA0);
            if (list.isEmpty()) {
                return Boolean.TRUE;
            }
            h13 kcVar = new kc(list, (byte) 9);
            k3aVar.j0 = 1;
            objA0 = a0("feedback", kcVar, k3aVar);
            Object obj = jm1.X;
            if (objA0 == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objA0);
        }
        h34 h34Var = (h34) objA0;
        h34Var.getClass();
        List listR = ym8.r(ym8.f(h34Var, "feedbackResponses"));
        if (listR.isEmpty()) {
            if (ym8.f(h34Var, "error") != null) {
                z = false;
                break;
            }
        } else if (!listR.isEmpty()) {
            Iterator it = listR.iterator();
            while (it.hasNext()) {
                if (tt3.o0(ym8.k(ym8.f((h34) it.next(), "isProcessed")), Boolean.FALSE)) {
                    z = false;
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m1(String str, fk1 fk1Var) {
        i4a i4aVar;
        if (fk1Var instanceof i4a) {
            i4aVar = (i4a) fk1Var;
            int i = i4aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                i4aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                i4aVar = new i4a(this, fk1Var);
            }
        }
        i4a i4aVar2 = i4aVar;
        Object objB = i4aVar2.h0;
        int i2 = i4aVar2.j0;
        if (i2 == 0) {
            x32.R(objB);
            wq3 wq3Var = (wq3) this.X;
            v21 v21Var = (v21) this.Z;
            ub8 ub8Var = new ub8(str, (byte) 25);
            i4aVar2.j0 = 1;
            objB = wq3.b(wq3Var, v21Var, "navigation/resolve_url", null, false, null, ub8Var, i4aVar2, 20);
            jm1 jm1Var = jm1.X;
            if (objB == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objB);
        }
        return c14.k(ym8.f((x34) objB, "endpoint"));
    }

    @Override // defpackage.sj5
    public Object n(ArrayList arrayList, vt8 vt8Var) {
        return ((sj5) this.Y).n(arrayList, vt8Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0250 A[PHI: r1 r3
      0x0250: PHI (r1v47 boolean) = (r1v27 boolean), (r1v28 boolean) binds: [B:109:0x024e, B:211:0x0250] A[DONT_GENERATE, DONT_INLINE]
      0x0250: PHI (r3v20 java.util.HashSet) = (r3v6 java.util.HashSet), (r3v8 java.util.HashSet) binds: [B:109:0x024e, B:211:0x0250] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object n0(oc9 oc9Var, String str, fk1 fk1Var) throws Throwable {
        l3a l3aVar;
        oc9 oc9Var2;
        oc9 oc9Var3;
        ArrayList arrayList;
        Integer num;
        HashSet hashSet;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int iIntValue;
        boolean z7;
        Integer num2;
        if (fk1Var instanceof l3a) {
            l3aVar = (l3a) fk1Var;
            int i = l3aVar.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                l3aVar.k0 = i - Integer.MIN_VALUE;
            } else {
                l3aVar = new l3a(this, fk1Var);
            }
        }
        Object obj = l3aVar.i0;
        int i2 = l3aVar.k0;
        Throwable th = null;
        if (i2 == 0) {
            x32.R(obj);
            l3aVar.h0 = oc9Var;
            l3aVar.k0 = 1;
            Object objO1 = o1(str, mr7.VIDEOS, false, l3aVar);
            Object obj2 = jm1.X;
            if (objO1 == obj2) {
                return obj2;
            }
            obj = objO1;
            oc9Var2 = oc9Var;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oc9Var2 = l3aVar.h0;
            x32.R(obj);
        }
        ArrayList arrayList2 = ((ur7) obj).b;
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            n81.v0(arrayList3, ((m38) obj3).b);
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj4 = arrayList3.get(i4);
            i4++;
            if (obj4 instanceof oc9) {
                arrayList4.add(obj4);
            }
        }
        Set set = is9.a;
        oc9Var2.getClass();
        Integer num3 = oc9Var2.e;
        String str2 = oc9Var2.b;
        List list = oc9Var2.c;
        ArrayList arrayList5 = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList5.add(rp8.n0(((fv) it.next()).a, " - Topic"));
        }
        ArrayList arrayList6 = new ArrayList();
        int size3 = arrayList5.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj5 = arrayList5.get(i5);
            i5++;
            if (!rp8.e0((String) obj5)) {
                arrayList6.add(obj5);
            }
        }
        boolean zIsEmpty = arrayList6.isEmpty();
        List listK1 = ge2.X;
        if (!zIsEmpty) {
            String str3 = j79.j(str2, arrayList6).a;
            if (str3.length() != 0) {
                HashSet hashSetA = is9.a(str2, arrayList6);
                ArrayList arrayList7 = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    String str4 = ((fv) it2.next()).b;
                    if (str4 != null) {
                        arrayList7.add(str4);
                    }
                }
                Set setX1 = i81.x1(arrayList7);
                ArrayList arrayList8 = new ArrayList();
                int size4 = arrayList4.size();
                int i6 = 0;
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList4.get(i7);
                    i7++;
                    int i8 = i6 + 1;
                    if (i6 < 0) {
                        Throwable th2 = th;
                        r55.l0();
                        throw th2;
                    }
                    oc9 oc9Var4 = (oc9) obj6;
                    Throwable th3 = th;
                    String str5 = oc9Var4.a;
                    List list2 = oc9Var4.c;
                    String str6 = oc9Var4.b;
                    if (tt3.o0(str5, oc9Var2.a) || !oc9Var4.h || oc9Var4.k) {
                        oc9Var3 = oc9Var2;
                        arrayList = arrayList4;
                        num = num3;
                    } else {
                        oc9Var3 = oc9Var2;
                        ArrayList arrayList9 = new ArrayList(j81.r0(list2, 10));
                        Iterator it3 = list2.iterator();
                        while (it3.hasNext()) {
                            arrayList9.add(((fv) it3.next()).a);
                        }
                        ArrayList arrayList10 = new ArrayList();
                        int size5 = arrayList9.size();
                        arrayList = arrayList4;
                        int i9 = 0;
                        while (i9 < size5) {
                            Integer num4 = num3;
                            Object obj7 = arrayList9.get(i9);
                            i9++;
                            if (!rp8.e0((String) obj7)) {
                                arrayList10.add(obj7);
                            }
                            num3 = num4;
                        }
                        num = num3;
                        Map map = j79.a;
                        if (j79.j(str6, i81.b1(arrayList6, arrayList10)).a.equals(str3)) {
                            Set set2 = is9.a;
                            if (is9.a(str6, i81.b1(arrayList6, arrayList10)).equals(hashSetA)) {
                                if (list2.isEmpty()) {
                                    z2 = false;
                                    if (!z2 || j79.l(arrayList6, arrayList10)) {
                                        z3 = z2;
                                    } else {
                                        if (!arrayList6.isEmpty()) {
                                            int size6 = arrayList6.size();
                                            int i10 = 0;
                                            while (i10 < size6) {
                                                Object obj8 = arrayList6.get(i10);
                                                i10++;
                                                String strA = j79.a((String) obj8);
                                                z3 = z2;
                                                if (strA.length() >= 3 && !arrayList10.isEmpty()) {
                                                    int size7 = arrayList10.size();
                                                    int i11 = 0;
                                                    while (i11 < size7) {
                                                        Object obj9 = arrayList10.get(i11);
                                                        i11++;
                                                        int i12 = size7;
                                                        if (j79.g(strA, j79.a((String) obj9)) < 0.8d) {
                                                            size7 = i12;
                                                        }
                                                    }
                                                }
                                                z2 = z3;
                                            }
                                        }
                                        z3 = z2;
                                        z4 = false;
                                        String strH = j79.h(str6);
                                        if (arrayList6.isEmpty()) {
                                            z5 = z4;
                                            hashSet = hashSetA;
                                            z6 = false;
                                            if (!z5 || z6) {
                                                if (num == null && (num2 = oc9Var4.e) != null) {
                                                    iIntValue = num2.intValue() - num.intValue();
                                                } else if (z5) {
                                                    iIntValue = 0;
                                                }
                                                if (iIntValue <= 45 && iIntValue >= -15) {
                                                    Set setX12 = i81.x1(j79.n(j79.e(str6)));
                                                    Set set3 = setX12;
                                                    if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                                                        Iterator it4 = set3.iterator();
                                                        while (true) {
                                                            if (!it4.hasNext()) {
                                                                break;
                                                            }
                                                            if (is9.b.contains((String) it4.next())) {
                                                                if (!z6 || Math.abs(iIntValue) > 4) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                    if (z5) {
                                                        if (z3 || setX12.contains("official")) {
                                                            z = false;
                                                        } else {
                                                            if (!arrayList10.isEmpty()) {
                                                                int size8 = arrayList10.size();
                                                                int i13 = 0;
                                                                while (i13 < size8) {
                                                                    Object obj10 = arrayList10.get(i13);
                                                                    i13++;
                                                                    z = false;
                                                                    if (zp8.F(zp8.L(j79.e((String) obj10), " ", ""), "vevo", false)) {
                                                                    }
                                                                }
                                                            }
                                                            z = false;
                                                            z7 = false;
                                                            int iAbs = (1000 - (Math.abs(iIntValue) * 20)) - (i6 * 5);
                                                            if (z7) {
                                                            }
                                                            if (!z5) {
                                                            }
                                                            if (16 > iIntValue) {
                                                                arrayList8.add(new hs9(oc9Var4, iAbs, (16 > iIntValue || iIntValue >= 46) ? 0L : iIntValue * 1000, !z5));
                                                            }
                                                        }
                                                        z7 = true;
                                                        int iAbs2 = (1000 - (Math.abs(iIntValue) * 20)) - (i6 * 5);
                                                        if (z7) {
                                                        }
                                                        if (!z5) {
                                                        }
                                                    } else {
                                                        z = false;
                                                        z7 = false;
                                                        int iAbs22 = (1000 - (Math.abs(iIntValue) * 20)) - (i6 * 5);
                                                        if (z7) {
                                                            iAbs22 += 80;
                                                        }
                                                        if (!z5) {
                                                            iAbs22 -= 300;
                                                        }
                                                        arrayList8.add(new hs9(oc9Var4, iAbs22, (16 > iIntValue || iIntValue >= 46) ? 0L : iIntValue * 1000, !z5));
                                                    }
                                                }
                                            }
                                        } else {
                                            int size9 = arrayList6.size();
                                            int i14 = 0;
                                            while (i14 < size9) {
                                                Object obj11 = arrayList6.get(i14);
                                                i14++;
                                                String strH2 = j79.h(j79.k((String) obj11));
                                                z5 = z4;
                                                hashSet = hashSetA;
                                                if (strH2.length() >= 2 && j79.c(strH, strH2)) {
                                                    z6 = true;
                                                    break;
                                                }
                                                z4 = z5;
                                                hashSetA = hashSet;
                                            }
                                            z5 = z4;
                                            hashSet = hashSetA;
                                            z6 = false;
                                            if (!z5) {
                                                if (num == null) {
                                                    if (z5) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    z4 = true;
                                    String strH3 = j79.h(str6);
                                    if (arrayList6.isEmpty()) {
                                    }
                                } else {
                                    Iterator it5 = list2.iterator();
                                    while (it5.hasNext()) {
                                        String str7 = ((fv) it5.next()).b;
                                        if (str7 != null && setX1.contains(str7)) {
                                            z2 = true;
                                            break;
                                        }
                                    }
                                    z2 = false;
                                    if (z2) {
                                        z3 = z2;
                                        z4 = true;
                                        String strH32 = j79.h(str6);
                                        if (arrayList6.isEmpty()) {
                                        }
                                    }
                                }
                            }
                            z = false;
                        }
                        oc9Var2 = oc9Var3;
                        arrayList4 = arrayList;
                        th = th3;
                        i6 = i8;
                        num3 = num;
                        hashSetA = hashSet;
                    }
                    hashSet = hashSetA;
                    z = false;
                    oc9Var2 = oc9Var3;
                    arrayList4 = arrayList;
                    th = th3;
                    i6 = i8;
                    num3 = num;
                    hashSetA = hashSet;
                }
                listK1 = i81.k1(arrayList8, new sp7((byte) 23));
            }
        }
        return (hs9) i81.L0(listK1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r2v3, types: [mr5] */
    /* JADX WARN: Type inference failed for: r9v0, types: [aj0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object n1(fk1 fk1Var) throws Throwable {
        nm7 nm7Var;
        or5 or5Var;
        Throwable th;
        mr5 mr5Var;
        ed1 ed1Var = (ed1) this.Y;
        if (fk1Var instanceof nm7) {
            nm7Var = (nm7) fk1Var;
            int i = nm7Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                nm7Var.k0 = i - Integer.MIN_VALUE;
            } else {
                nm7Var = new nm7(this, fk1Var);
            }
        }
        Object obj = nm7Var.i0;
        int i2 = nm7Var.k0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        try {
            if (i2 == 0) {
                x32.R(obj);
                if (ed1Var.V()) {
                    return dj9Var;
                }
                or5Var = (or5) this.X;
                nm7Var.h0 = or5Var;
                nm7Var.k0 = 1;
                if (or5Var.d(nm7Var) != jm1Var) {
                }
                return jm1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mr5Var = nm7Var.h0;
                try {
                    x32.R(obj);
                    ed1Var.X(dj9Var);
                    mr5Var.j(null);
                    return dj9Var;
                } catch (Throwable th2) {
                    th = th2;
                    mr5Var.j(null);
                    throw th;
                }
            }
            ?? r2 = nm7Var.h0;
            x32.R(obj);
            or5Var = r2;
            if (ed1Var.V()) {
                or5Var.j(null);
                return dj9Var;
            }
            nm7Var.h0 = or5Var;
            nm7Var.k0 = 2;
            if (k0(nm7Var) != jm1Var) {
                mr5Var = or5Var;
                ed1Var.X(dj9Var);
                mr5Var.j(null);
                return dj9Var;
            }
            return jm1Var;
        } catch (Throwable th3) {
            or5 or5Var2 = or5Var;
            th = th3;
            mr5Var = or5Var2;
            mr5Var.j(null);
            throw th;
        }
    }

    @Override // defpackage.sj5
    public Object o(List list, fk1 fk1Var) {
        return ((sj5) this.Y).o(list, fk1Var);
    }

    public void o0(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        b1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r0v34, types: [int] */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r0v52 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object o1(String str, mr7 mr7Var, boolean z, fk1 fk1Var) {
        j4a j4aVar;
        Iterator it;
        boolean z2;
        boolean z3;
        nj6 nj6Var;
        sp5 ytVar;
        Object obj;
        sp5 sp5Var;
        if (fk1Var instanceof j4a) {
            j4aVar = (j4a) fk1Var;
            int i = j4aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                j4aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                j4aVar = new j4a(this, fk1Var);
            }
        }
        j4a j4aVar2 = j4aVar;
        Object objB = j4aVar2.h0;
        int i2 = j4aVar2.j0;
        sp5 sp5Var2 = null;
        if (i2 == 0) {
            x32.R(objB);
            wq3 wq3Var = (wq3) this.X;
            v21 v21Var = (v21) this.Z;
            rm8 rm8Var = new rm8((Object) str, (Object) mr7Var, (byte) 29);
            j4aVar2.j0 = 1;
            objB = wq3.b(wq3Var, v21Var, "search", null, z, null, rm8Var, j4aVar2, 20);
            jm1 jm1Var = jm1.X;
            if (objB == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objB);
        }
        h34 h34Var = (h34) objB;
        List list = c76.a;
        h34Var.getClass();
        boolean z4 = false;
        List listR = ym8.r(ym8.f(h34Var, "contents", "tabbedSearchResultsRenderer", "tabs", 0, "tabRenderer", "content", "sectionListRenderer", "contents"));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listR.iterator();
        sp5 sp5Var3 = null;
        while (it2.hasNext()) {
            h34 h34Var2 = (h34) it2.next();
            h34 h34VarF = ym8.f(h34Var2, "musicCardShelfRenderer");
            if (h34VarF != null) {
                h34 h34VarF2 = ym8.f(h34VarF, "title", "runs", 0);
                String strY = ym8.y(ym8.f(h34VarF, "title"));
                if (strY == null) {
                    it = it2;
                    sp5Var3 = sp5Var2;
                    z3 = z4 ? 1 : 0;
                } else {
                    w30 w30VarO = c14.o(ym8.w(ym8.f(h34VarF, "subtitle")));
                    ArrayList arrayList3 = (ArrayList) w30VarO.a;
                    ArrayList arrayListS = c14.s(h34VarF);
                    qy8 qy8VarQ = c14.q(ym8.f(h34VarF2, "navigationEndpoint"));
                    if (qy8VarQ == null) {
                        qy8VarQ = c14.q(ym8.f(h34VarF, "onTap"));
                    }
                    if (qy8VarQ instanceof ny8) {
                        ny8 ny8Var = (ny8) qy8VarQ;
                        String str2 = ny8Var.c;
                        String str3 = ny8Var.a;
                        if (str3 != null) {
                            ad adVar = (ad) w30VarO.b;
                            if (adVar == null) {
                                adVar = (ad) w30VarO.f;
                            }
                            Integer num = (Integer) w30VarO.d;
                            boolean z5 = (str2 == null || str2.equals("MUSIC_VIDEO_TYPE_ATV") || str2.equals("MUSIC_VIDEO_TYPE_PODCAST_EPISODE")) ? z4 ? 1 : 0 : true;
                            ArrayList arrayList4 = (ArrayList) w30VarO.c;
                            int size = arrayList4.size();
                            int i3 = z4 ? 1 : 0;
                            boolean z6 = z4;
                            while (true) {
                                if (i3 >= size) {
                                    it = it2;
                                    obj = null;
                                    break;
                                }
                                obj = arrayList4.get(i3);
                                i3++;
                                ?? r12 = (String) obj;
                                it = it2;
                                for (?? r0 = z6; r0 < r12.length(); r0++) {
                                    if (Character.isDigit(r12.charAt(r0))) {
                                        break;
                                    }
                                }
                                it2 = it;
                                z6 = false;
                            }
                            ytVar = new oc9(str3, strY, arrayList3, adVar, num, arrayListS, false, z5, null, (String) obj, tt3.o0(str2, "MUSIC_VIDEO_TYPE_PODCAST_EPISODE"), null, null, 129344);
                            sp5Var3 = ytVar;
                            z3 = false;
                        } else {
                            it = it2;
                            z3 = z4 ? 1 : 0;
                            sp5Var3 = null;
                        }
                    } else {
                        it = it2;
                        if (qy8VarQ instanceof my8) {
                            my8 my8Var = (my8) qy8VarQ;
                            String str4 = my8Var.a;
                            if (c14.j(my8Var)) {
                                ytVar = new nj6(str4, strY, (fv) i81.L0(arrayList3), (List) arrayListS, (String) null, true, (Integer) null, 80);
                            } else if (c14.f(my8Var)) {
                                ytVar = new bc(str4, strY, arrayList3, (Integer) w30VarO.e, arrayListS, null, 224);
                            } else if (c14.g(my8Var)) {
                                ytVar = new yt(str4, strY, arrayListS, ym8.y(ym8.f(h34VarF, "subtitle")), tt3.o0(my8Var.b, "MUSIC_PAGE_TYPE_USER_CHANNEL"));
                            } else {
                                z3 = false;
                                if (zp8.N(str4, "VL", false)) {
                                    nj6Var = new nj6(rp8.m0(str4, "VL"), strY, (fv) i81.L0(arrayList3), (List) arrayListS, (String) null, false, (Integer) null, 112);
                                    sp5Var3 = nj6Var;
                                }
                                sp5Var3 = null;
                            }
                            sp5Var3 = ytVar;
                            z3 = false;
                        } else {
                            z3 = false;
                            if (qy8VarQ instanceof oy8) {
                                nj6Var = new nj6(((oy8) qy8VarQ).a, strY, (fv) i81.L0(arrayList3), (List) arrayListS, (String) null, false, (Integer) null, 112);
                                sp5Var3 = nj6Var;
                            } else {
                                if (qy8VarQ != null) {
                                    k91.d();
                                    return null;
                                }
                                sp5Var3 = null;
                            }
                        }
                    }
                }
                List listR2 = ym8.r(ym8.f(h34VarF, "contents"));
                ArrayList arrayList5 = new ArrayList();
                Iterator it3 = listR2.iterator();
                while (it3.hasNext()) {
                    sp5 sp5VarA = c14.a((h34) it3.next());
                    if (sp5VarA != null) {
                        arrayList5.add(sp5VarA);
                    }
                }
                if (arrayList5.isEmpty()) {
                    sp5Var = null;
                } else {
                    sp5Var = null;
                    arrayList.add(new m38(60, ym8.y(ym8.f(h34VarF, "header", "musicCardShelfHeaderBasicRenderer", "title")), false ? 1 : 0, arrayList5));
                }
                z2 = z3;
                sp5Var2 = sp5Var;
            } else {
                it = it2;
                boolean z7 = z4 ? 1 : 0;
                h34 h34VarF3 = ym8.f(h34Var2, "itemSectionRenderer");
                if (h34VarF3 != null) {
                    List listR3 = ym8.r(ym8.f(h34VarF3, "contents"));
                    ArrayList arrayList6 = new ArrayList();
                    Iterator it4 = listR3.iterator();
                    while (it4.hasNext()) {
                        sp5 sp5VarA2 = c14.a((h34) it4.next());
                        if (sp5VarA2 != null) {
                            arrayList6.add(sp5VarA2);
                        }
                    }
                    n81.v0(arrayList2, arrayList6);
                } else {
                    m38 m38VarF = c76.f(h34Var2);
                    if (m38VarF != null) {
                        arrayList.add(m38VarF);
                    }
                }
                z2 = z7;
                sp5Var2 = null;
            }
            it2 = it;
            z4 = z2;
        }
        if (!arrayList2.isEmpty()) {
            String str5 = null;
            arrayList.add(new m38(60, str5, str5, arrayList2));
        }
        return new ur7(sp5Var3, arrayList);
    }

    @Override // defpackage.sj5
    public Object p(fk1 fk1Var) {
        return ((sj5) this.Y).p(fk1Var);
    }

    public void p0(b77 b77Var) {
        b77Var.Y.decrementAndGet();
        o0((ArrayDeque) this.Z, b77Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object p1(String str, boolean z, fk1 fk1Var) {
        k4a k4aVar;
        if (fk1Var instanceof k4a) {
            k4aVar = (k4a) fk1Var;
            int i = k4aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                k4aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                k4aVar = new k4a(this, fk1Var);
            }
        }
        k4a k4aVar2 = k4aVar;
        Object objB = k4aVar2.h0;
        int i2 = k4aVar2.j0;
        String str2 = null;
        if (i2 == 0) {
            x32.R(objB);
            wq3 wq3Var = (wq3) this.X;
            v21 v21Var = (v21) this.Z;
            Map mapI0 = q65.i0(new g76("continuation", str), new g76("ctoken", str), new g76("type", "next"));
            k4aVar2.j0 = 1;
            objB = wq3.b(wq3Var, v21Var, "search", mapI0, z, null, null, k4aVar2, 48);
            jm1 jm1Var = jm1.X;
            if (objB == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objB);
        }
        h34 h34Var = (h34) objB;
        List list = c76.a;
        h34Var.getClass();
        h34 h34VarF = ym8.f(h34Var, "continuationContents", "musicShelfContinuation");
        List listR = ym8.r(ym8.f(h34VarF, "contents"));
        ArrayList arrayList = new ArrayList();
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            sp5 sp5VarA = c14.a((h34) it.next());
            if (sp5VarA != null) {
                arrayList.add(sp5VarA);
            }
        }
        return new m38(52, str2, c76.b(h34VarF), arrayList);
    }

    @Override // defpackage.bj0
    public void q(zi0 zi0Var) {
        ((SparseArray) this.Y).put(zi0Var.a, zi0Var);
    }

    public js2 q0(du6 du6Var) {
        du6Var.getClass();
        return l80.F(new kt2(((is1) ((cj4) this.X).X).j(), du6Var, (byte) 5));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object q1(du6 du6Var, Object obj, ek1 ek1Var) {
        xu6 xu6Var;
        if (ek1Var instanceof xu6) {
            xu6Var = (xu6) ek1Var;
            int i = xu6Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                xu6Var.j0 = i - Integer.MIN_VALUE;
            } else {
                xu6Var = new xu6(this, ek1Var);
            }
        }
        Object obj2 = xu6Var.h0;
        int i2 = xu6Var.j0;
        byte b = 1;
        ek1 ek1Var2 = null;
        if (i2 == 0) {
            x32.R(obj2);
            cj4 cj4Var = (cj4) this.X;
            ht6 ht6Var = new ht6(du6Var, obj, ek1Var2, b);
            xu6Var.j0 = 1;
            Object objT = cj4Var.t(new eu6(ht6Var, ek1Var2, b), xu6Var);
            jm1 jm1Var = jm1.X;
            if (objT == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj2);
        }
        return dj9.a;
    }

    @Override // defpackage.sj5
    public Object r(ArrayList arrayList, vt8 vt8Var) {
        return ((sj5) this.Y).r(arrayList, vt8Var);
    }

    public void r0(fh1 fh1Var) {
        tc5 tc5Var = (tc5) ((WeakReference) this.h0).get();
        if (tc5Var == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        while (atomicBoolean.get()) {
            atomicBoolean.set(false);
            eh1 eh1Var = (eh1) fh1Var.c.poll();
            if (eh1Var == null) {
                fh1Var.f = false;
                return;
            }
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(true);
            aj0 aj0Var = this;
            ao9.P(tc5Var.l, new vp2(tc5Var, this.v0(fh1Var.a), new dh1(aj0Var, eh1Var, atomicBoolean2, fh1Var, atomicBoolean)));
            atomicBoolean2.set(false);
            this = aj0Var;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
    
        if (r9 == r7) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
    
        if (r9 == r7) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b4, code lost:
    
        if (r9 != r7) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object r1(fk1 fk1Var, String str, String str2, boolean z) throws v4a {
        l4a l4aVar;
        tc2 tc2Var;
        Object next;
        if (fk1Var instanceof l4a) {
            l4aVar = (l4a) fk1Var;
            int i = l4aVar.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                l4aVar.l0 = i - Integer.MIN_VALUE;
            } else {
                l4aVar = new l4a(this, fk1Var);
            }
        }
        Object objX0 = l4aVar.j0;
        int i2 = l4aVar.l0;
        Object obj = jm1.X;
        if (i2 == 0) {
            x32.R(objX0);
            if (z) {
                List listY = r55.Y(new zj6(str));
                l4aVar.h0 = null;
                l4aVar.i0 = z;
                l4aVar.l0 = 1;
                objX0 = l0("SE", listY, l4aVar);
            } else if (str2 == null) {
                l4aVar.h0 = str;
                l4aVar.i0 = z;
                l4aVar.l0 = 2;
                objX0 = X0("SE", 60, l4aVar);
            } else {
                List listY2 = r55.Y(new ck6(str, str2));
                l4aVar.h0 = null;
                l4aVar.i0 = z;
                l4aVar.l0 = 3;
                objX0 = l0("SE", listY2, l4aVar);
            }
            return obj;
        }
        if (i2 == 1) {
            x32.R(objX0);
            tc2Var = (tc2) objX0;
        } else if (i2 == 2) {
            z = l4aVar.i0;
            str = l4aVar.h0;
            x32.R(objX0);
            Iterator it = ((Iterable) ((g76) objX0).Y).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (tt3.o0(((oc9) next).a, str)) {
                    break;
                }
            }
            oc9 oc9Var = (oc9) next;
            str2 = oc9Var != null ? oc9Var.i : null;
            if (str2 == null) {
                return Boolean.FALSE;
            }
            List listY22 = r55.Y(new ck6(str, str2));
            l4aVar.h0 = null;
            l4aVar.i0 = z;
            l4aVar.l0 = 3;
            objX0 = l0("SE", listY22, l4aVar);
        } else {
            if (i2 != 3) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objX0);
            tc2Var = (tc2) objX0;
        }
        return Boolean.valueOf(tc2Var.a);
    }

    @Override // defpackage.sj5
    public Object s(ArrayList arrayList, vt8 vt8Var) {
        return ((sj5) this.Y).s(arrayList, vt8Var);
    }

    public void s0(final md5 md5Var) {
        synchronized (this.X) {
            try {
                fh1 fh1Var = (fh1) ((ot) this.Z).get(md5Var);
                if (fh1Var == null) {
                    return;
                }
                final jh6 jh6Var = fh1Var.g;
                fh1Var.g = jh6.b;
                fh1Var.c.add(new eh1(md5Var, jh6Var) { // from class: bh1
                    public final /* synthetic */ md5 b;

                    @Override // defpackage.eh1
                    public final tk4 run() {
                        tc5 tc5Var = (tc5) ((WeakReference) this.a.h0).get();
                        if (tc5Var != null) {
                            tc5Var.u(this.b);
                        }
                        return tl3.Y;
                    }
                });
                if (fh1Var.f) {
                    return;
                }
                fh1Var.f = true;
                r0(fh1Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable s1(String str, String str2, fk1 fk1Var) {
        m4a m4aVar;
        if (fk1Var instanceof m4a) {
            m4aVar = (m4a) fk1Var;
            int i = m4aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                m4aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                m4aVar = new m4a(this, fk1Var);
            }
        }
        Object objY = m4aVar.h0;
        int i2 = m4aVar.j0;
        if (i2 == 0) {
            x32.R(objY);
            m4aVar.j0 = 1;
            objY = Y(str, str2, m4aVar);
            jm1 jm1Var = jm1.X;
            if (objY == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objY);
        }
        return c76.e((h34) objY);
    }

    @Override // defpackage.bj0
    public boolean t() throws e71 {
        try {
            SQLiteDatabase readableDatabase = ((zi8) this.X).getReadableDatabase();
            String str = (String) this.Z;
            str.getClass();
            return op9.a(readableDatabase, 1, str) != -1;
        } catch (SQLException e) {
            throw new e71(e);
        }
    }

    public jh6 t0(md5 md5Var) {
        synchronized (this.X) {
            try {
                fh1 fh1Var = (fh1) ((ot) this.Z).get(md5Var);
                if (fh1Var == null) {
                    return null;
                }
                return fh1Var.e;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object t1(String str, fk1 fk1Var) {
        n4a n4aVar;
        String str2;
        if (fk1Var instanceof n4a) {
            n4aVar = (n4a) fk1Var;
            int i = n4aVar.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                n4aVar.k0 = i - Integer.MIN_VALUE;
            } else {
                n4aVar = new n4a(this, fk1Var);
            }
        }
        n4a n4aVar2 = n4aVar;
        Object objE1 = n4aVar2.i0;
        int i2 = n4aVar2.k0;
        if (i2 == 0) {
            x32.R(objE1);
            n4aVar2.h0 = str;
            n4aVar2.k0 = 1;
            objE1 = e1(this, str, null, null, n4aVar2, 14);
            jm1 jm1Var = jm1.X;
            if (objE1 == jm1Var) {
                return jm1Var;
            }
            str2 = str;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = n4aVar2.h0;
            x32.R(objE1);
        }
        ArrayList arrayList = ((x17) objE1).a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (tt3.o0(((oc9) obj).a, str2)) {
                return obj;
            }
        }
        return null;
    }

    @Override // defpackage.bj0
    public void u(HashMap map) throws e71 {
        SparseArray sparseArray = (SparseArray) this.Y;
        if (sparseArray.size() == 0) {
            return;
        }
        try {
            SQLiteDatabase writableDatabase = ((zi8) this.X).getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            for (int i = 0; i < sparseArray.size(); i++) {
                try {
                    zi0 zi0Var = (zi0) sparseArray.valueAt(i);
                    if (zi0Var == null) {
                        int iKeyAt = sparseArray.keyAt(i);
                        String str = (String) this.h0;
                        str.getClass();
                        writableDatabase.delete(str, "id = ?", new String[]{Integer.toString(iKeyAt)});
                    } else {
                        S(writableDatabase, zi0Var);
                    }
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            writableDatabase.setTransactionSuccessful();
            sparseArray.clear();
            writableDatabase.endTransaction();
        } catch (SQLException e) {
            throw new e71(e);
        }
    }

    public fm3 u0() {
        fm3 fm3VarK;
        synchronized (this.X) {
            fm3VarK = fm3.k(((ot) this.Y).values());
        }
        return fm3VarK;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object u1(String str, fk1 fk1Var) {
        o4a o4aVar;
        if (fk1Var instanceof o4a) {
            o4aVar = (o4a) fk1Var;
            int i = o4aVar.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                o4aVar.k0 = i - Integer.MIN_VALUE;
            } else {
                o4aVar = new o4a(this, fk1Var);
            }
        }
        o4a o4aVar2 = o4aVar;
        Object objB = o4aVar2.i0;
        int i2 = o4aVar2.k0;
        if (i2 == 0) {
            x32.R(objB);
            wq3 wq3Var = (wq3) this.X;
            v21 v21Var = w21.b;
            ub8 ub8Var = new ub8(str, (byte) 24);
            o4aVar2.h0 = str;
            o4aVar2.k0 = 1;
            objB = wq3.b(wq3Var, v21Var, "player", null, false, null, ub8Var, o4aVar2, 20);
            jm1 jm1Var = jm1.X;
            if (objB == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = o4aVar2.h0;
            x32.R(objB);
        }
        h34 h34Var = (h34) objB;
        h34Var.getClass();
        str.getClass();
        h34 h34VarF = ym8.f(h34Var, "videoDetails");
        if (h34VarF == null) {
            return null;
        }
        String strX = ym8.x(ym8.f(h34VarF, "videoId"));
        String str2 = strX == null ? str : strX;
        String strX2 = ym8.x(ym8.f(h34VarF, "title"));
        String strX3 = ym8.x(ym8.f(h34VarF, "author"));
        String strX4 = ym8.x(ym8.f(h34VarF, "channelId"));
        String strX5 = ym8.x(ym8.f(h34VarF, "lengthSeconds"));
        Integer numO = strX5 != null ? zp8.O(10, strX5) : null;
        String strX6 = ym8.x(ym8.f(h34VarF, "viewCount"));
        return new wb8(str2, strX2, strX3, strX4, numO, strX6 != null ? zp8.Q(strX6) : null, ym8.x(ym8.f(h34VarF, "shortDescription")));
    }

    @Override // defpackage.bj0
    public void v(long j) {
        String hexString = Long.toHexString(j);
        this.Z = hexString;
        this.h0 = u06.m("ExoPlayerCacheIndex", hexString);
    }

    public md5 v0(Object obj) {
        md5 md5Var;
        synchronized (this.X) {
            md5Var = (md5) ((ot) this.Y).get(obj);
        }
        return md5Var;
    }

    public pj8 v1(du6 du6Var, lf1 lf1Var, int i) {
        du6Var.getClass();
        boolean z = (((i & 14) ^ 6) > 4 && ((b33) lf1Var).g(du6Var)) || (i & 6) == 4;
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        if (z || objP == kf1.a) {
            objP = o98.b(new sf6(this, du6Var, (byte) 12));
            b33Var.k0(objP);
        }
        return (pj8) objP;
    }

    @Override // defpackage.sj5
    public Object w(String str, int i, long j, long j2, vt8 vt8Var) {
        return ((sj5) this.Y).w(str, i, j, j2, vt8Var);
    }

    public vf6 w0(md5 md5Var) {
        synchronized (this.X) {
            try {
                return ((fh1) ((ot) this.Z).get(md5Var)) != null ? null : null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void w1(jn6 jn6Var) {
        if (((wn6) this.Y) == wn6.Y) {
            yv5 yv5Var = (yv5) this.X;
            if (yv5Var == null) {
                qi0.p("layoutCoordinates not set");
                return;
            }
            e32.L(jn6Var, yv5Var.m0(0L), new xn6((yn6) this.h0, (byte) 0), true);
        }
        this.Y = wn6.Z;
    }

    public zh6 x0(md5 md5Var) {
        synchronized (this.X) {
            try {
                return ((fh1) ((ot) this.Z).get(md5Var)) != null ? null : null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Object x1(String str, x52 x52Var) {
        return ((xi) this.Y).t(str, x52Var);
    }

    @Override // defpackage.sj5
    public Object y(ArrayList arrayList, vt8 vt8Var) {
        return ((sj5) this.Y).y(arrayList, vt8Var);
    }

    public ar5 y0(md5 md5Var) {
        fh1 fh1Var;
        synchronized (this.X) {
            fh1Var = (fh1) ((ot) this.Z).get(md5Var);
        }
        if (fh1Var != null) {
            return fh1Var.b;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object y1(List list, boolean z, fk1 fk1Var) throws v4a {
        p4a p4aVar;
        if (fk1Var instanceof p4a) {
            p4aVar = (p4a) fk1Var;
            int i = p4aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                p4aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                p4aVar = new p4a(this, fk1Var);
            }
        }
        Object obj = p4aVar.h0;
        int i2 = p4aVar.j0;
        if (i2 == 0) {
            x32.R(obj);
            String str = z ? "subscription/subscribe" : "subscription/unsubscribe";
            h13 kcVar = new kc(list, (byte) 10);
            p4aVar.j0 = 1;
            Object objA0 = a0(str, kcVar, p4aVar);
            Object obj2 = jm1.X;
            if (objA0 == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return Boolean.TRUE;
    }

    public iu9 z0(k21 k21Var, String str) {
        iu9 iu9Var;
        iu9 iu9VarA;
        synchronized (((jm8) this.h0)) {
            try {
                iu9Var = (iu9) ((ou9) this.X).a.get(str);
                if (k21Var.d(iu9Var)) {
                    mu9 mu9Var = (mu9) this.Y;
                    if (mu9Var instanceof ro7) {
                        ro7 ro7Var = (ro7) mu9Var;
                        iu9Var.getClass();
                        ei4 ei4Var = ro7Var.d;
                        if (ei4Var != null) {
                            ya4 ya4Var = ro7Var.e;
                            ya4Var.getClass();
                            t32.m(iu9Var, ya4Var, ei4Var);
                        }
                    }
                    iu9Var.getClass();
                } else {
                    vp5 vp5Var = new vp5((pp1) this.Z);
                    vp5Var.a.put(l6a.A, str);
                    mu9 mu9Var2 = (mu9) this.Y;
                    mu9Var2.getClass();
                    try {
                        try {
                            iu9VarA = mu9Var2.c(k21Var, vp5Var);
                        } catch (AbstractMethodError unused) {
                            iu9VarA = mu9Var2.a(x32.q(k21Var));
                        }
                    } catch (AbstractMethodError unused2) {
                        iu9VarA = mu9Var2.b(x32.q(k21Var), vp5Var);
                    }
                    iu9Var = iu9VarA;
                    ou9 ou9Var = (ou9) this.X;
                    iu9Var.getClass();
                    iu9 iu9Var2 = (iu9) ou9Var.a.put(str, iu9Var);
                    if (iu9Var2 != null) {
                        iu9Var2.b();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iu9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object z1(String str, fk1 fk1Var) {
        q4a q4aVar;
        if (fk1Var instanceof q4a) {
            q4aVar = (q4a) fk1Var;
            int i = q4aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                q4aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                q4aVar = new q4a(this, fk1Var);
            }
        }
        q4a q4aVar2 = q4aVar;
        Object objB = q4aVar2.h0;
        int i2 = q4aVar2.j0;
        if (i2 == 0) {
            x32.R(objB);
            wq3 wq3Var = (wq3) this.X;
            v21 v21Var = (v21) this.Z;
            ub8 ub8Var = new ub8(str, (byte) 29);
            q4aVar2.j0 = 1;
            objB = wq3.b(wq3Var, v21Var, "music/get_search_suggestions", null, false, null, ub8Var, q4aVar2, 20);
            jm1 jm1Var = jm1.X;
            if (objB == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objB);
        }
        h34 h34Var = (h34) objB;
        List list = c76.a;
        h34Var.getClass();
        List listR = ym8.r(ym8.f(h34Var, "contents"));
        ArrayList arrayList = new ArrayList();
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            n81.v0(arrayList, ym8.r(ym8.f((h34) it.next(), "searchSuggestionsSectionRenderer", "contents")));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            String strY = ym8.y(ym8.f((h34) obj, "searchSuggestionRenderer", "suggestion"));
            if (strY != null) {
                arrayList2.add(strY);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = listR.iterator();
        while (it2.hasNext()) {
            n81.v0(arrayList3, ym8.r(ym8.f((h34) it2.next(), "searchSuggestionsSectionRenderer", "contents")));
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        while (i3 < size2) {
            Object obj2 = arrayList3.get(i3);
            i3++;
            h34 h34VarF = ym8.f((h34) obj2, "musicResponsiveListItemRenderer");
            sp5 sp5VarP = h34VarF != null ? c14.p(h34VarF) : null;
            if (sp5VarP != null) {
                arrayList4.add(sp5VarP);
            }
        }
        return new nr8(arrayList2, arrayList4);
    }

    public aj0(ou9 ou9Var, mu9 mu9Var, pp1 pp1Var) {
        mu9Var.getClass();
        pp1Var.getClass();
        this.X = ou9Var;
        this.Y = mu9Var;
        this.Z = pp1Var;
        this.h0 = new jm8((byte) 5);
    }

    public aj0(byte b) {
        switch (b) {
            case DictionaryEntry.BASE_FORM /* 10 */:
                this.X = new bo5(0);
                this.Z = new HashSet();
                long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) + 2082844800;
                this.h0 = new co5(jCurrentTimeMillis, jCurrentTimeMillis);
                break;
            case 16:
                this.X = new i86();
                this.Y = new i86();
                this.Z = new oc6();
                break;
            default:
                this.Y = new ArrayDeque();
                this.Z = new ArrayDeque();
                this.h0 = new ArrayDeque();
                break;
        }
    }

    public aj0(mq0 mq0Var, wn0 wn0Var, xr0 xr0Var, ya4 ya4Var) {
        mq0Var.getClass();
        wn0Var.getClass();
        xr0Var.getClass();
        ya4Var.getClass();
        this.X = mq0Var;
        this.Y = wn0Var;
        this.Z = xr0Var;
        this.h0 = ya4Var;
    }

    public aj0(tc5 tc5Var) {
        this.Y = new ot();
        this.Z = new ot();
        this.X = new Object();
        this.h0 = new WeakReference(tc5Var);
    }

    public aj0(Typeface typeface, qi5 qi5Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.h0 = typeface;
        this.X = qi5Var;
        this.Z = new si5(1024);
        int iA = qi5Var.a(6);
        if (iA != 0) {
            int i5 = iA + qi5Var.X;
            i = ((ByteBuffer) qi5Var.h0).getInt(((ByteBuffer) qi5Var.h0).getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.Y = new char[i * 2];
        int iA2 = qi5Var.a(6);
        if (iA2 != 0) {
            int i6 = iA2 + qi5Var.X;
            i2 = ((ByteBuffer) qi5Var.h0).getInt(((ByteBuffer) qi5Var.h0).getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            lh9 lh9Var = new lh9(this, i7);
            pi5 pi5VarB = lh9Var.b();
            int iA3 = pi5VarB.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) pi5VarB.h0).getInt(iA3 + pi5VarB.X) : 0, (char[]) this.Y, i7 * 2);
            pi5 pi5VarB2 = lh9Var.b();
            int iA4 = pi5VarB2.a(16);
            if (iA4 != 0) {
                int i8 = iA4 + pi5VarB2.X;
                i3 = ((ByteBuffer) pi5VarB2.h0).getInt(((ByteBuffer) pi5VarB2.h0).getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            d6.q("invalid metadata codepoint length", i3 > 0);
            si5 si5Var = (si5) this.Z;
            pi5 pi5VarB3 = lh9Var.b();
            int iA5 = pi5VarB3.a(16);
            if (iA5 != 0) {
                int i9 = iA5 + pi5VarB3.X;
                i4 = ((ByteBuffer) pi5VarB3.h0).getInt(((ByteBuffer) pi5VarB3.h0).getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            si5Var.a(lh9Var, 0, i4 - 1);
        }
    }

    public aj0(sy5 sy5Var, String str, String str2, String str3) {
        this.X = sy5Var;
        this.Z = str;
        this.h0 = str2;
        this.Y = str3;
    }

    public aj0(Object obj, x13 x13Var, x13 x13Var2, yf0 yf0Var) {
        this.X = obj;
        this.Y = x13Var;
        this.Z = x13Var2;
        this.h0 = yf0Var;
    }

    public aj0(bq bqVar) {
        ka4 ka4Var = new ka4(bqVar);
        bqVar.getClass();
        this.X = bqVar;
        this.Y = ka4Var;
        this.Z = bqVar.a().o();
        this.h0 = o32.e(new mc7((byte) 6));
    }

    public aj0(jd7 jd7Var, ds5 ds5Var, ya4 ya4Var, ds5 ds5Var2) {
        Object objK;
        if (jd7Var != null) {
            objK = fm3.k(jd7Var);
        } else {
            xt2 xt2Var = fm3.Y;
            objK = jd7.i0;
        }
        this.X = objK;
        this.Y = ds5Var;
        this.Z = ya4Var;
        this.h0 = ds5Var2;
    }

    public aj0(xo xoVar) {
        this.X = xoVar;
    }

    public aj0(yr2 yr2Var) {
        this(new tc7((Object) yr2Var, (byte) 27));
    }
}
