package calculator.newcalculator;

import calculator.Calculator;
import calculator.DivideByZeroException;
import calculator.StackEmptyException;

import java.util.EmptyStackException;
import java.util.Stack;

public class CalculatorNew implements Calculator {
    Stack<Double> stk = new Stack<Double>();
    @Override
    public void push(double value) {
        stk.push(value) ;

    }

    @Override
    public double pop() throws EmptyStackException {

        return stk.pop();

    }



    @Override
    public void add() throws EmptyStackException {
        double str1 = stk.pop();
        double str2 = stk.pop();
        double temp = str2 + str1;
        stk.push(temp);

    }

    @Override
    public void sub() throws EmptyStackException {
        double str1 = stk.pop();
        double str2 = stk.pop();
        double temp = str2 - str1;
        stk.push(temp);

    }

    @Override
    public void mult() throws EmptyStackException {
        double str1 = stk.pop();
        double str2 = stk.pop();
        double temp = str2 * str1;
        stk.push(temp);

    }

    @Override
    public void div() throws DivideByZeroException, EmptyStackException {
        double str1 = stk.pop();
        double str2 = stk.pop();
        if(str1==0){
            throw new DivideByZeroException(stk.push(Double.NaN));

        }
        else {
            double temp = str2 / str1;
            stk.push(temp);
        }

    }

    @Override
    public void dup() throws StackEmptyException {
        double str1= stk.peek();
        stk.push(str1);

    }

    @Override
    public void mod() throws StackEmptyException, DivideByZeroException {
        double str1 = stk.pop();
        double str2 = stk.pop();
        if(str1==0){
            throw new DivideByZeroException(stk.push(Double.NaN));

        }
        else {
            double temp = str2 % str1;
            stk.push(temp);
        }
    }
}
