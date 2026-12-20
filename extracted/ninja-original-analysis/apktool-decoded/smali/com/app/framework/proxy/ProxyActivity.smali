.class public Lcom/app/framework/proxy/ProxyActivity;
.super Landroid/app/Activity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/proxy/ProxyActivity$P49;,
        Lcom/app/framework/proxy/ProxyActivity$P48;,
        Lcom/app/framework/proxy/ProxyActivity$P47;,
        Lcom/app/framework/proxy/ProxyActivity$P46;,
        Lcom/app/framework/proxy/ProxyActivity$P45;,
        Lcom/app/framework/proxy/ProxyActivity$P44;,
        Lcom/app/framework/proxy/ProxyActivity$P43;,
        Lcom/app/framework/proxy/ProxyActivity$P42;,
        Lcom/app/framework/proxy/ProxyActivity$P41;,
        Lcom/app/framework/proxy/ProxyActivity$P40;,
        Lcom/app/framework/proxy/ProxyActivity$P39;,
        Lcom/app/framework/proxy/ProxyActivity$P38;,
        Lcom/app/framework/proxy/ProxyActivity$P37;,
        Lcom/app/framework/proxy/ProxyActivity$P36;,
        Lcom/app/framework/proxy/ProxyActivity$P35;,
        Lcom/app/framework/proxy/ProxyActivity$P34;,
        Lcom/app/framework/proxy/ProxyActivity$P33;,
        Lcom/app/framework/proxy/ProxyActivity$P32;,
        Lcom/app/framework/proxy/ProxyActivity$P31;,
        Lcom/app/framework/proxy/ProxyActivity$P30;,
        Lcom/app/framework/proxy/ProxyActivity$P29;,
        Lcom/app/framework/proxy/ProxyActivity$P28;,
        Lcom/app/framework/proxy/ProxyActivity$P27;,
        Lcom/app/framework/proxy/ProxyActivity$P26;,
        Lcom/app/framework/proxy/ProxyActivity$P25;,
        Lcom/app/framework/proxy/ProxyActivity$P24;,
        Lcom/app/framework/proxy/ProxyActivity$P23;,
        Lcom/app/framework/proxy/ProxyActivity$P22;,
        Lcom/app/framework/proxy/ProxyActivity$P21;,
        Lcom/app/framework/proxy/ProxyActivity$P20;,
        Lcom/app/framework/proxy/ProxyActivity$P19;,
        Lcom/app/framework/proxy/ProxyActivity$P18;,
        Lcom/app/framework/proxy/ProxyActivity$P17;,
        Lcom/app/framework/proxy/ProxyActivity$P16;,
        Lcom/app/framework/proxy/ProxyActivity$P15;,
        Lcom/app/framework/proxy/ProxyActivity$P14;,
        Lcom/app/framework/proxy/ProxyActivity$P13;,
        Lcom/app/framework/proxy/ProxyActivity$P12;,
        Lcom/app/framework/proxy/ProxyActivity$P11;,
        Lcom/app/framework/proxy/ProxyActivity$P10;,
        Lcom/app/framework/proxy/ProxyActivity$P9;,
        Lcom/app/framework/proxy/ProxyActivity$P8;,
        Lcom/app/framework/proxy/ProxyActivity$P7;,
        Lcom/app/framework/proxy/ProxyActivity$P6;,
        Lcom/app/framework/proxy/ProxyActivity$P5;,
        Lcom/app/framework/proxy/ProxyActivity$P4;,
        Lcom/app/framework/proxy/ProxyActivity$P3;,
        Lcom/app/framework/proxy/ProxyActivity$P2;,
        Lcom/app/framework/proxy/ProxyActivity$P1;,
        Lcom/app/framework/proxy/ProxyActivity$P0;
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "ProxyActivity"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    return-void
.end method


# virtual methods
.method public onCreate(Landroid/os/Bundle;)V
    .locals 2
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    invoke-static {}, Lcom/app/framework/fake/hook/HookManager;->get()Lcom/app/framework/fake/hook/HookManager;

    move-result-object p1

    const-class v0, Lcom/app/framework/fake/service/HCallbackProxy;

    invoke-virtual {p1, v0}, Lcom/app/framework/fake/hook/HookManager;->checkEnv(Ljava/lang/Class;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p1

    invoke-static {p1}, Lcom/app/framework/proxy/record/ProxyActivityRecord;->create(Landroid/content/Intent;)Lcom/app/framework/proxy/record/ProxyActivityRecord;

    move-result-object p1

    iget-object v0, p1, Lcom/app/framework/proxy/record/ProxyActivityRecord;->mTarget:Landroid/content/Intent;

    if-eqz v0, :cond_0

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getApplication()Landroid/app/Application;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setExtrasClassLoader(Ljava/lang/ClassLoader;)V

    iget-object p1, p1, Lcom/app/framework/proxy/record/ProxyActivityRecord;->mTarget:Landroid/content/Intent;

    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    :cond_0
    return-void
.end method
