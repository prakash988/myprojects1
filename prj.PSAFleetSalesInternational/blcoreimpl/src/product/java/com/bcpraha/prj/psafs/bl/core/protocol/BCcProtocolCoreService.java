package com.bcpraha.prj.psafs.bl.core.protocol;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.Range;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.ImmutableTriple;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.common.util.datamng.exception.BCxDataParserException;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCcMonthYear;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.car.BCiCarModelAttributeCondition;
import com.bcpraha.prj.psafs.bl.common.car.BCiCarModelIdent;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.car.BCxCarModelOverlappingException;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerLeaserType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationKind;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalCancellationReason;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolRequestCarModelOptionData;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolRequestCarModelVersionData;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationCarModelType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionTcoUsageType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionTemplateType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBusinessRuleType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCreationStrategy;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationProcessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationDataConsistencyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationExecutionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestTransformType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationCarPoolType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringKpiType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandantType;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.car.BCcCarModelHelper;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.psafs.bl.core.common.BCiDataModificationContext;
import com.bcpraha.prj.psafs.bl.core.customer.BCcCustomerHelper;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalProviderManager;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemNotifier;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.extsys.carpool.BCiExternalCarPoolProvider;
import com.bcpraha.prj.psafs.bl.core.finance.BCcFinancialApprovalHelper;
import com.bcpraha.prj.psafs.bl.core.finance.BCiFinancialApprovalNotificationService;
import com.bcpraha.prj.psafs.bl.core.protocol.authorization.BCcProtocolAuthorizationHelper;
import com.bcpraha.prj.psafs.bl.core.protocol.authorization.BCiProtocolAuthorizationCarModelRestrictionConflict;
import com.bcpraha.prj.psafs.bl.core.protocol.condition.BCiProtocolBaseConditionBonusValue;
import com.bcpraha.prj.psafs.bl.core.protocol.condition.parser.BCcCarModelCodeKey;
import com.bcpraha.prj.psafs.bl.core.protocol.condition.parser.BCcCarModelNameKey;
import com.bcpraha.prj.psafs.bl.core.protocol.condition.parser.BCcCarModelSetProtocolBaseConditionParser;
import com.bcpraha.prj.psafs.bl.core.protocol.condition.parser.BCiCarModelKey;
import com.bcpraha.prj.psafs.bl.core.protocol.condition.parser.BCiProtocolBaseConditionData;
import com.bcpraha.prj.psafs.bl.core.protocol.condition.parser.BCiProtocolBaseConditionParser;
import com.bcpraha.prj.psafs.bl.core.protocol.solicitation.analaysis.BCcProtocolSolicitationAnalyser;
import com.bcpraha.prj.psafs.bl.core.protocol.solicitation.analaysis.BCiProtocolSolicitationAnalysisKey;
import com.bcpraha.prj.psafs.bl.core.protocol.solicitation.analaysis.BCiProtocolSolicitationAnalysisValue;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.BCcProtocolBusinessRuleValidator;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCsProtocolDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetItemEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarUtilizationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCarPoolProfileEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCarPoolProfileLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerProtocolStatisticsEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRelationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationRestrictionHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCcbEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionPromoCodeHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionTcoEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBenefitEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBenefitHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelOptionTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelVersionTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCustomerSubsidiaryAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassOperationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestBenefitEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestSolicitationScoringKpiValueEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationAnalysisCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationAnalysisDataEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationAnalysisKpiEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupChangeRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupChangeRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolTypeHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringKpiValueEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcBenefitEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcProtocolCoreService}
 * </p>
 * <p>
 * Description: protocol core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/29/2020 5:12 PM
 */
@Service
public class BCcProtocolCoreService extends BCcCommonCoreService implements BCiProtocolCoreService {

	public static final int BIG_DECIMAL_SCALE = 2;

	@Autowired
	private BCiExternalSystemNotifier externalSystemNotifier;

	@Autowired
	private BCcCarModelHelper carModelHelper;

	@Autowired
	private BCcCustomerHelper customerHelper;

	@Autowired
	private BCcProtocolHelper protocolHelper;

	@Autowired
	private BCcProtocolBaseConditionHelper protocolBaseConditionHelper;

	@Autowired
	private BCcProfitabilityStudyHelper profitabilityStudyHelper;

	@Autowired
	private BCcFinancialApprovalHelper financialApprovalHelper;

	@Autowired
	private BCcProtocolBusinessRuleValidator protocolBusinessRuleValidator;

	@Autowired
	private BCcProtocolAuthorizationHelper protocolAuthorizationHelper;

	@Autowired
	private BCcProtocolRequestHelper protocolRequestHelper;

	@Autowired
	private BCiExternalProviderManager providerManager;

	@Autowired
	private BCiFinancialApprovalNotificationService financialApprovalNotificationService;

	@Autowired
	private BCcProtocolSolicitationAnalyser protocolSolicitationAnalyser;

	@Autowired
	private BCiExternalProviderManager externalProviderManager;

	@Override
	public void generatePromoCodeHistory(BCcDataId aPromoCodeId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcPromoCodeEO promoCodeEO = protocolDAO.getPromoCode(aPromoCodeId, LockMode.NONE);
		insertPromoCodeHistory(promoCodeEO);
	}

	private void insertPromoCodeHistory(BCcPromoCodeEO aPromoCodeEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcPromoCodeHistoryEO promoCodeHistoryEO = new BCcPromoCodeHistoryEO();
		promoCodeHistoryEO.setPromoCodeEO(aPromoCodeEO);
		promoCodeHistoryEO.setPromoCodeGroup(aPromoCodeEO.getPromoCodeGroup());
		promoCodeHistoryEO.setPromoCode(aPromoCodeEO.getPromoCode());
		promoCodeHistoryEO.setPromoCodeName(aPromoCodeEO.getPromoCodeName());
		promoCodeHistoryEO.setValidSince(aPromoCodeEO.getValidSince());
		promoCodeHistoryEO.setValidUntil(aPromoCodeEO.getValidUntil());
		promoCodeHistoryEO.setChangedBy(aPromoCodeEO.getChangedBy());
		promoCodeHistoryEO.setChangedAt(aPromoCodeEO.getChangedAt());

		protocolDAO.insertPromoCodeHistory(promoCodeHistoryEO);
	}

	@Override
	public void generateProtocolBaseConditions(BCcDataId aProtocolBaseConditionId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);

		BCcDocumentEO documentEO = protocolBaseConditionEO.getDocument();
		BCcCarModelSetEO carModelSetEO = protocolBaseConditionEO.getCarModelSet();

		if (documentEO != null) {

			BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();
			BCiProtocolBaseConditionData<? extends BCiCarModelKey> parsedData = parseProtocolBaseConditionData(documentEO.getDocumentId());

			Map<String, ? extends Map<? extends BCiCarModelKey, BCiProtocolBaseConditionBonusValue>> conditionMap = parsedData.getConditionMap();

			validateCarModelSet(protocolTypeEO.getMarketMandant().getMarketMandantId(), parsedData);

			String protocolTypeName = protocolTypeEO.getProtocolTypeName();

			Map<? extends BCiCarModelKey, BCiProtocolBaseConditionBonusValue> carModelMap = conditionMap.remove(
					protocolTypeName);

			if (carModelMap == null) {
				String msg = BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_CORE_INVALIDEXCEL, protocolTypeName);
				throw localizableException(
						msg,
						BCnMessageType.ERROR);
			}

			/* Generation of the car model list including the bonus setting */
			updateProtocolBaseConditionCarModels(protocolBaseConditionEO, carModelMap);
			protocolBaseConditionHelper.updateProtocolBaseConditionOptions(protocolBaseConditionEO);
		}
		else if (carModelSetEO != null) {
			validateCarModelSet(carModelSetEO);
			updateProtocolBaseConditionCarModels(protocolBaseConditionEO, carModelSetEO);
			protocolBaseConditionHelper.updateProtocolBaseConditionOptions(protocolBaseConditionEO);
		}

	}

	@Override
	public void copyProtocolBaseConditions(
			BCcDataId aProtocolBaseConditionId, BCcDataId aSourceProtocolBaseConditionsId, boolean aCopyProtocolBaseConditionOptions) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);
		BCcProtocolBaseConditionEO sourceProtocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(
				aSourceProtocolBaseConditionsId,
				LockMode.NONE);

		BCcCarModelSetEO carModelSetEO = protocolBaseConditionEO.getCarModelSet();
		validateCarModelSet(carModelSetEO);

		if (!BCsObjectUtils.objectsEqual(protocolBaseConditionEO.getProtocolType(), sourceProtocolBaseConditionEO.getProtocolType())) {
			throw new IllegalArgumentException("Incompatible base conditions!");
		}

		for (BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO : new ArrayList<>(protocolBaseConditionEO.getProtocolBaseConditionCarModelCollection())) {
			protocolDAO.deleteProtocolBaseConditionCarModel(protocolBaseConditionCarModelEO);
		}

		Map<BCcDataId, BCcProtocolBaseConditionCarModelEO> protocolBaseConditionCarModelMap = sourceProtocolBaseConditionEO.getProtocolBaseConditionCarModelCollection().stream()
				.filter(e -> e.getProtocol() == null)
				.collect(Collectors.toMap(e -> e.getCarModel().getCarModelId(), e -> e));

		int sortOrder = -5;
		for (BCcCarModelSetItemEO carModelSetItemEO : carModelSetEO.getCarModelSetItemCollection()) {
			sortOrder += 5;

			BCcCarModelEO carModelEO = carModelSetItemEO.getCarModel();
			BCcProtocolBaseConditionCarModelEO newProtocolBaseConditionCarModelEO = new BCcProtocolBaseConditionCarModelEO();
			fillProtocolBaseConditionCarModelEO(
					newProtocolBaseConditionCarModelEO,
					protocolBaseConditionEO,
					carModelEO,
					null,
					sortOrder);

			BCcProtocolBaseConditionCarModelEO sourceProtocolBaseConditionCarModelEO = protocolBaseConditionCarModelMap.get(carModelEO.getCarModelId());
			if (sourceProtocolBaseConditionCarModelEO != null) {
				newProtocolBaseConditionCarModelEO.setDefaultCarModelVersionDefined(sourceProtocolBaseConditionCarModelEO.isDefaultCarModelVersionDefined());
				newProtocolBaseConditionCarModelEO.setDefaultCarModelVersion(sourceProtocolBaseConditionCarModelEO.getDefaultCarModelVersion());
				newProtocolBaseConditionCarModelEO.setDefaultDiscount(sourceProtocolBaseConditionCarModelEO.getDefaultDiscount());
				newProtocolBaseConditionCarModelEO.setDefaultDealerRestMargin(sourceProtocolBaseConditionCarModelEO.getDefaultDealerRestMargin());
				newProtocolBaseConditionCarModelEO.setDefaultDealerRestMarginAmount(sourceProtocolBaseConditionCarModelEO.getDefaultDealerRestMarginAmount());
			}

			protocolDAO.insertProtocolBaseConditionCarModel(newProtocolBaseConditionCarModelEO);
		}

		protocolBaseConditionHelper.updateProtocolBaseConditionOptions(protocolBaseConditionEO);
		if (aCopyProtocolBaseConditionOptions) {
			Map<BCcDataId, BCcProtocolBaseConditionOptionEO> protocolBaseConditionOptionMap = sourceProtocolBaseConditionEO.getProtocolBaseConditionOptionCollection().stream().collect(
					Collectors.toMap(e -> e.getExternalCarModelOption().getExternalCarModelOptionId(), e -> e));

			for (BCcProtocolBaseConditionOptionEO protocolBaseConditionOptionEO : protocolBaseConditionEO.getProtocolBaseConditionOptionCollection()) {
				BCcProtocolBaseConditionOptionEO sourceProtocolBaseConditionOptionEO = protocolBaseConditionOptionMap.get(
						protocolBaseConditionOptionEO.getExternalCarModelOption().getExternalCarModelOptionId());

				BigDecimal discount = sourceProtocolBaseConditionOptionEO != null ? sourceProtocolBaseConditionOptionEO.getDiscount() : null;
				BigDecimal discountAmount =
						sourceProtocolBaseConditionOptionEO != null ? sourceProtocolBaseConditionOptionEO.getDiscountAmount() : null;

				protocolBaseConditionOptionEO.setDiscount(discount);
				protocolBaseConditionOptionEO.setDiscountAmount(discountAmount);
			}
		}

	}

	@Override
	public void updateProtocolBaseConditionState(BCiDataModificationContext aModificationContext, BCcDataId aProtocolBaseConditionId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);
		BCnProtocolBaseConditionState state = protocolBaseConditionEO.getState();

		if (!state.isReleased()) {
			return;
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCnProtocolBaseConditionState newState;
		Date validSince = protocolBaseConditionEO.getValidSince();
		Date validUntil = protocolBaseConditionEO.getValidUntil();

		if (currentDate.before(validSince)) {
			newState = BCnProtocolBaseConditionState.RELEASED;
		}
		else if (currentDate.after(validUntil)) {
			newState = BCnProtocolBaseConditionState.EXPIRED;
		}
		else {
			newState = BCnProtocolBaseConditionState.ACTIVE;
		}

		boolean stateChanged = updateValue(
				newState,
				protocolBaseConditionEO.getState(),
				protocolBaseConditionEO::setState,
				false);

		if (stateChanged) {
			BCcUserEO userEO = resolveModificationUser(aModificationContext);

			protocolBaseConditionEO.setChangedBy(userEO);
			protocolBaseConditionEO.setChangedAt(aModificationContext.getModificationDate());
			insertProtocolBaseConditionHistory(protocolBaseConditionEO);
		}

	}

	@Override
	public void generateProtocolBaseConditionHistory(BCcDataId aProtocolBaseConditionId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);

		insertProtocolBaseConditionHistory(protocolBaseConditionEO);
	}

	private void insertProtocolBaseConditionHistory(BCcProtocolBaseConditionEO aProtocolBaseConditionEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolBaseConditionHistoryEO protocolBaseConditionHistoryEO = new BCcProtocolBaseConditionHistoryEO();
		protocolBaseConditionHistoryEO.setProtocolBaseCondition(aProtocolBaseConditionEO);
		protocolBaseConditionHistoryEO.setProtocolType(aProtocolBaseConditionEO.getProtocolType());
		protocolBaseConditionHistoryEO.setCarModelSet(aProtocolBaseConditionEO.getCarModelSet());
		protocolBaseConditionHistoryEO.setDocument(aProtocolBaseConditionEO.getDocument());
		protocolBaseConditionHistoryEO.setProtocolBaseConditionName(aProtocolBaseConditionEO.getProtocolBaseConditionName());
		protocolBaseConditionHistoryEO.setValidSince(aProtocolBaseConditionEO.getValidSince());
		protocolBaseConditionHistoryEO.setValidUntil(aProtocolBaseConditionEO.getValidUntil());
		protocolBaseConditionHistoryEO.setState(aProtocolBaseConditionEO.getState());
		protocolBaseConditionHistoryEO.setDefaultDiscountType(aProtocolBaseConditionEO.getDefaultDiscountType());
		protocolBaseConditionHistoryEO.setChangedBy(aProtocolBaseConditionEO.getChangedBy());
		protocolBaseConditionHistoryEO.setChangedAt(aProtocolBaseConditionEO.getChangedAt());

		protocolDAO.insertProtocolBaseConditionHistory(protocolBaseConditionHistoryEO);

		aProtocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection()
				.forEach(aProtocolBaseConditionPromoCodeEO -> insertProtocolBaseConditionPromoCodeHistory(
						aProtocolBaseConditionPromoCodeEO,
						protocolBaseConditionHistoryEO));

	}

	private void insertProtocolBaseConditionPromoCodeHistory(
			BCcProtocolBaseConditionPromoCodeEO aProtocolBaseConditionPromoCodeEO,
			BCcProtocolBaseConditionHistoryEO aProtocolBaseConditionHistoryEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolBaseConditionPromoCodeHistoryEO protocolBaseConditionPromoCodeHistoryEO = new BCcProtocolBaseConditionPromoCodeHistoryEO();
		protocolBaseConditionPromoCodeHistoryEO.setProtocolBaseConditionHistory(aProtocolBaseConditionHistoryEO);
		protocolBaseConditionPromoCodeHistoryEO.setPromoCode(aProtocolBaseConditionPromoCodeEO.getPromoCode());
		protocolBaseConditionPromoCodeHistoryEO.setDefault(aProtocolBaseConditionPromoCodeEO.isDefault());

		protocolDAO.insertProtocolBaseConditionPromoCodeHistory(protocolBaseConditionPromoCodeHistoryEO);
	}

	private BCiProtocolBaseConditionData<? extends BCiCarModelKey> parseProtocolBaseConditionData(BCcDataId aDocumentId) {

		BCiDaoManager daoManager = getDaoManager();
		BCcDocumentEO documentEO = daoManager.getResourceDAO().getDocument(aDocumentId);

		byte[] binaryData = BCsCommonDaoUtils.decodeResourceBinaryData(documentEO.getResourceData());
		ByteArrayInputStream is = new ByteArrayInputStream(binaryData);

		try {
			Workbook workbook = WorkbookFactory.create(is);

			BCiProtocolBaseConditionParser<? extends BCiCarModelKey> parser = createProtocolBaseConditionParser(workbook);
			BCiProtocolBaseConditionData<? extends BCiCarModelKey> data = parser.parse(workbook);
			return data;
		}
		catch (IOException e) {
			throw new BCxDataParserException("The provided document could not have been opened!");
		}
		finally {
			BCsStreamUtils.closeStream(is);
		}
	}

	private BCiProtocolBaseConditionParser<? extends BCiCarModelKey> createProtocolBaseConditionParser(Workbook aWorkbook) {

		String parserCode = resolveProtocolBaseConditionParserCode(aWorkbook);
		if (StringUtils.equalsIgnoreCase(parserCode, BCnProtocolBaseConditionTemplateType.CAR_MODEL_SET.getTemplateCode())) {
			return new BCcCarModelSetProtocolBaseConditionParser();
		}
		else {
			throw new IllegalArgumentException("Unsupported parser [" + parserCode + "]");
		}

	}

	private String resolveProtocolBaseConditionParserCode(Workbook aWorkbook) {

		String parserCode = Optional.of(aWorkbook.getSheetAt(0))
				.map(sheet -> sheet.getRow(0))
				.map(row -> row.getCell(0))
				.filter(cell -> CellType.STRING.equals(cell.getCellType()))
				.map(Cell::getStringCellValue)
				.map(StringUtils::trim)
				.orElse(null);

		return parserCode;
	}

	private <S extends BCiCarModelKey> void validateCarModelSet(
			BCcDataId aMarketMandantId, BCiProtocolBaseConditionData<S> aParsedData) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		Map<String, Map<S, BCiProtocolBaseConditionBonusValue>> conditionMap = aParsedData.getConditionMap();

		for (Map.Entry<String, Map<S, BCiProtocolBaseConditionBonusValue>> entry : conditionMap.entrySet()) {
			String protocolTypeName = entry.getKey();
			Map<S, BCiProtocolBaseConditionBonusValue> carModelConditionMap = entry.getValue();

			String carModelSetCode = aParsedData.getCarModelSetCode(protocolTypeName);
			if (StringUtils.isEmpty(carModelSetCode)) {
				continue;
			}

			BCcCarModelSetEO carModelSetEO = carModelDAO.findCarModelSet(aMarketMandantId, carModelSetCode);
			if (carModelSetEO == null) {
				String message = BCsLocalizator.getText(
						BCrgPSAFSBundle.PROTOCOL_CORE_CANTFINDCARMODELSET, carModelSetCode);
				throw localizableException(
						message,
						BCnMessageType.WARNING);
			}

			validateCarModelSet(carModelSetEO);

			Set<S> expectedCarModelKeySet = carModelSetEO.getCarModelSetItemCollection().stream()
					.map(BCcCarModelSetItemEO::getCarModel)
					.map(e -> createCarModelKey(e, aParsedData.getCarModelKeyClass()))
					.collect(Collectors.toSet());

			Set<S> carModelKeySet = carModelConditionMap != null ? carModelConditionMap.keySet() : Collections.emptySet();

			for (S carModelKey : carModelKeySet) {
				if (!expectedCarModelKeySet.remove(carModelKey)) {
					String message = BCsLocalizator.getText(
							BCrgPSAFSBundle.PROTOCOL_CORE_INVALIDCARMODEL,
							carModelKey.getCarModelCode(),
							carModelKey.getCarModelName(),
							carModelSetCode);
					throw localizableException(
							message,
							BCnMessageType.WARNING);
				}
			}

			if (!expectedCarModelKeySet.isEmpty()) {
				String carModelInfo = expectedCarModelKeySet.stream().map(e -> e.getCarModelCode() + "/"
						+ e.getCarModelName()).collect(Collectors.joining(","));

				String message = BCsLocalizator.getText(
						BCrgPSAFSBundle.PROTOCOL_CORE_MISSINGCONDITIONSPECIFICATION,
						carModelInfo,
						carModelSetCode);
				throw localizableException(
						message,
						BCnMessageType.WARNING);
			}
		}
	}

	private void validateCarModelSet(BCcCarModelSetEO aCarModelSetEO) {
		if (!aCarModelSetEO.isActive()) {
			String message = BCsLocalizator.getText(
					BCrgPSAFSBundle.PROTOCOL_CORE_INACTIVECARMODELSET, aCarModelSetEO.getCarModelSetId());
			throw localizableException(
					message,
					BCnMessageType.WARNING);
		}
	}

	private <S extends BCiCarModelKey> S createCarModelKey(BCcCarModelEO aCarModelEO, Class<S> aCarModelKeyClass) {

		S carModelKey;
		if (BCcCarModelNameKey.class.equals(aCarModelKeyClass)) {
			carModelKey = aCarModelKeyClass.cast(new BCcCarModelNameKey(aCarModelEO.getCarModelCode(), aCarModelEO.getCarModelName()));
		}
		else if (BCcCarModelCodeKey.class.equals(aCarModelKeyClass)) {
			carModelKey = aCarModelKeyClass.cast(new BCcCarModelCodeKey(aCarModelEO.getCarModelCode(), aCarModelEO.getCarModelName()));
		}
		else {
			throw new IllegalArgumentException("Unsupported car model key class! [" + aCarModelKeyClass + "]");
		}

		return carModelKey;
	}

	/**
	 * Inserts the list of car models for the protocol base conditions
	 *
	 * @param aProtocolBaseConditionEO the protocol base condition EO
	 * @param aCarModelSetEO car model set
	 */
	private void updateProtocolBaseConditionCarModels(
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcCarModelSetEO aCarModelSetEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		Map<BCcDataId, BCcProtocolBaseConditionCarModelEO> protocolBaseConditionCarModelMap = aProtocolBaseConditionEO.getProtocolBaseConditionCarModelCollection().stream()
				.collect(Collectors.toMap(e -> e.getCarModel().getCarModelId(), e -> e));

		int sortOrder = Math.max(
				BCsCommonDaoUtils.resolveMaxSortOrder(aProtocolBaseConditionEO.getProtocolBaseConditionCarModelCollection()),
				5 * aCarModelSetEO.getCarModelSetItemCollection().size()) + 1;
		sortOrder = sortOrder * 10;

		Map<BCcDataId, BCcProtocolBaseConditionCarModelEO> updatedBaseConditionCarModelMap = new HashMap<>();
		for (BCcCarModelSetItemEO carModelSetItemEO : aCarModelSetEO.getCarModelSetItemCollection()) {
			sortOrder++;
			BCcCarModelEO carModelEO = carModelSetItemEO.getCarModel();
			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolBaseConditionCarModelMap.remove(carModelEO.getCarModelId());

			if (protocolBaseConditionCarModelEO != null) {
				protocolBaseConditionCarModelEO.setSortOrder(sortOrder);
			}
			else {
				protocolBaseConditionCarModelEO = fillProtocolBaseConditionCarModelEO(
						new BCcProtocolBaseConditionCarModelEO(),
						aProtocolBaseConditionEO,
						carModelSetItemEO.getCarModel(),
						null,
						sortOrder);
				protocolDAO.insertProtocolBaseConditionCarModel(protocolBaseConditionCarModelEO);
			}

			updatedBaseConditionCarModelMap.put(carModelEO.getCarModelId(), protocolBaseConditionCarModelEO);
		}

		protocolBaseConditionCarModelMap.values().forEach(protocolDAO::deleteProtocolBaseConditionCarModel);
		protocolDAO.flush();

		/* Use sort order from the model set */
		sortOrder = 0;
		for (BCcCarModelSetItemEO carModelSetItemEO : aCarModelSetEO.getCarModelSetItemCollection()) {
			sortOrder = sortOrder + 5;
			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = updatedBaseConditionCarModelMap.get(carModelSetItemEO.getCarModel().getCarModelId());
			protocolBaseConditionCarModelEO.setSortOrder(sortOrder);
		}

	}

	/**
	 * Inserts the list of car models for the protocol base conditions
	 *
	 * @param aProtocolBaseConditionEO the protocol base condition EO
	 * @param aCarModelMap the car model map for the protocol base condition
	 */
	private void updateProtocolBaseConditionCarModels(
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			Map<? extends BCiCarModelKey, BCiProtocolBaseConditionBonusValue> aCarModelMap) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		Map<BCcDataId, BCcCarModelVersionEO> defaultCarModelVersionMap = new HashMap<>();
		for (BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO : new ArrayList<>(aProtocolBaseConditionEO.getProtocolBaseConditionCarModelCollection())) {
			if (protocolBaseConditionCarModelEO.isDefaultCarModelVersionDefined()) {
				defaultCarModelVersionMap.put(
						protocolBaseConditionCarModelEO.getCarModel().getCarModelId(),
						protocolBaseConditionCarModelEO.getDefaultCarModelVersion());
			}
			protocolDAO.deleteProtocolBaseConditionCarModel(protocolBaseConditionCarModelEO);
		}
		protocolDAO.flush();

		BCcProtocolTypeEO protocolTypeEO = aProtocolBaseConditionEO.getProtocolType();
		BCcDataId marketMandantId = protocolTypeEO.getMarketMandantId();
		int sortOrder = -5;

		for (Map.Entry<? extends BCiCarModelKey, BCiProtocolBaseConditionBonusValue> carModelEntry : aCarModelMap.entrySet()) {

			sortOrder += 5;

			BCiCarModelKey carModelKey = carModelEntry.getKey();
			String carModelName = carModelKey.getCarModelName();

			String carModelCode = carModelKey.getCarModelCode();
			BCcCarModelEO carModelEO;
			if (StringUtils.isNotEmpty(carModelCode)) {
				carModelEO = carModelDAO.findCarModelByCode(marketMandantId, carModelCode);
			}
			else {
				carModelEO = carModelDAO.findLastCarModelByName(marketMandantId, carModelName);
			}

			if (carModelEO == null) {
				throw new BCxInvalidDataException("The car model [" + carModelName + " , " + carModelCode + "] has not been found in the DB!");
			}

			BCcProtocolBaseConditionCarModelEO newProtocolBaseConditionCarModelEO = fillProtocolBaseConditionCarModelEO(
					new BCcProtocolBaseConditionCarModelEO(),
					aProtocolBaseConditionEO,
					carModelEO,
					null,
					sortOrder);
			protocolDAO.insertProtocolBaseConditionCarModel(newProtocolBaseConditionCarModelEO);

			BCiProtocolBaseConditionBonusValue bonus = carModelEntry.getValue();

			if (bonus.getDiscount() != null) {
				validateProtocolBaseConditionBonusValue(carModelEO, bonus);
				newProtocolBaseConditionCarModelEO.setDefaultDiscount(bonus.getDiscount());
				newProtocolBaseConditionCarModelEO.setDefaultDealerRestMargin(bonus.getDealerRestMargin());
				newProtocolBaseConditionCarModelEO.setDefaultDealerRestMarginAmount(bonus.getDealerRestMarginAmount());
			}

			/* The default version is not part of the template, so we need to use the original value */
			if (defaultCarModelVersionMap.containsKey(carModelEO.getCarModelId())) {
				BCcCarModelVersionEO carModelVersionEO = defaultCarModelVersionMap.get(carModelEO.getCarModelId());
				newProtocolBaseConditionCarModelEO.setDefaultCarModelVersion(carModelVersionEO);
				newProtocolBaseConditionCarModelEO.setDefaultCarModelVersionDefined(true);
			}

		}
	}

	private void validateProtocolBaseConditionBonusValue(
			BCcCarModelEO aCarModelEO,
			BCiProtocolBaseConditionBonusValue aBonusValue) {

		if ((aBonusValue.getDealerRestMarginAmount() != null
				&& aBonusValue.getDealerRestMarginAmount().compareTo(BigDecimal.ZERO) < 0)
				|| (aBonusValue.getDealerRestMargin() != null
				&& aBonusValue.getDealerRestMargin().compareTo(BigDecimal.ZERO) < 0)) {
			throw new IllegalArgumentException("The dealerRestMargin(Amount) can not be negative!");
		}

		if (aBonusValue.getDealerRestMargin() != null
				&& aBonusValue.getDealerRestMarginAmount() != null) {

			String message = BCsLocalizator.getText(
					BCrgPSAFSBundle.PROTOCOL_CORE_PROTOCOLBASECONDITIONCARMODELBONUS_DUPLICATED,
					aCarModelEO.getCarModelCode(),
					aCarModelEO.getCarModelName());
			throw localizableException(
					message,
					BCnMessageType.ERROR);
		}
	}

	private BCcProtocolBaseConditionCarModelEO fillProtocolBaseConditionCarModelEO(
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcCarModelEO aCarModelEO,
			BCcProtocolEO aProtocolEO,
			int aSortOrder) {

		aProtocolBaseConditionCarModelEO.setProtocolBaseCondition(aProtocolBaseConditionEO);
		aProtocolBaseConditionCarModelEO.setCarModel(aCarModelEO);
		aProtocolBaseConditionCarModelEO.setProtocol(aProtocolEO);
		aProtocolBaseConditionCarModelEO.setSortOrder(aSortOrder);
		aProtocolBaseConditionCarModelEO.setActive(true);

		return aProtocolBaseConditionCarModelEO;
	}

	@Override
	public void updateProtocolBaseConditionCarModels(
			BCcDataId aMarketMandantId,
			BCcDataId aCarModelSetId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcCarModelSetEO carModelSetEO = carModelDAO.getCarModelSet(aCarModelSetId, LockMode.NONE);

		List<BCcProtocolBaseConditionEO> protocolBaseConditionList = protocolDAO.getProtocolBaseConditionList(
				null,
				null,
				null,
				null,
				null,
				null,
				aCarModelSetId,
				null,
				null,
				null,
				null,
				null,
				null,
				null);

		for (BCcProtocolBaseConditionEO protocolBaseConditionEO : protocolBaseConditionList) {

			List<BCcProtocolBaseConditionCarModelEO> protocolBaseConditionCarModelCollection = protocolBaseConditionEO.getProtocolBaseConditionCarModelCollection();
			Collection<BCcCarModelSetItemEO> carModelSetItemCollection = carModelSetEO.getCarModelSetItemCollection();

			int sortOrder = BCsCommonDaoUtils.resolveMaxSortOrder(protocolBaseConditionCarModelCollection) + carModelSetItemCollection.size();

			Map<BCcDataId, BCcProtocolBaseConditionCarModelEO> carModelMap = protocolBaseConditionCarModelCollection.stream()
					.filter(e -> e.getProtocol() == null)
					.collect(Collectors.toMap(e -> e.getCarModel().getCarModelId(), e -> e));

			for (BCcCarModelSetItemEO carModelSetItemEO : carModelSetItemCollection) {
				BCcCarModelEO carModelEO = carModelSetItemEO.getCarModel();
				sortOrder++;

				BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = carModelMap.remove(carModelEO.getCarModelId());
				if (protocolBaseConditionCarModelEO == null) {
					protocolBaseConditionCarModelEO = new BCcProtocolBaseConditionCarModelEO();
					protocolBaseConditionCarModelEO.setProtocolBaseCondition(protocolBaseConditionEO);
					protocolBaseConditionCarModelEO.setCarModel(carModelEO);
					protocolBaseConditionCarModelEO.setActive(carModelEO.isActive());
					protocolBaseConditionCarModelEO.setSortOrder(sortOrder);

					protocolDAO.insertProtocolBaseConditionCarModel(protocolBaseConditionCarModelEO);

					protocolBaseConditionHelper.updateProtocolBaseConditionOptions(protocolBaseConditionEO);
				}
				else {
					protocolBaseConditionCarModelEO.setSortOrder(sortOrder);
				}
			}

			for (BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO : carModelMap.values()) {
				BCcCarModelEO carModelEO = protocolBaseConditionCarModelEO.getCarModel();
				boolean isProtocolBaseConditionCarModelReferenced = protocolDAO.resolveIsProtocolBaseConditionCarModelReferenced(
						protocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId());
				if (isProtocolBaseConditionCarModelReferenced) {
					getLog().error("The [" + carModelEO.getCarModelId() + "] is not part of the [" + aCarModelSetId
							+ "], but is not possible to delete base condition car model ["
							+ protocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId() + "]");
				}
				else {
					protocolDAO.deleteProtocolBaseConditionCarModel(protocolBaseConditionCarModelEO);
				}
			}

			AtomicInteger atomicSortOrder = new AtomicInteger(++sortOrder);
			protocolBaseConditionCarModelCollection.stream().sorted(Comparator.comparing(BCcProtocolBaseConditionCarModelEO::getSortOrder))
					.forEach(e -> e.setSortOrder(atomicSortOrder.getAndIncrement()));

			carModelDAO.flush();

			atomicSortOrder.set(1);

			protocolBaseConditionCarModelCollection.stream()
					.sorted(Comparator.comparing(BCcProtocolBaseConditionCarModelEO::getSortOrder))
					.forEach(e -> e.setSortOrder(atomicSortOrder.getAndIncrement()));

			externalSystemNotifier.notifyExternalSystem(
					BCnExternalSystemNotificationType.PROTOCOL_BASE_CONDITION_UPDATE,
					protocolBaseConditionEO.getDataId());
		}
	}

	@Override
	public void updateProtocolBaseConditionOptions(Collection<BCcDataId> aCarModelIdCollection) {
		protocolBaseConditionHelper.updateProtocolBaseConditionOptions(aCarModelIdCollection);
	}

	@Override
	public BCcDataId encodeProtocolBaseConditionCarModelDataId(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aProtocolBaseConditionCarModelTransactionId) {
		return BCsProtocolDaoUtils.encodeProtocolBaseConditionCarModelDataId(
				aProtocolBaseConditionCarModelId,
				aProtocolBaseConditionCarModelTransactionId);
	}

	@Override
	public BCiProtocolBaseConditionCarModelDataId decodeProtocolBaseConditionCarModelDataId(BCcDataId aProtocolBaseConditionCarModelId) {
		BCcProtocolBaseConditionCarModelDataId protocolBaseConditionCarModelDataId = BCsProtocolDaoUtils.decodeProtocolBaseConditionCarModelDataId(
				aProtocolBaseConditionCarModelId,
				BCcProtocolBaseConditionCarModelDataId::new);
		return protocolBaseConditionCarModelDataId;
	}

	@Override
	public void deleteProtocolBaseConditionPendingTransactions(BCcDataId aProtocolBaseConditionId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcProtocolBaseConditionCarModelTransactionEO> protocolBaseConditionCarModelTransactionList = protocolDAO.getProtocolBaseConditionCarModelTransactionList(
				aProtocolBaseConditionId,
				null,
				null);

		Set<BCcTransactionEO> transactionSet = new HashSet<>();
		for (BCcProtocolBaseConditionCarModelTransactionEO protocolBaseConditionCarModelTransactionEO : protocolBaseConditionCarModelTransactionList) {
			if (transactionSet.add(protocolBaseConditionCarModelTransactionEO.getTransaction())) {
				systemDAO.deleteTransaction(protocolBaseConditionCarModelTransactionEO.getTransaction());
			}
		}
		systemDAO.flush();
	}

	@Override
	public void generateScoringGroupHistory(BCcDataId aScoringGroupId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcScoringGroupEO scoringGroup = protocolDAO.getScoringGroup(aScoringGroupId, LockMode.NONE);
		insertScoringGroupHistory(scoringGroup);
	}

	private void insertScoringGroupHistory(BCcScoringGroupEO aScoringGroupEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcScoringGroupHistoryEO scoringGroupHistoryEO = new BCcScoringGroupHistoryEO();

		scoringGroupHistoryEO.setScoringGroup(aScoringGroupEO);
		scoringGroupHistoryEO.setScoringGroupName(aScoringGroupEO.getScoringGroupName());
		scoringGroupHistoryEO.setCarModelSet(aScoringGroupEO.getCarModelSet());
		scoringGroupHistoryEO.setValidSince(aScoringGroupEO.getValidSince());
		scoringGroupHistoryEO.setValidUntil(aScoringGroupEO.getValidUntil());
		scoringGroupHistoryEO.setState(aScoringGroupEO.getState());
		scoringGroupHistoryEO.setSolicitationOrder(aScoringGroupEO.getSolicitationOrder());
		scoringGroupHistoryEO.setAutomaticScoringAllowed(aScoringGroupEO.isAutomaticScoringAllowed());
		scoringGroupHistoryEO.setAutomaticProtocolApprovalForDefaultLevelAllowed(aScoringGroupEO.isAutomaticProtocolApprovalForDefaultLevelAllowed());
		scoringGroupHistoryEO.setMinForcedManualSolicitationScoringPointThreshold(aScoringGroupEO.getMinForcedManualSolicitationScoringPointThreshold());
		scoringGroupHistoryEO.setPromoCodeSelectionType(aScoringGroupEO.getPromoCodeSelectionType());
		scoringGroupHistoryEO.setDefaultProtocolValidityType(aScoringGroupEO.getDefaultProtocolValidityType());
		scoringGroupHistoryEO.setChangedBy(aScoringGroupEO.getChangedBy());
		scoringGroupHistoryEO.setChangedAt(aScoringGroupEO.getChangedAt());

		protocolDAO.insertScoringGroupHistory(scoringGroupHistoryEO);

		aScoringGroupEO.getScoringGroupProtocolTypeCollection().forEach(
				scoringGroupProtocolTypeEO -> insertScoringGroupProtocolTypeHistory(scoringGroupHistoryEO, scoringGroupProtocolTypeEO)
		);
	}

	private void insertScoringGroupProtocolTypeHistory(
			BCcScoringGroupHistoryEO aScoringGroupHistoryEO,
			BCcScoringGroupProtocolTypeEO aScoringGroupProtocolTypeEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcScoringGroupProtocolTypeHistoryEO scoringGroupProtocolTypeHistoryEO = new BCcScoringGroupProtocolTypeHistoryEO();

		scoringGroupProtocolTypeHistoryEO.setScoringGroupHistory(aScoringGroupHistoryEO);
		scoringGroupProtocolTypeHistoryEO.setScoringLevel(aScoringGroupProtocolTypeEO.getScoringLevel());
		scoringGroupProtocolTypeHistoryEO.setProtocolType(aScoringGroupProtocolTypeEO.getProtocolType());
		scoringGroupProtocolTypeHistoryEO.setPointsFrom(aScoringGroupProtocolTypeEO.getPointsFrom());
		scoringGroupProtocolTypeHistoryEO.setPointsTo(aScoringGroupProtocolTypeEO.getPointsTo());

		protocolDAO.insertScoringGroupProtocolTypeHistory(scoringGroupProtocolTypeHistoryEO);
	}

	@Override
	public void updateScoringGroupState(BCiDataModificationContext aDataModificationContext, BCcDataId aScoringGroupId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcScoringGroupEO scoringGroupEO = protocolDAO.getScoringGroup(aScoringGroupId, LockMode.NONE);
		BCnScoringGroupState state = scoringGroupEO.getState();

		if (!state.isReleased()) {
			return;
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCnScoringGroupState newState;
		Date validSince = scoringGroupEO.getValidSince();
		Date validUntil = scoringGroupEO.getValidUntil();

		if (currentDate.before(validSince)) {
			newState = BCnScoringGroupState.RELEASED;
		}
		else if (currentDate.after(validUntil)) {
			newState = BCnScoringGroupState.EXPIRED;
		}
		else {
			newState = BCnScoringGroupState.ACTIVE;
		}

		boolean stateChanged = updateValue(newState, scoringGroupEO.getState(), scoringGroupEO::setState, false);
		if (stateChanged) {
			BCcUserEO userEO = resolveModificationUser(aDataModificationContext);

			scoringGroupEO.setChangedBy(userEO);
			scoringGroupEO.setChangedAt(aDataModificationContext.getModificationDate());
			generateScoringGroupHistory(scoringGroupEO.getScoringGroupId());
		}
	}

	@Override
	public void executeScoringGroupChangeRequest(
			BCiDataModificationContext aModificationContext,
			BCcDataId aScoringGroupChangeRequestId,
			Date aValidSince,
			Date aValidUntil) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcScoringGroupChangeRequestEO scoringGroupChangeRequestEO = protocolDAO.getScoringGroupChangeRequest(
				aScoringGroupChangeRequestId,
				LockMode.NONE);
		BCcScoringGroupEO scoringGroupEO = scoringGroupChangeRequestEO.getScoringGroup();
		BCcCarModelSetEO carModelSetEO = scoringGroupChangeRequestEO.getCarModelSet();

		if (aValidSince == null || aValidUntil == null) {
			throw new IllegalArgumentException("Valid since/until cannot be null");
		}

		if (aValidSince.compareTo(scoringGroupEO.getValidSince()) < 0) {
			throw new IllegalArgumentException("It is not possible to shorten scoring group");
		}

		Date modificationDate = aModificationContext.getModificationDate();
		BCcUserEO userEO = resolveModificationUser(aModificationContext);

		BCcDataId marketMandantId = scoringGroupEO.getMarketMandantId();
		Integer year = BCsDateTimeUtils.createYearOfDate(
				aValidSince,
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		Date terminationDate = BCsCommonUtils.normalizeValidUntil(aValidSince, -1);

		Map<BCcDataId, BCcScoringGroupProtocolTypeEO> scoringGroupProtocolTypeMap;
		if (!BCsObjectUtils.objectsEqual(scoringGroupEO.getCarModelSet(), carModelSetEO)) {
			if (scoringGroupEO.getValidUntil().compareTo(terminationDate) > 0) {
				scoringGroupEO.setValidUntil(terminationDate);

				insertScoringGroupHistory(scoringGroupEO);
			}
			String scoringGroupName = resolveScoringGroupSplitDataName(scoringGroupEO.getScoringGroupName(), modificationDate);

			BCcScoringGroupEO newScoringGroupEO = new BCcScoringGroupEO();
			newScoringGroupEO.setMarketMandant(scoringGroupEO.getMarketMandant());
			newScoringGroupEO.setScoringGroupCode(getBusinessCodeGeneratorProvider().generateScoringGroupCode(
					marketMandantId,
					year));
			newScoringGroupEO.setScoringGroupName(scoringGroupName);
			newScoringGroupEO.setCarModelSet(carModelSetEO);
			newScoringGroupEO.setValidSince(aValidSince);
			newScoringGroupEO.setValidUntil(aValidUntil);
			newScoringGroupEO.setState(BCnScoringGroupState.RELEASED);
			newScoringGroupEO.setSolicitationOrder(scoringGroupEO.getSolicitationOrder());
			newScoringGroupEO.setAutomaticScoringAllowed(scoringGroupEO.isAutomaticScoringAllowed());
			newScoringGroupEO.setAutomaticProtocolApprovalForDefaultLevelAllowed(scoringGroupEO.isAutomaticProtocolApprovalForDefaultLevelAllowed());
			newScoringGroupEO.setMinForcedManualSolicitationScoringPointThreshold(scoringGroupEO.getMinForcedManualSolicitationScoringPointThreshold());
			newScoringGroupEO.setPromoCodeSelectionType(scoringGroupEO.getPromoCodeSelectionType());
			newScoringGroupEO.setDefaultProtocolValidityType(scoringGroupEO.getDefaultProtocolValidityType());

			newScoringGroupEO.setCreatedBy(userEO);
			newScoringGroupEO.setCreatedAt(modificationDate);
			newScoringGroupEO.setChangedBy(userEO);
			newScoringGroupEO.setChangedAt(modificationDate);

			protocolDAO.insertScoringGroup(newScoringGroupEO);

			updateScoringGroupState(aModificationContext, newScoringGroupEO.getScoringGroupId());

			scoringGroupProtocolTypeMap = new HashMap<>();
			for (BCcScoringGroupProtocolTypeEO sourceScoringGroupProtocolTypeEO : scoringGroupEO.getScoringGroupProtocolTypeCollection()) {
				BCcProtocolTypeEO protocolTypeEO = sourceScoringGroupProtocolTypeEO.getProtocolType();

				BCcScoringGroupProtocolTypeEO newScoringGroupProtocolTypeEO = new BCcScoringGroupProtocolTypeEO();
				newScoringGroupProtocolTypeEO.setScoringGroup(newScoringGroupEO);
				newScoringGroupProtocolTypeEO.setScoringLevel(sourceScoringGroupProtocolTypeEO.getScoringLevel());
				newScoringGroupProtocolTypeEO.setProtocolType(protocolTypeEO);
				newScoringGroupProtocolTypeEO.setPointsFrom(sourceScoringGroupProtocolTypeEO.getPointsFrom());
				newScoringGroupProtocolTypeEO.setPointsTo(sourceScoringGroupProtocolTypeEO.getPointsTo());

				protocolDAO.insertScoringGroupProtocolType(newScoringGroupProtocolTypeEO);

				scoringGroupProtocolTypeMap.put(protocolTypeEO.getProtocolTypeId(), newScoringGroupProtocolTypeEO);
			}

			insertScoringGroupHistory(newScoringGroupEO);
		}
		else {
			scoringGroupEO.setValidUntil(aValidUntil);
			insertScoringGroupHistory(scoringGroupEO);

			scoringGroupProtocolTypeMap = scoringGroupEO.getScoringGroupProtocolTypeCollection().stream().collect(Collectors.toMap(
					e -> e.getProtocolType().getProtocolTypeId(),
					e -> e));
		}

		List<BCcScoringGroupProtocolBaseConditionEO> scoringGroupProtocolBaseConditionList = protocolDAO.getScoringGroupProtocolBaseConditionList(
				scoringGroupEO.getScoringGroupId(),
				null,
				null,
				null,
				true);

		Map<Pair<BCcDataId, BCcDataId>, BigDecimal> newDiscountMap = scoringGroupChangeRequestEO.getScoringGroupChangeRequestCarModelCollection().stream()
				.collect(Collectors.toMap(
						e -> Pair.of(
								e.getCarModel().getCarModelId(),
								e.getScoringGroupProtocolType().getProtocolType().getProtocolTypeId()),
						BCcScoringGroupChangeRequestCarModelEO::getDiscount));
		Map<Pair<BCcDataId, BCcDataId>, BigDecimal> oldDiscountMap = scoringGroupProtocolBaseConditionList.stream()
				.map(BCcScoringGroupProtocolBaseConditionEO::getProtocolBaseCondition)
				.flatMap(e -> e.getProtocolBaseConditionCarModelCollection().stream())
				.collect(Collectors.toMap(
						e -> Pair.of(
								e.getCarModel().getCarModelId(),
								e.getProtocolBaseCondition().getProtocolType().getProtocolTypeId()),
						e -> BCsCommonUtils.coalesce(e.getDefaultDiscount(), BigDecimal.ZERO)));

		for (BCcScoringGroupProtocolBaseConditionEO sourceScoringGroupProtocolBaseConditionEO : scoringGroupProtocolBaseConditionList) {
			BCcScoringGroupProtocolTypeEO sourceScoringGroupProtocolTypeEO = sourceScoringGroupProtocolBaseConditionEO.getScoringGroupProtocolType();
			BCcProtocolTypeEO protocolTypeEO = sourceScoringGroupProtocolTypeEO.getProtocolType();
			BCcProtocolBaseConditionEO sourceProtocolBaseConditionEO = sourceScoringGroupProtocolBaseConditionEO.getProtocolBaseCondition();
			if (sourceProtocolBaseConditionEO.getValidUntil().compareTo(terminationDate) > 0) {
				sourceProtocolBaseConditionEO.setValidUntil(terminationDate);

				protocolDAO.flush();
				insertProtocolBaseConditionHistory(sourceProtocolBaseConditionEO);
				externalSystemNotifier.notifyExternalSystem(
						BCnExternalSystemNotificationType.PROTOCOL_BASE_CONDITION_UPDATE,
						sourceProtocolBaseConditionEO.getProtocolBaseConditionId());
			}

			BCcScoringGroupProtocolTypeEO newScoringGroupProtocolTypeEO = scoringGroupProtocolTypeMap.remove(protocolTypeEO.getProtocolTypeId());
			if (newScoringGroupProtocolTypeEO == null) {
				throw new IllegalStateException();
			}

			String protocolBaseConditionName = resolveScoringGroupSplitDataName(
					sourceProtocolBaseConditionEO.getProtocolBaseConditionName(),
					modificationDate);
			String protocolBaseConditionCode = getBusinessCodeGeneratorProvider().generateProtocolBaseConditionCode(marketMandantId, year);

			BCcProtocolBaseConditionEO newProtocolBaseConditionEO = new BCcProtocolBaseConditionEO();
			newProtocolBaseConditionEO.setProtocolBaseConditionName(protocolBaseConditionName);
			newProtocolBaseConditionEO.setProtocolBaseConditionCode(protocolBaseConditionCode);
			newProtocolBaseConditionEO.setProtocolType(sourceScoringGroupProtocolTypeEO.getProtocolType());
			newProtocolBaseConditionEO.setCarModelSet(carModelSetEO);
			newProtocolBaseConditionEO.setValidSince(aValidSince);
			newProtocolBaseConditionEO.setValidUntil(aValidUntil);
			newProtocolBaseConditionEO.setState(BCnProtocolBaseConditionState.RELEASED);
			newProtocolBaseConditionEO.setOriginType(BCnDataOriginType.APPLICATION);
			newProtocolBaseConditionEO.setDefaultDiscountType(sourceProtocolBaseConditionEO.getDefaultDiscountType());
			newProtocolBaseConditionEO.setTcoUsageType(sourceProtocolBaseConditionEO.getTcoUsageType());
			newProtocolBaseConditionEO.setCcbUsageType(sourceProtocolBaseConditionEO.getCcbUsageType());
			newProtocolBaseConditionEO.setCcbCode(sourceProtocolBaseConditionEO.getCcbCode());

			newProtocolBaseConditionEO.setCreatedBy(userEO);
			newProtocolBaseConditionEO.setCreatedAt(modificationDate);
			newProtocolBaseConditionEO.setChangedBy(userEO);
			newProtocolBaseConditionEO.setChangedAt(modificationDate);

			protocolDAO.insertProtocolBaseCondition(newProtocolBaseConditionEO);

			BCcScoringGroupProtocolBaseConditionEO newScoringGroupProtocolBaseConditionEO = new BCcScoringGroupProtocolBaseConditionEO();
			newScoringGroupProtocolBaseConditionEO.setProtocolBaseCondition(newProtocolBaseConditionEO);
			newScoringGroupProtocolBaseConditionEO.setScoringGroupProtocolType(newScoringGroupProtocolTypeEO);

			protocolDAO.insertScoringGroupProtocolBaseCondition(newScoringGroupProtocolBaseConditionEO);

			boolean defaultPromoCodeExists = false;
			for (BCcProtocolBaseConditionPromoCodeEO sourceProtocolBaseConditionPromoCodeEO : sourceProtocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection()) {

				BCcPromoCodeEO promoCodeEO = sourceProtocolBaseConditionPromoCodeEO.getPromoCode();
				if (promoCodeEO.getValidSince().compareTo(aValidSince) > 0 || promoCodeEO.getValidUntil().compareTo(aValidUntil) < 0) {
					continue;
				}

				BCcProtocolBaseConditionPromoCodeEO newProtocolBaseConditionPromoCodeEO = new BCcProtocolBaseConditionPromoCodeEO();
				newProtocolBaseConditionPromoCodeEO.setPromoCode(promoCodeEO);
				newProtocolBaseConditionPromoCodeEO.setProtocolBaseCondition(newProtocolBaseConditionEO);
				newProtocolBaseConditionPromoCodeEO.setDefault(sourceProtocolBaseConditionPromoCodeEO.isDefault());

				protocolDAO.insertProtocolBaseConditionPromoCode(newProtocolBaseConditionPromoCodeEO);
				defaultPromoCodeExists = defaultPromoCodeExists || newProtocolBaseConditionPromoCodeEO.isDefault();
			}
			if (!defaultPromoCodeExists) {
				throw localizableException(
						BCsLocalizator.getText(
								BCrgPSAFSBundle.PROTOCOL_CORE_PROTOCOLCORESERVICE_NODEFAULTPROMOCODES,
								newProtocolBaseConditionEO.getProtocolBaseConditionName()),
						BCnMessageType.WARNING);
			}

			for (BCcProtocolBaseConditionTcoEO sourceProtocolBaseConditionTcoEO : sourceProtocolBaseConditionEO.getProtocolBaseConditionTcoCollection()) {
				BCcProtocolBaseConditionTcoEO newProtocolBaseConditionTcoEO = new BCcProtocolBaseConditionTcoEO();
				newProtocolBaseConditionTcoEO.setProtocolBaseCondition(newProtocolBaseConditionEO);
				newProtocolBaseConditionTcoEO.setTcoCode(sourceProtocolBaseConditionTcoEO.getTcoCode());

				protocolDAO.insertProtocolBaseConditionTco(newProtocolBaseConditionTcoEO);
			}

			for (BCcProtocolBaseConditionCcbEO sourceProtocolBaseConditionCcbEO : sourceProtocolBaseConditionEO.getProtocolBaseConditionCcbCollection()) {
				BCcProtocolBaseConditionCcbEO newProtocolBaseConditionCcbEO = new BCcProtocolBaseConditionCcbEO();
				newProtocolBaseConditionCcbEO.setProtocolBaseCondition(newProtocolBaseConditionEO);
				newProtocolBaseConditionCcbEO.setCcbCode(sourceProtocolBaseConditionCcbEO.getCcbCode());
				newProtocolBaseConditionCcbEO.setCcbType(sourceProtocolBaseConditionCcbEO.getCcbType());

				protocolDAO.insertProtocolBaseConditionCcb(newProtocolBaseConditionCcbEO);
			}

			for (BCcProtocolBaseConditionLeaserEO sourceProtocolBaseConditionLeaserEO : sourceProtocolBaseConditionEO.getProtocolBaseConditionLeaserCollection()) {
				BCcProtocolBaseConditionLeaserEO newProtocolBaseConditionLeaserEO = new BCcProtocolBaseConditionLeaserEO();
				newProtocolBaseConditionLeaserEO.setProtocolBaseCondition(newProtocolBaseConditionEO);
				newProtocolBaseConditionLeaserEO.setLeaserCustomer(sourceProtocolBaseConditionLeaserEO.getLeaserCustomer());

				protocolDAO.insertProtocolBaseConditionLeaser(newProtocolBaseConditionLeaserEO);
			}

			Map<BCcDataId, BCcProtocolBaseConditionCarModelEO> sourceProtocolBaseConditionCarModelMap = sourceProtocolBaseConditionEO.getProtocolBaseConditionCarModelCollection().stream().filter(
					e -> e.getProtocol() == null).collect(Collectors.toMap(e -> e.getCarModel().getCarModelId(), e -> e));

			int sortOrder = 1;
			for (BCcCarModelSetItemEO carModelSetItemEO : carModelSetEO.getCarModelSetItemCollection()) {
				BCcCarModelEO carModelEO = carModelSetItemEO.getCarModel();

				BigDecimal discount = newDiscountMap.get(Pair.of(carModelEO.getCarModelId(), protocolTypeEO.getProtocolTypeId()));
				if (discount == null) {
					discount = oldDiscountMap.get(Pair.of(carModelEO.getCarModelId(), protocolTypeEO.getProtocolTypeId()));
				}

				if (discount == null) {
					throw localizableException(
							BCsLocalizator.getText(
									BCrgPSAFSBundle.PROTOCOL_CORE_PROTOCOLCORESERVICE_NODEFAULTDISCOUNT,
									newScoringGroupProtocolTypeEO.getScoringLevel(),
									carModelEO.getCarModelCode()),
							BCnMessageType.WARNING);
				}

				BCcProtocolBaseConditionCarModelEO sourceProtocolBaseConditionCarModelEO = sourceProtocolBaseConditionCarModelMap.get(carModelEO.getCarModelId());

				BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = new BCcProtocolBaseConditionCarModelEO();
				protocolBaseConditionCarModelEO.setProtocolBaseCondition(newProtocolBaseConditionEO);
				protocolBaseConditionCarModelEO.setCarModel(carModelEO);
				protocolBaseConditionCarModelEO.setActive(carModelEO.isActive());
				protocolBaseConditionCarModelEO.setSortOrder(sortOrder++);
				protocolBaseConditionCarModelEO.setDefaultDiscount(discount);
				protocolBaseConditionCarModelEO.setDefaultCarModelVersion(
						sourceProtocolBaseConditionCarModelEO != null ? sourceProtocolBaseConditionCarModelEO.getDefaultCarModelVersion() : null);
				protocolBaseConditionCarModelEO.setDefaultDealerRestMargin(
						sourceProtocolBaseConditionCarModelEO != null ? sourceProtocolBaseConditionCarModelEO.getDefaultDealerRestMargin() : null);
				protocolBaseConditionCarModelEO.setDefaultDealerRestMarginAmount(
						sourceProtocolBaseConditionCarModelEO != null
								? sourceProtocolBaseConditionCarModelEO.getDefaultDealerRestMarginAmount()
								: null);

				protocolDAO.insertProtocolBaseConditionCarModel(protocolBaseConditionCarModelEO);
			}

			protocolBaseConditionHelper.updateProtocolBaseConditionOptions(newProtocolBaseConditionEO);
			updateProtocolBaseConditionState(aModificationContext, newProtocolBaseConditionEO.getProtocolBaseConditionId());

			insertProtocolBaseConditionHistory(newProtocolBaseConditionEO);
			externalSystemNotifier.notifyExternalSystem(
					BCnExternalSystemNotificationType.PROTOCOL_BASE_CONDITION_UPDATE,
					newProtocolBaseConditionEO.getProtocolBaseConditionId());
		}
	}

	private String resolveScoringGroupSplitDataName(String aOriginalName, Date aDate) {
		String pattern = "\\d{2}\\.\\d{2}\\.\\d{4}$";
		Pattern regex = Pattern.compile(pattern);
		Matcher matcher = regex.matcher(aOriginalName);

		String baseName;
		if (matcher.find()) {
			baseName = aOriginalName.replace(matcher.group(), "");
		}
		else {
			baseName = aOriginalName;
		}
		return BCsCommonUtils.concatenateValues(
				"",
				baseName,
				BCsCommonUtils.formatDateTime(
						aDate,
						"dd.MM.yyyy",
						BCsLocaleContextHolder.getTimeZone(),
						BCsLocaleContextHolder.getFormattingLocale()));
	}

	@Override
	public void updateProtocolAuthorizationCarModels(BCcDataId aProtocolAuthorizationId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcProtocolAuthorizationEO protocolAuthorizationEO = protocolDAO.getProtocolAuthorization(aProtocolAuthorizationId, LockMode.NONE);

		BCnProtocolBehavior protocolBehavior = protocolAuthorizationEO.getProtocolBehavior();
		BCcDataId marketMandantId = protocolAuthorizationEO.getMarketMandantId();
		Collection<BCcProtocolAuthorizationCarModelEO> protocolAuthorizationCarModelCollection = protocolAuthorizationEO.getProtocolAuthorizationCarModelCollection();

		boolean totalProtocolAuthorizationCarModelSupported = BCnProtocolAuthorizationType.MARGIN.equals(protocolAuthorizationEO.getProtocolAuthorizationType());
		BCcProtocolAuthorizationCarModelEO totalProtocolAuthorizationCarModelEO = null;
		if (BCnProtocolBehavior.STANDARD.equals(protocolBehavior)) {

			long carModelCount = carModelDAO.getCarModelCount(marketMandantId, BCnCarModelType.MANUAL);
			if (totalProtocolAuthorizationCarModelSupported) {
				carModelCount++;
			}

			if (protocolAuthorizationCarModelCollection.size() == carModelCount) {
				return;
			}

			List<BCcCarModelEO> carModelList = carModelDAO.getCarModelList(marketMandantId, BCnCarModelType.MANUAL);

			Set<BCcCarModelEO> carModelSet = new HashSet<>();
			for (BCcProtocolAuthorizationCarModelEO protocolAuthorizationCarModelEO : protocolAuthorizationCarModelCollection) {
				if (protocolAuthorizationCarModelEO.getCarModel() != null) {
					carModelSet.add(protocolAuthorizationCarModelEO.getCarModel());
				}
				else {
					totalProtocolAuthorizationCarModelEO = protocolAuthorizationCarModelEO;
				}
			}

			for (BCcCarModelEO carModelEO : carModelList) {
				if (!carModelSet.remove(carModelEO)) {
					createProtocolAuthorizationCarModel(protocolAuthorizationEO, carModelEO, null, null);
				}
			}
		}
		else if (BCnProtocolBehavior.TENDER.equals(protocolBehavior)) {

			List<BCcExternalCarLineEO> externalCarLineList = carModelDAO.getExternalCarLineList(
					marketMandantId, null, null, null, null, null, null);

			List<BCcExternalCarUtilizationEO> externalCarUtilizationList = carModelDAO.getExternalCarUtilizationList(
					marketMandantId,
					null,
					null,
					null,
					null);
			int carModelCount = externalCarLineList.size() * externalCarUtilizationList.size();
			if (totalProtocolAuthorizationCarModelSupported) {
				carModelCount++;
			}

			if (protocolAuthorizationCarModelCollection.size() == carModelCount) {
				return;
			}

			Map<BCcExternalCarLineEO, Set<BCcExternalCarUtilizationEO>> carModelMap = new HashMap<>();
			for (BCcProtocolAuthorizationCarModelEO protocolAuthorizationCarModelEO : protocolAuthorizationCarModelCollection) {
				if (protocolAuthorizationCarModelEO.getExternalCarLine() != null) {
					Set<BCcExternalCarUtilizationEO> externalCarUtilizationSet = carModelMap.computeIfAbsent(
							protocolAuthorizationCarModelEO.getExternalCarLine(),
							e -> new HashSet<>());
					externalCarUtilizationSet.add(protocolAuthorizationCarModelEO.getExternalCarUtilization());
				}
				else {
					totalProtocolAuthorizationCarModelEO = protocolAuthorizationCarModelEO;
				}

			}

			for (BCcExternalCarLineEO externalCarLineEO : externalCarLineList) {
				Set<BCcExternalCarUtilizationEO> externalCarUtilizationSet = carModelMap.remove(externalCarLineEO);
				for (BCcExternalCarUtilizationEO externalCarUtilizationEO : externalCarUtilizationList) {
					if (externalCarUtilizationSet == null || !externalCarUtilizationSet.remove(externalCarUtilizationEO)) {
						createProtocolAuthorizationCarModel(protocolAuthorizationEO, null, externalCarLineEO, externalCarUtilizationEO);
					}
				}
			}
		}
		else {
			throw new IllegalStateException("Unsupported protocol behavior [" + protocolBehavior + "]");
		}

		if (totalProtocolAuthorizationCarModelSupported && totalProtocolAuthorizationCarModelEO == null) {
			createProtocolAuthorizationCarModel(protocolAuthorizationEO, null, null, null);
		}

	}

	private BCcProtocolAuthorizationCarModelEO createProtocolAuthorizationCarModel(
			BCcProtocolAuthorizationEO aProtocolAuthorizationEO,
			BCcCarModelEO aCarModelEO,
			BCcExternalCarLineEO aExternalCarLineEO,
			BCcExternalCarUtilizationEO aExternalCarUtilizationEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCnProtocolAuthorizationCarModelType protocolAuthorizationCarModelType;
		if (aCarModelEO == null && aExternalCarLineEO == null) {
			protocolAuthorizationCarModelType = BCnProtocolAuthorizationCarModelType.TOTAL;

			if (!BCnProtocolAuthorizationType.MARGIN.equals(aProtocolAuthorizationEO.getProtocolAuthorizationType())) {
				throw new IllegalArgumentException("Total car model type is not supported");
			}
		}
		else if (aCarModelEO != null && aExternalCarLineEO != null) {
			throw new IllegalArgumentException("Only carModel or carLine can be not null");
		}
		else if (aCarModelEO != null) {
			protocolAuthorizationCarModelType = BCnProtocolAuthorizationCarModelType.CAR_MODEL;
		}
		else {
			protocolAuthorizationCarModelType = BCnProtocolAuthorizationCarModelType.CAR_LINE;
		}

		BCcProtocolAuthorizationCarModelEO protocolAuthorizationCarModelEO = new BCcProtocolAuthorizationCarModelEO();
		protocolAuthorizationCarModelEO.setProtocolAuthorization(aProtocolAuthorizationEO);
		protocolAuthorizationCarModelEO.setCarModelType(protocolAuthorizationCarModelType);
		protocolAuthorizationCarModelEO.setCarModel(aCarModelEO);
		protocolAuthorizationCarModelEO.setExternalCarLine(aExternalCarLineEO);
		protocolAuthorizationCarModelEO.setExternalCarUtilization(aExternalCarUtilizationEO);

		return protocolDAO.insertProtocolAuthorizationCarModel(protocolAuthorizationCarModelEO);
	}

	@Override
	public void generateProtocolAuthorizationRestrictionHistory(BCiSessionUser aSessionUser, BCcDataId aProtocolAuthorizationRestrictionId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcProtocolAuthorizationRestrictionEO protocolAuthorizationRestrictionEO = protocolDAO.getProtocolAuthorizationRestriction(
				aProtocolAuthorizationRestrictionId,
				LockMode.NONE);

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcProtocolAuthorizationRestrictionHistoryEO protocolAuthorizationRestrictionHistoryEO = new BCcProtocolAuthorizationRestrictionHistoryEO();

		protocolAuthorizationRestrictionHistoryEO.setProtocolAuthorizationRestriction(protocolAuthorizationRestrictionEO);
		protocolAuthorizationRestrictionHistoryEO.setRestrictionValue(protocolAuthorizationRestrictionEO.getRestrictionValue());
		protocolAuthorizationRestrictionHistoryEO.setChangedBy(userEO);
		protocolAuthorizationRestrictionHistoryEO.setChangedAt(currentDate);

		protocolDAO.insertProtocolAuthorizationRestrictionHistory(protocolAuthorizationRestrictionHistoryEO);
	}

	@Override
	public void updateProtocolAuthorizationRestrictionConflicts(BCcDataId aProtocolAuthorizationRestrictionId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolAuthorizationRestrictionEO protocolAuthorizationRestrictionEO = protocolDAO.getProtocolAuthorizationRestriction(
				aProtocolAuthorizationRestrictionId,
				LockMode.NONE);

		List<BCcProtocolAuthorizationRestrictionEO> protocolAuthorizationRestrictionList = getRelevantProtocolAuthorizationRestrictionList(
				aProtocolAuthorizationRestrictionId);

		consumeProtocolAuthorizationRestrictionConflictGroup(
				protocolAuthorizationRestrictionEO.getProtocolAuthorizationCarModel().getProtocolAuthorization().getProtocolAuthorizationType(),
				protocolAuthorizationRestrictionList,
				null,
				BCcProtocolAuthorizationRestrictionEO::setConflict);
	}

	@Override
	public List<BCcDataId> getProtocolAuthorizationRestrictionConflictIdList(
			BCcDataId aProtocolAuthorizationRestrictionId,
			boolean aReferenceRestrictionIncluded) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolAuthorizationRestrictionEO protocolAuthorizationRestrictionEO = protocolDAO.getProtocolAuthorizationRestriction(
				aProtocolAuthorizationRestrictionId,
				LockMode.NONE);

		List<BCcProtocolAuthorizationRestrictionEO> protocolAuthorizationRestrictionList = getRelevantProtocolAuthorizationRestrictionList(
				aProtocolAuthorizationRestrictionId);

		List<BCcDataId> conflictList = new ArrayList<>();
		consumeProtocolAuthorizationRestrictionConflictGroup(
				protocolAuthorizationRestrictionEO.getProtocolAuthorizationCarModel().getProtocolAuthorization().getProtocolAuthorizationType(),
				protocolAuthorizationRestrictionList,
				aProtocolAuthorizationRestrictionId,
				(discount, isConflict) -> {
					if (isConflict) {
						if (aReferenceRestrictionIncluded || !BCsObjectUtils.objectsEqual(
								discount.getProtocolAuthorizationRestrictionId(),
								aProtocolAuthorizationRestrictionId)) {
							conflictList.add(discount.getProtocolAuthorizationRestrictionId());
						}
					}
				});
		return conflictList;
	}

	private List<BCcProtocolAuthorizationRestrictionEO> getRelevantProtocolAuthorizationRestrictionList(BCcDataId aProtocolAuthorizationRestrictionId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolAuthorizationRestrictionEO protocolAuthorizationRestrictionEO = protocolDAO.getProtocolAuthorizationRestriction(
				aProtocolAuthorizationRestrictionId,
				LockMode.NONE);
		BCcProtocolAuthorizationCarModelEO protocolAuthorizationCarModelEO = protocolAuthorizationRestrictionEO.getProtocolAuthorizationCarModel();
		BCcProtocolAuthorizationEO protocolAuthorizationEO = protocolAuthorizationCarModelEO.getProtocolAuthorization();

		List<BCcProtocolAuthorizationRestrictionEO> protocolAuthorizationRestrictionList = protocolDAO.getProtocolAuthorizationRestrictionList(
				protocolAuthorizationEO.getMarketMandantId(),
				protocolAuthorizationEO.getProtocolAuthorizationType(),
				null,
				protocolAuthorizationEO.getProtocolBehavior(),
				protocolAuthorizationCarModelEO.getCarModelType(),
				protocolAuthorizationCarModelEO.getCarModelId(),
				protocolAuthorizationCarModelEO.getExternalCarLineId(),
				protocolAuthorizationCarModelEO.getExternalCarUtilizationId(),
				protocolAuthorizationRestrictionEO.getPromoCode().getPromoCodeId(),
				protocolAuthorizationRestrictionEO.getRestrictionValueType());

		return protocolAuthorizationRestrictionList;
	}

	private void consumeProtocolAuthorizationRestrictionConflictGroup(
			BCnProtocolAuthorizationType aProtocolAuthorizationType,
			List<BCcProtocolAuthorizationRestrictionEO> aProtocolAuthorizationRestrictionList,
			BCcDataId aReferenceProtocolAuthorizationRestrictionId,
			BiConsumer<BCcProtocolAuthorizationRestrictionEO, Boolean> aProtocolAuthorizationRestrictionConsumer) {

		BCnProtocolAuthorizationLevel referenceProtocolAuthorizationLevel =
				aReferenceProtocolAuthorizationRestrictionId == null ? null : aProtocolAuthorizationRestrictionList.stream()
						.filter(e -> BCsObjectUtils.objectsEqual(
								e.getProtocolAuthorizationRestrictionId(),
								aReferenceProtocolAuthorizationRestrictionId))
						.map(e -> e.getProtocolAuthorizationCarModel().getProtocolAuthorization().getProtocolAuthorizationLevel())
						.findFirst()
						.orElseThrow(() -> new IllegalStateException(
								"The protocol authorization discount [" + aReferenceProtocolAuthorizationRestrictionId + "] was not found!"));

		Map<BCnProtocolAuthorizationLevel, BCcProtocolAuthorizationRestrictionEO> protocolAuthorizationRestrictionMap = aProtocolAuthorizationRestrictionList.stream()
				.collect(Collectors.toMap(
						e -> e.getProtocolAuthorizationCarModel().getProtocolAuthorization().getProtocolAuthorizationLevel(),
						e -> e));

		Set<BCcProtocolAuthorizationRestrictionEO> restrictionConflictCandidateSet = new HashSet<>();

		resolveProtocolAuthorizationRestrictionConflictCandidate(
				aProtocolAuthorizationType,
				referenceProtocolAuthorizationLevel,
				BCnProtocolAuthorizationLevel.SUPERVISOR,
				BCnProtocolAuthorizationLevel.BACK_OFFICE,
				protocolAuthorizationRestrictionMap,
				restrictionConflictCandidateSet);

		resolveProtocolAuthorizationRestrictionConflictCandidate(
				aProtocolAuthorizationType,
				referenceProtocolAuthorizationLevel,
				BCnProtocolAuthorizationLevel.SUPERVISOR,
				BCnProtocolAuthorizationLevel.HEAD_OF_KEY_ACCOUNT_MANAGER,
				protocolAuthorizationRestrictionMap,
				restrictionConflictCandidateSet);
		resolveProtocolAuthorizationRestrictionConflictCandidate(
				aProtocolAuthorizationType,
				referenceProtocolAuthorizationLevel,
				BCnProtocolAuthorizationLevel.SUPERVISOR,
				BCnProtocolAuthorizationLevel.KEY_ACCOUNT_MANAGER,
				protocolAuthorizationRestrictionMap,
				restrictionConflictCandidateSet);
		resolveProtocolAuthorizationRestrictionConflictCandidate(
				aProtocolAuthorizationType,
				referenceProtocolAuthorizationLevel,
				BCnProtocolAuthorizationLevel.BACK_OFFICE,
				BCnProtocolAuthorizationLevel.HEAD_OF_KEY_ACCOUNT_MANAGER,
				protocolAuthorizationRestrictionMap,
				restrictionConflictCandidateSet);
		resolveProtocolAuthorizationRestrictionConflictCandidate(
				aProtocolAuthorizationType,
				referenceProtocolAuthorizationLevel,
				BCnProtocolAuthorizationLevel.BACK_OFFICE,
				BCnProtocolAuthorizationLevel.KEY_ACCOUNT_MANAGER,
				protocolAuthorizationRestrictionMap,
				restrictionConflictCandidateSet);
		resolveProtocolAuthorizationRestrictionConflictCandidate(
				aProtocolAuthorizationType,
				referenceProtocolAuthorizationLevel,
				BCnProtocolAuthorizationLevel.HEAD_OF_KEY_ACCOUNT_MANAGER,
				BCnProtocolAuthorizationLevel.KEY_ACCOUNT_MANAGER,
				protocolAuthorizationRestrictionMap,
				restrictionConflictCandidateSet);

		resolveProtocolAuthorizationRestrictionConflictCandidate(
				aProtocolAuthorizationType,
				referenceProtocolAuthorizationLevel,
				BCnProtocolAuthorizationLevel.SUPERVISOR,
				BCnProtocolAuthorizationLevel.HEAD_OF_ZONE_MANAGER,
				protocolAuthorizationRestrictionMap,
				restrictionConflictCandidateSet);
		resolveProtocolAuthorizationRestrictionConflictCandidate(
				aProtocolAuthorizationType,
				referenceProtocolAuthorizationLevel,
				BCnProtocolAuthorizationLevel.SUPERVISOR,
				BCnProtocolAuthorizationLevel.ZONE_MANAGER,
				protocolAuthorizationRestrictionMap,
				restrictionConflictCandidateSet);
		resolveProtocolAuthorizationRestrictionConflictCandidate(
				aProtocolAuthorizationType,
				referenceProtocolAuthorizationLevel,
				BCnProtocolAuthorizationLevel.BACK_OFFICE,
				BCnProtocolAuthorizationLevel.HEAD_OF_ZONE_MANAGER,
				protocolAuthorizationRestrictionMap,
				restrictionConflictCandidateSet);
		resolveProtocolAuthorizationRestrictionConflictCandidate(
				aProtocolAuthorizationType,
				referenceProtocolAuthorizationLevel,
				BCnProtocolAuthorizationLevel.BACK_OFFICE,
				BCnProtocolAuthorizationLevel.ZONE_MANAGER,
				protocolAuthorizationRestrictionMap,
				restrictionConflictCandidateSet);
		resolveProtocolAuthorizationRestrictionConflictCandidate(
				aProtocolAuthorizationType,
				referenceProtocolAuthorizationLevel,
				BCnProtocolAuthorizationLevel.HEAD_OF_ZONE_MANAGER,
				BCnProtocolAuthorizationLevel.ZONE_MANAGER,
				protocolAuthorizationRestrictionMap,
				restrictionConflictCandidateSet);

		for (BCcProtocolAuthorizationRestrictionEO protocolAuthorizationRestrictionEO : aProtocolAuthorizationRestrictionList) {
			boolean isConflict = restrictionConflictCandidateSet.contains(protocolAuthorizationRestrictionEO);
			aProtocolAuthorizationRestrictionConsumer.accept(protocolAuthorizationRestrictionEO, isConflict);
		}
	}

	private void resolveProtocolAuthorizationRestrictionConflictCandidate(
			BCnProtocolAuthorizationType aProtocolAuthorizationType,
			BCnProtocolAuthorizationLevel aReferenceProtocolAuthorizationLevel,
			BCnProtocolAuthorizationLevel aProtocolAuthorizationLevelSuperior,
			BCnProtocolAuthorizationLevel aProtocolAuthorizationLevelInferior,
			Map<BCnProtocolAuthorizationLevel, BCcProtocolAuthorizationRestrictionEO> aProtocolAuthorizationRestrictionMap,
			Set<BCcProtocolAuthorizationRestrictionEO> aDiscountConflictCandidateSet) {

		if (aReferenceProtocolAuthorizationLevel != null) {
			if (!BCsObjectUtils.objectsEqual(aReferenceProtocolAuthorizationLevel, aProtocolAuthorizationLevelSuperior)
					&& !BCsObjectUtils.objectsEqual(aReferenceProtocolAuthorizationLevel, aProtocolAuthorizationLevelInferior)) {
				return;
			}
		}

		BCnProtocolAuthorizationLevel higherValueAuthorizationLevel;
		BCnProtocolAuthorizationLevel lowerValueAuthorizationLevel;
		if (BCnProtocolAuthorizationType.DISCOUNT.equals(aProtocolAuthorizationType)) {
			higherValueAuthorizationLevel = aProtocolAuthorizationLevelSuperior;
			lowerValueAuthorizationLevel = aProtocolAuthorizationLevelInferior;
		}
		else if (BCnProtocolAuthorizationType.MARGIN.equals(aProtocolAuthorizationType)) {
			higherValueAuthorizationLevel = aProtocolAuthorizationLevelInferior;
			lowerValueAuthorizationLevel = aProtocolAuthorizationLevelSuperior;
		}
		else {
			throw new IllegalStateException("Unsupported protocol authorization type [" + aProtocolAuthorizationType + "]");
		}

		BCcProtocolAuthorizationRestrictionEO higherProtocolAuthorizationRestrictionEO = aProtocolAuthorizationRestrictionMap.get(
				higherValueAuthorizationLevel);
		BCcProtocolAuthorizationRestrictionEO lowerProtocolAuthorizationRestrictionEO = aProtocolAuthorizationRestrictionMap.get(
				lowerValueAuthorizationLevel);

		if (higherProtocolAuthorizationRestrictionEO == null || lowerProtocolAuthorizationRestrictionEO == null) {
			return;
		}

		BigDecimal higherRestrictionValue = higherProtocolAuthorizationRestrictionEO.getRestrictionValue();
		BigDecimal lowerRestrictionValue = lowerProtocolAuthorizationRestrictionEO.getRestrictionValue();

		if (higherRestrictionValue == null || lowerRestrictionValue == null) {
			return;
		}

		if (lowerRestrictionValue.compareTo(higherRestrictionValue) >= 0) {
			aDiscountConflictCandidateSet.add(lowerProtocolAuthorizationRestrictionEO);
			aDiscountConflictCandidateSet.add(higherProtocolAuthorizationRestrictionEO);
		}
	}

	@Override
	public BCcDataId encodeProtocolAuthorizationRestrictionDataId(
			BCcDataId aProtocolAuthorizationRestrictionId,
			BCcDataId aProtocolAuthorizationCarModelId,
			BCcDataId aPromoCodeId,
			BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType) {

		BCcDataId protocolAuthorizationRestrictionId = BCsProtocolDaoUtils.encodeProtocolAuthorizationRestrictionDataId(
				aProtocolAuthorizationRestrictionId,
				aProtocolAuthorizationCarModelId,
				aPromoCodeId,
				aRestrictionValueType);

		return protocolAuthorizationRestrictionId;
	}

	@Override
	public BCiProtocolAuthorizationRestrictionDataId decodeProtocolAuthorizationRestrictionDataId(BCcDataId aProtocolAuthorizationRestrictionId) {

		BCcProtocolAuthorizationRestrictionDataId protocolAuthorizationRestrictionDataId = BCsProtocolDaoUtils.decodeProtocolAuthorizationRestrictionDataId(
				aProtocolAuthorizationRestrictionId,
				BCcProtocolAuthorizationRestrictionDataId::new);

		return protocolAuthorizationRestrictionDataId;
	}

	@Override
	public BCcDataId encodeProtocolAccountingDefinitionDataId(
			BCcDataId aProtocolAccountingDefinitionId,
			BCcDataId aPromoCodeId,
			BCcDataId aSubSubChannelId) {
		BCcDataId protocolAccountingDefinitionDataId = BCsProtocolDaoUtils.encodeProtocolAccountingDefinitionDataId(
				aProtocolAccountingDefinitionId,
				aPromoCodeId,
				aSubSubChannelId);
		return protocolAccountingDefinitionDataId;
	}

	@Override
	public BCiProtocolAccountingDefinitionDataId decodeProtocolAccountingDefinitionDataId(BCcDataId aProtocolAuthorizationRestrictionId) {
		BCcProtocolAccountingDefinitionDataId protocolAccountingDefinitionDataId = BCsProtocolDaoUtils.decodeProtocolAccountingDefinitionDataId(
				aProtocolAuthorizationRestrictionId,
				BCcProtocolAccountingDefinitionDataId::new);
		return protocolAccountingDefinitionDataId;
	}

	@Override
	public BCcDataId resolveProtocolOwner(BCcDataId aProtocolId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		BCcUserEO userEO = protocolHelper.resolveProtocolOwner(protocolEO);
		return userEO != null ? userEO.getUserId() : null;
	}

	@Override
	public void updateProtocolState(BCiDataModificationContext aModificationContext, BCcDataId aProtocolId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		protocolHelper.updateProtocolState(aModificationContext, protocolEO, BCsDateTimeUtils.createCurrentDate());
	}

	@Override
	public void updateCustomerProtocols(
			BCiDataModificationContext aModificationContext,
			BCcDataId aCustomerId,
			boolean aUpdateProtocolDealerAccesses) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		for (BCcProtocolEO protocolEO : customerEO.getProtocolCollection()) {
			updateCustomerOwnerForProtocol(protocolEO);
			updateProtocolCustomerSubsidiaryAccess(protocolEO);
			protocolHelper.updateProtocolState(aModificationContext, protocolEO, currentDate);

			if (aUpdateProtocolDealerAccesses && protocolEO.getProtocolState().isOpen()) {
				updateProtocolDealerAccesses(aModificationContext, protocolEO.getProtocolId());
			}
		}
		updateCustomerProtocolStatisticsList(customerEO, currentDate);
	}

	@Override
	public void updateCustomerProtocolStatistics(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		updateCustomerProtocolStatisticsList(customerEO, currentDate);
	}

	private void updateCustomerOwnerForProtocol(BCcProtocolEO aProtocolEO) {

		BCnProtocolState protocolState = aProtocolEO.getProtocolState();
		if (!protocolState.isReleased()) {
			return;
		}

		BCcCustomerEO customerEO = aProtocolEO.getCustomer();
		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();

		BCcSalesAreaEO defaultCustomerSalesAreaEO = null;
		BCcKamDistrictEO defaultKamDistrictEO = null;
		if (BCnCustomerCareType.DEALER.equals(customerEO.getCustomerCareType())) {
			BCcCustomerSalesAreaEO customerSalesAreaEO = customerEO.getCustomerSalesAreaCollection().stream()
					.filter(e -> BCsObjectUtils.objectsEqual(e.getMarketMandant(), protocolTypeEO.getMarketMandant()))
					.findFirst().orElse(null);

			if (customerSalesAreaEO != null && customerSalesAreaEO.getFinalSalesArea() != null
					&& customerSalesAreaEO.getFinalSalesArea().getResponsibleUser() != null) {
				return;
			}

			defaultCustomerSalesAreaEO = resolveDefaultCustomerSalesArea(customerEO, protocolTypeEO.getMarketMandant());
		}
		else if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerEO.getCustomerCareType())) {
			BCcKamDistrictEO kamDistrictEO = customerEO.getFinalKamDistrict();
			if (kamDistrictEO != null && kamDistrictEO.getResponsibleUser() != null) {
				return;
			}

			defaultKamDistrictEO = resolveDefaultKamDistrict(customerEO);
		}

		updateDefaultCustomerOwner(aProtocolEO, customerEO, defaultKamDistrictEO, defaultCustomerSalesAreaEO);
	}

	private BCcSalesAreaEO resolveDefaultCustomerSalesArea(BCcCustomerEO aCustomerEO, BCcMarketMandantEO aMarketMandantEO) {

		BCcSalesAreaEO customerSalesAreaEO = Stream.concat(
						Stream.of(aCustomerEO.getMasterCustomer()).filter(Objects::nonNull),
						aCustomerEO.getSlaveCustomerCollection().stream())
				.map(e -> e.getCustomerSalesAreaCollection().stream()
						.filter(aCustomerSalesAreaEO -> BCsObjectUtils.objectsEqual(aCustomerSalesAreaEO.getMarketMandant(), aMarketMandantEO))
						.findFirst())
				.filter(Optional::isPresent)
				.map(Optional::get)
				.map(BCcCustomerSalesAreaEO::getFinalSalesArea)
				.filter(Objects::nonNull)
				.filter(e -> e.getResponsibleUser() != null)
				.findFirst()
				.orElse(null);

		if (customerSalesAreaEO != null) {
			return customerSalesAreaEO;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		List<BCcSalesAreaEO> salesAreaList = systemDAO.getSalesAreaList(
				null,
				aMarketMandantEO.getMarketMandantId(),
				null,
				null,
				Set.of(BCnSalesAreaType.ZONE_MANAGER, BCnSalesAreaType.F2M),
				null,
				false,
				true,
				null,
				null,
				null,
				1);
		if (salesAreaList.isEmpty()) {
			return null;
		}

		return salesAreaList.get(0);
	}

	private BCcKamDistrictEO resolveDefaultKamDistrict(BCcCustomerEO aCustomerEO) {

		BCcKamDistrictEO kamDistrictEO = Stream.concat(
						Stream.of(aCustomerEO.getMasterCustomer()).filter(Objects::nonNull),
						aCustomerEO.getSlaveCustomerCollection().stream())
				.map(BCcCustomerEO::getFinalKamDistrict)
				.filter(e -> e != null && e.getResponsibleUser() != null)
				.findFirst().orElse(null);

		if (kamDistrictEO != null) {
			return kamDistrictEO;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		List<BCcKamDistrictEO> kamDistrictList = systemDAO.getKamDistrictList(null, aCustomerEO.getMarketId(), null, true, null, null, null, 1);

		if (kamDistrictList.isEmpty()) {
			return null;
		}

		return kamDistrictList.get(0);

	}

	private void updateProtocolCustomerSubsidiaryAccess(BCcProtocolEO aProtocolEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcCustomerEO customerEO = aProtocolEO.getCustomer();

		BCnProtocolState protocolState = aProtocolEO.getProtocolState();
		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();

		BCcSalesAreaEO salesAreaEO = null;
		BCcKamDistrictEO kamDistrictEO = null;
		if (protocolState.isReleased()) {
			if (BCnCustomerCareType.DEALER.equals(customerEO.getCustomerCareType())) {
				salesAreaEO = customerEO.getCustomerSalesAreaCollection().stream()
						.filter(e -> BCsObjectUtils.objectsEqual(e.getMarketMandant(), protocolTypeEO.getMarketMandant()))
						.map(BCcCustomerSalesAreaEO::getFinalSalesArea)
						.findFirst().orElse(null);
			}
			else if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerEO.getCustomerCareType())) {
				kamDistrictEO = customerEO.getFinalKamDistrict();
			}
		}
		List<BCcCustomerRelationEO> customerRelationList = customerDAO.getCustomerRelationList(
				null,
				customerEO.getCustomerId(),
				null,
				null,
				aProtocolEO.getValidSince(),
				aProtocolEO.getValidUntil(),
				BCnCustomerRelationKind.CUSTOMER_SUBSIDIARY);

		Map<BCcCustomerEO, BCcDateRange> customerRelationPeriodMap = customerRelationList.stream().collect(Collectors.toMap(
				BCcCustomerRelationEO::getSlaveCustomer,
				e -> BCcDateRange.of(e.getValidSince(), e.getValidUntil()),
				(aO, aO2) -> BCcDateRange.of(
						BCsCommonUtils.resolveMinValue(aO.getStartDate(), aO2.getStartDate()),
						BCsCommonUtils.resolveMaxValue(aO.getEndDate(), aO2.getEndDate()))));

		Map<BCcCustomerEO, BCcProtocolCustomerSubsidiaryAccessEO> accessMap = aProtocolEO.getProtocolCustomerSubsidiaryAccessCollection().stream()
				.collect(Collectors.toMap(BCcProtocolCustomerSubsidiaryAccessEO::getCustomer, e -> e));

		for (Map.Entry<BCcCustomerEO, BCcDateRange> customerRelationPeriodEntry : customerRelationPeriodMap.entrySet()) {

			BCcDateRange dateRange = customerRelationPeriodEntry.getValue();
			BCcCustomerEO slaveCustomerEO = customerRelationPeriodEntry.getKey();
			BCcProtocolCustomerSubsidiaryAccessEO protocolCustomerSubsidiaryAccessEO = accessMap.remove(slaveCustomerEO);

			if (protocolCustomerSubsidiaryAccessEO == null) {
				protocolCustomerSubsidiaryAccessEO = new BCcProtocolCustomerSubsidiaryAccessEO();
				protocolCustomerSubsidiaryAccessEO.setProtocol(aProtocolEO);
				protocolCustomerSubsidiaryAccessEO.setCustomer(slaveCustomerEO);
			}

			if (aProtocolEO.getValidSince().compareTo(dateRange.getStartDate()) >= 0) {
				protocolCustomerSubsidiaryAccessEO.setValidSince(null);
			}
			else {
				protocolCustomerSubsidiaryAccessEO.setValidSince(dateRange.getStartDate());
			}
			if (aProtocolEO.getValidUntil().compareTo(dateRange.getEndDate()) <= 0) {
				protocolCustomerSubsidiaryAccessEO.setValidUntil(null);
			}
			else {
				protocolCustomerSubsidiaryAccessEO.setValidUntil(dateRange.getEndDate());
			}

			if (protocolCustomerSubsidiaryAccessEO.getProtocolCustomerSubsidiaryAccessId() == null) {
				protocolDAO.insertProtocolCustomerSubsidiaryAccess(protocolCustomerSubsidiaryAccessEO);
			}

			if (kamDistrictEO != null || salesAreaEO != null) {
				updateDefaultCustomerOwner(aProtocolEO, slaveCustomerEO, kamDistrictEO, salesAreaEO);
			}
		}

		for (BCcProtocolCustomerSubsidiaryAccessEO protocolCustomerSubsidiaryAccessEO : accessMap.values()) {
			protocolDAO.deleteProtocolCustomerSubsidiaryAccess(protocolCustomerSubsidiaryAccessEO);
		}

	}

	private void updateDefaultCustomerOwner(
			BCcProtocolEO aProtocolEO,
			BCcCustomerEO aCustomerEO,
			BCcKamDistrictEO aKamDistrictEO,
			BCcSalesAreaEO aSalesAreaEO) {

		BCnProtocolState protocolState = aProtocolEO.getProtocolState();
		if (!protocolState.isReleased()) {
			return;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCnCustomerCareType customerCareType = aCustomerEO.getCustomerCareType();
		boolean customerChanged = false;
		if (BCnCustomerCareType.DEALER.equals(customerCareType)) {
			if (aSalesAreaEO != null) {

				BCcCustomerSalesAreaEO customerSaleAreaEO = aCustomerEO.getCustomerSalesAreaCollection().stream()
						.filter(e -> BCsObjectUtils.objectsEqual(e.getMarketMandant(), aSalesAreaEO.getMarketMandant()))
						.findAny()
						.orElse(null);

				if (customerSaleAreaEO == null) {
					customerChanged = true;

					customerSaleAreaEO = new BCcCustomerSalesAreaEO();
					customerSaleAreaEO.setCustomer(aCustomerEO);
					customerSaleAreaEO.setMarketMandant(aSalesAreaEO.getMarketMandant());
					customerSaleAreaEO.setPreferredSalesArea(aSalesAreaEO);

					customerDAO.insertCustomerSalesArea(customerSaleAreaEO);
				}
				else if (customerSaleAreaEO.getFinalSalesArea() == null
						|| customerSaleAreaEO.getFinalSalesArea().getResponsibleUser() == null) {
					customerChanged = true;

					customerSaleAreaEO.setPreferredSalesArea(aSalesAreaEO);
				}
			}
		}
		else if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType)) {
			if (aKamDistrictEO != null && (aCustomerEO.getFinalKamDistrict() == null
					|| aCustomerEO.getFinalKamDistrict().getResponsibleUser() == null)) {
				customerChanged = true;

				aCustomerEO.setPreferredKamDistrict(aKamDistrictEO);
			}
		}

		if (customerChanged) {
			externalSystemNotifier.notifyExternalSystem(BCnExternalSystemNotificationType.CUSTOMER_UPDATE, aCustomerEO.getCustomerId());
		}
	}

	private void updateCustomerProtocolStatisticsList(BCcCustomerEO aCustomerEO, Date aCurrentDate) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		Map<BCcMarketMandantEO, BCcProtocolEO> newLastProtocolMap = aCustomerEO.getProtocolCollection().stream()
				.filter(aProtocolEO -> BCnProtocolState.ACTIVE.equals(aProtocolEO.getProtocolState())
						|| BCnProtocolState.EXPIRED.equals(aProtocolEO.getProtocolState()))
				.collect(Collectors.groupingBy(
						aProtocolEO -> aProtocolEO.getProtocolBaseCondition().getProtocolType().getMarketMandant(),
						Collectors.collectingAndThen(
								Collectors.toList(),
								aProtocolList -> aProtocolList.stream()
										.max(Comparator.comparing(BCcProtocolEO::getValidUntil)
												.thenComparing(BCcProtocolEO::getProtocolId))
										.orElse(null))));

		Map<BCcMarketMandantEO, BCcCustomerProtocolStatisticsEO> customerProtocolStatisticsMap = aCustomerEO.getCustomerProtocolStatisticsCollection().stream()
				.collect(Collectors.toMap(
						BCcCustomerProtocolStatisticsEO::getMarketMandant,
						aCustomerProtocolStatisticsEO -> aCustomerProtocolStatisticsEO));

		for (Map.Entry<BCcMarketMandantEO, BCcProtocolEO> entry : newLastProtocolMap.entrySet()) {

			BCcCustomerProtocolStatisticsEO customerProtocolStatisticsEO = customerProtocolStatisticsMap.remove(entry.getKey());
			if (customerProtocolStatisticsEO == null) {
				customerProtocolStatisticsEO = new BCcCustomerProtocolStatisticsEO();
				customerProtocolStatisticsEO.setCustomer(aCustomerEO);
				customerProtocolStatisticsEO.setMarketMandant(entry.getKey());
			}

			updateCustomerProtocolStatisticsList(
					customerProtocolStatisticsEO,
					entry.getValue(),
					aCurrentDate);

			if (customerProtocolStatisticsEO.getCustomerProtocolStatisticsId() == null) {
				customerDAO.insertCustomerProtocolStatistics(customerProtocolStatisticsEO);
			}
		}

		customerProtocolStatisticsMap.values().forEach(customerDAO::deleteCustomerProtocolStatistics);
	}

	private void updateCustomerProtocolStatisticsList(
			BCcCustomerProtocolStatisticsEO aCustomerProtocolStatisticsEO,
			BCcProtocolEO aLastProtocolEO,
			Date aCurrentDate) {

		BCcMarketEO marketEO = aLastProtocolEO.getCustomer().getMarket();

		Integer protocolRemainingDaysThreshold = marketEO.getProtocolRemainingDaysThreshold();

		long remainingDays =
				BCsDateTimeUtils.dateDifference(aLastProtocolEO.getValidUntil(), BCsCommonUtils.normalizeValidUntil(aCurrentDate))
						/ BCsDateTimeUtils.MILLISECONDS_PER_DAY;

		Integer lastProtocolRemainingDays;
		if (Math.abs(remainingDays) <= protocolRemainingDaysThreshold) {
			lastProtocolRemainingDays = (int) remainingDays;
		}
		else {
			lastProtocolRemainingDays = null;
		}

		int expiredDays = (int) -remainingDays;

		aCustomerProtocolStatisticsEO.setLastProtocol(aLastProtocolEO);
		aCustomerProtocolStatisticsEO.setLastProtocolRemainingDays(lastProtocolRemainingDays);
		aCustomerProtocolStatisticsEO.setSuggestedCustomerType(expiredDays <= marketEO.getCustomerWithoutProtocolInDays()
				? BCnCustomerType.CUSTOMER
				: BCnCustomerType.FORMER_CUSTOMER);
	}

	@Override
	public void updateCustomerScoringReferenceProtocolRequestSolicitation(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCcProtocolRequestSolicitationEO scoringReferenceProtocolRequestSolicitationEO = customerEO.getScoringReferenceProtocolRequestSolicitation();
		if (scoringReferenceProtocolRequestSolicitationEO == null) {
			return;
		}

		BCcMarketEO marketEO = customerEO.getMarket();

		LocalDate changedAt = BCsCommonUtils.resolveLocalDate(scoringReferenceProtocolRequestSolicitationEO.getChangedAt());
		LocalDate expirationDate = changedAt.plusDays(marketEO.getScoringPointsValidityInDays());

		LocalDate currentDate = BCsCommonUtils.resolveLocalDate(BCsDateTimeUtils.createCurrentDate());
		if (expirationDate.isBefore(currentDate)) {
			customerEO.setScoringReferenceProtocolRequestSolicitation(null);
		}
	}

	@Override
	public void updateDealerProtocols(BCiDataModificationContext aModificationContext, BCcDataId aDealerId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcDealerEO dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);

		protocolHelper.updateDealerProtocols(aModificationContext, dealerEO);

	}

	@Override
	public void updateProtocolDealerAccesses(BCiDataModificationContext aModificationContext, BCcDataId aProtocolId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);
		BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();

		Date tomorrowDate = BCsCommonUtils.normalizeValidSince(BCsDateTimeUtils.createCurrentDate(), 1);
		if (BCnProtocolDealerAccessType.ACCESSIBLE_FOR_ALL_DEALERS.equals(protocolEO.getProtocolDealerAccessType())) {

			BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(protocolTypeEO.getMarketMandantId());

			boolean nonParticularProtocolDealerAccessSupported = BCnProtocolLevel.LOCAL.equals(protocolTypeEO.getProtocolLevel())
					&& systemConfigurationEO.isLocalProtocolAccessibleForAllDealers();

			if (!nonParticularProtocolDealerAccessSupported) {
				Set<BCcProtocolDealerAccessEO> protocolDealerAccessSet = protocolEO.getProtocolDealerAccessCollection().stream()
						.filter(e -> !resolveIsProtocolDealerAccessTerminated(e, tomorrowDate))
						.collect(Collectors.toSet());

				protocolDealerAccessSet.forEach(e -> protocolHelper.deleteProtocolDealerAccess(aModificationContext, e));
			}
			else {
				Map<BCcDealerEO, BCcProtocolDealerAccessEO> protocolDealerAccessMap = protocolEO.getProtocolDealerAccessCollection().stream()
						.collect(Collectors.toMap(BCcProtocolDealerAccessEO::getDealer, e -> e));

				List<BCcDealerEO> dealerList = dealerDAO.getDealerList(
						null,
						null,
						null,
						protocolTypeEO.getMarketMandantId(),
						null,
						null,
						null,
						null,
						null,
						null,
						true,
						null);

				for (BCcDealerEO dealerEO : dealerList) {

					BCcProtocolDealerAccessEO protocolDealerAccessEO = protocolDealerAccessMap.remove(dealerEO);
					if (protocolDealerAccessEO == null) {
						protocolDealerAccessEO = new BCcProtocolDealerAccessEO();

						protocolDealerAccessEO.setProtocol(protocolEO);
						protocolDealerAccessEO.setDealer(dealerEO);
					}

					boolean isChanged = updateValue(false, protocolDealerAccessEO.isDeleted(), protocolDealerAccessEO::setDeleted, false);
					isChanged = updateValue(
							false,
							protocolDealerAccessEO.isParticularDealer(),
							protocolDealerAccessEO::setParticularDealer,
							isChanged);
					isChanged = updateValue(null, protocolDealerAccessEO.getValidSince(), protocolDealerAccessEO::setValidSince, isChanged);
					isChanged = updateValue(null, protocolDealerAccessEO.getValidUntil(), protocolDealerAccessEO::setValidUntil, isChanged);

					if (protocolDealerAccessEO.getProtocolDealerAccessId() == null) {
						isChanged = true;
						protocolDAO.insertProtocolDealerAccess(protocolDealerAccessEO);
					}

					if (isChanged) {
						protocolHelper.insertProtocolDealerAccessHistory(aModificationContext, protocolDealerAccessEO);
						externalSystemNotifier.notifyExternalSystem(
								BCnExternalSystemNotificationType.PROTOCOL_DEALER_ACCESS_UPDATE,
								protocolDealerAccessEO.getProtocolDealerAccessId());
					}

				}
				protocolDealerAccessMap.values().stream()
						.filter(e -> !resolveIsProtocolDealerAccessTerminated(e, tomorrowDate))
						.forEach(e -> protocolHelper.deleteProtocolDealerAccess(aModificationContext, e));
			}

		}
		else if (BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS.equals(protocolEO.getProtocolDealerAccessType())) {
			Set<BCcProtocolDealerAccessEO> protocolDealerAccessSet = protocolEO.getProtocolDealerAccessCollection().stream()
					.filter(e -> !resolveIsProtocolDealerAccessTerminated(e, tomorrowDate))
					.filter(e -> !e.isParticularDealer())
					.collect(Collectors.toSet());

			protocolDealerAccessSet.forEach(e -> protocolHelper.deleteProtocolDealerAccess(aModificationContext, e));
		}
		else if (BCnProtocolDealerAccessType.NOT_ACCESSIBLE.equals(protocolEO.getProtocolDealerAccessType())) {
			Set<BCcProtocolDealerAccessEO> protocolDealerAccessSet = protocolEO.getProtocolDealerAccessCollection().stream()
					.filter(e -> !resolveIsProtocolDealerAccessTerminated(e, tomorrowDate)).collect(Collectors.toSet());

			protocolDealerAccessSet.forEach(e -> protocolHelper.deleteProtocolDealerAccess(aModificationContext, e));
		}
		else {
			throw new IllegalStateException("Unsupported dealer access type [" + protocolEO.getProtocolDealerAccessType() + "]");
		}
	}

	private boolean resolveIsProtocolDealerAccessTerminated(BCcProtocolDealerAccessEO aProtocolDealerAccessEO, Date aTerminatedAt) {
		if (aProtocolDealerAccessEO.isDeleted()) {
			return true;
		}
		return aProtocolDealerAccessEO.getValidUntil() != null && !aProtocolDealerAccessEO.getValidUntil().after(aTerminatedAt);
	}

	@Override
	public void generateProtocolHistory(BCcDataId aProtocolId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		protocolHelper.insertProtocolHistory(protocolEO, null, null);
	}

	@Override
	public void generateProtocolBenefitHistory(
			BCiDataModificationContext aModificationContext,
			BCcDataId aProtocolBenefitId,
			boolean aIsDeleted) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolBenefitEO protocolBenefitEO = protocolDAO.getProtocolBenefit(aProtocolBenefitId, LockMode.NONE);

		insertProtocolBenefitHistory(aModificationContext, protocolBenefitEO, null, aIsDeleted);
	}

	private void insertProtocolBenefitHistory(
			BCiDataModificationContext aModificationContext,
			BCcProtocolBenefitEO aProtocolBenefitEO,
			BCcProtocolRequestBenefitEO aProtocolRequestBenefitEO,
			boolean aIsDeleted) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcUserEO modificationUserEO = resolveModificationUser(aModificationContext);
		BCcProtocolEO protocolEO = aProtocolBenefitEO.getProtocol();

		BCcProtocolBenefitHistoryEO protocolBenefitHistoryEO = new BCcProtocolBenefitHistoryEO();
		protocolBenefitHistoryEO.setProtocolHistory(protocolHelper.resolveLastProtocolHistory(protocolEO));
		protocolBenefitHistoryEO.setProtocolBenefit(aProtocolBenefitEO);
		protocolBenefitHistoryEO.setProtocolRequestBenefit(aProtocolRequestBenefitEO);
		protocolBenefitHistoryEO.setBenefit(aProtocolBenefitEO.getBenefit());
		protocolBenefitHistoryEO.setBenefitName(aProtocolBenefitEO.getBenefitName());
		protocolBenefitHistoryEO.setDescription(aProtocolBenefitEO.getDescription());
		protocolBenefitHistoryEO.setDeleted(aIsDeleted);
		protocolBenefitHistoryEO.setChangedBy(modificationUserEO);
		protocolBenefitHistoryEO.setChangedAt(aModificationContext.getModificationDate());

		protocolDAO.insertProtocolBenefitHistory(protocolBenefitHistoryEO);

		protocolEO.setChangedBy(modificationUserEO);
		protocolEO.setChangedAt(aModificationContext.getModificationDate());
	}

	@Override
	public void generateProtocolDealerAccessHistory(
			BCiDataModificationContext aModificationContext,
			BCcDataId aProtocolDealerAccessId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolDealerAccessEO protocolDealerAccessEO = protocolDAO.getProtocolDealerAccess(aProtocolDealerAccessId, LockMode.NONE);

		protocolHelper.insertProtocolDealerAccessHistory(aModificationContext, protocolDealerAccessEO);
	}

	@Override
	public void generateProtocolLeaserHistory(BCiDataModificationContext aModificationContext, BCcDataId aProtocolLeaserId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolLeaserEO protocolLeaserEO = protocolDAO.getProtocolLeaser(aProtocolLeaserId, LockMode.NONE);
		insertProtocolLeaserHistory(aModificationContext, protocolLeaserEO);
	}

	private void insertProtocolLeaserHistory(BCiDataModificationContext aModificationContext, BCcProtocolLeaserEO aProtocolLeaserEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcUserEO modificationUserEO = resolveModificationUser(aModificationContext);
		BCcProtocolEO protocolEO = aProtocolLeaserEO.getProtocol();

		BCcProtocolLeaserHistoryEO protocolLeaserHistoryEO = new BCcProtocolLeaserHistoryEO();
		protocolLeaserHistoryEO.setProtocolHistory(protocolHelper.resolveLastProtocolHistory(protocolEO));
		protocolLeaserHistoryEO.setProtocolLeaser(aProtocolLeaserEO);
		protocolLeaserHistoryEO.setCustomer(aProtocolLeaserEO.getCustomerLeaser().getLeaserCustomer());
		protocolLeaserHistoryEO.setValidSince(aProtocolLeaserEO.getValidSince());
		protocolLeaserHistoryEO.setValidUntil(aProtocolLeaserEO.getValidUntil());
		protocolLeaserHistoryEO.setDeleted(aProtocolLeaserEO.isDeleted());
		protocolLeaserHistoryEO.setChangedBy(modificationUserEO);
		protocolLeaserHistoryEO.setChangedAt(aModificationContext.getModificationDate());

		protocolDAO.insertProtocolLeaserHistory(protocolLeaserHistoryEO);

		protocolEO.setChangedBy(modificationUserEO);
		protocolEO.setChangedAt(aModificationContext.getModificationDate());
	}

	@Override
	public void generateProtocolLeasers(BCiDataModificationContext aModificationContext, BCcDataId aProtocolId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		if (!protocolEO.getProtocolLeaserCollection().isEmpty()) {
			throw new IllegalArgumentException("The protocol already has protocol leasers!");
		}
		BCcCustomerEO customerEO = protocolEO.getCustomer();
		if (customerEO.isLeaser()) {
			return;
		}

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolEO.getProtocolBaseCondition();
		BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();

		Date validSince = protocolEO.getValidSince();
		Date validUntil = protocolEO.getValidUntil();

		resolveDefaultLeaserCustomerStream(customerEO, protocolBaseConditionEO, validSince).forEach(
				leaserCustomerEO -> {
					BCcCustomerLeaserEO customerLeaserEO = customerHelper.findOrCreateCustomerLeaser(
							customerEO,
							leaserCustomerEO,
							protocolTypeEO.getMarketMandant(),
							validSince,
							validUntil);
					if (customerLeaserEO.isDeleted() || validSince.before(customerLeaserEO.getValidSince())) {
						customerLeaserEO.setValidSince(validSince);
					}
					if (customerLeaserEO.isDeleted() || validUntil.after(customerLeaserEO.getValidUntil())) {
						customerLeaserEO.setValidUntil(validUntil);
					}
					customerLeaserEO.setDeleted(false);

					BCcProtocolLeaserEO protocolLeaserEO = new BCcProtocolLeaserEO();
					protocolLeaserEO.setProtocol(protocolEO);
					protocolLeaserEO.setCustomerLeaser(customerLeaserEO);
					protocolLeaserEO.setValidSince(null);
					protocolLeaserEO.setValidUntil(null);
					protocolLeaserEO.setDeleted(false);

					protocolDAO.insertProtocolLeaser(protocolLeaserEO);
					insertProtocolLeaserHistory(aModificationContext, protocolLeaserEO);
				}

		);
	}

	private Stream<BCcCustomerEO> resolveDefaultLeaserCustomerStream(
			BCcCustomerEO aCustomerEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			Date aReferenceDate) {

		if (aCustomerEO.isLeaser()) {
			return Stream.of();
		}

		Integer year = BCsDateTimeUtils.createYearOfDate(
				aReferenceDate,
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		List<BCcCustomerCarPoolProfileEO> customerCarPoolProfileList = aCustomerEO.getCustomerCarPoolProfileCollection().stream()
				.filter(aCustomerCarPoolProfileEO -> BCsObjectUtils.objectsEqual(aCustomerCarPoolProfileEO.getYear(), year))
				.collect(Collectors.toList());

		if (customerCarPoolProfileList.size() > 1) {
			throw new IllegalStateException("There should be max one customer car pool profile for given year");
		}

		Stream<BCcCustomerEO> customerCarPoolProfileLeaserStream;
		if (customerCarPoolProfileList.isEmpty()) {
			customerCarPoolProfileLeaserStream = Stream.of();
		}
		else {
			BCcCustomerCarPoolProfileEO customerCarPoolProfileEO = customerCarPoolProfileList.get(0);
			customerCarPoolProfileLeaserStream = customerCarPoolProfileEO.getCustomerCarPoolProfileLeaserCollection().stream()
					.map(BCcCustomerCarPoolProfileLeaserEO::getCustomer);
		}

		Stream<BCcCustomerEO> protocolBaseConditionLeaserStream = aProtocolBaseConditionEO.getProtocolBaseConditionLeaserCollection().stream()
				.map(BCcProtocolBaseConditionLeaserEO::getLeaserCustomer);

		return Stream.concat(customerCarPoolProfileLeaserStream, protocolBaseConditionLeaserStream).distinct()
				.filter(BCcCustomerEO::isLeaser);
	}

	@Override
	public BCnProtocolFinancingType resolveProtocolFinancingType(BCcDataId aProtocolId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		if (aProtocolId == null) {
			return resolveProtocolFinancingType(Collections.emptyList());
		}

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);
		List<BCcCustomerEO> leaserCustomerList = protocolEO.getProtocolLeaserCollection().stream().filter(e -> !e.isDeleted()).map(e -> e.getCustomerLeaser().getLeaserCustomer()).collect(
				Collectors.toList());

		BCnProtocolFinancingType protocolFinancingType = resolveProtocolFinancingType(leaserCustomerList);
		return protocolFinancingType;
	}

	@Override
	public BCnProtocolFinancingType resolveProtocolFinancingType(
			BCcDataId aCustomerId,
			BCcDataId aProtocolBaseConditionId,
			Date aReferenceDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);
		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		List<BCcCustomerEO> leaserCustomerList = resolveDefaultLeaserCustomerStream(
				customerEO,
				protocolBaseConditionEO,
				aReferenceDate)
				.collect(Collectors.toList());

		BCnProtocolFinancingType protocolFinancingType = resolveProtocolFinancingType(leaserCustomerList);
		return protocolFinancingType;
	}

	private BCnProtocolFinancingType resolveProtocolFinancingType(List<BCcCustomerEO> aLeaserCustomerList) {

		if (aLeaserCustomerList.isEmpty()) {
			return BCnProtocolFinancingType.CASH_PROTOCOL;
		}
		else {
			boolean allCaptive = true;
			boolean noneCaptive = true;

			for (BCcCustomerEO customerEO : aLeaserCustomerList) {
				boolean captive = BCnCustomerLeaserType.CAPTIVE.equals(customerEO.getLeaserType());
				allCaptive = allCaptive && captive;
				noneCaptive = noneCaptive && !captive;
			}

			if (allCaptive) {
				return BCnProtocolFinancingType.F2M_PROTOCOL;
			}
			else if (noneCaptive) {
				return BCnProtocolFinancingType.CASH_PROTOCOL;
			}
			else {
				return BCnProtocolFinancingType.CAN_BE_F2M_PROTOCOL;
			}
		}

	}

	@Override
	public void deleteProtocolPendingTransactions(BCcDataId aProtocolId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		/* Delete the pending transactions */
		List<BCcProtocolTransactionEO> protocolTransactionList = protocolDAO.getProtocolTransactionList(aProtocolId);
		if (!protocolTransactionList.isEmpty()) {
			for (BCcProtocolTransactionEO protocolTransactionEO : protocolTransactionList) {
				systemDAO.deleteTransaction(protocolTransactionEO.getTransaction());
			}
			systemDAO.flush();
		}
	}

	@Override
	public boolean validateProtocolOverlapping(BCcDataId aCustomerId, BCcDataId aOtherCustomerId, Date aValidSince, Date aValidUntil) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCnProtocolState[] openStates = BCnProtocolState.getOpenStates();

		List<BCcProtocolEO> protocolList = protocolDAO.getProtocolList(
				null,
				null,
				null,
				aCustomerId,
				null,
				null,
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
				null,
				null,
				null,
				null,
				null,
				null,
				openStates);
		if (protocolList.isEmpty()) {
			return true;
		}

		Set<BCcDataId> promoCodeIdSet = protocolList.stream()
				.flatMap(aProtocolEO -> aProtocolEO.getProtocolPromoCodeCollection().stream().map(e -> e.getPromoCode().getPromoCodeId()))
				.collect(Collectors.toSet());

		List<BCcProtocolEO> otherProtocolList = protocolDAO.getProtocolList(
				null,
				null,
				null,
				aOtherCustomerId,
				null,
				null,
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
				promoCodeIdSet,
				null,
				null,
				null,
				null,
				null,
				openStates);

		return otherProtocolList.isEmpty();
	}

	@Override
	public boolean updateProtocolPromoCodeList(
			BCcDataId aProtocolId,
			List<BCcDataId> aPromoCodeIdList,
			Date aOldValidSince,
			Date aOldValidUntil) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		if (aPromoCodeIdList.isEmpty()) {
			throw new IllegalArgumentException("There has to be at least one promo code defined!");
		}

		/* Additional validation is done before in the validateProtocolDatesAndPromoCodes */

		Date validSince = protocolEO.getValidSince();
		Date validUntil = protocolEO.getValidUntil();

		boolean validPeriodChanged =
				!BCsObjectUtils.objectsEqual(validSince, aOldValidSince) || !BCsObjectUtils.objectsEqual(validUntil, aOldValidUntil);

		Map<BCcDataId, BCcProtocolPromoCodeEO> protocolPromoCodeMap =
				protocolEO.getProtocolPromoCodeCollection().stream()
						.collect(Collectors.toMap(
								aProtocolPromoCodeEO -> aProtocolPromoCodeEO.getPromoCode().getPromoCodeId(),
								aProtocolPromoCodeEO -> aProtocolPromoCodeEO));

		boolean changed = false;

		for (BCcDataId promoCodeId : aPromoCodeIdList) {
			BCcProtocolPromoCodeEO protocolPromoCodeEO = protocolPromoCodeMap.remove(promoCodeId);
			if (protocolPromoCodeEO == null) {

				BCcPromoCodeEO promoCodeEO = protocolDAO.getPromoCode(promoCodeId, LockMode.NONE);
				protocolPromoCodeEO = new BCcProtocolPromoCodeEO();
				protocolPromoCodeEO.setProtocol(protocolEO);
				protocolPromoCodeEO.setPromoCode(promoCodeEO);
				protocolDAO.insertProtocolPromoCode(protocolPromoCodeEO);
				changed = true;

				externalSystemNotifier.notifyExternalSystem(
						BCnExternalSystemNotificationType.PROTOCOL_PROMO_CODE_UPDATE,
						protocolPromoCodeEO.getProtocolPromoCodeId());
			}
			else if (validPeriodChanged) {
				externalSystemNotifier.notifyExternalSystem(
						BCnExternalSystemNotificationType.PROTOCOL_PROMO_CODE_UPDATE,
						protocolPromoCodeEO.getProtocolPromoCodeId());
			}
		}

		if (!protocolPromoCodeMap.isEmpty()) {
			for (BCcProtocolPromoCodeEO protocolPromoCodeEO : protocolPromoCodeMap.values()) {
				/* it should not be possible to delete already exported promo code */
				protocolDAO.deleteProtocolPromoCode(protocolPromoCodeEO);
			}
			changed = true;
		}

		return changed;
	}

	@Override
	public void updateProtocolValidityDependantData(
			BCiDataModificationContext aModificationContext,
			BCcDataId aProtocolId,
			BCnProtocolState aOriginalProtocolState,
			Date aOriginalValidSince,
			Date aOriginalValidUntil) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		updateProtocolCarModelList(aModificationContext, protocolEO, aOriginalProtocolState, aOriginalValidSince, aOriginalValidUntil);
		updateProtocolLeaserList(protocolEO, aOriginalValidSince, aOriginalValidUntil);
		updateProtocolDealerAccessList(protocolEO, aOriginalValidSince, aOriginalValidUntil);

	}

	private void updateProtocolCarModelList(
			BCiDataModificationContext aModificationContext,
			BCcProtocolEO aProtocolEO,
			BCnProtocolState aOriginalProtocolState,
			Date aOldValidSince,
			Date aOldValidUntil) {

		Date validSince = aProtocolEO.getValidSince();
		Date validUntil = aProtocolEO.getValidUntil();

		if (BCsObjectUtils.objectsEqual(validSince, aOldValidSince) && BCsObjectUtils.objectsEqual(validUntil, aOldValidUntil)) {
			return;
		}

		Collection<BCcProtocolCarModelEO> protocolCarModelCollection = aProtocolEO.getProtocolCarModelCollection();
		for (BCcProtocolCarModelEO protocolCarModelEO : protocolCarModelCollection) {
			if (protocolCarModelEO.isDeleted()) {
				continue;
			}

			Date carModelValidSince = resolveProtocolDataValidSince(protocolCarModelEO.getValidSince(), validSince, aOldValidSince);
			Date carModelValidUntil = resolveProtocolDataValidUntil(protocolCarModelEO.getValidUntil(), validUntil, aOldValidUntil);

			if (BCsObjectUtils.objectsEqual(carModelValidSince, protocolCarModelEO.getValidSince())
					&& BCsObjectUtils.objectsEqual(carModelValidUntil, protocolCarModelEO.getValidUntil())) {
				continue;
			}

			if (carModelValidSince.after(carModelValidUntil) || carModelValidUntil.before(carModelValidSince)) {
				protocolCarModelEO.setDeleted(true);
			}
			else {
				boolean profleetsInconsistency = protocolCarModelEO.isProfleetsInconsistency();
				if (!profleetsInconsistency && aOldValidSince != null && aOldValidUntil != null) {
					Date currentDate = BCsDateTimeUtils.createCurrentDate();
					if (BCnProtocolState.ACTIVE.equals(aOriginalProtocolState)
							|| BCnProtocolState.RELEASED.equals(aOriginalProtocolState)
							|| BCnProtocolState.EXPIRED.equals(aOriginalProtocolState)) {

						if (!aOldValidUntil.before(currentDate) && !carModelValidUntil.after(currentDate)) {
							profleetsInconsistency = true;
						}
						else if ((carModelValidSince.after(currentDate) || !aOldValidSince.after(currentDate))
								&& !BCsObjectUtils.objectsEqual(aOldValidSince, carModelValidSince)) {
							profleetsInconsistency = true;
						}
					}
				}

				Date protocolBaseConditionReferenceDate = carModelValidSince;
				boolean fleetSalesInconsistency = false;
				BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolCarModelEO.getProtocolBaseConditionCarModel().getProtocolBaseCondition();
				if (!BCsCommonUtils.resolveIsInDateRange(
						BCcDateRange.of(protocolBaseConditionEO.getValidSince(), protocolBaseConditionEO.getValidUntil()),
						carModelValidSince)) {
					protocolBaseConditionReferenceDate = protocolBaseConditionEO.getValidSince();
					fleetSalesInconsistency = true;
				}

				protocolCarModelEO.setProtocolBaseConditionReferenceDate(protocolBaseConditionReferenceDate);
				protocolCarModelEO.setValidSince(carModelValidSince);
				protocolCarModelEO.setValidUntil(carModelValidUntil);
				protocolCarModelEO.setFleetSalesInconsistency(fleetSalesInconsistency);
				protocolCarModelEO.setProfleetsInconsistency(profleetsInconsistency);
			}

			generateProtocolCarModelHistory(aModificationContext, protocolCarModelEO.getProtocolCarModelId());

			externalSystemNotifier.notifyExternalSystem(
					BCnExternalSystemNotificationType.PROTOCOL_CAR_MODEL_UPDATE,
					protocolCarModelEO.getProtocolCarModelId());
		}
	}

	private void updateProtocolLeaserList(
			BCcProtocolEO aProtocolEO,
			Date aOldValidSince,
			Date aOldValidUntil) {

		Date validSince = aProtocolEO.getValidSince();
		Date validUntil = aProtocolEO.getValidUntil();

		if (BCsObjectUtils.objectsEqual(validSince, aOldValidSince) && BCsObjectUtils.objectsEqual(validUntil, aOldValidUntil)) {
			return;
		}

		Collection<BCcProtocolLeaserEO> protocolLeaserCollection = aProtocolEO.getProtocolLeaserCollection();
		for (BCcProtocolLeaserEO protocolLeaserEO : protocolLeaserCollection) {
			if (protocolLeaserEO.getValidSince() == null || protocolLeaserEO.getValidUntil() == null) {
				customerHelper.recalculateCustomerLeaserData(protocolLeaserEO.getCustomerLeaser());
				externalSystemNotifier.notifyExternalSystem(
						BCnExternalSystemNotificationType.PROTOCOL_LEASER_UPDATE,
						protocolLeaserEO.getProtocolLeaserId());
			}
		}
	}

	private void updateProtocolDealerAccessList(BCcProtocolEO aProtocolEO, Date aOldValidSince, Date aOldValidUntil) {

		Date validSince = aProtocolEO.getValidSince();
		Date validUntil = aProtocolEO.getValidUntil();

		if (BCsObjectUtils.objectsEqual(validSince, aOldValidSince) && BCsObjectUtils.objectsEqual(validUntil, aOldValidUntil)) {
			return;
		}

		/* HPTASK roman.kunovsky 04.10.2021 21:19 isLocalProtocolAccessibleForAllDealers */
		Collection<BCcProtocolDealerAccessEO> protocolDealerAccessCollection = aProtocolEO.getProtocolDealerAccessCollection();
		for (BCcProtocolDealerAccessEO protocolDealerAccessEO : protocolDealerAccessCollection) {
			if (protocolDealerAccessEO.getValidSince() == null || protocolDealerAccessEO.getValidUntil() == null) {
				externalSystemNotifier.notifyExternalSystem(
						BCnExternalSystemNotificationType.PROTOCOL_DEALER_ACCESS_UPDATE,
						protocolDealerAccessEO.getProtocolDealerAccessId());
			}
		}
	}

	private Date resolveProtocolDataValidSince(Date aProtocolDataValidSince, Date aNewValidSince, Date aOldValidSince) {

		if (BCsObjectUtils.objectsEqual(aProtocolDataValidSince, aOldValidSince) || aProtocolDataValidSince.before(aNewValidSince)) {
			return aNewValidSince;
		}
		else {
			return aProtocolDataValidSince;
		}
	}

	private Date resolveProtocolDataValidUntil(Date aProtocolDataValidUntil, Date aNewValidUntil, Date aOldValidUntil) {

		if (BCsObjectUtils.objectsEqual(aProtocolDataValidUntil, aOldValidUntil) || aProtocolDataValidUntil.after(aNewValidUntil)) {
			return aNewValidUntil;
		}
		else {
			return aProtocolDataValidUntil;
		}
	}

	@Override
	public String resolveProtocolLeaserTcoCode(BCcDataId aProtocolId, BCcDataId aCustomerId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		BCnMandantType mandantType = protocolEO.getMandant().getMandant().getMandantType();
		if (!BCnMandantType.FCA.equals(mandantType)) {
			return null;
		}

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolEO.getProtocolBaseCondition();
		BCnProtocolBaseConditionTcoUsageType tcoUsageType = protocolBaseConditionEO.getTcoUsageType();
		if (BCnProtocolBaseConditionTcoUsageType.PROTOCOL_BASE_CONDITION.equals(tcoUsageType)) {
			return protocolEO.getTcoCode();
		}

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		return customerEO.getTcoCode();
	}

	@Override
	public String generateProtocolCarModelCode(BCcDataId aProtocolId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		String protocolCarModelCode = generateProtocolCarModelCode(protocolEO);
		return protocolCarModelCode;
	}

	private String generateProtocolCarModelCode(BCcProtocolEO aProtocolEO) {

		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();

		BCcMonthYear monthYear = BCsDateTimeUtils.createMonthYearOfDate(
				aProtocolEO.getValidSince(),
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		String protocolCarModelCode = getBusinessCodeGeneratorProvider().generateProtocolCarModelCode(
				protocolTypeEO.getMarketMandant().getMarketMandantId(),
				monthYear.getYear(),
				monthYear.getMonth());

		return protocolCarModelCode;
	}

	@Override
	public void generateProtocolCarModelHistory(BCiDataModificationContext aModificationContext, BCcDataId aProtocolCarModelId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolCarModelEO protocolCarModelEO = protocolDAO.getProtocolCarModel(aProtocolCarModelId, LockMode.NONE);

		insertProtocolCarModelHistory(aModificationContext, protocolCarModelEO, null);
	}

	private void insertProtocolCarModelHistory(
			BCiDataModificationContext aModificationContext,
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcUserEO modificationUserEO = resolveModificationUser(aModificationContext);

		BCcProtocolEO protocolEO = aProtocolCarModelEO.getProtocol();

		BCcProtocolCarModelHistoryEO protocolCarModelHistoryEO = new BCcProtocolCarModelHistoryEO();
		protocolCarModelHistoryEO.setProtocolHistory(protocolHelper.resolveLastProtocolHistory(protocolEO));
		protocolCarModelHistoryEO.setProtocolCarModel(aProtocolCarModelEO);
		protocolCarModelHistoryEO.setProtocolBaseConditionCarModel(aProtocolCarModelEO.getProtocolBaseConditionCarModel());
		protocolCarModelHistoryEO.setProtocolRequestCarModel(aProtocolRequestCarModelEO);
		protocolCarModelHistoryEO.setProtocolBaseConditionReferenceDate(aProtocolCarModelEO.getProtocolBaseConditionReferenceDate());
		protocolCarModelHistoryEO.setValidSince(aProtocolCarModelEO.getValidSince());
		protocolCarModelHistoryEO.setValidUntil(aProtocolCarModelEO.getValidUntil());
		protocolCarModelHistoryEO.setCarCount(aProtocolCarModelEO.getCarCount());
		protocolCarModelHistoryEO.setDiscount(aProtocolCarModelEO.getDiscount());
		protocolCarModelHistoryEO.setDiscountType(aProtocolCarModelEO.getDiscountType());
		protocolCarModelHistoryEO.setDealerRestMargin(aProtocolCarModelEO.getDealerRestMargin());
		protocolCarModelHistoryEO.setDealerRestMarginAmount(aProtocolCarModelEO.getDealerRestMarginAmount());
		protocolCarModelHistoryEO.setCarModelComment(aProtocolCarModelEO.getCarModelComment());
		protocolCarModelHistoryEO.setPremiumComment(aProtocolCarModelEO.getPremiumComment());
		protocolCarModelHistoryEO.setFleetSalesInconsistency(aProtocolCarModelEO.isFleetSalesInconsistency());
		protocolCarModelHistoryEO.setProfleetsInconsistency(aProtocolCarModelEO.isProfleetsInconsistency());
		protocolCarModelHistoryEO.setDeleted(aProtocolCarModelEO.isDeleted());
		protocolCarModelHistoryEO.setDeletedInProtocolRequest(aProtocolCarModelEO.getDeletedInProtocolRequest());
		protocolCarModelHistoryEO.setChangedBy(modificationUserEO);
		protocolCarModelHistoryEO.setChangedAt(aModificationContext.getModificationDate());

		protocolDAO.insertProtocolCarModelHistory(protocolCarModelHistoryEO);

		protocolEO.setChangedBy(modificationUserEO);
		protocolEO.setChangedAt(aModificationContext.getModificationDate());
	}

	@Override
	public void deleteProtocolCarModel(BCiDataModificationContext aModificationContext, BCcDataId aProtocolCarModelId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolCarModelEO protocolCarModelEO = protocolDAO.getProtocolCarModel(aProtocolCarModelId, LockMode.NONE);

		deleteProtocolCarModel(aModificationContext, protocolCarModelEO, null, false);
	}

	private void deleteProtocolCarModel(
			BCiDataModificationContext aModificationContext,
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			boolean aNotifyExternalSystems) {

		deleteProtocolCarModel(aProtocolCarModelEO, aProtocolRequestCarModelEO);

		insertProtocolCarModelHistory(aModificationContext, aProtocolCarModelEO, aProtocolRequestCarModelEO);

		if (aNotifyExternalSystems) {
			externalSystemNotifier.notifyExternalSystem(
					BCnExternalSystemNotificationType.PROTOCOL_CAR_MODEL_UPDATE,
					aProtocolCarModelEO.getProtocolCarModelId());
		}
	}

	private void deleteProtocolCarModel(
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO) {

		aProtocolCarModelEO.setDeleted(true);
		if (aProtocolRequestCarModelEO != null) {
			aProtocolCarModelEO.setDeletedInProtocolRequest(aProtocolRequestCarModelEO.getProtocolRequest());
		}
	}

	@Override
	public void generateProtocolCarModels(BCiDataModificationContext aModificationContext, BCcDataId aProtocolId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);
		if (!protocolEO.getProtocolCarModelCollection().isEmpty()) {
			throw new IllegalArgumentException("Protocol has already car models!");
		}

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolEO.getProtocolBaseCondition();
		BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();

		boolean carCountRequired = protocolTypeEO.isCarCountRequired();

		generateDefaultProtocolCarModelData(
				protocolEO,
				protocolBaseConditionEO,
				carCountRequired ? 1 : null,
				(aProtocolBaseConditionCarModelEO, aProtocolCarModelCode, aCarCount, aDiscount, aDealerRestMargin, aDealerRestMarginAmount, aDiscountType, aCarModelVersionEO, aCarModelOptionCollection) -> {

					if (aDiscount == null) {
						return;
					}

					BCcProtocolCarModelEO protocolCarModelEO = new BCcProtocolCarModelEO();
					protocolCarModelEO.setProtocol(protocolEO);
					protocolCarModelEO.setProtocolBaseConditionCarModel(aProtocolBaseConditionCarModelEO);
					protocolCarModelEO.setProfitabilityStudyCarModel(null);
					protocolCarModelEO.setProtocolCarModelCode(aProtocolCarModelCode);
					protocolCarModelEO.setProtocolBaseConditionReferenceDate(protocolEO.getValidSince());
					protocolCarModelEO.setValidSince(protocolEO.getValidSince());
					protocolCarModelEO.setValidUntil(protocolEO.getValidUntil());
					protocolCarModelEO.setCarCount(aCarCount);
					protocolCarModelEO.setDiscount(aDiscount);
					protocolCarModelEO.setDiscountType(aDiscountType);
					protocolCarModelEO.setDealerRestMargin(aDealerRestMargin);
					protocolCarModelEO.setDealerRestMarginAmount(aDealerRestMarginAmount);
					protocolCarModelEO.setCarModelComment(null);
					protocolCarModelEO.setPremiumComment(null);
					protocolCarModelEO.setFleetSalesInconsistency(false);
					protocolCarModelEO.setProfleetsInconsistency(false);
					protocolCarModelEO.setDeleted(false);
					protocolCarModelEO.setDeletedInProtocolRequest(null);

					protocolDAO.insertProtocolCarModel(protocolCarModelEO);

					insertProtocolCarModelHistory(aModificationContext, protocolCarModelEO, null);

					if (aCarModelVersionEO != null) {
						BCcProtocolCarModelVersionEO protocolCarModelVersionEO = new BCcProtocolCarModelVersionEO();
						protocolCarModelVersionEO.setProtocolCarModel(protocolCarModelEO);
						protocolCarModelVersionEO.setCarModelVersion(aCarModelVersionEO);
						protocolCarModelVersionEO.setSelected(true);
						protocolCarModelVersionEO.setCarCount(aCarCount);

						protocolDAO.insertProtocolCarModelVersion(protocolCarModelVersionEO);
					}

					for (Pair<BCcCarModelOptionEO, BigDecimal> modelOptionData : aCarModelOptionCollection) {

						BCcProtocolCarModelOptionEO protocolCarModelOptionEO = new BCcProtocolCarModelOptionEO();
						protocolCarModelOptionEO.setProtocolCarModel(protocolCarModelEO);
						protocolCarModelOptionEO.setCarModelOption(modelOptionData.getKey());
						protocolCarModelOptionEO.setSelected(true);
						protocolCarModelOptionEO.setDiscount(modelOptionData.getValue());
						protocolCarModelOptionEO.setDiscountAmount(null);

						protocolDAO.insertProtocolCarModelOption(protocolCarModelOptionEO);
					}
				}
		);
	}

	@Override
	public void initializeProtocolCarModelTransaction(BCcDataId aProtocolId, BCcDataId aTransactionId, boolean aGenerateCarModels) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);
		BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.NONE);

		List<BCiProtocolPeriod> protocolPeriodList = getProtocolPeriodList(protocolEO.getProtocolId());
		if (aGenerateCarModels && protocolPeriodList.size() > 1) {
			throw new IllegalArgumentException("The protocol already contains car models!");
		}

		BCiProtocolPeriod protocolPeriod = protocolPeriodList.stream()
				.sorted(Comparator.comparing(BCiProtocolPeriod::getValidSince).reversed())
				.filter(e -> {
					BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
							protocolTypeEO.getProtocolTypeId(),
							e.getValidSince());
					return protocolBaseConditionEO != null;
				})
				.findFirst()
				.orElseThrow(() -> new IllegalStateException("Invalid periods!"));

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
				protocolTypeEO.getProtocolTypeId(),
				protocolPeriod.getValidSince());

		if (protocolBaseConditionEO == null) {
			throw new IllegalStateException("Invalid period! No base conditions...");
		}

		BCnProtocolCreationStrategy protocolCreationStrategy = protocolTypeEO.getProtocolCreationStrategy();
		boolean generateDefaultCarModels =
				aGenerateCarModels && BCnProtocolCreationStrategy.GENERATE_ALL_CAR_MODELS.equals(protocolCreationStrategy);

		BCcProtocolTransactionEO protocolTransactionEO = new BCcProtocolTransactionEO();
		protocolTransactionEO.setProtocol(protocolEO);
		protocolTransactionEO.setProtocolBaseCondition(protocolBaseConditionEO);
		protocolTransactionEO.setTransaction(transactionEO);
		protocolTransactionEO.setNewProtocol(generateDefaultCarModels);
		protocolTransactionEO.setValidSince(protocolPeriod.getValidSince());
		protocolTransactionEO.setValidUntil(protocolPeriod.getValidUntil());
		protocolTransactionEO.setCurrentProfitabilityStudyValid(false);
		protocolTransactionEO.setOriginalChangeTimestamp(protocolEO.getChangeTimestamp());

		protocolDAO.insertProtocolTransaction(protocolTransactionEO);

		if (generateDefaultCarModels) {
			generateDefaultProtocolCarModelData(
					protocolEO,
					protocolBaseConditionEO,
					null,
					(aProtocolBaseConditionCarModelEO, aProtocolCarModelCode, aCarCount, aDiscount, aDealerMargin, aDealerMarginAmount, aDiscountType, aCarModelVersionEO, aCarModelOptionCollection) -> {

						BCcProtocolCarModelTransactionEO protocolCarModelTransactionEO = new BCcProtocolCarModelTransactionEO();
						protocolCarModelTransactionEO.setProtocol(protocolEO);
						protocolCarModelTransactionEO.setProtocolBaseConditionCarModel(aProtocolBaseConditionCarModelEO);
						protocolCarModelTransactionEO.setProtocolCarModel(null);
						protocolCarModelTransactionEO.setTransaction(transactionEO);
						protocolCarModelTransactionEO.setProtocolCarModelCode(aProtocolCarModelCode);
						protocolCarModelTransactionEO.setValidSince(protocolTransactionEO.getValidSince());
						protocolCarModelTransactionEO.setValidUntil(protocolTransactionEO.getValidUntil());
						protocolCarModelTransactionEO.setCarCount(aCarCount);
						protocolCarModelTransactionEO.setDiscount(aDiscount);
						protocolCarModelTransactionEO.setDiscountType(aDiscountType);
						protocolCarModelTransactionEO.setDealerRestMargin(aDealerMargin);
						protocolCarModelTransactionEO.setDealerRestMarginAmount(aDealerMarginAmount);
						protocolCarModelTransactionEO.setCarModelComment(null);
						protocolCarModelTransactionEO.setPremiumComment(null);
						protocolCarModelTransactionEO.setDeleted(false);
						protocolCarModelTransactionEO.setOriginalChangeDate(null);

						protocolDAO.insertProtocolCarModelTransaction(protocolCarModelTransactionEO);

						if (aCarModelVersionEO != null) {
							BCcProtocolCarModelVersionTransactionEO protocolCarModelVersionTransactionEO = new BCcProtocolCarModelVersionTransactionEO();
							protocolCarModelVersionTransactionEO.setProtocolCarModelTransaction(protocolCarModelTransactionEO);
							protocolCarModelVersionTransactionEO.setCarModelVersion(aCarModelVersionEO);
							protocolCarModelVersionTransactionEO.setTransaction(transactionEO);
							protocolCarModelVersionTransactionEO.setSelected(true);
							protocolCarModelVersionTransactionEO.setCarCount(aCarCount != null ? aCarCount : 0);

							protocolDAO.insertProtocolCarModelVersionTransaction(protocolCarModelVersionTransactionEO);
						}

						for (Pair<BCcCarModelOptionEO, BigDecimal> modelOptionData : aCarModelOptionCollection) {

							BCcProtocolCarModelOptionTransactionEO protocolCarModelOptionTransactionEO = new BCcProtocolCarModelOptionTransactionEO();
							protocolCarModelOptionTransactionEO.setProtocolCarModelTransaction(protocolCarModelTransactionEO);
							protocolCarModelOptionTransactionEO.setCarModelOption(modelOptionData.getKey());
							protocolCarModelOptionTransactionEO.setTransaction(transactionEO);
							protocolCarModelOptionTransactionEO.setSelected(true);
							protocolCarModelOptionTransactionEO.setDiscount(modelOptionData.getValue());

							protocolDAO.insertProtocolCarModelOptionTransaction(protocolCarModelOptionTransactionEO);
						}
					});
		}
	}

	private void generateDefaultProtocolCarModelData(
			BCcProtocolEO aProtocolEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			Integer aDefaultCarCount,
			BCiDefaultProtocolCarModelDataCreator aProtocolCarModelDataCreator) {

		Set<BCcProtocolBaseConditionCarModelEO> existingProtocolBaseConditionCarModelSet = aProtocolEO.getProtocolCarModelCollection().stream()
				.map(BCcProtocolCarModelEO::getProtocolBaseConditionCarModel)
				.collect(Collectors.toSet());

		BCcProtocolTypeEO protocolTypeEO = aProtocolBaseConditionEO.getProtocolType();
		boolean carCountRequired = protocolTypeEO.isCarCountRequired();

		Map<BCcExternalCarModelOptionEO, BigDecimal> defaultOptionDiscountMap = aProtocolBaseConditionEO.getProtocolBaseConditionOptionCollection().stream().filter(
				e -> e.getDiscount() != null).collect(Collectors.toMap(
				BCcProtocolBaseConditionOptionEO::getExternalCarModelOption,
				BCcProtocolBaseConditionOptionEO::getDiscount));

		List<BCcProtocolBaseConditionCarModelEO> protocolBaseConditionCarModelCollection = aProtocolBaseConditionEO.getProtocolBaseConditionCarModelCollection();
		for (BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO : protocolBaseConditionCarModelCollection) {

			if (protocolBaseConditionCarModelEO.getProtocol() != null) {
				continue;
			}

			if (existingProtocolBaseConditionCarModelSet.contains(protocolBaseConditionCarModelEO)) {
				continue;
			}

			BigDecimal discount;
			BigDecimal dealerMargin;
			BigDecimal dealerMarginAmount;
			if (carCountRequired && aDefaultCarCount == null) {
				discount = null;
				dealerMargin = null;
				dealerMarginAmount = null;
			}
			else {
				discount = protocolBaseConditionCarModelEO.getDefaultDiscount();
				dealerMargin = protocolBaseConditionCarModelEO.getDefaultDealerRestMargin();
				dealerMarginAmount = protocolBaseConditionCarModelEO.getDefaultDealerRestMarginAmount();
			}

			String protocolCarModelCode = generateProtocolCarModelCode(aProtocolEO);
			BCcCarModelVersionEO carModelVersionEO = resolveDefaultCarModelVersion(protocolBaseConditionCarModelEO);
			BCnDiscountType defaultDiscountType = aProtocolBaseConditionEO.getDefaultDiscountType();

			List<Pair<BCcCarModelOptionEO, BigDecimal>> carModelOptionList = protocolBaseConditionCarModelEO.getCarModel().getCarModelOptionCollection().stream()
					.filter(e -> defaultOptionDiscountMap.containsKey(e.getExternalCarModelOption()))
					.map(e -> Pair.of(e, defaultOptionDiscountMap.get(e.getExternalCarModelOption())))
					.collect(Collectors.toList());

			aProtocolCarModelDataCreator.createProtocolCarModelData(
					protocolBaseConditionCarModelEO,
					protocolCarModelCode,
					aDefaultCarCount,
					discount,
					dealerMargin,
					dealerMarginAmount,
					defaultDiscountType,
					carModelVersionEO,
					carModelOptionList);
		}

	}

	private interface BCiDefaultProtocolCarModelDataCreator {

		void createProtocolCarModelData(
				BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
				String aProtocolCarModelCode,
				Integer aCarCount,
				BigDecimal aDiscount,
				BigDecimal aDealerMargin,
				BigDecimal aDealerMarginAmount,
				BCnDiscountType aDiscountType,
				BCcCarModelVersionEO aCarModelVersionEO,
				Collection<Pair<BCcCarModelOptionEO, BigDecimal>> aCarModelOptionCollection);

	}

	@Override
	public void validateProtocolCarModels(BCcDataId aProtocolId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		List<BCiProtocolPeriod> protocolPeriodList = getProtocolPeriodList(aProtocolId);

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);
		if (resolveIsProtocolCarModelOverlappingSupported(protocolEO)) {
			return;
		}

		BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();
		Map<Date, BCcProtocolBaseConditionEO> protocolBaseConditionMap = new HashMap<>();

		Collection<BCcProtocolCarModelEO> protocolCarModelCollection = protocolEO.getProtocolCarModelCollection();
		for (BCcProtocolCarModelEO protocolCarModelEO : protocolCarModelCollection) {
			if (protocolCarModelEO.isDeleted()) {
				continue;
			}

			if (protocolCarModelEO.getValidSince().compareTo(protocolCarModelEO.getValidUntil()) >= 0) {
				throw new IllegalStateException(
						"Valid since is after valid until for protocol car model [" + protocolCarModelEO.getProtocolCarModelId() + "]!");
			}

			Date protocolBaseConditionReferenceDate = protocolCarModelEO.getProtocolBaseConditionReferenceDate();
			BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolBaseConditionMap.get(protocolBaseConditionReferenceDate);
			if (protocolBaseConditionEO == null) {

				protocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
						protocolTypeEO.getProtocolTypeId(),
						protocolBaseConditionReferenceDate);
				if (protocolBaseConditionEO == null) {
					throw new IllegalStateException(
							"The protocol base condition was not found for the protocol type [" + protocolTypeEO.getProtocolTypeId() + "] and date ["
									+ protocolBaseConditionReferenceDate + "]!");
				}
				protocolBaseConditionMap.put(protocolBaseConditionReferenceDate, protocolBaseConditionEO);
			}

			if (!BCsObjectUtils.objectsEqual(
					protocolCarModelEO.getProtocolBaseConditionCarModel().getProtocolBaseCondition(),
					protocolBaseConditionEO)) {
				throw new IllegalStateException(
						"Invalid protocol base condition for the protocol car model [" + protocolCarModelEO.getProtocolCarModelCode() + "]!");
			}
			if (protocolCarModelEO.isFleetSalesInconsistency()) {
				BCcProtocolBaseConditionEO defaultProtocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
						protocolTypeEO.getProtocolTypeId(),
						protocolCarModelEO.getValidSince());
				if (BCsObjectUtils.objectsEqual(protocolBaseConditionEO, defaultProtocolBaseConditionEO)) {
					throw new IllegalStateException(
							"The model should not be inconsistent for fleet sales! The default conditions can be used for ["
									+ protocolCarModelEO.getProtocolCarModelCode() + "]!");
				}
			}

			BCcCarModelEO carModel = protocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel();
			for (BCcProtocolCarModelOptionEO protocolCarModelOptionEO : protocolCarModelEO.getProtocolCarModelOptionCollection()) {
				if (!BCsObjectUtils.objectsEqual(protocolCarModelOptionEO.getCarModelOption().getCarModel(), carModel)) {
					throw new IllegalStateException("The protocol car model option [" + protocolCarModelOptionEO.getProtocolCarModelOptionId()
							+ "] belongs to a different car model than its protocol car model [" + protocolCarModelEO.getProtocolCarModelCode() + "]!");
				}
			}

			int carModelVersionTotalCarCount = 0;
			boolean carModelVersionSelected = false;
			int carCount = BCsCommonUtils.coalesce(protocolCarModelEO.getCarCount(), 0);
			for (BCcProtocolCarModelVersionEO protocolCarModelVersionEO : protocolCarModelEO.getProtocolCarModelVersionCollection()) {
				if (!BCsObjectUtils.objectsEqual(protocolCarModelVersionEO.getCarModelVersion().getCarModel(), carModel)) {
					throw new IllegalStateException("The protocol car model version [" + protocolCarModelVersionEO.getProtocolCarModelVersionId()
							+ "] belongs to a different car model than its protocol car model [" + protocolCarModelEO.getProtocolCarModelCode() + "]!");
				}
				carModelVersionTotalCarCount = BCsCommonUtils.sumIntegers(carModelVersionTotalCarCount, protocolCarModelVersionEO.getCarCount());
				if (Boolean.TRUE.equals(protocolCarModelVersionEO.getSelected())) {
					carModelVersionSelected = true;
				}
			}

			if (carCount != carModelVersionTotalCarCount) {
				String msg = "Inconsistent car count/car model version count. Car count [" + carCount + "] Car model version count["
						+ carModelVersionTotalCarCount + "]!";
				if (carModelVersionSelected) {
					throw new IllegalStateException(msg);
				}
				else {
					getLog().warn(msg);
				}
			}

		}

		List<BCxCarModelOverlappingException.BCcOverlappingPeriod> overlappingPeriodList = protocolPeriodList.stream().map(aProtocolPeriod -> {

			List<Pair<BCiCarModelEO, Range<Date>>> carModelList = protocolCarModelCollection.stream()
					.filter(protocolCarModelEO -> !protocolCarModelEO.isDeleted())
					.filter(
							protocolCarModelEO -> aProtocolPeriod.getValidSince().compareTo(protocolCarModelEO.getValidSince()) >= 0
									&& aProtocolPeriod.getValidUntil().compareTo(protocolCarModelEO.getValidUntil()) <= 0)
					.map(protocolCarModelEO -> {
						BCiCarModelEO carModelEO = protocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel();
						return Pair.of(carModelEO, Range.between(protocolCarModelEO.getValidSince(), protocolCarModelEO.getValidUntil()));
					})
					.collect(Collectors.toList());

			return validateCarModels(aProtocolPeriod.getValidSince(), aProtocolPeriod.getValidUntil(), carModelList);
		}).filter(Objects::nonNull).collect(Collectors.toList());

		if (!overlappingPeriodList.isEmpty()) {
			throwCarModelOverlappingException(
					BCrgPSAFSBundle.PROTOCOL_CORE_PROTOCOLHASINCONSISTENTMODELPERIODS,
					BCrgPSAFSBundle.PROTOCOLE_CORE_INVALIDMODELSSUGGESTION,
					overlappingPeriodList);
		}
	}

	private boolean resolveIsProtocolCarModelOverlappingSupported(BCcProtocolEO aProtocolEO) {
		return aProtocolEO.getOriginType().isMigration();
	}

	@Override
	public void validateProtocolCarModels(BCcDataId aProtocolId, BCcDataId aTransactionId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		if (resolveIsProtocolCarModelOverlappingSupported(protocolEO)) {
			return;
		}

		BCcProtocolTransactionEO protocolTransactionEO = protocolDAO.getProtocolTransaction(aProtocolId, aTransactionId);

		Date protocolTransactionValidSince = protocolTransactionEO.getValidSince();

		Collection<BCcProtocolCarModelEO> protocolCarModelCollection = protocolEO.getProtocolCarModelCollection().stream()
				.filter(aProtocolCarModelEO -> !aProtocolCarModelEO.isDeleted())
				.filter(aProtocolCarModelEO ->
						protocolTransactionValidSince.compareTo(aProtocolCarModelEO.getValidSince()) >= 0
								&& protocolTransactionValidSince.compareTo(aProtocolCarModelEO.getValidUntil()) <= 0)
				.collect(Collectors.toList());

		List<BCcProtocolCarModelTransactionEO> protocolCarModelTransactionList = protocolDAO.getProtocolCarModelTransactionList(
				aProtocolId,
				aTransactionId,
				null,
				protocolTransactionValidSince,
				protocolTransactionValidSince,
				null);

		List<Pair<BCiCarModelEO, Range<Date>>> carModelList = new ArrayList<>();
		for (BCcProtocolCarModelTransactionEO protocolCarModelTransactionEO : protocolCarModelTransactionList) {

			BCcProtocolCarModelEO protocolCarModelEO = protocolCarModelTransactionEO.getProtocolCarModel();
			if (protocolCarModelEO != null) {
				protocolCarModelCollection.remove(protocolCarModelEO);
			}

			if (protocolCarModelTransactionEO.isDeleted()) {
				continue;
			}

			BCcCarModelIdent carModelIdent = resolveRelevantCarModel(protocolCarModelEO, protocolCarModelTransactionEO);
			BCiCarModelEO carModelEO = carModelIdent.getCarModelEO();

			carModelList.add(Pair.of(
					carModelEO,
					Range.between(protocolCarModelTransactionEO.getValidSince(), protocolCarModelTransactionEO.getValidUntil())));

		}

		for (BCcProtocolCarModelEO protocolCarModelEO : protocolCarModelCollection) {

			BCcCarModelIdent carModelIdent = resolveRelevantCarModel(protocolCarModelEO, null);
			BCiCarModelEO carModelEO = carModelIdent.getCarModelEO();

			carModelList.add(Pair.of(
					carModelEO,
					Range.between(protocolCarModelEO.getValidSince(), protocolCarModelEO.getValidUntil())));
		}

		validateCarModelsAndThrowException(
				BCrgPSAFSBundle.PROTOCOL_CORE_INVALIDMODELSINTRANSACTION,
				protocolTransactionEO.getValidSince(),
				protocolTransactionEO.getValidUntil(),
				carModelList);

	}

	private <T extends BCiCarModelEO> BCxCarModelOverlappingException.BCcOverlappingPeriod validateCarModels(
			Date aValidSince,
			Date aValidUntil,
			Collection<Pair<T, Range<Date>>> aCarModelCollection) {

		Map<T, Range<Date>> carModelMap = aCarModelCollection.stream()
				.collect(Collectors.toMap(
						Pair::getLeft,
						Pair::getRight,
						(aExisting, aReplacement) -> {
							throw localizableException(
									BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_CORE_PROTOCOLCORESERVICE_DUPLICATEDCARMODELS),
									BCnMessageType.WARNING);
						}));

		List<T> invalidCarModelList = carModelHelper.validateCarModelSet(carModelMap.keySet());
		if (invalidCarModelList.isEmpty()) {
			return null;
		}

		List<BCxCarModelOverlappingException.BCcCarModel> carModelList = invalidCarModelList.stream().map(e -> {

			Range<Date> dateRange = carModelMap.get(e);
			if (dateRange == null) {
				throw new IllegalStateException("The date range for the car model [" + e.getCarModelCode() + "] was not found!");
			}

			return new BCxCarModelOverlappingException.BCcCarModel(
					e.getCarModelId(),
					e.getCarModelName(),
					e.getCarModelCode(),
					dateRange.getMinimum(),
					dateRange.getMaximum());
		}).collect(Collectors.toList());

		BCxCarModelOverlappingException.BCcOverlappingPeriod overlappingPeriod = new BCxCarModelOverlappingException.BCcOverlappingPeriod(
				aValidSince,
				aValidUntil,
				carModelList);

		return overlappingPeriod;
	}

	private <T extends BCiCarModelEO> void validateCarModelsAndThrowException(
			BCiResourceKey aMessage,
			Date aValidSince,
			Date aValidUntil,
			Collection<Pair<T, Range<Date>>> aCarModelCollection) {

		BCxCarModelOverlappingException.BCcOverlappingPeriod overlappingPeriod = validateCarModels(
				aValidSince,
				aValidUntil,
				aCarModelCollection);

		if (overlappingPeriod == null) {
			return;
		}

		throwCarModelOverlappingException(
				aMessage,
				BCrgPSAFSBundle.PROTOCOLE_CORE_INVALIDMODELSSUGGESTION,
				List.of(overlappingPeriod));

	}

	private void throwCarModelOverlappingException(
			BCiResourceKey aMessage,
			BCiResourceKey aSuggestion,
			List<BCxCarModelOverlappingException.BCcOverlappingPeriod> aOverlappingPeriodList) {

		if (aOverlappingPeriodList == null || aOverlappingPeriodList.isEmpty()) {
			return;
		}

		/* HPTASK simon.kohout 08.03.2021 14:12 original message so the "old" implementation still works... */
		String originalMsg = aOverlappingPeriodList.stream().filter(e -> !e.getCarModelList().isEmpty()).map(aOverlappingPeriod -> {
			String carModelNames = aOverlappingPeriod.getCarModelList().stream()
					.sorted(Comparator.comparing(BCxCarModelOverlappingException.BCcCarModel::getCarModelCode))
					.map(e -> e.getCarModelCode() + " " + e.getCarModelName())
					.collect(Collectors.joining(", "));

			String formattedValidSince = BCsCommonUtils.formatShortDate(
					aOverlappingPeriod.getStartDate(),
					BCsLocaleContextHolder.getTimeZone(),
					BCsLocaleContextHolder.getLocale());
			String formattedValidUntil = BCsCommonUtils.formatShortDate(
					aOverlappingPeriod.getEndDate(),
					BCsLocaleContextHolder.getTimeZone(),
					BCsLocaleContextHolder.getLocale());

			return BCsLocalizator.getText(
					BCrgPSAFSBundle.PROTOCOL_CORE_PROTOCOLCORESERVICE_VALIDATECARMODELSET,
					carModelNames, "TBD", formattedValidSince, formattedValidUntil);
		}).findFirst().orElse(null);

		throw new BCxCarModelOverlappingException(
				originalMsg,
				null,
				aMessage != null ? BCsLocalizator.getText(aMessage) : null,
				aSuggestion != null ? BCsLocalizator.getText(aSuggestion) : null,
				aOverlappingPeriodList);
	}

	@Override
	public boolean validateProtocolCarModelDiscount(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aProtocolCarModelTransactionId,
			BigDecimal aDiscount,
			List<String> aMessageList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);
		BCcProtocolCarModelTransactionEO protocolCarModelTransactionEO = protocolDAO.getProtocolCarModelTransaction(
				aProtocolCarModelTransactionId,
				LockMode.NONE);

		BCcCarModelIdent carModelIdent = resolveRelevantCarModel(
				protocolCarModelTransactionEO.getProtocolCarModel(),
				protocolCarModelTransactionEO);
		BCiCarModelEO carModelEO = carModelDAO.getCarModel(carModelIdent);

		boolean isValid = validateCarModelDiscount(
				aSessionUser,
				protocolEO,
				carModelEO,
				aDiscount,
				aMessageList);
		return isValid;
	}

	@Override
	public BCnProtocolAuthorizationLevel resolveProtocolAuthorizationLevel(BCnUserRole aUserRole) {
		BCnProtocolAuthorizationLevel protocolAuthorizationLevel = protocolAuthorizationHelper.resolveProtocolAuthorizationLevel(aUserRole);
		return protocolAuthorizationLevel;
	}

	@Override
	public void fixInvalidProtocolCarModels(BCcDataId aProtocolId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		if (!protocolEO.getProtocolState().isOpen()) {
			getLog().warn("The protocol [{}] is not in an open state, so its data won't be recalculated!", protocolEO.getProtocolCode());
			return;
		}

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolEO.getProtocolBaseCondition();

		BCcDateRange protocolBaseConditionValidityDateRange = BCcDateRange.of(
				protocolBaseConditionEO.getValidSince(),
				protocolBaseConditionEO.getValidUntil());

		if (!BCsCommonUtils.resolveIsInDateRange(protocolBaseConditionValidityDateRange, protocolEO.getValidSince())) {

			BCcProtocolBaseConditionEO newProtocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
					protocolBaseConditionEO.getProtocolType().getProtocolTypeId(),
					protocolEO.getValidSince());

			if (newProtocolBaseConditionEO == null) {
				throw new IllegalStateException(
						"No base condition for [" + protocolBaseConditionEO.getProtocolType().getProtocolTypeId() + "], date :["
								+ protocolEO.getValidSince() + "]!");
			}

			BCnProtocolBaseConditionState newProtocolBaseConditionState = newProtocolBaseConditionEO.getState();
			if (!newProtocolBaseConditionState.isReleased()) {
				throw new IllegalStateException(
						"The base condition for [" + newProtocolBaseConditionEO.getProtocolBaseConditionId() + "] is not approved/released!");
			}

			if (!protocolEO.getProtocolState().isReleased()) {

				if (!BCsObjectUtils.objectsEqual(protocolBaseConditionEO.getCarModelSet(), newProtocolBaseConditionEO.getCarModelSet())) {
					return;
				}

				Set<BCcDataId> newProtocolBaseConditionPromoCodeIdSet =
						newProtocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream()
								.map(e -> e.getPromoCode().getPromoCodeId())
								.collect(Collectors.toSet());

				if (!protocolEO.getProtocolPromoCodeCollection().stream()
						.allMatch(e -> newProtocolBaseConditionPromoCodeIdSet.contains(e.getPromoCode().getPromoCodeId()))) {
					return;
				}
			}

			protocolEO.setProtocolBaseCondition(newProtocolBaseConditionEO);
		}

		List<BCcProtocolCarModelEO> protocolCarModelList = protocolDAO.getProtocolCarModelList(
				aProtocolId,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				true,
				false);

		for (BCcProtocolCarModelEO protocolCarModelEO : protocolCarModelList) {

			BCcProtocolBaseConditionCarModelEO originalProtocolBaseConditionCarModelEO = protocolCarModelEO.getProtocolBaseConditionCarModel();
			BCcProtocolBaseConditionEO originalProtocolBaseConditionEO = originalProtocolBaseConditionCarModelEO.getProtocolBaseCondition();

			BCcProtocolBaseConditionCarModelEO newProtocolBaseConditionCarModelEO = findProtocolBaseConditionCarModel(
					originalProtocolBaseConditionEO.getProtocolType(),
					protocolCarModelEO.getValidSince(),
					originalProtocolBaseConditionCarModelEO.getCarModel(),
					protocolCarModelEO.getProtocol().getProtocolId());

			if (newProtocolBaseConditionCarModelEO != null) {
				protocolCarModelEO.setProtocolBaseConditionCarModel(newProtocolBaseConditionCarModelEO);
				protocolCarModelEO.setProtocolBaseConditionReferenceDate(protocolCarModelEO.getValidSince());
				protocolCarModelEO.setFleetSalesInconsistency(false);
			}
			else {
				protocolCarModelEO.setProtocolBaseConditionReferenceDate(originalProtocolBaseConditionCarModelEO.getProtocolBaseCondition().getValidSince());
				protocolCarModelEO.setFleetSalesInconsistency(true);
			}

		}

		List<BCcProtocolCarModelHistoryEO> invalidProtocolCarModelHistoryList = protocolDAO.getProtocolCarModelHistoryList(aProtocolId, true);
		for (BCcProtocolCarModelHistoryEO protocolCarModelHistoryEO : invalidProtocolCarModelHistoryList) {

			BCcProtocolBaseConditionCarModelEO originalProtocolBaseConditionCarModelEO = protocolCarModelHistoryEO.getProtocolBaseConditionCarModel();
			BCcProtocolBaseConditionEO originalProtocolBaseConditionEO = originalProtocolBaseConditionCarModelEO.getProtocolBaseCondition();

			BCcProtocolBaseConditionCarModelEO newProtocolBaseConditionCarModelEO = findProtocolBaseConditionCarModel(
					originalProtocolBaseConditionEO.getProtocolType(),
					protocolCarModelHistoryEO.getValidSince(),
					originalProtocolBaseConditionCarModelEO.getCarModel(),
					protocolCarModelHistoryEO.getProtocolHistory().getProtocol().getProtocolId());

			if (newProtocolBaseConditionCarModelEO != null) {
				protocolCarModelHistoryEO.setProtocolBaseConditionCarModel(newProtocolBaseConditionCarModelEO);
				protocolCarModelHistoryEO.setProtocolBaseConditionReferenceDate(protocolCarModelHistoryEO.getValidSince());
				protocolCarModelHistoryEO.setFleetSalesInconsistency(false);
			}
			else {
				protocolCarModelHistoryEO.setProtocolBaseConditionReferenceDate(originalProtocolBaseConditionCarModelEO.getProtocolBaseCondition().getValidSince());
				protocolCarModelHistoryEO.setFleetSalesInconsistency(true);
			}
		}
	}

	private boolean validateCarModelDiscount(
			BCiSessionUser aSessionUser,
			BCcProtocolEO aProtocolEO,
			BCiCarModelEO aCarModelEO,
			BigDecimal aDiscount,
			List<String> aMessageList) {

		BCnProtocolAuthorizationLevel protocolAuthorizationLevel = protocolAuthorizationHelper.resolveProtocolAuthorizationLevel(aSessionUser.getCurrentUserRole());
		BCiProtocolAuthorizationCarModelRestrictionConflict protocolAuthorizationCarModelDiscountConflict = protocolAuthorizationHelper.validateCarModelDiscount(
				protocolAuthorizationLevel,
				aProtocolEO,
				aCarModelEO,
				aDiscount);
		if (protocolAuthorizationCarModelDiscountConflict == null) {
			return true;
		}

		if (aMessageList != null) {
			aMessageList.add(BCsLocalizator.getText(
					BCrgPSAFSBundle.CORE_PROTOCOL_INVALIDDISCOUNT,
					BCsLocalizator.getText(protocolAuthorizationLevel.getLocalizationKey()),
					BCsCommonUtils.formatNumberForExport(protocolAuthorizationCarModelDiscountConflict.getRestrictionValue()))
			);
		}
		return false;

	}

	@Override
	public List<BCiProtocolPeriod> getProtocolPeriodList(BCcDataId aProtocolId) {

		BCcProtocolEO protocolEO = getDaoManager().getProtocolDAO().getProtocol(aProtocolId, LockMode.NONE);

		List<BCcProtocolCarModelEO> protocolCarModelList = protocolEO.getProtocolCarModelCollection().stream()
				.filter(e -> !e.isDeleted())
				.sorted(Comparator.comparing(BCcProtocolCarModelEO::getValidSince))
				.collect(Collectors.toList());

		if (protocolCarModelList.isEmpty()) {
			BCcProtocolPeriod protocolPeriod = new BCcProtocolPeriod(protocolEO.getValidSince(), protocolEO.getValidUntil());
			return Collections.singletonList(protocolPeriod);
		}

		List<Set<Pair<Date, Boolean>>> dateList = new ArrayList<>();
		Date currValidUntil = null;
		Set<Pair<Date, Boolean>> currSet = new HashSet<>();
		dateList.add(currSet);

		for (BCcProtocolCarModelEO protocolCarModelEO : protocolCarModelList) {
			if (currValidUntil == null || protocolCarModelEO.getValidSince().before(currValidUntil)) {
				if (currValidUntil == null || protocolCarModelEO.getValidUntil().after(currValidUntil)) {
					currValidUntil = protocolCarModelEO.getValidUntil();
				}
			}
			else {
				currSet = new HashSet<>();
				dateList.add(currSet);
			}

			currSet.add(Pair.of(protocolCarModelEO.getValidSince(), true));
			currSet.add(Pair.of(protocolCarModelEO.getValidUntil(), false));

		}

		List<BCiProtocolPeriod> ret = new ArrayList<>();

		for (Set<Pair<Date, Boolean>> dateSet : dateList) {

			List<Pair<Date, Boolean>> singleBlockDateList = dateSet.stream()
					.sorted(Comparator.naturalOrder())
					.collect(Collectors.toList());

			for (int i = 0; i < singleBlockDateList.size() - 1; i++) {
				Date currDate = singleBlockDateList.get(i).getLeft();
				boolean isCurrSince = singleBlockDateList.get(i).getRight();

				Date nextDate = singleBlockDateList.get(i + 1).getLeft();
				boolean isNextSince = singleBlockDateList.get(i + 1).getRight();

				if (!isCurrSince && isNextSince) {
					if (BCsCommonUtils.daysCountBetween(currDate, nextDate) == 1) {
						continue;
					}
				}

				Date periodValidSince = isCurrSince
						? currDate
						: BCsCommonUtils.normalizeValidSince(currDate, 1);
				Date periodValidUntil = isNextSince
						? BCsCommonUtils.normalizeValidUntil(nextDate, -1)
						: nextDate;

				BCcProtocolPeriod protocolPeriod = new BCcProtocolPeriod(periodValidSince, periodValidUntil);
				ret.add(protocolPeriod);
			}
		}

		return ret;
	}

	@Override
	public BCcDataId findProtocolBaseConditionCarModel(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aProtocolId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
				aProtocolBaseConditionCarModelId,
				LockMode.NONE);

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);

		BCcProtocolBaseConditionCarModelEO foundProtocolBaseConditionCarModelEO = findProtocolBaseConditionCarModel(
				protocolBaseConditionEO,
				protocolBaseConditionCarModelEO,
				aProtocolId);

		return foundProtocolBaseConditionCarModelEO == null ? null : foundProtocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId();
	}

	@Override
	public BCcDataId findProtocolBaseConditionCarModel(BCcDataId aProtocolBaseConditionId, String aCarModelCode, BCcDataId aProtocolId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);
		BCcCarModelEO carModelEO = carModelDAO.findCarModelByCode(
				protocolBaseConditionEO.getProtocolType().getMarketMandantId(),
				aCarModelCode);

		if (carModelEO == null) {
			return null;
		}

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = findProtocolBaseConditionCarModel(
				protocolBaseConditionEO,
				carModelEO,
				aProtocolId);

		return protocolBaseConditionCarModelEO != null ? protocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId() : null;
	}

	private BCcProtocolBaseConditionCarModelEO findProtocolBaseConditionCarModel(
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
			BCcDataId aProtocolId) {

		if (BCsObjectUtils.objectsEqual(aProtocolBaseConditionCarModelEO.getProtocolBaseCondition(), aProtocolBaseConditionEO)) {
			return aProtocolBaseConditionCarModelEO;
		}

		return findProtocolBaseConditionCarModel(aProtocolBaseConditionEO, aProtocolBaseConditionCarModelEO.getCarModel(), aProtocolId);
	}

	private BCcProtocolBaseConditionCarModelEO findProtocolBaseConditionCarModel(
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcCarModelEO aCarModelEO,
			BCcDataId aProtocolId) {

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = findProtocolBaseConditionCarModel(
				aProtocolBaseConditionEO.getProtocolBaseConditionId(),
				null,
				null,
				aCarModelEO,
				aProtocolId);
		return protocolBaseConditionCarModelEO;
	}

	private BCcProtocolBaseConditionCarModelEO findProtocolBaseConditionCarModel(
			BCcProtocolTypeEO aProtocolTypeEO,
			Date aProtocolBaseConditionReferenceDate,
			BCcCarModelEO aCarModelEO,
			BCcDataId aProtocolId) {

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = findProtocolBaseConditionCarModel(
				null,
				aProtocolTypeEO.getProtocolTypeId(),
				aProtocolBaseConditionReferenceDate,
				aCarModelEO,
				aProtocolId);
		return protocolBaseConditionCarModelEO;
	}

	private BCcProtocolBaseConditionCarModelEO findProtocolBaseConditionCarModel(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aProtocolTypeId,
			Date aProtocolBaseConditionReferenceDate,
			BCcCarModelEO aCarModelEO,
			BCcDataId aProtocolId) {

		if (aProtocolBaseConditionId != null) {
			if (aProtocolTypeId != null || aProtocolBaseConditionReferenceDate != null) {
				throw new IllegalArgumentException("Invalid input. Either protocol base condition or protocol type and reference date can be used!");
			}
		}
		else if (aProtocolTypeId == null || aProtocolBaseConditionReferenceDate == null) {
			throw new IllegalArgumentException("Invalid input. Protocol base condition or protocol type and reference date must be defined!");
		}

		Set<BCnProtocolBaseConditionState> protocolBaseConditionStates =
				aProtocolBaseConditionId != null ? null : BCnProtocolBaseConditionState.getReleasedStateSet();

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> carModelAttributeConditionMap = carModelHelper.resolveCarModelAttributeConditionMap(
				aCarModelEO);

		List<BCcProtocolBaseConditionCarModelEO> protocolBaseConditionCarModelList = protocolDAO.getProtocolBaseConditionCarModelList(
				null,
				aProtocolTypeId,
				aProtocolBaseConditionId == null ? null : List.of(aProtocolBaseConditionId),
				aProtocolBaseConditionReferenceDate,
				protocolBaseConditionStates,
				aProtocolId == null ? null : List.of(aProtocolId),
				null,
				null,
				null,
				null,
				null,
				carModelAttributeConditionMap,
				null,
				null,
				false,
				null);

		for (BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO : protocolBaseConditionCarModelList) {
			BCcProtocolEO protocolEO = protocolBaseConditionCarModelEO.getProtocol();
			if (protocolEO != null && !BCsObjectUtils.objectsEqual(aProtocolId, protocolEO.getProtocolId())) {
				continue;
			}

			BCcCarModelEO newCarModelEO = protocolBaseConditionCarModelEO.getCarModel();

			boolean isSameCarModel = BCsCommonDaoUtils.resolveIsSameCarModel(aCarModelEO, newCarModelEO);
			if (isSameCarModel) {
				return protocolBaseConditionCarModelEO;
			}
		}

		return null;
	}

	@Override
	public BCcDataId duplicateProtocolBaseConditionCarModel(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aProtocolId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
				aProtocolBaseConditionCarModelId,
				LockMode.NONE);

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);

		BCcProtocolBaseConditionCarModelEO newProtocolBaseConditionCarModelEO = duplicateProtocolBaseConditionCarModel(
				protocolBaseConditionEO,
				protocolBaseConditionCarModelEO,
				aProtocolId);

		return newProtocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId();
	}

	private BCcProtocolBaseConditionCarModelEO duplicateProtocolBaseConditionCarModel(
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
			BCcDataId aProtocolId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		if (BCsObjectUtils.objectsEqual(
				aProtocolBaseConditionCarModelEO.getProtocolBaseCondition(),
				aProtocolBaseConditionEO)) {
			throw new IllegalArgumentException(
					"The protocol base condition car model [" + aProtocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId()
							+ "] is already part of the protocol base condition [" + aProtocolBaseConditionEO.getProtocolBaseConditionId() + "]!");
		}

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		BCcCarModelEO carModelEO = aProtocolBaseConditionCarModelEO.getCarModel();
		BCcProtocolEO carModelProtocolEO = aProtocolBaseConditionCarModelEO.getProtocol();

		if (!BCsObjectUtils.objectsEqual(carModelProtocolEO, protocolEO)) {
			/* PSAFSI-1369 This check is skipped for the migrated car models - the protocol context wasn't set */
			if (carModelProtocolEO != null || !carModelEO.getOriginType().isMigration()) {
				throw new IllegalArgumentException(
						"The protocol base condition car model [" + aProtocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId()
								+ "] doesn't belong to the context of the protocol [" + aProtocolId + "]!");
			}
		}

		Integer sortOrder = protocolDAO.resolveMaximalProtocolBaseConditionCarModelSortOrder(aProtocolBaseConditionEO.getProtocolBaseConditionId());
		sortOrder = sortOrder + 1;

		BCcProtocolBaseConditionCarModelEO newProtocolBaseConditionCarModelEO = new BCcProtocolBaseConditionCarModelEO();
		fillProtocolBaseConditionCarModelEO(
				newProtocolBaseConditionCarModelEO,
				aProtocolBaseConditionEO,
				carModelEO,
				protocolEO,
				sortOrder);
		newProtocolBaseConditionCarModelEO = protocolDAO.insertProtocolBaseConditionCarModel(newProtocolBaseConditionCarModelEO);

		return newProtocolBaseConditionCarModelEO;
	}

	@Override
	public BCiCarModelIdent resolveRelevantCarModel(
			BCiProtocolCarModelDataId aProtocolCarModelDataId,
			BCcDataId aTransactionId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolCarModelTransactionEO protocolCarModelTransactionEO;
		BCcProtocolCarModelEO protocolCarModelEO = null;
		if (aProtocolCarModelDataId.isCompositeId()) {
			BCcDataId protocolCarModelTransactionId = aProtocolCarModelDataId.getProtocolCarModelTransactionId();

			protocolCarModelTransactionEO = protocolDAO.getProtocolCarModelTransaction(
					protocolCarModelTransactionId,
					LockMode.NONE);
			BCcTransactionEO transactionEO = protocolCarModelTransactionEO.getTransaction();

			if (aTransactionId != null && !BCsObjectUtils.objectsEqual(aTransactionId, transactionEO.getTransactionId())) {
				throw new IllegalArgumentException(
						"Invalid transaction id! [" + aTransactionId + "] The [" + transactionEO.getTransactionId() + "] was expected!");
			}
		}
		else {
			protocolCarModelEO = protocolDAO.getProtocolCarModel(
					aProtocolCarModelDataId.getProtocolCarModelId(),
					LockMode.NONE);

			protocolCarModelTransactionEO = aTransactionId != null
					? protocolDAO.findProtocolCarModelTransaction(protocolCarModelEO.getProtocolCarModelId(), aTransactionId) : null;
		}

		BCcCarModelIdent carModelIdent = resolveRelevantCarModel(protocolCarModelEO, protocolCarModelTransactionEO);
		return carModelIdent;
	}

	private BCcCarModelIdent resolveRelevantCarModel(
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO) {

		if (aProtocolCarModelEO == null && aProtocolCarModelTransactionEO == null) {
			throw new IllegalStateException("There must be protocolCarModel or protocolCarModelTransaction for finding carModel!");
		}

		BCcCarModelIdent carModelIdent;
		if (aProtocolCarModelTransactionEO != null) {
			if (aProtocolCarModelTransactionEO.getCarModelTransaction() != null) {
				carModelIdent = new BCcCarModelIdent(
						null,
						aProtocolCarModelTransactionEO.getCarModelTransaction().getCarModelTransactionId(),
						aProtocolCarModelTransactionEO.getCarModelTransaction());
			}
			else {
				BCcCarModelEO carModelEO;
				if (aProtocolCarModelTransactionEO.getProtocolCarModel() != null) {
					carModelEO = aProtocolCarModelTransactionEO.getProtocolCarModel().getProtocolBaseConditionCarModel().getCarModel();
				}
				else {
					carModelEO = aProtocolCarModelTransactionEO.getProtocolBaseConditionCarModel().getCarModel();
				}
				carModelIdent = new BCcCarModelIdent(
						carModelEO.getCarModelId(),
						null,
						carModelEO);
			}
		}
		else {
			BCcCarModelEO carModelEO = aProtocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel();
			carModelIdent = new BCcCarModelIdent(
					carModelEO.getCarModelId(),
					null,
					carModelEO);
		}

		return carModelIdent;
	}

	@Override
	public BCcDataId encodeProtocolCarModelDataId(
			BCcDataId aProtocolCarModelId,
			BCcDataId aProtocolCarModelTransactionId) {

		BCcDataId protocolCarModelId = BCsProtocolDaoUtils.encodeProtocolCarModelDataId(aProtocolCarModelId, aProtocolCarModelTransactionId);

		return protocolCarModelId;
	}

	@Override
	public BCiProtocolCarModelDataId decodeProtocolCarModelDataId(BCcDataId aProtocolCarModelId) {
		BCcProtocolCarModelDataId protocolCarModelDataId = BCsProtocolDaoUtils.decodeProtocolCarModelDataId(
				aProtocolCarModelId,
				BCcProtocolCarModelDataId::new);
		return protocolCarModelDataId;

	}

	@Override
	public BCcDataId resolveDefaultCarModelVersion(BCcDataId aProtocolBaseConditionCarModelId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
				aProtocolBaseConditionCarModelId,
				LockMode.NONE);
		BCcCarModelVersionEO carModelVersionEO = resolveDefaultCarModelVersion(protocolBaseConditionCarModelEO);

		return carModelVersionEO != null ? carModelVersionEO.getCarModelVersionId() : null;
	}

	private BCcCarModelVersionEO resolveDefaultCarModelVersion(BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO) {
		if (aProtocolBaseConditionCarModelEO.isDefaultCarModelVersionDefined()) {
			BCcCarModelVersionEO carModelVersionEO = aProtocolBaseConditionCarModelEO.getDefaultCarModelVersion();
			return carModelVersionEO;
		}

		BCcCarModelEO carModelEO = aProtocolBaseConditionCarModelEO.getCarModel();
		return carModelEO.getDefaultCarModelVersion();
	}

	@Override
	public BCiProtocolMassOperationProcessInfo updateProtocolMassOperationState(BCcDataId aProtocolMassOperationId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(aProtocolMassOperationId, LockMode.NONE);
		BCnProtocolMassOperationState operationState = protocolMassOperationEO.getOperationState();

		BCiProtocolMassOperationProcessInfo protocolMassOperationProcessInfo = resolveProtocolMassOperationProcessInfo(protocolMassOperationEO);
		if (BCnProtocolMassOperationState.IN_EXECUTION.equals(operationState) && !protocolMassOperationProcessInfo.isProcessRunning()) {
			protocolMassOperationEO.setOperationState(BCnProtocolMassOperationState.EXECUTED);
			protocolMassOperationEO.setExecutedBy(protocolMassOperationEO.getOperationStateChangedBy());
			protocolMassOperationEO.setExecutedAt(protocolMassOperationEO.getOperationStateChangedAt());
		}

		return protocolMassOperationProcessInfo;
	}

	@Override
	public BCiProtocolMassOperationProcessInfo resolveProtocolMassOperationProcessInfo(BCcDataId aProtocolMassOperationId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(aProtocolMassOperationId, LockMode.NONE);

		BCiProtocolMassOperationProcessInfo protocolMassOperationProcessInfo = resolveProtocolMassOperationProcessInfo(protocolMassOperationEO);
		return protocolMassOperationProcessInfo;
	}

	private BCiProtocolMassOperationProcessInfo resolveProtocolMassOperationProcessInfo(BCcProtocolMassOperationEO aProtocolMassOperationEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCnProtocolMassOperationState operationState = aProtocolMassOperationEO.getOperationState();

		BCnProtocolMassOperationProcessType processType = null;
		int inProcessRecordCount = 0;
		int totalRecordCount = 0;
		if (BCnProtocolMassOperationState.IN_PROCESS.equals(operationState)) {
			Map<BCnProtocolOperationDataConsistencyState, Long> protocolDescriptorDataConsistencyStateMap = protocolDAO.getProtocolDescriptorDataConsistencyStateMap(
					aProtocolMassOperationEO.getProtocolMassOperationId());
			totalRecordCount = protocolDescriptorDataConsistencyStateMap.values().stream().mapToInt(e -> BCsCommonUtils.coalesce(
					e,
					0L).intValue()).sum();
			inProcessRecordCount = BCsCommonUtils.coalesce(
					protocolDescriptorDataConsistencyStateMap.get(BCnProtocolOperationDataConsistencyState.UNKNOWN),
					0L).intValue();
			processType = BCnProtocolMassOperationProcessType.DATA_CONSISTENCY_CALCULATION;

			if (BCnProtocolMassOperationType.PROTOCOL_CREATION_FOR_CUSTOMER.equals(aProtocolMassOperationEO.getOperationType())) {
				int outdatedProtocolCreationDescriptorCount = BCsCommonUtils.coalesce(protocolDAO.getProtocolCreationDescriptorCount(
						aProtocolMassOperationEO.getProtocolMassOperationId(),
						true,
						Set.of(BCnProtocolOperationDataConsistencyState.UNKNOWN)), 0L).intValue();
				inProcessRecordCount += outdatedProtocolCreationDescriptorCount;
			}
			else if (!BCnProtocolMassOperationType.PROTOCOL_CREATION.equals(aProtocolMassOperationEO.getOperationType())) {
				int outdatedProtocolModificationDescriptorCount = BCsCommonUtils.coalesce(protocolDAO.getProtocolModificationDescriptorCount(
						aProtocolMassOperationEO.getProtocolMassOperationId(),
						true,
						Set.of(BCnProtocolOperationDataConsistencyState.UNKNOWN)), 0L).intValue();
				inProcessRecordCount += outdatedProtocolModificationDescriptorCount;
			}
		}
		else if (BCnProtocolMassOperationState.IN_EXECUTION.equals(operationState)) {
			Map<BCnProtocolOperationExecutionState, Long> protocolDescriptorExecutionStateMap = protocolDAO.getProtocolDescriptorExecutionStateMap(
					aProtocolMassOperationEO.getProtocolMassOperationId());
			totalRecordCount = protocolDescriptorExecutionStateMap.values().stream().mapToInt(e -> BCsCommonUtils.coalesce(
					e,
					0L).intValue()).sum();
			inProcessRecordCount = BCsCommonUtils.coalesce(
					protocolDescriptorExecutionStateMap.get(BCnProtocolOperationExecutionState.IN_PROCESS),
					0L).intValue();
			processType = BCnProtocolMassOperationProcessType.EXECUTION;
		}

		boolean isProcessRunning = inProcessRecordCount > 0;

		return new BCcProtocolMassOperationProcessInfo(
				isProcessRunning ? processType : null,
				isProcessRunning,
				inProcessRecordCount,
				totalRecordCount);
	}

	@Override
	public void deleteProtocolMassOperationPendingTransactions(BCcDataId aProtocolMassOperationId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		/* Delete the pending transactions */
		List<BCcTransactionEO> transactionList = protocolDAO.getProtocolMassOperationTransactionList(aProtocolMassOperationId);
		if (!transactionList.isEmpty()) {
			for (BCcTransactionEO transactionEO : transactionList) {
				systemDAO.deleteTransaction(transactionEO);
			}
			systemDAO.flush();
		}
	}

	@Override
	public BCiProtocolSolicitationScoreEvaluationResult evaluateProtocolSolicitationScore(BCcDataId aProtocolSolicitationId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCcProtocolSolicitationEO protocolSolicitationEO = protocolDAO.getProtocolSolicitation(aProtocolSolicitationId, LockMode.NONE);

		BCcScoringGroupEO scoringGroupEO = protocolSolicitationEO.getScoringGroup();
		if (scoringGroupEO == null) {
			throw new IllegalArgumentException("Solicitation cannot be evaluated");
		}

		BCcCustomerEO customerEO = protocolSolicitationEO.getCustomer();
		List<BCiProtocolSolicitationScoringKpiValue> scoringKpiValueList = resolveProtocolSolicitationScoringKpiValueList(
				scoringGroupEO.getMarket(),
				protocolSolicitationEO);

		BCcProtocolRequestSolicitationEO scoringReferenceProtocolRequestSolicitationEO = customerEO.getScoringReferenceProtocolRequestSolicitation();

		BigDecimal scoringPoints = scoringKpiValueList.stream()
				.map(e -> protocolDAO.getScoringKpiValue(e.getScoringKpiValueId(), LockMode.NONE))
				.map(BCcScoringKpiValueEO::getPoints)
				.filter(Objects::nonNull)
				.reduce(BigDecimal.ZERO, BCsCommonUtils::sumBigDecimals);
		BCcScoringGroupProtocolTypeEO scoringGroupProtocolTypeEO = resolveScoringGroupProtocolType(scoringGroupEO, scoringPoints);
		Integer scoringLevel = scoringGroupProtocolTypeEO.getScoringLevel();

		if (scoringReferenceProtocolRequestSolicitationEO != null) {
			BigDecimal effectiveScoringPoints = scoringReferenceProtocolRequestSolicitationEO.getProtocolRequestSolicitationScoringKpiValueCollection().stream()
					.map(e -> e.getScoringKpiValue().getPoints())
					.filter(Objects::nonNull)
					.reduce(BigDecimal.ZERO, BCsCommonUtils::sumBigDecimals);

			scoringGroupProtocolTypeEO = resolveScoringGroupProtocolType(scoringGroupEO, effectiveScoringPoints);
		}

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
				scoringGroupProtocolTypeEO.getProtocolType().getProtocolTypeId(),
				protocolSolicitationEO.getReferenceDate());
		if (protocolBaseConditionEO == null) {
			throw new IllegalStateException(
					"No base condition for [" + scoringGroupProtocolTypeEO.getProtocolType().getProtocolTypeId() + "], date :["
							+ protocolSolicitationEO.getReferenceDate() + "]!");
		}

		if (scoringReferenceProtocolRequestSolicitationEO != null) {
			boolean isForcedManualSolicitation = resolveIsForcedManualSolicitation(scoringGroupEO, scoringGroupProtocolTypeEO, scoringPoints);

			return new BCcProtocolSolicitationScoreEvaluationResult(
					protocolBaseConditionEO.getProtocolBaseConditionId(),
					isForcedManualSolicitation,
					scoringReferenceProtocolRequestSolicitationEO.getProtocolSolicitation().getProtocolSolicitationId(),
					scoringLevel,
					scoringKpiValueList);
		}

		boolean isForcedManualSolicitation =
				resolveIsForcedManualSolicitation(protocolSolicitationEO, scoringGroupProtocolTypeEO, scoringPoints);

		BCcProtocolSolicitationScoreEvaluationResult protocolSolicitationScoreEvaluationResult = new BCcProtocolSolicitationScoreEvaluationResult(
				protocolBaseConditionEO.getProtocolBaseConditionId(),
				isForcedManualSolicitation,
				null,
				scoringLevel,
				scoringKpiValueList);

		return protocolSolicitationScoreEvaluationResult;
	}

	private BCcScoringGroupProtocolTypeEO resolveScoringGroupProtocolType(BCcScoringGroupEO aScoringGroupEO, BigDecimal aPoints) {
		BCcScoringGroupProtocolTypeEO scoringGroupProtocolTypeEO = aScoringGroupEO.getScoringGroupProtocolTypeCollection().stream()
				.filter(e -> aPoints.compareTo(e.getPointsFrom()) >= 0)
				.filter(e -> aPoints.compareTo(e.getPointsTo()) <= 0)
				.findFirst()
				.orElse(null);

		if (scoringGroupProtocolTypeEO == null) {
			throw new IllegalStateException(
					"No valid scoring level [" + aScoringGroupEO.getScoringGroupId() + "] for [" + aPoints + "] points!");
		}
		return scoringGroupProtocolTypeEO;
	}

	private List<BCiProtocolSolicitationScoringKpiValue> resolveProtocolSolicitationScoringKpiValueList(
			BCcMarketEO aMarketEO,
			BCcProtocolSolicitationEO aProtocolSolicitationEO) {

		/* Potential volume */
		int requestedCarCount = aProtocolSolicitationEO.getProtocolSolicitationCarModelCollection().stream()
				.map(BCcProtocolSolicitationCarModelEO::getRequestedCarCount)
				.filter(Objects::nonNull)
				.mapToInt(e -> e).sum();
		int totalCarPoolCount = resolveProtocolSolicitationEffectiveCarPoolTotalCount(aProtocolSolicitationEO.getProtocolSolicitationId());

		List<BCiProtocolSolicitationScoringKpiValue> kpiValueList = resolveProtocolSolicitationScoringKpiValueList(
				aMarketEO,
				requestedCarCount,
				totalCarPoolCount);
		return kpiValueList;
	}

	private List<BCiProtocolSolicitationScoringKpiValue> resolveProtocolSolicitationScoringKpiValueList(
			BCcMarketEO aMarketEO,
			int aCarCount,
			int aCarPoolCarTotalCount) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		/* Potential volume */
		List<BCiProtocolSolicitationScoringKpiValue> kpiValueList = new ArrayList<>();
		BCcScoringKpiValueEO potentialVolumeKpiValueEO = protocolDAO.findCurrentKpiValue(
				aMarketEO.getMarketId(),
				BCnScoringKpiType.POTENTIAL_VOLUME,
				aCarCount);
		if (potentialVolumeKpiValueEO != null) {
			kpiValueList.add(new BCcProtocolSolicitationScoringKpiValue(
					BCnScoringKpiType.POTENTIAL_VOLUME,
					potentialVolumeKpiValueEO.getScoringKpiValueId(),
					aCarCount));
		}

		BCcScoringKpiValueEO carPoolKpiValueEO = protocolDAO.findCurrentKpiValue(
				aMarketEO.getMarketId(),
				BCnScoringKpiType.CAR_POOL,
				aCarPoolCarTotalCount);

		if (carPoolKpiValueEO != null) {
			kpiValueList.add(new BCcProtocolSolicitationScoringKpiValue(
					BCnScoringKpiType.CAR_POOL,
					carPoolKpiValueEO.getScoringKpiValueId(),
					aCarPoolCarTotalCount));
		}

		return kpiValueList;
	}

	private boolean resolveIsForcedManualSolicitation(
			BCcScoringGroupEO aScoringGroupEO,
			BCcScoringGroupProtocolTypeEO aScoringGroupProtocolTypeEO,
			BigDecimal aScoringPoints) {

		if (!aScoringGroupEO.isAutomaticScoringAllowed()) {
			return false;
		}

		if (!aScoringGroupEO.isAutomaticProtocolApprovalForDefaultLevelAllowed()) {
			boolean isDefaultLevel = aScoringGroupEO.getScoringGroupProtocolTypeCollection().stream()
					.noneMatch(e -> e.getScoringLevel().compareTo(aScoringGroupProtocolTypeEO.getScoringLevel()) < 0);
			if (isDefaultLevel) {
				return true;
			}
		}

		BigDecimal minForcedManualSolicitationScoringPointThreshold = aScoringGroupEO.getMinForcedManualSolicitationScoringPointThreshold();
		if (aScoringPoints != null && minForcedManualSolicitationScoringPointThreshold != null) {
			if (minForcedManualSolicitationScoringPointThreshold.compareTo(aScoringPoints) < 0) {
				return true;
			}
		}

		return false;
	}

	private boolean resolveIsForcedManualSolicitation(
			BCcProtocolSolicitationEO aProtocolSolicitationEO,
			BCcScoringGroupProtocolTypeEO aScoringGroupProtocolTypeEO,
			BigDecimal aScoringPoints) {

		BCcScoringGroupEO scoringGroupEO = aProtocolSolicitationEO.getScoringGroup();

		boolean isForcedManualSolicitation = resolveIsForcedManualSolicitation(scoringGroupEO, aScoringGroupProtocolTypeEO, aScoringPoints);
		if (isForcedManualSolicitation) {
			return true;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(aProtocolSolicitationEO.getMarketMandantId());

		int totalCarPoolCount = resolveProtocolSolicitationEffectiveCarPoolTotalCount(aProtocolSolicitationEO);
		int requestedCarCount = aProtocolSolicitationEO.getProtocolSolicitationCarModelCollection().stream()
				.map(BCcProtocolSolicitationCarModelEO::getRequestedCarCount)
				.filter(Objects::nonNull).mapToInt(e -> e).sum();

		if (systemConfigurationEO.getMaxAutomaticSolicitationCarPoolCarCountRatioThreshold() != null) {
			Integer minAutomaticSolicitationCarCountThreshold = systemConfigurationEO.getMinAutomaticSolicitationCarCountThreshold();
			int maxCarCount = BCsCommonUtils.multiplyBigDecimals(
							BigDecimal.valueOf(totalCarPoolCount),
							systemConfigurationEO.getMaxAutomaticSolicitationCarPoolCarCountRatioThreshold(),
							4,
							true)
					.setScale(0, RoundingMode.CEILING).intValue();
			if (requestedCarCount >= maxCarCount) {
				if (minAutomaticSolicitationCarCountThreshold == null
						|| minAutomaticSolicitationCarCountThreshold.compareTo(requestedCarCount) < 0) {
					return true;
				}
			}
		}

		BCiExternalCarPoolProvider carPoolProvider = externalProviderManager.getCarPoolProvider();
		boolean resolveIsExternalSystemSupportedForMarket = carPoolProvider.resolveIsExternalSystemSupportedForMarket(aProtocolSolicitationEO.getMarketId());

		if (resolveIsExternalSystemSupportedForMarket) {
			Integer totalExternalCarPoolCount = aProtocolSolicitationEO.getExternalCarPoolTotalCount();
			if (totalExternalCarPoolCount == null || totalExternalCarPoolCount.compareTo(0) <= 0) {
				return true;
			}

			if (systemConfigurationEO.getMaxAutomaticSolicitationCarPoolsRatioThreshold() != null
					&& totalCarPoolCount > totalExternalCarPoolCount) {
				int carPoolDelta = Math.abs(totalExternalCarPoolCount - totalCarPoolCount);
				BigDecimal deltaRatio = BCsCommonUtils.calculatePercentage(carPoolDelta, totalExternalCarPoolCount);
				if (deltaRatio != null && deltaRatio.compareTo(systemConfigurationEO.getMaxAutomaticSolicitationCarPoolsRatioThreshold()) >= 0) {
					return true;
				}
			}
		}

		return false;
	}

	@Override
	public Integer resolveProtocolSolicitationEffectiveCarPoolTotalCount(BCcDataId aProtocolSolicitationId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolSolicitationEO protocolSolicitationEO = protocolDAO.getProtocolSolicitation(aProtocolSolicitationId, LockMode.NONE);

		return resolveProtocolSolicitationEffectiveCarPoolTotalCount(protocolSolicitationEO);
	}

	private Integer resolveProtocolSolicitationEffectiveCarPoolTotalCount(BCcProtocolSolicitationEO aProtocolSolicitationEO) {

		BCnProtocolSolicitationCarPoolType carPoolType = aProtocolSolicitationEO.getCarPoolType();

		int totalCarPoolCount = aProtocolSolicitationEO.getProtocolSolicitationCarPoolCollection().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(e.getCarPoolType(), carPoolType))
				.mapToInt(e -> BCsCommonUtils.coalesce(e.getCarCount(), 0)).sum();

		Integer totalExternalCarCount = aProtocolSolicitationEO.getExternalCarPoolTotalCount();
		if (totalExternalCarCount != null) {
			if (totalExternalCarCount < totalCarPoolCount) {
				return totalExternalCarCount;
			}
		}

		return totalCarPoolCount;
	}

	@Override
	public BCnProtocolRequestResponsibleUserGroup resolveProtocolRequestResponsibleUserGroup(BCcDataId aProtocolId, BCcDataId aUserId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		if (aUserId != null) {
			BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.NONE);

			BCcUserEO ownerUserEO = protocolHelper.resolveProtocolOwner(protocolEO);
			if (BCsObjectUtils.objectsEqual(userEO, ownerUserEO)) {
				return BCnProtocolRequestResponsibleUserGroup.OWNER;
			}

			boolean adminUserRoleExist = userEO.getUserRoleCollection().stream()
					.filter(e -> BCsObjectUtils.objectsEqual(e.getMarket(), protocolEO.getMarket()))
					.map(e -> e.getUserRoleDefinition().getUserRole())
					.anyMatch(BCnUserRole.NATIONAL_BACK_OFFICE::equals);

			if (adminUserRoleExist) {
				return BCnProtocolRequestResponsibleUserGroup.BACK_OFFICER;
			}
		}

		return BCnProtocolRequestResponsibleUserGroup.MANAGER;
	}

	@Override
	public void updateProtocolRequestState(BCiDataModificationContext aModificationContext, BCcDataId aProtocolRequestId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

		protocolRequestHelper.updateProtocolRequestState(aModificationContext, protocolRequestEO, BCsDateTimeUtils.createCurrentDate());
	}

	@Override
	public void generateProtocolRequestStateHistory(BCiDataModificationContext aModificationContext, BCcDataId aProtocolRequestId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

		protocolRequestHelper.insertProtocolRequestStateHistory(aModificationContext, protocolRequestEO, null);
	}

	@Override
	public void updateProtocolRequest(BCcDataId aProtocolRequestId, boolean aForceProtocolRequestCarModelUpdate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

		BCnProtocolRequestState protocolRequestState = protocolRequestEO.getProtocolRequestState();
		if (!protocolRequestEO.getProtocolRequestState().isOpen()) {
			throw new IllegalStateException("The protocol request data can be updated only for stil opened protocol request!");
		}

		BCcProtocolEO protocolEO = protocolRequestEO.getProtocol();

		protocolRequestEO.setProtocolDataSupported(true);
		protocolRequestEO.setCurrentProtocolValidSince(protocolEO.getValidSince());
		protocolRequestEO.setCurrentProtocolValidUntil(protocolEO.getValidUntil());
		protocolRequestEO.setCurrentProtocolFinancingType(protocolEO.getProtocolFinancingType());
		protocolRequestEO.setCurrentProtocolComment(protocolEO.getComment());

		if (!protocolRequestEO.isProtocolDataChanged()) {
			protocolRequestEO.setProtocolValidSince(protocolEO.getValidSince());
			protocolRequestEO.setProtocolValidUntil(protocolEO.getValidUntil());
			protocolRequestEO.setProtocolFinancingType(protocolEO.getProtocolFinancingType());
			protocolRequestEO.setProtocolComment(protocolEO.getComment());
		}

		/* Promo code */

		Map<BCcDataId, BCcProtocolRequestPromoCodeEO> promoCodeMap = protocolRequestEO.getProtocolRequestPromoCodeCollection().stream()
				.collect(Collectors.toMap(e -> e.getPromoCode().getPromoCodeId(), e -> e));
		for (BCcProtocolPromoCodeEO protocolPromoCodeEO : protocolEO.getProtocolPromoCodeCollection()) {
			BCcProtocolRequestPromoCodeEO protocolRequestPromoCodeEO = promoCodeMap.remove(protocolPromoCodeEO.getPromoCode().getPromoCodeId());
			if (protocolRequestPromoCodeEO == null) {
				protocolRequestPromoCodeEO = new BCcProtocolRequestPromoCodeEO();
				protocolRequestPromoCodeEO.setProtocolRequest(protocolRequestEO);
				protocolRequestPromoCodeEO.setPromoCode(protocolPromoCodeEO.getPromoCode());
				protocolRequestPromoCodeEO.setCurrentSelected(true);

				if (protocolRequestEO.isProtocolDataChanged()) {
					protocolRequestPromoCodeEO.setSelected(null);
					protocolRequestPromoCodeEO.setDeleted(true);
				}
				else {
					protocolRequestPromoCodeEO.setSelected(true);
					protocolRequestPromoCodeEO.setDeleted(false);
				}

				protocolDAO.insertProtocolRequestPromoCode(protocolRequestPromoCodeEO);
			}
			else {
				protocolRequestPromoCodeEO.setCurrentSelected(true);
			}
		}

		promoCodeMap.values().forEach(e -> {
			if (!protocolRequestEO.isProtocolDataChanged() || e.isDeleted()) {
				protocolDAO.deleteProtocolRequestPromoCode(e);
			}
			else {
				e.setCurrentSelected(false);
			}
		});

		/* Benefits */

		Map<String, BCcProtocolRequestBenefitEO> simpleBenefitMap = new HashMap<>();
		Map<BCcBenefitEO, BCcProtocolRequestBenefitEO> benefitMap = new HashMap<>();
		for (BCcProtocolRequestBenefitEO protocolRequestBenefitEO : protocolRequestEO.getProtocolRequestBenefitCollection()) {
			if (protocolRequestBenefitEO.getBenefit() != null) {
				benefitMap.put(protocolRequestBenefitEO.getBenefit(), protocolRequestBenefitEO);
			}
			else {
				simpleBenefitMap.put(protocolRequestBenefitEO.getBenefitName(), protocolRequestBenefitEO);
			}
		}

		for (BCcProtocolBenefitEO protocolBenefitEO : protocolEO.getProtocolBenefitCollection()) {
			BCcProtocolRequestBenefitEO protocolRequestBenefitEO;
			if (protocolBenefitEO.getBenefit() != null) {
				protocolRequestBenefitEO = benefitMap.remove(protocolBenefitEO.getBenefit());
			}
			else {
				protocolRequestBenefitEO = simpleBenefitMap.remove(protocolBenefitEO.getBenefitName());
			}
			if (protocolRequestBenefitEO == null) {
				protocolRequestBenefitEO = new BCcProtocolRequestBenefitEO();
				protocolRequestBenefitEO.setProtocolRequest(protocolRequestEO);
				protocolRequestBenefitEO.setBenefit(protocolBenefitEO.getBenefit());
				protocolRequestBenefitEO.setBenefitName(protocolBenefitEO.getBenefitName());

				if (protocolRequestEO.isProtocolDataChanged()) {
					protocolRequestBenefitEO.setSelected(null);
					protocolRequestBenefitEO.setDescription(null);
					protocolRequestBenefitEO.setDeleted(true);
				}
				else {
					protocolRequestBenefitEO.setSelected(true);
					protocolRequestBenefitEO.setDescription(protocolBenefitEO.getDescription());
					protocolRequestBenefitEO.setDeleted(false);
				}
				protocolRequestBenefitEO.setCurrentSelected(true);
				protocolRequestBenefitEO.setCurrentDescription(protocolBenefitEO.getDescription());
				protocolDAO.insertProtocolRequestBenefit(protocolRequestBenefitEO);
			}
			else {
				protocolRequestBenefitEO.setCurrentSelected(true);
			}
			protocolRequestBenefitEO.setCurrentSelected(true);
		}

		Stream.of(simpleBenefitMap.values().stream(), benefitMap.values().stream()).flatMap(e -> e)
				.forEach(e -> {
					if (!protocolRequestEO.isProtocolDataChanged() || e.isDeleted()) {
						protocolDAO.deleteProtocolRequestBenefit(e);
					}
					else {
						e.setCurrentSelected(false);
					}
				});

		boolean cancelStateChanged;
		if (BCnProtocolRequestType.REQUEST_FOR_CANCELLATION.equals(protocolRequestEO.getProtocolRequestType())) {
			cancelStateChanged = !BCnProtocolState.CANCELED.equals(protocolEO.getProtocolState());
		}
		else {
			cancelStateChanged = BCnProtocolState.CANCELED.equals(protocolEO.getProtocolState());
		}

		if (cancelStateChanged
				|| !BCsObjectUtils.objectsEqual(protocolRequestEO.getCurrentProtocolValidSince(), protocolRequestEO.getProtocolValidSince())
				|| !BCsObjectUtils.objectsEqual(protocolRequestEO.getCurrentProtocolValidUntil(), protocolRequestEO.getProtocolValidUntil())
				|| !BCsObjectUtils.objectsEqual(protocolRequestEO.getCurrentProtocolComment(), protocolRequestEO.getProtocolComment())
				|| protocolRequestEO.getProtocolRequestPromoCodeCollection().stream()
				.anyMatch(e -> !BCsObjectUtils.objectsEqual(e.getCurrentSelected(), e.getSelected()))
				|| protocolRequestEO.getProtocolRequestBenefitCollection().stream()
				.anyMatch(e -> !BCsObjectUtils.objectsEqual(e.getCurrentSelected(), e.getSelected())
						|| !BCsObjectUtils.objectsEqual(e.getCurrentDescription(), e.getDescription()))) {
			protocolRequestEO.setProtocolDataChanged(true);
		}
		else {
			protocolRequestEO.setProtocolDataChanged(false);
		}

		/* Validity period corrections */

		Date validUntil = protocolRequestEO.getProtocolValidUntil();
		Date validSince = BCsCommonUtils.resolveMinValue(
				BCsCommonUtils.resolveMaxValue(protocolRequestEO.getValidSince(), protocolRequestEO.getProtocolValidSince()),
				BCsCommonUtils.normalizeValidSince(validUntil));

		boolean validPeriodChanged = updateValue(validSince, protocolRequestEO.getValidSince(), protocolRequestEO::setValidSince, false);
		validPeriodChanged = updateValue(validUntil, protocolRequestEO.getValidUntil(), protocolRequestEO::setValidUntil, validPeriodChanged);

		if (validPeriodChanged || aForceProtocolRequestCarModelUpdate) {
			updateProtocolRequestCarModels(aProtocolRequestId, null);
		}
	}

	@Override
	public void updateProtocolRequestCarModelDataChangedFlag(BCcDataId aProtocolRequestId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

		BCnProtocolRequestState protocolRequestState = protocolRequestEO.getProtocolRequestState();
		if (!protocolRequestState.isOpen()) {
			throw new IllegalStateException("The protocol request data can be updated only for stil opened protocol request!");
		}

		boolean protocolCarModelDataChanged = protocolRequestEO.getProtocolRequestCarModelCollection().stream()
				.map(BCcProtocolRequestCarModelEO::getState)
				.anyMatch(e -> BCnProtocolRequestCarModelState.ACCEPTED.equals(e) || BCnProtocolRequestCarModelState.PENDING.equals(e));
		protocolRequestEO.setProtocolCarModelDataChanged(protocolCarModelDataChanged);
	}

	@Override
	public void updateProtocolRequestScoring(BCcDataId aProtocolRequestId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

		BCnProtocolRequestState protocolRequestState = protocolRequestEO.getProtocolRequestState();
		if (!protocolRequestState.isOpen()) {
			throw new IllegalStateException("The protocol request solicitation scoring can be updated only for stil opened protocol request!");
		}

		if (!BCnProtocolRequestType.SOLICITATION.equals(protocolRequestEO.getProtocolRequestType())) {
			return;
		}

		BCcProtocolRequestSolicitationEO protocolRequestSolicitationEO = protocolDAO.getProtocolRequestSolicitation(
				aProtocolRequestId, LockMode.NONE);
		BCcProtocolSolicitationEO protocolSolicitationEO = protocolRequestSolicitationEO.getProtocolSolicitation();

		Map<BCnScoringKpiType, BCcProtocolRequestSolicitationScoringKpiValueEO> scoringKpiValueMap = protocolRequestSolicitationEO.getProtocolRequestSolicitationScoringKpiValueCollection().stream()
				.collect(Collectors.toMap(e -> e.getScoringKpiValue().getScoringKpiVersion().getScoringKpi().getScoringKpiType(), e -> e));

		List<BCiProtocolSolicitationScoringKpiValue> scoringKpiValueList;
		if (protocolSolicitationEO == null
				|| !BCnProtocolSolicitationType.SCORING_GROUP_BASED.equals(protocolSolicitationEO.getProtocolSolicitationType())) {
			scoringKpiValueList = Collections.emptyList();
		}
		else {
			int carCount = protocolRequestSolicitationEO.getProtocolRequestCarModelCollection().stream()
					.map(e -> {
						if (BCnProtocolRequestCarModelState.REJECTED.equals(e.getState())) {
							return e.getCurrentCarCount();
						}

						return protocolRequestHelper.resolveProtocolRequestCarModelEffectiveData(e).getCarCount();
					})
					.mapToInt(e -> BCsCommonUtils.coalesce(e, 0)).sum();
			carCount = BCsCommonUtils.sumIntegers(carCount, protocolRequestSolicitationEO.getOtherCarModelsCount());
			int carPoolCarTotalCount = BCsCommonUtils.coalesce(protocolRequestSolicitationEO.getCarPoolTotalCount(), 0);

			scoringKpiValueList = resolveProtocolSolicitationScoringKpiValueList(
					protocolRequestEO.getProtocol().getMarket(),
					carCount,
					carPoolCarTotalCount);
		}

		for (BCiProtocolSolicitationScoringKpiValue kpiValue : scoringKpiValueList) {
			BCcProtocolRequestSolicitationScoringKpiValueEO protocolRequestSolicitationScoringKpiValueEO = scoringKpiValueMap.remove(kpiValue.getKpiType());
			if (protocolRequestSolicitationScoringKpiValueEO == null) {
				protocolRequestSolicitationScoringKpiValueEO = new BCcProtocolRequestSolicitationScoringKpiValueEO();
				protocolRequestSolicitationScoringKpiValueEO.setProtocolRequestSolicitation(protocolRequestSolicitationEO);
			}
			BCcScoringKpiValueEO scoringKpiValueEO = protocolDAO.getScoringKpiValue(kpiValue.getScoringKpiValueId(), LockMode.NONE);
			protocolRequestSolicitationScoringKpiValueEO.setScoringKpiValue(scoringKpiValueEO);
			protocolRequestSolicitationScoringKpiValueEO.setVolume(kpiValue.getVolume());

			if (protocolRequestSolicitationScoringKpiValueEO.getProtocolRequestSolicitationScoringKpiValueId() == null) {
				protocolDAO.insertProtocolRequestSolicitationScoringKpiValue(protocolRequestSolicitationScoringKpiValueEO);
			}
		}

		scoringKpiValueMap.values().forEach(protocolDAO::deleteProtocolRequestSolicitationScoringKpiValue);
	}

	@Override
	public void initializeProtocolRequest(BCiDataModificationContext aModificationContext, BCcDataId aProtocolRequestId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.PESSIMISTIC_WRITE);

		if (!BCnProtocolRequestState.INITIALIZATION.equals(protocolRequestEO.getProtocolRequestState())
				|| !BCnProtocolRequestType.SOLICITATION.equals(protocolRequestEO.getProtocolRequestType())) {
			throw new IllegalArgumentException("Protocol initialization is not supported!");
		}

		BCcUserEO userEO = resolveModificationUser(aModificationContext);

		protocolRequestEO.setProtocolRequestState(BCnProtocolRequestState.WAITING);
		protocolRequestEO.setProtocolRequestStateChangedBy(userEO);
		protocolRequestEO.setProtocolRequestStateChangedAt(BCsDateTimeUtils.createCurrentDate());

		protocolRequestHelper.insertProtocolRequestStateHistory(aModificationContext, protocolRequestEO, null);

		Collection<BCcProtocolRequestCarModelEO> protocolRequestCarModelCollection = protocolRequestEO.getProtocolRequestCarModelCollection();
		for (BCcProtocolRequestCarModelEO protocolRequestCarModelEO : protocolRequestCarModelCollection) {

			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = resolveRelevantProtocolBaseConditionCarModel(
					protocolRequestCarModelEO);
			Pair<BCnProtocolRequestCarModelState, String> newStateData = resolveProtocolRequestSolicitationCarModelInitState(
					protocolRequestCarModelEO.getProtocolCarModel(),
					protocolBaseConditionCarModelEO,
					protocolRequestCarModelEO.getCarModel(),
					protocolRequestCarModelEO.getState(),
					protocolRequestCarModelEO.getRequestedDiscount());

			protocolRequestCarModelEO.setState(newStateData.getKey());
			protocolRequestCarModelEO.setComment(BCsCommonUtils.concatenateValues(
					null,
					protocolRequestCarModelEO.getComment(),
					newStateData.getValue()));
		}

		BCcProtocolRequestSolicitationEO protocolRequestSolicitationEO = protocolDAO.getProtocolRequestSolicitation(
				aProtocolRequestId,
				LockMode.NONE);
		BCcProtocolSolicitationEO protocolSolicitationEO = protocolRequestSolicitationEO.getProtocolSolicitation();
		if (protocolSolicitationEO != null) {
			if (!protocolSolicitationEO.isManualSolicitation() && protocolSolicitationEO.isForcedManualSolicitation()) {
				protocolRequestEO.setComment(BCsLocalizator.getText(BCrgPSAFSBundle.CORE_PROTOCOL_FORCEDMANUALSOLICITATIONCOMMENT));
			}
		}
		updateProtocolRequestScoring(aProtocolRequestId);

		externalSystemNotifier.notifyExternalSystem(
				BCnExternalSystemNotificationType.PROTOCOL_REQUEST_STATE_UPDATE,
				protocolRequestEO.getProtocolRequestId());
	}

	private Pair<BCnProtocolRequestCarModelState, String> resolveProtocolRequestSolicitationCarModelInitState(
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
			BCcCarModelEO aCarModelEO,
			BCnProtocolRequestCarModelState aCurrentStateState,
			BigDecimal aRequestedDiscount) {

		if (!BCnProtocolRequestCarModelState.NONE.equals(aCurrentStateState)
				&& !BCnProtocolRequestCarModelState.PENDING.equals(aCurrentStateState)) {
			throw new IllegalStateException("Unsupported state [" + aCurrentStateState + "]");
		}

		if (BCnProtocolRequestCarModelState.NONE.equals(aCurrentStateState)) {
			String comment;
			if (aCarModelEO != null) {
				comment = BCsLocalizator.getText(BCrgPSAFSBundle.CORE_PROTOCOL_CARMODELREQUESTREJECTEDINVALIDMODEL);
			}
			else if (aProtocolCarModelEO != null) {
				comment = BCsLocalizator.getText(BCrgPSAFSBundle.CORE_PROTOCOL_CARMODELREQUESTREJECTEDDISCOUNTALREADYACCEPTED);
			}
			else {
				throw new IllegalStateException("Car model/protocol car model can not be both null in the [" + aCurrentStateState + "]");
			}

			return Pair.of(BCnProtocolRequestCarModelState.REJECTED, comment);
		}

		if (aProtocolCarModelEO != null) {
			BigDecimal currentDiscount = aProtocolCarModelEO.getDiscount();
			if (aRequestedDiscount == null || (currentDiscount != null && aRequestedDiscount.compareTo(currentDiscount) <= 0)) {
				return Pair.of(
						BCnProtocolRequestCarModelState.REJECTED,
						BCsLocalizator.getText(BCrgPSAFSBundle.CORE_PROTOCOL_CARMODELREQUESTREJECTEDDISCOUNTALREADYACCEPTED));
			}
		}

		if (aProtocolBaseConditionCarModelEO == null) {
			throw new IllegalStateException("Protocol base condition car model can not be null in the [" + aCurrentStateState + "]");
		}

		BigDecimal defaultDiscount = aProtocolBaseConditionCarModelEO.getDefaultDiscount();
		BCnProtocolRequestCarModelState newState;
		if (defaultDiscount != null && BCsCommonUtils.bigDecimalsEqual(defaultDiscount, aRequestedDiscount)) {
			newState = BCnProtocolRequestCarModelState.ACCEPTED;
		}
		else {
			newState = BCnProtocolRequestCarModelState.PENDING;
		}

		return Pair.of(newState, null);
	}

	@Override
	public void deleteProtocolRequestPendingTransactions(BCcDataId aProtocolRequestId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		/* Delete the pending transactions */
		List<BCcTransactionEO> transactionList = protocolDAO.getProtocolRequestTransactionList(aProtocolRequestId);
		if (!transactionList.isEmpty()) {
			for (BCcTransactionEO transactionEO : transactionList) {
				systemDAO.deleteTransaction(transactionEO);
			}
			systemDAO.flush();
		}
	}

	@Override
	public BCiProtocolRequestAssignmentData resolveProtocolRequestAssignmentData(
			BCcDataId aCustomerId,
			BCcDataId aMarketMandantId,
			BCcDataId aProtocolTypeId,
			BCnProtocolLevel aProtocolLevel,
			BCnProtocolSalesType aProtocolSalesType,
			List<BCcDataId> aPromoCodeIdList,
			Date aReferenceDate,
			boolean aIncludeRefusedProtocols) {

		if (aMarketMandantId == null || aPromoCodeIdList == null || aPromoCodeIdList.isEmpty() || aReferenceDate == null) {
			throw new IllegalArgumentException();
		}

		if (aCustomerId == null) {
			BCcProtocolBaseConditionEO protocolBaseConditionEO = findProtocolBaseCondition(
					aMarketMandantId,
					aProtocolTypeId,
					aProtocolLevel,
					aProtocolSalesType,
					aPromoCodeIdList,
					aReferenceDate);

			return new BCcProtocolRequestAssignmentData(
					protocolBaseConditionEO != null,
					null,
					protocolBaseConditionEO != null ? protocolBaseConditionEO.getProtocolBaseConditionId() : null);
		}

		BCnProtocolState[] protocolStates = BCnProtocolState.getOpenStates();
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		if (currentDate.after(aReferenceDate)) {
			protocolStates = Stream.concat(
					Stream.of(protocolStates),
					Stream.of(BCnProtocolState.EXPIRED)).distinct().toArray(BCnProtocolState[]::new);
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcProtocolEO> protocolList = protocolDAO.getProtocolList(
				null,
				aMarketMandantId,
				null,
				aCustomerId,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				BCcDateRange.of(null, aReferenceDate),
				BCcDateRange.of(aReferenceDate, null),
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				aPromoCodeIdList,
				null,
				null,
				null,
				null,
				null,
				protocolStates);

		if (protocolList.isEmpty()) {

			BCcProtocolBaseConditionEO protocolBaseConditionEO = findProtocolBaseCondition(
					aMarketMandantId,
					aProtocolTypeId,
					aProtocolLevel,
					aProtocolSalesType,
					aPromoCodeIdList,
					aReferenceDate);

			if (protocolBaseConditionEO != null) {
				if (aIncludeRefusedProtocols) {
					BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();
					List<BCcProtocolEO> refusedProtocolList = protocolDAO.getProtocolList(
							null,
							aMarketMandantId,
							Collections.singletonList(BCnDataOriginType.APPLICATION),
							aCustomerId,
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
							aPromoCodeIdList,
							List.of(protocolTypeEO.getProtocolTypeId()),
							null,
							null,
							null,
							null,
							BCnProtocolState.REFUSED);

					BCcProtocolEO refusedProtocolEO = refusedProtocolList.stream().filter(e -> {

						Set<BCcDataId> collect = e.getProtocolPromoCodeCollection().stream().map(aProtocolPromoCodeEO -> aProtocolPromoCodeEO.getPromoCode().getPromoCodeId()).collect(
								Collectors.toSet());
						return collect.containsAll(aPromoCodeIdList);

					}).max(Comparator.comparing(BCcProtocolEO::getProtocolStateChangedAt)).orElse(null);

					if (refusedProtocolEO != null) {
						return new BCcProtocolRequestAssignmentData(
								true,
								refusedProtocolEO.getProtocolId(),
								protocolBaseConditionEO.getProtocolBaseConditionId());
					}
				}
			}

			return new BCcProtocolRequestAssignmentData(
					protocolBaseConditionEO != null,
					null,
					protocolBaseConditionEO != null ? protocolBaseConditionEO.getProtocolBaseConditionId() : null);
		}

		if (protocolList.size() > 1) {
			return new BCcProtocolRequestAssignmentData(
					false,
					null,
					null);
		}
		BCcProtocolEO protocolEO = protocolList.get(0);
		BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = findProtocolBaseCondition(
				aMarketMandantId,
				aProtocolTypeId != null ? aProtocolTypeId : protocolTypeEO.getProtocolTypeId(),
				aProtocolLevel,
				aProtocolSalesType,
				aPromoCodeIdList,
				aReferenceDate);

		if (protocolBaseConditionEO == null) {
			return new BCcProtocolRequestAssignmentData(
					false,
					protocolEO.getProtocolId(),
					null);
		}

		if ((aProtocolTypeId != null && !BCsObjectUtils.objectsEqual(protocolTypeEO.getProtocolTypeId(), aProtocolTypeId))
				|| (aProtocolLevel != null && !BCsObjectUtils.objectsEqual(protocolTypeEO.getProtocolLevel(), aProtocolLevel))
				|| (aProtocolSalesType != null && !BCsObjectUtils.objectsEqual(protocolTypeEO.getProtocolSalesType(), aProtocolSalesType))) {

			return new BCcProtocolRequestAssignmentData(
					false,
					protocolEO.getProtocolId(),
					protocolBaseConditionEO.getProtocolBaseConditionId());
		}

		Set<BCcDataId> promoCodeIdSet = protocolEO.getProtocolPromoCodeCollection().stream()
				.map(e -> e.getPromoCode().getPromoCodeId())
				.collect(Collectors.toSet());

		boolean containsAllPromoCodes = promoCodeIdSet.containsAll(aPromoCodeIdList);
		if (!containsAllPromoCodes) {
			return new BCcProtocolRequestAssignmentData(
					false,
					protocolEO.getProtocolId(),
					protocolBaseConditionEO.getProtocolBaseConditionId());
		}

		return new BCcProtocolRequestAssignmentData(
				true,
				protocolEO.getProtocolId(),
				protocolBaseConditionEO.getProtocolBaseConditionId());
	}

	private BCcProtocolBaseConditionEO findProtocolBaseCondition(
			BCcDataId aMarketMandantId,
			BCcDataId aProtocolTypeId,
			BCnProtocolLevel aProtocolLevel,
			BCnProtocolSalesType aProtocolSalesType,
			List<BCcDataId> aPromoCodeIdList,
			Date aReferenceDate) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcProtocolBaseConditionEO> protocolBaseConditionList = protocolDAO.getProtocolBaseConditionList(
				aMarketMandantId,
				aProtocolTypeId,
				aProtocolLevel,
				aProtocolSalesType,
				aPromoCodeIdList,
				aReferenceDate,
				BCnProtocolBaseConditionState.getReleasedStateSet());

		if (protocolBaseConditionList.isEmpty()) {
			return null;
		}

		if (protocolBaseConditionList.size() == 1) {
			BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolBaseConditionList.get(0);
			Set<BCcDataId> promoCodeIdSet = protocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream()
					.map(BCcProtocolBaseConditionPromoCodeEO::getPromoCode)
					.map(BCcPromoCodeEO::getPromoCodeId)
					.collect(Collectors.toSet());

			if (!promoCodeIdSet.containsAll(aPromoCodeIdList)) {
				return null;
			}
			return protocolBaseConditionEO;
		}

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolBaseConditionList.stream()
				.map(aProtocolBaseConditionEO -> {
					Set<BCcDataId> promoCodeIdSet = new HashSet<>();
					Set<BCcDataId> defaultPromoCodeIdSet = new HashSet<>();

					aProtocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection()
							.forEach(aProtocolBaseConditionPromoCodeEO -> {
								BCcDataId promoCodeId = aProtocolBaseConditionPromoCodeEO.getPromoCode().getPromoCodeId();

								promoCodeIdSet.add(promoCodeId);
								if (aProtocolBaseConditionPromoCodeEO.isDefault()) {
									defaultPromoCodeIdSet.add(promoCodeId);
								}
							});
					return new ImmutableTriple<>(aProtocolBaseConditionEO, promoCodeIdSet, defaultPromoCodeIdSet);
				})
				.filter(e -> e.getMiddle().containsAll(aPromoCodeIdList))
				.map(e -> {
					int matchingDefaultPromoCodeCount = CollectionUtils.intersection(e.getRight(), aPromoCodeIdList).size();
					return Pair.of(e.getLeft(), matchingDefaultPromoCodeCount);
				})
				.sorted(Comparator.comparing((Function<Pair<BCcProtocolBaseConditionEO, Integer>, Boolean>) e -> {
									BCcProtocolBaseConditionEO locProtocolBaseConditionEO = e.getLeft();
									return BCnDataOriginType.APPLICATION.equals(locProtocolBaseConditionEO.getOriginType());
								}).reversed()
								.thenComparing(Comparator.comparing((Function<Pair<BCcProtocolBaseConditionEO, Integer>, Boolean>) e -> {
									BCcProtocolTypeEO protocolTypeEO = e.getLeft().getProtocolType();
									return BCnProtocolCarModelSetType.STANDARD.equals(protocolTypeEO.getCarModelSetType());
								}).reversed())
								.thenComparing(Comparator.comparing((Function<Pair<BCcProtocolBaseConditionEO, Integer>, Integer>) Pair::getRight).reversed())
								.thenComparing(Comparator.comparing((Function<Pair<BCcProtocolBaseConditionEO, Integer>, Boolean>)
										e -> {
											BCcCarModelSetEO carModelSet = e.getLeft().getCarModelSet();
											return carModelSet != null && carModelSet.isAvailableForDealers();
										}).reversed())
								.thenComparing(Comparator.comparing((Function<Pair<BCcProtocolBaseConditionEO, Integer>, Date>) e -> e.getLeft().getValidUntil()).reversed())
								.thenComparing(e -> e.getLeft().getProtocolBaseConditionId())
				)
				.map(Pair::getLeft)
				.findFirst()
				.orElse(null);

		return protocolBaseConditionEO;
	}

	@Override
	public BCcDataId findProtocolRequestCarModel(BCcDataId aProtocolRequestId, String aCarModelCode) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);
		BCcProtocolTypeEO protocolTypeEO = protocolRequestEO.getProtocolBaseCondition().getProtocolType();

		BCcCarModelEO carModelEO = carModelDAO.findCarModelByCode(protocolTypeEO.getMarketMandantId(), aCarModelCode);
		if (carModelEO == null) {
			return null;
		}

		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolRequestEO.getProtocolRequestCarModelCollection().stream()
				.filter(e -> BCsCommonDaoUtils.resolveIsSameCarModel(
						resolveRelevantCarModel(e),
						carModelEO)).findFirst().orElse(null);

		return protocolRequestCarModelEO != null ? protocolRequestCarModelEO.getProtocolRequestCarModelId() : null;
	}

	@Override
	public BCcDataId resolveRelevantCarModelForProtocolRequestCarModel(BCcDataId aProtocolRequestCarModelId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				LockMode.NONE);
		BCcCarModelEO carModelEO = resolveRelevantCarModel(protocolRequestCarModelEO);
		return carModelEO.getCarModelId();
	}

	@Override
	public void createProtocolRequestCarModels(
			BCcDataId aProtocolRequestId,
			Stream<BCiProtocolRequestCarModelCreationData> aProtocolRequestCarModelCreationDataStream) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);
		if (!protocolRequestEO.getProtocolRequestCarModelCollection().isEmpty()) {
			throw new IllegalStateException("The protocol request [" + aProtocolRequestId + "] has been already generated!");
		}

		BCcProtocolEO protocolEO = protocolRequestEO.getProtocol();
		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolRequestEO.getProtocolBaseCondition();
		BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();

		Map<BCcDataId, BCcProtocolBaseConditionCarModelEO> protocolBaseConditionCarModelMap = protocolBaseConditionEO.getProtocolBaseConditionCarModelCollection().stream()
				.filter(e -> e.getProtocol() == null || BCsObjectUtils.objectsEqual(e.getProtocol(), protocolEO))
				.collect(Collectors.toMap(e -> e.getCarModel().getCarModelId(), e -> e));

		List<BCcProtocolCarModelEO> protocolCarModelList = protocolDAO.getProtocolCarModelList(
				protocolEO.getProtocolId(),
				null,
				protocolRequestEO.getValidSince(),
				protocolRequestEO.getValidSince(),
				null,
				null,
				null,
				null,
				null, false);

		Map<BCcDataId, BCcProtocolCarModelEO> protocolCarModelMap = protocolCarModelList.stream()
				.collect(Collectors.toMap(e -> e.getProtocolBaseConditionCarModel().getCarModel().getCarModelId(), e -> e));

		BCcMonthYear monthYear = BCsDateTimeUtils.createMonthYearOfDate(
				protocolRequestEO.getValidSince(),
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		aProtocolRequestCarModelCreationDataStream.forEach(aProtocolRequestCarModelCreationData -> {

			BCcCarModelEO carModelEO = carModelDAO.getCarModel(aProtocolRequestCarModelCreationData.getCarModelId(), LockMode.NONE);
			BCcProtocolCarModelEO protocolCarModelEO = protocolCarModelMap.get(aProtocolRequestCarModelCreationData.getCarModelId());
			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolBaseConditionCarModelMap.get(
					aProtocolRequestCarModelCreationData.getCarModelId());

			if (protocolBaseConditionCarModelEO == null) {
				protocolBaseConditionCarModelEO = findProtocolBaseConditionCarModel(
						protocolBaseConditionEO,
						carModelEO,
						protocolEO.getProtocolId());
			}

			createProtocolRequestCarModel(
					protocolRequestEO,
					monthYear,
					protocolTypeEO.getMarketMandant(),
					protocolCarModelEO,
					protocolBaseConditionCarModelEO,
					carModelEO,
					aProtocolRequestCarModelCreationData.getRequestedCarCount(),
					aProtocolRequestCarModelCreationData.getRequestedDiscount(),
					aProtocolRequestCarModelCreationData.getRequestedDiscountType(),
					aProtocolRequestCarModelCreationData.getRequestedDealerRestMargin(),
					aProtocolRequestCarModelCreationData.getRequestedDealerRestMarginAmount(),
					aProtocolRequestCarModelCreationData.getOriginalRequestedCarCount(),
					aProtocolRequestCarModelCreationData.getOriginalRequestedDiscount(),
					aProtocolRequestCarModelCreationData.getOriginalRequestedDiscountType(),
					aProtocolRequestCarModelCreationData.getComment(),
					aProtocolRequestCarModelCreationData.getProtocolRequestCarModelOptionCollection(),
					aProtocolRequestCarModelCreationData.getProtocolRequestCarModelVersionCollection());
		});

		updateProtocolRequestCarModelDataChangedFlag(aProtocolRequestId);
	}

	@Override
	public BCcDataId addProtocolRequestCarModel(
			BCcDataId aProtocolRequestId,
			BCcDataId aProtocolBaseConditionCarModelId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);
		BCcProtocolEO protocolEO = protocolRequestEO.getProtocol();
		BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();
		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
				aProtocolBaseConditionCarModelId,
				LockMode.NONE);

		BCcProtocolCarModelEO protocolCarModelEO = null;
		BCcCarModelEO carModelEO = protocolBaseConditionCarModelEO.getCarModel();
		List<BCcProtocolCarModelEO> protocolCarModelList = protocolDAO.getProtocolCarModelList(
				protocolEO.getProtocolId(),
				null,
				protocolRequestEO.getValidSince(),
				protocolRequestEO.getValidSince(),
				null,
				carModelEO.getCarModelId(),
				null,
				null,
				null, false);

		if (protocolCarModelList.size() > 1) {
			throw new IllegalStateException("Duplicated protocol car models in the same period");
		}

		if (!protocolCarModelList.isEmpty()) {
			protocolCarModelEO = protocolCarModelList.get(0);
		}

		List<BCcProtocolRequestCarModelOptionData> protocolRequestCarModelOptionDataList = null;
		if (protocolCarModelEO == null) {
			protocolRequestCarModelOptionDataList = resolveDefaultProtocolRequestCarModelOptions(
					protocolBaseConditionCarModelEO.getProtocolBaseCondition(),
					carModelEO);
		}

		List<BCcProtocolRequestCarModelVersionData> protocolRequestCarModelVersionDataList = null;
		BCcCarModelVersionEO defaultCarModelVersionEO = resolveDefaultCarModelVersion(protocolBaseConditionCarModelEO);
		if (protocolCarModelEO == null && defaultCarModelVersionEO != null) {
			protocolRequestCarModelVersionDataList = List.of(new BCcProtocolRequestCarModelVersionData(
					defaultCarModelVersionEO,
					null,
					null,
					true,
					0,
					false));
		}

		BCcMonthYear monthYear = BCsDateTimeUtils.createMonthYearOfDate(
				protocolRequestEO.getValidSince(),
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = createProtocolRequestCarModel(
				protocolRequestEO,
				monthYear,
				protocolTypeEO.getMarketMandant(),
				protocolCarModelEO,
				protocolBaseConditionCarModelEO,
				carModelEO,
				protocolCarModelEO != null ? protocolCarModelEO.getCarCount() : null,
				protocolCarModelEO != null ? protocolCarModelEO.getDiscount() : null,
				protocolCarModelEO != null ? protocolCarModelEO.getDiscountType() : null,
				protocolCarModelEO != null ? protocolCarModelEO.getDealerRestMargin() : null,
				protocolCarModelEO != null ? protocolCarModelEO.getDealerRestMarginAmount() : null,
				null,
				null,
				null,
				null,
				protocolRequestCarModelOptionDataList,
				protocolRequestCarModelVersionDataList);

		return protocolRequestCarModelEO.getProtocolRequestCarModelId();
	}

	private List<BCcProtocolRequestCarModelOptionData> resolveDefaultProtocolRequestCarModelOptions(
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcCarModelEO aCarModelEO) {

		Map<BCcExternalCarModelOptionEO, BigDecimal> defaultOptionDiscountMap = aProtocolBaseConditionEO.getProtocolBaseConditionOptionCollection().stream()
				.filter(e -> e.getDiscount() != null)
				.collect(Collectors.toMap(
						BCcProtocolBaseConditionOptionEO::getExternalCarModelOption,
						BCcProtocolBaseConditionOptionEO::getDiscount));

		List<BCcProtocolRequestCarModelOptionData> protocolRequestCarModelOptionDataList = new ArrayList<>();
		aCarModelEO.getCarModelOptionCollection().stream().filter(e -> defaultOptionDiscountMap.containsKey(e.getExternalCarModelOption()))
				.forEach(
						e -> protocolRequestCarModelOptionDataList.add(new BCcProtocolRequestCarModelOptionData(
								e,
								null,
								null,
								null,
								defaultOptionDiscountMap.containsKey(e.getExternalCarModelOption()),
								defaultOptionDiscountMap.get(e.getExternalCarModelOption()),
								null,
								null)));

		return protocolRequestCarModelOptionDataList.isEmpty() ? null : protocolRequestCarModelOptionDataList;
	}

	private BCcProtocolRequestCarModelEO createProtocolRequestCarModel(
			BCcProtocolRequestEO aProtocolRequestEO,
			BCcMonthYear aMonthYear,
			BCcMarketMandantEO aMarketMandantEO,
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
			BCcCarModelEO aCarModelEO,
			Integer aRequestedCarCount,
			BigDecimal aRequestedDiscount,
			BCnDiscountType aRequestedDiscountType,
			BigDecimal aRequestedDealerRestMargin,
			BigDecimal aRequestedDealerRestMarginAmount,
			Integer aOriginalRequestedCarCount,
			BigDecimal aOriginalRequestedDiscount,
			BCnDiscountType aOriginalRequestedDiscountType,
			String aComment,
			Collection<? extends BCiProtocolRequestCarModelOptionData> aProtocolRequestCarModelOptionCollection,
			Collection<? extends BCiProtocolRequestCarModelVersionData> aProtocolRequestCarModelVersionCollection) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		String protocolRequestCarModelCode = getBusinessCodeGeneratorProvider().generateProtocolRequestCarModelCode(
				aMarketMandantEO.getMarketMandantId(),
				aMonthYear.getYear(),
				aMonthYear.getMonth());

		BCcProtocolRequestCarModelData protocolRequestCarModelData = recalculateProtocolRequestCarModel(
				aProtocolRequestEO,
				aProtocolCarModelEO,
				aProtocolBaseConditionCarModelEO,
				aCarModelEO,
				aRequestedCarCount,
				aRequestedDiscount,
				aRequestedDiscountType,
				aRequestedDealerRestMargin,
				aRequestedDealerRestMarginAmount,
				false,
				aOriginalRequestedCarCount,
				aOriginalRequestedDiscount,
				aOriginalRequestedDiscountType,
				null,
				aProtocolCarModelEO != null ? aProtocolCarModelEO.getValidUntil() : aProtocolRequestEO.getValidUntil(),
				aProtocolRequestCarModelOptionCollection,
				aProtocolRequestCarModelVersionCollection);

		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = new BCcProtocolRequestCarModelEO();
		protocolRequestCarModelEO.setProtocolRequest(aProtocolRequestEO);
		protocolRequestCarModelEO.setProtocolRequestCarModelCode(protocolRequestCarModelCode);
		protocolRequestCarModelEO.setProtocolCarModel(protocolRequestCarModelData.getProtocolCarModel());
		protocolRequestCarModelEO.setProtocolBaseConditionCarModel(protocolRequestCarModelData.getProtocolBaseConditionCarModel());
		protocolRequestCarModelEO.setCarModel(protocolRequestCarModelData.getCarModel());
		protocolRequestCarModelEO.setProfitabilityStudyCarModel(null);
		protocolRequestCarModelEO.setCurrentCarCount(protocolRequestCarModelData.getCurrentCarCount());
		protocolRequestCarModelEO.setCurrentDiscount(protocolRequestCarModelData.getCurrentDiscount());
		protocolRequestCarModelEO.setCurrentDiscountType(protocolRequestCarModelData.getCurrentDiscountType());
		protocolRequestCarModelEO.setCurrentDealerRestMargin(protocolRequestCarModelData.getCurrentDealerRestMargin());
		protocolRequestCarModelEO.setCurrentDealerRestMarginAmount(protocolRequestCarModelData.getCurrentDealerRestMarginAmount());
		protocolRequestCarModelEO.setValidSince(protocolRequestCarModelData.getValidSince());
		protocolRequestCarModelEO.setValidUntil(protocolRequestCarModelData.getValidUntil());
		protocolRequestCarModelEO.setTransformType(protocolRequestCarModelData.getTransformType());
		protocolRequestCarModelEO.setCarModelOptionDataChanged(protocolRequestCarModelData.isCarModelOptionDataChanged());
		protocolRequestCarModelEO.setCarModelVersionDataChanged(protocolRequestCarModelData.isCarModelVersionDataChanged());
		protocolRequestCarModelEO.setOriginalRequestedCarCount(protocolRequestCarModelData.getOriginalRequestedCarCount());
		protocolRequestCarModelEO.setOriginalRequestedDiscount(protocolRequestCarModelData.getOriginalRequestedDiscount());
		protocolRequestCarModelEO.setOriginalRequestedDiscountType(protocolRequestCarModelData.getOriginalRequestedDiscountType());
		protocolRequestCarModelEO.setRequestedCarCount(protocolRequestCarModelData.getRequestedCarCount());
		protocolRequestCarModelEO.setRequestedDiscount(protocolRequestCarModelData.getRequestedDiscount());
		protocolRequestCarModelEO.setRequestedDiscountType(protocolRequestCarModelData.getRequestedDiscountType());
		protocolRequestCarModelEO.setRequestedDealerRestMargin(protocolRequestCarModelData.getRequestedDealerRestMargin());
		protocolRequestCarModelEO.setRequestedDealerRestMarginAmount(protocolRequestCarModelData.getRequestedDealerRestMarginAmount());
		protocolRequestCarModelEO.setComment(aComment);
		protocolRequestCarModelEO.setFleetSalesInconsistency(false);
		protocolRequestCarModelEO.setProfleetsInconsistency(false);
		protocolRequestCarModelEO.setState(protocolRequestCarModelData.getState());

		protocolRequestCarModelEO = protocolDAO.insertProtocolRequestCarModel(protocolRequestCarModelEO);
		updateProtocolRequestCarModelOptions(protocolRequestCarModelEO, protocolRequestCarModelData.getProtocolRequestCarModelOptionList());
		updateProtocolRequestCarModelVersions(protocolRequestCarModelEO, protocolRequestCarModelData.getProtocolRequestCarModelVersionList());

		return protocolRequestCarModelEO;
	}

	private BCnProtocolRequestExtendedTransformType resolveProtocolRequestExtendedTransformType(
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
			BCcCarModelEO aCarModelEO,
			Integer aRequestedCarCount,
			BigDecimal aRequestedDiscount,
			BCnDiscountType aRequestedDiscountType,
			BigDecimal aRequestedDealerRestMargin,
			BigDecimal aRequestedDealerRestMarginAmount,
			boolean aConsiderNullRequestedDiscountData,
			Date aForcedValidSince,
			Date aValidUntil,
			boolean aIsCarModelOptionDataChanged,
			boolean aIsCarModelVersionDataChanged) {

		if (aProtocolCarModelEO != null) {
			if ((aRequestedCarCount != null || aConsiderNullRequestedDiscountData)
					&& !BCsObjectUtils.objectsEqual(aRequestedCarCount, aProtocolCarModelEO.getCarCount())) {
				return BCnProtocolRequestExtendedTransformType.CHANGED_DISCOUNT;
			}

			if ((aRequestedDiscount != null || aConsiderNullRequestedDiscountData)
					&& !BCsCommonUtils.bigDecimalsEqual(aRequestedDiscount, aProtocolCarModelEO.getDiscount())) {
				return BCnProtocolRequestExtendedTransformType.CHANGED_DISCOUNT;
			}

			if (aRequestedDiscountType != null && !BCsObjectUtils.objectsEqual(aRequestedDiscountType, aProtocolCarModelEO.getDiscountType())) {
				return BCnProtocolRequestExtendedTransformType.CHANGED_DISCOUNT;
			}

			if ((aRequestedDealerRestMargin != null || aConsiderNullRequestedDiscountData)
					&& !BCsCommonUtils.bigDecimalsEqual(aRequestedDealerRestMargin, aProtocolCarModelEO.getDealerRestMargin())) {
				return BCnProtocolRequestExtendedTransformType.CHANGED_DISCOUNT;
			}

			if ((aRequestedDealerRestMarginAmount != null || aConsiderNullRequestedDiscountData)
					&& !BCsCommonUtils.bigDecimalsEqual(aRequestedDealerRestMarginAmount, aProtocolCarModelEO.getDealerRestMarginAmount())) {
				return BCnProtocolRequestExtendedTransformType.CHANGED_DISCOUNT;
			}

			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = aProtocolCarModelEO.getProtocolBaseConditionCarModel();
			if (aProtocolBaseConditionCarModelEO != null
					&& !BCsCommonDaoUtils.resolveIsSameCarModel(
					protocolBaseConditionCarModelEO.getCarModel(),
					aProtocolBaseConditionCarModelEO.getCarModel())) {
				return BCnProtocolRequestExtendedTransformType.REPLACE_CAR_MODEL;
			}

			if (!aIsCarModelOptionDataChanged && !aIsCarModelVersionDataChanged) {
				if (aForcedValidSince != null) {
					return BCnProtocolRequestExtendedTransformType.CHANGED_VALIDITY;
				}

				if (aValidUntil != null && !BCsObjectUtils.objectsEqual(aValidUntil, aProtocolCarModelEO.getValidUntil())) {
					return BCnProtocolRequestExtendedTransformType.CHANGED_VALIDITY;
				}
			}

			if (aIsCarModelOptionDataChanged || aIsCarModelVersionDataChanged) {
				return BCnProtocolRequestExtendedTransformType.CHANGED_CAR_MODEL_OPTIONS_OR_VERSIONS;
			}

			return BCnProtocolRequestExtendedTransformType.NO_CHANGE;
		}

		if (aProtocolBaseConditionCarModelEO != null) {
			return BCnProtocolRequestExtendedTransformType.NEW_CAR_MODEL;
		}

		if (aCarModelEO != null) {
			return BCnProtocolRequestExtendedTransformType.UNSUPPORTED_CAR_MODEL;
		}
		throw new IllegalStateException("Unsupported transform type!");
	}

	private BCcProtocolRequestCarModelAssignmentData<BCcProtocolRequestCarModelOptionData> resolveProtocolRequestCarModelOptionData(
			BCcProtocolCarModelEO aProtocolCarModelEO,
			Collection<? extends BCiProtocolRequestCarModelOptionData> aSourceProtocolRequestCarModelOptionCollection) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		Collection<BCcProtocolCarModelOptionEO> protocolCarModelOptionCollection;
		if (aProtocolCarModelEO != null) {
			protocolCarModelOptionCollection = aProtocolCarModelEO.getProtocolCarModelOptionCollection();
		}
		else {
			protocolCarModelOptionCollection = new ArrayList<>();
		}

		Map<BCcDataId, BCiProtocolRequestCarModelOptionData> carModelOptionMap;
		if (aSourceProtocolRequestCarModelOptionCollection != null) {
			carModelOptionMap = aSourceProtocolRequestCarModelOptionCollection.stream().collect(
					Collectors.toMap(
							e -> {
								BCcCarModelOptionEO carModelOptionEO = carModelDAO.getCarModelOption(e.getCarModelOptionId(), LockMode.NONE);
								return carModelOptionEO.getExternalCarModelOptionId();
							},
							e -> e));
		}
		else {
			carModelOptionMap = new HashMap<>();
		}

		boolean isCarModelOptionDataChanged = false;
		List<BCcProtocolRequestCarModelOptionData> protocolRequestCarModelOptionDataList = new ArrayList<>();
		for (BCcProtocolCarModelOptionEO protocolCarModelOptionEO : protocolCarModelOptionCollection) {

			BCcCarModelOptionEO carModelOptionEO = protocolCarModelOptionEO.getCarModelOption();
			BCiProtocolRequestCarModelOptionData sourceProtocolRequestCarModelOptionData = carModelOptionMap.remove(carModelOptionEO.getExternalCarModelOptionId());

			Boolean currentSelected = protocolCarModelOptionEO.getSelected();
			BigDecimal currentDiscount = protocolCarModelOptionEO.getDiscount();
			BigDecimal currentDiscountAmount = protocolCarModelOptionEO.getDiscountAmount();

			Boolean selected;
			BigDecimal discount;
			BigDecimal discountAmount;
			Boolean isDeleted;
			if (sourceProtocolRequestCarModelOptionData == null) {
				selected = protocolCarModelOptionEO.getSelected();
				discount = protocolCarModelOptionEO.getDiscount();
				discountAmount = protocolCarModelOptionEO.getDiscountAmount();
				isDeleted = false;
			}
			else {
				boolean isOptionDataChanged = resolveIsProtocolRequestCarModelOptionChanged(sourceProtocolRequestCarModelOptionData);
				if (isOptionDataChanged) {
					selected = sourceProtocolRequestCarModelOptionData.getSelected();
					discount = sourceProtocolRequestCarModelOptionData.getDiscount();
					discountAmount = sourceProtocolRequestCarModelOptionData.getDiscountAmount();
				}
				else {
					selected = protocolCarModelOptionEO.getSelected();
					discount = protocolCarModelOptionEO.getDiscount();
					discountAmount = protocolCarModelOptionEO.getDiscountAmount();
				}
				isDeleted = sourceProtocolRequestCarModelOptionData.getDeleted();
			}

			BCcProtocolRequestCarModelOptionData protocolRequestCarModelOptionData = new BCcProtocolRequestCarModelOptionData(
					carModelOptionEO,
					currentSelected,
					currentDiscount,
					currentDiscountAmount,
					selected,
					discount,
					discountAmount,
					isDeleted);

			isCarModelOptionDataChanged =
					isCarModelOptionDataChanged || resolveIsProtocolRequestCarModelOptionChanged(protocolRequestCarModelOptionData);
			protocolRequestCarModelOptionDataList.add(protocolRequestCarModelOptionData);
		}

		for (BCiProtocolRequestCarModelOptionData sourceProtocolRequestCarModelOptionData : carModelOptionMap.values()) {
			if (Boolean.TRUE.equals(sourceProtocolRequestCarModelOptionData.getDeleted())) {
				continue;
			}
			boolean isProtocolRequestCarModelOptionChanged = resolveIsProtocolRequestCarModelOptionChanged(
					sourceProtocolRequestCarModelOptionData);
			if (!isProtocolRequestCarModelOptionChanged) {
				continue;
			}
			isCarModelOptionDataChanged = true;

			BCcCarModelOptionEO carModelOptionEO = carModelDAO.getCarModelOption(
					sourceProtocolRequestCarModelOptionData.getCarModelOptionId(),
					LockMode.NONE);

			BCcProtocolRequestCarModelOptionData protocolRequestCarModelOptionData = new BCcProtocolRequestCarModelOptionData(
					carModelOptionEO,
					null,
					null,
					null,
					sourceProtocolRequestCarModelOptionData.getSelected(),
					sourceProtocolRequestCarModelOptionData.getDiscount(),
					sourceProtocolRequestCarModelOptionData.getDiscountAmount(),
					false);
			protocolRequestCarModelOptionDataList.add(protocolRequestCarModelOptionData);
		}

		return new BCcProtocolRequestCarModelAssignmentData<>(isCarModelOptionDataChanged, protocolRequestCarModelOptionDataList);
	}

	private BCcProtocolRequestCarModelAssignmentData<BCcProtocolRequestCarModelVersionData> resolveProtocolRequestCarModelVersionData(
			BCcProtocolCarModelEO aProtocolCarModelEO,
			Collection<? extends BCiProtocolRequestCarModelVersionData> aSourceProtocolRequestCarModelVersionCollection) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		Collection<BCcProtocolCarModelVersionEO> protocolCarModelVersionCollection;
		if (aProtocolCarModelEO != null) {
			protocolCarModelVersionCollection = aProtocolCarModelEO.getProtocolCarModelVersionCollection();
		}
		else {
			protocolCarModelVersionCollection = new ArrayList<>();
		}

		Map<BCcDataId, BCiProtocolRequestCarModelVersionData> carModelVersionMap;
		if (aSourceProtocolRequestCarModelVersionCollection != null) {
			carModelVersionMap = aSourceProtocolRequestCarModelVersionCollection.stream().collect(
					Collectors.toMap(
							e -> {
								BCcDataId carModelVersionId = e.getCarModelVersionId();
								BCcCarModelVersionEO carModelVersionEO = carModelDAO.getCarModelVersion(carModelVersionId, LockMode.NONE);
								return carModelVersionEO.getExternalCarModelVersion().getExternalCarModelVersionId();
							},
							e -> e));
		}
		else {
			carModelVersionMap = new HashMap<>();
		}

		boolean isCarModelVersionDataChanged = false;
		List<BCcProtocolRequestCarModelVersionData> protocolRequestCarModelVersionDataList = new ArrayList<>();
		for (BCcProtocolCarModelVersionEO protocolCarModelVersionEO : protocolCarModelVersionCollection) {

			BCcCarModelVersionEO carModelVersionEO = protocolCarModelVersionEO.getCarModelVersion();
			BCcExternalCarModelVersionEO externalCarModelVersionEO = carModelVersionEO.getExternalCarModelVersion();

			BCiProtocolRequestCarModelVersionData sourceProtocolRequestCarModelVersionData = carModelVersionMap.remove(externalCarModelVersionEO.getExternalCarModelVersionId());

			Boolean currentIsSelected = protocolCarModelVersionEO.getSelected();
			Integer currentCarCount = protocolCarModelVersionEO.getCarCount();

			Boolean isSelected;
			Integer carCount;
			Boolean isDeleted;
			if (sourceProtocolRequestCarModelVersionData == null) {
				isSelected = protocolCarModelVersionEO.getSelected();
				carCount = protocolCarModelVersionEO.getCarCount();
				isDeleted = false;
			}
			else {
				boolean isVersionDataChanged = resolveIsProtocolRequestCarModelVersionChanged(sourceProtocolRequestCarModelVersionData);
				if (isVersionDataChanged) {
					isSelected = sourceProtocolRequestCarModelVersionData.getSelected();
					carCount = sourceProtocolRequestCarModelVersionData.getCarCount();
				}
				else {
					isSelected = protocolCarModelVersionEO.getSelected();
					carCount = protocolCarModelVersionEO.getCarCount();
				}
				isDeleted = sourceProtocolRequestCarModelVersionData.getDeleted();
			}

			BCcProtocolRequestCarModelVersionData protocolRequestCarModelVersionData = new BCcProtocolRequestCarModelVersionData(
					carModelVersionEO,
					currentIsSelected,
					currentCarCount,
					isSelected,
					carCount,
					isDeleted);

			isCarModelVersionDataChanged =
					isCarModelVersionDataChanged || resolveIsProtocolRequestCarModelVersionChanged(protocolRequestCarModelVersionData);
			protocolRequestCarModelVersionDataList.add(protocolRequestCarModelVersionData);
		}

		for (BCiProtocolRequestCarModelVersionData sourceProtocolRequestCarModelVersionData : carModelVersionMap.values()) {
			if (Boolean.TRUE.equals(sourceProtocolRequestCarModelVersionData.getDeleted())) {
				continue;
			}

			boolean isProtocolRequestCarModelVersionChanged = resolveIsProtocolRequestCarModelVersionChanged(
					sourceProtocolRequestCarModelVersionData);
			if (!isProtocolRequestCarModelVersionChanged) {
				continue;
			}
			isCarModelVersionDataChanged = true;

			BCcCarModelVersionEO carModelVersionEO = carModelDAO.getCarModelVersion(
					sourceProtocolRequestCarModelVersionData.getCarModelVersionId(),
					LockMode.NONE);

			BCcProtocolRequestCarModelVersionData protocolRequestCarModelVersionData = new BCcProtocolRequestCarModelVersionData(
					carModelVersionEO,
					null,
					null,
					sourceProtocolRequestCarModelVersionData.getSelected(),
					sourceProtocolRequestCarModelVersionData.getCarCount(),
					false);
			protocolRequestCarModelVersionDataList.add(protocolRequestCarModelVersionData);
		}

		return new BCcProtocolRequestCarModelAssignmentData<>(isCarModelVersionDataChanged, protocolRequestCarModelVersionDataList);
	}

	private boolean resolveIsProtocolRequestCarModelOptionChanged(BCiProtocolRequestCarModelOptionData aProtocolRequestCarModelOptionData) {

		if (Boolean.TRUE.equals(aProtocolRequestCarModelOptionData.getDeleted())) {
			return true;
		}
		if (!BCsObjectUtils.objectsEqual(
				aProtocolRequestCarModelOptionData.getCurrentSelected(),
				aProtocolRequestCarModelOptionData.getSelected())) {
			return true;
		}
		if (!BCsCommonUtils.bigDecimalsEqual(
				aProtocolRequestCarModelOptionData.getCurrentDiscount(),
				aProtocolRequestCarModelOptionData.getDiscount())) {
			return true;
		}
		if (!BCsCommonUtils.bigDecimalsEqual(
				aProtocolRequestCarModelOptionData.getCurrentDiscountAmount(),
				aProtocolRequestCarModelOptionData.getDiscountAmount())) {
			return true;
		}

		return false;
	}

	private boolean resolveIsProtocolRequestCarModelVersionChanged(
			BCiProtocolRequestCarModelVersionData
					aProtocolRequestCarModelVersionData) {

		if (Boolean.TRUE.equals(aProtocolRequestCarModelVersionData.getDeleted())) {
			return true;
		}
		if (!BCsObjectUtils.objectsEqual(
				aProtocolRequestCarModelVersionData.getCurrentSelected(),
				aProtocolRequestCarModelVersionData.getSelected())) {
			return true;
		}
		if (!BCsObjectUtils.objectsEqual(
				aProtocolRequestCarModelVersionData.getCurrentCarCount(),
				aProtocolRequestCarModelVersionData.getCarCount())) {
			return true;
		}

		return false;
	}

	@Override
	public void updateProtocolRequestCarModels(BCcDataId aProtocolRequestId) {
		updateProtocolRequestCarModels(aProtocolRequestId, null);
	}

	@Override
	public void updateProtocolRequestCarModels(
			BCcDataId aProtocolRequestId,
			Consumer<BCiProtocolRequestCarModelRequestedData> aProtocolRequestCarModelRequestedDataUpdater) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

		BCnProtocolRequestState protocolRequestState = protocolRequestEO.getProtocolRequestState();
		if (!protocolRequestEO.getProtocolRequestState().isOpen()) {
			throw new IllegalStateException("The protocol request car models can be updated only for stil opened protocol requests!");
		}

		BCcProtocolEO protocolEO = protocolRequestEO.getProtocol();
		BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();
		BCcMarketMandantEO marketMandantEO = protocolTypeEO.getMarketMandant();

		Collection<BCcProtocolRequestCarModelEO> protocolRequestCarModelCollection = protocolRequestEO.getProtocolRequestCarModelCollection();
		List<BCcProtocolRequestCarModelEO> protocolRequestCarModelList = new ArrayList<>(protocolRequestCarModelCollection);

		if (BCnProtocolRequestType.REQUEST_FOR_CANCELLATION.equals(protocolRequestEO.getProtocolRequestType())) {
			protocolRequestCarModelList.forEach(protocolDAO::deleteProtocolRequestCarModel);
			return;
		}

		List<BCcProtocolCarModelEO> protocolCarModelList = protocolDAO.getProtocolCarModelList(
				protocolEO.getProtocolId(),
				null,
				protocolRequestEO.getValidSince(),
				protocolRequestEO.getValidSince(),
				null,
				null,
				null,
				null,
				null, false);

		Map<BCcProtocolBaseConditionCarModelEO, BCcProtocolCarModelEO> protocolCarModelMap = new HashMap<>();
		List<BCcProtocolCarModelEO> unassignedProtocolCarModelList = new ArrayList<>();

		for (BCcProtocolCarModelEO protocolCarModelEO : protocolCarModelList) {

			BCcProtocolBaseConditionCarModelEO newProtocolBaseConditionCarModelEO = findProtocolBaseConditionCarModel(
					protocolRequestEO.getProtocolBaseCondition(),
					protocolCarModelEO.getProtocolBaseConditionCarModel(),
					protocolEO.getProtocolId());

			if (newProtocolBaseConditionCarModelEO == null) {
				unassignedProtocolCarModelList.add(protocolCarModelEO);
			}
			else {
				BCcProtocolCarModelEO previousProtocolCarModelEO = protocolCarModelMap.put(
						newProtocolBaseConditionCarModelEO,
						protocolCarModelEO);
				if (previousProtocolCarModelEO != null) {
					throw new IllegalStateException(
							"The protocol base condition car model [" + newProtocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId()
									+ "] is associated with more protocol car models!");
				}
			}
		}

		for (BCcProtocolRequestCarModelEO protocolRequestCarModelEO : protocolRequestCarModelList) {
			updateProtocolRequestCarModel(
					protocolRequestCarModelEO,
					protocolCarModelMap,
					unassignedProtocolCarModelList,
					aProtocolRequestCarModelRequestedDataUpdater);
		}

		BCcMonthYear monthYear = BCsDateTimeUtils.createMonthYearOfDate(
				protocolRequestEO.getValidSince(),
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		if (BCnProtocolRequestType.SOLICITATION.equals(protocolRequestEO.getProtocolRequestType())
				&& BCnProtocolRequestState.INITIALIZATION.equals(protocolRequestState)) {
			updateProtocolRequestCarModelDataChangedFlag(aProtocolRequestId);
			return;
		}

		Stream.concat(protocolCarModelMap.values().stream(), unassignedProtocolCarModelList.stream())
				.forEach(aProtocolCarModelEO -> {
					BCcProtocolBaseConditionCarModelEO newProtocolBaseConditionCarModelEO = findProtocolBaseConditionCarModel(
							protocolRequestEO.getProtocolBaseCondition(),
							aProtocolCarModelEO.getProtocolBaseConditionCarModel(),
							protocolEO.getProtocolId());

					createProtocolRequestCarModel(
							protocolRequestEO,
							monthYear,
							marketMandantEO,
							aProtocolCarModelEO,
							newProtocolBaseConditionCarModelEO,
							newProtocolBaseConditionCarModelEO != null ? newProtocolBaseConditionCarModelEO.getCarModel() : null,
							aProtocolCarModelEO.getCarCount(),
							aProtocolCarModelEO.getDiscount(),
							aProtocolCarModelEO.getDiscountType(),
							aProtocolCarModelEO.getDealerRestMargin(),
							aProtocolCarModelEO.getDealerRestMarginAmount(),
							null,
							null,
							null,
							null,
							null,
							null);
				});

		/* Car model overlapping validation and reject of invalid new car models */
		boolean isProtocolCarModelOverlappingSupported = resolveIsProtocolCarModelOverlappingSupported(protocolRequestEO, true);
		if (!isProtocolCarModelOverlappingSupported) {
			rejectInvalidProtocolRequestCarModels(protocolRequestEO);
		}
		updateProtocolRequestCarModelDataChangedFlag(aProtocolRequestId);
	}

	private boolean resolveIsProtocolCarModelOverlappingSupported(BCcProtocolRequestEO aProtocolRequestEO, boolean aStrictValidation) {
		boolean isProtocolCarModelOverlappingSupported = resolveIsProtocolCarModelOverlappingSupported(aProtocolRequestEO.getProtocol());
		if (isProtocolCarModelOverlappingSupported) {
			return true;
		}
		return !aStrictValidation && Boolean.TRUE.equals(aProtocolRequestEO.getCarModelSetInconsistent());
	}

	@Override
	public boolean updateProtocolRequestCarModel(
			BCcDataId aProtocolRequestCarModelId,
			Boolean aForcedConsiderNullRequestedDiscountData,
			Consumer<BCiProtocolRequestCarModelRequestedData> aProtocolRequestCarModelRequestedDataUpdater,
			BCiProtocolRequestCarModelStateResolver aProtocolRequestCarModelStateResolver) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				LockMode.NONE);

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = findOrCreateProtocolBaseConditionCarModel(
				protocolRequestCarModelEO);

		boolean changed = updateProtocolRequestCarModelData(
				protocolRequestCarModelEO,
				protocolRequestCarModelEO.getProtocolCarModel(),
				protocolBaseConditionCarModelEO,
				protocolRequestCarModelEO.getCarModel(),
				aForcedConsiderNullRequestedDiscountData,
				aProtocolRequestCarModelRequestedDataUpdater,
				aProtocolRequestCarModelStateResolver);
		return changed;
	}

	private BCcProtocolBaseConditionCarModelEO findOrCreateProtocolBaseConditionCarModel(
			BCcProtocolRequestCarModelEO
					aProtocolRequestCarModelEO) {

		BCcProtocolRequestEO protocolRequestEO = aProtocolRequestCarModelEO.getProtocolRequest();
		BCcProtocolEO protocolEO = protocolRequestEO.getProtocol();

		BCcCarModelEO carModelEO = aProtocolRequestCarModelEO.getCarModel();
		if (carModelEO != null) {
			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = findProtocolBaseConditionCarModel(
					protocolRequestEO.getProtocolBaseCondition(),
					carModelEO,
					protocolEO.getProtocolId());

			return protocolBaseConditionCarModelEO;
		}
		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = resolveRelevantProtocolBaseConditionCarModel(
				aProtocolRequestCarModelEO);
		if (protocolBaseConditionCarModelEO == null) {
			throw new IllegalStateException("The protocol base condition car model can't be NULL!");
		}

		BCcProtocolBaseConditionCarModelEO associatedProtocolBaseConditionCarModelEO = findProtocolBaseConditionCarModel(
				protocolRequestEO.getProtocolBaseCondition(),
				protocolBaseConditionCarModelEO,
				protocolEO.getProtocolId());

		if (associatedProtocolBaseConditionCarModelEO == null) {
			BCnCarModelType carModelType = protocolBaseConditionCarModelEO.getCarModel().getCarModelType();
			if (BCnCarModelType.CUSTOM.equals(carModelType)) {
				BCcProtocolBaseConditionCarModelEO newProtocolBaseConditionCarModelEO = duplicateProtocolBaseConditionCarModel(
						protocolRequestEO.getProtocolBaseCondition(),
						protocolBaseConditionCarModelEO,
						protocolEO.getProtocolId());

				return newProtocolBaseConditionCarModelEO;
			}
		}

		return associatedProtocolBaseConditionCarModelEO;
	}

	private void updateProtocolRequestCarModel(
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			Map<BCcProtocolBaseConditionCarModelEO, BCcProtocolCarModelEO> aProtocolCarModelMap,
			List<BCcProtocolCarModelEO> aUnassignedProtocolCarModelList,
			Consumer<BCiProtocolRequestCarModelRequestedData> aProtocolRequestCarModelRequestedDataUpdater) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = aProtocolRequestCarModelEO.getProtocolRequest();
		BCcProtocolEO protocolEO = protocolRequestEO.getProtocol();

		BCcProtocolBaseConditionCarModelEO associatedProtocolBaseConditionCarModelEO = findOrCreateProtocolBaseConditionCarModel(
				aProtocolRequestCarModelEO);
		BCcCarModelEO carModelEO = aProtocolRequestCarModelEO.getCarModel();

		BCcProtocolCarModelEO newProtocolCarModelEO = aProtocolCarModelMap.remove(associatedProtocolBaseConditionCarModelEO);
		BCcProtocolBaseConditionCarModelEO newProtocolBaseConditionCarModelEO;
		BCcCarModelEO newCarModelEO;

		if (newProtocolCarModelEO != null) {
			if (BCnProtocolRequestTransformType.REPLACE_CAR_MODEL.equals(aProtocolRequestCarModelEO.getTransformType())) {
				throw new IllegalStateException("Replace model is not allowed!");

			}

			newProtocolBaseConditionCarModelEO = BCsObjectUtils.objectsEqual(
					associatedProtocolBaseConditionCarModelEO,
					newProtocolCarModelEO.getProtocolBaseConditionCarModel()) ? null : associatedProtocolBaseConditionCarModelEO;
			newCarModelEO = null;
		}
		else if (associatedProtocolBaseConditionCarModelEO != null) {
			BCcProtocolCarModelEO protocolCarModelEO = aProtocolRequestCarModelEO.getProtocolCarModel();
			newProtocolCarModelEO = findUnassignedProtocolCarModel(protocolCarModelEO, aUnassignedProtocolCarModelList);
			newProtocolBaseConditionCarModelEO = associatedProtocolBaseConditionCarModelEO;
			newCarModelEO = null;

			if (BCnProtocolRequestTransformType.REPLACE_CAR_MODEL.equals(aProtocolRequestCarModelEO.getTransformType())) {
				BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = findProtocolBaseConditionCarModel(
						protocolRequestEO.getProtocolBaseCondition(),
						protocolCarModelEO.getProtocolBaseConditionCarModel(),
						protocolEO.getProtocolId());
				newProtocolCarModelEO = aProtocolCarModelMap.remove(protocolBaseConditionCarModelEO);
				if (newProtocolCarModelEO == null) {
					throw new IllegalStateException("Original base condition is missing");
				}
			}
		}
		else {
			newProtocolBaseConditionCarModelEO = null;
			newCarModelEO = carModelEO;
		}
		boolean isProtocolRequestSolicitationRelevantModel = resolveIsProtocolRequestSolicitationRelevantModel(aProtocolRequestCarModelEO);

		if (newProtocolCarModelEO == null && newProtocolBaseConditionCarModelEO == null && newCarModelEO == null) {

			if (isProtocolRequestSolicitationRelevantModel) {
				BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = resolveRelevantProtocolBaseConditionCarModel(
						aProtocolRequestCarModelEO);
				if (protocolBaseConditionCarModelEO == null) {
					throw new IllegalStateException("The protocol base condition car model can't be NULL!");
				}

				newCarModelEO = protocolBaseConditionCarModelEO.getCarModel();
			}
			else {
				protocolDAO.deleteProtocolRequestCarModel(aProtocolRequestCarModelEO);
				return;
			}
		}

		if (newProtocolCarModelEO == null) {
			if (newProtocolBaseConditionCarModelEO != null) {
				BCnCarModelType carModelType = newProtocolBaseConditionCarModelEO.getCarModel().getCarModelType();
				/* Custom models must be connected to protocol car model or be created only in the request context */
				if (BCnCarModelType.CUSTOM.equals(carModelType)) {
					int protocolCount = BCsCommonUtils.coalesce(
									protocolDAO.getProtocolCount(
											null,
											null,
											null,
											null,
											newProtocolBaseConditionCarModelEO.getCarModel().getCarModelId()),
									0L)
							.intValue();
					if (protocolCount > 0) {
						if (isProtocolRequestSolicitationRelevantModel) {
							/* HPTASK simon.kohout 16.03.2023 14:48 create copy of the model? */
							newCarModelEO = newProtocolBaseConditionCarModelEO.getCarModel();
							newProtocolBaseConditionCarModelEO = null;
						}
						else {
							protocolDAO.deleteProtocolRequestCarModel(aProtocolRequestCarModelEO);
							return;
						}
					}
				}
			}
			/* Remove no longer relevant protocol request car models */
			if (aProtocolRequestCarModelEO.getProtocolCarModel() != null && !isProtocolRequestSolicitationRelevantModel
					&& aProtocolRequestCarModelEO.getTransformType() == null) {
				protocolDAO.deleteProtocolRequestCarModel(aProtocolRequestCarModelEO);
				return;
			}
		}

		updateProtocolRequestCarModelData(
				aProtocolRequestCarModelEO,
				newProtocolCarModelEO,
				newProtocolBaseConditionCarModelEO,
				newCarModelEO,
				null,
				aProtocolRequestCarModelRequestedDataUpdater,
				null);

	}

	private boolean resolveIsProtocolRequestSolicitationRelevantModel(BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO) {
		BCnProtocolRequestType protocolRequestType = aProtocolRequestCarModelEO.getProtocolRequest().getProtocolRequestType();
		if (!BCnProtocolRequestType.SOLICITATION.equals(protocolRequestType)) {
			return false;
		}
		return aProtocolRequestCarModelEO.getOriginalRequestedDiscount() != null;
	}

	private BCcProtocolCarModelEO findUnassignedProtocolCarModel(
			BCcProtocolCarModelEO aProtocolCarModelEO,
			List<BCcProtocolCarModelEO> aUnassignedProtocolCarModelList) {

		if (aProtocolCarModelEO == null || aProtocolCarModelEO.isDeleted()) {
			return null;
		}

		boolean exists = aUnassignedProtocolCarModelList.remove(aProtocolCarModelEO);
		if (exists) {
			return aProtocolCarModelEO;
		}

		BCcCarModelEO carModelEO = aProtocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel();

		Iterator<BCcProtocolCarModelEO> iterator = aUnassignedProtocolCarModelList.iterator();
		while (iterator.hasNext()) {
			BCcProtocolCarModelEO unassignedProtocolCarModelEO = iterator.next();

			boolean isSameCarModel = BCsCommonDaoUtils.resolveIsSameCarModel(
					carModelEO,
					unassignedProtocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel());
			if (isSameCarModel) {
				iterator.remove();
				return unassignedProtocolCarModelEO;
			}
		}

		return null;
	}

	private boolean updateProtocolRequestCarModelData(
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
			BCcCarModelEO aCarModelEO,
			Boolean aForcedConsiderNullRequestedDiscountData,
			Consumer<BCiProtocolRequestCarModelRequestedData> aProtocolRequestCarModelRequestedDataUpdater,
			BCiProtocolRequestCarModelStateResolver aProtocolRequestCarModelStateResolver) {

		BCcProtocolRequestEO protocolRequestEO = aProtocolRequestCarModelEO.getProtocolRequest();

		Date forcedValidSince = null;
		Date validUntil = aProtocolRequestCarModelEO.getValidUntil();
		Integer requestedCarCount = aProtocolRequestCarModelEO.getRequestedCarCount();
		BigDecimal requestedDiscount = aProtocolRequestCarModelEO.getRequestedDiscount();
		BCnDiscountType requestedDiscountType = aProtocolRequestCarModelEO.getRequestedDiscountType();
		BigDecimal requestedDealerRestMargin = aProtocolRequestCarModelEO.getRequestedDealerRestMargin();
		BigDecimal requestedDealerRestMarginAmount = aProtocolRequestCarModelEO.getRequestedDealerRestMarginAmount();
		Collection<? extends BCiProtocolRequestCarModelOptionData> protocolRequestCarModelOptionCollection = aProtocolRequestCarModelEO.getProtocolRequestCarModelOptionCollection();
		Collection<? extends BCiProtocolRequestCarModelVersionData> protocolRequestCarModelVersionCollection = aProtocolRequestCarModelEO.getProtocolRequestCarModelVersionCollection();
		if (aProtocolRequestCarModelRequestedDataUpdater != null) {
			BCcProtocolRequestCarModelRequestedData protocolRequestCarModelRequestedData = new BCcProtocolRequestCarModelRequestedData(
					aProtocolRequestCarModelEO.getProtocolRequestCarModelId(),
					aProtocolBaseConditionCarModelEO != null ? aProtocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId() : null,
					null,
					validUntil,
					requestedCarCount,
					requestedDiscount,
					requestedDiscountType,
					requestedDealerRestMargin,
					requestedDealerRestMarginAmount,
					Collections.unmodifiableCollection(protocolRequestCarModelOptionCollection),
					Collections.unmodifiableCollection(protocolRequestCarModelVersionCollection));
			aProtocolRequestCarModelRequestedDataUpdater.accept(protocolRequestCarModelRequestedData);

			forcedValidSince = protocolRequestCarModelRequestedData.getForcedValidSince();
			validUntil = protocolRequestCarModelRequestedData.getValidUntil();
			requestedCarCount = protocolRequestCarModelRequestedData.getRequestedCarCount();
			requestedDiscount = protocolRequestCarModelRequestedData.getRequestedDiscount();
			requestedDiscountType = protocolRequestCarModelRequestedData.getRequestedDiscountType();
			requestedDealerRestMargin = protocolRequestCarModelRequestedData.getRequestedDealerRestMargin();
			requestedDealerRestMarginAmount = protocolRequestCarModelRequestedData.getRequestedDealerRestMarginAmount();
			protocolRequestCarModelOptionCollection = protocolRequestCarModelRequestedData.getRequestedProtocolRequestCarModelOptionList();
			protocolRequestCarModelVersionCollection = protocolRequestCarModelRequestedData.getRequestedProtocolRequestCarModelVersionList();
		}

		boolean considerNullRequestedDiscountData;
		considerNullRequestedDiscountData = Objects.requireNonNullElseGet(
				aForcedConsiderNullRequestedDiscountData,
				() -> BCnProtocolRequestTransformType.CHANGED_DISCOUNT.equals(aProtocolRequestCarModelEO.getTransformType()));

		BCcProtocolRequestCarModelData protocolRequestCarModelData = recalculateProtocolRequestCarModel(
				protocolRequestEO,
				aProtocolCarModelEO,
				aProtocolBaseConditionCarModelEO,
				aCarModelEO,
				requestedCarCount,
				requestedDiscount,
				requestedDiscountType,
				requestedDealerRestMargin,
				requestedDealerRestMarginAmount,
				considerNullRequestedDiscountData,
				aProtocolRequestCarModelEO.getOriginalRequestedCarCount(),
				aProtocolRequestCarModelEO.getOriginalRequestedDiscount(),
				aProtocolRequestCarModelEO.getOriginalRequestedDiscountType(),
				forcedValidSince,
				validUntil,
				protocolRequestCarModelOptionCollection,
				protocolRequestCarModelVersionCollection);

		BCnProtocolRequestCarModelState protocolRequestCarModelState = recalculateProtocolRequestCarModelState(
				protocolRequestCarModelData,
				aProtocolRequestCarModelEO);

		if (aProtocolRequestCarModelStateResolver != null) {
			protocolRequestCarModelState = aProtocolRequestCarModelStateResolver.resolveState(
					aProtocolRequestCarModelEO.getState(),
					protocolRequestCarModelState);

			validateProtocolRequestCarModelState(
					protocolRequestEO.getProtocolRequestType(),
					protocolRequestCarModelData.getTransformType(),
					protocolRequestCarModelState);
		}

		BCcProtocolBaseConditionCarModelEO originalProtocolBaseConditionCarModelEO = aProtocolRequestCarModelEO.getProtocolBaseConditionCarModel();
		BCcProtocolCarModelEO originalProtocolCarModelEO = aProtocolRequestCarModelEO.getProtocolCarModel();

		boolean changed = updateValue(
				protocolRequestCarModelData.getProtocolCarModel(),
				originalProtocolCarModelEO,
				aProtocolRequestCarModelEO::setProtocolCarModel,
				false);
		changed = updateValue(
				protocolRequestCarModelData.getProtocolBaseConditionCarModel(),
				originalProtocolBaseConditionCarModelEO,
				aProtocolRequestCarModelEO::setProtocolBaseConditionCarModel,
				changed);
		changed = updateValue(
				protocolRequestCarModelData.getCarModel(),
				aProtocolRequestCarModelEO.getCarModel(),
				aProtocolRequestCarModelEO::setCarModel,
				changed);
		changed = updateValue(
				protocolRequestCarModelData.getCurrentCarCount(),
				aProtocolRequestCarModelEO.getCurrentCarCount(),
				aProtocolRequestCarModelEO::setCurrentCarCount,
				changed);
		changed = updateValue(
				protocolRequestCarModelData.getCurrentDiscount(),
				aProtocolRequestCarModelEO.getCurrentDiscount(),
				aProtocolRequestCarModelEO::setCurrentDiscount,
				changed);
		changed = updateValue(
				protocolRequestCarModelData.getCurrentDiscountType(),
				aProtocolRequestCarModelEO.getCurrentDiscountType(),
				aProtocolRequestCarModelEO::setCurrentDiscountType,
				changed);
		changed = updateValue(
				protocolRequestCarModelData.getCurrentDealerRestMargin(),
				aProtocolRequestCarModelEO.getCurrentDealerRestMargin(),
				aProtocolRequestCarModelEO::setRequestedDealerRestMargin,
				changed);
		changed = updateValue(
				protocolRequestCarModelData.getCurrentDealerRestMarginAmount(),
				aProtocolRequestCarModelEO.getCurrentDealerRestMarginAmount(),
				aProtocolRequestCarModelEO::setRequestedDealerRestMarginAmount,
				changed);
		changed = updateValue(
				protocolRequestCarModelData.getValidSince(),
				aProtocolRequestCarModelEO.getValidSince(),
				aProtocolRequestCarModelEO::setValidSince,
				changed);
		changed = updateValue(
				protocolRequestCarModelData.getValidUntil(),
				aProtocolRequestCarModelEO.getValidUntil(),
				aProtocolRequestCarModelEO::setValidUntil,
				changed);
		changed = updateValue(
				protocolRequestCarModelData.getTransformType(),
				aProtocolRequestCarModelEO.getTransformType(),
				aProtocolRequestCarModelEO::setTransformType,
				changed);
		changed = updateValue(
				protocolRequestCarModelData.isCarModelOptionDataChanged(),
				aProtocolRequestCarModelEO.isCarModelOptionDataChanged(),
				aProtocolRequestCarModelEO::setCarModelOptionDataChanged,
				changed);
		changed = updateValue(
				protocolRequestCarModelData.isCarModelVersionDataChanged(),
				aProtocolRequestCarModelEO.isCarModelVersionDataChanged(),
				aProtocolRequestCarModelEO::setCarModelVersionDataChanged,
				changed);
		changed = updateValue(
				protocolRequestCarModelData.getOriginalRequestedCarCount(),
				aProtocolRequestCarModelEO.getOriginalRequestedCarCount(),
				aProtocolRequestCarModelEO::setOriginalRequestedCarCount,
				changed);
		changed = updateValue(
				protocolRequestCarModelData.getOriginalRequestedDiscount(),
				aProtocolRequestCarModelEO.getOriginalRequestedDiscount(),
				aProtocolRequestCarModelEO::setOriginalRequestedDiscount,
				changed);
		changed = updateValue(
				protocolRequestCarModelData.getOriginalRequestedDiscountType(),
				aProtocolRequestCarModelEO.getOriginalRequestedDiscountType(),
				aProtocolRequestCarModelEO::setOriginalRequestedDiscountType,
				changed);
		changed = updateValue(
				protocolRequestCarModelData.getRequestedCarCount(),
				aProtocolRequestCarModelEO.getRequestedCarCount(),
				aProtocolRequestCarModelEO::setRequestedCarCount,
				changed);
		changed = updateValue(
				protocolRequestCarModelData.getRequestedDiscount(),
				aProtocolRequestCarModelEO.getRequestedDiscount(),
				aProtocolRequestCarModelEO::setRequestedDiscount,
				changed);
		changed = updateValue(
				protocolRequestCarModelData.getRequestedDiscountType(),
				aProtocolRequestCarModelEO.getRequestedDiscountType(),
				aProtocolRequestCarModelEO::setRequestedDiscountType,
				changed);
		changed = updateValue(
				protocolRequestCarModelData.getRequestedDealerRestMargin(),
				aProtocolRequestCarModelEO.getRequestedDealerRestMargin(),
				aProtocolRequestCarModelEO::setRequestedDealerRestMargin,
				changed);
		changed = updateValue(
				protocolRequestCarModelData.getRequestedDealerRestMarginAmount(),
				aProtocolRequestCarModelEO.getRequestedDealerRestMarginAmount(),
				aProtocolRequestCarModelEO::setRequestedDealerRestMarginAmount,
				changed);
		changed = updateValue(
				protocolRequestCarModelState,
				aProtocolRequestCarModelEO.getState(),
				aProtocolRequestCarModelEO::setState,
				changed);
		changed = updateProtocolRequestCarModelOptions(
				aProtocolRequestCarModelEO,
				protocolRequestCarModelData.getProtocolRequestCarModelOptionList()) || changed;
		changed = updateProtocolRequestCarModelVersions(
				aProtocolRequestCarModelEO,
				protocolRequestCarModelData.getProtocolRequestCarModelVersionList()) || changed;

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		protocolDAO.flush();

		updateProtocolRequestCarModelInconsistencies(aProtocolRequestCarModelEO);

		if (originalProtocolBaseConditionCarModelEO != null
				&& !BCsObjectUtils.objectsEqual(
				originalProtocolBaseConditionCarModelEO,
				aProtocolRequestCarModelEO.getProtocolBaseConditionCarModel())) {

			BCcProtocolEO protocolEO = aProtocolRequestCarModelEO.getProtocolRequest().getProtocol();
			if (originalProtocolBaseConditionCarModelEO.getProtocol() != null
					&& BCsObjectUtils.objectsEqual(protocolEO, originalProtocolBaseConditionCarModelEO.getProtocol())) {
				boolean isReferenced = protocolDAO.resolveIsProtocolBaseConditionCarModelReferenced(originalProtocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId());
				if (!isReferenced) {
					protocolDAO.deleteProtocolBaseConditionCarModel(originalProtocolBaseConditionCarModelEO);
				}
			}

		}

		return changed;
	}

	private boolean updateProtocolRequestCarModelOptions(
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			List<BCcProtocolRequestCarModelOptionData> aProtocolRequestCarModelOptionList) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		Map<BCcDataId, BCcProtocolRequestCarModelOptionEO> protocolRequestCarModelOptionMap = aProtocolRequestCarModelEO.getProtocolRequestCarModelOptionCollection().stream()
				.collect(Collectors.toMap(
						aProtocolRequestCarModelOptionEO -> aProtocolRequestCarModelOptionEO.getCarModelOption().getExternalCarModelOptionId(),
						e -> e));

		boolean changed = false;
		for (BCcProtocolRequestCarModelOptionData protocolRequestCarModelOptionData : aProtocolRequestCarModelOptionList) {
			BCcCarModelOptionEO carModelOptionEO = protocolRequestCarModelOptionData.getCarModelOption();
			BCcProtocolRequestCarModelOptionEO protocolRequestCarModelOptionEO = protocolRequestCarModelOptionMap.remove(carModelOptionEO.getExternalCarModelOptionId());
			if (protocolRequestCarModelOptionEO == null) {
				protocolRequestCarModelOptionEO = new BCcProtocolRequestCarModelOptionEO();
				protocolRequestCarModelOptionEO.setProtocolRequestCarModel(aProtocolRequestCarModelEO);
			}

			changed = updateValue(
					carModelOptionEO,
					protocolRequestCarModelOptionEO.getCarModelOption(),
					protocolRequestCarModelOptionEO::setCarModelOption,
					changed);
			changed = updateValue(
					protocolRequestCarModelOptionData.getCurrentSelected(),
					protocolRequestCarModelOptionEO.getCurrentSelected(),
					protocolRequestCarModelOptionEO::setCurrentSelected,
					changed);
			changed = updateValue(
					protocolRequestCarModelOptionData.getCurrentDiscount(),
					protocolRequestCarModelOptionEO.getCurrentDiscount(),
					protocolRequestCarModelOptionEO::setCurrentDiscount,
					changed);
			changed = updateValue(
					protocolRequestCarModelOptionData.getCurrentDiscountAmount(),
					protocolRequestCarModelOptionEO.getCurrentDiscountAmount(),
					protocolRequestCarModelOptionEO::setCurrentDiscountAmount,
					changed);
			changed = updateValue(
					protocolRequestCarModelOptionData.getSelected(),
					protocolRequestCarModelOptionEO.getSelected(),
					protocolRequestCarModelOptionEO::setSelected,
					changed);
			changed = updateValue(
					protocolRequestCarModelOptionData.getDiscount(),
					protocolRequestCarModelOptionEO.getDiscount(),
					protocolRequestCarModelOptionEO::setDiscount,
					changed);
			changed = updateValue(
					protocolRequestCarModelOptionData.getDiscountAmount(),
					protocolRequestCarModelOptionEO.getDiscountAmount(),
					protocolRequestCarModelOptionEO::setDiscountAmount,
					changed);
			changed = updateValue(
					protocolRequestCarModelOptionData.getDeleted(),
					protocolRequestCarModelOptionEO.getDeleted(),
					protocolRequestCarModelOptionEO::setDeleted,
					changed);

			if (protocolRequestCarModelOptionEO.getProtocolRequestCarModelOptionId() == null) {
				changed = true;
				protocolDAO.insertProtocolRequestCarModelOption(protocolRequestCarModelOptionEO);
			}
		}
		if (!protocolRequestCarModelOptionMap.isEmpty()) {
			changed = true;
		}

		protocolRequestCarModelOptionMap.values().forEach(protocolDAO::deleteProtocolRequestCarModelOption);

		return changed;
	}

	private boolean updateProtocolRequestCarModelVersions(
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			List<BCcProtocolRequestCarModelVersionData> aProtocolRequestCarModelVersionList) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		Map<BCcDataId, BCcProtocolRequestCarModelVersionEO> protocolRequestCarModelVersionMap = aProtocolRequestCarModelEO.getProtocolRequestCarModelVersionCollection().stream().collect(
				Collectors.toMap(e -> e.getCarModelVersion().getExternalCarModelVersion().getExternalCarModelVersionId(), e -> e));

		boolean changed = false;
		for (BCcProtocolRequestCarModelVersionData protocolRequestCarModelVersionData : aProtocolRequestCarModelVersionList) {

			BCcCarModelVersionEO carModelVersion = protocolRequestCarModelVersionData.getCarModelVersion();
			if (carModelVersion == null) {
				if (!protocolRequestCarModelVersionData.isDeleted) {
					throw new IllegalStateException(
							"Unknown car model version [" + aProtocolRequestCarModelEO.getProtocolRequestCarModelId() + "/" + "]");
				}
				/* Replaced car model might have reduced versions */
				continue;
			}

			BCcExternalCarModelVersionEO externalCarModelVersionEO = carModelVersion.getExternalCarModelVersion();
			BCcProtocolRequestCarModelVersionEO protocolRequestCarModelVersionEO = protocolRequestCarModelVersionMap.remove(
					externalCarModelVersionEO.getExternalCarModelVersionId());
			if (protocolRequestCarModelVersionEO == null) {

				protocolRequestCarModelVersionEO = new BCcProtocolRequestCarModelVersionEO();
				protocolRequestCarModelVersionEO.setProtocolRequestCarModel(aProtocolRequestCarModelEO);
			}

			changed = updateValue(
					carModelVersion,
					protocolRequestCarModelVersionEO.getCarModelVersion(),
					protocolRequestCarModelVersionEO::setCarModelVersion,
					changed);
			changed = updateValue(
					protocolRequestCarModelVersionData.getCurrentSelected(),
					protocolRequestCarModelVersionEO.getCurrentSelected(),
					protocolRequestCarModelVersionEO::setCurrentSelected,
					changed);
			changed = updateValue(
					protocolRequestCarModelVersionData.getCurrentCarCount(),
					protocolRequestCarModelVersionEO.getCurrentCarCount(),
					protocolRequestCarModelVersionEO::setCurrentCarCount,
					changed);
			changed = updateValue(
					protocolRequestCarModelVersionData.getSelected(),
					protocolRequestCarModelVersionEO.getSelected(),
					protocolRequestCarModelVersionEO::setSelected,
					changed);
			changed = updateValue(
					protocolRequestCarModelVersionData.getCarCount(),
					protocolRequestCarModelVersionEO.getCarCount(),
					protocolRequestCarModelVersionEO::setCarCount,
					changed);
			changed = updateValue(
					protocolRequestCarModelVersionData.getDeleted(),
					protocolRequestCarModelVersionEO.getDeleted(),
					protocolRequestCarModelVersionEO::setDeleted,
					changed);

			if (protocolRequestCarModelVersionEO.getProtocolRequestCarModelVersionId() == null) {
				changed = true;
				protocolDAO.insertProtocolRequestCarModelVersion(protocolRequestCarModelVersionEO);
			}
		}
		if (!protocolRequestCarModelVersionMap.isEmpty()) {
			changed = true;
		}

		protocolRequestCarModelVersionMap.values().forEach(protocolDAO::deleteProtocolRequestCarModelVersion);

		return changed;
	}

	private BCnProtocolRequestCarModelState recalculateProtocolRequestCarModelState(
			BCcProtocolRequestCarModelData aProtocolRequestCarModelData,
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO) {

		BCcProtocolRequestEO protocolRequestEO = aProtocolRequestCarModelEO.getProtocolRequest();
		BCcProtocolBaseConditionCarModelEO originalProtocolBaseConditionCarModelEO = resolveRelevantProtocolBaseConditionCarModel(
				aProtocolRequestCarModelEO);
		BCcProtocolBaseConditionCarModelEO newProtocolBaseConditionCarModelEO = resolveRelevantProtocolBaseConditionCarModel(
				aProtocolRequestCarModelData);

		BCnProtocolRequestCarModelState newState;
		BCcProtocolCarModelEO protocolCarModelEO = aProtocolRequestCarModelData.getProtocolCarModel();
		if (aProtocolRequestCarModelData.getTransformType() == null) {
			if (BCnProtocolRequestType.SOLICITATION.equals(protocolRequestEO.getProtocolRequestType())
					&& aProtocolRequestCarModelData.getCarModel() != null
					&& BCnProtocolRequestCarModelState.REJECTED.equals(aProtocolRequestCarModelEO.getState())) {
				newState = BCnProtocolRequestCarModelState.REJECTED;
			}
			else {
				newState = aProtocolRequestCarModelData.getState();
			}
		}
		else if (BCsObjectUtils.objectsEqual(aProtocolRequestCarModelData.getState(), aProtocolRequestCarModelEO.getState())) {
			newState = aProtocolRequestCarModelData.getState();
		}
		else if (!BCsObjectUtils.objectsEqual(aProtocolRequestCarModelData.getTransformType(), aProtocolRequestCarModelEO.getTransformType())
				|| !BCsObjectUtils.objectsEqual(originalProtocolBaseConditionCarModelEO, newProtocolBaseConditionCarModelEO)) {
			newState = BCnProtocolRequestCarModelState.PENDING;

			if (BCnProtocolRequestType.SOLICITATION.equals(protocolRequestEO.getProtocolRequestType())) {
				Pair<BCnProtocolRequestCarModelState, String> initStateData = resolveProtocolRequestSolicitationCarModelInitState(
						protocolCarModelEO,
						newProtocolBaseConditionCarModelEO,
						aProtocolRequestCarModelData.getCarModel(),
						newProtocolBaseConditionCarModelEO == null ? BCnProtocolRequestCarModelState.NONE : BCnProtocolRequestCarModelState.PENDING,
						aProtocolRequestCarModelData.getRequestedDiscount());

				newState = initStateData.getLeft();
				if (!BCsObjectUtils.objectsEqual(aProtocolRequestCarModelEO.getState(), newState)) {
					aProtocolRequestCarModelEO.setComment(BCsCommonUtils.concatenateValues(
							null,
							aProtocolRequestCarModelEO.getComment(),
							initStateData.getRight()));
				}
			}
		}
		else if (BCnProtocolRequestCarModelState.PENDING.equals(aProtocolRequestCarModelData.getState())
				&& (BCnProtocolRequestCarModelState.ACCEPTED.equals(aProtocolRequestCarModelEO.getState())
				|| BCnProtocolRequestCarModelState.REJECTED.equals(aProtocolRequestCarModelEO.getState()))) {

			boolean isProtocolRequestCarModelChanged = resolveIsProtocolRequestCarModelChanged(
					aProtocolRequestCarModelEO,
					aProtocolRequestCarModelData);

			if (isProtocolRequestCarModelChanged) {
				newState = aProtocolRequestCarModelData.getState();
			}
			else {
				newState = aProtocolRequestCarModelEO.getState();
			}
		}
		else {
			newState = aProtocolRequestCarModelData.getState();
		}

		if (BCnProtocolRequestCarModelState.ACCEPTED.equals(newState) && protocolCarModelEO != null) {
			BCcProtocolEO protocolEO = protocolCarModelEO.getProtocol();
			BCcCarModelEO newCarModelEO = resolveRelevantCarModel(aProtocolRequestCarModelData);

			/* see getOverlappingProtocolCarModelList */
			Date validSince = BCsCommonUtils.coalesce(
					aProtocolRequestCarModelData.getValidSince(),
					protocolRequestEO.getValidSince());
			Optional<BCcProtocolCarModelEO> overlappingProtocolCarModel = protocolEO.getProtocolCarModelCollection().stream()
					.filter(e -> !e.isDeleted())
					.filter(e -> !BCsObjectUtils.objectsEqual(e, protocolCarModelEO))
					.filter(e -> validSince.compareTo(e.getValidUntil()) <= 0)
					.filter(e -> validSince.compareTo(e.getValidSince()) <= 0)
					.filter(e -> BCsCommonDaoUtils.resolveIsSameCarModel(newCarModelEO, e.getProtocolBaseConditionCarModel().getCarModel()))
					.findAny();

			if (overlappingProtocolCarModel.isPresent()) {
				newState = BCnProtocolRequestCarModelState.PENDING;
			}
		}

		return newState;
	}

	private void validateProtocolRequestCarModelState(
			BCnProtocolRequestType aProtocolRequestType,
			BCnProtocolRequestTransformType aTransformType,
			BCnProtocolRequestCarModelState aState) {

		if (aTransformType == null) {
			if (!BCnProtocolRequestCarModelState.NONE.equals(aState) && !(BCnProtocolRequestType.SOLICITATION.equals(aProtocolRequestType)
					&& BCnProtocolRequestCarModelState.REJECTED.equals(aState))) {
				throw new IllegalArgumentException("Invalid state for not changed model");
			}
		}
		else if (BCnProtocolRequestCarModelState.NONE.equals(aState)) {
			throw new IllegalArgumentException("Invalid state. Changed request model can not be in NONE state!");
		}

	}

	private boolean resolveIsProtocolRequestCarModelChanged(
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			BCcProtocolRequestCarModelData aProtocolRequestCarModelData) {

		if (!BCsCommonUtils.bigDecimalsEqual(
				aProtocolRequestCarModelData.getRequestedDiscount(),
				aProtocolRequestCarModelEO.getRequestedDiscount())
				|| !BCsObjectUtils.objectsEqual(
				aProtocolRequestCarModelData.getRequestedCarCount(),
				aProtocolRequestCarModelEO.getRequestedCarCount())) {
			return true;
		}

		if (!BCsCommonUtils.bigDecimalsEqual(
				aProtocolRequestCarModelData.getRequestedDealerRestMargin(),
				aProtocolRequestCarModelEO.getRequestedDealerRestMargin())
				|| !BCsCommonUtils.bigDecimalsEqual(
				aProtocolRequestCarModelData.getRequestedDealerRestMarginAmount(),
				aProtocolRequestCarModelEO.getRequestedDealerRestMarginAmount())) {
			return true;
		}

		if (!BCsObjectUtils.objectsEqual(
				aProtocolRequestCarModelData.getRequestedDiscountType(),
				aProtocolRequestCarModelEO.getRequestedDiscountType())) {
			return true;
		}

		if (!BCsObjectUtils.objectsEqual(
				aProtocolRequestCarModelData.getProtocolRequestCarModelOptionList().size(),
				aProtocolRequestCarModelEO.getProtocolRequestCarModelOptionCollection().size())) {
			return true;
		}
		if (!BCsObjectUtils.objectsEqual(
				aProtocolRequestCarModelData.getProtocolRequestCarModelVersionList().size(),
				aProtocolRequestCarModelEO.getProtocolRequestCarModelVersionCollection().size())) {
			return true;
		}

		Map<BCcDataId, BCcProtocolRequestCarModelOptionData> protocolRequestCarModelOptionMap = aProtocolRequestCarModelData.getProtocolRequestCarModelOptionList().stream()
				.collect(Collectors.toMap(BCcProtocolRequestCarModelOptionData::getCarModelOptionId, e -> e));

		for (BCcProtocolRequestCarModelOptionEO protocolRequestCarModelOptionEO : aProtocolRequestCarModelEO.getProtocolRequestCarModelOptionCollection()) {
			BCcProtocolRequestCarModelOptionData protocolRequestCarModelOptionData = protocolRequestCarModelOptionMap.remove(
					protocolRequestCarModelOptionEO.getCarModelOptionId());
			if (protocolRequestCarModelOptionData == null) {
				return true;
			}
			if (!BCsCommonUtils.bigDecimalsEqual(protocolRequestCarModelOptionData.getDiscount(), protocolRequestCarModelOptionEO.getDiscount())
					|| !BCsObjectUtils.objectsEqual(
					protocolRequestCarModelOptionData.getDiscountAmount(),
					protocolRequestCarModelOptionEO.getDiscountAmount())
					|| !BCsObjectUtils.objectsEqual(
					protocolRequestCarModelOptionData.getSelected(),
					protocolRequestCarModelOptionData.getSelected())
					|| !BCsObjectUtils.objectsEqual(protocolRequestCarModelOptionData.getDeleted(), protocolRequestCarModelOptionEO.getDeleted())) {
				return true;
			}
		}
		if (!protocolRequestCarModelOptionMap.isEmpty()) {
			return true;
		}

		Map<BCcDataId, BCcProtocolRequestCarModelVersionData> protocolRequestCarModelVersionMap = aProtocolRequestCarModelData.getProtocolRequestCarModelVersionList().stream()
				.collect(Collectors.toMap(BCcProtocolRequestCarModelVersionData::getCarModelVersionId, e -> e));

		for (BCcProtocolRequestCarModelVersionEO protocolRequestCarModelVersionEO : aProtocolRequestCarModelEO.getProtocolRequestCarModelVersionCollection()) {
			BCcProtocolRequestCarModelVersionData protocolRequestCarModelVersionData = protocolRequestCarModelVersionMap.remove(
					protocolRequestCarModelVersionEO.getCarModelVersionId());
			if (protocolRequestCarModelVersionData == null) {
				return true;
			}
			if (!BCsObjectUtils.objectsEqual(protocolRequestCarModelVersionData.getCarCount(), protocolRequestCarModelVersionEO.getCarCount())
					|| !BCsObjectUtils.objectsEqual(
					protocolRequestCarModelVersionData.getSelected(),
					protocolRequestCarModelVersionEO.getSelected())
					|| !BCsObjectUtils.objectsEqual(
					protocolRequestCarModelVersionData.getDeleted(),
					protocolRequestCarModelVersionEO.getDeleted())) {
				return true;
			}
		}
		if (!protocolRequestCarModelVersionMap.isEmpty()) {
			return true;
		}

		return false;

	}

	private BCcProtocolRequestCarModelData recalculateProtocolRequestCarModel(
			BCcProtocolRequestEO aProtocolRequestEO,
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
			BCcCarModelEO aCarModelEO,
			Integer aRequestedCarCount,
			BigDecimal aRequestedDiscount,
			BCnDiscountType aRequestedDiscountType,
			BigDecimal aRequestedDealerRestMargin,
			BigDecimal aRequestedDealerRestMarginAmount,
			boolean aConsiderNullRequestedDiscountData,
			Integer aOriginalRequestedCarCount,
			BigDecimal aOriginalRequestedDiscount,
			BCnDiscountType aOriginalDiscountType,
			Date aForcedValidSince,
			Date aValidUntil,
			Collection<? extends BCiProtocolRequestCarModelOptionData> aProtocolRequestCarModelOptionCollection,
			Collection<? extends BCiProtocolRequestCarModelVersionData> aProtocolRequestCarModelVersionCollection) {

		BCcProtocolRequestCarModelAssignmentData<BCcProtocolRequestCarModelOptionData> protocolRequestCarModelOptionData = resolveProtocolRequestCarModelOptionData(
				aProtocolCarModelEO,
				aProtocolRequestCarModelOptionCollection);
		BCcProtocolRequestCarModelAssignmentData<BCcProtocolRequestCarModelVersionData> protocolRequestCarModelVersionData = resolveProtocolRequestCarModelVersionData(
				aProtocolCarModelEO,
				aProtocolRequestCarModelVersionCollection);

		BCnProtocolRequestExtendedTransformType protocolRequestTransformType = resolveProtocolRequestExtendedTransformType(
				aProtocolCarModelEO,
				aProtocolBaseConditionCarModelEO,
				aCarModelEO,
				aRequestedCarCount,
				aRequestedDiscount,
				aRequestedDiscountType,
				aRequestedDealerRestMargin,
				aRequestedDealerRestMarginAmount,
				aConsiderNullRequestedDiscountData,
				aForcedValidSince,
				aValidUntil,
				protocolRequestCarModelOptionData.isAssignmentDataChanged(),
				protocolRequestCarModelVersionData.isAssignmentDataChanged());

		if (BCnProtocolRequestExtendedTransformType.NEW_CAR_MODEL.equals(protocolRequestTransformType)) {
			Date validSince = aForcedValidSince != null ? aForcedValidSince : aProtocolRequestEO.getValidSince();
			Date validUntil;
			if (aValidUntil != null && aValidUntil.compareTo(aProtocolRequestEO.getValidSince()) > 0
					&& aValidUntil.compareTo(aProtocolRequestEO.getValidUntil()) <= 0) {
				validUntil = aValidUntil;
			}
			else {
				validUntil = aProtocolRequestEO.getValidUntil();
			}

			BCcCarModelEO relevantCarModelEO = resolveRelevantCarModel(aProtocolCarModelEO, aProtocolBaseConditionCarModelEO, null);
			protocolRequestCarModelOptionData = recalculateProtocolRequestCarModelOptions(
					protocolRequestCarModelOptionData,
					relevantCarModelEO);

			protocolRequestCarModelVersionData = recalculateProtocolRequestCarModelVersions(
					protocolRequestCarModelVersionData,
					aRequestedCarCount,
					relevantCarModelEO);

			return new BCcProtocolRequestCarModelData(
					aProtocolCarModelEO,
					aProtocolBaseConditionCarModelEO,
					null,
					null,
					null,
					null,
					null,
					null,
					validSince,
					validUntil,
					protocolRequestTransformType.getProtocolRequestTransformType(),
					protocolRequestCarModelOptionData.isAssignmentDataChanged(),
					protocolRequestCarModelVersionData.isAssignmentDataChanged(),
					aOriginalRequestedCarCount,
					aOriginalRequestedDiscount,
					aOriginalDiscountType,
					aRequestedCarCount,
					aRequestedDiscount,
					aRequestedDiscountType,
					aRequestedDealerRestMargin,
					aRequestedDealerRestMarginAmount,
					protocolRequestCarModelOptionData.getAssignmentDataList(),
					protocolRequestCarModelVersionData.getAssignmentDataList(),
					BCnProtocolRequestCarModelState.PENDING
			);
		}
		else if (BCnProtocolRequestExtendedTransformType.REPLACE_CAR_MODEL.equals(protocolRequestTransformType)) {
			if (aProtocolCarModelEO == null) {
				throw new IllegalStateException(
						"The protocol car model is required for the transform type [" + protocolRequestTransformType + "]!");
			}

			Date validSince = aForcedValidSince != null ? aForcedValidSince : aProtocolCarModelEO.getValidSince();

			BCcCarModelEO relevantCarModelEO = resolveRelevantCarModel(aProtocolCarModelEO, aProtocolBaseConditionCarModelEO, null);
			protocolRequestCarModelOptionData = recalculateProtocolRequestCarModelOptions(
					protocolRequestCarModelOptionData,
					relevantCarModelEO);
			protocolRequestCarModelVersionData = recalculateProtocolRequestCarModelVersions(
					protocolRequestCarModelVersionData,
					aProtocolCarModelEO.getCarCount(),
					relevantCarModelEO);

			return new BCcProtocolRequestCarModelData(
					aProtocolCarModelEO,
					aProtocolBaseConditionCarModelEO,
					null,
					aProtocolCarModelEO.getCarCount(),
					aProtocolCarModelEO.getDiscount(),
					aProtocolCarModelEO.getDiscountType(),
					aProtocolCarModelEO.getDealerRestMargin(),
					aProtocolCarModelEO.getDealerRestMarginAmount(),
					validSince,
					aProtocolCarModelEO.getValidUntil(),
					protocolRequestTransformType.getProtocolRequestTransformType(),
					protocolRequestCarModelOptionData.isAssignmentDataChanged(),
					protocolRequestCarModelVersionData.isAssignmentDataChanged(),
					aOriginalRequestedCarCount,
					aOriginalRequestedDiscount,
					aOriginalDiscountType,
					null,
					null,
					null,
					null,
					null,
					protocolRequestCarModelOptionData.getAssignmentDataList(),
					protocolRequestCarModelVersionData.getAssignmentDataList(),
					BCnProtocolRequestCarModelState.PENDING);

		}
		else if (BCnProtocolRequestExtendedTransformType.CHANGED_DISCOUNT.equals(protocolRequestTransformType)
				|| BCnProtocolRequestExtendedTransformType.CHANGED_CAR_MODEL_OPTIONS_OR_VERSIONS.equals(protocolRequestTransformType)) {
			if (aProtocolCarModelEO == null) {
				throw new IllegalStateException(
						"The protocol car model is required for the transform type [" + protocolRequestTransformType + "]!");
			}

			Date validSince = aForcedValidSince != null ? aForcedValidSince : aProtocolRequestEO.getValidSince();
			Date validUntil;
			if (aValidUntil != null && aValidUntil.compareTo(aProtocolRequestEO.getValidSince()) > 0
					&& aValidUntil.compareTo(aProtocolRequestEO.getValidUntil()) <= 0) {
				validUntil = aValidUntil;
			}
			else {
				validUntil = aProtocolRequestEO.getValidUntil();
			}

			Integer requestedCarCount = aRequestedCarCount;
			BigDecimal requestedDiscount = aRequestedDiscount;
			BCnDiscountType requestedDiscountType = aRequestedDiscountType;
			BigDecimal requestedDealerRestMargin = aRequestedDealerRestMargin;
			BigDecimal requestedDealerRestMarginAmount = aRequestedDealerRestMarginAmount;
			if (BCnProtocolRequestExtendedTransformType.CHANGED_CAR_MODEL_OPTIONS_OR_VERSIONS.equals(protocolRequestTransformType)) {
				requestedCarCount = aProtocolCarModelEO.getCarCount();
				requestedDiscount = aProtocolCarModelEO.getDiscount();
				requestedDiscountType = aProtocolCarModelEO.getDiscountType();
				requestedDealerRestMargin = aProtocolCarModelEO.getDealerRestMargin();
				requestedDealerRestMarginAmount = aProtocolCarModelEO.getDealerRestMarginAmount();
			}

			BCcCarModelEO relevantCarModelEO = resolveRelevantCarModel(aProtocolCarModelEO, aProtocolBaseConditionCarModelEO, null);
			protocolRequestCarModelOptionData = recalculateProtocolRequestCarModelOptions(
					protocolRequestCarModelOptionData,
					relevantCarModelEO);
			protocolRequestCarModelVersionData = recalculateProtocolRequestCarModelVersions(
					protocolRequestCarModelVersionData,
					requestedCarCount,
					relevantCarModelEO);

			return new BCcProtocolRequestCarModelData(
					aProtocolCarModelEO,
					aProtocolBaseConditionCarModelEO,
					null,
					aProtocolCarModelEO.getCarCount(),
					aProtocolCarModelEO.getDiscount(),
					aProtocolCarModelEO.getDiscountType(),
					aProtocolCarModelEO.getDealerRestMargin(),
					aProtocolCarModelEO.getDealerRestMarginAmount(),
					validSince,
					validUntil,
					protocolRequestTransformType.getProtocolRequestTransformType(),
					protocolRequestCarModelOptionData.isAssignmentDataChanged(),
					protocolRequestCarModelVersionData.isAssignmentDataChanged(),
					aOriginalRequestedCarCount,
					aOriginalRequestedDiscount,
					aOriginalDiscountType,
					requestedCarCount,
					requestedDiscount,
					requestedDiscountType,
					requestedDealerRestMargin,
					requestedDealerRestMarginAmount,
					protocolRequestCarModelOptionData.getAssignmentDataList(),
					protocolRequestCarModelVersionData.getAssignmentDataList(),
					BCnProtocolRequestCarModelState.PENDING);
		}
		else if (BCnProtocolRequestExtendedTransformType.CHANGED_VALIDITY.equals(protocolRequestTransformType)) {
			if (aProtocolCarModelEO == null) {
				throw new IllegalStateException(
						"The protocol car model is required for the transform type [" + protocolRequestTransformType + "]!");
			}
			if (aValidUntil == null) {
				throw new IllegalStateException("The valid until is required for the transform type [" + protocolRequestTransformType + "]!");
			}

			Date validSince = aForcedValidSince != null ? aForcedValidSince : aProtocolCarModelEO.getValidSince();
			Date validUntil;
			if (aValidUntil.compareTo(aProtocolRequestEO.getValidSince()) < 0) {
				validUntil = BCsCommonUtils.normalizeValidUntil(aProtocolRequestEO.getValidSince(), -1);
			}
			else if (aValidUntil.compareTo(aProtocolRequestEO.getValidUntil()) <= 0) {
				validUntil = aValidUntil;
			}
			else {
				validUntil = aProtocolRequestEO.getValidUntil();
			}

			return new BCcProtocolRequestCarModelData(
					aProtocolCarModelEO,
					null,
					null,
					aProtocolCarModelEO.getCarCount(),
					aProtocolCarModelEO.getDiscount(),
					aProtocolCarModelEO.getDiscountType(),
					aProtocolCarModelEO.getDealerRestMargin(),
					aProtocolCarModelEO.getDealerRestMarginAmount(),
					validSince,
					validUntil,
					protocolRequestTransformType.getProtocolRequestTransformType(),
					false,
					false,
					aOriginalRequestedCarCount,
					aOriginalRequestedDiscount,
					aOriginalDiscountType,
					null,
					null,
					null,
					null,
					null,
					protocolRequestCarModelOptionData.getAssignmentDataList(),
					protocolRequestCarModelVersionData.getAssignmentDataList(),
					BCnProtocolRequestCarModelState.PENDING
			);
		}
		else if (BCnProtocolRequestExtendedTransformType.NO_CHANGE.equals(protocolRequestTransformType)) {
			if (aProtocolCarModelEO == null) {
				throw new IllegalStateException(
						"The protocol car model is required for the transform type [" + protocolRequestTransformType + "]!");
			}

			return new BCcProtocolRequestCarModelData(
					aProtocolCarModelEO,
					null,
					null,
					aProtocolCarModelEO.getCarCount(),
					aProtocolCarModelEO.getDiscount(),
					aProtocolCarModelEO.getDiscountType(),
					aProtocolCarModelEO.getDealerRestMargin(),
					aProtocolCarModelEO.getDealerRestMarginAmount(),
					null,
					null,
					protocolRequestTransformType.getProtocolRequestTransformType(),
					false,
					false,
					aOriginalRequestedCarCount,
					aOriginalRequestedDiscount,
					aOriginalDiscountType,
					null,
					null,
					null,
					null,
					null,
					protocolRequestCarModelOptionData.getAssignmentDataList(),
					protocolRequestCarModelVersionData.getAssignmentDataList(),
					BCnProtocolRequestCarModelState.NONE
			);
		}
		else if (BCnProtocolRequestExtendedTransformType.UNSUPPORTED_CAR_MODEL.equals(protocolRequestTransformType)) {
			return new BCcProtocolRequestCarModelData(
					aProtocolCarModelEO,
					null,
					aCarModelEO,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					protocolRequestTransformType.getProtocolRequestTransformType(),
					false,
					false,
					aOriginalRequestedCarCount,
					aOriginalRequestedDiscount,
					aOriginalDiscountType,
					null,
					null,
					null,
					null,
					null,
					protocolRequestCarModelOptionData.getAssignmentDataList(),
					protocolRequestCarModelVersionData.getAssignmentDataList(),
					BCnProtocolRequestCarModelState.NONE);
		}
		else {
			throw new IllegalStateException("Unsupported transformation!");
		}

	}

	private BCcProtocolRequestCarModelAssignmentData<BCcProtocolRequestCarModelVersionData> recalculateProtocolRequestCarModelVersions(
			BCcProtocolRequestCarModelAssignmentData<BCcProtocolRequestCarModelVersionData> aProtocolRequestCarModelVersionData,
			Integer aCarCount,
			BCcCarModelEO aCarModelEO) {

		boolean changed = false;
		Integer carCountTotal = 0;
		List<BCcProtocolRequestCarModelVersionData> selectedProtocolRequestCarModelVersionList = new ArrayList<>();
		List<BCcProtocolRequestCarModelVersionData> protocolRequestCarModelVersionList = new ArrayList<>();
		for (BCcProtocolRequestCarModelVersionData protocolRequestCarModelVersionData : aProtocolRequestCarModelVersionData.getAssignmentDataList()) {
			BCcCarModelVersionEO carModelVersionEO = protocolRequestCarModelVersionData.getCarModelVersion();
			BCcCarModelVersionEO recalculatedCarModelVersion = carModelHelper.resolveCarModelVersion(aCarModelEO, carModelVersionEO);

			BCcProtocolRequestCarModelVersionData recalculatedProtocolRequestCarModelVersionData;
			if (BCsObjectUtils.objectsEqual(carModelVersionEO.getCarModelVersionId(), recalculatedCarModelVersion)) {
				recalculatedProtocolRequestCarModelVersionData = protocolRequestCarModelVersionData;
			}
			else {
				if (recalculatedCarModelVersion == null && !Boolean.TRUE.equals(protocolRequestCarModelVersionData.getDeleted())) {
					if (Boolean.TRUE.equals(protocolRequestCarModelVersionData.getCurrentSelected())) {
						recalculatedProtocolRequestCarModelVersionData = new BCcProtocolRequestCarModelVersionData(
								protocolRequestCarModelVersionData.getCarModelVersion(),
								protocolRequestCarModelVersionData.getCurrentSelected(),
								null,
								null,
								null,
								true);
					}
					else {
						continue;
					}
				}
				else {
					recalculatedProtocolRequestCarModelVersionData = new BCcProtocolRequestCarModelVersionData(
							recalculatedCarModelVersion,
							protocolRequestCarModelVersionData.getCurrentSelected(),
							protocolRequestCarModelVersionData.getCurrentCarCount(),
							protocolRequestCarModelVersionData.getSelected(),
							protocolRequestCarModelVersionData.getCarCount(),
							protocolRequestCarModelVersionData.isDeleted);

				}
			}
			if (Boolean.TRUE.equals(recalculatedProtocolRequestCarModelVersionData.getSelected())) {
				carCountTotal = BCsCommonUtils.sumIntegers(carCountTotal, recalculatedProtocolRequestCarModelVersionData.getCarCount());
				selectedProtocolRequestCarModelVersionList.add(recalculatedProtocolRequestCarModelVersionData);
			}

			protocolRequestCarModelVersionList.add(recalculatedProtocolRequestCarModelVersionData);
			changed = changed || resolveIsProtocolRequestCarModelVersionChanged(recalculatedProtocolRequestCarModelVersionData);
		}

		if (!BCsObjectUtils.objectsEqual(aCarCount, carCountTotal)) {
			List<Integer> carCountList = selectedProtocolRequestCarModelVersionList.stream().map(e -> BCsCommonUtils.coalesce(
					e.getCarCount(),
					0)).collect(Collectors.toList());
			List<Integer> balancedCarCountList = BCsCommonUtils.balanceDistributedValues(aCarCount, carCountList);

			for (int i = 0; i < selectedProtocolRequestCarModelVersionList.size(); i++) {
				Integer newCarCount = balancedCarCountList.get(i);

				BCcProtocolRequestCarModelVersionData protocolRequestCarModelVersionData = selectedProtocolRequestCarModelVersionList.get(i);
				changed = updateValue(
						newCarCount,
						protocolRequestCarModelVersionData.getCarCount(),
						protocolRequestCarModelVersionData::setCarCount,
						changed);
			}
		}

		return new BCcProtocolRequestCarModelAssignmentData<>(changed, protocolRequestCarModelVersionList);

	}

	private BCcProtocolRequestCarModelAssignmentData<BCcProtocolRequestCarModelOptionData> recalculateProtocolRequestCarModelOptions(
			BCcProtocolRequestCarModelAssignmentData<BCcProtocolRequestCarModelOptionData> aProtocolRequestCarModelOptionData,
			BCcCarModelEO aCarModelEO) {

		boolean changed = false;
		List<BCcProtocolRequestCarModelOptionData> protocolRequestCarModelOptionList = new ArrayList<>();
		for (BCcProtocolRequestCarModelOptionData protocolRequestCarModelOptionData : aProtocolRequestCarModelOptionData.getAssignmentDataList()) {
			BCcCarModelOptionEO carModelOptionEO = carModelHelper.resolveCarModelOption(
					aCarModelEO,
					protocolRequestCarModelOptionData.getCarModelOption());

			if (BCsObjectUtils.objectsEqual(carModelOptionEO, protocolRequestCarModelOptionData.getCarModelOption())) {
				protocolRequestCarModelOptionList.add(protocolRequestCarModelOptionData);
				changed = changed || resolveIsProtocolRequestCarModelOptionChanged(protocolRequestCarModelOptionData);
			}
			else if (carModelOptionEO == null) {
				if (!Boolean.TRUE.equals(protocolRequestCarModelOptionData.getDeleted())) {
					protocolRequestCarModelOptionList.add(new BCcProtocolRequestCarModelOptionData(
							protocolRequestCarModelOptionData.getCarModelOption(),
							protocolRequestCarModelOptionData.getCurrentSelected(),
							protocolRequestCarModelOptionData.getCurrentDiscount(),
							protocolRequestCarModelOptionData.getCurrentDiscountAmount(),
							null,
							null,
							null,
							true));
					changed = true;
				}
			}
			else {
				protocolRequestCarModelOptionData = new BCcProtocolRequestCarModelOptionData(
						carModelOptionEO,
						protocolRequestCarModelOptionData.getCurrentSelected(),
						protocolRequestCarModelOptionData.getCurrentDiscount(),
						protocolRequestCarModelOptionData.getCurrentDiscountAmount(),
						protocolRequestCarModelOptionData.getSelected(),
						protocolRequestCarModelOptionData.getDiscount(),
						protocolRequestCarModelOptionData.getDiscountAmount(),
						protocolRequestCarModelOptionData.isDeleted);

				protocolRequestCarModelOptionList.add(protocolRequestCarModelOptionData);
				changed = changed || resolveIsProtocolRequestCarModelOptionChanged(protocolRequestCarModelOptionData);
			}
		}

		return new BCcProtocolRequestCarModelAssignmentData<>(changed, protocolRequestCarModelOptionList);
	}

	private void rejectInvalidProtocolRequestCarModels(BCcProtocolRequestEO aProtocolRequestEO) {

		List<Pair<BCiCarModelEO, Range<Date>>> carModelList = resolveProtocolRequestCarModelOverlappingValidationList(aProtocolRequestEO);
		if (carModelList.isEmpty()) {
			return;
		}

		Map<BCiCarModelEO, Range<Date>> carModelMap = carModelList.stream()
				.collect(Collectors.toMap(
						Pair::getLeft,
						Pair::getRight,
						(aExisting, aReplacement) -> {
							throw localizableException(
									BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_CORE_PROTOCOLCORESERVICE_DUPLICATEDCARMODELS),
									BCnMessageType.WARNING);
						}));

		List<BCiCarModelEO> invalidCarModelList = carModelHelper.validateCarModelSet(carModelMap.keySet());
		if (!invalidCarModelList.isEmpty()) {
			for (BCcProtocolRequestCarModelEO protocolRequestCarModelEO : aProtocolRequestEO.getProtocolRequestCarModelCollection()) {
				BCcCarModelEO carModelEO = resolveRelevantCarModel(protocolRequestCarModelEO);
				if (invalidCarModelList.contains(carModelEO)) {

					if (BCnProtocolRequestTransformType.NEW_CAR_MODEL.equals(protocolRequestCarModelEO.getTransformType())
							&& (BCnProtocolRequestCarModelState.PENDING.equals(protocolRequestCarModelEO.getState())
							|| BCnProtocolRequestCarModelState.ACCEPTED.equals(protocolRequestCarModelEO.getState()))) {

						protocolRequestCarModelEO.setState(BCnProtocolRequestCarModelState.REJECTED);
					}
				}
			}
		}
	}

	@Override
	public void updateProtocolRequestCarModelInconsistencies(BCcDataId aProtocolRequestCarModelId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				LockMode.NONE);

		BCcProtocolRequestEO protocolRequestEO = protocolRequestCarModelEO.getProtocolRequest();
		if (!protocolRequestEO.getProtocolRequestState().isOpen()) {
			throw new IllegalStateException(
					"The protocol request [" + protocolRequestEO.getProtocolRequestCode() + "] can't be updated. Invalid state ["
							+ protocolRequestEO.getProtocolRequestState() + "]!");
		}

		updateProtocolRequestCarModelInconsistencies(protocolRequestCarModelEO);
	}

	private void updateProtocolRequestCarModelInconsistencies(BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO) {

		boolean isProfleetsInconsistent = resolveIsProtocolRequestCarModelProfleetsInconsistent(aProtocolRequestCarModelEO);
		boolean isFleetSalesInconsistent = resolveIsProtocolRequestCarModelFleetSalesInconsistent(aProtocolRequestCarModelEO);

		aProtocolRequestCarModelEO.setProfleetsInconsistency(isProfleetsInconsistent);
		aProtocolRequestCarModelEO.setFleetSalesInconsistency(isFleetSalesInconsistent);
	}

	private boolean resolveIsProtocolRequestCarModelFleetSalesInconsistent(BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO) {

		BCnProtocolRequestTransformType transformType = aProtocolRequestCarModelEO.getTransformType();
		if (transformType == null || aProtocolRequestCarModelEO.getValidSince() == null) {
			return false;
		}

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = resolveRelevantProtocolBaseConditionCarModel(
				aProtocolRequestCarModelEO);
		if (protocolBaseConditionCarModelEO == null) {
			return false;
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionCarModelEO.getProtocolBaseCondition().getProtocolType();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
				protocolTypeEO.getProtocolTypeId(),
				aProtocolRequestCarModelEO.getValidSince());

		return !BCsObjectUtils.objectsEqual(protocolBaseConditionEO, protocolBaseConditionCarModelEO.getProtocolBaseCondition());
	}

	private boolean resolveIsProtocolRequestCarModelProfleetsInconsistent(BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO) {

		BCnProtocolRequestTransformType transformType = aProtocolRequestCarModelEO.getTransformType();
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		BCcProtocolCarModelEO protocolCarModelEO = aProtocolRequestCarModelEO.getProtocolCarModel();
		if (BCnProtocolRequestTransformType.REPLACE_CAR_MODEL.equals(transformType)) {
			BCcCarModelEO carModelEO = resolveRelevantCarModel(aProtocolRequestCarModelEO);
			boolean carModelLcdvSuperSet = carModelHelper.resolveIsCarModelLcdvDefinitionSuperior(
					protocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel(),
					carModelEO);
			return !carModelLcdvSuperSet;
		}
		else if (BCnProtocolRequestTransformType.CHANGED_VALIDITY.equals(transformType)) {
			if (!protocolCarModelEO.getValidUntil().before(currentDate) && !aProtocolRequestCarModelEO.getValidUntil().after(currentDate)) {
				return true;
			}
			if ((!aProtocolRequestCarModelEO.getValidSince().after(currentDate) || !protocolCarModelEO.getValidSince().after(currentDate))
					&& !BCsObjectUtils.objectsEqual(protocolCarModelEO.getValidSince(), aProtocolRequestCarModelEO.getValidSince())) {
				return true;
			}
		}
		else if (BCnProtocolRequestTransformType.CHANGED_DISCOUNT.equals(transformType)) {
			if (!aProtocolRequestCarModelEO.getValidSince().after(currentDate)) {
				return true;
			}
		}

		return false;
	}

	@Override
	public BCnProtocolRequestTransformType resolveProtocolRequestTransformType(
			BCcDataId aProtocolRequestCarModelId,
			Integer aRequestedCarCount,
			BigDecimal aRequestedDiscount,
			BCnDiscountType aRequestedDiscountType,
			BigDecimal aRequestedDealerRestMargin,
			BigDecimal aRequestedDealerRestMarginAmount,
			Date aForcedValidSince,
			Date aValidUntil) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				LockMode.NONE);

		BCnProtocolRequestTransformType transformType = protocolRequestCarModelEO.getTransformType();
		if (BCnProtocolRequestTransformType.NEW_CAR_MODEL.equals(transformType)
				|| BCnProtocolRequestTransformType.REPLACE_CAR_MODEL.equals(transformType)) {
			return transformType;
		}

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = resolveRelevantProtocolBaseConditionCarModel(
				protocolRequestCarModelEO);
		BCcCarModelEO carModelEO = resolveRelevantCarModel(protocolRequestCarModelEO);

		BCnProtocolRequestExtendedTransformType protocolRequestExtendedTransformType = resolveProtocolRequestExtendedTransformType(
				protocolRequestCarModelEO.getProtocolCarModel(),
				protocolBaseConditionCarModelEO,
				carModelEO,
				aRequestedCarCount,
				aRequestedDiscount,
				aRequestedDiscountType,
				aRequestedDealerRestMargin,
				aRequestedDealerRestMarginAmount,
				true,
				aForcedValidSince,
				aValidUntil,
				protocolRequestCarModelEO.isCarModelOptionDataChanged(),
				protocolRequestCarModelEO.isCarModelVersionDataChanged());

		return protocolRequestExtendedTransformType != null ? protocolRequestExtendedTransformType.getProtocolRequestTransformType() : null;
	}

	@Override
	public BCiProtocolRequestCarModelEffectiveData resolveProtocolRequestCarModelEffectiveData(BCcDataId aProtocolRequestCarModelId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				LockMode.NONE);

		return protocolRequestHelper.resolveProtocolRequestCarModelEffectiveData(protocolRequestCarModelEO);
	}

	@Override
	public void transferProtocolRequestData(
			BCiSessionUser aSessionUser,
			BCiDataModificationContext aModificationContext,
			BCcDataId aProtocolRequestId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);
		BCcProtocolEO protocolEO = protocolRequestEO.getProtocol();

		if (!BCnProtocolRequestState.APPROVED.equals(protocolRequestEO.getProtocolRequestState())) {
			throw new IllegalStateException(
					"The protocol request [" + protocolRequestEO.getProtocolRequestCode() + "] can't be transformed. Invalid state ["
							+ protocolRequestEO.getProtocolRequestState() + "]!");
		}
		if (BCnProtocolRequestType.REQUEST_FOR_CANCELLATION.equals(protocolRequestEO.getProtocolRequestType())) {
			return;
		}

		BCcProfitabilityStudyEO profitabilityStudyEO = protocolRequestEO.getCurrentProfitabilityStudy();
		invalidateCurrentProtocolProfitabilityStudy(
				aSessionUser,
				aModificationContext,
				protocolEO,
				true,
				BCsCommonUtils.normalizeValidUntil(protocolRequestEO.getValidSince(), -1));

		if (profitabilityStudyEO != null && !BCnProfitabilityStudyState.VALIDATED.equals(profitabilityStudyEO.getState())) {
			throw new IllegalStateException(
					"The protocol request [" + protocolRequestEO.getProtocolRequestCode()
							+ "] can't be transformed. The current profitability study is not validated ["
							+ profitabilityStudyEO.getProfitabilityStudyCode() + "]!");
		}

		Date originalProtocolValidSince = protocolEO.getValidSince();
		Date originalProtocolValidUntil = protocolEO.getValidUntil();

		transferProtocolRequestProtocolData(aModificationContext, protocolRequestEO);

		for (BCcProtocolRequestCarModelEO protocolRequestCarModelEO : protocolRequestEO.getProtocolRequestCarModelCollection()) {

			BCnProtocolRequestCarModelState state = protocolRequestCarModelEO.getState();
			if (BCnProtocolRequestCarModelState.PENDING.equals(state)) {
				throw new IllegalStateException(
						"Protocol request [" + protocolRequestEO.getProtocolRequestCode()
								+ "] can't be transfered to the protocol. The protocol request car model ["
								+ protocolRequestCarModelEO.getProtocolRequestCarModelCode() + "] is in the state [" + state + "]!");
			}

			if (BCnProtocolRequestCarModelState.ACCEPTED.equals(state)) {
				transferProtocolRequestCarModel(
						aModificationContext,
						originalProtocolValidSince,
						originalProtocolValidUntil,
						protocolRequestCarModelEO);
			}
			else {
				/* we must use the new profitability study model even if no other fields are changed... */
				BCcProtocolCarModelEO protocolCarModelEO = protocolRequestCarModelEO.getProtocolCarModel();
				if (protocolCarModelEO != null) {
					protocolCarModelEO.setProfitabilityStudyCarModel(protocolRequestCarModelEO.getProfitabilityStudyCarModel());
				}
			}
		}

		protocolEO.setCurrentProfitabilityStudy(profitabilityStudyEO);
		if (!BCnProtocolFinancingType.CAN_BE_F2M_PROTOCOL.equals(protocolEO.getProtocolFinancingType())
				&& BCnProtocolRequestType.SOLICITATION.equals(protocolRequestEO.getProtocolRequestType())) {
			BCcProtocolRequestSolicitationEO protocolRequestSolicitationEO = protocolDAO.getProtocolRequestSolicitation(
					protocolRequestEO.getProtocolRequestId(),
					LockMode.NONE);
			protocolEO.setProtocolFinancingType(protocolRequestSolicitationEO.getSolicitationProtocolFinancingType());
		}
	}

	private void transferProtocolRequestProtocolData(
			BCiDataModificationContext aModificationContext,
			BCcProtocolRequestEO aProtocolRequestEO) {

		if (!aProtocolRequestEO.isProtocolDataSupported()) {
			return;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcUserEO currentUserEO = resolveModificationUser(aModificationContext);
		Date currentDate = aModificationContext.getModificationDate();

		BCcProtocolEO protocolEO = aProtocolRequestEO.getProtocol();

		Date oldValidSince = protocolEO.getValidSince();
		Date oldValidUntil = protocolEO.getValidUntil();

		boolean validityPeriodChanged = updateValue(
				aProtocolRequestEO.getProtocolValidSince(),
				oldValidSince,
				protocolEO::setValidSince,
				false);
		validityPeriodChanged = updateValue(
				aProtocolRequestEO.getProtocolValidUntil(),
				oldValidUntil,
				protocolEO::setValidUntil,
				validityPeriodChanged);
		boolean baseDataChanged = updateValue(
				aProtocolRequestEO.getProtocolComment(),
				protocolEO.getComment(),
				protocolEO::setComment,
				validityPeriodChanged);

		List<BCcDataId> promoCodeIdList = aProtocolRequestEO.getProtocolRequestPromoCodeCollection().stream()
				.filter(e -> Boolean.TRUE.equals(e.getSelected()))
				.map(e -> e.getPromoCode().getPromoCodeId())
				.collect(Collectors.toList());
		boolean promoCodeDataChanged = updateProtocolPromoCodeList(protocolEO.getProtocolId(), promoCodeIdList, oldValidSince, oldValidUntil);

		if (baseDataChanged || promoCodeDataChanged) {

			protocolEO.setChangedBy(currentUserEO);
			protocolEO.setChangedAt(currentDate);

			protocolHelper.insertProtocolHistory(protocolEO, aProtocolRequestEO, null);
		}

		Map<BCcBenefitEO, BCcProtocolBenefitEO> protocolBenefitMap = new HashMap<>();
		Map<String, BCcProtocolBenefitEO> protocolBenefitNameMap = new HashMap<>();
		for (BCcProtocolBenefitEO protocolBenefitEO : protocolEO.getProtocolBenefitCollection()) {
			if (protocolBenefitEO.getBenefit() != null) {
				protocolBenefitMap.put(protocolBenefitEO.getBenefit(), protocolBenefitEO);
			}
			else {
				protocolBenefitNameMap.put(protocolBenefitEO.getBenefitName(), protocolBenefitEO);
			}
		}

		AtomicBoolean benefitDataChanged = new AtomicBoolean(false);
		aProtocolRequestEO.getProtocolRequestBenefitCollection().forEach(e -> {
					BCcBenefitEO benefitEO = e.getBenefit();
					BCcProtocolBenefitEO protocolBenefitEO;
					if (benefitEO != null) {
						protocolBenefitEO = protocolBenefitMap.remove(benefitEO);
					}
					else {
						protocolBenefitEO = protocolBenefitNameMap.remove(e.getBenefitName());
					}

					if (Boolean.TRUE.equals(e.getSelected())) {
						boolean changed;
						if (protocolBenefitEO == null) {
							changed = true;

							protocolBenefitEO = new BCcProtocolBenefitEO();
							protocolBenefitEO.setProtocol(protocolEO);
							protocolBenefitEO.setBenefit(benefitEO);
							protocolBenefitEO.setBenefitName(e.getBenefitName());
							protocolBenefitEO.setDescription(e.getDescription());

							protocolDAO.insertProtocolBenefit(protocolBenefitEO);
						}
						else {
							changed = updateValue(e.getDescription(), protocolBenefitEO.getDescription(), protocolBenefitEO::setDescription, false);
						}

						if (changed) {
							insertProtocolBenefitHistory(aModificationContext, protocolBenefitEO, e, false);
							benefitDataChanged.set(true);
						}
					}
					else if (protocolBenefitEO != null) {
						insertProtocolBenefitHistory(aModificationContext, protocolBenefitEO, e, true);
						protocolDAO.deleteProtocolBenefit(protocolBenefitEO);
						benefitDataChanged.set(true);
					}

				}
		);

		Stream.of(protocolBenefitMap.values().stream(), protocolBenefitNameMap.values().stream()).flatMap(e -> e).forEach(e -> {
			getLog().warn("Deleting protocol benefit without reference to change request! [" + aProtocolRequestEO.getProtocolRequestId() + " /"
					+ e.getProtocolBenefitId() + "]");

			insertProtocolBenefitHistory(aModificationContext, e, null, true);
			protocolDAO.deleteProtocolBenefit(e);
			benefitDataChanged.set(true);
		});

		if (validityPeriodChanged) {
			updateProtocolValidityDependantData(
					aModificationContext,
					protocolEO.getProtocolId(),
					protocolEO.getProtocolState(),
					aProtocolRequestEO.getCurrentProtocolValidSince(),
					aProtocolRequestEO.getCurrentProtocolValidUntil());
		}
		if (baseDataChanged || promoCodeDataChanged || benefitDataChanged.get()) {
			externalSystemNotifier.notifyExternalSystem(BCnExternalSystemNotificationType.PROTOCOL_UPDATE, protocolEO.getDataId());
		}
	}

	private void transferProtocolRequestCarModel(
			BCiDataModificationContext aModificationContext,
			Date aOriginalProtocolValidSince,
			Date aOriginalProtocolValidUntil,
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO) {

		BCnProtocolRequestTransformType transformType = aProtocolRequestCarModelEO.getTransformType();
		BCcProtocolCarModelEO protocolCarModelEO = aProtocolRequestCarModelEO.getProtocolCarModel();

		updateProtocolRequestCarModelInconsistencies(aProtocolRequestCarModelEO);

		if (BCnProtocolRequestTransformType.NEW_CAR_MODEL.equals(transformType)) {
			if (protocolCarModelEO != null) {
				throw new IllegalStateException("Invalid transform type [" + transformType + "] for protocol request car model ["
						+ aProtocolRequestCarModelEO.getProtocolRequestCarModelCode() + "]!");
			}

			BCcProtocolCarModelEO newProtocolCarModelEO = createProtocolCarModel(
					aProtocolRequestCarModelEO,
					aProtocolRequestCarModelEO.getProtocolBaseConditionCarModel(),
					aProtocolRequestCarModelEO.getRequestedCarCount(),
					aProtocolRequestCarModelEO.getRequestedDiscount(),
					aProtocolRequestCarModelEO.getRequestedDiscountType(),
					aProtocolRequestCarModelEO.getRequestedDealerRestMargin(),
					aProtocolRequestCarModelEO.getRequestedDealerRestMarginAmount());

			fixOverlappingProtocolCarModels(aModificationContext, aProtocolRequestCarModelEO, newProtocolCarModelEO);

			insertProtocolCarModelHistory(aModificationContext, newProtocolCarModelEO, aProtocolRequestCarModelEO);

			externalSystemNotifier.notifyExternalSystem(
					BCnExternalSystemNotificationType.PROTOCOL_CAR_MODEL_UPDATE,
					newProtocolCarModelEO.getProtocolCarModelId());
		}
		else if (BCnProtocolRequestTransformType.REPLACE_CAR_MODEL.equals(transformType)) {
			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = resolveRelevantProtocolBaseConditionCarModel(
					aProtocolRequestCarModelEO);

			if (protocolBaseConditionCarModelEO == null) {
				throw new IllegalStateException("The protocol base condition car model doesn't exist!");
			}

			BCcProtocolBaseConditionCarModelEO originalProtocolBaseConditionCarModelEO = protocolCarModelEO.getProtocolBaseConditionCarModel();
			if (BCsObjectUtils.objectsEqual(
					protocolBaseConditionCarModelEO.getCarModel(),
					originalProtocolBaseConditionCarModelEO.getCarModel())) {
				throw new IllegalStateException("Model can not be replaced by the same model!");
			}

			BCcProtocolRequestEO protocolRequestEO = aProtocolRequestCarModelEO.getProtocolRequest();
			BCcProtocolEO protocolEO = protocolRequestEO.getProtocol();

			if ((aProtocolRequestCarModelEO.getRequestedCarCount() != null
					&& !BCsObjectUtils.objectsEqual(
					aProtocolRequestCarModelEO.getRequestedCarCount(),
					aProtocolRequestCarModelEO.getCurrentCarCount()))
					|| (aProtocolRequestCarModelEO.getRequestedDiscount() != null
					&& !BCsCommonUtils.bigDecimalsEqual(
					aProtocolRequestCarModelEO.getRequestedDiscount(),
					aProtocolRequestCarModelEO.getCurrentDiscount()))
					|| (aProtocolRequestCarModelEO.getRequestedDealerRestMargin() != null
					&& !BCsObjectUtils.objectsEqual(
					aProtocolRequestCarModelEO.getRequestedDealerRestMargin(),
					aProtocolRequestCarModelEO.getCurrentDealerRestMargin()))
					|| (aProtocolRequestCarModelEO.getRequestedDealerRestMarginAmount() != null
					&& !BCsObjectUtils.objectsEqual(
					aProtocolRequestCarModelEO.getRequestedDealerRestMarginAmount(),
					aProtocolRequestCarModelEO.getCurrentDealerRestMarginAmount()))
					|| (aProtocolRequestCarModelEO.getRequestedDiscountType() != null
					&& !BCsObjectUtils.objectsEqual(
					aProtocolRequestCarModelEO.getRequestedDiscountType(),
					aProtocolRequestCarModelEO.getCurrentDiscountType()))) {
				throw new IllegalStateException("Protocol car model data can not be changed!");
			}

			if (!BCsObjectUtils.objectsEqual(protocolCarModelEO.getValidSince(), aProtocolRequestCarModelEO.getValidSince()) &&
					!((BCsObjectUtils.objectsEqual(aProtocolRequestCarModelEO.getValidSince(), aOriginalProtocolValidSince)
							&& BCsObjectUtils.objectsEqual(protocolCarModelEO.getValidSince(), protocolEO.getValidSince())))) {
				throw new IllegalStateException("Protocol car model data can not be changed!");
			}
			if (!BCsObjectUtils.objectsEqual(protocolCarModelEO.getValidUntil(), aProtocolRequestCarModelEO.getValidUntil()) &&
					!((BCsObjectUtils.objectsEqual(aProtocolRequestCarModelEO.getValidUntil(), aOriginalProtocolValidUntil)
							&& BCsObjectUtils.objectsEqual(protocolCarModelEO.getValidUntil(), protocolEO.getValidUntil())))) {
				throw new IllegalStateException("Protocol car model data can not be changed!");
			}

			deleteProtocolCarModel(aModificationContext, protocolCarModelEO, aProtocolRequestCarModelEO, true);

			BCcProtocolCarModelEO newProtocolCarModelEO = createProtocolCarModel(
					aProtocolRequestCarModelEO,
					aProtocolRequestCarModelEO.getProtocolBaseConditionCarModel(),
					protocolCarModelEO.getCarCount(),
					protocolCarModelEO.getDiscount(),
					protocolCarModelEO.getDiscountType(),
					protocolCarModelEO.getDealerRestMargin(),
					protocolCarModelEO.getDealerRestMarginAmount());

			insertProtocolCarModelHistory(aModificationContext, newProtocolCarModelEO, aProtocolRequestCarModelEO);

			externalSystemNotifier.notifyExternalSystem(
					BCnExternalSystemNotificationType.PROTOCOL_CAR_MODEL_UPDATE,
					newProtocolCarModelEO.getProtocolCarModelId());
		}
		else if (BCnProtocolRequestTransformType.CHANGED_VALIDITY.equals(transformType)) {

			if (aProtocolRequestCarModelEO.getValidSince().after(aProtocolRequestCarModelEO.getValidUntil())) {
				deleteProtocolCarModel(aModificationContext, protocolCarModelEO, aProtocolRequestCarModelEO, true);
				return;
			}

			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = resolveRelevantProtocolBaseConditionCarModel(
					aProtocolRequestCarModelEO);

			if (protocolBaseConditionCarModelEO == null) {
				throw new IllegalStateException("The protocol base condition car model doesn't exist!");
			}

			if (!BCsObjectUtils.objectsEqual(protocolBaseConditionCarModelEO, protocolCarModelEO.getProtocolBaseConditionCarModel())) {
				throw new IllegalStateException("Base condition car model can not be chagned!");
			}

			Date protoBaseConditionReferenceDate = resolveProtocolBaseConditionReferenceDate(
					aProtocolRequestCarModelEO,
					protocolBaseConditionCarModelEO);
			protocolCarModelEO.setProfitabilityStudyCarModel(aProtocolRequestCarModelEO.getProfitabilityStudyCarModel());
			protocolCarModelEO.setValidSince(aProtocolRequestCarModelEO.getValidSince());
			protocolCarModelEO.setProtocolBaseConditionReferenceDate(protoBaseConditionReferenceDate);
			protocolCarModelEO.setValidUntil(aProtocolRequestCarModelEO.getValidUntil());
			protocolCarModelEO.setFleetSalesInconsistency(aProtocolRequestCarModelEO.isFleetSalesInconsistency());
			protocolCarModelEO.setProfleetsInconsistency(aProtocolRequestCarModelEO.isProfleetsInconsistency());

			fixOverlappingProtocolCarModels(aModificationContext, aProtocolRequestCarModelEO, protocolCarModelEO);

			insertProtocolCarModelHistory(aModificationContext, protocolCarModelEO, aProtocolRequestCarModelEO);

			externalSystemNotifier.notifyExternalSystem(
					BCnExternalSystemNotificationType.PROTOCOL_CAR_MODEL_UPDATE,
					protocolCarModelEO.getProtocolCarModelId());
		}
		else if (BCnProtocolRequestTransformType.CHANGED_DISCOUNT.equals(transformType)
				|| BCnProtocolRequestTransformType.CHANGED_CAR_MODEL_OPTIONS_OR_VERSIONS.equals(transformType)) {

			BCcProtocolCarModelEO newProtocolCarModelEO = createProtocolCarModel(
					aProtocolRequestCarModelEO,
					resolveRelevantProtocolBaseConditionCarModel(aProtocolRequestCarModelEO),
					aProtocolRequestCarModelEO.getRequestedCarCount(),
					aProtocolRequestCarModelEO.getRequestedDiscount(),
					aProtocolRequestCarModelEO.getRequestedDiscountType(),
					aProtocolRequestCarModelEO.getRequestedDealerRestMargin(),
					aProtocolRequestCarModelEO.getRequestedDealerRestMarginAmount());

			fixOverlappingProtocolCarModels(aModificationContext, aProtocolRequestCarModelEO, newProtocolCarModelEO);

			insertProtocolCarModelHistory(aModificationContext, newProtocolCarModelEO, aProtocolRequestCarModelEO);

			externalSystemNotifier.notifyExternalSystem(
					BCnExternalSystemNotificationType.PROTOCOL_CAR_MODEL_UPDATE,
					newProtocolCarModelEO.getProtocolCarModelId());

		}
		else {
			throw new IllegalStateException("Unknown transform type [" + transformType + "]!");
		}
	}

	private BCcProtocolCarModelEO createProtocolCarModel(
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
			Integer aCarCount,
			BigDecimal aDiscount,
			BCnDiscountType aDiscountType,
			BigDecimal aDealerRestMargin,
			BigDecimal aDealerRestMarginAmount) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolEO protocolEO = aProtocolRequestCarModelEO.getProtocolRequest().getProtocol();

		String protocolCarModelCode = generateProtocolCarModelCode(protocolEO);
		Date protoBaseConditionReferenceDate = resolveProtocolBaseConditionReferenceDate(
				aProtocolRequestCarModelEO,
				aProtocolBaseConditionCarModelEO);

		BCcProtocolCarModelEO protocolCarModelEO = new BCcProtocolCarModelEO();
		protocolCarModelEO.setProtocol(protocolEO);
		protocolCarModelEO.setProtocolBaseConditionCarModel(aProtocolBaseConditionCarModelEO);
		protocolCarModelEO.setProfitabilityStudyCarModel(aProtocolRequestCarModelEO.getProfitabilityStudyCarModel());
		protocolCarModelEO.setProtocolCarModelCode(protocolCarModelCode);
		protocolCarModelEO.setProtocolBaseConditionReferenceDate(protoBaseConditionReferenceDate);
		protocolCarModelEO.setValidSince(aProtocolRequestCarModelEO.getValidSince());
		protocolCarModelEO.setValidUntil(aProtocolRequestCarModelEO.getValidUntil());
		protocolCarModelEO.setCarCount(aCarCount);
		protocolCarModelEO.setDiscount(aDiscount);
		protocolCarModelEO.setDiscountType(aDiscountType);
		protocolCarModelEO.setDealerRestMargin(aDealerRestMargin);
		protocolCarModelEO.setDealerRestMarginAmount(aDealerRestMarginAmount);
		protocolCarModelEO.setCarModelComment(null);
		protocolCarModelEO.setPremiumComment(null);
		protocolCarModelEO.setFleetSalesInconsistency(aProtocolRequestCarModelEO.isFleetSalesInconsistency());
		protocolCarModelEO.setProfleetsInconsistency(aProtocolRequestCarModelEO.isProfleetsInconsistency());
		protocolCarModelEO.setDeleted(false);
		protocolCarModelEO.setDeletedInProtocolRequest(null);

		protocolCarModelEO = protocolDAO.insertProtocolCarModel(protocolCarModelEO);

		generateProtocolCarModelOptions(protocolCarModelEO, aProtocolRequestCarModelEO);
		generateProtocolCarModelVersions(protocolCarModelEO, aProtocolRequestCarModelEO);

		return protocolCarModelEO;
	}

	private void generateProtocolCarModelOptions(
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		aProtocolRequestCarModelEO.getProtocolRequestCarModelOptionCollection().stream().filter(e -> !Boolean.TRUE.equals(e.getDeleted()))
				.forEach(
						aProtocolRequestCarModelOptionEO -> {
							BCcCarModelOptionEO carModelOptionEO = aProtocolRequestCarModelOptionEO.getCarModelOption();
							BCcProtocolCarModelOptionEO protocolCarModelOptionEO = new BCcProtocolCarModelOptionEO();
							protocolCarModelOptionEO.setProtocolCarModel(aProtocolCarModelEO);
							protocolCarModelOptionEO.setCarModelOption(carModelOptionEO);
							protocolCarModelOptionEO.setSelected(aProtocolRequestCarModelOptionEO.getSelected());
							protocolCarModelOptionEO.setDiscount(aProtocolRequestCarModelOptionEO.getDiscount());
							protocolCarModelOptionEO.setDiscountAmount(aProtocolRequestCarModelOptionEO.getDiscountAmount());

							protocolDAO.insertProtocolCarModelOption(protocolCarModelOptionEO);
						});
	}

	private void generateProtocolCarModelVersions(
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		aProtocolRequestCarModelEO.getProtocolRequestCarModelVersionCollection().stream().filter(e -> !Boolean.TRUE.equals(e.getDeleted()))
				.forEach(
						aProtocolRequestCarModelVersionEO -> {
							BCcCarModelVersionEO carModelVersionEO = aProtocolRequestCarModelVersionEO.getCarModelVersion();
							BCcProtocolCarModelVersionEO protocolCarModelVersionEO = new BCcProtocolCarModelVersionEO();
							protocolCarModelVersionEO.setProtocolCarModel(aProtocolCarModelEO);
							protocolCarModelVersionEO.setCarModelVersion(carModelVersionEO);
							protocolCarModelVersionEO.setSelected(aProtocolRequestCarModelVersionEO.getSelected());
							protocolCarModelVersionEO.setCarCount(aProtocolRequestCarModelVersionEO.getCarCount());

							protocolDAO.insertProtocolCarModelVersion(protocolCarModelVersionEO);
						});
	}

	private Date resolveProtocolBaseConditionReferenceDate(
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO) {

		Date validSince = aProtocolRequestCarModelEO.getValidSince();
		if (!aProtocolRequestCarModelEO.isFleetSalesInconsistency()) {
			return validSince;
		}

		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolBaseConditionCarModelEO.getProtocolBaseCondition();
		boolean isInDateRange = BCsCommonUtils.resolveIsInDateRange(BCcDateRange.of(
				protocolBaseConditionEO.getValidSince(),
				protocolBaseConditionEO.getValidUntil()), validSince);
		if (isInDateRange) {
			throw new IllegalStateException("The model should not be inconsistent! ["
					+ aProtocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId() + "]!");
		}

		return BCsCommonUtils.normalizeValidSince(protocolBaseConditionEO.getValidSince());

	}

	private void fixOverlappingProtocolCarModels(
			BCiDataModificationContext aModificationContext,
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			BCcProtocolCarModelEO aProtocolCarModelEO) {

		List<BCcDataId> protocolCarModelList = getOverlappingProtocolCarModelList(
				aProtocolRequestCarModelEO,
				aProtocolCarModelEO,
				aProtocolRequestCarModelEO.getValidSince(),
				false);
		if (protocolCarModelList.isEmpty()) {
			return;
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		Date validSince = aProtocolRequestCarModelEO.getValidSince();
		Date validUntil = aProtocolRequestCarModelEO.getValidUntil();

		for (BCcDataId protocolCarModelId : protocolCarModelList) {
			BCcProtocolCarModelEO protocolCarModelEO = protocolDAO.getProtocolCarModel(protocolCarModelId, LockMode.NONE);

			if (protocolCarModelEO.getValidSince().compareTo(validUntil) > 0) {
				continue;
			}
			if (protocolCarModelEO.getValidSince().compareTo(validSince) >= 0) {
				deleteProtocolCarModel(protocolCarModelEO, aProtocolRequestCarModelEO);
			}
			else if (protocolCarModelEO.getValidSince().compareTo(validSince) <= 0) {
				Date newValidUntil = BCsCommonUtils.normalizeValidUntil(validSince, -1);
				protocolCarModelEO.setValidUntil(newValidUntil);
			}
			else {
				throw new IllegalStateException(
						"Unsupported model periods! Valid since :[" + validSince + "/" + protocolCarModelEO.getValidSince() + "]  Valid unti : ["
								+ validUntil + "/" + protocolCarModelEO.getValidUntil() + "]");
			}

			insertProtocolCarModelHistory(aModificationContext, protocolCarModelEO, aProtocolRequestCarModelEO);

			externalSystemNotifier.notifyExternalSystem(
					BCnExternalSystemNotificationType.PROTOCOL_CAR_MODEL_UPDATE,
					protocolCarModelEO.getProtocolCarModelId());
		}
	}

	@Override
	public void validateProtocolRequestCarModels(BCcDataId aProtocolRequestId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);
		if (resolveIsProtocolCarModelOverlappingSupported(protocolRequestEO, false)) {
			return;
		}

		List<Pair<BCiCarModelEO, Range<Date>>> carModelList = resolveProtocolRequestCarModelOverlappingValidationList(protocolRequestEO);

		validateCarModelsAndThrowException(
				BCrgPSAFSBundle.PROTOCOL_CORE_INVALIDMODELSINREQUEST,
				protocolRequestEO.getValidSince(),
				protocolRequestEO.getValidUntil(),
				carModelList);
	}

	private List<Pair<BCiCarModelEO, Range<Date>>> resolveProtocolRequestCarModelOverlappingValidationList(
			BCcProtocolRequestEO aProtocolRequestEO) {
		List<Pair<BCiCarModelEO, Range<Date>>> carModelList = aProtocolRequestEO.getProtocolRequestCarModelCollection().stream()
				.filter(aProtocolRequestCarModelEO -> {
					/* Exclude rejected new car models from the validation */
					if (BCnProtocolRequestTransformType.NEW_CAR_MODEL.equals(aProtocolRequestCarModelEO.getTransformType())
							&& BCnProtocolRequestCarModelState.REJECTED.equals(aProtocolRequestCarModelEO.getState())) {
						return false;
					}
					return true;
				})
				.filter(aProtocolRequestCarModelEO -> {
					/* Exclude the protocol request car models which are not within the protocol request period */
					if ((aProtocolRequestCarModelEO.getValidSince() != null
							&& aProtocolRequestCarModelEO.getValidSince().after(aProtocolRequestEO.getValidUntil()))
							|| (aProtocolRequestCarModelEO.getValidUntil() != null
							&& aProtocolRequestCarModelEO.getValidUntil().before(aProtocolRequestEO.getValidSince()))) {

						if (BCnProtocolRequestCarModelState.PENDING.equals(aProtocolRequestCarModelEO.getState())
								|| BCnProtocolRequestCarModelState.ACCEPTED.equals(aProtocolRequestCarModelEO.getState())) {

							return false;
						}
					}

					return true;
				})
				.map(aProtocolRequestCarModelEO -> {
					BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = resolveRelevantProtocolBaseConditionCarModel(
							aProtocolRequestCarModelEO);
					if (protocolBaseConditionCarModelEO == null) {
						return null;
					}

					BCcProtocolCarModelEO protocolCarModelEO = aProtocolRequestCarModelEO.getProtocolCarModel();
					BCiCarModelEO carModelEO = protocolBaseConditionCarModelEO.getCarModel();

					return Pair.of(
							carModelEO,
							Range.between(
									BCsCommonUtils.coalesce(
											aProtocolRequestCarModelEO.getValidSince(),
											protocolCarModelEO != null ? protocolCarModelEO.getValidSince() : null,
											aProtocolRequestEO.getValidSince()),
									BCsCommonUtils.coalesce(
											aProtocolRequestCarModelEO.getValidUntil(),
											protocolCarModelEO != null ? protocolCarModelEO.getValidUntil() : null,
											aProtocolRequestEO.getValidUntil())));
				})
				.filter(Objects::nonNull)
				.collect(Collectors.toList());

		return carModelList;
	}

	@Override
	public void validateProtocolRequestCarModelInProtocol(BCcDataId aProtocolRequestCarModelId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				LockMode.NONE);

		if (!BCnProtocolRequestCarModelState.PENDING.equals(protocolRequestCarModelEO.getState())
				&& !BCnProtocolRequestCarModelState.ACCEPTED.equals(protocolRequestCarModelEO.getState())) {
			return;
		}

		BCcProtocolRequestEO protocolRequestEO = protocolRequestCarModelEO.getProtocolRequest();
		BCcProtocolEO protocolEO = protocolRequestEO.getProtocol();

		boolean isProtocolCarModelOverlappingSupported = resolveIsProtocolCarModelOverlappingSupported(protocolRequestEO, false);
		if (isProtocolCarModelOverlappingSupported) {
			return;
		}

		BCcCarModelEO carModelEO = resolveRelevantCarModel(protocolRequestCarModelEO);

		List<BCcProtocolCarModelEO> protocolCarModelList = protocolDAO.getProtocolCarModelList(
				protocolEO.getProtocolId(),
				null,
				protocolRequestCarModelEO.getValidUntil(),
				protocolRequestCarModelEO.getValidSince(),
				null,
				null,
				null,
				null,
				null,
				false);

		Map<BCcProtocolCarModelEO, BCcCarModelEO> replacedCarModelMap = new HashMap<>();
		protocolRequestEO.getProtocolRequestCarModelCollection().stream()
				.filter(e -> BCnProtocolRequestCarModelState.PENDING.equals(e.getState())
						|| BCnProtocolRequestCarModelState.ACCEPTED.equals(e.getState()))
				.forEach(e -> {
					BCcProtocolCarModelEO protocolCarModelEO = e.getProtocolCarModel();
					if (e.getValidSince() != null && e.getValidSince().after(protocolRequestEO.getValidUntil())
							|| (e.getValidUntil() != null && e.getValidUntil().before(protocolRequestEO.getValidSince()))) {
						protocolCarModelList.remove(protocolCarModelEO);
					}
					else if (BCnProtocolRequestTransformType.REPLACE_CAR_MODEL.equals(e.getTransformType())) {
						BCcCarModelEO replacedCarModelEO = resolveRelevantCarModel(e);
						replacedCarModelMap.put(protocolCarModelEO, replacedCarModelEO);
					}

				});

		for (BCcProtocolCarModelEO protocolCarModelEO : protocolCarModelList) {
			if (BCnProtocolRequestTransformType.REPLACE_CAR_MODEL.equals(protocolRequestCarModelEO.getTransformType())
					&& BCsObjectUtils.objectsEqual(protocolCarModelEO, protocolRequestCarModelEO.getProtocolCarModel())) {
				continue;
			}

			BCcCarModelEO otherCarModelEO = replacedCarModelMap.get(protocolCarModelEO);
			if (otherCarModelEO == null) {
				otherCarModelEO = protocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel();
			}

			if (!BCsCommonDaoUtils.resolveIsSameCarModel(carModelEO, otherCarModelEO)) {
				List<Pair<BCiCarModelEO, Range<Date>>> carModelList = new ArrayList<>();

				carModelList.add(Pair.of(
						otherCarModelEO,
						Range.of(protocolCarModelEO.getValidSince(), protocolCarModelEO.getValidUntil())));
				carModelList.add(Pair.of(
						carModelEO,
						Range.of(protocolRequestCarModelEO.getValidSince(), protocolRequestCarModelEO.getValidUntil())));

				validateCarModelsAndThrowException(
						BCrgPSAFSBundle.PROTOCOL_CORE_INVALIDREQUESTMODELINPROTOCOL,
						protocolRequestEO.getValidSince(),
						protocolRequestEO.getValidUntil(),
						carModelList);
			}
		}

	}

	@Override
	public BCcDataId resolveRelevantProtocolBaseConditionCarModel(BCcDataId aProtocolRequestCarModelId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				LockMode.NONE);

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = resolveRelevantProtocolBaseConditionCarModel(
				protocolRequestCarModelEO);

		return protocolBaseConditionCarModelEO == null ? null : protocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId();
	}

	private BCcProtocolBaseConditionCarModelEO resolveRelevantProtocolBaseConditionCarModel(
			BCcProtocolRequestCarModelEO
					aProtocolRequestCarModelEO) {

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = aProtocolRequestCarModelEO.getProtocolBaseConditionCarModel();
		if (protocolBaseConditionCarModelEO != null) {
			return protocolBaseConditionCarModelEO;
		}
		else {
			BCcProtocolCarModelEO protocolCarModelEO = aProtocolRequestCarModelEO.getProtocolCarModel();
			if (protocolCarModelEO != null) {
				return protocolCarModelEO.getProtocolBaseConditionCarModel();
			}
			else {
				return null;
			}
		}
	}

	private BCcProtocolBaseConditionCarModelEO resolveRelevantProtocolBaseConditionCarModel(
			BCcProtocolRequestCarModelData
					aProtocolRequestCarModelData) {

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = aProtocolRequestCarModelData.getProtocolBaseConditionCarModel();
		if (protocolBaseConditionCarModelEO != null) {
			return protocolBaseConditionCarModelEO;
		}
		else {
			BCcProtocolCarModelEO protocolCarModelEO = aProtocolRequestCarModelData.getProtocolCarModel();
			if (protocolCarModelEO != null) {
				return protocolCarModelEO.getProtocolBaseConditionCarModel();
			}
			else {
				return null;
			}
		}
	}

	private BCcCarModelEO resolveRelevantCarModel(BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO) {

		BCcCarModelEO relevantCarModelEO = resolveRelevantCarModel(
				aProtocolRequestCarModelEO.getProtocolCarModel(),
				aProtocolRequestCarModelEO.getProtocolBaseConditionCarModel(),
				aProtocolRequestCarModelEO.getCarModel());

		return relevantCarModelEO;
	}

	private BCcCarModelEO resolveRelevantCarModel(BCcProtocolRequestCarModelData aProtocolRequestCarModelData) {

		BCcCarModelEO relevantCarModelEO = resolveRelevantCarModel(
				aProtocolRequestCarModelData.getProtocolCarModel(),
				aProtocolRequestCarModelData.getProtocolBaseConditionCarModel(),
				aProtocolRequestCarModelData.getCarModel());

		return relevantCarModelEO;
	}

	private BCcCarModelEO resolveRelevantCarModel(
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
			BCcCarModelEO aCarModelEO) {
		return protocolRequestHelper.resolveRelevantCarModel(aProtocolCarModelEO, aProtocolBaseConditionCarModelEO, aCarModelEO);
	}

	@Override
	public BCiProtocolRequestCarModelValidationResult validateProtocolRequestCarModel(BCcDataId aProtocolRequestCarModelId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				LockMode.NONE);
		BCcProtocolRequestEO protocolRequestEO = protocolRequestCarModelEO.getProtocolRequest();

		List<BCiProtocolBaseCarModelPeriod> protocolBaseCarModelPeriodList = getProtocolBaseCarModelPeriodList(
				protocolRequestCarModelEO,
				protocolRequestEO.getValidSince());
		List<BCcDataId> overlappingProtocolCarModelList = getOverlappingProtocolCarModelList(
				protocolRequestCarModelEO,
				protocolRequestCarModelEO.getProtocolCarModel(),
				protocolRequestEO.getValidSince(),
				true);

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = resolveRelevantProtocolBaseConditionCarModel(
				protocolRequestCarModelEO);
		if (protocolBaseConditionCarModelEO == null) {
			return new BCcProtocolRequestCarModelValidationResult(
					true,
					false,
					null,
					null,
					protocolBaseCarModelPeriodList,
					overlappingProtocolCarModelList);
		}

		BCnCarModelType carModelType = protocolBaseConditionCarModelEO.getCarModel().getCarModelType();
		boolean isCustomCarModel = BCnCarModelType.CUSTOM.equals(carModelType);
		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolRequestEO.getProtocolBaseCondition();

		if (BCsObjectUtils.objectsEqual(protocolBaseConditionCarModelEO.getProtocolBaseCondition(), protocolBaseConditionEO)) {
			return new BCcProtocolRequestCarModelValidationResult(
					true,
					isCustomCarModel,
					protocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId(),
					protocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId(),
					protocolBaseCarModelPeriodList,
					overlappingProtocolCarModelList);
		}

		BCcProtocolBaseConditionCarModelEO calculatedProtocolBaseConditionCarModelEO = findProtocolBaseConditionCarModel(
				protocolBaseConditionEO,
				protocolBaseConditionCarModelEO,
				protocolRequestEO.getProtocol().getProtocolId());

		return new BCcProtocolRequestCarModelValidationResult(
				false,
				isCustomCarModel,
				protocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId(),
				calculatedProtocolBaseConditionCarModelEO == null
						? null
						: calculatedProtocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId(),
				protocolBaseCarModelPeriodList,
				overlappingProtocolCarModelList);
	}

	private List<BCcDataId> getOverlappingProtocolCarModelList(
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			BCcProtocolCarModelEO aExcludedProtocolCarModelEO,
			Date aValidSince,
			boolean aOnlyStartingInFuture) {

		BCcCarModelEO carModelEO = resolveRelevantCarModel(aProtocolRequestCarModelEO);
		BCcProtocolRequestEO protocolRequestEO = aProtocolRequestCarModelEO.getProtocolRequest();
		BCcProtocolEO protocolEO = protocolRequestEO.getProtocol();
		Collection<BCcProtocolCarModelEO> protocolCarModelCollection = protocolEO.getProtocolCarModelCollection();

		List<BCcDataId> protocolCarModelPeriodList = protocolCarModelCollection.stream()
				.filter(e -> !e.isDeleted())
				.filter(e -> !BCsObjectUtils.objectsEqual(e, aExcludedProtocolCarModelEO))
				.filter(e -> aValidSince.compareTo(e.getValidUntil()) <= 0)
				.filter(e -> !aOnlyStartingInFuture || aValidSince.compareTo(e.getValidSince()) < 0)
				.filter(e -> BCsCommonDaoUtils.resolveIsSameCarModel(carModelEO, e.getProtocolBaseConditionCarModel().getCarModel()))
				.sorted(Comparator.comparing(BCcProtocolCarModelEO::getValidSince))
				.map(BCcProtocolCarModelEO::getProtocolCarModelId)
				.collect(Collectors.toList());

		return protocolCarModelPeriodList;
	}

	private List<BCiProtocolBaseCarModelPeriod> getProtocolBaseCarModelPeriodList(
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			Date aValidSince) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcCarModelEO carModelEO = resolveRelevantCarModel(aProtocolRequestCarModelEO);

		BCcProtocolRequestEO protocolRequestEO = aProtocolRequestCarModelEO.getProtocolRequest();
		BCcProtocolEO protocolEO = protocolRequestEO.getProtocol();
		BCcProtocolTypeEO protocolTypeEO = protocolRequestEO.getProtocolBaseCondition().getProtocolType();

		List<BCcProtocolBaseConditionEO> protocolBaseConditionList = protocolDAO.getProtocolBaseConditionList(
				null,
				protocolTypeEO.getProtocolTypeId(),
				null,
				null,
				null,
				BCcDateRange.of(aValidSince, null),
				null,
				null,
				null,
				null,
				null,
				null,
				BCnProtocolBaseConditionState.getReleasedStateSet(),
				null);

		List<BCiProtocolBaseCarModelPeriod> existingPeriodList = protocolBaseConditionList.stream()
				.map(e -> {
					BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = findProtocolBaseConditionCarModel(
							e,
							carModelEO,
							protocolEO.getProtocolId());
					BCcDataId protocolBaseConditionCarModelId =
							protocolBaseConditionCarModelEO != null ? protocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId() : null;

					return new BCcProtocolBaseCarModelPeriod(
							!e.getValidSince().after(protocolRequestEO.getValidUntil()) && protocolBaseConditionCarModelId != null,
							e.getValidSince().before(aValidSince) ? aValidSince : e.getValidSince(),
							e.getValidUntil(),
							e.getProtocolBaseConditionId(),
							protocolBaseConditionCarModelId);
				})
				.sorted(Comparator.comparing(BCcProtocolBaseCarModelPeriod::getValidSince))
				.collect(Collectors.toList());

		Date nextValidSince = aValidSince;
		List<BCiProtocolBaseCarModelPeriod> fullPeriodList = new ArrayList<>();
		for (BCiProtocolBaseCarModelPeriod protocolBaseCarModelPeriod : existingPeriodList) {
			if (nextValidSince.before(protocolBaseCarModelPeriod.getValidSince())) {
				fullPeriodList.add(new BCcProtocolBaseCarModelPeriod(
						false,
						nextValidSince,
						BCsCommonUtils.normalizeValidUntil(protocolBaseCarModelPeriod.getValidSince(), -1),
						null,
						null));
			}
			fullPeriodList.add(protocolBaseCarModelPeriod);

			nextValidSince = BCsCommonUtils.normalizeValidSince(protocolBaseCarModelPeriod.getValidUntil(), 1);
		}

		Date maxValidUntil = BCsCommonUtils.normalizeValidUntil(nextValidSince);
		if (maxValidUntil.compareTo(protocolRequestEO.getEffectiveProtocolValidUntil()) < 0) {
			fullPeriodList.add(new BCcProtocolBaseCarModelPeriod(
					false,
					nextValidSince,
					protocolRequestEO.getEffectiveProtocolValidUntil(),
					null,
					null));
		}

		return fullPeriodList;
	}

	@Override
	public boolean validateProtocolRequestCarModelDiscount(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId,
			BigDecimal aDiscount, List<String> aMessageList) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				LockMode.NONE);
		BCcProtocolRequestEO protocolRequestEO = protocolRequestCarModelEO.getProtocolRequest();
		BCcProtocolEO protocolEO = protocolRequestEO.getProtocol();

		BCcCarModelEO carModelEO = resolveRelevantCarModel(protocolRequestCarModelEO);

		boolean isValid = validateCarModelDiscount(aSessionUser, protocolEO, carModelEO, aDiscount, aMessageList);
		return isValid;
	}

	@Override
	public void invalidateCurrentProtocolProfitabilityStudy(
			BCiSessionUser aSessionUser,
			BCiDataModificationContext aModificationContext,
			BCcDataId aProtocolId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);
		invalidateCurrentProtocolProfitabilityStudy(aSessionUser, aModificationContext, protocolEO, true, null);

	}

	private void invalidateCurrentProtocolProfitabilityStudy(
			BCiSessionUser aSessionUser,
			BCiDataModificationContext aModificationContext,
			BCcProtocolEO aProtocolEO,
			boolean aInvalidateProfitabilityStudyCarModels,
			Date aMaxValidUntil) {

		BCcProfitabilityStudyEO profitabilityStudyEO = aProtocolEO.getCurrentProfitabilityStudy();

		if (profitabilityStudyEO == null) {
			return;
		}

		aProtocolEO.setCurrentProfitabilityStudy(null);
		profitabilityStudyEO.setHistoricalProtocolProfitabilityStudy(true);

		if (aInvalidateProfitabilityStudyCarModels) {
			aProtocolEO.getProtocolCarModelCollection().stream()
					.filter(e -> e.getProfitabilityStudyCarModel() != null)
					.filter(e -> BCsObjectUtils.objectsEqual(e.getProfitabilityStudyCarModel().getProfitabilityStudy(), profitabilityStudyEO))
					.forEach(e -> e.setProfitabilityStudyCarModel(null));
		}

		if (BCnProfitabilityStudyState.VALIDATED.equals(profitabilityStudyEO.getState()) && aMaxValidUntil != null
				&& aMaxValidUntil.before(profitabilityStudyEO.getValidUntil())) {
			profitabilityStudyEO.setValidUntil(BCsCommonUtils.normalizeValidUntil(aMaxValidUntil));
		}

		invalidateProfitabilityStudy(aSessionUser, aModificationContext, profitabilityStudyEO);
	}

	@Override
	public void invalidateCurrentProtocolFinancialApproval(
			BCiDataModificationContext aModificationContext,
			BCcDataId aProtocolId,
			BCnFinancialApprovalCancellationReason aPreferredFinancialApprovalCancellationReason) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);
		BCcFinancialApprovalEO currentFinancialApprovalEO = protocolEO.getCurrentFinancialApproval();

		if (currentFinancialApprovalEO != null) {
			invalidateFinancialApproval(aModificationContext, currentFinancialApprovalEO, aPreferredFinancialApprovalCancellationReason);
		}
	}

	@Override
	public boolean invalidateAllProtocolRelatedFinancialApprovals(BCiDataModificationContext aModificationContext, BCcDataId aProtocolId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		List<BCnFinancialApprovalState> financialApprovalStateCollection = Arrays.stream(BCnFinancialApprovalState.values())
				.filter(BCnFinancialApprovalState::isOpen)
				.collect(Collectors.toList());

		List<BCcFinancialApprovalEO> financialApprovalList = financeDAO.getFinancialApprovalList(
				null,
				null,
				aProtocolId,
				null,
				financialApprovalStateCollection,
				null,
				null,
				null,
				null);

		boolean isAnyFinancialApprovalInvalidated = !financialApprovalList.isEmpty();
		for (BCcFinancialApprovalEO financialApprovalEO : financialApprovalList) {
			invalidateFinancialApproval(aModificationContext, financialApprovalEO, null);
		}

		return isAnyFinancialApprovalInvalidated;
	}

	@Override
	public void invalidateCurrentProtocolRequestProfitabilityStudy(
			BCiSessionUser aSessionUser,
			BCiDataModificationContext aModificationContext,
			BCcDataId aProtocolRequestId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);
		BCcProfitabilityStudyEO profitabilityStudyEO = protocolRequestEO.getCurrentProfitabilityStudy();
		if (profitabilityStudyEO == null) {
			return;
		}

		protocolRequestEO.setCurrentProfitabilityStudy(null);
		invalidateProfitabilityStudy(aSessionUser, aModificationContext, profitabilityStudyEO);
	}

	@Override
	public void invalidateCurrentProtocolRequestFinancialApproval(
			BCiDataModificationContext aModificationContext,
			BCcDataId aProtocolRequestId,
			BCnFinancialApprovalCancellationReason aPreferredFinancialApprovalCancellationReason) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

		BCcFinancialApprovalEO currentFinancialApprovalEO = protocolRequestEO.getCurrentFinancialApproval();
		if (currentFinancialApprovalEO != null) {
			invalidateFinancialApproval(aModificationContext, currentFinancialApprovalEO, aPreferredFinancialApprovalCancellationReason);
		}
	}

	private void invalidateProfitabilityStudy(
			BCiSessionUser aSessionUser,
			BCiDataModificationContext aModificationContext,
			BCcProfitabilityStudyEO aProfitabilityStudyEO) {
		if (BCnProfitabilityStudyState.CREATED.equals(aProfitabilityStudyEO.getState())
				|| BCnProfitabilityStudyState.IN_PROCESS.equals(aProfitabilityStudyEO.getState())) {

			providerManager.getContribProvider().deleteExternalProfitabilityStudy(
					aSessionUser,
					aProfitabilityStudyEO.getProfitabilityStudyId());

			BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
			protocolDAO.deleteProfitabilityStudy(aProfitabilityStudyEO);
		}
		else if (!aProfitabilityStudyEO.getFinancialApprovalCollection().isEmpty()) {
			aProfitabilityStudyEO.getFinancialApprovalCollection().forEach(e -> invalidateFinancialApproval(aModificationContext, e, null));
		}
	}

	private void invalidateFinancialApproval(
			BCiDataModificationContext aModificationContext,
			BCcFinancialApprovalEO aFinancialApprovalEO,
			BCnFinancialApprovalCancellationReason aFinancialApprovalCancellationReason) {

		BCcProtocolEO protocolEO = aFinancialApprovalEO.getProtocol();
		BCcProtocolRequestEO protocolRequestEO = aFinancialApprovalEO.getProtocolRequest();

		boolean isCurrentFinancialApprovalResetDelayed;
		if (aFinancialApprovalEO.getFinancialApprovalState().isOpen()) {

			BCcUserEO modificationUserEO = resolveModificationUser(aModificationContext);

			BCnFinancialApprovalCancellationReason financialApprovalCancellationReason = aFinancialApprovalCancellationReason != null
					? aFinancialApprovalCancellationReason
					: (protocolRequestEO == null
							? BCnFinancialApprovalCancellationReason.PROTOCOL_CHANGES
							: BCnFinancialApprovalCancellationReason.PROTOCOL_REQUEST_CHANGES);

			aFinancialApprovalEO.setFinancialApprovalState(BCnFinancialApprovalState.CANCELED);
			aFinancialApprovalEO.setCancellationReason(financialApprovalCancellationReason);
			aFinancialApprovalEO.setChangedBy(modificationUserEO);
			aFinancialApprovalEO.setChangedAt(aModificationContext.getModificationDate());

			financialApprovalHelper.insertFinancialApprovalStateHistory(aModificationContext, aFinancialApprovalEO);

			externalSystemNotifier.notifyExternalSystem(
					BCnExternalSystemNotificationType.FINANCIAL_APPROVAL_UPDATE,
					aFinancialApprovalEO.getFinancialApprovalId());
			financialApprovalNotificationService.notifyFinancialApprovalCancellation(aFinancialApprovalEO.getFinancialApprovalId());

			isCurrentFinancialApprovalResetDelayed = true;
		}
		else {
			/* We have to reset the current financial approval immediately before the state update */
			resetCurrentFinancialApproval(aFinancialApprovalEO);
			isCurrentFinancialApprovalResetDelayed = false;
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		if (protocolRequestEO != null) {
			protocolRequestHelper.updateProtocolRequestState(aModificationContext, protocolRequestEO, currentDate);
		}
		else if (protocolEO != null) {
			protocolHelper.updateProtocolState(aModificationContext, protocolEO, currentDate);
		}

		/* In case the financial approval was cancelled within this method, the reset can only be done after the generation of the history records in order to keep relations to the financial approval */
		if (isCurrentFinancialApprovalResetDelayed) {
			resetCurrentFinancialApproval(aFinancialApprovalEO);
		}
	}

	private void resetCurrentFinancialApproval(BCcFinancialApprovalEO aFinancialApprovalEO) {

		BCcProtocolEO protocolEO = aFinancialApprovalEO.getProtocol();
		BCcProtocolRequestEO protocolRequestEO = aFinancialApprovalEO.getProtocolRequest();

		if (protocolEO != null) {
			BCcFinancialApprovalEO currentFinancialApprovalEO = protocolEO.getCurrentFinancialApproval();
			if (currentFinancialApprovalEO != null && BCsObjectUtils.objectsEqual(currentFinancialApprovalEO, aFinancialApprovalEO)) {
				protocolEO.setCurrentFinancialApproval(null);
			}
		}

		if (protocolRequestEO != null && protocolRequestEO.getProtocolRequestState().isOpen()) {
			BCcFinancialApprovalEO currentFinancialApprovalEO = protocolRequestEO.getCurrentFinancialApproval();
			if (currentFinancialApprovalEO != null && BCsObjectUtils.objectsEqual(currentFinancialApprovalEO, aFinancialApprovalEO)) {
				protocolRequestEO.setCurrentFinancialApproval(null);
			}
		}
	}

	@Override
	public void validateProtocolProfitabilityStudyCreation(
			BCnProfitabilityStudyType aProfitabilityStudyType,
			BCcDataId aProtocolId,
			List<String> aWarningList) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);
		profitabilityStudyHelper.validateProfitabilityStudyCreationData(
				aProfitabilityStudyType,
				protocolEO,
				protocolEO.getProtocolCarModelCollection(),
				aProtocolCarModelEO -> !aProtocolCarModelEO.isDeleted(),
				BCcProtocolCarModelEO::getDiscount,
				BCcProtocolCarModelEO::getCarCount,
				aProtocolCarModelEO -> aProtocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel(),
				BCcProtocolCarModelEO::getProtocolCarModelVersionCollection, aWarningList);
	}

	@Override
	public void validateProtocolRequestProfitabilityStudyCreation(
			BCnProfitabilityStudyType aProfitabilityStudyType,
			BCcDataId aProtocolRequestId,
			List<String> aWarningList) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

		profitabilityStudyHelper.validateProfitabilityStudyCreationData(
				aProfitabilityStudyType,
				protocolRequestEO.getProtocol(),
				protocolRequestEO.getProtocolRequestCarModelCollection(),
				aProtocolRequestCarModelEO -> true,
				aProtocolRequestCarModelEO -> protocolRequestHelper.resolveProtocolRequestCarModelEffectiveData(aProtocolRequestCarModelEO).getDiscount(),
				aProtocolRequestCarModelEO -> protocolRequestHelper.resolveProtocolRequestCarModelEffectiveData(aProtocolRequestCarModelEO).getCarCount(),
				this::resolveRelevantCarModel,
				BCcProtocolRequestCarModelEO::getProtocolRequestCarModelVersionCollection,
				aWarningList);

	}

	@Override
	public BCiProtocolBusinessRuleValidatorResult validateProtocolBusinessRules(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			Collection<BCnProtocolBusinessRuleType> aSkippedValidationCollection) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);
		BCiProtocolBusinessRuleValidatorResult protocolBusinessRuleValidatorResult = protocolBusinessRuleValidator.validateProtocol(
				aSessionUser,
				protocolEO,
				aSkippedValidationCollection);

		return protocolBusinessRuleValidatorResult;
	}

	@Override
	public BCiProtocolBusinessRuleValidatorResult validateProtocolRequestBusinessRules(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId,
			Collection<BCnProtocolBusinessRuleType> aSkippedValidationCollection) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);
		if (BCnProtocolRequestType.REQUEST_FOR_CANCELLATION.equals(protocolRequestEO.getProtocolRequestType())) {
			return null;
		}

		BCiProtocolBusinessRuleValidatorResult protocolBusinessRuleValidatorResult = protocolBusinessRuleValidator.validateProtocolRequest(
				aSessionUser,
				protocolRequestEO,
				aSkippedValidationCollection);

		return protocolBusinessRuleValidatorResult;
	}

	@Override
	public void updateProtocolSolicitationAnalysisData(BCcDataId aScoringGroupId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcScoringGroupEO scoringGroupEO = protocolDAO.getScoringGroup(aScoringGroupId, LockMode.NONE);

		if (!scoringGroupEO.isAutomaticScoringAllowed()) {
			throw new IllegalArgumentException("Invalid scoring group [" + aScoringGroupId + "]!");
		}

		BCcMarketEO marketEO = scoringGroupEO.getMarket();
		BCcProtocolSolicitationAnalysisKpiEO shortTermKpiEO = findOrCreateProtocolSolicitationAnalysisKpi(
				scoringGroupEO,
				marketEO.getShortTermSolicitationAnalysisInDays());
		BCcProtocolSolicitationAnalysisKpiEO longTermKpiEO = findOrCreateProtocolSolicitationAnalysisKpi(
				scoringGroupEO,
				marketEO.getLongTermSolicitationAnalysisInDays());

		List<BCcProtocolSolicitationAnalysisKpiEO> outdatedKpiList = scoringGroupEO.getProtocolSolicitationAnalysisKpiCollection().stream().filter(
						e -> !BCsObjectUtils.objectsEqual(e, shortTermKpiEO) && !BCsObjectUtils.objectsEqual(e, longTermKpiEO))
				.collect(Collectors.toList());
		outdatedKpiList.forEach(protocolDAO::deleteProtocolSolicitationAnalysisKpi);

		List<BCcProtocolSolicitationAnalysisKpiEO> kpiList = Stream.of(shortTermKpiEO, longTermKpiEO).filter(Objects::nonNull)
				.collect(Collectors.toList());
		if (kpiList.isEmpty()) {
			return;
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		List<BCcScoringGroupProtocolBaseConditionEO> scoringGroupProtocolBaseConditionList = protocolDAO.getScoringGroupProtocolBaseConditionList(
				scoringGroupEO.getScoringGroupId(),
				null,
				BCcDateRange.of(null, currentDate),
				BCcDateRange.of(currentDate, null),
				null);

		scoringGroupProtocolBaseConditionList.forEach(aScoringGroupProtocolBaseConditionEO -> {
			Map<BCiProtocolSolicitationAnalysisKey, BCcProtocolSolicitationAnalysisCarModelEO> protocolSolicitationAnalysisCarModelMap = aScoringGroupProtocolBaseConditionEO.getProtocolSolicitationAnalysisCarModelCollection().stream()
					.collect(Collectors.toMap(e -> protocolSolicitationAnalyser.createProtocolSolicitationAnalysisKey(e), e -> e));

			Stream.of(shortTermKpiEO, longTermKpiEO).filter(Objects::nonNull)
					.forEach(aProtocolSolicitationAnalysisKpiEO -> {
						updateProtocolSolicitationAnalysisKpiData(
								aProtocolSolicitationAnalysisKpiEO,
								aScoringGroupProtocolBaseConditionEO,
								protocolSolicitationAnalysisCarModelMap);
						protocolDAO.flush();
					});

			List<BCcProtocolSolicitationAnalysisCarModelEO> protocolSolicitationAnalysisCarModelList = protocolDAO.getProtocolSolicitationAnalysisCarModelList(
					aScoringGroupProtocolBaseConditionEO.getScoringGroupProtocolBaseConditionId(),
					false);
			protocolSolicitationAnalysisCarModelList.forEach(protocolDAO::deleteProtocolSolicitationAnalysisCarModel);
		});

	}

	private void updateProtocolSolicitationAnalysisKpiData(
			BCcProtocolSolicitationAnalysisKpiEO aProtocolSolicitationAnalysisKpiEO,
			BCcScoringGroupProtocolBaseConditionEO aScoringGroupProtocolBaseConditionEO,
			Map<BCiProtocolSolicitationAnalysisKey, BCcProtocolSolicitationAnalysisCarModelEO> aProtocolSolicitationAnalysisCarModelCache) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcProtocolSolicitationAnalysisDataEO> protocolSolicitationAnalysisDataList = protocolDAO.getProtocolSolicitationAnalysisDataList(
				aProtocolSolicitationAnalysisKpiEO.getProtocolSolicitationAnalysisKpiId(),
				aScoringGroupProtocolBaseConditionEO.getProtocolBaseCondition().getProtocolBaseConditionId());
		Map<BCcDataId, BCcProtocolSolicitationAnalysisDataEO> protocolSolicitationAnalysisDataMap = protocolSolicitationAnalysisDataList.stream()
				.collect(Collectors.toMap(e -> e.getProtocolSolicitationAnalysisCarModel().getProtocolSolicitationAnalysisCarModelId(), e -> e));

		Map<BCiProtocolSolicitationAnalysisKey, ? extends BCiProtocolSolicitationAnalysisValue> analysisDataMap = protocolSolicitationAnalyser.analyseProtocolSolicitations(
				aProtocolSolicitationAnalysisKpiEO,
				aScoringGroupProtocolBaseConditionEO);

		analysisDataMap.forEach((key, protocolSolicitationAnalysisValue) -> {
			BCcProtocolSolicitationAnalysisCarModelEO protocolSolicitationAnalysisCarModelEO = aProtocolSolicitationAnalysisCarModelCache.get(key);
			BCcProtocolSolicitationAnalysisDataEO protocolSolicitationAnalysisDataEO = null;
			if (protocolSolicitationAnalysisCarModelEO == null) {

				BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
						key.getProtocolBaseConditionCarModelId(),
						LockMode.NONE);

				BCcSalesAreaEO zoneManagerSalesAreaEO =
						key.getZoneManagerSalesAreaId() != null ? systemDAO.getSalesArea(key.getZoneManagerSalesAreaId(), LockMode.NONE) : null;
				BCcSalesAreaEO dealerSalesAreaEO =
						key.getDealerSalesAreaId() != null ? systemDAO.getSalesArea(key.getDealerSalesAreaId(), LockMode.NONE) : null;
				BCcDealerEO dealerEO = key.getDealerId() != null ? dealerDAO.getDealer(key.getDealerId(), LockMode.NONE) : null;
				BCcDealerPersonEO dealerPersonEO =
						key.getDealerPersonId() != null ? dealerDAO.getDealerPerson(key.getDealerPersonId(), LockMode.NONE) : null;

				protocolSolicitationAnalysisCarModelEO = new BCcProtocolSolicitationAnalysisCarModelEO();
				protocolSolicitationAnalysisCarModelEO.setProtocolBaseConditionCarModel(protocolBaseConditionCarModelEO);
				protocolSolicitationAnalysisCarModelEO.setScoringGroupProtocolBaseCondition(aScoringGroupProtocolBaseConditionEO);
				protocolSolicitationAnalysisCarModelEO.setZoneManagerSalesArea(zoneManagerSalesAreaEO);
				protocolSolicitationAnalysisCarModelEO.setDealerSalesArea(dealerSalesAreaEO);
				protocolSolicitationAnalysisCarModelEO.setDealer(dealerEO);
				protocolSolicitationAnalysisCarModelEO.setDealerPerson(dealerPersonEO);

				protocolDAO.insertProtocolSolicitationAnalysisCarModel(protocolSolicitationAnalysisCarModelEO);
				aProtocolSolicitationAnalysisCarModelCache.put(key, protocolSolicitationAnalysisCarModelEO);
			}
			else {
				protocolSolicitationAnalysisDataEO = protocolSolicitationAnalysisDataMap.remove(protocolSolicitationAnalysisCarModelEO.getProtocolSolicitationAnalysisCarModelId());
			}

			if (protocolSolicitationAnalysisDataEO == null) {
				protocolSolicitationAnalysisDataEO = new BCcProtocolSolicitationAnalysisDataEO();
				protocolSolicitationAnalysisDataEO.setProtocolSolicitationAnalysisCarModel(protocolSolicitationAnalysisCarModelEO);
				protocolSolicitationAnalysisDataEO.setProtocolSolicitationAnalysisKpi(aProtocolSolicitationAnalysisKpiEO);
			}

			protocolSolicitationAnalysisDataEO.setProtocolSolicitationCount(protocolSolicitationAnalysisValue.getProtocolSolicitationCount());
			protocolSolicitationAnalysisDataEO.setManualProtocolSolicitationCount(protocolSolicitationAnalysisValue.getManualProtocolSolicitationCount());
			protocolSolicitationAnalysisDataEO.setAverageApprovedDiscount(protocolSolicitationAnalysisValue.getAverageApprovedDiscount());
			protocolSolicitationAnalysisDataEO.setAverageRequestedDiscount(protocolSolicitationAnalysisValue.getAverageRequestedDiscount());

			if (protocolSolicitationAnalysisDataEO.getProtocolSolicitationAnalysisDataId() == null) {
				protocolDAO.insertProtocolSolicitationAnalysisData(protocolSolicitationAnalysisDataEO);
			}
		});

		protocolSolicitationAnalysisDataMap.values().forEach(protocolDAO::deleteProtocolSolicitationAnalysisData);

	}

	private BCcProtocolSolicitationAnalysisKpiEO findOrCreateProtocolSolicitationAnalysisKpi(
			BCcScoringGroupEO aScoringGroupEO,
			Integer aAnalysisPeriodInDays) {

		if (aAnalysisPeriodInDays == null) {
			return null;
		}
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		if (aScoringGroupEO.getValidSince().compareTo(currentDate) > 0) {
			return null;
		}
		if (aScoringGroupEO.getValidUntil().compareTo(currentDate) < 0) {
			Calendar calendar = BCsCalendarUtils.getCalendarInstance(
					BCsLocaleContextHolder.getTimeZone(),
					BCsLocaleContextHolder.getLocale());
			calendar.add(Calendar.DATE, -aAnalysisPeriodInDays);
			Date starDate = calendar.getTime();
			if (aScoringGroupEO.getValidUntil().compareTo(starDate) < 0) {
				return null;
			}
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolSolicitationAnalysisKpiEO protocolSolicitationAnalysisKpiEO = aScoringGroupEO.getProtocolSolicitationAnalysisKpiCollection().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(e.getAnalysisPeriodInDays(), aAnalysisPeriodInDays))
				.findFirst()
				.orElseGet(() -> {
					BCcProtocolSolicitationAnalysisKpiEO locProtocolSolicitationAnalysisKpiEO = new BCcProtocolSolicitationAnalysisKpiEO();
					locProtocolSolicitationAnalysisKpiEO.setScoringGroup(aScoringGroupEO);
					locProtocolSolicitationAnalysisKpiEO.setAnalysisPeriodInDays(aAnalysisPeriodInDays);

					return protocolDAO.insertProtocolSolicitationAnalysisKpi(locProtocolSolicitationAnalysisKpiEO);
				});

		return protocolSolicitationAnalysisKpiEO;
	}

	private static final class BCcProtocolAccountingDefinitionDataId implements BCiProtocolAccountingDefinitionDataId {

		private final BCcDataId protocolAccountingDefinitionId;
		private final BCcDataId subSubChannelId;
		private final BCcDataId promoCodeId;

		private BCcProtocolAccountingDefinitionDataId(
				BCcDataId aProtocolAccountingDefinitionId,
				BCcDataId aPromoCodeId,
				BCcDataId aSubSubChannelId) {
			protocolAccountingDefinitionId = aProtocolAccountingDefinitionId;
			subSubChannelId = aSubSubChannelId;
			promoCodeId = aPromoCodeId;
		}

		@Override
		public boolean isCompositeId() {
			return protocolAccountingDefinitionId == null;
		}

		@Override
		public BCcDataId getProtocolAccountingDefinitionId() {
			return protocolAccountingDefinitionId;
		}

		@Override
		public BCcDataId getSubSubChannelId() {
			return subSubChannelId;
		}

		@Override
		public BCcDataId getPromoCodeId() {
			return promoCodeId;
		}

	}

	private static final class BCcProtocolAuthorizationRestrictionDataId implements BCiProtocolAuthorizationRestrictionDataId {

		private final BCcDataId protocolAuthorizationRestrictionId;
		private final BCcDataId protocolAuthorizationCarModelId;
		private final BCcDataId promoCodeId;
		private final BCnProtocolAuthorizationRestrictionValueType restrictionValueType;

		private BCcProtocolAuthorizationRestrictionDataId(
				BCcDataId aProtocolAuthorizationRestrictionId,
				BCcDataId aProtocolAuthorizationCarModelId,
				BCcDataId aPromoCodeId,
				BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType) {
			protocolAuthorizationRestrictionId = aProtocolAuthorizationRestrictionId;
			protocolAuthorizationCarModelId = aProtocolAuthorizationCarModelId;
			promoCodeId = aPromoCodeId;
			restrictionValueType = aRestrictionValueType;
		}

		@Override
		public boolean isCompositeId() {
			return protocolAuthorizationRestrictionId == null;
		}

		@Override
		public BCcDataId getProtocolAuthorizationRestrictionId() {
			return protocolAuthorizationRestrictionId;
		}

		@Override
		public BCcDataId getProtocolAuthorizationCarModelId() {
			return protocolAuthorizationCarModelId;
		}

		@Override
		public BCcDataId getPromoCodeId() {
			return promoCodeId;
		}

		@Override
		public BCnProtocolAuthorizationRestrictionValueType getRestrictionValueType() {
			return restrictionValueType;
		}
	}

	private static final class BCcProtocolCarModelDataId implements BCiProtocolCarModelDataId {

		private final BCcDataId protocolCarModelId;
		private final BCcDataId protocolCarModelTransactionId;

		private BCcProtocolCarModelDataId(
				BCcDataId aProtocolCarModelId,
				BCcDataId aProtocolCarModelTransactionId) {
			protocolCarModelId = aProtocolCarModelId;
			protocolCarModelTransactionId = aProtocolCarModelTransactionId;
		}

		@Override
		public boolean isCompositeId() {
			return protocolCarModelId == null;
		}

		@Override
		public BCcDataId getProtocolCarModelId() {
			return protocolCarModelId;
		}

		@Override
		public BCcDataId getProtocolCarModelTransactionId() {
			return protocolCarModelTransactionId;
		}
	}

	private static final class BCcProtocolBaseConditionCarModelDataId implements BCiProtocolBaseConditionCarModelDataId {

		private final BCcDataId protocolBaseConditionCarModelId;
		private final BCcDataId protocolBaseConditionCarModelTransactionId;

		private BCcProtocolBaseConditionCarModelDataId(
				BCcDataId aProtocolBaseConditionCarModelId,
				BCcDataId aProtocolBaseConditionCarModelTransactionId) {
			protocolBaseConditionCarModelId = aProtocolBaseConditionCarModelId;
			protocolBaseConditionCarModelTransactionId = aProtocolBaseConditionCarModelTransactionId;
		}

		@Override
		public boolean isCompositeId() {
			return protocolBaseConditionCarModelId == null;
		}

		@Override
		public BCcDataId getProtocolBaseConditionCarModelId() {
			return protocolBaseConditionCarModelId;
		}

		@Override
		public BCcDataId getProtocolBaseConditionCarModelTransactionId() {
			return protocolBaseConditionCarModelTransactionId;
		}
	}

	private static final class BCcProtocolPeriod implements BCiProtocolPeriod {

		private final Date validSince;
		private final Date validUntil;

		private BCcProtocolPeriod(Date aValidSince, Date aValidUntil) {
			validSince = aValidSince;
			validUntil = aValidUntil;
		}

		@Override
		public Date getValidSince() {
			return validSince;
		}

		@Override
		public Date getValidUntil() {
			return validUntil;
		}
	}

	private static final class BCcProtocolRequestAssignmentData implements BCiProtocolRequestAssignmentData {

		private final boolean isValid;
		private final BCcDataId protocolId;
		private final BCcDataId protocolBaseConditionId;

		private BCcProtocolRequestAssignmentData(
				boolean aIsValid,
				BCcDataId aProtocolId,
				BCcDataId aProtocolBaseConditionId) {
			isValid = aIsValid;
			protocolId = aProtocolId;
			protocolBaseConditionId = aProtocolBaseConditionId;
		}

		@Override
		public BCcDataId getProtocolId() {
			return protocolId;
		}

		@Override
		public BCcDataId getProtocolBaseConditionId() {
			return protocolBaseConditionId;
		}

		@Override
		public boolean isValid() {
			return isValid;
		}
	}

	private static final class BCcProtocolRequestCarModelRequestedData implements BCiProtocolRequestCarModelRequestedData {

		private final BCcDataId protocolRequestCarModelId;
		private final BCcDataId protocolBaseConditionCarModelId;
		private Date forcedValidSince;
		private Date validUntil;
		private Integer requestedCarCount;
		private BigDecimal requestedDiscount;
		private BCnDiscountType requestedDiscountType;
		private BigDecimal requestedDealerRestMargin;
		private BigDecimal requestedDealerRestMarginAmount;
		private Collection<? extends BCiProtocolRequestCarModelOptionData> protocolRequestCarModelOptionList;
		private Collection<? extends BCiProtocolRequestCarModelVersionData> protocolRequestCarModelVersionList;

		private BCcProtocolRequestCarModelRequestedData(
				BCcDataId aProtocolRequestCarModelId,
				BCcDataId aProtocolBaseConditionCarModelId,
				Date aForcedValidSince,
				Date aValidUntil,
				Integer aRequestedCarCount,
				BigDecimal aRequestedDiscount,
				BCnDiscountType aRequestedDiscountType,
				BigDecimal aRequestedDealerRestMargin,
				BigDecimal aRequestedDealerRestMarginAmount,
				Collection<? extends BCiProtocolRequestCarModelOptionData> aProtocolRequestCarModelOptionList,
				Collection<? extends BCiProtocolRequestCarModelVersionData> aProtocolRequestCarModelVersionList) {

			protocolRequestCarModelId = aProtocolRequestCarModelId;
			protocolBaseConditionCarModelId = aProtocolBaseConditionCarModelId;
			forcedValidSince = aForcedValidSince;
			validUntil = aValidUntil;
			requestedCarCount = aRequestedCarCount;
			requestedDiscount = aRequestedDiscount;
			requestedDiscountType = aRequestedDiscountType;
			requestedDealerRestMargin = aRequestedDealerRestMargin;
			requestedDealerRestMarginAmount = aRequestedDealerRestMarginAmount;
			protocolRequestCarModelOptionList = aProtocolRequestCarModelOptionList;
			protocolRequestCarModelVersionList = aProtocolRequestCarModelVersionList;
		}

		@Override
		public BCcDataId getProtocolBaseConditionCarModelId() {
			return protocolBaseConditionCarModelId;
		}

		@Override
		public BCcDataId getProtocolRequestCarModelId() {
			return protocolRequestCarModelId;
		}

		@Override
		public Date getForcedValidSince() {
			return forcedValidSince;
		}

		@Override
		public void setForcedValidSince(Date aForcedValidSince) {
			forcedValidSince = aForcedValidSince;
		}

		@Override
		public Date getValidUntil() {
			return validUntil;
		}

		@Override
		public void setValidUntil(Date aValidUntil) {
			validUntil = aValidUntil;
		}

		@Override
		public Integer getRequestedCarCount() {
			return requestedCarCount;
		}

		@Override
		public void setRequestedCarCount(Integer aRequestedCarCount) {
			requestedCarCount = aRequestedCarCount;
		}

		@Override
		public BigDecimal getRequestedDiscount() {
			return requestedDiscount;
		}

		@Override
		public void setRequestedDiscount(BigDecimal aRequestedDiscount) {
			requestedDiscount = aRequestedDiscount;
		}

		@Override
		public BCnDiscountType getRequestedDiscountType() {
			return requestedDiscountType;
		}

		@Override
		public void setRequestedDiscountType(BCnDiscountType aRequestedDiscountType) {
			requestedDiscountType = aRequestedDiscountType;
		}

		@Override
		public BigDecimal getRequestedDealerRestMargin() {
			return requestedDealerRestMargin;
		}

		@Override
		public void setRequestedDealerRestMargin(BigDecimal aRequestedDealerRestMargin) {
			requestedDealerRestMargin = aRequestedDealerRestMargin;
		}

		@Override
		public BigDecimal getRequestedDealerRestMarginAmount() {
			return requestedDealerRestMarginAmount;
		}

		@Override
		public void setRequestedDealerRestMarginAmount(BigDecimal aRequestedDealerRestMarginAmount) {
			requestedDealerRestMarginAmount = aRequestedDealerRestMarginAmount;
		}

		@Override
		public Collection<? extends BCiProtocolRequestCarModelOptionData> getRequestedProtocolRequestCarModelOptionList() {
			return protocolRequestCarModelOptionList;
		}

		@Override
		public void setRequestedProtocolRequestCarModelOptionList(Collection<? extends BCiProtocolRequestCarModelOptionData> aProtocolRequestCarModelOptionList) {
			protocolRequestCarModelOptionList = aProtocolRequestCarModelOptionList;
		}

		@Override
		public Collection<? extends BCiProtocolRequestCarModelVersionData> getRequestedProtocolRequestCarModelVersionList() {
			return protocolRequestCarModelVersionList;
		}

		@Override
		public void setRequestedProtocolRequestCarModelVersionList(Collection<? extends BCiProtocolRequestCarModelVersionData> aProtocolRequestCarModelVersionList) {
			protocolRequestCarModelVersionList = aProtocolRequestCarModelVersionList;
		}
	}

	private static final class BCcProtocolBaseCarModelPeriod implements BCiProtocolBaseCarModelPeriod {

		private final boolean validPeriod;
		private final Date validSince;
		private final Date validUntil;
		private final BCcDataId protocolBaseConditionId;
		private final BCcDataId protocolBaseConditionCarModelId;

		private BCcProtocolBaseCarModelPeriod(
				boolean aValidPeriod,
				Date aValidSince,
				Date aValidUntil,
				BCcDataId aProtocolBaseConditionId,
				BCcDataId aProtocolCarModelId) {
			validPeriod = aValidPeriod;
			validSince = aValidSince;
			validUntil = aValidUntil;
			protocolBaseConditionId = aProtocolBaseConditionId;
			protocolBaseConditionCarModelId = aProtocolCarModelId;
		}

		@Override
		public boolean isValidPeriod() {
			return validPeriod;
		}

		@Override
		public Date getValidSince() {
			return validSince;
		}

		@Override
		public Date getValidUntil() {
			return validUntil;
		}

		@Override
		public BCcDataId getProtocolBaseConditionId() {
			return protocolBaseConditionId;
		}

		@Override
		public BCcDataId getProtocolBaseConditionCarModelId() {
			return protocolBaseConditionCarModelId;
		}
	}

	private static final class BCcProtocolRequestCarModelValidationResult implements BCiProtocolRequestCarModelValidationResult {

		private final boolean valid;
		private final boolean customCarModel;
		private final BCcDataId originalProtocolBaseConditionCarModelId;
		private final BCcDataId recalculatedProtocolBaseConditionCarModelId;
		private final List<BCiProtocolBaseCarModelPeriod> protocolBaseCarModelPeriodList;
		private final List<BCcDataId> overlappingProtocolCarModelIdList;

		private BCcProtocolRequestCarModelValidationResult(
				boolean aValid,
				boolean aCustomCarModel,
				BCcDataId aOriginalProtocolBaseConditionCarModelId,
				BCcDataId aRecalculatedProtocolBaseConditionCarModelId,
				List<BCiProtocolBaseCarModelPeriod> aProtocolBaseCarModelPeriodList,
				List<BCcDataId> aOverlappingProtocolCarModelIdList) {
			valid = aValid;
			customCarModel = aCustomCarModel;
			originalProtocolBaseConditionCarModelId = aOriginalProtocolBaseConditionCarModelId;
			recalculatedProtocolBaseConditionCarModelId = aRecalculatedProtocolBaseConditionCarModelId;
			protocolBaseCarModelPeriodList = aProtocolBaseCarModelPeriodList;
			overlappingProtocolCarModelIdList = aOverlappingProtocolCarModelIdList;
		}

		@Override
		public boolean isValid() {
			return valid;
		}

		@Override
		public boolean isCustomCarModel() {
			return customCarModel;
		}

		@Override
		public BCcDataId getOriginalProtocolBaseConditionCarModelId() {
			return originalProtocolBaseConditionCarModelId;
		}

		@Override
		public BCcDataId getRecalculatedProtocolBaseConditionCarModelId() {
			return recalculatedProtocolBaseConditionCarModelId;
		}

		@Override
		public List<BCiProtocolBaseCarModelPeriod> getProtocolBaseCarModelPeriodList() {
			return protocolBaseCarModelPeriodList;
		}

		@Override
		public List<BCcDataId> getOverlappingProtocolCarModelIdList() {
			return overlappingProtocolCarModelIdList;
		}

	}

	private static final class BCcCarModelIdent implements BCiCarModelIdent {

		private final BCcDataId carModelId;
		private final BCcDataId carModelTransactionId;
		private final BCiCarModelEO carModelEO;

		/**
		 * @param aCarModelId car model id
		 * @param aCarModelTransactionId car model transaction id
		 * @param aCarModelEO car model
		 */
		private BCcCarModelIdent(
				BCcDataId aCarModelId,
				BCcDataId aCarModelTransactionId,
				BCiCarModelEO aCarModelEO) {
			carModelId = aCarModelId;
			carModelTransactionId = aCarModelTransactionId;
			carModelEO = aCarModelEO;
		}

		/**
		 * @return the carModelId
		 */
		public BCcDataId getCarModelId() {
			return carModelId;
		}

		/**
		 * @return the carModelTransactionId
		 */
		public BCcDataId getCarModelTransactionId() {
			return carModelTransactionId;
		}

		/**
		 * @return the carModelEO
		 */
		public BCiCarModelEO getCarModelEO() {
			return carModelEO;
		}
	}

	private static final class BCcProtocolRequestCarModelData {

		private final BCcProtocolCarModelEO protocolCarModel;
		private final BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModel;
		private final BCcCarModelEO carModel;
		private final Integer currentCarCount;
		private final BigDecimal currentDiscount;
		private final BCnDiscountType currentDiscountType;
		private final BigDecimal currentDealerRestMargin;
		private final BigDecimal currentDealerRestMarginAmount;
		private final Date validSince;
		private final Date validUntil;
		private final BCnProtocolRequestTransformType transformType;
		private final boolean isCarModelOptionDataChanged;
		private final boolean isCarModelVersionDataChanged;
		private final Integer originalRequestedCarCount;
		private final BigDecimal originalRequestedDiscount;
		private final BCnDiscountType originalRequestedDiscountType;
		private final Integer requestedCarCount;
		private final BigDecimal requestedDiscount;
		private final BCnDiscountType requestedDiscountType;
		private final BigDecimal requestedDealerRestMargin;
		private final BigDecimal requestedDealerRestMarginAmount;
		private final List<BCcProtocolRequestCarModelOptionData> protocolRequestCarModelOptionList;
		private final List<BCcProtocolRequestCarModelVersionData> protocolRequestCarModelVersionList;
		private final BCnProtocolRequestCarModelState state;

		private BCcProtocolRequestCarModelData(
				BCcProtocolCarModelEO aProtocolCarModel,
				BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModel,
				BCcCarModelEO aCarModel,
				Integer aCurrentCarCount,
				BigDecimal aCurrentDiscount,
				BCnDiscountType aCurrentDiscountType, BigDecimal aCurrentDealerRestMargin,
				BigDecimal aCurrentDealerRestMarginAmount,
				Date aValidSince,
				Date aValidUntil,
				BCnProtocolRequestTransformType aTransformType,
				boolean aIsCarModelOptionDataChanged,
				boolean aIsCarModelVersionDataChanged,
				Integer aOriginalRequestedCarCount,
				BigDecimal aOriginalRequestedDiscount,
				BCnDiscountType aOriginalDiscountType, Integer aRequestedCarCount,
				BigDecimal aRequestedDiscount,
				BCnDiscountType aRequestedDiscountType,
				BigDecimal aRequestedDealerRestMargin,
				BigDecimal aRequestedDealerRestMarginAmount,
				List<BCcProtocolRequestCarModelOptionData> aProtocolRequestCarModelOptionList,
				List<BCcProtocolRequestCarModelVersionData> aProtocolRequestCarModelVersionList,
				BCnProtocolRequestCarModelState aState) {

			protocolCarModel = aProtocolCarModel;
			protocolBaseConditionCarModel = aProtocolBaseConditionCarModel;
			carModel = aCarModel;
			currentCarCount = aCurrentCarCount;
			currentDiscount = aCurrentDiscount;
			currentDiscountType = aCurrentDiscountType;
			currentDealerRestMargin = aCurrentDealerRestMargin;
			currentDealerRestMarginAmount = aCurrentDealerRestMarginAmount;
			validSince = aValidSince;
			validUntil = aValidUntil;
			transformType = aTransformType;
			isCarModelOptionDataChanged = aIsCarModelOptionDataChanged;
			isCarModelVersionDataChanged = aIsCarModelVersionDataChanged;
			originalRequestedCarCount = aOriginalRequestedCarCount;
			originalRequestedDiscount = aOriginalRequestedDiscount;
			originalRequestedDiscountType = aOriginalDiscountType;
			requestedCarCount = aRequestedCarCount;
			requestedDiscount = aRequestedDiscount;
			requestedDiscountType = aRequestedDiscountType;
			requestedDealerRestMargin = aRequestedDealerRestMargin;
			requestedDealerRestMarginAmount = aRequestedDealerRestMarginAmount;
			protocolRequestCarModelOptionList = aProtocolRequestCarModelOptionList;
			protocolRequestCarModelVersionList = aProtocolRequestCarModelVersionList;
			state = aState;
		}

		public BCcProtocolCarModelEO getProtocolCarModel() {
			return protocolCarModel;
		}

		public BCcProtocolBaseConditionCarModelEO getProtocolBaseConditionCarModel() {
			return protocolBaseConditionCarModel;
		}

		public BCcCarModelEO getCarModel() {
			return carModel;
		}

		public Integer getCurrentCarCount() {
			return currentCarCount;
		}

		public BigDecimal getCurrentDiscount() {
			return currentDiscount;
		}

		public BCnDiscountType getCurrentDiscountType() {
			return currentDiscountType;
		}

		public BigDecimal getCurrentDealerRestMargin() {
			return currentDealerRestMargin;
		}

		public BigDecimal getCurrentDealerRestMarginAmount() {
			return currentDealerRestMarginAmount;
		}

		public Date getValidSince() {
			return validSince;
		}

		public Date getValidUntil() {
			return validUntil;
		}

		public BCnProtocolRequestTransformType getTransformType() {
			return transformType;
		}

		public boolean isCarModelOptionDataChanged() {
			return isCarModelOptionDataChanged;
		}

		public boolean isCarModelVersionDataChanged() {
			return isCarModelVersionDataChanged;
		}

		public Integer getOriginalRequestedCarCount() {
			return originalRequestedCarCount;
		}

		public BigDecimal getOriginalRequestedDiscount() {
			return originalRequestedDiscount;
		}

		public BCnDiscountType getOriginalRequestedDiscountType() {
			return originalRequestedDiscountType;
		}

		public Integer getRequestedCarCount() {
			return requestedCarCount;
		}

		public BigDecimal getRequestedDiscount() {
			return requestedDiscount;
		}

		public BCnDiscountType getRequestedDiscountType() {
			return requestedDiscountType;
		}

		public BigDecimal getRequestedDealerRestMargin() {
			return requestedDealerRestMargin;
		}

		public BigDecimal getRequestedDealerRestMarginAmount() {
			return requestedDealerRestMarginAmount;
		}

		public List<BCcProtocolRequestCarModelOptionData> getProtocolRequestCarModelOptionList() {
			return protocolRequestCarModelOptionList;
		}

		public List<BCcProtocolRequestCarModelVersionData> getProtocolRequestCarModelVersionList() {
			return protocolRequestCarModelVersionList;
		}

		public BCnProtocolRequestCarModelState getState() {
			return state;
		}
	}

	private static final class BCcProtocolRequestCarModelAssignmentData<T> {

		private final boolean isAssignmentDataChanged;
		private final List<T> assignmentDataList;

		private BCcProtocolRequestCarModelAssignmentData(boolean aIsAssignmentDataChanged, List<T> aAssignmentDataList) {
			isAssignmentDataChanged = aIsAssignmentDataChanged;
			assignmentDataList = aAssignmentDataList;
		}

		public boolean isAssignmentDataChanged() {
			return isAssignmentDataChanged;
		}

		public List<T> getAssignmentDataList() {
			return assignmentDataList;
		}
	}

	private static final class BCcProtocolRequestCarModelOptionData implements BCiProtocolRequestCarModelOptionData {
		private final BCcCarModelOptionEO carModelOption;
		private final Boolean isCurrentSelected;
		private final BigDecimal currentDiscount;
		private final BigDecimal currentDiscountAmount;
		private final Boolean isSelected;
		private final BigDecimal discount;
		private final BigDecimal discountAmount;
		private final Boolean isDeleted;

		private BCcProtocolRequestCarModelOptionData(
				BCcCarModelOptionEO aCarModelOptionEO,
				Boolean aIsCurrentSelected,
				BigDecimal aCurrentDiscount,
				BigDecimal aCurrentDiscountAmount,
				Boolean aIsSelected,
				BigDecimal aDiscount,
				BigDecimal aDiscountAmount,
				Boolean aIsDeleted) {

			carModelOption = aCarModelOptionEO;
			isCurrentSelected = aIsCurrentSelected;
			currentDiscount = aCurrentDiscount;
			currentDiscountAmount = aCurrentDiscountAmount;
			isSelected = aIsSelected;
			discount = aDiscount;
			discountAmount = aDiscountAmount;
			isDeleted = aIsDeleted;
		}

		public BCcCarModelOptionEO getCarModelOption() {
			return carModelOption;
		}

		@Override
		public BCcDataId getCarModelOptionId() {
			return carModelOption.getCarModelOptionId();
		}

		@Override
		public Boolean getCurrentSelected() {
			return isCurrentSelected;
		}

		@Override
		public BigDecimal getCurrentDiscount() {
			return currentDiscount;
		}

		@Override
		public BigDecimal getCurrentDiscountAmount() {
			return currentDiscountAmount;
		}

		@Override
		public Boolean getSelected() {
			return isSelected;
		}

		@Override
		public BigDecimal getDiscount() {
			return discount;
		}

		@Override
		public BigDecimal getDiscountAmount() {
			return discountAmount;
		}

		@Override
		public Boolean getDeleted() {
			return isDeleted;
		}
	}

	private static final class BCcProtocolRequestCarModelVersionData implements BCiProtocolRequestCarModelVersionData {
		private final BCcCarModelVersionEO carModelVersion;
		private final Boolean currentSelected;
		private final Integer currentCarCount;
		private final Boolean selected;
		private Integer carCount;
		private final Boolean isDeleted;

		private BCcProtocolRequestCarModelVersionData(
				BCcCarModelVersionEO aCarModelVersion,
				Boolean aCurrentSelected,
				Integer aCurrentCarCount,
				Boolean aSelected,
				Integer aCarCount,
				Boolean aIsDeleted) {
			carModelVersion = aCarModelVersion;
			currentSelected = aCurrentSelected;
			currentCarCount = aCurrentCarCount;
			selected = aSelected;
			carCount = aCarCount;
			isDeleted = aIsDeleted;
		}

		public BCcCarModelVersionEO getCarModelVersion() {
			return carModelVersion;
		}

		@Override
		public BCcDataId getCarModelVersionId() {
			return carModelVersion.getCarModelVersionId();
		}

		@Override
		public Boolean getSelected() {
			return selected;
		}

		@Override
		public Boolean getCurrentSelected() {
			return currentSelected;
		}

		@Override
		public Integer getCurrentCarCount() {
			return currentCarCount;
		}

		@Override
		public Integer getCarCount() {
			return carCount;
		}

		/**
		 * @param aCarCount car count
		 */
		public void setCarCount(Integer aCarCount) {
			carCount = aCarCount;
		}

		@Override
		public Boolean getDeleted() {
			return isDeleted;
		}

	}

	private static final class BCcProtocolSolicitationScoreEvaluationResult implements BCiProtocolSolicitationScoreEvaluationResult {

		private final BCcDataId protocolBaseConditionId;
		private final boolean isForcedManualSolicitation;
		private final BCcDataId effectiveScoringProtocolSolicitationId;
		private final Integer scoringLevel;
		private final List<BCiProtocolSolicitationScoringKpiValue> protocolSolicitationScoringKpiValueList;

		private BCcProtocolSolicitationScoreEvaluationResult(
				BCcDataId aProtocolBaseConditionId,
				boolean aIsForcedManualSolicitation,
				BCcDataId aEffectiveScoringProtocolSolicitationId,
				Integer aScoringLevel, List<BCiProtocolSolicitationScoringKpiValue> aProtocolSolicitationScoringKpiValueList) {
			protocolBaseConditionId = aProtocolBaseConditionId;
			isForcedManualSolicitation = aIsForcedManualSolicitation;
			effectiveScoringProtocolSolicitationId = aEffectiveScoringProtocolSolicitationId;
			scoringLevel = aScoringLevel;
			protocolSolicitationScoringKpiValueList = aProtocolSolicitationScoringKpiValueList;
		}

		@Override
		public BCcDataId getProtocolBaseConditionId() {
			return protocolBaseConditionId;
		}

		@Override
		public boolean isForcedManualSolicitation() {
			return isForcedManualSolicitation;
		}

		@Override
		public BCcDataId getEffectiveScoringProtocolSolicitationId() {
			return effectiveScoringProtocolSolicitationId;
		}

		@Override
		public Integer getScoringLevel() {
			return scoringLevel;
		}

		@Override
		public List<BCiProtocolSolicitationScoringKpiValue> getProtocolSolicitationScoringKpiValueList() {
			return protocolSolicitationScoringKpiValueList;
		}
	}

	private static final class BCcProtocolSolicitationScoringKpiValue implements BCiProtocolSolicitationScoringKpiValue {

		private final BCnScoringKpiType kpiType;
		private final BCcDataId scoringKpiValueId;
		private final Integer volume;

		private BCcProtocolSolicitationScoringKpiValue(
				BCnScoringKpiType aKpiType,
				BCcDataId aScoringKpiValueId, Integer aVolume) {
			kpiType = aKpiType;
			scoringKpiValueId = aScoringKpiValueId;
			volume = aVolume;
		}

		@Override
		public BCnScoringKpiType getKpiType() {
			return kpiType;
		}

		@Override
		public BCcDataId getScoringKpiValueId() {
			return scoringKpiValueId;
		}

		@Override
		public Integer getVolume() {
			return volume;
		}
	}

	private static class BCcProtocolMassOperationProcessInfo implements BCiProtocolMassOperationProcessInfo {

		private final BCnProtocolMassOperationProcessType processType;
		private final boolean isProcessRunning;
		private final Integer inProcessDescriptorCount;
		private final Integer totalDescriptorCount;

		public BCcProtocolMassOperationProcessInfo(
				BCnProtocolMassOperationProcessType aProcessType,
				boolean aIsProcessRunning,
				Integer aInProcessDescriptorCount,
				Integer aTotalDescriptorCount) {
			processType = aProcessType;
			isProcessRunning = aIsProcessRunning;
			inProcessDescriptorCount = aInProcessDescriptorCount;
			totalDescriptorCount = aTotalDescriptorCount;
		}

		@Override
		public BCnProtocolMassOperationProcessType getProcessType() {
			return processType;
		}

		@Override
		public boolean isProcessRunning() {
			return isProcessRunning;
		}

		@Override
		public Integer getInProcessDescriptorCount() {
			return inProcessDescriptorCount;
		}

		@Override
		public Integer getTotalDescriptorCount() {
			return totalDescriptorCount;
		}
	}

}