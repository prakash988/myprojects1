package com.bcpraha.prj.hdsm.bl.core.admin;

import java.util.List;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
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

/**
 * <p>
 * Title: {@link BCiAdminTOHelper}
 * </p>
 * <p>
 * Description: Admin TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 03.12.2019 11:27:22
 */
public interface BCiAdminTOHelper {

	/**
	 * Fill Benutzer Rolle into key value OTO
	 * @param aBenutzerRolleKeyValue Benutzer Rolle as key value
	 * @param aRolleEO rolle
	 * @return filled OTO
	 */
	BCiKeyValueOTO<String, String> fillBenutzerRolleKeyValueOTO(BCcgdKeyValueOTO<String, String> aBenutzerRolleKeyValue, BCcRolleEO aRolleEO);

	/**
	 * Fill Benutzer Rolle into key value OTO
	 *
	 * @param aBenutzerRolleKeyValue Benutzer Rolle as key value
	 * @param aBenutzerRolleEO Benutzer rolle
	 * @return filled OTO
	 */
	BCiKeyValueOTO<String, String> fillBenutzerRolleKeyValueOTO(BCcgdKeyValueOTO<String, String> aBenutzerRolleKeyValue, BCcBenutzerRolleEO aBenutzerRolleEO);

	/**
	 * FIlls {@link BCiKeyValueOTO}
	 *
	 * @param aBenutzerRolleKeyValue object to fill
	 * @param aRolleEO rolle EO
	 * @return BCiKeyValueOTO which contains rolle key and rolle name
	 */
	BCigdBenutzerRolleOTO fillBenutzerRoleOTO(BCigdBenutzerRolleOTO aBenutzerRolleKeyValue, BCcBenutzerRolleEO aRolleEO);

	/**
	 * Fill District OTO
	 * @param aDistrictOTO district OTO to fill
	 * @param aDistrikt district EO
	 * @return filled OTO
	 */
  BCiDistriktOTO fillDistrictOTO(BCigdDistriktOTO aDistrictOTO, BCcDistriktEO aDistrikt);

	/**
	 * Fills {@link BCiDistriktOTO} from district entity
	 *
	 * @param aDistrictOTO TO fill
	 * @param aVFDistrikt user district EO
	 * @return filled TO
	 */
	BCiDistriktOTO fillDistrictOTO(BCigdDistriktOTO aDistrictOTO, BCcBenutzerVerantwortlichFuerDistriktEO aVFDistrikt);

	/**
	 * Fill Region OTO
 	 * @param aRegionOTO region OTO to fill
	 * @param aRegion region EO
	 * @return filled OTO
	 */
	BCiRegionOTO fillRegionOTO(BCigdRegionOTO aRegionOTO, BCcRegionEO aRegion);

	/**
	 * Fills {@link BCiDistriktOTO} from region entity
	 *
	 * @param aRegionOTO TO fill
	 * @param aVFRegion user region EO
	 * @return filled EO
	 */
	BCiRegionOTO fillRegionOTO(BCigdRegionOTO aRegionOTO, BCcBenutzerVerantwortlichFuerRegionEO aVFRegion);

	/**
	 * Benutzer browse OTO to fill
	 * @param aBenutzerBrowseViewOTO Benutzer browse OTO to fill
	 * @param aBenutzerDataList item list of Benutzer for browse
	 * @param aBenutzerItemCount count of items
	 * @param aBenutzerCreationPermissionLevel permission for creating Benutzer
	 * @param aBenutzerListExportPermissionLevel permission for exporting Benutzer list
	 * @return filled OTO
	 */
	BCigdBenutzerBrowseViewOTO fillBenutzerBrowseViewOTO(
			BCigdBenutzerBrowseViewOTO aBenutzerBrowseViewOTO,
			List<BCiBenutzerBrowseViewItemOTO> aBenutzerDataList,
			Long aBenutzerItemCount, BCnPermissionLevel aBenutzerCreationPermissionLevel,
			BCnPermissionLevel aBenutzerListExportPermissionLevel);

	/**
	 * Fill Benutzer detail OTO
	 * @param aBenutzerDetailOto Benutzer detail OTO to fill
	 * @param aJahr year
	 * @param aBenutzerEO Benutzer as EO
	 * @param aDistriktList list of Benutzer districts
	 * @param aRegionList list of Benutzer regions
	 * @param aSsoBenutzerEO SSO Benutzer EO
	 * @param aBenutzerSession Benutzer sessio
	 * @param aBenutzerModificationPermissionLevel permission for Benutzer modification
	 * @return filled OTO
	 */
	BCigdBenutzerDetailOTO fillBenutzerDetailOTO(
			BCigdBenutzerDetailOTO aBenutzerDetailOto,
			int aJahr,
			BCcBenutzerEO aBenutzerEO,
			List<BCcBenutzerVerantwortlichFuerDistriktEO> aDistriktList,
			List<BCcBenutzerVerantwortlichFuerRegionEO> aRegionList,
			BCcSsoBenutzerEO aSsoBenutzerEO,
			BCcBenutzerSessionEO aBenutzerSession,
			BCnPermissionLevel aBenutzerModificationPermissionLevel);


}
