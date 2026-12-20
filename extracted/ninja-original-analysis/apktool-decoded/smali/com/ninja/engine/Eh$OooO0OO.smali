.class public Lcom/ninja/engine/Eh$OooO0OO;
.super Landroid/print/PrintDocumentAdapter;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x13
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Eh;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0OO"
.end annotation


# instance fields
.field public final OooO00o:Ljava/lang/String;

.field public final OooO0O0:I

.field public final OooO0OO:Landroid/graphics/Bitmap;

.field public final OooO0Oo:Lcom/ninja/engine/Eh$OooO0O0;

.field public final synthetic OooO0o:Lcom/ninja/engine/Eh;

.field public OooO0o0:Landroid/print/PrintAttributes;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Eh;Ljava/lang/String;ILandroid/graphics/Bitmap;Lcom/ninja/engine/Eh$OooO0O0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Eh$OooO0OO;->OooO0o:Lcom/ninja/engine/Eh;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/print/PrintDocumentAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/Eh$OooO0OO;->OooO00o:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, Lcom/ninja/engine/Eh$OooO0OO;->OooO0O0:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/ninja/engine/Eh$OooO0OO;->OooO0OO:Landroid/graphics/Bitmap;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/ninja/engine/Eh$OooO0OO;->OooO0Oo:Lcom/ninja/engine/Eh$OooO0O0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public onFinish()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Eh$OooO0OO;->OooO0Oo:Lcom/ninja/engine/Eh$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/ninja/engine/Eh$OooO0O0;->OooO00o()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public onLayout(Landroid/print/PrintAttributes;Landroid/print/PrintAttributes;Landroid/os/CancellationSignal;Landroid/print/PrintDocumentAdapter$LayoutResultCallback;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/ninja/engine/Eh$OooO0OO;->OooO0o0:Landroid/print/PrintAttributes;

    .line 2
    .line 3
    new-instance p3, Landroid/print/PrintDocumentInfo$Builder;

    .line 4
    .line 5
    iget-object p5, p0, Lcom/ninja/engine/Eh$OooO0OO;->OooO00o:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p3, p5}, Landroid/print/PrintDocumentInfo$Builder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 p5, 0x1

    .line 11
    invoke-virtual {p3, p5}, Landroid/print/PrintDocumentInfo$Builder;->setContentType(I)Landroid/print/PrintDocumentInfo$Builder;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    invoke-virtual {p3, p5}, Landroid/print/PrintDocumentInfo$Builder;->setPageCount(I)Landroid/print/PrintDocumentInfo$Builder;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    invoke-virtual {p3}, Landroid/print/PrintDocumentInfo$Builder;->build()Landroid/print/PrintDocumentInfo;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    invoke-virtual {p2, p1}, Landroid/print/PrintAttributes;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    xor-int/2addr p1, p5

    .line 28
    invoke-virtual {p4, p3, p1}, Landroid/print/PrintDocumentAdapter$LayoutResultCallback;->onLayoutFinished(Landroid/print/PrintDocumentInfo;Z)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public onWrite([Landroid/print/PageRange;Landroid/os/ParcelFileDescriptor;Landroid/os/CancellationSignal;Landroid/print/PrintDocumentAdapter$WriteResultCallback;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Eh$OooO0OO;->OooO0o:Lcom/ninja/engine/Eh;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/Eh$OooO0OO;->OooO0o0:Landroid/print/PrintAttributes;

    .line 4
    .line 5
    iget v2, p0, Lcom/ninja/engine/Eh$OooO0OO;->OooO0O0:I

    .line 6
    .line 7
    iget-object v3, p0, Lcom/ninja/engine/Eh$OooO0OO;->OooO0OO:Landroid/graphics/Bitmap;

    .line 8
    .line 9
    move-object v4, p2

    .line 10
    move-object v5, p3

    .line 11
    move-object v6, p4

    .line 12
    invoke-virtual/range {v0 .. v6}, Lcom/ninja/engine/Eh;->OooOOo(Landroid/print/PrintAttributes;ILandroid/graphics/Bitmap;Landroid/os/ParcelFileDescriptor;Landroid/os/CancellationSignal;Landroid/print/PrintDocumentAdapter$WriteResultCallback;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
