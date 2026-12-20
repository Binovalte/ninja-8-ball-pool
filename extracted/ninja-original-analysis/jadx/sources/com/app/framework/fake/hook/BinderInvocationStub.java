package com.app.framework.fake.hook;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.ninja.engine.AbstractC4265oo0Oo00O;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import java.io.FileDescriptor;

/* JADX INFO: loaded from: classes.dex */
public abstract class BinderInvocationStub extends ClassInvocationStub implements IBinder {
    private IBinder mBaseBinder;

    public BinderInvocationStub(IBinder iBinder) {
        this.mBaseBinder = iBinder;
    }

    @Override // android.os.IBinder
    public void dump(@InterfaceC1485da FileDescriptor fileDescriptor, @InterfaceC0711Ka String[] strArr) throws RemoteException {
        this.mBaseBinder.dump(fileDescriptor, strArr);
    }

    @Override // android.os.IBinder
    public void dumpAsync(@InterfaceC1485da FileDescriptor fileDescriptor, @InterfaceC0711Ka String[] strArr) throws RemoteException {
        this.mBaseBinder.dumpAsync(fileDescriptor, strArr);
    }

    @Override // android.os.IBinder
    @InterfaceC0711Ka
    public String getInterfaceDescriptor() {
        return this.mBaseBinder.getInterfaceDescriptor();
    }

    @Override // android.os.IBinder
    public boolean isBinderAlive() {
        return this.mBaseBinder.isBinderAlive();
    }

    @Override // android.os.IBinder
    public void linkToDeath(@InterfaceC1485da IBinder.DeathRecipient deathRecipient, int i) throws RemoteException {
        this.mBaseBinder.linkToDeath(deathRecipient, i);
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void onBindMethod() {
    }

    @Override // android.os.IBinder
    public boolean pingBinder() {
        return this.mBaseBinder.pingBinder();
    }

    @Override // android.os.IBinder
    @InterfaceC0711Ka
    public IInterface queryLocalInterface(@InterfaceC1485da String str) {
        return (IInterface) getProxyInvocation();
    }

    public void replaceSystemService(String str) {
        AbstractC4265oo0Oo00O.OooO00o().sCache().put(str, this);
    }

    @Override // android.os.IBinder
    public boolean transact(int i, @InterfaceC1485da Parcel parcel, @InterfaceC0711Ka Parcel parcel2, int i2) {
        return this.mBaseBinder.transact(i, parcel, parcel2, i2);
    }

    @Override // android.os.IBinder
    public boolean unlinkToDeath(@InterfaceC1485da IBinder.DeathRecipient deathRecipient, int i) {
        return this.mBaseBinder.unlinkToDeath(deathRecipient, i);
    }
}
