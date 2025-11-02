package com.bcpraha.prj.psafs.bl.core.customer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerUserEmailConfigurationTemplateITO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerUserInvitationEmailConfigurationTemplateITO;

/**
 * <p>
 * Title: {@link BCcCustomerUserInvitationMailService}
 * </p>
 * <p>
 * Description: The customer user invitation mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 15. 12. 2015 14:04:11
 * @version $Rev$
 */
@Service
public class BCcCustomerUserInvitationMailService extends BCcAbstractCustomerUserMailService implements
		BCiCustomerUserInvitationMailService {

	@Autowired
	private BCiCustomerUserInvitationEmailConfigurationTemplateITO emailConfigurationTemplateITO;

	@Override
	protected BCiCustomerUserEmailConfigurationTemplateITO getEmailConfigurationTemplate() {
		return emailConfigurationTemplateITO;
	}

}
