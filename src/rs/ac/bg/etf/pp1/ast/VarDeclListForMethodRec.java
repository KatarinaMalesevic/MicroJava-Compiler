// generated with ast extension for cup
// version 0.8
// 15/1/2026 9:11:4


package rs.ac.bg.etf.pp1.ast;

public class VarDeclListForMethodRec extends VarDeclListForMethod {

    private VarDeclListForMethod VarDeclListForMethod;
    private VarDeclList VarDeclList;

    public VarDeclListForMethodRec (VarDeclListForMethod VarDeclListForMethod, VarDeclList VarDeclList) {
        this.VarDeclListForMethod=VarDeclListForMethod;
        if(VarDeclListForMethod!=null) VarDeclListForMethod.setParent(this);
        this.VarDeclList=VarDeclList;
        if(VarDeclList!=null) VarDeclList.setParent(this);
    }

    public VarDeclListForMethod getVarDeclListForMethod() {
        return VarDeclListForMethod;
    }

    public void setVarDeclListForMethod(VarDeclListForMethod VarDeclListForMethod) {
        this.VarDeclListForMethod=VarDeclListForMethod;
    }

    public VarDeclList getVarDeclList() {
        return VarDeclList;
    }

    public void setVarDeclList(VarDeclList VarDeclList) {
        this.VarDeclList=VarDeclList;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(VarDeclListForMethod!=null) VarDeclListForMethod.accept(visitor);
        if(VarDeclList!=null) VarDeclList.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(VarDeclListForMethod!=null) VarDeclListForMethod.traverseTopDown(visitor);
        if(VarDeclList!=null) VarDeclList.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(VarDeclListForMethod!=null) VarDeclListForMethod.traverseBottomUp(visitor);
        if(VarDeclList!=null) VarDeclList.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("VarDeclListForMethodRec(\n");

        if(VarDeclListForMethod!=null)
            buffer.append(VarDeclListForMethod.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(VarDeclList!=null)
            buffer.append(VarDeclList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [VarDeclListForMethodRec]");
        return buffer.toString();
    }
}
