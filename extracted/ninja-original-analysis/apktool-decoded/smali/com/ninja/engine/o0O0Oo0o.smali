.class public final synthetic Lcom/ninja/engine/o0O0Oo0o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/app/framework/app/BActivityThread;

.field public final synthetic OooOo0:Ljava/lang/String;

.field public final synthetic OooOo00:Ljava/lang/String;

.field public final synthetic OooOo0O:Landroid/os/ConditionVariable;


# direct methods
.method public synthetic constructor <init>(Lcom/app/framework/app/BActivityThread;Ljava/lang/String;Ljava/lang/String;Landroid/os/ConditionVariable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/o0O0Oo0o;->OooOOoo:Lcom/app/framework/app/BActivityThread;

    iput-object p2, p0, Lcom/ninja/engine/o0O0Oo0o;->OooOo00:Ljava/lang/String;

    iput-object p3, p0, Lcom/ninja/engine/o0O0Oo0o;->OooOo0:Ljava/lang/String;

    iput-object p4, p0, Lcom/ninja/engine/o0O0Oo0o;->OooOo0O:Landroid/os/ConditionVariable;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0Oo0o;->OooOOoo:Lcom/app/framework/app/BActivityThread;

    iget-object v1, p0, Lcom/ninja/engine/o0O0Oo0o;->OooOo00:Ljava/lang/String;

    iget-object v2, p0, Lcom/ninja/engine/o0O0Oo0o;->OooOo0:Ljava/lang/String;

    iget-object v3, p0, Lcom/ninja/engine/o0O0Oo0o;->OooOo0O:Landroid/os/ConditionVariable;

    invoke-static {v0, v1, v2, v3}, Lcom/app/framework/app/BActivityThread;->OooO0o0(Lcom/app/framework/app/BActivityThread;Ljava/lang/String;Ljava/lang/String;Landroid/os/ConditionVariable;)V

    return-void
.end method
