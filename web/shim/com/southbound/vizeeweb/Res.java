package com.southbound.vizeeweb;
import org.teavm.jso.*;
public class Res { @JSBody(params="i",script="return VZ.name(i);") public static native String name(int i); }
