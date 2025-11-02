package com.bcpraha.prj.hdsm.bl.core.haendler;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonTOHelper;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdHaendlerInHaendlerGruppeOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerInHaendlerGruppeOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerShortInfoOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiJvzEinstufungHistorieOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCigdHaendlerBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCigdHaendlerBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCigdHaendlerInHaendlerGruppeOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCigdHaendlerShortInfoOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCigdJvzEinstufungHistorieOTO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerInHaendlerGruppeEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEinstufungEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEinstufungHistorieEO;

/**
 * <p>
 * Title: {@link BCcHaendlerTOHelper}
 * </p>
 * <p>
 * Description: Haendler facade helper class which is responsible for filling of transfer objects
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/13/2019 1:39 PM
 */
@Service
public class BCcHaendlerTOHelper extends BCcCommonTOHelper implements BCiHaendlerTOHelper {

	@Override
	public BCigdHaendlerBrowseViewOTO fillHaendlerBrowseViewOTO(
			BCigdHaendlerBrowseViewOTO aHaendlerBrowseViewOTO,
			List<BCiHaendlerBrowseViewItemOTO> aHaendlerDataList,
			Long aHaendlerItemCount,
			//BCnPermissionLevel aHaendlerCreationPermissionLevel,
			BCnPermissionLevel aHaendlerListExportPermissionLevel) {

		fillBaseDataList(aHaendlerBrowseViewOTO, aHaendlerDataList, aHaendlerItemCount);

		//aHaendlerBrowseViewOTO.setHaendlerCreationPermissionLevel(aHaendlerCreationPermissionLevel);
		aHaendlerBrowseViewOTO.setHaendlerListExportPermissionLevel(aHaendlerListExportPermissionLevel);

		return aHaendlerBrowseViewOTO;
	}

	@Override
	public BCiHaendlerShortInfoOTO fillHaendlerShortList(
			BCigdHaendlerShortInfoOTO aHaendlerShortInfo,
			BCcHaendlerEO aHaendlerEO) {
		aHaendlerShortInfo.setIdHaendler(aHaendlerEO.getIdHaendler());
		aHaendlerShortInfo.setHaendlerNummer(aHaendlerEO.getNummer());
		aHaendlerShortInfo.setHaendlerName(aHaendlerEO.getName1());
		aHaendlerShortInfo.setOrt(aHaendlerEO.getOrt());
		return aHaendlerShortInfo;
	}

	/**
	 * Fill Haendler in Haendler gruppe OTO
	 *
	 * @param aHaendlerInHaendlerGruppeOTO haendler OTO to fill
	 * @param aHaendlerEO haendler EO
	 * @return BCiHaendlerInHaendlerGruppeOTO
	 */
	private BCiHaendlerInHaendlerGruppeOTO fillHaendlerInHaendlerGruppeOTO(BCigdHaendlerInHaendlerGruppeOTO aHaendlerInHaendlerGruppeOTO, BCcHaendlerEO aHaendlerEO) {
		aHaendlerInHaendlerGruppeOTO.setIdHaendler(aHaendlerEO.getIdHaendler());
		aHaendlerInHaendlerGruppeOTO.setName(aHaendlerEO.getName1());
		aHaendlerInHaendlerGruppeOTO.setNummer(aHaendlerEO.getNummer());
		return aHaendlerInHaendlerGruppeOTO;
	}

	/**
	 * Fill haendler basic info
	 *
	 * @param aHaendlerBasicInfoOTO haendler basic info OTO object
	 * @param aJahr jahr
	 * @param aBCcHaendlerEO haendler EO
	 * @param aJvzHaendlerEO JVZ haendler EO
	 * @param aJvzEinstufungEO JVZ einstufung EO
	 * @param aHaendlerGruppeEOList haendler gruppe EO List
	 * @param aJvzEinstufungModificationPermissionLevel JVZ modification permission level
	 * @param aJvzEinstufungViewHistoryPermissionLevel JVZ einstufung view history permission level
	 * @param aElektroVertragSymbol flag whether to show Elektro Vertrag symbol
	 * @return BCigdHaendlerBasicInfoOTO object with data
	 */
	public BCigdHaendlerBasicInfoOTO fillHaendlerBasicInfoOTO(
			BCigdHaendlerBasicInfoOTO aHaendlerBasicInfoOTO,
			Integer aJahr,
			BCcHaendlerEO aBCcHaendlerEO,
			BCcHaendlerJvzEO aJvzHaendlerEO,
			BCcHaendlerJvzEinstufungEO aJvzEinstufungEO,
			List<BCcHaendlerInHaendlerGruppeEO> aHaendlerGruppeEOList,
			BCnPermissionLevel aJvzEinstufungModificationPermissionLevel,
			BCnPermissionLevel aJvzEinstufungViewHistoryPermissionLevel,
			Boolean aElektroVertragSymbol,
			Integer aJvzPooling,
			Boolean aIstPoolingAktiv
	) {
		aHaendlerBasicInfoOTO.setIdHaendler(aBCcHaendlerEO.getIdHaendler());
		aHaendlerBasicInfoOTO.setHaendlerName(aBCcHaendlerEO.getName1());
		aHaendlerBasicInfoOTO.setHnummer(aBCcHaendlerEO.getNummer());
		BCcDistriktEO distriktEO = aBCcHaendlerEO.getDistrikt();
		aHaendlerBasicInfoOTO.setDistriktCode(distriktEO.getCodeName());

		aHaendlerBasicInfoOTO.setJahr(aJahr);

		if (aJvzHaendlerEO == null) {
			aJvzHaendlerEO = new BCcHaendlerJvzEO();
		}

		aHaendlerBasicInfoOTO.setJvz(aJvzHaendlerEO.getJvz());
		aHaendlerBasicInfoOTO.setJvzEinstufungLw(aJvzEinstufungEO != null ? aJvzEinstufungEO.getJvzEinstufungLw() : null);
		aHaendlerBasicInfoOTO.setJvzEinstufungVfw(aJvzEinstufungEO != null ? aJvzEinstufungEO.getJvzEinstufungVfw() : null);
		aHaendlerBasicInfoOTO.setJvzEinstufungVb(aJvzEinstufungEO != null ? aJvzEinstufungEO.getJvzEinstufungVb() : null);
		aHaendlerBasicInfoOTO.setJvzPooling(aJvzPooling);

		List<BCiHaendlerInHaendlerGruppeOTO> listOfHaendler = new ArrayList<>();

		aHaendlerGruppeEOList.forEach(haendlerInHaendlerGruppe -> {
			BCcHaendlerEO haendlerEO = haendlerInHaendlerGruppe.getHaendler();
			if (haendlerEO != null) {
				listOfHaendler.add(fillHaendlerInHaendlerGruppeOTO(new BCcgdHaendlerInHaendlerGruppeOTO(), haendlerEO));
			}
		});

		aHaendlerBasicInfoOTO.setHaendlerListInGroup(listOfHaendler);

		BCcHaendlerInHaendlerGruppeEO haendlerInHaendlerGruppeEO = aBCcHaendlerEO.getHaendlerGruppeForYear(aJahr);
		if (aHaendlerGruppeEOList.size() > 1) {
			BCcHaendlerEO hauptStatistik = haendlerInHaendlerGruppeEO.getHaendlerHauptStatistik();
			aHaendlerBasicInfoOTO.setHaendlerGrpName(hauptStatistik.getName1());
			aHaendlerBasicInfoOTO.setHaendlerGrpNummer(hauptStatistik.getNummer());

			// it is sub dealer
			if (!hauptStatistik.getIdHaendler().equals(aBCcHaendlerEO.getIdHaendler())
					&& BCnPermissionLevel.ENABLED.equals(aJvzEinstufungModificationPermissionLevel)) {
				aJvzEinstufungModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
			}
		} else {
			aHaendlerBasicInfoOTO.setHaendlerGrpName(null);
			aHaendlerBasicInfoOTO.setHaendlerGrpNummer(null);
		}
		// Note: Also single dealers can be members of dealer pools
		if (Boolean.TRUE.equals(aIstPoolingAktiv) && haendlerInHaendlerGruppeEO != null && haendlerInHaendlerGruppeEO.getHaendlerHauptPooling() != null) {
			BCcHaendlerEO hauptPooling = haendlerInHaendlerGruppeEO.getHaendlerHauptPooling();
			aHaendlerBasicInfoOTO.setHauptPoolingHaendlerNummer(hauptPooling.getNummer());
			aHaendlerBasicInfoOTO.setHauptPoolingHaendlerName(hauptPooling.getName1());
		} else {
			aHaendlerBasicInfoOTO.setHauptPoolingHaendlerNummer(null);
			aHaendlerBasicInfoOTO.setHauptPoolingHaendlerName(null);
		}

		aHaendlerBasicInfoOTO.setJvzEinstufungModificationPermissionLevel(aJvzEinstufungModificationPermissionLevel);
		aHaendlerBasicInfoOTO.setJvzEinstufungHistoryViewPermissionLevel(aJvzEinstufungViewHistoryPermissionLevel);
		aHaendlerBasicInfoOTO.setShowElektroVertragSymbol(aElektroVertragSymbol);
		return aHaendlerBasicInfoOTO;
	}

	/**
	 * FIll JVZ einstufung history
	 *
	 * @param aBCcgdJvzEinstufungHistorieOTO  jvz einstufung history OTO to fill
	 * @param aJvzEinstufungHistoryEO jvz einstufung EO
	 * @param aBenutzerEO benutzer EO
	 * @return BCigdPlanerJvzEinstufungHistorieOTO
	 */
	public BCiJvzEinstufungHistorieOTO fillJvzEinstufungHistory(
			BCigdJvzEinstufungHistorieOTO aBCcgdJvzEinstufungHistorieOTO,
			BCcHaendlerJvzEinstufungHistorieEO aJvzEinstufungHistoryEO,
			BCcBenutzerEO aBenutzerEO) {

		aBCcgdJvzEinstufungHistorieOTO.setBegrundung(aJvzEinstufungHistoryEO.getBegruendung());
		aBCcgdJvzEinstufungHistorieOTO.setIdJvzEinstufung(aJvzEinstufungHistoryEO.getId());
		aBCcgdJvzEinstufungHistorieOTO.setErfasstAm(aJvzEinstufungHistoryEO.getChangeDate());
		aBCcgdJvzEinstufungHistorieOTO.setJvzEinstufungLw(aJvzEinstufungHistoryEO.getJvzEinstufungLw());
		aBCcgdJvzEinstufungHistorieOTO.setJvzEinstufungVfw(aJvzEinstufungHistoryEO.getJvzEinstufungVfw());
		aBCcgdJvzEinstufungHistorieOTO.setJvzEinstufungVb(aJvzEinstufungHistoryEO.getJvzEinstufungVb());
		aBCcgdJvzEinstufungHistorieOTO.setErfasstDurch(
				aBenutzerEO != null ? aBenutzerEO.getVorName() + " " + aBenutzerEO.getNachName() : null);
		return aBCcgdJvzEinstufungHistorieOTO;
	}
	
}
