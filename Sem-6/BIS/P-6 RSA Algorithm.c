// P-6 Write a Program to implement RSA algorithm for asymmetric key encryption.


#include <stdio.h>

// Function to calculate GCD
int gcd(int a, int b)
{
    int temp;

    while(b != 0)
    {
        temp = b;
        b = a % b;
        a = temp;
    }

    return a;
}

// Function to calculate modular power
long long power(int base, int exp, int mod)
{
    long long result = 1;

    while(exp > 0)
    {
        result = (result * base) % mod;
        exp--;
    }

    return result;
}

int main()
{
    int p, q, n, phi;
    int e, d;
    int message;
    long long encrypted, decrypted;

    printf("Enter first prime number: ");
    scanf("%d", &p);

    printf("Enter second prime number: ");
    scanf("%d", &q);

    // Calculate n and Euler's totient
    n = p * q;
    phi = (p - 1) * (q - 1);

    // Select public exponent
    e = 2;

    while(e < phi)
    {
        if(gcd(e, phi) == 1)
            break;

        e++;
    }

    // Calculate private exponent
    d = 1;

    while((d * e) % phi != 1)
    {
        d++;
    }

    printf("\nPublic Key: (%d, %d)", e, n);
    printf("\nPrivate Key: (%d, %d)", d, n);

    printf("\n\nEnter message (0 to %d): ", n - 1);
    scanf("%d", &message);

    if(message < 0 || message >= n)
    {
        printf("Invalid message!");
        return 0;
    }

    // Encryption
    encrypted = power(message, e, n);

    // Decryption
    decrypted = power(encrypted, d, n);

    printf("\nEncrypted Message: %lld", encrypted);
    printf("\nDecrypted Message: %lld\n", decrypted);

    return 0;
}
