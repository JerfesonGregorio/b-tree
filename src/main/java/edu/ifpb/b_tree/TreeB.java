package edu.ifpb.b_tree;

public class TreeB {

    Integer order;
    Node root;

    public TreeB(int order) {
        this.order = order;
        this.root = null;
    }

    private void split(Node node) {
        int midIndex = node.getListValuesSize() / 2;
        Integer middleValue = node.getValue(midIndex);

        Node leftNode = new Node(order);
        leftNode.insert(node.getValues(0, midIndex));

        Node rightNode = new Node(order);
        rightNode.insert(node.getValues(midIndex + 1, node.getListValuesSize()));

        if (!node.isSheet()) {
            leftNode.getListChildren().addAll(node.getListChildren().subList(0, midIndex + 1));
            for(Node child : leftNode.getListChildren()) {
                child.setFather(leftNode);
            }

            rightNode.getListChildren().addAll(node.getListChildren().subList(midIndex + 1, node.getListChildrenSize()));
            for(Node child : rightNode.getListChildren()) {
                child.setFather(rightNode);
            }
        }

        if (node.getFather() == null) {
            Node newRoot = new Node(order);
            newRoot.insert(middleValue);
            this.root = newRoot;

            newRoot.getListChildren().add(leftNode);
            newRoot.getListChildren().add(rightNode);
            leftNode.setFather(newRoot);
            rightNode.setFather(newRoot);

        } else {
            Node parent = node.getFather();
            parent.insert(middleValue);

            parent.getListChildren().remove(node);

            int insertionPoint = parent.getListValues().indexOf(middleValue);
            parent.getListChildren().add(insertionPoint, leftNode);
            parent.getListChildren().add(insertionPoint + 1, rightNode);
            leftNode.setFather(parent);
            rightNode.setFather(parent);

            if (parent.getListValuesSize().equals(order)) {
                split(parent);
            }
        }
    }

    private void insert(Integer value, Node node) {

        if(this.root == null) {
            this.root = new Node(order);
            this.root.insert(value);
        } else if(node.isSheet()) {
            node.insert(value);
            if(node.getListValuesSize().equals(order)) {
                split(node);
            }
        } else {
            int i = 0;
            while (i < node.getListValuesSize() && value > node.getValue(i)) {
                i++;
            }
            insert(value, node.getChildren(i));
        }

    }

    public void insert(Integer value) {
        insert(value, this.root);
    }

    @Override
    public String toString() {
        if (root == null) {
            return "Árvore vazia";
        }
        StringBuilder sb = new StringBuilder();
        buildString(root, sb, "", true, true);
        return sb.toString();
    }

    private void buildString(Node node, StringBuilder sb, String prefix, boolean isRoot_or_Last, boolean isRoot) {
        sb.append(isRoot ? "" : prefix)
                .append(isRoot ? "" : (isRoot_or_Last ? "└── " : "├── "))
                .append(node.getListValues()) // Imprime os valores do nó
                .append("\n");

        if (!node.isSheet()) {
            int childrenCount = node.getListChildrenSize();
            for (int i = 0; i < childrenCount; i++) {
                Node child = node.getChildren(i);
                boolean isLastChild = (i == childrenCount - 1);
                String newPrefix = prefix + (isRoot_or_Last ? "    " : "|   ");

                buildString(child, sb, newPrefix, isLastChild, false);
            }
        }
    }

}
