package com.studentmanagement.config;


import com.studentmanagement.model.Address;
import com.studentmanagement.model.Course;
import com.studentmanagement.model.Department;
import com.studentmanagement.model.Student;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;


@org.springframework.context.annotation.Configuration
@ComponentScan(basePackages = "com.studentmanagement")
@PropertySource({"classpath:hibernate.properties",/*"classpath:messages.properties"*/})
public class AppConfig {

    @Autowired
    private Environment env;

    @Value("${hibernate.connection.url}")
    private String url;

    @Value("${hibernate.connection.username}")
    private String username;

    @Value("${hibernate.connection.password}")
    private String password;

    @Value("${hibernate.hbm2ddl.auto}")
    private String hbm2ddl;

    @Value("${hibernate.show_sql}")
    private String showSql;

    @Value("${hibernate.highlight_sql}")
    private String highlight_sql;
@Bean
    public SessionFactory sessionFactory(){
        Configuration config=new Configuration();
        config.setProperty("hibernate.connection.url",url);
        config.setProperty("hibernate.connection.username",username);
        config.setProperty("hibernate.connection.password",password);
        config.setProperty("hibernate.hbm2ddl.auto",hbm2ddl);
        config.setProperty("hibernate.show_sql",showSql);
        config.setProperty("hibernate.highlight_sql",highlight_sql);

                config.addAnnotatedClass(Student.class);
                config.addAnnotatedClasses(Course.class);
                config.addAnnotatedClasses(Department.class);
                config.addAnnotatedClasses(Address.class);

    ServiceRegistry serviceRegistry=new StandardServiceRegistryBuilder().applySettings(config.getProperties()).build();
    return config.buildSessionFactory(serviceRegistry);
    }
}
