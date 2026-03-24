// Student Registration Checker in JavaScript (Node.js)

const readline = require('readline');

const rl = readline.createInterface({
  input: process.stdin,
  output: process.stdout
});

rl.question('Enter student name: ', (name) => {
  rl.question('Enter number of registered units: ', (unitStr) => {
    const units = parseInt(unitStr);
    if (isNaN(units)) {
      console.log('Invalid input. Please enter a number.');
      rl.close();
      process.exit(1);
    }

    const status = units > 7 ? 'Overload - Approval Required' : 'Registration Accepted';

    console.log('\n--- Final Summary ---');
    console.log(`Student Name: ${name}`);
    console.log(`Registered Units: ${units}`);
    console.log(`Registration Status: ${status}`);

    rl.close();
  });
});
