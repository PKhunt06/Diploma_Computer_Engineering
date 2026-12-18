// P-3 Write a Program to implement Hill Cipher for basic encryption techniques.


#include <stdio.h>
#include <string.h>
#include <ctype.h>

int main()
{
    char text[100];
    int key[2][2], i, j, k;
    int a, b, c1, c2;
    int len;

    printf("Enter a message (letters only): ");
    scanf("%99s", text);

    len = strlen(text);

    // Add X if message length is odd
    if(len % 2 != 0)
    {
        text[len] = 'X';
        text[len + 1] = '\0';
        len++;
    }

    printf("Enter 2x2 key matrix:\n");

    for(i = 0; i < 2; i++)
    {
        for(j = 0; j < 2; j++)
        {
            scanf("%d", &key[i][j]);
        }
    }

    printf("\nEncrypted Message: ");

    // Hill Cipher Encryption
    for(i = 0; i < len; i += 2)
    {
        a = toupper(text[i]) - 'A';
        b = toupper(text[i + 1]) - 'A';

        c1 = (key[0][0] * a + key[0][1] * b) % 26;
        c2 = (key[1][0] * a + key[1][1] * b) % 26;

        printf("%c%c", c1 + 'A', c2 + 'A');
    }

    printf("\n");

    return 0;
}
