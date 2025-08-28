package com.example.web.postproceesors;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class LogFactoryPostProcessors implements BeanFactoryPostProcessor {
    private final String ADDITIONAL = "additional";

    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) throws BeansException {
        log.info("LogBeanFactoryPostProcessor start");
        String[] beanNames = beanFactory.getBeanDefinitionNames();
        for (String bean : beanNames) {
            var beanDefinition = beanFactory.getBeanDefinition(bean);
            var beanClassName = beanDefinition.getBeanClassName();
            if (beanClassName != null && beanClassName.contains(Order.class.getName())) {

                var values = beanDefinition.getPropertyValues();
                values.addPropertyValue(ADDITIONAL, "new");
            }
        }
        log.info("beanFactoryProcess end");
    }
}
