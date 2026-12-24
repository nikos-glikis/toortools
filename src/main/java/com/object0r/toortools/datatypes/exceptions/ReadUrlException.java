package com.object0r.toortools.datatypes.exceptions;

public class ReadUrlException extends Exception
{
    public ReadUrlException(String message)
    {
        super(maskCredentials(message));
    }

    // HttpURLConnection puts the full url in its messages, and these messages end up in logs and alerts.
    private static String maskCredentials(String message)
    {
        return message == null ? null : message.replaceAll("(?i)([?&](?:access_token|token|key|api_key|apikey|secret|password)=)[^&\\s]*", "$1***");
    }

    private Exception primaryException;

    public String errorOutput;


    // The raw exception, its message can contain credentials from the url. Do not print it.
    public Exception getPrimaryException()
    {
        return primaryException;
    }

    public void setPrimaryException(Exception primaryException)
    {
        this.primaryException = primaryException;
    }

    public String getErrorOutput()
    {
        return errorOutput;
    }

    public void setErrorOutput(String errorOutput)
    {
        this.errorOutput = errorOutput;
    }
}
