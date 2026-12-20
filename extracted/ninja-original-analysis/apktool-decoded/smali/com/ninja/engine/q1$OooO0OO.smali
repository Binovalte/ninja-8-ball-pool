.class public Lcom/ninja/engine/q1$OooO0OO;
.super Lcom/ninja/engine/q1$OooO0O0;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x22
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/q1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0OO"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lcom/ninja/engine/q1$OooO0O0;-><init>(Lcom/ninja/engine/q1$OooO00o;)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/q1$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/ninja/engine/q1$OooO0OO;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO0OO(Lcom/ninja/engine/p1;)Landroid/window/OnBackInvokedCallback;
    .locals 1
    .param p1    # Lcom/ninja/engine/p1;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    new-instance v0, Lcom/ninja/engine/q1$OooO0OO$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/q1$OooO0OO$OooO00o;-><init>(Lcom/ninja/engine/q1$OooO0OO;Lcom/ninja/engine/p1;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
