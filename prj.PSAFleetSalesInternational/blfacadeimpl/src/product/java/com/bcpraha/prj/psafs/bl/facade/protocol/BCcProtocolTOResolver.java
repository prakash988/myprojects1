package com.bcpraha.prj.psafs.bl.facade.protocol;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;
import static com.bcpraha.common.util.common.BCsExceptionFactory.validationException;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.ImmutableTriple;
import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCcMonthYear;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationKind;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionCcbType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionCcbUsageType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCxProtocolReleasingException;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandantType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.common.BCiDataModificationContext;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemNotifier;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.common.parser.BCiProtocolCodeParser;
import com.bcpraha.prj.psafs.bl.facade.protocol.condition.BCcProtocolBaseConditionTOHelper;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCcgdProtocolKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolBenefitITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCcgdProtocolBaseConditionCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCigdProtocolBaseConditionCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCnProtocolCarModelSelectionType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCcgdProtocolBenefitReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCcgdProtocolBuybackReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCcgdProtocolCarModelDiscountReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCcgdProtocolCarModelOptionReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCcgdProtocolCarModelReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCcgdProtocolCarModelVersionReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCcgdProtocolCarModelVersionReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCcgdProtocolDealerReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCcgdProtocolLeaserReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCcgdProtocolReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCcgdProtocolReportInfoItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolBenefitReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolBuybackReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolCarModelDiscountReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolCarModelOptionReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolCarModelReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolCarModelVersionReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolCarModelVersionReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolDealerReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolLeaserReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolReportInfoItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCigdProtocolCarModelReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCnProtocolReportState;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetItemEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRelationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRrdiNumberEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCcbEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionTcoEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBenefitEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBenefitHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolDealerAccessHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestBenefitEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcBenefitEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiBenefitAssignmentEO;

/**
 * <p>
 * Title: {@link BCcProtocolTOResolver}
 * </p>
 * <p>
 * Description: Protocol TO Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 27.11.2020 9:58
 */
@Service
public class BCcProtocolTOResolver extends BCcCommonTOResolver implements BCiProtocolTOResolver {

	private static final int AVAILABLE_CAR_MODEL_LIST_MAX_COUNT = 100;
	private static final BCnProtocolState[] PROTOCOL_REPORT_SUPPORTED_PROTOCOL_STATES = {
			BCnProtocolState.ACTIVE, BCnProtocolState.RELEASED, BCnProtocolState.EXPIRED
	};

	@Autowired
	private BCcProtocolBaseConditionTOHelper protocolBaseConditionTOHelper;

	@Autowired
	private BCcProtocolTOHelper protocolTOHelper;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCiExternalSystemNotifier externalSystemNotifier;

	@Autowired
	private BCiProtocolCodeParser protocolCodeParser;

	@Override
	public List<BCiProtocolKeyValueOTO> findProtocols(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			Collection<BCcDataId> aCustomerIdCollection,
			Date aValidSince,
			Date aValidUntil,
			Collection<BCcDataId> aExcludedProtocolIdCollection) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiProtocolSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				aSessionUser,
				null,
				null,
				false);

		List<BCcProtocolEO> recordList = protocolDAO.getProtocolList(
				protocolSecurityCondition.getMarketMandantCondition(),
				aMarketMandantId,
				null,
				null,
				aCustomerIdCollection,
				null,
				null,
				protocolSecurityCondition.getIsConfidential(),
				null,
				null,
				null,
				null,
				null,
				BCcDateRange.of(null, aValidUntil),
				BCcDateRange.of(aValidSince, null),
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				aExcludedProtocolIdCollection,
				null);

		List<BCiProtocolKeyValueOTO> protocolList = new ArrayList<>();
		for (BCcProtocolEO protocolEO : recordList) {
			BCiProtocolKeyValueOTO keyValueOTO = protocolTOHelper.fillProtocolKeyValueOTO(new BCcgdProtocolKeyValueOTO(), protocolEO);
			protocolList.add(keyValueOTO);
		}

		return protocolList;
	}

	@Override
	public void appendProtocolCreationProblems(
			BCiCustomerSecurityResolver.BCiCustomerMandatoryFieldsStatus aCustomerMandatoryFieldsStatus,
			List<String> aProtocolCreationProblemList) {

		if (aCustomerMandatoryFieldsStatus.isValid()) {
			return;
		}

		aCustomerMandatoryFieldsStatus.getMissingCustomerFieldList().forEach(e -> {
			String fieldName = BCsLocalizator.getText(e.getLocalizationKey());
			String msg = BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_FACADE_MISSINGCUSTOMERMANDATORYFIELD1, fieldName);
			aProtocolCreationProblemList.add(msg);
		});

		if (aCustomerMandatoryFieldsStatus.isMainCustomerPersonMissing()) {
			String msg = BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_FACADE_MISSINGCUSTOMERMANDATORYFIELD);
			aProtocolCreationProblemList.add(msg);
		}

		aCustomerMandatoryFieldsStatus.getMissingCustomerPersonFieldList().forEach(e -> {
			String fieldName = BCsLocalizator.getText(e.getLocalizationKey());
			String msg = BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_FACADE_MISSINGCUSTOMERPERSONMANDATORYFIELD, fieldName);
			aProtocolCreationProblemList.add(msg);
		});

	}

	@Override
	public String resolveOwnerInfo(BCcProtocolEO aProtocolEO, boolean aIncludeUserRole) {

		String ownerInfo = null;
		if (aProtocolEO.getKamDistrict() != null) {
			BCcKamDistrictEO kamDistrictEO = aProtocolEO.getKamDistrict();
			BCcUserEO userEO = kamDistrictEO.getResponsibleUser();
			if (userEO != null) {
				BCnUserRole userRole;
				if (aIncludeUserRole) {
					userRole = systemTOResolver.getKamDistrictResponsibleUserRelevantUserRole(
							userEO.getUserRoleCollection(),
							kamDistrictEO.getMarket());
				}
				else {
					userRole = null;
				}
				ownerInfo = BCsCommonUtils.resolveDisplayName(userEO.getFirstName(), userEO.getLastName(), userRole);
			}
		}
		else if (aProtocolEO.getSalesArea() != null) {
			BCcSalesAreaEO salesAreaEO = aProtocolEO.getSalesArea();
			BCcUserEO userEO = salesAreaEO.getResponsibleUser();

			if (userEO != null) {
				BCnUserRole userRole;
				if (aIncludeUserRole) {
					userRole = systemTOResolver.getSalesAreaResponsibleUserRelevantUserRole(
							userEO.getUserRoleCollection(),
							salesAreaEO.getMarket());
				}
				else {
					userRole = null;
				}
				ownerInfo = BCsCommonUtils.resolveDisplayName(userEO.getFirstName(), userEO.getLastName(), userRole);
				return salesAreaEO.getMandant().getMandantCode() + ": " + ownerInfo;
			}
		}
		return ownerInfo;
	}

	@Override
	public List<BCcProtocolTypeEO> resolveAvailableProtocolTypeList(
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO,
			Collection<BCnDataOriginType> aOriginTypeCollection,
			BCnProtocolCarModelSetType aProtocolCarModelSetType,
			Date aProtocolValidSince) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCnCustomerCareType customerCareType = aCustomerEO.getCustomerCareType();
		BCnProtocolLevel protocolLevel = customerCareType.getProtocolLevel();
		BCnProtocolSalesType protocolSalesType;
		if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType)) {
			BCnMandantType mandantType = aMarketMandantEO.getMandant().getMandant().getMandantType();
			if (BCnMandantType.FCA.equals(mandantType)) {
				protocolSalesType = null;
			}
			else {
				boolean rrdiNumberExist = aCustomerEO.getCustomerRrdiNumberCollection()
						.stream()
						.filter(BCcCustomerRrdiNumberEO::isActive)
						.anyMatch(e -> BCsObjectUtils.objectsEqual(e.getMarketMandant(), aMarketMandantEO));
				protocolSalesType = rrdiNumberExist ? null : BCnProtocolSalesType.INDIRECT;
			}

		}
		else if (BCnCustomerCareType.DEALER.equals(customerCareType)) {
			protocolSalesType = null;
		}
		else {
			throw new IllegalStateException("Unsupported customer care type [" + customerCareType + "]!");
		}

		List<BCcProtocolTypeEO> protocolTypeList = protocolDAO.getProtocolTypeList(
				aMarketMandantEO.getMarketMandantId(),
				aOriginTypeCollection,
				protocolLevel,
				protocolSalesType,
				aProtocolCarModelSetType,
				null,
				aProtocolValidSince,
				BCnProtocolBaseConditionState.getReleasedStateSet());

		return protocolTypeList;
	}

	@Override
	public List<String> resolveAvailableTcoCodeList(BCcProtocolBaseConditionEO aProtocolBaseConditionEO) {
		if (aProtocolBaseConditionEO == null) {
			return Collections.emptyList();
		}

		List<String> tcoCodeList = aProtocolBaseConditionEO.getProtocolBaseConditionTcoCollection().stream()
				.map(BCcProtocolBaseConditionTcoEO::getTcoCode)
				.collect(Collectors.toList());
		return tcoCodeList;
	}

	@Override
	public List<String> resolveAvailableCcbCodeList(
			BCcCustomerEO aCustomerEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCnProtocolBaseConditionCcbType aCcbType) {

		String customerCcbCode = aCustomerEO != null ? aCustomerEO.getCcbCode() : null;
		if (aProtocolBaseConditionEO == null) {
			if (customerCcbCode != null) {
				return List.of(customerCcbCode);
			}
			return Collections.emptyList();
		}

		BCnProtocolBaseConditionCcbUsageType ccbUsageType = aProtocolBaseConditionEO.getCcbUsageType();
		List<String> ccbCodeList = aProtocolBaseConditionEO.getProtocolBaseConditionCcbCollection().stream().filter(e ->
						BCnProtocolBaseConditionCcbUsageType.SHARED.equals(ccbUsageType) || BCsObjectUtils.objectsEqual(e.getCcbType(), aCcbType))
				.map(BCcProtocolBaseConditionCcbEO::getCcbCode)
				.distinct()
				.collect(Collectors.toList());

		if (ccbCodeList.isEmpty() && customerCcbCode != null) {
			return List.of(customerCcbCode);
		}

		return ccbCodeList;
	}

	@Override
	public String resolveDefaultTcoCode(
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			String aTcoCode) {

		String tcoCode = aTcoCode;
		List<String> availableTcoCodeList = resolveAvailableTcoCodeList(aProtocolBaseConditionEO);
		if (tcoCode == null || !availableTcoCodeList.contains(tcoCode)) {
			if (availableTcoCodeList.size() == 1) {
				tcoCode = availableTcoCodeList.get(0);
			}
			else {
				tcoCode = null;
			}
		}
		return tcoCode;
	}

	@Override
	public String resolveDefaultCashCcbCode(
			BCcCustomerEO aCustomerEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			String aCashCcbCode) {

		String cashCcbCode = aCashCcbCode;
		List<String> availableCashCcbCodeList = resolveAvailableCcbCodeList(
				aCustomerEO,
				aProtocolBaseConditionEO,
				BCnProtocolBaseConditionCcbType.CASH);
		if (cashCcbCode == null || !availableCashCcbCodeList.contains(cashCcbCode)) {
			if (availableCashCcbCodeList.size() == 1) {
				cashCcbCode = availableCashCcbCodeList.get(0);
			}
			else {
				cashCcbCode = null;
			}
		}
		return cashCcbCode;
	}

	@Override
	public String resolveDefaultLeaserCcbCode(
			BCcCustomerEO aCustomerEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			String aLeaserCcbCode, String aCashCcbCode) {

		String leaserCcbCode = aLeaserCcbCode;

		if (aProtocolBaseConditionEO == null
				|| BCnProtocolBaseConditionCcbUsageType.SHARED.equals(aProtocolBaseConditionEO.getCcbUsageType())) {
			return aCashCcbCode;
		}

		List<String> availableLeaserCcbCodeList = resolveAvailableCcbCodeList(
				aCustomerEO,
				aProtocolBaseConditionEO,
				BCnProtocolBaseConditionCcbType.LEASER);
		if (leaserCcbCode == null || !availableLeaserCcbCodeList.contains(leaserCcbCode)) {
			if (availableLeaserCcbCodeList.size() == 1) {
				leaserCcbCode = availableLeaserCcbCodeList.get(0);
			}
			else {
				leaserCcbCode = null;
			}
		}
		return leaserCcbCode;
	}

	@Override
	public List<BCnProtocolDealerAccessType> resolveAvailableProtocolDealerAccessTypeList(
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcProtocolEO aProtocolEO) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcProtocolTypeEO protocolTypeEO = aProtocolBaseConditionEO.getProtocolType();
		BCnProtocolLevel protocolLevel = protocolTypeEO.getProtocolLevel();
		BCnProtocolSalesType protocolSalesType = protocolTypeEO.getProtocolSalesType();

		if (BCnProtocolLevel.LOCAL.equals(protocolLevel)) {
			BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(protocolTypeEO.getMarketMandantId());

			if (systemConfigurationEO.isLocalProtocolAccessibleForAllDealers()) {
				return List.of(
						BCnProtocolDealerAccessType.ACCESSIBLE_FOR_ALL_DEALERS,
						BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS);
			}
			else {
				return List.of(BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS);
			}
		}
		else if (BCnProtocolLevel.NATIONAL.equals(protocolLevel) && BCnProtocolSalesType.INDIRECT.equals(protocolSalesType)) {
			BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(protocolTypeEO.getMarketMandantId());
			if (systemConfigurationEO.isNationalProtocolExportedAsLocal()) {

				boolean isProtocolExported = aProtocolEO != null && BCsCommonDaoUtils.isDataExported(aProtocolEO.getExternalProtocolCollection());
				if (isProtocolExported
						&& !BCnProtocolDealerAccessType.ACCESSIBLE_FOR_ALL_DEALERS.equals(aProtocolEO.getProtocolDealerAccessType())) {
					return List.of(
							BCnProtocolDealerAccessType.NOT_ACCESSIBLE,
							BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS);
				}
			}
		}
		else if (BCnProtocolLevel.NATIONAL.equals(protocolLevel) && BCnProtocolSalesType.CENTRALIZED.equals(protocolSalesType)) {
			return List.of(BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS);
		}

		List<BCnProtocolDealerAccessType> availableProtocolDealerAccessTypeList = List.of(
				BCnProtocolDealerAccessType.ACCESSIBLE_FOR_ALL_DEALERS,
				BCnProtocolDealerAccessType.NOT_ACCESSIBLE,
				BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS);

		return availableProtocolDealerAccessTypeList;
	}

	@Override
	public BCcProtocolBaseConditionCarModelEO createCustomProtocolBaseConditionCarModel(
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcCarModelEO aCarModelEO,
			BCcProtocolEO aProtocolEO,
			Integer aLastSortOrder) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		Integer sortOrder;
		if (aLastSortOrder == null) {
			sortOrder = protocolDAO.resolveMaximalProtocolBaseConditionCarModelSortOrder(aProtocolBaseConditionEO.getProtocolBaseConditionId());
			sortOrder = sortOrder == null ? 1 : sortOrder + 5;
		}
		else {
			sortOrder = aLastSortOrder + 5;
		}

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = new BCcProtocolBaseConditionCarModelEO();
		protocolBaseConditionCarModelEO.setProtocolBaseCondition(aProtocolBaseConditionEO);
		protocolBaseConditionCarModelEO.setCarModel(aCarModelEO);
		protocolBaseConditionCarModelEO.setProtocol(aProtocolEO);
		protocolBaseConditionCarModelEO.setActive(true);
		protocolBaseConditionCarModelEO.setSortOrder(sortOrder);

		protocolBaseConditionCarModelEO = protocolDAO.insertProtocolBaseConditionCarModel(protocolBaseConditionCarModelEO);

		return protocolBaseConditionCarModelEO;
	}

	@Override
	public BCnProtocolCarModelSelectionType resolveProtocolCarModelSelectionType(BCcProtocolBaseConditionEO aProtocolBaseConditionEO) {
		BCcCarModelSetEO carModelSetEO = aProtocolBaseConditionEO.getCarModelSet();
		if (carModelSetEO != null && BCnCarModelType.IMPORT.equals(carModelSetEO.getCarModelSetType())) {
			return BCnProtocolCarModelSelectionType.SPECIFIC;
		}
		else {
			return BCnProtocolCarModelSelectionType.MANUAL;
		}
	}

	@Override
	public void validateProtocolCustomer(BCcCustomerEO aCustomerEO, BCcProtocolEO aProtocolEO, Date aValidSince, Date aValidUntil) {
		Date referenceDate;
		if (aProtocolEO != null && aProtocolEO.getValidUntil() != null) {
			if (aProtocolEO.getValidUntil().compareTo(aValidUntil) >= 0) {
				return;
			}
			referenceDate = normalizeValidSince(aProtocolEO.getValidUntil(), 1);
		}
		else {
			referenceDate = aValidSince;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcCustomerRelationEO> customerRelationList = customerDAO.getCustomerRelationList(
				null,
				null,
				null,
				aCustomerEO.getCustomerId(),
				referenceDate,
				aValidUntil,
				BCnCustomerRelationKind.CUSTOMER_SUBSIDIARY);

		if (customerRelationList.isEmpty()) {
			return;
		}

		BCcCustomerRelationEO customerRelationEO = customerRelationList.get(0);
		BCcCustomerEO masterCustomerEO = customerRelationEO.getMasterCustomer();

		String formattedValidSince = BCsCommonUtils.formatShortDate(
				customerRelationEO.getValidSince(),
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		String formattedValidUntil = BCsCommonUtils.formatShortDate(
				customerRelationEO.getValidUntil(),
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		throw localizableException(
				BCsLocalizator.getText(
						BCrgPSAFSBundle.PROTOCOL_FACADE_CUSTOMERISSUBSIDIARY,
						masterCustomerEO.getCustomerCode(),
						masterCustomerEO.getCustomerLegalName(),
						formattedValidSince,
						formattedValidUntil),
				BCnMessageType.WARNING);
	}

	@Override
	public void validateProtocolReleasedState(
			BCiSessionUser aSessionUser,
			BCcProtocolEO aProtocolEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			boolean aProtocolStateChanged,
			boolean aIsProtocolRequest) {

		if (!BCsObjectUtils.objectsEqual(aProtocolEO.getProtocolBaseCondition(), aProtocolBaseConditionEO)) {
			throw validationException(
					BCsLocalizator.getText(
							BCrgPSAFSBundle.PROTOCOL_FACADE_PROTOCOLCANTBEACTIVATEDPROTOCOLBASECONDITIO),
					BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.PROTOCOL_STATE,
					BCnMessageType.WARNING);
		}

		List<String> invalidCarModelNameList = aProtocolEO.getProtocolCarModelCollection().stream()
				.filter(e -> !e.isDeleted())
				.filter(e -> e.getDiscount() == null)
				.map(e -> e.getProtocolBaseConditionCarModel().getCarModel().getCarModelName())
				.collect(Collectors.toList());
		if (!invalidCarModelNameList.isEmpty()) {
			throw localizableException(
					BCsLocalizator.getText(
							BCrgPSAFSBundle.PROTOCOL_FACADE_PROTOCOLCANTBEACTIVATEDINVALIDCARMODELS,
							invalidCarModelNameList),
					BCnMessageType.WARNING);
		}

		if (aProtocolStateChanged) {
			BCiCustomerSecurityResolver.BCiCustomerMandatoryFieldsStatus customerMandatoryFieldsStatus = customerSecurityResolver.resolveCustomerMandatoryFieldsStatus(
					aSessionUser,
					aProtocolEO.getCustomer().getCustomerId(),
					true);
			if (!customerMandatoryFieldsStatus.isValid()) {
				List<String> problemList = new ArrayList<>();
				appendProtocolCreationProblems(customerMandatoryFieldsStatus, problemList);

				String msg = aIsProtocolRequest
						? BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOL_RELEASEPROTOCOLREQUESTEXCEPTIONMSG)
						: BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOL_RELEASEPROTOCOLEXCEPTIONMSG);

				throw new BCxProtocolReleasingException(
						problemList,
						BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOL_RELEASEPROTOCOLEXCEPTIONTITLE),
						msg,
						BCnMessageType.ERROR);
			}
		}

	}

	@Override
	public void validateProtocolCancelledState(BCiSessionUser aSessionUser, BCcProtocolEO aProtocolEO) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcProtocolRequestEO> protocolRequestList = protocolDAO.getProtocolRequestList(
				null,
				aProtocolEO.getProtocolId(),
				null,
				null,
				null,
				Set.of(BCnProtocolRequestType.REQUEST_FOR_DISCOUNT, BCnProtocolRequestType.SOLICITATION),
				List.of(
						BCnProtocolRequestState.CREATED,
						BCnProtocolRequestState.WAITING,
						BCnProtocolRequestState.WAITING_FOR_FINANCE,
						BCnProtocolRequestState.APPROVED_BY_FINANCE,
						BCnProtocolRequestState.DENIED_BY_FINANCE),
				null,
				null,
				null,
				null);

		if (!protocolRequestList.isEmpty()) {
			throw localizableException(
					BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_FACADE_CANNOTCANCELLPROTOCOLWITHSOLICITATIONS),
					BCnMessageType.WARNING);
		}
	}

	@Override
	public void validateProtocolDatesAndPromoCodes(
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcProtocolEO aProtocolEO,
			Date aValidSince,
			Date aValidUntil,
			List<BCcDataId> aPromoCodeList,
			BCnPermissionLevel aValidSinceFieldPermissionLevel,
			BCnPermissionLevel aValidUntilFieldPermissionLevel,
			BCnPermissionLevel aPromoCodeFieldPermissionLevel,
			BCnPermissionLevel aPromoCodeDeletionPermissionLevel,
			List<String> aWarningList,
			boolean aStrictValidation,
			boolean aValidateOnlyChanges) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		validateValue(
				aValidSince,
				aProtocolEO == null ? null : aProtocolEO.getValidSince(),
				true,
				aValidSinceFieldPermissionLevel,
				BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.VALID_SINCE);

		validateValue(
				aValidUntil,
				aProtocolEO == null ? null : aProtocolEO.getValidUntil(),
				true,
				aValidUntilFieldPermissionLevel,
				BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.VALID_UNTIL);

		List<BCcDataId> originalPromoCodeList =
				aProtocolEO == null ? Collections.emptyList() : aProtocolEO.getProtocolPromoCodeCollection().stream()
						.map(BCcProtocolPromoCodeEO::getPromoCode)
						.map(BCcPromoCodeEO::getPromoCodeId)
						.collect(Collectors.toList());

		if (aPromoCodeList == null || aPromoCodeList.isEmpty()) {
			String message = BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOL_NOPROMOCODE);
			throw localizableException(message, null, BCnMessageType.WARNING);
		}
		validateValue(
				aPromoCodeList,
				originalPromoCodeList,
				true,
				aPromoCodeFieldPermissionLevel,
				BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.PROMO_CODE_LIST);

		if (aProtocolEO != null) {
			if (BCsObjectUtils.objectsEqual(aProtocolEO.getValidSince(), aValidSince)
					&& BCsObjectUtils.objectsEqual(aProtocolEO.getValidUntil(), aValidUntil)
					&& CollectionUtils.isEqualCollection(originalPromoCodeList, aPromoCodeList)
					/* We want to collect all warnings */
					&& aValidateOnlyChanges) {

				return;
			}
		}

		/* Data validation */

		if (aValidSince.after(aValidUntil)) {
			throw new BCxInvalidDataException("The \"valid since\" date has to be before \"valid until\" date!");
		}

		if (!BCnPermissionLevel.ENABLED.equals(aPromoCodeDeletionPermissionLevel)) {

			boolean somePromoCodeIsMissing = originalPromoCodeList.stream().anyMatch(aPromoCodeId -> !aPromoCodeList.contains(aPromoCodeId));
			if (somePromoCodeIsMissing) {
				String message = BCsLocalizator.getText(
						BCrgPSAFSBundle.PROTOCOL_FASADE_PROMOCODEISMISSING);
				throw validationException(
						BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.PROMO_CODE_LIST,
						message,
						BCnMessageType.ERROR);
			}
		}

		Set<BCcDataId> availablePromoCodeIdSet = aProtocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream()
				.map(BCcProtocolBaseConditionPromoCodeEO::getPromoCode)
				.map(BCcPromoCodeEO::getPromoCodeId)
				.collect(Collectors.toSet());

		String notSupportedPromoCodes = aPromoCodeList.stream()
				.filter(a -> !availablePromoCodeIdSet.contains(a))
				.map(a -> protocolDAO.getPromoCode(a, LockMode.NONE))
				.map(BCcPromoCodeEO::getPromoCode)
				.reduce("", (a, b) -> a + ", " + b);

		if (!notSupportedPromoCodes.isEmpty()) {
			String message = BCsLocalizator.getText(
					BCrgPSAFSBundle.PROTOCOL_FASADE_PROMOCODESNOTSUPPORTED,
					notSupportedPromoCodes);
			throw validationException(BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.PROMO_CODE_LIST, message, BCnMessageType.ERROR);
		}

		List<BCcProtocolEO> overlappedProtocolList;
		if (aCustomerEO == null) {
			overlappedProtocolList = Collections.emptyList();
		}
		else {
			overlappedProtocolList = resolveOverlappedProtocolList(
					aCustomerEO,
					aMarketMandantEO,
					aProtocolEO,
					aValidSince,
					aValidUntil,
					aPromoCodeList);
		}

		if (!overlappedProtocolList.isEmpty()) {
			String message = BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_FACADE_INVALIDPROTOCOLPROMOCODES);
			if (aStrictValidation) {
				throw localizableException(message, null, BCnMessageType.WARNING);
			}
			else if (aWarningList != null) {
				aWarningList.add(message);
			}
		}

		if (aProtocolEO != null) {
			Date minimalValidUntil = resolveProtocolMinimalValidUntil(aProtocolEO);
			if (minimalValidUntil != null) {
				if (aValidUntil.before(minimalValidUntil)) {
					String message = BCsLocalizator.getText(
							BCrgPSAFSBundle.PROTOCOL_FACADE_INVALIDPROTOCOLUNTILDATE,
							BCsCommonUtils.formatShortDate(minimalValidUntil, BCsLocaleContextHolder.getTimeZone(), BCsLocaleContextHolder.getLocale()));

					if (aStrictValidation) {
						throw localizableException(message, null, BCnMessageType.WARNING);
					}
					else if (aWarningList != null) {
						aWarningList.add(message);
					}
				}
			}
		}
	}

	/**
	 * Resolves the minimal end date for the protocol
	 *
	 * @param aProtocolEO the protocol
	 * @return the minimal end date for the protocol
	 */
	private Date resolveProtocolMinimalValidUntil(BCcProtocolEO aProtocolEO) {
		if (aProtocolEO == null) {
			return null;
		}

		BCnDataOriginType originType = aProtocolEO.getOriginType();
		if (originType.isMigration()) {
			return null;
		}

		BCnProtocolState protocolState = aProtocolEO.getProtocolState();
		if (!BCnProtocolState.ACTIVE.equals(protocolState) && !BCnProtocolState.EXPIRED.equals(protocolState)) {
			return null;
		}

		Date minimalEndDate = BCsCommonUtils.normalizeValidUntil(BCsDateTimeUtils.createCurrentDate());
		if (minimalEndDate.before(aProtocolEO.getValidUntil())) {
			return minimalEndDate;
		}
		else {
			return aProtocolEO.getValidUntil();
		}
	}

	@Override
	public Date resolveDefaultProtocolValidUntil(
			BCcCustomerEO aCustomerEO,
			BCcProtocolEO aProtocolEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			List<BCcDataId> aPromoCodeList,
			Date aValidSince,
			Date aPreferredValidUntil, boolean aIgnoreCurrentProtocolValidUntil) {

		Date defaultValidUntil;
		if (aProtocolEO != null && !aIgnoreCurrentProtocolValidUntil) {
			defaultValidUntil = aProtocolEO.getValidUntil();
		}
		else if (aPreferredValidUntil != null) {
			defaultValidUntil = aPreferredValidUntil;
		}
		else {
			defaultValidUntil = aProtocolBaseConditionEO.getValidUntil();
		}

		if (aCustomerEO == null) {
			return defaultValidUntil;
		}

		BCcProtocolTypeEO protocolTypeEO = aProtocolBaseConditionEO.getProtocolType();

		List<BCcProtocolEO> protocolList = resolveOverlappedProtocolList(
				aCustomerEO,
				protocolTypeEO.getMarketMandant(),
				aProtocolEO,
				aValidSince,
				defaultValidUntil,
				aPromoCodeList);

		if (protocolList.isEmpty()) {
			return defaultValidUntil;
		}

		Date minValidSince = protocolList.stream().map(BCcProtocolEO::getValidSince).min(Date::compareTo).orElseThrow(IllegalStateException::new);
		Date maxValidUntil = BCsCommonUtils.normalizeValidUntil(minValidSince, -1);

		if (maxValidUntil.before(defaultValidUntil)) {
			return maxValidUntil;
		}

		return defaultValidUntil;
	}

	@Override
	public void rejectProtocol(BCiSessionUser aSessionUser, BCiDataModificationContext aModificationContext, BCcProtocolEO aProtocolEO) {
		BCnProtocolState protocolState = aProtocolEO.getProtocolState();
		if (protocolState.isReleased()) {
			throw new IllegalStateException("Can not reject already release protocol!");
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcUserEO currentUserEO = systemDAO.getUser(aModificationContext.getModificationUserId(), LockMode.NONE);

		BCcProfitabilityStudyEO profitabilityStudyEO = aProtocolEO.getCurrentProfitabilityStudy();
		if (profitabilityStudyEO != null) {
			if (!BCnProfitabilityStudyState.VALIDATED.equals(profitabilityStudyEO.getState())) {
				protocolCoreService.invalidateCurrentProtocolProfitabilityStudy(aSessionUser, aModificationContext, aProtocolEO.getProtocolId());
			}
			else {
				getExternalSystemNotifier().notifyExternalSystem(
						BCnExternalSystemNotificationType.PROFITABILITY_STUDY_ACTIVATION,
						profitabilityStudyEO.getProfitabilityStudyId());
			}
		}
		protocolCoreService.invalidateCurrentProtocolFinancialApproval(aModificationContext, aProtocolEO.getProtocolId(), null);

		aProtocolEO.setChangedBy(currentUserEO);
		aProtocolEO.setChangedAt(aModificationContext.getModificationDate());

		aProtocolEO.setProtocolState(BCnProtocolState.CANCELED);

		aProtocolEO.setProtocolStateChangedBy(currentUserEO);
		aProtocolEO.setProtocolStateChangedAt(aModificationContext.getModificationDate());

		protocolCoreService.generateProtocolHistory(aProtocolEO.getProtocolId());

		getExternalSystemNotifier().notifyExternalSystem(
				BCnExternalSystemNotificationType.PROTOCOL_UPDATE,
				aProtocolEO.getProtocolId());
	}

	@Override
	public void terminateProtocol(
			BCiSessionUser aSessionUser,
			BCcProtocolEO aProtocolEO,
			Date aMaxValidUntil) {

		Date normalizeValidUntil = normalizeValidUntil(aMaxValidUntil);
		Date originalValidUntil = aProtocolEO.getValidUntil();
		BCnProtocolState originalProtocolState = aProtocolEO.getProtocolState();

		if (BCsObjectUtils.objectsEqual(originalValidUntil, normalizeValidUntil)) {
			return;
		}
		if (!normalizeValidUntil.before(originalValidUntil)) {
			throw new IllegalArgumentException("The valid until can not be greter then the original value!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		aProtocolEO.setChangedBy(modificationContext.getModificationUser());
		aProtocolEO.setChangedAt(modificationContext.getModificationDate());

		Date validSince = aProtocolEO.getValidSince();
		boolean rejectOpenProtocolChangeRequests;
		if (!validSince.before(normalizeValidUntil) || BCnProtocolState.IN_PROCESS.equals(originalProtocolState)) {
			rejectOpenProtocolChangeRequests = true;

			aProtocolEO.setProtocolState(BCnProtocolState.CANCELED);

			aProtocolEO.setProtocolStateChangedBy(modificationContext.getModificationUser());
			aProtocolEO.setProtocolStateChangedAt(modificationContext.getModificationDate());

			protocolCoreService.generateProtocolHistory(aProtocolEO.getProtocolId());
		}
		else {
			Date currentDate = BCsDateTimeUtils.createCurrentDate();
			rejectOpenProtocolChangeRequests = originalProtocolState.isReleased() && !currentDate.before(aProtocolEO.getValidSince());

			BCcCustomerEO customerEO = aProtocolEO.getCustomer();
			BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolEO.getProtocolBaseCondition();
			BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();

			List<BCcDataId> promoCodeList = aProtocolEO.getProtocolPromoCodeCollection().stream().map(e -> e.getPromoCode().getPromoCodeId()).collect(
					Collectors.toList());

			validateProtocolDatesAndPromoCodes(
					customerEO,
					protocolTypeEO.getMarketMandant(),
					protocolBaseConditionEO,
					aProtocolEO,
					validSince,
					normalizeValidUntil,
					promoCodeList,
					BCnPermissionLevel.HIDDEN,
					BCnPermissionLevel.ENABLED,
					BCnPermissionLevel.HIDDEN,
					BCnPermissionLevel.HIDDEN,
					null,
					false,
					true);

			aProtocolEO.setValidUntil(normalizeValidUntil);

			systemDAO.flush();

			updateProtocolPromoCodeList(aProtocolEO, promoCodeList, validSince, originalValidUntil);
			protocolCoreService.generateProtocolHistory(aProtocolEO.getProtocolId());

			protocolCoreService.updateProtocolValidityDependantData(
					modificationContext,
					aProtocolEO.getProtocolId(),
					originalProtocolState,
					validSince,
					originalValidUntil);
		}
		if (rejectOpenProtocolChangeRequests) {
			rejectOpenProtocolRequests(
					aSessionUser,
					modificationContext,
					aProtocolEO,
					BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOL_REJECTEDPROTOCOLFORCANCELLEDPROTOCOL));
		}

		externalSystemNotifier.notifyExternalSystem(BCnExternalSystemNotificationType.PROTOCOL_UPDATE, aProtocolEO.getProtocolId());
	}

	@Override
	public void terminateProtocolLeaser(
			BCiDataModificationContext aModificationContext,
			BCcProtocolLeaserEO aProtocolLeaserEO,
			Date aMaxValidUntil) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		Date normalizedValidUntil = normalizeValidUntil(aMaxValidUntil);
		Date effectiveValidSince = aProtocolLeaserEO.getEffectiveValidSince();
		Date effectiveValidUntil = aProtocolLeaserEO.getEffectiveValidUntil();

		if (!effectiveValidUntil.after(normalizedValidUntil)) {
			return;
		}

		boolean deleteProtocolLeaser = false;
		if (effectiveValidSince.after(normalizedValidUntil)) {
			aProtocolLeaserEO.setDeleted(true);
			if (!aProtocolLeaserEO.isExported()) {
				deleteProtocolLeaser = true;
			}
		}
		else {
			aProtocolLeaserEO.setValidSince(effectiveValidSince);
			aProtocolLeaserEO.setValidUntil(normalizeValidUntil(normalizedValidUntil));
		}

		protocolCoreService.generateProtocolLeaserHistory(aModificationContext, aProtocolLeaserEO.getProtocolLeaserId());
		protocolDAO.flush();

		customerCoreService.recalculateCustomerLeaserData(aProtocolLeaserEO.getCustomerLeaser().getCustomerLeaserId());
		if (deleteProtocolLeaser) {
			protocolDAO.deleteProtocolLeaser(aProtocolLeaserEO);
		}
		else {
			externalSystemNotifier.notifyExternalSystem(
					BCnExternalSystemNotificationType.PROTOCOL_LEASER_UPDATE,
					aProtocolLeaserEO.getProtocolLeaserId());
		}

	}

	@Override
	public List<BCcProtocolEO> resolveOverlappedProtocolList(
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO,
			BCcProtocolEO aProtocolEO,
			Date aValidSince,
			Date aValidUntil,
			List<BCcDataId> aPromoCodeList) {

		if (aPromoCodeList.isEmpty()) {
			return Collections.emptyList();
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		List<BCcProtocolEO> overlappedProtocolList = protocolDAO.getProtocolList(
				null,
				aMarketMandantEO.getMarketMandantId(),
				null,
				aCustomerEO.getCustomerId(),
				null,
				false,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				BCcDateRange.of(null, aValidUntil),
				BCcDateRange.of(aValidSince, null),
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				aPromoCodeList,
				null,
				null,
				null,
				null,
				null,
				BCnProtocolState.getValidStates());

		if (aProtocolEO != null) {
			overlappedProtocolList.remove(aProtocolEO);
		}

		return overlappedProtocolList;
	}

	@Override
	public boolean updateProtocolPromoCodeList(
			BCcProtocolEO aProtocolEO,
			List<BCcDataId> aPromoCodeIdList,
			Date aOldValidSince,
			Date aOldValidUntil) {

		/* Additional validation is done before in the validateProtocolDatesAndPromoCodes */

		boolean isPromoCodeChanged = protocolCoreService.updateProtocolPromoCodeList(
				aProtocolEO.getProtocolId(),
				aPromoCodeIdList,
				aOldValidSince,
				aOldValidUntil);

		return isPromoCodeChanged;
	}

	@Override
	public boolean updateProtocolBenefitList(
			BCiDataModificationContext aModificationContext,
			BCcProtocolEO aProtocolEO,
			List<BCiProtocolBenefitITO> aProtocolBenefitList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		boolean protocolBenefitListChanged = updateBenefitAssignmentList(
				aProtocolEO.getMarket(),
				aProtocolEO.getProtocolBenefitCollection(),
				aProtocolBenefitList,
				(aProtocolBenefitITO, aBenefitAssignmentEO) -> {
					boolean changed = updateValue(
							aProtocolBenefitITO.getDescription(),
							aBenefitAssignmentEO.getDescription(),
							aBenefitAssignmentEO::setDescription,
							false);
					if (changed) {
						protocolCoreService.generateProtocolBenefitHistory(aModificationContext, aBenefitAssignmentEO.getProtocolBenefitId(), false);
					}
					return changed;
				},
				(aProtocolBenefitITO, aBenefitEO) -> {
					BCcProtocolBenefitEO newProtocolBenefitEO = new BCcProtocolBenefitEO();
					newProtocolBenefitEO.setProtocol(aProtocolEO);
					newProtocolBenefitEO.setBenefit(aBenefitEO);
					newProtocolBenefitEO.setBenefitName(aProtocolBenefitITO.getBenefitName());
					newProtocolBenefitEO.setDescription(aProtocolBenefitITO.getDescription());

					protocolDAO.insertProtocolBenefit(newProtocolBenefitEO);

					protocolCoreService.generateProtocolBenefitHistory(aModificationContext, newProtocolBenefitEO.getProtocolBenefitId(), false);
					return newProtocolBenefitEO;
				},
				aProtocolBenefitEO -> {
					protocolCoreService.generateProtocolBenefitHistory(aModificationContext, aProtocolBenefitEO.getProtocolBenefitId(), true);
					protocolDAO.deleteProtocolBenefit(aProtocolBenefitEO);
				});

		return protocolBenefitListChanged;
	}

	@Override
	public boolean updateProtocolRequestBenefitList(
			BCiSessionUser aSessionUser,
			BCcProtocolRequestEO aProtocolRequestEO,
			List<BCiProtocolBenefitITO> aProtocolBenefitList) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		boolean benefitsChanged = updateBenefitAssignmentList(
				aProtocolRequestEO.getProtocol().getMarket(),
				aProtocolRequestEO.getProtocolRequestBenefitCollection(),
				aProtocolBenefitList,
				(aProtocolBenefitITO, aBenefitAssignmentEO) -> {
					boolean changed = updateValue(
							aProtocolBenefitITO.getDescription(),
							aBenefitAssignmentEO.getDescription(),
							aBenefitAssignmentEO::setDescription,
							false);
					if (aBenefitAssignmentEO.isDeleted()) {
						aBenefitAssignmentEO.setDeleted(false);
					}
					changed = updateValue(
							true,
							aBenefitAssignmentEO.getSelected(),
							aBenefitAssignmentEO::setSelected,
							changed);
					return changed;
				},
				(aProtocolBenefitITO, aBenefitEO) -> {
					BCcProtocolRequestBenefitEO protocolRequestBenefitEO = new BCcProtocolRequestBenefitEO();
					protocolRequestBenefitEO.setProtocolRequest(aProtocolRequestEO);
					protocolRequestBenefitEO.setBenefit(aBenefitEO);
					protocolRequestBenefitEO.setSelected(true);
					protocolRequestBenefitEO.setDescription(aProtocolBenefitITO.getDescription());
					protocolRequestBenefitEO.setBenefitName(aBenefitEO == null ? aProtocolBenefitITO.getBenefitName() : null);

					protocolDAO.insertProtocolRequestBenefit(protocolRequestBenefitEO);
					return protocolRequestBenefitEO;
				},
				aProtocolRequestBenefitEO -> {
					if (Boolean.TRUE.equals(aProtocolRequestBenefitEO.getCurrentSelected())) {
						aProtocolRequestBenefitEO.setSelected(null);
						aProtocolRequestBenefitEO.setDescription(null);
						aProtocolRequestBenefitEO.setDeleted(true);
					}
					else {
						protocolDAO.deleteProtocolRequestBenefit(aProtocolRequestBenefitEO);
					}
				});

		return benefitsChanged;
	}

	private <T extends BCiBenefitAssignmentEO> boolean updateBenefitAssignmentList(
			BCcMarketEO aMarketEO,
			Collection<T> aBenefitAssignmentCollection,
			List<BCiProtocolBenefitITO> aProtocolBenefitList,
			BiFunction<BCiProtocolBenefitITO, T, Boolean> aUpdateFunction,
			BiFunction<BCiProtocolBenefitITO, BCcBenefitEO, T> aInsertFunction,
			Consumer<T> aDeleteFunction) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		Map<BCcBenefitEO, T> benefitMap = new HashMap<>();
		Map<String, T> benefitNameMap = new HashMap<>();

		for (T benefitAssignmentEO : aBenefitAssignmentCollection) {
			BCcBenefitEO benefitEO = benefitAssignmentEO.getBenefit();
			if (benefitEO == null) {
				benefitNameMap.put(benefitAssignmentEO.getBenefitName(), benefitAssignmentEO);
			}
			else {
				benefitMap.put(benefitEO, benefitAssignmentEO);
			}
		}

		Set<BCcBenefitEO> usedBenefitSet = new HashSet<>();
		Set<String> usedBenefitNameSet = new HashSet<>();

		boolean benefitListChanged = false;

		for (BCiProtocolBenefitITO protocolBenefitITO : aProtocolBenefitList) {

			BCcDataId benefitId = protocolBenefitITO.getBenefitId();
			BCcBenefitEO benefitEO = benefitId == null ? null : systemDAO.getBenefit(benefitId, LockMode.NONE);

			validateProtocolBenefit(aMarketEO, benefitEO, protocolBenefitITO.getBenefitName(), usedBenefitSet, usedBenefitNameSet);

			T benefitAssignmentEO;
			if (benefitEO == null) {
				benefitAssignmentEO = benefitNameMap.remove(protocolBenefitITO.getBenefitName());
			}
			else {
				benefitAssignmentEO = benefitMap.remove(benefitEO);
			}

			boolean changed;
			if (benefitAssignmentEO != null) {
				changed = aUpdateFunction.apply(protocolBenefitITO, benefitAssignmentEO);
			}
			else {
				aInsertFunction.apply(protocolBenefitITO, benefitEO);
				changed = true;
			}

			if (changed) {
				benefitListChanged = true;
			}

			if (benefitEO != null) {
				usedBenefitSet.add(benefitEO);
			}
			else {
				usedBenefitNameSet.add(protocolBenefitITO.getBenefitName());
			}
		}

		if (!benefitMap.isEmpty() || !benefitNameMap.isEmpty()) {

			for (T protocolBenefitEO : benefitMap.values()) {
				aDeleteFunction.accept(protocolBenefitEO);
			}

			for (T protocolBenefitEO : benefitNameMap.values()) {
				aDeleteFunction.accept(protocolBenefitEO);
			}

			benefitListChanged = true;
		}

		return benefitListChanged;
	}

	private void validateProtocolBenefit(
			BCcMarketEO aMarketEO,
			BCcBenefitEO aBenefitEO,
			String aBenefitName,
			Set<BCcBenefitEO> aUsedBenefitSet,
			Set<String> aUsedBenefitNameSet) {

		if (aBenefitEO == null && StringUtils.isEmpty(aBenefitName)) {
			throw new IllegalArgumentException("The benefit definition can't be empty!");
		}
		if (aBenefitEO != null && aBenefitName != null) {
			throw new IllegalArgumentException("The benefit definition can be either selected or entered manually!");
		}

		if (aBenefitEO != null) {
			BCsFacadeValidationUtils.validateMarketContext(aMarketEO, aBenefitEO);

			if (aUsedBenefitSet.contains(aBenefitEO)) {
				String message = BCsLocalizator.getText(
						BCrgPSAFSBundle.PROTOCOL_FACADE_DUPLICATEBENEFIT,
						aBenefitEO.getBenefitName());
				throw localizableException(message, BCnMessageType.WARNING);
			}
		}
		else {
			if (StringUtils.isEmpty(aBenefitName)) {
				throw new IllegalArgumentException("The benefit name can't be empty!");
			}

			if (aUsedBenefitNameSet.contains(aBenefitName)) {
				String message = BCsLocalizator.getText(
						BCrgPSAFSBundle.PROTOCOL_FACADE_DUPLICATEBENEFIT,
						aBenefitName);
				throw localizableException(message, BCnMessageType.WARNING);
			}
		}
	}

	@Override
	public List<BCiProtocolBaseConditionCarModelOTO> resolveAvailableCarModelList(
			BCcProtocolEO aProtocolEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			boolean aOnlyOpenCarModels,
			boolean aOnlySignificantCarModels,
			boolean aOnlySelectableCarModels,
			boolean aLimitMaxCount,
			String aSearchPattern,
			Set<BCcDataId> aExcludedProtocolBaseConditionCarModelIdSet) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCnProtocolCarModelSelectionType protocolCarModelSelectionType = resolveProtocolCarModelSelectionType(aProtocolBaseConditionEO);

		List<BCcDataId> protocolBaseConditionIdList;
		Set<BCcDataId> excludedProtocolBaseConditionCarModelIdSet;
		Function<BCcProtocolBaseConditionCarModelEO, Boolean> resolveIsSelectable;

		boolean orderByCarModelSortOrder = false;
		if (BCnProtocolCarModelSelectionType.SPECIFIC.equals(protocolCarModelSelectionType) || aOnlySelectableCarModels) {

			protocolBaseConditionIdList = List.of(aProtocolBaseConditionEO.getProtocolBaseConditionId());

			excludedProtocolBaseConditionCarModelIdSet = aExcludedProtocolBaseConditionCarModelIdSet;

			resolveIsSelectable = cm -> true;
			orderByCarModelSortOrder = true;
		}
		else if (BCnProtocolCarModelSelectionType.MANUAL.equals(protocolCarModelSelectionType)) {
			if (aOnlyOpenCarModels || aOnlySignificantCarModels) {
				throw new IllegalArgumentException(
						"The flags aOnlyOpenCarModels and aOnlySignificantCarModels can't be used for the selection type ["
								+ protocolCarModelSelectionType + "]!");
			}

			BCcProtocolTypeEO protocolTypeEO = aProtocolBaseConditionEO.getProtocolType();

			List<BCcProtocolBaseConditionEO> protocolBaseConditionList = protocolDAO.getProtocolBaseConditionList(
					null,
					protocolTypeEO.getProtocolTypeId(),
					null,
					null,
					BCcDateRange.of(null, aProtocolEO.getValidUntil()),
					BCcDateRange.of(aProtocolEO.getValidSince(), null),
					null,
					null,
					null,
					null,
					null,
					null,
					BCnProtocolBaseConditionState.getReleasedStateSet(),
					null);

			protocolBaseConditionIdList = protocolBaseConditionList.stream()
					.map(BCcProtocolBaseConditionEO::getProtocolBaseConditionId)
					.collect(Collectors.toList());

			excludedProtocolBaseConditionCarModelIdSet = Collections.emptySet();

			resolveIsSelectable = cm -> cm.getProtocolBaseCondition().equals(aProtocolBaseConditionEO)
					&& !aExcludedProtocolBaseConditionCarModelIdSet.contains(cm.getProtocolBaseConditionCarModelId());
		}
		else {
			throw new IllegalStateException("Unknown protocol car model selection type [" + protocolCarModelSelectionType + "]!");
		}

		List<BCcProtocolBaseConditionCarModelEO> protocolBaseConditionCarModelList = protocolDAO.getProtocolBaseConditionCarModelList(
				null,
				null,
				protocolBaseConditionIdList,
				null,
				null,
				List.of(aProtocolEO.getProtocolId()),
				excludedProtocolBaseConditionCarModelIdSet,
				null,
				aOnlyOpenCarModels ? BCnCarModelAttributeState.OPEN : null,
				aOnlySignificantCarModels ? true : null,
				null,
				null,
				null,
				aSearchPattern,
				orderByCarModelSortOrder,
				aLimitMaxCount ? AVAILABLE_CAR_MODEL_LIST_MAX_COUNT : null);

		Map<BCcProtocolBaseConditionCarModelEO, BigDecimal> defaultDiscountMap =
				BCnProtocolCarModelSelectionType.MANUAL.equals(protocolCarModelSelectionType)
						? resolveDefaultDiscountMap(protocolBaseConditionCarModelList)
						: Collections.emptyMap();

		Stream<BCigdProtocolBaseConditionCarModelOTO> carModelStream = protocolBaseConditionCarModelList.stream()
				.map(protocolBaseConditionCarModelEO -> protocolBaseConditionTOHelper.fillProtocolBaseConditionCarModelOTO(
						new BCcgdProtocolBaseConditionCarModelOTO(),
						protocolBaseConditionCarModelEO,
						resolveProtocolBaseConditionCarModelName(
								protocolBaseConditionCarModelEO.getCarModel(),
								BCnProtocolCarModelSelectionType.SPECIFIC),
						defaultDiscountMap.get(protocolBaseConditionCarModelEO),
						resolveIsSelectable.apply(protocolBaseConditionCarModelEO)));
		if (!orderByCarModelSortOrder) {
			carModelStream = carModelStream.sorted(Comparator.comparing(BCiProtocolBaseConditionCarModelOTO::getCarModelName).thenComparing(
					BCiProtocolBaseConditionCarModelOTO::getValidSince));
		}

		List<BCiProtocolBaseConditionCarModelOTO> carModelOTOList = carModelStream.collect(Collectors.toList());
		return carModelOTOList;
	}

	private Map<BCcProtocolBaseConditionCarModelEO, BigDecimal> resolveDefaultDiscountMap(List<BCcProtocolBaseConditionCarModelEO> aProtocolBaseConditionCarModelList) {
		Map<BCcProtocolBaseConditionCarModelEO, BigDecimal> protocolBaseConditionCarModelBonusMap = aProtocolBaseConditionCarModelList.stream()
				.filter(e -> e.getDefaultDiscount() != null)
				.collect(Collectors.toMap(e -> e, BCcProtocolBaseConditionCarModelEO::getDefaultDiscount));

		return protocolBaseConditionCarModelBonusMap;
	}

	private String resolveProtocolBaseConditionCarModelName(
			BCcCarModelEO aCarModelEO,
			BCnProtocolCarModelSelectionType aProtocolCarModelSelectionType) {
		String text;
		if (BCnProtocolCarModelSelectionType.SPECIFIC.equals(aProtocolCarModelSelectionType)) {
			text = StringUtils.isNotEmpty(aCarModelEO.getCarModelVersionCode())
					? aCarModelEO.getCarModelVersionCode() + " " + aCarModelEO.getCarModelName()
					: aCarModelEO.getCarModelName();
		}
		else {
			text = aCarModelEO.getCarModelName();
		}

		return text;
	}

	@Override
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterProtocolTypeNameList(
			BCiMarketMandantCondition aMarketMandantCondition,
			String aSearchPattern) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		List<BCcProtocolTypeEO> protocolTypeList = protocolDAO.getProtocolTypeList(
				aMarketMandantCondition,
				null,
				null,
				aSearchPattern);

		List<BCiKeyValueOTO<String, String>> protocolTypeNameList = protocolTypeList.stream()
				.sorted(Comparator.comparing(BCcProtocolTypeEO::getProtocolTypeName))
				.map(e -> protocolBaseConditionTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getProtocolTypeName(),
						e.getProtocolTypeName()))
				.collect(Collectors.toList());

		return protocolTypeNameList;
	}

	@Override
	public List<BCiProtocolReportInfoItemOTO> resolveProtocolReportInfoList(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCnCustomerReportType aCustomerReportType,
			BCcCustomerEO aLeaserCustomerEO,
			BCcDataId aProtocolTypeId, Date aValidSince,
			Date aValidUntil,
			Function<BCcDataId, Boolean> aProtocolSelectionResolver) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCiProtocolSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				aSessionUser,
				aCustomerEO.getCustomerId(),
				null,
				false);

		BCcCustomerEO leaserCustomerEO;
		if (BCnCustomerReportType.CUSTOMER_LEASER.equals(aCustomerReportType)
				&& BCsObjectUtils.objectsEqual(aCustomerEO, aLeaserCustomerEO) && aCustomerEO.isLeaser()) {
			leaserCustomerEO = null;
		}
		else {
			leaserCustomerEO = aLeaserCustomerEO;
		}

		BCnProtocolState[] protocolStates = PROTOCOL_REPORT_SUPPORTED_PROTOCOL_STATES;
		if (protocolSecurityCondition.getProtocolStateList() != null) {
			protocolStates = Stream.of(protocolStates)
					.filter(e -> protocolSecurityCondition.getProtocolStateList().contains(e))
					.toArray(BCnProtocolState[]::new);
		}

		List<BCcProtocolEO> protocolList = protocolDAO.getProtocolList(
				protocolSecurityCondition.getMarketMandantCondition(),
				null,
				null,
				aCustomerEO.getCustomerId(),
				null,
				true,
				leaserCustomerEO != null ? leaserCustomerEO.getCustomerId() : null,
				protocolSecurityCondition.getIsConfidential(),
				protocolSecurityCondition.getDealerIdList(),
				null,
				null,
				protocolSecurityCondition.getProtocolFinancingTypeList(),
				protocolSecurityCondition.getProtocolLeaserTypeCollection(),
				BCcDateRange.of(null, aValidUntil),
				BCcDateRange.of(aValidSince, null),
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				aProtocolTypeId != null ? List.of(aProtocolTypeId) : null,
				null,
				null,
				null,
				null,
				protocolStates);

		List<BCiProtocolReportInfoItemOTO> protocolInfoList = protocolList.stream()
				.sorted(Comparator.comparing(BCcProtocolEO::getValidSince).reversed())
				.map(aProtocolEO -> {

					BCcDateRange validRange;
					if (leaserCustomerEO != null) {
						validRange = aProtocolEO.getProtocolLeaserCollection().stream()
								.filter(e -> BCsObjectUtils.objectsEqual(e.getCustomerLeaser().getLeaserCustomer(), aLeaserCustomerEO))
								.map(e -> BCcDateRange.of(e.getEffectiveValidSince(), e.getEffectiveValidUntil()))
								.filter(e -> aValidSince == null || !aValidSince.after(e.getEndDate()))
								.filter(e -> aValidUntil == null || !aValidUntil.before(e.getStartDate()))
								.min(Comparator.comparing(BCcDateRange::getStartDate))
								.orElse(null);

						if (validRange == null) {
							return null;
						}
					}
					else {
						validRange = BCcDateRange.of(aProtocolEO.getValidSince(), aProtocolEO.getValidUntil());
					}

					Date maximalCustomerReportDocumentCreateDate = customerDAO.getMaximalCustomerReportDocumentCreatedAt(
							aCustomerReportType,
							aLeaserCustomerEO != null ? aLeaserCustomerEO.getCustomerId() : null,
							aProtocolEO.getProtocolId(),
							null);
					BCnProtocolReportState protocolReportState = BCnProtocolReportState.NOT_GENERATED;
					if (maximalCustomerReportDocumentCreateDate != null) {
						protocolReportState = BCnProtocolReportState.GENERATED;

						BCcProtocolHistoryEO lastProtocolHistoryEO = aProtocolEO.getLastProtocolHistory();

						if (lastProtocolHistoryEO != null) {
							Stream<BCcOutdatedData<? extends BCcCommonPersistentEO>> outdatedDataStream =
									Stream.of(
											new BCcOutdatedData<>(
													lastProtocolHistoryEO.getProtocolCarModelHistoryCollection(),
													BCcProtocolCarModelHistoryEO::getChangedAt),
											new BCcOutdatedData<>(
													lastProtocolHistoryEO.getProtocolBenefitHistoryCollection(),
													BCcProtocolBenefitHistoryEO::getChangedAt),
											new BCcOutdatedData<>(
													lastProtocolHistoryEO.getProtocolDealerAccessHistoryCollection(),
													BCcProtocolDealerAccessHistoryEO::getChangedAt),
											new BCcOutdatedData<>(
													lastProtocolHistoryEO.getProtocolLeaserHistoryCollection(),
													BCcProtocolLeaserHistoryEO::getChangedAt));

							if (lastProtocolHistoryEO.getChangedAt().compareTo(maximalCustomerReportDocumentCreateDate) >= 0
									|| outdatedDataStream.anyMatch(e -> isOutdated(maximalCustomerReportDocumentCreateDate, e))) {
								protocolReportState = BCnProtocolReportState.OUTDATED;
							}
						}
					}

					return protocolTOHelper.fillProtocolReportInfoItemOTO(
							new BCcgdProtocolReportInfoItemOTO(),
							aProtocolEO,
							validRange,
							protocolReportState,
							aProtocolSelectionResolver.apply(aProtocolEO.getProtocolId()));
				})
				.filter(Objects::nonNull)
				.collect(Collectors.toList());

		return protocolInfoList;
	}

	private <H> boolean isOutdated(Date aMaximalCustomerReportDocumentCreateDate, BCcOutdatedData<H> aOutdatedData) {

		return aOutdatedData.getProtocolItemCollection().stream()
				.map(aHistoryItem -> aOutdatedData.getChangeDate().apply(aHistoryItem))
				.filter(Objects::nonNull)
				.anyMatch(aChangeDate -> aChangeDate.compareTo(aMaximalCustomerReportDocumentCreateDate) >= 0);
	}

	@Override
	public BCiProtocolReportDataOTO resolveProtocolReportData(
			BCiSessionUser aSessionUser,
			BCcMarketEO aTemplateMarketEO,
			BCcLanguageEO aLanguageEO,
			Locale aReportLocale,
			Locale aReportFormattingLocale,
			BCcProtocolEO aProtocolEO,
			BCcCustomerEO aLeaserCustomerEO,
			Date aValidSince,
			Date aValidUntil,
			boolean aIsValidityPeriodFilterUsedForCarModels) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcDataId userId = protocolCoreService.resolveProtocolOwner(aProtocolEO.getProtocolId());
		BCcUserEO userEO = userId != null ? systemDAO.getUser(userId, LockMode.NONE) : null;

		BCcProtocolLeaserEO protocolLeaserEO;
		if (aLeaserCustomerEO != null) {
			protocolLeaserEO = aProtocolEO.getProtocolLeaserCollection().stream()
					.filter(e -> BCsObjectUtils.objectsEqual(e.getCustomerLeaser().getLeaserCustomer(), aLeaserCustomerEO))
					.findFirst()
					.orElse(null);
		}
		else {
			protocolLeaserEO = null;
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		List<BCcProtocolCarModelEO> protocolCarModelList = protocolDAO.getProtocolCarModelList(
				aProtocolEO.getProtocolId(),
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				false);
		List<BCcProtocolCarModelEO> sortedProtocolCarModelList = resolveSortedProtocolCarModelList(protocolCarModelList);

		AtomicBoolean isValidityPeriodFilterUsedForCarModels = new AtomicBoolean(false);
		List<BCiProtocolCarModelReportItemOTO> protocolCarModelReportList = sortedProtocolCarModelList.stream()
				.filter(e -> !e.isDeleted())
				.map(aProtocolCarModelEO -> {
					BCcDateRange validityRange = BCcDateRange.of(aProtocolCarModelEO.getValidSince(), aProtocolCarModelEO.getValidUntil());

					if (protocolLeaserEO != null) {
						/* The car model has to be within the validity period in case of the leaser report (PSAFSI-1473) */
						validityRange = BCsCommonUtils.resolveIntersection(
								validityRange,
								BCcDateRange.of(protocolLeaserEO.getEffectiveValidSince(), protocolLeaserEO.getEffectiveValidUntil()));
						if (validityRange == null) {
							return null;
						}
					}

					if (aIsValidityPeriodFilterUsedForCarModels) {
						if (aValidSince != null || aValidUntil != null) {
							BCcDateRange effectiveValidityRange = BCsCommonUtils.resolveIntersection(
									validityRange,
									BCcDateRange.of(aValidSince, aValidUntil));
							isValidityPeriodFilterUsedForCarModels.set(
									isValidityPeriodFilterUsedForCarModels.get() || !BCsObjectUtils.objectsEqual(effectiveValidityRange, validityRange));
							validityRange = effectiveValidityRange;
							if (validityRange == null) {
								return null;
							}
						}
					}

					BCigdProtocolCarModelReportItemOTO protocolCarModelReportItemOTO = protocolTOHelper.fillProtocolCarModelReportItemOTO(
							new BCcgdProtocolCarModelReportItemOTO(),
							aProtocolCarModelEO,
							validityRange,
							aReportFormattingLocale);
					return protocolCarModelReportItemOTO;
				})
				.filter(Objects::nonNull)
				.collect(Collectors.toList());

		List<BCiProtocolDealerReportItemOTO> protocolDealerReportList = aProtocolEO.getProtocolDealerAccessCollection().stream()
				.filter(e -> !e.isDeleted())
				.filter(BCcProtocolDealerAccessEO::isParticularDealer)
				.map(e -> protocolTOHelper.fillProtocolDealerReportItemOTO(new BCcgdProtocolDealerReportItemOTO(), e, aReportFormattingLocale))
				.collect(Collectors.toList());
		List<BCiProtocolBuybackReportItemOTO> protocolBuybackReportList = protocolCarModelList.stream()
				.filter(e -> !e.isDeleted())
				.collect(Collectors.groupingBy(a -> a.getProtocolBaseConditionCarModel().getCarModel()))
				.entrySet().stream()
				.sorted(Comparator.comparing((Map.Entry<BCcCarModelEO, List<BCcProtocolCarModelEO>> e) -> e.getKey().getCarModelName()))
				.map((Function<Map.Entry<BCcCarModelEO, List<BCcProtocolCarModelEO>>, List<BCiProtocolBuybackReportItemOTO>>) a -> {

					List<BCcProfitabilityStudyCarModelEO> profitabilityStudyCarModelList = a.getValue().stream()
							.sorted(Comparator.comparing(BCcProtocolCarModelEO::getValidSince))
							.map(BCcProtocolCarModelEO::getProfitabilityStudyCarModel)
							.filter(Objects::nonNull)
							.collect(Collectors.toList());

					String carModelDescription = a.getKey().getCarModelDescription();

					if (profitabilityStudyCarModelList.isEmpty()) {
						return Collections.singletonList(protocolTOHelper.fillProtocolBuybackReportItemOTO(
								new BCcgdProtocolBuybackReportItemOTO(),
								carModelDescription,
								null,
								null));
					}

					List<BCiProtocolBuybackReportItemOTO> result = new ArrayList<>();
					for (BCcProfitabilityStudyCarModelEO profitabilityStudyCarModelEO : profitabilityStudyCarModelList) {
						result.add(protocolTOHelper.fillProtocolBuybackReportItemOTO(
								new BCcgdProtocolBuybackReportItemOTO(),
								carModelDescription,
								profitabilityStudyCarModelEO.getMinimalRetentionInMonths(),
								profitabilityStudyCarModelEO.getMaximalMileage()));
						carModelDescription = null;
					}
					return result;
				})
				.flatMap(List::stream)
				.collect(Collectors.toList());
		List<BCiProtocolLeaserReportItemOTO> protocolLeaserReportList = aProtocolEO.getProtocolLeaserCollection().stream()
				.filter(e -> !e.isDeleted())
				.map(e -> protocolTOHelper.fillProtocolLeaserReportItemOTO(new BCcgdProtocolLeaserReportItemOTO(), e, aReportFormattingLocale))
				.collect(Collectors.toList());
		List<BCiProtocolBenefitReportItemOTO> protocolBenefitReportList = aProtocolEO.getProtocolBenefitCollection().stream()
				.map(e -> protocolTOHelper.fillProtocolBenefitReportItemOTO(new BCcgdProtocolBenefitReportItemOTO(), e))
				.collect(Collectors.toList());
		List<BCiProtocolCarModelDiscountReportItemOTO> protocolCarModelDiscountReportList = sortedProtocolCarModelList.stream()
				.filter(e -> !e.isDeleted())
				.filter(e -> e.getDiscountType() != null)
				.map(e -> {

					List<BCiProtocolCarModelOptionReportItemOTO> protocolCarModelOptionList = e.getProtocolCarModelOptionCollection().stream()
							.map(o -> protocolTOHelper.fillProtocolCarModelOptionReportItemOTO(new BCcgdProtocolCarModelOptionReportItemOTO(), o))
							.collect(Collectors.toList());

					BigDecimal discount;
					boolean isDiscountWithOptions;
					if (BCnDiscountType.DISCOUNT_WITHOUT_OPTIONS.equals(e.getDiscountType())) {
						discount = BigDecimal.ZERO;
						isDiscountWithOptions = false;
					}
					else if (BCnDiscountType.DISCOUNT_WITH_OPTIONS.equals(e.getDiscountType())) {
						discount = e.getDiscount();
						isDiscountWithOptions = true;
					}
					else {
						throw new IllegalStateException("Unknown discount type [" + e.getDiscountType() + "]!");
					}

					return protocolTOHelper.fillProtocolCarModelDiscountReportItemOTO(
							new BCcgdProtocolCarModelDiscountReportItemOTO(),
							e,
							discount,
							isDiscountWithOptions,
							protocolCarModelOptionList);
				})
				.collect(Collectors.toList());

		BCcDateRange validityRange = BCcDateRange.of(aProtocolEO.getValidSince(), aProtocolEO.getValidUntil());
		if (protocolLeaserEO != null) {
			validityRange = BCsCommonUtils.resolveIntersection(
					validityRange,
					BCcDateRange.of(protocolLeaserEO.getEffectiveValidSince(), protocolLeaserEO.getEffectiveValidUntil()));
		}

		String promoCodes = aProtocolEO.getProtocolPromoCodeCollection().stream()
				.map(e -> e.getPromoCode().getPromoCode())
				.sorted(Comparator.naturalOrder()).collect(Collectors.joining(", "));

		BCcUserEO currentUserEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

		boolean withDiscounts = protocolCarModelDiscountReportList.stream().anyMatch(a -> !a.getProtocolCarModelOptionList().isEmpty());

		Boolean isDiscountWithOptions = null;
		if (!withDiscounts) {
			boolean protocolWithOptions = protocolCarModelDiscountReportList.stream()
					.anyMatch(BCiProtocolCarModelDiscountReportItemOTO::getIsDiscountWithOptions);

			boolean protocolWithoutOptions = protocolCarModelDiscountReportList.stream()
					.anyMatch(protocolCarModelDiscountReportItemOTO -> !protocolCarModelDiscountReportItemOTO.getIsDiscountWithOptions());

			isDiscountWithOptions =
					protocolWithOptions ? (protocolWithoutOptions ? null : true) : (protocolWithoutOptions ? false : null);
		}

		BCiProtocolReportDataOTO protocolReportDataOTO = protocolTOHelper.fillProtocolReportDataOTO(
				new BCcgdProtocolReportDataOTO(),
				aTemplateMarketEO,
				aLanguageEO,
				aReportLocale,
				aReportFormattingLocale,
				aProtocolEO,
				validityRange,
				aLeaserCustomerEO,
				userEO,
				currentDate,
				currentUserEO,
				promoCodes,
				isDiscountWithOptions,
				isValidityPeriodFilterUsedForCarModels.get(),
				aValidSince,
				aValidUntil,
				protocolCarModelReportList,
				protocolDealerReportList,
				protocolBuybackReportList,
				protocolLeaserReportList,
				protocolBenefitReportList,
				protocolCarModelDiscountReportList);

		return protocolReportDataOTO;
	}

	private List<BCcProtocolCarModelEO> resolveSortedProtocolCarModelList(List<BCcProtocolCarModelEO> aProtocolCarModelList) {

		Map<BCcCarModelSetEO, Map<BCcDataId, Integer>> carModelSetItemSortOrderCache = new HashMap<>();

		List<BCcProtocolCarModelEO> protocolCarModelList = aProtocolCarModelList.stream()
				.map(protocolCarModelEO -> {
					final BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolCarModelEO.getProtocolBaseConditionCarModel();
					BCcCarModelSetEO carModelSetEO = protocolBaseConditionCarModelEO.getProtocolBaseCondition().getCarModelSet();

					BCcCarModelEO carModelEO = protocolBaseConditionCarModelEO.getCarModel();
					Integer carModelSetItemSortOrder = resolveCarModelSetItemSortOrder(
							protocolBaseConditionCarModelEO,
							carModelSetItemSortOrderCache);

					String carModelSetCode;
					int sortOrderNumber;
					if (carModelSetItemSortOrder == null) {
						carModelSetCode = null;
						sortOrderNumber = Integer.MAX_VALUE;
					}
					else {
						carModelSetCode = carModelSetEO.getCarModelSetCode();
						sortOrderNumber = carModelSetItemSortOrder;
					}

					return Pair.of(
							protocolCarModelEO,
							new ImmutableTriple<>(carModelSetCode, sortOrderNumber, carModelEO.getCarModelName()));
				})
				.sorted(Comparator.comparing(
								(Function<Pair<BCcProtocolCarModelEO, ImmutableTriple<String, Integer, String>>, String>) pair -> pair.getValue().getLeft(),
								Comparator.nullsLast(Comparator.naturalOrder()))
						.thenComparing(pair -> pair.getValue().getMiddle())
						.thenComparing(pair -> pair.getValue().getRight()))
				.map(Pair::getKey)
				.collect(Collectors.toList());
		return protocolCarModelList;
	}

	private Integer resolveCarModelSetItemSortOrder(
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
			Map<BCcCarModelSetEO, Map<BCcDataId, Integer>> aCarModelSetItemSortOrderCache) {
		if (aProtocolBaseConditionCarModelEO.getProtocol() != null) {
			return null;
		}
		BCcCarModelSetEO carModelSetEO = aProtocolBaseConditionCarModelEO.getProtocolBaseCondition().getCarModelSet();
		if (carModelSetEO == null) {
			return null;
		}

		BCcCarModelEO carModelEO = aProtocolBaseConditionCarModelEO.getCarModel();
		Map<BCcDataId, Integer> carModelSetItemMap = aCarModelSetItemSortOrderCache.get(carModelSetEO);
		if (carModelSetItemMap != null) {
			return carModelSetItemMap.get(carModelEO.getCarModelId());
		}

		carModelSetItemMap = carModelSetEO.getCarModelSetItemCollection().stream().collect(Collectors.toMap(
				aCarModelSetItemEO -> aCarModelSetItemEO.getCarModel().getCarModelId(),
				BCcCarModelSetItemEO::getSortOrder));
		aCarModelSetItemSortOrderCache.put(carModelSetEO, carModelSetItemMap);

		return carModelSetItemMap.get(carModelEO.getCarModelId());
	}

	@Override
	public BCiProtocolCarModelVersionReportDataOTO resolveProtocolCarModelVersionReportData(
			List<BCcDataId> aProtocolIdList,
			BCcCustomerEO aLeaserCustomerEO,
			Date aValidSince,
			Date aValidUntil) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		List<BCcProtocolEO> protocolList = aProtocolIdList.stream()
				.map(e -> protocolDAO.getProtocol(e, LockMode.NONE))
				.sorted(Comparator.comparing((Function<BCcProtocolEO, BCnMandant>) aProtocolEO -> aProtocolEO.getMandant().getMandant())
						.thenComparing(Comparator.comparing(BCcProtocolEO::getValidSince).reversed()))
				.collect(Collectors.toList());

		List<BCiProtocolCarModelVersionReportItemOTO> reportItemOTOList = new ArrayList<>();
		for (BCcProtocolEO protocolEO : protocolList) {
			for (BCcProtocolCarModelEO protocolCarModelEO : protocolEO.getProtocolCarModelCollection()) {
				if (protocolCarModelEO.isDeleted()) {
					continue;
				}

				BCcCarModelEO carModelEO = protocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel();

				for (BCcCarModelVersionEO carModelVersionEO : carModelEO.getCarModelVersionCollection()) {
					BCcExternalCarModelVersionEO externalCarModelVersionEO = carModelVersionEO.getExternalCarModelVersion();
					BCnCarModelAttributeState state = externalCarModelVersionEO.getState();
					if (!BCnCarModelAttributeState.OPEN.equals(state) && !BCnCarModelAttributeState.DEPRECATED.equals(state)) {
						continue;
					}
					reportItemOTOList.add(protocolTOHelper.fillProtocolCarModelVersionReportItemOTO(
							new BCcgdProtocolCarModelVersionReportItemOTO(),
							protocolCarModelEO,
							carModelVersionEO
					));
				}
			}
		}

		return protocolTOHelper.fillProtocolCarModelVersionReportDataOTO(
				new BCcgdProtocolCarModelVersionReportDataOTO(),
				aLeaserCustomerEO,
				reportItemOTOList);
	}

	@Override
	public void processProtocols(
			BCiSessionUser aSessionUser,
			BCcDataId aDocumentId,
			Consumer<BCcProtocolEO> aProtocolConsumer,
			BCcProcessTask<?> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		Pair<BCiProtocolSecurityCondition, byte[]> initData = getTransactionalConcurrencyMediator().execute(
				() -> {
					BCiProtocolSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
							aSessionUser,
							null,
							null,
							false);

					BCcDocumentEO documentEO = resourceDAO.getDocument(aDocumentId);
					byte[] resourceData = BCsCommonDaoUtils.decodeResourceBinaryData(documentEO.getResourceData());
					return Pair.of(protocolSecurityCondition, resourceData);
				},
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Protocol notification - document loading");

		byte[] byteArray = initData.getRight();
		BCiProtocolSecurityCondition protocolSecurityCondition = initData.getLeft();

		try (ByteArrayInputStream inputStream = new ByteArrayInputStream(byteArray)) {

			protocolCodeParser.parse(inputStream, (aProtocolCodeList) -> getTransactionalConcurrencyMediator().execute(
					() -> {
						List<BCcProtocolEO> protocolList = protocolDAO.getProtocolList(
								protocolSecurityCondition.getMarketMandantCondition(),
								null,
								null,
								null,
								null,
								null,
								null,
								protocolSecurityCondition.getIsConfidential(),
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								aProtocolCodeList,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null);

						protocolList.forEach(aProtocolConsumer);
					},
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Car selection"), 100);
		}
		catch (IOException aE) {
			throw new IllegalStateException("Something happened during reading excel document");
		}

	}

	@Override
	public BCcProtocolRequestEO createProtocolRequest(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			BCcProtocolEO aProtocolEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCnProtocolRequestType aProtocolRequestType,
			Date aValidSince) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcMonthYear monthYear = BCsDateTimeUtils.createMonthYearOfDate(
				aValidSince,
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		String protocolRequestCode = getBusinessCodeGeneratorProvider().generateProtocolRequestCode(
				aProtocolEO.getMarketMandant().getMarketMandantId(),
				monthYear.getYear(),
				monthYear.getMonth());

		BCnProtocolRequestResponsibleUserGroup responsibleUserGroup = protocolCoreService.resolveProtocolRequestResponsibleUserGroup(
				aProtocolEO.getProtocolId(), aSessionUser.getUserId());

		BCcProtocolRequestEO protocolRequestEO = new BCcProtocolRequestEO();
		protocolRequestEO.setProtocol(aProtocolEO);
		protocolRequestEO.setProtocolRequestCode(protocolRequestCode);
		protocolRequestEO.setProtocolRequestType(aProtocolRequestType);
		protocolRequestEO.setDealer(null);
		protocolRequestEO.setProtocolBaseCondition(aProtocolBaseConditionEO);
		protocolRequestEO.setCurrentProfitabilityStudy(null);
		protocolRequestEO.setValidSince(aValidSince);
		protocolRequestEO.setValidUntil(aProtocolEO.getValidUntil());
		protocolRequestEO.setProtocolRequestState(BCnProtocolRequestState.CREATED);
		protocolRequestEO.setProtocolRequestStateChangedBy(aModificationContext.getModificationUser());
		protocolRequestEO.setProtocolRequestStateChangedAt(aModificationContext.getModificationDate());
		protocolRequestEO.setResponsibleUserGroup(responsibleUserGroup);
		protocolRequestEO.setOriginalValidSince(aValidSince);
		protocolRequestEO.setCreatedBy(aModificationContext.getModificationUser());
		protocolRequestEO.setCreatedAt(aModificationContext.getModificationDate());
		protocolRequestEO.setChangedBy(aModificationContext.getModificationUser());
		protocolRequestEO.setChangedAt(aModificationContext.getModificationDate());

		protocolDAO.insertProtocolRequest(protocolRequestEO);

		protocolCoreService.updateProtocolRequest(protocolRequestEO.getProtocolRequestId(), true);

		if (protocolRequestEO.isProtocolDataChanged()) {
			protocolRequestEO.setProtocolRequestState(BCnProtocolRequestState.WAITING);
		}

		protocolCoreService.generateProtocolRequestStateHistory(aModificationContext, protocolRequestEO.getProtocolRequestId());

		getExternalSystemNotifier().notifyExternalSystem(
				BCnExternalSystemNotificationType.PROTOCOL_REQUEST_STATE_UPDATE,
				protocolRequestEO.getProtocolRequestId());

		aProtocolEO.setForceDirty(true);

		return protocolRequestEO;
	}

	@Override
	public void rejectOpenProtocolRequests(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			BCcProtocolEO aProtocolEO) {
		rejectOpenProtocolRequests(
				aSessionUser,
				aModificationContext,
				aProtocolEO,
				BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_OPENREQUESTREJECTED));
	}

	private void rejectOpenProtocolRequests(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			BCcProtocolEO aProtocolEO,
			String aComment) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcProtocolRequestEO> protocolRequestList = protocolDAO.getProtocolRequestList(
				null,
				aProtocolEO.getProtocolId(),
				null,
				null,
				null,
				null,
				BCnProtocolRequestState.getOpenStateSet(),
				null,
				null,
				null,
				null);
		protocolRequestList.forEach(e -> rejectProtocolRequest(
				aSessionUser,
				aModificationContext,
				e,
				aComment));

	}

	private void rejectProtocolRequest(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			BCcProtocolRequestEO aProtocolRequestEO,
			String aComment) {

		aProtocolRequestEO.setChangedBy(aModificationContext.getModificationUser());
		aProtocolRequestEO.setChangedAt(aModificationContext.getModificationDate());
		aProtocolRequestEO.setProtocolRequestState(BCnProtocolRequestState.REJECTED);
		aProtocolRequestEO.setProtocolRequestStateChangedBy(aModificationContext.getModificationUser());
		aProtocolRequestEO.setProtocolRequestStateChangedAt(aModificationContext.getModificationDate());

		if (StringUtils.isNotEmpty(aComment)) {
			String newComment = BCsCommonUtils.concatenateValues(
					"\n",
					aComment,
					aProtocolRequestEO.getComment());
			aProtocolRequestEO.setComment(newComment);
		}

		aProtocolRequestEO.getProtocolRequestCarModelCollection().stream()
				.filter(e -> BCnProtocolRequestCarModelState.PENDING.equals(e.getState()))
				.forEach(e -> e.setState(BCnProtocolRequestCarModelState.REJECTED));

		protocolCoreService.generateProtocolRequestStateHistory(aModificationContext, aProtocolRequestEO.getProtocolRequestId());

		BCcProfitabilityStudyEO profitabilityStudyEO = aProtocolRequestEO.getCurrentProfitabilityStudy();
		if (profitabilityStudyEO != null && !BCnProfitabilityStudyState.VALIDATED.equals(profitabilityStudyEO.getState())) {
			protocolCoreService.invalidateCurrentProtocolRequestProfitabilityStudy(
					aSessionUser,
					aModificationContext,
					aProtocolRequestEO.getProtocolRequestId());
		}
		BCcFinancialApprovalEO financialApprovalEO = aProtocolRequestEO.getCurrentFinancialApproval();
		if (financialApprovalEO != null && financialApprovalEO.getFinancialApprovalState().isOpen()) {
			protocolCoreService.invalidateCurrentProtocolRequestFinancialApproval(
					aModificationContext,
					aProtocolRequestEO.getProtocolRequestId(),
					null);
		}
		getExternalSystemNotifier().notifyExternalSystem(
				BCnExternalSystemNotificationType.PROTOCOL_REQUEST_STATE_UPDATE,
				aProtocolRequestEO.getProtocolRequestId());
	}

	@Override
	public Date resolveProtocolRequestProtocolMinimalValidSince(BCcProtocolRequestEO aProtocolRequestEO) {
		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolRequestEO.getProtocol().getProtocolBaseCondition();
		return protocolBaseConditionEO.getValidSince();
	}

	@Override
	public Date resolveProtocolRequestProtocolMaximalValidSince(BCcProtocolRequestEO aProtocolRequestEO) {

		BCcProtocolEO protocolEO = aProtocolRequestEO.getProtocol();
		if (protocolEO.getProtocolState().isReleased()) {
			Date currentDate = BCsDateTimeUtils.createCurrentDate();
			if (currentDate.compareTo(protocolEO.getValidSince()) >= 0) {
				return protocolEO.getValidSince();
			}
		}

		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolRequestEO.getProtocol().getProtocolBaseCondition();
		return protocolBaseConditionEO.getValidUntil();
	}

	@Override
	public void validateProtocolRequestProtocolData(
			BCiSessionUser aSessionUser,
			BCcProtocolRequestEO aProtocolRequestEO,
			Date aValidSince,
			Date aValidUntil,
			List<BCcDataId> aPromoCodeIdList) {

		BCcProtocolEO protocolEO = aProtocolRequestEO.getProtocol();

		Date protocolMinimalValidSince = resolveProtocolRequestProtocolMinimalValidSince(aProtocolRequestEO);
		Date protocolMaximalValidSince = resolveProtocolRequestProtocolMaximalValidSince(aProtocolRequestEO);

		if (protocolMinimalValidSince != null && aValidSince.before(protocolMinimalValidSince)) {

			String formattedValidSince = BCsCommonUtils.formatShortDate(
					aValidSince,
					BCsLocaleContextHolder.getTimeZone(),
					BCsLocaleContextHolder.getLocale());

			String formattedMinimalValidSince = BCsCommonUtils.formatShortDate(
					protocolMinimalValidSince,
					BCsLocaleContextHolder.getTimeZone(),
					BCsLocaleContextHolder.getLocale());

			throw validationException(
					BCcgFacadeTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_PROTOCOL_DATA_OTO.VALID_SINCE,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_MINIMALPROTOCOLVALIDSINCE,
							formattedValidSince,
							formattedMinimalValidSince),
					BCnMessageType.WARNING);
		}

		if (protocolMaximalValidSince != null && aValidSince.after(protocolMaximalValidSince)) {

			String formattedValidSince = BCsCommonUtils.formatShortDate(
					aValidSince,
					BCsLocaleContextHolder.getTimeZone(),
					BCsLocaleContextHolder.getLocale());

			String formattedMaximalValidSince = BCsCommonUtils.formatShortDate(
					protocolMaximalValidSince,
					BCsLocaleContextHolder.getTimeZone(),
					BCsLocaleContextHolder.getLocale());

			throw validationException(
					BCcgFacadeTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_PROTOCOL_DATA_OTO.VALID_SINCE,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_MAXIMALPROTOCOLVALIDSINCE,
							formattedValidSince,
							formattedMaximalValidSince),
					BCnMessageType.WARNING);

		}
		validateDate(
				aValidUntil,
				normalizeValidUntil(aValidSince),
				null,
				BCcgFacadeTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_PROTOCOL_DATA_OTO.VALID_UNTIL);

		BCnPermissionLevel protocolRequestPromoCodeDeletionPermissionLevel = protocolSecurityResolver.resolveProtocolRequestPromoCodeDeletionPermissionLevel(
				aSessionUser,
				aProtocolRequestEO.getProtocolRequestId());

		validateProtocolDatesAndPromoCodes(
				protocolEO.getCustomer(),
				protocolEO.getMarketMandant(),
				protocolEO.getProtocolBaseCondition(),
				protocolEO,
				aValidSince,
				aValidUntil,
				aPromoCodeIdList,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED,
				protocolRequestPromoCodeDeletionPermissionLevel,
				null,
				true,
				false);

	}

	@Override
	public BCnProtocolDealerAccessType resolveDefaultProtocolDealerAccessType(BCcProtocolTypeEO aProtocolTypeEO) {

		BCnProtocolLevel protocolLevel = aProtocolTypeEO.getProtocolLevel();
		if (BCnProtocolLevel.NATIONAL.equals(protocolLevel)) {
			BCnProtocolSalesType protocolSalesType = aProtocolTypeEO.getProtocolSalesType();
			if (BCnProtocolSalesType.DIRECT.equals(protocolSalesType)) {
				return BCnProtocolDealerAccessType.NOT_ACCESSIBLE;
			}
			else if (BCnProtocolSalesType.INDIRECT.equals(protocolSalesType)) {
				return BCnProtocolDealerAccessType.ACCESSIBLE_FOR_ALL_DEALERS;
			}
			else if (BCnProtocolSalesType.CENTRALIZED.equals(protocolSalesType)) {
				return BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS;
			}
			else {
				throw new IllegalStateException("Unknown protocol sales type [" + protocolSalesType + "]");
			}
		}
		else if (BCnProtocolLevel.LOCAL.equals(protocolLevel)) {
			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

			BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(aProtocolTypeEO.getMarketMandantId());

			if (systemConfigurationEO.isLocalProtocolAccessibleForAllDealers()) {
				return BCnProtocolDealerAccessType.ACCESSIBLE_FOR_ALL_DEALERS;
			}
			else {
				return BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS;
			}
		}
		else {
			throw new IllegalStateException("The dealer access type rule hasn't been defined yet for [" + protocolLevel + "]");
		}
	}

	private static final class BCcOutdatedData<H> {

		private final Collection<H> protocolItemCollection;
		private final Function<H, Date> changeDate;

		private BCcOutdatedData(
				Collection<H> aProtocolItemCollection,
				Function<H, Date> aChangeDate) {
			protocolItemCollection = aProtocolItemCollection;
			changeDate = aChangeDate;
		}

		public Collection<H> getProtocolItemCollection() {
			return protocolItemCollection;
		}

		public Function<H, Date> getChangeDate() {
			return changeDate;
		}
	}

}