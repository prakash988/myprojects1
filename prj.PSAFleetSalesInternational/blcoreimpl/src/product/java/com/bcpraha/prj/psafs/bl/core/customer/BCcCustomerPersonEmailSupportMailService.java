package com.bcpraha.prj.psafs.bl.core.customer;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiEmailSupportEmailConfigurationTemplateITO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPersonEmailSupportEmailConfigurationTemplateITO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonOptInEmailEO;

/**
 * <p>
 * Title: {@link BCcCustomerPersonEmailSupportMailService}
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
public class BCcCustomerPersonEmailSupportMailService extends
		BCcAbstractEmailSupportMailService<BCcCustomerPersonEO, BCcCustomerPersonOptInEmailEO> implements
		BCiCustomerPersonEmailSupportMailService {

	@Autowired
	private BCiCustomerPersonEmailSupportEmailConfigurationTemplateITO customerPersonEmailConfigurationTemplate;

	@Override
	protected BCiEmailSupportEmailConfigurationTemplateITO getEmailConfigurationTemplate() {
		return customerPersonEmailConfigurationTemplate;
	}

	@Override
	protected BCcCustomerPersonEO getOptInCapableEO(BCcDataId aDataId) {
		return getDaoManager().getCustomerDAO().getCustomerPerson(aDataId, LockMode.NONE);
	}

	@Override
	protected BCcCustomerPersonOptInEmailEO createOptInEmailEO() {
		return new BCcCustomerPersonOptInEmailEO();
	}

	@Override
	protected BCcCustomerPersonOptInEmailEO getOptInEmailEO(BCcDataId aDataId) {
		return getDaoManager().getCustomerDAO().getCustomerPersonOptInEmail(aDataId, LockMode.NONE);
	}

	@Override
	protected BCcCustomerPersonOptInEmailEO insertOptInEmailEO(BCcCustomerPersonOptInEmailEO aOptInEmailEO) {
		return getDaoManager().getCustomerDAO().insertCustomerPersonOptInEmail(aOptInEmailEO);
	}

}
