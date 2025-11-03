#include<iostream>
#include<string>
#include<stack>
#include<cstring> // for strlen
using namespace std;

int main(){
    char str[12] = "abcdefghijk";
    stack<char> stack1, stack2;
    int i;

    for(i = 0; i < strlen(str) / 2; i++)
        stack1.push(str[i]);

    for(i = i; i < strlen(str); i++)
        stack2.push(str[i]);

    while(!stack1.empty()){
        stack2.push(stack1.top());
        stack1.pop(); // fixed here
    }

    while(!stack2.empty()){
        cout << stack2.top();
        stack2.pop();
    }

    return 0;
}
