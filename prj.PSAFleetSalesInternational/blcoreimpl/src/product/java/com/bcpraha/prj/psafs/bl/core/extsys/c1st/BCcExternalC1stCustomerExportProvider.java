package com.bcpraha.prj.psafs.bl.core.extsys.c1st;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCcgdC1stCustomerUpdateRequestITO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stCustomerUpdateRequestITO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stUpdateRequestResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCigdC1stCustomerUpdateRequestITO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCnExternalC1stError;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportLogCommand;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.cml.c1st.BCiC1stCommunicationProvider;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessTypeEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRrdiNumberEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcExternalC1stCustomerExportProvider}
 * </p>
 * <p>
 * Description: External C1st Customer Export Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 23.09.2022 10:16
 */
@Service
public class BCcExternalC1stCustomerExportProvider extends BCcCommonExternalC1stExportProvider {

	@Autowired
	private BCiC1stCommunicationProvider communicationProvider;

	/**
	 * @param aSessionUser session user
	 * @param aMarketId market id
	 * @param aExportType export type
	 * @param aExportLogCommand export log command
	 */
	public void exportData(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId,
			BCnExternalSystemDataExportType aExportType,
			BCiExternalExportLogCommand aExportLogCommand) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcExternalCustomerEO> customerList = customerDAO.getExternalCustomerList(
				aMarketId,
				BCnExternalSystemType.C1ST.getItemCode(),
				true);

		if (customerList.isEmpty()) {
			return;
		}

		BCcDataId externalSystemLogId = aExportLogCommand.logExport(
				aSessionUser.getUserId(),
				BCnExternalSystemOperationType.DATA_EXPORT,
				aExportType,
				0,
				null);

		BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(externalSystemLogId, LockMode.NONE);

		int failedCount = 0;
		for (BCcExternalCustomerEO externalCustomerEO : customerList) {

			BCiC1stCustomerUpdateRequestITO c1stCustomerUpdateRequestTO = createC1stCustomerUpdateRequestTO(aSessionUser, externalCustomerEO);
			if (StringUtils.isEmpty(c1stCustomerUpdateRequestTO.getC1stCustomerCode())) {
				getLogger().warn("The customer [" + c1stCustomerUpdateRequestTO.getCustomerCode()
						+ "]  doesn't refer to any C1st customer that's why the data can't be sent!");
				externalCustomerEO.setExportRequired(false);
				continue;
			}

			BCiC1stUpdateRequestResultOTO requestResultOTO = communicationProvider.updateCustomer(
					c1stCustomerUpdateRequestTO);

			BCnExternalC1stError error = requestResultOTO.getError();
			if (error != null) {
				if (!BCnExternalC1stError.COMMUNICATION_EXCEPTION.equals(error)) {
					externalCustomerEO.setExportRequired(false);
				}
				failedCount++;
				continue;
			}

			externalCustomerEO.setExportRequired(false);

			BCcExternalCustomerLogEO externalCustomerLogEO = new BCcExternalCustomerLogEO();
			externalCustomerLogEO.setExternalCustomer(externalCustomerEO);
			externalCustomerLogEO.setExternalSystemLog(externalSystemLogEO);

			externalCustomerLogEO = customerDAO.insertExternalCustomerLog(externalCustomerLogEO);
			externalCustomerEO.setLastExternalExportLog(externalCustomerLogEO);
		}

		BCcMarketEO marketEO = systemDAO.getMarket(aMarketId);
		createExternalSystemLogItem(
				marketEO,
				null,
				externalSystemLogEO,
				"customer",
				customerList.size() - failedCount,
				failedCount);
	}

	private BCiC1stCustomerUpdateRequestITO createC1stCustomerUpdateRequestTO(
			BCiSessionUser aSessionUser,
			BCcExternalCustomerEO aExternalCustomerEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId userId = aExternalCustomerEO.getChangeUserId() != null
				? aExternalCustomerEO.getChangeUserId()
				: aSessionUser.getUserId();
		BCcUserEO userEO = systemDAO.getUser(userId, LockMode.NONE);

		BCcCustomerEO customerEO = aExternalCustomerEO.getCustomer();
		BCcCustomerEO masterCustomerEO = customerEO.getMasterCustomer();
		BCcCustomerBusinessTypeEO customerBusinessTypeEO = customerEO.getCustomerBusinessType();

		List<String> slaveCustomerCodeList = customerEO.getSlaveCustomerCollection().stream()
				.map(BCcCustomerEO::getCustomerCode)
				.collect(Collectors.toList());

		Pair<String, String> portfolioData = resolvePortfolioData(customerEO);

		Map<BCnMandant, Integer> remainingProtocolDayCountMap = customerEO.getCustomerProtocolStatisticsCollection().stream()
				.collect(Collectors.toMap(
						aCustomerProtocolStatisticsEO -> aCustomerProtocolStatisticsEO.getMarketMandant().getMandant().getMandant(),
						aCustomerProtocolStatisticsEO -> BCsCommonUtils.coalesce(aCustomerProtocolStatisticsEO.getLastProtocolRemainingDays(), 0)));

		Map<BCnMandant, String> rrdiNumberMap = customerEO.getCustomerRrdiNumberCollection().stream()
				.filter(BCcCustomerRrdiNumberEO::isActive)
				.collect(Collectors.toMap(
						crn -> crn.getMandant().getMandant(),
						BCcCustomerRrdiNumberEO::getRrdiNumber));

		BCigdC1stCustomerUpdateRequestITO customerUpdateRequestTO = new BCcgdC1stCustomerUpdateRequestITO();
		fillC1stCommonUpdateRequestITO(
				customerUpdateRequestTO,
				null,
				customerEO.getMarket().getMarketCode(),
				userEO.getUserIdent());

		customerUpdateRequestTO.setMarketCode(customerEO.getMarket().getMarketCode());
		customerUpdateRequestTO.setCustomerCode(customerEO.getCustomerCode());
		customerUpdateRequestTO.setCustomerNationalIdent(customerEO.getCustomerNationalIdent());
		customerUpdateRequestTO.setCustomerCommercialName(customerEO.getCustomerCommercialName());
		customerUpdateRequestTO.setCustomerLegalName(customerEO.getCustomerLegalName());

		customerUpdateRequestTO.setCustomerRelationType(customerEO.getCustomerRelationType());
		customerUpdateRequestTO.setCustomerLeaserType(customerEO.getLeaserType());
		customerUpdateRequestTO.setCustomerCareType(customerEO.getCustomerCareType());

		customerUpdateRequestTO.setCustomerBrandRrdiCodes(rrdiNumberMap);
		customerUpdateRequestTO.setBrandLastProtocolRemainingDays(remainingProtocolDayCountMap);

		customerUpdateRequestTO.setNationalTurnover(customerEO.getNationalTurnover());
		customerUpdateRequestTO.setCustomerBusinessType(
				customerBusinessTypeEO == null ? null : customerBusinessTypeEO.getCustomerBusinessTypeCode());
		customerUpdateRequestTO.setSlaveCustomerCodeList(slaveCustomerCodeList);
		customerUpdateRequestTO.setMasterCustomerCode(masterCustomerEO == null ? null : masterCustomerEO.getCustomerCode());
		customerUpdateRequestTO.setLeaser(customerEO.isLeaser());

		customerUpdateRequestTO.setCustomerPortfolioName(portfolioData.getLeft());
		customerUpdateRequestTO.setCustomerPortfolioData(portfolioData.getRight());

		customerUpdateRequestTO.setC1stCustomerCode(aExternalCustomerEO.getExternalDataIdent());

		return customerUpdateRequestTO;
	}

	private Pair<String, String> resolvePortfolioData(BCcCustomerEO aCustomerEO) {

		BCnCustomerCareType customerCareType = aCustomerEO.getCustomerCareType();
		if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType)) {
			BCcKamDistrictEO kamDistrictEO = aCustomerEO.getFinalKamDistrict();
			if (kamDistrictEO == null) {
				return Pair.of(null, null);
			}
			String kamDistrictName = kamDistrictEO.getKamDistrictName();
			BCcUserEO userEO = kamDistrictEO.getResponsibleUser();
			return Pair.of(
					kamDistrictName,
					resolvePortfolioDataItem(null, kamDistrictName, userEO));

		}
		else if (BCnCustomerCareType.DEALER.equals(customerCareType)) {
			List<String> portfolioNameList = new ArrayList<>();
			List<String> portfolioDataList = new ArrayList<>();
			for (BCcCustomerSalesAreaEO customerSalesAreaEO : aCustomerEO.getCustomerSalesAreaCollection()) {
				BCcSalesAreaEO salesAreaEO = customerSalesAreaEO.getFinalSalesArea();
				if (salesAreaEO == null) {
					return Pair.of(null, null);
				}
				String salesAreaName = salesAreaEO.getSalesAreaName();
				BCcUserEO userEO = salesAreaEO.getResponsibleUser();
				String salesAreaData = resolvePortfolioDataItem(customerSalesAreaEO.getMandant(), salesAreaName, userEO);
				portfolioNameList.add(salesAreaName);
				portfolioDataList.add(salesAreaData);
			}
			return Pair.of(
					String.join(" | ", portfolioNameList),
					String.join(" | ", portfolioDataList));

		}
		else {
			throw new IllegalArgumentException("Unsuported care type!");
		}
	}

	private String resolvePortfolioDataItem(BCcMandantEO aMandant, String aPortfolioName, BCcUserEO aUserEO) {
		if (aUserEO == null) {
			return null;
		}

		StringBuilder sb = new StringBuilder();
		if (aMandant != null) {
			sb.append(aMandant.getMandantCode())
					.append(": ");
		}
		sb.append(resolvePortfolioItem(aPortfolioName, aUserEO));

		return sb.toString();
	}

}
