package calculator.newcalculator;

import calculator.Calculator;
import calculator.CalculatorFactory;
import calculator.StreamCalculator;
import ss.calculator.CalculatorServer;

import java.io.Reader;
import java.io.Writer;

public class CalculatorFactoryNew implements CalculatorFactory {



    private Runnable runnable;

    @Override
    public Calculator makeCalculator() {
        return new CalculatorNew();
    }

    @Override
    public StreamCalculator makeStreamCalculator() {

        return new StreamCalculatorNew();
    }

    @Override
    public Runnable makeRunnableStreamCalculator(Reader reader, Writer writer) {
        return this.runnable;
    }

    @Override
    public CalculatorServer makeCalculatorServer() {
        return null;
    }

    @Override
    public void CalculatorNew() {

    }
}
