# Tree Patterns

## Pattern 1: "Traverse tree (inorder/preorder/postorder)"
**Logic**: Visit nodes in specific order (recursive or iterative)
**Code**: Templates #1, #2
**Blanks**: The order of visiting root, left, right
**Key**: Inorder of BST = sorted order

## Pattern 2: "Level-by-level processing"
**Logic**: BFS with queue, process all nodes at current level
**Code**: Template #3
**Blanks**: What to do with each node at each level
**Key**: `int size = queue.size()` before the for loop

## Pattern 3: "Check property (balanced, symmetric, valid BST)"
**Logic**: Recursive check with passing down constraints
**Code**: Template #5 (Validate BST)
**Blanks**: The constraints (min, max bounds)
**Key**: `validate(left, min, node.val)` and `validate(right, node.val, max)`

## Pattern 4: "Find path/ancestor"
**Logic**: Recursive, return node when condition met
**Code**: Templates #6, #7 (LCA)
**Blanks**: The condition for returning
**Key**: `if (left != null && right != null) return root;`

## Pattern 5: "Reconstruct tree"
**Logic**: Use inorder map + preorder/postorder to find root position
**Code**: Template #8
**Blanks**: The indices calculation
**Key**: `inMap.get(root.val)` gives root position in inorder

## Pattern 6: "Max/min path/sum/distance"
**Logic**: Post-order DFS, compute contribution from children
**Code**: Template #10 (Max Path Sum)
**Blanks**: How to combine left and right results
**Key**: `Math.max(..., 0)` to ignore negative paths

## Pattern 7: "BST operations (insert, delete, search)"
**Logic**: Compare with root, go left if smaller, right if larger
**Code**: Template #6 (LCA on BST shows the comparison)
**Blanks**: None
**Key**: BST property: left < root < right

## Common Mistake
```java
// WRONG: Comparing with parent
if (node.left.val < node.val) ...
// RIGHT: Using bounds
if (node.val <= min || node.val >= max) return false;
```