.class public final Landroidx/activity/OnBackPressedDispatcher$OooO00o;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO00;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/activity/OnBackPressedDispatcher;-><init>(Ljava/lang/Runnable;Lcom/ninja/engine/oOo00oO0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/O000OO0O;",
        "Lcom/ninja/engine/oo0OO00<",
        "Lcom/ninja/engine/o0O0oOO0;",
        "Lcom/ninja/engine/hE;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooOo00:Landroidx/activity/OnBackPressedDispatcher;


# direct methods
.method public constructor <init>(Landroidx/activity/OnBackPressedDispatcher;)V
    .locals 0

    iput-object p1, p0, Landroidx/activity/OnBackPressedDispatcher$OooO00o;->OooOo00:Landroidx/activity/OnBackPressedDispatcher;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lcom/ninja/engine/O000OO0O;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final OooO0OO(Lcom/ninja/engine/o0O0oOO0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/o0O0oOO0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "backEvent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/activity/OnBackPressedDispatcher$OooO00o;->OooOo00:Landroidx/activity/OnBackPressedDispatcher;

    .line 7
    .line 8
    invoke-static {v0, p1}, Landroidx/activity/OnBackPressedDispatcher;->OooO0o0(Landroidx/activity/OnBackPressedDispatcher;Lcom/ninja/engine/o0O0oOO0;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public bridge synthetic OooOoO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/o0O0oOO0;

    invoke-virtual {p0, p1}, Landroidx/activity/OnBackPressedDispatcher$OooO00o;->OooO0OO(Lcom/ninja/engine/o0O0oOO0;)V

    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    return-object p1
.end method
