package com.bcpraha.prj.psafs.dal.dao.customer;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolveFieldAlias;
import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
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
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.common.hibernate.criterion.BCsRestrictions;
import com.bcpraha.common.hibernate.filter.builder.BCsFilterDAOHelper;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractAdvertisingSubsidyType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractExtensionType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnPasswordEncryptionType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCcgdCustomerContractConditionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCcgdCustomerInterestItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCustomerContractConditionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCustomerInterestItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCcgdCustomerContractEmployeeCertificateItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCcgdCustomerContractItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCcgdCustomerDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCcgdCustomerItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCcgdCustomerPerformanceItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCcgdCustomerPersonItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCcgdCustomerUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerContractEmployeeCertificateItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerContractItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPerformanceItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPersonItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCigdCustomerPerformanceItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationAdvertisingSubsidyExportEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactParticipantEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcConsentToPersonalDataProcessingEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBranchEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerClassificationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCustomerInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerForGridEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerMandantGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOptInEmailEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPerformanceForGridEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonOptInEmailEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonResponsiblePersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSalesTargetEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSelectionMemberEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerUserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerVehicleSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcBusinessCustomerNumberSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractAdvertisingSubsidyEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusAdvertisingSubsidyEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionSpecialBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionVolumeBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEmployeeCertificateEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractPeriodEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractSpecialBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeUserRoleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerDAO}
 * </p>
 * <p>
 * Description: Customer DAO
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
 * @date 10.2.2013 14:45:03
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
	public BCcCustomerClassificationEO getCustomerClassification(BCcDataId aMandantId, String aCustomerClassificationCode) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerClassificationEO.class, "cc");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"cc",
						BCcgEntityMetadata.CUSTOMER_CLASSIFICATION_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		criteria.add(Restrictions.eq(
				resolvePropertyName("cc", BCcgEntityMetadata.CUSTOMER_CLASSIFICATION_EO.CUSTOMER_CLASSIFICATION_CODE),
				aCustomerClassificationCode));

		BCcCustomerClassificationEO customerClassificationEO = findUniqueResult(criteria);

		return customerClassificationEO;
	}

	@Override
	public BCcCustomerClassificationEO findLinkedCustomerClassification(
			BCcDataId aCustomerClassificationId,
			BCnMandant aLinkedMandant) {

		BCcCustomerClassificationEO customerClassificationEO = resolveData(
				BCcCustomerClassificationEO.class,
				aCustomerClassificationId,
				LockMode.NONE);

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerClassificationEO.class, "cc");
		criteria.createAlias(resolvePropertyName("cc", BCcgEntityMetadata.CUSTOMER_CLASSIFICATION_EO.MANDANT), "m");

		criteria.add(Restrictions.eq(resolvePropertyName("m", BCcgEntityMetadata.MANDANT_EO.MANDANT), aLinkedMandant));
		criteria.add(Restrictions.eq(
				resolvePropertyName("cc", BCcgEntityMetadata.CUSTOMER_CLASSIFICATION_EO.CUSTOMER_CLASSIFICATION_CODE),
				customerClassificationEO.getCustomerClassificationCode()));

		BCcCustomerClassificationEO linkedCustomerClassificationEO = findUniqueByCriteria(BCcCustomerClassificationEO.class, false, criteria);
		return linkedCustomerClassificationEO;
	}

	@Override
	public List<BCcCustomerClassificationEO> getCustomerClassificationList(BCcDataId aMandantId, BCnCustomerCareType aCustomerCareType) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerClassificationEO.class, "cc");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"cc",
						BCcgEntityMetadata.CUSTOMER_CLASSIFICATION_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		if (aCustomerCareType != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName("cc", BCcgEntityMetadata.CUSTOMER_CLASSIFICATION_EO.CUSTOMER_CARE_TYPE),
					aCustomerCareType));
		}

		criteria.addOrder(Order.asc(resolvePropertyName("cc", BCcgEntityMetadata.CUSTOMER_CLASSIFICATION_EO.CUSTOMER_CLASSIFICATION_NAME)));

		List<BCcCustomerClassificationEO> customerClassificationList = findAll(criteria);
		return customerClassificationList;
	}

	@Override
	public BCcCustomerOriginEO getCustomerOrigin(BCcDataId aCustomerOriginId) {
		BCcCustomerOriginEO customerOriginEO = resolveData(BCcCustomerOriginEO.class, aCustomerOriginId, LockMode.NONE);
		return customerOriginEO;
	}

	@Override
	public BCcCustomerOriginEO findLinkedCustomerOrigin(
			BCcDataId aCustomerOriginId,
			BCnMandant aLinkedMandant) {
		BCcCustomerOriginEO customerOriginEO = resolveData(BCcCustomerOriginEO.class, aCustomerOriginId, LockMode.NONE);

		BCcCustomerOriginGroupEO customerOriginGroupEO = customerOriginEO.getCustomerOriginGroup();

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerOriginEO.class, "co");
		criteria.createAlias(resolvePropertyName("co", BCcgEntityMetadata.CUSTOMER_ORIGIN_EO.CUSTOMER_ORIGIN_GROUP), "cog");
		criteria.createAlias(resolvePropertyName("cog", BCcgEntityMetadata.CUSTOMER_ORIGIN_GROUP_EO.MANDANT), "m");

		criteria.add(Restrictions.eq(resolvePropertyName("m", BCcgEntityMetadata.MANDANT_EO.MANDANT), aLinkedMandant));
		criteria.add(Restrictions.eq(
				resolvePropertyName("cog", BCcgEntityMetadata.CUSTOMER_ORIGIN_GROUP_EO.CUSTOMER_ORIGIN_GROUP_CODE),
				customerOriginGroupEO.getCustomerOriginGroupCode()));
		criteria.add(Restrictions.eq(
				resolvePropertyName("co", BCcgEntityMetadata.CUSTOMER_ORIGIN_EO.CUSTOMER_ORIGIN_CODE),
				customerOriginEO.getCustomerOriginCode()));
		criteria.add(Restrictions.eq(resolvePropertyName("co", BCcgEntityMetadata.CUSTOMER_ORIGIN_EO.ACTIVE), true));

		BCcCustomerOriginEO linkedCustomerOriginEO = findUniqueByCriteria(BCcCustomerOriginEO.class, false, criteria);
		return linkedCustomerOriginEO;
	}

	@Override
	public List<BCcCustomerOriginEO> getCustomerOriginList(BCcDataId aCustomerOriginGroupId, Boolean aActive) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerOriginEO.class, "co");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"co",
						BCcgEntityMetadata.CUSTOMER_ORIGIN_EO.CUSTOMER_ORIGIN_GROUP,
						BCcgEntityMetadata.CUSTOMER_ORIGIN_GROUP_EO.CUSTOMER_ORIGIN_GROUP_ID),
				aCustomerOriginGroupId));

		if (aActive != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("co", BCcgEntityMetadata.CUSTOMER_ORIGIN_EO.ACTIVE), aActive));
		}

		criteria.addOrder(Order.asc(resolvePropertyName("co", BCcgEntityMetadata.CUSTOMER_ORIGIN_EO.CUSTOMER_ORIGIN_NAME)));

		List<BCcCustomerOriginEO> customerOriginList = findAll(criteria);
		return customerOriginList;
	}

	@Override
	public List<BCcCustomerOriginGroupEO> getCustomerOriginGroupList(BCcDataId aMandantId, Boolean aDealerGroup, Boolean aActive) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerOriginGroupEO.class, "cog");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"cog",
						BCcgEntityMetadata.CUSTOMER_ORIGIN_GROUP_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		if (aDealerGroup != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("cog", BCcgEntityMetadata.CUSTOMER_ORIGIN_GROUP_EO.DEALER_GROUP), aDealerGroup));
		}
		if (aActive != null) {
			DetachedCriteria customerOriginCriteria = DetachedCriteria.forClass(BCcCustomerOriginEO.class, "co");

			customerOriginCriteria.setProjection(Projections.id());

			customerOriginCriteria.add(Restrictions.eqProperty(
					resolvePropertyName(
							"co",
							BCcgEntityMetadata.CUSTOMER_ORIGIN_EO.CUSTOMER_ORIGIN_GROUP,
							BCcgEntityMetadata.CUSTOMER_ORIGIN_GROUP_EO.CUSTOMER_ORIGIN_GROUP_ID),
					resolvePropertyName("cog", BCcgEntityMetadata.CUSTOMER_ORIGIN_GROUP_EO.CUSTOMER_ORIGIN_GROUP_ID)));
			customerOriginCriteria.add(Restrictions.eq(resolvePropertyName("co", BCcgEntityMetadata.CUSTOMER_ORIGIN_EO.ACTIVE), aActive));

			criteria.add(Subqueries.exists(customerOriginCriteria));
		}

		criteria.addOrder(Order.asc(resolvePropertyName("cog", BCcgEntityMetadata.CUSTOMER_ORIGIN_GROUP_EO.CUSTOMER_ORIGIN_GROUP_NAME)));

		List<BCcCustomerOriginGroupEO> customerOriginList = findAll(criteria);
		return customerOriginList;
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

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerInterestEO.class, "ci");

		if (aCustomerInterestGroupId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							"ci",
							BCcgEntityMetadata.CUSTOMER_INTEREST_EO.CUSTOMER_INTEREST_GROUP,
							BCcgEntityMetadata.CUSTOMER_INTEREST_GROUP_EO.CUSTOMER_INTEREST_GROUP_ID),
					aCustomerInterestGroupId));
		}

		if (aCustomerInterestCode != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName("ci", BCcgEntityMetadata.CUSTOMER_INTEREST_EO.CUSTOMER_INTEREST_CODE),
					aCustomerInterestCode));
		}

		if (aCustomerInterestName != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName("ci", BCcgEntityMetadata.CUSTOMER_INTEREST_EO.CUSTOMER_INTEREST_NAME),
					aCustomerInterestName));
		}

		BCcCustomerInterestEO result = findUniqueByCriteria(BCcCustomerInterestEO.class, false, criteria);
		return result;
	}

	@Override
	public BCcCustomerInterestEO findLinkedCustomerInterest(
			BCcDataId aCustomerInterestId,
			BCnMandant aLinkedMandant) {

		BCcCustomerInterestEO customerInterestEO = resolveData(BCcCustomerInterestEO.class, aCustomerInterestId, LockMode.NONE);
		BCcCustomerInterestGroupEO customerInterestGroupEO = customerInterestEO.getCustomerInterestGroup();

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerInterestEO.class, "ci");
		criteria.createAlias(resolvePropertyName("ci", BCcgEntityMetadata.CUSTOMER_INTEREST_EO.CUSTOMER_INTEREST_GROUP), "cig");
		criteria.createAlias(resolvePropertyName("cig", BCcgEntityMetadata.CUSTOMER_INTEREST_GROUP_EO.MANDANT), "m");

		criteria.add(Restrictions.eq(resolvePropertyName("m", BCcgEntityMetadata.MANDANT_EO.MANDANT), aLinkedMandant));
		criteria.add(Restrictions.eq(
				resolvePropertyName("cig", BCcgEntityMetadata.CUSTOMER_INTEREST_GROUP_EO.CUSTOMER_INTEREST_TYPE),
				customerInterestGroupEO.getCustomerInterestType()));
		criteria.add(Restrictions.eq(
				resolvePropertyName("ci", BCcgEntityMetadata.CUSTOMER_INTEREST_EO.CUSTOMER_INTEREST_CODE),
				customerInterestEO.getCustomerInterestCode()));
		criteria.add(Restrictions.eq(resolvePropertyName("ci", BCcgEntityMetadata.CUSTOMER_INTEREST_EO.ACTIVE), true));

		BCcCustomerInterestEO linkedCustomerInterestEO = findUniqueByCriteria(BCcCustomerInterestEO.class, false, criteria);
		return linkedCustomerInterestEO;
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

		boolean referenced = BCsCommonDaoUtils.resolveIsDataReferenced(new Class<?>[] {
				BCcCustomerCustomerInterestEO.class, BCcCustomerPersonInterestEO.class,
		}, new String[] {
				BCcgEntityMetadata.CUSTOMER_CUSTOMER_INTEREST_EO.CUSTOMER_INTEREST,
				BCcgEntityMetadata.CUSTOMER_PERSON_INTEREST_EO.CUSTOMER_INTEREST,
		}, BCcgEntityMetadata.CUSTOMER_INTEREST_EO.CUSTOMER_INTEREST_ID, aCustomerInterestId, getHibernateTemplate());

		return referenced;
	}

	@Override
	public List<BCcCustomerInterestEO> getCustomerInterestList(
			BCcDataId aMandantId,
			BCnCustomerInterestType aCustomerInterestType,
			Boolean aActive) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerInterestEO.class, "ci");
		criteria.createAlias(resolvePropertyName("ci", BCcgEntityMetadata.CUSTOMER_INTEREST_EO.CUSTOMER_INTEREST_GROUP), "cig");

		criteria.add(Restrictions.eq(resolvePropertyName(
				"cig",
				BCcgEntityMetadata.CUSTOMER_INTEREST_GROUP_EO.MANDANT,
				BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));
		if (aCustomerInterestType != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName("cig", BCcgEntityMetadata.CUSTOMER_INTEREST_GROUP_EO.CUSTOMER_INTEREST_TYPE),
					aCustomerInterestType));
		}
		if (aActive != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("ci", BCcgEntityMetadata.CUSTOMER_INTEREST_EO.ACTIVE), aActive));
		}

		criteria.addOrder(Order.asc(resolvePropertyName("cig", BCcgEntityMetadata.CUSTOMER_INTEREST_GROUP_EO.CUSTOMER_INTEREST_GROUP_NAME)));
		criteria.addOrder(Order.asc(resolvePropertyName("ci", BCcgEntityMetadata.CUSTOMER_INTEREST_EO.CUSTOMER_INTEREST_NAME)));

		List<BCcCustomerInterestEO> customerInterestList = findAll(criteria);
		return customerInterestList;
	}

	@Override
	public List<BCiCustomerInterestItemOTO> getCustomerInterestItemList(
			BCcDataId aMandantId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerInterestForGridCriteriaBuilder criteriaBuilder = createCustomerInterestForGridCriteriaBuilder(aMandantId);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdCustomerInterestItemOTO.class));

		List<BCiCustomerInterestItemOTO> list = findByCriteria(criteria, aDataFilter);

		return list;
	}

	@Override
	public Long getCustomerInterestItemCount(BCcDataId aMandantId, BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerInterestForGridCriteriaBuilder criteriaBuilder = createCustomerInterestForGridCriteriaBuilder(aMandantId);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		Long count = this.getCount(criteria);

		return count;
	}

	private BCcCustomerInterestForGridCriteriaBuilder createCustomerInterestForGridCriteriaBuilder(BCcDataId aMandantId) {
		BCcCustomerInterestForGridCriteriaBuilder criteriaBuilder = new BCcCustomerInterestForGridCriteriaBuilder(
				aMandantId);

		return criteriaBuilder;
	}

	@Override
	public BCcCustomerInterestGroupEO getCustomerInterestGroup(BCcDataId aCustomerInterestGroupId, LockMode aLockMode) {

		BCcCustomerInterestGroupEO result = resolveData(BCcCustomerInterestGroupEO.class, aCustomerInterestGroupId, aLockMode);
		return result;
	}

	@Override
	public List<BCcCustomerInterestGroupEO> getCustomerInterestGroupList(
			BCcDataId aMandantId,
			BCnCustomerInterestType aCustomerInterestType) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerInterestGroupEO.class, "cig");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"cig",
						BCcgEntityMetadata.CUSTOMER_INTEREST_GROUP_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		if (aCustomerInterestType != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName("cig", BCcgEntityMetadata.CUSTOMER_INTEREST_GROUP_EO.CUSTOMER_INTEREST_TYPE),
					aCustomerInterestType));
		}

		criteria.addOrder(Order.asc(resolvePropertyName("cig", BCcgEntityMetadata.CUSTOMER_INTEREST_GROUP_EO.CUSTOMER_INTEREST_GROUP_NAME)));

		List<BCcCustomerInterestGroupEO> customerInterestGroupList = findAll(criteria);
		return customerInterestGroupList;
	}

	@Override
	public BCcCustomerBranchEO getCustomerBranch(BCcDataId aCustomerBranchId) {
		BCcCustomerBranchEO customerBranchEO = resolveData(BCcCustomerBranchEO.class, aCustomerBranchId, LockMode.NONE);
		return customerBranchEO;
	}

	@Override
	public List<BCcCustomerBranchEO> getCustomerBranchList(BCcDataId aMandantId, Boolean aActive) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerBranchEO.class, "cb");
		criteria.createAlias(resolvePropertyName("cb", BCcgEntityMetadata.CUSTOMER_BRANCH_EO.CUSTOMER_BRANCH_GROUP), "cbg");

		criteria.add(Restrictions.eq(resolvePropertyName(
				"cbg",
				BCcgEntityMetadata.CUSTOMER_BRANCH_GROUP_EO.MANDANT,
				BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));
		if (aActive != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("cb", BCcgEntityMetadata.CUSTOMER_BRANCH_EO.ACTIVE), aActive));
		}

		criteria.addOrder(Order.asc(resolvePropertyName("cbg", BCcgEntityMetadata.CUSTOMER_BRANCH_GROUP_EO.CUSTOMER_BRANCH_GROUP_NAME)));
		criteria.addOrder(Order.asc(resolvePropertyName("cb", BCcgEntityMetadata.CUSTOMER_BRANCH_EO.CUSTOMER_BRANCH_NAME)));

		List<BCcCustomerBranchEO> customerBranchList = findAll(criteria);
		return customerBranchList;
	}

	@Override
	public BCcCustomerEO getCustomer(BCcDataId aCustomerId, LockMode aLockMode) {
		BCcCustomerEO customerEO = resolveData(BCcCustomerEO.class, aCustomerId, aLockMode);
		return customerEO;
	}

	@Override
	public List<BCcCustomerEO> getLinkedCustomerList(BCcDataId aCustomerId) {
		BCcCustomerMandantGroupEO customerMandantGroupEO = findCustomerMandantGroup(aCustomerId);
		if (customerMandantGroupEO == null) {
			return Collections.emptyList();
		}

		List<BCcCustomerEO> linkedCustomerList = new ArrayList<>();

		BCcCustomerEO peugeotCustomerEO = customerMandantGroupEO.getPeugeotCustomer();
		if (!BCsObjectUtils.objectsEqual(peugeotCustomerEO.getCustomerId(), aCustomerId)) {
			linkedCustomerList.add(peugeotCustomerEO);
		}

		BCcCustomerEO citroenCustomerEO = customerMandantGroupEO.getCitroenCustomer();
		if (!BCsObjectUtils.objectsEqual(citroenCustomerEO.getCustomerId(), aCustomerId)) {
			linkedCustomerList.add(citroenCustomerEO);
		}

		BCcCustomerEO dsCustomerEO = customerMandantGroupEO.getDsCustomer();
		if (dsCustomerEO != null && !BCsObjectUtils.objectsEqual(dsCustomerEO.getCustomerId(), aCustomerId)) {
			linkedCustomerList.add(dsCustomerEO);
		}

		return linkedCustomerList;
	}

	@Override
	public BCcCustomerEO findCustomer(BCcDataId aMandantId, String aBusinessCustomerNumber) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerEO.class, "c");
		criteria.createAlias(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.DEALER), "d");

		criteria.add(Restrictions.eq(
				resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.MANDANT, BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));
		criteria.add(Restrictions.eq(
				resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.BUSINESS_CUSTOMER_NUMBER),
				aBusinessCustomerNumber));

		BCcCustomerEO customerEO = findUniqueByCriteria(BCcCustomerEO.class, false, criteria);
		return customerEO;
	}

	@Override
	public List<BCcCustomerEO> getLinkedCustomerList(BCcDataId[] aCustomerIds, BCnMandant aLinkedMandant) {
		if ((aCustomerIds == null) || (aCustomerIds.length == 0)) {
			return Collections.emptyList();
		}

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerMandantGroupEO.class, "cmg");
		criteria.createAlias(
				resolvePropertyName("cmg", BCcgEntityMetadata.CUSTOMER_MANDANT_GROUP_EO.DS_CUSTOMER),
				"dc",
				JoinType.LEFT_OUTER_JOIN);

		Disjunction disjunction = Restrictions.disjunction();
		disjunction.add(BCsRestrictions.createInCriterion(resolvePropertyName(
				"cmg",
				BCcgEntityMetadata.CUSTOMER_MANDANT_GROUP_EO.PEUGEOT_CUSTOMER,
				BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID), aCustomerIds));
		disjunction.add(BCsRestrictions.createInCriterion(resolvePropertyName(
				"cmg",
				BCcgEntityMetadata.CUSTOMER_MANDANT_GROUP_EO.CITROEN_CUSTOMER,
				BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID), aCustomerIds));
		disjunction.add(BCsRestrictions.createInCriterion(resolvePropertyName("dc", BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID), aCustomerIds));

		criteria.add(disjunction);

		List<BCcCustomerMandantGroupEO> customerMandantGroupList = findAll(criteria);

		Set<BCcDataId> customerIdSet = new HashSet<>(Arrays.asList(aCustomerIds));
		List<BCcCustomerEO> linkedCustomerList = new ArrayList<>();
		for (BCcCustomerMandantGroupEO customerMandantGroupEO : customerMandantGroupList) {

			BCcCustomerEO peugeotCustomerEO = customerMandantGroupEO.getPeugeotCustomer();
			if (!customerIdSet.contains(peugeotCustomerEO.getCustomerId()) && (aLinkedMandant == null
					|| BCnMandant.PEUGEOT.equals(aLinkedMandant))) {
				linkedCustomerList.add(peugeotCustomerEO);
			}

			BCcCustomerEO citroenCustomerEO = customerMandantGroupEO.getCitroenCustomer();
			if (!customerIdSet.contains(citroenCustomerEO.getCustomerId()) && (aLinkedMandant == null
					|| BCnMandant.CITROEN.equals(aLinkedMandant))) {
				linkedCustomerList.add(citroenCustomerEO);
			}

			BCcCustomerEO dsCustomerEO = customerMandantGroupEO.getDsCustomer();
			if (dsCustomerEO != null && (!customerIdSet.contains(dsCustomerEO.getCustomerId()) && (aLinkedMandant == null || BCnMandant.DS.equals(
					aLinkedMandant)))) {
				linkedCustomerList.add(dsCustomerEO);
			}
		}

		return linkedCustomerList;
	}

	@Override
	public boolean resolveIsCustomerReferenced(BCcDataId aCustomerId) {

		boolean referenced = BCsCommonDaoUtils.resolveIsDataReferenced(new Class<?>[] {
				BCcContactEO.class, BCcCustomerSelectionMemberEO.class,
		}, new String[] {
				BCcgEntityMetadata.CONTACT_EO.CUSTOMER, BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_EO.CUSTOMER,
		}, BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID, aCustomerId, getHibernateTemplate());

		if (referenced) {
			return true;
		}

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarBonusApplicationEO.class, "cba");
		criteria.createAlias(
				resolvePropertyName("cba", BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.CUSTOMER_CONTRACT_CAR_MODEL_BONUS),
				"cccmb");
		criteria.createAlias(
				resolvePropertyName("cccmb", BCcgEntityMetadata.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_EO.CUSTOMER_CONTRACT_PERIOD),
				"ccp");
		criteria.createAlias(resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT), "cc");

		criteria.add(Restrictions.eq(resolvePropertyName(
				"cc",
				BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.CUSTOMER,
				BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID), aCustomerId));

		Long carBonusApplicationCount = getCount(criteria);
		if ((carBonusApplicationCount != null) && (carBonusApplicationCount > 0L)) {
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
	public String generateBusinessCustomerNumber(BCcDataId aMandantId) {
		BCcMandantEO mandantEO = resolveData(BCcMandantEO.class, aMandantId, LockMode.NONE);
		BCnMandant mandant = mandantEO.getMandant();

		int size = 6;

		BCcBusinessCustomerNumberSequenceEO businessCustomerNumberSequenceEO = findBusinessCustomerNumberSequence(aMandantId);
		if (businessCustomerNumberSequenceEO == null) {

			String initialBusinessCustomerNumber;
			if (BCnMandant.PEUGEOT.equals(mandant)) {
				initialBusinessCustomerNumber = "111111";
			}
			else if (BCnMandant.CITROEN.equals(mandant)) {
				initialBusinessCustomerNumber = "500001";
			}
			else if (BCnMandant.DS.equals(mandant)) {
				initialBusinessCustomerNumber = "600001";
			}
			else {
				throw new IllegalArgumentException("Unknown mandant [" + mandant + "]!");
			}

			businessCustomerNumberSequenceEO = new BCcBusinessCustomerNumberSequenceEO();
			businessCustomerNumberSequenceEO.setMandant(mandantEO);
			businessCustomerNumberSequenceEO.setNextBusinessCustomerNumber(initialBusinessCustomerNumber);

			businessCustomerNumberSequenceEO = insertData(businessCustomerNumberSequenceEO, true);
		}

		String businessCustomerNumber = businessCustomerNumberSequenceEO.getNextBusinessCustomerNumber();

		BCcCustomerEO foundCustomerEO = findCustomer(aMandantId, businessCustomerNumber);
		while (foundCustomerEO != null) {
			businessCustomerNumber = BCsCommonDaoUtils.resolveNextSequenceNumber(businessCustomerNumber, size);
			foundCustomerEO = findCustomer(aMandantId, businessCustomerNumber);
		}

		String nextBusinessCustomerNumber = BCsCommonDaoUtils.resolveNextSequenceNumber(businessCustomerNumber, size);
		businessCustomerNumberSequenceEO.setNextBusinessCustomerNumber(nextBusinessCustomerNumber);

		return businessCustomerNumber;
	}

	/**
	 * Finds business customer number sequence for the mandant
	 *
	 * @param aMandantId Identifier of the mandant
	 * @return business customer number sequence
	 */
	private BCcBusinessCustomerNumberSequenceEO findBusinessCustomerNumberSequence(BCcDataId aMandantId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcBusinessCustomerNumberSequenceEO.class, "bcn");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"bcn",
						BCcgEntityMetadata.BUSINESS_CUSTOMER_NUMBER_SEQUENCE_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		BCcBusinessCustomerNumberSequenceEO businessCustomerNumberSequenceEO = findUniqueByCriteria(
				BCcBusinessCustomerNumberSequenceEO.class,
				false,
				criteria);
		return businessCustomerNumberSequenceEO;
	}

	@Override
	public BCcCustomerEO insertCustomer(BCcCustomerEO aCustomerEO) {
		BCcCustomerEO customerEO = insertData(aCustomerEO, true);
		return customerEO;
	}

	@Override
	public void deleteCustomer(BCcCustomerEO aCustomerEO) {
		BCcCustomerMandantGroupEO customerMandantGroupEO = findCustomerMandantGroup(aCustomerEO.getCustomerId());
		if (customerMandantGroupEO != null) {
			deleteCustomerMandantGroup(customerMandantGroupEO);
		}

		deleteData(aCustomerEO);
	}

	@Override
	public List<BCcCustomerEO> getCustomerList(Collection<BCcDataId> aCustomerIdCollection) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerEO.class, "c");

		if (aCustomerIdCollection != null && !aCustomerIdCollection.isEmpty()) {
			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID),
					aCustomerIdCollection));
		}

		List<BCcCustomerEO> recordList = findAll(criteria);
		return recordList;
	}

	@Override
	public List<BCcCustomerEO> resolveCustomerList(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			String aCustomerNationalIdent,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCnCustomerType[] aCustomerTypes,
			BCnCustomerRelationType[] aCustomerRelationTypes,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			BCcDataId aCustomerClassificationId,
			Boolean aIsDirectCustomerCare,
			BCcDataId[] aCustomerBranchIds,
			BCcDataId[] aCustomerInterestIds,
			Date aLastCustomerContractMinimalDate,
			String[] aZipCodes,
			String aSearchPattern) {

		if (aDealerIds != null && aDealerIds.length == 0) {
			return Collections.emptyList();
		}

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerEO.class, "c");

		appendCustomerListConditions(
				criteria,
				"c",
				aMandantId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				aCustomerTypes,
				aCustomerRelationTypes,
				aResponsibleSalesAreaKamUserIds,
				aCustomerClassificationId,
				aIsDirectCustomerCare,
				aCustomerBranchIds,
				aCustomerInterestIds,
				null,
				aLastCustomerContractMinimalDate,
				aZipCodes,
				aSearchPattern);

		if (aCustomerNationalIdent != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_NATIONAL_IDENT),
					aCustomerNationalIdent));
		}

		criteria.addOrder(Order.asc(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_NAME)));
		criteria.addOrder(Order.asc(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.BUSINESS_CUSTOMER_NUMBER)));

		List<BCcCustomerEO> recordList = findAll(criteria);
		return recordList;
	}

	@Override
	public List<BCcDataId> resolveCustomerIdList(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCnCustomerType[] aCustomerTypes,
			BCnCustomerRelationType[] aCustomerRelationTypes,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			BCcDataId aCustomerClassificationId,
			Boolean aIsDirectCustomerCare,
			BCcDataId[] aCustomerBranchIds,
			BCcDataId[] aCustomerInterestIds,
			Date aLastCustomerContractMinimalDate,
			String[] aZipCodes, String aSearchPattern) {

		if (aDealerIds != null && aDealerIds.length == 0) {
			return Collections.emptyList();
		}

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerEO.class, "c");

		appendCustomerListConditions(
				criteria,
				"c",
				aMandantId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				aCustomerTypes,
				aCustomerRelationTypes,
				aResponsibleSalesAreaKamUserIds,
				aCustomerClassificationId,
				aIsDirectCustomerCare,
				aCustomerBranchIds,
				aCustomerInterestIds,
				null,
				aLastCustomerContractMinimalDate,
				aZipCodes,
				aSearchPattern);

		criteria.setProjection(Projections.id());

		List<BCcDataId> recordList = findAll(criteria);
		return recordList;
	}

	@Override
	public Long countCustomers(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCnCustomerType[] aCustomerTypes,
			BCnCustomerRelationType[] aCustomerRelationTypes,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			BCcDataId aCustomerClassificationId,
			Boolean aIsDirectCustomerCare,
			BCcDataId[] aCustomerBranchIds,
			BCcDataId[] aCustomerInterestIds,
			Date aLastCustomerContractMinimalDate,
			String[] aZipCodes, String aSearchPattern) {

		if (aDealerIds != null && aDealerIds.length == 0) {
			return 0L;
		}

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerEO.class, "c");

		appendCustomerListConditions(
				criteria,
				"c",
				aMandantId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				aCustomerTypes,
				aCustomerRelationTypes,
				aResponsibleSalesAreaKamUserIds,
				aCustomerClassificationId,
				aIsDirectCustomerCare,
				aCustomerBranchIds,
				aCustomerInterestIds,
				null,
				aLastCustomerContractMinimalDate,
				aZipCodes,
				aSearchPattern);

		Long result = this.getCount(criteria);
		return result;
	}

	private DetachedCriteria appendCustomerListConditions(
			DetachedCriteria aCriteria,
			String aCustomerAlias,
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCnCustomerType[] aCustomerTypes,
			BCnCustomerRelationType[] aCustomerRelationTypes,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			BCcDataId aCustomerClassificationId,
			Boolean aIsDirectCustomerCare,
			BCcDataId[] aCustomerBranchIds,
			BCcDataId[] aCustomerInterestIds,
			BCcDataId aCustomerContractTypeId,
			Date aLastCustomerContractMinimalDate,
			String[] aZipCodes,
			String aSearchPattern) {

		BCsCommonDaoUtils.appendCustomerConditions(
				aCriteria,
				aMandantId,
				null,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				aCustomerAlias);

		if ((aCustomerTypes != null) && (aCustomerTypes.length > 0)) {
			aCriteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName(aCustomerAlias, BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_TYPE),
					aCustomerTypes));
		}

		if ((aCustomerRelationTypes != null) && (aCustomerRelationTypes.length > 0)) {
			aCriteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName(aCustomerAlias, BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_RELATION_TYPE),
					aCustomerRelationTypes));
		}

		if ((aResponsibleSalesAreaKamUserIds != null) && (aResponsibleSalesAreaKamUserIds.length > 0)) {
			BCsCommonDaoUtils.appendCustomerSalesAreaResponsibleKamUserCondition(
					aCriteria,
					aCustomerAlias,
					aMandantId,
					aResponsibleSalesAreaKamUserIds);
		}

		if (aCustomerClassificationId != null) {
			aCriteria.add(Restrictions.eq(
					resolvePropertyName(
							aCustomerAlias,
							BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_CLASSIFICATION,
							BCcgEntityMetadata.CUSTOMER_CLASSIFICATION_EO.CUSTOMER_CLASSIFICATION_ID),
					aCustomerClassificationId));
		}

		if (aIsDirectCustomerCare != null) {
			aCriteria.add(Restrictions.eq(
					resolvePropertyName(aCustomerAlias, BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_CARE_TYPE),
					aIsDirectCustomerCare ? BCnCustomerCareType.KEY_ACCOUNT_MANAGER : BCnCustomerCareType.DEALER));
		}

		if ((aCustomerBranchIds != null) && (aCustomerBranchIds.length > 0)) {
			aCriteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName(
							aCustomerAlias,
							BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_BRANCH,
							BCcgEntityMetadata.CUSTOMER_BRANCH_EO.CUSTOMER_BRANCH_ID),
					aCustomerBranchIds));
		}

		if ((aCustomerInterestIds != null) && (aCustomerInterestIds.length > 0)) {
			DetachedCriteria customerInterestCriteria = DetachedCriteria.forClass(BCcCustomerCustomerInterestEO.class, "cci");

			customerInterestCriteria.setProjection(Projections.id());

			customerInterestCriteria.add(Restrictions.eqProperty(
					resolvePropertyName("cci", BCcgEntityMetadata.CUSTOMER_CUSTOMER_INTEREST_EO.CUSTOMER, BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID),
					resolvePropertyName(aCustomerAlias, BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID)));
			customerInterestCriteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName(
							"cci",
							BCcgEntityMetadata.CUSTOMER_CUSTOMER_INTEREST_EO.CUSTOMER_INTEREST,
							BCcgEntityMetadata.CUSTOMER_INTEREST_EO.CUSTOMER_INTEREST_ID),
					aCustomerInterestIds));

			aCriteria.add(Subqueries.exists(customerInterestCriteria));
		}

		if (aCustomerContractTypeId != null || aLastCustomerContractMinimalDate != null) {

			aCriteria.createAlias(resolvePropertyName(aCustomerAlias, BCcgEntityMetadata.CUSTOMER_EO.LAST_CUSTOMER_CONTRACT), "lcc");
			if (aCustomerContractTypeId != null) {
				aCriteria.createAlias(resolvePropertyName("lcc", BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.LAST_CUSTOMER_CONTRACT_HISTORY), "lcch");
				aCriteria.add(Restrictions.eq(resolvePropertyName(
						"lcch",
						BCcgEntityMetadata.CUSTOMER_CONTRACT_HISTORY_EO.CONTRACT_TYPE,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_EO.CUSTOMER_CONTRACT_TYPE_ID), aCustomerContractTypeId));
			}
			if (aLastCustomerContractMinimalDate != null) {
				Disjunction disjunction = Restrictions.disjunction();
				disjunction.add(Restrictions.ge(
						resolvePropertyName("lcc", BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.VALID_SINCE),
						aLastCustomerContractMinimalDate));
				disjunction.add(Restrictions.ge(
						resolvePropertyName("lcc", BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.VALID_UNTIL),
						aLastCustomerContractMinimalDate));

				aCriteria.add(disjunction);
			}
		}

		if ((aZipCodes != null) && (aZipCodes.length > 0)) {

			Disjunction disjunction = Restrictions.disjunction();
			for (String zipCode : aZipCodes) {
				disjunction.add(Restrictions.ilike(
						resolvePropertyName(aCustomerAlias, BCcgEntityMetadata.CUSTOMER_EO.ZIP),
						zipCode,
						MatchMode.START));
			}

			aCriteria.add(disjunction);
		}

		if ((aSearchPattern != null) && (aSearchPattern.length() > 0)) {
			Disjunction disjunction = Restrictions.disjunction();
			disjunction.add(Restrictions.ilike(
					resolvePropertyName(aCustomerAlias, BCcgEntityMetadata.CUSTOMER_EO.BUSINESS_CUSTOMER_NUMBER),
					aSearchPattern,
					MatchMode.START));
			disjunction.add(Restrictions.ilike(
					resolvePropertyName(aCustomerAlias, BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_NAME),
					aSearchPattern,
					MatchMode.ANYWHERE));
			disjunction.add(Restrictions.ilike(
					resolvePropertyName(aCustomerAlias, BCcgEntityMetadata.CUSTOMER_EO.CITY),
					aSearchPattern,
					MatchMode.START));

			aCriteria.add(disjunction);
		}

		return aCriteria;
	}

	@Override
	public List<BCcCustomerEO> resolveHiddenCustomerList(BCcDataId aMandantId, BCcDataId[] aDealerIds, BCcDataId[] aForDealerIds) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerEO.class, "c");
		criteria.createAlias(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.DEALER), "d");

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.MANDANT, BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		if (aDealerIds != null) {
			if (aDealerIds.length == 0) {
				return Collections.emptyList();
			}
			criteria.add(BCsRestrictions.createInCriterion(resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.DEALER_ID), aDealerIds));
		}

		Disjunction disjunction = Restrictions.disjunction();
		disjunction.add(Restrictions.eq(
				resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_DEALER_ACCESS_TYPE),
				BCnCustomerDealerAccessType.NOT_ACCESSIBLE));

		if ((aForDealerIds != null) && (aForDealerIds.length > 0)) {
			DetachedCriteria accessCriteria = DetachedCriteria.forClass(BCcCustomerDealerAccessEO.class, "cda");

			accessCriteria.setProjection(Projections.id());

			accessCriteria.add(Restrictions.eqProperty(
					resolvePropertyName("cda", BCcgEntityMetadata.CUSTOMER_DEALER_ACCESS_EO.CUSTOMER, BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID),
					resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID)));
			accessCriteria.add(BCsRestrictions.createInCriterion(resolvePropertyName(
					"cda",
					BCcgEntityMetadata.CUSTOMER_DEALER_ACCESS_EO.DEALER,
					BCcgEntityMetadata.DEALER_EO.DEALER_ID), aForDealerIds));

			disjunction.add(Restrictions.and(Restrictions.eq(
					resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_DEALER_ACCESS_TYPE),
					BCnCustomerDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS), Subqueries.notExists(accessCriteria)));
		}

		criteria.add(disjunction);

		List<BCcCustomerEO> recordList = findAll(criteria);
		return recordList;
	}

	@Override
	public List<BCiCustomerItemOTO> getCustomerItemList(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerForGridCriteriaBuilder criteriaBuilder = createCustomerForGridCriteriaBuilder(
				aMandantId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);

		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdCustomerItemOTO.class));

		List<BCiCustomerItemOTO> list = findByCriteria(criteria, aDataFilter);

		return list;
	}

	@Override
	public Long getCustomerItemCount(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerForGridCriteriaBuilder criteriaBuilder = createCustomerForGridCriteriaBuilder(
				aMandantId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions);

		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		Long count = this.getCount(criteria);
		return count;

	}

	private BCcCustomerForGridCriteriaBuilder createCustomerForGridCriteriaBuilder(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions) {

		BCcCustomerForGridCriteriaBuilder customerForGridCriteriaBuilder = new BCcCustomerForGridCriteriaBuilder(
				aMandantId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions);

		return customerForGridCriteriaBuilder;

	}

	@Override
	public Map<BCnCustomerType, Integer> getCustomerOverviewMap(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId aSalesAreaResponsibleKamUserId,
			boolean aOnlyDirectCustomerCare,
			boolean aOnlyLocalDealer) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerForGridEO.class, "c");

		BCsCustomerDaoUtils.appendCustomerConditions(
				criteria,
				aMandantId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				resolvePropertyName(
						"c",
						BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				resolvePropertyName(
						"c",
						BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.DEALER_ID),
				resolvePropertyName(
						"c",
						BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.CUSTOMER_ID),
				resolvePropertyName(
						"c",
						BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.CUSTOMER_TYPE),
				resolvePropertyName(
						"c",
						BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.BROKER_FOR_DEALER_ID));

		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(Projections.groupProperty(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.CUSTOMER_TYPE)));
		projectionList.add(Projections.count(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.CUSTOMER_ID)));

		criteria.setProjection(projectionList);

		if (aSalesAreaResponsibleKamUserId != null) {
			criteria.createAlias(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.CUSTOMER), "cc");
			BCsCommonDaoUtils.appendCustomerSalesAreaResponsibleKamUserCondition(criteria, "cc", aMandantId, aSalesAreaResponsibleKamUserId);
		}
		if (aOnlyDirectCustomerCare) {
			criteria.add(Restrictions.eq(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.IS_DIRECT_CUSTOMER_CARE), true));
		}
		if (aOnlyLocalDealer) {
			criteria.add(Restrictions.eq(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.IS_LOCAL_DEALER), true));
		}

		List<Object[]> recordList = findAll(criteria);
		if (recordList.isEmpty()) {
			return Collections.emptyMap();
		}

		Map<BCnCustomerType, Integer> customerTypeMap = new HashMap<>(recordList.size());
		for (Object[] values : recordList) {
			BCnCustomerType customerType = (BCnCustomerType) values[0];
			Long count = (Long) values[1];

			customerTypeMap.put(customerType, count == null ? 0 : count.intValue());
		}

		return customerTypeMap;
	}

	@Override
	public Map<BCcDataId, Integer> getCustomerClassificationOverviewMap(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId aSalesAreaResponsibleKamUserId,
			BCnCustomerType aCustomerType) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerEO.class, "c");
		criteria.createAlias(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.DEALER), "d");
		criteria.createAlias(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_CLASSIFICATION), "cc");

		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(Projections.groupProperty(resolvePropertyName(
				"cc",
				BCcgEntityMetadata.CUSTOMER_CLASSIFICATION_EO.CUSTOMER_CLASSIFICATION_ID)));
		projectionList.add(Projections.count(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID)));

		criteria.setProjection(projectionList);

		criteria.add(Restrictions.eq(
				resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.MANDANT, BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));
		if (aDealerIds != null) {
			if (aDealerIds.length == 0) {
				return Collections.emptyMap();
			}

			criteria.add(BCsRestrictions.createInCriterion(resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.DEALER_ID), aDealerIds));
		}
		if (aIsDealerBroker != null) {
			if (Boolean.TRUE.equals(aIsDealerBroker)) {
				criteria.add(Restrictions.isNotNull(resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.BROKER_FOR_DEALER)));
			}
			else {
				criteria.add(Restrictions.isNull(resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.BROKER_FOR_DEALER)));
			}
		}
		if (aSalesAreaResponsibleKamUserId != null) {
			BCsCommonDaoUtils.appendCustomerSalesAreaResponsibleKamUserCondition(criteria, "c", aMandantId, aSalesAreaResponsibleKamUserId);
		}
		if (aCustomerType != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_TYPE), aCustomerType));
		}
		criteria.add(Restrictions.eq(
				resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_CARE_TYPE),
				BCnCustomerCareType.KEY_ACCOUNT_MANAGER));

		List<Object[]> recordList = findAll(criteria);
		if (recordList.isEmpty()) {
			return Collections.emptyMap();
		}

		Map<BCcDataId, Integer> customerClassificationMap = new HashMap<>(recordList.size());
		for (Object[] values : recordList) {
			BCcDataId customerClassificationId = (BCcDataId) values[0];
			Long count = (Long) values[1];

			customerClassificationMap.put(customerClassificationId, count == null ? 0 : count.intValue());
		}

		return customerClassificationMap;
	}

	@Override
	public BCcCustomerMandantGroupEO findCustomerMandantGroup(BCcDataId aCustomerId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerMandantGroupEO.class, "cmg");
		criteria.createAlias(
				resolvePropertyName("cmg", BCcgEntityMetadata.CUSTOMER_MANDANT_GROUP_EO.DS_CUSTOMER),
				"dc",
				JoinType.LEFT_OUTER_JOIN);

		Disjunction disjunction = Restrictions.disjunction();
		disjunction.add(Restrictions.eq(resolvePropertyName(
				"cmg",
				BCcgEntityMetadata.CUSTOMER_MANDANT_GROUP_EO.PEUGEOT_CUSTOMER,
				BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID), aCustomerId));
		disjunction.add(Restrictions.eq(resolvePropertyName(
				"cmg",
				BCcgEntityMetadata.CUSTOMER_MANDANT_GROUP_EO.CITROEN_CUSTOMER,
				BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID), aCustomerId));
		disjunction.add(Restrictions.eq(resolvePropertyName("dc", BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID), aCustomerId));

		criteria.add(disjunction);

		BCcCustomerMandantGroupEO customerMandantGroupEO = findUniqueByCriteria(BCcCustomerMandantGroupEO.class, false, criteria);
		return customerMandantGroupEO;
	}

	@Override
	public BCcCustomerMandantGroupEO insertCustomerMandantGroup(BCcCustomerMandantGroupEO aCustomerMandantGroupEO) {
		BCcCustomerMandantGroupEO customerMandantGroupEO = insertData(aCustomerMandantGroupEO, true);
		return customerMandantGroupEO;
	}

	@Override
	public void deleteCustomerMandantGroup(BCcCustomerMandantGroupEO aCustomerMandantGroupEO) {
		deleteData(aCustomerMandantGroupEO);
	}

	@Override
	public BCcCustomerOptInEmailEO getCustomerOptInEmail(BCcDataId aCustomerOptInEmailId, LockMode aLockMode) {
		BCcCustomerOptInEmailEO result = resolveData(BCcCustomerOptInEmailEO.class, aCustomerOptInEmailId, aLockMode);
		return result;
	}

	@Override
	public BCcCustomerOptInEmailEO insertCustomerOptInEmail(BCcCustomerOptInEmailEO aCustomerOptInEmailEO) {

		BCcCustomerOptInEmailEO customerOptInEmailEO = insertData(aCustomerOptInEmailEO, true);
		customerOptInEmailEO.getCustomer().getCustomerOptInEmailCollection().add(customerOptInEmailEO);
		return customerOptInEmailEO;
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

		BCcCustomerDocumentCriteriaBuilder criteriaBuilder = createCustomerDocumentCriteriaBuilder(aCustomerId, aIsInternal);

		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdCustomerDocumentItemOTO.class));

		List<BCiCustomerDocumentItemOTO> list = findByCriteria(criteria, aDataFilter);

		return list;
	}

	@Override
	public Long getCustomerDocumentItemCount(
			BCcDataId aCustomerId, Boolean aIsInternal, BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerDocumentCriteriaBuilder criteriaBuilder = createCustomerDocumentCriteriaBuilder(aCustomerId, aIsInternal);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		Long count = this.getCount(criteria);

		return count;
	}

	private BCcCustomerDocumentCriteriaBuilder createCustomerDocumentCriteriaBuilder(BCcDataId aCustomerId, Boolean aIsInternal) {
		return new BCcCustomerDocumentCriteriaBuilder(aCustomerId, aIsInternal);
	}

	/* Customer vehicle segment */

	@Override
	public BCcCustomerVehicleSegmentEO insertCustomerVehicleSegment(BCcCustomerVehicleSegmentEO aCustomerVehicleSegmentEO) {
		BCcCustomerVehicleSegmentEO customerVehicleSegmentEO = insertData(aCustomerVehicleSegmentEO, true);

		BCcCustomerEO customerEO = customerVehicleSegmentEO.getCustomer();
		customerEO.getCustomerVehicleSegmentCollection().add(customerVehicleSegmentEO);

		return customerVehicleSegmentEO;
	}

	@Override
	public void deleteCustomerVehicleSegment(BCcCustomerVehicleSegmentEO aCustomerVehicleSegmentEO) {
		BCcCustomerEO customerEO = aCustomerVehicleSegmentEO.getCustomer();
		customerEO.getCustomerVehicleSegmentCollection().remove(aCustomerVehicleSegmentEO);

		deleteData(aCustomerVehicleSegmentEO);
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

	/* Customer dealer access */

	@Override
	public BCcCustomerDealerAccessEO insertCustomerDealerAccess(BCcCustomerDealerAccessEO aCustomerDealerAccessEO) {
		BCcCustomerDealerAccessEO customerDealerAccessEO = insertData(aCustomerDealerAccessEO, true);

		BCcCustomerEO customerEO = customerDealerAccessEO.getCustomer();
		customerEO.getCustomerDealerAccessCollection().add(customerDealerAccessEO);

		return customerDealerAccessEO;
	}

	@Override
	public void deleteCustomerDealerAccess(BCcCustomerDealerAccessEO aCustomerDealerAccessEO) {
		BCcCustomerEO customerEO = aCustomerDealerAccessEO.getCustomer();
		customerEO.getCustomerDealerAccessCollection().remove(aCustomerDealerAccessEO);

		deleteData(aCustomerDealerAccessEO);
	}

	/* Customer person */

	@Override
	public BCcCustomerEO insertSlaveCustomer(BCcCustomerEO aCustomerEO, BCcCustomerEO aSlaveCustomerEO) {
		Collection<BCcCustomerEO> slaveCustomerCollection = aCustomerEO.getSlaveCustomerCollection();

		aSlaveCustomerEO.setMasterCustomer(aCustomerEO);
		slaveCustomerCollection.add(aSlaveCustomerEO);

		return aSlaveCustomerEO;
	}

	@Override
	public void deleteSlaveCustomer(BCcCustomerEO aSlaveCustomerEO) {
		BCcCustomerEO masterCustomerEO = aSlaveCustomerEO.getMasterCustomer();
		if (masterCustomerEO == null) {
			return;
		}

		Collection<BCcCustomerEO> slaveCustomerCollection = masterCustomerEO.getSlaveCustomerCollection();

		aSlaveCustomerEO.setMasterCustomer(null);
		slaveCustomerCollection.remove(aSlaveCustomerEO);
	}

	@Override
	public BCcCustomerPersonEO getCustomerPerson(BCcDataId aCustomerPersonId, LockMode aLockMode) {
		BCcCustomerPersonEO customerPersonEO = resolveData(BCcCustomerPersonEO.class, aCustomerPersonId, aLockMode);
		return customerPersonEO;
	}

	@Override
	public BCcCustomerPersonEO findCustomerPerson(BCcDataId aCustomerId, String aFirstName, String aLastName) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerPersonEO.class, "cp");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"cp",
						BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER,
						BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID),
				aCustomerId));
		criteria.add(Restrictions.eq(resolvePropertyName("cp", BCcgEntityMetadata.CUSTOMER_PERSON_EO.FIRST_NAME), aFirstName));
		criteria.add(Restrictions.eq(resolvePropertyName("cp", BCcgEntityMetadata.CUSTOMER_PERSON_EO.LAST_NAME), aLastName));

		List<BCcCustomerPersonEO> customerPersonList = findAll(criteria);
		if (customerPersonList.size() == 1) {
			return customerPersonList.get(0);
		}
		else {
			return null;
		}
	}

	@Override
	public BCcCustomerPersonEO findMainCustomerPerson(BCcDataId aCustomerId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerPersonEO.class, "cp");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"cp",
						BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER,
						BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID),
				aCustomerId));
		criteria.add(Restrictions.eq(resolvePropertyName("cp", BCcgEntityMetadata.CUSTOMER_PERSON_EO.IS_MAIN), true));

		BCcCustomerPersonEO customerPersonEO = findUniqueByCriteria(BCcCustomerPersonEO.class, false, criteria);
		return customerPersonEO;
	}

	@Override
	public boolean resolveIsCustomerPersonReferenced(BCcDataId aCustomerPersonId) {
		boolean referenced = BCsCommonDaoUtils.resolveIsDataReferenced(new Class<?>[] {
				BCcContactParticipantEO.class, BCcCustomerSelectionMemberEO.class
		}, new String[] {
				BCcgEntityMetadata.CONTACT_PARTICIPANT_EO.CUSTOMER_PERSON, BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_EO.CUSTOMER_PERSON
		}, BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER_PERSON_ID, aCustomerPersonId, getHibernateTemplate());

		return referenced;
	}

	@Override
	public BCcCustomerPersonEO insertCustomerPerson(
			BCcCustomerPersonEO aCustomerPersonEO,
			BCcConsentToPersonalDataProcessingEO aConsentToPersonalDataProcessingEO) {
		BCcCustomerPersonEO customerPersonEO = insertData(aCustomerPersonEO, true);

		BCcCustomerEO customerEO = customerPersonEO.getCustomer();
		customerEO.getCustomerPersonCollection().add(customerPersonEO);

		if (aConsentToPersonalDataProcessingEO != null) {
			insertConsentToPersonalDataProcessing(customerPersonEO, aConsentToPersonalDataProcessingEO);
		}

		updateMainCustomerPerson(customerPersonEO);

		return customerPersonEO;
	}

	@Override
	public void updateCustomerPerson(
			BCcCustomerPersonEO aCustomerPersonEO,
			BCcConsentToPersonalDataProcessingEO aConsentToPersonalDataProcessingEO) {

		updateData(aCustomerPersonEO);

		if (aConsentToPersonalDataProcessingEO != null) {
			insertConsentToPersonalDataProcessing(aCustomerPersonEO, aConsentToPersonalDataProcessingEO);
		}

		updateMainCustomerPerson(aCustomerPersonEO);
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

		deleteData(aCustomerPersonEO);
	}

	/**
	 * Updates main customer person
	 *
	 * @param aCustomerPersonEO Customer person
	 */
	private void updateMainCustomerPerson(BCcCustomerPersonEO aCustomerPersonEO) {
		if (!aCustomerPersonEO.isMain()) {
			return;
		}

		BCcCustomerEO customerEO = aCustomerPersonEO.getCustomer();
		Collection<BCcCustomerPersonEO> customerPersonCollection = customerEO.getCustomerPersonCollection();

		for (BCcCustomerPersonEO customerPersonEO : customerPersonCollection) {
			if (!BCsObjectUtils.objectsEqual(customerPersonEO, aCustomerPersonEO)) {
				customerPersonEO.setMain(false);
			}
		}
	}

	@Override
	public List<BCcCustomerPersonEO> resolveCustomerPersonList(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCnCustomerType[] aCustomerTypes,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			BCcDataId[] aCustomerBranchIds,
			BCcDataId[] aCustomerInterestIds,
			BCcDataId[] aCustomerPersonInterestIds,
			BCcDataId[] aCustomerPersonResponsibleUserIds,
			Boolean aIsMainCustomerPerson,
			Boolean aIsPhoneNotAllowed,
			Boolean aIsMobileNotAllowed,
			Boolean aIsPostNotAllowed,
			Boolean aIsEmailNotAllowed,
			String[] aZipCodes,
			String aSearchPattern) {

		if (aDealerIds != null && aDealerIds.length == 0) {
			return Collections.emptyList();
		}

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerPersonEO.class, "cp");
		criteria.createAlias(resolvePropertyName("cp", BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER), "c");

		appendCustomerPersonListConditions(
				criteria,
				"cp",
				"c",
				aMandantId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				aCustomerTypes,
				aResponsibleSalesAreaKamUserIds,
				aCustomerBranchIds,
				aCustomerInterestIds,
				aCustomerPersonInterestIds,
				aCustomerPersonResponsibleUserIds,
				aIsMainCustomerPerson,
				aIsPhoneNotAllowed,
				aIsMobileNotAllowed,
				aIsPostNotAllowed,
				aIsEmailNotAllowed,
				aZipCodes,
				aSearchPattern);

		criteria.addOrder(Order.asc(resolvePropertyName("cp", BCcgEntityMetadata.CUSTOMER_PERSON_EO.LAST_NAME)));
		criteria.addOrder(Order.asc(resolvePropertyName("cp", BCcgEntityMetadata.CUSTOMER_PERSON_EO.FIRST_NAME)));
		criteria.addOrder(Order.asc(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_NAME)));

		List<BCcCustomerPersonEO> recordList = findAll(criteria);
		return recordList;
	}

	@Override
	public Long countCustomerPersons(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCnCustomerType[] aCustomerTypes,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			BCcDataId[] aCustomerBranchIds,
			BCcDataId[] aCustomerInterestIds,
			BCcDataId[] aCustomerPersonInterestIds,
			BCcDataId[] aCustomerPersonResponsibleUserIds,
			Boolean aIsMainCustomerPerson,
			Boolean aIsPhoneNotAllowed,
			Boolean aIsMobileNotAllowed,
			Boolean aIsPostNotAllowed,
			Boolean aIsEmailNotAllowed,
			String[] aZipCodes,
			String aSearchPattern) {

		if (aDealerIds != null && aDealerIds.length == 0) {
			return 0L;
		}

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerPersonEO.class, "cp");
		criteria.createAlias(resolvePropertyName("cp", BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER), "c");

		appendCustomerPersonListConditions(
				criteria,
				"cp",
				"c",
				aMandantId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				aCustomerTypes,
				aResponsibleSalesAreaKamUserIds,
				aCustomerBranchIds,
				aCustomerInterestIds,
				aCustomerPersonInterestIds,
				aCustomerPersonResponsibleUserIds,
				aIsMainCustomerPerson,
				aIsPhoneNotAllowed,
				aIsMobileNotAllowed,
				aIsPostNotAllowed,
				aIsEmailNotAllowed,
				aZipCodes,
				aSearchPattern);

		Long count = getCount(criteria);
		return count;
	}

	private void appendCustomerPersonListConditions(
			DetachedCriteria aCriteria,
			String aCustomerPersonAlias,
			String aCustomerAlias,
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCnCustomerType[] aCustomerTypes,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			BCcDataId[] aCustomerBranchIds,
			BCcDataId[] aCustomerInterestIds,
			BCcDataId[] aCustomerPersonInterestIds,
			BCcDataId[] aCustomerPersonResponsibleUserIds,
			Boolean aIsMainCustomerPerson,
			Boolean aIsPhoneNotAllowed,
			Boolean aIsMobileNotAllowed,
			Boolean aIsPostNotAllowed,
			Boolean aIsEmailNotAllowed,
			String[] aZipCodes,
			String aSearchPattern) {

		aCriteria.createAlias(
				resolvePropertyName("cp", BCcgEntityMetadata.CUSTOMER_PERSON_EO.LAST_CONSENT_TO_PERSONAL_DATA_PROCESSING),
				"cpdp",
				JoinType.LEFT_OUTER_JOIN);

		appendCustomerListConditions(
				aCriteria,
				aCustomerAlias,
				aMandantId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				aCustomerTypes,
				null,
				aResponsibleSalesAreaKamUserIds,
				null,
				null,
				aCustomerBranchIds,
				aCustomerInterestIds,
				null,
				null,
				null,
				null);

		if ((aCustomerPersonInterestIds != null) && (aCustomerPersonInterestIds.length > 0)) {
			DetachedCriteria customerPersonInterestCriteria = DetachedCriteria.forClass(BCcCustomerPersonInterestEO.class, "cpi");

			customerPersonInterestCriteria.setProjection(Projections.id());

			customerPersonInterestCriteria.add(Restrictions.eqProperty(
					resolvePropertyName(
							"cpi",
							BCcgEntityMetadata.CUSTOMER_PERSON_INTEREST_EO.CUSTOMER_PERSON,
							BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER_PERSON_ID),
					resolvePropertyName(aCustomerPersonAlias, BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER_PERSON_ID)));
			customerPersonInterestCriteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName(
							"cpi",
							BCcgEntityMetadata.CUSTOMER_PERSON_INTEREST_EO.CUSTOMER_INTEREST,
							BCcgEntityMetadata.CUSTOMER_INTEREST_EO.CUSTOMER_INTEREST_ID),
					aCustomerPersonInterestIds));

			aCriteria.add(Subqueries.exists(customerPersonInterestCriteria));
		}

		if ((aCustomerPersonResponsibleUserIds != null) && (aCustomerPersonResponsibleUserIds.length > 0)) {

			DetachedCriteria customerPersonResponsiblePersonCriteria = DetachedCriteria.forClass(
					BCcCustomerPersonResponsiblePersonEO.class,
					"cprp");

			customerPersonResponsiblePersonCriteria.setProjection(Projections.id());

			customerPersonResponsiblePersonCriteria.add(Restrictions.eqProperty(
					resolvePropertyName(
							"cprp",
							BCcgEntityMetadata.CUSTOMER_PERSON_RESPONSIBLE_PERSON_EO.CUSTOMER_PERSON,
							BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER_PERSON_ID),
					resolvePropertyName(aCustomerPersonAlias, BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER_PERSON_ID)));
			customerPersonResponsiblePersonCriteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName("cprp", BCcgEntityMetadata.CUSTOMER_PERSON_RESPONSIBLE_PERSON_EO.USER, BCcgEntityMetadata.USER_EO.USER_ID),
					aCustomerPersonResponsibleUserIds));

			aCriteria.add(Subqueries.exists(customerPersonResponsiblePersonCriteria));
		}

		if (aIsMainCustomerPerson != null) {
			aCriteria.add(Restrictions.eq(resolvePropertyName("cp", BCcgEntityMetadata.CUSTOMER_PERSON_EO.IS_MAIN), aIsMainCustomerPerson));
		}

		if (aIsPhoneNotAllowed != null) {
			Disjunction disjunction = Restrictions.disjunction();
			disjunction.add(Restrictions.eq(
					resolvePropertyName("cpdp", BCcgEntityMetadata.CONSENT_TO_PERSONAL_DATA_PROCESSING_EO.PHONE_NOT_ALLOWED),
					aIsPhoneNotAllowed));
			if (Boolean.TRUE.equals(aIsPhoneNotAllowed)) {
				disjunction.add(Restrictions.isNull(resolvePropertyName(
						"cpdp",
						BCcgEntityMetadata.CONSENT_TO_PERSONAL_DATA_PROCESSING_EO.CONSENT_TO_PERSONAL_DATA_PROCESSING_ID)));
			}
			aCriteria.add(disjunction);
		}

		if (aIsMobileNotAllowed != null) {
			Disjunction disjunction = Restrictions.disjunction();
			disjunction.add(Restrictions.eq(
					resolvePropertyName("cpdp", BCcgEntityMetadata.CONSENT_TO_PERSONAL_DATA_PROCESSING_EO.MOBILE_NOT_ALLOWED),
					aIsMobileNotAllowed));
			if (Boolean.TRUE.equals(aIsMobileNotAllowed)) {
				disjunction.add(Restrictions.isNull(resolvePropertyName(
						"cpdp",
						BCcgEntityMetadata.CONSENT_TO_PERSONAL_DATA_PROCESSING_EO.CONSENT_TO_PERSONAL_DATA_PROCESSING_ID)));
			}
			aCriteria.add(disjunction);
		}

		if (aIsPostNotAllowed != null) {
			Disjunction disjunction = Restrictions.disjunction();
			disjunction.add(Restrictions.eq(
					resolvePropertyName("cpdp", BCcgEntityMetadata.CONSENT_TO_PERSONAL_DATA_PROCESSING_EO.POST_NOT_ALLOWED),
					aIsPostNotAllowed));
			if (Boolean.TRUE.equals(aIsPostNotAllowed)) {
				disjunction.add(Restrictions.isNull(resolvePropertyName(
						"cpdp",
						BCcgEntityMetadata.CONSENT_TO_PERSONAL_DATA_PROCESSING_EO.CONSENT_TO_PERSONAL_DATA_PROCESSING_ID)));
			}
			aCriteria.add(disjunction);
		}

		if (aIsEmailNotAllowed != null) {
			Disjunction disjunction = Restrictions.disjunction();
			disjunction.add(Restrictions.eq(
					resolvePropertyName("cpdp", BCcgEntityMetadata.CONSENT_TO_PERSONAL_DATA_PROCESSING_EO.EMAIL_NOT_ALLOWED),
					aIsEmailNotAllowed));
			if (Boolean.TRUE.equals(aIsEmailNotAllowed)) {
				disjunction.add(Restrictions.isNull(resolvePropertyName(
						"cpdp",
						BCcgEntityMetadata.CONSENT_TO_PERSONAL_DATA_PROCESSING_EO.CONSENT_TO_PERSONAL_DATA_PROCESSING_ID)));
			}
			aCriteria.add(disjunction);
		}

		if ((aZipCodes != null) && (aZipCodes.length > 0)) {

			Disjunction disjunction = Restrictions.disjunction();
			for (String zipCode : aZipCodes) {
				disjunction.add(Restrictions.ilike(
						resolvePropertyName(aCustomerPersonAlias, BCcgEntityMetadata.CUSTOMER_PERSON_EO.ZIP),
						zipCode,
						MatchMode.START));
			}

			aCriteria.add(disjunction);
		}

		if ((aSearchPattern != null) && (aSearchPattern.length() > 0)) {
			Disjunction disjunction = Restrictions.disjunction();
			disjunction.add(Restrictions.ilike(
					resolvePropertyName(aCustomerPersonAlias, BCcgEntityMetadata.CUSTOMER_PERSON_EO.FIRST_NAME),
					aSearchPattern,
					MatchMode.START));
			disjunction.add(Restrictions.ilike(
					resolvePropertyName(aCustomerPersonAlias, BCcgEntityMetadata.CUSTOMER_PERSON_EO.LAST_NAME),
					aSearchPattern,
					MatchMode.START));
			disjunction.add(Restrictions.ilike(
					resolvePropertyName(aCustomerAlias, BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_NAME),
					aSearchPattern,
					MatchMode.ANYWHERE));

			aCriteria.add(disjunction);
		}

	}

	@Override
	public List<BCiCustomerPersonItemOTO> getCustomerPersonItemList(BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerPersonCriteriaBuilder criteriaBuilder = createCustomerPersonCriteriaBuilder(aCustomerId);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);

		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdCustomerPersonItemOTO.class));

		List<BCiCustomerPersonItemOTO> list = findByCriteria(criteria, aDataFilter);

		return list;
	}

	@Override
	public Long getCustomerPersonItemCount(BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerPersonCriteriaBuilder criteriaBuilder = createCustomerPersonCriteriaBuilder(aCustomerId);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		Long count = this.getCount(criteria);

		return count;
	}

	private BCcCustomerPersonCriteriaBuilder createCustomerPersonCriteriaBuilder(BCcDataId aCustomerId) {
		return new BCcCustomerPersonCriteriaBuilder(aCustomerId);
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

	/* Customer user */

	@Override
	public BCcCustomerUserEO getCustomerUser(BCcDataId aCustomerUserId, LockMode aLockMode) {
		BCcCustomerUserEO customerUserEO = resolveData(BCcCustomerUserEO.class, aCustomerUserId, aLockMode);
		return customerUserEO;
	}

	@Override
	public BCcCustomerUserEO findCustomerUser(BCcDataId aCustomerId, BCcDataId aUserId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerUserEO.class, "cu");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"cu",
						BCcgEntityMetadata.CUSTOMER_USER_EO.CUSTOMER,
						BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID),
				aCustomerId));

		criteria.add(Restrictions.eq(
				resolvePropertyName("cu", BCcgEntityMetadata.CUSTOMER_USER_EO.USER, BCcgEntityMetadata.USER_EO.USER_ID),
				aUserId));

		BCcCustomerUserEO customerUserEO = findUniqueByCriteria(BCcCustomerUserEO.class, false, criteria);
		return customerUserEO;
	}

	@Override
	public BCcCustomerUserEO findCustomerUser(
			BCcDataId aCustomerId,
			BCnPasswordEncryptionType aPasswordEncryptionType,
			String aUserPassword) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerUserEO.class, "cu");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"cu",
						BCcgEntityMetadata.CUSTOMER_USER_EO.CUSTOMER,
						BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID),
				aCustomerId));

		criteria.createAlias(resolvePropertyName("cu", BCcgEntityMetadata.CUSTOMER_USER_EO.USER), "u");
		criteria.add(Restrictions.eq(resolvePropertyName("u", BCcgEntityMetadata.USER_EO.PASSWORD), aUserPassword));
		criteria.add(Restrictions.eq(resolvePropertyName("u", BCcgEntityMetadata.USER_EO.PASSWORD_ENCRYPTION_TYPE), aPasswordEncryptionType));

		BCcCustomerUserEO customerUserEO = findUniqueByCriteria(BCcCustomerUserEO.class, false, criteria);
		return customerUserEO;
	}

	@Override
	public List<BCcCustomerUserEO> getCustomerUserList(
			BCcDataId aCustomerId, Collection<BCnPasswordEncryptionType> aPasswordEncryptionTypeCollection, String aUserPassword) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerUserEO.class, "cu");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"cu",
						BCcgEntityMetadata.CUSTOMER_USER_EO.CUSTOMER,
						BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID),
				aCustomerId));

		criteria.createAlias(resolvePropertyName("cu", BCcgEntityMetadata.CUSTOMER_USER_EO.USER), "u");
		criteria.add(Restrictions.eq(resolvePropertyName("u", BCcgEntityMetadata.USER_EO.PASSWORD), aUserPassword));

		criteria.add(BCsRestrictions.createInCriterion(
				resolvePropertyName("u", BCcgEntityMetadata.USER_EO.PASSWORD_ENCRYPTION_TYPE),
				aPasswordEncryptionTypeCollection,
				false));

		List<BCcCustomerUserEO> customerUserList = findAll(criteria);
		return customerUserList;
	}

	@Override
	public BCcCustomerUserEO insertCustomerUser(BCcCustomerUserEO aCustomerUserEO) {
		BCcCustomerUserEO customerUserEO = insertData(aCustomerUserEO, true);

		BCcCustomerEO customerEO = customerUserEO.getCustomer();
		customerEO.getCustomerUserCollection().add(customerUserEO);

		return customerUserEO;
	}

	@Override
	public void deleteCustomerUser(BCcCustomerUserEO aCustomerUserEO) {
		BCcCustomerEO customerEO = aCustomerUserEO.getCustomer();
		customerEO.getCustomerUserCollection().remove(aCustomerUserEO);

		deleteData(aCustomerUserEO);
	}

	@Override
	public List<BCcCustomerUserEO> resolveCustomerUserList(BCcDataId aMandantId, BCcDataId aUserId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerUserEO.class, "cu");

		if (aMandantId != null) {
			criteria.createAlias(resolvePropertyName("cu", BCcgEntityMetadata.CUSTOMER_USER_EO.CUSTOMER), "c");
			criteria.createAlias(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.DEALER), "d");

			criteria.add(Restrictions.eq(
					resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.MANDANT, BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}
		if (aUserId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName("cu", BCcgEntityMetadata.CUSTOMER_USER_EO.USER, BCcgEntityMetadata.USER_EO.USER_ID),
					aUserId));
		}

		List<BCcCustomerUserEO> customerUserList = findAll(criteria);
		return customerUserList;
	}

	@Override
	public List<BCcCustomerUserEO> getCustomerUserList(
			BCcDataId aMandantId,
			Boolean aIsConsentToPersonDataProcessingGiven,
			Date aPasswordSentAtEndDate,
			Boolean aIsPasswordSent) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerUserEO.class, "cu");

		if (aMandantId != null) {
			criteria.createAlias(resolvePropertyName("cu", BCcgEntityMetadata.CUSTOMER_USER_EO.CUSTOMER), "u");
			criteria.createAlias(resolvePropertyName("u", BCcgEntityMetadata.CUSTOMER_EO.DEALER), "d");

			criteria.add(Restrictions.eq(
					resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.MANDANT, BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		if (aIsConsentToPersonDataProcessingGiven != null) {
			criteria.add(Restrictions.eq(resolvePropertyName(
					"cu",
					BCcgEntityMetadata.CUSTOMER_USER_EO.IS_CONSENT_TO_PERSON_DATA_PROCESSING_GIVEN), aIsConsentToPersonDataProcessingGiven));
		}

		if (aPasswordSentAtEndDate != null) {

			Disjunction disjunction = Restrictions.disjunction();

			disjunction.add(Restrictions.conjunction(
					Restrictions.isNotNull(resolvePropertyName(
							"cu",
							BCcgEntityMetadata.CUSTOMER_USER_EO.PASSWORD_SENT_AT)),
					Restrictions.le(resolvePropertyName("cu", BCcgEntityMetadata.CUSTOMER_USER_EO.PASSWORD_SENT_AT), aPasswordSentAtEndDate)));

			disjunction.add(Restrictions.conjunction(
					Restrictions.isNull(resolvePropertyName(
							"cu",
							BCcgEntityMetadata.CUSTOMER_USER_EO.PASSWORD_SENT_AT)),
					Restrictions.le(resolvePropertyName("cu", BCcgEntityMetadata.CUSTOMER_USER_EO.CHANGE_DATE), aPasswordSentAtEndDate)));

			criteria.add(disjunction);
		}

		if (aIsPasswordSent != null) {
			if (aIsPasswordSent) {
				criteria.add(Restrictions.isNotNull(resolvePropertyName("cu", BCcgEntityMetadata.CUSTOMER_USER_EO.PASSWORD_SENT_AT)));
			}
			else {
				criteria.add(Restrictions.isNull(resolvePropertyName("cu", BCcgEntityMetadata.CUSTOMER_USER_EO.PASSWORD_SENT_AT)));
			}

		}

		List<BCcCustomerUserEO> list = findAll(criteria);

		return list;
	}

	@Override
	public List<BCiCustomerUserItemOTO> getCustomerUserItemList(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerUserForGridCriteriaBuilder criteriaBuilder = createCustomerUserForGridCriteriaBuilder(
				aMandantId,
				aCustomerId);

		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdCustomerUserItemOTO.class));

		List<BCiCustomerUserItemOTO> list = findByCriteria(criteria, aDataFilter);

		return list;
	}

	@Override
	public Long getCustomerUserCount(
			BCcDataId aMandantId, BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerUserForGridCriteriaBuilder criteriaBuilder = createCustomerUserForGridCriteriaBuilder(
				aMandantId,
				aCustomerId);

		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);
		Long count = this.getCount(criteria);

		return count;
	}

	private BCcCustomerUserForGridCriteriaBuilder createCustomerUserForGridCriteriaBuilder(BCcDataId aMandantId, BCcDataId aCustomerId) {
		BCcCustomerUserForGridCriteriaBuilder criteriaBuilder = new BCcCustomerUserForGridCriteriaBuilder(
				aMandantId,
				aCustomerId);
		return criteriaBuilder;
	}

	@Override
	public BCcCustomerContractTypeEO getCustomerContractType(BCcDataId aCustomerContractTypeId) {
		BCcCustomerContractTypeEO customerContractTypeEO = resolveData(BCcCustomerContractTypeEO.class, aCustomerContractTypeId, LockMode.NONE);
		return customerContractTypeEO;
	}

	@Override
	public BCcCustomerContractTypeEO findCustomerContractType(BCcDataId aMandantId, String aContractTypeName) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerContractTypeEO.class, "cct");

		criteria.createAlias(resolvePropertyName("cct", BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_EO.CUSTOMER_CONTRACT_TYPE_GROUP), "cctg");
		criteria.add(Restrictions.eq(resolvePropertyName(
				"cctg",
				BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_GROUP_EO.MANDANT,
				BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));

		criteria.add(Restrictions.eq(
				resolvePropertyName("cct", BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_EO.CUSTOMER_CONTRACT_TYPE_NAME),
				aContractTypeName));

		BCcCustomerContractTypeEO result = findUniqueByCriteria(BCcCustomerContractTypeEO.class, false, criteria);
		return result;
	}

	@Override
	public List<BCcCustomerContractTypeEO> getCustomerContractTypeList(Collection<BCcDataId> aContractTypeIdCollection) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerContractTypeEO.class, "cct");

		if (aContractTypeIdCollection != null && !aContractTypeIdCollection.isEmpty()) {
			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName("cct", BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_EO.CUSTOMER_CONTRACT_TYPE_ID),
					aContractTypeIdCollection));
		}

		List<BCcCustomerContractTypeEO> customerContractTypeList = findAll(criteria);
		return customerContractTypeList;
	}

	@Override
	public List<BCcCustomerContractTypeEO> getCustomerContractTypeList(
			BCcDataId aMandantId,
			BCnUserRole aUserRole,
			Date aCustomerContractConditionReferenceDate,
			Boolean aActive,
			Boolean aForMandantCustomer,
			Boolean aForNonMandantCustomer) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerContractTypeEO.class, "cct");
		criteria.createAlias(resolvePropertyName("cct", BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_EO.CUSTOMER_CONTRACT_TYPE_GROUP), "cctg");

		criteria.add(Restrictions.eq(resolvePropertyName(
				"cctg",
				BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_GROUP_EO.MANDANT,
				BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));
		if (aUserRole != null) {
			DetachedCriteria userRoleCriteria = DetachedCriteria.forClass(BCcCustomerContractTypeUserRoleEO.class, "ur");
			userRoleCriteria.createAlias(
					resolvePropertyName("ur", BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_USER_ROLE_EO.USER_ROLE_DEFINITION),
					"urd");

			userRoleCriteria.setProjection(Projections.id());
			userRoleCriteria.add(Restrictions.eqProperty(
					resolvePropertyName(
							"ur",
							BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_USER_ROLE_EO.CUSTOMER_CONTRACT_TYPE,
							BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_EO.CUSTOMER_CONTRACT_TYPE_ID),
					resolvePropertyName("cct", BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_EO.CUSTOMER_CONTRACT_TYPE_ID)));
			userRoleCriteria.add(Restrictions.eq(resolvePropertyName("urd", BCcgEntityMetadata.USER_ROLE_DEFINITION_EO.USER_ROLE), aUserRole));

			DetachedCriteria noUserRoleCriteria = DetachedCriteria.forClass(BCcCustomerContractTypeUserRoleEO.class, "ur");

			noUserRoleCriteria.setProjection(Projections.id());
			noUserRoleCriteria.add(Restrictions.eqProperty(
					resolvePropertyName(
							"ur",
							BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_USER_ROLE_EO.CUSTOMER_CONTRACT_TYPE,
							BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_EO.CUSTOMER_CONTRACT_TYPE_ID),
					resolvePropertyName("cct", BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_EO.CUSTOMER_CONTRACT_TYPE_ID)));

			criteria.add(Restrictions.or(Subqueries.notExists(noUserRoleCriteria), Subqueries.exists(userRoleCriteria)));
		}

		if (aCustomerContractConditionReferenceDate != null) {

			DetachedCriteria customerContractConditionCriteria = DetachedCriteria.forClass(BCcCustomerContractConditionEO.class, "ccc");

			customerContractConditionCriteria.add(Restrictions.eqProperty(
					resolvePropertyName(
							"ccc",
							BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.CUSTOMER_CONTRACT_TYPE,
							BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_EO.CUSTOMER_CONTRACT_TYPE_ID),
					resolvePropertyName("cct", BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_EO.CUSTOMER_CONTRACT_TYPE_ID)));

			customerContractConditionCriteria.add(Restrictions.le(
					resolvePropertyName("ccc", BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.VALID_SINCE),
					aCustomerContractConditionReferenceDate));
			customerContractConditionCriteria.add(Restrictions.ge(
					resolvePropertyName("ccc", BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.VALID_UNTIL),
					aCustomerContractConditionReferenceDate));

			customerContractConditionCriteria.setProjection(Projections.id());
			criteria.add(Subqueries.exists(customerContractConditionCriteria));
		}

		if (aActive != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("cct", BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_EO.ACTIVE), aActive));
		}

		if (aForMandantCustomer != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName("cct", BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_EO.FOR_MANDANT_CUSTOMER),
					aForMandantCustomer));
		}
		if (aForNonMandantCustomer != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName("cct", BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_EO.FOR_NON_MANDANT_CUSTOMER),
					aForNonMandantCustomer));
		}

		criteria.addOrder(Order.asc(resolvePropertyName(
				"cctg",
				BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_GROUP_EO.CUSTOMER_CONTRACT_TYPE_GROUP_NAME)));
		criteria.addOrder(Order.asc(resolvePropertyName("cct", BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_EO.CUSTOMER_CONTRACT_TYPE_NAME)));

		List<BCcCustomerContractTypeEO> customerContractTypeList = findAll(criteria);
		return customerContractTypeList;
	}

	@Override
	public BCcCustomerContractConditionEO getCustomerContractCondition(
			BCcDataId aCustomerContractConditionId,
			LockMode aLockMode) {
		BCcCustomerContractConditionEO customerContractConditionEO = resolveData(
				BCcCustomerContractConditionEO.class,
				aCustomerContractConditionId,
				aLockMode);
		return customerContractConditionEO;
	}

	@Override
	public BCcCustomerContractConditionEO findCustomerContractCondition(
			BCcDataId aCustomerContractTypeId,
			Date aCustomerContractConditionReferenceDate) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerContractConditionEO.class, "ccc");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ccc",
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.CUSTOMER_CONTRACT_TYPE,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_EO.CUSTOMER_CONTRACT_TYPE_ID),
				aCustomerContractTypeId));

		criteria.add(Restrictions.le(
				resolvePropertyName("ccc", BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.VALID_SINCE),
				aCustomerContractConditionReferenceDate));
		criteria.add(Restrictions.ge(
				resolvePropertyName("ccc", BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.VALID_UNTIL),
				aCustomerContractConditionReferenceDate));

		BCcCustomerContractConditionEO customerContractConditionEO = findUniqueByCriteria(
				BCcCustomerContractConditionEO.class,
				false,
				criteria);
		return customerContractConditionEO;
	}

	@Override
	public BCcCustomerContractConditionEO findLastCustomerContractCondition(BCcDataId aCustomerContractTypeId) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerContractConditionEO.class, "ccc");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ccc",
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.CUSTOMER_CONTRACT_TYPE,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_EO.CUSTOMER_CONTRACT_TYPE_ID),
				aCustomerContractTypeId));

		criteria.addOrder(Order.desc(resolvePropertyName("ccc", BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.VALID_SINCE)));
		criteria.getExecutableCriteria(currentSession()).setMaxResults(1);

		BCcCustomerContractConditionEO result = findUniqueByCriteria(BCcCustomerContractConditionEO.class, false, criteria);
		return result;
	}

	@Override
	public List<BCcCustomerContractConditionEO> resolveCustomerContractConditionList(
			BCcDataId aCustomerContractTypeId,
			Date aCustomerContractValidSinceStartDate,
			Date aCustomerContractValidSinceEndDate,
			BCcDataId aCarModelSetId,
			BCcDataId aCarModelId) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerContractConditionEO.class, "ccc");

		if (aCustomerContractTypeId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							"ccc",
							BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.CUSTOMER_CONTRACT_TYPE,
							BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_EO.CUSTOMER_CONTRACT_TYPE_ID),
					aCustomerContractTypeId));
		}

		if (aCustomerContractValidSinceStartDate != null) {
			criteria.add(Restrictions.ge(
					resolvePropertyName("ccc", BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.VALID_UNTIL),
					aCustomerContractValidSinceStartDate));
		}
		if (aCustomerContractValidSinceEndDate != null) {
			criteria.add(Restrictions.le(
					resolvePropertyName("ccc", BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.VALID_SINCE),
					aCustomerContractValidSinceEndDate));
		}

		if (aCarModelSetId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							"ccc",
							BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.CAR_MODEL_SET,
							BCcgEntityMetadata.CAR_MODEL_SET_EO.CAR_MODEL_SET_ID),
					aCarModelSetId));
		}

		if (aCarModelId != null) {
			criteria.createAlias(resolvePropertyName(
					"ccc",
					BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_COLLECTION), "ccccm");
			criteria.add(Restrictions.eq(resolvePropertyName(
					"ccccm",
					BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_EO.CAR_MODEL,
					BCcgEntityMetadata.CAR_MODEL_EO.CAR_MODEL_ID), aCarModelId));

		}
		criteria.addOrder(Order.asc(resolvePropertyName("ccc", BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.VALID_SINCE)));

		List<BCcCustomerContractConditionEO> customerContractConditionList = findAll(criteria);
		return customerContractConditionList;
	}

	@Override
	public BCcCustomerContractConditionEO insertCustomerContractCondition(BCcCustomerContractConditionEO aCustomerContractConditionEO) {

		BCcCustomerContractConditionEO insertedRecord = insertData(aCustomerContractConditionEO, true);

		return insertedRecord;
	}

	@Override
	public List<BCiCustomerContractConditionItemOTO> getCustomerContractConditionItemList(
			BCcDataId aMandantId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerContractConditionForGridCriteriaBuilder criteriaBuilder = createCustomerContractConditionForGridCriteriaBuilder(aMandantId);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdCustomerContractConditionItemOTO.class));

		List<BCiCustomerContractConditionItemOTO> list = findByCriteria(criteria, aDataFilter);

		return list;
	}

	@Override
	public Long getCustomerContractConditionItemCount(BCcDataId aMandantId, BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerContractConditionForGridCriteriaBuilder criteriaBuilder = createCustomerContractConditionForGridCriteriaBuilder(aMandantId);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		Long count = this.getCount(criteria);

		return count;
	}

	private BCcCustomerContractConditionForGridCriteriaBuilder createCustomerContractConditionForGridCriteriaBuilder(BCcDataId aMandantId) {
		BCcCustomerContractConditionForGridCriteriaBuilder criteriaBuilder = new BCcCustomerContractConditionForGridCriteriaBuilder(aMandantId);

		return criteriaBuilder;
	}

	@Override
	public BCcCustomerContractConditionCarModelEO getCustomerContractConditionCarModel(BCcDataId aCustomerContractConditionCarModelId) {
		BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = resolveData(
				BCcCustomerContractConditionCarModelEO.class,
				aCustomerContractConditionCarModelId,
				LockMode.NONE);
		return customerContractConditionCarModelEO;
	}

	@Override
	public BCcCustomerContractConditionCarModelEO findCustomerContractConditionCarModel(
			BCcDataId aCustomerContractConditionId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCarModelId) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerContractConditionCarModelEO.class, "ccccm");

		criteria.createAlias(
				resolvePropertyName("ccccm", BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_EO.CUSTOMER_CONTRACT_PERIOD),
				"ccp",
				JoinType.LEFT_OUTER_JOIN);

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ccccm",
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_EO.CUSTOMER_CONTRACT_CONDITION,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.CUSTOMER_CONTRACT_CONDITION_ID),
				aCustomerContractConditionId));

		Disjunction customerContractPeriodCondition = Restrictions.disjunction();
		customerContractPeriodCondition.add(Restrictions.isNull(resolvePropertyName(
				"ccp",
				BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT_PERIOD_ID)));

		if (aCustomerContractPeriodId != null) {
			customerContractPeriodCondition.add(Restrictions.eq(
					resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT_PERIOD_ID),
					aCustomerContractPeriodId));
		}
		criteria.add(customerContractPeriodCondition);

		criteria.add(Restrictions.eq(resolvePropertyName(
				"ccccm",
				BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_EO.CAR_MODEL,
				BCcgEntityMetadata.CAR_MODEL_EO.CAR_MODEL_ID), aCarModelId));

		BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = findUniqueByCriteria(
				BCcCustomerContractConditionCarModelEO.class,
				false,
				criteria);
		return customerContractConditionCarModelEO;
	}

	@Override
	public BCcCustomerContractConditionCarModelEO insertCustomerContractConditionCarModel(
			BCcCustomerContractConditionCarModelEO aCustomerContractConditionCarModelEO) {

		BCcCustomerContractConditionCarModelEO result = insertData(aCustomerContractConditionCarModelEO, true);
		result.getCustomerContractCondition().getCustomerContractConditionCarModelCollection().add(result);

		return result;
	}

	@Override
	public void deleteCustomerContractConditionCarModel(BCcCustomerContractConditionCarModelEO aCustomerContractConditionCarModelEO) {
		BCcCustomerContractConditionEO customerContractConditionEO = aCustomerContractConditionCarModelEO.getCustomerContractCondition();

		customerContractConditionEO.getCustomerContractConditionCarModelCollection().remove(aCustomerContractConditionCarModelEO);

		deleteData(aCustomerContractConditionCarModelEO);
	}

	@Override
	public List<BCcCustomerContractConditionCarModelEO> getCustomerContractConditionCarModelList(
			BCcDataId aCustomerContractConditionId,
			BCcDataId aCustomerContractPeriodId,
			Collection<BCcDataId> aExcludedCustomerContractConditionCarModelIdCollection, BCnCarModelAttributeState aCarModelAttributeState,
			Boolean aSignificant,
			String aSearchPattern) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerContractConditionCarModelEO.class, "ccccm");

		if (aCustomerContractConditionId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							"ccccm",
							BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_EO.CUSTOMER_CONTRACT_CONDITION,
							BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.CUSTOMER_CONTRACT_CONDITION_ID),
					aCustomerContractConditionId));
		}

		if (aCustomerContractPeriodId != null) {
			criteria.createAlias(
					resolvePropertyName("ccccm", BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_EO.CUSTOMER_CONTRACT_PERIOD),
					"ccp",
					JoinType.LEFT_OUTER_JOIN);

			Disjunction customerContractPeriodCondition = Restrictions.disjunction();

			customerContractPeriodCondition.add(Restrictions.isNull(resolvePropertyName(
					"ccp",
					BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT_PERIOD_ID)));
			customerContractPeriodCondition.add(Restrictions.eq(resolvePropertyName(
					"ccp",
					BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT_PERIOD_ID), aCustomerContractPeriodId));

			criteria.add(customerContractPeriodCondition);
		}

		if (aExcludedCustomerContractConditionCarModelIdCollection != null
				&& !aExcludedCustomerContractConditionCarModelIdCollection.isEmpty()) {

			criteria.add(Restrictions.not(BCsRestrictions.createInCriterion(
					resolvePropertyName(
							"ccccm",
							BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_EO.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_ID),
					aExcludedCustomerContractConditionCarModelIdCollection)));
		}

		if (aCarModelAttributeState != null || aSignificant != null || StringUtils.isNotEmpty(aSearchPattern)) {

			criteria.createAlias(resolvePropertyName("ccccm", BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_EO.CAR_MODEL), "cm");

			if (aCarModelAttributeState != null) {
				criteria.add(Restrictions.eq(resolvePropertyName("cm", BCcgEntityMetadata.CAR_MODEL_EO.STATE), aCarModelAttributeState));
			}

			if (aSignificant != null) {
				criteria.add(Restrictions.eq(resolvePropertyName("cm", BCcgEntityMetadata.CAR_MODEL_EO.SIGNIFICANT), aSignificant));
			}

			if (StringUtils.isNotEmpty(aSearchPattern)) {
				Disjunction disjunction = Restrictions.disjunction();

				disjunction.add(Restrictions.ilike(
						resolvePropertyName("cm", BCcgEntityMetadata.CAR_MODEL_EO.LCDV_CODE),
						aSearchPattern,
						MatchMode.START));
				disjunction.add(Restrictions.ilike(
						resolvePropertyName("cm", BCcgEntityMetadata.CAR_MODEL_EO.CAR_MODEL_NAME),
						aSearchPattern,
						MatchMode.ANYWHERE));

				criteria.add(disjunction);
			}

		}

		List<BCcCustomerContractConditionCarModelEO> list = findAll(criteria);

		return list;
	}

	@Override
	public Integer resolveMaximalCustomerContractConditionCarModelSortOrder(BCcDataId aCustomerContractConditionId) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerContractConditionCarModelEO.class, "ccccm");

		criteria.setProjection(Projections.max(resolvePropertyName(
				"ccccm",
				BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_EO.SORT_ORDER)));

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ccccm",
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_EO.CUSTOMER_CONTRACT_CONDITION,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.CUSTOMER_CONTRACT_CONDITION_ID),
				aCustomerContractConditionId));

		Integer max = findUniqueByCriteria(Integer.class, false, criteria);
		return max;
	}

	@Override
	public List<BCcCustomerContractConditionCarModelEO> resolveCustomerContractConditionCarModelList(
			BCcDataId aCustomerContractConditionId,
			BCcDataId aCustomerContractPeriodId) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerContractConditionCarModelEO.class, "ccccm");
		criteria.createAlias(
				resolvePropertyName("ccccm", BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_EO.CUSTOMER_CONTRACT_PERIOD),
				"ccp",
				JoinType.LEFT_OUTER_JOIN);

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ccccm",
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_EO.CUSTOMER_CONTRACT_CONDITION,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.CUSTOMER_CONTRACT_CONDITION_ID),
				aCustomerContractConditionId));

		Disjunction customerContractPeriodCondition = Restrictions.disjunction();
		customerContractPeriodCondition.add(Restrictions.isNull(resolvePropertyName(
				"ccp",
				BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT_PERIOD_ID)));

		if (aCustomerContractPeriodId != null) {
			customerContractPeriodCondition.add(Restrictions.eq(
					resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT_PERIOD_ID),
					aCustomerContractPeriodId));
		}
		criteria.add(customerContractPeriodCondition);

		criteria.addOrder(Order.asc(resolvePropertyName("ccccm", BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_EO.SORT_ORDER)));

		List<BCcCustomerContractConditionCarModelEO> recordList = findAll(criteria);
		return recordList;
	}

	@Override
	public BCcCustomerContractConditionVolumeBonusEO findCustomerContractConditionVolumeBonus(
			BCcDataId aCustomerContractConditionId,
			Integer aCarCount) {

		if (aCarCount == null) {
			return null;
		}

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerContractConditionVolumeBonusEO.class, "vb");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"vb",
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_VOLUME_BONUS_EO.CUSTOMER_CONTRACT_CONDITION,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.CUSTOMER_CONTRACT_CONDITION_ID),
				aCustomerContractConditionId));

		criteria.add(Restrictions.le(
				resolvePropertyName("vb", BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_VOLUME_BONUS_EO.VOLUME_FROM),
				aCarCount));
		criteria.add(Restrictions.ge(
				resolvePropertyName("vb", BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_VOLUME_BONUS_EO.VOLUME_TO),
				aCarCount));

		BCcCustomerContractConditionVolumeBonusEO customerContractConditionVolumeBonusEO = findUniqueByCriteria(
				BCcCustomerContractConditionVolumeBonusEO.class,
				false,
				criteria);

		return customerContractConditionVolumeBonusEO;
	}

	@Override
	public BCcCustomerContractConditionVolumeBonusEO insertCustomerContractConditionVolumeBonus(
			BCcCustomerContractConditionVolumeBonusEO aCustomerContractConditionVolumeBonusEO) {

		BCcCustomerContractConditionVolumeBonusEO result = insertData(aCustomerContractConditionVolumeBonusEO, true);
		result.getCustomerContractCondition().getCustomerContractConditionVolumeBonusCollection().add(result);

		return result;
	}

	@Override
	public BCcCustomerContractConditionSpecialBonusEO getCustomerContractConditionSpecialBonus(
			BCcDataId aCustomerContractConditionSpecialBonusId,
			LockMode aLockMode) {

		BCcCustomerContractConditionSpecialBonusEO customerContractConditionSpecialBonusEO = resolveData(
				BCcCustomerContractConditionSpecialBonusEO.class,
				aCustomerContractConditionSpecialBonusId,
				LockMode.NONE);
		return customerContractConditionSpecialBonusEO;
	}

	@Override
	public BCcCustomerContractConditionSpecialBonusEO insertCustomerContractConditionSpecialBonus(
			BCcCustomerContractConditionSpecialBonusEO aCustomerContractConditionSpecialBonusEO) {

		BCcCustomerContractConditionSpecialBonusEO result = insertData(aCustomerContractConditionSpecialBonusEO, true);
		result.getCustomerContractCondition().getCustomerContractConditionSpecialBonusCollection().add(result);

		return result;
	}

	@Override
	public BCcCustomerContractConditionCarModelBonusEO findCustomerContractConditionCarModelBonus(
			BCcDataId aCustomerContractConditionCarModelId,
			BigDecimal aDependentValue,
			boolean aOnlyDefault) {

		if (!aOnlyDefault && (aDependentValue == null)) {
			return null;
		}

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerContractConditionCarModelBonusEO.class, "cmb");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"cmb",
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_BONUS_EO.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_EO.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_ID),
				aCustomerContractConditionCarModelId));

		if (aDependentValue != null) {
			criteria.add(Restrictions.le(
					resolvePropertyName("cmb", BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_BONUS_EO.DEPENDENT_VALUE_FROM),
					aDependentValue));
			criteria.add(Restrictions.ge(
					resolvePropertyName("cmb", BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_BONUS_EO.DEPENDENT_VALUE_TO),
					aDependentValue));
		}
		if (aOnlyDefault) {
			criteria.add(Restrictions.ge(
					resolvePropertyName("cmb", BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_BONUS_EO.IS_DEFAULT),
					Boolean.TRUE));
		}

		BCcCustomerContractConditionCarModelBonusEO customerContractConditionCarModelBonusEO = findUniqueByCriteria(
				BCcCustomerContractConditionCarModelBonusEO.class,
				false,
				criteria);

		return customerContractConditionCarModelBonusEO;
	}

	@Override
	public BCcCustomerContractConditionCarModelBonusEO insertCustomerContractConditionCarModelBonus(
			BCcCustomerContractConditionCarModelBonusEO aCustomerContractConditionCarModelBonusEO) {

		BCcCustomerContractConditionCarModelBonusEO result = insertData(aCustomerContractConditionCarModelBonusEO, true);
		result.getCustomerContractConditionCarModel().getCustomerContractConditionCarModelBonusCollection().add(result);

		return result;
	}

	@Override
	public BCcCustomerContractEO getCustomerContract(BCcDataId aCustomerContractId, LockMode aLockMode) {
		BCcCustomerContractEO customerContractEO = resolveData(BCcCustomerContractEO.class, aCustomerContractId, aLockMode);
		return customerContractEO;
	}

	@Override
	public BCcCustomerContractEO insertCustomerContract(
			BCcCustomerContractEO aCustomerContractEO,
			BCcCustomerContractHistoryEO aCustomerContractHistoryEO) {

		BCcCustomerContractEO customerContractEO = insertData(aCustomerContractEO, true);

		BCcCustomerEO customerEO = customerContractEO.getCustomer();
		customerEO.getCustomerContractCollection().add(customerContractEO);

		aCustomerContractHistoryEO.setCustomerContract(customerContractEO);

		customerContractEO.setLastCustomerContractHistory(aCustomerContractHistoryEO);
		customerContractEO.getCustomerContractHistoryCollection().add(aCustomerContractHistoryEO);

		return customerContractEO;
	}

	@Override
	public void updateCustomerContract(BCcCustomerContractEO aCustomerContractEO, BCcCustomerContractHistoryEO aCustomerContractHistoryEO) {
		updateData(aCustomerContractEO);

		if (aCustomerContractHistoryEO != null) {
			aCustomerContractHistoryEO.setCustomerContract(aCustomerContractEO);

			aCustomerContractEO.setLastCustomerContractHistory(aCustomerContractHistoryEO);
			aCustomerContractEO.getCustomerContractHistoryCollection().add(aCustomerContractHistoryEO);
		}
	}

	@Override
	public void deleteCustomerContract(BCcCustomerContractEO aCustomerContractEO) {

		BCcCustomerEO customerEO = aCustomerContractEO.getCustomer();
		Collection<BCcCustomerContractEO> customerContractCollection = customerEO.getCustomerContractCollection();
		customerContractCollection.remove(aCustomerContractEO);

		for (BCcCustomerContractEO customerContractEO : customerContractCollection) {
			if (BCsObjectUtils.objectsEqual(aCustomerContractEO, customerContractEO.getFollowUpContract())) {
				customerContractEO.setFollowUpContract(null);
			}
		}

		if (BCsObjectUtils.objectsEqual(aCustomerContractEO, customerEO.getLastCustomerContract())) {
			customerEO.setLastCustomerContract(null);
		}

		/*
		 * Check the customer contract car model bonuses with special contract condition car models and
		 * delete them separately
		 */
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerContractCarModelBonusEO.class, "cccmb");
		criteria.createAlias(
				resolvePropertyName("cccmb", BCcgEntityMetadata.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_EO.CUSTOMER_CONTRACT_PERIOD),
				"ccp");
		criteria.createAlias(
				resolvePropertyName("cccmb", BCcgEntityMetadata.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_EO.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL),
				"ccccm");

		criteria.add(Restrictions.eq(resolvePropertyName(
				"ccp",
				BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT,
				BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.CUSTOMER_CONTRACT_ID), aCustomerContractEO.getCustomerContractId()));
		criteria.add(Restrictions.isNotNull(resolvePropertyName(
				"ccccm",
				BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_EO.CUSTOMER_CONTRACT_PERIOD)));

		List<BCcCustomerContractCarModelBonusEO> recordList = findAll(criteria);
		for (BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO : recordList) {
			BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = customerContractCarModelBonusEO.getCustomerContractConditionCarModel();

			deleteCustomerContractCarModelBonus(customerContractCarModelBonusEO);
			deleteCustomerContractConditionCarModel(customerContractConditionCarModelEO);
		}

		deleteData(aCustomerContractEO);
	}

	@Override
	public List<BCcCustomerContractEO> getCustomerContractList(Collection<BCcDataId> aCustomerContractIdCollection) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerContractEO.class, "cc");

		if (aCustomerContractIdCollection != null && !aCustomerContractIdCollection.isEmpty()) {
			criteria.add(BCsRestrictions.createInCriterion(resolvePropertyName(
					"cc",
					BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.CUSTOMER_CONTRACT_ID), aCustomerContractIdCollection));
		}

		List<BCcCustomerContractEO> customerContractList = findAll(criteria);
		return customerContractList;
	}

	@Override
	public List<BCcCustomerContractEO> resolveCustomerContractList(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			Date aValidSince,
			Date aValidUntil,
			BCnCustomerContractState... aCustomerContractStates) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerContractEO.class, "cc");

		if (aMandantId != null) {
			criteria.createAlias(resolvePropertyName("cc", BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.DEALER), "d");

			criteria.add(Restrictions.eq(
					resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.MANDANT, BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		if (aCustomerId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							"cc",
							BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.CUSTOMER,
							BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID),
					aCustomerId));
		}

		if (aValidSince != null) {
			criteria.add(Restrictions.ge(resolvePropertyName("cc", BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.VALID_UNTIL), aValidSince));
		}
		if (aValidUntil != null) {
			criteria.add(Restrictions.le(resolvePropertyName("cc", BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.VALID_SINCE), aValidUntil));
		}
		if ((aCustomerContractStates != null) && (aCustomerContractStates.length > 0)) {
			criteria.createAlias(resolvePropertyName("cc", BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.LAST_CUSTOMER_CONTRACT_HISTORY), "cch");

			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName("cch", BCcgEntityMetadata.CUSTOMER_CONTRACT_HISTORY_EO.CONTRACT_STATE),
					aCustomerContractStates));
		}

		List<BCcCustomerContractEO> customerContractList = findAll(criteria);
		return customerContractList;
	}

	@Override
	public Integer resolveCustomerContractCount(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			Date aValidSinceStartDate,
			Date aValidSinceEndDate,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate,
			BCnCustomerContractState[] aContractStates,
			Date aContractStateChangedAtStartDate,
			Date aContractStateChangedAtEndDate,
			BCcDataId aResponsibleSalesAreaKamUserId,
			BCcDataId aResponsibleSalesAreaB2bUserId,
			BCnUserRole[] aResponsibleUserRoles,
			BCnCustomerContractExtensionType aContractExtensionType) {

		BCcCustomerContractForGridCriteriaBuilder criteriaBuilder = createCustomerContractForGridCriteriaBuilder(
				aMandantId,
				aDealerIds,
				aExcludedCustomerIds,
				aCustomerDealerConditions);
		String customerContractForGridEntityAlias = criteriaBuilder.getCustomerContractForGridEntityAlias();

		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, null, false, false);

		if (aValidSinceStartDate != null) {
			criteria.add(Restrictions.ge(
					resolvePropertyName(customerContractForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.VALID_SINCE),
					aValidSinceStartDate));
		}
		if (aValidSinceEndDate != null) {
			criteria.add(Restrictions.le(
					resolvePropertyName(customerContractForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.VALID_SINCE),
					aValidSinceEndDate));
		}
		if (aValidUntilStartDate != null) {
			criteria.add(Restrictions.ge(
					resolvePropertyName(customerContractForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.VALID_UNTIL),
					aValidUntilStartDate));
		}
		if (aValidUntilEndDate != null) {
			criteria.add(Restrictions.le(
					resolvePropertyName(customerContractForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.VALID_UNTIL),
					aValidUntilEndDate));
		}
		if ((aContractStates != null) && (aContractStates.length > 0)) {
			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName(customerContractForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.CONTRACT_STATE),
					aContractStates));
		}
		if (aContractStateChangedAtStartDate != null) {
			criteria.add(Restrictions.ge(
					resolvePropertyName(
							customerContractForGridEntityAlias,
							BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.CONTRACT_STATE_CHANGED_AT),
					aContractStateChangedAtStartDate));
		}
		if (aContractStateChangedAtEndDate != null) {
			criteria.add(Restrictions.le(
					resolvePropertyName(
							customerContractForGridEntityAlias,
							BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.CONTRACT_STATE_CHANGED_AT),
					aContractStateChangedAtEndDate));
		}
		if (aResponsibleSalesAreaKamUserId != null) {
			BCcUserEO userEO = resolveData(BCcUserEO.class, aResponsibleSalesAreaKamUserId, LockMode.NONE);
			String responsibleSalesAreaUserName = BCsCommonUtils.resolveDisplayName(userEO.getFirstName(), userEO.getLastName());

			criteria.add(Restrictions.eq(
					resolvePropertyName(
							customerContractForGridEntityAlias,
							BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME),
					responsibleSalesAreaUserName));
		}
		if (aResponsibleSalesAreaB2bUserId != null) {
			BCcUserEO userEO = resolveData(BCcUserEO.class, aResponsibleSalesAreaB2bUserId, LockMode.NONE);
			String responsibleSalesAreaUserName = BCsCommonUtils.resolveDisplayName(userEO.getFirstName(), userEO.getLastName());

			criteria.add(Restrictions.eq(
					resolvePropertyName(
							customerContractForGridEntityAlias,
							BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.RESPONSIBLE_SALES_AREA_B2B_USER_NAME),
					responsibleSalesAreaUserName));
		}
		if ((aResponsibleUserRoles != null) && (aResponsibleUserRoles.length > 0)) {
			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName(customerContractForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.RESPONSIBLE_USER_ROLE),
					aResponsibleUserRoles));
		}
		if (aContractExtensionType != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(customerContractForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.CONTRACT_EXTENSION_TYPE),
					aContractExtensionType));
		}

		Long count = getCount(criteria);
		return count == null ? 0 : count.intValue();
	}

	@Override
	public List<BCiCustomerContractItemOTO> getCustomerContractItemList(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerContractForGridCriteriaBuilder criteriaBuilder = createCustomerContractForGridCriteriaBuilder(
				aMandantId,
				aDealerIds,
				aExcludedCustomerIds,
				aCustomerDealerConditions);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);

		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdCustomerContractItemOTO.class));

		List<BCiCustomerContractItemOTO> list = findByCriteria(criteria, aDataFilter);

		return list;
	}

	@Override
	public Long getCustomerContractItemCount(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerContractForGridCriteriaBuilder criteriaBuilder = createCustomerContractForGridCriteriaBuilder(
				aMandantId,
				aDealerIds,
				aExcludedCustomerIds,
				aCustomerDealerConditions);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		Long count = this.getCount(criteria);

		return count;
	}

	private BCcCustomerContractForGridCriteriaBuilder createCustomerContractForGridCriteriaBuilder(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions
	) {
		return new BCcCustomerContractForGridCriteriaBuilder(aMandantId, aDealerIds, aExcludedCustomerIds, aCustomerDealerConditions);
	}

	@Override
	public BCcCustomerContractPeriodEO getCustomerContractPeriod(BCcDataId aCustomerContractPeriodId, LockMode aLockMode) {
		BCcCustomerContractPeriodEO customerContractPeriodEO = resolveData(
				BCcCustomerContractPeriodEO.class,
				aCustomerContractPeriodId,
				aLockMode);
		return customerContractPeriodEO;
	}

	@Override
	public BCcCustomerContractPeriodEO findCustomerContractPeriod(BCcDataId aCustomerContractId, Date aReferenceDate) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerContractPeriodEO.class, "ccp");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ccp",
						BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.CUSTOMER_CONTRACT_ID),
				aCustomerContractId));
		criteria.add(Restrictions.le(resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.VALID_SINCE), aReferenceDate));
		criteria.add(Restrictions.ge(resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.VALID_UNTIL), aReferenceDate));

		BCcCustomerContractPeriodEO customerContractPeriodEO = findUniqueByCriteria(BCcCustomerContractPeriodEO.class, false, criteria);
		return customerContractPeriodEO;
	}

	@Override
	public BCcCustomerContractPeriodEO findCustomerContractPeriod(
			BCcDataId aCustomerId,
			BCcDataId aCustomerContractTypeId,
			Date aReferenceDate,
			BCnCustomerContractState[] aCustomerContractStates) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerContractPeriodEO.class, "ccp");
		criteria.createAlias(resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT), "cc");
		criteria.createAlias(resolvePropertyName("cc", BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.LAST_CUSTOMER_CONTRACT_HISTORY), "lcch");

		criteria.add(Restrictions.eq(resolvePropertyName(
				"cc",
				BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.CUSTOMER,
				BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID), aCustomerId));

		criteria.add(Restrictions.le(resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.VALID_SINCE), aReferenceDate));
		criteria.add(Restrictions.ge(resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.VALID_UNTIL), aReferenceDate));

		if (aCustomerContractTypeId != null) {
			criteria.add(Restrictions.eq(resolvePropertyName(
					"lcch",
					BCcgEntityMetadata.CUSTOMER_CONTRACT_HISTORY_EO.CONTRACT_TYPE,
					BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_EO.CUSTOMER_CONTRACT_TYPE_ID), aCustomerContractTypeId));
		}

		if (aCustomerContractStates != null) {
			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName("lcch", BCcgEntityMetadata.CUSTOMER_CONTRACT_HISTORY_EO.CONTRACT_STATE),
					aCustomerContractStates));
		}
		BCcCustomerContractPeriodEO customerContractPeriodEO = findUniqueByCriteria(BCcCustomerContractPeriodEO.class, false, criteria);
		return customerContractPeriodEO;
	}

	@Override
	public BCcCustomerContractPeriodEO insertCustomerContractPeriod(BCcCustomerContractPeriodEO aCustomerContractPeriodEO) {
		BCcCustomerContractPeriodEO customerContractPeriodEO = insertData(aCustomerContractPeriodEO, true);

		BCcCustomerContractEO customerContractEO = customerContractPeriodEO.getCustomerContract();
		customerContractEO.getCustomerContractPeriodCollection().add(0, customerContractPeriodEO);

		return customerContractPeriodEO;
	}

	@Override
	public void deleteCustomerContractPeriod(BCcCustomerContractPeriodEO aCustomerContractPeriodEO) {
		BCcCustomerContractEO customerContractEO = aCustomerContractPeriodEO.getCustomerContract();

		customerContractEO.getCustomerContractPeriodCollection().remove(aCustomerContractPeriodEO);
		deleteData(aCustomerContractPeriodEO);
	}

	@Override
	public List<BCcCustomerContractPeriodEO> getCustomerContractPeriodList(
			BCcDataId aCustomerContractId,
			BCcDataId... aCustomerContractPeriodIds) {

		if (aCustomerContractPeriodIds != null && aCustomerContractPeriodIds.length == 0) {
			return Collections.emptyList();
		}

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerContractPeriodEO.class, "ccp");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ccp",
						BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.CUSTOMER_CONTRACT_ID),
				aCustomerContractId));

		if (aCustomerContractPeriodIds != null) {
			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT_PERIOD_ID),
					aCustomerContractPeriodIds));
		}

		List<BCcCustomerContractPeriodEO> resultList = findAll(criteria);

		return resultList;
	}

	@Override
	public List<BCcCustomerContractPeriodEO> getCustomerContractPeriodList(
			BCcDataId aMandantId,
			BCnCarModelType aCarModelType,
			Date aContractPeriodValidSinceStartDate,
			Date aContractPeriodValidSinceEndDate,
			Date aStartChangeDate,
			Date aEndChangeDate,
			List<BCcDataId> aCarModelIdList,
			BCnCustomerContractState... aCustomerContractStates) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerContractPeriodEO.class, "ccp");

		criteria.createAlias(resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT), "cc");

		if (aMandantId != null) {
			criteria.createAlias(resolvePropertyName(
					"cc",
					BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.CUSTOMER), "c");

			criteria.createAlias(resolvePropertyName(
					"c",
					BCcgEntityMetadata.CUSTOMER_EO.DEALER), "d");

			criteria.add(Restrictions.eq(
					resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.MANDANT, BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		if (aCarModelType != null) {
			criteria.createAlias(resolvePropertyName(
					"ccp",
					BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT_CONDITION), "ccc");

			criteria.createAlias(resolvePropertyName(
					"ccc",
					BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.CAR_MODEL_SET), "cms");

			criteria.add(Restrictions.eq(resolvePropertyName(
					"cms",
					BCcgEntityMetadata.CAR_MODEL_SET_EO.CAR_MODEL_SET_TYPE), aCarModelType));
		}

		criteria.createAlias(resolvePropertyName("cc", BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.LAST_CUSTOMER_CONTRACT_HISTORY), "lcch");

		if (aCustomerContractStates != null) {
			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName("lcch", BCcgEntityMetadata.CUSTOMER_CONTRACT_HISTORY_EO.CONTRACT_STATE),
					aCustomerContractStates));
		}

		if (aContractPeriodValidSinceStartDate != null || aContractPeriodValidSinceEndDate != null) {
			criteria.add(BCsRestrictions.createBetweenCriterion(
					resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.VALID_SINCE),
					aContractPeriodValidSinceStartDate, aContractPeriodValidSinceEndDate));
		}

		if (aStartChangeDate != null || aEndChangeDate != null) {

			DetachedCriteria bonusCriteria = DetachedCriteria.forClass(BCcCustomerContractCarModelBonusEO.class, "cccmb");

			bonusCriteria.add(BCsRestrictions.createBetweenCriterion(
					resolvePropertyName("cccmb", BCcgEntityMetadata.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_EO.CHANGE_DATE),
					aStartChangeDate, aEndChangeDate));

			bonusCriteria.add(Restrictions.eqProperty(
					resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT_PERIOD_ID),
					resolvePropertyName(
							"cccmb",
							BCcgEntityMetadata.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_EO.CUSTOMER_CONTRACT_PERIOD,
							BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT_PERIOD_ID)));

			bonusCriteria.setProjection(Projections.id());

			criteria.add(Restrictions.or(
					BCsRestrictions.createBetweenCriterion(resolvePropertyName(
							"cc",
							BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.CHANGE_DATE), aStartChangeDate, aEndChangeDate),
					BCsRestrictions.createBetweenCriterion(
							resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CHANGE_DATE),
							aStartChangeDate,
							aEndChangeDate),
					BCsRestrictions.createBetweenCriterion(resolvePropertyName(
							"lcch",
							BCcgEntityMetadata.CUSTOMER_CONTRACT_HISTORY_EO.CONTRACT_STATE_CHANGED_AT), aStartChangeDate, aEndChangeDate),
					Subqueries.exists(bonusCriteria)));
		}

		if (aCarModelIdList != null) {

			DetachedCriteria bonusCriteria = DetachedCriteria.forClass(BCcCustomerContractCarModelBonusEO.class, "cccmb2");

			bonusCriteria.createAlias(resolvePropertyName(
					"cccmb2",
					BCcgEntityMetadata.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_EO.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL), "ccccm");

			bonusCriteria.add(BCsRestrictions.createInCriterion(resolvePropertyName(
					"ccccm",
					BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_EO.CAR_MODEL,
					BCcgEntityMetadata.CAR_MODEL_EO.CAR_MODEL_ID), aCarModelIdList));
			bonusCriteria.add(Restrictions.eqProperty(
					resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT_PERIOD_ID),
					resolvePropertyName(
							"cccmb2",
							BCcgEntityMetadata.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_EO.CUSTOMER_CONTRACT_PERIOD,
							BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT_PERIOD_ID)));

			bonusCriteria.setProjection(Projections.id());
			criteria.add(Subqueries.exists(bonusCriteria));
		}

		List<BCcCustomerContractPeriodEO> customerContractPeriodList = findAll(criteria);
		return customerContractPeriodList;
	}

	@Override
	public List<BCcCustomerContractPeriodEO> getCustomerContractPeriodList(
			BCcDataId aCarModelSetId,
			List<BCcDataId> aCarModelIdList,
			Date aContractPeriodValidSinceStartDate,
			Date aContractPeriodValidSinceEndDate,
			BCnCustomerContractState... aCustomerContractStates) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerContractPeriodEO.class, "ccp");

		if (aCarModelSetId != null) {
			criteria.createAlias(resolvePropertyName(
					"ccp",
					BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT_CONDITION), "ccc");

			criteria.add(Restrictions.eq(
					resolvePropertyName("ccc",
							BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.CAR_MODEL_SET, BCcgEntityMetadata.CAR_MODEL_SET_EO.CAR_MODEL_SET_ID),
					aCarModelSetId));
		}

		if (aCarModelIdList != null) {
			DetachedCriteria customerContractCarModelBonusCriteria = DetachedCriteria.forClass(
					BCcCustomerContractCarModelBonusEO.class,
					"cccmb");

			customerContractCarModelBonusCriteria.createAlias(resolvePropertyName(
					"cccmb",
					BCcgEntityMetadata.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_EO.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL), "ccccm");

			customerContractCarModelBonusCriteria.add(BCsRestrictions.createInCriterion(resolvePropertyName(
					"ccccm",
					BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_EO.CAR_MODEL,
					BCcgEntityMetadata.CAR_MODEL_EO.CAR_MODEL_ID), aCarModelIdList));

			customerContractCarModelBonusCriteria.add(Restrictions.eqProperty(
					resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT_PERIOD_ID),
					resolvePropertyName(
							"cccmb",
							BCcgEntityMetadata.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_EO.CUSTOMER_CONTRACT_PERIOD,
							BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT_PERIOD_ID)));

			customerContractCarModelBonusCriteria.setProjection(Projections.id());

			criteria.add(Subqueries.exists(customerContractCarModelBonusCriteria));
		}

		if (aContractPeriodValidSinceStartDate != null || aContractPeriodValidSinceEndDate != null) {
			criteria.add(BCsRestrictions.createBetweenCriterion(
					resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.VALID_SINCE),
					aContractPeriodValidSinceStartDate,
					aContractPeriodValidSinceEndDate));
		}

		if (aCustomerContractStates != null) {
			criteria.createAlias(resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT), "cc");
			criteria.createAlias(resolvePropertyName("cc", BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.LAST_CUSTOMER_CONTRACT_HISTORY), "lcch");
			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName("lcch", BCcgEntityMetadata.CUSTOMER_CONTRACT_HISTORY_EO.CONTRACT_STATE),
					aCustomerContractStates));
		}

		List<BCcCustomerContractPeriodEO> customerContractPeriodList = findAll(criteria);

		return customerContractPeriodList;
	}

	@Override
	public List<BCcCustomerContractPeriodEO> resolveCustomerContractPeriodList(
			BCcDataId aMandantId,
			BCcDataId aCustomerContractTypeId,
			Date aContractValidSinceStartDate,
			Date aContractValidSinceEndDate,
			Date aContractPeriodValidSinceStartDate,
			Date aContractPeriodValidSinceEndDate,
			boolean aOverlappedCustomerContractConditions) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerContractPeriodEO.class, "ccp");
		criteria.createAlias(resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT), "cc");
		criteria.createAlias(resolvePropertyName("cc", BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.CUSTOMER), "c");
		criteria.createAlias(resolvePropertyName("cc", BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.LAST_CUSTOMER_CONTRACT_HISTORY), "lcch");
		criteria.createAlias(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.DEALER), "d");

		criteria.add(Restrictions.eq(
				resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.MANDANT, BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		if (aCustomerContractTypeId != null) {
			criteria.createAlias(resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT_CONDITION), "ccc");
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							"ccc",
							BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.CUSTOMER_CONTRACT_TYPE,
							BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_EO.CUSTOMER_CONTRACT_TYPE_ID),
					aCustomerContractTypeId));
		}

		if (aContractValidSinceStartDate != null) {
			criteria.add(Restrictions.ge(
					resolvePropertyName("cc", BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.VALID_SINCE),
					aContractValidSinceStartDate));
		}
		if (aContractValidSinceEndDate != null) {
			criteria.add(Restrictions.le(
					resolvePropertyName("cc", BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.VALID_SINCE),
					aContractValidSinceEndDate));
		}
		if (aContractPeriodValidSinceStartDate != null) {
			criteria.add(Restrictions.ge(
					resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.VALID_SINCE),
					aContractPeriodValidSinceStartDate));
		}
		if (aContractPeriodValidSinceEndDate != null) {
			criteria.add(Restrictions.le(
					resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.VALID_SINCE),
					aContractPeriodValidSinceEndDate));
		}
		if (aOverlappedCustomerContractConditions) {
			DetachedCriteria customerContractConditionCriteria = DetachedCriteria.forClass(BCcCustomerContractConditionEO.class, "ccc2");

			customerContractConditionCriteria.add(Restrictions.eqProperty(
					resolvePropertyName(
							"lcch",
							BCcgEntityMetadata.CUSTOMER_CONTRACT_HISTORY_EO.CONTRACT_TYPE,
							BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_EO.CUSTOMER_CONTRACT_TYPE_ID),
					resolvePropertyName(
							"ccc2",
							BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.CUSTOMER_CONTRACT_TYPE,
							BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_EO.CUSTOMER_CONTRACT_TYPE_ID)));

			customerContractConditionCriteria.add(Restrictions.geProperty(
					resolvePropertyName("ccc2", BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.VALID_UNTIL),
					resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.VALID_SINCE)));

			customerContractConditionCriteria.add(Restrictions.leProperty(
					resolvePropertyName("ccc2", BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.VALID_SINCE),
					resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.VALID_UNTIL)));

			customerContractConditionCriteria.add(Restrictions.neProperty(
					resolvePropertyName(
							"ccp",
							BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT_CONDITION,
							BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.CUSTOMER_CONTRACT_CONDITION_ID),
					resolvePropertyName("ccc2", BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.CUSTOMER_CONTRACT_CONDITION_ID)));

			customerContractConditionCriteria.setProjection(Projections.id());

			criteria.add(Subqueries.exists(customerContractConditionCriteria));
		}

		List<BCcCustomerContractPeriodEO> resultList = findAll(criteria);
		return resultList;
	}

	@Override
	public BCcCustomerContractAdvertisingSubsidyEO insertCustomerContractAdvertisingSubsidy(
			BCcCustomerContractAdvertisingSubsidyEO aCustomerContractAdvertisingSubsidyEO) {
		BCcCustomerContractAdvertisingSubsidyEO customerContractAdvertisingSubsidyEO = insertData(aCustomerContractAdvertisingSubsidyEO, true);

		BCcCustomerContractEO customerContractEO = customerContractAdvertisingSubsidyEO.getCustomerContract();
		customerContractEO.getCustomerContractAdvertisingSubsidyCollection().add(0, customerContractAdvertisingSubsidyEO);

		return customerContractAdvertisingSubsidyEO;
	}

	@Override
	public void deleteCustomerContractAdvertisingSubsidy(BCcCustomerContractAdvertisingSubsidyEO aCustomerContractAdvertisingSubsidyEO) {
		BCcCustomerContractEO customerContractEO = aCustomerContractAdvertisingSubsidyEO.getCustomerContract();

		customerContractEO.getCustomerContractAdvertisingSubsidyCollection().remove(aCustomerContractAdvertisingSubsidyEO);
		deleteData(aCustomerContractAdvertisingSubsidyEO);
	}

	@Override
	public BCcCustomerContractSpecialBonusEO insertCustomerContractSpecialBonus(
			BCcCustomerContractSpecialBonusEO aCustomerContractSpecialBonusEO) {

		BCcCustomerContractSpecialBonusEO customerContractSpecialBonusEO = insertData(aCustomerContractSpecialBonusEO, true);

		BCcCustomerContractPeriodEO customerContractPeriodEO = customerContractSpecialBonusEO.getCustomerContractPeriod();
		customerContractPeriodEO.getCustomerContractSpecialBonusCollection().add(customerContractSpecialBonusEO);

		return customerContractSpecialBonusEO;
	}

	@Override
	public void deleteCustomerContractSpecialBonus(BCcCustomerContractSpecialBonusEO aCustomerContractSpecialBonusEO) {
		BCcCustomerContractPeriodEO customerContractPeriodEO = aCustomerContractSpecialBonusEO.getCustomerContractPeriod();

		customerContractPeriodEO.getCustomerContractSpecialBonusCollection().remove(aCustomerContractSpecialBonusEO);
		deleteData(aCustomerContractSpecialBonusEO);
	}

	@Override
	public void deleteAllCustomerContractSpecialBonuses(BCcCustomerContractPeriodEO aCustomerContractPeriodEO) {
		Collection<BCcCustomerContractSpecialBonusEO> customerContractSpecialBonusCollection = aCustomerContractPeriodEO.getCustomerContractSpecialBonusCollection();
		List<BCcCustomerContractSpecialBonusEO> customerContractSpecialBonusList = new ArrayList<>(
				customerContractSpecialBonusCollection);
		for (BCcCustomerContractSpecialBonusEO customerContractSpecialBonusEO : customerContractSpecialBonusList) {
			deleteCustomerContractSpecialBonus(customerContractSpecialBonusEO);
		}
	}

	@Override
	public BCcCustomerContractCarModelBonusEO getCustomerContractCarModelBonus(
			BCcDataId aCustomerContractCarModelBonusId,
			LockMode aLockMode) {
		BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO = resolveData(
				BCcCustomerContractCarModelBonusEO.class,
				aCustomerContractCarModelBonusId,
				aLockMode);
		return customerContractCarModelBonusEO;
	}

	@Override
	public BCcCustomerContractCarModelBonusEO insertCustomerContractCarModelBonus(
			BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonusEO) {

		BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO = insertData(aCustomerContractCarModelBonusEO, true);

		BCcCustomerContractPeriodEO customerContractPeriodEO = customerContractCarModelBonusEO.getCustomerContractPeriod();
		customerContractPeriodEO.getCustomerContractCarModelBonusCollection().add(customerContractCarModelBonusEO);

		return customerContractCarModelBonusEO;
	}

	@Override
	public void deleteCustomerContractCarModelBonus(BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonusEO) {

		BCcCustomerContractPeriodEO customerContractPeriodEO = aCustomerContractCarModelBonusEO.getCustomerContractPeriod();
		customerContractPeriodEO.getCustomerContractCarModelBonusCollection().remove(aCustomerContractCarModelBonusEO);

		deleteData(aCustomerContractCarModelBonusEO);
	}

	@Override
	public List<BCcCustomerContractCarModelBonusEO> getCustomerContractCarModelBonusList(Collection<BCcDataId> aCustomerContractCarModelBonusIdCollection) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerContractCarModelBonusEO.class, "cccmb");

		if (aCustomerContractCarModelBonusIdCollection != null && !aCustomerContractCarModelBonusIdCollection.isEmpty()) {
			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName("cccmb", BCcgEntityMetadata.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_EO.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_ID),
					aCustomerContractCarModelBonusIdCollection));
		}

		List<BCcCustomerContractCarModelBonusEO> recordList = findAll(criteria);
		return recordList;
	}

	@Override
	public List<BCcCustomerContractCarModelBonusEO> resolveCustomerContractCarModelBonusList(
			BCcDataId aCustomerContractPeriodId,
			boolean aOnlyCarModelsWithCarBonusApplication) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerContractCarModelBonusEO.class, "cccmb");

		if (aCustomerContractPeriodId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							"cccmb",
							BCcgEntityMetadata.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_EO.CUSTOMER_CONTRACT_PERIOD,
							BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT_PERIOD_ID),
					aCustomerContractPeriodId));
		}

		if (aOnlyCarModelsWithCarBonusApplication) {
			DetachedCriteria cbaCriteria = DetachedCriteria.forClass(BCcCarBonusApplicationEO.class, "cba");

			cbaCriteria.setProjection(Projections.id());

			cbaCriteria.add(Restrictions.eqProperty(
					resolvePropertyName("cccmb", BCcgEntityMetadata.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_EO.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_ID),
					resolvePropertyName(
							"cba",
							BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.CUSTOMER_CONTRACT_CAR_MODEL_BONUS,
							BCcgEntityMetadata.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_EO.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_ID)));

			criteria.add(Subqueries.exists(cbaCriteria));
		}

		List<BCcCustomerContractCarModelBonusEO> recordList = findAll(criteria);
		return recordList;
	}

	@Override
	public void copyAllCustomerContractCarModelBonuses(
			BCcCustomerContractPeriodEO aSourceCustomerContractPeriodEO,
			BCcCustomerContractPeriodEO aTargetCustomerContractPeriodEO) {

		if (!BCsObjectUtils.objectsEqual(
				aSourceCustomerContractPeriodEO.getCustomerContractCondition(),
				aTargetCustomerContractPeriodEO.getCustomerContractCondition())) {
			throw new IllegalArgumentException("Both customer contract periods have to been connected to the same customer contract condition!");
		}

		Collection<BCcCustomerContractCarModelBonusEO> sourceCustomerContractCarModelBonusCollection = aSourceCustomerContractPeriodEO.getCustomerContractCarModelBonusCollection();
		for (BCcCustomerContractCarModelBonusEO sourceCustomerContractCarModelBonusEO : sourceCustomerContractCarModelBonusCollection) {

			BCcCustomerContractCarModelBonusEO newCustomerContractCarModelBonusEO = new BCcCustomerContractCarModelBonusEO();
			newCustomerContractCarModelBonusEO.setCustomerContractPeriod(aTargetCustomerContractPeriodEO);
			newCustomerContractCarModelBonusEO.setCustomerContractConditionCarModel(sourceCustomerContractCarModelBonusEO.getCustomerContractConditionCarModel());
			newCustomerContractCarModelBonusEO.setCarModelComment(sourceCustomerContractCarModelBonusEO.getCarModelComment());
			newCustomerContractCarModelBonusEO.setCarCount(sourceCustomerContractCarModelBonusEO.getCarCount());
			newCustomerContractCarModelBonusEO.setDiscount(sourceCustomerContractCarModelBonusEO.getDiscount());
			newCustomerContractCarModelBonusEO.setBonus(sourceCustomerContractCarModelBonusEO.getBonus());
			newCustomerContractCarModelBonusEO.setVolumeBonus(sourceCustomerContractCarModelBonusEO.getVolumeBonus());
			newCustomerContractCarModelBonusEO.setActionBonus(sourceCustomerContractCarModelBonusEO.getActionBonus());
			newCustomerContractCarModelBonusEO.setBonusComment(sourceCustomerContractCarModelBonusEO.getBonusComment());
			newCustomerContractCarModelBonusEO.setAdvertisingSubsidy(sourceCustomerContractCarModelBonusEO.getAdvertisingSubsidy());

			newCustomerContractCarModelBonusEO = insertCustomerContractCarModelBonus(newCustomerContractCarModelBonusEO);

			Collection<BCcCustomerContractCarModelBonusAdvertisingSubsidyEO> customerContractCarModelBonusAdvertisingSubsidyCollection = sourceCustomerContractCarModelBonusEO.getCustomerContractCarModelBonusAdvertisingSubsidyCollection();
			for (BCcCustomerContractCarModelBonusAdvertisingSubsidyEO customerContractCarModelBonusAdvertisingSubsidyEO : customerContractCarModelBonusAdvertisingSubsidyCollection) {

				BCcCustomerContractCarModelBonusAdvertisingSubsidyEO newCustomerContractCarModelBonusAdvertisingSubsidyEO = new BCcCustomerContractCarModelBonusAdvertisingSubsidyEO();
				newCustomerContractCarModelBonusAdvertisingSubsidyEO.setCustomerContractCarModelBonus(newCustomerContractCarModelBonusEO);
				newCustomerContractCarModelBonusAdvertisingSubsidyEO.setCustomerContractAdvertisingSubsidy(
						customerContractCarModelBonusAdvertisingSubsidyEO.getCustomerContractAdvertisingSubsidy());
				newCustomerContractCarModelBonusAdvertisingSubsidyEO.setAdvertisingSubsidy(customerContractCarModelBonusAdvertisingSubsidyEO.getAdvertisingSubsidy());

				insertCustomerContractCarModelBonusAdvertisingSubsidy(newCustomerContractCarModelBonusAdvertisingSubsidyEO);
			}

		}
	}

	@Override
	public void deleteAllCustomerContractCarModelBonuses(BCcCustomerContractPeriodEO aCustomerContractPeriodEO) {

		Collection<BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusCollection = aCustomerContractPeriodEO.getCustomerContractCarModelBonusCollection();
		List<BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusList = new ArrayList<>(
				customerContractCarModelBonusCollection);
		for (BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO : customerContractCarModelBonusList) {
			deleteCustomerContractCarModelBonus(customerContractCarModelBonusEO);
		}
	}

	@Override
	public BCcCustomerContractCarModelBonusAdvertisingSubsidyEO insertCustomerContractCarModelBonusAdvertisingSubsidy(
			BCcCustomerContractCarModelBonusAdvertisingSubsidyEO aCustomerContractCarModelBonusAdvertisingSubsidyEO) {

		BCcCustomerContractCarModelBonusAdvertisingSubsidyEO customerContractCarModelBonusAdvertisingSubsidyEO = insertData(
				aCustomerContractCarModelBonusAdvertisingSubsidyEO,
				true);

		BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO = customerContractCarModelBonusAdvertisingSubsidyEO.getCustomerContractCarModelBonus();
		customerContractCarModelBonusEO.getCustomerContractCarModelBonusAdvertisingSubsidyCollection().add(
				customerContractCarModelBonusAdvertisingSubsidyEO);

		return customerContractCarModelBonusAdvertisingSubsidyEO;
	}

	@Override
	public void deleteCustomerContractCarModelBonusAdvertisingSubsidy(
			BCcCustomerContractCarModelBonusAdvertisingSubsidyEO aCustomerContractCarModelBonusAdvertisingSubsidyEO) {

		BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO = aCustomerContractCarModelBonusAdvertisingSubsidyEO.getCustomerContractCarModelBonus();
		customerContractCarModelBonusEO.getCustomerContractCarModelBonusAdvertisingSubsidyCollection().remove(
				aCustomerContractCarModelBonusAdvertisingSubsidyEO);

		deleteData(aCustomerContractCarModelBonusAdvertisingSubsidyEO);
	}

	@Override
	public Date resolveMaximalCarBonusApplicationSalesContractDate(
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			Date aSalesContractStartDate,
			Date aSalesContractEndDate) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarBonusApplicationEO.class, "cba");
		criteria.createAlias(
				resolvePropertyName("cba", BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.CUSTOMER_CONTRACT_CAR_MODEL_BONUS),
				"cccmb");

		criteria.setProjection(Projections.max(resolvePropertyName("cba", BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.SALES_CONTRACT_DATE)));

		if (aCustomerContractId != null || aCustomerContractPeriodId != null) {

			criteria.createAlias(
					resolvePropertyName("cccmb", BCcgEntityMetadata.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_EO.CUSTOMER_CONTRACT_PERIOD),
					"ccp");

			if (aCustomerContractId != null) {
				criteria.add(Restrictions.eq(
						resolvePropertyName(
								"ccp",
								BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT,
								BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.CUSTOMER_CONTRACT_ID),
						aCustomerContractId));
			}
			if (aCustomerContractPeriodId != null) {
				criteria.add(Restrictions.eq(
						resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT_PERIOD_ID),
						aCustomerContractPeriodId));
			}
		}

		if (aSalesContractStartDate != null) {
			criteria.add(Restrictions.ge(
					resolvePropertyName("cba", BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.SALES_CONTRACT_DATE),
					aSalesContractStartDate));
		}
		if (aSalesContractEndDate != null) {
			criteria.add(Restrictions.le(
					resolvePropertyName("cba", BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.SALES_CONTRACT_DATE),
					aSalesContractEndDate));
		}

		criteria.add(Restrictions.eq(resolvePropertyName("cba", BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.DELETED), false));

		List<Date> recordList = findAll(criteria);
		if (!recordList.isEmpty()) {
			Date minimalStartDate = recordList.get(0);
			if (minimalStartDate != null) {
				return minimalStartDate;
			}
		}

		return null;
	}

	@Override
	public boolean resolveCustomerContractCarBonusApplicationExists(BCcDataId aCustomerContractId) {
		Integer count = resolveCustomerContractCarBonusApplicationCount(aCustomerContractId, null, null, null);
		return (count != null) && (count > 0);
	}

	@Override
	public Integer resolveCustomerContractCarBonusApplicationCount(
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractCarModelBonusId,
			BCcDataId aCustomerContractConditionCarModelId,
			BCcDataId aCarModelId,
			BCnCarBonusApplicationState... aCarBonusApplicationStates) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarBonusApplicationEO.class, "cba");

		if (aCustomerContractId != null || aCustomerContractCarModelBonusId != null || aCustomerContractConditionCarModelId != null
				|| aCarModelId != null) {
			criteria.createAlias(
					resolvePropertyName("cba", BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.CUSTOMER_CONTRACT_CAR_MODEL_BONUS),
					"cccmb");

			if (aCustomerContractId != null) {
				criteria.createAlias(
						resolvePropertyName("cccmb", BCcgEntityMetadata.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_EO.CUSTOMER_CONTRACT_PERIOD),
						"ccp");

				criteria.add(Restrictions.eq(
						resolvePropertyName(
								"ccp",
								BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT,
								BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.CUSTOMER_CONTRACT_ID),
						aCustomerContractId));
			}

			if (aCustomerContractCarModelBonusId != null) {
				criteria.add(Restrictions.eq(
						resolvePropertyName("cccmb", BCcgEntityMetadata.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_EO.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_ID),
						aCustomerContractCarModelBonusId));
			}

			if (aCustomerContractConditionCarModelId != null) {
				criteria.add(Restrictions.eq(
						resolvePropertyName(
								"cccmb",
								BCcgEntityMetadata.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_EO.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL,
								BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_EO.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_ID),
						aCustomerContractConditionCarModelId));
			}

			if (aCarModelId != null) {
				criteria.createAlias(resolvePropertyName(
						"cccmb",
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_EO.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL), "ccccm");

				criteria.add(Restrictions.eq(resolvePropertyName(
						"ccccm",
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_EO.CAR_MODEL,
						BCcgEntityMetadata.CAR_MODEL_EO.CAR_MODEL_ID), aCarModelId));
			}
		}

		criteria.add(Restrictions.eq(resolvePropertyName("cba", BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.DELETED), false));
		if (aCarBonusApplicationStates != null && (aCarBonusApplicationStates.length > 0)) {
			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName("cba", BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.CAR_BONUS_APPLICATION_STATE),
					aCarBonusApplicationStates));
		}

		Long count = getCount(criteria);
		return count == null ? 0 : count.intValue();
	}

	@Override
	public Integer resolveExportedCustomerContractAdvertisingSubsidyCarBonusApplicationCount(
			BCcDataId aCustomerContractId,
			BCnCustomerContractAdvertisingSubsidyType aAdvertisingSubsidyType) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarBonusApplicationEO.class, "cba");
		criteria.createAlias(
				resolvePropertyName("cba", BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.CUSTOMER_CONTRACT_CAR_MODEL_BONUS),
				"cccmb");
		criteria.createAlias(
				resolvePropertyName("cccmb", BCcgEntityMetadata.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_EO.CUSTOMER_CONTRACT_PERIOD),
				"ccp");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ccp",
						BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.CUSTOMER_CONTRACT_ID),
				aCustomerContractId));

		DetachedCriteria exportCriteria = DetachedCriteria.forClass(BCcCarBonusApplicationAdvertisingSubsidyExportEO.class, "ase");

		exportCriteria.setProjection(Projections.id());

		exportCriteria.add(Restrictions.eqProperty(
				resolvePropertyName(
						"ase",
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_EO.CAR_BONUS_APPLICATION,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.CAR_BONUS_APPLICATION_ID),
				resolvePropertyName("cba", BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.CAR_BONUS_APPLICATION_ID)));
		if (aAdvertisingSubsidyType != null) {
			exportCriteria.add(Restrictions.eq(
					resolvePropertyName("ase", BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_EO.ADVERTISING_SUBSIDY_TYPE),
					aAdvertisingSubsidyType));
		}

		criteria.add(Subqueries.exists(exportCriteria));

		Long count = getCount(criteria);
		return count == null ? 0 : count.intValue();
	}

	/* Customer contract employee certificate */

	@Override
	public BCcCustomerContractEmployeeCertificateEO getCustomerContractEmployeeCertificate(
			BCcDataId aCustomerContractEmployeeCertificateId,
			LockMode aLockMode) {

		BCcCustomerContractEmployeeCertificateEO employeeCertificateEO = resolveData(
				BCcCustomerContractEmployeeCertificateEO.class,
				aCustomerContractEmployeeCertificateId,
				aLockMode);
		return employeeCertificateEO;
	}

	@Override
	public BCcCustomerContractEmployeeCertificateEO insertCustomerContractEmployeeCertificate(
			BCcCustomerContractEmployeeCertificateEO aCustomerContractEmployeeCertificateEO) {

		BCcCustomerContractEO customerContractEO = aCustomerContractEmployeeCertificateEO.getCustomerContract();

		customerContractEO.getCustomerContractEmployeeCertificateCollection().add(aCustomerContractEmployeeCertificateEO);
		BCcCustomerContractEmployeeCertificateEO customerContractEmployeeCertificateEO = insertData(
				aCustomerContractEmployeeCertificateEO,
				true);

		return customerContractEmployeeCertificateEO;
	}

	@Override
	public void deleteCustomerContractEmployeeCertificate(BCcCustomerContractEmployeeCertificateEO aCustomerContractEmployeeCertificateEO) {

		BCcCustomerContractEO customerContractEO = aCustomerContractEmployeeCertificateEO.getCustomerContract();

		customerContractEO.getCustomerContractEmployeeCertificateCollection().remove(aCustomerContractEmployeeCertificateEO);
		deleteData(aCustomerContractEmployeeCertificateEO);
	}

	@Override
	public List<BCiCustomerContractEmployeeCertificateItemOTO> getCustomerContractEmployeeCertificateItemList(
			BCcDataId aCustomerId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerContractEmployeeCertificateForGridCriteriaBuilder criteriaBuilder = createCustomerContractEmployeeCertificateForGridCriteriaBuilder(
				aCustomerId);
		BCcDetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);

		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdCustomerContractEmployeeCertificateItemOTO.class));

		List<BCiCustomerContractEmployeeCertificateItemOTO> list = findByCriteria(criteria, aDataFilter);

		return list;
	}

	@Override
	public Long getCustomerContractEmployeeCertificateItemCount(
			BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerContractEmployeeCertificateForGridCriteriaBuilder criteriaBuilder = createCustomerContractEmployeeCertificateForGridCriteriaBuilder(
				aCustomerId);
		BCcDetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		Long count = this.getCount(criteria);

		return count;
	}

	private BCcCustomerContractEmployeeCertificateForGridCriteriaBuilder createCustomerContractEmployeeCertificateForGridCriteriaBuilder(
			BCcDataId aCustomerId) {
		return new BCcCustomerContractEmployeeCertificateForGridCriteriaBuilder(aCustomerId);
	}

	/* Customer performance */

	@Override
	public List<BCiCustomerPerformanceItemOTO> getCustomerPerformanceItemList(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCnCustomerType[] aCustomerTypes,
			Boolean aCustomerClassificationExists,
			Date aLastCustomerContractMinimalDate,
			BCiDataFilterITO<?> aDataFilter, boolean aIncludeTotal) {

		BCcCustomerPerformanceForGridCriteriaBuilder criteriaBuilder = createCustomerPerformanceForGridCriteriaBuilder(
				aMandantId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				aCustomerTypes,
				aCustomerClassificationExists,
				aLastCustomerContractMinimalDate);

		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdCustomerPerformanceItemOTO.class));

		List<BCiCustomerPerformanceItemOTO> list = findByCriteria(criteria, aDataFilter);

		if (aIncludeTotal) {
			/* Summary item */
			BCiCustomerPerformanceItemOTO summaryItemOTO = resolveCustomerPerformanceTotalItem(
					aMandantId,
					aDealerIds,
					aIsDealerBroker,
					aExcludedCustomerIds,
					aCustomerDealerConditions,
					aCustomerTypes,
					aCustomerClassificationExists,
					aLastCustomerContractMinimalDate,
					criteriaBuilder.getCustomerPerformanceGridEntityAlias(),
					criteriaBuilder.getAliasFieldNameMap(),
					aDataFilter);
			list.add(0, summaryItemOTO);
		}

		return list;
	}

	@Override
	public Long getCustomerPerformanceItemCount(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCnCustomerType[] aCustomerTypes,
			Boolean aCustomerClassificationExists,
			Date aLastCustomerContractMinimalDate,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerPerformanceForGridCriteriaBuilder criteriaBuilder = createCustomerPerformanceForGridCriteriaBuilder(
				aMandantId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				aCustomerTypes,
				aCustomerClassificationExists,
				aLastCustomerContractMinimalDate);

		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);
		Long count = this.getCount(criteria);

		return count;
	}

	private BCcCustomerPerformanceForGridCriteriaBuilder createCustomerPerformanceForGridCriteriaBuilder(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCnCustomerType[] aCustomerTypes,
			Boolean aCustomerClassificationExists,
			Date aLastCustomerContractMinimalDate) {

		return new BCcCustomerPerformanceForGridCriteriaBuilder(
				aMandantId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				aCustomerTypes,
				aCustomerClassificationExists,
				aLastCustomerContractMinimalDate);

	}

	private void appendCustomerPerformanceConditions(
			DetachedCriteria aCriteria,
			BCnCustomerType[] aCustomerTypes,
			Boolean aCustomerClassificationExists,
			Date aLastCustomerContractMinimalDate,
			String aCustomerPerformanceGridEntity) {

		if ((aCustomerTypes != null) && (aCustomerTypes.length > 0)) {
			aCriteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName(aCustomerPerformanceGridEntity, BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CUSTOMER_TYPE),
					aCustomerTypes));

		}
		if (aCustomerClassificationExists != null) {
			if (aCustomerClassificationExists) {
				aCriteria.add(Restrictions.isNotNull(resolvePropertyName(
						aCustomerPerformanceGridEntity,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CUSTOMER_CLASSIFICATION_NAME)));
			}
			else {
				aCriteria.add(Restrictions.isNull(resolvePropertyName(
						aCustomerPerformanceGridEntity,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CUSTOMER_CLASSIFICATION_NAME)));
			}
		}
		if (aLastCustomerContractMinimalDate != null) {
			aCriteria.createAlias(
					resolvePropertyName(aCustomerPerformanceGridEntity, BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CUSTOMER),
					"c");
			aCriteria.createAlias(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.LAST_CUSTOMER_CONTRACT), "lcc");

			Disjunction disjunction = Restrictions.disjunction();

			disjunction.add(Restrictions.ge(
					resolvePropertyName("lcc", BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.VALID_SINCE),
					aLastCustomerContractMinimalDate));
			disjunction.add(Restrictions.ge(
					resolvePropertyName("lcc", BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.VALID_UNTIL),
					aLastCustomerContractMinimalDate));

			aCriteria.add(disjunction);
		}

	}

	private BCiCustomerPerformanceItemOTO resolveCustomerPerformanceTotalItem(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCnCustomerType[] aCustomerTypes,
			Boolean aCustomerClassificationExists,
			Date aLastCustomerContractMinimalDate,
			String aCustomerPerformanceGridEntityAlias,
			Map<String, String> aAliasFieldNameMap,
			BCiDataFilterITO<?> aDataFilter) {

		final String sumAlias = "SUM";

		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.sum(resolvePropertyName(
						aCustomerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.PREVIOUS_YEAR_FIRST_REGISTRATION_DATE_BASED_APPLICATIONS)),
				resolveFieldAlias(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.PREVIOUS_YEAR_FIRST_REGISTRATION_DATE_BASED_APPLICATIONS,
						sumAlias));
		projectionList.add(
				Projections.sum(resolvePropertyName(
						aCustomerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.PREVIOUS_YEAR_SALES_CONTRACT_DATE_BASED_APPLICATIONS)),
				resolveFieldAlias(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.PREVIOUS_YEAR_SALES_CONTRACT_DATE_BASED_APPLICATIONS,
						sumAlias));
		projectionList.add(
				Projections.sum(resolvePropertyName(
						aCustomerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CURRENT_QUARTER_SALES_TARGET)),
				resolveFieldAlias(BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_QUARTER_SALES_TARGET, sumAlias));
		projectionList.add(
				Projections.sum(resolvePropertyName(
						aCustomerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CURRENT_QUARTER_FIRST_REGISTRATION_DATE_BASED_APPLICATIONS)),
				resolveFieldAlias(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_QUARTER_FIRST_REGISTRATION_DATE_BASED_APPLICATIONS,
						sumAlias));
		projectionList.add(
				Projections.sum(resolvePropertyName(
						aCustomerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CURRENT_QUARTER_SALES_CONTRACT_DATE_BASED_APPLICATIONS)),
				resolveFieldAlias(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_QUARTER_SALES_CONTRACT_DATE_BASED_APPLICATIONS,
						sumAlias));
		projectionList.add(
				Projections.sum(resolvePropertyName(
						aCustomerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CURRENT_YEAR_SALES_TARGET)),
				resolveFieldAlias(BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_YEAR_SALES_TARGET, sumAlias));
		projectionList.add(
				Projections.sum(resolvePropertyName(
						aCustomerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CURRENT_YEAR_FIRST_REGISTRATION_DATE_BASED_APPLICATIONS)),
				resolveFieldAlias(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_YEAR_FIRST_REGISTRATION_DATE_BASED_APPLICATIONS,
						sumAlias));
		projectionList.add(
				Projections.sum(resolvePropertyName(
						aCustomerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CURRENT_YEAR_SALES_CONTRACT_DATE_BASED_APPLICATIONS)),
				resolveFieldAlias(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_YEAR_SALES_CONTRACT_DATE_BASED_APPLICATIONS,
						sumAlias));
		projectionList.add(
				Projections.sum(resolvePropertyName(
						aCustomerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.NEXT_YEAR_SALES_TARGET)),
				resolveFieldAlias(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.NEXT_YEAR_SALES_TARGET,
						sumAlias));

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerPerformanceForGridEO.class, aCustomerPerformanceGridEntityAlias);
		criteria.setProjection(projectionList);

		BCsFilterDAOHelper.addFilterCriteria(criteria, aDataFilter, null, aAliasFieldNameMap);

		BCsCustomerDaoUtils.appendCustomerConditions(
				criteria,
				aMandantId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				resolvePropertyName(
						aCustomerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				resolvePropertyName(
						aCustomerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.DEALER_ID),
				resolvePropertyName(
						aCustomerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CUSTOMER_ID),
				resolvePropertyName(
						aCustomerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CUSTOMER_TYPE),
				resolvePropertyName(
						aCustomerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.BROKER_FOR_DEALER_ID)
		);

		appendCustomerPerformanceConditions(
				criteria,
				aCustomerTypes,
				aCustomerClassificationExists,
				aLastCustomerContractMinimalDate,
				aCustomerPerformanceGridEntityAlias);

		criteria.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);

		List<Map<String, Object>> summaryList = findAll(criteria);

		BCigdCustomerPerformanceItemOTO customerPerformanceItemOTO = new BCcgdCustomerPerformanceItemOTO();
		customerPerformanceItemOTO.setIsTotal(true);

		customerPerformanceItemOTO.setCustomerId(null);
		customerPerformanceItemOTO.setBusinessCustomerNumber(null);
		customerPerformanceItemOTO.setCustomerName(null);
		customerPerformanceItemOTO.setStreet(null);
		customerPerformanceItemOTO.setStreetNumber(null);
		customerPerformanceItemOTO.setCity(null);
		customerPerformanceItemOTO.setZip(null);
		customerPerformanceItemOTO.setDealerId(null);
		customerPerformanceItemOTO.setDealerNumber(null);
		customerPerformanceItemOTO.setDealerName(null);
		customerPerformanceItemOTO.setResponsibleSalesAreaKamUserName(null);
		customerPerformanceItemOTO.setIsNewCustomer(null);
		customerPerformanceItemOTO.setCustomerType(null);
		customerPerformanceItemOTO.setIsDirectCustomerCare(null);
		customerPerformanceItemOTO.setCustomerClassificationName(null);
		customerPerformanceItemOTO.setCustomerRelationType(null);
		customerPerformanceItemOTO.setContractTypeName(null);
		customerPerformanceItemOTO.setContractUsageType(null);
		customerPerformanceItemOTO.setContractState(null);
		customerPerformanceItemOTO.setContractValidUntil(null);

		Map<String, Object> summaryMap;
		if (summaryList.isEmpty()) {
			summaryMap = Collections.emptyMap();
		}
		else {
			summaryMap = summaryList.get(0);
		}

		Integer previousYearFistRegistrationDateBasedApplications = BCsCommonUtils.coalesce(
				(Long) summaryMap.get(resolveFieldAlias(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.PREVIOUS_YEAR_FIRST_REGISTRATION_DATE_BASED_APPLICATIONS,
						sumAlias)),
				0L).intValue();
		Integer previousYearSalesContractDateBasedApplications = BCsCommonUtils.coalesce(
				(Long) summaryMap.get(resolveFieldAlias(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.PREVIOUS_YEAR_SALES_CONTRACT_DATE_BASED_APPLICATIONS,
						sumAlias)),
				0L).intValue();

		customerPerformanceItemOTO.setPreviousYearFirstRegistrationDateBasedApplications(previousYearFistRegistrationDateBasedApplications);
		customerPerformanceItemOTO.setPreviousYearSalesContractDateBasedApplications(previousYearSalesContractDateBasedApplications);

		Integer currentQuarterSalesTarget = BCsCommonUtils.coalesce(
				(Long) summaryMap.get(resolveFieldAlias(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_QUARTER_SALES_TARGET,
						sumAlias)),
				0L).intValue();
		Integer currentQuarterFistRegistrationDateBasedApplications = BCsCommonUtils.coalesce(
				(Long) summaryMap.get(resolveFieldAlias(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_QUARTER_FIRST_REGISTRATION_DATE_BASED_APPLICATIONS,
						sumAlias)),
				0L).intValue();
		Integer currentQuarterSalesContractDateBasedApplications = BCsCommonUtils.coalesce(
				(Long) summaryMap.get(resolveFieldAlias(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_QUARTER_SALES_CONTRACT_DATE_BASED_APPLICATIONS,
						sumAlias)),
				0L).intValue();

		BigDecimal currentQuarterFistRegistrationDateBasedPercentage = BCsCommonUtils.calculatePercentage(
				currentQuarterFistRegistrationDateBasedApplications,
				currentQuarterSalesTarget);
		BigDecimal currentQuarterSalesContractDateBasedPercentage = BCsCommonUtils.calculatePercentage(
				currentQuarterSalesContractDateBasedApplications,
				currentQuarterSalesTarget);

		customerPerformanceItemOTO.setCurrentQuarterSalesTarget(currentQuarterSalesTarget);
		customerPerformanceItemOTO.setCurrentQuarterFirstRegistrationDateBasedApplications(currentQuarterFistRegistrationDateBasedApplications);
		customerPerformanceItemOTO.setCurrentQuarterSalesContractDateBasedApplications(currentQuarterSalesContractDateBasedApplications);
		customerPerformanceItemOTO.setCurrentQuarterFirstRegistrationDateBasedPercentage(currentQuarterFistRegistrationDateBasedPercentage);
		customerPerformanceItemOTO.setCurrentQuarterSalesContractDateBasedPercentage(currentQuarterSalesContractDateBasedPercentage);

		Integer currentYearSalesTarget = BCsCommonUtils.coalesce(
				(Long) summaryMap.get(resolveFieldAlias(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_YEAR_SALES_TARGET,
						sumAlias)),
				0L).intValue();
		Integer currentYearFistRegistrationDateBasedApplications = BCsCommonUtils.coalesce(
				(Long) summaryMap.get(resolveFieldAlias(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_YEAR_FIRST_REGISTRATION_DATE_BASED_APPLICATIONS,
						sumAlias)),
				0L).intValue();
		Integer currentYearSalesContractDateBasedApplications = BCsCommonUtils.coalesce(
				(Long) summaryMap.get(resolveFieldAlias(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_YEAR_SALES_CONTRACT_DATE_BASED_APPLICATIONS,
						sumAlias)),
				0L).intValue();

		BigDecimal currentYearFistRegistrationDateBasedPercentage = BCsCommonUtils.calculatePercentage(
				currentYearFistRegistrationDateBasedApplications,
				currentYearSalesTarget);
		BigDecimal currentYearSalesContractDateBasedPercentage = BCsCommonUtils.calculatePercentage(
				currentYearSalesContractDateBasedApplications,
				currentYearSalesTarget);

		customerPerformanceItemOTO.setCurrentYearSalesTarget(currentYearSalesTarget);
		customerPerformanceItemOTO.setCurrentYearFirstRegistrationDateBasedApplications(currentYearFistRegistrationDateBasedApplications);
		customerPerformanceItemOTO.setCurrentYearSalesContractDateBasedApplications(currentYearSalesContractDateBasedApplications);
		customerPerformanceItemOTO.setCurrentYearFirstRegistrationDateBasedPercentage(currentYearFistRegistrationDateBasedPercentage);
		customerPerformanceItemOTO.setCurrentYearSalesContractDateBasedPercentage(currentYearSalesContractDateBasedPercentage);

		Integer nextYearSalesTarget = BCsCommonUtils.coalesce(
				(Long) summaryMap.get(resolveFieldAlias(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.NEXT_YEAR_SALES_TARGET,
						sumAlias)),
				0L).intValue();

		customerPerformanceItemOTO.setNextYearSalesTarget(nextYearSalesTarget);

		return customerPerformanceItemOTO;
	}

	@Override
	public BCcCustomerSalesTargetEO insertCustomerSalesTarget(BCcCustomerSalesTargetEO aCustomerSalesTargetEO) {

		BCcCustomerSalesTargetEO customerSalesTargetEO = insertData(aCustomerSalesTargetEO, true);

		BCcCustomerEO customerEO = aCustomerSalesTargetEO.getCustomer();
		customerEO.getCustomerSalesTargetCollection().add(customerSalesTargetEO);

		return customerSalesTargetEO;

	}

	@Override
	public void deleteCustomerSalesTarget(BCcCustomerSalesTargetEO aCustomerSalesTargetEO) {

		BCcCustomerEO customerEO = aCustomerSalesTargetEO.getCustomer();
		customerEO.getCustomerSalesTargetCollection().remove(aCustomerSalesTargetEO);

		deleteData(aCustomerSalesTargetEO);
	}

	@Override
	public List<BCcCustomerSalesTargetEO> getCustomerSalesTargetList(BCcDataId aCustomerId, Integer... aYears) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerSalesTargetEO.class, "cst");

		if (aCustomerId != null) {
			criteria.add(Restrictions.eq(resolvePropertyName(
					"cst",
					BCcgEntityMetadata.CUSTOMER_SALES_TARGET_EO.CUSTOMER,
					BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID), aCustomerId));
		}

		if ((aYears != null) && (aYears.length > 0)) {
			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName("cst", BCcgEntityMetadata.CUSTOMER_SALES_TARGET_EO.YEAR),
					aYears));
		}

		List<BCcCustomerSalesTargetEO> result = findAll(criteria);

		return result;
	}

	@Override
	public Long countCustomerSalesTargets(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId aCustomerId,
			BCnCustomerType[] aCustomerTypes,
			BCcDataId aCustomerClassificationId,
			Boolean aIsNewCustomer,
			BCcDataId aCustomerContractTypeId,
			Date aLastCustomerContractMinimalDate,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			Integer aYear, Integer[] aMonths) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerSalesTargetEO.class, "cst");

		criteria.createAlias(resolvePropertyName("cst", BCcgEntityMetadata.CUSTOMER_SALES_TARGET_EO.CUSTOMER), "c");

		appendCustomerListConditions(
				criteria,
				"c",
				aMandantId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				aCustomerTypes,
				null,
				aResponsibleSalesAreaKamUserIds,
				aCustomerClassificationId,
				null,
				null,
				null,
				aCustomerContractTypeId,
				aLastCustomerContractMinimalDate,
				null,
				null);

		if (aCustomerId != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID), aCustomerId));
		}

		if (aIsNewCustomer != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.IS_NEW_CUSTOMER), aIsNewCustomer));
		}

		if (aYear != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName("cst", BCcgEntityMetadata.CUSTOMER_SALES_TARGET_EO.YEAR),
					aYear));
		}

		if ((aMonths != null) && (aMonths.length > 0)) {
			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName("cst", BCcgEntityMetadata.CUSTOMER_SALES_TARGET_EO.MONTH),
					aMonths));
		}

		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(Projections.sum(resolvePropertyName("cst", BCcgEntityMetadata.CUSTOMER_SALES_TARGET_EO.SALES_TARGET)));

		criteria.setProjection(projectionList);

		List<Long> recordList = findAll(criteria);
		if (recordList.isEmpty()) {
			return null;
		}

		Long sum = recordList.get(0);
		return sum;
	}

	/* External customer */

	@Override
	public BCcExternalCustomerEO getExternalCustomer(BCcDataId aExternalCustomerId, LockMode aLockMode) {
		BCcExternalCustomerEO data = resolveData(BCcExternalCustomerEO.class, aExternalCustomerId, aLockMode);
		return data;
	}

	@Override
	public BCcExternalCustomerEO findExternalCustomer(BCcDataId aExternalSystemId, String aExternalCustomerIdent) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCustomerEO.class, "ec");

		criteria.add(Restrictions.eq(
				resolvePropertyName("ec", BCcgEntityMetadata.EXTERNAL_CUSTOMER_EO.EXTERNAL_CUSTOMER_IDENT),
				aExternalCustomerIdent));

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ec",
						BCcgEntityMetadata.EXTERNAL_CUSTOMER_EO.EXTERNAL_SYSTEM,
						BCcgEntityMetadata.EXTERNAL_SYSTEM_EO.EXTERNAL_SYSTEM_ID),
				aExternalSystemId));

		BCcExternalCustomerEO externalCustomerEO = findUniqueByCriteria(BCcExternalCustomerEO.class, false, criteria);
		return externalCustomerEO;
	}

	@Override
	public BCcExternalCustomerEO findExternalCustomer(BCcDataId aExternalSystemId, BCcDataId aCustomerId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCustomerEO.class, "ec");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ec",
						BCcgEntityMetadata.EXTERNAL_CUSTOMER_EO.CUSTOMER,
						BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID),
				aCustomerId));

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ec",
						BCcgEntityMetadata.EXTERNAL_CUSTOMER_EO.EXTERNAL_SYSTEM,
						BCcgEntityMetadata.EXTERNAL_SYSTEM_EO.EXTERNAL_SYSTEM_ID),
				aExternalSystemId));

		BCcExternalCustomerEO externalCustomerEO = findUniqueByCriteria(BCcExternalCustomerEO.class, false, criteria);
		return externalCustomerEO;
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

	/* External customer person */
	@Override
	public BCcExternalCustomerPersonEO getExternalCustomerPerson(BCcDataId aExternalCustomerPersonId, LockMode aLockMode) {
		BCcExternalCustomerPersonEO data = resolveData(BCcExternalCustomerPersonEO.class, aExternalCustomerPersonId, aLockMode);
		return data;
	}

	@Override
	public BCcExternalCustomerPersonEO findExternalCustomerPerson(BCcDataId aExternalSystemId, String aExternalCustomerPersonIdent) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCustomerPersonEO.class, "ecp");

		criteria.add(Restrictions.eq(
				resolvePropertyName("ecp", BCcgEntityMetadata.EXTERNAL_CUSTOMER_PERSON_EO.EXTERNAL_CUSTOMER_PERSON_IDENT),
				aExternalCustomerPersonIdent));
		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ecp",
						BCcgEntityMetadata.EXTERNAL_CUSTOMER_PERSON_EO.EXTERNAL_SYSTEM,
						BCcgEntityMetadata.EXTERNAL_SYSTEM_EO.EXTERNAL_SYSTEM_ID),
				aExternalSystemId));

		BCcExternalCustomerPersonEO externalCustomerPersonEO = findUniqueByCriteria(BCcExternalCustomerPersonEO.class, false, criteria);
		return externalCustomerPersonEO;
	}

	@Override
	public BCcExternalCustomerPersonEO insertExternalCustomerPerson(BCcExternalCustomerPersonEO aExternalCustomerPersonEO) {

		BCcExternalCustomerPersonEO externalCustomerPersonEO = insertData(aExternalCustomerPersonEO, true);
		BCcCustomerPersonEO customerPersonEO = externalCustomerPersonEO.getCustomerPerson();
		customerPersonEO.getExternalCustomerPersonCollection().add(externalCustomerPersonEO);

		return externalCustomerPersonEO;
	}

	@Override
	public List<String> getCustomerOrCustomerPersonZipCodeList(
			BCcDataId aMandantId,
			String aZipCodeEquals,
			String aZipCodeBeginsWith,
			String aStartZipCode,
			String aEndZipCode) {

		DetachedCriteria customerCriteria = DetachedCriteria.forClass(BCcCustomerEO.class, "c");
		customerCriteria.createAlias(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.DEALER), "d");

		customerCriteria.setProjection(Projections.groupProperty(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.ZIP)));

		customerCriteria.add(Restrictions.eq(resolvePropertyName(
				"d",
				BCcgEntityMetadata.DEALER_EO.MANDANT,
				BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));

		customerCriteria.add(Restrictions.isNotNull(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.ZIP)));

		Disjunction cDisjunction = Restrictions.disjunction();

		if (aZipCodeEquals != null) {
			cDisjunction.add(Restrictions.eq(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.ZIP), aZipCodeEquals));
		}

		if (aZipCodeBeginsWith != null) {
			cDisjunction.add(Restrictions.ilike(
					resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.ZIP),
					aZipCodeBeginsWith,
					MatchMode.START));
		}

		if ((aStartZipCode != null) && (aEndZipCode != null)) {
			cDisjunction.add(Restrictions.between(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.ZIP), aStartZipCode, aEndZipCode));
		}

		customerCriteria.add(cDisjunction);

		List<String> customerZipCodeList = findAll(customerCriteria);

		DetachedCriteria customerPersonCriteria = DetachedCriteria.forClass(BCcCustomerPersonEO.class, "cp");
		customerPersonCriteria.createAlias(resolvePropertyName("cp", BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER), "c");
		customerPersonCriteria.createAlias(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.DEALER), "d");

		customerPersonCriteria.setProjection(Projections.groupProperty(resolvePropertyName("cp", BCcgEntityMetadata.CUSTOMER_PERSON_EO.ZIP)));

		customerPersonCriteria.add(Restrictions.eq(resolvePropertyName(
				"d",
				BCcgEntityMetadata.DEALER_EO.MANDANT,
				BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));

		customerPersonCriteria.add(Restrictions.isNotNull(resolvePropertyName("cp", BCcgEntityMetadata.CUSTOMER_PERSON_EO.ZIP)));

		Disjunction cpDisjunction = Restrictions.disjunction();

		if (aZipCodeEquals != null) {
			cpDisjunction.add(Restrictions.eq(resolvePropertyName("cp", BCcgEntityMetadata.CUSTOMER_PERSON_EO.ZIP), aZipCodeEquals));
		}

		if (aZipCodeBeginsWith != null) {
			cpDisjunction.add(Restrictions.ilike(
					resolvePropertyName("cp", BCcgEntityMetadata.CUSTOMER_PERSON_EO.ZIP),
					aZipCodeBeginsWith,
					MatchMode.START));
		}

		if ((aStartZipCode != null) && (aEndZipCode != null)) {
			cpDisjunction.add(Restrictions.between(
					resolvePropertyName("cp", BCcgEntityMetadata.CUSTOMER_PERSON_EO.ZIP),
					aStartZipCode,
					aEndZipCode));
		}

		customerPersonCriteria.add(cpDisjunction);

		List<String> customerPersonZipCodeList = findAll(customerPersonCriteria);

		Set<String> zipCodeSet = new HashSet<>();
		zipCodeSet.addAll(customerZipCodeList);
		zipCodeSet.addAll(customerPersonZipCodeList);

		List<String> zipCodeList = new ArrayList<>(zipCodeSet);

		Collections.sort(zipCodeList);

		return zipCodeList;
	}

}
