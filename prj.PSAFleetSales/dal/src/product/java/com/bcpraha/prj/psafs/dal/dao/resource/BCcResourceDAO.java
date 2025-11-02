package com.bcpraha.prj.psafs.dal.dao.resource;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Disjunction;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.Subqueries;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.news.BCcNewsDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcResourceDataEO;
import com.bcpraha.prj.psafs.dal.eo.task.BCcTaskDocumentHistoryEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcResourceDAO}
 * </p>
 * <p>
 * Description: Resource DAO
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
public class BCcResourceDAO extends BCcCommonDAO implements BCiResourceDAO {

	@Override
	public BCcDocumentEO getDocument(BCcDataId aDocumentId) {
		BCcDocumentEO documentEO = resolveData(BCcDocumentEO.class, aDocumentId, LockMode.NONE);
		return documentEO;
	}

	@Override
	public BCcDocumentEO insertDocument(BCcDocumentEO aDocumentEO) {
		BCcDocumentEO documentEO = insertData(aDocumentEO, true);
		return documentEO;
	}

	@Override
	public void deleteDocument(BCcDocumentEO aDocumentEO) {
		BCcResourceDataEO resourceDataEO = aDocumentEO.getResourceData();

		deleteData(aDocumentEO);
		deleteData(resourceDataEO);
	}

	@Override
	public List<BCcDocumentEO> getDocumentList(Date aCreateStartDate, Date aCreateEndDate, Boolean aIsTemporal, Boolean aUnusedDocuments) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcDocumentEO.class, "d");

		if (aCreateStartDate != null) {
			criteria.add(Restrictions.ge(resolvePropertyName("d", BCcgEntityMetadata.DOCUMENT_EO.CREATE_DATE), aCreateStartDate));
		}
		if (aCreateEndDate != null) {
			criteria.add(Restrictions.le(resolvePropertyName("d", BCcgEntityMetadata.DOCUMENT_EO.CREATE_DATE), aCreateEndDate));
		}
		if (aIsTemporal != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("d", BCcgEntityMetadata.DOCUMENT_EO.TEMPORAL), aIsTemporal));
		}
		if (aUnusedDocuments != null) {

			String docIdPropName = resolvePropertyName("d", BCcgEntityMetadata.DOCUMENT_EO.DOCUMENT_ID);

			DetachedCriteria contactCriterion = createDocumentMatchCriterion(
					BCcContactDocumentEO.class,
					BCcgEntityMetadata.CONTACT_DOCUMENT_EO.DOCUMENT,
					"cod",
					docIdPropName);

			DetachedCriteria customerCriterion = createDocumentMatchCriterion(
					BCcCustomerDocumentEO.class,
					BCcgEntityMetadata.CUSTOMER_DOCUMENT_EO.DOCUMENT,
					"cud",
					docIdPropName);

			DetachedCriteria dealerCriterion = createDocumentMatchCriterion(
					BCcDealerDocumentEO.class,
					BCcgEntityMetadata.DEALER_DOCUMENT_EO.DOCUMENT,
					"dd",
					docIdPropName);

			DetachedCriteria newsCriterion = createDocumentMatchCriterion(
					BCcNewsDocumentEO.class,
					BCcgEntityMetadata.NEWS_DOCUMENT_EO.DOCUMENT,
					"nd",
					docIdPropName);

			DetachedCriteria taskCriterion = createDocumentMatchCriterion(
					BCcTaskDocumentHistoryEO.class,
					BCcgEntityMetadata.TASK_DOCUMENT_HISTORY_EO.DOCUMENT,
					"td",
					docIdPropName);

			DetachedCriteria extsysLogCriterion = createDocumentMatchCriterion(
					BCcExternalSystemLogEO.class,
					BCcgEntityMetadata.EXTERNAL_SYSTEM_LOG_EO.DOCUMENT,
					"esl",
					docIdPropName);

			DetachedCriteria externalSlaveCustomerCriterion = createDocumentMatchCriterion(
					BCcCustomerEO.class,
					BCcgEntityMetadata.CUSTOMER_EO.EXTERNAL_SLAVE_CUSTOMER_DOCUMENT,
					"c",
					docIdPropName);

			DetachedCriteria customerContractConditionCriterion = createDocumentMatchCriterion(
					BCcCustomerContractConditionEO.class,
					BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.DOCUMENT,
					"ccc",
					docIdPropName);

			if (aUnusedDocuments) {
				criteria.add(Subqueries.notExists(contactCriterion));
				criteria.add(Subqueries.notExists(customerCriterion));
				criteria.add(Subqueries.notExists(dealerCriterion));
				criteria.add(Subqueries.notExists(newsCriterion));
				criteria.add(Subqueries.notExists(taskCriterion));
				criteria.add(Subqueries.notExists(extsysLogCriterion));
				criteria.add(Subqueries.notExists(externalSlaveCustomerCriterion));
				criteria.add(Subqueries.notExists(customerContractConditionCriterion));
			}
			else {
				Disjunction disjunction = Restrictions.disjunction();
				disjunction.add(Subqueries.exists(contactCriterion));
				disjunction.add(Subqueries.exists(customerCriterion));
				disjunction.add(Subqueries.exists(dealerCriterion));
				disjunction.add(Subqueries.exists(newsCriterion));
				disjunction.add(Subqueries.exists(taskCriterion));
				disjunction.add(Subqueries.exists(extsysLogCriterion));
				disjunction.add(Subqueries.exists(externalSlaveCustomerCriterion));
				disjunction.add(Subqueries.exists(customerContractConditionCriterion));
				criteria.add(disjunction);
			}
		}

		List<BCcDocumentEO> documentList = findAll(criteria);
		return documentList;
	}

	private DetachedCriteria createDocumentMatchCriterion(
			Class<? extends BCcCommonPersistentEO> aClass,
			String aDocumentField,
			String aDataDocumentAlias,
			String aDocumentIdPropName) {

		DetachedCriteria criterion = DetachedCriteria.forClass(aClass, aDataDocumentAlias);
		criterion.setProjection(Projections.id());
		criterion.add(Restrictions.eqProperty(resolvePropertyName(
				aDataDocumentAlias,
				aDocumentField,
				BCcgEntityMetadata.DOCUMENT_EO.DOCUMENT_ID), aDocumentIdPropName));
		return criterion;
	}
}
