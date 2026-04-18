// generated with ast extension for cup
// version 0.8
// 15/1/2026 9:11:4


package rs.ac.bg.etf.pp1.ast;

public class DesignatorChain extends Designator {

    private DesignatorEnumOrArrayName DesignatorEnumOrArrayName;
    private DesignatorMore DesignatorMore;

    public DesignatorChain (DesignatorEnumOrArrayName DesignatorEnumOrArrayName, DesignatorMore DesignatorMore) {
        this.DesignatorEnumOrArrayName=DesignatorEnumOrArrayName;
        if(DesignatorEnumOrArrayName!=null) DesignatorEnumOrArrayName.setParent(this);
        this.DesignatorMore=DesignatorMore;
        if(DesignatorMore!=null) DesignatorMore.setParent(this);
    }

    public DesignatorEnumOrArrayName getDesignatorEnumOrArrayName() {
        return DesignatorEnumOrArrayName;
    }

    public void setDesignatorEnumOrArrayName(DesignatorEnumOrArrayName DesignatorEnumOrArrayName) {
        this.DesignatorEnumOrArrayName=DesignatorEnumOrArrayName;
    }

    public DesignatorMore getDesignatorMore() {
        return DesignatorMore;
    }

    public void setDesignatorMore(DesignatorMore DesignatorMore) {
        this.DesignatorMore=DesignatorMore;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(DesignatorEnumOrArrayName!=null) DesignatorEnumOrArrayName.accept(visitor);
        if(DesignatorMore!=null) DesignatorMore.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DesignatorEnumOrArrayName!=null) DesignatorEnumOrArrayName.traverseTopDown(visitor);
        if(DesignatorMore!=null) DesignatorMore.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DesignatorEnumOrArrayName!=null) DesignatorEnumOrArrayName.traverseBottomUp(visitor);
        if(DesignatorMore!=null) DesignatorMore.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("DesignatorChain(\n");

        if(DesignatorEnumOrArrayName!=null)
            buffer.append(DesignatorEnumOrArrayName.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(DesignatorMore!=null)
            buffer.append(DesignatorMore.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [DesignatorChain]");
        return buffer.toString();
    }
}
