


Feature: Home Page Functionality

Background:
     Given User is on login page
     When User Enters data is Username and passowrd textfeild {Username: "Sairaj",Password:"Matsagar"}
     Then User Click on Login button
     
Scenario:  Check wheather MEN link is clickable or not
     Given User is on homepage
     When User Click on MEN link
     Then User Should navigate to Men Page

 
 Scenario:  Check wheather WOMEN link is clickable or not
     Given User is on homepage
     When User Click on WOMEN link
     Then User Should navigate to Women Page
    