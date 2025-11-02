package com.bcpraha.prj.hdsm.bl.facade.anfrage;

import java.util.ArrayList;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageStatus;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.facade.common.BCsTOFactoryUtils;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCcgdAnfrageSaveInfoITO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCcgdAnfrageStatusInfoOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiAnfrageSaveInfoITO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiAnfrageStatusInfoOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCigdAnfrageSaveInfoITO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCigdAnfrageStatusInfoOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.email.BCcgdAnfrageEmailNotificationTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.email.BCiAnfrageEmailNotificationTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.email.BCigdAnfrageEmailNotificationTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;

/**
 * <p>
 * Title: {@link BCsAnfrageFacadeHelper}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 10-07-2023 12:37
 */
public class BCsAnfrageFacadeHelper {

	public static boolean isRestrictedAccess(BCnBenutzerRolle aCurrentUser) {
		return aCurrentUser.isHaendlerBenutzerRolle();
	}

	/**
	 * @return pre-initialized {@link BCiAnfrageEmailNotificationTO}
	 */
	public static BCiAnfrageEmailNotificationTO initializeEmailNotification() {
		BCigdAnfrageEmailNotificationTO result = new BCcgdAnfrageEmailNotificationTO();
		result.setNotificationTypeList(new ArrayList<>(0));

		return result;
	}

	/**
	 * @param aStatus Kulanz status
	 * @param aBenutzerGrpAlsZustaendig Zustaendig value
	 * @param aZustaendigChangePermission {@link BCiAnfrageStatusInfoOTO#getZustaendigChangePermission()}
	 * @param aDisplayFreigabeQuestionOnConfirmation {@link BCiAnfrageStatusInfoOTO#getDisplayFreigabeQuestionOnConfirmation()}
	 * @return initialized {@link BCiAnfrageStatusInfoOTO}
	 */
	public static BCiAnfrageStatusInfoOTO initializeKulanzStatusInfoOto(
			final BCnAnfrageStatus aStatus,
			final BCiCommonLongAndStringOTO aBenutzerGrpAlsZustaendig,
			final BCnPermissionLevel aZustaendigChangePermission,
			final Boolean aDisplayFreigabeQuestionOnConfirmation) {

		BCigdAnfrageStatusInfoOTO result = new BCcgdAnfrageStatusInfoOTO();

		result.setStatus(aStatus);
		result.setZustaendigChangePermission(aZustaendigChangePermission);
		result.setDisplayFreigabeQuestionOnConfirmation(aDisplayFreigabeQuestionOnConfirmation);
		result.setZustaendig(aBenutzerGrpAlsZustaendig);

		return result;
	}

	/**
	 * @param aStatus Kulanz status
	 * @param aBenutzerGrpAlsZustaendig Zustaendig value
	 * @param aZustaendigChangePermission {@link BCiAnfrageStatusInfoOTO#getZustaendigChangePermission()}
	 * @param aDisplayFreigabeQuestionOnConfirmation {@link BCiAnfrageStatusInfoOTO#getDisplayFreigabeQuestionOnConfirmation()}
	 * @return initialized {@link BCiAnfrageStatusInfoOTO}
	 */
	public static BCiAnfrageStatusInfoOTO initializeKulanzStatusInfoOto(
			final BCnAnfrageStatus aStatus,
			final BCcRolleEO aBenutzerGrpAlsZustaendig,
			final BCnPermissionLevel aZustaendigChangePermission,
			final Boolean aDisplayFreigabeQuestionOnConfirmation) {

		BCiCommonLongAndStringOTO zustaendig = null;
		if (aBenutzerGrpAlsZustaendig != null) {
			zustaendig = BCsTOFactoryUtils.createLongAndStringOTO(
					aBenutzerGrpAlsZustaendig.getIdRolle(),
					aBenutzerGrpAlsZustaendig.getItemName());
		}

		return initializeKulanzStatusInfoOto(aStatus, zustaendig, aZustaendigChangePermission, aDisplayFreigabeQuestionOnConfirmation);
	}

	/**
	 * @param aData data from PL
	 * @param aEntity Kulanz entity
	 * @return transformed {@link BCiAnfrageSaveInfoITO}
	 */
	public static BCiAnfrageSaveInfoITO transformAnfrageInsertInfoIto(
			final BCiAnfrageSaveInfoITO aData,
			final BCcKulanzEO aEntity) {

		BCigdAnfrageSaveInfoITO result = new BCcgdAnfrageSaveInfoITO();

		result.setIdAnfrage(aData.getIdAnfrage());
		result.setIdHaendler(aData.getIdHaendler());
		result.setAnlass(aEntity.getKulanzAnlass() != null
				? BCsTOFactoryUtils.createLongAndStringITO(
				aEntity.getKulanzAnlass().getIdKulanzAnlass(),
				aEntity.getKulanzAnlass().getBezeichnung()) : null);
		result.setChangeTimestamp(aData.getChangeTimestamp());
		result.setStatus(aData.getStatus());

		if (aData.getZustaendig()!=null && aData.getZustaendig().getId()>0)
		{
			result.setZustaendig(aData.getZustaendig());
		}
		else
		{
			result.setZustaendig(aEntity.getBenutzerGrpAlsZustandig() != null
					? BCsTOFactoryUtils.createLongAndStringITO(
					aEntity.getBenutzerGrpAlsZustandig().getIdRolle(),
					aEntity.getBenutzerGrpAlsZustandig().getBezeichnung()) : null);
		}

		result.setBearbeiter(aEntity.getBenutzerAlsVkfBearbeiter() != null
				? BCsTOFactoryUtils.createLongAndStringITO(
				aEntity.getBenutzerAlsVkfBearbeiter().getIdBenutzer(),
				aEntity.getBenutzerAlsVkfBearbeiter().getNachName()) : null);

		result.setLoesung(aEntity.getLoesung());
		result.setKulanzAnlassLoesung(aEntity.getKulanzAnlassLoesung() != null
				? BCsTOFactoryUtils.createLongAndStringITO(
				aEntity.getKulanzAnlassLoesung().getIdKulanzAnlassLoesung(),
				aEntity.getKulanzAnlassLoesung().getBezeichnung()) : null);

		result.setFreigabeList(new ArrayList<>());
		//result.setBezugList(aData.getBezugList());

		result.setBemerkungList(aData.getBemerkungList());
		result.setIsUpdateFreigabeRequired(false);

		return result;
	}

}
