package com.bcpraha.prj.psafs.dal.dao.bonus;

import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusExclusionConditionType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusRecipientType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusSalesEvaluationType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnReferenceDateType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.sales.BCnSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.bonus.BCiBonusItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.bonus.BCiBonusPaymentExportSelectionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.bonus.BCiBonusPaymentItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusCarUtilizationExclusionEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExcludedCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExcludedCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExclusionEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusLevelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusNumberSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusPaymentEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusPaymentTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusSaleEvaluationEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusCarModelLogEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusExcludedCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusExcludedCustomerLogEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusLogEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusPaymentEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusPaymentLogEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusProtocolLogEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgBonusCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgBonusCustomerEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgBonusEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgBonusExcludedCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgBonusExcludedCustomerEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgBonusExclusionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgBonusNumberSequenceEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgBonusPaymentEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgBonusPaymentTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgBonusSaleEvaluationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgExternalBonusCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgExternalBonusEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgExternalBonusExcludedCustomerEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgExternalBonusPaymentEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgExternalBonusProtocolEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolLeaserEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMarketMandantEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcBonusDAO}
 * </p>
 * <p>
 * Description: Bonus DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/2/2021 9:44 AM
 */
@Repository
public class BCcBonusDAO extends BCcCommonDAO implements BCiBonusDAO {

	/* Bonus */

	@Override
	public BCcBonusEO getBonus(BCcDataId aBonusId, LockMode aLockMode) {
		BCcBonusEO bonusEO = resolveData(BCcBonusEO.class, aBonusId, aLockMode);
		return bonusEO;
	}

	@Override
	public BCcBonusEO insertBonus(BCcBonusEO aBonusEO) {

		BCcBonusEO bonusEO = insertData(aBonusEO, true);

		return bonusEO;
	}

	@Override
	public void deleteBonus(BCcBonusEO aBonusEO) {
		deleteData(aBonusEO);
	}

	@Override
	public List<BCcDataId> getBonusIdList(
			BCnBonusState[] aBonusStates,
			BCcDataId aProtocolId,
			Boolean aIncludeTripartiteProtocolBonuses,
			Boolean aApplyReferenceDateCondition,
			Date aOrderDate,
			Date aDeliveryDate,
			Date aRegistrationDate,
			Collection<BCcDataId> aSaleIdCollection,
			BCcDataId aMinimalBonusId,
			Integer aRecordCount) {
		BCcgBonusEOMetadata metadata = BCcgBonusEOMetadata.bonus;
		HibernateQuery<BCcDataId> query = createDetachedQueryFrom(metadata);

		appendBonusConditions(
				query,
				metadata,
				null,
				aProtocolId,
				aIncludeTripartiteProtocolBonuses,
				null,
				null,
				aApplyReferenceDateCondition,
				aOrderDate,
				aDeliveryDate,
				aRegistrationDate,
				aBonusStates,
				null);

		if (aSaleIdCollection != null) {
			BCcgBonusSaleEvaluationEOMetadata bonusSaleEvaluationMetadata = BCcgBonusSaleEvaluationEOMetadata.bonusSaleEvaluation;
			HibernateQuery<Object> subQuery = createDetachedQueryFrom(bonusSaleEvaluationMetadata);

			subQuery.where(bonusSaleEvaluationMetadata.bonus.eq(metadata));
			subQuery.where(bonusSaleEvaluationMetadata.sale.saleId.in(aSaleIdCollection, false));

			query.where(subQuery.select(bonusSaleEvaluationMetadata.bonusSaleEvaluationId).exists());
		}

		if (aMinimalBonusId != null) {
			query.where(metadata.bonusId.gt(aMinimalBonusId));
		}

		query.select(metadata.bonusId);
		query.orderBy(metadata.bonusId.asc());

		List<BCcDataId> recordList = findAll(query, null, aRecordCount);
		return recordList;
	}

	@Override
	public List<BCcBonusEO> getBonusList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketMandantId,
			Collection<BCcDataId> aCustomerRecipientIdCollection,
			BCcDataId aProtocolId,
			Boolean aIncludeTripartiteProtocolBonuses,
			BCcDateRange aValidSinceDateRange,
			BCcDateRange aValidUntilDateRange,
			BCnBonusState[] aBonusStates,
			Collection<BCnBonusRecipientType> aBonusRecipientTypeCollection,
			BCnBonusType aBonusType,
			BCnReferenceDateType aReferenceDateType) {

		BCcgBonusEOMetadata metadata = BCcgBonusEOMetadata.bonus;
		HibernateQuery<BCcBonusEO> query = createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketMandantCondition(query, aMarketMandantCondition, metadata.marketMandant, null);

		appendBonusConditions(
				query,
				metadata,
				aCustomerRecipientIdCollection,
				aProtocolId,
				aIncludeTripartiteProtocolBonuses,
				aValidSinceDateRange,
				aValidUntilDateRange,
				null,
				null,
				null,
				null,
				aBonusStates,
				aBonusRecipientTypeCollection);

		if (aMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}
		if (aBonusType != null) {
			query.where(metadata.bonusType.eq(aBonusType));
		}
		if (aReferenceDateType != null) {
			query.where(metadata.referenceDateType.eq(aReferenceDateType));
		}

		List<BCcBonusEO> bonusList = findAll(query);
		return bonusList;
	}

	private void appendBonusConditions(
			HibernateQuery<?> aQuery,
			BCcgBonusEOMetadata aMetadata,
			Collection<BCcDataId> aCustomerRecipientIdCollection,
			BCcDataId aProtocolId,
			Boolean aIncludeTripartiteProtocolBonuses,
			BCcDateRange aValidSinceDateRange,
			BCcDateRange aValidUntilDateRange,
			Boolean aApplyReferenceDateCondition,
			Date aOrderDate,
			Date aDeliveryDate,
			Date aRegistrationDate,
			BCnBonusState[] aBonusStates,
			Collection<BCnBonusRecipientType> aBonusRecipientTypeCollection) {

		if (aCustomerRecipientIdCollection != null) {
			BCcgBonusCustomerEOMetadata bonusCustomerMetadata = BCcgBonusCustomerEOMetadata.bonusCustomer;
			HibernateQuery<Object> subQuery = createDetachedQueryFrom(bonusCustomerMetadata);

			subQuery.where(bonusCustomerMetadata.bonus.eq(aMetadata));
			subQuery.where(bonusCustomerMetadata.isBonusRecipient.eq(true));
			subQuery.where(bonusCustomerMetadata.customer.customerId.in(aCustomerRecipientIdCollection));

			aQuery.where(subQuery.exists());
		}

		if (aProtocolId != null) {
			/* HPTASK simon.kohout 15.03.2022 15:29 what sql is generated? */
			if (Boolean.TRUE.equals(aIncludeTripartiteProtocolBonuses)) {
				BCcgProtocolLeaserEOMetadata protocolLeaserMetadata = BCcgProtocolLeaserEOMetadata.protocolLeaser;
				HibernateQuery<BCcDataId> subQuery = createDetachedQueryFrom(protocolLeaserMetadata);

				subQuery.where(protocolLeaserMetadata.protocol.protocolId.eq(aProtocolId));
				subQuery.where(protocolLeaserMetadata.customerLeaser.leaserCustomer.eq(aMetadata.bonusCustomerCollection.any().customer));

				aQuery.where(aMetadata.bonusProtocolCollection.any().protocol.protocolId.eq(aProtocolId).or(aMetadata.tripartiteSalesInclusionType.isNotNull().and(
						subQuery.select(protocolLeaserMetadata.protocolLeaserId).exists())));
			}
			else {
				aQuery.where(aMetadata.bonusProtocolCollection.any().protocol.protocolId.eq(aProtocolId));
			}
		}
		else if (aIncludeTripartiteProtocolBonuses != null) {
			throw new IllegalArgumentException("Protocol id must be specified!");
		}

		if (aValidSinceDateRange != null) {
			aQuery.where(aMetadata.validSince.between(aValidSinceDateRange));
		}

		if (aValidUntilDateRange != null) {
			aQuery.where(aMetadata.validUntil.between(aValidUntilDateRange));
		}

		if (Boolean.TRUE.equals(aApplyReferenceDateCondition)) {

			if (aOrderDate != null || aDeliveryDate != null || aRegistrationDate != null) {
				BooleanBuilder booleanBuilder = new BooleanBuilder();
				if (aOrderDate != null) {
					booleanBuilder.or(aMetadata.referenceDateType.eq(BCnReferenceDateType.ORDER)
							.and(aMetadata.validSince.loe(aOrderDate).and(aMetadata.validUntil.goe(aOrderDate))));
				}
				if (aDeliveryDate != null) {
					booleanBuilder.or(aMetadata.referenceDateType.eq(BCnReferenceDateType.DELIVERY)
							.and(aMetadata.validSince.loe(aDeliveryDate).and(aMetadata.validUntil.goe(aDeliveryDate))));
				}
				if (aRegistrationDate != null) {
					booleanBuilder.or(aMetadata.referenceDateType.eq(BCnReferenceDateType.REGISTRATION)
							.and(aMetadata.validSince.loe(aRegistrationDate).and(aMetadata.validUntil.goe(aRegistrationDate))));
				}
				aQuery.where(booleanBuilder);
			}
			else {
				aQuery.where(Expressions.booleanTemplate("1=0"));
			}
		}
		else {
			if (aOrderDate != null) {
				aQuery.where(aMetadata.validSince.loe(aOrderDate).and(aMetadata.validUntil.goe(aOrderDate)));
			}
			if (aDeliveryDate != null) {
				aQuery.where(aMetadata.validSince.loe(aDeliveryDate).and(aMetadata.validUntil.goe(aDeliveryDate)));
			}
			if (aRegistrationDate != null) {
				aQuery.where(aMetadata.validSince.loe(aRegistrationDate).and(aMetadata.validUntil.goe(aRegistrationDate)));
			}
		}

		if (aBonusStates != null && aBonusStates.length > 0) {
			aQuery.where(aMetadata.bonusState.in(aBonusStates));
		}

		if (aBonusRecipientTypeCollection != null) {
			aQuery.where(BCsQueryPredicateUtils.createInPredicate(aMetadata.bonusRecipientType, aBonusRecipientTypeCollection, false));
		}
	}

	@Override
	public List<BCiBonusItemOTO> getBonusItemList(
			BCcDataId aCustomerId,
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter) {

		BCcBonusForGridQueryBuilder queryBuilder = createBonusForGridQueryBuilder(aCustomerId, aMarketMandantCondition);
		HibernateQuery<BCiBonusItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiBonusItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getBonusItemCount(BCcDataId aCustomerId, BCiMarketMandantCondition aMarketMandantCondition, BCiDataFilterITO<?> aDataFilter) {
		BCcBonusForGridQueryBuilder queryBuilder = createBonusForGridQueryBuilder(aCustomerId, aMarketMandantCondition);
		HibernateQuery<BCiBonusItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);
		return count;
	}

	private BCcBonusForGridQueryBuilder createBonusForGridQueryBuilder(
			BCcDataId aCustomerId,
			BCiMarketMandantCondition aMarketMandantCondition) {
		return new BCcBonusForGridQueryBuilder(aCustomerId, aMarketMandantCondition);
	}

	@Override
	public BCcBonusNumberSequenceEO findOrCreateBonusNumberSequence(
			BCcDataId aMarketMandantId,
			Integer aYear) {

		BCcBonusNumberSequenceEO resultEO = findOrCreateNumberSequence(
				BCcgBonusNumberSequenceEOMetadata.bonusNumberSequence,
				(HibernateQuery<BCcBonusNumberSequenceEO> aQuery, BCcgBonusNumberSequenceEOMetadata aMetadata) -> {
					aQuery.where(aMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
					aQuery.where(aMetadata.year.eq(aYear));
				},
				() -> {
					Integer initialNumber = 1;
					BCcMarketMandantEO marketMandantEO = resolveData(BCcMarketMandantEO.class, aMarketMandantId, LockMode.NONE);

					BCcBonusNumberSequenceEO bonusNumberSequenceEO = new BCcBonusNumberSequenceEO();
					bonusNumberSequenceEO.setMarketMandant(marketMandantEO);
					bonusNumberSequenceEO.setYear(aYear);
					bonusNumberSequenceEO.setNextBonusNumber(initialNumber);
					bonusNumberSequenceEO.setNextBonusCustomerNumber(initialNumber);
					bonusNumberSequenceEO.setNextBonusCarModelNumber(initialNumber);
					bonusNumberSequenceEO = insertData(bonusNumberSequenceEO, true);

					return bonusNumberSequenceEO;
				});

		return resultEO;
	}



	/* Bonus customer */

	@Override
	public BCcBonusCustomerEO insertBonusCustomer(BCcBonusCustomerEO aBonusCustomerEO) {
		BCcBonusCustomerEO result = insertData(aBonusCustomerEO, true);
		result.getBonus().getBonusCustomerCollection().add(result);

		return result;
	}

	@Override
	public void deleteBonusCustomer(BCcBonusCustomerEO aBonusCustomerEO) {
		aBonusCustomerEO.getBonus().getBonusCustomerCollection().remove(aBonusCustomerEO);
		deleteData(aBonusCustomerEO);
	}


	/* Bonus protocol */

	@Override
	public BCcBonusProtocolEO insertBonusProtocol(BCcBonusProtocolEO aBonusProtocolEO) {
		BCcBonusProtocolEO result = insertData(aBonusProtocolEO, true);
		result.getBonus().getBonusProtocolCollection().add(result);

		return result;
	}

	@Override
	public void deleteBonusProtocol(BCcBonusProtocolEO aBonusProtocolEO) {
		aBonusProtocolEO.getBonus().getBonusProtocolCollection().remove(aBonusProtocolEO);
		deleteData(aBonusProtocolEO);
	}

	/* Bonus level */

	@Override
	public BCcBonusLevelEO insertBonusLevel(BCcBonusLevelEO aBonusLevelEO) {

		BCcBonusLevelEO bonusLevelEO = insertData(aBonusLevelEO, true);
		aBonusLevelEO.getBonus().getBonusLevelCollection().add(bonusLevelEO);

		return bonusLevelEO;
	}

	@Override
	public void deleteBonusLevel(BCcBonusLevelEO aBonusLevelEO) {
		aBonusLevelEO.getBonus().getBonusLevelCollection().remove(aBonusLevelEO);

		deleteData(aBonusLevelEO);
	}

	/* Bonus car model */

	@Override
	public BCcBonusCarModelEO getBonusCarModel(BCcDataId aBonusCarModelId, LockMode aLockMode) {
		BCcBonusCarModelEO bonusCarModelEO = resolveData(BCcBonusCarModelEO.class, aBonusCarModelId, aLockMode);
		return bonusCarModelEO;
	}

	@Override
	public BCcBonusCarModelEO insertBonusCarModel(BCcBonusCarModelEO aBonusCarModelEO) {

		BCcBonusCarModelEO bonusCarModelEO = insertData(aBonusCarModelEO, true);
		aBonusCarModelEO.getBonus().getBonusCarModelCollection().add(bonusCarModelEO);

		return bonusCarModelEO;
	}

	@Override
	public void deleteBonusCarModel(BCcBonusCarModelEO aBonusCarModelEO) {
		aBonusCarModelEO.getBonus().getBonusCarModelCollection().remove(aBonusCarModelEO);
		deleteData(aBonusCarModelEO);
	}




	/* Bonus exclusion */

	@Override
	public BCcBonusExclusionEO insertBonusExclusion(BCcBonusExclusionEO aBonusExclusionEO) {
		BCcBonusExclusionEO result = insertData(aBonusExclusionEO, true);
		result.getBonus().getBonusExclusionCollection().add(result);

		return result;
	}

	@Override
	public void deleteBonusExclusion(BCcBonusExclusionEO aBonusExclusionEO) {
		aBonusExclusionEO.getBonus().getBonusExclusionCollection().remove(aBonusExclusionEO);
		deleteData(aBonusExclusionEO);
	}

	@Override
	public BCcBonusCarUtilizationExclusionEO getBonusCarUtilizationExclusion(
			BCcDataId aBonusExclusionId, LockMode aLockMode) {

		BCcBonusCarUtilizationExclusionEO bonusCarUtilizationExclusionEO = resolveData(
				BCcBonusCarUtilizationExclusionEO.class,
				aBonusExclusionId,
				aLockMode);
		return bonusCarUtilizationExclusionEO;
	}

	@Override
	public BCcBonusCarUtilizationExclusionEO insertBonusCarUtilizationExclusion(BCcBonusCarUtilizationExclusionEO aBonusCarUtilizationExclusionEO) {
		BCcBonusCarUtilizationExclusionEO result = insertData(aBonusCarUtilizationExclusionEO, true);
		result.getBonus().getBonusExclusionCollection().add(result);

		return result;
	}

	@Override
	public void deleteBonusCarUtilizationExclusion(BCcBonusCarUtilizationExclusionEO aBonusCarUtilizationExclusionEO) {
		aBonusCarUtilizationExclusionEO.getBonus().getBonusExclusionCollection().remove(aBonusCarUtilizationExclusionEO);
		deleteData(aBonusCarUtilizationExclusionEO);
	}

	/* Bonus excluded customer */

	@Override
	public BCcBonusExcludedCustomerEO findBonusExcludedCustomer(
			BCcDataId aBonusId,
			BCcDataId aCustomerId,
			BCnBonusExclusionConditionType aBonusExclusionConditionType) {

		BCcgBonusExcludedCustomerEOMetadata metadata = BCcgBonusExcludedCustomerEOMetadata.bonusExcludedCustomer;
		HibernateQuery<BCcBonusExcludedCustomerEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.bonusExclusion.bonus.bonusId.eq(aBonusId));
		query.where(metadata.customer.customerId.eq(aCustomerId));
		query.where(metadata.bonusExclusion.bonusExclusionConditionType.eq(aBonusExclusionConditionType));

		BCcBonusExcludedCustomerEO bonusExcludedCustomerEO = findUniqueByQuery(query, false);
		return bonusExcludedCustomerEO;
	}

	@Override
	public BCcBonusExcludedCustomerEO getBonusExcludedCustomer(BCcDataId aBonusExcludedCustomerId, LockMode aLockMode) {
		BCcBonusExcludedCustomerEO bonusExcludedCustomerEO = resolveData(
				BCcBonusExcludedCustomerEO.class,
				aBonusExcludedCustomerId,
				aLockMode);
		return bonusExcludedCustomerEO;
	}

	@Override
	public BCcBonusExcludedCustomerEO insertBonusExcludedCustomer(BCcBonusExcludedCustomerEO aBonusExcludedCustomerEO) {
		BCcBonusExcludedCustomerEO result = insertData(aBonusExcludedCustomerEO, true);
		result.getBonusExclusion().getBonusExcludedCustomerCollection().add(result);

		return result;
	}

	@Override
	public void deleteBonusExcludedCustomer(BCcBonusExcludedCustomerEO aBonusExcludedCustomerEO) {
		aBonusExcludedCustomerEO.getBonusExclusion().getBonusExcludedCustomerCollection().remove(aBonusExcludedCustomerEO);
		deleteData(aBonusExcludedCustomerEO);
	}

	/* Bonus excluded car model */

	@Override
	public BCcBonusExcludedCarModelEO findBonusExcludedCarModel(
			BCcDataId aBonusId,
			BCcDataId aCarModelId,
			BCnBonusExclusionConditionType aBonusExclusionConditionType) {

		BCcgBonusExcludedCarModelEOMetadata metadata = BCcgBonusExcludedCarModelEOMetadata.bonusExcludedCarModel;
		HibernateQuery<BCcBonusExcludedCarModelEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.bonusExclusion.bonus.bonusId.eq(aBonusId));
		query.where(metadata.carModel.carModelId.eq(aCarModelId));
		query.where(metadata.bonusExclusion.bonusExclusionConditionType.eq(aBonusExclusionConditionType));

		BCcBonusExcludedCarModelEO bonusExcludedCarModelEO = findUniqueByQuery(query, false);
		return bonusExcludedCarModelEO;
	}

	@Override
	public BCcBonusExcludedCarModelEO getBonusExcludedCarModel(BCcDataId aBonusExcludedCarModelId, LockMode aLockMode) {
		BCcBonusExcludedCarModelEO bonusExcludedCarModelEO = resolveData(
				BCcBonusExcludedCarModelEO.class,
				aBonusExcludedCarModelId,
				aLockMode);
		return bonusExcludedCarModelEO;
	}

	@Override
	public BCcBonusExcludedCarModelEO insertBonusExcludedCarModel(BCcBonusExcludedCarModelEO aBonusExcludedCarModelEO) {
		BCcBonusExcludedCarModelEO result = insertData(aBonusExcludedCarModelEO, true);
		result.getBonusExclusion().getBonusExcludedCarModelCollection().add(result);

		return result;
	}

	@Override
	public void deleteBonusExcludedCarModel(BCcBonusExcludedCarModelEO aBonusExcludedCarModelEO) {
		aBonusExcludedCarModelEO.getBonusExclusion().getBonusExcludedCarModelCollection().remove(aBonusExcludedCarModelEO);
		deleteData(aBonusExcludedCarModelEO);
	}

	/* External bonus */

	@Override
	public BCcExternalBonusEO getExternalBonus(BCcDataId aExternalBonusId, LockMode aLockMode) {
		BCcExternalBonusEO externalBonusEO = resolveData(BCcExternalBonusEO.class, aExternalBonusId, aLockMode);
		return externalBonusEO;
	}

	@Override
	public BCcExternalBonusEO insertExternalBonus(BCcExternalBonusEO aExternalBonusEO) {
		BCcExternalBonusEO externalBonusEO = insertData(aExternalBonusEO, true);
		externalBonusEO.getBonus().getExternalBonusCollection().add(externalBonusEO);
		return externalBonusEO;
	}

	@Override
	public List<BCcDataId> getExternalBonusIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId) {

		BCcgExternalBonusEOMetadata metadata = BCcgExternalBonusEOMetadata.externalBonus;
		HibernateQuery<BCcExternalBonusEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.bonus.marketMandant.marketMandantId.eq(aMarketMandantId));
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

		List<BCcDataId> result = findAll(query.select(metadata.externalBonusId));
		return result;
	}

	@Override
	public BCcExternalBonusLogEO insertExternalBonusLog(BCcExternalBonusLogEO aExternalBonusLogEO) {
		BCcExternalBonusLogEO externalBonusLogEO = insertData(aExternalBonusLogEO, true);
		externalBonusLogEO.getExternalBonus().getExternalLogCollection().add(externalBonusLogEO);

		return externalBonusLogEO;
	}

	@Override
	public void deleteExternalBonusLog(BCcExternalBonusLogEO aExternalBonusLogEO) {
		BCsCommonDaoUtils.releaseExternalSystemExportLog(aExternalBonusLogEO.getExternalBonus(), aExternalBonusLogEO);
		deleteData(aExternalBonusLogEO);
	}

	/* External bonus protocol */

	@Override
	public BCcExternalBonusProtocolEO getExternalBonusProtocol(BCcDataId aExternalBonusProtocolId, LockMode aLockMode) {
		BCcExternalBonusProtocolEO externalBonusProtocolEO = resolveData(BCcExternalBonusProtocolEO.class, aExternalBonusProtocolId, aLockMode);
		return externalBonusProtocolEO;
	}

	@Override
	public BCcExternalBonusProtocolEO insertExternalBonusProtocol(BCcExternalBonusProtocolEO aExternalBonusProtocolEO) {
		BCcExternalBonusProtocolEO externalBonusProtocolEO = insertData(aExternalBonusProtocolEO, true);
		externalBonusProtocolEO.getBonusProtocol().getExternalBonusProtocolCollection().add(externalBonusProtocolEO);
		return externalBonusProtocolEO;
	}

	@Override
	public List<BCcDataId> getExternalBonusProtocolIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId) {

		BCcgExternalBonusProtocolEOMetadata metadata = BCcgExternalBonusProtocolEOMetadata.externalBonusProtocol;
		HibernateQuery<BCcExternalBonusProtocolEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgBonusEOMetadata bonusMetadata = BCcgBonusEOMetadata.bonus;
			query.innerJoin(metadata.bonusProtocol.bonus, bonusMetadata);
			query.where(bonusMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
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

		List<BCcDataId> result = findAll(query.select(metadata.externalBonusProtocolId));
		return result;
	}

	@Override
	public BCcExternalBonusProtocolLogEO insertExternalBonusProtocolLog(BCcExternalBonusProtocolLogEO aExternalBonusProtocolLogEO) {
		BCcExternalBonusProtocolLogEO externalBonusProtocolLogEO = insertData(aExternalBonusProtocolLogEO, true);
		externalBonusProtocolLogEO.getExternalBonusProtocol().getExternalLogCollection().add(externalBonusProtocolLogEO);

		return externalBonusProtocolLogEO;
	}

	@Override
	public void deleteExternalBonusProtocolLog(BCcExternalBonusProtocolLogEO aExternalBonusProtocolLogEO) {
		BCsCommonDaoUtils.releaseExternalSystemExportLog(aExternalBonusProtocolLogEO.getExternalBonusProtocol(), aExternalBonusProtocolLogEO);
		deleteData(aExternalBonusProtocolLogEO);
	}

	/* External bonus excluded customer */

	@Override
	public BCcExternalBonusExcludedCustomerEO insertExternalBonusExcludedCustomer(BCcExternalBonusExcludedCustomerEO aExternalBonusExcludedCustomerEO) {
		BCcExternalBonusExcludedCustomerEO externalBonusExcludedCustomerEO = insertData(aExternalBonusExcludedCustomerEO, true);
		externalBonusExcludedCustomerEO.getBonusExcludedCustomer().getExternalBonusExcludedCustomerCollection().add(
				externalBonusExcludedCustomerEO);
		return externalBonusExcludedCustomerEO;
	}

	@Override
	public BCcExternalBonusExcludedCustomerEO getExternalBonusExcludedCustomer(
			BCcDataId aExternalBonusExcludedCustomerId,
			LockMode aLockMode) {
		BCcExternalBonusExcludedCustomerEO externalBonusExcludedCustomerEO = resolveData(
				BCcExternalBonusExcludedCustomerEO.class,
				aExternalBonusExcludedCustomerId,
				aLockMode);
		return externalBonusExcludedCustomerEO;
	}

	@Override
	public List<BCcDataId> getExternalBonusExcludedCustomerIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCnBonusExclusionConditionType aBonusExclusionConditionType,
			BCcDataId aLastExternalSystemLogId) {

		BCcgExternalBonusExcludedCustomerEOMetadata metadata = BCcgExternalBonusExcludedCustomerEOMetadata.externalBonusExcludedCustomer;
		HibernateQuery<BCcExternalBonusExcludedCustomerEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgBonusExclusionEOMetadata bonusExclusionMetadata = BCcgBonusExclusionEOMetadata.bonusExclusion;
			BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
			query.innerJoin(metadata.bonusExcludedCustomer.bonusExclusion, bonusExclusionMetadata);
			query.innerJoin(bonusExclusionMetadata.bonus.marketMandant, marketMandantMetadata);
			query.where(marketMandantMetadata.marketMandantId.eq(aMarketMandantId));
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
		if (aBonusExclusionConditionType != null) {
			query.where(metadata.bonusExcludedCustomer.bonusExclusion.bonusExclusionConditionType.eq(aBonusExclusionConditionType));
		}

		List<BCcDataId> result = findAll(query.select(metadata.externalBonusExcludedCustomerId));
		return result;
	}

	@Override
	public BCcExternalBonusExcludedCustomerLogEO insertExternalBonusExcludedCustomerLog(BCcExternalBonusExcludedCustomerLogEO aExternalBonusExcludedCustomerLogEO) {
		BCcExternalBonusExcludedCustomerLogEO externalBonusExcludedCustomerLogEO = insertData(aExternalBonusExcludedCustomerLogEO, true);
		externalBonusExcludedCustomerLogEO.getExternalBonusExcludedCustomer().getExternalLogCollection().add(externalBonusExcludedCustomerLogEO);

		return externalBonusExcludedCustomerLogEO;
	}

	@Override
	public void deleteExternalBonusExcludedCustomerLog(BCcExternalBonusExcludedCustomerLogEO aExternalBonusExcludedCustomerLogEO) {
		BCsCommonDaoUtils.releaseExternalSystemExportLog(
				aExternalBonusExcludedCustomerLogEO.getExternalBonusExcludedCustomer(),
				aExternalBonusExcludedCustomerLogEO);
		deleteData(aExternalBonusExcludedCustomerLogEO);
	}

	/* External bonus car model */

	@Override
	public BCcExternalBonusCarModelEO getExternalBonusCarModel(BCcDataId aExternalBonusCarModelId, LockMode aLockMode) {
		BCcExternalBonusCarModelEO externalBonusCarModelEO = resolveData(BCcExternalBonusCarModelEO.class, aExternalBonusCarModelId, aLockMode);
		return externalBonusCarModelEO;
	}

	@Override
	public BCcExternalBonusCarModelEO insertExternalBonusCarModel(BCcExternalBonusCarModelEO aExternalBonusCarModelEO) {
		BCcExternalBonusCarModelEO externalBonusCarModelEO = insertData(aExternalBonusCarModelEO, true);
		if (externalBonusCarModelEO.getBonusCarModel() != null) {
			externalBonusCarModelEO.getBonusCarModel().getExternalBonusCarModelCollection().add(externalBonusCarModelEO);
		}
		if (externalBonusCarModelEO.getExcludedBonusCarModel() != null) {
			externalBonusCarModelEO.getExcludedBonusCarModel().getExternalBonusCarModelCollection().add(externalBonusCarModelEO);
		}
		return externalBonusCarModelEO;
	}

	@Override
	public List<BCcDataId> getExternalBonusCarModelIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId) {

		BCcgExternalBonusCarModelEOMetadata metadata = BCcgExternalBonusCarModelEOMetadata.externalBonusCarModel;
		HibernateQuery<BCcExternalBonusCarModelEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgBonusCarModelEOMetadata bonusCarModelMetadata = BCcgBonusCarModelEOMetadata.bonusCarModel;
			BCcgBonusEOMetadata bonusMetadata = new BCcgBonusEOMetadata("cb");
			BCcgMarketMandantEOMetadata marketMandantMetadata = new BCcgMarketMandantEOMetadata("cm");

			query.leftJoin(metadata.bonusCarModel, bonusCarModelMetadata);
			query.leftJoin(bonusCarModelMetadata.bonus, bonusMetadata);
			query.leftJoin(bonusMetadata.marketMandant, marketMandantMetadata);

			BCcgBonusExcludedCarModelEOMetadata bonusExcludedCarModelMetadata = BCcgBonusExcludedCarModelEOMetadata.bonusExcludedCarModel;
			BCcgBonusExclusionEOMetadata bonusExclusionMetadata = BCcgBonusExclusionEOMetadata.bonusExclusion;
			BCcgBonusEOMetadata excludedBonusMetadata = new BCcgBonusEOMetadata("ecb");
			BCcgMarketMandantEOMetadata excludedMarketMandantMetadata = new BCcgMarketMandantEOMetadata("ecm");

			query.leftJoin(metadata.excludedBonusCarModel, bonusExcludedCarModelMetadata);
			query.leftJoin(bonusExcludedCarModelMetadata.bonusExclusion, bonusExclusionMetadata);
			query.leftJoin(bonusExclusionMetadata.bonus, excludedBonusMetadata);
			query.leftJoin(excludedBonusMetadata.marketMandant, excludedMarketMandantMetadata);

			query.where(marketMandantMetadata.marketMandantId.eq(aMarketMandantId).or(excludedMarketMandantMetadata.marketMandantId.eq(
					aMarketMandantId)));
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

		List<BCcDataId> result = findAll(query.select(metadata.externalBonusCarModelId));
		return result;
	}

	@Override
	public BCcExternalBonusCarModelLogEO insertExternalBonusCarModelLog(BCcExternalBonusCarModelLogEO aExternalBonusCarModelLogEO) {
		BCcExternalBonusCarModelLogEO externalBonusCarModelLogEO = insertData(aExternalBonusCarModelLogEO, true);
		externalBonusCarModelLogEO.getExternalBonusCarModel().getExternalLogCollection().add(externalBonusCarModelLogEO);

		return externalBonusCarModelLogEO;
	}

	@Override
	public void deleteExternalBonusCarModelLog(BCcExternalBonusCarModelLogEO aExternalBonusCarModelLogEO) {
		BCsCommonDaoUtils.releaseExternalSystemExportLog(
				aExternalBonusCarModelLogEO.getExternalBonusCarModel(),
				aExternalBonusCarModelLogEO);
		deleteData(aExternalBonusCarModelLogEO);
	}

	@Override
	public BCcBonusSaleEvaluationEO getBonusSaleEvaluation(BCcDataId aBonusSaleEvaluationId, LockMode aLockMode) {
		BCcBonusSaleEvaluationEO bonusSaleEvaluationEO = resolveData(BCcBonusSaleEvaluationEO.class, aBonusSaleEvaluationId, aLockMode);
		return bonusSaleEvaluationEO;
	}

	@Override
	public BCcBonusSaleEvaluationEO insertBonusSaleEvaluation(BCcBonusSaleEvaluationEO aBonusSaleEvaluationEO) {
		BCcBonusSaleEvaluationEO bonusSaleEvaluationEO = insertData(aBonusSaleEvaluationEO, true);
		bonusSaleEvaluationEO.getSale().getBonusSaleEvaluationCollection().add(aBonusSaleEvaluationEO);
		return bonusSaleEvaluationEO;
	}

	@Override
	public Long getBonusSaleEvaluationCount(
			BCcDataId aBonusId,
			BCnBonusSalesEvaluationType aBonusSalesEvaluationType,
			Boolean aIsDeleted) {

		BCcgBonusSaleEvaluationEOMetadata metadata = BCcgBonusSaleEvaluationEOMetadata.bonusSaleEvaluation;
		HibernateQuery<BCcBonusSaleEvaluationEO> query = createDetachedQueryFrom(metadata);

		if (aBonusId != null) {
			query.where(metadata.bonus.bonusId.eq(aBonusId));
		}
		if (aBonusSalesEvaluationType != null) {
			query.where(metadata.evaluationType.eq(aBonusSalesEvaluationType));
		}
		if (aIsDeleted != null) {
			query.where(metadata.isDeleted.eq(aIsDeleted));
		}

		Long count = getCount(query);
		return count;
	}

	@Override
	public List<BCcBonusSaleEvaluationEO> getBonusSaleEvaluationList(
			BCcDataId aBonusId,
			BCcDataId aExcludedBonusLevelId,
			BCnBonusSalesEvaluationType aBonusSalesEvaluationType,
			Boolean aBonusPaymentExist,
			Boolean aIsDeleted,
			Integer aRecordCount) {

		BCcgBonusSaleEvaluationEOMetadata metadata = BCcgBonusSaleEvaluationEOMetadata.bonusSaleEvaluation;
		HibernateQuery<BCcBonusSaleEvaluationEO> query = createDetachedQueryFrom(metadata);

		if (aBonusId != null) {
			query.where(metadata.bonus.bonusId.eq(aBonusId));
		}
		if (aExcludedBonusLevelId != null) {
			BCcgBonusPaymentEOMetadata bonusPaymentMetadata = BCcgBonusPaymentEOMetadata.bonusPayment;
			HibernateQuery<BCcBonusPaymentEO> subQuery = createDetachedQueryFrom(bonusPaymentMetadata);

			subQuery.where(bonusPaymentMetadata.bonusSaleEvaluation.eq(metadata));
			subQuery.where(bonusPaymentMetadata.bonusLevel.bonusLevelId.eq(aExcludedBonusLevelId));

			query.where(subQuery.select(bonusPaymentMetadata.bonusPaymentId).notExists());
		}
		if (aBonusSalesEvaluationType != null) {
			query.where(metadata.evaluationType.eq(aBonusSalesEvaluationType));
		}
		if (aBonusPaymentExist != null) {
			BCcgBonusPaymentEOMetadata bonusPaymentMetadata = BCcgBonusPaymentEOMetadata.bonusPayment;
			HibernateQuery<BCcBonusPaymentEO> subQuery = createDetachedQueryFrom(bonusPaymentMetadata);

			subQuery.where(bonusPaymentMetadata.bonusSaleEvaluation.eq(metadata));
			if (aBonusPaymentExist) {
				query.where(subQuery.select(bonusPaymentMetadata.bonusPaymentId).exists());
			}
			else {
				query.where(subQuery.select(bonusPaymentMetadata.bonusPaymentId).notExists());
			}
		}

		if (aIsDeleted != null) {
			query.where(metadata.isDeleted.eq(aIsDeleted));
		}

		query.orderBy(metadata.evaluatedAt.desc());

		List<BCcBonusSaleEvaluationEO> list = findAll(query, null, aRecordCount);
		return list;
	}

	@Override
	public BCcBonusPaymentEO getBonusPayment(BCcDataId aBonusPaymentId, LockMode aLockMode) {
		BCcBonusPaymentEO bonusPaymentEO = resolveData(BCcBonusPaymentEO.class, aBonusPaymentId, aLockMode);
		return bonusPaymentEO;
	}

	@Override
	public BCcBonusPaymentEO insertBonusPayment(BCcBonusPaymentEO aBonusPaymentEO) {
		BCcBonusPaymentEO bonusPaymentEO = insertData(aBonusPaymentEO, true);
		bonusPaymentEO.getBonusSaleEvaluation().getBonusPaymentCollection().add(aBonusPaymentEO);
		return bonusPaymentEO;
	}

	@Override
	public void deleteBonusPayment(BCcBonusPaymentEO aBonusPaymentEO) {
		aBonusPaymentEO.getBonusSaleEvaluation().getBonusPaymentCollection().remove(aBonusPaymentEO);
		deleteData(aBonusPaymentEO);
	}

	@Override
	public List<BCcBonusPaymentEO> getBonusPaymentList(
			BCcDataId aBonusId,
			Boolean aIsBonusEvaluationValid,
			Collection<BCcDataId> aValidBonusLevelIdSet,
			Boolean aIsPaid) {

		BCcgBonusPaymentEOMetadata metadata = BCcgBonusPaymentEOMetadata.bonusPayment;
		HibernateQuery<BCcBonusPaymentEO> query = createDetachedQueryFrom(metadata);

		if (aBonusId != null) {
			query.where(metadata.bonus.bonusId.eq(aBonusId));
		}

		if (aIsBonusEvaluationValid != null) {
			if (aIsBonusEvaluationValid) {
				query.where(metadata.bonusSaleEvaluation.isDeleted.eq(false));

				if (aValidBonusLevelIdSet != null) {
					query.where(metadata.bonusLevel.bonusLevelId.in(aValidBonusLevelIdSet, false));
				}
			}
			else {
				BooleanBuilder booleanBuilder = new BooleanBuilder();
				booleanBuilder.or(metadata.bonusSaleEvaluation.isDeleted.eq(true));
				if (aValidBonusLevelIdSet != null) {
					query.where(metadata.bonusLevel.bonusLevelId.notIn(aValidBonusLevelIdSet));
				}
			}

		}
		else if (aValidBonusLevelIdSet != null) {
			throw new IllegalArgumentException("Valid bonus level id set must be null if isBonusEvaluationValid parameter is null!");
		}

		if (aIsPaid != null) {
			query.where(metadata.isPaid.eq(aIsPaid));
		}

		List<BCcBonusPaymentEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCcBonusPaymentEO> getBonusPaymentList(List<BCcDataId> aBonusPaymentIdList) {

		BCcgBonusPaymentEOMetadata metadata = BCcgBonusPaymentEOMetadata.bonusPayment;
		HibernateQuery<BCcBonusPaymentEO> query = createDetachedQueryFrom(metadata);

		if (aBonusPaymentIdList != null) {
			query.where(metadata.bonusPaymentId.in(aBonusPaymentIdList, false));
		}

		List<BCcBonusPaymentEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCcBonusPaymentEO> getBonusPaymentList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			BCnProtocolLevel aProtocolLevel,
			BCnSalesType aSalesType,
			BCiDataFilterITO<?> aDataFilter) {

		BCcgBonusPaymentEOMetadata metadata = BCcgBonusPaymentEOMetadata.bonusPayment;
		HibernateQuery<BCcBonusPaymentEO> bonusPaymentQuery = createDetachedQueryFrom(metadata);

		BCcBonusPaymentForGridQueryBuilder queryBuilder = createBonusPaymentForGridQueryBuilder(
				aMarketMandantCondition,
				aCustomerId,
				aProtocolId,
				aBonusId,
				aProtocolLevel,
				aSalesType,
				null);
		HibernateQuery<BCiBonusPaymentItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		query.select(queryBuilder.getIdentProjection());
		query.where(metadata.bonusPaymentId.eq(queryBuilder.getIdentProjection()));

		bonusPaymentQuery.where(query.exists());

		List<BCcBonusPaymentEO> list = findAll(bonusPaymentQuery);
		return list;
	}

	@Override
	public List<BCcDataId> getBonusPaymentIdList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			Boolean aIsPaid,
			Boolean aExternalBonusPaymentExist,
			List<BCcDataId> aExternalSystemIdList,
			BCiDataFilterITO<?> aDataFilter) {

		BCcBonusPaymentForGridQueryBuilder queryBuilder = createBonusPaymentForGridQueryBuilder(
				aMarketMandantCondition,
				aCustomerId,
				aProtocolId,
				aBonusId,
				null,
				null,
				aIsPaid);
		HibernateQuery<BCiBonusPaymentItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		if (aExternalBonusPaymentExist != null) {

			BCcgExternalBonusPaymentEOMetadata metadata = new BCcgExternalBonusPaymentEOMetadata("ebpexist");
			HibernateQuery<BCcExternalBonusPaymentEO> subQuery = createDetachedQueryFrom(metadata);

			subQuery.where(metadata.bonusPayment.bonusPaymentId.eq(queryBuilder.getIdentProjection()));

			if (aExternalSystemIdList != null) {
				subQuery.where(metadata.externalSystem.externalSystemId.in(aExternalSystemIdList, false));
			}

			if (aExternalBonusPaymentExist) {
				query.where(subQuery.exists());
			}
			else {
				query.where(subQuery.notExists());
			}
		}
		else if (aExternalSystemIdList != null) {
			throw new IllegalArgumentException("External bonus payment configuration exist condition must be specified!");
		}

		List<BCcDataId> list = findAll(query.select(queryBuilder.getIdentProjection()));
		return list;
	}

	@Override
	public List<BCiBonusPaymentItemOTO> getBonusPaymentItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcBonusPaymentForGridQueryBuilder queryBuilder = createBonusPaymentForGridQueryBuilder(
				aMarketMandantCondition,
				aCustomerId,
				aProtocolId,
				aBonusId,
				null,
				null,
				null);
		HibernateQuery<BCiBonusPaymentItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiBonusPaymentItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getBonusPaymentItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			BCiDataFilterITO<?> aDataFilter) {
		BCcBonusPaymentForGridQueryBuilder queryBuilder = createBonusPaymentForGridQueryBuilder(
				aMarketMandantCondition,
				aCustomerId,
				aProtocolId,
				aBonusId,
				null,
				null,
				null);
		HibernateQuery<BCiBonusPaymentItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);
		return count;
	}

	private BCcBonusPaymentForGridQueryBuilder createBonusPaymentForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			BCnProtocolLevel aProtocolLevel,
			BCnSalesType aSalesType,
			Boolean aIsPaid) {

		return new BCcBonusPaymentForGridQueryBuilder(
				aMarketMandantCondition, aCustomerId, aProtocolId, aBonusId, aProtocolLevel, aSalesType, aIsPaid);
	}

	@Override
	public BCcBonusPaymentTransactionEO insertBonusPaymentTransaction(BCcBonusPaymentTransactionEO aBonusPaymentTransactionEO) {
		return insertData(aBonusPaymentTransactionEO, true);
	}

	@Override
	public void deleteBonusPaymentTransaction(BCcBonusPaymentTransactionEO aBonusPaymentTransactionEO) {
		deleteData(aBonusPaymentTransactionEO);
	}

	@Override
	public List<BCcBonusPaymentTransactionEO> getBonusPaymentTransactionList(BCcDataId aTransactionId) {

		BCcgBonusPaymentTransactionEOMetadata metadata = BCcgBonusPaymentTransactionEOMetadata.bonusPaymentTransaction;
		HibernateQuery<BCcBonusPaymentTransactionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.transaction.transactionId.eq(aTransactionId));

		return findAll(query);
	}

	@Override
	public BCcExternalBonusPaymentEO insertExternalBonusPayment(BCcExternalBonusPaymentEO aExternalBonusPaymentEO) {
		BCcExternalBonusPaymentEO externalBonusPaymentEO = insertData(aExternalBonusPaymentEO, true);
		externalBonusPaymentEO.getBonusPayment().getExternalBonusPaymentCollection().add(aExternalBonusPaymentEO);
		return externalBonusPaymentEO;
	}

	@Override
	public BCcExternalBonusPaymentLogEO insertExternalBonusPaymentLog(BCcExternalBonusPaymentLogEO aExternalBonusPaymentLogEO) {
		BCcExternalBonusPaymentLogEO externalBonusPaymentLogEO = insertData(aExternalBonusPaymentLogEO, true);
		externalBonusPaymentLogEO.getExternalBonusPayment().getExternalLogCollection().add(externalBonusPaymentLogEO);

		return externalBonusPaymentLogEO;
	}

	@Override
	public List<BCcDataId> getBonusPaymentIdSelectionList(BCcDataId aTransactionId, BCiDataFilterITO<?> aDataFilter) {

		BCcBonusPaymentExportSelectionForGridQueryBuilder queryBuilder = createBonusPaymentExportSelectionForGridQueryBuilder(null);
		HibernateQuery<BCiBonusPaymentExportSelectionItemOTO> query = queryBuilder.buildQuery(aTransactionId, aDataFilter, false, false);

		List<BCcDataId> list = findAll(query.select(queryBuilder.getIdentProjection()));
		return list;
	}

	@Override
	public List<BCiBonusPaymentExportSelectionItemOTO> getBonusPaymentExportSelectionItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcBonusPaymentExportSelectionForGridQueryBuilder queryBuilder = createBonusPaymentExportSelectionForGridQueryBuilder(
				aMarketMandantCondition);
		HibernateQuery<BCiBonusPaymentExportSelectionItemOTO> query = queryBuilder.buildQuery(aTransactionId, aDataFilter, true, true);

		List<BCiBonusPaymentExportSelectionItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getBonusPaymentExportSelectionItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {
		BCcBonusPaymentExportSelectionForGridQueryBuilder queryBuilder = createBonusPaymentExportSelectionForGridQueryBuilder(
				aMarketMandantCondition);
		HibernateQuery<BCiBonusPaymentExportSelectionItemOTO> query = queryBuilder.buildQuery(aTransactionId, aDataFilter, false, false);

		Long count = this.getCount(query);
		return count;
	}

	private BCcBonusPaymentExportSelectionForGridQueryBuilder createBonusPaymentExportSelectionForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition) {

		return new BCcBonusPaymentExportSelectionForGridQueryBuilder(aMarketMandantCondition);
	}

}
