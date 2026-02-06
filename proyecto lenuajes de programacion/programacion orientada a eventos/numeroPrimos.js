const EventEmitter = require('events');
const emitter = new EventEmitter();

emitter.on('findPrimes', (n) => {
    let results = [];
    let num = 2;
    const esPrimo = (x) => {
        for(let i = 2; i <= Math.sqrt(x); i++) if(x % i === 0) return false;
        return x > 1;
    };

    while(results.length < n) {
        if(esPrimo(num)) results.push(num);
        num++;
    }
    emitter.emit('done', results);
});

emitter.on('done', (res) => console.log("Primos encontrados:", res));

emitter.emit('findPrimes', 5);