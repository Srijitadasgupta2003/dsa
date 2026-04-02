# Tree Edge Cases Checklist

## Input
- [ ] `root == null` (empty tree)
- [ ] Single node (only root)
- [ ] Only left children (skewed left)
- [ ] Only right children (skewed right / BST linked list)
- [ ] Complete binary tree
- [ ] Perfect binary tree

## BST Specific
- [ ] All nodes same value
- [ ] Duplicate values (not valid BST!)
- [ ] Min/max integer values (use `long` for bounds)
- [ ] Search for non-existent value
- [ ] Insert at root level

## Path/Sum Problems
- [ ] All negative values
- [ ] Path must include at least one node
- [ ] Path doesn't need to go through root
- [ ] Path can start and end at any node

## Traversal
- [ ] Empty tree traversal returns empty list
- [ ] Single node traversal
- [ ] Level order of single level

## LCA
- [ ] One node is ancestor of another
- [ ] Nodes are the same
- [ ] Nodes in different subtrees
- [ ] One or both nodes not in tree

## Construction
- [ ] Preorder and inorder are single element
- [ ] Tree is completely skewed
- [ ] Verify: len(preorder) == len(inorder)

## General
- [ ] Recursive depth can exceed stack limit for skewed trees (10^4+ nodes)
- [ ] Use `long.MIN_VALUE` / `long.MAX_VALUE` instead of `Integer.MIN_VALUE` / `Integer.MAX_VALUE` for bounds