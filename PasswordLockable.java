/*******************************************************************************
 *  PasswordLockable.java
 *
 *  Claire Jane T00783917
 *  COMP 1231 Assignment 2
 *  This interface defines methods for password-based locking and unlocking of records.
 *  Date: June 26, 2025
 ******************************************************************************/
//Defines an interface with methods intended to be overwritten
public interface PasswordLockable {
   abstract void lock(String password);
   abstract void unlock(String password);
   abstract boolean isLocked();
   abstract void setPassword(String password);

}
