const readline = require('readline');
const rl = readline.createInterface({ input: process.stdin, output: process.stdout });

let nombres = new Set();

console.log("Ingrese nombres (Enter en blanco para finalizar):");

rl.on('line', (input) => {
    const nombre = input.trim();
    if (nombre === "") {
        console.log("Lista final:", [...nombres].sort());
        rl.close();
    } else if (nombres.has(nombre)) {
        console.log("Repetido. Intente otro.");
    } else {
        nombres.add(nombre);
    }
});