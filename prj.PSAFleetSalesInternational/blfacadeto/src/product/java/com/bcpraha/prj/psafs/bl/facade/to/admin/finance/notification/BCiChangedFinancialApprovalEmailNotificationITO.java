package com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedFinancialApprovalEmailNotificationITO}
 * </p>
 * <p>
 * Description: Changed Financial Approval Email Notification ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 10.08.2022 14:37
 */
@PlTO
public interface BCiChangedFinancialApprovalEmailNotificationITO extends BCiFinancialApprovalEmailNotificationITO, BCiVersionable {

	/**
	 * @return financial approval email notification id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ID_NULLABLE)
	BCcDataId getFinancialApprovalEmailNotificationId();
}
