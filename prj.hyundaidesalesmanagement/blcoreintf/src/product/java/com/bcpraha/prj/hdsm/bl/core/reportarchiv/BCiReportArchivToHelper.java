package com.bcpraha.prj.hdsm.bl.core.reportarchiv;

import java.util.List;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.common.to.reportarchiv.BCcgdReportArchivPortletOTO;
import com.bcpraha.prj.hdsm.common.to.reportarchiv.BCiReportArchivItemOTO;
import com.bcpraha.prj.hdsm.common.to.reportarchiv.BCiReportArchivOTO;
import com.bcpraha.prj.hdsm.common.to.reportarchiv.BCiReportArchivPortletItemOTO;
import com.bcpraha.prj.hdsm.common.to.reportarchiv.BCiReportArchivPortletOTO;
import com.bcpraha.prj.hdsm.common.to.reportarchiv.BCigdReportArchivOTO;
import com.bcpraha.prj.hdsm.common.to.reportarchiv.BCigdReportArchivPortletItemOTO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.reportarchiv.BCcReportArchivEO;
import com.bcpraha.prj.hdsm.dal.eo.reportarchiv.BCcReportTypEO;

/**
 * <p>
 * Title: {@link BCiReportArchivToHelper}
 * </p>
 * <p>
 * Description: Report archive TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 03.12.2019 16:18:12
 */
public interface BCiReportArchivToHelper {
	/**
	 * Fill {@link BCiReportArchivOTO} object
	 *
	 * @param aReportArchivOTO Object to fill
	 * @param aArchivItemOTOList list of report archiv items
	 * @param aCount Total item count
	 * @param aExportPermissionLevel export permission level
	 * @return Filled OTO
	 */
	BCiReportArchivOTO fillReportArchivOto(
			BCigdReportArchivOTO aReportArchivOTO,
			List<BCiReportArchivItemOTO> aArchivItemOTOList,
			Long aCount, BCnPermissionLevel aExportPermissionLevel);

	/**
	 * Fill ReportType list OTO
	 *
	 * @param aReportTypList list of {@link BCcReportTypEO}
	 * @return List of {@link BCiKeyValueOTO}
	 */
	List<BCiKeyValueOTO<String, String>> fillReportTypList(List<BCcReportTypEO> aReportTypList);

	/**
	 * Fill {@link BCiKeyValueOTO} with benutzer rollen list
	 *
	 * @param aBenutzerRollen benutzer rollen list
	 * @return List of {@link BCiKeyValueOTO}
	 */
	List<BCiKeyValueOTO<String, String>> fillBenutzerRollenOTO(List<BCcRolleEO> aBenutzerRollen);

	/**
	 * Fill {@link BCiReportArchivPortletItemOTO}
	 *
	 * @param aReportArchivPortletItemOTO OTO to fill
	 * @param aReportTypEO {@link BCcReportTypEO}
	 * @param aLastReportArchiveEO {@link BCcReportArchivEO}
	 * @return filled {@link BCiKeyValueOTO}
	 */
	BCiReportArchivPortletItemOTO fillReportArchivPortletItemOTO(
			BCigdReportArchivPortletItemOTO aReportArchivPortletItemOTO,
			BCcReportTypEO aReportTypEO,
			BCcReportArchivEO aLastReportArchiveEO);

	/**
	 * Fill portlet data
	 *
	 * @param aBCcgdReportArchivPortletOTO report archiv portlet OTO
	 * @param aReportTypOTO {@link BCiReportArchivPortletItemOTO}
	 * @return BCiReportArchivPortletOTO
	 */
	BCiReportArchivPortletOTO fillReportArchivPortletData(
			BCcgdReportArchivPortletOTO aBCcgdReportArchivPortletOTO,
			List<BCiReportArchivPortletItemOTO> aReportTypOTO);
}
