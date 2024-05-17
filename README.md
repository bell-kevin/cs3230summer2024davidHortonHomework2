<a name="readme-top"></a>

# Slightly Smarter Chatbot

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework2/blob/main/Screenshot%20from%202024-05-15%2001-07-47.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework2/blob/main/Screenshot%20from%202024-05-16%2019-35-37.png)

CS 3230 Assignment #2

Goal: make your chatbot smarter

Instructions:

● Do “git checkout -b assignment2” from the branch that has your work for assignment #1.

● Write some code:

○ Building off of last week, we’re gonna make your chatbot seem smarter

○ For each question, have a list holding more than one possible response

○ When I ask a question it should select an answer from the correct list randomly

■ It’s up to you how many responses you want for each question. There just need
to be multiple for each question.

○ Have a set that keeps track of which questions were asked

○ Have a map that keeps track of how often each answer was given

○ When the user ends the loop, print out the contents of the set and the map as a way to
say “this is what happened”.

○ If a question was asked multiple times, it should only still only show up once in the output
of questions that were asked

● Double check that the project compiles and everything works

● Stage your changes: git add .

● Commit your changes: git commit -m “write a good commit message here”

● Push your commit: git push -u origin assignment2

● Run the generateAssignmentFile gradle task

● Upload the submitToCanvas.asn file to Canvas

Here’s the rubric for how the 30 total points are divvied up:

Points Item

15 The project compiles

3 Each question has multiple possible responses

2 Randomization is used in selecting the question response

5 A map is used to track how often each answer was given and the contents
of that map are output when the user ends the program

5 A set is used to keep track of which questions were asked and the contents
of that set are output when the user ends the program

------------------------------------------------------------------------------------
== We're Using GitHub Under Protest ==

This project is currently hosted on GitHub.  This is not ideal; GitHub is a
proprietary, trade-secret system that is not Free and Open Souce Software
(FOSS).  We are deeply concerned about using a proprietary system like GitHub
to develop our FOSS project. I have a [website](https://bellKevin.me) where the
project contributors are actively discussing how we can move away from GitHub
in the long term.  We urge you to read about the [Give up GitHub](https://GiveUpGitHub.org) campaign 
from [the Software Freedom Conservancy](https://sfconservancy.org) to understand some of the reasons why GitHub is not 
a good place to host FOSS projects.

If you are a contributor who personally has already quit using GitHub, please
email me at **bellKevin@pm.me** for how to send us contributions without
using GitHub directly.

Any use of this project's code by GitHub Copilot, past or present, is done
without our permission.  We do not consent to GitHub's use of this project's
code in Copilot.

![Logo of the GiveUpGitHub campaign](https://sfconservancy.org/img/GiveUpGitHub.png)

<p align="right">(<a href="#readme-top">back to top</a>)</p>
