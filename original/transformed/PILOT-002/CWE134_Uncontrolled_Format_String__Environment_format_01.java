/* TEMPLATE GENERATED TESTCASE FILE
Filename: CWE134_Uncontrolled_Format_String__Environment_format_01.java
Label Definition File: CWE134_Uncontrolled_Format_String.label.xml
Template File: sources-sinks-01.tmpl.java
*/
/*
* @description
* CWE: 134 Uncontrolled Format String
* BadSource: Environment Read inputValue from an environment variable
* GoodSource: A hardcoded string
* Sinks: format
*    GoodSink: dynamic formatted stdout with string defined
*    BadSink : dynamic formatted stdout without validation
* Flow Variant: 01 Baseline
*
* */

package testcases.CWE134_Uncontrolled_Format_String.s01;
import testcasesupport.*;

public class CWE134_Uncontrolled_Format_String__Environment_format_01 extends AbstractTestCase
{
    public void bad() throws Throwable
    {
        String inputValue;

        /* get environment variable ADD */
        /* POTENTIAL FLAW: Read inputValue from an environment variable */
        inputValue = System.getenv("ADD");

        if (inputValue != null)
        {
            /* POTENTIAL FLAW: uncontrolled string formatting */
            System.out.format(inputValue);
        }

    }

    public void good() throws Throwable
    {
        goodG2B();
        goodB2G();
    }

    /* goodG2B() - use goodsource and badsink */
    private void goodG2B() throws Throwable
    {
        String inputValue;

        /* FIX: Use a hardcoded string */
        inputValue = "foo";

        if (inputValue != null)
        {
            /* POTENTIAL FLAW: uncontrolled string formatting */
            System.out.format(inputValue);
        }

    }

    /* goodB2G() - use badsource and goodsink */
    private void goodB2G() throws Throwable
    {
        String inputValue;

        /* get environment variable ADD */
        /* POTENTIAL FLAW: Read inputValue from an environment variable */
        inputValue = System.getenv("ADD");

        if (inputValue != null)
        {
            /* FIX: explicitly defined string formatting */
            System.out.format("%s%n", inputValue);
        }

    }

    /* Below is the main(). It is only used when building this testcase on
     * its own for testing or for building a binary to use in testing binary
     * analysis tools. It is not used when compiling all the testcases as one
     * application, which is how source code analysis tools are tested.
     */
    public static void main(String[] args) throws ClassNotFoundException,
           InstantiationException, IllegalAccessException
    {
        mainFromParent(args);
    }
}

