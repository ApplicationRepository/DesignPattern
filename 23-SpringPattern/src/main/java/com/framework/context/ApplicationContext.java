package com.framework.context;

import com.framework.bean.factory.BeanFactory;

/**
 * @Author: Admin
 * @DateTime: 2024-12-01 14:27
 * @Description: ApplicationContext
 */
public interface ApplicationContext extends BeanFactory {

    void refresh() throws Exception;
}
