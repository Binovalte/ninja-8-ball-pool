.class public final synthetic Lcom/ninja/engine/oo0o0ooo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/reflect/InvocationHandler;


# instance fields
.field public final synthetic OooO0OO:Landroid/os/IBinder;

.field public final synthetic OooO0Oo:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroid/os/IBinder;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oo0o0ooo;->OooO0OO:Landroid/os/IBinder;

    iput-object p2, p0, Lcom/ninja/engine/oo0o0ooo;->OooO0Oo:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0o0ooo;->OooO0OO:Landroid/os/IBinder;

    iget-object v1, p0, Lcom/ninja/engine/oo0o0ooo;->OooO0Oo:Ljava/lang/Object;

    invoke-static {v0, v1, p1, p2, p3}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->OooO00o(Landroid/os/IBinder;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
