// generated with ast extension for cup
// version 0.8
// 15/1/2026 9:11:4


package rs.ac.bg.etf.pp1.ast;

public class FormParsIdentMoreComma extends FormParsIdentMore {

    private Type Type;
    private String I2;
    private SquareOnce SquareOnce;
    private FormParsIdentMore FormParsIdentMore;

    public FormParsIdentMoreComma (Type Type, String I2, SquareOnce SquareOnce, FormParsIdentMore FormParsIdentMore) {
        this.Type=Type;
        if(Type!=null) Type.setParent(this);
        this.I2=I2;
        this.SquareOnce=SquareOnce;
        if(SquareOnce!=null) SquareOnce.setParent(this);
        this.FormParsIdentMore=FormParsIdentMore;
        if(FormParsIdentMore!=null) FormParsIdentMore.setParent(this);
    }

    public Type getType() {
        return Type;
    }

    public void setType(Type Type) {
        this.Type=Type;
    }

    public String getI2() {
        return I2;
    }

    public void setI2(String I2) {
        this.I2=I2;
    }

    public SquareOnce getSquareOnce() {
        return SquareOnce;
    }

    public void setSquareOnce(SquareOnce SquareOnce) {
        this.SquareOnce=SquareOnce;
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
        if(SquareOnce!=null) SquareOnce.accept(visitor);
        if(FormParsIdentMore!=null) FormParsIdentMore.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(Type!=null) Type.traverseTopDown(visitor);
        if(SquareOnce!=null) SquareOnce.traverseTopDown(visitor);
        if(FormParsIdentMore!=null) FormParsIdentMore.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(Type!=null) Type.traverseBottomUp(visitor);
        if(SquareOnce!=null) SquareOnce.traverseBottomUp(visitor);
        if(FormParsIdentMore!=null) FormParsIdentMore.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("FormParsIdentMoreComma(\n");

        if(Type!=null)
            buffer.append(Type.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(" "+tab+I2);
        buffer.append("\n");

        if(SquareOnce!=null)
            buffer.append(SquareOnce.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(FormParsIdentMore!=null)
            buffer.append(FormParsIdentMore.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [FormParsIdentMoreComma]");
        return buffer.toString();
    }
}
