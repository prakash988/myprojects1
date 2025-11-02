package com.bcpraha.prj.psafs.bl.facade.finance;


import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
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
import com.bcpraha.common.common.grid.BCcgdGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCcgdGridFieldDefinitionOTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCiGridFieldDefinitionOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigFieldOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.finance.BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleOperator;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleRestrictionType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalAuthorizationRuleGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.finance.BCiFinanceSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.finance.BCiFinancialApprovalCoreService;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.rule.BCcFinancialApprovalAuthorizationRuleTOHelper;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleBooleanRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleIntegerRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleMandantRestrictionFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleMandantRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiChangedFinancialApprovalAuthorizationRuleITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleBooleanRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleBooleanRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleComparableRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleIntegerRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleMandantRestrictionFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleMandantRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleMandantRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiNewFinancialApprovalAuthorizationRuleITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleBooleanRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCnFinancialApprovalAuthorizationRuleGcrvMandantRestrictionType;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCnFinancialApprovalTypeAuthorizationMarketRestrictionType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleVersionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketDependentEO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRuleFacade}
 * </p>
 * <p>
 * Description: financial approval authorization rule facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 29.06.2022 14:55
 */
@Service
public class BCcFinancialApprovalAuthorizationRuleFacade extends BCcCommonFacade implements BCiFinancialApprovalAuthorizationRuleFacade {

	private static final String FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ID_PARAM_NAME = "aFinancialApprovalAuthorizationRuleId";

	private static final Map<BCnFinancialApprovalAuthorizationRuleRestrictionType, List<BCnComparisonOperator>> AVAILABLE_OPERATOR_MAP = Map.of(
			BCnFinancialApprovalAuthorizationRuleRestrictionType.TOTAL_CAR_COUNT,
			List.of(BCnComparisonOperator.GREATER_THAN_OR_EQUALS),
			BCnFinancialApprovalAuthorizationRuleRestrictionType.GROSS_PROFIT_PER_VEHICLE,
			List.of(BCnComparisonOperator.LESS_THAN_OR_EQUALS),
			BCnFinancialApprovalAuthorizationRuleRestrictionType.GROSS_PROFIT_RATIO,
			List.of(BCnComparisonOperator.LESS_THAN_OR_EQUALS),
			BCnFinancialApprovalAuthorizationRuleRestrictionType.GROSS_PROFIT_GAP,
			List.of(BCnComparisonOperator.LESS_THAN_OR_EQUALS),
			BCnFinancialApprovalAuthorizationRuleRestrictionType.MINIMAL_RETENTION,
			List.of(BCnComparisonOperator.GREATER_THAN_OR_EQUALS),
			BCnFinancialApprovalAuthorizationRuleRestrictionType.MAXIMAL_MILEAGE,
			List.of(BCnComparisonOperator.GREATER_THAN_OR_EQUALS),
			BCnFinancialApprovalAuthorizationRuleRestrictionType.ICE_CAR_COUNT,
			List.of(BCnComparisonOperator.LESS_THAN_OR_EQUALS),
			BCnFinancialApprovalAuthorizationRuleRestrictionType.LEV_CAR_COUNT,
			List.of(BCnComparisonOperator.LESS_THAN_OR_EQUALS));

	private static final List<BCnFinancialApprovalAuthorizationRuleGcrvMandantRestrictionType> AVAILABLE_GCRV_MANDANT_RESTRICTION_TYPE_LIST = List.of(
			BCnFinancialApprovalAuthorizationRuleGcrvMandantRestrictionType.ALL);

	@Autowired
	private BCcFinancialApprovalAuthorizationRuleTOHelper financialApprovalAuthorizationRuleTOHelper;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiFinanceSecurityResolver financeSecurityResolver;

	@Autowired
	private BCiFinancialApprovalCoreService financialApprovalCoreService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_LIST)
	public BCiFinancialApprovalAuthorizationRuleBrowseViewOTO getFinancialApprovalAuthorizationRuleBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = financeSecurityResolver.resolveFinancialApprovalAuthorizationRuleSecurityCondition(
				sessionUser,
				false,
				false);

		List<BCcMarketEO> availableMarketList = systemTOResolver.getAvailableMarketList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				true);

		List<BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition> fieldDefinitionList = resolveFinancialApprovalAuthorizationRuleMandantFieldDefinitionList(
				availableMarketList);

		BCiGeneralMarketMandantSecurityCondition authorizationRuleSecurityCondition = financeSecurityResolver.resolveFinancialApprovalAuthorizationRuleSecurityCondition(
				sessionUser,
				false,
				false);

		List<BCiFinancialApprovalAuthorizationRuleFlatItemOTO> financialApprovalAuthorizationRuleFlatItemList = financeDAO.getFinancialApprovalAuthorizationRuleItemList(
				authorizationRuleSecurityCondition.getMarketMandantCondition(),
				fieldDefinitionList,
				aDataFilter);
		Long financialApprovalAuthorizationRuleItemCount = financeDAO.getFinancialApprovalAuthorizationRuleItemCount(
				authorizationRuleSecurityCondition.getMarketMandantCondition(),
				fieldDefinitionList,
				aDataFilter);

		List<BCiFinancialApprovalAuthorizationRuleItemOTO> financialApprovalAuthorizationRuleItemList = financialApprovalAuthorizationRuleFlatItemList.stream()
				.map(e -> convertFinancialApprovalAuthorizationRuleItem(e, fieldDefinitionList))
				.collect(Collectors.toList());

		BCnPermissionLevel financialApprovalAuthorizationRuleCreationPermissionLevel = financeSecurityResolver.resolveFinancialApprovalAuthorizationRuleCreationPermissionLevel(
				sessionUser);

		BCnPermissionLevel financialApprovalAuthorizationRuleListExportPermissionLevel = financeSecurityResolver.resolveFinancialApprovalAuthorizationRuleListExportPermissionLevel(
				sessionUser);

		BCiFinancialApprovalAuthorizationRuleBrowseViewOTO financialApprovalAuthorizationRuleBrowseViewOTO = financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleBrowseViewOTO(
				new BCcgdFinancialApprovalAuthorizationRuleBrowseViewOTO(),
				financialApprovalAuthorizationRuleItemList,
				financialApprovalAuthorizationRuleItemCount,
				financialApprovalAuthorizationRuleCreationPermissionLevel,
				financialApprovalAuthorizationRuleListExportPermissionLevel);

		return financialApprovalAuthorizationRuleBrowseViewOTO;
	}

	private List<BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition> resolveFinancialApprovalAuthorizationRuleMandantFieldDefinitionList(
			Collection<BCcMarketEO> aMarketCollection) {

		Map<BCnCarUtilizationType, List<BCcMandantEO>> carUtilizationTypeListMap = resolveCarUtilizationMandantMap(aMarketCollection);
		List<BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition> fieldDefinitionList = new ArrayList<>();

		AtomicInteger counter = new AtomicInteger(0);
		carUtilizationTypeListMap.forEach((key, value) -> value.forEach(aMandantEO -> fieldDefinitionList.add(
				new BCcFinancialApprovalAuthorizationRuleMandantFieldDefinition(
						"mandant" + counter.incrementAndGet(),
						aMandantEO.getMandantId(),
						key))));
		return fieldDefinitionList;
	}

	private BCiFinancialApprovalAuthorizationRuleItemOTO convertFinancialApprovalAuthorizationRuleItem(
			BCiFinancialApprovalAuthorizationRuleFlatItemOTO aFinancialApprovalAuthorizationRuleFlatItemOTO,
			List<BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition> aFieldDefinitionList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		List<BCiFinancialApprovalCoreService.BCiFinancialApprovalRuleOverlappingRestriction> financialApprovalRuleOverlappingRestrictionList =
				financialApprovalCoreService.validateFinancialApprovalAuthorizationRuleOverlapping(
						aFinancialApprovalAuthorizationRuleFlatItemOTO.getFinancialApprovalAuthorizationRuleId());

		Map<BCnCarUtilizationType, Map<BCnMandant, List<String>>> overlappingMap = financialApprovalRuleOverlappingRestrictionList.stream()
				.collect(
						Collectors.groupingBy(
								BCiFinancialApprovalCoreService.BCiFinancialApprovalRuleOverlappingRestriction::getCarUtilizationType,
								Collectors.toMap(
										BCiFinancialApprovalCoreService.BCiFinancialApprovalRuleOverlappingRestriction::getMandant,
										BCiFinancialApprovalCoreService.BCiFinancialApprovalRuleOverlappingRestriction::getOverlappingRuleNameList)));

		Map<String, BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO> originalDiscountValueMap = aFinancialApprovalAuthorizationRuleFlatItemOTO.getRestrictionValueMap();

		Map<String, BCiFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO> restrictionValueMap = new HashMap<>();

		for (BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition fieldDefinition : aFieldDefinitionList) {

			BCiFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO financialApprovalAuthorizationRuleMandantRestrictionCellValueOTO;

			BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO financialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO =
					originalDiscountValueMap.get(fieldDefinition.getFieldIdent());

			if (financialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO != null) {

				BCcDataId financialApprovalAuthorizationRuleMandantRestrictionId = financialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO.getFinancialApprovalAuthorizationRuleMandantRestrictionId();

				BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO financialApprovalAuthorizationRuleMandantRestrictionEO = financeDAO.getFinancialApprovalAuthorizationRuleMandantRestriction(
						financialApprovalAuthorizationRuleMandantRestrictionId,
						LockMode.NONE);

				String expectedValue = financialApprovalAuthorizationRuleMandantRestrictionEO.getFinancialApprovalAuthorizationRuleRestrictionCollection().stream()
						.map(aFinancialApprovalAuthorizationRuleRestrictionEO -> {
							String operator = resolveOperatorString(aFinancialApprovalAuthorizationRuleRestrictionEO.getOperator());
							String value = resolveValueString(aFinancialApprovalAuthorizationRuleRestrictionEO);
							return operator + value;
						})
						.collect(Collectors.joining(","));

				String overlappingRuleNameListString = StringUtils.EMPTY;
				Map<BCnMandant, List<String>> overlappingMandantMap = overlappingMap.get(
						financialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO.getCarUtilizationType());
				if (overlappingMandantMap != null) {
					List<String> messageList = overlappingMandantMap.get(financialApprovalAuthorizationRuleMandantRestrictionEO.getMandant().getMandant());
					if (messageList != null) {
						overlappingRuleNameListString = String.join("<br>", messageList);
					}
				}

				financialApprovalAuthorizationRuleMandantRestrictionCellValueOTO = financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO(
						new BCcgdFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO(),
						financialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO,
						expectedValue,
						!overlappingRuleNameListString.isEmpty(),
						overlappingRuleNameListString.isEmpty() ? null : overlappingRuleNameListString,
						BCnPermissionLevel.DISABLED);
			}
			else {
				financialApprovalAuthorizationRuleMandantRestrictionCellValueOTO = financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO(
						new BCcgdFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO(),
						null,
						fieldDefinition.getCarUtilizationType(),
						null,
						false,
						null,
						false,
						null,
						null,
						BCnPermissionLevel.DISABLED);
			}

			restrictionValueMap.put(fieldDefinition.getFieldIdent(), financialApprovalAuthorizationRuleMandantRestrictionCellValueOTO);
		}

		BCiFinancialApprovalAuthorizationRuleItemOTO financialApprovalAuthorizationRuleItemOTO = financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleItemOTO(
				new BCcgdFinancialApprovalAuthorizationRuleItemOTO(),
				aFinancialApprovalAuthorizationRuleFlatItemOTO,
				restrictionValueMap);

		return financialApprovalAuthorizationRuleItemOTO;
	}

	private String resolveOperatorString(BCnFinancialApprovalAuthorizationRuleOperator aOperator) {
		String operatorString;
		if (aOperator.getOperator() == null) {
			if (BCnFinancialApprovalAuthorizationRuleOperator.INCLUDE.equals(aOperator)) {
				operatorString = BCsLocalizator.getText(BCnFinancialApprovalTypeAuthorizationMarketRestrictionType.INCLUDE.getLocalizationKey());
			}
			else if (BCnFinancialApprovalAuthorizationRuleOperator.EXCLUDE.equals(aOperator)) {
				operatorString = BCsLocalizator.getText(BCnFinancialApprovalTypeAuthorizationMarketRestrictionType.EXCLUDE.getLocalizationKey());
			}
			else {
				throw new IllegalStateException("Unsupported financial approval authorization rule operator [" + aOperator + "]!");
			}
		}
		else {
			operatorString = BCsLocalizator.getText(aOperator.getOperator().getLocalizationKey());
		}
		return operatorString;
	}

	private String resolveValueString(BCcFinancialApprovalAuthorizationRuleRestrictionEO aFinancialApprovalAuthorizationRuleRestrictionEO) {

		String value;
		if (aFinancialApprovalAuthorizationRuleRestrictionEO.getIntegerValue() != null) {
			value = aFinancialApprovalAuthorizationRuleRestrictionEO.getIntegerValue().toString();
		}
		else if (aFinancialApprovalAuthorizationRuleRestrictionEO.getDecimalValue() != null) {
			value = aFinancialApprovalAuthorizationRuleRestrictionEO.getDecimalValue().toString();
		}
		else if (aFinancialApprovalAuthorizationRuleRestrictionEO.getStringValue() != null) {
			value = aFinancialApprovalAuthorizationRuleRestrictionEO.getStringValue();
		}
		else if (aFinancialApprovalAuthorizationRuleRestrictionEO.getLogicalValue() != null) {
			value = aFinancialApprovalAuthorizationRuleRestrictionEO.getLogicalValue().toString();
		}
		else {
			throw new IllegalStateException("All values are null for financial approval authorization rule restriction ["
					+ aFinancialApprovalAuthorizationRuleRestrictionEO.getFinancialApprovalAuthorizationRuleRestrictionId() + "]!");
		}

		return value;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_LIST)
	public BCiFinancialApprovalAuthorizationRuleGridConfigurationOTO modifyFinancialApprovalAuthorizationRuleGridConfiguration(
			BCnFinancialApprovalAuthorizationRuleGridViewType aViewType, BCiGridConfigurationOTO aGridConfigurationOTO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = financeSecurityResolver.resolveFinancialApprovalAuthorizationRuleSecurityCondition(
				getSessionUser(),
				false,
				false);

		List<BCcMarketEO> availableMarketList = systemTOResolver.getAvailableMarketList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				true);
		List<BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition> fieldDefinitionList = resolveFinancialApprovalAuthorizationRuleMandantFieldDefinitionList(
				availableMarketList);

		Map<BCnCarUtilizationType, List<BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition>> utilizationTypeGroupFieldDefinitionMap = fieldDefinitionList.stream()
				.collect(Collectors.groupingBy(BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition::getCarUtilizationType));

		List<BCiFinancialApprovalAuthorizationRuleMandantRestrictionFieldDefinitionOTO> mandantRestrictionFieldDefinitionList = new ArrayList<>();

		for (Map.Entry<BCnCarUtilizationType, List<BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition>> entry : utilizationTypeGroupFieldDefinitionMap.entrySet()) {

			BCnCarUtilizationType carUtilizationType = entry.getKey();
			List<BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition> carUtilizationFieldDefinitionList = entry.getValue();

			List<BCiGridFieldDefinitionOTO> gridFieldDefinitionList = new ArrayList<>();

			for (BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition fieldDefinition : carUtilizationFieldDefinitionList) {

				BCcDataId mandantId = fieldDefinition.getMandantId();
				BCcMandantEO mandantEO = systemDAO.getMandant(mandantId);

				BCiGridFieldDefinitionOTO gridFieldDefinitionOTO = financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleMandantGridFieldDefinitionOTO(
						new BCcgdGridFieldDefinitionOTO(),
						fieldDefinition.getFieldIdent(),
						mandantEO);
				gridFieldDefinitionList.add(gridFieldDefinitionOTO);

				BCigdGridConfigFieldOTO gridConfigFieldOTO = financialApprovalAuthorizationRuleTOHelper.fillGridConfigFieldOTO(
						new BCcgdGridConfigFieldOTO(),
						gridFieldDefinitionOTO);
				aGridConfigurationOTO.getFields().add(gridConfigFieldOTO);
			}

			BCiFinancialApprovalAuthorizationRuleMandantRestrictionFieldDefinitionOTO carUtilizationGroupFieldDefinitionOTO = financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleMandantRestrictionFieldDefinitionOTO(
					new BCcgdFinancialApprovalAuthorizationRuleMandantRestrictionFieldDefinitionOTO(),
					carUtilizationType,
					gridFieldDefinitionList);
			mandantRestrictionFieldDefinitionList.add(carUtilizationGroupFieldDefinitionOTO);
		}

		mandantRestrictionFieldDefinitionList.sort(Comparator.comparing(
				BCiFinancialApprovalAuthorizationRuleMandantRestrictionFieldDefinitionOTO::getCarUtilizationType));

		BCiFinancialApprovalAuthorizationRuleGridConfigurationOTO gridConfigurationOTO = financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleGridConfigurationOTO(
				new BCcgdFinancialApprovalAuthorizationRuleGridConfigurationOTO(),
				aGridConfigurationOTO,
				mandantRestrictionFieldDefinitionList);

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) gridConfigurationOTO.getSimpleCriteria();
		BCcFilterBinaryCondition<BCnFinancialApprovalAuthorizationRuleState> activityCondition = BCsFilterUtils.createCondition(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ITEM_OTO.AUTHORIZATION_RULE_STATE,
				BCnComparisonOperator.EQUALS,
				BCnFinancialApprovalAuthorizationRuleState.ACTIVE);
		logicalNode.getChildList().add(activityCondition);

		return gridConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.EXPORT_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_LIST)
	public String getFinancialApprovalAuthorizationRuleBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createFinanceApprovalAuthorizationRuleBrowseExport(
						aFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId createFinanceApprovalAuthorizationRuleBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = financeSecurityResolver.resolveFinancialApprovalAuthorizationRuleSecurityCondition(
				getSessionUser(),
				false,
				false);

		List<BCcMarketEO> availableMarketList = systemTOResolver.getAvailableMarketList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				true);

		List<BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition> fieldDefinitionList = resolveFinancialApprovalAuthorizationRuleMandantFieldDefinitionList(
				availableMarketList);

		BCiGeneralMarketMandantSecurityCondition authorizationRuleSecurityCondition = financeSecurityResolver.resolveFinancialApprovalAuthorizationRuleSecurityCondition(
				getSessionUser(),
				true,
				false);

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> financeDAO.getFinancialApprovalAuthorizationRuleItemList(
						authorizationRuleSecurityCondition.getMarketMandantCondition(),
						fieldDefinitionList,
						filter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_RULE, paramName = FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ID_PARAM_NAME)
	public BCiFinancialApprovalAuthorizationRuleDetailOTO getFinancialApprovalAuthorizationRuleDetail(BCcDataId aFinancialApprovalAuthorizationRuleId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcFinancialApprovalAuthorizationRuleEO financialApprovalAuthorizationRuleEO = financeDAO.getFinancialApprovalAuthorizationRule(
				aFinancialApprovalAuthorizationRuleId,
				LockMode.NONE);

		BCcCurrencyEO currencyEO = systemDAO.findCurrencyByIso3Code(BCsCommonDaoConsts.DEFAULT_FINANCIAL_APPROVAL_CURRENCY_ISO3_CODE);

		BCcFinancialApprovalAuthorizationRuleVersionEO financialApprovalAuthorizationRuleVersionEO = financialApprovalAuthorizationRuleEO.getCurrentFinancialApprovalAuthorizationRuleVersion();
		List<BCcMarketEO> marketEOList = financialApprovalAuthorizationRuleVersionEO.getFinancialApprovalAuthorizationRuleMarketRestrictionCollection().stream()
				.map(BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO::getMarket)
				.distinct()
				.collect(Collectors.toList());

		List<BCiKeyValueOTO<BCcDataId, String>> marketList = marketEOList.stream()
				.map(marketEO -> financialApprovalAuthorizationRuleTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						marketEO.getMarketId(),
						marketEO.getMarketName()))
				.sorted(Comparator.comparing(BCiKeyValueOTO::getText))
				.collect(Collectors.toList());

		Map<BCnCarUtilizationType, List<BCcMandantEO>> carUtilizationTypeListMap = resolveCarUtilizationMandantMap(marketEOList);
		Map<Pair<BCnCarUtilizationType, BCcMandantEO>, BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO> restrictionMap = financialApprovalAuthorizationRuleVersionEO.getFinancialApprovalAuthorizationRuleMandantRestrictionCollection()
				.stream().collect(Collectors.toMap(e -> Pair.of(e.getCarUtilizationType(), e.getMandant()), e -> e));

		BCnFinancialApprovalAuthorizationRuleType authorizationRuleType = financialApprovalAuthorizationRuleEO.getAuthorizationRuleType();

		BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO volumeRestrictions = null;
		BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO gcrvRestrictions = null;
		BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO buybackRestrictions = null;
		if (BCnFinancialApprovalAuthorizationRuleType.VOLUME.equals(authorizationRuleType)) {
			volumeRestrictions = resolveVolumeRestrictions(
					financialApprovalAuthorizationRuleVersionEO,
					carUtilizationTypeListMap,
					restrictionMap);

		}
		else if (BCnFinancialApprovalAuthorizationRuleType.GCRV.equals(authorizationRuleType)) {
			gcrvRestrictions = resolveGcrvRestrictions(financialApprovalAuthorizationRuleVersionEO, carUtilizationTypeListMap, restrictionMap);
		}
		else if (BCnFinancialApprovalAuthorizationRuleType.BUYBACK.equals(authorizationRuleType)) {
			buybackRestrictions = resolveBuybackRestrictions(
					financialApprovalAuthorizationRuleVersionEO,
					carUtilizationTypeListMap,
					restrictionMap);
		}
		else {
			throw new IllegalStateException("Unsupported financial approval authorization rule type [" + authorizationRuleType + "]");
		}

		List<BCiFinancialApprovalCoreService.BCiFinancialApprovalRuleOverlappingRestriction> overlappingRestrictionList = financialApprovalCoreService.validateFinancialApprovalAuthorizationRuleOverlapping(
				financialApprovalAuthorizationRuleEO.getFinancialApprovalAuthorizationRuleId());
		List<BCiFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO> overlappingRestrictionTOList = resolveRuleOverlappingRestrictionList(
				overlappingRestrictionList);

		BCnPermissionLevel modificationPermissionLevel = financeSecurityResolver.resolveFinancialApprovalAuthorizationRuleModificationPermissionLevel(
				sessionUser,
				aFinancialApprovalAuthorizationRuleId);

		BCnPermissionLevel deletionPermissionLevel = financeSecurityResolver.resolveFinancialApprovalAuthorizationRuleDeletionPermissionLevel(
				sessionUser,
				aFinancialApprovalAuthorizationRuleId);

		return financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleDetailOTO(
				new BCcgdFinancialApprovalAuthorizationRuleDetailOTO(),
				financialApprovalAuthorizationRuleEO,
				marketList,
				currencyEO,
				volumeRestrictions,
				gcrvRestrictions,
				buybackRestrictions,
				overlappingRestrictionTOList,
				modificationPermissionLevel,
				deletionPermissionLevel);
	}

	private List<BCiFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO> resolveRuleOverlappingRestrictionList(List<BCiFinancialApprovalCoreService.BCiFinancialApprovalRuleOverlappingRestriction> aOverlappingRestrictionList) {

		List<BCiFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO> overlappingRestrictionList = aOverlappingRestrictionList.stream().map(
						e -> financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO(
								new BCcgdFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO(),
								resolveRestrictionFieldIdent(
										e.getCarUtilizationType(),
										e.getMandant()),
								e.getOverlappingRuleNameList()))
				.collect(Collectors.toList());
		return overlappingRestrictionList;
	}

	private String resolveRestrictionFieldIdent(BCnCarUtilizationType aCarUtilizationType, BCnMandant aMandant) {
		return aCarUtilizationType.getItemCode() + "_" + aMandant.getItemCode();
	}

	private Map<BCnCarUtilizationType, List<BCcMandantEO>> resolveCarUtilizationMandantMap(Collection<BCcMarketEO> aMarketCollection) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		Set<BCcMandantEO> commercialMandantSet = new HashSet<>();
		Set<BCcMandantEO> passengerMandantSet = new HashSet<>();

		aMarketCollection.stream().flatMap(e -> e.getMarketMandantCollection().stream())
				.map(aMarketMandantEO -> systemDAO.getSystemConfiguration(aMarketMandantEO.getMarketId(), aMarketMandantEO.getMandantId()))
				.forEach(aSystemConfigurationEO -> {
					if (aSystemConfigurationEO.isCommercialCarSupported()) {
						commercialMandantSet.add(aSystemConfigurationEO.getMandant());
					}
					if (aSystemConfigurationEO.isPassengerCarSupported()) {
						passengerMandantSet.add(aSystemConfigurationEO.getMandant());
					}
				});

		Map<BCnCarUtilizationType, List<BCcMandantEO>> map = new HashMap<>();
		map.put(
				BCnCarUtilizationType.COMMERCIAL_CAR,
				commercialMandantSet.stream()
						.sorted(Comparator.comparing(BCcMandantEO::getMandant)).collect(Collectors.toList()));
		map.put(
				BCnCarUtilizationType.PASSENGER_CAR,
				passengerMandantSet.stream()
						.sorted(Comparator.comparing(BCcMandantEO::getMandant)).collect(Collectors.toList()));

		return map;
	}

	private BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO resolveVolumeRestrictions(
			BCcFinancialApprovalAuthorizationRuleVersionEO aFinancialApprovalAuthorizationRuleVersionEO,
			Map<BCnCarUtilizationType, List<BCcMandantEO>> aCarUtilizationTypeListMap,
			Map<Pair<BCnCarUtilizationType, BCcMandantEO>, BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO> aRestrictionMap) {

		List<BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO> passengerList = resolveVolumeMandantRestrictionList(
				BCnCarUtilizationType.PASSENGER_CAR,
				aCarUtilizationTypeListMap,
				aRestrictionMap);
		List<BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO> commercialList = resolveVolumeMandantRestrictionList(
				BCnCarUtilizationType.COMMERCIAL_CAR,
				aCarUtilizationTypeListMap,
				aRestrictionMap);

		if (!aRestrictionMap.isEmpty()) {
			String invalidIds = aRestrictionMap.values().stream().map(e -> e.getDataId().toString()).collect(Collectors.joining(","));
			getLog().warn("Invalid restrictions! " + invalidIds);
		}

		return financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO(
				new BCcgdFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO(),
				passengerList,
				commercialList);
	}

	private List<BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO> resolveVolumeMandantRestrictionList(
			BCnCarUtilizationType aCarUtilizationType,
			Map<BCnCarUtilizationType, List<BCcMandantEO>> aMandantMap,
			Map<Pair<BCnCarUtilizationType, BCcMandantEO>, BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO> aRestrictionMap) {

		List<BCcMandantEO> mandantList = aMandantMap.getOrDefault(aCarUtilizationType, Collections.emptyList());
		List<BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO> restrictionList = mandantList.stream().map(aMandantEO -> {
			BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO financialApprovalAuthorizationRuleMandantRestrictionEO = aRestrictionMap.remove(
					Pair.of(aCarUtilizationType, aMandantEO));

			return financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO(
					new BCcgdFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO(),
					aMandantEO,
					resolveRestrictionFieldIdent(aCarUtilizationType, aMandantEO.getMandant()),
					AVAILABLE_OPERATOR_MAP.get(BCnFinancialApprovalAuthorizationRuleRestrictionType.TOTAL_CAR_COUNT),
					financialApprovalAuthorizationRuleMandantRestrictionEO);
		}).collect(Collectors.toList());

		return restrictionList;
	}

	private List<BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO> resolveVolumeMandantRestrictionList(
			BCnCarUtilizationType aCarUtilizationType,
			Map<BCnCarUtilizationType, List<BCcMandantEO>> aMandantMap,
			List<BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionITO> aVolumeRestrictionsITO) {

		List<BCcMandantEO> mandantList = aMandantMap.getOrDefault(aCarUtilizationType, Collections.emptyList());

		Map<BCcDataId, BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionITO> restrictionITOMap = aVolumeRestrictionsITO.stream()
				.collect(Collectors.toMap(BCiFinancialApprovalAuthorizationRuleMandantRestrictionITO::getMandantId, a -> a));

		List<BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO> restrictionList = mandantList.stream()
				.map(aMandantEO -> {
					BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionITO financialApprovalAuthorizationRuleVolumeMandantRestrictionITO =
							restrictionITOMap.remove(aMandantEO.getMandantId());

					return financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO(
							new BCcgdFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO(),
							aMandantEO,
							resolveRestrictionFieldIdent(aCarUtilizationType, aMandantEO.getMandant()),
							AVAILABLE_OPERATOR_MAP.get(BCnFinancialApprovalAuthorizationRuleRestrictionType.TOTAL_CAR_COUNT),
							financialApprovalAuthorizationRuleVolumeMandantRestrictionITO);
				}).collect(Collectors.toList());

		return restrictionList;
	}

	private BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO resolveGcrvRestrictions(
			BCcFinancialApprovalAuthorizationRuleVersionEO aFinancialApprovalAuthorizationRuleVersionEO,
			Map<BCnCarUtilizationType, List<BCcMandantEO>> aCarUtilizationTypeListMap,
			Map<Pair<BCnCarUtilizationType, BCcMandantEO>, BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO> aRestrictionMap) {

		List<BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO> passengerList = resolveGcrvMandantRestrictionList(
				BCnCarUtilizationType.PASSENGER_CAR,
				aCarUtilizationTypeListMap,
				aRestrictionMap);
		List<BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO> commercialList = resolveGcrvMandantRestrictionList(
				BCnCarUtilizationType.COMMERCIAL_CAR,
				aCarUtilizationTypeListMap,
				aRestrictionMap);

		if (!aRestrictionMap.isEmpty()) {
			String invalidIds = aRestrictionMap.values().stream().map(e -> e.getDataId().toString()).collect(Collectors.joining(","));
			getLog().warn("Invalid restrictions! " + invalidIds);
		}

		BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO gcrvAmountRestriction = resolveBigDecimalRestrictionOTO(
				aFinancialApprovalAuthorizationRuleVersionEO,
				BCnFinancialApprovalAuthorizationRuleRestrictionType.GROSS_PROFIT_PER_VEHICLE);
		BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO gcrvPercentageRestriction = resolveBigDecimalRestrictionOTO(
				aFinancialApprovalAuthorizationRuleVersionEO,
				BCnFinancialApprovalAuthorizationRuleRestrictionType.GROSS_PROFIT_RATIO);
		BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO gcrvGapRestriction = resolveBigDecimalRestrictionOTO(
				aFinancialApprovalAuthorizationRuleVersionEO,
				BCnFinancialApprovalAuthorizationRuleRestrictionType.GROSS_PROFIT_GAP);

		return financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO(
				new BCcgdFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO(),
				gcrvAmountRestriction,
				gcrvPercentageRestriction,
				gcrvGapRestriction,
				passengerList,
				commercialList);
	}

	private List<BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO> resolveGcrvMandantRestrictionList(
			BCnCarUtilizationType aCarUtilizationType,
			Map<BCnCarUtilizationType, List<BCcMandantEO>> aMandantMap,
			Map<Pair<BCnCarUtilizationType, BCcMandantEO>, BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO> aRestrictionMap) {

		List<BCcMandantEO> mandantList = aMandantMap.getOrDefault(aCarUtilizationType, Collections.emptyList());
		List<BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO> restrictionList = mandantList.stream()
				.map(aMandantEO -> {
					BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO financialApprovalAuthorizationRuleMandantRestrictionEO = aRestrictionMap.remove(
							Pair.of(aCarUtilizationType, aMandantEO));

					return financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO(
							new BCcgdFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO(),
							aMandantEO,
							resolveRestrictionFieldIdent(aCarUtilizationType, aMandantEO.getMandant()),
							financialApprovalAuthorizationRuleMandantRestrictionEO,
							AVAILABLE_GCRV_MANDANT_RESTRICTION_TYPE_LIST);
				}).collect(Collectors.toList());

		return restrictionList;
	}

	private List<BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO> resolveGcrvMandantRestrictionList(
			BCnCarUtilizationType aCarUtilizationType,
			Map<BCnCarUtilizationType, List<BCcMandantEO>> aMandantMap,
			List<BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionITO> aGcrvRestrictionsITO) {

		List<BCcMandantEO> mandantList = aMandantMap.getOrDefault(aCarUtilizationType, Collections.emptyList());

		Map<BCcDataId, BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionITO> restrictionITOMap = aGcrvRestrictionsITO.stream()
				.collect(Collectors.toMap(BCiFinancialApprovalAuthorizationRuleMandantRestrictionITO::getMandantId, a -> a));

		List<BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO> restrictionList = mandantList.stream()
				.map(aMandantEO -> {
					BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionITO financialApprovalAuthorizationRuleGcrvMandantRestrictionITO =
							restrictionITOMap.remove(aMandantEO.getMandantId());

					return financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO(
							new BCcgdFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO(),
							aMandantEO,
							resolveRestrictionFieldIdent(aCarUtilizationType, aMandantEO.getMandant()),
							financialApprovalAuthorizationRuleGcrvMandantRestrictionITO,
							AVAILABLE_GCRV_MANDANT_RESTRICTION_TYPE_LIST);
				}).collect(Collectors.toList());

		return restrictionList;
	}

	private BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO resolveBuybackRestrictions(
			BCcFinancialApprovalAuthorizationRuleVersionEO aFinancialApprovalAuthorizationRuleVersionEO,
			Map<BCnCarUtilizationType, List<BCcMandantEO>> aCarUtilizationTypeListMap,
			Map<Pair<BCnCarUtilizationType, BCcMandantEO>, BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO> aRestrictionMap) {

		List<BCiFinancialApprovalAuthorizationRuleMandantRestrictionOTO> passengerList = resolveBuybackMandantRestrictionList(
				BCnCarUtilizationType.PASSENGER_CAR,
				aCarUtilizationTypeListMap,
				aRestrictionMap);
		List<BCiFinancialApprovalAuthorizationRuleMandantRestrictionOTO> commercialList = resolveBuybackMandantRestrictionList(
				BCnCarUtilizationType.COMMERCIAL_CAR,
				aCarUtilizationTypeListMap,
				aRestrictionMap);

		if (!aRestrictionMap.isEmpty()) {
			String invalidIds = aRestrictionMap.values().stream().map(e -> e.getDataId().toString()).collect(Collectors.joining(","));
			getLog().warn("Invalid restrictions! " + invalidIds);
		}

		BCcFinancialApprovalAuthorizationRuleRestrictionEO buybackRestrictionEO = findVersionRestriction(
				aFinancialApprovalAuthorizationRuleVersionEO,
				BCnFinancialApprovalAuthorizationRuleRestrictionType.BUYBACK);

		BCiFinancialApprovalAuthorizationRuleBooleanRestrictionOTO buybackRestriction = financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleBooleanRestrictionOTO(
				new BCcgdFinancialApprovalAuthorizationRuleBooleanRestrictionOTO(),
				buybackRestrictionEO);

		BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO minimalRetentionInMonths = resolveIntegerRestrictionOTO(
				aFinancialApprovalAuthorizationRuleVersionEO,
				BCnFinancialApprovalAuthorizationRuleRestrictionType.MINIMAL_RETENTION);
		BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO maximalMileage = resolveIntegerRestrictionOTO(
				aFinancialApprovalAuthorizationRuleVersionEO,
				BCnFinancialApprovalAuthorizationRuleRestrictionType.MAXIMAL_MILEAGE);

		BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO totalCarCount = resolveIntegerRestrictionOTO(
				aFinancialApprovalAuthorizationRuleVersionEO,
				BCnFinancialApprovalAuthorizationRuleRestrictionType.TOTAL_CAR_COUNT);
		BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO iceCarCount = resolveIntegerRestrictionOTO(
				aFinancialApprovalAuthorizationRuleVersionEO,
				BCnFinancialApprovalAuthorizationRuleRestrictionType.ICE_CAR_COUNT);
		BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO levCarCount = resolveIntegerRestrictionOTO(
				aFinancialApprovalAuthorizationRuleVersionEO,
				BCnFinancialApprovalAuthorizationRuleRestrictionType.LEV_CAR_COUNT);

		return financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO(
				new BCcgdFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO(),
				buybackRestriction,
				minimalRetentionInMonths,
				maximalMileage,
				totalCarCount,
				iceCarCount,
				levCarCount,
				passengerList,
				commercialList);
	}

	private BCcFinancialApprovalAuthorizationRuleRestrictionEO findVersionRestriction(
			BCcFinancialApprovalAuthorizationRuleVersionEO aFinancialApprovalAuthorizationRuleVersionEO,
			BCnFinancialApprovalAuthorizationRuleRestrictionType aRestrictionType) {

		if (aFinancialApprovalAuthorizationRuleVersionEO == null) {
			return null;
		}

		return aFinancialApprovalAuthorizationRuleVersionEO.getFinancialApprovalAuthorizationRuleRestrictionCollection().stream()
				.filter(e -> aRestrictionType.equals(e.getRestrictionType()))
				.findFirst()
				.orElse(null);
	}

	private BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO resolveIntegerRestrictionOTO(
			BCcFinancialApprovalAuthorizationRuleVersionEO aFinancialApprovalAuthorizationRuleVersionEO,
			BCnFinancialApprovalAuthorizationRuleRestrictionType aRestrictionType) {

		BCcFinancialApprovalAuthorizationRuleRestrictionEO restrictionEO = findVersionRestriction(
				aFinancialApprovalAuthorizationRuleVersionEO,
				aRestrictionType);

		return financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleIntegerRestrictionOTO(
				new BCcgdFinancialApprovalAuthorizationRuleIntegerRestrictionOTO(),
				AVAILABLE_OPERATOR_MAP.get(aRestrictionType),
				restrictionEO);
	}

	private BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO resolveBigDecimalRestrictionOTO(
			BCcFinancialApprovalAuthorizationRuleVersionEO aFinancialApprovalAuthorizationRuleVersionEO,
			BCnFinancialApprovalAuthorizationRuleRestrictionType aRestrictionType) {

		BCcFinancialApprovalAuthorizationRuleRestrictionEO restrictionEO = findVersionRestriction(
				aFinancialApprovalAuthorizationRuleVersionEO,
				aRestrictionType);

		return financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO(
				new BCcgdFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO(),
				AVAILABLE_OPERATOR_MAP.get(aRestrictionType),
				restrictionEO,
				resolveRestrictionBigDecimalMinValue(aRestrictionType),
				resolveRestrictionBigDecimalMaxValue(aRestrictionType));
	}

	private BigDecimal resolveRestrictionBigDecimalMinValue(BCnFinancialApprovalAuthorizationRuleRestrictionType aRestrictionType) {
		if (BCnFinancialApprovalAuthorizationRuleRestrictionType.GROSS_PROFIT_GAP.equals(aRestrictionType)
				|| BCnFinancialApprovalAuthorizationRuleRestrictionType.GROSS_PROFIT_PER_VEHICLE.equals(aRestrictionType)) {
			return null;
		}
		return BigDecimal.ZERO;
	}

	private BigDecimal resolveRestrictionBigDecimalMaxValue(BCnFinancialApprovalAuthorizationRuleRestrictionType aRestrictionType) {
		return null;
	}

	private List<BCiFinancialApprovalAuthorizationRuleMandantRestrictionOTO> resolveBuybackMandantRestrictionList(
			BCnCarUtilizationType aCarUtilizationType,
			Map<BCnCarUtilizationType, List<BCcMandantEO>> aMandantMap,
			Map<Pair<BCnCarUtilizationType, BCcMandantEO>, BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO> aRestrictionMap) {

		List<BCcMandantEO> mandantList = aMandantMap.getOrDefault(aCarUtilizationType, Collections.emptyList());
		List<BCiFinancialApprovalAuthorizationRuleMandantRestrictionOTO> restrictionList = mandantList.stream().map(aMandantEO -> {
			BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO financialApprovalAuthorizationRuleMandantRestrictionEO = aRestrictionMap.remove(
					Pair.of(aCarUtilizationType, aMandantEO));

			return financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleMandantRestrictionOTO(
					new BCcgdFinancialApprovalAuthorizationRuleMandantRestrictionOTO(),
					aMandantEO,
					resolveRestrictionFieldIdent(aCarUtilizationType, aMandantEO.getMandant()),
					financialApprovalAuthorizationRuleMandantRestrictionEO != null);
		}).collect(Collectors.toList());

		return restrictionList;
	}

	private List<BCiFinancialApprovalAuthorizationRuleMandantRestrictionOTO> resolveBuybackMandantRestrictionList(
			BCnCarUtilizationType aCarUtilizationType,
			Map<BCnCarUtilizationType, List<BCcMandantEO>> aMandantMap,
			List<BCiFinancialApprovalAuthorizationRuleMandantRestrictionITO> aBuybackRestrictionsITO) {

		List<BCcMandantEO> mandantList = aMandantMap.getOrDefault(aCarUtilizationType, Collections.emptyList());

		Map<BCcDataId, BCiFinancialApprovalAuthorizationRuleMandantRestrictionITO> restrictionITOMap = aBuybackRestrictionsITO.stream()
				.collect(Collectors.toMap(BCiFinancialApprovalAuthorizationRuleMandantRestrictionITO::getMandantId, a -> a));

		List<BCiFinancialApprovalAuthorizationRuleMandantRestrictionOTO> restrictionList = mandantList.stream()
				.map(aMandantEO -> {
					BCiFinancialApprovalAuthorizationRuleMandantRestrictionITO financialApprovalAuthorizationRuleBuybackMandantRestrictionITO =
							restrictionITOMap.remove(aMandantEO.getMandantId());

					return financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleMandantRestrictionOTO(
							new BCcgdFinancialApprovalAuthorizationRuleMandantRestrictionOTO(),
							aMandantEO,
							resolveRestrictionFieldIdent(aCarUtilizationType, aMandantEO.getMandant()),
							financialApprovalAuthorizationRuleBuybackMandantRestrictionITO != null);
				}).collect(Collectors.toList());

		return restrictionList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.CREATE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE)
	public BCiFinancialApprovalAuthorizationRuleDetailOTO getFinancialApprovalAuthorizationRuleDetailForNew(
			BCnFinancialApprovalAuthorizationRuleType aAuthorizationRuleType) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcCurrencyEO currencyEO = systemDAO.findCurrencyByIso3Code(BCsCommonDaoConsts.DEFAULT_FINANCIAL_APPROVAL_CURRENCY_ISO3_CODE);

		BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO volumeRestrictions = null;
		BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO gcrvRestrictions = null;
		BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO buybackRestrictions = null;
		if (BCnFinancialApprovalAuthorizationRuleType.VOLUME.equals(aAuthorizationRuleType)) {
			volumeRestrictions = resolveVolumeRestrictions(null, Collections.emptyMap(), Collections.emptyMap());

		}
		else if (BCnFinancialApprovalAuthorizationRuleType.GCRV.equals(aAuthorizationRuleType)) {
			gcrvRestrictions = resolveGcrvRestrictions(null, Collections.emptyMap(), Collections.emptyMap());
		}
		else if (BCnFinancialApprovalAuthorizationRuleType.BUYBACK.equals(aAuthorizationRuleType)) {
			buybackRestrictions = resolveBuybackRestrictions(null, Collections.emptyMap(), Collections.emptyMap());
			BCiFinancialApprovalAuthorizationRuleBooleanRestrictionOTO buybackOTO = buybackRestrictions.getBuyback();
			((BCigdFinancialApprovalAuthorizationRuleBooleanRestrictionOTO) buybackOTO).setRestrictionActive(true);
		}
		else {
			throw new IllegalStateException("Unsupported financial approval authorization rule type [" + aAuthorizationRuleType + "]");
		}

		BCnPermissionLevel modificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel deletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		return financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleDetailOTOForNew(
				new BCcgdFinancialApprovalAuthorizationRuleDetailOTO(),
				aAuthorizationRuleType,
				currencyEO,
				volumeRestrictions,
				gcrvRestrictions,
				buybackRestrictions,
				modificationPermissionLevel,
				deletionPermissionLevel);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.CREATE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE)
	public BCiFinancialApprovalAuthorizationRuleModificationResultOTO createFinancialApprovalAuthorizationRule(
			BCiNewFinancialApprovalAuthorizationRuleITO aNewFinancialApprovalAuthorizationRuleITO, boolean aForceUpdate) {

		BCiFinancialApprovalAuthorizationRuleModificationResultOTO modificationResultOTO = getTransactionalModificationExecutor().executeModification(
				() -> executeFinancialApprovalAuthorizationRuleCreation(
						getSessionUser(),
						aNewFinancialApprovalAuthorizationRuleITO,
						aForceUpdate),
				aModificationResultOTO -> !aModificationResultOTO.isSuccess());

		return modificationResultOTO;
	}

	private BCiFinancialApprovalAuthorizationRuleModificationResultOTO executeFinancialApprovalAuthorizationRuleCreation(
			BCiSessionUser aSessionUser,
			BCiNewFinancialApprovalAuthorizationRuleITO aNewFinancialApprovalAuthorizationRuleITO,
			boolean aForceUpdate) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalCustomerCategoryEO financialApprovalCustomerCategoryEO = financeDAO.getFinancialApprovalCustomerCategory(
				aNewFinancialApprovalAuthorizationRuleITO.getFinancialApprovalCustomerCategoryId(),
				LockMode.NONE);

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		BCcFinancialApprovalAuthorizationRuleEO ruleEO = new BCcFinancialApprovalAuthorizationRuleEO();
		ruleEO.setFinancialApprovalCustomerCategory(financialApprovalCustomerCategoryEO);
		ruleEO.setAuthorizationRuleType(aNewFinancialApprovalAuthorizationRuleITO.getAuthorizationRuleType());
		ruleEO.setAuthorizationLevel(BCnFinancialApprovalAuthorizationLevel.INTERNATIONAL);

		updateRuleData(modificationContext, ruleEO, aNewFinancialApprovalAuthorizationRuleITO);

		BCcFinancialApprovalAuthorizationRuleVersionEO ruleVersionEO = new BCcFinancialApprovalAuthorizationRuleVersionEO();
		ruleVersionEO.setFinancialApprovalAuthorizationRule(ruleEO);
		ruleVersionEO.setAuthorizationRuleState(BCnFinancialApprovalAuthorizationRuleState.ACTIVE);

		updateRuleVersionData(modificationContext, ruleVersionEO, aNewFinancialApprovalAuthorizationRuleITO);

		BCiFinancialApprovalAuthorizationRuleModificationResultOTO modificationResultOTO = resolveFinancialApprovalAuthorizationRuleModificationResult(
				ruleVersionEO,
				aForceUpdate);
		return modificationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.MODIFY_FINANCIAL_APPROVAL_AUTHORIZATION_RULE, paramName = "aChangedFinancialApprovalAuthorizationRuleITO.financialApprovalAuthorizationRuleId")
	public BCiFinancialApprovalAuthorizationRuleModificationResultOTO modifyFinancialApprovalAuthorizationRule(
			BCiChangedFinancialApprovalAuthorizationRuleITO aChangedFinancialApprovalAuthorizationRuleITO, boolean aForceUpdate) {

		Pair<Boolean, BCiFinancialApprovalAuthorizationRuleModificationResultOTO> pair = getTransactionalModificationExecutor().executeModification(
				() -> executeFinancialApprovalAuthorizationRuleModification(
						getSessionUser(),
						aChangedFinancialApprovalAuthorizationRuleITO,
						aForceUpdate),
				aPair -> !aPair.getLeft() || !aPair.getRight().isSuccess());

		return pair.getRight();
	}

	private Pair<Boolean, BCiFinancialApprovalAuthorizationRuleModificationResultOTO> executeFinancialApprovalAuthorizationRuleModification(
			BCiSessionUser aSessionUser,
			BCiChangedFinancialApprovalAuthorizationRuleITO aChangedFinancialApprovalAuthorizationRuleITO,
			boolean aForceUpdate) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalAuthorizationRuleEO ruleEO = financeDAO.getFinancialApprovalAuthorizationRule(
				aChangedFinancialApprovalAuthorizationRuleITO.getFinancialApprovalAuthorizationRuleId(),
				LockMode.PESSIMISTIC_WRITE);

		ruleEO.setChangeTimestamp(aChangedFinancialApprovalAuthorizationRuleITO.getChangeTimestamp());

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		boolean dataChanged = updateRuleData(modificationContext, ruleEO, aChangedFinancialApprovalAuthorizationRuleITO);

		BCcDataId ruleVersionId = financialApprovalCoreService.resolveModifiableFinancialApprovalRuleVersion(
				modificationContext,
				ruleEO.getFinancialApprovalAuthorizationRuleId());

		BCcFinancialApprovalAuthorizationRuleVersionEO ruleVersionEO = financeDAO.getFinancialApprovalAuthorizationRuleVersion(
				ruleVersionId,
				LockMode.NONE);
		dataChanged = updateRuleVersionData(modificationContext, ruleVersionEO, aChangedFinancialApprovalAuthorizationRuleITO) || dataChanged;

		BCiFinancialApprovalAuthorizationRuleModificationResultOTO modificationResultOTO = resolveFinancialApprovalAuthorizationRuleModificationResult(
				ruleVersionEO,
				aForceUpdate);
		return Pair.of(dataChanged, modificationResultOTO);
	}

	private BCiFinancialApprovalAuthorizationRuleModificationResultOTO resolveFinancialApprovalAuthorizationRuleModificationResult(
			BCcFinancialApprovalAuthorizationRuleVersionEO aRuleVersionEO, boolean aForceUpdate) {

		BCcFinancialApprovalAuthorizationRuleEO ruleEO = aRuleVersionEO.getFinancialApprovalAuthorizationRule();
		List<BCiFinancialApprovalCoreService.BCiFinancialApprovalRuleOverlappingRestriction> overlappingRestrictionList = financialApprovalCoreService.validateFinancialApprovalAuthorizationRuleOverlapping(
				aRuleVersionEO.getFinancialApprovalAuthorizationRule().getFinancialApprovalAuthorizationRuleId());

		boolean isObsolete = !overlappingRestrictionList.isEmpty();
		boolean success = !isObsolete || aForceUpdate;

		BCigdMessageOTO messageOTO = null;
		List<BCiFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO> overlappingRestrictionTOList = resolveRuleOverlappingRestrictionList(
				overlappingRestrictionList);
		if (!success) {
			String overlappingRuleNames = overlappingRestrictionList.stream().flatMap(e -> e.getOverlappingRuleNameList().stream())
					.distinct()
					.sorted(Comparator.naturalOrder())
					.collect(Collectors.joining(","));
			messageOTO = financialApprovalAuthorizationRuleTOHelper.fillMessageOTO(
					new BCcgdMessageOTO(),
					BCnMessageType.WARNING,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.FACADE_FINANCEAPPROVALAUTHORIZATIONRULE_OVERLAPPINGRULE,
							overlappingRuleNames));
		}

		BCigdFinancialApprovalAuthorizationRuleModificationResultOTO modificationResultOTO = financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleModificationResultOTO(
				new BCcgdFinancialApprovalAuthorizationRuleModificationResultOTO(),
				ruleEO,
				overlappingRestrictionTOList,
				success,
				messageOTO);

		return modificationResultOTO;
	}

	private boolean updateRuleData(
			BCcDataModificationContext aModificationContext,
			BCcFinancialApprovalAuthorizationRuleEO aRuleEO,
			BCiFinancialApprovalAuthorizationRuleITO aRuleITO) {

		String authorizationRuleName = aRuleITO.getAuthorizationRuleName();

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCsFacadeValidationUtils.validateDuplicity(
				aRuleEO,
				authorizationRuleName,
				(aValue) -> financeDAO.getFinancialApprovalAuthorizationRuleList(authorizationRuleName),
				BCrgPSAFSBundle.FINANCIALAPPROVALRULE_FACADE_FINANCIALAPPROVALRULEALREADYEX,
				authorizationRuleName);

		boolean dataChanged = updateValue(
				authorizationRuleName,
				aRuleEO.getAuthorizationRuleName(),
				aRuleEO::setAuthorizationRuleName,
				false);

		if (aRuleEO.getDataId() == null || dataChanged) {
			aRuleEO.setChangedAt(aModificationContext.getModificationDate());
			aRuleEO.setChangedBy(aModificationContext.getModificationUser());
		}

		if (aRuleEO.getDataId() == null) {
			aRuleEO.setCreatedAt(aModificationContext.getModificationDate());
			aRuleEO.setCreatedBy(aModificationContext.getModificationUser());

			financeDAO.insertFinancialApprovalAuthorizationRule(aRuleEO);
		}

		return dataChanged;
	}

	private boolean updateRuleVersionData(
			BCcDataModificationContext aModificationContext,
			BCcFinancialApprovalAuthorizationRuleVersionEO aRuleVersionEO,
			BCiFinancialApprovalAuthorizationRuleITO aRuleITO) {

		BCcFinancialApprovalAuthorizationRuleEO ruleEO = aRuleVersionEO.getFinancialApprovalAuthorizationRule();
		BCnFinancialApprovalAuthorizationRuleType ruleType = ruleEO.getAuthorizationRuleType();

		BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsITO volumeRestrictionsITO = aRuleITO.getVolumeRestrictions();
		BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsITO gcrvRestrictionsITO = aRuleITO.getGcrvRestrictions();
		BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsITO buybackRestrictionsITO = aRuleITO.getBuybackRestrictions();

		List<BCcFinancialApprovalAuthorizationRuleRestrictionData> ruleRestrictionDataList = new ArrayList<>();
		Map<Pair<BCcDataId, BCnCarUtilizationType>, BCcFinancialApprovalAuthorizationRuleRestrictionData> mandantRestrictionDataMap = new HashMap<>();
		if (BCnFinancialApprovalAuthorizationRuleType.VOLUME.equals(ruleType)) {
			if (volumeRestrictionsITO == null) {
				throw new IllegalArgumentException("Volume restrictions data are mandatory!");
			}
			if (gcrvRestrictionsITO != null || buybackRestrictionsITO != null) {
				throw new IllegalArgumentException("Only data for volume can be not null");
			}

			volumeRestrictionsITO.getCommercialCarMandantRestrictionList().forEach(e -> appendAndNormalizeRuleRestrictionData(
					mandantRestrictionDataMap,
					e,
					BCnCarUtilizationType.COMMERCIAL_CAR,
					BCnFinancialApprovalAuthorizationRuleRestrictionType.TOTAL_CAR_COUNT,
					aRestrictionITO -> aRestrictionITO,
					BCcFinancialApprovalAuthorizationRuleRestrictionData::new));
			volumeRestrictionsITO.getPassengerCarMandantRestrictionList().forEach(e -> appendAndNormalizeRuleRestrictionData(
					mandantRestrictionDataMap,
					e,
					BCnCarUtilizationType.PASSENGER_CAR,
					BCnFinancialApprovalAuthorizationRuleRestrictionType.TOTAL_CAR_COUNT,
					aRestrictionITO -> aRestrictionITO,
					BCcFinancialApprovalAuthorizationRuleRestrictionData::new));

		}
		else if (BCnFinancialApprovalAuthorizationRuleType.GCRV.equals(ruleType)) {
			if (gcrvRestrictionsITO == null) {
				throw new IllegalArgumentException("GCRV data are mandatory!");
			}
			if (volumeRestrictionsITO != null || buybackRestrictionsITO != null) {
				throw new IllegalArgumentException("Only data for GCRV can be not null");
			}

			appendAndNormalizeRuleRestrictionData(
					ruleRestrictionDataList,
					gcrvRestrictionsITO.getGcrvAmountRestriction(),
					BCnFinancialApprovalAuthorizationRuleRestrictionType.GROSS_PROFIT_PER_VEHICLE,
					BCcFinancialApprovalAuthorizationRuleRestrictionData::new);
			appendAndNormalizeRuleRestrictionData(
					ruleRestrictionDataList,
					gcrvRestrictionsITO.getGcrvPercentageRestriction(),
					BCnFinancialApprovalAuthorizationRuleRestrictionType.GROSS_PROFIT_RATIO,
					BCcFinancialApprovalAuthorizationRuleRestrictionData::new);
			appendAndNormalizeRuleRestrictionData(
					ruleRestrictionDataList,
					gcrvRestrictionsITO.getGcrvGapRestriction(),
					BCnFinancialApprovalAuthorizationRuleRestrictionType.GROSS_PROFIT_GAP,
					BCcFinancialApprovalAuthorizationRuleRestrictionData::new);

			gcrvRestrictionsITO.getCommercialCarMandantRestrictionList().forEach(e -> appendAndNormalizeRuleRestrictionData(
					mandantRestrictionDataMap,
					e,
					BCnCarUtilizationType.COMMERCIAL_CAR));
			gcrvRestrictionsITO.getPassengerCarMandantRestrictionList().forEach(e -> appendAndNormalizeRuleRestrictionData(
					mandantRestrictionDataMap,
					e,
					BCnCarUtilizationType.PASSENGER_CAR));
		}
		else if (BCnFinancialApprovalAuthorizationRuleType.BUYBACK.equals(ruleType)) {
			if (buybackRestrictionsITO == null) {
				throw new IllegalArgumentException("Buyback restrictions data are mandatory!");
			}
			if (volumeRestrictionsITO != null || gcrvRestrictionsITO != null) {
				throw new IllegalArgumentException("Only data for buyback can be not null");
			}
			appendAndNormalizeRuleRestrictionData(
					ruleRestrictionDataList,
					buybackRestrictionsITO.getBuyback(),
					BCnFinancialApprovalAuthorizationRuleRestrictionType.BUYBACK
			);
			appendAndNormalizeRuleRestrictionData(
					ruleRestrictionDataList,
					buybackRestrictionsITO.getMinimalRetentionInMonths(),
					BCnFinancialApprovalAuthorizationRuleRestrictionType.MINIMAL_RETENTION,
					BCcFinancialApprovalAuthorizationRuleRestrictionData::new);
			appendAndNormalizeRuleRestrictionData(
					ruleRestrictionDataList,
					buybackRestrictionsITO.getMaximalMileage(),
					BCnFinancialApprovalAuthorizationRuleRestrictionType.MAXIMAL_MILEAGE,
					BCcFinancialApprovalAuthorizationRuleRestrictionData::new);
			appendAndNormalizeRuleRestrictionData(
					ruleRestrictionDataList,
					buybackRestrictionsITO.getTotalCarCount(),
					BCnFinancialApprovalAuthorizationRuleRestrictionType.TOTAL_CAR_COUNT,
					BCcFinancialApprovalAuthorizationRuleRestrictionData::new);
			appendAndNormalizeRuleRestrictionData(
					ruleRestrictionDataList,
					buybackRestrictionsITO.getIceCarCount(),
					BCnFinancialApprovalAuthorizationRuleRestrictionType.ICE_CAR_COUNT,
					BCcFinancialApprovalAuthorizationRuleRestrictionData::new);
			appendAndNormalizeRuleRestrictionData(
					ruleRestrictionDataList,
					buybackRestrictionsITO.getLevCarCount(),
					BCnFinancialApprovalAuthorizationRuleRestrictionType.LEV_CAR_COUNT,
					BCcFinancialApprovalAuthorizationRuleRestrictionData::new);

			buybackRestrictionsITO.getCommercialCarMandantRestrictionList().forEach(e -> appendAndNormalizeRuleRestrictionData(
					mandantRestrictionDataMap,
					e,
					BCnCarUtilizationType.COMMERCIAL_CAR,
					null,
					null,
					null));
			buybackRestrictionsITO.getPassengerCarMandantRestrictionList().forEach(e -> appendAndNormalizeRuleRestrictionData(
					mandantRestrictionDataMap,
					e,
					BCnCarUtilizationType.PASSENGER_CAR,
					null,
					null,
					null));
		}
		else {
			throw new IllegalStateException("Unsupported financial approval authorization rule type [" + ruleType + "]");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		boolean dataChanged = updateValue(
				aRuleITO.getFinancingType(),
				aRuleVersionEO.getFinancingType(),
				aRuleVersionEO::setFinancingType,
				false);
		dataChanged = updateValue(
				aRuleITO.getAuthorizationRuleState(),
				aRuleVersionEO.getAuthorizationRuleState(),
				aRuleVersionEO::setAuthorizationRuleState,
				dataChanged);
		dataChanged = updateValue(
				aRuleITO.getDescription(),
				aRuleVersionEO.getDescription(),
				aRuleVersionEO::setDescription,
				dataChanged);

		if (aRuleVersionEO.getDataId() == null) {
			aRuleVersionEO.setCreatedAt(aModificationContext.getModificationDate());
			aRuleVersionEO.setCreatedBy(aModificationContext.getModificationUser());

			aRuleVersionEO.setChangedAt(aModificationContext.getModificationDate());
			aRuleVersionEO.setChangedBy(aModificationContext.getModificationUser());

			financeDAO.insertFinancialApprovalAuthorizationRuleVersion(aRuleVersionEO);
		}

		Map<BCcDataId, BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO> marketRestrictionMap = aRuleVersionEO.getFinancialApprovalAuthorizationRuleMarketRestrictionCollection().stream()
				.collect(Collectors.toMap(BCiMarketDependentEO::getMarketId, e -> e));

		if (aRuleITO.getMarketIdList().isEmpty()) {
			throw new IllegalArgumentException("No market defined!");
		}

		Set<BCcMarketEO> marketSet = new HashSet<>();
		for (BCcDataId marketId : aRuleITO.getMarketIdList()) {
			BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO marketRestrictionEO = marketRestrictionMap.remove(marketId);
			if (marketRestrictionEO == null) {
				dataChanged = true;

				BCcMarketEO marketEO = systemDAO.getMarket(marketId);

				marketRestrictionEO = new BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO();
				marketRestrictionEO.setFinancialApprovalAuthorizationRuleVersion(aRuleVersionEO);
				marketRestrictionEO.setMarket(marketEO);

				financeDAO.insertFinancialApprovalAuthorizationRuleMarketRestriction(marketRestrictionEO);

				if (!marketEO.isFinancialApprovalSupported()) {
					throw new IllegalArgumentException("Market is not supported [" + marketEO.getMarketId() + "]!");
				}
			}
			marketSet.add(marketRestrictionEO.getMarket());
		}
		if (!marketRestrictionMap.isEmpty()) {
			dataChanged = true;
		}
		marketRestrictionMap.values().forEach(financeDAO::deleteFinancialApprovalAuthorizationRuleMarketRestriction);

		dataChanged = updateRuleAuthorizationData(
				aRuleVersionEO,
				null,
				aRuleVersionEO.getFinancialApprovalAuthorizationRuleRestrictionCollection(),
				ruleRestrictionDataList) || dataChanged;

		if (mandantRestrictionDataMap.isEmpty()) {
			throw new IllegalArgumentException("No mandant defined!");
		}

		Map<BCnCarUtilizationType, List<BCcMandantEO>> carUtilizationTypeListMap = resolveCarUtilizationMandantMap(marketSet);
		Map<Pair<BCcDataId, BCnCarUtilizationType>, BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO> mandantRestrictionMap = aRuleVersionEO.getFinancialApprovalAuthorizationRuleMandantRestrictionCollection().stream()
				.collect(Collectors.toMap(e -> Pair.of(e.getMandant().getMandantId(), e.getCarUtilizationType()), e -> e));
		for (Map.Entry<Pair<BCcDataId, BCnCarUtilizationType>, BCcFinancialApprovalAuthorizationRuleRestrictionData> entry : mandantRestrictionDataMap.entrySet()) {
			Pair<BCcDataId, BCnCarUtilizationType> key = entry.getKey();

			BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO mandantRestrictionEO = mandantRestrictionMap.remove(key);
			if (mandantRestrictionEO == null) {
				dataChanged = true;

				BCnCarUtilizationType carUtilizationType = key.getRight();
				BCcDataId mandantId = key.getLeft();

				BCcMandantEO mandantEO = systemDAO.getMandant(mandantId);

				List<BCcMandantEO> availableMandantList = carUtilizationTypeListMap.get(carUtilizationType);
				if (availableMandantList == null || !availableMandantList.contains(mandantEO)) {
					throw new IllegalArgumentException(
							"Mandant/utilization is not supported [" + mandantEO.getMandantId() + "/" + carUtilizationType + "]!");
				}

				mandantRestrictionEO = new BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO();
				mandantRestrictionEO.setFinancialApprovalAuthorizationRuleVersion(aRuleVersionEO);
				mandantRestrictionEO.setMandant(mandantEO);
				mandantRestrictionEO.setCarUtilizationType(carUtilizationType);

				financeDAO.insertFinancialApprovalAuthorizationRuleMandantRestriction(mandantRestrictionEO);
			}

			dataChanged = updateRuleAuthorizationData(
					null,
					mandantRestrictionEO,
					mandantRestrictionEO.getFinancialApprovalAuthorizationRuleRestrictionCollection(),
					entry.getValue() != null ? List.of(entry.getValue()) : Collections.emptyList()) || dataChanged;
		}

		if (!mandantRestrictionMap.isEmpty()) {
			dataChanged = true;
		}
		mandantRestrictionMap.values().forEach(financeDAO::deleteFinancialApprovalAuthorizationRuleMandantRestriction);

		if (dataChanged) {
			aRuleVersionEO.setChangedBy(aModificationContext.getModificationUser());
			aRuleVersionEO.setChangedAt(aModificationContext.getModificationDate());
		}
		aRuleVersionEO.getFinancialApprovalAuthorizationRule().setCurrentFinancialApprovalAuthorizationRuleVersion(aRuleVersionEO);

		return dataChanged;
	}

	private boolean updateRuleAuthorizationData(
			BCcFinancialApprovalAuthorizationRuleVersionEO aRuleVersionEO,
			BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO aRuleMandantRestrictionEO,
			Collection<BCcFinancialApprovalAuthorizationRuleRestrictionEO> aRuleRestrictionCollection,
			List<BCcFinancialApprovalAuthorizationRuleRestrictionData> aRuleRestrictionDataList) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		boolean dataChanged = false;
		Map<BCnFinancialApprovalAuthorizationRuleRestrictionType, BCcFinancialApprovalAuthorizationRuleRestrictionEO> restrictionMap = aRuleRestrictionCollection.stream()
				.collect(Collectors.toMap(BCcFinancialApprovalAuthorizationRuleRestrictionEO::getRestrictionType, e -> e));
		for (BCcFinancialApprovalAuthorizationRuleRestrictionData ruleRestrictionData : aRuleRestrictionDataList) {
			BCcFinancialApprovalAuthorizationRuleRestrictionEO ruleRestrictionEO = restrictionMap.remove(ruleRestrictionData.getRestrictionType());
			if (ruleRestrictionEO == null) {
				ruleRestrictionEO = new BCcFinancialApprovalAuthorizationRuleRestrictionEO();
				ruleRestrictionEO.setFinancialApprovalAuthorizationRuleVersion(aRuleVersionEO);
				ruleRestrictionEO.setRestrictionType(ruleRestrictionData.getRestrictionType());
				ruleRestrictionEO.setFinancialApprovalAuthorizationRuleMandantRestriction(aRuleMandantRestrictionEO);
			}

			dataChanged = updateValue(
					ruleRestrictionData.getOperator(),
					ruleRestrictionEO.getOperator(),
					ruleRestrictionEO::setOperator,
					dataChanged);
			dataChanged = updateValue(
					ruleRestrictionData.getIntegerValue(),
					ruleRestrictionEO.getIntegerValue(),
					ruleRestrictionEO::setIntegerValue,
					dataChanged);
			dataChanged = updateValue(
					ruleRestrictionData.getDecimalValue(),
					ruleRestrictionEO.getDecimalValue(),
					ruleRestrictionEO::setDecimalValue,
					dataChanged);
			dataChanged = updateValue(
					ruleRestrictionData.getStringValue(),
					ruleRestrictionEO.getStringValue(),
					ruleRestrictionEO::setStringValue,
					dataChanged);
			dataChanged = updateValue(
					ruleRestrictionData.getLogicalValue(),
					ruleRestrictionEO.getLogicalValue(),
					ruleRestrictionEO::setLogicalValue,
					dataChanged);

			if (ruleRestrictionEO.getFinancialApprovalAuthorizationRuleRestrictionId() == null) {
				financeDAO.insertFinancialApprovalAuthorizationRuleRestriction(ruleRestrictionEO);
			}

		}
		if (!restrictionMap.isEmpty()) {
			dataChanged = true;
		}
		restrictionMap.values().forEach(financeDAO::deleteFinancialApprovalAuthorizationRuleRestriction);
		return dataChanged;
	}

	private <T extends BCiFinancialApprovalAuthorizationRuleComparableRestrictionITO<?>> void appendAndNormalizeRuleRestrictionData(
			List<BCcFinancialApprovalAuthorizationRuleRestrictionData> aRuleRestrictionDataList,
			T aRestrictionITO,
			BCnFinancialApprovalAuthorizationRuleRestrictionType aRestrictionType,
			BiFunction<T, BCnFinancialApprovalAuthorizationRuleRestrictionType, BCcFinancialApprovalAuthorizationRuleRestrictionData> aFactoryFunction) {

		if (aRestrictionITO == null) {
			return;
		}

		List<BCnComparisonOperator> comparatorList = AVAILABLE_OPERATOR_MAP.get(aRestrictionType);
		if (comparatorList == null || !comparatorList.contains(aRestrictionITO.getOperator())) {
			throw new IllegalArgumentException("Invalid operator for [" + aRestrictionType + "] - [" + aRestrictionITO.getOperator() + "]!");
		}

		BCcFinancialApprovalAuthorizationRuleRestrictionData restrictionData = aFactoryFunction.apply(aRestrictionITO, aRestrictionType);
		aRuleRestrictionDataList.add(restrictionData);
	}

	private void appendAndNormalizeRuleRestrictionData(
			List<BCcFinancialApprovalAuthorizationRuleRestrictionData> aRuleRestrictionDataList,
			BCiFinancialApprovalAuthorizationRuleBooleanRestrictionITO aRestrictionITO,
			BCnFinancialApprovalAuthorizationRuleRestrictionType aRestrictionType) {

		if (aRestrictionITO == null) {
			return;
		}
		aRuleRestrictionDataList.add(new BCcFinancialApprovalAuthorizationRuleRestrictionData(aRestrictionITO, aRestrictionType));
	}

	private <T extends BCiFinancialApprovalAuthorizationRuleMandantRestrictionITO> void appendAndNormalizeRuleRestrictionData(
			Map<Pair<BCcDataId, BCnCarUtilizationType>, BCcFinancialApprovalAuthorizationRuleRestrictionData> aMandantRestrictionDataMap,
			T aRestrictionITO,
			BCnCarUtilizationType aCarUtilizationType,
			BCnFinancialApprovalAuthorizationRuleRestrictionType aRestrictionType,
			Function<T, BCiFinancialApprovalAuthorizationRuleComparableRestrictionITO<?>> aRestrictionResolver,
			BiFunction<T, BCnFinancialApprovalAuthorizationRuleRestrictionType, BCcFinancialApprovalAuthorizationRuleRestrictionData> aFactoryFunction) {

		Pair<BCcDataId, BCnCarUtilizationType> pair = Pair.of(
				aRestrictionITO.getMandantId(),
				aCarUtilizationType);

		BCcFinancialApprovalAuthorizationRuleRestrictionData restrictionData = null;
		if (aRestrictionResolver != null) {
			BCiFinancialApprovalAuthorizationRuleComparableRestrictionITO<?> comparableRestrictionITO = aRestrictionResolver.apply(aRestrictionITO);

			List<BCnComparisonOperator> comparatorList = AVAILABLE_OPERATOR_MAP.get(aRestrictionType);
			if (comparatorList == null || !comparatorList.contains(comparableRestrictionITO.getOperator())) {
				throw new IllegalArgumentException(
						"Invalid operator for [" + aRestrictionType + "] - [" + comparableRestrictionITO.getOperator() + "]!");
			}
			restrictionData = aFactoryFunction.apply(aRestrictionITO, aRestrictionType);
		}

		aMandantRestrictionDataMap.put(pair, restrictionData);
	}

	private void appendAndNormalizeRuleRestrictionData(
			Map<Pair<BCcDataId, BCnCarUtilizationType>, BCcFinancialApprovalAuthorizationRuleRestrictionData> aMandantRestrictionDataMap,
			BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionITO aRestrictionITO,
			BCnCarUtilizationType aCarUtilizationType) {

		Pair<BCcDataId, BCnCarUtilizationType> pair = Pair.of(
				aRestrictionITO.getMandantId(),
				aCarUtilizationType);

		BCnFinancialApprovalAuthorizationRuleGcrvMandantRestrictionType restrictionType = aRestrictionITO.getRestrictionType();
		if (!AVAILABLE_GCRV_MANDANT_RESTRICTION_TYPE_LIST.contains(restrictionType)) {
			throw new BCxLocalizableException(BCsLocalizator.getText(
					BCrgPSAFSBundle.FACADE_FINANCEAPPROVALAUTHORIZATIONRULE_NOTSUPPORTEDGCRVRES,
					BCsLocalizator.getText(restrictionType.getLocalizationKey())));
		}

		if (BCnFinancialApprovalAuthorizationRuleGcrvMandantRestrictionType.ALL.equals(restrictionType)) {
			aMandantRestrictionDataMap.put(pair, null);
		}
		else {
			aMandantRestrictionDataMap.put(pair, new BCcFinancialApprovalAuthorizationRuleRestrictionData(aRestrictionITO));
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiFinancialApprovalAuthorizationRuleValidationResultOTO validateFinancialApprovalAuthorizationRuleAttributes(
			BCcDataId aFinancialApprovalAuthorizationRuleId,
			BCnFinancialApprovalAuthorizationRuleType aAuthorizationRuleType,
			List<BCcDataId> aMarketIdList,
			BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsITO aVolumeRestrictionsITO,
			BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsITO aGcrvRestrictionsITO,
			BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsITO aBuybackRestrictionsITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		/* HPTASK marketa.jarkovska 13.07.2022 12:05 aFinancialApprovalAuthorizationRuleId validate? */

		List<BCcMarketEO> marketList = systemDAO.getMarketList(aMarketIdList, null, null, null, false);
		Map<BCnCarUtilizationType, List<BCcMandantEO>> carUtilizationTypeListMap = resolveCarUtilizationMandantMap(marketList);

		BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO volumeRestrictions = null;
		BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO gcrvRestrictions = null;
		BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO buybackRestrictions = null;
		if (BCnFinancialApprovalAuthorizationRuleType.VOLUME.equals(aAuthorizationRuleType)) {

			if (aVolumeRestrictionsITO == null) {
				throw new IllegalStateException("Volume restriction can not be null!");
			}

			List<BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO> passengerList = resolveVolumeMandantRestrictionList(
					BCnCarUtilizationType.PASSENGER_CAR,
					carUtilizationTypeListMap,
					aVolumeRestrictionsITO.getPassengerCarMandantRestrictionList());
			List<BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO> commercialList = resolveVolumeMandantRestrictionList(
					BCnCarUtilizationType.COMMERCIAL_CAR,
					carUtilizationTypeListMap,
					aVolumeRestrictionsITO.getCommercialCarMandantRestrictionList());
			volumeRestrictions = financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO(
					new BCcgdFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO(),
					passengerList,
					commercialList);
		}
		else if (BCnFinancialApprovalAuthorizationRuleType.GCRV.equals(aAuthorizationRuleType)) {

			if (aGcrvRestrictionsITO == null) {
				throw new IllegalStateException("Gcrv restriction can not be null!");
			}

			BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO gcrvAmountRestriction = financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO(
					new BCcgdFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO(),
					AVAILABLE_OPERATOR_MAP.get(BCnFinancialApprovalAuthorizationRuleRestrictionType.GROSS_PROFIT_PER_VEHICLE),
					aGcrvRestrictionsITO.getGcrvAmountRestriction(),
					resolveRestrictionBigDecimalMinValue(BCnFinancialApprovalAuthorizationRuleRestrictionType.GROSS_PROFIT_PER_VEHICLE),
					resolveRestrictionBigDecimalMaxValue(BCnFinancialApprovalAuthorizationRuleRestrictionType.GROSS_PROFIT_PER_VEHICLE));

			BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO gcrvPercentageRestriction = financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO(
					new BCcgdFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO(),
					AVAILABLE_OPERATOR_MAP.get(BCnFinancialApprovalAuthorizationRuleRestrictionType.GROSS_PROFIT_RATIO),
					aGcrvRestrictionsITO.getGcrvPercentageRestriction(),
					resolveRestrictionBigDecimalMinValue(BCnFinancialApprovalAuthorizationRuleRestrictionType.GROSS_PROFIT_RATIO),
					resolveRestrictionBigDecimalMaxValue(BCnFinancialApprovalAuthorizationRuleRestrictionType.GROSS_PROFIT_RATIO));

			BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO gcrvGapRestriction = financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO(
					new BCcgdFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO(),
					AVAILABLE_OPERATOR_MAP.get(BCnFinancialApprovalAuthorizationRuleRestrictionType.GROSS_PROFIT_GAP),
					aGcrvRestrictionsITO.getGcrvGapRestriction(),
					resolveRestrictionBigDecimalMinValue(BCnFinancialApprovalAuthorizationRuleRestrictionType.GROSS_PROFIT_GAP),
					resolveRestrictionBigDecimalMaxValue(BCnFinancialApprovalAuthorizationRuleRestrictionType.GROSS_PROFIT_GAP));

			List<BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO> passengerList = resolveGcrvMandantRestrictionList(
					BCnCarUtilizationType.PASSENGER_CAR,
					carUtilizationTypeListMap,
					aGcrvRestrictionsITO.getPassengerCarMandantRestrictionList());

			List<BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO> commercialList = resolveGcrvMandantRestrictionList(
					BCnCarUtilizationType.COMMERCIAL_CAR,
					carUtilizationTypeListMap,
					aGcrvRestrictionsITO.getCommercialCarMandantRestrictionList());

			gcrvRestrictions = financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO(
					new BCcgdFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO(),
					gcrvAmountRestriction,
					gcrvPercentageRestriction,
					gcrvGapRestriction,
					passengerList,
					commercialList);
		}
		else if (BCnFinancialApprovalAuthorizationRuleType.BUYBACK.equals(aAuthorizationRuleType)) {

			if (aBuybackRestrictionsITO == null) {
				throw new IllegalStateException("Buyback restriction can not be null!");
			}

			BCiFinancialApprovalAuthorizationRuleBooleanRestrictionOTO buybackRestriction = financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleBooleanRestrictionOTO(
					new BCcgdFinancialApprovalAuthorizationRuleBooleanRestrictionOTO(),
					aBuybackRestrictionsITO.getBuyback());
			BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO minimalRetentionInMonthsRestriction = financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleIntegerRestrictionOTO(
					new BCcgdFinancialApprovalAuthorizationRuleIntegerRestrictionOTO(),
					AVAILABLE_OPERATOR_MAP.get(BCnFinancialApprovalAuthorizationRuleRestrictionType.MINIMAL_RETENTION),
					aBuybackRestrictionsITO.getMinimalRetentionInMonths());
			BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO maximalMileageRestriction = financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleIntegerRestrictionOTO(
					new BCcgdFinancialApprovalAuthorizationRuleIntegerRestrictionOTO(),
					AVAILABLE_OPERATOR_MAP.get(BCnFinancialApprovalAuthorizationRuleRestrictionType.MAXIMAL_MILEAGE),
					aBuybackRestrictionsITO.getMaximalMileage());
			BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO totalCarCountRestriction = financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleIntegerRestrictionOTO(
					new BCcgdFinancialApprovalAuthorizationRuleIntegerRestrictionOTO(),
					AVAILABLE_OPERATOR_MAP.get(BCnFinancialApprovalAuthorizationRuleRestrictionType.TOTAL_CAR_COUNT),
					aBuybackRestrictionsITO.getTotalCarCount());
			BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO iceCarCountRestriction = financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleIntegerRestrictionOTO(
					new BCcgdFinancialApprovalAuthorizationRuleIntegerRestrictionOTO(),
					AVAILABLE_OPERATOR_MAP.get(BCnFinancialApprovalAuthorizationRuleRestrictionType.ICE_CAR_COUNT),
					aBuybackRestrictionsITO.getIceCarCount());
			BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO levCarCountRestriction = financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleIntegerRestrictionOTO(
					new BCcgdFinancialApprovalAuthorizationRuleIntegerRestrictionOTO(),
					AVAILABLE_OPERATOR_MAP.get(BCnFinancialApprovalAuthorizationRuleRestrictionType.LEV_CAR_COUNT),
					aBuybackRestrictionsITO.getLevCarCount());

			List<BCiFinancialApprovalAuthorizationRuleMandantRestrictionOTO> passengerList = resolveBuybackMandantRestrictionList(
					BCnCarUtilizationType.PASSENGER_CAR,
					carUtilizationTypeListMap,
					aBuybackRestrictionsITO.getPassengerCarMandantRestrictionList());

			List<BCiFinancialApprovalAuthorizationRuleMandantRestrictionOTO> commercialList = resolveBuybackMandantRestrictionList(
					BCnCarUtilizationType.COMMERCIAL_CAR,
					carUtilizationTypeListMap,
					aBuybackRestrictionsITO.getCommercialCarMandantRestrictionList());

			buybackRestrictions = financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO(
					new BCcgdFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO(),
					buybackRestriction,
					minimalRetentionInMonthsRestriction,
					maximalMileageRestriction,
					totalCarCountRestriction,
					iceCarCountRestriction,
					levCarCountRestriction,
					passengerList,
					commercialList);
		}
		else {
			throw new IllegalStateException("Unsupported financial approval authorization rule type [" + aAuthorizationRuleType + "]");
		}

		return financialApprovalAuthorizationRuleTOHelper.fillFinancialApprovalAuthorizationRuleValidationResultOTO(
				new BCcgdFinancialApprovalAuthorizationRuleValidationResultOTO(),
				volumeRestrictions,
				gcrvRestrictions,
				buybackRestrictions);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.DELETE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE, paramName = FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ID_PARAM_NAME)
	@EntityLock(entityClass = 	BCcFinancialApprovalAuthorizationRuleEO.class, idParamName= FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ID_PARAM_NAME)
	public void deleteFinancialApprovalAuthorizationRule(BCcDataId aFinancialApprovalAuthorizationRuleId, Long aChangeTimestamp) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		BCcFinancialApprovalAuthorizationRuleEO financialApprovalAuthorizationRuleEO = financeDAO.getFinancialApprovalAuthorizationRule(
				aFinancialApprovalAuthorizationRuleId,
				LockMode.PESSIMISTIC_WRITE);

		financialApprovalAuthorizationRuleEO.setChangeTimestamp(aChangeTimestamp);
		financeDAO.deleteFinancialApprovalAuthorizationRule(financialApprovalAuthorizationRuleEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFinancialApprovalCustomerCategoryList() {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		List<BCcFinancialApprovalCustomerCategoryEO> financialApprovalCustomerCategoryList = financeDAO.getFinancialApprovalCustomerCategoryList(
				null,
				null);
		return financialApprovalCustomerCategoryList.stream()
				.map(financialApprovalCustomerCategoryEO -> financialApprovalAuthorizationRuleTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						financialApprovalCustomerCategoryEO.getFinancialApprovalCustomerCategoryId(),
						financialApprovalCustomerCategoryEO.getCustomerCategoryName()))
				.collect(Collectors.toList());

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList() {
		BCiGeneralMarketMandantSecurityCondition financialApprovalAuthorizationRuleSecurityCondition = financeSecurityResolver.resolveFinancialApprovalAuthorizationRuleSecurityCondition(
				getSessionUser(),
				false,
				true);

		List<BCiKeyValueOTO<BCcDataId, String>> marketList = systemTOResolver.getAvailableMarketKeyValueList(
				financialApprovalAuthorizationRuleSecurityCondition.getMarketMandantCondition(),
				true);
		return marketList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterFinancialApprovalCustomerCategoryNameList() {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		List<BCcFinancialApprovalCustomerCategoryEO> financialApprovalCustomerCategoryList = financeDAO.getFinancialApprovalCustomerCategoryList(
				null,
				null);

		List<BCiKeyValueOTO<String, String>> keyValueList = financialApprovalCustomerCategoryList.stream()
				.map(e -> financialApprovalAuthorizationRuleTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getCustomerCategoryName(),
						e.getCustomerCategoryName()))
				.collect(Collectors.toList());
		return keyValueList;
	}

	private static class BCcFinancialApprovalAuthorizationRuleRestrictionData {

		private final BCnFinancialApprovalAuthorizationRuleRestrictionType restrictionType;
		private final BCnFinancialApprovalAuthorizationRuleOperator operator;
		private final Integer integerValue;
		private final BigDecimal decimalValue;
		private final String stringValue;
		private final Boolean logicalValue;

		private BCcFinancialApprovalAuthorizationRuleRestrictionData(
				BCiFinancialApprovalAuthorizationRuleIntegerRestrictionITO aIntegerRestrictionITO,
				BCnFinancialApprovalAuthorizationRuleRestrictionType aRestrictionType) {

			restrictionType = aRestrictionType;
			operator = BCnFinancialApprovalAuthorizationRuleOperator.resolveOperator(aIntegerRestrictionITO.getOperator());
			integerValue = aIntegerRestrictionITO.getValue();
			decimalValue = null;
			stringValue = null;
			logicalValue = null;
		}

		private BCcFinancialApprovalAuthorizationRuleRestrictionData(
				BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO aBigDecimalRestrictionITO,
				BCnFinancialApprovalAuthorizationRuleRestrictionType aRestrictionType) {

			restrictionType = aRestrictionType;
			operator = BCnFinancialApprovalAuthorizationRuleOperator.resolveOperator(aBigDecimalRestrictionITO.getOperator());
			integerValue = null;
			decimalValue = aBigDecimalRestrictionITO.getValue();
			stringValue = null;
			logicalValue = null;
		}

		private BCcFinancialApprovalAuthorizationRuleRestrictionData(
				BCiFinancialApprovalAuthorizationRuleBooleanRestrictionITO aBooleanRestrictionITO,
				BCnFinancialApprovalAuthorizationRuleRestrictionType aRestrictionType) {

			restrictionType = aRestrictionType;
			operator = BCnFinancialApprovalAuthorizationRuleOperator.EQUALS;
			integerValue = null;
			decimalValue = null;
			stringValue = null;
			logicalValue = aBooleanRestrictionITO.getValue();
		}

		BCcFinancialApprovalAuthorizationRuleRestrictionData(BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionITO aGcrvMandantRestrictionITO) {
			restrictionType = BCnFinancialApprovalAuthorizationRuleRestrictionType.CAR_MODEL;
			operator = BCnFinancialApprovalAuthorizationRuleGcrvMandantRestrictionType.INCLUDE.equals(aGcrvMandantRestrictionITO.getRestrictionType())
					? BCnFinancialApprovalAuthorizationRuleOperator.INCLUDE
					: BCnFinancialApprovalAuthorizationRuleOperator.EXCLUDE;
			integerValue = null;
			decimalValue = null;
			stringValue = aGcrvMandantRestrictionITO.getRestrictionDescription();
			logicalValue = null;
		}

		public BCnFinancialApprovalAuthorizationRuleRestrictionType getRestrictionType() {
			return restrictionType;
		}

		public BCnFinancialApprovalAuthorizationRuleOperator getOperator() {
			return operator;
		}

		public Integer getIntegerValue() {
			return integerValue;
		}

		public BigDecimal getDecimalValue() {
			return decimalValue;
		}

		public String getStringValue() {
			return stringValue;
		}

		public Boolean getLogicalValue() {
			return logicalValue;
		}
	}

	private static final class BCcFinancialApprovalAuthorizationRuleMandantFieldDefinition implements
			BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition {

		private final String fieldIdent;
		private final BCcDataId mandantId;
		private final BCnCarUtilizationType carUtilizationType;

		private BCcFinancialApprovalAuthorizationRuleMandantFieldDefinition(
				String aFieldIdent,
				BCcDataId aMandantId,
				BCnCarUtilizationType aCarUtilizationType) {
			fieldIdent = aFieldIdent;
			mandantId = aMandantId;
			carUtilizationType = aCarUtilizationType;
		}

		@Override
		public String getFieldIdent() {
			return fieldIdent;
		}

		@Override
		public BCcDataId getMandantId() {
			return mandantId;
		}

		@Override
		public BCnCarUtilizationType getCarUtilizationType() {
			return carUtilizationType;
		}

	}
}