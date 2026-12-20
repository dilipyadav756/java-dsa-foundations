package generics;

public class GENERICBOXCLASS <T> {
  private T t ;
  public void set(T t){
      this.t = t;
  }
  public T get(){
      return t;
  }

}
//What is T?
//Yahan T ek type parameter hai.
//Iska matlab hai ki hum object banate waqt decide karenge ki T ki jagah kaunsa data type use hoga.
// Object = datatype ha and t variable name ha
//