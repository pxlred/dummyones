package defpackage;

import android.database.SQLException;
import android.os.ConditionVariable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.TreeSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b58 {
    public static final HashSet k = new HashSet();
    public final File a;
    public final pb8 b;
    public final w30 c;
    public final yq3 d;
    public final HashMap e;
    public final Random f;
    public final boolean g;
    public long h;
    public long i;
    public fi0 j;

    public b58(File file, pb8 pb8Var, zi8 zi8Var) {
        boolean zAdd;
        w30 w30Var = new w30();
        w30Var.a = new HashMap();
        w30Var.b = new SparseArray();
        w30Var.c = new SparseBooleanArray();
        w30Var.d = new SparseBooleanArray();
        aj0 aj0Var = new aj0();
        aj0Var.X = zi8Var;
        aj0Var.Y = new SparseArray();
        File file2 = new File(file, "cached_content_index.exi");
        fl flVar = new fl();
        flVar.Y = null;
        flVar.Z = null;
        flVar.h0 = new xd5(file2);
        w30Var.e = aj0Var;
        w30Var.f = flVar;
        yq3 yq3Var = new yq3((Object) zi8Var, (byte) 1);
        synchronized (b58.class) {
            zAdd = k.add(file.getAbsoluteFile());
        }
        if (!zAdd) {
            df5.t("Another SimpleCache instance uses the folder: ", file);
            throw null;
        }
        this.a = file;
        this.b = pb8Var;
        this.c = w30Var;
        this.d = yq3Var;
        this.e = new HashMap();
        this.f = new Random();
        pb8Var.getClass();
        this.g = true;
        this.h = -1L;
        ConditionVariable conditionVariable = new ConditionVariable();
        new a58(this, conditionVariable).start();
        conditionVariable.block();
    }

    public static void d(File file) throws fi0 {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        r55.M("SimpleCache", str);
        throw new fi0(str);
    }

    public final void a(c58 c58Var) {
        String str = c58Var.X;
        this.c.g(str).c.add(c58Var);
        this.i += c58Var.Z;
        ArrayList arrayList = (ArrayList) this.e.get(str);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((pb8) arrayList.get(size)).b(this, c58Var);
            }
        }
        this.b.b(this, c58Var);
    }

    public final synchronized void b(String str, xd5 xd5Var) {
        c();
        w30 w30Var = this.c;
        zi0 zi0VarG = w30Var.g(str);
        av1 av1Var = zi0VarG.e;
        av1 av1VarB = av1Var.b(xd5Var);
        zi0VarG.e = av1VarB;
        if (!av1VarB.equals(av1Var)) {
            ((bj0) w30Var.e).q(zi0VarG);
        }
        try {
            this.c.n();
        } catch (IOException e) {
            throw new fi0(e);
        }
    }

    public final synchronized void c() {
        fi0 fi0Var = this.j;
        if (fi0Var != null) {
            throw fi0Var;
        }
    }

    public final synchronized long e(long j, long j2, String str) {
        zi0 zi0VarE;
        if (j2 == -1) {
            j2 = Long.MAX_VALUE;
        }
        zi0VarE = this.c.e(str);
        return zi0VarE != null ? zi0VarE.a(j, j2) : -j2;
    }

    public final synchronized TreeSet f(String str) {
        zi0 zi0VarE;
        try {
            zi0VarE = this.c.e(str);
        } catch (Throwable th) {
            throw th;
        }
        return (zi0VarE == null || zi0VarE.c.isEmpty()) ? new TreeSet() : new TreeSet((Collection) zi0VarE.c);
    }

    public final synchronized av1 g(String str) {
        zi0 zi0VarE;
        zi0VarE = this.c.e(str);
        return zi0VarE != null ? zi0VarE.e : av1.c;
    }

    public final void h() throws NumberFormatException {
        long jAbs;
        w30 w30Var = this.c;
        File file = this.a;
        if (!file.exists()) {
            try {
                d(file);
            } catch (fi0 e) {
                this.j = e;
                return;
            }
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            String str = "Failed to list cache directory files: " + file;
            r55.M("SimpleCache", str);
            this.j = new fi0(str);
            return;
        }
        int length = fileArrListFiles.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                jAbs = -1;
                break;
            }
            File file2 = fileArrListFiles[i];
            String name = file2.getName();
            if (name.endsWith(".uid")) {
                try {
                    jAbs = Long.parseLong(name.substring(0, name.indexOf(46)), 16);
                    break;
                } catch (NumberFormatException unused) {
                    r55.M("SimpleCache", "Malformed UID file: " + file2);
                    file2.delete();
                }
            }
            i++;
        }
        this.h = jAbs;
        if (jAbs == -1) {
            try {
                long jNextLong = new SecureRandom().nextLong();
                jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
                File file3 = new File(file, wl1.n(Long.toString(jAbs, 16), ".uid"));
                if (!file3.createNewFile()) {
                    w57.q("Failed to create UID file: ", file3);
                    jAbs = 0;
                }
                this.h = jAbs;
            } catch (IOException e2) {
                String str2 = "Failed to create cache UID: " + file;
                r55.N("SimpleCache", str2, e2);
                this.j = new fi0(str2, e2);
                return;
            }
        }
        try {
            w30Var.h(jAbs);
            yq3 yq3Var = this.d;
            if (yq3Var != null) {
                yq3Var.W(this.h);
                HashMap mapS = yq3Var.S();
                j(file, true, fileArrListFiles, mapS);
                yq3Var.a0(mapS.keySet());
            } else {
                j(file, true, fileArrListFiles, null);
            }
            jj9 it = qm3.k(((HashMap) w30Var.a).keySet()).iterator();
            while (it.hasNext()) {
                w30Var.k((String) it.next());
            }
            try {
                w30Var.n();
            } catch (IOException e3) {
                r55.N("SimpleCache", "Storing index file failed", e3);
            }
        } catch (IOException e4) {
            String str3 = "Failed to initialize cache indices: " + file;
            r55.N("SimpleCache", str3, e4);
            this.j = new fi0(str3, e4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean i(String str, long j) {
        boolean z;
        zi0 zi0VarE = this.c.e(str);
        if (zi0VarE != null) {
            z = zi0VarE.a(0L, j) >= j;
        }
        return z;
    }

    public final void j(File file, boolean z, File[] fileArr, Map map) throws NumberFormatException {
        long j;
        long j2;
        if (fileArr == null || fileArr.length == 0) {
            if (z) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z && name.indexOf(46) == -1) {
                j(file2, false, file2.listFiles(), map);
            } else if (!z || (!name.startsWith("cached_content_index.exi") && !name.endsWith(".uid"))) {
                pi0 pi0Var = map != null ? (pi0) map.remove(name) : null;
                if (pi0Var != null) {
                    j = pi0Var.a;
                    j2 = pi0Var.b;
                } else {
                    j = -1;
                    j2 = -9223372036854775807L;
                }
                c58 c58VarB = c58.b(file2, j, j2, this.c);
                if (c58VarB != null) {
                    a(c58VarB);
                } else {
                    file2.delete();
                }
            }
        }
    }

    public final synchronized void k(c58 c58Var) {
        zi0 zi0VarE = this.c.e(c58Var.X);
        zi0VarE.getClass();
        long j = c58Var.Y;
        ArrayList arrayList = zi0VarE.d;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((yi0) arrayList.get(i)).a == j) {
                arrayList.remove(i);
                this.c.k(zi0VarE.b);
                notifyAll();
            }
        }
        throw new IllegalStateException();
    }

    public final synchronized void l(String str) {
        Iterator it = f(str).iterator();
        while (it.hasNext()) {
            m((c58) it.next());
        }
    }

    public final void m(c58 c58Var) throws e71 {
        String str = c58Var.X;
        File file = c58Var.i0;
        w30 w30Var = this.c;
        zi0 zi0VarE = w30Var.e(str);
        if (zi0VarE == null || !zi0VarE.c.remove(c58Var)) {
            return;
        }
        if (file != null) {
            file.delete();
        }
        this.i -= c58Var.Z;
        yq3 yq3Var = this.d;
        if (yq3Var != null) {
            file.getClass();
            String name = file.getName();
            try {
                ((String) yq3Var.Z).getClass();
                try {
                    ((zi8) yq3Var.Y).getWritableDatabase().delete((String) yq3Var.Z, "name = ?", new String[]{name});
                } catch (SQLException e) {
                    throw new e71(e);
                }
            } catch (IOException unused) {
                fo0.z("Failed to remove file index entry for: ", name, "SimpleCache");
            }
        }
        w30Var.k(zi0VarE.b);
        ArrayList arrayList = (ArrayList) this.e.get(c58Var.X);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((pb8) arrayList.get(size)).c(this, c58Var);
            }
        }
        this.b.c(this, c58Var);
    }

    public final void n() throws e71 {
        ArrayList arrayList = new ArrayList();
        Iterator it = Collections.unmodifiableCollection(((HashMap) this.c.a).values()).iterator();
        while (it.hasNext()) {
            Iterator it2 = ((zi0) it.next()).c.iterator();
            while (it2.hasNext()) {
                c58 c58Var = (c58) it2.next();
                File file = c58Var.i0;
                file.getClass();
                if (file.length() != c58Var.Z) {
                    arrayList.add(c58Var);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            m((c58) arrayList.get(i));
        }
    }

    public final synchronized c58 o(long j, long j2, String str) {
        long j3;
        c58 c58VarB;
        c();
        zi0 zi0VarE = this.c.e(str);
        if (zi0VarE != null) {
            j3 = j;
            while (true) {
                c58VarB = zi0VarE.b(j3, j2);
                if (!c58VarB.h0) {
                    break;
                }
                File file = c58VarB.i0;
                file.getClass();
                if (file.length() == c58VarB.Z) {
                    break;
                }
                n();
            }
        } else {
            j3 = j;
            c58VarB = new c58(str, j3, j2, -9223372036854775807L, null);
        }
        if (c58VarB.h0) {
            return p(str, c58VarB);
        }
        zi0 zi0VarG = this.c.g(str);
        long j4 = c58VarB.Z;
        ArrayList arrayList = zi0VarG.d;
        for (int i = 0; i < arrayList.size(); i++) {
            yi0 yi0Var = (yi0) arrayList.get(i);
            long j5 = yi0Var.a;
            if (j5 <= j3) {
                long j6 = yi0Var.b;
                if (j6 == -1 || j5 + j6 > j3) {
                    return null;
                }
            } else {
                if (j4 == -1 || j3 + j4 > j5) {
                    return null;
                }
            }
        }
        arrayList.add(new yi0(j3, j4));
        return c58VarB;
    }

    public final c58 p(String str, c58 c58Var) throws SQLException {
        boolean z;
        File file;
        File file2 = c58Var.i0;
        if (!this.g) {
            return c58Var;
        }
        file2.getClass();
        String name = file2.getName();
        long j = c58Var.Z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        yq3 yq3Var = this.d;
        if (yq3Var != null) {
            try {
                yq3Var.b0(j, jCurrentTimeMillis, name);
            } catch (IOException unused) {
                jCurrentTimeMillis = jCurrentTimeMillis;
                r55.p0("SimpleCache", "Failed to update index with new touch timestamp.");
            }
            z = false;
        } else {
            z = true;
        }
        zi0 zi0VarE = this.c.e(str);
        zi0VarE.getClass();
        TreeSet treeSet = zi0VarE.c;
        w02.L(treeSet.remove(c58Var));
        file2.getClass();
        if (z) {
            File parentFile = file2.getParentFile();
            parentFile.getClass();
            File fileC = c58.c(parentFile, zi0VarE.a, c58Var.Y, jCurrentTimeMillis);
            if (file2.renameTo(fileC)) {
                file = fileC;
            } else {
                r55.p0("CachedContent", "Failed to rename " + file2 + " to " + fileC);
                file = file2;
            }
        } else {
            file = file2;
        }
        w02.L(c58Var.h0);
        c58 c58Var2 = new c58(c58Var.X, c58Var.Y, c58Var.Z, jCurrentTimeMillis, file);
        treeSet.add(c58Var2);
        ArrayList arrayList = (ArrayList) this.e.get(c58Var.X);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                pb8 pb8Var = (pb8) arrayList.get(size);
                pb8Var.c(this, c58Var);
                pb8Var.b(this, c58Var2);
            }
        }
        pb8 pb8Var2 = this.b;
        pb8Var2.c(this, c58Var);
        pb8Var2.b(this, c58Var2);
        return c58Var2;
    }
}
