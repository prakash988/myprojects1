package com.bcpraha.prj.psafs.bl.core.extsys.c1st;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.core.extsys.c1st.data.BCcC1stCustomerAreaAssignment;
import com.bcpraha.prj.psafs.bl.core.extsys.c1st.data.BCiC1stCustomerAreaAssignment;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcExternalC1stInitCustomerAreaAssignmentExportProvider}
 * </p>
 * <p>
 * Description: external C1st init customer area assignment export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12.10.2022 17:12
 */
@Service
public class BCcExternalC1stInitCustomerAreaAssignmentExportProvider
		extends BCcExternalC1stInitCommonExportProvider<BCiC1stCustomerAreaAssignment, BCcCustomerEO> {

	@Override
	protected List<BCiC1stCustomerAreaAssignment> convertRecords(BCcCustomerEO aSource) {

		BCnCustomerCareType customerCareType = aSource.getCustomerCareType();

		List<BCiC1stCustomerAreaAssignment> customerAreaAssignmentList = new ArrayList<>();
		if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType)) {
			BCiC1stCustomerAreaAssignment record = convertRecord(aSource);
			if (record != null) {
				customerAreaAssignmentList.add(record);
			}
		}
		else if (BCnCustomerCareType.DEALER.equals(customerCareType)) {
			for (BCcCustomerSalesAreaEO customerSalesAreaEO : aSource.getCustomerSalesAreaCollection()) {
				BCiC1stCustomerAreaAssignment record = convertRecord(customerSalesAreaEO);
				if (record != null) {
					customerAreaAssignmentList.add(record);
				}
			}
		}
		else {
			throw new IllegalArgumentException("Unsuported care type!");
		}

		return customerAreaAssignmentList;
	}

	@Override
	public void exportData(
			OutputStream aOutputStream,
			BCiCsvSerializer<BCiC1stCustomerAreaAssignment> aCsvSerializer,
			Collection<BCcCustomerEO> aDataCollection) {
		throw new UnsupportedOperationException("Unsupported exception");
	}

	@Override
	protected BCiC1stCustomerAreaAssignment convertRecord(BCcCustomerEO aCustomerEO) {

		BCcKamDistrictEO kamDistrictEO = aCustomerEO.getFinalKamDistrict();
		if (kamDistrictEO == null) {
			return null;
		}

		BCcC1stCustomerAreaAssignment c1stCustomerAreaAssignment = new BCcC1stCustomerAreaAssignment();
		c1stCustomerAreaAssignment.setCustomerCode(aCustomerEO.getCustomerCode());
		c1stCustomerAreaAssignment.setCustomerCareUserRole("KAM");
		c1stCustomerAreaAssignment.setCustomerAreaAssignmentCode(kamDistrictEO.getKamDistrictName());
		c1stCustomerAreaAssignment.setCustomerAreaMandantCode(null);

		fillResponsibleUserData(c1stCustomerAreaAssignment, kamDistrictEO.getResponsibleUser());

		return c1stCustomerAreaAssignment;
	}

	protected BCiC1stCustomerAreaAssignment convertRecord(BCcCustomerSalesAreaEO aCustomerSalesAreaEO) {

		BCcSalesAreaEO finalSalesAreaEO = aCustomerSalesAreaEO.getFinalSalesArea();
		BCcCustomerEO customerEO = aCustomerSalesAreaEO.getCustomer();
		if (finalSalesAreaEO == null) {
			return null;
		}

		BCcC1stCustomerAreaAssignment c1stCustomerAreaAssignment = new BCcC1stCustomerAreaAssignment();
		c1stCustomerAreaAssignment.setCustomerCode(customerEO.getCustomerCode());
		c1stCustomerAreaAssignment.setCustomerCareUserRole("ZM");
		c1stCustomerAreaAssignment.setCustomerAreaAssignmentCode(finalSalesAreaEO.getSalesAreaName());
		c1stCustomerAreaAssignment.setCustomerAreaMandantCode(aCustomerSalesAreaEO.getMarketMandant().getExternalMandantCode());
		fillResponsibleUserData(c1stCustomerAreaAssignment, finalSalesAreaEO.getResponsibleUser());

		return c1stCustomerAreaAssignment;
	}

	private void fillResponsibleUserData(BCcC1stCustomerAreaAssignment aCustomerAreaAssignment, BCcUserEO aUserEO) {
		if (aUserEO != null) {
			aCustomerAreaAssignment.setResponsibleUserIdent(aUserEO.getUserIdent());
			aCustomerAreaAssignment.setResponsibleUserName(BCsCommonUtils.resolveDisplayName(
					aUserEO.getFirstName(),
					aUserEO.getLastName()));
		}
		else {
			aCustomerAreaAssignment.setResponsibleUserIdent(null);
			aCustomerAreaAssignment.setResponsibleUserName(null);
		}
	}

	@Override
	public String resolveExportName() {
		return "Account - Portfolio";
	}

	@Override
	protected Class<BCiC1stCustomerAreaAssignment> getExportDataClass() {
		return BCiC1stCustomerAreaAssignment.class;
	}
}
