// P-5 Write a Program to implement the Rail Fence Technique for encryption.


#include <stdio.h>
#include <string.h>

int main()
{
    char text[100];
    char rail[10][100];
    int i, j, k = 0;
    int len, key;
    int row = 0, direction = 1;

    printf("Enter plaintext: ");
    scanf("%99s", text);

    printf("Enter number of rails: ");
    scanf("%d", &key);

    len = strlen(text);

    if(key < 2 || key > 10 || key > len)
    {
        printf("Invalid number of rails!");
        return 0;
    }

    // Initialize rail matrix
    for(i = 0; i < key; i++)
    {
        for(j = 0; j < len; j++)
        {
            rail[i][j] = '\0';
        }
    }

    // Arrange characters in zigzag pattern
    for(i = 0; i < len; i++)
    {
        rail[row][i] = text[i];

        if(row == 0)
            direction = 1;
        else if(row == key - 1)
            direction = -1;

        row += direction;
    }

    // Read characters row by row
    printf("\nEncrypted Message: ");

    for(i = 0; i < key; i++)
    {
        for(j = 0; j < len; j++)
        {
            if(rail[i][j] != '\0')
            {
                printf("%c", rail[i][j]);
            }
        }
    }

    printf("\n");

    return 0;
}
