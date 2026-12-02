package Futures;

import java.util.concurrent.Callable;

public class FutureTask implements Callable {
@Override
    public String call()
{
    return "Hello";
}
}
