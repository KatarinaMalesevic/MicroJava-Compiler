// generated with ast extension for cup
// version 0.8
// 15/1/2026 9:11:4


package rs.ac.bg.etf.pp1.ast;

public class EnumDeclIdentOnce implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private String I1;
    private EnumEqualNum EnumEqualNum;

    public EnumDeclIdentOnce (String I1, EnumEqualNum EnumEqualNum) {
        this.I1=I1;
        this.EnumEqualNum=EnumEqualNum;
        if(EnumEqualNum!=null) EnumEqualNum.setParent(this);
    }

    public String getI1() {
        return I1;
    }

    public void setI1(String I1) {
        this.I1=I1;
    }

    public EnumEqualNum getEnumEqualNum() {
        return EnumEqualNum;
    }

    public void setEnumEqualNum(EnumEqualNum EnumEqualNum) {
        this.EnumEqualNum=EnumEqualNum;
    }

    public SyntaxNode getParent() {
        return parent;
    }

    public void setParent(SyntaxNode parent) {
        this.parent=parent;
    }

    public int getLine() {
        return line;
    }

    public void setLine(int line) {
        this.line=line;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(EnumEqualNum!=null) EnumEqualNum.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(EnumEqualNum!=null) EnumEqualNum.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(EnumEqualNum!=null) EnumEqualNum.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("EnumDeclIdentOnce(\n");

        buffer.append(" "+tab+I1);
        buffer.append("\n");

        if(EnumEqualNum!=null)
            buffer.append(EnumEqualNum.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [EnumDeclIdentOnce]");
        return buffer.toString();
    }
}
