package binary_tree;

import java.util.LinkedList;
import java.util.Queue;

public class binaryTree {
    static class Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    static class BinaryTree{     // pre order sequence
        static int idx=-1;
        public static Node buildTree(int nodes[]){
            idx++;
            if(nodes[idx]==-1){
                return null;
            }
            Node newNode=new Node(nodes[idx]);
            newNode.left=buildTree(nodes);
            newNode.right=buildTree(nodes);
            return newNode;
        }
        public static void preorder(Node root){  //preorder traversal
            if(root==null){
                return;
            }
            System.out.println(root.data+" ");
            preorder(root.left);
            preorder(root.right);
        }
        public static void inorder(Node root){
            if(root==null){
                return;
            }
            inorder(root.left);
            System.out.print(root.data+" ");
            inorder(root.right);
        }
        public static void postorder(Node root){
            if(root==null){
                return;
            }
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data+" ");
        }
        //level order traversal
        public static void levelorder(Node root){
            if(root==null){
                return;
            }
            Queue<Node> queue=new LinkedList<>();
            queue.add(root);
            queue.add(null);
            while(!queue.isEmpty()){
                Node temp=queue.remove();
                if(temp==null){
                    System.out.println();
                    if(queue.isEmpty()){
                        break;
                    }else{
                        queue.add(null);
                    }
                }else{
                    System.out.print(temp.data+" ");
                    if(temp.left!=null){
                        queue.add(temp.left);
                    }
                    if(temp.right!=null){
                        queue.add(temp.right);
                    }
                }
            }
        }
        // find height
        public static int height(Node root){
            if(root==null){
                return 0;
            }
            int left=height(root.left);
            int right=height(root.right);
            return Math.max(left,right)+1;
        }


        //Count of Nodes
         public static int count(Node root){
            if(root==null){
                return 0;
            }
            int leftCount=count(root.left);
            int rightCount=count(root.right);
            return leftCount+rightCount+1;
         }


         //Sum Of Nodes
        public static int sum(Node root){
            if(root==null){
                return 0;
            }
            int leftSum=sum(root.left);
            int rightSum=sum(root.right);
            return leftSum+rightSum+root.data;
        }


        //Diameter
        public static int diameter(Node root){
            if(root==null){
                return 0;
            }
            int leftDiameter=diameter(root.left);
            int rightDiameter=diameter(root.right);
            int leftHight=height(root.left);
            int rightHight=height(root.right);
            int selfDiameter=leftHight+rightHight+1;
            return Math.max(selfDiameter,Math.max(leftDiameter,rightDiameter));
        }
    }
    void main(){
        int nodes[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinaryTree tree=new BinaryTree();
        Node root=tree.buildTree(nodes);
//        System.out.println(root.data+" ");
//        tree.preorder(root);
//        tree.inorder(root);
//        tree.postorder(root);
//        tree.levelorder(root);
        System.out.println(tree.height(root));
        System.out.println(tree.count(root));
        System.out.println(tree.sum(root));
        System.out.println(tree.diameter(root));
    }

}
