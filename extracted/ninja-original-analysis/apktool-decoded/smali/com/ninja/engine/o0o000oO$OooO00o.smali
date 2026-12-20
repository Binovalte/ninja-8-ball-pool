.class public Lcom/ninja/engine/o0o000oO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o0o000oO;->OooO0OO(Landroid/graphics/Typeface;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oo00oOOO$OooO0Oo;

.field public final synthetic OooOo0:Lcom/ninja/engine/o0o000oO;

.field public final synthetic OooOo00:Landroid/graphics/Typeface;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0o000oO;Lcom/ninja/engine/oo00oOOO$OooO0Oo;Landroid/graphics/Typeface;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010,
            0x1010
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0o000oO$OooO00o;->OooOo0:Lcom/ninja/engine/o0o000oO;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/o0o000oO$OooO00o;->OooOOoo:Lcom/ninja/engine/oo00oOOO$OooO0Oo;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/o0o000oO$OooO00o;->OooOo00:Landroid/graphics/Typeface;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o000oO$OooO00o;->OooOOoo:Lcom/ninja/engine/oo00oOOO$OooO0Oo;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/o0o000oO$OooO00o;->OooOo00:Landroid/graphics/Typeface;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oo00oOOO$OooO0Oo;->OooO0O0(Landroid/graphics/Typeface;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
