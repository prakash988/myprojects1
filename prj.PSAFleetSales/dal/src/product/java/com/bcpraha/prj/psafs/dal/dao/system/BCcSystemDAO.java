package com.bcpraha.prj.psafs.dal.dao.system;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;
import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolveSqlPropertyName;

import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Disjunction;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.Subqueries;
import org.hibernate.sql.JoinType;
import org.hibernate.transform.Transformers;
import org.hibernate.type.LongType;
import org.hibernate.type.StringType;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils;
import com.bcpraha.common.hibernate.criterion.BCsRestrictions;
import com.bcpraha.common.hibernate.criterion.BCsSqlProjections;
import com.bcpraha.common.hibernate.criterion.BCsSqlRestrictions;
import com.bcpraha.common.hibernate.type.BCcEntityDependentDataId;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.system.BCnFinancingProviderContext;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaResponsibilityType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCcgdUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCcgdUserLoginStatisticsItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiUserLoginStatisticsItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.system.BCcgdExternalBankProductItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.system.BCiExternalBankProductItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcConsentToPersonalDataProcessingEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOptInEmailEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonOptInEmailEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonResponsiblePersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSelectionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerUserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEmployeeCertificateEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalBankProductEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalSsoUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingProviderEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcJobEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcRegionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcRegionSalesTargetEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemContactPersonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemMessageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserSessionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserSystemMessageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcZipSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.task.BCcTaskEO;
import com.bcpraha.prj.psafs.dal.eo.task.BCcTaskHistoryEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcSystemDAO}
 * </p>
 * <p>
 * Description: System DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 10.2.2013 14:49:45
 */
@Repository
public class BCcSystemDAO extends BCcCommonDAO implements BCiSystemDAO {

	@Override
	public BCcMandantEO getMandant(BCcDataId aMandantId) {
		BCcMandantEO mandantEO = resolveData(BCcMandantEO.class, aMandantId, LockMode.NONE);
		return mandantEO;
	}

	@Override
	public BCcMandantEO getMandant(BCnMandant aMandant) {
		BCcMandantEO mandantEO = findUniqueByCriteria(
				BCcMandantEO.class,
				true,
				Restrictions.eq(BCcgEntityMetadata.MANDANT_EO.MANDANT, aMandant));

		return mandantEO;
	}

	@Override
	public BCcSalesAreaEO getSalesArea(BCcDataId aSalesAreaId) {
		BCcSalesAreaEO salesAreaEO = resolveData(BCcSalesAreaEO.class, aSalesAreaId, LockMode.NONE);
		return salesAreaEO;
	}

	@Override
	public BCcSalesAreaEO findSalesArea(BCcDataId aMandantId, String aSalesAreaCode) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcSalesAreaEO.class, "sa");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"sa",
						BCcgEntityMetadata.SALES_AREA_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));
		criteria.add(Restrictions.eq(resolvePropertyName("sa", BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_CODE), aSalesAreaCode));

		BCcSalesAreaEO salesAreaEO = findUniqueByCriteria(BCcSalesAreaEO.class, false, criteria);
		return salesAreaEO;
	}

	@Override
	public BCcSalesAreaEO findKamSalesArea(BCcDataId aMandantId, String aZipCode) {

		if (aZipCode == null) {
			return null;
		}

		String zipCode = StringUtils.deleteWhitespace(aZipCode);

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcZipSalesAreaEO.class, "zsa");
		criteria.createAlias(resolvePropertyName("zsa", BCcgEntityMetadata.ZIP_SALES_AREA_EO.SALES_AREA), "sa");

		String sql = "? like " + resolveSqlPropertyName("zsa", BCcgEntityMetadata.ZIP_SALES_AREA_EO.ZIP_RULE) + " + '%'";

		criteria.add(Restrictions.eq(resolvePropertyName(
				"sa",
				BCcgEntityMetadata.SALES_AREA_EO.MANDANT,
				BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));
		criteria.add(Restrictions.eq(resolvePropertyName("sa", BCcgEntityMetadata.SALES_AREA_EO.IS_KAM_SALES_AREA), Boolean.TRUE));
		criteria.add(BCsSqlRestrictions.sqlRestriction(sql, zipCode, new StringType()));

		criteria.addOrder(Order.asc(resolvePropertyName("sa", BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_ID)));
		criteria.addOrder(Order.asc(resolvePropertyName("zsa", BCcgEntityMetadata.ZIP_SALES_AREA_EO.INCLUDED)));

		List<BCcZipSalesAreaEO> zipSalesAreaList = findAll(criteria);
		if (zipSalesAreaList.isEmpty()) {
			return null;
		}

		Map<BCcSalesAreaEO, Boolean> salesAreaMap = new HashMap<>();

		for (BCcZipSalesAreaEO zipSalesAreaEO : zipSalesAreaList) {
			BCcSalesAreaEO salesAreaEO = zipSalesAreaEO.getSalesArea();
			Boolean included = salesAreaMap.get(salesAreaEO);
			if ((included == null) || !zipSalesAreaEO.isIncluded()) {
				salesAreaMap.put(salesAreaEO, zipSalesAreaEO.isIncluded());
			}
		}

		BCcSalesAreaEO foundSalesAreaEO = null;

		for (Entry<BCcSalesAreaEO, Boolean> salesAreaEntry : salesAreaMap.entrySet()) {
			if (Boolean.TRUE.equals(salesAreaEntry.getValue())) {

				BCcSalesAreaEO salesAreaEO = salesAreaEntry.getKey();

				if (foundSalesAreaEO == null) {
					foundSalesAreaEO = salesAreaEO;
				}
				else {
					throw new IllegalStateException("The Zip code " + aZipCode + " is connected to more than one KAM sales area!");
				}
			}
		}

		return foundSalesAreaEO;
	}

	@Override
	public BCcSalesAreaEO findLinkedSalesArea(BCcDataId aSalesAreaId, BCnMandant aLinkedMandant) {

		BCcSalesAreaEO salesAreaEO = resolveData(BCcSalesAreaEO.class, aSalesAreaId, LockMode.NONE);

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcSalesAreaEO.class, "sa");
		criteria.createAlias(resolvePropertyName("sa", BCcgEntityMetadata.SALES_AREA_EO.MANDANT), "m");

		criteria.add(Restrictions.eq(resolvePropertyName("m", BCcgEntityMetadata.MANDANT_EO.MANDANT), aLinkedMandant));
		criteria.add(Restrictions.eq(
				resolvePropertyName("sa", BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_CODE),
				salesAreaEO.getSalesAreaCode()));

		BCcSalesAreaEO linkedSalesAreaEO = findUniqueByCriteria(BCcSalesAreaEO.class, false, criteria);
		return linkedSalesAreaEO;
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
	public List<BCcSalesAreaEO> getSalesAreaList(
			BCcDataId aMandantId,
			boolean aAssignedToActiveDealers,
			boolean aAssignedToUsers,
			Boolean aIsKamSalesArea) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcSalesAreaEO.class, "sa");

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							"sa",
							BCcgEntityMetadata.SALES_AREA_EO.MANDANT,
							BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		if (aAssignedToActiveDealers) {
			DetachedCriteria dealerCriteria = DetachedCriteria.forClass(BCcDealerEO.class, "d");

			dealerCriteria.createAlias(
					resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.SALES_AREA),
					"dsa",
					JoinType.LEFT_OUTER_JOIN);
			dealerCriteria.createAlias(
					resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.PREFERRED_SALES_AREA),
					"dpsa",
					JoinType.LEFT_OUTER_JOIN);

			dealerCriteria.createAlias(resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.DEALER_STATUS), "ds");

			dealerCriteria.setProjection(Projections.id());

			dealerCriteria.add(Restrictions.or(
					Restrictions.and(
							Restrictions.eqProperty(
									resolvePropertyName("sa", BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_ID),
									resolvePropertyName("dsa", BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_ID)),
							Restrictions.isNull(resolvePropertyName("dpsa", BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_ID))),
					Restrictions.and(
							Restrictions.eqProperty(
									resolvePropertyName("sa", BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_ID),
									resolvePropertyName("dpsa", BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_ID)),
							Restrictions.isNotNull(resolvePropertyName("dpsa", BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_ID))
					)));

			BCsCommonDaoUtils.appendDealerActivityCondition(dealerCriteria, "ds");

			criteria.add(Subqueries.exists(dealerCriteria));
		}

		if (aAssignedToUsers) {
			DetachedCriteria userCriteria = BCsCommonDaoUtils.createUserSalesAreaCriteria("usa", "sa", aMandantId, (BCcDataId[]) null);

			criteria.add(Subqueries.exists(userCriteria));
		}

		if (aIsKamSalesArea != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("sa", BCcgEntityMetadata.SALES_AREA_EO.IS_KAM_SALES_AREA), aIsKamSalesArea));
		}

		criteria.addOrder(Order.asc(resolvePropertyName("sa", BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_NAME)));

		List<BCcSalesAreaEO> recordList = findAll(criteria);
		return recordList;
	}

	@Override
	public List<BCcSalesAreaEO> getUnassignedSalesAreaList(
			BCcDataId aMandantId,
			boolean aAssignedToDealerSalesArea,
			Boolean aIsKamSalesArea,
			BCnSalesAreaResponsibilityType aResponsibilityType,
			BCcDataId... aExcludedSalesAreaIds) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcSalesAreaEO.class, "sa");

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							"sa",
							BCcgEntityMetadata.SALES_AREA_EO.MANDANT,
							BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		if (aExcludedSalesAreaIds != null && aExcludedSalesAreaIds.length > 0) {
			criteria.add(Restrictions.not(BCsRestrictions.createInCriterion(
					resolvePropertyName("sa", BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_ID),
					aExcludedSalesAreaIds)));
		}

		if (aAssignedToDealerSalesArea) {
			DetachedCriteria dealerSalesAreaCriteria = BCsCommonDaoUtils.createDealerSalesAreaCriteria("d", "sa", aMandantId);
			criteria.add(Subqueries.exists(dealerSalesAreaCriteria));
		}

		if (aIsKamSalesArea != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("sa", BCcgEntityMetadata.SALES_AREA_EO.IS_KAM_SALES_AREA), aIsKamSalesArea));
		}

		DetachedCriteria userSalesAreaCriteria = BCsCommonDaoUtils.createUserSalesAreaCriteria("usa", "sa", aMandantId, (BCcDataId[]) null);
		if (aResponsibilityType != null) {
			userSalesAreaCriteria.add(Restrictions.eq(
					resolvePropertyName("usa", BCcgEntityMetadata.USER_SALES_AREA_EO.RESPONSIBILITY_TYPE),
					aResponsibilityType));
		}

		criteria.add(Subqueries.notExists(userSalesAreaCriteria));

		criteria.addOrder(Order.asc(resolvePropertyName("sa", BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_NAME)));

		List<BCcSalesAreaEO> recordList = findAll(criteria);
		return recordList;
	}

	@Override
	public BCcRegionEO getRegion(BCcDataId aRegionId) {
		BCcRegionEO regionEO = resolveData(BCcRegionEO.class, aRegionId, LockMode.NONE);
		return regionEO;
	}

	@Override
	public BCcRegionEO findRegion(BCcDataId aMandantId, String aRegionCode) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcRegionEO.class, "r");

		criteria.add(Restrictions.eq(
				resolvePropertyName("r", BCcgEntityMetadata.REGION_EO.MANDANT, BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));
		criteria.add(Restrictions.eq(resolvePropertyName("r", BCcgEntityMetadata.REGION_EO.REGION_CODE), aRegionCode));

		BCcRegionEO regionEO = findUniqueByCriteria(BCcRegionEO.class, false, criteria);
		return regionEO;
	}

	@Override
	public BCcRegionEO insertRegion(BCcRegionEO aRegionEO) {
		BCcRegionEO regionEO = insertData(aRegionEO, true);
		return regionEO;
	}

	@Override
	public List<BCcRegionEO> getRegionList(BCcDataId aMandantId) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcRegionEO.class, "r");

		criteria.add(Restrictions.eq(
				resolvePropertyName("r", BCcgEntityMetadata.REGION_EO.MANDANT, BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		criteria.addOrder(Order.asc(resolvePropertyName("r", BCcgEntityMetadata.REGION_EO.REGION_NAME)));

		List<BCcRegionEO> regionList = findAll(criteria);
		return regionList;
	}

	@Override
	public Integer resolveRegionSalesTargetCount(BCcDataId aMandantId, BCcDataId aRegionId, Integer aYear, Integer aMonth) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcRegionSalesTargetEO.class, "rst");
		criteria.createAlias(resolvePropertyName("rst", BCcgEntityMetadata.REGION_SALES_TARGET_EO.REGION), "r");

		criteria.setProjection(Projections.sum(resolvePropertyName("rst", BCcgEntityMetadata.REGION_SALES_TARGET_EO.SALES_TARGET)));

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName("r", BCcgEntityMetadata.REGION_EO.MANDANT, BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}
		if (aRegionId != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("r", BCcgEntityMetadata.REGION_EO.REGION_ID), aRegionId));
		}
		if (aYear != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("rst", BCcgEntityMetadata.REGION_SALES_TARGET_EO.YEAR), aYear));
		}
		if (aMonth != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("rst", BCcgEntityMetadata.REGION_SALES_TARGET_EO.MONTH), aMonth));
		}

		List<Long> recordList = findAll(criteria);
		if (recordList.isEmpty()) {
			return null;
		}

		Long sum = recordList.get(0);
		return sum == null ? null : sum.intValue();
	}

	@Override
	public BCcSalutationEO getSalutation(BCcDataId aSalutationId) {
		BCcSalutationEO salutationEO = resolveData(BCcSalutationEO.class, aSalutationId, LockMode.NONE);
		return salutationEO;
	}

	@Override
	public List<BCcSalutationEO> getSalutationList() {
		List<BCcSalutationEO> salutationList = findAll(BCcSalutationEO.class, Order.asc(BCcgEntityMetadata.SALUTATION_EO.SALUTATION_NAME));
		return salutationList;
	}

	@Override
	public BCcJobEO getJob(BCcDataId aJobId) {
		BCcJobEO jobEO = resolveData(BCcJobEO.class, aJobId, LockMode.NONE);
		return jobEO;
	}

	@Override
	public List<BCcJobEO> getJobList(boolean aOnlyDealerJobs) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcJobEO.class);

		if (aOnlyDealerJobs) {
			criteria.add(Restrictions.eq(BCcgEntityMetadata.JOB_EO.DEALER_JOB, true));
		}
		criteria.addOrder(Order.asc(BCcgEntityMetadata.JOB_EO.JOB_NAME));

		List<BCcJobEO> jobList = findAll(criteria);
		return jobList;
	}

	@Override
	public BCcFinancingTypeEO getFinancingType(BCcDataId aFinancingTypeId) {
		BCcFinancingTypeEO financingTypeEO = resolveData(BCcFinancingTypeEO.class, aFinancingTypeId, LockMode.NONE);
		return financingTypeEO;
	}

	@Override
	public BCcFinancingProviderEO findLinkedFinancingProvider(
			BCcDataId aFinancingProviderId,
			BCnMandant aLinkedMandant) {
		BCcFinancingProviderEO financingProviderEO = resolveData(BCcFinancingProviderEO.class, aFinancingProviderId, LockMode.NONE);

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcFinancingProviderEO.class, "fp");
		criteria.createAlias(resolvePropertyName("fp", BCcgEntityMetadata.FINANCING_PROVIDER_EO.MANDANT), "m");

		criteria.add(Restrictions.eq(resolvePropertyName("m", BCcgEntityMetadata.MANDANT_EO.MANDANT), aLinkedMandant));
		criteria.add(Restrictions.eq(
				resolvePropertyName("fp", BCcgEntityMetadata.FINANCING_PROVIDER_EO.FINANCING_PROVIDER_NAME),
				financingProviderEO.getFinancingProviderName()));

		BCcFinancingProviderEO linkedFinancingProviderEO = findUniqueByCriteria(BCcFinancingProviderEO.class, false, criteria);
		return linkedFinancingProviderEO;
	}

	@Override
	public List<BCcFinancingTypeEO> getFinancingTypeList() {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcFinancingTypeEO.class);

		criteria.addOrder(Order.asc(BCcgEntityMetadata.FINANCING_TYPE_EO.FINANCING_TYPE_NAME));

		List<BCcFinancingTypeEO> financingTypeList = findAll(criteria);
		return financingTypeList;
	}

	@Override
	public BCcFinancingProviderEO getFinancingProvider(BCcDataId aFinancingProviderId) {
		BCcFinancingProviderEO financingProviderEO = resolveData(BCcFinancingProviderEO.class, aFinancingProviderId, LockMode.NONE);
		return financingProviderEO;
	}

	@Override
	public List<BCcFinancingProviderEO> getFinancingProviderList(
			BCcDataId aMandantId,
			BCnFinancingProviderContext aFinancingProviderContext) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcFinancingProviderEO.class, "fp");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"fp",
						BCcgEntityMetadata.FINANCING_PROVIDER_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		criteria.add(Restrictions.eq(
				resolvePropertyName("fp", BCcgEntityMetadata.FINANCING_PROVIDER_EO.FINANCING_PROVIDER_CONTEXT),
				aFinancingProviderContext));

		criteria.addOrder(Order.asc(resolvePropertyName("fp", BCcgEntityMetadata.FINANCING_PROVIDER_EO.FINANCING_PROVIDER_NAME)));

		List<BCcFinancingProviderEO> financingProviderList = findAll(criteria);
		return financingProviderList;
	}

	@Override
	public BCcExternalSsoUserEO findExternalSsoUser(BCcDataId aMandantId, String aUserIdentification) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalSsoUserEO.class, "esu");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"esu",
						BCcgEntityMetadata.EXTERNAL_SSO_USER_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));
		criteria.add(Restrictions.eq(resolvePropertyName("esu", BCcgEntityMetadata.EXTERNAL_SSO_USER_EO.USER_IDENT), aUserIdentification));

		BCcExternalSsoUserEO externalSsoUserEO = findUniqueByCriteria(BCcExternalSsoUserEO.class, false, criteria);
		return externalSsoUserEO;
	}

	@Override
	public BCcExternalSsoUserEO findExternalSsoUser(BCcDataId aMandantId, BCcDataId aUserId) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalSsoUserEO.class, "esu");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"esu",
						BCcgEntityMetadata.EXTERNAL_SSO_USER_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));
		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"esu",
						BCcgEntityMetadata.EXTERNAL_SSO_USER_EO.USER,
						BCcgEntityMetadata.USER_EO.USER_ID),
				aUserId));

		BCcExternalSsoUserEO externalSsoUserEO = findUniqueByCriteria(BCcExternalSsoUserEO.class, false, criteria);
		return externalSsoUserEO;
	}

	@Override
	public BCcExternalSsoUserEO insertExternalSsoUser(BCcExternalSsoUserEO aExternalSsoUserEO) {

		BCcExternalSsoUserEO externalSsoUserEO = insertData(aExternalSsoUserEO, true);
		return externalSsoUserEO;
	}

	@Override
	public void deleteExternalSsoUser(BCcExternalSsoUserEO aExternalSsoUserEO) {
		deleteData(aExternalSsoUserEO);
	}

	@Override
	public List<BCcExternalSsoUserEO> getExternalSsoUserList(BCcDataId aMandantId) {

		DetachedCriteria criteria = createExternalSsoUserListCriteria(aMandantId);
		List<BCcExternalSsoUserEO> externalSsoUserEOList = findAll(criteria);
		return externalSsoUserEOList;
	}

	@Override
	public Long countExternalSsoUsers(BCcDataId aMandantId) {
		DetachedCriteria criteria = createExternalSsoUserListCriteria(aMandantId);
		Long result = getCount(criteria);
		return result;
	}

	private DetachedCriteria createExternalSsoUserListCriteria(BCcDataId aMandantId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalSsoUserEO.class, "esu");
		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"esu",
						BCcgEntityMetadata.EXTERNAL_SSO_USER_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));
		return criteria;
	}

	@Override
	public List<BCcExternalSsoUserEO> getExternalSsoUserListForUser(BCcDataId aUserId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalSsoUserEO.class, "esu");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"esu",
						BCcgEntityMetadata.EXTERNAL_SSO_USER_EO.USER,
						BCcgEntityMetadata.USER_EO.USER_ID),
				aUserId));

		List<BCcExternalSsoUserEO> externalSsoUserEOList = findAll(criteria);
		return externalSsoUserEOList;

	}

	@Override
	public BCcUserEO getUser(BCcDataId aUserId, LockMode aLockMode) {
		BCcUserEO userEO = resolveData(BCcUserEO.class, aUserId, aLockMode);
		return userEO;
	}

	@Override
	public BCcUserEO findUser(String aLoginName, boolean aCaseInsensitive) {
		Criterion loginNameCriterion;

		if (aCaseInsensitive) {
			loginNameCriterion = Restrictions.ilike(BCcgEntityMetadata.USER_EO.LOGIN_NAME, aLoginName, MatchMode.EXACT);
		}
		else {
			loginNameCriterion = Restrictions.eq(BCcgEntityMetadata.USER_EO.LOGIN_NAME, aLoginName);
		}

		BCcUserEO userEO = findUniqueByCriteria(BCcUserEO.class, false, loginNameCriterion);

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
			DetachedCriteria criteria = DetachedCriteria.forClass(BCcUserEO.class);
			criteria.add(Restrictions.eq(BCcgEntityMetadata.USER_EO.USER_ID, aUserId));
			userEO = findUniqueByCriteria(BCcUserEO.class, false, criteria);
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
	public void swapUserReferences(BCcDataId aSourceUserId, BCcDataId aTargetUserId) {

		BCcUserEO targetUserEO = getUser(aTargetUserId, LockMode.NONE);

		List<BCcContactEO> contactReferentList = resolveUserReferentList(
				BCcContactEO.class,
				BCcgEntityMetadata.CONTACT_EO.CONTACT_CREATED_BY,
				aSourceUserId);
		for (BCcContactEO contactEO : contactReferentList) {
			contactEO.setContactCreatedBy(targetUserEO);
		}

		contactReferentList = resolveUserReferentList(BCcContactEO.class, BCcgEntityMetadata.CONTACT_EO.RESPONSIBLE_USER, aSourceUserId);
		for (BCcContactEO contactEO : contactReferentList) {
			contactEO.setResponsibleUser(targetUserEO);
		}

		// We have to solve the SSO user references manually...

		List<BCcExternalSsoUserEO> ssoReferentList = resolveUserReferentList(
				BCcExternalSsoUserEO.class,
				BCcgEntityMetadata.EXTERNAL_SSO_USER_EO.USER,
				aSourceUserId);
		for (BCcExternalSsoUserEO externalSsoUserEO : ssoReferentList) {
			externalSsoUserEO.setUser(targetUserEO);
		}

		List<BCcTaskEO> taskReferentList = resolveUserReferentList(BCcTaskEO.class, BCcgEntityMetadata.TASK_EO.TASK_CREATED_BY, aSourceUserId);
		for (BCcTaskEO taskEO : taskReferentList) {
			taskEO.setTaskCreatedBy(targetUserEO);
		}

		List<BCcTaskHistoryEO> historyReferentList = resolveUserReferentList(
				BCcTaskHistoryEO.class,
				BCcgEntityMetadata.TASK_HISTORY_EO.STATE_CHANGED_BY,
				aSourceUserId);
		for (BCcTaskHistoryEO taskHistoryEO : historyReferentList) {
			taskHistoryEO.setStateChangedBy(targetUserEO);
		}

		historyReferentList = resolveUserReferentList(
				BCcTaskHistoryEO.class,
				BCcgEntityMetadata.TASK_HISTORY_EO.RESPONSIBLE_USER,
				aSourceUserId);
		for (BCcTaskHistoryEO taskHistoryEO : historyReferentList) {
			taskHistoryEO.setResponsibleUser(targetUserEO);
		}

		List<BCcCarBonusApplicationEO> carBonusApplicationReferentList = resolveUserReferentList(
				BCcCarBonusApplicationEO.class,
				BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.DELETED_BY,
				aSourceUserId);

		for (BCcCarBonusApplicationEO carBonusApplicationEO : carBonusApplicationReferentList) {
			carBonusApplicationEO.setDeletedBy(targetUserEO);
		}

		List<BCcCustomerEO> customerReferentList = resolveUserReferentList(
				BCcCustomerEO.class,
				BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ADDRESS_CHANGED_BY,
				aSourceUserId);
		for (BCcCustomerEO customerEO : customerReferentList) {
			customerEO.setCustomerAddressChangedBy(targetUserEO);
		}

		customerReferentList = resolveUserReferentList(BCcCustomerEO.class, BCcgEntityMetadata.CUSTOMER_EO.EMAIL_CHANGED_BY, aSourceUserId);
		for (BCcCustomerEO customerEO : customerReferentList) {
			customerEO.setEmailChangedBy(targetUserEO);
		}

		customerReferentList = resolveUserReferentList(
				BCcCustomerEO.class,
				BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_PROFILE_CHANGED_BY,
				aSourceUserId);
		for (BCcCustomerEO customerEO : customerReferentList) {
			customerEO.setCustomerProfileChangedBy(targetUserEO);
		}

		customerReferentList = resolveUserReferentList(
				BCcCustomerEO.class,
				BCcgEntityMetadata.CUSTOMER_EO.VEHICLE_PROFILE_CHANGED_BY,
				aSourceUserId);
		for (BCcCustomerEO customerEO : customerReferentList) {
			customerEO.setVehicleProfileChangedBy(targetUserEO);
		}

		List<BCcCustomerPersonEO> customerPersonReferentList = resolveUserReferentList(
				BCcCustomerPersonEO.class,
				BCcgEntityMetadata.CUSTOMER_PERSON_EO.EMAIL_CHANGED_BY,
				aSourceUserId);
		for (BCcCustomerPersonEO customerPersonEO : customerPersonReferentList) {
			customerPersonEO.setEmailChangedBy(targetUserEO);
		}

		List<BCcCustomerContractHistoryEO> ccHistoryReferentList = resolveUserReferentList(
				BCcCustomerContractHistoryEO.class,
				BCcgEntityMetadata.CUSTOMER_CONTRACT_HISTORY_EO.CONTRACT_STATE_CHANGED_BY,
				aSourceUserId);
		for (BCcCustomerContractHistoryEO customerContractHistoryEO : ccHistoryReferentList) {
			customerContractHistoryEO.setContractStateChangedBy(targetUserEO);
		}

		List<BCcConsentToPersonalDataProcessingEO> consentReferentList = resolveUserReferentList(
				BCcConsentToPersonalDataProcessingEO.class,
				BCcgEntityMetadata.CONSENT_TO_PERSONAL_DATA_PROCESSING_EO.CONSENT_CHANGED_BY,
				aSourceUserId);
		for (BCcConsentToPersonalDataProcessingEO consentToPersonalDataProcessingEO : consentReferentList) {
			consentToPersonalDataProcessingEO.setConsentChangedBy(targetUserEO);
		}

		List<BCcCustomerOptInEmailEO> customerOptInReferentList = resolveUserReferentList(
				BCcCustomerOptInEmailEO.class,
				BCcgEntityMetadata.CUSTOMER_OPT_IN_EMAIL_EO.SENT_BY,
				aSourceUserId);
		for (BCcCustomerOptInEmailEO customerOptInEO : customerOptInReferentList) {
			customerOptInEO.setSentBy(targetUserEO);
		}

		List<BCcCustomerPersonOptInEmailEO> customerPersonOptInReferentList = resolveUserReferentList(
				BCcCustomerPersonOptInEmailEO.class,
				BCcgEntityMetadata.CUSTOMER_PERSON_OPT_IN_EMAIL_EO.SENT_BY,
				aSourceUserId);
		for (BCcCustomerPersonOptInEmailEO customerPersonOptInEO : customerPersonOptInReferentList) {
			customerPersonOptInEO.setSentBy(targetUserEO);
		}

		List<BCcUserSystemMessageEO> userSystemMessageReferentList = resolveUserReferentList(
				BCcUserSystemMessageEO.class,
				BCcgEntityMetadata.USER_SYSTEM_MESSAGE_EO.USER,
				aSourceUserId);
		for (BCcUserSystemMessageEO userSystemMessageEO : userSystemMessageReferentList) {
			BCcUserSystemMessageEO targetUserSystemMessageEO = findUserSystemMessage(
					userSystemMessageEO.getSystemMessage().getSystemMessageId(),
					aTargetUserId);
			if (targetUserSystemMessageEO == null) {
				userSystemMessageEO.setUser(targetUserEO);
			}
			else {
				deleteUserSystemMessage(userSystemMessageEO);
			}
		}

		List<BCcUserSessionEO> userSessionReferentList = resolveUserReferentList(
				BCcUserSessionEO.class,
				BCcgEntityMetadata.USER_SESSION_EO.USER,
				aSourceUserId);
		for (BCcUserSessionEO userSessionEO : userSessionReferentList) {
			userSessionEO.setUser(targetUserEO);
		}

		List<BCcCustomerContractEmployeeCertificateEO> customerContractEmployeeCertificateReferentList = resolveUserReferentList(
				BCcCustomerContractEmployeeCertificateEO.class,
				BCcgEntityMetadata.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_EO.GENERATED_BY,
				aSourceUserId);
		for (BCcCustomerContractEmployeeCertificateEO customerContractEmployeeCertificate : customerContractEmployeeCertificateReferentList) {
			customerContractEmployeeCertificate.setGeneratedBy(targetUserEO);
		}

		List<BCcCustomerUserEO> customerUserReferentList = resolveUserReferentList(
				BCcCustomerUserEO.class,
				BCcgEntityMetadata.CUSTOMER_USER_EO.PASSWORD_SENT_BY,
				aSourceUserId);
		for (BCcCustomerUserEO customerUserEO : customerUserReferentList) {
			customerUserEO.setPasswordSentBy(targetUserEO);
		}

		customerUserReferentList = resolveUserReferentList(
				BCcCustomerUserEO.class,
				BCcgEntityMetadata.CUSTOMER_USER_EO.CONSENT_TO_PERSON_DATA_PROCESSING_GIVEN_BY,
				aSourceUserId);
		for (BCcCustomerUserEO customerUserEO : customerUserReferentList) {
			customerUserEO.setConsentToPersonDataProcessingGivenBy(targetUserEO);
		}

		List<BCcCustomerPersonResponsiblePersonEO> customerPersonResponsiblePersonReferentList = resolveUserReferentList(
				BCcCustomerPersonResponsiblePersonEO.class,
				BCcgEntityMetadata.CUSTOMER_PERSON_RESPONSIBLE_PERSON_EO.USER,
				aSourceUserId);
		for (BCcCustomerPersonResponsiblePersonEO customerPersonResponsiblePersonEO : customerPersonResponsiblePersonReferentList) {
			customerPersonResponsiblePersonEO.setUser(targetUserEO);
		}

		List<BCcCustomerSelectionEO> customerSelectionReferentList = resolveUserReferentList(
				BCcCustomerSelectionEO.class,
				BCcgEntityMetadata.CUSTOMER_SELECTION_EO.EXPORTED_BY,
				aSourceUserId);
		for (BCcCustomerSelectionEO customerSelectionEO : customerSelectionReferentList) {
			customerSelectionEO.setExportedBy(targetUserEO);
		}

		List<BCcCarModelSetEO> carModelSetReferentList = resolveUserReferentList(
				BCcCarModelSetEO.class,
				BCcgEntityMetadata.CAR_MODEL_SET_EO.CREATED_BY,
				aSourceUserId);
		for (BCcCarModelSetEO carModelSetEO : carModelSetReferentList) {
			carModelSetEO.setCreatedBy(targetUserEO);
		}

		carModelSetReferentList = resolveUserReferentList(
				BCcCarModelSetEO.class,
				BCcgEntityMetadata.CAR_MODEL_SET_EO.CHANGED_BY,
				aSourceUserId);

		for (BCcCarModelSetEO carModelSetEO : carModelSetReferentList) {
			carModelSetEO.setChangedBy(targetUserEO);
		}

		List<BCcCarModelEO> carModelReferentList = resolveUserReferentList(
				BCcCarModelEO.class,
				BCcgEntityMetadata.CAR_MODEL_EO.CREATED_BY,
				aSourceUserId);
		for (BCcCarModelEO carModelEO : carModelReferentList) {
			carModelEO.setCreatedBy(targetUserEO);
		}

		carModelReferentList = resolveUserReferentList(
				BCcCarModelEO.class,
				BCcgEntityMetadata.CAR_MODEL_EO.CHANGED_BY,
				aSourceUserId);

		for (BCcCarModelEO carModelEO : carModelReferentList) {
			carModelEO.setChangedBy(targetUserEO);
		}

		flush();

		Object sourceId = BCcEntityDependentDataId.resolveDataIdValue(aSourceUserId);
		Object targetId = BCcEntityDependentDataId.resolveDataIdValue(aTargetUserId);

		currentSession().createNativeQuery("{CALL sp_UpdateUserReferences(?1, ?2)}")
				.setParameter(1, String.valueOf(sourceId))
				.setParameter(2, String.valueOf(targetId))
				.executeUpdate();

		flush();
	}

	@Override
	public List<BCcExternalSsoUserEO> resolveUserSsoUserReferentList(BCcDataId aUserId) {
		return resolveUserReferentList(BCcExternalSsoUserEO.class, BCcgEntityMetadata.EXTERNAL_SSO_USER_EO.USER, aUserId);
	}

	@Override
	public List<BCcCustomerUserEO> resolveCustomerUserReferentList(BCcDataId aUserId) {
		return resolveUserReferentList(BCcCustomerUserEO.class, BCcgEntityMetadata.CUSTOMER_USER_EO.USER, aUserId);
	}

	private <T> List<T> resolveUserReferentList(Class<T> aEntityClass, String aForeignKeyFieldName, BCcDataId aUserId) {
		return BCsCommonDaoUtils.resolveReferentList(
				aEntityClass,
				aForeignKeyFieldName,
				BCcgEntityMetadata.USER_EO.USER_ID,
				aUserId,
				getSafeHibernateTemplate());
	}

	@Override
	public BCcUserEO findResponsibleUserForSalesArea(
			BCcDataId aMandantId,
			BCcDataId aSalesAreaId,
			BCnSalesAreaResponsibilityType aResponsibilityType) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcUserSalesAreaEO.class, "usa");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"usa",
						BCcgEntityMetadata.USER_SALES_AREA_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));
		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"usa",
						BCcgEntityMetadata.USER_SALES_AREA_EO.SALES_AREA,
						BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_ID),
				aSalesAreaId));
		criteria.add(Restrictions.eq(
				resolvePropertyName("usa", BCcgEntityMetadata.USER_SALES_AREA_EO.RESPONSIBILITY_TYPE),
				aResponsibilityType));

		BCcUserSalesAreaEO userSalesAreaEO = findUniqueByCriteria(BCcUserSalesAreaEO.class, false, criteria);
		if (userSalesAreaEO == null) {
			return null;
		}

		return userSalesAreaEO.getUser();
	}

	@Override
	public List<BCcUserEO> resolveUserList(
			BCcDataId aMandantId,
			String aSearchPattern,
			boolean aOnlyVisibleUsers,
			BCcDataId aIncludeInvisibleUserId) {
		List<BCcUserEO> userList = resolveUserList(
				aMandantId,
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
				aIncludeInvisibleUserId);
		return userList;
	}

	@Override
	public List<BCcUserEO> resolveUserList(BCcDataId aMandantId, BCcDataId[] aUserIds) {
		List<BCcUserEO> userList = resolveUserList(aMandantId, null, aUserIds, null, null, null, null, null, null, null, false, null);
		return userList;
	}

	@Override
	public List<BCcUserEO> resolveUserList(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCnUserRole[] aUserRoles,
			Boolean aActive,
			BCnSalesAreaResponsibilityType[] aSalesAreaResponsibilityTypes,
			Date aUserLoginStartDate,
			Date aUserLoginEndDate,
			BCcDataId[] aExcludedUserIds,
			String aSearchPattern) {

		List<BCcUserEO> userList = resolveUserList(
				aMandantId,
				aDealerIds,
				null,
				aUserRoles,
				aActive,
				aSalesAreaResponsibilityTypes,
				aUserLoginStartDate,
				aUserLoginEndDate,
				aSearchPattern,
				aExcludedUserIds,
				true,
				null);
		return userList;
	}

	@Override
	public List<BCcUserEO> getUserList(Collection<BCcDataId> aUserIdCollection) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcUserEO.class, "u");

		if (aUserIdCollection != null) {
			criteria.add(BCsRestrictions.createInCriterion(resolvePropertyName("u", BCcgEntityMetadata.USER_EO.USER_ID), aUserIdCollection));
		}

		List<BCcUserEO> list = findAll(criteria);
		return list;
	}

	@Override
	public List<BCcDataId> getUserIdList(
			Collection<BCcDataId> aUserIdSet,
			Boolean aExternalSsoUserExist,
			BCcDataId aExternalUserMandantId) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcUserEO.class, "u");

		if (aUserIdSet != null && !aUserIdSet.isEmpty()) {
			criteria.add(BCsRestrictions.createInCriterion(resolvePropertyName("u", BCcgEntityMetadata.USER_EO.USER_ID), aUserIdSet));
		}
		if (aExternalSsoUserExist != null) {
			DetachedCriteria externalUserCriteria = DetachedCriteria.forClass(BCcExternalSsoUserEO.class, "eu");

			if (aExternalUserMandantId != null) {
				externalUserCriteria.add(Restrictions.eq(
						resolvePropertyName("eu", BCcgEntityMetadata.EXTERNAL_SSO_USER_EO.MANDANT, BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
						aExternalUserMandantId));
			}

			externalUserCriteria.add(Restrictions.eqProperty(
					resolvePropertyName("u", BCcgEntityMetadata.USER_EO.USER_ID),
					resolvePropertyName("eu", BCcgEntityMetadata.EXTERNAL_SSO_USER_EO.USER, BCcgEntityMetadata.USER_EO.USER_ID)));

			externalUserCriteria.setProjection(Projections.id());
			if (aExternalSsoUserExist) {
				criteria.add(Subqueries.exists(externalUserCriteria));
			}
			else {
				criteria.add(Subqueries.notExists(externalUserCriteria));
			}
		}
		else if (aExternalUserMandantId != null) {
			throw new IllegalArgumentException(
					"Invalid arguments - The aExternalSsoUserExist cant be null if the aExternalUserMandantId has been set!");
		}

		criteria.setProjection(Projections.id());

		List<BCcDataId> list = findAll(criteria);

		return list;
	}

	/**
	 * Resolves user list
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers (only the dealer users will be considered)
	 * @param aUserIds Array of user identifiers
	 * @param aUserRoles Array of user roles
	 * @param aActive Activity flag filter
	 * @param aSalesAreaResponsibilityTypes the array of sales area responsibility types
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
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCcDataId[] aUserIds,
			BCnUserRole[] aUserRoles,
			Boolean aActive,
			BCnSalesAreaResponsibilityType[] aSalesAreaResponsibilityTypes,
			Date aUserLoginStartDate,
			Date aUserLoginEndDate,
			String aSearchPattern,
			BCcDataId[] aExcludedUserIds,
			boolean aOnlyVisibleUsers,
			BCcDataId aIncludeInvisibleUserId) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcUserEO.class, "u");

		appendUserConditions(
				criteria,
				"u",
				aMandantId,
				aDealerIds,
				aUserIds,
				aUserRoles,
				aActive,
				aSalesAreaResponsibilityTypes,
				aUserLoginStartDate,
				aUserLoginEndDate,
				aSearchPattern,
				aExcludedUserIds,
				aOnlyVisibleUsers,
				aIncludeInvisibleUserId);

		criteria.addOrder(Order.asc(resolvePropertyName("u", BCcgEntityMetadata.USER_EO.LAST_NAME)));
		criteria.addOrder(Order.asc(resolvePropertyName("u", BCcgEntityMetadata.USER_EO.FIRST_NAME)));

		List<BCcUserEO> locRecordList = findAll(criteria);
		return locRecordList;

	}

	/**
	 * Appends user conditions
	 *
	 * @param aCriteria criteria
	 * @param aUserEntityAlias The alias of the user entity
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers (only the dealer users will be considered)
	 * @param aUserIds Array of user identifiers
	 * @param aUserRoles Array of user roles
	 * @param aActive Activity flag filter
	 * @param aSalesAreaResponsibilityTypes the array of sales area responsibility types
	 * @param aUserLoginStartDate Filter for user logins (start date)
	 * @param aUserLoginEndDate Filter for user logins (end date)
	 * @param aSearchPattern Search pattern
	 * @param aExcludedUserIds Array of excluded users
	 * @param aOnlyVisibleUsers Indicates whether only visible users are considered
	 * @param aIncludeInvisibleUserId The identifier of the user who is added also if the user is not
	 * 		visible and the flag onlyVisibleUsers is set
	 */
	private void appendUserConditions(
			DetachedCriteria aCriteria,
			String aUserEntityAlias,
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCcDataId[] aUserIds,
			BCnUserRole[] aUserRoles,
			Boolean aActive,
			BCnSalesAreaResponsibilityType[] aSalesAreaResponsibilityTypes,
			Date aUserLoginStartDate,
			Date aUserLoginEndDate,
			String aSearchPattern,
			BCcDataId[] aExcludedUserIds,
			boolean aOnlyVisibleUsers,
			BCcDataId aIncludeInvisibleUserId) {

		if ((aMandantId != null) || ((aUserRoles != null) && (aUserRoles.length > 0))) {
			DetachedCriteria userRoleCriteria = DetachedCriteria.forClass(BCcUserRoleEO.class, "ur");

			userRoleCriteria.setProjection(Projections.id());

			userRoleCriteria.add(Restrictions.eqProperty(
					resolvePropertyName(aUserEntityAlias, BCcgEntityMetadata.USER_EO.USER_ID),
					resolvePropertyName("ur", BCcgEntityMetadata.USER_ROLE_EO.USER, BCcgEntityMetadata.USER_EO.USER_ID)));
			if (aMandantId != null) {
				userRoleCriteria.add(Restrictions.eq(
						resolvePropertyName(
								"ur",
								BCcgEntityMetadata.USER_ROLE_EO.MANDANT,
								BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
						aMandantId));
			}
			if ((aUserRoles != null) && (aUserRoles.length > 0)) {
				userRoleCriteria.createAlias(resolvePropertyName("ur", BCcgEntityMetadata.USER_ROLE_EO.USER_ROLE_DEFINITION), "urd");
				userRoleCriteria.add(BCsRestrictions.createInCriterion(
						resolvePropertyName("urd", BCcgEntityMetadata.USER_ROLE_DEFINITION_EO.USER_ROLE),
						aUserRoles));
			}

			aCriteria.add(Subqueries.exists(userRoleCriteria));
		}

		if ((aDealerIds != null) && (aDealerIds.length > 0)) {
			DetachedCriteria dealerPersonCriteria = DetachedCriteria.forClass(BCcDealerPersonEO.class, "dp");
			dealerPersonCriteria.createAlias(resolvePropertyName("dp", BCcgEntityMetadata.DEALER_PERSON_EO.EXTERNAL_SSO_USER), "esu");

			dealerPersonCriteria.setProjection(Projections.id());

			dealerPersonCriteria.add(Restrictions.eqProperty(
					resolvePropertyName("esu", BCcgEntityMetadata.EXTERNAL_SSO_USER_EO.USER, BCcgEntityMetadata.USER_EO.USER_ID),
					resolvePropertyName(aUserEntityAlias, BCcgEntityMetadata.USER_EO.USER_ID)));
			dealerPersonCriteria.add(BCsRestrictions.createInCriterion(resolvePropertyName(
					"dp",
					BCcgEntityMetadata.DEALER_PERSON_EO.DEALER,
					BCcgEntityMetadata.DEALER_EO.DEALER_ID), aDealerIds));

			aCriteria.add(Subqueries.exists(dealerPersonCriteria));
		}

		if ((aUserIds != null) && (aUserIds.length > 0)) {
			aCriteria.add(BCsRestrictions.createInCriterion(resolvePropertyName(aUserEntityAlias, BCcgEntityMetadata.USER_EO.USER_ID), aUserIds));
		}

		if (aActive != null) {
			aCriteria.add(Restrictions.eq(resolvePropertyName(aUserEntityAlias, BCcgEntityMetadata.USER_EO.ACTIVE), aActive));
		}

		if ((aSalesAreaResponsibilityTypes != null) && (aSalesAreaResponsibilityTypes.length > 0)) {
			DetachedCriteria salesAreaUserCriteria = DetachedCriteria.forClass(BCcUserSalesAreaEO.class, "usa");

			salesAreaUserCriteria.setProjection(Projections.id());

			if (aMandantId != null) {
				salesAreaUserCriteria.add(Restrictions.eq(
						resolvePropertyName(
								"usa",
								BCcgEntityMetadata.USER_SALES_AREA_EO.MANDANT,
								BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
						aMandantId));
			}
			salesAreaUserCriteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName("usa", BCcgEntityMetadata.USER_SALES_AREA_EO.RESPONSIBILITY_TYPE),
					aSalesAreaResponsibilityTypes));
			salesAreaUserCriteria.add(Restrictions.eqProperty(
					resolvePropertyName(aUserEntityAlias, BCcgEntityMetadata.USER_EO.USER_ID),
					resolvePropertyName("usa", BCcgEntityMetadata.USER_SALES_AREA_EO.USER, BCcgEntityMetadata.USER_EO.USER_ID)));

			aCriteria.add(Subqueries.exists(salesAreaUserCriteria));
		}

		if ((aUserLoginStartDate != null) || (aUserLoginEndDate != null)) {
			DetachedCriteria userSessionCriteria = DetachedCriteria.forClass(BCcUserSessionEO.class, "us");

			userSessionCriteria.setProjection(Projections.id());

			if (aMandantId != null) {
				userSessionCriteria.add(Restrictions.eq(
						resolvePropertyName(
								"us",
								BCcgEntityMetadata.USER_SESSION_EO.MANDANT,
								BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
						aMandantId));
			}
			if (aUserLoginStartDate != null) {
				userSessionCriteria.add(Restrictions.ge(
						resolvePropertyName("us", BCcgEntityMetadata.USER_SESSION_EO.LOGIN_DATE),
						aUserLoginStartDate));
			}
			if (aUserLoginEndDate != null) {
				userSessionCriteria.add(Restrictions.le(
						resolvePropertyName("us", BCcgEntityMetadata.USER_SESSION_EO.LOGIN_DATE),
						aUserLoginEndDate));
			}

			userSessionCriteria.add(Restrictions.eqProperty(
					resolvePropertyName(aUserEntityAlias, BCcgEntityMetadata.USER_EO.USER_ID),
					resolvePropertyName("us", BCcgEntityMetadata.USER_SESSION_EO.USER, BCcgEntityMetadata.USER_EO.USER_ID)));

			aCriteria.add(Subqueries.exists(userSessionCriteria));
		}

		if ((aSearchPattern != null) && (aSearchPattern.length() > 0)) {
			Disjunction disjunction = Restrictions.disjunction();
			disjunction.add(Restrictions.ilike(
					resolvePropertyName(aUserEntityAlias, BCcgEntityMetadata.USER_EO.FIRST_NAME),
					aSearchPattern,
					MatchMode.START));
			disjunction.add(Restrictions.ilike(
					resolvePropertyName(aUserEntityAlias, BCcgEntityMetadata.USER_EO.LAST_NAME),
					aSearchPattern,
					MatchMode.START));

			aCriteria.add(disjunction);
		}

		if ((aExcludedUserIds != null) && (aExcludedUserIds.length > 0)) {
			aCriteria.add(Restrictions.not(BCsRestrictions.createInCriterion(
					resolvePropertyName(aUserEntityAlias, BCcgEntityMetadata.USER_EO.USER_ID),
					aExcludedUserIds)));
		}

		if (aOnlyVisibleUsers) {
			Disjunction disjunction = Restrictions.disjunction();
			disjunction.add(Restrictions.eq(resolvePropertyName(aUserEntityAlias, BCcgEntityMetadata.USER_EO.VISIBLE), true));

			if (aIncludeInvisibleUserId != null) {
				disjunction.add(Restrictions.eq(
						resolvePropertyName(aUserEntityAlias, BCcgEntityMetadata.USER_EO.USER_ID),
						aIncludeInvisibleUserId));
			}

			aCriteria.add(disjunction);
		}
	}

	@Override
	public boolean resolveIsUserReferenced(BCcDataId aUserId, boolean aIncludeCustomerUser) {

		Class<?>[] entityClasses = new Class<?>[] {
				BCcContactEO.class, BCcContactEO.class, BCcExternalSsoUserEO.class, BCcTaskEO.class, BCcTaskHistoryEO.class,
				BCcTaskHistoryEO.class, BCcCustomerEO.class, BCcCustomerEO.class, BCcCustomerEO.class, BCcCustomerEO.class,
				BCcCustomerPersonEO.class, BCcCustomerPersonResponsiblePersonEO.class, BCcCustomerUserEO.class, BCcCustomerContractHistoryEO.class,
				BCcCustomerContractEmployeeCertificateEO.class, BCcConsentToPersonalDataProcessingEO.class, BCcCustomerOptInEmailEO.class,
				BCcCustomerPersonOptInEmailEO.class, BCcUserSystemMessageEO.class, BCcCarModelEO.class, BCcCarModelEO.class, BCcCarModelSetEO.class,
				BCcCarModelSetEO.class
		};

		String[] foreignKeyFieldNames = new String[] {
				BCcgEntityMetadata.CONTACT_EO.CONTACT_CREATED_BY, BCcgEntityMetadata.CONTACT_EO.RESPONSIBLE_USER,
				BCcgEntityMetadata.EXTERNAL_SSO_USER_EO.USER, BCcgEntityMetadata.TASK_EO.TASK_CREATED_BY,
				BCcgEntityMetadata.TASK_HISTORY_EO.STATE_CHANGED_BY, BCcgEntityMetadata.TASK_HISTORY_EO.RESPONSIBLE_USER,
				BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ADDRESS_CHANGED_BY, BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_PROFILE_CHANGED_BY,
				BCcgEntityMetadata.CUSTOMER_EO.VEHICLE_PROFILE_CHANGED_BY, BCcgEntityMetadata.CUSTOMER_EO.EMAIL_CHANGED_BY,
				BCcgEntityMetadata.CUSTOMER_PERSON_EO.EMAIL_CHANGED_BY, BCcgEntityMetadata.CUSTOMER_PERSON_RESPONSIBLE_PERSON_EO.USER,
				BCcgEntityMetadata.CUSTOMER_USER_EO.PASSWORD_SENT_BY,
				BCcgEntityMetadata.CUSTOMER_CONTRACT_HISTORY_EO.CONTRACT_STATE_CHANGED_BY,
				BCcgEntityMetadata.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_EO.GENERATED_BY,
				BCcgEntityMetadata.CONSENT_TO_PERSONAL_DATA_PROCESSING_EO.CONSENT_CHANGED_BY, BCcgEntityMetadata.CUSTOMER_OPT_IN_EMAIL_EO.SENT_BY,
				BCcgEntityMetadata.CUSTOMER_PERSON_OPT_IN_EMAIL_EO.SENT_BY, BCcgEntityMetadata.USER_SYSTEM_MESSAGE_EO.USER,
				BCcgEntityMetadata.CAR_MODEL_EO.CREATED_BY, BCcgEntityMetadata.CAR_MODEL_EO.CHANGED_BY,
				BCcgEntityMetadata.CAR_MODEL_SET_EO.CREATED_BY,
				BCcgEntityMetadata.CAR_MODEL_SET_EO.CHANGED_BY
		};

		if (aIncludeCustomerUser) {
			entityClasses = ArrayUtils.add(entityClasses, BCcCustomerUserEO.class);
			foreignKeyFieldNames = ArrayUtils.add(foreignKeyFieldNames, BCcgEntityMetadata.CUSTOMER_USER_EO.USER);
			entityClasses = ArrayUtils.add(entityClasses, BCcCustomerUserEO.class);
			foreignKeyFieldNames = ArrayUtils.add(
					foreignKeyFieldNames,
					BCcgEntityMetadata.CUSTOMER_USER_EO.CONSENT_TO_PERSON_DATA_PROCESSING_GIVEN_BY);
		}
		else {
			DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerUserEO.class, "cu");

			criteria.add(Restrictions.neProperty(
					resolvePropertyName("cu", BCcgEntityMetadata.CUSTOMER_USER_EO.USER, BCcgEntityMetadata.USER_EO.USER_ID),
					resolvePropertyName(
							"cu",
							BCcgEntityMetadata.CUSTOMER_USER_EO.CONSENT_TO_PERSON_DATA_PROCESSING_GIVEN_BY,
							BCcgEntityMetadata.USER_EO.USER_ID)));
			criteria.add(Restrictions.eq(resolvePropertyName(
					"cu",
					BCcgEntityMetadata.CUSTOMER_USER_EO.CONSENT_TO_PERSON_DATA_PROCESSING_GIVEN_BY,
					BCcgEntityMetadata.USER_EO.USER_ID), aUserId));

			Long count = getCount(criteria);
			if (count != null && count.intValue() > 0) {
				return true;
			}
		}

		boolean referenced = BCsCommonDaoUtils.resolveIsDataReferenced(
				entityClasses,
				foreignKeyFieldNames,
				BCcgEntityMetadata.USER_EO.USER_ID,
				aUserId,
				getHibernateTemplate());

		return referenced;
	}

	@Override
	public List<BCiUserItemOTO> getUserItemList(BCiDataFilterITO<?> aDataFilter) {

		BCcUserForGridCriteriaBuilder criteriaBuilder = createUserForGridCriteriaBuilder();
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);

		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdUserItemOTO.class));

		List<BCiUserItemOTO> list = findByCriteria(criteria, aDataFilter);

		return list;
	}

	@Override
	public Long getUserItemCount(BCiDataFilterITO<?> aDataFilter) {

		BCcUserForGridCriteriaBuilder criteriaBuilder = createUserForGridCriteriaBuilder();
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		Long count = this.getCount(criteria);
		return count;
	}

	private BCcUserForGridCriteriaBuilder createUserForGridCriteriaBuilder() {
		return new BCcUserForGridCriteriaBuilder();
	}

	@Override
	public BCcUserRoleDefinitionEO getUserRoleDefinition(BCnUserRole aUserRole) {
		BCcUserRoleDefinitionEO userRoleDefinitionEO = findUniqueByCriteria(
				BCcUserRoleDefinitionEO.class,
				true,
				Restrictions.eq(BCcgEntityMetadata.USER_ROLE_DEFINITION_EO.USER_ROLE, aUserRole));
		return userRoleDefinitionEO;
	}

	@Override
	public List<BCcUserRoleDefinitionEO> getUserRoleDefinitionList() {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcUserRoleDefinitionEO.class);
		criteria.addOrder(Order.asc(BCcgEntityMetadata.USER_ROLE_DEFINITION_EO.USER_ROLE_NAME));

		List<BCcUserRoleDefinitionEO> userRoleDefinitionList = findAll(criteria);

		return userRoleDefinitionList;
	}

	@Override
	public BCcUserRoleEO findUserRole(BCcDataId aUserId, BCcDataId aMandantId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcUserRoleEO.class, "ur");

		criteria.add(Restrictions.eq(
				resolvePropertyName("ur", BCcgEntityMetadata.USER_ROLE_EO.USER, BCcgEntityMetadata.USER_EO.USER_ID),
				aUserId));
		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ur",
						BCcgEntityMetadata.USER_ROLE_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		BCcUserRoleEO userRoleEO = findUniqueByCriteria(BCcUserRoleEO.class, false, criteria);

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
	public BCcUserSalesAreaEO insertUserSalesArea(BCcUserSalesAreaEO aUserSalesAreaEO) {
		BCcUserSalesAreaEO userSalesAreaEO = insertData(aUserSalesAreaEO, true);
		userSalesAreaEO.getUser().getUserSalesAreaCollection().add(userSalesAreaEO);
		return userSalesAreaEO;
	}

	@Override
	public void deleteUserSalesArea(BCcUserSalesAreaEO aUserSalesAreaEO) {
		BCcUserEO userEO = aUserSalesAreaEO.getUser();
		userEO.getUserSalesAreaCollection().remove(aUserSalesAreaEO);

		deleteData(aUserSalesAreaEO);
	}

	@Override
	public BCcUserSessionEO findUserSession(BCcDataId aUserSessionId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcUserSessionEO.class, "us");

		criteria.add(Restrictions.eq(resolvePropertyName("us", BCcgEntityMetadata.USER_SESSION_EO.USER_SESSION_ID), aUserSessionId));

		BCcUserSessionEO userSessionEO = findUniqueByCriteria(BCcUserSessionEO.class, false, criteria);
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
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcUserSessionEO.class, "us");

		criteria.add(Restrictions.eq(
				resolvePropertyName("us", BCcgEntityMetadata.USER_SESSION_EO.USER, BCcgEntityMetadata.USER_EO.USER_ID),
				aUserId));

		List<BCcUserSessionEO> userSessionList = findAll(criteria);
		return userSessionList;
	}

	@Override
	public Map<BCcDataId, Date> getLatestUserLoginMap(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCnUserRole[] aUserRoles,
			Boolean aActive,
			BCnSalesAreaResponsibilityType[] aSalesAreaResponsibilityTypes,
			String aSearchPattern) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcUserSessionEO.class, "us");
		criteria.createAlias(resolvePropertyName("us", BCcgEntityMetadata.USER_SESSION_EO.USER), "u");

		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(Projections.groupProperty(resolvePropertyName("u", BCcgEntityMetadata.USER_EO.USER_ID)));
		projectionList.add(Projections.max(resolvePropertyName("us", BCcgEntityMetadata.USER_SESSION_EO.LOGIN_DATE)));

		criteria.setProjection(projectionList);

		appendUserConditions(
				criteria,
				"u",
				aMandantId,
				aDealerIds,
				null,
				aUserRoles,
				aActive,
				aSalesAreaResponsibilityTypes,
				null,
				null,
				aSearchPattern,
				null,
				true,
				null);

		List<Object[]> recordList = findAll(criteria);

		Map<BCcDataId, Date> latestUserLoginMap = new HashMap<>(recordList.size());
		for (Object[] values : recordList) {
			BCcDataId userId = (BCcDataId) values[0];
			Date loginDate = (Date) values[1];

			latestUserLoginMap.put(userId, loginDate);
		}

		return latestUserLoginMap;
	}

	@Override
	public Map<BCcDataId, BCiUserLoginStatisticsItemOTO> getUserLoginStatisticsMap(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCnUserRole[] aUserRoles,
			Boolean aActive,
			BCnSalesAreaResponsibilityType[] aSalesAreaResponsibilityTypes,
			Date aUserLoginStartDate,
			Date aUserLoginEndDate,
			String aSearchPattern) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcUserSessionEO.class, "us");
		criteria.createAlias(resolvePropertyName("us", BCcgEntityMetadata.USER_SESSION_EO.USER), "u");

		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(
				Projections.groupProperty(resolvePropertyName("u", BCcgEntityMetadata.USER_EO.USER_ID)),
				BCcgTOMetadata.ADMIN_USER_LOGIN_STATISTICS_ITEM_OTO.USER_ID);
		projectionList.add(
				Projections.count(resolvePropertyName("us", BCcgEntityMetadata.USER_SESSION_EO.USER_SESSION_ID)),
				BCcgTOMetadata.ADMIN_USER_LOGIN_STATISTICS_ITEM_OTO.TOTAL_LOGIN_COUNT);

		String sql = "sum(cast(datediff(ms, " + BCsCriteriaUtils.resolveSqlPropertyName("us", BCcgEntityMetadata.USER_SESSION_EO.LOGIN_DATE)
				+ ", coalesce(" + BCsCriteriaUtils.resolveSqlPropertyName("us", BCcgEntityMetadata.USER_SESSION_EO.LOGOUT_DATE) + ", dateadd(ms, "
				+ BCsCommonConsts.USER_SESSION_UPDATE_PERIOD_MILLIS + " ,"
				+ BCsCriteriaUtils.resolveSqlPropertyName("us", BCcgEntityMetadata.USER_SESSION_EO.LAST_ACTIVITY_AT) + "))) as bigint))";

		projectionList.add(
				BCsSqlProjections.sqlProjection(sql, BCcgTOMetadata.ADMIN_USER_LOGIN_STATISTICS_ITEM_OTO.TOTAL_ACTIVE_TIME_MILLIS, new LongType()),
				BCcgTOMetadata.ADMIN_USER_LOGIN_STATISTICS_ITEM_OTO.TOTAL_ACTIVE_TIME_MILLIS);

		criteria.setProjection(projectionList);

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							"us",
							BCcgEntityMetadata.USER_SESSION_EO.MANDANT,
							BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}
		if (aUserLoginStartDate != null) {
			criteria.add(Restrictions.ge(resolvePropertyName("us", BCcgEntityMetadata.USER_SESSION_EO.LOGIN_DATE), aUserLoginStartDate));
		}
		if (aUserLoginEndDate != null) {
			criteria.add(Restrictions.le(resolvePropertyName("us", BCcgEntityMetadata.USER_SESSION_EO.LOGIN_DATE), aUserLoginEndDate));
		}

		appendUserConditions(
				criteria,
				"u",
				aMandantId,
				aDealerIds,
				null,
				aUserRoles,
				aActive,
				aSalesAreaResponsibilityTypes,
				null,
				null,
				aSearchPattern,
				null,
				true,
				null);

		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdUserLoginStatisticsItemOTO.class));

		List<BCiUserLoginStatisticsItemOTO> recordList = findAll(criteria);

		Map<BCcDataId, BCiUserLoginStatisticsItemOTO> latestUserLoginMap = new HashMap<>(
				recordList.size());
		for (BCiUserLoginStatisticsItemOTO itemOTO : recordList) {

			latestUserLoginMap.put(itemOTO.getUserId(), itemOTO);
		}

		return latestUserLoginMap;
	}

	@Override
	public Date findFirstLoginDateForUserRole(BCcDataId aMandantId, BCnUserRole aUserRole) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcUserSessionEO.class, "us");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"us",
						BCcgEntityMetadata.USER_SESSION_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		if (aUserRole != null) {
			criteria.createAlias(resolvePropertyName("us", BCcgEntityMetadata.USER_SESSION_EO.USER_ROLE_DEFINITION), "usurd");
			criteria.add(Restrictions.eq(resolvePropertyName("usurd", BCcgEntityMetadata.USER_ROLE_DEFINITION_EO.USER_ROLE), aUserRole));
		}

		criteria.setProjection(Projections.min(resolvePropertyName("us", BCcgEntityMetadata.USER_SESSION_EO.LOGIN_DATE)));

		List<Date> result = findAll(criteria);

		return result == null || result.isEmpty() ? null : result.get(0);
	}

	@Override
	public BCcSystemConfigurationEO getSystemConfiguration(BCcDataId aMandantId) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcSystemConfigurationEO.class, "sc");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"sc",
						BCcgEntityMetadata.SYSTEM_CONFIGURATION_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		BCcSystemConfigurationEO systemConfigurationEO = findUniqueByCriteria(BCcSystemConfigurationEO.class, true, criteria);
		return systemConfigurationEO;
	}

	@Override
	public BCcSystemMessageEO getSystemMessage(BCcDataId aSystemMessageId) {
		BCcSystemMessageEO systemMessageEO = resolveData(BCcSystemMessageEO.class, aSystemMessageId, LockMode.NONE);
		return systemMessageEO;
	}

	@Override
	public BCcUserSystemMessageEO findUserSystemMessage(BCcDataId aSystemMessageId, BCcDataId aUserId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcUserSystemMessageEO.class, "usm");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"usm",
						BCcgEntityMetadata.USER_SYSTEM_MESSAGE_EO.SYSTEM_MESSAGE,
						BCcgEntityMetadata.SYSTEM_MESSAGE_EO.SYSTEM_MESSAGE_ID),
				aSystemMessageId));
		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"usm",
						BCcgEntityMetadata.USER_SYSTEM_MESSAGE_EO.USER,
						BCcgEntityMetadata.USER_EO.USER_ID),
				aUserId));

		BCcUserSystemMessageEO userSystemMessageEO = findUniqueByCriteria(BCcUserSystemMessageEO.class, false, criteria);
		return userSystemMessageEO;
	}

	@Override
	public List<BCcSystemMessageEO> getSystemMessageList(BCcDataId aMandantId, Boolean aActive) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcSystemMessageEO.class, "sm");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"sm",
						BCcgEntityMetadata.SYSTEM_MESSAGE_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));
		if (aActive != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("sm", BCcgEntityMetadata.SYSTEM_MESSAGE_EO.ACTIVE), aActive));
		}

		List<BCcSystemMessageEO> recordList = findAll(criteria);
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
	public List<BCcSystemContactPersonEO> getSystemContactPersonList(BCcDataId aMandantId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcSystemContactPersonEO.class, "scp");
		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"scp",
						BCcgEntityMetadata.SYSTEM_CONTACT_PERSON_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		List<BCcSystemContactPersonEO> systemContactPersonList = findAll(criteria);
		return systemContactPersonList;
	}

	@Override
	public BCcExternalBankProductEO getExternalBankProduct(BCcDataId aExternalBankProductId, LockMode aLockMode) {

		BCcExternalBankProductEO externalBankProductEO = resolveData(BCcExternalBankProductEO.class, aExternalBankProductId, aLockMode);

		return externalBankProductEO;
	}

	@Override
	public BCcExternalBankProductEO findExternalBankProduct(String aBankProductNumber, Boolean aIsDeleted) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalBankProductEO.class, "ebp");
		criteria.add(Restrictions.eq(
				resolvePropertyName("ebp", BCcgEntityMetadata.EXTERNAL_BANK_PRODUCT_EO.BANK_PRODUCT_NUMBER),
				aBankProductNumber));

		if (aIsDeleted != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName("ebp", BCcgEntityMetadata.EXTERNAL_BANK_PRODUCT_EO.DELETED),
					aIsDeleted));
		}

		BCcExternalBankProductEO externalBankProductEO = findUniqueByCriteria(BCcExternalBankProductEO.class, false, criteria);
		return externalBankProductEO;
	}

	@Override
	public BCcExternalBankProductEO insertExternalBankProduct(BCcExternalBankProductEO aExternalBankProductEO) {
		BCcExternalBankProductEO externalBankProductEO = insertData(aExternalBankProductEO, true);
		return externalBankProductEO;
	}

	@Override
	public List<BCcExternalBankProductEO> getExternalBankProductList(String aVin, Boolean aIsDeleted, Boolean aInvoiceDateExists) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalBankProductEO.class, "ebp");
		if (aVin != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("ebp", BCcgEntityMetadata.EXTERNAL_BANK_PRODUCT_EO.VIN), aVin));
		}
		if (aIsDeleted != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName("ebp", BCcgEntityMetadata.EXTERNAL_BANK_PRODUCT_EO.DELETED),
					aIsDeleted));
		}
		if (aInvoiceDateExists != null) {
			if (aInvoiceDateExists) {
				criteria.add(Restrictions.isNotNull(resolvePropertyName("ebp", BCcgEntityMetadata.EXTERNAL_BANK_PRODUCT_EO.INVOICE_DATE)));
			}
			else {
				criteria.add(Restrictions.isNull(resolvePropertyName("ebp", BCcgEntityMetadata.EXTERNAL_BANK_PRODUCT_EO.INVOICE_DATE)));
			}
		}

		List<BCcExternalBankProductEO> externalBankProductList = findAll(criteria);
		return externalBankProductList;
	}

	@Override
	public Map<String, BCcExternalBankProductEO> getExternalBankProductMap(Collection<String> aBankProductNumberCollection) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalBankProductEO.class, "ebp");

		if (aBankProductNumberCollection != null && !aBankProductNumberCollection.isEmpty()) {
			criteria.add(BCsRestrictions.createInCriterion(resolvePropertyName(
					"ebp",
					BCcgEntityMetadata.EXTERNAL_BANK_PRODUCT_EO.BANK_PRODUCT_NUMBER), aBankProductNumberCollection));
		}

		List<BCcExternalBankProductEO> list = findAll(criteria);

		Map<String, BCcExternalBankProductEO> map = list.stream()
				.collect(Collectors.toMap(BCcExternalBankProductEO::getBankProductNumber, aExternalBankProductEO -> aExternalBankProductEO));
		return map;

	}

	@Override
	public List<BCiExternalBankProductItemOTO> getExternalBankProductItemList(
			BCcDataId aMandantId, BCiDataFilterITO<?> aDataFilter) {

		BCcExternalBankProductCriteriaBuilder criteriaBuilder = new BCcExternalBankProductCriteriaBuilder(aMandantId);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdExternalBankProductItemOTO.class));

		List<BCiExternalBankProductItemOTO> list = findByCriteria(criteria, aDataFilter);

		return list;
	}

	@Override
	public Long getExternalBankProductItemCount(BCcDataId aMandantId, BCiDataFilterITO<?> aDataFilter) {
		BCcExternalBankProductCriteriaBuilder criteriaBuilder = new BCcExternalBankProductCriteriaBuilder(aMandantId);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		Long count = this.getCount(criteria);

		return count;
	}

}
