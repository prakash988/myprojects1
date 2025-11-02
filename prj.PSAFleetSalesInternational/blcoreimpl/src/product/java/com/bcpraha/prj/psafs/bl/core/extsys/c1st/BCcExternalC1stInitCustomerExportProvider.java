package com.bcpraha.prj.psafs.bl.core.extsys.c1st;

import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.c1st.data.BCcC1stCustomer;
import com.bcpraha.prj.psafs.bl.core.extsys.c1st.data.BCiC1stCustomer;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBranchEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessTypeEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerClassificationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRrdiNumberEO;

/**
 * <p>
 * Title: {@link BCcExternalC1stInitCustomerExportProvider}
 * </p>
 * <p>
 * Description: external C1st init customer export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.10.2022 17:10
 */
@Service
public class BCcExternalC1stInitCustomerExportProvider extends BCcExternalC1stInitCommonExportProvider<BCiC1stCustomer, BCcCustomerEO> {

	@Override
	protected BCiC1stCustomer convertRecord(BCcCustomerEO aCustomerEO) {

		Map<BCnMandant, Integer> customerProtocolStatisticsMap = aCustomerEO.getCustomerProtocolStatisticsCollection().stream()
				.collect(Collectors.toMap(
						aCustomerProtocolStatisticsEO -> aCustomerProtocolStatisticsEO.getMarketMandant().getMandant().getMandant(),
						aCustomerProtocolStatisticsEO -> BCsCommonUtils.coalesce(aCustomerProtocolStatisticsEO.getLastProtocolRemainingDays(), 0)));

		Map<BCnMandant, String> rrdiNumberMap = aCustomerEO.getCustomerRrdiNumberCollection().stream()
				.filter(BCcCustomerRrdiNumberEO::isActive)
				.collect(Collectors.toMap(
						crn -> crn.getMandant().getMandant(),
						BCcCustomerRrdiNumberEO::getRrdiNumber));

		BCcCustomerBusinessTypeEO customerBusinessType = aCustomerEO.getCustomerBusinessType();
		BCcCustomerCategoryEO customerCategory = aCustomerEO.getCustomerCategory();
		BCcCustomerEO masterCustomer = aCustomerEO.getMasterCustomer();
		BCcCustomerBranchEO customerBranch = aCustomerEO.getCustomerBranch();
		BCcCustomerClassificationEO customerClassification = aCustomerEO.getCustomerClassification();

		BCcC1stCustomer c1stCustomer = new BCcC1stCustomer();
		c1stCustomer.setCustomerCode(aCustomerEO.getCustomerCode());
		c1stCustomer.setCustomerLegalName(aCustomerEO.getCustomerLegalName());
		c1stCustomer.setCustomerNationalIdent(aCustomerEO.getCustomerNationalIdent());
		c1stCustomer.setPeugeotRrdiNumber(rrdiNumberMap.get(BCnMandant.PEUGEOT));
		c1stCustomer.setCitroenRrdiNumber(rrdiNumberMap.get(BCnMandant.CITROEN));
		c1stCustomer.setDsRrdiNumber(rrdiNumberMap.get(BCnMandant.DS));
		c1stCustomer.setOpelRrdiNumber(rrdiNumberMap.get(BCnMandant.OPEL));
		c1stCustomer.setVauxhallRrdiNumber(rrdiNumberMap.get(BCnMandant.VAUXHALL));
		c1stCustomer.setCustomerType(
				customerBusinessType == null ? null : customerBusinessType.getCustomerBusinessTypeName());
		c1stCustomer.setCustomerCategoryName(
				customerCategory == null ? null : customerCategory.getCustomerCategoryName());
		c1stCustomer.setMasterCustomerLegalName(
				masterCustomer != null ? masterCustomer.getCustomerLegalName() : null);
		c1stCustomer.setIsLeaser(aCustomerEO.isLeaser());
		c1stCustomer.setMarketName(aCustomerEO.getMarket().getMarketName());
		c1stCustomer.setStreet(aCustomerEO.getStreet());
		c1stCustomer.setStreetNumber(aCustomerEO.getStreetNumber());
		c1stCustomer.setCustomerAddress2(aCustomerEO.getCustomerAddress2());
		c1stCustomer.setZip(aCustomerEO.getZip());
		c1stCustomer.setCity(aCustomerEO.getCity());
		c1stCustomer.setPhone(aCustomerEO.getPhone());
		c1stCustomer.setFax(aCustomerEO.getFax());
		c1stCustomer.setCustomerBranchName(
				customerBranch == null ? null : customerBranch.getCustomerBranchName());
		c1stCustomer.setCustomerClassificationName(
				customerClassification == null ? null : customerClassification.getCustomerClassificationName());
		c1stCustomer.setCustomerBusinessTypeName(
				customerBusinessType == null ? null : customerBusinessType.getCustomerBusinessTypeName());
		c1stCustomer.setCreatedAt(aCustomerEO.getCreateDate());
		c1stCustomer.setPeugeotProtocolRemainingDays(customerProtocolStatisticsMap.get(BCnMandant.PEUGEOT));
		c1stCustomer.setCitroenProtocolRemainingDays(customerProtocolStatisticsMap.get(BCnMandant.CITROEN));
		c1stCustomer.setDsProtocolRemainingDays(customerProtocolStatisticsMap.get(BCnMandant.DS));
		c1stCustomer.setOpelProtocolRemainingDays(customerProtocolStatisticsMap.get(BCnMandant.OPEL));
		c1stCustomer.setVauxhallProtocolRemainingDays(customerProtocolStatisticsMap.get(BCnMandant.VAUXHALL));
		c1stCustomer.setCustomerActivityCode(aCustomerEO.getCustomerActivityCode());
		c1stCustomer.setEmployeeCount(aCustomerEO.getEmployeeCount());
		c1stCustomer.setNationalTurnover(aCustomerEO.getNationalTurnover());

		return c1stCustomer;
	}

	@Override
	public String resolveExportName() {
		return "Account";
	}

	@Override
	protected Class<BCiC1stCustomer> getExportDataClass() {
		return BCiC1stCustomer.class;
	}
}
