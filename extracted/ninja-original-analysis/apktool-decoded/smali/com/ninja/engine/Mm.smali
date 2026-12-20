.class public final synthetic Lcom/ninja/engine/Mm;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/Lm$OooO0o;

.field public final synthetic OooOo00:Landroid/graphics/Typeface;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/Lm$OooO0o;Landroid/graphics/Typeface;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/Mm;->OooOOoo:Lcom/ninja/engine/Lm$OooO0o;

    iput-object p2, p0, Lcom/ninja/engine/Mm;->OooOo00:Landroid/graphics/Typeface;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Mm;->OooOOoo:Lcom/ninja/engine/Lm$OooO0o;

    iget-object v1, p0, Lcom/ninja/engine/Mm;->OooOo00:Landroid/graphics/Typeface;

    invoke-static {v0, v1}, Lcom/ninja/engine/Lm$OooO0o;->OooO00o(Lcom/ninja/engine/Lm$OooO0o;Landroid/graphics/Typeface;)V

    return-void
.end method
