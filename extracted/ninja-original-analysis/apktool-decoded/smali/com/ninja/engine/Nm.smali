.class public final synthetic Lcom/ninja/engine/Nm;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/Lm$OooO0o;

.field public final synthetic OooOo00:I


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/Lm$OooO0o;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/Nm;->OooOOoo:Lcom/ninja/engine/Lm$OooO0o;

    iput p2, p0, Lcom/ninja/engine/Nm;->OooOo00:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Nm;->OooOOoo:Lcom/ninja/engine/Lm$OooO0o;

    iget v1, p0, Lcom/ninja/engine/Nm;->OooOo00:I

    invoke-static {v0, v1}, Lcom/ninja/engine/Lm$OooO0o;->OooO0O0(Lcom/ninja/engine/Lm$OooO0o;I)V

    return-void
.end method
