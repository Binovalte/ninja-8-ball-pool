.class public Lcom/app/framework/proxy/ProxyPendingActivity;
.super Landroid/app/Activity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/proxy/ProxyPendingActivity$P49;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P48;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P47;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P46;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P45;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P44;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P43;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P42;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P41;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P40;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P39;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P38;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P37;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P36;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P35;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P34;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P33;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P32;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P31;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P30;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P29;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P28;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P27;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P26;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P25;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P24;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P23;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P22;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P21;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P20;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P19;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P18;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P17;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P16;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P15;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P14;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P13;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P12;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P11;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P10;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P9;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P8;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P7;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P6;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P5;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P4;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P3;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P2;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P1;,
        Lcom/app/framework/proxy/ProxyPendingActivity$P0;
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "ProxyPendingActivity"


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

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p1

    invoke-static {p1}, Lcom/app/framework/proxy/record/ProxyPendingRecord;->create(Landroid/content/Intent;)Lcom/app/framework/proxy/record/ProxyPendingRecord;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    iget-object v0, p1, Lcom/app/framework/proxy/record/ProxyPendingRecord;->mTarget:Landroid/content/Intent;

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    iget-object v0, p1, Lcom/app/framework/proxy/record/ProxyPendingRecord;->mTarget:Landroid/content/Intent;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getApplication()Landroid/app/Application;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setExtrasClassLoader(Ljava/lang/ClassLoader;)V

    iget-object p1, p1, Lcom/app/framework/proxy/record/ProxyPendingRecord;->mTarget:Landroid/content/Intent;

    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void
.end method
