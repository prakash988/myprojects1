package com.bcpraha.prj.psafs.bl.facade.customer.contract;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdMessageOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.common.BCsBeanUtils;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxFatalException;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractAdvertisingSubsidyType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractBonusType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractConditionTemplateType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractExtensionType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractPeriodSplitStrategyType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractReportType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCcgdCustomerContractConditionTemplateReportDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCcgdCustomerContractConditionTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCiCustomerContractConditionTemplateReportDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCiCustomerContractConditionTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerContractConditionCoreService;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiCarModelTOResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.customer.BCcCustomerContractTOHelper;
import com.bcpraha.prj.psafs.bl.facade.customer.BCcCustomerVehicleSegmentData;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCurrentCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractAdvertisingSubsidyOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractCarModelBonusInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractCarModelBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractPeriodOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractSpecialBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdMoreCustomerContractConditionsDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdNewCustomerContractPeriodForModificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCurrentCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractAdvertisingSubsidyDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractAdvertisingSubsidyITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractAdvertisingSubsidyOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelBonusInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractPeriodOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractSpecialBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiMoreCustomerContractConditionsDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiNewCustomerContractPeriodForModificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractCarModelBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCnCustomerContractAdvertisingSubsidyAssignmentType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCnCustomerContractValidationResultType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCcgdCustomerContractAdvertisingSubsidyReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCcgdCustomerContractAppendix1ReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCcgdCustomerContractAppendixBReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCcgdCustomerContractCarModelAdvertisingSubsidyReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCcgdCustomerContractCarModelBonusReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCcgdCustomerContractFleetCertificateReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCcgdCustomerContractReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractAdvertisingSubsidyReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractAppendix1ReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractAppendixBReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractCarModelAdvertisingSubsidyReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractCarModelBonusReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractFleetCertificateReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCigdCustomerContractCarModelAdvertisingSubsidyReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCigdCustomerContractCarModelBonusReportDataOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerVehicleSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractAdvertisingSubsidyEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusAdvertisingSubsidyEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionSpecialBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractPeriodEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractSpecialBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;

/**
 * <p>
 * Title: {@link BCcCustomerContractTOResolver}
 * </p>
 * <p>
 * Description: Document TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 163 $
 * @date 19.3.2013 22:07:30
 */
@Service
public class BCcCustomerContractTOResolver extends BCcCommonTOResolver implements BCiCustomerContractTOResolver {

	@Autowired
	private BCcCustomerContractTOHelper customerContractTOHelper;

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCiCarSecurityResolver carSecurityResolver;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Autowired
	private BCiCarCoreService carCoreService;

	@Autowired
	private BCiCustomerContractConditionCoreService customerContractConditionCoreService;

	@Autowired
	private BCiCustomerTOResolver customerTOResolver;

	@Autowired
	private BCiCarModelTOResolver carModelTOResolver;

	@Autowired
	private BCcCustomerContractStateResolver customerContractStateResolver;

	@Autowired
	private BCcCustomerContractUserRoleResolver customerContractUserRoleResolver;

	@Override
	public BCiCustomerContractDetailOTO resolveCustomerContractDetail(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			boolean aSlaveCustomerContext) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerContractEO customerContractEO = customerDAO.getCustomerContract(aCustomerContractId, LockMode.NONE);

		BCcCustomerEO customerEO = customerContractEO.getCustomer();
		BCcDealerEO dealerEO = customerContractEO.getDealer();
		BCcCustomerContractHistoryEO customerContractHistoryEO = customerContractEO.getLastCustomerContractHistory();

		BCiCustomerContractBonusOTO contractBonusOTO = resolveCustomerContractBonus(
				aSessionUser,
				customerContractEO,
				null,
				null,
				false,
				false,
				false,
				null,
				null);

		List<BCiCustomerContractAdvertisingSubsidyOTO> advertisingSubsidyList = resolveCustomerContractAdvertisingSubsidyList(customerContractEO);

		BCnPermissionLevel customerContractModificationPermissionLevel;
		BCnPermissionLevel customerContractDeletionPermissionLevel;
		BCnPermissionLevel customerContractReportGenerationPermissionLevel;
		BCnPermissionLevel customerContractBonusReportGenerationPermissionLevel;
		BCnPermissionLevel customerContractAppendix1ReportGenerationPermissionLevel;
		BCnPermissionLevel customerContractAppendixAReportGenerationPermissionLevel;
		BCnPermissionLevel customerContractAppendixBReportGenerationPermissionLevel;
		BCnPermissionLevel customerContractFleetCertificateReportGenerationPermissionLevel;

		if (aSlaveCustomerContext) {
			customerContractModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
			customerContractDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
			customerContractReportGenerationPermissionLevel = BCnPermissionLevel.HIDDEN;
			customerContractBonusReportGenerationPermissionLevel = BCnPermissionLevel.HIDDEN;
			customerContractAppendix1ReportGenerationPermissionLevel = BCnPermissionLevel.HIDDEN;
			customerContractAppendixAReportGenerationPermissionLevel = BCnPermissionLevel.HIDDEN;
			customerContractAppendixBReportGenerationPermissionLevel = BCnPermissionLevel.HIDDEN;
			customerContractFleetCertificateReportGenerationPermissionLevel = BCnPermissionLevel.HIDDEN;
		}
		else {
			customerContractModificationPermissionLevel = customerSecurityResolver.resolveCustomerContractModificationPermissionLevel(
					aSessionUser,
					aCustomerContractId);
			customerContractDeletionPermissionLevel = customerSecurityResolver.resolveCustomerContractDeletionPermissionLevel(
					aSessionUser,
					aCustomerContractId);
			customerContractReportGenerationPermissionLevel = customerSecurityResolver.resolveCustomerContractReportGenerationPermissionLevel(
					aSessionUser,
					aCustomerContractId);
			customerContractBonusReportGenerationPermissionLevel = customerSecurityResolver.resolveCustomerContractBonusReportGenerationPermissionLevel(
					aSessionUser,
					aCustomerContractId);
			customerContractAppendix1ReportGenerationPermissionLevel = customerSecurityResolver.resolveCustomerContractAppendix1ReportGenerationPermissionLevel(
					aSessionUser,
					aCustomerContractId);
			customerContractAppendixAReportGenerationPermissionLevel = customerSecurityResolver.resolveCustomerContractAppendixAReportGenerationPermissionLevel(
					aSessionUser,
					aCustomerContractId);
			customerContractAppendixBReportGenerationPermissionLevel = customerSecurityResolver.resolveCustomerContractAppendixBReportGenerationPermissionLevel(
					aSessionUser,
					aCustomerContractId);
			customerContractFleetCertificateReportGenerationPermissionLevel = customerSecurityResolver.resolveCustomerContractFleetCertificateReportGenerationPermissionLevel(
					aSessionUser,
					aCustomerContractId);
		}

		BCnPermissionLevel validSinceModificationPermissionLevel = customerSecurityResolver.resolveValidSinceModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId);
		BCnPermissionLevel validUntilModificationPermissionLevel = customerSecurityResolver.resolveValidUntilModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId);
		BCnPermissionLevel contractTypeModificationPermissionLevel = customerSecurityResolver.resolveContractTypeModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId);
		BCnPermissionLevel contractStateModificationPermissionLevel = customerSecurityResolver.resolveContractStateModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId);
		BCnPermissionLevel contractExtensionTypeModificationPermissionLevel = customerSecurityResolver.resolveContractExtensionTypeModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId);
		BCnPermissionLevel responsibleUserRoleModificationPermissionLevel = customerSecurityResolver.resolveResponsibleUserRoleModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId);
		BCnPermissionLevel commentModificationPermissionLevel = customerSecurityResolver.resolveCommentModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId);
		BCnPermissionLevel internalCommentModificationPermissionLevel = customerSecurityResolver.resolveInternalCommentModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId);
		BCnPermissionLevel certificateSubsidiariesFlagModificationPermissionLevel = customerSecurityResolver.resolveCertificateSubsidiariesFlagModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId);
		BCnPermissionLevel certificateEmployeeFlagModificationPermissionLevel = customerSecurityResolver.resolveCertificateEmployeeFlagModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId);
		BCnPermissionLevel appendixAFlagModificationPermissionLevel = customerSecurityResolver.resolveAppendixAFlagModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId);
		BCnPermissionLevel maximalEmployeeCertificateCountModificationPermissionLevel = customerSecurityResolver.resolveMaximalEmployeeCertificateCountModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId);
		BCnPermissionLevel advertisingSubsidyDataModificationPermissionLevel = customerSecurityResolver.resolveAdvertisingSubsidyDataModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId);

		boolean customerContractStateModificationRequired;
		if (BCnPermissionLevel.ENABLED.equals(contractStateModificationPermissionLevel)) {
			List<BCnCustomerContractState> availableCustomerContractStateList = resolveAvailableCustomerContractStateList(
					aSessionUser,
					dealerEO,
					customerEO,
					customerContractEO,
					customerContractEO.getValidSince(),
					customerContractEO.getValidUntil(),
					customerContractHistoryEO.getContractType(),
					customerContractEO.isAdvertisingSubsidySupported());

			customerContractStateModificationRequired = !availableCustomerContractStateList.isEmpty()
					&& !availableCustomerContractStateList.contains(customerContractHistoryEO.getContractState());
		}
		else {
			customerContractStateModificationRequired = false;
		}

		BCcCustomerContractUserRoles availableResponsibleUserRoles = resolveAvailableResponsibleUserRoles(
				aSessionUser,
				customerEO,
				customerContractEO,
				customerContractHistoryEO.getContractType(),
				customerContractHistoryEO.getContractState());
		List<BCnUserRole> availableResponsibleUserRoleList = availableResponsibleUserRoles.getAvailableUserRoleList();
		BCnUserRole defaultResponsibleUserRole = availableResponsibleUserRoles.getDefaultUserRole();

		List<BCnCustomerContractExtensionType> availableContractExtensionTypeList = resolveAvailableCustomerContractExtensionTypeList(
				customerContractHistoryEO.getContractExtensionType());
		Integer maximalCustomerContractDurationInDays = resolveMaximalCustomerContractDurationInDays(customerContractEO);

		BCiCustomerContractDetailOTO customerContractDetailOTO = customerContractTOHelper.fillCustomerContractDetailOTO(
				new BCcgdCustomerContractDetailOTO(),
				customerContractEO,
				contractBonusOTO,
				advertisingSubsidyList,
				customerContractModificationPermissionLevel,
				customerContractDeletionPermissionLevel,
				customerContractReportGenerationPermissionLevel,
				customerContractBonusReportGenerationPermissionLevel,
				customerContractAppendix1ReportGenerationPermissionLevel,
				customerContractAppendixAReportGenerationPermissionLevel,
				customerContractAppendixBReportGenerationPermissionLevel,
				customerContractFleetCertificateReportGenerationPermissionLevel,
				validSinceModificationPermissionLevel,
				validUntilModificationPermissionLevel,
				contractTypeModificationPermissionLevel,
				contractStateModificationPermissionLevel,
				contractExtensionTypeModificationPermissionLevel,
				responsibleUserRoleModificationPermissionLevel,
				commentModificationPermissionLevel,
				internalCommentModificationPermissionLevel,
				certificateSubsidiariesFlagModificationPermissionLevel,
				certificateEmployeeFlagModificationPermissionLevel,
				appendixAFlagModificationPermissionLevel,
				maximalEmployeeCertificateCountModificationPermissionLevel,
				advertisingSubsidyDataModificationPermissionLevel,
				customerContractStateModificationRequired,
				availableResponsibleUserRoleList,
				defaultResponsibleUserRole,
				availableContractExtensionTypeList,
				maximalCustomerContractDurationInDays);

		return customerContractDetailOTO;
	}

	@Override
	public BCiCurrentCustomerContractDetailOTO resolveCurrentCustomerContractDetail(BCiSessionUser aSessionUser) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcDataId customerId = aSessionUser.getCurrentCustomerId();
		BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.NONE);

		BCcCustomerContractEO lastCustomerContractEO = customerEO.getLastCustomerContract();
		if (lastCustomerContractEO == null) {
			throw new IllegalStateException("There is no customer contract for the customer [" + customerId + "]!");
		}

		BCcCustomerContractPeriodEO customerContractPeriodEO = lastCustomerContractEO.getLastCustomerContractPeriod();
		BCcCustomerContractConditionEO customerContractConditionEO = customerContractPeriodEO.getCustomerContractCondition();

		Collection<BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusCollection = customerContractPeriodEO.getCustomerContractCarModelBonusCollection();

		Map<BCcCustomerContractConditionCarModelEO, BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusMap = new HashMap<>(
				customerContractCarModelBonusCollection.size());
		for (BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO : customerContractCarModelBonusCollection) {
			BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = customerContractCarModelBonusEO.getCustomerContractConditionCarModel();
			customerContractCarModelBonusMap.put(customerContractConditionCarModelEO, customerContractCarModelBonusEO);
		}

		Map<BCcCustomerContractConditionCarModelEO, BCcCustomerContractConditionCarModelBonusEO> customerContractConditionCarModelBonusMap = Collections.emptyMap();

		List<BCiCustomerContractCarModelBonusInfoOTO> carModelBonusList = resolveCustomerContractCarModelBonusList(
				BCiCustomerContractCarModelBonusInfoOTO.class,
				aSessionUser,
				lastCustomerContractEO,
				customerContractConditionEO,
				customerContractCarModelBonusMap,
				customerContractConditionCarModelBonusMap,
				null,
				null,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				false);

		BCnPermissionLevel currentCustomerContractAppendixAReportGenerationPermissionLevel = customerSecurityResolver.resolveCurrentCustomerContractAppendixAReportGenerationPermissionLevel(
				aSessionUser
		);
		BCnPermissionLevel customerContractEmployeeCertificateCreationPermissionLevel = customerSecurityResolver.resolveCustomerContractEmployeeCertificateCreationPermissionLevel(
				aSessionUser);

		BCiCurrentCustomerContractDetailOTO currentCustomerContractDetailOTO = customerContractTOHelper.fillCurrentCustomerContractDetailOTO(
				new BCcgdCurrentCustomerContractDetailOTO(),
				lastCustomerContractEO,
				carModelBonusList,
				currentCustomerContractAppendixAReportGenerationPermissionLevel,
				customerContractEmployeeCertificateCreationPermissionLevel);

		return currentCustomerContractDetailOTO;
	}

	@Override
	public BCiCustomerContractDetailOTO resolveCustomerContractDetailForNewCustomerContract(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			boolean aOnlyDefaultData,
			boolean aSlaveCustomerContext) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO;
		if (aCustomerId == null) {
			customerEO = null;
		}
		else {
			customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		}

		BCiCustomerContractBonusOTO contractBonusOTO = resolveCustomerContractBonus(
				aSessionUser,
				null,
				null,
				null,
				false,
				false,
				false,
				null,
				null);

		BCnPermissionLevel customerContractModificationPermissionLevel = customerSecurityResolver.resolveCustomerContractModificationPermissionLevel(
				aSessionUser,
				null);
		if (aOnlyDefaultData && BCnPermissionLevel.ENABLED.equals(customerContractModificationPermissionLevel)) {
			customerContractModificationPermissionLevel = aSlaveCustomerContext ? BCnPermissionLevel.HIDDEN : BCnPermissionLevel.DISABLED;
		}
		BCnPermissionLevel customerContractDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel customerContractReportGenerationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel customerContractBonusReportGenerationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel customerContractAppendix1ReportGenerationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel customerContractAppendixAReportGenerationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel customerContractAppendixBReportGenerationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel customerContractFleetCertificateReportGenerationPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCnPermissionLevel validSinceModificationPermissionLevel = customerSecurityResolver.resolveValidSinceModificationPermissionLevel(
				aSessionUser,
				null);
		validSinceModificationPermissionLevel = modifyCustomerContractPermissionLevel(validSinceModificationPermissionLevel, aOnlyDefaultData);

		BCnPermissionLevel validUntilModificationPermissionLevel = customerSecurityResolver.resolveValidUntilModificationPermissionLevel(
				aSessionUser,
				null);
		validUntilModificationPermissionLevel = modifyCustomerContractPermissionLevel(validUntilModificationPermissionLevel, aOnlyDefaultData);

		BCnPermissionLevel contractTypeModificationPermissionLevel = customerSecurityResolver.resolveContractTypeModificationPermissionLevel(
				aSessionUser,
				null);
		contractTypeModificationPermissionLevel = modifyCustomerContractPermissionLevel(
				contractTypeModificationPermissionLevel,
				aOnlyDefaultData);

		BCnPermissionLevel contractStateModificationPermissionLevel = customerSecurityResolver.resolveContractStateModificationPermissionLevel(
				aSessionUser,
				null);
		contractStateModificationPermissionLevel = modifyCustomerContractPermissionLevel(
				contractStateModificationPermissionLevel,
				aOnlyDefaultData);

		BCnPermissionLevel contractExtensionTypeModificationPermissionLevel = customerSecurityResolver.resolveContractExtensionTypeModificationPermissionLevel(
				aSessionUser,
				null);
		contractExtensionTypeModificationPermissionLevel = modifyCustomerContractPermissionLevel(
				contractExtensionTypeModificationPermissionLevel,
				aOnlyDefaultData);

		BCnPermissionLevel responsibleUserRoleModificationPermissionLevel = customerSecurityResolver.resolveResponsibleUserRoleModificationPermissionLevel(
				aSessionUser,
				null);
		responsibleUserRoleModificationPermissionLevel = modifyCustomerContractPermissionLevel(
				responsibleUserRoleModificationPermissionLevel,
				aOnlyDefaultData);

		BCnPermissionLevel commentModificationPermissionLevel = customerSecurityResolver.resolveCommentModificationPermissionLevel(
				aSessionUser,
				null);
		commentModificationPermissionLevel = modifyCustomerContractPermissionLevel(commentModificationPermissionLevel, aOnlyDefaultData);

		BCnPermissionLevel internalCommentModificationPermissionLevel = customerSecurityResolver.resolveInternalCommentModificationPermissionLevel(
				aSessionUser,
				null);
		internalCommentModificationPermissionLevel = modifyCustomerContractPermissionLevel(
				internalCommentModificationPermissionLevel,
				aOnlyDefaultData);

		BCnPermissionLevel certificateSubsidiariesFlagModificationPermissionLevel = customerSecurityResolver.resolveCertificateSubsidiariesFlagModificationPermissionLevel(
				aSessionUser,
				null);
		certificateSubsidiariesFlagModificationPermissionLevel = modifyCustomerContractPermissionLevel(
				certificateSubsidiariesFlagModificationPermissionLevel,
				aOnlyDefaultData);

		BCnPermissionLevel certificateEmployeeFlagModificationPermissionLevel = customerSecurityResolver.resolveCertificateEmployeeFlagModificationPermissionLevel(
				aSessionUser,
				null);
		certificateEmployeeFlagModificationPermissionLevel = modifyCustomerContractPermissionLevel(
				certificateEmployeeFlagModificationPermissionLevel,
				aOnlyDefaultData);

		BCnPermissionLevel appendixAFlagModificationPermissionLevel = customerSecurityResolver.resolveAppendixAFlagModificationPermissionLevel(
				aSessionUser,
				null);
		appendixAFlagModificationPermissionLevel = modifyCustomerContractPermissionLevel(
				appendixAFlagModificationPermissionLevel,
				aOnlyDefaultData);

		BCnPermissionLevel maximalEmployeeCertificateCountModificationPermissionLevel = customerSecurityResolver.resolveMaximalEmployeeCertificateCountModificationPermissionLevel(
				aSessionUser,
				null);
		maximalEmployeeCertificateCountModificationPermissionLevel = modifyCustomerContractPermissionLevel(
				maximalEmployeeCertificateCountModificationPermissionLevel,
				aOnlyDefaultData);

		BCnPermissionLevel advertisingSubsidyDataModificationPermissionLevel = customerSecurityResolver.resolveAdvertisingSubsidyDataModificationPermissionLevel(
				aSessionUser,
				null);
		advertisingSubsidyDataModificationPermissionLevel = modifyCustomerContractPermissionLevel(
				advertisingSubsidyDataModificationPermissionLevel,
				aOnlyDefaultData);

		List<BCnCustomerContractExtensionType> availableContractExtensionTypeList = resolveAvailableCustomerContractExtensionTypeList(null);
		Integer maximalCustomerContractDurationInDays = resolveMaximalCustomerContractDurationInDays(null);

		BCiCustomerContractDetailOTO customerContractDetailOTO = customerContractTOHelper.fillCustomerContractDetailOTOForNewCustomerContract(
				new BCcgdCustomerContractDetailOTO(),
				customerEO,
				contractBonusOTO,
				customerContractModificationPermissionLevel,
				customerContractDeletionPermissionLevel,
				customerContractReportGenerationPermissionLevel,
				customerContractBonusReportGenerationPermissionLevel,
				customerContractAppendix1ReportGenerationPermissionLevel,
				customerContractAppendixAReportGenerationPermissionLevel,
				customerContractAppendixBReportGenerationPermissionLevel,
				customerContractFleetCertificateReportGenerationPermissionLevel,
				validSinceModificationPermissionLevel,
				validUntilModificationPermissionLevel,
				contractTypeModificationPermissionLevel,
				contractStateModificationPermissionLevel,
				contractExtensionTypeModificationPermissionLevel,
				responsibleUserRoleModificationPermissionLevel,
				commentModificationPermissionLevel,
				internalCommentModificationPermissionLevel,
				certificateSubsidiariesFlagModificationPermissionLevel,
				certificateEmployeeFlagModificationPermissionLevel,
				appendixAFlagModificationPermissionLevel,
				maximalEmployeeCertificateCountModificationPermissionLevel,
				advertisingSubsidyDataModificationPermissionLevel,
				availableContractExtensionTypeList,
				maximalCustomerContractDurationInDays);

		return customerContractDetailOTO;
	}

	/**
	 * Modifies the permission level of the customer contract detail
	 *
	 * @param aPermissionLevel Original permission level
	 * @param aOnlyDefaultData Indicates whether the default data or data for the bew customer
	 * 		contract is generated
	 * @return the modified permission level
	 */
	private BCnPermissionLevel modifyCustomerContractPermissionLevel(BCnPermissionLevel aPermissionLevel, boolean aOnlyDefaultData) {
		if (aOnlyDefaultData && BCnPermissionLevel.ENABLED.equals(aPermissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}
		return aPermissionLevel;
	}

	@Override
	public BCiNewCustomerContractPeriodForModificationOTO resolveNewCustomerContractPeriodForModification(
			BCiSessionUser aSessionUser,
			BCiCustomerContractBonusITO aCustomerContractBonusITO,
			BCiCustomerContractAdvertisingSubsidyDataITO aCustomerContractAdvertisingSubsidyDataITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcDataId customerContractPeriodId = aCustomerContractBonusITO.getCustomerContractPeriodId();
		if (customerContractPeriodId == null) {
			throw new IllegalArgumentException("The customer contract period is not specified!");
		}
		Date newCustomerContractPeriodStartDate = aCustomerContractBonusITO.getNewContractPeriodStartDate();
		if (newCustomerContractPeriodStartDate == null) {
			throw new IllegalArgumentException("The start date of the new customer contract period is not specified!");
		}

		newCustomerContractPeriodStartDate = BCsDateTimeUtils.resolveStartOfDay(
				newCustomerContractPeriodStartDate,
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		BCcCustomerContractPeriodEO customerContractPeriodEO = customerDAO.getCustomerContractPeriod(customerContractPeriodId, LockMode.NONE);
		if (newCustomerContractPeriodStartDate.equals(customerContractPeriodEO.getValidSince())) {
			return null;
		}

		if (!newCustomerContractPeriodStartDate.before(customerContractPeriodEO.getValidUntil())) {
			throw new IllegalArgumentException("The start date [" + newCustomerContractPeriodStartDate
					+ "] of the new customer contract period has to be between [" + customerContractPeriodEO.getValidSince() + "] and ["
					+ customerContractPeriodEO.getValidUntil() + "]!");
		}

		BCcCustomerContractEO customerContractEO = customerContractPeriodEO.getCustomerContract();
		BCcCustomerContractConditionEO customerContractConditionEO = customerContractPeriodEO.getCustomerContractCondition();
		BCcCustomerContractTypeEO customerContractTypeEO = customerContractConditionEO.getCustomerContractType();

		BCcCustomerContractConditionEO newCustomerContractConditionEO = resolveCustomerContractCondition(
				customerContractTypeEO,
				newCustomerContractPeriodStartDate);

		BCiCustomerContractBonusOTO customerContractBonusOTO;
		boolean newCustomerContractPeriodCreated;
		BCiMessageOTO messageOTO;

		if (newCustomerContractConditionEO == null) {
			customerContractBonusOTO = null;
			newCustomerContractPeriodCreated = false;
			messageOTO = customerContractTOHelper.fillMessageOTO(
					new BCcgdMessageOTO(),
					BCnMessageType.WARNING,
					BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMERCONTRACT_FACADE_NOCUSOTMERCONTRACTCONDITIOFORCONTRA));
		}
		else {
			customerContractBonusOTO = resolveCustomerContractBonus(
					aSessionUser,
					customerContractEO,
					customerContractPeriodEO,
					newCustomerContractConditionEO,
					true,
					true,
					false,
					aCustomerContractBonusITO,
					aCustomerContractAdvertisingSubsidyDataITO);

			newCustomerContractPeriodCreated = true;
			messageOTO = null;
		}

		BCiCustomerContractBonusOTO affectedCustomerContractBonusOTO = resolveCustomerContractBonus(
				aSessionUser,
				customerContractEO,
				customerContractPeriodEO,
				customerContractPeriodEO.getCustomerContractCondition(),
				false,
				false,
				false,
				null,
				aCustomerContractAdvertisingSubsidyDataITO);

		if (customerContractBonusOTO != null) {
			BCiCustomerContractPeriodOTO affectedCustomerContractPeriodOTO = null;

			List<BCiCustomerContractPeriodOTO> availableContractPeriodList = customerContractBonusOTO.getAvailableContractPeriodList();
			for (BCiCustomerContractPeriodOTO customerContractPeriodOTO : availableContractPeriodList) {
				if (BCsObjectUtils.objectsEqual(affectedCustomerContractBonusOTO.getContractPeriod().getId(), customerContractPeriodOTO.getId())) {
					affectedCustomerContractPeriodOTO = customerContractPeriodOTO;
					break;
				}
			}

			if (affectedCustomerContractPeriodOTO == null) {
				throw new IllegalStateException("The affected customer contract period hasn't been found!");
			}

			BCigdCustomerContractBonusOTO affectedWriteableCustomerContractBonusOTO = (BCigdCustomerContractBonusOTO) affectedCustomerContractBonusOTO;
			affectedWriteableCustomerContractBonusOTO.setAvailableContractPeriodList(availableContractPeriodList);
			affectedWriteableCustomerContractBonusOTO.setContractPeriod(affectedCustomerContractPeriodOTO);
		}

		BCiNewCustomerContractPeriodForModificationOTO newCustomerContractPeriodForModificationOTO = customerContractTOHelper.fillNewCustomerContractPeriodForModificationOTO(
				new BCcgdNewCustomerContractPeriodForModificationOTO(),
				customerContractBonusOTO,
				affectedCustomerContractBonusOTO,
				newCustomerContractPeriodCreated,
				messageOTO);

		return newCustomerContractPeriodForModificationOTO;
	}

	@Override
	public BCiCustomerContractBonusOTO resolveCustomerContractBonus(
			BCiSessionUser aSessionUser,
			BCcCustomerContractEO aCustomerContractEO,
			BCcCustomerContractPeriodEO aCustomerContractPeriodEO,
			BCcCustomerContractConditionEO aCustomerContractConditionEO,
			boolean aPreferCustomerContractCondition,
			boolean aIsCustomerContractPeriodSplit,
			boolean aForceDisableCustomerContractPeriodSplitting,
			BCiCustomerContractBonusITO aSourceCustomerContractBonusITO,
			BCiCustomerContractAdvertisingSubsidyDataITO aCustomerContractAdvertisingSubsidyDataITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerContractPeriodEO selectedCustomerContractPeriodEO = aCustomerContractPeriodEO;

		BCcDataId selectedCustomerContractId = null;

		if (aCustomerContractEO != null) {
			if (aCustomerContractPeriodEO == null) {
				selectedCustomerContractId = aCustomerContractEO.getCustomerContractId();

				Date currentDate = BCsDateTimeUtils.createCurrentDate();

				List<BCcCustomerContractPeriodEO> customerContractPeriodCollection = aCustomerContractEO.getCustomerContractPeriodCollection();
				for (BCcCustomerContractPeriodEO customerContractPeriodEO : customerContractPeriodCollection) {
					if (customerContractPeriodEO.getValidSince().before(currentDate) && customerContractPeriodEO.getValidUntil().after(currentDate)) {
						selectedCustomerContractPeriodEO = customerContractPeriodEO;
						break;
					}
				}

				if (selectedCustomerContractPeriodEO == null) {
					if (currentDate.before(aCustomerContractEO.getValidSince())) {
						selectedCustomerContractPeriodEO = aCustomerContractEO.getFirstCustomerContractPeriod();
					}
					else {
						selectedCustomerContractPeriodEO = aCustomerContractEO.getLastCustomerContractPeriod();
					}
				}
			}
		}

		BCcCustomerContractConditionEO selectedCustomerContractConditionEO;
		Map<BCcCustomerContractConditionCarModelEO, BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusMap;
		Map<BCcCustomerContractConditionCarModelEO, BCcCustomerContractConditionCarModelBonusEO> customerContractConditionCarModelBonusMap;
		BCcDataId selectedCustomerContractPeriodId;

		if ((selectedCustomerContractPeriodEO == null) || (aPreferCustomerContractCondition)) {
			selectedCustomerContractConditionEO = aCustomerContractConditionEO;
			customerContractCarModelBonusMap = Collections.emptyMap();
			selectedCustomerContractPeriodId = selectedCustomerContractPeriodEO == null ? null
					: selectedCustomerContractPeriodEO.getCustomerContractPeriodId();

			customerContractConditionCarModelBonusMap = new HashMap<>();

			if ((selectedCustomerContractConditionEO != null) && (selectedCustomerContractConditionEO.isDefaultBonusShown())) {
				BCiCustomerContractBonusTypeTOResolver customerContractBonusTypeTOResolver = BCcCustomerContractBonusTypeTOResolver.getResolver(
						selectedCustomerContractConditionEO);

				List<BCcCustomerContractConditionCarModelEO> customerContractConditionCarModelList = customerDAO.resolveCustomerContractConditionCarModelList(
						selectedCustomerContractConditionEO.getCustomerContractConditionId(),
						null);
				for (BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO : customerContractConditionCarModelList) {
					BCcCustomerContractConditionCarModelBonusEO customerContractConditionCarModelBonusEO = customerContractBonusTypeTOResolver.findCustomerContractConditionCarModelBonus(
							customerContractConditionCarModelEO.getCustomerContractConditionCarModelId(),
							null,
							true);
					if (customerContractConditionCarModelBonusEO != null) {
						customerContractConditionCarModelBonusMap.put(customerContractConditionCarModelEO, customerContractConditionCarModelBonusEO);
					}
				}
			}

		}
		else {
			selectedCustomerContractConditionEO = selectedCustomerContractPeriodEO.getCustomerContractCondition();
			customerContractConditionCarModelBonusMap = Collections.emptyMap();
			selectedCustomerContractPeriodId = selectedCustomerContractPeriodEO.getCustomerContractPeriodId();

			Collection<BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusCollection = selectedCustomerContractPeriodEO.getCustomerContractCarModelBonusCollection();
			customerContractCarModelBonusMap = new HashMap<>();

			for (BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO : customerContractCarModelBonusCollection) {
				BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = customerContractCarModelBonusEO.getCustomerContractConditionCarModel();
				customerContractCarModelBonusMap.put(customerContractConditionCarModelEO, customerContractCarModelBonusEO);
			}
		}

		if (selectedCustomerContractPeriodEO != null) {
			selectedCustomerContractId = selectedCustomerContractPeriodEO.getCustomerContractId();
		}

		BCnPermissionLevel affectedLcdvCodesReportGenerationPermissionLevel = customerSecurityResolver.resolveCustomerContractPeriodCarModelAffectedLcdvCodesReportGenerationPermissionLevel(
				aSessionUser,
				selectedCustomerContractId,
				selectedCustomerContractPeriodId,
				selectedCustomerContractConditionEO == null ? null : selectedCustomerContractConditionEO.getCustomerContractConditionId(),
				null);
		BCnPermissionLevel volumeBonusModificationPermissionLevel = customerSecurityResolver.resolveVolumeBonusModificationPermissionLevel(
				aSessionUser,
				selectedCustomerContractId,
				selectedCustomerContractPeriodId,
				selectedCustomerContractConditionEO == null ? null : selectedCustomerContractConditionEO.getCustomerContractConditionId());
		BCnPermissionLevel actionBonusModificationPermissionLevel = customerSecurityResolver.resolveActionBonusModificationPermissionLevel(
				aSessionUser,
				selectedCustomerContractId,
				selectedCustomerContractPeriodId,
				selectedCustomerContractConditionEO == null ? null : selectedCustomerContractConditionEO.getCustomerContractConditionId());
		BCnPermissionLevel bonusCommentModificationPermissionLevel = customerSecurityResolver.resolveBonusCommentModificationPermissionLevel(
				aSessionUser,
				selectedCustomerContractId,
				selectedCustomerContractPeriodId);
		BCnPermissionLevel advertisingSubsidyModificationPermissionLevel = customerSecurityResolver.resolveAdvertisingSubsidyModificationPermissionLevel(
				aSessionUser,
				selectedCustomerContractId,
				selectedCustomerContractPeriodId,
				aCustomerContractAdvertisingSubsidyDataITO == null ? null : aCustomerContractAdvertisingSubsidyDataITO.isAdvertisingSubsidy());
		BCnPermissionLevel actionCodeModificationPermissionLevel = customerSecurityResolver.resolveActionCodeModificationPermissionLevel(
				aSessionUser,
				selectedCustomerContractId,
				selectedCustomerContractPeriodId,
				selectedCustomerContractConditionEO == null ? null : selectedCustomerContractConditionEO.getCustomerContractConditionId());

		boolean affectedLcdvCodesReportGenerationSupported = !BCnPermissionLevel.HIDDEN.equals(affectedLcdvCodesReportGenerationPermissionLevel);
		boolean volumeBonusSupported = !BCnPermissionLevel.HIDDEN.equals(volumeBonusModificationPermissionLevel);
		boolean actionBonusSupported = !BCnPermissionLevel.HIDDEN.equals(actionBonusModificationPermissionLevel);
		boolean bonusCommentSupported = !BCnPermissionLevel.HIDDEN.equals(bonusCommentModificationPermissionLevel);
		boolean advertisingSubsidySupported = !BCnPermissionLevel.HIDDEN.equals(advertisingSubsidyModificationPermissionLevel);
		if (advertisingSubsidySupported) {
			if (aCustomerContractAdvertisingSubsidyDataITO != null) {
				advertisingSubsidySupported = aCustomerContractAdvertisingSubsidyDataITO.isAdvertisingSubsidy();
			}
		}
		boolean actionCodeSupported = !BCnPermissionLevel.HIDDEN.equals(actionCodeModificationPermissionLevel);

		List<BCiCustomerContractCarModelBonusOTO> carModelBonusList;
		List<BCiCustomerContractSpecialBonusOTO> customerContractSpecialBonusList;

		Date newCustomerContractPeriodStartDate;
		Date minimalCustomerContractPeriodDate;
		Date recommendedCustomerContractPeriodDate;
		Date lastCarBonusApplicationSalesContractDate;
		if (aSourceCustomerContractBonusITO != null) {
			newCustomerContractPeriodStartDate = aSourceCustomerContractBonusITO.getNewContractPeriodStartDate() == null ? null
					: BCsDateTimeUtils.resolveStartOfDay(
							aSourceCustomerContractBonusITO.getNewContractPeriodStartDate(),
							aSessionUser.getCurrentTimeZone(),
							aSessionUser.getCurrentLocale());
			minimalCustomerContractPeriodDate = null;
			recommendedCustomerContractPeriodDate = null;
			lastCarBonusApplicationSalesContractDate = null;
		}
		else {
			newCustomerContractPeriodStartDate = null;
			minimalCustomerContractPeriodDate = resolveNewCustomerContractPeriodMinimalStartDate(
					aSessionUser,
					selectedCustomerContractPeriodEO,
					false);
			recommendedCustomerContractPeriodDate = resolveNewCustomerContractPeriodMinimalStartDate(
					aSessionUser,
					selectedCustomerContractPeriodEO,
					true);
			lastCarBonusApplicationSalesContractDate = resolveLastCarBonusApplicationSalesContractDate(
					selectedCustomerContractPeriodEO);
		}

		BCnPermissionLevel customerContractSpecialBonusModificationPermissionLevel = customerSecurityResolver.resolveCustomerContractSpecialBonusModificationPermissionLevel(
				aSessionUser,
				selectedCustomerContractId,
				selectedCustomerContractPeriodId,
				selectedCustomerContractConditionEO == null ? null : selectedCustomerContractConditionEO.getCustomerContractConditionId());

		if (selectedCustomerContractConditionEO == null) {
			carModelBonusList = Collections.emptyList();
			customerContractSpecialBonusList = Collections.emptyList();
		}
		else {
			BCnPermissionLevel carModelCommentModificationPermissionLevel = customerSecurityResolver.resolveCarModelCommentModificationPermissionLevel(
					aSessionUser,
					selectedCustomerContractId,
					selectedCustomerContractPeriodId);
			BCnPermissionLevel carCountModificationPermissionLevel = customerSecurityResolver.resolveCarCountModificationPermissionLevel(
					aSessionUser,
					selectedCustomerContractId,
					selectedCustomerContractPeriodId);
			BCnPermissionLevel discountModificationPermissionLevel = customerSecurityResolver.resolveDiscountModificationPermissionLevel(
					aSessionUser,
					selectedCustomerContractId,
					selectedCustomerContractPeriodId);
			BCnPermissionLevel bonusModificationPermissionLevel = customerSecurityResolver.resolveBonusModificationPermissionLevel(
					aSessionUser,
					selectedCustomerContractId,
					selectedCustomerContractPeriodId,
					selectedCustomerContractConditionEO.getCustomerContractConditionId());

			BCiCustomerContractBonusITO sourceCustomerContractBonusITO;
			if (BCnPermissionLevel.ENABLED.equals(discountModificationPermissionLevel)
					&& BCnPermissionLevel.ENABLED.equals(bonusModificationPermissionLevel)) {
				sourceCustomerContractBonusITO = aSourceCustomerContractBonusITO;
			}
			else {
				sourceCustomerContractBonusITO = null;
			}

			carModelBonusList = resolveCustomerContractCarModelBonusList(
					BCiCustomerContractCarModelBonusOTO.class,
					aSessionUser,
					aCustomerContractEO,
					selectedCustomerContractConditionEO,
					customerContractCarModelBonusMap,
					customerContractConditionCarModelBonusMap,
					sourceCustomerContractBonusITO,
					aCustomerContractAdvertisingSubsidyDataITO,
					carModelCommentModificationPermissionLevel,
					carCountModificationPermissionLevel,
					discountModificationPermissionLevel,
					bonusModificationPermissionLevel,
					volumeBonusModificationPermissionLevel,
					actionBonusModificationPermissionLevel,
					bonusCommentModificationPermissionLevel,
					advertisingSubsidyModificationPermissionLevel,
					actionCodeModificationPermissionLevel,
					false);

			customerContractSpecialBonusList = resolveCustomerContractSpecialBonusList(
					selectedCustomerContractPeriodEO,
					selectedCustomerContractConditionEO,
					sourceCustomerContractBonusITO,
					customerContractSpecialBonusModificationPermissionLevel);
		}

		Integer totalPaidApplicationCount;
		if (aCustomerContractEO == null) {
			totalPaidApplicationCount = 0;
		}
		else {
			totalPaidApplicationCount = customerDAO.resolveCustomerContractCarBonusApplicationCount(
					aCustomerContractEO.getCustomerContractId(),
					null,
					null,
					null,
					BCnCarBonusApplicationState.PAID);
		}

		List<BCiCustomerContractPeriodOTO> availableCustomerContractPeriodList = resolveAvailableCustomerContractPeriodList(
				aSessionUser,
				aCustomerContractEO,
				selectedCustomerContractConditionEO,
				newCustomerContractPeriodStartDate,
				aForceDisableCustomerContractPeriodSplitting);

		BCnPermissionLevel carBonusApplicationListViewingPermissionLevel;
		if (aCustomerContractEO == null) {
			carBonusApplicationListViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		}
		else {
			carBonusApplicationListViewingPermissionLevel = carSecurityResolver.resolveCarBonusApplicationListViewingPermissionLevel(
					aSessionUser,
					aCustomerContractEO.getCustomerId());
		}

		BCnPermissionLevel customerContractSpecialBonusListViewingPermissionLevel = customerSecurityResolver.resolveCustomerContractSpecialBonusListViewingPermissionLevel(
				aSessionUser,
				selectedCustomerContractId,
				selectedCustomerContractPeriodId,
				selectedCustomerContractConditionEO == null ? null : selectedCustomerContractConditionEO.getCustomerContractConditionId());

		BCiCustomerContractBonusOTO customerContractBonusOTO = customerContractTOHelper.fillCustomerContractBonusOTO(
				new BCcgdCustomerContractBonusOTO(),
				aSessionUser,
				aCustomerContractEO,
				newCustomerContractPeriodStartDate != null ? null : selectedCustomerContractPeriodEO,
				aCustomerContractConditionEO,
				carModelBonusList,
				customerContractSpecialBonusList,
				totalPaidApplicationCount,
				carBonusApplicationListViewingPermissionLevel,
				customerContractSpecialBonusListViewingPermissionLevel,
				customerContractSpecialBonusModificationPermissionLevel,
				affectedLcdvCodesReportGenerationSupported,
				volumeBonusSupported,
				actionBonusSupported,
				bonusCommentSupported,
				advertisingSubsidySupported,
				actionCodeSupported,
				availableCustomerContractPeriodList,
				minimalCustomerContractPeriodDate,
				recommendedCustomerContractPeriodDate,
				lastCarBonusApplicationSalesContractDate,
				newCustomerContractPeriodStartDate,
				aPreferCustomerContractCondition,
				aIsCustomerContractPeriodSplit);

		return customerContractBonusOTO;
	}

	@Override
	public BCiCustomerContractCarModelBonusOTO resolveNewCustomerContractCarModelBonus(
			BCiSessionUser aSessionUser,
			BCcCustomerContractEO aCustomerContractEO,
			BCcCustomerContractPeriodEO aCustomerContractPeriodEO,
			BCcCustomerContractConditionEO aCustomerContractConditionEO,
			BCcCustomerContractConditionCarModelEO aCustomerContractConditionCarModelEO,
			BCiCarModelITO aCarModelITO,
			BCiCustomerContractAdvertisingSubsidyDataITO aCustomerContractAdvertisingSubsidyDataITO) {

		BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = aCustomerContractConditionCarModelEO;

		if (customerContractConditionCarModelEO == null) {
			if (aCarModelITO == null) {
				throw new IllegalStateException("The car model data is not specified!");
			}

			BCcCarModelEO carModelEO = new BCcCarModelEO();
			carModelEO.setCarModelName(aCarModelITO.getCarModelName());
			carModelEO.setCarModelType(BCnCarModelType.CUSTOM);

			customerContractConditionCarModelEO = new BCcCustomerContractConditionCarModelEO();
			customerContractConditionCarModelEO.setCustomerContractCondition(aCustomerContractConditionEO);
			customerContractConditionCarModelEO.setCarModel(carModelEO);
			customerContractConditionCarModelEO.setCustomerContractPeriod(aCustomerContractPeriodEO);
		}

		BCcDataId customerContractId = aCustomerContractEO == null ? null : aCustomerContractEO.getCustomerContractId();
		BCcDataId customerContractPeriodId = aCustomerContractPeriodEO == null ? null : aCustomerContractPeriodEO.getCustomerContractPeriodId();
		BCcDataId customerContractConditionId = aCustomerContractConditionEO == null ? null
				: aCustomerContractConditionEO.getCustomerContractConditionId();

		BCnPermissionLevel carModelCommentModificationPermissionLevel = customerSecurityResolver.resolveCarModelCommentModificationPermissionLevel(
				aSessionUser,
				customerContractId,
				customerContractPeriodId);
		BCnPermissionLevel carCountModificationPermissionLevel = customerSecurityResolver.resolveCarCountModificationPermissionLevel(
				aSessionUser,
				customerContractId,
				customerContractPeriodId);
		BCnPermissionLevel discountModificationPermissionLevel = customerSecurityResolver.resolveDiscountModificationPermissionLevel(
				aSessionUser,
				customerContractId,
				customerContractPeriodId);
		BCnPermissionLevel bonusModificationPermissionLevel = customerSecurityResolver.resolveBonusModificationPermissionLevel(
				aSessionUser,
				customerContractId,
				customerContractPeriodId,
				customerContractConditionId);
		BCnPermissionLevel volumeBonusModificationPermissionLevel = customerSecurityResolver.resolveVolumeBonusModificationPermissionLevel(
				aSessionUser,
				customerContractId,
				customerContractPeriodId,
				customerContractConditionId);
		BCnPermissionLevel actionBonusModificationPermissionLevel = customerSecurityResolver.resolveActionBonusModificationPermissionLevel(
				aSessionUser,
				customerContractId,
				customerContractPeriodId,
				customerContractConditionId);
		BCnPermissionLevel bonusCommentModificationPermissionLevel = customerSecurityResolver.resolveBonusCommentModificationPermissionLevel(
				aSessionUser,
				customerContractId,
				customerContractPeriodId);
		BCnPermissionLevel advertisingSubsidyModificationPermissionLevel = customerSecurityResolver.resolveAdvertisingSubsidyModificationPermissionLevel(
				aSessionUser,
				customerContractId,
				customerContractPeriodId,
				aCustomerContractAdvertisingSubsidyDataITO == null ? null : aCustomerContractAdvertisingSubsidyDataITO.isAdvertisingSubsidy());
		BCnPermissionLevel actionCodeModificationPermissionLevel = customerSecurityResolver.resolveActionCodeModificationPermissionLevel(
				aSessionUser,
				customerContractId,
				customerContractPeriodId,
				customerContractConditionId);

		boolean carCountRequired = resolveIsCarCountRequired(aCustomerContractConditionEO);

		BCiCustomerContractCarModelBonusOTO customerContractCarModelBonusOTO = resolveCustomerContractCarModelBonus(
				BCiCustomerContractCarModelBonusOTO.class,
				aSessionUser,
				customerContractConditionCarModelEO,
				null,
				null,
				null,
				null,
				aCustomerContractAdvertisingSubsidyDataITO,
				false,
				carCountRequired,
				carModelCommentModificationPermissionLevel,
				carCountModificationPermissionLevel,
				discountModificationPermissionLevel,
				bonusModificationPermissionLevel,
				volumeBonusModificationPermissionLevel,
				actionBonusModificationPermissionLevel,
				bonusCommentModificationPermissionLevel,
				advertisingSubsidyModificationPermissionLevel,
				actionCodeModificationPermissionLevel);

		return customerContractCarModelBonusOTO;
	}

	/**
	 * Resolves the advertising subsidy identification map
	 *
	 * @param aCustomerContractEO the customer contract EO
	 * @return the advertising subsidy identification map
	 */
	private Map<BCcCustomerContractAdvertisingSubsidyEO, String> resolveCustomerContractAdvertisingSubsidyIdentMap(
			BCcCustomerContractEO aCustomerContractEO) {

		if (aCustomerContractEO == null) {
			return Collections.emptyMap();
		}

		List<BCcCustomerContractAdvertisingSubsidyEO> customerContractAdvertisingSubsidyCollection = aCustomerContractEO.getCustomerContractAdvertisingSubsidyCollection();
		if (customerContractAdvertisingSubsidyCollection.isEmpty()) {
			return Collections.emptyMap();
		}

		Map<BCcCustomerContractAdvertisingSubsidyEO, String> advertisingSubsidyIdentMap = new HashMap<>(
				customerContractAdvertisingSubsidyCollection.size());

		int i = 1;
		for (BCcCustomerContractAdvertisingSubsidyEO customerContractAdvertisingSubsidyEO : customerContractAdvertisingSubsidyCollection) {
			advertisingSubsidyIdentMap.put(customerContractAdvertisingSubsidyEO, "advertisingSubsidyStep" + i);
			i++;
		}

		return advertisingSubsidyIdentMap;
	}

	/**
	 * Resolves the list of customer contract advertising subsidy steps
	 *
	 * @param aCustomerContractEO the customer contract EO
	 * @return the list of customer contract advertising subsidy steps
	 */
	private List<BCiCustomerContractAdvertisingSubsidyOTO> resolveCustomerContractAdvertisingSubsidyList(
			BCcCustomerContractEO aCustomerContractEO) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<BCcCustomerContractAdvertisingSubsidyEO> customerContractAdvertisingSubsidyCollection = aCustomerContractEO.getCustomerContractAdvertisingSubsidyCollection();
		if (customerContractAdvertisingSubsidyCollection.isEmpty()) {
			return Collections.emptyList();
		}

		Integer totalPaidApplicationCount = customerDAO.resolveCustomerContractCarBonusApplicationCount(
				aCustomerContractEO.getCustomerContractId(),
				null,
				null,
				null,
				BCnCarBonusApplicationState.PAID);

		Integer exportedApplicationCount = customerDAO.resolveExportedCustomerContractAdvertisingSubsidyCarBonusApplicationCount(
				aCustomerContractEO.getCustomerContractId(),
				aCustomerContractEO.getAdvertisingSubsidyType());

		Map<BCcCustomerContractAdvertisingSubsidyEO, String> advertisingSubsidyIdentMap = resolveCustomerContractAdvertisingSubsidyIdentMap(
				aCustomerContractEO);

		List<BCiCustomerContractAdvertisingSubsidyOTO> advertisingSubsidyList = new ArrayList<>(
				customerContractAdvertisingSubsidyCollection.size());
		for (BCcCustomerContractAdvertisingSubsidyEO customerContractAdvertisingSubsidyEO : customerContractAdvertisingSubsidyCollection) {

			String advertisingSubsidyIdent = advertisingSubsidyIdentMap.get(customerContractAdvertisingSubsidyEO);
			if (advertisingSubsidyIdent == null) {
				throw new IllegalStateException("The advertising subsidy identification was not found the item ["
						+ customerContractAdvertisingSubsidyEO.getCustomerContractAdvertisingSubsidyId() + "]!");
			}

			Integer exportedCarCount;
			if (totalPaidApplicationCount.compareTo(customerContractAdvertisingSubsidyEO.getApplicationFrom()) >= 0) {
				exportedCarCount = exportedApplicationCount;
			}
			else {
				exportedCarCount = 0;
			}

			BCiCustomerContractAdvertisingSubsidyOTO customerContractAdvertisingSubsidyOTO = customerContractTOHelper.fillCustomerContractAdvertisingSubsidyOTO(
					new BCcgdCustomerContractAdvertisingSubsidyOTO(),
					customerContractAdvertisingSubsidyEO,
					advertisingSubsidyIdent,
					exportedCarCount);
			advertisingSubsidyList.add(customerContractAdvertisingSubsidyOTO);
		}

		return advertisingSubsidyList;
	}

	/**
	 * Resolves the list of available customer contract periods
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractEO Customer contract EO
	 * @param aCustomerContractConditionEO customer contract condition EO
	 * @param aNewCustomerContractPeriodStartDate The (normalised) start date of the new customer
	 * 		contract period if present
	 * @param aForceDisableCustomerContractPeriodSplitting Indicates whether the customer contract
	 * 		period splitting will be disabled or not
	 * @return the list of available customer contract periods
	 */
	private List<BCiCustomerContractPeriodOTO> resolveAvailableCustomerContractPeriodList(
			BCiSessionUser aSessionUser,
			BCcCustomerContractEO aCustomerContractEO,
			BCcCustomerContractConditionEO aCustomerContractConditionEO,
			Date aNewCustomerContractPeriodStartDate,
			boolean aForceDisableCustomerContractPeriodSplitting) {

		if (aCustomerContractEO == null) {
			BCnPermissionLevel customerContractPeriodModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
			BCnPermissionLevel carModelAddingPermissionLevel = customerSecurityResolver.resolveCustomerContractPeriodCarModelAddingPermissionLevel(
					aSessionUser,
					null,
					null,
					aCustomerContractConditionEO != null ? aCustomerContractConditionEO.getCustomerContractConditionId() : null);
			BCnPermissionLevel carModelDeletionPermissionLevel = customerSecurityResolver.resolveCustomerContractPeriodCarModelDeletionPermissionLevel(
					aSessionUser,
					null,
					null,
					aCustomerContractConditionEO != null ? aCustomerContractConditionEO.getCustomerContractConditionId() : null,
					null);
			BCnPermissionLevel carModelAssigningPermissionLevel = customerSecurityResolver.resolveCustomerContractPeriodCarModelAssigningPermissionLevel(
					aSessionUser,
					null,
					null,
					aCustomerContractConditionEO != null ? aCustomerContractConditionEO.getCustomerContractConditionId() : null);
			BCnPermissionLevel assignedCarModelRemovalPermissionLevel = customerSecurityResolver.resolveAssignedCustomerContractPeriodCarModelRemovalPermissionLevel(
					aSessionUser,
					null,
					null,
					aCustomerContractConditionEO != null ? aCustomerContractConditionEO.getCustomerContractConditionId() : null,
					null,
					null);

			BCiCustomerContractPeriodOTO customerContractPeriodOTO =
					customerContractTOHelper.fillCustomerContractPeriodOTO(
							new BCcgdCustomerContractPeriodOTO(),
							aSessionUser,
							null,
							null,
							null,
							customerContractPeriodModificationPermissionLevel,
							BCnPermissionLevel.HIDDEN,
							carModelAddingPermissionLevel,
							carModelDeletionPermissionLevel,
							carModelAssigningPermissionLevel,
							assignedCarModelRemovalPermissionLevel);

			List<BCiCustomerContractPeriodOTO> availableContractPeriodList = new ArrayList<>(1);
			availableContractPeriodList.add(customerContractPeriodOTO);

			return availableContractPeriodList;
		}

		Collection<BCcCustomerContractPeriodEO> customerContractPeriodCollection = aCustomerContractEO.getCustomerContractPeriodCollection();
		List<BCiCustomerContractPeriodOTO> availableContractPeriodList = new ArrayList<>(
				customerContractPeriodCollection.size());

		for (BCcCustomerContractPeriodEO customerContractPeriodEO : customerContractPeriodCollection) {
			BCnPermissionLevel customerContractPeriodModificationPermissionLevel = customerSecurityResolver.resolveCustomerContractPeriodModificationPermissionLevel(
					aSessionUser,
					customerContractPeriodEO.getCustomerContractPeriodId());
			BCnPermissionLevel carModelAddingPermissionLevel = customerSecurityResolver.resolveCustomerContractPeriodCarModelAddingPermissionLevel(
					aSessionUser,
					customerContractPeriodEO.getCustomerContractId(),
					customerContractPeriodEO.getCustomerContractPeriodId(),
					aCustomerContractConditionEO != null ? aCustomerContractConditionEO.getCustomerContractConditionId() : null);
			BCnPermissionLevel carModelDeletionPermissionLevel = customerSecurityResolver.resolveCustomerContractPeriodCarModelDeletionPermissionLevel(
					aSessionUser,
					customerContractPeriodEO.getCustomerContractId(),
					customerContractPeriodEO.getCustomerContractPeriodId(),
					aCustomerContractConditionEO != null ? aCustomerContractConditionEO.getCustomerContractConditionId() : null,
					null);
			BCnPermissionLevel carModelAssigningPermissionLevel = customerSecurityResolver.resolveCustomerContractPeriodCarModelAssigningPermissionLevel(
					aSessionUser,
					customerContractPeriodEO.getCustomerContractId(),
					customerContractPeriodEO.getCustomerContractPeriodId(),
					aCustomerContractConditionEO != null ? aCustomerContractConditionEO.getCustomerContractConditionId() : null);
			BCnPermissionLevel assignedCarModelRemovalPermissionLevel = customerSecurityResolver.resolveAssignedCustomerContractPeriodCarModelRemovalPermissionLevel(
					aSessionUser,
					customerContractPeriodEO.getCustomerContractId(),
					customerContractPeriodEO.getCustomerContractPeriodId(),
					aCustomerContractConditionEO != null ? aCustomerContractConditionEO.getCustomerContractConditionId() : null,
					null,
					null);

			if ((aNewCustomerContractPeriodStartDate != null)
					&& (aNewCustomerContractPeriodStartDate.after(customerContractPeriodEO.getValidSince()))
					&& (aNewCustomerContractPeriodStartDate.before(customerContractPeriodEO.getValidUntil()))) {

				BCiCustomerContractPeriodOTO customerContractPeriodOTO = customerContractTOHelper.fillCustomerContractPeriodOTO(
						new BCcgdCustomerContractPeriodOTO(),
						aSessionUser,
						null,
						aNewCustomerContractPeriodStartDate,
						customerContractPeriodEO.getValidUntil(),
						customerContractPeriodModificationPermissionLevel,
						BCnPermissionLevel.HIDDEN,
						carModelAddingPermissionLevel,
						carModelDeletionPermissionLevel,
						carModelAssigningPermissionLevel,
						assignedCarModelRemovalPermissionLevel);

				availableContractPeriodList.add(customerContractPeriodOTO);

				Date newValidUntil = BCsDateTimeUtils.add(aNewCustomerContractPeriodStartDate, -BCsDateTimeUtils.MILLISECONDS_PER_HOUR);
				newValidUntil = BCsDateTimeUtils.resolveEndOfDay(newValidUntil, aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());

				customerContractPeriodOTO = customerContractTOHelper.fillCustomerContractPeriodOTO(
						new BCcgdCustomerContractPeriodOTO(),
						aSessionUser,
						customerContractPeriodEO.getCustomerContractPeriodId(),
						customerContractPeriodEO.getValidSince(),
						newValidUntil,
						customerContractPeriodModificationPermissionLevel,
						BCnPermissionLevel.HIDDEN,
						carModelAddingPermissionLevel,
						carModelDeletionPermissionLevel,
						carModelAssigningPermissionLevel,
						assignedCarModelRemovalPermissionLevel);

				availableContractPeriodList.add(customerContractPeriodOTO);
			}
			else {
				BCnPermissionLevel customerContractPeriodSplittingPermissionLevel;
				if (aForceDisableCustomerContractPeriodSplitting) {
					customerContractPeriodSplittingPermissionLevel = BCnPermissionLevel.HIDDEN;
				}
				else {
					customerContractPeriodSplittingPermissionLevel = customerSecurityResolver.resolveCustomerContractPeriodSplittingPermissionLevel(
							aSessionUser,
							customerContractPeriodEO.getCustomerContractPeriodId());
				}

				BCiCustomerContractPeriodOTO customerContractPeriodOTO = customerContractTOHelper.fillCustomerContractPeriodOTO(
						new BCcgdCustomerContractPeriodOTO(),
						aSessionUser,
						customerContractPeriodEO,
						customerContractPeriodModificationPermissionLevel,
						customerContractPeriodSplittingPermissionLevel,
						carModelAddingPermissionLevel,
						carModelDeletionPermissionLevel,
						carModelAssigningPermissionLevel,
						assignedCarModelRemovalPermissionLevel);

				availableContractPeriodList.add(customerContractPeriodOTO);
			}
		}

		return availableContractPeriodList;
	}

	/**
	 * Resolves list of customer contract car model bonus list
	 *
	 * @param aTOClass TO class
	 * @param aSessionUser The session user
	 * @param aCustomerContractEO Customer contract
	 * @param aCustomerContractConditionEO Customer contract condition
	 * @param aCustomerContractCarModelBonusMap Map containing customer contract car model bonus data
	 * @param aCustomerContractConditionCarModelBonusMap Map containing customer contract condition
	 * 		car model bonus data
	 * @param aSourceCustomerContractBonusITO Source data for copying
	 * @param aCustomerContractAdvertisingSubsidyDataITO the current customer contract advertising
	 * 		subsidy data
	 * @param aCarModelCommentModificationPermissionLevel Permission level
	 * @param aCarCountModificationPermissionLevel Permission level
	 * @param aDiscountModificationPermissionLevel Permission level
	 * @param aBonusModificationPermissionLevel Permission level
	 * @param aVolumeBonusModificationPermissionLevel Permission level
	 * @param aActionBonusModificationPermissionLevel Permission level
	 * @param aBonusCommentModificationPermissionLevel Permission level
	 * @param aAdvertisingSubsidyModificationPermissionLevel Permission level
	 * @param aActionCodeModificationPermissionLevel Permission level
	 * @param aOnlyCarModelsWithDiscount Indicates whether only car models with filled discount are
	 * 		considered
	 * @return the list of customer contract car model bonus list
	 */
	private <T extends BCiCustomerContractCarModelBonusInfoOTO> List<T> resolveCustomerContractCarModelBonusList(
			Class<T> aTOClass,
			BCiSessionUser aSessionUser,
			BCcCustomerContractEO aCustomerContractEO,
			BCcCustomerContractConditionEO aCustomerContractConditionEO,
			Map<BCcCustomerContractConditionCarModelEO, BCcCustomerContractCarModelBonusEO> aCustomerContractCarModelBonusMap,
			Map<BCcCustomerContractConditionCarModelEO, BCcCustomerContractConditionCarModelBonusEO> aCustomerContractConditionCarModelBonusMap,
			BCiCustomerContractBonusITO aSourceCustomerContractBonusITO,
			BCiCustomerContractAdvertisingSubsidyDataITO aCustomerContractAdvertisingSubsidyDataITO,
			BCnPermissionLevel aCarModelCommentModificationPermissionLevel,
			BCnPermissionLevel aCarCountModificationPermissionLevel,
			BCnPermissionLevel aDiscountModificationPermissionLevel,
			BCnPermissionLevel aBonusModificationPermissionLevel,
			BCnPermissionLevel aVolumeBonusModificationPermissionLevel,
			BCnPermissionLevel aActionBonusModificationPermissionLevel,
			BCnPermissionLevel aBonusCommentModificationPermissionLevel,
			BCnPermissionLevel aAdvertisingSubsidyModificationPermissionLevel,
			BCnPermissionLevel aActionCodeModificationPermissionLevel,
			boolean aOnlyCarModelsWithDiscount) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcDataId customerContractPeriodId;
		Set<BCcCustomerContractCarModelBonusEO> usedCustomerContractCarModelBonusSet;
		if (!aCustomerContractCarModelBonusMap.isEmpty()) {

			BCcCustomerContractPeriodEO customerContractPeriodEO = aCustomerContractCarModelBonusMap.values().stream()
					.map(BCcCustomerContractCarModelBonusEO::getCustomerContractPeriod)
					.findFirst()
					.orElseThrow((() -> new IllegalStateException("No customer contract period!")));

			customerContractPeriodId = customerContractPeriodEO.getCustomerContractPeriodId();
			usedCustomerContractCarModelBonusSet = resolveCustomerContractCarModelBonusSetWithCarBonusApplication(customerContractPeriodEO);
		}
		else {
			customerContractPeriodId = null;
			usedCustomerContractCarModelBonusSet = Collections.emptySet();
		}

		boolean carCountRequired = resolveIsCarCountRequired(aCustomerContractConditionEO);

		Map<BCcCarModelEO, BCiCustomerContractCarModelBonusITO> sourceCustomerContractCarModelBonusMap;
		if (aSourceCustomerContractBonusITO != null) {
			BCcDataId sourceCustomerContractPeriodId = aSourceCustomerContractBonusITO.getCustomerContractPeriodId();

			BCcCustomerContractPeriodEO sourceCustomerContractPeriodEO = customerDAO.getCustomerContractPeriod(
					sourceCustomerContractPeriodId,
					LockMode.NONE);
			List<BCcCustomerContractConditionCarModelEO> customerContractConditionCarModelList = customerDAO.resolveCustomerContractConditionCarModelList(
					sourceCustomerContractPeriodEO.getCustomerContractConditionId(),
					sourceCustomerContractPeriodEO.getCustomerContractPeriodId());

			sourceCustomerContractCarModelBonusMap = new HashMap<>();

			List<BCiCustomerContractCarModelBonusITO> carModelBonusList = aSourceCustomerContractBonusITO.getCarModelBonusList();
			Map<BCcDataId, BCiCustomerContractCarModelBonusITO> carModelBonusMap = new HashMap<>();
			for (BCiCustomerContractCarModelBonusITO customerContractCarModelBonusITO : carModelBonusList) {
				carModelBonusMap.put(customerContractCarModelBonusITO.getCustomerContractConditionCarModelId(), customerContractCarModelBonusITO);
			}

			for (BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO : customerContractConditionCarModelList) {
				BCiCustomerContractCarModelBonusITO customerContractCarModelBonusITO = carModelBonusMap.get(customerContractConditionCarModelEO.getCustomerContractConditionCarModelId());
				if (customerContractCarModelBonusITO != null) {
					sourceCustomerContractCarModelBonusMap.put(customerContractConditionCarModelEO.getCarModel(), customerContractCarModelBonusITO);
				}
			}
		}
		else {
			sourceCustomerContractCarModelBonusMap = Collections.emptyMap();
		}

		Map<BCcCustomerContractAdvertisingSubsidyEO, String> customerContractAdvertisingSubsidyIdentMap = resolveCustomerContractAdvertisingSubsidyIdentMap(
				aCustomerContractEO);

		List<BCcCustomerContractConditionCarModelEO> customerContractConditionCarModelList = customerDAO.resolveCustomerContractConditionCarModelList(
				aCustomerContractConditionEO.getCustomerContractConditionId(),
				customerContractPeriodId);
		List<T> carModelBonusList = new ArrayList<>(customerContractConditionCarModelList.size());

		for (BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO : customerContractConditionCarModelList) {

			BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO = aCustomerContractCarModelBonusMap.get(
					customerContractConditionCarModelEO);
			BCcCustomerContractConditionCarModelBonusEO customerContractConditionCarModelBonusEO = aCustomerContractConditionCarModelBonusMap.get(
					customerContractConditionCarModelEO);

			if (customerContractConditionCarModelEO.isActive() || customerContractCarModelBonusEO != null) {

				BCiCustomerContractCarModelBonusITO sourceCustomerContractCarModelBonusITO = sourceCustomerContractCarModelBonusMap.get(
						customerContractConditionCarModelEO.getCarModel());

				boolean addCarModel = (!aOnlyCarModelsWithDiscount
						|| ((customerContractCarModelBonusEO != null) && (customerContractCarModelBonusEO.getDiscount() != null)))
						&& (aCustomerContractConditionEO.isNotUsedCarModelsAllowed() || customerContractCarModelBonusEO != null
						|| sourceCustomerContractCarModelBonusITO != null);

				if (addCarModel) {
					boolean carBonusApplicationApplied = usedCustomerContractCarModelBonusSet.contains(customerContractCarModelBonusEO);

					T customerContractCarModelBonusOTO = resolveCustomerContractCarModelBonus(
							aTOClass,
							aSessionUser,
							customerContractConditionCarModelEO,
							customerContractCarModelBonusEO,
							customerContractConditionCarModelBonusEO,
							customerContractAdvertisingSubsidyIdentMap,
							sourceCustomerContractCarModelBonusITO,
							aCustomerContractAdvertisingSubsidyDataITO,
							carBonusApplicationApplied,
							carCountRequired,
							aCarModelCommentModificationPermissionLevel,
							aCarCountModificationPermissionLevel,
							aDiscountModificationPermissionLevel,
							aBonusModificationPermissionLevel,
							aVolumeBonusModificationPermissionLevel,
							aActionBonusModificationPermissionLevel,
							aBonusCommentModificationPermissionLevel,
							aAdvertisingSubsidyModificationPermissionLevel,
							aActionCodeModificationPermissionLevel);

					carModelBonusList.add(customerContractCarModelBonusOTO);
				}
			}
		}

		return carModelBonusList;
	}

	/**
	 * @param aTOClass TO class
	 * @param aSessionUser The session user
	 * @param aCustomerContractConditionCarModelEO the customer contract condition car model
	 * @param aCustomerContractCarModelBonusEO the customer contract car model bonus
	 * @param aCustomerContractConditionCarModelBonusEO the customer contract condition car model
	 * 		bonus
	 * @param aCustomerContractAdvertisingSubsidyIdentMap the map with customer contract advertising
	 * 		subsidy
	 * @param aSourceCustomerContractCarModelBonusITO the source data for copying
	 * @param aCustomerContractAdvertisingSubsidyDataITO the current customer contract advertising
	 * 		subsidy data
	 * @param aCarBonusApplicationApplied Indicates whether the car bonus application has been created
	 * 		for this car model
	 * @param aCarCountRequired Indicates whether the number of cars is required when entering the
	 * 		discount value
	 * @param aCarModelCommentModificationPermissionLevel Permission level
	 * @param aCarCountModificationPermissionLevel Permission level
	 * @param aDiscountModificationPermissionLevel Permission level
	 * @param aBonusModificationPermissionLevel Permission level
	 * @param aVolumeBonusModificationPermissionLevel Permission level
	 * @param aActionBonusModificationPermissionLevel Permission level
	 * @param aBonusCommentModificationPermissionLevel Permission level
	 * @param aAdvertisingSubsidyModificationPermissionLevel Permission level
	 * @param aActionCodeModificationPermissionLevel Permission level
	 * @return the customer contract car model bonus
	 */
	private <T extends BCiCustomerContractCarModelBonusInfoOTO> T resolveCustomerContractCarModelBonus(
			Class<T> aTOClass,
			BCiSessionUser aSessionUser,
			BCcCustomerContractConditionCarModelEO aCustomerContractConditionCarModelEO,
			BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonusEO,
			BCcCustomerContractConditionCarModelBonusEO aCustomerContractConditionCarModelBonusEO,
			Map<BCcCustomerContractAdvertisingSubsidyEO, String> aCustomerContractAdvertisingSubsidyIdentMap,
			BCiCustomerContractCarModelBonusITO aSourceCustomerContractCarModelBonusITO,
			BCiCustomerContractAdvertisingSubsidyDataITO aCustomerContractAdvertisingSubsidyDataITO,
			boolean aCarBonusApplicationApplied,
			boolean aCarCountRequired,
			BCnPermissionLevel aCarModelCommentModificationPermissionLevel,
			BCnPermissionLevel aCarCountModificationPermissionLevel,
			BCnPermissionLevel aDiscountModificationPermissionLevel,
			BCnPermissionLevel aBonusModificationPermissionLevel,
			BCnPermissionLevel aVolumeBonusModificationPermissionLevel,
			BCnPermissionLevel aActionBonusModificationPermissionLevel,
			BCnPermissionLevel aBonusCommentModificationPermissionLevel,
			BCnPermissionLevel aAdvertisingSubsidyModificationPermissionLevel,
			BCnPermissionLevel aActionCodeModificationPermissionLevel) {

		BCnPermissionLevel carModelModificationPermissionLevel;
		BCnPermissionLevel carModelDeletionPermissionLevel;
		BCnPermissionLevel assignedCarModelRemovalPermissionLevel;
		BCnPermissionLevel carModelAffectedLcdvCodesReportGenerationPermissionLevel;

		if (aCustomerContractConditionCarModelEO.getCustomerContractConditionCarModelId() != null) {
			carModelModificationPermissionLevel = customerSecurityResolver.resolveCustomerContractPeriodCarModelModificationPermissionLevel(
					aSessionUser,
					null,
					null,
					aCustomerContractConditionCarModelEO.getCustomerContractConditionCarModelId());
			carModelDeletionPermissionLevel = customerSecurityResolver.resolveCustomerContractPeriodCarModelDeletionPermissionLevel(
					aSessionUser,
					null,
					null,
					null,
					aCustomerContractConditionCarModelEO.getCustomerContractConditionCarModelId());
			carModelAffectedLcdvCodesReportGenerationPermissionLevel = customerSecurityResolver.resolveCustomerContractPeriodCarModelAffectedLcdvCodesReportGenerationPermissionLevel(
					aSessionUser,
					null,
					null,
					null,
					aCustomerContractConditionCarModelEO.getCustomerContractConditionCarModelId());
			assignedCarModelRemovalPermissionLevel = customerSecurityResolver.resolveAssignedCustomerContractPeriodCarModelRemovalPermissionLevel(
					aSessionUser,
					null,
					null,
					null,
					aCustomerContractConditionCarModelEO.getCustomerContractConditionCarModelId(),
					aCustomerContractCarModelBonusEO != null ? aCustomerContractCarModelBonusEO.getCustomerContractCarModelBonusId() : null);
		}
		else {
			carModelModificationPermissionLevel = BCnPermissionLevel.ENABLED;
			carModelDeletionPermissionLevel = BCnPermissionLevel.ENABLED;
			assignedCarModelRemovalPermissionLevel = BCnPermissionLevel.ENABLED;
			carModelAffectedLcdvCodesReportGenerationPermissionLevel = BCnPermissionLevel.HIDDEN;
		}

		T customerContractCarModelBonusOTO;

		if (aTOClass == BCiCustomerContractCarModelBonusReportDataOTO.class) {
			customerContractCarModelBonusOTO = aTOClass.cast(customerContractTOHelper.fillCustomerContractCarModelBonusReportDataOTO(
					new BCcgdCustomerContractCarModelBonusReportDataOTO(),
					aCustomerContractConditionCarModelEO,
					aCustomerContractCarModelBonusEO,
					aCustomerContractConditionCarModelBonusEO,
					aCustomerContractAdvertisingSubsidyIdentMap,
					aSourceCustomerContractCarModelBonusITO,
					aCustomerContractAdvertisingSubsidyDataITO,
					aCarBonusApplicationApplied,
					aCarCountRequired,
					resolveContractReportDiscountValue(aSessionUser, aCustomerContractConditionCarModelEO, aCustomerContractCarModelBonusEO),
					carModelModificationPermissionLevel,
					carModelDeletionPermissionLevel,
					assignedCarModelRemovalPermissionLevel,
					carModelAffectedLcdvCodesReportGenerationPermissionLevel,
					aCarModelCommentModificationPermissionLevel,
					aCarCountModificationPermissionLevel,
					aDiscountModificationPermissionLevel,
					aBonusModificationPermissionLevel,
					aVolumeBonusModificationPermissionLevel,
					aActionBonusModificationPermissionLevel,
					aBonusCommentModificationPermissionLevel,
					aAdvertisingSubsidyModificationPermissionLevel,
					aActionCodeModificationPermissionLevel));
		}
		else if (aTOClass == BCiCustomerContractCarModelBonusOTO.class) {
			customerContractCarModelBonusOTO = aTOClass.cast(customerContractTOHelper.fillCustomerContractCarModelBonusOTO(
					new BCcgdCustomerContractCarModelBonusOTO(),
					aCustomerContractConditionCarModelEO,
					aCustomerContractCarModelBonusEO,
					aCustomerContractConditionCarModelBonusEO,
					aCustomerContractAdvertisingSubsidyIdentMap,
					aSourceCustomerContractCarModelBonusITO,
					aCustomerContractAdvertisingSubsidyDataITO,
					aCarBonusApplicationApplied,
					aCarCountRequired,
					carModelModificationPermissionLevel,
					carModelDeletionPermissionLevel,
					assignedCarModelRemovalPermissionLevel,
					carModelAffectedLcdvCodesReportGenerationPermissionLevel,
					aCarModelCommentModificationPermissionLevel,
					aCarCountModificationPermissionLevel,
					aDiscountModificationPermissionLevel,
					aBonusModificationPermissionLevel,
					aVolumeBonusModificationPermissionLevel,
					aActionBonusModificationPermissionLevel,
					aBonusCommentModificationPermissionLevel,
					aAdvertisingSubsidyModificationPermissionLevel,
					aActionCodeModificationPermissionLevel));
		}
		else if (aTOClass == BCiCustomerContractCarModelBonusInfoOTO.class) {
			customerContractCarModelBonusOTO = aTOClass.cast(customerContractTOHelper.fillCustomerContractCarModelBonusInfoOTO(
					new BCcgdCustomerContractCarModelBonusInfoOTO(),
					aCustomerContractConditionCarModelEO,
					aCustomerContractCarModelBonusEO,
					aCustomerContractConditionCarModelBonusEO,
					aSourceCustomerContractCarModelBonusITO));
		}
		else {
			throw new BCxFatalException("Invalid TO class [" + aTOClass.getSimpleName() + "]!");
		}

		return customerContractCarModelBonusOTO;
	}

	/**
	 * Resolves the list of customer contract special bonuses
	 *
	 * @param aCustomerContractPeriodEO the customer contract period
	 * @param aCustomerContractConditionEO the customer contract condition
	 * @return the list of customer contract special bonuses
	 */
	private List<BCiCustomerContractSpecialBonusOTO> resolveCustomerContractSpecialBonusList(
			BCcCustomerContractPeriodEO aCustomerContractPeriodEO,
			BCcCustomerContractConditionEO aCustomerContractConditionEO,
			BCiCustomerContractBonusITO aSourceCustomerContractBonusITO,
			BCnPermissionLevel aCustomerContractSpecialBonusModificationPermissionLevel) {

		Map<BCcCustomerContractConditionSpecialBonusEO, Boolean> customerContractSpecialBonusMap = new HashMap<>();
		BCcCustomerContractConditionEO customerContractConditionEO;
		if ((aCustomerContractPeriodEO == null) || (aSourceCustomerContractBonusITO != null)
				|| (!BCsObjectUtils.objectsEqual(aCustomerContractConditionEO, aCustomerContractPeriodEO.getCustomerContractCondition()))) {
			customerContractConditionEO = aCustomerContractConditionEO;

			if ((aSourceCustomerContractBonusITO != null)
					&& BCnPermissionLevel.ENABLED.equals(aCustomerContractSpecialBonusModificationPermissionLevel)) {
				if (BCsObjectUtils.objectsEqual(
						customerContractConditionEO.getCustomerContractConditionId(),
						aSourceCustomerContractBonusITO.getCustomerContractConditionId())) {

					List<BCcDataId> customerContractSpecialBonusList = aSourceCustomerContractBonusITO.getCustomerContractSpecialBonusList();

					List<BCcCustomerContractConditionSpecialBonusEO> customerContractConditionSpecialBonusCollection = customerContractConditionEO.getCustomerContractConditionSpecialBonusCollection();
					for (BCcCustomerContractConditionSpecialBonusEO customerContractConditionSpecialBonusEO : customerContractConditionSpecialBonusCollection) {
						if (!customerContractConditionSpecialBonusEO.isReadonly()) {
							boolean available = customerContractSpecialBonusList.contains(customerContractConditionSpecialBonusEO.getCustomerContractConditionSpecialBonusId());
							customerContractSpecialBonusMap.put(customerContractConditionSpecialBonusEO, available);
						}
					}
				}
			}
		}
		else {
			customerContractConditionEO = aCustomerContractPeriodEO.getCustomerContractCondition();

			Collection<BCcCustomerContractSpecialBonusEO> customerContractSpecialBonusCollection = aCustomerContractPeriodEO.getCustomerContractSpecialBonusCollection();
			for (BCcCustomerContractSpecialBonusEO customerContractSpecialBonusEO : customerContractSpecialBonusCollection) {
				customerContractSpecialBonusMap.put(
						customerContractSpecialBonusEO.getCustomerContractConditionSpecialBonus(),
						customerContractSpecialBonusEO.isAvailable());
			}
		}

		List<BCcCustomerContractConditionSpecialBonusEO> customerContractConditionSpecialBonusCollection = customerContractConditionEO.getCustomerContractConditionSpecialBonusCollection();

		List<BCiCustomerContractSpecialBonusOTO> customerContractSpecialBonusList = new ArrayList<>(
				customerContractConditionSpecialBonusCollection.size());
		for (BCcCustomerContractConditionSpecialBonusEO customerContractConditionSpecialBonusEO : customerContractConditionSpecialBonusCollection) {

			BCnPermissionLevel customerContractSpecialBonusModificationPermissionLevel = aCustomerContractSpecialBonusModificationPermissionLevel;
			if (BCnPermissionLevel.ENABLED.equals(customerContractSpecialBonusModificationPermissionLevel)
					&& customerContractConditionSpecialBonusEO.isReadonly()) {
				customerContractSpecialBonusModificationPermissionLevel = BCnPermissionLevel.DISABLED;
			}

			Boolean available = customerContractSpecialBonusMap.remove(customerContractConditionSpecialBonusEO);
			boolean used = available == null ? customerContractConditionSpecialBonusEO.isAvailable() : available;

			BCiCustomerContractSpecialBonusOTO customerContractSpecialBonusOTO = customerContractTOHelper.fillCustomerContractSpecialBonusOTO(
					new BCcgdCustomerContractSpecialBonusOTO(),
					customerContractConditionSpecialBonusEO,
					used,
					customerContractSpecialBonusModificationPermissionLevel);
			customerContractSpecialBonusList.add(customerContractSpecialBonusOTO);
		}

		if (!customerContractSpecialBonusMap.isEmpty()) {
			throw new IllegalStateException("The customer contract special bonus map is not empty!");
		}

		return customerContractSpecialBonusList;
	}

	/**
	 * Resolves special discount value for contract reports
	 *
	 * @param aSessionUser The session user
	 * @param aCustomerContractConditionCarModelEO The source data
	 * @param aCustomerContractCarModelBonusEO The source data
	 * @return discount value
	 */
	private String resolveContractReportDiscountValue(
			BCiSessionUser aSessionUser,
			BCcCustomerContractConditionCarModelEO aCustomerContractConditionCarModelEO,
			BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonusEO) {

		if (aCustomerContractCarModelBonusEO == null) {
			return null;
		}

		BigDecimal discount = aCustomerContractCarModelBonusEO.getDiscount();
		if (new BigDecimal(0).compareTo(discount) != 0) {
			return null;

		}

		BCcCarModelEO carModelEO = aCustomerContractConditionCarModelEO.getCarModel();
		if (!"iOn".equals(carModelEO.getCarModelName())) {
			return null;
		}

		BCcCustomerContractConditionEO customerContractConditionEO = aCustomerContractConditionCarModelEO.getCustomerContractCondition();
		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		calendar.set(Calendar.YEAR, 2015);
		calendar.set(Calendar.MONTH, Calendar.SEPTEMBER);
		calendar.set(Calendar.DAY_OF_MONTH, 1);

		Date relevantBaseConditionValidSince = BCsDateTimeUtils.resolveStartOfDay(
				calendar.getTime(),
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());
		if (!BCsObjectUtils.objectsEqual(relevantBaseConditionValidSince, customerContractConditionEO.getValidSince())) {
			return null;
		}

		String customerContractTypeCode = customerContractConditionEO.getCustomerContractType().getCustomerContractTypeCode();

		if (BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_SUPPLY_AGREEMENT_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_GENERAL_AGREEMENT_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_ASSOCIATION_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_SPECIAL_COMMERCIAL_CARS_PRODUCER_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_SPECIAL_COMMERCIAL_CARS_PRODUCER_TYPE_2_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_SUPPLY_AGREEMENT_TYPE_G_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_SUPPLY_AGREEMENT_TYPE_G1_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_SUPPLY_AGREEMENT_TYPE_G2_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_SUPPLY_AGREEMENT_TYPE_G_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_CIT_BK_WITH_SUPPLY_AGREEMENT_TYPE_G_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_CIT_BK_WITH_SUPPLY_AGREEMENT_TYPE_G1_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_CIT_BK_WITH_SUPPLY_AGREEMENT_TYPE_G2_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_CIT_SPECIAL_CUSTOMER_GROUP_K_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_CIT_SUPPLY_AGREEMENT_TYPE_G_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_DS_SPECIAL_CUSTOMER_GROUP_K_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_DS_SUPPLY_AGREEMENT_TYPE_G_CODE.equals(customerContractTypeCode)) {
			return "auf Antrage";
		}

		return null;
	}

	@Override
	public BCiMessageOTO updateCustomerContract(
			BCiSessionUser aSessionUser,
			BCcCustomerContractEO aCustomerContractEO,
			BCiCustomerContractITO aCustomerContractITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId customerContractId = aCustomerContractEO.getCustomerContractId();
		boolean isNewCustomerContract = customerContractId == null;

		/* Data loading */
		BCcCustomerEO customerEO = aCustomerContractEO.getCustomer();
		BCcCustomerContractTypeEO customerContractTypeEO = customerDAO.getCustomerContractType(aCustomerContractITO.getContractTypeId());
		BCcUserRoleDefinitionEO responsibleUserRoleDefinitionEO;
		if (aCustomerContractITO.getResponsibleUserRole() == null) {
			responsibleUserRoleDefinitionEO = null;
		}
		else {
			responsibleUserRoleDefinitionEO = systemDAO.getUserRoleDefinition(aCustomerContractITO.getResponsibleUserRole());
		}
		boolean newContractNotRequired = BCnCustomerContractExtensionType.NOT_REQUIRED.equals(aCustomerContractITO.getContractExtensionType());
		BCcUserEO currentUserEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

		/* Date normalization */
		Date customerContractValidSince = aCustomerContractITO.getValidSince();
		customerContractValidSince = BCsDateTimeUtils.resolveStartOfDay(
				customerContractValidSince,
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		Date customerContractValidUntil = aCustomerContractITO.getValidUntil();
		customerContractValidUntil = BCsDateTimeUtils.resolveEndOfDay(
				customerContractValidUntil,
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		/* Data validation */
		BCnPermissionLevel validSinceModificationPermissionLevel = customerSecurityResolver.resolveValidSinceModificationPermissionLevel(
				aSessionUser,
				customerContractId);
		BCnPermissionLevel validUntilModificationPermissionLevel = customerSecurityResolver.resolveValidUntilModificationPermissionLevel(
				aSessionUser,
				customerContractId);
		BCnPermissionLevel contractTypeModificationPermissionLevel = customerSecurityResolver.resolveContractTypeModificationPermissionLevel(
				aSessionUser,
				customerContractId);
		BCnPermissionLevel contractStateModificationPermissionLevel = customerSecurityResolver.resolveContractStateModificationPermissionLevel(
				aSessionUser,
				customerContractId);
		BCnPermissionLevel contractExtensionTypeModificationPermissionLevel = customerSecurityResolver.resolveContractExtensionTypeModificationPermissionLevel(
				aSessionUser,
				customerContractId);
		BCnPermissionLevel responsibleUserRoleModificationPermissionLevel = customerSecurityResolver.resolveResponsibleUserRoleModificationPermissionLevel(
				aSessionUser,
				customerContractId);
		BCnPermissionLevel commentModificationPermissionLevel = customerSecurityResolver.resolveCommentModificationPermissionLevel(
				aSessionUser,
				customerContractId);
		BCnPermissionLevel internalCommentModificationPermissionLevel = customerSecurityResolver.resolveInternalCommentModificationPermissionLevel(
				aSessionUser,
				customerContractId);
		BCnPermissionLevel certificateSubsidiariesFlagModificationPermissionLevel = customerSecurityResolver.resolveCertificateSubsidiariesFlagModificationPermissionLevel(
				aSessionUser,
				customerContractId);
		BCnPermissionLevel certificateEmployeeFlagModificationPermissionLevel = customerSecurityResolver.resolveCertificateEmployeeFlagModificationPermissionLevel(
				aSessionUser,
				customerContractId);
		BCnPermissionLevel appendixAFlagModificationPermissionLevel = customerSecurityResolver.resolveAppendixAFlagModificationPermissionLevel(
				aSessionUser,
				customerContractId);
		BCnPermissionLevel maximalEmployeeCertificateCountModificationPermissionLevel = customerSecurityResolver.resolveMaximalEmployeeCertificateCountModificationPermissionLevel(
				aSessionUser,
				customerContractId);
		BCnPermissionLevel advertisingSubsidyDataModificationPermissionLevel = customerSecurityResolver.resolveAdvertisingSubsidyDataModificationPermissionLevel(
				aSessionUser,
				customerContractId);

		Map<BCiCustomerContractBonusITO, BCcCustomerContractPeriodEO> customerContractPeriodMap = new HashMap<>();
		Map<BCiCustomerContractBonusITO, BCnPermissionLevel> customerContractPeriodModificationPermissionLevelMap = new HashMap<>();
		Map<BCiCustomerContractBonusITO, BCnPermissionLevel> customerContractPeriodCarModelAddingPermissionLevelMap = new HashMap<>();
		Map<BCiCustomerContractBonusITO, BCnPermissionLevel> carModelCommentModificationPermissionLevelMap = new HashMap<>();
		Map<BCiCustomerContractBonusITO, BCnPermissionLevel> carCountModificationPermissionLevelMap = new HashMap<>();
		Map<BCiCustomerContractBonusITO, BCnPermissionLevel> discountModificationPermissionLevelMap = new HashMap<>();
		Map<BCiCustomerContractBonusITO, BCnPermissionLevel> bonusModificationPermissionLevelMap = new HashMap<>();
		Map<BCiCustomerContractBonusITO, BCnPermissionLevel> actionBonusModificationPermissionLevelMap = new HashMap<>();
		Map<BCiCustomerContractBonusITO, BCnPermissionLevel> bonusCommentModificationPermissionLevelMap = new HashMap<>();
		Map<BCiCustomerContractBonusITO, BCnPermissionLevel> advertisingSubsidyModificationPermissionLevelMap = new HashMap<>();
		Map<BCiCustomerContractBonusITO, BCnPermissionLevel> actionCodeModificationPermissionLevelMap = new HashMap<>();
		Map<BCiCustomerContractBonusITO, BCnPermissionLevel> customerContractSpecialBonusModificationPermissionLevelMap = new HashMap<>();

		List<BCiCustomerContractBonusITO> customerContractBonusList = aCustomerContractITO.getContractBonusList();

		for (BCiCustomerContractBonusITO customerContractBonusITO : customerContractBonusList) {
			BCcDataId customerContractPeriodId = customerContractBonusITO.getCustomerContractPeriodId();
			Date newCustomerContractPeriodStartDate = customerContractBonusITO.getNewContractPeriodStartDate();

			BCcCustomerContractPeriodEO customerContractPeriodEO;
			if (isNewCustomerContract) {
				if (customerContractPeriodId != null) {
					throw new BCxInvalidDataException("The customer contract period has to be null for the new contract!");
				}
				if (newCustomerContractPeriodStartDate != null) {
					throw new BCxInvalidDataException("The customer contract period start date has to be null for the new contract!");
				}

				customerContractPeriodEO = null;
			}
			else {
				if (customerContractPeriodId == null) {
					if (newCustomerContractPeriodStartDate == null) {
						throw new BCxInvalidDataException("The customer contract period start date has to be specified for the new contract period!");
					}
					newCustomerContractPeriodStartDate = BCsDateTimeUtils.resolveStartOfDay(
							newCustomerContractPeriodStartDate,
							aSessionUser.getCurrentTimeZone(),
							aSessionUser.getCurrentLocale());

					BCcCustomerContractPeriodEO splitCustomerContractPeriodEO = customerDAO.findCustomerContractPeriod(
							customerContractId,
							newCustomerContractPeriodStartDate);
					if (splitCustomerContractPeriodEO == null) {
						throw new BCxInvalidDataException("No customer contract period has been found for the contract [" + customerContractId
								+ "] and the date [" + newCustomerContractPeriodStartDate + "]!");
					}

					Date customerContractPeriodMinimalStartDate = resolveNewCustomerContractPeriodMinimalStartDate(
							aSessionUser,
							splitCustomerContractPeriodEO,
							false);
					if (customerContractPeriodMinimalStartDate == null) {
						throw new BCxInvalidDataException("The customer contract period ["
								+ splitCustomerContractPeriodEO.getCustomerContractPeriodId() + "] can't be split!");
					}

					BCnPermissionLevel customerContractPeriodSplittingPermissionLevel = customerSecurityResolver.resolveCustomerContractPeriodSplittingPermissionLevel(
							aSessionUser,
							splitCustomerContractPeriodEO.getCustomerContractPeriodId());
					if (!BCnPermissionLevel.ENABLED.equals(customerContractPeriodSplittingPermissionLevel)) {
						throw new BCxInvalidDataException("The customer contract period ["
								+ splitCustomerContractPeriodEO.getCustomerContractPeriodId() + "] can't be split!");

					}

					if (newCustomerContractPeriodStartDate.before(customerContractPeriodMinimalStartDate)) {
						throw new BCxInvalidDataException("The new customer contract period can't start before ["
								+ customerContractPeriodMinimalStartDate + "]!");
					}

					if (newCustomerContractPeriodStartDate.after(splitCustomerContractPeriodEO.getValidUntil())) {
						throw new BCxInvalidDataException("The new customer contract period can't end after ["
								+ splitCustomerContractPeriodEO.getValidUntil() + "]!");
					}

					customerContractPeriodId = splitCustomerContractPeriodEO.getCustomerContractPeriodId();
					customerContractPeriodEO = null;
				}
				else {
					if (newCustomerContractPeriodStartDate != null) {
						throw new BCxInvalidDataException("The customer contract period start date has to be null for the existing contract period!");
					}

					customerContractPeriodEO = customerDAO.getCustomerContractPeriod(customerContractPeriodId, LockMode.NONE);

					if (!BCsObjectUtils.objectsEqual(customerContractPeriodEO.getCustomerContract(), aCustomerContractEO)) {
						throw new BCxInvalidDataException("Invalid customer contract context for the customer contract period ["
								+ customerContractBonusITO.getCustomerContractPeriodId() + "]!");
					}
				}

			}

			BCnPermissionLevel customerContractPeriodModificationPermissionLevel = customerSecurityResolver.resolveCustomerContractPeriodModificationPermissionLevel(
					aSessionUser,
					customerContractPeriodId);
			BCnPermissionLevel customerContractPeriodCarModelAddingPermissionLevel = customerSecurityResolver.resolveCustomerContractPeriodCarModelAddingPermissionLevel(
					aSessionUser,
					customerContractId,
					customerContractPeriodId,
					customerContractBonusITO.getCustomerContractConditionId());
			BCnPermissionLevel carModelCommentModificationPermissionLevel = customerSecurityResolver.resolveCarModelCommentModificationPermissionLevel(
					aSessionUser,
					customerContractId,
					customerContractPeriodId);
			BCnPermissionLevel carCountModificationPermissionLevel = customerSecurityResolver.resolveCarCountModificationPermissionLevel(
					aSessionUser,
					customerContractId,
					customerContractPeriodId);
			BCnPermissionLevel discountModificationPermissionLevel = customerSecurityResolver.resolveDiscountModificationPermissionLevel(
					aSessionUser,
					customerContractId,
					customerContractPeriodId);
			BCnPermissionLevel bonusModificationPermissionLevel = customerSecurityResolver.resolveBonusModificationPermissionLevel(
					aSessionUser,
					customerContractId,
					customerContractPeriodId,
					customerContractBonusITO.getCustomerContractConditionId());
			BCnPermissionLevel actionBonusModificationPermissionLevel = customerSecurityResolver.resolveActionBonusModificationPermissionLevel(
					aSessionUser,
					customerContractId,
					customerContractPeriodId,
					customerContractBonusITO.getCustomerContractConditionId());
			BCnPermissionLevel bonusCommentModificationPermissionLevel = customerSecurityResolver.resolveBonusCommentModificationPermissionLevel(
					aSessionUser,
					customerContractId,
					customerContractPeriodId);
			BCnPermissionLevel advertisingSubsidyModificationPermissionLevel = customerSecurityResolver.resolveAdvertisingSubsidyModificationPermissionLevel(
					aSessionUser,
					customerContractId,
					customerContractPeriodId,
					aCustomerContractITO.isAdvertisingSubsidy());
			BCnPermissionLevel actionCodeModificationPermissionLevel = customerSecurityResolver.resolveActionCodeModificationPermissionLevel(
					aSessionUser,
					customerContractId,
					customerContractPeriodId,
					customerContractBonusITO.getCustomerContractConditionId());
			BCnPermissionLevel customerContractSpecialBonusModificationPermissionLevel = customerSecurityResolver.resolveCustomerContractSpecialBonusModificationPermissionLevel(
					aSessionUser,
					customerContractId,
					customerContractPeriodId,
					customerContractBonusITO.getCustomerContractConditionId());

			customerContractPeriodMap.put(customerContractBonusITO, customerContractPeriodEO);
			customerContractPeriodModificationPermissionLevelMap.put(customerContractBonusITO, customerContractPeriodModificationPermissionLevel);
			customerContractPeriodCarModelAddingPermissionLevelMap.put(
					customerContractBonusITO,
					customerContractPeriodCarModelAddingPermissionLevel);
			carModelCommentModificationPermissionLevelMap.put(customerContractBonusITO, carModelCommentModificationPermissionLevel);
			carCountModificationPermissionLevelMap.put(customerContractBonusITO, carCountModificationPermissionLevel);
			discountModificationPermissionLevelMap.put(customerContractBonusITO, discountModificationPermissionLevel);
			bonusModificationPermissionLevelMap.put(customerContractBonusITO, bonusModificationPermissionLevel);
			actionBonusModificationPermissionLevelMap.put(customerContractBonusITO, actionBonusModificationPermissionLevel);
			bonusCommentModificationPermissionLevelMap.put(customerContractBonusITO, bonusCommentModificationPermissionLevel);
			advertisingSubsidyModificationPermissionLevelMap.put(customerContractBonusITO, advertisingSubsidyModificationPermissionLevel);
			actionCodeModificationPermissionLevelMap.put(customerContractBonusITO, actionCodeModificationPermissionLevel);
			customerContractSpecialBonusModificationPermissionLevelMap.put(
					customerContractBonusITO,
					customerContractSpecialBonusModificationPermissionLevel);
		}

		validateCustomerContractDates(
				aSessionUser,
				customerEO,
				isNewCustomerContract ? null : aCustomerContractEO,
				customerContractValidSince,
				customerContractValidUntil,
				validSinceModificationPermissionLevel,
				validUntilModificationPermissionLevel);

		validateCustomerContractType(
				aSessionUser,
				customerEO.getDealer(),
				customerEO,
				isNewCustomerContract ? null : aCustomerContractEO,
				customerContractTypeEO,
				customerContractValidSince,
				contractTypeModificationPermissionLevel);

		validateCustomerContractState(
				aSessionUser,
				customerEO.getDealer(),
				customerEO,
				aCustomerContractEO,
				customerContractValidSince,
				customerContractValidUntil,
				customerContractTypeEO,
				aCustomerContractITO.isAdvertisingSubsidy(),
				aCustomerContractITO.getContractState(),
				contractStateModificationPermissionLevel);

		validateCustomerContractExtensionType(
				aCustomerContractEO,
				aCustomerContractITO.getContractExtensionType(),
				contractExtensionTypeModificationPermissionLevel);

		validateCustomerContractResponsibleUserRole(
				aSessionUser,
				customerEO,
				aCustomerContractEO,
				customerContractTypeEO,
				aCustomerContractITO.getContractState(),
				responsibleUserRoleDefinitionEO,
				responsibleUserRoleModificationPermissionLevel);

		validateCustomerContractMaximalEmployeeCertificateCount(
				aCustomerContractEO,
				aCustomerContractITO.getMaximalEmployeeCertificateCount(),
				maximalEmployeeCertificateCountModificationPermissionLevel);

		validateCustomerContractFieldValue(
				aCustomerContractITO.isCertificateSubsidiaries(),
				aCustomerContractEO.isCertificateSubsidiaries(),
				true,
				certificateSubsidiariesFlagModificationPermissionLevel,
				"certificate subsidiaries flag");
		validateCustomerContractFieldValue(
				aCustomerContractITO.isCertificateEmployee(),
				aCustomerContractEO.isCertificateEmployee(),
				true,
				certificateEmployeeFlagModificationPermissionLevel,
				"certificate employee flag");
		validateCustomerContractFieldValue(
				aCustomerContractITO.isAppendixA(),
				aCustomerContractEO.isAppendixA(),
				true,
				appendixAFlagModificationPermissionLevel,
				"appendix A flag");
		validateCustomerContractFieldValue(
				aCustomerContractITO.getComment(),
				aCustomerContractEO.getComment(),
				false,
				commentModificationPermissionLevel,
				"comment");
		validateCustomerContractFieldValue(
				aCustomerContractITO.getInternalComment(),
				aCustomerContractEO.getInternalComment(),
				false,
				internalCommentModificationPermissionLevel,
				"internal comment");
		validateCustomerContractAdvertisingSubsidyData(
				customerContractTypeEO,
				customerEO,
				aCustomerContractITO.isAdvertisingSubsidy(),
				aCustomerContractEO.isAdvertisingSubsidySupported(),
				aCustomerContractITO.getDealerNumberForCustomer(),
				aCustomerContractEO.getDealerNumberForCustomer(),
				aCustomerContractITO.getAdvertisingSubsidyType(),
				aCustomerContractEO.getAdvertisingSubsidyType(),
				aCustomerContractITO.getAdvertisingSubsidyAssignmentType(),
				aCustomerContractITO.getGlobalAdvertisingSubsidy(),
				aCustomerContractEO.getGlobalAdvertisingSubsidy(),
				aCustomerContractITO.getAdvertisingSubsidyList(),
				aCustomerContractEO.getCustomerContractAdvertisingSubsidyCollection(),
				advertisingSubsidyDataModificationPermissionLevel);

		boolean originalAdvertisingSubsidySupported = aCustomerContractEO.isAdvertisingSubsidySupported();

		boolean advertisingSubsidyChanged = resolveAdvertisingSubsidyChanged(aCustomerContractEO, aCustomerContractITO);

		/* Update the customer */
		updateBusinessCustomerNumber(customerEO, aCustomerContractITO);

		/* Update the customer contract */
		aCustomerContractEO.setValidSince(customerContractValidSince);
		aCustomerContractEO.setValidUntil(customerContractValidUntil);
		aCustomerContractEO.setCertificateSubsidiaries(aCustomerContractITO.isCertificateSubsidiaries());
		aCustomerContractEO.setCertificateEmployee(aCustomerContractITO.isCertificateEmployee());
		aCustomerContractEO.setAppendixA(aCustomerContractITO.isAppendixA());
		aCustomerContractEO.setMaxEmployeeCertificates(aCustomerContractITO.getMaximalEmployeeCertificateCount());
		aCustomerContractEO.setComment(aCustomerContractITO.getComment());
		aCustomerContractEO.setInternalComment(aCustomerContractITO.getInternalComment());
		aCustomerContractEO.setAdvertisingSubsidySupported(aCustomerContractITO.isAdvertisingSubsidy());
		aCustomerContractEO.setDealerNumberForCustomer(aCustomerContractITO.getDealerNumberForCustomer());
		aCustomerContractEO.setAdvertisingSubsidyType(aCustomerContractITO.getAdvertisingSubsidyType());
		aCustomerContractEO.setGlobalAdvertisingSubsidy(aCustomerContractITO.getGlobalAdvertisingSubsidy());

		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = aCustomerContractEO.getLastCustomerContractHistory();
		boolean createNewCustomerContractHistory;
		if (lastCustomerContractHistoryEO != null) {
			createNewCustomerContractHistory = !BCsObjectUtils.objectsEqual(
					lastCustomerContractHistoryEO.getContractType(),
					customerContractTypeEO)
					|| !BCsObjectUtils.objectsEqual(lastCustomerContractHistoryEO.getContractState(), aCustomerContractITO.getContractState())
					|| !BCsObjectUtils.objectsEqual(lastCustomerContractHistoryEO.getResponsibleUserRoleDefinition(), responsibleUserRoleDefinitionEO)
					|| !BCsObjectUtils.objectsEqual(lastCustomerContractHistoryEO.isNewContractNotRequired(), newContractNotRequired);
		}
		else {
			createNewCustomerContractHistory = true;
		}

		BCcCustomerContractHistoryEO customerContractHistoryEO;
		if (createNewCustomerContractHistory) {
			customerContractHistoryEO = new BCcCustomerContractHistoryEO();
			customerContractHistoryEO.setCustomerContract(aCustomerContractEO);
			customerContractHistoryEO.setContractType(customerContractTypeEO);
			customerContractHistoryEO.setContractUsageType(customerContractTypeEO.getCustomerContractUsageType());
			customerContractHistoryEO.setContractState(aCustomerContractITO.getContractState());
			if ((lastCustomerContractHistoryEO != null)
					&& (BCsObjectUtils.objectsEqual(aCustomerContractITO.getContractState(), lastCustomerContractHistoryEO.getContractState()))) {
				customerContractHistoryEO.setContractStateChangedBy(lastCustomerContractHistoryEO.getContractStateChangedBy());
				customerContractHistoryEO.setContractStateChangedAt(lastCustomerContractHistoryEO.getContractStateChangedAt());
			}
			else {
				customerContractHistoryEO.setContractStateChangedBy(currentUserEO);
				customerContractHistoryEO.setContractStateChangedAt(currentDate);
			}
			customerContractHistoryEO.setResponsibleUserRoleDefinition(responsibleUserRoleDefinitionEO);
			customerContractHistoryEO.setNewContractNotRequired(newContractNotRequired);
		}
		else {
			customerContractHistoryEO = null;
		}

		if (isNewCustomerContract) {
			customerDAO.insertCustomerContract(aCustomerContractEO, customerContractHistoryEO);
		}
		else {
			customerDAO.updateCustomerContract(aCustomerContractEO, customerContractHistoryEO);
		}

		Map<String, BCcDataId> newCustomCarModelIdentMap = new HashMap<>();

		Map<String, BCcCustomerContractAdvertisingSubsidyEO> customerContractAdvertisingSubsidyIdentMap = new HashMap<>();
		boolean advertisingSubsidyListChanged = updateCustomerContractAdvertisingSubsidyList(
				aCustomerContractEO,
				aCustomerContractITO.getAdvertisingSubsidyList(),
				customerContractAdvertisingSubsidyIdentMap);

		customerCoreService.updateCustomerContracts(aSessionUser, customerEO.getCustomerId());
		customerCoreService.updateCustomerType(customerEO.getCustomerId());

		Set<BCcCustomerContractPeriodEO> updatedCustomerContractPeriodSet = new HashSet<>();

		if (isNewCustomerContract) {
			List<BCcCustomerContractConditionEO> customerContractConditionList = resolveCustomerContractConditionList(
					customerContractTypeEO,
					customerContractValidSince,
					customerContractValidUntil);

			if (customerContractConditionList.isEmpty()) {
				throw new IllegalStateException("No customer contract conditions have been found!");
			}

			if (customerContractConditionList.size() > 1) {
				BCnPermissionLevel customerContractCreationWithMoreContractPeriodsPermissionLevel = customerSecurityResolver.resolveCustomerContractCreationWithMoreContractPeriodsPermissionLevel(
						aSessionUser,
						customerEO.getCustomerId());

				if (!BCnPermissionLevel.ENABLED.equals(customerContractCreationWithMoreContractPeriodsPermissionLevel)) {
					throw new AccessDeniedException("The user is not allowed to create new contract with more periods!");
				}
			}

			if (customerContractBonusList.size() != 1) {
				throw new IllegalArgumentException(
						"Invalid list of contract bonuses! Only one contract bonus record is required when creating new contract!");
			}

			BCiCustomerContractBonusITO customerContractBonusITO = customerContractBonusList.get(0);

			BCnPermissionLevel customerContractPeriodModificationPermissionLevel = customerContractPeriodModificationPermissionLevelMap.get(
					customerContractBonusITO);
			BCnPermissionLevel customerContractPeriodCarModelAddingPermissionLevel = customerContractPeriodCarModelAddingPermissionLevelMap.get(
					customerContractBonusITO);
			BCnPermissionLevel carModelCommentModificationPermissionLevel = carModelCommentModificationPermissionLevelMap.get(
					customerContractBonusITO);
			BCnPermissionLevel carCountModificationPermissionLevel = carCountModificationPermissionLevelMap.get(customerContractBonusITO);
			BCnPermissionLevel discountModificationPermissionLevel = discountModificationPermissionLevelMap.get(customerContractBonusITO);
			BCnPermissionLevel bonusModificationPermissionLevel = bonusModificationPermissionLevelMap.get(customerContractBonusITO);
			BCnPermissionLevel actionBonusModificationPermissionLevel = actionBonusModificationPermissionLevelMap.get(customerContractBonusITO);
			BCnPermissionLevel bonusCommentModificationPermissionLevel = bonusCommentModificationPermissionLevelMap.get(customerContractBonusITO);
			BCnPermissionLevel advertisingSubsidyModificationPermissionLevel = advertisingSubsidyModificationPermissionLevelMap.get(
					customerContractBonusITO);
			BCnPermissionLevel actionCodeModificationPermissionLevel = actionCodeModificationPermissionLevelMap.get(customerContractBonusITO);
			BCnPermissionLevel customerContractSpecialBonusModificationPermissionLevel = customerContractSpecialBonusModificationPermissionLevelMap.get(
					customerContractBonusITO);

			BCcCustomerContractConditionEO lastCustomerContractConditionEO = customerContractConditionList.get(
					customerContractConditionList.size() - 1);

			for (BCcCustomerContractConditionEO customerContractConditionEO : customerContractConditionList) {

				Date customerContractPeriodValidSince = customerContractConditionEO.getValidSince();
				if (customerContractPeriodValidSince.before(customerContractValidSince)) {
					customerContractPeriodValidSince = customerContractValidSince;
				}

				Date customerContractPeriodValidUntil = customerContractConditionEO.getValidUntil();
				if (customerContractPeriodValidUntil.after(customerContractValidUntil)) {
					customerContractPeriodValidUntil = customerContractValidUntil;
				}

				BCcCustomerContractPeriodEO newCustomerContractPeriodEO = new BCcCustomerContractPeriodEO();
				newCustomerContractPeriodEO.setCustomerContract(aCustomerContractEO);
				newCustomerContractPeriodEO.setCustomerContractCondition(customerContractConditionEO);
				newCustomerContractPeriodEO.setValidSince(customerContractPeriodValidSince);
				newCustomerContractPeriodEO.setValidUntil(customerContractPeriodValidUntil);

				customerDAO.insertCustomerContractPeriod(newCustomerContractPeriodEO);

				boolean forceCustomerContractCarModelBonusUpdate = !lastCustomerContractConditionEO.equals(customerContractConditionEO);
				BCiCustomerContractBonusITO adjustedCustomerContractBonusITO = adjustCustomerContractBonusITO(
						customerContractBonusITO,
						customerContractConditionEO);

				updateCustomerContractPeriod(
						aSessionUser,
						aCustomerContractEO,
						newCustomerContractPeriodEO,
						adjustedCustomerContractBonusITO,
						customerContractAdvertisingSubsidyIdentMap,
						newCustomCarModelIdentMap,
						forceCustomerContractCarModelBonusUpdate,
						originalAdvertisingSubsidySupported,
						customerContractPeriodModificationPermissionLevel,
						contractTypeModificationPermissionLevel,
						customerContractPeriodCarModelAddingPermissionLevel,
						carModelCommentModificationPermissionLevel,
						carCountModificationPermissionLevel,
						discountModificationPermissionLevel,
						bonusModificationPermissionLevel,
						actionBonusModificationPermissionLevel,
						bonusCommentModificationPermissionLevel,
						advertisingSubsidyModificationPermissionLevel,
						actionCodeModificationPermissionLevel,
						customerContractSpecialBonusModificationPermissionLevel);

				updatedCustomerContractPeriodSet.add(newCustomerContractPeriodEO);
			}
		}
		else {
			for (BCiCustomerContractBonusITO customerContractBonusITO : customerContractBonusList) {

				BCcCustomerContractPeriodEO customerContractPeriodEO = customerContractPeriodMap.get(customerContractBonusITO);
				BCnPermissionLevel customerContractPeriodModificationPermissionLevel = customerContractPeriodModificationPermissionLevelMap.get(
						customerContractBonusITO);
				BCnPermissionLevel customerContractPeriodCarModelAddingPermissionLevel = customerContractPeriodCarModelAddingPermissionLevelMap.get(
						customerContractBonusITO);
				BCnPermissionLevel carModelCommentModificationPermissionLevel = carModelCommentModificationPermissionLevelMap.get(
						customerContractBonusITO);
				BCnPermissionLevel carCountModificationPermissionLevel = carCountModificationPermissionLevelMap.get(customerContractBonusITO);
				BCnPermissionLevel discountModificationPermissionLevel = discountModificationPermissionLevelMap.get(customerContractBonusITO);
				BCnPermissionLevel bonusModificationPermissionLevel = bonusModificationPermissionLevelMap.get(customerContractBonusITO);
				BCnPermissionLevel actionBonusModificationPermissionLevel = actionBonusModificationPermissionLevelMap.get(customerContractBonusITO);
				BCnPermissionLevel bonusCommentModificationPermissionLevel = bonusCommentModificationPermissionLevelMap.get(customerContractBonusITO);
				BCnPermissionLevel advertisingSubsidyModificationPermissionLevel = advertisingSubsidyModificationPermissionLevelMap.get(
						customerContractBonusITO);
				BCnPermissionLevel actionCodeModificationPermissionLevel = actionCodeModificationPermissionLevelMap.get(customerContractBonusITO);
				BCnPermissionLevel customerContractSpecialBonusModificationPermissionLevel = customerContractSpecialBonusModificationPermissionLevelMap.get(
						customerContractBonusITO);

				if (customerContractPeriodEO == null) {
					Date newCustomerContractPeriodStartDate = customerContractBonusITO.getNewContractPeriodStartDate();
					if (newCustomerContractPeriodStartDate == null) {
						throw new BCxInvalidDataException("The customer contract period start date has to be specified for the new contract period!");
					}
					newCustomerContractPeriodStartDate = BCsDateTimeUtils.resolveStartOfDay(
							newCustomerContractPeriodStartDate,
							aSessionUser.getCurrentTimeZone(),
							aSessionUser.getCurrentLocale());

					BCcCustomerContractPeriodEO splitCustomerContractPeriodEO = customerDAO.findCustomerContractPeriod(
							customerContractId,
							newCustomerContractPeriodStartDate);
					if (splitCustomerContractPeriodEO == null) {
						throw new BCxInvalidDataException("No customer contract period has been found for the contract [" + customerContractId
								+ "] and the date [" + newCustomerContractPeriodStartDate + "]!");
					}
					Date newCustomerContractPeriodValidUntil = splitCustomerContractPeriodEO.getValidUntil();

					BCcCustomerContractConditionEO customerContractConditionEO = customerDAO.getCustomerContractCondition(
							customerContractBonusITO.getCustomerContractConditionId(),
							LockMode.NONE);

					Date validUntil = BCsDateTimeUtils.add(newCustomerContractPeriodStartDate, -BCsDateTimeUtils.MILLISECONDS_PER_HOUR);
					validUntil = BCsDateTimeUtils.resolveEndOfDay(validUntil, aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());

					splitCustomerContractPeriodEO.setValidUntil(validUntil);

					customerDAO.flush();

					BCcCustomerContractPeriodEO newCustomerContractPeriodEO = new BCcCustomerContractPeriodEO();
					newCustomerContractPeriodEO.setCustomerContract(aCustomerContractEO);
					newCustomerContractPeriodEO.setCustomerContractCondition(customerContractConditionEO);
					newCustomerContractPeriodEO.setValidSince(newCustomerContractPeriodStartDate);
					newCustomerContractPeriodEO.setValidUntil(newCustomerContractPeriodValidUntil);

					customerContractPeriodEO = customerDAO.insertCustomerContractPeriod(newCustomerContractPeriodEO);
				}

				updateCustomerContractPeriod(
						aSessionUser,
						aCustomerContractEO,
						customerContractPeriodEO,
						customerContractBonusITO,
						customerContractAdvertisingSubsidyIdentMap,
						newCustomCarModelIdentMap,
						false,
						originalAdvertisingSubsidySupported,
						customerContractPeriodModificationPermissionLevel,
						contractTypeModificationPermissionLevel,
						customerContractPeriodCarModelAddingPermissionLevel,
						carModelCommentModificationPermissionLevel,
						carCountModificationPermissionLevel,
						discountModificationPermissionLevel,
						bonusModificationPermissionLevel,
						actionBonusModificationPermissionLevel,
						bonusCommentModificationPermissionLevel,
						advertisingSubsidyModificationPermissionLevel,
						actionCodeModificationPermissionLevel,
						customerContractSpecialBonusModificationPermissionLevel);

				updatedCustomerContractPeriodSet.add(customerContractPeriodEO);
			}
		}

		BCcCustomerContractPeriodEO lastCustomerContractPeriodEO = aCustomerContractEO.getLastCustomerContractPeriod();
		if (!BCsObjectUtils.objectsEqual(lastCustomerContractPeriodEO.getValidUntil(), aCustomerContractEO.getValidUntil())) {
			/* Update the last period when the global contract "until" date has been changed */
			while (lastCustomerContractPeriodEO.getValidSince().after(aCustomerContractEO.getValidUntil())) {
				customerDAO.deleteCustomerContractPeriod(lastCustomerContractPeriodEO);
				lastCustomerContractPeriodEO = aCustomerContractEO.getLastCustomerContractPeriod();
			}

			lastCustomerContractPeriodEO.setValidUntil(aCustomerContractEO.getValidUntil());
			customerContractConditionCoreService.splitCustomerContractPeriod(
					lastCustomerContractPeriodEO.getCustomerContractPeriodId(),
					BCnCustomerContractPeriodSplitStrategyType.COPY_PREVIOUS_BETTER_MANUALLY_CHANGED_CONTRACT_CONDITIONS,
					null);
		}

		updateCustomerContractAdvertisingSubsidy(
				aCustomerContractEO,
				advertisingSubsidyChanged || advertisingSubsidyListChanged,
				updatedCustomerContractPeriodSet);

		customerDAO.flush();

		if (BCnCustomerContractBonusType.CAR_COUNT_DEPENDENT_BONUS.equals(customerContractTypeEO.getCustomerContractBonusType())) {
			/* Update of the volume bonus */
			for (BCcCustomerContractPeriodEO updatedCustomerContractPeriodEO : updatedCustomerContractPeriodSet) {
				customerContractConditionCoreService.updateCustomerContractPeriodVolumeBonus(updatedCustomerContractPeriodEO.getCustomerContractPeriodId());
			}
		}

		/* Post insert/update validation */
		if (isNewCustomerContract) {
			validateCustomerContractCars(aCustomerContractEO);
		}
		validateCustomerContract(aSessionUser, aCustomerContractEO);
		validateCustomerContractCarModels(aCustomerContractEO);

		BCiMessageOTO messageOTO;

		if (BCnCustomerContractState.RELEASED.equals(aCustomerContractITO.getContractState())
				&& BCnCustomerContractState.ACTIVE.equals(aCustomerContractEO.getLastCustomerContractHistory().getContractState())) {

			messageOTO = customerContractTOHelper.fillMessageOTO(
					new BCcgdMessageOTO(),
					BCnMessageType.INFO,
					BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMERCONTRACT_FACADE_CUSTOMERCONTRACTBECOMESACTIVE));
		}
		else {
			messageOTO = null;
		}

		return messageOTO;
	}

	/**
	 * Validates the customer contract - general rules
	 *
	 * @param aCustomerContractEO the customer contract
	 */
	private void validateCustomerContractCarModels(BCcCustomerContractEO aCustomerContractEO) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		List<BCcCustomerContractPeriodEO> customerContractPeriodCollection = aCustomerContractEO.getCustomerContractPeriodCollection();
		for (BCcCustomerContractPeriodEO customerContractPeriodEO : customerContractPeriodCollection) {

			BCcCarModelSetEO carModelSetEO = customerContractPeriodEO.getCustomerContractCondition().getCarModelSet();
			if (carModelSetEO == null) {
				continue;
			}

			Collection<BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusCollection = customerContractPeriodEO.getCustomerContractCarModelBonusCollection();
			boolean hasCustomCarModel = customerContractCarModelBonusCollection.stream().anyMatch(aCustomerContractCarModelBonusEO ->
					aCustomerContractCarModelBonusEO.getCustomerContractConditionCarModel().getCustomerContractPeriod() != null);

			if (!hasCustomCarModel) {
				continue;
			}

			String contractPeriodName = BCsCommonUtils.formatShortDate(
					customerContractPeriodEO.getValidSince(),
					LocaleContextHolder.getTimeZone(),
					LocaleContextHolder.getLocale())
					+ " - "
					+ BCsCommonUtils.formatShortDate(
					customerContractPeriodEO.getValidUntil(),
					LocaleContextHolder.getTimeZone(),
					LocaleContextHolder.getLocale());

			List<BCcDataId> carModelIdList = customerContractCarModelBonusCollection.stream()
					.map(aCustomerContractCarModelBonusEO -> aCustomerContractCarModelBonusEO.getCustomerContractConditionCarModel().getCarModel().getCarModelId())
					.collect(Collectors.toList());

			List<BCcDataId> resultCarModelIdList = carCoreService.validateCarModelSet(carModelIdList);
			if (!resultCarModelIdList.isEmpty()) {
				List<BCcCarModelEO> carModelList = carDAO.getCarModelList(resultCarModelIdList);
				String carModelNames = carModelList.stream()
						.sorted(Comparator.comparing(BCcCarModelEO::getCarModelCode))
						.map(e -> e.getCarModelCode() + " " + e.getCarModelName())
						.collect(Collectors.joining(", "));

				throw localizableException(
						BCsLocalizator.getText(
								BCrgPSAFSBundle.CUSTOMERCONTRACT_FACADE_CONTRACTPERIODOVERLAPPINGCARMODELS,
								carModelNames,
								contractPeriodName),
						BCnMessageType.WARNING);
			}

			List<String> duplicatedCarModelNameList = customerContractCarModelBonusCollection.stream()
					.map(aCustomerContractCarModelBonusEO -> aCustomerContractCarModelBonusEO.getCustomerContractConditionCarModel().getCarModel().getCarModelName())
					.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
					.entrySet()
					.stream()
					.filter(e -> e.getValue() > 1)
					.map(Map.Entry::getKey)
					.collect(Collectors.toList());
			if (!duplicatedCarModelNameList.isEmpty()) {

				String carModelNames = duplicatedCarModelNameList.stream()
						.sorted()
						.collect(Collectors.joining(", "));

				throw localizableException(
						BCsLocalizator.getText(
								BCrgPSAFSBundle.CUSTOMERCONTRACT_FACADE_CONTRACTPERIODDUPLICATEDCARMODELS,
								carModelNames,
								contractPeriodName),
						BCnMessageType.WARNING);
			}
		}
	}

	private BCiCustomerContractBonusITO adjustCustomerContractBonusITO(
			BCiCustomerContractBonusITO aCustomerContractBonusITO,
			BCcCustomerContractConditionEO aCustomerContractConditionEO) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		boolean modifySpecialBonusList = false;
		List<BCcDataId> customerContractSpecialBonusList = new ArrayList<>();
		for (BCcDataId customerContractSpecialBonusId : aCustomerContractBonusITO.getCustomerContractSpecialBonusList()) {
			BCcCustomerContractConditionSpecialBonusEO customerContractConditionSpecialBonusEO = customerDAO.getCustomerContractConditionSpecialBonus(
					customerContractSpecialBonusId,
					LockMode.NONE);

			BCcCustomerContractConditionEO customerContractConditionEO = customerContractConditionSpecialBonusEO.getCustomerContractCondition();

			if (!BCsObjectUtils.objectsEqual(aCustomerContractConditionEO, customerContractConditionEO)) {
				modifySpecialBonusList = true;

				aCustomerContractConditionEO.getCustomerContractConditionSpecialBonusCollection().stream()
						.filter(e -> BCsObjectUtils.objectsEqual(e.getActionCode(), customerContractConditionSpecialBonusEO.getActionCode())
								&& BCsObjectUtils.objectsEqual(
								e.getActionName(),
								customerContractConditionSpecialBonusEO.getActionName())).map(BCcCustomerContractConditionSpecialBonusEO::getCustomerContractConditionSpecialBonusId)
						.findAny()
						.ifPresent(customerContractSpecialBonusList::add);
			}
		}

		if (modifySpecialBonusList) {
			BCcgdCustomerContractBonusITO customerContractBonusITO = new BCcgdCustomerContractBonusITO();
			BCsBeanUtils.copyObjectProperties(customerContractBonusITO, aCustomerContractBonusITO);

			customerContractBonusITO.setCustomerContractSpecialBonusList(customerContractSpecialBonusList);
			return customerContractBonusITO;
		}
		else {
			return aCustomerContractBonusITO;
		}

	}

	/**
	 * Updates the customer contract bonus
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractEO Customer contract EO
	 * @param aCustomerContractPeriodEO Customer contract period EO
	 * @param aCustomerContractBonusITO Customer contract bonus data
	 * @param aCustomerContractAdvertisingSubsidyIdentMap the map with advertising subsidy identifiers
	 * @param aNewCustomCarModelIdentMap the map with new custom car model identifiers
	 * @param aForceCustomerContractCarModelBonusUpdate Indicates whether the customer contract car
	 * 		model bonus can be updated
	 * @param aOriginalAdvertisingSubsidySupported Indicates whether the advertising subsidy has been
	 * 		supported before this change
	 * @param aCustomerContractPeriodModificationPermissionLevel Permission level
	 * @param aContractConditionModificationPermissionLevel Permission level
	 * @param aCustomerContractPeriodCarModelAddingPermissionLevel Permission level
	 * @param aCarModelCommentModificationPermissionLevel Permission level
	 * @param aCarCountModificationPermissionLevel Permission level
	 * @param aDiscountModificationPermissionLevel Permission level
	 * @param aBonusModificationPermissionLevel Permission level
	 * @param aActionBonusModificationPermissionLevel Permission level
	 * @param aBonusCommentModificationPermissionLevel Permission level
	 * @param aAdvertisingSubsidyModificationPermissionLevel Permission level
	 * @param aActionCodeModificationPermissionLevel Permission level
	 * @param aCustomerContractSpecialBonusModificationPermissionLevel Permission level
	 */
	private void updateCustomerContractPeriod(
			BCiSessionUser aSessionUser,
			BCcCustomerContractEO aCustomerContractEO,
			BCcCustomerContractPeriodEO aCustomerContractPeriodEO,
			BCiCustomerContractBonusITO aCustomerContractBonusITO,
			Map<String, BCcCustomerContractAdvertisingSubsidyEO> aCustomerContractAdvertisingSubsidyIdentMap,
			Map<String, BCcDataId> aNewCustomCarModelIdentMap,
			boolean aForceCustomerContractCarModelBonusUpdate,
			boolean aOriginalAdvertisingSubsidySupported,
			BCnPermissionLevel aCustomerContractPeriodModificationPermissionLevel,
			BCnPermissionLevel aContractConditionModificationPermissionLevel,
			BCnPermissionLevel aCustomerContractPeriodCarModelAddingPermissionLevel,
			BCnPermissionLevel aCarModelCommentModificationPermissionLevel,
			BCnPermissionLevel aCarCountModificationPermissionLevel,
			BCnPermissionLevel aDiscountModificationPermissionLevel,
			BCnPermissionLevel aBonusModificationPermissionLevel,
			BCnPermissionLevel aActionBonusModificationPermissionLevel,
			BCnPermissionLevel aBonusCommentModificationPermissionLevel,
			BCnPermissionLevel aAdvertisingSubsidyModificationPermissionLevel,
			BCnPermissionLevel aActionCodeModificationPermissionLevel,
			BCnPermissionLevel aCustomerContractSpecialBonusModificationPermissionLevel) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = aCustomerContractEO.getLastCustomerContractHistory();
		BCcCustomerContractTypeEO customerContractTypeEO = lastCustomerContractHistoryEO.getContractType();

		BCcCustomerContractPeriodEO firstCustomerContractPeriodEO = aCustomerContractEO.getFirstCustomerContractPeriod();
		boolean validSinceChanged = BCsObjectUtils.objectsEqual(firstCustomerContractPeriodEO, aCustomerContractPeriodEO)
				&& !BCsObjectUtils.objectsEqual(firstCustomerContractPeriodEO.getValidSince(), aCustomerContractEO.getValidSince());

		if (!BCnPermissionLevel.ENABLED.equals(aCustomerContractPeriodModificationPermissionLevel)) {

			if (validSinceChanged) {
				throw new BCxInvalidDataException("The selected contract period can't be modified!");
			}
		}
		else {
			/* The selected customer contract period is the last one */
			if (validSinceChanged) {
				aCustomerContractPeriodEO.setValidSince(aCustomerContractEO.getValidSince());
			}

			BCcCustomerContractConditionEO customerContractConditionEO = resolveCustomerContractCondition(
					customerContractTypeEO,
					aCustomerContractPeriodEO.getValidSince());

			if (!BCsObjectUtils.objectsEqual(aCustomerContractPeriodEO.getCustomerContractCondition(), customerContractConditionEO)) {

				if (!BCnPermissionLevel.ENABLED.equals(aContractConditionModificationPermissionLevel)) {
					throw new BCxInvalidDataException("The \"customer contract condition\" can't be modified!");
				}

				if (!BCsObjectUtils.objectsEqual(
						customerContractConditionEO.getCustomerContractConditionId(),
						aCustomerContractBonusITO.getCustomerContractConditionId())) {
					throw new BCxInvalidDataException("Invalid customer contract condition!");
				}

				aCustomerContractPeriodEO.setCustomerContractCondition(customerContractConditionEO);
				customerDAO.deleteAllCustomerContractCarModelBonuses(aCustomerContractPeriodEO);
				customerDAO.deleteAllCustomerContractSpecialBonuses(aCustomerContractPeriodEO);
				customerDAO.flush();
			}
		}

		updateCustomerContractSpecialBonusList(
				aCustomerContractPeriodEO,
				aCustomerContractBonusITO.getCustomerContractSpecialBonusList(),
				aCustomerContractSpecialBonusModificationPermissionLevel);

		updateCustomerContractCarModelBonusList(
				aSessionUser,
				aCustomerContractPeriodEO,
				aCustomerContractBonusITO.getCarModelBonusList(),
				aCustomerContractAdvertisingSubsidyIdentMap,
				aNewCustomCarModelIdentMap,
				aForceCustomerContractCarModelBonusUpdate,
				aOriginalAdvertisingSubsidySupported,
				aCustomerContractPeriodCarModelAddingPermissionLevel,
				aCarModelCommentModificationPermissionLevel,
				aCarCountModificationPermissionLevel,
				aDiscountModificationPermissionLevel,
				aBonusModificationPermissionLevel,
				aActionBonusModificationPermissionLevel,
				aBonusCommentModificationPermissionLevel,
				aAdvertisingSubsidyModificationPermissionLevel,
				aActionCodeModificationPermissionLevel);

		validateCustomerContractPeriod(
				aCustomerContractPeriodEO,
				aCarCountModificationPermissionLevel,
				aDiscountModificationPermissionLevel);
	}

	/**
	 * Updates the list of customer contract special bonuses
	 *
	 * @param aCustomerContractPeriodEO the customer contract period
	 * @param aCustomerContractSpecialBonusList the list of customer contract (condition) special
	 * 		bonus identifiers
	 * @param aCustomerContractSpecialBonusModificationPermissionLevel permission level
	 */
	private void updateCustomerContractSpecialBonusList(
			BCcCustomerContractPeriodEO aCustomerContractPeriodEO,
			List<BCcDataId> aCustomerContractSpecialBonusList,
			BCnPermissionLevel aCustomerContractSpecialBonusModificationPermissionLevel) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		Set<BCcDataId> customerContractConditionSpecialBonusIdSet = new HashSet<>(aCustomerContractSpecialBonusList);

		BCcCustomerContractConditionEO customerContractConditionEO = aCustomerContractPeriodEO.getCustomerContractCondition();
		List<BCcCustomerContractConditionSpecialBonusEO> customerContractConditionSpecialBonusCollection = customerContractConditionEO.getCustomerContractConditionSpecialBonusCollection();

		Map<BCcCustomerContractConditionSpecialBonusEO, BCcCustomerContractSpecialBonusEO> customerContractSpecialBonusMap = new HashMap<>();
		Collection<BCcCustomerContractSpecialBonusEO> customerContractSpecialBonusCollection = aCustomerContractPeriodEO.getCustomerContractSpecialBonusCollection();
		for (BCcCustomerContractSpecialBonusEO customerContractSpecialBonusEO : customerContractSpecialBonusCollection) {
			customerContractSpecialBonusMap.put(
					customerContractSpecialBonusEO.getCustomerContractConditionSpecialBonus(),
					customerContractSpecialBonusEO);
		}

		for (BCcCustomerContractConditionSpecialBonusEO customerContractConditionSpecialBonusEO : customerContractConditionSpecialBonusCollection) {

			BCnPermissionLevel customerContractSpecialBonusModificationPermissionLevel = aCustomerContractSpecialBonusModificationPermissionLevel;
			if (BCnPermissionLevel.ENABLED.equals(customerContractSpecialBonusModificationPermissionLevel)
					&& customerContractConditionSpecialBonusEO.isReadonly()) {
				customerContractSpecialBonusModificationPermissionLevel = BCnPermissionLevel.DISABLED;
			}

			BCcCustomerContractSpecialBonusEO customerContractSpecialBonusEO = customerContractSpecialBonusMap.remove(
					customerContractConditionSpecialBonusEO);
			boolean oldAvailable = customerContractSpecialBonusEO == null ? customerContractConditionSpecialBonusEO.isAvailable()
					: customerContractSpecialBonusEO.isAvailable();

			boolean newAvailable = customerContractConditionSpecialBonusIdSet.remove(customerContractConditionSpecialBonusEO.getCustomerContractConditionSpecialBonusId());

			validateCustomerContractFieldValue(
					newAvailable,
					oldAvailable,
					true,
					customerContractSpecialBonusModificationPermissionLevel,
					"customer contract special bonus");

			if (oldAvailable != newAvailable) {

				if (newAvailable == customerContractConditionSpecialBonusEO.isAvailable()) {
					if (customerContractSpecialBonusEO != null) {
						customerDAO.deleteCustomerContractSpecialBonus(customerContractSpecialBonusEO);
					}
				}
				else {
					if (customerContractSpecialBonusEO == null) {
						customerContractSpecialBonusEO = new BCcCustomerContractSpecialBonusEO();
						customerContractSpecialBonusEO.setCustomerContractConditionSpecialBonus(customerContractConditionSpecialBonusEO);
						customerContractSpecialBonusEO.setCustomerContractPeriod(aCustomerContractPeriodEO);

						customerDAO.insertCustomerContractSpecialBonus(customerContractSpecialBonusEO);
					}
					customerContractSpecialBonusEO.setAvailable(newAvailable);
				}
			}
		}

		if (!customerContractConditionSpecialBonusIdSet.isEmpty()) {
			throw new IllegalStateException("The list of customer contract condition special bonuses is not empty!");
		}
	}

	/**
	 * Updates the customer contract car model bonuses
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractPeriodEO Customer contract period
	 * @param aCarModelBonusList List of customer contract car model bonuses
	 * @param aCustomerContractAdvertisingSubsidyIdentMap the map with advertising subsidy identifiers
	 * @param aNewCustomCarModelIdentMap the map with new custom car model identifiers
	 * @param aForceCustomerContractCarModelBonusUpdate Indicates whether the customer contract car
	 * 		model bonus can be updated
	 * @param aOriginalAdvertisingSubsidySupported Indicates whether the advertising subsidy has been
	 * 		supported before the change
	 * @param aCarModelAddingPermissionLevel Permission level
	 * @param aCarModelCommentModificationPermissionLevel Permission level
	 * @param aCarCountModificationPermissionLevel Permission level
	 * @param aDiscountModificationPermissionLevel Permission level
	 * @param aBonusModificationPermissionLevel Permission level
	 * @param aActionBonusModificationPermissionLevel Permission level
	 * @param aBonusCommentModificationPermissionLevel Permission level
	 * @param aAdvertisingSubsidyModificationPermissionLevel Permission level
	 * @param aActionCodeModificationPermissionLevel Permission level
	 * 		modified even thought there is applied a car bonus application
	 */
	private void updateCustomerContractCarModelBonusList(
			BCiSessionUser aSessionUser,
			BCcCustomerContractPeriodEO aCustomerContractPeriodEO,
			List<BCiCustomerContractCarModelBonusITO> aCarModelBonusList,
			Map<String, BCcCustomerContractAdvertisingSubsidyEO> aCustomerContractAdvertisingSubsidyIdentMap,
			Map<String, BCcDataId> aNewCustomCarModelIdentMap,
			boolean aForceCustomerContractCarModelBonusUpdate,
			boolean aOriginalAdvertisingSubsidySupported,
			BCnPermissionLevel aCarModelAddingPermissionLevel,
			BCnPermissionLevel aCarModelCommentModificationPermissionLevel,
			BCnPermissionLevel aCarCountModificationPermissionLevel,
			BCnPermissionLevel aDiscountModificationPermissionLevel,
			BCnPermissionLevel aBonusModificationPermissionLevel,
			BCnPermissionLevel aActionBonusModificationPermissionLevel,
			BCnPermissionLevel aBonusCommentModificationPermissionLevel,
			BCnPermissionLevel aAdvertisingSubsidyModificationPermissionLevel,
			BCnPermissionLevel aActionCodeModificationPermissionLevel) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		Collection<BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusCollection = aCustomerContractPeriodEO.getCustomerContractCarModelBonusCollection();
		Map<BCcDataId, BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusMap = new HashMap<>();
		Map<BCcDataId, BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusForDeletionMap = new HashMap<>();

		if (aForceCustomerContractCarModelBonusUpdate && !customerContractCarModelBonusCollection.isEmpty()) {
			throw new IllegalArgumentException(
					"The forced customer contract car model bonus update is allowed only for new customer contract periods!");
		}

		for (BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO : customerContractCarModelBonusCollection) {
			BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = customerContractCarModelBonusEO.getCustomerContractConditionCarModel();

			customerContractCarModelBonusMap.put(
					customerContractConditionCarModelEO.getCustomerContractConditionCarModelId(),
					customerContractCarModelBonusEO);

			customerContractCarModelBonusForDeletionMap.put(
					customerContractConditionCarModelEO.getCustomerContractConditionCarModelId(),
					customerContractCarModelBonusEO);
		}

		for (BCiCustomerContractCarModelBonusITO customerContractCarModelBonusITO : aCarModelBonusList) {
			BCcDataId customerContractConditionCarModelId = customerContractCarModelBonusITO.getCustomerContractConditionCarModelId();
			customerContractCarModelBonusForDeletionMap.remove(customerContractConditionCarModelId);
		}

		/* Records to be deleted */
		for (BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO : customerContractCarModelBonusForDeletionMap.values()) {

			BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = customerContractCarModelBonusEO.getCustomerContractConditionCarModel();

			customerContractCarModelBonusMap.remove(customerContractConditionCarModelEO.getCustomerContractConditionCarModelId());

			if (customerContractConditionCarModelEO.getCustomerContractPeriod() == null) {
				/* Manually created car model can't be tested for deletion of all attributes */

				updateCustomerContractCarModelBonus(
						aSessionUser,
						customerContractCarModelBonusEO,
						null,
						aCustomerContractAdvertisingSubsidyIdentMap,
						false,
						aOriginalAdvertisingSubsidySupported,
						aCarModelCommentModificationPermissionLevel,
						aCarCountModificationPermissionLevel,
						aDiscountModificationPermissionLevel,
						aBonusModificationPermissionLevel,
						aActionBonusModificationPermissionLevel,
						aBonusCommentModificationPermissionLevel,
						aAdvertisingSubsidyModificationPermissionLevel,
						aActionCodeModificationPermissionLevel);
			}

			customerDAO.deleteCustomerContractCarModelBonus(customerContractCarModelBonusEO);

			if (customerContractConditionCarModelEO.getCustomerContractPeriod() != null) {
				/* Manually created car model */

				BCcCarModelEO carModelEO = customerContractConditionCarModelEO.getCarModel();

				BCnPermissionLevel carModelDeletionPermissionLevel = customerSecurityResolver.resolveCustomerContractPeriodCarModelDeletionPermissionLevel(
						aSessionUser,
						null,
						null,
						null,
						customerContractConditionCarModelEO.getCustomerContractConditionCarModelId());
				if (!BCnPermissionLevel.ENABLED.equals(carModelDeletionPermissionLevel)) {
					throw new BCxInvalidDataException("The manually created car model [" + carModelEO.getCarModelName() + "] can't be deleted!");
				}

				customerDAO.deleteCustomerContractConditionCarModel(customerContractConditionCarModelEO);
				customerDAO.flush();

				boolean carModelReferenced = carDAO.resolveIsCarModelReferenced(carModelEO.getCarModelId());
				if (!carModelReferenced) {
					carDAO.deleteCarModel(carModelEO);
					carDAO.flush();
				}
			}
		}

		for (BCiCustomerContractCarModelBonusITO customerContractCarModelBonusITO : aCarModelBonusList) {
			BCcDataId customerContractConditionCarModelId = customerContractCarModelBonusITO.getCustomerContractConditionCarModelId();

			BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO;
			BCiCarModelITO customCarModelITO = customerContractCarModelBonusITO.getCustomCarModel();
			if (customerContractConditionCarModelId == null) {
				if (customCarModelITO == null) {
					throw new IllegalArgumentException("The customerCarModel data is missing for the new customer contract condition car model!");
				}

				if (!BCnPermissionLevel.ENABLED.equals(aCarModelAddingPermissionLevel)) {
					throw new BCxInvalidDataException("The new car model [" + customCarModelITO.getCarModelName() + "] can't be added!");
				}

				customerContractConditionCarModelEO = createCustomerContractConditionCustomCarModel(
						aSessionUser,
						aNewCustomCarModelIdentMap,
						aCustomerContractPeriodEO,
						customerContractCarModelBonusITO);
				customerContractConditionCarModelId = customerContractConditionCarModelEO.getCustomerContractConditionCarModelId();
			}
			else {
				customerContractConditionCarModelEO = customerDAO.getCustomerContractConditionCarModel(
						customerContractConditionCarModelId);

				if (customCarModelITO != null) {

					String newCustomCarModelIdent = customerContractCarModelBonusITO.getNewCustomCarModelIdent();

					if (newCustomCarModelIdent != null) {
						throw new IllegalStateException("If customCarModel is modified newCustomCarModelIdent has to be null!");
					}

					BCcCustomerContractPeriodEO customerContractPeriodEO = customerContractConditionCarModelEO.getCustomerContractPeriod();

					if (customerContractPeriodEO == null) {
						throw new IllegalStateException(
								"The custom car model data is present but only custom car model can be modified (" + customerContractConditionCarModelId
										+ ")!");
					}
					else {

						BCcCarModelEO carModelEO = customerContractConditionCarModelEO.getCarModel();

						Integer carBonusApplicationCount = customerDAO.resolveCustomerContractCarBonusApplicationCount(
								null,
								null,
								null,
								carModelEO.getCarModelId());

						List<BCcExternalCarModelVersionEO> externalCarModelVersionList;
						if (carBonusApplicationCount != null && carBonusApplicationCount > 0) {
							externalCarModelVersionList = carModelTOResolver.resolveExternalCarModelVersionList(carModelEO);
						}
						else {
							externalCarModelVersionList = null;
						}

						carModelTOResolver.modifyCarModel(
								aSessionUser,
								carModelEO.getCarModelId(),
								customCarModelITO,
								null,
								BCnCarModelType.CUSTOM,
								true,
								BCnPermissionLevel.ENABLED);

						if (externalCarModelVersionList != null) {
							List<BCcExternalCarModelVersionEO> externalCarModelVersionListAfterModification = carModelTOResolver.resolveExternalCarModelVersionList(
									carModelEO);
							externalCarModelVersionList.removeAll(externalCarModelVersionListAfterModification);

							if (!externalCarModelVersionList.isEmpty()) {
								String missingLcdvCodes = externalCarModelVersionList.stream()
										.map(BCcExternalCarModelVersionEO::getLcdvCode)
										.limit(30)
										.collect(Collectors.joining(", "));

								if (externalCarModelVersionList.size() > 30) {
									missingLcdvCodes = missingLcdvCodes + ", ... (" + externalCarModelVersionList.size() + ")";
								}

								throw localizableException(
										BCsLocalizator.getText(
												BCrgPSAFSBundle.CUSTOMERCONTRACT_FASADE_CARMODELMODIFICATIONMISSINGLCDVCODES,
												missingLcdvCodes),
										BCnMessageType.WARNING);
							}
						}
					}
				}
			}

			BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO = customerContractCarModelBonusMap.remove(
					customerContractConditionCarModelId);

			if (customerContractCarModelBonusEO == null) {
				BCcCustomerContractConditionEO customerContractConditionEO = aCustomerContractPeriodEO.getCustomerContractCondition();

				if (aForceCustomerContractCarModelBonusUpdate) {
					BCcCarModelEO carModelEO = customerContractConditionCarModelEO.getCarModel();

					customerContractConditionCarModelEO = customerDAO.findCustomerContractConditionCarModel(
							customerContractConditionEO.getCustomerContractConditionId(),
							aCustomerContractPeriodEO.getCustomerContractPeriodId(),
							carModelEO.getCarModelId());
					if (customerContractConditionCarModelEO == null) {
						/* The car model was not found in the previous customer contract conditions. We skip it. */
						continue;
					}
				}

				if (!BCsObjectUtils.objectsEqual(customerContractConditionEO, customerContractConditionCarModelEO.getCustomerContractCondition())) {
					throw new BCxInvalidDataException("The customer contract condition car model [" + customerContractConditionCarModelId
							+ "] is not valid for the contract condition [" + customerContractConditionEO.getCustomerContractConditionId() + "]!");
				}

				BCcCustomerContractEO customerContractEO = aCustomerContractPeriodEO.getCustomerContract();

				customerContractCarModelBonusEO = new BCcCustomerContractCarModelBonusEO();
				customerContractCarModelBonusEO.setCustomerContractPeriod(aCustomerContractPeriodEO);
				customerContractCarModelBonusEO.setCustomerContractConditionCarModel(customerContractConditionCarModelEO);
				customerContractCarModelBonusEO.setAdvertisingSubsidy(customerContractEO.getGlobalAdvertisingSubsidy());

				customerDAO.insertCustomerContractCarModelBonus(customerContractCarModelBonusEO);

				/* Generate the default advertising subsidy steps */

				List<BCcCustomerContractAdvertisingSubsidyEO> customerContractAdvertisingSubsidyCollection = customerContractEO.getCustomerContractAdvertisingSubsidyCollection();
				for (BCcCustomerContractAdvertisingSubsidyEO customerContractAdvertisingSubsidyEO : customerContractAdvertisingSubsidyCollection) {

					BCcCustomerContractCarModelBonusAdvertisingSubsidyEO customerContractCarModelBonusAdvertisingSubsidyEO = new BCcCustomerContractCarModelBonusAdvertisingSubsidyEO();
					customerContractCarModelBonusAdvertisingSubsidyEO.setCustomerContractCarModelBonus(customerContractCarModelBonusEO);
					customerContractCarModelBonusAdvertisingSubsidyEO.setCustomerContractAdvertisingSubsidy(customerContractAdvertisingSubsidyEO);
					customerContractCarModelBonusAdvertisingSubsidyEO.setAdvertisingSubsidy(customerContractAdvertisingSubsidyEO.getAdvertisingSubsidy());

					customerDAO.insertCustomerContractCarModelBonusAdvertisingSubsidy(customerContractCarModelBonusAdvertisingSubsidyEO);
				}
			}

			updateCustomerContractCarModelBonus(
					aSessionUser,
					customerContractCarModelBonusEO,
					customerContractCarModelBonusITO,
					aCustomerContractAdvertisingSubsidyIdentMap,
					aForceCustomerContractCarModelBonusUpdate,
					aOriginalAdvertisingSubsidySupported,
					aCarModelCommentModificationPermissionLevel,
					aCarCountModificationPermissionLevel,
					aDiscountModificationPermissionLevel,
					aBonusModificationPermissionLevel,
					aActionBonusModificationPermissionLevel,
					aBonusCommentModificationPermissionLevel,
					aAdvertisingSubsidyModificationPermissionLevel,
					aActionCodeModificationPermissionLevel);
		}

		if (!customerContractCarModelBonusMap.isEmpty()) {
			throw new IllegalArgumentException("Some customer contract car model bonuses haven't been updated!");
		}

	}

	/**
	 * Updates the customer contract car model bonus
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerContractCarModelBonusEO Customer contract car model bonus EO
	 * @param aCarModelBonusITO Car model bonus data
	 * @param aCustomerContractAdvertisingSubsidyIdentMap the map with advertising subsidy identifiers
	 * @param aOriginalAdvertisingSubsidySupported Indicates whether the advertising subsidy was
	 * 		supported before this change
	 * @param aCarModelCommentModificationPermissionLevel Permission level
	 * @param aCarCountModificationPermissionLevel Permission level
	 * @param aDiscountModificationPermissionLevel Permission level
	 * @param aBonusModificationPermissionLevel Permission level
	 * @param aActionBonusModificationPermissionLevel Permission level
	 * @param aBonusCommentModificationPermissionLevel Permission level
	 * @param aAdvertisingSubsidyModificationPermissionLevel Permission level
	 * @param aActionCodeModificationPermissionLevel Permission level
	 */
	private void updateCustomerContractCarModelBonus(
			BCiSessionUser aSessionUser,
			BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonusEO,
			BCiCustomerContractCarModelBonusITO aCarModelBonusITO,
			Map<String, BCcCustomerContractAdvertisingSubsidyEO> aCustomerContractAdvertisingSubsidyIdentMap,
			boolean aForceCustomerContractCarModelBonusUpdate,
			boolean aOriginalAdvertisingSubsidySupported,
			BCnPermissionLevel aCarModelCommentModificationPermissionLevel,
			BCnPermissionLevel aCarCountModificationPermissionLevel,
			BCnPermissionLevel aDiscountModificationPermissionLevel,
			BCnPermissionLevel aBonusModificationPermissionLevel,
			BCnPermissionLevel aActionBonusModificationPermissionLevel,
			BCnPermissionLevel aBonusCommentModificationPermissionLevel,
			BCnPermissionLevel aAdvertisingSubsidyModificationPermissionLevel,
			BCnPermissionLevel aActionCodeModificationPermissionLevel) {

		BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = aCustomerContractCarModelBonusEO.getCustomerContractConditionCarModel();
		BCcCustomerContractConditionEO customerContractConditionEO = customerContractConditionCarModelEO.getCustomerContractCondition();

		boolean carCountRequired = resolveIsCarCountRequired(customerContractConditionEO);

		String originalActionCode = aCustomerContractCarModelBonusEO.getActionCode() != null ? aCustomerContractCarModelBonusEO.getActionCode()
				: customerContractConditionCarModelEO.getActionCode();

		String carModelComment = aCarModelBonusITO == null ? null : aCarModelBonusITO.getCarModelComment();
		Integer carCount = aCarModelBonusITO == null ? null : aCarModelBonusITO.getCarCount();
		BigDecimal discount = aCarModelBonusITO == null ? null : aCarModelBonusITO.getDiscount();
		BigDecimal bonus = aCarModelBonusITO == null ? null : aCarModelBonusITO.getBonus();
		BigDecimal actionBonus = aCarModelBonusITO == null ? null : aCarModelBonusITO.getActionBonus();
		String bonusComment = aCarModelBonusITO == null ? null : aCarModelBonusITO.getBonusComment();
		BigDecimal advertisingSubsidy = aCarModelBonusITO == null ? null : aCarModelBonusITO.getAdvertisingSubsidy();
		Map<String, BigDecimal> advertisingSubsidyMap = aCarModelBonusITO == null ? null : aCarModelBonusITO.getAdvertisingSubsidyMap();
		if (advertisingSubsidyMap == null) {
			if (aCarModelBonusITO == null) {
				advertisingSubsidyMap = new HashMap<>();
				for (Entry<String, BCcCustomerContractAdvertisingSubsidyEO> customerContractAdvertisingSubsidyIdentEntry : aCustomerContractAdvertisingSubsidyIdentMap.entrySet()) {
					String ident = customerContractAdvertisingSubsidyIdentEntry.getKey();
					BCcCustomerContractAdvertisingSubsidyEO customerContractAdvertisingSubsidyEO = customerContractAdvertisingSubsidyIdentEntry.getValue();

					advertisingSubsidyMap.put(ident, customerContractAdvertisingSubsidyEO.getAdvertisingSubsidy());
				}
			}
			else {
				advertisingSubsidyMap = Collections.emptyMap();
			}
		}
		String actionCode = aCarModelBonusITO == null ? originalActionCode : aCarModelBonusITO.getActionCode();

		Collection<BCcCustomerContractCarModelBonusAdvertisingSubsidyEO> customerContractCarModelBonusAdvertisingSubsidyCollection = aCustomerContractCarModelBonusEO.getCustomerContractCarModelBonusAdvertisingSubsidyCollection();

		validateCustomerContractFieldValue(
				carModelComment,
				aCustomerContractCarModelBonusEO.getCarModelComment(),
				false,
				aCarModelCommentModificationPermissionLevel,
				"car model comment");
		validateCustomerContractFieldValue(
				carCount,
				aCustomerContractCarModelBonusEO.getCarCount(),
				false,
				aCarCountModificationPermissionLevel,
				"car count");
		validateCustomerContractFieldValue(
				discount,
				aCustomerContractCarModelBonusEO.getDiscount(),
				false,
				aDiscountModificationPermissionLevel,
				"discount");

		if (BCnPermissionLevel.ENABLED.equals(aCarCountModificationPermissionLevel)
				&& BCnPermissionLevel.ENABLED.equals(aDiscountModificationPermissionLevel)) {

			if ((carCount != null) && (discount == null)) {
				throw new BCxInvalidDataException("The car count has been specified but the discount is missing!");
			}
			if ((carCount == null) && (discount != null) && (carCountRequired)) {
				throw new BCxInvalidDataException("The discount has been specified but the car count is missing!");
			}
		}

		validateCustomerContractFieldValue(
				bonusComment,
				aCustomerContractCarModelBonusEO.getBonusComment(),
				false,
				aBonusCommentModificationPermissionLevel,
				"bonus comment");
		validateCustomerContractFieldValue(
				advertisingSubsidy,
				aCustomerContractCarModelBonusEO.getAdvertisingSubsidy(),
				false,
				(advertisingSubsidy == null && aOriginalAdvertisingSubsidySupported) ? BCnPermissionLevel.ENABLED
						: aAdvertisingSubsidyModificationPermissionLevel,
				"advertising subsidy");
		validateCustomerContractFieldValue(
				advertisingSubsidyMap.size(),
				customerContractCarModelBonusAdvertisingSubsidyCollection.size(),
				false,
				aAdvertisingSubsidyModificationPermissionLevel,
				"advertising subsidy steps");

		validateCustomerContractFieldValue(actionCode, originalActionCode, false, aActionCodeModificationPermissionLevel, "action code");

		BigDecimal oldBonus = aCustomerContractCarModelBonusEO.getBonus();
		BigDecimal oldActionBonus = aCustomerContractCarModelBonusEO.getActionBonus();

		if ((!BCnPermissionLevel.ENABLED.equals(aBonusModificationPermissionLevel) || !BCnPermissionLevel.ENABLED.equals(
				aActionBonusModificationPermissionLevel))) {

			BCiCustomerContractBonusTypeTOResolver customerContractBonusTypeTOResolver = BCcCustomerContractBonusTypeTOResolver.getResolver(
					customerContractConditionCarModelEO);

			BigDecimal newDependentValue = customerContractBonusTypeTOResolver.resolveDependentValue(carCount, discount);
			BigDecimal oldDependentValue = customerContractBonusTypeTOResolver.resolveDependentValue(
					aCustomerContractCarModelBonusEO.getCarCount(),
					aCustomerContractCarModelBonusEO.getDiscount());

			if (!BCsCommonUtils.bigDecimalsEqual(newDependentValue, oldDependentValue)) {
				BCiCustomerContractConditionCarModelBonusData customerContractConditionCarModelBonusData = customerContractBonusTypeTOResolver.resolveCustomerContractConditionCarModelBonus(
						customerContractConditionCarModelEO.getCustomerContractConditionCarModelId(),
						newDependentValue,
						false);

				if (!BCnPermissionLevel.ENABLED.equals(aBonusModificationPermissionLevel)) {
					oldBonus = customerContractConditionCarModelBonusData.getBonus();
				}
				if (!BCnPermissionLevel.ENABLED.equals(aActionBonusModificationPermissionLevel)) {
					oldActionBonus = customerContractConditionCarModelBonusData.getActionBonus();
				}
			}
		}

		if (aForceCustomerContractCarModelBonusUpdate) {
			BCiCustomerContractBonusTypeTOResolver customerContractBonusTypeTOResolver = BCcCustomerContractBonusTypeTOResolver.getResolver(
					customerContractConditionCarModelEO);

			BigDecimal newDependentValue = customerContractBonusTypeTOResolver.resolveDependentValue(carCount, discount);

			BCiCustomerContractConditionCarModelBonusData customerContractConditionCarModelBonusData = customerContractBonusTypeTOResolver.resolveCustomerContractConditionCarModelBonus(
					customerContractConditionCarModelEO.getCustomerContractConditionCarModelId(),
					newDependentValue,
					false);

			bonus = customerContractConditionCarModelBonusData.getBonus();
			actionBonus = customerContractConditionCarModelBonusData.getActionBonus();
		}

		validateCustomerContractFieldValue(bonus, oldBonus, false, aBonusModificationPermissionLevel, "bonus");
		validateCustomerContractFieldValue(actionBonus, oldActionBonus, false, aActionBonusModificationPermissionLevel, "action bonus");

		validateCustomerContractCarModelBonus(
				aSessionUser,
				aCustomerContractCarModelBonusEO,
				carCount,
				discount,
				bonus,
				aDiscountModificationPermissionLevel,
				aBonusModificationPermissionLevel);

		boolean advertisingSubsidyChanged = false;

		if (!BCsCommonUtils.bigDecimalsEqual(advertisingSubsidy, aCustomerContractCarModelBonusEO.getAdvertisingSubsidy())) {
			advertisingSubsidyChanged = true;
		}

		/* Action code normalization */
		if (BCsObjectUtils.objectsEqual(customerContractConditionCarModelEO.getActionCode(), actionCode)) {
			actionCode = null;
		}
		else if (StringUtils.isEmpty(customerContractConditionCarModelEO.getActionCode()) && StringUtils.isEmpty(actionCode)) {
			actionCode = null;
		}
		else if (!StringUtils.isEmpty(customerContractConditionCarModelEO.getActionCode()) && StringUtils.isEmpty(actionCode)) {
			actionCode = "";
		}

		aCustomerContractCarModelBonusEO.setCarModelComment(carModelComment);
		aCustomerContractCarModelBonusEO.setCarCount(carCount);
		aCustomerContractCarModelBonusEO.setDiscount(discount);
		aCustomerContractCarModelBonusEO.setBonus(bonus);
		aCustomerContractCarModelBonusEO.setActionBonus(actionBonus);
		aCustomerContractCarModelBonusEO.setBonusComment(bonusComment);
		aCustomerContractCarModelBonusEO.setAdvertisingSubsidy(advertisingSubsidy);
		aCustomerContractCarModelBonusEO.setActionCode(actionCode);

		if (!aCustomerContractAdvertisingSubsidyIdentMap.isEmpty()) {
			/* Update of advertising subsidy steps */
			boolean advertisingSubsidyListChanged = updateCustomerContractCarModelBonusAdvertisingSubsidyList(
					aCustomerContractCarModelBonusEO,
					advertisingSubsidyMap,
					aCustomerContractAdvertisingSubsidyIdentMap,
					aAdvertisingSubsidyModificationPermissionLevel);
			if (advertisingSubsidyListChanged) {
				advertisingSubsidyChanged = true;
			}
		}

		if (advertisingSubsidyChanged) {
			updateCarBonusApplicationAdvertisingSubsidyExportFlag(null, aCustomerContractCarModelBonusEO.getCustomerContractCarModelBonusId());
		}
	}

	/**
	 * Updates the customer contract car model bonus advertising subsidy list
	 *
	 * @param aCustomerContractCarModelBonusEO the customer contract car model bonus
	 * @param aCustomerContractCarModelBonusAdvertisingSubsidyMap the map with updated advertising
	 * 		subsidy steps
	 * @param aCustomerContractAdvertisingSubsidyIdentMap the map with advertising subsidy identifiers
	 * @param aAdvertisingSubsidyModificationPermissionLevel the permission level
	 * @return <code>true</code> if the advertising subsidies have been changed; <code>false</code>
	 * 		otherwise
	 */
	private boolean updateCustomerContractCarModelBonusAdvertisingSubsidyList(
			BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonusEO,
			Map<String, BigDecimal> aCustomerContractCarModelBonusAdvertisingSubsidyMap,
			Map<String, BCcCustomerContractAdvertisingSubsidyEO> aCustomerContractAdvertisingSubsidyIdentMap,
			BCnPermissionLevel aAdvertisingSubsidyModificationPermissionLevel) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		Map<String, BigDecimal> customerContractCarModelBonusAdvertisingSubsidyMap = new HashMap<>(
				aCustomerContractCarModelBonusAdvertisingSubsidyMap);

		Collection<BCcCustomerContractCarModelBonusAdvertisingSubsidyEO> customerContractCarModelBonusAdvertisingSubsidyCollection = aCustomerContractCarModelBonusEO.getCustomerContractCarModelBonusAdvertisingSubsidyCollection();

		Map<BCcCustomerContractAdvertisingSubsidyEO, BCcCustomerContractCarModelBonusAdvertisingSubsidyEO> carModelBonusAdvertisingSubsidyMap = new HashMap<>();
		for (BCcCustomerContractCarModelBonusAdvertisingSubsidyEO customerContractCarModelBonusAdvertisingSubsidyEO : customerContractCarModelBonusAdvertisingSubsidyCollection) {
			carModelBonusAdvertisingSubsidyMap.put(
					customerContractCarModelBonusAdvertisingSubsidyEO.getCustomerContractAdvertisingSubsidy(),
					customerContractCarModelBonusAdvertisingSubsidyEO);
		}

		boolean advertisingSubsidyChanged = false;

		for (Entry<String, BCcCustomerContractAdvertisingSubsidyEO> entry : aCustomerContractAdvertisingSubsidyIdentMap.entrySet()) {
			String advertisingSubsidyIdent = entry.getKey();
			BCcCustomerContractAdvertisingSubsidyEO customerContractAdvertisingSubsidyEO = entry.getValue();

			BigDecimal newAdvertisingSubsidy = customerContractCarModelBonusAdvertisingSubsidyMap.remove(advertisingSubsidyIdent);
			if (newAdvertisingSubsidy == null) {
				throw new BCxInvalidDataException("No advertising subsidy value has been found for the step [" + advertisingSubsidyIdent + "]!");
			}

			BCcCustomerContractCarModelBonusAdvertisingSubsidyEO customerContractCarModelBonusAdvertisingSubsidyEO = carModelBonusAdvertisingSubsidyMap.get(
					customerContractAdvertisingSubsidyEO);
			BigDecimal oldAdvertisingSubsidy = customerContractCarModelBonusAdvertisingSubsidyEO == null ? null
					: customerContractCarModelBonusAdvertisingSubsidyEO.getAdvertisingSubsidy();

			validateCustomerContractFieldValue(
					newAdvertisingSubsidy,
					oldAdvertisingSubsidy,
					true,
					aAdvertisingSubsidyModificationPermissionLevel,
					"advertising subsidy steps - advertising subsidy");

			if (!BCsCommonUtils.bigDecimalsEqual(newAdvertisingSubsidy, oldAdvertisingSubsidy)) {
				advertisingSubsidyChanged = true;
			}

			if (customerContractCarModelBonusAdvertisingSubsidyEO == null) {
				customerContractCarModelBonusAdvertisingSubsidyEO = new BCcCustomerContractCarModelBonusAdvertisingSubsidyEO();
				customerContractCarModelBonusAdvertisingSubsidyEO.setCustomerContractCarModelBonus(aCustomerContractCarModelBonusEO);
				customerContractCarModelBonusAdvertisingSubsidyEO.setCustomerContractAdvertisingSubsidy(customerContractAdvertisingSubsidyEO);
			}
			customerContractCarModelBonusAdvertisingSubsidyEO.setAdvertisingSubsidy(newAdvertisingSubsidy);

			if (customerContractCarModelBonusAdvertisingSubsidyEO.getCustomerContractCarModelBonusAdvertisingSubsidyId() == null) {
				customerDAO.insertCustomerContractCarModelBonusAdvertisingSubsidy(customerContractCarModelBonusAdvertisingSubsidyEO);
			}
		}

		if (!customerContractCarModelBonusAdvertisingSubsidyMap.isEmpty()) {
			throw new BCxInvalidDataException("Unknown advertising subsidy steps!");
		}

		return advertisingSubsidyChanged;
	}

	/**
	 * Updates the list of customer contract advertising subsidy steps
	 *
	 * @param aCustomerContractEO the customer contract EO
	 * @param aCustomerContractAdvertisingSubsidyList the list of customer contract advertising
	 * 		subsidy steps
	 * @param aCustomerContractAdvertisingSubsidyIdentMap the advertising subsidy identification map
	 * @return <code>true</code> if the advertising subsidy steps have been changed
	 */
	private boolean updateCustomerContractAdvertisingSubsidyList(
			BCcCustomerContractEO aCustomerContractEO,
			List<BCiCustomerContractAdvertisingSubsidyITO> aCustomerContractAdvertisingSubsidyList,
			Map<String, BCcCustomerContractAdvertisingSubsidyEO> aCustomerContractAdvertisingSubsidyIdentMap) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		List<BCcCustomerContractAdvertisingSubsidyEO> customerContractAdvertisingSubsidyCollection = aCustomerContractEO.getCustomerContractAdvertisingSubsidyCollection();
		Map<BCcDataId, BCcCustomerContractAdvertisingSubsidyEO> customerContractAdvertisingSubsidyMap = new HashMap<>();
		for (BCcCustomerContractAdvertisingSubsidyEO customerContractAdvertisingSubsidyEO : customerContractAdvertisingSubsidyCollection) {
			customerContractAdvertisingSubsidyMap.put(
					customerContractAdvertisingSubsidyEO.getCustomerContractAdvertisingSubsidyId(),
					customerContractAdvertisingSubsidyEO);
		}

		boolean advertisingSubsidySettingChanged = false;

		if ((aCustomerContractAdvertisingSubsidyList != null) && (!aCustomerContractAdvertisingSubsidyList.isEmpty())) {
			aCustomerContractAdvertisingSubsidyList.sort(new BCcCustomerContractAdvertisingSubsidyComparator());

			Integer previousApplicationTo = null;
			for (BCiCustomerContractAdvertisingSubsidyITO customerContractAdvertisingSubsidyITO : aCustomerContractAdvertisingSubsidyList) {
				/* Verification of the data consistency */
				Integer applicationFrom = customerContractAdvertisingSubsidyITO.getApplicationFrom();
				Integer applicationTo = customerContractAdvertisingSubsidyITO.getApplicationTo();
				BigDecimal advertisingSubsidy = customerContractAdvertisingSubsidyITO.getAdvertisingSubsidy();

				if (previousApplicationTo != null) {
					if (previousApplicationTo + 1 != applicationFrom) {
						throw new BCxInvalidDataException("Invalid  customer contract advertising subsidy steps!");
					}
				}
				if (applicationFrom.compareTo(applicationTo) > 0) {
					throw new BCxInvalidDataException("Invalid  customer contract advertising subsidy steps!");
				}

				BCcDataId customerContractAdvertisingSubsidyId = customerContractAdvertisingSubsidyITO.getCustomerContractAdvertisingSubsidyId();
				BCcCustomerContractAdvertisingSubsidyEO customerContractAdvertisingSubsidyEO;
				if (customerContractAdvertisingSubsidyId == null) {
					customerContractAdvertisingSubsidyEO = new BCcCustomerContractAdvertisingSubsidyEO();
					customerContractAdvertisingSubsidyEO.setCustomerContract(aCustomerContractEO);
				}
				else {
					customerContractAdvertisingSubsidyEO = customerContractAdvertisingSubsidyMap.remove(customerContractAdvertisingSubsidyId);
					if (customerContractAdvertisingSubsidyEO == null) {
						throw new BCxInvalidDataException("The customer contract advertising subsidy step [" + customerContractAdvertisingSubsidyId
								+ "] was not found!");
					}
				}

				if (!advertisingSubsidySettingChanged) {

					boolean advertisingSubsidyChanged = false;
					if (!BCsObjectUtils.objectsEqual(customerContractAdvertisingSubsidyEO.getApplicationFrom(), applicationFrom)) {
						advertisingSubsidyChanged = true;
					}
					if (!BCsObjectUtils.objectsEqual(customerContractAdvertisingSubsidyEO.getApplicationTo(), applicationTo)) {
						advertisingSubsidyChanged = true;
					}
					if (!BCsCommonUtils.bigDecimalsEqual(customerContractAdvertisingSubsidyEO.getAdvertisingSubsidy(), advertisingSubsidy)) {
						advertisingSubsidyChanged = true;
					}

					if (advertisingSubsidyChanged) {
						/* Invalidation of the remaining records */
						int i = 1000000;
						for (BCcCustomerContractAdvertisingSubsidyEO oldCustomerContractAdvertisingSubsidyEO : customerContractAdvertisingSubsidyMap.values()) {
							oldCustomerContractAdvertisingSubsidyEO.setApplicationFrom(i);
							oldCustomerContractAdvertisingSubsidyEO.setApplicationTo(i);
							i++;
						}

						customerDAO.flush();

						advertisingSubsidySettingChanged = true;
					}
				}

				customerContractAdvertisingSubsidyEO.setApplicationFrom(applicationFrom);
				customerContractAdvertisingSubsidyEO.setApplicationTo(applicationTo);
				customerContractAdvertisingSubsidyEO.setAdvertisingSubsidy(advertisingSubsidy);

				if (customerContractAdvertisingSubsidyId == null) {
					customerContractAdvertisingSubsidyEO = customerDAO.insertCustomerContractAdvertisingSubsidy(customerContractAdvertisingSubsidyEO);
				}

				String customerContractAdvertisingSubsidyIdent = customerContractAdvertisingSubsidyITO.getCustomerContractAdvertisingSubsidyIdent();
				BCcCustomerContractAdvertisingSubsidyEO oldCustomerContractAdvertisingSubsidyEO = aCustomerContractAdvertisingSubsidyIdentMap.put(
						customerContractAdvertisingSubsidyIdent,
						customerContractAdvertisingSubsidyEO);
				if (oldCustomerContractAdvertisingSubsidyEO != null) {
					throw new BCxInvalidDataException("Duplicated customer contract advertising subsidy identification ["
							+ customerContractAdvertisingSubsidyIdent + "]!");
				}

				previousApplicationTo = applicationTo;

				customerDAO.flush();
			}
		}

		if (!customerContractAdvertisingSubsidyMap.isEmpty()) {
			advertisingSubsidySettingChanged = true;

			/* Deletion of already removed steps */

			List<BCcCustomerContractPeriodEO> customerContractPeriodCollection = aCustomerContractEO.getCustomerContractPeriodCollection();
			for (BCcCustomerContractPeriodEO customerContractPeriodEO : customerContractPeriodCollection) {

				Collection<BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusCollection = customerContractPeriodEO.getCustomerContractCarModelBonusCollection();
				for (BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO : customerContractCarModelBonusCollection) {

					Collection<BCcCustomerContractCarModelBonusAdvertisingSubsidyEO> customerContractCarModelBonusAdvertisingSubsidyCollection = customerContractCarModelBonusEO.getCustomerContractCarModelBonusAdvertisingSubsidyCollection();

					List<BCcCustomerContractCarModelBonusAdvertisingSubsidyEO> customerContractCarModelBonusAdvertisingSubsidyList = new ArrayList<>(
							customerContractCarModelBonusAdvertisingSubsidyCollection);
					for (BCcCustomerContractCarModelBonusAdvertisingSubsidyEO customerContractCarModelBonusAdvertisingSubsidyEO : customerContractCarModelBonusAdvertisingSubsidyList) {
						if (customerContractAdvertisingSubsidyMap.containsValue(customerContractCarModelBonusAdvertisingSubsidyEO.getCustomerContractAdvertisingSubsidy())) {
							customerDAO.deleteCustomerContractCarModelBonusAdvertisingSubsidy(customerContractCarModelBonusAdvertisingSubsidyEO);
						}
					}
				}

				customerDAO.flush();
			}

			for (BCcCustomerContractAdvertisingSubsidyEO customerContractAdvertisingSubsidyEO : customerContractAdvertisingSubsidyMap.values()) {
				customerDAO.deleteCustomerContractAdvertisingSubsidy(customerContractAdvertisingSubsidyEO);
			}

			customerDAO.flush();
		}

		return advertisingSubsidySettingChanged;
	}

	/**
	 * Updates the customer contract
	 *
	 * @param aCustomerContractEO Customer contract EO
	 * @param aAdvertisingSubsidyChanged Indicates whether the advertising subsidy setting has changed
	 * @param aUpdatedCustomerContractPeriodSet The set of updated customer contract periods
	 */
	private void updateCustomerContractAdvertisingSubsidy(
			BCcCustomerContractEO aCustomerContractEO,
			boolean aAdvertisingSubsidyChanged,
			Set<BCcCustomerContractPeriodEO> aUpdatedCustomerContractPeriodSet) {

		if (!aAdvertisingSubsidyChanged) {
			return;
		}

		BigDecimal globalAdvertisingSubsidy = aCustomerContractEO.getGlobalAdvertisingSubsidy();
		List<BCcCustomerContractAdvertisingSubsidyEO> customerContractAdvertisingSubsidyCollection = aCustomerContractEO.getCustomerContractAdvertisingSubsidyCollection();

		boolean manualAdvertisingSubsidy = aCustomerContractEO.isAdvertisingSubsidySupported() && (globalAdvertisingSubsidy == null)
				&& customerContractAdvertisingSubsidyCollection.isEmpty();

		Map<String, BigDecimal> customerContractCarModelBonusAdvertisingSubsidyMap = new HashMap<>();
		Map<String, BCcCustomerContractAdvertisingSubsidyEO> customerContractAdvertisingSubsidyIdentMap = new HashMap<>();

		int i = 1;
		for (BCcCustomerContractAdvertisingSubsidyEO customerContractAdvertisingSubsidyEO : customerContractAdvertisingSubsidyCollection) {

			String ident = "advertisingSubsidyStep" + i;
			customerContractCarModelBonusAdvertisingSubsidyMap.put(ident, customerContractAdvertisingSubsidyEO.getAdvertisingSubsidy());
			customerContractAdvertisingSubsidyIdentMap.put(ident, customerContractAdvertisingSubsidyEO);

			i++;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<BCcCustomerContractPeriodEO> customerContractPeriodCollection = aCustomerContractEO.getCustomerContractPeriodCollection();
		for (BCcCustomerContractPeriodEO customerContractPeriodEO : customerContractPeriodCollection) {

			boolean updated = aUpdatedCustomerContractPeriodSet.contains(customerContractPeriodEO);

			List<BCcCustomerContractConditionCarModelEO> customerContractConditionCarModelList = customerDAO.resolveCustomerContractConditionCarModelList(
					customerContractPeriodEO.getCustomerContractConditionId(),
					customerContractPeriodEO.getCustomerContractPeriodId());
			Set<BCcCustomerContractConditionCarModelEO> usedContractConditionCarModelSet = new HashSet<>(
					customerContractConditionCarModelList);

			Collection<BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusCollection = customerContractPeriodEO.getCustomerContractCarModelBonusCollection();

			for (BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO : customerContractCarModelBonusCollection) {
				BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = customerContractCarModelBonusEO.getCustomerContractConditionCarModel();
				usedContractConditionCarModelSet.remove(customerContractConditionCarModelEO);

				if (!updated && !manualAdvertisingSubsidy) {
					customerContractCarModelBonusEO.setAdvertisingSubsidy(globalAdvertisingSubsidy);
				}

				if (!updated && !customerContractAdvertisingSubsidyCollection.isEmpty()) {
					updateCustomerContractCarModelBonusAdvertisingSubsidyList(
							customerContractCarModelBonusEO,
							customerContractCarModelBonusAdvertisingSubsidyMap,
							customerContractAdvertisingSubsidyIdentMap,
							BCnPermissionLevel.ENABLED);
				}
			}
			BCcCustomerContractConditionEO customerContractConditionEO = customerContractPeriodEO.getCustomerContractCondition();

			if (customerContractConditionEO.isNotUsedCarModelsAllowed()) {
				for (BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO : usedContractConditionCarModelSet) {

					if (customerContractConditionCarModelEO.isActive()) {
						BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO = new BCcCustomerContractCarModelBonusEO();
						customerContractCarModelBonusEO.setCustomerContractPeriod(customerContractPeriodEO);
						customerContractCarModelBonusEO.setCustomerContractConditionCarModel(customerContractConditionCarModelEO);

						customerContractCarModelBonusEO.setAdvertisingSubsidy(globalAdvertisingSubsidy);

						customerDAO.insertCustomerContractCarModelBonus(customerContractCarModelBonusEO);

						if (!customerContractAdvertisingSubsidyCollection.isEmpty()) {
							updateCustomerContractCarModelBonusAdvertisingSubsidyList(
									customerContractCarModelBonusEO,
									customerContractCarModelBonusAdvertisingSubsidyMap,
									customerContractAdvertisingSubsidyIdentMap,
									BCnPermissionLevel.ENABLED);
						}
					}
				}
			}
		}

		updateCarBonusApplicationAdvertisingSubsidyExportFlag(aCustomerContractEO.getCustomerContractId(), null);
	}

	/**
	 * Updates the advertising subsidy export flag for the car bonus applications
	 *
	 * @param aCustomerContractId the identifier of the customer contract
	 * @param aCustomerContractCarModelBonusId the identifier of the customer contract car model bonus
	 */
	private void updateCarBonusApplicationAdvertisingSubsidyExportFlag(
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractCarModelBonusId) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		List<BCcCarBonusApplicationEO> carBonusApplicationList;
		if ((aCustomerContractId == null) && (aCustomerContractCarModelBonusId == null)) {
			carBonusApplicationList = Collections.emptyList();
		}
		else {
			carBonusApplicationList = carDAO.getCarBonusApplicationList(aCustomerContractId, aCustomerContractCarModelBonusId);
		}

		for (BCcCarBonusApplicationEO carBonusApplicationEO : carBonusApplicationList) {
			carBonusApplicationEO.setAdvertisingSubsidyExportRequired(true);
		}
	}

	/**
	 * Updates the business customer number
	 *
	 * @param aCustomerEO Customer EO
	 * @param aCustomerContractITO Customer contract data
	 */
	private void updateBusinessCustomerNumber(
			BCcCustomerEO aCustomerEO,
			BCiCustomerContractITO aCustomerContractITO) {

		String newBusinessCustomerNumber = aCustomerContractITO.getNewBusinessCustomerNumber();
		BCnCustomerContractState contractState = aCustomerContractITO.getContractState();

		boolean businessCustomerNumberRequired = resolveBusinessCustomerNumberRequired(aCustomerEO, contractState);

		if (!businessCustomerNumberRequired) {
			if (newBusinessCustomerNumber != null) {
				throw new BCxInvalidDataException("The business customer number [" + aCustomerEO.getBusinessCustomerNumber()
						+ "] has been already assigned for the customer [" + aCustomerEO.getCustomerName() + "]!");
			}
		}
		else {
			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
			newBusinessCustomerNumber = customerDAO.generateBusinessCustomerNumber(aCustomerEO.getMandantId());

			validateBusinessCustomerNumber(aCustomerEO.getMandantId(), aCustomerEO, newBusinessCustomerNumber);

			aCustomerEO.setBusinessCustomerNumber(newBusinessCustomerNumber);
		}

	}

	/**
	 * Creates the customer contract condition car model
	 *
	 * @param aSessionUser the session user
	 * @param aNewCustomCarModelIdentMap the new custom car model ident map
	 * @param aCustomerContractPeriodEO the customer contract period
	 * @param aCustomerContractCarModelBonusITO the customer contract car model bonus ITO
	 * @return the new customer contract condition car model
	 */
	private BCcCustomerContractConditionCarModelEO createCustomerContractConditionCustomCarModel(
			BCiSessionUser aSessionUser,
			Map<String, BCcDataId> aNewCustomCarModelIdentMap,
			BCcCustomerContractPeriodEO aCustomerContractPeriodEO,
			BCiCustomerContractCarModelBonusITO aCustomerContractCarModelBonusITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		String newCustomCarModelIdent = aCustomerContractCarModelBonusITO.getNewCustomCarModelIdent();

		BCcDataId carModelId;
		if (newCustomCarModelIdent != null) {
			BCcDataId carModelIdFromMap = aNewCustomCarModelIdentMap.get(newCustomCarModelIdent);

			if (carModelIdFromMap == null) {
				carModelId = carModelTOResolver.createCarModel(
						aSessionUser,
						aCustomerContractCarModelBonusITO.getCustomCarModel(),
						BCnCarModelType.CUSTOM);

				aNewCustomCarModelIdentMap.put(newCustomCarModelIdent, carModelId);
			}
			else {
				carModelId = carModelIdFromMap;
			}
		}
		else {
			carModelId = carModelTOResolver.createCarModel(
					aSessionUser,
					aCustomerContractCarModelBonusITO.getCustomCarModel(),
					BCnCarModelType.CUSTOM);
		}

		BCcCarModelEO carModelEO = carDAO.getCarModel(carModelId, LockMode.NONE);

		BCcCustomerContractConditionEO customerContractConditionEO = aCustomerContractPeriodEO.getCustomerContractCondition();

		Integer sortOrder = customerDAO.resolveMaximalCustomerContractConditionCarModelSortOrder(customerContractConditionEO.getCustomerContractConditionId());
		sortOrder = sortOrder == null ? 1 : sortOrder + 5;

		BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = new BCcCustomerContractConditionCarModelEO();
		customerContractConditionCarModelEO.setCustomerContractCondition(customerContractConditionEO);
		customerContractConditionCarModelEO.setCarModel(carModelEO);
		customerContractConditionCarModelEO.setCustomerContractPeriod(aCustomerContractPeriodEO);
		customerContractConditionCarModelEO.setActive(true);
		customerContractConditionCarModelEO.setActionCode(null);
		customerContractConditionCarModelEO.setSortOrder(sortOrder);

		customerDAO.insertCustomerContractConditionCarModel(customerContractConditionCarModelEO);

		customerDAO.flush();

		return customerContractConditionCarModelEO;
	}

	/**
	 * Resolves whether the advertising subsidy setting has changed
	 *
	 * @param aCustomerContractEO the customer contract EO
	 * @param aCustomerContractITO the customer contract ITO
	 * @return <code>true</code> if the advertising subsidy has changed otherwise <code>false</code>
	 */
	private boolean resolveAdvertisingSubsidyChanged(BCcCustomerContractEO aCustomerContractEO, BCiCustomerContractITO aCustomerContractITO) {

		if (aCustomerContractEO.isAdvertisingSubsidySupported() != aCustomerContractITO.isAdvertisingSubsidy()) {
			return true;
		}

		if (!BCsObjectUtils.objectsEqual(aCustomerContractEO.getAdvertisingSubsidyType(), aCustomerContractITO.getAdvertisingSubsidyType())) {
			return true;
		}

		if (!BCsObjectUtils.objectsEqual(
				aCustomerContractEO.getGlobalAdvertisingSubsidy(),
				aCustomerContractITO.getGlobalAdvertisingSubsidy())) {
			return true;
		}

		return false;
	}

	@Override
	public BCiCustomerContractValidationResultOTO validateCustomerContractAttributes(
			BCiSessionUser aSessionUser,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			BCcDataId aCustomerContractId,
			Date aValidSince,
			Date aValidUntil,
			BCcDataId aCustomerContractTypeId,
			BCcDataId aCustomerContractConditionId,
			BCnCustomerContractState aCustomerContractState,
			BCiCustomerContractAdvertisingSubsidyDataITO aCustomerContractAdvertisingSubsidyDataITO) {

		if ((aDealerId == null) && (aCustomerId == null)) {
			throw new IllegalArgumentException("The dealer or the customer has to be specified!");
		}

		if ((aCustomerId == null) && (aCustomerContractId != null)) {
			throw new IllegalArgumentException("The customer contract is specified but the customer is NULL!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcDealerEO dealerEO;
		if (aDealerId == null) {
			dealerEO = null;
		}
		else {
			dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);
		}

		BCcCustomerEO customerEO;
		if (aCustomerId == null) {
			customerEO = null;
		}
		else {
			customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
			if (dealerEO == null) {
				dealerEO = customerEO.getDealer();
			}
			/*
			 * The customer's dealer can differ from the dealer passed into the method. The reason can be
			 * modification of the associated dealer in the client but it's still not stored.
			 */
		}

		BCcCustomerContractEO customerContractEO;
		if (aCustomerContractId == null) {
			customerContractEO = null;
		}
		else {
			customerContractEO = customerDAO.getCustomerContract(aCustomerContractId, LockMode.NONE);
			if (!BCsObjectUtils.objectsEqual(customerEO, customerContractEO.getCustomer())) {
				throw new IllegalArgumentException("The customer contract belongs to another customer!");
			}
		}
		BCcCustomerContractTypeEO customerContractTypeEO = customerDAO.getCustomerContractType(aCustomerContractTypeId);

		/* Date normalization */
		Date customerContractValidSince = BCsDateTimeUtils.resolveStartOfDay(
				aValidSince,
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		Date customerContractValidUntil = BCsDateTimeUtils.resolveEndOfDay(
				aValidUntil,
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		BCnPermissionLevel validSinceModificationPermissionLevel = customerSecurityResolver.resolveValidSinceModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId);
		BCnPermissionLevel validUntilModificationPermissionLevel = customerSecurityResolver.resolveValidUntilModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId);
		BCnPermissionLevel contractTypeModificationPermissionLevel = customerSecurityResolver.resolveContractTypeModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId);
		BCnPermissionLevel contractStateModificationPermissionLevel = customerSecurityResolver.resolveContractStateModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId);

		boolean success = true;
		BCnCustomerContractValidationResultType validationResultType = null;
		String message = null;

		boolean customerContractBonusReloadNecessary;
		BCiCustomerContractBonusOTO customerContractBonusOTO;
		boolean moreCustomerContractConditionsAvailable = false;
		BCiMoreCustomerContractConditionsDataOTO moreCustomerContractConditionsDataOTO = null;

		BCiCustomerContractBonusOTO assumedCustomerContractBonusOTO = null;

		try {
			validateCustomerContractDates(
					aSessionUser,
					customerEO,
					customerContractEO,
					customerContractValidSince,
					customerContractValidUntil,
					validSinceModificationPermissionLevel,
					validUntilModificationPermissionLevel);

			validateCustomerContractType(
					aSessionUser,
					dealerEO,
					customerEO,
					customerContractEO,
					customerContractTypeEO,
					customerContractValidSince,
					contractTypeModificationPermissionLevel);

			if (aCustomerContractState != null) {
				validateCustomerContractState(
						aSessionUser,
						dealerEO,
						customerEO,
						customerContractEO,
						customerContractValidSince,
						customerContractValidUntil,
						customerContractTypeEO,
						aCustomerContractAdvertisingSubsidyDataITO != null && aCustomerContractAdvertisingSubsidyDataITO.isAdvertisingSubsidy(),
						aCustomerContractState,
						contractStateModificationPermissionLevel);
			}

			if (BCnPermissionLevel.ENABLED.equals(validSinceModificationPermissionLevel)
					|| BCnPermissionLevel.ENABLED.equals(contractTypeModificationPermissionLevel)) {

				/* Verification of customer contract conditions */

				BCcCustomerContractConditionEO customerContractConditionEO;

				if (customerContractEO == null) {

					List<BCcCustomerContractConditionEO> customerContractConditionList = resolveCustomerContractConditionList(
							customerContractTypeEO,
							customerContractValidSince,
							customerContractValidUntil);

					if (customerContractConditionList.isEmpty()) {
						throw new IllegalStateException("No customer contract conditions have been found!");
					}

					if (customerContractConditionList.size() > 1) {
						BCnPermissionLevel customerContractCreationWithMoreContractPeriodsPermissionLevel = customerSecurityResolver.resolveCustomerContractCreationWithMoreContractPeriodsPermissionLevel(
								aSessionUser,
								aCustomerId);

						if (!BCnPermissionLevel.ENABLED.equals(customerContractCreationWithMoreContractPeriodsPermissionLevel)) {
							throw localizableException(
									BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMERCONTRACT_FACADE_MORECUSTOMERCONTRACTCONDITIONPERIOD),
									null,
									BCnMessageType.WARNING);
						}

						moreCustomerContractConditionsAvailable = true;

						List<BCcCarModelEO> oldCarModelList = resolveOldCarModelListFromPreviousConditions(customerContractConditionList);

						boolean oldCarModelsInPreviousConditions;
						List<String> affectedCarModelNameList;
						BCnCustomerContractState recommendedContractState;

						if (oldCarModelList.isEmpty()) {
							oldCarModelsInPreviousConditions = false;
							affectedCarModelNameList = Collections.emptyList();
							recommendedContractState = null;
						}
						else {
							oldCarModelsInPreviousConditions = true;

							affectedCarModelNameList = new ArrayList<>();
							for (BCcCarModelEO carModelEO : oldCarModelList) {
								affectedCarModelNameList.add(carModelEO.getCarModelName());
							}
							Collections.sort(affectedCarModelNameList);

							List<BCnCustomerContractState> availableCustomerContractStateList = resolveAvailableCustomerContractStateList(
									aSessionUser,
									dealerEO,
									customerEO,
									null,
									customerContractValidSince,
									customerContractValidUntil,
									customerContractTypeEO,
									aCustomerContractAdvertisingSubsidyDataITO != null
											&& aCustomerContractAdvertisingSubsidyDataITO.isAdvertisingSubsidy());
							recommendedContractState = availableCustomerContractStateList.isEmpty() ? null : availableCustomerContractStateList.get(0);
						}

						moreCustomerContractConditionsDataOTO = customerContractTOHelper.fillMoreCustomerContractConditionsDataOTO(
								new BCcgdMoreCustomerContractConditionsDataOTO(),
								oldCarModelsInPreviousConditions,
								affectedCarModelNameList,
								recommendedContractState);
					}

					customerContractConditionEO = customerContractConditionList.get(customerContractConditionList.size() - 1);
				}
				else {
					Date customerContractConditionValidSince;

					if (customerContractEO.getCustomerContractPeriodCollection().size() > 1) {
						/* The latest conditions have to be used in case of more periods */
						BCcCustomerContractPeriodEO lastCustomerContractPeriodEO = customerContractEO.getLastCustomerContractPeriod();
						customerContractConditionValidSince = lastCustomerContractPeriodEO.getValidSince();
					}
					else {
						customerContractConditionValidSince = customerContractValidSince;
					}

					customerContractConditionEO = resolveCustomerContractCondition(customerContractTypeEO, customerContractConditionValidSince);
				}

				if (!BCsObjectUtils.objectsEqual(customerContractConditionEO.getCustomerContractConditionId(), aCustomerContractConditionId)) {

					success = false;
					customerContractBonusReloadNecessary = true;

					boolean forceDisableCustomerContractPeriodSplitting = false;
					if (customerContractEO != null) {
						if (!BCsObjectUtils.objectsEqual(customerContractEO.getValidSince(), customerContractValidSince)) {
							forceDisableCustomerContractPeriodSplitting = true;
						}

						BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = customerContractEO.getLastCustomerContractHistory();
						if (!BCsObjectUtils.objectsEqual(lastCustomerContractHistoryEO.getContractType(), customerContractTypeEO)) {
							forceDisableCustomerContractPeriodSplitting = true;
						}
					}

					customerContractBonusOTO = resolveCustomerContractBonus(
							aSessionUser,
							customerContractEO,
							null,
							customerContractConditionEO,
							true,
							false,
							forceDisableCustomerContractPeriodSplitting,
							null,
							aCustomerContractAdvertisingSubsidyDataITO);

					boolean possibleToAssumeCustomerContractCondition = resolvePossibleToAssumeCustomerContractCondition(
							customerEO,
							customerContractEO,
							customerContractTypeEO);

					if (possibleToAssumeCustomerContractCondition) {
						assumedCustomerContractBonusOTO = resolveAssumedCustomerCarModelBonus(
								customerEO.getCustomerId(),
								customerContractTypeEO.getCustomerContractTypeId(),
								customerContractValidSince,
								customerContractBonusOTO);
					}

					if (aCustomerContractConditionId != null) {
						message = BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMERCONTRACT_FACADE_CUSTOMERCONTRACTCONDITIONRELOADISNE);
					}
				}
				else {
					customerContractBonusReloadNecessary = false;
					customerContractBonusOTO = null;
				}
			}
			else {
				customerContractBonusReloadNecessary = false;
				customerContractBonusOTO = null;
			}

		}
		catch (BCxLocalizableException ex) {
			success = false;
			message = ex.getLocalizedMessage();
			if (ex instanceof BCxCustomerContractValidationException) {
				validationResultType = ((BCxCustomerContractValidationException) ex).getValidationResultType();
			}

			customerContractBonusReloadNecessary = false;
			customerContractBonusOTO = null;
			moreCustomerContractConditionsAvailable = false;
			moreCustomerContractConditionsDataOTO = null;
		}

		if (!success && validationResultType == null) {
			validationResultType = BCnCustomerContractValidationResultType.UNKNOWN;
		}

		BCiCustomerContractValidationResultOTO customerContractValidationResultOTO = customerContractTOHelper.fillCustomerContractValidationResultOTO(
				new BCcgdCustomerContractValidationResultOTO(),
				success,
				validationResultType,
				message,
				customerContractBonusReloadNecessary,
				customerContractBonusOTO,
				false,
				moreCustomerContractConditionsAvailable,
				moreCustomerContractConditionsDataOTO,
				assumedCustomerContractBonusOTO);

		return customerContractValidationResultOTO;
	}

	/**
	 * Validates the customer contract dates for given customer and contract
	 *
	 * @param aSessionUser The session user
	 * @param aCustomerEO Customer EO
	 * @param aCustomerContractEO Customer contract EO
	 * @param aValidSince The contract since date
	 * @param aValidUntil The contract until date
	 * @param aValidSinceModificationPermissionLevel Permission level
	 * @param aValidUntilModificationPermissionLevel Permission level
	 */
	private void validateCustomerContractDates(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCcCustomerContractEO aCustomerContractEO,
			Date aValidSince,
			Date aValidUntil,
			BCnPermissionLevel aValidSinceModificationPermissionLevel,
			BCnPermissionLevel aValidUntilModificationPermissionLevel) {

		if (aValidSince == null) {
			throw new IllegalArgumentException("The valid since date has to be specified!");
		}

		if (aValidUntil == null) {
			throw new IllegalArgumentException("The valid until date has to be specified!");
		}

		if (!BCnPermissionLevel.ENABLED.equals(aValidSinceModificationPermissionLevel)) {
			if (aCustomerContractEO == null) {
				throw new IllegalArgumentException("The customer contract was not specified [null]!");
			}

			if (!BCsObjectUtils.objectsEqual(aValidSince, aCustomerContractEO.getValidSince())) {
				throw new BCxInvalidDataException("The \"valid since\" date can't be modified!");
			}
		}

		if (!BCnPermissionLevel.ENABLED.equals(aValidUntilModificationPermissionLevel)) {
			if (aCustomerContractEO == null) {
				throw new IllegalArgumentException("The customer contract was not specified [null]!");
			}

			if (!BCsObjectUtils.objectsEqual(aValidUntil, aCustomerContractEO.getValidUntil())) {
				throw new BCxInvalidDataException("The \"valid until\" date can't be modified!");
			}
		}

		if (aCustomerContractEO != null) {
			if (BCsObjectUtils.objectsEqual(aCustomerContractEO.getValidSince(), aValidSince)
					&& BCsObjectUtils.objectsEqual(aCustomerContractEO.getValidUntil(), aValidUntil)) {

				return;
			}
		}

		/* Data validation */

		if (aValidSince.after(aValidUntil)) {
			throw new BCxInvalidDataException("The \"valid since\" date has to be before \"valid until\" date!");
		}

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (currentUserRole.isDealerUserRole()) {

			boolean isCustomerContractInOneYear = BCsCommonUtils.resolveDatePartEquals(
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale(),
					Calendar.YEAR,
					aValidSince,
					aValidUntil);

			if (!isCustomerContractInOneYear) {
				throw localizableException(
						BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMERCONTRACT_FACADE_CONTRACTDATEMUSTBEINSAMEYEAR),
						BCnMessageType.WARNING);
			}

		}

		Integer maximalCustomerContractDurationInDays = resolveMaximalCustomerContractDurationInDays(aCustomerContractEO);
		if (maximalCustomerContractDurationInDays != null) {
			Date maximalEndDate = BCsDateTimeUtils.add(
					aValidSince,
					BCsDateTimeUtils.MILLISECONDS_PER_DAY * maximalCustomerContractDurationInDays);
			maximalEndDate = BCsDateTimeUtils.resolveEndOfDay(maximalEndDate, aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());

			if (aValidUntil.after(maximalEndDate)) {
				throw new BCxInvalidDataException("The \"valid until\" date has to be before ["
						+ BCsCommonUtils.formatShortDate(maximalEndDate, aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale())
						+ "] date!");
			}
		}

		List<BCcCustomerContractEO> overlappedCustomerContractList;
		if (aCustomerEO == null) {
			overlappedCustomerContractList = Collections.emptyList();
		}
		else {
			overlappedCustomerContractList = resolveOverlappedCustomerContractList(aCustomerEO, aCustomerContractEO, aValidSince, aValidUntil);
		}

		if (!overlappedCustomerContractList.isEmpty()) {
			String message = BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMERCONTRACT_FACADE_INVALIDCUSTOMERCONTRACTDATES);
			throw localizableException(message, null, BCnMessageType.WARNING);
		}

		if (aCustomerContractEO != null) {
			Date minimalEndDate = resolveCustomerContractMinimalEndDate(aSessionUser, aCustomerContractEO);
			if (minimalEndDate != null) {
				if (aValidUntil.before(minimalEndDate)) {
					String message = BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMERCONTRACT_FACADE_INVALIDCUSTOMERCONTRACTUNTILDATE);
					throw localizableException(message, null, BCnMessageType.WARNING);
				}
			}
		}
	}

	/**
	 * Validates the customer contract type
	 *
	 * @param aSessionUser Session user
	 * @param aDealerEO Dealer EO
	 * @param aCustomerEO Customer EO
	 * @param aCustomerContractEO Customer contract EO
	 * @param aCustomerContractTypeEO Customer contract type EO
	 * @param aValidSince Customer contract valid since
	 * @param aContractTypeModificationPermissionLevel Permission level
	 */
	private void validateCustomerContractType(
			BCiSessionUser aSessionUser,
			BCcDealerEO aDealerEO,
			BCcCustomerEO aCustomerEO,
			BCcCustomerContractEO aCustomerContractEO,
			BCcCustomerContractTypeEO aCustomerContractTypeEO,
			Date aValidSince,
			BCnPermissionLevel aContractTypeModificationPermissionLevel) {

		if (aCustomerContractTypeEO == null) {
			throw new IllegalArgumentException("The customer contract type has to be specified!");
		}

		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO;
		if (aCustomerContractEO == null) {
			lastCustomerContractHistoryEO = null;
		}
		else {
			lastCustomerContractHistoryEO = aCustomerContractEO.getLastCustomerContractHistory();
		}

		if (!BCnPermissionLevel.ENABLED.equals(aContractTypeModificationPermissionLevel)) {
			if (lastCustomerContractHistoryEO == null) {
				throw new IllegalArgumentException("The customer contract was not specified [null]!");
			}

			if (!BCsObjectUtils.objectsEqual(aCustomerContractTypeEO, lastCustomerContractHistoryEO.getContractType())) {
				throw new BCxInvalidDataException("The \"customer contract type\" can't be modified!");
			}
		}

		if (lastCustomerContractHistoryEO != null) {
			if (BCsObjectUtils.objectsEqual(aCustomerContractTypeEO, lastCustomerContractHistoryEO.getContractType())) {
				return;
			}
		}

		/* Data validation */

		List<BCcCustomerContractTypeEO> availableCustomerContractTypeList = resolveAvailableCustomerContractTypeList(
				aSessionUser,
				aCustomerEO == null ? aDealerEO : aCustomerEO.getDealer(),
				null);
		if (!availableCustomerContractTypeList.contains(aCustomerContractTypeEO)) {
			throw new BCxInvalidDataException("The customer contract type [" + aCustomerContractTypeEO.getCustomerContractTypeName()
					+ "] is not among the available customer contract types!");
		}

		BCcCustomerContractConditionEO customerContractConditionEO = resolveCustomerContractCondition(aCustomerContractTypeEO, aValidSince);
		if (customerContractConditionEO == null) {
			String message = BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMERCONTRACT_FACADE_NOCUSOTMERCONTRACTCONDITIOFORCONTRA);
			throw new BCxCustomerContractValidationException(
					message,
					BCnCustomerContractValidationResultType.NO_CUSTOMER_CONTRACT_CONDITIONS,
					null,
					BCnMessageType.WARNING);
		}
	}

	/**
	 * Validates the customer contract state
	 *
	 * @param aSessionUser Session user
	 * @param aDealerEO dealer EO
	 * @param aCustomerEO Customer EO
	 * @param aCustomerContractEO Customer contract EO
	 * @param aValidSince Valid since date
	 * @param aValidUntil Valid until date
	 * @param aCustomerContractTypeEO Customer contract type
	 * @param aAdvertisingSubsidySupported Indicates whether the advertising subsidy is supported or
	 * 		not
	 * @param aCustomerContractState Customer contract state
	 * @param aContractStateModificationPermissionLevel Permission level
	 */
	private void validateCustomerContractState(
			BCiSessionUser aSessionUser,
			BCcDealerEO aDealerEO, BCcCustomerEO aCustomerEO,
			BCcCustomerContractEO aCustomerContractEO,
			Date aValidSince,
			Date aValidUntil,
			BCcCustomerContractTypeEO aCustomerContractTypeEO,
			boolean aAdvertisingSubsidySupported,
			BCnCustomerContractState aCustomerContractState,
			BCnPermissionLevel aContractStateModificationPermissionLevel) {

		if (aCustomerContractState == null) {
			throw new IllegalArgumentException("The customer contract state has to be specified!");
		}

		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO;
		if (aCustomerContractEO == null) {
			lastCustomerContractHistoryEO = null;
		}
		else {
			lastCustomerContractHistoryEO = aCustomerContractEO.getLastCustomerContractHistory();
		}

		if (!BCnPermissionLevel.ENABLED.equals(aContractStateModificationPermissionLevel)) {
			if (lastCustomerContractHistoryEO == null) {
				throw new IllegalArgumentException("The customer contract was not specified [null]!");
			}

			if (!BCsObjectUtils.objectsEqual(aCustomerContractState, lastCustomerContractHistoryEO.getContractState())) {
				throw new BCxInvalidDataException("The \"customer contract state\" can't be modified!");
			}
		}

		if (lastCustomerContractHistoryEO != null) {
			if (BCsObjectUtils.objectsEqual(aCustomerContractState, lastCustomerContractHistoryEO.getContractState())) {
				return;
			}
		}

		List<BCnCustomerContractState> availableCustomerContractStateList = resolveAvailableCustomerContractStateList(
				aSessionUser,
				aDealerEO,
				aCustomerEO,
				aCustomerContractEO,
				aValidSince,
				aValidUntil,
				aCustomerContractTypeEO,
				aAdvertisingSubsidySupported);
		if (!availableCustomerContractStateList.contains(aCustomerContractState)) {
			throw new BCxInvalidDataException("The customer contract state [" + aCustomerContractState
					+ "] is not among the available customer contract states!");
		}
	}

	/**
	 * Validates the customer contract extension type
	 *
	 * @param aCustomerContractEO Customer contract EO
	 * @param aCustomerContractExtensionType Customer contract extension type
	 * @param aContractExtensionTypeModificationPermissionLevel Permission level
	 */
	private void validateCustomerContractExtensionType(
			BCcCustomerContractEO aCustomerContractEO,
			BCnCustomerContractExtensionType aCustomerContractExtensionType,
			BCnPermissionLevel aContractExtensionTypeModificationPermissionLevel) {

		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO;
		if (aCustomerContractEO == null) {
			lastCustomerContractHistoryEO = null;
		}
		else {
			lastCustomerContractHistoryEO = aCustomerContractEO.getLastCustomerContractHistory();
		}

		BCnCustomerContractExtensionType lastCustomerContractExtensionType = lastCustomerContractHistoryEO == null ? null
				: lastCustomerContractHistoryEO.getContractExtensionType();

		if (!BCnPermissionLevel.ENABLED.equals(aContractExtensionTypeModificationPermissionLevel)) {
			if (!BCsObjectUtils.objectsEqual(aCustomerContractExtensionType, lastCustomerContractExtensionType)) {
				throw new BCxInvalidDataException("The \"customer contract extension type\" can't be modified!");
			}
		}

		if (BCsObjectUtils.objectsEqual(aCustomerContractExtensionType, lastCustomerContractExtensionType)) {
			return;
		}

		List<BCnCustomerContractExtensionType> availableCustomerContractExtensionTypeList = resolveAvailableCustomerContractExtensionTypeList(
				lastCustomerContractExtensionType);

		if (!availableCustomerContractExtensionTypeList.contains(aCustomerContractExtensionType)) {
			throw new BCxInvalidDataException("The customer contract extension type [" + aCustomerContractExtensionType
					+ "] is not among the available customer contract extension types!");
		}
	}

	/**
	 * Validates the customer contract responsible user role
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 * @param aCustomerContractEO Customer contract EO
	 * @param aCustomerContractTypeEO customer contact type
	 * @param aCustomerContractState Customer contract state
	 * @param aResponsibleUserRoleDefinitionEO Responsible user role definition
	 * @param aResponsibleUserRoleModificationPermissionLevel Permission level
	 */
	private void validateCustomerContractResponsibleUserRole(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCcCustomerContractEO aCustomerContractEO,
			BCcCustomerContractTypeEO aCustomerContractTypeEO,
			BCnCustomerContractState aCustomerContractState,
			BCcUserRoleDefinitionEO aResponsibleUserRoleDefinitionEO,
			BCnPermissionLevel aResponsibleUserRoleModificationPermissionLevel) {

		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO;
		if (aCustomerContractEO == null) {
			lastCustomerContractHistoryEO = null;
		}
		else {
			lastCustomerContractHistoryEO = aCustomerContractEO.getLastCustomerContractHistory();
		}

		if (!BCnPermissionLevel.ENABLED.equals(aResponsibleUserRoleModificationPermissionLevel)) {
			if (lastCustomerContractHistoryEO == null) {
				throw new IllegalArgumentException("The customer contract was not specified [null]!");
			}

			if (!BCsObjectUtils.objectsEqual(
					aResponsibleUserRoleDefinitionEO,
					lastCustomerContractHistoryEO.getResponsibleUserRoleDefinition())) {
				throw new BCxInvalidDataException("The \"responsible user role\" can't be modified!");
			}
		}

		if (lastCustomerContractHistoryEO != null) {
			if (BCsObjectUtils.objectsEqual(aResponsibleUserRoleDefinitionEO, lastCustomerContractHistoryEO.getResponsibleUserRoleDefinition())) {
				return;
			}
		}

		BCcCustomerContractUserRoles availableResponsibleUserRoles = resolveAvailableResponsibleUserRoles(
				aSessionUser,
				aCustomerEO,
				aCustomerContractEO,
				aCustomerContractTypeEO,
				aCustomerContractState);
		List<BCnUserRole> availableResponsibleUserRoleList = availableResponsibleUserRoles.getAvailableUserRoleList();

		if ((aResponsibleUserRoleDefinitionEO == null) && (availableResponsibleUserRoleList.isEmpty())) {
			return;
		}

		BCnUserRole userRole = aResponsibleUserRoleDefinitionEO == null ? null : aResponsibleUserRoleDefinitionEO.getUserRole();

		if (!availableResponsibleUserRoleList.contains(userRole)) {
			throw new BCxInvalidDataException("The user role [" + userRole + "] is not among the available responsible user roles!");
		}
	}

	/**
	 * Validates the customer contract responsible user role
	 *
	 * @param aCustomerContractEO Customer contract EO
	 * @param aMaximalEmployeeCertificateCount teh new value
	 * @param aMaximalEmployeeCertificateCountModificationPermissionLevel Permission level
	 */
	private void validateCustomerContractMaximalEmployeeCertificateCount(
			BCcCustomerContractEO aCustomerContractEO,
			Integer aMaximalEmployeeCertificateCount,
			BCnPermissionLevel aMaximalEmployeeCertificateCountModificationPermissionLevel) {

		if (!BCnPermissionLevel.ENABLED.equals(aMaximalEmployeeCertificateCountModificationPermissionLevel)) {

			if (!BCsObjectUtils.objectsEqual(aMaximalEmployeeCertificateCount, aCustomerContractEO.getMaxEmployeeCertificates())) {
				throw new BCxInvalidDataException("The \"maximal number of employee certificates\" can't be modified!");
			}
		}

		int generatedCount = aCustomerContractEO.getCustomerContractEmployeeCertificateCollection().size();
		int maximalCount = aMaximalEmployeeCertificateCount == null ? 0 : aMaximalEmployeeCertificateCount;

		if (generatedCount > maximalCount) {
			throw new BCxInvalidDataException(
					"The \"maximal number of employee certificates\" can't be lower than the number of already generated certificates!");
		}
	}

	/**
	 * Validates the customer contract advertising subsidy data
	 *
	 * @param aCustomerContractTypeEO The customer contract type EO
	 * @param aCustomerEO Customer EO
	 * @param aNewAdvertisingSubsidySupported New "advertising subsidy supported" value
	 * @param aOldAdvertisingSubsidySupported Old "advertising subsidy supported" value
	 * @param aNewDealerNumberForCustomer New "dealer number for customer" value
	 * @param aOldDealerNumberForCustomer Old "dealer number for customer" value
	 * @param aNewAdvertisingSubsidyType New "advertising subsidy type" value
	 * @param aOldAdvertisingSubsidyType Old "advertising subsidy type" value
	 * @param aAdvertisingSubsidyAssignmentType Advertising subsidy assignment type
	 * @param aNewGlobalAdvertisingSubsidy New "global advertising subsidy" value
	 * @param aOldGlobalAdvertisingSubsidy Old "global advertising subsidy" value
	 * @param aNewAdvertisingSubsidyList New list of "advertising subsidy" steps
	 * @param aOldAdvertisingSubsidyList Old list of "advertising subsidy" steps
	 * @param aAdvertisingSubsidyDataModificationPermissionLevel Permission level
	 */
	private void validateCustomerContractAdvertisingSubsidyData(
			BCcCustomerContractTypeEO aCustomerContractTypeEO,
			BCcCustomerEO aCustomerEO,
			boolean aNewAdvertisingSubsidySupported,
			boolean aOldAdvertisingSubsidySupported,
			String aNewDealerNumberForCustomer,
			String aOldDealerNumberForCustomer,
			BCnCustomerContractAdvertisingSubsidyType aNewAdvertisingSubsidyType,
			BCnCustomerContractAdvertisingSubsidyType aOldAdvertisingSubsidyType,
			BCnCustomerContractAdvertisingSubsidyAssignmentType aAdvertisingSubsidyAssignmentType,
			BigDecimal aNewGlobalAdvertisingSubsidy,
			BigDecimal aOldGlobalAdvertisingSubsidy,
			List<BCiCustomerContractAdvertisingSubsidyITO> aNewAdvertisingSubsidyList,
			Collection<BCcCustomerContractAdvertisingSubsidyEO> aOldAdvertisingSubsidyList,
			BCnPermissionLevel aAdvertisingSubsidyDataModificationPermissionLevel) {

		List<BCiCustomerContractAdvertisingSubsidyITO> newAdvertisingSubsidyList = aNewAdvertisingSubsidyList;
		if (newAdvertisingSubsidyList == null) {
			newAdvertisingSubsidyList = Collections.emptyList();
		}

		validateCustomerContractFieldValue(
				aNewAdvertisingSubsidySupported,
				aOldAdvertisingSubsidySupported,
				true,
				aAdvertisingSubsidyDataModificationPermissionLevel,
				"advertising subsidy");
		validateCustomerContractFieldValue(
				aNewDealerNumberForCustomer,
				aOldDealerNumberForCustomer,
				aNewAdvertisingSubsidySupported,
				aAdvertisingSubsidyDataModificationPermissionLevel,
				"dealer number for customer contract");
		validateCustomerContractFieldValue(
				aNewAdvertisingSubsidyType,
				aOldAdvertisingSubsidyType,
				aNewAdvertisingSubsidySupported,
				aAdvertisingSubsidyDataModificationPermissionLevel,
				"advertising subsidy type");
		validateCustomerContractFieldValue(
				aNewGlobalAdvertisingSubsidy,
				aOldGlobalAdvertisingSubsidy,
				false,
				aAdvertisingSubsidyDataModificationPermissionLevel,
				"global advertising subsidy");
		validateCustomerContractFieldValue(
				newAdvertisingSubsidyList.size(),
				aOldAdvertisingSubsidyList.size(),
				false,
				aAdvertisingSubsidyDataModificationPermissionLevel,
				"advertising subsidy list");

		if (aNewAdvertisingSubsidySupported) {
			if (BCnCustomerContractAdvertisingSubsidyAssignmentType.ALL_CAR_MODELS.equals(aAdvertisingSubsidyAssignmentType)) {
				if (aNewGlobalAdvertisingSubsidy == null) {
					throw new BCxInvalidDataException("The global advertising subsidy has to be specified!");
				}
				if (!newAdvertisingSubsidyList.isEmpty()) {
					throw new BCxInvalidDataException("The advertising subsidy list has to be empty!");
				}
			}
			else if (BCnCustomerContractAdvertisingSubsidyAssignmentType.SINGLE_CAR_MODEL.equals(aAdvertisingSubsidyAssignmentType)) {
				if (aNewGlobalAdvertisingSubsidy != null) {
					throw new BCxInvalidDataException("The global advertising subsidy has to be null!");
				}
				if (!newAdvertisingSubsidyList.isEmpty()) {
					throw new BCxInvalidDataException("The advertising subsidy list has to be empty!");
				}
			}
			else if (BCnCustomerContractAdvertisingSubsidyAssignmentType.APPLICATION_DEPENDENT_STEPS.equals(aAdvertisingSubsidyAssignmentType)) {
				if (aNewGlobalAdvertisingSubsidy != null) {
					throw new BCxInvalidDataException("The global advertising subsidy has to be null!");
				}
				if (newAdvertisingSubsidyList.isEmpty()) {
					throw new BCxInvalidDataException("The advertising subsidy list has to contain at least one item!");
				}
			}
			else {
				throw new IllegalArgumentException("Unknown advertising subsidy assignment type [" + aAdvertisingSubsidyAssignmentType + "]!");
			}

			if (BCnPermissionLevel.ENABLED.equals(aAdvertisingSubsidyDataModificationPermissionLevel)) {
				validateDealerNumberForCustomer(aCustomerEO.getMandantId(), aCustomerContractTypeEO, aCustomerEO, aNewDealerNumberForCustomer);
			}
			else {
				Map<BCcDataId, BCiCustomerContractAdvertisingSubsidyITO> newAdvertisingSubsidyMap = new HashMap<>();
				for (BCiCustomerContractAdvertisingSubsidyITO customerContractAdvertisingSubsidyITO : newAdvertisingSubsidyList) {
					newAdvertisingSubsidyMap.put(
							customerContractAdvertisingSubsidyITO.getCustomerContractAdvertisingSubsidyId(),
							customerContractAdvertisingSubsidyITO);
				}

				for (BCcCustomerContractAdvertisingSubsidyEO customerContractAdvertisingSubsidyEO : aOldAdvertisingSubsidyList) {
					BCiCustomerContractAdvertisingSubsidyITO customerContractAdvertisingSubsidyITO = newAdvertisingSubsidyMap.remove(
							customerContractAdvertisingSubsidyEO.getCustomerContractAdvertisingSubsidyId());
					if (customerContractAdvertisingSubsidyITO == null) {
						throw new BCxInvalidDataException("The advertising subsidy list has been changed!");
					}

					validateCustomerContractFieldValue(
							customerContractAdvertisingSubsidyEO.getApplicationFrom(),
							customerContractAdvertisingSubsidyITO.getApplicationFrom(),
							true,
							aAdvertisingSubsidyDataModificationPermissionLevel,
							"advertising subsidy application FROM value");
					validateCustomerContractFieldValue(
							customerContractAdvertisingSubsidyEO.getApplicationTo(),
							customerContractAdvertisingSubsidyITO.getApplicationTo(),
							true,
							aAdvertisingSubsidyDataModificationPermissionLevel,
							"advertising subsidy application TO value");
					validateCustomerContractFieldValue(
							customerContractAdvertisingSubsidyEO.getAdvertisingSubsidy(),
							customerContractAdvertisingSubsidyITO.getAdvertisingSubsidy(),
							true,
							aAdvertisingSubsidyDataModificationPermissionLevel,
							"advertising subsidy value");
				}
			}
		}
		else {
			if (aNewDealerNumberForCustomer != null) {
				throw new BCxInvalidDataException(
						"The dealer number for the customer has to be null because the advertising subsidy is not supported!");
			}
			if (aNewAdvertisingSubsidyType != null) {
				throw new BCxInvalidDataException("The advertising subsidy type has to be null because the advertising subsidy is not supported!");
			}
			if (aNewGlobalAdvertisingSubsidy != null) {
				throw new BCxInvalidDataException(
						"The global advertising subsidy value has to be null because the advertising subsidy is not supported!");
			}
			if (!newAdvertisingSubsidyList.isEmpty()) {
				throw new BCxInvalidDataException("The advertising subsidy list has to be empty because the advertising subsidy is not supported!");
			}
		}
	}

	@Override
	public void validateBusinessCustomerNumber(BCcDataId aMandantId, BCcCustomerEO aCustomerEO, String aBusinessCustomerNumber) {

		if (aMandantId == null) {
			throw new IllegalArgumentException("The mandant has to be specified");
		}

		if (aBusinessCustomerNumber == null) {
			throw new IllegalArgumentException("The business customer number has to be specified");
		}

		if ((aCustomerEO != null) && (aCustomerEO.getBusinessCustomerNumber() != null)) {
			throw new BCxInvalidDataException("The business customer number the been already assigned to the customer ["
					+ aCustomerEO.getCustomerName() + "]!");
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerEO foundCustomerEO = customerDAO.findCustomer(aMandantId, aBusinessCustomerNumber);
		if (foundCustomerEO == null) {
			return;
		}

		String message = BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_BUSINESSNUMBERALREADYEXIST, aBusinessCustomerNumber);
		throw localizableException(message, null, BCnMessageType.WARNING);
	}

	@Override
	public void validateDealerNumberForCustomer(
			BCcDataId aMandantId,
			BCcCustomerContractTypeEO aCustomerContractTypeEO,
			BCcCustomerEO aCustomerEO,
			String aDealerNumberForCustomer) {

		if (aCustomerContractTypeEO.isSameDealerNumberForCustomerSupported()) {

			/*
			 * The "BK mit Lieferabkommen" and "Autovermieter - regional" accept also the main dealer
			 * numbers
			 */

			if (aCustomerEO != null) {
				BCcDealerEO dealerEO = aCustomerEO.getDealer();
				if (dealerEO.getMainDealer() != null) {
					dealerEO = dealerEO.getMainDealer();
				}

				if (BCsObjectUtils.objectsEqual(dealerEO.getDealerNumber(), aDealerNumberForCustomer)) {
					return;
				}
			}
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcDealerEO foundDealerEO = dealerDAO.findDealer(aMandantId, aDealerNumberForCustomer);
		if (foundDealerEO == null) {
			return;
		}

		String dealerName = BCsCommonUtils.resolveDealerNameAndNumber(foundDealerEO.getDealerName(), foundDealerEO.getDealerNumber());

		String message = BCsLocalizator.getText(
				BCrgPSAFSBundle.CUSTOMER_FACADE_DEALERNUMBERFORCUSTOMERALREADYEXIST,
				aDealerNumberForCustomer,
				dealerName);

		throw localizableException(message, null, BCnMessageType.WARNING);
	}

	/**
	 * Validates customer contract cars conditions
	 *
	 * @param aCustomerContractEO Customer contract data
	 */
	private void validateCustomerContractCars(BCcCustomerContractEO aCustomerContractEO) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcCustomerEO customerEO = aCustomerContractEO.getCustomer();

		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = aCustomerContractEO.getLastCustomerContractHistory();
		BCcCustomerContractTypeEO contractTypeEO = lastCustomerContractHistoryEO.getContractType();

		Integer newCustomerContractMinimalCustomerTotalVehicleCount = contractTypeEO.getNewCustomerContractMinimalCustomerTotalVehicleCount();
		if (newCustomerContractMinimalCustomerTotalVehicleCount == null) {

			BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(customerEO.getMandantId());
			newCustomerContractMinimalCustomerTotalVehicleCount = systemConfigurationEO.getNewCustomerContractMinimalCustomerTotalVehicleCount();
		}

		boolean err = false;

		if (newCustomerContractMinimalCustomerTotalVehicleCount > 0) {
			int estimated = -1;
			int customerCurrentCars = 0;

			Collection<BCcCustomerVehicleSegmentEO> customerVehicleSegmentCollection = customerEO.getCustomerVehicleSegmentCollection();
			for (BCcCustomerVehicleSegmentEO customerVehicleSegmentEO : customerVehicleSegmentCollection) {
				Integer cct = customerVehicleSegmentEO.getTotalVehicleCount();
				if (customerVehicleSegmentEO.getVehicleSegment().isEstimatedTotal()) {
					estimated = cct != null ? cct : estimated;
				}
				else {
					customerCurrentCars += cct == null ? 0 : cct;
				}
			}

			int max = Math.max(customerCurrentCars, estimated);
			err = max < newCustomerContractMinimalCustomerTotalVehicleCount;
		}

		if (err) {
			String errMsg = BCsLocalizator.getText(
					BCrgPSAFSBundle.CUSTOMER_CONTRACT_CUSTOMERCONTRACTCARVALIDATIONERROR,
					newCustomerContractMinimalCustomerTotalVehicleCount);

			throw localizableException(errMsg, null, BCnMessageType.WARNING);
		}
	}

	/**
	 * Validates the customer contract - general rules
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerContractEO the customer contract
	 */
	private void validateCustomerContract(BCiSessionUser aSessionUser, BCcCustomerContractEO aCustomerContractEO) {

		BCnCustomerContractState contractState = aCustomerContractEO.getLastCustomerContractHistory().getContractState();
		if (!BCnCustomerContractState.RELEASED.equals(contractState) && !BCnCustomerContractState.ACTIVE.equals(contractState)) {
			return;
		}

		List<BCcCustomerContractPeriodEO> customerContractPeriodCollection = aCustomerContractEO.getCustomerContractPeriodCollection();
		for (BCcCustomerContractPeriodEO customerContractPeriodEO : customerContractPeriodCollection) {

			Collection<BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusCollection = customerContractPeriodEO.getCustomerContractCarModelBonusCollection();
			for (BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO : customerContractCarModelBonusCollection) {
				BigDecimal discount = customerContractCarModelBonusEO.getDiscount();
				BigDecimal bonus = customerContractCarModelBonusEO.getBonus();

				if (discount != null && bonus == null) {
					String carModelName = customerContractCarModelBonusEO.getCustomerContractConditionCarModel().getCarModel().getCarModelName();

					String validSinceValue = BCsCommonUtils.formatShortDate(
							customerContractPeriodEO.getValidSince(),
							aSessionUser.getCurrentTimeZone(),
							aSessionUser.getCurrentLocale());
					String validUntilValue = BCsCommonUtils.formatShortDate(
							customerContractPeriodEO.getValidUntil(),
							aSessionUser.getCurrentTimeZone(),
							aSessionUser.getCurrentLocale());

					throw localizableException(
							BCsLocalizator.getText(
									BCrgPSAFSBundle.CUSTOMERCONTRACT_FACADE_DISCOUNTEXISTSBUTBONUSNOT,
									carModelName,
									validSinceValue,
									validUntilValue),
							null,
							BCnMessageType.WARNING);
				}
			}
		}
	}

	/**
	 * Validates the customer contract
	 *
	 * @param aCustomerContractPeriodEO the customer contract period
	 * @param aCarCountModificationPermissionLevel the permission level
	 * @param aDiscountModificationPermissionLevel the permission level
	 */
	private void validateCustomerContractPeriod(
			BCcCustomerContractPeriodEO aCustomerContractPeriodEO,
			BCnPermissionLevel aCarCountModificationPermissionLevel,
			BCnPermissionLevel aDiscountModificationPermissionLevel) {

		if (!BCnPermissionLevel.ENABLED.equals(aCarCountModificationPermissionLevel)
				&& !BCnPermissionLevel.ENABLED.equals(aDiscountModificationPermissionLevel)) {
			return;
		}

		BCcCustomerContractEO customerContractEO = aCustomerContractPeriodEO.getCustomerContract();
		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = customerContractEO.getLastCustomerContractHistory();

		BCnCustomerContractState contractState = lastCustomerContractHistoryEO.getContractState();
		if (!BCnCustomerContractState.RELEASED.equals(contractState) && !BCnCustomerContractState.ACTIVE.equals(contractState)) {
			return;
		}

		BCcCustomerContractConditionEO customerContractConditionEO = aCustomerContractPeriodEO.getCustomerContractCondition();
		boolean carCountRequired = customerContractConditionEO.isCarCountRequired();

		boolean filledCarModelFound = false;

		Collection<BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusCollection = aCustomerContractPeriodEO.getCustomerContractCarModelBonusCollection();
		for (BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO : customerContractCarModelBonusCollection) {
			Integer carCount = customerContractCarModelBonusEO.getCarCount();
			BigDecimal discount = customerContractCarModelBonusEO.getDiscount();

			if ((carCount != null || !carCountRequired) && (discount != null)) {
				filledCarModelFound = true;
				break;
			}
		}

		if (!filledCarModelFound) {
			throw localizableException(
					BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMERCONTRACT_FACADE_EMPTYCUSTOMERCONTRACT),
					null,
					BCnMessageType.WARNING);
		}
	}

	/**
	 * Validates the customer contract car model bonus (extended validation)
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerContractCarModelBonusEO the customer contract car model bonus
	 * @param aNewCarCount new number of cars
	 * @param aNewDiscount new discount
	 * @param aNewBonus new bonus
	 * @param aDiscountModificationPermissionLevel the permission level
	 * @param aBonusModificationPermissionLevel the permission level
	 */
	private void validateCustomerContractCarModelBonus(
			BCiSessionUser aSessionUser,
			BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonusEO,
			Integer aNewCarCount,
			BigDecimal aNewDiscount,
			BigDecimal aNewBonus,
			BCnPermissionLevel aDiscountModificationPermissionLevel,
			BCnPermissionLevel aBonusModificationPermissionLevel) {

		if (!BCnPermissionLevel.ENABLED.equals(aDiscountModificationPermissionLevel)
				&& !BCnPermissionLevel.ENABLED.equals(aBonusModificationPermissionLevel)) {
			return;
		}

		BCcCustomerContractPeriodEO customerContractPeriodEO = aCustomerContractCarModelBonusEO.getCustomerContractPeriod();
		BCcCustomerContractEO customerContractEO = customerContractPeriodEO.getCustomerContract();
		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = customerContractEO.getLastCustomerContractHistory();
		BCnCustomerContractState contractState = lastCustomerContractHistoryEO.getContractState();

		if (!BCnCustomerContractState.RELEASED.equals(contractState) && !BCnCustomerContractState.ACTIVE.equals(contractState)
				&& !BCnCustomerContractState.EXPIRED.equals(contractState)) {
			return;
		}

		BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = aCustomerContractCarModelBonusEO.getCustomerContractConditionCarModel();
		String carModelName = customerContractConditionCarModelEO.getCarModel().getCarModelName();

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();

		BCcCustomerContractTypeEO customerContractTypeEO = lastCustomerContractHistoryEO.getContractType();
		String customerContractTypeCode = customerContractTypeEO.getCustomerContractTypeCode();
		if (BCsObjectUtils.objectsEqual(customerContractTypeCode, BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_SUPPLY_AGREEMENT_CODE)
				|| (BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_SUPPLY_AGREEMENT_TYPE_G_CODE.equals(customerContractTypeCode)
				&& currentUserRole.isDealerUserRole())) {

			/* Special checking of the "BK mit Lieferabkommen" */

			Set<BCnUserRole> managerUserRoleSet = customerSecurityResolver.resolveCustomerContractManagerUserRoleSet(
					customerContractEO.getCustomerContractId(),
					customerContractPeriodEO.getCustomerContractPeriodId(),
					null);
			if (managerUserRoleSet.contains(currentUserRole)) {
				return;
			}

			BCiCustomerContractBonusTypeTOResolver customerContractBonusTypeTOResolver = BCcCustomerContractBonusTypeTOResolver.getResolver(
					customerContractConditionCarModelEO);

			BCiCustomerContractConditionCarModelBonusData defaultCustomerContractConditionCarModelBonusData = customerContractBonusTypeTOResolver.resolveCustomerContractConditionCarModelBonus(
					customerContractConditionCarModelEO.getCustomerContractConditionCarModelId(),
					null,
					true);

			BigDecimal newDependentValue = customerContractBonusTypeTOResolver.resolveDependentValue(aNewCarCount, aNewDiscount);

			BCiCustomerContractConditionCarModelBonusData customerContractConditionCarModelBonusData = resolveCustomerContractConditionCarModelBonus(
					customerContractConditionCarModelEO,
					newDependentValue,
					false);

			if (!defaultCustomerContractConditionCarModelBonusData.isBonusFound()) {
				/* Default discount doesn't exist. The bonus can't be changed manually. */
				if (BCnPermissionLevel.ENABLED.equals(aBonusModificationPermissionLevel)
						&& !BCsCommonUtils.bigDecimalsEqual(aNewBonus, customerContractConditionCarModelBonusData.getBonus())) {
					throw localizableException(
							BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMERCONTRACT_FACADE_BONUSCANBECHANGEDMANUALLY, carModelName),
							null,
							BCnMessageType.WARNING);
				}
			}
			else {
				BCnCustomerContractBonusType customerContractBonusType = customerContractBonusTypeTOResolver.getCustomerContractBonusType();
				if (!BCnCustomerContractBonusType.DISCOUNT_DEPENDENT_BONUS.equals(customerContractBonusType)) {
					throw new IllegalStateException("This rule is valid only of discount dependent contract conditions!");
				}

				BigDecimal defaultDiscount = defaultCustomerContractConditionCarModelBonusData.getDependentValue();
				BigDecimal defaultBonus = defaultCustomerContractConditionCarModelBonusData.getBonus();
				BigDecimal discountDifference = BCsCommonUtils.subtractBigDecimals(aNewDiscount, defaultDiscount);

				if (BCnPermissionLevel.ENABLED.equals(aDiscountModificationPermissionLevel)) {

					BigDecimal maxDiscountDifference = currentUserRole.isDealerUserRole() ? BigDecimal.ZERO : new BigDecimal(4);

					if (discountDifference != null && discountDifference.compareTo(maxDiscountDifference) > 0) {

						BigDecimal maxDiscount = BCsCommonUtils.sumBigDecimals(defaultDiscount, maxDiscountDifference);
						BigDecimal maxBonus = BCsCommonUtils.sumBigDecimals(
								defaultBonus,
								maxDiscountDifference.divide(new BigDecimal(2), RoundingMode.HALF_UP));

						throw localizableException(BCsLocalizator.getText(
								BCrgPSAFSBundle.CUSTOMERCONTRACT_FACADE_DISCOUNTCANBECHANGEDMANUALLY,
								carModelName,
								maxDiscount,
								maxBonus), null, BCnMessageType.WARNING);
					}
				}

				if (BCnPermissionLevel.ENABLED.equals(aBonusModificationPermissionLevel)) {

					BigDecimal maxBonus = discountDifference == null || aNewBonus == null || discountDifference.compareTo(BigDecimal.ZERO) <= 0
							? customerContractConditionCarModelBonusData.getBonus()
							: BCsCommonUtils.sumBigDecimals(defaultBonus, discountDifference.divide(new BigDecimal(2), RoundingMode.HALF_UP));

					if (!BCsCommonUtils.bigDecimalsEqual(aNewBonus, customerContractConditionCarModelBonusData.getBonus()) && aNewBonus != null
							&& aNewBonus.compareTo(maxBonus) > 0) {

						throw localizableException(BCsLocalizator.getText(
								BCrgPSAFSBundle.CUSTOMERCONTRACT_FACADE_BONUSEXCEEDEDMAXIMALVALUE,
								carModelName,
								aNewDiscount,
								maxBonus), null, BCnMessageType.WARNING);
					}
				}
			}
		}
		else if (BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_SUPPLY_AGREEMENT_TYPE_G_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_SUPPLY_AGREEMENT_TYPE_G1_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_SUPPLY_AGREEMENT_TYPE_G2_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_SUPPLY_AGREEMENT_TYPE_G_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_CIT_BK_WITH_SUPPLY_AGREEMENT_TYPE_G_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_CIT_BK_WITH_SUPPLY_AGREEMENT_TYPE_G1_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_CIT_BK_WITH_SUPPLY_AGREEMENT_TYPE_G2_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_CIT_SPECIAL_CUSTOMER_GROUP_K_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_CIT_SUPPLY_AGREEMENT_TYPE_G_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_DS_SPECIAL_CUSTOMER_GROUP_K_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_DS_SUPPLY_AGREEMENT_TYPE_G_CODE.equals(customerContractTypeCode)) {

			Set<BCnUserRole> managerUserRoleSet = customerSecurityResolver.resolveCustomerContractManagerUserRoleSet(
					customerContractEO.getCustomerContractId(),
					customerContractPeriodEO.getCustomerContractPeriodId(),
					null);
			if (managerUserRoleSet.contains(currentUserRole)) {
				return;
			}

			BCiCustomerContractBonusTypeTOResolver customerContractBonusTypeTOResolver = BCcCustomerContractBonusTypeTOResolver.getResolver(
					customerContractConditionCarModelEO);

			if (!BCnCustomerContractBonusType.DISCOUNT_DEPENDENT_BONUS.equals(customerContractBonusTypeTOResolver.getCustomerContractBonusType())) {
				throw new IllegalStateException("This rule is valid only of discount dependent contract conditions!");
			}

			if (BCnPermissionLevel.ENABLED.equals(aBonusModificationPermissionLevel)) {

				BigDecimal newDependentValue = customerContractBonusTypeTOResolver.resolveDependentValue(aNewCarCount, aNewDiscount);
				BCiCustomerContractConditionCarModelBonusData customerContractConditionCarModelBonusData = resolveCustomerContractConditionCarModelBonus(
						customerContractConditionCarModelEO,
						newDependentValue,
						false);
				BigDecimal bonus = customerContractConditionCarModelBonusData.getBonus();

				if (!BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_CIT_SPECIAL_CUSTOMER_GROUP_K_CODE.equals(customerContractTypeCode)
						&& !BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_DS_SPECIAL_CUSTOMER_GROUP_K_CODE.equals(customerContractTypeCode)
						&& !BCsCommonUtils.bigDecimalsEqual(aNewBonus, bonus)) {
					throw localizableException(
							BCsLocalizator.getText(
									BCrgPSAFSBundle.CUSTOMERCONTRACT_FACADE_BONUSHASTOBEDEFAULT,
									carModelName),
							null,
							BCnMessageType.WARNING);
				}

				if (aNewDiscount != null && aNewBonus == null) {
					throw localizableException(
							BCsLocalizator.getText(
									BCrgPSAFSBundle.CUSTOMERCONTRACT_FACADE_BONUSCANTBENULL,
									carModelName),
							null,
							BCnMessageType.WARNING);
				}
			}
		}

	}

	/**
	 * Validates a field value
	 *
	 * @param aNewValue New value
	 * @param aOldValue Old value
	 * @param aRequired Indicates whether the field is mandatory
	 * @param aFieldModificationPermissionLevel Permission level
	 * @param aFieldName Name of the field
	 */
	private <T> void validateCustomerContractFieldValue(
			T aNewValue,
			T aOldValue,
			boolean aRequired,
			BCnPermissionLevel aFieldModificationPermissionLevel,
			String aFieldName) {

		if ((aNewValue == null) && (aRequired)) {
			throw new BCxInvalidDataException("The \"" + aFieldName + "\" is mandatory field!");
		}

		if (!BCnPermissionLevel.ENABLED.equals(aFieldModificationPermissionLevel)) {
			if (!BCsObjectUtils.objectsEqual(aNewValue, aOldValue)) {
				/* Special cases for comparison BigDecimals and Strings */
				if ((aNewValue instanceof BigDecimal) && (aOldValue instanceof BigDecimal)) {
					BigDecimal newBigDecimalValue = (BigDecimal) aNewValue;
					BigDecimal oldBigDecimalValue = (BigDecimal) aOldValue;

					if (newBigDecimalValue.compareTo(oldBigDecimalValue) == 0) {
						return;
					}
				}
				else if (((aNewValue instanceof String) || (aNewValue == null)) && ((aOldValue instanceof String) || (aOldValue == null))) {
					String newStringValue = (String) aNewValue;
					String oldStringValue = (String) aOldValue;

					if (StringUtils.isEmpty(newStringValue) && StringUtils.isEmpty(oldStringValue)) {
						return;
					}
				}

				throw new BCxInvalidDataException("The \"" + aFieldName + "\" can't be modified!");
			}
		}
	}

	@Override
	public List<BCcCustomerContractTypeEO> resolveAvailableCustomerContractTypeList(
			BCiSessionUser aSessionUser,
			BCcDealerEO aDealerEO,
			Date aCustomerContractValidSince) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();

		Boolean mandantCustomer;
		Boolean nonMandantCustomer;

		if (aDealerEO.isMandantDealer()) {
			mandantCustomer = true;
			nonMandantCustomer = null;
		}
		else {
			mandantCustomer = null;
			nonMandantCustomer = true;
		}

		List<BCcCustomerContractTypeEO> customerContractTypeList = customerDAO.getCustomerContractTypeList(
				aSessionUser.getCurrentMandantId(),
				currentUserRole,
				aCustomerContractValidSince,
				true,
				mandantCustomer,
				nonMandantCustomer
		);

		return customerContractTypeList;
	}

	@Override
	public List<BCnCustomerContractState> resolveAvailableCustomerContractStateList(
			BCiSessionUser aSessionUser,
			BCcDealerEO aDealerEO,
			BCcCustomerEO aCustomerEO,
			BCcCustomerContractEO aCustomerContractEO,
			Date aValidSince,
			Date aValidUntil,
			BCcCustomerContractTypeEO aCustomerContractTypeEO,
			boolean aAdvertisingSubsidySupported) {

		BCnCustomerContractState customerContractState;
		boolean overlappingCustomerContractExists;
		boolean carBonusApplicationExists;

		if (aCustomerContractEO != null) {
			BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = aCustomerContractEO.getLastCustomerContractHistory();
			customerContractState = lastCustomerContractHistoryEO == null ? BCnCustomerContractState.CREATING
					: lastCustomerContractHistoryEO.getContractState();

			if (BCnCustomerContractState.REFUSED.equals(customerContractState)
					|| BCnCustomerContractState.CANCELED.equals(customerContractState)) {

				/*
				 * The analysis of the overlapping customer contracts is necessary only for the states refused
				 * and canceled
				 */
				List<BCcCustomerContractEO> overlappedCustomerContractList = resolveOverlappedCustomerContractList(
						aCustomerContractEO.getCustomer(),
						aCustomerContractEO,
						aValidSince,
						aValidUntil);
				overlappingCustomerContractExists = !overlappedCustomerContractList.isEmpty();
			}
			else {
				overlappingCustomerContractExists = false;
			}

			if (BCnCustomerContractState.ACTIVE.equals(customerContractState)) {
				BCiDaoManager daoManager = getDaoManager();
				BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

				carBonusApplicationExists = customerDAO.resolveCustomerContractCarBonusApplicationExists(aCustomerContractEO.getCustomerContractId());
			}
			else {
				carBonusApplicationExists = false;
			}

		}
		else {
			customerContractState = BCnCustomerContractState.CREATING;
			overlappingCustomerContractExists = false;
			carBonusApplicationExists = false;
		}

		return customerContractStateResolver.resolveAvailableCustomerContractStateList(
				aSessionUser,
				aDealerEO,
				aCustomerContractEO,
				aCustomerContractTypeEO,
				customerContractState,
				overlappingCustomerContractExists,
				carBonusApplicationExists,
				aAdvertisingSubsidySupported,
				aValidSince,
				aValidUntil);
	}

	@Override
	public BCcCustomerContractUserRoles resolveAvailableResponsibleUserRoles(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCcCustomerContractEO aCustomerContractEO,
			BCcCustomerContractTypeEO aCustomerContractTypeEO,
			BCnCustomerContractState aCustomerContractState) {

		return customerContractUserRoleResolver.resolveAvailableCustomerContractUserRoles(
				aSessionUser,
				aCustomerEO.getDealer(),
				aCustomerContractEO,
				aCustomerEO.getFinalKamSalesArea(),
				aCustomerEO.getCustomerCareType(),
				aCustomerContractTypeEO,
				aCustomerContractState);
	}

	@Override
	public BCcCustomerContractUserRoles resolveAvailableResponsibleUserRoles(
			BCiSessionUser aSessionUser,
			BCcDealerEO aDealerEO,
			BCcCustomerContractEO aCustomerContractEO,
			BCcSalesAreaEO aCustomerKamSalesAreaEO,
			BCnCustomerCareType aCustomerCareType,
			BCcCustomerContractTypeEO aCustomerContractTypeEO,
			BCnCustomerContractState aCustomerContractState) {

		return customerContractUserRoleResolver.resolveAvailableCustomerContractUserRoles(
				aSessionUser,
				aDealerEO,
				aCustomerContractEO,
				aCustomerKamSalesAreaEO,
				aCustomerCareType,
				aCustomerContractTypeEO,
				aCustomerContractState);
	}

	/**
	 * Resolves list of available customer contract extension types
	 *
	 * @param aCustomerContractExtensionType The current customer contract extension type
	 * @return list of available customer contract extension types
	 */
	private List<BCnCustomerContractExtensionType> resolveAvailableCustomerContractExtensionTypeList(
			BCnCustomerContractExtensionType aCustomerContractExtensionType) {
		if (BCnCustomerContractExtensionType.PENDING.equals(aCustomerContractExtensionType)
				|| BCnCustomerContractExtensionType.NOT_REQUIRED.equals(aCustomerContractExtensionType)) {
			return Arrays.asList(BCnCustomerContractExtensionType.PENDING, BCnCustomerContractExtensionType.NOT_REQUIRED);
		}
		else {
			return Collections.emptyList();
		}
	}

	/**
	 * Resolves the maximal customer contract duration in days
	 *
	 * @param aCustomerContractEO the customer contract EO
	 * @return the maximal customer contract duration in days
	 */
	private Integer resolveMaximalCustomerContractDurationInDays(BCcCustomerContractEO aCustomerContractEO) {

		Date createDate;
		if (aCustomerContractEO == null) {
			createDate = null;
		}
		else {
			createDate = aCustomerContractEO.getCreateDate();
		}

		Date newDate;
		try {
			newDate = BCsDateTimeUtils.parseDateStringInDefaultFormat("2015-01-21");
		}
		catch (ParseException ex) {
			throw new BCxFatalException(ex);
		}

		if ((createDate == null) || (createDate.after(newDate))) {
			return 365 * 2;
		}
		else {
			return null;
		}
	}

	/**
	 * Resolves whether the new business customer number is required or not
	 *
	 * @param aCustomerEO Customer EO
	 * @param aCustomerContractState Customer contract state
	 * @return <code>true</code> if the business customer number is required; <code>false</code>
	 * 		otherwise
	 */
	private boolean resolveBusinessCustomerNumberRequired(
			BCcCustomerEO aCustomerEO,
			BCnCustomerContractState aCustomerContractState) {

		if (aCustomerEO != null && aCustomerEO.getBusinessCustomerNumber() != null) {
			return false;
		}

		return (BCnCustomerContractState.BACK_OFFICE_PROCESSING.equals(aCustomerContractState))
				|| (BCnCustomerContractState.SENT_TO_KAM.equals(aCustomerContractState))
				|| (BCnCustomerContractState.SENT_TO_CUSTOMER.equals(aCustomerContractState))
				|| (BCnCustomerContractState.RELEASED.equals(aCustomerContractState))
				|| (BCnCustomerContractState.ACTIVE.equals(aCustomerContractState));
	}

	/**
	 * Resolves the minimal end date for customer contract
	 *
	 * @param aSessionUser The session user
	 * @param aCustomerContractEO Customer contract period
	 * @return the minimal start date for new customer contract period
	 */
	private Date resolveCustomerContractMinimalEndDate(BCiSessionUser aSessionUser, BCcCustomerContractEO aCustomerContractEO) {
		if (aCustomerContractEO == null) {
			return null;
		}

		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = aCustomerContractEO.getLastCustomerContractHistory();
		BCnCustomerContractState contractState = lastCustomerContractHistoryEO.getContractState();

		if (!BCnCustomerContractState.ACTIVE.equals(contractState) && !BCnCustomerContractState.EXPIRED.equals(contractState)) {
			return null;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		Date maximalSalesContractDate = customerDAO.resolveMaximalCarBonusApplicationSalesContractDate(
				aCustomerContractEO.getCustomerContractId(),
				null,
				null,
				null);
		Date minimalEndDate = BCsDateTimeUtils.resolveEndOfDay(maximalSalesContractDate != null ? maximalSalesContractDate
				: aCustomerContractEO.getValidSince(), aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		return minimalEndDate;
	}

	/**
	 * Resolves the minimal start date for new customer contract period
	 *
	 * @param aSessionUser The session user
	 * @param aCustomerContractPeriodEO the customer contract period
	 * @param aRecommended Indicates whether a recommended minimal date is returned or not
	 * @return the minimal start date for new customer contract period
	 */
	private Date resolveNewCustomerContractPeriodMinimalStartDate(
			BCiSessionUser aSessionUser,
			BCcCustomerContractPeriodEO aCustomerContractPeriodEO,
			boolean aRecommended) {
		if (aCustomerContractPeriodEO == null) {
			return null;
		}

		Date validSince = aCustomerContractPeriodEO.getValidSince();
		Date minimalStartDate = BCsDateTimeUtils.addToField(
				validSince,
				Calendar.DATE,
				1,
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		minimalStartDate = BCsDateTimeUtils.resolveStartOfDay(
				minimalStartDate,
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		if (aRecommended) {

			Date maximalSalesContractDate = resolveLastCarBonusApplicationSalesContractDate(aCustomerContractPeriodEO);
			if ((maximalSalesContractDate != null) && (maximalSalesContractDate.after(minimalStartDate))) {
				minimalStartDate = BCsDateTimeUtils.resolveEndOfDay(
						maximalSalesContractDate,
						aSessionUser.getCurrentTimeZone(),
						aSessionUser.getCurrentLocale());

				if (minimalStartDate.equals(aCustomerContractPeriodEO.getValidUntil())) {
					minimalStartDate = BCsDateTimeUtils.resolveStartOfDay(
							aCustomerContractPeriodEO.getValidUntil(),
							aSessionUser.getCurrentTimeZone(),
							aSessionUser.getCurrentLocale());
				}
				else {
					minimalStartDate = BCsDateTimeUtils.add(minimalStartDate, 1);
				}
			}
		}

		return minimalStartDate;
	}

	/**
	 * Resolves whether the car count value is required
	 *
	 * @param aCustomerContractConditionEO The customer contract condition
	 * @return <code>true</code> if the car count value is required; <code>false</code> otherwise
	 */
	private boolean resolveIsCarCountRequired(BCcCustomerContractConditionEO aCustomerContractConditionEO) {

		if (aCustomerContractConditionEO == null) {
			return false;
		}

		return aCustomerContractConditionEO.isCarCountRequired();
	}

	/**
	 * Resolves the last car bonus application sales contract date
	 *
	 * @param aCustomerContractPeriodEO the customer contract period
	 * @return the last car bonus application sales contract date
	 */
	private Date resolveLastCarBonusApplicationSalesContractDate(
			BCcCustomerContractPeriodEO aCustomerContractPeriodEO) {

		if (aCustomerContractPeriodEO == null) {
			return null;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		Date maximalSalesContractDate = customerDAO.resolveMaximalCarBonusApplicationSalesContractDate(
				null,
				aCustomerContractPeriodEO.getCustomerContractPeriodId(),
				aCustomerContractPeriodEO.getValidSince(),
				aCustomerContractPeriodEO.getValidUntil());

		return maximalSalesContractDate;
	}

	/**
	 * Resolves the set of customer contract car model bonuses which are connected to at least one
	 * application
	 *
	 * @param aCustomerContractPeriodEO Customer contract period EO
	 * @return the set of customer contract car model bonuses
	 */
	private Set<BCcCustomerContractCarModelBonusEO> resolveCustomerContractCarModelBonusSetWithCarBonusApplication(
			BCcCustomerContractPeriodEO aCustomerContractPeriodEO) {

		if (aCustomerContractPeriodEO == null) {
			return Collections.emptySet();
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusList = customerDAO.resolveCustomerContractCarModelBonusList(
				aCustomerContractPeriodEO.getCustomerContractPeriodId(),
				true);

		return new HashSet<>(customerContractCarModelBonusList);
	}

	/**
	 * Resolves the list of overlapped customer contracts
	 *
	 * @param aCustomerEO Customer EO (required)
	 * @param aCustomerContractEO Customer contract EO (can be null)
	 * @param aValidSince Valid since
	 * @param aValidUntil Valid until
	 * @return the list of overlapped customer contracts
	 */
	private List<BCcCustomerContractEO> resolveOverlappedCustomerContractList(
			BCcCustomerEO aCustomerEO,
			BCcCustomerContractEO aCustomerContractEO,
			Date aValidSince,
			Date aValidUntil) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<BCcCustomerContractEO> overlappedCustomerContractList = customerDAO.resolveCustomerContractList(
				null,
				aCustomerEO.getCustomerId(),
				aValidSince,
				aValidUntil,
				BCnCustomerContractState.APPLIED,
				BCnCustomerContractState.RECOMMENDED,
				BCnCustomerContractState.BACK_OFFICE_PROCESSING,
				BCnCustomerContractState.SENT_TO_KAM,
				BCnCustomerContractState.SENT_TO_CUSTOMER,
				BCnCustomerContractState.RELEASED,
				BCnCustomerContractState.ACTIVE,
				BCnCustomerContractState.EXPIRED);

		if ((aCustomerContractEO != null) && (overlappedCustomerContractList.size() == 1)) {
			BCcCustomerContractEO overlappedCustomerContractEO = overlappedCustomerContractList.get(0);
			if (BCsObjectUtils.objectsEqual(aCustomerContractEO, overlappedCustomerContractEO)) {
				overlappedCustomerContractList.clear();
			}
		}

		return overlappedCustomerContractList;
	}

	/**
	 * Resolves customer contract condition for given customer contract type
	 *
	 * @param aCustomerContractTypeEO Customer contract type
	 * @param aCustomerContractValidSince Customer contract "valid since" date
	 * @return the customer contract condition or <code>null</code>
	 */
	private BCcCustomerContractConditionEO resolveCustomerContractCondition(
			BCcCustomerContractTypeEO aCustomerContractTypeEO,
			Date aCustomerContractValidSince) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerContractConditionEO customerContractConditionEO = customerDAO.findCustomerContractCondition(
				aCustomerContractTypeEO.getCustomerContractTypeId(),
				aCustomerContractValidSince);

		return customerContractConditionEO;
	}

	/**
	 * Resolves the list of valid customer contract conditions for a contract
	 *
	 * @param aCustomerContractTypeEO Customer contract type
	 * @param aCustomerContractValidSince Customer contract valid since date
	 * @param aCustomerContractValidUntil Customer contract valid until date
	 * @return the list of valid customer contract conditions
	 */
	private List<BCcCustomerContractConditionEO> resolveCustomerContractConditionList(
			BCcCustomerContractTypeEO aCustomerContractTypeEO,
			Date aCustomerContractValidSince,
			Date aCustomerContractValidUntil) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcCustomerContractConditionEO> customerContractConditionList = customerDAO.resolveCustomerContractConditionList(
				aCustomerContractTypeEO.getCustomerContractTypeId(),
				aCustomerContractValidSince,
				aCustomerContractValidUntil,
				null,
				null);

		return customerContractConditionList;
	}

	/**
	 * Resolves the car models from the previous customer contract conditions
	 *
	 * @param aCustomerContractConditionList The list of customer contract conditions
	 * @return the list of car models
	 */
	private List<BCcCarModelEO> resolveOldCarModelListFromPreviousConditions(
			List<BCcCustomerContractConditionEO> aCustomerContractConditionList) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		Set<BCcCarModelEO> carModelSet = new HashSet<>();

		BCcCustomerContractConditionEO lastCustomerContractConditionEO = aCustomerContractConditionList.get(
				aCustomerContractConditionList.size() - 1);

		for (BCcCustomerContractConditionEO customerContractConditionEO : aCustomerContractConditionList) {
			boolean isLastCustomerContractCondition = BCsObjectUtils.objectsEqual(lastCustomerContractConditionEO, customerContractConditionEO);

			List<BCcCustomerContractConditionCarModelEO> customerContractConditionCarModelList = customerDAO.resolveCustomerContractConditionCarModelList(
					customerContractConditionEO.getCustomerContractConditionId(),
					null);
			for (BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO : customerContractConditionCarModelList) {

				if (customerContractConditionCarModelEO.isActive()) {
					BCcCarModelEO carModelEO = customerContractConditionCarModelEO.getCarModel();

					if (isLastCustomerContractCondition) {
						carModelSet.remove(carModelEO);
					}
					else {
						carModelSet.add(carModelEO);
					}
				}
			}
		}

		return new ArrayList<>(carModelSet);
	}

	private boolean resolvePossibleToAssumeCustomerContractCondition(
			BCcCustomerEO aCustomerEO,
			BCcCustomerContractEO aCustomerContractEO,
			BCcCustomerContractTypeEO aCustomerContractTypeEO) {

		if (aCustomerEO == null) {
			return false;
		}

		if (aCustomerContractEO != null) {
			return false;
		}

		String customerContractTypeCode = aCustomerContractTypeEO.getCustomerContractTypeCode();

		return BCsObjectUtils.objectsEqual(
				customerContractTypeCode,
				BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_GENERAL_AGREEMENT_CODE)
				|| BCsObjectUtils.objectsEqual(
				customerContractTypeCode,
				BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_GENERAL_AGREEMENT_TYPE_2_CODE)
				|| BCsObjectUtils.objectsEqual(
				customerContractTypeCode,
				BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_GENERAL_AGREEMENT_TYPE_3_CODE)
				|| BCsObjectUtils.objectsEqual(
				customerContractTypeCode,
				BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_GENERAL_AGREEMENT_TYPE_OTHER_CODE)
				|| BCsObjectUtils.objectsEqual(
				customerContractTypeCode,
				BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_BK_TYPE_OTHER_CODE)
				|| BCsObjectUtils.objectsEqual(customerContractTypeCode, BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_EU_CONTRACT_CODE)
				|| BCsObjectUtils.objectsEqual(customerContractTypeCode, BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_EU_CONTRACT_TYPE_2_CODE);

	}

	private BCiCustomerContractBonusOTO resolveAssumedCustomerCarModelBonus(
			BCcDataId aCustomerId,
			BCcDataId aCustomerContractTypeId,
			Date aCustomerContractValidSince,
			BCiCustomerContractBonusOTO aCustomerContractBonusOTO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		Date previousContractConditionDate = BCsDateTimeUtils.add(aCustomerContractValidSince, -1);

		BCcCustomerContractPeriodEO previousCustomerContractPeriodEO = customerDAO.findCustomerContractPeriod(
				aCustomerId,
				aCustomerContractTypeId,
				previousContractConditionDate,
				new BCnCustomerContractState[] {
						BCnCustomerContractState.ACTIVE, BCnCustomerContractState.EXPIRED
				});

		if (previousCustomerContractPeriodEO == null) {
			return null;
		}

		List<BCiCustomerContractCarModelBonusOTO> originalCarModelBonusList = aCustomerContractBonusOTO.getCarModelBonusList();

		if (originalCarModelBonusList == null) {
			return aCustomerContractBonusOTO;
		}

		Collection<BCcCustomerContractCarModelBonusEO> previousCustomerContractCarModelBonusEOCollection = previousCustomerContractPeriodEO.getCustomerContractCarModelBonusCollection();

		Map<BCcDataId, BCcCustomerContractCarModelBonusEO> previousCustomerContractCarModelBonusMap = new HashMap<>(
				previousCustomerContractCarModelBonusEOCollection.size());

		for (BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO : previousCustomerContractCarModelBonusEOCollection) {
			BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = customerContractCarModelBonusEO.getCustomerContractConditionCarModel();
			BCcCarModelEO carModelEO = customerContractConditionCarModelEO.getCarModel();
			previousCustomerContractCarModelBonusMap.put(carModelEO.getCarModelId(), customerContractCarModelBonusEO);
		}

		List<BCiCustomerContractCarModelBonusOTO> assumedCustomerCarModelBonusList = new ArrayList<>(
				originalCarModelBonusList.size());

		for (BCiCustomerContractCarModelBonusOTO originalCustomerContractCarModelBonusOTO : originalCarModelBonusList) {
			BCigdCustomerContractCarModelBonusOTO copyCustomerContractCarModelBonusOTO = BCsBeanUtils.copyObjectProperties(
					BCcgdCustomerContractCarModelBonusOTO.class,
					originalCustomerContractCarModelBonusOTO);

			Integer carCount;
			BigDecimal discount;
			BigDecimal bonus;
			String carModelComment;
			String bonusComment;

			BCcDataId originalCarModelId = originalCustomerContractCarModelBonusOTO.getCarModelId();

			BCcCustomerContractCarModelBonusEO previousCustomerContractCarModelBonusEO = previousCustomerContractCarModelBonusMap.remove(
					originalCarModelId);

			if (previousCustomerContractCarModelBonusEO != null) {
				carCount = previousCustomerContractCarModelBonusEO.getCarCount();
				discount = previousCustomerContractCarModelBonusEO.getDiscount();
				bonus = previousCustomerContractCarModelBonusEO.getBonus();
				carModelComment = previousCustomerContractCarModelBonusEO.getCarModelComment();
				bonusComment = previousCustomerContractCarModelBonusEO.getBonusComment();
			}
			else {
				carCount = null;
				discount = null;
				bonus = null;
				carModelComment = null;
				bonusComment = null;
			}
			BCiCustomerContractCarModelBonusOTO assumedCustomerContractCarModelBonusOTO = this.customerContractTOHelper.fillAssumedCustomerContractCarModelBonusOTO(
					copyCustomerContractCarModelBonusOTO,
					carCount,
					discount,
					bonus,
					carModelComment,
					bonusComment);
			assumedCustomerCarModelBonusList.add(assumedCustomerContractCarModelBonusOTO);
		}

		BCiCustomerContractBonusOTO assumedCustomerContractBonusOTO = this.customerContractTOHelper.fillAssumedCustomerContractBonusOTO(
				aCustomerContractBonusOTO,
				assumedCustomerCarModelBonusList);

		return assumedCustomerContractBonusOTO;

	}

	@Override
	public BCiCustomerContractConditionCarModelBonusData resolveCustomerContractConditionCarModelBonus(
			BCcCustomerContractConditionCarModelEO aCustomerContractConditionCarModelEO,
			BigDecimal aDependentValue,
			boolean aOnlyDefault) {

		BCiCustomerContractBonusTypeTOResolver customerContractBonusTypeTOResolver = BCcCustomerContractBonusTypeTOResolver.getResolver(
				aCustomerContractConditionCarModelEO);
		BCiCustomerContractConditionCarModelBonusData customerContractConditionCarModelBonusData = customerContractBonusTypeTOResolver.resolveCustomerContractConditionCarModelBonus(
				aCustomerContractConditionCarModelEO.getCustomerContractConditionCarModelId(),
				aDependentValue,
				aOnlyDefault);
		return customerContractConditionCarModelBonusData;
	}

	@Override
	@Transactional(readOnly = true)
	public BCiCustomerContractReportDataOTO resolveCustomerContractReportData(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCnCustomerContractReportType aCustomerContractReportType) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerContractEO customerContractEO = customerDAO.getCustomerContract(aCustomerContractId, LockMode.NONE);
		BCcCustomerContractPeriodEO customerContractPeriodEO = customerContractEO.getLastCustomerContractPeriod();

		return resolveCustomerContractReportData(aSessionUser, customerContractEO, customerContractPeriodEO, aCustomerContractReportType);
	}

	@Override
	@Transactional(readOnly = true)
	public BCiCustomerContractReportDataOTO resolveCustomerContractBonusReportData(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCnCustomerContractReportType aCustomerContractReportType) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerContractEO customerContractEO = customerDAO.getCustomerContract(aCustomerContractId, LockMode.NONE);

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcCustomerContractPeriodEO customerContractPeriodEO = customerContractEO.getCustomerContractPeriodCollection().stream()
				.filter(aCustomerContractPeriodEO -> aCustomerContractPeriodEO.getValidSince().compareTo(currentDate) <= 0
						&& aCustomerContractPeriodEO.getValidUntil().compareTo(currentDate) >= 0)
				.findFirst()
				.orElse(customerContractEO.getLastCustomerContractPeriod());

		return resolveCustomerContractReportData(aSessionUser, customerContractEO, customerContractPeriodEO, aCustomerContractReportType);
	}

	private BCiCustomerContractReportDataOTO resolveCustomerContractReportData(
			BCiSessionUser aSessionUser,
			BCcCustomerContractEO aCustomerContractEO,
			BCcCustomerContractPeriodEO aCustomerContractPeriodEO,
			BCnCustomerContractReportType aCustomerContractReportType) {

		BCcCustomerContractConditionEO customerContractConditionEO = aCustomerContractPeriodEO.getCustomerContractCondition();

		Collection<BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusCollection = aCustomerContractPeriodEO.getCustomerContractCarModelBonusCollection();

		Map<BCcCustomerContractConditionCarModelEO, BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusMap = new HashMap<>(
				customerContractCarModelBonusCollection.size());
		for (BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO : customerContractCarModelBonusCollection) {
			BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = customerContractCarModelBonusEO.getCustomerContractConditionCarModel();
			customerContractCarModelBonusMap.put(customerContractConditionCarModelEO, customerContractCarModelBonusEO);
		}

		Map<BCcCustomerContractConditionCarModelEO, BCcCustomerContractConditionCarModelBonusEO> customerContractConditionCarModelBonusMap = Collections.emptyMap();

		List<BCiCustomerContractCarModelBonusReportDataOTO> carModelBonusList = resolveCustomerContractCarModelBonusList(
				BCiCustomerContractCarModelBonusReportDataOTO.class,
				aSessionUser,
				aCustomerContractEO,
				customerContractConditionEO,
				customerContractCarModelBonusMap,
				customerContractConditionCarModelBonusMap,
				null,
				null,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				true);

		List<String> carModelCommentList = resolveCarModelCommentList(carModelBonusList);

		List<BCiCustomerContractSpecialBonusOTO> customerContractSpecialBonusList = resolveCustomerContractSpecialBonusList(
				aCustomerContractPeriodEO,
				customerContractConditionEO,
				null,
				null);

		BCiCustomerContractReportDataOTO customerContractReportDataOTO = customerContractTOHelper.fillCustomerContractReportDataOTO(
				new BCcgdCustomerContractReportDataOTO(),
				aCustomerContractEO,
				aSessionUser.getUserDisplayName(),
				carModelBonusList,
				carModelCommentList,
				customerContractSpecialBonusList,
				aCustomerContractReportType);

		return customerContractReportDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	public BCiCustomerContractAppendix1ReportDataOTO resolveCustomerContractAppendix1ReportData(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerContractEO customerContractEO = customerDAO.getCustomerContract(aCustomerContractId, LockMode.NONE);
		BCcCustomerContractPeriodEO customerContractPeriodEO = customerContractEO.getLastCustomerContractPeriod();
		BCcCustomerContractConditionEO customerContractConditionEO = customerContractPeriodEO.getCustomerContractCondition();
		BCcCustomerEO customerEO = customerContractEO.getCustomer();

		BCcCustomerPersonEO mainCustomerPersonEO = customerDAO.findMainCustomerPerson(customerEO.getCustomerId());
		BCcUserEO salesAreaResponsibleKamUserEO = customerTOResolver.findSalesAreaResponsibleKamUser(customerEO);

		Collection<BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusCollection = customerContractPeriodEO.getCustomerContractCarModelBonusCollection();

		Map<BCcCustomerContractConditionCarModelEO, BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusMap = new HashMap<>(
				customerContractCarModelBonusCollection.size());
		for (BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO : customerContractCarModelBonusCollection) {
			BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = customerContractCarModelBonusEO.getCustomerContractConditionCarModel();
			customerContractCarModelBonusMap.put(customerContractConditionCarModelEO, customerContractCarModelBonusEO);
		}

		Map<BCcCustomerContractConditionCarModelEO, BCcCustomerContractConditionCarModelBonusEO> customerContractConditionCarModelBonusMap = Collections.emptyMap();

		List<BCiCustomerContractCarModelBonusReportDataOTO> carModelBonusList = resolveCustomerContractCarModelBonusList(
				BCiCustomerContractCarModelBonusReportDataOTO.class,
				aSessionUser,
				customerContractEO,
				customerContractConditionEO,
				customerContractCarModelBonusMap,
				customerContractConditionCarModelBonusMap,
				null,
				null,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				true);

		BCcCustomerVehicleSegmentData customerVehicleSegmentData = customerTOResolver.resolveCustomerVehicleSegmentData(
				aSessionUser,
				customerEO);

		List<String> carModelCommentList = resolveCarModelCommentList(carModelBonusList);

		BCiCustomerContractAppendix1ReportDataOTO customerContractReportDataOTO = customerContractTOHelper.fillCustomerContractAppendix1ReportDataOTO(
				new BCcgdCustomerContractAppendix1ReportDataOTO(),
				customerContractEO,
				mainCustomerPersonEO,
				salesAreaResponsibleKamUserEO,
				customerVehicleSegmentData.getVehicleSegmentList(),
				customerVehicleSegmentData.getTotalVehicleCount(),
				carModelBonusList,
				carModelCommentList);

		return customerContractReportDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	public BCiCustomerContractAppendixBReportDataOTO resolveCustomerContractAppendixBReportData(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerContractEO customerContractEO = customerDAO.getCustomerContract(aCustomerContractId, LockMode.NONE);
		BCcCustomerContractPeriodEO customerContractPeriodEO = customerContractEO.getLastCustomerContractPeriod();

		List<BCcCustomerContractAdvertisingSubsidyEO> customerContractAdvertisingSubsidyCollection = customerContractEO.getCustomerContractAdvertisingSubsidyCollection();
		List<BCiCustomerContractAdvertisingSubsidyReportDataOTO> advertisingSubsidyList = new ArrayList<>(
				customerContractAdvertisingSubsidyCollection.size());

		Collection<BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusCollection = customerContractPeriodEO.getCustomerContractCarModelBonusCollection();

		for (BCcCustomerContractAdvertisingSubsidyEO customerContractAdvertisingSubsidyEO : customerContractAdvertisingSubsidyCollection) {
			List<BCiCustomerContractCarModelAdvertisingSubsidyReportDataOTO> carModelList = new ArrayList<>();

			boolean sameAdvertisingSubsidy = true;

			for (BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO : customerContractCarModelBonusCollection) {
				BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = customerContractCarModelBonusEO.getCustomerContractConditionCarModel();

				if (customerContractCarModelBonusEO.getDiscount() == null) {
					continue;
				}

				BigDecimal advertisingSubsidy = null;
				Collection<BCcCustomerContractCarModelBonusAdvertisingSubsidyEO> customerContractCarModelBonusAdvertisingSubsidyCollection = customerContractCarModelBonusEO.getCustomerContractCarModelBonusAdvertisingSubsidyCollection();
				for (BCcCustomerContractCarModelBonusAdvertisingSubsidyEO customerContractCarModelBonusAdvertisingSubsidyEO : customerContractCarModelBonusAdvertisingSubsidyCollection) {
					if (BCsObjectUtils.objectsEqual(
							customerContractCarModelBonusAdvertisingSubsidyEO.getCustomerContractAdvertisingSubsidy(),
							customerContractAdvertisingSubsidyEO)) {
						advertisingSubsidy = customerContractCarModelBonusAdvertisingSubsidyEO.getAdvertisingSubsidy();
						break;
					}
				}

				if (advertisingSubsidy == null) {
					throw new IllegalStateException("Invalid advertising subsidy [NULL]!");
				}

				if (!BCsCommonUtils.bigDecimalsEqual(advertisingSubsidy, customerContractAdvertisingSubsidyEO.getAdvertisingSubsidy())) {
					sameAdvertisingSubsidy = false;
				}

				BCcCarModelEO carModelEO = customerContractConditionCarModelEO.getCarModel();

				BCigdCustomerContractCarModelAdvertisingSubsidyReportDataOTO customerContractCarModelAdvertisingSubsidyReportDataOTO = customerContractTOHelper.fillCustomerContractCarModelAdvertisingSubsidyReportDataOTO(
						new BCcgdCustomerContractCarModelAdvertisingSubsidyReportDataOTO(),
						carModelEO.getCarModelName(),
						advertisingSubsidy);
				carModelList.add(customerContractCarModelAdvertisingSubsidyReportDataOTO);
			}

			if (sameAdvertisingSubsidy) {
				carModelList.clear();

				BCigdCustomerContractCarModelAdvertisingSubsidyReportDataOTO customerContractCarModelAdvertisingSubsidyReportDataOTO = customerContractTOHelper.fillCustomerContractCarModelAdvertisingSubsidyReportDataOTO(
						new BCcgdCustomerContractCarModelAdvertisingSubsidyReportDataOTO(),
						BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMERCONTRACT_FACADE_SAMEADVERTISINGSUBSIDYFORALLCARMODE),
						customerContractAdvertisingSubsidyEO.getAdvertisingSubsidy());
				carModelList.add(customerContractCarModelAdvertisingSubsidyReportDataOTO);
			}

			BCiCustomerContractAdvertisingSubsidyReportDataOTO customerContractAdvertisingSubsidyReportDataOTO = customerContractTOHelper.fillCustomerContractAdvertisingSubsidyReportDataOTO(
					new BCcgdCustomerContractAdvertisingSubsidyReportDataOTO(),
					customerContractAdvertisingSubsidyEO,
					carModelList);
			advertisingSubsidyList.add(customerContractAdvertisingSubsidyReportDataOTO);
		}

		BCiCustomerContractAppendixBReportDataOTO customerContractAppendixBReportDataOTO = customerContractTOHelper.fillCustomerContractAppendixBReportDataOTO(
				new BCcgdCustomerContractAppendixBReportDataOTO(),
				customerContractEO,
				advertisingSubsidyList);
		return customerContractAppendixBReportDataOTO;
	}

	@Override
	public BCiCustomerContractFleetCertificateReportDataOTO resolveCustomerContractFleetCertificateReportData(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerContractEO customerContractEO = customerDAO.getCustomerContract(aCustomerContractId, LockMode.NONE);
		BCcCustomerEO customerEO = customerContractEO.getCustomer();
		BCcCustomerPersonEO mainCustomerPersonEO = customerDAO.findMainCustomerPerson(customerEO.getCustomerId());

		BCiCustomerContractFleetCertificateReportDataOTO customerContractFleetCertificateReportDataOTO = customerContractTOHelper.fillCustomerContractFleetCertificateReportDataOTO(
				new BCcgdCustomerContractFleetCertificateReportDataOTO(),
				customerEO,
				mainCustomerPersonEO);

		return customerContractFleetCertificateReportDataOTO;
	}

	private List<String> resolveCarModelCommentList(List<BCiCustomerContractCarModelBonusReportDataOTO> aCarModelBonusList) {
		List<String> carModelCommentList = new ArrayList<>();
		for (BCiCustomerContractCarModelBonusReportDataOTO customerContractCarModelBonusReportDataOTO : aCarModelBonusList) {
			String carModelComment = customerContractCarModelBonusReportDataOTO.getCarModelComment();
			if (StringUtils.isEmpty(carModelComment)) {
				continue;
			}

			String carModelName = customerContractCarModelBonusReportDataOTO.getCarModelName();
			String value = carModelName + ": " + carModelComment;
			carModelCommentList.add(value);

			BCigdCustomerContractCarModelBonusReportDataOTO modifyReportDataOTO = (BCigdCustomerContractCarModelBonusReportDataOTO) customerContractCarModelBonusReportDataOTO;
			modifyReportDataOTO.setCarModelName(carModelName + "*");
		}
		return carModelCommentList;
	}

	@Override
	public BCiCustomerContractConditionTemplateReportDataOTO resolveCustomerContractConditionTemplateReportData(
			BCcDataId aCarModelSetId,
			BCnCustomerContractConditionTemplateType aCustomerContractConditionTemplateType,
			List<BCcDataId> aCustomerContractTypeIdList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCarModelSetEO carModelSetEO = carDAO.getCarModelSet(aCarModelSetId, LockMode.NONE);
		List<BCiCustomerContractConditionTemplateReportItemOTO> reportItemList = carModelSetEO.getCarModelSetItemCollection().stream()
				.map(e -> customerContractTOHelper.fillCustomerContractConditionTemplateReportItemOTO(
						new BCcgdCustomerContractConditionTemplateReportItemOTO(),
						e.getCarModel()))
				.collect(Collectors.toList());

		List<String> contractTypeNameList = aCustomerContractTypeIdList.stream()
				.distinct()
				.map(customerDAO::getCustomerContractType)
				.map(BCcCustomerContractTypeEO::getCustomerContractTypeName)
				.sorted(Comparator.naturalOrder())
				.collect(Collectors.toList());

		BCiCustomerContractConditionTemplateReportDataOTO customerContractConditionTemplateReportDataOTO = customerContractTOHelper.fillCustomerContractConditionTemplateReportDataOTO(
				new BCcgdCustomerContractConditionTemplateReportDataOTO(),
				aCustomerContractConditionTemplateType,
				carModelSetEO,
				reportItemList,
				contractTypeNameList,
				false);

		return customerContractConditionTemplateReportDataOTO;

	}

	@Override
	public BCiCustomerContractConditionTemplateReportDataOTO resolveCustomerContractConditionTemplateReportData(BCcDataId aCustomerContractConditionId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerContractConditionEO customerContractConditionEO = customerDAO.getCustomerContractCondition(
				aCustomerContractConditionId,
				LockMode.NONE);

		BCcCarModelSetEO carModelSetEO = customerContractConditionEO.getCarModelSet();
		if (carModelSetEO == null) {
			throw new IllegalStateException("CarModelSet is null!");
		}

		BCnMandant mandant = carModelSetEO.getMandant().getMandant();

		BCnCustomerContractConditionTemplateType customerContractConditionTemplateType;
		boolean isCarModelSetPeu1 = false;
		if (BCnMandant.DS.equals(mandant)) {
			customerContractConditionTemplateType = BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_DS;
		}
		else if (BCnMandant.CITROEN.equals(mandant)) {
			customerContractConditionTemplateType = BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_CIT;
		}
		else if (BCnMandant.PEUGEOT.equals(mandant)) {

			List<BCcCustomerContractConditionCarModelEO> customerContractConditionCarModelCollection = customerContractConditionEO.getCustomerContractConditionCarModelCollection();
			isCarModelSetPeu1 = customerContractConditionCarModelCollection.stream()
					.anyMatch(a -> a.getCustomerContractConditionCarModelBonusCollection().size() > 3);

			if (isCarModelSetPeu1) {
				customerContractConditionTemplateType = BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_PEU_1;
			}
			else {
				customerContractConditionTemplateType = BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_PEU_2;
			}
		}
		else {
			throw new IllegalStateException("Unknown mandant [" + mandant + "]!");
		}

		boolean defaultBonusOnly = !isCarModelSetPeu1;

		List<BCiCustomerContractConditionTemplateReportItemOTO> reportItemList = customerContractConditionEO.getCustomerContractConditionCarModelCollection().stream()
				.map(customerContractConditionCarModelEO -> customerContractTOHelper.fillCustomerContractConditionTemplateReportItemOTO(
						new BCcgdCustomerContractConditionTemplateReportItemOTO(),
						customerContractConditionCarModelEO,
						defaultBonusOnly))
				.collect(Collectors.toList());

		List<String> contractTypeNameList = Collections.singletonList(customerContractConditionEO.getCustomerContractType().getCustomerContractTypeName());

		BCiCustomerContractConditionTemplateReportDataOTO customerContractConditionTemplateReportDataOTO = customerContractTOHelper.fillCustomerContractConditionTemplateReportDataOTO(
				new BCcgdCustomerContractConditionTemplateReportDataOTO(),
				customerContractConditionTemplateType,
				carModelSetEO,
				reportItemList,
				contractTypeNameList,
				true);

		return customerContractConditionTemplateReportDataOTO;
	}
}
