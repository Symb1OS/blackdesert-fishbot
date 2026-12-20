module bdofishbot.gui {

    requires java.desktop;
    requires java.logging;
    requires java.sql;
    requires static lombok;
    requires org.slf4j;
    requires org.apache.logging.log4j;
    requires org.apache.logging.log4j.core;
    requires jnativehook;
    requires com.fazecast.jSerialComm;
    requires java.gui.forms.rt;
    requires spring.websocket;
    requires spring.messaging;

    requires bdofishbot.utils;
    requires bdofishbot.bot;


}