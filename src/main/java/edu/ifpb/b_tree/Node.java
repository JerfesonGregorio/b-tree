package edu.ifpb.b_tree;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Node {
    ArrayList<Integer> listValues;
    ArrayList<Node> children;
    Node father;

    public Node(Integer order) {
        this.listValues = new ArrayList<>(order);
        this.children = new ArrayList<>(order);
        this.father = null;
    }

    public void insert(Integer valor) {
        this.listValues.add(valor);
        Collections.sort(this.listValues);
    }

    public void insert(List<Integer> valor) {
        this.listValues.addAll(valor);
        Collections.sort(this.listValues);
    }

    public boolean isSheet() {
        return this.children.isEmpty();
    }

    public Integer getValue(int index) {
        return this.listValues.get(index);
    }

    public List<Integer> getValues(int fromIndex, int toIndex) {
        return this.listValues.subList(fromIndex, toIndex);
    }

    public Node getChildren(int index) {
        return this.children.get(index);
    }

    public Node getFather() {
        return this.father;
    }

    public void setFather(Node node) {
        this.father = node;
    }

    public Integer getListValuesSize() {
        return this.listValues.size();
    }

    public Integer getListChildrenSize() {
        return this.children.size();
    }

    public ArrayList<Integer> getListValues() {
        return this.listValues;
    }

    public ArrayList<Node> getListChildren() {
        return this.children;
    }

    @Override
    public String toString() {
        return toStringHelper("");
    }

    private String toStringHelper(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent)
                .append("Valores: ")
                .append(listValues)
                .append("\n");

        for (int i = 0; i < children.size(); i++) {
            sb.append(indent)
                    .append("Filho ")
                    .append(i)
                    .append(":\n")
                    .append(children.get(i).toStringHelper(indent + "    "));
        }

        return sb.toString();
    }

}