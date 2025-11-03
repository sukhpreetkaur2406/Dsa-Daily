#include <iostream>
using namespace std;

#define DOUBLE(X) (2 * (X))  
inline int TRIPLE(int X) {
    return 3 * X;
}

int main() {
    cout << DOUBLE(10 + 10) << " ";   
    cout << TRIPLE(10 + 10) << " ";   
    return 0;
}
