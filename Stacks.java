public class Stacks {
    char stk[];
    int top=-1;
    int size;
    Stacks(int size){
       this.size=size;
       stk=new char[size];
    }
    
    void push(char data){
        if(isFull()){
            System.out.println("stack overflow");
        }
        else{
            //top++;
            stk[++top]=data;
        }
    }
    
    char pop(){
       if(isEmpty()){
           System.out.println("stack underflow");
           return 'f';
       } 
       return stk[top--];
    }
    
    char peek(){
       if(isEmpty()){
           System.out.println("stack undeflow");
           return 'f';
       }
       return stk[top];
    }
    
    boolean isEmpty(){
     return top==-1;
    }
    
    boolean isFull(){
    return top==size-1;
    }
    
//    public static void main(String[] args) {
//        Stacks s=new Stacks(5);
////        s.push(10);
////        s.push(20);
////        s.push(30);
////        System.out.println(s.pop());
////        System.out.println(s.pop());
//    }
//    
}