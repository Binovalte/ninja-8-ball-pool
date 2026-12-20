.class public final synthetic Lcom/ninja/engine/oO0Oo0oO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/OO0O00O$OooOOO0;

.field public final synthetic OooOo0:I

.field public final synthetic OooOo00:Ljava/lang/String;

.field public final synthetic OooOo0O:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/OO0O00O$OooOOO0;Ljava/lang/String;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oO0Oo0oO;->OooOOoo:Lcom/ninja/engine/OO0O00O$OooOOO0;

    iput-object p2, p0, Lcom/ninja/engine/oO0Oo0oO;->OooOo00:Ljava/lang/String;

    iput p3, p0, Lcom/ninja/engine/oO0Oo0oO;->OooOo0:I

    iput-object p4, p0, Lcom/ninja/engine/oO0Oo0oO;->OooOo0O:Landroid/os/Bundle;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0Oo0oO;->OooOOoo:Lcom/ninja/engine/OO0O00O$OooOOO0;

    iget-object v1, p0, Lcom/ninja/engine/oO0Oo0oO;->OooOo00:Ljava/lang/String;

    iget v2, p0, Lcom/ninja/engine/oO0Oo0oO;->OooOo0:I

    iget-object v3, p0, Lcom/ninja/engine/oO0Oo0oO;->OooOo0O:Landroid/os/Bundle;

    invoke-static {v0, v1, v2, v3}, Lcom/ninja/engine/OO0O00O$OooOOO0;->OooO0O0(Lcom/ninja/engine/OO0O00O$OooOOO0;Ljava/lang/String;ILandroid/os/Bundle;)V

    return-void
.end method
