.class public Lcom/ninja/engine/o00OOO00$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Nb;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o00OOO00;->o000000()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/o00OOO00;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o00OOO00;)V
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
    iput-object p1, p0, Lcom/ninja/engine/o00OOO00$OooO0O0;->OooO00o:Lcom/ninja/engine/o00OOO00;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Landroid/content/Context;)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/o00OOO00$OooO0O0;->OooO00o:Lcom/ninja/engine/o00OOO00;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/o00OOO00;->o0O0O00()Lcom/ninja/engine/o00OoO0o;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/ninja/engine/o00OoO0o;->OooOooo()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/o00OOO00$OooO0O0;->OooO00o:Lcom/ninja/engine/o00OOO00;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->OooOo()Landroidx/savedstate/OooO00o;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "androidx:appcompat"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroidx/savedstate/OooO00o;->OooO0O0(Ljava/lang/String;)Landroid/os/Bundle;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o00OoO0o;->Oooo0o(Landroid/os/Bundle;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
