package com.bcpraha.prj.psafs.dal.dao.customer;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import java.util.List;

import org.hibernate.LockMode;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.Subqueries;
import org.hibernate.sql.JoinType;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCcgdCustomerSelectionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCcgdCustomerSelectionMemberItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerSelectionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerSelectionMemberItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCustomerInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSelectionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSelectionMemberEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerSelectionDAO}
 * </p>
 * <p>
 * Description: Customer selection DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1591 $
 * @date 13.8.2014 23:45:03
 */
@Repository
public class BCcCustomerSelectionDAO extends BCcCommonDAO implements BCiCustomerSelectionDAO {

	@Override
	public BCcCustomerSelectionEO getCustomerSelection(BCcDataId aCustomerSelectionId, LockMode aLockMode) {
		BCcCustomerSelectionEO customerSelectionEO = resolveData(BCcCustomerSelectionEO.class, aCustomerSelectionId, aLockMode);
		return customerSelectionEO;
	}

	@Override
	public BCcCustomerSelectionEO findCustomerSelection(BCcDataId aMandantId, String aCustomerSelectionName) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerSelectionEO.class, "cs");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"cs",
						BCcgEntityMetadata.CUSTOMER_SELECTION_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		criteria.add(Restrictions.eq(
				resolvePropertyName("cs", BCcgEntityMetadata.CUSTOMER_SELECTION_EO.CUSTOMER_SELECTION_NAME),
				aCustomerSelectionName));

		BCcCustomerSelectionEO customerSelectionEO = findUniqueByCriteria(BCcCustomerSelectionEO.class, false, criteria);
		return customerSelectionEO;
	}

	@Override
	public BCcCustomerSelectionEO insertCustomerSelection(BCcCustomerSelectionEO aCustomerSelectionEO) {
		BCcCustomerSelectionEO customerSelectionEO = insertData(aCustomerSelectionEO, true);
		return customerSelectionEO;
	}

	@Override
	public void deleteCustomerSelection(BCcCustomerSelectionEO aCustomerSelectionEO) {
		List<BCcCustomerSelectionMemberEO> customerSelectionMemberList = getCustomerSelectionMemberList(aCustomerSelectionEO.getCustomerSelectionId());
		for (BCcCustomerSelectionMemberEO customerSelectionMemberEO : customerSelectionMemberList) {
			deleteCustomerSelectionMember(customerSelectionMemberEO);
		}

		flush();

		deleteData(aCustomerSelectionEO);
	}

	@Override
	public List<BCcCustomerSelectionEO> resolveCustomerSelectionList(BCcDataId aMandantId, String aSearchPattern) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerSelectionEO.class, "cs");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"cs",
						BCcgEntityMetadata.CUSTOMER_SELECTION_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		if (aSearchPattern != null) {
			criteria.add(Restrictions.ilike(
					resolvePropertyName("cs", BCcgEntityMetadata.CUSTOMER_SELECTION_EO.CUSTOMER_SELECTION_NAME),
					aSearchPattern,
					MatchMode.ANYWHERE));
		}

		criteria.addOrder(Order.asc(resolvePropertyName("cs", BCcgEntityMetadata.CUSTOMER_SELECTION_EO.CUSTOMER_SELECTION_NAME)));

		List<BCcCustomerSelectionEO> customerSelectionList = findAll(criteria);
		return customerSelectionList;
	}

	@Override
	public List<BCiCustomerSelectionItemOTO> getCustomerSelectionItemList(
			BCcDataId aMandantId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerSelectionForGridCriteriaBuilder criteriaBuilder = createCustomerSelectionForGridCriteriaBuilder(
				aMandantId);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);

		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdCustomerSelectionItemOTO.class));

		List<BCiCustomerSelectionItemOTO> list = findByCriteria(criteria, aDataFilter);

		return list;
	}

	@Override
	public Long getCustomerSelectionItemCount(BCcDataId aMandantId, BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerSelectionForGridCriteriaBuilder criteriaBuilder = createCustomerSelectionForGridCriteriaBuilder(
				aMandantId);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		Long count = this.getCount(criteria);

		return count;
	}

	private BCcCustomerSelectionForGridCriteriaBuilder createCustomerSelectionForGridCriteriaBuilder(BCcDataId aMandantId) {
		return new BCcCustomerSelectionForGridCriteriaBuilder(aMandantId);
	}

	@Override
	public BCcCustomerSelectionMemberEO getCustomerSelectionMember(BCcDataId aCustomerSelectionMemberId, LockMode aLockMode) {
		BCcCustomerSelectionMemberEO customerSelectionMemberEO = resolveData(
				BCcCustomerSelectionMemberEO.class,
				aCustomerSelectionMemberId,
				aLockMode);
		return customerSelectionMemberEO;
	}

	@Override
	public BCcCustomerSelectionMemberEO findCustomerSelectionMember(
			BCcDataId aCustomerSelectionId,
			BCcDataId aCustomerId,
			BCcDataId aCustomerPersonId,
			boolean aIsPreferredCustomerPersonInterest) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerSelectionMemberEO.class, "csm");

		criteria.createAlias(
				resolvePropertyName("csm", BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_EO.CUSTOMER_PERSON),
				"cp",
				JoinType.LEFT_OUTER_JOIN);

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"csm",
						BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_EO.CUSTOMER_SELECTION,
						BCcgEntityMetadata.CUSTOMER_SELECTION_EO.CUSTOMER_SELECTION_ID),
				aCustomerSelectionId));

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"csm",
						BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_EO.CUSTOMER,
						BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID),
				aCustomerId));

		if (aCustomerPersonId == null) {
			criteria.add(Restrictions.isNull(resolvePropertyName("cp", BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER_PERSON_ID)));
		}
		else {
			criteria.add(Restrictions.eq(resolvePropertyName("cp", BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER_PERSON_ID), aCustomerPersonId));
		}
		criteria.add(Restrictions.eq(
				resolvePropertyName("csm", BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_EO.IS_PREFERRED_CUSTOMER_PERSON_INTEREST),
				aIsPreferredCustomerPersonInterest));

		BCcCustomerSelectionMemberEO customerSelectionMemberEO = findUniqueByCriteria(BCcCustomerSelectionMemberEO.class, false, criteria);
		return customerSelectionMemberEO;
	}

	@Override
	public BCcCustomerSelectionMemberEO insertCustomerSelectionMember(BCcCustomerSelectionMemberEO aCustomerSelectionMemberEO) {
		BCcCustomerSelectionMemberEO customerSelectionMemberEO = insertData(aCustomerSelectionMemberEO, true);
		return customerSelectionMemberEO;
	}

	@Override
	public void deleteCustomerSelectionMember(BCcCustomerSelectionMemberEO aCustomerSelectionMemberEO) {
		deleteData(aCustomerSelectionMemberEO);
	}

	@Override
	public List<BCcCustomerSelectionMemberEO> getCustomerSelectionMemberList(BCcDataId aCustomerSelectionId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerSelectionMemberEO.class, "csm");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"csm",
						BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_EO.CUSTOMER_SELECTION,
						BCcgEntityMetadata.CUSTOMER_SELECTION_EO.CUSTOMER_SELECTION_ID),
				aCustomerSelectionId));

		List<BCcCustomerSelectionMemberEO> recordList = findAll(criteria);
		return recordList;
	}

	@Override
	public Integer countCustomerSelectionMembers(BCcDataId aCustomerSelectionId, Boolean aCustomerPersons) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerSelectionMemberEO.class, "csm");

		criteria.createAlias(
				resolvePropertyName("csm", BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_EO.CUSTOMER_PERSON),
				"cp",
				JoinType.LEFT_OUTER_JOIN);

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"csm",
						BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_EO.CUSTOMER_SELECTION,
						BCcgEntityMetadata.CUSTOMER_SELECTION_EO.CUSTOMER_SELECTION_ID),
				aCustomerSelectionId));

		if (aCustomerPersons != null) {
			if (aCustomerPersons) {
				criteria.add(Restrictions.isNotNull(resolvePropertyName("cp", BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER_PERSON_ID)));
			}
			else {
				criteria.add(Restrictions.isNull(resolvePropertyName("cp", BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER_PERSON_ID)));
			}
		}

		Long count = getCount(criteria);
		return count == null ? null : count.intValue();
	}

	@Override
	public List<BCiCustomerSelectionMemberItemOTO> getCustomerSelectionMemberItemList(
			BCcDataId aCustomerSelectionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerSelectionMemberForGridCriteriaBuilder criteriaBuilder = createCustomerSelectionMemberForGridCriteriaBuilder(
				aCustomerSelectionId);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);

		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdCustomerSelectionMemberItemOTO.class));

		List<BCiCustomerSelectionMemberItemOTO> list = findByCriteria(criteria, aDataFilter);
		return list;
	}

	@Override
	public Long getCustomerSelectionMemberItemCount(
			BCcDataId aCustomerSelectionId, BCiDataFilterITO<?> aDataFilter) {

		BCcCustomerSelectionMemberForGridCriteriaBuilder criteriaBuilder = createCustomerSelectionMemberForGridCriteriaBuilder(
				aCustomerSelectionId);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		Long count = this.getCount(criteria);
		return count;
	}

	private BCcCustomerSelectionMemberForGridCriteriaBuilder createCustomerSelectionMemberForGridCriteriaBuilder(BCcDataId aCustomerSelectionId) {
		return new BCcCustomerSelectionMemberForGridCriteriaBuilder(aCustomerSelectionId);
	}

	@Override
	public List<BCcCustomerEO> resolveCustomerList(
			BCcDataId aCustomerSelectionId,
			BCcDataId aCustomerInterestId,
			boolean aCustomerInterestExists) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerEO.class, "c");

		DetachedCriteria customerSelectionMemberCriteria = DetachedCriteria.forClass(BCcCustomerSelectionMemberEO.class, "csm");

		customerSelectionMemberCriteria.createAlias(
				resolvePropertyName("csm", BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_EO.CUSTOMER_PERSON),
				"csmcp",
				JoinType.LEFT_OUTER_JOIN);

		customerSelectionMemberCriteria.setProjection(Projections.id());

		customerSelectionMemberCriteria.add(Restrictions.eq(
				resolvePropertyName(
						"csm",
						BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_EO.CUSTOMER_SELECTION,
						BCcgEntityMetadata.CUSTOMER_SELECTION_EO.CUSTOMER_SELECTION_ID),
				aCustomerSelectionId));

		customerSelectionMemberCriteria.add(Restrictions.eqProperty(
				resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID),
				resolvePropertyName("csm", BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_EO.CUSTOMER, BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID)));
		customerSelectionMemberCriteria.add(Restrictions.isNull(resolvePropertyName(
				"csmcp",
				BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER_PERSON_ID)));

		DetachedCriteria customerInterestCriteria = DetachedCriteria.forClass(BCcCustomerCustomerInterestEO.class, "cci");

		customerInterestCriteria.setProjection(Projections.id());

		customerInterestCriteria.add(Restrictions.eq(
				resolvePropertyName(
						"cci",
						BCcgEntityMetadata.CUSTOMER_CUSTOMER_INTEREST_EO.CUSTOMER_INTEREST,
						BCcgEntityMetadata.CUSTOMER_INTEREST_EO.CUSTOMER_INTEREST_ID),
				aCustomerInterestId));

		customerInterestCriteria.add(Restrictions.eqProperty(
				resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID),
				resolvePropertyName("cci", BCcgEntityMetadata.CUSTOMER_CUSTOMER_INTEREST_EO.CUSTOMER, BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID)));

		criteria.add(Subqueries.exists(customerSelectionMemberCriteria));
		if (aCustomerInterestExists) {
			criteria.add(Subqueries.exists(customerInterestCriteria));
		}
		else {
			criteria.add(Subqueries.notExists(customerInterestCriteria));
		}

		List<BCcCustomerEO> customerList = findAll(criteria);
		return customerList;
	}

	@Override
	public List<BCcCustomerPersonEO> resolveCustomerPersonList(
			BCcDataId aCustomerSelectionId,
			BCcDataId aCustomerInterestId,
			boolean aCustomerInterestExists) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCustomerPersonEO.class, "cp");

		DetachedCriteria customerSelectionMemberCriteria = DetachedCriteria.forClass(BCcCustomerSelectionMemberEO.class, "csm");

		customerSelectionMemberCriteria.setProjection(Projections.id());

		customerSelectionMemberCriteria.add(Restrictions.eq(
				resolvePropertyName(
						"csm",
						BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_EO.CUSTOMER_SELECTION,
						BCcgEntityMetadata.CUSTOMER_SELECTION_EO.CUSTOMER_SELECTION_ID),
				aCustomerSelectionId));

		customerSelectionMemberCriteria.add(Restrictions.eqProperty(
				resolvePropertyName("cp", BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER_PERSON_ID),
				resolvePropertyName(
						"csm",
						BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_EO.CUSTOMER_PERSON,
						BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER_PERSON_ID)));

		DetachedCriteria customerInterestCriteria = DetachedCriteria.forClass(BCcCustomerPersonInterestEO.class, "cpi");

		customerInterestCriteria.setProjection(Projections.id());

		customerInterestCriteria.add(Restrictions.eq(
				resolvePropertyName(
						"cpi",
						BCcgEntityMetadata.CUSTOMER_PERSON_INTEREST_EO.CUSTOMER_INTEREST,
						BCcgEntityMetadata.CUSTOMER_INTEREST_EO.CUSTOMER_INTEREST_ID),
				aCustomerInterestId));

		customerInterestCriteria.add(Restrictions.eqProperty(
				resolvePropertyName("cp", BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER_PERSON_ID),
				resolvePropertyName(
						"cpi",
						BCcgEntityMetadata.CUSTOMER_PERSON_INTEREST_EO.CUSTOMER_PERSON,
						BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER_PERSON_ID)));

		criteria.add(Subqueries.exists(customerSelectionMemberCriteria));
		if (aCustomerInterestExists) {
			criteria.add(Subqueries.exists(customerInterestCriteria));
		}
		else {
			criteria.add(Subqueries.notExists(customerInterestCriteria));
		}

		List<BCcCustomerPersonEO> customerPersonList = findAll(criteria);
		return customerPersonList;
	}

}
