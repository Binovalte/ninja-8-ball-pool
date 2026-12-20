.class public Lcom/ninja/engine/Pl$OooO0OO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/Pl$OooO0OO;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oOo00oO0;

.field public final synthetic OooOo0:Lcom/ninja/engine/Pl$OooO0OO;

.field public final synthetic OooOo00:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Pl$OooO0OO;Lcom/ninja/engine/oOo00oO0;Ljava/lang/Object;)V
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
    iput-object p1, p0, Lcom/ninja/engine/Pl$OooO0OO$OooO00o;->OooOo0:Lcom/ninja/engine/Pl$OooO0OO;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/Pl$OooO0OO$OooO00o;->OooOOoo:Lcom/ninja/engine/oOo00oO0;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/Pl$OooO0OO$OooO00o;->OooOo00:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/ninja/engine/Pl$OooO0OO$OooO00o;->OooOOoo:Lcom/ninja/engine/oOo00oO0;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/Pl$OooO0OO$OooO00o;->OooOo00:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lcom/ninja/engine/oOo00oO0;->accept(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
