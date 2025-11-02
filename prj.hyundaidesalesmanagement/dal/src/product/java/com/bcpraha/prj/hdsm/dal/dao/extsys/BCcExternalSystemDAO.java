package com.bcpraha.prj.hdsm.dal.dao.extsys;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import java.util.List;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;

import com.bcpraha.prj.hdsm.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.hdsm.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.hdsm.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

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
	public BCcExternalSystemEO getExternalSystem(Long aExternalSystemId) {
		BCcExternalSystemEO externalSystemEO = resolveData(BCcExternalSystemEO.class, aExternalSystemId);
		return externalSystemEO;
	}

	@Override
	public BCcExternalSystemEO getExternalSystem(Long aMandantId, String aCode) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcHaendlerEO.class, "eo");
		criteria.add(Restrictions.eq(resolvePropertyName("eo", BCcgEOMetadata.EXTERNAL_SYSTEM_EO.EXTERNAL_SYSTEM_CODE), aCode));

		BCcExternalSystemEO externalSystemEO = findUniqueByCriteria(BCcExternalSystemEO.class, true, criteria);
		return externalSystemEO;
	}

	@Override
	public BCcExternalSystemLogEO getExternalSystemLog(Long aExternalSystemLogId) {
		BCcExternalSystemLogEO extsysLogEO = resolveData(BCcExternalSystemLogEO.class, aExternalSystemLogId);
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
			Long aExternalSystemId, BCnExternalSystemOperationType aOperationType, BCnExternalSystemDataExportType aDataExportType) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalSystemLogEO.class, "esl");

		if (aExternalSystemId != null) {
			criteria.createAlias(resolvePropertyName("esl", BCcgEOMetadata.EXTERNAL_SYSTEM_LOG_EO.EXTERNAL_SYSTEM), "es");
			criteria.add(Restrictions.eq(resolvePropertyName("es", BCcgEOMetadata.EXTERNAL_SYSTEM_EO.EXTERNAL_SYSTEM_ID), aExternalSystemId));
		}

		if (aOperationType != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName("esl", BCcgEOMetadata.EXTERNAL_SYSTEM_LOG_EO.OPERATION_TYPE),
					aOperationType));
		}

		criteria.addOrder(Order.desc(resolvePropertyName("esl", BCcgEOMetadata.EXTERNAL_SYSTEM_LOG_EO.PERFORMED_AT)));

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
