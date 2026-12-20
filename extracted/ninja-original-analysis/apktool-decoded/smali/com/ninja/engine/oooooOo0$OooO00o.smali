.class public Lcom/ninja/engine/oooooOo0$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oooooOo0;->OooOO0(F)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lcom/ninja/engine/oooooOo0$OooO0o0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/oooooOo0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oooooOo0;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oooooOo0$OooO00o;->OooO00o:Lcom/ninja/engine/oooooOo0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oooooOo0$OooO0o0;Lcom/ninja/engine/oooooOo0$OooO0o0;)I
    .locals 0

    .line 1
    iget p1, p1, Lcom/ninja/engine/oooooOo0$OooO0o0;->OooO00o:I

    .line 2
    .line 3
    iget p2, p2, Lcom/ninja/engine/oooooOo0$OooO0o0;->OooO00o:I

    .line 4
    .line 5
    invoke-static {p1, p2}, Ljava/lang/Integer;->compare(II)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/ninja/engine/oooooOo0$OooO0o0;

    .line 2
    .line 3
    check-cast p2, Lcom/ninja/engine/oooooOo0$OooO0o0;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oooooOo0$OooO00o;->OooO00o(Lcom/ninja/engine/oooooOo0$OooO0o0;Lcom/ninja/engine/oooooOo0$OooO0o0;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method
