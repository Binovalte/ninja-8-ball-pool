.class public final synthetic Lcom/ninja/engine/oo0O0o0o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0o00oo0$OooO00o;


# instance fields
.field public final synthetic OooO00o:Ljava/lang/Runnable;

.field public final synthetic OooO0O0:Lcom/ninja/engine/VA;

.field public final synthetic OooO0OO:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Runnable;Lcom/ninja/engine/VA;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oo0O0o0o;->OooO00o:Ljava/lang/Runnable;

    iput-object p2, p0, Lcom/ninja/engine/oo0O0o0o;->OooO0O0:Lcom/ninja/engine/VA;

    iput-object p3, p0, Lcom/ninja/engine/oo0O0o0o;->OooO0OO:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method public final onCancel()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0o0o;->OooO00o:Ljava/lang/Runnable;

    iget-object v1, p0, Lcom/ninja/engine/oo0O0o0o;->OooO0O0:Lcom/ninja/engine/VA;

    iget-object v2, p0, Lcom/ninja/engine/oo0O0o0o;->OooO0OO:Ljava/lang/Runnable;

    invoke-static {v0, v1, v2}, Lcom/ninja/engine/oo0O0o;->OooOo(Ljava/lang/Runnable;Lcom/ninja/engine/VA;Ljava/lang/Runnable;)V

    return-void
.end method
