.class public Lcom/ninja/engine/o00OoOO0$OooOOOO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x21
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o00OoOO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooOOOO"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO00o(Landroid/app/Activity;)Landroid/window/OnBackInvokedDispatcher;
    .locals 0
    .annotation build Lcom/ninja/engine/oOOO0o0;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/o00OooO;->OooO00o(Landroid/app/Activity;)Landroid/window/OnBackInvokedDispatcher;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static OooO0O0(Ljava/lang/Object;Lcom/ninja/engine/o00OoOO0;)Landroid/window/OnBackInvokedCallback;
    .locals 1
    .annotation build Lcom/ninja/engine/oOOO0o0;
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/o00OooOo;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Lcom/ninja/engine/o00OooOo;-><init>(Lcom/ninja/engine/o00OoOO0;)V

    .line 7
    .line 8
    .line 9
    invoke-static {p0}, Lcom/ninja/engine/o00Ooo0o;->OooO00o(Ljava/lang/Object;)Landroid/window/OnBackInvokedDispatcher;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const p1, 0xf4240

    .line 14
    .line 15
    .line 16
    invoke-static {p0, p1, v0}, Lcom/ninja/engine/o00OooOO;->OooO00o(Landroid/window/OnBackInvokedDispatcher;ILandroid/window/OnBackInvokedCallback;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public static OooO0OO(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0
    .annotation build Lcom/ninja/engine/oOOO0o0;
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/o00Ooo0O;->OooO00o(Ljava/lang/Object;)Landroid/window/OnBackInvokedCallback;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p0}, Lcom/ninja/engine/o00Ooo0o;->OooO00o(Ljava/lang/Object;)Landroid/window/OnBackInvokedDispatcher;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0, p1}, Lcom/ninja/engine/o00OooO0;->OooO00o(Landroid/window/OnBackInvokedDispatcher;Landroid/window/OnBackInvokedCallback;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
