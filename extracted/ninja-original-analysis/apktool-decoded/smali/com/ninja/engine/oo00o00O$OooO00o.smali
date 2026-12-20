.class public Lcom/ninja/engine/oo00o00O$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo00o00O;->OooO0o0(Landroid/content/Context;Lcom/ninja/engine/oo00Ooo;Lcom/ninja/engine/o0o000oO;II)Landroid/graphics/Typeface;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Lcom/ninja/engine/oo00o00O$OooO0o0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooO00o:Ljava/lang/String;

.field public final synthetic OooO0O0:Landroid/content/Context;

.field public final synthetic OooO0OO:Lcom/ninja/engine/oo00Ooo;

.field public final synthetic OooO0Oo:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lcom/ninja/engine/oo00Ooo;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo00o00O$OooO00o;->OooO00o:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oo00o00O$OooO00o;->OooO0O0:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/oo00o00O$OooO00o;->OooO0OO:Lcom/ninja/engine/oo00Ooo;

    .line 6
    .line 7
    iput p4, p0, Lcom/ninja/engine/oo00o00O$OooO00o;->OooO0Oo:I

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/oo00o00O$OooO0o0;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo00o00O$OooO00o;->OooO00o:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/oo00o00O$OooO00o;->OooO0O0:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/oo00o00O$OooO00o;->OooO0OO:Lcom/ninja/engine/oo00Ooo;

    .line 6
    .line 7
    invoke-static {v2}, Lcom/ninja/engine/oo00o0o0;->OooO00o(Ljava/lang/Object;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget v3, p0, Lcom/ninja/engine/oo00o00O$OooO00o;->OooO0Oo:I

    .line 12
    .line 13
    invoke-static {v0, v1, v2, v3}, Lcom/ninja/engine/oo00o00O;->OooO0OO(Ljava/lang/String;Landroid/content/Context;Ljava/util/List;I)Lcom/ninja/engine/oo00o00O$OooO0o0;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo00o00O$OooO00o;->OooO00o()Lcom/ninja/engine/oo00o00O$OooO0o0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
