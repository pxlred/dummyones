package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ly8 {
    public static final a92 a = new a92(3, null, 2);

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0049 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0047 -> B:18:0x004a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final java.lang.Object a(defpackage.bu8 r5, boolean r6, defpackage.kn6 r7, defpackage.ek1 r8) {
        /*
            boolean r0 = r8 instanceof defpackage.by8
            if (r0 == 0) goto L13
            r0 = r8
            by8 r0 = (defpackage.by8) r0
            int r1 = r0.l0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l0 = r1
            goto L18
        L13:
            by8 r0 = new by8
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.k0
            int r1 = r0.l0
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2f
            boolean r5 = r0.j0
            kn6 r6 = r0.i0
            bu8 r7 = r0.h0
            defpackage.x32.R(r8)
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
            goto L4a
        L2f:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.qi0.p(r5)
            r5 = 0
            return r5
        L36:
            defpackage.x32.R(r8)
        L39:
            r0.h0 = r5
            r0.i0 = r7
            r0.j0 = r6
            r0.l0 = r2
            java.lang.Object r8 = r5.d(r7, r0)
            jm1 r1 = defpackage.jm1.X
            if (r8 != r1) goto L4a
            return r1
        L4a:
            jn6 r8 = (defpackage.jn6) r8
            r1 = 0
            boolean r3 = f(r8, r6, r1)
            if (r3 == 0) goto L39
            java.util.List r5 = r8.a
            java.lang.Object r5 = r5.get(r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly8.a(bu8, boolean, kn6, ek1):java.lang.Object");
    }

    public static /* synthetic */ Object b(bu8 bu8Var, ek1 ek1Var, int i) {
        return a(bu8Var, (i & 1) != 0, (i & 2) != 0 ? kn6.Y : kn6.X, ek1Var);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final java.lang.Object c(defpackage.bu8 r5, defpackage.kn6 r6, defpackage.t90 r7) {
        /*
            boolean r0 = r7 instanceof defpackage.cy8
            if (r0 == 0) goto L13
            r0 = r7
            cy8 r0 = (defpackage.cy8) r0
            int r1 = r0.k0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k0 = r1
            goto L18
        L13:
            cy8 r0 = new cy8
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.j0
            int r1 = r0.k0
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2c
            kn6 r5 = r0.i0
            bu8 r6 = r0.h0
            defpackage.x32.R(r7)
            r4 = r6
            r6 = r5
            r5 = r4
            goto L45
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.qi0.p(r5)
            r5 = 0
            return r5
        L33:
            defpackage.x32.R(r7)
        L36:
            r0.h0 = r5
            r0.i0 = r6
            r0.k0 = r2
            java.lang.Object r7 = r5.d(r6, r0)
            jm1 r1 = defpackage.jm1.X
            if (r7 != r1) goto L45
            return r1
        L45:
            jn6 r7 = (defpackage.jn6) r7
            r1 = 0
            boolean r3 = f(r7, r1, r2)
            if (r3 == 0) goto L36
            java.util.List r5 = r7.a
            java.lang.Object r5 = r5.get(r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly8.c(bu8, kn6, t90):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004c A[LOOP:0: B:19:0x004a->B:20:0x004c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003d -> B:18:0x0040). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(bu8 bu8Var, fk1 fk1Var) {
        dy8 dy8Var;
        jm1 jm1Var;
        int size;
        int i;
        int i2;
        int size2;
        if (fk1Var instanceof dy8) {
            dy8Var = (dy8) fk1Var;
            int i3 = dy8Var.j0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dy8Var.j0 = i3 - Integer.MIN_VALUE;
            } else {
                dy8Var = new dy8(fk1Var);
            }
        }
        Object objD = dy8Var.i0;
        int i4 = dy8Var.j0;
        if (i4 == 0) {
            x32.R(objD);
            dy8Var.h0 = bu8Var;
            dy8Var.j0 = 1;
            objD = bu8Var.d(kn6.Y, dy8Var);
            jm1Var = jm1.X;
            if (objD == jm1Var) {
            }
            jn6 jn6Var = (jn6) objD;
            List list = jn6Var.a;
            size = list.size();
            i = 0;
            while (i2 < size) {
            }
            List list2 = jn6Var.a;
            size2 = list2.size();
            while (i < size2) {
            }
            return dj9.a;
        }
        if (i4 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        bu8Var = dy8Var.h0;
        x32.R(objD);
        jn6 jn6Var2 = (jn6) objD;
        List list3 = jn6Var2.a;
        size = list3.size();
        i = 0;
        for (i2 = 0; i2 < size; i2++) {
            ((rn6) list3.get(i2)).a();
        }
        List list22 = jn6Var2.a;
        size2 = list22.size();
        while (i < size2) {
            if (((rn6) list22.get(i)).d) {
                dy8Var.h0 = bu8Var;
                dy8Var.j0 = 1;
                objD = bu8Var.d(kn6.Y, dy8Var);
                jm1Var = jm1.X;
                if (objD == jm1Var) {
                    return jm1Var;
                }
                jn6 jn6Var22 = (jn6) objD;
                List list32 = jn6Var22.a;
                size = list32.size();
                i = 0;
                while (i2 < size) {
                }
                List list222 = jn6Var22.a;
                size2 = list222.size();
                while (i < size2) {
                }
            } else {
                i++;
            }
        }
        return dj9.a;
    }

    public static Object e(vn6 vn6Var, h13 h13Var, h13 h13Var2, x13 x13Var, h13 h13Var3, ek1 ek1Var, int i) {
        h13 h13Var4 = (i & 1) != 0 ? null : h13Var;
        h13 h13Var5 = (i & 2) != 0 ? null : h13Var2;
        if ((i & 4) != 0) {
            x13Var = a;
        }
        Object objG = r55.G(new f81((Object) vn6Var, (Object) h13Var4, (Object) h13Var5, (Object) x13Var, (Object) ((i & 8) != 0 ? null : h13Var3), (ek1) null, (byte) 17), ek1Var);
        return objG == jm1.X ? objG : dj9.a;
    }

    public static final boolean f(jn6 jn6Var, boolean z, boolean z2) {
        if (z2) {
            List list = jn6Var.a;
            int size = list.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((rn6) list.get(i)).i != 2) {
                        break;
                    }
                    i++;
                } else if ((jn6Var.d & 33) == 0) {
                    return false;
                }
            }
        }
        List list2 = jn6Var.a;
        int size2 = list2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            rn6 rn6Var = (rn6) list2.get(i2);
            if (!(z ? s22.p(rn6Var) : s22.q(rn6Var))) {
                return false;
            }
        }
        return true;
    }

    public static yi8 g(im1 im1Var, t14 t14Var, v13 v13Var) {
        return rr5.Y(im1Var, null, lm1.h0, new dl8(t14Var, v13Var, null, (byte) 2), 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03ad  */
    /* JADX WARN: Type inference failed for: r0v23, types: [t14] */
    /* JADX WARN: Type inference failed for: r15v21, types: [h13, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object h(bu8 bu8Var, im1 im1Var, ev6 ev6Var, h13 h13Var, h13 h13Var2, x13 x13Var, h13 h13Var3, t90 t90Var) {
        hy8 hy8Var;
        ev6 ev6Var2;
        h13 h13Var4;
        h13 h13Var5;
        x13 x13Var2;
        bu8 bu8Var2;
        h13 h13Var6;
        im1 im1Var2;
        dj9 dj9Var;
        yi8 yi8VarY;
        ev6 ev6Var3;
        rn6 rn6Var;
        h13 h13Var7;
        bu8 bu8Var3;
        h13 h13Var8;
        ev6 ev6Var4;
        h13 h13Var9;
        h13 h13Var10;
        t14 t14Var;
        bu8 bu8Var4;
        im1 im1Var3;
        ev6 ev6Var5;
        h13 h13Var11;
        x13 x13Var3;
        rn6 rn6Var2;
        x13 x13Var4;
        kn6 kn6Var;
        jy4 jy4Var;
        Object objG;
        bu8 bu8Var5;
        h13 h13Var12;
        h13 h13Var13;
        h13 h13Var14;
        rn6 rn6Var3;
        Object obj;
        ky4 ky4Var;
        ek1 ek1Var;
        ev6 ev6Var6;
        im1 im1Var4;
        t14 t14Var2;
        rn6 rn6Var4;
        ek1 ek1Var2;
        ev6 ev6Var7;
        rn6 rn6Var5;
        t14 t14Var3;
        rn6 rn6Var6;
        rn6 rn6Var7;
        ev6 ev6Var8;
        h13 h13Var15;
        h13 h13Var16;
        bu8 bu8Var6;
        t14 t14Var4;
        rn6 rn6Var8;
        h13 h13Var17;
        im1 im1Var5;
        h13 h13Var18;
        ek1 ek1Var3;
        rn6 rn6Var9;
        ek1 ek1Var4;
        ?? r15;
        ky4 ky4Var2;
        t14 t14Var5;
        im1 im1Var6;
        ek1 ek1Var5;
        if (t90Var instanceof hy8) {
            hy8Var = (hy8) t90Var;
            int i = hy8Var.r0;
            if ((i & Integer.MIN_VALUE) != 0) {
                hy8Var.r0 = i - Integer.MIN_VALUE;
            } else {
                hy8Var = new hy8(t90Var);
            }
        }
        Object objJ = hy8Var.q0;
        int i2 = hy8Var.r0;
        lm1 lm1Var = lm1.h0;
        kn6 kn6Var2 = kn6.Y;
        jy4 jy4Var2 = jy4.a;
        a92 a92Var = a;
        dj9 dj9Var2 = dj9.a;
        jm1 jm1Var = jm1.X;
        switch (i2) {
            case 0:
                x32.R(objJ);
                hy8Var.h0 = bu8Var;
                hy8Var.i0 = im1Var;
                ev6Var2 = ev6Var;
                hy8Var.j0 = ev6Var2;
                h13Var4 = h13Var;
                hy8Var.k0 = h13Var4;
                h13Var5 = h13Var2;
                hy8Var.l0 = h13Var5;
                x13Var2 = x13Var;
                hy8Var.m0 = x13Var2;
                hy8Var.n0 = h13Var3;
                hy8Var.r0 = 1;
                Object objB = b(bu8Var, hy8Var, 3);
                if (objB != jm1Var) {
                    bu8Var2 = bu8Var;
                    h13Var6 = h13Var3;
                    im1Var2 = im1Var;
                    objJ = objB;
                    rn6 rn6Var10 = (rn6) objJ;
                    rn6Var10.a();
                    dj9Var = dj9Var2;
                    ek1 ek1Var6 = null;
                    yi8VarY = rr5.Y(im1Var2, null, lm1Var, new fy8(ev6Var2, ek1Var6, (byte) 1), 1);
                    if (x13Var2 == a92Var) {
                        ev6 ev6Var9 = ev6Var2;
                        iy8 iy8Var = new iy8(x13Var2, ev6Var9, rn6Var10, ek1Var6, (byte) 0);
                        ev6Var3 = ev6Var9;
                        rn6Var = rn6Var10;
                        g(im1Var2, yi8VarY, iy8Var);
                    } else {
                        ev6Var3 = ev6Var2;
                        rn6Var = rn6Var10;
                    }
                    if (h13Var5 != null) {
                        hy8Var.h0 = bu8Var2;
                        hy8Var.i0 = im1Var2;
                        hy8Var.j0 = ev6Var3;
                        hy8Var.k0 = h13Var4;
                        hy8Var.l0 = h13Var5;
                        hy8Var.m0 = x13Var2;
                        hy8Var.n0 = h13Var6;
                        hy8Var.o0 = yi8VarY;
                        hy8Var.r0 = 2;
                        Object objJ2 = j(bu8Var2, kn6Var2, hy8Var);
                        if (objJ2 != jm1Var) {
                            h13Var10 = h13Var6;
                            t14Var = yi8VarY;
                            bu8Var4 = bu8Var2;
                            im1Var3 = im1Var2;
                            ev6Var5 = ev6Var3;
                            objJ = objJ2;
                            x13 x13Var5 = x13Var2;
                            h13Var11 = h13Var4;
                            x13Var3 = x13Var5;
                            rn6Var2 = (rn6) objJ;
                            ev6 ev6Var10 = ev6Var5;
                            x13Var4 = x13Var3;
                            ev6Var4 = ev6Var10;
                            if (rn6Var2 == null) {
                                kn6Var = kn6Var2;
                                jy4Var = jy4Var2;
                                objG = g(im1Var3, t14Var, new ey8(ev6Var4, null, (byte) 3));
                            } else {
                                kn6Var = kn6Var2;
                                jy4Var = jy4Var2;
                                rn6Var2.a();
                                objG = g(im1Var3, t14Var, new ey8(ev6Var4, null, (byte) 4));
                            }
                            if (rn6Var2 != null) {
                                if (h13Var11 != null) {
                                    hy8Var.h0 = bu8Var4;
                                    hy8Var.i0 = im1Var3;
                                    hy8Var.j0 = ev6Var4;
                                    hy8Var.k0 = h13Var11;
                                    hy8Var.l0 = h13Var5;
                                    hy8Var.m0 = x13Var4;
                                    hy8Var.n0 = h13Var10;
                                    hy8Var.o0 = rn6Var2;
                                    hy8Var.p0 = objG;
                                    hy8Var.r0 = 5;
                                    Object obj2 = objG;
                                    Object objE = bu8Var4.E(bu8Var4.l().a(), new ev7(rn6Var2, null), hy8Var);
                                    if (objE != jm1Var) {
                                        bu8Var5 = bu8Var4;
                                        h13Var12 = h13Var5;
                                        h13Var13 = h13Var11;
                                        h13Var14 = h13Var10;
                                        rn6Var3 = rn6Var2;
                                        objJ = objE;
                                        obj = obj2;
                                        rn6Var4 = (rn6) objJ;
                                        if (rn6Var4 == null) {
                                            ek1 ek1Var7 = null;
                                            yi8 yi8VarY2 = rr5.Y(im1Var3, null, lm1Var, new d7(obj, ev6Var4, ek1Var7, (byte) 21), 1);
                                            if (x13Var4 != a92Var) {
                                                ev6 ev6Var11 = ev6Var4;
                                                iy8 iy8Var2 = new iy8(x13Var4, ev6Var11, rn6Var4, ek1Var7, (byte) 1);
                                                ev6Var7 = ev6Var11;
                                                rn6Var5 = rn6Var4;
                                                ek1Var2 = null;
                                                g(im1Var3, yi8VarY2, iy8Var2);
                                            } else {
                                                ek1Var2 = null;
                                                ev6Var7 = ev6Var4;
                                                rn6Var5 = rn6Var4;
                                            }
                                            if (h13Var12 == null) {
                                                hy8Var.h0 = im1Var3;
                                                hy8Var.i0 = ev6Var7;
                                                hy8Var.j0 = h13Var13;
                                                hy8Var.k0 = h13Var14;
                                                hy8Var.l0 = yi8VarY2;
                                                hy8Var.m0 = rn6Var3;
                                                hy8Var.n0 = ek1Var2;
                                                hy8Var.o0 = ek1Var2;
                                                hy8Var.p0 = ek1Var2;
                                                hy8Var.r0 = 6;
                                                objJ = j(bu8Var5, kn6Var, hy8Var);
                                                if (objJ != jm1Var) {
                                                    rn6 rn6Var11 = rn6Var3;
                                                    t14Var4 = yi8VarY2;
                                                    rn6Var8 = rn6Var11;
                                                    h13Var17 = h13Var14;
                                                    im1Var5 = im1Var3;
                                                    h13Var18 = h13Var13;
                                                    ek1Var3 = ek1Var2;
                                                    rn6Var9 = (rn6) objJ;
                                                    ek1Var4 = ek1Var3;
                                                    if (rn6Var9 != null) {
                                                        rn6Var9.a();
                                                        g(im1Var5, t14Var4, new ey8(ev6Var7, ek1Var4, (byte) 5));
                                                        h13Var18.b(new dy5(rn6Var9.c));
                                                        return dj9Var;
                                                    }
                                                    g(im1Var5, t14Var4, new ey8(ev6Var7, ek1Var4, (byte) 6));
                                                    if (h13Var17 != null) {
                                                        h13Var17.b(new dy5(rn6Var8.c));
                                                        return dj9Var;
                                                    }
                                                }
                                            } else {
                                                hy8Var.h0 = bu8Var5;
                                                hy8Var.i0 = im1Var3;
                                                hy8Var.j0 = ev6Var7;
                                                hy8Var.k0 = h13Var13;
                                                hy8Var.l0 = h13Var12;
                                                hy8Var.m0 = h13Var14;
                                                hy8Var.n0 = yi8VarY2;
                                                hy8Var.o0 = rn6Var3;
                                                hy8Var.p0 = rn6Var5;
                                                hy8Var.r0 = 7;
                                                Object objI = i(bu8Var5, kn6Var, hy8Var);
                                                if (objI != jm1Var) {
                                                    h13 h13Var19 = h13Var14;
                                                    t14Var3 = yi8VarY2;
                                                    rn6Var6 = rn6Var5;
                                                    objJ = objI;
                                                    rn6Var7 = rn6Var3;
                                                    ev6Var8 = ev6Var7;
                                                    h13Var15 = h13Var19;
                                                    h13Var16 = h13Var13;
                                                    bu8Var6 = bu8Var5;
                                                    r15 = ek1Var2;
                                                    ky4Var2 = (ky4) objJ;
                                                    if (tt3.o0(ky4Var2, jy4Var)) {
                                                        if (ky4Var2 instanceof iy4) {
                                                            rn6 rn6Var12 = rn6Var7;
                                                            rn6Var9 = ((iy4) ky4Var2).a;
                                                            rn6Var8 = rn6Var12;
                                                            h13Var17 = h13Var15;
                                                            im1Var5 = im1Var3;
                                                        } else {
                                                            if (!(ky4Var2 instanceof hy4)) {
                                                                k91.d();
                                                                return null;
                                                            }
                                                            rn6Var8 = rn6Var7;
                                                            h13Var17 = h13Var15;
                                                            im1Var5 = im1Var3;
                                                            rn6Var9 = r15;
                                                        }
                                                        ev6Var7 = ev6Var8;
                                                        t14Var4 = t14Var3;
                                                        h13Var18 = h13Var16;
                                                        ek1Var4 = r15;
                                                        if (rn6Var9 != null) {
                                                        }
                                                    } else {
                                                        h13Var12.b(new dy5(rn6Var6.c));
                                                        hy8Var.h0 = im1Var3;
                                                        hy8Var.i0 = ev6Var8;
                                                        hy8Var.j0 = t14Var3;
                                                        hy8Var.k0 = r15;
                                                        hy8Var.l0 = r15;
                                                        hy8Var.m0 = r15;
                                                        hy8Var.n0 = r15;
                                                        hy8Var.o0 = r15;
                                                        hy8Var.p0 = r15;
                                                        hy8Var.r0 = 8;
                                                        if (d(bu8Var6, hy8Var) != jm1Var) {
                                                            t14Var5 = t14Var3;
                                                            im1Var6 = im1Var3;
                                                            ek1Var5 = r15;
                                                            g(im1Var6, t14Var5, new ey8(ev6Var8, ek1Var5, (byte) 7));
                                                            return dj9Var;
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (h13Var14 != null) {
                                            h13Var14.b(new dy5(rn6Var3.c));
                                            return dj9Var;
                                        }
                                    }
                                } else if (h13Var10 != null) {
                                    h13Var10.b(new dy5(rn6Var2.c));
                                    return dj9Var;
                                }
                            }
                            return dj9Var;
                        }
                    } else {
                        hy8Var.h0 = bu8Var2;
                        hy8Var.i0 = im1Var2;
                        hy8Var.j0 = ev6Var3;
                        hy8Var.k0 = h13Var4;
                        hy8Var.l0 = h13Var5;
                        hy8Var.m0 = x13Var2;
                        hy8Var.n0 = h13Var6;
                        hy8Var.o0 = rn6Var;
                        hy8Var.p0 = yi8VarY;
                        hy8Var.r0 = 3;
                        Object objI2 = i(bu8Var2, kn6Var2, hy8Var);
                        if (objI2 != jm1Var) {
                            h13 h13Var20 = h13Var5;
                            h13Var7 = h13Var6;
                            bu8Var3 = bu8Var2;
                            h13Var8 = h13Var4;
                            ev6Var4 = ev6Var3;
                            objJ = objI2;
                            h13Var9 = h13Var20;
                            ky4Var = (ky4) objJ;
                            if (tt3.o0(ky4Var, jy4Var2)) {
                                if (ky4Var instanceof iy4) {
                                    rn6Var2 = ((iy4) ky4Var).a;
                                } else {
                                    if (!(ky4Var instanceof hy4)) {
                                        k91.d();
                                        return null;
                                    }
                                    rn6Var2 = null;
                                }
                                yi8 yi8Var = yi8VarY;
                                bu8Var4 = bu8Var3;
                                t14Var = yi8Var;
                                im1 im1Var7 = im1Var2;
                                x13Var4 = x13Var2;
                                h13Var11 = h13Var8;
                                im1Var3 = im1Var7;
                                h13Var10 = h13Var7;
                                h13Var5 = h13Var9;
                                if (rn6Var2 == null) {
                                }
                                if (rn6Var2 != null) {
                                }
                                return dj9Var;
                            }
                            h13Var9.b(new dy5(rn6Var.c));
                            hy8Var.h0 = im1Var2;
                            hy8Var.i0 = ev6Var4;
                            hy8Var.j0 = yi8VarY;
                            ek1Var = null;
                            hy8Var.k0 = null;
                            hy8Var.l0 = null;
                            hy8Var.m0 = null;
                            hy8Var.n0 = null;
                            hy8Var.o0 = null;
                            hy8Var.p0 = null;
                            hy8Var.r0 = 4;
                            if (d(bu8Var3, hy8Var) != jm1Var) {
                                ev6Var6 = ev6Var4;
                                im1Var4 = im1Var2;
                                t14Var2 = yi8VarY;
                                g(im1Var4, t14Var2, new ey8(ev6Var6, ek1Var, (byte) 2));
                                return dj9Var;
                            }
                        }
                    }
                }
                return jm1Var;
            case 1:
                h13Var6 = (h13) hy8Var.n0;
                x13 x13Var6 = (x13) hy8Var.m0;
                h13 h13Var21 = (h13) hy8Var.l0;
                h13 h13Var22 = hy8Var.k0;
                ev6 ev6Var12 = (ev6) hy8Var.j0;
                im1Var2 = (im1) hy8Var.i0;
                bu8Var2 = (bu8) hy8Var.h0;
                x32.R(objJ);
                x13Var2 = x13Var6;
                ev6Var2 = ev6Var12;
                h13Var5 = h13Var21;
                h13Var4 = h13Var22;
                rn6 rn6Var102 = (rn6) objJ;
                rn6Var102.a();
                dj9Var = dj9Var2;
                ek1 ek1Var62 = null;
                yi8VarY = rr5.Y(im1Var2, null, lm1Var, new fy8(ev6Var2, ek1Var62, (byte) 1), 1);
                if (x13Var2 == a92Var) {
                }
                if (h13Var5 != null) {
                }
                return jm1Var;
            case 2:
                t14Var = (t14) hy8Var.o0;
                h13Var10 = (h13) hy8Var.n0;
                x13Var3 = (x13) hy8Var.m0;
                h13Var5 = (h13) hy8Var.l0;
                h13Var11 = hy8Var.k0;
                ev6Var5 = (ev6) hy8Var.j0;
                im1Var3 = (im1) hy8Var.i0;
                bu8Var4 = (bu8) hy8Var.h0;
                x32.R(objJ);
                dj9Var = dj9Var2;
                rn6Var2 = (rn6) objJ;
                ev6 ev6Var102 = ev6Var5;
                x13Var4 = x13Var3;
                ev6Var4 = ev6Var102;
                if (rn6Var2 == null) {
                }
                if (rn6Var2 != null) {
                }
                return dj9Var;
            case 3:
                ?? r0 = (t14) hy8Var.p0;
                rn6Var = (rn6) hy8Var.o0;
                h13 h13Var23 = (h13) hy8Var.n0;
                x13 x13Var7 = (x13) hy8Var.m0;
                h13 h13Var24 = (h13) hy8Var.l0;
                h13 h13Var25 = hy8Var.k0;
                ev6 ev6Var13 = (ev6) hy8Var.j0;
                im1 im1Var8 = (im1) hy8Var.i0;
                bu8Var3 = (bu8) hy8Var.h0;
                x32.R(objJ);
                dj9Var = dj9Var2;
                h13Var9 = h13Var24;
                h13Var8 = h13Var25;
                x13Var2 = x13Var7;
                h13Var7 = h13Var23;
                ev6Var4 = ev6Var13;
                im1Var2 = im1Var8;
                yi8VarY = r0;
                ky4Var = (ky4) objJ;
                if (tt3.o0(ky4Var, jy4Var2)) {
                }
                break;
            case 4:
                t14Var2 = (t14) hy8Var.j0;
                ev6Var6 = (ev6) hy8Var.i0;
                im1Var4 = (im1) hy8Var.h0;
                x32.R(objJ);
                dj9Var = dj9Var2;
                ek1Var = null;
                g(im1Var4, t14Var2, new ey8(ev6Var6, ek1Var, (byte) 2));
                return dj9Var;
            case 5:
                Object obj3 = (t14) hy8Var.p0;
                rn6Var3 = (rn6) hy8Var.o0;
                h13Var14 = (h13) hy8Var.n0;
                x13Var4 = (x13) hy8Var.m0;
                h13Var12 = (h13) hy8Var.l0;
                h13Var13 = hy8Var.k0;
                ev6Var4 = (ev6) hy8Var.j0;
                im1Var3 = (im1) hy8Var.i0;
                bu8 bu8Var7 = (bu8) hy8Var.h0;
                x32.R(objJ);
                kn6Var = kn6Var2;
                jy4Var = jy4Var2;
                dj9Var = dj9Var2;
                bu8Var5 = bu8Var7;
                obj = obj3;
                rn6Var4 = (rn6) objJ;
                if (rn6Var4 == null) {
                }
                break;
            case 6:
                rn6Var8 = (rn6) hy8Var.m0;
                t14Var4 = (t14) hy8Var.l0;
                h13Var17 = hy8Var.k0;
                h13Var18 = (h13) hy8Var.j0;
                ev6Var7 = (ev6) hy8Var.i0;
                im1Var5 = (im1) hy8Var.h0;
                x32.R(objJ);
                dj9Var = dj9Var2;
                ek1Var3 = null;
                rn6Var9 = (rn6) objJ;
                ek1Var4 = ek1Var3;
                if (rn6Var9 != null) {
                }
                break;
            case 7:
                rn6Var6 = (rn6) hy8Var.p0;
                rn6 rn6Var13 = (rn6) hy8Var.o0;
                t14Var3 = (t14) hy8Var.n0;
                h13Var15 = (h13) hy8Var.m0;
                h13 h13Var26 = (h13) hy8Var.l0;
                h13Var16 = hy8Var.k0;
                ev6 ev6Var14 = (ev6) hy8Var.j0;
                im1 im1Var9 = (im1) hy8Var.i0;
                bu8Var6 = (bu8) hy8Var.h0;
                x32.R(objJ);
                rn6Var7 = rn6Var13;
                ev6Var8 = ev6Var14;
                jy4Var = jy4Var2;
                dj9Var = dj9Var2;
                r15 = 0;
                h13Var12 = h13Var26;
                im1Var3 = im1Var9;
                ky4Var2 = (ky4) objJ;
                if (tt3.o0(ky4Var2, jy4Var)) {
                }
                break;
            case 8:
                t14Var5 = (t14) hy8Var.j0;
                ev6Var8 = (ev6) hy8Var.i0;
                im1Var6 = (im1) hy8Var.h0;
                x32.R(objJ);
                dj9Var = dj9Var2;
                ek1Var5 = null;
                g(im1Var6, t14Var5, new ey8(ev6Var8, ek1Var5, (byte) 7));
                return dj9Var;
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object i(bu8 bu8Var, kn6 kn6Var, fk1 fk1Var) {
        jy8 jy8Var;
        ad7 ad7Var;
        if (fk1Var instanceof jy8) {
            jy8Var = (jy8) fk1Var;
            int i = jy8Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                jy8Var.j0 = i - Integer.MIN_VALUE;
            } else {
                jy8Var = new jy8(fk1Var);
            }
        }
        Object obj = jy8Var.i0;
        int i2 = jy8Var.j0;
        ek1 ek1Var = null;
        try {
            if (i2 == 0) {
                ad7 ad7VarE = yf9.e(obj);
                ad7VarE.X = hy4.a;
                long jC = bu8Var.l().c();
                v13 fx2Var = new fx2(kn6Var, ad7VarE, ek1Var, (byte) 3);
                jy8Var.h0 = ad7VarE;
                jy8Var.j0 = 1;
                Object objY = bu8Var.y(jC, fx2Var, jy8Var);
                Object obj2 = jm1.X;
                if (objY == obj2) {
                    return obj2;
                }
                ad7Var = ad7VarE;
            } else {
                if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ad7Var = jy8Var.h0;
                x32.R(obj);
            }
            return ad7Var.X;
        } catch (ln6 unused) {
            return jy4.a;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ad, code lost:
    
        if (r0 == r7) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c7, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00ad -> B:13:0x0031). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object j(bu8 bu8Var, kn6 kn6Var, t90 t90Var) {
        ky8 ky8Var;
        bu8 bu8Var2;
        ky8 ky8Var2;
        kn6 kn6Var2;
        bu8 bu8Var3;
        kn6 kn6Var3;
        int size;
        int i;
        Object objD;
        if (t90Var instanceof ky8) {
            ky8Var = (ky8) t90Var;
            int i2 = ky8Var.k0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ky8Var.k0 = i2 - Integer.MIN_VALUE;
            } else {
                ky8Var = new ky8(t90Var);
            }
        }
        Object objD2 = ky8Var.j0;
        int i3 = ky8Var.k0;
        jm1 jm1Var = jm1.X;
        if (i3 == 0) {
            x32.R(objD2);
            bu8Var2 = bu8Var;
            ky8Var2 = ky8Var;
            kn6Var2 = kn6Var;
            ky8Var2.h0 = bu8Var2;
            ky8Var2.i0 = kn6Var2;
            ky8Var2.k0 = 1;
            objD = bu8Var2.d(kn6Var2, ky8Var2);
            if (objD != jm1Var) {
            }
            return jm1Var;
        }
        if (i3 == 1) {
            kn6Var3 = ky8Var.i0;
            bu8Var3 = ky8Var.h0;
            x32.R(objD2);
            List list = ((jn6) objD2).a;
            size = list.size();
            while (i < size) {
            }
            return list.get(0);
        }
        if (i3 != 2) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kn6Var3 = ky8Var.i0;
        bu8Var3 = ky8Var.h0;
        x32.R(objD2);
        kn6 kn6Var4 = kn6Var3;
        ky8Var2 = ky8Var;
        kn6Var2 = kn6Var4;
        List list2 = ((jn6) objD2).a;
        int size2 = list2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            if (((rn6) list2.get(i4)).c()) {
                break;
            }
        }
        bu8Var2 = bu8Var3;
        ky8Var2.h0 = bu8Var2;
        ky8Var2.i0 = kn6Var2;
        ky8Var2.k0 = 1;
        objD = bu8Var2.d(kn6Var2, ky8Var2);
        if (objD != jm1Var) {
            bu8Var3 = bu8Var2;
            objD2 = objD;
            ky8 ky8Var3 = ky8Var2;
            kn6Var3 = kn6Var2;
            ky8Var = ky8Var3;
            List list3 = ((jn6) objD2).a;
            size = list3.size();
            for (i = 0; i < size; i++) {
                if (!s22.r((rn6) list3.get(i))) {
                    int size3 = list3.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        rn6 rn6Var = (rn6) list3.get(i5);
                        if (rn6Var.c() || s22.P(rn6Var, bu8Var3.i0.C0, bu8Var3.j())) {
                            break;
                        }
                    }
                    ky8Var.h0 = bu8Var3;
                    ky8Var.i0 = kn6Var3;
                    ky8Var.k0 = 2;
                    objD2 = bu8Var3.d(kn6.Z, ky8Var);
                }
            }
            return list3.get(0);
        }
        return jm1Var;
    }
}
