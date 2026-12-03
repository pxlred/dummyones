package com.auvalys.music.feature.update;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import defpackage.qo8;
import defpackage.rr5;
import defpackage.y76;
import defpackage.yi8;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class UpdateCheckJob extends JobService {
    public yi8 X;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        jobParameters.getClass();
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        this.X = rr5.Y(y76.D(applicationContext).b, null, null, new qo8(applicationContext, this, jobParameters, null, (byte) 7), 3);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        jobParameters.getClass();
        yi8 yi8Var = this.X;
        if (yi8Var == null) {
            return false;
        }
        yi8Var.j(null);
        return false;
    }
}
