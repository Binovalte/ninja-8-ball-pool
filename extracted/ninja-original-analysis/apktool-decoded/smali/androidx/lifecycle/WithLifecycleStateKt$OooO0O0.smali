.class public final Landroidx/lifecycle/WithLifecycleStateKt$OooO0O0;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO00;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/lifecycle/WithLifecycleStateKt;->OooO00o(Landroidx/lifecycle/OooO0oo;Landroidx/lifecycle/OooO0oo$OooO0O0;ZLcom/ninja/engine/oO0Ooo;Lcom/ninja/engine/oo0OO00o;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/O000OO0O;",
        "Lcom/ninja/engine/oo0OO00<",
        "Ljava/lang/Throwable;",
        "Lcom/ninja/engine/hE;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooOo0:Landroidx/lifecycle/OooO0oo;

.field public final synthetic OooOo00:Lcom/ninja/engine/oO0Ooo;

.field public final synthetic OooOo0O:Landroidx/lifecycle/WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0Ooo;Landroidx/lifecycle/OooO0oo;Landroidx/lifecycle/WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/lifecycle/WithLifecycleStateKt$OooO0O0;->OooOo00:Lcom/ninja/engine/oO0Ooo;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/lifecycle/WithLifecycleStateKt$OooO0O0;->OooOo0:Landroidx/lifecycle/OooO0oo;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/lifecycle/WithLifecycleStateKt$OooO0O0;->OooOo0O:Landroidx/lifecycle/WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lcom/ninja/engine/O000OO0O;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final OooO0OO(Ljava/lang/Throwable;)V
    .locals 4
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Landroidx/lifecycle/WithLifecycleStateKt$OooO0O0;->OooOo00:Lcom/ninja/engine/oO0Ooo;

    sget-object v0, Lcom/ninja/engine/oOOooOo;->OooOOoo:Lcom/ninja/engine/oOOooOo;

    invoke-virtual {p1, v0}, Lcom/ninja/engine/oO0Ooo;->o0000Oo(Lcom/ninja/engine/oO0OoO;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Landroidx/lifecycle/WithLifecycleStateKt$OooO0O0;->OooOo00:Lcom/ninja/engine/oO0Ooo;

    new-instance v1, Landroidx/lifecycle/WithLifecycleStateKt$OooO0O0$OooO00o;

    iget-object v2, p0, Landroidx/lifecycle/WithLifecycleStateKt$OooO0O0;->OooOo0:Landroidx/lifecycle/OooO0oo;

    iget-object v3, p0, Landroidx/lifecycle/WithLifecycleStateKt$OooO0O0;->OooOo0O:Landroidx/lifecycle/WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1;

    invoke-direct {v1, v2, v3}, Landroidx/lifecycle/WithLifecycleStateKt$OooO0O0$OooO00o;-><init>(Landroidx/lifecycle/OooO0oo;Landroidx/lifecycle/WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1;)V

    invoke-virtual {p1, v0, v1}, Lcom/ninja/engine/oO0Ooo;->o0000OOo(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)V

    goto :goto_0

    :cond_0
    iget-object p1, p0, Landroidx/lifecycle/WithLifecycleStateKt$OooO0O0;->OooOo0:Landroidx/lifecycle/OooO0oo;

    iget-object v0, p0, Landroidx/lifecycle/WithLifecycleStateKt$OooO0O0;->OooOo0O:Landroidx/lifecycle/WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1;

    invoke-virtual {p1, v0}, Landroidx/lifecycle/OooO0oo;->OooO0Oo(Lcom/ninja/engine/o0o0000O;)V

    :goto_0
    return-void
.end method

.method public bridge synthetic OooOoO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Landroidx/lifecycle/WithLifecycleStateKt$OooO0O0;->OooO0OO(Ljava/lang/Throwable;)V

    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    return-object p1
.end method
