package com.bcpraha.prj.psafs.bl.facade.protocol;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.commons.lang3.tuple.Triple;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCcgdMessageOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCcMonthYear;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolSolicitationCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationCarPoolType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupPromoCodeSelectionType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupState;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCcgdBigDecimalCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCcgdIntegerCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCcgdStringCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBigDecimalCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiIntegerCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiStringCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.BCiProtocolSolicitationCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService.BCiProtocolSolicitationScoreEvaluationResult;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService.BCiProtocolSolicitationScoringKpiValue;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCnTransactionContext;
import com.bcpraha.prj.psafs.bl.facade.car.BCcCarTOHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.customer.BCcCustomerTOHelper;
import com.bcpraha.prj.psafs.bl.facade.protocol.request.BCcProtocolRequestCarModelCreationData;
import com.bcpraha.prj.psafs.bl.facade.protocol.request.BCcProtocolRequestStateResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.BCcCarBrandKey;
import com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.BCcProtocolSolicitationBasicStrategy;
import com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.BCcProtocolSolicitationResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.BCcProtocolSolicitationScoringGroupStrategy;
import com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.BCcProtocolSolicitationTOHelper;
import com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.BCiProtocolSolicitationStrategy;
import com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.BCiProtocolSolicitationStrategy.BCiProtocolSolicitationBaseData;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdSkippableMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiSkippableMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCcgdProtocolSolicitationCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCcgdProtocolSolicitationCarModelDataModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCcgdProtocolSolicitationCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCcgdProtocolSolicitationCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCcgdProtocolSolicitationCarPoolDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCcgdProtocolSolicitationCarPoolDescriptionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCcgdProtocolSolicitationCarPoolModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCcgdProtocolSolicitationCarPoolSegmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCcgdProtocolSolicitationCommentDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCcgdProtocolSolicitationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCcgdProtocolSolicitationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCcgdProtocolSolicitationProtocolInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCcgdScoringGroupKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarModelDataModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarPoolDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarPoolDescriptionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarPoolModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarPoolSegmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCommentDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCommentDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationProtocolInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiScoringGroupKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdProtocolSolicitationCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdProtocolSolicitationCarModelDataModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdProtocolSolicitationCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdProtocolSolicitationCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdProtocolSolicitationCarPoolDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdProtocolSolicitationCarPoolModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdProtocolSolicitationCarPoolSegmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdProtocolSolicitationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdProtocolSolicitationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdScoringGroupKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentDescriptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestContactPersonEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestSolicitationScoringKpiValueEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationCarPoolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationScoringKpiValueEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringKpiValueEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationFacade}
 * </p>
 * <p>
 * Description: Protocol solicitation facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2023 16:38
 */
@Service
public class BCcProtocolSolicitationFacade extends BCcCommonFacade implements BCiProtocolSolicitationFacade {

	private static final String PROTOCOL_SOLICITATION_ID_PARAM_NAME = "aProtocolSolicitationId";

	private static final String OTHER_CAR_BRAND_CODE = "other";

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCcCarTOHelper carTOHelper;

	@Autowired
	private BCcCustomerTOHelper customerTOHelper;

	@Autowired
	private BCcProtocolSolicitationTOHelper protocolSolicitationTOHelper;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiProtocolTOResolver protocolTOResolver;

	@Autowired
	private BCcProtocolSolicitationResolver protocolSolicitationResolver;

	@Autowired
	private BCcProtocolRequestStateResolver protocolRequestStateResolver;

	@Autowired
	private BCcProtocolSolicitationBasicStrategy protocolSolicitationBasicStrategy;

	@Autowired
	private BCcProtocolSolicitationScoringGroupStrategy protocolSolicitationScoringGroupStrategy;

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolSolicitationDataOTO getProtocolSolicitationDataForNew(BCcDataId aCustomerId, BCcDataId aDealerId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCcDataId dealerId = aDealerId != null ? aDealerId : sessionUser.getCurrentDealerId();

		BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolSolicitationCreationPermissionLevel(
				sessionUser,
				aCustomerId,
				dealerId,
				null);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User can not create protocol solicitation!");
		}

		BCiDaoManager daoManager = getDaoManager();

		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		BCcDealerEO dealerEO = dealerDAO.getDealer(dealerId, LockMode.NONE);
		BCcMarketMandantEO marketMandantEO = dealerEO.getMarketMandant();

		BCiProtocolSolicitationStrategy protocolSolicitationStrategy = resolveProtocolSolicitationStrategy(
				marketMandantEO,
				dealerEO);
		BCiProtocolSolicitationBaseData protocolSolicitationBaseData = protocolSolicitationStrategy.resolveDefaultProtocolSolicitationBaseData(
				customerEO,
				marketMandantEO);

		BCcProtocolSolicitationEO protocolSolicitationEO = createProtocolSolicitation(
				sessionUser,
				protocolSolicitationBaseData,
				customerEO,
				dealerEO,
				null);
		generateProtocolSolicitationCarPool(protocolSolicitationStrategy, protocolSolicitationEO, true);
		updateProtocolSolicitationCarModels(
				protocolSolicitationStrategy,
				protocolSolicitationEO,
				protocolSolicitationStrategy.resolveDefaultCarModelDataUpdater(protocolSolicitationEO));

		validateProtocolSolicitationContextConsistency(protocolSolicitationEO);

		BCiProtocolSolicitationDataOTO protocolSolicitationDataOTO = resolveProtocolSolicitationData(
				sessionUser,
				protocolSolicitationStrategy,
				protocolSolicitationEO);
		return protocolSolicitationDataOTO;
	}

	private BCiProtocolSolicitationDataOTO resolveProtocolSolicitationData(
			BCiSessionUser aSessionUser,
			BCiProtocolSolicitationStrategy aProtocolSolicitationStrategy,
			BCcProtocolSolicitationEO aProtocolSolicitationEO) {

		BCcProtocolSolicitationTransactionEO protocolSolicitationTransactionEO = aProtocolSolicitationEO.getProtocolSolicitationTransaction();
		BCcCustomerEO customerEO = protocolSolicitationTransactionEO.getCustomer();

		BCiProtocolSolicitationCommentDataOTO protocolSolicitationCommentDataOTO = protocolSolicitationTOHelper.fillProtocolSolicitationCommentDataOTO(
				new BCcgdProtocolSolicitationCommentDataOTO());
		BCiCustomerInfoOTO customerInfoOTO = customerTOHelper.fillCustomerInfoOTO(
				new BCcgdCustomerInfoOTO(),
				customerEO,
				BCnPermissionLevel.HIDDEN);
		BCiProtocolSolicitationProtocolInfoOTO protocolSolicitationProtocolInfoOTO = protocolSolicitationTOHelper.fillProtocolSolicitationProtocolInfoOTO(
				new BCcgdProtocolSolicitationProtocolInfoOTO(),
				aProtocolSolicitationEO.getProtocol());
		BCiProtocolSolicitationCarPoolDataOTO protocolSolicitationCarPoolDataOTO = resolveProtocolSolicitationCarPoolDataOTO(
				aSessionUser,
				aProtocolSolicitationStrategy, aProtocolSolicitationEO
		);

		boolean protocolTypeSelectionSupported = aProtocolSolicitationStrategy.isProtocolTypeSelectionSupported();
		boolean scoringGroupSelectionSupported = aProtocolSolicitationStrategy.isScoringGroupSelectionSupported();

		BCigdScoringGroupKeyValueOTO scoringGroupKeyValueOTO = resolveScoringGroupKeyValueOTO(aProtocolSolicitationEO.getScoringGroup());

		BCnPermissionLevel protocolSolicitationSelectionApplyingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationSelectionApplyingPermissionLevel(
				aSessionUser,
				aProtocolSolicitationEO.getProtocolSolicitationId());
		BCnPermissionLevel protocolSolicitationCarPoolApplyingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationCarPoolApplyingPermissionLevel(
				aSessionUser,
				aProtocolSolicitationEO.getProtocolSolicitationId());
		BCnPermissionLevel protocolSolicitationCarModelApplyingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationCarModelApplyingPermissionLevel(
				aSessionUser,
				aProtocolSolicitationEO.getProtocolSolicitationId());
		BCnPermissionLevel protocolSolicitationSubmittingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationSubmittingPermissionLevel(
				aSessionUser,
				aProtocolSolicitationEO.getProtocolSolicitationId());

		BCigdProtocolSolicitationDataOTO protocolSolicitationDataOTO = protocolSolicitationTOHelper.fillProtocolSolicitationDataOTO(
				new BCcgdProtocolSolicitationDataOTO(),
				customerInfoOTO,
				protocolSolicitationProtocolInfoOTO,
				protocolSolicitationCarPoolDataOTO,
				protocolSolicitationCommentDataOTO,
				aProtocolSolicitationEO,
				scoringGroupKeyValueOTO,
				protocolTypeSelectionSupported ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.HIDDEN,
				scoringGroupSelectionSupported ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.HIDDEN,
				protocolSolicitationSelectionApplyingPermissionLevel,
				protocolSolicitationCarPoolApplyingPermissionLevel,
				protocolSolicitationCarModelApplyingPermissionLevel,
				protocolSolicitationSubmittingPermissionLevel);
		return protocolSolicitationDataOTO;
	}

	private BCiProtocolSolicitationStrategy resolveProtocolSolicitationStrategy(BCcProtocolSolicitationTransactionEO aProtocolSolicitationTransactionEO) {

		BCcProtocolSolicitationEO protocolSolicitationEO = aProtocolSolicitationTransactionEO.getProtocolSolicitation();
		return resolveProtocolSolicitationStrategy(
				protocolSolicitationEO.getMarketMandant(),
				protocolSolicitationEO.getDealer());
	}

	private BCiProtocolSolicitationStrategy resolveProtocolSolicitationStrategy(
			BCcMarketMandantEO aMarketMandantEO,
			BCcDealerEO aDealerEO) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(aMarketMandantEO.getMarketMandantId());
		if (systemConfigurationEO.isScoringToolSupported() && (systemConfigurationEO.isScoringToolSupportedForAllDealers() || aDealerEO == null
				|| aDealerEO.isScoringToolSupported())) {
			return protocolSolicitationScoringGroupStrategy;
		}

		return protocolSolicitationBasicStrategy;
	}

	private BCcProtocolSolicitationEO createProtocolSolicitation(
			BCiSessionUser aSessionUser,
			BCiProtocolSolicitationBaseData aProtocolSolicitationBaseData,
			BCcCustomerEO aCustomerEO,
			BCcDealerEO aDealerEO, BCcProtocolSolicitationEO aOriginalProtocolSolicitationEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcDealerPersonEO dealerPersonEO = null;
		if (aDealerEO != null) {
			dealerPersonEO = dealerDAO.findDealerPerson(aDealerEO.getDealerId(), aSessionUser.getUserId());
			if (dealerPersonEO == null) {
				throw new IllegalStateException(
						"The dealer person doesn't exist for the dealer [" + aDealerEO.getDealerId() + "] and the user [" + aSessionUser.getUserId()
								+ "]!");
			}
		}

		BCcProtocolEO protocolEO = aProtocolSolicitationBaseData.getProtocol();
		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolSolicitationBaseData.getProtocolBaseCondition();

		BCcProtocolSolicitationEO protocolSolicitationEO = new BCcProtocolSolicitationEO();
		protocolSolicitationEO.setMarketMandant(aProtocolSolicitationBaseData.getMarketMandant());
		protocolSolicitationEO.setDealer(aDealerEO);
		protocolSolicitationEO.setDealerPerson(dealerPersonEO);
		protocolSolicitationEO.setGeneratedProtocolSolicitation(aOriginalProtocolSolicitationEO != null);
		protocolSolicitationEO.setOriginalProtocolSolicitation(aOriginalProtocolSolicitationEO);
		protocolSolicitationEO.setProtocolSolicitationType(aProtocolSolicitationBaseData.getProtocolSolicitationType());
		protocolSolicitationEO.setScoringGroup(aProtocolSolicitationBaseData.getScoringGroup());
		protocolSolicitationEO.setPromoCode(aProtocolSolicitationBaseData.getPromoCode());
		protocolSolicitationEO.setProtocolBaseCondition(protocolBaseConditionEO);
		protocolSolicitationEO.setProtocol(protocolEO);
		protocolSolicitationEO.setCarPoolType(BCnProtocolSolicitationCarPoolType.LAST_SOLICITATION);
		protocolSolicitationEO.setReferenceDate(aProtocolSolicitationBaseData.getReferenceDate());
		protocolSolicitationEO.setManualSolicitation(aProtocolSolicitationBaseData.isForcedManualSolicitation());
		protocolSolicitationEO.setForcedManualSolicitation(aProtocolSolicitationBaseData.isForcedManualSolicitation());
		protocolSolicitationEO.setScoringLevel(null);
		protocolSolicitationEO.setStellantisFinancing(true);
		protocolSolicitationEO.setProtocolFinancingType(protocolEO != null ? protocolEO.getProtocolFinancingType() : null);
		protocolSolicitationEO.setComment(null);
		protocolSolicitationEO.setExcludedFromAnalysis(false);

		protocolDAO.insertProtocolSolicitation(protocolSolicitationEO);

		protocolDAO.flush();

		BCcTransactionEO transactionEO = createTransaction(
				aSessionUser,
				BCnTransactionContext.PROTOCOL_SOLICITATION,
				null,
				protocolSolicitationEO.getProtocolSolicitationId());

		BCcProtocolSolicitationTransactionEO protocolSolicitationTransactionEO = new BCcProtocolSolicitationTransactionEO();
		protocolSolicitationTransactionEO.setCustomer(aCustomerEO);
		protocolSolicitationTransactionEO.setProtocolSolicitation(protocolSolicitationEO);
		protocolSolicitationTransactionEO.setTransaction(transactionEO);
		protocolSolicitationTransactionEO.setCarPoolCommitted(false);
		protocolSolicitationTransactionEO.setCarModelDataCommitted(!aProtocolSolicitationBaseData.isCarModelDataCommitRequired());
		protocolSolicitationTransactionEO.setProtocolType(aProtocolSolicitationBaseData.getProtocolType());
		protocolSolicitationTransactionEO.setOriginalChangeDate(
				aProtocolSolicitationBaseData.getProtocol() != null ? aProtocolSolicitationBaseData.getProtocol().getChangeDate() : null);

		protocolDAO.insertProtocolSolicitationTransaction(protocolSolicitationTransactionEO);

		return protocolSolicitationEO;
	}

	private void generateProtocolSolicitationCarPool(
			BCiProtocolSolicitationStrategy aProtocolSolicitationStrategy,
			BCcProtocolSolicitationEO aProtocolSolicitationEO,
			boolean aGenerateAllCarPoolTypes) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCnProtocolSolicitationCarPoolType sourceCarPoolType = aProtocolSolicitationEO.getCarPoolType();
		List<BCnProtocolSolicitationCarPoolType> carPoolTypeList = aProtocolSolicitationStrategy.resolveAvailableCarPoolTypeList(
				aProtocolSolicitationEO.getMarketMandantId());

		List<BCcProtocolSolicitationCarPoolEO> originalProtocolSolicitationCarPool = new ArrayList<>(aProtocolSolicitationEO.getProtocolSolicitationCarPoolCollection());
		originalProtocolSolicitationCarPool.stream()
				.filter(e -> aGenerateAllCarPoolTypes || BCsObjectUtils.objectsEqual(sourceCarPoolType, e.getCarPoolType()))
				.forEach(protocolDAO::deleteProtocolSolicitationCarPool);

		protocolDAO.flush();

		if (!carPoolTypeList.contains(sourceCarPoolType)) {
			throw new IllegalArgumentException("Car pool type is not supported [" + sourceCarPoolType + "]!");
		}

		if (!aGenerateAllCarPoolTypes) {
			carPoolTypeList = List.of(sourceCarPoolType);
		}

		Set<BCcCarBrandKey> carBrandSet = new HashSet<>();
		Set<BCcCarSegmentEO> carSegmentSet = new HashSet<>();
		Map<BCnProtocolSolicitationCarPoolType, Map<Pair<BCcCarBrandKey, BCcCarSegmentEO>, Integer>> carPoolDataMap = new HashMap<>();
		Map<BCnProtocolSolicitationCarPoolType, Integer> totalCarCountMap = new HashMap<>();
		for (BCnProtocolSolicitationCarPoolType carPoolType : carPoolTypeList) {

			BCiProtocolSolicitationStrategy.BCiProtocolSolicitationCarPoolData carPoolData = aProtocolSolicitationStrategy.resolveCarPoolData(
					aProtocolSolicitationEO,
					carPoolType);
			carBrandSet.addAll(carPoolData.getCarBrandSet());
			carSegmentSet.addAll(carPoolData.getCarSegmentSet());
			carPoolDataMap.put(carPoolType, carPoolData.getCarCountMap());
			totalCarCountMap.put(carPoolType, carPoolData.getTotalCarCount());
		}

		if (aGenerateAllCarPoolTypes || carPoolTypeList.contains(sourceCarPoolType)) {
			aProtocolSolicitationEO.setExternalCarPoolTotalCount(totalCarCountMap.get(BCnProtocolSolicitationCarPoolType.EXTERNAL));
		}
		/* Set default car pool type */
		if (aGenerateAllCarPoolTypes && aProtocolSolicitationEO.getExternalCarPoolTotalCount() != null) {
			aProtocolSolicitationEO.setCarPoolType(BCnProtocolSolicitationCarPoolType.EXTERNAL);
		}

		for (Map.Entry<BCnProtocolSolicitationCarPoolType, Map<Pair<BCcCarBrandKey, BCcCarSegmentEO>, Integer>> entry : carPoolDataMap.entrySet()) {
			BCnProtocolSolicitationCarPoolType carPoolType = entry.getKey();
			Map<Pair<BCcCarBrandKey, BCcCarSegmentEO>, Integer> carCountMap = entry.getValue();
			for (BCcCarBrandKey carBrandKey : carBrandSet) {
				for (BCcCarSegmentEO carSegmentEO : carSegmentSet) {
					Pair<BCcCarBrandKey, BCcCarSegmentEO> key = Pair.of(carBrandKey, carSegmentEO);
					createProtocolSolicitationCarPool(
							aProtocolSolicitationEO,
							carPoolType,
							carBrandKey,
							carSegmentEO,
							carCountMap.get(key));
				}
			}
		}
	}

	private void createProtocolSolicitationCarPool(
			BCcProtocolSolicitationEO aProtocolSolicitationEO,
			BCnProtocolSolicitationCarPoolType aCarPoolType,
			BCcCarBrandKey aCarBrandKey,
			BCcCarSegmentEO aCarSegmentEO,
			Integer aCarCount) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolSolicitationCarPoolEO protocolSolicitationCarPoolEO = new BCcProtocolSolicitationCarPoolEO();
		protocolSolicitationCarPoolEO.setProtocolSolicitation(aProtocolSolicitationEO);
		protocolSolicitationCarPoolEO.setCarPoolType(aCarPoolType);
		protocolSolicitationCarPoolEO.setCarSegment(aCarSegmentEO);
		protocolSolicitationCarPoolEO.setOtherCarBrands(aCarBrandKey.isOtherCarBrand());
		protocolSolicitationCarPoolEO.setCarBrand(aCarBrandKey.getCarBrand());
		protocolSolicitationCarPoolEO.setCarBrandName(aCarBrandKey.getCarBrandName());
		protocolSolicitationCarPoolEO.setTotal(false);
		protocolSolicitationCarPoolEO.setCarCount(aCarCount);
		protocolDAO.insertProtocolSolicitationCarPool(protocolSolicitationCarPoolEO);

	}

	private void updateProtocolSolicitationCarModels(
			BCiProtocolSolicitationStrategy aProtocolSolicitationStrategy,
			BCcProtocolSolicitationEO aProtocolSolicitationEO,
			Consumer<BCcProtocolSolicitationCarModelEO> aDataUpdater) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolSolicitationEO.getProtocolBaseCondition();
		BCcProtocolEO protocolEO = aProtocolSolicitationEO.getProtocol();

		Map<BCcDataId, BCcProtocolCarModelEO> currentProtocolCarModelMap;
		if (protocolEO != null && protocolBaseConditionEO != null) {
			List<BCcProtocolCarModelEO> protocolCarModelList = protocolDAO.getProtocolCarModelList(
					protocolEO.getProtocolId(),
					null,
					aProtocolSolicitationEO.getReferenceDate(),
					aProtocolSolicitationEO.getReferenceDate(),
					null,
					null,
					null,
					null,
					null,
					false);

			currentProtocolCarModelMap = protocolCarModelList.stream().map(e -> {

				BCcDataId protocolBaseConditionCarModelId = protocolCoreService.findProtocolBaseConditionCarModel(
						protocolBaseConditionEO.getProtocolBaseConditionId(),
						e.getProtocolBaseConditionCarModel().getProtocolBaseConditionCarModelId(),
						protocolEO.getProtocolId());

				return Pair.of(protocolBaseConditionCarModelId, e);
			}).filter(e -> e.getLeft() != null).collect(Collectors.toMap(Pair::getKey, Pair::getValue));
		}
		else {
			currentProtocolCarModelMap = Collections.emptyMap();
		}

		Map<BCcCarModelEO, BCcProtocolSolicitationCarModelEO> protocolSolicitationCarModelMap = new HashMap<>(aProtocolSolicitationEO.getProtocolSolicitationCarModelCollection().size());
		BCcProtocolSolicitationCarModelEO protocolSolicitationOtherCarModelEO = null;
		for (BCcProtocolSolicitationCarModelEO protocolSolicitationCarModelEO : aProtocolSolicitationEO.getProtocolSolicitationCarModelCollection()) {
			if (protocolSolicitationCarModelEO.getCarModel() != null) {
				protocolSolicitationCarModelMap.put(protocolSolicitationCarModelEO.getCarModel(), protocolSolicitationCarModelEO);
			}
			else if (protocolSolicitationCarModelEO.getProtocolBaseConditionCarModel() != null) {
				protocolSolicitationCarModelMap.put(
						protocolSolicitationCarModelEO.getProtocolBaseConditionCarModel().getCarModel(),
						protocolSolicitationCarModelEO);
			}
			else if (protocolSolicitationCarModelEO.isOtherCarModels()) {
				protocolSolicitationOtherCarModelEO = protocolSolicitationCarModelEO;
			}
			else {
				throw new IllegalStateException("Unsupported solicitation ar model context!");
			}
		}

		List<Pair<BCcCarModelEO, BCcProtocolBaseConditionCarModelEO>> carModelList = aProtocolSolicitationStrategy.resolveRelevantCarModelList(
				aProtocolSolicitationEO);

		carModelList.forEach(e -> {

			BCcCarModelEO carModelEO = e.getLeft();
			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = e.getRight();

			BCcProtocolCarModelEO protocolCarModelEO = protocolBaseConditionCarModelEO != null
					? currentProtocolCarModelMap.get(protocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId())
					: null;
			BCcProtocolSolicitationCarModelEO protocolSolicitationCarModelEO = protocolSolicitationCarModelMap.remove(carModelEO);

			updateProtocolSolicitationCarModel(
					aProtocolSolicitationStrategy,
					aProtocolSolicitationEO,
					protocolBaseConditionCarModelEO != null ? null : carModelEO,
					protocolBaseConditionCarModelEO,
					protocolCarModelEO,
					protocolSolicitationCarModelEO,
					aDataUpdater);
		});

		if (protocolSolicitationOtherCarModelEO != null) {
			if (aDataUpdater != null) {
				aDataUpdater.accept(protocolSolicitationOtherCarModelEO);
			}
			boolean isProtocolSolicitationCarModelRelevant = resolveIsProtocolSolicitationCarModelRelevant(
					aProtocolSolicitationStrategy,
					protocolSolicitationOtherCarModelEO);
			if (!isProtocolSolicitationCarModelRelevant) {
				protocolDAO.deleteProtocolSolicitationCarModel(protocolSolicitationOtherCarModelEO);
			}
		}
		else if (aDataUpdater != null) {
			protocolSolicitationOtherCarModelEO = new BCcProtocolSolicitationCarModelEO();
			fillProtocolSolicitationOtherCarModel(protocolSolicitationOtherCarModelEO, aProtocolSolicitationEO);

			aDataUpdater.accept(protocolSolicitationOtherCarModelEO);
			boolean isProtocolSolicitationCarModelRelevant = resolveIsProtocolSolicitationCarModelRelevant(
					aProtocolSolicitationStrategy,
					protocolSolicitationOtherCarModelEO);
			if (isProtocolSolicitationCarModelRelevant) {
				protocolDAO.insertProtocolSolicitationCarModel(protocolSolicitationOtherCarModelEO);
			}
		}

		protocolSolicitationCarModelMap.values().forEach(protocolDAO::deleteProtocolSolicitationCarModel);

	}

	private void updateProtocolSolicitationCarModel(
			BCiProtocolSolicitationStrategy aProtocolSolicitationStrategy,
			BCcProtocolSolicitationEO aProtocolSolicitationEO,
			BCcCarModelEO aCarModelEO,
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcProtocolSolicitationCarModelEO aProtocolSolicitationCarModelEO,
			Consumer<BCcProtocolSolicitationCarModelEO> aDataUpdater) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		if (aProtocolCarModelEO != null) {
			if (aProtocolSolicitationCarModelEO == null) {
				BCcProtocolSolicitationCarModelEO protocolSolicitationCarModelEO = new BCcProtocolSolicitationCarModelEO();
				protocolSolicitationCarModelEO.setProtocolSolicitation(aProtocolSolicitationEO);
				protocolSolicitationCarModelEO.setProtocolCarModel(aProtocolCarModelEO);
				protocolSolicitationCarModelEO.setProtocolBaseConditionCarModel(aProtocolBaseConditionCarModelEO);
				protocolSolicitationCarModelEO.setCarModel(aCarModelEO);
				protocolSolicitationCarModelEO.setOtherCarModels(false);
				protocolSolicitationCarModelEO.setCurrentCarCount(aProtocolCarModelEO.getCarCount());
				protocolSolicitationCarModelEO.setCurrentDiscount(aProtocolCarModelEO.getDiscount());
				protocolSolicitationCarModelEO.setRequestedCarCount(aProtocolCarModelEO.getCarCount());
				protocolSolicitationCarModelEO.setRequestedDiscount(aProtocolCarModelEO.getDiscount());

				protocolDAO.insertProtocolSolicitationCarModel(protocolSolicitationCarModelEO);

				if (aDataUpdater != null) {
					aDataUpdater.accept(protocolSolicitationCarModelEO);
				}
			}
			else {
				aProtocolSolicitationCarModelEO.setProtocolCarModel(aProtocolCarModelEO);
				aProtocolSolicitationCarModelEO.setCurrentCarCount(aProtocolCarModelEO.getCarCount());
				aProtocolSolicitationCarModelEO.setCurrentDiscount(aProtocolCarModelEO.getDiscount());

				if (aDataUpdater != null) {
					aDataUpdater.accept(aProtocolSolicitationCarModelEO);
				}
			}
		}
		else if (aProtocolSolicitationCarModelEO != null) {

			BCcProtocolCarModelEO originalProtocolCarModelEO = aProtocolSolicitationCarModelEO.getProtocolCarModel();
			if (originalProtocolCarModelEO != null
					&& BCsObjectUtils.objectsEqual(
					originalProtocolCarModelEO.getCarCount(),
					aProtocolSolicitationCarModelEO.getRequestedCarCount())
					&& BCsCommonUtils.bigDecimalsEqual(
					originalProtocolCarModelEO.getDiscount(),
					aProtocolSolicitationCarModelEO.getRequestedDiscount())) {

				aProtocolSolicitationCarModelEO.setRequestedCarCount(null);
				aProtocolSolicitationCarModelEO.setRequestedDiscount(null);
				aProtocolSolicitationCarModelEO.setCarModelComment(null);
			}

			aProtocolSolicitationCarModelEO.setProtocolBaseConditionCarModel(aProtocolBaseConditionCarModelEO);
			aProtocolSolicitationCarModelEO.setCarModel(aCarModelEO);
			aProtocolSolicitationCarModelEO.setProtocolCarModel(null);
			aProtocolSolicitationCarModelEO.setCurrentCarCount(null);
			aProtocolSolicitationCarModelEO.setCurrentDiscount(null);

			if (aDataUpdater != null) {
				aDataUpdater.accept(aProtocolSolicitationCarModelEO);
			}

			boolean isProtocolSolicitationCarModelRelevant = resolveIsProtocolSolicitationCarModelRelevant(
					aProtocolSolicitationStrategy,
					aProtocolSolicitationCarModelEO);
			if (!isProtocolSolicitationCarModelRelevant) {
				protocolDAO.deleteProtocolSolicitationCarModel(aProtocolSolicitationCarModelEO);
			}
		}
		else if (aDataUpdater != null) {
			BCcProtocolSolicitationCarModelEO protocolSolicitationCarModelEO = new BCcProtocolSolicitationCarModelEO();
			protocolSolicitationCarModelEO.setProtocolSolicitation(aProtocolSolicitationEO);
			protocolSolicitationCarModelEO.setProtocolCarModel(null);
			protocolSolicitationCarModelEO.setProtocolBaseConditionCarModel(aProtocolBaseConditionCarModelEO);
			protocolSolicitationCarModelEO.setCarModel(aCarModelEO);
			protocolSolicitationCarModelEO.setOtherCarModels(false);
			protocolSolicitationCarModelEO.setCurrentCarCount(null);
			protocolSolicitationCarModelEO.setCurrentDiscount(null);
			protocolSolicitationCarModelEO.setRequestedCarCount(null);
			protocolSolicitationCarModelEO.setRequestedDiscount(null);

			aDataUpdater.accept(protocolSolicitationCarModelEO);
			boolean isProtocolSolicitationCarModelRelevant = resolveIsProtocolSolicitationCarModelRelevant(
					aProtocolSolicitationStrategy,
					protocolSolicitationCarModelEO);
			if (isProtocolSolicitationCarModelRelevant) {
				protocolDAO.insertProtocolSolicitationCarModel(protocolSolicitationCarModelEO);
			}
		}

	}

	private void validateProtocolSolicitationContextConsistency(BCcProtocolSolicitationEO aProtocolSolicitationEO) {

		BCcProtocolEO protocolEO = aProtocolSolicitationEO.getProtocol();
		BCcProtocolSolicitationTransactionEO protocolSolicitationTransactionEO = aProtocolSolicitationEO.getProtocolSolicitationTransaction();
		BCcCustomerEO customerEO = protocolSolicitationTransactionEO.getCustomer();
		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolSolicitationEO.getProtocolBaseCondition();
		BCcScoringGroupEO scoringGroupEO = aProtocolSolicitationEO.getScoringGroup();

		BCsFacadeValidationUtils.validateMarketContext(aProtocolSolicitationEO.getMarket(), customerEO);

		Date referenceDate = aProtocolSolicitationEO.getReferenceDate();

		BCcSalesAreaEO salesAreaEO = protocolSolicitationResolver.resolveSalesArea(
				aProtocolSolicitationEO.getCustomer(),
				aProtocolSolicitationEO.getMarketMandant(),
				aProtocolSolicitationEO.getDealer()
		);
		if (salesAreaEO == null) {
			/* HPTASK simon.kohout 13.03.2023 13:02 temp message */
			throw localizableException(
					BCsLocalizator.getText(BCrgPSAFSBundle.SOLICITATION_FACADE_NODEALERSALESAREA),
					BCnMessageType.ERROR);
		}

		if (protocolEO != null) {
			BCsFacadeValidationUtils.validateMarketMandantContext(
					aProtocolSolicitationEO.getMarketMandant(),
					protocolEO);

			if (protocolEO.getOriginType().isMigration()) {
				throw localizableException(
						BCsLocalizator.getText(BCrgPSAFSBundle.SOLICITATION_FACADE_MIGRATEDPROTOCOL),
						BCnMessageType.ERROR);
			}

			if (aProtocolSolicitationEO.getPromoCode() != null) {
				boolean validPromoCode = protocolEO.getProtocolPromoCodeCollection().stream()
						.map(BCcProtocolPromoCodeEO::getPromoCode)
						.anyMatch(e -> BCsObjectUtils.objectsEqual(e, aProtocolSolicitationEO.getPromoCode()));
				if (!validPromoCode) {
					throw new IllegalArgumentException("Invalid promo code [" + aProtocolSolicitationEO.getPromoCode().getPromoCodeId() + "]");
				}
			}
			if (!BCsCommonUtils.resolveIsInDateRange(BCcDateRange.of(protocolEO.getValidSince(), protocolEO.getValidUntil()), referenceDate)) {
				throw new IllegalArgumentException("Protocol is not valid for current date");
			}
		}
		if (protocolBaseConditionEO != null) {
			BCsFacadeValidationUtils.validateMarketMandantContext(
					aProtocolSolicitationEO.getMarketMandant(),
					protocolBaseConditionEO);

			BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();
			if (!BCnProtocolSalesType.INDIRECT.equals(protocolTypeEO.getProtocolSalesType())) {
				throw new IllegalStateException("Invalid sales type!");
			}
			if (!BCnProtocolLevel.LOCAL.equals(protocolTypeEO.getProtocolLevel())) {
				throw new IllegalStateException("Invalid protocol level!");
			}

			if (aProtocolSolicitationEO.getPromoCode() != null) {
				boolean validPromoCode = protocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream()
						.map(BCcProtocolBaseConditionPromoCodeEO::getPromoCode)
						.anyMatch(e -> BCsObjectUtils.objectsEqual(e, aProtocolSolicitationEO.getPromoCode()));
				if (!validPromoCode) {
					throw new IllegalArgumentException("Invalid promo code [" + aProtocolSolicitationEO.getPromoCode().getPromoCodeId() + "]");
				}
			}

			if (!BCsCommonUtils.resolveIsInDateRange(
					BCcDateRange.of(protocolBaseConditionEO.getValidSince(), protocolBaseConditionEO.getValidUntil()), referenceDate)) {
				throw new IllegalArgumentException("Protocol is not valid for current date");
			}
			if (protocolEO != null) {
				if (!BCsObjectUtils.objectsEqual(
						protocolEO.getProtocolBaseCondition().getProtocolType(),
						protocolTypeEO)) {
					throw new IllegalArgumentException("Incompatible protocol/base condition");
				}
			}
			else if (aProtocolSolicitationEO.getPromoCode() != null) {
				protocolTOResolver.validateProtocolDatesAndPromoCodes(
						customerEO,
						aProtocolSolicitationEO.getMarketMandant(),
						protocolBaseConditionEO,
						null,
						referenceDate,
						normalizeValidUntil(referenceDate),
						List.of(aProtocolSolicitationEO.getPromoCode().getPromoCodeId()),
						BCnPermissionLevel.ENABLED,
						BCnPermissionLevel.ENABLED,
						BCnPermissionLevel.ENABLED,
						BCnPermissionLevel.ENABLED,
						null,
						true,
						false);
			}
		}
		if (scoringGroupEO != null) {
			BCsFacadeValidationUtils.validateMarketMandantContext(
					aProtocolSolicitationEO.getMarketMandant(),
					scoringGroupEO);

			if (!BCsCommonUtils.resolveIsInDateRange(
					BCcDateRange.of(scoringGroupEO.getValidSince(), scoringGroupEO.getValidUntil()), referenceDate)) {
				throw new IllegalArgumentException(
						"Scoring group [" + scoringGroupEO.getScoringGroupId() + "] is not valid for the date [" + referenceDate + "]");
			}
			if (protocolBaseConditionEO != null) {
				boolean validProtocolBaseCondition = scoringGroupEO.getScoringGroupProtocolTypeCollection().stream()
						.flatMap(e -> e.getScoringGroupProtocolBaseConditionCollection().stream())
						.anyMatch(e -> BCsObjectUtils.objectsEqual(protocolBaseConditionEO, e.getProtocolBaseCondition()));
				if (!validProtocolBaseCondition) {
					throw new IllegalArgumentException(
							"Scoring group [" + scoringGroupEO.getScoringGroupId() + "] is not valid for current scoring group");
				}
			}
		}

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.APPLY_PROTOCOL_SOLICITATION_SELECTION, paramName = "aProtocolSolicitationITO.protocolSolicitationId")
	@EntityLock(entityClass = BCcProtocolSolicitationEO.class, useAuthorizationParameter = true)
	public BCiProtocolSolicitationModificationResultOTO applyProtocolSolicitationSelectionData(BCiProtocolSolicitationITO aProtocolSolicitationITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		validateTransaction(
				sessionUser,
				aProtocolSolicitationITO.getProtocolSolicitationId(),
				aProtocolSolicitationITO.getTransactionId(),
				true);

		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolSolicitationEO protocolSolicitationEO = protocolDAO.getProtocolSolicitation(
				aProtocolSolicitationITO.getProtocolSolicitationId(),
				LockMode.PESSIMISTIC_WRITE);
		BCcProtocolSolicitationTransactionEO protocolSolicitationTransactionEO = protocolSolicitationEO.getProtocolSolicitationTransaction();

		BCiProtocolSolicitationStrategy protocolSolicitationStrategy = resolveProtocolSolicitationStrategy(protocolSolicitationTransactionEO);

		BCiProtocolSolicitationBaseData protocolSolicitationBaseData = protocolSolicitationStrategy.resolveProtocolSolicitationBaseData(
				protocolSolicitationTransactionEO,
				aProtocolSolicitationITO.getProtocolTypeId(),
				aProtocolSolicitationITO.getScoringGroupId(),
				aProtocolSolicitationITO.getPromoCodeId());

		protocolSolicitationTransactionEO.setProtocolType(protocolSolicitationBaseData.getProtocolType());
		protocolSolicitationTransactionEO.setCarModelDataCommitted(!protocolSolicitationBaseData.isCarModelDataCommitRequired());

		boolean baseConditionRelevantDataChanged = updateValue(
				protocolSolicitationBaseData.getProtocolBaseCondition(),
				protocolSolicitationEO.getProtocolBaseCondition(),
				protocolSolicitationEO::setProtocolBaseCondition,
				false);
		baseConditionRelevantDataChanged = updateValue(
				protocolSolicitationBaseData.getScoringGroup(),
				protocolSolicitationEO.getScoringGroup(),
				protocolSolicitationEO::setScoringGroup,
				baseConditionRelevantDataChanged);
		baseConditionRelevantDataChanged = updateValue(
				protocolSolicitationBaseData.getProtocol(),
				protocolSolicitationEO.getProtocol(),
				protocolSolicitationEO::setProtocol,
				baseConditionRelevantDataChanged);
		baseConditionRelevantDataChanged = updateValue(
				protocolSolicitationBaseData.getReferenceDate(),
				protocolSolicitationEO.getReferenceDate(),
				protocolSolicitationEO::setReferenceDate,
				baseConditionRelevantDataChanged);

		boolean dataChanged = updateValue(
				protocolSolicitationBaseData.getPromoCode(),
				protocolSolicitationEO.getPromoCode(),
				protocolSolicitationEO::setPromoCode,
				baseConditionRelevantDataChanged);

		/* HPTASK simon.kohout 11.10.2023 13:40 temp value - should be removed from DB */
		protocolSolicitationEO.setProtocolFinancingType(BCnProtocolFinancingType.F2M_PROTOCOL);
		protocolSolicitationEO.setStellantisFinancing(true);

		if (dataChanged) {
			validateProtocolSolicitationContextConsistency(protocolSolicitationEO);
		}
		if (baseConditionRelevantDataChanged) {
			updateProtocolSolicitationCarModels(
					protocolSolicitationStrategy,
					protocolSolicitationEO,
					protocolSolicitationStrategy.resolveDefaultCarModelDataUpdater(protocolSolicitationEO));
			generateProtocolSolicitationCarPool(protocolSolicitationStrategy, protocolSolicitationEO, true);
			protocolSolicitationTransactionEO.setCarPoolCommitted(false);
		}

		BCiProtocolSolicitationProtocolInfoOTO protocolSolicitationProtocolInfoOTO = protocolSolicitationTOHelper.fillProtocolSolicitationProtocolInfoOTO(
				new BCcgdProtocolSolicitationProtocolInfoOTO(),
				protocolSolicitationEO.getProtocol());

		BCnPermissionLevel protocolSolicitationSelectionApplyingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationSelectionApplyingPermissionLevel(
				sessionUser,
				protocolSolicitationEO.getProtocolSolicitationId());
		BCnPermissionLevel protocolSolicitationCarPoolApplyingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationCarPoolApplyingPermissionLevel(
				sessionUser,
				protocolSolicitationEO.getProtocolSolicitationId());
		BCnPermissionLevel protocolSolicitationCarModelApplyingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationCarModelApplyingPermissionLevel(
				sessionUser,
				protocolSolicitationEO.getProtocolSolicitationId());
		BCnPermissionLevel protocolSolicitationSubmittingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationSubmittingPermissionLevel(
				sessionUser,
				protocolSolicitationEO.getProtocolSolicitationId());

		BCigdProtocolSolicitationModificationResultOTO protocolSolicitationModificationResultOTO = protocolSolicitationTOHelper.fillProtocolSolicitationModificationResultOTO(
				new BCcgdProtocolSolicitationModificationResultOTO(),
				true,
				null,
				baseConditionRelevantDataChanged,
				baseConditionRelevantDataChanged,
				protocolSolicitationProtocolInfoOTO,
				protocolSolicitationSelectionApplyingPermissionLevel,
				protocolSolicitationCarPoolApplyingPermissionLevel,
				protocolSolicitationCarModelApplyingPermissionLevel,
				protocolSolicitationSubmittingPermissionLevel);

		return protocolSolicitationModificationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_SOLICITATION, paramName = PROTOCOL_SOLICITATION_ID_PARAM_NAME)
	public BCiProtocolSolicitationCarPoolDataOTO getProtocolSolicitationCarPoolData(
			BCcDataId aProtocolSolicitationId,
			BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		validateTransaction(sessionUser, aProtocolSolicitationId, aTransactionId, false);

		BCcProtocolSolicitationEO protocolSolicitationEO = protocolDAO.getProtocolSolicitation(aProtocolSolicitationId, LockMode.NONE);
		BCcProtocolSolicitationTransactionEO protocolSolicitationTransactionEO = protocolSolicitationEO.getProtocolSolicitationTransaction();

		BCiProtocolSolicitationStrategy protocolSolicitationStrategy = resolveProtocolSolicitationStrategy(protocolSolicitationTransactionEO);
		BCiProtocolSolicitationCarPoolDataOTO protocolSolicitationCarPoolDataOTO = resolveProtocolSolicitationCarPoolDataOTO(
				sessionUser,
				protocolSolicitationStrategy, protocolSolicitationEO
		);
		return protocolSolicitationCarPoolDataOTO;
	}

	private BCiProtocolSolicitationCarPoolDataOTO resolveProtocolSolicitationCarPoolDataOTO(
			BCiSessionUser aSessionUser,
			BCiProtocolSolicitationStrategy aProtocolSolicitationStrategy,
			BCcProtocolSolicitationEO aProtocolSolicitationEO) {

		BCnProtocolSolicitationCarPoolType sourceCarPoolType = aProtocolSolicitationEO.getCarPoolType();
		BCnPermissionLevel protocolSolicitationCarPoolModificationPermission = protocolSecurityResolver.resolveProtocolSolicitationCarPoolModificationPermissionLevel(
				aSessionUser,
				aProtocolSolicitationEO.getProtocolSolicitationId());
		BCnPermissionLevel protocolSolicitationCarPoolCarCountModificationPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationCarPoolCarCountModificationPermissionLevel(
				aSessionUser,
				aProtocolSolicitationEO.getProtocolSolicitationId());

		BCnProtocolSolicitationCarPoolType comparisonCarPoolType = aProtocolSolicitationStrategy.resolveComparisonCarPoolType(
				aProtocolSolicitationEO.getMarketMandantId(),
				sourceCarPoolType);
		boolean comparisonDataSupported =
				comparisonCarPoolType != null && !BCsObjectUtils.objectsEqual(sourceCarPoolType, comparisonCarPoolType);

		Map<Pair<BCcCarSegmentEO, BCcCarBrandKey>, BCcProtocolSolicitationCarPoolEO> sourceCarPool = new HashMap<>();
		Map<Pair<BCcCarSegmentEO, BCcCarBrandKey>, BCcProtocolSolicitationCarPoolEO> comparisonCarPool = new HashMap<>();
		Set<BCcCarBrandKey> carBrandKeySet = new HashSet<>();
		Set<BCcCarSegmentEO> carSegmentSet = new HashSet<>();
		for (BCcProtocolSolicitationCarPoolEO protocolSolicitationCarPoolEO : aProtocolSolicitationEO.getProtocolSolicitationCarPoolCollection()) {
			BCcCarBrandKey carBrandKey = new BCcCarBrandKey(
					protocolSolicitationCarPoolEO.getCarBrand(),
					protocolSolicitationCarPoolEO.getCarBrandName(),
					protocolSolicitationCarPoolEO.isOtherCarBrands());
			BCcCarSegmentEO carSegment = protocolSolicitationCarPoolEO.getCarSegment();

			if (BCsObjectUtils.objectsEqual(sourceCarPoolType, protocolSolicitationCarPoolEO.getCarPoolType())) {
				sourceCarPool.put(
						Pair.of(
								carSegment,
								carBrandKey),
						protocolSolicitationCarPoolEO);
			}
			else if (BCsObjectUtils.objectsEqual(comparisonCarPoolType, protocolSolicitationCarPoolEO.getCarPoolType())) {
				comparisonCarPool.put(
						Pair.of(carSegment, carBrandKey),
						protocolSolicitationCarPoolEO);
			}
			else {
				continue;
			}
			carBrandKeySet.add(carBrandKey);
			carSegmentSet.add(carSegment);
		}

		Date referenceDate = aProtocolSolicitationEO.getReferenceDate();
		Integer year = BCsDateTimeUtils.createYearOfDate(
				referenceDate,
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		List<BCcCarBrandKey> sortedCarBrandKeyList = resolveSortedCarBrandKeyList(carBrandKeySet, aProtocolSolicitationEO.getMarket(), year);
		List<Pair<BCcCarSegmentEO, BCcCarSegmentDescriptionEO>> carSegmentDataList = resolveSortedCarSegmentDataList(
				carSegmentSet,
				aProtocolSolicitationEO.getMarket(),
				year);

		List<BCiProtocolSolicitationCarPoolDescriptionOTO> protocolSolicitationCarPoolDescriptionList = sortedCarBrandKeyList.stream().map(e -> {
			String carBrandName;
			if (e.getCarBrand() != null) {
				carBrandName = e.getCarBrand().getCarBrandName();
			}
			else if (e.isOtherCarBrand()) {
				carBrandName = BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_PROFILE_OTHERBRANDSSEGMENTVALUE);
			}
			else {
				carBrandName = e.getCarBrandName();
			}

			return protocolSolicitationTOHelper.fillProtocolSolicitationCarPoolDescriptionOTO(
					new BCcgdProtocolSolicitationCarPoolDescriptionOTO(),
					resolveProtocolSolicitationCarPoolCode(e),
					carBrandName);

		}).collect(Collectors.toList());

		Map<String, Integer> sourceTotalCarCount = new HashMap<>();
		Map<String, Integer> comparisonTotalCarCount = new HashMap<>();

		Map<String, Integer> sourceEstimatedTotalCarCount = new HashMap<>();
		Map<String, Integer> comparisonEstimatedTotalCarCount = new HashMap<>();
		BCcCarSegmentEO totalCarSegmentEO = null;
		BCcCarSegmentDescriptionEO totalCarSegmentDescriptionEO = null;

		List<BCiProtocolSolicitationCarPoolSegmentItemOTO> protocolSolicitationCarPoolSegmentItemList = new ArrayList<>();

		for (Pair<BCcCarSegmentEO, BCcCarSegmentDescriptionEO> carSegmentData : carSegmentDataList) {
			BCcCarSegmentEO carSegmentEO = carSegmentData.getKey();
			BCcCarSegmentDescriptionEO carSegmentDescriptionEO = carSegmentData.getValue();

			Map<String, Integer> sourceCarCountMap = new HashMap<>();
			Map<String, Integer> comparisonCarCountMap = new HashMap<>();
			for (BCcCarBrandKey carBrandKey : sortedCarBrandKeyList) {
				Pair<BCcCarSegmentEO, BCcCarBrandKey> key = Pair.of(carSegmentEO, carBrandKey);

				BCcProtocolSolicitationCarPoolEO dealerCarPoolEO = sourceCarPool.get(key);
				BCcProtocolSolicitationCarPoolEO comparisonCarPoolEO = comparisonCarPool.get(key);

				Integer dealerCarCount = dealerCarPoolEO != null ? dealerCarPoolEO.getCarCount() : null;
				Integer comparisonCarCount = comparisonCarPoolEO != null ? comparisonCarPoolEO.getCarCount() : null;

				String carPoolCode = resolveProtocolSolicitationCarPoolCode(carBrandKey);

				sourceCarCountMap.put(carPoolCode, dealerCarCount);
				comparisonCarCountMap.put(carPoolCode, comparisonCarCount);

				if (!carSegmentEO.isEstimatedTotal() || carSegmentEO.getCarUtilizationType() != null) {
					if (dealerCarCount != null) {
						sourceTotalCarCount.merge(carPoolCode, dealerCarCount, BCsCommonUtils::sumIntegers);
					}
					if (comparisonCarCount != null) {
						comparisonTotalCarCount.merge(carPoolCode, comparisonCarCount, BCsCommonUtils::sumIntegers);
					}
				}
			}

			if (carSegmentEO.getCarUtilizationType() == null && carSegmentEO.isEstimatedTotal()) {
				totalCarSegmentEO = carSegmentEO;
				sourceEstimatedTotalCarCount = sourceCarCountMap;
				comparisonEstimatedTotalCarCount = comparisonCarCountMap;
				totalCarSegmentDescriptionEO = carSegmentDescriptionEO;
			}
			else {
				protocolSolicitationCarPoolSegmentItemList.add(protocolSolicitationTOHelper.fillProtocolSolicitationCarPoolSegmentItemOTO(
						new BCcgdProtocolSolicitationCarPoolSegmentItemOTO(),
						aCarPoolSegmentItemOTO -> carTOHelper.fillCarPoolSegmentItemOTO(
								aCarPoolSegmentItemOTO,
								carSegmentEO,
								carSegmentDescriptionEO),
						comparisonDataSupported,
						sourceCarCountMap,
						comparisonCarCountMap,
						protocolSolicitationCarPoolCarCountModificationPermissionLevel));
			}
		}
		if (totalCarSegmentEO == null) {
			throw new IllegalArgumentException("No total segment!");
		}

		sourceEstimatedTotalCarCount.putAll(sourceTotalCarCount);
		comparisonEstimatedTotalCarCount.putAll(comparisonTotalCarCount);

		final BCcCarSegmentEO finalTotalCarSegmentEO = totalCarSegmentEO;
		final BCcCarSegmentDescriptionEO finalTotalCarSegmentDescriptionEO = totalCarSegmentDescriptionEO;

		BCigdProtocolSolicitationCarPoolSegmentItemOTO totalProtocolSolicitationCarPoolSegmentItemOTO = protocolSolicitationTOHelper.fillProtocolSolicitationCarPoolSegmentItemOTO(
				new BCcgdProtocolSolicitationCarPoolSegmentItemOTO(),
				aCarPoolSegmentItemOTO -> carTOHelper.fillCarPoolSegmentItemOTO(
						aCarPoolSegmentItemOTO,
						finalTotalCarSegmentEO,
						finalTotalCarSegmentDescriptionEO),
				comparisonDataSupported,
				sourceEstimatedTotalCarCount,
				comparisonEstimatedTotalCarCount,
				protocolSolicitationCarPoolCarCountModificationPermissionLevel);
		totalProtocolSolicitationCarPoolSegmentItemOTO.setCarSegmentTitle(BCsLocalizator.getText(BCrgPSAFSBundle.SOLICITATION_FACADE_TOTALSEGMENT));
		protocolSolicitationCarPoolSegmentItemList.add(totalProtocolSolicitationCarPoolSegmentItemOTO);

		List<BCnProtocolSolicitationCarPoolType> availableCarPoolTypeList = aProtocolSolicitationStrategy.resolveAvailableCarPoolTypeList(
				aProtocolSolicitationEO.getMarketMandantId());
		if (!BCnProtocolSolicitationCarPoolType.EXTERNAL.equals(aProtocolSolicitationEO.getCarPoolType())
				&& aProtocolSolicitationEO.getExternalCarPoolTotalCount() == null) {
			availableCarPoolTypeList = availableCarPoolTypeList.stream()
					.filter(e -> !BCnProtocolSolicitationCarPoolType.EXTERNAL.equals(e))
					.collect(Collectors.toList());
		}

		int totalCarCount = sourceEstimatedTotalCarCount.values().stream().mapToInt(e -> BCsCommonUtils.coalesce(e, 0)).sum();

		BCigdProtocolSolicitationCarPoolDataOTO protocolSolicitationCarPoolDataOTO = protocolSolicitationTOHelper.fillProtocolSolicitationCarPoolDataOTO(
				new BCcgdProtocolSolicitationCarPoolDataOTO(),
				aProtocolSolicitationEO,
				availableCarPoolTypeList,
				protocolSolicitationCarPoolSegmentItemList,
				protocolSolicitationCarPoolDescriptionList,
				totalCarCount,
				protocolSolicitationCarPoolModificationPermission);
		return protocolSolicitationCarPoolDataOTO;
	}

	private String resolveProtocolSolicitationCarPoolCode(BCcCarBrandKey aCarBrandKey) {
		if (aCarBrandKey.getCarBrand() != null) {
			return aCarBrandKey.getCarBrand().getCarBrandCode();
		}
		else if (aCarBrandKey.isOtherCarBrand()) {
			return OTHER_CAR_BRAND_CODE;
		}
		return aCarBrandKey.getCarBrandName();

	}

	private List<BCcCarBrandKey> resolveSortedCarBrandKeyList(Set<BCcCarBrandKey> aCarBrandKeySet, BCcMarketEO aMarketEO, Integer aYear) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		List<BCcCarBrandEO> sortedCarBrandList = carDAO.getSortedCarBrandList(aMarketEO.getMarketId(), aYear);

		AtomicInteger counter = new AtomicInteger();
		Map<BCcCarBrandKey, Integer> sortOrderMap = sortedCarBrandList.stream()
				.map(e -> Pair.of(counter.getAndIncrement(), new BCcCarBrandKey(e)))
				.collect(Collectors.toMap(Pair::getValue, Pair::getKey));

		List<BCcCarBrandKey> carBrandKeyList = aCarBrandKeySet.stream().sorted(Comparator.comparing((Function<BCcCarBrandKey, Integer>) e -> {
					Integer sortOrder = sortOrderMap.get(e);
					return BCsCommonUtils.coalesce(sortOrder, Integer.MAX_VALUE);
				}).thenComparing(e -> {
					if (e.getCarBrand() != null) {
						return e.getCarBrand().getCarBrandName();
					}
					return e.getCarBrandName();
				}, Comparator.nullsLast(Comparator.naturalOrder())))
				.collect(Collectors.toList());

		return carBrandKeyList;
	}

	private List<Pair<BCcCarSegmentEO, BCcCarSegmentDescriptionEO>> resolveSortedCarSegmentDataList(
			Set<BCcCarSegmentEO> aCarBrandKeySet,
			BCcMarketEO aMarketEO,
			Integer aYear) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		List<BCcCarSegmentEO> sortedCarSegmentList = carDAO.getSortedCarSegmentList(aYear, null, true);

		AtomicInteger counter = new AtomicInteger();
		Map<BCcCarSegmentEO, Integer> sortOrderMap = sortedCarSegmentList.stream().map(e -> Pair.of(
				counter.getAndIncrement(),
				e)).collect(Collectors.toMap(Pair::getValue, Pair::getKey));

		List<Pair<BCcCarSegmentEO, BCcCarSegmentDescriptionEO>> carSegmentDataList = aCarBrandKeySet.stream()
				.map(aCarSegmentEO -> {

					BCcCarSegmentDescriptionEO carSegmentDescriptionEO = aCarSegmentEO.getCarSegmentDescriptionCollection().stream()
							.filter(e -> BCsObjectUtils.objectsEqual(e.getMarket(), aMarketEO))
							.findAny()
							.orElse(null);

					return Pair.of(aCarSegmentEO, carSegmentDescriptionEO);
				})
				.sorted(Comparator.comparing((Function<Pair<BCcCarSegmentEO, BCcCarSegmentDescriptionEO>, Integer>) e -> {
					Integer sortOrder = sortOrderMap.get(e.getKey());
					return BCsCommonUtils.coalesce(sortOrder, Integer.MAX_VALUE);
				}).thenComparing(e -> {
					if (e.getRight() != null && e.getRight().getCarSegmentDescription() != null) {
						return e.getRight().getCarSegmentDescription();
					}
					return e.getLeft().getCarSegmentName();
				})).collect(Collectors.toList());
		return carSegmentDataList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_SOLICITATION_CAR_POOL, paramName = PROTOCOL_SOLICITATION_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolSolicitationEO.class, idParamName = PROTOCOL_SOLICITATION_ID_PARAM_NAME)
	public BCiProtocolSolicitationCarPoolModificationResultOTO modifyProtocolSolicitationCarPool(
			BCcDataId aProtocolSolicitationId,
			BCcDataId aTransactionId,
			BCnProtocolSolicitationCarPoolType aCarPoolType,
			boolean aResetCarPool) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		validateTransaction(sessionUser, aProtocolSolicitationId, aTransactionId, false);

		BCcProtocolSolicitationEO protocolSolicitationEO = protocolDAO.getProtocolSolicitation(
				aProtocolSolicitationId,
				LockMode.PESSIMISTIC_WRITE);
		BCcProtocolSolicitationTransactionEO protocolSolicitationTransactionEO = protocolSolicitationEO.getProtocolSolicitationTransaction();

		BCiProtocolSolicitationStrategy protocolSolicitationStrategy = resolveProtocolSolicitationStrategy(protocolSolicitationTransactionEO);

		boolean dataChanged = updateValue(
				aCarPoolType,
				protocolSolicitationEO.getCarPoolType(),
				protocolSolicitationEO::setCarPoolType,
				false);
		boolean isCommittedFlagChanged = false;
		if (dataChanged || aResetCarPool) {
			isCommittedFlagChanged = updateValue(
					false,
					protocolSolicitationTransactionEO.isCarPoolCommitted(),
					protocolSolicitationTransactionEO::setCarPoolCommitted,
					false);

			if (aResetCarPool) {
				generateProtocolSolicitationCarPool(protocolSolicitationStrategy, protocolSolicitationEO, false);
			}
		}

		BCiProtocolSolicitationCarPoolDataOTO protocolSolicitationCarPoolDataOTO = resolveProtocolSolicitationCarPoolDataOTO(
				sessionUser,
				protocolSolicitationStrategy,
				protocolSolicitationEO);

		BCnPermissionLevel protocolSolicitationSelectionApplyingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationSelectionApplyingPermissionLevel(
				sessionUser,
				protocolSolicitationEO.getProtocolSolicitationId());
		BCnPermissionLevel protocolSolicitationCarPoolApplyingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationCarPoolApplyingPermissionLevel(
				sessionUser,
				protocolSolicitationEO.getProtocolSolicitationId());
		BCnPermissionLevel protocolSolicitationCarModelApplyingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationCarModelApplyingPermissionLevel(
				sessionUser,
				protocolSolicitationEO.getProtocolSolicitationId());
		BCnPermissionLevel protocolSolicitationSubmittingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationSubmittingPermissionLevel(
				sessionUser,
				protocolSolicitationEO.getProtocolSolicitationId());

		BCigdProtocolSolicitationCarPoolModificationResultOTO protocolSolicitationCarPoolModificationResultOTO = protocolSolicitationTOHelper.fillProtocolSolicitationCarPoolModificationResultOTO(
				new BCcgdProtocolSolicitationCarPoolModificationResultOTO(),
				true,
				null,
				aResetCarPool,
				isCommittedFlagChanged,
				null,
				protocolSolicitationCarPoolDataOTO,
				protocolSolicitationSelectionApplyingPermissionLevel,
				protocolSolicitationCarPoolApplyingPermissionLevel,
				protocolSolicitationCarModelApplyingPermissionLevel,
				protocolSolicitationSubmittingPermissionLevel);

		return protocolSolicitationCarPoolModificationResultOTO;

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_SOLICITATION_CAR_POOL_CAR_COUNT, paramName = PROTOCOL_SOLICITATION_ID_PARAM_NAME)
	public BCiProtocolSolicitationCarPoolModificationResultOTO modifyProtocolSolicitationCarPoolCarCount(
			BCcDataId aProtocolSolicitationId,
			BCcDataId aTransactionId,
			BCcDataId aCarSegmentId,
			String aBrandIdent,
			Integer aCarCount) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		validateTransaction(sessionUser, aProtocolSolicitationId, aTransactionId, true);
		BCcProtocolSolicitationEO protocolSolicitationEO = protocolDAO.getProtocolSolicitation(
				aProtocolSolicitationId,
				LockMode.PESSIMISTIC_WRITE);

		BCcCarBrandKey carBrandKey;
		if (OTHER_CAR_BRAND_CODE.equals(aBrandIdent)) {
			carBrandKey = new BCcCarBrandKey(null, null, true);
		}
		else {
			BCcCarBrandEO carBrandEO = carDAO.findCarBrand(aBrandIdent);
			if (carBrandEO == null) {
				carBrandKey = new BCcCarBrandKey(null, aBrandIdent, false);
			}
			else {
				carBrandKey = new BCcCarBrandKey(carBrandEO);
			}
		}

		BCcCarSegmentEO carSegmentEO = carDAO.getCarSegment(aCarSegmentId, LockMode.NONE);

		boolean dataChanged = false;
		boolean carPoolFound = false;
		for (BCcProtocolSolicitationCarPoolEO protocolSolicitationCarPoolEO : protocolSolicitationEO.getProtocolSolicitationCarPoolCollection()) {
			if (!BCsObjectUtils.objectsEqual(protocolSolicitationEO.getCarPoolType(), protocolSolicitationCarPoolEO.getCarPoolType())) {
				continue;
			}
			BCcCarBrandKey currentCarBrandKey = new BCcCarBrandKey(
					protocolSolicitationCarPoolEO.getCarBrand(),
					protocolSolicitationCarPoolEO.getCarBrandName(),
					protocolSolicitationCarPoolEO.isOtherCarBrands());
			if (!BCsObjectUtils.objectsEqual(currentCarBrandKey, carBrandKey, true)) {
				continue;
			}

			if (BCsObjectUtils.objectsEqual(protocolSolicitationCarPoolEO.getCarSegment(), carSegmentEO)) {
				carPoolFound = true;
				dataChanged = updateValue(
						aCarCount,
						protocolSolicitationCarPoolEO.getCarCount(),
						protocolSolicitationCarPoolEO::setCarCount,
						dataChanged);
			}
			else if (carSegmentEO.getCarUtilizationType() == null
					|| protocolSolicitationCarPoolEO.getCarSegment().getCarUtilizationType() == null) {
				dataChanged = updateValue(
						null,
						protocolSolicitationCarPoolEO.getCarCount(),
						protocolSolicitationCarPoolEO::setCarCount,
						dataChanged);
			}
		}

		if (!carPoolFound) {
			throw new IllegalArgumentException("Car pool not found");
		}

		boolean isCommittedFlagChanged = false;
		if (dataChanged) {
			BCcProtocolSolicitationTransactionEO protocolSolicitationTransactionEO = protocolSolicitationEO.getProtocolSolicitationTransaction();
			isCommittedFlagChanged = updateValue(
					false,
					protocolSolicitationTransactionEO.isCarPoolCommitted(),
					protocolSolicitationTransactionEO::setCarPoolCommitted, false);
		}

		BCiProtocolSolicitationStrategy protocolSolicitationStrategy = resolveProtocolSolicitationStrategy(protocolSolicitationEO.getProtocolSolicitationTransaction());
		BCiProtocolSolicitationCarPoolDataOTO protocolSolicitationCarPoolDataOTO = resolveProtocolSolicitationCarPoolDataOTO(
				sessionUser,
				protocolSolicitationStrategy, protocolSolicitationEO
		);

		BCnPermissionLevel protocolSolicitationSelectionApplyingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationSelectionApplyingPermissionLevel(
				sessionUser,
				protocolSolicitationEO.getProtocolSolicitationId());
		BCnPermissionLevel protocolSolicitationCarPoolApplyingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationCarPoolApplyingPermissionLevel(
				sessionUser,
				protocolSolicitationEO.getProtocolSolicitationId());
		BCnPermissionLevel protocolSolicitationCarModelApplyingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationCarModelApplyingPermissionLevel(
				sessionUser,
				protocolSolicitationEO.getProtocolSolicitationId());
		BCnPermissionLevel protocolSolicitationSubmittingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationSubmittingPermissionLevel(
				sessionUser,
				protocolSolicitationEO.getProtocolSolicitationId());

		BCigdProtocolSolicitationCarPoolModificationResultOTO protocolSolicitationCarPoolModificationResultOTO = protocolSolicitationTOHelper.fillProtocolSolicitationCarPoolModificationResultOTO(
				new BCcgdProtocolSolicitationCarPoolModificationResultOTO(),
				true,
				null,
				false,
				isCommittedFlagChanged,
				null,
				protocolSolicitationCarPoolDataOTO,
				protocolSolicitationSelectionApplyingPermissionLevel,
				protocolSolicitationCarPoolApplyingPermissionLevel,
				protocolSolicitationCarModelApplyingPermissionLevel,
				protocolSolicitationSubmittingPermissionLevel);

		return protocolSolicitationCarPoolModificationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.APPLY_PROTOCOL_SOLICITATION_CAR_POOL, paramName = PROTOCOL_SOLICITATION_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolSolicitationEO.class, idParamName = PROTOCOL_SOLICITATION_ID_PARAM_NAME)
	public BCiProtocolSolicitationCarPoolModificationResultOTO applyProtocolSolicitationCarPoolData(
			BCcDataId aProtocolSolicitationId,
			BCcDataId aTransactionId,
			List<String> aConfirmedMessageCodeList) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		validateTransaction(sessionUser, aProtocolSolicitationId, aTransactionId, true);
		BCcProtocolSolicitationEO protocolSolicitationEO = protocolDAO.getProtocolSolicitation(
				aProtocolSolicitationId,
				LockMode.PESSIMISTIC_WRITE);

		BCcProtocolSolicitationTransactionEO protocolSolicitationTransactionEO = protocolSolicitationEO.getProtocolSolicitationTransaction();
		BCiProtocolSolicitationStrategy protocolSolicitationStrategy = resolveProtocolSolicitationStrategy(protocolSolicitationTransactionEO);

		List<Pair<String, String>> carPoolConfirmationMessageList = protocolSolicitationStrategy.resolveCarPoolConfirmationMessageList(
				protocolSolicitationEO,
				aConfirmedMessageCodeList);
		if (!carPoolConfirmationMessageList.isEmpty()) {
			BCnPermissionLevel protocolSolicitationSelectionApplyingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationSelectionApplyingPermissionLevel(
					sessionUser,
					protocolSolicitationEO.getProtocolSolicitationId());
			BCnPermissionLevel protocolSolicitationCarPoolApplyingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationCarPoolApplyingPermissionLevel(
					sessionUser,
					protocolSolicitationEO.getProtocolSolicitationId());
			BCnPermissionLevel protocolSolicitationCarModelApplyingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationCarModelApplyingPermissionLevel(
					sessionUser,
					protocolSolicitationEO.getProtocolSolicitationId());
			BCnPermissionLevel protocolSolicitationSubmittingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationSubmittingPermissionLevel(
					sessionUser,
					protocolSolicitationEO.getProtocolSolicitationId());
			BCiProtocolSolicitationCarPoolDataOTO protocolSolicitationCarPoolDataOTO = resolveProtocolSolicitationCarPoolDataOTO(
					sessionUser,
					protocolSolicitationStrategy,
					protocolSolicitationEO);

			List<BCiSkippableMessageOTO> skippableMessageList = carPoolConfirmationMessageList.stream()
					.map(e -> protocolSolicitationTOHelper.fillSkippableMessageOTO(
							new BCcgdSkippableMessageOTO(),
							BCnMessageType.WARNING,
							e.getValue(),
							true,
							e.getKey()))
					.collect(Collectors.toList());

			return protocolSolicitationTOHelper.fillProtocolSolicitationCarPoolModificationResultOTO(
					new BCcgdProtocolSolicitationCarPoolModificationResultOTO(),
					false,
					null,
					false,
					false,
					skippableMessageList,
					protocolSolicitationCarPoolDataOTO,
					protocolSolicitationSelectionApplyingPermissionLevel,
					protocolSolicitationCarPoolApplyingPermissionLevel,
					protocolSolicitationCarModelApplyingPermissionLevel,
					protocolSolicitationSubmittingPermissionLevel);
		}

		protocolSolicitationTransactionEO.setCarPoolCommitted(true);

		BCnPermissionLevel protocolSolicitationSelectionApplyingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationSelectionApplyingPermissionLevel(
				sessionUser,
				protocolSolicitationEO.getProtocolSolicitationId());
		BCnPermissionLevel protocolSolicitationCarPoolApplyingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationCarPoolApplyingPermissionLevel(
				sessionUser,
				protocolSolicitationEO.getProtocolSolicitationId());
		BCnPermissionLevel protocolSolicitationCarModelApplyingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationCarModelApplyingPermissionLevel(
				sessionUser,
				protocolSolicitationEO.getProtocolSolicitationId());
		BCnPermissionLevel protocolSolicitationSubmittingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationSubmittingPermissionLevel(
				sessionUser,
				protocolSolicitationEO.getProtocolSolicitationId());
		BCiProtocolSolicitationCarPoolDataOTO protocolSolicitationCarPoolDataOTO = resolveProtocolSolicitationCarPoolDataOTO(
				sessionUser,
				protocolSolicitationStrategy,
				protocolSolicitationEO);

		BCigdProtocolSolicitationCarPoolModificationResultOTO protocolSolicitationCarPoolModificationResultOTO = protocolSolicitationTOHelper.fillProtocolSolicitationCarPoolModificationResultOTO(
				new BCcgdProtocolSolicitationCarPoolModificationResultOTO(),
				true,
				null,
				false,
				true,
				null,
				protocolSolicitationCarPoolDataOTO,
				protocolSolicitationSelectionApplyingPermissionLevel,
				protocolSolicitationCarPoolApplyingPermissionLevel,
				protocolSolicitationCarModelApplyingPermissionLevel,
				protocolSolicitationSubmittingPermissionLevel);

		return protocolSolicitationCarPoolModificationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_SOLICITATION, paramName = PROTOCOL_SOLICITATION_ID_PARAM_NAME)
	public BCiProtocolSolicitationCarModelBrowseViewOTO getProtocolSolicitationCarModelBrowseView(
			BCcDataId aProtocolSolicitationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		validateTransaction(sessionUser, aProtocolSolicitationId, aTransactionId, false);

		BCcProtocolSolicitationEO protocolSolicitationEO = protocolDAO.getProtocolSolicitation(aProtocolSolicitationId, LockMode.NONE);
		BCiProtocolSolicitationStrategy protocolSolicitationStrategy = resolveProtocolSolicitationStrategy(protocolSolicitationEO.getProtocolSolicitationTransaction());

		List<BCiProtocolSolicitationCarModelFlatItemOTO> protocolSolicitationCarModelFlatItemList = protocolDAO.getProtocolSolicitationCarModelItemList(
				aProtocolSolicitationId,
				aDataFilter);
		Long protocolSolicitationCarModelItemCount = protocolDAO.getProtocolSolicitationCarModelItemCount(aProtocolSolicitationId, aDataFilter);

		List<BCiProtocolSolicitationCarModelItemOTO> protocolSolicitationCarModelItemList = protocolSolicitationCarModelFlatItemList.stream().map(
						protocolSolicitationCarModelFlatItemOTO -> convertProtocolRequestCarModelItem(
								sessionUser,
								protocolSolicitationEO,
								protocolSolicitationCarModelFlatItemOTO))
				.collect(Collectors.toList());

		BCiProtocolSolicitationCarModelItemOTO protocolSolicitationCarModelItemOTO = resolveProtocolSolicitationOtherCarModelsItemOTO(
				sessionUser,
				protocolSolicitationStrategy,
				aProtocolSolicitationId);

		String message = protocolSolicitationStrategy.resolveProtocolSolicitationCarModelMessage(protocolSolicitationEO);

		BCigdProtocolSolicitationCarModelBrowseViewOTO protocolSolicitationCarModelBrowseViewOTO = protocolSolicitationTOHelper.fillProtocolSolicitationCarModelBrowseViewOTO(
				new BCcgdProtocolSolicitationCarModelBrowseViewOTO(),
				protocolSolicitationCarModelItemList,
				protocolSolicitationCarModelItemCount,
				protocolSolicitationCarModelItemOTO,
				protocolSolicitationEO,
				message,
				BCnPermissionLevel.ENABLED);
		return protocolSolicitationCarModelBrowseViewOTO;
	}

	private BCiProtocolSolicitationCarModelItemOTO convertProtocolRequestCarModelItem(
			BCiSessionUser aSessionUser,
			BCcProtocolSolicitationEO aProtocolSolicitationEO,
			BCiProtocolSolicitationCarModelFlatItemOTO aProtocolSolicitationCarModelFlatItemOTO) {

		BCnPermissionLevel protocolSolicitationRequestedCarModelCarCountModificationPermission = protocolSecurityResolver.resolveProtocolSolicitationRequestedCarModelCarCountModificationPermissionLevel(
				aSessionUser,
				aProtocolSolicitationEO.getProtocolSolicitationId(),
				aProtocolSolicitationCarModelFlatItemOTO.getCarModelId());
		BCiIntegerCellValueOTO requestedCarCountOTO = protocolSolicitationTOHelper.fillIntegerCellValueOTO(
				new BCcgdIntegerCellValueOTO(),
				aProtocolSolicitationCarModelFlatItemOTO.getRequestedCarCount(),
				null,
				!BCsObjectUtils.objectsEqual(
						aProtocolSolicitationCarModelFlatItemOTO.getCurrentCarCount(),
						aProtocolSolicitationCarModelFlatItemOTO.getRequestedCarCount()),
				BCsCommonConsts.MINIMAL_PROTOCOL_CAR_COUNT,
				null,
				aProtocolSolicitationCarModelFlatItemOTO.getChangeDate(),
				protocolSolicitationRequestedCarModelCarCountModificationPermission);

		BCnPermissionLevel protocolSolicitationRequestedCarModelDiscountModificationPermission = protocolSecurityResolver.resolveProtocolSolicitationRequestedCarModelDiscountModificationPermissionLevel(
				aSessionUser,
				aProtocolSolicitationEO.getProtocolSolicitationId(),
				aProtocolSolicitationCarModelFlatItemOTO.getCarModelId());
		BCiBigDecimalCellValueOTO requestedDiscountOTO = protocolSolicitationTOHelper.fillBigDecimalCellValueOTO(
				new BCcgdBigDecimalCellValueOTO(),
				aProtocolSolicitationCarModelFlatItemOTO.getRequestedDiscount(),
				null,
				!BCsCommonUtils.bigDecimalsEqual(
						aProtocolSolicitationCarModelFlatItemOTO.getCurrentDiscount(),
						aProtocolSolicitationCarModelFlatItemOTO.getRequestedDiscount()),
				BCsCommonConsts.MINIMAL_DECIMAL_PROTOCOL_DISCOUNT,
				BCsCommonConsts.MAXIMAL_DECIMAL_PROTOCOL_DISCOUNT,
				aProtocolSolicitationCarModelFlatItemOTO.getChangeDate(),
				protocolSolicitationRequestedCarModelDiscountModificationPermission);

		BCnPermissionLevel protocolSolicitationRequestedCarModelCommentModificationPermission = protocolSecurityResolver.resolveProtocolSolicitationRequestedCarModelCommentModificationPermissionLevel(
				aSessionUser,
				aProtocolSolicitationEO.getProtocolSolicitationId(),
				aProtocolSolicitationCarModelFlatItemOTO.getCarModelId());
		BCiStringCellValueOTO carModelCommentOTO = protocolSolicitationTOHelper.fillStringCellValueOTO(
				new BCcgdStringCellValueOTO(),
				aProtocolSolicitationCarModelFlatItemOTO.getCarModelComment(),
				null,
				StringUtils.isNotEmpty(aProtocolSolicitationCarModelFlatItemOTO.getCarModelComment()),
				aProtocolSolicitationCarModelFlatItemOTO.getChangeDate(),
				protocolSolicitationRequestedCarModelCommentModificationPermission);

		boolean isDefaultDiscount =
				aProtocolSolicitationCarModelFlatItemOTO.getProtocolBaseConditionCarModelId() != null && BCsCommonUtils.bigDecimalsEqual(
						aProtocolSolicitationCarModelFlatItemOTO.getDefaultDiscount(),
						aProtocolSolicitationCarModelFlatItemOTO.getRequestedDiscount());

		BCigdProtocolSolicitationCarModelItemOTO protocolSolicitationCarModelItemOTO = protocolSolicitationTOHelper.fillProtocolSolicitationCarModelItemOTO(
				new BCcgdProtocolSolicitationCarModelItemOTO(),
				aProtocolSolicitationCarModelFlatItemOTO,
				requestedCarCountOTO,
				requestedDiscountOTO,
				carModelCommentOTO,
				isDefaultDiscount);

		return protocolSolicitationCarModelItemOTO;
	}

	private BCiProtocolSolicitationCarModelItemOTO resolveProtocolSolicitationOtherCarModelsItemOTO(
			BCiSessionUser aSessionUser,
			BCiProtocolSolicitationStrategy aProtocolSolicitationStrategy,
			BCcDataId aProtocolSolicitationId) {

		boolean otherCarModelsSupported = aProtocolSolicitationStrategy.isOtherCarModelsSupported();
		if (!otherCarModelsSupported) {
			return null;
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolSolicitationCarModelEO protocolSolicitationCarModelEO = protocolDAO.findProtocolSolicitationOtherCarModels(
				aProtocolSolicitationId);

		BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolSolicitationRequestedCarModelCarCountModificationPermissionLevel(
				aSessionUser,
				aProtocolSolicitationId,
				null);

		BCiIntegerCellValueOTO requestedCarCountOTO = protocolSolicitationTOHelper.fillIntegerCellValueOTO(
				new BCcgdIntegerCellValueOTO(),
				protocolSolicitationCarModelEO != null ? protocolSolicitationCarModelEO.getRequestedCarCount() : null,
				null,
				protocolSolicitationCarModelEO != null && protocolSolicitationCarModelEO.getRequestedCarCount() != null,
				BCsCommonConsts.MINIMAL_PROTOCOL_CAR_COUNT,
				null,
				null,
				permissionLevel);

		return protocolSolicitationTOHelper.fillProtocolSolicitationCarModelItemOTO(
				new BCcgdProtocolSolicitationCarModelItemOTO(),
				null,
				null,
				BCsLocalizator.getText(BCrgPSAFSBundle.SOLICITATION_FACADE_OTHERMODELSNAME),
				null,
				null,
				requestedCarCountOTO,
				null,
				null,
				false,
				null);

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_SOLICITATION, paramName = PROTOCOL_SOLICITATION_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyProtocolSolicitationCarModelGridConfiguration(
			BCcDataId aProtocolSolicitationId,
			BCcDataId aTransactionId,
			BCnProtocolSolicitationCarModelGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		validateTransaction(getSessionUser(), aProtocolSolicitationId, aTransactionId, false);

		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_SOLICITATION, paramName = PROTOCOL_SOLICITATION_ID_PARAM_NAME)
	public String getProtocolSolicitationCarModelBrowseExportAsyncProcess(
			BCcDataId aProtocolSolicitationId,
			BCcDataId aTransactionId,
			BCiExportDataFilterITO<?> aFilter) {

		validateTransaction(getSessionUser(), aProtocolSolicitationId, aTransactionId, false);

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createProtocolSolicitationCarModelBrowseExport(
				aProtocolSolicitationId,
				aFilter,
				aProcessTask));
		return pId;
	}

	private BCcDataId createProtocolSolicitationCarModelBrowseExport(
			BCcDataId aProtocolSolicitationId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> protocolDAO.getProtocolSolicitationCarModelItemList(
						aProtocolSolicitationId,
						dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolSolicitationCarModelModificationResultOTO modifyRequestedOtherCarModelsCarCount(
			BCcDataId aProtocolSolicitationId,
			BCcDataId aTransactionId,
			Integer aCarCount,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolSolicitationRequestedCarModelCarCountModificationPermissionLevel(
				sessionUser,
				aProtocolSolicitationId,
				null);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User can not modify solicitation car model data!");
		}

		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		validateTransaction(sessionUser, aProtocolSolicitationId, aTransactionId, true);
		BCcProtocolSolicitationEO protocolSolicitationEO = protocolDAO.getProtocolSolicitation(
				aProtocolSolicitationId,
				LockMode.PESSIMISTIC_WRITE);

		BCcProtocolSolicitationCarModelEO protocolSolicitationCarModelEO = protocolDAO.findProtocolSolicitationOtherCarModels(
				aProtocolSolicitationId);
		boolean isCarModelRelevant = aCarCount != null && aCarCount > 0;
		if (protocolSolicitationCarModelEO == null && isCarModelRelevant) {
			protocolSolicitationCarModelEO = new BCcProtocolSolicitationCarModelEO();
			fillProtocolSolicitationOtherCarModel(protocolSolicitationCarModelEO, protocolSolicitationEO);
			protocolSolicitationCarModelEO.setRequestedCarCount(aCarCount);

			protocolDAO.insertProtocolSolicitationCarModel(protocolSolicitationCarModelEO);
		}
		else if (isCarModelRelevant) {
			protocolSolicitationCarModelEO.setRequestedCarCount(aCarCount);
		}
		else {
			protocolDAO.deleteProtocolSolicitationCarModel(protocolSolicitationCarModelEO);
		}
		protocolDAO.flush();

		BCiProtocolSolicitationStrategy protocolSolicitationStrategy = resolveProtocolSolicitationStrategy(protocolSolicitationEO.getProtocolSolicitationTransaction());
		BCiProtocolSolicitationCarModelItemOTO protocolSolicitationCarModelItemOTO = resolveProtocolSolicitationOtherCarModelsItemOTO(
				sessionUser,
				protocolSolicitationStrategy,
				aProtocolSolicitationId);

		BCnPermissionLevel protocolSolicitationSelectionApplyingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationSelectionApplyingPermissionLevel(
				sessionUser,
				protocolSolicitationEO.getProtocolSolicitationId());
		BCnPermissionLevel protocolSolicitationCarPoolApplyingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationCarPoolApplyingPermissionLevel(
				sessionUser,
				protocolSolicitationEO.getProtocolSolicitationId());
		BCnPermissionLevel protocolSolicitationCarModelApplyingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationCarModelApplyingPermissionLevel(
				sessionUser,
				protocolSolicitationEO.getProtocolSolicitationId());
		BCnPermissionLevel protocolSolicitationSubmittingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationSubmittingPermissionLevel(
				sessionUser,
				protocolSolicitationEO.getProtocolSolicitationId());

		BCigdProtocolSolicitationCarModelModificationResultOTO protocolSolicitationCarModelModificationResultOTO = protocolSolicitationTOHelper.fillProtocolSolicitationCarModelModificationResultOTO(
				new BCcgdProtocolSolicitationCarModelModificationResultOTO(),
				true,
				null,
				false,
				false,
				protocolSolicitationCarModelItemOTO,
				protocolSolicitationSelectionApplyingPermissionLevel,
				protocolSolicitationCarPoolApplyingPermissionLevel,
				protocolSolicitationCarModelApplyingPermissionLevel,
				protocolSolicitationSubmittingPermissionLevel);
		return protocolSolicitationCarModelModificationResultOTO;
	}

	private void fillProtocolSolicitationOtherCarModel(
			BCcProtocolSolicitationCarModelEO aProtocolSolicitationCarModelEO,
			BCcProtocolSolicitationEO aProtocolSolicitationEO) {
		aProtocolSolicitationCarModelEO.setProtocolSolicitation(aProtocolSolicitationEO);
		aProtocolSolicitationCarModelEO.setProtocolCarModel(null);
		aProtocolSolicitationCarModelEO.setProtocolBaseConditionCarModel(null);
		aProtocolSolicitationCarModelEO.setCarModel(null);
		aProtocolSolicitationCarModelEO.setOtherCarModels(true);
		aProtocolSolicitationCarModelEO.setCurrentCarCount(null);
		aProtocolSolicitationCarModelEO.setCurrentDiscount(null);
		aProtocolSolicitationCarModelEO.setRequestedCarCount(null);
		aProtocolSolicitationCarModelEO.setRequestedDiscount(null);
		aProtocolSolicitationCarModelEO.setCarModelComment(null);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolSolicitationCarModelModificationResultOTO modifyRequestedCarModelCarCount(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aProtocolSolicitationId,
			BCcDataId aTransactionId,
			Integer aCarCount,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolSolicitationRequestedCarModelCarCountModificationPermissionLevel(
				sessionUser,
				aProtocolSolicitationId,
				aProtocolBaseConditionCarModelId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User can not modify solicitation car model data!");
		}

		BCiProtocolSolicitationCarModelModificationResultOTO protocolSolicitationCarModelModificationResultOTO = modifyProtocolSolicitationCarModel(
				getSessionUser(),
				aProtocolBaseConditionCarModelId,
				aProtocolSolicitationId,
				aTransactionId,
				aProtocolSolicitationCarModelEO -> aProtocolSolicitationCarModelEO.setRequestedCarCount(aCarCount));
		return protocolSolicitationCarModelModificationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolSolicitationCarModelModificationResultOTO modifyRequestedCarModelDiscount(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aProtocolSolicitationId,
			BCcDataId aTransactionId,
			BigDecimal aDiscount,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolSolicitationRequestedCarModelDiscountModificationPermissionLevel(
				sessionUser,
				aProtocolSolicitationId,
				aProtocolBaseConditionCarModelId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User can not modify solicitation car model data!");
		}

		BCiProtocolSolicitationCarModelModificationResultOTO protocolSolicitationCarModelModificationResultOTO = modifyProtocolSolicitationCarModel(
				sessionUser,
				aProtocolBaseConditionCarModelId,
				aProtocolSolicitationId,
				aTransactionId,
				aProtocolSolicitationCarModelEO -> aProtocolSolicitationCarModelEO.setRequestedDiscount(aDiscount));
		return protocolSolicitationCarModelModificationResultOTO;

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolSolicitationCarModelModificationResultOTO modifyRequestedCarModelComment(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aProtocolSolicitationId,
			BCcDataId aTransactionId,
			String aComment,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolSolicitationRequestedCarModelCommentModificationPermissionLevel(
				sessionUser,
				aProtocolSolicitationId,
				aProtocolBaseConditionCarModelId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User can not modify solicitation car model data!");
		}

		BCiProtocolSolicitationCarModelModificationResultOTO protocolSolicitationCarModelModificationResultOTO = modifyProtocolSolicitationCarModel(
				sessionUser,
				aProtocolBaseConditionCarModelId,
				aProtocolSolicitationId,
				aTransactionId,
				aProtocolSolicitationCarModelEO -> aProtocolSolicitationCarModelEO.setCarModelComment(aComment));
		return protocolSolicitationCarModelModificationResultOTO;
	}

	private BCiProtocolSolicitationCarModelModificationResultOTO modifyProtocolSolicitationCarModel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelId,
			BCcDataId aProtocolSolicitationId,
			BCcDataId aTransactionId,
			Consumer<BCcProtocolSolicitationCarModelEO> aProtocolSolicitationCarModelModifier) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		validateTransaction(aSessionUser, aProtocolSolicitationId, aTransactionId, true);
		BCcProtocolSolicitationEO protocolSolicitationEO = protocolDAO.getProtocolSolicitation(
				aProtocolSolicitationId,
				LockMode.PESSIMISTIC_WRITE);

		BCiProtocolSolicitationStrategy protocolSolicitationStrategy = resolveProtocolSolicitationStrategy(protocolSolicitationEO.getProtocolSolicitationTransaction());

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolSolicitationEO.getProtocolBaseCondition();

		BCcCarModelEO carModelEO = null;
		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = null;
		if (protocolBaseConditionEO != null) {
			protocolBaseConditionCarModelEO = protocolDAO.findProtocolBaseConditionCarModel(
					protocolBaseConditionEO.getProtocolBaseConditionId(),
					aCarModelId);

			if (protocolBaseConditionCarModelEO == null) {
				throw new IllegalArgumentException("Invalid car model!");
			}
		}
		else {
			carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);
		}

		BCcProtocolSolicitationCarModelEO protocolSolicitationCarModelEO = protocolDAO.findProtocolSolicitationCarModel(
				aProtocolSolicitationId,
				aCarModelId);
		if (protocolSolicitationCarModelEO == null) {

			protocolSolicitationCarModelEO = new BCcProtocolSolicitationCarModelEO();
			protocolSolicitationCarModelEO.setProtocolSolicitation(protocolSolicitationEO);
			protocolSolicitationCarModelEO.setProtocolCarModel(null);
			protocolSolicitationCarModelEO.setProtocolBaseConditionCarModel(protocolBaseConditionCarModelEO);
			protocolSolicitationCarModelEO.setCarModel(carModelEO);
			protocolSolicitationCarModelEO.setOtherCarModels(false);
			protocolSolicitationCarModelEO.setCurrentCarCount(null);
			protocolSolicitationCarModelEO.setCurrentDiscount(null);
			protocolSolicitationCarModelEO.setRequestedCarCount(null);
			protocolSolicitationCarModelEO.setRequestedDiscount(null);
			protocolSolicitationCarModelEO.setCarModelComment(null);
		}

		aProtocolSolicitationCarModelModifier.accept(protocolSolicitationCarModelEO);

		boolean carCountRequired = protocolBaseConditionEO != null && protocolBaseConditionEO.getProtocolType().isCarCountRequired();
		if (carCountRequired
				&& (protocolSolicitationCarModelEO.getRequestedCarCount() == null || protocolSolicitationCarModelEO.getRequestedCarCount() <= 0)) {
			protocolSolicitationCarModelEO.setRequestedDiscount(null);
		}

		boolean isProtocolSolicitationCarModelRelevant = resolveIsProtocolSolicitationCarModelRelevant(
				protocolSolicitationStrategy,
				protocolSolicitationCarModelEO);
		if (isProtocolSolicitationCarModelRelevant) {
			if (protocolSolicitationCarModelEO.getProtocolSolicitationCarModelId() == null) {
				protocolDAO.insertProtocolSolicitationCarModel(protocolSolicitationCarModelEO);
			}
		}
		else if (protocolSolicitationCarModelEO.getProtocolSolicitationCarModelId() != null) {
			protocolDAO.deleteProtocolSolicitationCarModel(protocolSolicitationCarModelEO);
		}

		protocolDAO.flush();

		BCiProtocolSolicitationCarModelFlatItemOTO protocolSolicitationCarModelFlatItemOTO = protocolDAO.getProtocolSolicitationCarModelItem(
				protocolSolicitationEO.getProtocolSolicitationId(),
				aCarModelId);
		BCiProtocolSolicitationCarModelItemOTO protocolSolicitationCarModelItemOTO = convertProtocolRequestCarModelItem(
				aSessionUser,
				protocolSolicitationEO,
				protocolSolicitationCarModelFlatItemOTO);

		BCnPermissionLevel protocolSolicitationSelectionApplyingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationSelectionApplyingPermissionLevel(
				aSessionUser,
				protocolSolicitationEO.getProtocolSolicitationId());
		BCnPermissionLevel protocolSolicitationCarPoolApplyingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationCarPoolApplyingPermissionLevel(
				aSessionUser,
				protocolSolicitationEO.getProtocolSolicitationId());
		BCnPermissionLevel protocolSolicitationCarModelApplyingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationCarModelApplyingPermissionLevel(
				aSessionUser,
				protocolSolicitationEO.getProtocolSolicitationId());
		BCnPermissionLevel protocolSolicitationSubmittingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationSubmittingPermissionLevel(
				aSessionUser,
				protocolSolicitationEO.getProtocolSolicitationId());

		BCigdProtocolSolicitationCarModelModificationResultOTO protocolSolicitationCarModelModificationResultOTO = protocolSolicitationTOHelper.fillProtocolSolicitationCarModelModificationResultOTO(
				new BCcgdProtocolSolicitationCarModelModificationResultOTO(),
				true,
				null,
				false,
				false,
				protocolSolicitationCarModelItemOTO,
				protocolSolicitationSelectionApplyingPermissionLevel,
				protocolSolicitationCarPoolApplyingPermissionLevel,
				protocolSolicitationCarModelApplyingPermissionLevel,
				protocolSolicitationSubmittingPermissionLevel);
		return protocolSolicitationCarModelModificationResultOTO;
	}

	private boolean resolveIsProtocolSolicitationCarModelRelevant(
			BCiProtocolSolicitationStrategy aProtocolSolicitationStrategy,
			BCcProtocolSolicitationCarModelEO aProtocolSolicitationCarModelEO) {

		if (aProtocolSolicitationCarModelEO.getProtocolCarModel() != null) {
			return true;
		}
		if (aProtocolSolicitationCarModelEO.getRequestedCarCount() != null || aProtocolSolicitationCarModelEO.getRequestedDiscount() != null) {
			return true;
		}
		if (aProtocolSolicitationCarModelEO.isOtherCarModels() && aProtocolSolicitationStrategy.isOtherCarModelsSupported()) {
			return true;
		}

		return false;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.APPLY_PROTOCOL_SOLICITATION_CAR_MODEL_DATA, paramName = PROTOCOL_SOLICITATION_ID_PARAM_NAME)
	public BCiProtocolSolicitationCarModelDataModificationResultOTO applyProtocolSolicitationCarModelData(
			BCcDataId aProtocolSolicitationId,
			BCcDataId aTransactionId,
			BCiProtocolSolicitationCommentDataITO aProtocolSolicitationCommentDataITO) {

		BCiSessionUser sessionUser = getSessionUser();

		Pair<BCcDataId, Boolean> defaultProtocolSolicitationResult = getTransactionalConcurrencyMediator().execute(() -> submitDefaultProtocolSolicitation(
						sessionUser,
						aProtocolSolicitationId,
						aTransactionId,
						aProtocolSolicitationCommentDataITO),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Creating default protocol request");

		BCcDataId protocolRequestId = defaultProtocolSolicitationResult.getKey();
		Boolean protocolRequestCanBeApproved = defaultProtocolSolicitationResult.getValue();
		if (Boolean.TRUE.equals(protocolRequestCanBeApproved)) {
			getTransactionalModificationExecutor()
					.executeModification(
							() -> approveProtocolSolicitation(sessionUser, protocolRequestId),
							aIsSuccess -> !Boolean.TRUE.equals(aIsSuccess));

			createMultiMandantProtocolSolicitationCreationAsyncProcess(sessionUser, aProtocolSolicitationId);
		}

		BCigdProtocolSolicitationCarModelDataModificationResultOTO protocolSolicitationCarModelDataModificationResultOTO = getTransactionalConcurrencyMediator().execute(
				() -> resolveFollowUpProtocolSolicitation(
						sessionUser,
						protocolRequestId),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Creating follow protocol solicitation");

		return protocolSolicitationCarModelDataModificationResultOTO;
	}

	private void createMultiMandantProtocolSolicitationCreationAsyncProcess(BCiSessionUser aSessionUser, BCcDataId aProtocolSolicitationId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		getAsyncProcessExecutor().createAsyncProcessTask(aProcessTask -> {

			List<BCcDataId> marketMandantIdList = getTransactionalConcurrencyMediator().execute(() -> {
				BCcProtocolSolicitationEO originalProtocolSolicitationEO = protocolDAO.getProtocolSolicitation(
						aProtocolSolicitationId,
						LockMode.NONE);
				BCiProtocolSolicitationStrategy protocolSolicitationStrategy = resolveProtocolSolicitationStrategy(
						originalProtocolSolicitationEO.getMarketMandant(),
						originalProtocolSolicitationEO.getDealer());

				boolean isMultiMandantProtocolCreationSupported = protocolSolicitationStrategy.isMultiMandantProtocolCreationSupported(
						originalProtocolSolicitationEO);
				if (!isMultiMandantProtocolCreationSupported) {
					return Collections.emptyList();
				}

				List<BCcSystemConfigurationEO> systemConfigurationList = systemDAO.getSystemConfigurationList(
						null,
						originalProtocolSolicitationEO.getMarketId(),
						null,
						true,
						null,
						true);
				List<BCcDataId> locMarketMandantIdList = systemConfigurationList.stream()
						.map(e -> e.getMarketMandant().getMarketMandantId())
						.filter(e -> !BCsObjectUtils.objectsEqual(originalProtocolSolicitationEO.getMarketMandantId(), e))
						.collect(
								Collectors.toList());
				return locMarketMandantIdList;

			}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Context resolving");

			for (BCcDataId marketMandantId : marketMandantIdList) {
				try {
					getTransactionalConcurrencyMediator().execute(
							() -> createAndApproveOtherMandantProtocolSolicitation(
									aSessionUser,
									marketMandantId,
									aProtocolSolicitationId),
							BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
							"Mutlibrand solicitation processing");
				}
				catch (Throwable aThrowable) {
					getLog().error(
							"Mutlibrand solicitation creation failed for [" + aProtocolSolicitationId + "] and [" + marketMandantId + "]",
							aThrowable);
				}
			}
		});
	}

	private BCigdProtocolSolicitationCarModelDataModificationResultOTO resolveFollowUpProtocolSolicitation(
			BCiSessionUser aSessionUser,
			BCcDataId aSourceProtocolRequestId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestSolicitationEO protocolRequestSolicitationEO = protocolDAO.getProtocolRequestSolicitation(
				aSourceProtocolRequestId,
				LockMode.PESSIMISTIC_WRITE);

		BCcProtocolSolicitationEO protocolSolicitationEO = protocolRequestSolicitationEO.getProtocolSolicitation();

		BCcProtocolEO protocolEO = protocolRequestSolicitationEO.getProtocol();
		BCiProtocolSolicitationStrategy protocolSolicitationStrategy = resolveProtocolSolicitationStrategy(
				protocolSolicitationEO.getMarketMandant(),
				protocolRequestSolicitationEO.getDealer());

		BCiProtocolSolicitationBaseData protocolSolicitationBaseData = protocolSolicitationStrategy.resolveProtocolSolicitationBaseData(
				protocolEO,
				protocolSolicitationEO.getReferenceDate());
		if (!BCsObjectUtils.objectsEqual(protocolSolicitationBaseData.getScoringGroup(), protocolSolicitationEO.getScoringGroup())) {
			throw new IllegalArgumentException("Unexpected scoring group!");
		}

		BCcProtocolSolicitationEO followupProtocolSolicitationEO = createFollowupProtocolSolicitation(
				aSessionUser,
				protocolSolicitationStrategy,
				protocolRequestSolicitationEO);
		BCiProtocolSolicitationDataOTO protocolSolicitationDataOTO = resolveProtocolSolicitationData(
				aSessionUser,
				protocolSolicitationStrategy,
				followupProtocolSolicitationEO);

		String msg;
		if (BCnProtocolRequestState.APPROVED.equals(protocolRequestSolicitationEO.getProtocolRequestState())) {
			msg = BCsLocalizator.getText(
					BCrgPSAFSBundle.FACADE_SOLICITATION_CREATESOLICITATIONISAPPROVED,
					BCsCommonUtils.formatShortDate(
							protocolRequestSolicitationEO.getProtocol().getValidUntil(),
							BCsLocaleContextHolder.getTimeZone(),
							BCsLocaleContextHolder.getLocale()));

		}
		else {
			msg = BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_SOLICITATION_CREATEDSOLICITATIONMUSTBEREVIEWED);
		}

		BCigdMessageOTO messageOTO = protocolSolicitationTOHelper.fillMessageOTO(
				new BCcgdMessageOTO(),
				BCnMessageType.INFO,
				msg);

		BCigdProtocolSolicitationCarModelDataModificationResultOTO protocolSolicitationCarModelDataModificationResultOTO = protocolSolicitationTOHelper.fillProtocolSolicitationCarModelDataModificationResultOTO(
				new BCcgdProtocolSolicitationCarModelDataModificationResultOTO(),
				true,
				messageOTO,
				protocolSolicitationDataOTO);

		return protocolSolicitationCarModelDataModificationResultOTO;

	}

	private Pair<BCcDataId, Boolean> submitDefaultProtocolSolicitation(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolSolicitationId,
			BCcDataId aTransactionId,
			BCiProtocolSolicitationCommentDataITO aProtocolSolicitationCommentDataITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		validateTransaction(aSessionUser, aProtocolSolicitationId, aTransactionId, true);
		BCcProtocolSolicitationEO protocolSolicitationEO = protocolDAO.getProtocolSolicitation(
				aProtocolSolicitationId,
				LockMode.PESSIMISTIC_WRITE);
		BCcProtocolSolicitationTransactionEO protocolSolicitationTransactionEO = protocolSolicitationEO.getProtocolSolicitationTransaction();

		BCiProtocolSolicitationStrategy protocolSolicitationStrategy = resolveProtocolSolicitationStrategy(protocolSolicitationTransactionEO);
		updateProtocolSolicitationCommentData(protocolSolicitationEO, aProtocolSolicitationCommentDataITO);

		String validationMessage = protocolSolicitationStrategy.validateDefaultProtocolSolicitationSubmit(protocolSolicitationEO);
		if (validationMessage != null) {
			throw localizableException(validationMessage, BCnMessageType.WARNING);
		}

		Pair<BCcDataId, Boolean> protocolSolicitationResult = submitDefaultProtocolSolicitation(
				aSessionUser,
				protocolSolicitationStrategy,
				protocolSolicitationEO);
		return protocolSolicitationResult;
	}

	private Pair<BCcDataId, Boolean> submitDefaultProtocolSolicitation(
			BCiSessionUser aSessionUser,
			BCiProtocolSolicitationStrategy aProtocolSolicitationStrategy,
			BCcProtocolSolicitationEO aProtocolSolicitationEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		if (!aProtocolSolicitationStrategy.isScoringGroupSelectionSupported()) {
			throw new IllegalArgumentException();
		}

		BCiProtocolSolicitationScoreEvaluationResult protocolSolicitationScoreEvaluationResult = protocolCoreService.evaluateProtocolSolicitationScore(
				aProtocolSolicitationEO.getProtocolSolicitationId());
		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(
				protocolSolicitationScoreEvaluationResult.getProtocolBaseConditionId(),
				LockMode.NONE);

		aProtocolSolicitationEO.setProtocolBaseCondition(protocolBaseConditionEO);
		aProtocolSolicitationEO.setForcedManualSolicitation(protocolSolicitationScoreEvaluationResult.isForcedManualSolicitation());
		aProtocolSolicitationEO.setManualSolicitation(false);
		aProtocolSolicitationEO.setScoringLevel(protocolSolicitationScoreEvaluationResult.getScoringLevel());
		generateProtocolSolicitationScoringKpiValues(
				aProtocolSolicitationEO,
				protocolSolicitationScoreEvaluationResult.getProtocolSolicitationScoringKpiValueList());

		if (protocolSolicitationScoreEvaluationResult.getEffectiveScoringProtocolSolicitationId() != null) {
			BCcProtocolSolicitationEO effectiveScoringProtocolSolicitationEO = protocolDAO.getProtocolSolicitation(
					protocolSolicitationScoreEvaluationResult.getEffectiveScoringProtocolSolicitationId(),
					LockMode.NONE);
			aProtocolSolicitationEO.setScoringReferenceProtocolSolicitation(effectiveScoringProtocolSolicitationEO);
		}

		/* update protocol base condition model references and default discounts */
		BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();
		updateProtocolSolicitationCarModels(aProtocolSolicitationStrategy, aProtocolSolicitationEO, aProtocolSolicitationCarModelEO -> {

			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = aProtocolSolicitationCarModelEO.getProtocolBaseConditionCarModel();
			if (aProtocolSolicitationCarModelEO.getRequestedDiscount() != null || protocolBaseConditionCarModelEO == null) {
				return;
			}
			aProtocolSolicitationCarModelEO.setRequestedDiscount(protocolBaseConditionCarModelEO.getDefaultDiscount());
			if (aProtocolSolicitationCarModelEO.getRequestedCarCount() == null && protocolTypeEO.isCarCountRequired()) {
				aProtocolSolicitationCarModelEO.setRequestedCarCount(1);
			}
		});

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);
		BCcProtocolRequestSolicitationEO protocolRequestSolicitationEO = submitProtocolSolicitation(
				aSessionUser,
				modificationContext, aProtocolSolicitationStrategy,
				aProtocolSolicitationEO.getProtocolSolicitationTransaction(),
				aProtocolSolicitationEO);

		if (!protocolSolicitationScoreEvaluationResult.isForcedManualSolicitation()
				&& protocolSolicitationScoreEvaluationResult.getEffectiveScoringProtocolSolicitationId() == null) {
			protocolRequestSolicitationEO.getProtocol().getCustomer().setScoringReferenceProtocolRequestSolicitation(protocolRequestSolicitationEO);
		}

		return Pair.of(
				protocolRequestSolicitationEO.getProtocolRequestId(),
				!protocolSolicitationScoreEvaluationResult.isForcedManualSolicitation());
	}

	private Boolean approveProtocolSolicitation(BCiSessionUser aSessionUser, BCcDataId aProtocolRequestId) {
		try {
			BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);
			protocolCoreService.initializeProtocolRequest(modificationContext, aProtocolRequestId);
			Boolean success = protocolRequestStateResolver.modifyProtocolRequestState(
					aSessionUser,
					modificationContext,
					aProtocolRequestId,
					BCnProtocolRequestState.APPROVED,
					null,
					(aSuccess, aMessageOTO, aProtocolBusinessRuleValidatorResult) -> {
						if (aMessageOTO != null) {
							getLog().error(
									"Protocol request [" + aProtocolRequestId + "] cannot be automaticly approved [" + aMessageOTO.getText() + "]!");
						}
						return aSuccess;
					},
					false,
					null);
			if (!Boolean.TRUE.equals(success)) {
				return false;
			}
		}
		catch (Throwable aThrowable) {
			getLog().error(
					"Protocol request [" + aProtocolRequestId + "] cannot be automaticly approved !", aThrowable);
			return false;
		}
		return true;
	}

	private void generateProtocolSolicitationScoringKpiValues(
			BCcProtocolSolicitationEO aProtocolSolicitationEO,
			List<BCiProtocolSolicitationScoringKpiValue> aKpiValueList) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		for (BCiProtocolSolicitationScoringKpiValue protocolSolicitationScoringKpiValue : aKpiValueList) {
			BCcScoringKpiValueEO scoringKpiValueEO = protocolDAO.getScoringKpiValue(
					protocolSolicitationScoringKpiValue.getScoringKpiValueId(),
					LockMode.NONE);

			BCcProtocolSolicitationScoringKpiValueEO protocolSolicitationScoringKpiValueEO = new BCcProtocolSolicitationScoringKpiValueEO();
			protocolSolicitationScoringKpiValueEO.setProtocolSolicitation(aProtocolSolicitationEO);
			protocolSolicitationScoringKpiValueEO.setScoringKpiValue(scoringKpiValueEO);
			protocolSolicitationScoringKpiValueEO.setVolume(protocolSolicitationScoringKpiValue.getVolume());

			protocolDAO.insertProtocolSolicitationScoringKpiValue(protocolSolicitationScoringKpiValueEO);
		}
	}

	private BCcProtocolSolicitationEO createFollowupProtocolSolicitation(
			BCiSessionUser aSessionUser,
			BCiProtocolSolicitationStrategy aProtocolSolicitationStrategy,
			BCcProtocolRequestSolicitationEO aSourceProtocolRequestSolicitationEO) {

		BCcProtocolEO protocolEO = aSourceProtocolRequestSolicitationEO.getProtocol();
		BCcProtocolSolicitationEO sourceProtocolSolicitationEO = aSourceProtocolRequestSolicitationEO.getProtocolSolicitation();

		BCiProtocolSolicitationBaseData protocolSolicitationBaseData = aProtocolSolicitationStrategy.resolveProtocolSolicitationBaseData(
				protocolEO,
				sourceProtocolSolicitationEO.getReferenceDate());
		if (!BCsObjectUtils.objectsEqual(protocolSolicitationBaseData.getScoringGroup(), sourceProtocolSolicitationEO.getScoringGroup())) {
			throw new IllegalArgumentException("Unexpected scoring group!");
		}

		BCcProtocolSolicitationEO newProtocolSolicitationEO = createProtocolSolicitation(
				aSessionUser,
				protocolSolicitationBaseData,
				protocolEO.getCustomer(),
				sourceProtocolSolicitationEO.getDealer(),
				null);
		newProtocolSolicitationEO.setCarPoolType(sourceProtocolSolicitationEO.getCarPoolType());
		BCcProtocolSolicitationTransactionEO newProtocolSolicitationTransactionEO = newProtocolSolicitationEO.getProtocolSolicitationTransaction();
		newProtocolSolicitationTransactionEO.setOriginalProtocolSolicitation(sourceProtocolSolicitationEO);

		/* Copy car pool data */
		sourceProtocolSolicitationEO.getProtocolSolicitationCarPoolCollection().forEach(e -> createProtocolSolicitationCarPool(
				newProtocolSolicitationEO,
				e.getCarPoolType(),
				new BCcCarBrandKey(e.getCarBrand(), e.getCarBrandName(), e.isOtherCarBrands()),
				e.getCarSegment(),
				e.getCarCount()));
		newProtocolSolicitationTransactionEO.setCarPoolCommitted(true);

		/* Copy car model data */

		Map<Triple<BCcCarModelEO, BCcProtocolBaseConditionCarModelEO, Boolean>, BCcProtocolSolicitationCarModelEO> sourceProtocolSolicitationCarModelMap = sourceProtocolSolicitationEO.getProtocolSolicitationCarModelCollection().stream()
				.collect(Collectors.toMap(e -> Triple.of(e.getCarModel(), e.getProtocolBaseConditionCarModel(), e.isOtherCarModels()), e -> e));

		updateProtocolSolicitationCarModels(aProtocolSolicitationStrategy, newProtocolSolicitationEO, aProtocolSolicitationCarModelEO -> {

			Triple<BCcCarModelEO, BCcProtocolBaseConditionCarModelEO, Boolean> key = Triple.of(
					aProtocolSolicitationCarModelEO.getCarModel(),
					aProtocolSolicitationCarModelEO.getProtocolBaseConditionCarModel(),
					aProtocolSolicitationCarModelEO.isOtherCarModels());

			BCcProtocolSolicitationCarModelEO sourceProtocolSolicitationCarModelEO = sourceProtocolSolicitationCarModelMap.get(key);
			if (sourceProtocolSolicitationCarModelEO != null) {
				aProtocolSolicitationCarModelEO.setRequestedCarCount(sourceProtocolSolicitationCarModelEO.getRequestedCarCount());
				aProtocolSolicitationCarModelEO.setRequestedDiscount(sourceProtocolSolicitationCarModelEO.getRequestedDiscount());
				aProtocolSolicitationCarModelEO.setCarModelComment(sourceProtocolSolicitationCarModelEO.getCarModelComment());
			}
			else {
				aProtocolSolicitationCarModelEO.setRequestedCarCount(null);
				aProtocolSolicitationCarModelEO.setRequestedDiscount(null);
				aProtocolSolicitationCarModelEO.setCarModelComment(null);
			}
		});
		newProtocolSolicitationTransactionEO.setCarModelDataCommitted(true);

		return newProtocolSolicitationEO;
	}

	private void createAndApproveOtherMandantProtocolSolicitation(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			BCcDataId aProtocolSolicitationId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);
		BCcProtocolSolicitationEO originalProtocolSolicitationEO = protocolDAO.getProtocolSolicitation(
				aProtocolSolicitationId,
				LockMode.NONE);

		if (originalProtocolSolicitationEO.isManualSolicitation()) {
			throw new IllegalStateException(
					"The protocol solicitation for [" + originalProtocolSolicitationEO.getProtocolSolicitationId()
							+ " was not aututomatic! It is not possible to use it as source for multimandant solicitation!]");
		}

		BCiProtocolSolicitationStrategy protocolSolicitationStrategy = resolveProtocolSolicitationStrategy(
				marketMandantEO,
				originalProtocolSolicitationEO.getDealer());
		BCiProtocolSolicitationStrategy originalProtocolSolicitationStrategy = resolveProtocolSolicitationStrategy(
				originalProtocolSolicitationEO.getMarketMandant(),
				originalProtocolSolicitationEO.getDealer());

		if (!BCsObjectUtils.objectsEqual(originalProtocolSolicitationStrategy, protocolSolicitationStrategy)) {
			throw new IllegalStateException("Incompatible strategies!");
		}

		BCiProtocolSolicitationBaseData protocolSolicitationBaseData = protocolSolicitationStrategy.resolveProtocolSolicitationBaseDataForMultiMandantProtocol(
				marketMandantEO,
				originalProtocolSolicitationEO);
		if (protocolSolicitationBaseData == null) {
			return;
		}

		BCcProtocolSolicitationEO protocolSolicitationEO = createOtherMandantProtocolSolicitation(
				aSessionUser,
				protocolSolicitationBaseData,
				originalProtocolSolicitationEO);
		Pair<BCcDataId, Boolean> submitProtocolSolicitationResult = submitDefaultProtocolSolicitation(
				aSessionUser,
				protocolSolicitationStrategy,
				protocolSolicitationEO);
		if (!Boolean.TRUE.equals(submitProtocolSolicitationResult.getValue())) {
			throw new IllegalStateException(
					"The multibrand protocol solicitation for cannot be approved!]");
		}
		approveProtocolSolicitation(aSessionUser, submitProtocolSolicitationResult.getKey());
	}

	private BCcProtocolSolicitationEO createOtherMandantProtocolSolicitation(
			BCiSessionUser aSessionUser,
			BCiProtocolSolicitationBaseData aProtocolSolicitationBaseData,
			BCcProtocolSolicitationEO aOriginalProtocolSolicitationEO) {

		BCcProtocolSolicitationEO newProtocolSolicitationEO = createProtocolSolicitation(
				aSessionUser,
				aProtocolSolicitationBaseData,
				aOriginalProtocolSolicitationEO.getCustomer(),
				null,
				aOriginalProtocolSolicitationEO);
		newProtocolSolicitationEO.setCarPoolType(aOriginalProtocolSolicitationEO.getCarPoolType());
		BCcProtocolSolicitationTransactionEO newProtocolSolicitationTransactionEO = newProtocolSolicitationEO.getProtocolSolicitationTransaction();
		newProtocolSolicitationTransactionEO.setOriginalProtocolSolicitation(null);

		aOriginalProtocolSolicitationEO.getProtocolSolicitationCarPoolCollection().forEach(e -> createProtocolSolicitationCarPool(
				newProtocolSolicitationEO,
				e.getCarPoolType(),
				new BCcCarBrandKey(e.getCarBrand(), e.getCarBrandName(), e.isOtherCarBrands()),
				e.getCarSegment(),
				e.getCarCount()));
		newProtocolSolicitationTransactionEO.setCarPoolCommitted(true);
		newProtocolSolicitationTransactionEO.setCarPoolCommitted(true);

		return newProtocolSolicitationEO;
	}

	private void validatePromoCodes(BCcProtocolSolicitationEO aProtocolSolicitationEO, List<BCcDataId> aPromoCodeIdList) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		List<BCcProtocolEO> protocolList = protocolDAO.getProtocolList(
				null,
				aProtocolSolicitationEO.getMarketMandantId(),
				null,
				aProtocolSolicitationEO.getProtocolSolicitationTransaction().getCustomer().getCustomerId(),
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				BCcDateRange.of(null, aProtocolSolicitationEO.getReferenceDate()),
				BCcDateRange.of(aProtocolSolicitationEO.getReferenceDate(), null),
				null,
				null,
				BCnProtocolLevel.LOCAL,
				BCnProtocolSalesType.INDIRECT,
				null,
				null,
				null,
				aPromoCodeIdList,
				null,
				null,
				null,
				aProtocolSolicitationEO.getProtocol() != null ? List.of(aProtocolSolicitationEO.getProtocol().getProtocolId()) : null,
				null,
				BCnProtocolState.getOpenStates());

		if (protocolList.isEmpty()) {
			return;
		}

		String promoCodes = protocolList.stream().flatMap(e -> e.getProtocolPromoCodeCollection().stream())
				.map(BCcProtocolPromoCodeEO::getPromoCode).filter(e -> aPromoCodeIdList.contains(e.getPromoCodeId())).map(BCcPromoCodeEO::getPromoCode).collect(
						Collectors.joining(","));
		String protocols = protocolList.stream().map(BCcProtocolEO::getProtocolCode).collect(Collectors.joining(","));

		throw localizableException(BCsLocalizator.getText(
				BCrgPSAFSBundle.SOLICITATION_FACADE_PROTOCOLFORGIVENPROMOCODEALREADYEXISTS,
				promoCodes,
				protocols), BCnMessageType.WARNING);

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.SUBMIT_PROTOCOL_SOLICITATION, paramName = PROTOCOL_SOLICITATION_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolSolicitationEO.class, idParamName = PROTOCOL_SOLICITATION_ID_PARAM_NAME)
	public BCcDataId submitProtocolSolicitation(
			BCcDataId aProtocolSolicitationId,
			BCcDataId aTransactionId,
			BCiProtocolSolicitationCommentDataITO aProtocolSolicitationCommentDataITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		validateTransaction(sessionUser, aProtocolSolicitationId, aTransactionId, true);
		BCcProtocolSolicitationEO protocolSolicitationEO = protocolDAO.getProtocolSolicitation(
				aProtocolSolicitationId,
				LockMode.PESSIMISTIC_WRITE);
		BCcProtocolSolicitationTransactionEO protocolSolicitationTransactionEO = protocolSolicitationEO.getProtocolSolicitationTransaction();

		if (!protocolSolicitationTransactionEO.isCarPoolCommitted()) {
			throw new IllegalArgumentException("Car pools is not commited!");
		}

		updateProtocolSolicitationCommentData(protocolSolicitationEO, aProtocolSolicitationCommentDataITO);

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);
		BCiProtocolSolicitationStrategy protocolSolicitationStrategy = resolveProtocolSolicitationStrategy(protocolSolicitationTransactionEO);

		String validationMessage = protocolSolicitationStrategy.validateProtocolSolicitationSubmit(protocolSolicitationEO);
		if (validationMessage != null) {
			throw localizableException(validationMessage, BCnMessageType.WARNING);
		}
		protocolSolicitationEO.setManualSolicitation(true);
		BCcProtocolRequestSolicitationEO protocolRequestSolicitationEO = submitProtocolSolicitation(
				sessionUser,
				modificationContext,
				protocolSolicitationStrategy,
				protocolSolicitationTransactionEO,
				protocolSolicitationEO);
		return protocolRequestSolicitationEO.getProtocolRequestId();
	}

	private BCcProtocolRequestSolicitationEO submitProtocolSolicitation(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			BCiProtocolSolicitationStrategy aProtocolSolicitationStrategy,
			BCcProtocolSolicitationTransactionEO aProtocolSolicitationTransactionEO,
			BCcProtocolSolicitationEO aProtocolSolicitationEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcTransactionEO transactionEO = aProtocolSolicitationTransactionEO.getTransaction();
		BCcProtocolEO protocolEO = aProtocolSolicitationEO.getProtocol();
		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolSolicitationEO.getProtocolBaseCondition();

		validateProtocolSolicitationContextConsistency(aProtocolSolicitationEO);

		BCcCustomerEO customerEO = aProtocolSolicitationTransactionEO.getCustomer();
		BCcSalesAreaEO salesAreaEO = protocolSolicitationResolver.resolveSalesArea(
				customerEO,
				aProtocolSolicitationEO.getMarketMandant(),
				aProtocolSolicitationEO.getDealer()
		);
		if (salesAreaEO == null) {
			throw new IllegalStateException("Sales area can not be null!");
		}
		protocolSolicitationResolver.appendProtocolSolicitationSalesAreaToCustomer(
				customerEO,
				salesAreaEO);

		BCnProtocolFinancingType protocolFinancingType;
		if (protocolEO == null) {

			List<BCcDataId> promoCodeIdList = aProtocolSolicitationStrategy.resolveNewProtocolPromoCodeIdList(aProtocolSolicitationEO);
			if (promoCodeIdList == null) {
				throw new IllegalArgumentException("Promo codes can not be empty!");
			}

			validatePromoCodes(aProtocolSolicitationEO, promoCodeIdList);

			List<BCcProtocolEO> refusedProtocolList = protocolDAO.getProtocolList(
					null,
					aProtocolSolicitationEO.getMarketMandantId(),
					Collections.singletonList(BCnDataOriginType.APPLICATION),
					customerEO.getCustomerId(),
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
					false,
					null,
					promoCodeIdList,
					List.of(protocolBaseConditionEO.getProtocolType().getProtocolTypeId()),
					null,
					null,
					null,
					null,
					BCnProtocolState.REFUSED);

			if (!refusedProtocolList.isEmpty()) {
				protocolEO = refusedProtocolList.get(0);
			}

			Date referenceDate = aProtocolSolicitationEO.getReferenceDate();
			Date preferredProtocolValidUntil = aProtocolSolicitationStrategy.resolvePreferredNewProtocolValidUntil(aProtocolSolicitationEO);

			Date newProtocolValidUntil = protocolTOResolver.resolveDefaultProtocolValidUntil(
					customerEO,
					protocolEO,
					protocolBaseConditionEO,
					promoCodeIdList,
					referenceDate,
					preferredProtocolValidUntil,
					protocolEO != null);
			protocolTOResolver.validateProtocolDatesAndPromoCodes(
					customerEO,
					aProtocolSolicitationEO.getMarketMandant(),
					protocolBaseConditionEO,
					protocolEO,
					referenceDate,
					newProtocolValidUntil,
					promoCodeIdList,
					BCnPermissionLevel.ENABLED,
					BCnPermissionLevel.ENABLED,
					BCnPermissionLevel.ENABLED,
					BCnPermissionLevel.ENABLED,
					null,
					true,
					true);

			if (protocolEO != null) {
				protocolSolicitationResolver.resetRefusedProtocolForNewSolicitation(
						aSessionUser,
						aModificationContext,
						protocolEO,
						aProtocolSolicitationEO.getDealer(),
						protocolBaseConditionEO,
						promoCodeIdList,
						referenceDate,
						newProtocolValidUntil);

				protocolFinancingType = protocolCoreService.resolveProtocolFinancingType(protocolEO.getProtocolId());
			}
			else {
				protocolFinancingType = protocolCoreService.resolveProtocolFinancingType(
						customerEO.getCustomerId(),
						protocolBaseConditionEO.getProtocolBaseConditionId(),
						aProtocolSolicitationEO.getReferenceDate());

				protocolEO = protocolSolicitationResolver.createProtocolForSolicitation(
						aSessionUser,
						aModificationContext,
						customerEO,
						aProtocolSolicitationEO.getMarketMandant(),
						aProtocolSolicitationEO.getDealer(),
						protocolBaseConditionEO,
						promoCodeIdList,
						salesAreaEO,
						protocolFinancingType,
						referenceDate,
						newProtocolValidUntil);
			}

		}
		else {
			protocolEO.setChangeTimestamp(aProtocolSolicitationTransactionEO.getChangeTimestamp());
			protocolSolicitationResolver.updateProtocolDealerAccess(aModificationContext, protocolEO, aProtocolSolicitationEO.getDealer(), false);

			protocolFinancingType = protocolCoreService.resolveProtocolFinancingType(protocolEO.getProtocolId());
		}

		protocolCoreService.updateProtocolDealerAccesses(aModificationContext, protocolEO.getProtocolId());

		BCcMonthYear monthYear = BCsDateTimeUtils.createMonthYearOfDate(
				aProtocolSolicitationEO.getReferenceDate(),
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		String protocolRequestCode = getBusinessCodeGeneratorProvider().generateProtocolRequestCode(
				aProtocolSolicitationEO.getMarketMandant().getMarketMandantId(),
				monthYear.getYear(),
				monthYear.getMonth());

		BCcDataId ownerUserId = protocolCoreService.resolveProtocolOwner(protocolEO.getProtocolId());

		BCcProtocolRequestSolicitationEO protocolRequestSolicitationEO = new BCcProtocolRequestSolicitationEO();
		protocolRequestSolicitationEO.setProtocol(protocolEO);
		protocolRequestSolicitationEO.setProtocolSolicitation(aProtocolSolicitationEO);
		protocolRequestSolicitationEO.setProtocolRequestCode(protocolRequestCode);
		protocolRequestSolicitationEO.setProtocolRequestType(BCnProtocolRequestType.SOLICITATION);
		protocolRequestSolicitationEO.setDealer(aProtocolSolicitationEO.getDealer());
		protocolRequestSolicitationEO.setValidSince(aProtocolSolicitationEO.getReferenceDate());
		protocolRequestSolicitationEO.setValidUntil(protocolEO.getValidUntil());
		protocolRequestSolicitationEO.setProtocolRequestState(BCnProtocolRequestState.INITIALIZATION);
		protocolRequestSolicitationEO.setProtocolRequestStateChangedBy(aModificationContext.getModificationUser());
		protocolRequestSolicitationEO.setProtocolRequestStateChangedAt(aModificationContext.getModificationDate());
		protocolRequestSolicitationEO.setComment(aProtocolSolicitationEO.getComment());
		protocolRequestSolicitationEO.setProtocolBaseCondition(protocolBaseConditionEO);
		protocolRequestSolicitationEO.setCurrentProfitabilityStudy(null);
		protocolRequestSolicitationEO.setResponsibleUserGroup(
				ownerUserId != null ? BCnProtocolRequestResponsibleUserGroup.OWNER : BCnProtocolRequestResponsibleUserGroup.MANAGER);
		protocolRequestSolicitationEO.setOriginalValidSince(aProtocolSolicitationEO.getReferenceDate());
		protocolRequestSolicitationEO.setCreatedBy(aModificationContext.getModificationUser());
		protocolRequestSolicitationEO.setCreatedAt(aModificationContext.getModificationDate());
		protocolRequestSolicitationEO.setChangedBy(aModificationContext.getModificationUser());
		protocolRequestSolicitationEO.setChangedAt(aModificationContext.getModificationDate());

		/* HPTASK simon.kohout 13.03.2023 15:05 mandatory fields? */
		BCcCurrencyEO currencyEO = protocolEO.getMarket().getCurrency();
		String countryCode = protocolEO.getMarket().getMarketCountryCollection().stream().map(e -> e.getCountry().getIso2Code()).findFirst().orElse(
				null);

		String promoCode = aProtocolSolicitationEO.getPromoCode() != null ? aProtocolSolicitationEO.getPromoCode().getPromoCode() : "";

		protocolRequestSolicitationEO.setCountryIso2Code(countryCode);
		protocolRequestSolicitationEO.setCurrencyName(currencyEO.getCurrencyName());
		protocolRequestSolicitationEO.setPsaBrandCode(protocolEO.getMarketMandant().getExternalMandantCode());
		protocolRequestSolicitationEO.setFinancingModeName(null);
		protocolRequestSolicitationEO.setStellantisFinancing(true);
		protocolRequestSolicitationEO.setSolicitationProtocolFinancingType(protocolFinancingType);
		protocolRequestSolicitationEO.setPromoCode(promoCode);

		Integer effectiveCarPoolCount = protocolCoreService.resolveProtocolSolicitationEffectiveCarPoolTotalCount(aProtocolSolicitationEO.getProtocolSolicitationId());

		protocolRequestSolicitationEO.setOriginalCarPoolTotalCount(effectiveCarPoolCount);
		protocolRequestSolicitationEO.setCarPoolTotalCount(effectiveCarPoolCount);

		BCcProtocolSolicitationCarModelEO protocolSolicitationOtherCarModelEO = protocolDAO.findProtocolSolicitationOtherCarModels(
				aProtocolSolicitationEO.getProtocolSolicitationId());
		if (protocolSolicitationOtherCarModelEO != null) {
			protocolRequestSolicitationEO.setOriginalOtherCarModelsCount(protocolSolicitationOtherCarModelEO.getRequestedCarCount());
			protocolRequestSolicitationEO.setOtherCarModelsCount(protocolSolicitationOtherCarModelEO.getRequestedCarCount());
		}
		else {
			protocolRequestSolicitationEO.setOriginalOtherCarModelsCount(null);
			protocolRequestSolicitationEO.setOtherCarModelsCount(null);
		}

		protocolDAO.insertProtocolRequestSolicitation(protocolRequestSolicitationEO);

		protocolCoreService.generateProtocolRequestStateHistory(aModificationContext, protocolRequestSolicitationEO.getProtocolRequestId());

		BCnDiscountType defaultDiscountType = protocolBaseConditionEO.getDefaultDiscountType();
		Stream<BCiProtocolCoreService.BCiProtocolRequestCarModelCreationData> creationDataStream = aProtocolSolicitationEO.getProtocolSolicitationCarModelCollection().stream()
				.filter(e -> !e.isOtherCarModels())
				.map(aProtocolSolicitationCarModelEO -> {

					BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = aProtocolSolicitationCarModelEO.getProtocolBaseConditionCarModel();
					return new BCcProtocolRequestCarModelCreationData(
							protocolBaseConditionCarModelEO.getCarModel().getCarModelId(),
							aProtocolSolicitationCarModelEO.getRequestedCarCount(),
							aProtocolSolicitationCarModelEO.getRequestedDiscount(),
							defaultDiscountType,
							protocolBaseConditionCarModelEO.getDefaultDealerRestMargin(),
							protocolBaseConditionCarModelEO.getDefaultDealerRestMarginAmount(),
							aProtocolSolicitationCarModelEO.getRequestedCarCount(),
							aProtocolSolicitationCarModelEO.getRequestedDiscount(),
							defaultDiscountType,
							aProtocolSolicitationCarModelEO.getCarModelComment(),
							null,
							null);
				});

		protocolCoreService.createProtocolRequestCarModels(
				protocolRequestSolicitationEO.getProtocolRequestId(),
				creationDataStream);
		createAdditionalProtocolRequestData(aSessionUser, protocolRequestSolicitationEO);

		BCcProtocolSolicitationEO originalProtocolSolicitationEO = aProtocolSolicitationTransactionEO.getOriginalProtocolSolicitation();
		if (originalProtocolSolicitationEO != null) {
			BCcProtocolRequestSolicitationEO originalProtocolRequestSolicitationEO = originalProtocolSolicitationEO.getProtocolRequestSolicitation();
			if (BCnProtocolRequestState.INITIALIZATION.equals(originalProtocolRequestSolicitationEO.getProtocolRequestState())) {
				protocolDAO.deleteProtocolRequest(originalProtocolRequestSolicitationEO);
			}
			else {
				originalProtocolSolicitationEO.setExcludedFromAnalysis(true);
			}
		}

		aProtocolSolicitationEO.setProtocolSolicitationTransaction(null);
		systemDAO.deleteTransaction(transactionEO);

		getExternalSystemNotifier().notifyExternalSystem(
				BCnExternalSystemNotificationType.PROTOCOL_REQUEST_STATE_UPDATE,
				protocolRequestSolicitationEO.getProtocolRequestId());

		if (aProtocolSolicitationEO.getScoringGroup() != null && customerEO.getScoringReferenceProtocolRequestSolicitation() == null) {
			protocolCoreService.updateProtocolRequestScoring(protocolRequestSolicitationEO.getProtocolRequestId());
			customerEO.setScoringReferenceProtocolRequestSolicitation(protocolRequestSolicitationEO);
		}

		return protocolRequestSolicitationEO;
	}

	private void createAdditionalProtocolRequestData(
			BCiSessionUser aSessionUser,
			BCcProtocolRequestSolicitationEO aProtocolRequestSolicitationEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		/* HPTASK simon.kohout 21.03.2023 10:19 temp solution - confirmation needed */

		BCcDealerEO dealerEO = aProtocolRequestSolicitationEO.getDealer();
		if (dealerEO != null) {
			BCcDealerPersonEO dealerPersonEO = dealerDAO.findDealerPerson(dealerEO.getDealerId(), aSessionUser.getUserId());
			if (dealerPersonEO != null) {
				BCcProtocolRequestDealerPersonEO protocolRequestDealerPersonEO = new BCcProtocolRequestDealerPersonEO();
				protocolRequestDealerPersonEO.setProtocolRequest(aProtocolRequestSolicitationEO);
				protocolRequestDealerPersonEO.setDealerPersonIdent(aSessionUser.getUserIdent());
				protocolRequestDealerPersonEO.setFirstName(dealerPersonEO.getFirstName());
				protocolRequestDealerPersonEO.setLastName(dealerPersonEO.getLastName());
				protocolRequestDealerPersonEO.setPhone(dealerPersonEO.getPhone());
				protocolRequestDealerPersonEO.setEmail(dealerPersonEO.getEmail());

				protocolDAO.insertProtocolRequestDealerPerson(protocolRequestDealerPersonEO);
			}
		}

		BCcProtocolEO protocolEO = aProtocolRequestSolicitationEO.getProtocol();
		BCcCustomerEO customerEO = protocolEO.getCustomer();

		BCcCustomerPersonEO customerPersonEO = customerEO.getMainCustomerPerson();
		if (customerPersonEO != null) {
			BCcSalutationEO salutationEO = customerPersonEO.getSalutation();

			BCcProtocolRequestContactPersonEO protocolRequestContactPersonEO = new BCcProtocolRequestContactPersonEO();
			protocolRequestContactPersonEO.setProtocolRequest(aProtocolRequestSolicitationEO);
			protocolRequestContactPersonEO.setSalutation(salutationEO != null ? salutationEO.getSalutationName() : null);
			protocolRequestContactPersonEO.setFirstName(customerPersonEO.getFirstName());
			protocolRequestContactPersonEO.setLastName(customerPersonEO.getLastName());
			protocolRequestContactPersonEO.setJobName(customerPersonEO.getJobName());
			protocolRequestContactPersonEO.setPhone(customerPersonEO.getBusinessPhone());
			protocolRequestContactPersonEO.setMobile(customerPersonEO.getMobile());
			protocolRequestContactPersonEO.setEmail(customerPersonEO.getEmail());
			protocolRequestContactPersonEO.setSortOrder(1);

			protocolDAO.insertProtocolRequestContactPerson(protocolRequestContactPersonEO);
		}

		BCcProtocolSolicitationEO protocolSolicitationEO = aProtocolRequestSolicitationEO.getProtocolSolicitation();
		protocolSolicitationEO.getProtocolSolicitationScoringKpiValueCollection().forEach(e -> {
			BCcProtocolRequestSolicitationScoringKpiValueEO protocolRequestSolicitationScoringKpiValueEO = new BCcProtocolRequestSolicitationScoringKpiValueEO();
			protocolRequestSolicitationScoringKpiValueEO.setProtocolRequestSolicitation(aProtocolRequestSolicitationEO);
			protocolRequestSolicitationScoringKpiValueEO.setScoringKpiValue(e.getScoringKpiValue());
			protocolRequestSolicitationScoringKpiValueEO.setVolume(e.getVolume());

			protocolDAO.insertProtocolRequestSolicitationScoringKpiValue(protocolRequestSolicitationScoringKpiValueEO);
		});

	}

	private void updateProtocolSolicitationCommentData(
			BCcProtocolSolicitationEO aProtocolSolicitationEO,
			BCiProtocolSolicitationCommentDataITO aProtocolSolicitationCommentDataITO) {

		aProtocolSolicitationEO.setComment(aProtocolSolicitationCommentDataITO.getComment());
		Map<BCcDataId, BCcProtocolSolicitationDocumentEO> protocolSolicitationDocumentMap = aProtocolSolicitationEO.getProtocolSolicitationDocumentCollection().stream()
				.collect(Collectors.toMap(e -> e.getDocument().getDocumentId(), e -> e));

		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		for (BCcDataId documentId : aProtocolSolicitationCommentDataITO.getDocumentIdList()) {
			BCcProtocolSolicitationDocumentEO protocolSolicitationDocumentEO = protocolSolicitationDocumentMap.remove(documentId);
			if (protocolSolicitationDocumentEO == null) {
				BCcDocumentEO documentEO = resourceDAO.getDocument(documentId);

				protocolSolicitationDocumentEO = new BCcProtocolSolicitationDocumentEO();
				protocolSolicitationDocumentEO.setProtocolSolicitation(aProtocolSolicitationEO);
				protocolSolicitationDocumentEO.setDocument(documentEO);

				protocolDAO.insertProtocolSolicitationDocument(protocolSolicitationDocumentEO);
			}
		}

		protocolSolicitationDocumentMap.values().forEach(protocolDAO::deleteProtocolSolicitationDocument);

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_SOLICITATION, paramName = PROTOCOL_SOLICITATION_ID_PARAM_NAME)
	public void rollbackProtocolSolicitationTransaction(BCcDataId aProtocolSolicitationId, BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCcTransactionEO transactionEO = validateTransaction(sessionUser, aProtocolSolicitationId, aTransactionId, true);

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		systemDAO.deleteTransaction(transactionEO);

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_SOLICITATION, paramName = PROTOCOL_SOLICITATION_ID_PARAM_NAME)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableProtocolTypeList(BCcDataId aProtocolSolicitationId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolSolicitationEO protocolSolicitationEO = protocolDAO.getProtocolSolicitation(aProtocolSolicitationId, LockMode.NONE);

		List<BCcProtocolTypeEO> protocolTypeList = protocolDAO.getProtocolTypeList(
				protocolSolicitationEO.getMarketMandantId(),
				null,
				BCnProtocolLevel.LOCAL,
				BCnProtocolSalesType.INDIRECT,
				BCnProtocolCarModelSetType.STANDARD,
				true,
				protocolSolicitationEO.getReferenceDate(),
				BCnProtocolBaseConditionState.getReleasedStateSet());

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = protocolTypeList.stream()
				.map(e -> protocolSolicitationTOHelper.createLibraryItemOTO(e))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_SOLICITATION, paramName = PROTOCOL_SOLICITATION_ID_PARAM_NAME)
	public List<BCiScoringGroupKeyValueOTO> getAvailableScoringGroupList(BCcDataId aProtocolSolicitationId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolSolicitationEO protocolSolicitationEO = protocolDAO.getProtocolSolicitation(aProtocolSolicitationId, LockMode.NONE);
		List<BCcScoringGroupEO> scoringGroupList = protocolDAO.getScoringGroupList(
				null,
				null,
				List.of(protocolSolicitationEO.getMarketMandantId()),
				null,
				BCcDateRange.of(null, protocolSolicitationEO.getReferenceDate()),
				BCcDateRange.of(protocolSolicitationEO.getReferenceDate(), null),
				null,
				BCnScoringGroupState.getReleasedStateSet());

		List<BCiScoringGroupKeyValueOTO> keyValueList = scoringGroupList.stream().map(this::resolveScoringGroupKeyValueOTO).collect(Collectors.toList());
		return keyValueList;
	}

	private BCigdScoringGroupKeyValueOTO resolveScoringGroupKeyValueOTO(BCcScoringGroupEO aScoringGroupEO) {

		if (aScoringGroupEO == null) {
			return null;
		}

		BCnScoringGroupPromoCodeSelectionType promoCodeSelectionType = aScoringGroupEO.getPromoCodeSelectionType();
		BCigdScoringGroupKeyValueOTO scoringGroupKeyValueOTO = protocolSolicitationTOHelper.fillScoringGroupKeyValueOTO(
				new BCcgdScoringGroupKeyValueOTO(),
				aScoringGroupEO,
				BCnScoringGroupPromoCodeSelectionType.MANUAL.equals(promoCodeSelectionType)
						? BCnPermissionLevel.ENABLED
						: BCnPermissionLevel.HIDDEN);
		return scoringGroupKeyValueOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_SOLICITATION, paramName = PROTOCOL_SOLICITATION_ID_PARAM_NAME)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePromoCodeList(
			BCcDataId aProtocolSolicitationId,
			BCcDataId aProtocolTypeId,
			BCcDataId aScoringGroupId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolSolicitationEO protocolSolicitationEO = protocolDAO.getProtocolSolicitation(aProtocolSolicitationId, LockMode.NONE);
		BCcProtocolSolicitationTransactionEO protocolSolicitationTransactionEO = protocolSolicitationEO.getProtocolSolicitationTransaction();

		Date referenceDate = protocolSolicitationEO.getReferenceDate();

		Map<BCcProtocolTypeEO, Set<BCcPromoCodeEO>> promoCodeMap;
		if (aProtocolTypeId != null) {
			if (aScoringGroupId != null) {
				throw new IllegalArgumentException("Both protocol type/scoring group cannot be selected at the same time!");
			}
			BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
					aProtocolTypeId,
					referenceDate);
			if (protocolBaseConditionEO == null) {
				return Collections.emptyList();
			}
			else {
				Set<BCcPromoCodeEO> promoCodeSet = protocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream().map(
						BCcProtocolBaseConditionPromoCodeEO::getPromoCode).collect(Collectors.toSet());
				promoCodeMap = new HashMap<>();
				promoCodeMap.put(protocolBaseConditionEO.getProtocolType(), promoCodeSet);
			}
		}
		else if (aScoringGroupId != null) {
			List<BCcProtocolBaseConditionEO> protocolBaseConditionList = protocolDAO.getProtocolBaseConditionList(
					null,
					null,
					null,
					null,
					BCcDateRange.of(null, referenceDate),
					BCcDateRange.of(referenceDate, null),
					null,
					null,
					null,
					null,
					aScoringGroupId,
					null,
					null,
					null);
			if (protocolBaseConditionList.isEmpty()) {
				return Collections.emptyList();
			}

			promoCodeMap = protocolBaseConditionList.stream().flatMap(e -> e.getProtocolBaseConditionPromoCodeCollection().stream())
					.collect(Collectors.groupingBy(
							e -> e.getProtocolBaseCondition().getProtocolType(),
							Collectors.mapping(BCcProtocolBaseConditionPromoCodeEO::getPromoCode, Collectors.toSet())));
		}
		else {
			return Collections.emptyList();
		}

		List<BCcDataId> promoCodeIdList = new ArrayList<>();
		List<BCcPromoCodeEO> promoCodeList = new ArrayList<>();
		promoCodeMap.values().stream().flatMap(Collection::stream).distinct().forEach(
				e -> {
					promoCodeIdList.add(e.getPromoCodeId());
					promoCodeList.add(e);
				});

		List<BCcProtocolEO> protocolList = protocolTOResolver.resolveOverlappedProtocolList(
				protocolSolicitationTransactionEO.getCustomer(),
				protocolSolicitationEO.getMarketMandant(),
				null,
				referenceDate,
				normalizeValidUntil(referenceDate),
				promoCodeIdList);
		Set<BCcPromoCodeEO> excludedPromoCodes = protocolList.stream()
				.flatMap(e -> e.getProtocolPromoCodeCollection().stream())
				.filter(e -> {
					BCcProtocolBaseConditionEO protocolBaseConditionEO = e.getProtocol().getProtocolBaseCondition();
					Set<BCcPromoCodeEO> promoCodeSet = promoCodeMap.get(protocolBaseConditionEO.getProtocolType());
					if (promoCodeSet == null) {
						return true;
					}
					BCcPromoCodeEO promoCodeEO = e.getPromoCode();
					return !promoCodeSet.contains(promoCodeEO);
				})
				.map(BCcProtocolPromoCodeEO::getPromoCode)
				.collect(Collectors.toSet());

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = promoCodeList.stream()
				.filter(e -> !excludedPromoCodes.contains(e))
				.sorted(Comparator.comparing(BCcPromoCodeEO::getPromoCode))
				.map(e -> protocolSolicitationTOHelper.fillPromoCodeKeyValue(new BCcgdKeyValueOTO<>(), e))
				.collect(Collectors.toList());

		return keyValueList;
	}

	private BCcTransactionEO validateTransaction(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolSolicitationId,
			BCcDataId aTransactionId,
			boolean aWriteMode) {

		if (aProtocolSolicitationId == null || aTransactionId == null) {
			throw new IllegalArgumentException("Missing mandatory attributes!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, aWriteMode ? LockMode.PESSIMISTIC_WRITE : LockMode.NONE);
		validateTransaction(aSessionUser, transactionEO, BCnTransactionContext.PROTOCOL_SOLICITATION, null, aProtocolSolicitationId);

		return transactionEO;
	}

}