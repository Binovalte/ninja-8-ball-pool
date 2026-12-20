.class public final synthetic Lcom/ninja/engine/vu;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/zu;

.field public final synthetic OooOo00:I


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/zu;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/vu;->OooOOoo:Lcom/ninja/engine/zu;

    iput p2, p0, Lcom/ninja/engine/vu;->OooOo00:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/vu;->OooOOoo:Lcom/ninja/engine/zu;

    iget v1, p0, Lcom/ninja/engine/vu;->OooOo00:I

    invoke-static {v0, v1}, Lcom/ninja/engine/zu;->o00O00o(Lcom/ninja/engine/zu;I)V

    return-void
.end method
