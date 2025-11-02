package com.bcpraha.prj.psafs.dal.dao.system;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.querydsl.query.BCcBeanTransformer;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.orm.hibernate.BCsQueryDslDaoUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCiSecurityActionFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.system.BCnDealerBusinessType;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailNotificationEventType;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCcgdUserLoginStatisticsItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiUserLoginStatisticsItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.benefit.BCiBenefitItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.centralaccount.BCiCentralAccountItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.centralaccount.BCigdCentralAccountItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.email.BCiEmailNotificationConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.email.BCiEmailTemplateConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.kamdistrict.BCiKamDistrictItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.paymentterm.BCiPaymentTermLeadTimeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.paymentterm.BCiPaymentTermLeadTimeTypeFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.salesarea.BCiSalesAreaItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.system.BCiMarketMandantSystemConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.system.BCiMarketSystemConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.system.BCiSecurityActionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.system.BCiSecurityActionUserRoleFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.system.BCigdSecurityActionItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCiEntityLocker;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgBonusEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgBonusPaymentTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelSetEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcgContactEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgConsentToPersonalDataProcessingEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerPaymentTermEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerPersonEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerPersonOptInEmailEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerPersonResponsiblePersonEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerSalesAreaEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcgDealerEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcgDealerPersonEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalTypeAuthorizationTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionCarModelTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBenefitEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBenefitHistoryEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelOptionTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelVersionTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolHistoryEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolMassModificationCarModelDiscountReferenceTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolMassModificationCarModelTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolModificationDescriptorTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestCarModelOptionTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestCarModelVersionTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolSolicitationTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcApplicationVersionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcBenefitEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCentralAccountEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCentralAccountProtocolSalesTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCentralAccountSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCountryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailNotificationConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailNotificationEventTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailTemplateConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalRegionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalRegionLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalSalesAreaLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcJobEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLocaleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketCountryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalTypeAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalTypeVersionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeTypeRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcRegionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaRelationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSecurityActionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSecurityActionUserRoleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemMessageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemSharedLockEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTaskEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTaskExecutorEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTaskHazelcastQueueItemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserNumberSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleMarketMandantRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleMarketRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRolePropertiesEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserSessionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserSystemMessageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcZipKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgApplicationVersionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgBenefitEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgCentralAccountEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgCentralAccountProtocolSalesTypeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgCountryEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgCurrencyEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgEmailNotificationConfigurationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgEmailNotificationEventTypeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgEmailTemplateConfigurationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgExternalMarketEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgFinancingTypeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgJobEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgKamDistrictEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgLanguageEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgLocaleEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMandantEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMarketCountryEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMarketEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMarketMandantEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgPaymentTermApprovalAuthorizationGroupEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgPaymentTermApprovalTypeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgPaymentTermLeadTimeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgPaymentTermLeadTimeRestrictionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgPaymentTermLeadTimeTypeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgPaymentTermLeadTimeTypeRestrictionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgRegionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgSalesAreaEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgSalesAreaRelationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgSalutationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgSystemConfigurationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgSystemMessageEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgSystemSharedLockEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgTaskEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgTaskExecutorEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgTaskHazelcastQueueItemEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgUserEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgUserNumberSequenceEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgUserRoleDefinitionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgUserRoleEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgUserRoleMarketMandantRestrictionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgUserRoleMarketRestrictionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgUserSessionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgUserSystemMessageEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgZipKamDistrictEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.Tuple;
import com.querydsl.core.group.GroupBy;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.EntityPathBase;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.SimpleExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcSystemDAO}
 * </p>
 * <p>
 * Description: System DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/1/2020 10:30 AM
 */
@Repository
public class BCcSystemDAO extends BCcCommonDAO implements BCiSystemDAO, BCiEntityLocker {

	@Override
	public <T extends BCcCommonPersistentEO> void lockEntity(Class<T> aEntityClass, BCcDataId aDataId) {
		resolveData(aEntityClass, aDataId, LockMode.PESSIMISTIC_WRITE);
	}

	@Override
	public String getCurrentDatabaseSchemaVersion() {

		String currentDatabaseSchemaVersion = resolveCurrentDatabaseSchemaVersion();
		return currentDatabaseSchemaVersion;
	}

	@Override
	public BCcApplicationVersionEO getApplicationVersion(BCcDataId aApplicationVersionId, LockMode aLockMode) {
		BCcApplicationVersionEO applicationVersionEO = resolveData(BCcApplicationVersionEO.class, aApplicationVersionId, aLockMode);
		return applicationVersionEO;
	}

	@Override
	public BCcApplicationVersionEO findApplicationVersion(String aVersionNumber, LockMode aLockMode) {
		BCcgApplicationVersionEOMetadata metadata = BCcgApplicationVersionEOMetadata.applicationVersion;
		HibernateQuery<BCcApplicationVersionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.versionNumber.eq(aVersionNumber));

		query.setLockMode(metadata, aLockMode);
		BCcApplicationVersionEO applicationVersionEO = findUniqueByQuery(query, false);
		return applicationVersionEO;
	}

	@Override
	public BCcApplicationVersionEO findLastApplicationVersion() {

		BCcgApplicationVersionEOMetadata metadata = BCcgApplicationVersionEOMetadata.applicationVersion;
		HibernateQuery<BCcApplicationVersionEO> query = createDetachedQueryFrom(metadata);

		query.orderBy(metadata.createDate.desc());
		List<BCcApplicationVersionEO> list = findAll(query, null, 1);
		if (!list.isEmpty()) {
			return list.get(0);
		}
		return null;
	}

	@Override
	public BCcApplicationVersionEO insertApplicationVersion(BCcApplicationVersionEO aApplicationVersionEO) {
		BCcApplicationVersionEO applicationVersionEO = insertData(aApplicationVersionEO, true);
		return applicationVersionEO;
	}

	@Override
	public List<BCcApplicationVersionEO> getApplicationVersionList() {
		BCcgApplicationVersionEOMetadata metadata = BCcgApplicationVersionEOMetadata.applicationVersion;
		HibernateQuery<BCcApplicationVersionEO> query = createDetachedQueryFrom(metadata);

		query.orderBy(metadata.createDate.desc());

		List<BCcApplicationVersionEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcSecurityActionEO insertSecurityAction(BCcSecurityActionEO aSecurityActionEO) {
		BCcSecurityActionEO securityActionEO = insertData(aSecurityActionEO, true);
		return securityActionEO;
	}

	@Override
	public BCcSecurityActionUserRoleEO insertSecurityActionUserRole(BCcSecurityActionUserRoleEO aSecurityActionUserRoleEO) {
		BCcSecurityActionUserRoleEO securityActionEO = insertData(aSecurityActionUserRoleEO, true);
		return securityActionEO;
	}

	@Override
	public List<BCiSecurityActionItemOTO> getSecurityActionItemList(
			BCcDataId aApplicationVersionId,
			List<BCiSecurityActionFieldDefinition> aSecurityActionFieldDefinitionList,
			BCiDataFilterITO<?> aDataFilter) {

		BCcSecurityActionForGridQueryBuilder queryBuilder = new BCcSecurityActionForGridQueryBuilder(
				aApplicationVersionId,
				aSecurityActionFieldDefinitionList);
		HibernateQuery<BCiSecurityActionItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);
		List<BCiSecurityActionItemOTO> list = findAll(query, aDataFilter);
		resolveSecurityActionItemList(list, aSecurityActionFieldDefinitionList);
		return list;
	}

	private void resolveSecurityActionItemList(
			List<BCiSecurityActionItemOTO> aSecurityActionItemList, List<BCiSecurityActionFieldDefinition> aSecurityActionFieldDefinitionList) {

		if (aSecurityActionItemList.isEmpty()) {
			return;
		}

		Map<BCcDataId, List<BCiSecurityActionUserRoleFlatItemOTO>> securityActionRestrictionMap;
		Map<BCcDataId, String> baseFieldDefinitionIdentMap;

		if (aSecurityActionFieldDefinitionList == null || aSecurityActionFieldDefinitionList.isEmpty()) {
			securityActionRestrictionMap = Collections.emptyMap();
			baseFieldDefinitionIdentMap = Collections.emptyMap();
		}
		else {

			Set<BCcDataId> securityActionIdSet = aSecurityActionItemList.stream().map(BCiSecurityActionItemOTO::getSecurityActionId).collect(
					Collectors.toSet());

			Set<BCcDataId> userRoleDefinitionIdSet = new HashSet<>();

			baseFieldDefinitionIdentMap = new HashMap<>();

			for (BCiSecurityActionFieldDefinition fieldDefinition : aSecurityActionFieldDefinitionList) {
				userRoleDefinitionIdSet.add(fieldDefinition.getUserRoleDefinitionId());

				baseFieldDefinitionIdentMap.put(fieldDefinition.getUserRoleDefinitionId(), fieldDefinition.getFieldIndent());
			}

			BCcSecurityActionUserRoleForGridQueryBuilder queryBuilder = createSecurityActionUserRoleForGridQueryBuilder(
					securityActionIdSet,
					userRoleDefinitionIdSet);
			HibernateQuery<BCiSecurityActionUserRoleFlatItemOTO> query = queryBuilder.buildQuery(null, null, true, true);
			List<BCiSecurityActionUserRoleFlatItemOTO> list = findAll(query);

			securityActionRestrictionMap = list.stream().collect(Collectors.groupingBy(BCiSecurityActionUserRoleFlatItemOTO::getSecurityActionId));

		}

		for (BCiSecurityActionItemOTO securityActionItemOTO : aSecurityActionItemList) {
			BCcDataId securityActionId = securityActionItemOTO.getSecurityActionId();
			List<BCiSecurityActionUserRoleFlatItemOTO> userRoleValueList = securityActionRestrictionMap.get(securityActionId);

			Map<String, Boolean> restrictionValueMap = new HashMap<>();

			Map<BCcDataId, String> fieldDefinitionIdentMap = new HashMap<>(baseFieldDefinitionIdentMap);

			if (userRoleValueList != null && !userRoleValueList.isEmpty()) {
				for (BCiSecurityActionUserRoleFlatItemOTO securityActionUserRoleItem : userRoleValueList) {
					BCcDataId key = securityActionUserRoleItem.getSecurityActionUserRoleDefinitionId();
					String fieldIdent = fieldDefinitionIdentMap.remove(key);
					if (fieldIdent != null) {
						restrictionValueMap.put(fieldIdent, securityActionUserRoleItem.getIsEnabled());
					}
				}
			}

			for (String fieldIdent : fieldDefinitionIdentMap.values()) {
				restrictionValueMap.put(fieldIdent, null);
			}

			((BCigdSecurityActionItemOTO) securityActionItemOTO).setUserRoleValueMap(restrictionValueMap);
		}
	}

	@Override
	public Long getSecurityActionItemCount(
			BCcDataId aApplicationVersionId,
			List<BCiSecurityActionFieldDefinition> aSecurityActionFieldDefinitionList,
			BCiDataFilterITO<?> aDataFilter) {
		BCcSecurityActionForGridQueryBuilder queryBuilder = new BCcSecurityActionForGridQueryBuilder(
				aApplicationVersionId,
				aSecurityActionFieldDefinitionList);
		HibernateQuery<BCiSecurityActionItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);
		Long count = this.getCount(query);
		return count;
	}

	private BCcSecurityActionUserRoleForGridQueryBuilder createSecurityActionUserRoleForGridQueryBuilder(
			Collection<BCcDataId> aSecurityActionIdCollection, Collection<BCcDataId> aUserRoleDefIdCollection) {

		BCcSecurityActionUserRoleForGridQueryBuilder queryBuilder = new BCcSecurityActionUserRoleForGridQueryBuilder(
				aSecurityActionIdCollection,
				aUserRoleDefIdCollection);

		return queryBuilder;
	}

	@Override
	public BCcMarketEO getMarket(BCcDataId aMarketId) {
		BCcMarketEO marketEO = resolveData(BCcMarketEO.class, aMarketId, LockMode.NONE);
		return marketEO;
	}

	@Override
	public BCcMarketEO getMarket(BCcDataId aMarketId, LockMode aLockMode) {
		BCcMarketEO marketEO = resolveData(BCcMarketEO.class, aMarketId, aLockMode);
		return marketEO;
	}

	@Override
	public BCcMarketEO findMarket(String aMarketCode) {
		BCcgMarketEOMetadata metadata = BCcgMarketEOMetadata.market;
		BCcMarketEO marketEO = findUniqueByPredicates(metadata, false, metadata.marketCode.eq(aMarketCode));
		return marketEO;
	}

	@Override
	public BCcMarketEO getMarketByCountryIso2Code(String aIso2Code) {

		BCcgMarketEOMetadata marketMetadata = BCcgMarketEOMetadata.market;
		HibernateQuery<BCcMarketEO> query = createDetachedQueryFrom(marketMetadata);

		BCcgMarketCountryEOMetadata marketCountryMetadata = BCcgMarketCountryEOMetadata.marketCountry;
		HibernateQuery<BCcMarketCountryEO> subQuery = createDetachedQueryFrom(marketCountryMetadata);

		subQuery.where(marketCountryMetadata.country.iso2Code.equalsIgnoreCase(aIso2Code));
		subQuery.where(marketCountryMetadata.market.eq(marketMetadata));

		query.where(subQuery.exists());

		BCcMarketEO marketEO = findUniqueByQuery(query, true);
		return marketEO;
	}

	@Override
	public BCcMarketEO getMarket(String aMarketCode) {
		BCcgMarketEOMetadata metadata = BCcgMarketEOMetadata.market;
		BCcMarketEO marketEO = findUniqueByPredicates(metadata, true, metadata.marketCode.eq(aMarketCode));
		return marketEO;
	}

	@Override
	public BCcMarketEO getInternationalMarket() {
		BCcgMarketEOMetadata metadata = BCcgMarketEOMetadata.market;
		HibernateQuery<BCcMarketEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.isInternationalMarket.eq(true));

		BCcMarketEO record = findUniqueByQuery(query, true);
		return record;
	}

	@Override
	public List<BCcMarketEO> getMarketList(
			Collection<BCcDataId> aMarketIdCollection,
			Boolean aIsInternationalMarket,
			Boolean aIsProtocolManagementSupported,
			Boolean aIsFinancialApprovalSupported,
			boolean aSortByMarketName) {
		BCcgMarketEOMetadata metadata = BCcgMarketEOMetadata.market;
		HibernateQuery<BCcMarketEO> query = createDetachedQueryFrom(metadata);

		if (aMarketIdCollection != null) {
			query.where(metadata.marketId.in(aMarketIdCollection, false));
		}
		if (aIsInternationalMarket != null) {
			query.where(metadata.isInternationalMarket.eq(aIsInternationalMarket));
		}
		if (aIsProtocolManagementSupported != null) {
			query.where(metadata.isProtocolManagementSupported.eq(aIsProtocolManagementSupported));
		}
		if (aIsFinancialApprovalSupported != null) {
			query.where(metadata.isFinancialApprovalSupported.eq(aIsFinancialApprovalSupported));
		}

		if (aSortByMarketName) {
			query.orderBy(metadata.marketName.desc());
		}

		List<BCcMarketEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCcDataId> getMarketIdList() {
		BCcgMarketEOMetadata metadata = BCcgMarketEOMetadata.market;
		HibernateQuery<BCcDataId> query = createDetachedQueryFrom(metadata);

		List<BCcDataId> list = findAll(query.select(metadata.marketId));
		return list;
	}

	@Override
	public BCcExternalMarketEO findExternalMarket(BCcDataId aExternalSystemId, String aExternalMarketIdent) {
		BCcgExternalMarketEOMetadata metadata = BCcgExternalMarketEOMetadata.externalMarket;
		BCcExternalMarketEO externalMarketEO = findUniqueByPredicates(
				metadata,
				false,
				metadata.externalSystem.externalSystemId.eq(aExternalSystemId),
				metadata.externalDataIdent.eq(aExternalMarketIdent));
		return externalMarketEO;
	}

	@Override
	public BCcMandantEO getMandant(BCcDataId aMandantId) {
		BCcMandantEO mandantEO = resolveData(BCcMandantEO.class, aMandantId, LockMode.NONE);
		return mandantEO;
	}

	@Override
	public BCcMandantEO getMandant(BCnMandant aMandant) {

		BCcgMandantEOMetadata metadata = BCcgMandantEOMetadata.bCcMandantEO1;
		BCcMandantEO mandantEO = findUniqueByPredicates(metadata, true, metadata.mandant.eq(aMandant));

		return mandantEO;
	}

	@Override
	public List<BCcMandantEO> getMandantList(Collection<BCcDataId> aMandantIdCollection) {

		BCcgMandantEOMetadata metadata = BCcgMandantEOMetadata.bCcMandantEO1;
		HibernateQuery<BCcMandantEO> query = createDetachedQueryFrom(metadata);
		if (aMandantIdCollection != null) {
			query.where(metadata.mandantId.in(aMandantIdCollection, false));
		}

		List<BCcMandantEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCcDataId> getMandantIdList(BCcDataId aMarketId) {
		BCcgMandantEOMetadata metadata = BCcgMandantEOMetadata.bCcMandantEO1;
		HibernateQuery<BCcMandantEO> query = createMandantQuery(metadata, aMarketId);

		HibernateQuery<BCcDataId> idQuery = query.select(metadata.mandantId);

		List<BCcDataId> list = findAll(idQuery);
		return list;
	}

	@Override
	public List<BCcMandantEO> getMandantList(BCcDataId aMarketId) {
		BCcgMandantEOMetadata metadata = BCcgMandantEOMetadata.bCcMandantEO1;

		HibernateQuery<BCcMandantEO> query = createMandantQuery(metadata, aMarketId);

		List<BCcMandantEO> list = findAll(query);
		return list;
	}

	private HibernateQuery<BCcMandantEO> createMandantQuery(BCcgMandantEOMetadata aMandantMetadata, BCcDataId aMarketId) {
		HibernateQuery<BCcMandantEO> query = createDetachedQueryFrom(aMandantMetadata);

		if (aMarketId != null) {
			BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
			HibernateQuery<BCcDataId> subQuery = createDetachedQueryFrom(marketMandantMetadata).select(marketMandantMetadata.marketMandantId);

			subQuery.where(marketMandantMetadata.mandant.mandantId.eq(aMandantMetadata.mandantId));
			subQuery.where(marketMandantMetadata.market.marketId.eq(aMarketId));
			query.where(subQuery.exists());
		}

		return query;
	}

	@Override
	public BCcMarketMandantEO findMarketMandant(BCcDataId aMarketId, BCnMandant aMandant) {
		BCcgMarketMandantEOMetadata metadata = BCcgMarketMandantEOMetadata.marketMandant;

		HibernateQuery<BCcMarketMandantEO> query = createDetachedQueryFrom(metadata);
		query.where(metadata.market.marketId.eq(aMarketId));
		query.where(metadata.mandant.mandant.eq(aMandant));

		BCcMarketMandantEO marketMandantEO = findUniqueByQuery(query, false);
		return marketMandantEO;
	}

	@Override
	public BCcMarketMandantEO findMarketMandant(BCcDataId aMarketId, BCcDataId aMandantId) {
		BCcgMarketMandantEOMetadata metadata = BCcgMarketMandantEOMetadata.marketMandant;

		HibernateQuery<BCcMarketMandantEO> query = createDetachedQueryFrom(metadata);
		query.where(metadata.market.marketId.eq(aMarketId));
		query.where(metadata.mandant.mandantId.eq(aMandantId));

		BCcMarketMandantEO marketMandantEO = findUniqueByQuery(query, false);
		return marketMandantEO;
	}

	@Override
	public BCcMarketMandantEO getMarketMandant(BCcDataId aMarketMandantId) {
		BCcMarketMandantEO marketMandantEO = resolveData(BCcMarketMandantEO.class, aMarketMandantId, LockMode.NONE);
		return marketMandantEO;
	}

	@Override
	public BCcMarketMandantEO getMarketMandant(BCcDataId aMarketId, BCcDataId aMandantId) {

		BCcgMarketMandantEOMetadata metadata = BCcgMarketMandantEOMetadata.marketMandant;

		HibernateQuery<BCcMarketMandantEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.market.marketId.eq(aMarketId));
		query.where(metadata.mandant.mandantId.eq(aMandantId));

		BCcMarketMandantEO marketMandantEO = findUniqueByQuery(query, true);
		return marketMandantEO;
	}

	@Override
	public BCcMarketMandantEO getMarketMandant(BCcDataId aMarketId, String aExternalMandantCode) {
		BCcgMarketMandantEOMetadata metadata = BCcgMarketMandantEOMetadata.marketMandant;

		HibernateQuery<BCcMarketMandantEO> query = createDetachedQueryFrom(metadata);
		query.where(metadata.market.marketId.eq(aMarketId));
		query.where(metadata.externalMandantCode.equalsIgnoreCase(aExternalMandantCode));

		BCcMarketMandantEO marketMandantEO = findUniqueByQuery(query, true);
		return marketMandantEO;
	}

	@Override
	public List<BCcMarketMandantEO> getMarketMandantList(
			BCiMarketMandantCondition aMarketMandantCondition,
			Collection<BCcDataId> aExcludedMarketMandantIdCollection) {

		BCcgMarketMandantEOMetadata metadata = BCcgMarketMandantEOMetadata.marketMandant;
		HibernateQuery<BCcMarketMandantEO> query = createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				aMarketMandantCondition,
				metadata.market.marketId,
				metadata.mandant.mandantId,
				metadata.marketMandantId);

		if (aExcludedMarketMandantIdCollection != null && !aExcludedMarketMandantIdCollection.isEmpty()) {
			query.where(metadata.marketMandantId.notIn(aExcludedMarketMandantIdCollection));
		}

		List<BCcMarketMandantEO> marketMandantList = findAll(query);
		return marketMandantList;
	}

	/* Kam district */

	@Override
	public BCcKamDistrictEO getKamDistrict(BCcDataId aKamDistrictId, LockMode aLockMode) {
		BCcKamDistrictEO kamDistrictEO = resolveData(BCcKamDistrictEO.class, aKamDistrictId, aLockMode);
		return kamDistrictEO;
	}

	@Override
	public BCcKamDistrictEO findKamDistrict(BCcDataId aMarketId, String aZipCode) {

		if (aZipCode == null) {
			return null;
		}

		String zipCode = StringUtils.deleteWhitespace(aZipCode);

		BCcgZipKamDistrictEOMetadata metadata = BCcgZipKamDistrictEOMetadata.zipKamDistrict;
		HibernateQuery<BCcZipKamDistrictEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.kamDistrict.market.marketId.eq(aMarketId));

		query.where(Expressions.booleanTemplate("{0} like {1} || '%'", zipCode, metadata.zipRule));

		query.orderBy(metadata.kamDistrict.kamDistrictId.asc());
		query.orderBy(metadata.included.asc());

		List<BCcZipKamDistrictEO> zipSalesAreaList = findAll(query);
		if (zipSalesAreaList.isEmpty()) {
			return null;
		}

		Map<BCcKamDistrictEO, Boolean> kamDistrictMap = new HashMap<>();

		for (BCcZipKamDistrictEO zipKamDistrictEO : zipSalesAreaList) {
			BCcKamDistrictEO kamDistrictEO = zipKamDistrictEO.getKamDistrict();
			Boolean included = kamDistrictMap.get(kamDistrictEO);
			if ((included == null) || !zipKamDistrictEO.isIncluded()) {
				kamDistrictMap.put(kamDistrictEO, zipKamDistrictEO.isIncluded());
			}
		}

		BCcKamDistrictEO foundKamDistrictEO = null;

		for (Map.Entry<BCcKamDistrictEO, Boolean> salesAreaEntry : kamDistrictMap.entrySet()) {
			if (Boolean.TRUE.equals(salesAreaEntry.getValue())) {

				BCcKamDistrictEO kamDistrictEO = salesAreaEntry.getKey();

				if (foundKamDistrictEO == null) {
					foundKamDistrictEO = kamDistrictEO;
				}
				else {
					throw new IllegalStateException("The Zip code " + aZipCode + " is connected to more than one KAM district!");
				}
			}
		}

		return foundKamDistrictEO;
	}

	@Override
	public BCcKamDistrictEO findKamDistrictByName(BCcDataId aMarketId, String aKamDistrictName) {

		BCcgKamDistrictEOMetadata metadata = BCcgKamDistrictEOMetadata.kamDistrict;
		HibernateQuery<BCcKamDistrictEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.market.marketId.eq(aMarketId));
		query.where(metadata.kamDistrictName.eq(aKamDistrictName));

		BCcKamDistrictEO kamDistrictEO = findUniqueByQuery(query, false);
		return kamDistrictEO;
	}

	@Override
	public BCcKamDistrictEO insertKamDistrict(BCcKamDistrictEO aKamDistrictEO) {
		BCcKamDistrictEO kamDistrictEO = insertData(aKamDistrictEO, true);
		return kamDistrictEO;
	}

	@Override
	public void deleteKamDistrict(BCcKamDistrictEO aKamDistrictEO) {
		deleteData(aKamDistrictEO);
	}

	@Override
	public boolean resolveIsKamDistrictReferenced(BCcDataId aKamDistrictId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(Arrays.asList(
						BCcgCustomerEOMetadata.customer,
						BCcgCustomerEOMetadata.customer,
						BCcgProtocolEOMetadata.protocol,
						BCcgProtocolHistoryEOMetadata.protocolHistory,
						BCcgBonusEOMetadata.bonus)),
				new ArrayList<>(Arrays.asList(
						BCcgCustomerEOMetadata.customer.kamDistrict.kamDistrictId,
						BCcgCustomerEOMetadata.customer.preferredKamDistrict.kamDistrictId,
						BCcgProtocolEOMetadata.protocol.kamDistrict.kamDistrictId,
						BCcgProtocolHistoryEOMetadata.protocolHistory.kamDistrict.kamDistrictId,
						BCcgBonusEOMetadata.bonus.kamDistrict.kamDistrictId)),
				aKamDistrictId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public List<BCcKamDistrictEO> getKamDistrictList(
			BCiMarketCondition aMarketCondition,
			BCcDataId aMarketId,
			BCcDataId aUserId,
			Boolean aAssignedToUser,
			String aKamDistrictName,
			String aKamDistrictCode,
			String aSearchPattern,
			Integer aRecordCount) {

		BCcgKamDistrictEOMetadata metadata = BCcgKamDistrictEOMetadata.kamDistrict;
		HibernateQuery<BCcKamDistrictEO> query = createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketCondition(query, aMarketCondition, metadata.market, null);

		if (aMarketId != null) {
			query.where(metadata.market.marketId.eq(aMarketId));
		}

		if (aUserId != null) {
			query.where(metadata.responsibleUser.userId.eq(aUserId));
		}

		if (aAssignedToUser != null) {
			if (aAssignedToUser) {
				query.where(metadata.responsibleUser.isNotNull());
			}
			else {
				query.where(metadata.responsibleUser.isNull());
			}
		}

		if (aKamDistrictName != null) {
			query.where(metadata.kamDistrictName.equalsIgnoreCase(aKamDistrictName));
		}

		if (aKamDistrictCode != null) {
			query.where(metadata.kamDistrictCode.equalsIgnoreCase(aKamDistrictCode));
		}

		if (StringUtils.isNotEmpty(aSearchPattern)) {
			BCcgUserEOMetadata userMetadata = BCcgUserEOMetadata.user;
			query.leftJoin(metadata.responsibleUser, userMetadata);

			query.where((metadata.kamDistrictName.containsIgnoreCase(aSearchPattern))
					.or(userMetadata.firstName.startsWithIgnoreCase(aSearchPattern))
					.or(userMetadata.lastName.startsWithIgnoreCase(aSearchPattern)));
		}

		List<BCcKamDistrictEO> result = findAll(query, null, aRecordCount);
		return result;
	}

	@Override
	public List<BCiKamDistrictItemOTO> getKamDistrictItemList(BCiMarketCondition aMarketCondition, BCiDataFilterITO<?> aDataFilter) {
		BCcKamDistrictForGridQueryBuilder queryBuilder = createKamDistrictForGridQueryBuilder(aMarketCondition);
		HibernateQuery<BCiKamDistrictItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiKamDistrictItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getKamDistrictItemCount(BCiMarketCondition aMarketCondition, BCiDataFilterITO<?> aDataFilter) {
		BCcKamDistrictForGridQueryBuilder queryBuilder = createKamDistrictForGridQueryBuilder(aMarketCondition);
		HibernateQuery<BCiKamDistrictItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcKamDistrictForGridQueryBuilder createKamDistrictForGridQueryBuilder(BCiMarketCondition aMarketCondition) {
		return new BCcKamDistrictForGridQueryBuilder(aMarketCondition);
	}

	@Override
	public BCcSalesAreaEO getSalesArea(BCcDataId aSalesAreaId, LockMode aLockMode) {
		BCcSalesAreaEO salesAreaEO = resolveData(BCcSalesAreaEO.class, aSalesAreaId, aLockMode);
		return salesAreaEO;
	}

	@Override
	public BCcSalesAreaEO findSalesArea(
			BCcDataId aMarketMandantId,
			BCnSalesAreaType aSalesAreaType,
			String aSalesAreaCode) {

		BCcgSalesAreaEOMetadata metadata = BCcgSalesAreaEOMetadata.salesArea;
		HibernateQuery<BCcSalesAreaEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.salesAreaType.eq(aSalesAreaType));
		query.where(metadata.salesAreaCode.eq(aSalesAreaCode));

		BCcSalesAreaEO salesAreaEO = findUniqueByQuery(query, false);
		return salesAreaEO;
	}

	@Override
	public BCcSalesAreaEO insertSalesArea(BCcSalesAreaEO aSalesAreaEO) {
		BCcSalesAreaEO salesAreaEO = insertData(aSalesAreaEO, true);
		return salesAreaEO;
	}

	@Override
	public void deleteSalesArea(BCcSalesAreaEO aSalesAreaEO) {
		deleteData(aSalesAreaEO);
	}

	@Override
	public boolean resolveIsSalesAreaReferenced(BCcDataId aSalesAreaId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(Arrays.asList(
						BCcgDealerEOMetadata.dealer,
						BCcgDealerEOMetadata.dealer,
						BCcgCustomerSalesAreaEOMetadata.customerSalesArea,
						BCcgCustomerSalesAreaEOMetadata.customerSalesArea,
						BCcgProtocolEOMetadata.protocol,
						BCcgProtocolHistoryEOMetadata.protocolHistory,
						BCcgBonusEOMetadata.bonus)),
				new ArrayList<>(Arrays.asList(
						BCcgDealerEOMetadata.dealer.salesArea.salesAreaId,
						BCcgDealerEOMetadata.dealer.preferredSalesArea.salesAreaId,
						BCcgCustomerSalesAreaEOMetadata.customerSalesArea.salesArea.salesAreaId,
						BCcgCustomerSalesAreaEOMetadata.customerSalesArea.preferredSalesArea.salesAreaId,
						BCcgProtocolEOMetadata.protocol.salesArea.salesAreaId,
						BCcgProtocolHistoryEOMetadata.protocolHistory.salesArea.salesAreaId,
						BCcgBonusEOMetadata.bonus.salesArea.salesAreaId)),
				aSalesAreaId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public List<BCcSalesAreaEO> getSalesAreaList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketMandantId,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			Collection<BCnSalesAreaType> aSalesAreaTypeCollection,
			Collection<BCnDealerBusinessType> aBusinessTypeCollection,
			boolean aAssignedToActiveDealers,
			boolean aAssignedToUsers,
			Boolean aAssignedAsSlaveSalesArea,
			Collection<BCnSalesAreaType> aMasterSalesAreaTypeCollection,
			String aSearchPattern,
			Integer aRecordCount) {

		BCcgSalesAreaEOMetadata metadata = BCcgSalesAreaEOMetadata.salesArea;
		HibernateQuery<BCcSalesAreaEO> query = createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketMandantCondition(query, aMarketMandantCondition, metadata.marketMandant, null);

		if (aMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		if (aMarketId != null) {
			query.where(metadata.marketMandant.market.marketId.eq(aMarketId));
		}

		if (aMandantId != null) {
			query.where(metadata.marketMandant.mandant.mandantId.eq(aMandantId));
		}

		if (aSalesAreaTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.salesAreaType, aSalesAreaTypeCollection, false));
		}

		if (aBusinessTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.businessType, aBusinessTypeCollection, false));
		}

		if (aAssignedToActiveDealers) {

			BCcgDealerEOMetadata dealerMetadata = BCcgDealerEOMetadata.dealer;
			HibernateQuery<BCcDealerEO> subQuery = createDetachedQueryFrom(dealerMetadata);

			BCcgSalesAreaEOMetadata salesArea = new BCcgSalesAreaEOMetadata("salesArea");
			BCcgSalesAreaEOMetadata preferredSalesArea = new BCcgSalesAreaEOMetadata("preferredSalesArea");

			subQuery.leftJoin(dealerMetadata.salesArea, salesArea);
			subQuery.leftJoin(dealerMetadata.preferredSalesArea, preferredSalesArea);

			subQuery.select(dealerMetadata.dealerId);

			subQuery.where((salesArea.salesAreaId.eq(metadata.salesAreaId).and(preferredSalesArea.isNull()))
					.or(preferredSalesArea.salesAreaId.eq(metadata.salesAreaId).and(preferredSalesArea.isNotNull())));

			subQuery.where(dealerMetadata.active.eq(true));

			query.where(subQuery.exists());
		}

		if (aAssignedAsSlaveSalesArea != null) {

			BCcgSalesAreaRelationEOMetadata salesAreaRelationMetadata = BCcgSalesAreaRelationEOMetadata.salesAreaRelation;
			HibernateQuery<BCcSalesAreaRelationEO> subQuery = createDetachedQueryFrom(salesAreaRelationMetadata);

			subQuery.where(salesAreaRelationMetadata.slaveSalesArea.salesAreaId.eq(metadata.salesAreaId));
			if (aMasterSalesAreaTypeCollection != null) {
				subQuery.where(BCsQueryPredicateUtils.createInPredicate(
						salesAreaRelationMetadata.masterSalesAreaType,
						aMasterSalesAreaTypeCollection,
						false));
			}

			if (aAssignedAsSlaveSalesArea) {
				query.where(subQuery.exists());
			}
			else {
				query.where(subQuery.notExists());
			}
		}
		else {
			if (aMasterSalesAreaTypeCollection != null) {
				throw new IllegalArgumentException(
						"The master sales area type collection filter makes sense only when the aAssignedAsSlaveSalesArea criterion is defined!");
			}
		}

		if (aAssignedToUsers) {
			query.where(metadata.responsibleUser.isNotNull());
		}

		if (StringUtils.isNotEmpty(aSearchPattern)) {
			BCcgUserEOMetadata userMetadata = BCcgUserEOMetadata.user;
			query.leftJoin(metadata.responsibleUser, userMetadata);

			query.where(metadata.salesAreaName.containsIgnoreCase(aSearchPattern)
					.or(userMetadata.firstName.startsWithIgnoreCase(aSearchPattern))
					.or(userMetadata.lastName.startsWithIgnoreCase(aSearchPattern)));
		}

		query.orderBy(metadata.salesAreaName.asc());

		List<BCcSalesAreaEO> recordList = findAll(query, null, aRecordCount);
		return recordList;
	}

	@Override
	public List<BCcSalesAreaEO> getSalesAreaList(
			List<BCcDataId> aSalesAreaIdCollection,
			Collection<BCcDataId> aMarketMandantIdCollection,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCnSalesAreaType aSalesAreaType,
			String aSalesAreaName,
			String aSalesAreaCode,
			BCcDataId aUserId,
			Boolean aIsDefault) {

		BCcgSalesAreaEOMetadata metadata = BCcgSalesAreaEOMetadata.salesArea;
		HibernateQuery<BCcSalesAreaEO> query = createDetachedQueryFrom(metadata);

		if (aSalesAreaIdCollection != null) {
			query.where(metadata.salesAreaId.in(aSalesAreaIdCollection, false));
		}

		if (aMarketMandantIdCollection != null) {
			query.where(metadata.marketMandant.marketMandantId.in(aMarketMandantIdCollection, false));
		}

		if (aMandantId != null || aMarketId != null) {
			BCcgMarketMandantEOMetadata marketaMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
			query.innerJoin(metadata.marketMandant, marketaMandantMetadata);

			if (aMarketId != null) {
				query.where(marketaMandantMetadata.market.marketId.eq(aMarketId));
			}

			if (aMandantId != null) {
				query.where(marketaMandantMetadata.mandant.mandantId.eq(aMandantId));
			}
		}

		if (aSalesAreaType != null) {
			query.where(metadata.salesAreaType.eq(aSalesAreaType));
		}

		if (aSalesAreaName != null) {
			query.where(metadata.salesAreaName.eq(aSalesAreaName));
		}

		if (aSalesAreaCode != null) {
			query.where(metadata.salesAreaCode.eq(aSalesAreaCode));
		}

		if (aUserId != null) {
			query.where(metadata.responsibleUser.userId.eq(aUserId));
		}

		if (aIsDefault != null) {
			query.where(metadata.isDefault.eq(aIsDefault));
		}

		List<BCcSalesAreaEO> result = findAll(query);
		return result;
	}

	@Override
	public List<BCcSalesAreaEO> getUnassignedSalesAreaList(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCnSalesAreaType aSalesAreaType,
			BCcDataId aUserId) {

		BCcgSalesAreaEOMetadata metadata = BCcgSalesAreaEOMetadata.salesArea;
		HibernateQuery<BCcSalesAreaEO> query = createDetachedQueryFrom(metadata);

		if (aMarketId != null) {
			query.where(metadata.marketMandant.market.marketId.eq(aMarketId));
		}

		if (aMandantId != null) {
			query.where(metadata.marketMandant.mandant.mandantId.eq(aMandantId));
		}

		if (aSalesAreaType != null) {
			query.where(metadata.salesAreaType.eq(aSalesAreaType));
		}

		if (aUserId != null) {
			query.where(metadata.responsibleUser.userId.eq(aUserId).not());
		}
		else {
			query.where(metadata.responsibleUser.isNull());
		}

		query.orderBy(metadata.salesAreaName.asc());

		List<BCcSalesAreaEO> recordList = findAll(query);
		return recordList;
	}

	@Override
	public List<BCiSalesAreaItemOTO> getSalesAreaItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCnSalesAreaType aSalesAreaType,
			BCiDataFilterITO<?> aDataFilter) {
		BCcSalesAreaForGridQueryBuilder queryBuilder = createSalesAreaForGridQueryBuilder(aMarketMandantCondition, aSalesAreaType);
		HibernateQuery<BCiSalesAreaItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiSalesAreaItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getSalesAreaItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCnSalesAreaType aSalesAreaType,
			BCiDataFilterITO<?> aDataFilter) {
		BCcSalesAreaForGridQueryBuilder queryBuilder = createSalesAreaForGridQueryBuilder(aMarketMandantCondition, aSalesAreaType);
		HibernateQuery<BCiSalesAreaItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcSalesAreaForGridQueryBuilder createSalesAreaForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCnSalesAreaType aSalesAreaType) {
		return new BCcSalesAreaForGridQueryBuilder(aMarketMandantCondition, aSalesAreaType);
	}

	@Override
	public BCcSalesAreaRelationEO findSalesAreaRelation(BCcDataId aSlaveSalesAreaId, BCnSalesAreaType aMasterSalesAreaType) {

		BCcgSalesAreaRelationEOMetadata metadata = BCcgSalesAreaRelationEOMetadata.salesAreaRelation;

		HibernateQuery<BCcSalesAreaRelationEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.slaveSalesArea.salesAreaId.eq(aSlaveSalesAreaId));
		query.where(metadata.masterSalesAreaType.eq(aMasterSalesAreaType));

		BCcSalesAreaRelationEO salesAreaRelationEO = findUniqueByQuery(query, false);
		return salesAreaRelationEO;
	}

	@Override
	public BCcSalesAreaRelationEO insertSalesAreaRelation(BCcSalesAreaRelationEO aSalesAreaRelationEO) {
		BCcSalesAreaRelationEO salesAreaRelationEO = insertData(aSalesAreaRelationEO, true);

		BCcSalesAreaEO masterSalesAreaEO = salesAreaRelationEO.getMasterSalesArea();
		masterSalesAreaEO.getSlaveSalesAreaRelationCollection().add(salesAreaRelationEO);

		BCcSalesAreaEO slaveSalesAreaEO = salesAreaRelationEO.getSlaveSalesArea();
		slaveSalesAreaEO.getMasterSalesAreaRelationCollection().add(salesAreaRelationEO);

		return salesAreaRelationEO;
	}

	@Override
	public void deleteSalesAreaRelation(BCcSalesAreaRelationEO aSalesAreaRelationEO) {

		BCcSalesAreaEO masterSalesAreaEO = aSalesAreaRelationEO.getMasterSalesArea();
		masterSalesAreaEO.getSlaveSalesAreaRelationCollection().remove(aSalesAreaRelationEO);

		BCcSalesAreaEO slaveSalesAreaEO = aSalesAreaRelationEO.getSlaveSalesArea();
		slaveSalesAreaEO.getMasterSalesAreaRelationCollection().remove(aSalesAreaRelationEO);

		deleteData(aSalesAreaRelationEO);

	}

	@Override
	public BCcExternalSalesAreaEO insertExternalSalesArea(BCcExternalSalesAreaEO aExternalSalesAreaEO) {
		BCcExternalSalesAreaEO externalSalesAreaEO = insertData(aExternalSalesAreaEO, true);
		externalSalesAreaEO.getSalesArea().getExternalSalesAreaCollection().add(externalSalesAreaEO);
		return externalSalesAreaEO;
	}

	@Override
	public BCcExternalSalesAreaLogEO insertExternalSalesAreaLog(BCcExternalSalesAreaLogEO aExternalSalesAreaLogEO) {
		BCcExternalSalesAreaLogEO externalSalesAreaLogEO = insertData(aExternalSalesAreaLogEO, true);
		externalSalesAreaLogEO.getExternalSalesArea().getExternalLogCollection().add(externalSalesAreaLogEO);

		return externalSalesAreaLogEO;
	}

	@Override
	public BCcRegionEO getRegion(BCcDataId aRegionId) {
		BCcRegionEO regionEO = resolveData(BCcRegionEO.class, aRegionId, LockMode.NONE);
		return regionEO;
	}

	@Override
	public BCcRegionEO findRegion(BCcDataId aMarketMandantId, String aRegionCode) {

		BCcgRegionEOMetadata metadata = BCcgRegionEOMetadata.region;
		HibernateQuery<BCcRegionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.regionCode.eq(aRegionCode));

		BCcRegionEO regionEO = findUniqueByQuery(query, false);
		return regionEO;
	}

	@Override
	public BCcRegionEO findDefaultRegion(BCcDataId aMarketMandantId) {

		BCcgRegionEOMetadata metadata = BCcgRegionEOMetadata.region;
		HibernateQuery<BCcRegionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.isDefault.eq(true));

		BCcRegionEO regionEO = findUniqueByQuery(query, false);
		return regionEO;
	}

	@Override
	public BCcRegionEO insertRegion(BCcRegionEO aRegionEO) {
		BCcRegionEO regionEO = insertData(aRegionEO, true);
		return regionEO;
	}

	@Override
	public List<BCcRegionEO> getRegionList(BCcDataId aMandantId) {

		BCcgRegionEOMetadata metadata = BCcgRegionEOMetadata.region;
		HibernateQuery<BCcRegionEO> query = createDetachedQueryFrom(metadata);

		if (aMandantId != null) {
			query.where(metadata.marketMandant.mandant.mandantId.eq(aMandantId));
		}

		query.orderBy(metadata.regionName.asc());

		List<BCcRegionEO> regionList = findAll(query);
		return regionList;
	}

	@Override
	public BCcExternalRegionEO insertExternalRegion(BCcExternalRegionEO aExternalRegionEO) {
		BCcExternalRegionEO externalRegionEO = insertData(aExternalRegionEO, true);
		aExternalRegionEO.getRegion().getExternalRegionCollection().add(externalRegionEO);
		return externalRegionEO;
	}

	@Override
	public BCcExternalRegionLogEO insertExternalRegionLog(BCcExternalRegionLogEO aExternalRegionLogEO) {
		BCcExternalRegionLogEO externalRegionLogEO = insertData(aExternalRegionLogEO, true);
		externalRegionLogEO.getExternalRegion().getExternalLogCollection().add(externalRegionLogEO);

		return externalRegionLogEO;
	}

	@Override
	public BCcSalutationEO getSalutation(BCcDataId aSalutationId) {
		BCcSalutationEO salutationEO = resolveData(BCcSalutationEO.class, aSalutationId, LockMode.NONE);
		return salutationEO;
	}

	@Override
	public BCcSalutationEO findSalutation(String aSalutationCode) {
		BCcgSalutationEOMetadata metadata = BCcgSalutationEOMetadata.salutation;
		HibernateQuery<BCcSalutationEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.salutationCode.eq(aSalutationCode));

		BCcSalutationEO salutationEO = findUniqueByQuery(query, false);
		return salutationEO;
	}

	@Override
	public List<BCcSalutationEO> getSalutationList() {

		BCcgSalutationEOMetadata metadata = BCcgSalutationEOMetadata.salutation;
		List<BCcSalutationEO> salutationList = findAll(metadata, LockMode.NONE, metadata.salutationName.asc());
		return salutationList;
	}

	@Override
	public BCcJobEO getJob(BCcDataId aJobId) {
		BCcJobEO jobEO = resolveData(BCcJobEO.class, aJobId, LockMode.NONE);
		return jobEO;
	}

	@Override
	public List<BCcJobEO> getJobList(boolean aOnlyDealerJobs) {

		BCcgJobEOMetadata metadata = BCcgJobEOMetadata.job;
		HibernateQuery<BCcJobEO> query = createDetachedQueryFrom(metadata);

		if (aOnlyDealerJobs) {
			query.where(metadata.dealerJob.isTrue());
		}
		query.orderBy(metadata.jobName.asc());

		List<BCcJobEO> jobList = findAll(query);
		return jobList;
	}

	@Override
	public BCcFinancingTypeEO getFinancingType(BCcDataId aFinancingTypeId) {
		BCcFinancingTypeEO financingTypeEO = resolveData(BCcFinancingTypeEO.class, aFinancingTypeId, LockMode.NONE);
		return financingTypeEO;
	}

	@Override
	public List<BCcFinancingTypeEO> getFinancingTypeList() {

		BCcgFinancingTypeEOMetadata metadata = BCcgFinancingTypeEOMetadata.financingType;
		HibernateQuery<BCcFinancingTypeEO> query = createDetachedQueryFrom(metadata);

		query.orderBy(metadata.financingTypeName.asc());

		List<BCcFinancingTypeEO> financingTypeList = findAll(query);
		return financingTypeList;
	}

	@Override
	public BCcBenefitEO getBenefit(BCcDataId aBenefitId, LockMode aLockMode) {
		BCcBenefitEO benefitEO = resolveData(BCcBenefitEO.class, aBenefitId, aLockMode);
		return benefitEO;
	}

	@Override
	public BCcBenefitEO insertBenefit(BCcBenefitEO aBenefitEO) {
		BCcBenefitEO benefitEO = insertData(aBenefitEO, true);
		return benefitEO;
	}

	@Override
	public void deleteBenefit(BCcBenefitEO aBenefitEO) {
		deleteData(aBenefitEO);
	}

	@Override
	public boolean resolveIsBenefitReferenced(BCcDataId aBenefitId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(Arrays.asList(
						BCcgProtocolBenefitEOMetadata.protocolBenefit,
						BCcgProtocolBenefitHistoryEOMetadata.protocolBenefitHistory)),
				new ArrayList<>(Arrays.asList(
						BCcgProtocolBenefitEOMetadata.protocolBenefit.benefit.benefitId,
						BCcgProtocolBenefitHistoryEOMetadata.protocolBenefitHistory.benefit.benefitId)),
				aBenefitId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public List<BCcBenefitEO> getBenefitList(BCcDataId aMarketId, String aBenefitName, String aBenefitCode) {
		BCcgBenefitEOMetadata metadata = BCcgBenefitEOMetadata.benefit;
		HibernateQuery<BCcBenefitEO> query = createDetachedQueryFrom(metadata);

		if (aMarketId != null) {
			query.where(metadata.market.marketId.eq(aMarketId));
		}

		if (aBenefitName != null) {
			query.where(metadata.benefitName.equalsIgnoreCase(aBenefitName));
		}

		if (aBenefitCode != null) {
			query.where(metadata.benefitCode.equalsIgnoreCase(aBenefitCode));
		}

		List<BCcBenefitEO> result = findAll(query);
		return result;
	}

	@Override
	public List<BCiBenefitItemOTO> getBenefitItemList(
			BCiMarketCondition aMarketCondition,
			BCiDataFilterITO<?> aDataFilter) {

		BCcQueryBuilder<BCiBenefitItemOTO> queryBuilder = createBenefitForGridQueryBuilder(aMarketCondition);
		HibernateQuery<BCiBenefitItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiBenefitItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getBenefitItemCount(BCiMarketCondition aMarketCondition, BCiDataFilterITO<?> aDataFilter) {
		BCcQueryBuilder<BCiBenefitItemOTO> queryBuilder = createBenefitForGridQueryBuilder(aMarketCondition);
		HibernateQuery<BCiBenefitItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcQueryBuilder<BCiBenefitItemOTO> createBenefitForGridQueryBuilder(BCiMarketCondition aMarketCondition) {
		return new BCcBenefitForGridQueryBuilder(aMarketCondition);
	}

	@Override
	public BCcUserEO getUser(BCcDataId aUserId, LockMode aLockMode) {
		BCcUserEO userEO = resolveData(BCcUserEO.class, aUserId, aLockMode);
		return userEO;
	}

	@Override
	public BCcUserEO findUser(String aUserIdent, LockMode aLockMode) {

		BCcgUserEOMetadata metadata = BCcgUserEOMetadata.user;
		HibernateQuery<BCcUserEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.userIdent.eq(aUserIdent));
		if (aLockMode != null) {
			query.setLockMode(metadata, aLockMode);
		}
		BCcUserEO userEO = findUniqueByQuery(query, false);

		return userEO;
	}

	@Override
	public BCcUserEO findUserByUsername(String aUsername, boolean aCaseInsensitive) {

		BCcgUserEOMetadata metadata = BCcgUserEOMetadata.user;
		HibernateQuery<BCcUserEO> query = createDetachedQueryFrom(metadata);

		if (aCaseInsensitive) {
			query.where(metadata.username.equalsIgnoreCase(aUsername));
		}
		else {
			query.where(metadata.username.eq(aUsername));
		}

		BCcUserEO userEO = findUniqueByQuery(query, false);

		return userEO;
	}

	@Override
	public BCcUserEO getCreateEntityUser(BCcCommonPersistentEO aCommonPersistentEO) {
		BCcDataId createUserId = aCommonPersistentEO.getCreateUserId();

		return findUserEO(createUserId);
	}

	@Override
	public BCcUserEO getChangeEntityUser(BCcCommonPersistentEO aCommonPersistentEO) {
		BCcDataId changeUserId = aCommonPersistentEO.getChangeUserId();

		return findUserEO(changeUserId);
	}

	private BCcUserEO findUserEO(BCcDataId aUserId) {
		BCcUserEO userEO = null;

		if (aUserId != null) {
			BCcgUserEOMetadata metadata = BCcgUserEOMetadata.user;
			HibernateQuery<BCcUserEO> query = createDetachedQueryFrom(metadata);
			query.where(metadata.userId.eq(aUserId));
			userEO = findUniqueByQuery(query, false);
		}

		return userEO;
	}

	@Override
	public BCcUserEO insertUser(BCcUserEO aUserEO) {
		BCcUserEO userEO = insertData(aUserEO, true);
		return userEO;
	}

	@Override
	public void deleteUser(BCcUserEO aUserEO) {

		List<BCcUserSessionEO> userSessionList = getUserSessionList(aUserEO.getUserId());
		for (BCcUserSessionEO userSessionEO : userSessionList) {
			deleteUserSession(userSessionEO);
		}

		deleteData(aUserEO);
	}

	@Override
	public List<BCcUserEO> getUserList(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			String aSearchPattern,
			boolean aOnlyVisibleUsers,
			BCcDataId aIncludeInvisibleUserId,
			Collection<String> aEmailCollection) {

		List<BCcUserEO> userList = resolveUserList(
				aMarketId,
				aMandantId,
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
				aSearchPattern,
				null,
				aOnlyVisibleUsers,
				aIncludeInvisibleUserId,
				aEmailCollection);
		return userList;
	}

	@Override
	public List<BCcUserEO> getUserList(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsConfidentialDataAccessible,
			Collection<BCnUserRole> aUserRoleCollection,
			Boolean aActive,
			Boolean aUserKamDistrictExist,
			Boolean aUserZmSalesAreaExist,
			Boolean aUserF2mSalesAreaExist,
			Date aUserLoginStartDate,
			Date aUserLoginEndDate,
			BCcDataId[] aExcludedUserIds,
			String aSearchPattern) {

		List<BCcUserEO> userList = resolveUserList(
				aMarketId,
				aMandantId,
				aDealerIds,
				null,
				aIsConfidentialDataAccessible,
				aUserRoleCollection,
				aActive,
				aUserKamDistrictExist,
				aUserZmSalesAreaExist,
				aUserF2mSalesAreaExist,
				aUserLoginStartDate,
				aUserLoginEndDate,
				aSearchPattern,
				aExcludedUserIds,
				true,
				null,
				null);
		return userList;
	}

	@Override
	public List<BCcUserEO> getUserList(Collection<BCcDataId> aUserIdCollection) {

		BCcgUserEOMetadata metadata = BCcgUserEOMetadata.user;
		HibernateQuery<BCcUserEO> query = createDetachedQueryFrom(metadata);

		if (aUserIdCollection != null) {
			query.where(metadata.userId.in(aUserIdCollection, false));
		}

		List<BCcUserEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCcDataId> getUserIdList(BCcDataId aKamDistrictOrSalesAreaMarketId) {

		BCcgUserEOMetadata metadata = BCcgUserEOMetadata.user;
		HibernateQuery<BCcUserEO> query = createDetachedQueryFrom(metadata);

		if (aKamDistrictOrSalesAreaMarketId != null) {
			BCcgKamDistrictEOMetadata kamDistrictMetadata = BCcgKamDistrictEOMetadata.kamDistrict;
			HibernateQuery<BCcDataId> userKamDistrictQuery = createDetachedQueryFrom(kamDistrictMetadata).select(kamDistrictMetadata.kamDistrictId);

			userKamDistrictQuery.where(kamDistrictMetadata.responsibleUser.userId.eq(metadata.userId));
			userKamDistrictQuery.where(kamDistrictMetadata.market.marketId.eq(aKamDistrictOrSalesAreaMarketId));

			BCcgSalesAreaEOMetadata salesAreaMetadata = BCcgSalesAreaEOMetadata.salesArea;

			HibernateQuery<BCcDataId> salesAreaQuery = createDetachedQueryFrom(salesAreaMetadata).select(salesAreaMetadata.salesAreaId);

			salesAreaQuery.where(salesAreaMetadata.responsibleUser.userId.eq(metadata.userId));
			salesAreaQuery.where(salesAreaMetadata.marketMandant.market.marketId.eq(aKamDistrictOrSalesAreaMarketId));

			query.where(userKamDistrictQuery.exists().or(salesAreaQuery.exists()));
		}

		List<BCcDataId> list = findAll(query.select(metadata.userId));

		return list;
	}

	@Override
	public Long getUserCount(
			BCcDataId aMarketId,
			Boolean aIsConfidentialDataAccessible,
			Collection<BCnUserRole> aUserRoleCollection,
			Boolean aActive) {

		BCcgUserEOMetadata metadata = BCcgUserEOMetadata.user;
		HibernateQuery<BCcUserEO> query = createDetachedQueryFrom(metadata);

		appendUserConditions(
				query,
				metadata,
				aMarketId,
				null,
				null,
				null,
				aIsConfidentialDataAccessible,
				aUserRoleCollection,
				aActive,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				true,
				null);

		Long count = this.getCount(query);
		return count;
	}

	/**
	 * Resolves user list
	 *
	 * @param aMarketId Identifier of the market
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers (only the dealer users will be considered)
	 * @param aUserIds Array of user identifiers
	 * @param aIsConfidentialDataAccessible is confidential data accessible
	 * @param aUserRoleCollection the collection of user roles
	 * @param aActive Activity flag filter
	 * @param aUserKamDistrictExist user kam district exist
	 * @param aUserZmSalesAreaExist user sales area exist
	 * @param aUserF2mSalesAreaExist user sales area exist (f2m)
	 * @param aUserLoginStartDate Filter for user login (start date)
	 * @param aUserLoginEndDate Filter for user login (end date)
	 * @param aSearchPattern Search pattern
	 * @param aExcludedUserIds Array of excluded users
	 * @param aOnlyVisibleUsers Indicates whether only visible users are considered
	 * @param aIncludeInvisibleUserId The identifier of the user who is added also if the user is not
	 * 		visible and the flag onlyVisibleUsers is set
	 * @return user list
	 */
	private List<BCcUserEO> resolveUserList(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCcDataId[] aUserIds,
			Boolean aIsConfidentialDataAccessible,
			Collection<BCnUserRole> aUserRoleCollection,
			Boolean aActive,
			Boolean aUserKamDistrictExist,
			Boolean aUserZmSalesAreaExist,
			Boolean aUserF2mSalesAreaExist,
			Date aUserLoginStartDate,
			Date aUserLoginEndDate,
			String aSearchPattern,
			BCcDataId[] aExcludedUserIds,
			boolean aOnlyVisibleUsers,
			BCcDataId aIncludeInvisibleUserId,
			Collection<String> aEmailCollection) {

		BCcgUserEOMetadata metadata = BCcgUserEOMetadata.user;
		HibernateQuery<BCcUserEO> query = createDetachedQueryFrom(metadata);

		appendUserConditions(
				query,
				metadata,
				aMarketId,
				aMandantId,
				aDealerIds,
				aUserIds,
				aIsConfidentialDataAccessible,
				aUserRoleCollection,
				aActive,
				aUserKamDistrictExist,
				aUserZmSalesAreaExist,
				aUserF2mSalesAreaExist,
				aUserLoginStartDate,
				aUserLoginEndDate,
				aSearchPattern,
				aExcludedUserIds,
				aOnlyVisibleUsers,
				aIncludeInvisibleUserId);

		if (aEmailCollection != null) {
			if (aEmailCollection.isEmpty()) {
				query.where(metadata.email.in(aEmailCollection, false));
			}
			else {
				BooleanBuilder booleanBuilder = new BooleanBuilder();
				aEmailCollection.forEach(aEmail -> booleanBuilder.or(metadata.email.equalsIgnoreCase(aEmail)));
				query.where(booleanBuilder.getValue());
			}
		}

		query.orderBy(metadata.lastName.asc());
		query.orderBy(metadata.firstName.asc());

		List<BCcUserEO> locRecordList = findAll(query);
		return locRecordList;

	}

	/**
	 * Appends user conditions
	 *
	 * @param aQuery criteria
	 * @param aMetadata metadata
	 * @param aMarketId Identifier of the market
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers (only the dealer users will be considered)
	 * @param aUserIds Array of user identifiers
	 * @param aIsConfidentialDataAccessible is confidential data accessible
	 * @param aUserRoleCollection the collection of user roles
	 * @param aActive Activity flag filter
	 * @param aUserKamDistrictExist user kam district exist
	 * @param aUserZmSalesAreaExist user sales area exist (zm)
	 * @param aUserF2mSalesAreaExist user sales area exist (f2m)
	 * @param aUserLoginStartDate Filter for user login(s) (start date)
	 * @param aUserLoginEndDate Filter for user login(s) (end date)
	 * @param aSearchPattern Search pattern
	 * @param aExcludedUserIds Array of excluded users
	 * @param aOnlyVisibleUsers Indicates whether only visible users are considered
	 * @param aIncludeInvisibleUserId The identifier of the user who is added also if the user is not
	 */
	private void appendUserConditions(
			HibernateQuery<?> aQuery,
			BCcgUserEOMetadata aMetadata,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCcDataId[] aUserIds,
			Boolean aIsConfidentialDataAccessible,
			Collection<BCnUserRole> aUserRoleCollection,
			Boolean aActive,
			Boolean aUserKamDistrictExist,
			Boolean aUserZmSalesAreaExist,
			Boolean aUserF2mSalesAreaExist, Date aUserLoginStartDate,
			Date aUserLoginEndDate,
			String aSearchPattern,
			BCcDataId[] aExcludedUserIds,
			boolean aOnlyVisibleUsers,
			BCcDataId aIncludeInvisibleUserId) {

		if (aMandantId != null || aMarketId != null || aIsConfidentialDataAccessible != null || aUserRoleCollection != null) {
			appendUserRoleRestriction(aQuery, aMetadata, aMarketId, aMandantId, aIsConfidentialDataAccessible, aUserRoleCollection);
		}

		if ((aDealerIds != null) && (aDealerIds.length > 0)) {

			BCcgDealerPersonEOMetadata dealerPersonMetadata = BCcgDealerPersonEOMetadata.dealerPerson;
			HibernateQuery<BCcDealerPersonEO> dealerPersonQuery = createDetachedQueryFrom(dealerPersonMetadata);

			dealerPersonQuery.select(dealerPersonMetadata.dealerPersonId);

			dealerPersonQuery.where(dealerPersonMetadata.user.userId.eq(aMetadata.userId));
			dealerPersonQuery.where(dealerPersonMetadata.dealer.dealerId.in(aDealerIds));

			aQuery.where(dealerPersonQuery.exists());
		}

		if ((aUserIds != null) && (aUserIds.length > 0)) {
			aQuery.where(aMetadata.userId.in(aUserIds));
		}

		if (aActive != null) {
			aQuery.where(aMetadata.active.eq(aActive));
		}

		if (aUserKamDistrictExist != null) {
			BCcgKamDistrictEOMetadata kamDistrictMetadata = BCcgKamDistrictEOMetadata.kamDistrict;
			HibernateQuery<BCcDataId> kamDistrictQuery = createDetachedQueryFrom(kamDistrictMetadata).select(kamDistrictMetadata.kamDistrictId);

			if (aMarketId != null) {
				kamDistrictQuery.where(kamDistrictMetadata.market.marketId.eq(aMarketId));
			}

			kamDistrictQuery.where(kamDistrictMetadata.responsibleUser.userId.eq(aMetadata.userId));
			aQuery.where(aUserKamDistrictExist ? kamDistrictQuery.exists() : kamDistrictQuery.notExists());
		}

		if (aUserZmSalesAreaExist != null) {
			HibernateQuery<BCcDataId> salesAreaQuery = createUserSalesAreaSubQuery(
					aMetadata.userId,
					aMarketId,
					aMandantId,
					BCnSalesAreaType.ZONE_MANAGER);
			aQuery.where(aUserZmSalesAreaExist ? salesAreaQuery.exists() : salesAreaQuery.notExists());
		}

		if (aUserF2mSalesAreaExist != null) {
			HibernateQuery<BCcDataId> salesAreaQuery = createUserSalesAreaSubQuery(
					aMetadata.userId,
					aMarketId,
					aMandantId,
					BCnSalesAreaType.F2M);
			aQuery.where(aUserF2mSalesAreaExist ? salesAreaQuery.exists() : salesAreaQuery.notExists());
		}

		if ((aUserLoginStartDate != null) || (aUserLoginEndDate != null)) {

			BCcgUserSessionEOMetadata userSessionMetadata = BCcgUserSessionEOMetadata.userSession;
			HibernateQuery<BCcUserSessionEO> userSessionQuery = createDetachedQueryFrom(userSessionMetadata);

			userSessionQuery.select(userSessionMetadata.userSessionId);

			if (aMarketId != null) {
				userSessionQuery.where(userSessionMetadata.market.marketId.eq(aMarketId));
			}

			if (aMandantId != null) {
				userSessionQuery.where(userSessionMetadata.mandant.mandantId.eq(aMandantId).or(userSessionMetadata.mandant.mandantId.isNull()));
			}
			userSessionQuery.where(userSessionMetadata.loginDate.between(aUserLoginStartDate, aUserLoginEndDate));
			userSessionQuery.where(aMetadata.userId.eq(userSessionMetadata.user.userId));

			aQuery.where(userSessionQuery.exists());
		}

		if ((aSearchPattern != null) && (!aSearchPattern.isEmpty())) {
			aQuery.where(aMetadata.firstName.startsWithIgnoreCase(aSearchPattern).or(aMetadata.lastName.startsWithIgnoreCase(aSearchPattern)));
		}

		if ((aExcludedUserIds != null) && (aExcludedUserIds.length > 0)) {
			aQuery.where(aMetadata.userId.notIn(aExcludedUserIds));
		}

		if (aOnlyVisibleUsers) {

			BooleanExpression expression = aMetadata.visible.isTrue();
			if (aIncludeInvisibleUserId != null) {
				expression = expression.or(aMetadata.userId.eq(aIncludeInvisibleUserId));
			}

			aQuery.where(expression);
		}
	}

	private void appendUserRoleRestriction(
			HibernateQuery<?> aQuery,
			BCcgUserEOMetadata aMetadata,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			Boolean aIsConfidentialDataAccessible,
			Collection<BCnUserRole> aUserRoleCollection) {

		BCcgUserRoleEOMetadata userRoleMetadata = BCcgUserRoleEOMetadata.userRole;
		HibernateQuery<BCcUserRoleEO> userRoleQuery = createDetachedQueryFrom(userRoleMetadata);

		userRoleQuery.select(userRoleMetadata.userRoleId);

		userRoleQuery.where(userRoleMetadata.user.userId.eq(aMetadata.userId));

		if (aMarketId != null) {

			BCcgUserRoleMarketRestrictionEOMetadata userRoleMarketRestrictionMetadata = BCcgUserRoleMarketRestrictionEOMetadata.userRoleMarketRestriction;
			HibernateQuery<BCcUserRoleMarketRestrictionEO> userRoleMarketRestrictionQuery = createDetachedQueryFrom(
					userRoleMarketRestrictionMetadata);

			userRoleMarketRestrictionQuery.where(userRoleMarketRestrictionMetadata.userRole.userRoleId.eq(userRoleMetadata.userRoleId));
			userRoleMarketRestrictionQuery.where(userRoleMarketRestrictionMetadata.market.marketId.eq(aMarketId));

			userRoleQuery.where(userRoleMetadata.market.marketId.eq(aMarketId).or(userRoleMarketRestrictionQuery.exists()));

		}

		if (aMandantId != null) {
			if (aMarketId == null) {
				throw new IllegalArgumentException("The mandant restriction is defined without market!");
			}

			//-------------
			BCcgUserRoleMarketRestrictionEOMetadata userRoleMarketRestrictionMetadata1 = new BCcgUserRoleMarketRestrictionEOMetadata("urmr1");
			HibernateQuery<BCcUserRoleMarketRestrictionEO> userRoleMarketRestrictionQuery1 = createDetachedQueryFrom(
					userRoleMarketRestrictionMetadata1);

			userRoleMarketRestrictionQuery1.where(userRoleMarketRestrictionMetadata1.userRole.userRoleId.eq(userRoleMetadata.userRoleId));
			userRoleMarketRestrictionQuery1.where(userRoleMarketRestrictionMetadata1.market.marketId.eq(aMarketId));

			BCcgUserRoleMarketMandantRestrictionEOMetadata userRoleMarketMandantRestrictionMetadata1 = new BCcgUserRoleMarketMandantRestrictionEOMetadata(
					"urmmr1");
			HibernateQuery<BCcUserRoleMarketMandantRestrictionEO> userRoleMarketMandantRestrictionQuery1 = createDetachedQueryFrom(
					userRoleMarketMandantRestrictionMetadata1);

			userRoleMarketMandantRestrictionQuery1.where(userRoleMarketMandantRestrictionMetadata1.userRoleMarketRestriction.userRoleMarketRestrictionId.eq(
					userRoleMarketRestrictionMetadata1.userRoleMarketRestrictionId));
			userRoleMarketMandantRestrictionQuery1.where(userRoleMarketMandantRestrictionMetadata1.mandant.mandantId.eq(aMandantId));

			userRoleMarketRestrictionQuery1.where(userRoleMarketMandantRestrictionQuery1.exists());
			//-------------
			BCcgUserRoleMarketRestrictionEOMetadata userRoleMarketRestrictionMetadata2 = new BCcgUserRoleMarketRestrictionEOMetadata("urmr2");
			HibernateQuery<BCcUserRoleMarketRestrictionEO> userRoleMarketRestrictionQuery2 = createDetachedQueryFrom(
					userRoleMarketRestrictionMetadata2);

			userRoleMarketRestrictionQuery2.where(userRoleMarketRestrictionMetadata2.userRole.userRoleId.eq(userRoleMetadata.userRoleId));
			userRoleMarketRestrictionQuery2.where(userRoleMarketRestrictionMetadata2.market.marketId.eq(aMarketId));

			BCcgUserRoleMarketMandantRestrictionEOMetadata userRoleMarketMandantRestrictionMetadata2 = new BCcgUserRoleMarketMandantRestrictionEOMetadata(
					"urmmr2");
			HibernateQuery<BCcUserRoleMarketMandantRestrictionEO> userRoleMarketMandantRestrictionQuery2 = createDetachedQueryFrom(
					userRoleMarketMandantRestrictionMetadata2);

			userRoleMarketMandantRestrictionQuery2.where(userRoleMarketMandantRestrictionMetadata2.userRoleMarketRestriction.userRoleMarketRestrictionId.eq(
					userRoleMarketRestrictionMetadata2.userRoleMarketRestrictionId));

			userRoleMarketRestrictionQuery2.where(userRoleMarketMandantRestrictionQuery2.notExists());

			userRoleQuery.where(userRoleMetadata.mandant.mandantId.eq(aMandantId)
					.or(userRoleMetadata.mandant.mandantId.isNull().and(userRoleMarketRestrictionQuery1.exists().or(userRoleMarketRestrictionQuery2.exists()))));
		}

		if (aIsConfidentialDataAccessible != null) {
			userRoleQuery.where(userRoleMetadata.isConfidentialDataAccessible.eq(aIsConfidentialDataAccessible));
		}

		if (aUserRoleCollection != null) {
			userRoleQuery.where(BCsQueryPredicateUtils.createInPredicate(
					userRoleMetadata.userRoleDefinition.userRole,
					aUserRoleCollection,
					false));
		}

		aQuery.where(userRoleQuery.exists());
	}

	private HibernateQuery<BCcDataId> createUserSalesAreaSubQuery(
			BCcgDataIdMetadata aUserIdMetadata,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCnSalesAreaType aSalesAreaType) {

		BCcgSalesAreaEOMetadata salesAreaMetadata = BCcgSalesAreaEOMetadata.salesArea;
		HibernateQuery<BCcDataId> salesAreaQuery = createDetachedQueryFrom(salesAreaMetadata).select(salesAreaMetadata.salesAreaId);

		if (aMarketId != null || aMandantId != null) {
			if (aMarketId != null) {
				salesAreaQuery.where(salesAreaMetadata.marketMandant.market.marketId.eq(aMarketId));
			}
			if (aMandantId != null) {
				salesAreaQuery.where(salesAreaMetadata.marketMandant.mandant.mandantId.eq(aMandantId));
			}
		}

		salesAreaQuery.where(salesAreaMetadata.responsibleUser.userId.eq(aUserIdMetadata));
		salesAreaQuery.where(salesAreaMetadata.salesAreaType.eq(aSalesAreaType));

		return salesAreaQuery;
	}

	@Override
	public boolean resolveIsUserReferenced(BCcDataId aUserId) {

		List<EntityPathBase<?>> entityPathBaseList = new ArrayList<>(Arrays.asList(
				BCcgContactEOMetadata.contact, BCcgContactEOMetadata.contact,
				BCcgDealerPersonEOMetadata.dealerPerson,
				BCcgCustomerEOMetadata.customer,
				BCcgCustomerEOMetadata.customer,
				BCcgCustomerEOMetadata.customer,
				BCcgCustomerPersonEOMetadata.customerPerson,
				BCcgCustomerPersonResponsiblePersonEOMetadata.customerPersonResponsiblePerson,
				BCcgConsentToPersonalDataProcessingEOMetadata.consentToPersonalDataProcessing,
				BCcgCustomerPersonOptInEmailEOMetadata.customerPersonOptInEmail,
				BCcgUserSystemMessageEOMetadata.userSystemMessage,
				BCcgCarModelEOMetadata.carModel, BCcgCarModelEOMetadata.carModel,
				BCcgCarModelSetEOMetadata.carModelSet, BCcgCarModelSetEOMetadata.carModelSet));

		List<SimpleExpression<BCcDataId>> primaryKeyFieldList = new ArrayList<>(Arrays.asList(
				BCcgContactEOMetadata.contact.contactCreatedBy.userId,
				BCcgContactEOMetadata.contact.responsibleUser.userId,
				BCcgDealerPersonEOMetadata.dealerPerson.user.userId,
				BCcgCustomerEOMetadata.customer.customerAddressChangedBy.userId,
				BCcgCustomerEOMetadata.customer.customerProfileChangedBy.userId,
				BCcgCustomerEOMetadata.customer.emailChangedBy.userId,
				BCcgCustomerPersonEOMetadata.customerPerson.emailChangedBy.userId,
				BCcgCustomerPersonResponsiblePersonEOMetadata.customerPersonResponsiblePerson.user.userId,
				BCcgConsentToPersonalDataProcessingEOMetadata.consentToPersonalDataProcessing.consentChangedBy.userId,
				BCcgCustomerPersonOptInEmailEOMetadata.customerPersonOptInEmail.sentBy.userId,
				BCcgUserSystemMessageEOMetadata.userSystemMessage.user.userId,
				BCcgCarModelEOMetadata.carModel.createdBy.userId,
				BCcgCarModelEOMetadata.carModel.changedBy.userId,
				BCcgCarModelSetEOMetadata.carModelSet.createdBy.userId,
				BCcgCarModelSetEOMetadata.carModelSet.changedBy.userId));

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				entityPathBaseList,
				primaryKeyFieldList,
				aUserId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public List<BCiUserItemOTO> getUserItemList(BCiDataFilterITO<?> aDataFilter) {

		BCcUserForGridQueryBuilder queryBuilder = createUserForGridQueryBuilder();
		HibernateQuery<BCiUserItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiUserItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getUserItemCount(BCiDataFilterITO<?> aDataFilter) {

		BCcUserForGridQueryBuilder queryBuilder = createUserForGridQueryBuilder();
		HibernateQuery<BCiUserItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);
		return count;
	}

	private BCcUserForGridQueryBuilder createUserForGridQueryBuilder() {
		return new BCcUserForGridQueryBuilder();
	}

	@Override
	public BCcUserNumberSequenceEO findOrCreateUserNumberSequence() {

		BCcUserNumberSequenceEO resultEO = findOrCreateNumberSequence(
				BCcgUserNumberSequenceEOMetadata.userNumberSequence,
				null,
				() -> {
					Integer initialUserNumber = 1;

					BCcUserNumberSequenceEO userNumberSequenceEO = new BCcUserNumberSequenceEO();
					userNumberSequenceEO.setNextUserNumber(initialUserNumber);
					userNumberSequenceEO = insertData(userNumberSequenceEO, true);

					return userNumberSequenceEO;
				});

		return resultEO;
	}

	@Override
	public BCcUserRoleDefinitionEO getUserRoleDefinition(BCnUserRole aUserRole) {

		BCcgUserRoleDefinitionEOMetadata metadata = BCcgUserRoleDefinitionEOMetadata.userRoleDefinition;
		HibernateQuery<BCcUserRoleDefinitionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.userRole.eq(aUserRole));

		BCcUserRoleDefinitionEO userRoleDefinitionEO = findUniqueByQuery(query, true);
		return userRoleDefinitionEO;
	}

	@Override
	public BCcUserRoleDefinitionEO getUserRoleDefinition(String aExternalUserRoleCode) {
		BCcgUserRoleDefinitionEOMetadata metadata = BCcgUserRoleDefinitionEOMetadata.userRoleDefinition;
		HibernateQuery<BCcUserRoleDefinitionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalUserRoleCode.equalsIgnoreCase(aExternalUserRoleCode));

		BCcUserRoleDefinitionEO userRoleDefinitionEO = findUniqueByQuery(query, true);
		return userRoleDefinitionEO;
	}

	@Override
	public List<BCcUserRoleDefinitionEO> getUserRoleDefinitionList(Boolean aIsExternalUserRoleCodeEmpty) {

		BCcgUserRoleDefinitionEOMetadata metadata = BCcgUserRoleDefinitionEOMetadata.userRoleDefinition;
		HibernateQuery<BCcUserRoleDefinitionEO> query = createDetachedQueryFrom(metadata);

		if (aIsExternalUserRoleCodeEmpty != null) {
			if (aIsExternalUserRoleCodeEmpty) {
				query.where(metadata.externalUserRoleCode.isEmpty());
			}
			else {
				query.where(metadata.externalUserRoleCode.isNotEmpty());
			}
		}

		query.orderBy(metadata.userRoleName.asc());

		List<BCcUserRoleDefinitionEO> userRoleDefinitionList = findAll(query);

		return userRoleDefinitionList;
	}

	@Override
	public BCcUserRoleEO findUserRole(BCcDataId aUserId, BCcDataId aMandantId) {

		BCcgUserRoleEOMetadata metadata = BCcgUserRoleEOMetadata.userRole;
		HibernateQuery<BCcUserRoleEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.user.userId.eq(aUserId));
		query.where(metadata.mandant.mandantId.eq(aMandantId));

		BCcUserRoleEO userRoleEO = findUniqueByQuery(query, false);

		return userRoleEO;
	}

	@Override
	public BCcUserRoleEO getUserRole(BCcDataId aUserRoleId, LockMode aLockMode) {
		BCcUserRoleEO userRoleEO = resolveData(BCcUserRoleEO.class, aUserRoleId, aLockMode);
		return userRoleEO;
	}

	@Override
	public BCcUserRoleEO insertUserRole(BCcUserRoleEO aUserRoleEO) {
		BCcUserRoleEO userRoleEO = insertData(aUserRoleEO, true);
		userRoleEO.getUser().getUserRoleCollection().add(userRoleEO);
		return userRoleEO;
	}

	@Override
	public void deleteUserRole(BCcUserRoleEO aUserRoleEO) {
		BCcUserEO userEO = aUserRoleEO.getUser();
		userEO.getUserRoleCollection().remove(aUserRoleEO);

		deleteData(aUserRoleEO);
	}

	@Override
	public Map<BCcUserEO, List<BCcUserRoleEO>> getUserRoleMap(Collection<BCcDataId> aUserIdList, BCcDataId aMarketId) {
		BCcgUserRoleEOMetadata metadata = BCcgUserRoleEOMetadata.userRole;
		HibernateQuery<BCcUserRoleEO> query = createDetachedQueryFrom(metadata);

		if (aUserIdList != null) {
			query.where(metadata.user.userId.in(aUserIdList, false));
		}
		if (aMarketId != null) {
			query.where(metadata.market.marketId.eq(aMarketId));
		}
		List<Tuple> tupleList = findAll(query.select(Projections.tuple(metadata.user, metadata)));

		Map<BCcUserEO, List<BCcUserRoleEO>> resultMap = tupleList.stream()
				.collect(Collectors.groupingBy(
						tuple -> tuple.get(metadata.user),
						Collectors.mapping(tuple -> tuple.get(metadata), Collectors.toList())));

		return resultMap;
	}

	@Override
	public BCcUserRolePropertiesEO insertUserRoleProperties(BCcUserRolePropertiesEO aUserRolePropertiesEO) {
		BCcUserRolePropertiesEO userRolePropertiesEO = insertData(aUserRolePropertiesEO, true);
		userRolePropertiesEO.getUserRole().getUserRolePropertiesCollection().add(userRolePropertiesEO);

		return userRolePropertiesEO;
	}

	@Override
	public BCcUserRoleMarketRestrictionEO insertUserRoleMarketRestriction(BCcUserRoleMarketRestrictionEO aUserRoleMarketRestrictionEO) {
		BCcUserRoleMarketRestrictionEO userRoleMarketRestrictionEO = insertData(aUserRoleMarketRestrictionEO, true);
		userRoleMarketRestrictionEO.getUserRole().getUserRoleMarketRestrictionCollection().add(userRoleMarketRestrictionEO);
		return userRoleMarketRestrictionEO;
	}

	@Override
	public void deleteUserRoleMarketRestriction(BCcUserRoleMarketRestrictionEO aUserRoleMarketRestrictionEO) {
		aUserRoleMarketRestrictionEO.getUserRole().getUserRoleMarketRestrictionCollection().remove(aUserRoleMarketRestrictionEO);
		deleteData(aUserRoleMarketRestrictionEO);
	}

	@Override
	public BCcUserRoleMarketMandantRestrictionEO insertUserRoleMarketMandantRestriction(BCcUserRoleMarketMandantRestrictionEO aUserRoleMarketMandantRestrictionEO) {
		BCcUserRoleMarketMandantRestrictionEO userRoleMarketMandantRestrictionEO = insertData(aUserRoleMarketMandantRestrictionEO, true);
		userRoleMarketMandantRestrictionEO.getUserRoleMarketRestriction().getUserRoleMarketMandantRestrictionCollection().add(
				userRoleMarketMandantRestrictionEO);
		return userRoleMarketMandantRestrictionEO;
	}

	@Override
	public void deleteUserRoleMarketMandantRestriction(BCcUserRoleMarketMandantRestrictionEO aUserRoleMarketMandantRestrictionEO) {
		aUserRoleMarketMandantRestrictionEO.getUserRoleMarketRestriction().getUserRoleMarketMandantRestrictionCollection().remove(
				aUserRoleMarketMandantRestrictionEO);
		deleteData(aUserRoleMarketMandantRestrictionEO);
	}

	@Override
	public BCcUserSessionEO findUserSession(BCcDataId aUserSessionId) {

		BCcgUserSessionEOMetadata metadata = BCcgUserSessionEOMetadata.userSession;
		HibernateQuery<BCcUserSessionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.userSessionId.eq(aUserSessionId));

		BCcUserSessionEO userSessionEO = findUniqueByQuery(query, false);
		return userSessionEO;
	}

	@Override
	public BCcUserSessionEO getUserSession(BCcDataId aUserSessionId, LockMode aLockMode) {
		BCcUserSessionEO userSessionEO = resolveData(BCcUserSessionEO.class, aUserSessionId, aLockMode);
		return userSessionEO;
	}

	@Override
	public BCcUserSessionEO insertUserSession(BCcUserSessionEO aUserSessionEO) {
		BCcUserSessionEO userSessionEO = insertData(aUserSessionEO, true);
		return userSessionEO;
	}

	@Override
	public void deleteUserSession(BCcUserSessionEO aUserSessionEO) {
		deleteData(aUserSessionEO);
	}

	@Override
	public List<BCcUserSessionEO> getUserSessionList(BCcDataId aUserId) {

		BCcgUserSessionEOMetadata metadata = BCcgUserSessionEOMetadata.userSession;
		HibernateQuery<BCcUserSessionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.user.userId.eq(aUserId));

		List<BCcUserSessionEO> userSessionList = findAll(query);
		return userSessionList;
	}

	@Override
	public Map<BCcDataId, Date> getLatestUserLoginMap(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Collection<BCnUserRole> aUserRoleCollection,
			Boolean aActive,
			String aSearchPattern) {

		BCcgUserSessionEOMetadata metadata = BCcgUserSessionEOMetadata.userSession;
		HibernateQuery<BCcUserSessionEO> query = createDetachedQueryFrom(metadata);

		appendUserConditions(
				query,
				metadata.user,
				null,
				aMandantId,
				aDealerIds,
				null,
				null,
				aUserRoleCollection,
				aActive,
				null,
				null,
				null,
				null,
				null,
				aSearchPattern,
				null,
				true,
				null);

		query.groupBy(metadata.user.userId);
		Map<BCcDataId, Date> latestUserLoginMap = findTransformedByQuery(
				query,
				GroupBy.groupBy(metadata.user.userId).as(metadata.loginDate.max()));

		return latestUserLoginMap;
	}

	@Override
	public Map<BCcDataId, BCiUserLoginStatisticsItemOTO> getUserLoginStatisticsMap(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Collection<BCnUserRole> aUserRoleCollection,
			Boolean aActive,
			Date aUserLoginStartDate,
			Date aUserLoginEndDate,
			String aSearchPattern) {

		BCcgUserSessionEOMetadata metadata = BCcgUserSessionEOMetadata.userSession;
		HibernateQuery<BCcUserSessionEO> query = createDetachedQueryFrom(metadata);

		if (aMandantId != null) {
			query.where(metadata.mandant.mandantId.eq(aMandantId));
		}

		if (aUserLoginStartDate != null || aUserLoginEndDate != null) {
			query.where(metadata.loginDate.between(aUserLoginStartDate, aUserLoginEndDate));
		}

		appendUserConditions(
				query,
				metadata.user,
				null,
				aMandantId,
				aDealerIds,
				null,
				null,
				aUserRoleCollection,
				aActive,
				null,
				null,
				null,
				null,
				null,
				aSearchPattern,
				null,
				true,
				null);

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(3);

		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_USER_LOGIN_STATISTICS_ITEM_OTO.USER_ID, metadata.user.userId);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_USER_LOGIN_STATISTICS_ITEM_OTO.TOTAL_LOGIN_COUNT, metadata.userSessionId.count());
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_USER_LOGIN_STATISTICS_ITEM_OTO.TOTAL_ACTIVE_TIME_MILLIS,
				Expressions.numberTemplate(Long.class, "sum(extract (epoch from({0} - coalesce({1}, {2})))) ",
						metadata.loginDate,
						metadata.logoutDate,
						metadata.lastActivityAt.addSeconds((int) TimeUnit.MILLISECONDS.toSeconds(BCsCommonConsts.USER_SESSION_UPDATE_PERIOD_MILLIS))));

		query.groupBy(metadata.user.userId);
		Map<BCcDataId, BCiUserLoginStatisticsItemOTO> result = findTransformedByQuery(
				query,
				GroupBy.groupBy(metadata.user.userId).as(new BCcBeanTransformer<>(BCcgdUserLoginStatisticsItemOTO.class, fieldProjectionMap)));

		return result;
	}

	@Override
	public Date findFirstLoginDateForUserRole(BCcDataId aMandantId, BCnUserRole aUserRole) {

		BCcgUserSessionEOMetadata metadata = BCcgUserSessionEOMetadata.userSession;
		HibernateQuery<BCcUserSessionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.mandant.mandantId.eq(aMandantId));

		if (aUserRole != null) {
			query.where(metadata.userRoleDefinition.userRole.eq(aUserRole));
		}

		Date result = findUniqueByQuery(query.select(metadata.loginDate.min()), false);

		return result;
	}

	@Override
	public BCcLanguageEO findLanguageByIso2Code(String aIso2Code) {
		BCcgLanguageEOMetadata metadata = BCcgLanguageEOMetadata.language;
		HibernateQuery<BCcLanguageEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.iso2Code.equalsIgnoreCase(aIso2Code));
		BCcLanguageEO languageEO = findUniqueByQuery(query, false);

		return languageEO;
	}

	@Override
	public BCcLanguageEO getLanguage(BCcDataId aLanguageId) {
		BCcLanguageEO languageEO = resolveData(BCcLanguageEO.class, aLanguageId, LockMode.NONE);
		return languageEO;
	}

	@Override
	public BCcLanguageEO getLanguage(String aLanguageCode) {
		BCcgLanguageEOMetadata metadata = BCcgLanguageEOMetadata.language;
		BCcLanguageEO languageEO = findUniqueByPredicates(metadata, true, metadata.languageCode.eq(aLanguageCode));
		return languageEO;
	}

	@Override
	public List<BCcLanguageEO> getLanguageList(Collection<String> aIso2CodeCollection) {

		BCcgLanguageEOMetadata metadata = BCcgLanguageEOMetadata.language;
		HibernateQuery<BCcLanguageEO> query = createDetachedQueryFrom(metadata);

		if (aIso2CodeCollection != null) {
			query.where(metadata.iso2Code.in(aIso2CodeCollection, false));
		}

		query.orderBy(metadata.languageName.asc());

		List<BCcLanguageEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcLocaleEO getLocale(BCcDataId aLocaleId, LockMode aLockMode) {
		BCcLocaleEO localeEO = resolveData(BCcLocaleEO.class, aLocaleId, aLockMode);
		return localeEO;
	}

	@Override
	public BCcLocaleEO getLocale(Locale aLocale) {

		BCcgLocaleEOMetadata metadata = BCcgLocaleEOMetadata.locale;
		HibernateQuery<BCcLocaleEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.language.iso2Code.eq(aLocale.getLanguage()));

		BCcgCountryEOMetadata countryMetadata = BCcgCountryEOMetadata.country;
		query.leftJoin(metadata.country, countryMetadata);

		if (StringUtils.isEmpty(aLocale.getCountry())) {
			query.where(countryMetadata.countryId.isNull());
		}
		else {
			query.where(metadata.country.iso2Code.eq(aLocale.getCountry()));
		}

		if (StringUtils.isEmpty(aLocale.getVariant())) {
			query.where(metadata.variant.isNull());
		}
		else {
			query.where(metadata.variant.eq(aLocale.getVariant()));
		}

		BCcLocaleEO localeEO = findUniqueByQuery(query, true);
		return localeEO;
	}

	@Override
	public BCcCountryEO findCountryByIso2Code(String aIso2Code) {
		BCcgCountryEOMetadata metadata = BCcgCountryEOMetadata.country;
		HibernateQuery<BCcCountryEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.iso2Code.equalsIgnoreCase(aIso2Code));
		BCcCountryEO countryEO = findUniqueByQuery(query, false);

		return countryEO;
	}

	@Override
	public BCcCountryEO getCountry(BCcDataId aCountryId) {
		BCcCountryEO countryEO = resolveData(BCcCountryEO.class, aCountryId, LockMode.NONE);
		return countryEO;
	}

	@Override
	public List<BCcCountryEO> getCountryList() {
		BCcgCountryEOMetadata metadata = BCcgCountryEOMetadata.country;
		HibernateQuery<BCcCountryEO> query = createDetachedQueryFrom(metadata);

		query.orderBy(metadata.countryName.asc());

		List<BCcCountryEO> countryList = findAll(query);

		return countryList;
	}

	@Override
	public BCcCurrencyEO findCurrencyByIso3Code(String aIso3Code) {
		BCcgCurrencyEOMetadata metadata = BCcgCurrencyEOMetadata.currency;
		HibernateQuery<BCcCurrencyEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.iso3Code.eq(aIso3Code));
		BCcCurrencyEO currencyEO = findUniqueByQuery(query, false);
		return currencyEO;
	}

	@Override
	public BCcCurrencyEO getCurrency(BCcDataId aCurrencyId) {
		BCcCurrencyEO currencyEO = resolveData(BCcCurrencyEO.class, aCurrencyId, LockMode.NONE);
		return currencyEO;
	}

	@Override
	public List<BCcCurrencyEO> getCurrencyList() {

		BCcgCurrencyEOMetadata metadata = BCcgCurrencyEOMetadata.currency;
		HibernateQuery<BCcCurrencyEO> query = createDetachedQueryFrom(metadata);

		List<BCcCurrencyEO> currencyList = findAll(query);

		return currencyList;
	}

	@Override
	public BCcSystemConfigurationEO getSystemConfiguration(BCcDataId aMarketMandantId) {
		BCcgSystemConfigurationEOMetadata metadata = BCcgSystemConfigurationEOMetadata.systemConfiguration;
		HibernateQuery<BCcSystemConfigurationEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));

		BCcSystemConfigurationEO systemConfigurationEO = findUniqueByQuery(query, true);
		return systemConfigurationEO;
	}

	@Override
	public BCcSystemConfigurationEO getSystemConfiguration(BCcDataId aMarketId, BCcDataId aMandantId) {

		BCcgSystemConfigurationEOMetadata metadata = BCcgSystemConfigurationEOMetadata.systemConfiguration;
		HibernateQuery<BCcSystemConfigurationEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.marketMandant.market.marketId.eq(aMarketId));
		query.where(metadata.marketMandant.mandant.mandantId.eq(aMandantId));

		BCcSystemConfigurationEO systemConfigurationEO = findUniqueByQuery(query, true);
		return systemConfigurationEO;
	}

	@Override
	public List<BCcSystemConfigurationEO> getSystemConfigurationList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId,
			Boolean aIsRegularInitExportSupported,
			Boolean aIsProtocolManagementSupported,
			Boolean aIsFinancialApprovalSupported,
			Boolean aIsScoringToolSupported) {

		BCcgSystemConfigurationEOMetadata metadata = BCcgSystemConfigurationEOMetadata.systemConfiguration;
		HibernateQuery<BCcSystemConfigurationEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantCondition != null) {
			BCsCommonDaoUtils.appendMarketMandantCondition(
					query,
					aMarketMandantCondition,
					metadata.marketMandant.market.marketId,
					metadata.marketMandant.mandant.mandantId,
					metadata.marketMandant.marketMandantId);
		}

		if (aMarketId != null) {
			query.where(metadata.marketMandant.market.marketId.eq(aMarketId));
		}

		if (aIsRegularInitExportSupported != null) {
			query.where(metadata.isRegularInitExportSupported.eq(aIsRegularInitExportSupported));
		}

		if (aIsProtocolManagementSupported != null) {
			query.where(metadata.isProtocolManagementSupported.eq(aIsProtocolManagementSupported));
		}

		if (aIsFinancialApprovalSupported != null) {
			query.where(metadata.isFinancialApprovalSupported.eq(aIsFinancialApprovalSupported));
		}

		if (aIsScoringToolSupported != null) {
			query.where(metadata.isScoringToolSupported.eq(aIsScoringToolSupported));
		}

		List<BCcSystemConfigurationEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCiMarketSystemConfigurationItemOTO> getMarketSystemConfigurationItemList(
			BCiMarketCondition aMarketCondition, BCiDataFilterITO<?> aDataFilter) {
		BCcMarketSystemConfigurationForGridQueryBuilder queryBuilder = createMarketSystemConfigurationForGridQueryBuilder(aMarketCondition);
		HibernateQuery<BCiMarketSystemConfigurationItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiMarketSystemConfigurationItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getMarketSystemConfigurationItemCount(BCiMarketCondition aMarketCondition, BCiDataFilterITO<?> aDataFilter) {
		BCcMarketSystemConfigurationForGridQueryBuilder queryBuilder = createMarketSystemConfigurationForGridQueryBuilder(aMarketCondition);
		HibernateQuery<BCiMarketSystemConfigurationItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcMarketSystemConfigurationForGridQueryBuilder createMarketSystemConfigurationForGridQueryBuilder(
			BCiMarketCondition aMarketCondition) {
		return new BCcMarketSystemConfigurationForGridQueryBuilder(aMarketCondition);
	}

	@Override
	public List<BCiMarketMandantSystemConfigurationItemOTO> getMarketMandantSystemConfigurationItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId, BCiDataFilterITO<?> aDataFilter) {
		BCcMarketMandantSystemConfigurationForGridQueryBuilder queryBuilder = createMarketMandantSystemConfigurationForGridQueryBuilder(
				aMarketMandantCondition, aMarketId);
		HibernateQuery<BCiMarketMandantSystemConfigurationItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiMarketMandantSystemConfigurationItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getMarketMandantSystemConfigurationItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId, BCiDataFilterITO<?> aDataFilter) {
		BCcMarketMandantSystemConfigurationForGridQueryBuilder queryBuilder = createMarketMandantSystemConfigurationForGridQueryBuilder(
				aMarketMandantCondition, aMarketId);
		HibernateQuery<BCiMarketMandantSystemConfigurationItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcMarketMandantSystemConfigurationForGridQueryBuilder createMarketMandantSystemConfigurationForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition, BCcDataId aMarketId) {
		return new BCcMarketMandantSystemConfigurationForGridQueryBuilder(aMarketMandantCondition, aMarketId);
	}

	@Override
	public BCcCentralAccountSystemConfigurationEO insertCentralAccountSystemConfiguration(BCcCentralAccountSystemConfigurationEO aCentralAccountSystemConfigurationEO) {
		BCcCentralAccountSystemConfigurationEO centralAccountSystemConfigurationEO = insertData(aCentralAccountSystemConfigurationEO, true);
		centralAccountSystemConfigurationEO.getSystemConfiguration().getCentralAccountSystemConfigurationCollection().add(
				centralAccountSystemConfigurationEO);

		return centralAccountSystemConfigurationEO;
	}

	@Override
	public void deleteCentralAccountSystemConfiguration(BCcCentralAccountSystemConfigurationEO aCentralAccountSystemConfigurationEO) {
		aCentralAccountSystemConfigurationEO.getSystemConfiguration().getCentralAccountSystemConfigurationCollection().remove(
				aCentralAccountSystemConfigurationEO);
		deleteData(aCentralAccountSystemConfigurationEO);
	}

	@Override
	public BCcSystemConfigurationEO getSystemConfiguration(BCcDataId aSystemConfigurationId, LockMode aLockMode) {
		BCcSystemConfigurationEO systemConfigurationEO = resolveData(BCcSystemConfigurationEO.class, aSystemConfigurationId, aLockMode);
		return systemConfigurationEO;
	}

	@Override
	public BCcSystemMessageEO getSystemMessage(BCcDataId aSystemMessageId) {
		BCcSystemMessageEO systemMessageEO = resolveData(BCcSystemMessageEO.class, aSystemMessageId, LockMode.NONE);
		return systemMessageEO;
	}

	@Override
	public BCcUserSystemMessageEO findUserSystemMessage(BCcDataId aSystemMessageId, BCcDataId aUserId) {

		BCcgUserSystemMessageEOMetadata metadata = BCcgUserSystemMessageEOMetadata.userSystemMessage;
		HibernateQuery<BCcUserSystemMessageEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.systemMessage.systemMessageId.eq(aSystemMessageId));
		query.where(metadata.user.userId.eq(aUserId));

		BCcUserSystemMessageEO userSystemMessageEO = findUniqueByQuery(query, false);
		return userSystemMessageEO;
	}

	@Override
	public List<BCcSystemMessageEO> getSystemMessageList(BCcDataId aMandantId, Boolean aActive) {

		BCcgSystemMessageEOMetadata metadata = BCcgSystemMessageEOMetadata.systemMessage;
		HibernateQuery<BCcSystemMessageEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.mandant.mandantId.eq(aMandantId));
		if (aActive != null) {
			query.where(metadata.active.eq(aActive));
		}

		List<BCcSystemMessageEO> recordList = findAll(query);
		return recordList;
	}

	@Override
	public BCcUserSystemMessageEO insertUserSystemMessage(BCcUserSystemMessageEO aUserSystemMessageEO) {
		BCcUserSystemMessageEO userSystemMessageEO = insertData(aUserSystemMessageEO, true);
		return userSystemMessageEO;
	}

	@Override
	public void deleteUserSystemMessage(BCcUserSystemMessageEO aUserSystemMessageEO) {
		deleteData(aUserSystemMessageEO);
	}

	@Override
	public BCcEmailEO insertEmail(BCcEmailEO aEmailEO) {
		BCcEmailEO emailEO = insertData(aEmailEO, true);
		return emailEO;
	}

	@Override
	public BCcEmailTemplateConfigurationEO insertEmailTemplateConfiguration(BCcEmailTemplateConfigurationEO aEmailTemplateConfigurationEO) {
		BCcEmailTemplateConfigurationEO emailTemplateConfigurationEO = insertData(
				aEmailTemplateConfigurationEO,
				true);
		return emailTemplateConfigurationEO;
	}

	@Override
	public void deleteEmailTemplateConfiguration(BCcEmailTemplateConfigurationEO aEmailTemplateConfigurationEO) {
		deleteData(aEmailTemplateConfigurationEO);
	}

	@Override
	public BCcEmailTemplateConfigurationEO getEmailTemplateConfiguration(
			BCcDataId aEmailTemplateConfigurationId,
			LockMode aLockMode) {
		BCcEmailTemplateConfigurationEO emailTemplateConfigurationEO = resolveData(
				BCcEmailTemplateConfigurationEO.class,
				aEmailTemplateConfigurationId,
				aLockMode);
		return emailTemplateConfigurationEO;
	}

	@Override
	public List<BCcEmailTemplateConfigurationEO> getEmailTemplateConfigurationList(
			Boolean aMarketExists,
			BCcDataId aMarketId,
			BCcDataId aLanguageId,
			BCnEmailTemplateType aEmailTemplateType) {

		BCcgEmailTemplateConfigurationEOMetadata metadata = BCcgEmailTemplateConfigurationEOMetadata.emailTemplateConfiguration;
		HibernateQuery<BCcEmailTemplateConfigurationEO> query = createDetachedQueryFrom(metadata);

		if (aMarketExists != null) {
			if (aMarketExists) {
				query.where(metadata.market.marketId.isNotNull());
			}
			else {
				query.where(metadata.market.marketId.isNull());
			}
		}

		if (aMarketId != null) {
			query.where(metadata.market.marketId.eq(aMarketId));
		}
		if (aLanguageId != null) {
			query.where(metadata.language.languageId.eq(aLanguageId));
		}
		if (aEmailTemplateType != null) {

			query.where(metadata.emailTemplateType.eq(aEmailTemplateType));
		}
		List<BCcEmailTemplateConfigurationEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcEmailTemplateConfigurationEO findEmailTemplateConfiguration(
			String aMarketCode,
			String aLanguageIso2Code,
			BCnEmailTemplateType aEmailTemplateType) {

		BCcgEmailTemplateConfigurationEOMetadata metadata = BCcgEmailTemplateConfigurationEOMetadata.emailTemplateConfiguration;
		HibernateQuery<BCcEmailTemplateConfigurationEO> query = createDetachedQueryFrom(metadata);

		BCcgMarketEOMetadata marketMetadata = BCcgMarketEOMetadata.market;
		query.leftJoin(metadata.market, marketMetadata);
		if (aMarketCode == null) {
			query.where(marketMetadata.marketCode.isNull());
		}
		else {
			query.where(marketMetadata.marketCode.eq(aMarketCode));
		}
		query.where(metadata.language.iso2Code.eq(aLanguageIso2Code));
		query.where(metadata.emailTemplateType.eq(aEmailTemplateType));

		BCcEmailTemplateConfigurationEO emailTemplateConfigurationEO = findUniqueByQuery(query, false);
		return emailTemplateConfigurationEO;
	}

	@Override
	public List<BCiEmailTemplateConfigurationItemOTO> getEmailTemplateConfigurationItemList(
			BCiMarketCondition aMarketCondition,
			Collection<BCnEmailTemplateType> aEmailTemplateTypeCollection, BCiDataFilterITO<?> aDataFilter) {

		BCcQueryBuilder<BCiEmailTemplateConfigurationItemOTO> queryBuilder = createEmailTemplateConfigurationForGridQueryBuilder(
				aMarketCondition, aEmailTemplateTypeCollection);
		HibernateQuery<BCiEmailTemplateConfigurationItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiEmailTemplateConfigurationItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getEmailTemplateConfigurationItemCount(
			BCiMarketCondition aMarketCondition,
			Collection<BCnEmailTemplateType> aEmailTemplateTypeCollection,
			BCiDataFilterITO<?> aDataFilter) {

		BCcQueryBuilder<BCiEmailTemplateConfigurationItemOTO> queryBuilder = createEmailTemplateConfigurationForGridQueryBuilder(
				aMarketCondition, aEmailTemplateTypeCollection);
		HibernateQuery<BCiEmailTemplateConfigurationItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcQueryBuilder<BCiEmailTemplateConfigurationItemOTO> createEmailTemplateConfigurationForGridQueryBuilder(
			BCiMarketCondition aMarketCondition, Collection<BCnEmailTemplateType> aEmailTemplateTypeCollection) {
		return new BCcEmailTemplateConfigurationForGridQueryBuilder(aMarketCondition, aEmailTemplateTypeCollection);
	}

	@Override
	public BCcEmailNotificationConfigurationEO getEmailNotificationConfiguration(
			BCcDataId aEmailNotificationConfigurationId, LockMode aLockMode) {
		BCcEmailNotificationConfigurationEO emailNotificationConfigurationEO = resolveData(
				BCcEmailNotificationConfigurationEO.class,
				aEmailNotificationConfigurationId,
				aLockMode);
		return emailNotificationConfigurationEO;
	}

	@Override
	public List<BCcEmailNotificationConfigurationEO> getEmailNotificationConfigurationList(
			BCcDataId aMarketId,
			BCnEmailNotificationEventType aEventType) {
		BCcgEmailNotificationConfigurationEOMetadata metadata = BCcgEmailNotificationConfigurationEOMetadata.emailNotificationConfiguration;
		HibernateQuery<BCcEmailNotificationConfigurationEO> query = createDetachedQueryFrom(metadata);

		if (aMarketId != null) {
			query.where(metadata.market.marketId.eq(aMarketId));
		}

		if (aEventType != null) {
			BCcgEmailNotificationEventTypeEOMetadata emailNotificationEventTypeMetadata = BCcgEmailNotificationEventTypeEOMetadata.emailNotificationEventType;
			HibernateQuery<BCcEmailNotificationEventTypeEO> subQuery = createDetachedQueryFrom(emailNotificationEventTypeMetadata);

			subQuery.where(emailNotificationEventTypeMetadata.eventType.eq(aEventType));
			subQuery.where(emailNotificationEventTypeMetadata.emailNotificationConfiguration.eq(metadata));

			query.where(subQuery.exists());
		}

		List<BCcEmailNotificationConfigurationEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCiEmailNotificationConfigurationItemOTO> getEmailNotificationConfigurationItemList(
			BCiMarketCondition aMarketCondition,
			BCiDataFilterITO<?> aDataFilter) {
		BCcQueryBuilder<BCiEmailNotificationConfigurationItemOTO> queryBuilder = createEmailNotificationConfigurationForGridQueryBuilder(
				aMarketCondition);
		HibernateQuery<BCiEmailNotificationConfigurationItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiEmailNotificationConfigurationItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getEmailNotificationConfigurationItemCount(BCiMarketCondition aMarketCondition, BCiDataFilterITO<?> aDataFilter) {
		BCcQueryBuilder<BCiEmailNotificationConfigurationItemOTO> queryBuilder = createEmailNotificationConfigurationForGridQueryBuilder(
				aMarketCondition);
		HibernateQuery<BCiEmailNotificationConfigurationItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcQueryBuilder<BCiEmailNotificationConfigurationItemOTO> createEmailNotificationConfigurationForGridQueryBuilder(
			BCiMarketCondition aMarketCondition) {
		return new BCcEmailNotificationConfigurationForGridQueryBuilder(aMarketCondition);
	}

	@Override
	public BCcEmailNotificationConfigurationEO insertEmailNotificationConfiguration(BCcEmailNotificationConfigurationEO aEmailNotificationConfigurationEO) {
		BCcEmailNotificationConfigurationEO emailNotificationConfigurationEO = insertData(
				aEmailNotificationConfigurationEO,
				true);
		return emailNotificationConfigurationEO;
	}

	@Override
	public void deleteEmailNotificationConfiguration(BCcEmailNotificationConfigurationEO aEmailNotificationConfigurationEO) {
		deleteData(aEmailNotificationConfigurationEO);
	}

	@Override
	public BCcEmailNotificationEventTypeEO getEmailNotificationEventType(
			BCcDataId aEmailNotificationEventTypeId, LockMode aLockMode) {
		BCcEmailNotificationEventTypeEO emailNotificationEventTypeEO = resolveData(
				BCcEmailNotificationEventTypeEO.class,
				aEmailNotificationEventTypeId,
				aLockMode);
		return emailNotificationEventTypeEO;
	}

	@Override
	public BCcEmailNotificationEventTypeEO insertEmailNotificationEventType(BCcEmailNotificationEventTypeEO aEmailNotificationEventTypeEO) {
		BCcEmailNotificationEventTypeEO emailNotificationEventTypeEO = insertData(
				aEmailNotificationEventTypeEO,
				true);
		emailNotificationEventTypeEO.getEmailNotificationConfiguration().getEmailNotificationEventTypeCollection().add(
				emailNotificationEventTypeEO);
		return emailNotificationEventTypeEO;
	}

	@Override
	public void deleteEmailNotificationEventType(BCcEmailNotificationEventTypeEO aEmailNotificationEventTypeEO) {
		aEmailNotificationEventTypeEO.getEmailNotificationConfiguration().getEmailNotificationEventTypeCollection().remove(
				aEmailNotificationEventTypeEO);
		deleteData(aEmailNotificationEventTypeEO);
	}

	/* Payment term lead time */

	@Override
	public BCcPaymentTermLeadTimeEO getPaymentTermLeadTime(BCcDataId aPaymentTermLeadTimeId, LockMode aLockMode) {
		BCcPaymentTermLeadTimeEO paymentTermLeadTimeEO = resolveData(BCcPaymentTermLeadTimeEO.class, aPaymentTermLeadTimeId, aLockMode);
		return paymentTermLeadTimeEO;
	}

	@Override
	public BCcPaymentTermLeadTimeEO insertPaymentTermLeadTime(BCcPaymentTermLeadTimeEO aPaymentTermLeadTimeEO) {
		BCcPaymentTermLeadTimeEO paymentTermLeadTimeEO = insertData(aPaymentTermLeadTimeEO, true);
		return paymentTermLeadTimeEO;
	}

	@Override
	public void deletePaymentTermLeadTime(BCcPaymentTermLeadTimeEO aPaymentTermLeadTimeEO) {
		deleteData(aPaymentTermLeadTimeEO);
	}

	@Override
	public boolean resolveIsPaymentTermLeadTimeUsed(BCcDataId aPaymentTermLeadTimeId) {
		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(Collections.singletonList(
						BCcgCustomerPaymentTermEOMetadata.customerPaymentTerm)),
				new ArrayList<>(Collections.singletonList(
						BCcgCustomerPaymentTermEOMetadata.customerPaymentTerm.paymentTermLeadTime.paymentTermLeadTimeId)),
				aPaymentTermLeadTimeId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public List<BCcPaymentTermLeadTimeEO> getPaymentTermLeadTimeList(
			Boolean aActive, BCcDataId aMarketId,
			String aPaymentTermLeadTimeCode,
			Integer aLeadTimeInDays) {
		BCcgPaymentTermLeadTimeEOMetadata metadata = BCcgPaymentTermLeadTimeEOMetadata.paymentTermLeadTime;
		HibernateQuery<BCcPaymentTermLeadTimeEO> query = createDetachedQueryFrom(metadata);

		if (aActive != null) {
			query.where(metadata.active.eq(aActive));
		}

		if (aMarketId != null) {
			BCcgPaymentTermLeadTimeRestrictionEOMetadata paymentTermLeadTimeRestrictionMetadata = BCcgPaymentTermLeadTimeRestrictionEOMetadata.paymentTermLeadTimeRestriction;
			HibernateQuery<Object> subQuery = createDetachedQueryFrom(paymentTermLeadTimeRestrictionMetadata);

			subQuery.where(paymentTermLeadTimeRestrictionMetadata.paymentTermLeadTime.eq(metadata));
			subQuery.where(paymentTermLeadTimeRestrictionMetadata.market.marketId.eq(aMarketId));

			query.where(subQuery.select(paymentTermLeadTimeRestrictionMetadata.paymentTermLeadTimeRestrictionId).exists());
		}
		if (aPaymentTermLeadTimeCode != null) {
			query.where(metadata.paymentTermLeadTimeCode.eq(aPaymentTermLeadTimeCode));
		}
		if (aLeadTimeInDays != null) {
			query.where(metadata.leadTimeInDays.eq(aLeadTimeInDays));
		}

		List<BCcPaymentTermLeadTimeEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCiPaymentTermLeadTimeItemOTO> getPaymentTermLeadTimeItemList(
			BCiDataFilterITO<?> aDataFilter) {

		BCcPaymentTermLeadTimeQueryBuilder queryBuilder = createPaymentTermLeadTimeQueryBuilder();
		HibernateQuery<BCiPaymentTermLeadTimeItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, true, true);

		List<BCiPaymentTermLeadTimeItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getPaymentTermLeadTimeItemCount(
			BCiDataFilterITO<?> aDataFilter) {

		BCcPaymentTermLeadTimeQueryBuilder queryBuilder = createPaymentTermLeadTimeQueryBuilder();
		HibernateQuery<BCiPaymentTermLeadTimeItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	@Override
	public BCcPaymentTermLeadTimeRestrictionEO getPaymentTermLeadTimeRestriction(
			BCcDataId aPaymentTermLeadTimeRestrictionId, LockMode aLockMode) {
		BCcPaymentTermLeadTimeRestrictionEO paymentTermLeadTimeRestrictionEO = resolveData(
				BCcPaymentTermLeadTimeRestrictionEO.class,
				aPaymentTermLeadTimeRestrictionId,
				aLockMode);
		return paymentTermLeadTimeRestrictionEO;
	}

	@Override
	public BCcPaymentTermLeadTimeRestrictionEO insertPaymentTermLeadTimeRestriction(BCcPaymentTermLeadTimeRestrictionEO aPaymentTermLeadTimeRestrictionEO) {
		BCcPaymentTermLeadTimeRestrictionEO paymentTermLeadTimeRestrictionEO = insertData(aPaymentTermLeadTimeRestrictionEO, true);
		paymentTermLeadTimeRestrictionEO.getPaymentTermLeadTime().getPaymentTermLeadTimeRestrictionCollection().add(
				paymentTermLeadTimeRestrictionEO);
		return paymentTermLeadTimeRestrictionEO;
	}

	@Override
	public void deletePaymentTermLeadTimeRestriction(BCcPaymentTermLeadTimeRestrictionEO aPaymentTermLeadTimeRestrictionEO) {
		aPaymentTermLeadTimeRestrictionEO.getPaymentTermLeadTime().getPaymentTermLeadTimeRestrictionCollection().remove(
				aPaymentTermLeadTimeRestrictionEO);
		deleteData(aPaymentTermLeadTimeRestrictionEO);
	}

	private BCcPaymentTermLeadTimeQueryBuilder createPaymentTermLeadTimeQueryBuilder() {
		BCcPaymentTermLeadTimeQueryBuilder queryBuilder = new BCcPaymentTermLeadTimeQueryBuilder();
		return queryBuilder;
	}

	@Override
	public BCcPaymentTermLeadTimeTypeEO getPaymentTermLeadTimeType(BCcDataId aPaymentTerLeadTimeTypeId, LockMode aLockMode) {
		BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO = resolveData(
				BCcPaymentTermLeadTimeTypeEO.class,
				aPaymentTerLeadTimeTypeId,
				aLockMode);
		return paymentTermLeadTimeTypeEO;
	}

	@Override
	public BCcPaymentTermLeadTimeTypeEO getDefaultPaymentTermLeadTimeType() {
		BCcgPaymentTermLeadTimeTypeEOMetadata metadata = BCcgPaymentTermLeadTimeTypeEOMetadata.paymentTermLeadTimeType;
		HibernateQuery<BCcPaymentTermLeadTimeTypeEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.isDefault.eq(true));
		query.where(metadata.active.eq(true));

		BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO = findUniqueByQuery(query, true);
		return paymentTermLeadTimeTypeEO;
	}

	@Override
	public BCcPaymentTermLeadTimeTypeEO insertPaymentTermLeadTimeType(BCcPaymentTermLeadTimeTypeEO aPaymentTermLeadTimeTypeEO) {
		BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO = insertData(aPaymentTermLeadTimeTypeEO, true);
		return paymentTermLeadTimeTypeEO;
	}

	@Override
	public void deletePaymentTermLeadTimeType(BCcPaymentTermLeadTimeTypeEO aPaymentTermLeadTimeTypeEO) {
		deleteData(aPaymentTermLeadTimeTypeEO);
	}

	@Override
	public boolean resolveIsPaymentTermLeadTimeTypeUsed(BCcDataId aPaymentTermLeadTimeTypeId) {
		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(Collections.singletonList(
						BCcgCustomerPaymentTermEOMetadata.customerPaymentTerm)),
				new ArrayList<>(Collections.singletonList(
						BCcgCustomerPaymentTermEOMetadata.customerPaymentTerm.paymentTermLeadTimeType.paymentTermLeadTimeTypeId)),
				aPaymentTermLeadTimeTypeId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public List<BCcPaymentTermLeadTimeTypeEO> getPaymentTermLeadTimeTypeList(
			BCiMarketCondition aMarketCondition,
			Boolean aActive,
			Boolean aIsDefault,
			BCcDataId aMarketId,
			String aPaymentTermLeadTimeTypeCode,
			String aPaymentTermLeadTimeTypeName) {

		BCcgPaymentTermLeadTimeTypeEOMetadata metadata = BCcgPaymentTermLeadTimeTypeEOMetadata.paymentTermLeadTimeType;
		HibernateQuery<BCcPaymentTermLeadTimeTypeEO> query = createDetachedQueryFrom(metadata);

		if (aMarketCondition != null) {
			BCcgPaymentTermLeadTimeTypeRestrictionEOMetadata paymentTermLeadTimeTypeRestrictionMetadata = BCcgPaymentTermLeadTimeTypeRestrictionEOMetadata.paymentTermLeadTimeTypeRestriction;
			HibernateQuery<Object> subQuery = createDetachedQueryFrom(paymentTermLeadTimeTypeRestrictionMetadata);

			subQuery.where(paymentTermLeadTimeTypeRestrictionMetadata.paymentTermLeadTimeType.eq(metadata));
			BCsCommonDaoUtils.appendMarketCondition(subQuery, aMarketCondition, paymentTermLeadTimeTypeRestrictionMetadata.market.marketId);

			query.where(subQuery.select(paymentTermLeadTimeTypeRestrictionMetadata.paymentTermLeadTimeTypeRestrictionId).exists());
		}

		if (aActive != null) {
			query.where(metadata.active.eq(aActive));
		}
		if (aIsDefault != null) {
			query.where(metadata.isDefault.eq(aIsDefault));
		}

		if (aMarketId != null) {
			BCcgPaymentTermLeadTimeTypeRestrictionEOMetadata paymentTermLeadTimeTypeRestrictionMetadata = BCcgPaymentTermLeadTimeTypeRestrictionEOMetadata.paymentTermLeadTimeTypeRestriction;
			HibernateQuery<Object> subQuery = createDetachedQueryFrom(paymentTermLeadTimeTypeRestrictionMetadata);

			subQuery.where(paymentTermLeadTimeTypeRestrictionMetadata.paymentTermLeadTimeType.eq(metadata));
			subQuery.where(paymentTermLeadTimeTypeRestrictionMetadata.market.marketId.eq(aMarketId));

			query.where(subQuery.select(paymentTermLeadTimeTypeRestrictionMetadata.paymentTermLeadTimeTypeRestrictionId).exists());
		}
		if (aPaymentTermLeadTimeTypeCode != null) {
			query.where(metadata.paymentTermLeadTimeTypeCode.eq(aPaymentTermLeadTimeTypeCode));
		}
		if (aPaymentTermLeadTimeTypeName != null) {
			query.where(metadata.paymentTermLeadTimeTypeName.eq(aPaymentTermLeadTimeTypeName));
		}

		List<BCcPaymentTermLeadTimeTypeEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCiPaymentTermLeadTimeTypeFlatItemOTO> getPaymentTermLeadTimeTypeItemList(BCiDataFilterITO<?> aDataFilter) {
		BCcPaymentTermLeadTimeTypeQueryBuilder queryBuilder = createPaymentTermLeadTimeTypeQueryBuilder();
		HibernateQuery<BCiPaymentTermLeadTimeTypeFlatItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, true, true);

		List<BCiPaymentTermLeadTimeTypeFlatItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getPaymentTermLeadTimeTypeItemCount(BCiDataFilterITO<?> aDataFilter) {
		BCcPaymentTermLeadTimeTypeQueryBuilder queryBuilder = createPaymentTermLeadTimeTypeQueryBuilder();
		HibernateQuery<BCiPaymentTermLeadTimeTypeFlatItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcPaymentTermLeadTimeTypeQueryBuilder createPaymentTermLeadTimeTypeQueryBuilder() {
		BCcPaymentTermLeadTimeTypeQueryBuilder queryBuilder = new BCcPaymentTermLeadTimeTypeQueryBuilder();
		return queryBuilder;
	}

	@Override
	public BCcPaymentTermLeadTimeTypeRestrictionEO getPaymentTermLeadTimeTypeRestriction(
			BCcDataId aPaymentTermLeadTimeTypeRestrictionId, LockMode aLockMode) {
		BCcPaymentTermLeadTimeTypeRestrictionEO paymentTermLeadTimeTypeRestrictionEO = resolveData(
				BCcPaymentTermLeadTimeTypeRestrictionEO.class,
				aPaymentTermLeadTimeTypeRestrictionId,
				aLockMode);
		return paymentTermLeadTimeTypeRestrictionEO;
	}

	@Override
	public BCcPaymentTermLeadTimeTypeRestrictionEO insertPaymentTermLeadTimeTypeRestriction(BCcPaymentTermLeadTimeTypeRestrictionEO aPaymentTermLeadTimeTypeRestrictionEO) {
		BCcPaymentTermLeadTimeTypeRestrictionEO paymentTermLeadTimeTypeRestrictionEO = insertData(aPaymentTermLeadTimeTypeRestrictionEO, true);
		paymentTermLeadTimeTypeRestrictionEO.getPaymentTermLeadTimeType().getPaymentTermLeadTimeTypeRestrictionCollection().add(
				paymentTermLeadTimeTypeRestrictionEO);
		return paymentTermLeadTimeTypeRestrictionEO;
	}

	@Override
	public void deletePaymentTermLeadTimeTypeRestriction(BCcPaymentTermLeadTimeTypeRestrictionEO aPaymentTermLeadTimeTypeRestrictionEO) {
		aPaymentTermLeadTimeTypeRestrictionEO.getPaymentTermLeadTimeType().getPaymentTermLeadTimeTypeRestrictionCollection().remove(
				aPaymentTermLeadTimeTypeRestrictionEO);
		deleteData(aPaymentTermLeadTimeTypeRestrictionEO);
	}

	/* Payment term approval type */

	@Override
	public BCcPaymentTermApprovalTypeEO findPaymentTermApprovalType(BCcDataId aMarketId) {
		BCcgPaymentTermApprovalTypeEOMetadata metadata = BCcgPaymentTermApprovalTypeEOMetadata.paymentTermApprovalType;
		HibernateQuery<BCcPaymentTermApprovalTypeEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.market.marketId.eq(aMarketId));

		BCcPaymentTermApprovalTypeEO paymentTermApprovalTypeEO = findUniqueByQuery(query, false);
		return paymentTermApprovalTypeEO;
	}

	@Override
	public BCcPaymentTermApprovalTypeEO insertPaymentTermApprovalType(BCcPaymentTermApprovalTypeEO aPaymentTermApprovalTypeEO) {
		BCcPaymentTermApprovalTypeEO paymentTermApprovalTypeEO = insertData(aPaymentTermApprovalTypeEO, true);
		return paymentTermApprovalTypeEO;
	}

	@Override
	public BCcPaymentTermApprovalTypeEO getPaymentTermApprovalType(BCcDataId aPaymentApprovalTypeId, LockMode aLockMode) {
		BCcPaymentTermApprovalTypeEO paymentTermApprovalTypeEO = resolveData(
				BCcPaymentTermApprovalTypeEO.class,
				aPaymentApprovalTypeId,
				aLockMode);
		return paymentTermApprovalTypeEO;
	}

	@Override
	public BCcPaymentTermApprovalTypeVersionEO insertPaymentTermApprovalTypeVersion(BCcPaymentTermApprovalTypeVersionEO aPaymentTermApprovalTypeVersionEO) {
		BCcPaymentTermApprovalTypeVersionEO paymentTermApprovalTypeVersionEO = insertData(aPaymentTermApprovalTypeVersionEO, true);
		paymentTermApprovalTypeVersionEO.getPaymentTermApprovalType().getPaymentTermApprovalTypeVersionCollection().add(
				paymentTermApprovalTypeVersionEO);
		return paymentTermApprovalTypeVersionEO;
	}

	@Override
	public BCcPaymentTermApprovalTypeAuthorizationEO insertPaymentTermApprovalTypeAuthorization(BCcPaymentTermApprovalTypeAuthorizationEO aPaymentTermApprovalTypeAuthorizationEO) {
		BCcPaymentTermApprovalTypeAuthorizationEO paymentTermApprovalTypeAuthorizationEO = insertData(
				aPaymentTermApprovalTypeAuthorizationEO,
				true);
		paymentTermApprovalTypeAuthorizationEO.getPaymentTermApprovalTypeVersion().getPaymentTermApprovalTypeAuthorizationCollection().add(
				paymentTermApprovalTypeAuthorizationEO);
		return paymentTermApprovalTypeAuthorizationEO;
	}

	@Override
	public BCcPaymentTermApprovalAuthorizationGroupEO getPaymentTermApprovalAuthorizationGroup(
			BCcDataId aPaymentTermApprovalAuthorizationGroupId, LockMode aLockMode) {
		BCcPaymentTermApprovalAuthorizationGroupEO paymentTermApprovalAuthorizationGroupEO = resolveData(
				BCcPaymentTermApprovalAuthorizationGroupEO.class,
				aPaymentTermApprovalAuthorizationGroupId,
				aLockMode);
		return paymentTermApprovalAuthorizationGroupEO;
	}

	@Override
	public BCcPaymentTermApprovalAuthorizationGroupEO findPaymentTermApprovalAuthorizationGroup(BCnUserRole aUserRole) {

		BCcgPaymentTermApprovalAuthorizationGroupEOMetadata metadata = BCcgPaymentTermApprovalAuthorizationGroupEOMetadata.paymentTermApprovalAuthorizationGroup;
		HibernateQuery<BCcPaymentTermApprovalAuthorizationGroupEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.userRoleDefinition.userRole.eq(aUserRole));

		BCcPaymentTermApprovalAuthorizationGroupEO paymentTermApprovalAuthorizationGroupEO = findUniqueByQuery(query, false);
		return paymentTermApprovalAuthorizationGroupEO;
	}

	@Override
	public List<BCcPaymentTermApprovalAuthorizationGroupEO> getPaymentTermApprovalAuthorizationGroupList(Collection<BCcDataId> aExcludedPaymentTermApprovalAuthorizationGroupIdCollection) {
		BCcgPaymentTermApprovalAuthorizationGroupEOMetadata metadata = BCcgPaymentTermApprovalAuthorizationGroupEOMetadata.paymentTermApprovalAuthorizationGroup;
		HibernateQuery<BCcPaymentTermApprovalAuthorizationGroupEO> query = createDetachedQueryFrom(metadata);

		if (aExcludedPaymentTermApprovalAuthorizationGroupIdCollection != null
				&& !aExcludedPaymentTermApprovalAuthorizationGroupIdCollection.isEmpty()) {
			query.where(metadata.paymentTermApprovalAuthorizationGroupId.notIn(aExcludedPaymentTermApprovalAuthorizationGroupIdCollection));
		}

		List<BCcPaymentTermApprovalAuthorizationGroupEO> list = findAll(query);
		return list;
	}

	/* Central account */

	@Override
	public BCcCentralAccountEO getCentralAccount(BCcDataId aCentralAccountId, LockMode aLockMode) {
		return resolveData(BCcCentralAccountEO.class, aCentralAccountId, aLockMode);
	}

	@Override
	public BCcCentralAccountEO findCentralAccountByRrdiNumber(BCcDataId aMarketMandantId, String aRrdiNumber) {
		BCcgCentralAccountEOMetadata metadata = BCcgCentralAccountEOMetadata.centralAccount;
		HibernateQuery<BCcCentralAccountEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.rrdiNumber.eq(aRrdiNumber));

		BCcCentralAccountEO centralAccountEO = findUniqueByQuery(query, false);
		return centralAccountEO;
	}

	@Override
	public BCcCentralAccountEO findCentralAccountByWebDacNumber(BCcDataId aMarketMandantId, String aWebDacNumber) {
		BCcgCentralAccountEOMetadata metadata = BCcgCentralAccountEOMetadata.centralAccount;
		HibernateQuery<BCcCentralAccountEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.webdacNumber.eq(aWebDacNumber));

		BCcCentralAccountEO centralAccountEO = findUniqueByQuery(query, false);
		return centralAccountEO;
	}

	@Override
	public BCcCentralAccountEO insertCentralAccount(BCcCentralAccountEO aCentralAccountEO) {
		return insertData(aCentralAccountEO, true);
	}

	@Override
	public void deleteCentralAccount(BCcCentralAccountEO aCentralAccountEO) {
		deleteData(aCentralAccountEO);
	}

	@Override
	public Long getCentralAccountCount(BCcDataId aMarketMandantId, String aActorType) {
		BCcgCentralAccountEOMetadata metadata = BCcgCentralAccountEOMetadata.centralAccount;
		HibernateQuery<BCcCentralAccountEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		if (aActorType != null) {
			query.where(metadata.actorType.eq(aActorType));
		}

		Long centralAccountCount = this.getCount(query);
		return centralAccountCount;
	}

	@Override
	public List<BCiCentralAccountItemOTO> getCentralAccountItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter) {
		BCcCentralAccountForGridQueryBuilder queryBuilder = createCentralAccountQueryBuilder(aMarketMandantCondition);

		HibernateQuery<BCiCentralAccountItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiCentralAccountItemOTO> centralAccountItemOTOList = findAll(query, aDataFilter);

		resolveCentralAccountItemList(centralAccountItemOTOList);

		return centralAccountItemOTOList;
	}

	private void resolveCentralAccountItemList(List<BCiCentralAccountItemOTO> aCentralAccountItemList) {

		if (aCentralAccountItemList == null || aCentralAccountItemList.isEmpty()) {
			return;
		}

		List<BCcDataId> centralAccountIdList = aCentralAccountItemList.stream()
				.map(BCiCentralAccountItemOTO::getCentralAccountId)
				.collect(Collectors.toList());

		BCcgCentralAccountProtocolSalesTypeEOMetadata metadata = BCcgCentralAccountProtocolSalesTypeEOMetadata.centralAccountProtocolSalesType;
		HibernateQuery<BCcCentralAccountProtocolSalesTypeEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.centralAccount.centralAccountId.in(centralAccountIdList, false));
		List<BCcCentralAccountProtocolSalesTypeEO> centralAccountProtocolSalesTypeList = findAll(query);

		Map<BCcDataId, List<BCcCentralAccountProtocolSalesTypeEO>> centralAccountProtocolSalesTypeMap = centralAccountProtocolSalesTypeList.stream()
				.collect(Collectors.groupingBy(e -> e.getCentralAccount().getCentralAccountId()));

		aCentralAccountItemList
				.forEach(e -> {
					List<BCcCentralAccountProtocolSalesTypeEO> centralAccountProtocolSalesTypList = centralAccountProtocolSalesTypeMap.get(e.getCentralAccountId());

					String protocolSalesTypes;
					if (centralAccountProtocolSalesTypList != null && !centralAccountProtocolSalesTypList.isEmpty()) {
						protocolSalesTypes = centralAccountProtocolSalesTypList.stream()
								.map(BCcCentralAccountProtocolSalesTypeEO::getProtocolSalesType)
								.map(elem -> BCsLocalizator.getText(elem.getLocalizationKey()))
								.sorted()
								.collect(Collectors.joining(", "));
					}
					else {
						protocolSalesTypes = null;
					}
					((BCigdCentralAccountItemOTO) e).setProtocolSalesTypes(protocolSalesTypes);
				});

	}

	@Override
	public Long getCentralAccountItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter) {
		BCcCentralAccountForGridQueryBuilder queryBuilder = createCentralAccountQueryBuilder(aMarketMandantCondition);

		HibernateQuery<BCiCentralAccountItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long itemCount = getCount(query);
		return itemCount;
	}

	private BCcCentralAccountForGridQueryBuilder createCentralAccountQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition) {

		BCcCentralAccountForGridQueryBuilder centralAccountForGridQueryBuilder = new BCcCentralAccountForGridQueryBuilder(
				aMarketMandantCondition);
		return centralAccountForGridQueryBuilder;
	}

	/* Central account protocol sales type */

	@Override
	public BCcCentralAccountProtocolSalesTypeEO getCentralAccountProtocolSalesType(
			BCcDataId aCentralAccountProtocolSalesTypeId,
			LockMode aLockMode) {
		BCcCentralAccountProtocolSalesTypeEO centralAccountProtocolSalesTypeEO = resolveData(
				BCcCentralAccountProtocolSalesTypeEO.class,
				aCentralAccountProtocolSalesTypeId,
				aLockMode);
		return centralAccountProtocolSalesTypeEO;
	}

	@Override
	public BCcCentralAccountProtocolSalesTypeEO insertCentralAccountProtocolSalesType(BCcCentralAccountProtocolSalesTypeEO aCentralAccountProtocolSalesTypeEO) {
		BCcCentralAccountProtocolSalesTypeEO centralAccountProtocolSalesTypeEO = insertData(aCentralAccountProtocolSalesTypeEO, true);
		aCentralAccountProtocolSalesTypeEO.getCentralAccount().getCentralAccountProtocolSalesTypeCollection().add(
				centralAccountProtocolSalesTypeEO);
		return centralAccountProtocolSalesTypeEO;
	}

	@Override
	public void deleteCentralAccountProtocolSalesType(BCcCentralAccountProtocolSalesTypeEO aCentralAccountProtocolSalesTypeEO) {
		aCentralAccountProtocolSalesTypeEO.getCentralAccount().getCentralAccountProtocolSalesTypeCollection().remove(
				aCentralAccountProtocolSalesTypeEO);
		deleteData(aCentralAccountProtocolSalesTypeEO);
	}

	/* Task */

	@Override
	public BCcTaskEO getTask(BCcDataId aTaskId, LockMode aLockMode) {
		return resolveData(BCcTaskEO.class, aTaskId, aLockMode);
	}

	@Override
	public BCcTaskEO insertTask(BCcTaskEO aTaskEO) {
		return insertData(aTaskEO, true);
	}

	@Override
	public void deleteTask(BCcTaskEO aTaskEO) {
		deleteData(aTaskEO);
	}

	@Override
	public List<BCcTaskEO> getTaskList(
			Collection<BCcDataId> aTaskExecutorIdCollection,
			BCnTaskState aTaskState,
			BCcDateRange aPerformedAt,
			Integer aStartIndex,
			Integer aRecordCount) {

		BCcgTaskEOMetadata metadata = BCcgTaskEOMetadata.task;
		HibernateQuery<BCcTaskEO> query = createDetachedQueryFrom(metadata);

		if (aTaskExecutorIdCollection != null) {
			query.where(metadata.taskExecutor.taskExecutorId.in(aTaskExecutorIdCollection, false));
		}

		if (aTaskState != null) {
			query.where(metadata.taskState.eq(aTaskState));
		}

		if (aPerformedAt != null) {
			query.where(metadata.performedAt.between(aPerformedAt));
		}

		List<BCcTaskEO> resultList = findAll(query, aStartIndex, aRecordCount);
		return resultList;
	}

	@Override
	public List<BCcDataId> getTaskIdList(
			Collection<BCcDataId> aTaskExecutorIdCollection,
			BCnTaskState aTaskState,
			BCcDataId aLastTaskId,
			Integer aRecordCount) {
		BCcgTaskEOMetadata metadata = BCcgTaskEOMetadata.task;
		HibernateQuery<BCcTaskEO> query = createDetachedQueryFrom(metadata);

		if (aTaskExecutorIdCollection != null) {
			query.where(metadata.taskExecutor.taskExecutorId.in(aTaskExecutorIdCollection, false));
		}

		if (aTaskState != null) {
			query.where(metadata.taskState.eq(aTaskState));
		}

		if (aLastTaskId != null) {
			query.where(metadata.taskId.gt(aLastTaskId));
		}

		query.orderBy(metadata.createdAt.asc());
		List<BCcDataId> resultList = findAll(query.select(metadata.taskId), null, aRecordCount);
		return resultList;
	}


	/* Task Executor */

	@Override
	public BCcTaskExecutorEO getTaskExecutor(BCcDataId aTaskExecutorId, LockMode aLockMode) {
		return resolveData(BCcTaskExecutorEO.class, aTaskExecutorId, aLockMode);
	}

	@Override
	public BCcTaskExecutorEO findTaskExecutor(BCcDataId aTaskExecutorId, LockMode aLockMode) {
		BCcgTaskExecutorEOMetadata metadata = BCcgTaskExecutorEOMetadata.taskExecutor;
		HibernateQuery<BCcTaskExecutorEO> query = createDetachedQueryFrom(metadata);

		if (aLockMode != null) {
			query.setLockMode(metadata, aLockMode);
		}

		query.where(metadata.taskExecutorId.eq(aTaskExecutorId));
		return findUniqueByQuery(query, false);
	}

	@Override
	public BCcTaskExecutorEO insertTaskExecutor(BCcTaskExecutorEO aTaskExecutorEO) {
		return insertData(aTaskExecutorEO, true);
	}

	@Override
	public void deleteTaskExecutor(BCcTaskExecutorEO aTaskExecutorEO) {
		deleteData(aTaskExecutorEO);
	}

	@Override
	public List<BCcTaskExecutorEO> getTaskExecutorList(Date aMaxCheckinDate) {
		BCcgTaskExecutorEOMetadata metadata = BCcgTaskExecutorEOMetadata.taskExecutor;
		HibernateQuery<BCcTaskExecutorEO> query = createDetachedQueryFrom(metadata);

		if (aMaxCheckinDate != null) {
			query.where(metadata.lastCheckinAt.before(aMaxCheckinDate));
		}

		List<BCcTaskExecutorEO> taskExecutorList = findAll(query);
		return taskExecutorList;
	}

	@Override
	public List<BCcDataId> getTaskExecutorIdList(BCcDateRange aCheckinDate) {
		BCcgTaskExecutorEOMetadata metadata = BCcgTaskExecutorEOMetadata.taskExecutor;
		HibernateQuery<BCcTaskExecutorEO> query = createDetachedQueryFrom(metadata);

		if (aCheckinDate != null) {
			query.where(metadata.lastCheckinAt.between(aCheckinDate));
		}

		List<BCcDataId> taskExecutorList = findAll(query.select(metadata.taskExecutorId));
		return taskExecutorList;
	}

	/* Task Hazelcast Queue Item */

	@Override
	public BCcTaskHazelcastQueueItemEO getTaskHazelcastQueueItem(BCcDataId aTaskHazelcastQueueItemId, LockMode aLockMode) {
		return resolveData(BCcTaskHazelcastQueueItemEO.class, aTaskHazelcastQueueItemId, aLockMode);
	}

	@Override
	public BCcTaskHazelcastQueueItemEO insertTaskHazelcastQueueItem(BCcTaskHazelcastQueueItemEO aTaskHazelcastQueueItemEO) {
		return insertData(aTaskHazelcastQueueItemEO, true);
	}

	@Override
	public void deleteTaskHazelcastQueueItem(BCcTaskHazelcastQueueItemEO aTaskHazelcastQueueItemEO) {
		deleteData(aTaskHazelcastQueueItemEO);
	}

	@Override
	public List<BCcTaskHazelcastQueueItemEO> getTaskHazelcastQueueItemList(Collection<BCcDataId> aTaskHazelcastQueueItemIdList) {
		BCcgTaskHazelcastQueueItemEOMetadata metadata = BCcgTaskHazelcastQueueItemEOMetadata.taskHazelcastQueueItem;
		HibernateQuery<BCcTaskHazelcastQueueItemEO> query = createDetachedQueryFrom(metadata);

		if (aTaskHazelcastQueueItemIdList != null) {
			query.where(metadata.taskHazelcastQueueItemId.in(aTaskHazelcastQueueItemIdList, false));
		}

		List<BCcTaskHazelcastQueueItemEO> result = findAll(query);
		return result;
	}

	@Override
	public List<BCcDataId> getTaskHazelcastQueueItemIdList() {
		BCcgTaskHazelcastQueueItemEOMetadata metadata = BCcgTaskHazelcastQueueItemEOMetadata.taskHazelcastQueueItem;
		HibernateQuery<BCcTaskHazelcastQueueItemEO> query = createDetachedQueryFrom(metadata);

		List<BCcDataId> result = findAll(query.select(metadata.taskHazelcastQueueItemId));
		return result;
	}

	/* Transaction */

	@Override
	public BCcTransactionEO getTransaction(BCcDataId aTransactionId, LockMode aLockMode) {
		BCcTransactionEO transactionEO = resolveData(BCcTransactionEO.class, aTransactionId, aLockMode);
		return transactionEO;
	}

	@Override
	public BCcTransactionEO insertTransaction(BCcTransactionEO aTransactionEO) {
		BCcTransactionEO transactionEO = insertData(aTransactionEO, true);
		return transactionEO;
	}

	@Override
	public void deleteTransaction(BCcTransactionEO aTransactionEO) {

		BCcgTransactionEOMetadata transactionMetadata = BCcgTransactionEOMetadata.transaction;

		BCsQueryDslDaoUtils.processReferencedData(
				transactionMetadata,
				transactionMetadata.parentTransaction.transactionId,
				aTransactionEO.getTransactionId(),
				aSlaveTransactionEO -> {
					aSlaveTransactionEO.setParentTransaction(null);
					deleteTransaction(aSlaveTransactionEO);
				},
				getQueryDslTemplate());

		BCsQueryDslDaoUtils.processReferencedData(
				BCcgProtocolSolicitationTransactionEOMetadata.protocolSolicitationTransaction,
				BCcgProtocolSolicitationTransactionEOMetadata.protocolSolicitationTransaction.transaction.transactionId,
				aTransactionEO.getTransactionId(),
				aProtocolSolicitationTransactionEO -> {
					BCcProtocolSolicitationEO protocolSolicitationEO = aProtocolSolicitationTransactionEO.getProtocolSolicitation();
					aProtocolSolicitationTransactionEO.setProtocolSolicitation(null);
					if (protocolSolicitationEO != null) {
						protocolSolicitationEO.setProtocolSolicitationTransaction(null);
						if (protocolSolicitationEO.getProtocolRequestSolicitation() == null) {
							deleteData(protocolSolicitationEO);
						}
					}
				},
				getQueryDslTemplate());

		BCsQueryDslDaoUtils.deleteReferents(
				Arrays.asList(
						BCcgProtocolBaseConditionCarModelTransactionEOMetadata.protocolBaseConditionCarModelTransaction,
						BCcgProtocolRequestCarModelVersionTransactionEOMetadata.protocolRequestCarModelVersionTransaction,
						BCcgProtocolRequestCarModelOptionTransactionEOMetadata.protocolRequestCarModelOptionTransaction,
						BCcgProtocolCarModelVersionTransactionEOMetadata.protocolCarModelVersionTransaction,
						BCcgProtocolCarModelOptionTransactionEOMetadata.protocolCarModelOptionTransaction,
						BCcgProtocolCarModelTransactionEOMetadata.protocolCarModelTransaction,
						BCcgProtocolTransactionEOMetadata.protocolTransaction,
						BCcgCarModelTransactionEOMetadata.carModelTransaction,
						BCcgBonusPaymentTransactionEOMetadata.bonusPaymentTransaction,
						BCcgFinancialApprovalTypeAuthorizationTransactionEOMetadata.financialApprovalTypeAuthorizationTransaction,
						BCcgProtocolSolicitationTransactionEOMetadata.protocolSolicitationTransaction,
						BCcgProtocolModificationDescriptorTransactionEOMetadata.protocolModificationDescriptorTransaction,
						BCcgProtocolMassModificationCarModelTransactionEOMetadata.protocolMassModificationCarModelTransaction,
						BCcgProtocolMassModificationCarModelDiscountReferenceTransactionEOMetadata.protocolMassModificationCarModelDiscountReferenceTransaction),
				Arrays.asList(
						BCcgProtocolBaseConditionCarModelTransactionEOMetadata.protocolBaseConditionCarModelTransaction.transaction.transactionId,
						BCcgProtocolRequestCarModelVersionTransactionEOMetadata.protocolRequestCarModelVersionTransaction.transaction.transactionId,
						BCcgProtocolRequestCarModelOptionTransactionEOMetadata.protocolRequestCarModelOptionTransaction.transaction.transactionId,
						BCcgProtocolCarModelVersionTransactionEOMetadata.protocolCarModelVersionTransaction.transaction.transactionId,
						BCcgProtocolCarModelOptionTransactionEOMetadata.protocolCarModelOptionTransaction.transaction.transactionId,
						BCcgProtocolCarModelTransactionEOMetadata.protocolCarModelTransaction.transaction.transactionId,
						BCcgProtocolTransactionEOMetadata.protocolTransaction.transaction.transactionId,
						BCcgCarModelTransactionEOMetadata.carModelTransaction.transaction.transactionId,
						BCcgBonusPaymentTransactionEOMetadata.bonusPaymentTransaction.transaction.transactionId,
						BCcgFinancialApprovalTypeAuthorizationTransactionEOMetadata.financialApprovalTypeAuthorizationTransaction.transaction.transactionId,
						BCcgProtocolSolicitationTransactionEOMetadata.protocolSolicitationTransaction.transaction.transactionId,
						BCcgProtocolModificationDescriptorTransactionEOMetadata.protocolModificationDescriptorTransaction.transaction.transactionId,
						BCcgProtocolMassModificationCarModelTransactionEOMetadata.protocolMassModificationCarModelTransaction.transaction.transactionId,
						BCcgProtocolMassModificationCarModelDiscountReferenceTransactionEOMetadata.protocolMassModificationCarModelDiscountReferenceTransaction.transaction.transactionId),
				aTransactionEO.getTransactionId(),
				getQueryDslTemplate(),
				getHibernateTemplate());

		deleteData(aTransactionEO);
	}

	@Override
	public List<BCcTransactionEO> getTransactionList(
			Date aCreateStartDate,
			Date aCreateEndDate,
			Boolean aParentTransactionExist,
			Integer aStartIndex,
			Integer aRecordCount) {

		BCcgTransactionEOMetadata metadata = BCcgTransactionEOMetadata.transaction;
		HibernateQuery<BCcTransactionEO> query = createDetachedQueryFrom(metadata);

		if (aCreateStartDate != null) {
			query.where(metadata.createDate.goe(aCreateStartDate));
		}
		if (aCreateEndDate != null) {
			query.where(metadata.createDate.loe(aCreateEndDate));
		}
		if (aParentTransactionExist != null) {
			if (aParentTransactionExist) {
				query.where(metadata.parentTransaction.isNotNull());
			}
			else {
				query.where(metadata.parentTransaction.isNull());
			}
		}

		List<BCcTransactionEO> transactionList = findAll(query, aStartIndex, aRecordCount);
		return transactionList;
	}

	@Override
	public BCcSystemSharedLockEO getSystemSharedLock(String aSharedLockCode, LockMode aLockMode) {

		BCcgSystemSharedLockEOMetadata metadata = BCcgSystemSharedLockEOMetadata.systemSharedLock;
		HibernateQuery<BCcSystemSharedLockEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.systemSharedLockCode.eq(aSharedLockCode));

		query.setLockMode(metadata, aLockMode);
		BCcSystemSharedLockEO systemSharedLockEO = findUniqueByQuery(query, true);
		return systemSharedLockEO;
	}

}
