package edu.ifpb;

import edu.ifpb.b_tree.TreeB;

public class Main {
    public static void main(String[] args) {

        TreeB treeB = new TreeB(4);

        treeB.insert(10);
        treeB.insert(20);
        treeB.insert(30);
        treeB.insert(15);
        treeB.insert(17);
        treeB.insert(19);
        treeB.insert(25);
        treeB.insert(1);
        treeB.insert(3);
        treeB.insert(2);
        treeB.insert(90);
        treeB.insert(34);
        treeB.insert(14);
        treeB.insert(53);
        treeB.insert(37);
        treeB.insert(88);
        treeB.insert(44);

        System.out.println(treeB);

    }
}