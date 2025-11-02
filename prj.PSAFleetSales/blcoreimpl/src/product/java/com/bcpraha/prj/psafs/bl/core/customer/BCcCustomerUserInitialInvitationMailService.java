package com.bcpraha.prj.psafs.bl.core.customer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerUserEmailConfigurationTemplateITO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerUserInitialInvitationEmailConfigurationTemplateITO;

/**
 * <p>
 * Title: {@link BCcCustomerUserInitialInvitationMailService}
 * </p>
 * <p>
 * Description: The customer user initial invitation mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 15. 12. 2015 14:04:11
 */
@Service
public class BCcCustomerUserInitialInvitationMailService extends BCcAbstractCustomerUserMailService implements
		BCiCustomerUserInitialInvitationMailService {

	@Autowired
	private BCiCustomerUserInitialInvitationEmailConfigurationTemplateITO emailConfigurationTemplateITO;

	@Override
	protected BCiCustomerUserEmailConfigurationTemplateITO getEmailConfigurationTemplate() {
		return emailConfigurationTemplateITO;
	}

}
