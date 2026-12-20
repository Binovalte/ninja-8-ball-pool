.class public final Lcom/ninja/engine/qn$OooO00o;
.super Lcom/ninja/engine/OooOoo0;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/eu;
    value = {
        "SMAP\nSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlidingWindow.kt\nkotlin/collections/RingBuffer$iterator$1\n+ 2 SlidingWindow.kt\nkotlin/collections/RingBuffer\n*L\n1#1,206:1\n204#2:207\n*S KotlinDebug\n*F\n+ 1 SlidingWindow.kt\nkotlin/collections/RingBuffer$iterator$1\n*L\n121#1:207\n*E\n"
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/qn;->iterator()Ljava/util/Iterator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/OooOoo0<",
        "TT;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlidingWindow.kt\nkotlin/collections/RingBuffer$iterator$1\n+ 2 SlidingWindow.kt\nkotlin/collections/RingBuffer\n*L\n1#1,206:1\n204#2:207\n*S KotlinDebug\n*F\n+ 1 SlidingWindow.kt\nkotlin/collections/RingBuffer$iterator$1\n*L\n121#1:207\n*E\n"
.end annotation


# instance fields
.field public OooOo0:I

.field public OooOo0O:I

.field public final synthetic OooOo0o:Lcom/ninja/engine/qn;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/qn<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/qn;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/qn<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/qn$OooO00o;->OooOo0o:Lcom/ninja/engine/qn;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/OooOoo0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/ninja/engine/OooOo0O;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iput v0, p0, Lcom/ninja/engine/qn$OooO00o;->OooOo0:I

    .line 11
    .line 12
    invoke-static {p1}, Lcom/ninja/engine/qn;->OooO0o0(Lcom/ninja/engine/qn;)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    iput p1, p0, Lcom/ninja/engine/qn$OooO00o;->OooOo0O:I

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/qn$OooO00o;->OooOo0:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/OooOoo0;->OooO0O0()V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/qn$OooO00o;->OooOo0o:Lcom/ninja/engine/qn;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/ninja/engine/qn;->OooO0O0(Lcom/ninja/engine/qn;)[Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget v1, p0, Lcom/ninja/engine/qn$OooO00o;->OooOo0O:I

    .line 16
    .line 17
    aget-object v0, v0, v1

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Lcom/ninja/engine/OooOoo0;->OooO0OO(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/ninja/engine/qn$OooO00o;->OooOo0o:Lcom/ninja/engine/qn;

    .line 23
    .line 24
    iget v1, p0, Lcom/ninja/engine/qn$OooO00o;->OooOo0O:I

    .line 25
    .line 26
    add-int/lit8 v1, v1, 0x1

    .line 27
    .line 28
    invoke-static {v0}, Lcom/ninja/engine/qn;->OooO0OO(Lcom/ninja/engine/qn;)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    rem-int/2addr v1, v0

    .line 33
    iput v1, p0, Lcom/ninja/engine/qn$OooO00o;->OooOo0O:I

    .line 34
    .line 35
    iget v0, p0, Lcom/ninja/engine/qn$OooO00o;->OooOo0:I

    .line 36
    .line 37
    add-int/lit8 v0, v0, -0x1

    .line 38
    .line 39
    iput v0, p0, Lcom/ninja/engine/qn$OooO00o;->OooOo0:I

    .line 40
    .line 41
    :goto_0
    return-void
.end method
