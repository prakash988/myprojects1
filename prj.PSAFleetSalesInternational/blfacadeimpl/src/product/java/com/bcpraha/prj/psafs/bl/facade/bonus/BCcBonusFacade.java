package com.bcpraha.prj.psafs.bl.facade.bonus;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCcProgressHolder;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCcMonthYear;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusCalculationType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusExclusionConditionType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPaymentRecipientType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPerimeter;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusRecipientType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusValueType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnReferenceDateType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnBonusGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnBonusPaymentExportSelectionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnBonusPaymentGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.sales.BCnSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.to.bonus.BCiBonusItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.bonus.BCiBonusPaymentExportSelectionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.bonus.BCiBonusPaymentItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.bonus.BCiBonusCoreService;
import com.bcpraha.prj.psafs.bl.core.bonus.BCiBonusSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.extsys.essor.BCiExternalEssorProvider;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCnTransactionContext;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiCarModelTOResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerTOResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolTOResolver;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.BCcgdBonusBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.BCcgdBonusCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.BCcgdBonusDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.BCiBonusBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.BCiBonusCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.BCiBonusDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCcgdBonusBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCcgdBonusCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCcgdBonusModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCcgdBonusValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiChangedBonusBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiNewBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCigdBonusBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCnBonusModificationStep;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.common.BCcgdBonusCustomerRecipientKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.common.BCiBonusCustomerRecipientKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCcgdAvailableBonusCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCcgdBonusCarModelAdditionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCcgdBonusCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCcgdBonusConfigurationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCcgdBonusConfigurationValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCcgdBonusLevelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiAvailableBonusCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusCarModelAdditionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusCarModelItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusConfigurationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusConfigurationValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusLevelITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusLevelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusLevelTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiChangedBonusConfigurationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCigdBonusCarModelAdditionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCcgdBonusCustomerItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCcgdBonusCustomerRecipientDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCcgdBonusProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCiBonusCustomerItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCiBonusCustomerRecipientDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCiBonusProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCiChangedBonusCustomerRecipientDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCcgdBonusExclusionsDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCcgdCarModelExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCcgdCarModelExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCcgdCarUtilizationExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCcgdCustomerExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCcgdCustomerExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCcgdCustomerSubsidiaryExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCcgdCustomerSubsidiaryExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCcgdLeaserExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCcgdLeaserExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiBonusExclusionConditionITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiBonusExclusionConditionItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiBonusExclusionListConditionITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiBonusExclusionsDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCarModelExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCarModelExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCarUtilizationExclusionConditionITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCarUtilizationExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiChangedBonusExclusionsDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCustomerExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCustomerExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCustomerSubsidiaryExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCustomerSubsidiaryExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiLeaserExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiLeaserExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCcgdBonusPaymentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCcgdBonusPaymentDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCcgdBonusPaymentExportSelectionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCiBonusPaymentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCiBonusPaymentDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCiBonusPaymentExportSelectionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCiChangedBonusPaymentDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCnCustomerMarketDependentCareType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.bonus.BCiBonusDAO;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusCarUtilizationExclusionEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExcludedCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExcludedCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExclusionEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusLevelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusPaymentEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusPaymentTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBonusFacade}
 * </p>
 * <p>
 * Description: bonus facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/2/2021 8:58 AM
 */
@Service
public class BCcBonusFacade extends BCcCommonFacade implements BCiBonusFacade {

	private static final String BONUS_ID_PARAM_NAME = "aBonusId";
	private static final String CUSTOMER_ID_PARAM_NAME = "aCustomerId";

	@Autowired
	private BCiBonusSecurityResolver bonusSecurityResolver;

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCcBonusTOHelper bonusTOHelper;

	@Autowired
	private BCiCustomerTOResolver customerTOResolver;

	@Autowired
	private BCiCarModelTOResolver carModelTOResolver;

	@Autowired
	private BCiProtocolTOResolver protocolTOResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiBonusCoreService bonusCoreService;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCcBonusStateResolver bonusStateResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.VIEW_BONUS_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiBonusBrowseViewOTO getBonusBrowseView(BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();

		BCiGeneralMarketMandantSecurityCondition bonusSecurityCondition = bonusSecurityResolver.resolveBonusSecurityCondition(
				sessionUser,
				false);

		List<BCiBonusItemOTO> bonusItemList = bonusDAO.getBonusItemList(
				aCustomerId,
				bonusSecurityCondition.getMarketMandantCondition(),
				aDataFilter);
		Long bonusItemCount = bonusDAO.getBonusItemCount(aCustomerId, bonusSecurityCondition.getMarketMandantCondition(), aDataFilter);

		BCnPermissionLevel bonusCreationPermissionLevel = bonusSecurityResolver.resolveBonusCreationPermissionLevel(sessionUser, aCustomerId);
		BCnPermissionLevel bonusExportListPermissionLevel = bonusSecurityResolver.resolveBonusListExportPermissionLevel(
				sessionUser,
				aCustomerId);

		BCiBonusBrowseViewOTO bonusBrowseViewOTO = bonusTOHelper.fillBonusBrowseViewOTO(
				new BCcgdBonusBrowseViewOTO(),
				bonusItemList,
				bonusItemCount,
				bonusCreationPermissionLevel,
				bonusExportListPermissionLevel);

		return bonusBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.VIEW_BONUS_LIST)
	public BCiGridConfigurationOTO modifyBonusGridConfiguration(
			BCnBonusGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.EXPORT_BONUS_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public String getBonusBrowseExportAsyncProcess(BCcDataId aCustomerId, BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createBonusBrowseExport(
						aCustomerId,
						aFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId createBonusBrowseExport(
			BCcDataId aCustomerId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();

		BCiGeneralMarketMandantSecurityCondition bonusSecurityCondition = bonusSecurityResolver.resolveBonusSecurityCondition(
				getSessionUser(),
				false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) filter -> bonusDAO.getBonusItemList(
						aCustomerId,
						bonusSecurityCondition.getMarketMandantCondition(),
						filter));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.VIEW_BONUS, paramName = BONUS_ID_PARAM_NAME)
	public BCiBonusDetailOTO getBonusDetail(BCcDataId aBonusId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId ownerUserId = bonusCoreService.resolveBonusOwner(aBonusId);
		BCcUserEO ownerUserEO = ownerUserId != null ? systemDAO.getUser(ownerUserId, LockMode.NONE) : null;

		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);
		List<BCiBonusCustomerInfoOTO> bonusCustomerInfoList = bonusEO.getBonusCustomerCollection().stream()
				.filter(BCcBonusCustomerEO::isBonusRecipient)
				.map(aBonusCustomerEO -> resolveBonusCustomerInfo(sessionUser, aBonusCustomerEO.getCustomer()))
				.collect(Collectors.toList());

		BCnPermissionLevel marketFieldPermissionLevel = bonusSecurityResolver.resolveBonusMarketFieldPermissionLevel(
				sessionUser,
				aBonusId);
		BCnPermissionLevel mandantFieldPermissionLevel = bonusSecurityResolver.resolveBonusMandantFieldPermissionLevel(
				sessionUser,
				aBonusId);

		BCnPermissionLevel bonusDeletionPermissionLevel = bonusSecurityResolver.resolveBonusDeletionPermissionLevel(sessionUser, aBonusId);
		BCnPermissionLevel bonusBaseDataViewingPermissionLevel = bonusSecurityResolver.resolveBonusBaseDataViewingPermissionLevel(
				sessionUser,
				aBonusId);

		BCnPermissionLevel bonusCustomerRecipientDataViewingPermissionLevel = bonusSecurityResolver.resolveBonusCustomerRecipientDataViewingPermissionLevel(
				sessionUser,
				aBonusId);
		BCnPermissionLevel bonusConfigurationDataViewingPermissionLevel = bonusSecurityResolver.resolveBonusConfigurationDataViewingPermissionLevel(
				sessionUser,
				aBonusId);
		BCnPermissionLevel bonusExclusionsDataViewingPermissionLevel = bonusSecurityResolver.resolveBonusExclusionsDataViewingPermissionLevel(
				sessionUser,
				aBonusId);
		BCnPermissionLevel bonusPaymentListViewingPermissionLevel = bonusSecurityResolver.resolveBonusPaymentListViewingPermissionLevel(
				sessionUser,
				null,
				null,
				aBonusId);
		BCnPermissionLevel bonusPaymentDataViewingPermissionLevel = bonusSecurityResolver.resolveBonusPaymentDataViewingPermissionLevel(
				sessionUser,
				aBonusId);

		BCiBonusDetailOTO bonusDetailOTO = bonusTOHelper.fillBonusDetailOTO(
				new BCcgdBonusDetailOTO(),
				bonusEO,
				ownerUserEO,
				bonusCustomerInfoList,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				bonusDeletionPermissionLevel,
				bonusBaseDataViewingPermissionLevel,
				bonusCustomerRecipientDataViewingPermissionLevel,
				bonusConfigurationDataViewingPermissionLevel,
				bonusExclusionsDataViewingPermissionLevel,
				bonusPaymentListViewingPermissionLevel,
				bonusPaymentDataViewingPermissionLevel);

		return bonusDetailOTO;
	}

	private BCiBonusCustomerInfoOTO resolveBonusCustomerInfo(BCiSessionUser aSessionUser, BCcCustomerEO aCustomerEO) {
		BCnCustomerMarketDependentCareType customerCareType = BCnCustomerMarketDependentCareType.resolveCustomerMarketDependentCareType(
				aCustomerEO.getCustomerCareType(),
				aCustomerEO.getMarket().isInternationalMarket());

		BCnPermissionLevel customerViewingPermissionLevel = customerSecurityResolver.resolveCustomerViewingPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());

		return bonusTOHelper.fillBonusCustomerInfoOTO(
				new BCcgdBonusCustomerInfoOTO(),
				aCustomerEO,
				customerCareType,
				customerViewingPermissionLevel);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.CREATE_BONUS)
	public BCiBonusDetailOTO getBonusDetailForNew(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		List<BCnBonusRecipientType> availableBonusRecipientTypeList = resolveAvailableBonusRecipientTypeList(null, aCustomerId);
		BCnBonusRecipientType bonusRecipientType = resolveDefaultBonusRecipientType(availableBonusRecipientTypeList);

		BCnCustomerMarketDependentCareType customerCareType = BCnCustomerMarketDependentCareType.resolveCustomerMarketDependentCareType(
				customerEO.getCustomerCareType(),
				customerEO.getMarket().isInternationalMarket());

		BCnPermissionLevel customerViewingPermissionLevel = customerSecurityResolver.resolveCustomerViewingPermissionLevel(
				sessionUser,
				customerEO.getCustomerId());

		List<BCiBonusCustomerInfoOTO> bonusCustomerInfoList = Collections.singletonList(bonusTOHelper.fillBonusCustomerInfoOTO(
				new BCcgdBonusCustomerInfoOTO(),
				customerEO,
				customerCareType,
				customerViewingPermissionLevel));

		String ownerInfo = customerTOResolver.resolveOwnerInfo(customerEO, true, true);

		BCnPermissionLevel marketFieldPermissionLevel = bonusSecurityResolver.resolveBonusMarketFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel mandantFieldPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiBonusDetailOTO bonusDetailOTO = bonusTOHelper.fillBonusDetailOTOForNew(
				new BCcgdBonusDetailOTO(),
				customerEO,
				bonusRecipientType,
				ownerInfo,
				bonusCustomerInfoList,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel);

		return bonusDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.CREATE_BONUS)
	public BCiBonusCreationResultOTO createBonus(BCiNewBonusITO aNewBonusITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aNewBonusITO.getMarketId(), aNewBonusITO.getMandantId());

		/* Data context validation */
		BCiGeneralMarketMandantSecurityCondition bonusSecurityCondition = bonusSecurityResolver.resolveBonusSecurityCondition(
				sessionUser,
				true);
		BCiMarketMandantCondition marketMandantCondition = bonusSecurityCondition.getMarketMandantCondition();

		validateMarketMandant(marketMandantCondition, marketMandantEO);

		BCcBonusEO newBonusEO = new BCcBonusEO();
		newBonusEO.setMarketMandant(marketMandantEO);
		newBonusEO.setBonusType(aNewBonusITO.getBonusType());

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);
		updateBonusData(sessionUser, modificationContext, newBonusEO, aNewBonusITO, aNewBonusITO.getCustomerId());

		BCcDataId customerId = aNewBonusITO.getCustomerId();
		if (customerId != null) {
			BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.NONE);
			createBonusCustomerEO(newBonusEO, customerEO, true, BCnPermissionLevel.ENABLED);
		}

		List<BCnBonusModificationStep> nextSteps = resolveBonusNextSteps(sessionUser, newBonusEO);

		BCiBonusCreationResultOTO bonusCreationResultOTO = bonusTOHelper.fillBonusCreationResultOTO(
				new BCcgdBonusCreationResultOTO(),
				newBonusEO.getBonusId(),
				nextSteps);

		return bonusCreationResultOTO;
	}

	private void createBonusCustomerEO(
			BCcBonusEO aBonusEO,
			BCcCustomerEO aCustomerEO,
			boolean aIsBonusRecipient,
			BCnPermissionLevel aCustomerAddingPermissionLevel) {

		validateCustomer(aCustomerEO, aBonusEO, aCustomerAddingPermissionLevel);

		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCcBonusCustomerEO bonusCustomerEO = new BCcBonusCustomerEO();
		bonusCustomerEO.setBonus(aBonusEO);
		bonusCustomerEO.setCustomer(aCustomerEO);
		bonusCustomerEO.setBonusRecipient(aIsBonusRecipient);

		bonusDAO.insertBonusCustomer(bonusCustomerEO);
	}

	private List<BCnBonusModificationStep> resolveBonusNextSteps(BCiSessionUser aSessionUser, BCcBonusEO aBonusEO) {

		BCcDataId bonusId = aBonusEO.getBonusId();

		List<BCnBonusModificationStep> bonusModificationStepList = new ArrayList<>();

		BCnPermissionLevel bonusCustomerRecipientDataModificationPermissionLevel = bonusSecurityResolver.resolveBonusCustomerRecipientDataModificationPermissionLevel(
				aSessionUser,
				bonusId);
		if (BCnPermissionLevel.ENABLED.equals(bonusCustomerRecipientDataModificationPermissionLevel)) {
			bonusModificationStepList.add(BCnBonusModificationStep.BONUS_CUSTOMER_RECIPIENT_MODIFICATION);
		}

		BCnPermissionLevel bonusConfigurationDataModificationPermissionLevel = bonusSecurityResolver.resolveBonusConfigurationDataModificationPermissionLevel(
				aSessionUser,
				bonusId);
		if (BCnPermissionLevel.ENABLED.equals(bonusConfigurationDataModificationPermissionLevel)) {
			bonusModificationStepList.add(BCnBonusModificationStep.BONUS_CONFIGURATION_MODIFICATION);
		}

		BCnPermissionLevel bonusExclusionsDataModificationPermissionLevel = bonusSecurityResolver.resolveBonusExclusionsDataModificationPermissionLevel(
				aSessionUser,
				bonusId);
		if (BCnPermissionLevel.ENABLED.equals(bonusExclusionsDataModificationPermissionLevel)) {
			bonusModificationStepList.add(BCnBonusModificationStep.BONUS_EXCLUSIONS_MODIFICATION);
		}

		BCnPermissionLevel bonusCustomerPaymentModificationPermissionLevel = bonusSecurityResolver.resolveBonusPaymentDataModificationPermissionLevel(
				aSessionUser,
				bonusId);
		if (BCnPermissionLevel.ENABLED.equals(bonusCustomerPaymentModificationPermissionLevel)) {
			bonusModificationStepList.add(BCnBonusModificationStep.BONUS_PAYMENT_MODIFICATION);
		}

		return bonusModificationStepList;
	}

	private boolean updateBonusData(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			BCcBonusEO aBonusEO,
			BCiBonusITO aBonusITO,
			BCcDataId aCustomerId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCnBonusPerimeter bonusPerimeter = aBonusITO.getBonusPerimeter();
		BCcDataId bonusOwnerAreaId = aBonusITO.getBonusOwnerAreaId();

		BCcKamDistrictEO kamDistrictEO;
		BCcSalesAreaEO salesAreaEO;
		if (BCnBonusPerimeter.LOCAL.equals(bonusPerimeter)) {
			kamDistrictEO = null;
			salesAreaEO = bonusOwnerAreaId == null ? null : systemDAO.getSalesArea(bonusOwnerAreaId, LockMode.NONE);

			if (salesAreaEO != null) {
				BCsFacadeValidationUtils.validateMarketMandantContext(aBonusEO.getMarketMandant(), salesAreaEO);
				BCsFacadeValidationUtils.validateSalesAreaType(salesAreaEO, Set.of(BCnSalesAreaType.ZONE_MANAGER));
			}
		}
		else if (BCnBonusPerimeter.INTERNATIONAL.equals(bonusPerimeter) || BCnBonusPerimeter.NATIONAL.equals(bonusPerimeter)) {
			kamDistrictEO = bonusOwnerAreaId == null ? null : systemDAO.getKamDistrict(bonusOwnerAreaId, LockMode.NONE);
			salesAreaEO = null;

			if (kamDistrictEO != null) {
				BCsFacadeValidationUtils.validateMarketContext(aBonusEO.getMarket(), kamDistrictEO);
			}
		}
		else {
			throw new IllegalStateException("Unsupported bonus perimeter [" + bonusPerimeter + "]!");
		}

		Date normalizedValidSince = normalizeValidSince(aBonusITO.getValidSince());
		Date normalizedValidUntil = normalizeValidUntil(aBonusITO.getValidUntil());

		validateBonusType(aBonusEO.getBonusType(), aBonusITO.getTotalAmount(), aBonusITO.getPaymentDate());
		validateBonusState(aBonusEO, bonusOwnerAreaId, aBonusITO.getBonusState());
		validateBonusOverlapping(
				aBonusEO,
				aCustomerId,
				normalizedValidSince,
				normalizedValidUntil,
				aBonusEO.getBonusType(),
				aBonusITO.getReferenceDateType());

		boolean changed = updateValue(kamDistrictEO, aBonusEO.getKamDistrict(), aBonusEO::setKamDistrict, false);
		changed = updateValue(salesAreaEO, aBonusEO.getSalesArea(), aBonusEO::setSalesArea, changed);

		changed = updateValue(
				bonusPerimeter,
				aBonusEO.getBonusPerimeter(),
				aBonusEO::setBonusPerimeter,
				changed);
		changed = updateValue(
				aBonusITO.getBonusName(),
				aBonusEO.getBonusName(),
				aBonusEO::setBonusName,
				changed);
		changed = updateValue(
				aBonusITO.getBonusShortName(),
				aBonusEO.getBonusShortName(),
				aBonusEO::setBonusShortName,
				changed);

		validateDate(
				normalizedValidSince,
				null,
				normalizedValidUntil,
				BCcgFacadeTOMetadata.BONUS_BASE_BONUS_BASE_DATA_OTO.VALID_SINCE);
		changed = validateAndUpdateValue(
				normalizedValidSince,
				aBonusEO.getValidSince(),
				!BCcgMetadata.DBO_BONUS_ENTITY.VALID_SINCE_NULLABLE,
				() -> bonusSecurityResolver.resolveBonusValidSinceFieldPermissionLevel(aSessionUser, aBonusEO.getBonusId(), aCustomerId),
				BCcgFacadeTOMetadata.BONUS_BASE_BONUS_BASE_DATA_OTO.VALID_SINCE,
				aBonusEO::setValidSince,
				changed);
		validateDate(
				normalizedValidUntil,
				normalizedValidSince,
				null,
				BCcgFacadeTOMetadata.BONUS_BASE_BONUS_BASE_DATA_OTO.VALID_UNTIL);
		changed = validateAndUpdateValue(
				normalizedValidUntil,
				aBonusEO.getValidUntil(),
				!BCcgMetadata.DBO_BONUS_ENTITY.VALID_UNTIL_NULLABLE,
				() -> bonusSecurityResolver.resolveBonusValidUntilFieldPermissionLevel(aSessionUser, aBonusEO.getBonusId(), aCustomerId),
				BCcgFacadeTOMetadata.BONUS_BASE_BONUS_BASE_DATA_OTO.VALID_UNTIL,
				aBonusEO::setValidUntil,
				changed);

		List<BCnBonusRecipientType> bonusRecipientTypes = resolveAvailableBonusRecipientTypeList(aBonusEO.getBonusId(), aCustomerId);
		if (!bonusRecipientTypes.contains(aBonusITO.getBonusRecipientType())) {
			throw new IllegalArgumentException("Invalid recipient type [" + aBonusITO.getBonusRecipientType() + "]!");
		}
		boolean bonusRecipientTypeChanged = validateAndUpdateValue(
				aBonusITO.getBonusRecipientType(),
				aBonusEO.getBonusRecipientType(),
				!BCcgMetadata.DBO_BONUS_ENTITY.BONUS_RECIPIENT_TYPE_NULLABLE,
				() -> bonusSecurityResolver.resolveBonusRecipientTypeFieldPermissionLevel(aSessionUser, aBonusEO.getBonusId(), aCustomerId),
				BCcgFacadeTOMetadata.BONUS_BASE_BONUS_BASE_DATA_OTO.BONUS_RECIPIENT_TYPE,
				aBonusEO::setBonusRecipientType,
				false);

		changed = bonusRecipientTypeChanged || changed;
		changed = validateAndUpdateValue(
				aBonusITO.getReferenceDateType(),
				aBonusEO.getReferenceDateType(),
				!BCcgMetadata.DBO_BONUS_ENTITY.REFERENCE_DATE_TYPE_NULLABLE,
				() -> bonusSecurityResolver.resolveBonusReferenceDateTypeFieldPermissionLevel(aSessionUser, aBonusEO.getBonusId(), aCustomerId),
				BCcgFacadeTOMetadata.BONUS_BASE_BONUS_BASE_DATA_OTO.REFERENCE_DATE_TYPE,
				aBonusEO::setReferenceDateType,
				changed);
		changed = updateValue(
				aBonusITO.getPaymentDate(),
				aBonusEO.getPaymentDate(),
				aBonusEO::setPaymentDate,
				changed);
		changed = updateValue(
				aBonusITO.getTotalAmount(),
				aBonusEO.getTotalAmount(),
				aBonusEO::setTotalAmount,
				changed);
		changed = updateValue(
				aBonusITO.getComment(),
				aBonusEO.getComment(),
				aBonusEO::setComment,
				changed);
		changed = updateValue(
				aBonusITO.getInternalComment(),
				aBonusEO.getInternalComment(),
				aBonusEO::setInternalComment,
				changed);
		changed = updateValue(
				aBonusITO.getBonusState(),
				aBonusEO.getBonusState(),
				aBonusEO::setBonusState,
				changed);

		if (aBonusEO.getBonusId() == null) {
			BCcMonthYear monthYear = BCsDateTimeUtils.createMonthYearOfDate(
					normalizedValidSince,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			String bonusCode = getBusinessCodeGeneratorProvider().generateBonusCode(
					aBonusEO.getMarketMandant().getMarketMandantId(),
					monthYear.getYear(),
					monthYear.getMonth());
			aBonusEO.setBonusCode(bonusCode);

			aBonusEO.setCreatedBy(aModificationContext.getModificationUser());
			aBonusEO.setCreatedAt(aModificationContext.getModificationDate());
			aBonusEO.setChangedBy(aModificationContext.getModificationUser());
			aBonusEO.setChangedAt(aModificationContext.getModificationDate());

			aBonusEO.setBonusPaymentRecipientType(BCnBonusPaymentRecipientType.CUSTOMER);
			bonusDAO.insertBonus(aBonusEO);
		}

		if (changed) {
			if (bonusRecipientTypeChanged) {
				updateBonusRecipientTypeDependantData(aBonusEO);
			}

			bonusCoreService.updateBonus(aSessionUser, aBonusEO.getBonusId());
			notifyBonusDataChange(aModificationContext, aBonusEO);
		}

		return changed;
	}

	private void validateBonusOverlapping(
			BCcBonusEO aBonusEO,
			BCcDataId aCustomerId,
			Date aValidSince,
			Date aValidUntil,
			BCnBonusType aBonusType,
			BCnReferenceDateType aReferenceDateType) {

		/* HPTASK simon.kohout 04.04.2022 17:35 recipient only */
		Set<BCcDataId> customerRecipientIdSet = aBonusEO.getBonusCustomerCollection().stream().filter(BCcBonusCustomerEO::isBonusRecipient)
				.map(e -> e.getCustomer().getCustomerId()).collect(Collectors.toSet());
		if (aCustomerId != null) {
			customerRecipientIdSet.add(aCustomerId);
		}

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
		List<BCcBonusEO> bonusList = bonusDAO.getBonusList(
				null,
				aBonusEO.getMarketMandantId(),
				customerRecipientIdSet,
				null,
				null,
				BCcDateRange.of(null, aValidUntil),
				BCcDateRange.of(aValidSince, null),
				new BCnBonusState[] { BCnBonusState.ACTIVE, BCnBonusState.RELEASED, BCnBonusState.EXPIRED },
				null,
				aBonusType,
				aReferenceDateType);

		bonusList.remove(aBonusEO);

		if (!bonusList.isEmpty()) {
			throw localizableException(
					BCsLocalizator.getText(BCrgPSAFSBundle.BONUS_FACADE_OVERLAPPINGBONUS),
					null,
					BCnMessageType.WARNING);
		}
	}

	private void validateBonusState(BCcBonusEO aBonusEO, BCcDataId aBonusOwnerAreaId, BCnBonusState aBonusState) {

		List<BCnBonusState> availableBonusStateList = resolveAvailableBonusStateList(aBonusEO, aBonusOwnerAreaId);

		if (!availableBonusStateList.contains(aBonusState)) {
			throw new BCxInvalidDataException("The bonus state [" + aBonusState + "] is not among the available bonus states!");
		}
	}

	private void validateBonusType(BCnBonusType aBonusType, BigDecimal aTotalAmount, Date aPaymentDate) {

		BCnPermissionLevel bonusPaymentAndTotalAmountDateFieldsPermissionLevel = resolveBonusPaymentAndTotalAmountDateFieldsPermissionLevel(
				aBonusType);

		if ((aTotalAmount != null || aPaymentDate != null) && !BCnPermissionLevel.ENABLED.equals(
				bonusPaymentAndTotalAmountDateFieldsPermissionLevel)) {
			throw localizableException(
					BCsLocalizator.getText(
							BCrgPSAFSBundle.BONUS_FASADE_WRONGBONUSTYPE,
							BCsLocalizator.getText(aBonusType.getLocalizationKey())),
					BCnMessageType.ERROR);
		}
	}

	private BCnPermissionLevel resolveBonusPaymentAndTotalAmountDateFieldsPermissionLevel(BCnBonusType aBonusType) {
		if (!BCnBonusType.LUMP.equals(aBonusType)) {
			return BCnPermissionLevel.HIDDEN;
		}
		return BCnPermissionLevel.ENABLED;
	}

	private void updateBonusRecipientTypeDependantData(BCcBonusEO aBonusEO) {
		if (!BCnBonusRecipientType.LEASER.equals(aBonusEO.getBonusRecipientType())) {
			aBonusEO.setTripartiteSalesInclusionType(null);

//			BCcBonusExclusionEO bonusExclusionEO = aBonusEO.getBonusExclusionCollection().stream()
//					.filter(e -> BCnBonusExclusionConditionType.CUSTOMER.equals(e.getBonusExclusionConditionType())).findAny()
//					.orElse(null);
//			if (bonusExclusionEO != null) {
//				BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
//				bonusDAO.deleteBonusExclusion(bonusExclusionEO);
//			}
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.DELETE_BONUS, paramName = BONUS_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcBonusEO.class, idParamName = BONUS_ID_PARAM_NAME)
	public BCiBonusModificationResultOTO deleteBonus(BCcDataId aBonusId, Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.PESSIMISTIC_WRITE);

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);
		BCiBonusModificationResultOTO bonusModificationResultOTO = resolveBonusModificationResult(
				sessionUser,
				modificationContext,
				bonusEO,
				true);

		bonusEO.setChangeTimestamp(aChangeTimestamp);
		bonusDAO.deleteBonus(bonusEO);

		return bonusModificationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.VIEW_BONUS_BASE_DATA, paramName = BONUS_ID_PARAM_NAME)
	public BCiBonusBaseDataOTO getBonusBaseData(BCcDataId aBonusId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);

		BCiAreaAssigmentOTO bonusOwnerAreaOTO = resolveBonusOwnerArea(bonusEO);

		List<BCnBonusRecipientType> availableBonusRecipientTypeList = resolveAvailableBonusRecipientTypeList(aBonusId, null);

		BCnPermissionLevel marketFieldPermissionLevel = bonusSecurityResolver.resolveBonusMarketFieldPermissionLevel(
				sessionUser,
				aBonusId);
		BCnPermissionLevel mandantFieldPermissionLevel = bonusSecurityResolver.resolveBonusMandantFieldPermissionLevel(
				sessionUser,
				aBonusId);
		BCnPermissionLevel bonusValidSinceFieldPermissionLevel = bonusSecurityResolver.resolveBonusValidSinceFieldPermissionLevel(
				sessionUser,
				aBonusId,
				null);
		BCnPermissionLevel bonusValidUntilFieldPermissionLevel = bonusSecurityResolver.resolveBonusValidUntilFieldPermissionLevel(
				sessionUser,
				aBonusId,
				null);
		BCnPermissionLevel bonusRecipientTypeFieldPermissionLevel = bonusSecurityResolver.resolveBonusRecipientTypeFieldPermissionLevel(
				sessionUser,
				aBonusId,
				null);
		BCnPermissionLevel bonusReferenceDateTypeFieldPermissionLevel = bonusSecurityResolver.resolveBonusReferenceDateTypeFieldPermissionLevel(
				sessionUser,
				aBonusId,
				null);

		BCnPermissionLevel paymentDateFieldPermissionLevel = resolveBonusPaymentAndTotalAmountDateFieldsPermissionLevel(
				bonusEO.getBonusType());
		BCnPermissionLevel totalAmountFieldPermissionLevel = resolveBonusPaymentAndTotalAmountDateFieldsPermissionLevel(
				bonusEO.getBonusType());

		BCnPermissionLevel bonusBaseDataModificationPermissionLevel = bonusSecurityResolver.resolveBonusBaseDataModificationPermissionLevel(
				sessionUser,
				aBonusId);

		BCiBonusBaseDataOTO bonusBaseDataOTO = bonusTOHelper.fillBonusBaseDataOTO(
				new BCcgdBonusBaseDataOTO(),
				bonusEO,
				bonusOwnerAreaOTO,
				availableBonusRecipientTypeList,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				bonusValidSinceFieldPermissionLevel,
				bonusValidUntilFieldPermissionLevel,
				bonusRecipientTypeFieldPermissionLevel,
				bonusReferenceDateTypeFieldPermissionLevel,
				paymentDateFieldPermissionLevel,
				totalAmountFieldPermissionLevel,
				bonusBaseDataModificationPermissionLevel);

		return bonusBaseDataOTO;
	}

	private BCiAreaAssigmentOTO resolveBonusOwnerArea(BCcBonusEO aBonusEO) {

		BCcKamDistrictEO kamDistrictEO = aBonusEO.getKamDistrict();
		if (kamDistrictEO != null) {
			BCiAreaAssigmentOTO bonusOwnerAreaOTO = systemTOResolver.getKamDistrictAssigment(kamDistrictEO, true);
			return bonusOwnerAreaOTO;
		}

		BCcSalesAreaEO salesAreaEO = aBonusEO.getSalesArea();
		if (salesAreaEO != null) {
			BCiAreaAssigmentOTO bonusOwnerAreaOTO = systemTOResolver.getSalesAreaAssigment(salesAreaEO, true);
			return bonusOwnerAreaOTO;
		}

		return null;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.CREATE_BONUS, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiBonusBaseDataOTO getBonusBaseDataForNew(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCiGeneralMarketMandantSecurityCondition bonusSecurityCondition = bonusSecurityResolver.resolveBonusSecurityCondition(
				sessionUser,
				true);
		BCiMarketMandantCondition marketMandantCondition = bonusSecurityCondition.getMarketMandantCondition();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		BCcMarketEO marketEO = customerEO.getMarket();

		BCcMandantEO mandantEO = resolveDefaultMandant(sessionUser, marketMandantCondition, marketEO);
		BCnBonusPerimeter bonusPerimeter = resolveBonusPerimeter(customerEO);
		List<BCnBonusRecipientType> availableBonusRecipientTypeList = resolveAvailableBonusRecipientTypeList(null, aCustomerId);
		BCnBonusRecipientType bonusRecipientType = resolveDefaultBonusRecipientType(availableBonusRecipientTypeList);

		BCnPermissionLevel marketFieldPermissionLevel = bonusSecurityResolver.resolveBonusMarketFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel mandantFieldPermissionLevel = bonusSecurityResolver.resolveBonusMandantFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel bonusValidSinceFieldPermissionLevel = bonusSecurityResolver.resolveBonusValidSinceFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerId);
		BCnPermissionLevel bonusValidUntilFieldPermissionLevel = bonusSecurityResolver.resolveBonusValidUntilFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerId);
		BCnPermissionLevel bonusRecipientTypeFieldPermissionLevel = bonusSecurityResolver.resolveBonusRecipientTypeFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerId);
		BCnPermissionLevel bonusReferenceDateTypeFieldPermissionLevel = bonusSecurityResolver.resolveBonusReferenceDateTypeFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerId);

		BCigdBonusBaseDataOTO bonusBaseDataOTO = bonusTOHelper.fillBonusBaseDataOTOForNew(
				new BCcgdBonusBaseDataOTO(),
				marketEO,
				mandantEO,
				bonusPerimeter,
				bonusRecipientType,
				availableBonusRecipientTypeList,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				bonusValidSinceFieldPermissionLevel,
				bonusValidUntilFieldPermissionLevel,
				bonusRecipientTypeFieldPermissionLevel,
				bonusReferenceDateTypeFieldPermissionLevel,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN);

		return bonusBaseDataOTO;
	}

	private BCnBonusRecipientType resolveDefaultBonusRecipientType(List<BCnBonusRecipientType> aAvailableBonusRecipientTypeList) {
		if (aAvailableBonusRecipientTypeList != null && !aAvailableBonusRecipientTypeList.isEmpty()) {
			return aAvailableBonusRecipientTypeList.get(0);
		}
		return null;
	}

	private BCnBonusPerimeter resolveBonusPerimeter(BCcCustomerEO aCustomerEO) {
		BCnCustomerCareType customerCareType = aCustomerEO.getCustomerCareType();
		if (BCnCustomerCareType.DEALER.equals(customerCareType)) {
			return BCnBonusPerimeter.LOCAL;
		}
		if (aCustomerEO.getMarket().isInternationalMarket()) {
			return BCnBonusPerimeter.INTERNATIONAL;
		}
		return BCnBonusPerimeter.NATIONAL;
	}

	private List<BCnBonusRecipientType> resolveAvailableBonusRecipientTypeList(BCcDataId aBonusId, BCcDataId aCustomerId) {

		List<BCcCustomerEO> customerList;
		if (aBonusId != null) {
			if (aCustomerId != null) {
				throw new IllegalArgumentException("Customer parameter is allowed only in create mode!");
			}

			BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
			BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);
			customerList = bonusEO.getBonusCustomerCollection().stream().map(BCcBonusCustomerEO::getCustomer).collect(Collectors.toList());
		}
		else if (aCustomerId != null) {
			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
			BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
			customerList = List.of(customerEO);
		}
		else {
			throw new IllegalStateException("Customer or protocol id must not be null!");
		}

		if (customerList.isEmpty()) {
			return List.of(BCnBonusRecipientType.CUSTOMER, BCnBonusRecipientType.LEASER, BCnBonusRecipientType.BROKER);
		}
		if (customerList.size() > 1) {
			return List.of(BCnBonusRecipientType.BROKER);
		}

		List<BCnBonusRecipientType> bonusRecipientTypeList = new ArrayList<>();
		BCcCustomerEO customerEO = customerList.get(0);
		if (customerEO.isLeaser()) {
			bonusRecipientTypeList.add(BCnBonusRecipientType.LEASER);
		}
		else {
			bonusRecipientTypeList.add(BCnBonusRecipientType.CUSTOMER);
		}

		bonusRecipientTypeList.add(BCnBonusRecipientType.BROKER);
		return bonusRecipientTypeList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.MODIFY_BONUS_BASE_DATA, paramName = "aChangedBonusBaseDataITO.bonusId")
	@EntityLock(entityClass = BCcBonusEO.class, idParamName = "aChangedBonusBaseDataITO.bonusId")
	public BCiBonusModificationResultOTO modifyBonusBaseData(BCiChangedBonusBaseDataITO aChangedBonusBaseDataITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
		BCcBonusEO bonusEO = bonusDAO.getBonus(aChangedBonusBaseDataITO.getBonusId(), LockMode.PESSIMISTIC_WRITE);

		bonusEO.setChangeTimestamp(aChangedBonusBaseDataITO.getChangeTimestamp());

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);
		boolean changed = updateBonusData(sessionUser, modificationContext, bonusEO, aChangedBonusBaseDataITO, null);

		BCiBonusModificationResultOTO bonusModificationResultOTO = resolveBonusModificationResult(
				sessionUser,
				modificationContext,
				bonusEO,
				changed);
		return bonusModificationResultOTO;
	}

	private BCiBonusModificationResultOTO resolveBonusModificationResult(
			BCiSessionUser aSessionUser, BCcDataModificationContext aModificationContext, BCcBonusEO aBonusEO,
			boolean aDataChanged) {
		if (!aDataChanged || (!BCnBonusState.ACTIVE.equals(aBonusEO.getBonusState())
				&& !BCnBonusState.RELEASED.equals(aBonusEO.getBonusState()) && !BCnBonusState.EXPIRED.equals(aBonusEO.getBonusState()))) {
			return bonusTOHelper.fillBonusModificationResultOTO(
					new BCcgdBonusModificationResultOTO(),
					null);
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcProtocolEO> protocolList = protocolDAO.getProtocolList(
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
				null,
				null,
				Set.of(BCnProfitabilityStudyState.CREATED, BCnProfitabilityStudyState.IN_PROCESS, BCnProfitabilityStudyState.VALIDATED),
				aBonusEO.getBonusId(),
				null,
				null,
				BCnProtocolState.getOpenStates());

		Set<BCcProtocolEO> protocolSet = new HashSet<>();
		for (BCcProtocolEO protocolEO : protocolList) {
			protocolSet.add(protocolEO);
			protocolCoreService.invalidateCurrentProtocolProfitabilityStudy(aSessionUser, aModificationContext, protocolEO.getProtocolId());
		}

		List<BCcProtocolRequestEO> protocolRequestList = protocolDAO.getProtocolRequestList(
				null,
				null,
				null,
				null,
				null,
				null,
				List.of(BCnProtocolRequestState.CREATED, BCnProtocolRequestState.INITIALIZATION, BCnProtocolRequestState.WAITING),
				Set.of(BCnProfitabilityStudyState.CREATED, BCnProfitabilityStudyState.IN_PROCESS, BCnProfitabilityStudyState.VALIDATED),
				null,
				null,
				aBonusEO.getBonusId());

		for (BCcProtocolRequestEO protocolRequestEO : protocolRequestList) {
			protocolSet.add(protocolRequestEO.getProtocol());
			protocolCoreService.invalidateCurrentProtocolRequestProfitabilityStudy(
					aSessionUser,
					aModificationContext,
					protocolRequestEO.getProtocolRequestId());
		}

		BCiBonusModificationResultOTO bonusModificationResultOTO = bonusTOHelper.fillBonusModificationResultOTO(
				new BCcgdBonusModificationResultOTO(),
				protocolSet);
		return bonusModificationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiBonusValidationResultOTO validateBonusAttributes(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aBonusId,
			BCcDataId aBonusOwnerAreaId,
			BCnBonusType aBonusType,
			BCnBonusState aBonusState) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketId, aMandantId);
		BCcBonusEO bonusEO = aBonusId == null ? null : bonusDAO.getBonus(aBonusId, LockMode.NONE);

		if (bonusEO != null) {
			if (!BCsObjectUtils.objectsEqual(marketMandantEO, bonusEO.getMarketMandant())) {
				throw new IllegalArgumentException(
						"Invalid bonus [" + aBonusId + "] context! It doesn't belong to the market [" + aMarketId + "] or the mandant [" + aMandantId
								+ "]!");
			}
		}

		BCiGeneralMarketMandantSecurityCondition bonusSecurityCondition = bonusSecurityResolver.resolveBonusSecurityCondition(
				sessionUser,
				true);
		validateMarketMandant(bonusSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		boolean success = true;
		String message = null;
		BCnPermissionLevel paymentDateFieldPermissionLevel = resolveBonusPaymentAndTotalAmountDateFieldsPermissionLevel(aBonusType);
		BCnPermissionLevel totalAmountFieldPermissionLevel = resolveBonusPaymentAndTotalAmountDateFieldsPermissionLevel(aBonusType);
		try {
			validateBonusType(aBonusType, bonusEO != null ? bonusEO.getTotalAmount() : null, bonusEO != null ? bonusEO.getPaymentDate() : null);
			if (aBonusState != null) {
				validateBonusState(bonusEO, aBonusOwnerAreaId, aBonusState);
			}
		}
		catch (BCxLocalizableException ex) {
			success = false;
			message = ex.getLocalizedMessage();
		}
		return bonusTOHelper.fillBonusValidationResultOTO(
				new BCcgdBonusValidationResultOTO(),
				success,
				message,
				paymentDateFieldPermissionLevel,
				totalAmountFieldPermissionLevel);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.VIEW_BONUS_CUSTOMER_RECIPIENT_DATA, paramName = BONUS_ID_PARAM_NAME)
	public BCiBonusCustomerRecipientDataOTO getBonusCustomerRecipientData(BCcDataId aBonusId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);

		BCnPermissionLevel bonusCustomerRecipientDataModificationPermissionLevel
				= bonusSecurityResolver.resolveBonusCustomerRecipientDataModificationPermissionLevel(sessionUser, aBonusId);
		BCnPermissionLevel bonusTripartiteSalesInclusionTypeFieldPermissionLevel = bonusSecurityResolver.resolveBonusTripartiteSalesInclusionTypeFieldPermissionLevel(
				sessionUser,
				aBonusId);
		BCnPermissionLevel bonusCustomerAddingPermissionLevel = resolveBonusCustomerAddingPermissionLevel(
				bonusEO,
				bonusCustomerRecipientDataModificationPermissionLevel);
		BCnPermissionLevel bonusProtocolAddingPermissionLevel = resolveBonusProtocolAddingPermissionLevel(
				bonusCustomerRecipientDataModificationPermissionLevel);

		List<BCiBonusCustomerItemOTO> bonusCustomerList = bonusEO.getBonusCustomerCollection().stream()
				.filter(e -> resolveIsEffectiveBonusCustomer(bonusEO, e))
				.map(e -> resolveBonusCustomerItem(e, e.getCustomer(), e.getBonus(), bonusCustomerRecipientDataModificationPermissionLevel))
				.collect(Collectors.toList());

		List<BCiBonusProtocolItemOTO> bonusProtocolList = bonusEO.getBonusProtocolCollection().stream()
				.map(e -> resolveBonusProtocolItem(e.getProtocol(), bonusCustomerRecipientDataModificationPermissionLevel))
				.collect(Collectors.toList());

		BCiBonusCustomerRecipientDataOTO bonusCustomerRecipientDataOTO = bonusTOHelper.fillBonusCustomerRecipientDataOTO(
				new BCcgdBonusCustomerRecipientDataOTO(),
				bonusEO,
				bonusCustomerList,
				bonusProtocolList,
				bonusTripartiteSalesInclusionTypeFieldPermissionLevel,
				bonusCustomerRecipientDataModificationPermissionLevel,
				bonusProtocolAddingPermissionLevel,
				bonusCustomerAddingPermissionLevel);
		return bonusCustomerRecipientDataOTO;
	}

	private BCnPermissionLevel resolveBonusCustomerAddingPermissionLevel(
			BCcBonusEO aBonusEO,
			BCnPermissionLevel aBonusCustomerRecipientDataModificationPermissionLevel) {
		if (!BCnPermissionLevel.ENABLED.equals(aBonusCustomerRecipientDataModificationPermissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return BCnBonusRecipientType.BROKER.equals(aBonusEO.getBonusRecipientType()) ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.HIDDEN;
	}

	private BCnPermissionLevel resolveBonusCustomerRemovalPermissionLevel(
			BCcBonusEO aBonusEO,
			BCcBonusCustomerEO aBonusCustomerEO,
			BCnPermissionLevel aBonusCustomerRecipientDataModificationPermissionLevel) {
		if (!BCnPermissionLevel.ENABLED.equals(aBonusCustomerRecipientDataModificationPermissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}
		if (aBonusCustomerEO != null && aBonusCustomerEO.isBonusRecipient()) {
			return BCnPermissionLevel.HIDDEN;
		}

		return BCnBonusRecipientType.BROKER.equals(aBonusEO.getBonusRecipientType()) ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.HIDDEN;
	}

	private BCnPermissionLevel resolveBonusProtocolAddingPermissionLevel(
			BCnPermissionLevel aBonusCustomerRecipientDataModificationPermissionLevel) {

		if (!BCnPermissionLevel.ENABLED.equals(aBonusCustomerRecipientDataModificationPermissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}
		return BCnPermissionLevel.ENABLED;
	}

	private BCnPermissionLevel resolveBonusProtocolRemovalPermissionLevel(
			BCnPermissionLevel aBonusCustomerRecipientDataModificationPermissionLevel) {

		if (!BCnPermissionLevel.ENABLED.equals(aBonusCustomerRecipientDataModificationPermissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}
		return BCnPermissionLevel.ENABLED;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.MODIFY_BONUS_CUSTOMER_RECIPIENT_DATA, paramName = "aChangedBonusCustomerRecipientDataITO.bonusId")
	@EntityLock(entityClass = BCcBonusEO.class, idParamName = "aChangedBonusCustomerRecipientDataITO.bonusId")
	public BCiBonusModificationResultOTO modifyBonusCustomerRecipientData(BCiChangedBonusCustomerRecipientDataITO aChangedBonusCustomerRecipientDataITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();

		/* Data loading */
		BCcBonusEO bonusEO = bonusDAO.getBonus(aChangedBonusCustomerRecipientDataITO.getBonusId(), LockMode.PESSIMISTIC_WRITE);
		bonusEO.setChangeTimestamp(aChangedBonusCustomerRecipientDataITO.getChangeTimestamp());

		boolean changed = updateBonusCustomerRecipientData(sessionUser, bonusEO, aChangedBonusCustomerRecipientDataITO);
		if (changed) {
			getExternalSystemNotifier().notifyExternalSystem(BCnExternalSystemNotificationType.BONUS_UPDATE, bonusEO.getBonusId());
		}

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);
		BCiBonusModificationResultOTO bonusModificationResultOTO = resolveBonusModificationResult(
				sessionUser,
				modificationContext,
				bonusEO,
				changed);
		return bonusModificationResultOTO;
	}

	private boolean updateBonusCustomerRecipientData(
			BCiSessionUser aSessionUser,
			BCcBonusEO aBonusEO,
			BCiChangedBonusCustomerRecipientDataITO aChangedBonusCustomerRecipientDataITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		Collection<BCcBonusCustomerEO> bonusCustomerCollection = aBonusEO.getBonusCustomerCollection();
		Collection<BCcBonusProtocolEO> bonusProtocolCollection = aBonusEO.getBonusProtocolCollection();

		Map<BCcDataId, BCcBonusCustomerEO> bonusCustomerMap = bonusCustomerCollection.stream()
				.filter(e -> resolveIsEffectiveBonusCustomer(aBonusEO, e))
				.collect(Collectors.toMap(e -> e.getCustomer().getCustomerId(), e -> e));
		Map<BCcDataId, BCcBonusProtocolEO> bonusProtocolMap = bonusProtocolCollection.stream()
				.collect(Collectors.toMap(e -> e.getProtocol().getProtocolId(), e -> e));

		List<BCcDataId> customerIdList = aChangedBonusCustomerRecipientDataITO.getCustomerIdList();
		List<BCcDataId> protocolIdList = aChangedBonusCustomerRecipientDataITO.getProtocolIdList();

		BCnPermissionLevel bonusCustomerRecipientDataModificationPermissionLevel
				= bonusSecurityResolver.resolveBonusCustomerRecipientDataModificationPermissionLevel(
				aSessionUser, aChangedBonusCustomerRecipientDataITO.getBonusId());

		BCnPermissionLevel bonusCustomerAddingPermissionLevel = resolveBonusCustomerAddingPermissionLevel(
				aBonusEO,
				bonusCustomerRecipientDataModificationPermissionLevel);
		BCnPermissionLevel bonusProtocolAddingPermissionLevel = resolveBonusProtocolAddingPermissionLevel(
				bonusCustomerRecipientDataModificationPermissionLevel);
		BCnPermissionLevel bonusProtocolRemovalPermissionLevel = resolveBonusProtocolRemovalPermissionLevel(
				bonusCustomerRecipientDataModificationPermissionLevel);

		/* Data Update */

		boolean changed = false;
		Set<BCcDataId> processedCustomerIdSet = new HashSet<>();
		for (BCcDataId customerId : customerIdList) {
			if (!processedCustomerIdSet.add(customerId)) {
				throw new IllegalArgumentException("The customer [" + customerId + "] is duplicate in the list!");
			}

			BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.NONE);
			BCcBonusCustomerEO bonusCustomerEO = bonusCustomerMap.remove(customerId);

			if (bonusCustomerEO == null) {
				changed = true;
				createBonusCustomerEO(aBonusEO, customerEO, false, bonusCustomerAddingPermissionLevel);
			}
		}
		for (BCcBonusCustomerEO bonusCustomerEO : bonusCustomerMap.values()) {  // remove the leftover bonusCustomerEOs
			BCnPermissionLevel bonusCustomerRemovalPermissionLevel = resolveBonusCustomerRemovalPermissionLevel(
					aBonusEO,
					bonusCustomerEO,
					bonusCustomerRecipientDataModificationPermissionLevel);
			if (!BCnPermissionLevel.ENABLED.equals(bonusCustomerRemovalPermissionLevel)) {
				throw new IllegalArgumentException(
						"The customer [" + bonusCustomerEO.getCustomer().getCustomerId() + "] can't be removed from the bonus ["
								+ aBonusEO.getBonusId() + "]!");
			}
			changed = true;
			bonusDAO.deleteBonusCustomer(bonusCustomerEO);
		}

		Set<BCcDataId> processedProtocolIdSet = new HashSet<>();
		for (BCcDataId protocolId : protocolIdList) {
			if (!processedProtocolIdSet.add(protocolId)) {
				throw new IllegalArgumentException("The protocol [" + protocolId + "] is duplicate in the list!");
			}

			BCcProtocolEO protocolEO = protocolDAO.getProtocol(protocolId, LockMode.NONE);

			BCcBonusProtocolEO bonusProtocolEO = bonusProtocolMap.remove(protocolId);

			if (bonusProtocolEO == null) {
				changed = true;
				validateProtocol(protocolEO, aBonusEO, processedCustomerIdSet, bonusProtocolAddingPermissionLevel);

				bonusProtocolEO = new BCcBonusProtocolEO();
				bonusProtocolEO.setBonus(aBonusEO);
				bonusProtocolEO.setProtocol(protocolEO);
				bonusDAO.insertBonusProtocol(bonusProtocolEO);
			}
		}
		for (BCcBonusProtocolEO bonusProtocolEO : bonusProtocolMap.values()) { // remove the leftover bonusProtocolEOs
			if (!BCnPermissionLevel.ENABLED.equals(bonusProtocolRemovalPermissionLevel)) {
				throw new IllegalArgumentException(
						"The protocol [" + bonusProtocolEO.getProtocol().getProtocolId() + "] can't be removed from the bonus ["
								+ aBonusEO.getBonusId() + "]!");
			}
			changed = true;
			bonusDAO.deleteBonusProtocol(bonusProtocolEO);
		}

		changed = validateAndUpdateValue(
				aChangedBonusCustomerRecipientDataITO.getTripartiteSalesInclusionType(),
				aBonusEO.getTripartiteSalesInclusionType(),
				!BCcgMetadata.DBO_BONUS_ENTITY.TRIPARTITE_SALES_INCLUSION_TYPE_NULLABLE,
				() -> bonusSecurityResolver.resolveBonusTripartiteSalesInclusionTypeFieldPermissionLevel(aSessionUser, aBonusEO.getBonusId()),
				BCcgFacadeTOMetadata.BONUS_CUSTOMER_BONUS_CUSTOMER_RECIPIENT_DATA_OTO.TRIPARTITE_SALES_INCLUSION_TYPE,
				aBonusEO::setTripartiteSalesInclusionType,
				changed);
		return changed;
	}

	/**
	 * Validates customer
	 *
	 * @param aCustomerEO the customer
	 * @param aBonusEO the bonus
	 * @param aBonusCustomerAddingPermissionLevel the permission level
	 */
	private void validateCustomer(
			BCcCustomerEO aCustomerEO,
			BCcBonusEO aBonusEO,
			BCnPermissionLevel aBonusCustomerAddingPermissionLevel) {

		if (!BCnPermissionLevel.ENABLED.equals(aBonusCustomerAddingPermissionLevel)) {
			throw new IllegalArgumentException(
					"The customer [" + aCustomerEO.getCustomerId() + "] can't be added to the bonus [" + aBonusEO.getBonusId() + "]!");
		}

		if (!BCsObjectUtils.objectsEqual(aCustomerEO.getMarket(), aBonusEO.getMarket())) {
			throw new IllegalArgumentException(
					"The customer [" + aCustomerEO.getCustomerId() + "] doesn't belong to the same market context as the bonus ["
							+ aBonusEO.getBonusId() + "]!");
		}

		BCnCustomerCareType customerCareType = aCustomerEO.getCustomerCareType();
		BCnBonusPerimeter bonusPerimeter = aBonusEO.getBonusPerimeter();
		if (BCnCustomerCareType.DEALER.equals(customerCareType) != BCnBonusPerimeter.LOCAL.equals(bonusPerimeter)) {
			throw new IllegalArgumentException("The customer care type [" + customerCareType + "] of customer ["
					+ aCustomerEO.getCustomerId() + "] is invalid!");
		}

		BCnBonusRecipientType bonusRecipientType = aBonusEO.getBonusRecipientType();
		if (BCnBonusRecipientType.LEASER.equals(bonusRecipientType) && !aCustomerEO.isLeaser()) {
			throw new IllegalArgumentException("The customer [" + aCustomerEO.getCustomerId() + "] must be leaser!");
		}
		else if (BCnBonusRecipientType.CUSTOMER.equals(bonusRecipientType) && aCustomerEO.isLeaser()) {
			throw new IllegalArgumentException("The customer [" + aCustomerEO.getCustomerId() + "] can not be leaser!");
		}

	}

	/**
	 * Validates protocol
	 *
	 * @param aProtocolEO the protocol
	 * @param aBonusEO the bonus
	 * @param aCustomerIdCollection collection of customer IDs
	 * @param aBonusProtocolAddingPermissionLevel the permission level
	 */
	private void validateProtocol(
			BCcProtocolEO aProtocolEO,
			BCcBonusEO aBonusEO,
			Collection<BCcDataId> aCustomerIdCollection,
			BCnPermissionLevel aBonusProtocolAddingPermissionLevel) {

		if (!BCnPermissionLevel.ENABLED.equals(aBonusProtocolAddingPermissionLevel)) {
			throw new IllegalArgumentException(
					"The protocol [" + aProtocolEO.getProtocolId() + "] can't be added to the bonus [" + aBonusEO.getBonusId() + "]!");
		}

		if (!BCsObjectUtils.objectsEqual(
				aProtocolEO.getProtocolBaseCondition().getProtocolType().getMarketMandant(),
				aBonusEO.getMarketMandant())) {
			throw new IllegalArgumentException(
					"The protocol [" + aProtocolEO.getProtocolId() + "] doesn't belong to the same market-mandant context as the bonus ["
							+ aBonusEO.getBonusId() + "]!");
		}

		BCcCustomerEO customerEO = aProtocolEO.getCustomer();
		if (!aCustomerIdCollection.contains(customerEO.getCustomerId())) {
			BCcCustomerEO masterCustomerEO = customerEO.getMasterCustomer();
			if (masterCustomerEO == null || !aCustomerIdCollection.contains(masterCustomerEO.getCustomerId())) {
				throw new IllegalArgumentException(
						"The protocol [" + aProtocolEO.getProtocolId()
								+ "] has a customer that doesn't belong to the customer collection of the bonus ["
								+ aBonusEO.getBonusId() + "]!");
			}
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.MODIFY_BONUS_CUSTOMER_RECIPIENT_DATA, paramName = BONUS_ID_PARAM_NAME)
	public BCiBonusCustomerItemOTO getBonusCustomerItemForNewCustomer(BCcDataId aBonusId, BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);
		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCnPermissionLevel dataModificationPermissionLevel = bonusSecurityResolver.resolveBonusCustomerRecipientDataModificationPermissionLevel(
				sessionUser,
				aBonusId);

		BCiBonusCustomerItemOTO bonusCustomerItemOTO = resolveBonusCustomerItem(null, customerEO, bonusEO, dataModificationPermissionLevel);
		return bonusCustomerItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.MODIFY_BONUS_CUSTOMER_RECIPIENT_DATA, paramName = BONUS_ID_PARAM_NAME)
	public BCiBonusProtocolItemOTO getBonusProtocolItemForNewProtocol(BCcDataId aBonusId, BCcDataId aProtocolId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		BCnPermissionLevel dataModificationPermissionLevel = bonusSecurityResolver.resolveBonusCustomerRecipientDataModificationPermissionLevel(
				sessionUser,
				aBonusId);

		BCiBonusProtocolItemOTO bonusProtocolItemOTO = resolveBonusProtocolItem(protocolEO, dataModificationPermissionLevel);
		return bonusProtocolItemOTO;
	}

	private BCiBonusCustomerItemOTO resolveBonusCustomerItem(
			BCcBonusCustomerEO aBonusCustomerEO,
			BCcCustomerEO aCustomerEO,
			BCcBonusEO aBonusEO,
			BCnPermissionLevel aBonusCustomerRecipientDataModificationPermissionLevel) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcDataId ownerUserId = customerCoreService.resolveCustomerOwner(aCustomerEO.getCustomerId(), aBonusEO.getMandantId());
		BCcUserEO ownerUserEO = ownerUserId != null ? systemDAO.getUser(ownerUserId, LockMode.NONE) : null;

		BCnPermissionLevel bonusCustomerRemovalPermissionLevel = resolveBonusCustomerRemovalPermissionLevel(
				aBonusEO,
				aBonusCustomerEO,
				aBonusCustomerRecipientDataModificationPermissionLevel);

		BCiBonusCustomerItemOTO bonusCustomerItemOTO = bonusTOHelper.fillBonusCustomerItemOTO(
				new BCcgdBonusCustomerItemOTO(),
				aCustomerEO,
				ownerUserEO == null ? null : ownerUserEO.getUsername(),
				bonusCustomerRemovalPermissionLevel);
		return bonusCustomerItemOTO;
	}

	private BCiBonusProtocolItemOTO resolveBonusProtocolItem(
			BCcProtocolEO aProtocolEO,
			BCnPermissionLevel aBonusCustomerRecipientDataModificationPermissionLevel) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcDataId ownerUserId = protocolCoreService.resolveProtocolOwner(aProtocolEO.getProtocolId());
		BCcUserEO ownerUserEO = ownerUserId != null ? systemDAO.getUser(ownerUserId, LockMode.NONE) : null;

		BCnPermissionLevel bonusProtocolRemovalPermissionLevel = resolveBonusProtocolRemovalPermissionLevel(
				aBonusCustomerRecipientDataModificationPermissionLevel);

		BCiBonusProtocolItemOTO bonusProtocolItemOTO = bonusTOHelper.fillBonusProtocolItemOTO(
				new BCcgdBonusProtocolItemOTO(),
				aProtocolEO,
				ownerUserEO == null ? null : ownerUserEO.getUsername(),
				bonusProtocolRemovalPermissionLevel);
		return bonusProtocolItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.VIEW_BONUS_CONFIGURATION_DATA, paramName = BONUS_ID_PARAM_NAME)
	public BCiBonusConfigurationDataOTO getBonusConfigurationData(BCcDataId aBonusId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);

		List<BCcBonusLevelEO> bonusLevelEOList = bonusEO.getBonusLevelCollection().stream()
				.sorted(Comparator.comparing(BCcBonusLevelEO::getVolumeFrom))
				.collect(Collectors.toList());

		List<BCiBonusLevelOTO> bonusLevelList = IntStream.range(0, bonusLevelEOList.size())
				.mapToObj(i -> {
					Integer volumeTo = resolveVolumeToForTO(bonusLevelEOList.get(i).getVolumeTo());
					return bonusTOHelper.fillBonusLevelOTO(new BCcgdBonusLevelOTO(), bonusLevelEOList.get(i), i + 1, volumeTo);
				})
				.collect(Collectors.toList());

		/* HPTASK vojtech.foret 10.08.2021 15:04 compute currentVolume */
		BigDecimal currentVolume = BigDecimal.ZERO;
		String currentBonusLevelName = bonusLevelList.stream()
				.filter(bl -> currentVolume.compareTo(BigDecimal.valueOf(bl.getVolumeFrom())) >= 0)
				.filter(bl -> currentVolume.compareTo(BigDecimal.valueOf(bl.getVolumeTo())) <= 0)
				.findAny()
				.map(BCiBonusLevelOTO::getBonusLevelName)
				.orElse(null);

		Map<String, BigDecimal> bonusValueMap = resolveBonusLevelMap(bonusLevelList);

		BCnPermissionLevel bonusConfigurationDataModificationPermissionLevel
				= bonusSecurityResolver.resolveBonusConfigurationDataModificationPermissionLevel(sessionUser, aBonusId);

		BCnPermissionLevel currentPaidVolumeFieldPermissionLevel
				= bonusSecurityResolver.resolveCurrentPaidVolumeFieldPermissionLevel(sessionUser, aBonusId);
		BCnPermissionLevel pricePerCarFieldPermissionLevel
				= bonusSecurityResolver.resolvePricePerCarFieldPermissionLevel(sessionUser, aBonusId, null);
		BCnPermissionLevel bonusCarModelListFieldPermissionLevel
				= bonusSecurityResolver.resolveBonusCarModelListFieldPermissionLevel(sessionUser, aBonusId, null);
		BCnPermissionLevel bonusCarModelAddingPermissionLevel = resolveBonusCarModelAddingPermissionLevel(bonusCarModelListFieldPermissionLevel);
		BCnPermissionLevel bonusCarModelRemovalPermissionLevel = resolveBonusCarModelRemovalPermissionLevel(
				bonusCarModelListFieldPermissionLevel);

		List<BCiBonusCarModelItemOTO> bonusCarModelList = bonusEO.getBonusCarModelCollection().stream()
				.filter(e -> !e.isDeleted())
				.map(bcm -> {
					BCcExternalCarLineEO carLineEO = carModelTOResolver.resolveExternalCarLine(bcm.getCarModel());

					return bonusTOHelper.fillBonusCarModelItemOTO(
							new BCcgdBonusCarModelItemOTO(),
							bcm,
							carLineEO == null ? null : carLineEO.getCarLineName(),
							bonusValueMap,
							bonusCarModelRemovalPermissionLevel);
				})
				.collect(Collectors.toList());

		BCnBonusValueType bonusValueType = resolveBonusValueType(bonusEO.getBonusCalculationType());

		BCiBonusConfigurationDataOTO bonusConfigurationDataOTO = bonusTOHelper.fillBonusConfigurationDataOTO(
				new BCcgdBonusConfigurationDataOTO(),
				bonusEO,
				bonusLevelList,
				currentBonusLevelName,
				bonusCarModelList,
				bonusValueType,
				bonusConfigurationDataModificationPermissionLevel,
				bonusCarModelAddingPermissionLevel,
				currentPaidVolumeFieldPermissionLevel,
				pricePerCarFieldPermissionLevel,
				bonusCarModelListFieldPermissionLevel);
		return bonusConfigurationDataOTO;
	}

	private Map<String, BigDecimal> resolveBonusLevelMap(List<? extends BCiBonusLevelTO> aBonusLevelList) {
		Map<String, BigDecimal> bonusValueMap = new HashMap<>();
		aBonusLevelList.forEach((e) -> bonusValueMap.put(e.getBonusLevelIdent(), e.getBonusValue()));
		return bonusValueMap;
	}

	private BCnPermissionLevel resolveBonusCarModelRemovalPermissionLevel(BCnPermissionLevel aBonusCarModelListViewingPermissionLevel) {
		return BCnPermissionLevel.HIDDEN.equals(aBonusCarModelListViewingPermissionLevel)
				? BCnPermissionLevel.ENABLED
				: aBonusCarModelListViewingPermissionLevel;
	}

	private BCnPermissionLevel resolveBonusCarModelAddingPermissionLevel(BCnPermissionLevel aBonusCarModelListViewingPermissionLevel) {
		return aBonusCarModelListViewingPermissionLevel;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.MODIFY_BONUS_CONFIGURATION_DATA, paramName = "aChangedBonusConfigurationDataITO.bonusId")
	@EntityLock(entityClass = BCcBonusEO.class, idParamName = "aChangedBonusConfigurationDataITO.bonusId")
	public BCiBonusModificationResultOTO modifyBonusConfigurationData(BCiChangedBonusConfigurationDataITO aChangedBonusConfigurationDataITO) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();

		BCcBonusEO bonusEO = bonusDAO.getBonus(aChangedBonusConfigurationDataITO.getBonusId(), LockMode.PESSIMISTIC_WRITE);

		bonusEO.setChangeTimestamp(aChangedBonusConfigurationDataITO.getChangeTimestamp());

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);
		boolean changed = updateBonusConfigurationData(sessionUser, modificationContext, bonusEO, aChangedBonusConfigurationDataITO);

		BCiBonusModificationResultOTO bonusModificationResultOTO = resolveBonusModificationResult(
				sessionUser,
				modificationContext,
				bonusEO,
				changed);
		return bonusModificationResultOTO;
	}

	private boolean updateBonusConfigurationData(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext, BCcBonusEO aBonusEO,
			BCiChangedBonusConfigurationDataITO aBonusITO) {

		List<BCnBonusCalculationType> availableCalculationTypeList = resolveAvailableCalculationTypeList(aBonusEO.getBonusType());

		if (!availableCalculationTypeList.contains(aBonusITO.getBonusCalculationType())) {
			throw new IllegalStateException("Invalid calculation type for the given bonus type");
		}

		boolean changed = validateAndUpdateValue(
				aBonusITO.getBonusCalculationType(),
				aBonusEO.getBonusCalculationType(),
				!BCcgMetadata.DBO_BONUS_ENTITY.BONUS_CALCULATION_TYPE_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.BONUS_CONFIGURATION_BONUS_CONFIGURATION_DATA_OTO.BONUS_CALCULATION_TYPE,
				aBonusEO::setBonusCalculationType,
				false);

		BCnPermissionLevel pricePerCarFieldPermissionLevel = bonusSecurityResolver.resolvePricePerCarFieldPermissionLevel(
				aSessionUser,
				aBonusEO.getBonusId(),
				aBonusITO.getBonusCalculationType());
		if (BCnPermissionLevel.HIDDEN.equals(pricePerCarFieldPermissionLevel) && aBonusITO.getPricePerCar() != null) {
			throw new IllegalArgumentException("Price per car must be null!");
		}

		changed = validateAndUpdateValue(
				aBonusITO.getPricePerCar(),
				aBonusEO.getPricePerCar(),
				!BCcgMetadata.DBO_BONUS_ENTITY.PRICE_PER_CAR_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.BONUS_CONFIGURATION_BONUS_CONFIGURATION_DATA_OTO.PRICE_PER_CAR,
				aBonusEO::setPricePerCar,
				changed);

		changed = validateAndUpdateValue(
				aBonusITO.getTotalTargetVolume(),
				aBonusEO.getTotalTargetVolume(),
				!BCcgMetadata.DBO_BONUS_ENTITY.TOTAL_TARGET_VOLUME_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.BONUS_CONFIGURATION_BONUS_CONFIGURATION_DATA_OTO.TOTAL_TARGET_VOLUME,
				aBonusEO::setTotalTargetVolume,
				changed);

		changed = updateBonusLevels(aBonusEO, aBonusITO.getBonusLevelList()) || changed;
		changed = updateBonusCarModels(aSessionUser, aBonusEO, aBonusITO.getBonusCarModelList()) || changed;

		if (changed) {
			notifyBonusDataChange(aModificationContext, aBonusEO);

			BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
			bonusDAO.flush();
			bonusCoreService.validateBonusCarModels(aBonusEO.getBonusId());
		}
		return changed;
	}

	private void notifyBonusDataChange(BCcDataModificationContext aDataModificationContext, BCcBonusEO aBonusEO) {

		aBonusEO.setChangedBy(aDataModificationContext.getModificationUser());
		aBonusEO.setChangedAt(aDataModificationContext.getModificationDate());
		aBonusEO.setBonusSaleEvaluationUpdateRequired(true);
		aBonusEO.setBonusPaymentUpdateRequired(true);

		getExternalSystemNotifier().notifyExternalSystem(BCnExternalSystemNotificationType.BONUS_UPDATE, aBonusEO.getBonusId());
	}

	private boolean updateBonusLevels(BCcBonusEO aBonusEO, List<BCiBonusLevelITO> aBonusLevelList) {

		validateBonusLevels(aBonusLevelList);

		boolean changed = false;

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();

		Collection<BCcBonusLevelEO> bonusLevelCollection = aBonusEO.getBonusLevelCollection();

		Map<BCcDataId, BCcBonusLevelEO> bonusLevelMap = bonusLevelCollection.stream()
				.collect(Collectors.toMap(
						BCcBonusLevelEO::getBonusLevelId,
						Function.identity()
				));

		for (BCiBonusLevelITO bonusLevelITO : aBonusLevelList) {
			BCcDataId bonusLevelId = bonusLevelITO.getBonusLevelId();
			if (bonusLevelId == null) {

				BCcBonusLevelEO bonusLevelEO = new BCcBonusLevelEO();
				bonusLevelEO.setBonus(aBonusEO);
				updateBonusLevel(bonusLevelEO, bonusLevelITO);
				bonusDAO.insertBonusLevel(bonusLevelEO);

				changed = true;
			}
			else {
				BCcBonusLevelEO bonusLevelEO = bonusLevelMap.remove(bonusLevelId);
				if (bonusLevelEO == null) {
					throw new IllegalStateException("Bonus level [" + bonusLevelId + "] not found!");
				}
				changed = updateBonusLevel(bonusLevelEO, bonusLevelITO) || changed;
			}
		}

		for (BCcBonusLevelEO bonusLevelEO : bonusLevelMap.values()) {
			bonusDAO.deleteBonusLevel(bonusLevelEO);
			changed = true;
		}

		return changed;
	}

	private void validateBonusLevels(List<BCiBonusLevelITO> aBonusLevelList) {

		if (aBonusLevelList.isEmpty()) {
			throw new IllegalArgumentException("At least one bonus level has to be added");
		}

		if (aBonusLevelList.size() > BCsCommonConsts.MAXIMAL_BONUS_LEVEL_COUNT) {
			throw new IllegalArgumentException("Maximum of " + BCsCommonConsts.MAXIMAL_BONUS_LEVEL_COUNT + " bonus levels can be added");
		}

		List<BCiBonusLevelITO> bonusLevelList = aBonusLevelList.stream()
				.sorted(Comparator.comparing(BCiBonusLevelITO::getVolumeFrom))
				.collect(Collectors.toList());

		for (int i = 0; i < bonusLevelList.size() - 1; i++) {
			BCiBonusLevelITO bonusLevelITO = bonusLevelList.get(i);
			BCiBonusLevelITO nextBonusLevelITO = bonusLevelList.get(i + 1);

			if (bonusLevelITO.getVolumeTo() == null) {
				throw new IllegalArgumentException("Only the last bonus level's volumeTo value can be empty");
			}

			if (bonusLevelITO.getVolumeFrom() > bonusLevelITO.getVolumeTo()) {
				throw new IllegalArgumentException("Bonus Level's volumeTo has to be higher or equal than volumeFrom");
			}

			if (!bonusLevelITO.getVolumeTo().equals(nextBonusLevelITO.getVolumeFrom() - 1)) {
				throw new IllegalArgumentException("Bonus Level's volumeFrom has to be 1 higher than previous level's volumeTo");
			}
		}

		if (bonusLevelList.get(bonusLevelList.size() - 1).getVolumeTo() != null) {
			throw new IllegalArgumentException("The last bonus level's volumeTo value has to be empty");
		}

	}

	private boolean updateBonusLevel(BCcBonusLevelEO aBonusLevelEO, BCiBonusLevelITO aBonusLevelITO) {

		boolean changed = updateValue(
				aBonusLevelITO.getBonusValue(),
				aBonusLevelEO.getBonusValue(),
				aBonusLevelEO::setBonusValue,
				false);

		changed = updateValue(
				aBonusLevelITO.getVolumeFrom(),
				aBonusLevelEO.getVolumeFrom(),
				aBonusLevelEO::setVolumeFrom,
				changed);

		int volumeTo = resolveVolumeToForDatabase(aBonusLevelITO.getVolumeTo());

		changed = updateValue(
				volumeTo,
				aBonusLevelEO.getVolumeTo(),
				aBonusLevelEO::setVolumeTo,
				changed);

		return changed;
	}

	private int resolveVolumeToForDatabase(Integer aVolumeTo) {
		return aVolumeTo == null ? BCsCommonConsts.BONUS_LEVEL_OPEN_END_VOLUME_TO : aVolumeTo;
	}

	private Integer resolveVolumeToForTO(int aVolumeTo) {
		return aVolumeTo == BCsCommonConsts.BONUS_LEVEL_OPEN_END_VOLUME_TO ? null : aVolumeTo;
	}

	private boolean updateBonusCarModels(BCiSessionUser aSessionUser, BCcBonusEO aBonusEO, List<BCiBonusCarModelItemITO> aBonusCarModelList) {

		boolean changed = false;

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();

		Collection<BCcBonusCarModelEO> bonusCarModelCollection = aBonusEO.getBonusCarModelCollection();
		Map<BCcDataId, BCcBonusCarModelEO> bonusCarModelMap = bonusCarModelCollection.stream()
				.collect(Collectors.toMap(
						a -> a.getCarModel().getCarModelId(),
						Function.identity()
				));

		BCnPermissionLevel bonusCarModelListFieldPermissionLevel = bonusSecurityResolver.resolveBonusCarModelListFieldPermissionLevel(
				aSessionUser,
				aBonusEO.getBonusId(),
				null);

		if (!BCnPermissionLevel.ENABLED.equals(bonusCarModelListFieldPermissionLevel) && !aBonusCarModelList.isEmpty()) {
			throw new IllegalArgumentException("Car models are not supported");
		}

		//BCnPermissionLevel bonusCarModelAddingPermissionLevel = resolveBonusCarModelAddingPermissionLevel(bonusCarModelListFieldPermissionLevel);
		BCnPermissionLevel bonusCarModelRemovalPermissionLevel = resolveBonusCarModelRemovalPermissionLevel(
				bonusCarModelListFieldPermissionLevel);

		for (BCiBonusCarModelItemITO bonusCarModelITO : aBonusCarModelList) {
			BCcBonusCarModelEO bonusCarModelEO = bonusCarModelMap.remove(bonusCarModelITO.getCarModelId());

			boolean bonusCarModelChanged;
			if (bonusCarModelEO == null) {
//				if (!BCnPermissionLevel.ENABLED.equals(bonusCarModelAddingPermissionLevel)) {
//					throw new IllegalArgumentException("Car models can not be added");
//				}

				BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
				BCcCarModelEO carModelEO = carModelDAO.getCarModel(bonusCarModelITO.getCarModelId(), LockMode.NONE);

				BCcMonthYear monthYear = BCsDateTimeUtils.createMonthYearOfDate(
						aBonusEO.getValidSince(),
						aSessionUser.getCurrentTimeZone(),
						aSessionUser.getCurrentLocale());

				String bonusCarModelCode = getBusinessCodeGeneratorProvider().generateBonusCarModelCode(
						aBonusEO.getMarketMandant().getMarketMandantId(),
						monthYear.getYear(),
						monthYear.getMonth());

				BCsFacadeValidationUtils.validateMarketMandantContext(aBonusEO.getMarketMandant(), carModelEO);

				bonusCarModelEO = new BCcBonusCarModelEO();
				bonusCarModelEO.setBonus(aBonusEO);
				bonusCarModelEO.setBonusCarModelCode(bonusCarModelCode);
				bonusCarModelEO.setCarModel(carModelEO);

				updateBonusCarModel(bonusCarModelEO, bonusCarModelITO.getTargetVolume(), false);
				bonusDAO.insertBonusCarModel(bonusCarModelEO);

				bonusCarModelChanged = true;
			}
			else {
				bonusCarModelChanged = updateBonusCarModel(bonusCarModelEO, bonusCarModelITO.getTargetVolume(), false);
			}
			changed = changed || bonusCarModelChanged;

			if (bonusCarModelChanged) {
				getExternalSystemNotifier().notifyExternalSystem(
						BCnExternalSystemNotificationType.BONUS_CAR_MODEL_UPDATE,
						bonusCarModelEO.getBonusCarModelId());
			}
		}

		for (BCcBonusCarModelEO bonusCarModelEO : bonusCarModelMap.values()) {
			if (bonusCarModelEO.isDeleted()) {
				continue;
			}

			if (!BCnPermissionLevel.ENABLED.equals(bonusCarModelRemovalPermissionLevel)) {
				throw new IllegalArgumentException("Car models can not be removed");
			}

			changed = true;
			if (BCsCommonDaoUtils.isDataExported(bonusCarModelEO.getExternalBonusCarModelCollection())) {
				boolean bonusCarModelChanged = updateBonusCarModel(bonusCarModelEO, bonusCarModelEO.getTargetVolume(), true);
				if (bonusCarModelChanged) {
					getExternalSystemNotifier().notifyExternalSystem(
							BCnExternalSystemNotificationType.BONUS_CAR_MODEL_UPDATE,
							bonusCarModelEO.getBonusCarModelId());
				}
			}
			else {
				bonusDAO.deleteBonusCarModel(bonusCarModelEO);
			}

		}

		return changed;
	}

	private boolean updateBonusCarModel(BCcBonusCarModelEO aBonusCarModelEO, Integer aTargetVolume, boolean aIsDeleted) {

		boolean changed = updateValue(
				aTargetVolume,
				aBonusCarModelEO.getTargetVolume(),
				aBonusCarModelEO::setTargetVolume,
				false);
		changed = updateValue(
				aIsDeleted,
				aBonusCarModelEO.isDeleted(),
				aBonusCarModelEO::setDeleted,
				changed);

		return changed;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.MODIFY_BONUS_CONFIGURATION_DATA, paramName = BONUS_ID_PARAM_NAME)
	public BCiBonusConfigurationValidationResultOTO validateBonusConfigurationAttributes(
			BCcDataId aBonusId,
			BCnBonusCalculationType aBonusCalculationType) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);

		List<BCnBonusCalculationType> availableCalculationTypeList = resolveAvailableCalculationTypeList(bonusEO.getBonusType());

		boolean success;
		String message;
		if (availableCalculationTypeList.contains(aBonusCalculationType)) {
			success = true;
			message = null;
		}
		else {
			success = false;
			/* HPTASK simon.kohout 30.08.2021 17:02 localized msg */
			message = "Calculation type unavailable for given bonus type";
		}

		BCnBonusValueType bonusValueType = resolveBonusValueType(aBonusCalculationType);

		BCnPermissionLevel viewBonusCarModelListPermissionLevel = bonusSecurityResolver.resolveBonusCarModelListFieldPermissionLevel(
				sessionUser,
				aBonusId,
				aBonusCalculationType);
		BCnPermissionLevel currentPaidVolumeFieldPermissionLevel = bonusSecurityResolver.resolveCurrentPaidVolumeFieldPermissionLevel(
				sessionUser,
				aBonusId);
		BCnPermissionLevel pricePerCarFieldPermissionLevel = bonusSecurityResolver.resolvePricePerCarFieldPermissionLevel(
				sessionUser,
				aBonusId,
				aBonusCalculationType);

		BCiBonusConfigurationValidationResultOTO bonusConfigurationValidationResultOTO = bonusTOHelper.fillBonusConfigurationValidationResultOTO(
				new BCcgdBonusConfigurationValidationResultOTO(),
				success,
				message,
				bonusValueType,
				viewBonusCarModelListPermissionLevel,
				currentPaidVolumeFieldPermissionLevel,
				pricePerCarFieldPermissionLevel);

		return bonusConfigurationValidationResultOTO;
	}

	private BCnBonusValueType resolveBonusValueType(BCnBonusCalculationType aBonusCalculationType) {
		if (BCnBonusCalculationType.SOLD_PRICE_PERCENTAGE.equals(aBonusCalculationType)
				|| BCnBonusCalculationType.PRICE_PERCENTAGE.equals(aBonusCalculationType)) {

			return BCnBonusValueType.PERCENTAGE;
		}
		else {
			return BCnBonusValueType.AMOUNT;
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.MODIFY_BONUS_CONFIGURATION_DATA, paramName = BONUS_ID_PARAM_NAME)
	public BCiBonusLevelOTO getBonusLevelForNew(BCcDataId aBonusId, Integer aMaxBonusLevel) {
		BCiBonusLevelOTO bonusLevelOTO = bonusTOHelper.fillBonusLevelOTOForNew(new BCcgdBonusLevelOTO(), aMaxBonusLevel + 1);
		return bonusLevelOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.MODIFY_BONUS_CONFIGURATION_DATA, paramName = BONUS_ID_PARAM_NAME)
	public BCiBonusCarModelAdditionResultOTO getBonusCarModelItemForNewCarModel(
			BCcDataId aBonusId,
			BCcDataId aCarModelId,
			List<BCiBonusLevelITO> aBonusLevelList,
			List<BCcDataId> aCarModelIdList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);
		BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);

		List<BCcDataId> carModelIdList = new ArrayList<>(aCarModelIdList);
		carModelIdList.add(carModelEO.getCarModelId());
		bonusCoreService.validateBonusCarModels(bonusEO.getBonusId(), carModelIdList);

		boolean relevantCarModel = bonusCoreService.resolveIsBonusCarModelRelevant(bonusEO.getBonusId(), carModelEO.getCarModelId());

		Map<String, BigDecimal> bonusValueMap = resolveBonusLevelMap(aBonusLevelList);
		BCcExternalCarLineEO carLineEO = carModelTOResolver.resolveExternalCarLine(carModelEO);

		BCiBonusCarModelItemOTO bonusCarModelItemOTO = bonusTOHelper.fillBonusCarModelItemOTOForNewCarModel(
				new BCcgdBonusCarModelItemOTO(),
				bonusEO,
				carModelEO,
				carLineEO == null ? null : carLineEO.getCarLineName(),
				bonusValueMap,
				BCnPermissionLevel.ENABLED);

		BCigdBonusCarModelAdditionResultOTO bonusCarModelAdditionResultOTO = bonusTOHelper.fillBonusCarModelAdditionResultOTO(
				new BCcgdBonusCarModelAdditionResultOTO(),
				bonusCarModelItemOTO,
				relevantCarModel);

		return bonusCarModelAdditionResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.MODIFY_BONUS_CONFIGURATION_DATA, paramName = BONUS_ID_PARAM_NAME)
	public List<BCiAvailableBonusCarModelOTO> getAvailableBonusCarModelList(
			BCcDataId aBonusId,
			String aSearchPattern,
			List<BCcDataId> aExcludedCarModelIdList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);

		List<BCcCarModelEO> carModelList = carModelDAO.getCarModelList(
				bonusEO.getMarketMandantId(),
				null,
				null,
				List.of(BCnCarModelType.MANUAL, BCnCarModelType.IMPORT),
				null,
				null,
				null, aExcludedCarModelIdList,
				aSearchPattern);

		Set<BCcDataId> carModelIdSet = bonusEO.getBonusProtocolCollection().stream()
				.map(BCcBonusProtocolEO::getProtocol)
				.flatMap(p -> p.getProtocolCarModelCollection().stream()
						.filter(e -> !e.isDeleted()))
				.map(BCcProtocolCarModelEO::getProtocolBaseConditionCarModel)
				.map(BCcProtocolBaseConditionCarModelEO::getCarModel)
				.map(BCcCarModelEO::getCarModelId)
				.collect(Collectors.toSet());

		List<BCiAvailableBonusCarModelOTO> availableBonusCarModelOTOList = carModelList.stream()
				.map(carModelEO -> bonusTOHelper.fillAvailableBonusCarModelOTO(
						new BCcgdAvailableBonusCarModelOTO(),
						carModelEO,
						carModelIdSet.contains(carModelEO.getCarModelId())))
				.sorted(Comparator.comparing(BCiAvailableBonusCarModelOTO::isBonusProtocolCarModel).reversed()
						.thenComparing(BCiKeyValueOTO::getText))
				.collect(Collectors.toList());

		return availableBonusCarModelOTOList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.VIEW_BONUS_EXCLUSIONS_DATA, paramName = BONUS_ID_PARAM_NAME)
	public BCiBonusExclusionsDataOTO getBonusExclusionsData(BCcDataId aBonusId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);

		BCiCarUtilizationExclusionConditionOTO carUtilizationExclusionConditionOTO = null;
		BCiCustomerExclusionConditionOTO customerExclusionConditionOTO = null;
		BCiCustomerSubsidiaryExclusionConditionOTO customerSubsidiaryExclusionConditionOTO = null;
		BCiLeaserExclusionConditionOTO leaserExclusionConditionOTO = null;
		BCiCarModelExclusionConditionOTO carModelExclusionConditionOTO = null;

		BCnPermissionLevel bonusExclusionsDataModificationPermissionLevel
				= bonusSecurityResolver.resolveBonusExclusionsDataModificationPermissionLevel(sessionUser, aBonusId);

		Map<BCnBonusExclusionConditionType, BCcBonusExclusionEO> bonusExclusionMap = bonusEO.getBonusExclusionCollection().stream()
				.collect(Collectors.toMap(BCcBonusExclusionEO::getBonusExclusionConditionType, e -> e, (aExisting, aReplacement) -> {
							throw new IllegalStateException("There can not be multiple exclusion conditions of the same type!");
						}
				));

		for (BCnBonusExclusionConditionType bonusExclusionConditionType : BCnBonusExclusionConditionType.values()) {

			BCcBonusExclusionEO bonusExclusionEO = bonusExclusionMap.get(bonusExclusionConditionType);

			BCnPermissionLevel bonusExclusionConditionPermissionLevel = bonusSecurityResolver.resolveBonusExclusionConditionPermissionLevel(
					sessionUser,
					aBonusId,
					bonusExclusionConditionType);
			BCnPermissionLevel bonusExclusionItemAddingPermissionLevel = resolveBonusExclusionItemAddingPermissionLevel(
					bonusExclusionConditionPermissionLevel);
			BCnPermissionLevel bonusExclusionItemRemovalPermissionLevel = resolveBonusExclusionItemRemovalPermissionLevel(
					bonusExclusionConditionPermissionLevel);

			if (BCnBonusExclusionConditionType.UTILIZATION.equals(bonusExclusionConditionType)) {
				BCcBonusCarUtilizationExclusionEO bonusCarUtilizationExclusionEO =
						bonusExclusionEO == null ? null : bonusDAO.getBonusCarUtilizationExclusion(
								bonusExclusionEO.getBonusExclusionId(), LockMode.NONE);

				carUtilizationExclusionConditionOTO = bonusTOHelper.fillCarUtilizationExclusionConditionOTO(
						new BCcgdCarUtilizationExclusionConditionOTO(),
						bonusCarUtilizationExclusionEO,
						bonusExclusionConditionPermissionLevel);
			}
			else if (BCnBonusExclusionConditionType.CUSTOMER.equals(bonusExclusionConditionType)) {
				List<BCiCustomerExclusionItemOTO> customerExclusionItemList =
						bonusExclusionEO == null ? Collections.emptyList() : bonusExclusionEO.getBonusExcludedCustomerCollection().stream()
								.filter(e -> !e.isDeleted())
								.map(e -> bonusTOHelper.fillCustomerExclusionItemOTO(
										new BCcgdCustomerExclusionItemOTO(),
										e,
										bonusExclusionItemRemovalPermissionLevel))
								.collect(Collectors.toList());

				customerExclusionConditionOTO = bonusTOHelper.fillCustomerExclusionConditionOTO(
						new BCcgdCustomerExclusionConditionOTO(),
						customerExclusionItemList,
						bonusExclusionEO,
						bonusExclusionConditionPermissionLevel,
						bonusExclusionItemAddingPermissionLevel);
			}
			else if (BCnBonusExclusionConditionType.CUSTOMER_SUBSIDIARY.equals(bonusExclusionConditionType)) {

				List<BCiCustomerSubsidiaryExclusionItemOTO> customerSubsidiaryExclusionItemList =
						bonusExclusionEO == null ? Collections.emptyList() : bonusExclusionEO.getBonusExcludedCustomerCollection().stream()
								.filter(e -> !e.isDeleted())
								.map(e -> bonusTOHelper.fillCustomerSubsidiaryExclusionItemOTO(
										new BCcgdCustomerSubsidiaryExclusionItemOTO(),
										e,
										bonusExclusionItemRemovalPermissionLevel))
								.collect(Collectors.toList());

				customerSubsidiaryExclusionConditionOTO = bonusTOHelper.fillCustomerSubsidiaryExclusionConditionOTO(
						new BCcgdCustomerSubsidiaryExclusionConditionOTO(),
						customerSubsidiaryExclusionItemList,
						bonusExclusionEO,
						bonusExclusionConditionPermissionLevel,
						bonusExclusionItemAddingPermissionLevel);
			}
			else if (BCnBonusExclusionConditionType.LEASER.equals(bonusExclusionConditionType)) {

				List<BCiLeaserExclusionItemOTO> leaserExclusionItemList =
						bonusExclusionEO == null ? Collections.emptyList() : bonusExclusionEO.getBonusExcludedCustomerCollection().stream()
								.filter(e -> !e.isDeleted())
								.map(e -> bonusTOHelper.fillLeaserExclusionItemOTO(
										new BCcgdLeaserExclusionItemOTO(),
										e,
										bonusExclusionItemRemovalPermissionLevel))
								.collect(Collectors.toList());

				leaserExclusionConditionOTO = bonusTOHelper.fillLeaserExclusionConditionOTO(
						new BCcgdLeaserExclusionConditionOTO(),
						leaserExclusionItemList,
						bonusExclusionEO,
						bonusExclusionConditionPermissionLevel,
						bonusExclusionItemAddingPermissionLevel);
			}
			else if (BCnBonusExclusionConditionType.CAR_MODEL.equals(bonusExclusionConditionType)) {

				List<BCiCarModelExclusionItemOTO> carModelExclusionItemList =
						bonusExclusionEO == null ? Collections.emptyList() : bonusExclusionEO.getBonusExcludedCarModelCollection().stream()
								.filter(e -> !e.isDeleted())
								.map(e -> bonusTOHelper.fillCarModelExclusionItemOTO(
										new BCcgdCarModelExclusionItemOTO(),
										e,
										bonusExclusionItemRemovalPermissionLevel))
								.collect(Collectors.toList());

				carModelExclusionConditionOTO = bonusTOHelper.fillCarModelExclusionConditionOTO(
						new BCcgdCarModelExclusionConditionOTO(),
						carModelExclusionItemList,
						bonusExclusionEO,
						bonusExclusionConditionPermissionLevel,
						bonusExclusionItemAddingPermissionLevel);
			}
			else {
				throw new IllegalStateException("Unsupported bonus exclusion condition [" + bonusExclusionConditionType + "]!");
			}
		}

		BCiBonusExclusionsDataOTO bonusExclusionsDataOTO = bonusTOHelper.fillBonusExclusionsDataOTO(
				new BCcgdBonusExclusionsDataOTO(),
				bonusEO,
				carUtilizationExclusionConditionOTO,
				customerExclusionConditionOTO,
				customerSubsidiaryExclusionConditionOTO,
				leaserExclusionConditionOTO,
				carModelExclusionConditionOTO,
				bonusExclusionsDataModificationPermissionLevel);
		return bonusExclusionsDataOTO;
	}

	private BCnPermissionLevel resolveBonusExclusionItemAddingPermissionLevel(
			BCnPermissionLevel aBonusExclusionConditionPermissionLevel) {

		return BCnPermissionLevel.ENABLED.equals(aBonusExclusionConditionPermissionLevel)
				? BCnPermissionLevel.ENABLED
				: BCnPermissionLevel.HIDDEN;
	}

	private BCnPermissionLevel resolveBonusExclusionItemRemovalPermissionLevel(
			BCnPermissionLevel aBonusExclusionConditionPermissionLevel) {

		return BCnPermissionLevel.ENABLED.equals(aBonusExclusionConditionPermissionLevel)
				? BCnPermissionLevel.ENABLED
				: BCnPermissionLevel.HIDDEN;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.MODIFY_BONUS_EXCLUSIONS_DATA, paramName = "aChangedBonusExclusionsDataITO.bonusId")
	@EntityLock(entityClass = BCcBonusEO.class, idParamName = "aChangedBonusExclusionsDataITO.bonusId")
	public BCiBonusModificationResultOTO modifyBonusExclusionsData(BCiChangedBonusExclusionsDataITO aChangedBonusExclusionsDataITO)
			throws BCxInvalidDataException {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		/* Data loading */
		BCcBonusEO bonusEO = bonusDAO.getBonus(aChangedBonusExclusionsDataITO.getBonusId(), LockMode.PESSIMISTIC_WRITE);

		BCiCarUtilizationExclusionConditionITO carUtilizationExclusionConditionITO
				= aChangedBonusExclusionsDataITO.getCarUtilizationExclusionCondition();
		BCiBonusExclusionListConditionITO customerExclusionConditionITO = aChangedBonusExclusionsDataITO.getCustomerExclusionCondition();
		BCiBonusExclusionListConditionITO customerSubsidiaryExclusionConditionITO
				= aChangedBonusExclusionsDataITO.getCustomerSubsidiaryExclusionCondition();
		BCiBonusExclusionListConditionITO leaserExclusionConditionITO = aChangedBonusExclusionsDataITO.getLeaserExclusionCondition();
		BCiBonusExclusionListConditionITO carModelExclusionConditionITO = aChangedBonusExclusionsDataITO.getCarModelExclusionCondition();

		Map<BCnBonusExclusionConditionType, BCcBonusExclusionEO> bonusExclusionMap = bonusEO.getBonusExclusionCollection().stream()
				.collect(Collectors.toMap(BCcBonusExclusionEO::getBonusExclusionConditionType, e -> e));

		bonusEO.setChangeTimestamp(aChangedBonusExclusionsDataITO.getChangeTimestamp());

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		boolean changed = updateBonusCarUtilizationExclusionConditionData(
				sessionUser,
				bonusEO,
				bonusExclusionMap,
				carUtilizationExclusionConditionITO,
				modificationContext);
		changed = updateBonusExclusionListConditionData(
				sessionUser,
				bonusEO,
				bonusExclusionMap,
				BCnBonusExclusionConditionType.CUSTOMER,
				customerExclusionConditionITO,
				modificationContext) || changed;
		changed = updateBonusExclusionListConditionData(
				sessionUser,
				bonusEO,
				bonusExclusionMap,
				BCnBonusExclusionConditionType.CUSTOMER_SUBSIDIARY,
				customerSubsidiaryExclusionConditionITO,
				modificationContext) || changed;
		changed = updateBonusExclusionListConditionData(
				sessionUser,
				bonusEO,
				bonusExclusionMap,
				BCnBonusExclusionConditionType.LEASER,
				leaserExclusionConditionITO,
				modificationContext) || changed;
		changed = updateBonusExclusionListConditionData(
				sessionUser,
				bonusEO,
				bonusExclusionMap,
				BCnBonusExclusionConditionType.CAR_MODEL,
				carModelExclusionConditionITO,
				modificationContext) || changed;

		if (changed) {
			notifyBonusDataChange(modificationContext, bonusEO);
		}

		BCiBonusModificationResultOTO bonusModificationResultOTO = resolveBonusModificationResult(
				sessionUser,
				modificationContext,
				bonusEO,
				changed);
		return bonusModificationResultOTO;
	}

	private boolean updateBonusCarUtilizationExclusionConditionData(
			BCiSessionUser aSessionUser,
			BCcBonusEO aBonusEO,
			Map<BCnBonusExclusionConditionType, BCcBonusExclusionEO> aBonusExclusionMap,
			BCiCarUtilizationExclusionConditionITO aBonusExclusionListConditionITO,
			BCcDataModificationContext aModificationContext) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();

		boolean dataChanged = updateBonusExclusionConditionData(
				aSessionUser,
				aBonusEO,
				aBonusExclusionMap,
				BCnBonusExclusionConditionType.UTILIZATION,
				aBonusExclusionListConditionITO,
				(aBonusExclusionConditionITO) -> {
					BCcBonusCarUtilizationExclusionEO bonusCarUtilizationExclusionEO = new BCcBonusCarUtilizationExclusionEO();
					bonusCarUtilizationExclusionEO.setCarUtilizationType(aBonusExclusionConditionITO.getCarUtilizationType());
					bonusCarUtilizationExclusionEO.setBonus(aBonusEO);
					updateBonusExclusion(
							bonusCarUtilizationExclusionEO,
							BCnBonusExclusionConditionType.UTILIZATION,
							aBonusExclusionConditionITO);

					return bonusDAO.insertBonusCarUtilizationExclusion(bonusCarUtilizationExclusionEO);
				},
				(aBonusExclusionEO, aExclusionConditionOTO) -> {
					BCcBonusCarUtilizationExclusionEO bonusCarUtilizationExclusionEO = bonusDAO.getBonusCarUtilizationExclusion(
							aBonusExclusionEO.getBonusExclusionId(), LockMode.NONE);

					boolean changed = updateBonusExclusion(
							bonusCarUtilizationExclusionEO,
							BCnBonusExclusionConditionType.UTILIZATION,
							aExclusionConditionOTO);
					changed = updateValue(aExclusionConditionOTO.getCarUtilizationType(), bonusCarUtilizationExclusionEO.getCarUtilizationType(),
							bonusCarUtilizationExclusionEO::setCarUtilizationType, changed);

					return changed;
				},
				aCarUtilizationExclusionConditionITO -> null,
				aModificationContext);

		return dataChanged;
	}

	private boolean updateBonusExclusionListConditionData(
			BCiSessionUser aSessionUser,
			BCcBonusEO aBonusEO,
			Map<BCnBonusExclusionConditionType, BCcBonusExclusionEO> aBonusExclusionMap,
			BCnBonusExclusionConditionType aBonusExclusionConditionType,
			BCiBonusExclusionListConditionITO aBonusExclusionListConditionITO,
			BCcDataModificationContext aModificationContext) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();

		boolean dataChanged = updateBonusExclusionConditionData(
				aSessionUser,
				aBonusEO,
				aBonusExclusionMap,
				aBonusExclusionConditionType,
				aBonusExclusionListConditionITO,
				aBCiBonusExclusionListConditionITO -> {
					BCcBonusExclusionEO bonusExclusionEO = new BCcBonusExclusionEO();
					bonusExclusionEO.setBonus(aBonusEO);
					updateBonusExclusion(
							bonusExclusionEO,
							aBonusExclusionConditionType,
							aBCiBonusExclusionListConditionITO);
					bonusDAO.insertBonusExclusion(bonusExclusionEO);
					return bonusExclusionEO;
				},
				(aBonusExclusionEO, aBCiBonusExclusionListConditionITO) -> updateBonusExclusion(
						aBonusExclusionEO,
						aBonusExclusionConditionType,
						aBCiBonusExclusionListConditionITO),
				BCiBonusExclusionListConditionITO::getItemList, aModificationContext);

		return dataChanged;
	}

	private <T extends BCiBonusExclusionConditionITO> boolean updateBonusExclusionConditionData(
			BCiSessionUser aSessionUser,
			BCcBonusEO aBonusEO,
			Map<BCnBonusExclusionConditionType, BCcBonusExclusionEO> aBonusExclusionMap,
			BCnBonusExclusionConditionType aBonusExclusionConditionType,
			T aBonusExclusionConditionITO,
			Function<T, BCcBonusExclusionEO> aInsertFunction,
			BiFunction<BCcBonusExclusionEO, T, Boolean> aUpdateFunction,
			Function<T, List<BCiBonusExclusionConditionItemITO>> aExclusionConditionItemListResolver,
			BCcDataModificationContext aModificationContext) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();

		BCnPermissionLevel bonusExclusionConditionPermissionLevel = bonusSecurityResolver.resolveBonusExclusionConditionPermissionLevel(
				sessionUser, aBonusEO.getBonusId(), aBonusExclusionConditionType);
		boolean bonusExclusionConditionSupported = BCnPermissionLevel.ENABLED.equals(bonusExclusionConditionPermissionLevel);

		BCcBonusExclusionEO bonusExclusionEO = aBonusExclusionMap.get(aBonusExclusionConditionType);

		BCnPermissionLevel bonusExclusionItemAddingPermissionLevel = resolveBonusExclusionItemAddingPermissionLevel(
				bonusExclusionConditionPermissionLevel);
		BCnPermissionLevel bonusExclusionItemRemovalPermissionLevel = resolveBonusExclusionItemRemovalPermissionLevel(
				bonusExclusionConditionPermissionLevel);

		boolean dataChanged = false;
		if (bonusExclusionConditionSupported) {
			if (aBonusExclusionConditionITO == null) {
				if (bonusExclusionEO != null) {
					bonusDAO.deleteBonusExclusion(bonusExclusionEO);
					return true;
				}
				return false;
			}

			if (bonusExclusionEO == null) {
				bonusExclusionEO = aInsertFunction.apply(aBonusExclusionConditionITO);
				dataChanged = true;
			}
			else {
				dataChanged = aUpdateFunction.apply(bonusExclusionEO, aBonusExclusionConditionITO);
			}

			List<BCiBonusExclusionConditionItemITO> itemList = aExclusionConditionItemListResolver.apply(aBonusExclusionConditionITO);
			if (BCnBonusExclusionConditionType.UTILIZATION.equals(aBonusExclusionConditionType)) {
				if (itemList != null) {
					throw new IllegalArgumentException("Utilization exclusion does not support list values!");
				}
			}
			else if (BCnBonusExclusionConditionType.CAR_MODEL.equals(aBonusExclusionConditionType)) {
				dataChanged = updateBonusExcludedCarModels(
						aSessionUser,
						bonusExclusionEO,
						itemList,
						aBonusExclusionConditionType,
						bonusExclusionItemAddingPermissionLevel,
						bonusExclusionItemRemovalPermissionLevel,
						aModificationContext) || dataChanged;
			}
			else if (BCnBonusExclusionConditionType.CUSTOMER.equals(aBonusExclusionConditionType)) {
				dataChanged = updateBonusExcludedCustomers(
						aSessionUser,
						bonusExclusionEO,
						itemList,
						aBonusExclusionConditionType,
						bonusExclusionItemAddingPermissionLevel,
						bonusExclusionItemRemovalPermissionLevel,
						aModificationContext,
						false,
						true,
						false) || dataChanged;
			}
			else if (BCnBonusExclusionConditionType.CUSTOMER_SUBSIDIARY.equals(aBonusExclusionConditionType)) {
				dataChanged = updateBonusExcludedCustomers(
						aSessionUser,
						bonusExclusionEO,
						itemList,
						aBonusExclusionConditionType,
						bonusExclusionItemAddingPermissionLevel,
						bonusExclusionItemRemovalPermissionLevel,
						aModificationContext,
						false,
						false,
						true) || dataChanged;
			}
			else if (BCnBonusExclusionConditionType.LEASER.equals(aBonusExclusionConditionType)) {
				dataChanged = updateBonusExcludedCustomers(
						aSessionUser,
						bonusExclusionEO,
						itemList,
						aBonusExclusionConditionType,
						bonusExclusionItemAddingPermissionLevel,
						bonusExclusionItemRemovalPermissionLevel,
						aModificationContext,
						true,
						false,
						false) || dataChanged;
			}
			else {
				throw new IllegalArgumentException("Unsupported condition type [" + aBonusExclusionConditionType + "]");
			}
		}
		else {
			if (aBonusExclusionConditionITO != null) {
				throw new IllegalArgumentException("Condition [" + aBonusExclusionConditionType
						+ "] is not enabled but the received condition ITO is not null!");
			}

			if (bonusExclusionEO != null) {
				bonusDAO.deleteBonusExclusion(bonusExclusionEO);
			}
		}

		return dataChanged;
	}

	private boolean updateBonusExclusion(
			BCcBonusExclusionEO aBonusExclusionEO,
			BCnBonusExclusionConditionType aBonusExclusionConditionType,
			BCiBonusExclusionConditionITO aBonusExclusionConditionITO) {

		Date validSince = normalizeValidSince(aBonusExclusionConditionITO.getValidSince());
		Date validUntil = normalizeValidUntil(aBonusExclusionConditionITO.getValidUntil());

		boolean changed = updateValue(
				aBonusExclusionConditionITO.getExclusionType(),
				aBonusExclusionEO.getBonusExclusionType(),
				aBonusExclusionEO::setBonusExclusionType,
				false);
		changed = updateValue(
				aBonusExclusionConditionType,
				aBonusExclusionEO.getBonusExclusionConditionType(),
				aBonusExclusionEO::setBonusExclusionConditionType,
				changed);
		changed = updateValue(
				validSince,
				aBonusExclusionEO.getValidSince(),
				aBonusExclusionEO::setValidSince,
				changed);
		changed = updateValue(
				validUntil,
				aBonusExclusionEO.getValidUntil(),
				aBonusExclusionEO::setValidUntil,
				changed);

		return changed;
	}

	private boolean updateBonusExcludedCustomers(
			BCiSessionUser aSessionUser,
			BCcBonusExclusionEO aBonusExclusionEO,
			List<BCiBonusExclusionConditionItemITO> aBonusExclusionConditionItemList,
			BCnBonusExclusionConditionType aBonusExclusionConditionType,
			BCnPermissionLevel aBonusExclusionItemAddingPermissionLevel,
			BCnPermissionLevel aBonusExclusionItemRemovalPermissionLevel,
			BCcDataModificationContext aModificationContext,
			boolean aIsLeaserCustomer,
			boolean aIsCustomerLeaser,
			boolean aIsCustomerSubsidiary) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		Collection<BCcBonusExcludedCustomerEO> bonusExcludedCustomerCollection = aBonusExclusionEO.getBonusExcludedCustomerCollection();
		Map<BCcDataId, BCcBonusExcludedCustomerEO> bonusExcludedCustomerMap = bonusExcludedCustomerCollection.stream()
				.collect(Collectors.toMap(e -> e.getCustomer().getCustomerId(), e -> e));

		boolean changed = false;

		Set<BCcDataId> processedItemIdSet = new HashSet<>();
		for (BCiBonusExclusionConditionItemITO bonusExclusionConditionItemITO : aBonusExclusionConditionItemList) {
			BCcDataId customerId = bonusExclusionConditionItemITO.getItemId();
			if (!processedItemIdSet.add(customerId)) {
				throw new IllegalArgumentException("The customer [" + customerId + "] is duplicate in the exclusion list for type ["
						+ aBonusExclusionConditionType.getText() + "]!");
			}

			BCcCustomerEO excludedCustomerEO = customerDAO.getCustomer(customerId, LockMode.NONE);
			BCcBonusExcludedCustomerEO bonusExcludedCustomerEO = bonusExcludedCustomerMap.remove(customerId);

			boolean changedBonusExcludedCustomer;
			if (bonusExcludedCustomerEO == null) {
				validateExcludedCustomer(
						excludedCustomerEO,
						aBonusExclusionEO,
						aIsLeaserCustomer,
						aIsCustomerLeaser,
						aIsCustomerSubsidiary,
						aBonusExclusionItemAddingPermissionLevel);

				BCcMonthYear monthYear = BCsDateTimeUtils.createMonthYearOfDate(
						aBonusExclusionEO.getValidSince(),
						aSessionUser.getCurrentTimeZone(),
						aSessionUser.getCurrentLocale());
				String bonusCustomerCode = getBusinessCodeGeneratorProvider().generateBonusCustomerCode(
						aBonusExclusionEO.getBonus().getMarketMandant().getMarketMandantId(),
						monthYear.getYear(),
						monthYear.getMonth());

				bonusExcludedCustomerEO = new BCcBonusExcludedCustomerEO();
				bonusExcludedCustomerEO.setBonusExclusion(aBonusExclusionEO);
				bonusExcludedCustomerEO.setCustomer(excludedCustomerEO);
				bonusExcludedCustomerEO.setBonusExcludedCustomerCode(bonusCustomerCode);
				bonusExcludedCustomerEO.setCreatedAt(aModificationContext.getModificationDate());
				bonusExcludedCustomerEO.setCreatedBy(aModificationContext.getModificationUser());

				updateBonusExcludedCustomer(bonusExcludedCustomerEO, bonusExclusionConditionItemITO, aModificationContext);

				bonusDAO.insertBonusExcludedCustomer(bonusExcludedCustomerEO);

				changedBonusExcludedCustomer = true;
			}
			else {
				if (bonusExcludedCustomerEO.isDeleted()) {
					validateExcludedCustomer(
							excludedCustomerEO,
							aBonusExclusionEO,
							aIsLeaserCustomer,
							aIsCustomerLeaser,
							aIsCustomerSubsidiary, aBonusExclusionItemAddingPermissionLevel);
				}

				changedBonusExcludedCustomer = updateBonusExcludedCustomer(
						bonusExcludedCustomerEO,
						bonusExclusionConditionItemITO,
						aModificationContext
				);
			}
			if (changedBonusExcludedCustomer) {
				changed = true;
				getExternalSystemNotifier().notifyExternalSystem(
						BCnExternalSystemNotificationType.BONUS_EXCLUDED_CUSTOMER_UPDATE,
						bonusExcludedCustomerEO.getBonusExcludedCustomerId());
			}
		}
		for (BCcBonusExcludedCustomerEO bonusExcludedCustomerEO : bonusExcludedCustomerMap.values()) {
			if (bonusExcludedCustomerEO.isDeleted()) {
				continue;
			}
			if (!BCnPermissionLevel.ENABLED.equals(aBonusExclusionItemRemovalPermissionLevel)) {
				throw new IllegalArgumentException(
						"The excluded customer [" + bonusExcludedCustomerEO.getCustomer().getCustomerId()
								+ "] can't be removed from the bonus exclusion [" + bonusExcludedCustomerEO.getBonusExclusion() + "]!");
			}

			changed = true;

			if (BCsCommonDaoUtils.isDataExported(bonusExcludedCustomerEO.getExternalBonusExcludedCustomerCollection())) {
				bonusExcludedCustomerEO.setDeleted(true);
				getExternalSystemNotifier().notifyExternalSystem(
						BCnExternalSystemNotificationType.BONUS_EXCLUDED_CUSTOMER_UPDATE,
						bonusExcludedCustomerEO.getBonusExcludedCustomerId());
			}
			else {
				bonusDAO.deleteBonusExcludedCustomer(bonusExcludedCustomerEO);
			}

		}

		return changed;
	}

	private boolean updateBonusExcludedCustomer(
			BCcBonusExcludedCustomerEO aBonusExcludedCustomerEO,
			BCiBonusExclusionConditionItemITO aBonusExclusionConditionItemITO,
			BCcDataModificationContext aModificationContext) {

		boolean changed = updateValue(
				aBonusExclusionConditionItemITO.getExclusionDescription(),
				aBonusExcludedCustomerEO.getDescription(),
				aBonusExcludedCustomerEO::setDescription,
				false);
		changed = updateValue(
				false,
				aBonusExcludedCustomerEO.isDeleted(),
				aBonusExcludedCustomerEO::setDeleted,
				changed);

		if (changed || aBonusExcludedCustomerEO.getBonusExcludedCustomerId() == null) {
			aBonusExcludedCustomerEO.setChangedAt(aModificationContext.getModificationDate());
			aBonusExcludedCustomerEO.setChangedBy(aModificationContext.getModificationUser());
		}

		return changed;
	}

	private boolean updateBonusExcludedCarModels(
			BCiSessionUser aSessionUser,
			BCcBonusExclusionEO aBonusExclusionEO,
			List<BCiBonusExclusionConditionItemITO> aBonusExclusionConditionItemList,
			BCnBonusExclusionConditionType aBonusExclusionConditionType,
			BCnPermissionLevel aBonusExclusionItemAddingPermissionLevel,
			BCnPermissionLevel aBonusExclusionItemRemovalPermissionLevel,
			BCcDataModificationContext aModificationContext) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		Collection<BCcBonusExcludedCarModelEO> bonusExcludedCarModelCollection = aBonusExclusionEO.getBonusExcludedCarModelCollection();
		Map<BCcDataId, BCcBonusExcludedCarModelEO> bonusExcludedCarModelMap = bonusExcludedCarModelCollection.stream()
				.collect(Collectors.toMap(e -> e.getCarModel().getCarModelId(), e -> e));

		boolean dataChanged = false;

		Set<BCcDataId> processedCarModelIdSet = new HashSet<>();
		for (BCiBonusExclusionConditionItemITO bonusExclusionConditionItemITO : aBonusExclusionConditionItemList) {
			BCcDataId carModelId = bonusExclusionConditionItemITO.getItemId();
			if (!processedCarModelIdSet.add(carModelId)) {
				throw new IllegalArgumentException("The car model [" + carModelId + "] is duplicate in the list for type ["
						+ aBonusExclusionConditionType.getText() + "]!");
			}

			boolean carModelChanged;
			BCcCarModelEO excludedCarModelEO = carModelDAO.getCarModel(carModelId, LockMode.NONE);
			BCcBonusExcludedCarModelEO bonusExcludedCarModelEO = bonusExcludedCarModelMap.remove(carModelId);

			if (bonusExcludedCarModelEO == null) {
				validateExcludedCarModel(excludedCarModelEO, aBonusExclusionEO, aBonusExclusionItemAddingPermissionLevel);

				BCcMonthYear monthYear = BCsDateTimeUtils.createMonthYearOfDate(
						aBonusExclusionEO.getValidSince(),
						aSessionUser.getCurrentTimeZone(),
						aSessionUser.getCurrentLocale());
				String bonusCarModelCode = getBusinessCodeGeneratorProvider().generateBonusCarModelCode(
						aBonusExclusionEO.getBonus().getMarketMandant().getMarketMandantId(),
						monthYear.getYear(),
						monthYear.getMonth());

				bonusExcludedCarModelEO = new BCcBonusExcludedCarModelEO();
				bonusExcludedCarModelEO.setBonusExclusion(aBonusExclusionEO);
				bonusExcludedCarModelEO.setCarModel(excludedCarModelEO);
				bonusExcludedCarModelEO.setBonusExcludedCarModelCode(bonusCarModelCode);

				bonusExcludedCarModelEO.setCreatedAt(aModificationContext.getModificationDate());
				bonusExcludedCarModelEO.setCreatedBy(aModificationContext.getModificationUser());
				updateBonusExcludedCarModel(bonusExcludedCarModelEO, bonusExclusionConditionItemITO, aModificationContext);

				bonusDAO.insertBonusExcludedCarModel(bonusExcludedCarModelEO);
				carModelChanged = true;
			}
			else {
				carModelChanged = updateBonusExcludedCarModel(bonusExcludedCarModelEO, bonusExclusionConditionItemITO, aModificationContext);
			}

			if (carModelChanged) {
				getExternalSystemNotifier().notifyExternalSystem(
						BCnExternalSystemNotificationType.BONUS_EXCLUDED_CAR_MODEL_UPDATE,
						bonusExcludedCarModelEO.getBonusExcludedCarModelId());
			}

			dataChanged = dataChanged || carModelChanged;
		}
		for (BCcBonusExcludedCarModelEO bonusExcludedCarModelEO : bonusExcludedCarModelMap.values()) {
			if (bonusExcludedCarModelEO.isDeleted()) {
				continue;
			}
			if (!BCnPermissionLevel.ENABLED.equals(aBonusExclusionItemRemovalPermissionLevel)) {
				throw new IllegalArgumentException(
						"The excluded car model [" + bonusExcludedCarModelEO.getCarModel().getCarModelId()
								+ "] can't be removed from the bonus exclusion [" + bonusExcludedCarModelEO.getBonusExclusion() + "]!");
			}
			dataChanged = true;

			if (BCsCommonDaoUtils.isDataExported(bonusExcludedCarModelEO.getExternalBonusCarModelCollection())) {
				bonusExcludedCarModelEO.setDeleted(true);
				getExternalSystemNotifier().notifyExternalSystem(
						BCnExternalSystemNotificationType.BONUS_EXCLUDED_CAR_MODEL_UPDATE,
						bonusExcludedCarModelEO.getBonusExcludedCarModelId());
			}
			else {
				bonusDAO.deleteBonusExcludedCarModel(bonusExcludedCarModelEO);
			}

		}

		return dataChanged;
	}

	private boolean updateBonusExcludedCarModel(
			BCcBonusExcludedCarModelEO aBonusExcludedCarModelEO,
			BCiBonusExclusionConditionItemITO aBonusExclusionConditionItemITO,
			BCcDataModificationContext aModificationContext) {

		boolean changed = updateValue(
				aBonusExclusionConditionItemITO.getExclusionDescription(),
				aBonusExcludedCarModelEO.getDescription(),
				aBonusExcludedCarModelEO::setDescription,
				false);
		changed = updateValue(false, aBonusExcludedCarModelEO.isDeleted(), aBonusExcludedCarModelEO::setDeleted, changed);

		if (changed || aBonusExcludedCarModelEO.getBonusExcludedCarModelId() == null) {
			aBonusExcludedCarModelEO.setChangedAt(aModificationContext.getModificationDate());
			aBonusExcludedCarModelEO.setChangedBy(aModificationContext.getModificationUser());
		}

		return changed;
	}

	/**
	 * Validates excluded customer.
	 *
	 * @param aExcludedCustomerEO the excluded customer
	 * @param aBonusExclusionEO the bonus exclusion
	 * @param aIsLeaserCustomer if the customer is supposed to be a leaser
	 * @param aIsCustomerLeaser if the customer is supposed to be in leaser relation with bonus customer
	 * @param aIsCustomerSubsidiary if the customer is supposed to be a subsidiary
	 * @param aExcludedCustomerAddingPermissionLevel adding permission level
	 */
	private void validateExcludedCustomer(
			BCcCustomerEO aExcludedCustomerEO,
			BCcBonusExclusionEO aBonusExclusionEO,
			boolean aIsLeaserCustomer,
			boolean aIsCustomerLeaser,
			boolean aIsCustomerSubsidiary,
			BCnPermissionLevel aExcludedCustomerAddingPermissionLevel) {

		BCcBonusEO bonusEO = aBonusExclusionEO.getBonus();

		if (!BCnPermissionLevel.ENABLED.equals(aExcludedCustomerAddingPermissionLevel)) {
			throw new IllegalArgumentException(
					"The excluded customer [" + aExcludedCustomerEO.getCustomerId() + "] can't be added to the bonus exclusion ["
							+ aBonusExclusionEO.getBonusExclusionId() + "]!");
		}

		BCsFacadeValidationUtils.validateMarketContext(aExcludedCustomerEO.getMarket(), bonusEO);

		if (aIsLeaserCustomer) {
			if (!aExcludedCustomerEO.isLeaser()) {
				throw new IllegalArgumentException(
						"The excluded customer [" + aExcludedCustomerEO.getCustomerId() + "] isn't a leaser!");
			}

			boolean customerLeaserEOExists = bonusEO.getBonusCustomerCollection().stream()
					.filter(e -> resolveIsEffectiveBonusCustomer(bonusEO, e))
					.flatMap(e -> e.getCustomer().getCustomerLeaserCollection().stream())
					.filter(e -> !e.isDeleted())
					.map(BCcCustomerLeaserEO::getLeaserCustomer)
					.anyMatch(e -> e.isLeaser() && e.equals(aExcludedCustomerEO));
			if (!customerLeaserEOExists) {
				throw new IllegalArgumentException(
						"The excluded leaser [" + aExcludedCustomerEO.getCustomerId()
								+ "] isn't referenced by the given bonus [" + bonusEO.getBonusId() + "]!");
			}
		}

		if (aIsCustomerLeaser) {

			boolean customerLeaserEOExists = bonusEO.getBonusCustomerCollection().stream()
					.filter(e -> resolveIsEffectiveBonusCustomer(bonusEO, e))
					.flatMap(e -> e.getCustomer().getLeaserCustomerCollection().stream())
					.filter(e -> !e.isDeleted())
					.map(BCcCustomerLeaserEO::getCustomer)
					.anyMatch(e -> e.equals(aExcludedCustomerEO));
			if (!customerLeaserEOExists) {
				throw new IllegalArgumentException(
						"The excluded customer [" + aExcludedCustomerEO.getCustomerId()
								+ "] isn't leasered customer [" + bonusEO.getBonusId() + "]!");
			}
		}

		if (aIsCustomerSubsidiary) {
			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

			Set<BCcDataId> customerIdSet = bonusEO.getBonusCustomerCollection().stream()
					.filter(e -> resolveIsEffectiveBonusCustomer(bonusEO, e))
					.map(e -> e.getCustomer().getCustomerId())
					.collect(Collectors.toSet());
			Map<BCcDataId, List<BCcCustomerEO>> slaveCustomerMap = customerDAO.getSlaveCustomerMap(
					customerIdSet, null, null, null);

			boolean customerSubsidiaryEOExists = slaveCustomerMap.values().stream()
					.flatMap(Collection::stream)
					.anyMatch(e -> e.equals(aExcludedCustomerEO));
			if (!customerSubsidiaryEOExists) {
				throw new IllegalArgumentException(
						"The excluded customer subsidiary [" + aExcludedCustomerEO.getCustomerId()
								+ "] isn't referenced by the given bonus [" + bonusEO.getBonusId() + "]!");
			}
		}
	}

	/**
	 * Validates excluded car model.
	 *
	 * @param aExcludedCarModelEO the excluded car model
	 * @param aBonusExclusionEO the bonus exclusion
	 * @param aExcludedCarModelAddingPermissionLevel adding permission level
	 */
	private void validateExcludedCarModel(
			BCcCarModelEO aExcludedCarModelEO, BCcBonusExclusionEO aBonusExclusionEO, BCnPermissionLevel aExcludedCarModelAddingPermissionLevel) {
		BCcBonusEO bonusEO = aBonusExclusionEO.getBonus();

		if (!BCnPermissionLevel.ENABLED.equals(aExcludedCarModelAddingPermissionLevel)) {
			throw new IllegalArgumentException(
					"The excluded car model [" + aExcludedCarModelEO.getCarModelId() + "] can't be added to the bonus exclusion ["
							+ aBonusExclusionEO.getBonusExclusionId() + "]!");
		}

		BCsFacadeValidationUtils.validateMarketMandantContext(aExcludedCarModelEO.getMarketMandant(), bonusEO);

		BCnCarModelType excludedCarModelType = aExcludedCarModelEO.getCarModelType();
		if (!(BCnCarModelType.MANUAL.equals(excludedCarModelType) || BCnCarModelType.IMPORT.equals(excludedCarModelType))) {
			throw new IllegalArgumentException(
					"The excluded car model type [" + excludedCarModelType.getText() + "] for car model ["
							+ aExcludedCarModelEO.getCarModelId() + "] isn't Manual or Import!");
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.MODIFY_BONUS_EXCLUSIONS_DATA, paramName = BONUS_ID_PARAM_NAME)
	public BCiCustomerExclusionItemOTO getCustomerExclusionItemForNewExclusion(
			BCcDataId aBonusId,
			BCcDataId aCustomerId,
			String aDescription) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCcBonusExcludedCustomerEO bonusExcludedCustomerEO = bonusDAO.findBonusExcludedCustomer(
				aBonusId, aCustomerId, BCnBonusExclusionConditionType.CUSTOMER);

		BCcBonusEO bonusEO;
		BCcCustomerEO customerEO;
		if (bonusExcludedCustomerEO == null) {
			bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);
			customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		}
		else {
			bonusEO = bonusExcludedCustomerEO.getBonusExclusion().getBonus();
			customerEO = bonusExcludedCustomerEO.getCustomer();
		}

		BCiCustomerExclusionItemOTO customerExclusionItemOTO = resolveCustomerExclusionItem(
				bonusExcludedCustomerEO,
				bonusEO,
				customerEO,
				aDescription);
		return customerExclusionItemOTO;
	}

	private BCiCustomerExclusionItemOTO resolveCustomerExclusionItem(
			BCcBonusExcludedCustomerEO aBonusExcludedCustomerEO,
			BCcBonusEO aBonusEO,
			BCcCustomerEO aExcludedCustomerEO,
			String aDescription) {
		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel bonusExclusionConditionPermissionLevel = bonusSecurityResolver.resolveBonusExclusionConditionPermissionLevel(
				sessionUser, aBonusEO.getBonusId(), BCnBonusExclusionConditionType.CUSTOMER);
		BCnPermissionLevel bonusExclusionItemRemovalPermissionLevel = resolveBonusExclusionItemRemovalPermissionLevel(
				bonusExclusionConditionPermissionLevel);

		BCiCustomerExclusionItemOTO customerExclusionItemOTO;
		if (aBonusExcludedCustomerEO == null) {
			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

			BCcUserEO currentUserEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			customerExclusionItemOTO = bonusTOHelper.fillCustomerExclusionItemOTO(
					new BCcgdCustomerExclusionItemOTO(),
					aExcludedCustomerEO,
					aDescription,
					currentDate,
					currentDate,
					currentUserEO,
					currentUserEO,
					bonusExclusionItemRemovalPermissionLevel);
		}
		else {
			customerExclusionItemOTO = bonusTOHelper.fillCustomerExclusionItemOTO(
					new BCcgdCustomerExclusionItemOTO(),
					aBonusExcludedCustomerEO,
					bonusExclusionItemRemovalPermissionLevel);
		}

		return customerExclusionItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.MODIFY_BONUS_EXCLUSIONS_DATA, paramName = BONUS_ID_PARAM_NAME)
	public BCiCustomerSubsidiaryExclusionItemOTO getCustomerSubsidiaryExclusionItemForNewExclusion(
			BCcDataId aBonusId,
			BCcDataId aCustomerId,
			String aDescription) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCcBonusExcludedCustomerEO bonusExcludedCustomerEO = bonusDAO.findBonusExcludedCustomer(
				aBonusId, aCustomerId, BCnBonusExclusionConditionType.CUSTOMER_SUBSIDIARY);

		BCcBonusEO bonusEO;
		BCcCustomerEO customerEO;
		if (bonusExcludedCustomerEO == null) {
			bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);
			customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		}
		else {
			bonusEO = bonusExcludedCustomerEO.getBonusExclusion().getBonus();
			customerEO = bonusExcludedCustomerEO.getCustomer();
		}

		BCiCustomerSubsidiaryExclusionItemOTO customerSubsidiaryExclusionItemOTO = resolveCustomerSubsidiaryExclusionItem(
				bonusExcludedCustomerEO,
				bonusEO,
				customerEO,
				aDescription);
		return customerSubsidiaryExclusionItemOTO;
	}

	private BCiCustomerSubsidiaryExclusionItemOTO resolveCustomerSubsidiaryExclusionItem(
			BCcBonusExcludedCustomerEO aBonusExcludedCustomerEO,
			BCcBonusEO aBonusEO,
			BCcCustomerEO aExcludedCustomerEO,
			String aDescription) {
		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel bonusExclusionConditionPermissionLevel = bonusSecurityResolver.resolveBonusExclusionConditionPermissionLevel(
				sessionUser, aBonusEO.getBonusId(), BCnBonusExclusionConditionType.CUSTOMER_SUBSIDIARY);
		BCnPermissionLevel bonusExclusionItemRemovalPermissionLevel = resolveBonusExclusionItemRemovalPermissionLevel(
				bonusExclusionConditionPermissionLevel);

		BCiCustomerSubsidiaryExclusionItemOTO customerSubsidiaryExclusionItemOTO;
		if (aBonusExcludedCustomerEO == null) {
			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

			BCcUserEO currentUserEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			customerSubsidiaryExclusionItemOTO = bonusTOHelper.fillCustomerSubsidiaryExclusionItemOTO(
					new BCcgdCustomerSubsidiaryExclusionItemOTO(),
					aExcludedCustomerEO,
					aDescription,
					currentDate,
					currentDate,
					currentUserEO,
					currentUserEO,
					bonusExclusionItemRemovalPermissionLevel);
		}
		else {
			customerSubsidiaryExclusionItemOTO = bonusTOHelper.fillCustomerSubsidiaryExclusionItemOTO(
					new BCcgdCustomerSubsidiaryExclusionItemOTO(),
					aBonusExcludedCustomerEO,
					bonusExclusionItemRemovalPermissionLevel);
		}

		return customerSubsidiaryExclusionItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.MODIFY_BONUS_EXCLUSIONS_DATA, paramName = BONUS_ID_PARAM_NAME)
	public BCiLeaserExclusionItemOTO getLeaserExclusionItemForNewExclusion(
			BCcDataId aBonusId,
			BCcDataId aLeaserId,
			String aDescription) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCcBonusExcludedCustomerEO bonusExcludedCustomerEO = bonusDAO.findBonusExcludedCustomer(
				aBonusId, aLeaserId, BCnBonusExclusionConditionType.LEASER);

		BCcBonusEO bonusEO;
		BCcCustomerEO customerEO;
		if (bonusExcludedCustomerEO == null) {
			bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);
			customerEO = customerDAO.getCustomer(aLeaserId, LockMode.NONE);
		}
		else {
			bonusEO = bonusExcludedCustomerEO.getBonusExclusion().getBonus();
			customerEO = bonusExcludedCustomerEO.getCustomer();
		}

		BCiLeaserExclusionItemOTO leaserExclusionItemOTO = resolveLeaserExclusionItem(
				bonusExcludedCustomerEO,
				bonusEO,
				customerEO,
				aDescription);
		return leaserExclusionItemOTO;
	}

	private BCiLeaserExclusionItemOTO resolveLeaserExclusionItem(
			BCcBonusExcludedCustomerEO aBonusExcludedCustomerEO,
			BCcBonusEO aBonusEO,
			BCcCustomerEO aLeaserEO,
			String aDescription) {
		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel bonusExclusionConditionPermissionLevel = bonusSecurityResolver.resolveBonusExclusionConditionPermissionLevel(
				sessionUser, aBonusEO.getBonusId(), BCnBonusExclusionConditionType.LEASER);
		BCnPermissionLevel bonusExclusionItemRemovalPermissionLevel = resolveBonusExclusionItemRemovalPermissionLevel(
				bonusExclusionConditionPermissionLevel);

		BCiLeaserExclusionItemOTO leaserExclusionItemOTO;
		if (aBonusExcludedCustomerEO == null) {
			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

			BCcUserEO currentUserEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			leaserExclusionItemOTO = bonusTOHelper.fillLeaserExclusionItemOTO(
					new BCcgdLeaserExclusionItemOTO(),
					aLeaserEO,
					aDescription,
					currentDate,
					currentDate,
					currentUserEO,
					currentUserEO,
					bonusExclusionItemRemovalPermissionLevel);
		}
		else {
			leaserExclusionItemOTO = bonusTOHelper.fillLeaserExclusionItemOTO(
					new BCcgdLeaserExclusionItemOTO(),
					aBonusExcludedCustomerEO,
					bonusExclusionItemRemovalPermissionLevel);
		}

		return leaserExclusionItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.MODIFY_BONUS_EXCLUSIONS_DATA, paramName = BONUS_ID_PARAM_NAME)
	public BCiCarModelExclusionItemOTO getCarModelExclusionItemForNewExclusion(
			BCcDataId aBonusId,
			BCcDataId aCarModelId,
			String aDescription) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCcBonusExcludedCarModelEO bonusExcludedCarModelEO = bonusDAO.findBonusExcludedCarModel(
				aBonusId, aCarModelId, BCnBonusExclusionConditionType.CAR_MODEL);

		BCcBonusEO bonusEO;
		BCcCarModelEO carModelEO;
		if (bonusExcludedCarModelEO == null) {
			bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);
			carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);
		}
		else {
			bonusEO = bonusExcludedCarModelEO.getBonusExclusion().getBonus();
			carModelEO = bonusExcludedCarModelEO.getCarModel();
		}

		BCiCarModelExclusionItemOTO carModelExclusionItemOTO = resolveCarModelExclusionItem(
				bonusExcludedCarModelEO,
				bonusEO,
				carModelEO,
				aDescription);
		return carModelExclusionItemOTO;
	}

	private BCiCarModelExclusionItemOTO resolveCarModelExclusionItem(
			BCcBonusExcludedCarModelEO aBonusExcludedCarModelEO,
			BCcBonusEO aBonusEO,
			BCcCarModelEO aExcludedCarModelEO,
			String aDescription) {
		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel bonusExclusionConditionPermissionLevel = bonusSecurityResolver.resolveBonusExclusionConditionPermissionLevel(
				sessionUser, aBonusEO.getBonusId(), BCnBonusExclusionConditionType.CAR_MODEL);
		BCnPermissionLevel bonusExclusionItemRemovalPermissionLevel = resolveBonusExclusionItemRemovalPermissionLevel(
				bonusExclusionConditionPermissionLevel);

		BCiCarModelExclusionItemOTO carModelExclusionItemOTO;
		if (aBonusExcludedCarModelEO == null) {
			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

			BCcUserEO currentUserEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			carModelExclusionItemOTO = bonusTOHelper.fillCarModelExclusionItemOTO(
					new BCcgdCarModelExclusionItemOTO(),
					aExcludedCarModelEO,
					aDescription,
					currentDate,
					currentDate,
					currentUserEO,
					currentUserEO,
					bonusExclusionItemRemovalPermissionLevel);
		}
		else {
			carModelExclusionItemOTO = bonusTOHelper.fillCarModelExclusionItemOTO(
					new BCcgdCarModelExclusionItemOTO(),
					aBonusExcludedCarModelEO,
					bonusExclusionItemRemovalPermissionLevel);
		}

		return carModelExclusionItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.VIEW_BONUS_PAYMENT_DATA, paramName = BONUS_ID_PARAM_NAME)
	public BCiBonusPaymentDataOTO getBonusPaymentData(BCcDataId aBonusId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);

		BCiBonusCustomerRecipientKeyValueOTO bonusCustomerRecipientOTO = bonusEO.getBonusCustomerCollection().stream()
				.filter(BCcBonusCustomerEO::isBonusRecipient)
				.map(e -> bonusTOHelper.fillBonusCustomerRecipientKeyValueOTO(
						new BCcgdBonusCustomerRecipientKeyValueOTO(),
						e.getCustomer()))
				.findFirst()
				.orElse(null);

		BCnPermissionLevel bonusPaymentDataModificationPermissionLevel = bonusSecurityResolver.resolveBonusPaymentDataModificationPermissionLevel(
				sessionUser,
				aBonusId);

		return bonusTOHelper.fillBonusPaymentDataOTO(
				new BCcgdBonusPaymentDataOTO(),
				bonusEO,
				bonusCustomerRecipientOTO,
				bonusPaymentDataModificationPermissionLevel);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.MODIFY_BONUS_PAYMENT_DATA, paramName = "aChangedBonusPaymentITO.bonusId")
	@EntityLock(entityClass = BCcBonusEO.class, idParamName = "aChangedBonusPaymentITO.bonusId")
	public BCiBonusModificationResultOTO modifyBonusPaymentData(BCiChangedBonusPaymentDataITO aChangedBonusPaymentITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCcDataId bonusId = aChangedBonusPaymentITO.getBonusId();
		BCcBonusEO bonusEO = bonusDAO.getBonus(bonusId, LockMode.PESSIMISTIC_WRITE);

		bonusEO.setChangeTimestamp(aChangedBonusPaymentITO.getChangeTimestamp());

		boolean changed = updateValue(
				aChangedBonusPaymentITO.getPaymentScheduleType(),
				bonusEO.getBonusPaymentScheduleType(),
				bonusEO::setBonusPaymentScheduleType,
				false);
		changed = updateValue(
				BCnBonusPaymentRecipientType.CUSTOMER,
				bonusEO.getBonusPaymentRecipientType(),
				bonusEO::setBonusPaymentRecipientType,
				changed);

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);
		if (changed) {
			notifyBonusDataChange(modificationContext, bonusEO);
		}

		BCiBonusModificationResultOTO bonusModificationResultOTO = resolveBonusModificationResult(
				sessionUser,
				modificationContext,
				bonusEO,
				changed);
		return bonusModificationResultOTO;
	}

	/* Bonus payment browse */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiBonusPaymentBrowseViewOTO getBonusPaymentBrowseView(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			BCiDataFilterITO<?> aDataFilter) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();

		checkBonusPaymentSecurityAccess(
				sessionUser,
				aCustomerId,
				aProtocolId,
				aBonusId,
				bonusSecurityResolver::resolveBonusPaymentListViewingPermissionLevel);

		BCiGeneralMarketMandantSecurityCondition bonusPaymentSecurityCondition = bonusSecurityResolver.resolveBonusPaymentSecurityCondition(
				sessionUser,
				false);

		List<BCiBonusPaymentItemOTO> bonusPaymentItemList = bonusDAO.getBonusPaymentItemList(
				bonusPaymentSecurityCondition.getMarketMandantCondition(),
				aCustomerId,
				aProtocolId,
				aBonusId,
				aDataFilter);
		Long bonusPaymentItemCount = bonusDAO.getBonusPaymentItemCount(
				bonusPaymentSecurityCondition.getMarketMandantCondition(),
				aCustomerId,
				aProtocolId,
				aBonusId,
				aDataFilter);

		BCnPermissionLevel bonusPaymentExportListPermissionLevel = bonusSecurityResolver.resolveBonusPaymentListExportPermissionLevel(
				sessionUser,
				aCustomerId,
				aProtocolId,
				aBonusId);
		BCnPermissionLevel bonusPaymentMarkingAsPaidPermissionLevel = bonusSecurityResolver.resolveBonusPaymentMarkingAsPaidPermissionLevel(
				sessionUser,
				aCustomerId,
				aProtocolId,
				aBonusId);
		BCnPermissionLevel bonusPaymentMarkingAsUnpaidPermissionLevel = bonusSecurityResolver.resolveBonusPaymentMarkingAsUnpaidPermissionLevel(
				sessionUser,
				aCustomerId,
				aProtocolId,
				aBonusId);
		BCnPermissionLevel bonusPaymentExportSelectionPreparationPermissionLevel = bonusSecurityResolver.resolveBonusPaymentExportSelectionPreparationPermissionLevel(
				sessionUser,
				aCustomerId,
				aProtocolId,
				aBonusId);

		BCiBonusPaymentBrowseViewOTO bonusPaymentBrowseViewOTO = bonusTOHelper.fillBonusPaymentBrowseViewOTO(
				new BCcgdBonusPaymentBrowseViewOTO(),
				bonusPaymentItemList,
				bonusPaymentItemCount,
				bonusPaymentExportListPermissionLevel,
				bonusPaymentMarkingAsPaidPermissionLevel,
				bonusPaymentMarkingAsUnpaidPermissionLevel,
				bonusPaymentExportSelectionPreparationPermissionLevel);

		return bonusPaymentBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiGridConfigurationOTO modifyBonusPaymentGridConfiguration(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			BCnBonusPaymentGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCiSessionUser sessionUser = getSessionUser();

		checkBonusPaymentSecurityAccess(
				sessionUser,
				aCustomerId,
				aProtocolId,
				aBonusId,
				bonusSecurityResolver::resolveBonusPaymentListViewingPermissionLevel);

		Set<String> hiddenFieldNameSet = createBonusPaymentGridHiddenFieldNameSet(sessionUser);
		modifyGridConfiguration(aGridConfiguration, null, null, hiddenFieldNameSet);

		return aGridConfiguration;
	}

	private Set<String> createBonusPaymentGridHiddenFieldNameSet(
			BCiSessionUser aSessionUser) {

		Set<String> hiddenFieldNameSet = appendHiddenMarketAndMandantGridFields(
				aSessionUser,
				null,
				BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.MARKET_NAME,
				BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.MANDANT);

		return hiddenFieldNameSet;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public String getBonusPaymentBrowseExportAsyncProcess(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			BCiExportDataFilterITO<?> aFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		checkBonusPaymentSecurityAccess(
				sessionUser,
				aCustomerId,
				aProtocolId,
				aBonusId,
				bonusSecurityResolver::resolveBonusPaymentListExportPermissionLevel);

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createBonusPaymentBrowseExport(
						sessionUser,
						aProtocolId,
						aCustomerId,
						aBonusId,
						aFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId createBonusPaymentBrowseExport(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId,
			BCcDataId aBonusId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();

		BCiGeneralMarketMandantSecurityCondition bonusPaymentSecurityCondition = bonusSecurityResolver.resolveBonusPaymentSecurityCondition(
				aSessionUser,
				false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) filter -> bonusDAO.getBonusPaymentItemList(
						bonusPaymentSecurityCondition.getMarketMandantCondition(),
						aCustomerId,
						aProtocolId,
						aBonusId,
						filter));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public String getMarkBonusPaymentAsPaidAsyncProcess(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		checkBonusPaymentSecurityAccess(
				sessionUser,
				aCustomerId,
				aProtocolId,
				aBonusId,
				bonusSecurityResolver::resolveBonusPaymentMarkingAsPaidPermissionLevel);

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> changeBonusPaymentIsPaid(
						sessionUser,
						true,
						aCustomerId,
						aProtocolId,
						aBonusId,
						aDataFilter,
						aProcessTask));

		return pId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public String getMarkBonusPaymentAsUnpaidAsyncProcess(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		checkBonusPaymentSecurityAccess(
				sessionUser,
				aCustomerId,
				aProtocolId,
				aBonusId,
				bonusSecurityResolver::resolveBonusPaymentMarkingAsUnpaidPermissionLevel);

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> changeBonusPaymentIsPaid(
						sessionUser,
						false,
						aCustomerId,
						aProtocolId,
						aBonusId,
						aDataFilter,
						aProcessTask));

		return pId;
	}

	private void changeBonusPaymentIsPaid(
			BCiSessionUser aSessionUser,
			boolean aIsPaid,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			BCiDataFilterITO<?> aDataFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();

		BCiGeneralMarketMandantSecurityCondition bonusPaymentSecurityCondition = bonusSecurityResolver.resolveBonusPaymentSecurityCondition(
				aSessionUser,
				true);

		BCiExternalEssorProvider essorProvider = getExternalProviderManager().getEssorProvider();
		BCcDataId externalSystemId = essorProvider.getExternalSystemId();

		List<BCcDataId> bonusPaymentList = bonusDAO.getBonusPaymentIdList(
				bonusPaymentSecurityCondition.getMarketMandantCondition(),
				aCustomerId,
				aProtocolId,
				aBonusId,
				!aIsPaid,
				!aIsPaid ? false : null,
				!aIsPaid ? Collections.singletonList(externalSystemId) : null,
				aDataFilter);

		if (bonusPaymentList.isEmpty()) {
			return;
		}

		BCiProgressHolder progressHolder;
		if (aProcessTask != null) {
			progressHolder = new BCcProgressHolder(aProcessTask, bonusPaymentList.size());
		}
		else {
			progressHolder = null;
		}

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);
		for (BCcDataId bonusPaymentId : bonusPaymentList) {
			BCcBonusPaymentEO bonusPaymentEO = bonusDAO.getBonusPayment(bonusPaymentId, LockMode.PESSIMISTIC_WRITE);

			if (progressHolder != null) {
				progressHolder.update();
			}

			if (aIsPaid == bonusPaymentEO.isPaid()) {
				continue;
			}
			if (!aIsPaid) {
				boolean externalBonusPaymentExist = bonusPaymentEO.getExternalBonusPaymentCollection().stream()
						.anyMatch(e -> BCsObjectUtils.objectsEqual(e.getExternalSystem().getExternalSystemId(), externalSystemId));

				if (externalBonusPaymentExist) {
					continue;
				}
			}

			bonusPaymentEO.setPaid(aIsPaid);
			if (aIsPaid) {
				bonusPaymentEO.setPaidBy(modificationContext.getModificationUser());
				bonusPaymentEO.setPaidAt(modificationContext.getModificationDate());
			}
			else {
				bonusPaymentEO.setPaidBy(null);
				bonusPaymentEO.setPaidAt(null);
			}
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public String getPrepareBonusPaymentExportSelectionAsyncProcess(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		checkBonusPaymentSecurityAccess(
				sessionUser,
				aCustomerId,
				aProtocolId,
				aBonusId,
				bonusSecurityResolver::resolveBonusPaymentExportSelectionPreparationPermissionLevel);

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> prepareBonusPaymentExportSelection(
						sessionUser,
						aCustomerId,
						aProtocolId,
						aBonusId,
						aDataFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId prepareBonusPaymentExportSelection(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			BCiDataFilterITO<?> aDataFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();

		BCiGeneralMarketMandantSecurityCondition bonusPaymentSecurityCondition = bonusSecurityResolver.resolveBonusPaymentSecurityCondition(
				aSessionUser,
				true);

		BCcTransactionEO transactionEO = createBonusPaymentExportSelectionTransaction(aSessionUser, aCustomerId, aProtocolId, aBonusId);

		List<BCcBonusPaymentEO> bonusPaymentList = bonusDAO.getBonusPaymentList(
				bonusPaymentSecurityCondition.getMarketMandantCondition(),
				aCustomerId,
				aProtocolId,
				aBonusId,
				BCnProtocolLevel.NATIONAL,
				BCnSalesType.INDIRECT,
				aDataFilter);

		for (BCcBonusPaymentEO bonusPaymentEO : bonusPaymentList) {
			BCcBonusPaymentTransactionEO bonusPaymentTransactionEO = new BCcBonusPaymentTransactionEO();
			bonusPaymentTransactionEO.setBonusPayment(bonusPaymentEO);
			bonusPaymentTransactionEO.setTransaction(transactionEO);
			bonusPaymentTransactionEO.setSelected(true);
			bonusPaymentTransactionEO.setOriginalChangeTimestamp(bonusPaymentEO.getChangeTimestamp());

			bonusDAO.insertBonusPaymentTransaction(bonusPaymentTransactionEO);
		}

		if (aProcessTask != null) {
			aProcessTask.setData(transactionEO.getTransactionId());
		}
		return transactionEO.getTransactionId();
	}

	private BCcTransactionEO createBonusPaymentExportSelectionTransaction(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId) {

		BCcDataId dataId = resolveBonusPaymentExportSelectionTransactionDataId(aCustomerId, aProtocolId, aBonusId);
		BCcTransactionEO transactionEO = createTransaction(
				aSessionUser,
				BCnTransactionContext.BONUS_PAYMENT_EXPORT_SELECTION_LIST,
				null,
				dataId);
		return transactionEO;
	}

	private BCcDataId resolveBonusPaymentExportSelectionTransactionDataId(BCcDataId aCustomerId, BCcDataId aProtocolId, BCcDataId aBonusId) {
		if (aCustomerId != null) {
			return aCustomerId;
		}

		if (aProtocolId != null) {
			return aProtocolId;
		}

		return aBonusId;
	}

	private void validateBonusPaymentExportSelectionListTransaction(
			BCiSessionUser aSessionUser,
			BCcDataId aTransactionId,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId) {

		BCcDataId dataId = resolveBonusPaymentExportSelectionTransactionDataId(aCustomerId, aProtocolId, aBonusId);

		validateTransaction(aSessionUser, aTransactionId, BCnTransactionContext.BONUS_PAYMENT_EXPORT_SELECTION_LIST, null, dataId);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiBonusPaymentExportSelectionBrowseViewOTO getBonusPaymentExportSelectionBrowseView(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();

		checkBonusPaymentSecurityAccess(
				sessionUser,
				aCustomerId,
				aProtocolId,
				aBonusId,
				bonusSecurityResolver::resolveBonusPaymentExportSelectionListViewingPermissionLevel);

		validateBonusPaymentExportSelectionListTransaction(sessionUser, aTransactionId, aCustomerId, aProtocolId, aBonusId);

		BCiGeneralMarketMandantSecurityCondition bonusPaymentSecurityCondition = bonusSecurityResolver.resolveBonusPaymentSecurityCondition(
				sessionUser,
				false);

		List<BCiBonusPaymentExportSelectionItemOTO> bonusPaymentExportSelectionItemList = bonusDAO.getBonusPaymentExportSelectionItemList(
				bonusPaymentSecurityCondition.getMarketMandantCondition(),
				aTransactionId,
				aDataFilter);
		Long bonusPaymentExportSelectionItemCount = bonusDAO.getBonusPaymentExportSelectionItemCount(
				bonusPaymentSecurityCondition.getMarketMandantCondition(),
				aTransactionId,
				aDataFilter);

		BCnPermissionLevel bonusPaymentExportSelectionExportListPermissionLevel = bonusSecurityResolver.resolveBonusPaymentExportSelectionListExportPermissionLevel(
				sessionUser,
				aCustomerId,
				aProtocolId,
				aBonusId);
		BCnPermissionLevel bonusPaymentExportGenerationPermissionLevel = bonusSecurityResolver.resolveGenerateBonusPaymentExportPermissionLevel(
				sessionUser,
				aCustomerId,
				aProtocolId,
				aBonusId);

		BCiBonusPaymentExportSelectionBrowseViewOTO bonusPaymentExportSelectionBrowseViewOTO = bonusTOHelper.fillBonusPaymentExportSelectionBrowseViewOTO(
				new BCcgdBonusPaymentExportSelectionBrowseViewOTO(),
				bonusPaymentExportSelectionItemList,
				bonusPaymentExportSelectionItemCount,
				bonusPaymentExportSelectionExportListPermissionLevel,
				bonusPaymentExportGenerationPermissionLevel);

		return bonusPaymentExportSelectionBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiGridConfigurationOTO modifyBonusPaymentExportSelectionGridConfiguration(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			BCnBonusPaymentExportSelectionGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCiSessionUser sessionUser = getSessionUser();

		checkBonusPaymentSecurityAccess(
				sessionUser,
				aCustomerId,
				aProtocolId,
				aBonusId,
				bonusSecurityResolver::resolveBonusPaymentExportSelectionListViewingPermissionLevel);

		Set<String> hiddenFieldNameSet = createBonusPaymentExportSelectionGridHiddenFieldNameSet(sessionUser);
		modifyGridConfiguration(aGridConfiguration, null, null, hiddenFieldNameSet);

		return aGridConfiguration;
	}

	private Set<String> createBonusPaymentExportSelectionGridHiddenFieldNameSet(BCiSessionUser aSessionUser) {

		Set<String> hiddenFieldNameSet = appendHiddenMarketAndMandantGridFields(
				aSessionUser,
				null,
				BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.MARKET_NAME,
				BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.MANDANT);

		return hiddenFieldNameSet;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public String getBonusPaymentExportSelectionBrowseExportAsyncProcess(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			BCcDataId aTransactionId,
			BCiExportDataFilterITO<?> aFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		checkBonusPaymentSecurityAccess(
				sessionUser,
				aCustomerId,
				aProtocolId,
				aBonusId,
				bonusSecurityResolver::resolveBonusPaymentExportSelectionListExportPermissionLevel);

		validateBonusPaymentExportSelectionListTransaction(sessionUser, aTransactionId, aCustomerId, aProtocolId, aBonusId);

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createBonusPaymentExportSelectionBrowseExport(
						sessionUser,
						aTransactionId,
						aFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId createBonusPaymentExportSelectionBrowseExport(
			BCiSessionUser aSessionUser,
			BCcDataId aTransactionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();

		BCiGeneralMarketMandantSecurityCondition bonusPaymentSecurityCondition = bonusSecurityResolver.resolveBonusPaymentSecurityCondition(
				aSessionUser,
				false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) filter -> bonusDAO.getBonusPaymentExportSelectionItemList(
						bonusPaymentSecurityCondition.getMarketMandantCondition(),
						aTransactionId,
						filter));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public String getBonusPaymentExportAsyncProcess(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		checkBonusPaymentSecurityAccess(
				sessionUser,
				aCustomerId,
				aProtocolId,
				aBonusId,
				bonusSecurityResolver::resolveGenerateBonusPaymentExportPermissionLevel);

		validateBonusPaymentExportSelectionListTransaction(sessionUser, aTransactionId, aCustomerId, aProtocolId, aBonusId);

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createBonusPaymentExport(
						sessionUser,
						aTransactionId,
						aFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId createBonusPaymentExport(
			BCiSessionUser aSessionUser,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		List<BCcDataId> bonusPaymentIdList = bonusDAO.getBonusPaymentIdSelectionList(aTransactionId, aFilter);

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		Iterator<BCcDataId> bonusPaymentIdIterator = bonusPaymentIdList.iterator();

		while (bonusPaymentIdIterator.hasNext()) {
			BCcDataId bonusPaymentId = bonusPaymentIdIterator.next();

			BCcBonusPaymentEO bonusPaymentEO = bonusDAO.getBonusPayment(bonusPaymentId, LockMode.PESSIMISTIC_WRITE);
			if (bonusPaymentEO.isPaid()) {
				bonusPaymentIdIterator.remove();
			}
			else {
				bonusPaymentEO.setPaid(true);
				bonusPaymentEO.setPaidBy(modificationContext.getModificationUser());
				bonusPaymentEO.setPaidAt(modificationContext.getModificationDate());
			}
		}

		bonusDAO.flush();

		BCiExternalEssorProvider essorProvider = getExternalProviderManager().getEssorProvider();
		BCcDataId externalSystemLogId = essorProvider.exportInternalData(aSessionUser, bonusPaymentIdList);

		BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(externalSystemLogId, LockMode.NONE);
		BCcDocumentEO documentEO = externalSystemLogEO.getDocument();

		if (documentEO == null) {
			throw new IllegalStateException("The ESSOR export was generated but the file wasn't associated to the external system log!");
		}
		if (aProcessTask != null) {
			aProcessTask.setData(documentEO.getDocumentId());
		}

		return documentEO.getDocumentId();
	}

	private void checkBonusPaymentSecurityAccess(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			BCiBonusPaymentPermissionLevelFunction aPermissionLevelSupplier) {

		BCnPermissionLevel permissionLevel = aPermissionLevelSupplier.apply(aSessionUser, aCustomerId, aProtocolId, aBonusId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("The user has not access to the bonus payment action!");
		}
	}

	/* Supportive methods */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiMandantKeyValueOTO> getAvailableMandantList(BCcDataId aMarketId) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiGeneralMarketMandantSecurityCondition bonusSecurityCondition = bonusSecurityResolver.resolveBonusSecurityCondition(
				sessionUser,
				true);

		List<BCiMandantKeyValueOTO> mandantList = systemTOResolver.getAvailableMandantKeyValueList(
				bonusSecurityCondition.getMarketMandantCondition(),
				aMarketId);

		return mandantList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiAreaAssigmentOTO> getAvailableBonusOwnerAreaList(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCnBonusPerimeter aBonusPerimeter,
			BCcDataId aBonusId,
			String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketId, aMandantId);
		BCcBonusEO bonusEO = aBonusId == null ? null : bonusDAO.getBonus(aBonusId, LockMode.NONE);

		if (bonusEO != null && !BCsObjectUtils.objectsEqual(marketMandantEO, bonusEO.getMarketMandant())) {
			throw new IllegalArgumentException(
					"Invalid bonus [" + aBonusId + "] context! It doesn't belong to the market mandant [" + marketMandantEO.getMarketMandantId()
							+ "]!");
		}

		BCiGeneralMarketMandantSecurityCondition bonusSecurityCondition = bonusSecurityResolver.resolveBonusSecurityCondition(
				sessionUser,
				true);
		validateMarketMandant(bonusSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		BCnBonusPerimeter bonusPerimeter = resolveBonusPerimeter(aBonusPerimeter, bonusEO);

		List<BCiAreaAssigmentOTO> availableBonusOwnerAreaList;
		if (BCnBonusPerimeter.INTERNATIONAL.equals(bonusPerimeter) || BCnBonusPerimeter.NATIONAL.equals(bonusPerimeter)) {
			availableBonusOwnerAreaList = systemTOResolver.getKamDistrictAssigmentList(marketMandantEO.getMarketId(), true, aSearchPattern);
		}
		else if (BCnBonusPerimeter.LOCAL.equals(bonusPerimeter)) {
			availableBonusOwnerAreaList = systemTOResolver.getSalesAreaAssigmentList(
					marketMandantEO.getMarketMandantId(),
					Set.of(BCnSalesAreaType.ZONE_MANAGER),
					null,
					true,
					aSearchPattern);
		}
		else {
			throw new IllegalStateException("Unknown bonus perimeter [" + bonusPerimeter + "]!");
		}

		return availableBonusOwnerAreaList;
	}

	private BCnBonusPerimeter resolveBonusPerimeter(BCnBonusPerimeter aBonusPerimeter, BCcBonusEO aBonusEO) {

		if (aBonusEO != null) {
			return aBonusEO.getBonusPerimeter();
		}
		return aBonusPerimeter;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnBonusState> getAvailableBonusStateList(
			BCcDataId aBonusId,
			BCcDataId aBonusOwnerAreaId,
			BCnBonusType aBonusType) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCcBonusEO bonusEO = aBonusId != null ? bonusDAO.getBonus(aBonusId, LockMode.NONE) : null;

		return resolveAvailableBonusStateList(bonusEO, aBonusOwnerAreaId);
	}

	private List<BCnBonusState> resolveAvailableBonusStateList(BCcBonusEO aBonusEO, BCcDataId aBonusOwnerAreaId) {

		List<BCnBonusState> availableBonusStateList = bonusStateResolver.resolveAvailableBonusStateList(aBonusEO, aBonusOwnerAreaId);

		return availableBonusStateList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnBonusCalculationType> getAvailableCalculationTypeList(BCcDataId aBonusId) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);

		return resolveAvailableCalculationTypeList(bonusEO.getBonusType());
	}

	private List<BCnBonusCalculationType> resolveAvailableCalculationTypeList(BCnBonusType aBonusType) {

		switch (aBonusType) {
		case VOLUME:
		case RANGE:
			return List.of(
					BCnBonusCalculationType.AMOUNT_PER_CAR,
					BCnBonusCalculationType.AMOUNT_PER_THRESHOLD,
					BCnBonusCalculationType.SOLD_PRICE_PERCENTAGE,
					BCnBonusCalculationType.PRICE_PERCENTAGE);
		case LUMP:
			return List.of(BCnBonusCalculationType.AMOUNT_PER_CAR, BCnBonusCalculationType.AMOUNT_PER_THRESHOLD);
		default:
			throw new IllegalStateException("Unknown bonus type: " + aBonusType);
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiCustomerKeyValueOTO> findCustomers(BCcDataId aBonusId, String aSearchPattern, List<BCcDataId> aExcludedCustomerIdList) {
		Boolean isLeaser = null;
		BCnCustomerCareType customerCareType = null;
		List<BCcDataId> excludedCustomerIdList = aExcludedCustomerIdList != null ? new ArrayList<>(aExcludedCustomerIdList) : new ArrayList<>();
		if (aBonusId != null) {
			BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
			BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);
			if (BCnBonusRecipientType.CUSTOMER.equals(bonusEO.getBonusRecipientType())) {
				isLeaser = false;
			}
			else if (BCnBonusRecipientType.LEASER.equals(bonusEO.getBonusRecipientType())) {
				isLeaser = true;
			}
			customerCareType = BCnBonusPerimeter.LOCAL.equals(bonusEO.getBonusPerimeter())
					? BCnCustomerCareType.DEALER
					: BCnCustomerCareType.KEY_ACCOUNT_MANAGER;

			bonusEO.getBonusCustomerCollection().stream()
					.filter(BCcBonusCustomerEO::isBonusRecipient)
					.map(e -> e.getCustomer().getCustomerId())
					.forEach(excludedCustomerIdList::add);
		}

		return findCustomers(aBonusId, aSearchPattern, customerCareType, excludedCustomerIdList, isLeaser, null, null, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiCustomerKeyValueOTO> findCustomerForExclusion(
			BCcDataId aBonusId,
			String aSearchPattern,
			List<BCcDataId> aExcludedCustomerIdList) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);

		Set<BCcDataId> customerIdSet = bonusEO.getBonusCustomerCollection().stream()
				.filter(e -> resolveIsEffectiveBonusCustomer(bonusEO, e))
				.map(e -> e.getCustomer().getCustomerId())
				.collect(Collectors.toSet());
		return findCustomers(aBonusId, aSearchPattern, null, aExcludedCustomerIdList, false, null, null, customerIdSet);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiCustomerKeyValueOTO> findCustomerSubsidiaries(
			BCcDataId aBonusId, String aSearchPattern, List<BCcDataId> aExcludedCustomerIdList) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);

		Set<BCcDataId> customerIdSet = bonusEO.getBonusCustomerCollection().stream()
				.filter(e -> resolveIsEffectiveBonusCustomer(bonusEO, e))
				.map(e -> e.getCustomer().getCustomerId())
				.collect(Collectors.toSet());

		return findCustomers(aBonusId, aSearchPattern, null, aExcludedCustomerIdList, false, customerIdSet, null, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiCustomerKeyValueOTO> findLeasers(
			BCcDataId aBonusId, String aSearchPattern, List<BCcDataId> aExcludedCustomerIdList) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);

		Set<BCcDataId> customerIdSet = bonusEO.getBonusCustomerCollection().stream()
				.filter(e -> resolveIsEffectiveBonusCustomer(bonusEO, e))
				.map(e -> e.getCustomer().getCustomerId())
				.collect(Collectors.toSet());

		return findCustomers(aBonusId, aSearchPattern, null, aExcludedCustomerIdList, true, null, customerIdSet, null);
	}

	private boolean resolveIsEffectiveBonusCustomer(BCcBonusEO aBonusEO, BCcBonusCustomerEO aBonusCustomerEO) {
		boolean isBroker = BCnBonusRecipientType.BROKER.equals(aBonusEO.getBonusRecipientType());
		return !isBroker || !aBonusCustomerEO.isBonusRecipient();
	}

	private List<BCiCustomerKeyValueOTO> findCustomers(
			BCcDataId aBonusId,
			String aSearchPattern,
			BCnCustomerCareType aCustomerCareType,
			List<BCcDataId> aExcludedCustomerIdList,
			Boolean aIsLeaser,
			Collection<BCcDataId> aMasterCustomerIdCollection,
			Collection<BCcDataId> aCustomerLeaserIdCollection,
			Collection<BCcDataId> aLeaserCustomerIdCollection) {

		BCiSessionUser sessionUser = getSessionUser();
		BCcDataId marketId;
		if (aBonusId != null) {
			BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
			BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);

			marketId = bonusEO.getMarket().getMarketId();
		}
		else {
			marketId = sessionUser.getCurrentMarketId();
		}

		BCcDataId[] excludedCustomerIds;
		if (aExcludedCustomerIdList == null || aExcludedCustomerIdList.isEmpty()) {
			excludedCustomerIds = null;
		}
		else {
			excludedCustomerIds = aExcludedCustomerIdList.toArray(BCcDataId[]::new);
		}

		List<BCiCustomerKeyValueOTO> customerList = customerTOResolver.findCustomers(
				sessionUser,
				marketId,
				null,
				null,
				aCustomerCareType,
				aMasterCustomerIdCollection,
				aCustomerLeaserIdCollection,
				aLeaserCustomerIdCollection,
				aIsLeaser,
				null,
				excludedCustomerIds,
				aSearchPattern,
				false);
		return customerList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> findCarModels(
			BCcDataId aBonusId, String aSearchPattern, List<BCcDataId> aExcludedCarModelIdList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();
		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);

		BCcDataId marketMandantId = bonusEO.getMarketMandant().getMarketMandantId();

		List<BCcCarModelEO> recordList = carModelDAO.getCarModelList(
				marketMandantId,
				null,
				null,
				Set.of(BCnCarModelType.MANUAL, BCnCarModelType.IMPORT),
				null,
				null,
				null, aExcludedCarModelIdList,
				aSearchPattern);

		List<BCiKeyValueOTO<BCcDataId, String>> carModelList = recordList.stream()
				.map(e -> bonusTOHelper.fillCarModelKeyValueOTO(new BCcgdKeyValueOTO<>(), e))
				.collect(Collectors.toList());

		return carModelList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiProtocolKeyValueOTO> findProtocols(
			BCcDataId aBonusId,
			List<BCcDataId> aCustomerIdList,
			List<BCcDataId> aExcludedProtocolIdList) {

		if (aCustomerIdList.isEmpty()) {
			return Collections.emptyList();
		}

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);
		BCcDataId marketMandantId = bonusEO.getMarketMandantId();

		List<BCcDataId> customerIdList = new ArrayList<>(aCustomerIdList);
		List<BCcCustomerEO> customerList = customerDAO.getCustomerList(customerIdList);
		for (BCcCustomerEO customerEO : customerList) {
			if (BCnCustomerRelationType.MASTER.equals(customerEO.getCustomerRelationType())) {
				customerEO.getSlaveCustomerCollection().stream().map(BCcCustomerEO::getCustomerId).forEach(customerIdList::add);
			}
		}

		/* HPTASK simon.kohout 07.03.2022 13:17 o	In case of parent company, show also the former protocols of the subsidiaries ? - solve protocolItem (customerId for remove customer) */
		List<BCiProtocolKeyValueOTO> protocolList = protocolTOResolver.findProtocols(
				sessionUser,
				marketMandantId,
				customerIdList,
				null,
				null,
				aExcludedProtocolIdList);

		return protocolList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BONUS_SECURITY_ACTION.UPDATE_BONUSES)
	public void updateBonuses() {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCsConcurrencyUtils.executeInPagedBatch(
				(BCcDataId aLastId, Integer aRecordCount) -> bonusDAO.getBonusIdList(
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						aLastId,
						aRecordCount),
				aBonusId -> {
					bonusCoreService.updateBonus(sessionUser, aBonusId);
					bonusCoreService.updateBonusPayments(aBonusId);
				},
				500,
				10,
				getTransactionalOptimisticConcurrencyMediator(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameListForBonusPayment() {

		BCiGeneralMarketMandantSecurityCondition bonusPaymentSecurityCondition = bonusSecurityResolver.resolveBonusPaymentSecurityCondition(
				getSessionUser(),
				false);

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				bonusPaymentSecurityCondition.getMarketMandantCondition(),
				true);

		return availableMarketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnMandant> getAvailableFilterMandantListForBonusPayment() {

		BCiGeneralMarketMandantSecurityCondition bonusPaymentSecurityCondition = bonusSecurityResolver.resolveBonusPaymentSecurityCondition(
				getSessionUser(),
				false);

		List<BCnMandant> availableMandantList = systemTOResolver.getAvailableMandantList(
				bonusPaymentSecurityCondition.getMarketMandantCondition(),
				null);

		return availableMandantList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameListForBonusPaymentExportSelection() {

		BCiGeneralMarketMandantSecurityCondition bonusPaymentExportSelectionSecurityCondition = bonusSecurityResolver.resolveBonusPaymentExportSelectionSecurityCondition(
				getSessionUser(),
				false);

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				bonusPaymentExportSelectionSecurityCondition.getMarketMandantCondition(),
				true);

		return availableMarketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnMandant> getAvailableFilterMandantListForBonusPaymentExportSelection() {
		BCiGeneralMarketMandantSecurityCondition bonusPaymentExportSelectionSecurityCondition = bonusSecurityResolver.resolveBonusPaymentExportSelectionSecurityCondition(
				getSessionUser(),
				false);

		List<BCnMandant> availableMandantList = systemTOResolver.getAvailableMandantList(
				bonusPaymentExportSelectionSecurityCondition.getMarketMandantCondition(),
				null);

		return availableMandantList;
	}

	@FunctionalInterface
	private interface BCiBonusPaymentPermissionLevelFunction {

		/**
		 * Resolves the "bonus payment" permission level
		 *
		 * @param aSessionUser the session user
		 * @param aCustomerId the identifier of the customer
		 * @param aProtocolId the identifier of the protocol
		 * @param aBonusId the identifier of the bonus
		 * @return the permission level
		 */
		BCnPermissionLevel apply(BCiSessionUser aSessionUser, BCcDataId aCustomerId, BCcDataId aProtocolId, BCcDataId aBonusId);
	}

}