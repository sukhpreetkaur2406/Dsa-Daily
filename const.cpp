#include<iostream>
using namespace std;
#define C1 10+1
const int C2=10+2;
int main(){
    int n1,n2;
    n1=C1*100*C2;
    n2= C2*100*C1;
    cout<<n1<< " "<<n2;
    return 0;
    
}