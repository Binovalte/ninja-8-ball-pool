.class public final Lcom/ninja/engine/oooOO00O$OooO00o;
.super Landroid/os/AsyncTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oooOO00O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/os/AsyncTask<",
        "Ljava/lang/Void;",
        "Ljava/lang/Void;",
        "Ljava/lang/Void;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/oooOO00O;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oooOO00O;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oooOO00O$OooO00o;->OooO00o:Lcom/ninja/engine/oooOO00O;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public varargs OooO00o([Ljava/lang/Void;)Ljava/lang/Void;
    .locals 2

    .line 1
    :goto_0
    iget-object p1, p0, Lcom/ninja/engine/oooOO00O$OooO00o;->OooO00o:Lcom/ninja/engine/oooOO00O;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/oooOO00O;->OooO00o()Lcom/ninja/engine/oooOO00O$OooO0o0;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/oooOO00O$OooO00o;->OooO00o:Lcom/ninja/engine/oooOO00O;

    .line 10
    .line 11
    invoke-interface {p1}, Lcom/ninja/engine/oooOO00O$OooO0o0;->getIntent()Landroid/content/Intent;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oooOO00O;->OooO0oo(Landroid/content/Intent;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1}, Lcom/ninja/engine/oooOO00O$OooO0o0;->OooOO0()V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return-object p1
.end method

.method public OooO0O0(Ljava/lang/Void;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oooOO00O$OooO00o;->OooO00o:Lcom/ninja/engine/oooOO00O;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/oooOO00O;->OooOO0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0OO(Ljava/lang/Void;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oooOO00O$OooO00o;->OooO00o:Lcom/ninja/engine/oooOO00O;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/oooOO00O;->OooOO0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .line 1
    check-cast p1, [Ljava/lang/Void;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oooOO00O$OooO00o;->OooO00o([Ljava/lang/Void;)Ljava/lang/Void;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic onCancelled(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oooOO00O$OooO00o;->OooO0O0(Ljava/lang/Void;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oooOO00O$OooO00o;->OooO0OO(Ljava/lang/Void;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
