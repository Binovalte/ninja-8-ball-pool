.class public final synthetic Lcom/ninja/engine/Gt;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/view/widgets/SlashRevealTextView;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/view/widgets/SlashRevealTextView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/Gt;->OooOOoo:Lcom/ninja/engine/view/widgets/SlashRevealTextView;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Gt;->OooOOoo:Lcom/ninja/engine/view/widgets/SlashRevealTextView;

    invoke-virtual {v0}, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->startCut()V

    return-void
.end method
