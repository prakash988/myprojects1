package com.bcpraha.prj.psafs.bl.core.extsys.c1st;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.core.extsys.c1st.data.BCcC1stCustomerRelation;
import com.bcpraha.prj.psafs.bl.core.extsys.c1st.data.BCiC1stCustomerRelation;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRelationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcExternalC1stInitCustomerRelationExportProvider}
 * </p>
 * <p>
 * Description: external C1st init customer relation export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 13.10.2022 6:59
 */
@Service
public class BCcExternalC1stInitCustomerRelationExportProvider
		extends BCcExternalC1stInitCommonExportProvider<BCiC1stCustomerRelation, BCcCustomerRelationEO> {

	@Override
	protected BCiC1stCustomerRelation convertRecord(BCcCustomerRelationEO aCustomerRelationEO) {

		BCcUserEO userEO = null;
		if (aCustomerRelationEO.getCreateUserId() != null) {
			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
			userEO = systemDAO.getUser(aCustomerRelationEO.getCreateUserId(), LockMode.NONE);
		}

		BCcCustomerEO masterCustomerEO = aCustomerRelationEO.getMasterCustomer();
		BCcCustomerEO slaveCustomerEO = aCustomerRelationEO.getSlaveCustomer();

		String createdBy = userEO == null ? null : BCsCommonUtils.resolveDisplayName(
				userEO.getFirstName(), userEO.getLastName());

		BCcC1stCustomerRelation c1stCustomerRelation = new BCcC1stCustomerRelation();
		c1stCustomerRelation.setMasterCustomerCode(masterCustomerEO.getCustomerCode());
		c1stCustomerRelation.setSlaveCustomerCode(slaveCustomerEO.getCustomerCode());
		c1stCustomerRelation.setCreateDate(aCustomerRelationEO.getCreateDate());
		c1stCustomerRelation.setCreatedBy(createdBy);
		c1stCustomerRelation.setValidSince(aCustomerRelationEO.getValidSince());
		c1stCustomerRelation.setValidUntil(aCustomerRelationEO.getValidUntil());

		return c1stCustomerRelation;
	}

	@Override
	public String resolveExportName() {
		return "Subsidiary relation";
	}

	@Override
	protected Class<BCiC1stCustomerRelation> getExportDataClass() {
		return BCiC1stCustomerRelation.class;
	}
}