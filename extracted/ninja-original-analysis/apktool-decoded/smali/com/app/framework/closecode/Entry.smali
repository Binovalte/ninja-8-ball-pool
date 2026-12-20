.class public Lcom/app/framework/closecode/Entry;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final TAG:Ljava/lang/String; = "Lib Injection"

.field private static final targetpackagename:Ljava/lang/String; = "com.whatever"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static attach()V
    .locals 2

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    new-instance v1, Lcom/app/framework/closecode/Entry$1;

    invoke-direct {v1}, Lcom/app/framework/closecode/Entry$1;-><init>()V

    invoke-virtual {v0, v1}, Lcom/app/framework/BlackBoxCore;->addAppLifecycleCallback(Lcom/app/framework/app/configuration/AppLifecycleCallback;)V

    return-void
.end method
