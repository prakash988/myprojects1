package com.bcpraha.prj.psafs.bl.core.customer.mail;

import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPaymentTermApprovalNotificationMailDataOTO;
import com.bcpraha.prj.psafs.bl.core.common.mail.BCiCommonLocalizedMailService;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermNotificationMailService}
 * </p>
 * <p>
 * Description: Customer payment term notification mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 06.06.2023 11:10
 */
public interface BCiCustomerPaymentTermNotificationMailService extends
		BCiCommonLocalizedMailService<BCiCustomerPaymentTermApprovalNotificationMailDataOTO, BCnEmailTemplateType> {
}
