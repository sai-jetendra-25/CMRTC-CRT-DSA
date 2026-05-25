package trees;

class Node
{
	int data;
	Node left, right;
	Node(int data)
	{
		this.data = data;
		this.left = this.right = null;
	}	
}
public class BinarySearchTree 
{
	static boolean search(Node root, int key)
	{
		if(root == null)
			return false;
		if(root.data == key)
			return true;
		return key<root.data? search(root.left,key):search(root.right,key);
	}
	static Node insert (Node root, int data)
	{
		if(root == null)
		{
		return new Node(data);
	}
	else
	{
		if(data<root.data)
		{
			root.left = insert(root.left,data);
		}
		else
			root.right = insert(root.right,data);
		return root;
	}
}
	static Node delete(Node root, int key)
	{
		if(root == null)
			return null;
		if(key<root.data)
		{
			root.left = delete(root.left,key);
		}
		else if(key>root.data)
		{
			root.right = delete(root.right,key);
		}
		else
		{
			if(root.left == null)
				return root.right;
			if(root.right == null)
				return root.left;
			
			Node replacer = findMin(root.right);
			root.data = replacer.data;
			root.right = delete(root.right,replacer.data);
		}
		return root;
	}
	
	static Node findMin(Node root)
	{
		while(root.left != null)
		{
			root = root.left;
		}
		return root;
	}
	public static void main(String[] args) 
	{
		int[] arr = new int[] {52,1,5,7,4,-5,25,11};
		Node root = null;
		for(int curr : arr)
		{
			root = insert(root,curr);
		}
	}
}