package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.util.List;
import java.util.function.Function;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCcIfdbCustomer;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCiIfdbCustomer;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBranchEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessClassificationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerClassificationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRrdiNumberEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerTrafficLightEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCountryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbCustomerExportProvider}
 * </p>
 * <p>
 * Description: External ifdb customer export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.10.2020 15:04
 */
@Service
public class BCcExternalIfdbCustomerExportProvider extends BCcExternalIfdbCommonExportProvider<BCiIfdbCustomer, BCcExternalCustomerEO>
		implements BCiExternalIfdbCustomerExportProvider {

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Override
	protected List<BCcDataId> resolveExportedEntityIdList(
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder,
			Boolean aIsExportRequired,
			BCcDataId aLastExportLogId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<BCcDataId> externalCustomerIdList = customerDAO.getExternalCustomerIdList(
				aMarketMandantId,
				BCnExternalSystemType.IFDB.getItemCode(),
				aIsExportRequired,
				aLastExportLogId);

		return externalCustomerIdList;
	}

	@Override
	protected BCcExternalCustomerEO loadExportedData(BCcDataId aDataId) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcExternalCustomerEO externalCustomerEO = customerDAO.getExternalCustomer(aDataId, LockMode.PESSIMISTIC_WRITE);
		return externalCustomerEO;
	}

	@Override
	protected boolean validateExportedEntity(BCcExternalCustomerEO aDataEO) {
		return aDataEO.isExportRequired();
	}

	@Override
	protected BCiIfdbCustomer convertRecord(
			BCcExternalCustomerEO aDataEO,
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcCustomerEO customerEO = aDataEO.getCustomer();

		String rrdiNumber = customerEO.getCustomerRrdiNumberCollection().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(
						e.getMarketMandant().getMarketMandantId(),
						aExportContextHolder.getPrimaryMarketMandantId()))
				.filter(BCcCustomerRrdiNumberEO::isActive)
				.map(BCcCustomerRrdiNumberEO::getRrdiNumber).findFirst().orElse(null);

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);
		BCcDataId userId = customerCoreService.resolveCustomerOwner(customerEO.getCustomerId(), marketMandantEO.getMandantId());
		String ownerUserCode = null;
		if (userId != null) {
			BCcUserEO userEO = systemDAO.getUser(userId, LockMode.NONE);
			ownerUserCode = userEO.getUserCode();
		}

		BCcMarketEO marketEO = customerEO.getMarket();
		BCcCountryEO countryEO = customerEO.getCountry();
		BCcCustomerBusinessClassificationEO customerBusinessClassificationEO = customerEO.getCustomerBusinessClassification();
		BCcCustomerCategoryEO customerCategoryEO = customerEO.getCustomerCategory();
		BCcCustomerBranchEO customerBranchEO = customerEO.getCustomerBranch();
		BCcCustomerOriginEO customerOriginEO = customerEO.getCustomerOrigin();
		BCcCustomerClassificationEO customerClassificationEO = customerEO.getCustomerClassification();
		BCcCustomerTrafficLightEO customerTrafficLightEO = customerEO.getCustomerTrafficLight();
		BCcProtocolTypeEO protocolTypeEO = resolveProtocolType(customerEO, aMarketMandantId);

		String internationalPerimeterCode = resolveCustomerPerimeterCode(customerEO, true);
		String nationalPerimeterCode = resolveCustomerPerimeterCode(customerEO, false);

		String customerCode = resolveCustomerCode(customerEO, marketMandantEO, aExportContextHolder);
		String masterCustomerCode = resolveCustomerCode(customerEO.getMasterCustomer(), marketMandantEO, aExportContextHolder);

		BCcIfdbCustomer ifdbCustomer = new BCcIfdbCustomer();

		ifdbCustomer.setCustomerCode(customerCode);
		ifdbCustomer.setCustomerLegalName(customerEO.getCustomerLegalName());
		ifdbCustomer.setCountry(countryEO != null ? countryEO.getExternalItemCodeOrDefault() : null);
		ifdbCustomer.setCustomerNationalIdent(customerEO.getCustomerNationalIdent());
		ifdbCustomer.setCustomerBusinessTypeCode(resolveCustomerBusinessTypeCode(customerEO));
		ifdbCustomer.setCustomerBusinessClassificationCode(
				customerBusinessClassificationEO != null ? customerBusinessClassificationEO.getExternalItemCodeOrDefault() : null);
		ifdbCustomer.setCurrencyCode(marketEO.getCurrency().getExternalItemCodeOrDefault());
		ifdbCustomer.setMasterCustomerCode(masterCustomerCode);
		ifdbCustomer.setRrdiNumber(rrdiNumber);
		ifdbCustomer.setMandantCode(resolveMandantCode(aExportContextHolder, marketMandantEO.getMandant().getMandant()));
		ifdbCustomer.setCountryCode(resolveCountryCode(aExportContextHolder, marketMandantEO.getMarketId()));
		ifdbCustomer.setOwnerUserCode(ownerUserCode);

		ifdbCustomer.setInternationalPerimeterCode(internationalPerimeterCode);
		ifdbCustomer.setNationalPerimeterCode(nationalPerimeterCode);

		ifdbCustomer.setCustomerCategoryCode(customerCategoryEO != null ? customerCategoryEO.getExternalItemCodeOrDefault() : null);
		ifdbCustomer.setCustomerBranchCode(customerBranchEO != null ? customerBranchEO.getExternalItemCodeOrDefault() : null);

		ifdbCustomer.setNationalActivityCode(customerEO.getCustomerActivityCode());
		ifdbCustomer.setActivityStateCode(resolveActivityStateCode(customerEO.getCustomerType()));
		ifdbCustomer.setFirstContactDate(customerEO.getFirstContactDate());

		ifdbCustomer.setInternationalCustomerTypeCode(resolveMarketTypeDependentValue(customerEO.getCustomerType(),
				this::resolveCustomerTypeCode, true, marketEO));
		ifdbCustomer.setInternationalClassificationCode(resolveMarketTypeDependentValue(
				customerClassificationEO,
				BCcCustomerClassificationEO::getExternalItemCodeOrDefault,
				true,
				marketEO));
		ifdbCustomer.setInternationalTrafficLightCode(resolveMarketTypeDependentValue(
				customerTrafficLightEO,
				BCcCustomerTrafficLightEO::getExternalItemCodeOrDefault,
				true,
				marketEO));

		ifdbCustomer.setNationalCustomerTypeCode(resolveMarketTypeDependentValue(customerEO.getCustomerType(),
				this::resolveCustomerTypeCode, false, marketEO));
		ifdbCustomer.setNationalClassificationCode(resolveMarketTypeDependentValue(
				customerClassificationEO,
				BCcCustomerClassificationEO::getExternalItemCodeOrDefault,
				false,
				marketEO));
		ifdbCustomer.setNationalTrafficLightCode(resolveMarketTypeDependentValue(
				customerTrafficLightEO,
				BCcCustomerTrafficLightEO::getExternalItemCodeOrDefault,
				false,
				marketEO));

		ifdbCustomer.setCustomerOriginCode(customerOriginEO != null ? customerOriginEO.getExternalItemCodeOrDefault() : null);
		ifdbCustomer.setInvoiceCode(resolveInvoiceCode(protocolTypeEO));
		ifdbCustomer.setPhone(customerEO.getPhone());
		ifdbCustomer.setStreetAndNumber(BCsCommonUtils.resolveStreetAndNumber(customerEO.getStreet(), customerEO.getStreetNumber()));
		ifdbCustomer.setCustomerAddress1(customerEO.getCustomerAddress1());
		ifdbCustomer.setCustomerAddress2(customerEO.getCustomerAddress2());
		ifdbCustomer.setZip(customerEO.getZip());
		ifdbCustomer.setCity(customerEO.getCity());
		ifdbCustomer.setProvince(customerEO.getProvince());

		return ifdbCustomer;
	}

	private <T, S> S resolveMarketTypeDependentValue(
			T aSource,
			Function<T, S> aValueExtractor,
			boolean aIsInternationalValue,
			BCcMarketEO aMarketEO) {

		if (aSource == null) {
			return null;
		}

		if (aIsInternationalValue != aMarketEO.isInternationalMarket()) {
			return null;
		}

		S value = aValueExtractor.apply(aSource);
		return value;

	}

	private String resolveCustomerTypeCode(BCnCustomerType aCustomerType) {
		if (BCnCustomerType.PROSPECTIVE_CUSTOMER.equals(aCustomerType)) {
			return "Prospect";
		}
		if (BCnCustomerType.CUSTOMER.equals(aCustomerType)) {
			return "Customer";
		}

		/* HPTASK simon.kohout 23.11.2020 12:22 are other types supported? */

		return null;
	}

	private String resolveActivityStateCode(BCnCustomerType aCustomerType) {
		if (BCnCustomerType.CUSTOMER.equals(aCustomerType) || BCnCustomerType.PROSPECTIVE_CUSTOMER.equals(aCustomerType)) {
			return "Active";
		}
		if (BCnCustomerType.FORMER_CUSTOMER.equals(aCustomerType) || BCnCustomerType.FORMER_PROSPECTIVE_CUSTOMER.equals(aCustomerType)) {
			return "Inactive";
		}
		return null;
	}

	private String resolveCustomerPerimeterCode(BCcCustomerEO aCustomerEO, boolean aIsInternationalCode) {

		if (aIsInternationalCode) {
			BCcMarketEO marketEO = aCustomerEO.getMarket();
			if (marketEO.isInternationalMarket()) {
				return "International";
			}
			else {
				return "National";
			}
		}
		else {
			if (aCustomerEO.isLeaser()) {
				return "Leaser-Level";
			}

			BCnCustomerCareType customerCareType = aCustomerEO.getCustomerCareType();
			switch (customerCareType) {
			case KEY_ACCOUNT_MANAGER:
				return "National";
			case DEALER:
				return "Dealer-Level";
			default:
				return "Not qualified";
			}
		}
	}

	@Override
	protected void processExportedEntity(
			BCcExternalCustomerEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		aDataEO.setExportRequired(false);

		BCcExternalCustomerLogEO externalCustomerLogEO = new BCcExternalCustomerLogEO();
		externalCustomerLogEO.setExternalSystemLog(aExternalSystemLogEO);
		externalCustomerLogEO.setExternalCustomer(aDataEO);

		externalCustomerLogEO = customerDAO.insertExternalCustomerLog(externalCustomerLogEO);
		aDataEO.setLastExternalExportLog(externalCustomerLogEO);

	}

	@Override
	protected void rollbackExport(
			BCcExternalCustomerEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		revertExternalSystemExportableData(
				aDataEO,
				aExternalSystemLogEO,
				e -> getDaoManager().getCustomerDAO().deleteExternalCustomerLog(e));
	}

	@Override
	protected BCnIfdbDataType getDataType() {
		return BCnIfdbDataType.CUSTOMER;
	}

	@Override
	protected Class<BCiIfdbCustomer> getExportDataClass() {
		return BCiIfdbCustomer.class;
	}

}
