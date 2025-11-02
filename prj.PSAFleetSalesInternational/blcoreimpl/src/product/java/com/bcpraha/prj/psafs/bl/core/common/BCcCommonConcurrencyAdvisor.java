package com.bcpraha.prj.psafs.bl.core.common;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.bcpraha.common.spring.orm.concurrency.BCcAbstractConcurrencyAdvisor;

/**
 * <p>
 * Title: {@link BCcCommonConcurrencyAdvisor}
 * </p>
 * <p>
 * Description: Default concurrency advisor implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 10. 2. 2014 13:20:02
 */
@Component
@Primary
public class BCcCommonConcurrencyAdvisor extends BCcAbstractConcurrencyAdvisor {

}
