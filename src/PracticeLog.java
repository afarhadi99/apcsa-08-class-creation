/* FRQ 2 practice: Class Design (7 points)

A student tracks practice sessions toward a goal. Write the complete
class PracticeLog, including the constructor and any instance variables
you need. Your implementation must meet all specifications and conform
to the example below.

- The constructor PracticeLog(int goalMinutes) creates a log with the
  given goal, in minutes, and no sessions recorded.
- The method void logSession(int minutes) records one practice session
  of the given length. A session of 0 or fewer minutes is ignored and
  is not counted.
- The method double getAverage() returns the average length of the
  counted sessions, or 0.0 if no session has been counted.
- The method boolean metGoal() returns true if the total minutes of the
  counted sessions is at least the goal, and false otherwise.

Example:
PracticeLog log = new PracticeLog(60);
log.logSession(20);    // counted
log.logSession(0);     // ignored
log.logSession(30);    // counted
log.getAverage()       // returns 25.0
log.metGoal()          // returns false, because 50 < 60

Scoring guide (7 points)
1  Class header and private instance variables (no public fields)
1  Constructor stores the goal and starts with no sessions
2  logSession: ignores 0 or fewer minutes (1); adds the minutes and
   counts the session (1)
2  getAverage: returns 0.0 when nothing was counted (1); divides so
   the result is a double (1)
1  metGoal: compares the total to the goal and returns a boolean
*/

public class PracticeLog {
    // write the complete class here
}
