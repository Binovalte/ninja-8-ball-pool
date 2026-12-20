.class public final synthetic Lcom/ninja/engine/ooO0oO00;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/di;

.field public final synthetic OooOo0:Landroid/widget/TextView;

.field public final synthetic OooOo00:Lcom/google/android/material/progressindicator/LinearProgressIndicator;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/di;Lcom/google/android/material/progressindicator/LinearProgressIndicator;Landroid/widget/TextView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/ooO0oO00;->OooOOoo:Lcom/ninja/engine/di;

    iput-object p2, p0, Lcom/ninja/engine/ooO0oO00;->OooOo00:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    iput-object p3, p0, Lcom/ninja/engine/ooO0oO00;->OooOo0:Landroid/widget/TextView;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO0oO00;->OooOOoo:Lcom/ninja/engine/di;

    iget-object v1, p0, Lcom/ninja/engine/ooO0oO00;->OooOo00:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    iget-object v2, p0, Lcom/ninja/engine/ooO0oO00;->OooOo0:Landroid/widget/TextView;

    invoke-static {v0, v1, v2}, Lcom/ninja/engine/ooO0oo0o;->o00O0Ooo(Lcom/ninja/engine/di;Lcom/google/android/material/progressindicator/LinearProgressIndicator;Landroid/widget/TextView;)V

    return-void
.end method
