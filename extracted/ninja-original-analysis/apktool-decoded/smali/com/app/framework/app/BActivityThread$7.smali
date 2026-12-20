.class Lcom/app/framework/app/BActivityThread$7;
.super Landroid/app/Application;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/app/framework/app/BActivityThread;->createMinimalApplication(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Application;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/app/framework/app/BActivityThread;

.field final synthetic val$packageName:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/app/framework/app/BActivityThread;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/app/framework/app/BActivityThread$7;->this$0:Lcom/app/framework/app/BActivityThread;

    iput-object p2, p0, Lcom/app/framework/app/BActivityThread$7;->val$packageName:Ljava/lang/String;

    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    return-void
.end method


# virtual methods
.method public getApplicationContext()Landroid/content/Context;
    .locals 0

    return-object p0
.end method

.method public getPackageName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/app/framework/app/BActivityThread$7;->val$packageName:Ljava/lang/String;

    return-object v0
.end method

.method public onCreate()V
    .locals 0

    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    return-void
.end method
