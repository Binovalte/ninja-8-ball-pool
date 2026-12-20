.class public Lcom/ninja/engine/Eh$OooO0Oo$OooO00o$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/CancellationSignal$OnCancelListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/Eh$OooO0Oo$OooO00o;->onPreExecute()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/Eh$OooO0Oo$OooO00o;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Eh$OooO0Oo$OooO00o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Eh$OooO0Oo$OooO00o$OooO00o;->OooO00o:Lcom/ninja/engine/Eh$OooO0Oo$OooO00o;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCancel()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Eh$OooO0Oo$OooO00o$OooO00o;->OooO00o:Lcom/ninja/engine/Eh$OooO0Oo$OooO00o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/Eh$OooO0Oo$OooO00o;->OooO0o0:Lcom/ninja/engine/Eh$OooO0Oo;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/Eh$OooO0Oo;->OooO00o()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/Eh$OooO0Oo$OooO00o$OooO00o;->OooO00o:Lcom/ninja/engine/Eh$OooO0Oo$OooO00o;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, Landroid/os/AsyncTask;->cancel(Z)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method
