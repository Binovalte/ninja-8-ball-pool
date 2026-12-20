.class public Lcom/app/framework/fake/service/IPhoneSubInfoProxy;
.super Lcom/app/framework/fake/hook/ClassInvocationStub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/service/IPhoneSubInfoProxy$getLine1NumberForSubscriber;
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "IPhoneSubInfoProxy"


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lcom/app/framework/fake/hook/ClassInvocationStub;-><init>()V

    invoke-static {}, Lcom/ninja/engine/ooOO0O0;->OooO00o()Lcom/ninja/engine/ooOOo00o;

    move-result-object v0

    invoke-interface {v0}, Lcom/ninja/engine/ooOOo00o;->_check_sServiceHandleCacheEnabled()Ljava/lang/reflect/Field;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {}, Lcom/ninja/engine/ooOO0O0;->OooO00o()Lcom/ninja/engine/ooOOo00o;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v0, v1}, Lcom/ninja/engine/ooOOo00o;->_set_sServiceHandleCacheEnabled(Ljava/lang/Object;)V

    :cond_0
    invoke-static {}, Lcom/ninja/engine/ooOO0O0;->OooO00o()Lcom/ninja/engine/ooOOo00o;

    move-result-object v0

    invoke-interface {v0}, Lcom/ninja/engine/ooOOo00o;->_check_getSubscriberInfoService()Ljava/lang/reflect/Method;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-static {}, Lcom/ninja/engine/ooOO0O0;->OooO00o()Lcom/ninja/engine/ooOOo00o;

    move-result-object v0

    invoke-interface {v0}, Lcom/ninja/engine/ooOOo00o;->getSubscriberInfoService()Ljava/lang/Object;

    :cond_1
    return-void
.end method


# virtual methods
.method public getWho()Ljava/lang/Object;
    .locals 1

    invoke-static {}, Lcom/ninja/engine/ooOO0O0;->OooO00o()Lcom/ninja/engine/ooOOo00o;

    move-result-object v0

    invoke-interface {v0}, Lcom/ninja/engine/ooOOo00o;->sIPhoneSubInfo()Landroid/os/IInterface;

    move-result-object v0

    return-object v0
.end method

.method public inject(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    invoke-static {}, Lcom/ninja/engine/ooOO0O0;->OooO00o()Lcom/ninja/engine/ooOOo00o;

    move-result-object p1

    invoke-interface {p1, p2}, Lcom/ninja/engine/ooOOo00o;->_set_sIPhoneSubInfo(Ljava/lang/Object;)V

    return-void
.end method

.method public invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-static {p3}, Lcom/app/framework/utils/MethodParameterUtils;->replaceFirstAppPkg([Ljava/lang/Object;)Ljava/lang/String;

    invoke-super {p0, p1, p2, p3}, Lcom/app/framework/fake/hook/ClassInvocationStub;->invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public isBadEnv()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
