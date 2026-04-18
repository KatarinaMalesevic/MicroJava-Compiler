// generated with ast extension for cup
// version 0.8
// 15/1/2026 9:11:4


package rs.ac.bg.etf.pp1.ast;

public class DesignatorStatementActPar extends DesignatorStatement {

    private Designator Designator;
    private ActParsOnce ActParsOnce;

    public DesignatorStatementActPar (Designator Designator, ActParsOnce ActParsOnce) {
        this.Designator=Designator;
        if(Designator!=null) Designator.setParent(this);
        this.ActParsOnce=ActParsOnce;
        if(ActParsOnce!=null) ActParsOnce.setParent(this);
    }

    public Designator getDesignator() {
        return Designator;
    }

    public void setDesignator(Designator Designator) {
        this.Designator=Designator;
    }

    public ActParsOnce getActParsOnce() {
        return ActParsOnce;
    }

    public void setActParsOnce(ActParsOnce ActParsOnce) {
        this.ActParsOnce=ActParsOnce;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(Designator!=null) Designator.accept(visitor);
        if(ActParsOnce!=null) ActParsOnce.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(Designator!=null) Designator.traverseTopDown(visitor);
        if(ActParsOnce!=null) ActParsOnce.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(Designator!=null) Designator.traverseBottomUp(visitor);
        if(ActParsOnce!=null) ActParsOnce.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("DesignatorStatementActPar(\n");

        if(Designator!=null)
            buffer.append(Designator.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ActParsOnce!=null)
            buffer.append(ActParsOnce.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [DesignatorStatementActPar]");
        return buffer.toString();
    }
}
