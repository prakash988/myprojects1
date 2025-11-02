package com.bcpraha.prj.psafs.bl.core.customer;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiEmailSupportEmailConfigurationTemplateITO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerEmailSupportEmailConfigurationTemplateITO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOptInEmailEO;

/**
 * <p>
 * Title: {@link BCcCustomerEmailSupportMailService}
 * </p>
 * <p>
 * Description: Customer mail support mail service implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 10. 3. 2014 12:20:45
 * @version $Rev$
 */
@Service
public class BCcCustomerEmailSupportMailService extends BCcAbstractEmailSupportMailService<BCcCustomerEO, BCcCustomerOptInEmailEO>
		implements BCiCustomerEmailSupportMailService {

	@Autowired
	private BCiCustomerEmailSupportEmailConfigurationTemplateITO customerEmailConfigurationTemplate;

	@Override
	protected BCiEmailSupportEmailConfigurationTemplateITO getEmailConfigurationTemplate() {
		return customerEmailConfigurationTemplate;
	}

	@Override
	protected BCcCustomerEO getOptInCapableEO(BCcDataId aDataId) {
		return getDaoManager().getCustomerDAO().getCustomer(aDataId, LockMode.NONE);
	}

	@Override
	protected BCcCustomerOptInEmailEO createOptInEmailEO() {
		return new BCcCustomerOptInEmailEO();
	}

	@Override
	protected BCcCustomerOptInEmailEO getOptInEmailEO(BCcDataId aDataId) {
		return getDaoManager().getCustomerDAO().getCustomerOptInEmail(aDataId, LockMode.NONE);
	}

	@Override
	protected BCcCustomerOptInEmailEO insertOptInEmailEO(BCcCustomerOptInEmailEO aOptInEmailEO) {
		return getDaoManager().getCustomerDAO().insertCustomerOptInEmail(aOptInEmailEO);
	}

}
