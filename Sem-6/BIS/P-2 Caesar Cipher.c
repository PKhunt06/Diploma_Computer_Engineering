// P-2 Write a Program to implement Caesar Cipher for basic encryption and decryption.


#include <stdio.h>
#include <string.h>
#include <ctype.h>

int main()
{
    char text[100], encrypted[100], decrypted[100];
    int key, i;

    printf("Enter a message: ");
    fgets(text, sizeof(text), stdin);

    printf("Enter shift key: ");
    scanf("%d", &key);

    key = key % 26;

    // Encryption
    for(i = 0; text[i] != '\0'; i++)
    {
        if(isupper(text[i]))
        {
            encrypted[i] = (text[i] - 'A' + key) % 26 + 'A';
        }
        else if(islower(text[i]))
        {
            encrypted[i] = (text[i] - 'a' + key) % 26 + 'a';
        }
        else
        {
            encrypted[i] = text[i];
        }
    }
    encrypted[i] = '\0';

    // Decryption
    for(i = 0; encrypted[i] != '\0'; i++)
    {
        if(isupper(encrypted[i]))
        {
            decrypted[i] = (encrypted[i] - 'A' - key + 26) % 26 + 'A';
        }
        else if(islower(encrypted[i]))
        {
            decrypted[i] = (encrypted[i] - 'a' - key + 26) % 26 + 'a';
        }
        else
        {
            decrypted[i] = encrypted[i];
        }
    }
    decrypted[i] = '\0';

    printf("\nEncrypted Message: %s", encrypted);
    printf("Decrypted Message: %s", decrypted);

    return 0;
}
