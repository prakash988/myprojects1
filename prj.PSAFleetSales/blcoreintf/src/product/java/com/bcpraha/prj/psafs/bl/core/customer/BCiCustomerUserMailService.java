package com.bcpraha.prj.psafs.bl.core.customer;

import com.bcpraha.common.util.mail.BCiCommonMailService;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerUserEmailDataOTO;

/**
 * <p>
 * Title: {@link BCiCustomerUserMailService}
 * </p>
 * <p>
 * Description: Customer user mail service marker interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 8.12.2015 15:02:23
 * @version $Rev: 564 $
 */
public interface BCiCustomerUserMailService extends BCiCommonMailService<BCiCustomerUserEmailDataOTO> {}
