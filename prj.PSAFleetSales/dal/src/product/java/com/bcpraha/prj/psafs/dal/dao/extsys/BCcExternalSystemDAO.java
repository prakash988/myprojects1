package com.bcpraha.prj.psafs.dal.dao.extsys;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import java.util.List;

import org.hibernate.LockMode;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCcgdExternalSystemLogItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCiExternalSystemLogItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalSystemDAO}
 * </p>
 * <p>
 * Description: External system DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1090 $
 * @date 26.3.2014 18:49:45
 */
@Repository
public class BCcExternalSystemDAO extends BCcCommonDAO implements BCiExternalSystemDAO {

	@Override
	public BCcExternalSystemEO getExternalSystem(BCcDataId aExternalSystemId) {
		BCcExternalSystemEO externalSystemEO = resolveData(BCcExternalSystemEO.class, aExternalSystemId, LockMode.NONE);
		return externalSystemEO;
	}

	@Override
	public BCcExternalSystemEO getExternalSystem(BCcDataId aMandantId, String aCode) {

		DetachedCriteria criteria = BCsCommonDaoUtils.createMandantDependantEOByPropertyCriteria(
				BCcExternalSystemEO.class,
				aMandantId,
				BCcgEntityMetadata.EXTERNAL_SYSTEM_EO.MANDANT,
				BCcgEntityMetadata.EXTERNAL_SYSTEM_EO.EXTERNAL_SYSTEM_CODE,
				aCode);

		BCcExternalSystemEO externalSystemEO = findUniqueByCriteria(BCcExternalSystemEO.class, true, criteria);
		return externalSystemEO;
	}

	@Override
	public List<BCiExternalSystemLogItemOTO> getExternalSystemLogItemList(
			BCcDataId aExternalSystemId,
			BCnExternalSystemOperationType aOperationType,
			BCiDataFilterITO<?> aDataFilter) {

		BCcExternalSystemLogForGridCriteriaBuilder criteriaBuilder = createExternalSystemLogForGridCriteriaBuilder(
				aExternalSystemId,
				aOperationType);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);

		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdExternalSystemLogItemOTO.class));

		List<BCiExternalSystemLogItemOTO> list = findByCriteria(criteria, aDataFilter);

		return list;

	}

	@Override
	public Long getExternalSystemLogItemCount(
			BCcDataId aExternalSystemId, BCnExternalSystemOperationType aOperationType, BCiDataFilterITO<?> aDataFilter) {

		BCcExternalSystemLogForGridCriteriaBuilder criteriaBuilder = createExternalSystemLogForGridCriteriaBuilder(
				aExternalSystemId,
				aOperationType);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		Long count = this.getCount(criteria);

		return count;
	}

	private BCcExternalSystemLogForGridCriteriaBuilder createExternalSystemLogForGridCriteriaBuilder(
			BCcDataId aExternalSystemId,
			BCnExternalSystemOperationType aOperationType) {
		return new BCcExternalSystemLogForGridCriteriaBuilder(aExternalSystemId, aOperationType);
	}

	@Override
	public BCcExternalSystemLogEO getExternalSystemLog(BCcDataId aExternalSystemLogId, LockMode aLockMode) {
		BCcExternalSystemLogEO extsysLogEO = resolveData(BCcExternalSystemLogEO.class, aExternalSystemLogId, aLockMode);
		return extsysLogEO;
	}

	@Override
	public BCcExternalSystemLogEO insertExternalSystemLog(BCcExternalSystemLogEO aExternalSystemLogEO) {
		return insertData(aExternalSystemLogEO, true);
	}

	@Override
	public void deleteExternalSystemLog(BCcExternalSystemLogEO aExternalSystemLogEO) {
		deleteData(aExternalSystemLogEO);
	}

	@Override
	public BCcExternalSystemLogEO getLastExternalSystemLog(
			BCcDataId aExternalSystemId,
			BCnExternalSystemOperationType aOperationType,
			BCnExternalSystemDataExportType aDataExportType) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalSystemLogEO.class, "esl");

		if (aExternalSystemId != null) {
			criteria.add(Restrictions.eq(resolvePropertyName(
					"esl",
					BCcgEntityMetadata.EXTERNAL_SYSTEM_LOG_EO.EXTERNAL_SYSTEM,
					BCcgEntityMetadata.EXTERNAL_SYSTEM_EO.EXTERNAL_SYSTEM_ID), aExternalSystemId));
		}

		if (aOperationType != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName("esl", BCcgEntityMetadata.EXTERNAL_SYSTEM_LOG_EO.OPERATION_TYPE),
					aOperationType));
		}

		if (aDataExportType != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName("esl", BCcgEntityMetadata.EXTERNAL_SYSTEM_LOG_EO.DATA_EXPORT_TYPE),
					aDataExportType));
		}

		criteria.addOrder(Order.desc(resolvePropertyName("esl", BCcgEntityMetadata.EXTERNAL_SYSTEM_LOG_EO.PERFORMED_AT)));

		List<BCcExternalSystemLogEO> list = findByCriteria(criteria, null, 1);

		if (list.isEmpty()) {
			return null;
		}
		else {
			BCcExternalSystemLogEO externalSystemLogEO = list.get(0);
			return externalSystemLogEO;
		}
	}
}
