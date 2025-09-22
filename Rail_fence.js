const readline = require('readline');

// --- Rail Fence Cipher Encryption ---
function encryptRailFence(text, key) {
    let rail = new Array(key).fill().map(() => new Array(text.length).fill('\n'));

    let dirDown = false;
    let row = 0, col = 0;

    for (let i = 0; i < text.length; i++) {
        if (row === 0 || row === key - 1) dirDown = !dirDown;

        rail[row][col++] = text[i];
        row += dirDown ? 1 : -1;
    }

    let result = '';
    for (let i = 0; i < key; i++) {
        for (let j = 0; j < text.length; j++) {
            if (rail[i][j] !== '\n') {
                result += rail[i][j];
            }
        }
    }
    return result;
}

// --- Rail Fence Cipher Decryption ---
function decryptRailFence(cipher, key) {
    let rail = new Array(key).fill().map(() => new Array(cipher.length).fill('\n'));

    let dirDown;
    let row = 0, col = 0;

    for (let i = 0; i < cipher.length; i++) {
        if (row === 0) dirDown = true;
        if (row === key - 1) dirDown = false;

        rail[row][col++] = '*';
        row += dirDown ? 1 : -1;
    }

    let index = 0;
    for (let i = 0; i < key; i++) {
        for (let j = 0; j < cipher.length; j++) {
            if (rail[i][j] === '*' && index < cipher.length) {
                rail[i][j] = cipher[index++];
            }
        }
    }

    let result = '';
    row = 0;
    col = 0;
    for (let i = 0; i < cipher.length; i++) {
        if (row === 0) dirDown = true;
        if (row === key - 1) dirDown = false;

        if (rail[row][col] !== '\n') {
            result += rail[row][col++];
        }

        row += dirDown ? 1 : -1;
    }

    return result;
}

// --- Terminal Input ---
const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

rl.question("Enter 'e' for encryption or 'd' for decryption: ", (mode) => {
    rl.question("Enter the text: ", (text) => {
        rl.question("Enter the key (number of rails): ", (keyStr) => {
            const key = parseInt(keyStr);

            if (mode.toLowerCase() === 'e') {
                const encrypted = encryptRailFence(text, key);
                console.log("Encrypted Text:", encrypted);
            } else if (mode.toLowerCase() === 'd') {
                const decrypted = decryptRailFence(text, key);
                console.log("Decrypted Text:", decrypted);
            } else {
                console.log("Invalid mode. Use 'e' for encryption or 'd' for decryption.");
            }

            rl.close();
        });
    });
});
