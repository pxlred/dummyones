package defpackage;

import android.hardware.camera2.params.InputConfiguration;
import android.media.MediaCodec;
import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ky7 extends gy7 {
    public final no3 j = new no3();
    public boolean k = true;
    public final StringBuilder l = new StringBuilder();
    public boolean m = false;
    public final ArrayList n = new ArrayList();

    public final void a(ly7 ly7Var) {
        cd9 cd9Var = this.b;
        HashSet hashSet = (HashSet) cd9Var.Z;
        ut0 ut0Var = ly7Var.g;
        k26 k26Var = ut0Var.b;
        int i = ut0Var.c;
        if (i != -1) {
            this.m = true;
            int i2 = cd9Var.Y;
            List list = ly7.j;
            if (list.indexOf(Integer.valueOf(i)) < list.indexOf(Integer.valueOf(i2))) {
                i = i2;
            }
            cd9Var.Y = i;
        }
        Range rangeA = ut0Var.a();
        Range range = z30.h;
        boolean zEquals = rangeA.equals(range);
        StringBuilder sb = this.l;
        if (!zEquals) {
            mq5 mq5Var = (mq5) cd9Var.h0;
            i30 i30Var = ut0.f;
            boolean zEquals2 = ((Range) mq5Var.a(i30Var, range)).equals(range);
            mq5 mq5Var2 = (mq5) cd9Var.h0;
            if (zEquals2) {
                mq5Var2.y(i30Var, rangeA);
            } else if (!((Range) mq5Var2.a(i30Var, range)).equals(rangeA)) {
                this.k = false;
                String str = "Different ExpectedFrameRateRange values; current = " + ((Range) ((mq5) cd9Var.h0).a(i30Var, range)) + ", new = " + rangeA;
                o32.D("ValidatingBuilder", str);
                sb.append(str);
            }
        }
        i30 i30Var2 = im9.c0;
        Integer num = (Integer) k26Var.a(i30Var2, 0);
        Objects.requireNonNull(num);
        int iIntValue = num.intValue();
        if (iIntValue != 0 && iIntValue != 0) {
            ((mq5) cd9Var.h0).y(i30Var2, num);
        }
        i30 i30Var3 = im9.d0;
        Integer num2 = (Integer) k26Var.a(i30Var3, 0);
        Objects.requireNonNull(num2);
        int iIntValue2 = num2.intValue();
        if (iIntValue2 != 0 && iIntValue2 != 0) {
            ((mq5) cd9Var.h0).y(i30Var3, num2);
        }
        ((br5) cd9Var.j0).a.putAll((Map) ut0Var.e.a);
        this.c.addAll(ly7Var.c);
        this.d.addAll(ly7Var.d);
        cd9Var.d(ut0Var.d);
        this.e.addAll(ly7Var.e);
        jy7 jy7Var = ly7Var.f;
        if (jy7Var != null) {
            this.n.add(jy7Var);
        }
        InputConfiguration inputConfiguration = ly7Var.i;
        if (inputConfiguration != null) {
            this.g = inputConfiguration;
        }
        ArrayList arrayList = ly7Var.a;
        LinkedHashSet<x30> linkedHashSet = this.a;
        linkedHashSet.addAll(arrayList);
        hashSet.addAll(Collections.unmodifiableList(ut0Var.a));
        ArrayList arrayList2 = new ArrayList();
        for (x30 x30Var : linkedHashSet) {
            arrayList2.add(x30Var.a);
            Iterator it = x30Var.b.iterator();
            while (it.hasNext()) {
                arrayList2.add((oz1) it.next());
            }
        }
        if (!arrayList2.containsAll(hashSet)) {
            o32.z("ValidatingBuilder", "Invalid configuration due to capture request surfaces are not a subset of surfaces");
            this.k = false;
            sb.append("Invalid configuration due to capture request surfaces are not a subset of surfaces");
        }
        int i3 = ly7Var.h;
        int i4 = this.h;
        if (i3 != i4 && i3 != 0 && i4 != 0) {
            o32.z("ValidatingBuilder", "Invalid configuration due to that two non-default session types are set");
            this.k = false;
            sb.append("Invalid configuration due to that two non-default session types are set");
        } else if (i3 != 0) {
            this.h = i3;
        }
        x30 x30Var2 = ly7Var.b;
        if (x30Var2 != null) {
            x30 x30Var3 = this.i;
            if (x30Var3 == x30Var2 || x30Var3 == null) {
                this.i = x30Var2;
            } else {
                o32.z("ValidatingBuilder", "Invalid configuration due to that two different postview output configs are set");
                this.k = false;
                sb.append("Invalid configuration due to that two different postview output configs are set");
            }
        }
        cd9Var.f(k26Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ly7 b() {
        Range range;
        if (!this.k) {
            qi0.n("Unsupported session configuration combination");
            return null;
        }
        ArrayList arrayList = new ArrayList(this.a);
        no3 no3Var = this.j;
        if (no3Var.Y) {
            Collections.sort(arrayList, new vj6(no3Var));
        }
        int i = this.h;
        byte b = 2;
        cd9 cd9Var = this.b;
        if (i == 1 && arrayList.size() == 2 && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                Object obj = arrayList.get(i2);
                i2++;
                oz1 oz1Var = ((x30) obj).a;
                oz1Var.getClass();
                if (tt3.o0(oz1Var.j, MediaCodec.class)) {
                    HashSet hashSet = (HashSet) cd9Var.Z;
                    if (hashSet.isEmpty()) {
                        mq5 mq5Var = (mq5) cd9Var.h0;
                        i30 i30Var = ut0.f;
                        range = (Range) mq5Var.a(i30Var, z30.h);
                        if (range != null) {
                            if (((Number) range.getUpper()).intValue() < 120 || !tt3.o0(range.getLower(), range.getUpper())) {
                                range = null;
                            }
                            if (range != null) {
                                Range range2 = new Range(30, range.getUpper());
                                o32.z("HighSpeedFpsModifier", "Modified high-speed FPS range from " + range + " to " + range2);
                                ((mq5) cd9Var.h0).y(i30Var, range2);
                            }
                        }
                    } else {
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            oz1 oz1Var2 = (oz1) it.next();
                            oz1Var2.getClass();
                            if (tt3.o0(oz1Var2.j, MediaCodec.class)) {
                                break;
                            }
                        }
                        mq5 mq5Var2 = (mq5) cd9Var.h0;
                        i30 i30Var2 = ut0.f;
                        range = (Range) mq5Var2.a(i30Var2, z30.h);
                        if (range != null) {
                        }
                    }
                }
            }
        }
        return new ly7(arrayList, new ArrayList(this.c), new ArrayList(this.d), new ArrayList(this.e), cd9Var.g(), this.n.isEmpty() ? null : new pj3(this, b), this.g, this.h, this.i);
    }

    public final boolean c() {
        return this.m && this.k;
    }
}
