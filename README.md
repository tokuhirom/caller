caller
======

> [!WARNING]
> **This repository is archived and no longer maintained.**
>
> The private API this library relies on (`Throwable.getStackTraceElement`) was removed in Java 9,
> so on any modern JDK it only falls back to the slow `new Throwable().getStackTrace()`.
> Use the standard [`java.lang.StackWalker`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/StackWalker.html) (Java 9+) instead:
>
> ```java
> // The caller of the current method (equivalent to Caller.caller(1))
> StackWalker.StackFrame frame = StackWalker.getInstance()
>         .walk(s -> s.skip(1).findFirst())
>         .orElseThrow(IllegalStateException::new);
> frame.getClassName();
> frame.getMethodName();
>
> // Only the calling class
> Class<?> callerClass = StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE).getCallerClass();
> ```

Get the caller information really fast!

```
Score:

normal:  1 wallclock secs ( 1.03 usr +  0.01 sys =  1.04 CPU) @ 20189.94/s (n=21049)
Reflection:  1 wallclock secs ( 1.10 usr +  0.01 sys =  1.11 CPU) @ 169244.37/s (n=187681)

Comparison chart:

                  Rate  normal  Reflection
      normal   20190/s      --        -88%
  Reflection  169244/s    738%          --
Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 3.806 sec
```


## Motivation

`(new Throwable()).getStackTrace()` aggregates all stack information. It makes slow if your code
makes deep calling stack.

But, there is a private API for getting specific stack. It's faster than normal approach.
This library wraps the private API calling. And if it's unavailable, this library fallback to
normal approach.

## SYNOPSIS

		System.out.println(Caller.caller(0).getClassName());

## How it works?

This library calls private API in JDK. If it's unavailable, Caller class fallbacks to normal `new Throwable().getStackTrace()`.

The private API (`Throwable.getStackTraceElement`) only exists up to Java 8. On Java 9 and later this library always uses the fallback, so use `java.lang.StackWalker` there instead.
