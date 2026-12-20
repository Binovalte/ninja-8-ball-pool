.class public final synthetic Lcom/ninja/engine/O00O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/app/framework/app/LauncherActivity;

.field public final synthetic OooOo0:I

.field public final synthetic OooOo00:Landroid/content/Intent;


# direct methods
.method public synthetic constructor <init>(Lcom/app/framework/app/LauncherActivity;Landroid/content/Intent;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/O00O;->OooOOoo:Lcom/app/framework/app/LauncherActivity;

    iput-object p2, p0, Lcom/ninja/engine/O00O;->OooOo00:Landroid/content/Intent;

    iput p3, p0, Lcom/ninja/engine/O00O;->OooOo0:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/O00O;->OooOOoo:Lcom/app/framework/app/LauncherActivity;

    iget-object v1, p0, Lcom/ninja/engine/O00O;->OooOo00:Landroid/content/Intent;

    iget v2, p0, Lcom/ninja/engine/O00O;->OooOo0:I

    invoke-static {v0, v1, v2}, Lcom/app/framework/app/LauncherActivity;->OooO0OO(Lcom/app/framework/app/LauncherActivity;Landroid/content/Intent;I)V

    return-void
.end method
