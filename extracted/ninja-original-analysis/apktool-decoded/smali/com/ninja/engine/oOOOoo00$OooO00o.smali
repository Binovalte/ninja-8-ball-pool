.class public Lcom/ninja/engine/oOOOoo00$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oOOOoo00;->OooO0oo(Lcom/ninja/engine/oOoO0ooO;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oOoO0ooO;

.field public final synthetic OooOo00:Lcom/ninja/engine/oOOOoo00;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOOOoo00;Lcom/ninja/engine/oOoO0ooO;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOOOoo00$OooO00o;->OooOo00:Lcom/ninja/engine/oOOOoo00;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oOOOoo00$OooO00o;->OooOOoo:Lcom/ninja/engine/oOoO0ooO;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOoo00$OooO00o;->OooOo00:Lcom/ninja/engine/oOOOoo00;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oOOOoo00;->OooO00o(Lcom/ninja/engine/oOOOoo00;)Lcom/ninja/engine/Ob;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/oOOOoo00$OooO00o;->OooOo00:Lcom/ninja/engine/oOOOoo00;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/ninja/engine/oOOOoo00;->OooO00o(Lcom/ninja/engine/oOOOoo00;)Lcom/ninja/engine/Ob;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lcom/ninja/engine/oOOOoo00$OooO00o;->OooOOoo:Lcom/ninja/engine/oOoO0ooO;

    .line 16
    .line 17
    invoke-interface {v0, v1}, Lcom/ninja/engine/Ob;->OooO00o(Lcom/ninja/engine/oOoO0ooO;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOOOoo00$OooO00o;->OooOo00:Lcom/ninja/engine/oOOOoo00;

    .line 21
    .line 22
    invoke-static {v0}, Lcom/ninja/engine/oOOOoo00;->OooO0O0(Lcom/ninja/engine/oOOOoo00;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
