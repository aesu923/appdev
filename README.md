Lab Activity 0: Discussion -
Upon installing Android Studio, I simply followed the steps
given in the instructions. The issues I encountered involved
setting up the main activity and the device manager.
Specifically, my SDK was not running, and I couldn't even
open the device manager because my system's RAM was
insufficient for the requirements. After searching for a fix,
it turned out that I had installed the wrong version of
Android, I had installed the Cinnabon version.
I immediately changed it to Nougat, and after that, the main
activity was able to run. I didn't encounter any further
issues. Since everything was working smoothly, I tried
connecting my physical phone by enabling Developer Options
and USB debugging. I successfully connected it, and I am now
able to mirror my phone's screen directly in Android Studio.

Lab Activity 1 Discussion:
Within this activity, code snippets were already given, but 
there were errors at first in terms of ActivityMainBinding, 
which led me to check how to fix it, and it turns out that 
the view binding feature should be declared as true.
To follow the enhancement instructions, the program should have a header and also a button
to clear all the activity that displays on the screen. So I 
first edited the XML file and tried to add a button without 
connecting it to MainActivity.java. When the button was 
visible, I tried running it on my physical phone, and it 
displayed the button, but it didn't do anything at all even 
when I clicked it. That is why it had to be called out in 
MainActivity.java and connected to an event listener to set 
the text to blank, and the effect would clear all the logs 
on the screen. After that, I added the header by adding a 
new block of code for TextView and connecting it to display 
the app ID and set the text that will display the header. 
After fixing all of these errors, I tried running it on my 
physical device again and tried doing the screen rotation, 
pressing the home screen, and logging in the heartbeat
check. After that, I checked on Logcat if it was also visible,
and yes, it also showed the logs. The difference between 
rotating and pressing the home screen is that when rotating,
it displays onPause, onStop, onCreate, onStart, and onResume,
while when pressing the home screen, it doesn’t display 
onCreate.