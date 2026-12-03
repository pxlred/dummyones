package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import com.auvalys.music.core.db.AuvalysDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class p8 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ bq Y;

    public /* synthetic */ p8(bq bqVar, byte b) {
        this.X = b;
        this.Y = bqVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:207:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x025c, code lost:
    
        defpackage.qi0.n("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [ek1] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    @Override // defpackage.f13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() throws ClassNotFoundException {
        String name;
        vj7 vj7VarD;
        yi8 yi8Var;
        byte b = this.X;
        q51 q51Var = q51.a;
        byte b2 = 1;
        dj9 dj9Var = dj9.a;
        bq bqVar = this.Y;
        ?? r7 = 0;
        r7 = 0;
        switch (b) {
            case 0:
                ck1 ck1Var = bqVar.b;
                px1 px1Var = w32.a;
                rr5.Y(ck1Var, q55.a, null, new i6(bqVar, r7, b2), 2);
                return dj9Var;
            case 1:
                Context context = bqVar.a;
                context.getClass();
                if (rp8.e0("auvalys.db")) {
                    qi0.n("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                e21 e21Var = new e21((byte) 3);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                ArrayList arrayList3 = new ArrayList();
                k21 k21VarA = dd7.a(AuvalysDatabase.class);
                if (!linkedHashSet2.isEmpty()) {
                    Iterator it = linkedHashSet2.iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        if (linkedHashSet.contains(Integer.valueOf(iIntValue))) {
                            qi0.m(u06.k(iIntValue, "Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: "));
                            return null;
                        }
                    }
                }
                ww1 ww1Var = new ww1();
                Object systemService = context.getSystemService("activity");
                ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                kj7 kj7Var = (activityManager == null || activityManager.isLowRamDevice()) ? kj7.X : kj7.Y;
                ss ssVar = ts.c;
                zs1 zs1Var = new zs1(context, "auvalys.db", ww1Var, e21Var, arrayList, false, kj7Var, ssVar, ssVar, null, false, true, linkedHashSet, null, null, null, arrayList2, arrayList3, true, null, null);
                Class clsQ = x32.q(k21VarA);
                Package r0 = clsQ.getPackage();
                if (r0 == null || (name = r0.getName()) == null) {
                    name = "";
                }
                String canonicalName = clsQ.getCanonicalName();
                canonicalName.getClass();
                if (name.length() != 0) {
                    canonicalName = canonicalName.substring(name.length() + 1);
                }
                String strReplace = canonicalName.replace('.', '_');
                strReplace.getClass();
                String strConcat = strReplace.concat("_Impl");
                try {
                    Class<?> cls = Class.forName(name.length() == 0 ? strConcat : name + '.' + strConcat, true, clsQ.getClassLoader());
                    cls.getClass();
                    lj7 lj7Var = (lj7) cls.getDeclaredConstructor(null).newInstance(null);
                    lj7Var.getClass();
                    lj7Var.k = true;
                    try {
                        vj7VarD = lj7Var.d();
                        vj7VarD.getClass();
                    } catch (ow5 unused) {
                        vj7VarD = null;
                    }
                    if (vj7VarD == null) {
                        new ro2(zs1Var, new mc7(lj7Var), new bm0(2, lj7Var, mj7.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1, (byte) 8));
                        throw null;
                    }
                    lj7Var.e = new ro2(zs1Var, vj7VarD, new bm0(2, lj7Var, mj7.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1, (byte) 9));
                    lj7Var.f = lj7Var.c();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Set setG = lj7Var.g();
                    List list = zs1Var.n;
                    int size = list.size();
                    boolean[] zArr = new boolean[size];
                    Iterator it2 = setG.iterator();
                    while (true) {
                        int i = -1;
                        if (!it2.hasNext()) {
                            int size2 = list.size() - 1;
                            if (size2 >= 0) {
                                while (true) {
                                    int i2 = size2 - 1;
                                    if (size2 >= size || !zArr[size2]) {
                                        break;
                                    } else if (i2 >= 0) {
                                        size2 = i2;
                                    }
                                }
                            }
                            Iterator it3 = lj7Var.b(linkedHashMap).iterator();
                            if (it3.hasNext()) {
                                it3.next().getClass();
                                df5.b();
                                return null;
                            }
                            LinkedHashMap linkedHashMapH = lj7Var.h();
                            List list2 = zs1Var.m;
                            boolean[] zArr2 = new boolean[list2.size()];
                            for (Map.Entry entry : linkedHashMapH.entrySet()) {
                                k21 k21Var = (k21) entry.getKey();
                                for (k21 k21Var2 : (List) entry.getValue()) {
                                    int size3 = list2.size() - 1;
                                    if (size3 >= 0) {
                                        while (true) {
                                            int i3 = size3 - 1;
                                            if (k21Var2.d(list2.get(size3))) {
                                                zArr2[size3] = true;
                                            } else if (i3 >= 0) {
                                                size3 = i3;
                                            }
                                        }
                                        size3 = -1;
                                    } else {
                                        size3 = -1;
                                    }
                                    if (size3 < 0) {
                                        w57.k("A required type converter (", k21Var2.b(), ") for ", k21Var.b(), " is missing in the database configuration.");
                                        return null;
                                    }
                                    Object obj = list2.get(size3);
                                    k21Var2.getClass();
                                    obj.getClass();
                                    lj7Var.j.put(k21Var2, obj);
                                }
                            }
                            int size4 = list2.size() - 1;
                            if (size4 >= 0) {
                                while (true) {
                                    int i4 = size4 - 1;
                                    if (!zArr2[size4]) {
                                        throw new IllegalArgumentException("Unexpected type converter " + list2.get(size4) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                                    }
                                    if (i4 >= 0) {
                                        size4 = i4;
                                    }
                                }
                            }
                            lj7Var.c = zs1Var.h;
                            lj7Var.d = new kd9(zs1Var.i);
                            Executor executor = lj7Var.c;
                            if (executor == null) {
                                tt3.N0("internalQueryExecutor");
                                throw null;
                            }
                            ck1 ck1VarH = r55.h(bi1.I(q42.v(executor), ur8.a()));
                            lj7Var.a = ck1VarH;
                            zl1 zl1Var = ck1VarH.X;
                            kd9 kd9Var = lj7Var.d;
                            if (kd9Var == null) {
                                tt3.N0("internalTransactionExecutor");
                                throw null;
                            }
                            lj7Var.b = zl1Var.f0(q42.v(kd9Var));
                            lj7Var.h = zs1Var.f;
                            ro2 ro2Var = lj7Var.e;
                            if (ro2Var == null) {
                                tt3.N0("connectionManager");
                                throw null;
                            }
                            bs8 bs8VarD = (bs8) ro2Var.h;
                            if (bs8VarD == null) {
                                bs8VarD = null;
                            } else {
                                while (!(bs8VarD instanceof mt6)) {
                                    if (bs8VarD instanceof d02) {
                                        bs8VarD = ((d02) bs8VarD).d();
                                    } else {
                                        bs8VarD = null;
                                    }
                                }
                            }
                            ro2 ro2Var2 = lj7Var.e;
                            if (ro2Var2 == null) {
                                tt3.N0("connectionManager");
                                throw null;
                            }
                            bs8 bs8VarD2 = (bs8) ro2Var2.h;
                            if (bs8VarD2 != null) {
                                while (true) {
                                    if (bs8VarD2 instanceof r20) {
                                        r7 = bs8VarD2;
                                    } else if (bs8VarD2 instanceof d02) {
                                        bs8VarD2 = ((d02) bs8VarD2).d();
                                    }
                                }
                            }
                            return (AuvalysDatabase) lj7Var;
                        }
                        k21 k21Var3 = (k21) it2.next();
                        int size5 = list.size() - 1;
                        if (size5 >= 0) {
                            while (true) {
                                int i5 = size5 - 1;
                                if (k21Var3.d(list.get(size5))) {
                                    zArr[size5] = true;
                                    i = size5;
                                } else if (i5 >= 0) {
                                    size5 = i5;
                                }
                            }
                        }
                        if (i < 0) {
                            ju1.o("A required auto migration spec (", k21Var3.b(), ") is missing in the database configuration.");
                            return null;
                        }
                        linkedHashMap.put(k21Var3, list.get(i));
                    }
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException("Cannot find implementation for " + clsQ.getCanonicalName() + ". " + strConcat + " does not exist. Is Room annotation processor correctly configured?", e);
                } catch (IllegalAccessException e2) {
                    throw new RuntimeException("Cannot access the constructor " + clsQ.getCanonicalName(), e2);
                } catch (InstantiationException e3) {
                    throw new RuntimeException("Failed to create an instance of " + clsQ.getCanonicalName(), e3);
                }
                break;
            case 2:
                return bqVar.a();
            case 3:
                x51 x51Var = x51.a;
                bqVar.getClass();
                if (tt3.o0(x51.f(), q51Var) && ((yi8Var = x51.d) == null || !yi8Var.d())) {
                    x51.i(o51.a);
                    x51.d = rr5.Y(bqVar.b, null, null, new i6(bqVar, r7, (byte) 11), 3);
                }
                return dj9Var;
            case 4:
                x51 x51Var2 = x51.a;
                bqVar.getClass();
                if (x51.f() instanceof r51) {
                    x51.i(q51Var);
                    rr5.Y(bqVar.b, null, null, new i6(bqVar, r7, (byte) 12), 3);
                }
                return dj9Var;
            case 5:
                sj8 sj8Var = ox6.a;
                bqVar.getClass();
                sj8 sj8Var2 = ox6.a;
                if (!((Boolean) sj8Var2.getValue()).booleanValue()) {
                    sj8Var2.n(null, Boolean.TRUE);
                    ck1 ck1Var2 = bqVar.b;
                    px1 px1Var2 = w32.a;
                    rr5.Y(ck1Var2, q55.a, null, new i6(bqVar, r7, (byte) 25), 2);
                }
                return dj9Var;
            case 6:
                be3.h(bqVar, null);
                return dj9Var;
            default:
                e86 e86Var = be3.a;
                bqVar.getClass();
                g8 g8Var = g8.a;
                g8.c(bqVar);
                ny0 ny0VarC = be3.c();
                if (ny0VarC != null) {
                    be3.g(bqVar, ny0VarC, true);
                } else {
                    x57 x57Var = y57.X;
                    be3.i.i(y57.Y.g().nextLong());
                    be3.f(bqVar, jd3.Y);
                }
                return dj9Var;
        }
    }
}
