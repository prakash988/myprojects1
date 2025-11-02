package com.bcpraha.prj.psafs.bl.core.finance.mail;

import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.BCiFinancialApprovalNotificationMailDataOTO;
import com.bcpraha.prj.psafs.bl.core.common.mail.BCiCommonLocalizedMailService;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalNotificationMailService}
 * </p>
 * <p>
 * Description: financial approval notification mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 22.09.2022 11:27
 */
public interface BCiFinancialApprovalNotificationMailService extends
		BCiCommonLocalizedMailService<BCiFinancialApprovalNotificationMailDataOTO, BCnEmailTemplateType> {

}
