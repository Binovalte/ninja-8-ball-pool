.class public Lcom/ninja/engine/o0o0Oo00$OooO00o$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o0o0Oo00$OooO00o;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:F

.field public final synthetic OooOo00:Lcom/ninja/engine/o0o0Oo00$OooO00o;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0o0Oo00$OooO00o;F)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010
        }
        names = {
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
    iput-object p1, p0, Lcom/ninja/engine/o0o0Oo00$OooO00o$OooO00o;->OooOo00:Lcom/ninja/engine/o0o0Oo00$OooO00o;

    .line 2
    .line 3
    iput p2, p0, Lcom/ninja/engine/o0o0Oo00$OooO00o$OooO00o;->OooOOoo:F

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
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo00$OooO00o$OooO00o;->OooOo00:Lcom/ninja/engine/o0o0Oo00$OooO00o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/o0o0Oo00$OooO00o;->OooOOoo:Lcom/ninja/engine/o0o0Oo00;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/o0o0Oo00;->Oooo0oO(Lcom/ninja/engine/o0o0Oo00;)Lcom/ninja/engine/m7;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/high16 v1, 0x3f800000    # 1.0f

    .line 10
    .line 11
    iget v2, p0, Lcom/ninja/engine/o0o0Oo00$OooO00o$OooO00o;->OooOOoo:F

    .line 12
    .line 13
    const/4 v3, 0x5

    .line 14
    invoke-virtual {v0, v3, v1, v2}, Lcom/ninja/engine/m7;->o0000o0O(IFF)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
