/**
 * The module of the entire bot system.
 */
module bot.ninetail {
    requires java.base;
    requires java.net.http;
    requires java.scripting;
    requires transitive java.sql;

    requires jakarta.annotation;
    requires transitive jakarta.json;

    requires kotlin.stdlib;

    requires static lombok;

    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.annotation;
    requires com.zaxxer.hikari;
    // requires lavaplayer;
    requires transitive net.dv8tion.jda;
    requires org.mockito;
    requires org.postgresql.jdbc;
    requires org.slf4j;
    

}
