--About The Project--
This project is a first time use of iframes, JSOUP and Thmymleaf

This project is not a first time use of springboot but it is a first time use without tutorial

It uses iframes instead of rendering html for this game to get used to iframe usage for future iframe use

--How To Play--
Traverse from one wikipedia link to the other (first to target)

Do so by navigating through links on the page (by typing any blue link text on current)

Do it in as few page changes as possible

--Features--
The game allows for starting with a chosen start and end link with the inputs or a random start

The game uses href text to generate the links, so to go to a next destination the user must type any blue text to go to its corresponding link. The text is case sensitive.

The game counts the amount of attempts it has taken the user to reach their goal

The previous button allows for one previous jump back, if used twice consecutively nothing happens

The game will not update the page if the user inputs faulty links for starting with their own links from wikipedia

--Known Faults--
The game, since using iframes allows users to click links and navigate in the iframes, this will make the game break as the iframe will not match its suppposed link

--Running the Game--
Must have Java 17+ and Maven to run the game
git clone the repo
Can be run with ./mvnw spring-boot:run in terminal then opened through localhost:8080
