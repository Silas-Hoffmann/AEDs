#include <stdio.h>

int main (){ 
    char string1[100], string2[100], string3[200];
    int i=0, j=0;
    while(scanf("%s %s", string1, string2)!= EOF){
        while(string1[i]!='\0' && string2[i]!='\0' && string1[i]!='\n' && string2[i]!='\n'){
            string3[j]=string1[i];
            string3[j+1]=string2[i];
            i++;
            j+=2;
        }
        if (string1[i]=='\0' || string1[i]=='\n'){
            while (string2[i]!='\0' || string2[i]=='\n'){
                string3[j]=string2[i];
                i++;
                j++;
            }
        } else if (string2[i]=='\0' || string2[i]=='\n'){
            while (string1[i]!='\0' || string1[i]=='\n'){
                string3[j]=string1[i];
                i++;
                j++;
            }
        }
        string3[j]='\0';
        printf ("%s\n",string3);
        j=0;
        i=0;
    }
}
