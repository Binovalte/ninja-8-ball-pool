.class public final synthetic Lcom/ninja/engine/oooO0o00;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/app/framework/core/system/JarManager;


# direct methods
.method public synthetic constructor <init>(Lcom/app/framework/core/system/JarManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oooO0o00;->OooOOoo:Lcom/app/framework/core/system/JarManager;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooO0o00;->OooOOoo:Lcom/app/framework/core/system/JarManager;

    invoke-static {v0}, Lcom/app/framework/core/system/JarManager;->OooO00o(Lcom/app/framework/core/system/JarManager;)V

    return-void
.end method
