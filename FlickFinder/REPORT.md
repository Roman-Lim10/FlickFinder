# COM1008 - Software Engineering


[Lines in square brackets are placeholders or instructions; you should replace them with the appropriate information. Please ensure no placeholder text is left in the final version (including this line, and the Lines below).]

[As this is a markdown file, you should edit it in a IDE or text editor that supports markdown - don't use Microsoft Word or other word processors. For more information on markdown, see: https://www.markdownguide.org/]

[** Before you submit, preview the rendered version of the file to ensure it is formatted correctly. Gitlab will render the markdown file as HTML, so please check the output is correct. Also, you can use an IDE or text editor that supports markdown to preview the file (e.g., VSCode). ** ] 

# Assignment 1 - Report

**Student Name: [Roman Limbu]**

**Student ID: [6901460]**

## 1.1 Proto Personas

### Persona 1

 **[Ben Davies, Data analyst]**

[Ben, age 26 is a data analyst in London for a large Finance company where he collects, cleans and analyses data to make informed decisions for the company. Originally from Dover a coastal town in the south east of England, where his father is a consultant at a GP and his mother worked as a nurse. Ben studied Mathematics at the University of Sheffield, and discovered a passion for coding during his university years, eventually leading him into the field of data analytics at his current job.
Ben is also a big movie fan and he always watches in his spare time if he is not working, He is a big fan of Ryan Reynolds and tries to watch all his movies. He became a Ryan fan after watching countless movies and fell in love with Ryan's acting and performances but he is not sure where to find all the movies where Ryan Reynolds stars in and wants a simple application to help him do this task. Since he works as a data analyst he is proficient with digital technology, so he believes the flick finder application will help him to track any Ryan Reynolds movies he might have missed and find any of his new movies.]

### Persona 2

** [Christian Pulusic, Professor ]**

[Christian, age 45 is a professor at the university of Portsmouth, where he teaches engineering and AI modules to students. He has a degree in mechanical engineering from the university college London and he completed a PHD in the university of Portsmouth for AI and machine learning as he was interested in the topic and has always been fascinated by AI. He is originally from Bristol, where his father owned a restaurant, and his mother was a care assistant but is now retired. 
Christian is now looking into becoming a script writer as a new career opportunity inspired by his love for story telling and cinema. He wants research movies but he is initially overwhelmed by the amount of movies and wants a simple way to find specific movies he wants to watch and analyse, and the actors and directors involved in making good movies. Before he was a professor he worked as a software engineer for several years, so he has a strong technical background and he is interested in the flick finder application to use it to research movies, directors, and story styles that can help him build his knowledge for script writing.]

## 1.2 Scenario

** [Professor to script writer]**

[Christian is a 45 year old professor at the university of Portsmouth, where he teaches engineering and artificial intelligence to undergraduate students. Outside of academic work, Christian is an avid movie enthusiast with a big dream of becoming a screen writer for adventure movies. As a child he loved adventure movies like Indiana Jones and Jurassic park, which inspired him to explore story telling. Now he wants to pursue a career as a screen writer and has enrolled in an online script writing course that focuses on analysing directors film style and structures.
As a part of the course, Christian is tasked with studying the styles of several acclaimed film makers. To help him do this task, he uses the FlickFinder application, where he can search for a specific director and the application can return a list of movies they have directed in the past. He like the efficiency of this feature, as this saves him a lot of time as without it he would have to manually search for all the movies of from the director and make sure the director was involved. In particular he is impressed with the ID-based navigation, which allows him to quickly access a director's work and plan how he can watch all the directors best work.
However, another task in his course challenges him to explore the unsuccessful parts of the industry like poorly rated film, and to critically evaluate them in a written assignment, this is to sharpen his analytical skills by helping him identify common flaws in story telling and character development and what could have been done differently to make the movie more successful. Christian again turn to the flick finder application hoping that it can return a list of the lowest rated movies for a given year, however he finds the application can only retrieve a list of the highest rated films for a given year and other filtering options are not available.
Christian thinks the application has missed an opportunity from his experience. From a users perspective, a valuable improvement would be being able to sort movies for a given year by the lowest rating or by fewest votes, and perhaps even a toggle to switch between ascending and descending order. This would allow aspiring film makers like Christian, critics, or just curious viewers to intentionally find niche or under performing films for different years.
Ultimately, Christian likes FlickFinder for its speed and simplicity, but he also sees its potential to grow into a more in-depth application for both casual movie lovers and those with deeper interest in film.]

## 1.3 User Stories

### User Story 1

** [Ryan Fan]**

[As a fan of Ryan Reynolds I want to view a list of Ryan Reynolds movies so I can watch all his movies]

### User Story 2

** [Causal watcher]**

[As a casual movie watcher I need a list of all the best reviewed movies so that I don't waste my time watching bad movies]

### User Story 3

** [Researcher ]**

[As a researcher I need a list of all the actors and directors in a movie so I can research all the people and their other movies]

### User Story 4

** [Actor]**

[As a Actor I want a list of my colleagues for all the movies we collaborated in together.]

### User Story 5

** [Director]**

[As a Director I need to find actors by their ID so I can see what actors are best for a movie]

### User Story 6

** movie reviewer]**

[As a movie reviewer I need a list of all the best movies in a certain year to review them]

## 2 Critical Analysis and Reflection

### 2.1 Reflection

[This project provided me a valuable opportunity to develop a full stack application by integrating a back-end REST API with a user interface. After completing this project, several aspects went well in my opinion. I successfully implemented everything that was required in the specification such as a list of all movies and people from the IMDB database of all movies and people (actors, directors and people involved in the movie) with limits to change the length of the list and default limit of 50 to avoid overwhelming the user, retrieving movies and stars by their specific ID form the database, and displaying a list of movies from a specific year ordered by rating in descending order with optional vote and limit filtering. In addition, I successfully implemented features that allow users to retrieve all-stars featured in a given movie using its ID, and all movies a specific person has appeared in using their ID. These dynamic functionalities made the flick finder application more informative and interactive, and I ensured that proper status codes like 404 and 500 were returned when appropriate. Implementing exception handling and writing unit tests for all the classes helped me ensure that the application behaved correctly under different scenarios.
However, one of the main areas for improvement is the user interface. The current design is quite boring and basic. Adding styling, colours, and a more unique layout would significantly improve user experience. Improving the presentation of all the lists could also make the application feel more user-friendly and encourage more users onto the application.]


### 2.2 Professional Aspects

[ In terms of professional programming aspects, I wrote clean, consistent and self-explanatory code, another aspect is the readability and I have tried to achieve this by having a consistent format across my code, I tried to keep my code maintainable by formatting my code the best I could as well to have smoother evolution in the future by making it easier to maintain and update, including these features increases professionalism in my code and makes it easier to test and debug throughout development. I also implemented unit tests for all my classes and methods using mocks to verify correct behaviour from my classes.
Another important aspect of professional software development is the awareness of ethical and legal responsibilities like the data protection act. I didn't consider the Act as this project did not involve me collecting or handling users data but if i did so in a future project it would be very important to keep the act in mind and I would take additional steps to ensure I fully comply with the data protection act like collect data fairly, store it securely, and use it for a specific and relevant reason and not hold the data for more than necessary.]


## 3. References

[Surrey.ac.uk. (2024). Redirecting. [online] Available at: https://surreylearn.surrey.ac.uk/content/enforced/267649-COM1028_2024-5_SEMR2_2/week_3/lab/lecture.pdf?isCourseFile=true&ou=267649 [Accessed 8 May 2025].
Surrey.ac.uk. (2024). Redirecting. [online] Available at: https://surreylearn.surrey.ac.uk/content/enforced/267649-COM1028_2024-5_SEMR2_2/week_3/lab/lecture.pdf?isCourseFile=true&ou=267649 [Accessed 8 May 2025].]
