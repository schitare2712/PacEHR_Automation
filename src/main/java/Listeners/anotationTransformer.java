package Listeners;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;


public class anotationTransformer implements IAnnotationTransformer {
    //create method to apply retry function on every failed test without adding tag on the test level
    @Override
    public void transform(ITestAnnotation annotation, Class testClass,
                         Constructor testConstructor, Method testMethod) {
        annotation.setRetryAnalyzer(retryAnalyzer.class);   // applies to every test
    }
}



