package com.bcpraha.prj.psafs.dal.dao.customer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.querydsl.query.BCcBeanTransformer;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.common.spring.orm.hibernate.BCsQueryDslDaoUtils;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerPaymentTermStateCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerProtocolCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerLeaserType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationKind;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolStateCondition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCustomerInterestItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.customerbranch.BCiCustomerBranchItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.customerorigin.BCiCustomerOriginItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCcgdCustomerPaymentTermApprovalAuthorizationFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPaymentTermApprovalAuthorizationFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPaymentTermApprovalFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPaymentTermFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPersonItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerRrdiNumberRelationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerSubsidiaryItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCigdCustomerItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCigdCustomerPaymentTermApprovalFlatItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCsProtocolDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcgContactEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcgContactParticipantEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcConsentToPersonalDataProcessingEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBranchEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBranchGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessClassificationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessTypeConversionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessTypeEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCarPoolEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCarPoolProfileEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCarPoolProfileLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerClassificationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCustomerInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerDvlaEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerForGridEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerNumberSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalItemEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonOptInEmailEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonResponsiblePersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerProtocolStatisticsEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRelationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerReportDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerReportDocumentItemEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRrdiNumberEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerTrafficLightEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerLeaserLogEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerLogEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgConsentToPersonalDataProcessingEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerBranchEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerBranchGroupEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerBusinessClassificationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerBusinessTypeConversionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerBusinessTypeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerCarPoolProfileEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerCarPoolProfileLeaserEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerCategoryEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerClassificationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerCustomerInterestEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerInterestEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerInterestGroupEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerLeaserEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerNumberSequenceEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerOriginEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerOriginGroupEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerPaymentTermApprovalAuthorizationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerPaymentTermApprovalItemEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerPaymentTermEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerPaymentTermSequenceEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerPersonEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerPersonInterestEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerPersonResponsiblePersonEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerRelationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerReportDocumentEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerReportDocumentItemEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerRrdiNumberEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerSalesAreaEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerTrafficLightEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgExternalCustomerEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgExternalCustomerLeaserEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgExternalCustomerPersonEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcgArcadActorEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestSolicitationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolTypeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgKamDistrictEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgSalesAreaEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgUserEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.Tuple;
import com.querydsl.core.group.GroupBy;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.core.types.dsl.NumberExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCustomerDAO}
 * </p>
 * <p>
 * Description: Customer DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/29/2020 9:48 AM
 */
@Repository
public class BCcCustomerDAO extends BCcCommonDAO implements BCiCustomerDAO {

	@Override
	public BCcCustomerClassificationEO getCustomerClassification(BCcDataId aCustomerClassificationId) {
		BCcCustomerClassificationEO customerClassificationEO = resolveData(
				BCcCustomerClassificationEO.class,
				aCustomerClassificationId,
				LockMode.NONE);
		return customerClassificationEO;
	}

	@Override
	public BCcCustomerClassificationEO getCustomerClassification(BCcDataId aMarketId, String aCustomerClassificationCode) {

		BCcgCustomerClassificationEOMetadata metadata = BCcgCustomerClassificationEOMetadata.customerClassification;
		HibernateQuery<BCcCustomerClassificationEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.market.marketId.eq(aMarketId));
		query.where(metadata.customerClassificationCode.eq(aCustomerClassificationCode));

		BCcCustomerClassificationEO customerClassificationEO = findUniqueByQuery(query, true);

		return customerClassificationEO;
	}

	@Override
	public List<BCcCustomerClassificationEO> getCustomerClassificationList(BCcDataId aMarketId, BCnCustomerCareType aCustomerCareType) {

		BCcgCustomerClassificationEOMetadata metadata = BCcgCustomerClassificationEOMetadata.customerClassification;
		HibernateQuery<BCcCustomerClassificationEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.market.marketId.eq(aMarketId));

		if (aCustomerCareType != null) {
			query.where(metadata.customerCareType.eq(aCustomerCareType));
		}

		query.orderBy(metadata.customerClassificationName.asc());

		List<BCcCustomerClassificationEO> customerClassificationList = findAll(query);
		return customerClassificationList;
	}

	@Override
	public BCcCustomerBusinessTypeEO getCustomerBusinessType(BCcDataId aCustomerBusinessTypeId) {
		BCcCustomerBusinessTypeEO customerBusinessTypeEO = resolveData(BCcCustomerBusinessTypeEO.class, aCustomerBusinessTypeId, LockMode.NONE);
		return customerBusinessTypeEO;
	}

	@Override
	public BCcCustomerBusinessTypeEO findCustomerBusinessType(BCnCustomerCareType aCustomerCareType, String aCustomerBusinessTypeCode) {
		BCcgCustomerBusinessTypeEOMetadata metadata = BCcgCustomerBusinessTypeEOMetadata.customerBusinessType;
		HibernateQuery<BCcCustomerBusinessTypeEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.customerCareType.eq(aCustomerCareType));
		query.where(metadata.customerBusinessTypeCode.eq(aCustomerBusinessTypeCode));

		BCcCustomerBusinessTypeEO customerBusinessTypeEO = findUniqueByQuery(query, false);
		return customerBusinessTypeEO;
	}

	@Override
	public List<BCcCustomerBusinessTypeEO> getCustomerBusinessTypeList(Boolean aIsInternational, BCnCustomerCareType aCustomerCareType) {
		BCcgCustomerBusinessTypeEOMetadata metadata = BCcgCustomerBusinessTypeEOMetadata.customerBusinessType;
		HibernateQuery<BCcCustomerBusinessTypeEO> query = createDetachedQueryFrom(metadata);

		if (aIsInternational != null) {
			query.where(metadata.isInternational.eq(aIsInternational));
		}

		if (aCustomerCareType != null) {
			query.where(metadata.customerCareType.eq(aCustomerCareType));
		}

		return findAll(query);
	}

	@Override
	public BCcCustomerBusinessTypeConversionEO findCustomerBusinessTypeConversion(
			BCcDataId aSourceCustomerBusinessTypeId,
			BCnCustomerCareType aSourceCustomerCareType,
			BCnCustomerCareType aTargetCustomerCareType) {

		BCcgCustomerBusinessTypeConversionEOMetadata metadata = BCcgCustomerBusinessTypeConversionEOMetadata.customerBusinessTypeConversion;
		HibernateQuery<BCcCustomerBusinessTypeConversionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.sourceCustomerBusinessType.customerBusinessTypeId.eq(aSourceCustomerBusinessTypeId));
		query.where(metadata.sourceCustomerCareType.eq(aSourceCustomerCareType));
		query.where(metadata.targetCustomerCareType.eq(aTargetCustomerCareType));

		BCcCustomerBusinessTypeConversionEO customerBusinessTypeConversionEO = findUniqueByQuery(query, false);
		return customerBusinessTypeConversionEO;
	}

	@Override
	public BCcCustomerBusinessClassificationEO getCustomerBusinessClassification(BCcDataId aCustomerBusinessClassificationId) {
		BCcCustomerBusinessClassificationEO customerBusinessClassificationEO = resolveData(
				BCcCustomerBusinessClassificationEO.class,
				aCustomerBusinessClassificationId,
				LockMode.NONE);
		return customerBusinessClassificationEO;
	}

	@Override
	public List<BCcCustomerBusinessClassificationEO> getCustomerBusinessClassificationList(BCcDataId aMarketId) {
		BCcgCustomerBusinessClassificationEOMetadata metadata = BCcgCustomerBusinessClassificationEOMetadata.customerBusinessClassification;
		HibernateQuery<BCcCustomerBusinessClassificationEO> query = createDetachedQueryFrom(metadata);

		if (aMarketId != null) {
			query.where(metadata.market.marketId.eq(aMarketId));
		}

		return findAll(query);
	}

	@Override
	public BCcCustomerCategoryEO getCustomerCategory(BCcDataId aCustomerCategoryId) {
		BCcCustomerCategoryEO customerCategoryEO = resolveData(BCcCustomerCategoryEO.class, aCustomerCategoryId, LockMode.NONE);
		return customerCategoryEO;
	}

	@Override
	public BCcCustomerCategoryEO findCustomerCategory(String aCustomerCategoryCode) {
		BCcgCustomerCategoryEOMetadata metadata = BCcgCustomerCategoryEOMetadata.customerCategory;
		HibernateQuery<BCcCustomerCategoryEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.customerCategoryCode.eq(aCustomerCategoryCode));

		return findUniqueByQuery(query, false);
	}

	@Override
	public List<BCcCustomerCategoryEO> getCustomerCategoryList() {
		BCcgCustomerCategoryEOMetadata metadata = BCcgCustomerCategoryEOMetadata.customerCategory;
		HibernateQuery<BCcCustomerCategoryEO> query = createDetachedQueryFrom(metadata);

		return findAll(query);
	}

	@Override
	public BCcCustomerTrafficLightEO getCustomerTrafficLight(BCcDataId aCustomerTrafficLightId) {
		BCcCustomerTrafficLightEO customerTrafficLightEO = resolveData(BCcCustomerTrafficLightEO.class, aCustomerTrafficLightId, LockMode.NONE);
		return customerTrafficLightEO;
	}

	@Override
	public BCcCustomerTrafficLightEO findCustomerTrafficLight(Boolean aIsInternational, String aCustomerTrafficLightCode) {
		BCcgCustomerTrafficLightEOMetadata metadata = BCcgCustomerTrafficLightEOMetadata.customerTrafficLight;
		HibernateQuery<BCcCustomerTrafficLightEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.isInternational.eq(aIsInternational));
		query.where(metadata.customerTrafficLightCode.eq(aCustomerTrafficLightCode));

		return findUniqueByQuery(query, false);
	}

	@Override
	public List<BCcCustomerTrafficLightEO> getCustomerTrafficLightList(Boolean aIsInternational) {
		BCcgCustomerTrafficLightEOMetadata metadata = BCcgCustomerTrafficLightEOMetadata.customerTrafficLight;
		HibernateQuery<BCcCustomerTrafficLightEO> query = createDetachedQueryFrom(metadata);

		if (aIsInternational != null) {
			query.where(metadata.isInternational.eq(aIsInternational));
		}

		return findAll(query);
	}

	@Override
	public BCcCustomerOriginEO getCustomerOrigin(BCcDataId aCustomerOriginId, LockMode aLockMode) {
		BCcCustomerOriginEO customerOriginEO = resolveData(BCcCustomerOriginEO.class, aCustomerOriginId, aLockMode);
		return customerOriginEO;
	}

	@Override
	public boolean resolveIsCustomerOriginReferenced(BCcDataId aCustomerOriginId) {
		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(Collections.singletonList(
						BCcgCustomerEOMetadata.customer)),
				new ArrayList<>(Collections.singletonList(
						BCcgCustomerEOMetadata.customer.customerOrigin.customerOriginId)),
				aCustomerOriginId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public BCcCustomerOriginEO insertCustomerOrigin(BCcCustomerOriginEO aCustomerOriginEO) {
		BCcCustomerOriginEO customerOriginEO = insertData(aCustomerOriginEO, true);
		return customerOriginEO;
	}

	@Override
	public void deleteCustomerOrigin(BCcCustomerOriginEO aCustomerOriginEO) {
		deleteData(aCustomerOriginEO);
	}

	@Override
	public List<BCcCustomerOriginEO> getCustomerOriginList(
			BCcDataId aMarketId,
			BCcDataId aCustomerOriginGroupId,
			BCnCustomerCareType aCustomerCareType,
			Boolean aActive,
			String aCustomerOriginName,
			String aCustomerOriginCode,
			String aExternalCustomerOriginCode) {

		BCcgCustomerOriginEOMetadata metadata = BCcgCustomerOriginEOMetadata.customerOrigin;
		HibernateQuery<BCcCustomerOriginEO> query = createDetachedQueryFrom(metadata);

		if (aMarketId != null) {
			query.where(metadata.customerOriginGroup.market.marketId.eq(aMarketId));
		}
		if (aCustomerOriginGroupId != null) {
			query.where(metadata.customerOriginGroup.customerOriginGroupId.eq(aCustomerOriginGroupId));
		}

		if (aCustomerCareType != null) {
			query.where(metadata.customerOriginGroup.customerCareType.eq(aCustomerCareType));
		}

		if (aActive != null) {
			query.where(metadata.active.eq(aActive));
		}
		if (aCustomerOriginName != null) {
			query.where(metadata.customerOriginName.eq(aCustomerOriginName));
		}
		if (aCustomerOriginCode != null) {
			query.where(metadata.customerOriginCode.eq(aCustomerOriginCode));
		}
		if (aExternalCustomerOriginCode != null) {
			query.where(metadata.externalCustomerOriginCode.eq(aExternalCustomerOriginCode));
		}

		query.orderBy(metadata.customerOriginName.asc());

		List<BCcCustomerOriginEO> customerOriginList = findAll(query);
		return customerOriginList;
	}

	@Override
	public List<BCiCustomerOriginItemOTO> getCustomerOriginItemList(BCiMarketCondition aMarketCondition, BCiDataFilterITO<?> aDataFilter) {
		BCcCustomerOriginQueryBuilder queryBuilder = createCustomerOriginQueryBuilder(aMarketCondition);
		HibernateQuery<BCiCustomerOriginItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, true, true);

		List<BCiCustomerOriginItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getCustomerOriginItemCount(BCiMarketCondition aMarketCondition, BCiDataFilterITO<?> aDataFilter) {
		BCcCustomerOriginQueryBuilder queryBuilder = createCustomerOriginQueryBuilder(aMarketCondition);
		HibernateQuery<BCiCustomerOriginItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcCustomerOriginQueryBuilder createCustomerOriginQueryBuilder(BCiMarketCondition aMarketCondition) {
		BCcCustomerOriginQueryBuilder queryBuilder = new BCcCustomerOriginQueryBuilder(aMarketCondition);
		return queryBuilder;
	}

	@Override
	public BCcCustomerOriginGroupEO getCustomerOriginGroup(BCcDataId aCustomerOriginGroupId) {
		BCcCustomerOriginGroupEO customerOriginGroupEO = resolveData(BCcCustomerOriginGroupEO.class, aCustomerOriginGroupId, LockMode.NONE);
		return customerOriginGroupEO;
	}

	@Override
	public BCcCustomerOriginGroupEO insertCustomerOriginGroup(BCcCustomerOriginGroupEO aCustomerOriginGroupEO) {
		BCcCustomerOriginGroupEO customerOriginGroupEO = insertData(aCustomerOriginGroupEO, true);
		return customerOriginGroupEO;
	}

	@Override
	public List<BCcCustomerOriginGroupEO> getCustomerOriginGroupList(
			BCcDataId aMarketId,
			BCnCustomerCareType aCustomerCareType,
			Boolean aActive) {

		BCcgCustomerOriginGroupEOMetadata metadata = BCcgCustomerOriginGroupEOMetadata.customerOriginGroup;
		HibernateQuery<BCcCustomerOriginGroupEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.market.marketId.eq(aMarketId));

		if (aCustomerCareType != null) {
			query.where(metadata.customerCareType.eq(aCustomerCareType));
		}

		if (aActive != null) {
			BCcgCustomerOriginEOMetadata customerOriginMetadata = BCcgCustomerOriginEOMetadata.customerOrigin;
			HibernateQuery<BCcCustomerOriginEO> subQuery = createDetachedQueryFrom(customerOriginMetadata);

			subQuery.select(metadata.customerOriginGroupId);
			subQuery.where(customerOriginMetadata.customerOriginGroup.customerOriginGroupId.eq(metadata.customerOriginGroupId));
			subQuery.where(customerOriginMetadata.active.eq(aActive));

			query.where(subQuery.exists());
		}

		query.orderBy(metadata.customerOriginGroupName.asc());

		List<BCcCustomerOriginGroupEO> customerOriginList = findAll(query);
		return customerOriginList;
	}

	@Override
	public BCcCustomerDvlaEO getCustomerDvla(BCcDataId aCustomerDvlaId, LockMode aLockMode) {
		BCcCustomerDvlaEO data = resolveData(BCcCustomerDvlaEO.class, aCustomerDvlaId, aLockMode);
		return data;
	}

	@Override
	public BCcCustomerDvlaEO insertCustomerDvla(BCcCustomerDvlaEO aCustomerDvlaEO) {
		BCcCustomerDvlaEO customerDvlaEO = insertData(aCustomerDvlaEO, true);
		customerDvlaEO.getCustomer().getCustomerDvlaCollection().add(customerDvlaEO);

		return customerDvlaEO;
	}

	@Override
	public void deleteCustomerDvla(BCcCustomerDvlaEO aCustomerDvlaEO) {
		aCustomerDvlaEO.getCustomer().getCustomerDvlaCollection().remove(aCustomerDvlaEO);
		deleteData(aCustomerDvlaEO);
	}

	@Override
	public BCcCustomerInterestEO getCustomerInterest(BCcDataId aCustomerInterestId, LockMode aLockMode) {
		BCcCustomerInterestEO customerInterestEO = resolveData(BCcCustomerInterestEO.class, aCustomerInterestId, aLockMode);
		return customerInterestEO;
	}

	@Override
	public BCcCustomerInterestEO findCustomerInterest(
			BCcDataId aCustomerInterestGroupId,
			String aCustomerInterestCode,
			String aCustomerInterestName) {

		BCcgCustomerInterestEOMetadata metadata = BCcgCustomerInterestEOMetadata.customerInterest;
		HibernateQuery<BCcCustomerInterestEO> query = createDetachedQueryFrom(metadata);

		if (aCustomerInterestGroupId != null) {
			query.where(metadata.customerInterestGroup.customerInterestGroupId.eq(aCustomerInterestGroupId));
		}

		if (aCustomerInterestCode != null) {
			query.where(metadata.customerInterestCode.eq(aCustomerInterestCode));
		}

		if (aCustomerInterestName != null) {
			query.where(metadata.customerInterestName.eq(aCustomerInterestName));
		}

		BCcCustomerInterestEO result = findUniqueByQuery(query, false);
		return result;
	}

	@Override
	public BCcCustomerInterestEO insertCustomerInterest(BCcCustomerInterestEO aCustomerInterestEO) {
		BCcCustomerInterestEO customerInterestEO = insertData(aCustomerInterestEO, true);
		return customerInterestEO;
	}

	@Override
	public void deleteCustomerInterest(BCcCustomerInterestEO aCustomerInterestEO) {
		deleteData(aCustomerInterestEO);
	}

	@Override
	public boolean resolveIsCustomerInterestReferenced(BCcDataId aCustomerInterestId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(Arrays.asList(
						BCcgCustomerCustomerInterestEOMetadata.customerCustomerInterest,
						BCcgCustomerPersonInterestEOMetadata.customerPersonInterest)),
				new ArrayList<>(Arrays.asList(
						BCcgCustomerCustomerInterestEOMetadata.customerCustomerInterest.customerInterest.customerInterestId,
						BCcgCustomerPersonInterestEOMetadata.customerPersonInterest.customerInterest.customerInterestId)),
				aCustomerInterestId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public List<BCcCustomerInterestEO> getCustomerInterestList(
			BCcDataId aMarketId,
			BCnCustomerInterestType aCustomerInterestType,
			Boolean aActive) {

		BCcgCustomerInterestEOMetadata metadata = BCcgCustomerInterestEOMetadata.customerInterest;
		HibernateQuery<BCcCustomerInterestEO> query = createDetachedQueryFrom(metadata);

		BCcgCustomerInterestGroupEOMetadata customerInterestGroupMetadata = BCcgCustomerInterestGroupEOMetadata.customerInterestGroup;
		query.innerJoin(metadata.customerInterestGroup, customerInterestGroupMetadata);

		query.where(customerInterestGroupMetadata.market.marketId.eq(aMarketId));

		if (aCustomerInterestType != null) {
			query.where(customerInterestGroupMetadata.customerInterestType.eq(aCustomerInterestType));
		}
		if (aActive != null) {
			query.where(metadata.active.eq(aActive));
		}

		query.orderBy(customerInterestGroupMetadata.customerInterestGroupName.asc());
		query.orderBy(metadata.customerInterestName.asc());

		List<BCcCustomerInterestEO> customerInterestList = findAll(query);
		return customerInterestList;
	}

	@Override
	public List<BCiCustomerInterestItemOTO> getCustomerInterestItemList(
			BCcDataId aMarketId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerInterestForGridQueryBuilder queryBuilder = createCustomerInterestForGridQueryBuilder(aMarketId);
		HibernateQuery<BCiCustomerInterestItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiCustomerInterestItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getCustomerInterestItemCount(BCcDataId aMarketId, BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerInterestForGridQueryBuilder queryBuilder = createCustomerInterestForGridQueryBuilder(aMarketId);
		HibernateQuery<BCiCustomerInterestItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);

		return count;
	}

	private BCcCustomerInterestForGridQueryBuilder createCustomerInterestForGridQueryBuilder(BCcDataId aMarketId) {
		BCcCustomerInterestForGridQueryBuilder queryBuilder = new BCcCustomerInterestForGridQueryBuilder(aMarketId);
		return queryBuilder;
	}

	@Override
	public BCcCustomerInterestGroupEO getCustomerInterestGroup(BCcDataId aCustomerInterestGroupId, LockMode aLockMode) {

		BCcCustomerInterestGroupEO result = resolveData(BCcCustomerInterestGroupEO.class, aCustomerInterestGroupId, aLockMode);
		return result;
	}

	@Override
	public List<BCcCustomerInterestGroupEO> getCustomerInterestGroupList(
			BCcDataId aMarketId,
			BCnCustomerInterestType aCustomerInterestType) {

		BCcgCustomerInterestGroupEOMetadata metadata = BCcgCustomerInterestGroupEOMetadata.customerInterestGroup;
		HibernateQuery<BCcCustomerInterestGroupEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.market.marketId.eq(aMarketId));

		if (aCustomerInterestType != null) {
			query.where(metadata.customerInterestType.eq(aCustomerInterestType));
		}

		query.orderBy(metadata.customerInterestGroupName.asc());

		List<BCcCustomerInterestGroupEO> customerInterestGroupList = findAll(query);
		return customerInterestGroupList;
	}

	@Override
	public BCcCustomerBranchEO getCustomerBranch(BCcDataId aCustomerBranchId, LockMode aLockMode) {
		BCcCustomerBranchEO customerBranchEO = resolveData(BCcCustomerBranchEO.class, aCustomerBranchId, aLockMode);
		return customerBranchEO;
	}

	@Override
	public BCcCustomerBranchEO findCustomerBranch(BCcDataId aMarketId, String aCustomerBranchCode) {
		BCcgCustomerBranchEOMetadata metadata = BCcgCustomerBranchEOMetadata.customerBranch;
		HibernateQuery<BCcCustomerBranchEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.customerBranchGroup.market.marketId.eq(aMarketId));
		query.where(metadata.customerBranchCode.eq(aCustomerBranchCode));

		BCcCustomerBranchEO customerBranchEO = findUniqueByQuery(query, false);
		return customerBranchEO;
	}

	@Override
	public BCcCustomerBranchEO findCustomerBranchByExternalCode(
			BCcDataId aMarketId,
			String aExternalCustomerBranchCode) {
		BCcgCustomerBranchEOMetadata metadata = BCcgCustomerBranchEOMetadata.customerBranch;
		HibernateQuery<BCcCustomerBranchEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.customerBranchGroup.market.marketId.eq(aMarketId));
		query.where(metadata.externalCustomerBranchCode.eq(aExternalCustomerBranchCode));

		BCcCustomerBranchEO customerBranchEO = findUniqueByQuery(query, false);
		return customerBranchEO;
	}

	@Override
	public boolean resolveIsCustomerBranchReferenced(BCcDataId aCustomerBranchId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(Collections.singletonList(
						BCcgCustomerEOMetadata.customer)),
				new ArrayList<>(Collections.singletonList(
						BCcgCustomerEOMetadata.customer.customerBranch.customerBranchId)),
				aCustomerBranchId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public BCcCustomerBranchEO insertCustomerBranch(BCcCustomerBranchEO aCustomerBranchEO) {
		BCcCustomerBranchEO customerBranchEO = insertData(aCustomerBranchEO, true);
		return customerBranchEO;
	}

	@Override
	public void deleteCustomerBranch(BCcCustomerBranchEO aCustomerBranchEO) {
		deleteData(aCustomerBranchEO);
	}

	@Override
	public List<BCcCustomerBranchEO> getCustomerBranchList(
			BCcDataId aMarketId,
			Boolean aActive,
			String aCustomerBranchName,
			String aCustomerBranchCode,
			String aExternalCustomerBranchCode) {

		BCcgCustomerBranchEOMetadata metadata = BCcgCustomerBranchEOMetadata.customerBranch;
		HibernateQuery<BCcCustomerBranchEO> query = createDetachedQueryFrom(metadata);

		BCcgCustomerBranchGroupEOMetadata customerBranchGroupMetadata = BCcgCustomerBranchGroupEOMetadata.customerBranchGroup;
		query.innerJoin(metadata.customerBranchGroup, customerBranchGroupMetadata);

		query.where(customerBranchGroupMetadata.market.marketId.eq(aMarketId));
		if (aActive != null) {
			query.where(metadata.active.eq(aActive));
		}
		if (aCustomerBranchName != null) {
			query.where(metadata.customerBranchName.eq(aCustomerBranchName));
		}
		if (aCustomerBranchCode != null) {
			query.where(metadata.customerBranchCode.eq(aCustomerBranchCode));
		}
		if (aExternalCustomerBranchCode != null) {
			query.where(metadata.externalCustomerBranchCode.eq(aExternalCustomerBranchCode));
		}

		query.orderBy(customerBranchGroupMetadata.customerBranchGroupName.asc());
		query.orderBy(metadata.customerBranchName.asc());

		List<BCcCustomerBranchEO> customerBranchList = findAll(query);
		return customerBranchList;
	}

	@Override
	public List<BCiCustomerBranchItemOTO> getCustomerBranchItemList(BCiMarketCondition aMarketCondition, BCiDataFilterITO<?> aDataFilter) {
		BCcCustomerBranchQueryBuilder queryBuilder = createCustomerBranchQueryBuilder(aMarketCondition);
		HibernateQuery<BCiCustomerBranchItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, true, true);

		List<BCiCustomerBranchItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getCustomerBranchItemCount(BCiMarketCondition aMarketCondition, BCiDataFilterITO<?> aDataFilter) {
		BCcCustomerBranchQueryBuilder queryBuilder = createCustomerBranchQueryBuilder(aMarketCondition);
		HibernateQuery<BCiCustomerBranchItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcCustomerBranchQueryBuilder createCustomerBranchQueryBuilder(BCiMarketCondition aMarketCondition) {
		BCcCustomerBranchQueryBuilder queryBuilder = new BCcCustomerBranchQueryBuilder(aMarketCondition);
		return queryBuilder;
	}

	@Override
	public BCcCustomerBranchGroupEO insertCustomerBranchGroup(BCcCustomerBranchGroupEO aCustomerBranchGroupEO) {
		BCcCustomerBranchGroupEO customerBranchGroupEO = insertData(aCustomerBranchGroupEO, true);
		return customerBranchGroupEO;
	}

	@Override
	public List<BCcCustomerBranchGroupEO> getCustomerBranchGroupList(BCcDataId aMarketId) {
		BCcgCustomerBranchGroupEOMetadata metadata = BCcgCustomerBranchGroupEOMetadata.customerBranchGroup;
		HibernateQuery<BCcCustomerBranchGroupEO> query = createDetachedQueryFrom(metadata);

		if (aMarketId != null) {
			query.where(metadata.market.marketId.eq(aMarketId));
		}

		List<BCcCustomerBranchGroupEO> customerBranchGroupList = findAll(query);
		return customerBranchGroupList;
	}

	@Override
	public BCcCustomerEO getCustomer(BCcDataId aCustomerId, LockMode aLockMode) {
		BCcCustomerEO customerEO = resolveData(BCcCustomerEO.class, aCustomerId, aLockMode);
		return customerEO;
	}

	@Override
	public BCcCustomerEO findCustomer(BCcDataId aMarketId, String aCustomerCode) {

		BCcgCustomerEOMetadata metadata = BCcgCustomerEOMetadata.customer;
		HibernateQuery<BCcCustomerEO> query = createDetachedQueryFrom(metadata);

		if (aMarketId != null) {
			query.where(metadata.market.marketId.eq(aMarketId));
		}
		query.where(metadata.customerCode.eq(aCustomerCode));

		BCcCustomerEO customerEO = findUniqueByQuery(query, false);
		return customerEO;
	}

	@Override
	public BCcCustomerEO findCustomerByNationalIdent(BCcDataId aMarketId, String aCustomerNationalIdent) {
		BCcgCustomerEOMetadata metadata = BCcgCustomerEOMetadata.customer;
		HibernateQuery<BCcCustomerEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.market.marketId.eq(aMarketId));
		query.where(metadata.customerNationalIdent.eq(aCustomerNationalIdent));

		List<BCcCustomerEO> customerList = findAll(query);
		if (customerList.isEmpty()) {
			return null;
		}

		if (customerList.size() == 1) {
			return customerList.get(0);
		}

		BCcCustomerEO customerEO = customerList.stream()
				.filter(e -> BCnCustomerRelationType.MASTER.equals(e.getCustomerRelationType())
						|| BCnCustomerRelationType.NONE.equals(e.getCustomerRelationType()))
				.reduce((aElement, aOtherElement) -> {
					throw createDataNotFoundException(
							"Single master/stand alone customer was not found! [" + aMarketId + "],[" + aCustomerNationalIdent + "]!");
				}).orElse(null);

		return customerEO;
	}

	@Override
	public BCcCustomerEO findCustomerByRrdi(BCcDataId aMarketMandantId, String aRrdiNumber, Date aReferenceDate) {
		BCcgCustomerRrdiNumberEOMetadata metadata = BCcgCustomerRrdiNumberEOMetadata.customerRrdiNumber;
		HibernateQuery<BCcCustomerEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.rrdiNumber.eq(aRrdiNumber));

		if (aReferenceDate == null) {
			query.where(metadata.active.eq(true));
		}
		else {
			query.where(metadata.createdAt.loe(aReferenceDate));
			query.where(metadata.deactivatedAt.isNull().or(metadata.deactivatedAt.goe(aReferenceDate)));
		}

		BCcCustomerEO customerEO = findUniqueByQuery(query.select(metadata.customer), false);
		return customerEO;
	}

	@Override
	public boolean resolveIsCustomerReferenced(BCcDataId aCustomerId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(Arrays.asList(
						BCcgContactEOMetadata.contact,
						BCcgCustomerRelationEOMetadata.customerRelation,
						BCcgCustomerRelationEOMetadata.customerRelation)),
				new ArrayList<>(Arrays.asList(
						BCcgContactEOMetadata.contact.customer.customerId,
						BCcgCustomerRelationEOMetadata.customerRelation.masterCustomer.customerId,
						BCcgCustomerRelationEOMetadata.customerRelation.slaveCustomer.customerId)),
				aCustomerId,
				getQueryDslTemplate());

		if (referenced) {
			return true;
		}

		BCcCustomerEO customerEO = resolveData(BCcCustomerEO.class, aCustomerId, LockMode.NONE);

		Collection<BCcCustomerPersonEO> customerPersonCollection = customerEO.getCustomerPersonCollection();
		for (BCcCustomerPersonEO customerPersonEO : customerPersonCollection) {
			boolean customerPersonReferenced = resolveIsCustomerPersonReferenced(customerPersonEO.getCustomerPersonId());
			if (customerPersonReferenced) {
				return true;
			}
		}

		return false;
	}

	@Override
	public BCcCustomerEO insertCustomer(BCcCustomerEO aCustomerEO) {
		BCcCustomerEO customerEO = insertData(aCustomerEO, true);
		return customerEO;
	}

	@Override
	public void deleteCustomer(BCcCustomerEO aCustomerEO) {
		deleteData(aCustomerEO);
	}

	@Override
	public List<BCcCustomerEO> getCustomerList(Collection<BCcDataId> aCustomerIdCollection) {

		BCcgCustomerEOMetadata metadata = BCcgCustomerEOMetadata.customer;
		HibernateQuery<BCcCustomerEO> query = createDetachedQueryFrom(metadata);

		if (aCustomerIdCollection != null) {
			query.where(metadata.customerId.in(aCustomerIdCollection, false));
		}

		List<BCcCustomerEO> recordList = findAll(query);
		return recordList;
	}

	@Override
	public List<BCcCustomerEO> getCustomerList(
			BCcDataId aMarketId,
			String aCustomerNationalIdent,
			String aCustomerVatIdent,
			String aDunsNumber,
			Boolean aMasterCustomerExists) {
		BCcgCustomerEOMetadata metadata = BCcgCustomerEOMetadata.customer;
		HibernateQuery<BCcCustomerEO> query = createDetachedQueryFrom(metadata);

		if (aMarketId != null) {
			query.where(metadata.market.marketId.eq(aMarketId));
		}

		if (aCustomerNationalIdent != null) {
			query.where(metadata.customerNationalIdent.eq(aCustomerNationalIdent));
		}

		if (aCustomerVatIdent != null) {
			query.where(metadata.customerVatIdent.eq(aCustomerVatIdent));
		}

		if (aDunsNumber != null) {
			query.where(metadata.dunsNumber.equalsIgnoreCase(aDunsNumber));
		}

		if (aMasterCustomerExists != null) {
			if (aMasterCustomerExists) {
				query.where(metadata.masterCustomer.isNotNull());
			}
			else {
				query.where(metadata.masterCustomer.isNull());
			}
		}

		List<BCcCustomerEO> recordList = findAll(query);
		return recordList;
	}

	@Override
	public List<BCcCustomerEO> getCustomerList(
			BCiMarketCondition aMarketCondition,
			BCcDataId aMarketId,
			BCiCustomerProtocolCondition aCustomerProtocolCondition,
			BCcDataId[] aExcludedCustomerIds,
			BCnCustomerCareType aCustomerCareType,
			BCnCustomerType[] aCustomerTypes,
			Collection<BCcDataId> aMasterCustomerRelationIdCollection,
			Collection<BCcDataId> aCustomerLeaserIdCollection,
			Collection<BCcDataId> aLeaserCustomerIdCollection, Boolean aIsLeaser,
			BCnCustomerRelationType[] aCustomerRelationTypes,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			Boolean aIsDirectCustomerCare,
			BCcDataId[] aCustomerBranchIds,
			BCcDataId[] aCustomerInterestIds,
			String[] aZipCodes,
			String aSearchPattern,
			Integer aRecordCount) {

		BCcgCustomerEOMetadata metadata = BCcgCustomerEOMetadata.customer;
		HibernateQuery<BCcCustomerEO> query = createDetachedQueryFrom(metadata);
		appendCustomerListConditions(
				query,
				metadata,
				aMarketCondition,
				aMarketId,
				aCustomerProtocolCondition,
				null,
				null,
				aExcludedCustomerIds,
				aCustomerCareType,
				aCustomerTypes,
				aMasterCustomerRelationIdCollection,
				aCustomerLeaserIdCollection,
				aLeaserCustomerIdCollection,
				aIsLeaser,
				aCustomerRelationTypes,
				aResponsibleSalesAreaKamUserIds,
				null,
				aIsDirectCustomerCare,
				aCustomerBranchIds,
				aCustomerInterestIds,
				aZipCodes, aSearchPattern);

		query.orderBy(metadata.customerLegalName.asc());
		query.orderBy(metadata.customerCode.asc());

		List<BCcCustomerEO> recordList = findAll(query, 0, aRecordCount);
		return recordList;
	}

	@Override
	public List<BCcDataId> getCustomerIdList(
			BCiMarketCondition aMarketCondition,
			BCcDataId aMarketId,
			Set<BCcDataId> aKamDistrictIdSet,
			Set<BCcDataId> aSalesAreaIdSet,
			BCnCustomerCareType aCustomerCareType,
			BCnCustomerType[] aCustomerTypes,
			BCcDataId aMasterCustomerId,
			BCnCustomerRelationType[] aCustomerRelationTypes,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			BCcDataId aCustomerClassificationId,
			Boolean aIsDirectCustomerCare,
			BCcDataId[] aCustomerBranchIds,
			BCcDataId[] aCustomerInterestIds,
			String[] aZipCodes,
			Date aCustomerDataRecalculatedAtMaxDate,
			List<BCiCustomerPaymentTermStateCondition> aCustomerPaymentTermStateConditionList,
			List<BCiProtocolStateCondition> aProtocolStateConditionList,
			Integer aMasterCustomerRelationMinCount,
			Integer aMasterCustomerRelationMaxCount,
			Integer aProtocolMinCount,
			Integer aProtocolMaxCount,
			Boolean aInvalidSlaveCustomerExists,
			Date aScoringReferenceProtocolRequestSolicitationExpirationMaxDate,
			String aSearchPattern,
			BCcDataId aMinimalCustomerId,
			Integer aRecordCount) {

		BCcgCustomerEOMetadata metadata = BCcgCustomerEOMetadata.customer;
		HibernateQuery<BCcCustomerEO> query = createDetachedQueryFrom(metadata);
		appendCustomerListConditions(
				query,
				metadata,
				aMarketCondition,
				aMarketId,
				null,
				aKamDistrictIdSet,
				aSalesAreaIdSet,
				null,
				aCustomerCareType,
				aCustomerTypes,
				null,
				null,
				null,
				null,
				aCustomerRelationTypes,
				aResponsibleSalesAreaKamUserIds,
				aCustomerClassificationId,
				aIsDirectCustomerCare,
				aCustomerBranchIds,
				aCustomerInterestIds,
				aZipCodes,
				aSearchPattern);

		if (aMasterCustomerId != null) {
			query.where(metadata.masterCustomer.customerId.eq(aMasterCustomerId));
		}

		if (aCustomerDataRecalculatedAtMaxDate != null) {
			query.where(metadata.customerDataRecalculatedAt.isNull().or(metadata.customerDataRecalculatedAt.lt(aCustomerDataRecalculatedAtMaxDate)));
		}

		if (aProtocolStateConditionList != null && !aProtocolStateConditionList.isEmpty()) {
			BCcgProtocolEOMetadata protocolMetadata = BCcgProtocolEOMetadata.protocol;
			HibernateQuery<BCcDataId> subQuery = createDetachedQueryFrom(protocolMetadata);

			subQuery.where(protocolMetadata.customer.eq(metadata));

			BooleanBuilder orBuilder = new BooleanBuilder();
			for (BCiProtocolStateCondition protocolStateCondition : aProtocolStateConditionList) {
				BooleanBuilder andBuilder = new BooleanBuilder();
				if (protocolStateCondition.getValidSince() != null) {
					andBuilder.and(protocolMetadata.validSince.between(protocolStateCondition.getValidSince()));
				}
				if (protocolStateCondition.getValidUntil() != null) {
					andBuilder.and(protocolMetadata.validUntil.between(protocolStateCondition.getValidUntil()));
				}
				if (protocolStateCondition.getProtocolStateCollection() != null) {
					andBuilder.and(BCsQueryPredicateUtils.createInPredicate(
							protocolMetadata.protocolState,
							protocolStateCondition.getProtocolStateCollection(),
							false));
				}
				orBuilder.or(andBuilder);
			}
			subQuery.where(orBuilder);
			query.where(subQuery.exists());
		}

		if (aCustomerPaymentTermStateConditionList != null && !aCustomerPaymentTermStateConditionList.isEmpty()) {

			BCcgCustomerPaymentTermEOMetadata customerPaymentTermMetadata = BCcgCustomerPaymentTermEOMetadata.customerPaymentTerm;
			HibernateQuery<Object> subQuery = createDetachedQueryFrom(customerPaymentTermMetadata);

			subQuery.where(customerPaymentTermMetadata.customer.eq(metadata));

			BooleanBuilder orBuilder = new BooleanBuilder();
			for (BCiCustomerPaymentTermStateCondition customerPaymentTermStateCondition : aCustomerPaymentTermStateConditionList) {
				BooleanBuilder andBuilder = new BooleanBuilder();
				if (customerPaymentTermStateCondition.getValidSince() != null) {
					andBuilder.and(customerPaymentTermMetadata.validSince.between(customerPaymentTermStateCondition.getValidSince()));
				}
				if (customerPaymentTermStateCondition.getValidUntil() != null) {
					andBuilder.and(customerPaymentTermMetadata.validUntil.between(customerPaymentTermStateCondition.getValidUntil()));
				}
				if (customerPaymentTermStateCondition.getCustomerPaymentTermStateCollection() != null) {
					andBuilder.and(BCsQueryPredicateUtils.createInPredicate(
							customerPaymentTermMetadata.state,
							customerPaymentTermStateCondition.getCustomerPaymentTermStateCollection(),
							false));
				}
				orBuilder.or(andBuilder);
			}
			subQuery.where(orBuilder);
			query.where(subQuery.exists());
		}

		if (Boolean.TRUE.equals(aInvalidSlaveCustomerExists)) {
			Date currentDate = BCsDateTimeUtils.createCurrentDate();
			BooleanBuilder booleanBuilder = new BooleanBuilder();

			/* Invalid daughter exist */
			BCcgCustomerEOMetadata slaveCustomerMetadata = new BCcgCustomerEOMetadata("slc");
			HibernateQuery<Object> slaveCustomerSubQuery = createDetachedQueryFrom(slaveCustomerMetadata);
			slaveCustomerSubQuery.where(slaveCustomerMetadata.masterCustomer.eq(metadata));

			BCcgCustomerRelationEOMetadata customerRelationEOMetadata = new BCcgCustomerRelationEOMetadata("r1");
			HibernateQuery<Object> relationQuery1 = createDetachedQueryFrom(customerRelationEOMetadata);

			relationQuery1.where(slaveCustomerMetadata.eq(customerRelationEOMetadata.slaveCustomer));

			relationQuery1.where(customerRelationEOMetadata.validSince.loe(currentDate));
			relationQuery1.where(customerRelationEOMetadata.validUntil.goe(currentDate));

			slaveCustomerSubQuery.where(relationQuery1.notExists());

			booleanBuilder.or(slaveCustomerSubQuery.exists());

			/* Daughter is missing */

			BCcgCustomerRelationEOMetadata customerRelationEOMetadata2 = new BCcgCustomerRelationEOMetadata("r2");
			HibernateQuery<Object> relationQuery12 = createDetachedQueryFrom(customerRelationEOMetadata2);

			BCcgCustomerEOMetadata currentSlaveCustomerMetadata = new BCcgCustomerEOMetadata("cusc");
			BCcgCustomerEOMetadata currentMasterCustomerMetadata = new BCcgCustomerEOMetadata("cumc");
			relationQuery12.leftJoin(customerRelationEOMetadata2.slaveCustomer, currentSlaveCustomerMetadata);
			relationQuery12.leftJoin(currentSlaveCustomerMetadata.masterCustomer, currentMasterCustomerMetadata);

			relationQuery12.where(metadata.eq(customerRelationEOMetadata2.masterCustomer));
			relationQuery12.where(customerRelationEOMetadata2.validSince.loe(currentDate));
			relationQuery12.where(customerRelationEOMetadata2.validUntil.goe(currentDate));
			relationQuery12.where(currentMasterCustomerMetadata.isNull().or(currentMasterCustomerMetadata.ne(metadata)));

			booleanBuilder.or(relationQuery12.exists());

			query.where(booleanBuilder);
		}
		else if (aInvalidSlaveCustomerExists != null) {
			throw new IllegalStateException("Unsupported params");
		}

		if (aMasterCustomerRelationMinCount != null || aMasterCustomerRelationMaxCount != null) {

			BCcgCustomerEOMetadata masterCustomerMetadata = new BCcgCustomerEOMetadata("mc");
			query.leftJoin(metadata.masterCustomer, masterCustomerMetadata);

			CaseBuilder caseBuilder = new CaseBuilder();
			NumberExpression<Integer> masterCustomerRelationCountExpression = caseBuilder
					.when(metadata.customerRelationType.eq(BCnCustomerRelationType.MASTER)).then(metadata.slaveCustomerCollection.size())
					.when(metadata.customerRelationType.eq(BCnCustomerRelationType.SLAVE)).then(masterCustomerMetadata.slaveCustomerCollection.size())
					.when(metadata.customerRelationType.eq(BCnCustomerRelationType.NONE)).then(1)
					.otherwise(1);

			query.where(masterCustomerRelationCountExpression.between(aMasterCustomerRelationMinCount, aMasterCustomerRelationMaxCount));

		}

		if (aProtocolMinCount != null || aProtocolMaxCount != null) {
			query.where(metadata.protocolCollection.size().between(aProtocolMinCount, aProtocolMaxCount));
		}

		if (aScoringReferenceProtocolRequestSolicitationExpirationMaxDate != null) {
			BCcgProtocolRequestSolicitationEOMetadata protocolRequestSolicitation = BCcgProtocolRequestSolicitationEOMetadata.protocolRequestSolicitation;
			query.join(metadata.scoringReferenceProtocolRequestSolicitation, protocolRequestSolicitation);

			query.where(protocolRequestSolicitation.changeDate.addDays(metadata.market.scoringPointsValidityInDays).lt(
					aScoringReferenceProtocolRequestSolicitationExpirationMaxDate));
		}

		if (aMinimalCustomerId != null) {
			query.where(metadata.customerId.gt(aMinimalCustomerId));
		}

		query.orderBy(metadata.customerId.asc());
		List<BCcDataId> recordList = findAll(query.select(metadata.customerId), null, aRecordCount);
		return recordList;
	}

	@Override
	public Long countCustomers(
			BCiMarketCondition aMarketCondition,
			BCcDataId aMarketId,
			BCnCustomerCareType aCustomerCareType,
			BCnCustomerType[] aCustomerTypes,
			BCnCustomerRelationType[] aCustomerRelationTypes,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			BCcDataId aCustomerClassificationId,
			Boolean aIsDirectCustomerCare,
			BCcDataId[] aCustomerBranchIds,
			BCcDataId[] aCustomerInterestIds,
			String[] aZipCodes,
			String aSearchPattern) {

		BCcgCustomerEOMetadata metadata = BCcgCustomerEOMetadata.customer;
		HibernateQuery<BCcCustomerEO> query = createDetachedQueryFrom(metadata);
		appendCustomerListConditions(
				query,
				metadata,
				aMarketCondition,
				aMarketId,
				null,
				null,
				null,
				null,
				aCustomerCareType,
				aCustomerTypes,
				null,
				null,
				null,
				null,
				aCustomerRelationTypes,
				aResponsibleSalesAreaKamUserIds,
				aCustomerClassificationId,
				aIsDirectCustomerCare,
				aCustomerBranchIds,
				aCustomerInterestIds,
				aZipCodes,
				aSearchPattern);

		Long result = this.getCount(query);
		return result;
	}

	private <T> void appendCustomerListConditions(
			HibernateQuery<T> aQuery,
			BCcgCustomerEOMetadata aCustomerMetadata,
			BCiMarketCondition aMarketCondition,
			BCcDataId aMarketId,
			BCiCustomerProtocolCondition aCustomerProtocolCondition,
			Set<BCcDataId> aKamDistrictIdSet,
			Set<BCcDataId> aSalesAreaIdSet,
			BCcDataId[] aExcludedCustomerIds,
			BCnCustomerCareType aCustomerCareType,
			BCnCustomerType[] aCustomerTypes,
			Collection<BCcDataId> aMasterCustomerRelationIdCollection,
			Collection<BCcDataId> aCustomerLeaserIdCollection,
			Collection<BCcDataId> aLeaserCustomerIdCollection,
			Boolean aIsLeaser,
			BCnCustomerRelationType[] aCustomerRelationTypes,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			BCcDataId aCustomerClassificationId,
			Boolean aIsDirectCustomerCare,
			BCcDataId[] aCustomerBranchIds,
			BCcDataId[] aCustomerInterestIds,
			String[] aZipCodes,
			String aSearchPattern) {

		BCsCommonDaoUtils.appendMarketCondition(aQuery, aMarketCondition, aCustomerMetadata.market, null);
		BCsCustomerDaoUtils.appendCustomerProtocolCondition(aQuery, aCustomerProtocolCondition, aCustomerMetadata.customerId, null);

		if (aMarketId != null) {
			aQuery.where(aCustomerMetadata.market.marketId.eq(aMarketId));
		}

		if (aKamDistrictIdSet != null) {
			BCcgKamDistrictEOMetadata preferredKamDistrictMetadata = new BCcgKamDistrictEOMetadata("preferredKamDistrict");
			aQuery.leftJoin(aCustomerMetadata.preferredKamDistrict, preferredKamDistrictMetadata);

			BCcgKamDistrictEOMetadata kamSalesAreaMetadata = new BCcgKamDistrictEOMetadata("kamDistrict");
			aQuery.leftJoin(aCustomerMetadata.kamDistrict, kamSalesAreaMetadata);

			aQuery.where((preferredKamDistrictMetadata.kamDistrictId.isNull().and(kamSalesAreaMetadata.kamDistrictId.in(aKamDistrictIdSet)))
					.or(preferredKamDistrictMetadata.kamDistrictId.isNotNull().and(preferredKamDistrictMetadata.kamDistrictId.in(aKamDistrictIdSet))));

		}

		if (aSalesAreaIdSet != null) {
			BCcgCustomerSalesAreaEOMetadata customerSalesAreaMetadata = BCcgCustomerSalesAreaEOMetadata.customerSalesArea;
			HibernateQuery<BCcCustomerSalesAreaEO> customerSalesAreaQuery = createDetachedQueryFrom(customerSalesAreaMetadata);

			BCcgSalesAreaEOMetadata salesAreaMetadata = BCcgSalesAreaEOMetadata.salesArea;
			customerSalesAreaQuery.leftJoin(customerSalesAreaMetadata.salesArea, salesAreaMetadata);
			BCcgSalesAreaEOMetadata preferredSalesAreaMetadata = new BCcgSalesAreaEOMetadata("preferredSalesArea");
			customerSalesAreaQuery.leftJoin(customerSalesAreaMetadata.preferredSalesArea, preferredSalesAreaMetadata);

			customerSalesAreaQuery.where((preferredSalesAreaMetadata.salesAreaId.isNull().and(salesAreaMetadata.salesAreaId.in(aSalesAreaIdSet)))
					.or(preferredSalesAreaMetadata.salesAreaId.isNotNull().and(preferredSalesAreaMetadata.salesAreaId.in(aSalesAreaIdSet))));
			customerSalesAreaQuery.where(customerSalesAreaMetadata.customer.eq(aCustomerMetadata));

			customerSalesAreaQuery.select(customerSalesAreaMetadata.customerSalesAreaId);

			aQuery.where(customerSalesAreaQuery.exists());
		}

		if ((aExcludedCustomerIds != null) && (aExcludedCustomerIds.length > 0)) {
			aQuery.where(aCustomerMetadata.customerId.notIn(aExcludedCustomerIds));
		}

		if (aCustomerCareType != null) {
			aQuery.where(aCustomerMetadata.customerCareType.eq(aCustomerCareType));
		}

		if ((aCustomerTypes != null) && (aCustomerTypes.length > 0)) {
			aQuery.where(aCustomerMetadata.customerType.in(aCustomerTypes));
		}

		if (aMasterCustomerRelationIdCollection != null) {
			BCcgCustomerRelationEOMetadata customerRelationMetadata = BCcgCustomerRelationEOMetadata.customerRelation;

			HibernateQuery<BCcCustomerRelationEO> customerRelationQuery = createDetachedQueryFrom(customerRelationMetadata);

			customerRelationQuery.where(customerRelationMetadata.masterCustomer.customerId.in(aMasterCustomerRelationIdCollection, false));
			customerRelationQuery.where(customerRelationMetadata.slaveCustomer.eq(aCustomerMetadata));

			customerRelationQuery.select(customerRelationMetadata.customerRelationId);
			aQuery.where(customerRelationQuery.exists());
		}

		if (aCustomerLeaserIdCollection != null) {
			BCcgCustomerLeaserEOMetadata customerLeaserMetadata = BCcgCustomerLeaserEOMetadata.customerLeaser;
			HibernateQuery<BCcCustomerLeaserEO> customerLeaserQuery = createDetachedQueryFrom(customerLeaserMetadata);

			customerLeaserQuery.where(customerLeaserMetadata.customer.customerId.in(aCustomerLeaserIdCollection, false));
			customerLeaserQuery.where(customerLeaserMetadata.leaserCustomer.eq(aCustomerMetadata));
			customerLeaserQuery.where(customerLeaserMetadata.isDeleted.eq(false));

			customerLeaserQuery.select(customerLeaserMetadata.customerLeaserId);
			aQuery.where(customerLeaserQuery.exists());
		}
		if (aLeaserCustomerIdCollection != null) {
			BCcgCustomerLeaserEOMetadata customerLeaserMetadata = BCcgCustomerLeaserEOMetadata.customerLeaser;
			HibernateQuery<BCcCustomerLeaserEO> customerLeaserQuery = createDetachedQueryFrom(customerLeaserMetadata);

			customerLeaserQuery.where(customerLeaserMetadata.leaserCustomer.customerId.in(aLeaserCustomerIdCollection, false));
			customerLeaserQuery.where(customerLeaserMetadata.customer.eq(aCustomerMetadata));
			customerLeaserQuery.where(customerLeaserMetadata.isDeleted.eq(false));

			customerLeaserQuery.select(customerLeaserMetadata.customerLeaserId);
			aQuery.where(customerLeaserQuery.exists());
		}

		if (aIsLeaser != null) {
			aQuery.where(aCustomerMetadata.isLeaser.eq(aIsLeaser));
		}

		if ((aCustomerRelationTypes != null) && (aCustomerRelationTypes.length > 0)) {
			aQuery.where(aCustomerMetadata.customerRelationType.in(aCustomerRelationTypes));
		}

		if ((aResponsibleSalesAreaKamUserIds != null) && (aResponsibleSalesAreaKamUserIds.length > 0)) {
			BCsCommonDaoUtils.appendCustomerResponsibleKamUserCondition(
					aQuery,
					aCustomerMetadata,
					aResponsibleSalesAreaKamUserIds);
		}

		if (aCustomerClassificationId != null) {
			aQuery.where(aCustomerMetadata.customerClassification.customerClassificationId.eq(aCustomerClassificationId));
		}

		if (aIsDirectCustomerCare != null) {
			aQuery.where(aCustomerMetadata.customerCareType.eq(
					aIsDirectCustomerCare ? BCnCustomerCareType.KEY_ACCOUNT_MANAGER : BCnCustomerCareType.DEALER));
		}

		if ((aCustomerBranchIds != null) && (aCustomerBranchIds.length > 0)) {
			aQuery.where(aCustomerMetadata.customerBranch.customerBranchId.in(aCustomerBranchIds));
		}

		if ((aCustomerInterestIds != null) && (aCustomerInterestIds.length > 0)) {
			BCcgCustomerCustomerInterestEOMetadata customerInterestMetadata = BCcgCustomerCustomerInterestEOMetadata.customerCustomerInterest;
			HibernateQuery<BCcCustomerCustomerInterestEO> customerInterestQuery = createDetachedQueryFrom(
					customerInterestMetadata);

			customerInterestQuery.select(customerInterestMetadata.customerCustomerInterestId);

			customerInterestQuery.where(customerInterestMetadata.customer.customerId.eq(aCustomerMetadata.customerId));
			customerInterestQuery.where(customerInterestMetadata.customerInterest.customerInterestId.in(aCustomerInterestIds));

			aQuery.where(customerInterestQuery.exists());
		}

		if ((aZipCodes != null) && (aZipCodes.length > 0)) {

			BooleanBuilder booleanBuilder = new BooleanBuilder();
			for (String zipCode : aZipCodes) {
				booleanBuilder.or(aCustomerMetadata.zip.startsWithIgnoreCase(zipCode));
			}

			aQuery.where(booleanBuilder.getValue());
		}

		if ((aSearchPattern != null) && (!aSearchPattern.isEmpty())) {
			aQuery.where(aCustomerMetadata.customerCode.startsWithIgnoreCase(aSearchPattern)
					.or(aCustomerMetadata.customerNationalIdent.containsIgnoreCase(aSearchPattern))
					.or(aCustomerMetadata.customerLegalName.containsIgnoreCase(aSearchPattern))
					.or(aCustomerMetadata.city.startsWithIgnoreCase(aSearchPattern)));
		}

	}

	@Override
	public List<BCiCustomerItemOTO> getCustomerItemList(
			BCiMarketCondition aMarketCondition,
			BCnCustomerCareType aCustomerCareType,
			BCiCustomerProtocolCondition aCustomerProtocolCondition,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerForGridQueryBuilder queryBuilder = createCustomerForGridQueryBuilder(
				aMarketCondition,
				aCustomerCareType,
				aCustomerProtocolCondition);
		HibernateQuery<BCiCustomerItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiCustomerItemOTO> list = findAll(query, aDataFilter);

		resolveCustomerItemList(list);

		return list;
	}

	@Override
	public Long getCustomerItemCount(
			BCiMarketCondition aMarketCondition,
			BCnCustomerCareType aCustomerCareType,
			BCiCustomerProtocolCondition aCustomerProtocolCondition,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerForGridQueryBuilder queryBuilder = createCustomerForGridQueryBuilder(
				aMarketCondition,
				aCustomerCareType,
				aCustomerProtocolCondition);

		HibernateQuery<BCiCustomerItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);
		return count;
	}

	private void resolveCustomerItemList(List<BCiCustomerItemOTO> aCustomerItemList) {

		if (aCustomerItemList.isEmpty()) {
			return;
		}

		Set<BCcDataId> customerIdSet = aCustomerItemList.stream()
				.map(BCiCustomerItemOTO::getCustomerId)
				.collect(Collectors.toSet());

		BCcgCustomerSalesAreaEOMetadata metadata = BCcgCustomerSalesAreaEOMetadata.customerSalesArea;
		HibernateQuery<BCcCustomerSalesAreaEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.customer.customerId.in(customerIdSet, false));

		List<BCcCustomerSalesAreaEO> customerSalesAreaList = findAll(query);
		Map<BCcDataId, List<BCcCustomerSalesAreaEO>> customerSalesAreaMap = customerSalesAreaList.stream()
				.collect(Collectors.groupingBy(e -> e.getCustomer().getCustomerId()));

		for (BCiCustomerItemOTO customerItemOTO : aCustomerItemList) {
			BCcDataId customerId = customerItemOTO.getCustomerId();

			String responsibleZoneManagerUserName;
			String salesAreaName;

			List<BCcCustomerSalesAreaEO> customerSalesAreaForCustomerList = customerSalesAreaMap.get(customerId);
			if (customerSalesAreaForCustomerList == null) {
				responsibleZoneManagerUserName = null;
				salesAreaName = null;
			}
			else {
				customerSalesAreaForCustomerList.sort(Comparator.comparing(e -> e.getMandant().getMandant()));

				List<String> responsibleZoneManagerUserNameList = new ArrayList<>();
				List<String> salesAreaNameList = new ArrayList<>();
				for (BCcCustomerSalesAreaEO customerSalesAreaEO : customerSalesAreaForCustomerList) {
					BCcSalesAreaEO finalSalesAreaEO = customerSalesAreaEO.getFinalSalesArea();
					if (finalSalesAreaEO == null) {
						continue;
					}

					StringBuilder responsibleZoneManagerUserNameBuilder = new StringBuilder();
					StringBuilder salesAreaNameBuilder = new StringBuilder();

					BCcUserEO responsibleUserEO = finalSalesAreaEO.getResponsibleUser();
					String mandantCode = customerSalesAreaEO.getMandant().getMandantCode();

					if (responsibleUserEO != null) {
						responsibleZoneManagerUserNameBuilder
								.append(mandantCode)
								.append(": ")
								.append(BCsCommonUtils.resolveDisplayName(responsibleUserEO.getFirstName(), responsibleUserEO.getLastName()));
					}
					salesAreaNameBuilder
							.append(mandantCode)
							.append(": ")
							.append(finalSalesAreaEO.getSalesAreaName());

					responsibleZoneManagerUserNameList.add(responsibleZoneManagerUserNameBuilder.toString());
					salesAreaNameList.add(salesAreaNameBuilder.toString());
				}

				responsibleZoneManagerUserName = String.join(", ", responsibleZoneManagerUserNameList);
				salesAreaName = String.join(", ", salesAreaNameList);
			}
			((BCigdCustomerItemOTO) customerItemOTO).setResponsibleZoneManagerUserName(responsibleZoneManagerUserName);
			((BCigdCustomerItemOTO) customerItemOTO).setSalesAreaName(salesAreaName);
		}
	}

	private BCcCustomerForGridQueryBuilder createCustomerForGridQueryBuilder(
			BCiMarketCondition aMarketCondition,
			BCnCustomerCareType aCustomerCareType,
			BCiCustomerProtocolCondition aCustomerProtocolCondition) {

		BCcCustomerForGridQueryBuilder customerForGridQueryBuilder = new BCcCustomerForGridQueryBuilder(
				aMarketCondition,
				aCustomerCareType,
				aCustomerProtocolCondition);

		return customerForGridQueryBuilder;
	}

	@Override
	public BCcCustomerNumberSequenceEO findOrCreateCustomerNumberSequence(BCcDataId aMarketId) {

		BCcCustomerNumberSequenceEO resultEO = findOrCreateNumberSequence(
				BCcgCustomerNumberSequenceEOMetadata.customerNumberSequence,
				(HibernateQuery<BCcCustomerNumberSequenceEO> aQuery, BCcgCustomerNumberSequenceEOMetadata aMetadata) ->
						aQuery.where(aMetadata.market.marketId.eq(aMarketId)),
				() -> {
					Integer initialCustomerNumber = 1;

					BCcMarketEO marketEO = resolveData(BCcMarketEO.class, aMarketId, LockMode.NONE);

					BCcCustomerNumberSequenceEO customerNumberSequenceEO = new BCcCustomerNumberSequenceEO();
					customerNumberSequenceEO.setMarket(marketEO);
					customerNumberSequenceEO.setNextCustomerNumber(initialCustomerNumber);
					customerNumberSequenceEO = insertData(customerNumberSequenceEO, true);

					return customerNumberSequenceEO;
				});

		return resultEO;

	}

	@Override
	public Map<BCnCustomerType, Integer> getCustomerOverviewMap(
			BCiMarketCondition aMarketCondition,
			BCnCustomerCareType aCustomerCareType,
			BCiCustomerProtocolCondition aCustomerProtocolCondition,
			BCcDataId aKamDistrictUserId,
			boolean aOnlyDirectCustomerCare) {

		BCcgCustomerForGridEOMetadata metadata = BCcgCustomerForGridEOMetadata.customerForGrid;
		HibernateQuery<BCcCustomerForGridEO> query = createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketCondition(query, aMarketCondition, metadata.marketId);
		BCsCustomerDaoUtils.appendCustomerProtocolCondition(query, aCustomerProtocolCondition, metadata.customerId, "com");

		if (aCustomerCareType != null) {
			query.where(metadata.customerCareType.eq(aCustomerCareType));
		}
		if (aKamDistrictUserId != null) {
			BCcgCustomerEOMetadata customerMetadata = BCcgCustomerEOMetadata.customer;
			query.innerJoin(metadata.customer, customerMetadata);
			BCsCommonDaoUtils.appendCustomerResponsibleKamUserCondition(
					query,
					customerMetadata,
					aKamDistrictUserId);
		}
		if (aOnlyDirectCustomerCare) {
			query.where(metadata.isDirectCustomerCare.isTrue());
		}

		query.groupBy(metadata.customerType);
		Map<BCnCustomerType, Integer> customerTypeMap = findTransformedByQuery(
				query,
				GroupBy.groupBy(metadata.customerType).as(metadata.customerId.count().intValue()));

		return customerTypeMap;
	}

	@Override
	public Map<BCcDataId, Integer> getCustomerClassificationOverviewMap(
			BCiMarketCondition aMarketCondition,
			BCcDataId aKamDistrictResponsibleUserId,
			BCnCustomerType aCustomerType) {

		BCcgCustomerEOMetadata metadata = BCcgCustomerEOMetadata.customer;
		HibernateQuery<BCcCustomerEO> query = createDetachedQueryFrom(metadata);

		if (aKamDistrictResponsibleUserId != null) {
			BCsCommonDaoUtils.appendCustomerResponsibleKamUserCondition(query, metadata, aKamDistrictResponsibleUserId);
		}
		if (aCustomerType != null) {
			query.where(metadata.customerType.eq(aCustomerType));
		}
		query.where(metadata.customerCareType.eq(BCnCustomerCareType.KEY_ACCOUNT_MANAGER));

		BCcgCustomerClassificationEOMetadata customerClassificationMetadata = BCcgCustomerClassificationEOMetadata.customerClassification;
		query.innerJoin(metadata.customerClassification, customerClassificationMetadata);

		query.groupBy(customerClassificationMetadata.customerClassificationId);
		Map<BCcDataId, Integer> customerClassificationMap = findTransformedByQuery(
				query,
				GroupBy.groupBy(customerClassificationMetadata.customerClassificationId).as(metadata.customerId.count().intValue()));

		return customerClassificationMap;
	}

	@Override
	public BCcCustomerSalesAreaEO getCustomerSalesArea(BCcDataId aCustomerSalesAreaId, LockMode aLockMode) {
		BCcCustomerSalesAreaEO customerSalesAreaEO = resolveData(BCcCustomerSalesAreaEO.class, aCustomerSalesAreaId, aLockMode);
		return customerSalesAreaEO;
	}

	@Override
	public BCcCustomerSalesAreaEO insertCustomerSalesArea(BCcCustomerSalesAreaEO aCustomerSalesAreaEO) {
		BCcCustomerSalesAreaEO customerSalesAreaEO = insertData(aCustomerSalesAreaEO, true);
		customerSalesAreaEO.getCustomer().getCustomerSalesAreaCollection().add(customerSalesAreaEO);
		return customerSalesAreaEO;
	}

	@Override
	public void deleteCustomerSalesArea(BCcCustomerSalesAreaEO aCustomerSalesAreaEO) {
		aCustomerSalesAreaEO.getCustomer().getCustomerSalesAreaCollection().remove(aCustomerSalesAreaEO);
		deleteData(aCustomerSalesAreaEO);
	}


	/* Customer document */

	@Override
	public BCcCustomerDocumentEO getCustomerDocument(BCcDataId aCustomerDocumentId, LockMode aLockMode) {
		BCcCustomerDocumentEO customerDocumentEO = resolveData(BCcCustomerDocumentEO.class, aCustomerDocumentId, aLockMode);
		return customerDocumentEO;
	}

	@Override
	public BCcCustomerDocumentEO insertCustomerDocument(BCcCustomerDocumentEO aCustomerDocumentEO) {
		BCcCustomerDocumentEO customerDocumentEO = insertData(aCustomerDocumentEO, true);

		BCcCustomerEO customerEO = customerDocumentEO.getCustomer();
		customerEO.getCustomerDocumentCollection().add(customerDocumentEO);

		return customerDocumentEO;
	}

	@Override
	public void deleteCustomerDocument(BCcCustomerDocumentEO aCustomerDocumentEO) {
		BCcCustomerEO customerEO = aCustomerDocumentEO.getCustomer();
		customerEO.getCustomerDocumentCollection().remove(aCustomerDocumentEO);

		deleteData(aCustomerDocumentEO);
	}

	@Override
	public List<BCiCustomerDocumentItemOTO> getCustomerDocumentItemList(
			BCcDataId aCustomerId,
			Boolean aIsInternal,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerDocumentQueryBuilder queryBuilder = createCustomerDocumentQueryBuilder(aCustomerId, aIsInternal);

		HibernateQuery<BCiCustomerDocumentItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiCustomerDocumentItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getCustomerDocumentItemCount(BCcDataId aCustomerId, Boolean aIsInternal, BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerDocumentQueryBuilder queryBuilder = createCustomerDocumentQueryBuilder(aCustomerId, aIsInternal);
		HibernateQuery<BCiCustomerDocumentItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);

		return count;
	}

	@Override
	public BCcCustomerReportDocumentEO getCustomerReportDocument(BCcDataId aCustomerReportDocumentId, LockMode aLockMode) {
		BCcCustomerReportDocumentEO customerReportDocumentEO = resolveData(
				BCcCustomerReportDocumentEO.class,
				aCustomerReportDocumentId,
				aLockMode);
		return customerReportDocumentEO;
	}

	@Override
	public BCcCustomerReportDocumentEO insertCustomerReportDocument(BCcCustomerReportDocumentEO aCustomerReportDocumentEO) {

		BCcCustomerReportDocumentEO customerReportDocumentEO = insertData(aCustomerReportDocumentEO, true);
		customerReportDocumentEO.getCustomer().getCustomerReportDocumentCollection().add(customerReportDocumentEO);

		return customerReportDocumentEO;
	}

	@Override
	public List<BCcCustomerReportDocumentEO> getCustomerReportDocumentList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aCustomerId,
			BCnCustomerReportType aCustomerReportType,
			BCcDataId aLeaserCustomerId,
			Boolean aIsConfidential,
			Collection<BCcDataId> aDealerIdCollection,
			Collection<BCnProtocolState> aProtocolStateCollection,
			Collection<BCnProtocolFinancingType> aProtocolFinancingTypeCollection,
			Collection<BCnCustomerLeaserType> aProtocolLeaserTypeCollection) {

		BCcgCustomerReportDocumentEOMetadata metadata = BCcgCustomerReportDocumentEOMetadata.customerReportDocument;
		HibernateQuery<BCcCustomerReportDocumentEO> query = createDetachedQueryFrom(metadata);

		if (aCustomerId != null) {
			query.where(metadata.customer.customerId.eq(aCustomerId));
		}
		if (aCustomerReportType != null) {
			query.where(metadata.customerReportType.eq(aCustomerReportType));
		}
		if (aLeaserCustomerId != null) {
			query.where(metadata.leaserCustomer.customerId.eq(aLeaserCustomerId));
		}

		if (aMarketMandantCondition != null || aIsConfidential != null || aDealerIdCollection != null || aProtocolStateCollection != null
				|| aProtocolFinancingTypeCollection != null || aProtocolLeaserTypeCollection != null) {
			BCcgCustomerReportDocumentItemEOMetadata documentItemMetadata = new BCcgCustomerReportDocumentItemEOMetadata("crdi");
			HibernateQuery<BCcCustomerReportDocumentItemEO> subQuery = createDetachedQueryFrom(documentItemMetadata);

			subQuery.where(documentItemMetadata.protocol.isNotNull());
			subQuery.where(documentItemMetadata.customerReportDocument.eq(metadata));

			BCcgCustomerReportDocumentItemEOMetadata documentItemMetadata2 = new BCcgCustomerReportDocumentItemEOMetadata("crdi2");
			HibernateQuery<BCcCustomerReportDocumentItemEO> subQuery2 = createDetachedQueryFrom(documentItemMetadata2);

			subQuery2.where(documentItemMetadata2.customerReportDocument.eq(metadata));

			BCcgProtocolEOMetadata protocolMetadata = BCcgProtocolEOMetadata.protocol;
			subQuery2.innerJoin(documentItemMetadata2.protocol, protocolMetadata);

			BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
			subQuery2.innerJoin(protocolMetadata.protocolBaseCondition, protocolBaseConditionMetadata);

			BCcgProtocolTypeEOMetadata protocolTypeMetadata = BCcgProtocolTypeEOMetadata.protocolType;
			subQuery2.innerJoin(protocolBaseConditionMetadata.protocolType, protocolTypeMetadata);

			if (aIsConfidential != null) {
				subQuery2.where(protocolMetadata.isConfidential.eq(aIsConfidential));
			}

			if (aProtocolStateCollection != null) {
				subQuery2.where(BCsQueryPredicateUtils.createInPredicate(
						protocolMetadata.protocolState,
						aProtocolStateCollection,
						false));
			}

			if (aProtocolFinancingTypeCollection != null) {
				subQuery2.where(BCsQueryPredicateUtils.createInPredicate(
						protocolMetadata.protocolFinancingType,
						aProtocolFinancingTypeCollection,
						false));
			}

			BCsCommonDaoUtils.appendMarketMandantCondition(
					subQuery2,
					aMarketMandantCondition,
					protocolTypeMetadata.marketMandant.market.marketId,
					protocolTypeMetadata.marketMandant.mandant.mandantId,
					protocolTypeMetadata.marketMandant.marketMandantId);
			BCsProtocolDaoUtils.appendProtocolDealerCondition(
					subQuery2,
					aDealerIdCollection,
					protocolTypeMetadata.marketMandant.marketMandantId,
					protocolMetadata.protocolId,
					protocolMetadata.protocolDealerAccessType,
					false);
			BCsProtocolDaoUtils.appendProtocolLeaserCondition(
					subQuery2,
					protocolMetadata.protocolId,
					aProtocolLeaserTypeCollection);

			query.where(subQuery.select(documentItemMetadata.customerReportDocumentItemId.count()).eq(subQuery2.select(documentItemMetadata2.customerReportDocumentItemId.count())));
		}

		BCsCommonDaoUtils.appendMarketCondition(query, aMarketMandantCondition, metadata.customer.market.marketId);

		query.orderBy(metadata.createdAt.desc());

		List<BCcCustomerReportDocumentEO> list = findAll(query);
		return list;
	}

	@Override
	public Date getMaximalCustomerReportDocumentCreatedAt(
			BCnCustomerReportType aCustomerReportType,
			BCcDataId aLeaserCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId) {

		BCcgCustomerReportDocumentItemEOMetadata metadata = BCcgCustomerReportDocumentItemEOMetadata.customerReportDocumentItem;
		HibernateQuery<BCcCustomerReportDocumentItemEO> query = createDetachedQueryFrom(metadata);

		if (aCustomerReportType != null) {
			query.where(metadata.customerReportDocument.customerReportType.eq(aCustomerReportType));
		}

		if (aLeaserCustomerId != null) {
			query.where(metadata.customerReportDocument.leaserCustomer.customerId.eq(aLeaserCustomerId));
		}

		if (aProtocolId != null) {
			query.where(metadata.protocol.protocolId.eq(aProtocolId));
		}

		if (aBonusId != null) {
			query.where(metadata.bonus.bonusId.eq(aBonusId));
		}

		Date maximalCreateDate = findUniqueByQuery(
				query.select(metadata.customerReportDocument.createdAt.max()),
				false);
		return maximalCreateDate;
	}

	@Override
	public BCcCustomerReportDocumentItemEO insertCustomerReportDocumentItem(BCcCustomerReportDocumentItemEO aCustomerReportDocumentItemEO) {

		BCcCustomerReportDocumentItemEO customerReportDocumentItemEO = insertData(aCustomerReportDocumentItemEO, true);
		customerReportDocumentItemEO.getCustomerReportDocument().getCustomerReportDocumentItemCollection().add(customerReportDocumentItemEO);

		return customerReportDocumentItemEO;
	}

	@Override
	public BCcCustomerRelationEO getCustomerRelation(BCcDataId aCustomerRelationId, LockMode aLockMode) {
		BCcCustomerRelationEO customerRelationEO = resolveData(BCcCustomerRelationEO.class, aCustomerRelationId, aLockMode);
		return customerRelationEO;
	}

	@Override
	public BCcCustomerRelationEO insertCustomerRelation(BCcCustomerRelationEO aCustomerRelationEO) {
		BCcCustomerRelationEO customerRelationEO = insertData(aCustomerRelationEO, true);
		return customerRelationEO;
	}

	@Override
	public void deleteCustomerRelation(BCcCustomerRelationEO aCustomerRelationEO) {
		deleteData(aCustomerRelationEO);
	}

	@Override
	public List<BCcCustomerRelationEO> getCustomerRelationList(
			BCcDataId aCustomerId,
			BCcDataId aMasterCustomerId,
			Collection<BCcDataId> aMasterCustomerIdCollection,
			BCcDataId aSlaveCustomerId,
			Date aValidSince, Date aValidUntil,
			BCnCustomerRelationKind aCustomerRelationKind) {

		BCcgCustomerRelationEOMetadata metadata = BCcgCustomerRelationEOMetadata.customerRelation;
		HibernateQuery<BCcCustomerRelationEO> query = createDetachedQueryFrom(metadata);

		appendCustomerRelationConditions(
				query,
				metadata,
				aCustomerId,
				aMasterCustomerId,
				aSlaveCustomerId,
				aValidSince,
				aValidUntil,
				aCustomerRelationKind);

		if (aMasterCustomerIdCollection != null) {
			query.where(metadata.masterCustomer.customerId.in(aMasterCustomerIdCollection, false));
		}

		List<BCcCustomerRelationEO> customerRelationList = findAll(query);
		return customerRelationList;
	}

	/* customer subsidiary */

	@Override
	public List<BCiCustomerSubsidiaryItemOTO> getCustomerSubsidiaryItemList(
			BCcDataId aMasterCustomerId,
			BCiMarketCondition aMarketCondition,
			BCnCustomerCareType aCustomerCareType,
			BCiCustomerProtocolCondition aCustomerProtocolCondition,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerSubsidiaryForGridQueryBuilder queryBuilder = createCustomerSubsidiaryForGridQueryBuilder(
				aMasterCustomerId,
				aMarketCondition,
				aCustomerCareType,
				aCustomerProtocolCondition);

		HibernateQuery<BCiCustomerSubsidiaryItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiCustomerSubsidiaryItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getCustomerSubsidiaryItemCount(
			BCcDataId aMasterCustomerId,
			BCiMarketCondition aMarketCondition,
			BCnCustomerCareType aCustomerCareType,
			BCiCustomerProtocolCondition aCustomerProtocolCondition,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerSubsidiaryForGridQueryBuilder queryBuilder = createCustomerSubsidiaryForGridQueryBuilder(
				aMasterCustomerId,
				aMarketCondition,
				aCustomerCareType,
				aCustomerProtocolCondition);

		HibernateQuery<BCiCustomerSubsidiaryItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);

		return count;
	}

	private BCcCustomerSubsidiaryForGridQueryBuilder createCustomerSubsidiaryForGridQueryBuilder(
			BCcDataId aMasterCustomerId,
			BCiMarketCondition aMarketCondition,
			BCnCustomerCareType aCustomerCareType,
			BCiCustomerProtocolCondition aCustomerProtocolCondition) {

		return new BCcCustomerSubsidiaryForGridQueryBuilder(
				aMasterCustomerId,
				aMarketCondition,
				aCustomerCareType,
				aCustomerProtocolCondition);
	}

	@Override
	public Map<BCcDataId, List<BCcCustomerEO>> getMasterCustomerMap(
			Collection<BCcDataId> aCustomerIdCollection,
			Date aValidSince, Date aValidUntil,
			BCnCustomerRelationKind aCustomerRelationKind) {

		BCcgCustomerRelationEOMetadata metadata = BCcgCustomerRelationEOMetadata.customerRelation;
		HibernateQuery<BCcCustomerRelationEO> query = createDetachedQueryFrom(metadata);

		appendCustomerRelationConditions(
				query,
				metadata,
				null,
				null,
				null,
				aValidSince, aValidUntil,
				aCustomerRelationKind);

		if (aCustomerIdCollection != null) {
			query.where(metadata.slaveCustomer.customerId.in(aCustomerIdCollection, false));
		}

		List<Tuple> tupleList = findAll(query.select(Projections.tuple(metadata.slaveCustomer.customerId, metadata.masterCustomer)));

		Map<BCcDataId, List<BCcCustomerEO>> resultMap = tupleList.stream()
				.collect(Collectors.groupingBy(
						tuple -> tuple.get(metadata.slaveCustomer.customerId),
						Collectors.mapping(tuple -> tuple.get(metadata.masterCustomer), Collectors.toList())));
		return resultMap;
	}

	@Override
	public Map<BCcDataId, List<BCcCustomerEO>> getSlaveCustomerMap(
			Collection<BCcDataId> aCustomerIdCollection,
			Date aValidSince, Date aValidUntil,
			BCnCustomerRelationKind aCustomerRelationKind) {

		BCcgCustomerRelationEOMetadata metadata = BCcgCustomerRelationEOMetadata.customerRelation;
		HibernateQuery<BCcCustomerRelationEO> query = createDetachedQueryFrom(metadata);

		appendCustomerRelationConditions(
				query,
				metadata,
				null,
				null,
				null,
				aValidSince, aValidUntil,
				aCustomerRelationKind);

		if (aCustomerIdCollection != null) {
			query.where(metadata.masterCustomer.customerId.in(aCustomerIdCollection, false));
		}

		List<Tuple> tupleList = findAll(query.select(Projections.tuple(metadata.masterCustomer.customerId, metadata.slaveCustomer)));

		Map<BCcDataId, List<BCcCustomerEO>> resultMap = tupleList.stream()
				.collect(Collectors.groupingBy(
						tuple -> tuple.get(metadata.masterCustomer.customerId),
						Collectors.mapping(tuple -> tuple.get(metadata.slaveCustomer), Collectors.toList())));
		return resultMap;
	}

	private void appendCustomerRelationConditions(
			HibernateQuery<?> aQuery,
			BCcgCustomerRelationEOMetadata aMetadata,
			BCcDataId aCustomerId, BCcDataId aMasterCustomerId,
			BCcDataId aSlaveCustomerId,
			Date aValidSince, Date aValidUntil,
			BCnCustomerRelationKind aCustomerRelationKind) {

		if (aCustomerId != null) {
			aQuery.where(aMetadata.masterCustomer.customerId.eq(aCustomerId).or(aMetadata.slaveCustomer.customerId.eq(aCustomerId)));
		}

		if (aMasterCustomerId != null) {
			aQuery.where(aMetadata.masterCustomer.customerId.eq(aMasterCustomerId));
		}
		if (aSlaveCustomerId != null) {
			aQuery.where(aMetadata.slaveCustomer.customerId.eq(aSlaveCustomerId));
		}
		if (aValidSince != null) {
			aQuery.where(aMetadata.validUntil.goe(aValidSince));
		}
		if (aValidUntil != null) {
			aQuery.where(aMetadata.validSince.loe(aValidUntil));
		}
		if (aCustomerRelationKind != null) {
			aQuery.where(aMetadata.customerRelationKind.eq(aCustomerRelationKind));
		}
	}

	@Override
	public Long getSlaveCustomerCount(BCcDataId aMasterCustomerId) {

		BCcgCustomerEOMetadata metadata = BCcgCustomerEOMetadata.customer;
		HibernateQuery<BCcCustomerEO> query = createDetachedQueryFrom(metadata);

		if (aMasterCustomerId != null) {
			query.where(metadata.masterCustomer.customerId.eq(aMasterCustomerId));
		}

		Long count = this.getCount(query);
		return count;
	}

	@Override
	public BCcCustomerCarPoolProfileEO getCustomerCarPoolProfile(BCcDataId aCustomerCarPoolProfileId, LockMode aLockMode) {
		BCcCustomerCarPoolProfileEO customerCarPoolProfileEO = resolveData(
				BCcCustomerCarPoolProfileEO.class,
				aCustomerCarPoolProfileId,
				aLockMode);
		return customerCarPoolProfileEO;
	}

	@Override
	public BCcCustomerCarPoolProfileEO findCustomerCarPoolProfile(BCcDataId aCustomerId, Integer aYear) {

		BCcgCustomerCarPoolProfileEOMetadata metadata = BCcgCustomerCarPoolProfileEOMetadata.customerCarPoolProfile;
		HibernateQuery<BCcCustomerCarPoolProfileEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.customer.customerId.eq(aCustomerId));
		query.where(metadata.year.eq(aYear));

		BCcCustomerCarPoolProfileEO customerCarPoolProfileEO = findUniqueByQuery(query, false);
		return customerCarPoolProfileEO;
	}

	private BCcCustomerDocumentQueryBuilder createCustomerDocumentQueryBuilder(BCcDataId aCustomerId, Boolean aIsInternal) {
		return new BCcCustomerDocumentQueryBuilder(aCustomerId, aIsInternal);
	}

	@Override
	public BCcCustomerCarPoolProfileEO insertCustomerCarPoolProfile(BCcCustomerCarPoolProfileEO aCustomerCarPoolProfileEO) {
		BCcCustomerCarPoolProfileEO customerCarPoolProfileEO = insertData(aCustomerCarPoolProfileEO, true);

		BCcCustomerEO customerEO = customerCarPoolProfileEO.getCustomer();
		customerEO.getCustomerCarPoolProfileCollection().add(customerCarPoolProfileEO);

		return customerCarPoolProfileEO;
	}

	@Override
	public List<BCcDataId> getCustomerCarPoolProfileIdList(Integer aYear) {

		BCcgCustomerCarPoolProfileEOMetadata metadata = BCcgCustomerCarPoolProfileEOMetadata.customerCarPoolProfile;
		HibernateQuery<BCcCustomerCarPoolProfileEO> query = createDetachedQueryFrom(metadata);

		if (aYear != null) {
			query.where(metadata.year.eq(aYear));
		}

		return findAll(query.select(metadata.customerCarPoolProfileId));
	}

	@Override
	public BCcCustomerCarPoolProfileLeaserEO getCustomerCarPoolProfileLeaser(BCcDataId aCustomerCarPoolProfileLeaserId, LockMode aLockMode) {
		BCcCustomerCarPoolProfileLeaserEO customerCarPoolProfileLeaserEO = resolveData(
				BCcCustomerCarPoolProfileLeaserEO.class,
				aCustomerCarPoolProfileLeaserId,
				aLockMode);
		return customerCarPoolProfileLeaserEO;
	}

	@Override
	public BCcCustomerCarPoolProfileLeaserEO insertCustomerCarPoolProfileLeaser(BCcCustomerCarPoolProfileLeaserEO aCustomerCarPoolProfileLeaserEO) {
		BCcCustomerCarPoolProfileLeaserEO customerCarPoolProfileLeaserEO = insertData(aCustomerCarPoolProfileLeaserEO, true);

		BCcCustomerCarPoolProfileEO customerCarPoolProfileEO = customerCarPoolProfileLeaserEO.getCustomerCarPoolProfile();
		customerCarPoolProfileEO.getCustomerCarPoolProfileLeaserCollection().add(customerCarPoolProfileLeaserEO);

		return customerCarPoolProfileLeaserEO;
	}

	@Override
	public void deleteCustomerCarPoolProfileLeaser(BCcCustomerCarPoolProfileLeaserEO aCustomerCarPoolProfileLeaserEO) {
		BCcCustomerCarPoolProfileEO customerCarPoolProfileEO = aCustomerCarPoolProfileLeaserEO.getCustomerCarPoolProfile();
		customerCarPoolProfileEO.getCustomerCarPoolProfileLeaserCollection().remove(aCustomerCarPoolProfileLeaserEO);

		deleteData(aCustomerCarPoolProfileLeaserEO);
	}

	@Override
	public List<BCcCustomerCarPoolProfileLeaserEO> getCustomerCarPoolProfileLeaserList(
			BCcDataId aCustomerId, BCcDataId aLeaserCustomerId) {

		BCcgCustomerCarPoolProfileLeaserEOMetadata metadata = BCcgCustomerCarPoolProfileLeaserEOMetadata.customerCarPoolProfileLeaser;
		HibernateQuery<BCcCustomerCarPoolProfileLeaserEO> query = createDetachedQueryFrom(metadata);

		appendCustomerCarPoolProfileLeaserConditions(
				metadata,
				query,
				aCustomerId,
				aLeaserCustomerId);

		List<BCcCustomerCarPoolProfileLeaserEO> list = findAll(query);
		return list;
	}

	@Override
	public Long getCustomerCarPoolProfileLeaserCount(BCcDataId aCustomerId, BCcDataId aLeaserCustomerId) {

		BCcgCustomerCarPoolProfileLeaserEOMetadata metadata = BCcgCustomerCarPoolProfileLeaserEOMetadata.customerCarPoolProfileLeaser;
		HibernateQuery<BCcCustomerCarPoolProfileLeaserEO> query = createDetachedQueryFrom(metadata);

		appendCustomerCarPoolProfileLeaserConditions(
				metadata,
				query,
				aCustomerId,
				aLeaserCustomerId);

		Long count = this.getCount(query);
		return count;
	}

	private void appendCustomerCarPoolProfileLeaserConditions(
			BCcgCustomerCarPoolProfileLeaserEOMetadata aMetadata,
			HibernateQuery<BCcCustomerCarPoolProfileLeaserEO> aQuery,
			BCcDataId aCustomerId,
			BCcDataId aLeaserCustomerId) {

		if (aCustomerId != null) {
			aQuery.where(aMetadata.customerCarPoolProfile.customer.customerId.eq(aCustomerId));
		}
		if (aLeaserCustomerId != null) {
			aQuery.where(aMetadata.customer.customerId.eq(aLeaserCustomerId));
		}
	}

	@Override
	public BCcCustomerCarPoolEO insertCustomerCarPool(BCcCustomerCarPoolEO aCustomerCarPoolEO) {
		BCcCustomerCarPoolEO customerCarPoolEO = insertData(aCustomerCarPoolEO, true);

		BCcCustomerCarPoolProfileEO customerCarPoolProfileEO = customerCarPoolEO.getCustomerCarPoolProfile();
		customerCarPoolProfileEO.getCustomerCarPoolCollection().add(customerCarPoolEO);

		return customerCarPoolEO;
	}

	@Override
	public void deleteCustomerCarPool(BCcCustomerCarPoolEO aCustomerCarPoolEO) {
		BCcCustomerCarPoolProfileEO customerCarPoolProfileEO = aCustomerCarPoolEO.getCustomerCarPoolProfile();
		customerCarPoolProfileEO.getCustomerCarPoolCollection().remove(aCustomerCarPoolEO);

		deleteData(aCustomerCarPoolEO);
	}

	/* Customer customer interest */

	@Override
	public BCcCustomerCustomerInterestEO insertCustomerCustomerInterest(BCcCustomerCustomerInterestEO aCustomerCustomerInterestEO) {
		BCcCustomerCustomerInterestEO customerCustomerInterestEO = insertData(aCustomerCustomerInterestEO, true);

		BCcCustomerEO customerEO = customerCustomerInterestEO.getCustomer();
		customerEO.getCustomerCustomerInterestCollection().add(customerCustomerInterestEO);

		return customerCustomerInterestEO;
	}

	@Override
	public void deleteCustomerCustomerInterest(BCcCustomerCustomerInterestEO aCustomerCustomerInterestEO) {
		BCcCustomerEO customerEO = aCustomerCustomerInterestEO.getCustomer();
		customerEO.getCustomerCustomerInterestCollection().remove(aCustomerCustomerInterestEO);

		deleteData(aCustomerCustomerInterestEO);
	}

	/* Customer leaser */

	@Override
	public BCcCustomerLeaserEO getCustomerLeaser(BCcDataId aCustomerLeaserId, LockMode aLockMode) {
		BCcCustomerLeaserEO customerLeaserEO = resolveData(BCcCustomerLeaserEO.class, aCustomerLeaserId, aLockMode);
		return customerLeaserEO;
	}

	@Override
	public BCcCustomerLeaserEO findCustomerLeaser(BCcDataId aCustomerId, BCcDataId aLeaserCustomerId, BCcDataId aMarketMandantId) {

		BCcgCustomerLeaserEOMetadata metadata = BCcgCustomerLeaserEOMetadata.customerLeaser;

		HibernateQuery<BCcCustomerLeaserEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.customer.customerId.eq(aCustomerId));
		query.where(metadata.leaserCustomer.customerId.eq(aLeaserCustomerId));
		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));

		BCcCustomerLeaserEO customerLeaserEO = findUniqueByQuery(query, false);

		return customerLeaserEO;
	}

	@Override
	public BCcCustomerLeaserEO insertCustomerLeaser(BCcCustomerLeaserEO aCustomerLeaserEO) {
		BCcCustomerLeaserEO customerLeaserEO = insertData(aCustomerLeaserEO, true);

		BCcCustomerEO customerEO = customerLeaserEO.getCustomer();
		customerEO.getCustomerLeaserCollection().add(customerLeaserEO);

		BCcCustomerEO leaserCustomerEO = customerLeaserEO.getLeaserCustomer();
		leaserCustomerEO.getLeaserCustomerCollection().add(customerLeaserEO);

		return customerLeaserEO;
	}

	@Override
	public void deleteCustomerLeaser(BCcCustomerLeaserEO aCustomerLeaserEO) {
		BCcCustomerEO customerEO = aCustomerLeaserEO.getCustomer();
		customerEO.getCustomerLeaserCollection().remove(aCustomerLeaserEO);
		customerEO.getLeaserCustomerCollection().remove(aCustomerLeaserEO);

		deleteData(aCustomerLeaserEO);
	}

	@Override
	public List<BCcCustomerLeaserEO> getCustomerLeaserList(BCcDataId aCustomerId, BCcDataId aLeaserCustomerId) {

		BCcgCustomerLeaserEOMetadata metadata = BCcgCustomerLeaserEOMetadata.customerLeaser;

		HibernateQuery<BCcCustomerLeaserEO> query = createDetachedQueryFrom(metadata);

		if (aCustomerId != null) {
			query.where(metadata.customer.customerId.eq(aCustomerId));
		}
		if (aLeaserCustomerId != null) {
			query.where(metadata.leaserCustomer.customerId.eq(aLeaserCustomerId));
		}
		List<BCcCustomerLeaserEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcExternalCustomerLeaserEO getExternalCustomerLeaser(BCcDataId aExternalCustomerLeaserId, LockMode aLockMode) {
		BCcExternalCustomerLeaserEO externalCustomerLeaserEO = resolveData(
				BCcExternalCustomerLeaserEO.class,
				aExternalCustomerLeaserId,
				aLockMode);
		return externalCustomerLeaserEO;
	}

	@Override
	public BCcExternalCustomerLeaserEO insertExternalCustomerLeaser(BCcExternalCustomerLeaserEO aExternalCustomerLeaserEO) {
		BCcExternalCustomerLeaserEO externalCustomerLeaserEO = insertData(aExternalCustomerLeaserEO, true);
		externalCustomerLeaserEO.getCustomerLeaser().getExternalCustomerLeaserCollection().add(externalCustomerLeaserEO);
		return externalCustomerLeaserEO;
	}

	@Override
	public List<BCcDataId> getExternalCustomerLeaserIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId) {

		BCcgExternalCustomerLeaserEOMetadata metadata = BCcgExternalCustomerLeaserEOMetadata.externalCustomerLeaser;
		HibernateQuery<BCcExternalCustomerLeaserEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.customerLeaser.marketMandant.marketMandantId.eq(aMarketMandantId));
		}
		if (aExternalSystemCode != null) {
			query.where(metadata.externalSystem.externalSystemCode.eq(aExternalSystemCode));
		}
		if (aIsExportRequired != null) {
			query.where(metadata.isExportRequired.eq(aIsExportRequired));
		}
		if (aLastExternalSystemLogId != null) {
			query.where(metadata.lastExternalExportLog.externalSystemLog.externalSystemLogId.eq(aLastExternalSystemLogId));
		}

		List<BCcDataId> result = findAll(query.select(metadata.externalCustomerLeaserId));
		return result;
	}

	@Override
	public BCcExternalCustomerLeaserLogEO insertExternalCustomerLeaserLog(BCcExternalCustomerLeaserLogEO aExternalCustomerLeaserLogEO) {
		BCcExternalCustomerLeaserLogEO externalCustomerLeaserLogEO = insertData(aExternalCustomerLeaserLogEO, true);
		externalCustomerLeaserLogEO.getExternalCustomerLeaser().getExternalLogCollection().add(externalCustomerLeaserLogEO);

		return externalCustomerLeaserLogEO;
	}

	@Override
	public void deleteExternalCustomerLeaserLog(BCcExternalCustomerLeaserLogEO aExternalCustomerLeaserLogEO) {
		BCsCommonDaoUtils.releaseExternalSystemExportLog(
				aExternalCustomerLeaserLogEO.getExternalCustomerLeaser(),
				aExternalCustomerLeaserLogEO);
		deleteData(aExternalCustomerLeaserLogEO);
	}

	/* Customer person */

	@Override
	public BCcCustomerPersonEO getCustomerPerson(BCcDataId aCustomerPersonId, LockMode aLockMode) {
		BCcCustomerPersonEO customerPersonEO = resolveData(BCcCustomerPersonEO.class, aCustomerPersonId, aLockMode);
		return customerPersonEO;
	}

	@Override
	public BCcCustomerPersonEO findCustomerPerson(BCcDataId aCustomerId, String aFirstName, String aLastName) {

		BCcgCustomerPersonEOMetadata metadata = BCcgCustomerPersonEOMetadata.customerPerson;
		HibernateQuery<BCcCustomerPersonEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.customer.customerId.eq(aCustomerId));
		query.where(metadata.firstName.eq(aFirstName));
		query.where(metadata.lastName.eq(aLastName));

		List<BCcCustomerPersonEO> customerPersonList = findAll(query);
		if (customerPersonList.size() == 1) {
			return customerPersonList.get(0);
		}
		else {
			return null;
		}
	}

	@Override
	public boolean resolveIsCustomerPersonReferenced(BCcDataId aCustomerPersonId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(Arrays.asList(
						BCcgCustomerPersonEOMetadata.customerPerson,
						BCcgContactParticipantEOMetadata.contactParticipant
				)),
				new ArrayList<>(Arrays.asList(
						BCcgCustomerPersonEOMetadata.customerPerson.secretaryCustomerPerson.customerPersonId,
						BCcgContactParticipantEOMetadata.contactParticipant.customerPerson.customerPersonId
				)),
				aCustomerPersonId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public BCcCustomerPersonEO insertCustomerPerson(
			BCcCustomerPersonEO aCustomerPersonEO,
			BCcConsentToPersonalDataProcessingEO aConsentToPersonalDataProcessingEO,
			boolean aIsMainCustomerPerson) {
		BCcCustomerPersonEO customerPersonEO = insertData(aCustomerPersonEO, true);

		BCcCustomerEO customerEO = customerPersonEO.getCustomer();
		customerEO.getCustomerPersonCollection().add(customerPersonEO);

		if (aConsentToPersonalDataProcessingEO != null) {
			insertConsentToPersonalDataProcessing(customerPersonEO, aConsentToPersonalDataProcessingEO);
		}

		updateMainCustomerPerson(customerPersonEO, aIsMainCustomerPerson);

		return customerPersonEO;
	}

	@Override
	public void updateCustomerPerson(
			BCcCustomerPersonEO aCustomerPersonEO,
			BCcConsentToPersonalDataProcessingEO aConsentToPersonalDataProcessingEO,
			boolean aIsMainCustomerPerson) {

		updateData(aCustomerPersonEO);

		if (aConsentToPersonalDataProcessingEO != null) {
			if (!BCsObjectUtils.objectsEqual(aConsentToPersonalDataProcessingEO, aCustomerPersonEO.getLastConsentToPersonalDataProcessing())) {
				insertConsentToPersonalDataProcessing(aCustomerPersonEO, aConsentToPersonalDataProcessingEO);
			}
		}

		updateMainCustomerPerson(aCustomerPersonEO, aIsMainCustomerPerson);
	}

	/**
	 * Inserts consent to personal data processing
	 *
	 * @param aCustomerPersonEO Customer person EO
	 * @param aConsentToPersonalDataProcessingEO New consent to personal data processing
	 */
	private void insertConsentToPersonalDataProcessing(
			BCcCustomerPersonEO aCustomerPersonEO,
			BCcConsentToPersonalDataProcessingEO aConsentToPersonalDataProcessingEO) {
		aConsentToPersonalDataProcessingEO.setCustomerPerson(aCustomerPersonEO);
		BCcConsentToPersonalDataProcessingEO consentToPersonalDataProcessingEO = insertData(aConsentToPersonalDataProcessingEO, true);

		aCustomerPersonEO.getConsentToPersonalDataProcessingCollection().add(consentToPersonalDataProcessingEO);
		aCustomerPersonEO.setLastConsentToPersonalDataProcessing(consentToPersonalDataProcessingEO);
	}

	@Override
	public void deleteCustomerPerson(BCcCustomerPersonEO aCustomerPersonEO) {
		BCcCustomerEO customerEO = aCustomerPersonEO.getCustomer();
		customerEO.getCustomerPersonCollection().remove(aCustomerPersonEO);

		if (BCsObjectUtils.objectsEqual(customerEO.getMainCustomerPerson(), aCustomerPersonEO)) {
			customerEO.setMainCustomerPerson(null);
		}

		deleteData(aCustomerPersonEO);
	}

	/**
	 * Updates main customer person
	 *
	 * @param aCustomerPersonEO Customer person
	 * @param aIsMain is main
	 */
	private void updateMainCustomerPerson(BCcCustomerPersonEO aCustomerPersonEO, boolean aIsMain) {
		BCcCustomerEO customerEO = aCustomerPersonEO.getCustomer();

		if (aIsMain) {
			customerEO.setMainCustomerPerson(aCustomerPersonEO);
		}
		else {
			if (BCsObjectUtils.objectsEqual(customerEO.getMainCustomerPerson(), aCustomerPersonEO)) {
				customerEO.setMainCustomerPerson(null);
			}
		}
	}

	@Override
	public List<BCcCustomerPersonEO> resolveCustomerPersonList(
			BCiMarketCondition aMarketCondition,
			BCcDataId aCustomerId,
			Collection<BCcDataId> aCustomerIdCollection,
			BCnCustomerType[] aCustomerTypes,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			BCcDataId[] aCustomerBranchIds,
			BCcDataId[] aCustomerInterestIds,
			BCcDataId[] aCustomerPersonInterestIds,
			BCcDataId[] aCustomerPersonResponsibleUserIds,
			Boolean aIsActive,
			Boolean aIsMainCustomerPerson,
			Boolean aCustomerPersonSecretaryExist,
			Boolean aIsPhoneNotAllowed,
			Boolean aIsMobileNotAllowed,
			Boolean aIsPostNotAllowed,
			Boolean aIsEmailNotAllowed,
			String[] aZipCodes,
			String aSearchPattern) {

		BCcgCustomerPersonEOMetadata metadata = BCcgCustomerPersonEOMetadata.customerPerson;
		HibernateQuery<BCcCustomerPersonEO> query = createDetachedQueryFrom(metadata);

		BCcgCustomerEOMetadata customerMetadata = BCcgCustomerEOMetadata.customer;
		query.innerJoin(metadata.customer, customerMetadata);

		appendCustomerPersonListConditions(
				query,
				metadata,
				customerMetadata,
				aMarketCondition,
				aCustomerId,
				aCustomerTypes,
				aResponsibleSalesAreaKamUserIds,
				aCustomerBranchIds,
				aCustomerInterestIds,
				aCustomerPersonInterestIds,
				aCustomerPersonResponsibleUserIds,
				aIsActive,
				aIsMainCustomerPerson,
				null,
				aCustomerPersonSecretaryExist,
				aIsPhoneNotAllowed,
				aIsMobileNotAllowed,
				aIsPostNotAllowed,
				aIsEmailNotAllowed,
				aZipCodes,
				aSearchPattern);

		if (aCustomerIdCollection != null) {
			query.where(metadata.customer.customerId.in(aCustomerIdCollection, false));
		}

		query.orderBy(metadata.lastName.asc());
		query.orderBy(metadata.firstName.asc());
		query.orderBy(customerMetadata.customerLegalName.asc());

		List<BCcCustomerPersonEO> recordList = findAll(query);
		return recordList;
	}

	@Override
	public Long countCustomerPersons(
			BCiMarketCondition aMarketCondition,
			BCnCustomerType[] aCustomerTypes,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			BCcDataId[] aCustomerBranchIds,
			BCcDataId[] aCustomerInterestIds,
			BCcDataId[] aCustomerPersonInterestIds,
			BCcDataId[] aCustomerPersonResponsibleUserIds,
			Boolean aIsMainCustomerPerson,
			BCcDataId aSecretaryCustomerPersonId,
			Boolean aIsPhoneNotAllowed,
			Boolean aIsMobileNotAllowed,
			Boolean aIsPostNotAllowed,
			Boolean aIsEmailNotAllowed,
			String[] aZipCodes,
			String aSearchPattern) {

		BCcgCustomerPersonEOMetadata metadata = BCcgCustomerPersonEOMetadata.customerPerson;
		HibernateQuery<BCcCustomerPersonEO> query = createDetachedQueryFrom(metadata);

		BCcgCustomerEOMetadata customerMetadata = BCcgCustomerEOMetadata.customer;
		query.innerJoin(metadata.customer, customerMetadata);

		appendCustomerPersonListConditions(
				query,
				metadata,
				customerMetadata,
				aMarketCondition,
				null,
				aCustomerTypes,
				aResponsibleSalesAreaKamUserIds,
				aCustomerBranchIds,
				aCustomerInterestIds,
				aCustomerPersonInterestIds,
				aCustomerPersonResponsibleUserIds,
				null,
				aIsMainCustomerPerson,
				aSecretaryCustomerPersonId,
				null,
				aIsPhoneNotAllowed,
				aIsMobileNotAllowed,
				aIsPostNotAllowed,
				aIsEmailNotAllowed,
				aZipCodes,
				aSearchPattern);

		Long count = getCount(query);
		return count;
	}

	private void appendCustomerPersonListConditions(
			HibernateQuery<?> aQuery,
			BCcgCustomerPersonEOMetadata aCustomerPersonMetadata,
			BCcgCustomerEOMetadata aCustomerMetadata,
			BCiMarketCondition aMarketCondition,
			BCcDataId aCustomerId,
			BCnCustomerType[] aCustomerTypes,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			BCcDataId[] aCustomerBranchIds,
			BCcDataId[] aCustomerInterestIds,
			BCcDataId[] aCustomerPersonInterestIds,
			BCcDataId[] aCustomerPersonResponsibleUserIds,
			Boolean aIsActive,
			Boolean aIsMainCustomerPerson,
			BCcDataId aSecretaryCustomerPersonId,
			Boolean aCustomerPersonSecretaryExist,
			Boolean aIsPhoneNotAllowed,
			Boolean aIsMobileNotAllowed,
			Boolean aIsPostNotAllowed,
			Boolean aIsEmailNotAllowed,
			String[] aZipCodes,
			String aSearchPattern) {

		BCcgConsentToPersonalDataProcessingEOMetadata lastConsentToPersonalDataProcessingMetadata = new BCcgConsentToPersonalDataProcessingEOMetadata(
				"lastConsentToPersonalDataProcessing");
		aQuery.leftJoin(aCustomerPersonMetadata.lastConsentToPersonalDataProcessing, lastConsentToPersonalDataProcessingMetadata);

		appendCustomerListConditions(
				aQuery,
				aCustomerMetadata,
				aMarketCondition,
				null,
				null,
				null,
				null,
				null,
				null,
				aCustomerTypes,
				null,
				null,
				null,
				null,
				null,
				aResponsibleSalesAreaKamUserIds,
				null,
				null,
				aCustomerBranchIds,
				aCustomerInterestIds,
				null,
				null);

		if (aCustomerId != null) {
			aQuery.where(aCustomerMetadata.customerId.eq(aCustomerId));
		}

		if ((aCustomerPersonInterestIds != null) && (aCustomerPersonInterestIds.length > 0)) {

			BCcgCustomerPersonInterestEOMetadata customerPersonInterestMetadata = BCcgCustomerPersonInterestEOMetadata.customerPersonInterest;
			HibernateQuery<BCcCustomerPersonInterestEO> customerPersonInterestQuery = createDetachedQueryFrom(
					customerPersonInterestMetadata);

			customerPersonInterestQuery.select(customerPersonInterestMetadata.customerPersonInterestId);

			customerPersonInterestQuery.where(customerPersonInterestMetadata.customerPerson.customerPersonId.eq(aCustomerPersonMetadata.customerPersonId));
			customerPersonInterestQuery.where(customerPersonInterestMetadata.customerInterest.customerInterestId.in(aCustomerPersonInterestIds));

			aQuery.where(customerPersonInterestQuery.exists());
		}

		if ((aCustomerPersonResponsibleUserIds != null) && (aCustomerPersonResponsibleUserIds.length > 0)) {

			BCcgCustomerPersonResponsiblePersonEOMetadata customerPersonResponsiblePersonMetadata = BCcgCustomerPersonResponsiblePersonEOMetadata.customerPersonResponsiblePerson;
			HibernateQuery<BCcCustomerPersonResponsiblePersonEO> customerPersonResponsiblePersonQuery = createDetachedQueryFrom(
					customerPersonResponsiblePersonMetadata);

			customerPersonResponsiblePersonQuery.select(customerPersonResponsiblePersonMetadata.customerPersonResponsiblePersonId);

			customerPersonResponsiblePersonQuery.where(customerPersonResponsiblePersonMetadata.customerPerson.customerPersonId
					.eq(aCustomerPersonMetadata.customerPersonId));
			customerPersonResponsiblePersonQuery.where(customerPersonResponsiblePersonMetadata.user.userId.in(
					aCustomerPersonResponsibleUserIds,
					false));

			aQuery.where(customerPersonResponsiblePersonQuery.exists());
		}

		if (aIsActive != null) {
			aQuery.where(aCustomerPersonMetadata.active.eq(aIsActive));
		}
		if (aIsMainCustomerPerson != null) {
			if (aIsMainCustomerPerson) {
				aQuery.where(aCustomerMetadata.mainCustomerPerson.eq(aCustomerPersonMetadata));
			}
			else {
				aQuery.where(aCustomerMetadata.mainCustomerPerson.ne(aCustomerPersonMetadata));
			}
		}

		if (aSecretaryCustomerPersonId != null) {
			aQuery.where(aCustomerPersonMetadata.secretaryCustomerPerson.customerPersonId.eq(aSecretaryCustomerPersonId));
		}

		if (aCustomerPersonSecretaryExist != null) {
			if (aCustomerPersonSecretaryExist) {
				aQuery.where(aCustomerPersonMetadata.secretaryCustomerPerson.isNotNull());
			}
			else {
				aQuery.where(aCustomerPersonMetadata.secretaryCustomerPerson.isNull());
			}
		}

		if (aIsPhoneNotAllowed != null) {
			BooleanBuilder booleanBuilder = new BooleanBuilder(lastConsentToPersonalDataProcessingMetadata.phoneNotAllowed.eq(aIsPhoneNotAllowed));
			if (Boolean.TRUE.equals(aIsPhoneNotAllowed)) {
				booleanBuilder.or(lastConsentToPersonalDataProcessingMetadata.consentToPersonalDataProcessingId.isNull());
			}
			aQuery.where(booleanBuilder.getValue());
		}

		if (aIsMobileNotAllowed != null) {
			BooleanBuilder booleanBuilder = new BooleanBuilder(lastConsentToPersonalDataProcessingMetadata.mobileNotAllowed.eq(aIsMobileNotAllowed));
			if (Boolean.TRUE.equals(aIsMobileNotAllowed)) {
				booleanBuilder.or(lastConsentToPersonalDataProcessingMetadata.consentToPersonalDataProcessingId.isNull());
			}
			aQuery.where(booleanBuilder.getValue());
		}

		if (aIsPostNotAllowed != null) {

			BooleanBuilder booleanBuilder = new BooleanBuilder(lastConsentToPersonalDataProcessingMetadata.postNotAllowed.eq(aIsPostNotAllowed));
			if (Boolean.TRUE.equals(aIsPostNotAllowed)) {
				booleanBuilder.or(lastConsentToPersonalDataProcessingMetadata.consentToPersonalDataProcessingId.isNull());
			}
			aQuery.where(booleanBuilder.getValue());
		}

		if (aIsEmailNotAllowed != null) {
			BooleanBuilder booleanBuilder = new BooleanBuilder(lastConsentToPersonalDataProcessingMetadata.emailNotAllowed.eq(aIsEmailNotAllowed));
			if (Boolean.TRUE.equals(aIsEmailNotAllowed)) {
				booleanBuilder.or(lastConsentToPersonalDataProcessingMetadata.consentToPersonalDataProcessingId.isNull());
			}
			aQuery.where(booleanBuilder.getValue());
		}

		if ((aZipCodes != null) && (aZipCodes.length > 0)) {

			BooleanBuilder booleanBuilder = new BooleanBuilder();
			for (String zipCode : aZipCodes) {
				booleanBuilder.or(aCustomerPersonMetadata.zip.startsWithIgnoreCase(zipCode));
			}

			aQuery.where(booleanBuilder.getValue());
		}

		if ((aSearchPattern != null) && (!aSearchPattern.isEmpty())) {
			aQuery.where(aCustomerPersonMetadata.firstName.startsWithIgnoreCase(aSearchPattern)
					.or(aCustomerPersonMetadata.lastName.startsWithIgnoreCase(aSearchPattern))
					.or(aCustomerMetadata.customerLegalName.containsIgnoreCase(aSearchPattern))
					.or(aCustomerMetadata.customerNationalIdent.containsIgnoreCase(aSearchPattern)));
		}

	}

	@Override
	public List<BCiCustomerPersonItemOTO> getCustomerPersonItemList(BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerPersonQueryBuilder queryBuilder = createCustomerPersonQueryBuilder(aCustomerId);
		HibernateQuery<BCiCustomerPersonItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiCustomerPersonItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getCustomerPersonItemCount(BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerPersonQueryBuilder queryBuilder = createCustomerPersonQueryBuilder(aCustomerId);
		HibernateQuery<BCiCustomerPersonItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);

		return count;
	}

	private BCcCustomerPersonQueryBuilder createCustomerPersonQueryBuilder(BCcDataId aCustomerId) {
		return new BCcCustomerPersonQueryBuilder(aCustomerId);
	}

	@Override
	public BCcCustomerPersonInterestEO insertCustomerPersonInterest(BCcCustomerPersonInterestEO aCustomerPersonInterestEO) {
		BCcCustomerPersonInterestEO customerPersonInterestEO = insertData(aCustomerPersonInterestEO, true);

		BCcCustomerPersonEO customerPersonEO = customerPersonInterestEO.getCustomerPerson();
		customerPersonEO.getCustomerPersonInterestCollection().add(customerPersonInterestEO);

		return customerPersonInterestEO;
	}

	@Override
	public void deleteCustomerPersonInterest(BCcCustomerPersonInterestEO aCustomerPersonInterestEO) {
		BCcCustomerPersonEO customerPersonEO = aCustomerPersonInterestEO.getCustomerPerson();
		customerPersonEO.getCustomerPersonInterestCollection().remove(aCustomerPersonInterestEO);

		deleteData(aCustomerPersonInterestEO);
	}

	@Override
	public BCcCustomerPersonResponsiblePersonEO insertCustomerPersonResponsiblePerson(
			BCcCustomerPersonResponsiblePersonEO aCustomerPersonResponsiblePersonEO) {
		BCcCustomerPersonResponsiblePersonEO customerPersonResponsiblePersonEO = insertData(aCustomerPersonResponsiblePersonEO, true);

		BCcCustomerPersonEO customerPersonEO = customerPersonResponsiblePersonEO.getCustomerPerson();
		customerPersonEO.getCustomerPersonResponsiblePersonCollection().add(customerPersonResponsiblePersonEO);

		return customerPersonResponsiblePersonEO;
	}

	@Override
	public void deleteCustomerPersonResponsiblePerson(BCcCustomerPersonResponsiblePersonEO aCustomerPersonResponsiblePersonEO) {
		BCcCustomerPersonEO customerPersonEO = aCustomerPersonResponsiblePersonEO.getCustomerPerson();
		customerPersonEO.getCustomerPersonResponsiblePersonCollection().remove(aCustomerPersonResponsiblePersonEO);

		deleteData(aCustomerPersonResponsiblePersonEO);
	}

	@Override
	public BCcCustomerPersonOptInEmailEO getCustomerPersonOptInEmail(BCcDataId aCustomerPersonOptInEmailId, LockMode aLockMode) {
		BCcCustomerPersonOptInEmailEO result = resolveData(BCcCustomerPersonOptInEmailEO.class, aCustomerPersonOptInEmailId, aLockMode);
		return result;
	}

	@Override
	public BCcCustomerPersonOptInEmailEO insertCustomerPersonOptInEmail(BCcCustomerPersonOptInEmailEO aCustomerPersonOptInEmailEO) {

		BCcCustomerPersonOptInEmailEO customerPersonOptInEmailEO = insertData(aCustomerPersonOptInEmailEO, true);
		customerPersonOptInEmailEO.getCustomerPerson().getCustomerPersonOptInEmailCollection().add(customerPersonOptInEmailEO);
		return customerPersonOptInEmailEO;
	}

	@Override
	public BCcCustomerRrdiNumberEO getCustomerRrdiNumber(BCcDataId aCustomerRrdiNumberId, LockMode aLockMode) {
		BCcCustomerRrdiNumberEO customerRrdiNumberEO = resolveData(BCcCustomerRrdiNumberEO.class, aCustomerRrdiNumberId, aLockMode);
		return customerRrdiNumberEO;
	}

	@Override
	public BCcCustomerRrdiNumberEO insertCustomerRrdiNumber(BCcCustomerRrdiNumberEO aCustomerRrdiNumberEO) {

		BCcCustomerRrdiNumberEO customerRrdiNumberEO = insertData(aCustomerRrdiNumberEO, true);
		customerRrdiNumberEO.getCustomer().getCustomerRrdiNumberCollection().add(customerRrdiNumberEO);
		return customerRrdiNumberEO;
	}

	@Override
	public BCcCustomerRrdiNumberEO findActiveCustomerRrdiNumber(BCcDataId aCustomerId, BCcDataId aMarketMandantId) {
		BCcgCustomerRrdiNumberEOMetadata metadata = BCcgCustomerRrdiNumberEOMetadata.customerRrdiNumber;
		HibernateQuery<BCcCustomerRrdiNumberEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.customer.customerId.eq(aCustomerId));
		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.active.eq(true));

		BCcCustomerRrdiNumberEO result = findUniqueByQuery(query, false);
		return result;
	}

	@Override
	public BCcCustomerRrdiNumberEO findActiveCustomerRrdiNumber(BCcDataId aMarketMandantId, String aRrdiNumber) {
		BCcgCustomerRrdiNumberEOMetadata metadata = BCcgCustomerRrdiNumberEOMetadata.customerRrdiNumber;
		HibernateQuery<BCcCustomerRrdiNumberEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.rrdiNumber.eq(aRrdiNumber));
		query.where(metadata.active.eq(true));

		BCcCustomerRrdiNumberEO result = findUniqueByQuery(query, false);
		return result;
	}

	@Override
	public List<BCcCustomerRrdiNumberEO> getCustomerRrdiNumberList(
			BCcDataId aMarketMandantId, String aRrdiNumber, Date aReferenceDate) {

		BCcgCustomerRrdiNumberEOMetadata metadata = BCcgCustomerRrdiNumberEOMetadata.customerRrdiNumber;
		HibernateQuery<BCcCustomerRrdiNumberEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}
		if (aRrdiNumber != null) {
			query.where(metadata.rrdiNumber.eq(aRrdiNumber));
		}
		if (aReferenceDate != null) {
			query.where(metadata.createdAt.loe(aReferenceDate));
			query.where(metadata.deactivatedAt.isNull().or(metadata.deactivatedAt.goe(aReferenceDate)));
		}

		List<BCcCustomerRrdiNumberEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCcDataId> getCustomerRrdiNumberIdList(
			Boolean aActive,
			Date aRrdiTerminationAtStartDate,
			Date aRrdiTerminationAtEndDate,
			BCcDataId aExternalSystemLogId,
			Boolean aIncludeInvalidRelations,
			Boolean aIsSlaveRrdiNumber,
			BCcDataId aLastCustomerRrdiNumberId,
			Integer aRecordCount) {

		BCcgCustomerRrdiNumberEOMetadata customerRrdiNumberMetadata = BCcgCustomerRrdiNumberEOMetadata.customerRrdiNumber;
		HibernateQuery<BCcCustomerRrdiNumberEO> query = createDetachedQueryFrom(customerRrdiNumberMetadata);

		if (aActive != null) {
			query.where(customerRrdiNumberMetadata.active.eq(aActive));
		}

		if (aRrdiTerminationAtStartDate != null || aRrdiTerminationAtEndDate != null || aExternalSystemLogId != null) {

			BCcgArcadActorEOMetadata arcadActorMetadata = BCcgArcadActorEOMetadata.arcadActor;

			if (Boolean.TRUE.equals(aIncludeInvalidRelations)) {
				if (aExternalSystemLogId != null) {
					throw new IllegalArgumentException("invalid relation does not have relation to log! ");
				}

				query.leftJoin(arcadActorMetadata).on(customerRrdiNumberMetadata.rrdiNumber.eq(arcadActorMetadata.rrdiNumber).and(
						customerRrdiNumberMetadata.marketMandant.eq(arcadActorMetadata.marketMandant)));
				query.where(arcadActorMetadata.isNull()
						.or(arcadActorMetadata.dateRes.between(aRrdiTerminationAtStartDate, aRrdiTerminationAtEndDate)));
			}
			else {
				query.innerJoin(arcadActorMetadata).on(customerRrdiNumberMetadata.rrdiNumber.eq(arcadActorMetadata.rrdiNumber).and(
						customerRrdiNumberMetadata.marketMandant.eq(arcadActorMetadata.marketMandant)));

				if (aRrdiTerminationAtStartDate != null || aRrdiTerminationAtEndDate != null) {
					query.where(arcadActorMetadata.dateRes.between(aRrdiTerminationAtStartDate, aRrdiTerminationAtEndDate));
				}
				if (aExternalSystemLogId != null) {
					query.where(arcadActorMetadata.lastExternalSystemLog.externalSystemLogId.eq(aExternalSystemLogId));
				}
			}

		}
		else if (aIncludeInvalidRelations != null) {
			throw new IllegalArgumentException("aIncludeInvalidRelations must be null!");
		}

		if (aLastCustomerRrdiNumberId != null) {
			query.where(customerRrdiNumberMetadata.customerRrdiNumberId.gt(aLastCustomerRrdiNumberId));
		}

		if (aIsSlaveRrdiNumber != null) {
			if (aIsSlaveRrdiNumber) {
				query.where(customerRrdiNumberMetadata.marketMandant.market.isDsRrdiSharedWithCitroen.eq(true)
						.and(customerRrdiNumberMetadata.marketMandant.mandant.mandant.eq(BCnMandant.DS)));
			}
			else {
				query.where(customerRrdiNumberMetadata.marketMandant.market.isDsRrdiSharedWithCitroen.eq(false)
						.or(customerRrdiNumberMetadata.marketMandant.mandant.mandant.ne(BCnMandant.DS)));
			}

		}

		query.orderBy(customerRrdiNumberMetadata.customerRrdiNumberId.asc());

		List<BCcDataId> customerRrdiNumberIdList = findAll(query.select(customerRrdiNumberMetadata.customerRrdiNumberId), 0, aRecordCount);
		return customerRrdiNumberIdList;
	}

	@Override
	public List<BCiCustomerRrdiNumberRelationItemOTO> getCustomerRrdiNumberRelationItemList(
			BCiMarketMandantCondition aMarketMandantCondition, BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerRrdiNumberForGridQueryBuilder queryBuilder = createCustomerRrdiNumberForGridQueryBuilder(
				aMarketMandantCondition,
				aCustomerId);
		HibernateQuery<BCiCustomerRrdiNumberRelationItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiCustomerRrdiNumberRelationItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getCustomerRrdiNumberRelationItemCount(
			BCiMarketMandantCondition aMarketMandantCondition, BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter) {
		BCcCustomerRrdiNumberForGridQueryBuilder queryBuilder = createCustomerRrdiNumberForGridQueryBuilder(
				aMarketMandantCondition,
				aCustomerId);
		HibernateQuery<BCiCustomerRrdiNumberRelationItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long result = getCount(query);
		return result;
	}

	private BCcCustomerRrdiNumberForGridQueryBuilder createCustomerRrdiNumberForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aCustomerId) {
		BCcCustomerRrdiNumberForGridQueryBuilder queryBuilder = new BCcCustomerRrdiNumberForGridQueryBuilder(
				aMarketMandantCondition,
				aCustomerId);
		return queryBuilder;
	}

	/* Customer payment term */

	@Override
	public BCcCustomerPaymentTermEO getCustomerPaymentTerm(BCcDataId aCustomerPaymentTermId, LockMode aLockMode) {
		BCcCustomerPaymentTermEO customerPaymentTermEO = resolveData(BCcCustomerPaymentTermEO.class, aCustomerPaymentTermId, aLockMode);
		return customerPaymentTermEO;
	}

	@Override
	public BCcCustomerPaymentTermEO insertCustomerPaymentTerm(BCcCustomerPaymentTermEO aCustomerPaymentTermEO) {
		BCcCustomerPaymentTermEO customerPaymentTermEO = insertData(aCustomerPaymentTermEO, true);
		customerPaymentTermEO.getCustomer().getCustomerPaymentTermCollection().add(customerPaymentTermEO);
		return customerPaymentTermEO;
	}

	@Override
	public void deleteCustomerPaymentTerm(BCcCustomerPaymentTermEO aCustomerPaymentTermEO) {
		aCustomerPaymentTermEO.getCustomer().getCustomerPaymentTermCollection().remove(aCustomerPaymentTermEO);
		deleteData(aCustomerPaymentTermEO);
	}

	@Override
	public List<BCcCustomerPaymentTermEO> getCustomerPaymentTermList(
			BCcDataId aCustomerId,
			BCcDateRange aValidSince,
			BCcDateRange aValidUntil,
			Collection<BCnCustomerPaymentTermState> aCustomerPaymentTermStateCollection) {

		BCcgCustomerPaymentTermEOMetadata metadata = BCcgCustomerPaymentTermEOMetadata.customerPaymentTerm;
		HibernateQuery<BCcCustomerPaymentTermEO> query = createDetachedQueryFrom(metadata);

		if (aCustomerId != null) {
			query.where(metadata.customer.customerId.eq(aCustomerId));
		}
		if (aValidSince != null) {
			query.where(metadata.validSince.between(aValidSince));
		}
		if (aValidUntil != null) {
			query.where(metadata.validUntil.between(aValidUntil));
		}

		if (aCustomerPaymentTermStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.state, aCustomerPaymentTermStateCollection, false));
		}

		List<BCcCustomerPaymentTermEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCiCustomerPaymentTermFlatItemOTO> getCustomerPaymentTermFlatItemList(
			BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerPaymentTermForGridQueryBuilder queryBuilder = createCustomerPaymentTermForGridQueryBuilder(
				aCustomerId);
		HibernateQuery<BCiCustomerPaymentTermFlatItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiCustomerPaymentTermFlatItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getCustomerPaymentTermFlatItemCount(BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerPaymentTermForGridQueryBuilder queryBuilder = createCustomerPaymentTermForGridQueryBuilder(
				aCustomerId);
		HibernateQuery<BCiCustomerPaymentTermFlatItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long result = getCount(query);
		return result;
	}

	private BCcCustomerPaymentTermForGridQueryBuilder createCustomerPaymentTermForGridQueryBuilder(BCcDataId aCustomerId) {
		return new BCcCustomerPaymentTermForGridQueryBuilder(aCustomerId);
	}

	@Override
	public BCcCustomerPaymentTermSequenceEO findOrCreateCustomerPaymentTermSequence(
			BCcDataId aMarketId,
			Integer aYear) {

		BCcCustomerPaymentTermSequenceEO resultEO = findOrCreateNumberSequence(
				BCcgCustomerPaymentTermSequenceEOMetadata.customerPaymentTermSequence,
				(HibernateQuery<BCcCustomerPaymentTermSequenceEO> aQuery, BCcgCustomerPaymentTermSequenceEOMetadata aMetadata) -> {
					aQuery.where(aMetadata.market.marketId.eq(aMarketId));
					aQuery.where(aMetadata.year.eq(aYear));
				},
				() -> {
					Integer initialNumber = 1;
					BCcMarketEO marketEO = resolveData(BCcMarketEO.class, aMarketId, LockMode.NONE);

					BCcCustomerPaymentTermSequenceEO customerPaymentTermSequenceEO = new BCcCustomerPaymentTermSequenceEO();
					customerPaymentTermSequenceEO.setMarket(marketEO);
					customerPaymentTermSequenceEO.setYear(aYear);
					customerPaymentTermSequenceEO.setNextCustomerPaymentTermApprovalNumber(initialNumber);
					customerPaymentTermSequenceEO = insertData(customerPaymentTermSequenceEO, true);

					return customerPaymentTermSequenceEO;
				});

		return resultEO;
	}

	@Override
	public BCcCustomerPaymentTermApprovalEO getCustomerPaymentTermApproval(BCcDataId aCustomerPaymentTermApprovalId, LockMode aLockMode) {
		BCcCustomerPaymentTermApprovalEO customerPaymentTermApprovalEO = resolveData(
				BCcCustomerPaymentTermApprovalEO.class,
				aCustomerPaymentTermApprovalId,
				aLockMode);
		return customerPaymentTermApprovalEO;
	}

	@Override
	public BCcCustomerPaymentTermApprovalEO insertCustomerPaymentTermApproval(BCcCustomerPaymentTermApprovalEO aCustomerPaymentTermApprovalEO) {
		BCcCustomerPaymentTermApprovalEO customerPaymentTermApprovalEO = insertData(aCustomerPaymentTermApprovalEO, true);
		return customerPaymentTermApprovalEO;
	}

	@Override
	public BCcCustomerPaymentTermApprovalItemEO getCustomerPaymentTermApprovalItem(
			BCcDataId aCustomerPaymentTermApprovalItemId,
			LockMode aLockMode) {
		BCcCustomerPaymentTermApprovalItemEO customerPaymentTermApprovalItemEO = resolveData(
				BCcCustomerPaymentTermApprovalItemEO.class,
				aCustomerPaymentTermApprovalItemId,
				aLockMode);
		return customerPaymentTermApprovalItemEO;
	}

	@Override
	public BCcCustomerPaymentTermApprovalItemEO getCustomerPaymentTermApprovalMainItem(BCcDataId aCustomerPaymentTermApprovalId) {

		BCcgCustomerPaymentTermApprovalItemEOMetadata metadata = BCcgCustomerPaymentTermApprovalItemEOMetadata.customerPaymentTermApprovalItem;

		BCcCustomerPaymentTermApprovalItemEO customerPaymentTermApprovalItemEO = findUniqueByPredicates(
				metadata,
				false,
				metadata.customerPaymentTermApproval.customerPaymentTermApprovalId.eq(aCustomerPaymentTermApprovalId),
				metadata.customerRelationType.eq(BCnCustomerRelationType.MASTER).or(metadata.customerRelationType.eq(BCnCustomerRelationType.NONE)));
		if (customerPaymentTermApprovalItemEO != null) {
			return customerPaymentTermApprovalItemEO;
		}

		customerPaymentTermApprovalItemEO = findUniqueByPredicates(
				metadata,
				true,
				metadata.customerPaymentTermApproval.customerPaymentTermApprovalId.eq(aCustomerPaymentTermApprovalId));

		return customerPaymentTermApprovalItemEO;
	}

	@Override
	public BCcCustomerPaymentTermApprovalItemEO insertCustomerPaymentTermApprovalItem(BCcCustomerPaymentTermApprovalItemEO aCustomerPaymentTermApprovalItemEO) {
		BCcCustomerPaymentTermApprovalItemEO customerPaymentTermApprovalItemEO = insertData(aCustomerPaymentTermApprovalItemEO, true);
		customerPaymentTermApprovalItemEO.getCustomerPaymentTerm().setCustomerPaymentTermApprovalItem(aCustomerPaymentTermApprovalItemEO);
		customerPaymentTermApprovalItemEO.getCustomerPaymentTermApproval().getCustomerPaymentTermApprovalItemCollection().add(
				customerPaymentTermApprovalItemEO);
		return customerPaymentTermApprovalItemEO;
	}

	@Override
	public BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO insertCustomerPaymentTermApprovalAuthorizationRankingGroup(
			BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO aCustomerPaymentTermApprovalAuthorizationRankingGroupEO) {

		BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO customerPaymentTermApprovalAuthorizationRankingGroupEO = insertData(
				aCustomerPaymentTermApprovalAuthorizationRankingGroupEO,
				true);
		customerPaymentTermApprovalAuthorizationRankingGroupEO.getCustomerPaymentTermApprovalItem().getCustomerPaymentTermApprovalAuthorizationRankingGroupCollection().add(
				customerPaymentTermApprovalAuthorizationRankingGroupEO);
		return customerPaymentTermApprovalAuthorizationRankingGroupEO;
	}

	@Override
	public BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO getCustomerPaymentTermApprovalAuthorizationRankingGroup(
			BCcDataId aCustomerPaymentTermApprovalAuthorizationRankingGroupId,
			LockMode aLockMode) {
		BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO customerPaymentTermApprovalAuthorizationRankingGroupEO = resolveData(
				BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO.class,
				aCustomerPaymentTermApprovalAuthorizationRankingGroupId,
				aLockMode);
		return customerPaymentTermApprovalAuthorizationRankingGroupEO;
	}

	@Override
	public BCcCustomerPaymentTermApprovalAuthorizationEO getCustomerPaymentTermApprovalAuthorization(
			BCcDataId aCustomerPaymentTermApprovalAuthorizationId,
			LockMode aLockMode) {
		BCcCustomerPaymentTermApprovalAuthorizationEO customerPaymentTermApprovalAuthorizationEO = resolveData(
				BCcCustomerPaymentTermApprovalAuthorizationEO.class,
				aCustomerPaymentTermApprovalAuthorizationId,
				aLockMode);
		return customerPaymentTermApprovalAuthorizationEO;
	}

	@Override
	public BCcCustomerPaymentTermApprovalAuthorizationEO insertCustomerPaymentTermApprovalAuthorization(
			BCcCustomerPaymentTermApprovalAuthorizationEO aCustomerPaymentTermApprovalAuthorizationEO) {

		BCcCustomerPaymentTermApprovalAuthorizationEO customerPaymentTermApprovalAuthorizationEO = insertData(
				aCustomerPaymentTermApprovalAuthorizationEO,
				true);
		customerPaymentTermApprovalAuthorizationEO.getCustomerPaymentTermApprovalAuthorizationRankingGroup().getCustomerPaymentTermApprovalAuthorizationCollection().add(
				customerPaymentTermApprovalAuthorizationEO);
		return customerPaymentTermApprovalAuthorizationEO;
	}

	@Override
	public List<BCiCustomerPaymentTermApprovalFlatItemOTO> getCustomerPaymentTermApprovalFlatItemList(
			BCiMarketCondition aMarketCondition, BCcDataId aCustomerPaymentTermApprovalId,
			List<BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition> aFieldDefinitionList,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerPaymentTermApprovalItemForGridQueryBuilder queryBuilder = createCustomerPaymentTermApprovalItemForGridQueryBuilder(
				aMarketCondition,
				aCustomerPaymentTermApprovalId,
				aFieldDefinitionList);

		HibernateQuery<BCiCustomerPaymentTermApprovalFlatItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);
		List<BCiCustomerPaymentTermApprovalFlatItemOTO> list = findAll(query, aDataFilter);

		resolveCustomerPaymentApprovalFlatItemList(list, aFieldDefinitionList);

		return list;

	}

	private void resolveCustomerPaymentApprovalFlatItemList(
			List<BCiCustomerPaymentTermApprovalFlatItemOTO> aFlatItemList,
			List<BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition> aFieldDefinitionList) {

		if (aFlatItemList.isEmpty()) {
			return;
		}

		Map<BCcDataId, Map<BCcDataId, BCiCustomerPaymentTermApprovalAuthorizationFlatItemOTO>> map = new HashMap<>();
		if (aFieldDefinitionList != null && !aFieldDefinitionList.isEmpty()) {

			List<BCcDataId> customerPaymentTermApprovalItemIdList = aFlatItemList.stream().map(BCiCustomerPaymentTermApprovalFlatItemOTO::getCustomerPaymentTermApprovalItemId).collect(
					Collectors.toList());
			List<BCcDataId> paymentTermApprovalAuthorizationGroupIdList = aFieldDefinitionList.stream().map(
					BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition::getPaymentTermApprovalAuthorizationGroupId).collect(
					Collectors.toList());

			BCcgCustomerPaymentTermApprovalAuthorizationEOMetadata metadata = BCcgCustomerPaymentTermApprovalAuthorizationEOMetadata.customerPaymentTermApprovalAuthorization;
			HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

			query.where(metadata.paymentTermApprovalAuthorizationGroup.paymentTermApprovalAuthorizationGroupId.in(
					paymentTermApprovalAuthorizationGroupIdList));
			query.where(metadata.customerPaymentTermApprovalAuthorizationRankingGroup.customerPaymentTermApprovalItem.customerPaymentTermApprovalItemId.in(
					customerPaymentTermApprovalItemIdList));

			BCcgUserEOMetadata userMetadata = BCcgUserEOMetadata.user;
			query.leftJoin(metadata.changedBy, userMetadata);

			Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

			fieldProjectionMap.put(
					BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ID,
					metadata.customerPaymentTermApprovalAuthorizationId);
			fieldProjectionMap.put(
					BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ID,
					metadata.customerPaymentTermApprovalAuthorizationRankingGroup.customerPaymentTermApprovalItem.customerPaymentTermApprovalItemId);
			fieldProjectionMap.put(
					BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ID,
					metadata.paymentTermApprovalAuthorizationGroup.paymentTermApprovalAuthorizationGroupId);
			fieldProjectionMap.put(
					BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.STATE,
					metadata.authorizationState);
			fieldProjectionMap.put(
					BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.COMMENT,
					metadata.comment);
			fieldProjectionMap.put(
					BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.CHANGED_AT,
					metadata.changedAt);
			fieldProjectionMap.put(
					BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.CHANGED_BY_USER_NAME,
					BCsCommonDaoUtils.resolveDisplayName(userMetadata));

			List<BCiCustomerPaymentTermApprovalAuthorizationFlatItemOTO> list = findAll(
					query.select(new BCcBeanTransformer<>(
							BCcgdCustomerPaymentTermApprovalAuthorizationFlatItemOTO.class,
							fieldProjectionMap)));

			for (BCiCustomerPaymentTermApprovalAuthorizationFlatItemOTO item : list) {
				Map<BCcDataId, BCiCustomerPaymentTermApprovalAuthorizationFlatItemOTO> authorizationFlatItemMap = map.computeIfAbsent(
						item.getCustomerPaymentTermApprovalItemId(),
						e -> new HashMap<>());
				authorizationFlatItemMap.putIfAbsent(item.getPaymentTermApprovalAuthorizationGroupId(), item);
			}
		}

		aFlatItemList.stream().map(e -> (BCigdCustomerPaymentTermApprovalFlatItemOTO) e)
				.forEach(e -> e.setAuthorizationMap(map.get(e.getCustomerPaymentTermApprovalItemId())));

	}

	@Override
	public Long getCustomerPaymentTermApprovalFlatItemCount(
			BCiMarketCondition aMarketCondition, BCcDataId aCustomerPaymentTermApprovalId,
			List<BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition> aFieldDefinitionList,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerPaymentTermApprovalItemForGridQueryBuilder queryBuilder = createCustomerPaymentTermApprovalItemForGridQueryBuilder(
				aMarketCondition,
				aCustomerPaymentTermApprovalId,
				aFieldDefinitionList);

		HibernateQuery<BCiCustomerPaymentTermApprovalFlatItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);
		Long count = this.getCount(query);

		return count;

	}

	private BCcCustomerPaymentTermApprovalItemForGridQueryBuilder createCustomerPaymentTermApprovalItemForGridQueryBuilder(
			BCiMarketCondition aMarketCondition, BCcDataId aCustomerPaymentTermApprovalId,
			List<BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition> aFieldDefinitionList) {
		return new BCcCustomerPaymentTermApprovalItemForGridQueryBuilder(
				aMarketCondition,
				aCustomerPaymentTermApprovalId,
				aFieldDefinitionList);
	}

	/* Customer protocol statistics */

	@Override
	public BCcCustomerProtocolStatisticsEO insertCustomerProtocolStatistics(BCcCustomerProtocolStatisticsEO aCustomerProtocolStatisticsEO) {
		BCcCustomerProtocolStatisticsEO customerProtocolStatisticsEO = insertData(aCustomerProtocolStatisticsEO, true);
		customerProtocolStatisticsEO.getCustomer().getCustomerProtocolStatisticsCollection().add(customerProtocolStatisticsEO);
		return customerProtocolStatisticsEO;
	}

	@Override
	public void deleteCustomerProtocolStatistics(BCcCustomerProtocolStatisticsEO aCustomerProtocolStatisticsEO) {
		BCcCustomerEO customerEO = aCustomerProtocolStatisticsEO.getCustomer();
		customerEO.getCustomerProtocolStatisticsCollection().remove(aCustomerProtocolStatisticsEO);

		deleteData(aCustomerProtocolStatisticsEO);
	}

	/* External customer */

	@Override
	public BCcExternalCustomerEO getExternalCustomer(BCcDataId aExternalCustomerId, LockMode aLockMode) {
		BCcExternalCustomerEO data = resolveData(BCcExternalCustomerEO.class, aExternalCustomerId, aLockMode);
		return data;
	}

	@Override
	public BCcExternalCustomerEO findExternalCustomer(
			BCcDataId aExternalSystemId,
			BCcDataId aMarketId,
			BCcDataId aMarketMandantId,
			String aExternalCustomerIdent) {

		BCcgExternalCustomerEOMetadata metadata = BCcgExternalCustomerEOMetadata.externalCustomer;
		HibernateQuery<BCcExternalCustomerEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalSystem.externalSystemId.eq(aExternalSystemId));
		query.where(metadata.externalDataIdent.eq(aExternalCustomerIdent));

		if (aMarketId != null) {
			query.where(metadata.customer.market.marketId.eq(aMarketId));
		}

		if (aMarketMandantId == null) {
			query.where(metadata.marketMandant.marketMandantId.isNull());
		}
		else {
			query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		BCcExternalCustomerEO externalCustomerEO = findUniqueByQuery(query, false);
		return externalCustomerEO;
	}

	@Override
	public BCcExternalCustomerEO findExternalCustomer(BCcDataId aCustomerId, BCcDataId aMarketMandantId, String aExternalSystemCode) {

		BCcgExternalCustomerEOMetadata metadata = BCcgExternalCustomerEOMetadata.externalCustomer;
		HibernateQuery<BCcExternalCustomerEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.customer.customerId.eq(aCustomerId));
		if (aMarketMandantId == null) {
			query.where(metadata.marketMandant.marketMandantId.isNull());
		}
		else {
			query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}
		query.where(metadata.externalSystem.externalSystemCode.eq(aExternalSystemCode));

		BCcExternalCustomerEO result = findUniqueByQuery(query, false);
		return result;
	}

	@Override
	public BCcExternalCustomerEO insertExternalCustomer(BCcExternalCustomerEO aExternalCustomerEO) {

		BCcExternalCustomerEO externalCustomerEO = insertData(aExternalCustomerEO, true);
		BCcCustomerEO customerEO = externalCustomerEO.getCustomer();
		customerEO.getExternalCustomerCollection().add(externalCustomerEO);

		return externalCustomerEO;
	}

	@Override
	public void deleteExternalCustomer(BCcExternalCustomerEO aExternalCustomerEO) {

		BCcCustomerEO customerEO = aExternalCustomerEO.getCustomer();
		Collection<BCcExternalCustomerEO> customerExternalCollection = customerEO.getExternalCustomerCollection();
		customerExternalCollection.remove(aExternalCustomerEO);

		deleteData(aExternalCustomerEO);
	}

	@Override
	public List<BCcDataId> getExternalCustomerIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId) {

		BCcgExternalCustomerEOMetadata metadata = BCcgExternalCustomerEOMetadata.externalCustomer;
		HibernateQuery<BCcExternalCustomerEO> query = createExternalCustomerListQuery(
				metadata,
				null,
				aMarketMandantId,
				aExternalSystemCode,
				aIsExportRequired,
				aLastExternalSystemLogId);

		List<BCcDataId> result = findAll(query.select(metadata.externalCustomerId));
		return result;
	}

	@Override
	public List<BCcExternalCustomerEO> getExternalCustomerList(
			BCcDataId aMarketId,
			String aExternalSystemCode,
			Boolean aIsExportRequired) {

		HibernateQuery<BCcExternalCustomerEO> query = createExternalCustomerListQuery(
				BCcgExternalCustomerEOMetadata.externalCustomer,
				aMarketId,
				null,
				aExternalSystemCode,
				aIsExportRequired,
				null);

		List<BCcExternalCustomerEO> result = findAll(query);
		return result;
	}

	private HibernateQuery<BCcExternalCustomerEO> createExternalCustomerListQuery(
			BCcgExternalCustomerEOMetadata aMetadata,
			BCcDataId aMarketId,
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId) {
		HibernateQuery<BCcExternalCustomerEO> query = createDetachedQueryFrom(aMetadata);

		if (aMarketId != null) {
			query.where(aMetadata.customer.market.marketId.eq(aMarketId));
		}
		if (aMarketMandantId != null) {
			query.where(aMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}
		if (aExternalSystemCode != null) {
			query.where(aMetadata.externalSystem.externalSystemCode.eq(aExternalSystemCode));
		}
		if (aIsExportRequired != null) {
			query.where(aMetadata.isExportRequired.eq(aIsExportRequired));
		}
		if (aLastExternalSystemLogId != null) {
			query.where(aMetadata.lastExternalExportLog.externalSystemLog.externalSystemLogId.eq(aLastExternalSystemLogId));
		}

		return query;
	}

	@Override
	public List<BCcExternalCustomerEO> getExternalCustomerList(
			BCcDataId aMarketMandantId,
			BCcDataId aExternalSystemId,
			BCcDataId aCustomerId,
			Boolean aIsExportRequired) {

		BCcgExternalCustomerEOMetadata metadata = BCcgExternalCustomerEOMetadata.externalCustomer;
		HibernateQuery<BCcExternalCustomerEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}
		if (aExternalSystemId != null) {
			query.where(metadata.externalSystem.externalSystemId.eq(aExternalSystemId));
		}
		if (aIsExportRequired != null) {
			query.where(metadata.isExportRequired.eq(aIsExportRequired));
		}
		if (aCustomerId != null) {
			query.where(metadata.customer.customerId.eq(aCustomerId));
		}
		List<BCcExternalCustomerEO> result = findAll(query);
		return result;
	}

	@Override
	public BCcExternalCustomerLogEO insertExternalCustomerLog(BCcExternalCustomerLogEO aExternalCustomerLogEO) {
		BCcExternalCustomerLogEO externalCustomerLogEO = insertData(aExternalCustomerLogEO, true);
		externalCustomerLogEO.getExternalCustomer().getExternalLogCollection().add(externalCustomerLogEO);

		return externalCustomerLogEO;
	}

	@Override
	public void deleteExternalCustomerLog(BCcExternalCustomerLogEO aExternalCustomerLogEO) {
		BCsCommonDaoUtils.releaseExternalSystemExportLog(aExternalCustomerLogEO.getExternalCustomer(), aExternalCustomerLogEO);
		deleteData(aExternalCustomerLogEO);
	}

	/* External customer person */
	@Override
	public BCcExternalCustomerPersonEO getExternalCustomerPerson(BCcDataId aExternalCustomerPersonId, LockMode aLockMode) {
		BCcExternalCustomerPersonEO data = resolveData(BCcExternalCustomerPersonEO.class, aExternalCustomerPersonId, aLockMode);
		return data;
	}

	@Override
	public BCcExternalCustomerPersonEO findExternalCustomerPerson(BCcDataId aExternalSystemId, String aExternalCustomerPersonIdent) {

		BCcgExternalCustomerPersonEOMetadata metadata = BCcgExternalCustomerPersonEOMetadata.externalCustomerPerson;
		HibernateQuery<BCcExternalCustomerPersonEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalDataIdent.eq(aExternalCustomerPersonIdent));

		BCcExternalCustomerPersonEO externalCustomerPersonEO = findUniqueByQuery(query, false);
		return externalCustomerPersonEO;
	}

	@Override
	public BCcExternalCustomerPersonEO insertExternalCustomerPerson(BCcExternalCustomerPersonEO aExternalCustomerPersonEO) {

		BCcExternalCustomerPersonEO externalCustomerPersonEO = insertData(aExternalCustomerPersonEO, true);
		BCcCustomerPersonEO customerPersonEO = externalCustomerPersonEO.getCustomerPerson();
		customerPersonEO.getExternalCustomerPersonCollection().add(externalCustomerPersonEO);

		return externalCustomerPersonEO;
	}

}
