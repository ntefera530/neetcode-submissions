/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        HashMap<Node, Node> map = new HashMap<>();
        return dfs(head, map);
    }

    public Node dfs(Node old, HashMap<Node, Node> map){
        if(old == null){
            return null;
        }

        Node newNode = new Node(old.val);
        map.put(old, newNode);
        newNode.next = dfs(old.next, map);
        if(map.containsKey(old.random)){
            newNode.random = map.get(old.random);
        }

        return newNode;

    }
}
