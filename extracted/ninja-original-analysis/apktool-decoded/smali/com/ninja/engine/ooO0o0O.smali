.class public final synthetic Lcom/ninja/engine/ooO0o0O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/ooO0oo0o;

.field public final synthetic OooOo00:Z


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/ooO0oo0o;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/ooO0o0O;->OooOOoo:Lcom/ninja/engine/ooO0oo0o;

    iput-boolean p2, p0, Lcom/ninja/engine/ooO0o0O;->OooOo00:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO0o0O;->OooOOoo:Lcom/ninja/engine/ooO0oo0o;

    iget-boolean v1, p0, Lcom/ninja/engine/ooO0o0O;->OooOo00:Z

    invoke-static {v0, v1}, Lcom/ninja/engine/ooO0oo0o;->o00O00o0(Lcom/ninja/engine/ooO0oo0o;Z)V

    return-void
.end method
