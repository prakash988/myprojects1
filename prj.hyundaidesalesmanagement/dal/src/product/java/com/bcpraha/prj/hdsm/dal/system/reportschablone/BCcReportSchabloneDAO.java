package com.bcpraha.prj.hdsm.dal.system.reportschablone;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.spring.orm.hibernate.BCcAbstractCommonCriteriaDAO;
import com.bcpraha.common.spring.orm.hibernate.BCcAbstractCommonDAO;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.hdsm.bl.common.system.reportschablone.BCnReportSchabloneProgramCode;
import com.bcpraha.prj.hdsm.dal.eo.system.reportschablone.BCcReportSchabloneEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcReportSchabloneDAO}
 * </p>
 * <p>
 * Description: BCcReportSchabloneDAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 5/29/2020 12:13 PM
 */
@Repository
public class BCcReportSchabloneDAO extends BCcAbstractCommonCriteriaDAO implements BCiReportSchabloneDAO {

	@Override
	public BCcReportSchabloneEO getReportSchabloneEO(BCnReportSchabloneProgramCode aReportSchabloneProgramCode) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcReportSchabloneEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.REPORT_SCHABLONE_EO.PROGRAM_CODE, aReportSchabloneProgramCode));

		try {
			return this.findUniqueResult(criteria);
		}
		catch (BCxDataNotFoundException e) {
			/* NPTASK ladislav.nagy 11.05.2020 23:41 Localize. */
			throw new BCxLocalizableException("Die gewünschte Schablone wurde nicht gefunden.", e);
		}
	}
}
