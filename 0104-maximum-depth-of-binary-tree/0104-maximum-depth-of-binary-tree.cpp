/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode() : val(0), left(nullptr), right(nullptr) {}
 *     TreeNode(int x) : val(x), left(nullptr), right(nullptr) {}
 *     TreeNode(int x, TreeNode *left, TreeNode *right) : val(x), left(left), right(right) {}
 * };
 */
class Solution {
public:
    int maxDepth(TreeNode* root) {
        if(root==nullptr){
            return 0;
        }
        queue<TreeNode*> que;
        que.push(root);
        int level=0;
        while(!que.empty()){
            int nodes=que.size();
            while(nodes>0){
                TreeNode* ele=que.front();
                que.pop();
                if(ele->left!=nullptr)
                    que.push(ele->left);
                if(ele->right!=nullptr)
                    que.push(ele->right);
                nodes--;
            }
            level++;
        }
        return level;
    }
};