.class public Lcom/ninja/engine/O9$OooO0OO;
.super Landroidx/viewpager2/widget/ViewPager2$OooOO0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/O9;->o00O0o0O(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroid/widget/TextView;

.field public final synthetic OooO0O0:I

.field public final synthetic OooO0OO:Lcom/ninja/engine/O9;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/O9;Landroid/widget/TextView;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/O9$OooO0OO;->OooO0OO:Lcom/ninja/engine/O9;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/O9$OooO0OO;->OooO00o:Landroid/widget/TextView;

    .line 4
    .line 5
    iput p3, p0, Lcom/ninja/engine/O9$OooO0OO;->OooO0O0:I

    .line 6
    .line 7
    invoke-direct {p0}, Landroidx/viewpager2/widget/ViewPager2$OooOO0;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public OooO0OO(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/O9$OooO0OO;->OooO00o:Landroid/widget/TextView;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    add-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string p1, " / "

    .line 14
    .line 15
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget p1, p0, Lcom/ninja/engine/O9$OooO0OO;->OooO0O0:I

    .line 19
    .line 20
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
