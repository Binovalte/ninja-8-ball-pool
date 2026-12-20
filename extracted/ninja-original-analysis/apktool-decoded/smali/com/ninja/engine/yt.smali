.class public interface abstract annotation Lcom/ninja/engine/yt;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation runtime Lcom/ninja/engine/Mx;
    allowedTargets = {
        .enum Lcom/ninja/engine/o00OO0O0;->OooOoO0:Lcom/ninja/engine/o00OO0O0;,
        .enum Lcom/ninja/engine/o00OO0O0;->OooOo:Lcom/ninja/engine/o00OO0O0;,
        .enum Lcom/ninja/engine/o00OO0O0;->OooOoOO:Lcom/ninja/engine/o00OO0O0;,
        .enum Lcom/ninja/engine/o00OO0O0;->OooOoo0:Lcom/ninja/engine/o00OO0O0;,
        .enum Lcom/ninja/engine/o00OO0O0;->OooOoo:Lcom/ninja/engine/o00OO0O0;,
        .enum Lcom/ninja/engine/o00OO0O0;->OooOo0o:Lcom/ninja/engine/o00OO0O0;,
        .enum Lcom/ninja/engine/o00OO0O0;->OooOo00:Lcom/ninja/engine/o00OO0O0;
    }
.end annotation

.annotation runtime Lcom/ninja/engine/N7;
.end annotation

.annotation runtime Lcom/ninja/engine/gn;
    value = .enum Lcom/ninja/engine/o00OO0;->OooOo00:Lcom/ninja/engine/o00OO0;
.end annotation

.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation Lcom/ninja/engine/yt;
        max = 0x7fffffffffffffffL
        min = -0x8000000000000000L
        multiple = 0x1L
        value = -0x1L
    .end subannotation
.end annotation

.annotation runtime Ljava/lang/annotation/Documented;
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->CLASS:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->FIELD:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->METHOD:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->PARAMETER:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->LOCAL_VARIABLE:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->ANNOTATION_TYPE:Ljava/lang/annotation/ElementType;
    }
.end annotation


# virtual methods
.method public abstract max()J
.end method

.method public abstract min()J
.end method

.method public abstract multiple()J
.end method

.method public abstract value()J
.end method
