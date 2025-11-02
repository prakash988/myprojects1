package com.bcpraha.prj.hdsm.bl.core.reportarchiv;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCnReportTyp;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonTOHelper;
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
 * Title: {@link BCcReportArchivToHelper}
 * </p>
 * <p>
 * Description: Report Archiv TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/23/2019 8:58 AM
 */
@Service
public class BCcReportArchivToHelper extends BCcCommonTOHelper implements BCiReportArchivToHelper {

	@Override
	public BCiReportArchivOTO fillReportArchivOto(
			BCigdReportArchivOTO aReportArchivOTO,
			List<BCiReportArchivItemOTO> aArchivItemOTOList,
			Long aCount, BCnPermissionLevel aExportPermissionLevel) {
		aReportArchivOTO.setData(aArchivItemOTOList);
		aReportArchivOTO.setTotalCount(aCount);
		aReportArchivOTO.setReportArchivListExportPermissionLevel(aExportPermissionLevel);
		return aReportArchivOTO;
	}

	@Override
	public List<BCiKeyValueOTO<String, String>> fillReportTypList(List<BCcReportTypEO> aReportTypList) {
		List<BCiKeyValueOTO<String, String>> reportTypOTOList = new ArrayList<>();
		if (aReportTypList != null) {
			aReportTypList.forEach(reportTyp -> {
				BCnReportTyp reportTypEnum = reportTyp.getReportTyp();
				BCigdKeyValueOTO<String, String> keyValueOTO = new BCcgdKeyValueOTO<>();
				keyValueOTO.setId(reportTypEnum.getItemCode());
				keyValueOTO.setText(reportTypEnum.getBezeichnung());
				reportTypOTOList.add(keyValueOTO);
			});
		}
		return reportTypOTOList;
	}

	@Override
	public List<BCiKeyValueOTO<String, String>> fillBenutzerRollenOTO(List<BCcRolleEO> aBenutzerRollen) {
		List<BCiKeyValueOTO<String, String>> reportTypOTOList = new ArrayList<>();
		if (aBenutzerRollen != null) {
			aBenutzerRollen.forEach(aRolleEO -> {
				BCnBenutzerRolle benutzerRolle = aRolleEO.getBenutzerRolle();
				BCigdKeyValueOTO<String, String> keyValueOTO = new BCcgdKeyValueOTO<>();
				String localizedBenutzerRolle = BCsLocalizator.getText(benutzerRolle.getLocalizationKey());
				keyValueOTO.setId(benutzerRolle.getName());
				keyValueOTO.setText(localizedBenutzerRolle);
				reportTypOTOList.add(keyValueOTO);
			});
		}
		return reportTypOTOList;
	}

	@Override
	public BCiReportArchivPortletItemOTO fillReportArchivPortletItemOTO(
			BCigdReportArchivPortletItemOTO aReportArchivPortletItemOTO,
			BCcReportTypEO aReportTypEO,
			BCcReportArchivEO aLastReportArchiveEO) {
		aReportArchivPortletItemOTO.setIdReportArchiv(aLastReportArchiveEO.getIdReportArchiv());
		aReportArchivPortletItemOTO.setErstelltDatum(aLastReportArchiveEO.getCreateDate());
		aReportArchivPortletItemOTO.setReportTypName(aReportTypEO.getBezeichnung());
		return aReportArchivPortletItemOTO;
	}

	@Override
	public BCiReportArchivPortletOTO fillReportArchivPortletData(
			BCcgdReportArchivPortletOTO aBCcgdReportArchivPortletOTO,
			List<BCiReportArchivPortletItemOTO> aReportTypOTO) {
		aBCcgdReportArchivPortletOTO.setReportTypesPortletData(aReportTypOTO);
		return aBCcgdReportArchivPortletOTO;
	}
}
