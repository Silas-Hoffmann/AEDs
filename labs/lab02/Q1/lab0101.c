#include <stdio.h>

int main (){
    char str1[100], str2[100], str3[200];
    int i, j;
    while (scanf("%s %s", str1, str2) != EOF){
        i=0;
        j=0;
        
        while (str1[i]!='\0' && str2[i]!='\0'){
            str3[j++]=str1[i];
            str3[j++]=str2[i];
            i++;
        }
        while (str1[i]!='\0'){
            str3[j++]=str1[i++];
        }
        while (str2[i]!='\0'){
            str3[j++]=str2[i++];
        }
        str3[j]='\0';
        printf("%s\n",str3);
    }
    return 0;
}