package com.adeliosys.sample;

import org.junit.Test;
import org.springframework.orm.jpa.support.OpenEntityManagerInViewFilter;

import javax.servlet.Filter;

import static org.junit.Assert.*;

public class GraphQLApplicationConfigTest {

    @Test
    public void openFilterBeanIsOpenEntityManagerInViewFilter() {
        Filter filter = new GraphQLApplication().OpenFilter();
        assertTrue(filter instanceof OpenEntityManagerInViewFilter);
    }
}
