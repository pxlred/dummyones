package defpackage;

import android.graphics.RectF;
import android.util.Rational;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uw implements Comparator {
    public final /* synthetic */ byte X = 0;
    public final Object Y;
    public final Serializable Z;

    public uw(Rational rational, Rational rational2) {
        this.Z = rational2 == null ? new Rational(4, 3) : rational2;
        this.Y = b(rational);
    }

    public static float a(RectF rectF, RectF rectF2) {
        return (rectF.width() < rectF2.width() ? rectF.width() : rectF2.width()) * (rectF.height() < rectF2.height() ? rectF.height() : rectF2.height());
    }

    public RectF b(Rational rational) {
        float fFloatValue = rational.floatValue();
        Rational rational2 = (Rational) this.Z;
        return fFloatValue == rational2.floatValue() ? new RectF(0.0f, 0.0f, rational2.getNumerator(), rational2.getDenominator()) : rational.floatValue() > rational2.floatValue() ? new RectF(0.0f, 0.0f, rational2.getNumerator(), (rational.getDenominator() * rational2.getNumerator()) / rational.getNumerator()) : new RectF(0.0f, 0.0f, (rational.getNumerator() * rational2.getDenominator()) / rational.getDenominator(), rational2.getDenominator());
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.X;
        Object obj3 = this.Y;
        switch (b) {
            case 0:
                Rational rational = (Rational) obj;
                Rational rational2 = (Rational) obj2;
                RectF rectF = (RectF) obj3;
                boolean z = false;
                if (rational.equals(rational2)) {
                    return 0;
                }
                RectF rectFB = b(rational);
                RectF rectFB2 = b(rational2);
                boolean z2 = rectFB.width() >= rectF.width() && rectFB.height() >= rectF.height();
                if (rectFB2.width() >= rectF.width() && rectFB2.height() >= rectF.height()) {
                    z = true;
                }
                if (z2 && z) {
                    return (int) Math.signum((rectFB.height() * rectFB.width()) - (rectFB2.height() * rectFB2.width()));
                }
                if (z2) {
                    return -1;
                }
                if (z) {
                    return 1;
                }
                return -((int) Math.signum(a(rectFB, rectF) - a(rectFB2, rectF)));
            default:
                ArrayList arrayList = (ArrayList) obj3;
                double dDoubleValue = ((Number) arrayList.get(((Number) obj2).intValue())).doubleValue();
                int[] iArr = (int[]) this.Z;
                return Double.valueOf(dDoubleValue - iArr[r8]).compareTo(Double.valueOf(((Number) arrayList.get(((Number) obj).intValue())).doubleValue() - iArr[r7]));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public uw(ArrayList arrayList, int[] iArr) {
        this.Y = arrayList;
        this.Z = iArr;
    }
}
