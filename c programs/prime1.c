#include<stdio.h>
int main()
{
    int n,i=2,count=0;
    printf("enter a numbers");
    scanf("%d",&n);
    while(i<n)
    {
        if(n%i==0)
         count++;
        i++;
    }
    if(count>0)
     printf(" is not a prime number");
    else
     printf(" is  a prime number");
    return 0;
}