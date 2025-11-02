package com.bcpraha.prj.hdsm.bl.core.admin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonTOHelper;
import com.bcpraha.prj.hdsm.common.to.admin.BCcgdDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCcgdRegionOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiBenutzerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCigdBenutzerBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCigdBenutzerDetailOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCigdBenutzerRolleOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCigdDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCigdRegionOTO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerSessionEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerVerantwortlichFuerDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerVerantwortlichFuerRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcSsoBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcSsoBenutzerSsoRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerInHaendlerGruppeEO;

/**
 * <p>
 * Title: {@link BCcAdminTOHelper}
 * </p>
 * <p>
 * Description: Admin TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @version $Rev$
 * @date 16. 1. 2019 10:30:17
 */

@Service
public class BCcAdminTOHelper extends BCcCommonTOHelper implements BCiAdminTOHelper {

	@Override
	public BCigdBenutzerBrowseViewOTO fillBenutzerBrowseViewOTO(
			BCigdBenutzerBrowseViewOTO aBenutzerBrowseViewOTO,
			List<BCiBenutzerBrowseViewItemOTO> aBenutzerDataList,
			Long aBenutzerItemCount, BCnPermissionLevel aBenutzerCreationPermissionLevel,
			BCnPermissionLevel aBenutzerListExportPermissionLevel) {

		fillBaseDataList(aBenutzerBrowseViewOTO, aBenutzerDataList, aBenutzerItemCount);

		aBenutzerBrowseViewOTO.setBenutzerCreationPermissionLevel(aBenutzerCreationPermissionLevel);
		aBenutzerBrowseViewOTO.setBenutzerListExportPermissionLevel(aBenutzerListExportPermissionLevel);

		return aBenutzerBrowseViewOTO;

	}

	@Override
	public BCigdBenutzerDetailOTO fillBenutzerDetailOTO(
			BCigdBenutzerDetailOTO aBenutzerDetailOto,
			int aJahr,
			BCcBenutzerEO aBenutzerEO,
			List<BCcBenutzerVerantwortlichFuerDistriktEO> aDistriktList,
			List<BCcBenutzerVerantwortlichFuerRegionEO> aRegionList,
			BCcSsoBenutzerEO aSsoBenutzerEO,
			BCcBenutzerSessionEO aBenutzerSession,
			BCnPermissionLevel aBenutzerModificationPermissionLevel) {


		List<BCiKeyValueOTO<String, String>> benutzerRollen = new ArrayList<>();

		BCcHaendlerEO haendlerEO = aBenutzerEO.getHandler();
		BCcHaendlerEO hauptHaendler;

		Collection<BCcBenutzerRolleEO> benutzerRolleCollection = aBenutzerEO.getBenutzerRolleCollection();
		for (BCcBenutzerRolleEO benutzerRolleEO : benutzerRolleCollection) {
			benutzerRollen.add(fillBenutzerRolleKeyValueOTO(new BCcgdKeyValueOTO<>(), benutzerRolleEO));
		}
		aBenutzerDetailOto.setBenutzerRolleList(benutzerRollen);

		aBenutzerDetailOto.setIdBenutzer(aBenutzerEO.getIdBenutzer());
		aBenutzerDetailOto.setNachname(aBenutzerEO.getNachName());
		aBenutzerDetailOto.setVorname(aBenutzerEO.getVorName());

		aBenutzerDetailOto.setAngelegtAm(aBenutzerEO.getCreateDate());
		aBenutzerDetailOto.setChangedByUserName(resolveDisplayName(aBenutzerEO.getChangeUser()));
		aBenutzerDetailOto.setGeaendertAm(aBenutzerEO.getChangeDate());

		aBenutzerDetailOto.setBenutzerModificationPermissionLevel(aBenutzerModificationPermissionLevel);
		aBenutzerDetailOto.setChangeTimestamp(aBenutzerEO.getChangeTimestamp() != null ? aBenutzerEO.getChangeTimestamp() : new Date().getTime());

		// Handle NULL EO
		if (haendlerEO == null) {
			haendlerEO = new BCcHaendlerEO();
			hauptHaendler = new BCcHaendlerEO();

		}
		else {
			BCcHaendlerInHaendlerGruppeEO haendlerGruppeEO = haendlerEO.getHaendlerGruppeForYear(aJahr);
			hauptHaendler = haendlerGruppeEO != null ? haendlerGruppeEO.getHaendlerHauptStatistik() : new BCcHaendlerEO();
		}

		List<BCiRegionOTO> regions = new ArrayList<>();
		aRegionList.forEach(region -> regions.add(fillRegionOTO(new BCcgdRegionOTO(), region)));

		List<BCiDistriktOTO> districts = new ArrayList<>();
		aDistriktList.forEach(district -> districts.add(fillDistrictOTO(new BCcgdDistriktOTO(), district)));
		aBenutzerDetailOto.setBenutzerDistriktList(districts);
		aBenutzerDetailOto.setBenutzerRegionList(regions);

		aBenutzerDetailOto.setHaendlerOrt(haendlerEO.getOrt());
		aBenutzerDetailOto.setHaendlerName(haendlerEO.getName1());
		aBenutzerDetailOto.setIstHaendlerAktiv(haendlerEO.isAktiv());
		aBenutzerDetailOto.setHaendlerNummer(haendlerEO.getNummer());
		aBenutzerDetailOto.setHaendlerArt(haendlerEO.getNummer());
		aBenutzerDetailOto.setHauptHaendlerName(hauptHaendler.getName1());
		aBenutzerDetailOto.setHauptHaendlerNummer(hauptHaendler.getNummer());

		// Set sso user properties
		if (aSsoBenutzerEO == null) {
			aSsoBenutzerEO = new BCcSsoBenutzerEO();
		}

		aBenutzerDetailOto.setEmail(aSsoBenutzerEO.getEmail());
		aBenutzerDetailOto.setPhone(aSsoBenutzerEO.getTelefon());
		aBenutzerDetailOto.setSsoBenutzerErstellungDatum(aSsoBenutzerEO.getErstellungDatum());
		aBenutzerDetailOto.setSsoBenutzerAenderungDatum(aSsoBenutzerEO.getAenderungDatum());
		aBenutzerDetailOto.setSsoBenutzerIdent(aSsoBenutzerEO.getGuid());
		aBenutzerDetailOto.setSsoBenutzerName(aSsoBenutzerEO.getSsoUserName());
		aBenutzerDetailOto.setFunktionBezeichnung(aSsoBenutzerEO.getFunktionBezeichnung());
		aBenutzerDetailOto.setFunktionCode(aSsoBenutzerEO.getFunktionCode());

		// Load and set external user roles
		Collection<BCcSsoBenutzerSsoRolleEO> ssoBenutezerRollen = aSsoBenutzerEO.getSsoBenutzerRolleCollection();
		List<String> ssoRolleList = new ArrayList<>();
		ssoBenutezerRollen.forEach(role -> ssoRolleList.add(role.getSsoBenutzerRolle().getBezeichnung()));
		aBenutzerDetailOto.setSsoBenutzerRolle(String.join(", ", ssoRolleList));

		aBenutzerDetailOto.setLetzterLogin(aBenutzerSession != null ? aBenutzerSession.getLoginDatum() : null);

		return aBenutzerDetailOto;
	}

	@Override
	public BCiKeyValueOTO<String, String> fillBenutzerRolleKeyValueOTO(BCcgdKeyValueOTO<String, String> aBenutzerRolleKeyValue, BCcBenutzerRolleEO aBenutzerRolleEO) {
		BCnBenutzerRolle benutzerRolle = aBenutzerRolleEO.getBenutzerRolle().getBenutzerRolle();
		if (benutzerRolle != null) {
			String localizedBenutzerRolle = BCsLocalizator.getText(benutzerRolle.getLocalizationKey());
			aBenutzerRolleKeyValue.setId(benutzerRolle.getName());
			aBenutzerRolleKeyValue.setText(localizedBenutzerRolle);
		}
		return aBenutzerRolleKeyValue;
	}

	@Override
	public BCiKeyValueOTO<String, String> fillBenutzerRolleKeyValueOTO(BCcgdKeyValueOTO<String, String> aBenutzerRolleKeyValue, BCcRolleEO aRolleEO) {
		BCnBenutzerRolle benutzerRolle = aRolleEO.getBenutzerRolle();
		if (benutzerRolle != null) {
			String localizedBenutzerRolle = BCsLocalizator.getText(benutzerRolle.getLocalizationKey());
			aBenutzerRolleKeyValue.setId(benutzerRolle.getName());
			aBenutzerRolleKeyValue.setText(localizedBenutzerRolle);
		}
		return aBenutzerRolleKeyValue;
	}

	@Override
	public BCiDistriktOTO fillDistrictOTO(BCigdDistriktOTO aDistrictOTO, BCcDistriktEO aDistrikt) {

		aDistrictOTO.setCode(aDistrikt.getCodeName());
		aDistrictOTO.setIdDistrikt(aDistrikt.getIdDistrikt());
		aDistrictOTO.setRegionId(aDistrikt.getIdRegion());

		return aDistrictOTO;
	}

	@Override
	public BCigdBenutzerRolleOTO fillBenutzerRoleOTO(BCigdBenutzerRolleOTO aBenutzerRolleKeyValue, BCcBenutzerRolleEO aRolleEO) {
		BCcRolleEO benutzerRoleDefinitionEO = aRolleEO.getBenutzerRolle();
		aBenutzerRolleKeyValue.setBenutzerRolle(benutzerRoleDefinitionEO.getBenutzerRolle());
		return aBenutzerRolleKeyValue;
	}

	@Override
	public BCiDistriktOTO fillDistrictOTO(BCigdDistriktOTO aDistrictOTO, BCcBenutzerVerantwortlichFuerDistriktEO aVFDistrikt) {
		BCcDistriktEO district = aVFDistrikt.getDistrikt();
		return fillDistrictOTO(aDistrictOTO, district);
	}

	@Override
	public BCiRegionOTO fillRegionOTO(BCigdRegionOTO aRegionOTO, BCcRegionEO aRegion) {

		if (aRegion == null) {
			aRegion = new BCcRegionEO();
		}

		aRegionOTO.setIdRegion(aRegion.getIdRegion());
		aRegionOTO.setName(aRegion.getName());

		return aRegionOTO;
	}

	@Override
	public BCiRegionOTO fillRegionOTO(BCigdRegionOTO aRegionOTO, BCcBenutzerVerantwortlichFuerRegionEO aVFRegion) {
		BCcRegionEO region = aVFRegion.getRegion();
		return fillRegionOTO(aRegionOTO, region);
	}

}
