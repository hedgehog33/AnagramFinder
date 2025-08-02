# Java Project

The project is written in Java and has a standard folder structure.
You can open or import it into your favourite IDE

## Steps to run

1. Open the project
2. Run the project
3. You will see the output in the terminal. At the end you will also see the speed
with which the file was imported and processed. Also the memory used by the machine
where you run the program

### Document design decisions

I chose the simplest way to import and process data. Loading everything at once into memory. 
For files under 10 millions this method is enough

For example, time and memory used for:
- file with 7 words
  Import time: 0.0066123 s
  Data process time: 0.001829 s
  Memory used: 0.52 MB

- file with 466 000 words
  Import time: 0.1321382 s
  Data process time: 1.2179648 s
  Memory used: 158.42 MB

- file with 10 mil words (created by merging multiple copies of the above file)
  Import time: 1.2297853 s
  Data process time: 6.4612994 s
  Memory used: 1100.52 MB

No external libraries were used.

#### Scalability Considerations

This solution can handle 10 million words. This solution will not handle 100 billion words because of 
memory limitations. To handle such a big number, I'd upgrade the algorithm to:
- import and process data in small batches
- store results in a database

