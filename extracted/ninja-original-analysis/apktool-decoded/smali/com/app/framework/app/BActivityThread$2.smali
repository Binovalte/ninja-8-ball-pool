.class Lcom/app/framework/app/BActivityThread$2;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/app/framework/app/BActivityThread;->createBindApplicationData(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/app/framework/app/BActivityThread;

.field final synthetic val$applicationInfo:Landroid/content/pm/ApplicationInfo;

.field final synthetic val$packageInfo:Landroid/content/pm/PackageInfo;


# direct methods
.method public constructor <init>(Lcom/app/framework/app/BActivityThread;Landroid/content/pm/ApplicationInfo;Landroid/content/pm/PackageInfo;)V
    .locals 0

    iput-object p1, p0, Lcom/app/framework/app/BActivityThread$2;->this$0:Lcom/app/framework/app/BActivityThread;

    iput-object p2, p0, Lcom/app/framework/app/BActivityThread$2;->val$applicationInfo:Landroid/content/pm/ApplicationInfo;

    iput-object p3, p0, Lcom/app/framework/app/BActivityThread$2;->val$packageInfo:Landroid/content/pm/PackageInfo;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public getInfo()Landroid/content/pm/ApplicationInfo;
    .locals 1

    iget-object v0, p0, Lcom/app/framework/app/BActivityThread$2;->val$applicationInfo:Landroid/content/pm/ApplicationInfo;

    return-object v0
.end method

.method public getProviders()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/content/pm/ProviderInfo;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/app/framework/app/BActivityThread$2;->val$packageInfo:Landroid/content/pm/PackageInfo;

    iget-object v0, v0, Landroid/content/pm/PackageInfo;->providers:[Landroid/content/pm/ProviderInfo;

    if-eqz v0, :cond_0

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    :goto_0
    return-object v0
.end method
