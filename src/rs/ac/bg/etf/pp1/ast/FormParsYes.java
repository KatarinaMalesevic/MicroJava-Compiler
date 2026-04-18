// generated with ast extension for cup
// version 0.8
// 15/1/2026 9:11:4


package rs.ac.bg.etf.pp1.ast;

public class FormParsYes extends FormPars {

    private Type Type;
    private FormParsIdentOnce FormParsIdentOnce;
    private FormParsIdentMore FormParsIdentMore;

    public FormParsYes (Type Type, FormParsIdentOnce FormParsIdentOnce, FormParsIdentMore FormParsIdentMore) {
        this.Type=Type;
        if(Type!=null) Type.setParent(this);
        this.FormParsIdentOnce=FormParsIdentOnce;
        if(FormParsIdentOnce!=null) FormParsIdentOnce.setParent(this);
        this.FormParsIdentMore=FormParsIdentMore;
        if(FormParsIdentMore!=null) FormParsIdentMore.setParent(this);
    }

    public Type getType() {
        return Type;
    }

    public void setType(Type Type) {
        this.Type=Type;
    }

    public FormParsIdentOnce getFormParsIdentOnce() {
        return FormParsIdentOnce;
    }

    public void setFormParsIdentOnce(FormParsIdentOnce FormParsIdentOnce) {
        this.FormParsIdentOnce=FormParsIdentOnce;
    }

    public FormParsIdentMore getFormParsIdentMore() {
        return FormParsIdentMore;
    }

    public void setFormParsIdentMore(FormParsIdentMore FormParsIdentMore) {
        this.FormParsIdentMore=FormParsIdentMore;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(Type!=null) Type.accept(visitor);
        if(FormParsIdentOnce!=null) FormParsIdentOnce.accept(visitor);
        if(FormParsIdentMore!=null) FormParsIdentMore.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(Type!=null) Type.traverseTopDown(visitor);
        if(FormParsIdentOnce!=null) FormParsIdentOnce.traverseTopDown(visitor);
        if(FormParsIdentMore!=null) FormParsIdentMore.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(Type!=null) Type.traverseBottomUp(visitor);
        if(FormParsIdentOnce!=null) FormParsIdentOnce.traverseBottomUp(visitor);
        if(FormParsIdentMore!=null) FormParsIdentMore.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("FormParsYes(\n");

        if(Type!=null)
            buffer.append(Type.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(FormParsIdentOnce!=null)
            buffer.append(FormParsIdentOnce.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(FormParsIdentMore!=null)
            buffer.append(FormParsIdentMore.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [FormParsYes]");
        return buffer.toString();
    }
}
