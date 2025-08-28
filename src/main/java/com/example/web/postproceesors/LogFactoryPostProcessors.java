package com.example.web.postproceesors;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class LogFactoryPostProcessors implements BeanFactoryPostProcessor {
    private final String ADDITIONAL = "additional";

    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) throws BeansException {

// меняем значение проперти additional в yml файле
        log.info("LogBeanFactoryPostProcessor change property start");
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

        // удаляем бин, первый вариант
//        if (beanFactory instanceof BeanDefinitionRegistry definitionRegistry) {
//            if (definitionRegistry.containsBeanDefinition("aggregate")) {
//                definitionRegistry.removeBeanDefinition("aggregate");
//                log.info("Bean aggregate removed ");
//            }
//        }

//         удаляем бин пределенного класса, второй вариант
        var beanDefinitionsForRemove = beanFactory.getBeanDefinitionNames();
        for (String beanDefName : beanDefinitionsForRemove) {
            var beanDefinitionForRemove = beanFactory.getBeanDefinition(beanDefName);
            if (beanDefinitionForRemove.getBeanClassName() != null &&
                    beanDefinitionForRemove.getBeanClassName().contains(Aggregate.class.getName())
            ) {
                if (beanFactory instanceof BeanDefinitionRegistry registry) {
                    registry.removeBeanDefinition(beanDefName);
                    log.info("Bean aggregate removed ");
                }
            }
        }

        // Создаем бин из обычного ToContainer класса и задаем инит метод
        var beanDefinitionToContainer = BeanDefinitionBuilder
                .genericBeanDefinition(ToContainer.class)
                .setInitMethodName("init")
                .getBeanDefinition();
        if (beanFactory instanceof BeanDefinitionRegistry registry) {
            registry.registerBeanDefinition("toContainer", beanDefinitionToContainer);
        }

    }
}
