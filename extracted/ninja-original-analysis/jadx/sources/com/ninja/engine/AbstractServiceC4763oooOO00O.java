package com.ninja.engine;

import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ninja.engine.oooOO00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class AbstractServiceC4763oooOO00O extends Service {
    public static final String OooOoO = "JobIntentService";
    public static final boolean OooOoOO = false;
    public OooO0O0 OooOOoo;
    public OooO00o OooOo0;
    public AbstractC4767OooO0oo OooOo00;
    public final ArrayList<C4764OooO0Oo> OooOoO0;
    public static final Object OooOoo0 = new Object();
    public static final HashMap<ComponentName, AbstractC4767OooO0oo> OooOoo = new HashMap<>();
    public boolean OooOo0O = false;
    public boolean OooOo0o = false;
    public boolean OooOo = false;

    /* JADX INFO: renamed from: com.ninja.engine.oooOO00O$OooO00o */
    public final class OooO00o extends AsyncTask<Void, Void, Void> {
        public OooO00o() {
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            while (true) {
                InterfaceC4765OooO0o0 interfaceC4765OooO0o0OooO00o = AbstractServiceC4763oooOO00O.this.OooO00o();
                if (interfaceC4765OooO0o0OooO00o == null) {
                    return null;
                }
                AbstractServiceC4763oooOO00O.this.OooO0oo(interfaceC4765OooO0o0OooO00o.getIntent());
                interfaceC4765OooO0o0OooO00o.OooOO0();
            }
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void onCancelled(Void r1) {
            AbstractServiceC4763oooOO00O.this.OooOO0();
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r1) {
            AbstractServiceC4763oooOO00O.this.OooOO0();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooOO00O$OooO0O0 */
    public interface OooO0O0 {
        IBinder OooO00o();

        InterfaceC4765OooO0o0 OooO0O0();
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooOO00O$OooO0OO */
    public static final class OooO0OO extends AbstractC4767OooO0oo {
        public final Context OooO0Oo;
        public final PowerManager.WakeLock OooO0o;
        public final PowerManager.WakeLock OooO0o0;
        public boolean OooO0oO;
        public boolean OooO0oo;

        public OooO0OO(Context context, ComponentName componentName) {
            super(componentName);
            this.OooO0Oo = context.getApplicationContext();
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
            this.OooO0o0 = wakeLockNewWakeLock;
            wakeLockNewWakeLock.setReferenceCounted(false);
            PowerManager.WakeLock wakeLockNewWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
            this.OooO0o = wakeLockNewWakeLock2;
            wakeLockNewWakeLock2.setReferenceCounted(false);
        }

        @Override // com.ninja.engine.AbstractServiceC4763oooOO00O.AbstractC4767OooO0oo
        public void OooO00o(Intent intent) {
            Intent intent2 = new Intent(intent);
            intent2.setComponent(this.OooO00o);
            if (this.OooO0Oo.startService(intent2) != null) {
                synchronized (this) {
                    try {
                        if (!this.OooO0oO) {
                            this.OooO0oO = true;
                            if (!this.OooO0oo) {
                                this.OooO0o0.acquire(60000L);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        @Override // com.ninja.engine.AbstractServiceC4763oooOO00O.AbstractC4767OooO0oo
        public void OooO0OO() {
            synchronized (this) {
                try {
                    if (this.OooO0oo) {
                        if (this.OooO0oO) {
                            this.OooO0o0.acquire(60000L);
                        }
                        this.OooO0oo = false;
                        this.OooO0o.release();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.ninja.engine.AbstractServiceC4763oooOO00O.AbstractC4767OooO0oo
        public void OooO0Oo() {
            synchronized (this) {
                try {
                    if (!this.OooO0oo) {
                        this.OooO0oo = true;
                        this.OooO0o.acquire(600000L);
                        this.OooO0o0.release();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.ninja.engine.AbstractServiceC4763oooOO00O.AbstractC4767OooO0oo
        public void OooO0o0() {
            synchronized (this) {
                this.OooO0oO = false;
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooOO00O$OooO0Oo, reason: case insensitive filesystem */
    public final class C4764OooO0Oo implements InterfaceC4765OooO0o0 {
        public final Intent OooO00o;
        public final int OooO0O0;

        public C4764OooO0Oo(Intent intent, int i) {
            this.OooO00o = intent;
            this.OooO0O0 = i;
        }

        @Override // com.ninja.engine.AbstractServiceC4763oooOO00O.InterfaceC4765OooO0o0
        public void OooOO0() {
            AbstractServiceC4763oooOO00O.this.stopSelf(this.OooO0O0);
        }

        @Override // com.ninja.engine.AbstractServiceC4763oooOO00O.InterfaceC4765OooO0o0
        public Intent getIntent() {
            return this.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooOO00O$OooO0o */
    @InterfaceC1300am(26)
    public static final class OooO0o extends JobServiceEngine implements OooO0O0 {
        public static final String OooO0Oo = "JobServiceEngineImpl";
        public static final boolean OooO0o0 = false;
        public final AbstractServiceC4763oooOO00O OooO00o;
        public final Object OooO0O0;
        public JobParameters OooO0OO;

        /* JADX INFO: renamed from: com.ninja.engine.oooOO00O$OooO0o$OooO00o */
        public final class OooO00o implements InterfaceC4765OooO0o0 {
            public final JobWorkItem OooO00o;

            public OooO00o(JobWorkItem jobWorkItem) {
                this.OooO00o = jobWorkItem;
            }

            @Override // com.ninja.engine.AbstractServiceC4763oooOO00O.InterfaceC4765OooO0o0
            public void OooOO0() {
                synchronized (OooO0o.this.OooO0O0) {
                    try {
                        JobParameters jobParameters = OooO0o.this.OooO0OO;
                        if (jobParameters != null) {
                            jobParameters.completeWork(this.OooO00o);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // com.ninja.engine.AbstractServiceC4763oooOO00O.InterfaceC4765OooO0o0
            public Intent getIntent() {
                return this.OooO00o.getIntent();
            }
        }

        public OooO0o(AbstractServiceC4763oooOO00O abstractServiceC4763oooOO00O) {
            super(abstractServiceC4763oooOO00O);
            this.OooO0O0 = new Object();
            this.OooO00o = abstractServiceC4763oooOO00O;
        }

        @Override // com.ninja.engine.AbstractServiceC4763oooOO00O.OooO0O0
        public IBinder OooO00o() {
            return getBinder();
        }

        @Override // com.ninja.engine.AbstractServiceC4763oooOO00O.OooO0O0
        public InterfaceC4765OooO0o0 OooO0O0() {
            synchronized (this.OooO0O0) {
                try {
                    JobParameters jobParameters = this.OooO0OO;
                    if (jobParameters == null) {
                        return null;
                    }
                    JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
                    if (jobWorkItemDequeueWork == null) {
                        return null;
                    }
                    jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(this.OooO00o.getClassLoader());
                    return new OooO00o(jobWorkItemDequeueWork);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStartJob(JobParameters jobParameters) {
            this.OooO0OO = jobParameters;
            this.OooO00o.OooO0o0(false);
            return true;
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStopJob(JobParameters jobParameters) {
            boolean zOooO0O0 = this.OooO00o.OooO0O0();
            synchronized (this.OooO0O0) {
                this.OooO0OO = null;
            }
            return zOooO0O0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooOO00O$OooO0o0, reason: case insensitive filesystem */
    public interface InterfaceC4765OooO0o0 {
        void OooOO0();

        Intent getIntent();
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooOO00O$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC1300am(26)
    public static final class C4766OooO0oO extends AbstractC4767OooO0oo {
        public final JobInfo OooO0Oo;
        public final JobScheduler OooO0o0;

        public C4766OooO0oO(Context context, ComponentName componentName, int i) {
            super(componentName);
            OooO0O0(i);
            this.OooO0Oo = new JobInfo.Builder(i, this.OooO00o).setOverrideDeadline(0L).build();
            this.OooO0o0 = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
        }

        @Override // com.ninja.engine.AbstractServiceC4763oooOO00O.AbstractC4767OooO0oo
        public void OooO00o(Intent intent) {
            this.OooO0o0.enqueue(this.OooO0Oo, C4773oooOO0o.OooO00o(intent));
        }
    }

    public AbstractServiceC4763oooOO00O() {
        this.OooOoO0 = Build.VERSION.SDK_INT >= 26 ? null : new ArrayList<>();
    }

    public static void OooO0OO(@InterfaceC1485da Context context, @InterfaceC1485da ComponentName componentName, int i, @InterfaceC1485da Intent intent) {
        if (intent == null) {
            throw new IllegalArgumentException("work must not be null");
        }
        synchronized (OooOoo0) {
            AbstractC4767OooO0oo abstractC4767OooO0ooOooO0o = OooO0o(context, componentName, true, i);
            abstractC4767OooO0ooOooO0o.OooO0O0(i);
            abstractC4767OooO0ooOooO0o.OooO00o(intent);
        }
    }

    public static void OooO0Oo(@InterfaceC1485da Context context, @InterfaceC1485da Class<?> cls, int i, @InterfaceC1485da Intent intent) {
        OooO0OO(context, new ComponentName(context, cls), i, intent);
    }

    public static AbstractC4767OooO0oo OooO0o(Context context, ComponentName componentName, boolean z, int i) {
        AbstractC4767OooO0oo oooO0OO;
        HashMap<ComponentName, AbstractC4767OooO0oo> map = OooOoo;
        AbstractC4767OooO0oo abstractC4767OooO0oo = map.get(componentName);
        if (abstractC4767OooO0oo == null) {
            if (Build.VERSION.SDK_INT < 26) {
                oooO0OO = new OooO0OO(context, componentName);
            } else {
                if (!z) {
                    throw new IllegalArgumentException("Can't be here without a job id");
                }
                oooO0OO = new C4766OooO0oO(context, componentName, i);
            }
            abstractC4767OooO0oo = oooO0OO;
            map.put(componentName, abstractC4767OooO0oo);
        }
        return abstractC4767OooO0oo;
    }

    public boolean OooO() {
        return true;
    }

    public InterfaceC4765OooO0o0 OooO00o() {
        OooO0O0 oooO0O0 = this.OooOOoo;
        if (oooO0O0 != null) {
            return oooO0O0.OooO0O0();
        }
        synchronized (this.OooOoO0) {
            try {
                if (this.OooOoO0.size() <= 0) {
                    return null;
                }
                return this.OooOoO0.remove(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean OooO0O0() {
        OooO00o oooO00o = this.OooOo0;
        if (oooO00o != null) {
            oooO00o.cancel(this.OooOo0O);
        }
        this.OooOo0o = true;
        return OooO();
    }

    public void OooO0o0(boolean z) {
        if (this.OooOo0 == null) {
            this.OooOo0 = new OooO00o();
            AbstractC4767OooO0oo abstractC4767OooO0oo = this.OooOo00;
            if (abstractC4767OooO0oo != null && z) {
                abstractC4767OooO0oo.OooO0Oo();
            }
            this.OooOo0.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public boolean OooO0oO() {
        return this.OooOo0o;
    }

    public abstract void OooO0oo(@InterfaceC1485da Intent intent);

    public void OooOO0() {
        ArrayList<C4764OooO0Oo> arrayList = this.OooOoO0;
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    this.OooOo0 = null;
                    ArrayList<C4764OooO0Oo> arrayList2 = this.OooOoO0;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        OooO0o0(false);
                    } else if (!this.OooOo) {
                        this.OooOo00.OooO0OO();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void OooOO0O(boolean z) {
        this.OooOo0O = z;
    }

    @Override // android.app.Service
    public IBinder onBind(@InterfaceC1485da Intent intent) {
        OooO0O0 oooO0O0 = this.OooOOoo;
        if (oooO0O0 != null) {
            return oooO0O0.OooO00o();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.OooOOoo = new OooO0o(this);
            this.OooOo00 = null;
        } else {
            this.OooOOoo = null;
            this.OooOo00 = OooO0o(this, new ComponentName(this, getClass()), false, 0);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ArrayList<C4764OooO0Oo> arrayList = this.OooOoO0;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.OooOo = true;
                this.OooOo00.OooO0OO();
            }
        }
    }

    @Override // android.app.Service
    public int onStartCommand(@InterfaceC0711Ka Intent intent, int i, int i2) {
        if (this.OooOoO0 == null) {
            return 2;
        }
        this.OooOo00.OooO0o0();
        synchronized (this.OooOoO0) {
            ArrayList<C4764OooO0Oo> arrayList = this.OooOoO0;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new C4764OooO0Oo(intent, i2));
            OooO0o0(true);
        }
        return 3;
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooOO00O$OooO0oo, reason: case insensitive filesystem */
    public static abstract class AbstractC4767OooO0oo {
        public final ComponentName OooO00o;
        public boolean OooO0O0;
        public int OooO0OO;

        public AbstractC4767OooO0oo(ComponentName componentName) {
            this.OooO00o = componentName;
        }

        public abstract void OooO00o(Intent intent);

        public void OooO0O0(int i) {
            if (!this.OooO0O0) {
                this.OooO0O0 = true;
                this.OooO0OO = i;
            } else {
                if (this.OooO0OO == i) {
                    return;
                }
                throw new IllegalArgumentException("Given job ID " + i + " is different than previous " + this.OooO0OO);
            }
        }

        public void OooO0OO() {
        }

        public void OooO0Oo() {
        }

        public void OooO0o0() {
        }
    }
}
