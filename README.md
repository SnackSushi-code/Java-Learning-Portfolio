# Java Learning Portfolio

A collection of Java coursework and programming exercises from my ongoing studies in Computer Engineering. This repository shows how I have been learning core programming concepts through assignments, labs, and a larger semester project.

## About Me

I am a Computer Engineering student at Embry-Riddle Aeronautical University, expected to graduate in May 2029. This portfolio is a snapshot of my learning; the work includes a mix of my implementations, assignment scaffolding, and iterative coursework.

## Learning Objectives

- Java syntax, variables, control flow, and methods
- Classes, objects, constructors, and encapsulation
- Inheritance, polymorphism, and abstract class concepts
- Collections, including `ArrayList`
- File input and output
- Problem solving, debugging, and incremental implementation

## Featured Project: Streaming Service Load Balancer

The final project simulates routing different kinds of streaming-service requests among a configurable group of servers. I designed the project layout and personally implemented most of its Java code, building on the project requirements and any course-provided material.

The program creates servers with a fixed capacity and lets the user choose between sequential (round-robin style) and lowest-current-load routing. It generates login, metadata, and video-segment requests, checks whether the selected server can accept each request, processes or drops the request, reports current load, and writes routing outcomes and a final server summary to a text log. Processing also prints a simulated latency value; this is illustrative output rather than a measured performance benchmark.

The implementation uses a `RoutingPolicy` interface with `SequentialPolicy` and `LowestLoadPolicy` implementations. `LoadBalancer` applies the selected policy and coordinates capacity checks and logging, while `Server` tracks load and processed request types. `SimulationApp` provides the console menu and request generation.

## Coursework

| Area | Examples | Concepts represented |
| --- | --- | --- |
| Fundamentals | loops, prime-number exercises, exam-grade exercise, standard-error exercise | variables, branches, loops, methods, console input |
| Object-oriented programming | employee management, bookstore, product store, media inventory, shapes | classes, constructors, encapsulation, inheritance, polymorphism |
| Collections and file I/O | student rosters, sentence parsing, find-and-replace | collections, text processing, CSV/file input |
| Games and applications | race game and word-scramble game | collaborating classes, random selection, console interaction, reading a word list |
| Final project | streaming-service load balancer | interfaces, policy selection, object collaboration, request logging |

## Technologies

- Java source files and the Java standard library
- Object-oriented programming, collections, and file I/O
- Console applications

## Working with This Archive

These files come from coursework folders and are preserved in assignment-sized groups where their companion classes need to stay together. Some assignments began from provided prompts or starter code; this repository does not claim that every line was independently written. Assignment PDFs, proposal templates, generated `.class` files, and the student/employee data fixtures were left out to avoid publishing records whose synthetic status is unclear. The file-based roster/database examples need a compatible local data file to run. See [scope notes](docs/scope.md) for details.

## Future Learning

I plan to keep improving my Java design and testing habits, practice writing clearer APIs and documentation, and explore more advanced collections, error handling, and software architecture through future projects.

