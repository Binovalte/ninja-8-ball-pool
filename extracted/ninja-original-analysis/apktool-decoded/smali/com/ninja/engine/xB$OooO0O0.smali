.class public Lcom/ninja/engine/xB$OooO0O0;
.super Lcom/ninja/engine/qB;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/xB;->o0OO00O()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/xB;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/xB;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/xB$OooO0O0;->OooO00o:Lcom/ninja/engine/xB;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/qB;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO0OO(Lcom/ninja/engine/VA;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/xB$OooO0O0;->OooO00o:Lcom/ninja/engine/xB;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/xB;->o0ooOO0:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/ninja/engine/xB$OooO0O0;->OooO00o:Lcom/ninja/engine/xB;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/ninja/engine/xB;->Ooooooo()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, Lcom/ninja/engine/xB$OooO0O0;->OooO00o:Lcom/ninja/engine/xB;

    .line 17
    .line 18
    sget-object v0, Lcom/ninja/engine/VA$OooOO0O;->OooO0OO:Lcom/ninja/engine/VA$OooOO0O;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {p1, v0, v1}, Lcom/ninja/engine/VA;->o0ooOOo(Lcom/ninja/engine/VA$OooOO0O;Z)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/ninja/engine/xB$OooO0O0;->OooO00o:Lcom/ninja/engine/xB;

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    iput-boolean v0, p1, Lcom/ninja/engine/VA;->OoooO:Z

    .line 28
    .line 29
    sget-object v0, Lcom/ninja/engine/VA$OooOO0O;->OooO0O0:Lcom/ninja/engine/VA$OooOO0O;

    .line 30
    .line 31
    invoke-virtual {p1, v0, v1}, Lcom/ninja/engine/VA;->o0ooOOo(Lcom/ninja/engine/VA$OooOO0O;Z)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method
