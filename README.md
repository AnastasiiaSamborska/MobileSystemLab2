## Course name: Introduction to mobile system L1
#### Lab number: From 4-5 (SET 2)
#### Student name: Samborska Anastasiia
#### Student ID: 55936
#### Short description of the app: This application implements two classes: Lamp and Bulb. The Lamp controls light intensity and interacts with the Bulb, including handling bulb burnout.A test mechanism using Logcat verifies all required scenarios.
#### Describe the hardest technical issue you faced and how you solved it: The most difficult technical issue I faced was handling the correct behavior when the bulb burns out. Initially, the lamp state was inconsistent, and the last test case failed because the lamp could still appear to be on or shining after burnout. I analyzed the logic and identified that the issue was caused by incorrect state updates in the brighten() method. I fixed it by properly setting the lamp to off and resetting the intensity when the bulb burns out, without calling conflicting methods. After that, all test cases passed successfully.
#### Note: the screenshots in the screenshots folder.

### java classes: (app -> src -> main -> java -> com.example.lab2_3)
- Bulb
- Lamp
- MainActivity
