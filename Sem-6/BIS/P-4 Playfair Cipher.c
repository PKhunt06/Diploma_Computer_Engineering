// P-4 Write a Program to implement the Play-Fair Cipher Technique for encryption.


#include <stdio.h>
#include <string.h>
#include <ctype.h>

char matrix[5][5];

// Generate 5x5 key matrix
void generateMatrix(char key[])
{
    int used[26] = {0};
    int i, j, k = 0;
    char ch;

    used['J' - 'A'] = 1;

    for(i = 0; i < strlen(key); i++)
    {
        ch = toupper(key[i]);

        if(ch >= 'A' && ch <= 'Z')
        {
            if(ch == 'J')
                ch = 'I';

            if(!used[ch - 'A'])
            {
                matrix[k / 5][k % 5] = ch;
                used[ch - 'A'] = 1;
                k++;
            }
        }
    }

    for(ch = 'A'; ch <= 'Z'; ch++)
    {
        if(!used[ch - 'A'])
        {
            matrix[k / 5][k % 5] = ch;
            k++;
        }
    }
}

// Find position of character
void findPosition(char ch, int *row, int *col)
{
    int i, j;

    if(ch == 'J')
        ch = 'I';

    for(i = 0; i < 5; i++)
    {
        for(j = 0; j < 5; j++)
        {
            if(matrix[i][j] == ch)
            {
                *row = i;
                *col = j;
                return;
            }
        }
    }
}

// Encrypt plaintext
void encrypt(char text[])
{
    int i, r1, c1, r2, c2;

    for(i = 0; text[i] != '\0'; i += 2)
    {
        findPosition(text[i], &r1, &c1);
        findPosition(text[i + 1], &r2, &c2);

        if(r1 == r2)
        {
            printf("%c%c",
                   matrix[r1][(c1 + 1) % 5],
                   matrix[r2][(c2 + 1) % 5]);
        }
        else if(c1 == c2)
        {
            printf("%c%c",
                   matrix[(r1 + 1) % 5][c1],
                   matrix[(r2 + 1) % 5][c2]);
        }
        else
        {
            printf("%c%c",
                   matrix[r1][c2],
                   matrix[r2][c1]);
        }
    }
}

int main()
{
    char key[100], text[100];
    int i, j, k = 0;
    char temp[100];

    printf("Enter key: ");
    scanf("%99s", key);

    printf("Enter plaintext: ");
    scanf("%99s", text);

    // Remove spaces and convert to uppercase
    for(i = 0; text[i] != '\0'; i++)
    {
        if(isalpha(text[i]))
            temp[k++] = toupper(text[i]);
    }
    temp[k] = '\0';

    // Replace J with I
    for(i = 0; temp[i] != '\0'; i++)
    {
        if(temp[i] == 'J')
            temp[i] = 'I';
    }

    // Prepare letter pairs
    k = 0;
    for(i = 0; temp[i] != '\0'; i++)
    {
        text[k++] = temp[i];

        if(temp[i] == temp[i + 1])
            text[k++] = 'X';
    }

    if(k % 2 != 0)
        text[k++] = 'X';

    text[k] = '\0';

    generateMatrix(key);

    printf("\nEncrypted Message: ");
    encrypt(text);

    printf("\n");

    return 0;
}
