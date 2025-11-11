Feature: Search and place the order for the product

Scenario:Search experience for the product search in both the home page and offer page

Given User is on Greenkart Landing page
When User Searched with the shortname "Tom" and extract actual name of product
Then user search for the "Tom" shortname in offers page
And Validate product name in offers page matches with landing page