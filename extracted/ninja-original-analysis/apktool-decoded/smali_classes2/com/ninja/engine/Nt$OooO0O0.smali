.class public final Lcom/ninja/engine/Nt$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/bq;


# annotations
.annotation build Lcom/ninja/engine/eu;
    value = {
        "SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 SlidingWindow.kt\nkotlin/collections/SlidingWindowKt\n*L\n1#1,680:1\n19#2:681\n*E\n"
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/Nt;->OooO0OO(Lcom/ninja/engine/bq;IIZZ)Lcom/ninja/engine/bq;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/bq<",
        "Ljava/util/List<",
        "+TT;>;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 SlidingWindow.kt\nkotlin/collections/SlidingWindowKt\n*L\n1#1,680:1\n19#2:681\n*E\n"
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/bq;

.field public final synthetic OooO0O0:I

.field public final synthetic OooO0OO:I

.field public final synthetic OooO0Oo:Z

.field public final synthetic OooO0o0:Z


# direct methods
.method public constructor <init>(Lcom/ninja/engine/bq;IIZZ)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Nt$OooO0O0;->OooO00o:Lcom/ninja/engine/bq;

    .line 2
    .line 3
    iput p2, p0, Lcom/ninja/engine/Nt$OooO0O0;->OooO0O0:I

    .line 4
    .line 5
    iput p3, p0, Lcom/ninja/engine/Nt$OooO0O0;->OooO0OO:I

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/ninja/engine/Nt$OooO0O0;->OooO0Oo:Z

    .line 8
    .line 9
    iput-boolean p5, p0, Lcom/ninja/engine/Nt$OooO0O0;->OooO0o0:Z

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public iterator()Ljava/util/Iterator;
    .locals 5
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/util/List<",
            "+TT;>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Nt$OooO0O0;->OooO00o:Lcom/ninja/engine/bq;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/bq;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Lcom/ninja/engine/Nt$OooO0O0;->OooO0O0:I

    .line 8
    .line 9
    iget v2, p0, Lcom/ninja/engine/Nt$OooO0O0;->OooO0OO:I

    .line 10
    .line 11
    iget-boolean v3, p0, Lcom/ninja/engine/Nt$OooO0O0;->OooO0Oo:Z

    .line 12
    .line 13
    iget-boolean v4, p0, Lcom/ninja/engine/Nt$OooO0O0;->OooO0o0:Z

    .line 14
    .line 15
    invoke-static {v0, v1, v2, v3, v4}, Lcom/ninja/engine/Nt;->OooO0O0(Ljava/util/Iterator;IIZZ)Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method
