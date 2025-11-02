package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.lib.customer.psa.ws.common.BCcgdPsaErrorTO;
import com.bcpraha.lib.customer.psa.ws.common.BCiPsaErrorTO;
import com.bcpraha.lib.customer.psa.ws.common.BCiUserBrandMarketDealerContextTO;
import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;
import com.bcpraha.lib.customer.psa.ws.pms.BCcgdAddress;
import com.bcpraha.lib.customer.psa.ws.pms.BCcgdCarModelOptionalEquipmentDiscount;
import com.bcpraha.lib.customer.psa.ws.pms.BCcgdCustomerNationalIdType;
import com.bcpraha.lib.customer.psa.ws.pms.BCcgdCustomerRrdiIdType;
import com.bcpraha.lib.customer.psa.ws.pms.BCcgdPmsCustomerIdentification;
import com.bcpraha.lib.customer.psa.ws.pms.BCcgdPmsUserId;
import com.bcpraha.lib.customer.psa.ws.pms.BCiCarModelOptionalEquipmentDiscount;
import com.bcpraha.lib.customer.psa.ws.pms.BCiCustomerNationalIdType;
import com.bcpraha.lib.customer.psa.ws.pms.BCiCustomerRrdiIdType;
import com.bcpraha.lib.customer.psa.ws.pms.BCiPmsCustomerIdentification;
import com.bcpraha.lib.customer.psa.ws.pms.BCiPmsUserId;
import com.bcpraha.lib.customer.psa.ws.pms.BCigdAddress;
import com.bcpraha.lib.customer.psa.ws.pms.BCnProtocolLevel;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.BCiPmsProtocolManagementServerBusinessEndpoint;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.BCxServerPmsQueryChangesOfCustomerForDealerException;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.BCcgdPmsProtocolChangesOfCustomerForDealerResponseTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.BCiPmsProtocolChangesOfCustomerForDealerRequestTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.BCiPmsProtocolChangesOfCustomerForDealerResponseTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.BCnPmsQueryChangesOfCustomerProtocolForDealerExceptionErrorCode;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCcgdPmsCustomerBusinessDataTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCcgdPmsCustomerHierarchyDataTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCcgdPmsProtocolCarModelDataTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCcgdPmsProtocolCarModelDiscountVersionDataTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCcgdPmsProtocolChangeDataTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCiPmsCustomerBusinessDataTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCiPmsCustomerHierarchyDataTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCiPmsProtocolCarModelDataTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCiPmsProtocolCarModelDiscountVersionDataTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCiPmsProtocolChangeDataTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCnPmsCustomerHierarchyType;
import com.bcpraha.lib.ws.soap.BCnWsSoap11FaultCategory;
import com.bcpraha.lib.ws.to.common.BCnIso3CurrencyCode;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.dealer.BCiDealerCoreService;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiCarModelTOResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcBcDefServerBusinessEndpoint;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerTOResolver;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRrdiNumberEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcPmsProtocolManagementServerBusinessEndpoint}
 * </p>
 * <p>
 * Description: Protocol Solicitation Facade Wrapper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 09.12.2021 8:55
 */
@Service
@Validated
public class BCcPmsProtocolManagementServerBusinessEndpoint extends BCcBcDefServerBusinessEndpoint implements
		BCiPmsProtocolManagementServerBusinessEndpoint {

	private static final BCnExternalSystemType EXTERNAL_SYSTEM_TYPE = BCnExternalSystemType.IFDB;

	@Autowired
	private BCcPmsProtocolManagementTOHelper pmsProtocolManagementTOHelper;

	@Autowired
	private BCiDealerCoreService dealerCoreService;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Autowired
	private BCiCustomerTOResolver customerTOResolver;

	@Autowired
	private BCiCarModelTOResolver carModelTOResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_RECENTLY_CHANGED_PROTOCOL_LIST)
	public BCiPmsProtocolChangesOfCustomerForDealerResponseTO queryProtocolChangesOfCustomerForDealer(
			BCiUserBrandMarketDealerContextTO aBfwContext,
			BCiPmsProtocolChangesOfCustomerForDealerRequestTO aQueryRequest)
			throws BCxServerPmsQueryChangesOfCustomerForDealerException {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcMarketMandantEO marketMandantEO;
		try {
			marketMandantEO = resolveMarketMandant(aBfwContext.getMarketCode(), aBfwContext.getBrand());
		}
		catch (BCxDataNotFoundException e) {
			throw createProtocolChangesQueryException(BCnPmsQueryChangesOfCustomerProtocolForDealerExceptionErrorCode.EPMSPMRDPC_04_INVALID_BRAND_CODE);
		}
		if (marketMandantEO == null) {
			throw createProtocolChangesQueryException(BCnPmsQueryChangesOfCustomerProtocolForDealerExceptionErrorCode.EPMSPMRDPC_03_INVALID_COUNTRY_CODE);
		}

		BCcMarketMandantData marketMandantData = new BCcMarketMandantData(
				marketMandantEO,
				aBfwContext.getMarketCode(),
				aBfwContext.getBrand());

		BCcDataId dealerId;
		if (aBfwContext.getRrdi7DealerCode() != null) {
			dealerId = dealerCoreService.findDealer(marketMandantEO.getMarketMandantId(), aBfwContext.getRrdi7DealerCode(), null, null);

			if (dealerId == null) {
				throw createProtocolChangesQueryException(BCnPmsQueryChangesOfCustomerProtocolForDealerExceptionErrorCode.EPMSPMRDPC_01_DEALER_NOT_FOUND);
			}
		}
		else {
			dealerId = null;
		}

		BCcCustomerEO customerEO = null;
		BCiPmsCustomerIdentification customerIdentification = aQueryRequest.getCustomerIdentification();

		if (customerIdentification != null) {
			String customerCode = customerIdentification.getFleetSalesCustomerCode();
			BCiCustomerNationalIdType customerNationalIdType = customerIdentification.getCustomerNationalIdType();
			List<BCiCustomerRrdiIdType> rrdiIdList = customerIdentification.getRrdiIdList();

			if (StringUtils.isNotEmpty(customerCode)) {
				customerEO = customerDAO.findCustomer(marketMandantEO.getMarketId(), customerCode);
			}
			else if (customerNationalIdType != null) {
				BCcMarketEO marketEO = resolveMarket(customerNationalIdType.getCountryCode());
				String customerNationalIdent = customerCoreService.normalizeCustomerNationalIdent(customerNationalIdType.getCustomerNationalId());
				customerEO = customerDAO.findCustomerByNationalIdent(marketMandantEO.getMarketId(), customerNationalIdent);

				if (customerEO != null && !BCsObjectUtils.objectsEqual(marketEO, marketMandantEO.getMarket())) {
					throw createProtocolChangesQueryException(BCnPmsQueryChangesOfCustomerProtocolForDealerExceptionErrorCode.EPMSPMRDPC_03_INVALID_COUNTRY_CODE);
				}
			}
			else if (rrdiIdList != null && !rrdiIdList.isEmpty()) {
				for (BCiCustomerRrdiIdType customerRrdiIdType : rrdiIdList) {
					customerRrdiIdType.getBrandCode();
				}
				customerEO = rrdiIdList.stream()
						.filter(e -> BCsObjectUtils.objectsEqual(aBfwContext.getBrand(), BCnStellantisBrand.findByCode(e.getBrandCode())))
						.map(e -> customerDAO.findCustomerByRrdi(
								marketMandantEO.getMarketMandantId(),
								e.getRrdiNumber(),
								BCsDateTimeUtils.createCurrentDate()))
						.filter(Objects::nonNull).findFirst().orElse(null);
			}

			if (customerEO == null) {
				throw createProtocolChangesQueryException(BCnPmsQueryChangesOfCustomerProtocolForDealerExceptionErrorCode.EPMSPMRDPC_02_CUSTOMER_NOT_FOUND);
			}
		}

		Date protocolChangesFromTimestamp = aQueryRequest.getProtocolChangesFromTimestamp() != null
				? Date.from(aQueryRequest.getProtocolChangesFromTimestamp().toInstant())
				: null;

		List<BCcProtocolEO> protocolList = protocolDAO.getProtocolList(
				marketMandantEO.getMarketMandantId(),
				customerEO != null ? customerEO.getCustomerId() : null,
				customerEO != null ? true : null,
				dealerId,
				EXTERNAL_SYSTEM_TYPE.getItemCode(),
				protocolChangesFromTimestamp,
				null,
				true,
				true,
				true,
				true,
				true,
				true);

		List<BCiPmsProtocolChangeDataTO> protocolChangeDataList = new ArrayList<>();
		Map<BCcCustomerEO, BCiPmsCustomerIdentification> customerIdentificationMap = new HashMap<>();

		for (BCcProtocolEO protocolEO : protocolList) {
			BCnIso3CurrencyCode currencyCode = resolveIso3CurrencyCode(protocolEO);

			BCiPmsCustomerIdentification pmsCustomerIdentification = resolvePmsCustomerIdentificationTO(
					marketMandantData,
					protocolEO.getCustomer(),
					customerIdentificationMap);

			List<BCiPmsProtocolCarModelDataTO> protocolCarModelDiscountDataList = new ArrayList<>();
			for (BCcProtocolCarModelEO protocolCarModelEO : protocolEO.getProtocolCarModelCollection()) {

				BCcCarModelEO carModelEO = protocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel();

				BCcExternalCarLineEO externalCarLineEO = carModelTOResolver.resolveExternalCarLine(carModelEO);

				List<BCiPmsProtocolCarModelDiscountVersionDataTO> protocolCarFamilyModelVersionList = new ArrayList<>();
				for (BCcCarModelVersionEO carModelVersionEO : carModelEO.getCarModelVersionCollection()) {
					if (carModelVersionEO.isDeleted()) {
						continue;
					}

					BCiPmsProtocolCarModelDiscountVersionDataTO protocolCarFamilyModelVersion = pmsProtocolManagementTOHelper.fillPmsProtocolCarModelDiscountVersionDataTO(
							new BCcgdPmsProtocolCarModelDiscountVersionDataTO(),
							carModelVersionEO);
					protocolCarFamilyModelVersionList.add(protocolCarFamilyModelVersion);
				}

				List<BCiCarModelOptionalEquipmentDiscount> optionalEquipmentDiscountList = new ArrayList<>();
				for (BCcProtocolCarModelOptionEO protocolCarModelOptionEO : protocolCarModelEO.getProtocolCarModelOptionCollection()) {
					BCiCarModelOptionalEquipmentDiscount optionalEquipmentDiscount = pmsProtocolManagementTOHelper.fillCarModelOptionalEquipmentDiscount(
							new BCcgdCarModelOptionalEquipmentDiscount(),
							protocolCarModelOptionEO,
							currencyCode);
					optionalEquipmentDiscountList.add(optionalEquipmentDiscount);
				}

				BCiPmsProtocolCarModelDataTO protocolCarModelDataTO = pmsProtocolManagementTOHelper.fillPmsProtocolCarModelDataTO(
						new BCcgdPmsProtocolCarModelDataTO(),
						protocolCarModelEO,
						externalCarLineEO,
						protocolCarFamilyModelVersionList,
						optionalEquipmentDiscountList);
				protocolCarModelDiscountDataList.add(protocolCarModelDataTO);
			}

			BCnProtocolLevel protocolLevel = resolveProtocolLevel(protocolEO);

			BCiPmsProtocolChangeDataTO protocolChangeDataTO = pmsProtocolManagementTOHelper.fillPmsProtocolChangeDataTO(
					new BCcgdPmsProtocolChangeDataTO(),
					protocolEO,
					protocolLevel,
					currencyCode,
					pmsCustomerIdentification,
					protocolCarModelDiscountDataList);

			protocolChangeDataList.add(protocolChangeDataTO);
		}

		BCiPmsCustomerBusinessDataTO customerBusinessDataTO = null;
		BCiPmsCustomerHierarchyDataTO customerHierarchyDataTO = null;

		if (customerEO != null) {
			BCiPmsCustomerBusinessDataTO parentCustomerBusinessDataTO = null;
			BCnCustomerRelationType customerRelationType = customerEO.getCustomerRelationType();
			BCnPmsCustomerHierarchyType customerHierarchyType = resolveCustomerHierarchyType(customerRelationType);

			if (customerEO.getMasterCustomer() != null) {
				customerHierarchyType = BCnPmsCustomerHierarchyType.PARENT_OF_SUBSIDIARY;
				parentCustomerBusinessDataTO = resolveCustomerBusinessDataTO(
						marketMandantData,
						customerEO.getMasterCustomer(),
						customerIdentificationMap);
			}

			customerHierarchyDataTO = pmsProtocolManagementTOHelper.fillPmsCustomerHierarchyDataTO(
					new BCcgdPmsCustomerHierarchyDataTO(),
					customerHierarchyType,
					parentCustomerBusinessDataTO);

			customerBusinessDataTO = resolveCustomerBusinessDataTO(marketMandantData, customerEO, customerIdentificationMap);
		}

		BCiPmsProtocolChangesOfCustomerForDealerResponseTO protocolChangesOfCustomerForDealerResponseTO = pmsProtocolManagementTOHelper.fillPmsProtocolChangesOfCustomerForDealerResponseTO(
				new BCcgdPmsProtocolChangesOfCustomerForDealerResponseTO(),
				aQueryRequest.getProtocolChangesFromTimestamp(),
				customerBusinessDataTO,
				customerHierarchyDataTO,
				protocolChangeDataList);

		return protocolChangesOfCustomerForDealerResponseTO;
	}

	private BCiPmsCustomerBusinessDataTO resolveCustomerBusinessDataTO(
			BCcMarketMandantData aMarketMandantData,
			BCcCustomerEO aCustomerEO,
			Map<BCcCustomerEO, BCiPmsCustomerIdentification> aCustomerIdentificationMap) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcMarketMandantEO marketMandantEO = aMarketMandantData.getMarketMandant();
		BCigdAddress addressTO = pmsProtocolManagementTOHelper.fillAddressTO(new BCcgdAddress(), aCustomerEO);
		BCcDataId userId = customerCoreService.resolveCustomerOwner(aCustomerEO.getCustomerId(), marketMandantEO.getMandantId());
		List<BCiPmsUserId> pmsUserIdTOList = new ArrayList<>();
		if (userId != null) {
			BCcUserEO userEO = systemDAO.getUser(userId, LockMode.NONE);

			BCiPmsUserId pmsUserIdTO = pmsProtocolManagementTOHelper.fillPmsUserIdTO(new BCcgdPmsUserId(), userEO);
			pmsUserIdTOList.add(pmsUserIdTO);
		}

		BCcCustomerPaymentTermEO currentCustomerPaymentTermEO = resolveCurrentCustomerPaymentTerm(aCustomerEO);

		return pmsProtocolManagementTOHelper.fillPmsCustomerBusinessDataTO(
				new BCcgdPmsCustomerBusinessDataTO(),
				aCustomerEO,
				marketMandantEO,
				currentCustomerPaymentTermEO,
				resolvePmsCustomerIdentificationTO(aMarketMandantData, aCustomerEO, aCustomerIdentificationMap),
				aCustomerEO.getMasterCustomer() != null ? resolvePmsCustomerIdentificationTO(
						aMarketMandantData,
						aCustomerEO.getMasterCustomer(), aCustomerIdentificationMap) : null,
				pmsUserIdTOList,
				addressTO);
	}

	private BCiPmsCustomerIdentification resolvePmsCustomerIdentificationTO(
			BCcMarketMandantData aMarketMandantData,
			BCcCustomerEO aCustomerEO,
			Map<BCcCustomerEO, BCiPmsCustomerIdentification> aCustomerIdentificationMap) {

		BCiPmsCustomerIdentification pmsCustomerIdentification = aCustomerIdentificationMap.get(aCustomerEO);
		if (pmsCustomerIdentification != null) {
			return pmsCustomerIdentification;
		}

		List<BCiCustomerRrdiIdType> customerRrdiIdTypeList = aCustomerEO.getCustomerRrdiNumberCollection().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(
						e.getMarketMandant(),
						aMarketMandantData.getMarketMandant()))
				.filter(BCcCustomerRrdiNumberEO::isActive)
				.map(e -> pmsProtocolManagementTOHelper.fillCustomerRrdiIdType(
						new BCcgdCustomerRrdiIdType(),
						e.getRrdiNumber(),
						aMarketMandantData.getBrand())).collect(
						Collectors.toList());

		BCiCustomerNationalIdType customerNationalIdType = pmsProtocolManagementTOHelper.fillCustomerNationalIdType(
				new BCcgdCustomerNationalIdType(),
				aCustomerEO,
				aMarketMandantData.getCountryCode());

		pmsCustomerIdentification = pmsProtocolManagementTOHelper.fillPmsCustomerIdentificationTO(
				new BCcgdPmsCustomerIdentification(),
				aCustomerEO,
				customerNationalIdType,
				customerRrdiIdTypeList);
		aCustomerIdentificationMap.put(aCustomerEO, pmsCustomerIdentification);

		return pmsCustomerIdentification;
	}

	private BCnPmsCustomerHierarchyType resolveCustomerHierarchyType(BCnCustomerRelationType aCustomerRelationType) {
		if (BCnCustomerRelationType.MASTER.equals(aCustomerRelationType)) {
			return BCnPmsCustomerHierarchyType.PARENT_OF_SUBSIDIARY;
		}
		if (BCnCustomerRelationType.SLAVE.equals(aCustomerRelationType)) {
			return BCnPmsCustomerHierarchyType.SUBSIDIARY;
		}
		if (BCnCustomerRelationType.NONE.equals(aCustomerRelationType)) {
			return BCnPmsCustomerHierarchyType.STAND_ALONE;
		}
		throw new IllegalArgumentException("Unsupported customer relation type [" + aCustomerRelationType + "]");
	}

	private BCcCustomerPaymentTermEO resolveCurrentCustomerPaymentTerm(BCcCustomerEO aCustomerEO) {

		BCcCustomerPaymentTermEO currentCustomerPaymentTermEO = customerTOResolver.resolveCurrentCustomerPaymentTerm(aCustomerEO);
		if (currentCustomerPaymentTermEO == null) {
			return null;
		}
		return BCnCustomerPaymentTermState.HOLD.equals(currentCustomerPaymentTermEO.getState()) ? null : currentCustomerPaymentTermEO;
	}

	private BCnProtocolLevel resolveProtocolLevel(BCcProtocolEO aProtocolEO) {
		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();
		BCnProtocolDealerAccessType protocolDealerAccessType = aProtocolEO.getProtocolDealerAccessType();

		switch (protocolTypeEO.getProtocolLevel()) {
		case NATIONAL:
			/* PSAFSI-1905 */

			if (BCnProtocolSalesType.INDIRECT.equals(protocolTypeEO.getProtocolSalesType())
					&& (BCnProtocolDealerAccessType.NOT_ACCESSIBLE.equals(protocolDealerAccessType)
					|| BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS.equals(protocolDealerAccessType))) {

				BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
				BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(aProtocolEO.getMarketMandantId());

				if (systemConfigurationEO.isNationalProtocolExportedAsLocal()) {
					return BCnProtocolLevel.LOCAL;
				}
			}

			return BCnProtocolLevel.NATIONAL;

		case LOCAL:
			return BCnProtocolLevel.LOCAL;
		case DELEGATION_GRID:
			return BCnProtocolLevel.DELEGATION_GRID;
		default:
			throw new IllegalStateException("Unknown protocol level: " + protocolTypeEO.getProtocolLevel());
		}
	}

	private BCnIso3CurrencyCode resolveIso3CurrencyCode(BCcProtocolEO aProtocolEO) {
		BCcCurrencyEO currencyEO = aProtocolEO.getMarketMandant().getMarket().getCurrency();
		return BCnIso3CurrencyCode.fromValue(currencyEO.getIso3Code());
	}

	private BCxServerPmsQueryChangesOfCustomerForDealerException createProtocolChangesQueryException(
			BCnPmsQueryChangesOfCustomerProtocolForDealerExceptionErrorCode aErrorCode) {
		BCiPsaErrorTO<BCnPmsQueryChangesOfCustomerProtocolForDealerExceptionErrorCode> pmsProtocolManagementErrorTO = pmsProtocolManagementTOHelper.fillPmsProtocolManagementErrorTO(
				new BCcgdPsaErrorTO<>(),
				aErrorCode);
		return new BCxServerPmsQueryChangesOfCustomerForDealerException(
				"Error in pms protocol management",
				BCnWsSoap11FaultCategory.SERVER_ERROR,
				pmsProtocolManagementErrorTO);
	}

	private static final class BCcMarketMandantData {
		private final BCcMarketMandantEO marketMandant;
		private final String countryCode;
		private final BCnStellantisBrand brand;

		private BCcMarketMandantData(
				BCcMarketMandantEO aMarketMandant,
				String aCountryCode,
				BCnStellantisBrand aBrand) {
			marketMandant = aMarketMandant;
			countryCode = aCountryCode;
			brand = aBrand;
		}

		/**
		 * @return market mandant
		 */
		public BCcMarketMandantEO getMarketMandant() {
			return marketMandant;
		}

		/**
		 * @return country code
		 */
		public String getCountryCode() {
			return countryCode;
		}

		/**
		 * @return brand
		 */
		public BCnStellantisBrand getBrand() {
			return brand;
		}
	}

}
