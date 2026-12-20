.class public Lcom/ninja/engine/oO0o0oO0$OooO00o;
.super Landroid/database/ContentObserver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oO0o0oO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO00o"
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/oO0o0oO0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0o0oO0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO0o0oO0$OooO00o;->OooO00o:Lcom/ninja/engine/oO0o0oO0;

    .line 2
    .line 3
    new-instance p1, Landroid/os/Handler;

    .line 4
    .line 5
    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0, p1}, Landroid/database/ContentObserver;-><init>(Landroid/os/Handler;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public deliverSelfNotifications()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public onChange(Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oO0o0oO0$OooO00o;->OooO00o:Lcom/ninja/engine/oO0o0oO0;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/oO0o0oO0;->OooOO0O()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
