package com.bcpraha.prj.psafs.bl.common;

import org.springframework.test.context.testng.AbstractTransactionalTestNGSpringContextTests;
import org.testng.annotations.Listeners;

/**
 * <p>
 * Title: {@link BCcAbstractCommonTransactionalTest}
 * </p>
 * <p>
 * Description: Abstract common transactional test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 5.2.2013 21:43:28
 * @version $Rev:$
 */
@Listeners(value = {
		BCcTestListener.class
})
public abstract class BCcAbstractCommonTransactionalTest extends AbstractTransactionalTestNGSpringContextTests {

}
